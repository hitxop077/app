package net.one97.storefront.databinding;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemImageBannerRectComboBindingImpl extends ItemImageBannerRectComboBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    public ItemImageBannerRectComboBindingImpl(XbU7b xbU7b, View view) {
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
        boolean z10;
        boolean z11;
        int iSafeUnbox;
        int iSafeUnbox2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        Integer num2 = this.mRoundedImageCornerRadius;
        Integer num3 = this.mCornerRadius;
        View.OnClickListener clickListener = null;
        Context context = ((55 & j10) == 0 || (j10 & 51) == 0 || clickableRVChildViewHolder == null) ? null : clickableRVChildViewHolder.getContext();
        if ((j10 & 39) != 0) {
            j11 = 0;
            int iSafeUnbox3 = VI3TfJlk.safeUnbox(num);
            if (clickableRVChildViewHolder != null) {
                clickListener = clickableRVChildViewHolder.getClickListener(item, iSafeUnbox3);
            }
        } else {
            j11 = 0;
        }
        long j12 = j10 & 40;
        if (j12 != j11) {
            z10 = num2 != null;
            if (j12 != j11) {
                j10 |= z10 ? 128L : 64L;
            }
        } else {
            z10 = false;
        }
        long j13 = j10 & 51;
        if (j13 != j11) {
            z11 = num3 != null;
            if (j13 != j11) {
                j10 |= z11 ? 512L : 256L;
            }
        } else {
            z11 = false;
        }
        long j14 = j10 & 40;
        if (j14 != j11) {
            iSafeUnbox = VI3TfJlk.safeUnbox(Integer.valueOf(z10 ? num2.intValue() : 0));
        } else {
            iSafeUnbox = 0;
        }
        long j15 = 51 & j10;
        if (j15 != j11) {
            iSafeUnbox2 = VI3TfJlk.safeUnbox(Integer.valueOf(z11 ? num3.intValue() : 12));
        } else {
            iSafeUnbox2 = 0;
        }
        if (j14 != j11) {
            RoundedImageViewUtility.setRoundedImageCornerRadius(this.accImage, iSafeUnbox);
        }
        if ((j10 & 39) != j11) {
            this.accImage.setOnClickListener(clickListener);
        }
        if (j15 != j11) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.accImage, item, iSafeUnbox2, false, context);
        }
        if ((j10 & 37) != j11) {
            CommonAccessibilityBindings.setBannerContentDescription(this.accImage, num, item);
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
            this.mDirtyFlags = 32L;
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

    @Override // net.one97.storefront.databinding.ItemImageBannerRectComboBinding
    public void setCornerRadius(Integer num) {
        this.mCornerRadius = num;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.cornerRadius);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemImageBannerRectComboBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemImageBannerRectComboBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemImageBannerRectComboBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemImageBannerRectComboBinding
    public void setRoundedImageCornerRadius(Integer num) {
        this.mRoundedImageCornerRadius = num;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.roundedImageCornerRadius);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
            return true;
        }
        if (BR.roundedImageCornerRadius == i10) {
            setRoundedImageCornerRadius((Integer) obj);
            return true;
        }
        if (BR.cornerRadius != i10) {
            return false;
        }
        setCornerRadius((Integer) obj);
        return true;
    }

    private ItemImageBannerRectComboBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (RoundedImageViewUtility) objArr[1]);
        this.mDirtyFlags = -1L;
        this.accImage.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
