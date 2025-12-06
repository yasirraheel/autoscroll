package com.local.autoscroll;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class StudioFragment extends Fragment implements GestureDetector.OnGestureListener {

    private static final String ARG_TEXT = "text";

    private TextView scrollContent;
    private TextView speedValue;
    private TextView fontSizeDisplay;
    private Button playBtn, resetBtn, backBtn;
    private Button speedMinus, speedPlus, fontSizeMinus, fontSizePlus;
    private View recordingStage;
    private ScrollView scrollArea;

    private int currentSpeed = 20;
    private int currentFontSize = 32;

    private String text;
    private int bgColor = Color.parseColor("#121212");
    private int textColor = Color.parseColor("#ffffff");
    private String selectedFont = "modern";

    private boolean isPlaying = false;
    private ValueAnimator animator;
    private int currentScrollY = 0;
    private float scrollSpeed = 0.5f;

    private GestureDetector gestureDetector;
    private float startY = 0;
    private int initialScrollY = 0;

    private MainActivity mainActivity;
    private SharedPreferences prefs;

    public static StudioFragment newInstance(String text) {
        Bundle args = new Bundle();
        args.putString(ARG_TEXT, text);
        StudioFragment fragment = new StudioFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_studio, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mainActivity = (MainActivity) getActivity();
        prefs = mainActivity.getPreferences();

        // Get text from arguments
        if (getArguments() != null) {
            text = getArguments().getString(ARG_TEXT);
        }

        // Load preferences
        bgColor = prefs.getInt("bg_color", Color.parseColor("#121212"));
        textColor = prefs.getInt("text_color", Color.parseColor("#ffffff"));
        selectedFont = prefs.getString("font", "modern");

        // Initialize UI elements
        scrollContent = view.findViewById(R.id.scroll_content);
        speedValue = view.findViewById(R.id.speed_value);
        fontSizeDisplay = view.findViewById(R.id.font_size_display);
        playBtn = view.findViewById(R.id.play_btn);
        resetBtn = view.findViewById(R.id.reset_btn);
        backBtn = view.findViewById(R.id.back_btn);
        speedMinus = view.findViewById(R.id.speed_minus);
        speedPlus = view.findViewById(R.id.speed_plus);
        fontSizeMinus = view.findViewById(R.id.font_size_minus);
        fontSizePlus = view.findViewById(R.id.font_size_plus);
        recordingStage = view.findViewById(R.id.recording_stage);
        scrollArea = view.findViewById(R.id.scroll_area);

        // Load saved settings
        currentSpeed = prefs.getInt("speed", 20);
        currentFontSize = prefs.getInt("font_size", 32);

        // Update displays
        speedValue.setText(currentSpeed + "%");
        fontSizeDisplay.setText(currentFontSize + "px");
        updateScrollSpeed(currentSpeed);

        // Setup text content
        setupTextContent();

        playBtn.setOnClickListener(v -> togglePlay());
        resetBtn.setOnClickListener(v -> resetScroll());
        backBtn.setOnClickListener(v -> {
            if (animator != null) animator.cancel();
            isPlaying = false;
            requireActivity().onBackPressed();
        });

        // Speed increment/decrement buttons
        speedMinus.setOnClickListener(v -> {
            if (currentSpeed > 0) {
                currentSpeed--;
                speedValue.setText(currentSpeed + "%");
                updateScrollSpeed(currentSpeed);
                prefs.edit().putInt("speed", currentSpeed).apply();
                if (isPlaying) {
                    startScrolling(); // Restart with new speed
                }
            }
        });

        speedPlus.setOnClickListener(v -> {
            if (currentSpeed < 100) {
                currentSpeed++;
                speedValue.setText(currentSpeed + "%");
                updateScrollSpeed(currentSpeed);
                prefs.edit().putInt("speed", currentSpeed).apply();
                if (isPlaying) {
                    startScrolling(); // Restart with new speed
                }
            }
        });

        // Font size increment/decrement buttons
        fontSizeMinus.setOnClickListener(v -> {
            if (currentFontSize > 20) {
                currentFontSize--;
                fontSizeDisplay.setText(currentFontSize + "px");
                scrollContent.setTextSize(currentFontSize);
                prefs.edit().putInt("font_size", currentFontSize).apply();
            }
        });

        fontSizePlus.setOnClickListener(v -> {
            if (currentFontSize < 120) {
                currentFontSize++;
                fontSizeDisplay.setText(currentFontSize + "px");
                scrollContent.setTextSize(currentFontSize);
                prefs.edit().putInt("font_size", currentFontSize).apply();
            }
        });

        // Setup gesture detector for drag
        gestureDetector = new GestureDetector(getContext(), this);
        scrollContent.setOnTouchListener((v, event) -> {
            gestureDetector.onTouchEvent(event);
            return true;
        });

        // Apply colors and start playing
        applyColors();
        isPlaying = true;
        updatePlayButton();
        startScrolling();
    }

    private void setupTextContent() {
        if (text != null) {
            String[] lines = text.split("\n");
            StringBuilder html = new StringBuilder();
            for (String line : lines) {
                if (line.trim().isEmpty()) {
                    html.append("<br><br>");
                } else {
                    html.append("<p>").append(line).append("</p>");
                }
            }
            scrollContent.setText(android.text.Html.fromHtml(html.toString(), android.text.Html.FROM_HTML_MODE_COMPACT));
        }

        // Apply font
        applyFont();
        scrollContent.setTextSize(currentFontSize);
    }

    private void applyFont() {
        if ("urdu".equals(selectedFont)) {
            scrollContent.setTextDirection(View.TEXT_DIRECTION_RTL);
            try {
                Typeface urduFont = Typeface.createFromAsset(requireContext().getAssets(), "font/urdu.ttf");
                scrollContent.setTypeface(urduFont);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if ("serif".equals(selectedFont)) {
            scrollContent.setTextDirection(View.TEXT_DIRECTION_LTR);
            scrollContent.setTypeface(Typeface.SERIF);
        } else {
            scrollContent.setTextDirection(View.TEXT_DIRECTION_LTR);
            scrollContent.setTypeface(Typeface.DEFAULT);
        }
    }

    private void applyColors() {
        recordingStage.setBackgroundColor(Color.parseColor("#0d0d0d")); // Main app background for spacer
        scrollArea.setBackgroundColor(bgColor); // Preset theme color for scroll area
        scrollContent.setTextColor(textColor);
    }

    private void updateScrollSpeed(int progress) {
        int intVal = progress;
        scrollSpeed = (intVal * intVal) / 2000f;
        if (intVal > 0 && intVal < 5) scrollSpeed = 0.1f;
    }

    private void startScrolling() {
        if (animator != null) animator.cancel();

        // Calculate max scroll: content height minus visible area height
        int maxScroll = scrollContent.getHeight() - scrollArea.getHeight();
        if (maxScroll <= 0) return; // Nothing to scroll
        
        animator = ValueAnimator.ofInt(currentScrollY, maxScroll);
        animator.setDuration((long) (maxScroll / (scrollSpeed / 10)));
        animator.setInterpolator(new android.view.animation.LinearInterpolator());
        animator.addUpdateListener(animation -> {
            if (isPlaying) {
                currentScrollY = (int) animation.getAnimatedValue();
                scrollArea.scrollTo(0, currentScrollY);
            }
        });
        animator.addListener(new android.animation.AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(android.animation.Animator animation) {
                // Stop playing when scroll reaches the end
                isPlaying = false;
                updatePlayButton();
            }
        });
        animator.start();
    }

    private void togglePlay() {
        isPlaying = !isPlaying;
        updatePlayButton();
        if (isPlaying) {
            startScrolling();
        } else if (animator != null) {
            animator.pause();
        }
    }

    private void resetScroll() {
        currentScrollY = 0;
        scrollArea.scrollTo(0, 0);
        isPlaying = false;
        updatePlayButton();
        if (animator != null) animator.cancel();
    }

    private void updatePlayButton() {
        if (isPlaying) {
            playBtn.setText("⏸ Pause");
            playBtn.setBackgroundColor(Color.parseColor("#db2777"));
        } else {
            playBtn.setText("▶ Play");
            playBtn.setBackgroundColor(Color.parseColor("#4ade80"));
        }
    }

    @Override
    public boolean onDown(MotionEvent e) {
        if (isPlaying) togglePlay();
        startY = e.getY();
        initialScrollY = currentScrollY;
        return true;
    }

    @Override
    public void onShowPress(MotionEvent e) {}

    @Override
    public boolean onSingleTapUp(MotionEvent e) {
        return false;
    }

    @Override
    public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
        currentScrollY = (int) (initialScrollY + distanceY);
        if (currentScrollY < 0) currentScrollY = 0;
        scrollContent.setScrollY(currentScrollY);
        return true;
    }

    @Override
    public void onLongPress(MotionEvent e) {}

    @Override
    public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
        return false;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (animator != null) animator.cancel();
    }
}
