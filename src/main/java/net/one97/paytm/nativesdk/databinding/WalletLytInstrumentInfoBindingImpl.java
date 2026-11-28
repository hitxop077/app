package net.one97.paytm.nativesdk.databinding;

import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.wallet.viewmodel.WalletViewModel;
import net.one97.paytm.nativesdk.widget.BreakLineTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class WalletLytInstrumentInfoBindingImpl extends WalletLytInstrumentInfoBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.cb_wallet_view, 4);
        sparseIntArray.put(R.id.rl_wallet_error, 5);
        sparseIntArray.put(R.id.iv_wallet_icon, 6);
        sparseIntArray.put(R.id.llChangesAndOfferDetail, 7);
        sparseIntArray.put(R.id.tvLimitExhaust, 8);
    }

    public WalletLytInstrumentInfoBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 9, sIncludes, sViewsWithIds));
    }

    private boolean onChangeWalletViewModel(WalletViewModel walletViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeWalletViewModelAvailableVisibilityBalance(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeWalletViewModelIsWalletErrorVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeWalletViewModelMPrimaryInformation(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeWalletViewModelMSecondaryInformation(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeWalletViewModelWalletErrorMsg(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        int i10;
        int i11;
        String str;
        String str2;
        SpannableString spannableString;
        int i12;
        SpannableString spannableString2;
        int i13;
        JQAVH jqavh;
        ObservableInt observableInt;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        WalletViewModel walletViewModel = this.mWalletViewModel;
        if ((191 & j10) != 0) {
            if ((j10 & 145) == 0) {
                str2 = null;
            } else {
                JQAVH jqavh2 = walletViewModel != null ? walletViewModel.mSecondaryInformation : null;
                updateRegistration(0, jqavh2);
                if (jqavh2 != null) {
                    str2 = (String) jqavh2.get();
                } else {
                    str2 = null;
                }
            }
            if ((j10 & 146) == 0) {
                i12 = 0;
            } else {
                ObservableInt observableInt2 = walletViewModel != null ? walletViewModel.isWalletErrorVisibility : null;
                updateRegistration(1, observableInt2);
                if (observableInt2 != null) {
                    i12 = observableInt2.get();
                } else {
                    i12 = 0;
                }
            }
            if ((j10 & 148) != 0) {
                JQAVH jqavh3 = walletViewModel != null ? walletViewModel.walletErrorMsg : null;
                j11 = 176;
                updateRegistration(2, jqavh3);
                spannableString2 = jqavh3 != null ? (SpannableString) jqavh3.get() : null;
                if ((j10 & 152) == 0) {
                    i13 = 0;
                } else {
                    if (walletViewModel != null) {
                        observableInt = walletViewModel.availableVisibilityBalance;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(3, observableInt);
                    if (observableInt != null) {
                        i13 = observableInt.get();
                    } else {
                        i13 = 0;
                    }
                }
                if ((j10 & j11) == 0) {
                    i10 = i12;
                    spannableString = spannableString2;
                    i11 = i13;
                    str = null;
                } else {
                    if (walletViewModel != null) {
                        jqavh = walletViewModel.mPrimaryInformation;
                    } else {
                        jqavh = null;
                    }
                    updateRegistration(5, jqavh);
                    if (jqavh != null) {
                        spannableString = spannableString2;
                        str = (String) jqavh.get();
                        i10 = i12;
                        i11 = i13;
                    } else {
                        i10 = i12;
                        spannableString = spannableString2;
                        i11 = i13;
                        str = null;
                    }
                }
            } else {
                j11 = 176;
            }
            if ((j10 & 152) == 0) {
                i13 = 0;
            } else {
                if (walletViewModel != null) {
                    observableInt = walletViewModel.availableVisibilityBalance;
                } else {
                    observableInt = null;
                }
                updateRegistration(3, observableInt);
                if (observableInt != null) {
                    i13 = observableInt.get();
                } else {
                    i13 = 0;
                }
            }
            if ((j10 & j11) == 0) {
                i10 = i12;
                spannableString = spannableString2;
                i11 = i13;
                str = null;
            } else {
                if (walletViewModel != null) {
                    jqavh = walletViewModel.mPrimaryInformation;
                } else {
                    jqavh = null;
                }
                updateRegistration(5, jqavh);
                if (jqavh != null) {
                    spannableString = spannableString2;
                    str = (String) jqavh.get();
                    i10 = i12;
                    i11 = i13;
                } else {
                    i10 = i12;
                    spannableString = spannableString2;
                    i11 = i13;
                    str = null;
                }
            }
        } else {
            j11 = 176;
            i10 = 0;
            i11 = 0;
            str = null;
            str2 = null;
            spannableString = null;
        }
        if ((j10 & j11) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvPrimaryInfo, str);
        }
        if ((145 & j10) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvSecondaryInfo, str2);
        }
        if ((j10 & 152) != 0) {
            this.tvSecondaryInfo.setVisibility(i11);
        }
        if ((j10 & 148) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvWalletError, spannableString);
        }
        if ((j10 & 146) != 0) {
            this.tvWalletError.setVisibility(i10);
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
            this.mDirtyFlags = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeWalletViewModelMSecondaryInformation((JQAVH) obj, i11);
        }
        if (i10 == 1) {
            return onChangeWalletViewModelIsWalletErrorVisibility((ObservableInt) obj, i11);
        }
        if (i10 == 2) {
            return onChangeWalletViewModelWalletErrorMsg((JQAVH) obj, i11);
        }
        if (i10 == 3) {
            return onChangeWalletViewModelAvailableVisibilityBalance((ObservableInt) obj, i11);
        }
        if (i10 == 4) {
            return onChangeWalletViewModel((WalletViewModel) obj, i11);
        }
        if (i10 != 5) {
            return false;
        }
        return onChangeWalletViewModelMPrimaryInformation((JQAVH) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.view == i10) {
            setView((View) obj);
            return true;
        }
        if (BR.walletViewModel != i10) {
            return false;
        }
        setWalletViewModel((WalletViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.WalletLytInstrumentInfoBinding
    public void setView(View view) {
        this.mView = view;
    }

    @Override // net.one97.paytm.nativesdk.databinding.WalletLytInstrumentInfoBinding
    public void setWalletViewModel(WalletViewModel walletViewModel) {
        updateRegistration(4, walletViewModel);
        this.mWalletViewModel = walletViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.walletViewModel);
        super.requestRebind();
    }

    private WalletLytInstrumentInfoBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 6, (CheckBox) objArr[4], (ConstraintLayout) objArr[0], (ImageView) objArr[6], (ChargesAndOfferDetailView) objArr[7], (RelativeLayout) objArr[5], (TextView) objArr[8], (BreakLineTextView) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.clWalletView.setTag(null);
        this.tvPrimaryInfo.setTag(null);
        this.tvSecondaryInfo.setTag(null);
        this.tvWalletError.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
