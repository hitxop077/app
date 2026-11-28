package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.component.tooltip.CustomTooltipRecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class TooltipPopupWindowBindingImpl extends TooltipPopupWindowBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.top_arrow, 1);
        sparseIntArray.put(R.id.content, 2);
        sparseIntArray.put(R.id.tooltip_rv, 3);
        sparseIntArray.put(R.id.walkthrough_count, 4);
        sparseIntArray.put(R.id.cta_tv, 5);
        sparseIntArray.put(R.id.skip, 6);
        sparseIntArray.put(R.id.next, 7);
        sparseIntArray.put(R.id.prev_arrow, 8);
        sparseIntArray.put(R.id.next_arrow, 9);
        sparseIntArray.put(R.id.bottom_arrow, 10);
    }

    public TooltipPopupWindowBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 11, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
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
            this.mDirtyFlags = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private TooltipPopupWindowBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (SFBaseImageView) objArr[10], (ConstraintLayout) objArr[2], (TextView) objArr[5], (TextView) objArr[7], (SFBaseImageView) objArr[9], (FrameLayout) objArr[0], (SFBaseImageView) objArr[8], (TextView) objArr[6], (CustomTooltipRecyclerView) objArr[3], (SFBaseImageView) objArr[1], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.parent.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
