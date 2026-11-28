package z6zhp7pd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import xg1i86h.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg {
    public static final ThreadLocal eszJ2B0a = new ThreadLocal();
    public static final WeakHashMap aXYSYCVY = new WeakHashMap(0);
    public static final Object eLbhX59K = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static ColorStateList eszJ2B0a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColorStateList(i10, theme);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public final Configuration aXYSYCVY;
        public final int eLbhX59K;
        public final ColorStateList eszJ2B0a;

        public LNd998w(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.eszJ2B0a = colorStateList;
            this.aXYSYCVY = configuration;
            this.eLbhX59K = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static Drawable aXYSYCVY(Resources resources, int i10, int i11, Resources.Theme theme) {
            return resources.getDrawableForDensity(i10, i11, theme);
        }

        public static Drawable eszJ2B0a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getDrawable(i10, theme);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public final Resources.Theme aXYSYCVY;
        public final Resources eszJ2B0a;

        public N1vNRFSd(Resources resources, Resources.Theme theme) {
            this.eszJ2B0a = resources;
            this.aXYSYCVY = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && N1vNRFSd.class == obj.getClass()) {
                N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
                if (this.eszJ2B0a.equals(n1vNRFSd.eszJ2B0a) && wodoxfe.LNd998w.eszJ2B0a(this.aXYSYCVY, n1vNRFSd.aXYSYCVY)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return wodoxfe.LNd998w.aXYSYCVY(this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 {
        public static float eszJ2B0a(Resources resources, int i10) {
            return resources.getFloat(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class W7Cnq5 {

        /* JADX INFO: compiled from: Obfuscated */
        public static class AAnYcst {
            public static void eszJ2B0a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR {
            public static Method aXYSYCVY;
            public static boolean eLbhX59K;
            public static final Object eszJ2B0a = new Object();

            public static void eszJ2B0a(Resources.Theme theme) {
                synchronized (eszJ2B0a) {
                    if (!eLbhX59K) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            aXYSYCVY = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException unused) {
                        }
                        eLbhX59K = true;
                    }
                    Method method = aXYSYCVY;
                    if (method != null) {
                        try {
                            method.invoke(theme, null);
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                            aXYSYCVY = null;
                        }
                    }
                }
            }
        }

        public static void eszJ2B0a(Resources.Theme theme) {
            if (Build.VERSION.SDK_INT >= 29) {
                AAnYcst.eszJ2B0a(theme);
            } else {
                MY3jR.eszJ2B0a(theme);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b {
        public static Handler ivfTYNl(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public abstract void dUI84(Typeface typeface);

        public final void eLbhX59K(final int i10, Handler handler) {
            ivfTYNl(handler).post(new Runnable() { // from class: z6zhp7pd.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.osx7Pl0E(i10);
                }
            });
        }

        public abstract void osx7Pl0E(int i10);

        public final void zDWsfFRp(final Typeface typeface, Handler handler) {
            ivfTYNl(handler).post(new Runnable() { // from class: z6zhp7pd.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.dUI84(typeface);
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.eLbhX59K == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.content.res.ColorStateList aXYSYCVY(z6zhp7pd.GU39Hcg.N1vNRFSd r5, int r6) {
        /*
            java.lang.Object r0 = z6zhp7pd.GU39Hcg.eLbhX59K
            monitor-enter(r0)
            java.util.WeakHashMap r1 = z6zhp7pd.GU39Hcg.aXYSYCVY     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L32
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L45
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L32
            if (r2 <= 0) goto L45
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L32
            z6zhp7pd.GU39Hcg$LNd998w r2 = (z6zhp7pd.GU39Hcg.LNd998w) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L45
            android.content.res.Configuration r3 = r2.aXYSYCVY     // Catch: java.lang.Throwable -> L32
            android.content.res.Resources r4 = r5.eszJ2B0a     // Catch: java.lang.Throwable -> L32
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L42
            android.content.res.Resources$Theme r5 = r5.aXYSYCVY     // Catch: java.lang.Throwable -> L32
            if (r5 != 0) goto L34
            int r3 = r2.eLbhX59K     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L3e
            goto L34
        L32:
            r5 = move-exception
            goto L48
        L34:
            if (r5 == 0) goto L42
            int r3 = r2.eLbhX59K     // Catch: java.lang.Throwable -> L32
            int r5 = r5.hashCode()     // Catch: java.lang.Throwable -> L32
            if (r3 != r5) goto L42
        L3e:
            android.content.res.ColorStateList r5 = r2.eszJ2B0a     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return r5
        L42:
            r1.remove(r6)     // Catch: java.lang.Throwable -> L32
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            r5 = 0
            return r5
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: z6zhp7pd.GU39Hcg.aXYSYCVY(z6zhp7pd.GU39Hcg$N1vNRFSd, int):android.content.res.ColorStateList");
    }

    public static float dUI84(Resources resources, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return RFQ3AA8.eszJ2B0a(resources, i10);
        }
        TypedValue typedValueQLLw0g = qLLw0g();
        resources.getValue(i10, typedValueQLLw0g, true);
        if (typedValueQLLw0g.type == 4) {
            return typedValueQLLw0g.getFloat();
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i10) + " type #0x" + Integer.toHexString(typedValueQLLw0g.type) + " is not valid");
    }

    public static Typeface eLbhX59K(Context context, int i10) {
        if (context.isRestricted()) {
            return null;
        }
        return uYRSwDm(context, i10, new TypedValue(), 0, null, null, false, true);
    }

    public static void eszJ2B0a(N1vNRFSd n1vNRFSd, int i10, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (eLbhX59K) {
            try {
                WeakHashMap weakHashMap = aXYSYCVY;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(n1vNRFSd);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(n1vNRFSd, sparseArray);
                }
                sparseArray.append(i10, new LNd998w(colorStateList, n1vNRFSd.eszJ2B0a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Drawable ivfTYNl(Resources resources, int i10, Resources.Theme theme) {
        return MY3jR.eszJ2B0a(resources, i10, theme);
    }

    public static Typeface oZ7qYn(Context context, int i10) {
        if (context.isRestricted()) {
            return null;
        }
        return uYRSwDm(context, i10, new TypedValue(), 0, null, null, false, false);
    }

    public static Drawable osx7Pl0E(Resources resources, int i10, int i11, Resources.Theme theme) {
        return MY3jR.aXYSYCVY(resources, i10, i11, theme);
    }

    public static ColorStateList q1ORKN(Resources resources, int i10, Resources.Theme theme) {
        if (uTIfLNK0(resources, i10)) {
            return null;
        }
        try {
            return z6zhp7pd.RFQ3AA8.eszJ2B0a(resources, resources.getXml(i10), theme);
        } catch (Exception unused) {
            return null;
        }
    }

    public static TypedValue qLLw0g() {
        ThreadLocal threadLocal = eszJ2B0a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static Typeface rjljd6i(Context context, int i10, TypedValue typedValue, int i11, XbU7b xbU7b) {
        if (context.isRestricted()) {
            return null;
        }
        return uYRSwDm(context, i10, typedValue, i11, xbU7b, null, true, false);
    }

    public static boolean uTIfLNK0(Resources resources, int i10) {
        TypedValue typedValueQLLw0g = qLLw0g();
        resources.getValue(i10, typedValueQLLw0g, true);
        int i11 = typedValueQLLw0g.type;
        return i11 >= 28 && i11 <= 31;
    }

    public static Typeface uYRSwDm(Context context, int i10, TypedValue typedValue, int i11, XbU7b xbU7b, Handler handler, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        Typeface typefaceYxejkub = yxejkub(context, resources, typedValue, i10, i11, xbU7b, handler, z10, z11);
        if (typefaceYxejkub != null || xbU7b != null || z11) {
            return typefaceYxejkub;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }

    public static Typeface yxejkub(Context context, Resources resources, TypedValue typedValue, int i10, int i11, XbU7b xbU7b, Handler handler, boolean z10, boolean z11) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (xbU7b != null) {
                xbU7b.eLbhX59K(-3, handler);
            }
            return null;
        }
        Typeface typefaceDUI84 = Jg4Z0Io9.dUI84(resources, i10, string, typedValue.assetCookie, i11);
        if (typefaceDUI84 != null) {
            if (xbU7b != null) {
                xbU7b.zDWsfFRp(typefaceDUI84, handler);
            }
            return typefaceDUI84;
        }
        if (z11) {
            return null;
        }
        try {
            if (string.toLowerCase().endsWith(".xml")) {
                z6zhp7pd.N1vNRFSd.AAnYcst aAnYcstAXYSYCVY = z6zhp7pd.N1vNRFSd.aXYSYCVY(resources.getXml(i10), resources);
                if (aAnYcstAXYSYCVY != null) {
                    return Jg4Z0Io9.zDWsfFRp(context, aAnYcstAXYSYCVY, resources, i10, string, typedValue.assetCookie, i11, xbU7b, handler, z10);
                }
                if (xbU7b != null) {
                    xbU7b.eLbhX59K(-3, handler);
                }
                return null;
            }
            Typeface typefaceIvfTYNl = Jg4Z0Io9.ivfTYNl(context, resources, i10, string, typedValue.assetCookie, i11);
            if (xbU7b != null) {
                if (typefaceIvfTYNl != null) {
                    xbU7b.zDWsfFRp(typefaceIvfTYNl, handler);
                    return typefaceIvfTYNl;
                }
                xbU7b.eLbhX59K(-3, handler);
            }
            return typefaceIvfTYNl;
        } catch (IOException | XmlPullParserException unused) {
            if (xbU7b != null) {
                xbU7b.eLbhX59K(-3, handler);
            }
            return null;
        }
    }

    public static ColorStateList zDWsfFRp(Resources resources, int i10, Resources.Theme theme) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(resources, theme);
        ColorStateList colorStateListAXYSYCVY = aXYSYCVY(n1vNRFSd, i10);
        if (colorStateListAXYSYCVY != null) {
            return colorStateListAXYSYCVY;
        }
        ColorStateList colorStateListQ1ORKN = q1ORKN(resources, i10, theme);
        if (colorStateListQ1ORKN == null) {
            return AAnYcst.eszJ2B0a(resources, i10, theme);
        }
        eszJ2B0a(n1vNRFSd, i10, colorStateListQ1ORKN, theme);
        return colorStateListQ1ORKN;
    }

    public static void zPJpxWz(Context context, int i10, XbU7b xbU7b, Handler handler) {
        wodoxfe.HicDZW.dUI84(xbU7b);
        if (context.isRestricted()) {
            xbU7b.eLbhX59K(-4, handler);
        } else {
            uYRSwDm(context, i10, new TypedValue(), 0, xbU7b, handler, false, false);
        }
    }
}
