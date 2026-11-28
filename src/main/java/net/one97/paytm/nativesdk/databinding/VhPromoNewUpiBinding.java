package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class VhPromoNewUpiBinding extends VI3TfJlk {
    public final TextView cardInputTitle;
    public final AppCompatEditText etNewVPA;
    public final ImageView ivCross;
    public final RelativeLayout newVPAContainer;
    public final RadioButton radioButton;
    public final TextView tvErrorMessage;
    public final TextView tvInputError;
    public final TextView tvNewVPATitle;

    public VhPromoNewUpiBinding(Object obj, View view, int i10, TextView textView, AppCompatEditText appCompatEditText, ImageView imageView, RelativeLayout relativeLayout, RadioButton radioButton, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.cardInputTitle = textView;
        this.etNewVPA = appCompatEditText;
        this.ivCross = imageView;
        this.newVPAContainer = relativeLayout;
        this.radioButton = radioButton;
        this.tvErrorMessage = textView2;
        this.tvInputError = textView3;
        this.tvNewVPATitle = textView4;
    }

    public static VhPromoNewUpiBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static VhPromoNewUpiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static VhPromoNewUpiBinding bind(View view, Object obj) {
        return (VhPromoNewUpiBinding) VI3TfJlk.bind(obj, view, R.layout.vh_promo_new_upi);
    }

    @Deprecated
    public static VhPromoNewUpiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (VhPromoNewUpiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_new_upi, viewGroup, z10, obj);
    }

    public static VhPromoNewUpiBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static VhPromoNewUpiBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (VhPromoNewUpiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_new_upi, null, false, obj);
    }
}
