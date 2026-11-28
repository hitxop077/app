package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public final androidx.window.core.LNd998w aXYSYCVY;
    public final androidx.window.AAnYcst eLbhX59K;
    public final ClassLoader eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x005a  */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
            boolean z10;
            Class clsRjljd6i = N1vNRFSd.this.rjljd6i();
            Method method = clsRjljd6i.getMethod("getBounds", null);
            Method method2 = clsRjljd6i.getMethod("getType", null);
            Method method3 = clsRjljd6i.getMethod("getState", null);
            k6ytgm0.MY3jR mY3jR = k6ytgm0.MY3jR.eszJ2B0a;
            Intrinsics.checkNotNull(method);
            if (mY3jR.eLbhX59K(method, Reflection.getOrCreateKotlinClass(Rect.class)) && mY3jR.zDWsfFRp(method)) {
                Intrinsics.checkNotNull(method2);
                Class cls = Integer.TYPE;
                if (mY3jR.eLbhX59K(method2, Reflection.getOrCreateKotlinClass(cls)) && mY3jR.zDWsfFRp(method2)) {
                    Intrinsics.checkNotNull(method3);
                    if (mY3jR.eLbhX59K(method3, Reflection.getOrCreateKotlinClass(cls)) && mY3jR.zDWsfFRp(method3)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public LNd998w() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0041  */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
            boolean z10;
            Class clsAXYSYCVY = N1vNRFSd.this.aXYSYCVY.aXYSYCVY();
            if (clsAXYSYCVY == null) {
                return Boolean.FALSE;
            }
            Class clsQ1ORKN = N1vNRFSd.this.q1ORKN();
            Method method = clsQ1ORKN.getMethod("addWindowLayoutInfoListener", Activity.class, clsAXYSYCVY);
            Method method2 = clsQ1ORKN.getMethod("removeWindowLayoutInfoListener", clsAXYSYCVY);
            k6ytgm0.MY3jR mY3jR = k6ytgm0.MY3jR.eszJ2B0a;
            Intrinsics.checkNotNull(method);
            if (mY3jR.zDWsfFRp(method)) {
                Intrinsics.checkNotNull(method2);
                if (mY3jR.zDWsfFRp(method2)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0058  */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
            boolean z10;
            Class clsOZ7qYn = N1vNRFSd.this.oZ7qYn();
            Method method = clsOZ7qYn.getMethod("getType", null);
            Class cls = Integer.TYPE;
            Method method2 = clsOZ7qYn.getMethod("hasProperty", cls);
            Method method3 = clsOZ7qYn.getMethod("hasProperties", int[].class);
            k6ytgm0.MY3jR mY3jR = k6ytgm0.MY3jR.eszJ2B0a;
            Intrinsics.checkNotNull(method);
            if (mY3jR.zDWsfFRp(method) && mY3jR.aXYSYCVY(method, cls)) {
                Intrinsics.checkNotNull(method2);
                if (mY3jR.zDWsfFRp(method2)) {
                    Class cls2 = Boolean.TYPE;
                    if (mY3jR.aXYSYCVY(method2, cls2)) {
                        Intrinsics.checkNotNull(method3);
                        if (mY3jR.zDWsfFRp(method3) && mY3jR.aXYSYCVY(method3, cls2)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.window.layout.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0723N1vNRFSd extends Lambda implements Function0 {
        public C0723N1vNRFSd() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0036  */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
            boolean z10;
            Class clsQ1ORKN = N1vNRFSd.this.q1ORKN();
            Method method = clsQ1ORKN.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
            Method method2 = clsQ1ORKN.getMethod("removeWindowLayoutInfoListener", Consumer.class);
            k6ytgm0.MY3jR mY3jR = k6ytgm0.MY3jR.eszJ2B0a;
            Intrinsics.checkNotNull(method);
            if (mY3jR.zDWsfFRp(method)) {
                Intrinsics.checkNotNull(method2);
                if (mY3jR.zDWsfFRp(method2)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() throws NoSuchMethodException {
            Method method = N1vNRFSd.this.q1ORKN().getMethod("getSupportedWindowFeatures", null);
            k6ytgm0.MY3jR mY3jR = k6ytgm0.MY3jR.eszJ2B0a;
            Intrinsics.checkNotNull(method);
            return Boolean.valueOf(mY3jR.zDWsfFRp(method) && mY3jR.aXYSYCVY(method, N1vNRFSd.this.zPJpxWz()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function0 {
        public W7Cnq5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
            Method method = N1vNRFSd.this.eLbhX59K.eLbhX59K().getMethod("getWindowLayoutComponent", null);
            Class clsQ1ORKN = N1vNRFSd.this.q1ORKN();
            k6ytgm0.MY3jR mY3jR = k6ytgm0.MY3jR.eszJ2B0a;
            Intrinsics.checkNotNull(method);
            return Boolean.valueOf(mY3jR.zDWsfFRp(method) && mY3jR.aXYSYCVY(method, clsQ1ORKN));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        public XbU7b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() throws NoSuchMethodException {
            Method method = N1vNRFSd.this.zPJpxWz().getMethod("getDisplayFoldFeatures", null);
            Type genericReturnType = method.getGenericReturnType();
            Intrinsics.checkNotNull(genericReturnType, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
            boolean z10 = false;
            Type type = ((ParameterizedType) genericReturnType).getActualTypeArguments()[0];
            Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<*>");
            Class cls = (Class) type;
            k6ytgm0.MY3jR mY3jR = k6ytgm0.MY3jR.eszJ2B0a;
            Intrinsics.checkNotNull(method);
            if (mY3jR.zDWsfFRp(method) && mY3jR.aXYSYCVY(method, List.class) && Intrinsics.areEqual(cls, N1vNRFSd.this.oZ7qYn())) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    public N1vNRFSd(ClassLoader loader, androidx.window.core.LNd998w consumerAdapter) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(consumerAdapter, "consumerAdapter");
        this.eszJ2B0a = loader;
        this.aXYSYCVY = consumerAdapter;
        this.eLbhX59K = new androidx.window.AAnYcst(loader);
    }

    public final boolean bsO5Vo() {
        return this.eLbhX59K.osx7Pl0E() && sMxPLer() && rJCQt16();
    }

    public final boolean dUI84() {
        int iEszJ2B0a;
        if (!bsO5Vo() || (iEszJ2B0a = androidx.window.core.N1vNRFSd.eszJ2B0a.eszJ2B0a()) < 1) {
            return false;
        }
        if (iEszJ2B0a == 1) {
            return uTIfLNK0();
        }
        return iEszJ2B0a < 5 ? uYRSwDm() : yxejkub();
    }

    public final boolean jAM6dcNA() {
        return k6ytgm0.MY3jR.ivfTYNl("WindowLayoutComponent#getSupportedWindowFeatures is not valid", new RFQ3AA8());
    }

    public final boolean mTWLV() {
        return k6ytgm0.MY3jR.ivfTYNl("DisplayFoldFeature is not valid", new MY3jR());
    }

    public final boolean n84TFkA9() {
        return k6ytgm0.MY3jR.ivfTYNl("SupportedWindowFeatures is not valid", new XbU7b());
    }

    public final Class oZ7qYn() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.eszJ2B0a.loadClass("androidx.window.extensions.layout.DisplayFoldFeature");
        Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    public final boolean oyaOvpOs() {
        return k6ytgm0.MY3jR.ivfTYNl("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new C0723N1vNRFSd());
    }

    public final Class q1ORKN() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.eszJ2B0a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
        Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    public final WindowLayoutComponent qLLw0g() {
        if (!dUI84()) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public final boolean rJCQt16() {
        return k6ytgm0.MY3jR.ivfTYNl("FoldingFeature class is not valid", new AAnYcst());
    }

    public final Class rjljd6i() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.eszJ2B0a.loadClass("androidx.window.extensions.layout.FoldingFeature");
        Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    public final boolean rtsRj() {
        return k6ytgm0.MY3jR.ivfTYNl("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new LNd998w());
    }

    public final boolean sMxPLer() {
        return k6ytgm0.MY3jR.ivfTYNl("WindowExtensions#getWindowLayoutComponent is not valid", new W7Cnq5());
    }

    public final boolean uTIfLNK0() {
        return rtsRj();
    }

    public final boolean uYRSwDm() {
        return uTIfLNK0() && oyaOvpOs();
    }

    public final boolean yxejkub() {
        return uYRSwDm() && mTWLV() && n84TFkA9() && jAM6dcNA();
    }

    public final Class zPJpxWz() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.eszJ2B0a.loadClass("androidx.window.extensions.layout.SupportedWindowFeatures");
        Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }
}
