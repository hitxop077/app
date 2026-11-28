package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class BsH5UserDetailBinding extends VI3TfJlk {
    public final ImageView cancelImg;
    public final LinearLayout clH5UserDetail;
    public final WebView h5WebView;
    public final FrameLayout itemsListContainer;
    public final TextView tvH5BottomSheetTitle;
    public final ProgressBar webviewLoadIndicator;

    public BsH5UserDetailBinding(Object obj, View view, int i10, ImageView imageView, LinearLayout linearLayout, WebView webView, FrameLayout frameLayout, TextView textView, ProgressBar progressBar) {
        super(obj, view, i10);
        this.cancelImg = imageView;
        this.clH5UserDetail = linearLayout;
        this.h5WebView = webView;
        this.itemsListContainer = frameLayout;
        this.tvH5BottomSheetTitle = textView;
        this.webviewLoadIndicator = progressBar;
    }

    public static BsH5UserDetailBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static BsH5UserDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static BsH5UserDetailBinding bind(View view, Object obj) {
        return (BsH5UserDetailBinding) VI3TfJlk.bind(obj, view, R.layout.bs_h5_user_detail);
    }

    @Deprecated
    public static BsH5UserDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (BsH5UserDetailBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bs_h5_user_detail, viewGroup, z10, obj);
    }

    public static BsH5UserDetailBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static BsH5UserDetailBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (BsH5UserDetailBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bs_h5_user_detail, null, false, obj);
    }
}
