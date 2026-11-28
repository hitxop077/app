package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class CoftConsentViewBinding extends VI3TfJlk {
    public final TextView bullet1;
    public final TextView bullet2;
    public final TextView bullet3;
    public final AppCompatImageView close;
    public final TextView coftAcceptProcced;
    public final TextView coftDoLater;
    public final ScrollView coftMessage;
    public final TextView coftSecureCardPoints1;
    public final TextView coftSecureCardPoints2;
    public final TextView coftSecureCardPoints3;
    public final Group grpSecureConsentBtn;
    public final AppCompatImageView secureCardIcon;
    public final TextView secureYourCardTitle;
    public final TextView tvCoftConsentSubTitle;

    public CoftConsentViewBinding(Object obj, View view, int i10, TextView textView, TextView textView2, TextView textView3, AppCompatImageView appCompatImageView, TextView textView4, TextView textView5, ScrollView scrollView, TextView textView6, TextView textView7, TextView textView8, Group group, AppCompatImageView appCompatImageView2, TextView textView9, TextView textView10) {
        super(obj, view, i10);
        this.bullet1 = textView;
        this.bullet2 = textView2;
        this.bullet3 = textView3;
        this.close = appCompatImageView;
        this.coftAcceptProcced = textView4;
        this.coftDoLater = textView5;
        this.coftMessage = scrollView;
        this.coftSecureCardPoints1 = textView6;
        this.coftSecureCardPoints2 = textView7;
        this.coftSecureCardPoints3 = textView8;
        this.grpSecureConsentBtn = group;
        this.secureCardIcon = appCompatImageView2;
        this.secureYourCardTitle = textView9;
        this.tvCoftConsentSubTitle = textView10;
    }

    public static CoftConsentViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CoftConsentViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static CoftConsentViewBinding bind(View view, Object obj) {
        return (CoftConsentViewBinding) VI3TfJlk.bind(obj, view, R.layout.coft_consent_view);
    }

    @Deprecated
    public static CoftConsentViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CoftConsentViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.coft_consent_view, viewGroup, z10, obj);
    }

    public static CoftConsentViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CoftConsentViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CoftConsentViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.coft_consent_view, null, false, obj);
    }
}
