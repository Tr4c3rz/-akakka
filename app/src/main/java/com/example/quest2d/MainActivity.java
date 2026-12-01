package com.example.quest2d;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private int count = 0;
    private TextView counter;

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, int size, int color) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        return view;
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextSize(17);
        return b;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER);
        page.setPadding(dp(32), dp(28), dp(32), dp(28));
        page.setBackgroundColor(Color.rgb(14, 18, 30));

        TextView title = text("Quest 2D Demo", 30, Color.WHITE);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        page.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView subtitle = text("A simple Android app running in a floating Quest window.", 16, Color.rgb(190, 201, 220));
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subParams = new LinearLayout.LayoutParams(-1, -2);
        subParams.topMargin = dp(12);
        page.addView(subtitle, subParams);

        counter = text("Button pressed: 0 times", 21, Color.WHITE);
        counter.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams countParams = new LinearLayout.LayoutParams(-1, -2);
        countParams.topMargin = dp(30);
        countParams.bottomMargin = dp(18);
        page.addView(counter, countParams);

        Button tap = button("Press me");
        page.addView(tap, new LinearLayout.LayoutParams(-1, dp(58)));
        tap.setOnClickListener(v -> {
            count++;
            counter.setText("Button pressed: " + count + (count == 1 ? " time" : " times"));
        });

        Button reset = button("Reset counter");
        LinearLayout.LayoutParams resetParams = new LinearLayout.LayoutParams(-1, dp(58));
        resetParams.topMargin = dp(10);
        page.addView(reset, resetParams);
        reset.setOnClickListener(v -> {
            count = 0;
            counter.setText("Button pressed: 0 times");
        });

        TextView footer = text("Example app • No account or internet required", 13, Color.rgb(145, 158, 180));
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footParams = new LinearLayout.LayoutParams(-1, -2);
        footParams.topMargin = dp(28);
        page.addView(footer, footParams);

        setContentView(page);
    }
}
