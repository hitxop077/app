package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class PostpaidVisibilityLayoutBinding extends VI3TfJlk {
    public final TextView activateAndPayBtn;
    public final LinearLayout llPostpaidVisibility;
    public final TextView postpaidMessage;
    public final TextView postpaidTitle;

    public PostpaidVisibilityLayoutBinding(Object obj, View view, int i10, TextView textView, LinearLayout linearLayout, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.activateAndPayBtn = textView;
        this.llPostpaidVisibility = linearLayout;
        this.postpaidMessage = textView2;
        this.postpaidTitle = textView3;
    }

    public static PostpaidVisibilityLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PostpaidVisibilityLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PostpaidVisibilityLayoutBinding bind(View view, Object obj) {
        return (PostpaidVisibilityLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.postpaid_visibility_layout);
    }

    @Deprecated
    public static PostpaidVisibilityLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PostpaidVisibilityLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.postpaid_visibility_layout, viewGroup, z10, obj);
    }

    public static PostpaidVisibilityLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PostpaidVisibilityLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PostpaidVisibilityLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.postpaid_visibility_layout, null, false, obj);
    }
}
