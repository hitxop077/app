package Cb;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Map;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.uuid.Uuid;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Db8eU7XV {
    public static final p739yb.AAnYcst aXYSYCVY(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return zDWsfFRp(kClass, new p739yb.AAnYcst[0]);
    }

    public static final Object dUI84(Class cls) {
        Class<?> cls2;
        Class<?>[] declaredClasses = cls.getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
        int length = declaredClasses.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                cls2 = null;
                break;
            }
            cls2 = declaredClasses[i10];
            if (cls2.getAnnotation(FsJiNjAN.class) != null) {
                break;
            }
            i10++;
        }
        if (cls2 == null) {
            return null;
        }
        String simpleName = cls2.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return eszJ2B0a(cls, simpleName);
    }

    public static final p739yb.AAnYcst eLbhX59K(Class cls, p739yb.AAnYcst... args) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(args, "args");
        if (cls.isEnum() && q1ORKN(cls)) {
            return ivfTYNl(cls);
        }
        p739yb.AAnYcst aAnYcstQLLw0g = qLLw0g(cls, (p739yb.AAnYcst[]) Arrays.copyOf(args, args.length));
        if (aAnYcstQLLw0g != null) {
            return aAnYcstQLLw0g;
        }
        p739yb.AAnYcst aAnYcstOZ7qYn = oZ7qYn(cls);
        if (aAnYcstOZ7qYn != null) {
            return aAnYcstOZ7qYn;
        }
        p739yb.AAnYcst aAnYcstOsx7Pl0E = osx7Pl0E(cls, (p739yb.AAnYcst[]) Arrays.copyOf(args, args.length));
        if (aAnYcstOsx7Pl0E != null) {
            return aAnYcstOsx7Pl0E;
        }
        if (uTIfLNK0(cls)) {
            return new p739yb.W7Cnq5(JvmClassMappingKt.getKotlinClass(cls));
        }
        return null;
    }

    public static final Object eszJ2B0a(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final p739yb.AAnYcst oZ7qYn(Class cls) throws IllegalAccessException, InvocationTargetException {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            int i10 = 0;
            if (!StringsKt.startsWith$default(canonicalName, "java.", false, 2, (Object) null) && !StringsKt.startsWith$default(canonicalName, "kotlin.", false, 2, (Object) null)) {
                Field[] declaredFields = cls.getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                int length = declaredFields.length;
                Field field = null;
                int i11 = 0;
                boolean z10 = false;
                while (true) {
                    if (i11 >= length) {
                        if (!z10) {
                            break;
                        }
                        break;
                    }
                    Field field2 = declaredFields[i11];
                    if (Intrinsics.areEqual(field2.getName(), "INSTANCE") && Intrinsics.areEqual(field2.getType(), cls) && Modifier.isStatic(field2.getModifiers())) {
                        if (!z10) {
                            z10 = true;
                            field = field2;
                        }
                    }
                    i11++;
                    field = null;
                    break;
                }
                if (field == null) {
                    return null;
                }
                Object obj = field.get(null);
                Method[] methods = cls.getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                int length2 = methods.length;
                Method method = null;
                boolean z11 = false;
                while (true) {
                    if (i10 >= length2) {
                        if (!z11) {
                            break;
                        }
                        break;
                    }
                    Method method2 = methods[i10];
                    if (Intrinsics.areEqual(method2.getName(), "serializer")) {
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                        if (parameterTypes.length == 0 && Intrinsics.areEqual(method2.getReturnType(), p739yb.AAnYcst.class)) {
                            if (!z11) {
                                method = method2;
                                z11 = true;
                            }
                        }
                    }
                    i10++;
                    method = null;
                    break;
                }
                if (method == null) {
                    return null;
                }
                Object objInvoke = method.invoke(obj, null);
                if (objInvoke instanceof p739yb.AAnYcst) {
                    return (p739yb.AAnYcst) objInvoke;
                }
            }
        }
        return null;
    }

    public static final p739yb.AAnYcst osx7Pl0E(Class cls, p739yb.AAnYcst... aAnYcstArr) {
        Field field;
        p739yb.AAnYcst aAnYcstZPJpxWz;
        Object objDUI84 = dUI84(cls);
        if (objDUI84 != null && (aAnYcstZPJpxWz = zPJpxWz(objDUI84, (p739yb.AAnYcst[]) Arrays.copyOf(aAnYcstArr, aAnYcstArr.length))) != null) {
            return aAnYcstZPJpxWz;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
            int length = declaredClasses.length;
            int i10 = 0;
            Class<?> cls2 = null;
            boolean z10 = false;
            while (true) {
                if (i10 >= length) {
                    if (z10) {
                        break;
                    }
                } else {
                    Class<?> cls3 = declaredClasses[i10];
                    if (Intrinsics.areEqual(cls3.getSimpleName(), "$serializer")) {
                        if (!z10) {
                            z10 = true;
                            cls2 = cls3;
                        }
                    }
                    i10++;
                }
                cls2 = null;
                break;
            }
            Object obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
            if (obj instanceof p739yb.AAnYcst) {
                return (p739yb.AAnYcst) obj;
            }
        } catch (NoSuchFieldException unused) {
        }
        return null;
    }

    public static final boolean q1ORKN(Class cls) {
        return cls.getAnnotation(p739yb.SFMiYa.class) == null && cls.getAnnotation(p739yb.LNd998w.class) == null;
    }

    public static final p739yb.AAnYcst qLLw0g(Class cls, p739yb.AAnYcst... aAnYcstArr) {
        Object objEszJ2B0a = eszJ2B0a(cls, "Companion");
        if (objEszJ2B0a == null) {
            return null;
        }
        return zPJpxWz(objEszJ2B0a, (p739yb.AAnYcst[]) Arrays.copyOf(aAnYcstArr, aAnYcstArr.length));
    }

    public static final Map rjljd6i() {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(String.class), p768zb.MY3jR.jdF33N(StringCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Character.TYPE), p768zb.MY3jR.c1pvtY(CharCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(char[].class), p768zb.MY3jR.eLbhX59K());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Double.TYPE), p768zb.MY3jR.eImdmIyv(DoubleCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(double[].class), p768zb.MY3jR.zDWsfFRp());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Float.TYPE), p768zb.MY3jR.mK94T(FloatCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(float[].class), p768zb.MY3jR.ivfTYNl());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Long.TYPE), p768zb.MY3jR.nyeBEo(LongCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(long[].class), p768zb.MY3jR.oZ7qYn());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(ULong.class), p768zb.MY3jR.rtsRj(ULong.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Integer.TYPE), p768zb.MY3jR.eTQUrp(IntCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(int[].class), p768zb.MY3jR.osx7Pl0E());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UInt.class), p768zb.MY3jR.jAM6dcNA(UInt.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Short.TYPE), p768zb.MY3jR.wtGiK9b(ShortCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(short[].class), p768zb.MY3jR.qLLw0g());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UShort.class), p768zb.MY3jR.oyaOvpOs(UShort.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Byte.TYPE), p768zb.MY3jR.sMxPLer(ByteCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(byte[].class), p768zb.MY3jR.aXYSYCVY());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UByte.class), p768zb.MY3jR.rJCQt16(UByte.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Boolean.TYPE), p768zb.MY3jR.bsO5Vo(BooleanCompanionObject.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(boolean[].class), p768zb.MY3jR.eszJ2B0a());
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Unit.class), p768zb.MY3jR.n84TFkA9(Unit.INSTANCE));
        mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Void.class), p768zb.MY3jR.zPJpxWz());
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Duration.class), p768zb.MY3jR.gA0EO(Duration.INSTANCE));
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(ULongArray.class), p768zb.MY3jR.uYRSwDm());
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UIntArray.class), p768zb.MY3jR.uTIfLNK0());
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UShortArray.class), p768zb.MY3jR.yxejkub());
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(UByteArray.class), p768zb.MY3jR.q1ORKN());
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            mapCreateMapBuilder.put(Reflection.getOrCreateKotlinClass(Uuid.class), p768zb.MY3jR.fk0tr(Uuid.INSTANCE));
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    public static final boolean uTIfLNK0(Class cls) {
        if (cls.getAnnotation(p739yb.LNd998w.class) != null) {
            return true;
        }
        p739yb.SFMiYa sFMiYa = (p739yb.SFMiYa) cls.getAnnotation(p739yb.SFMiYa.class);
        return sFMiYa != null && Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(sFMiYa.with()), Reflection.getOrCreateKotlinClass(p739yb.W7Cnq5.class));
    }

    public static final p739yb.AAnYcst zDWsfFRp(KClass kClass, p739yb.AAnYcst... args) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(args, "args");
        return eLbhX59K(JvmClassMappingKt.getJavaClass(kClass), (p739yb.AAnYcst[]) Arrays.copyOf(args, args.length));
    }

    public static final p739yb.AAnYcst zPJpxWz(Object obj, p739yb.AAnYcst... aAnYcstArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (aAnYcstArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = aAnYcstArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i10 = 0; i10 < length; i10++) {
                    clsArr2[i10] = p739yb.AAnYcst.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(aAnYcstArr, aAnYcstArr.length));
            if (objInvoke instanceof p739yb.AAnYcst) {
                return (p739yb.AAnYcst) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                throw e10;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e10.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    public static final p739yb.AAnYcst ivfTYNl(Class cls) {
        Object[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        Intrinsics.checkNotNullExpressionValue(canonicalName, HKdYpEQOaC.GRGsgAazYi);
        Intrinsics.checkNotNull(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new RkdvoZ(canonicalName, (Enum[]) enumConstants);
    }
}
