package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputLayout;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.bank_mandate.viewModel.BankMandateViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankEMandateNewAcBindingImpl extends BankEMandateNewAcBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.cl_main_bank_mandate, 5);
        sparseIntArray.put(R.id.rv_grid_bank_list, 6);
        sparseIntArray.put(R.id.tv_imp_msg_mandate, 7);
        sparseIntArray.put(R.id.view_mandate_form, 8);
        sparseIntArray.put(R.id.iv_bank_mandate_selected_logo, 9);
        sparseIntArray.put(R.id.tv_bank_mandate_selected_bank, 10);
        sparseIntArray.put(R.id.til_enter_bank_ac, 11);
        sparseIntArray.put(R.id.ti_et_bank_ac, 12);
        sparseIntArray.put(R.id.til_enter_ifsc, 13);
        sparseIntArray.put(R.id.ti_et_ifsc, 14);
        sparseIntArray.put(R.id.til_enter_name, 15);
        sparseIntArray.put(R.id.ti_et_name, 16);
        sparseIntArray.put(R.id.cl_account_type_radio, 17);
        sparseIntArray.put(R.id.tv_account_type_title, 18);
        sparseIntArray.put(R.id.rg_account_type, 19);
        sparseIntArray.put(R.id.rb_savings_account_type, 20);
        sparseIntArray.put(R.id.rb_current_account_type, 21);
        sparseIntArray.put(R.id.tv_auth_type_title, 22);
        sparseIntArray.put(R.id.rvAuthModes, 23);
        sparseIntArray.put(R.id.tv_proceed_deduct_info, 24);
    }

    public BankEMandateNewAcBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 25, sIncludes, sViewsWithIds));
    }

    private boolean onChangeBankMandateViewModel(BankMandateViewModel bankMandateViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeBankMandateViewModelClBankMandateBankFormVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeBankMandateViewModelLnrGridBankListVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeBankMandateViewModelLnrProceedMandateVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeBankMandateViewModelTvBankMandateChangeVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        int i11;
        int i12;
        int i13;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        BankMandateViewModel bankMandateViewModel = this.mBankMandateViewModel;
        int i14 = 0;
        if ((63 & j10) != 0) {
            if ((j10 & 35) != 0) {
                ObservableInt observableInt4 = bankMandateViewModel != null ? bankMandateViewModel.lnrGridBankListVisibility : null;
                j11 = 0;
                updateRegistration(1, observableInt4);
                if (observableInt4 != null) {
                    i11 = observableInt4.get();
                }
                if ((j10 & 37) == j11) {
                    i12 = 0;
                } else {
                    if (bankMandateViewModel != null) {
                        observableInt3 = bankMandateViewModel.clBankMandateBankFormVisibility;
                    } else {
                        observableInt3 = null;
                    }
                    updateRegistration(2, observableInt3);
                    if (observableInt3 != null) {
                        i12 = observableInt3.get();
                    } else {
                        i12 = 0;
                    }
                }
                if ((j10 & 41) != j11) {
                    if (bankMandateViewModel != null) {
                        observableInt2 = bankMandateViewModel.lnrProceedMandateVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    j12 = 49;
                    updateRegistration(3, observableInt2);
                    if (observableInt2 != null) {
                        i13 = observableInt2.get();
                    }
                    if ((j10 & j12) != j11) {
                        if (bankMandateViewModel != null) {
                            observableInt = bankMandateViewModel.tvBankMandateChangeVisibility;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(4, observableInt);
                        if (observableInt != null) {
                            i14 = observableInt.get();
                        }
                    }
                    i10 = i14;
                    i14 = i13;
                } else {
                    j12 = 49;
                }
                i13 = 0;
                if ((j10 & j12) != j11) {
                    if (bankMandateViewModel != null) {
                        observableInt = bankMandateViewModel.tvBankMandateChangeVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(4, observableInt);
                    if (observableInt != null) {
                        i14 = observableInt.get();
                    }
                }
                i10 = i14;
                i14 = i13;
            } else {
                j11 = 0;
            }
            i11 = 0;
            if ((j10 & 37) == j11) {
                i12 = 0;
            } else {
                if (bankMandateViewModel != null) {
                    observableInt3 = bankMandateViewModel.clBankMandateBankFormVisibility;
                } else {
                    observableInt3 = null;
                }
                updateRegistration(2, observableInt3);
                if (observableInt3 != null) {
                    i12 = observableInt3.get();
                } else {
                    i12 = 0;
                }
            }
            if ((j10 & 41) != j11) {
                if (bankMandateViewModel != null) {
                    observableInt2 = bankMandateViewModel.lnrProceedMandateVisibility;
                } else {
                    observableInt2 = null;
                }
                j12 = 49;
                updateRegistration(3, observableInt2);
                if (observableInt2 != null) {
                    i13 = observableInt2.get();
                }
                if ((j10 & j12) != j11) {
                    if (bankMandateViewModel != null) {
                        observableInt = bankMandateViewModel.tvBankMandateChangeVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(4, observableInt);
                    if (observableInt != null) {
                        i14 = observableInt.get();
                    }
                }
                i10 = i14;
                i14 = i13;
            } else {
                j12 = 49;
            }
            i13 = 0;
            if ((j10 & j12) != j11) {
                if (bankMandateViewModel != null) {
                    observableInt = bankMandateViewModel.tvBankMandateChangeVisibility;
                } else {
                    observableInt = null;
                }
                updateRegistration(4, observableInt);
                if (observableInt != null) {
                    i14 = observableInt.get();
                }
            }
            i10 = i14;
            i14 = i13;
        } else {
            j11 = 0;
            j12 = 49;
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        if ((j10 & 41) != j11) {
            this.btnProceedMandate.setVisibility(i14);
        }
        if ((j10 & 37) != j11) {
            this.clBankMandateBankForm.setVisibility(i12);
        }
        if ((j10 & 35) != j11) {
            this.clMandateBank.setVisibility(i11);
        }
        if ((j10 & j12) != j11) {
            this.tvBankMandateChange.setVisibility(i10);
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
            this.mDirtyFlags = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeBankMandateViewModel((BankMandateViewModel) obj, i11);
        }
        if (i10 == 1) {
            return onChangeBankMandateViewModelLnrGridBankListVisibility((ObservableInt) obj, i11);
        }
        if (i10 == 2) {
            return onChangeBankMandateViewModelClBankMandateBankFormVisibility((ObservableInt) obj, i11);
        }
        if (i10 == 3) {
            return onChangeBankMandateViewModelLnrProceedMandateVisibility((ObservableInt) obj, i11);
        }
        if (i10 != 4) {
            return false;
        }
        return onChangeBankMandateViewModelTvBankMandateChangeVisibility((ObservableInt) obj, i11);
    }

    @Override // net.one97.paytm.nativesdk.databinding.BankEMandateNewAcBinding
    public void setBankMandateViewModel(BankMandateViewModel bankMandateViewModel) {
        updateRegistration(0, bankMandateViewModel);
        this.mBankMandateViewModel = bankMandateViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.bankMandateViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.bankMandateViewModel != i10) {
            return false;
        }
        setBankMandateViewModel((BankMandateViewModel) obj);
        return true;
    }

    private BankEMandateNewAcBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 5, (Button) objArr[4], (ConstraintLayout) objArr[17], (ConstraintLayout) objArr[2], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[1], (ImageView) objArr[9], (RadioButton) objArr[21], (RadioButton) objArr[20], (RadioGroup) objArr[19], (RecyclerView) objArr[23], (RecyclerView) objArr[6], (AppCompatEditText) objArr[12], (AppCompatEditText) objArr[14], (AppCompatEditText) objArr[16], (TextInputLayout) objArr[11], (TextInputLayout) objArr[13], (TextInputLayout) objArr[15], (TextView) objArr[18], (TextView) objArr[22], (RoboTextView) objArr[3], (RoboTextView) objArr[10], (RoboTextView) objArr[7], (TextView) objArr[24], (View) objArr[8]);
        this.mDirtyFlags = -1L;
        this.btnProceedMandate.setTag(null);
        this.clBankMandateBankForm.setTag(null);
        this.clMandateBank.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvBankMandateChange.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
