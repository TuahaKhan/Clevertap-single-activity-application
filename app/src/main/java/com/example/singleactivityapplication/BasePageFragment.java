package com.example.singleactivityapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.clevertap.android.sdk.CleverTapAPI;

import java.util.HashMap;

/**
 * Shared page UI: title, navigation buttons and CleverTap test buttons.
 * Each time a page is shown it calls recordScreen (-> "Screen Viewed" event), which lets you
 * trigger In-Apps on page changes even though no new Activity is started.
 */
public abstract class BasePageFragment extends Fragment {

    protected abstract String pageName();

    protected abstract int pageColor();

    protected abstract void addNavButtons(LinearLayout container);

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, @Nullable Bundle state) {
        return inflater.inflate(R.layout.fragment_page, parent, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        view.setBackgroundColor(pageColor());
        ((TextView) view.findViewById(R.id.page_title)).setText(pageName());
        addNavButtons(view.findViewById(R.id.nav_container));

        view.findViewById(R.id.btn_fire_event).setOnClickListener(v -> {
            CleverTapAPI ct = CleverTapAPI.getDefaultInstance(requireContext());
            if (ct == null) return;
            HashMap<String, Object> props = new HashMap<>();
            props.put("page", pageName());
            ct.pushEvent("Test_InApp_Event", props);
        });

        view.findViewById(R.id.btn_record_screen).setOnClickListener(v -> recordScreen());
    }

    @Override
    public void onResume() {
        super.onResume();
        recordScreen();
    }

    private void recordScreen() {
        CleverTapAPI ct = CleverTapAPI.getDefaultInstance(requireContext());
        if (ct != null) ct.recordScreen(pageName());
    }

    protected void navButton(LinearLayout container, String text, Fragment target) {
        Button b = new Button(requireContext());
        b.setText(text);
        b.setOnClickListener(v -> ((MainActivity) requireActivity()).navigateTo(target));
        container.addView(b, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
    }
}
