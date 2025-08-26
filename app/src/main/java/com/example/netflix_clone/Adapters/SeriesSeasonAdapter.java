package com.example.netflix_clone.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.netflix_clone.Models.SeasonsModel;
import com.example.netflix_clone.R;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SeriesSeasonAdapter extends RecyclerView.Adapter<SeriesSeasonAdapter.MyViewHolderSeasons> {

    Context mContext;
    List<SeasonsModel>mData;
    EventListener eventListener;

    public SeriesSeasonAdapter(Context mContext, List<SeasonsModel> mData, EventListener eventListener) {
        this.mContext = mContext;
        this.mData = mData;
        this.eventListener = eventListener;
    }

    @NonNull
    @NotNull
    @Override
    public SeriesSeasonAdapter.MyViewHolderSeasons onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View root= LayoutInflater.from(mContext).inflate(R.layout.item_list_seasons,parent,false);

        return new MyViewHolderSeasons(root);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull SeriesSeasonAdapter.MyViewHolderSeasons holder, int position) {

        holder.txtNameSeasons.setText(new StringBuilder("Temporada").append(mData.get(position).getTemp()));

        int paddingDp=100;
        float density=mContext.getResources().getDisplayMetrics().density;
        int paddingPixel=(int)(paddingDp*density);

        if (position==0){

            holder.txtNameSeasons.setPadding(0,paddingPixel,0,0);
        }

        if (position==mData.size()-1){

            holder.txtNameSeasons.setPadding(0,0,0,paddingPixel);
        }

        holder.itemView.setOnClickListener(view -> eventListener.onEventName("Temporada"+mData.get(position).getTemp(),mData.get(position).getId()));

    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public interface EventListener{

        void onEventName(String nombre, String id);
    }

    public class MyViewHolderSeasons extends RecyclerView.ViewHolder{

        TextView txtNameSeasons;

        public MyViewHolderSeasons(@NonNull @NotNull View itemView) {
            super(itemView);

            txtNameSeasons=itemView.findViewById(R.id.txtnameSeasons);
        }
    }



}
