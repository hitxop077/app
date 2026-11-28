package xg1i86h;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XR9Xco extends AliKj1I {
    public static Class aXYSYCVY = null;
    public static Constructor eLbhX59K = null;
    public static Method ivfTYNl = null;
    public static boolean osx7Pl0E = false;
    public static Method zDWsfFRp;

    public static void q1ORKN() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (osx7Pl0E) {
            return;
        }
        osx7Pl0E = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        eLbhX59K = constructor;
        aXYSYCVY = cls;
        zDWsfFRp = method2;
        ivfTYNl = method;
    }

    public static boolean rjljd6i(Object obj, String str, int i10, boolean z10) throws NoSuchMethodException {
        q1ORKN();
        try {
            return ((Boolean) zDWsfFRp.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static Object uTIfLNK0() throws NoSuchMethodException {
        q1ORKN();
        try {
            return eLbhX59K.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static Typeface zPJpxWz(Object obj) throws NoSuchMethodException {
        q1ORKN();
        try {
            Object objNewInstance = Array.newInstance((Class<?>) aXYSYCVY, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) ivfTYNl.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // xg1i86h.AliKj1I
    public Typeface aXYSYCVY(Context context, CancellationSignal cancellationSignal, sctyryv.W7Cnq5.AAnYcst[] aAnYcstArr, int i10) {
        Typeface typefaceZDWsfFRp;
        if (aAnYcstArr.length < 1) {
            return null;
        }
        sctyryv.W7Cnq5.AAnYcst aAnYcstOZ7qYn = oZ7qYn(aAnYcstArr, i10);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(aAnYcstOZ7qYn.ivfTYNl(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                File fileQLLw0g = qLLw0g(parcelFileDescriptorOpenFileDescriptor);
                if (fileQLLw0g == null || !fileQLLw0g.canRead()) {
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        typefaceZDWsfFRp = super.zDWsfFRp(context, fileInputStream);
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } else {
                    typefaceZDWsfFRp = Typeface.createFromFile(fileQLLw0g);
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceZDWsfFRp;
            } catch (Throwable th4) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // xg1i86h.AliKj1I
    public Typeface eszJ2B0a(Context context, z6zhp7pd.N1vNRFSd.RFQ3AA8 rfq3aa8, Resources resources, int i10) throws NoSuchMethodException {
        Object objUTIfLNK0 = uTIfLNK0();
        for (z6zhp7pd.N1vNRFSd.LNd998w lNd998w : rfq3aa8.eszJ2B0a()) {
            File fileIvfTYNl = ItX6BnZf.ivfTYNl(context);
            if (fileIvfTYNl == null) {
                return null;
            }
            try {
                if (!ItX6BnZf.eLbhX59K(fileIvfTYNl, resources, lNd998w.aXYSYCVY())) {
                    return null;
                }
                if (!rjljd6i(objUTIfLNK0, fileIvfTYNl.getPath(), lNd998w.ivfTYNl(), lNd998w.osx7Pl0E())) {
                    return null;
                }
                fileIvfTYNl.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileIvfTYNl.delete();
            }
        }
        return zPJpxWz(objUTIfLNK0);
    }

    public final File qLLw0g(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }
}
