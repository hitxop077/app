package p489q;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public final Set aXYSYCVY;
    public final Set dUI84;
    public final Set eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final W7Cnq5 osx7Pl0E;
    public final int zDWsfFRp;

    public static AAnYcst eLbhX59K(Class cls) {
        return new AAnYcst(cls, new Class[0]);
    }

    public static AAnYcst ivfTYNl(GMtmhHQ gMtmhHQ) {
        return new AAnYcst(gMtmhHQ, new GMtmhHQ[0]);
    }

    public static AAnYcst osx7Pl0E(GMtmhHQ gMtmhHQ, GMtmhHQ... gMtmhHQArr) {
        return new AAnYcst(gMtmhHQ, gMtmhHQArr);
    }

    public static RFQ3AA8 q1ORKN(final Object obj, Class cls) {
        return uTIfLNK0(cls).osx7Pl0E(new W7Cnq5() { // from class: q.MY3jR
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(LNd998w lNd998w) {
                return RFQ3AA8.aXYSYCVY(obj, lNd998w);
            }
        }).zDWsfFRp();
    }

    public static RFQ3AA8 rJCQt16(final Object obj, Class cls, Class... clsArr) {
        return zDWsfFRp(cls, clsArr).osx7Pl0E(new W7Cnq5() { // from class: q.AAnYcst
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(LNd998w lNd998w) {
                return RFQ3AA8.eszJ2B0a(obj, lNd998w);
            }
        }).zDWsfFRp();
    }

    public static AAnYcst uTIfLNK0(Class cls) {
        return eLbhX59K(cls).dUI84();
    }

    public static AAnYcst zDWsfFRp(Class cls, Class... clsArr) {
        return new AAnYcst(cls, clsArr);
    }

    public Set dUI84() {
        return this.eLbhX59K;
    }

    public RFQ3AA8 jAM6dcNA(W7Cnq5 w7Cnq5) {
        return new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, w7Cnq5, this.dUI84);
    }

    public boolean mTWLV() {
        return this.ivfTYNl == 0;
    }

    public W7Cnq5 oZ7qYn() {
        return this.osx7Pl0E;
    }

    public Set qLLw0g() {
        return this.dUI84;
    }

    public String rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.aXYSYCVY.toArray()) + ">{" + this.zDWsfFRp + ", type=" + this.ivfTYNl + ", deps=" + Arrays.toString(this.eLbhX59K.toArray()) + "}";
    }

    public boolean uYRSwDm() {
        return this.zDWsfFRp == 1;
    }

    public boolean yxejkub() {
        return this.zDWsfFRp == 2;
    }

    public Set zPJpxWz() {
        return this.aXYSYCVY;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final Set aXYSYCVY;
        public final Set dUI84;
        public final Set eLbhX59K;
        public String eszJ2B0a;
        public int ivfTYNl;
        public W7Cnq5 osx7Pl0E;
        public int zDWsfFRp;

        public AAnYcst aXYSYCVY(Gyx10a gyx10a) {
            ItX6BnZf.eLbhX59K(gyx10a, "Null dependency");
            zPJpxWz(gyx10a.eLbhX59K());
            this.eLbhX59K.add(gyx10a);
            return this;
        }

        public final AAnYcst dUI84() {
            this.ivfTYNl = 1;
            return this;
        }

        public AAnYcst eLbhX59K() {
            return rjljd6i(1);
        }

        public AAnYcst ivfTYNl() {
            return rjljd6i(2);
        }

        public AAnYcst oZ7qYn(String str) {
            this.eszJ2B0a = str;
            return this;
        }

        public AAnYcst osx7Pl0E(W7Cnq5 w7Cnq5) {
            this.osx7Pl0E = (W7Cnq5) ItX6BnZf.eLbhX59K(w7Cnq5, "Null factory");
            return this;
        }

        public final AAnYcst rjljd6i(int i10) {
            ItX6BnZf.zDWsfFRp(this.zDWsfFRp == 0, "Instantiation type has already been set.");
            this.zDWsfFRp = i10;
            return this;
        }

        public RFQ3AA8 zDWsfFRp() {
            ItX6BnZf.zDWsfFRp(this.osx7Pl0E != null, "Missing required property: factory.");
            return new RFQ3AA8(this.eszJ2B0a, new HashSet(this.aXYSYCVY), new HashSet(this.eLbhX59K), this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
        }

        public final void zPJpxWz(GMtmhHQ gMtmhHQ) {
            ItX6BnZf.eszJ2B0a(!this.aXYSYCVY.contains(gMtmhHQ), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public AAnYcst(Class cls, Class... clsArr) {
            this.eszJ2B0a = null;
            HashSet hashSet = new HashSet();
            this.aXYSYCVY = hashSet;
            this.eLbhX59K = new HashSet();
            this.zDWsfFRp = 0;
            this.ivfTYNl = 0;
            this.dUI84 = new HashSet();
            ItX6BnZf.eLbhX59K(cls, "Null interface");
            hashSet.add(GMtmhHQ.aXYSYCVY(cls));
            for (Class cls2 : clsArr) {
                ItX6BnZf.eLbhX59K(cls2, "Null interface");
                this.aXYSYCVY.add(GMtmhHQ.aXYSYCVY(cls2));
            }
        }

        public AAnYcst(GMtmhHQ gMtmhHQ, GMtmhHQ... gMtmhHQArr) {
            this.eszJ2B0a = null;
            HashSet hashSet = new HashSet();
            this.aXYSYCVY = hashSet;
            this.eLbhX59K = new HashSet();
            this.zDWsfFRp = 0;
            this.ivfTYNl = 0;
            this.dUI84 = new HashSet();
            ItX6BnZf.eLbhX59K(gMtmhHQ, "Null interface");
            hashSet.add(gMtmhHQ);
            for (GMtmhHQ gMtmhHQ2 : gMtmhHQArr) {
                ItX6BnZf.eLbhX59K(gMtmhHQ2, "Null interface");
            }
            Collections.addAll(this.aXYSYCVY, gMtmhHQArr);
        }
    }

    public RFQ3AA8(String str, Set set, Set set2, int i10, int i11, W7Cnq5 w7Cnq5, Set set3) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = Collections.unmodifiableSet(set);
        this.eLbhX59K = Collections.unmodifiableSet(set2);
        this.zDWsfFRp = i10;
        this.ivfTYNl = i11;
        this.osx7Pl0E = w7Cnq5;
        this.dUI84 = Collections.unmodifiableSet(set3);
    }

    public static /* synthetic */ Object aXYSYCVY(Object obj, LNd998w lNd998w) {
        return obj;
    }

    public static /* synthetic */ Object eszJ2B0a(Object obj, LNd998w lNd998w) {
        return obj;
    }
}
