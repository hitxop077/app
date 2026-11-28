package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentDcEmiKnowMoreBinding extends VI3TfJlk {
    public final Button btnOkay;
    public final ImageView imgCancel;
    public final AppCompatTextView tvDcEmiPoints;
    public final AppCompatTextView tvHeadingII;

    public FragmentDcEmiKnowMoreBinding(Object obj, View view, int i10, Button button, ImageView imageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i10);
        this.btnOkay = button;
        this.imgCancel = imageView;
        this.tvDcEmiPoints = appCompatTextView;
        this.tvHeadingII = appCompatTextView2;
    }

    public static FragmentDcEmiKnowMoreBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentDcEmiKnowMoreBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentDcEmiKnowMoreBinding bind(View view, Object obj) {
        return (FragmentDcEmiKnowMoreBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_dc_emi_know_more);
    }

    @Deprecated
    public static FragmentDcEmiKnowMoreBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentDcEmiKnowMoreBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_dc_emi_know_more, viewGroup, z10, obj);
    }

    public static FragmentDcEmiKnowMoreBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentDcEmiKnowMoreBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentDcEmiKnowMoreBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_dc_emi_know_more, null, false, obj);
    }
}
