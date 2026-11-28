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
import net.one97.paytm.nativesdk.cvvHelp.model.CvvHelpModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class CvvHelpLayoutBinding extends VI3TfJlk {
    public final Button btnProceed;
    public final ImageView ivCardLogo;
    protected CvvHelpModel mCvvHelpModel;
    public final TextView tvCvvHelpTitle;
    public final TextView tvDesc;

    public CvvHelpLayoutBinding(Object obj, View view, int i10, Button button, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.btnProceed = button;
        this.ivCardLogo = imageView;
        this.tvCvvHelpTitle = textView;
        this.tvDesc = textView2;
    }

    public static CvvHelpLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CvvHelpLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CvvHelpModel getCvvHelpModel() {
        return this.mCvvHelpModel;
    }

    public abstract void setCvvHelpModel(CvvHelpModel cvvHelpModel);

    @Deprecated
    public static CvvHelpLayoutBinding bind(View view, Object obj) {
        return (CvvHelpLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.cvv_help_layout);
    }

    @Deprecated
    public static CvvHelpLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CvvHelpLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cvv_help_layout, viewGroup, z10, obj);
    }

    public static CvvHelpLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CvvHelpLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CvvHelpLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cvv_help_layout, null, false, obj);
    }
}
