package net.one97.paytm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MultipleItemDynamicModuleLoaderBinding extends VI3TfJlk {
    public final ImageView ivIcon;
    public final ProgressBar pbDownload;
    public final TextView tvDownloadPercent;
    public final TextView tvFailed;
    public final TextView tvRetry;
    public final TextView tvTitle;

    public MultipleItemDynamicModuleLoaderBinding(Object obj, View view, int i10, ImageView imageView, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.ivIcon = imageView;
        this.pbDownload = progressBar;
        this.tvDownloadPercent = textView;
        this.tvFailed = textView2;
        this.tvRetry = textView3;
        this.tvTitle = textView4;
    }

    public static MultipleItemDynamicModuleLoaderBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static MultipleItemDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static MultipleItemDynamicModuleLoaderBinding bind(View view, Object obj) {
        return (MultipleItemDynamicModuleLoaderBinding) VI3TfJlk.bind(obj, view, R.layout.multiple_item_dynamic_module_loader);
    }

    @Deprecated
    public static MultipleItemDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (MultipleItemDynamicModuleLoaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.multiple_item_dynamic_module_loader, viewGroup, z10, obj);
    }

    public static MultipleItemDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static MultipleItemDynamicModuleLoaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MultipleItemDynamicModuleLoaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.multiple_item_dynamic_module_loader, null, false, obj);
    }
}
