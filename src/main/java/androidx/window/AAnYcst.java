package androidx.window;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final ClassLoader eszJ2B0a;

    /* JADX INFO: renamed from: androidx.window.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0720AAnYcst extends Lambda implements Function0 {
        public C0720AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
            Method declaredMethod = AAnYcst.this.zDWsfFRp().getDeclaredMethod("getWindowExtensions", null);
            Class clsELbhX59K = AAnYcst.this.eLbhX59K();
            k6ytgm0.MY3jR mY3jR = k6ytgm0.MY3jR.eszJ2B0a;
            Intrinsics.checkNotNull(declaredMethod);
            return Boolean.valueOf(mY3jR.aXYSYCVY(declaredMethod, clsELbhX59K) && mY3jR.zDWsfFRp(declaredMethod));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Class<?> invoke() throws ClassNotFoundException {
            Class<?> clsLoadClass = AAnYcst.this.eszJ2B0a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
            Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
    }

    public AAnYcst(ClassLoader loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.eszJ2B0a = loader;
    }

    public final Class eLbhX59K() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.eszJ2B0a.loadClass("androidx.window.extensions.WindowExtensions");
        Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    public final boolean ivfTYNl() {
        return k6ytgm0.MY3jR.eszJ2B0a.eszJ2B0a(new MY3jR());
    }

    public final boolean osx7Pl0E() {
        return ivfTYNl() && k6ytgm0.MY3jR.ivfTYNl("WindowExtensionsProvider#getWindowExtensions is not valid", new C0720AAnYcst());
    }

    public final Class zDWsfFRp() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.eszJ2B0a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
        Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }
}
