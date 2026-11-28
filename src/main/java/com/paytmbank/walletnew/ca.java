package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ca extends ba {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3423t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SparseIntArray f3424u;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f3425s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3424u = sparseIntArray;
        sparseIntArray.put(IN53Wicu.gl_start, 1);
        sparseIntArray.put(IN53Wicu.gl_end, 2);
        sparseIntArray.put(IN53Wicu.gl_top, 3);
        sparseIntArray.put(IN53Wicu.gl_bottom, 4);
        sparseIntArray.put(IN53Wicu.payer_payee_icon_with_text, 5);
        sparseIntArray.put(IN53Wicu.passbook_payer_or_payee_icons_iv, 6);
        sparseIntArray.put(IN53Wicu.passbook_narration_tv, 7);
        sparseIntArray.put(IN53Wicu.passbook_cta_tv, 8);
        sparseIntArray.put(IN53Wicu.passbook_payment_time_tv, 9);
        sparseIntArray.put(IN53Wicu.passbook_barrier_vertical, 10);
        sparseIntArray.put(IN53Wicu.maskViewAmountTv, 11);
        sparseIntArray.put(IN53Wicu.passbook_payment_amount_tv, 12);
        sparseIntArray.put(IN53Wicu.passbook_payment_bank_info_iv_2, 13);
        sparseIntArray.put(IN53Wicu.passbook_payment_bank_info_iv_1, 14);
        sparseIntArray.put(IN53Wicu.passbook_payment_bank_info_tv, 15);
        sparseIntArray.put(IN53Wicu.barrier_horizontal_bottom, 16);
        sparseIntArray.put(IN53Wicu.bottom_border, 17);
    }

    public ca(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 18, f3423t, f3424u));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f3425s = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3425s != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3425s = 1L;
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

    public ca(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Barrier) objArr[16], (View) objArr[17], (Guideline) objArr[4], (Guideline) objArr[2], (Guideline) objArr[1], (Guideline) objArr[3], (AppCompatTextView) objArr[11], (Barrier) objArr[10], (AppCompatTextView) objArr[8], (ConstraintLayout) objArr[0], (AppCompatTextView) objArr[7], (AppCompatImageView) objArr[6], (AppCompatTextView) objArr[12], (AppCompatImageView) objArr[14], (AppCompatImageView) objArr[13], (AppCompatTextView) objArr[15], (AppCompatTextView) objArr[9], (AppCompatTextView) objArr[5]);
        this.f3425s = -1L;
        this.f3414j.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
