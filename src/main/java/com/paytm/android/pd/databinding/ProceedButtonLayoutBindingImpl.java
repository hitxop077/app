package com.paytm.android.pd.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AfGFIA;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.android.ebd.view.Ctz0A;
import com.paytm.android.ebd.viewmodel.EBDViewModel;
import net.one97.paytm.design.v3.components.PaytmButtonV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class ProceedButtonLayoutBindingImpl extends ProceedButtonLayoutBinding implements V3.MY3jR.InterfaceC0208MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback9;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public ProceedButtonLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModelShowLoader(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // V3.MY3jR.InterfaceC0208MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        Ctz0A ctz0A = this.mFragment;
        if (ctz0A != null) {
            ctz0A.o4gzeD();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        EBDViewModel eBDViewModel = this.mViewModel;
        long j11 = 13 & j10;
        boolean zSafeUnbox = false;
        if (j11 != 0) {
            AfGFIA showLoader = eBDViewModel != null ? eBDViewModel.getShowLoader() : null;
            updateLiveDataRegistration(0, showLoader);
            zSafeUnbox = androidx.databinding.VI3TfJlk.safeUnbox(showLoader != null ? (Boolean) showLoader.getValue() : null);
        }
        if (j11 != 0) {
            com.paytm.android.ebd.utils.HicDZW.mTWLV(this.lottieAnimationView, zSafeUnbox);
            com.paytm.android.ebd.utils.HicDZW.wtGiK9b(this.proceedButton, zSafeUnbox);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.viewLoaderBackground, zSafeUnbox);
        }
        if ((j10 & 8) != 0) {
            this.proceedButton.setOnClickListener(this.mCallback9);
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
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeViewModelShowLoader((AfGFIA) obj, i11);
    }

    @Override // com.paytm.android.pd.databinding.ProceedButtonLayoutBinding
    public void setFragment(Ctz0A ctz0A) {
        this.mFragment = ctz0A;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(p760z3.MY3jR.aXYSYCVY);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (p760z3.MY3jR.aXYSYCVY == i10) {
            setFragment((Ctz0A) obj);
            return true;
        }
        if (p760z3.MY3jR.eLbhX59K != i10) {
            return false;
        }
        setViewModel((EBDViewModel) obj);
        return true;
    }

    @Override // com.paytm.android.pd.databinding.ProceedButtonLayoutBinding
    public void setViewModel(EBDViewModel eBDViewModel) {
        this.mViewModel = eBDViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(p760z3.MY3jR.eLbhX59K);
        super.requestRebind();
    }

    private ProceedButtonLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (LottieAnimationView) objArr[3], (PaytmButtonV3) objArr[1], (View) objArr[2]);
        this.mDirtyFlags = -1L;
        this.lottieAnimationView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.proceedButton.setTag(null);
        this.viewLoaderBackground.setTag(null);
        setRootTag(view);
        this.mCallback9 = new V3.MY3jR(this, 1);
        invalidateAll();
    }
}
