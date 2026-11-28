package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemviewToMobileNumberBinding extends androidx.databinding.VI3TfJlk {
    public final TextView CTASubTitle;
    public final TextView CTASubTitle1;
    public final TextView CTATitle;
    public final ImageView circularImageView;
    protected net.one97.paytm.pluginupi.common.model.transaction.AfGFIA mCTAModel;
    public final ConstraintLayout root;
    public final ImageView tvRightArrow;

    public ItemviewToMobileNumberBinding(Object obj, View view, int i10, TextView textView, TextView textView2, TextView textView3, ImageView imageView, ConstraintLayout constraintLayout, ImageView imageView2) {
        super(obj, view, i10);
        this.CTASubTitle = textView;
        this.CTASubTitle1 = textView2;
        this.CTATitle = textView3;
        this.circularImageView = imageView;
        this.root = constraintLayout;
        this.tvRightArrow = imageView2;
    }

    public static ItemviewToMobileNumberBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemviewToMobileNumberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public net.one97.paytm.pluginupi.common.model.transaction.AfGFIA getCTAModel() {
        return null;
    }

    public abstract void setCTAModel(net.one97.paytm.pluginupi.common.model.transaction.AfGFIA afGFIA);

    @Deprecated
    public static ItemviewToMobileNumberBinding bind(View view, Object obj) {
        return (ItemviewToMobileNumberBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.itemview_to_mobile_number);
    }

    @Deprecated
    public static ItemviewToMobileNumberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemviewToMobileNumberBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.itemview_to_mobile_number, viewGroup, z10, obj);
    }

    public static ItemviewToMobileNumberBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemviewToMobileNumberBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemviewToMobileNumberBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.itemview_to_mobile_number, null, false, obj);
    }
}
