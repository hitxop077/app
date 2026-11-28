package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Ctz0A {
    public static final int eszJ2B0a = eLbhX59K(1, 3);
    public static final int aXYSYCVY = eLbhX59K(1, 4);
    public static final int eLbhX59K = eLbhX59K(2, 0);
    public static final int zDWsfFRp = eLbhX59K(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        private static final /* synthetic */ AAnYcst[] $VALUES;
        public static final AAnYcst BOOL;
        public static final AAnYcst BYTES;
        public static final AAnYcst DOUBLE;
        public static final AAnYcst ENUM;
        public static final AAnYcst FIXED32;
        public static final AAnYcst FIXED64;
        public static final AAnYcst FLOAT;
        public static final AAnYcst GROUP;
        public static final AAnYcst INT32;
        public static final AAnYcst INT64;
        public static final AAnYcst MESSAGE;
        public static final AAnYcst SFIXED32;
        public static final AAnYcst SFIXED64;
        public static final AAnYcst SINT32;
        public static final AAnYcst SINT64;
        public static final AAnYcst STRING;
        public static final AAnYcst UINT32;
        public static final AAnYcst UINT64;
        private final RFQ3AA8 javaType;
        private final int wireType;

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Ctz0A$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public final enum C0593AAnYcst extends AAnYcst {
            public C0593AAnYcst(String str, int i10, RFQ3AA8 rfq3aa8, int i11) {
                super(str, i10, rfq3aa8, i11);
            }

            @Override // androidx.datastore.preferences.protobuf.Ctz0A.AAnYcst
            public boolean isPackable() {
                return false;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum LNd998w extends AAnYcst {
            public LNd998w(String str, int i10, RFQ3AA8 rfq3aa8, int i11) {
                super(str, i10, rfq3aa8, i11);
            }

            @Override // androidx.datastore.preferences.protobuf.Ctz0A.AAnYcst
            public boolean isPackable() {
                return false;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum MY3jR extends AAnYcst {
            public MY3jR(String str, int i10, RFQ3AA8 rfq3aa8, int i11) {
                super(str, i10, rfq3aa8, i11);
            }

            @Override // androidx.datastore.preferences.protobuf.Ctz0A.AAnYcst
            public boolean isPackable() {
                return false;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum RFQ3AA8 extends AAnYcst {
            public RFQ3AA8(String str, int i10, RFQ3AA8 rfq3aa8, int i11) {
                super(str, i10, rfq3aa8, i11);
            }

            @Override // androidx.datastore.preferences.protobuf.Ctz0A.AAnYcst
            public boolean isPackable() {
                return false;
            }
        }

        static {
            AAnYcst aAnYcst = new AAnYcst(p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, 0, RFQ3AA8.DOUBLE, 1);
            DOUBLE = aAnYcst;
            AAnYcst aAnYcst2 = new AAnYcst("FLOAT", 1, RFQ3AA8.FLOAT, 5);
            FLOAT = aAnYcst2;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.LONG;
            AAnYcst aAnYcst3 = new AAnYcst("INT64", 2, rfq3aa8, 0);
            INT64 = aAnYcst3;
            AAnYcst aAnYcst4 = new AAnYcst("UINT64", 3, rfq3aa8, 0);
            UINT64 = aAnYcst4;
            RFQ3AA8 rfq3aa9 = RFQ3AA8.INT;
            AAnYcst aAnYcst5 = new AAnYcst("INT32", 4, rfq3aa9, 0);
            INT32 = aAnYcst5;
            AAnYcst aAnYcst6 = new AAnYcst("FIXED64", 5, rfq3aa8, 1);
            FIXED64 = aAnYcst6;
            AAnYcst aAnYcst7 = new AAnYcst("FIXED32", 6, rfq3aa9, 5);
            FIXED32 = aAnYcst7;
            AAnYcst aAnYcst8 = new AAnYcst("BOOL", 7, RFQ3AA8.BOOLEAN, 0);
            BOOL = aAnYcst8;
            MY3jR mY3jR = new MY3jR("STRING", 8, RFQ3AA8.STRING, 2);
            STRING = mY3jR;
            RFQ3AA8 rfq3aa10 = RFQ3AA8.MESSAGE;
            C0593AAnYcst c0593AAnYcst = new C0593AAnYcst("GROUP", 9, rfq3aa10, 3);
            GROUP = c0593AAnYcst;
            RFQ3AA8 rfq3aa11 = new RFQ3AA8("MESSAGE", 10, rfq3aa10, 2);
            MESSAGE = rfq3aa11;
            LNd998w lNd998w = new LNd998w("BYTES", 11, RFQ3AA8.BYTE_STRING, 2);
            BYTES = lNd998w;
            AAnYcst aAnYcst9 = new AAnYcst("UINT32", 12, rfq3aa9, 0);
            UINT32 = aAnYcst9;
            AAnYcst aAnYcst10 = new AAnYcst("ENUM", 13, RFQ3AA8.ENUM, 0);
            ENUM = aAnYcst10;
            AAnYcst aAnYcst11 = new AAnYcst("SFIXED32", 14, rfq3aa9, 5);
            SFIXED32 = aAnYcst11;
            AAnYcst aAnYcst12 = new AAnYcst("SFIXED64", 15, rfq3aa8, 1);
            SFIXED64 = aAnYcst12;
            AAnYcst aAnYcst13 = new AAnYcst("SINT32", 16, rfq3aa9, 0);
            SINT32 = aAnYcst13;
            AAnYcst aAnYcst14 = new AAnYcst("SINT64", 17, rfq3aa8, 0);
            SINT64 = aAnYcst14;
            $VALUES = new AAnYcst[]{aAnYcst, aAnYcst2, aAnYcst3, aAnYcst4, aAnYcst5, aAnYcst6, aAnYcst7, aAnYcst8, mY3jR, c0593AAnYcst, rfq3aa11, lNd998w, aAnYcst9, aAnYcst10, aAnYcst11, aAnYcst12, aAnYcst13, aAnYcst14};
        }

        public static AAnYcst valueOf(String str) {
            return (AAnYcst) Enum.valueOf(AAnYcst.class, str);
        }

        public static AAnYcst[] values() {
            return (AAnYcst[]) $VALUES.clone();
        }

        public RFQ3AA8 getJavaType() {
            return this.javaType;
        }

        public int getWireType() {
            return this.wireType;
        }

        public boolean isPackable() {
            return true;
        }

        private AAnYcst(String str, int i10, RFQ3AA8 rfq3aa8, int i11) {
            super(str, i10);
            this.javaType = rfq3aa8;
            this.wireType = i11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(GU39Hcg.EMPTY),
        ENUM(null),
        MESSAGE(null);

        private final Object defaultDefault;

        RFQ3AA8(Object obj) {
            this.defaultDefault = obj;
        }

        public Object getDefaultDefault() {
            return this.defaultDefault;
        }
    }

    public static int aXYSYCVY(int i10) {
        return i10 & 7;
    }

    public static int eLbhX59K(int i10, int i11) {
        return (i10 << 3) | i11;
    }

    public static int eszJ2B0a(int i10) {
        return i10 >>> 3;
    }
}
