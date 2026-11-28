package org.npci.upi.security.pinactivitycomponent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class OooO00o extends Fragment {
    public boolean OooO00o = false;
    public final StringBuilder OooO0O0 = new StringBuilder();
    public final int OooO0OO = 12;
    public org.npci.upi.security.pinactivitycomponent.OooO0O0 OooO0Oo = new C2155OooO00o();

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ EditText OooO00o;

        public OooO0O0(EditText editText) {
            this.OooO00o = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            InputMethodManager inputMethodManager = (InputMethodManager) OooO00o.this.getActivity().getSystemService(InputMethodManager.class);
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.OooO00o, 2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0OO implements View.OnClickListener {
        public OooO0OO() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OooO00o.this.OooO00o(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0o implements View.OnClickListener {
        public final /* synthetic */ TextView OooO00o;

        public OooO0o(TextView textView) {
            this.OooO00o = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (org.npci.upi.security.pinactivitycomponent.OooO0OO.OooO00o(this.OooO00o.getText().toString())) {
                OooO00o.this.OooO0Oo.OooO00o(this.OooO00o.getText().toString());
            } else {
                this.OooO00o.setError("Please Enter Correct Aadhaar Number");
            }
        }
    }

    public void OooO00o() {
        ((Button) getView().findViewById(R.id.nextButton)).setOnClickListener(new OooO0o((TextView) getView().findViewById(R.id.aadhar_card_input)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_aadhar_card_field, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        EditText editText = (EditText) getActivity().findViewById(R.id.aadhar_card_input);
        editText.requestFocus();
        Button button = (Button) getActivity().findViewById(R.id.nextButton);
        if (this.OooO00o) {
            button.setEnabled(true);
        }
        editText.postDelayed(new OooO0O0(editText), 200L);
        ((CheckBox) getView().findViewById(R.id.checkbox_terms_conditions)).setOnClickListener(new OooO0OO());
        OooO00o();
        editText.addTextChangedListener(new org.npci.upi.security.pinactivitycomponent.OooO0o());
    }

    public void OooO00o(org.npci.upi.security.pinactivitycomponent.OooO0O0 oooO0O0) {
        this.OooO0Oo = oooO0O0;
    }

    public void OooO00o(View view) {
        boolean zIsChecked = ((CheckBox) view).isChecked();
        Button button = (Button) getActivity().findViewById(R.id.nextButton);
        if (zIsChecked) {
            this.OooO00o = true;
            button.setEnabled(true);
            button.setBackground(getActivity().getDrawable(R.drawable.custom_rounded_btn_theme));
        } else {
            button.setBackground(getActivity().getDrawable(R.drawable.disabled_theme));
            button.setEnabled(false);
        }
    }

    /* JADX INFO: renamed from: org.npci.upi.security.pinactivitycomponent.OooO00o$OooO00o, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2155OooO00o implements org.npci.upi.security.pinactivitycomponent.OooO0O0 {
        public C2155OooO00o() {
        }

        @Override // org.npci.upi.security.pinactivitycomponent.OooO0O0
        public void OooO00o(String str) {
        }
    }
}
