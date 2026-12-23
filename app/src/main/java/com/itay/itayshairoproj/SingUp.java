package com.itay.itayshairoproj;



import android.os.Bundle;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.QuickContactBadge;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.itay.itayshairoproj.model.User;

public class SingUp extends AppCompatActivity {

    TextInputEditText  etFullName, etEmail, etPassword;

    AutoCompleteTextView aCTvAgeGroup;
    Button btnSignUp;


    RadioButton rbOrder, rbWarehouse ;
    RadioGroup rg;

    private String email, password;
    private String fullName;
    private String ageGroup;
    private User.UserRole role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sing_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViesw();
    }

    private void initViesw() {

        etFullName=findViewById(R.id.etUsername);
        etEmail=findViewById(R.id.etEmail);
        aCTvAgeGroup=findViewById(R.id.actvAgeGroup);

       // etRole=findViewById(R.id.)
        etPassword=findViewById(R.id.etPassword);
        rg=findViewById(R.id.rgRole);
        rbOrder=findViewById(R.id.rbOrder);
        rbWarehouse=findViewById(R.id.rbWarehouse);

        btnSignUp=findViewById(R.id.btnRegister);

        //  האזנה לבחירת פריט מהרשימה
        aCTvAgeGroup.setOnItemClickListener((parent, view, position, id) -> {
            ageGroup = (String) parent.getItemAtPosition(position);

        });


        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                fullName=etFullName.getText().toString();
                email=etEmail.getText().toString();
                password=etPassword.getText()+"";


                int selectedId = rg.getCheckedRadioButtonId();

                if (selectedId == R.id.rbOrder) {

                    role= User.UserRole.MEMBER;
                    // המשתמש בחר ב"מזמין ציוד"
                } else if (selectedId == R.id.rbWarehouse) {
                    // המשתמש בחר ב"מחסנאי / ראש מחסן"
                    role= User.UserRole.WAREHOUSE_STAFF;

                }



                    User newUser= new User("jkjk",email,fullName,ageGroup,role);





            }
        });

    }
}