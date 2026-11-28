package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytJwActiveItemBinding extends VI3TfJlk {
    public final SFBaseImageView imgIcon;
    public final SFBaseImageView imgRipple;
    protected JourneyWidgetV2 mHandler;
    protected Boolean mIsLastItem;
    protected Item mItem;
    protected Integer mPosition;
    protected String mRippleImage;
    protected View mView;
    public final android.view.View vLeft;
    public final android.view.View vRight;

    public LytJwActiveItemBinding(Object obj, android.view.View view, int i10, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, android.view.View view2, android.view.View view3) {
        super(obj, view, i10);
        this.imgIcon = sFBaseImageView;
        this.imgRipple = sFBaseImageView2;
        this.vLeft = view2;
        this.vRight = view3;
    }

    public static LytJwActiveItemBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytJwActiveItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public JourneyWidgetV2 getHandler() {
        return this.mHandler;
    }

    public Boolean getIsLastItem() {
        return this.mIsLastItem;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public String getRippleImage() {
        return this.mRippleImage;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setHandler(JourneyWidgetV2 journeyWidgetV2);

    public abstract void setIsLastItem(Boolean bool);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setRippleImage(String str);

    public abstract void setView(View view);

    @Deprecated
    public static LytJwActiveItemBinding bind(android.view.View view, Object obj) {
        return (LytJwActiveItemBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_jw_active_item);
    }

    @Deprecated
    public static LytJwActiveItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytJwActiveItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_jw_active_item, viewGroup, z10, obj);
    }

    public static LytJwActiveItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytJwActiveItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytJwActiveItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_jw_active_item, null, false, obj);
    }
}
