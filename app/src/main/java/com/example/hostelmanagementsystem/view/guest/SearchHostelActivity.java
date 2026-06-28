package com.example.hostelmanagementsystem.view.guest;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelmanagementsystem.R;
import com.example.hostelmanagementsystem.view.adapters.HostelAdapter;
import java.util.ArrayList;
import java.util.List;

public class SearchHostelActivity extends AppCompatActivity {

    private HostelAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_hostel);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Search Hostels");
        }

        EditText etSearch = findViewById(R.id.etSearch);
        RecyclerView rvHostelResults = findViewById(R.id.rvHostelResults);

        List<String> data = new ArrayList<>();
        data.add("Baneshwor Boys Hostel");
        data.add("Kupondole Girls Hostel");
        data.add("Chabahil Budget Stay");

        adapter = new HostelAdapter(data);
        rvHostelResults.setLayoutManager(new LinearLayoutManager(this));
        rvHostelResults.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
