package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import cozkde5.MY3jR;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.common.view.FeesAndDiscountBottomView;
import net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.NetBankingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NativeNetBankingLayoutBindingImpl extends NativeNetBankingLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(19);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"upi_encouragement_strip"}, new int[]{6}, new int[]{R.layout.upi_encouragement_strip});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tv_option_item_primary_info, 7);
        sparseIntArray.put(R.id.tvGeneralPayModeInfo, 8);
        sparseIntArray.put(R.id.iv_option_item_logo, 9);
        sparseIntArray.put(R.id.tv_subtext, 10);
        sparseIntArray.put(R.id.netbanking_header_bottom_barrier, 11);
        sparseIntArray.put(R.id.iv_right_arrow, 12);
        sparseIntArray.put(R.id.rv_bank_list, 13);
        sparseIntArray.put(R.id.rl_view_all_banks, 14);
        sparseIntArray.put(R.id.iv_search_icon, 15);
        sparseIntArray.put(R.id.llChangesAndOfferDetail, 16);
        sparseIntArray.put(R.id.cfAndOfferDetail, 17);
        sparseIntArray.put(R.id.fl_all_list_nb_container, 18);
    }

    public NativeNetBankingLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 19, sIncludes, sViewsWithIds));
    }

    private boolean onChangeNetBankingViewModel(NetBankingViewModel netBankingViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeNetBankingViewModelDowntimeVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeNetBankingViewModelNetBankingBankListVisiblity(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeNetBankingViewModelUpiCheckboxChecked(ObservableBoolean observableBoolean, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeNetBankingViewModelUpiCheckboxLayoutVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeNetBankingViewModelUpiConsentBoxText(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeNetBankingViewModelUpiPayOptionVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeUpiPayOption(UpiEncouragementStripBinding upiEncouragementStripBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bf  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        boolean z10;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        boolean z11;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        JQAVH jqavh;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        NetBankingViewModel netBankingViewModel = this.mNetBankingViewModel;
        if ((703 & j10) != 0) {
            if ((j10 & 515) == 0) {
                i12 = 0;
            } else {
                ObservableInt observableInt3 = netBankingViewModel != null ? netBankingViewModel.downtimeVisibility : null;
                updateRegistration(0, observableInt3);
                if (observableInt3 != null) {
                    i12 = observableInt3.get();
                } else {
                    i12 = 0;
                }
            }
            if ((j10 & 518) == 0) {
                i14 = 0;
            } else {
                ObservableInt observableInt4 = netBankingViewModel != null ? netBankingViewModel.upiPayOptionVisibility : null;
                updateRegistration(2, observableInt4);
                if (observableInt4 != null) {
                    i14 = observableInt4.get();
                } else {
                    i14 = 0;
                }
            }
            if ((j10 & 522) != 0) {
                ObservableBoolean observableBoolean = netBankingViewModel != null ? netBankingViewModel.upiCheckboxChecked : null;
                j12 = 642;
                updateRegistration(3, observableBoolean);
                z11 = observableBoolean != null ? observableBoolean.get() : false;
                if ((j10 & 530) == 0) {
                    str = null;
                } else {
                    if (netBankingViewModel != null) {
                        jqavh = netBankingViewModel.upiConsentBoxText;
                    } else {
                        jqavh = null;
                    }
                    updateRegistration(4, jqavh);
                    if (jqavh != null) {
                        str = (String) jqavh.get();
                    } else {
                        str = null;
                    }
                }
                if ((j10 & 546) != 0) {
                    if (netBankingViewModel != null) {
                        observableInt2 = netBankingViewModel.upiCheckboxLayoutVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    j11 = 546;
                    updateRegistration(5, observableInt2);
                    i13 = observableInt2 != null ? observableInt2.get() : 0;
                    if ((j10 & j12) == 0) {
                        boolean z12 = z11;
                        i11 = i14;
                        z10 = z12;
                        i10 = 0;
                    } else {
                        if (netBankingViewModel != null) {
                            observableInt = netBankingViewModel.netBankingBankListVisiblity;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(7, observableInt);
                        if (observableInt != null) {
                            i10 = observableInt.get();
                            boolean z13 = z11;
                            i11 = i14;
                            z10 = z13;
                        } else {
                            boolean z14 = z11;
                            i11 = i14;
                            z10 = z14;
                            i10 = 0;
                        }
                    }
                } else {
                    j11 = 546;
                }
                if ((j10 & j12) == 0) {
                    boolean z15 = z11;
                    i11 = i14;
                    z10 = z15;
                    i10 = 0;
                } else {
                    if (netBankingViewModel != null) {
                        observableInt = netBankingViewModel.netBankingBankListVisiblity;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(7, observableInt);
                    if (observableInt != null) {
                        i10 = observableInt.get();
                        boolean z16 = z11;
                        i11 = i14;
                        z10 = z16;
                    } else {
                        boolean z17 = z11;
                        i11 = i14;
                        z10 = z17;
                        i10 = 0;
                    }
                }
            } else {
                j12 = 642;
            }
            if ((j10 & 530) == 0) {
                str = null;
            } else {
                if (netBankingViewModel != null) {
                    jqavh = netBankingViewModel.upiConsentBoxText;
                } else {
                    jqavh = null;
                }
                updateRegistration(4, jqavh);
                if (jqavh != null) {
                    str = (String) jqavh.get();
                } else {
                    str = null;
                }
            }
            if ((j10 & 546) != 0) {
                if (netBankingViewModel != null) {
                    observableInt2 = netBankingViewModel.upiCheckboxLayoutVisibility;
                } else {
                    observableInt2 = null;
                }
                j11 = 546;
                updateRegistration(5, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j10 & j12) == 0) {
                    boolean z18 = z11;
                    i11 = i14;
                    z10 = z18;
                    i10 = 0;
                } else {
                    if (netBankingViewModel != null) {
                        observableInt = netBankingViewModel.netBankingBankListVisiblity;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(7, observableInt);
                    if (observableInt != null) {
                        i10 = observableInt.get();
                        boolean z19 = z11;
                        i11 = i14;
                        z10 = z19;
                    } else {
                        boolean z110 = z11;
                        i11 = i14;
                        z10 = z110;
                        i10 = 0;
                    }
                }
            } else {
                j11 = 546;
            }
            if ((j10 & j12) == 0) {
                boolean z111 = z11;
                i11 = i14;
                z10 = z111;
                i10 = 0;
            } else {
                if (netBankingViewModel != null) {
                    observableInt = netBankingViewModel.netBankingBankListVisiblity;
                } else {
                    observableInt = null;
                }
                updateRegistration(7, observableInt);
                if (observableInt != null) {
                    i10 = observableInt.get();
                    boolean z112 = z11;
                    i11 = i14;
                    z10 = z112;
                } else {
                    boolean z113 = z11;
                    i11 = i14;
                    z10 = z113;
                    i10 = 0;
                }
            }
        } else {
            j11 = 546;
            j12 = 642;
            i10 = 0;
            z10 = false;
            i11 = 0;
            i12 = 0;
            str = null;
            i13 = 0;
        }
        if ((j10 & 522) != 0) {
            MY3jR.eszJ2B0a(this.cbUpiCheckbox, z10);
        }
        if ((j10 & j11) != 0) {
            this.llUpiCheckbox.setVisibility(i13);
        }
        if ((j10 & j12) != 0) {
            this.netBankingChildContainer.setVisibility(i10);
        }
        if ((j10 & 515) != 0) {
            this.tvDowntimeMessage.setVisibility(i12);
        }
        if ((j10 & 530) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvUpiCheckbox, str);
        }
        if ((j10 & 518) != 0) {
            this.upiPayOption.getRoot().setVisibility(i11);
        }
        VI3TfJlk.executeBindingsOn(this.upiPayOption);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.upiPayOption.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 512L;
        }
        this.upiPayOption.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeNetBankingViewModelDowntimeVisibility((ObservableInt) obj, i11);
            case 1:
                return onChangeNetBankingViewModel((NetBankingViewModel) obj, i11);
            case 2:
                return onChangeNetBankingViewModelUpiPayOptionVisibility((ObservableInt) obj, i11);
            case 3:
                return onChangeNetBankingViewModelUpiCheckboxChecked((ObservableBoolean) obj, i11);
            case 4:
                return onChangeNetBankingViewModelUpiConsentBoxText((JQAVH) obj, i11);
            case 5:
                return onChangeNetBankingViewModelUpiCheckboxLayoutVisibility((ObservableInt) obj, i11);
            case 6:
                return onChangeUpiPayOption((UpiEncouragementStripBinding) obj, i11);
            case 7:
                return onChangeNetBankingViewModelNetBankingBankListVisiblity((ObservableInt) obj, i11);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.upiPayOption.setLifecycleOwner(rkdvoZ);
    }

    @Override // net.one97.paytm.nativesdk.databinding.NativeNetBankingLayoutBinding
    public void setNetBankingViewModel(NetBankingViewModel netBankingViewModel) {
        updateRegistration(1, netBankingViewModel);
        this.mNetBankingViewModel = netBankingViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.netBankingViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.netBankingViewModel == i10) {
            setNetBankingViewModel((NetBankingViewModel) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((View) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.NativeNetBankingLayoutBinding
    public void setView(View view) {
        this.mView = view;
    }

    private NativeNetBankingLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 8, (CheckBox) objArr[3], (FeesAndDiscountBottomView) objArr[17], (FrameLayout) objArr[18], (ConstraintLayout) objArr[0], (ImageView) objArr[9], (ImageView) objArr[12], (ImageView) objArr[15], (ChargesAndOfferDetailView) objArr[16], (LinearLayout) objArr[2], (ConstraintLayout) objArr[1], (Barrier) objArr[11], (RelativeLayout) objArr[14], (RecyclerView) objArr[13], (TextView) objArr[5], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[10], (TextView) objArr[4], (UpiEncouragementStripBinding) objArr[6]);
        this.mDirtyFlags = -1L;
        this.cbUpiCheckbox.setTag(null);
        this.gridParent.setTag(null);
        this.llUpiCheckbox.setTag(null);
        this.netBankingChildContainer.setTag(null);
        this.tvDowntimeMessage.setTag(null);
        this.tvUpiCheckbox.setTag(null);
        setContainedBinding(this.upiPayOption);
        setRootTag(view);
        invalidateAll();
    }
}
