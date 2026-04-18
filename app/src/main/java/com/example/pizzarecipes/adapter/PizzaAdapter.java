package com.example.pizzarecipes.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.Produit;
import java.util.List;

public class PizzaAdapter extends BaseAdapter {

    private final Context contexte;
    private final List<Produit> listePizzas;

    public PizzaAdapter(Context contexte, List<Produit> listePizzas) {
        this.contexte = contexte;
        this.listePizzas = listePizzas;
    }

    @Override
    public int getCount() { return listePizzas.size(); }

    @Override
    public Object getItem(int i) { return listePizzas.get(i); }

    @Override
    public long getItemId(int i) { return listePizzas.get(i).getId(); }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(contexte)
                    .inflate(R.layout.row_pizza, parent, false);
        }

        // Liaison avec les ids personnalisés du layout
        ImageView photoPizza = convertView.findViewById(R.id.photoPizza);
        TextView nomPizza    = convertView.findViewById(R.id.nomPizza);
        TextView metaPizza   = convertView.findViewById(R.id.metaPizza);

        Produit p = listePizzas.get(position);
        photoPizza.setImageResource(p.getPhotoRes());
        nomPizza.setText(p.getNom());
        metaPizza.setText(p.getDuree() + "  •  " + p.getPrix() + " €");

        return convertView;
    }
}
