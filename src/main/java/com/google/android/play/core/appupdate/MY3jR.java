package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public final int aXYSYCVY;
    public final long dUI84;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final Integer ivfTYNl;
    public boolean mTWLV = false;
    public final long oZ7qYn;
    public final int osx7Pl0E;
    public final PendingIntent q1ORKN;
    public final PendingIntent qLLw0g;
    public final long rjljd6i;
    public final PendingIntent uTIfLNK0;
    public final PendingIntent uYRSwDm;
    public final Map yxejkub;
    public final int zDWsfFRp;
    public final long zPJpxWz;

    public MY3jR(String str, int i10, int i11, int i12, Integer num, int i13, long j10, long j11, long j12, long j13, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = num;
        this.osx7Pl0E = i13;
        this.dUI84 = j10;
        this.oZ7qYn = j11;
        this.rjljd6i = j12;
        this.zPJpxWz = j13;
        this.qLLw0g = pendingIntent;
        this.q1ORKN = pendingIntent2;
        this.uTIfLNK0 = pendingIntent3;
        this.uYRSwDm = pendingIntent4;
        this.yxejkub = map;
    }

    public static MY3jR osx7Pl0E(String str, int i10, int i11, int i12, Integer num, int i13, long j10, long j11, long j12, long j13, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        return new MY3jR(str, i10, i11, i12, num, i13, j10, j11, j12, j13, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    public boolean aXYSYCVY(int i10) {
        return ivfTYNl(LNd998w.eLbhX59K(i10)) != null;
    }

    public final void dUI84() {
        this.mTWLV = true;
    }

    public boolean eLbhX59K(LNd998w lNd998w) {
        return ivfTYNl(lNd998w) != null;
    }

    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final PendingIntent ivfTYNl(LNd998w lNd998w) {
        if (lNd998w.aXYSYCVY() == 0) {
            PendingIntent pendingIntent = this.q1ORKN;
            if (pendingIntent != null) {
                return pendingIntent;
            }
            if (rjljd6i(lNd998w)) {
                return this.uYRSwDm;
            }
            return null;
        }
        if (lNd998w.aXYSYCVY() == 1) {
            PendingIntent pendingIntent2 = this.qLLw0g;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            if (rjljd6i(lNd998w)) {
                return this.uTIfLNK0;
            }
        }
        return null;
    }

    public final boolean oZ7qYn() {
        return this.mTWLV;
    }

    public final boolean rjljd6i(LNd998w lNd998w) {
        return lNd998w.eszJ2B0a() && this.rjljd6i <= this.zPJpxWz;
    }

    public int zDWsfFRp() {
        return this.eLbhX59K;
    }
}
