package p246i0;

import android.app.ActivityManager;
import android.content.Context;
import com.google.firebase.perf.util.Lx1jI;
import com.google.firebase.perf.util.SFMiYa;
import p094d0.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW {
    public static final MY3jR ivfTYNl = MY3jR.ivfTYNl();
    public final ActivityManager aXYSYCVY;
    public final ActivityManager.MemoryInfo eLbhX59K;
    public final Runtime eszJ2B0a;
    public final Context zDWsfFRp;

    public HicDZW(Context context) {
        this(Runtime.getRuntime(), context);
    }

    public int aXYSYCVY() {
        return SFMiYa.eLbhX59K(Lx1jI.BYTES.toKilobytes(this.eszJ2B0a.maxMemory()));
    }

    public int eLbhX59K() {
        return SFMiYa.eLbhX59K(Lx1jI.MEGABYTES.toKilobytes(this.aXYSYCVY.getMemoryClass()));
    }

    public int eszJ2B0a() {
        return SFMiYa.eLbhX59K(Lx1jI.BYTES.toKilobytes(this.eLbhX59K.totalMem));
    }

    public HicDZW(Runtime runtime, Context context) {
        this.eszJ2B0a = runtime;
        this.zDWsfFRp = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.aXYSYCVY = activityManager;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.eLbhX59K = memoryInfo;
        activityManager.getMemoryInfo(memoryInfo);
    }
}
