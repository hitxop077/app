package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class CoftConsentPopUpSheetBinding extends VI3TfJlk {
    public final Button btAgreeProceedToPay;
    public final Button btIDoItLater;
    public final ImageView ivCrossLogo;
    public final ImageView ivFasterCheckoutIcon;
    public final ImageView ivLadyIcon;
    public final ImageView ivSafeAndSecureIcon;
    public final ImageView ivThumbsUpIcon;
    public final TextView tvAvoidHassleDemo;
    public final TextView tvFasterCheckoutDemo;
    public final TextView tvFasterCheckoutSubtitle;
    public final TextView tvSafeAndSecureDemo;
    public final TextView tvSafeAndSecureSubtitle;
    public final TextView tvSaveCardTitle;
    public final TextView tvThumbsUpSubtitle;

    public CoftConsentPopUpSheetBinding(Object obj, View view, int i10, Button button, Button button2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i10);
        this.btAgreeProceedToPay = button;
        this.btIDoItLater = button2;
        this.ivCrossLogo = imageView;
        this.ivFasterCheckoutIcon = imageView2;
        this.ivLadyIcon = imageView3;
        this.ivSafeAndSecureIcon = imageView4;
        this.ivThumbsUpIcon = imageView5;
        this.tvAvoidHassleDemo = textView;
        this.tvFasterCheckoutDemo = textView2;
        this.tvFasterCheckoutSubtitle = textView3;
        this.tvSafeAndSecureDemo = textView4;
        this.tvSafeAndSecureSubtitle = textView5;
        this.tvSaveCardTitle = textView6;
        this.tvThumbsUpSubtitle = textView7;
    }

    public static CoftConsentPopUpSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CoftConsentPopUpSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static CoftConsentPopUpSheetBinding bind(View view, Object obj) {
        return (CoftConsentPopUpSheetBinding) VI3TfJlk.bind(obj, view, R.layout.coft_consent_pop_up_sheet);
    }

    @Deprecated
    public static CoftConsentPopUpSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CoftConsentPopUpSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.coft_consent_pop_up_sheet, viewGroup, z10, obj);
    }

    public static CoftConsentPopUpSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CoftConsentPopUpSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CoftConsentPopUpSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.coft_consent_pop_up_sheet, null, false, obj);
    }
}
