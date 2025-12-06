package com.local.autoscroll;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private SharedPreferences sharedPreferences;
    private EditorFragment editorFragment;
    private StudioFragment studioFragment;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        sharedPreferences = getSharedPreferences("studio_scroller", MODE_PRIVATE);
        
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (savedInstanceState == null) {
            // Check if opened from saved texts
            Intent intent = getIntent();
            if (intent.getBooleanExtra("open_teleprompter", false)) {
                String textContent = intent.getStringExtra("text_content");
                if (textContent != null) {
                    startStudio(textContent);
                    return;
                }
            }
            
            editorFragment = new EditorFragment();
            
            // If loading text from saved texts, pass it to editor
            if (intent.getBooleanExtra("load_text", false)) {
                String textContent = intent.getStringExtra("text_content");
                if (textContent != null) {
                    Bundle args = new Bundle();
                    args.putString("text_content", textContent);
                    editorFragment.setArguments(args);
                }
            }
            
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.fragment_container, editorFragment)
                    .commit();
            navigationView.setCheckedItem(R.id.nav_editor);
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        
        // Handle loading text from saved texts when activity is reused
        if (intent.getBooleanExtra("load_text", false)) {
            String textContent = intent.getStringExtra("text_content");
            if (textContent != null) {
                // Create new EditorFragment with the text
                editorFragment = new EditorFragment();
                Bundle args = new Bundle();
                args.putString("text_content", textContent);
                editorFragment.setArguments(args);
                
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, editorFragment)
                        .commit();
                navigationView.setCheckedItem(R.id.nav_editor);
            }
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.nav_editor) {
            if (editorFragment == null) {
                editorFragment = new EditorFragment();
            }
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, editorFragment)
                    .commit();
        } else if (id == R.id.nav_saved_texts) {
            Intent intent = new Intent(this, SavedTextsActivity.class);
            startActivity(intent);
        } else if (id == R.id.nav_about) {
            showAboutDialog();
        }
        
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void showAboutDialog() {
        new android.app.AlertDialog.Builder(this)
                .setTitle("About AutoScroll")
                .setMessage("AutoScroll - Professional Teleprompter\n\nVersion 1.0\n\nA simple and elegant teleprompter app for content creators.")
                .setPositiveButton("OK", null)
                .show();
    }

    public void openDrawer() {
        if (drawerLayout != null) {
            drawerLayout.openDrawer(GravityCompat.START);
        }
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else if (studioFragment != null && studioFragment.isVisible()) {
            // If in studio fragment and came from saved texts, go back to saved texts
            if (getIntent().getBooleanExtra("open_teleprompter", false)) {
                Intent intent = new Intent(this, SavedTextsActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
                return;
            }
            // Otherwise pop back stack normally
            getSupportFragmentManager().popBackStack();
        } else {
            super.onBackPressed();
        }
    }

    public void startStudio(String text) {
        studioFragment = StudioFragment.newInstance(text);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, studioFragment)
                .addToBackStack(null)
                .commit();
    }

    public SharedPreferences getPreferences() {
        return sharedPreferences;
    }
}