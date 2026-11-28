package xg1i86h;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RkdvoZ extends LksRT6 {
    @Override // xg1i86h.LksRT6
    public Method bsO5Vo(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // xg1i86h.LksRT6
    public Typeface zPJpxWz(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.dUI84, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.uTIfLNK0.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }
}
