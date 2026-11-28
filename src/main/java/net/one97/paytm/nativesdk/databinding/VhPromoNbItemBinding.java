package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class VhPromoNbItemBinding extends VI3TfJlk {
    public final RelativeLayout bankLogoLayout;
    public final Barrier bottomBarrier;
    public final ImageView imgGreenTick;
    public final ImageView ivBankIcon;
    public final View nbItemDivider;
    public final ConstraintLayout nbItemParent;
    public final TextView tvBankName;
    public final TextView tvErrorMessage;

    public VhPromoNbItemBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, Barrier barrier, ImageView imageView, ImageView imageView2, View view2, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.bankLogoLayout = relativeLayout;
        this.bottomBarrier = barrier;
        this.imgGreenTick = imageView;
        this.ivBankIcon = imageView2;
        this.nbItemDivider = view2;
        this.nbItemParent = constraintLayout;
        this.tvBankName = textView;
        this.tvErrorMessage = textView2;
    }

    public static VhPromoNbItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static VhPromoNbItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static VhPromoNbItemBinding bind(View view, Object obj) {
        return (VhPromoNbItemBinding) VI3TfJlk.bind(obj, view, R.layout.vh_promo_nb_item);
    }

    @Deprecated
    public static VhPromoNbItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (VhPromoNbItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_nb_item, viewGroup, z10, obj);
    }

    public static VhPromoNbItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static VhPromoNbItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (VhPromoNbItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_nb_item, null, false, obj);
    }
}
