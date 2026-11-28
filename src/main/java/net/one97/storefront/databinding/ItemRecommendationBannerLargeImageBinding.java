package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFRecoItemVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemRecommendationBannerLargeImageBinding extends VI3TfJlk {
    public final SFBaseImageView bgImage;
    public final SFRobotoTextView cta;
    public final SFBaseImageView image;
    protected SFRecoItemVH mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final SFRobotoTextView subTitle;
    public final SFRobotoTextView title;

    public ItemRecommendationBannerLargeImageBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, SFRobotoTextView sFRobotoTextView, SFBaseImageView sFBaseImageView2, SFRobotoTextView sFRobotoTextView2, SFRobotoTextView sFRobotoTextView3) {
        super(obj, view, i10);
        this.bgImage = sFBaseImageView;
        this.cta = sFRobotoTextView;
        this.image = sFBaseImageView2;
        this.subTitle = sFRobotoTextView2;
        this.title = sFRobotoTextView3;
    }

    public static ItemRecommendationBannerLargeImageBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemRecommendationBannerLargeImageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFRecoItemVH getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setHandler(SFRecoItemVH sFRecoItemVH);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemRecommendationBannerLargeImageBinding bind(View view, Object obj) {
        return (ItemRecommendationBannerLargeImageBinding) VI3TfJlk.bind(obj, view, R.layout.item_recommendation_banner_large_image);
    }

    @Deprecated
    public static ItemRecommendationBannerLargeImageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemRecommendationBannerLargeImageBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_recommendation_banner_large_image, viewGroup, z10, obj);
    }

    public static ItemRecommendationBannerLargeImageBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemRecommendationBannerLargeImageBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemRecommendationBannerLargeImageBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_recommendation_banner_large_image, null, false, obj);
    }
}
