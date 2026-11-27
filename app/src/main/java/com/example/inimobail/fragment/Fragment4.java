package com.example.inimobail.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.inimobail.R;

public class Fragment4 extends Fragment {

    public Fragment4() {
        //
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(
                R.layout.fragment_4,
                container,
                false
        );

        Switch notifikasi = view.findViewById(R.id.switch_notifikasi);
        Switch belajar = view.findViewById(R.id.switch_belajar);

        notifikasi.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String pesan = isChecked ? "Notifikasi diaktifkan" : "Notifikasi dinonaktifkan";

            Toast.makeText(getContext(), pesan, Toast.LENGTH_SHORT).show();
        });

        belajar.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String pesan = isChecked ? "Mode belajar aktif" : "Mode belajar nonaktif";

            Toast.makeText(getContext(), pesan, Toast.LENGTH_SHORT).show();
        });

        return view;
    }

}
