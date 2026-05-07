package com.keerthana.lostandfound;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CreateAdvertActivity extends AppCompatActivity {

    RadioGroup radioGroupPostType;
    RadioButton radioLost, radioFound;
    EditText etName, etPhone, etDescription, etDate, etLocation;
    Spinner spinnerCategory;
    Button btnSelectImage, btnSave;
    ImageView imgPreview;

    // This will store the INTERNAL path after we copy the image
    String selectedImagePath = "";

    DatabaseHelper dbHelper;

    List<String> categories = Arrays.asList(
            "Select Category", "Electronics", "Pets",
            "Wallets", "Keys", "Bags", "Clothing", "Documents", "Other"
    );

    ActivityResultLauncher<Intent> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK
                        && result.getData() != null
                        && result.getData().getData() != null) {

                    Uri imageUri = result.getData().getData();

                    try {
                        // Copy image into app's private storage — no permission issues
                        InputStream inputStream = getContentResolver().openInputStream(imageUri);
                        String fileName = "img_" + System.currentTimeMillis() + ".jpg";
                        File outputFile = new File(getFilesDir(), fileName);
                        FileOutputStream fos = new FileOutputStream(outputFile);

                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = inputStream.read(buffer)) > 0) {
                            fos.write(buffer, 0, length);
                        }

                        fos.close();
                        inputStream.close();

                        // Save the internal file path
                        selectedImagePath = outputFile.getAbsolutePath();

                        // Show preview
                        Bitmap bitmap = BitmapFactory.decodeFile(selectedImagePath);
                        imgPreview.setImageBitmap(bitmap);
                        imgPreview.setVisibility(android.view.View.VISIBLE);

                        Toast.makeText(this, "Image selected", Toast.LENGTH_SHORT).show();

                    } catch (Exception e) {
                        Toast.makeText(this, "Failed to load image: " + e.getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_advert);

        radioGroupPostType = findViewById(R.id.radioGroupPostType);
        radioLost          = findViewById(R.id.radioLost);
        radioFound         = findViewById(R.id.radioFound);
        etName             = findViewById(R.id.etName);
        etPhone            = findViewById(R.id.etPhone);
        etDescription      = findViewById(R.id.etDescription);
        etDate             = findViewById(R.id.etDate);
        etLocation         = findViewById(R.id.etLocation);
        spinnerCategory    = findViewById(R.id.spinnerCategory);
        btnSelectImage     = findViewById(R.id.btnSelectImage);
        btnSave            = findViewById(R.id.btnSave);
        imgPreview         = findViewById(R.id.imgPreview);

        dbHelper = new DatabaseHelper(this);

        // Category spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, categories
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        // Image picker
        btnSelectImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            imagePickerLauncher.launch(intent);
        });

        btnSave.setOnClickListener(v -> saveItem());
    }

    private void saveItem() {
        // Read post type directly from selected radio button
        int selectedId = radioGroupPostType.getCheckedRadioButtonId();
        RadioButton selectedRadio = findViewById(selectedId);
        String postType = selectedRadio.getText().toString();

        String name        = etName.getText().toString().trim();
        String phone       = etPhone.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String date        = etDate.getText().toString().trim();
        String location    = etLocation.getText().toString().trim();
        String category    = spinnerCategory.getSelectedItem().toString();

        // Validate
        if (name.isEmpty() || phone.isEmpty() || description.isEmpty()
                || date.isEmpty() || location.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (category.equals("Select Category")) {
            Toast.makeText(this, "Please select a category", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedImagePath.isEmpty()) {
            Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show();
            return;
        }

        // Auto timestamp
        String dateTimeStamp = new SimpleDateFormat(
                "dd MMM yyyy, hh:mm a", Locale.getDefault()
        ).format(new Date());

        LostFoundItem item = new LostFoundItem(
                postType, name, phone, description,
                date, location, category, selectedImagePath, dateTimeStamp
        );

        boolean saved = dbHelper.insertItem(item);

        if (saved) {
            Toast.makeText(this, "Item posted successfully!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Something went wrong. Try again.", Toast.LENGTH_SHORT).show();
        }
    }
}