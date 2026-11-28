package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class w9 extends v9 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3748d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f3749e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RelativeLayout f3750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3751c;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3749e = sparseIntArray;
        sparseIntArray.put(IN53Wicu.vp_cvv_help, 1);
    }

    public w9(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 2, f3748d, f3749e));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f3751c = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3751c != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3751c = 1L;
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

    public w9(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ViewPager) objArr[1]);
        this.f3751c = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f3750b = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
