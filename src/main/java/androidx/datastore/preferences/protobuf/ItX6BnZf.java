package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf {
    private static final /* synthetic */ ItX6BnZf[] $VALUES;
    public static final ItX6BnZf BOOLEAN;
    public static final ItX6BnZf BYTE_STRING;
    public static final ItX6BnZf DOUBLE;
    public static final ItX6BnZf ENUM;
    public static final ItX6BnZf FLOAT;
    public static final ItX6BnZf INT;
    public static final ItX6BnZf LONG;
    public static final ItX6BnZf MESSAGE;
    public static final ItX6BnZf STRING;
    public static final ItX6BnZf VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        ItX6BnZf itX6BnZf = new ItX6BnZf("VOID", 0, Void.class, Void.class, null);
        VOID = itX6BnZf;
        Class cls = Integer.TYPE;
        ItX6BnZf itX6BnZf2 = new ItX6BnZf("INT", 1, cls, Integer.class, 0);
        INT = itX6BnZf2;
        ItX6BnZf itX6BnZf3 = new ItX6BnZf("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = itX6BnZf3;
        ItX6BnZf itX6BnZf4 = new ItX6BnZf("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = itX6BnZf4;
        ItX6BnZf itX6BnZf5 = new ItX6BnZf(p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = itX6BnZf5;
        ItX6BnZf itX6BnZf6 = new ItX6BnZf("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = itX6BnZf6;
        ItX6BnZf itX6BnZf7 = new ItX6BnZf("STRING", 6, String.class, String.class, "");
        STRING = itX6BnZf7;
        ItX6BnZf itX6BnZf8 = new ItX6BnZf("BYTE_STRING", 7, GU39Hcg.class, GU39Hcg.class, GU39Hcg.EMPTY);
        BYTE_STRING = itX6BnZf8;
        ItX6BnZf itX6BnZf9 = new ItX6BnZf("ENUM", 8, cls, Integer.class, null);
        ENUM = itX6BnZf9;
        ItX6BnZf itX6BnZf10 = new ItX6BnZf("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = itX6BnZf10;
        $VALUES = new ItX6BnZf[]{itX6BnZf, itX6BnZf2, itX6BnZf3, itX6BnZf4, itX6BnZf5, itX6BnZf6, itX6BnZf7, itX6BnZf8, itX6BnZf9, itX6BnZf10};
    }

    private ItX6BnZf(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = obj;
    }

    public static ItX6BnZf valueOf(String str) {
        return (ItX6BnZf) Enum.valueOf(ItX6BnZf.class, str);
    }

    public static ItX6BnZf[] values() {
        return (ItX6BnZf[]) $VALUES.clone();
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
