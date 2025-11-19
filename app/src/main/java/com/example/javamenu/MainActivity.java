package com.example.javamenu;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.javamenu.databinding.ActivityMainBinding;
import com.example.javamenu.databinding.NavHeaderMainBinding; // Добавьте этот импорт
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private ActivityMainBinding binding;
    private NavHeaderMainBinding headerBinding; // Binding для header

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        setSupportActionBar(binding.toolbar);

        binding.navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, binding.drawerLayout, binding.toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);

        binding.drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Регистрируем контекстное меню для TextView
        registerForContextMenu(binding.tvContent);

        // Обработка нажатия на TextView для показа PopupMenu
        binding.tvContent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPopupMenu(v);
            }
        });

        setupNavigationHeader();
    }


    private void setupNavigationHeader() {
        // Получаем header view и создаем binding для него
        View headerView = binding.navigationView.getHeaderView(0);
        headerBinding = NavHeaderMainBinding.bind(headerView);

        // Устанавливаем данные пользователя через binding
        setUserData("Иван Иванов", "ivan@example.com");

        // Обработчик клика на аватар
        headerBinding.imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Сменить аватар", Toast.LENGTH_SHORT).show();
            }
        });

        // Обработчик клика на область header
        headerView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.tvContent.setText("Header clicked - открыть профиль");
                binding.drawerLayout.closeDrawer(GravityCompat.START);
            }
        });
    }


    private void setUserData(String name, String email) {
        if (headerBinding.textViewUserName != null) {
            headerBinding.textViewUserName.setText(name);
        }
        if (headerBinding.textViewUserEmail != null) {
            headerBinding.textViewUserEmail.setText(email);
        }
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
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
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
