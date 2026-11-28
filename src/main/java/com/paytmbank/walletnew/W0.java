package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class W0 extends V0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3240c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SparseIntArray f3241d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3243b;

    public W0(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 1, f3240c, f3241d));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f3243b = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3243b != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3243b = 1L;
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

    public W0(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0);
        this.f3243b = -1L;
        View view2 = (View) objArr[0];
        this.f3242a = view2;
        view2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
