package com.example.spcanteen;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Model.RegisterResponse;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    EditText idname, idemail, imgLoginPassword, edtLoginMobile, s_id;
    Button btnLogin, btnselect;
    TextView tvSignUp;
    ImageView imgprivew;
    private static final int PICK_IMAGE_REQUEST = 1;

    Bitmap selectedImageBitmap;
    File imageFile = null;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        idname = findViewById(R.id.idname);
        idemail = findViewById(R.id.idemail);
        imgLoginPassword = findViewById(R.id.imgLoginPassword);
        edtLoginMobile = findViewById(R.id.edtLoginMobile);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignUp = findViewById(R.id.tvSignUp);
        s_id = findViewById(R.id.s_id);
        btnselect = findViewById(R.id.btnselect);
        imgprivew = findViewById(R.id.imgprivew);


        tvSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(i);
            }
        });
        btnselect.setOnClickListener(v -> openGallery());

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = idname.getText().toString();
                String email = idemail.getText().toString();
                String mobile = edtLoginMobile.getText().toString();
                String pass = imgLoginPassword.getText().toString();
                String id = s_id.getText().toString();

                RequestBody nameBody = RequestBody.create(MediaType.parse("text/plain"), name);
                RequestBody emailBody = RequestBody.create(MediaType.parse("text/plain"), email);
                RequestBody mobileBody = RequestBody.create(MediaType.parse("text/plain"), mobile);
                RequestBody passwordBody = RequestBody.create(MediaType.parse("text/plain"), pass);
                RequestBody sIdBody = RequestBody.create(MediaType.parse("text/plain"), id);

// Convert image to Multipart
                RequestBody imageBody = RequestBody.create(MediaType.parse("image/*"), imageFile);
                MultipartBody.Part imagePart = MultipartBody.Part.createFormData("u_image", imageFile.getName(), imageBody);

// Call API
                Call<RegisterResponse> call = RetrofitClient.getInstance().getApi()
                        .userSignup(nameBody, emailBody, mobileBody, passwordBody, sIdBody, imagePart);

                    call.enqueue(new Callback<RegisterResponse>() {
                        @Override
                        public void onResponse(retrofit2.Call<RegisterResponse> call, Response<RegisterResponse> response) {
                            RegisterResponse registerResponse = response.body();
                            System.out.println("REGISTERRESPONSE" + registerResponse.getMessage());

                            if (registerResponse != null && registerResponse.equals("Not Inserted.")) {
                                Toast.makeText(RegisterActivity.this, "Not Inserted", Toast.LENGTH_SHORT).show();


                            } else {
                                Toast.makeText(RegisterActivity.this, "Register Successfully ", Toast.LENGTH_SHORT).show();

                                Intent i = new Intent(RegisterActivity.this, LoginActivity.class);
                                startActivity(i);
                                finish();
                            }

                        }

                        @Override
                        public void onFailure(Call<RegisterResponse> call, Throwable t) {
                            Toast.makeText(RegisterActivity.this, t.getMessage(), Toast.LENGTH_SHORT).show();

                        }
                    });

                }

        });
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            try {
                // Get image URI
                Uri imageUri = data.getData();
                imgprivew.setImageURI(imageUri); // Show image in ImageView

                // Convert URI to File
                imageFile = getFileFromUri(imageUri);
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show();
            }
        }
    }
    private File getFileFromUri(Uri uri) {
        File file = new File(getCacheDir(), "upload_image.jpg");
        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);
            OutputStream outputStream = new FileOutputStream(file);
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            outputStream.close();
            inputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return file;
    }

}