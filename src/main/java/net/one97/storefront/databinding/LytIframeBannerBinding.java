package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytIframeBannerBinding extends VI3TfJlk {
    public final ConstraintLayout accViewPagerLayout;
    public final SFImageView avatar;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final Gyx10a webviewStub;

    public LytIframeBannerBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFImageView sFImageView, Gyx10a gyx10a) {
        super(obj, view, i10);
        this.accViewPagerLayout = constraintLayout;
        this.avatar = sFImageView;
        this.webviewStub = gyx10a;
    }

    public static LytIframeBannerBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytIframeBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFItemRVViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setHandler(SFItemRVViewHolder sFItemRVViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static LytIframeBannerBinding bind(View view, Object obj) {
        return (LytIframeBannerBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_iframe_banner);
    }

    @Deprecated
    public static LytIframeBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytIframeBannerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_iframe_banner, viewGroup, z10, obj);
    }

    public static LytIframeBannerBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytIframeBannerBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytIframeBannerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_iframe_banner, null, false, obj);
    }
}
