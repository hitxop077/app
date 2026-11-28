package xg1i86h;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import androidx.collection.ZQB7k;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class H8UuVVi extends AliKj1I {
    public static final Class aXYSYCVY;
    public static final Constructor eLbhX59K;
    public static final Method ivfTYNl;
    public static final Method zDWsfFRp;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            method2 = null;
        }
        eLbhX59K = constructor;
        aXYSYCVY = cls;
        zDWsfFRp = method2;
        ivfTYNl = method;
    }

    private static Object q1ORKN() {
        try {
            return eLbhX59K.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean qLLw0g() {
        return zDWsfFRp != null;
    }

    public static boolean rjljd6i(Object obj, ByteBuffer byteBuffer, int i10, int i11, boolean z10) {
        try {
            return ((Boolean) zDWsfFRp.invoke(obj, byteBuffer, Integer.valueOf(i10), null, Integer.valueOf(i11), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface zPJpxWz(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) aXYSYCVY, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) ivfTYNl.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // xg1i86h.AliKj1I
    public Typeface aXYSYCVY(Context context, CancellationSignal cancellationSignal, sctyryv.W7Cnq5.AAnYcst[] aAnYcstArr, int i10) {
        Object objQ1ORKN = q1ORKN();
        if (objQ1ORKN == null) {
            return null;
        }
        ZQB7k zQB7k = new ZQB7k();
        for (sctyryv.W7Cnq5.AAnYcst aAnYcst : aAnYcstArr) {
            Uri uriIvfTYNl = aAnYcst.ivfTYNl();
            ByteBuffer byteBufferOsx7Pl0E = (ByteBuffer) zQB7k.get(uriIvfTYNl);
            if (byteBufferOsx7Pl0E == null) {
                byteBufferOsx7Pl0E = ItX6BnZf.osx7Pl0E(context, cancellationSignal, uriIvfTYNl);
                zQB7k.put(uriIvfTYNl, byteBufferOsx7Pl0E);
            }
            if (byteBufferOsx7Pl0E == null || !rjljd6i(objQ1ORKN, byteBufferOsx7Pl0E, aAnYcst.zDWsfFRp(), aAnYcst.dUI84(), aAnYcst.oZ7qYn())) {
                return null;
            }
        }
        Typeface typefaceZPJpxWz = zPJpxWz(objQ1ORKN);
        if (typefaceZPJpxWz == null) {
            return null;
        }
        return Typeface.create(typefaceZPJpxWz, i10);
    }

    @Override // xg1i86h.AliKj1I
    public Typeface eszJ2B0a(Context context, z6zhp7pd.N1vNRFSd.RFQ3AA8 rfq3aa8, Resources resources, int i10) {
        Object objQ1ORKN = q1ORKN();
        if (objQ1ORKN == null) {
            return null;
        }
        for (z6zhp7pd.N1vNRFSd.LNd998w lNd998w : rfq3aa8.eszJ2B0a()) {
            ByteBuffer byteBufferAXYSYCVY = ItX6BnZf.aXYSYCVY(context, resources, lNd998w.aXYSYCVY());
            if (byteBufferAXYSYCVY == null || !rjljd6i(objQ1ORKN, byteBufferAXYSYCVY, lNd998w.eLbhX59K(), lNd998w.ivfTYNl(), lNd998w.osx7Pl0E())) {
                return null;
            }
        }
        return zPJpxWz(objQ1ORKN);
    }
}
