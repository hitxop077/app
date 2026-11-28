package net.one97.paytm.upi.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class LayoutViewMendateDetailFragmentBindingImpl extends LayoutViewMendateDetailFragmentBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback12;
    private final View.OnClickListener mCallback13;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final TextView mboundView5;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.guideline2, 7);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.guideline3, 8);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.initialsTv, 9);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.cardView, 10);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvImportantTag, 11);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.rvMandateDetail, 12);
    }

    public LayoutViewMendateDetailFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 13, sIncludes, sViewsWithIds));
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

    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        String str;
        String str2;
        String payeeName;
        String logoUrl;
        String refUrl;
        String payeeVpa;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Bo.AAnYcst aAnYcst = this.mUiData;
        Hj.LNd998w lNd998w = this.mMandateSource;
        String str3 = null;
        if ((j10 & 13) != 0) {
            long j11 = j10 & 9;
            if (j11 != 0) {
                if (aAnYcst != null) {
                    logoUrl = aAnYcst.getLogoUrl();
                    payeeName = aAnYcst.getPayeeName();
                    refUrl = aAnYcst.getRefUrl();
                    payeeVpa = aAnYcst.getPayeeVpa();
                } else {
                    logoUrl = null;
                    payeeName = null;
                    refUrl = null;
                    payeeVpa = null;
                }
                String strDUI84 = net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(payeeName);
                String str4 = String.format(this.tvVPA.getResources().getString(net.one97.paytm.upi.Gyx10a.upi_id_with_placeholder), payeeVpa);
                boolean zIsEmpty = TextUtils.isEmpty(refUrl != null ? refUrl.trim() : null);
                if (j11 != 0) {
                    j10 |= !zIsEmpty ? 32L : 16L;
                }
                i10 = !zIsEmpty ? 0 : 8;
                str2 = str4;
                str3 = logoUrl;
                str = strDUI84;
            } else {
                i10 = 0;
                str = null;
                str2 = null;
                payeeName = null;
            }
        } else {
            i10 = 0;
            str = null;
            str2 = null;
            payeeName = null;
        }
        long j12 = 9 & j10;
        int i11 = j12 != r4 ? net.one97.paytm.upi.HicDZW.upi_paytm_blue : 0;
        if ((j10 & 8) != r4) {
            this.btViewInvoice.setOnClickListener(this.mCallback13);
            this.ivClose.setOnClickListener(this.mCallback12);
        }
        if (j12 != r4) {
            this.btViewInvoice.setVisibility(i10);
            net.one97.paytm.upi.common.util.N1vNRFSd.ivfTYNl(this.ivSelectedBankIcon, str3, payeeName, this.initialsTv, Integer.valueOf(i11));
            cozkde5.XbU7b.osx7Pl0E(this.tvSubscriptionName, str);
            cozkde5.XbU7b.osx7Pl0E(this.tvVPA, str2);
        }
        if ((j10 & 13) != 0) {
            net.one97.paytm.upi.common.util.N1vNRFSd.qLLw0g(this.mboundView5, aAnYcst, lNd998w);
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

    @Override // net.one97.paytm.upi.databinding.LayoutViewMendateDetailFragmentBinding
    public void setCallback(Fo.MY3jR mY3jR) {
        this.mCallback = mY3jR;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.zDWsfFRp);
        super.requestRebind();
    }

    @Override // net.one97.paytm.upi.databinding.LayoutViewMendateDetailFragmentBinding
    public void setMandateSource(Hj.LNd998w lNd998w) {
        this.mMandateSource = lNd998w;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.osx7Pl0E);
        super.requestRebind();
    }

    @Override // net.one97.paytm.upi.databinding.LayoutViewMendateDetailFragmentBinding
    public void setUiData(Bo.AAnYcst aAnYcst) {
        this.mUiData = aAnYcst;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.rjljd6i == i10) {
            setUiData((Bo.AAnYcst) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.zDWsfFRp == i10) {
            setCallback((Fo.MY3jR) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.osx7Pl0E != i10) {
            return false;
        }
        setMandateSource((Hj.LNd998w) obj);
        return true;
    }

    private LayoutViewMendateDetailFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Button) objArr[6], (MaterialCardView) objArr[10], (Guideline) objArr[7], (Guideline) objArr[8], (TextView) objArr[9], (ImageView) objArr[4], (UpiCircularImageView) objArr[1], (RecyclerView) objArr[12], (TextView) objArr[11], (TextView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.btViewInvoice.setTag(null);
        this.ivClose.setTag(null);
        this.ivSelectedBankIcon.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.mboundView5 = textView;
        textView.setTag(null);
        this.tvSubscriptionName.setTag(null);
        this.tvVPA.setTag(null);
        setRootTag(view);
        this.mCallback13 = new Un.MY3jR(this, 2);
        this.mCallback12 = new Un.MY3jR(this, 1);
        invalidateAll();
    }
}
