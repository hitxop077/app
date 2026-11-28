package ui8rywy;

import android.os.Handler;
import com.facebook.GraphRequest;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RNKsLmd {
    public final GraphRequest aXYSYCVY;
    public final long eLbhX59K;
    public final Handler eszJ2B0a;
    public long ivfTYNl;
    public long osx7Pl0E;
    public long zDWsfFRp;

    public RNKsLmd(Handler handler, GraphRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.eszJ2B0a = handler;
        this.aXYSYCVY = request;
        this.eLbhX59K = O5Z56VT6.c1pvtY();
    }

    public final void aXYSYCVY(long j10) {
        this.osx7Pl0E += j10;
    }

    public final void eLbhX59K() {
        if (this.zDWsfFRp > this.ivfTYNl) {
            this.aXYSYCVY.yxejkub();
        }
    }

    public final void eszJ2B0a(long j10) {
        long j11 = this.zDWsfFRp + j10;
        this.zDWsfFRp = j11;
        if (j11 >= this.ivfTYNl + this.eLbhX59K || j11 >= this.osx7Pl0E) {
            eLbhX59K();
        }
    }
}
