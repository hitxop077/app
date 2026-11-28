package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZKBAd {
    public static ZKBAd rjljd6i;
    public androidx.collection.ZQB7k aXYSYCVY;
    public RFQ3AA8 dUI84;
    public androidx.collection.AL02fFI eLbhX59K;
    public WeakHashMap eszJ2B0a;
    public TypedValue ivfTYNl;
    public boolean osx7Pl0E;
    public final WeakHashMap zDWsfFRp = new WeakHashMap(0);
    public static final PorterDuff.Mode oZ7qYn = PorterDuff.Mode.SRC_IN;
    public static final MY3jR zPJpxWz = new MY3jR(6);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        Drawable eszJ2B0a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends androidx.collection.H8UuVVi {
        public MY3jR(int i10) {
            super(i10);
        }

        public static int uTIfLNK0(int i10, PorterDuff.Mode mode) {
            return ((i10 + 31) * 31) + mode.hashCode();
        }

        public PorterDuffColorFilter uYRSwDm(int i10, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) zDWsfFRp(Integer.valueOf(uTIfLNK0(i10, mode)));
        }

        public PorterDuffColorFilter yxejkub(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) osx7Pl0E(Integer.valueOf(uTIfLNK0(i10, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        ColorStateList aXYSYCVY(Context context, int i10);

        PorterDuff.Mode eLbhX59K(int i10);

        Drawable eszJ2B0a(ZKBAd zKBAd, Context context, int i10);

        boolean ivfTYNl(Context context, int i10, Drawable drawable);

        boolean zDWsfFRp(Context context, int i10, Drawable drawable);
    }

    public static void bsO5Vo(Drawable drawable, UjGBKKw ujGBKKw, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z10 = ujGBKKw.zDWsfFRp;
            if (z10 || ujGBKKw.eLbhX59K) {
                drawable.setColorFilter(osx7Pl0E(z10 ? ujGBKKw.eszJ2B0a : null, ujGBKKw.eLbhX59K ? ujGBKKw.aXYSYCVY : oZ7qYn, iArr));
            } else {
                drawable.clearColorFilter();
            }
        }
    }

    public static synchronized ZKBAd dUI84() {
        try {
            if (rjljd6i == null) {
                ZKBAd zKBAd = new ZKBAd();
                rjljd6i = zKBAd;
                yxejkub(zKBAd);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return rjljd6i;
    }

    public static boolean mTWLV(Drawable drawable) {
        return (drawable instanceof j7p73.W7Cnq5) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    public static PorterDuffColorFilter osx7Pl0E(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return qLLw0g(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized PorterDuffColorFilter qLLw0g(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterUYRSwDm;
        MY3jR mY3jR = zPJpxWz;
        porterDuffColorFilterUYRSwDm = mY3jR.uYRSwDm(i10, mode);
        if (porterDuffColorFilterUYRSwDm == null) {
            porterDuffColorFilterUYRSwDm = new PorterDuffColorFilter(i10, mode);
            mY3jR.yxejkub(i10, mode, porterDuffColorFilterUYRSwDm);
        }
        return porterDuffColorFilterUYRSwDm;
    }

    public static long zDWsfFRp(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    public final void aXYSYCVY(Context context, int i10, ColorStateList colorStateList) {
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = new WeakHashMap();
        }
        androidx.collection.AL02fFI aL02fFI = (androidx.collection.AL02fFI) this.eszJ2B0a.get(context);
        if (aL02fFI == null) {
            aL02fFI = new androidx.collection.AL02fFI();
            this.eszJ2B0a.put(context, aL02fFI);
        }
        aL02fFI.eszJ2B0a(i10, colorStateList);
    }

    public final void eLbhX59K(Context context) {
        if (this.osx7Pl0E) {
            return;
        }
        this.osx7Pl0E = true;
        Drawable drawableRjljd6i = rjljd6i(context, tjl7b9.MY3jR.abc_vector_test);
        if (drawableRjljd6i == null || !mTWLV(drawableRjljd6i)) {
            this.osx7Pl0E = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    public final synchronized boolean eszJ2B0a(Context context, long j10, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            androidx.collection.Jg4Z0Io9 jg4Z0Io9 = (androidx.collection.Jg4Z0Io9) this.zDWsfFRp.get(context);
            if (jg4Z0Io9 == null) {
                jg4Z0Io9 = new androidx.collection.Jg4Z0Io9();
                this.zDWsfFRp.put(context, jg4Z0Io9);
            }
            jg4Z0Io9.rjljd6i(j10, new WeakReference(constantState));
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final Drawable ivfTYNl(Context context, int i10) {
        if (this.ivfTYNl == null) {
            this.ivfTYNl = new TypedValue();
        }
        TypedValue typedValue = this.ivfTYNl;
        context.getResources().getValue(i10, typedValue, true);
        long jZDWsfFRp = zDWsfFRp(typedValue);
        Drawable drawableOZ7qYn = oZ7qYn(context, jZDWsfFRp);
        if (drawableOZ7qYn != null) {
            return drawableOZ7qYn;
        }
        RFQ3AA8 rfq3aa8 = this.dUI84;
        Drawable drawableEszJ2B0a = rfq3aa8 == null ? null : rfq3aa8.eszJ2B0a(this, context, i10);
        if (drawableEszJ2B0a != null) {
            drawableEszJ2B0a.setChangingConfigurations(typedValue.changingConfigurations);
            eszJ2B0a(context, jZDWsfFRp, drawableEszJ2B0a);
        }
        return drawableEszJ2B0a;
    }

    public synchronized void jAM6dcNA(Context context) {
        androidx.collection.Jg4Z0Io9 jg4Z0Io9 = (androidx.collection.Jg4Z0Io9) this.zDWsfFRp.get(context);
        if (jg4Z0Io9 != null) {
            jg4Z0Io9.eszJ2B0a();
        }
    }

    public final Drawable n84TFkA9(Context context, int i10, boolean z10, Drawable drawable) {
        ColorStateList colorStateListQ1ORKN = q1ORKN(context, i10);
        if (colorStateListQ1ORKN != null) {
            Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawable.mutate());
            kvnq9ju.MY3jR.yxejkub(drawableJAM6dcNA, colorStateListQ1ORKN);
            PorterDuff.Mode modeUYRSwDm = uYRSwDm(i10);
            if (modeUYRSwDm != null) {
                kvnq9ju.MY3jR.mTWLV(drawableJAM6dcNA, modeUYRSwDm);
            }
            return drawableJAM6dcNA;
        }
        RFQ3AA8 rfq3aa8 = this.dUI84;
        if ((rfq3aa8 == null || !rfq3aa8.zDWsfFRp(context, i10, drawable)) && !sMxPLer(context, i10, drawable) && z10) {
            return null;
        }
        return drawable;
    }

    public final synchronized Drawable oZ7qYn(Context context, long j10) {
        androidx.collection.Jg4Z0Io9 jg4Z0Io9 = (androidx.collection.Jg4Z0Io9) this.zDWsfFRp.get(context);
        if (jg4Z0Io9 == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) jg4Z0Io9.zDWsfFRp(j10);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            jg4Z0Io9.uTIfLNK0(j10);
        }
        return null;
    }

    public synchronized void oyaOvpOs(RFQ3AA8 rfq3aa8) {
        this.dUI84 = rfq3aa8;
    }

    public synchronized ColorStateList q1ORKN(Context context, int i10) {
        ColorStateList colorStateListUTIfLNK0;
        colorStateListUTIfLNK0 = uTIfLNK0(context, i10);
        if (colorStateListUTIfLNK0 == null) {
            RFQ3AA8 rfq3aa8 = this.dUI84;
            colorStateListUTIfLNK0 = rfq3aa8 == null ? null : rfq3aa8.aXYSYCVY(context, i10);
            if (colorStateListUTIfLNK0 != null) {
                aXYSYCVY(context, i10, colorStateListUTIfLNK0);
            }
        }
        return colorStateListUTIfLNK0;
    }

    public final Drawable rJCQt16(Context context, int i10) {
        int next;
        androidx.collection.ZQB7k zQB7k = this.aXYSYCVY;
        if (zQB7k == null || zQB7k.isEmpty()) {
            return null;
        }
        androidx.collection.AL02fFI aL02fFI = this.eLbhX59K;
        if (aL02fFI != null) {
            String str = (String) aL02fFI.ivfTYNl(i10);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.aXYSYCVY.get(str) == null)) {
                return null;
            }
        } else {
            this.eLbhX59K = new androidx.collection.AL02fFI();
        }
        if (this.ivfTYNl == null) {
            this.ivfTYNl = new TypedValue();
        }
        TypedValue typedValue = this.ivfTYNl;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        long jZDWsfFRp = zDWsfFRp(typedValue);
        Drawable drawableOZ7qYn = oZ7qYn(context, jZDWsfFRp);
        if (drawableOZ7qYn != null) {
            return drawableOZ7qYn;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.eLbhX59K.eszJ2B0a(i10, name);
                AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(name);
                if (aAnYcst != null) {
                    drawableOZ7qYn = aAnYcst.eszJ2B0a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableOZ7qYn != null) {
                    drawableOZ7qYn.setChangingConfigurations(typedValue.changingConfigurations);
                    eszJ2B0a(context, jZDWsfFRp, drawableOZ7qYn);
                }
            } catch (Exception unused) {
            }
        }
        if (drawableOZ7qYn == null) {
            this.eLbhX59K.eszJ2B0a(i10, "appcompat_skip_skip");
        }
        return drawableOZ7qYn;
    }

    public synchronized Drawable rjljd6i(Context context, int i10) {
        return zPJpxWz(context, i10, false);
    }

    public synchronized Drawable rtsRj(Context context, ZQB7k zQB7k, int i10) {
        try {
            Drawable drawableRJCQt16 = rJCQt16(context, i10);
            if (drawableRJCQt16 == null) {
                drawableRJCQt16 = zQB7k.eszJ2B0a(i10);
            }
            if (drawableRJCQt16 == null) {
                return null;
            }
            return n84TFkA9(context, i10, false, drawableRJCQt16);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean sMxPLer(Context context, int i10, Drawable drawable) {
        RFQ3AA8 rfq3aa8 = this.dUI84;
        return rfq3aa8 != null && rfq3aa8.ivfTYNl(context, i10, drawable);
    }

    public final ColorStateList uTIfLNK0(Context context, int i10) {
        androidx.collection.AL02fFI aL02fFI;
        WeakHashMap weakHashMap = this.eszJ2B0a;
        if (weakHashMap == null || (aL02fFI = (androidx.collection.AL02fFI) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) aL02fFI.ivfTYNl(i10);
    }

    public PorterDuff.Mode uYRSwDm(int i10) {
        RFQ3AA8 rfq3aa8 = this.dUI84;
        if (rfq3aa8 == null) {
            return null;
        }
        return rfq3aa8.eLbhX59K(i10);
    }

    public synchronized Drawable zPJpxWz(Context context, int i10, boolean z10) {
        Drawable drawableRJCQt16;
        try {
            eLbhX59K(context);
            drawableRJCQt16 = rJCQt16(context, i10);
            if (drawableRJCQt16 == null) {
                drawableRJCQt16 = ivfTYNl(context, i10);
            }
            if (drawableRJCQt16 == null) {
                drawableRJCQt16 = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
            }
            if (drawableRJCQt16 != null) {
                drawableRJCQt16 = n84TFkA9(context, i10, z10, drawableRJCQt16);
            }
            if (drawableRJCQt16 != null) {
                RkdvoZ.aXYSYCVY(drawableRJCQt16);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return drawableRJCQt16;
    }

    public static void yxejkub(ZKBAd zKBAd) {
    }
}
