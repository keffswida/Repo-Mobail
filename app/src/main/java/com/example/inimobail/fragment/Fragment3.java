package com.example.inimobail.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.inimobail.R;

public class Fragment3 extends Fragment {

    public Fragment3() {
        //
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_3,
                container,
                false
        );

        EditText angka1 = view.findViewById(R.id.input_angka1);
        EditText angka2 = view.findViewById(R.id.input_angka2);
        Button btnHitung = view.findViewById(R.id.btn_hitung);
        TextView hasil = view.findViewById(R.id.txt_hasil);

        btnHitung.setOnClickListener(v -> {
            String nilai1 = angka1.getText().toString();
            String nilai2 = angka2.getText().toString();

            if (nilai1.isEmpty() || nilai2.isEmpty()) {
                Toast.makeText(getContext(),
                        "Masukkan kedua angka!",
                        Toast.LENGTH_SHORT).show();
            } else {
                double a = Double.parseDouble(nilai1);
                double b = Double.parseDouble(nilai2);
            }
        });

        return view;
    }

}
