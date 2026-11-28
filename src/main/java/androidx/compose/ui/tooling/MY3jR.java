package androidx.compose.ui.tooling;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final int aXYSYCVY(int i10, int i11) {
        if (i10 == 0) {
            return 1;
        }
        return (int) Math.ceil(((double) (i10 + i11)) / 10.0d);
    }

    public final void dUI84(String str, String str2, androidx.compose.runtime.SFMiYa sFMiYa, Object... objArr) throws Exception {
        try {
            Class<?> cls = Class.forName(str);
            Method methodIvfTYNl = ivfTYNl(cls, str2, Arrays.copyOf(objArr, objArr.length));
            if (methodIvfTYNl != null) {
                methodIvfTYNl.setAccessible(true);
                if (Modifier.isStatic(methodIvfTYNl.getModifiers())) {
                    oZ7qYn(methodIvfTYNl, null, sFMiYa, Arrays.copyOf(objArr, objArr.length));
                    return;
                } else {
                    oZ7qYn(methodIvfTYNl, cls.getConstructor(null).newInstance(null), sFMiYa, Arrays.copyOf(objArr, objArr.length));
                    return;
                }
            }
            throw new NoSuchMethodException("Composable " + str + '.' + str2 + " not found");
        } catch (Exception e10) {
            HicDZW.MY3jR.eLbhX59K(HicDZW.eszJ2B0a, "Failed to invoke Composable Method '" + str + '.' + str2 + '\'', null, 2, null);
            throw e10;
        }
    }

    public final int eLbhX59K(int i10) {
        return (int) Math.ceil(((double) i10) / 31.0d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean eszJ2B0a(Class[] clsArr, Class[] clsArr2) {
        if (clsArr.length == clsArr2.length) {
            ArrayList arrayList = new ArrayList(clsArr.length);
            int length = clsArr.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                boolean z10 = true;
                if (i10 >= length) {
                    break;
                }
                Class cls = clsArr[i10];
                int i12 = i11 + 1;
                Class cls2 = clsArr2[i11];
                if (!Intrinsics.areEqual(JvmClassMappingKt.getKotlinClass(cls), JvmClassMappingKt.getKotlinClass(cls2)) && !cls.isAssignableFrom(cls2)) {
                    z10 = false;
                }
                arrayList.add(Boolean.valueOf(z10));
                i10++;
                i11 = i12;
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (!((Boolean) it2.next()).booleanValue()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final Method ivfTYNl(Class cls, String str, Object... objArr) {
        ArrayList arrayList = new ArrayList();
        int length = objArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Object obj = objArr[i10];
            Class<?> cls2 = obj != null ? obj.getClass() : null;
            if (cls2 != null) {
                arrayList.add(cls2);
            }
            i10++;
        }
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        try {
            try {
                int iAXYSYCVY = aXYSYCVY(clsArr.length, 0);
                Class cls3 = Integer.TYPE;
                IntRange intRangeUntil = RangesKt.until(0, iAXYSYCVY);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it2 = intRangeUntil.iterator();
                while (it2.hasNext()) {
                    ((IntIterator) it2).nextInt();
                    arrayList2.add(cls3);
                }
                Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
                Method[] declaredMethods = cls.getDeclaredMethods();
                SpreadBuilder spreadBuilder = new SpreadBuilder(3);
                spreadBuilder.addSpread(clsArr);
                spreadBuilder.add(androidx.compose.runtime.SFMiYa.class);
                spreadBuilder.addSpread(clsArr2);
                return zDWsfFRp(declaredMethods, str, (Class[]) spreadBuilder.toArray(new Class[spreadBuilder.size()]));
            } catch (ReflectiveOperationException unused) {
                for (Method method : cls.getDeclaredMethods()) {
                    if (!Intrinsics.areEqual(method.getName(), str)) {
                        if (!StringsKt.startsWith$default(method.getName(), str + '-', false, 2, (Object) null)) {
                        }
                    }
                    return method;
                }
                return null;
            }
        } catch (ReflectiveOperationException unused2) {
            return null;
        }
    }

    public final Object oZ7qYn(Method method, Object obj, androidx.compose.runtime.SFMiYa sFMiYa, Object... objArr) {
        Object objOsx7Pl0E;
        Class<?>[] parameterTypes = method.getParameterTypes();
        int i10 = -1;
        int length = parameterTypes.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (Intrinsics.areEqual(parameterTypes[length], androidx.compose.runtime.SFMiYa.class)) {
                    i10 = length;
                    break;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        int i12 = i10 + 1;
        int iAXYSYCVY = aXYSYCVY(i10, obj != null ? 1 : 0) + i12;
        int length2 = method.getParameterTypes().length;
        if ((length2 != iAXYSYCVY ? eLbhX59K(i10) : 0) + iAXYSYCVY != length2) {
            throw new IllegalStateException("params don't add up to total params");
        }
        Object[] objArr2 = new Object[length2];
        int i13 = 0;
        while (i13 < length2) {
            if (i13 >= 0 && i13 < i10) {
                objOsx7Pl0E = (i13 < 0 || i13 > ArraysKt.getLastIndex(objArr)) ? eszJ2B0a.osx7Pl0E(method.getParameterTypes()[i13]) : objArr[i13];
            } else if (i13 == i10) {
                objOsx7Pl0E = sFMiYa;
            } else if (i12 <= i13 && i13 < iAXYSYCVY) {
                objOsx7Pl0E = 0;
            } else {
                if (iAXYSYCVY > i13 || i13 >= length2) {
                    throw new IllegalStateException("Unexpected index");
                }
                objOsx7Pl0E = 2097151;
            }
            objArr2[i13] = objOsx7Pl0E;
            i13++;
        }
        return method.invoke(obj, Arrays.copyOf(objArr2, length2));
    }

    public final Object osx7Pl0E(Class cls) {
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return Double.valueOf(0.0d);
                }
                return null;
            case 104431:
                return !name.equals("int") ? null : 0;
            case 3039496:
                return !name.equals("byte") ? null : (byte) 0;
            case 3052374:
                return !name.equals("char") ? null : (char) 0;
            case 3327612:
                return !name.equals("long") ? null : 0L;
            case 64711720:
                if (name.equals("boolean")) {
                    return Boolean.FALSE;
                }
                return null;
            case 97526364:
                if (name.equals("float")) {
                    return Float.valueOf(0.0f);
                }
                return null;
            case 109413500:
                return !name.equals("short") ? null : (short) 0;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    public final Method zDWsfFRp(Method[] methodArr, String str, Class... clsArr) throws NoSuchMethodException {
        Method method;
        int length = methodArr.length;
        int i10 = 0;
        while (true) {
            method = null;
            if (i10 >= length) {
                break;
            }
            Method method2 = methodArr[i10];
            if (!Intrinsics.areEqual(str, method2.getName())) {
                if (!StringsKt.startsWith$default(method2.getName(), str + '-', false, 2, (Object) null)) {
                    continue;
                } else if (eszJ2B0a.eszJ2B0a(method2.getParameterTypes(), (Class[]) Arrays.copyOf(clsArr, clsArr.length))) {
                    method = method2;
                    break;
                }
            } else if (eszJ2B0a.eszJ2B0a(method2.getParameterTypes(), (Class[]) Arrays.copyOf(clsArr, clsArr.length))) {
                method = method2;
                break;
            }
            i10++;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodException(str + " not found");
    }
}
