package com.example.singleactivityapplication;

import android.widget.LinearLayout;

public class ProductsFragment extends BasePageFragment {
    @Override protected String pageName() { return "Products Page"; }
    @Override protected int pageColor() { return 0xFFE8F5E9; }
    @Override protected void addNavButtons(LinearLayout c) {
        navButton(c, "Go to Cart", new CartFragment());
        navButton(c, "Go to Profile", new ProfileFragment());
    }
}
