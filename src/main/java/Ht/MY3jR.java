package Ht;

import android.os.Build;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: Ht.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0075MY3jR implements InvocationHandler {
        public final Object eszJ2B0a;

        public C0075MY3jR(Object obj) {
            this.eszJ2B0a = obj;
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            return obj instanceof C0075MY3jR ? this.eszJ2B0a.equals(((C0075MY3jR) obj).eszJ2B0a) : this.eszJ2B0a.equals(obj);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return MY3jR.zDWsfFRp(method, this.eszJ2B0a.getClass().getClassLoader()).invoke(this.eszJ2B0a, objArr);
            } catch (InvocationTargetException e10) {
                throw e10.getTargetException();
            } catch (ReflectiveOperationException e11) {
                throw new RuntimeException("Reflection failed for method " + method, e11);
            }
        }
    }

    public static boolean aXYSYCVY(Collection collection, String str) {
        if (collection.contains(str)) {
            return true;
        }
        if (!ivfTYNl()) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(":dev");
        return collection.contains(sb2.toString());
    }

    public static InvocationHandler eLbhX59K(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C0075MY3jR(obj);
    }

    public static Object eszJ2B0a(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(MY3jR.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static boolean ivfTYNl() {
        String str = Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }

    public static Method zDWsfFRp(Method method, ClassLoader classLoader) throws ClassNotFoundException {
        return Class.forName(method.getDeclaringClass().getName(), true, classLoader).getDeclaredMethod(method.getName(), method.getParameterTypes());
    }
}
