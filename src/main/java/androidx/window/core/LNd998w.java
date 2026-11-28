package androidx.window.core;

import android.app.Activity;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public final ClassLoader eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void dispose();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements InvocationHandler {
        public final Function1 aXYSYCVY;
        public final KClass eszJ2B0a;

        public MY3jR(KClass clazz, Function1 consumer) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            this.eszJ2B0a = clazz;
            this.aXYSYCVY = consumer;
        }

        public final boolean aXYSYCVY(Method method, Object[] objArr) {
            return Intrinsics.areEqual(method.getName(), "accept") && objArr != null && objArr.length == 1;
        }

        public final boolean eLbhX59K(Method method, Object[] objArr) {
            return Intrinsics.areEqual(method.getName(), SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS) && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1;
        }

        public final void eszJ2B0a(Object parameter) {
            Intrinsics.checkNotNullParameter(parameter, "parameter");
            this.aXYSYCVY.invoke(parameter);
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            Intrinsics.checkNotNullParameter(method, "method");
            if (aXYSYCVY(method, objArr)) {
                eszJ2B0a(KClasses.cast(this.eszJ2B0a, objArr != null ? objArr[0] : null));
                return Unit.INSTANCE;
            }
            if (eLbhX59K(method, objArr)) {
                return Boolean.valueOf(obj == (objArr != null ? objArr[0] : null));
            }
            if (zDWsfFRp(method, objArr)) {
                return Integer.valueOf(this.aXYSYCVY.hashCode());
            }
            if (ivfTYNl(method, objArr)) {
                return this.aXYSYCVY.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }

        public final boolean ivfTYNl(Method method, Object[] objArr) {
            return Intrinsics.areEqual(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null;
        }

        public final boolean zDWsfFRp(Method method, Object[] objArr) {
            return Intrinsics.areEqual(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AAnYcst {
        public final /* synthetic */ Object aXYSYCVY;
        public final /* synthetic */ Object eLbhX59K;
        public final /* synthetic */ Method eszJ2B0a;

        public RFQ3AA8(Method method, Object obj, Object obj2) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = obj;
            this.eLbhX59K = obj2;
        }

        @Override // androidx.window.core.LNd998w.AAnYcst
        public void dispose() throws IllegalAccessException, InvocationTargetException {
            this.eszJ2B0a.invoke(this.aXYSYCVY, this.eLbhX59K);
        }
    }

    public LNd998w(ClassLoader loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.eszJ2B0a = loader;
    }

    public final Class aXYSYCVY() {
        try {
            return zDWsfFRp();
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public final AAnYcst eLbhX59K(Object obj, KClass clazz, String addMethodName, String removeMethodName, Activity activity, Function1 consumer) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(addMethodName, "addMethodName");
        Intrinsics.checkNotNullParameter(removeMethodName, "removeMethodName");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Object objEszJ2B0a = eszJ2B0a(clazz, consumer);
        obj.getClass().getMethod(addMethodName, Activity.class, zDWsfFRp()).invoke(obj, activity, objEszJ2B0a);
        return new RFQ3AA8(obj.getClass().getMethod(removeMethodName, zDWsfFRp()), obj, objEszJ2B0a);
    }

    public final Object eszJ2B0a(KClass kClass, Function1 function1) {
        Object objNewProxyInstance = Proxy.newProxyInstance(this.eszJ2B0a, new Class[]{zDWsfFRp()}, new MY3jR(kClass, function1));
        Intrinsics.checkNotNullExpressionValue(objNewProxyInstance, "newProxyInstance(...)");
        return objNewProxyInstance;
    }

    public final Class zDWsfFRp() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.eszJ2B0a.loadClass("java.util.function.Consumer");
        Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }
}
