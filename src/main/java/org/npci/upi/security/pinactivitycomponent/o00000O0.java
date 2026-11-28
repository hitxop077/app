package org.npci.upi.security.pinactivitycomponent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import org.npci.upi.security.pinactivitycomponent.ui.credential.pin.PinInputFragment;
import org.npci.upi.security.pinactivitycomponent.ui.keyboard.NumericKeyboard;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o00000O0 extends Fragment {
    public NumericKeyboard OooO00o;
    public PinInputFragment OooO0O0;
    public OooO0OO OooO0Oo;
    public String OooO0o;
    public o00oOoo OooO0oO;
    public Runnable OooO0oo;
    public boolean OooO0OO = false;
    public final int OooO0o0 = 6;

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO00o implements o000O0Oo {
        public OooO00o() {
        }

        @Override // org.npci.upi.security.pinactivitycomponent.o000O0Oo
        public void OooO00o(String str) {
            o00oOoo o00oooo = o00000O0.this.OooO0oO;
            if (o00oooo != null) {
                o00oooo.OooO00o(str);
            }
        }

        @Override // org.npci.upi.security.pinactivitycomponent.o000O0Oo
        public void OooO0O0(String str) {
            o00000O0.this.OooO0O0.OooO00o(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0O0 implements View.OnClickListener {
        public OooO0O0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Runnable runnable = o00000O0.this.OooO0oo;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum OooO0OO {
        GENERATE_PIN_FLOW(R.string.npci_enter_pin_wallet, true, false),
        CHANGE_PIN_FLOW(R.string.npci_enter_current_pin, false, true);

        public final int OooO00o;
        public final boolean OooO0O0;
        public final boolean OooO0OO;

        OooO0OO(int i10, boolean z10, boolean z11) {
            this.OooO00o = i10;
            this.OooO0O0 = z10;
            this.OooO0OO = z11;
        }
    }

    public void OooO00o(String str) {
        this.OooO0o = str;
    }

    public final void OooO0O0() {
        this.OooO00o.OooO0O0(6);
        this.OooO00o.OooO00o(new OooO00o());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_enter_pin, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentManager childFragmentManager = getChildFragmentManager();
        this.OooO00o = (NumericKeyboard) childFragmentManager.yRhi0ouT(R.id.numeric_keyboard_fragment1);
        PinInputFragment pinInputFragment = (PinInputFragment) childFragmentManager.yRhi0ouT(R.id.pin_input_fragment1);
        this.OooO0O0 = pinInputFragment;
        if (this.OooO00o == null || pinInputFragment == null) {
            throw new RuntimeException("Unexpected that child fragments are null");
        }
        OooO0OO oooO0OO = this.OooO0Oo;
        if (oooO0OO == null) {
            oooO0OO = OooO0OO.GENERATE_PIN_FLOW;
        }
        OooO00o(oooO0OO);
        ((TextView) getActivity().findViewById(R.id.screen_title_text)).setText(this.OooO0o);
        this.OooO0O0.OooO00o(true);
        this.OooO0O0.OooO0O0(this.OooO0OO);
        OooO0O0();
        OooO00o();
    }

    public final void OooO00o() {
        ((TextView) getView().findViewById(R.id.forgot_pin_text)).setOnClickListener(new OooO0O0());
    }

    public void OooO00o(OooO0OO oooO0OO) {
        this.OooO0Oo = oooO0OO;
        ((TextView) getView().findViewById(R.id.screen_title_text)).setText(oooO0OO.OooO00o);
        ((TextView) getView().findViewById(R.id.forgot_pin_text)).setVisibility(oooO0OO.OooO0OO ? 0 : 8);
    }

    public void OooO00o(o00oOoo o00oooo) {
        this.OooO0oO = o00oooo;
    }
}
