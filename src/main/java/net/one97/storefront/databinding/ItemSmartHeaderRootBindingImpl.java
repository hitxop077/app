package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemVHWithRV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemSmartHeaderRootBindingImpl extends ItemSmartHeaderRootBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guideline_begin, 2);
        sparseIntArray.put(R.id.guideline_end, 3);
        sparseIntArray.put(R.id.guide_line_top, 4);
        sparseIntArray.put(R.id.guideline_bottom, 5);
        sparseIntArray.put(R.id.acc_rvThinBanner, 6);
        sparseIntArray.put(R.id.img_bg, 7);
    }

    public ItemSmartHeaderRootBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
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
        if ((j10 & 32) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.backgroundImage, null, 12, false, false, 0, null, false, null, false);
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
        if (i10 != 0) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemSmartHeaderRootBinding
    public void setAdapter(SFItemRVAdapter sFItemRVAdapter) {
        this.mAdapter = sFItemRVAdapter;
    }

    @Override // net.one97.storefront.databinding.ItemSmartHeaderRootBinding
    public void setHandler(SFItemVHWithRV sFItemVHWithRV) {
        this.mHandler = sFItemVHWithRV;
    }

    @Override // net.one97.storefront.databinding.ItemSmartHeaderRootBinding
    public void setLayoutManager(RecyclerView.VI3TfJlk vI3TfJlk) {
        this.mLayoutManager = vI3TfJlk;
    }

    @Override // net.one97.storefront.databinding.ItemSmartHeaderRootBinding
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
        if (BR.layoutManager != i10) {
            return false;
        }
        setLayoutManager((RecyclerView.VI3TfJlk) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemSmartHeaderRootBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        this.mView = view;
    }

    private ItemSmartHeaderRootBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (RecyclerView) objArr[6], (SFBaseImageView) objArr[1], (Guideline) objArr[4], (Guideline) objArr[2], (Guideline) objArr[5], (Guideline) objArr[3], (SFBaseImageView) objArr[7]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.backgroundImage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
