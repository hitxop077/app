package coil3.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static final Context aXYSYCVY(Context context) {
        return context.getApplicationContext();
    }

    public static final long dUI84(Context context) {
        int largeMemoryClass;
        try {
            Object objQ1ORKN = fc6oya3h.RFQ3AA8.q1ORKN(context, ActivityManager.class);
            Intrinsics.checkNotNull(objQ1ORKN);
            ActivityManager activityManager = (ActivityManager) objQ1ORKN;
            largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
        } catch (Exception unused) {
            largeMemoryClass = 256;
        }
        return ((long) largeMemoryClass) * 1048576;
    }

    public static final Drawable eLbhX59K(Context context, int i10) {
        Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(context, i10);
        if (drawableAXYSYCVY != null) {
            return drawableAXYSYCVY;
        }
        throw new IllegalStateException(("Invalid resource ID: " + i10).toString());
    }

    public static final double eszJ2B0a(Context context) {
        try {
            Object objQ1ORKN = fc6oya3h.RFQ3AA8.q1ORKN(context, ActivityManager.class);
            Intrinsics.checkNotNull(objQ1ORKN);
            return ((ActivityManager) objQ1ORKN).isLowRamDevice() ? 0.15d : 0.2d;
        } catch (Exception unused) {
            return 0.2d;
        }
    }

    public static final androidx.lifecycle.VI3TfJlk ivfTYNl(Context context) {
        Object baseContext = context;
        while (!(baseContext instanceof androidx.lifecycle.RkdvoZ)) {
            if (!(baseContext instanceof ContextWrapper)) {
                return null;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        return ((androidx.lifecycle.RkdvoZ) baseContext).getLifecycle();
    }

    public static final Drawable osx7Pl0E(Context context, Resources resources, int i10) throws XmlPullParserException, IOException {
        XmlResourceParser xml = resources.getXml(i10);
        int next = xml.next();
        while (next != 2 && next != 1) {
            next = xml.next();
        }
        if (next == 2) {
            return zDWsfFRp(resources, i10, context.getTheme());
        }
        throw new XmlPullParserException("No start tag found.");
    }

    public static final Drawable zDWsfFRp(Resources resources, int i10, Resources.Theme theme) {
        Drawable drawableIvfTYNl = z6zhp7pd.GU39Hcg.ivfTYNl(resources, i10, theme);
        if (drawableIvfTYNl != null) {
            return drawableIvfTYNl;
        }
        throw new IllegalStateException(("Invalid resource ID: " + i10).toString());
    }
}
