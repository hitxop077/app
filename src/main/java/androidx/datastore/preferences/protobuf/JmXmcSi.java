package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOUBLE' uses external variables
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
public final class JmXmcSi {
    private static final /* synthetic */ JmXmcSi[] $VALUES;
    public static final JmXmcSi BOOL;
    public static final JmXmcSi BOOL_LIST;
    public static final JmXmcSi BOOL_LIST_PACKED;
    public static final JmXmcSi BYTES;
    public static final JmXmcSi BYTES_LIST;
    public static final JmXmcSi DOUBLE;
    public static final JmXmcSi DOUBLE_LIST;
    public static final JmXmcSi DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final JmXmcSi ENUM;
    public static final JmXmcSi ENUM_LIST;
    public static final JmXmcSi ENUM_LIST_PACKED;
    public static final JmXmcSi FIXED32;
    public static final JmXmcSi FIXED32_LIST;
    public static final JmXmcSi FIXED32_LIST_PACKED;
    public static final JmXmcSi FIXED64;
    public static final JmXmcSi FIXED64_LIST;
    public static final JmXmcSi FIXED64_LIST_PACKED;
    public static final JmXmcSi FLOAT;
    public static final JmXmcSi FLOAT_LIST;
    public static final JmXmcSi FLOAT_LIST_PACKED;
    public static final JmXmcSi GROUP;
    public static final JmXmcSi GROUP_LIST;
    public static final JmXmcSi INT32;
    public static final JmXmcSi INT32_LIST;
    public static final JmXmcSi INT32_LIST_PACKED;
    public static final JmXmcSi INT64;
    public static final JmXmcSi INT64_LIST;
    public static final JmXmcSi INT64_LIST_PACKED;
    public static final JmXmcSi MAP;
    public static final JmXmcSi MESSAGE;
    public static final JmXmcSi MESSAGE_LIST;
    public static final JmXmcSi SFIXED32;
    public static final JmXmcSi SFIXED32_LIST;
    public static final JmXmcSi SFIXED32_LIST_PACKED;
    public static final JmXmcSi SFIXED64;
    public static final JmXmcSi SFIXED64_LIST;
    public static final JmXmcSi SFIXED64_LIST_PACKED;
    public static final JmXmcSi SINT32;
    public static final JmXmcSi SINT32_LIST;
    public static final JmXmcSi SINT32_LIST_PACKED;
    public static final JmXmcSi SINT64;
    public static final JmXmcSi SINT64_LIST;
    public static final JmXmcSi SINT64_LIST_PACKED;
    public static final JmXmcSi STRING;
    public static final JmXmcSi STRING_LIST;
    public static final JmXmcSi UINT32;
    public static final JmXmcSi UINT32_LIST;
    public static final JmXmcSi UINT32_LIST_PACKED;
    public static final JmXmcSi UINT64;
    public static final JmXmcSi UINT64_LIST;
    public static final JmXmcSi UINT64_LIST_PACKED;
    private static final JmXmcSi[] VALUES;
    private final AAnYcst collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f599id;
    private final ItX6BnZf javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean isList;

        AAnYcst(boolean z10) {
            this.isList = z10;
        }

