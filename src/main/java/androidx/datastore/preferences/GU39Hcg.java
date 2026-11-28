package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.FsJiNjAN;
import androidx.datastore.preferences.protobuf.H8UuVVi;
import androidx.datastore.preferences.protobuf.ZnYtB8l;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends H8UuVVi implements FsJiNjAN {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final GU39Hcg DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile ZnYtB8l PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        BOOLEAN(1),
        FLOAT(2),
        INTEGER(3),
        LONG(4),
        STRING(5),
        STRING_SET(6),
        DOUBLE(7),
        BYTES(8),
        VALUE_NOT_SET(0);

        private final int value;

        AAnYcst(int i10) {
            this.value = i10;
        }

        public static AAnYcst forNumber(int i10) {
            switch (i10) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return BOOLEAN;
                case 2:
                    return FLOAT;
                case 3:
                    return INTEGER;
                case 4:
                    return LONG;
                case 5:
                    return STRING;
                case 6:
                    return STRING_SET;
                case 7:
                    return DOUBLE;
                case 8:
                    return BYTES;
                default:
                    return null;
            }
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AAnYcst valueOf(int i10) {
            return forNumber(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends H8UuVVi.MY3jR implements FsJiNjAN {
        public /* synthetic */ MY3jR(N1vNRFSd n1vNRFSd) {
            this();
        }

        public MY3jR bsO5Vo(double d10) {
            uYRSwDm();
            ((GU39Hcg) this.vo5p9AUA).cn2fu(d10);
            return this;
        }

        public MY3jR c1pvtY(int i10) {
            uYRSwDm();
            ((GU39Hcg) this.vo5p9AUA).e13FQ6(i10);
            return this;
        }

        public MY3jR eImdmIyv(long j10) {
            uYRSwDm();
            ((GU39Hcg) this.vo5p9AUA).ajI4U(j10);
            return this;
        }

        public MY3jR eTQUrp(W7Cnq5.MY3jR mY3jR) {
            uYRSwDm();
            ((GU39Hcg) this.vo5p9AUA).iQPti((W7Cnq5) mY3jR.rjljd6i());
            return this;
        }

        public MY3jR mK94T(String str) {
            uYRSwDm();
            ((GU39Hcg) this.vo5p9AUA).yRhi0ouT(str);
            return this;
        }

        public MY3jR n84TFkA9(androidx.datastore.preferences.protobuf.GU39Hcg gU39Hcg) {
            uYRSwDm();
            ((GU39Hcg) this.vo5p9AUA).supclA(gU39Hcg);
            return this;
        }

        public MY3jR oyaOvpOs(boolean z10) {
            uYRSwDm();
            ((GU39Hcg) this.vo5p9AUA).gbFHS2(z10);
            return this;
        }

        public MY3jR sMxPLer(float f10) {
            uYRSwDm();
            ((GU39Hcg) this.vo5p9AUA).qCP0O(f10);
            return this;
        }

        public MY3jR() {
            super(GU39Hcg.DEFAULT_INSTANCE);
        }
    }

    static {
        GU39Hcg gU39Hcg = new GU39Hcg();
        DEFAULT_INSTANCE = gU39Hcg;
        H8UuVVi.myMyVU(GU39Hcg.class, gU39Hcg);
    }

    public static MY3jR oFBLnx7() {
        return (MY3jR) DEFAULT_INSTANCE.mTWLV();
    }

    public static GU39Hcg wZvYQ() {
        return DEFAULT_INSTANCE;
    }

    public final void ajI4U(long j10) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j10);
    }

    public double akPTh9t() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public W7Cnq5 baBvqf() {
        return this.valueCase_ == 6 ? (W7Cnq5) this.value_ : W7Cnq5.rrOpSI();
    }

    public final void cn2fu(double d10) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d10);
    }

    public long dhljW() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public final void e13FQ6(int i10) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i10);
    }

    public final void gbFHS2(boolean z10) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z10);
    }

    public int htsFy() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final void iQPti(W7Cnq5 w7Cnq5) {
        w7Cnq5.getClass();
        this.value_ = w7Cnq5;
        this.valueCase_ = 6;
    }

    public boolean jNLC3lHE() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public androidx.datastore.preferences.protobuf.GU39Hcg kOOHmYh() {
        return this.valueCase_ == 8 ? (androidx.datastore.preferences.protobuf.GU39Hcg) this.value_ : androidx.datastore.preferences.protobuf.GU39Hcg.EMPTY;
    }

    public float oqgjooY() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public String pXVfQS() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final void qCP0O(float f10) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f10);
    }

    @Override // androidx.datastore.preferences.protobuf.H8UuVVi
    public final Object rtsRj(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        ZnYtB8l aAnYcst;
        N1vNRFSd n1vNRFSd = null;
        switch (N1vNRFSd.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new GU39Hcg();
            case 2:
                return new MY3jR(n1vNRFSd);
            case 3:
                return H8UuVVi.egsKh(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", W7Cnq5.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                ZnYtB8l znYtB8l = PARSER;
                if (znYtB8l != null) {
                    return znYtB8l;
                }
                synchronized (GU39Hcg.class) {
                    try {
                        aAnYcst = PARSER;
                        if (aAnYcst == null) {
                            aAnYcst = new H8UuVVi.AAnYcst(DEFAULT_INSTANCE);
                            PARSER = aAnYcst;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return aAnYcst;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final void supclA(androidx.datastore.preferences.protobuf.GU39Hcg gU39Hcg) {
        gU39Hcg.getClass();
        this.valueCase_ = 8;
        this.value_ = gU39Hcg;
    }

    public final void yRhi0ouT(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    public AAnYcst zlPyDfl() {
        return AAnYcst.forNumber(this.valueCase_);
    }
}
