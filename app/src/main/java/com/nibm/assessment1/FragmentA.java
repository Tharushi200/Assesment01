package com.nibm.assessment1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class FragmentA extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_a, container, false);

        Button btnGoToB = view.findViewById(R.id.btnGoToB);
        btnGoToB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentTransaction transaction =
                        getParentFragmentManager().beginTransaction();
                transaction.replace(R.id.fragmentContainer, new FragmentB());
                transaction.addToBackStack(null);
                transaction.commit();
            }
        });

        return view;
    }
}