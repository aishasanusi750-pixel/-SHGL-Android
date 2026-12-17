package com.shgl.logistics;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private final int navy = Color.rgb(11,29,53);
    private final int gold = Color.rgb(214,168,75);
    private LinearLayout root, content;
    private TextView title(String s, int size) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size);
        t.setTextColor(navy); t.setTypeface(null, Typeface.BOLD); return t;
    }
    private TextView text(String s, int size) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size);
        t.setTextColor(Color.rgb(75,85,99)); return t;
    }
    private void space(LinearLayout box, int h) {
        View v = new View(this); box.addView(v, new LinearLayout.LayoutParams(1,h));
    }
    private LinearLayout card() {
        LinearLayout c = new LinearLayout(this); c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(18,16,18,16); c.setBackgroundColor(Color.rgb(245,247,250));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2); p.setMargins(0,0,0,12);
        content.addView(c,p); return c;
    }
    private void button(LinearLayout box, String label, Runnable action) {
        Button b = new Button(this); b.setText(label); b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(navy));
        box.addView(b,new LinearLayout.LayoutParams(-1,-2)); b.setOnClickListener(v -> action.run());
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        showHome();
    }
    private void shell(String page) {
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setBackgroundColor(Color.WHITE);
        LinearLayout header = new LinearLayout(this); header.setOrientation(LinearLayout.VERTICAL);
        header.setPadding(20,20,20,18); header.setBackgroundColor(navy);
        TextView brand = new TextView(this); brand.setText("⚓  SHGL"); brand.setTextColor(gold);
        brand.setTextSize(24); brand.setTypeface(null,Typeface.BOLD); header.addView(brand);
        TextView sub = new TextView(this); sub.setText("THE STRAIT OF HORMUZ GLOBAL LOGISTICS");
        sub.setTextColor(Color.WHITE); sub.setTextSize(11); header.addView(sub);
        root.addView(header);
        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this); content.setOrientation(LinearLayout.VERTICAL); content.setPadding(18,18,18,20);
        scroll.addView(content); root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout nav = new LinearLayout(this); nav.setPadding(5,6,5,6); nav.setBackgroundColor(navy);
        String[] names={"Home","Track","Rates","Profile"};
        for(String n:names) {
            TextView tab=new TextView(this); tab.setText(n); tab.setTextColor(Color.WHITE); tab.setGravity(Gravity.CENTER);
            tab.setPadding(8,12,8,12); nav.addView(tab,new LinearLayout.LayoutParams(0,-2,1));
            tab.setOnClickListener(v->{ if(n.equals("Home"))showHome(); else if(n.equals("Track"))showTrack(); else if(n.equals("Rates"))showRates(); else showProfile();});
        }
        root.addView(nav); setContentView(root);
    }
    private void showHome() {
        shell("Home");
        content.addView(title("Welcome to SHGL",24)); space(content,6);
        content.addView(text("Your logistics connection across Nigeria.",15)); space(content,18);
        LinearLayout c=card(); c.addView(text("YOUR CUSTOMER ID",12)); c.addView(title("SH000001",26));
        c.addView(text("Demo ID only — real customer accounts are not connected yet.",12));
        LinearLayout d=card(); d.addView(title("Shipment overview",18)); d.addView(text("No live parcels yet",15)); d.addView(text("Parcel updates will appear here when the admin system is connected.",13));
        LinearLayout e=card(); e.addView(title("Our launch coverage",18)); e.addView(text("All 36 Nigerian states + FCT",15)); e.addView(text("International expansion is disabled for the first release.",13));
        button(content,"Track a shipment",()->showTrack());
        space(content,8); button(content,"View shipping rates",()->showRates());
    }
    private void showTrack() {
        shell("Track");
        content.addView(title("Track your shipment",23)); space(content,10);
        content.addView(text("Enter your SHGL tracking number",14));
        EditText field=new EditText(this); field.setSingleLine(true); field.setHint("e.g. SHGL123456");
        content.addView(field); space(content,8);
        TextView result=text("Tracking is a demonstration. Live shipment data is not connected.",14);
        button(content,"Check status",()->{ result.setText("No live tracking record found. This demo is not connected to a parcel database."); });
        space(content,12); content.addView(result);
    }
    private void showRates() {
        shell("Rates");
        content.addView(title("Shipping calculator",23)); space(content,8);
        content.addView(text("Select a shipping method and enter the parcel weight. The displayed estimate is a demo only.",14));
        Spinner method=new Spinner(this);
        method.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,new String[]{"Air shipping","Sea shipping"}));
        content.addView(method);
        EditText kg=new EditText(this); kg.setHint("Weight in kg"); kg.setInputType(8194); content.addView(kg);
        TextView out=text("No official SHGL rates have been configured.",15);
        button(content,"Calculate demo",()->{
            String value=kg.getText().toString().trim();
            if(value.isEmpty()) out.setText("Please enter a weight.");
            else out.setText("Weight entered: "+value+" kg. Contact SHGL for a confirmed quote; no rate is configured in this demo.");
        });
        space(content,12); content.addView(out);
    }
    private void showProfile() {
        shell("Profile");
        content.addView(title("My profile",23)); space(content,10);
        content.addView(text("Phone registration and OTP verification will be enabled in the production version.",14));
        space(content,12);
        LinearLayout c=card(); c.addView(text("SERVICE AREA",12)); c.addView(title("Nigeria only",20)); c.addView(text("36 states and the Federal Capital Territory",14));
        LinearLayout d=card(); d.addView(text("SUPPORT",12)); d.addView(text("Customer support contact details will be added before launch.",14));
    }
}
