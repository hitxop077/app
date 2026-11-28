package com.paytmbank.bankmt;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.bankmt.moneytransfer.customview.BankMtShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class h0 extends g0 implements CPitRVD.MY3jR {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f1602x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final SparseIntArray f1603y;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ConstraintLayout f1604u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final View.OnClickListener f1605v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f1606w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1603y = sparseIntArray;
        sparseIntArray.put(CWlPQz9u.dummy_shimmer_receiver_layout, 2);
        sparseIntArray.put(CWlPQz9u.shimmerReceiverContainer, 3);
        sparseIntArray.put(CWlPQz9u.dummy_receiver_imageView, 4);
        sparseIntArray.put(CWlPQz9u.dummy_receiver_name, 5);
        sparseIntArray.put(CWlPQz9u.dummy_receiver_banking_name, 6);
        sparseIntArray.put(CWlPQz9u.dummy_tv_to, 7);
        sparseIntArray.put(CWlPQz9u.dummy_receiver_selected_bank_name, 8);
        sparseIntArray.put(CWlPQz9u.dummy_receiver_selected_bank_logo, 9);
        sparseIntArray.put(CWlPQz9u.dummy_receiver_sub_header, 10);
        sparseIntArray.put(CWlPQz9u.dummy_shimmer_amount, 11);
        sparseIntArray.put(CWlPQz9u.box_one, 12);
        sparseIntArray.put(CWlPQz9u.box_two, 13);
        sparseIntArray.put(CWlPQz9u.dummy_message, 14);
        sparseIntArray.put(CWlPQz9u.box_three, 15);
        sparseIntArray.put(CWlPQz9u.dummy_shimmer_sender_layout, 16);
        sparseIntArray.put(CWlPQz9u.dummy_sender_bank_name, 17);
        sparseIntArray.put(CWlPQz9u.dummy_sender_selected_bank_logo, 18);
        sparseIntArray.put(CWlPQz9u.dummy_btn_pay, 19);
    }

    public h0(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 20, f1602x, f1603y));
    }

    public void a(PNhZ1c pNhZ1c) {
        this.f1565t = pNhZ1c;
        synchronized (this) {
            this.f1606w |= 1;
        }
        notifyPropertyChanged(Ctz0A.aXYSYCVY);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.f1606w;
            this.f1606w = 0L;
        }
        if ((j10 & 2) != 0) {
            this.f1549d.setOnClickListener(this.f1605v);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f1606w != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f1606w = 2L;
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

    public h0(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (View) objArr[12], (TextView) objArr[15], (View) objArr[13], (ImageView) objArr[1], (View) objArr[19], (ConstraintLayout) objArr[14], (View) objArr[6], (View) objArr[4], (View) objArr[5], (View) objArr[9], (View) objArr[8], (View) objArr[10], (View) objArr[17], (View) objArr[18], (BankMtShimmerFrameLayout) objArr[11], (BankMtShimmerFrameLayout) objArr[2], (BankMtShimmerFrameLayout) objArr[16], (TextView) objArr[7], (ConstraintLayout) objArr[3]);
        this.f1606w = -1L;
        this.f1549d.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f1604u = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        this.f1605v = new CPitRVD(this, 1);
        invalidateAll();
    }

    @Override // com.paytmbank.bankmt.CPitRVD.MY3jR
    public final void a(int i10, View view) {
        PNhZ1c pNhZ1c = this.f1565t;
        if (pNhZ1c != null) {
            pNhZ1c.a();
        }
    }
}
