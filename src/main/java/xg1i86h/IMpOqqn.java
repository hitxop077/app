package xg1i86h;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class IMpOqqn extends AliKj1I {
    public static int uYRSwDm(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // xg1i86h.AliKj1I
    public Typeface aXYSYCVY(Context context, CancellationSignal cancellationSignal, sctyryv.W7Cnq5.AAnYcst[] aAnYcstArr, int i10) {
        try {
            FontFamily fontFamilyQLLw0g = qLLw0g(cancellationSignal, aAnYcstArr, context.getContentResolver());
            if (fontFamilyQLLw0g == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyQLLw0g).setStyle(rjljd6i(fontFamilyQLLw0g, i10).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // xg1i86h.AliKj1I
    public Typeface eLbhX59K(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyQLLw0g = qLLw0g(cancellationSignal, (sctyryv.W7Cnq5.AAnYcst[]) list.get(0), contentResolver);
            if (fontFamilyQLLw0g == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyQLLw0g);
            for (int i11 = 1; i11 < list.size(); i11++) {
                FontFamily fontFamilyQLLw0g2 = qLLw0g(cancellationSignal, (sctyryv.W7Cnq5.AAnYcst[]) list.get(i11), contentResolver);
                if (fontFamilyQLLw0g2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyQLLw0g2);
                }
            }
            return customFallbackBuilder.setStyle(rjljd6i(fontFamilyQLLw0g, i10).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // xg1i86h.AliKj1I
    public Typeface eszJ2B0a(Context context, z6zhp7pd.N1vNRFSd.RFQ3AA8 rfq3aa8, Resources resources, int i10) {
        try {
            FontFamily.Builder builder = null;
            for (z6zhp7pd.N1vNRFSd.LNd998w lNd998w : rfq3aa8.eszJ2B0a()) {
                try {
                    Font fontBuild = new Font.Builder(resources, lNd998w.aXYSYCVY()).setWeight(lNd998w.ivfTYNl()).setSlant(lNd998w.osx7Pl0E() ? 1 : 0).setTtcIndex(lNd998w.eLbhX59K()).setFontVariationSettings(lNd998w.zDWsfFRp()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(rjljd6i(fontFamilyBuild, i10).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // xg1i86h.AliKj1I
    public Typeface ivfTYNl(Context context, Resources resources, int i10, String str, int i11) {
        try {
            Font fontBuild = new Font.Builder(resources, i10).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // xg1i86h.AliKj1I
    public sctyryv.W7Cnq5.AAnYcst oZ7qYn(sctyryv.W7Cnq5.AAnYcst[] aAnYcstArr, int i10) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    public final Font q1ORKN(CancellationSignal cancellationSignal, sctyryv.W7Cnq5.AAnYcst aAnYcst, ContentResolver contentResolver) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(aAnYcst.ivfTYNl(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(aAnYcst.dUI84()).setSlant(aAnYcst.oZ7qYn() ? 1 : 0).setTtcIndex(aAnYcst.zDWsfFRp());
                if (!TextUtils.isEmpty(aAnYcst.osx7Pl0E())) {
                    ttcIndex.setFontVariationSettings(aAnYcst.osx7Pl0E());
                }
                Font fontBuild = ttcIndex.build();
                parcelFileDescriptorOpenFileDescriptor.close();
                return fontBuild;
            } catch (Throwable th2) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public FontFamily qLLw0g(CancellationSignal cancellationSignal, sctyryv.W7Cnq5.AAnYcst[] aAnYcstArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (sctyryv.W7Cnq5.AAnYcst aAnYcst : aAnYcstArr) {
            Font fontZPJpxWz = zPJpxWz(cancellationSignal, aAnYcst, contentResolver);
            if (fontZPJpxWz != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontZPJpxWz);
                } else {
                    builder.addFont(fontZPJpxWz);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public final Font rjljd6i(FontFamily fontFamily, int i10) {
        FontStyle fontStyle = new FontStyle((i10 & 1) != 0 ? 700 : 400, (i10 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iUYRSwDm = uYRSwDm(fontStyle, font.getStyle());
        for (int i11 = 1; i11 < fontFamily.getSize(); i11++) {
            Font font2 = fontFamily.getFont(i11);
            int iUYRSwDm2 = uYRSwDm(fontStyle, font2.getStyle());
            if (iUYRSwDm2 < iUYRSwDm) {
                font = font2;
                iUYRSwDm = iUYRSwDm2;
            }
        }
        return font;
    }

    public Font uTIfLNK0(sctyryv.W7Cnq5.AAnYcst aAnYcst) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    public final Font zPJpxWz(CancellationSignal cancellationSignal, sctyryv.W7Cnq5.AAnYcst aAnYcst, ContentResolver contentResolver) {
        return aAnYcst.rjljd6i() ? uTIfLNK0(aAnYcst) : q1ORKN(cancellationSignal, aAnYcst, contentResolver);
    }
}
