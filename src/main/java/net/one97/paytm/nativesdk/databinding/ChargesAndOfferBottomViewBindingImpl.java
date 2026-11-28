package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.BreakLineTextView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ChargesAndOfferBottomViewBindingImpl extends ChargesAndOfferBottomViewBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.llLoader, 1);
        sparseIntArray.put(R.id.tvLoader, 2);
        sparseIntArray.put(R.id.lavLoaderFees, 3);
        sparseIntArray.put(R.id.guideline1, 4);
        sparseIntArray.put(R.id.tvPlatformFeeText, 5);
        sparseIntArray.put(R.id.ivPlatformFeeInfo, 6);
        sparseIntArray.put(R.id.tvPlatformFee, 7);
        sparseIntArray.put(R.id.tvConvenienceFeeText, 8);
        sparseIntArray.put(R.id.ivConvenienceFeeInfo, 9);
        sparseIntArray.put(R.id.tvConvenienceFee, 10);
        sparseIntArray.put(R.id.tvFeeMightAppliedText, 11);
        sparseIntArray.put(R.id.ivFeeMightAppliedInfo, 12);
        sparseIntArray.put(R.id.tvDiscountText, 13);
        sparseIntArray.put(R.id.tvDiscount, 14);
    }

    public ChargesAndOfferBottomViewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 15, sIncludes, sViewsWithIds));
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

    private ChargesAndOfferBottomViewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[0], (Guideline) objArr[4], (AppCompatImageView) objArr[9], (AppCompatImageView) objArr[12], (AppCompatImageView) objArr[6], (LottieAnimationView) objArr[3], (LinearLayout) objArr[1], (RoboTextView) objArr[10], (BreakLineTextView) objArr[8], (RoboTextView) objArr[14], (BreakLineTextView) objArr[13], (BreakLineTextView) objArr[11], (TextView) objArr[2], (RoboTextView) objArr[7], (BreakLineTextView) objArr[5]);
        this.mDirtyFlags = -1L;
        this.cfAndDiscountRootView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
