package com.google.android.exoplayer2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class JmXmcSi implements IGmZk {
    public final long aXYSYCVY;
    public final boolean dUI84;
    public final long eLbhX59K;
    public final ay2txtgj.O5Z56VT6 eszJ2B0a;
    public final long ivfTYNl;
    public final long oZ7qYn;
    public final int osx7Pl0E;
    public boolean qLLw0g;
    public final boolean rjljd6i;
    public final long zDWsfFRp;
    public int zPJpxWz;

    public JmXmcSi() {
        this(new ay2txtgj.O5Z56VT6(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    public static int q1ORKN(int i10) {
        switch (i10) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    public static void zPJpxWz(int i10, int i11, String str, String str2) {
        boolean z10 = i10 >= i11;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append(" cannot be less than ");
        sb2.append(str2);
        t3jmd7k.MY3jR.aXYSYCVY(z10, sb2.toString());
    }

    @Override // com.google.android.exoplayer2.IGmZk
    public boolean aXYSYCVY() {
        return this.rjljd6i;
    }

    @Override // com.google.android.exoplayer2.IGmZk
    public boolean dUI84(long j10, float f10, boolean z10, long j11) {
        long jWZvYQ = t3jmd7k.YcaGN.wZvYQ(j10, f10);
        long jMin = z10 ? this.ivfTYNl : this.zDWsfFRp;
        if (j11 != -9223372036854775807L) {
            jMin = Math.min(j11 / 2, jMin);
        }
        if (jMin <= 0 || jWZvYQ >= jMin) {
            return true;
        }
        return !this.dUI84 && this.eszJ2B0a.osx7Pl0E() >= this.zPJpxWz;
    }

    @Override // com.google.android.exoplayer2.IGmZk
    public void eLbhX59K() {
        uTIfLNK0(false);
    }

    @Override // com.google.android.exoplayer2.IGmZk
    public ay2txtgj.AAnYcst eszJ2B0a() {
        return this.eszJ2B0a;
    }

    @Override // com.google.android.exoplayer2.IGmZk
    public boolean ivfTYNl(long j10, long j11, float f10) {
        boolean z10 = true;
        boolean z11 = this.eszJ2B0a.osx7Pl0E() >= this.zPJpxWz;
        long jMin = this.aXYSYCVY;
        if (f10 > 1.0f) {
            jMin = Math.min(t3jmd7k.YcaGN.yiLiUsMh(jMin, f10), this.eLbhX59K);
        }
        if (j11 < Math.max(jMin, 500000L)) {
            if (!this.dUI84 && z11) {
                z10 = false;
            }
            this.qLLw0g = z10;
            if (!z10 && j11 < 500000) {
                t3jmd7k.O5Z56VT6.rjljd6i("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j11 >= this.eLbhX59K || z11) {
            this.qLLw0g = false;
        }
        return this.qLLw0g;
    }

    @Override // com.google.android.exoplayer2.IGmZk
    public void oZ7qYn() {
        uTIfLNK0(true);
    }

    @Override // com.google.android.exoplayer2.IGmZk
    public long osx7Pl0E() {
        return this.oZ7qYn;
    }

    public int qLLw0g(LV4CzgpJ[] lV4CzgpJArr, nr8mxeqi.Gyx10a[] gyx10aArr) {
        int iQ1ORKN = 0;
        for (int i10 = 0; i10 < lV4CzgpJArr.length; i10++) {
            if (gyx10aArr[i10] != null) {
                iQ1ORKN += q1ORKN(lV4CzgpJArr[i10].rjljd6i());
            }
        }
        return Math.max(13107200, iQ1ORKN);
    }

    @Override // com.google.android.exoplayer2.IGmZk
    public void rjljd6i(LV4CzgpJ[] lV4CzgpJArr, muq3905x.Db8eU7XV db8eU7XV, nr8mxeqi.Gyx10a[] gyx10aArr) {
        int iQLLw0g = this.osx7Pl0E;
        if (iQLLw0g == -1) {
            iQLLw0g = qLLw0g(lV4CzgpJArr, gyx10aArr);
        }
        this.zPJpxWz = iQLLw0g;
        this.eszJ2B0a.oZ7qYn(iQLLw0g);
    }

    public final void uTIfLNK0(boolean z10) {
        int i10 = this.osx7Pl0E;
        if (i10 == -1) {
            i10 = 13107200;
        }
        this.zPJpxWz = i10;
        this.qLLw0g = false;
        if (z10) {
            this.eszJ2B0a.dUI84();
        }
    }

    @Override // com.google.android.exoplayer2.IGmZk
    public void zDWsfFRp() {
        uTIfLNK0(true);
    }

    public JmXmcSi(ay2txtgj.O5Z56VT6 o5z56vt6, int i10, int i11, int i12, int i13, int i14, boolean z10, int i15, boolean z11) {
        zPJpxWz(i12, 0, "bufferForPlaybackMs", "0");
        zPJpxWz(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
        zPJpxWz(i10, i12, "minBufferMs", "bufferForPlaybackMs");
        zPJpxWz(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        zPJpxWz(i11, i10, "maxBufferMs", "minBufferMs");
        zPJpxWz(i15, 0, "backBufferDurationMs", "0");
        this.eszJ2B0a = o5z56vt6;
        this.aXYSYCVY = t3jmd7k.YcaGN.asrpyB(i10);
        this.eLbhX59K = t3jmd7k.YcaGN.asrpyB(i11);
        this.zDWsfFRp = t3jmd7k.YcaGN.asrpyB(i12);
        this.ivfTYNl = t3jmd7k.YcaGN.asrpyB(i13);
        this.osx7Pl0E = i14;
        this.zPJpxWz = i14 == -1 ? 13107200 : i14;
        this.dUI84 = z10;
        this.oZ7qYn = t3jmd7k.YcaGN.asrpyB(i15);
        this.rjljd6i = z11;
    }
}
