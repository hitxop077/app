package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CvvLessPaymentInfoLayoutBindingImpl extends CvvLessPaymentInfoLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final NestedScrollView mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iv_cvv_less_lady_icon, 1);
        sparseIntArray.put(R.id.iv_cvv_less_cross, 2);
        sparseIntArray.put(R.id.tv_cvv_less_payment, 3);
        sparseIntArray.put(R.id.iv_cvv_faster_checkout_icon, 4);
        sparseIntArray.put(R.id.tv_complaint_text, 5);
        sparseIntArray.put(R.id.tv_cvv_not_required_text, 6);
        sparseIntArray.put(R.id.iv_cvv_less_thumbs_up_icon, 7);
        sparseIntArray.put(R.id.tv_always_secure, 8);
        sparseIntArray.put(R.id.tv_cvv_is_not_stored, 9);
        sparseIntArray.put(R.id.iv_cvv_less_thumbs_up_icon2, 10);
        sparseIntArray.put(R.id.tv_pay_faster, 11);
        sparseIntArray.put(R.id.tv_complete_payment_with_otp, 12);
    }

    public CvvLessPaymentInfoLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 13, sIncludes, sViewsWithIds));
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

    private CvvLessPaymentInfoLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[4], (ImageView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[7], (ImageView) objArr[10], (TextView) objArr[8], (TextView) objArr[5], (TextView) objArr[12], (TextView) objArr[9], (TextView) objArr[3], (TextView) objArr[6], (TextView) objArr[11]);
        this.mDirtyFlags = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.mboundView0 = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
