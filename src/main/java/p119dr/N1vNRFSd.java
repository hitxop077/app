package p119dr;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p090cr.GU39Hcg;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd {
    public static final GU39Hcg aXYSYCVY;
    public static final GU39Hcg eLbhX59K;
    public static final GU39Hcg eszJ2B0a;
    public static final GU39Hcg ivfTYNl;
    public static final GU39Hcg zDWsfFRp;

    static {
        GU39Hcg.MY3jR mY3jR = GU39Hcg.Companion;
        eszJ2B0a = mY3jR.zDWsfFRp("/");
        aXYSYCVY = mY3jR.zDWsfFRp("\\");
        eLbhX59K = mY3jR.zDWsfFRp("/\\");
        zDWsfFRp = mY3jR.zDWsfFRp(".");
        ivfTYNl = mY3jR.zDWsfFRp("..");
    }

    public static final GU39Hcg jAM6dcNA(byte b10) {
        if (b10 == 47) {
            return eszJ2B0a;
        }
        if (b10 == 92) {
            return aXYSYCVY;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b10));
    }

    public static final boolean mTWLV(p090cr.N1vNRFSd n1vNRFSd, GU39Hcg gU39Hcg) {
        if (!Intrinsics.areEqual(gU39Hcg, aXYSYCVY) || n1vNRFSd.size() < 2 || n1vNRFSd.uYRSwDm(1L) != 58) {
            return false;
        }
        char cUYRSwDm = (char) n1vNRFSd.uYRSwDm(0L);
        if ('a' > cUYRSwDm || cUYRSwDm >= '{') {
            return 'A' <= cUYRSwDm && cUYRSwDm < '[';
        }
        return true;
    }

    public static final int q1ORKN(UjGBKKw ujGBKKw) {
        int iLastIndexOf$default = GU39Hcg.lastIndexOf$default(ujGBKKw.osx7Pl0E(), eszJ2B0a, 0, 2, (Object) null);
        return iLastIndexOf$default != -1 ? iLastIndexOf$default : GU39Hcg.lastIndexOf$default(ujGBKKw.osx7Pl0E(), aXYSYCVY, 0, 2, (Object) null);
    }

    public static final UjGBKKw qLLw0g(String str, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return rJCQt16(new p090cr.N1vNRFSd().p5ixf7A(str), z10);
    }

    public static final UjGBKKw rJCQt16(p090cr.N1vNRFSd n1vNRFSd, boolean z10) throws EOFException {
        GU39Hcg gU39Hcg;
        GU39Hcg gU39HcgRE2D9ww;
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        p090cr.N1vNRFSd n1vNRFSd2 = new p090cr.N1vNRFSd();
        GU39Hcg gU39HcgJAM6dcNA = null;
        int i10 = 0;
        while (true) {
            if (!n1vNRFSd.vBYu1(0L, eszJ2B0a)) {
                gU39Hcg = aXYSYCVY;
                if (!n1vNRFSd.vBYu1(0L, gU39Hcg)) {
                    break;
                }
            }
            byte b10 = n1vNRFSd.readByte();
            if (gU39HcgJAM6dcNA == null) {
                gU39HcgJAM6dcNA = jAM6dcNA(b10);
            }
            i10++;
        }
        boolean z11 = i10 >= 2 && Intrinsics.areEqual(gU39HcgJAM6dcNA, gU39Hcg);
        if (z11) {
            Intrinsics.checkNotNull(gU39HcgJAM6dcNA);
            n1vNRFSd2.kuaYnerb(gU39HcgJAM6dcNA);
            n1vNRFSd2.kuaYnerb(gU39HcgJAM6dcNA);
        } else if (i10 > 0) {
            Intrinsics.checkNotNull(gU39HcgJAM6dcNA);
            n1vNRFSd2.kuaYnerb(gU39HcgJAM6dcNA);
        } else {
            long jMbqfW = n1vNRFSd.mbqfW(eLbhX59K);
            if (gU39HcgJAM6dcNA == null) {
                gU39HcgJAM6dcNA = jMbqfW == -1 ? rtsRj(UjGBKKw.gmzPK) : jAM6dcNA(n1vNRFSd.uYRSwDm(jMbqfW));
            }
            if (mTWLV(n1vNRFSd, gU39HcgJAM6dcNA)) {
                if (jMbqfW == 2) {
                    n1vNRFSd2.write(n1vNRFSd, 3L);
                } else {
                    n1vNRFSd2.write(n1vNRFSd, 2L);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        boolean z12 = n1vNRFSd2.size() > 0;
        ArrayList arrayList = new ArrayList();
        while (!n1vNRFSd.d3penA()) {
            long jMbqfW2 = n1vNRFSd.mbqfW(eLbhX59K);
            if (jMbqfW2 == -1) {
                gU39HcgRE2D9ww = n1vNRFSd.yeAakhkZ();
            } else {
                gU39HcgRE2D9ww = n1vNRFSd.rE2D9ww(jMbqfW2);
                n1vNRFSd.readByte();
            }
            GU39Hcg gU39Hcg2 = ivfTYNl;
            if (Intrinsics.areEqual(gU39HcgRE2D9ww, gU39Hcg2)) {
                if (!z12 || !arrayList.isEmpty()) {
                    if (!z10 || (!z12 && (arrayList.isEmpty() || Intrinsics.areEqual(CollectionsKt.last((List) arrayList), gU39Hcg2)))) {
                        arrayList.add(gU39HcgRE2D9ww);
                    } else if (!z11 || arrayList.size() != 1) {
                        CollectionsKt.removeLastOrNull(arrayList);
                    }
                }
            } else if (!Intrinsics.areEqual(gU39HcgRE2D9ww, zDWsfFRp) && !Intrinsics.areEqual(gU39HcgRE2D9ww, GU39Hcg.EMPTY)) {
                arrayList.add(gU39HcgRE2D9ww);
            }
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                n1vNRFSd2.kuaYnerb(gU39HcgJAM6dcNA);
            }
            n1vNRFSd2.kuaYnerb((GU39Hcg) arrayList.get(i11));
        }
        if (n1vNRFSd2.size() == 0) {
            n1vNRFSd2.kuaYnerb(zDWsfFRp);
        }
        return new UjGBKKw(n1vNRFSd2.yeAakhkZ());
    }

    public static final GU39Hcg rtsRj(String str) {
        if (Intrinsics.areEqual(str, "/")) {
            return eszJ2B0a;
        }
        if (Intrinsics.areEqual(str, "\\")) {
            return aXYSYCVY;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }

    public static final GU39Hcg uTIfLNK0(UjGBKKw ujGBKKw) {
        GU39Hcg gU39HcgOsx7Pl0E = ujGBKKw.osx7Pl0E();
        GU39Hcg gU39Hcg = eszJ2B0a;
        if (GU39Hcg.indexOf$default(gU39HcgOsx7Pl0E, gU39Hcg, 0, 2, (Object) null) != -1) {
            return gU39Hcg;
        }
        GU39Hcg gU39HcgOsx7Pl0E2 = ujGBKKw.osx7Pl0E();
        GU39Hcg gU39Hcg2 = aXYSYCVY;
        if (GU39Hcg.indexOf$default(gU39HcgOsx7Pl0E2, gU39Hcg2, 0, 2, (Object) null) != -1) {
            return gU39Hcg2;
        }
        return null;
    }

    public static final boolean uYRSwDm(UjGBKKw ujGBKKw) {
        return ujGBKKw.osx7Pl0E().endsWith(ivfTYNl) && (ujGBKKw.osx7Pl0E().size() == 2 || ujGBKKw.osx7Pl0E().rangeEquals(ujGBKKw.osx7Pl0E().size() + (-3), eszJ2B0a, 0, 1) || ujGBKKw.osx7Pl0E().rangeEquals(ujGBKKw.osx7Pl0E().size() + (-3), aXYSYCVY, 0, 1));
    }

    public static final int yxejkub(UjGBKKw ujGBKKw) {
        if (ujGBKKw.osx7Pl0E().size() == 0) {
            return -1;
        }
        if (ujGBKKw.osx7Pl0E().getByte(0) == 47) {
            return 1;
        }
        if (ujGBKKw.osx7Pl0E().getByte(0) == 92) {
            if (ujGBKKw.osx7Pl0E().size() <= 2 || ujGBKKw.osx7Pl0E().getByte(1) != 92) {
                return 1;
            }
            int iIndexOf = ujGBKKw.osx7Pl0E().indexOf(aXYSYCVY, 2);
            return iIndexOf == -1 ? ujGBKKw.osx7Pl0E().size() : iIndexOf;
        }
        if (ujGBKKw.osx7Pl0E().size() > 2 && ujGBKKw.osx7Pl0E().getByte(1) == 58 && ujGBKKw.osx7Pl0E().getByte(2) == 92) {
            char c10 = (char) ujGBKKw.osx7Pl0E().getByte(0);
            if ('a' <= c10 && c10 < '{') {
                return 3;
            }
            if ('A' <= c10 && c10 < '[') {
                return 3;
            }
        }
        return -1;
    }

    public static final UjGBKKw zPJpxWz(UjGBKKw ujGBKKw, UjGBKKw child, boolean z10) {
        Intrinsics.checkNotNullParameter(ujGBKKw, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.rjljd6i() || child.oyaOvpOs() != null) {
            return child;
        }
        GU39Hcg gU39HcgUTIfLNK0 = uTIfLNK0(ujGBKKw);
        if (gU39HcgUTIfLNK0 == null && (gU39HcgUTIfLNK0 = uTIfLNK0(child)) == null) {
            gU39HcgUTIfLNK0 = rtsRj(UjGBKKw.gmzPK);
        }
        p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
        n1vNRFSd.kuaYnerb(ujGBKKw.osx7Pl0E());
        if (n1vNRFSd.size() > 0) {
            n1vNRFSd.kuaYnerb(gU39HcgUTIfLNK0);
        }
        n1vNRFSd.kuaYnerb(child.osx7Pl0E());
        return rJCQt16(n1vNRFSd, z10);
    }
}
