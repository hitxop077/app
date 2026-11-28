package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFCarouselItem13;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemCarousel13Binding extends VI3TfJlk {
    public final ConstraintLayout carousel13Container;
    public final SFBaseImageView carousel13Image;
    protected SFCarouselItem13 mHandler;
    protected Item mItem;
    protected Integer mPosition;

    public ItemCarousel13Binding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView) {
        super(obj, view, i10);
        this.carousel13Container = constraintLayout;
        this.carousel13Image = sFBaseImageView;
    }

    public static ItemCarousel13Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemCarousel13Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFCarouselItem13 getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setHandler(SFCarouselItem13 sFCarouselItem13);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemCarousel13Binding bind(View view, Object obj) {
        return (ItemCarousel13Binding) VI3TfJlk.bind(obj, view, R.layout.item_carousel_1_3);
    }

    @Deprecated
    public static ItemCarousel13Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemCarousel13Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carousel_1_3, viewGroup, z10, obj);
    }

    public static ItemCarousel13Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemCarousel13Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemCarousel13Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carousel_1_3, null, false, obj);
    }
}
