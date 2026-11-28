package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class VhPromoNbTitleBinding extends VI3TfJlk {
    public final TextView tvAllOtherBanks;

    public VhPromoNbTitleBinding(Object obj, View view, int i10, TextView textView) {
        super(obj, view, i10);
        this.tvAllOtherBanks = textView;
    }

    public static VhPromoNbTitleBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static VhPromoNbTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static VhPromoNbTitleBinding bind(View view, Object obj) {
        return (VhPromoNbTitleBinding) VI3TfJlk.bind(obj, view, R.layout.vh_promo_nb_title);
    }

    @Deprecated
    public static VhPromoNbTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (VhPromoNbTitleBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_nb_title, viewGroup, z10, obj);
    }

    public static VhPromoNbTitleBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static VhPromoNbTitleBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (VhPromoNbTitleBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_nb_title, null, false, obj);
    }
}
