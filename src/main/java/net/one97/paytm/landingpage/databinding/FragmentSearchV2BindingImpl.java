package net.one97.paytm.landingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.searchv2.customview.HomeSearchHeaderComposeView;
import p229he.MY3jR;
import p229he.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FragmentSearchV2BindingImpl extends FragmentSearchV2Binding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.no_network_layout, 2);
        sparseIntArray.put(W7Cnq5.something_wrong_layout, 3);
        sparseIntArray.put(W7Cnq5.action_bar_transparent_overlay, 4);
        sparseIntArray.put(W7Cnq5.search_pills_rv, 5);
        sparseIntArray.put(W7Cnq5.search_rv, 6);
        sparseIntArray.put(W7Cnq5.upi_layout, 7);
    }

    public FragmentSearchV2BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        long j11 = j10 & 3;
        boolean zSafeUnbox = j11 != 0 ? VI3TfJlk.safeUnbox(this.mIsFromBottomTab) : false;
        if (j11 != 0) {
            HomeSearchHeaderComposeView.sgXstV(this.searchHeader, zSafeUnbox);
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
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.paytm.landingpage.databinding.FragmentSearchV2Binding
    public void setIsFromBottomTab(Boolean bool) {
        this.mIsFromBottomTab = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(MY3jR.oZ7qYn);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (MY3jR.oZ7qYn != i10) {
            return false;
        }
        setIsFromBottomTab((Boolean) obj);
        return true;
    }

    private FragmentSearchV2BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (View) objArr[4], (View) objArr[2], (ConstraintLayout) objArr[0], (HomeSearchHeaderComposeView) objArr[1], (RecyclerView) objArr[5], (RecyclerView) objArr[6], (View) objArr[3], (FrameLayout) objArr[7]);
        this.mDirtyFlags = -1L;
        this.rootView.setTag(null);
        this.searchHeader.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
