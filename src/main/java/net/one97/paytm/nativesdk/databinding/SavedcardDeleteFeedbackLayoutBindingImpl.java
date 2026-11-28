package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SavedcardDeleteFeedbackLayoutBindingImpl extends SavedcardDeleteFeedbackLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.layout_reason_delete_card, 1);
        sparseIntArray.put(R.id.tv_reason_for_delete, 2);
        sparseIntArray.put(R.id.iv_delete_card_cross_button, 3);
        sparseIntArray.put(R.id.rv_saved_card_delete, 4);
        sparseIntArray.put(R.id.tv_tell_us_reason, 5);
        sparseIntArray.put(R.id.bt_submit_feedback, 6);
        sparseIntArray.put(R.id.bt_skip_feedback, 7);
    }

    public SavedcardDeleteFeedbackLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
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

    private SavedcardDeleteFeedbackLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Button) objArr[7], (Button) objArr[6], (NestedScrollView) objArr[0], (ImageView) objArr[3], (ConstraintLayout) objArr[1], (RecyclerView) objArr[4], (TextView) objArr[2], (EditText) objArr[5]);
        this.mDirtyFlags = -1L;
        this.deleteSavedCardFeedback.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
