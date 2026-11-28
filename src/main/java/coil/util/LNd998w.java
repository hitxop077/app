package coil.util;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.RkdvoZ;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static final Drawable aXYSYCVY(Resources resources, int i10, Resources.Theme theme) {
        Drawable drawableIvfTYNl = z6zhp7pd.GU39Hcg.ivfTYNl(resources, i10, theme);
        if (drawableIvfTYNl != null) {
            return drawableIvfTYNl;
        }
        throw new IllegalStateException(("Invalid resource ID: " + i10).toString());
    }

    public static final androidx.lifecycle.VI3TfJlk eLbhX59K(Context context) {
        Object baseContext = context;
        while (!(baseContext instanceof RkdvoZ)) {
            if (!(baseContext instanceof ContextWrapper)) {
                return null;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        return ((RkdvoZ) baseContext).getLifecycle();
    }

    public static final Drawable eszJ2B0a(Context context, int i10) {
        Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(context, i10);
        if (drawableAXYSYCVY != null) {
            return drawableAXYSYCVY;
        }
        throw new IllegalStateException(("Invalid resource ID: " + i10).toString());
    }

    public static final boolean ivfTYNl(Context context, String str) {
        return fc6oya3h.RFQ3AA8.eszJ2B0a(context, str) == 0;
    }

    public static final Drawable zDWsfFRp(Context context, Resources resources, int i10) throws XmlPullParserException, IOException {
        XmlResourceParser xml = resources.getXml(i10);
        int next = xml.next();
        while (next != 2 && next != 1) {
            next = xml.next();
        }
        if (next == 2) {
            return aXYSYCVY(resources, i10, context.getTheme());
        }
        throw new XmlPullParserException("No start tag found.");
    }
}
