package com.google.crypto.tink.shaded.protobuf;

import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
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
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 {
    private static final /* synthetic */ Jg4Z0Io9[] $VALUES;
    public static final Jg4Z0Io9 BOOL;
    public static final Jg4Z0Io9 BOOL_LIST;
    public static final Jg4Z0Io9 BOOL_LIST_PACKED;
    public static final Jg4Z0Io9 BYTES;
    public static final Jg4Z0Io9 BYTES_LIST;
    public static final Jg4Z0Io9 DOUBLE;
    public static final Jg4Z0Io9 DOUBLE_LIST;
    public static final Jg4Z0Io9 DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final Jg4Z0Io9 ENUM;
    public static final Jg4Z0Io9 ENUM_LIST;
    public static final Jg4Z0Io9 ENUM_LIST_PACKED;
    public static final Jg4Z0Io9 FIXED32;
    public static final Jg4Z0Io9 FIXED32_LIST;
    public static final Jg4Z0Io9 FIXED32_LIST_PACKED;
    public static final Jg4Z0Io9 FIXED64;
    public static final Jg4Z0Io9 FIXED64_LIST;
    public static final Jg4Z0Io9 FIXED64_LIST_PACKED;
    public static final Jg4Z0Io9 FLOAT;
    public static final Jg4Z0Io9 FLOAT_LIST;
    public static final Jg4Z0Io9 FLOAT_LIST_PACKED;
    public static final Jg4Z0Io9 GROUP;
    public static final Jg4Z0Io9 GROUP_LIST;
    public static final Jg4Z0Io9 INT32;
    public static final Jg4Z0Io9 INT32_LIST;
    public static final Jg4Z0Io9 INT32_LIST_PACKED;
    public static final Jg4Z0Io9 INT64;
    public static final Jg4Z0Io9 INT64_LIST;
    public static final Jg4Z0Io9 INT64_LIST_PACKED;
    public static final Jg4Z0Io9 MAP;
    public static final Jg4Z0Io9 MESSAGE;
    public static final Jg4Z0Io9 MESSAGE_LIST;
    public static final Jg4Z0Io9 SFIXED32;
    public static final Jg4Z0Io9 SFIXED32_LIST;
    public static final Jg4Z0Io9 SFIXED32_LIST_PACKED;
    public static final Jg4Z0Io9 SFIXED64;
    public static final Jg4Z0Io9 SFIXED64_LIST;
    public static final Jg4Z0Io9 SFIXED64_LIST_PACKED;
    public static final Jg4Z0Io9 SINT32;
    public static final Jg4Z0Io9 SINT32_LIST;
    public static final Jg4Z0Io9 SINT32_LIST_PACKED;
    public static final Jg4Z0Io9 SINT64;
    public static final Jg4Z0Io9 SINT64_LIST;
    public static final Jg4Z0Io9 SINT64_LIST_PACKED;
    public static final Jg4Z0Io9 STRING;
    public static final Jg4Z0Io9 STRING_LIST;
    public static final Jg4Z0Io9 UINT32;
    public static final Jg4Z0Io9 UINT32_LIST;
    public static final Jg4Z0Io9 UINT32_LIST_PACKED;
    public static final Jg4Z0Io9 UINT64;
    public static final Jg4Z0Io9 UINT64_LIST;
    public static final Jg4Z0Io9 UINT64_LIST_PACKED;
    private static final Jg4Z0Io9[] VALUES;
    private final AAnYcst collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f784id;
    private final AliKj1I javaType;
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
            int[] iArr = new int[AliKj1I.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[AliKj1I.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[AliKj1I.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[AliKj1I.STRING.ordinal()] = 3;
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

    private Jg4Z0Io9(String str, int i10, int i11, AAnYcst aAnYcst, AliKj1I aliKj1I) {
        int i12;
        super(str, i10);
        this.f784id = i11;
        this.collection = aAnYcst;
        this.javaType = aliKj1I;
        int i13 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = aliKj1I.getBoxedType();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (aAnYcst != AAnYcst.SCALAR || (i12 = MY3jR.aXYSYCVY[aliKj1I.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    public static Jg4Z0Io9 forId(int i10) {
        if (i10 < 0) {
            return null;
        }
        Jg4Z0Io9[] jg4Z0Io9Arr = VALUES;
        if (i10 >= jg4Z0Io9Arr.length) {
            return null;
        }
        return jg4Z0Io9Arr[i10];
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

    public static Jg4Z0Io9 valueOf(String str) {
        return (Jg4Z0Io9) Enum.valueOf(Jg4Z0Io9.class, str);
    }

    public static Jg4Z0Io9[] values() {
        return (Jg4Z0Io9[]) $VALUES.clone();
    }

    public AliKj1I getJavaType() {
        return this.javaType;
    }

    public int id() {
        return this.f784id;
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

    static {
        AAnYcst aAnYcst = AAnYcst.SCALAR;
        AliKj1I aliKj1I = AliKj1I.DOUBLE;
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, 0, 0, aAnYcst, aliKj1I);
        DOUBLE = jg4Z0Io9;
        AliKj1I aliKj1I2 = AliKj1I.FLOAT;
        Jg4Z0Io9 jg4Z0Io10 = new Jg4Z0Io9("FLOAT", 1, 1, aAnYcst, aliKj1I2);
        FLOAT = jg4Z0Io10;
        AliKj1I aliKj1I3 = AliKj1I.LONG;
        Jg4Z0Io9 jg4Z0Io11 = new Jg4Z0Io9("INT64", 2, 2, aAnYcst, aliKj1I3);
        INT64 = jg4Z0Io11;
        Jg4Z0Io9 jg4Z0Io12 = new Jg4Z0Io9("UINT64", 3, 3, aAnYcst, aliKj1I3);
        UINT64 = jg4Z0Io12;
        AliKj1I aliKj1I4 = AliKj1I.INT;
        Jg4Z0Io9 jg4Z0Io13 = new Jg4Z0Io9("INT32", 4, 4, aAnYcst, aliKj1I4);
        INT32 = jg4Z0Io13;
        Jg4Z0Io9 jg4Z0Io14 = new Jg4Z0Io9("FIXED64", 5, 5, aAnYcst, aliKj1I3);
        FIXED64 = jg4Z0Io14;
        Jg4Z0Io9 jg4Z0Io15 = new Jg4Z0Io9("FIXED32", 6, 6, aAnYcst, aliKj1I4);
        FIXED32 = jg4Z0Io15;
        AliKj1I aliKj1I5 = AliKj1I.BOOLEAN;
        Jg4Z0Io9 jg4Z0Io16 = new Jg4Z0Io9("BOOL", 7, 7, aAnYcst, aliKj1I5);
        BOOL = jg4Z0Io16;
        AliKj1I aliKj1I6 = AliKj1I.STRING;
        Jg4Z0Io9 jg4Z0Io17 = new Jg4Z0Io9("STRING", 8, 8, aAnYcst, aliKj1I6);
        STRING = jg4Z0Io17;
        AliKj1I aliKj1I7 = AliKj1I.MESSAGE;
        Jg4Z0Io9 jg4Z0Io18 = new Jg4Z0Io9("MESSAGE", 9, 9, aAnYcst, aliKj1I7);
        MESSAGE = jg4Z0Io18;
        AliKj1I aliKj1I8 = AliKj1I.BYTE_STRING;
        Jg4Z0Io9 jg4Z0Io19 = new Jg4Z0Io9("BYTES", 10, 10, aAnYcst, aliKj1I8);
        BYTES = jg4Z0Io19;
        Jg4Z0Io9 jg4Z0Io20 = new Jg4Z0Io9("UINT32", 11, 11, aAnYcst, aliKj1I4);
        UINT32 = jg4Z0Io20;
        AliKj1I aliKj1I9 = AliKj1I.ENUM;
        Jg4Z0Io9 jg4Z0Io21 = new Jg4Z0Io9("ENUM", 12, 12, aAnYcst, aliKj1I9);
        ENUM = jg4Z0Io21;
        Jg4Z0Io9 jg4Z0Io22 = new Jg4Z0Io9("SFIXED32", 13, 13, aAnYcst, aliKj1I4);
        SFIXED32 = jg4Z0Io22;
        Jg4Z0Io9 jg4Z0Io23 = new Jg4Z0Io9("SFIXED64", 14, 14, aAnYcst, aliKj1I3);
        SFIXED64 = jg4Z0Io23;
        Jg4Z0Io9 jg4Z0Io24 = new Jg4Z0Io9("SINT32", 15, 15, aAnYcst, aliKj1I4);
        SINT32 = jg4Z0Io24;
        Jg4Z0Io9 jg4Z0Io25 = new Jg4Z0Io9("SINT64", 16, 16, aAnYcst, aliKj1I3);
        SINT64 = jg4Z0Io25;
        Jg4Z0Io9 jg4Z0Io26 = new Jg4Z0Io9("GROUP", 17, 17, aAnYcst, aliKj1I7);
        GROUP = jg4Z0Io26;
        AAnYcst aAnYcst2 = AAnYcst.VECTOR;
        Jg4Z0Io9 jg4Z0Io27 = new Jg4Z0Io9("DOUBLE_LIST", 18, 18, aAnYcst2, aliKj1I);
        DOUBLE_LIST = jg4Z0Io27;
        Jg4Z0Io9 jg4Z0Io28 = new Jg4Z0Io9("FLOAT_LIST", 19, 19, aAnYcst2, aliKj1I2);
        FLOAT_LIST = jg4Z0Io28;
        Jg4Z0Io9 jg4Z0Io29 = new Jg4Z0Io9("INT64_LIST", 20, 20, aAnYcst2, aliKj1I3);
        INT64_LIST = jg4Z0Io29;
        Jg4Z0Io9 jg4Z0Io30 = new Jg4Z0Io9("UINT64_LIST", 21, 21, aAnYcst2, aliKj1I3);
        UINT64_LIST = jg4Z0Io30;
        Jg4Z0Io9 jg4Z0Io31 = new Jg4Z0Io9("INT32_LIST", 22, 22, aAnYcst2, aliKj1I4);
        INT32_LIST = jg4Z0Io31;
        Jg4Z0Io9 jg4Z0Io32 = new Jg4Z0Io9("FIXED64_LIST", 23, 23, aAnYcst2, aliKj1I3);
        FIXED64_LIST = jg4Z0Io32;
        Jg4Z0Io9 jg4Z0Io33 = new Jg4Z0Io9("FIXED32_LIST", 24, 24, aAnYcst2, aliKj1I4);
        FIXED32_LIST = jg4Z0Io33;
        Jg4Z0Io9 jg4Z0Io34 = new Jg4Z0Io9("BOOL_LIST", 25, 25, aAnYcst2, aliKj1I5);
        BOOL_LIST = jg4Z0Io34;
        Jg4Z0Io9 jg4Z0Io35 = new Jg4Z0Io9("STRING_LIST", 26, 26, aAnYcst2, aliKj1I6);
        STRING_LIST = jg4Z0Io35;
        Jg4Z0Io9 jg4Z0Io36 = new Jg4Z0Io9("MESSAGE_LIST", 27, 27, aAnYcst2, aliKj1I7);
        MESSAGE_LIST = jg4Z0Io36;
        Jg4Z0Io9 jg4Z0Io37 = new Jg4Z0Io9("BYTES_LIST", 28, 28, aAnYcst2, aliKj1I8);
        BYTES_LIST = jg4Z0Io37;
        Jg4Z0Io9 jg4Z0Io38 = new Jg4Z0Io9("UINT32_LIST", 29, 29, aAnYcst2, aliKj1I4);
        UINT32_LIST = jg4Z0Io38;
        Jg4Z0Io9 jg4Z0Io39 = new Jg4Z0Io9("ENUM_LIST", 30, 30, aAnYcst2, aliKj1I9);
        ENUM_LIST = jg4Z0Io39;
        Jg4Z0Io9 jg4Z0Io40 = new Jg4Z0Io9(fhlIYZ.edEvx, 31, 31, aAnYcst2, aliKj1I4);
        SFIXED32_LIST = jg4Z0Io40;
        Jg4Z0Io9 jg4Z0Io41 = new Jg4Z0Io9("SFIXED64_LIST", 32, 32, aAnYcst2, aliKj1I3);
        SFIXED64_LIST = jg4Z0Io41;
        Jg4Z0Io9 jg4Z0Io42 = new Jg4Z0Io9("SINT32_LIST", 33, 33, aAnYcst2, aliKj1I4);
        SINT32_LIST = jg4Z0Io42;
        Jg4Z0Io9 jg4Z0Io43 = new Jg4Z0Io9("SINT64_LIST", 34, 34, aAnYcst2, aliKj1I3);
        SINT64_LIST = jg4Z0Io43;
        AAnYcst aAnYcst3 = AAnYcst.PACKED_VECTOR;
        Jg4Z0Io9 jg4Z0Io44 = new Jg4Z0Io9("DOUBLE_LIST_PACKED", 35, 35, aAnYcst3, aliKj1I);
        DOUBLE_LIST_PACKED = jg4Z0Io44;
        Jg4Z0Io9 jg4Z0Io45 = new Jg4Z0Io9("FLOAT_LIST_PACKED", 36, 36, aAnYcst3, aliKj1I2);
        FLOAT_LIST_PACKED = jg4Z0Io45;
        Jg4Z0Io9 jg4Z0Io46 = new Jg4Z0Io9("INT64_LIST_PACKED", 37, 37, aAnYcst3, aliKj1I3);
        INT64_LIST_PACKED = jg4Z0Io46;
        Jg4Z0Io9 jg4Z0Io47 = new Jg4Z0Io9("UINT64_LIST_PACKED", 38, 38, aAnYcst3, aliKj1I3);
        UINT64_LIST_PACKED = jg4Z0Io47;
        Jg4Z0Io9 jg4Z0Io48 = new Jg4Z0Io9("INT32_LIST_PACKED", 39, 39, aAnYcst3, aliKj1I4);
        INT32_LIST_PACKED = jg4Z0Io48;
        Jg4Z0Io9 jg4Z0Io49 = new Jg4Z0Io9("FIXED64_LIST_PACKED", 40, 40, aAnYcst3, aliKj1I3);
        FIXED64_LIST_PACKED = jg4Z0Io49;
        Jg4Z0Io9 jg4Z0Io50 = new Jg4Z0Io9("FIXED32_LIST_PACKED", 41, 41, aAnYcst3, aliKj1I4);
        FIXED32_LIST_PACKED = jg4Z0Io50;
        Jg4Z0Io9 jg4Z0Io51 = new Jg4Z0Io9("BOOL_LIST_PACKED", 42, 42, aAnYcst3, aliKj1I5);
        BOOL_LIST_PACKED = jg4Z0Io51;
        Jg4Z0Io9 jg4Z0Io52 = new Jg4Z0Io9("UINT32_LIST_PACKED", 43, 43, aAnYcst3, aliKj1I4);
        UINT32_LIST_PACKED = jg4Z0Io52;
        Jg4Z0Io9 jg4Z0Io53 = new Jg4Z0Io9("ENUM_LIST_PACKED", 44, 44, aAnYcst3, aliKj1I9);
        ENUM_LIST_PACKED = jg4Z0Io53;
        Jg4Z0Io9 jg4Z0Io54 = new Jg4Z0Io9("SFIXED32_LIST_PACKED", 45, 45, aAnYcst3, aliKj1I4);
        SFIXED32_LIST_PACKED = jg4Z0Io54;
        Jg4Z0Io9 jg4Z0Io55 = new Jg4Z0Io9("SFIXED64_LIST_PACKED", 46, 46, aAnYcst3, aliKj1I3);
        SFIXED64_LIST_PACKED = jg4Z0Io55;
        Jg4Z0Io9 jg4Z0Io56 = new Jg4Z0Io9("SINT32_LIST_PACKED", 47, 47, aAnYcst3, aliKj1I4);
        SINT32_LIST_PACKED = jg4Z0Io56;
        Jg4Z0Io9 jg4Z0Io57 = new Jg4Z0Io9("SINT64_LIST_PACKED", 48, 48, aAnYcst3, aliKj1I3);
        SINT64_LIST_PACKED = jg4Z0Io57;
        Jg4Z0Io9 jg4Z0Io58 = new Jg4Z0Io9("GROUP_LIST", 49, 49, aAnYcst2, aliKj1I7);
        GROUP_LIST = jg4Z0Io58;
        Jg4Z0Io9 jg4Z0Io59 = new Jg4Z0Io9("MAP", 50, 50, AAnYcst.MAP, AliKj1I.VOID);
        MAP = jg4Z0Io59;
        $VALUES = new Jg4Z0Io9[]{jg4Z0Io9, jg4Z0Io10, jg4Z0Io11, jg4Z0Io12, jg4Z0Io13, jg4Z0Io14, jg4Z0Io15, jg4Z0Io16, jg4Z0Io17, jg4Z0Io18, jg4Z0Io19, jg4Z0Io20, jg4Z0Io21, jg4Z0Io22, jg4Z0Io23, jg4Z0Io24, jg4Z0Io25, jg4Z0Io26, jg4Z0Io27, jg4Z0Io28, jg4Z0Io29, jg4Z0Io30, jg4Z0Io31, jg4Z0Io32, jg4Z0Io33, jg4Z0Io34, jg4Z0Io35, jg4Z0Io36, jg4Z0Io37, jg4Z0Io38, jg4Z0Io39, jg4Z0Io40, jg4Z0Io41, jg4Z0Io42, jg4Z0Io43, jg4Z0Io44, jg4Z0Io45, jg4Z0Io46, jg4Z0Io47, jg4Z0Io48, jg4Z0Io49, jg4Z0Io50, jg4Z0Io51, jg4Z0Io52, jg4Z0Io53, jg4Z0Io54, jg4Z0Io55, jg4Z0Io56, jg4Z0Io57, jg4Z0Io58, jg4Z0Io59};
        EMPTY_TYPES = new Type[0];
        Jg4Z0Io9[] jg4Z0Io9ArrValues = values();
        VALUES = new Jg4Z0Io9[jg4Z0Io9ArrValues.length];
        for (Jg4Z0Io9 jg4Z0Io60 : jg4Z0Io9ArrValues) {
            VALUES[jg4Z0Io60.f784id] = jg4Z0Io60;
        }
    }
}
