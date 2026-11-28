package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.CardNumberEditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class VhPromoNewcardBinding extends VI3TfJlk {
    public final TextView cardInputTitle;
    public final LinearLayout errorContainer;
    public final CardNumberEditText etCardNumber;
    public final ImageView ivCardLogo;
    public final ImageView ivCross;
    public final RelativeLayout newCardContainer;
    public final RadioButton radioButtonNewCard;
    public final TextView tvEmiText;
    public final TextView tvErrorMessage;
    public final TextView tvInputError;
    public final TextView tvNewCardTitle;

    public VhPromoNewcardBinding(Object obj, View view, int i10, TextView textView, LinearLayout linearLayout, CardNumberEditText cardNumberEditText, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout, RadioButton radioButton, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.cardInputTitle = textView;
        this.errorContainer = linearLayout;
        this.etCardNumber = cardNumberEditText;
        this.ivCardLogo = imageView;
        this.ivCross = imageView2;
        this.newCardContainer = relativeLayout;
        this.radioButtonNewCard = radioButton;
        this.tvEmiText = textView2;
        this.tvErrorMessage = textView3;
        this.tvInputError = textView4;
        this.tvNewCardTitle = textView5;
    }

    public static VhPromoNewcardBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static VhPromoNewcardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static VhPromoNewcardBinding bind(View view, Object obj) {
        return (VhPromoNewcardBinding) VI3TfJlk.bind(obj, view, R.layout.vh_promo_newcard);
    }

    @Deprecated
    public static VhPromoNewcardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (VhPromoNewcardBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_newcard, viewGroup, z10, obj);
    }

    public static VhPromoNewcardBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static VhPromoNewcardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (VhPromoNewcardBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_newcard, null, false, obj);
    }
}
