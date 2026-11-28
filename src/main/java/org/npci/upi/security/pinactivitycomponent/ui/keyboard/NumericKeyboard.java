package org.npci.upi.security.pinactivitycomponent.ui.keyboard;

import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.npci.upi.security.pinactivitycomponent.R;
import org.npci.upi.security.pinactivitycomponent.o000O0;
import org.npci.upi.security.pinactivitycomponent.o000O0Oo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class NumericKeyboard extends Fragment {
    public int OooO0O0 = 6;
    public final int OooO0OO = 100;
    public final List OooO00o = new ArrayList();
    public o000O0Oo OooO0Oo = new o000O0();

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NumericKeyboard.this.OooO00o.size() > 0) {
                List list = NumericKeyboard.this.OooO00o;
                list.remove(list.size() - 1);
            }
            NumericKeyboard numericKeyboard = NumericKeyboard.this;
            numericKeyboard.OooO0Oo.OooO0O0(numericKeyboard.OooO00o());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0O0 implements View.OnClickListener {
        public OooO0O0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int size = NumericKeyboard.this.OooO00o.size();
            NumericKeyboard numericKeyboard = NumericKeyboard.this;
            if (size == numericKeyboard.OooO0O0) {
                numericKeyboard.OooO0Oo.OooO00o(numericKeyboard.OooO00o());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0OO implements View.OnClickListener {
        public final /* synthetic */ int OooO00o;

        public OooO0OO(int i10) {
            this.OooO00o = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Vibrator vibrator = (Vibrator) NumericKeyboard.this.getActivity().getSystemService("vibrator");
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(100L, -1));
            } else {
                vibrator.vibrate(100L);
            }
            int size = NumericKeyboard.this.OooO00o.size();
            NumericKeyboard numericKeyboard = NumericKeyboard.this;
            if (size < numericKeyboard.OooO0O0) {
                numericKeyboard.OooO00o.add(Integer.valueOf(this.OooO00o));
            }
            NumericKeyboard numericKeyboard2 = NumericKeyboard.this;
            numericKeyboard2.OooO0Oo.OooO0O0(numericKeyboard2.OooO00o());
        }
    }

    public final View.OnClickListener OooO00o(int i10) {
        return new OooO0OO(i10);
    }

    public void OooO0O0(int i10) {
        this.OooO0O0 = i10;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_numeric_keyboard, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) getView().findViewById(R.id.numeric_button_0);
        TextView textView2 = (TextView) getView().findViewById(R.id.numeric_button_1);
        TextView textView3 = (TextView) getView().findViewById(R.id.numeric_button_2);
        TextView textView4 = (TextView) getView().findViewById(R.id.numeric_button_3);
        TextView textView5 = (TextView) getView().findViewById(R.id.numeric_button_4);
        TextView textView6 = (TextView) getView().findViewById(R.id.numeric_button_5);
        TextView textView7 = (TextView) getView().findViewById(R.id.numeric_button_6);
        TextView textView8 = (TextView) getView().findViewById(R.id.numeric_button_7);
        TextView textView9 = (TextView) getView().findViewById(R.id.numeric_button_8);
        TextView textView10 = (TextView) getView().findViewById(R.id.numeric_button_9);
        textView.setOnClickListener(OooO00o(0));
        textView2.setOnClickListener(OooO00o(1));
        textView3.setOnClickListener(OooO00o(2));
        textView4.setOnClickListener(OooO00o(3));
        textView5.setOnClickListener(OooO00o(4));
        textView6.setOnClickListener(OooO00o(5));
        textView7.setOnClickListener(OooO00o(6));
        textView8.setOnClickListener(OooO00o(7));
        textView9.setOnClickListener(OooO00o(8));
        textView10.setOnClickListener(OooO00o(9));
        ((ImageView) getView().findViewById(R.id.button_backspace)).setOnClickListener(new OooO00o());
        ((ImageView) getView().findViewById(R.id.button_submit)).setOnClickListener(new OooO0O0());
    }

    public final String OooO00o() {
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = this.OooO00o.iterator();
        while (it2.hasNext()) {
            sb2.append(((Integer) it2.next()).intValue());
        }
        return sb2.toString();
    }

    public void OooO00o(o000O0Oo o000o0oo) {
        this.OooO0Oo = o000o0oo;
    }
}
