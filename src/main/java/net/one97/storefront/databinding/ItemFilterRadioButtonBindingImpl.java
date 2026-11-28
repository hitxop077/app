package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.grid.CJRFilterValue;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.adapter.FilterValuesAdapter;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemFilterRadioButtonBindingImpl extends ItemFilterRadioButtonBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback115;
    private final View.OnClickListener mCallback116;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iv_radio_placeholder, 4);
    }

    public ItemFilterRadioButtonBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            FilterValuesAdapter.FilterValuesRadioItemHolder filterValuesRadioItemHolder = this.mHandler;
            CJRFilterValue cJRFilterValue = this.mItem;
            Integer num = this.mPosition;
            if (filterValuesRadioItemHolder != null) {
                filterValuesRadioItemHolder.onFilterSelected(num.intValue(), cJRFilterValue);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        FilterValuesAdapter.FilterValuesRadioItemHolder filterValuesRadioItemHolder2 = this.mHandler;
        CJRFilterValue cJRFilterValue2 = this.mItem;
        Integer num2 = this.mPosition;
        if (filterValuesRadioItemHolder2 != null) {
            filterValuesRadioItemHolder2.onFilterSelected(num2.intValue(), cJRFilterValue2);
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
            this.colorImageView.setOnClickListener(this.mCallback116);
            this.mboundView0.setOnClickListener(this.mCallback115);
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

    @Override // net.one97.storefront.databinding.ItemFilterRadioButtonBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemFilterRadioButtonBinding
    public void setHandler(FilterValuesAdapter.FilterValuesRadioItemHolder filterValuesRadioItemHolder) {
        this.mHandler = filterValuesRadioItemHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemFilterRadioButtonBinding
    public void setIsApplied(Boolean bool) {
        this.mIsApplied = bool;
    }

    @Override // net.one97.storefront.databinding.ItemFilterRadioButtonBinding
    public void setItem(CJRFilterValue cJRFilterValue) {
        this.mItem = cJRFilterValue;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemFilterRadioButtonBinding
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
            setHandler((FilterValuesAdapter.FilterValuesRadioItemHolder) obj);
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

    private ItemFilterRadioButtonBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (RadioButton) objArr[1], (View) objArr[3], (TextView) objArr[2], (SFBaseImageView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.colorImageView.setTag(null);
        this.divider.setTag(null);
        this.filterName.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.mCallback115 = new OnClickListener(this, 1);
        this.mCallback116 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
