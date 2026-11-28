package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import cozkde5.MY3jR;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.upi_wallet.viewmodel.UpiWalletViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiWalletLayoutBindingImpl extends UpiWalletLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.upiWalletLayout, 5);
        sparseIntArray.put(R.id.ivBhimUpiIcon, 6);
        sparseIntArray.put(R.id.tvLastUsedTag, 7);
        sparseIntArray.put(R.id.tv_promotion, 8);
        sparseIntArray.put(R.id.txt_bank_info, 9);
        sparseIntArray.put(R.id.llFetchBalance, 10);
        sparseIntArray.put(R.id.tvFetchingBalance, 11);
        sparseIntArray.put(R.id.lavBalanceLoader, 12);
        sparseIntArray.put(R.id.logoContainerUpiWallet, 13);
        sparseIntArray.put(R.id.ivUpiInstrumentIcon, 14);
        sparseIntArray.put(R.id.llChangesAndOfferDetail, 15);
    }

    public UpiWalletLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 16, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModel(UpiWalletViewModel upiWalletViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeViewModelBalanceInformation(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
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

    private boolean onChangeViewModelInsufficientAmountError(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelInsufficientErrorVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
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

    private boolean onChangeViewModelRadioChecked(ObservableBoolean observableBoolean, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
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
    /* JADX WARN: Code duplicated, block: B:65:0x00d1  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        boolean z10;
        String str;
        int i11;
        String str2;
        String str3;
        int i12;
        ObservableBoolean radioChecked;
        JQAVH balanceInformation;
        JQAVH primaryInformation;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        UpiWalletViewModel upiWalletViewModel = this.mViewModel;
        if ((383 & j10) != 0) {
            if ((j10 & 289) == 0) {
                i11 = 0;
            } else {
                ObservableInt balanceVisibility = upiWalletViewModel != null ? upiWalletViewModel.getBalanceVisibility() : null;
                updateRegistration(0, balanceVisibility);
                if (balanceVisibility != null) {
                    i11 = balanceVisibility.get();
                } else {
                    i11 = 0;
                }
            }
            if ((j10 & 290) == 0) {
                i12 = 0;
            } else {
                ObservableInt insufficientErrorVisibility = upiWalletViewModel != null ? upiWalletViewModel.getInsufficientErrorVisibility() : null;
                updateRegistration(1, insufficientErrorVisibility);
                if (insufficientErrorVisibility != null) {
                    i12 = insufficientErrorVisibility.get();
                } else {
                    i12 = 0;
                }
            }
            if ((j10 & 292) != 0) {
                JQAVH insufficientAmountError = upiWalletViewModel != null ? upiWalletViewModel.getInsufficientAmountError() : null;
                j12 = 352;
                updateRegistration(2, insufficientAmountError);
                str = insufficientAmountError != null ? (String) insufficientAmountError.get() : null;
                if ((j10 & 296) == 0) {
                    str2 = null;
                } else {
                    if (upiWalletViewModel != null) {
                        primaryInformation = upiWalletViewModel.getPrimaryInformation();
                    } else {
                        primaryInformation = null;
                    }
                    updateRegistration(3, primaryInformation);
                    if (primaryInformation != null) {
                        str2 = (String) primaryInformation.get();
                    } else {
                        str2 = null;
                    }
                }
                if ((j10 & 304) != 0) {
                    if (upiWalletViewModel != null) {
                        balanceInformation = upiWalletViewModel.getBalanceInformation();
                    } else {
                        balanceInformation = null;
                    }
                    j11 = 304;
                    updateRegistration(4, balanceInformation);
                    str3 = balanceInformation != null ? (String) balanceInformation.get() : null;
                    if ((j10 & j12) == 0) {
                        i10 = i12;
                        z10 = false;
                    } else {
                        if (upiWalletViewModel != null) {
                            radioChecked = upiWalletViewModel.getRadioChecked();
                        } else {
                            radioChecked = null;
                        }
                        updateRegistration(6, radioChecked);
                        if (radioChecked != null) {
                            int i13 = i12;
                            z10 = radioChecked.get();
                            i10 = i13;
                        } else {
                            i10 = i12;
                            z10 = false;
                        }
                    }
                } else {
                    j11 = 304;
                }
                if ((j10 & j12) == 0) {
                    i10 = i12;
                    z10 = false;
                } else {
                    if (upiWalletViewModel != null) {
                        radioChecked = upiWalletViewModel.getRadioChecked();
                    } else {
                        radioChecked = null;
                    }
                    updateRegistration(6, radioChecked);
                    if (radioChecked != null) {
                        int i14 = i12;
                        z10 = radioChecked.get();
                        i10 = i14;
                    } else {
                        i10 = i12;
                        z10 = false;
                    }
                }
            } else {
                j12 = 352;
            }
            if ((j10 & 296) == 0) {
                str2 = null;
            } else {
                if (upiWalletViewModel != null) {
                    primaryInformation = upiWalletViewModel.getPrimaryInformation();
                } else {
                    primaryInformation = null;
                }
                updateRegistration(3, primaryInformation);
                if (primaryInformation != null) {
                    str2 = (String) primaryInformation.get();
                } else {
                    str2 = null;
                }
            }
            if ((j10 & 304) != 0) {
                if (upiWalletViewModel != null) {
                    balanceInformation = upiWalletViewModel.getBalanceInformation();
                } else {
                    balanceInformation = null;
                }
                j11 = 304;
                updateRegistration(4, balanceInformation);
                if (balanceInformation != null) {
                }
                if ((j10 & j12) == 0) {
                    i10 = i12;
                    z10 = false;
                } else {
                    if (upiWalletViewModel != null) {
                        radioChecked = upiWalletViewModel.getRadioChecked();
                    } else {
                        radioChecked = null;
                    }
                    updateRegistration(6, radioChecked);
                    if (radioChecked != null) {
                        int i15 = i12;
                        z10 = radioChecked.get();
                        i10 = i15;
                    } else {
                        i10 = i12;
                        z10 = false;
                    }
                }
            } else {
                j11 = 304;
            }
            if ((j10 & j12) == 0) {
                i10 = i12;
                z10 = false;
            } else {
                if (upiWalletViewModel != null) {
                    radioChecked = upiWalletViewModel.getRadioChecked();
                } else {
                    radioChecked = null;
                }
                updateRegistration(6, radioChecked);
                if (radioChecked != null) {
                    int i16 = i12;
                    z10 = radioChecked.get();
                    i10 = i16;
                } else {
                    i10 = i12;
                    z10 = false;
                }
            }
        } else {
            j11 = 304;
            j12 = 352;
            i10 = 0;
            z10 = false;
            str = null;
            i11 = 0;
            str2 = null;
            str3 = null;
        }
        if ((j10 & j12) != 0) {
            MY3jR.eszJ2B0a(this.rbCheck, z10);
        }
        if ((j10 & 292) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvBalanceError, str);
        }
        if ((j10 & 290) != 0) {
            this.tvBalanceError.setVisibility(i10);
        }
        if ((j10 & j11) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvBalanceInfo, str3);
        }
        if ((j10 & 289) != 0) {
            this.tvBalanceInfo.setVisibility(i11);
        }
        if ((j10 & 296) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.txtPrimaryInfo, str2);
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
                return onChangeViewModelInsufficientErrorVisibility((ObservableInt) obj, i11);
            case 2:
                return onChangeViewModelInsufficientAmountError((JQAVH) obj, i11);
            case 3:
                return onChangeViewModelPrimaryInformation((JQAVH) obj, i11);
            case 4:
                return onChangeViewModelBalanceInformation((JQAVH) obj, i11);
            case 5:
                return onChangeViewModel((UpiWalletViewModel) obj, i11);
            case 6:
                return onChangeViewModelRadioChecked((ObservableBoolean) obj, i11);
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
        setViewModel((UpiWalletViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.UpiWalletLayoutBinding
    public void setView(View view) {
        this.mView = view;
    }

    @Override // net.one97.paytm.nativesdk.databinding.UpiWalletLayoutBinding
    public void setViewModel(UpiWalletViewModel upiWalletViewModel) {
        updateRegistration(5, upiWalletViewModel);
        this.mViewModel = upiWalletViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    private UpiWalletLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 7, (ImageView) objArr[6], (ImageView) objArr[14], (LottieAnimationView) objArr[12], (ChargesAndOfferDetailView) objArr[15], (LinearLayout) objArr[10], (LinearLayout) objArr[0], (FrameLayout) objArr[13], (RadioButton) objArr[1], (RoboTextView) objArr[3], (RoboTextView) objArr[4], (RoboTextView) objArr[11], (TextView) objArr[7], (RoboTextView) objArr[8], (RoboTextView) objArr[9], (RoboTextView) objArr[2], (ConstraintLayout) objArr[5]);
        this.mDirtyFlags = -1L;
        this.llTopLayout.setTag(null);
        this.rbCheck.setTag(null);
        this.tvBalanceError.setTag(null);
        this.tvBalanceInfo.setTag(null);
        this.txtPrimaryInfo.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
