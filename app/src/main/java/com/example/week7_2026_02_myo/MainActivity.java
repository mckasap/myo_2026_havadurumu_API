package com.example.week7_2026_02_myo;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.concurrent.ExecutionException;

import javax.net.ssl.HttpsURLConnection;

public class MainActivity extends AppCompatActivity {
    // https://api.openweathermap.org/data/2.5/weather?q=İstanbul&appid=XXXX
    EditText et;
    TextView tv;
    public class GetMyWeather extends AsyncTask<String, Void, String> {


        @Override
        protected String doInBackground(String... strings) {
            StringBuilder sb = new StringBuilder("");
            try {
                URL url = new URL("https://api.openweathermap.org/data/2.5/weather?q=" + strings[0] + "&appid=xxxxxx");
                HttpsURLConnection con = (HttpsURLConnection) url.openConnection();
                con.setRequestMethod("GET");
                con.connect();
                int status = con.getResponseCode();
                if (status == 200) {
                    InputStream is = con.getInputStream();
                    InputStreamReader reader = new InputStreamReader(is);
                    int data = reader.read();
                    while (data != -1) {
                        char ch = (char) data;
                        sb.append(ch);
                        data = reader.read();
                    }

                    return sb.toString();
                }

            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            } catch (ProtocolException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            return "Failed";
        }

    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        et = (EditText) findViewById(R.id.editTextText);
        tv= (TextView) findViewById(R.id.textView);
    }

    public void Getir(View v){
        String str=et.getText().toString();
        String myJson= null;
        try {
            myJson = new GetMyWeather().execute(str).get();
            JSONObject jsonObject=new JSONObject(myJson);
            JSONArray array=jsonObject.getJSONArray("weather");
            JSONObject object=array.getJSONObject(0);
            String desc=object.getString("description");
            tv.setText(desc);



        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
        System.out.println(myJson);


    }
}