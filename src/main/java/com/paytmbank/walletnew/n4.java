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
public class n4 extends m4 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3597A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final SparseIntArray f3598B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final FrameLayout f3599y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f3600z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3598B = sparseIntArray;
        sparseIntArray.put(IN53Wicu.wc_shimmer, 11);
        sparseIntArray.put(IN53Wicu.tv_exc, 12);
        sparseIntArray.put(IN53Wicu.label_walletcard, 13);
        sparseIntArray.put(IN53Wicu.desc_walletcard, 14);
        sparseIntArray.put(IN53Wicu.tv_knowmore, 15);
        sparseIntArray.put(IN53Wicu.btn_activate, 16);
        sparseIntArray.put(IN53Wicu.tv_ip, 17);
        sparseIntArray.put(IN53Wicu.label_walletcard_pending, 18);
        sparseIntArray.put(IN53Wicu.desc_pending, 19);
        sparseIntArray.put(IN53Wicu.tv_wc_error_title, 20);
        sparseIntArray.put(IN53Wicu.tv_wc_error_desc, 21);
        sparseIntArray.put(IN53Wicu.tv_wc_error_msg, 22);
        sparseIntArray.put(IN53Wicu.btn_wc_retry, 23);
    }

    public n4(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 24, f3597A, f3598B));
    }

    public void a(AMWalletCard aMWalletCard) {
        this.f3577x = aMWalletCard;
        synchronized (this) {
            this.f3600z |= 1;
        }
        notifyPropertyChanged(W6mYC.eLbhX59K);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:113:0x016c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0176  */
    /* JADX WARN: Code duplicated, block: B:119:0x017a  */
    /* JADX WARN: Code duplicated, block: B:121:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0180  */
    /* JADX WARN: Code duplicated, block: B:124:0x0185  */
    /* JADX WARN: Code duplicated, block: B:125:0x0188  */
    /* JADX WARN: Code duplicated, block: B:128:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0192  */
    /* JADX WARN: Code duplicated, block: B:131:0x0198  */
    /* JADX WARN: Code duplicated, block: B:133:0x019e  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:145:0x01be  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:156:0x01da  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:163:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:166:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:169:0x0205  */
    /* JADX WARN: Code duplicated, block: B:171:0x0248  */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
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
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        int i14;
        boolean z14;
        float f10;
        long j15;
        boolean z15;
        boolean zIsEmpty;
        long j16;
        int i15;
        long j17;
        float f11;
        long j18;
        int i16;
        int i17;
        boolean z16;
        int i18;
        ConstraintLayout constraintLayout;
        int i19;
        long j19;
        long j20;
        long j21;
        long j22;
        AMWalletCardDetails vdc;
        AQgXmd6m aQgXmd6m;
        String str3;
        synchronized (this) {
            j10 = this.f3600z;
            this.f3600z = 0L;
        }
        AMWalletCard aMWalletCard = this.f3577x;
        long j23 = j10 & 3;
        String name = null;
        int colorFromResource = 0;
        if (j23 != 0) {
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
            boolean z17 = aQgXmd6m == AQgXmd6m.LOADING;
            j12 = 3;
            z10 = aQgXmd6m == AQgXmd6m.FAILED;
            z11 = aQgXmd6m == AQgXmd6m.TEMP_BLOCK;
            j13 = 1024;
            z12 = aQgXmd6m == AQgXmd6m.ISSUED;
            boolean z18 = aQgXmd6m == AQgXmd6m.PENDING;
            z13 = aQgXmd6m == AQgXmd6m.NOT_APPLIED;
            if (j23 != 0) {
                j10 |= z17 ? 128L : 64L;
            }
            if ((j10 & 3) != j11) {
                j10 = z10 ? j10 | 134217728 : j10 | 67108864;
            }
            if ((j10 & 3) != j11) {
                j10 |= z11 ? 33562624L : 16781312L;
            }
            if ((j10 & 3) != j11) {
                j10 |= z12 ? 655360L : 327680L;
            }
            if ((j10 & 3) != j11) {
                j10 |= z18 ? 32768L : 16384L;
            }
            if ((j10 & 3) != j11) {
                j10 |= z13 ? 2684354560L : 1342177280L;
            }
            if (vdc != null) {
                String maskedCardNumber = vdc.getMaskedCardNumber();
                name = vdc.getName();
                str3 = maskedCardNumber;
            } else {
                str3 = null;
            }
            i10 = z17 ? 0 : 8;
            i11 = z11 ? 0 : 8;
            float f12 = z11 ? 0.5f : 1.0f;
            int i20 = z12 ? 0 : 8;
            i12 = z18 ? 0 : 8;
            int i21 = z13 ? 0 : 8;
            z14 = name == null;
            if ((j10 & 3) != j11) {
                j10 = z14 ? j10 | 2048 : j10 | 1024;
            }
            AQgXmd6m aQgXmd6m2 = aQgXmd6m;
            str2 = str3;
            str = name;
            name = aQgXmd6m2;
            i14 = i21;
            f10 = f12;
            i13 = i20;
            j14 = 67108864;
        } else {
            j11 = 0;
            j12 = 3;
            j13 = 1024;
            j14 = 67108864;
            str = null;
            str2 = null;
            i10 = 0;
            z10 = false;
            z11 = false;
            i11 = 0;
            z12 = false;
            i12 = 0;
            z13 = false;
            i13 = 0;
            i14 = 0;
            z14 = false;
            f10 = 0.0f;
        }
        if ((j10 & j14) != j11) {
            j15 = j10;
            if (name == AQgXmd6m.API_FAILED) {
                z15 = true;
            }
            if ((j15 & j13) != j11 || str == null) {
                zIsEmpty = false;
            } else {
                zIsEmpty = str.isEmpty();
            }
            j16 = j15 & j12;
            if (j16 != j11) {
                if (z12) {
                    z11 = true;
                }
                if (z13) {
                    z12 = true;
                }
                if (j16 != j11) {
                    if (z11) {
                        j22 = 32;
                    } else {
                        j22 = 16;
                    }
                    j17 = j15 | j22;
                } else {
                    j17 = j15;
                }
                if ((j17 & j12) != j11) {
                    if (z12) {
                        j21 = 8388608;
                    } else {
                        j21 = 4194304;
                    }
                    j17 |= j21;
                }
                if (z11) {
                    i15 = 0;
                } else {
                    i15 = 8;
                }
                if (z12) {
                    f11 = 1.0f;
                } else {
                    f11 = 0.8f;
                }
            } else {
                i15 = 0;
                j17 = j15;
                f11 = 0.0f;
            }
            j18 = j17 & j12;
            if (j18 != j11) {
                if (z14) {
                    zIsEmpty = true;
                }
                z16 = z10 ? true : z15;
                if (j18 != j11) {
                    if (zIsEmpty) {
                        j20 = 8;
                    } else {
                        j20 = 4;
                    }
                    j17 |= j20;
                }
                if ((j17 & j12) != j11) {
                    if (z16) {
                        j19 = 2097664;
                    } else {
                        j19 = 1048832;
                    }
                    j17 |= j19;
                }
                if (zIsEmpty) {
                    i18 = 8;
                } else {
                    i18 = 0;
                }
                int i22 = z16 ? 0 : 8;
                if (z16) {
                    constraintLayout = this.f3565l;
                    i19 = GOEop.color_7ffff8e1;
                } else {
                    constraintLayout = this.f3565l;
                    i19 = GOEop.white;
                }
                colorFromResource = androidx.databinding.VI3TfJlk.getColorFromResource(constraintLayout, i19);
                i17 = i18;
                i16 = i22;
            } else {
                i16 = 0;
                i17 = 0;
            }
            if ((j17 & j12) != j11) {
                this.f3555b.setVisibility(i11);
                this.f3556c.setVisibility(i13);
                this.f3560g.setVisibility(i14);
                this.f3561h.setVisibility(i15);
                this.f3562i.setVisibility(i12);
                this.f3563j.setVisibility(i16);
                cozkde5.W7Cnq5.aXYSYCVY(this.f3565l, cozkde5.AAnYcst.eszJ2B0a(colorFromResource));
                cozkde5.XbU7b.osx7Pl0E(this.f3568o, str2);
                cozkde5.XbU7b.osx7Pl0E(this.f3570q, str);
                this.f3570q.setVisibility(i17);
                this.f3576w.setVisibility(i10);
                if (androidx.databinding.VI3TfJlk.getBuildSdkInt() >= 11) {
                    this.f3564k.setAlpha(f11);
                    this.f3568o.setAlpha(f10);
                    this.f3570q.setAlpha(f10);
                }
            }
        }
        j15 = j10;
        z15 = false;
        if ((j15 & j13) != j11) {
            zIsEmpty = false;
        } else {
            zIsEmpty = false;
        }
        j16 = j15 & j12;
        if (j16 != j11) {
            if (z12) {
                z11 = true;
            }
            if (z13) {
                z12 = true;
            }
            if (j16 != j11) {
                if (z11) {
                    j22 = 32;
                } else {
                    j22 = 16;
                }
                j17 = j15 | j22;
            } else {
                j17 = j15;
            }
            if ((j17 & j12) != j11) {
                if (z12) {
                    j21 = 8388608;
                } else {
                    j21 = 4194304;
                }
                j17 |= j21;
            }
            if (z11) {
                i15 = 0;
            } else {
                i15 = 8;
            }
            if (z12) {
                f11 = 1.0f;
            } else {
                f11 = 0.8f;
            }
        } else {
            i15 = 0;
            j17 = j15;
            f11 = 0.0f;
        }
        j18 = j17 & j12;
        if (j18 != j11) {
            if (z14) {
                zIsEmpty = true;
            }
            if (z10) {
            }
            if (j18 != j11) {
                if (zIsEmpty) {
                    j20 = 8;
                } else {
                    j20 = 4;
                }
                j17 |= j20;
            }
            if ((j17 & j12) != j11) {
                if (z16) {
                    j19 = 2097664;
                } else {
                    j19 = 1048832;
                }
                j17 |= j19;
            }
            if (zIsEmpty) {
                i18 = 8;
            } else {
                i18 = 0;
            }
            if (z16) {
            }
            if (z16) {
                constraintLayout = this.f3565l;
                i19 = GOEop.color_7ffff8e1;
            } else {
                constraintLayout = this.f3565l;
                i19 = GOEop.white;
            }
            colorFromResource = androidx.databinding.VI3TfJlk.getColorFromResource(constraintLayout, i19);
            i17 = i18;
            i16 = i22;
        } else {
            i16 = 0;
            i17 = 0;
        }
        if ((j17 & j12) != j11) {
            this.f3555b.setVisibility(i11);
            this.f3556c.setVisibility(i13);
            this.f3560g.setVisibility(i14);
            this.f3561h.setVisibility(i15);
            this.f3562i.setVisibility(i12);
            this.f3563j.setVisibility(i16);
            cozkde5.W7Cnq5.aXYSYCVY(this.f3565l, cozkde5.AAnYcst.eszJ2B0a(colorFromResource));
            cozkde5.XbU7b.osx7Pl0E(this.f3568o, str2);
            cozkde5.XbU7b.osx7Pl0E(this.f3570q, str);
            this.f3570q.setVisibility(i17);
            this.f3576w.setVisibility(i10);
            if (androidx.databinding.VI3TfJlk.getBuildSdkInt() >= 11) {
                this.f3564k.setAlpha(f11);
                this.f3568o.setAlpha(f10);
                this.f3570q.setAlpha(f10);
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3600z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3600z = 2L;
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

    public n4(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[16], (TextView) objArr[7], (TextView) objArr[6], (TextView) objArr[23], (TextView) objArr[19], (TextView) objArr[14], (Group) objArr[3], (Group) objArr[8], (Group) objArr[9], (Group) objArr[10], (ImageView) objArr[2], (ConstraintLayout) objArr[1], (TextView) objArr[13], (TextView) objArr[18], (TextView) objArr[5], (TextView) objArr[12], (TextView) objArr[4], (TextView) objArr[17], (TextView) objArr[15], (TextView) objArr[21], (TextView) objArr[22], (TextView) objArr[20], (View) objArr[11]);
        this.f3600z = -1L;
        this.f3555b.setTag(null);
        this.f3556c.setTag(null);
        this.f3560g.setTag(null);
        this.f3561h.setTag(null);
        this.f3562i.setTag(null);
        this.f3563j.setTag(null);
        this.f3564k.setTag(null);
        this.f3565l.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f3599y = frameLayout;
        frameLayout.setTag(null);
        this.f3568o.setTag(null);
        this.f3570q.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
