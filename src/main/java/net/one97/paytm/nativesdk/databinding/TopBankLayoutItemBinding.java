package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class TopBankLayoutItemBinding extends VI3TfJlk {
    public final CardView bankLogoCard;
    public final FrameLayout bankLogoContainer;
    public final ConstraintLayout bankLogoLayout;
    public final ImageView ivBankIcon;
    public final ImageView ivSelectedBankIcon;
    public final View outerView;
    public final TextView tvBankName;
    public final TextView tvCardType;

    public TopBankLayoutItemBinding(Object obj, View view, int i10, CardView cardView, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, View view2, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.bankLogoCard = cardView;
        this.bankLogoContainer = frameLayout;
        this.bankLogoLayout = constraintLayout;
        this.ivBankIcon = imageView;
        this.ivSelectedBankIcon = imageView2;
        this.outerView = view2;
        this.tvBankName = textView;
        this.tvCardType = textView2;
    }

    public static TopBankLayoutItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static TopBankLayoutItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static TopBankLayoutItemBinding bind(View view, Object obj) {
        return (TopBankLayoutItemBinding) VI3TfJlk.bind(obj, view, R.layout.top_bank_layout_item);
    }

    @Deprecated
    public static TopBankLayoutItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (TopBankLayoutItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.top_bank_layout_item, viewGroup, z10, obj);
    }

    public static TopBankLayoutItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static TopBankLayoutItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (TopBankLayoutItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.top_bank_layout_item, null, false, obj);
    }
}
