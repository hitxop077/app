package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.grid.CJRFilterValue;
import net.one97.storefront.view.adapter.FilterValuesAdapter;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemFilterLinearRectBindingImpl extends ItemFilterLinearRectBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback39;
    private final View.OnClickListener mCallback40;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    public ItemFilterLinearRectBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            FilterValuesAdapter.FilterValuesItemHolder filterValuesItemHolder = this.mHandler;
            CJRFilterValue cJRFilterValue = this.mItem;
            Integer num = this.mPosition;
            if (filterValuesItemHolder != null) {
                filterValuesItemHolder.onFilterSelected(num.intValue(), cJRFilterValue);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        FilterValuesAdapter.FilterValuesItemHolder filterValuesItemHolder2 = this.mHandler;
        CJRFilterValue cJRFilterValue2 = this.mItem;
        Integer num2 = this.mPosition;
        if (filterValuesItemHolder2 != null) {
            filterValuesItemHolder2.onFilterSelected(num2.intValue(), cJRFilterValue2);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CJRFilterValue cJRFilterValue = this.mItem;
        CustomAction customAction = this.mCustomAction;
        long j11 = 36 & j10;
        String name = (j11 == 0 || cJRFilterValue == null) ? null : cJRFilterValue.getName();
        long j12 = 48 & j10;
        if ((j10 & 32) != 0) {
            this.colorImageView.setOnClickListener(this.mCallback40);
            this.mboundView0.setOnClickListener(this.mCallback39);
        }
        if (j12 != 0) {
            CommonColorBindings.tabbed1FilterValueDivider(this.divider, customAction);
            CommonTextBindings.tabbed1FilterValueText(this.filterName, customAction);
        }
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.filterName, name);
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
        return false;
    }

    @Override // net.one97.storefront.databinding.ItemFilterLinearRectBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemFilterLinearRectBinding
    public void setHandler(FilterValuesAdapter.FilterValuesItemHolder filterValuesItemHolder) {
        this.mHandler = filterValuesItemHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemFilterLinearRectBinding
    public void setIsApplied(Boolean bool) {
        this.mIsApplied = bool;
    }

    @Override // net.one97.storefront.databinding.ItemFilterLinearRectBinding
    public void setItem(CJRFilterValue cJRFilterValue) {
        this.mItem = cJRFilterValue;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemFilterLinearRectBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.isApplied == i10) {
            setIsApplied((Boolean) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((FilterValuesAdapter.FilterValuesItemHolder) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((CJRFilterValue) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private ItemFilterLinearRectBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (CheckBox) objArr[1], (View) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.colorImageView.setTag(null);
        this.divider.setTag(null);
        this.filterName.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.mCallback39 = new OnClickListener(this, 1);
        this.mCallback40 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
