package com.local.autoscroll;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class EditorFragment extends Fragment {

    private EditText textInput;
    private Spinner fontSelect;
    private View presetBlack, presetWhite, presetGreen, presetBlue, presetRed;
    private View presetPurple, presetOrange, presetTeal, presetPink, presetYellow;
    private View colorPickerBg, colorPickerText;
    private Button openTeleprompterBtn, clearBtn, menuButton;
    private TextView saveStatus;

    private String selectedFont = "modern";
    private int bgColor = Color.parseColor("#121212");
    private int textColor = Color.parseColor("#ffffff");

    private MainActivity mainActivity;
    private SharedPreferences prefs;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_editor, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mainActivity = (MainActivity) getActivity();
        prefs = mainActivity.getPreferences();

        // Initialize UI elements
        textInput = view.findViewById(R.id.text_input);
        fontSelect = view.findViewById(R.id.font_select);
        presetBlack = view.findViewById(R.id.preset_black);
        presetWhite = view.findViewById(R.id.preset_white);
        presetGreen = view.findViewById(R.id.preset_green);
        presetBlue = view.findViewById(R.id.preset_blue);
        presetRed = view.findViewById(R.id.preset_red);
        presetPurple = view.findViewById(R.id.preset_purple);
        presetOrange = view.findViewById(R.id.preset_orange);
        presetTeal = view.findViewById(R.id.preset_teal);
        presetPink = view.findViewById(R.id.preset_pink);
        presetYellow = view.findViewById(R.id.preset_yellow);
        colorPickerBg = view.findViewById(R.id.color_picker_bg);
        colorPickerText = view.findViewById(R.id.color_picker_text);
        openTeleprompterBtn = view.findViewById(R.id.open_teleprompter);
        clearBtn = view.findViewById(R.id.clear_btn);
        menuButton = view.findViewById(R.id.menu_button);
        saveStatus = view.findViewById(R.id.save_status);

        // Setup font spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                getContext(), R.array.fonts, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        fontSelect.setAdapter(adapter);

        // Load saved data
        loadSavedData();
        
        // Load text from arguments if provided (overrides saved data)
        if (getArguments() != null) {
            String textContent = getArguments().getString("text_content");
            if (textContent != null) {
                textInput.setText(textContent);
            }
        }

        // Setup listeners
        textInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                saveStatus.setText("Saving...");
                prefs.edit().putString("text_content", s.toString()).apply();
                saveStatus.setText("Saved");
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        fontSelect.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                String[] fonts = getResources().getStringArray(R.array.fonts_values);
                selectedFont = fonts[position];
                prefs.edit().putString("font", selectedFont).apply();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // Color preset buttons
        presetBlack.setOnClickListener(v -> applyPreset(Color.parseColor("#121212"), Color.parseColor("#ffffff")));
        presetWhite.setOnClickListener(v -> applyPreset(Color.parseColor("#ffffff"), Color.parseColor("#111827")));
        presetGreen.setOnClickListener(v -> applyPreset(Color.parseColor("#00b140"), Color.parseColor("#ffffff")));
        presetBlue.setOnClickListener(v -> applyPreset(Color.parseColor("#1e3a8a"), Color.parseColor("#ffffff")));
        presetRed.setOnClickListener(v -> applyPreset(Color.parseColor("#7f1d1d"), Color.parseColor("#ffffff")));
        presetPurple.setOnClickListener(v -> applyPreset(Color.parseColor("#7c3aed"), Color.parseColor("#ffffff")));
        presetOrange.setOnClickListener(v -> applyPreset(Color.parseColor("#f97316"), Color.parseColor("#ffffff")));
        presetTeal.setOnClickListener(v -> applyPreset(Color.parseColor("#14b8a6"), Color.parseColor("#ffffff")));
        presetPink.setOnClickListener(v -> applyPreset(Color.parseColor("#ec4899"), Color.parseColor("#ffffff")));
        presetYellow.setOnClickListener(v -> applyPreset(Color.parseColor("#eab308"), Color.parseColor("#111827")));

        colorPickerBg.setOnClickListener(v -> showColorPicker(true));
        colorPickerText.setOnClickListener(v -> showColorPicker(false));

        clearBtn.setOnClickListener(v -> {
            if (textInput.getText().length() > 0) {
                android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getContext());
                builder.setTitle("Clear Text?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            textInput.setText("");
                            prefs.edit().remove("text_content").apply();
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        });

        openTeleprompterBtn.setOnClickListener(v -> {
            String text = textInput.getText().toString().trim();
            if (text.isEmpty()) {
                android.widget.Toast.makeText(getContext(), "Please enter text first", android.widget.Toast.LENGTH_SHORT).show();
            } else {
                mainActivity.startStudio(text);
            }
        });

        menuButton.setOnClickListener(v -> mainActivity.openDrawer());
    }

    private void loadSavedData() {
        String savedText = prefs.getString("text_content", "");
        textInput.setText(savedText);

        selectedFont = prefs.getString("font", "modern");
        int fontIndex = 0;
        String[] fonts = getResources().getStringArray(R.array.fonts_values);
        for (int i = 0; i < fonts.length; i++) {
            if (fonts[i].equals(selectedFont)) {
                fontIndex = i;
                break;
            }
        }
        fontSelect.setSelection(fontIndex);

        bgColor = prefs.getInt("bg_color", Color.parseColor("#121212"));
        textColor = prefs.getInt("text_color", Color.parseColor("#ffffff"));

        updateColorButtons();
    }

    private void applyPreset(int bg, int text) {
        bgColor = bg;
        textColor = text;
        prefs.edit().putInt("bg_color", bg).putInt("text_color", text).apply();
        updateColorButtons();
    }

    private void showColorPicker(boolean isBackground) {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getContext());
        builder.setTitle(isBackground ? "Select Background Color" : "Select Text Color");

        // Simple color options
        int[] colors = {
                Color.parseColor("#000000"), Color.parseColor("#ffffff"),
                Color.parseColor("#ff0000"), Color.parseColor("#00ff00"),
                Color.parseColor("#0000ff"), Color.parseColor("#ffff00"),
                Color.parseColor("#00ffff"), Color.parseColor("#ff00ff")
        };

        builder.setSingleChoiceItems(new String[]{"Black", "White", "Red", "Green", "Blue", "Yellow", "Cyan", "Magenta"}, -1,
                (dialog, which) -> {
                    if (isBackground) {
                        applyPreset(colors[which], textColor);
                    } else {
                        applyPreset(bgColor, colors[which]);
                    }
                    dialog.dismiss();
                });

        builder.show();
    }

    private void updateColorButtons() {
        android.graphics.drawable.GradientDrawable bgDrawable = new android.graphics.drawable.GradientDrawable();
        bgDrawable.setColor(bgColor);
        bgDrawable.setCornerRadius(25);
        bgDrawable.setStroke(6, Color.parseColor("#666666"));
        colorPickerBg.setBackground(bgDrawable);

        android.graphics.drawable.GradientDrawable textDrawable = new android.graphics.drawable.GradientDrawable();
        textDrawable.setColor(textColor);
        textDrawable.setCornerRadius(25);
        textDrawable.setStroke(6, Color.parseColor("#999999"));
        colorPickerText.setBackground(textDrawable);
    }
}
