package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class FragmentTransactionErrorBindingImpl extends FragmentTransactionErrorBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ivErrorIcon, 1);
        sparseIntArray.put(R.id.tvErrorTitle, 2);
        sparseIntArray.put(R.id.tvErrorMsg, 3);
        sparseIntArray.put(R.id.ivClose, 4);
        sparseIntArray.put(R.id.llRetryOptions, 5);
        sparseIntArray.put(R.id.rlAnotherOffer, 6);
        sparseIntArray.put(R.id.tvApplyOtherOffer, 7);
        sparseIntArray.put(R.id.ltv_loading_another_offer, 8);
        sparseIntArray.put(R.id.rlRetryPayment, 9);
        sparseIntArray.put(R.id.paysecurely, 10);
        sparseIntArray.put(R.id.ltv_loading, 11);
        sparseIntArray.put(R.id.tvPromoError, 12);
        sparseIntArray.put(R.id.separator, 13);
        sparseIntArray.put(R.id.otherPayModes, 14);
        sparseIntArray.put(R.id.tvPayOtherModeText, 15);
        sparseIntArray.put(R.id.tvPayOtherModeSubText, 16);
        sparseIntArray.put(R.id.ivRightArrow, 17);
        sparseIntArray.put(R.id.ltv_loading1, 18);
        sparseIntArray.put(R.id.disableClickView, 19);
    }

    public FragmentTransactionErrorBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 20, sIncludes, sViewsWithIds));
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

    private FragmentTransactionErrorBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (FrameLayout) objArr[19], (ImageView) objArr[4], (ImageView) objArr[1], (ImageView) objArr[17], (LinearLayout) objArr[5], (LottieAnimationView) objArr[11], (LottieAnimationView) objArr[18], (LottieAnimationView) objArr[8], (ConstraintLayout) objArr[14], (TextView) objArr[10], (RelativeLayout) objArr[6], (RelativeLayout) objArr[9], (View) objArr[13], (TextView) objArr[7], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[16], (TextView) objArr[15], (TextView) objArr[12]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
