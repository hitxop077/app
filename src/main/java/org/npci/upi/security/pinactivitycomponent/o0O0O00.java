package org.npci.upi.security.pinactivitycomponent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o0O0O00 extends Fragment {
    public final StringBuilder OooO00o = new StringBuilder();
    public final int OooO0O0 = 6;
    public boolean OooO0OO = false;
    public boolean OooO0Oo = false;
    public o000000 OooO0o0 = new OooO00o();

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ EditText OooO00o;

        public OooO0O0(EditText editText) {
            this.OooO00o = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            InputMethodManager inputMethodManager = (InputMethodManager) o0O0O00.this.getActivity().getSystemService(InputMethodManager.class);
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.OooO00o, 2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0OO implements View.OnClickListener {
        public final /* synthetic */ TextView OooO00o;
        public final /* synthetic */ TextView OooO0O0;

        public OooO0OO(TextView textView, TextView textView2) {
            this.OooO00o = textView;
            this.OooO0O0 = textView2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o0O0O00.this.getActivity().getWindow().setSoftInputMode(3);
            String string = this.OooO00o.getText().toString();
            o0O0O00.this.OooO0o0.OooO00o(string.substring(0, 2) + " " + string.substring(2, 6), this.OooO0O0.getText().toString());
        }
    }

    public void OooO00o(boolean z10) {
        this.OooO0Oo = z10;
    }

    public void OooO0O0(boolean z10) {
        this.OooO0OO = z10;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_enter_debit_card, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        EditText editText = (EditText) getActivity().findViewById(R.id.debit_card_input);
        EditText editText2 = (EditText) getActivity().findViewById(R.id.expiry_input);
        Button button = (Button) getActivity().findViewById(R.id.nextButton);
        editText.requestFocus();
        editText.postDelayed(new OooO0O0(editText), 200L);
        OooO00o();
        editText.addTextChangedListener(new o000OOo(this));
        editText2.addTextChangedListener(new o0000Ooo(this));
        if (editText.getText().toString().length() == 7 && editText2.getText().toString().length() == 5) {
            button.setEnabled(true);
        }
    }

    public void OooO00o(o000000 o000000Var) {
        this.OooO0o0 = o000000Var;
    }

    public void OooO0O0() {
        Button button = (Button) getActivity().findViewById(R.id.nextButton);
        if (this.OooO0Oo && this.OooO0OO) {
            button.setEnabled(true);
            getView();
            button.setVisibility(0);
            button.setBackground(getActivity().getDrawable(R.drawable.custom_rounded_btn_theme));
            return;
        }
        button.setEnabled(false);
        getView();
        button.setVisibility(4);
        button.setBackground(getActivity().getDrawable(R.drawable.disabled_theme));
    }

    public void OooO00o() {
        ((Button) getView().findViewById(R.id.nextButton)).setOnClickListener(new OooO0OO((TextView) getView().findViewById(R.id.debit_card_input), (TextView) getView().findViewById(R.id.expiry_input)));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO00o implements o000000 {
        public OooO00o() {
        }

        @Override // org.npci.upi.security.pinactivitycomponent.o000000
        public void OooO00o(String str, String str2) {
        }
    }
}
