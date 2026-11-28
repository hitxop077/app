package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LzHtV {
    public final int aXYSYCVY;
    public int eLbhX59K;
    public final List eszJ2B0a;
    public final androidx.collection.AliKj1I ivfTYNl;
    public final Lazy osx7Pl0E;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return ZIAa4n.eszJ2B0a(m174invokeSAeQiB4());
        }

        /* JADX INFO: renamed from: invoke-SAeQiB4, reason: not valid java name */
        public final androidx.collection.I1KGSb0S m174invokeSAeQiB4() {
            androidx.collection.I1KGSb0S i1KGSb0SF4bPf = Gyx10a.f4bPf(LzHtV.this.aXYSYCVY().size());
            LzHtV lzHtV = LzHtV.this;
            int size = lzHtV.aXYSYCVY().size();
            for (int i10 = 0; i10 < size; i10++) {
                B7egvu b7egvu = (B7egvu) lzHtV.aXYSYCVY().get(i10);
                ZIAa4n.osx7Pl0E(i1KGSb0SF4bPf, Gyx10a.nyeBEo(b7egvu), b7egvu);
            }
            return i1KGSb0SF4bPf;
        }
    }

    public LzHtV(List list, int i10) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = i10;
        if (!(i10 >= 0)) {
            CpUzy.eszJ2B0a("Invalid start index");
        }
        this.zDWsfFRp = new ArrayList();
        androidx.collection.AliKj1I aliKj1I = new androidx.collection.AliKj1I(0, 1, null);
        int size = list.size();
        int iELbhX59K = 0;
        for (int i11 = 0; i11 < size; i11++) {
            B7egvu b7egvu = (B7egvu) this.eszJ2B0a.get(i11);
            aliKj1I.oyaOvpOs(b7egvu.aXYSYCVY(), new FsJiNjAN(i11, iELbhX59K, b7egvu.eLbhX59K()));
            iELbhX59K += b7egvu.eLbhX59K();
        }
        this.ivfTYNl = aliKj1I;
        this.osx7Pl0E = LazyKt.lazy(new MY3jR());
    }

    public final List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int dUI84(B7egvu b7egvu) {
        FsJiNjAN fsJiNjAN = (FsJiNjAN) this.ivfTYNl.eLbhX59K(b7egvu.aXYSYCVY());
        if (fsJiNjAN != null) {
            return fsJiNjAN.aXYSYCVY();
        }
        return -1;
    }

    public final androidx.collection.I1KGSb0S eLbhX59K() {
        return ((ZIAa4n) this.osx7Pl0E.getValue()).oZ7qYn();
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final int ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final boolean oZ7qYn(B7egvu b7egvu) {
        return this.zDWsfFRp.add(b7egvu);
    }

    public final List osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public final void q1ORKN(int i10) {
        this.eLbhX59K = i10;
    }

    public final void qLLw0g(int i10, int i11) {
        char c10;
        long j10;
        char c11;
        long j11;
        char c12 = 7;
        long j12 = -9187201950435737472L;
        if (i10 > i11) {
            androidx.collection.AliKj1I aliKj1I = this.ivfTYNl;
            Object[] objArr = aliKj1I.eLbhX59K;
            long[] jArr = aliKj1I.eszJ2B0a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i12 = 0;
            while (true) {
                long j13 = jArr[i12];
                if ((((~j13) << c12) & j13 & j12) != j12) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j13 & 255) < 128) {
                            c11 = c12;
                            FsJiNjAN fsJiNjAN = (FsJiNjAN) objArr[(i12 << 3) + i14];
                            j11 = j12;
                            int iELbhX59K = fsJiNjAN.eLbhX59K();
                            if (iELbhX59K == i10) {
                                fsJiNjAN.osx7Pl0E(i11);
                            } else if (i11 <= iELbhX59K && iELbhX59K < i10) {
                                fsJiNjAN.osx7Pl0E(iELbhX59K + 1);
                            }
                        } else {
                            c11 = c12;
                            j11 = j12;
                        }
                        j13 >>= 8;
                        i14++;
                        c12 = c11;
                        j12 = j11;
                    }
                    c10 = c12;
                    j10 = j12;
                    if (i13 != 8) {
                        return;
                    }
                } else {
                    c10 = c12;
                    j10 = j12;
                }
                if (i12 == length) {
                    return;
                }
                i12++;
                c12 = c10;
                j12 = j10;
            }
        } else {
            if (i11 <= i10) {
                return;
            }
            androidx.collection.AliKj1I aliKj1I2 = this.ivfTYNl;
            Object[] objArr2 = aliKj1I2.eLbhX59K;
            long[] jArr2 = aliKj1I2.eszJ2B0a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i15 = 0;
            while (true) {
                long j14 = jArr2[i15];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8 - ((~(i15 - length2)) >>> 31);
                    for (int i17 = 0; i17 < i16; i17++) {
                        if ((j14 & 255) < 128) {
                            FsJiNjAN fsJiNjAN2 = (FsJiNjAN) objArr2[(i15 << 3) + i17];
                            int iELbhX59K2 = fsJiNjAN2.eLbhX59K();
                            if (iELbhX59K2 == i10) {
                                fsJiNjAN2.osx7Pl0E(i11);
                            } else if (i10 + 1 <= iELbhX59K2 && iELbhX59K2 < i11) {
                                fsJiNjAN2.osx7Pl0E(iELbhX59K2 - 1);
                            }
                        }
                        j14 >>= 8;
                    }
                    if (i16 != 8) {
                        return;
                    }
                }
                if (i15 == length2) {
                    return;
                } else {
                    i15++;
                }
            }
        }
    }

    public final void rjljd6i(B7egvu b7egvu, int i10) {
        this.ivfTYNl.oyaOvpOs(b7egvu.aXYSYCVY(), new FsJiNjAN(-1, i10, 0));
    }

    public final int uTIfLNK0(B7egvu b7egvu) {
        FsJiNjAN fsJiNjAN = (FsJiNjAN) this.ivfTYNl.eLbhX59K(b7egvu.aXYSYCVY());
        if (fsJiNjAN != null) {
            return fsJiNjAN.eLbhX59K();
        }
        return -1;
    }

    public final boolean uYRSwDm(int i10, int i11) {
        int iAXYSYCVY;
        FsJiNjAN fsJiNjAN = (FsJiNjAN) this.ivfTYNl.eLbhX59K(i10);
        if (fsJiNjAN == null) {
            return false;
        }
        int iAXYSYCVY2 = fsJiNjAN.aXYSYCVY();
        int iEszJ2B0a = i11 - fsJiNjAN.eszJ2B0a();
        fsJiNjAN.zDWsfFRp(i11);
        if (iEszJ2B0a == 0) {
            return true;
        }
        androidx.collection.AliKj1I aliKj1I = this.ivfTYNl;
        Object[] objArr = aliKj1I.eLbhX59K;
        long[] jArr = aliKj1I.eszJ2B0a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i12 = 0;
        while (true) {
            long j10 = jArr[i12];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i12 - length)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((255 & j10) < 128) {
                        FsJiNjAN fsJiNjAN2 = (FsJiNjAN) objArr[(i12 << 3) + i14];
                        if (fsJiNjAN2.aXYSYCVY() >= iAXYSYCVY2 && !Intrinsics.areEqual(fsJiNjAN2, fsJiNjAN) && (iAXYSYCVY = fsJiNjAN2.aXYSYCVY() + iEszJ2B0a) >= 0) {
                            fsJiNjAN2.ivfTYNl(iAXYSYCVY);
                        }
                    }
                    j10 >>= 8;
                }
                if (i13 != 8) {
                    return true;
                }
            }
            if (i12 == length) {
                return true;
            }
            i12++;
        }
    }

    public final int yxejkub(B7egvu b7egvu) {
        FsJiNjAN fsJiNjAN = (FsJiNjAN) this.ivfTYNl.eLbhX59K(b7egvu.aXYSYCVY());
        return fsJiNjAN != null ? fsJiNjAN.eszJ2B0a() : b7egvu.eLbhX59K();
    }

    public final B7egvu zDWsfFRp(int i10, Object obj) {
        return (B7egvu) ZIAa4n.ivfTYNl(eLbhX59K(), obj != null ? new DrXCNOo9(Integer.valueOf(i10), obj) : Integer.valueOf(i10));
    }

    public final void zPJpxWz(int i10, int i11, int i12) {
        char c10;
        long j10;
        char c11;
        long j11;
        char c12 = 7;
        long j12 = -9187201950435737472L;
        if (i10 > i11) {
            androidx.collection.AliKj1I aliKj1I = this.ivfTYNl;
            Object[] objArr = aliKj1I.eLbhX59K;
            long[] jArr = aliKj1I.eszJ2B0a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i13 = 0;
            while (true) {
                long j13 = jArr[i13];
                if ((((~j13) << c12) & j13 & j12) != j12) {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j13 & 255) < 128) {
                            c11 = c12;
                            FsJiNjAN fsJiNjAN = (FsJiNjAN) objArr[(i13 << 3) + i15];
                            j11 = j12;
                            int iAXYSYCVY = fsJiNjAN.aXYSYCVY();
                            if (i10 <= iAXYSYCVY && iAXYSYCVY < i10 + i12) {
                                fsJiNjAN.ivfTYNl((iAXYSYCVY - i10) + i11);
                            } else if (i11 <= iAXYSYCVY && iAXYSYCVY < i10) {
                                fsJiNjAN.ivfTYNl(iAXYSYCVY + i12);
                            }
                        } else {
                            c11 = c12;
                            j11 = j12;
                        }
                        j13 >>= 8;
                        i15++;
                        c12 = c11;
                        j12 = j11;
                    }
                    c10 = c12;
                    j10 = j12;
                    if (i14 != 8) {
                        return;
                    }
                } else {
                    c10 = c12;
                    j10 = j12;
                }
                if (i13 == length) {
                    return;
                }
                i13++;
                c12 = c10;
                j12 = j10;
            }
        } else {
            if (i11 <= i10) {
                return;
            }
            androidx.collection.AliKj1I aliKj1I2 = this.ivfTYNl;
            Object[] objArr2 = aliKj1I2.eLbhX59K;
            long[] jArr2 = aliKj1I2.eszJ2B0a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i16 = 0;
            while (true) {
                long j14 = jArr2[i16];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8 - ((~(i16 - length2)) >>> 31);
                    for (int i18 = 0; i18 < i17; i18++) {
                        if ((j14 & 255) < 128) {
                            FsJiNjAN fsJiNjAN2 = (FsJiNjAN) objArr2[(i16 << 3) + i18];
                            int iAXYSYCVY2 = fsJiNjAN2.aXYSYCVY();
                            if (i10 <= iAXYSYCVY2 && iAXYSYCVY2 < i10 + i12) {
                                fsJiNjAN2.ivfTYNl((iAXYSYCVY2 - i10) + i11);
                            } else if (i10 + 1 <= iAXYSYCVY2 && iAXYSYCVY2 < i11) {
                                fsJiNjAN2.ivfTYNl(iAXYSYCVY2 - i12);
                            }
                        }
                        j14 >>= 8;
                    }
                    if (i17 != 8) {
                        return;
                    }
                }
                if (i16 == length2) {
                    return;
                } else {
                    i16++;
                }
            }
        }
    }
}
