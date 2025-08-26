package com.example.netflix_clone.Fragments;

import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.netflix_clone.Adapters.HomeMoviesAdapter;
import com.example.netflix_clone.Adapters.MoviesTop10Adapter;
import com.example.netflix_clone.Adapters.VariadosMoviesAdapter;
import com.example.netflix_clone.Adapters.VideoPrincipalAdapter;
import com.example.netflix_clone.Common.Common;
import com.example.netflix_clone.Models.MoviesModel;
import com.example.netflix_clone.R;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import okhttp3.internal.cache.DiskLruCache;

public class HomeFragment extends Fragment {
    RecyclerView rvFeedHeader,rvTendecias,rvAnimes,rvVariados,rvAccion,rvTop10,rvComedia;

    //Feed Header
    VideoPrincipalAdapter videoPrincipalAdapter;
    List<MoviesModel> moviesModelList;

    //ADAPTERS
    HomeMoviesAdapter moviesAdapter;
    VariadosMoviesAdapter variadosMoviesAdapter;
    MoviesTop10Adapter moviesTop10Adapter;

    //MODELS
    List<MoviesModel> moviesTendeciasModels,moviesAnimesModels,moviesVariadosModels,moviesAccionModels,
            moviesTop10Models,moviesComediaModels;

    //SHIMMERS
    ShimmerFrameLayout shimmerFeedHeader,shimmerTendencias,shimmerAnimes,shimmerVariados,shimmerAccion,
    shimmerTop10,shimmerComedia;

    //LINEAR CONTAINERS
    LinearLayout LinearTendencias,LinearAnimes,LinearVariados,LinearAccion,
    LinearTop10, LinearComedia;



    //Firebase
    DatabaseReference databaseReference;

    NestedScrollView nestedScrolling;

