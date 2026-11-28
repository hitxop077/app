package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static RFQ3AA8 eLbhX59K = new RFQ3AA8();
    public final Map eszJ2B0a = new HashMap();
    public final Map aXYSYCVY = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Method aXYSYCVY;
        public final int eszJ2B0a;

        public AAnYcst(int i10, Method method) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = method;
            method.setAccessible(true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY.getName().equals(aAnYcst.aXYSYCVY.getName());
        }

        public void eszJ2B0a(RkdvoZ rkdvoZ, VI3TfJlk.MY3jR mY3jR, Object obj) {
            try {
                int i10 = this.eszJ2B0a;
                if (i10 == 0) {
                    this.aXYSYCVY.invoke(obj, null);
                } else if (i10 == 1) {
                    this.aXYSYCVY.invoke(obj, rkdvoZ);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.aXYSYCVY.invoke(obj, rkdvoZ, mY3jR);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public int hashCode() {
            return (this.eszJ2B0a * 31) + this.aXYSYCVY.getName().hashCode();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final Map aXYSYCVY;
        public final Map eszJ2B0a = new HashMap();

        public MY3jR(Map map) {
            this.aXYSYCVY = map;
            for (Map.Entry entry : map.entrySet()) {
                VI3TfJlk.MY3jR mY3jR = (VI3TfJlk.MY3jR) entry.getValue();
                List arrayList = (List) this.eszJ2B0a.get(mY3jR);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.eszJ2B0a.put(mY3jR, arrayList);
                }
                arrayList.add((AAnYcst) entry.getKey());
            }
        }

        public static void aXYSYCVY(List list, RkdvoZ rkdvoZ, VI3TfJlk.MY3jR mY3jR, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((AAnYcst) list.get(size)).eszJ2B0a(rkdvoZ, mY3jR, obj);
                }
            }
        }

        public void eszJ2B0a(RkdvoZ rkdvoZ, VI3TfJlk.MY3jR mY3jR, Object obj) {
            aXYSYCVY((List) this.eszJ2B0a.get(mY3jR), rkdvoZ, mY3jR, obj);
            aXYSYCVY((List) this.eszJ2B0a.get(VI3TfJlk.MY3jR.ON_ANY), rkdvoZ, mY3jR, obj);
        }
    }

    public final Method[] aXYSYCVY(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    public MY3jR eLbhX59K(Class cls) {
        MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get(cls);
        return mY3jR != null ? mY3jR : eszJ2B0a(cls, null);
    }

    public final MY3jR eszJ2B0a(Class cls, Method[] methodArr) {
        int i10;
        MY3jR mY3jRELbhX59K;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (mY3jRELbhX59K = eLbhX59K(superclass)) != null) {
            map.putAll(mY3jRELbhX59K.aXYSYCVY);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : eLbhX59K(cls2).aXYSYCVY.entrySet()) {
                ivfTYNl(map, (AAnYcst) entry.getKey(), (VI3TfJlk.MY3jR) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = aXYSYCVY(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            I1KGSb0S i1KGSb0S = (I1KGSb0S) method.getAnnotation(I1KGSb0S.class);
            if (i1KGSb0S != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!RkdvoZ.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                VI3TfJlk.MY3jR mY3jRValue = i1KGSb0S.value();
                if (parameterTypes.length > 1) {
                    if (!VI3TfJlk.MY3jR.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (mY3jRValue != VI3TfJlk.MY3jR.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                ivfTYNl(map, new AAnYcst(i10, method), mY3jRValue, cls);
                z10 = true;
            }
        }
        MY3jR mY3jR = new MY3jR(map);
        this.eszJ2B0a.put(cls, mY3jR);
        this.aXYSYCVY.put(cls, Boolean.valueOf(z10));
        return mY3jR;
    }

    public final void ivfTYNl(Map map, AAnYcst aAnYcst, VI3TfJlk.MY3jR mY3jR, Class cls) {
        VI3TfJlk.MY3jR mY3jR2 = (VI3TfJlk.MY3jR) map.get(aAnYcst);
        if (mY3jR2 == null || mY3jR == mY3jR2) {
            if (mY3jR2 == null) {
                map.put(aAnYcst, mY3jR);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + aAnYcst.aXYSYCVY.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + mY3jR2 + ", new value " + mY3jR);
    }

    public boolean zDWsfFRp(Class cls) {
        Boolean bool = (Boolean) this.aXYSYCVY.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrAXYSYCVY = aXYSYCVY(cls);
        for (Method method : methodArrAXYSYCVY) {
            if (((I1KGSb0S) method.getAnnotation(I1KGSb0S.class)) != null) {
                eszJ2B0a(cls, methodArrAXYSYCVY);
                return true;
            }
        }
        this.aXYSYCVY.put(cls, Boolean.FALSE);
        return false;
    }
}
