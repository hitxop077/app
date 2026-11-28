package retrofit2;

import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RkdvoZ {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends RkdvoZ {
        @Override // retrofit2.RkdvoZ
        public Object aXYSYCVY(Method method, Class cls, Object obj, Object[] objArr) {
            return Gyx10a.eszJ2B0a(method, cls, obj, objArr);
        }

        @Override // retrofit2.RkdvoZ
        public boolean eLbhX59K(Method method) {
            return method.isDefault();
        }

        @Override // retrofit2.RkdvoZ
        public String eszJ2B0a(Method method, int i10) {
            Parameter parameter = method.getParameters()[i10];
            if (!parameter.isNamePresent()) {
                return super.eszJ2B0a(method, i10);
            }
            return "parameter '" + parameter.getName() + '\'';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RkdvoZ {
        @Override // retrofit2.RkdvoZ
        public Object aXYSYCVY(Method method, Class cls, Object obj, Object[] objArr) {
            if (Build.VERSION.SDK_INT >= 26) {
                return Gyx10a.eszJ2B0a(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }

        @Override // retrofit2.RkdvoZ
        public boolean eLbhX59K(Method method) {
            return method.isDefault();
        }
    }

    public Object aXYSYCVY(Method method, Class cls, Object obj, Object[] objArr) {
        throw new AssertionError();
    }

    public boolean eLbhX59K(Method method) {
        return false;
    }

    public String eszJ2B0a(Method method, int i10) {
        return "parameter #" + (i10 + 1);
    }
}
