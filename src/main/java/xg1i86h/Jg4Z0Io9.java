package xg1i86h;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Jg4Z0Io9 {
    public static final androidx.collection.H8UuVVi aXYSYCVY;
    public static Paint eLbhX59K;
    public static final AliKj1I eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR extends sctyryv.W7Cnq5.RFQ3AA8 {
        public z6zhp7pd.GU39Hcg.XbU7b eszJ2B0a;

        public MY3jR(z6zhp7pd.GU39Hcg.XbU7b xbU7b) {
            this.eszJ2B0a = xbU7b;
        }

        @Override // sctyryv.W7Cnq5.RFQ3AA8
        public void aXYSYCVY(Typeface typeface) {
            z6zhp7pd.GU39Hcg.XbU7b xbU7b = this.eszJ2B0a;
            if (xbU7b != null) {
                xbU7b.dUI84(typeface);
            }
        }

        @Override // sctyryv.W7Cnq5.RFQ3AA8
        public void eszJ2B0a(int i10) {
            z6zhp7pd.GU39Hcg.XbU7b xbU7b = this.eszJ2B0a;
            if (xbU7b != null) {
                xbU7b.osx7Pl0E(i10);
            }
        }
    }

    static {
        zsspz4.MY3jR.eLbhX59K("TypefaceCompat static init");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            eszJ2B0a = new PGzD6265();
        } else if (i10 >= 29) {
            eszJ2B0a = new IMpOqqn();
        } else if (i10 >= 28) {
            eszJ2B0a = new RkdvoZ();
        } else if (i10 >= 26) {
            eszJ2B0a = new LksRT6();
        } else if (H8UuVVi.qLLw0g()) {
            eszJ2B0a = new H8UuVVi();
        } else {
            eszJ2B0a = new XR9Xco();
        }
        aXYSYCVY = new androidx.collection.H8UuVVi(16);
        eLbhX59K = null;
        zsspz4.MY3jR.osx7Pl0E();
    }

    public static Typeface aXYSYCVY(Context context, CancellationSignal cancellationSignal, sctyryv.W7Cnq5.AAnYcst[] aAnYcstArr, int i10) {
        zsspz4.MY3jR.eLbhX59K("TypefaceCompat.createFromFontInfo");
        try {
            return eszJ2B0a.aXYSYCVY(context, cancellationSignal, aAnYcstArr, i10);
        } finally {
            zsspz4.MY3jR.osx7Pl0E();
        }
    }

    public static Typeface dUI84(Resources resources, int i10, String str, int i11, int i12) {
        return (Typeface) aXYSYCVY.zDWsfFRp(osx7Pl0E(resources, i10, str, i11, i12));
    }

    public static Typeface eLbhX59K(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        zsspz4.MY3jR.eLbhX59K("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return eszJ2B0a.eLbhX59K(context, cancellationSignal, list, i10);
        } finally {
            zsspz4.MY3jR.osx7Pl0E();
        }
    }

    public static Typeface eszJ2B0a(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface ivfTYNl(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceIvfTYNl = eszJ2B0a.ivfTYNl(context, resources, i10, str, i12);
        if (typefaceIvfTYNl != null) {
            aXYSYCVY.osx7Pl0E(osx7Pl0E(resources, i10, str, i11, i12), typefaceIvfTYNl);
        }
        return typefaceIvfTYNl;
    }

    public static Typeface oZ7qYn(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    public static String osx7Pl0E(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    public static Typeface rjljd6i(z6zhp7pd.N1vNRFSd.C2393N1vNRFSd c2393N1vNRFSd) {
        FontFamily fontFamilyBuild;
        Typeface typefaceOZ7qYn;
        String strELbhX59K = c2393N1vNRFSd.eLbhX59K();
        if (!TextUtils.isEmpty(strELbhX59K) && (typefaceOZ7qYn = oZ7qYn(strELbhX59K)) != null) {
            return typefaceOZ7qYn;
        }
        List listAXYSYCVY = c2393N1vNRFSd.aXYSYCVY();
        if (listAXYSYCVY.size() == 1) {
            return oZ7qYn(((sctyryv.N1vNRFSd) listAXYSYCVY.get(0)).oZ7qYn());
        }
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        for (int i10 = 0; i10 < listAXYSYCVY.size(); i10++) {
            if (oZ7qYn(((sctyryv.N1vNRFSd) listAXYSYCVY.get(i10)).oZ7qYn()) == null) {
                return null;
            }
        }
        Typeface.CustomFallbackBuilder customFallbackBuilderEszJ2B0a = null;
        for (int i11 = 0; i11 < listAXYSYCVY.size(); i11++) {
            sctyryv.N1vNRFSd n1vNRFSd = (sctyryv.N1vNRFSd) listAXYSYCVY.get(i11);
            if (i11 == listAXYSYCVY.size() - 1 && TextUtils.isEmpty(n1vNRFSd.rjljd6i())) {
                customFallbackBuilderEszJ2B0a.setSystemFallback(n1vNRFSd.oZ7qYn());
                break;
            }
            Font fontZPJpxWz = zPJpxWz(oZ7qYn(n1vNRFSd.oZ7qYn()));
            if (fontZPJpxWz == null) {
                n1vNRFSd.oZ7qYn();
                return null;
            }
            if (TextUtils.isEmpty(n1vNRFSd.rjljd6i())) {
                try {
                    Lx1jI.eszJ2B0a();
                    Bv3FS.eszJ2B0a();
                    fontFamilyBuild = HicDZW.eszJ2B0a(JmXmcSi.eszJ2B0a(fontZPJpxWz).setFontVariationSettings(n1vNRFSd.rjljd6i()).build()).build();
                } catch (IOException unused) {
                    return null;
                }
            } else {
                fontFamilyBuild = HicDZW.eszJ2B0a(fontZPJpxWz).build();
            }
            if (customFallbackBuilderEszJ2B0a == null) {
                customFallbackBuilderEszJ2B0a = JQAVH.eszJ2B0a(fontFamilyBuild);
            } else {
                customFallbackBuilderEszJ2B0a.addCustomFallback(fontFamilyBuild);
            }
        }
        return customFallbackBuilderEszJ2B0a.build();
    }

    public static Typeface zDWsfFRp(Context context, z6zhp7pd.N1vNRFSd.AAnYcst aAnYcst, Resources resources, int i10, String str, int i11, int i12, z6zhp7pd.GU39Hcg.XbU7b xbU7b, Handler handler, boolean z10) {
        Typeface typefaceEszJ2B0a;
        if (aAnYcst instanceof z6zhp7pd.N1vNRFSd.C2393N1vNRFSd) {
            z6zhp7pd.N1vNRFSd.C2393N1vNRFSd c2393N1vNRFSd = (z6zhp7pd.N1vNRFSd.C2393N1vNRFSd) aAnYcst;
            Typeface typefaceRjljd6i = rjljd6i(c2393N1vNRFSd);
            if (typefaceRjljd6i != null) {
                if (xbU7b != null) {
                    xbU7b.zDWsfFRp(typefaceRjljd6i, handler);
                }
                aXYSYCVY.osx7Pl0E(osx7Pl0E(resources, i10, str, i11, i12), typefaceRjljd6i);
                return typefaceRjljd6i;
            }
            typefaceEszJ2B0a = sctyryv.W7Cnq5.eLbhX59K(context, c2393N1vNRFSd.aXYSYCVY(), i12, !z10 ? xbU7b != null : c2393N1vNRFSd.eszJ2B0a() != 0, z10 ? c2393N1vNRFSd.zDWsfFRp() : -1, z6zhp7pd.GU39Hcg.XbU7b.ivfTYNl(handler), new MY3jR(xbU7b));
        } else {
            typefaceEszJ2B0a = eszJ2B0a.eszJ2B0a(context, (z6zhp7pd.N1vNRFSd.RFQ3AA8) aAnYcst, resources, i12);
            if (xbU7b != null) {
                if (typefaceEszJ2B0a != null) {
                    xbU7b.zDWsfFRp(typefaceEszJ2B0a, handler);
                } else {
                    xbU7b.eLbhX59K(-3, handler);
                }
            }
        }
        if (typefaceEszJ2B0a != null) {
            aXYSYCVY.osx7Pl0E(osx7Pl0E(resources, i10, str, i11, i12), typefaceEszJ2B0a);
        }
        return typefaceEszJ2B0a;
    }

    public static Font zPJpxWz(Typeface typeface) {
        if (eLbhX59K == null) {
            eLbhX59K = new Paint();
        }
        eLbhX59K.setTextSize(10.0f);
        eLbhX59K.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, eLbhX59K);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
