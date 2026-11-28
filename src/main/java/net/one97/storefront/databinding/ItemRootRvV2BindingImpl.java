package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.viewholder.SFItemVHWithRV;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemRootRvV2BindingImpl extends ItemRootRvV2Binding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(3);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"widget_header_layout"}, new int[]{1}, new int[]{R.layout.widget_header_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.acc_rvThinBanner, 2);
    }

    public ItemRootRvV2BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 3, sIncludes, sViewsWithIds));
    }

    private boolean onChangeHeaderLayout(WidgetHeaderLayoutBinding widgetHeaderLayoutBinding, int i10) {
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

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SFItemVHWithRV sFItemVHWithRV = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        CustomAction customAction = this.mCustomAction;
        long j11 = 132 & j10;
        long j12 = 130 & j10;
        long j13 = j10 & 192;
        if (j11 != 0) {
            this.headerLayout.setHandler(sFItemVHWithRV);
        }
        if (j12 != 0) {
            this.headerLayout.setView(view);
        }
        if (j13 != 0) {
            this.headerLayout.setCustomAction(customAction);
        }
        VI3TfJlk.executeBindingsOn(this.headerLayout);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.headerLayout.hasPendingBindings();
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
        this.headerLayout.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeHeaderLayout((WidgetHeaderLayoutBinding) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemRootRvV2Binding
    public void setAdapter(SFItemRVAdapter sFItemRVAdapter) {
        this.mAdapter = sFItemRVAdapter;
    }

    @Override // net.one97.storefront.databinding.ItemRootRvV2Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRootRvV2Binding
    public void setHandler(SFItemVHWithRV sFItemVHWithRV) {
        this.mHandler = sFItemVHWithRV;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRootRvV2Binding
    public void setLayoutManager(RecyclerView.VI3TfJlk vI3TfJlk) {
        this.mLayoutManager = vI3TfJlk;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.headerLayout.setLifecycleOwner(rkdvoZ);
    }

    @Override // net.one97.storefront.databinding.ItemRootRvV2Binding
    public void setTitle(Boolean bool) {
        this.mTitle = bool;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((SFItemVHWithRV) obj);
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
        if (BR.layoutManager == i10) {
            setLayoutManager((RecyclerView.VI3TfJlk) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemRootRvV2Binding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemRootRvV2BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (ConstraintLayout) objArr[0], (RecyclerView) objArr[2], (WidgetHeaderLayoutBinding) objArr[1]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        setContainedBinding(this.headerLayout);
        setRootTag(view);
        invalidateAll();
    }
}
