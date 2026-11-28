package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.common.view.FeesAndDiscountBottomView;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.AllNetBankingListViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NativeSdkNetbankingBankListBindingImpl extends NativeSdkNetbankingBankListBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(20);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"layout_result_not_found"}, new int[]{5}, new int[]{R.layout.layout_result_not_found});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tvSelectBank, 6);
        sparseIntArray.put(R.id.img_cancel, 7);
        sparseIntArray.put(R.id.tnc, 8);
        sparseIntArray.put(R.id.v_search_bar_background, 9);
        sparseIntArray.put(R.id.imgSearch, 10);
        sparseIntArray.put(R.id.searchView, 11);
        sparseIntArray.put(R.id.llChangesAndOfferDetail, 12);
        sparseIntArray.put(R.id.cfAndOfferDetail, 13);
        sparseIntArray.put(R.id.llDebitCreditOptionContainer, 14);
        sparseIntArray.put(R.id.bg2, 15);
        sparseIntArray.put(R.id.tvSelectCreditCard, 16);
        sparseIntArray.put(R.id.tvSelectDebitCard, 17);
        sparseIntArray.put(R.id.tvSelectNBFC, 18);
        sparseIntArray.put(R.id.ProceedPayButton, 19);
    }

    public NativeSdkNetbankingBankListBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 20, sIncludes, sViewsWithIds));
    }

    private boolean onChangeAllNetBankingViewModel(AllNetBankingListViewModel allNetBankingListViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeAllNetBankingViewModelCancelTextVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeAllNetBankingViewModelNetbakingRecyclerVisiblity(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeAllNetBankingViewModelProgressBarVisiblity(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeAllNetBankingViewModelSearchBarVisiblity(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeListEmptyLayoutContainer(LayoutResultNotFoundBinding layoutResultNotFoundBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        int i11;
        int i12;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        AllNetBankingListViewModel allNetBankingListViewModel = this.mAllNetBankingViewModel;
        int i13 = 0;
        if ((123 & j10) != 0) {
            if ((j10 & 73) == 0) {
                i12 = 0;
            } else {
                ObservableInt observableInt3 = allNetBankingListViewModel != null ? allNetBankingListViewModel.searchBarVisiblity : null;
                updateRegistration(0, observableInt3);
                if (observableInt3 != null) {
                    i12 = observableInt3.get();
                } else {
                    i12 = 0;
                }
            }
            if ((j10 & 74) != 0) {
                j11 = 0;
                ObservableInt observableInt4 = allNetBankingListViewModel != null ? allNetBankingListViewModel.netbakingRecyclerVisiblity : null;
                updateRegistration(1, observableInt4);
                if (observableInt4 != null) {
                    i10 = observableInt4.get();
                }
                if ((j10 & 88) != j11) {
                    if (allNetBankingListViewModel != null) {
                        observableInt2 = allNetBankingListViewModel.progressBarVisiblity;
                    } else {
                        observableInt2 = null;
                    }
                    j12 = 104;
                    updateRegistration(4, observableInt2);
                    if (observableInt2 != null) {
                        i11 = observableInt2.get();
                    }
                    if ((j10 & j12) != j11) {
                        if (allNetBankingListViewModel != null) {
                            observableInt = allNetBankingListViewModel.cancelTextVisibility;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(5, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.get();
                        }
                    }
                } else {
                    j12 = 104;
                }
                i11 = 0;
                if ((j10 & j12) != j11) {
                    if (allNetBankingListViewModel != null) {
                        observableInt = allNetBankingListViewModel.cancelTextVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(5, observableInt);
                    if (observableInt != null) {
                        i13 = observableInt.get();
                    }
                }
            } else {
                j11 = 0;
            }
            i10 = 0;
            if ((j10 & 88) != j11) {
                if (allNetBankingListViewModel != null) {
                    observableInt2 = allNetBankingListViewModel.progressBarVisiblity;
                } else {
                    observableInt2 = null;
                }
                j12 = 104;
                updateRegistration(4, observableInt2);
                if (observableInt2 != null) {
                    i11 = observableInt2.get();
                }
                if ((j10 & j12) != j11) {
                    if (allNetBankingListViewModel != null) {
                        observableInt = allNetBankingListViewModel.cancelTextVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(5, observableInt);
                    if (observableInt != null) {
                        i13 = observableInt.get();
                    }
                }
            } else {
                j12 = 104;
            }
            i11 = 0;
            if ((j10 & j12) != j11) {
                if (allNetBankingListViewModel != null) {
                    observableInt = allNetBankingListViewModel.cancelTextVisibility;
                } else {
                    observableInt = null;
                }
                updateRegistration(5, observableInt);
                if (observableInt != null) {
                    i13 = observableInt.get();
                }
            }
        } else {
            j11 = 0;
            j12 = 104;
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        if ((j10 & j12) != j11) {
            this.edtCancel.setVisibility(i13);
        }
        if ((j10 & 88) != j11) {
            this.pbProgress.setVisibility(i11);
        }
        if ((j10 & 74) != j11) {
            this.rvBankList.setVisibility(i10);
        }
        if ((j10 & 73) != j11) {
            this.searchGp.setVisibility(i12);
        }
        VI3TfJlk.executeBindingsOn(this.listEmptyLayoutContainer);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.listEmptyLayoutContainer.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 64L;
        }
        this.listEmptyLayoutContainer.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeAllNetBankingViewModelSearchBarVisiblity((ObservableInt) obj, i11);
        }
        if (i10 == 1) {
            return onChangeAllNetBankingViewModelNetbakingRecyclerVisiblity((ObservableInt) obj, i11);
        }
        if (i10 == 2) {
            return onChangeListEmptyLayoutContainer((LayoutResultNotFoundBinding) obj, i11);
        }
        if (i10 == 3) {
            return onChangeAllNetBankingViewModel((AllNetBankingListViewModel) obj, i11);
        }
        if (i10 == 4) {
            return onChangeAllNetBankingViewModelProgressBarVisiblity((ObservableInt) obj, i11);
        }
        if (i10 != 5) {
            return false;
        }
        return onChangeAllNetBankingViewModelCancelTextVisibility((ObservableInt) obj, i11);
    }

    @Override // net.one97.paytm.nativesdk.databinding.NativeSdkNetbankingBankListBinding
    public void setAllNetBankingViewModel(AllNetBankingListViewModel allNetBankingListViewModel) {
        updateRegistration(3, allNetBankingListViewModel);
        this.mAllNetBankingViewModel = allNetBankingListViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.allNetBankingViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.listEmptyLayoutContainer.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.allNetBankingViewModel != i10) {
            return false;
        }
        setAllNetBankingViewModel((AllNetBankingListViewModel) obj);
        return true;
    }

    private NativeSdkNetbankingBankListBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 6, (InstrumentProceedButton) objArr[19], (View) objArr[15], (FeesAndDiscountBottomView) objArr[13], (ImageView) objArr[2], (ImageView) objArr[7], (ImageView) objArr[10], (LayoutResultNotFoundBinding) objArr[5], (ChargesAndOfferDetailView) objArr[12], (ConstraintLayout) objArr[14], (ProgressBar) objArr[4], (RecyclerView) objArr[3], (Group) objArr[1], (EditText) objArr[11], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[16], (TextView) objArr[17], (TextView) objArr[18], (View) objArr[9]);
        this.mDirtyFlags = -1L;
        this.edtCancel.setTag(null);
        setContainedBinding(this.listEmptyLayoutContainer);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.pbProgress.setTag(null);
        this.rvBankList.setTag(null);
        this.searchGp.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
