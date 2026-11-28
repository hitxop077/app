package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.view.adapter.SFTabbed1FilterRecyclerViewAdapter;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Tabbed1ItemFilterListBindingImpl extends Tabbed1ItemFilterListBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final View mboundView3;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.linearRectItem, 4);
    }

    public Tabbed1ItemFilterListBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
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
        long j11 = 18 & j10;
        String title = (j11 == 0 || cJRFilterItem == null) ? null : cJRFilterItem.getTitle();
        long j12 = j10 & 24;
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.filterTextView, title);
        }
        if (j12 != 0) {
            CommonColorBindings.tabbed1FilterRailDivider(this.mboundView3, customAction);
            CommonColorBindings.filterSelectionBarColor(this.selectedView, customAction);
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

    @Override // net.one97.storefront.databinding.Tabbed1ItemFilterListBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1ItemFilterListBinding
    public void setHandler(SFTabbed1FilterRecyclerViewAdapter.FilterListViewHolder filterListViewHolder) {
        this.mHandler = filterListViewHolder;
    }

    @Override // net.one97.storefront.databinding.Tabbed1ItemFilterListBinding
    public void setItem(CJRFilterItem cJRFilterItem) {
        this.mItem = cJRFilterItem;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1ItemFilterListBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((SFTabbed1FilterRecyclerViewAdapter.FilterListViewHolder) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((CJRFilterItem) obj);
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

    private Tabbed1ItemFilterListBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (SFRobotoTextView) objArr[2], (LinearLayout) objArr[4], (LinearLayout) objArr[0], (View) objArr[1]);
        this.mDirtyFlags = -1L;
        this.filterTextView.setTag(null);
        this.llItemBg.setTag(null);
        View view2 = (View) objArr[3];
        this.mboundView3 = view2;
        view2.setTag(null);
        this.selectedView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
