package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytAppRatingEntryV3BindingImpl extends LytAppRatingEntryV3Binding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.entry_content, 1);
        sparseIntArray.put(R.id.drag_handle, 2);
        sparseIntArray.put(R.id.img_cross, 3);
        sparseIntArray.put(R.id.img_hero, 4);
        sparseIntArray.put(R.id.txv_title, 5);
        sparseIntArray.put(R.id.txv_subtitle, 6);
        sparseIntArray.put(R.id.btn_primary_cta, 7);
        sparseIntArray.put(R.id.btn_secondary_cta, 8);
    }

    public LytAppRatingEntryV3BindingImpl(XbU7b xbU7b, View view) {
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

    private LytAppRatingEntryV3BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (AppCompatTextView) objArr[7], (AppCompatTextView) objArr[8], (View) objArr[2], (ConstraintLayout) objArr[1], (NestedScrollView) objArr[0], (SFBaseImageView) objArr[3], (SFBaseImageView) objArr[4], (AppCompatTextView) objArr[6], (AppCompatTextView) objArr[5]);
        this.mDirtyFlags = -1L;
        this.entryScroll.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
