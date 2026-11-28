package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class k4 extends j4 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3474h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SparseIntArray f3475i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3476g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3475i = sparseIntArray;
        sparseIntArray.put(IN53Wicu.nested_scrollView, 2);
        sparseIntArray.put(IN53Wicu.tv_select_pay_options, 3);
        sparseIntArray.put(IN53Wicu.layout_cards, 4);
    }

    public k4(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 5, f3474h, f3475i));
    }

    public void a(x0 x0Var) {
        this.f3469f = x0Var;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f3476g = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3476g != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3476g = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (W6mYC.oZ7qYn != i10) {
            return false;
        }
        a((x0) obj);
        return true;
    }

    public k4(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (RelativeLayout) objArr[1], (LinearLayout) objArr[4], (RelativeLayout) objArr[0], (ScrollView) objArr[2], (TextView) objArr[3]);
        this.f3476g = -1L;
        this.f3464a.setTag(null);
        this.f3466c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
