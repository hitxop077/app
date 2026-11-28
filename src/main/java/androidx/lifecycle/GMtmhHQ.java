package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GMtmhHQ {
    public static final GMtmhHQ eszJ2B0a = new GMtmhHQ();
    public static final Map aXYSYCVY = new HashMap();
    public static final Map eLbhX59K = new HashMap();

    public static final String eLbhX59K(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return StringsKt.replace$default(className, ".", "_", false, 4, (Object) null) + "_LifecycleAdapter";
    }

    public static final XR9Xco osx7Pl0E(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        boolean z10 = object instanceof XR9Xco;
        boolean z11 = object instanceof N1vNRFSd;
        if (z10 && z11) {
            return new XbU7b((N1vNRFSd) object, (XR9Xco) object);
        }
        if (z11) {
            return new XbU7b((N1vNRFSd) object, null);
        }
        if (z10) {
            return (XR9Xco) object;
        }
        Class<?> cls = object.getClass();
        GMtmhHQ gMtmhHQ = eszJ2B0a;
        if (gMtmhHQ.zDWsfFRp(cls) != 2) {
            return new QLaNltKD(object);
        }
        Object obj = eLbhX59K.get(cls);
        Intrinsics.checkNotNull(obj);
        List list = (List) obj;
        if (list.size() == 1) {
            return new B7egvu(gMtmhHQ.eszJ2B0a((Constructor) list.get(0), object));
        }
        int size = list.size();
        VVpVRy[] vVpVRyArr = new VVpVRy[size];
        for (int i10 = 0; i10 < size; i10++) {
            vVpVRyArr[i10] = eszJ2B0a.eszJ2B0a((Constructor) list.get(i10), object);
        }
        return new LNd998w(vVpVRyArr);
    }

    public final Constructor aXYSYCVY(Class cls) {
        try {
            Package r10 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r10 != null ? r10.getName() : "";
            Intrinsics.checkNotNull(name);
            if (name.length() != 0) {
                Intrinsics.checkNotNull(canonicalName);
                canonicalName = canonicalName.substring(name.length() + 1);
                Intrinsics.checkNotNullExpressionValue(canonicalName, "substring(...)");
            }
            Intrinsics.checkNotNull(canonicalName);
            String strELbhX59K = eLbhX59K(canonicalName);
            if (name.length() != 0) {
                strELbhX59K = name + '.' + strELbhX59K;
            }
            Class<?> cls2 = Class.forName(strELbhX59K);
            Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final int dUI84(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorAXYSYCVY = aXYSYCVY(cls);
        if (constructorAXYSYCVY != null) {
            eLbhX59K.put(cls, CollectionsKt.listOf(constructorAXYSYCVY));
            return 2;
        }
        if (RFQ3AA8.eLbhX59K.zDWsfFRp(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (ivfTYNl(superclass)) {
            Intrinsics.checkNotNull(superclass);
            if (zDWsfFRp(superclass) == 1) {
                return 1;
            }
            Object obj = eLbhX59K.get(superclass);
            Intrinsics.checkNotNull(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Iterator it2 = ArrayIteratorKt.iterator(cls.getInterfaces());
        while (it2.hasNext()) {
            Class cls2 = (Class) it2.next();
            if (ivfTYNl(cls2)) {
                Intrinsics.checkNotNull(cls2);
                if (zDWsfFRp(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = eLbhX59K.get(cls2);
                Intrinsics.checkNotNull(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        eLbhX59K.put(cls, arrayList);
        return 2;
    }

    public final VVpVRy eszJ2B0a(Constructor constructor, Object obj) {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            Intrinsics.checkNotNull(objNewInstance);
            return (VVpVRy) objNewInstance;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    public final boolean ivfTYNl(Class cls) {
        return cls != null && LksRT6.class.isAssignableFrom(cls);
    }

    public final int zDWsfFRp(Class cls) {
        Map map = aXYSYCVY;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iDUI84 = dUI84(cls);
        map.put(cls, Integer.valueOf(iDUI84));
        return iDUI84;
    }
}
