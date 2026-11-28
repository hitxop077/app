package com.paytmbank.bankmt;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.bankmt.moneytransfer.customview.BankMtSmoothTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class F extends E implements CPitRVD.MY3jR {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f1102Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final SparseIntArray f1103R;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final FrameLayout f1104I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final View.OnClickListener f1105J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final View.OnClickListener f1106K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final View.OnClickListener f1107L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final View.OnClickListener f1108M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final View.OnClickListener f1109N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final View.OnClickListener f1110O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public long f1111P;

    static {
        androidx.databinding.VI3TfJlk.HicDZW hicDZW = new androidx.databinding.VI3TfJlk.HicDZW(34);
        f1102Q = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"bank_mt_v4_shimmer_layout"}, new int[]{13}, new int[]{BgOcqi.bank_mt_v4_shimmer_layout});
        hicDZW.eszJ2B0a(1, new String[]{"bank_mt_bank_amount_layout", "bank_mt_payment_instrument_layout_v2"}, new int[]{11, 12}, new int[]{BgOcqi.bank_mt_bank_amount_layout, BgOcqi.bank_mt_payment_instrument_layout_v2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1103R = sparseIntArray;
        sparseIntArray.put(CWlPQz9u.bankHealthBanner, 8);
        sparseIntArray.put(CWlPQz9u.fallbackRetryBanner, 9);
        sparseIntArray.put(CWlPQz9u.logo_container, 10);
        sparseIntArray.put(CWlPQz9u.topPaymentCardLayout, 14);
        sparseIntArray.put(CWlPQz9u.receiver_imageView, 15);
        sparseIntArray.put(CWlPQz9u.initials, 16);
        sparseIntArray.put(CWlPQz9u.receiver_name, 17);
        sparseIntArray.put(CWlPQz9u.receiver_banking_name, 18);
        sparseIntArray.put(CWlPQz9u.tv_to, 19);
        sparseIntArray.put(CWlPQz9u.bankImage, 20);
        sparseIntArray.put(CWlPQz9u.receiver_sub_header, 21);
        sparseIntArray.put(CWlPQz9u.barrier_payment_receiver_info, 22);
        sparseIntArray.put(CWlPQz9u.bottom_payment_cards_barrier, 23);
        sparseIntArray.put(CWlPQz9u.receiver_instruments_coordinator, 24);
        sparseIntArray.put(CWlPQz9u.receiver_instruments_container, 25);
        sparseIntArray.put(CWlPQz9u.clickWall, 26);
        sparseIntArray.put(CWlPQz9u.tv_to2, 27);
        sparseIntArray.put(CWlPQz9u.receiver_instruments_recycler_container, 28);
        sparseIntArray.put(CWlPQz9u.receiver_instruments_recycler, 29);
        sparseIntArray.put(CWlPQz9u.guideline_bottom, 30);
        sparseIntArray.put(CWlPQz9u.guideline_start, 31);
        sparseIntArray.put(CWlPQz9u.guideline_end, 32);
        sparseIntArray.put(CWlPQz9u.frame_layout_animation, 33);
    }

    public F(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 34, f1102Q, f1103R));
    }

    @Override // com.paytmbank.bankmt.E
    public void a(PNhZ1c pNhZ1c) {
        this.f1025H = pNhZ1c;
        synchronized (this) {
            this.f1111P |= 8;
        }
        notifyPropertyChanged(Ctz0A.aXYSYCVY);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.f1111P;
            this.f1111P = 0L;
        }
        PNhZ1c pNhZ1c = this.f1025H;
        long j11 = 24 & j10;
        if ((j10 & 16) != 0) {
            this.f1026a.setOnClickListener(this.f1105J);
            this.f1027b.setOnClickListener(this.f1107L);
            this.f1039n.setOnClickListener(this.f1110O);
            this.f1040o.setOnClickListener(this.f1106K);
            this.f1046u.setOnClickListener(this.f1109N);
            this.f1018A.setOnClickListener(this.f1108M);
        }
        if (j11 != 0) {
            this.f1042q.a(pNhZ1c);
            this.f1043r.a(pNhZ1c);
        }
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.f1042q);
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.f1043r);
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.f1021D);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.f1111P != 0) {
                    return true;
                }
                return this.f1042q.hasPendingBindings() || this.f1043r.hasPendingBindings() || this.f1021D.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f1111P = 16L;
        }
        this.f1042q.invalidateAll();
        this.f1043r.invalidateAll();
        this.f1021D.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return a((g0) obj, i11);
        }
        if (i10 == 1) {
            return a((v) obj, i11);
        }
        if (i10 != 2) {
            return false;
        }
        return a((T) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(androidx.lifecycle.RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.f1042q.setLifecycleOwner(rkdvoZ);
        this.f1043r.setLifecycleOwner(rkdvoZ);
        this.f1021D.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (Ctz0A.aXYSYCVY != i10) {
            return false;
        }
        a((PNhZ1c) obj);
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public F(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        ImageView imageView = (ImageView) objArr[7];
        ImageView imageView2 = (ImageView) objArr[2];
        Object obj = objArr[8];
        VI3TfJlk vI3TfJlkAXYSYCVY = obj != null ? VI3TfJlk.aXYSYCVY((View) obj) : null;
        ImageView imageView3 = (ImageView) objArr[20];
        Barrier barrier = (Barrier) objArr[22];
        Barrier barrier2 = (Barrier) objArr[23];
        FrameLayout frameLayout = (FrameLayout) objArr[26];
        Object obj2 = objArr[9];
        LksRT6 lksRT6AXYSYCVY = obj2 != null ? LksRT6.aXYSYCVY((View) obj2) : null;
        FrameLayout frameLayout2 = (FrameLayout) objArr[33];
        Guideline guideline = (Guideline) objArr[30];
        Guideline guideline2 = (Guideline) objArr[32];
        Guideline guideline3 = (Guideline) objArr[31];
        BankMtSmoothTextView bankMtSmoothTextView = (BankMtSmoothTextView) objArr[16];
        ImageView imageView4 = (ImageView) objArr[3];
        ImageView imageView5 = (ImageView) objArr[4];
        Object obj3 = objArr[10];
        super(xbU7b, view, 3, imageView, imageView2, vI3TfJlkAXYSYCVY, imageView3, barrier, barrier2, frameLayout, lksRT6AXYSYCVY, frameLayout2, guideline, guideline2, guideline3, bankMtSmoothTextView, imageView4, imageView5, obj3 != null ? OKFkKs.aXYSYCVY((View) obj3) : null, (v) objArr[11], (T) objArr[12], (TextView) objArr[18], (AppCompatImageView) objArr[15], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[25], (CoordinatorLayout) objArr[24], (RecyclerView) objArr[29], (FrameLayout) objArr[28], (TextView) objArr[17], (TextView) objArr[6], (TextView) objArr[21], (ConstraintLayout) objArr[1], (g0) objArr[13], (ConstraintLayout) objArr[14], (TextView) objArr[19], (TextView) objArr[27]);
        this.f1111P = -1L;
        this.f1026a.setTag(null);
        this.f1027b.setTag(null);
        this.f1039n.setTag(null);
        this.f1040o.setTag(null);
        FrameLayout frameLayout3 = (FrameLayout) objArr[0];
        this.f1104I = frameLayout3;
        frameLayout3.setTag(null);
        setContainedBinding(this.f1042q);
        setContainedBinding(this.f1043r);
        this.f1046u.setTag(null);
        this.f1018A.setTag(null);
        this.f1020C.setTag(null);
        setContainedBinding(this.f1021D);
        setRootTag(view);
        this.f1105J = new CPitRVD(this, 6);
        this.f1106K = new CPitRVD(this, 3);
        this.f1107L = new CPitRVD(this, 1);
        this.f1108M = new CPitRVD(this, 5);
        this.f1109N = new CPitRVD(this, 4);
        this.f1110O = new CPitRVD(this, 2);
        invalidateAll();
    }

    public final boolean a(g0 g0Var, int i10) {
        if (i10 != Ctz0A.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f1111P |= 1;
        }
        return true;
    }

    public final boolean a(v vVar, int i10) {
        if (i10 != Ctz0A.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f1111P |= 2;
        }
        return true;
    }

    public final boolean a(T t10, int i10) {
        if (i10 != Ctz0A.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f1111P |= 4;
        }
        return true;
    }

    @Override // com.paytmbank.bankmt.CPitRVD.MY3jR
    public final void a(int i10, View view) {
        switch (i10) {
            case 1:
                PNhZ1c pNhZ1c = this.f1025H;
                if (pNhZ1c != null) {
                    pNhZ1c.a();
                }
                break;
            case 2:
                PNhZ1c pNhZ1c2 = this.f1025H;
                if (pNhZ1c2 != null) {
                    pNhZ1c2.a(false);
                }
                break;
            case 3:
                PNhZ1c pNhZ1c3 = this.f1025H;
                if (pNhZ1c3 != null) {
                    pNhZ1c3.a(true);
                }
                break;
            case 4:
                PNhZ1c pNhZ1c4 = this.f1025H;
                if (pNhZ1c4 != null) {
                    pNhZ1c4.b();
                }
                break;
            case 5:
                PNhZ1c pNhZ1c5 = this.f1025H;
                if (pNhZ1c5 != null) {
                    pNhZ1c5.b();
                }
                break;
            case 6:
                PNhZ1c pNhZ1c6 = this.f1025H;
                if (pNhZ1c6 != null) {
                    pNhZ1c6.b();
                }
                break;
        }
    }
}
