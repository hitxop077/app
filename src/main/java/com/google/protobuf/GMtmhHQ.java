package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GMtmhHQ {
    private static final /* synthetic */ GMtmhHQ[] $VALUES;
    public static final GMtmhHQ BOOLEAN;
    public static final GMtmhHQ BYTE_STRING;
    public static final GMtmhHQ DOUBLE;
    public static final GMtmhHQ ENUM;
    public static final GMtmhHQ FLOAT;
    public static final GMtmhHQ INT;
    public static final GMtmhHQ LONG;
    public static final GMtmhHQ MESSAGE;
    public static final GMtmhHQ STRING;
    public static final GMtmhHQ VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        GMtmhHQ gMtmhHQ = new GMtmhHQ("VOID", 0, Void.class, Void.class, null);
        VOID = gMtmhHQ;
        Class cls = Integer.TYPE;
        GMtmhHQ gMtmhHQ2 = new GMtmhHQ("INT", 1, cls, Integer.class, 0);
        INT = gMtmhHQ2;
        GMtmhHQ gMtmhHQ3 = new GMtmhHQ("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = gMtmhHQ3;
        GMtmhHQ gMtmhHQ4 = new GMtmhHQ("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = gMtmhHQ4;
        GMtmhHQ gMtmhHQ5 = new GMtmhHQ(p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = gMtmhHQ5;
        GMtmhHQ gMtmhHQ6 = new GMtmhHQ("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = gMtmhHQ6;
        GMtmhHQ gMtmhHQ7 = new GMtmhHQ("STRING", 6, String.class, String.class, "");
        STRING = gMtmhHQ7;
        GMtmhHQ gMtmhHQ8 = new GMtmhHQ("BYTE_STRING", 7, GU39Hcg.class, GU39Hcg.class, GU39Hcg.EMPTY);
        BYTE_STRING = gMtmhHQ8;
        GMtmhHQ gMtmhHQ9 = new GMtmhHQ("ENUM", 8, cls, Integer.class, null);
        ENUM = gMtmhHQ9;
        GMtmhHQ gMtmhHQ10 = new GMtmhHQ("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = gMtmhHQ10;
        $VALUES = new GMtmhHQ[]{gMtmhHQ, gMtmhHQ2, gMtmhHQ3, gMtmhHQ4, gMtmhHQ5, gMtmhHQ6, gMtmhHQ7, gMtmhHQ8, gMtmhHQ9, gMtmhHQ10};
    }

    private GMtmhHQ(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = obj;
    }

    public static GMtmhHQ valueOf(String str) {
        return (GMtmhHQ) Enum.valueOf(GMtmhHQ.class, str);
    }

    public static GMtmhHQ[] values() {
        return (GMtmhHQ[]) $VALUES.clone();
    }

    public Class<?> getBoxedType() {
        return this.boxedType;
    }

    public Object getDefaultDefault() {
        return this.defaultDefault;
    }

    public Class<?> getType() {
        return this.type;
    }

    public boolean isValidType(Class<?> cls) {
        return this.type.isAssignableFrom(cls);
    }
}
