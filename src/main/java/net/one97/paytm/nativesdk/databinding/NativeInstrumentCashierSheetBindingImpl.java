package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.DisclaimerMessageView;
import net.one97.paytm.nativesdk.instruments.common.GridPaymentOptionView;
import net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentSheetViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NativeInstrumentCashierSheetBindingImpl extends NativeInstrumentCashierSheetBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final ConstraintLayout mboundView1;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(24);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"upi_encouragement_strip"}, new int[]{7}, new int[]{R.layout.upi_encouragement_strip});
        hicDZW.eszJ2B0a(1, new String[]{"layout_bank_offer_corousal", "postpaid_visibility_layout", "upi_limit_exhaust_layout"}, new int[]{4, 5, 6}, new int[]{R.layout.layout_bank_offer_corousal, R.layout.postpaid_visibility_layout, R.layout.upi_limit_exhaust_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.included_tpv_flow_layout_Visibility, 3);
        sparseIntArray.put(R.id.drag_handle, 8);
        sparseIntArray.put(R.id.custom_compose_header_toolbar, 9);
        sparseIntArray.put(R.id.scrollView, 10);
        sparseIntArray.put(R.id.disclaimer_message_container_instrument_sheet, 11);
        sparseIntArray.put(R.id.g_main_toolbar, 12);
        sparseIntArray.put(R.id.b_toolbar, 13);
        sparseIntArray.put(R.id.banner_container, 14);
        sparseIntArray.put(R.id.order_details, 15);
        sparseIntArray.put(R.id.web_layout, 16);
        sparseIntArray.put(R.id.cl_bank_offers_strip, 17);
        sparseIntArray.put(R.id.ll_pg_instruments, 18);
        sparseIntArray.put(R.id.ll_pg_more_payment_instruments, 19);
        sparseIntArray.put(R.id.ll_pg_disable_instruments, 20);
        sparseIntArray.put(R.id.g_bottom_logo, 21);
        sparseIntArray.put(R.id.iv_footer_logos, 22);
        sparseIntArray.put(R.id.dot_progress_bar, 23);
    }

    public NativeInstrumentCashierSheetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 24, sIncludes, sViewsWithIds));
    }

    private boolean onChangeClBankOffersCorousal(LayoutBankOfferCorousalBinding layoutBankOfferCorousalBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeIncludedPostpaidVisibility(PostpaidVisibilityLayoutBinding postpaidVisibilityLayoutBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeIncludedUpiLimitExhaustLayoutVisibility(UpiLimitExhaustLayoutBinding upiLimitExhaustLayoutBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeInstrumentSheetViewModelIncludedPostpaidVisibility(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeInstrumentSheetViewModelIncludedUpiLimitExhaustVisibility(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeInstrumentSheetViewModelMGridVisibility(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeInstrumentSheetViewModelUpiLimitErrorMessage(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeInstrumentSheetViewModelUpiPayOptionVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeUpiPayOption(UpiEncouragementStripBinding upiEncouragementStripBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00af  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:77:0x0108  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        int i10;
        int iSafeUnbox;
        int i11;
        int iSafeUnbox2;
        String str;
        int iSafeUnbox3;
        JQAVH upiLimitErrorMessage;
        JQAVH includedPostpaidVisibility;
        Integer num;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        InstrumentSheetViewModel instrumentSheetViewModel = this.mInstrumentSheetViewModel;
        if ((1709 & j10) != 0) {
            if ((j10 & 1537) != 0) {
                JQAVH includedUpiLimitExhaustVisibility = instrumentSheetViewModel != null ? instrumentSheetViewModel.getIncludedUpiLimitExhaustVisibility() : null;
                updateRegistration(0, includedUpiLimitExhaustVisibility);
                iSafeUnbox2 = VI3TfJlk.safeUnbox(includedUpiLimitExhaustVisibility != null ? (Integer) includedUpiLimitExhaustVisibility.get() : null);
            } else {
                iSafeUnbox2 = 0;
            }
            if ((j10 & 1540) != 0) {
                JQAVH mGridVisibility = instrumentSheetViewModel != null ? instrumentSheetViewModel.getMGridVisibility() : null;
                updateRegistration(2, mGridVisibility);
                iSafeUnbox = VI3TfJlk.safeUnbox(mGridVisibility != null ? (Integer) mGridVisibility.get() : null);
            } else {
                iSafeUnbox = 0;
            }
            if ((j10 & 1544) != 0) {
                ObservableInt upiPayOptionVisibility = instrumentSheetViewModel != null ? instrumentSheetViewModel.getUpiPayOptionVisibility() : null;
                j11 = 1664;
                updateRegistration(3, upiPayOptionVisibility);
                i11 = upiPayOptionVisibility != null ? upiPayOptionVisibility.get() : 0;
                if ((j10 & 1568) != 0) {
                    if (instrumentSheetViewModel != null) {
                        includedPostpaidVisibility = instrumentSheetViewModel.getIncludedPostpaidVisibility();
                    } else {
                        includedPostpaidVisibility = null;
                    }
                    updateRegistration(5, includedPostpaidVisibility);
                    if (includedPostpaidVisibility != null) {
                        num = (Integer) includedPostpaidVisibility.get();
                    } else {
                        num = null;
                    }
                    iSafeUnbox3 = VI3TfJlk.safeUnbox(num);
                } else {
                    iSafeUnbox3 = 0;
                }
                if ((j10 & j11) != 0) {
                    if (instrumentSheetViewModel != null) {
                        upiLimitErrorMessage = instrumentSheetViewModel.getUpiLimitErrorMessage();
                    } else {
                        upiLimitErrorMessage = null;
                    }
                    updateRegistration(7, upiLimitErrorMessage);
                    if (upiLimitErrorMessage != null) {
                        str = (String) upiLimitErrorMessage.get();
                        i10 = iSafeUnbox3;
                    }
                    if ((1540 & j10) != 0) {
                        this.gridPaymentOptionView.setVisibility(iSafeUnbox);
                    }
                    if ((j10 & 1568) != 0) {
                        this.includedPostpaidVisibility.getRoot().setVisibility(i10);
                    }
                    if ((j10 & j11) != 0) {
                        this.includedUpiLimitExhaustLayoutVisibility.setUpiLimitExhaustMessage(str);
                    }
                    if ((j10 & 1537) != 0) {
                        this.includedUpiLimitExhaustLayoutVisibility.getRoot().setVisibility(iSafeUnbox2);
                    }
                    if ((j10 & 1544) != 0) {
                        this.upiPayOption.getRoot().setVisibility(i11);
                    }
                    VI3TfJlk.executeBindingsOn(this.clBankOffersCorousal);
                    VI3TfJlk.executeBindingsOn(this.includedPostpaidVisibility);
                    VI3TfJlk.executeBindingsOn(this.includedUpiLimitExhaustLayoutVisibility);
                    VI3TfJlk.executeBindingsOn(this.upiPayOption);
                }
                i10 = iSafeUnbox3;
            } else {
                j11 = 1664;
            }
            if ((j10 & 1568) != 0) {
                if (instrumentSheetViewModel != null) {
                    includedPostpaidVisibility = instrumentSheetViewModel.getIncludedPostpaidVisibility();
                } else {
                    includedPostpaidVisibility = null;
                }
                updateRegistration(5, includedPostpaidVisibility);
                if (includedPostpaidVisibility != null) {
                    num = (Integer) includedPostpaidVisibility.get();
                } else {
                    num = null;
                }
                iSafeUnbox3 = VI3TfJlk.safeUnbox(num);
            } else {
                iSafeUnbox3 = 0;
            }
            if ((j10 & j11) != 0) {
                if (instrumentSheetViewModel != null) {
                    upiLimitErrorMessage = instrumentSheetViewModel.getUpiLimitErrorMessage();
                } else {
                    upiLimitErrorMessage = null;
                }
                updateRegistration(7, upiLimitErrorMessage);
                if (upiLimitErrorMessage != null) {
                    str = (String) upiLimitErrorMessage.get();
                    i10 = iSafeUnbox3;
                }
                if ((1540 & j10) != 0) {
                    this.gridPaymentOptionView.setVisibility(iSafeUnbox);
                }
                if ((j10 & 1568) != 0) {
                    this.includedPostpaidVisibility.getRoot().setVisibility(i10);
                }
                if ((j10 & j11) != 0) {
                    this.includedUpiLimitExhaustLayoutVisibility.setUpiLimitExhaustMessage(str);
                }
                if ((j10 & 1537) != 0) {
                    this.includedUpiLimitExhaustLayoutVisibility.getRoot().setVisibility(iSafeUnbox2);
                }
                if ((j10 & 1544) != 0) {
                    this.upiPayOption.getRoot().setVisibility(i11);
                }
                VI3TfJlk.executeBindingsOn(this.clBankOffersCorousal);
                VI3TfJlk.executeBindingsOn(this.includedPostpaidVisibility);
                VI3TfJlk.executeBindingsOn(this.includedUpiLimitExhaustLayoutVisibility);
                VI3TfJlk.executeBindingsOn(this.upiPayOption);
            }
            i10 = iSafeUnbox3;
        } else {
            j11 = 1664;
            i10 = 0;
            iSafeUnbox = 0;
            i11 = 0;
            iSafeUnbox2 = 0;
        }
        str = null;
        if ((1540 & j10) != 0) {
            this.gridPaymentOptionView.setVisibility(iSafeUnbox);
        }
        if ((j10 & 1568) != 0) {
            this.includedPostpaidVisibility.getRoot().setVisibility(i10);
        }
        if ((j10 & j11) != 0) {
            this.includedUpiLimitExhaustLayoutVisibility.setUpiLimitExhaustMessage(str);
        }
        if ((j10 & 1537) != 0) {
            this.includedUpiLimitExhaustLayoutVisibility.getRoot().setVisibility(iSafeUnbox2);
        }
        if ((j10 & 1544) != 0) {
            this.upiPayOption.getRoot().setVisibility(i11);
        }
        VI3TfJlk.executeBindingsOn(this.clBankOffersCorousal);
        VI3TfJlk.executeBindingsOn(this.includedPostpaidVisibility);
        VI3TfJlk.executeBindingsOn(this.includedUpiLimitExhaustLayoutVisibility);
        VI3TfJlk.executeBindingsOn(this.upiPayOption);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.clBankOffersCorousal.hasPendingBindings() || this.includedPostpaidVisibility.hasPendingBindings() || this.includedUpiLimitExhaustLayoutVisibility.hasPendingBindings() || this.upiPayOption.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 1024L;
        }
        this.clBankOffersCorousal.invalidateAll();
        this.includedPostpaidVisibility.invalidateAll();
        this.includedUpiLimitExhaustLayoutVisibility.invalidateAll();
        this.upiPayOption.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeInstrumentSheetViewModelIncludedUpiLimitExhaustVisibility((JQAVH) obj, i11);
            case 1:
                return onChangeClBankOffersCorousal((LayoutBankOfferCorousalBinding) obj, i11);
            case 2:
                return onChangeInstrumentSheetViewModelMGridVisibility((JQAVH) obj, i11);
            case 3:
                return onChangeInstrumentSheetViewModelUpiPayOptionVisibility((ObservableInt) obj, i11);
            case 4:
                return onChangeIncludedPostpaidVisibility((PostpaidVisibilityLayoutBinding) obj, i11);
            case 5:
                return onChangeInstrumentSheetViewModelIncludedPostpaidVisibility((JQAVH) obj, i11);
            case 6:
                return onChangeIncludedUpiLimitExhaustLayoutVisibility((UpiLimitExhaustLayoutBinding) obj, i11);
            case 7:
                return onChangeInstrumentSheetViewModelUpiLimitErrorMessage((JQAVH) obj, i11);
            case 8:
                return onChangeUpiPayOption((UpiEncouragementStripBinding) obj, i11);
            default:
                return false;
        }
    }

    @Override // net.one97.paytm.nativesdk.databinding.NativeInstrumentCashierSheetBinding
    public void setInstrumentSheetViewModel(InstrumentSheetViewModel instrumentSheetViewModel) {
        this.mInstrumentSheetViewModel = instrumentSheetViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        notifyPropertyChanged(BR.instrumentSheetViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.clBankOffersCorousal.setLifecycleOwner(rkdvoZ);
        this.includedPostpaidVisibility.setLifecycleOwner(rkdvoZ);
        this.includedUpiLimitExhaustLayoutVisibility.setLifecycleOwner(rkdvoZ);
        this.upiPayOption.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.instrumentSheetViewModel != i10) {
            return false;
        }
        setInstrumentSheetViewModel((InstrumentSheetViewModel) obj);
        return true;
    }

    private NativeInstrumentCashierSheetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 9, (Barrier) objArr[13], (RelativeLayout) objArr[14], (LayoutBankOfferCorousalBinding) objArr[4], (ComposeView) objArr[17], (ComposeView) objArr[9], (DisclaimerMessageView) objArr[11], (LottieAnimationView) objArr[23], (View) objArr[8], (Group) objArr[21], (Group) objArr[12], (GridPaymentOptionView) objArr[2], (PostpaidVisibilityLayoutBinding) objArr[5], (View) objArr[3], (UpiLimitExhaustLayoutBinding) objArr[6], (ImageView) objArr[22], (LinearLayout) objArr[20], (LinearLayout) objArr[18], (LinearLayout) objArr[19], (FrameLayout) objArr[15], (NestedScrollView) objArr[10], (UpiEncouragementStripBinding) objArr[7], (WebView) objArr[16]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.clBankOffersCorousal);
        this.gridPaymentOptionView.setTag(null);
        setContainedBinding(this.includedPostpaidVisibility);
        setContainedBinding(this.includedUpiLimitExhaustLayoutVisibility);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout2;
        constraintLayout2.setTag(null);
        setContainedBinding(this.upiPayOption);
        setRootTag(view);
        invalidateAll();
    }
}
