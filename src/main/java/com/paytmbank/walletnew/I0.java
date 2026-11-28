package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.paytmbank.walletnew.utilitycommon.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class I0 extends H0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f2434h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SparseIntArray f2435i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2436g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2435i = sparseIntArray;
        sparseIntArray.put(IN53Wicu.icon, 2);
        sparseIntArray.put(IN53Wicu.title, 3);
        sparseIntArray.put(IN53Wicu.description, 4);
        sparseIntArray.put(IN53Wicu.button, 5);
    }

    public I0(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 6, f2434h, f2435i));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f2436g = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f2436g != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f2436g = 1L;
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

    public I0(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[5], (TextView) objArr[4], (ImageView) objArr[2], (TextView) objArr[3], (ShimmerFrameLayout) objArr[1], (ViewFlipper) objArr[0]);
        this.f2436g = -1L;
        this.f2383e.setTag(null);
        this.f2384f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
