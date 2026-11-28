package org.npci.upi.security.pinactivitycomponent.ui.credential.pin;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import org.npci.upi.security.pinactivitycomponent.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class PinInputFragment extends Fragment {
    public int OooO;
    public ImageView[] OooO00o;
    public View[] OooO0O0;
    public TextView[] OooO0OO;
    public int OooO0oo;
    public String OooO0Oo = "";
    public boolean OooO0o0 = false;
    public boolean OooO0o = false;
    public int OooO0oO = 6;

    public void OooO00o(String str) {
        this.OooO0Oo = str;
        OooO0Oo();
    }

    public void OooO0O0(boolean z10) {
        this.OooO0o0 = z10;
        OooO0Oo();
    }

    public void OooO0OO() {
        ImageView[] imageViewArr = {(ImageView) getView().findViewById(R.id.pin_bullet_1), (ImageView) getView().findViewById(R.id.pin_bullet_2), (ImageView) getView().findViewById(R.id.pin_bullet_3), (ImageView) getView().findViewById(R.id.pin_bullet_4), (ImageView) getView().findViewById(R.id.pin_bullet_5), (ImageView) getView().findViewById(R.id.pin_bullet_6)};
        for (int i10 = 0; i10 < 6; i10++) {
            imageViewArr[i10].setImageResource(R.drawable.bg_pin_round);
        }
    }

    public final void OooO0Oo() {
        if (this.OooO0OO == null || this.OooO0O0 == null || this.OooO00o == null) {
            return;
        }
        for (int i10 = 0; i10 < this.OooO0Oo.length(); i10++) {
            this.OooO0OO[i10].setText(String.valueOf(this.OooO0Oo.charAt(i10)));
            if (this.OooO0o0) {
                this.OooO0OO[i10].setVisibility(0);
                this.OooO00o[i10].setVisibility(4);
            } else {
                this.OooO0OO[i10].setVisibility(4);
                this.OooO00o[i10].setVisibility(0);
            }
        }
        for (int length = this.OooO0Oo.length(); length < this.OooO0oO; length++) {
            this.OooO0OO[length].setVisibility(4);
            this.OooO00o[length].setVisibility(4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_pin_input, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.OooO00o = new ImageView[]{(ImageView) getView().findViewById(R.id.pin_bullet_1), (ImageView) getView().findViewById(R.id.pin_bullet_2), (ImageView) getView().findViewById(R.id.pin_bullet_3), (ImageView) getView().findViewById(R.id.pin_bullet_4), (ImageView) getView().findViewById(R.id.pin_bullet_5), (ImageView) getView().findViewById(R.id.pin_bullet_6)};
        this.OooO0O0 = new View[]{(ImageView) getView().findViewById(R.id.pin_box_1), (ImageView) getView().findViewById(R.id.pin_box_2), (ImageView) getView().findViewById(R.id.pin_box_3), (ImageView) getView().findViewById(R.id.pin_box_4), (ImageView) getView().findViewById(R.id.pin_box_5), (ImageView) getView().findViewById(R.id.pin_box_6)};
        this.OooO0OO = new TextView[]{(TextView) getView().findViewById(R.id.pin_digit_1), (TextView) getView().findViewById(R.id.pin_digit_2), (TextView) getView().findViewById(R.id.pin_digit_3), (TextView) getView().findViewById(R.id.pin_digit_4), (TextView) getView().findViewById(R.id.pin_digit_5), (TextView) getView().findViewById(R.id.pin_digit_6)};
        this.OooO0oo = view.getContext().getColor(R.color.npci_pin_underscore_color);
        this.OooO = view.getContext().getColor(R.color.npci_input_bg);
        OooO0Oo();
    }

    public void OooO00o(int i10) {
        this.OooO0oO = Math.min(this.OooO0oO, i10);
    }

    public String OooO0O0() {
        return this.OooO0Oo;
    }

    public void OooO00o() {
        ImageView[] imageViewArr = {(ImageView) getView().findViewById(R.id.pin_bullet_1), (ImageView) getView().findViewById(R.id.pin_bullet_2), (ImageView) getView().findViewById(R.id.pin_bullet_3), (ImageView) getView().findViewById(R.id.pin_bullet_4), (ImageView) getView().findViewById(R.id.pin_bullet_5), (ImageView) getView().findViewById(R.id.pin_bullet_6)};
        for (int i10 = 0; i10 < 6; i10++) {
            imageViewArr[i10].setImageResource(R.drawable.bg_pin_round_red);
        }
    }

    public void OooO00o(boolean z10) {
        this.OooO0o = z10;
        OooO0Oo();
    }
}
