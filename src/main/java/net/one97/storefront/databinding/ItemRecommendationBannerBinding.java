package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFRecoItemVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemRecommendationBannerBinding extends VI3TfJlk {
    public final SFRobotoTextView categoryTitle;
    public final SFRobotoTextView categorycta;
    public final View firstItemImageContainer;
    public final Group gridContainer1;
    public final SFBaseImageView groupImageView;
    protected SFRecoItemVH mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final ConstraintLayout mainLayoutReco;
    public final TextView recoLabel;

    public ItemRecommendationBannerBinding(Object obj, View view, int i10, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2, View view2, Group group, SFBaseImageView sFBaseImageView, ConstraintLayout constraintLayout, TextView textView) {
        super(obj, view, i10);
        this.categoryTitle = sFRobotoTextView;
        this.categorycta = sFRobotoTextView2;
        this.firstItemImageContainer = view2;
        this.gridContainer1 = group;
        this.groupImageView = sFBaseImageView;
        this.mainLayoutReco = constraintLayout;
        this.recoLabel = textView;
    }

    public static ItemRecommendationBannerBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemRecommendationBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemRecommendationBannerBinding bind(View view, Object obj) {
        return (ItemRecommendationBannerBinding) VI3TfJlk.bind(obj, view, R.layout.item_recommendation_banner);
    }

    @Deprecated
    public static ItemRecommendationBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemRecommendationBannerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_recommendation_banner, viewGroup, z10, obj);
    }

    public static ItemRecommendationBannerBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemRecommendationBannerBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemRecommendationBannerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_recommendation_banner, null, false, obj);
    }
}
