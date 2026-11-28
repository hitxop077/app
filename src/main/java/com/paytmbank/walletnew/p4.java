package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class p4 extends o4 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3652D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final SparseIntArray f3653E;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f3654C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3653E = sparseIntArray;
        sparseIntArray.put(IN53Wicu.wc_shimmer, 12);
        sparseIntArray.put(IN53Wicu.activateCardStatusLayout, 13);
        sparseIntArray.put(IN53Wicu.tv_exc, 14);
        sparseIntArray.put(IN53Wicu.desc_walletcard, 15);
        sparseIntArray.put(IN53Wicu.tv_knowmore, 16);
        sparseIntArray.put(IN53Wicu.btn_activate, 17);
        sparseIntArray.put(IN53Wicu.issuedCardStatusLayout, 18);
        sparseIntArray.put(IN53Wicu.btn_reactivatecard, 19);
        sparseIntArray.put(IN53Wicu.pendingCardStatusLayout, 20);
        sparseIntArray.put(IN53Wicu.tv_ip, 21);
        sparseIntArray.put(IN53Wicu.desc_pending, 22);
        sparseIntArray.put(IN53Wicu.errorCardStatusLayout, 23);
        sparseIntArray.put(IN53Wicu.tv_wc_error_title, 24);
        sparseIntArray.put(IN53Wicu.tv_wc_error_desc, 25);
        sparseIntArray.put(IN53Wicu.btn_wc_retry, 26);
    }

    public p4(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 27, f3652D, f3653E));
    }

    @Override // com.paytmbank.walletnew.o4
    public void a(AMWalletCard aMWalletCard) {
        this.f3613B = aMWalletCard;
        synchronized (this) {
            this.f3654C |= 1;
        }
        notifyPropertyChanged(W6mYC.eLbhX59K);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:167:0x01f3 A[PHI: r2
  0x01f3: PHI (r2v4 long) = (r2v3 long), (r2v17 long) binds: [B:155:0x01d8, B:165:0x01ee] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        String str;
        String str2;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i11;
        boolean z13;
        int i12;
        int i13;
        boolean z14;
        float f10;
        int i14;
        float f11;
        int i15;
        int i16;
        AMWalletCardDetails vdc;
        AQgXmd6m aQgXmd6m;
        String str3;
        synchronized (this) {
            j10 = this.f3654C;
            this.f3654C = 0L;
        }
        AMWalletCard aMWalletCard = this.f3613B;
        long j15 = j10 & 3;
        String name = null;
        if (j15 != 0) {
            if (aMWalletCard != null) {
                AQgXmd6m cardState = aMWalletCard.getCardState();
                vdc = aMWalletCard.getVdc();
                aQgXmd6m = cardState;
                j11 = 0;
            } else {
                j11 = 0;
                vdc = null;
                aQgXmd6m = null;
            }
            boolean z15 = aQgXmd6m == AQgXmd6m.LOADING;
            j12 = 3;
            z10 = aQgXmd6m == AQgXmd6m.FAILED;
            z11 = aQgXmd6m == AQgXmd6m.TEMP_BLOCK;
            j13 = 256;
            z12 = aQgXmd6m == AQgXmd6m.ISSUED;
            boolean z16 = aQgXmd6m == AQgXmd6m.PENDING;
            z13 = aQgXmd6m == AQgXmd6m.NOT_APPLIED;
            if (j15 != 0) {
                j10 |= z15 ? 32L : 16L;
            }
            if ((j10 & 3) != j11) {
                j10 = z10 ? j10 | 8388608 : j10 | 4194304;
            }
            if ((j10 & 3) != j11) {
                j10 |= z11 ? 524288L : 262144L;
            }
            if ((j10 & 3) != j11) {
                j10 |= z12 ? 40960L : 20480L;
            }
            if ((j10 & 3) != j11) {
                j10 |= z16 ? 2048L : 1024L;
            }
            if ((j10 & 3) != j11) {
                j10 |= z13 ? 167772160L : 83886080L;
            }
            if (vdc != null) {
                String maskedCardNumber = vdc.getMaskedCardNumber();
                name = vdc.getName();
                str3 = maskedCardNumber;
            } else {
                str3 = null;
            }
            i10 = z15 ? 0 : 8;
            f10 = z11 ? 0.5f : 1.0f;
            int i17 = z12 ? 0 : 8;
            i11 = z16 ? 0 : 8;
            int i18 = z13 ? 0 : 8;
            z14 = name == null;
            if ((j10 & 3) != j11) {
                j10 = z14 ? j10 | 512 : j10 | 256;
            }
            AQgXmd6m aQgXmd6m2 = aQgXmd6m;
            str2 = str3;
            str = name;
            name = aQgXmd6m2;
            i12 = i17;
            i13 = i18;
            j14 = 4194304;
        } else {
            j11 = 0;
            j12 = 3;
            j13 = 256;
            j14 = 4194304;
            str = null;
            str2 = null;
            i10 = 0;
            z10 = false;
            z11 = false;
            z12 = false;
            i11 = 0;
            z13 = false;
            i12 = 0;
            i13 = 0;
            z14 = false;
            f10 = 0.0f;
        }
        boolean z17 = (j10 & j14) != j11 && name == AQgXmd6m.API_FAILED;
        boolean zIsEmpty = ((j10 & j13) == j11 || str == null) ? false : str.isEmpty();
        long j16 = j10 & j12;
        if (j16 != j11) {
            if (z12) {
                z11 = true;
            }
            if (z13) {
                z12 = true;
            }
            if (j16 != j11) {
                j10 |= z11 ? 8L : 4L;
            }
            if ((j10 & j12) != j11) {
                j10 |= z12 ? 131072L : 65536L;
            }
            i14 = z11 ? 0 : 8;
            f11 = z12 ? 1.0f : 0.8f;
        } else {
            i14 = 0;
            f11 = 0.0f;
        }
        long j17 = j10 & j12;
        if (j17 != j11) {
            if (z14) {
                zIsEmpty = true;
            }
            if (z10) {
                z17 = true;
            }
            if (j17 != j11) {
                j10 = zIsEmpty ? j10 | 2097152 : j10 | 1048576;
            }
            if ((j10 & j12) != j11) {
                j10 |= z17 ? 128L : 64L;
            }
            i15 = z17 ? 0 : 8;
        } else {
            i15 = 0;
            zIsEmpty = false;
        }
        long j18 = j10 & 1048576;
        if (j18 == j11) {
            i16 = 0;
        } else {
            boolean z18 = name != AQgXmd6m.ISSUED;
            if (j18 != j11) {
                j10 |= z18 ? 536870912L : 268435456L;
            }
            if (z18) {
                i16 = 8;
            } else {
                i16 = 0;
            }
        }
        long j19 = j10 & j12;
        if (j19 == j11) {
            i16 = 0;
        } else if (zIsEmpty) {
            i16 = 8;
        }
        if (j19 != j11) {
            this.f3617d.setVisibility(i12);
            this.f3622i.setVisibility(i13);
            this.f3623j.setVisibility(i14);
            this.f3624k.setVisibility(i11);
            this.f3625l.setVisibility(i15);
            this.f3630q.setVisibility(i16);
            cozkde5.XbU7b.osx7Pl0E(this.f3633t, str2);
            cozkde5.XbU7b.osx7Pl0E(this.f3635v, str);
            this.f3635v.setVisibility(i16);
            this.f3612A.setVisibility(i10);
            if (androidx.databinding.VI3TfJlk.getBuildSdkInt() >= 11) {
                this.f3626m.setAlpha(f11);
                this.f3629p.setAlpha(f10);
                this.f3630q.setAlpha(f10);
                this.f3633t.setAlpha(f10);
                this.f3635v.setAlpha(f10);
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3654C != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3654C = 2L;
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
        a((AMWalletCard) obj);
        return true;
    }

    public p4(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[13], (TextView) objArr[17], (TextView) objArr[19], (TextView) objArr[8], (TextView) objArr[26], (TextView) objArr[22], (TextView) objArr[15], (ConstraintLayout) objArr[23], (Group) objArr[3], (Group) objArr[9], (Group) objArr[10], (Group) objArr[11], (ImageView) objArr[2], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[18], (TextView) objArr[6], (TextView) objArr[4], (ConstraintLayout) objArr[20], (FrameLayout) objArr[0], (TextView) objArr[7], (TextView) objArr[14], (TextView) objArr[5], (TextView) objArr[21], (TextView) objArr[16], (TextView) objArr[25], (TextView) objArr[24], (View) objArr[12]);
        this.f3654C = -1L;
        this.f3617d.setTag(null);
        this.f3622i.setTag(null);
        this.f3623j.setTag(null);
        this.f3624k.setTag(null);
        this.f3625l.setTag(null);
        this.f3626m.setTag(null);
        this.f3627n.setTag(null);
        this.f3629p.setTag(null);
        this.f3630q.setTag(null);
        this.f3632s.setTag(null);
        this.f3633t.setTag(null);
        this.f3635v.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
