package u7rjw8k1;

import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r implements Lazy {
    public O5Z56VT6 gmzPK;
    public final KClass njNibPNp;
    public final Function0 vo5p9AUA;

    public AXWzg4r(KClass navArgsClass, Function0 argumentProducer) {
        Intrinsics.checkNotNullParameter(navArgsClass, "navArgsClass");
        Intrinsics.checkNotNullParameter(argumentProducer, "argumentProducer");
        this.njNibPNp = navArgsClass;
        this.vo5p9AUA = argumentProducer;
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public O5Z56VT6 getValue() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        O5Z56VT6 o5z56vt6 = this.gmzPK;
        if (o5z56vt6 != null) {
            return o5z56vt6;
        }
        Bundle bundle = (Bundle) this.vo5p9AUA.invoke();
        Method method = (Method) JmXmcSi.eszJ2B0a().get(this.njNibPNp);
        if (method == null) {
            Class javaClass = JvmClassMappingKt.getJavaClass(this.njNibPNp);
            Class[] clsArrAXYSYCVY = JmXmcSi.aXYSYCVY();
            method = javaClass.getMethod("fromBundle", (Class[]) Arrays.copyOf(clsArrAXYSYCVY, clsArrAXYSYCVY.length));
            JmXmcSi.eszJ2B0a().put(this.njNibPNp, method);
            Intrinsics.checkNotNullExpressionValue(method, "also(...)");
        }
        Object objInvoke = method.invoke(null, bundle);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type Args of androidx.navigation.NavArgsLazy");
        O5Z56VT6 o5z56vt7 = (O5Z56VT6) objInvoke;
        this.gmzPK = o5z56vt7;
        return o5z56vt7;
    }

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        return this.gmzPK != null;
    }
}
