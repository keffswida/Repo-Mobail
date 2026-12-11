package com.example.inimobail.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.inimobail.R;

import java.util.ArrayList;
import java.util.List;

public class recyclerViewAdapter extends RecyclerView.Adapter<recyclerViewAdapter.ViewHolder> {


    private List<String> listOfLLM = new ArrayList<>();

    public recyclerViewAdapter(List<String> listOfLLM) {
        this.listOfLLM = listOfLLM;
    }

    @NonNull
    @Override
    public recyclerViewAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(
                LayoutInflater.from(
                        parent.getContext()
                ).inflate(
                        R.layout.item_recycler,
                        parent,
                        false
                )
        );
    }

    @Override
    public void onBindViewHolder(@NonNull recyclerViewAdapter.ViewHolder holder, int position) {
        String llm = listOfLLM.get(position);
        holder.text1.setText(llm);
    }

    @Override
    public int getItemCount() {
        return listOfLLM.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView text1;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            text1 = itemView.findViewById(R.id.text1);
        }
    }
}
