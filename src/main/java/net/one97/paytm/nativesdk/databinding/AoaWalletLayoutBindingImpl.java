package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import cozkde5.MY3jR;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.aoa_wallet.viewmodel.AOAWalletViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class AoaWalletLayoutBindingImpl extends AoaWalletLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private OnClickListenerImpl1 mAoaWalletViewModelAoaWalletClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl mAoaWalletViewModelProceedToPayAndroidViewViewOnClickListener;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    /* JADX INFO: compiled from: Obfuscated */
    public static class OnClickListenerImpl implements View.OnClickListener {
        private AOAWalletViewModel value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.value.proceedToPay(view);
        }

        public OnClickListenerImpl setValue(AOAWalletViewModel aOAWalletViewModel) {
            this.value = aOAWalletViewModel;
            if (aOAWalletViewModel == null) {
                return null;
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class OnClickListenerImpl1 implements View.OnClickListener {
        private AOAWalletViewModel value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.value.aoaWalletClicked(view);
        }

        public OnClickListenerImpl1 setValue(AOAWalletViewModel aOAWalletViewModel) {
            this.value = aOAWalletViewModel;
            if (aOAWalletViewModel == null) {
                return null;
            }
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ivRightArrow, 7);
        sparseIntArray.put(R.id.tv_bank_offer_error, 8);
        sparseIntArray.put(R.id.paysecurely, 9);
    }

    public AoaWalletLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 10, sIncludes, sViewsWithIds));
    }

    private boolean onChangeAoaWalletViewModel(AOAWalletViewModel aOAWalletViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeAoaWalletViewModelAmount(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeAoaWalletViewModelAoaWalletDisplayName(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeAoaWalletViewModelRadioChecked(ObservableBoolean observableBoolean, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeAoaWalletViewModelVpaInputLayoutVisiblity(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d8  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        OnClickListenerImpl1 onClickListenerImpl1;
        boolean z10;
        OnClickListenerImpl onClickListenerImpl;
        int i10;
        String str;
        String str2;
        int i11;
        OnClickListenerImpl value;
        OnClickListenerImpl1 value2;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        AOAWalletViewModel aOAWalletViewModel = this.mAoaWalletViewModel;
        if ((95 & j10) != 0) {
            if ((j10 & 81) == 0) {
                i10 = 0;
            } else {
                ObservableInt observableInt = aOAWalletViewModel != null ? aOAWalletViewModel.vpaInputLayoutVisiblity : null;
                updateRegistration(0, observableInt);
                if (observableInt != null) {
                    i10 = observableInt.get();
                } else {
                    i10 = 0;
                }
            }
            if ((j10 & 80) == 0 || aOAWalletViewModel == null) {
                value = null;
                value2 = null;
            } else {
                OnClickListenerImpl onClickListenerImpl2 = this.mAoaWalletViewModelProceedToPayAndroidViewViewOnClickListener;
                if (onClickListenerImpl2 == null) {
                    onClickListenerImpl2 = new OnClickListenerImpl();
                    this.mAoaWalletViewModelProceedToPayAndroidViewViewOnClickListener = onClickListenerImpl2;
                }
                value = onClickListenerImpl2.setValue(aOAWalletViewModel);
                OnClickListenerImpl1 onClickListenerImpl3 = this.mAoaWalletViewModelAoaWalletClickedAndroidViewViewOnClickListener;
                if (onClickListenerImpl3 == null) {
                    onClickListenerImpl3 = new OnClickListenerImpl1();
                    this.mAoaWalletViewModelAoaWalletClickedAndroidViewViewOnClickListener = onClickListenerImpl3;
                }
                value2 = onClickListenerImpl3.setValue(aOAWalletViewModel);
            }
            j12 = 88;
            if ((j10 & 82) == 0) {
                str2 = null;
            } else {
                JQAVH jqavh = aOAWalletViewModel != null ? aOAWalletViewModel.aoaWalletDisplayName : null;
                updateRegistration(1, jqavh);
                if (jqavh != null) {
                    str2 = (String) jqavh.get();
                } else {
                    str2 = null;
                }
            }
            long j13 = j10 & 84;
            if (j13 != 0) {
                JQAVH jqavh2 = aOAWalletViewModel != null ? aOAWalletViewModel.amount : null;
                j11 = 84;
                updateRegistration(2, jqavh2);
                str = jqavh2 != null ? (String) jqavh2.get() : null;
                boolean z11 = (str != null ? str.length() : 0) > 0;
                if (j13 != 0) {
                    j10 |= z11 ? 256L : 128L;
                }
                if (!z11) {
                    i11 = 8;
                }
                if ((j10 & 88) == 0) {
                    onClickListenerImpl1 = value2;
                    onClickListenerImpl = value;
                    z10 = false;
                } else {
                    if (aOAWalletViewModel != null) {
                        observableBoolean = aOAWalletViewModel.radioChecked;
                    } else {
                        observableBoolean = null;
                    }
                    updateRegistration(3, observableBoolean);
                    if (observableBoolean != null) {
                        OnClickListenerImpl onClickListenerImpl4 = value;
                        z10 = observableBoolean.get();
                        onClickListenerImpl1 = value2;
                        onClickListenerImpl = onClickListenerImpl4;
                    } else {
                        onClickListenerImpl1 = value2;
                        onClickListenerImpl = value;
                        z10 = false;
                    }
                }
            } else {
                j11 = 84;
                str = null;
            }
            i11 = 0;
            if ((j10 & 88) == 0) {
                onClickListenerImpl1 = value2;
                onClickListenerImpl = value;
                z10 = false;
            } else {
                if (aOAWalletViewModel != null) {
                    observableBoolean = aOAWalletViewModel.radioChecked;
                } else {
                    observableBoolean = null;
                }
                updateRegistration(3, observableBoolean);
                if (observableBoolean != null) {
                    OnClickListenerImpl onClickListenerImpl5 = value;
                    z10 = observableBoolean.get();
                    onClickListenerImpl1 = value2;
                    onClickListenerImpl = onClickListenerImpl5;
                } else {
                    onClickListenerImpl1 = value2;
                    onClickListenerImpl = value;
                    z10 = false;
                }
            }
        } else {
            j11 = 84;
            j12 = 88;
            onClickListenerImpl1 = null;
            z10 = false;
            onClickListenerImpl = null;
            i10 = 0;
            str = null;
            str2 = null;
            i11 = 0;
        }
        if ((80 & j10) != 0) {
            this.btnProceed.setOnClickListener(onClickListenerImpl);
            this.cardTextLayout.setOnClickListener(onClickListenerImpl1);
        }
        if ((j10 & j12) != 0) {
            MY3jR.eszJ2B0a(this.radioButton, z10);
        }
        if ((j10 & 81) != 0) {
            this.topLayout.setVisibility(i10);
        }
        if ((j10 & 82) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvCod, str2);
        }
        if ((j10 & j11) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.txtamount, str);
            this.txtamount.setVisibility(i11);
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
            this.mDirtyFlags = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeAoaWalletViewModelVpaInputLayoutVisiblity((ObservableInt) obj, i11);
        }
        if (i10 == 1) {
            return onChangeAoaWalletViewModelAoaWalletDisplayName((JQAVH) obj, i11);
        }
        if (i10 == 2) {
            return onChangeAoaWalletViewModelAmount((JQAVH) obj, i11);
        }
        if (i10 == 3) {
            return onChangeAoaWalletViewModelRadioChecked((ObservableBoolean) obj, i11);
        }
        if (i10 != 4) {
            return false;
        }
        return onChangeAoaWalletViewModel((AOAWalletViewModel) obj, i11);
    }

    @Override // net.one97.paytm.nativesdk.databinding.AoaWalletLayoutBinding
    public void setAoaWalletViewModel(AOAWalletViewModel aOAWalletViewModel) {
        updateRegistration(4, aOAWalletViewModel);
        this.mAoaWalletViewModel = aOAWalletViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.aoaWalletViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.view == i10) {
            setView((View) obj);
            return true;
        }
        if (BR.aoaWalletViewModel != i10) {
            return false;
        }
        setAoaWalletViewModel((AOAWalletViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.AoaWalletLayoutBinding
    public void setView(View view) {
        this.mView = view;
    }

    private AoaWalletLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 5, (RelativeLayout) objArr[6], (RelativeLayout) objArr[1], (ImageView) objArr[7], (TextView) objArr[9], (RadioButton) objArr[2], (RelativeLayout) objArr[5], (TextView) objArr[8], (RoboTextView) objArr[3], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.btnProceed.setTag(null);
        this.cardTextLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        this.radioButton.setTag(null);
        this.topLayout.setTag(null);
        this.tvCod.setTag(null);
        this.txtamount.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
