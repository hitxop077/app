package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r {
    public static final AXWzg4r zDWsfFRp = new AXWzg4r(true);
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public final PNhZ1c eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst extends Comparable {
        int getNumber();

        boolean isPacked();

        Ctz0A.AAnYcst mTWLV();

        boolean sMxPLer();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ctz0A.AAnYcst.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[Ctz0A.AAnYcst.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                aXYSYCVY[Ctz0A.AAnYcst.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[Ctz0A.RFQ3AA8.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[Ctz0A.RFQ3AA8.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                eszJ2B0a[Ctz0A.RFQ3AA8.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                eszJ2B0a[Ctz0A.RFQ3AA8.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                eszJ2B0a[Ctz0A.RFQ3AA8.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                eszJ2B0a[Ctz0A.RFQ3AA8.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                eszJ2B0a[Ctz0A.RFQ3AA8.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                eszJ2B0a[Ctz0A.RFQ3AA8.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                eszJ2B0a[Ctz0A.RFQ3AA8.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                eszJ2B0a[Ctz0A.RFQ3AA8.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public AXWzg4r() {
        this.eszJ2B0a = PNhZ1c.bsO5Vo();
    }

    public static int aXYSYCVY(Ctz0A.AAnYcst aAnYcst, int i10, Object obj) {
        int iFIz14cTt = Lx1jI.fIz14cTt(i10);
        if (aAnYcst == Ctz0A.AAnYcst.GROUP) {
            iFIz14cTt *= 2;
        }
        return iFIz14cTt + eLbhX59K(aAnYcst, obj);
    }

    public static void bsO5Vo(Lx1jI lx1jI, Ctz0A.AAnYcst aAnYcst, Object obj) {
        switch (MY3jR.aXYSYCVY[aAnYcst.ordinal()]) {
            case 1:
                lx1jI.cn2fu(((Double) obj).doubleValue());
                break;
            case 2:
                lx1jI.zgyCN88q(((Float) obj).floatValue());
                break;
            case 3:
                lx1jI.sgCXktTD(((Long) obj).longValue());
                break;
            case 4:
                lx1jI.hFmLjv(((Long) obj).longValue());
                break;
            case 5:
                lx1jI.u4hrVG5i(((Integer) obj).intValue());
                break;
            case 6:
                lx1jI.rCZ0V(((Long) obj).longValue());
                break;
            case 7:
                lx1jI.yRhi0ouT(((Integer) obj).intValue());
                break;
            case 8:
                lx1jI.pXVfQS(((Boolean) obj).booleanValue());
                break;
            case 9:
                lx1jI.k1RnCK1W((BgOcqi) obj);
                break;
            case 10:
                lx1jI.nZaGFW((BgOcqi) obj);
                break;
            case 11:
                if (!(obj instanceof GU39Hcg)) {
                    lx1jI.pwNLHN6((String) obj);
                } else {
                    lx1jI.gbFHS2((GU39Hcg) obj);
                }
                break;
            case 12:
                if (!(obj instanceof GU39Hcg)) {
                    lx1jI.baBvqf((byte[]) obj);
                } else {
                    lx1jI.gbFHS2((GU39Hcg) obj);
                }
                break;
            case 13:
                lx1jI.tV9jQB5(((Integer) obj).intValue());
                break;
            case 14:
                lx1jI.jwHWK(((Integer) obj).intValue());
                break;
            case 15:
                lx1jI.pfHToxF(((Long) obj).longValue());
                break;
            case 16:
                lx1jI.cSo0B(((Integer) obj).intValue());
                break;
            case 17:
                lx1jI.oZuW0(((Long) obj).longValue());
                break;
            case 18:
                lx1jI.e13FQ6(((Integer) obj).intValue());
                break;
        }
    }

    public static int eLbhX59K(Ctz0A.AAnYcst aAnYcst, Object obj) {
        switch (MY3jR.aXYSYCVY[aAnYcst.ordinal()]) {
            case 1:
                return Lx1jI.zPJpxWz(((Double) obj).doubleValue());
            case 2:
                return Lx1jI.jAM6dcNA(((Float) obj).floatValue());
            case 3:
                return Lx1jI.eImdmIyv(((Long) obj).longValue());
            case 4:
                return Lx1jI.hOK23P5(((Long) obj).longValue());
            case 5:
                return Lx1jI.sMxPLer(((Integer) obj).intValue());
            case 6:
                return Lx1jI.mTWLV(((Long) obj).longValue());
            case 7:
                return Lx1jI.uYRSwDm(((Integer) obj).intValue());
            case 8:
                return Lx1jI.ivfTYNl(((Boolean) obj).booleanValue());
            case 9:
                return Lx1jI.oyaOvpOs((BgOcqi) obj);
            case 10:
                return Lx1jI.nyeBEo((BgOcqi) obj);
            case 11:
                return obj instanceof GU39Hcg ? Lx1jI.oZ7qYn((GU39Hcg) obj) : Lx1jI.aNB31q((String) obj);
            case 12:
                return obj instanceof GU39Hcg ? Lx1jI.oZ7qYn((GU39Hcg) obj) : Lx1jI.osx7Pl0E((byte[]) obj);
            case 13:
                return Lx1jI.m7KrVcu(((Integer) obj).intValue());
            case 14:
                return Lx1jI.z3luKc(((Integer) obj).intValue());
            case 15:
                return Lx1jI.ceTXybVl(((Long) obj).longValue());
            case 16:
                return Lx1jI.f4bPf(((Integer) obj).intValue());
            case 17:
                return Lx1jI.sgXstV(((Long) obj).longValue());
            case 18:
                return Lx1jI.q1ORKN(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static AXWzg4r jAM6dcNA() {
        return new AXWzg4r();
    }

    public static void n84TFkA9(Lx1jI lx1jI, Ctz0A.AAnYcst aAnYcst, int i10, Object obj) {
        if (aAnYcst == Ctz0A.AAnYcst.GROUP) {
            lx1jI.ax4dV(i10, (BgOcqi) obj);
        } else {
            lx1jI.h50zL1N(i10, rjljd6i(aAnYcst, false));
            bsO5Vo(lx1jI, aAnYcst, obj);
        }
    }

    public static boolean q1ORKN(Map.Entry entry) {
        android.support.v4.media.MY3jR.eszJ2B0a(entry.getKey());
        throw null;
    }

    public static int rjljd6i(Ctz0A.AAnYcst aAnYcst, boolean z10) {
        if (z10) {
            return 2;
        }
        return aAnYcst.getWireType();
    }

    public static boolean uTIfLNK0(Ctz0A.AAnYcst aAnYcst, Object obj) {
        RkdvoZ.eszJ2B0a(obj);
        switch (MY3jR.eszJ2B0a[aAnYcst.getJavaType().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof GU39Hcg) || (obj instanceof byte[]);
            case 8:
                return obj instanceof Integer;
            case 9:
                return obj instanceof BgOcqi;
            default:
                return false;
        }
    }

    public static int zDWsfFRp(AAnYcst aAnYcst, Object obj) {
        Ctz0A.AAnYcst aAnYcstMTWLV = aAnYcst.mTWLV();
        int number = aAnYcst.getNumber();
        if (!aAnYcst.sMxPLer()) {
            return aXYSYCVY(aAnYcstMTWLV, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!aAnYcst.isPacked()) {
            int iAXYSYCVY = 0;
            while (i10 < size) {
                iAXYSYCVY += aXYSYCVY(aAnYcstMTWLV, number, list.get(i10));
                i10++;
            }
            return iAXYSYCVY;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iELbhX59K = 0;
        while (i10 < size) {
            iELbhX59K += eLbhX59K(aAnYcstMTWLV, list.get(i10));
            i10++;
        }
        return Lx1jI.fIz14cTt(number) + iELbhX59K + Lx1jI.m7KrVcu(iELbhX59K);
    }

    public final int dUI84(Map.Entry entry) {
        android.support.v4.media.MY3jR.eszJ2B0a(entry.getKey());
        entry.getValue();
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AXWzg4r) {
            return this.eszJ2B0a.equals(((AXWzg4r) obj).eszJ2B0a);
        }
        return false;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public AXWzg4r clone() {
        AXWzg4r aXWzg4rJAM6dcNA = jAM6dcNA();
        int iYxejkub = this.eszJ2B0a.yxejkub();
        for (int i10 = 0; i10 < iYxejkub; i10++) {
            Map.Entry entryUYRSwDm = this.eszJ2B0a.uYRSwDm(i10);
            android.support.v4.media.MY3jR.eszJ2B0a(entryUYRSwDm.getKey());
            aXWzg4rJAM6dcNA.rtsRj(null, entryUYRSwDm.getValue());
        }
        for (Map.Entry entry : this.eszJ2B0a.jAM6dcNA()) {
            android.support.v4.media.MY3jR.eszJ2B0a(entry.getKey());
            aXWzg4rJAM6dcNA.rtsRj(null, entry.getValue());
        }
        aXWzg4rJAM6dcNA.eLbhX59K = this.eLbhX59K;
        return aXWzg4rJAM6dcNA;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public Iterator ivfTYNl() {
        if (zPJpxWz()) {
            return Collections.emptyIterator();
        }
        return this.eLbhX59K ? new GMtmhHQ(this.eszJ2B0a.q1ORKN().iterator()) : this.eszJ2B0a.q1ORKN().iterator();
    }

    public void mTWLV(AXWzg4r aXWzg4r) {
        int iYxejkub = aXWzg4r.eszJ2B0a.yxejkub();
        for (int i10 = 0; i10 < iYxejkub; i10++) {
            rJCQt16(aXWzg4r.eszJ2B0a.uYRSwDm(i10));
        }
        Iterator it2 = aXWzg4r.eszJ2B0a.jAM6dcNA().iterator();
        while (it2.hasNext()) {
            rJCQt16((Map.Entry) it2.next());
        }
    }

    public int oZ7qYn() {
        int iYxejkub = this.eszJ2B0a.yxejkub();
        int iZDWsfFRp = 0;
        for (int i10 = 0; i10 < iYxejkub; i10++) {
            Map.Entry entryUYRSwDm = this.eszJ2B0a.uYRSwDm(i10);
            android.support.v4.media.MY3jR.eszJ2B0a(entryUYRSwDm.getKey());
            iZDWsfFRp += zDWsfFRp(null, entryUYRSwDm.getValue());
        }
        for (Map.Entry entry : this.eszJ2B0a.jAM6dcNA()) {
            android.support.v4.media.MY3jR.eszJ2B0a(entry.getKey());
            iZDWsfFRp += zDWsfFRp(null, entry.getValue());
        }
        return iZDWsfFRp;
    }

    public int osx7Pl0E() {
        int iYxejkub = this.eszJ2B0a.yxejkub();
        int iDUI84 = 0;
        for (int i10 = 0; i10 < iYxejkub; i10++) {
            iDUI84 += dUI84(this.eszJ2B0a.uYRSwDm(i10));
        }
        Iterator it2 = this.eszJ2B0a.jAM6dcNA().iterator();
        while (it2.hasNext()) {
            iDUI84 += dUI84((Map.Entry) it2.next());
        }
        return iDUI84;
    }

    public final void oyaOvpOs(AAnYcst aAnYcst, Object obj) {
        if (!uTIfLNK0(aAnYcst.mTWLV(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(aAnYcst.getNumber()), aAnYcst.mTWLV().getJavaType(), obj.getClass().getName()));
        }
    }

    public boolean qLLw0g() {
        int iYxejkub = this.eszJ2B0a.yxejkub();
        for (int i10 = 0; i10 < iYxejkub; i10++) {
            if (!q1ORKN(this.eszJ2B0a.uYRSwDm(i10))) {
                return false;
            }
        }
        Iterator it2 = this.eszJ2B0a.jAM6dcNA().iterator();
        while (it2.hasNext()) {
            if (!q1ORKN((Map.Entry) it2.next())) {
                return false;
            }
        }
        return true;
    }

    public final void rJCQt16(Map.Entry entry) {
        android.support.v4.media.MY3jR.eszJ2B0a(entry.getKey());
        entry.getValue();
        throw null;
    }

    public void rtsRj(AAnYcst aAnYcst, Object obj) {
        if (!aAnYcst.sMxPLer()) {
            oyaOvpOs(aAnYcst, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                oyaOvpOs(aAnYcst, it2.next());
            }
            obj = arrayList;
        }
        this.eszJ2B0a.sMxPLer(aAnYcst, obj);
    }

    public Iterator uYRSwDm() {
        if (zPJpxWz()) {
            return Collections.emptyIterator();
        }
        return this.eLbhX59K ? new GMtmhHQ(this.eszJ2B0a.entrySet().iterator()) : this.eszJ2B0a.entrySet().iterator();
    }

    public void yxejkub() {
        if (this.aXYSYCVY) {
            return;
        }
        int iYxejkub = this.eszJ2B0a.yxejkub();
        for (int i10 = 0; i10 < iYxejkub; i10++) {
            Map.Entry entryUYRSwDm = this.eszJ2B0a.uYRSwDm(i10);
            if (entryUYRSwDm.getValue() instanceof H8UuVVi) {
                ((H8UuVVi) entryUYRSwDm.getValue()).jdF33N();
            }
        }
        this.eszJ2B0a.n84TFkA9();
        this.aXYSYCVY = true;
    }

    public boolean zPJpxWz() {
        return this.eszJ2B0a.isEmpty();
    }

    public AXWzg4r(boolean z10) {
        this(PNhZ1c.bsO5Vo());
        yxejkub();
    }

    public AXWzg4r(PNhZ1c pNhZ1c) {
        this.eszJ2B0a = pNhZ1c;
        yxejkub();
    }
}
