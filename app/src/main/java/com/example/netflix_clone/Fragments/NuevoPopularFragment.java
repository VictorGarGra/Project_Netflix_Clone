package com.example.netflix_clone.Fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.netflix_clone.Activities.MainActivity;
import com.example.netflix_clone.Adapters.EstrenosAdapter;
import com.example.netflix_clone.Common.Common;
import com.example.netflix_clone.Models.EstrenosModel;
import com.example.netflix_clone.R;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NuevoPopularFragment extends Fragment {

//Estrenos
    EstrenosAdapter estrenosAdapter;
    List<EstrenosModel> estrenosModels;
    RecyclerView rvCommingSoonMovies;

    DatabaseReference reference;

    ShimmerFrameLayout shimmerFrameLayout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root =inflater.inflate(R.layout.fragment_nuevo_popular, container, false);

        rvCommingSoonMovies=root.findViewById(R.id.rvComingSoon);
        shimmerFrameLayout=root.findViewById(R.id.shimmer_coming_soon);
        reference= FirebaseDatabase.getInstance().getReference();

        loadEstrenos();



        return root;
    }

    private void loadEstrenos(){

        estrenosModels= new ArrayList<>();
        reference.child(Common.NODO_MOVIES)
                .child(Common.NODO_ESTRENOS)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {

                        estrenosModels.clear();

                        if (snapshot.exists()){

                            for (DataSnapshot postsnap:snapshot.getChildren()){
                                EstrenosModel model=postsnap.getValue(EstrenosModel.class);
                                estrenosModels.add(model);
                            }

                            estrenosAdapter=new EstrenosAdapter(getContext(),estrenosModels);
                            rvCommingSoonMovies.setAdapter(estrenosAdapter);

                        }
                        shimmerFrameLayout.stopShimmer();
                        shimmerFrameLayout.setVisibility(View.GONE);
                        rvCommingSoonMovies.setVisibility(View.VISIBLE);

                    }

                    @Override
                    public void onCancelled(@NonNull @NotNull DatabaseError error) {

                    }
                });


    }
}