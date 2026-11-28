package nozcevf;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import phbrmr.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public Context eszJ2B0a;

    public MY3jR(Context context) {
        this.eszJ2B0a = context;
    }

    public static MY3jR aXYSYCVY(Context context) {
        return new MY3jR(context);
    }

    public boolean dUI84() {
        return this.eszJ2B0a.getResources().getBoolean(phbrmr.AAnYcst.abc_action_bar_embed_tabs);
    }

    public int eLbhX59K() {
        return this.eszJ2B0a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public boolean eszJ2B0a() {
        return this.eszJ2B0a.getApplicationInfo().targetSdkVersion < 14;
    }

    public int ivfTYNl() {
        return this.eszJ2B0a.getResources().getDimensionPixelSize(phbrmr.LNd998w.abc_action_bar_stacked_tab_max_width);
    }

    public boolean oZ7qYn() {
        return true;
    }

    public int osx7Pl0E() {
        TypedArray typedArrayObtainStyledAttributes = this.eszJ2B0a.obtainStyledAttributes(null, JQAVH.ActionBar, phbrmr.MY3jR.actionBarStyle, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(JQAVH.ActionBar_height, 0);
        Resources resources = this.eszJ2B0a.getResources();
        if (!dUI84()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(phbrmr.LNd998w.abc_action_bar_stacked_max_height));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public int zDWsfFRp() {
        Configuration configuration = this.eszJ2B0a.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600) {
            return 5;
        }
        if (i10 > 960 && i11 > 720) {
            return 5;
        }
        if (i10 > 720 && i11 > 960) {
            return 5;
        }
        if (i10 >= 500) {
            return 4;
        }
        if (i10 > 640 && i11 > 480) {
            return 4;
        }
        if (i10 <= 480 || i11 <= 640) {
            return i10 >= 360 ? 3 : 2;
        }
        return 4;
    }
}
