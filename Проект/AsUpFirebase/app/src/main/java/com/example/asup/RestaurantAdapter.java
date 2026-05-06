package com.example.asup;

import android.content.*;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.*;

public class RestaurantAdapter extends RecyclerView.Adapter<RestaurantAdapter.Holder> {
    private final Context context;
    private final ArrayList<Restaurant> list;
    private final boolean admin;

    public RestaurantAdapter(Context context, ArrayList<Restaurant> list, boolean admin) {
        this.context = context;
        this.list = list;
        this.admin = admin;
    }

    @NonNull
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(context).inflate(R.layout.item_restaurant, parent, false));
    }

    public void onBindViewHolder(@NonNull Holder h, int p) {
        Restaurant r = list.get(p);
        h.nameTv.setText(r.name);
        h.descTv.setText(r.cuisine);
        h.infoTv.setText("★ " + r.rating + " (" + r.reviewsCount + " отзывов)   " + r.priceRange + "   " + r.address);
        Glide.with(context).load(r.photoUrl).placeholder(android.R.drawable.ic_menu_gallery).into(h.photoIv);
        h.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, admin ? AddEditRestaurantActivity.class : RestaurantDetailActivity.class);
            i.putExtra("id", r.id);
            context.startActivity(i);
        });
    }

    public int getItemCount() { return list.size(); }

    static class Holder extends RecyclerView.ViewHolder {
        ImageView photoIv;
        TextView nameTv, descTv, infoTv;
        Holder(View v) {
            super(v);
            photoIv = v.findViewById(R.id.photoIv);
            nameTv = v.findViewById(R.id.nameTv);
            descTv = v.findViewById(R.id.descTv);
            infoTv = v.findViewById(R.id.infoTv);
        }
    }
}
