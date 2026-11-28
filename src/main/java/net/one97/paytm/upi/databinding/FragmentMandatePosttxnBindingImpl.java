package net.one97.paytm.upi.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class FragmentMandatePosttxnBindingImpl extends FragmentMandatePosttxnBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.motif_iv, 1);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.imageView3, 2);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvScheduleStatusTitle, 3);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.flProgress, 4);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.pbProgress, 5);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ivStatusIcon, 6);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.uptoPlaceHolder, 7);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvAmount, 8);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.amountInWords, 9);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.upiPinIncorrectHeading, 10);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.reEnterUpiPin, 11);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.setMpin, 12);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvPayeeName, 13);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.wrongMpinGroup, 14);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvPayeeVpa, 15);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvNote, 16);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvRRN, 17);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvRRNCopy, 18);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvUMN, 19);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvUMNCopy, 20);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ivMerchantLogo, 21);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.viewDetailsTextView, 22);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.viewDetailsGroup, 23);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.viewDetailsImage, 24);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvImportantLabel, 25);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvStatusDescription, 26);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvUPIRef, 27);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvTxnDate, 28);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.separator, 29);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvMakePayment, 30);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.imageView, 31);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ivMakePaymentArrow, 32);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.anotherPaymentGroup, 33);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.makePayment_divider, 34);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ll_view_passbook, 35);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.needhelp_divider, 36);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ll_need_help, 37);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvViewQr, 38);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.divider1, 39);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ivBackArrow, 40);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.groupRRN, 41);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.groupUMN, 42);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.bottomBarLayout, 43);
    }

    public FragmentMandatePosttxnBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 44, sIncludes, sViewsWithIds));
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

    private FragmentMandatePosttxnBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[9], (Group) objArr[33], (FrameLayout) objArr[43], (View) objArr[39], (FrameLayout) objArr[4], (Group) objArr[41], (Group) objArr[42], (ImageView) objArr[31], (ImageView) objArr[2], (ImageView) objArr[40], (ImageView) objArr[32], (ImageView) objArr[21], (ImageView) objArr[6], (LinearLayout) objArr[37], (LinearLayout) objArr[35], (View) objArr[34], (ImageView) objArr[1], (View) objArr[36], (ProgressBar) objArr[5], (TextView) objArr[11], (View) objArr[29], (TextView) objArr[12], (TextView) objArr[8], (TextView) objArr[25], (TextView) objArr[30], (TextView) objArr[16], (TextView) objArr[13], (TextView) objArr[15], (TextView) objArr[17], (TextView) objArr[18], (TextView) objArr[3], (TextView) objArr[26], (TextView) objArr[28], (TextView) objArr[19], (TextView) objArr[20], (TextView) objArr[27], (TextView) objArr[38], (TextView) objArr[10], (TextView) objArr[7], (Group) objArr[23], (ImageView) objArr[24], (TextView) objArr[22], (Group) objArr[14]);
        this.mDirtyFlags = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
