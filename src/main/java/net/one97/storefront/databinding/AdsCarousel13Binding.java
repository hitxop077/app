package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AdsCarousel13Binding extends VI3TfJlk {
    public final LinearLayout accClParent;
    public final RecyclerView carousel13Rv;
    public final SFBaseImageView headerImageView;
    protected View mView;

    public AdsCarousel13Binding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, RecyclerView recyclerView, SFBaseImageView sFBaseImageView) {
        super(obj, view, i10);
        this.accClParent = linearLayout;
        this.carousel13Rv = recyclerView;
        this.headerImageView = sFBaseImageView;
    }

    public static AdsCarousel13Binding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static AdsCarousel13Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setView(View view);

    @Deprecated
    public static AdsCarousel13Binding bind(android.view.View view, Object obj) {
        return (AdsCarousel13Binding) VI3TfJlk.bind(obj, view, R.layout.ads_carousel_1_3);
    }

    @Deprecated
    public static AdsCarousel13Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AdsCarousel13Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.ads_carousel_1_3, viewGroup, z10, obj);
    }

    public static AdsCarousel13Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static AdsCarousel13Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (AdsCarousel13Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.ads_carousel_1_3, null, false, obj);
    }
}
