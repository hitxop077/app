package com.paytmbank.bankmt;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.paytmbank.bankmt.moneytransfer.customview.BankMtCommentsEditText;
import com.paytmbank.bankmt.moneytransfer.customview.BankMtSmoothTextView;
import com.paytmbank.bankmt.moneytransfer.utils.BankMtCustomAmountTextInputEditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class w extends v {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f1714B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final SparseIntArray f1715C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f1716A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1715C = sparseIntArray;
        sparseIntArray.put(CWlPQz9u.amount_container, 1);
        sparseIntArray.put(CWlPQz9u.beneficiary_info_header, 2);
        sparseIntArray.put(CWlPQz9u.expire_container, 3);
        sparseIntArray.put(CWlPQz9u.security_info_header, 4);
        sparseIntArray.put(CWlPQz9u.ic_security_arrow, 5);
        sparseIntArray.put(CWlPQz9u.empty_view, 6);
        sparseIntArray.put(CWlPQz9u.empty_view_international, 7);
        sparseIntArray.put(CWlPQz9u.amount_et_hitbox, 8);
        sparseIntArray.put(CWlPQz9u.paying_text, 9);
        sparseIntArray.put(CWlPQz9u.rupee_prefix_tv, 10);
        sparseIntArray.put(CWlPQz9u.amount_et, 11);
        sparseIntArray.put(CWlPQz9u.amount_error_tv, 12);
        sparseIntArray.put(CWlPQz9u.message_payee_title, 13);
        sparseIntArray.put(CWlPQz9u.message_edittext, 14);
        sparseIntArray.put(CWlPQz9u.group_national_et, 15);
        sparseIntArray.put(CWlPQz9u.group_international_et, 16);
        sparseIntArray.put(CWlPQz9u.international_currency_tv, 17);
        sparseIntArray.put(CWlPQz9u.international_amount_et_hitbox, 18);
        sparseIntArray.put(CWlPQz9u.international_amount_et, 19);
        sparseIntArray.put(CWlPQz9u.international_to_inr_tv, 20);
        sparseIntArray.put(CWlPQz9u.barrier_error_tv, 21);
        sparseIntArray.put(CWlPQz9u.security_info_msg, 22);
        sparseIntArray.put(CWlPQz9u.security_view, 23);
        sparseIntArray.put(CWlPQz9u.security_block_request, 24);
    }

    public w(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 25, f1714B, f1715C));
    }

    @Override // com.paytmbank.bankmt.v
    public void a(PNhZ1c pNhZ1c) {
        this.f1713z = pNhZ1c;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f1716A = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f1716A != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f1716A = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (Ctz0A.aXYSYCVY != i10) {
            return false;
        }
        a((PNhZ1c) obj);
        return true;
    }

    public w(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[1], (TextView) objArr[12], (BankMtCustomAmountTextInputEditText) objArr[11], (View) objArr[8], (NestedScrollView) objArr[0], (Barrier) objArr[21], (TextView) objArr[2], (View) objArr[6], (View) objArr[7], (FrameLayout) objArr[3], (Group) objArr[16], (Group) objArr[15], (ImageView) objArr[5], (BankMtCustomAmountTextInputEditText) objArr[19], (View) objArr[18], (TextView) objArr[17], (TextView) objArr[20], (BankMtCommentsEditText) objArr[14], (BankMtSmoothTextView) objArr[13], (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[24], (TextView) objArr[4], (TextView) objArr[22], (View) objArr[23]);
        this.f1716A = -1L;
        this.f1692e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
