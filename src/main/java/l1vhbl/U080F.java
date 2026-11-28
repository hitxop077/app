package l1vhbl;

import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.common.collect.UhFXwfhx;
import java.util.Arrays;
import java.util.List;
import t3jmd7k.GMtmhHQ;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Gyx10a eszJ2B0a;

        public MY3jR(Gyx10a gyx10a) {
            this.eszJ2B0a = gyx10a;
        }
    }

    public static int aXYSYCVY(HicDZW hicDZW) throws IGWlX {
        hicDZW.zPJpxWz();
        ZKBAd zKBAd = new ZKBAd(2);
        hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), 0, 2);
        int iD3penA = zKBAd.d3penA();
        if ((iD3penA >> 2) == 16382) {
            hicDZW.zPJpxWz();
            return iD3penA;
        }
        hicDZW.zPJpxWz();
        throw IGWlX.createForMalformedContainer("First frame does not start with sync code.", null);
    }

    public static Gyx10a.MY3jR dUI84(ZKBAd zKBAd) {
        zKBAd.sVizei(1);
        int iZ3luKc = zKBAd.z3luKc();
        long jIvfTYNl = ((long) zKBAd.ivfTYNl()) + ((long) iZ3luKc);
        int i10 = iZ3luKc / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jSMxPLer = zKBAd.sMxPLer();
            if (jSMxPLer == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jSMxPLer;
            jArrCopyOf2[i11] = zKBAd.sMxPLer();
            zKBAd.sVizei(2);
        }
        zKBAd.sVizei((int) (jIvfTYNl - ((long) zKBAd.ivfTYNl())));
        return new Gyx10a.MY3jR(jArrCopyOf, jArrCopyOf2);
    }

    public static Metadata eLbhX59K(HicDZW hicDZW, boolean z10) throws Throwable {
        Metadata metadataEszJ2B0a = new AXWzg4r().eszJ2B0a(hicDZW, z10 ? null : ac4fz.AAnYcst.aXYSYCVY);
        if (metadataEszJ2B0a == null || metadataEszJ2B0a.zDWsfFRp() == 0) {
            return null;
        }
        return metadataEszJ2B0a;
    }

    public static boolean eszJ2B0a(HicDZW hicDZW) {
        ZKBAd zKBAd = new ZKBAd(4);
        hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), 0, 4);
        return zKBAd.fk0tr() == 1716281667;
    }

    public static boolean ivfTYNl(HicDZW hicDZW, MY3jR mY3jR) {
        hicDZW.zPJpxWz();
        GMtmhHQ gMtmhHQ = new GMtmhHQ(new byte[4]);
        hicDZW.oZ7qYn(gMtmhHQ.eszJ2B0a, 0, 4);
        boolean zDUI84 = gMtmhHQ.dUI84();
        int iOZ7qYn = gMtmhHQ.oZ7qYn(7);
        int iOZ7qYn2 = gMtmhHQ.oZ7qYn(24) + 4;
        if (iOZ7qYn == 0) {
            mY3jR.eszJ2B0a = oZ7qYn(hicDZW);
            return zDUI84;
        }
        Gyx10a gyx10a = mY3jR.eszJ2B0a;
        if (gyx10a == null) {
            throw new IllegalArgumentException();
        }
        if (iOZ7qYn == 3) {
            mY3jR.eszJ2B0a = gyx10a.aXYSYCVY(osx7Pl0E(hicDZW, iOZ7qYn2));
            return zDUI84;
        }
        if (iOZ7qYn == 4) {
            mY3jR.eszJ2B0a = gyx10a.eLbhX59K(zPJpxWz(hicDZW, iOZ7qYn2));
            return zDUI84;
        }
        if (iOZ7qYn != 6) {
            hicDZW.uTIfLNK0(iOZ7qYn2);
            return zDUI84;
        }
        ZKBAd zKBAd = new ZKBAd(iOZ7qYn2);
        hicDZW.readFully(zKBAd.zDWsfFRp(), 0, iOZ7qYn2);
        zKBAd.sVizei(4);
        mY3jR.eszJ2B0a = gyx10a.eszJ2B0a(UhFXwfhx.of(PictureFrame.eszJ2B0a(zKBAd)));
        return zDUI84;
    }

    public static Gyx10a oZ7qYn(HicDZW hicDZW) {
        byte[] bArr = new byte[38];
        hicDZW.readFully(bArr, 0, 38);
        return new Gyx10a(bArr, 4);
    }

    public static Gyx10a.MY3jR osx7Pl0E(HicDZW hicDZW, int i10) {
        ZKBAd zKBAd = new ZKBAd(i10);
        hicDZW.readFully(zKBAd.zDWsfFRp(), 0, i10);
        return dUI84(zKBAd);
    }

    public static void rjljd6i(HicDZW hicDZW) throws IGWlX {
        ZKBAd zKBAd = new ZKBAd(4);
        hicDZW.readFully(zKBAd.zDWsfFRp(), 0, 4);
        if (zKBAd.fk0tr() != 1716281667) {
            throw IGWlX.createForMalformedContainer("Failed to read FLAC stream marker.", null);
        }
    }

    public static Metadata zDWsfFRp(HicDZW hicDZW, boolean z10) throws Throwable {
        hicDZW.zPJpxWz();
        long jQLLw0g = hicDZW.qLLw0g();
        Metadata metadataELbhX59K = eLbhX59K(hicDZW, z10);
        hicDZW.uTIfLNK0((int) (hicDZW.qLLw0g() - jQLLw0g));
        return metadataELbhX59K;
    }

    public static List zPJpxWz(HicDZW hicDZW, int i10) {
        ZKBAd zKBAd = new ZKBAd(i10);
        hicDZW.readFully(zKBAd.zDWsfFRp(), 0, i10);
        zKBAd.sVizei(4);
        return Arrays.asList(PGzD6265.zPJpxWz(zKBAd, false, false).aXYSYCVY);
    }
}
