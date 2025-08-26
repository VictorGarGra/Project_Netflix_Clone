package com.example.netflix_clone.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.netflix_clone.Models.CapSeriesModel;
import com.example.netflix_clone.R;
import com.example.netflix_clone.Utils.ClassDialogs;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public class CapSerieAdapter extends RecyclerView.Adapter<CapSerieAdapter.MyViewHolderCaps> {

    Context context;
    List<CapSeriesModel>mData;

    public CapSerieAdapter(Context context, List<CapSeriesModel> mData) {
        this.context = context;
        this.mData = mData;
    }

    @NonNull
    @NotNull
    @Override
    public CapSerieAdapter.MyViewHolderCaps onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View root= LayoutInflater.from(context).inflate(R.layout.item_caps,parent, false);
        return new MyViewHolderCaps(root);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull CapSerieAdapter.MyViewHolderCaps holder, int position) {

        holder.tvName.setText(mData.get(position).getName());

        holder.linearLayout.setOnClickListener(view -> ClassDialogs.showVideoMovie(context,mData.get(position).getVideo()));

    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public class MyViewHolderCaps extends RecyclerView.ViewHolder{

        TextView tvName;
        CardView linearLayout;
        public MyViewHolderCaps(@NonNull @NotNull View itemView) {
            super(itemView);
            tvName=itemView.findViewById(R.id.tvNameCapSerie);
            linearLayout=itemView.findViewById(R.id.linearLayoutCAP);

        }
    }

}
