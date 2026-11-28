package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.transaction.upiwallet.BankOfferPaytmUpiWalletViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class LayoutBankOfferUpiWalletBindingImpl extends LayoutBankOfferUpiWalletBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final TextView mboundView4;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ivUpiInstrumentIcon, 5);
    }

    public LayoutBankOfferUpiWalletBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModel(BankOfferPaytmUpiWalletViewModel bankOfferPaytmUpiWalletViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeViewModelBalanceInformation(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeViewModelBalanceVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelBankInformation(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeViewModelPrimaryInformation(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeViewModelWalletErrorMsg(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelWalletErrorVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ce  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        String str;
        int i10;
        String str2;
        int i11;
        String str3;
        String str4;
        JQAVH balanceInformation;
        JQAVH bankInformation;
        JQAVH primaryInformation;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        BankOfferPaytmUpiWalletViewModel bankOfferPaytmUpiWalletViewModel = this.mViewModel;
        if ((383 & j10) != 0) {
            if ((j10 & 321) == 0) {
                i11 = 0;
            } else {
                ObservableInt balanceVisibility = bankOfferPaytmUpiWalletViewModel != null ? bankOfferPaytmUpiWalletViewModel.getBalanceVisibility() : null;
                updateRegistration(0, balanceVisibility);
                if (balanceVisibility != null) {
                    i11 = balanceVisibility.get();
                } else {
                    i11 = 0;
                }
            }
            if ((j10 & 322) == 0) {
                i10 = 0;
            } else {
                ObservableInt walletErrorVisibility = bankOfferPaytmUpiWalletViewModel != null ? bankOfferPaytmUpiWalletViewModel.getWalletErrorVisibility() : null;
                updateRegistration(1, walletErrorVisibility);
                if (walletErrorVisibility != null) {
                    i10 = walletErrorVisibility.get();
                } else {
                    i10 = 0;
                }
            }
            if ((j10 & 324) != 0) {
                JQAVH walletErrorMsg = bankOfferPaytmUpiWalletViewModel != null ? bankOfferPaytmUpiWalletViewModel.getWalletErrorMsg() : null;
                j12 = 352;
                updateRegistration(2, walletErrorMsg);
                str2 = walletErrorMsg != null ? (String) walletErrorMsg.get() : null;
                if ((j10 & 328) == 0) {
                    str3 = null;
                } else {
                    if (bankOfferPaytmUpiWalletViewModel != null) {
                        primaryInformation = bankOfferPaytmUpiWalletViewModel.getPrimaryInformation();
                    } else {
                        primaryInformation = null;
                    }
                    updateRegistration(3, primaryInformation);
                    if (primaryInformation != null) {
                        str3 = (String) primaryInformation.get();
                    } else {
                        str3 = null;
                    }
                }
                if ((j10 & 336) != 0) {
                    if (bankOfferPaytmUpiWalletViewModel != null) {
                        bankInformation = bankOfferPaytmUpiWalletViewModel.getBankInformation();
                    } else {
                        bankInformation = null;
                    }
                    j11 = 336;
                    updateRegistration(4, bankInformation);
                    str4 = bankInformation != null ? (String) bankInformation.get() : null;
                    if ((j10 & j12) == 0) {
                        str = null;
                    } else {
                        if (bankOfferPaytmUpiWalletViewModel != null) {
                            balanceInformation = bankOfferPaytmUpiWalletViewModel.getBalanceInformation();
                        } else {
                            balanceInformation = null;
                        }
                        updateRegistration(5, balanceInformation);
                        if (balanceInformation != null) {
                            str = (String) balanceInformation.get();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    j11 = 336;
                }
                if ((j10 & j12) == 0) {
                    str = null;
                } else {
                    if (bankOfferPaytmUpiWalletViewModel != null) {
                        balanceInformation = bankOfferPaytmUpiWalletViewModel.getBalanceInformation();
                    } else {
                        balanceInformation = null;
                    }
                    updateRegistration(5, balanceInformation);
                    if (balanceInformation != null) {
                        str = (String) balanceInformation.get();
                    } else {
                        str = null;
                    }
                }
            } else {
                j12 = 352;
            }
            if ((j10 & 328) == 0) {
                str3 = null;
            } else {
                if (bankOfferPaytmUpiWalletViewModel != null) {
                    primaryInformation = bankOfferPaytmUpiWalletViewModel.getPrimaryInformation();
                } else {
                    primaryInformation = null;
                }
                updateRegistration(3, primaryInformation);
                if (primaryInformation != null) {
                    str3 = (String) primaryInformation.get();
                } else {
                    str3 = null;
                }
            }
            if ((j10 & 336) != 0) {
                if (bankOfferPaytmUpiWalletViewModel != null) {
                    bankInformation = bankOfferPaytmUpiWalletViewModel.getBankInformation();
                } else {
                    bankInformation = null;
                }
                j11 = 336;
                updateRegistration(4, bankInformation);
                if (bankInformation != null) {
                }
                if ((j10 & j12) == 0) {
                    str = null;
                } else {
                    if (bankOfferPaytmUpiWalletViewModel != null) {
                        balanceInformation = bankOfferPaytmUpiWalletViewModel.getBalanceInformation();
                    } else {
                        balanceInformation = null;
                    }
                    updateRegistration(5, balanceInformation);
                    if (balanceInformation != null) {
                        str = (String) balanceInformation.get();
                    } else {
                        str = null;
                    }
                }
            } else {
                j11 = 336;
            }
            if ((j10 & j12) == 0) {
                str = null;
            } else {
                if (bankOfferPaytmUpiWalletViewModel != null) {
                    balanceInformation = bankOfferPaytmUpiWalletViewModel.getBalanceInformation();
                } else {
                    balanceInformation = null;
                }
                updateRegistration(5, balanceInformation);
                if (balanceInformation != null) {
                    str = (String) balanceInformation.get();
                } else {
                    str = null;
                }
            }
        } else {
            j11 = 336;
            j12 = 352;
            str = null;
            i10 = 0;
            str2 = null;
            i11 = 0;
            str3 = null;
            str4 = null;
        }
        if ((j10 & 324) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.mboundView4, str2);
        }
        if ((j10 & 322) != 0) {
            this.mboundView4.setVisibility(i10);
        }
        if ((j10 & j12) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvBalance, str);
        }
        if ((j10 & 321) != 0) {
            this.tvBalance.setVisibility(i11);
        }
        if ((j10 & j11) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvBankInfo, str4);
        }
        if ((j10 & 328) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvPrimaryInfo, str3);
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
            this.mDirtyFlags = 256L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeViewModelBalanceVisibility((ObservableInt) obj, i11);
            case 1:
                return onChangeViewModelWalletErrorVisibility((ObservableInt) obj, i11);
            case 2:
                return onChangeViewModelWalletErrorMsg((JQAVH) obj, i11);
            case 3:
                return onChangeViewModelPrimaryInformation((JQAVH) obj, i11);
            case 4:
                return onChangeViewModelBankInformation((JQAVH) obj, i11);
            case 5:
                return onChangeViewModelBalanceInformation((JQAVH) obj, i11);
            case 6:
                return onChangeViewModel((BankOfferPaytmUpiWalletViewModel) obj, i11);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.view == i10) {
            setView((View) obj);
            return true;
        }
        if (BR.viewModel != i10) {
            return false;
        }
        setViewModel((BankOfferPaytmUpiWalletViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.LayoutBankOfferUpiWalletBinding
    public void setView(View view) {
        this.mView = view;
    }

    @Override // net.one97.paytm.nativesdk.databinding.LayoutBankOfferUpiWalletBinding
    public void setViewModel(BankOfferPaytmUpiWalletViewModel bankOfferPaytmUpiWalletViewModel) {
        updateRegistration(6, bankOfferPaytmUpiWalletViewModel);
        this.mViewModel = bankOfferPaytmUpiWalletViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    private LayoutBankOfferUpiWalletBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 7, (ImageView) objArr[5], (TextView) objArr[3], (RoboTextView) objArr[2], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[4];
        this.mboundView4 = textView;
        textView.setTag(null);
        this.tvBalance.setTag(null);
        this.tvBankInfo.setTag(null);
        this.tvPrimaryInfo.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
