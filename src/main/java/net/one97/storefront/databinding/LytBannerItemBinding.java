package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class LytBannerItemBinding extends VI3TfJlk {
    public final ConstraintLayout accViewPagerLayout;
    public final SFImageView avatar;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final ComposeView tickerComposeView;

    public LytBannerItemBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFImageView sFImageView, ComposeView composeView) {
        super(obj, view, i10);
        this.accViewPagerLayout = constraintLayout;
        this.avatar = sFImageView;
        this.tickerComposeView = composeView;
    }

    public static LytBannerItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytBannerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static LytBannerItemBinding bind(View view, Object obj) {
        return (LytBannerItemBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_banner_item);
    }

    @Deprecated
    public static LytBannerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytBannerItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_banner_item, viewGroup, z10, obj);
    }

    public static LytBannerItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytBannerItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytBannerItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_banner_item, null, false, obj);
    }
}
