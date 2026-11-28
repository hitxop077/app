package net.one97.paytm.upi.databinding;

import Io.MandateItem;
import Io.MandatePayee;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.card.MaterialCardView;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItemViewIpoPendingRequestBindingImpl extends ItemViewIpoPendingRequestBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback7;
    private final View.OnClickListener mCallback8;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.initialsTv, 9);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.glHorizontal, 10);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.glvertical, 11);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.glverticalRight, 12);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.divider, 13);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.upi_progressBar, 14);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.groupCTA, 15);
    }

    public ItemViewIpoPendingRequestBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 16, sIncludes, sViewsWithIds));
    }

    @Override // Un.MY3jR.InterfaceC0201MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            MandateItem mandateItem = this.mUiData;
            Qo.RFQ3AA8 rfq3aa8 = this.mCallback;
            if (rfq3aa8 != null) {
                rfq3aa8.t6NhO2(mandateItem);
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
            rfq3aa9.c7h0nDNJ(mandateItem2);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        String str;
        String str2;
        String str3;
        String strDUI84;
        String strUYRSwDm;
        String str4;
        String mandateApprovalExpireOn;
        String amount;
        MandatePayee payee;
        String createdDate;
        String imageUrl;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        MandateItem mandateItem = this.mUiData;
        long j11 = j10 & 6;
        int i11 = 0;
        String str5 = null;
        if (j11 != 0) {
            int i12 = net.one97.paytm.upi.HicDZW.upi_paytm_blue;
            if (mandateItem != null) {
                amount = mandateItem.getAmount();
                payee = mandateItem.getPayee();
                createdDate = mandateItem.getCreatedDate();
                mandateApprovalExpireOn = mandateItem.getMandateApprovalExpireOn();
            } else {
                mandateApprovalExpireOn = null;
                amount = null;
                payee = null;
                createdDate = null;
            }
            String strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount);
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            strUYRSwDm = upiUtilsKT.uYRSwDm(createdDate);
            String strF4bPf = upiUtilsKT.f4bPf(mandateApprovalExpireOn);
            if (payee != null) {
                String vpa = payee.getVpa();
                String userName = payee.getUserName();
                imageUrl = payee.getImageUrl();
                str4 = vpa;
                str5 = userName;
            } else {
                imageUrl = null;
                str4 = null;
            }
            String str6 = String.format(this.tvAmount.getResources().getString(net.one97.paytm.upi.Gyx10a.upi_setting_rupee), strCeTXybVl);
            String str7 = String.format(this.tvExpireTime.getResources().getString(net.one97.paytm.upi.Gyx10a.expire_on_txt), strF4bPf);
            boolean zIsEmpty = TextUtils.isEmpty(strF4bPf);
            strDUI84 = net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(str5);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 16L : 8L;
            }
            str3 = str7;
            i10 = zIsEmpty ? 8 : 0;
            i11 = i12;
            str2 = str6;
            str = str5;
            str5 = imageUrl;
        } else {
            i10 = 0;
            str = null;
            str2 = null;
            str3 = null;
            strDUI84 = null;
            strUYRSwDm = null;
            str4 = null;
        }
        if ((j10 & 4) != r4) {
            this.btDecline.setOnClickListener(this.mCallback7);
            this.btPay.setOnClickListener(this.mCallback8);
        }
        if ((j10 & 6) != 0) {
            net.one97.paytm.upi.common.util.N1vNRFSd.ivfTYNl(this.receiverIv, str5, str, this.initialsTv, Integer.valueOf(i11));
            cozkde5.XbU7b.osx7Pl0E(this.tvAmount, str2);
            cozkde5.XbU7b.osx7Pl0E(this.tvExpireTime, str3);
            this.tvExpireTime.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.tvRequestTime, strUYRSwDm);
            this.tvRequestTime.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.tvUsername, strDUI84);
            cozkde5.XbU7b.osx7Pl0E(this.tvVpa, str4);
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

    @Override // net.one97.paytm.upi.databinding.ItemViewIpoPendingRequestBinding
    public void setCallback(Qo.RFQ3AA8 rfq3aa8) {
        this.mCallback = rfq3aa8;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.zDWsfFRp);
        super.requestRebind();
    }

    @Override // net.one97.paytm.upi.databinding.ItemViewIpoPendingRequestBinding
    public void setUiData(MandateItem mandateItem) {
        this.mUiData = mandateItem;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.zDWsfFRp == i10) {
            setCallback((Qo.RFQ3AA8) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.rjljd6i != i10) {
            return false;
        }
        setUiData((MandateItem) obj);
        return true;
    }

    private ItemViewIpoPendingRequestBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Button) objArr[7], (Button) objArr[8], (MaterialCardView) objArr[0], (View) objArr[13], (Guideline) objArr[10], (Guideline) objArr[11], (Guideline) objArr[12], (Group) objArr[15], (TextView) objArr[9], (UpiCircularImageView) objArr[1], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[2], (TextView) objArr[3], (LottieAnimationView) objArr[14]);
        this.mDirtyFlags = -1L;
        this.btDecline.setTag(null);
        this.btPay.setTag(null);
        this.cvRoot.setTag(null);
        this.receiverIv.setTag(null);
        this.tvAmount.setTag(null);
        this.tvExpireTime.setTag(null);
        this.tvRequestTime.setTag(null);
        this.tvUsername.setTag(null);
        this.tvVpa.setTag(null);
        setRootTag(view);
        this.mCallback8 = new Un.MY3jR(this, 2);
        this.mCallback7 = new Un.MY3jR(this, 1);
        invalidateAll();
    }
}
