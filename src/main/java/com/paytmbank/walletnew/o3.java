package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class o3 extends n3 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3608v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f3609w;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ConstraintLayout f3610t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f3611u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3609w = sparseIntArray;
        sparseIntArray.put(IN53Wicu.head_container_top, 3);
        sparseIntArray.put(IN53Wicu.iv_back_arrow, 4);
        sparseIntArray.put(IN53Wicu.iv_top_paytm_payment_bank_logo, 5);
        sparseIntArray.put(IN53Wicu.top_action_text_container, 6);
        sparseIntArray.put(IN53Wicu.tv_addmoney_top, 7);
        sparseIntArray.put(IN53Wicu.sfWalletLandingRecyclerView, 8);
        sparseIntArray.put(IN53Wicu.sfWalletLandingNoInternetLayout, 9);
        sparseIntArray.put(IN53Wicu.ivNoInternet, 10);
        sparseIntArray.put(IN53Wicu.tvNoInternetTitle, 11);
        sparseIntArray.put(IN53Wicu.tvNoInternetDescription, 12);
        sparseIntArray.put(IN53Wicu.tvNoInternetRetry, 13);
        sparseIntArray.put(IN53Wicu.sfWalletLandingErrorLayout, 14);
        sparseIntArray.put(IN53Wicu.tvErrorTitle, 15);
        sparseIntArray.put(IN53Wicu.tvErrorDescription, 16);
        sparseIntArray.put(IN53Wicu.walletMainLoaderContainer, 17);
        sparseIntArray.put(IN53Wicu.walletMainViewLoader, 18);
    }

    public o3(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 19, f3608v, f3609w));
    }

    @Override // com.paytmbank.walletnew.n3
    public void a(x0 x0Var) {
        this.f3596s = x0Var;
        synchronized (this) {
            this.f3611u |= 2;
        }
        notifyPropertyChanged(W6mYC.eLbhX59K);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.f3611u;
            this.f3611u = 0L;
        }
        x0 x0Var = this.f3596s;
        long j11 = j10 & 7;
        String str = null;
        if (j11 != 0) {
            androidx.lifecycle.AfGFIA afGFIAD1Kf5 = x0Var != null ? x0Var.d1Kf5() : null;
            updateLiveDataRegistration(0, afGFIAD1Kf5);
            if (afGFIAD1Kf5 != null) {
                str = (String) afGFIAD1Kf5.getValue();
            }
        }
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.f3593p, str);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3611u != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3611u = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return a((androidx.lifecycle.AfGFIA) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (W6mYC.eLbhX59K != i10) {
            return false;
        }
        a((x0) obj);
        return true;
    }

    public o3(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[3], (ImageView) objArr[4], (ImageView) objArr[10], (ImageView) objArr[5], (ConstraintLayout) objArr[14], (ConstraintLayout) objArr[9], (RecyclerView) objArr[8], (ViewFlipper) objArr[2], (LinearLayout) objArr[6], (TextView) objArr[7], (TextView) objArr[16], (TextView) objArr[15], (TextView) objArr[12], (TextView) objArr[13], (TextView) objArr[11], (TextView) objArr[1], (RelativeLayout) objArr[17], (LottieAnimationView) objArr[18]);
        this.f3611u = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f3610t = constraintLayout;
        constraintLayout.setTag(null);
        this.f3585h.setTag(null);
        this.f3593p.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(androidx.lifecycle.AfGFIA afGFIA, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f3611u |= 1;
        }
        return true;
    }
}
