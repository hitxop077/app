package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class k3 extends j3 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3470E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final SparseIntArray f3471F;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ConstraintLayout f3472C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f3473D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3471F = sparseIntArray;
        sparseIntArray.put(IN53Wicu.header_tv, 1);
        sparseIntArray.put(IN53Wicu.close_img, 2);
        sparseIntArray.put(IN53Wicu.auto_add_money_radio, 3);
        sparseIntArray.put(IN53Wicu.automatic_add_title, 4);
        sparseIntArray.put(IN53Wicu.tv_subscription, 5);
        sparseIntArray.put(IN53Wicu.et_min_amount, 6);
        sparseIntArray.put(IN53Wicu.et_min_bottom_line, 7);
        sparseIntArray.put(IN53Wicu.add_money_automatic_sub_desc, 8);
        sparseIntArray.put(IN53Wicu.cashback_tv, 9);
        sparseIntArray.put(IN53Wicu.tv_how_does_it_work, 10);
        sparseIntArray.put(IN53Wicu.cl_how_does_it_work, 11);
        sparseIntArray.put(IN53Wicu.iv_set_automatic_add_money, 12);
        sparseIntArray.put(IN53Wicu.tv_set_automatic_add_money_title, 13);
        sparseIntArray.put(IN53Wicu.tv_set_automatic_add_money_description, 14);
        sparseIntArray.put(IN53Wicu.iv_automatic_renewal, 15);
        sparseIntArray.put(IN53Wicu.tv_automatic_renewal_title, 16);
        sparseIntArray.put(IN53Wicu.tv_automatic_renewal_description, 17);
        sparseIntArray.put(IN53Wicu.iv_pause_or_cancel, 18);
        sparseIntArray.put(IN53Wicu.tv_pause_or_cancel_title, 19);
        sparseIntArray.put(IN53Wicu.tv_pause_or_cancel_description, 20);
        sparseIntArray.put(IN53Wicu.auto_add_money_group, 21);
        sparseIntArray.put(IN53Wicu.horizontal_line, 22);
        sparseIntArray.put(IN53Wicu.add_money_radio, 23);
        sparseIntArray.put(IN53Wicu.add_money_title, 24);
        sparseIntArray.put(IN53Wicu.add_money_desc, 25);
        sparseIntArray.put(IN53Wicu.add_money_group, 26);
        sparseIntArray.put(IN53Wicu.proceed, 27);
    }

    public k3(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 28, f3470E, f3471F));
    }

    @Override // com.paytmbank.walletnew.j3
    public void a(x0 x0Var) {
        this.f3437B = x0Var;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f3473D = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3473D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3473D = 2L;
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

    public k3(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[8], (TextView) objArr[25], (Group) objArr[26], (RadioButton) objArr[23], (TextView) objArr[24], (Group) objArr[21], (RadioButton) objArr[3], (TextView) objArr[4], (TextView) objArr[9], (ConstraintLayout) objArr[11], (ImageView) objArr[2], (Spinner) objArr[6], (View) objArr[7], (TextView) objArr[1], (View) objArr[22], (ImageView) objArr[15], (ImageView) objArr[18], (ImageView) objArr[12], (TextView) objArr[27], (TextView) objArr[17], (TextView) objArr[16], (TextView) objArr[10], (TextView) objArr[20], (TextView) objArr[19], (TextView) objArr[14], (TextView) objArr[13], (AppCompatTextView) objArr[5]);
        this.f3473D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f3472C = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
