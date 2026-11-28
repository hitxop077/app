package com.paytmbank.bankmt;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class B extends A {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f938i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SparseIntArray f939j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConstraintLayout f940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f941h;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f939j = sparseIntArray;
        sparseIntArray.put(CWlPQz9u.iv_warning, 1);
        sparseIntArray.put(CWlPQz9u.cl_info, 2);
        sparseIntArray.put(CWlPQz9u.tv_title, 3);
        sparseIntArray.put(CWlPQz9u.tv_description, 4);
        sparseIntArray.put(CWlPQz9u.tv_note, 5);
        sparseIntArray.put(CWlPQz9u.bv_authorise_pay, 6);
    }

    public B(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 7, f938i, f939j));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f941h = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f941h != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f941h = 1L;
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

    public B(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Button) objArr[6], (ConstraintLayout) objArr[2], (ImageView) objArr[1], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3]);
        this.f941h = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f940g = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
