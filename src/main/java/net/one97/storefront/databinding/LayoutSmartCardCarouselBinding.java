package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.SmartCardCarouselViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutSmartCardCarouselBinding extends VI3TfJlk {
    public final LinearLayout accClRoot;
    public final RecyclerView accRvThinBanner;
    protected SmartCardCarouselViewHolder mHandler;
    protected View mView;
    public final AppCompatTextView tvTitle;
    public final AppCompatTextView tvViewAll;

    public LayoutSmartCardCarouselBinding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, RecyclerView recyclerView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i10);
        this.accClRoot = linearLayout;
        this.accRvThinBanner = recyclerView;
        this.tvTitle = appCompatTextView;
        this.tvViewAll = appCompatTextView2;
    }

    public static LayoutSmartCardCarouselBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutSmartCardCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SmartCardCarouselViewHolder getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setHandler(SmartCardCarouselViewHolder smartCardCarouselViewHolder);

    public abstract void setView(View view);

    @Deprecated
    public static LayoutSmartCardCarouselBinding bind(android.view.View view, Object obj) {
        return (LayoutSmartCardCarouselBinding) VI3TfJlk.bind(obj, view, R.layout.layout_smart_card_carousel);
    }

    @Deprecated
    public static LayoutSmartCardCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutSmartCardCarouselBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_smart_card_carousel, viewGroup, z10, obj);
    }

    public static LayoutSmartCardCarouselBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutSmartCardCarouselBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutSmartCardCarouselBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_smart_card_carousel, null, false, obj);
    }
}
