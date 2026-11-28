package com.paytmbank.bankmt;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class U extends T implements CPitRVD.MY3jR {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f1477P = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final SparseIntArray f1478Q;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final ConstraintLayout f1479I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final FrameLayout f1480J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final View.OnClickListener f1481K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final View.OnClickListener f1482L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final View.OnClickListener f1483M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final View.OnClickListener f1484N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public long f1485O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1478Q = sparseIntArray;
        sparseIntArray.put(CWlPQz9u.wallet_offer_layout, 5);
        sparseIntArray.put(CWlPQz9u.offer_tv, 6);
        sparseIntArray.put(CWlPQz9u.clickable_group, 7);
        sparseIntArray.put(CWlPQz9u.pay_from, 8);
        sparseIntArray.put(CWlPQz9u.sender_bank_logo, 9);
        sparseIntArray.put(CWlPQz9u.sender_bank_name, 10);
        sparseIntArray.put(CWlPQz9u.padded_view, 11);
        sparseIntArray.put(CWlPQz9u.subheader_check_balance_container, 12);
        sparseIntArray.put(CWlPQz9u.sub_heading_tv, 13);
        sparseIntArray.put(CWlPQz9u.check_balance_container, 14);
        sparseIntArray.put(CWlPQz9u.check_balance_tv, 15);
        sparseIntArray.put(CWlPQz9u.check_balance_loader, 16);
        sparseIntArray.put(CWlPQz9u.cb_international_consent, 17);
        sparseIntArray.put(CWlPQz9u.tv_international_tnc, 18);
        sparseIntArray.put(CWlPQz9u.barrier_tnc, 19);
        sparseIntArray.put(CWlPQz9u.pay, 20);
        sparseIntArray.put(CWlPQz9u.progress, 21);
        sparseIntArray.put(CWlPQz9u.group_add_new_bank, 22);
        sparseIntArray.put(CWlPQz9u.group_from_instrument, 23);
        sparseIntArray.put(CWlPQz9u.tv_add_bank_title, 24);
        sparseIntArray.put(CWlPQz9u.tv_add_bank_message, 25);
        sparseIntArray.put(CWlPQz9u.tv_offer, 26);
        sparseIntArray.put(CWlPQz9u.iv_add_bank, 27);
        sparseIntArray.put(CWlPQz9u.add_bank_bottom_empty_space, 28);
        sparseIntArray.put(CWlPQz9u.barrier_pay_button_top, 29);
        sparseIntArray.put(CWlPQz9u.barrier_arrow_top, 30);
        sparseIntArray.put(CWlPQz9u.barrier_arrow_bottom, 31);
        sparseIntArray.put(CWlPQz9u.clickWall, 32);
        sparseIntArray.put(CWlPQz9u.proceed_button_container, 33);
        sparseIntArray.put(CWlPQz9u.proceed, 34);
    }

    public U(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 35, f1477P, f1478Q));
    }

    @Override // com.paytmbank.bankmt.T
    public void a(PNhZ1c pNhZ1c) {
        this.f1447H = pNhZ1c;
        synchronized (this) {
            this.f1485O |= 1;
        }
        notifyPropertyChanged(Ctz0A.aXYSYCVY);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.f1485O;
            this.f1485O = 0L;
        }
        if ((j10 & 2) != 0) {
            this.f1449b.setOnClickListener(this.f1482L);
            this.f1480J.setOnClickListener(this.f1481K);
            this.f1466s.setOnClickListener(this.f1483M);
            this.f1468u.setOnClickListener(this.f1484N);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f1485O != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f1485O = 2L;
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

    public U(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (View) objArr[28], (ImageView) objArr[2], (Barrier) objArr[31], (Barrier) objArr[30], (Barrier) objArr[29], (Barrier) objArr[19], (CheckBox) objArr[17], (FrameLayout) objArr[14], (LottieAnimationView) objArr[16], (TextView) objArr[15], (View) objArr[32], (Group) objArr[7], (Group) objArr[22], (Group) objArr[23], (ImageView) objArr[27], (TextView) objArr[6], (View) objArr[11], (TextView) objArr[20], (FrameLayout) objArr[3], (TextView) objArr[8], (ConstraintLayout) objArr[1], (TextView) objArr[34], (ConstraintLayout) objArr[33], (LottieAnimationView) objArr[21], (ImageView) objArr[9], (TextView) objArr[10], (TextView) objArr[13], (RelativeLayout) objArr[12], (TextView) objArr[25], (TextView) objArr[24], (TextView) objArr[18], (TextView) objArr[26], (ConstraintLayout) objArr[5]);
        this.f1485O = -1L;
        this.f1449b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f1479I = constraintLayout;
        constraintLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[4];
        this.f1480J = frameLayout;
        frameLayout.setTag(null);
        this.f1466s.setTag(null);
        this.f1468u.setTag(null);
        setRootTag(view);
        this.f1481K = new CPitRVD(this, 4);
        this.f1482L = new CPitRVD(this, 2);
        this.f1483M = new CPitRVD(this, 3);
        this.f1484N = new CPitRVD(this, 1);
        invalidateAll();
    }

    @Override // com.paytmbank.bankmt.CPitRVD.MY3jR
    public final void a(int i10, View view) {
        PNhZ1c pNhZ1c;
        if (i10 == 1) {
            PNhZ1c pNhZ1c2 = this.f1447H;
            if (pNhZ1c2 != null) {
                pNhZ1c2.c();
                return;
            }
            return;
        }
        if (i10 == 2) {
            PNhZ1c pNhZ1c3 = this.f1447H;
            if (pNhZ1c3 != null) {
                pNhZ1c3.c();
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 == 4 && (pNhZ1c = this.f1447H) != null) {
                pNhZ1c.e();
                return;
            }
            return;
        }
        PNhZ1c pNhZ1c4 = this.f1447H;
        if (pNhZ1c4 != null) {
            pNhZ1c4.d();
        }
    }
}
