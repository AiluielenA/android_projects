package com.example.newsfeedapp;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class NewsAdapter extends ArrayAdapter<String> {

    private final Activity context;
    private final String[] titles;
    private final int[] images;

    public NewsAdapter(Activity context, String[] titles, int[] images) {
        super(context, R.layout.list_item_news, titles);
        this.context = context;
        this.titles = titles;
        this.images = images;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View rowView = inflater.inflate(R.layout.list_item_news, null, true);

        ImageView imageView = rowView.findViewById(R.id.newsImage);
        TextView textView = rowView.findViewById(R.id.newsTitle);

        textView.setText(titles[position]);
        imageView.setImageResource(images[position]);

        return rowView;
    }
}
