package com.example.singleactivityapplication;

import android.widget.LinearLayout;

public class ProfileFragment extends BasePageFragment {
    @Override protected String pageName() { return "Profile Page"; }
    @Override protected int pageColor() { return 0xFFF3E5F5; }
    @Override protected void addNavButtons(LinearLayout c) {
        navButton(c, "Go to Home", new HomeFragment());
        navButton(c, "Go to Products", new ProductsFragment());
    }
}
