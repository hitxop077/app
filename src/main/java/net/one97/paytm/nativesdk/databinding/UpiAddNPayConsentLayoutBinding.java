package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class UpiAddNPayConsentLayoutBinding extends VI3TfJlk {
    public final CheckBox upiAddnPayConsentCheckBox;
    public final LinearLayout upiAddnPayConsentRootView;

    public UpiAddNPayConsentLayoutBinding(Object obj, View view, int i10, CheckBox checkBox, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.upiAddnPayConsentCheckBox = checkBox;
        this.upiAddnPayConsentRootView = linearLayout;
    }

    public static UpiAddNPayConsentLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UpiAddNPayConsentLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static UpiAddNPayConsentLayoutBinding bind(View view, Object obj) {
        return (UpiAddNPayConsentLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.upi_add_n_pay_consent_layout);
    }

    @Deprecated
    public static UpiAddNPayConsentLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UpiAddNPayConsentLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_add_n_pay_consent_layout, viewGroup, z10, obj);
    }

    public static UpiAddNPayConsentLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UpiAddNPayConsentLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UpiAddNPayConsentLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_add_n_pay_consent_layout, null, false, obj);
    }
}
