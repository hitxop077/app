package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.Tabbed1SortingViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Tabbed1ItemFilterBindingImpl extends Tabbed1ItemFilterBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback121;
    private long mDirtyFlags;

    public Tabbed1ItemFilterBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 3, sIncludes, sViewsWithIds));
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        Tabbed1SortingViewHolder tabbed1SortingViewHolder = this.mHandler;
        CJRFilterItem cJRFilterItem = this.mItem;
        if (tabbed1SortingViewHolder != null) {
            tabbed1SortingViewHolder.handleFilterClick(cJRFilterItem);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CJRFilterItem cJRFilterItem = this.mItem;
        CustomAction customAction = this.mCustomAction;
        Boolean bool = this.mFilterApplied;
        long j11 = 18 & j10;
        String str = null;
        if (j11 != 0) {
            str = (cJRFilterItem != null ? cJRFilterItem.getTitle() : null) + ':';
        }
        long j12 = 28 & j10;
        if ((j10 & 16) != 0) {
            this.filterTxt.setOnClickListener(this.mCallback121);
        }
        if (j12 != 0) {
            CommonColorBindings.filterItemBg(this.filterTxt, customAction, bool);
            CommonTextBindings.filterPillTitleText(this.filterTxtValue1, customAction, bool);
            CommonTextBindings.filterPillValueText(this.filterTxtValue2, customAction, bool);
        }
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.filterTxtValue1, str);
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
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.Tabbed1ItemFilterBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1ItemFilterBinding
    public void setFilterApplied(Boolean bool) {
        this.mFilterApplied = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.filterApplied);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1ItemFilterBinding
    public void setHandler(Tabbed1SortingViewHolder tabbed1SortingViewHolder) {
        this.mHandler = tabbed1SortingViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1ItemFilterBinding
    public void setItem(CJRFilterItem cJRFilterItem) {
        this.mItem = cJRFilterItem;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((Tabbed1SortingViewHolder) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((CJRFilterItem) obj);
            return true;
        }
        if (BR.customAction == i10) {
            setCustomAction((CustomAction) obj);
            return true;
        }
        if (BR.filterApplied != i10) {
            return false;
        }
        setFilterApplied((Boolean) obj);
        return true;
    }

    private Tabbed1ItemFilterBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (LinearLayout) objArr[0], (TextView) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.filterTxt.setTag(null);
        this.filterTxtValue1.setTag(null);
        this.filterTxtValue2.setTag(null);
        setRootTag(view);
        this.mCallback121 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
