package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class UpiEncouragementStripBinding extends VI3TfJlk {
    public final ImageView upiIcon;
    public final TextView upiPayText;

    public UpiEncouragementStripBinding(Object obj, View view, int i10, ImageView imageView, TextView textView) {
        super(obj, view, i10);
        this.upiIcon = imageView;
        this.upiPayText = textView;
    }

    public static UpiEncouragementStripBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UpiEncouragementStripBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static UpiEncouragementStripBinding bind(View view, Object obj) {
        return (UpiEncouragementStripBinding) VI3TfJlk.bind(obj, view, R.layout.upi_encouragement_strip);
    }

    @Deprecated
    public static UpiEncouragementStripBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UpiEncouragementStripBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_encouragement_strip, viewGroup, z10, obj);
    }

    public static UpiEncouragementStripBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UpiEncouragementStripBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UpiEncouragementStripBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_encouragement_strip, null, false, obj);
    }
}
