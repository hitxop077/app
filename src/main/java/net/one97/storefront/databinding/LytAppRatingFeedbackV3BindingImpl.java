package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytAppRatingFeedbackV3BindingImpl extends LytAppRatingFeedbackV3Binding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.feedback_content, 1);
        sparseIntArray.put(R.id.drag_handle, 2);
        sparseIntArray.put(R.id.img_cross, 3);
        sparseIntArray.put(R.id.img_hero, 4);
        sparseIntArray.put(R.id.txv_title, 5);
        sparseIntArray.put(R.id.txv_subtitle, 6);
        sparseIntArray.put(R.id.et_feedback, 7);
        sparseIntArray.put(R.id.feedback_error_row, 8);
        sparseIntArray.put(R.id.img_feedback_error, 9);
        sparseIntArray.put(R.id.txv_feedback_error, 10);
        sparseIntArray.put(R.id.btn_submit, 11);
    }

    public LytAppRatingFeedbackV3BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 12, sIncludes, sViewsWithIds));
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

    private LytAppRatingFeedbackV3BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (AppCompatTextView) objArr[11], (View) objArr[2], (AppCompatEditText) objArr[7], (ConstraintLayout) objArr[1], (LinearLayout) objArr[8], (NestedScrollView) objArr[0], (SFBaseImageView) objArr[3], (AppCompatImageView) objArr[9], (SFBaseImageView) objArr[4], (AppCompatTextView) objArr[10], (AppCompatTextView) objArr[6], (AppCompatTextView) objArr[5]);
        this.mDirtyFlags = -1L;
        this.feedbackScroll.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
