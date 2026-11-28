package Qs;

import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public abstract class VI3TfJlk {
    public static void aXYSYCVY(short s10, LksRT6 lksRT6) {
        lksRT6.update((byte) (s10 >>> 8));
        lksRT6.update((byte) s10);
    }

    public static void eLbhX59K(int i10, LksRT6 lksRT6) {
        lksRT6.update((byte) (i10 >>> 24));
        lksRT6.update((byte) (i10 >>> 16));
        lksRT6.update((byte) (i10 >>> 8));
        lksRT6.update((byte) i10);
    }

    public static void eszJ2B0a(byte[] bArr, LksRT6 lksRT6) {
        lksRT6.update(bArr, 0, bArr.length);
    }
}
