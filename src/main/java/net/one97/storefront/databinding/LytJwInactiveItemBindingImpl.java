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
public class LytJwInactiveItemBindingImpl extends LytJwInactiveItemBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback91;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public LytJwInactiveItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 3, sIncludes, sViewsWithIds));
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

    /* JADX WARN: Code duplicated, block: B:31:0x005a A[PHI: r2
  0x005a: PHI (r2v2 long) = (r2v1 long), (r2v7 long) binds: [B:22:0x0043, B:29:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        CustomAction customAction;
        String str;
        int i10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        JourneyWidgetV2 journeyWidgetV2 = this.mHandler;
        Item item = this.mItem;
        Boolean bool = this.mIsComplete;
        Boolean bool2 = this.mIsFirstItem;
        long j11 = j10 & 85;
        if (j11 != 0) {
            customAction = journeyWidgetV2 != null ? journeyWidgetV2.getmCustomAction() : null;
            boolean zSafeUnbox = VI3TfJlk.safeUnbox(bool);
            if (j11 != 0) {
                j10 |= zSafeUnbox ? 1024L : 512L;
            }
            str = zSafeUnbox ? JourneyWidgetV2.KEY_COMPLETE_COLOR : JourneyWidgetV2.KEY_INACTIVE_COLOR;
        } else {
            customAction = null;
            str = null;
        }
        long j12 = j10 & 96;
        if (j12 != 0) {
            boolean zSafeUnbox2 = VI3TfJlk.safeUnbox(bool2);
            if (j12 != 0) {
                j10 |= zSafeUnbox2 ? 256L : 128L;
            }
            if (zSafeUnbox2) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        if ((j10 & 65) != 0) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.imgIcon, item, 0, false, null);
        }
        if ((64 & j10) != 0) {
            this.mboundView0.setOnClickListener(this.mCallback91);
        }
        if ((j10 & 96) != 0) {
            this.vLeft.setVisibility(i10);
        }
        if ((j10 & 85) != 0) {
            JourneyWidgetV2.setGradientBackground(this.vLeft, item, str, customAction);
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

    @Override // net.one97.storefront.databinding.LytJwInactiveItemBinding
    public void setHandler(JourneyWidgetV2 journeyWidgetV2) {
        this.mHandler = journeyWidgetV2;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytJwInactiveItemBinding
    public void setIsComplete(Boolean bool) {
        this.mIsComplete = bool;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.isComplete);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytJwInactiveItemBinding
    public void setIsFirstItem(Boolean bool) {
        this.mIsFirstItem = bool;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.isFirstItem);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytJwInactiveItemBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytJwInactiveItemBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((JourneyWidgetV2) obj);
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
        if (BR.isComplete == i10) {
            setIsComplete((Boolean) obj);
            return true;
        }
        if (BR.isFirstItem == i10) {
            setIsFirstItem((Boolean) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.LytJwInactiveItemBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LytJwInactiveItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (SFBaseImageView) objArr[2], (View) objArr[1]);
        this.mDirtyFlags = -1L;
        this.imgIcon.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.vLeft.setTag(null);
        setRootTag(view);
        this.mCallback91 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
