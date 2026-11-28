package com.google.android.gms.net;

import android.content.Context;
import android.os.SystemClock;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements AutoCloseable {
    public final int gmzPK;
    public final float xINpNt2d;
    public final Context zYD7SXW6;
    public int fdmP9GD = 13;
    public final long njNibPNp = System.currentTimeMillis();
    public final long vo5p9AUA = SystemClock.uptimeMillis();

    public LNd998w(Context context, int i10, float f10) {
        this.gmzPK = i10;
        this.zYD7SXW6 = context;
        this.xINpNt2d = f10;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        RFQ3AA8 rfq3aa8EszJ2B0a = RFQ3AA8.eszJ2B0a(this.zYD7SXW6);
        int i10 = this.fdmP9GD;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jUptimeMillis = SystemClock.uptimeMillis() - this.vo5p9AUA;
        if (ThreadLocalRandom.current().nextFloat() < this.xINpNt2d) {
            int i11 = (int) jUptimeMillis;
            rfq3aa8EszJ2B0a.aXYSYCVY(this.gmzPK, i10, this.njNibPNp, jCurrentTimeMillis, i11);
        }
    }

    public final void eszJ2B0a() {
        this.fdmP9GD = 0;
    }
}
