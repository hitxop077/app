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
public abstract class LytJwInactiveItemBinding extends VI3TfJlk {
    public final SFBaseImageView imgIcon;
    protected JourneyWidgetV2 mHandler;
    protected Boolean mIsComplete;
    protected Boolean mIsFirstItem;
    protected Item mItem;
    protected Integer mPosition;
    protected View mView;
    public final android.view.View vLeft;

    public LytJwInactiveItemBinding(Object obj, android.view.View view, int i10, SFBaseImageView sFBaseImageView, android.view.View view2) {
        super(obj, view, i10);
        this.imgIcon = sFBaseImageView;
        this.vLeft = view2;
    }

    public static LytJwInactiveItemBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytJwInactiveItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public JourneyWidgetV2 getHandler() {
        return this.mHandler;
    }

    public Boolean getIsComplete() {
        return this.mIsComplete;
    }

    public Boolean getIsFirstItem() {
        return this.mIsFirstItem;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setHandler(JourneyWidgetV2 journeyWidgetV2);

    public abstract void setIsComplete(Boolean bool);

    public abstract void setIsFirstItem(Boolean bool);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static LytJwInactiveItemBinding bind(android.view.View view, Object obj) {
        return (LytJwInactiveItemBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_jw_inactive_item);
    }

    @Deprecated
    public static LytJwInactiveItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytJwInactiveItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_jw_inactive_item, viewGroup, z10, obj);
    }

    public static LytJwInactiveItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytJwInactiveItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytJwInactiveItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_jw_inactive_item, null, false, obj);
    }
}
