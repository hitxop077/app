package nozcevf;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w extends ContextWrapper {
    public static Configuration osx7Pl0E;
    public Resources.Theme aXYSYCVY;
    public LayoutInflater eLbhX59K;
    public int eszJ2B0a;
    public Resources ivfTYNl;
    public Configuration zDWsfFRp;

    public LNd998w(Context context, int i10) {
        super(context);
        this.eszJ2B0a = i10;
    }

    public static boolean ivfTYNl(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (osx7Pl0E == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            osx7Pl0E = configuration2;
        }
        return configuration.equals(osx7Pl0E);
    }

    public final Resources aXYSYCVY() {
        if (this.ivfTYNl == null) {
            Configuration configuration = this.zDWsfFRp;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && ivfTYNl(configuration))) {
                this.ivfTYNl = super.getResources();
            } else {
                this.ivfTYNl = createConfigurationContext(this.zDWsfFRp).getResources();
            }
        }
        return this.ivfTYNl;
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public void eszJ2B0a(Configuration configuration) {
        if (this.ivfTYNl != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.zDWsfFRp != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.zDWsfFRp = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return aXYSYCVY();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.eLbhX59K == null) {
            this.eLbhX59K = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.eLbhX59K;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.aXYSYCVY;
        if (theme != null) {
            return theme;
        }
        if (this.eszJ2B0a == 0) {
            this.eszJ2B0a = phbrmr.HicDZW.Theme_AppCompat_Light;
        }
        zDWsfFRp();
        return this.aXYSYCVY;
    }

    public void osx7Pl0E(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.eszJ2B0a != i10) {
            this.eszJ2B0a = i10;
            zDWsfFRp();
        }
    }

    public final void zDWsfFRp() {
        boolean z10 = this.aXYSYCVY == null;
        if (z10) {
            this.aXYSYCVY = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.aXYSYCVY.setTo(theme);
            }
        }
        osx7Pl0E(this.aXYSYCVY, this.eszJ2B0a, z10);
    }

    public LNd998w(Context context, Resources.Theme theme) {
        super(context);
        this.aXYSYCVY = theme;
    }
}
