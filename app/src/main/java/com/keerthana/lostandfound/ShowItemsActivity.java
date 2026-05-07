package com.keerthana.lostandfound;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.List;

public class ShowItemsActivity extends AppCompatActivity {

    ListView listViewItems;
    Spinner spinnerFilter;
    DatabaseHelper dbHelper;
    List<LostFoundItem> itemList;
    ItemAdapter adapter;

    // "All" + same categories as create screen
    List<String> filterOptions = Arrays.asList(
            "All", "Electronics", "Pets",
            "Wallets", "Keys", "Bags", "Clothing", "Documents", "Other"
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show_items);

        listViewItems = findViewById(R.id.listViewItems);
        spinnerFilter = findViewById(R.id.spinnerFilter);
        dbHelper      = new DatabaseHelper(this);

        // Set up filter spinner
        ArrayAdapter<String> filterAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, filterOptions
        );
        filterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilter.setAdapter(filterAdapter);

        // Load all items initially
        loadItems("All");

        // Filter when spinner selection changes
        spinnerFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view,
                                       int position, long id) {
                String selected = filterOptions.get(position);
                loadItems(selected);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Tap a row → open detail screen
        listViewItems.setOnItemClickListener((parent, view, position, id) -> {
            LostFoundItem selected = itemList.get(position);
            Intent intent = new Intent(ShowItemsActivity.this, ItemDetailActivity.class);
            intent.putExtra("ITEM_ID",          selected.getId());
            intent.putExtra("ITEM_POST_TYPE",   selected.getPostType());
            intent.putExtra("ITEM_NAME",        selected.getName());
            intent.putExtra("ITEM_PHONE",       selected.getPhone());
            intent.putExtra("ITEM_DESCRIPTION", selected.getDescription());
            intent.putExtra("ITEM_DATE",        selected.getDate());
            intent.putExtra("ITEM_LOCATION",    selected.getLocation());
            intent.putExtra("ITEM_CATEGORY",    selected.getCategory());
            intent.putExtra("ITEM_IMAGE",       selected.getImagePath());
            intent.putExtra("ITEM_TIMESTAMP",   selected.getDateTimeStamp());
            startActivity(intent);
        });
    }

    private void loadItems(String category) {
        if (category.equals("All")) {
            itemList = dbHelper.getAllItems();
        } else {
            itemList = dbHelper.getItemsByCategory(category);
        }
        adapter = new ItemAdapter(this, itemList);
        listViewItems.setAdapter(adapter);
    }

    // Refresh list when returning from detail screen (after a delete)
    @Override
    protected void onResume() {
        super.onResume();
        String selected = spinnerFilter.getSelectedItem().toString();
        loadItems(selected);
    }
}