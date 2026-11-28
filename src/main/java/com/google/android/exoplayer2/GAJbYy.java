package com.google.android.exoplayer2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface GAJbYy {
    static int bsO5Vo(int i10) {
        return i10 & 128;
    }

    static int c1pvtY(int i10, int i11, int i12, int i13, int i14) {
        return i10 | i11 | i12 | i13 | i14;
    }

    static int eImdmIyv(int i10) {
        return i10 & 32;
    }

    static int mTWLV(int i10, int i11, int i12) {
        return c1pvtY(i10, i11, i12, 0, 128);
    }

    static int n84TFkA9(int i10) {
        return i10 & 7;
    }

    static int oZ7qYn(int i10) {
        return mTWLV(i10, 0, 0);
    }

    static int qLLw0g(int i10) {
        return i10 & 24;
    }

    static int uYRSwDm(int i10) {
        return i10 & 64;
    }

    int aXYSYCVY(LzHtV lzHtV);

    String getName();

    int jdF33N();

    int rjljd6i();
}
