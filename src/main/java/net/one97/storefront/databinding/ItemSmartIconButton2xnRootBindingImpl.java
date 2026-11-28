package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.SFItemVHWithRV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemSmartIconButton2xnRootBindingImpl extends ItemSmartIconButton2xnRootBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback15;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.acc_rvThinBanner, 3);
    }

    public ItemSmartIconButton2xnRootBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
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
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 2;
            }
            return true;
        }
        if (i10 != BR.title) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SFItemVHWithRV sFItemVHWithRV = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (sFItemVHWithRV != null) {
            sFItemVHWithRV.handleViewAllClick(view2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002f A[PHI: r2
  0x002f: PHI (r2v1 long) = (r2v0 long), (r2v8 long) binds: [B:7:0x0019, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        String viewAllLabel;
        String str;
        boolean zCheckViewAllVisibility;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SFItemVHWithRV sFItemVHWithRV = this.mHandler;
        Boolean bool = this.mTitle;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j11 = j10 & 136;
        int i11 = 0;
        if (j11 != 0) {
            boolean zSafeUnbox = VI3TfJlk.safeUnbox(bool);
            if (j11 != 0) {
                j10 |= zSafeUnbox ? 512L : 256L;
            }
            if (zSafeUnbox) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 0;
        }
        String title = null;
        if ((198 & j10) != 0) {
            long j12 = j10 & 134;
            if (j12 != 0) {
                if (sFItemVHWithRV != null) {
                    zCheckViewAllVisibility = sFItemVHWithRV.checkViewAllVisibility(view);
                    viewAllLabel = sFItemVHWithRV.getViewAllLabel(view);
                } else {
                    zCheckViewAllVisibility = false;
                    viewAllLabel = null;
                }
                if (j12 != 0) {
                    j10 |= zCheckViewAllVisibility ? 2048L : 1024L;
                }
                i11 = zCheckViewAllVisibility ? 0 : 8;
            } else {
                viewAllLabel = null;
            }
            if ((j10 & 194) != 0 && view != null) {
                title = view.getTitle();
            }
            str = title;
        } else {
            viewAllLabel = null;
            str = null;
        }
        if ((j10 & 128) != 0) {
            this.viewAll.setOnClickListener(this.mCallback15);
        }
        if ((j10 & 134) != r4) {
            cozkde5.XbU7b.osx7Pl0E(this.viewAll, viewAllLabel);
            this.viewAll.setVisibility(i11);
        }
        if ((j10 & 194) != r4) {
            cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
        }
        if ((j10 & 136) != r4) {
            this.viewName.setVisibility(i10);
        }
        if ((j10 & 130) != 0) {
            RecoWidgetViewBindings.setTitleSize(this.viewName, view);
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
            this.mDirtyFlags = 128L;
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

    @Override // net.one97.storefront.databinding.ItemSmartIconButton2xnRootBinding
    public void setAdapter(SFItemRVAdapter sFItemRVAdapter) {
        this.mAdapter = sFItemRVAdapter;
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconButton2xnRootBinding
    public void setHandler(SFItemVHWithRV sFItemVHWithRV) {
        this.mHandler = sFItemVHWithRV;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconButton2xnRootBinding
    public void setItem(Item item) {
        this.mItem = item;
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconButton2xnRootBinding
    public void setLayoutManager(RecyclerView.VI3TfJlk vI3TfJlk) {
        this.mLayoutManager = vI3TfJlk;
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconButton2xnRootBinding
    public void setTitle(Boolean bool) {
        this.mTitle = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.title);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((SFItemVHWithRV) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.title == i10) {
            setTitle((Boolean) obj);
            return true;
        }
        if (BR.adapter == i10) {
            setAdapter((SFItemRVAdapter) obj);
            return true;
        }
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.layoutManager != i10) {
            return false;
        }
        setLayoutManager((RecyclerView.VI3TfJlk) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconButton2xnRootBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemSmartIconButton2xnRootBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (ConstraintLayout) objArr[0], (RecyclerView) objArr[3], (SFRobotoTextView) objArr[2], (SFRobotoTextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.viewAll.setTag(null);
        this.viewName.setTag(null);
        setRootTag(view);
        this.mCallback15 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
