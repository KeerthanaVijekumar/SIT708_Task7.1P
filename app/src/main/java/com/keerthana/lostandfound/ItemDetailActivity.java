package com.keerthana.lostandfound;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.io.InputStream;

public class ItemDetailActivity extends AppCompatActivity {

    ImageView imgDetail;
    TextView tvPostType, tvName, tvPhone, tvCategory,
            tvDescription, tvDate, tvLocation, tvTimestamp;
    Button btnRemove;
    DatabaseHelper dbHelper;
    int itemId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_detail);

        // Link UI
        imgDetail     = findViewById(R.id.imgDetail);
        tvPostType    = findViewById(R.id.tvDetailPostType);
        tvName        = findViewById(R.id.tvDetailName);
        tvPhone       = findViewById(R.id.tvDetailPhone);
        tvCategory    = findViewById(R.id.tvDetailCategory);
        tvDescription = findViewById(R.id.tvDetailDescription);
        tvDate        = findViewById(R.id.tvDetailDate);
        tvLocation    = findViewById(R.id.tvDetailLocation);
        tvTimestamp   = findViewById(R.id.tvDetailTimestamp);
        btnRemove     = findViewById(R.id.btnRemove);

        dbHelper = new DatabaseHelper(this);

        // Receive data passed from ShowItemsActivity
        Bundle data = getIntent().getExtras();
        itemId = data.getInt("ITEM_ID");

        tvPostType.setText(data.getString("ITEM_POST_TYPE"));
        tvName.setText("Name: "        + data.getString("ITEM_NAME"));
        tvPhone.setText("Phone: "      + data.getString("ITEM_PHONE"));
        tvCategory.setText("Category: "+ data.getString("ITEM_CATEGORY"));
        tvDescription.setText("Description: " + data.getString("ITEM_DESCRIPTION"));
        tvDate.setText("Date: "        + data.getString("ITEM_DATE"));
        tvLocation.setText("Location: "+ data.getString("ITEM_LOCATION"));
        tvTimestamp.setText("Posted: " + data.getString("ITEM_TIMESTAMP"));

        // Load image
        try {
            Bitmap bitmap = BitmapFactory.decodeFile(data.getString("ITEM_IMAGE"));
            if (bitmap != null) {
                imgDetail.setImageBitmap(bitmap);
            } else {
                imgDetail.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        } catch (Exception e) {
            imgDetail.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        // Remove button — deletes from DB and goes back
        btnRemove.setOnClickListener(v -> {
            dbHelper.deleteItem(itemId);
            Toast.makeText(this, "Item removed", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}