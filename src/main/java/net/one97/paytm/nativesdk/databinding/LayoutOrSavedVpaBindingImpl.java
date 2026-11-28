package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.JQAVH;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceView;
import net.one97.paytm.nativesdk.orflow.transaction.savedvpa.BankOfferCommonPaymodeViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class LayoutOrSavedVpaBindingImpl extends LayoutOrSavedVpaBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.llLogoHolder, 3);
        sparseIntArray.put(R.id.icUpiCCLogo, 4);
        sparseIntArray.put(R.id.ivBankLogo, 5);
        sparseIntArray.put(R.id.tvBankNameUpi, 6);
        sparseIntArray.put(R.id.upiBalanceInfoView, 7);
    }

    public LayoutOrSavedVpaBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModel(BankOfferCommonPaymodeViewModel bankOfferCommonPaymodeViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelSavedVpaTitle(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelUpiVisibility(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        BankOfferCommonPaymodeViewModel bankOfferCommonPaymodeViewModel = this.mViewModel;
        int iSafeUnbox = 0;
        String str2 = null;
        if ((23 & j10) != 0) {
            if ((j10 & 21) == 0) {
                str = null;
            } else {
                JQAVH savedVpaTitle = bankOfferCommonPaymodeViewModel != null ? bankOfferCommonPaymodeViewModel.getSavedVpaTitle() : null;
                updateRegistration(0, savedVpaTitle);
                if (savedVpaTitle != null) {
                    str = (String) savedVpaTitle.get();
                } else {
                    str = null;
                }
            }
            if ((j10 & 22) != 0) {
                JQAVH upiVisibility = bankOfferCommonPaymodeViewModel != null ? bankOfferCommonPaymodeViewModel.getUpiVisibility() : null;
                updateRegistration(1, upiVisibility);
                iSafeUnbox = VI3TfJlk.safeUnbox(upiVisibility != null ? (Integer) upiVisibility.get() : null);
            }
            str2 = str;
        }
        if ((j10 & 22) != 0) {
            this.ivUpiLogo.setVisibility(iSafeUnbox);
        }
        if ((j10 & 21) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvSavedCardTitle, str2);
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
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeViewModelSavedVpaTitle((JQAVH) obj, i11);
        }
        if (i10 == 1) {
            return onChangeViewModelUpiVisibility((JQAVH) obj, i11);
        }
        if (i10 != 2) {
            return false;
        }
        return onChangeViewModel((BankOfferCommonPaymodeViewModel) obj, i11);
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
        setViewModel((BankOfferCommonPaymodeViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.LayoutOrSavedVpaBinding
    public void setView(View view) {
        this.mView = view;
    }

    @Override // net.one97.paytm.nativesdk.databinding.LayoutOrSavedVpaBinding
    public void setViewModel(BankOfferCommonPaymodeViewModel bankOfferCommonPaymodeViewModel) {
        updateRegistration(2, bankOfferCommonPaymodeViewModel);
        this.mViewModel = bankOfferCommonPaymodeViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    private LayoutOrSavedVpaBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 3, (ImageView) objArr[4], (ImageView) objArr[5], (ImageView) objArr[2], (LinearLayout) objArr[3], (TextView) objArr[6], (TextView) objArr[1], (UpiBalanceView) objArr[7]);
        this.mDirtyFlags = -1L;
        this.ivUpiLogo.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvSavedCardTitle.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
