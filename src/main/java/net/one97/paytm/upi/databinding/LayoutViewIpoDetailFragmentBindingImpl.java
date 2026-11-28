package net.one97.paytm.upi.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.card.MaterialCardView;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class LayoutViewIpoDetailFragmentBindingImpl extends LayoutViewIpoDetailFragmentBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback14;
    private final View.OnClickListener mCallback15;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.guideline2, 11);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.guideline3, 12);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.initialsTv, 13);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.cardView, 14);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvStartDateHeader, 15);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvEndDate, 16);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvFrequency, 17);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvFrequencyValue, 18);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvImportantTag, 19);
    }

    public LayoutViewIpoDetailFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 20, sIncludes, sViewsWithIds));
    }

    @Override // Un.MY3jR.InterfaceC0201MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        Fo.MY3jR mY3jR;
        if (i10 != 1) {
            if (i10 == 2 && (mY3jR = this.mCallback) != null) {
                mY3jR.sgsBv();
                return;
            }
            return;
        }
        Fo.MY3jR mY3jR2 = this.mCallback;
        if (mY3jR2 != null) {
            mY3jR2.vZ7b2();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        int i11;
        boolean isFromDeepLinkOrQR;
        String str;
        String str2;
        String str3;
        String str4;
        String payeeName;
        String impInfo;
        long j13;
        String strOFBLnx7;
        String strGbFHS2;
        String strGbFHS3;
        String str5;
        String strOFBLnx8;
        String startDate;
        String comment;
        String logoUrl;
        String refUrl;
        String payeeVpa;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Bo.AAnYcst aAnYcst = this.mUiData;
        long j14 = j10 & 10;
        boolean z10 = false;
        if (j14 != 0) {
            i11 = net.one97.paytm.upi.HicDZW.upi_paytm_blue;
            if (aAnYcst != null) {
                isFromDeepLinkOrQR = aAnYcst.getIsFromDeepLinkOrQR();
                payeeName = aAnYcst.getPayeeName();
                comment = aAnYcst.getComment();
                logoUrl = aAnYcst.getLogoUrl();
                refUrl = aAnYcst.getRefUrl();
                impInfo = aAnYcst.getImpInfo();
                payeeVpa = aAnYcst.getPayeeVpa();
            } else {
                isFromDeepLinkOrQR = false;
                payeeName = null;
                comment = null;
                logoUrl = null;
                refUrl = null;
                impInfo = null;
                payeeVpa = null;
            }
            if (j14 != 0) {
                j10 |= isFromDeepLinkOrQR ? 2560L : 1280L;
            }
            j11 = 0;
            str = String.format(this.tvMessageHeader.getResources().getString(net.one97.paytm.upi.Gyx10a.ipo_message_from_format), payeeName);
            boolean zIsEmpty = TextUtils.isEmpty(impInfo);
            j12 = 10;
            str2 = String.format(this.tvVPA.getResources().getString(net.one97.paytm.upi.Gyx10a.upi_id_with_placeholder), payeeVpa);
            if ((j10 & 10) != 0) {
                j10 = zIsEmpty ? j10 | 128 : j10 | 64;
            }
            boolean zIsEmpty2 = TextUtils.isEmpty(refUrl != null ? refUrl.trim() : null);
            if ((j10 & 10) != 0) {
                j10 |= !zIsEmpty2 ? 32L : 16L;
            }
            z10 = zIsEmpty;
            i10 = zIsEmpty2 ? 8 : 0;
            str3 = comment;
            str4 = logoUrl;
        } else {
            j11 = 0;
            j12 = 10;
            i10 = 0;
            i11 = 0;
            isFromDeepLinkOrQR = false;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            payeeName = null;
            impInfo = null;
        }
        if ((j10 & 3072) != j11) {
            if (aAnYcst != null) {
                startDate = aAnYcst.getStartDate();
                j13 = 128;
            } else {
                j13 = 128;
                startDate = null;
            }
            strGbFHS2 = (j10 & 2048) != j11 ? UpiUtilsKT.eszJ2B0a.gbFHS2(startDate) : null;
            strOFBLnx7 = (j10 & 1024) != j11 ? UpiUtilsKT.eszJ2B0a.oFBLnx7(startDate) : null;
        } else {
            j13 = 128;
            strOFBLnx7 = null;
            strGbFHS2 = null;
        }
        if ((j10 & 896) != j11) {
            String endDate = aAnYcst != null ? aAnYcst.getEndDate() : null;
            if ((j10 & 384) != j11) {
                strOFBLnx8 = UpiUtilsKT.eszJ2B0a.oFBLnx7(endDate);
                str5 = (j10 & j13) != j11 ? String.format(this.tvImpInfo.getResources().getString(net.one97.paytm.upi.Gyx10a.ipo_intent_imp_info_format), strOFBLnx8) : null;
            } else {
                str5 = null;
                strOFBLnx8 = null;
            }
            strGbFHS3 = (j10 & 512) != j11 ? UpiUtilsKT.eszJ2B0a.gbFHS2(endDate) : null;
        } else {
            j10 = j10;
            strGbFHS3 = null;
            str5 = null;
            strOFBLnx8 = null;
        }
        long j15 = j10 & j12;
        if (j15 != j11) {
            if (!z10) {
                str5 = impInfo;
            }
            if (isFromDeepLinkOrQR) {
                strOFBLnx8 = strGbFHS3;
            }
            if (isFromDeepLinkOrQR) {
                strOFBLnx7 = strGbFHS2;
            }
        } else {
            str5 = null;
            strOFBLnx7 = null;
            strOFBLnx8 = null;
        }
        if ((j10 & 8) != j11) {
            this.btViewInvoice.setOnClickListener(this.mCallback15);
            this.ivClose.setOnClickListener(this.mCallback14);
        }
        if (j15 != j11) {
            this.btViewInvoice.setVisibility(i10);
            net.one97.paytm.upi.common.util.N1vNRFSd.ivfTYNl(this.ivSelectedBankIcon, str4, payeeName, this.initialsTv, Integer.valueOf(i11));
            cozkde5.XbU7b.osx7Pl0E(this.tvEndDateValue, strOFBLnx8);
            cozkde5.XbU7b.osx7Pl0E(this.tvImpInfo, str5);
            cozkde5.XbU7b.osx7Pl0E(this.tvMessageDesc, str3);
            cozkde5.XbU7b.osx7Pl0E(this.tvMessageHeader, str);
            cozkde5.XbU7b.osx7Pl0E(this.tvStartDateValue, strOFBLnx7);
            cozkde5.XbU7b.osx7Pl0E(this.tvSubscriptionName, payeeName);
            cozkde5.XbU7b.osx7Pl0E(this.tvVPA, str2);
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
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.paytm.upi.databinding.LayoutViewIpoDetailFragmentBinding
    public void setCallback(Fo.MY3jR mY3jR) {
        this.mCallback = mY3jR;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.zDWsfFRp);
        super.requestRebind();
    }

    @Override // net.one97.paytm.upi.databinding.LayoutViewIpoDetailFragmentBinding
    public void setMandateSource(Hj.LNd998w lNd998w) {
        this.mMandateSource = lNd998w;
    }

    @Override // net.one97.paytm.upi.databinding.LayoutViewIpoDetailFragmentBinding
    public void setUiData(Bo.AAnYcst aAnYcst) {
        this.mUiData = aAnYcst;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.zDWsfFRp == i10) {
            setCallback((Fo.MY3jR) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.rjljd6i == i10) {
            setUiData((Bo.AAnYcst) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.osx7Pl0E != i10) {
            return false;
        }
        setMandateSource((Hj.LNd998w) obj);
        return true;
    }

    private LayoutViewIpoDetailFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Button) objArr[10], (MaterialCardView) objArr[14], (Guideline) objArr[11], (Guideline) objArr[12], (TextView) objArr[13], (ImageView) objArr[4], (UpiCircularImageView) objArr[1], (TextView) objArr[16], (TextView) objArr[8], (TextView) objArr[17], (TextView) objArr[18], (TextView) objArr[9], (TextView) objArr[19], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[15], (TextView) objArr[7], (TextView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.btViewInvoice.setTag(null);
        this.ivClose.setTag(null);
        this.ivSelectedBankIcon.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvEndDateValue.setTag(null);
        this.tvImpInfo.setTag(null);
        this.tvMessageDesc.setTag(null);
        this.tvMessageHeader.setTag(null);
        this.tvStartDateValue.setTag(null);
        this.tvSubscriptionName.setTag(null);
        this.tvVPA.setTag(null);
        setRootTag(view);
        this.mCallback15 = new Un.MY3jR(this, 2);
        this.mCallback14 = new Un.MY3jR(this, 1);
        invalidateAll();
    }
}
