package com.example.pizzarecipes.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzarecipes.R;
import com.example.pizzarecipes.adapter.PizzaAdapter;
import com.example.pizzarecipes.classes.Produit;
import com.example.pizzarecipes.service.ProduitService;
import java.util.List;

public class ListPizzaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_pizza);

        // Récupération de la liste et liaison avec l'adapter
        ListView listePizzas = findViewById(R.id.listePizzas);
        List<Produit> pizzas = ProduitService.getInstance().recupererTout();

        listePizzas.setAdapter(new PizzaAdapter(this, pizzas));

        // Au clic sur une pizza, ouvrir le détail
        listePizzas.setOnItemClickListener((parent, view, position, id) -> {
            Intent intention = new Intent(this, DetailPizzaActivity.class);
            intention.putExtra("pizza_id", id);
            startActivity(intention);
        });
    }
}