    CollapsingToolbarLayout ctl;
    AppBarLayout app_bar;
    LinearLayout stickbar_layout;
    TextView tvPeliculasHome,tvSeriesHome;




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_home, container,false);

        rvFeedHeader=root.findViewById(R.id.rv_feed_header);
        rvTendecias=root.findViewById(R.id.rvTendencias);
        rvAnimes=root.findViewById(R.id.rvAnimes);
        rvVariados=root.findViewById(R.id.rvVaraidos);
        rvAccion=root.findViewById(R.id.rvAccion);
        rvTop10=root.findViewById(R.id.rvTop10);
        rvComedia=root.findViewById(R.id.rvComedia);

        shimmerTendencias=root.findViewById(R.id.shimmer_home_tendencias);
        shimmerFeedHeader=root.findViewById(R.id.shimmer_home_feed);
        shimmerAnimes=root.findViewById(R.id.shimmer_home_animes);
        shimmerVariados=root.findViewById(R.id.shimmer_home_variados);
        shimmerAccion=root.findViewById(R.id.shimmer_home_accion);
        shimmerTop10=root.findViewById(R.id.shimmer_home_top10);
        shimmerComedia=root.findViewById(R.id.shimmer_home_comedia);

        LinearTendencias=root.findViewById(R.id.LinearTendecias);
        LinearAnimes=root.findViewById(R.id.LinearAnimes);
        LinearVariados=root.findViewById(R.id.LinearVariados);
        LinearAccion=root.findViewById(R.id.LinearAccion);
        LinearTop10=root.findViewById(R.id.LinearTop10);
        LinearComedia=root.findViewById(R.id.LinearComedia);

        ctl=root.findViewById(R.id.ctl);
        app_bar=root.findViewById(R.id.app_bar);
        stickbar_layout=root.findViewById(R.id.stickbar_layout);
        nestedScrolling=root.findViewById(R.id.nestedScrolling);
        tvPeliculasHome=root.findViewById(R.id.tvPeliculasHome);
        tvSeriesHome=root.findViewById(R.id.tvSeriesHome);



        databaseReference= FirebaseDatabase.getInstance().getReference();

        ctl.setStatusBarScrimColor(Color.TRANSPARENT);
        app_bar.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
            @Override
            public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
                float porcentage=1-((float)Math.abs(verticalOffset)/appBarLayout.getTotalScrollRange());
                ctl.setAlpha(porcentage);
                stickbar_layout.setAlpha((float)Math.abs(verticalOffset)/appBarLayout.getTotalScrollRange());
            }
        });


        loadPrincipalVideo();
        showMoviesTendencias();
        showMoviesAnimes();
        showMoviesVaraidos();
        showMoviesAccion();
        showMoviesTop10();
        showMoviesComedia();

        FragmentManager fragmentManager=getActivity().getSupportFragmentManager();
        final Fragment moviesAllFragment=new MoviesFragment();
        final Fragment seriesAllFragment=new SeriesFragment();

        tvPeliculasHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FragmentTransaction fragmentTransaction=fragmentManager.beginTransaction();
                fragmentTransaction.replace(R.id.fragment_container,moviesAllFragment).addToBackStack(null).commit();

            }
        });

        tvSeriesHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FragmentTransaction fragmentTransaction=fragmentManager.beginTransaction();
                fragmentTransaction.replace(R.id.fragment_container,seriesAllFragment).addToBackStack(null).commit();
            }
        });


        return root;
    }
    public void loadPrincipalVideo(){
        moviesModelList=new ArrayList<>();

        databaseReference.child(Common.NODO_MOVIES).child(Common.NODO_GENERAL).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                if (snapshot.exists()){
                    moviesModelList.clear();
                    for (DataSnapshot postsnap:snapshot.getChildren()){
                        MoviesModel model=postsnap.getValue(MoviesModel.class);
                        moviesModelList.add(model);
                        Collections.shuffle(moviesModelList);
                    }
                    videoPrincipalAdapter=new VideoPrincipalAdapter(getContext(),moviesModelList);
                    rvFeedHeader.setAdapter(videoPrincipalAdapter);
                    shimmerFeedHeader.stopShimmer();
                    shimmerFeedHeader.setVisibility(View.GONE);
                    rvFeedHeader.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onCancelled(@NonNull  DatabaseError error) {

            }
        });


    }

    public void showMoviesTendencias(){

            moviesTendeciasModels=new ArrayList<>();
            databaseReference.child(Common.NODO_MOVIES)
                    .child(Common.NODO_GENERAL)
            .orderByChild(Common.ELEMENTO_NODO_CATEGORIA)
            .equalTo(Common.CATEGORY_TENDENCIAS)
                    .addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull  DataSnapshot snapshot) {
                            if (snapshot.exists()){
                                moviesTendeciasModels.clear();

                                for (DataSnapshot postsnap:snapshot.getChildren()){
                                    MoviesModel model=postsnap.getValue(MoviesModel.class);
                                    moviesTendeciasModels.add(model);
                                    Collections.shuffle(moviesTendeciasModels);
                                }

                                moviesAdapter=new HomeMoviesAdapter(getContext(),moviesTendeciasModels);
                                rvTendecias.setAdapter(moviesAdapter);

                                shimmerTendencias.stopShimmer();
                                shimmerTendencias.setVisibility(View.GONE);

                                if (Integer.parseInt(String.valueOf(snapshot.getChildrenCount()))>0){

                                    LinearTendencias.setVisibility(View.VISIBLE);

                                }else {
                                    LinearTendencias.setVisibility(View.GONE);
                                }
                            }else {
                                shimmerTendencias.stopShimmer();
                                shimmerTendencias.setVisibility(View.GONE);
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull  DatabaseError error) {

                        }
                    });

    }

    public void showMoviesAnimes(){

        moviesAnimesModels=new ArrayList<>();
        databaseReference.child(Common.NODO_MOVIES)
                .child(Common.NODO_GENERAL)
                .orderByChild(Common.ELEMENTO_NODO_CATEGORIA)
                .equalTo(Common.CATEGORY_ANIMES)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull  DataSnapshot snapshot) {
                        if (snapshot.exists()){
                            moviesAnimesModels.clear();

                            for (DataSnapshot postsnap:snapshot.getChildren()){
                                MoviesModel model=postsnap.getValue(MoviesModel.class);
                                moviesAnimesModels.add(model);
                                Collections.shuffle(moviesAnimesModels);
                            }

                            moviesAdapter=new HomeMoviesAdapter(getContext(),moviesAnimesModels);
                            rvAnimes.setAdapter(moviesAdapter);

                            shimmerAnimes.stopShimmer();
                            shimmerAnimes.setVisibility(View.GONE);

                            if (Integer.parseInt(String.valueOf(snapshot.getChildrenCount()))>0){

                                LinearAnimes.setVisibility(View.VISIBLE);

                            }else {
                                LinearAnimes.setVisibility(View.GONE);
                            }
                        }else {
                            shimmerAnimes.stopShimmer();
                            shimmerAnimes.setVisibility(View.GONE);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull  DatabaseError error) {

                    }
                });

    }

    public void showMoviesVaraidos(){
        moviesVariadosModels=new ArrayList<>(0);
        databaseReference.child(Common.NODO_MOVIES)
                .child(Common.NODO_GENERAL)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        if (snapshot.exists()) {
                            moviesVariadosModels.clear();

                            for (DataSnapshot postsnap : snapshot.getChildren()) {
                                MoviesModel model = postsnap.getValue(MoviesModel.class);
                                moviesVariadosModels.add(model);
                                Collections.shuffle(moviesVariadosModels);
                            }

                            variadosMoviesAdapter = new VariadosMoviesAdapter(getContext(), moviesVariadosModels);
                            rvVariados.setAdapter(variadosMoviesAdapter);

                            shimmerVariados.stopShimmer();
                            shimmerVariados.setVisibility(View.GONE);

                            if (Integer.parseInt(String.valueOf(snapshot.getChildrenCount()))>0){
                                LinearVariados.setVisibility(View.VISIBLE);
                            }else{
                                LinearVariados.setVisibility(View.GONE);}

                        }else{
                            shimmerVariados.stopShimmer();
                            shimmerVariados.setVisibility(View.GONE);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
    }

    public void showMoviesAccion(){

        moviesAccionModels=new ArrayList<>();
        databaseReference.child(Common.NODO_MOVIES)
                .child(Common.NODO_GENERAL)
                .orderByChild(Common.ELEMENTO_NODO_CATEGORIA)
                .equalTo(Common.CATEGORY_ACCION)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull  DataSnapshot snapshot) {
                        if (snapshot.exists()){
                            moviesAccionModels.clear();

                            for (DataSnapshot postsnap:snapshot.getChildren()){
                                MoviesModel model=postsnap.getValue(MoviesModel.class);
                                moviesAccionModels.add(model);
                                Collections.shuffle(moviesAccionModels);
                            }

                            moviesAdapter=new HomeMoviesAdapter(getContext(),moviesAccionModels);
                            rvAccion.setAdapter(moviesAdapter);

                            shimmerAccion.stopShimmer();
                            shimmerAccion.setVisibility(View.GONE);

                            if (Integer.parseInt(String.valueOf(snapshot.getChildrenCount()))>0){

                                LinearAccion.setVisibility(View.VISIBLE);

                            }else {
                                LinearAccion.setVisibility(View.GONE);
                            }
                        }else {
                            shimmerAccion.stopShimmer();
                            shimmerAccion.setVisibility(View.GONE);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull  DatabaseError error) {

                    }
                });

    }

    public void showMoviesTop10(){
        moviesTop10Models=new ArrayList<>();
        databaseReference.child(Common.NODO_MOVIES)
                .child(Common.NODO_MOVIES_TOPTEN)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
                        if (snapshot.exists()){
                            moviesTop10Models.clear();

                            for (DataSnapshot postsnap:snapshot.getChildren()){
                                MoviesModel model=postsnap.getValue(MoviesModel.class);
                                moviesTop10Models.add(model);
                            }
                            moviesTop10Adapter=new MoviesTop10Adapter(getContext(),moviesTop10Models);
                            rvTop10.setAdapter(moviesTop10Adapter);

                            shimmerTop10.stopShimmer();
                            shimmerTop10.setVisibility(View.GONE);

                            if (Integer.parseInt(String.valueOf(snapshot.getChildrenCount()))>0){

                                LinearTop10.setVisibility(View.VISIBLE);

                            }else {
                                LinearTop10.setVisibility(View.GONE);
                            }
                        }else {
                            shimmerTop10.stopShimmer();
                            shimmerTop10.setVisibility(View.GONE);
                        }
                        }


                    @Override
                    public void onCancelled(@NonNull @NotNull DatabaseError error) {

                    }
                });
    }

    public void showMoviesComedia(){

        moviesComediaModels=new ArrayList<>();
        databaseReference.child(Common.NODO_MOVIES)
                .child(Common.NODO_GENERAL)
                .orderByChild(Common.ELEMENTO_NODO_CATEGORIA)
                .equalTo(Common.CATEGORY_COMEDIA)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull  DataSnapshot snapshot) {
                        if (snapshot.exists()){
                            moviesComediaModels.clear();

                            for (DataSnapshot postsnap:snapshot.getChildren()){
                                MoviesModel model=postsnap.getValue(MoviesModel.class);
                                moviesComediaModels.add(model);
                                Collections.shuffle(moviesComediaModels);
                            }

                            moviesAdapter=new HomeMoviesAdapter(getContext(),moviesComediaModels);
                            rvComedia.setAdapter(moviesAdapter);

                            shimmerComedia.stopShimmer();
                            shimmerComedia.setVisibility(View.GONE);

                            if (Integer.parseInt(String.valueOf(snapshot.getChildrenCount()))>0){

                                LinearComedia.setVisibility(View.VISIBLE);

                            }else {
                                LinearComedia.setVisibility(View.GONE);
                            }
                        }else {
                            shimmerComedia.stopShimmer();
                            shimmerComedia.setVisibility(View.GONE);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull  DatabaseError error) {

                    }
                });

    }




}