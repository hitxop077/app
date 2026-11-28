package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class O0 extends N0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f2755h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SparseIntArray f2756i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConstraintLayout f2757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2758g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2756i = sparseIntArray;
        sparseIntArray.put(IN53Wicu.iv_action, 1);
        sparseIntArray.put(IN53Wicu.tv_title, 2);
        sparseIntArray.put(IN53Wicu.tv_description, 3);
        sparseIntArray.put(IN53Wicu.tv_tag, 4);
        sparseIntArray.put(IN53Wicu.border, 5);
    }

    public O0(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 6, f2755h, f2756i));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f2758g = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f2758g != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f2758g = 1L;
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

    public O0(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (View) objArr[5], (ImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[2]);
        this.f2758g = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f2757f = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
