package com.example.netflix_clone.Fragments;

import android.app.AlertDialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.netflix_clone.Adapters.CapSerieAdapter;
import com.example.netflix_clone.Adapters.SeriesSeasonAdapter;
import com.example.netflix_clone.Common.Common;
import com.example.netflix_clone.Models.CapSeriesModel;
import com.example.netflix_clone.Models.SeasonsModel;
import com.example.netflix_clone.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class SerieDetailsFragment extends Fragment implements SeriesSeasonAdapter.EventListener{

    TextView temporadasSp;

    TextView titleSerieDetails,sinopsisSerieDetails,categorySerieDetails;
    ImageView imageSerieDetails,imageBackPrincipalHomeSeries;

    String idSerie="";
    LinearLayout containerTemps;

    //SEASON
    private SeriesSeasonAdapter seriesSeasonAdapter;
    private List<SeasonsModel>seriesSeasonModels;
    private DatabaseReference reference;

    //CAPS
    CapSerieAdapter capSerieAdapter;
    List<CapSeriesModel> capSeriesModels;
    RecyclerView rvAllCaps;
    ProgressBar progressBarCaps;

    AlertDialog dialog;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root =inflater.inflate(R.layout.fragment_serie_details, container, false);

        temporadasSp=root.findViewById(R.id.tempSerieSp);
        titleSerieDetails=root.findViewById(R.id.titleSerieDetails);
        sinopsisSerieDetails=root.findViewById(R.id.sinopsisSerieDetails);
        categorySerieDetails=root.findViewById(R.id.timeSerieDetails);
        imageSerieDetails=root.findViewById(R.id.imageSerieDetails);
        containerTemps=root.findViewById(R.id.linearContainerSeasons);
        rvAllCaps=root.findViewById(R.id.rvEpisodesxTemp);
        progressBarCaps=root.findViewById(R.id.progressBarCaps);
        imageBackPrincipalHomeSeries=root.findViewById(R.id.imageBackPrincipalHomeSerie);

        reference= FirebaseDatabase.getInstance().getReference();

        retrieveInfo();

        containerTemps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cargarTemporadas(idSerie);
            }
        });

        imageBackPrincipalHomeSeries.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().onBackPressed();
            }
        });



        return root;
    }

    private void cargarTemporadas(String idSerie) {

        View layout_dialog=LayoutInflater.from(getContext()).inflate(R.layout.layout_dialog_list_seasons,null);
        AlertDialog.Builder builder=new AlertDialog.Builder(getContext());
        builder.setView(layout_dialog);

        FloatingActionButton fabCloseSeasons;
        fabCloseSeasons=layout_dialog.findViewById(R.id.fabCloseSeasons);
        ProgressBar progressBar=layout_dialog.findViewById(R.id.progressbarSeasons);

        RecyclerView rvAllSeasons=layout_dialog.findViewById(R.id.rvListSeasons);

        seriesSeasonModels=new ArrayList<>();
        reference.child(Common.NODO_SERIES).child(String.valueOf(idSerie)).child(Common.NODO_TEMPORADAS).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {

                seriesSeasonModels.clear();

                if (snapshot.exists()){

                    for (DataSnapshot postsnap:snapshot.getChildren()){

                        SeasonsModel model=postsnap.getValue(SeasonsModel.class);
                        seriesSeasonModels.add(model);
                    }
                    seriesSeasonAdapter=new SeriesSeasonAdapter(getContext(),seriesSeasonModels,SerieDetailsFragment.this);
                }
                rvAllSeasons.setVisibility(View.VISIBLE);
                progressBar.setVisibility(View.GONE);

            }

            @Override
            public void onCancelled(@NonNull @NotNull DatabaseError error) {
                Toast.makeText(getContext(),""+error.getMessage(),Toast.LENGTH_SHORT).show();
            }
        });
        dialog=builder.create();
        dialog.show();
        fabCloseSeasons.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              dialog.dismiss();
            }
        });
        dialog.getWindow().setBackgroundDrawableResource(R.color.coloSemiTransparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
    }

    private void retrieveInfo() {
        Bundle bundle=this.getArguments();

        if (bundle!=null){
            idSerie=getArguments().getString("id");

            String title=getArguments().getString("title");
            String category=getArguments().getString("category");
            String sinopsis=getArguments().getString("sinopsis");
            String image=getArguments().getString("image");

            titleSerieDetails.setText(title);
            sinopsisSerieDetails.setText(sinopsis);
            categorySerieDetails.setText(category);
            Picasso.get().load(image).placeholder(R.color.colorDeCarga).resize(720,720).onlyScaleDown().into(imageSerieDetails);


        }
    }

    @Override
    public void onEventName(String nombre, String id) {
        temporadasSp.setText(nombre);
        cargarCapsXSeason(id);
        dialog.dismiss();
    }

    private void cargarCapsXSeason(String id) {

        progressBarCaps.setVisibility(View.VISIBLE);
        capSeriesModels=new ArrayList<>();



        reference.child(Common.NODO_SERIES)
                .child(String.valueOf(idSerie))
                .child(Common.NODO_TEMPORADAS)
                .child(String.valueOf(id))
                .child(Common.NODO_CAPITULOS)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
                        capSeriesModels.clear();
                        for (DataSnapshot postsnap:snapshot.getChildren()){
                            CapSeriesModel model=postsnap.getValue(CapSeriesModel.class);
                            capSeriesModels.add(model);
                        }

                            capSerieAdapter=new CapSerieAdapter(getContext(),capSeriesModels);
                            rvAllCaps.setAdapter(capSerieAdapter);

                        rvAllCaps.setVisibility(View.VISIBLE);
                        progressBarCaps.setVisibility(View.GONE);
                    }

                    @Override
                    public void onCancelled(@NonNull @NotNull DatabaseError error) {
                        Toast.makeText(getContext(),""+error.getMessage(),Toast.LENGTH_SHORT).show();

                    }
                });

    }
}