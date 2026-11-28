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
public abstract class NativeRetryLayoutBinding extends VI3TfJlk {
    public final View bottomSeparator1;
    public final Button btnProceed;
    public final TextView nativeMessage;
    public final ImageView retryImage;
    public final TextView title;

    public NativeRetryLayoutBinding(Object obj, View view, int i10, View view2, Button button, TextView textView, ImageView imageView, TextView textView2) {
        super(obj, view, i10);
        this.bottomSeparator1 = view2;
        this.btnProceed = button;
        this.nativeMessage = textView;
        this.retryImage = imageView;
        this.title = textView2;
    }

    public static NativeRetryLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NativeRetryLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static NativeRetryLayoutBinding bind(View view, Object obj) {
        return (NativeRetryLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.native_retry_layout);
    }

    @Deprecated
    public static NativeRetryLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NativeRetryLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_retry_layout, viewGroup, z10, obj);
    }

    public static NativeRetryLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NativeRetryLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NativeRetryLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_retry_layout, null, false, obj);
    }
}
