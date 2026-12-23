package com.example.singleactivityapplication;

import android.widget.LinearLayout;

public class HomeFragment extends BasePageFragment {
    @Override protected String pageName() { return "Home Page"; }
    @Override protected int pageColor() { return 0xFFE3F2FD; }
    @Override protected void addNavButtons(LinearLayout c) {
        navButton(c, "Go to Products", new ProductsFragment());
        navButton(c, "Go to Profile", new ProfileFragment());
    }
}
