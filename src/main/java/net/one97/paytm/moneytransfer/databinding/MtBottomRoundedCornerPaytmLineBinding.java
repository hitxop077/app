package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MtBottomRoundedCornerPaytmLineBinding extends androidx.databinding.VI3TfJlk {
    public final LinearLayout relBottom;
    public final View relLightBlue;

    public MtBottomRoundedCornerPaytmLineBinding(Object obj, View view, int i10, LinearLayout linearLayout, View view2) {
        super(obj, view, i10);
        this.relBottom = linearLayout;
        this.relLightBlue = view2;
    }

    public static MtBottomRoundedCornerPaytmLineBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static MtBottomRoundedCornerPaytmLineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static MtBottomRoundedCornerPaytmLineBinding bind(View view, Object obj) {
        return (MtBottomRoundedCornerPaytmLineBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.mt_bottom_rounded_corner_paytm_line);
    }

    @Deprecated
    public static MtBottomRoundedCornerPaytmLineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (MtBottomRoundedCornerPaytmLineBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_bottom_rounded_corner_paytm_line, viewGroup, z10, obj);
    }

    public static MtBottomRoundedCornerPaytmLineBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static MtBottomRoundedCornerPaytmLineBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MtBottomRoundedCornerPaytmLineBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_bottom_rounded_corner_paytm_line, null, false, obj);
    }
}
