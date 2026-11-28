package xg1i86h;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AliKj1I {
    public ConcurrentHashMap eszJ2B0a = new ConcurrentHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        boolean aXYSYCVY(Object obj);

        int eszJ2B0a(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements AAnYcst {
        public MY3jR() {
        }

        @Override // xg1i86h.AliKj1I.AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public int eszJ2B0a(sctyryv.W7Cnq5.AAnYcst aAnYcst) {
            return aAnYcst.dUI84();
        }

        @Override // xg1i86h.AliKj1I.AAnYcst
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public boolean aXYSYCVY(sctyryv.W7Cnq5.AAnYcst aAnYcst) {
            return aAnYcst.oZ7qYn();
        }
    }

    public static Object dUI84(Object[] objArr, int i10, boolean z10, AAnYcst aAnYcst) {
        Object obj = null;
        int i11 = IntCompanionObject.MAX_VALUE;
        for (Object obj2 : objArr) {
            int iAbs = (Math.abs(aAnYcst.eszJ2B0a(obj2) - i10) * 2) + (aAnYcst.aXYSYCVY(obj2) == z10 ? 0 : 1);
            if (obj == null || i11 > iAbs) {
                obj = obj2;
                i11 = iAbs;
            }
        }
        return obj;
    }

    public static Object osx7Pl0E(Object[] objArr, int i10, AAnYcst aAnYcst) {
        return dUI84(objArr, (i10 & 1) == 0 ? 400 : 700, (i10 & 2) != 0, aAnYcst);
    }

    public abstract Typeface aXYSYCVY(Context context, CancellationSignal cancellationSignal, sctyryv.W7Cnq5.AAnYcst[] aAnYcstArr, int i10);

    public Typeface eLbhX59K(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public abstract Typeface eszJ2B0a(Context context, z6zhp7pd.N1vNRFSd.RFQ3AA8 rfq3aa8, Resources resources, int i10);

    public Typeface ivfTYNl(Context context, Resources resources, int i10, String str, int i11) {
        File fileIvfTYNl = ItX6BnZf.ivfTYNl(context);
        if (fileIvfTYNl == null) {
            return null;
        }
        try {
            if (ItX6BnZf.eLbhX59K(fileIvfTYNl, resources, i10)) {
                return Typeface.createFromFile(fileIvfTYNl.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileIvfTYNl.delete();
        }
    }

    public sctyryv.W7Cnq5.AAnYcst oZ7qYn(sctyryv.W7Cnq5.AAnYcst[] aAnYcstArr, int i10) {
        return (sctyryv.W7Cnq5.AAnYcst) osx7Pl0E(aAnYcstArr, i10, new MY3jR());
    }

    public Typeface zDWsfFRp(Context context, InputStream inputStream) {
        File fileIvfTYNl = ItX6BnZf.ivfTYNl(context);
        if (fileIvfTYNl == null) {
            return null;
        }
        try {
            if (ItX6BnZf.zDWsfFRp(fileIvfTYNl, inputStream)) {
                return Typeface.createFromFile(fileIvfTYNl.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileIvfTYNl.delete();
        }
    }
}
