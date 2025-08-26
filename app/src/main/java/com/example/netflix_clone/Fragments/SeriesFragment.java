package com.example.netflix_clone.Fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.example.netflix_clone.Adapters.AllSeriesAdapter;
import com.example.netflix_clone.Adapters.MoviesCategoriesAdapter;
import com.example.netflix_clone.Common.Common;
import com.example.netflix_clone.Models.MoviesCategoriesModel;
import com.example.netflix_clone.Models.SeriesModel;
import com.example.netflix_clone.R;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SeriesFragment extends Fragment implements MoviesCategoriesAdapter.EventListener {

    //SERIES
    private AllSeriesAdapter seriesAdapter;
    private List<SeriesModel> seriesModels;
    private RecyclerView rvAllSeries;

    //CATEGORIAS
    private MoviesCategoriesAdapter moviesCategoriesAdapter;
    private List<MoviesCategoriesModel> moviesCategoriesModels;

    private ShimmerFrameLayout shimmerFrameLayout;

    private DatabaseReference reference;

    private LinearLayout linearCategorySelection;
    private EditText searchSeriesEt;
    private ImageView searchSerieIcon,imageBackPrincipalHomeSeries;
    private TextView titleTextGeneral,titleTextCategories;

    AlertDialog dialog;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root= inflater.inflate(R.layout.fragment_series, container, false);


        reference= FirebaseDatabase.getInstance().getReference();
        linearCategorySelection=root.findViewById(R.id.linearCategorySelectionSeries);
        searchSeriesEt=root.findViewById(R.id.searchSeriesEt);
        searchSerieIcon=root.findViewById(R.id.search_all_icon_series);
        titleTextGeneral=root.findViewById(R.id.textOfItemsSeries);
        titleTextCategories=root.findViewById(R.id.tvCategorySelectedSeries);
        rvAllSeries=root.findViewById(R.id.rvAllSeries);
        shimmerFrameLayout=root.findViewById(R.id.shimmer_series);
        imageBackPrincipalHomeSeries=root.findViewById(R.id.imageBackPrincipalHomeFromSeries);
        rvAllSeries.setLayoutManager(new GridLayoutManager(getContext(), 3));

        showAllSeries();

        searchSerieIcon.setOnClickListener(view -> {
            titleTextGeneral.setVisibility(View.GONE);
            searchSeriesEt.setVisibility(View.VISIBLE);
            searchSeriesEt.requestFocus();
            InputMethodManager imm=(InputMethodManager)getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(searchSeriesEt,InputMethodManager.SHOW_IMPLICIT);
        });

        searchSeriesEt.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence s, int i, int i1, int i2) {

                try {
                    seriesAdapter.getFilter().filter(s);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        linearCategorySelection.setOnClickListener(view -> showDialogCategories());

        imageBackPrincipalHomeSeries.setOnClickListener(view -> getActivity().onBackPressed());

        return root;
    }

    private void showAllSeries() {
        seriesModels=new ArrayList<>();
        reference.child(Common.NODO_SERIES).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
                seriesModels.clear();
                if (snapshot.exists()){
                    for (DataSnapshot postnap:snapshot.getChildren()){
                        SeriesModel model=postnap.getValue(SeriesModel.class);
                        seriesModels.add(model);
                        Collections.shuffle(seriesModels);
                    }
                    seriesAdapter=new AllSeriesAdapter(getContext(),seriesModels);
                    rvAllSeries.setAdapter(seriesAdapter);
                }
                shimmerFrameLayout.stopShimmer();
                shimmerFrameLayout.setVisibility(View.GONE);
                rvAllSeries.setVisibility(View.VISIBLE);
            }

            @Override
            public void onCancelled(@NonNull @NotNull DatabaseError error) {

            }
        });

    }

    private void showDialogCategories() {

        View layout_dialog=LayoutInflater.from(getContext()).inflate(R.layout.layout_dialog_list_categories,null);
        androidx.appcompat.app.AlertDialog.Builder builder=new androidx.appcompat.app.AlertDialog.Builder(getContext());
        builder.setView(layout_dialog);

        FloatingActionButton fabCloseCategories;
        fabCloseCategories=layout_dialog.findViewById(R.id.fabCloseCategories);

        RecyclerView rvAllCategories=layout_dialog.findViewById(R.id.rvListCategories);
        ProgressBar progressBar=layout_dialog.findViewById(R.id.progressBarCategories);

        moviesCategoriesModels=new ArrayList<>();

        reference.child(Common.NODO_MOVIES)
                .child(Common.NODO_MOVIES_CATEGORIES)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
                        moviesCategoriesModels.clear();

                        if (snapshot.exists()){

                            for (DataSnapshot postsnap:snapshot.getChildren()){
                                MoviesCategoriesModel model=postsnap.getValue(MoviesCategoriesModel.class);
                                moviesCategoriesModels.add(model);
                            }

                            moviesCategoriesAdapter=new MoviesCategoriesAdapter(getContext(),moviesCategoriesModels, SeriesFragment.this);
                            rvAllCategories.setAdapter(moviesCategoriesAdapter);
                        }
                        progressBar.setVisibility(View.GONE);
                        rvAllCategories.setVisibility(View.VISIBLE);
                    }

                    @Override
                    public void onCancelled(@NonNull @NotNull DatabaseError error) {

                    }
                });

        dialog=builder.create();
        dialog.show();

        fabCloseCategories.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });

        dialog.getWindow().setBackgroundDrawableResource(R.color.coloSemiTransparent);
        dialog.getWindow().setGravity(Gravity.CENTER);

    }


    @Override
    public void onEventName(String nombre) {
        titleTextCategories.setText(nombre);
        Common.setCategorySelect(nombre.toUpperCase());
        seriesAdapter.getFilter().filter(searchSeriesEt.getText().toString());
        dialog.dismiss();
    }
}