package com.local.autoscroll;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class SavedTextsAdapter extends RecyclerView.Adapter<SavedTextsAdapter.ViewHolder> {

    private List<TextItem> items;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(TextItem item);
        void onDoneChanged(TextItem item, boolean isDone);
        void onDeleteClick(TextItem item);
    }

    public SavedTextsAdapter(List<TextItem> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_saved_text, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TextItem item = items.get(position);
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void updateItems(List<TextItem> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, preview, date;
        CheckBox checkboxDone;
        Button deleteButton;

        ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.text_title);
            preview = itemView.findViewById(R.id.text_preview);
            date = itemView.findViewById(R.id.text_date);
            checkboxDone = itemView.findViewById(R.id.checkbox_done);
            deleteButton = itemView.findViewById(R.id.delete_button);
        }

        void bind(TextItem item) {
            title.setText(item.getTitle());
            preview.setText(item.getContent());
            
            SimpleDateFormat sdf = new SimpleDateFormat("MMM d, yyyy", Locale.getDefault());
            date.setText(sdf.format(new Date(item.getTimestamp())));
            
            checkboxDone.setChecked(item.isDone());

            // Apply strikethrough if done
            if (item.isDone()) {
                title.setPaintFlags(title.getPaintFlags() | android.graphics.Paint.STRIKE_THRU_TEXT_FLAG);
                preview.setAlpha(0.5f);
            } else {
                title.setPaintFlags(title.getPaintFlags() & ~android.graphics.Paint.STRIKE_THRU_TEXT_FLAG);
                preview.setAlpha(1.0f);
            }

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(item);
                }
            });

            checkboxDone.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (listener != null) {
                    listener.onDoneChanged(item, isChecked);
                }
            });

            deleteButton.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onDeleteClick(item);
                }
            });
        }
    }
}
