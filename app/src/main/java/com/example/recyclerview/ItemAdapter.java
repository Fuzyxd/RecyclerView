package com.example.recyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ViewHolder> {

    private Context context;
    private ArrayList<ItemData> Values;
    private LayoutInflater inflater;

    public ItemAdapter(Context context, ArrayList<ItemData> Values) {
        this.context = context;
        this.Values = Values;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.list_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ItemData data = Values.get(position);
        holder.titleText.setText(data.itemTitle);
        holder.subText.setText(data.itemSubtitle);
        
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Values.remove(data);
                notifyDataSetChanged();
                Toast.makeText(context, "Data " + data.itemTitle + " dihapus", Toast.LENGTH_SHORT).show();
            }
        });

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                // Kamu bisa memindahkan logika hapus ke sini jika ingin menggunakan Long Click
                return true;
            }
        });
    }

    @Override
    public int getItemCount() {
        return Values.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleText;
        TextView subText;

        public ViewHolder(View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.Text1);
            subText = itemView.findViewById(R.id.Text2);
        }
    }
}
