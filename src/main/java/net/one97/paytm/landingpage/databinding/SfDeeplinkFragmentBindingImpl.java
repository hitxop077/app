package net.one97.paytm.landingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import p229he.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class SfDeeplinkFragmentBindingImpl extends SfDeeplinkFragmentBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.no_network_layout, 1);
        sparseIntArray.put(W7Cnq5.view_action_bar, 2);
        sparseIntArray.put(W7Cnq5.iv_back, 3);
        sparseIntArray.put(W7Cnq5.tv_title, 4);
        sparseIntArray.put(W7Cnq5.iv_title_image, 5);
        sparseIntArray.put(W7Cnq5.rv_sf_widgets, 6);
        sparseIntArray.put(W7Cnq5.pb_loading, 7);
        sparseIntArray.put(W7Cnq5.acc_floating_nav_container, 8);
    }

    public SfDeeplinkFragmentBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 9, sIncludes, sViewsWithIds));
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

    private SfDeeplinkFragmentBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (LinearLayout) objArr[8], (ConstraintLayout) objArr[0], (ImageView) objArr[3], (AppCompatImageView) objArr[5], (View) objArr[1], (ProgressBar) objArr[7], (RecyclerView) objArr[6], (TextView) objArr[4], (View) objArr[2]);
        this.mDirtyFlags = -1L;
        this.deeplinkFragmentContainer.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
