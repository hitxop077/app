package b9h6jsx2;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p122e.AfGFIA;
import p122e.AliKj1I;
import p122e.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk {
    public AAnYcst aXYSYCVY;
    public final Class eLbhX59K;
    public final ConcurrentMap eszJ2B0a = new ConcurrentHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final byte[] aXYSYCVY;
        public final RkdvoZ eLbhX59K;
        public final Object eszJ2B0a;
        public final int ivfTYNl;
        public final AfGFIA zDWsfFRp;

        public AAnYcst(Object obj, byte[] bArr, RkdvoZ rkdvoZ, AfGFIA afGFIA, int i10) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = Arrays.copyOf(bArr, bArr.length);
            this.eLbhX59K = rkdvoZ;
            this.zDWsfFRp = afGFIA;
            this.ivfTYNl = i10;
        }

        public AfGFIA aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public Object eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final byte[] eszJ2B0a() {
            byte[] bArr = this.aXYSYCVY;
            if (bArr == null) {
                return null;
            }
            return Arrays.copyOf(bArr, bArr.length);
        }

        public RkdvoZ zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements Comparable {
        public final byte[] njNibPNp;

        public boolean equals(Object obj) {
            if (obj instanceof RFQ3AA8) {
                return Arrays.equals(this.njNibPNp, ((RFQ3AA8) obj).njNibPNp);
            }
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compareTo(RFQ3AA8 rfq3aa8) {
            byte[] bArr = this.njNibPNp;
            int length = bArr.length;
            byte[] bArr2 = rfq3aa8.njNibPNp;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            int i10 = 0;
            while (true) {
                byte[] bArr3 = this.njNibPNp;
                if (i10 >= bArr3.length) {
                    return 0;
                }
                byte b10 = bArr3[i10];
                byte b11 = rfq3aa8.njNibPNp[i10];
                if (b10 != b11) {
                    return b10 - b11;
                }
                i10++;
            }
        }

        public int hashCode() {
            return Arrays.hashCode(this.njNibPNp);
        }

        public String toString() {
            return p153f.U080F.aXYSYCVY(this.njNibPNp);
        }

        public RFQ3AA8(byte[] bArr) {
            this.njNibPNp = Arrays.copyOf(bArr, bArr.length);
        }
    }

    public VI3TfJlk(Class cls) {
        this.eLbhX59K = cls;
    }

    public static VI3TfJlk osx7Pl0E(Class cls) {
        return new VI3TfJlk(cls);
    }

    public AAnYcst aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public void dUI84(AAnYcst aAnYcst) {
        if (aAnYcst == null) {
            throw new IllegalArgumentException("the primary entry must be non-null");
        }
        if (aAnYcst.zDWsfFRp() != RkdvoZ.ENABLED) {
            throw new IllegalArgumentException("the primary entry has to be ENABLED");
        }
        if (eLbhX59K(aAnYcst.eszJ2B0a()).isEmpty()) {
            throw new IllegalArgumentException("the primary entry cannot be set to an entry which is not held by this primitive set");
        }
        this.aXYSYCVY = aAnYcst;
    }

    public List eLbhX59K(byte[] bArr) {
        List list = (List) this.eszJ2B0a.get(new RFQ3AA8(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public AAnYcst eszJ2B0a(Object obj, AliKj1I.RFQ3AA8 rfq3aa8) throws GeneralSecurityException {
        if (rfq3aa8.rrOpSI() != RkdvoZ.ENABLED) {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        AAnYcst aAnYcst = new AAnYcst(obj, b9h6jsx2.RFQ3AA8.eszJ2B0a(rfq3aa8), rfq3aa8.rrOpSI(), rfq3aa8.m7KrVcu(), rfq3aa8.sVizei());
        ArrayList arrayList = new ArrayList();
        arrayList.add(aAnYcst);
        RFQ3AA8 rfq3aa9 = new RFQ3AA8(aAnYcst.eszJ2B0a());
        List list = (List) this.eszJ2B0a.put(rfq3aa9, Collections.unmodifiableList(arrayList));
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            arrayList2.add(aAnYcst);
            this.eszJ2B0a.put(rfq3aa9, Collections.unmodifiableList(arrayList2));
        }
        return aAnYcst;
    }

    public List ivfTYNl() {
        return eLbhX59K(b9h6jsx2.RFQ3AA8.eszJ2B0a);
    }

    public Class zDWsfFRp() {
        return this.eLbhX59K;
    }
}
