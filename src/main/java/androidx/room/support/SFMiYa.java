package androidx.room.support;

import java.io.File;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa implements pg42gf77.LNd998w.RFQ3AA8 {
    public final File aXYSYCVY;
    public final Callable eLbhX59K;
    public final String eszJ2B0a;
    public final pg42gf77.LNd998w.RFQ3AA8 zDWsfFRp;

    public SFMiYa(String str, File file, Callable callable, pg42gf77.LNd998w.RFQ3AA8 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.eszJ2B0a = str;
        this.aXYSYCVY = file;
        this.eLbhX59K = callable;
        this.zDWsfFRp = delegate;
    }

    @Override // pg42gf77.LNd998w.RFQ3AA8
    public pg42gf77.LNd998w eszJ2B0a(pg42gf77.LNd998w.AAnYcst configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new VVpVRy(configuration.eszJ2B0a, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, configuration.eLbhX59K.eszJ2B0a, this.zDWsfFRp.eszJ2B0a(configuration));
    }
}
