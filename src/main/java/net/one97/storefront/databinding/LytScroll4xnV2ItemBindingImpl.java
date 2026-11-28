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
public class LytScroll4xnV2ItemBindingImpl extends LytScroll4xnV2ItemBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(11);
        sIncludes = hicDZW;
        int i10 = R.layout.item_smart_grp_grid;
        hicDZW.eszJ2B0a(1, new String[]{"item_smart_grp_grid", "item_smart_grp_grid", "item_smart_grp_grid", "item_smart_grp_grid"}, new int[]{3, 4, 5, 6}, new int[]{i10, i10, i10, i10});
        hicDZW.eszJ2B0a(2, new String[]{"item_smart_grp_grid", "item_smart_grp_grid", "item_smart_grp_grid", "item_smart_grp_grid"}, new int[]{7, 8, 9, 10}, new int[]{i10, i10, i10, i10});
        sViewsWithIds = null;
    }

    public LytScroll4xnV2ItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 11, sIncludes, sViewsWithIds));
    }

    private boolean onChangeAccItem1(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeAccItem2(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeAccItem3(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        return true;
    }

    private boolean onChangeAccItem4(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16384;
        }
        return true;
    }

    private boolean onChangeAccItem5(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeAccItem6(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeAccItem7(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        return true;
    }

    private boolean onChangeAccItem8(ItemSmartGrpGridBinding itemSmartGrpGridBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4096;
        }
        return true;
    }

    private boolean onChangeItem1Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8192;
        }
        return true;
    }

    private boolean onChangeItem2Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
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
            this.mDirtyFlags |= 32768;
        }
        return true;
    }

    private boolean onChangeItem5Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangeItem6Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeItem7Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 65536;
        }
        return true;
    }

    private boolean onChangeItem8Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2048;
        }
        return true;
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem3Model;
        Integer num = this.mActualPos4;
        Integer num2 = this.mActualPos8;
        Item item2 = this.mItem6Model;
        Integer num3 = this.mActualPos5;
        Item item3 = this.mItem2Model;
        Integer num4 = this.mActualPos1;
        Item item4 = this.mItem5Model;
        Integer num5 = this.mActualPos2;
        Item item5 = this.mItem8Model;
        Integer num6 = this.mActualPos6;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        Item item6 = this.mItem1Model;
        long j11 = j10;
        Item item7 = this.mItem4Model;
        CustomAction customAction = this.mCustomAction;
        Integer num7 = this.mActualPos3;
        Integer num8 = this.mActualPos7;
        Item item8 = this.mItem7Model;
        long j12 = j11 & 134217732;
        if (j12 != 0) {
            boolean z10 = item != null;
            if (j12 != 0) {
                j11 |= z10 ? 549755813888L : 274877906944L;
            }
            i10 = z10 ? 0 : 8;
        } else {
            i10 = 0;
        }
        long j13 = j11 & 134217736;
        if (j13 != 0) {
            boolean z11 = item2 != null;
            if (j13 != 0) {
                j11 |= z11 ? 34359738368L : 17179869184L;
            }
            i11 = z11 ? 0 : 8;
        } else {
            i11 = 0;
        }
        long j14 = j11 & 134217856;
        if (j14 != 0) {
            boolean z12 = item3 != null;
            if (j14 != 0) {
                j11 |= z12 ? 137438953472L : 68719476736L;
            }
            i12 = z12 ? 0 : 8;
        } else {
            i12 = 0;
        }
        long j15 = j11 & 134217984;
        if (j15 != 0) {
            boolean z13 = item4 != null;
            if (j15 != 0) {
                j11 |= z13 ? 536870912L : 268435456L;
            }
            i13 = z13 ? 0 : 8;
        } else {
            i13 = 0;
        }
        long j16 = j11 & 134219776;
        if (j16 != 0) {
            boolean z14 = item5 != null;
            if (j16 != 0) {
                j11 |= z14 ? 2147483648L : 1073741824L;
            }
            i14 = z14 ? 0 : 8;
        } else {
            i14 = 0;
        }
        long j17 = j11 & 134225920;
        if (j17 != 0) {
            boolean z15 = item6 != null;
            if (j17 != 0) {
                j11 |= z15 ? 8796093022208L : 4398046511104L;
            }
            i15 = z15 ? 0 : 8;
        } else {
            i15 = 0;
        }
        long j18 = j11 & 134250496;
        if (j18 != 0) {
            boolean z16 = item7 != null;
            if (j18 != 0) {
                j11 |= z16 ? 2199023255552L : 1099511627776L;
            }
            i16 = z16 ? 0 : 8;
        } else {
            i16 = 0;
        }
        long j19 = j11 & 134283264;
        if (j19 != 0) {
            boolean z17 = item8 != 0;
            if (j19 != 0) {
                j11 |= z17 ? 8589934592L : 4294967296L;
            }
            i17 = z17 ? 0 : 8;
        } else {
            i17 = 0;
        }
        if ((j11 & 142606336) != 0) {
            this.accItem1.setHandler(clickableRVChildViewHolder);
            this.accItem2.setHandler(clickableRVChildViewHolder);
            this.accItem3.setHandler(clickableRVChildViewHolder);
            this.accItem4.setHandler(clickableRVChildViewHolder);
            this.accItem5.setHandler(clickableRVChildViewHolder);
            this.accItem6.setHandler(clickableRVChildViewHolder);
            this.accItem7.setHandler(clickableRVChildViewHolder);
            this.accItem8.setHandler(clickableRVChildViewHolder);
        }
        if ((j11 & 134225920) != 0) {
            this.accItem1.setItem(item6);
            this.accItem1.getRoot().setVisibility(i15);
        }
        if ((j11 & 135266304) != 0) {
            this.accItem1.setPosition(num4);
        }
        if ((j11 & 150994944) != 0) {
            this.accItem1.setCustomAction(customAction);
            this.accItem2.setCustomAction(customAction);
            this.accItem3.setCustomAction(customAction);
            this.accItem4.setCustomAction(customAction);
            this.accItem5.setCustomAction(customAction);
            this.accItem6.setCustomAction(customAction);
            this.accItem7.setCustomAction(customAction);
            this.accItem8.setCustomAction(customAction);
        }
        if ((j11 & 134217856) != 0) {
            this.accItem2.getRoot().setVisibility(i12);
            this.accItem2.setItem(item3);
        }
        if ((j11 & 136314880) != 0) {
            this.accItem2.setPosition(num5);
        }
        if ((j11 & 134217732) != 0) {
            this.accItem3.setItem(item);
            this.accItem3.getRoot().setVisibility(i10);
        }
        if ((j11 & 167772160) != 0) {
            this.accItem3.setPosition(num7);
        }
        if ((j11 & 134250496) != 0) {
            this.accItem4.setItem(item7);
            this.accItem4.getRoot().setVisibility(i16);
        }
        if ((j11 & 134348800) != 0) {
            this.accItem4.setPosition(num);
        }
        if ((j11 & 134217984) != 0) {
            this.accItem5.setItem(item4);
            this.accItem5.getRoot().setVisibility(i13);
        }
        if ((j11 & 134742016) != 0) {
            this.accItem5.setPosition(num3);
        }
        if ((j11 & 134217736) != 0) {
            this.accItem6.setItem(item2);
            this.accItem6.getRoot().setVisibility(i11);
        }
        if ((j11 & 138412032) != 0) {
            this.accItem6.setPosition(num6);
        }
        if ((j11 & 134283264) != 0) {
            this.accItem7.setItem(item8);
            this.accItem7.getRoot().setVisibility(i17);
        }
        if ((j11 & 201326592) != 0) {
            this.accItem7.setPosition(num8);
        }
        if ((j11 & 134219776) != 0) {
            this.accItem8.setItem(item5);
            this.accItem8.getRoot().setVisibility(i14);
        }
        if ((j11 & 134479872) != 0) {
            this.accItem8.setPosition(num2);
        }
        VI3TfJlk.executeBindingsOn(this.accItem1);
        VI3TfJlk.executeBindingsOn(this.accItem3);
        VI3TfJlk.executeBindingsOn(this.accItem5);
        VI3TfJlk.executeBindingsOn(this.accItem7);
        VI3TfJlk.executeBindingsOn(this.accItem2);
        VI3TfJlk.executeBindingsOn(this.accItem4);
        VI3TfJlk.executeBindingsOn(this.accItem6);
        VI3TfJlk.executeBindingsOn(this.accItem8);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.accItem1.hasPendingBindings() || this.accItem3.hasPendingBindings() || this.accItem5.hasPendingBindings() || this.accItem7.hasPendingBindings() || this.accItem2.hasPendingBindings() || this.accItem4.hasPendingBindings() || this.accItem6.hasPendingBindings() || this.accItem8.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 134217728L;
        }
        this.accItem1.invalidateAll();
        this.accItem3.invalidateAll();
        this.accItem5.invalidateAll();
        this.accItem7.invalidateAll();
        this.accItem2.invalidateAll();
        this.accItem4.invalidateAll();
        this.accItem6.invalidateAll();
        this.accItem8.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeAccItem5((ItemSmartGrpGridBinding) obj, i11);
            case 1:
                return onChangeAccItem1((ItemSmartGrpGridBinding) obj, i11);
            case 2:
                return onChangeItem3Model((Item) obj, i11);
            case 3:
                return onChangeItem6Model((Item) obj, i11);
            case 4:
                return onChangeAccItem6((ItemSmartGrpGridBinding) obj, i11);
            case 5:
                return onChangeAccItem2((ItemSmartGrpGridBinding) obj, i11);
            case 6:
                return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
            case 7:
                return onChangeItem2Model((Item) obj, i11);
            case 8:
                return onChangeItem5Model((Item) obj, i11);
            case 9:
                return onChangeAccItem7((ItemSmartGrpGridBinding) obj, i11);
            case 10:
                return onChangeAccItem3((ItemSmartGrpGridBinding) obj, i11);
            case 11:
                return onChangeItem8Model((Item) obj, i11);
            case 12:
                return onChangeAccItem8((ItemSmartGrpGridBinding) obj, i11);
            case 13:
                return onChangeItem1Model((Item) obj, i11);
            case 14:
                return onChangeAccItem4((ItemSmartGrpGridBinding) obj, i11);
            case 15:
                return onChangeItem4Model((Item) obj, i11);
            case 16:
                return onChangeItem7Model((Item) obj, i11);
            default:
                return false;
        }
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setActualPos1(Integer num) {
        this.mActualPos1 = num;
        synchronized (this) {
            this.mDirtyFlags |= 1048576;
        }
        notifyPropertyChanged(BR.actualPos1);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setActualPos2(Integer num) {
        this.mActualPos2 = num;
        synchronized (this) {
            this.mDirtyFlags |= 2097152;
        }
        notifyPropertyChanged(BR.actualPos2);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setActualPos3(Integer num) {
        this.mActualPos3 = num;
        synchronized (this) {
            this.mDirtyFlags |= 33554432;
        }
        notifyPropertyChanged(BR.actualPos3);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setActualPos4(Integer num) {
        this.mActualPos4 = num;
        synchronized (this) {
            this.mDirtyFlags |= 131072;
        }
        notifyPropertyChanged(BR.actualPos4);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setActualPos5(Integer num) {
        this.mActualPos5 = num;
        synchronized (this) {
            this.mDirtyFlags |= 524288;
        }
        notifyPropertyChanged(BR.actualPos5);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setActualPos6(Integer num) {
        this.mActualPos6 = num;
        synchronized (this) {
            this.mDirtyFlags |= 4194304;
        }
        notifyPropertyChanged(BR.actualPos6);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setActualPos7(Integer num) {
        this.mActualPos7 = num;
        synchronized (this) {
            this.mDirtyFlags |= 67108864;
        }
        notifyPropertyChanged(BR.actualPos7);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setActualPos8(Integer num) {
        this.mActualPos8 = num;
        synchronized (this) {
            this.mDirtyFlags |= 262144;
        }
        notifyPropertyChanged(BR.actualPos8);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16777216;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 8388608;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setItem1Model(Item item) {
        updateRegistration(13, item);
        this.mItem1Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 8192;
        }
        notifyPropertyChanged(BR.item1Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setItem2Model(Item item) {
        updateRegistration(7, item);
        this.mItem2Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(BR.item2Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setItem3Model(Item item) {
        updateRegistration(2, item);
        this.mItem3Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.item3Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setItem4Model(Item item) {
        updateRegistration(15, item);
        this.mItem4Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 32768;
        }
        notifyPropertyChanged(BR.item4Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setItem5Model(Item item) {
        updateRegistration(8, item);
        this.mItem5Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.item5Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setItem6Model(Item item) {
        updateRegistration(3, item);
        this.mItem6Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.item6Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setItem7Model(Item item) {
        updateRegistration(16, item);
        this.mItem7Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 65536;
        }
        notifyPropertyChanged(BR.item7Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setItem8Model(Item item) {
        updateRegistration(11, item);
        this.mItem8Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 2048;
        }
        notifyPropertyChanged(BR.item8Model);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.accItem1.setLifecycleOwner(rkdvoZ);
        this.accItem3.setLifecycleOwner(rkdvoZ);
        this.accItem5.setLifecycleOwner(rkdvoZ);
        this.accItem7.setLifecycleOwner(rkdvoZ);
        this.accItem2.setLifecycleOwner(rkdvoZ);
        this.accItem4.setLifecycleOwner(rkdvoZ);
        this.accItem6.setLifecycleOwner(rkdvoZ);
        this.accItem8.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item3Model == i10) {
            setItem3Model((Item) obj);
            return true;
        }
        if (BR.actualPos4 == i10) {
            setActualPos4((Integer) obj);
            return true;
        }
        if (BR.actualPos8 == i10) {
            setActualPos8((Integer) obj);
            return true;
        }
        if (BR.item6Model == i10) {
            setItem6Model((Item) obj);
            return true;
        }
        if (BR.actualPos5 == i10) {
            setActualPos5((Integer) obj);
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
        if (BR.actualPos1 == i10) {
            setActualPos1((Integer) obj);
            return true;
        }
        if (BR.item5Model == i10) {
            setItem5Model((Item) obj);
            return true;
        }
        if (BR.actualPos2 == i10) {
            setActualPos2((Integer) obj);
            return true;
        }
        if (BR.item8Model == i10) {
            setItem8Model((Item) obj);
            return true;
        }
        if (BR.actualPos6 == i10) {
            setActualPos6((Integer) obj);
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
        if (BR.actualPos7 == i10) {
            setActualPos7((Integer) obj);
            return true;
        }
        if (BR.item7Model != i10) {
            return false;
        }
        setItem7Model((Item) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.LytScroll4xnV2ItemBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        this.mView = view;
    }

    private LytScroll4xnV2ItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 17, (LinearLayout) objArr[0], (ItemSmartGrpGridBinding) objArr[3], (ItemSmartGrpGridBinding) objArr[7], (ItemSmartGrpGridBinding) objArr[4], (ItemSmartGrpGridBinding) objArr[8], (ItemSmartGrpGridBinding) objArr[5], (ItemSmartGrpGridBinding) objArr[9], (ItemSmartGrpGridBinding) objArr[6], (ItemSmartGrpGridBinding) objArr[10], (LinearLayout) objArr[2], (LinearLayout) objArr[1]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        setContainedBinding(this.accItem1);
        setContainedBinding(this.accItem2);
        setContainedBinding(this.accItem3);
        setContainedBinding(this.accItem4);
        setContainedBinding(this.accItem5);
        setContainedBinding(this.accItem6);
        setContainedBinding(this.accItem7);
        setContainedBinding(this.accItem8);
        this.llBottom.setTag(null);
        this.llTop.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
