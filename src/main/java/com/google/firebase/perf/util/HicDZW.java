package com.google.firebase.perf.util;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW {
    public long aXYSYCVY;
    public TimeUnit eLbhX59K;
    public long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public HicDZW(long j10, long j11, TimeUnit timeUnit) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = timeUnit;
    }

    public double eszJ2B0a() {
        int i10 = MY3jR.eszJ2B0a[this.eLbhX59K.ordinal()];
        if (i10 == 1) {
            return (this.eszJ2B0a / this.aXYSYCVY) * TimeUnit.SECONDS.toNanos(1L);
        }
        if (i10 != 2) {
            return i10 != 3 ? this.eszJ2B0a / this.eLbhX59K.toSeconds(this.aXYSYCVY) : (this.eszJ2B0a / this.aXYSYCVY) * TimeUnit.SECONDS.toMillis(1L);
        }
        return (this.eszJ2B0a / this.aXYSYCVY) * TimeUnit.SECONDS.toMicros(1L);
    }
}
