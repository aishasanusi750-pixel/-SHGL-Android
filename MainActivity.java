
package com.shgl.logistics;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {

    private final int navy = Color.rgb(11,29,53);
    private final int gold = Color.rgb(214,168,75);
    private LinearLayout root, content;

    private TextView makeText(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private void button(String text, Runnable action) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextColor(Color.WHITE);
        b.setBackground(shape(navy, 18));
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, 55);
        p.setMargins(0, 8, 0, 8);
        content.addView(b, p);
        b.setOnClickListener(v -> action.run());
    }

    private void heading(String text) {
        TextView t = makeText(text, 21, navy, true);
        t.setPadding(0, 20, 0, 10);
        content.addView(t);
    }

    private void showMessage(String message) {
        new AlertDialog.Builder(this)
            .setTitle("SHGL")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        home();
    }

    private void home() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.VERTICAL);
        header.setGravity(Gravity.CENTER);
        header.setPadding(15, 25, 15, 25);
        header.setBackgroundColor(navy);

        TextView logo = makeText("SHGL", 34, gold, true);
        TextView name = makeText(
            "THE STRAIT OF HORMUZ", 19, Color.WHITE, true);
        TextView sub = makeText(
            "GLOBAL LOGISTICS", 16, gold, true);

        header.addView(logo);
        header.addView(name);
        header.addView(sub);
        root.addView(header);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(20, 15, 20, 25);

        heading("Welcome to SHGL");
        content.addView(makeText(
            "Your logistics connection across Nigeria.",
            15, Color.DKGRAY, false));

        heading("Customer Services");

        button("Create Customer Account", () ->
            showMessage("Customer registration will be activated in the next development stage."));

        button("Customer Login", () ->
            showMessage("Customer login will be activated in the next development stage."));

        button("Declare a Parcel", () ->
            showMessage("Parcel declaration will be added in the next development stage."));

        button("Track My Parcel", () ->
            showMessage("Parcel tracking will be added in the next development stage."));

        button("Consolidation Request", () ->
            showMessage("You will be able to group your parcels here."));

        button("Contact SHGL", () ->
            showMessage("SHGL Customer Support"));

        TextView footer = makeText(
            "Serving all 36 States and FCT, Nigeria",
            13, Color.GRAY, false);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 25, 0, 10);
        content.addView(footer);

        scroll.addView(content);
        root.addView(scroll);
        setContentView(root);
    }
}

