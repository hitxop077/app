package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytJwActiveItemBindingImpl extends LytJwActiveItemBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback89;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public LytJwActiveItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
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

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        JourneyWidgetV2 journeyWidgetV2 = this.mHandler;
        Item item = this.mItem;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (journeyWidgetV2 != null) {
            journeyWidgetV2.handleJWRVClick(view2, item);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e A[PHI: r2
  0x002e: PHI (r2v1 long) = (r2v0 long), (r2v6 long) binds: [B:7:0x0019, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        CustomAction customAction;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mIsLastItem;
        Item item = this.mItem;
        JourneyWidgetV2 journeyWidgetV2 = this.mHandler;
        String str = this.mRippleImage;
        long j11 = j10 & 68;
        if (j11 != 0) {
            boolean zSafeUnbox = VI3TfJlk.safeUnbox(bool);
            if (j11 != 0) {
                j10 |= zSafeUnbox ? 256L : 128L;
            }
            if (zSafeUnbox) {
                i10 = 4;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        long j12 = 81 & j10;
        if ((113 & j10) != 0) {
            customAction = journeyWidgetV2 != null ? journeyWidgetV2.getmCustomAction() : null;
        } else {
            customAction = null;
        }
        long j13 = 112 & j10;
        if ((65 & j10) != 0) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.imgIcon, item, 0, false, null);
        }
        if (j13 != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.imgRipple, str, 0, false, false, 0, null, false, customAction, true);
        }
        CustomAction customAction2 = customAction;
        if ((64 & j10) != 0) {
            this.mboundView0.setOnClickListener(this.mCallback89);
        }
        if (j12 != 0) {
            JourneyWidgetV2.setGradientBackground(this.vLeft, item, JourneyWidgetV2.KEY_CURRENT_COLOR, customAction2);
            JourneyWidgetV2.setGradientBackground(this.vRight, item, JourneyWidgetV2.KEY_INACTIVE_COLOR, customAction2);
        }
        if ((j10 & 68) != 0) {
            this.vRight.setVisibility(i10);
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
            this.mDirtyFlags = 64L;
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

    @Override // net.one97.storefront.databinding.LytJwActiveItemBinding
    public void setHandler(JourneyWidgetV2 journeyWidgetV2) {
        this.mHandler = journeyWidgetV2;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytJwActiveItemBinding
    public void setIsLastItem(Boolean bool) {
        this.mIsLastItem = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.isLastItem);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytJwActiveItemBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytJwActiveItemBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
    }

    @Override // net.one97.storefront.databinding.LytJwActiveItemBinding
    public void setRippleImage(String str) {
        this.mRippleImage = str;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.rippleImage);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.isLastItem == i10) {
            setIsLastItem((Boolean) obj);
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
        if (BR.handler == i10) {
            setHandler((JourneyWidgetV2) obj);
            return true;
        }
        if (BR.rippleImage == i10) {
            setRippleImage((String) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.LytJwActiveItemBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LytJwActiveItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (SFBaseImageView) objArr[4], (SFBaseImageView) objArr[3], (View) objArr[1], (View) objArr[2]);
        this.mDirtyFlags = -1L;
        this.imgIcon.setTag(null);
        this.imgRipple.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.vLeft.setTag(null);
        this.vRight.setTag(null);
        setRootTag(view);
        this.mCallback89 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
