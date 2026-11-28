package org.npci.upi.security.pinactivitycomponent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import org.npci.upi.security.pinactivitycomponent.ui.credential.pin.PinInputFragment;
import org.npci.upi.security.pinactivitycomponent.ui.keyboard.NumericKeyboard;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class oo000o extends Fragment {
    public PinInputFragment OooO00o;
    public PinInputFragment OooO0O0;
    public boolean OooO0OO = false;
    public boolean OooO0Oo = false;
    public final int OooO0o = 6;
    public o00oOoo OooO0o0;
    public NumericKeyboard OooO0oO;

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO00o implements o000O0Oo {
        public OooO00o() {
        }

        @Override // org.npci.upi.security.pinactivitycomponent.o000O0Oo
        public void OooO00o(String str) {
            oo000o oo000oVar = oo000o.this;
            if (oo000oVar.OooO0o0 == null || !oo000oVar.OooO00o.OooO0O0().equals(oo000o.this.OooO0O0.OooO0O0())) {
                return;
            }
            oo000o oo000oVar2 = oo000o.this;
            oo000oVar2.OooO0o0.OooO00o(oo000oVar2.OooO00o.OooO0O0());
        }

        @Override // org.npci.upi.security.pinactivitycomponent.o000O0Oo
        public void OooO0O0(String str) {
            if (str.length() <= 6) {
                oo000o.this.OooO00o.OooO00o(str);
                oo000o.this.OooO0O0.OooO00o("");
            } else {
                oo000o.this.OooO00o.OooO00o(str.substring(0, 6));
                oo000o.this.OooO0O0.OooO00o(str.substring(6));
            }
            oo000o.this.OooO0OO();
            oo000o.this.OooO0Oo();
        }
    }

    public final void OooO00o() {
        this.OooO0oO.OooO0O0(12);
        this.OooO0oO.OooO00o(new OooO00o());
    }

    public final void OooO0O0() {
        this.OooO00o.OooO00o(true);
        this.OooO00o.OooO0O0(this.OooO0Oo);
        this.OooO00o.OooO00o(6);
        this.OooO0O0.OooO00o(false);
        this.OooO0O0.OooO0O0(this.OooO0Oo);
        this.OooO0O0.OooO00o(6);
    }

    public final void OooO0OO() {
        if (this.OooO00o.OooO0O0().length() == 6) {
            this.OooO00o.OooO00o(false);
            this.OooO0O0.OooO00o(true);
        } else {
            this.OooO00o.OooO00o(true);
            this.OooO0O0.OooO00o(false);
        }
    }

    public final void OooO0Oo() {
        ImageView imageView = (ImageView) getView().findViewById(R.id.tick_mark);
        TextView textView = (TextView) getView().findViewById(R.id.pin_mismatch_text);
        if (this.OooO00o.OooO0O0().equals(this.OooO0O0.OooO0O0()) && this.OooO00o.OooO0O0().length() == 6) {
            if (this.OooO0OO) {
                this.OooO00o.OooO0OO();
                this.OooO0O0.OooO0OO();
                textView.setVisibility(4);
            }
            imageView.setImageResource(R.drawable.ic_tick);
            imageView.setVisibility(0);
            return;
        }
        if (this.OooO0O0.OooO0O0().length() != 6 || this.OooO00o.OooO0O0().equals(this.OooO0O0.OooO0O0())) {
            if (this.OooO0OO) {
                this.OooO00o.OooO0OO();
                this.OooO0O0.OooO0OO();
                textView.setVisibility(4);
            }
            imageView.setVisibility(4);
            return;
        }
        imageView.setImageResource(R.drawable.ic_cross);
        this.OooO00o.OooO00o();
        this.OooO0O0.OooO00o();
        imageView.setVisibility(0);
        textView.setVisibility(0);
        this.OooO0OO = true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_create_new_pin, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.OooO0oO = (NumericKeyboard) getChildFragmentManager().yRhi0ouT(R.id.numeric_keyboard_fragment);
        this.OooO00o = (PinInputFragment) getChildFragmentManager().yRhi0ouT(R.id.pin_input_fragment);
        PinInputFragment pinInputFragment = (PinInputFragment) getChildFragmentManager().yRhi0ouT(R.id.retry_pin_input_fragment);
        this.OooO0O0 = pinInputFragment;
        if (this.OooO0oO != null) {
            if (!((this.OooO00o == null) | (pinInputFragment == null))) {
                if (view != null) {
                    ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
                OooO0O0();
                OooO00o();
                return;
            }
        }
        throw new RuntimeException("Unexpected that child fragments are null");
    }

    public void OooO00o(o00oOoo o00oooo) {
        this.OooO0o0 = o00oooo;
    }
}
