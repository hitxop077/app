package net.one97.paytm.upi.databinding;

import Io.MandateItem;
import Io.MandatePayee;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.card.MaterialCardView;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItemViewIpoScheduledBindingImpl extends ItemViewIpoScheduledBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback3;
    private final View.OnClickListener mCallback4;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.initialsTv, 8);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.glHorizontal, 9);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.glvertical, 10);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.glverticalRight, 11);
    }

    public ItemViewIpoScheduledBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 12, sIncludes, sViewsWithIds));
    }

    @Override // Un.MY3jR.InterfaceC0201MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            MandateItem mandateItem = this.mUiData;
            Qo.RFQ3AA8 rfq3aa8 = this.mCallback;
            if (rfq3aa8 != null) {
                rfq3aa8.x1WJE9FH(mandateItem);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        MandateItem mandateItem2 = this.mUiData;
        Qo.RFQ3AA8 rfq3aa9 = this.mCallback;
        if (rfq3aa9 != null) {
            rfq3aa9.x1WJE9FH(mandateItem2);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        boolean z10;
        String str;
        String str2;
        String strDUI84;
        String str3;
        String stateMessage;
        String vpa;
        String state;
        String validityEndDate;
        String validityStartDate;
        MandatePayee payee;
        String transactionalAmount;
        String imageUrl;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        MandateItem mandateItem = this.mUiData;
        long j11 = 5 & j10;
        int i10 = 0;
        boolean zCheckIsIpoTxn = false;
        String userName = null;
        if (j11 != 0) {
            int i11 = net.one97.paytm.upi.HicDZW.upi_paytm_blue;
            if (mandateItem != null) {
                zCheckIsIpoTxn = mandateItem.checkIsIpoTxn();
                validityEndDate = mandateItem.getValidityEndDate();
                stateMessage = mandateItem.getStateMessage();
                validityStartDate = mandateItem.getValidityStartDate();
                payee = mandateItem.getPayee();
                transactionalAmount = mandateItem.getTransactionalAmount();
                state = mandateItem.getState();
            } else {
                validityEndDate = null;
                stateMessage = null;
                validityStartDate = null;
                payee = null;
                transactionalAmount = null;
                state = null;
            }
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            String strOFBLnx7 = upiUtilsKT.oFBLnx7(validityEndDate);
            String strOFBLnx8 = upiUtilsKT.oFBLnx7(validityStartDate);
            String strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(transactionalAmount);
            if (payee != null) {
                userName = payee.getUserName();
                imageUrl = payee.getImageUrl();
                vpa = payee.getVpa();
            } else {
                imageUrl = null;
                vpa = null;
            }
            String str4 = String.format(this.tvValidity.getResources().getString(net.one97.paytm.upi.Gyx10a.upi_mandate_validity), strOFBLnx8, strOFBLnx7);
            String str5 = String.format(this.tvAmount.getResources().getString(net.one97.paytm.upi.Gyx10a.upi_setting_rupee), strCeTXybVl);
            str3 = str4;
            z10 = zCheckIsIpoTxn;
            i10 = i11;
            strDUI84 = net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(userName);
            str2 = str5;
            str = userName;
            userName = imageUrl;
        } else {
            z10 = false;
            str = null;
            str2 = null;
            strDUI84 = null;
            str3 = null;
            stateMessage = null;
            vpa = null;
            state = null;
        }
        if ((j10 & 4) != 0) {
            this.cvRoot.setOnClickListener(this.mCallback3);
            this.tvViewDetail.setOnClickListener(this.mCallback4);
        }
        if (j11 != 0) {
            net.one97.paytm.upi.common.util.N1vNRFSd.ivfTYNl(this.receiverIv, userName, str, this.initialsTv, Integer.valueOf(i10));
            cozkde5.XbU7b.osx7Pl0E(this.tvAmount, str2);
            net.one97.paytm.upi.common.util.N1vNRFSd.oZ7qYn(this.tvStatus, state, stateMessage, z10);
            cozkde5.XbU7b.osx7Pl0E(this.tvUsername, strDUI84);
            cozkde5.XbU7b.osx7Pl0E(this.tvValidity, str3);
            net.one97.paytm.upi.common.util.N1vNRFSd.zPJpxWz(this.tvValidity, mandateItem);
            cozkde5.XbU7b.osx7Pl0E(this.tvVpa, vpa);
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
        return false;
    }

    @Override // net.one97.paytm.upi.databinding.ItemViewIpoScheduledBinding
    public void setCallback(Qo.RFQ3AA8 rfq3aa8) {
        this.mCallback = rfq3aa8;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.zDWsfFRp);
        super.requestRebind();
    }

    @Override // net.one97.paytm.upi.databinding.ItemViewIpoScheduledBinding
    public void setUiData(MandateItem mandateItem) {
        this.mUiData = mandateItem;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.rjljd6i == i10) {
            setUiData((MandateItem) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.zDWsfFRp != i10) {
            return false;
        }
        setCallback((Qo.RFQ3AA8) obj);
        return true;
    }

    private ItemViewIpoScheduledBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (MaterialCardView) objArr[0], (Guideline) objArr[9], (Guideline) objArr[10], (Guideline) objArr[11], (TextView) objArr[8], (UpiCircularImageView) objArr[1], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[7], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.cvRoot.setTag(null);
        this.receiverIv.setTag(null);
        this.tvAmount.setTag(null);
        this.tvStatus.setTag(null);
        this.tvUsername.setTag(null);
        this.tvValidity.setTag(null);
        this.tvViewDetail.setTag(null);
        this.tvVpa.setTag(null);
        setRootTag(view);
        this.mCallback4 = new Un.MY3jR(this, 2);
        this.mCallback3 = new Un.MY3jR(this, 1);
        invalidateAll();
    }
}
