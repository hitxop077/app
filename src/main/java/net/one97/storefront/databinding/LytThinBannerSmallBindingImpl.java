package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonLayoutBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytThinBannerSmallBindingImpl extends LytThinBannerSmallBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    public LytThinBannerSmallBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 2, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        int i10;
        View.OnClickListener clickListener;
        String str;
        String str2;
        String parentType;
        String str3;
        String storefrontUiType;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        long j12 = 15 & j10;
        if (j12 != 0) {
            if ((j10 & 9) == 0 || item == null) {
                parentType = null;
                str3 = null;
                storefrontUiType = null;
            } else {
                parentType = item.getParentType();
                str3 = item.getmClassName();
                storefrontUiType = item.getStorefrontUiType();
            }
            int bannerCornerRadius = (j10 & 11) != 0 ? HomeRevampV3.getBannerCornerRadius(sFItemRVViewHolder, item) : 0;
            clickListener = sFItemRVViewHolder != null ? sFItemRVViewHolder.getClickListener(item, VI3TfJlk.safeUnbox(num)) : null;
            str = str3;
            str2 = storefrontUiType;
            j11 = 11;
            i10 = bannerCornerRadius;
        } else {
            j11 = 11;
            i10 = 0;
            clickListener = null;
            str = null;
            str2 = null;
            parentType = null;
        }
        if ((9 & j10) != r4) {
            CommonLayoutBindings.setBannerDimensionRatio(this.accViewPagerLayout, parentType);
            CommonLayoutBindings.setBannerMargins(this.accViewPagerLayout, str, str2);
        }
        if (j12 != 0) {
            this.avatar.setOnClickListener(clickListener);
        }
        if ((j10 & j11) != r4) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.avatar, item, i10, false, null);
            CommonColorBindings.setV3Foreground(this.avatar, sFItemRVViewHolder, item);
        }
        if ((j10 & 13) != 0) {
            CommonAccessibilityBindings.setBannerContentDescription(this.avatar, num, item);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LytThinBannerSmallBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytThinBannerSmallBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytThinBannerSmallBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((SFItemRVViewHolder) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.position != i10) {
            return false;
        }
        setPosition((Integer) obj);
        return true;
    }

    private LytThinBannerSmallBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (SFImageView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.accViewPagerLayout.setTag(null);
        this.avatar.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
