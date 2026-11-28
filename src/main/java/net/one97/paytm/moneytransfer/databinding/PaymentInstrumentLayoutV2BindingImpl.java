package net.one97.paytm.moneytransfer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.AfGFIA;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PaymentInstrumentLayoutV2BindingImpl extends PaymentInstrumentLayoutV2Binding implements p655vf.MY3jR.InterfaceC2296MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private androidx.databinding.GU39Hcg cbDebConsentandroidCheckedAttrChanged;
    private final View.OnClickListener mCallback4;
    private final View.OnClickListener mCallback5;
    private final View.OnClickListener mCallback6;
    private final View.OnClickListener mCallback7;
    private final View.OnClickListener mCallback8;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.databinding.GU39Hcg {
        public MY3jR() {
        }

        @Override // androidx.databinding.GU39Hcg
        public void onChange() {
            AfGFIA afGFIAQg4zObi;
            boolean zIsChecked = PaymentInstrumentLayoutV2BindingImpl.this.cbDebConsent.isChecked();
            net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS = PaymentInstrumentLayoutV2BindingImpl.this.mListener;
            if (bv3FS == null || (afGFIAQg4zObi = bv3FS.qg4zObi()) == null) {
                return;
            }
            afGFIAQg4zObi.setValue(Boolean.valueOf(zIsChecked));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.offer_layout, 7);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.offer_tv, 8);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.clickable_group, 9);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.pay_from, 10);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.sender_bank_logo, 11);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.sender_bank_name, 12);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.padded_view, 13);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.subheader_check_balance_container, 14);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.sub_heading_tv, 15);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.check_balance_container, 16);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.check_balance_loader, 17);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.cb_international_consent, 18);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_international_tnc, 19);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.barrier_tnc, 20);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.upiLiteAnimation, 21);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.pay, 22);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.progress, 23);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.group_add_new_bank, 24);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.group_from_instrument, 25);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_add_bank_title, 26);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_add_bank_message, 27);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_offer, 28);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.iv_add_bank, 29);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.add_bank_bottom_empty_space, 30);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.barrier_pay_button_top, 31);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.barrier_arrow_top, 32);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.barrier_arrow_bottom, 33);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.clickWall, 34);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.proceed_button_container, 35);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.proceed, 36);
    }

    public PaymentInstrumentLayoutV2BindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 37, sIncludes, sViewsWithIds));
    }

    private boolean onChangeListenerConsentCBLiveData(AfGFIA afGFIA, int i10) {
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
        if (i10 == 1) {
            net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS2 = this.mListener;
            if (bv3FS2 != null) {
                bv3FS2.dPwO8aR();
                return;
            }
            return;
        }
        if (i10 == 2) {
            net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS3 = this.mListener;
            if (bv3FS3 != null) {
                bv3FS3.dPwO8aR();
                return;
            }
            return;
        }
        if (i10 == 3) {
            net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS4 = this.mListener;
            if (bv3FS4 != null) {
                bv3FS4.xtQACAHT();
                return;
            }
            return;
        }
        if (i10 != 4) {
            if (i10 == 5 && (bv3FS = this.mListener) != null) {
                bv3FS.iqeJCB();
                return;
            }
            return;
        }
        net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS5 = this.mListener;
        if (bv3FS5 != null) {
            bv3FS5.jLPNJQ();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS = this.mListener;
        long j11 = 7 & j10;
        boolean zSafeUnbox = false;
        if (j11 != 0) {
            AfGFIA afGFIAQg4zObi = bv3FS != null ? bv3FS.qg4zObi() : null;
            updateLiveDataRegistration(0, afGFIAQg4zObi);
            zSafeUnbox = androidx.databinding.VI3TfJlk.safeUnbox(afGFIAQg4zObi != null ? (Boolean) afGFIAQg4zObi.getValue() : null);
        }
        if ((j10 & 4) != 0) {
            this.arrowIv.setOnClickListener(this.mCallback5);
            cozkde5.MY3jR.aXYSYCVY(this.cbDebConsent, null, this.cbDebConsentandroidCheckedAttrChanged);
            this.checkBalanceTv.setOnClickListener(this.mCallback6);
            this.payButtonContainer.setOnClickListener(this.mCallback7);
            this.paymentInstrument.setOnClickListener(this.mCallback4);
            this.proceedButtonFrame.setOnClickListener(this.mCallback8);
        }
        if (j11 != 0) {
            cozkde5.MY3jR.eszJ2B0a(this.cbDebConsent, zSafeUnbox);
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
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeListenerConsentCBLiveData((AfGFIA) obj, i11);
    }

    @Override // net.one97.paytm.moneytransfer.databinding.PaymentInstrumentLayoutV2Binding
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

    private PaymentInstrumentLayoutV2BindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (View) objArr[30], (ImageView) objArr[3], (Barrier) objArr[33], (Barrier) objArr[32], (Barrier) objArr[31], (Barrier) objArr[20], (CheckBox) objArr[1], (CheckBox) objArr[18], (FrameLayout) objArr[16], (LottieAnimationView) objArr[17], (TextView) objArr[4], (View) objArr[34], (Group) objArr[9], (Group) objArr[24], (Group) objArr[25], (ImageView) objArr[29], (ConstraintLayout) objArr[7], (TextView) objArr[8], (View) objArr[13], (TextView) objArr[22], (FrameLayout) objArr[5], (TextView) objArr[10], (ConstraintLayout) objArr[2], (TextView) objArr[36], (ConstraintLayout) objArr[35], (FrameLayout) objArr[6], (LottieAnimationView) objArr[23], (ImageView) objArr[11], (TextView) objArr[12], (TextView) objArr[15], (RelativeLayout) objArr[14], (TextView) objArr[27], (TextView) objArr[26], (TextView) objArr[19], (TextView) objArr[28], (LottieAnimationView) objArr[21]);
        this.cbDebConsentandroidCheckedAttrChanged = new MY3jR();
        this.mDirtyFlags = -1L;
        this.arrowIv.setTag(null);
        this.cbDebConsent.setTag(null);
        this.checkBalanceTv.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.payButtonContainer.setTag(null);
        this.paymentInstrument.setTag(null);
        this.proceedButtonFrame.setTag(null);
        setRootTag(view);
        this.mCallback6 = new p655vf.MY3jR(this, 3);
        this.mCallback5 = new p655vf.MY3jR(this, 2);
        this.mCallback8 = new p655vf.MY3jR(this, 5);
        this.mCallback4 = new p655vf.MY3jR(this, 1);
        this.mCallback7 = new p655vf.MY3jR(this, 4);
        invalidateAll();
    }
}
