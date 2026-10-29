package com.example.dosecertaproject;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.example.dosecertaproject.databinding.ActivityMenuMainBinding;

public class MenuMainActivity extends AppCompatActivity {

    private ActivityMenuMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMenuMainBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.fragmentContainer), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //get the click and send whats is clicked
        binding.bottomNav.setOnItemSelectedListener(menuItem -> selecionarItemMenu(menuItem));
        carregarFragmento(new HomeFragment());
    }

    //recive the id, and redirect for what things is clicked
    private boolean selecionarItemMenu(MenuItem menuItem) {
        int id = menuItem.getItemId();
        if (id == R.id.navHome) {
            carregarFragmento(new HomeFragment());
        } else if (id == R.id.navCatalog) {
            carregarFragmento(new CatalogoFragment());
        }else if (id == R.id.navDelivey) {
            //carregarFragmento(new PedidosFragment());
        }else if (id == R.id.navCartShop) {
            //carregarFragmento(new CarrinhoFragment());
        }else if (id == R.id.navProfile) {
            //carregarFragmento(new PerfilFragment());
        }else {
            Toast.makeText(this, "Nenhum encontrado", Toast.LENGTH_SHORT).show();
        }
        menuItem.setCheckable(true);
        //binding.drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    // get fragment on MenuMainActivity
    private void carregarFragmento(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}