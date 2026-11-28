package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.BannerFestiveVH;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class BannerFestiveBindingImpl extends BannerFestiveBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public BannerFestiveBindingImpl(XbU7b xbU7b, View view) {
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

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        BannerFestiveVH bannerFestiveVH = this.mHandler;
        Item item = this.mItem;
        long j11 = 13 & j10;
        View.OnClickListener clickListener = null;
        if (j11 != 0) {
            String str2 = ((j10 & 9) == 0 || item == null) ? null : item.getmImageUrl();
            clickListener = bannerFestiveVH != null ? bannerFestiveVH.getClickListener(item) : null;
            str = str2;
        } else {
            str = null;
        }
        if ((j10 & 9) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.ivFestiveBanner, str, 0, false, true, 0, null, false, null, false);
        }
        if (j11 != 0) {
            this.mboundView0.setOnClickListener(clickListener);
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
        if (i10 == 0) {
            return onChangeItem((Item) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.BannerFestiveBinding
    public void setHandler(BannerFestiveVH bannerFestiveVH) {
        this.mHandler = bannerFestiveVH;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.BannerFestiveBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((BannerFestiveVH) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.BannerFestiveBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        this.mView = view;
    }

    private BannerFestiveBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (SFImageView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.ivFestiveBanner.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
