package com.example.netflix_clone.Adapters;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.netflix_clone.Models.SeriesModel;
import com.example.netflix_clone.R;
import com.example.netflix_clone.Utils.ClassDialogs;
import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class AllSeriesAdapter extends RecyclerView.Adapter<AllSeriesAdapter.MyViewHolderSeries> implements Filterable {
    Context context;
    ArrayList<SeriesModel> mDataFilter;
    SerieFilter filter;
    List<SeriesModel> mData;
    int height,width;

    public AllSeriesAdapter(Context context, List<SeriesModel> mData) {
        this.context = context;
        this.mData = mData;

        this.mDataFilter=(ArrayList<SeriesModel>)mData;

        DisplayMetrics displayMetrics=new DisplayMetrics();
        ((Activity)context).getWindowManager()
                .getDefaultDisplay()
                .getMetrics(displayMetrics);

        height= displayMetrics.heightPixels;
        width= displayMetrics.widthPixels;

    }


    @NonNull
    @NotNull
    @Override
    public AllSeriesAdapter.MyViewHolderSeries onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View root= LayoutInflater.from(context).inflate(R.layout.item_thumb_movie,parent, false);
        return new MyViewHolderSeries(root);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull AllSeriesAdapter.MyViewHolderSeries holder, int position) {

        try{
            Picasso.get().load(mData.get(position)
                    .getThumb())
                    .placeholder(R.color.colorDeCarga)
                    .error(R.color.colorDeCarga)
                    .resize(720,720)
                    .onlyScaleDown()
                    .into(holder.imgSerie);

        }catch (Exception ex){
            Picasso.get().load(R.color.colorDeCarga).into(holder.imgSerie);
        }

        holder.cardViewContainerImageThumbSerie.getLayoutParams().height=(height/3)-70;

        holder.itemView.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){

                ClassDialogs.showBottomDetailsSerie(context,mData.get(position));

            }

        });

    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    @Override
    public Filter getFilter() {

        if (filter==null){
            filter=new SerieFilter(this,mDataFilter);
        }
        return filter;
    }

    public class MyViewHolderSeries extends RecyclerView.ViewHolder{

        ImageView imgSerie;
        CardView cardViewContainerImageThumbSerie;


        public MyViewHolderSeries(@NonNull @NotNull View itemView) {
            super(itemView);

            imgSerie=itemView.findViewById(R.id.imageThumbMovie);
            cardViewContainerImageThumbSerie=itemView.findViewById(R.id.cardViewContainerImageThumbMovie);


        }
    }
}
