package com.paytmbank.bankmt;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class O extends N {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f1317h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SparseIntArray f1318i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1319g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1318i = sparseIntArray;
        sparseIntArray.put(CWlPQz9u.credit_card_shimmer, 1);
        sparseIntArray.put(CWlPQz9u.app_iv, 2);
        sparseIntArray.put(CWlPQz9u.app_name_tv, 3);
        sparseIntArray.put(CWlPQz9u.app_name_tv2, 4);
        sparseIntArray.put(CWlPQz9u.app_iv2, 5);
    }

    public O(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 6, f1317h, f1318i));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f1319g = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f1319g != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f1319g = 1L;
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

    public O(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[2], (ImageView) objArr[5], (TextView) objArr[3], (TextView) objArr[4], (ConstraintLayout) objArr[1], (ShimmerFrameLayout) objArr[0]);
        this.f1319g = -1L;
        this.f1316f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
