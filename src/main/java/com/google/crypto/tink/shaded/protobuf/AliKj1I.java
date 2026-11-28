package com.google.crypto.tink.shaded.protobuf;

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
public final class AliKj1I {
    private static final /* synthetic */ AliKj1I[] $VALUES;
    public static final AliKj1I BOOLEAN;
    public static final AliKj1I BYTE_STRING;
    public static final AliKj1I DOUBLE;
    public static final AliKj1I ENUM;
    public static final AliKj1I FLOAT;
    public static final AliKj1I INT;
    public static final AliKj1I LONG;
    public static final AliKj1I MESSAGE;
    public static final AliKj1I STRING;
    public static final AliKj1I VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        AliKj1I aliKj1I = new AliKj1I("VOID", 0, Void.class, Void.class, null);
        VOID = aliKj1I;
        Class cls = Integer.TYPE;
        AliKj1I aliKj1I2 = new AliKj1I("INT", 1, cls, Integer.class, 0);
        INT = aliKj1I2;
        AliKj1I aliKj1I3 = new AliKj1I("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = aliKj1I3;
        AliKj1I aliKj1I4 = new AliKj1I("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = aliKj1I4;
        AliKj1I aliKj1I5 = new AliKj1I(p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = aliKj1I5;
        AliKj1I aliKj1I6 = new AliKj1I("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = aliKj1I6;
        AliKj1I aliKj1I7 = new AliKj1I("STRING", 6, String.class, String.class, "");
        STRING = aliKj1I7;
        AliKj1I aliKj1I8 = new AliKj1I("BYTE_STRING", 7, HicDZW.class, HicDZW.class, HicDZW.EMPTY);
        BYTE_STRING = aliKj1I8;
        AliKj1I aliKj1I9 = new AliKj1I("ENUM", 8, cls, Integer.class, null);
        ENUM = aliKj1I9;
        AliKj1I aliKj1I10 = new AliKj1I("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = aliKj1I10;
        $VALUES = new AliKj1I[]{aliKj1I, aliKj1I2, aliKj1I3, aliKj1I4, aliKj1I5, aliKj1I6, aliKj1I7, aliKj1I8, aliKj1I9, aliKj1I10};
    }

    private AliKj1I(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = obj;
    }

    public static AliKj1I valueOf(String str) {
        return (AliKj1I) Enum.valueOf(AliKj1I.class, str);
    }

    public static AliKj1I[] values() {
        return (AliKj1I[]) $VALUES.clone();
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
