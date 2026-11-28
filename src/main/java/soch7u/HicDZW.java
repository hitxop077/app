package soch7u;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class HicDZW {
    public static volatile boolean eszJ2B0a = true;

    public static Drawable aXYSYCVY(Context context, Context context2, int i10) {
        return eLbhX59K(context, context2, i10, null);
    }

    public static Drawable eLbhX59K(Context context, Context context2, int i10, Resources.Theme theme) {
        try {
            if (eszJ2B0a) {
                return ivfTYNl(context2, i10, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e10) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e10;
            }
            return fc6oya3h.RFQ3AA8.osx7Pl0E(context2, i10);
        } catch (NoClassDefFoundError unused2) {
            eszJ2B0a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return zDWsfFRp(context2, i10, theme);
    }

    public static Drawable eszJ2B0a(Context context, int i10, Resources.Theme theme) {
        return eLbhX59K(context, context, i10, theme);
    }

    public static Drawable ivfTYNl(Context context, int i10, Resources.Theme theme) {
        if (theme != null) {
            nozcevf.LNd998w lNd998w = new nozcevf.LNd998w(context, theme);
            lNd998w.eszJ2B0a(theme.getResources().getConfiguration());
            context = lNd998w;
        }
        return epklhjf.MY3jR.aXYSYCVY(context, i10);
    }

    public static Drawable zDWsfFRp(Context context, int i10, Resources.Theme theme) {
        return z6zhp7pd.GU39Hcg.ivfTYNl(context.getResources(), i10, theme);
    }
}
