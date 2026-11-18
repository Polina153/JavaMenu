package com.example.javamenu;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.javamenu.databinding.ActivityMainBinding;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    //private DrawerLayout drawerLayout;
    //private TextView tvContent;

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setContentView(R.layout.activity_main);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        /*Toolbar toolbar = findViewById(R.id.toolbar);*/
        setSupportActionBar(binding.toolbar);

        // Просим систему присылать нам информацию о системных барах
        ViewCompat.setOnApplyWindowInsetsListener(binding.constraintLayout, (v, insets) -> {
            // 1. Получаем высоту статус-бара (например, 24dp)
            int statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top;
            // 2. Получаем высоту нав-бара (например, для отступа снизу)
            int navBarHeight = insets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
            // 3. Применяем отступы к Toolbar, чтобы его контент не заезжал под часы/камеру
            v.setPadding(
                    v.getPaddingLeft(),
                    statusBarHeight,
                    v.getPaddingRight(),
                    v.getPaddingBottom()
            );

            v.setPaddingRelative(v.getPaddingStart(), statusBarHeight, v.getPaddingEnd(), v.getPaddingBottom());

            return WindowInsetsCompat.CONSUMED;
        });

        //drawerLayout = findViewById(R.id.drawer_layout);
        //NavigationView navigationView = findViewById(R.id.navigation_view);
        binding.navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, binding.drawerLayout, binding.toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);

        binding.drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        //tvContent = findViewById(R.id.tvContent);

        // Регистрируем контекстное меню для TextView
        registerForContextMenu(binding.tvContent);

        // Обработка нажатия на TextView для показа PopupMenu
        binding.tvContent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPopupMenu(v);
            }
        });

    }

    // Создание меню Toolbar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_toolbar, menu);
        return true;
    }

    // Обработка нажатия в Toolbar меню
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.action_settings) {
            Toast.makeText(this, "Settings selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.action_info) {
            Toast.makeText(this, "Info selected", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // Обработка выбора пункта бокового меню (Drawer)
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.nav_home) {
            binding.tvContent.setText("Home selected");
        } else if (itemId == R.id.nav_profile) {
            binding.tvContent.setText("Profile selected");
        } else if (itemId == R.id.nav_settings) {
            binding.tvContent.setText("Settings selected");
        }
        binding.drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    // Создание контекстного меню для TextView
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo
            menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.popup_menu, menu);
    }

    // Обработка выбора пункта контекстного меню
    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.popup_edit) {
            Toast.makeText(this, "Edit selected (Context Menu)", Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.popup_delete) {
            Toast.makeText(this, "Delete selected (Context Menu)", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    // Показ всплывающего меню (PopupMenu) по нажатию на TextView
    private void showPopupMenu(View v) {
        PopupMenu popup = new PopupMenu(this, v);
        popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.popup_edit) {
                Toast.makeText(MainActivity.this, "Edit selected (Popup Menu)", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.popup_delete) {
                Toast.makeText(MainActivity.this, "Delete selected (Popup Menu)", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
        popup.show();
    }

    @SuppressLint("GestureBackNavigation")
    @Override
    public void onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
