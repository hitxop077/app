package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class p extends o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3640j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final SparseIntArray f3641k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConstraintLayout f3642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3643i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3641k = sparseIntArray;
        sparseIntArray.put(IN53Wicu.imglogo, 1);
        sparseIntArray.put(IN53Wicu.activate_wallet, 2);
        sparseIntArray.put(IN53Wicu.titleView, 3);
        sparseIntArray.put(IN53Wicu.subTitleView, 4);
        sparseIntArray.put(IN53Wicu.linktextView, 5);
        sparseIntArray.put(IN53Wicu.wallet_interop_shadow_overlay, 6);
    }

    public p(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 7, f3640j, f3641k));
    }

    @Override // com.paytmbank.walletnew.o
    public void a(x0 x0Var) {
        this.f3607g = x0Var;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f3643i = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3643i != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3643i = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (W6mYC.eLbhX59K != i10) {
            return false;
        }
        a((x0) obj);
        return true;
    }

    public p(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[2], (ImageView) objArr[1], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[3], (View) objArr[6]);
        this.f3643i = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f3642h = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
