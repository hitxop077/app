package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class VhPromoTopbanksBinding extends VI3TfJlk {
    public final ImageView ivDownArrow;
    public final RecyclerView topBankLayout;
    public final TextView tvPromoError;
    public final TextView tvSelectOtherBank;

    public VhPromoTopbanksBinding(Object obj, View view, int i10, ImageView imageView, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.ivDownArrow = imageView;
        this.topBankLayout = recyclerView;
        this.tvPromoError = textView;
        this.tvSelectOtherBank = textView2;
    }

    public static VhPromoTopbanksBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static VhPromoTopbanksBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static VhPromoTopbanksBinding bind(View view, Object obj) {
        return (VhPromoTopbanksBinding) VI3TfJlk.bind(obj, view, R.layout.vh_promo_topbanks);
    }

    @Deprecated
    public static VhPromoTopbanksBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (VhPromoTopbanksBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_topbanks, viewGroup, z10, obj);
    }

    public static VhPromoTopbanksBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static VhPromoTopbanksBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (VhPromoTopbanksBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_topbanks, null, false, obj);
    }
}
