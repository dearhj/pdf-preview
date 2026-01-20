package com.hcn.autouserguide;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TocAdapter extends RecyclerView.Adapter<TocAdapter.Holder> {

    public interface OnItemClick {
        void jump(int page);
    }

    private final List<TocItem> list;
    private final OnItemClick   listener;

    public TocAdapter(List<TocItem> list, OnItemClick listener) {
        this.list = list;
        this.listener = listener;
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView tv;
        Holder(View itemView) {
            super(itemView);
            tv = (TextView) itemView;
        }
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        TextView tv = new TextView(parent.getContext());
        tv.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));
        return new Holder(tv);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        TocItem item = list.get(position);
        h.tv.setText(item.getTitle());
        h.tv.setPadding(40 + item.getLevel() * 24, 16, 16, 16);
        h.tv.setOnClickListener(v ->
                listener.jump(item.getPageIdx()));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}