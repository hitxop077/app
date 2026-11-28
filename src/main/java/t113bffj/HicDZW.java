package t113bffj;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW {
    public final int aXYSYCVY;
    public final Context eLbhX59K;
    public final int eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        public final DisplayMetrics eszJ2B0a;

        public AAnYcst(DisplayMetrics displayMetrics) {
            this.eszJ2B0a = displayMetrics;
        }

        @Override // t113bffj.HicDZW.RFQ3AA8
        public int aXYSYCVY() {
            return this.eszJ2B0a.widthPixels;
        }

        @Override // t113bffj.HicDZW.RFQ3AA8
        public int eszJ2B0a() {
            return this.eszJ2B0a.heightPixels;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final int rjljd6i;
        public ActivityManager aXYSYCVY;
        public RFQ3AA8 eLbhX59K;
        public final Context eszJ2B0a;
        public float ivfTYNl;
        public float zDWsfFRp = 2.0f;
        public float osx7Pl0E = 0.4f;
        public float dUI84 = 0.33f;
        public int oZ7qYn = 4194304;

        static {
            rjljd6i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public MY3jR(Context context) {
            this.ivfTYNl = rjljd6i;
            this.eszJ2B0a = context;
            this.aXYSYCVY = (ActivityManager) context.getSystemService("activity");
            this.eLbhX59K = new AAnYcst(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !HicDZW.ivfTYNl(this.aXYSYCVY)) {
                return;
            }
            this.ivfTYNl = 0.0f;
        }

        public HicDZW eszJ2B0a() {
            return new HicDZW(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface RFQ3AA8 {
        int aXYSYCVY();

        int eszJ2B0a();
    }

    public HicDZW(MY3jR mY3jR) {
        this.eLbhX59K = mY3jR.eszJ2B0a;
        int i10 = ivfTYNl(mY3jR.aXYSYCVY) ? mY3jR.oZ7qYn / 2 : mY3jR.oZ7qYn;
        this.zDWsfFRp = i10;
        int iELbhX59K = eLbhX59K(mY3jR.aXYSYCVY, mY3jR.osx7Pl0E, mY3jR.dUI84);
        float fAXYSYCVY = mY3jR.eLbhX59K.aXYSYCVY() * mY3jR.eLbhX59K.eszJ2B0a() * 4;
        int iRound = Math.round(mY3jR.ivfTYNl * fAXYSYCVY);
        int iRound2 = Math.round(fAXYSYCVY * mY3jR.zDWsfFRp);
        int i11 = iELbhX59K - i10;
        if (iRound2 + iRound <= i11) {
            this.aXYSYCVY = iRound2;
            this.eszJ2B0a = iRound;
        } else {
            float f10 = i11;
            float f11 = mY3jR.ivfTYNl;
            float f12 = mY3jR.zDWsfFRp;
            float f13 = f10 / (f11 + f12);
            this.aXYSYCVY = Math.round(f12 * f13);
            this.eszJ2B0a = Math.round(f13 * mY3jR.ivfTYNl);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            osx7Pl0E(this.aXYSYCVY);
            osx7Pl0E(this.eszJ2B0a);
            osx7Pl0E(i10);
            osx7Pl0E(iELbhX59K);
            mY3jR.aXYSYCVY.getMemoryClass();
            ivfTYNl(mY3jR.aXYSYCVY);
        }
    }

    public static int eLbhX59K(ActivityManager activityManager, float f10, float f11) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (ivfTYNl(activityManager)) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    public static boolean ivfTYNl(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    public int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public int eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public final String osx7Pl0E(int i10) {
        return Formatter.formatFileSize(this.eLbhX59K, i10);
    }

    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
