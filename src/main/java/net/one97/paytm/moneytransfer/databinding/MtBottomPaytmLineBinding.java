package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MtBottomPaytmLineBinding extends androidx.databinding.VI3TfJlk {
    public final LinearLayout relBottom;
    public final View relLightBlue;

    public MtBottomPaytmLineBinding(Object obj, View view, int i10, LinearLayout linearLayout, View view2) {
        super(obj, view, i10);
        this.relBottom = linearLayout;
        this.relLightBlue = view2;
    }

    public static MtBottomPaytmLineBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static MtBottomPaytmLineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static MtBottomPaytmLineBinding bind(View view, Object obj) {
        return (MtBottomPaytmLineBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.mt_bottom_paytm_line);
    }

    @Deprecated
    public static MtBottomPaytmLineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (MtBottomPaytmLineBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_bottom_paytm_line, viewGroup, z10, obj);
    }

    public static MtBottomPaytmLineBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static MtBottomPaytmLineBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MtBottomPaytmLineBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_bottom_paytm_line, null, false, obj);
    }
}
