package net.one97.paytm.upi.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class FragmentUpiMandateMoneyRequestDialogBindingImpl extends FragmentUpiMandateMoneyRequestDialogBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.parent_const, 1);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.upi_payment_request, 2);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.upi_bank_name, 3);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.upi_bank_upiid, 4);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.constraint_note, 5);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tv_order_details, 6);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.upi_pay, 7);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.upi_decline, 8);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.upi_progressBar, 9);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.imageView12, 10);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvMandateRule, 11);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tv_upi_amount, 12);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.upi_mark_spam, 13);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.guideline6, 14);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.receiverIv, 15);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.initialsTv, 16);
    }

    public FragmentUpiMandateMoneyRequestDialogBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 17, sIncludes, sViewsWithIds));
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

    private FragmentUpiMandateMoneyRequestDialogBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[5], (Guideline) objArr[14], (ImageView) objArr[10], (TextView) objArr[16], (ConstraintLayout) objArr[1], (UpiCircularImageView) objArr[15], (ConstraintLayout) objArr[0], (TextView) objArr[11], (TextView) objArr[6], (TextView) objArr[12], (TextView) objArr[3], (TextView) objArr[4], (PaytmButton) objArr[8], (TextView) objArr[13], (PaytmButton) objArr[7], (TextView) objArr[2], (LottieAnimationView) objArr[9]);
        this.mDirtyFlags = -1L;
        this.relativeLayout4.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
