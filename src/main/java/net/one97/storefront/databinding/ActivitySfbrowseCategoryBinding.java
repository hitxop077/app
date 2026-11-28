package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ActivitySfbrowseCategoryBinding extends VI3TfJlk {
    public final FrameLayout fragmentContainerSfBrowser;

    public ActivitySfbrowseCategoryBinding(Object obj, View view, int i10, FrameLayout frameLayout) {
        super(obj, view, i10);
        this.fragmentContainerSfBrowser = frameLayout;
    }

    public static ActivitySfbrowseCategoryBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivitySfbrowseCategoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivitySfbrowseCategoryBinding bind(View view, Object obj) {
        return (ActivitySfbrowseCategoryBinding) VI3TfJlk.bind(obj, view, R.layout.activity_sfbrowse_category);
    }

    @Deprecated
    public static ActivitySfbrowseCategoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivitySfbrowseCategoryBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_sfbrowse_category, viewGroup, z10, obj);
    }

    public static ActivitySfbrowseCategoryBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivitySfbrowseCategoryBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivitySfbrowseCategoryBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_sfbrowse_category, null, false, obj);
    }
}
