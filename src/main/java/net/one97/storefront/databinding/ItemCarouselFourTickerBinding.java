package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ItemCarouselFourTickerBinding extends VI3TfJlk {
    public final ConstraintLayout accCarouselTickerContainer;
    public final SFImageView image1;
    public final SFBaseImageView imgRipple;
    public final LottieAnimationView lottieTagShine;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView tvLabel;
    public final SFRobotoTextView tvName;
    public final SFRobotoTextView tvSubtitle;

    public ItemCarouselFourTickerBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFImageView sFImageView, SFBaseImageView sFBaseImageView, LottieAnimationView lottieAnimationView, TextView textView, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2) {
        super(obj, view, i10);
        this.accCarouselTickerContainer = constraintLayout;
        this.image1 = sFImageView;
        this.imgRipple = sFBaseImageView;
        this.lottieTagShine = lottieAnimationView;
        this.tvLabel = textView;
        this.tvName = sFRobotoTextView;
        this.tvSubtitle = sFRobotoTextView2;
    }

    public static ItemCarouselFourTickerBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemCarouselFourTickerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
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

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SFItemRVViewHolder sFItemRVViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemCarouselFourTickerBinding bind(View view, Object obj) {
        return (ItemCarouselFourTickerBinding) VI3TfJlk.bind(obj, view, R.layout.item_carousel_four_ticker);
    }

    @Deprecated
    public static ItemCarouselFourTickerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemCarouselFourTickerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carousel_four_ticker, viewGroup, z10, obj);
    }

    public static ItemCarouselFourTickerBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemCarouselFourTickerBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemCarouselFourTickerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carousel_four_ticker, null, false, obj);
    }
}
