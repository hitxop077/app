package p103da;

import Z9.Ncz6mJ;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static String aXYSYCVY(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (Intrinsics.areEqual(clazz, Void.TYPE)) {
            return "V";
        }
        if (Intrinsics.areEqual(clazz, Boolean.TYPE)) {
            return "Z";
        }
        if (Intrinsics.areEqual(clazz, Byte.TYPE)) {
            return "B";
        }
        if (Intrinsics.areEqual(clazz, Short.TYPE)) {
            return "S";
        }
        if (Intrinsics.areEqual(clazz, Integer.TYPE)) {
            return "I";
        }
        if (Intrinsics.areEqual(clazz, Long.TYPE)) {
            return "J";
        }
        if (Intrinsics.areEqual(clazz, Float.TYPE)) {
            return "F";
        }
        if (Intrinsics.areEqual(clazz, Double.TYPE)) {
            return SFMiYa.DEBIT_BANK;
        }
        if (clazz.isArray()) {
            String name = clazz.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return StringsKt.replace$default(name, '.', '/', false, 4, (Object) null);
        }
        String name2 = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        return "L" + StringsKt.replace$default(name2, '.', '/', false, 4, (Object) null) + ";";
    }

    public static String dUI84(Method method) {
        Intrinsics.checkNotNullParameter(method, "method");
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        String strJoinToString$default = ArraysKt.joinToString$default(parameterTypes, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, W7Cnq5.ihueSqAL, 30, (Object) null);
        Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return "(" + strJoinToString$default + ")" + aXYSYCVY(returnType);
    }

    public static ArrayList eLbhX59K(Class cls, String str) {
        Object objM429constructorimpl;
        ArrayList arrayList = new ArrayList();
        while (cls != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Method[] declaredMethods = cls.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                ArrayList arrayList2 = new ArrayList();
                for (Method method : declaredMethods) {
                    if (Intrinsics.areEqual(method.getName(), str)) {
                        arrayList2.add(method);
                    }
                }
                objM429constructorimpl = Result.m429constructorimpl(arrayList2);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = listEmptyList;
            }
            arrayList.addAll((Collection) objM429constructorimpl);
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    public static GU39Hcg eszJ2B0a(Method method) {
        try {
            JQAVH[] jqavhArr = LNd998w.eszJ2B0a;
            Class<?> declaringClass = method.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            String name = method.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return LNd998w.eszJ2B0a(declaringClass, name, dUI84(method), Modifier.isStatic(method.getModifiers()), Modifier.isNative(method.getModifiers()));
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            method.getName();
            th2.toString();
            logUtil.getClass();
            return null;
        }
    }

    public static boolean ivfTYNl(Rule rule) {
        boolean z10 = false;
        try {
            Class<?> cls = NativeInteractor.INSTANCE.getClass();
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            ArrayList arrayList = new ArrayList();
            for (Method method : declaredMethods) {
                if (Modifier.isNative(method.getModifiers())) {
                    arrayList.add(method);
                }
            }
            List<Method> listSortedWith = CollectionsKt.sortedWith(arrayList, new RFQ3AA8());
            LogUtil logUtil = LogUtil.INSTANCE;
            listSortedWith.size();
            logUtil.getClass();
            for (Method method2 : listSortedWith) {
                Intrinsics.checkNotNull(method2);
                if (osx7Pl0E(cls, method2, rule)) {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                LogUtil.INSTANCE.getClass();
            }
            return z10;
        } catch (Throwable th2) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            th2.toString();
            logUtil2.getClass();
            return z10;
        }
    }

    public static boolean osx7Pl0E(Class cls, Method method, Rule rule) {
        Object objM429constructorimpl;
        String strDUI84 = dUI84(method);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(eszJ2B0a(method));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) objM429constructorimpl;
        if (gU39Hcg == null) {
            LogUtil logUtil = LogUtil.INSTANCE;
            method.getName();
            logUtil.getClass();
            return false;
        }
        if (gU39Hcg.uYRSwDm) {
            LogUtil.INSTANCE.getClass();
        } else {
            if (!gU39Hcg.eszJ2B0a()) {
                return false;
            }
            String name = cls.getName();
            String name2 = method.getName();
            JQAVH jqavh = gU39Hcg.osx7Pl0E;
            JQAVH jqavh2 = gU39Hcg.qLLw0g;
            String str = gU39Hcg.q1ORKN;
            if (str.length() == 0) {
                str = gU39Hcg.rjljd6i;
            }
            String str2 = name + "#" + name2 + strDUI84 + " zone=" + jqavh + " jniZone=" + jqavh2 + " jniProlog=" + ((Object) str) + " :: " + gU39Hcg.eLbhX59K();
            LogUtil.INSTANCE.getClass();
            Ncz6mJ.xAepMXB(rule, str2);
        }
        return true;
    }

    public static List zDWsfFRp(String className, String methodName) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        try {
            Class<?> cls = Class.forName(className);
            Intrinsics.checkNotNull(cls);
            ArrayList arrayListELbhX59K = eLbhX59K(cls, methodName);
            ArrayList arrayList = new ArrayList();
            int size = arrayListELbhX59K.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayListELbhX59K.get(i10);
                i10++;
                GU39Hcg gU39HcgEszJ2B0a = eszJ2B0a((Method) obj);
                if (gU39HcgEszJ2B0a != null) {
                    arrayList.add(gU39HcgEszJ2B0a);
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.toString();
            logUtil.getClass();
            return CollectionsKt.emptyList();
        }
    }
}
