package net.one97.paytm.upi.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import net.one97.paytm.pluginupi.common.widget.UpiPluginShimmerFrameLayout;
import net.one97.paytm.upi.common.util.UpiCircularImageView;
import net.one97.paytm.upi.transaction.common.CustomAmountTextInputEditText;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ActivityMandateConfirmationFragmentBindingImpl extends ActivityMandateConfirmationFragmentBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback9;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.noBankSupportedLayout, 12);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ly_top_bar, 13);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.initialsTv, 14);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.backArrow, 15);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.dummyPayeeNameShimmer, 16);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.payeeName, 17);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.divider2, 18);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ly_amount_container, 19);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.amountEditTextView, 20);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.amountErrorTextView, 21);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.amountInWordsTextView, 22);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvRupee, 23);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.guideline4, 24);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.payButtonCardView, 25);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.expandedViewLayout, 26);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ExpandedView, 27);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.divider, 28);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ic_arrow_collapse, 29);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.rv_bank_account_list, 30);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.collapseView, 31);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.divider4, 32);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvFrom, 33);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ivSelectedBankIcon, 34);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ic_arrow_expand, 35);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.proceedButtonLayout, 36);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.proceedButton, 37);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.confirmBtnLoader, 38);
    }

    public ActivityMandateConfirmationFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 39, sIncludes, sViewsWithIds));
    }

    @Override // Un.MY3jR.InterfaceC0201MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        MandateConfirmationViewModel mandateConfirmationViewModel = this.mViewModel;
        Go.AAnYcst aAnYcst = this.mBottomBankUIModel;
        if (mandateConfirmationViewModel != null) {
            mandateConfirmationViewModel.nuVNgEgU(aAnYcst, this.upiProgressBar, view);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        String payButtonText;
        String str;
        String string;
        String str2;
        int i10;
        int i11;
        String str3;
        int i12;
        String logoUrl;
        String tvHeader;
        long j13;
        String str4;
        boolean z10;
        int i13;
        int colorFromResource;
        String str5;
        boolean z11;
        String strELbhX59K;
        boolean z12;
        int i14;
        int i15;
        int i16;
        String str6;
        int i17;
        String strOsx7Pl0E;
        String strDUI84;
        Bo.AAnYcst data;
        String tvViewMoreDetail;
        String payeeVpa;
        String payeeName;
        boolean zIsIPOTxn;
        String accRefId;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Go.LNd998w lNd998w = this.mUiData;
        Go.AAnYcst aAnYcst = this.mBottomBankUIModel;
        long j14 = j10 & 9;
        if (j14 != 0) {
            i12 = net.one97.paytm.upi.HicDZW.upi_paytm_blue;
            if (lNd998w != null) {
                data = lNd998w.getData();
                tvHeader = lNd998w.getTvHeader();
                tvViewMoreDetail = lNd998w.getTvViewMoreDetail();
                payButtonText = lNd998w.getPayButtonText();
            } else {
                payButtonText = null;
                data = null;
                tvHeader = null;
                tvViewMoreDetail = null;
            }
            if (data != null) {
                payeeVpa = data.getPayeeVpa();
                payeeName = data.getPayeeName();
                zIsIPOTxn = data.isIPOTxn();
                accRefId = data.getAccRefId();
                logoUrl = data.getLogoUrl();
            } else {
                logoUrl = null;
                payeeVpa = null;
                payeeName = null;
                zIsIPOTxn = false;
                accRefId = null;
            }
            if (j14 != 0) {
                j10 |= zIsIPOTxn ? 8388608L : 4194304L;
            }
            j11 = 0;
            str = String.format(this.payeeUpiId.getResources().getString(net.one97.paytm.upi.Gyx10a.upi_id_with_placeholder), payeeVpa);
            string = this.tvHeadingExpandView.getResources().getString(zIsIPOTxn ? net.one97.paytm.upi.Gyx10a.header_ipo_money_to_be_paid_from : net.one97.paytm.upi.Gyx10a.header_mandate_money_to_be_paid_from);
            boolean zIsEmpty = TextUtils.isEmpty(accRefId);
            boolean zIsEmpty2 = TextUtils.isEmpty(logoUrl);
            if ((j10 & 9) != 0) {
                j10 |= zIsEmpty ? 2097152L : 1048576L;
            }
            if ((j10 & 9) != 0) {
                j10 |= zIsEmpty2 ? 32L : 16L;
            }
            i11 = zIsEmpty ? 0 : 8;
            str3 = payeeName;
            str2 = tvViewMoreDetail;
            i10 = zIsEmpty2 ? 0 : 8;
            j12 = 9;
        } else {
            j11 = 0;
            j12 = 9;
            payButtonText = null;
            str = null;
            string = null;
            str2 = null;
            i10 = 0;
            i11 = 0;
            str3 = null;
            i12 = 0;
            logoUrl = null;
            tvHeader = null;
        }
        long j15 = j10 & 10;
        if (j15 != j11) {
            if (aAnYcst != null) {
                strOsx7Pl0E = aAnYcst.osx7Pl0E();
                strELbhX59K = aAnYcst.eLbhX59K();
                strDUI84 = aAnYcst.dUI84();
            } else {
                strOsx7Pl0E = null;
                strELbhX59K = null;
                strDUI84 = null;
            }
            boolean zIsEmpty3 = TextUtils.isEmpty(strOsx7Pl0E);
            boolean zIsEmpty4 = TextUtils.isEmpty(strELbhX59K);
            if (j15 != j11) {
                j10 |= zIsEmpty3 ? 512L : 256L;
            }
            z11 = !zIsEmpty3;
            int i18 = zIsEmpty3 ? 8 : 0;
            z12 = !zIsEmpty4;
            if ((j10 & 10) != j11) {
                j10 = !zIsEmpty3 ? j10 | 532480 : j10 | 266240;
            }
            if ((j10 & 10) != j11) {
                j10 |= !zIsEmpty4 ? 34816L : 17408L;
            }
            colorFromResource = androidx.databinding.VI3TfJlk.getColorFromResource(this.tvCheckBalance, !zIsEmpty4 ? net.one97.paytm.upi.HicDZW.black : net.one97.paytm.upi.HicDZW.paytm_blue);
            str5 = strOsx7Pl0E;
            i13 = i18;
            long j16 = j10;
            str4 = strDUI84;
            z10 = zIsEmpty4;
            j13 = j16;
        } else {
            j13 = j10;
            str4 = null;
            z10 = false;
            i13 = 0;
            colorFromResource = 0;
            str5 = null;
            z11 = false;
            strELbhX59K = null;
            z12 = false;
        }
        String strZDWsfFRp = ((j13 & 1024) == j11 || aAnYcst == 0) ? null : aAnYcst.zDWsfFRp();
        if ((j13 & 266240) != j11) {
            boolean zOZ7qYn = aAnYcst != 0 ? aAnYcst.oZ7qYn() : false;
            if ((j13 & 262144) != j11) {
                j13 |= zOZ7qYn ? 128L : 64L;
            }
            if ((j13 & 4096) != j11) {
                j13 |= zOZ7qYn ? 131072L : 65536L;
            }
            i15 = ((j13 & 262144) == j11 || zOZ7qYn) ? 0 : 8;
            i14 = ((j13 & 4096) == j11 || !zOZ7qYn) ? 0 : 8;
        } else {
            i14 = 0;
            i15 = 0;
        }
        long j17 = j13 & 10;
        if (j17 != j11) {
            if (!z12) {
                strELbhX59K = strZDWsfFRp;
            }
            if (z11) {
                i14 = 8;
            }
            i17 = z11 ? 8 : i15;
            i16 = i14;
            str6 = strELbhX59K;
        } else {
            i16 = 0;
            str6 = null;
            i17 = 0;
        }
        if ((j13 & j12) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.btProceed, payButtonText);
            cozkde5.XbU7b.osx7Pl0E(this.confirmPaymentText, tvHeader);
            this.dummyPayeeLogoShimmer.setVisibility(i10);
            net.one97.paytm.upi.common.util.N1vNRFSd.ivfTYNl(this.payeeLogo, logoUrl, str3, this.initialsTv, Integer.valueOf(i12));
            cozkde5.XbU7b.osx7Pl0E(this.payeeUpiId, str);
            cozkde5.XbU7b.osx7Pl0E(this.tvHeadingExpandView, string);
            cozkde5.XbU7b.osx7Pl0E(this.tvViewDetail, str2);
            this.tvViewDetail.setVisibility(i11);
        }
        if (j17 != j11) {
            this.tvCheckBalance.setEnabled(z10);
            cozkde5.XbU7b.osx7Pl0E(this.tvCheckBalance, str6);
            this.tvCheckBalance.setTextColor(colorFromResource);
            this.tvCheckBalance.setVisibility(i16);
            cozkde5.XbU7b.osx7Pl0E(this.tvError, str5);
            this.tvError.setVisibility(i13);
            cozkde5.XbU7b.osx7Pl0E(this.tvSelectedAccount, str4);
            this.upiProgressBar.setVisibility(i17);
        }
        if ((j13 & 8) != j11) {
            this.tvCheckBalance.setOnClickListener(this.mCallback9);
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

    @Override // net.one97.paytm.upi.databinding.ActivityMandateConfirmationFragmentBinding
    public void setBottomBankUIModel(Go.AAnYcst aAnYcst) {
        this.mBottomBankUIModel = aAnYcst;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.eLbhX59K);
        super.requestRebind();
    }

    @Override // net.one97.paytm.upi.databinding.ActivityMandateConfirmationFragmentBinding
    public void setUiData(Go.LNd998w lNd998w) {
        this.mUiData = lNd998w;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.rjljd6i == i10) {
            setUiData((Go.LNd998w) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.eLbhX59K == i10) {
            setBottomBankUIModel((Go.AAnYcst) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.zPJpxWz != i10) {
            return false;
        }
        setViewModel((MandateConfirmationViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.upi.databinding.ActivityMandateConfirmationFragmentBinding
    public void setViewModel(MandateConfirmationViewModel mandateConfirmationViewModel) {
        this.mViewModel = mandateConfirmationViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.zPJpxWz);
        super.requestRebind();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ActivityMandateConfirmationFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[27];
        CustomAmountTextInputEditText customAmountTextInputEditText = (CustomAmountTextInputEditText) objArr[20];
        TextView textView = (TextView) objArr[21];
        TextView textView2 = (TextView) objArr[22];
        ImageView imageView = (ImageView) objArr[15];
        TextView textView3 = (TextView) objArr[11];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[31];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArr[38];
        TextView textView4 = (TextView) objArr[4];
        View view2 = (View) objArr[28];
        View view3 = (View) objArr[18];
        View view4 = (View) objArr[32];
        UpiPluginShimmerFrameLayout upiPluginShimmerFrameLayout = (UpiPluginShimmerFrameLayout) objArr[1];
        UpiPluginShimmerFrameLayout upiPluginShimmerFrameLayout2 = (UpiPluginShimmerFrameLayout) objArr[16];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArr[26];
        Guideline guideline = (Guideline) objArr[24];
        ImageView imageView2 = (ImageView) objArr[29];
        ImageView imageView3 = (ImageView) objArr[35];
        TextView textView5 = (TextView) objArr[14];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArr[34];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArr[19];
        ConstraintLayout constraintLayout5 = (ConstraintLayout) objArr[13];
        Object obj = objArr[12];
        super(xbU7b, view, 0, constraintLayout, customAmountTextInputEditText, textView, textView2, imageView, textView3, constraintLayout2, lottieAnimationView, textView4, view2, view3, view4, upiPluginShimmerFrameLayout, upiPluginShimmerFrameLayout2, constraintLayout3, guideline, imageView2, imageView3, textView5, shapeableImageView, constraintLayout4, constraintLayout5, obj != null ? ZKBAd.eszJ2B0a((View) obj) : null, (MaterialCardView) objArr[25], (UpiCircularImageView) objArr[2], (TextView) objArr[17], (TextView) objArr[3], (ConstraintLayout) objArr[37], (ConstraintLayout) objArr[36], (RecyclerView) objArr[30], (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[33], (TextView) objArr[6], (TextView) objArr[23], (TextView) objArr[7], (TextView) objArr[5], (LottieAnimationView) objArr[8]);
        this.mDirtyFlags = -1L;
        this.btProceed.setTag(null);
        this.confirmPaymentText.setTag(null);
        this.dummyPayeeLogoShimmer.setTag(null);
        ConstraintLayout constraintLayout6 = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout6;
        constraintLayout6.setTag(null);
        this.payeeLogo.setTag(null);
        this.payeeUpiId.setTag(null);
        this.tvCheckBalance.setTag(null);
        this.tvError.setTag(null);
        this.tvHeadingExpandView.setTag(null);
        this.tvSelectedAccount.setTag(null);
        this.tvViewDetail.setTag(null);
        this.upiProgressBar.setTag(null);
        setRootTag(view);
        this.mCallback9 = new Un.MY3jR(this, 1);
        invalidateAll();
    }
}
