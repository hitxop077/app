package net.one97.paytm.moneytransfer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.RkdvoZ;
import net.one97.paytm.upi.common.util.UpiCommentsEditText;
import net.one97.paytm.upi.transaction.common.CustomAmountTextInputEditText;
import net.one97.paytm.upi.transaction.common.SmoothTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PaymentAmountLayoutV2BindingImpl extends PaymentAmountLayoutV2Binding implements p655vf.MY3jR.InterfaceC2296MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback10;
    private final View.OnClickListener mCallback9;
    private long mDirtyFlags;

    static {
        androidx.databinding.VI3TfJlk.HicDZW hicDZW = new androidx.databinding.VI3TfJlk.HicDZW(27);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"layout_currency_conversion"}, new int[]{4}, new int[]{net.one97.paytm.moneytransfer.AXWzg4r.layout_currency_conversion});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.expire_container, 5);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_expire, 6);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.empty_view, 7);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.empty_view_international, 8);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.amount_et_hitbox, 9);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.rupee_prefix_tv, 10);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.amount_et, 11);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.amount_error_tv, 12);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.message_payee_title, 13);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.message_edittext, 14);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.messageBottomSpace, 15);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.group_national_et, 16);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.group_international_et, 17);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.international_currency_tv, 18);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.international_amount_et_hitbox, 19);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.international_amount_et, 20);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.international_to_inr_tv, 21);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.barrier_error_tv, 22);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.international_conversion_tv, 23);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.security_info_msg, 24);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.security_view, 25);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.security_block_request, 26);
    }

    public PaymentAmountLayoutV2BindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 27, sIncludes, sViewsWithIds));
    }

    private boolean onChangeConversionDetails(LayoutCurrencyConversionBinding layoutCurrencyConversionBinding, int i10) {
        if (i10 != net.one97.paytm.moneytransfer.MY3jR.aXYSYCVY) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // p655vf.MY3jR.InterfaceC2296MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS;
        if (i10 != 1) {
            if (i10 == 2 && (bv3FS = this.mListener) != null) {
                bv3FS.gSaZIdj();
                return;
            }
            return;
        }
        net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS2 = this.mListener;
        if (bv3FS2 != null) {
            bv3FS2.mtvoSHYx();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        if ((j10 & 4) != 0) {
            this.icSecurityArrow.setOnClickListener(this.mCallback10);
            this.securityInfoHeader.setOnClickListener(this.mCallback9);
        }
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.conversionDetails);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.conversionDetails.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4L;
        }
        this.conversionDetails.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeConversionDetails((LayoutCurrencyConversionBinding) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.conversionDetails.setLifecycleOwner(rkdvoZ);
    }

    @Override // net.one97.paytm.moneytransfer.databinding.PaymentAmountLayoutV2Binding
    public void setListener(net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS) {
        this.mListener = bv3FS;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.moneytransfer.MY3jR.ivfTYNl);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.moneytransfer.MY3jR.ivfTYNl != i10) {
            return false;
        }
        setListener((net.one97.paytm.moneytransfer.eas.helper.Bv3FS) obj);
        return true;
    }

    private PaymentAmountLayoutV2BindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[1], (TextView) objArr[12], (CustomAmountTextInputEditText) objArr[11], (View) objArr[9], (NestedScrollView) objArr[0], (Barrier) objArr[22], (LayoutCurrencyConversionBinding) objArr[4], (View) objArr[7], (View) objArr[8], (FrameLayout) objArr[5], (Group) objArr[17], (Group) objArr[16], (ImageView) objArr[3], (CustomAmountTextInputEditText) objArr[20], (View) objArr[19], (TextView) objArr[23], (TextView) objArr[18], (TextView) objArr[21], (View) objArr[15], (UpiCommentsEditText) objArr[14], (SmoothTextView) objArr[13], (TextView) objArr[10], (TextView) objArr[26], (TextView) objArr[2], (TextView) objArr[24], (View) objArr[25], (TextView) objArr[6]);
        this.mDirtyFlags = -1L;
        this.amountContainer.setTag(null);
        this.amountScrollview.setTag(null);
        setContainedBinding(this.conversionDetails);
        this.icSecurityArrow.setTag(null);
        this.securityInfoHeader.setTag(null);
        setRootTag(view);
        this.mCallback10 = new p655vf.MY3jR(this, 2);
        this.mCallback9 = new p655vf.MY3jR(this, 1);
        invalidateAll();
    }
}
