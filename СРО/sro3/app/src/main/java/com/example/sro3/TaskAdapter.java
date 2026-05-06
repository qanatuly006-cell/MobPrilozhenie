package com.example.sro3;
import android.view.*;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.VH> {
    List<Task> list;
    public TaskAdapter(List<Task> list) { this.list = list; }
    public VH onCreateViewHolder(ViewGroup p, int t) {
        return new VH(LayoutInflater.from(p.getContext()).inflate(android.R.layout.simple_list_item_2, p, false));
    }
    public void onBindViewHolder(VH h, int p) {
        h.t1.setText(list.get(p).name);
        h.t2.setText(list.get(p).deadline + " | " + list.get(p).category);
    }
    public int getItemCount() { return list.size(); }
    class VH extends RecyclerView.ViewHolder {
        TextView t1, t2;
        VH(View v) { super(v); t1 = v.findViewById(android.R.id.text1); t2 = v.findViewById(android.R.id.text2); }
    }
}