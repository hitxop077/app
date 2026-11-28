package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytScroll4xnBinding extends VI3TfJlk {
    public final LinearLayout accLlParent;
    public final ViewPager2 accPager;
    public final TabLayout intoTabLayout;
    protected View mView;

    public LytScroll4xnBinding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, ViewPager2 viewPager2, TabLayout tabLayout) {
        super(obj, view, i10);
        this.accLlParent = linearLayout;
        this.accPager = viewPager2;
        this.intoTabLayout = tabLayout;
    }

    public static LytScroll4xnBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytScroll4xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setView(View view);

    @Deprecated
    public static LytScroll4xnBinding bind(android.view.View view, Object obj) {
        return (LytScroll4xnBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_scroll_4xn);
    }

    @Deprecated
    public static LytScroll4xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytScroll4xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_scroll_4xn, viewGroup, z10, obj);
    }

    public static LytScroll4xnBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytScroll4xnBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytScroll4xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_scroll_4xn, null, false, obj);
    }
}
