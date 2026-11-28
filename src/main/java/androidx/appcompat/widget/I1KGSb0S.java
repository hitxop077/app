package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class I1KGSb0S extends ContextWrapper {
    public static final Object eLbhX59K = new Object();
    public static ArrayList zDWsfFRp;
    public final Resources.Theme aXYSYCVY;
    public final Resources eszJ2B0a;

    public I1KGSb0S(Context context) {
        super(context);
        if (!ZQB7k.eLbhX59K()) {
            this.eszJ2B0a = new QChIE25g(this, context.getResources());
            this.aXYSYCVY = null;
            return;
        }
        ZQB7k zQB7k = new ZQB7k(this, context.getResources());
        this.eszJ2B0a = zQB7k;
        Resources.Theme themeNewTheme = zQB7k.newTheme();
        this.aXYSYCVY = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    public static Context aXYSYCVY(Context context) {
        if (!eszJ2B0a(context)) {
            return context;
        }
        synchronized (eLbhX59K) {
            try {
                ArrayList arrayList = zDWsfFRp;
                if (arrayList == null) {
                    zDWsfFRp = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) zDWsfFRp.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            zDWsfFRp.remove(size);
                        }
                    }
                    for (int size2 = zDWsfFRp.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) zDWsfFRp.get(size2);
                        I1KGSb0S i1KGSb0S = weakReference2 != null ? (I1KGSb0S) weakReference2.get() : null;
                        if (i1KGSb0S != null && i1KGSb0S.getBaseContext() == context) {
                            return i1KGSb0S;
                        }
                    }
                }
                I1KGSb0S i1KGSb0S2 = new I1KGSb0S(context);
                zDWsfFRp.add(new WeakReference(i1KGSb0S2));
                return i1KGSb0S2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean eszJ2B0a(Context context) {
        return ((context instanceof I1KGSb0S) || (context.getResources() instanceof QChIE25g) || (context.getResources() instanceof ZQB7k) || !ZQB7k.eLbhX59K()) ? false : true;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.eszJ2B0a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.eszJ2B0a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.aXYSYCVY;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.aXYSYCVY;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
