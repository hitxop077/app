package p234hj;

import android.view.View;
import net.one97.storefront.customviews.PriceRangeSeekBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static int aXYSYCVY(int i10) {
        return (i10 & PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK) >> 8;
    }

    public static void eLbhX59K(View view, Runnable runnable) {
        zDWsfFRp(view, runnable);
    }

    public static int eszJ2B0a(int i10) {
        return aXYSYCVY(i10);
    }

    public static void zDWsfFRp(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
