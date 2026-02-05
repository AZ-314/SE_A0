package com.example.myfirstapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.myfirstapp.databinding.FragmentFirstBinding;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding;

    TextView showCountTextView ;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

       View fragmentFirstLayout = binding.getRoot() ;
       showCountTextView = fragmentFirstLayout.findViewById(R.id.textview_first) ;

       return fragmentFirstLayout ;
    }

    private void countMe(View v)
    {
        String countString = showCountTextView( getText().toString()) ;
        Integer count = Integer.parseInt(countString) ;
        count++ ;
        showCountTextView.setText( count.toString() ) ;

    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        view.findViewById(R.id.toast_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast myToast = Toast.makeText( getActivity(), "Hello! I'm a toast message", Toast.LENGTH_SHORT) ;
                myToast.show() ;
            }
        });
        view.findViewById(R.id.count_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                countMe(v) ;
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}