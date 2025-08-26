package com.example.netflix_clone.Activities;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.netflix_clone.Common.Common;
import com.example.netflix_clone.R;
import com.example.netflix_clone.Utils.ImageProvider;
import com.fxn.pix.Options;
import com.fxn.pix.Pix;
import com.fxn.utility.PermUtil;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.UploadTask;

import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import de.hdodenhof.circleimageview.CircleImageView;
import maes.tech.intentanim.CustomIntent;

public class LoginActivity extends AppCompatActivity {

    TextInputEditText edtEmail,edtPassword;
    CardView btnIngresar;

    TextView tvRegisterUser;

    String email="",password="";

    FirebaseAuth mAuth;
    DatabaseReference databaseReference;
    ProgressBar progressBar;
    ImageView arrowLogin;

    ImageProvider mImageProvider;
    Options mOptions;
    ArrayList<String> mReturnValues=new ArrayList<>();
    File mImageFile;
    CircleImageView imgProfile;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);

        if (Build.VERSION.SDK_INT>=21){
            SetWindowsFlag(this, WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, false);
            getWindow().setStatusBarColor(Color.TRANSPARENT);
        }

        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);

        mAuth=FirebaseAuth.getInstance();

        databaseReference= FirebaseDatabase.getInstance().getReference();

        mImageProvider=new ImageProvider();
        mOptions=Options.init()
                .setRequestCode(100)
                .setCount(1)
                .setFrontfacing(false)
                .setSpanCount(4)
                .setMode(Options.Mode.Picture)
                .setScreenOrientation(Options.SCREEN_ORIENTATION_PORTRAIT)
                .setPath("/pix/images");

        btnIngresar=findViewById(R.id.btnLogin);
        progressBar=findViewById(R.id.progressLogin);
        edtEmail=findViewById(R.id.edt_correo);
        edtPassword=findViewById(R.id.edt_password);
        arrowLogin=findViewById(R.id.arrowLogin);
        tvRegisterUser=findViewById(R.id.tvRegisterUser);
        btnIngresar.setOnClickListener(view -> {
            email=edtEmail.getText().toString().trim();
            password=edtPassword.getText().toString().trim();

            if (!email.isEmpty() && !password.isEmpty()){
                loginUser();
            }else{
                Toast.makeText(LoginActivity.this, "Complete todos los campos!", Toast.LENGTH_SHORT).show();

            }
        });
        tvRegisterUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openNewUser();
            }
        });

    }

    private void openNewUser() {

        MaterialAlertDialogBuilder builder=new MaterialAlertDialogBuilder(this);
        builder.setBackground(getResources().getDrawable(R.drawable.alert_dialog_bg));

        View itemView= LayoutInflater.from(this).inflate(R.layout.layout_add_user,null);

        EditText fullnameEt=itemView.findViewById(R.id.edt_register_fullname);
        EditText emailEt=itemView.findViewById(R.id.edt_register_correo);
        EditText passwordEt=itemView.findViewById(R.id.edt_register_password);
        imgProfile=itemView.findViewById(R.id.imageNewUser);

        imgProfile.setOnClickListener(view -> Pix.start(LoginActivity.this,mOptions));


        builder.setPositiveButton("REGISTRAR", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {

                mAuth.createUserWithEmailAndPassword(emailEt.getText().toString().trim(),passwordEt.getText().toString().trim())
                        .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                            @Override
                            public void onSuccess(AuthResult authResult) {

                                mImageProvider=new ImageProvider();
                                mImageProvider.save(LoginActivity.this,mImageFile).addOnCompleteListener(new OnCompleteListener<UploadTask.TaskSnapshot>() {
                                    @Override
                                    public void onComplete(@NonNull @NotNull Task<UploadTask.TaskSnapshot> task) {

                                        if (task.isSuccessful()){
                                            mImageProvider.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                                @Override
                                                public void onSuccess(Uri uri) {
                                                    String url=uri.toString();

                                                    HashMap<String,Object>hashMap=new HashMap<>();
                                                    hashMap.put("name",fullnameEt.getText().toString().trim());
                                                    hashMap.put("photo",url);
                                                    hashMap.put("email",emailEt.getText().toString().trim());
                                                    hashMap.put("id",String.valueOf(mAuth.getUid()));

                                                    databaseReference.child(Common.NODO_USUARIOS).child(String.valueOf(mAuth.getUid()))
                                                            .setValue(hashMap)
                                                            .addOnSuccessListener(unused -> Toast.makeText(LoginActivity.this, "Usuario registrado correctamente.",Toast.LENGTH_SHORT).show()).addOnFailureListener(new OnFailureListener() {
                                                        @Override
                                                        public void onFailure(@NonNull @NotNull Exception e) {
                                                            Toast.makeText(LoginActivity.this,""+e.getMessage(),Toast.LENGTH_SHORT).show();
                                                        }
                                                    });


                                                }
                                            });
                                        }else{
                                            Toast.makeText(LoginActivity.this,"No se pudo almacenar la imagen.", Toast.LENGTH_SHORT).show();
                                        }

                                    }
                                });

                            }
                        }).addOnFailureListener(e -> Toast.makeText(LoginActivity.this, ""+e.getMessage(),Toast.LENGTH_SHORT).show());



            }

        });

        builder.setNegativeButton("CANCELAR", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });

        builder.setView(itemView);
        builder.setCancelable(false);
        builder.show();


    }

    private void loginUser(){
        progressBar.setVisibility(View.VISIBLE);
        progressBar.setIndeterminate(true);
        arrowLogin.setVisibility(View.GONE);
        btnIngresar.setClickable(false);
        mAuth.signInWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull @NotNull Task<AuthResult> task) {

                if (task.isSuccessful()){
                    progressBar.setVisibility(View.GONE);
                    arrowLogin.setVisibility(View.VISIBLE);
                    startActivity(new Intent(LoginActivity.this,MainActivity.class));
                    CustomIntent.customType(LoginActivity.this,"fadein-to-fadeout");
                    finish();
                    Toast.makeText(LoginActivity.this, "Bienvenido "+mAuth.getCurrentUser().getEmail(), Toast.LENGTH_SHORT).show();
                }else{
                    progressBar.setVisibility(View.GONE);
                    arrowLogin.setVisibility(View.VISIBLE);
                    btnIngresar.setClickable(true);
                    Toast.makeText(LoginActivity.this, "No se pudo iniciar sesion", Toast.LENGTH_SHORT).show();

                }

            }
        });
    }

    @Override
    protected void onStart(){
        super.onStart();

        if(mAuth.getCurrentUser()!=null){
            startActivity(new Intent(LoginActivity.this,MainActivity.class));
            CustomIntent.customType(LoginActivity.this, "fadein-to-fadeout");
            finish();
        }
    }

    private void SetWindowsFlag(LoginActivity activity, final int Bits, boolean on) {

        Window win=activity.getWindow();
        WindowManager.LayoutParams winparams=win.getAttributes();
        if (on){
            winparams.flags |=Bits;
        }else{
            winparams.flags &=~Bits;
        }
        win.setAttributes(winparams);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable @org.jetbrains.annotations.Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode== Activity.RESULT_OK && requestCode==100){

        mReturnValues=data.getStringArrayListExtra(Pix.IMAGE_RESULTS);
        mImageFile=new File(mReturnValues.get(0));
        imgProfile.setImageBitmap(BitmapFactory.decodeFile(mImageFile.getAbsolutePath()));

    }

    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull @NotNull String[] permissions, @NonNull @NotNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        switch (requestCode) {
            case PermUtil
                    .REQUEST_CODE_ASK_MULTIPLE_PERMISSIONS: {
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    Pix.start(LoginActivity.this, mOptions);
                } else {
                    Toast.makeText(this, "Por favor, acepte los permisos de la camara.", Toast.LENGTH_SHORT).show();
                }
                return;
            }
        }

    }
}