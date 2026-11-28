package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.component.apprating.ui.AppRatingStarsV2View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytAppRatingStarV2BindingImpl extends LytAppRatingStarV2Binding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.rating_star_content, 1);
        sparseIntArray.put(R.id.drag_handle, 2);
        sparseIntArray.put(R.id.img_cross, 3);
        sparseIntArray.put(R.id.txv_sub_header, 4);
        sparseIntArray.put(R.id.img_star, 5);
        sparseIntArray.put(R.id.txv_title, 6);
        sparseIntArray.put(R.id.txv_subtitle, 7);
        sparseIntArray.put(R.id.app_rating_bar, 8);
        sparseIntArray.put(R.id.et_feedback, 9);
        sparseIntArray.put(R.id.btn_submit, 10);
    }

    public LytAppRatingStarV2BindingImpl(XbU7b xbU7b, View view) {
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

    private LytAppRatingStarV2BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (AppRatingStarsV2View) objArr[8], (AppCompatTextView) objArr[10], (View) objArr[2], (AppCompatEditText) objArr[9], (SFBaseImageView) objArr[3], (SFBaseImageView) objArr[5], (ConstraintLayout) objArr[1], (NestedScrollView) objArr[0], (AppCompatTextView) objArr[4], (AppCompatTextView) objArr[7], (AppCompatTextView) objArr[6]);
        this.mDirtyFlags = -1L;
        this.ratingStarScroll.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
