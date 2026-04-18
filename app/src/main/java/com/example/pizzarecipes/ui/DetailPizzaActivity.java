package com.example.pizzarecipes.ui;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.Produit;
import com.example.pizzarecipes.service.ProduitService;

public class DetailPizzaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_pizza);

        // Récupération de l'id passé depuis ListPizzaActivity
        long id = getIntent().getLongExtra("pizza_id", -1);
        Produit pizza = ProduitService.getInstance().rechercherParId(id);

        ImageView photoDetail       = findViewById(R.id.photoDetail);
        TextView titreDetail        = findViewById(R.id.titreDetail);
        TextView metaDetail         = findViewById(R.id.metaDetail);
        TextView ingredientsDetail  = findViewById(R.id.ingredientsDetail);
        TextView descriptionDetail  = findViewById(R.id.descriptionDetail);
        TextView etapesDetail       = findViewById(R.id.etapesDetail);

        if (pizza != null) {
            photoDetail.setImageResource(pizza.getPhotoRes());
            titreDetail.setText(pizza.getNom());
            metaDetail.setText(pizza.getDuree() + "  •  " + pizza.getPrix() + " €");
            ingredientsDetail.setText(pizza.getIngredients());
            descriptionDetail.setText(pizza.getDescription());
            etapesDetail.setText(pizza.getEtapes());
        } else {
            titreDetail.setText("Pizza introuvable !");
        }
    }
}