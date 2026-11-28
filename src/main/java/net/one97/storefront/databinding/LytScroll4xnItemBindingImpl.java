package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytScroll4xnItemBindingImpl extends LytScroll4xnItemBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(5);
        sIncludes = hicDZW;
        int i10 = R.layout.item_smart_grp_grid;
        hicDZW.eszJ2B0a(0, new String[]{"item_smart_grp_grid", "item_smart_grp_grid", "item_smart_grp_grid", "item_smart_grp_grid"}, new int[]{1, 2, 3, 4}, new int[]{i10, i10, i10, i10});
        sViewsWithIds = null;
    }

    public LytScroll4xnItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    private boolean onChangeAccItem1(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeAccItem2(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeAccItem3(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeAccItem4(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeItem1Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeItem2Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangeItem3Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeItem4Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0076 A[PHI: r2
  0x0076: PHI (r2v2 long) = (r2v1 long), (r2v24 long) binds: [B:22:0x0059, B:31:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        int i11;
        int i12;
        long j11;
        int i13;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem3Model;
        Integer num = this.mActualPos2;
        Integer num2 = this.mActualPos4;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        Item item2 = this.mItem1Model;
        Item item3 = this.mItem4Model;
        CustomAction customAction = this.mCustomAction;
        Integer num3 = this.mActualPos3;
        Item item4 = this.mItem2Model;
        Integer num4 = this.mActualPos1;
        long j12 = j10 & 32772;
        if (j12 != 0) {
            boolean z10 = item != null;
            if (j12 != 0) {
                j10 |= z10 ? 524288L : 262144L;
            }
            i10 = z10 ? 0 : 8;
        } else {
            i10 = 0;
        }
        long j13 = j10 & 32776;
        if (j13 == r4) {
            i11 = 0;
        } else {
            boolean z11 = item2 != null;
            if (j13 != r4) {
                j10 |= z11 ? 8388608L : 4194304L;
            }
            if (z11) {
                i11 = 0;
            } else {
                i11 = 8;
            }
        }
        long j14 = j10 & 32800;
        if (j14 != r4) {
            boolean z12 = item3 != null;
            if (j14 != r4) {
                j10 |= z12 ? 2097152L : 1048576L;
            }
            i12 = z12 ? 0 : 8;
        } else {
            i12 = 0;
        }
        long j15 = j10 & 33024;
        if (j15 != r4) {
            boolean z13 = item4 != null;
            if (j15 != r4) {
                j10 |= z13 ? 131072L : 65536L;
            }
            long j16 = j10;
            i13 = z13 ? 0 : 8;
            j11 = j16;
        } else {
            j11 = j10;
            i13 = 0;
        }
        long j17 = j11 & 49152;
        if ((j11 & 34816) != r4) {
            this.accItem1.setHandler(clickableRVChildViewHolder);
            this.accItem2.setHandler(clickableRVChildViewHolder);
            this.accItem3.setHandler(clickableRVChildViewHolder);
            this.accItem4.setHandler(clickableRVChildViewHolder);
        }
        if ((j11 & 32776) != r4) {
            this.accItem1.setItem(item2);
            this.accItem1.getRoot().setVisibility(i11);
        }
        if (j17 != r4) {
            this.accItem1.setPosition(num4);
        }
        if ((j11 & 36864) != r4) {
            this.accItem1.setCustomAction(customAction);
            this.accItem2.setCustomAction(customAction);
            this.accItem3.setCustomAction(customAction);
            this.accItem4.setCustomAction(customAction);
        }
        if ((j11 & 33024) != r4) {
            this.accItem2.setItem(item4);
            this.accItem2.getRoot().setVisibility(i13);
        }
        if ((j11 & 33280) != r4) {
            this.accItem2.setPosition(num);
        }
        if ((j11 & 32772) != r4) {
            this.accItem3.setItem(item);
            this.accItem3.getRoot().setVisibility(i10);
        }
        if ((j11 & 40960) != r4) {
            this.accItem3.setPosition(num3);
        }
        if ((j11 & 32800) != r4) {
            this.accItem4.setItem(item3);
            this.accItem4.getRoot().setVisibility(i12);
        }
        if ((j11 & 33792) != 0) {
            this.accItem4.setPosition(num2);
        }
        VI3TfJlk.executeBindingsOn(this.accItem1);
        VI3TfJlk.executeBindingsOn(this.accItem2);
        VI3TfJlk.executeBindingsOn(this.accItem3);
        VI3TfJlk.executeBindingsOn(this.accItem4);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.accItem1.hasPendingBindings() || this.accItem2.hasPendingBindings() || this.accItem3.hasPendingBindings() || this.accItem4.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 32768L;
        }
        this.accItem1.invalidateAll();
        this.accItem2.invalidateAll();
        this.accItem3.invalidateAll();
        this.accItem4.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeAccItem1((ItemSmartGrpGridBinding) obj, i11);
            case 1:
                return onChangeAccItem3((ItemSmartGrpGridBinding) obj, i11);
            case 2:
                return onChangeItem3Model((Item) obj, i11);
            case 3:
                return onChangeItem1Model((Item) obj, i11);
            case 4:
                return onChangeAccItem4((ItemSmartGrpGridBinding) obj, i11);
            case 5:
                return onChangeItem4Model((Item) obj, i11);
            case 6:
                return onChangeAccItem2((ItemSmartGrpGridBinding) obj, i11);
            case 7:
                return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
            case 8:
                return onChangeItem2Model((Item) obj, i11);
            default:
                return false;
        }
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnItemBinding
    public void setActualPos1(Integer num) {
        this.mActualPos1 = num;
        synchronized (this) {
            this.mDirtyFlags |= 16384;
        }
        notifyPropertyChanged(BR.actualPos1);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnItemBinding
    public void setActualPos2(Integer num) {
        this.mActualPos2 = num;
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        notifyPropertyChanged(BR.actualPos2);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnItemBinding
    public void setActualPos3(Integer num) {
        this.mActualPos3 = num;
        synchronized (this) {
            this.mDirtyFlags |= 8192;
        }
        notifyPropertyChanged(BR.actualPos3);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnItemBinding
    public void setActualPos4(Integer num) {
        this.mActualPos4 = num;
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        notifyPropertyChanged(BR.actualPos4);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnItemBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4096;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnItemBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2048;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnItemBinding
    public void setItem1Model(Item item) {
        updateRegistration(3, item);
        this.mItem1Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.item1Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnItemBinding
    public void setItem2Model(Item item) {
        updateRegistration(8, item);
        this.mItem2Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.item2Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnItemBinding
    public void setItem3Model(Item item) {
        updateRegistration(2, item);
        this.mItem3Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.item3Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnItemBinding
    public void setItem4Model(Item item) {
        updateRegistration(5, item);
        this.mItem4Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.item4Model);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.accItem1.setLifecycleOwner(rkdvoZ);
        this.accItem2.setLifecycleOwner(rkdvoZ);
        this.accItem3.setLifecycleOwner(rkdvoZ);
        this.accItem4.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item3Model == i10) {
            setItem3Model((Item) obj);
            return true;
        }
        if (BR.actualPos2 == i10) {
            setActualPos2((Integer) obj);
            return true;
        }
        if (BR.actualPos4 == i10) {
            setActualPos4((Integer) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.item1Model == i10) {
            setItem1Model((Item) obj);
            return true;
        }
        if (BR.item4Model == i10) {
            setItem4Model((Item) obj);
            return true;
        }
        if (BR.customAction == i10) {
            setCustomAction((CustomAction) obj);
            return true;
        }
        if (BR.actualPos3 == i10) {
            setActualPos3((Integer) obj);
            return true;
        }
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.item2Model == i10) {
            setItem2Model((Item) obj);
            return true;
        }
        if (BR.actualPos1 != i10) {
            return false;
        }
        setActualPos1((Integer) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnItemBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        this.mView = view;
    }

    private LytScroll4xnItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 9, (ItemSmartGrpGridBinding) objArr[1], (ItemSmartGrpGridBinding) objArr[2], (ItemSmartGrpGridBinding) objArr[3], (ItemSmartGrpGridBinding) objArr[4], (LinearLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.accItem1);
        setContainedBinding(this.accItem2);
        setContainedBinding(this.accItem3);
        setContainedBinding(this.accItem4);
        this.accLlParent.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
