package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Qq2TyU2J {
    public static Qq2TyU2J aXYSYCVY(EY5bX eY5bX, Class cls, Method method) {
        GMtmhHQ gMtmhHQAXYSYCVY = GMtmhHQ.aXYSYCVY(eY5bX, cls, method);
        Type genericReturnType = method.getGenericReturnType();
        if (I1KGSb0S.zPJpxWz(genericReturnType)) {
            throw I1KGSb0S.uYRSwDm(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        }
        if (genericReturnType != Void.TYPE) {
            return O5Z56VT6.osx7Pl0E(eY5bX, method, gMtmhHQAXYSYCVY);
        }
        throw I1KGSb0S.uYRSwDm(method, "Service methods cannot return void.", new Object[0]);
    }

    public abstract Object eszJ2B0a(Object obj, Object[] objArr);
}
