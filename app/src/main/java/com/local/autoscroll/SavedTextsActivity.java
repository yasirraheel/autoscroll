package com.local.autoscroll;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;

import java.util.List;

public class SavedTextsActivity extends AppCompatActivity implements SavedTextsAdapter.OnItemClickListener, NavigationView.OnNavigationItemSelectedListener {

    private RecyclerView recyclerView;
    private SavedTextsAdapter adapter;
    private TextDatabaseHelper dbHelper;
    private Button menuButton, addTextButton;
    private LinearLayout emptyState;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved_texts);

        dbHelper = new TextDatabaseHelper(this);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setCheckedItem(R.id.nav_saved_texts);

        menuButton = findViewById(R.id.menu_button);
        addTextButton = findViewById(R.id.add_text_button);
        recyclerView = findViewById(R.id.texts_recycler_view);
        emptyState = findViewById(R.id.empty_state);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        menuButton.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));
        addTextButton.setOnClickListener(v -> showAddTextDialog());

        loadTexts();
    }

    private void loadTexts() {
        List<TextItem> items = dbHelper.getAllTexts();
        
        if (items.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            emptyState.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            emptyState.setVisibility(View.GONE);
            
            if (adapter == null) {
                adapter = new SavedTextsAdapter(items, this);
                recyclerView.setAdapter(adapter);
            } else {
                adapter.updateItems(items);
            }
        }
    }

    private void showAddTextDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add New Text");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);

        final EditText titleInput = new EditText(this);
        titleInput.setHint("Title");
        titleInput.setTextColor(0xFF000000);
        titleInput.setHintTextColor(0xFF666666);
        layout.addView(titleInput);

        final EditText contentInput = new EditText(this);
        contentInput.setHint("Content");
        contentInput.setTextColor(0xFF000000);
        contentInput.setHintTextColor(0xFF666666);
        contentInput.setMinLines(5);
        contentInput.setMaxLines(10);
        contentInput.setGravity(android.view.Gravity.TOP | android.view.Gravity.START);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = 20;
        contentInput.setLayoutParams(params);
        layout.addView(contentInput);

        builder.setView(layout);

        builder.setPositiveButton("Save", (dialog, which) -> {
            String title = titleInput.getText().toString().trim();
            String content = contentInput.getText().toString().trim();

            if (title.isEmpty()) {
                title = "Untitled";
            }

            if (!content.isEmpty()) {
                TextItem item = new TextItem();
                item.setTitle(title);
                item.setContent(content);
                item.setTimestamp(System.currentTimeMillis());
                item.setDone(false);

                dbHelper.insertText(item);
                loadTexts();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    @Override
    public void onItemClick(TextItem item) {
        // Open editor with this text
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("load_text", true);
        intent.putExtra("text_content", item.getContent());
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
    }

    @Override
    public void onDoneChanged(TextItem item, boolean isDone) {
        item.setDone(isDone);
        dbHelper.updateTextDoneStatus(item.getId(), isDone);
        loadTexts();
    }

    @Override
    public void onDeleteClick(TextItem item) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Text")
                .setMessage("Are you sure you want to delete this text?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    dbHelper.deleteText(item.getId());
                    loadTexts();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.nav_editor) {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        } else if (id == R.id.nav_saved_texts) {
            // Already on this screen
        } else if (id == R.id.nav_about) {
            new AlertDialog.Builder(this)
                    .setTitle("About AutoScroll")
                    .setMessage("AutoScroll - Professional Teleprompter\n\nVersion 1.0\n\nA simple and elegant teleprompter app for content creators.")
                    .setPositiveButton("OK", null)
                    .show();
        }
        
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTexts();
    }
}
