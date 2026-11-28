package retrofit2;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Gyx10a {
    public static Constructor eszJ2B0a;

    public static Object eszJ2B0a(Method method, Class cls, Object obj, Object[] objArr) throws NoSuchMethodException {
        Constructor declaredConstructor = eszJ2B0a;
        if (declaredConstructor == null) {
            declaredConstructor = Bv3FS.eszJ2B0a().getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            eszJ2B0a = declaredConstructor;
        }
        return VVpVRy.eszJ2B0a(declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }
}
