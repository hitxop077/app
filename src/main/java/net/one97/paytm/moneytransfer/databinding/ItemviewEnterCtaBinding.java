package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.pluginupi.common.model.transaction.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ItemviewEnterCtaBinding extends androidx.databinding.VI3TfJlk {
    public final TextView CTASubTitle;
    public final TextView CTATitle;
    public final ImageView circularImageView;
    public final ConstraintLayout clContainer;
    public final View ctaSeparator;
    protected AfGFIA mCTAModel;
    public final ImageView tvRightArrow;

    public ItemviewEnterCtaBinding(Object obj, View view, int i10, TextView textView, TextView textView2, ImageView imageView, ConstraintLayout constraintLayout, View view2, ImageView imageView2) {
        super(obj, view, i10);
        this.CTASubTitle = textView;
        this.CTATitle = textView2;
        this.circularImageView = imageView;
        this.clContainer = constraintLayout;
        this.ctaSeparator = view2;
        this.tvRightArrow = imageView2;
    }

    public static ItemviewEnterCtaBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemviewEnterCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public AfGFIA getCTAModel() {
        return null;
    }

    public abstract void setCTAModel(AfGFIA afGFIA);

    @Deprecated
    public static ItemviewEnterCtaBinding bind(View view, Object obj) {
        return (ItemviewEnterCtaBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.itemview_enter_cta);
    }

    @Deprecated
    public static ItemviewEnterCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemviewEnterCtaBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.itemview_enter_cta, viewGroup, z10, obj);
    }

    public static ItemviewEnterCtaBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemviewEnterCtaBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemviewEnterCtaBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.itemview_enter_cta, null, false, obj);
    }
}
