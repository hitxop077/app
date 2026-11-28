package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.bank_mandate.viewModel.BankMandateSubDetailsViewModel;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class FragmentBankMandateSubDetailsBindingImpl extends FragmentBankMandateSubDetailsBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.cl_subs_detail_sheet, 20);
        sparseIntArray.put(R.id.iv_close_subs_details, 21);
        sparseIntArray.put(R.id.cl_subs_detail_card, 22);
        sparseIntArray.put(R.id.llChangesAndOfferDetail, 23);
        sparseIntArray.put(R.id.view_divider_sub_details, 24);
        sparseIntArray.put(R.id.tv_bank_ac_details, 25);
        sparseIntArray.put(R.id.view_iv_bank_sub_logo, 26);
        sparseIntArray.put(R.id.iv_bank_sub_logo, 27);
        sparseIntArray.put(R.id.lnr_proceed_mandate, 28);
        sparseIntArray.put(R.id.ltv_loading, 29);
    }

    public FragmentBankMandateSubDetailsBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 30, sIncludes, sViewsWithIds));
    }

    private boolean onChangeBankMandateSubDetailsViewModel(BankMandateSubDetailsViewModel bankMandateSubDetailsViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelAcType(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16777216;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelAmountTobePaidText(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelAmountVaryText(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8388608;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelAmountVaryTextVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2048;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelAuthText(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4194304;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelAuthTextDesc(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 67108864;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelBankAcNo(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelConfirmButtonText(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32768;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelConfirmButtonTextDesc(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4096;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelConfirmDrawable(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8192;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelDeductedTextHeader(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelDeductedTextVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16384;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelFrequency(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelFrequencyHeader(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelIfscCode(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelMNextPayment(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1048576;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelMerchantName(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 524288;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelNextPaymentHeader(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2097152;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelRecurringAmount(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelRecurringAmountDesc(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelRecurringAmountTitle(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelSubsDetailHeading(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 134217728;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelToBePaidAmount(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 65536;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelToBePaidAmountDesc(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 262144;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelValidity(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 33554432;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelValidityDesc(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 131072;
        }
        return true;
    }

    private boolean onChangeBankMandateSubDetailsViewModelValidityHeader(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0195  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:150:0x01fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:153:0x0201  */
    /* JADX WARN: Code duplicated, block: B:156:0x020b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0212  */
    /* JADX WARN: Code duplicated, block: B:161:0x021c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x021e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0223  */
    /* JADX WARN: Code duplicated, block: B:167:0x022d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0234  */
    /* JADX WARN: Code duplicated, block: B:16:0x005a  */
    /* JADX WARN: Code duplicated, block: B:172:0x023e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x0240  */
    /* JADX WARN: Code duplicated, block: B:175:0x0245  */
    /* JADX WARN: Code duplicated, block: B:178:0x024f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0256  */
    /* JADX WARN: Code duplicated, block: B:183:0x0260 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x0262  */
    /* JADX WARN: Code duplicated, block: B:186:0x0267  */
    /* JADX WARN: Code duplicated, block: B:189:0x0271  */
    /* JADX WARN: Code duplicated, block: B:190:0x0278  */
    /* JADX WARN: Code duplicated, block: B:194:0x0285 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x0287  */
    /* JADX WARN: Code duplicated, block: B:197:0x028c  */
    /* JADX WARN: Code duplicated, block: B:200:0x0296  */
    /* JADX WARN: Code duplicated, block: B:201:0x029d  */
    /* JADX WARN: Code duplicated, block: B:205:0x02aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:208:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:211:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:212:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:216:0x02cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:219:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:222:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:223:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:227:0x02f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:230:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:233:0x0305  */
    /* JADX WARN: Code duplicated, block: B:234:0x030c  */
    /* JADX WARN: Code duplicated, block: B:238:0x0319 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:239:0x031b  */
    /* JADX WARN: Code duplicated, block: B:241:0x0320  */
    /* JADX WARN: Code duplicated, block: B:244:0x032a  */
    /* JADX WARN: Code duplicated, block: B:245:0x0331  */
    /* JADX WARN: Code duplicated, block: B:249:0x033e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x0340  */
    /* JADX WARN: Code duplicated, block: B:252:0x0345  */
    /* JADX WARN: Code duplicated, block: B:255:0x034f  */
    /* JADX WARN: Code duplicated, block: B:256:0x0356  */
    /* JADX WARN: Code duplicated, block: B:260:0x0363 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:261:0x0365  */
    /* JADX WARN: Code duplicated, block: B:263:0x036a  */
    /* JADX WARN: Code duplicated, block: B:266:0x0374  */
    /* JADX WARN: Code duplicated, block: B:267:0x037b  */
    /* JADX WARN: Code duplicated, block: B:271:0x0388 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:272:0x038a  */
    /* JADX WARN: Code duplicated, block: B:274:0x038f  */
    /* JADX WARN: Code duplicated, block: B:277:0x0399  */
    /* JADX WARN: Code duplicated, block: B:278:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:282:0x03ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:283:0x03af  */
    /* JADX WARN: Code duplicated, block: B:284:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:287:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:76:0x0115  */
    /* JADX WARN: Code duplicated, block: B:96:0x0156  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:271:0x0388
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 1458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.databinding.FragmentBankMandateSubDetailsBindingImpl.executeBindings():void");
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
            this.mDirtyFlags = 268435456L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeBankMandateSubDetailsViewModelRecurringAmountTitle((JQAVH) obj, i11);
            case 1:
                return onChangeBankMandateSubDetailsViewModelFrequency((JQAVH) obj, i11);
            case 2:
                return onChangeBankMandateSubDetailsViewModel((BankMandateSubDetailsViewModel) obj, i11);
            case 3:
                return onChangeBankMandateSubDetailsViewModelAmountTobePaidText((JQAVH) obj, i11);
            case 4:
                return onChangeBankMandateSubDetailsViewModelDeductedTextHeader((JQAVH) obj, i11);
            case 5:
                return onChangeBankMandateSubDetailsViewModelRecurringAmount((JQAVH) obj, i11);
            case 6:
                return onChangeBankMandateSubDetailsViewModelIfscCode((JQAVH) obj, i11);
            case 7:
                return onChangeBankMandateSubDetailsViewModelBankAcNo((JQAVH) obj, i11);
            case 8:
                return onChangeBankMandateSubDetailsViewModelRecurringAmountDesc((JQAVH) obj, i11);
            case 9:
                return onChangeBankMandateSubDetailsViewModelValidityHeader((JQAVH) obj, i11);
            case 10:
                return onChangeBankMandateSubDetailsViewModelFrequencyHeader((JQAVH) obj, i11);
            case 11:
                return onChangeBankMandateSubDetailsViewModelAmountVaryTextVisibility((ObservableInt) obj, i11);
            case 12:
                return onChangeBankMandateSubDetailsViewModelConfirmButtonTextDesc((JQAVH) obj, i11);
            case 13:
                return onChangeBankMandateSubDetailsViewModelConfirmDrawable((JQAVH) obj, i11);
            case 14:
                return onChangeBankMandateSubDetailsViewModelDeductedTextVisibility((ObservableInt) obj, i11);
            case 15:
                return onChangeBankMandateSubDetailsViewModelConfirmButtonText((JQAVH) obj, i11);
            case 16:
                return onChangeBankMandateSubDetailsViewModelToBePaidAmount((JQAVH) obj, i11);
            case 17:
                return onChangeBankMandateSubDetailsViewModelValidityDesc((JQAVH) obj, i11);
            case 18:
                return onChangeBankMandateSubDetailsViewModelToBePaidAmountDesc((JQAVH) obj, i11);
            case 19:
                return onChangeBankMandateSubDetailsViewModelMerchantName((JQAVH) obj, i11);
            case 20:
                return onChangeBankMandateSubDetailsViewModelMNextPayment((JQAVH) obj, i11);
            case 21:
                return onChangeBankMandateSubDetailsViewModelNextPaymentHeader((JQAVH) obj, i11);
            case 22:
                return onChangeBankMandateSubDetailsViewModelAuthText((JQAVH) obj, i11);
            case 23:
                return onChangeBankMandateSubDetailsViewModelAmountVaryText((JQAVH) obj, i11);
            case 24:
                return onChangeBankMandateSubDetailsViewModelAcType((JQAVH) obj, i11);
            case 25:
                return onChangeBankMandateSubDetailsViewModelValidity((JQAVH) obj, i11);
            case 26:
                return onChangeBankMandateSubDetailsViewModelAuthTextDesc((JQAVH) obj, i11);
            case 27:
                return onChangeBankMandateSubDetailsViewModelSubsDetailHeading((JQAVH) obj, i11);
            default:
                return false;
        }
    }

    @Override // net.one97.paytm.nativesdk.databinding.FragmentBankMandateSubDetailsBinding
    public void setBankMandateSubDetailsViewModel(BankMandateSubDetailsViewModel bankMandateSubDetailsViewModel) {
        updateRegistration(2, bankMandateSubDetailsViewModel);
        this.mBankMandateSubDetailsViewModel = bankMandateSubDetailsViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.bankMandateSubDetailsViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.bankMandateSubDetailsViewModel != i10) {
            return false;
        }
        setBankMandateSubDetailsViewModel((BankMandateSubDetailsViewModel) obj);
        return true;
    }

    private FragmentBankMandateSubDetailsBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 28, (TextView) objArr[19], (ConstraintLayout) objArr[22], (ConstraintLayout) objArr[20], (ImageView) objArr[27], (ImageView) objArr[21], (ChargesAndOfferDetailView) objArr[23], (LinearLayout) objArr[28], (LottieAnimationView) objArr[29], (TextView) objArr[13], (TextView) objArr[17], (TextView) objArr[25], (TextView) objArr[16], (TextView) objArr[15], (TextView) objArr[14], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[11], (TextView) objArr[12], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[18], (View) objArr[24], (View) objArr[26]);
        this.mDirtyFlags = -1L;
        this.btnConfirm.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        this.tvActualAmountVary.setTag(null);
        this.tvAuthTypeDesc.setTag(null);
        this.tvBankAcType.setTag(null);
        this.tvBankIfscCode.setTag(null);
        this.tvBankNameAcNum.setTag(null);
        this.tvFrequency.setTag(null);
        this.tvFrequencyDetails.setTag(null);
        this.tvNextPayment.setTag(null);
        this.tvNextPaymentDetails.setTag(null);
        this.tvRenewalAmountTitle.setTag(null);
        this.tvRenewalAmountValue.setTag(null);
        this.tvSubsDetailsTitle.setTag(null);
        this.tvSubsHeading.setTag(null);
        this.tvSubsValidity.setTag(null);
        this.tvSubsValidityDetails.setTag(null);
        this.tvToBePaidAmount.setTag(null);
        this.tvToBePaidAmountDetails.setTag(null);
        this.tvWillBeDeducted.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
