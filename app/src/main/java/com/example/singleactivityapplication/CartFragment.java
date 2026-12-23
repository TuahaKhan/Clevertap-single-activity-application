package com.example.singleactivityapplication;

import android.widget.LinearLayout;

public class CartFragment extends BasePageFragment {
    @Override protected String pageName() { return "Cart Page"; }
    @Override protected int pageColor() { return 0xFFFFF3E0; }
    @Override protected void addNavButtons(LinearLayout c) {
        navButton(c, "Go to Profile", new ProfileFragment());
        navButton(c, "Go to Home", new HomeFragment());
    }
}
