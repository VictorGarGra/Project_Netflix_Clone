package com.example.netflix_clone.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.netflix_clone.Models.MoviesModel;
import com.example.netflix_clone.R;

import com.example.netflix_clone.Utils.ClassDialogs;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.example.netflix_clone.Utils.ClassDialogs.showVideoMovie;

public class VideoPrincipalAdapter extends RecyclerView.Adapter<VideoPrincipalAdapter.HolderVideo> {
    private Context context;
    public List<MoviesModel> videoPrincipalModels;

    public VideoPrincipalAdapter(Context context, List<MoviesModel> videoPrincipalModels) {
        this.context = context;
        this.videoPrincipalModels = videoPrincipalModels;
    }

    @NonNull
    @Override
    public HolderVideo onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.item_feed_header,parent,false);
        return new HolderVideo(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HolderVideo holder, int position) {
        MoviesModel model=videoPrincipalModels.get(position);
        try {
            Picasso.get().load(model.getImagenMovie()).resize(720,720).onlyScaleDown().into(holder.imageVideoPrincipal);

        }catch (Exception ex){
            Picasso.get().load(R.color.colorDeCarga).into(holder.imageVideoPrincipal);
        }
        holder.category.setText(new StringBuilder(model.getGenderMovie()).append(" | ").append(model.getTimeMovie()));


        holder.LinearShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ClassDialogs.shareMovieWithImage(context,holder.imageVideoPrincipal,model.getIdMovie(),model.getTitleMovie());
            }
        });

        holder.LinearInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                ClassDialogs.showBottomDetailsMovie(context,model);

            }
        });

        holder.LinearPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showVideoMovie(context,model.getVideoMovie());
            }
        });

    }

    @Override
    public int getItemCount() {

        return 1;
    }

    public class HolderVideo extends RecyclerView.ViewHolder{
        ImageView imageVideoPrincipal;
        LinearLayout LinearPlay,LinearInfo,LinearShare;
        TextView category;


        public HolderVideo(@NonNull  View itemView) {
            super(itemView);
            imageVideoPrincipal=itemView.findViewById(R.id.background_image);
            LinearPlay=itemView.findViewById(R.id.feed_play_button);
            LinearInfo=itemView.findViewById(R.id.feed_info_button);
            LinearShare=itemView.findViewById(R.id.linear_sahre_principal);
            category=itemView.findViewById(R.id.genero_text);

        }
    }
}
