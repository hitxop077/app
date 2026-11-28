package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class CkUmZ9 {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends W7Cnq5 {
        public final /* synthetic */ int eszJ2B0a;

        public AAnYcst(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // com.google.common.collect.CkUmZ9.W7Cnq5
        public Map eLbhX59K() {
            return LoLNhIF.zDWsfFRp(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class GU39Hcg extends CkUmZ9 {
        public GU39Hcg() {
            super(null);
        }

        public abstract XyHtCm dUI84();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements com.google.common.base.RkdvoZ, Serializable {
        private final int expectedValuesPerKey;

        public LNd998w(int i10) {
            this.expectedValuesPerKey = Wg91SLQ.aXYSYCVY(i10, "expectedValuesPerKey");
        }

        @Override // com.google.common.base.RkdvoZ
        public List<Object> get() {
            return new ArrayList(this.expectedValuesPerKey);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends W7Cnq5 {
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // com.google.common.collect.CkUmZ9.W7Cnq5
        public Map eLbhX59K() {
            return LoLNhIF.eLbhX59K(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements com.google.common.base.RkdvoZ, Serializable {
        private final int expectedValuesPerKey;

        public N1vNRFSd(int i10) {
            this.expectedValuesPerKey = Wg91SLQ.aXYSYCVY(i10, "expectedValuesPerKey");
        }

        @Override // com.google.common.base.RkdvoZ
        public Set<Object> get() {
            return LoLNhIF.ivfTYNl(this.expectedValuesPerKey);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends W7Cnq5 {
        public final /* synthetic */ Comparator eszJ2B0a;

        public RFQ3AA8(Comparator comparator) {
            this.eszJ2B0a = comparator;
        }

        @Override // com.google.common.collect.CkUmZ9.W7Cnq5
        public Map eLbhX59K() {
            return new TreeMap(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class W7Cnq5 {

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends GU39Hcg {
            public final /* synthetic */ W7Cnq5 aXYSYCVY;
            public final /* synthetic */ int eszJ2B0a;

            public AAnYcst(W7Cnq5 w7Cnq5, int i10) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = w7Cnq5;
            }

            @Override // com.google.common.collect.CkUmZ9.GU39Hcg
            public XyHtCm dUI84() {
                return Kb9URZ.eLbhX59K(this.aXYSYCVY.eLbhX59K(), new N1vNRFSd(this.eszJ2B0a));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends XbU7b {
            public final /* synthetic */ W7Cnq5 aXYSYCVY;
            public final /* synthetic */ int eszJ2B0a;

            public MY3jR(W7Cnq5 w7Cnq5, int i10) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = w7Cnq5;
            }

            @Override // com.google.common.collect.CkUmZ9.XbU7b
            public AWBQ0Hz dUI84() {
                return Kb9URZ.aXYSYCVY(this.aXYSYCVY.eLbhX59K(), new LNd998w(this.eszJ2B0a));
            }
        }

        public XbU7b aXYSYCVY(int i10) {
            Wg91SLQ.aXYSYCVY(i10, "expectedValuesPerKey");
            return new MY3jR(this, i10);
        }

        public abstract Map eLbhX59K();

        public XbU7b eszJ2B0a() {
            return aXYSYCVY(2);
        }

        public GU39Hcg ivfTYNl(int i10) {
            Wg91SLQ.aXYSYCVY(i10, "expectedValuesPerKey");
            return new AAnYcst(this, i10);
        }

        public GU39Hcg zDWsfFRp() {
            return ivfTYNl(2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b extends CkUmZ9 {
        public XbU7b() {
            super(null);
        }

        public abstract AWBQ0Hz dUI84();
    }

    public /* synthetic */ CkUmZ9(MY3jR mY3jR) {
        this();
    }

    public static W7Cnq5 aXYSYCVY(int i10) {
        Wg91SLQ.aXYSYCVY(i10, "expectedKeys");
        return new MY3jR(i10);
    }

    public static W7Cnq5 eLbhX59K() {
        return zDWsfFRp(8);
    }

    public static W7Cnq5 eszJ2B0a() {
        return aXYSYCVY(8);
    }

    public static W7Cnq5 ivfTYNl() {
        return osx7Pl0E(TYys0Y.natural());
    }

    public static W7Cnq5 osx7Pl0E(Comparator comparator) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
        return new RFQ3AA8(comparator);
    }

    public static W7Cnq5 zDWsfFRp(int i10) {
        Wg91SLQ.aXYSYCVY(i10, "expectedKeys");
        return new AAnYcst(i10);
    }

    public CkUmZ9() {
    }
}
