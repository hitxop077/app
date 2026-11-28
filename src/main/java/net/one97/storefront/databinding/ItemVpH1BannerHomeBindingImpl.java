package net.one97.storefront.databinding;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.adapter.SliderViewPagerAdapter;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemVpH1BannerHomeBindingImpl extends ItemVpH1BannerHomeBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    public ItemVpH1BannerHomeBindingImpl(XbU7b xbU7b, View view) {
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
        View.OnClickListener clickListener;
        String str;
        Context context;
        CustomAction customAction;
        CustomAction customAction2;
        Context context2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SliderViewPagerAdapter sliderViewPagerAdapter = this.mHandler;
        Item item = this.mItem;
        long j11 = 7 & j10;
        String description = null;
        if (j11 != 0) {
            if (sliderViewPagerAdapter != null) {
                customAction2 = sliderViewPagerAdapter.getCustomAction();
                context2 = sliderViewPagerAdapter.getContext();
                clickListener = sliderViewPagerAdapter.getClickListener(item);
            } else {
                clickListener = null;
                customAction2 = null;
                context2 = null;
            }
            String str2 = item != null ? item.getmImageUrl() : null;
            if ((j10 & 5) != 0 && item != null) {
                description = item.getDescription();
            }
            customAction = customAction2;
            context = context2;
            str = str2;
        } else {
            clickListener = null;
            str = null;
            context = null;
            customAction = null;
        }
        if ((j10 & 5) != 0 && VI3TfJlk.getBuildSdkInt() >= 4) {
            this.h1ViewpagerImage.setContentDescription(description);
        }
        if (j11 != 0) {
            this.h1ViewpagerImage.setOnClickListener(clickListener);
            ClickableRVChildViewHolder.setImageUrl(this.h1ViewpagerImage, str, 5, false, false, 0, context, false, customAction, false);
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
            this.mDirtyFlags = 4L;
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

    @Override // net.one97.storefront.databinding.ItemVpH1BannerHomeBinding
    public void setHandler(SliderViewPagerAdapter sliderViewPagerAdapter) {
        this.mHandler = sliderViewPagerAdapter;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemVpH1BannerHomeBinding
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
            setHandler((SliderViewPagerAdapter) obj);
            return true;
        }
        if (BR.item != i10) {
            return false;
        }
        setItem((Item) obj);
        return true;
    }

    private ItemVpH1BannerHomeBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.accItemH1Home.setTag(null);
        this.h1ViewpagerImage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
