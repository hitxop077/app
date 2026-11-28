package com.paytmbank.bankmt;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.bankmt.moneytransfer.customview.BankMtProceedPayment;

/* JADX INFO: renamed from: com.paytmbank.bankmt.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class C2545q extends p {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f1685p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final SparseIntArray f1686q;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f1687o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1686q = sparseIntArray;
        sparseIntArray.put(CWlPQz9u.bankHealthBanner, 1);
        sparseIntArray.put(CWlPQz9u.grabber, 2);
        sparseIntArray.put(CWlPQz9u.accountContainerLayout, 3);
        sparseIntArray.put(CWlPQz9u.transferFrom, 4);
        sparseIntArray.put(CWlPQz9u.accountsRecyclerView, 5);
        sparseIntArray.put(CWlPQz9u.accountContainerLayoutV3, 6);
        sparseIntArray.put(CWlPQz9u.transferFromV3, 7);
        sparseIntArray.put(CWlPQz9u.accountsRecyclerViewV3, 8);
        sparseIntArray.put(CWlPQz9u.barrier_pay_from, 9);
        sparseIntArray.put(CWlPQz9u.bottomLayout, 10);
        sparseIntArray.put(CWlPQz9u.proceed, 11);
        sparseIntArray.put(CWlPQz9u.progress_container, 12);
        sparseIntArray.put(CWlPQz9u.progress, 13);
    }

    public C2545q(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 14, f1685p, f1686q));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f1687o = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f1687o != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f1687o = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2545q(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[6];
        RecyclerView recyclerView = (RecyclerView) objArr[5];
        RecyclerView recyclerView2 = (RecyclerView) objArr[8];
        Object obj = objArr[1];
        super(xbU7b, view, 0, constraintLayout, constraintLayout2, recyclerView, recyclerView2, obj != null ? VI3TfJlk.aXYSYCVY((View) obj) : null, (Barrier) objArr[9], (ConstraintLayout) objArr[10], (ImageView) objArr[2], (BankMtProceedPayment) objArr[11], (LottieAnimationView) objArr[13], (FrameLayout) objArr[12], (ConstraintLayout) objArr[0], (TextView) objArr[4], (TextView) objArr[7]);
        this.f1687o = -1L;
        this.f1682l.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
