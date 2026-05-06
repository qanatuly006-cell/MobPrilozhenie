package com.example.asup;

import android.content.*;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.*;

public class SimpleTextAdapter extends RecyclerView.Adapter<SimpleTextAdapter.Holder> {
    private final Context context;
    private final ArrayList<String> list;
    public SimpleTextAdapter(Context context, ArrayList<String> list) {
        this.context = context; this.list = list;
    }
    @NonNull public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(context).inflate(R.layout.item_text, parent, false));
    }
    public void onBindViewHolder(@NonNull Holder h, int p) { h.textTv.setText(list.get(p)); }
    public int getItemCount() { return list.size(); }
    static class Holder extends RecyclerView.ViewHolder {
        TextView textTv;
        Holder(View v) { super(v); textTv = v.findViewById(R.id.textTv); }
    }
}
