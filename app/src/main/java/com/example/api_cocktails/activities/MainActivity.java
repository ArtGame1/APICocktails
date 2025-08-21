package com.example.api_cocktails.activities;

import static com.example.api_cocktails.R.id.button_a;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.api_cocktails.R;
import com.example.api_cocktails.activities.data.CocktailAdapter;
import com.example.api_cocktails.activities.model.Cocktail;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private RecyclerView recyclerView;
    private CocktailAdapter cocktailAdapter;
    private ArrayList<Cocktail> cocktails;
    private RequestQueue requestQueue;
    private AdView mAdView;
    private Button button_a;
    private Button button_b;
    private Button button_c;
    private Button button_d;
    private Button button_e;
    private Button button_f;
    private Button button_g;
    private Button button_h;
    private Button button_k;
    private Button button_l;
    private Button button_m;
    private Button button_n;
    private Button button_o;
    private Button button_p;
    private Button button_q;
    private Button button_r;
    private Button button_i;
    private Button button_j;
    private Button button_s;
    private Button button_y;
    private Button button_t;
    private Button button_v;
    private Button button_w;
    private Button button_z;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(@NonNull InitializationStatus initializationStatus) {

            }
        });

        mAdView = findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);


        recyclerView = findViewById(R.id.RecyclerView);
        recyclerView.hasFixedSize();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        cocktails = new ArrayList<>();
        requestQueue = Volley.newRequestQueue(this);

        button_a = findViewById(R.id.button_a);
        button_b = findViewById(R.id.button_b);
        button_c = findViewById(R.id.button_c);
        button_d = findViewById(R.id.button_d);
        button_e = findViewById(R.id.button_e);
        button_f = findViewById(R.id.button_f);
        button_g = findViewById(R.id.button_g);
        button_h = findViewById(R.id.button_h);
        button_i = findViewById(R.id.button_i);
        button_j = findViewById(R.id.button_j);
        button_k = findViewById(R.id.button_k);
        button_l = findViewById(R.id.button_l);
        button_m = findViewById(R.id.button_m);
        button_n = findViewById(R.id.button_n);
        button_o = findViewById(R.id.button_o);
        button_p = findViewById(R.id.button_p);
        button_q = findViewById(R.id.button_q);
        button_r = findViewById(R.id.button_r);
        button_s = findViewById(R.id.button_s);
        button_t = findViewById(R.id.button_t);
        button_v = findViewById(R.id.button_v);
        button_w = findViewById(R.id.button_w);
        button_y = findViewById(R.id.button_y);
        button_z = findViewById(R.id.button_z);


        button_a.setOnClickListener(this);
        button_b.setOnClickListener(this);
        button_c.setOnClickListener(this);
        button_d.setOnClickListener(this);
        button_e.setOnClickListener(this);
        button_f.setOnClickListener(this);
        button_g.setOnClickListener(this);
        button_h.setOnClickListener(this);
        button_i.setOnClickListener(this);
        button_j.setOnClickListener(this);
        button_k.setOnClickListener(this);
        button_l.setOnClickListener(this);
        button_m.setOnClickListener(this);
        button_n.setOnClickListener(this);
        button_o.setOnClickListener(this);
        button_p.setOnClickListener(this);
        button_q.setOnClickListener(this);
        button_r.setOnClickListener(this);
        button_s.setOnClickListener(this);
        button_t.setOnClickListener(this);
        button_v.setOnClickListener(this);
        button_w.setOnClickListener(this);
        button_y.setOnClickListener(this);
        button_z.setOnClickListener(this);


        getCocktails();
    }

    private void getCocktails() {
        String url = "https://www.thecocktaildb.com/api/json/v1/1/random.php";

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            JSONArray jsonArray = response.getJSONArray("drinks");

                            for (int i = 0; i < jsonArray.length(); i++) {

                                JSONObject jsonObject = jsonArray.getJSONObject(i);

                                String title = jsonObject.getString("strDrink");
                                String pictureUrl = jsonObject.getString("strDrinkThumb");
                                String category = jsonObject.getString("strCategory");
                                String instructions = jsonObject.getString("strInstructions");

                                String [] ingredients = new String[15];
                                String strIngredient1 = jsonObject.getString("strIngredient1");
                                ingredients[0] = strIngredient1;
                                String strIngredient2 = jsonObject.getString("strIngredient2");
                                ingredients[1] = strIngredient2;
                                String strIngredient3 = jsonObject.getString("strIngredient3");
                                ingredients[2] = strIngredient3;
                                String strIngredient4 = jsonObject.getString("strIngredient4");
                                ingredients[3] = strIngredient4;
                                String strIngredient5 = jsonObject.getString("strIngredient5");
                                ingredients[4] = strIngredient5;
                                String strIngredient6 = jsonObject.getString("strIngredient6");
                                ingredients[5] = strIngredient6;
                                String strIngredient7 = jsonObject.getString("strIngredient7");
                                ingredients[6] = strIngredient7;
                                String strIngredient8 = jsonObject.getString("strIngredient8");
                                ingredients[7] = strIngredient8;
                                String strIngredient9 = jsonObject.getString("strIngredient9");
                                ingredients[8] = strIngredient9;
                                String strIngredient10 = jsonObject.getString("strIngredient10");
                                ingredients[9] = strIngredient10;
                                String strIngredient11 = jsonObject.getString("strIngredient11");
                                ingredients[10] = strIngredient11;
                                String strIngredient12 = jsonObject.getString("strIngredient12");
                                ingredients[11] = strIngredient12;
                                String strIngredient13 = jsonObject.getString("strIngredient13");
                                ingredients[12] = strIngredient13;
                                String strIngredient14 = jsonObject.getString("strIngredient14");
                                ingredients[13] = strIngredient14;
                                String strIngredient15 = jsonObject.getString("strIngredient15");
                                ingredients[14] = strIngredient15;



                                String ingredientAllStr = "Ingredients: " + ingredients[0];

                                for (int j = 1; j < ingredients.length; j++){
                                    if(ingredients[j] != "null"){
                                        ingredientAllStr = ingredientAllStr + ", " + ingredients[j];
                                    }
                                }
                                ingredientAllStr = ingredientAllStr + ".";


                                Cocktail cocktail = new Cocktail();
                                cocktail.setTitle(title);
                                cocktail.setPictureUrl(pictureUrl);
                                cocktail.setCategory(category);
                                cocktail.setInstructions(instructions);
                                cocktail.setIngredients(strIngredient1);

                                cocktails.add(cocktail);
                            }

                            cocktailAdapter = new CocktailAdapter(MainActivity.this, cocktails);
                            recyclerView.setAdapter(cocktailAdapter);

                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
            }
        });


        requestQueue.add(request);
    }



    @Override
    public void onClick(View view){
        int id = view.getId();

        if (id == R.id.button_a){
            openFirstLetterActivity("a");
        } else if (id == R.id.button_b){
            openFirstLetterActivity("b");
        } else if (id == R.id.button_c){
            openFirstLetterActivity("c");
        } else if (id == R.id.button_d){
            openFirstLetterActivity("d");
        } else if (id == R.id.button_e){
            openFirstLetterActivity("e");
        } else if (id == R.id.button_f){
            openFirstLetterActivity("f");
        } else if (id == R.id.button_g){
            openFirstLetterActivity("g");
        } else if (id == R.id.button_h){
            openFirstLetterActivity("h");
        } else if (id == R.id.button_i){
            openFirstLetterActivity("i");
        } else if (id == R.id.button_j){
            openFirstLetterActivity("j");
        } else if (id == R.id.button_k){
            openFirstLetterActivity("k");
        } else if (id == R.id.button_l){
            openFirstLetterActivity("l");
        } else if (id == R.id.button_m){
            openFirstLetterActivity("m");
        } else if (id == R.id.button_n){
            openFirstLetterActivity("n");
        } else if (id == R.id.button_o){
            openFirstLetterActivity("o");
        } else if (id == R.id.button_p){
            openFirstLetterActivity("p");
        } else if (id == R.id.button_q){
            openFirstLetterActivity("q");
        } else if (id == R.id.button_r){
            openFirstLetterActivity("r");
        } else if (id == R.id.button_s){
            openFirstLetterActivity("s");
        } else if (id == R.id.button_t){
            openFirstLetterActivity("t");
        } else if (id == R.id.button_v){
            openFirstLetterActivity("v");
        } else if (id == R.id.button_w){
            openFirstLetterActivity("w");
        } else if (id == R.id.button_y){
            openFirstLetterActivity("y");
        } else if (id == R.id.button_z){
            openFirstLetterActivity("z");
        }
    }


    private void openFirstLetterActivity(String letter) {
        Intent intent = new Intent(MainActivity.this, FirstLetterActivity.class);
        intent.putExtra("letter", letter);
        startActivity(intent);
        finish();
    }
}