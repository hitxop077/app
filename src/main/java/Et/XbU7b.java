package Et;

import com.google.protobuf.GU39Hcg;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b {
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Et.MY3jR.RFQ3AA8.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Et.MY3jR.RFQ3AA8.AAnYcst.BOOL_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Et.MY3jR.RFQ3AA8.AAnYcst.INT_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Et.MY3jR.RFQ3AA8.AAnYcst.FLOAT_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Et.MY3jR.RFQ3AA8.AAnYcst.STRING_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[Et.MY3jR.RFQ3AA8.AAnYcst.BYTES_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[Et.MY3jR.RFQ3AA8.AAnYcst.VALUE_NOT_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public XbU7b(Map map) {
        this.eszJ2B0a = map;
    }

    public static int[] eLbhX59K(String str) {
        try {
            if (str.isEmpty()) {
                throw new IllegalArgumentException("Version string is empty");
            }
            StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
            int iCountTokens = stringTokenizer.countTokens();
            int[] iArr = new int[iCountTokens];
            for (int i10 = 0; i10 < iCountTokens; i10++) {
                iArr[i10] = Integer.parseInt(stringTokenizer.nextToken());
            }
            return iArr;
        } catch (RuntimeException e10) {
            throw new IllegalArgumentException("Unable to parse HTTP flags version string: `" + str + "`", e10);
        }
    }

    public static XbU7b zDWsfFRp(RFQ3AA8 rfq3aa8, String str, String str2, boolean z10) {
        Ct.MY3jR mY3jREszJ2B0a = Ct.MY3jR.eszJ2B0a("Cronet ResolvedFlags#resolve");
        try {
            int[] iArrELbhX59K = eLbhX59K(str2);
            HashMap map = new HashMap();
            for (Map.Entry entry : rfq3aa8.wZvYQ().entrySet()) {
                try {
                    AAnYcst aAnYcstOZ7qYn = AAnYcst.oZ7qYn((Et.MY3jR) entry.getValue(), str, iArrELbhX59K, z10);
                    if (aAnYcstOZ7qYn != null) {
                        map.put((String) entry.getKey(), aAnYcstOZ7qYn);
                    }
                } catch (RuntimeException e10) {
                    throw new IllegalArgumentException("Unable to resolve HTTP flag `" + ((String) entry.getKey()) + "`", e10);
                }
            }
            XbU7b xbU7b = new XbU7b(map);
            if (mY3jREszJ2B0a != null) {
                mY3jREszJ2B0a.close();
            }
            return xbU7b;
        } catch (Throwable th2) {
            if (mY3jREszJ2B0a != null) {
                try {
                    mY3jREszJ2B0a.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public Map aXYSYCVY() {
        return Collections.unmodifiableMap(this.eszJ2B0a);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Object eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public enum MY3jR {
            BOOL,
            INT,
            FLOAT,
            STRING,
            BYTES
        }

        public AAnYcst(boolean z10) {
            this.eszJ2B0a = Boolean.valueOf(z10);
        }

        public static boolean dUI84(int[] iArr, int[] iArr2) {
            int i10 = 0;
            while (i10 < Math.max(iArr.length, iArr2.length)) {
                int i11 = i10 < iArr.length ? iArr[i10] : 0;
                int i12 = i10 < iArr2.length ? iArr2[i10] : 0;
                if (i11 > i12) {
                    return true;
                }
                if (i11 < i12) {
                    return false;
                }
                i10++;
            }
            return true;
        }

        public static AAnYcst eLbhX59K(Et.MY3jR.RFQ3AA8 rfq3aa8) {
            Et.MY3jR.RFQ3AA8.AAnYcst aAnYcstOFBLnx7 = rfq3aa8.oFBLnx7();
            switch (MY3jR.eszJ2B0a[aAnYcstOFBLnx7.ordinal()]) {
                case 1:
                    return new AAnYcst(rfq3aa8.oqgjooY());
                case 2:
                    return new AAnYcst(rfq3aa8.pXVfQS());
                case 3:
                    return new AAnYcst(rfq3aa8.dhljW());
                case 4:
                    return new AAnYcst(rfq3aa8.zlPyDfl());
                case 5:
                    return new AAnYcst(rfq3aa8.htsFy());
                case 6:
                    return null;
                default:
                    throw new IllegalArgumentException("Flag value uses unknown value type " + String.valueOf(aAnYcstOFBLnx7));
            }
        }

        public static AAnYcst oZ7qYn(Et.MY3jR mY3jR, String str, int[] iArr, boolean z10) {
            for (Et.MY3jR.RFQ3AA8 rfq3aa8 : mY3jR.wZvYQ()) {
                if (z10 || rfq3aa8.akPTh9t()) {
                    if (!rfq3aa8.gbFHS2() || rfq3aa8.wZvYQ().equals(str)) {
                        if (!rfq3aa8.supclA() || dUI84(iArr, XbU7b.eLbhX59K(rfq3aa8.baBvqf()))) {
                            return eLbhX59K(rfq3aa8);
                        }
                    }
                }
            }
            return null;
        }

        public final void aXYSYCVY(MY3jR mY3jR) {
            MY3jR mY3jROsx7Pl0E = osx7Pl0E();
            if (mY3jR == mY3jROsx7Pl0E) {
                return;
            }
            throw new IllegalStateException("Attempted to access flag value as " + String.valueOf(mY3jR) + ", but actual type is " + String.valueOf(mY3jROsx7Pl0E));
        }

        public String ivfTYNl() {
            aXYSYCVY(MY3jR.STRING);
            return (String) this.eszJ2B0a;
        }

        public MY3jR osx7Pl0E() {
            Object obj = this.eszJ2B0a;
            if (obj instanceof Boolean) {
                return MY3jR.BOOL;
            }
            if (obj instanceof Long) {
                return MY3jR.INT;
            }
            if (obj instanceof Float) {
                return MY3jR.FLOAT;
            }
            if (obj instanceof String) {
                return MY3jR.STRING;
            }
            if (obj instanceof GU39Hcg) {
                return MY3jR.BYTES;
            }
            throw new IllegalStateException("Unexpected flag value type: " + this.eszJ2B0a.getClass().getName());
        }

        public String toString() {
            return this.eszJ2B0a.toString();
        }

        public boolean zDWsfFRp() {
            aXYSYCVY(MY3jR.BOOL);
            return ((Boolean) this.eszJ2B0a).booleanValue();
        }

        public AAnYcst(long j10) {
            this.eszJ2B0a = Long.valueOf(j10);
        }

        public AAnYcst(float f10) {
            this.eszJ2B0a = Float.valueOf(f10);
        }

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        public AAnYcst(GU39Hcg gU39Hcg) {
            this.eszJ2B0a = gU39Hcg;
        }
    }
}