        public boolean isList() {
            return this.isList;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ItX6BnZf.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[ItX6BnZf.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[ItX6BnZf.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[ItX6BnZf.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[AAnYcst.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[AAnYcst.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[AAnYcst.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[AAnYcst.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        AAnYcst aAnYcst = AAnYcst.SCALAR;
        ItX6BnZf itX6BnZf = ItX6BnZf.DOUBLE;
        JmXmcSi jmXmcSi = new JmXmcSi(p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, 0, 0, aAnYcst, itX6BnZf);
        DOUBLE = jmXmcSi;
        ItX6BnZf itX6BnZf2 = ItX6BnZf.FLOAT;
        JmXmcSi jmXmcSi2 = new JmXmcSi("FLOAT", 1, 1, aAnYcst, itX6BnZf2);
        FLOAT = jmXmcSi2;
        ItX6BnZf itX6BnZf3 = ItX6BnZf.LONG;
        JmXmcSi jmXmcSi3 = new JmXmcSi("INT64", 2, 2, aAnYcst, itX6BnZf3);
        INT64 = jmXmcSi3;
        JmXmcSi jmXmcSi4 = new JmXmcSi("UINT64", 3, 3, aAnYcst, itX6BnZf3);
        UINT64 = jmXmcSi4;
        ItX6BnZf itX6BnZf4 = ItX6BnZf.INT;
        JmXmcSi jmXmcSi5 = new JmXmcSi("INT32", 4, 4, aAnYcst, itX6BnZf4);
        INT32 = jmXmcSi5;
        JmXmcSi jmXmcSi6 = new JmXmcSi("FIXED64", 5, 5, aAnYcst, itX6BnZf3);
        FIXED64 = jmXmcSi6;
        JmXmcSi jmXmcSi7 = new JmXmcSi("FIXED32", 6, 6, aAnYcst, itX6BnZf4);
        FIXED32 = jmXmcSi7;
        ItX6BnZf itX6BnZf5 = ItX6BnZf.BOOLEAN;
        JmXmcSi jmXmcSi8 = new JmXmcSi("BOOL", 7, 7, aAnYcst, itX6BnZf5);
        BOOL = jmXmcSi8;
        ItX6BnZf itX6BnZf6 = ItX6BnZf.STRING;
        JmXmcSi jmXmcSi9 = new JmXmcSi("STRING", 8, 8, aAnYcst, itX6BnZf6);
        STRING = jmXmcSi9;
        ItX6BnZf itX6BnZf7 = ItX6BnZf.MESSAGE;
        JmXmcSi jmXmcSi10 = new JmXmcSi("MESSAGE", 9, 9, aAnYcst, itX6BnZf7);
        MESSAGE = jmXmcSi10;
        ItX6BnZf itX6BnZf8 = ItX6BnZf.BYTE_STRING;
        JmXmcSi jmXmcSi11 = new JmXmcSi("BYTES", 10, 10, aAnYcst, itX6BnZf8);
        BYTES = jmXmcSi11;
        JmXmcSi jmXmcSi12 = new JmXmcSi("UINT32", 11, 11, aAnYcst, itX6BnZf4);
        UINT32 = jmXmcSi12;
        ItX6BnZf itX6BnZf9 = ItX6BnZf.ENUM;
        JmXmcSi jmXmcSi13 = new JmXmcSi("ENUM", 12, 12, aAnYcst, itX6BnZf9);
        ENUM = jmXmcSi13;
        JmXmcSi jmXmcSi14 = new JmXmcSi("SFIXED32", 13, 13, aAnYcst, itX6BnZf4);
        SFIXED32 = jmXmcSi14;
        JmXmcSi jmXmcSi15 = new JmXmcSi("SFIXED64", 14, 14, aAnYcst, itX6BnZf3);
        SFIXED64 = jmXmcSi15;
        JmXmcSi jmXmcSi16 = new JmXmcSi("SINT32", 15, 15, aAnYcst, itX6BnZf4);
        SINT32 = jmXmcSi16;
        JmXmcSi jmXmcSi17 = new JmXmcSi("SINT64", 16, 16, aAnYcst, itX6BnZf3);
        SINT64 = jmXmcSi17;
        JmXmcSi jmXmcSi18 = new JmXmcSi("GROUP", 17, 17, aAnYcst, itX6BnZf7);
        GROUP = jmXmcSi18;
        AAnYcst aAnYcst2 = AAnYcst.VECTOR;
        JmXmcSi jmXmcSi19 = new JmXmcSi("DOUBLE_LIST", 18, 18, aAnYcst2, itX6BnZf);
        DOUBLE_LIST = jmXmcSi19;
        JmXmcSi jmXmcSi20 = new JmXmcSi("FLOAT_LIST", 19, 19, aAnYcst2, itX6BnZf2);
        FLOAT_LIST = jmXmcSi20;
        JmXmcSi jmXmcSi21 = new JmXmcSi("INT64_LIST", 20, 20, aAnYcst2, itX6BnZf3);
        INT64_LIST = jmXmcSi21;
        JmXmcSi jmXmcSi22 = new JmXmcSi("UINT64_LIST", 21, 21, aAnYcst2, itX6BnZf3);
        UINT64_LIST = jmXmcSi22;
        JmXmcSi jmXmcSi23 = new JmXmcSi("INT32_LIST", 22, 22, aAnYcst2, itX6BnZf4);
        INT32_LIST = jmXmcSi23;
        JmXmcSi jmXmcSi24 = new JmXmcSi("FIXED64_LIST", 23, 23, aAnYcst2, itX6BnZf3);
        FIXED64_LIST = jmXmcSi24;
        JmXmcSi jmXmcSi25 = new JmXmcSi("FIXED32_LIST", 24, 24, aAnYcst2, itX6BnZf4);
        FIXED32_LIST = jmXmcSi25;
        JmXmcSi jmXmcSi26 = new JmXmcSi("BOOL_LIST", 25, 25, aAnYcst2, itX6BnZf5);
        BOOL_LIST = jmXmcSi26;
        JmXmcSi jmXmcSi27 = new JmXmcSi("STRING_LIST", 26, 26, aAnYcst2, itX6BnZf6);
        STRING_LIST = jmXmcSi27;
        JmXmcSi jmXmcSi28 = new JmXmcSi("MESSAGE_LIST", 27, 27, aAnYcst2, itX6BnZf7);
        MESSAGE_LIST = jmXmcSi28;
        JmXmcSi jmXmcSi29 = new JmXmcSi("BYTES_LIST", 28, 28, aAnYcst2, itX6BnZf8);
        BYTES_LIST = jmXmcSi29;
        JmXmcSi jmXmcSi30 = new JmXmcSi("UINT32_LIST", 29, 29, aAnYcst2, itX6BnZf4);
        UINT32_LIST = jmXmcSi30;
        JmXmcSi jmXmcSi31 = new JmXmcSi("ENUM_LIST", 30, 30, aAnYcst2, itX6BnZf9);
        ENUM_LIST = jmXmcSi31;
        JmXmcSi jmXmcSi32 = new JmXmcSi("SFIXED32_LIST", 31, 31, aAnYcst2, itX6BnZf4);
        SFIXED32_LIST = jmXmcSi32;
        JmXmcSi jmXmcSi33 = new JmXmcSi("SFIXED64_LIST", 32, 32, aAnYcst2, itX6BnZf3);
        SFIXED64_LIST = jmXmcSi33;
        JmXmcSi jmXmcSi34 = new JmXmcSi("SINT32_LIST", 33, 33, aAnYcst2, itX6BnZf4);
        SINT32_LIST = jmXmcSi34;
        JmXmcSi jmXmcSi35 = new JmXmcSi("SINT64_LIST", 34, 34, aAnYcst2, itX6BnZf3);
        SINT64_LIST = jmXmcSi35;
        AAnYcst aAnYcst3 = AAnYcst.PACKED_VECTOR;
        JmXmcSi jmXmcSi36 = new JmXmcSi("DOUBLE_LIST_PACKED", 35, 35, aAnYcst3, itX6BnZf);
        DOUBLE_LIST_PACKED = jmXmcSi36;
        JmXmcSi jmXmcSi37 = new JmXmcSi("FLOAT_LIST_PACKED", 36, 36, aAnYcst3, itX6BnZf2);
        FLOAT_LIST_PACKED = jmXmcSi37;
        JmXmcSi jmXmcSi38 = new JmXmcSi("INT64_LIST_PACKED", 37, 37, aAnYcst3, itX6BnZf3);
        INT64_LIST_PACKED = jmXmcSi38;
        JmXmcSi jmXmcSi39 = new JmXmcSi("UINT64_LIST_PACKED", 38, 38, aAnYcst3, itX6BnZf3);
        UINT64_LIST_PACKED = jmXmcSi39;
        JmXmcSi jmXmcSi40 = new JmXmcSi("INT32_LIST_PACKED", 39, 39, aAnYcst3, itX6BnZf4);
        INT32_LIST_PACKED = jmXmcSi40;
        JmXmcSi jmXmcSi41 = new JmXmcSi("FIXED64_LIST_PACKED", 40, 40, aAnYcst3, itX6BnZf3);
        FIXED64_LIST_PACKED = jmXmcSi41;
        JmXmcSi jmXmcSi42 = new JmXmcSi("FIXED32_LIST_PACKED", 41, 41, aAnYcst3, itX6BnZf4);
        FIXED32_LIST_PACKED = jmXmcSi42;
        JmXmcSi jmXmcSi43 = new JmXmcSi("BOOL_LIST_PACKED", 42, 42, aAnYcst3, itX6BnZf5);
        BOOL_LIST_PACKED = jmXmcSi43;
        JmXmcSi jmXmcSi44 = new JmXmcSi("UINT32_LIST_PACKED", 43, 43, aAnYcst3, itX6BnZf4);
        UINT32_LIST_PACKED = jmXmcSi44;
        JmXmcSi jmXmcSi45 = new JmXmcSi("ENUM_LIST_PACKED", 44, 44, aAnYcst3, itX6BnZf9);
        ENUM_LIST_PACKED = jmXmcSi45;
        JmXmcSi jmXmcSi46 = new JmXmcSi("SFIXED32_LIST_PACKED", 45, 45, aAnYcst3, itX6BnZf4);
        SFIXED32_LIST_PACKED = jmXmcSi46;
        JmXmcSi jmXmcSi47 = new JmXmcSi("SFIXED64_LIST_PACKED", 46, 46, aAnYcst3, itX6BnZf3);
        SFIXED64_LIST_PACKED = jmXmcSi47;
        JmXmcSi jmXmcSi48 = new JmXmcSi("SINT32_LIST_PACKED", 47, 47, aAnYcst3, itX6BnZf4);
        SINT32_LIST_PACKED = jmXmcSi48;
        JmXmcSi jmXmcSi49 = new JmXmcSi("SINT64_LIST_PACKED", 48, 48, aAnYcst3, itX6BnZf3);
        SINT64_LIST_PACKED = jmXmcSi49;
        JmXmcSi jmXmcSi50 = new JmXmcSi("GROUP_LIST", 49, 49, aAnYcst2, itX6BnZf7);
        GROUP_LIST = jmXmcSi50;
        JmXmcSi jmXmcSi51 = new JmXmcSi("MAP", 50, 50, AAnYcst.MAP, ItX6BnZf.VOID);
        MAP = jmXmcSi51;
        $VALUES = new JmXmcSi[]{jmXmcSi, jmXmcSi2, jmXmcSi3, jmXmcSi4, jmXmcSi5, jmXmcSi6, jmXmcSi7, jmXmcSi8, jmXmcSi9, jmXmcSi10, jmXmcSi11, jmXmcSi12, jmXmcSi13, jmXmcSi14, jmXmcSi15, jmXmcSi16, jmXmcSi17, jmXmcSi18, jmXmcSi19, jmXmcSi20, jmXmcSi21, jmXmcSi22, jmXmcSi23, jmXmcSi24, jmXmcSi25, jmXmcSi26, jmXmcSi27, jmXmcSi28, jmXmcSi29, jmXmcSi30, jmXmcSi31, jmXmcSi32, jmXmcSi33, jmXmcSi34, jmXmcSi35, jmXmcSi36, jmXmcSi37, jmXmcSi38, jmXmcSi39, jmXmcSi40, jmXmcSi41, jmXmcSi42, jmXmcSi43, jmXmcSi44, jmXmcSi45, jmXmcSi46, jmXmcSi47, jmXmcSi48, jmXmcSi49, jmXmcSi50, jmXmcSi51};
        EMPTY_TYPES = new Type[0];
        JmXmcSi[] jmXmcSiArrValues = values();
        VALUES = new JmXmcSi[jmXmcSiArrValues.length];
        for (JmXmcSi jmXmcSi52 : jmXmcSiArrValues) {
            VALUES[jmXmcSi52.f599id] = jmXmcSi52;
        }
    }

    private JmXmcSi(String str, int i10, int i11, AAnYcst aAnYcst, ItX6BnZf itX6BnZf) {
        int i12;
        super(str, i10);
        this.f599id = i11;
        this.collection = aAnYcst;
        this.javaType = itX6BnZf;
        int i13 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = itX6BnZf.getBoxedType();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (aAnYcst != AAnYcst.SCALAR || (i12 = MY3jR.aXYSYCVY[itX6BnZf.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    public static JmXmcSi forId(int i10) {
        if (i10 < 0) {
            return null;
        }
        JmXmcSi[] jmXmcSiArr = VALUES;
        if (i10 >= jmXmcSiArr.length) {
            return null;
        }
        return jmXmcSiArr[i10];
    }

    private static Type getGenericSuperList(Class<?> cls) {
        for (Type type : cls.getGenericInterfaces()) {
            if ((type instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
                return type;
            }
        }
        Type genericSuperclass = cls.getGenericSuperclass();
        if ((genericSuperclass instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) genericSuperclass).getRawType())) {
            return genericSuperclass;
        }
        return null;
    }

    private static Type getListParameter(Class<?> cls, Type[] typeArr) {
        while (true) {
            int i10 = 0;
            if (cls == List.class) {
                if (typeArr.length == 1) {
                    return typeArr[0];
                }
                throw new RuntimeException("Unable to identify parameter type for List<T>");
            }
            Type genericSuperList = getGenericSuperList(cls);
            if (!(genericSuperList instanceof ParameterizedType)) {
                typeArr = EMPTY_TYPES;
                Class<?>[] interfaces = cls.getInterfaces();
                int length = interfaces.length;
                while (true) {
                    if (i10 >= length) {
                        cls = cls.getSuperclass();
                        break;
                    }
                    Class<?> cls2 = interfaces[i10];
                    if (List.class.isAssignableFrom(cls2)) {
                        cls = cls2;
                        break;
                    }
                    i10++;
                }
            } else {
                ParameterizedType parameterizedType = (ParameterizedType) genericSuperList;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
                    Type type = actualTypeArguments[i11];
                    if (type instanceof TypeVariable) {
                        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                        if (typeArr.length != typeParameters.length) {
                            throw new RuntimeException("Type array mismatch");
                        }
                        int i12 = 0;
                        while (true) {
                            if (i12 >= typeParameters.length) {
                                throw new RuntimeException("Unable to find replacement for " + type);
                            }
                            if (type == typeParameters[i12]) {
                                actualTypeArguments[i11] = typeArr[i12];
                                break;
                            }
                            i12++;
                        }
                    }
                }
                cls = (Class) parameterizedType.getRawType();
                typeArr = actualTypeArguments;
            }
        }
    }

    private boolean isValidForList(Field field) {
        Class<?> type = field.getType();
        if (!this.javaType.getType().isAssignableFrom(type)) {
            return false;
        }
        Type[] actualTypeArguments = EMPTY_TYPES;
        if (field.getGenericType() instanceof ParameterizedType) {
            actualTypeArguments = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
        }
        Type listParameter = getListParameter(type, actualTypeArguments);
        if (listParameter instanceof Class) {
            return this.elementType.isAssignableFrom((Class) listParameter);
        }
        return true;
    }

    public static JmXmcSi valueOf(String str) {
        return (JmXmcSi) Enum.valueOf(JmXmcSi.class, str);
    }

    public static JmXmcSi[] values() {
        return (JmXmcSi[]) $VALUES.clone();
    }

    public ItX6BnZf getJavaType() {
        return this.javaType;
    }

    public int id() {
        return this.f599id;
    }

    public boolean isList() {
        return this.collection.isList();
    }

    public boolean isMap() {
        return this.collection == AAnYcst.MAP;
    }

    public boolean isPacked() {
        return AAnYcst.PACKED_VECTOR.equals(this.collection);
    }

    public boolean isPrimitiveScalar() {
        return this.primitiveScalar;
    }

    public boolean isScalar() {
        return this.collection == AAnYcst.SCALAR;
    }

    public boolean isValidForField(Field field) {
        return AAnYcst.VECTOR.equals(this.collection) ? isValidForList(field) : this.javaType.getType().isAssignableFrom(field.getType());
    }
}
