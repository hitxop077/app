package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PgProceedButtonViewBindingImpl extends PgProceedButtonViewBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.proceed_button_container, 1);
        sparseIntArray.put(R.id.ltv_bio_auth_overlay, 2);
        sparseIntArray.put(R.id.button_top_barrier, 3);
        sparseIntArray.put(R.id.paysecurely, 4);
        sparseIntArray.put(R.id.proceedText, 5);
        sparseIntArray.put(R.id.txt_secondary_info, 6);
        sparseIntArray.put(R.id.ltv_loading, 7);
        sparseIntArray.put(R.id.button_bottom_barrier, 8);
        sparseIntArray.put(R.id.tv_proceed_button_top_text, 9);
    }

    public PgProceedButtonViewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 10, sIncludes, sViewsWithIds));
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

    private PgProceedButtonViewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[0], (Space) objArr[8], (Space) objArr[3], (LottieAnimationView) objArr[2], (LottieAnimationView) objArr[7], (TextView) objArr[4], (View) objArr[1], (TextView) objArr[5], (TextView) objArr[9], (TextView) objArr[6]);
        this.mDirtyFlags = -1L;
        this.btnProceed.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
