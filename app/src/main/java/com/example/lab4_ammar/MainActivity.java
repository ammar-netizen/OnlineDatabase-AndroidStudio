package com.example.lab4_ammar;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editTextName;
    Button buttonAdd;
    ListView listViewCourses;

    DatabaseReference databaseCourses;
    ArrayList<Course> courseList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        FirebaseApp.initializeApp(this);

        databaseCourses = FirebaseDatabase.getInstance().getReference("courses");

        editTextName = findViewById(R.id.editTextName);
        buttonAdd = findViewById(R.id.buttonAddData);
        listViewCourses = findViewById(R.id.ListViewCourses);

        courseList = new ArrayList<>();

        buttonAdd.setOnClickListener(v -> addCourse());

        // Firebase listener
        databaseCourses.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                courseList.clear();

                for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                    Course course = postSnapshot.getValue(Course.class);
                    courseList.add(course);
                }

                CourseList adapter = new CourseList(MainActivity.this, courseList);
                listViewCourses.setAdapter(adapter);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void addCourse() {
        String name = editTextName.getText().toString().trim();

        if (!TextUtils.isEmpty(name)) {
            String id = databaseCourses.push().getKey();
            Course course = new Course(id, name);
            databaseCourses.child(id).setValue(course);

            Toast.makeText(this, "Data added", Toast.LENGTH_LONG).show();
            editTextName.setText("");
        } else {
            Toast.makeText(this, "Please enter data", Toast.LENGTH_LONG).show();
        }
    }
}