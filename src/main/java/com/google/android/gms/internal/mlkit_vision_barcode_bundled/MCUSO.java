package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MCUSO extends Q5YIo {
    public static final Logger aXYSYCVY = Logger.getLogger(MCUSO.class.getName());
    public static final boolean eLbhX59K = NkLCk.wtGiK9b();
    public HUwff eszJ2B0a;

    public /* synthetic */ MCUSO(OhhnIqrf ohhnIqrf) {
    }

    public static int aXYSYCVY(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public static int eTQUrp(FgkUs1 fgkUs1) {
        int iEszJ2B0a = fgkUs1.eszJ2B0a();
        return eszJ2B0a(iEszJ2B0a) + iEszJ2B0a;
    }

    public static int eszJ2B0a(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int mK94T(int i10, FgkUs1 fgkUs1, SUkpKn2 sUkpKn2) {
        int iEszJ2B0a = eszJ2B0a(i10 << 3);
        return iEszJ2B0a + iEszJ2B0a + ((VX4rr) fgkUs1).zDWsfFRp(sUkpKn2);
    }

    public static int nyeBEo(FgkUs1 fgkUs1, SUkpKn2 sUkpKn2) {
        int iZDWsfFRp = ((VX4rr) fgkUs1).zDWsfFRp(sUkpKn2);
        return eszJ2B0a(iZDWsfFRp) + iZDWsfFRp;
    }

    public static int wtGiK9b(String str) {
        int length;
        try {
            length = SSStvurU.ivfTYNl(str);
        } catch (O4dWSEah unused) {
            length = str.getBytes(S104V.eszJ2B0a).length;
        }
        return eszJ2B0a(length) + length;
    }

    public abstract void bsO5Vo(int i10, int i11);

    public abstract void c1pvtY(int i10, long j10);

    public abstract void dUI84(byte b10);

    public abstract void eImdmIyv(long j10);

    public final void eLbhX59K() {
        if (osx7Pl0E() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void jAM6dcNA(int i10, FgkUs1 fgkUs1);

    public abstract void mTWLV(byte[] bArr, int i10, int i11);

    public abstract void n84TFkA9(int i10, int i11);

    public abstract void oZ7qYn(int i10, boolean z10);

    public abstract int osx7Pl0E();

    public abstract void oyaOvpOs(int i10, String str);

    public abstract void q1ORKN(int i10, long j10);

    public abstract void qLLw0g(int i10);

    public abstract void rJCQt16(int i10, FgkUs1 fgkUs1, SUkpKn2 sUkpKn2);

    public abstract void rjljd6i(int i10, CPitRVD cPitRVD);

    public abstract void rtsRj(int i10, CPitRVD cPitRVD);

    public abstract void sMxPLer(int i10);

    public abstract void uTIfLNK0(long j10);

    public abstract void uYRSwDm(int i10, int i11);

    public abstract void yxejkub(int i10);

    public final void zDWsfFRp(String str, O4dWSEah o4dWSEah) throws Ctz0A {
        aXYSYCVY.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) o4dWSEah);
        byte[] bytes = str.getBytes(S104V.eszJ2B0a);
        try {
            int length = bytes.length;
            sMxPLer(length);
            mTWLV(bytes, 0, length);
        } catch (IndexOutOfBoundsException e10) {
            throw new Ctz0A(e10);
        }
    }

    public abstract void zPJpxWz(int i10, int i11);
}
