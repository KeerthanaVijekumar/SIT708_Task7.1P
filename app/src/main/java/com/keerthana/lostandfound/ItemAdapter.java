package com.keerthana.lostandfound;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.io.InputStream;
import java.util.List;

public class ItemAdapter extends ArrayAdapter<LostFoundItem> {

    Context context;
    List<LostFoundItem> items;

    public ItemAdapter(Context context, List<LostFoundItem> items) {
        super(context, R.layout.item_row, items);
        this.context = context;
        this.items   = items;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_row, parent, false);
        }

        LostFoundItem item = items.get(position);

        ImageView imgThumb      = convertView.findViewById(R.id.imgRowThumb);
        TextView  tvRowTitle    = convertView.findViewById(R.id.tvRowTitle);
        TextView  tvRowCategory = convertView.findViewById(R.id.tvRowCategory);
        TextView  tvRowStamp    = convertView.findViewById(R.id.tvRowTimestamp);

        // Title = "[Lost] Description preview" or "[Found] ..."
        tvRowTitle.setText("[" + item.getPostType() + "] " + item.getDescription());
        tvRowCategory.setText(item.getCategory() + " · " + item.getLocation());
        tvRowStamp.setText("Posted: " + item.getDateTimeStamp());

        // Load thumbnail from stored URI
        try {
            Bitmap bitmap = BitmapFactory.decodeFile(item.getImagePath());
            if (bitmap != null) {
                imgThumb.setImageBitmap(bitmap);
            } else {
                imgThumb.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        } catch (Exception e) {
            imgThumb.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        return convertView;
    }
}