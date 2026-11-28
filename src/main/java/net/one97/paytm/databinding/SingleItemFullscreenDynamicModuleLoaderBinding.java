package net.one97.paytm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class SingleItemFullscreenDynamicModuleLoaderBinding extends VI3TfJlk {
    public final ImageView ivIcon;
    public final LinearLayout llBack;
    public final LinearLayout llFailed;
    public final ProgressBar pbDownload;
    public final RelativeLayout rlSuccess;
    public final RelativeLayout root;
    public final TextView tvBack;
    public final TextView tvDownloadPercent;
    public final TextView tvFailed;
    public final TextView tvRetry;
    public final TextView tvStatus;
    public final TextView tvTitle;

    public SingleItemFullscreenDynamicModuleLoaderBinding(Object obj, View view, int i10, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, ProgressBar progressBar, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i10);
        this.ivIcon = imageView;
        this.llBack = linearLayout;
        this.llFailed = linearLayout2;
        this.pbDownload = progressBar;
        this.rlSuccess = relativeLayout;
        this.root = relativeLayout2;
        this.tvBack = textView;
        this.tvDownloadPercent = textView2;
        this.tvFailed = textView3;
        this.tvRetry = textView4;
        this.tvStatus = textView5;
        this.tvTitle = textView6;
    }

    public static SingleItemFullscreenDynamicModuleLoaderBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SingleItemFullscreenDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SingleItemFullscreenDynamicModuleLoaderBinding bind(View view, Object obj) {
        return (SingleItemFullscreenDynamicModuleLoaderBinding) VI3TfJlk.bind(obj, view, R.layout.single_item_fullscreen_dynamic_module_loader);
    }

    @Deprecated
    public static SingleItemFullscreenDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SingleItemFullscreenDynamicModuleLoaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.single_item_fullscreen_dynamic_module_loader, viewGroup, z10, obj);
    }

    public static SingleItemFullscreenDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SingleItemFullscreenDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SingleItemFullscreenDynamicModuleLoaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.single_item_fullscreen_dynamic_module_loader, null, false, obj);
    }
}
