package Ed;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public boolean aXYSYCVY;
    public boolean eLbhX59K = true;
    public Context eszJ2B0a;
    public boolean zDWsfFRp;

    public final LNd998w aXYSYCVY(Context context, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = z10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = z12;
        return this;
    }

    public final Context eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final Context eszJ2B0a() {
        Context context = this.eszJ2B0a;
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public final boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final boolean osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final boolean zDWsfFRp() {
        return this.eLbhX59K;
    }
}
