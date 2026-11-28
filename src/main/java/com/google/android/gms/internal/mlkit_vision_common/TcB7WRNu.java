package com.google.android.gms.internal.mlkit_vision_common;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TcB7WRNu implements Closeable, AutoCloseable {
    public static final Map pz7TsV = new HashMap();
    public long fdmP9GD;
    public double gmzPK;
    public final String njNibPNp;
    public int vo5p9AUA;
    public long vskcqLTQ;
    public long xINpNt2d;
    public long zYD7SXW6;

    public TcB7WRNu(String str) {
        this.fdmP9GD = 2147483647L;
        this.vskcqLTQ = -2147483648L;
        this.njNibPNp = str;
    }

    public static TcB7WRNu oZ7qYn(String str) {
        DTIDQgE.eszJ2B0a();
        if (!DTIDQgE.aXYSYCVY()) {
            return ITxD9.dNE3s;
        }
        Map map = pz7TsV;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new TcB7WRNu("detectorTaskWithResource#run"));
        }
        return (TcB7WRNu) map.get("detectorTaskWithResource#run");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j10 = this.zYD7SXW6;
        if (j10 == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        dUI84(j10);
    }

    public void dUI84(long j10) {
        osx7Pl0E((SystemClock.elapsedRealtimeNanos() / 1000) - j10);
    }

    public final void eszJ2B0a() {
        this.vo5p9AUA = 0;
        this.gmzPK = 0.0d;
        this.zYD7SXW6 = 0L;
        this.fdmP9GD = 2147483647L;
        this.vskcqLTQ = -2147483648L;
    }

    public TcB7WRNu ivfTYNl() {
        this.zYD7SXW6 = SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }

    public void osx7Pl0E(long j10) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j11 = this.xINpNt2d;
        if (j11 != 0 && jElapsedRealtimeNanos - j11 >= 1000000) {
            eszJ2B0a();
        }
        this.xINpNt2d = jElapsedRealtimeNanos;
        this.vo5p9AUA++;
        this.gmzPK += j10;
        this.fdmP9GD = Math.min(this.fdmP9GD, j10);
        this.vskcqLTQ = Math.max(this.vskcqLTQ, j10);
        if (this.vo5p9AUA % 50 == 0) {
            String.format(Locale.US, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus", this.njNibPNp, Long.valueOf(j10), Integer.valueOf(this.vo5p9AUA), Long.valueOf(this.fdmP9GD), Long.valueOf(this.vskcqLTQ), Integer.valueOf((int) (this.gmzPK / ((double) this.vo5p9AUA))));
            DTIDQgE.eszJ2B0a();
        }
        if (this.vo5p9AUA % 500 == 0) {
            eszJ2B0a();
        }
    }
}
