package xg1i86h;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LksRT6 extends XR9Xco {
    public final Class dUI84;
    public final Constructor oZ7qYn;
    public final Method q1ORKN;
    public final Method qLLw0g;
    public final Method rjljd6i;
    public final Method uTIfLNK0;
    public final Method zPJpxWz;

    public LksRT6() {
        Class clsSMxPLer;
        Constructor constructorC1pvtY;
        Method methodOyaOvpOs;
        Method methodN84TFkA9;
        Method methodEImdmIyv;
        Method methodRtsRj;
        Method methodBsO5Vo;
        try {
            clsSMxPLer = sMxPLer();
            constructorC1pvtY = c1pvtY(clsSMxPLer);
            methodOyaOvpOs = oyaOvpOs(clsSMxPLer);
            methodN84TFkA9 = n84TFkA9(clsSMxPLer);
            methodEImdmIyv = eImdmIyv(clsSMxPLer);
            methodRtsRj = rtsRj(clsSMxPLer);
            methodBsO5Vo = bsO5Vo(clsSMxPLer);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            clsSMxPLer = null;
            constructorC1pvtY = null;
            methodOyaOvpOs = null;
            methodN84TFkA9 = null;
            methodEImdmIyv = null;
            methodRtsRj = null;
            methodBsO5Vo = null;
        }
        this.dUI84 = clsSMxPLer;
        this.oZ7qYn = constructorC1pvtY;
        this.rjljd6i = methodOyaOvpOs;
        this.zPJpxWz = methodN84TFkA9;
        this.qLLw0g = methodEImdmIyv;
        this.q1ORKN = methodRtsRj;
        this.uTIfLNK0 = methodBsO5Vo;
    }

    @Override // xg1i86h.XR9Xco, xg1i86h.AliKj1I
    public Typeface aXYSYCVY(Context context, CancellationSignal cancellationSignal, sctyryv.W7Cnq5.AAnYcst[] aAnYcstArr, int i10) {
        Typeface typefaceZPJpxWz;
        Object obj;
        if (aAnYcstArr.length < 1) {
            return null;
        }
        if (!jAM6dcNA()) {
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
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(aAnYcstOZ7qYn.dUI84()).setItalic(aAnYcstOZ7qYn.oZ7qYn()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th2) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map mapOZ7qYn = ItX6BnZf.oZ7qYn(context, aAnYcstArr, cancellationSignal);
        Object objUTIfLNK0 = uTIfLNK0();
        if (objUTIfLNK0 == null) {
            return null;
        }
        int length = aAnYcstArr.length;
        int i11 = 0;
        boolean z10 = false;
        while (i11 < length) {
            sctyryv.W7Cnq5.AAnYcst aAnYcst = aAnYcstArr[i11];
            ByteBuffer byteBuffer = (ByteBuffer) mapOZ7qYn.get(aAnYcst.ivfTYNl());
            if (byteBuffer == null) {
                obj = objUTIfLNK0;
            } else {
                boolean zMTWLV = mTWLV(objUTIfLNK0, byteBuffer, aAnYcst.zDWsfFRp(), aAnYcst.dUI84(), aAnYcst.oZ7qYn() ? 1 : 0);
                obj = objUTIfLNK0;
                if (!zMTWLV) {
                    uYRSwDm(obj);
                    return null;
                }
                z10 = true;
            }
            i11++;
            objUTIfLNK0 = obj;
            z10 = z10;
        }
        Object obj2 = objUTIfLNK0;
        if (!z10) {
            uYRSwDm(obj2);
            return null;
        }
        if (rJCQt16(obj2) && (typefaceZPJpxWz = zPJpxWz(obj2)) != null) {
            return Typeface.create(typefaceZPJpxWz, i10);
        }
        return null;
    }

    public Method bsO5Vo(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    public Constructor c1pvtY(Class cls) {
        return cls.getConstructor(null);
    }

    public Method eImdmIyv(Class cls) {
        return cls.getMethod("freeze", null);
    }

    @Override // xg1i86h.AliKj1I
    public /* bridge */ /* synthetic */ Typeface eLbhX59K(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        return super.eLbhX59K(context, cancellationSignal, list, i10);
    }

    @Override // xg1i86h.XR9Xco, xg1i86h.AliKj1I
    public Typeface eszJ2B0a(Context context, z6zhp7pd.N1vNRFSd.RFQ3AA8 rfq3aa8, Resources resources, int i10) {
        if (!jAM6dcNA()) {
            return super.eszJ2B0a(context, rfq3aa8, resources, i10);
        }
        Object objUTIfLNK0 = uTIfLNK0();
        if (objUTIfLNK0 == null) {
            return null;
        }
        z6zhp7pd.N1vNRFSd.LNd998w[] lNd998wArrEszJ2B0a = rfq3aa8.eszJ2B0a();
        int length = lNd998wArrEszJ2B0a.length;
        int i11 = 0;
        while (i11 < length) {
            z6zhp7pd.N1vNRFSd.LNd998w lNd998w = lNd998wArrEszJ2B0a[i11];
            Context context2 = context;
            if (!yxejkub(context2, objUTIfLNK0, lNd998w.eszJ2B0a(), lNd998w.eLbhX59K(), lNd998w.ivfTYNl(), lNd998w.osx7Pl0E() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(lNd998w.zDWsfFRp()))) {
                uYRSwDm(objUTIfLNK0);
                return null;
            }
            i11++;
            context = context2;
        }
        if (rJCQt16(objUTIfLNK0)) {
            return zPJpxWz(objUTIfLNK0);
        }
        return null;
    }

    @Override // xg1i86h.AliKj1I
    public Typeface ivfTYNl(Context context, Resources resources, int i10, String str, int i11) {
        if (!jAM6dcNA()) {
            return super.ivfTYNl(context, resources, i10, str, i11);
        }
        Object objUTIfLNK0 = uTIfLNK0();
        if (objUTIfLNK0 == null) {
            return null;
        }
        if (!yxejkub(context, objUTIfLNK0, str, 0, -1, -1, null)) {
            uYRSwDm(objUTIfLNK0);
            return null;
        }
        if (rJCQt16(objUTIfLNK0)) {
            return zPJpxWz(objUTIfLNK0);
        }
        return null;
    }

    public final boolean jAM6dcNA() {
        return this.rjljd6i != null;
    }

    public final boolean mTWLV(Object obj, ByteBuffer byteBuffer, int i10, int i11, int i12) {
        try {
            return ((Boolean) this.zPJpxWz.invoke(obj, byteBuffer, Integer.valueOf(i10), null, Integer.valueOf(i11), Integer.valueOf(i12))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method n84TFkA9(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public Method oyaOvpOs(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    public final boolean rJCQt16(Object obj) {
        try {
            return ((Boolean) this.qLLw0g.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method rtsRj(Class cls) {
        return cls.getMethod("abortCreation", null);
    }

    public Class sMxPLer() {
        return Class.forName("android.graphics.FontFamily");
    }

    public final Object uTIfLNK0() {
        try {
            return this.oZ7qYn.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public final void uYRSwDm(Object obj) {
        try {
            this.q1ORKN.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean yxejkub(Context context, Object obj, String str, int i10, int i11, int i12, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.rjljd6i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface zPJpxWz(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.dUI84, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.uTIfLNK0.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }
}
