package l1vhbl;

import android.util.Base64;
import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.vorbis.VorbisComment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class PGzD6265 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final String[] aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;

        public AAnYcst(String str, String[] strArr, int i10) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = strArr;
            this.eLbhX59K = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final int aXYSYCVY;
        public final int dUI84;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int ivfTYNl;
        public final int oZ7qYn;
        public final int osx7Pl0E;
        public final boolean rjljd6i;
        public final int zDWsfFRp;
        public final byte[] zPJpxWz;

        public LNd998w(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, byte[] bArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
            this.zDWsfFRp = i13;
            this.ivfTYNl = i14;
            this.osx7Pl0E = i15;
            this.dUI84 = i16;
            this.oZ7qYn = i17;
            this.rjljd6i = z10;
            this.zPJpxWz = bArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final long[] eLbhX59K;
        public final int eszJ2B0a;
        public final boolean ivfTYNl;
        public final int zDWsfFRp;

        public MY3jR(int i10, int i11, long[] jArr, int i12, boolean z10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = jArr;
            this.zDWsfFRp = i12;
            this.ivfTYNl = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final boolean eszJ2B0a;
        public final int zDWsfFRp;

        public RFQ3AA8(boolean z10, int i10, int i11, int i12) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
        }
    }

    public static long aXYSYCVY(long j10, long j11) {
        return (long) Math.floor(Math.pow(j10, 1.0d / j11));
    }

    public static RFQ3AA8[] dUI84(IMpOqqn iMpOqqn) {
        int iZDWsfFRp = iMpOqqn.zDWsfFRp(6) + 1;
        RFQ3AA8[] rfq3aa8Arr = new RFQ3AA8[iZDWsfFRp];
        for (int i10 = 0; i10 < iZDWsfFRp; i10++) {
            rfq3aa8Arr[i10] = new RFQ3AA8(iMpOqqn.eLbhX59K(), iMpOqqn.zDWsfFRp(16), iMpOqqn.zDWsfFRp(16), iMpOqqn.zDWsfFRp(8));
        }
        return rfq3aa8Arr;
    }

    public static Metadata eLbhX59K(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = (String) list.get(i10);
            String[] strArrGGesuy64 = YcaGN.gGesuy64(str, p497q7.SFMiYa.EQUAL_TO);
            if (strArrGGesuy64.length != 2) {
                String strValueOf = String.valueOf(str);
                t3jmd7k.O5Z56VT6.rjljd6i("VorbisUtil", strValueOf.length() != 0 ? "Failed to parse Vorbis comment: ".concat(strValueOf) : new String("Failed to parse Vorbis comment: "));
            } else if (strArrGGesuy64[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.eszJ2B0a(new ZKBAd(Base64.decode(strArrGGesuy64[1], 0))));
                } catch (RuntimeException e10) {
                    t3jmd7k.O5Z56VT6.zPJpxWz("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new VorbisComment(strArrGGesuy64[0], strArrGGesuy64[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static int eszJ2B0a(int i10) {
        int i11 = 0;
        while (i10 > 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    public static void ivfTYNl(IMpOqqn iMpOqqn) throws IGWlX {
        int iZDWsfFRp = iMpOqqn.zDWsfFRp(6) + 1;
        for (int i10 = 0; i10 < iZDWsfFRp; i10++) {
            int iZDWsfFRp2 = iMpOqqn.zDWsfFRp(16);
            if (iZDWsfFRp2 == 0) {
                iMpOqqn.ivfTYNl(8);
                iMpOqqn.ivfTYNl(16);
                iMpOqqn.ivfTYNl(16);
                iMpOqqn.ivfTYNl(6);
                iMpOqqn.ivfTYNl(8);
                int iZDWsfFRp3 = iMpOqqn.zDWsfFRp(4) + 1;
                for (int i11 = 0; i11 < iZDWsfFRp3; i11++) {
                    iMpOqqn.ivfTYNl(8);
                }
            } else {
                if (iZDWsfFRp2 != 1) {
                    StringBuilder sb2 = new StringBuilder(52);
                    sb2.append("floor type greater than 1 not decodable: ");
                    sb2.append(iZDWsfFRp2);
                    throw IGWlX.createForMalformedContainer(sb2.toString(), null);
                }
                int iZDWsfFRp4 = iMpOqqn.zDWsfFRp(5);
                int[] iArr = new int[iZDWsfFRp4];
                int i12 = -1;
                for (int i13 = 0; i13 < iZDWsfFRp4; i13++) {
                    int iZDWsfFRp5 = iMpOqqn.zDWsfFRp(4);
                    iArr[i13] = iZDWsfFRp5;
                    if (iZDWsfFRp5 > i12) {
                        i12 = iZDWsfFRp5;
                    }
                }
                int i14 = i12 + 1;
                int[] iArr2 = new int[i14];
                for (int i15 = 0; i15 < i14; i15++) {
                    iArr2[i15] = iMpOqqn.zDWsfFRp(3) + 1;
                    int iZDWsfFRp6 = iMpOqqn.zDWsfFRp(2);
                    if (iZDWsfFRp6 > 0) {
                        iMpOqqn.ivfTYNl(8);
                    }
                    for (int i16 = 0; i16 < (1 << iZDWsfFRp6); i16++) {
                        iMpOqqn.ivfTYNl(8);
                    }
                }
                iMpOqqn.ivfTYNl(2);
                int iZDWsfFRp7 = iMpOqqn.zDWsfFRp(4);
                int i17 = 0;
                int i18 = 0;
                for (int i19 = 0; i19 < iZDWsfFRp4; i19++) {
                    i17 += iArr2[iArr[i19]];
                    while (i18 < i17) {
                        iMpOqqn.ivfTYNl(iZDWsfFRp7);
                        i18++;
                    }
                }
            }
        }
    }

    public static void oZ7qYn(IMpOqqn iMpOqqn) throws IGWlX {
        int iZDWsfFRp = iMpOqqn.zDWsfFRp(6) + 1;
        for (int i10 = 0; i10 < iZDWsfFRp; i10++) {
            if (iMpOqqn.zDWsfFRp(16) > 2) {
                throw IGWlX.createForMalformedContainer("residueType greater than 2 is not decodable", null);
            }
            iMpOqqn.ivfTYNl(24);
            iMpOqqn.ivfTYNl(24);
            iMpOqqn.ivfTYNl(24);
            int iZDWsfFRp2 = iMpOqqn.zDWsfFRp(6) + 1;
            iMpOqqn.ivfTYNl(8);
            int[] iArr = new int[iZDWsfFRp2];
            for (int i11 = 0; i11 < iZDWsfFRp2; i11++) {
                iArr[i11] = ((iMpOqqn.eLbhX59K() ? iMpOqqn.zDWsfFRp(5) : 0) * 8) + iMpOqqn.zDWsfFRp(3);
            }
            for (int i12 = 0; i12 < iZDWsfFRp2; i12++) {
                for (int i13 = 0; i13 < 8; i13++) {
                    if ((iArr[i12] & (1 << i13)) != 0) {
                        iMpOqqn.ivfTYNl(8);
                    }
                }
            }
        }
    }

    public static void osx7Pl0E(int i10, IMpOqqn iMpOqqn) throws IGWlX {
        int iZDWsfFRp = iMpOqqn.zDWsfFRp(6) + 1;
        for (int i11 = 0; i11 < iZDWsfFRp; i11++) {
            int iZDWsfFRp2 = iMpOqqn.zDWsfFRp(16);
            if (iZDWsfFRp2 != 0) {
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("mapping type other than 0 not supported: ");
                sb2.append(iZDWsfFRp2);
                t3jmd7k.O5Z56VT6.eLbhX59K("VorbisUtil", sb2.toString());
            } else {
                int iZDWsfFRp3 = iMpOqqn.eLbhX59K() ? iMpOqqn.zDWsfFRp(4) + 1 : 1;
                if (iMpOqqn.eLbhX59K()) {
                    int iZDWsfFRp4 = iMpOqqn.zDWsfFRp(8) + 1;
                    for (int i12 = 0; i12 < iZDWsfFRp4; i12++) {
                        int i13 = i10 - 1;
                        iMpOqqn.ivfTYNl(eszJ2B0a(i13));
                        iMpOqqn.ivfTYNl(eszJ2B0a(i13));
                    }
                }
                if (iMpOqqn.zDWsfFRp(2) != 0) {
                    throw IGWlX.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iZDWsfFRp3 > 1) {
                    for (int i14 = 0; i14 < i10; i14++) {
                        iMpOqqn.ivfTYNl(4);
                    }
                }
                for (int i15 = 0; i15 < iZDWsfFRp3; i15++) {
                    iMpOqqn.ivfTYNl(8);
                    iMpOqqn.ivfTYNl(8);
                    iMpOqqn.ivfTYNl(8);
                }
            }
        }
    }

    public static RFQ3AA8[] q1ORKN(ZKBAd zKBAd, int i10) throws IGWlX {
        uTIfLNK0(5, zKBAd, false);
        int iJdF33N = zKBAd.jdF33N() + 1;
        IMpOqqn iMpOqqn = new IMpOqqn(zKBAd.zDWsfFRp());
        iMpOqqn.ivfTYNl(zKBAd.ivfTYNl() * 8);
        for (int i11 = 0; i11 < iJdF33N; i11++) {
            zDWsfFRp(iMpOqqn);
        }
        int iZDWsfFRp = iMpOqqn.zDWsfFRp(6) + 1;
        for (int i12 = 0; i12 < iZDWsfFRp; i12++) {
            if (iMpOqqn.zDWsfFRp(16) != 0) {
                throw IGWlX.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
            }
        }
        ivfTYNl(iMpOqqn);
        oZ7qYn(iMpOqqn);
        osx7Pl0E(i10, iMpOqqn);
        RFQ3AA8[] rfq3aa8ArrDUI84 = dUI84(iMpOqqn);
        if (iMpOqqn.eLbhX59K()) {
            return rfq3aa8ArrDUI84;
        }
        throw IGWlX.createForMalformedContainer("framing bit after modes not set as expected", null);
    }

    public static LNd998w qLLw0g(ZKBAd zKBAd) throws IGWlX {
        uTIfLNK0(1, zKBAd, false);
        int iN84TFkA9 = zKBAd.n84TFkA9();
        int iJdF33N = zKBAd.jdF33N();
        int iN84TFkA10 = zKBAd.n84TFkA9();
        int iRJCQt16 = zKBAd.rJCQt16();
        if (iRJCQt16 <= 0) {
            iRJCQt16 = -1;
        }
        int iRJCQt17 = zKBAd.rJCQt16();
        if (iRJCQt17 <= 0) {
            iRJCQt17 = -1;
        }
        int iRJCQt18 = zKBAd.rJCQt16();
        if (iRJCQt18 <= 0) {
            iRJCQt18 = -1;
        }
        int iJdF33N2 = zKBAd.jdF33N();
        return new LNd998w(iN84TFkA9, iJdF33N, iN84TFkA10, iRJCQt16, iRJCQt17, iRJCQt18, (int) Math.pow(2.0d, iJdF33N2 & 15), (int) Math.pow(2.0d, (iJdF33N2 & 240) >> 4), (zKBAd.jdF33N() & 1) > 0, Arrays.copyOf(zKBAd.zDWsfFRp(), zKBAd.osx7Pl0E()));
    }

    public static AAnYcst rjljd6i(ZKBAd zKBAd) {
        return zPJpxWz(zKBAd, true, true);
    }

    public static boolean uTIfLNK0(int i10, ZKBAd zKBAd, boolean z10) throws IGWlX {
        if (zKBAd.eszJ2B0a() < 7) {
            if (z10) {
                return false;
            }
            int iEszJ2B0a = zKBAd.eszJ2B0a();
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("too short header: ");
            sb2.append(iEszJ2B0a);
            throw IGWlX.createForMalformedContainer(sb2.toString(), null);
        }
        if (zKBAd.jdF33N() != i10) {
            if (z10) {
                return false;
            }
            String strValueOf = String.valueOf(Integer.toHexString(i10));
            throw IGWlX.createForMalformedContainer(strValueOf.length() != 0 ? "expected header type ".concat(strValueOf) : new String("expected header type "), null);
        }
        if (zKBAd.jdF33N() == 118 && zKBAd.jdF33N() == 111 && zKBAd.jdF33N() == 114 && zKBAd.jdF33N() == 98 && zKBAd.jdF33N() == 105 && zKBAd.jdF33N() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw IGWlX.createForMalformedContainer("expected characters 'vorbis'", null);
    }

    public static MY3jR zDWsfFRp(IMpOqqn iMpOqqn) throws IGWlX {
        if (iMpOqqn.zDWsfFRp(24) != 5653314) {
            int iAXYSYCVY = iMpOqqn.aXYSYCVY();
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("expected code book to start with [0x56, 0x43, 0x42] at ");
            sb2.append(iAXYSYCVY);
            throw IGWlX.createForMalformedContainer(sb2.toString(), null);
        }
        int iZDWsfFRp = iMpOqqn.zDWsfFRp(16);
        int iZDWsfFRp2 = iMpOqqn.zDWsfFRp(24);
        long[] jArr = new long[iZDWsfFRp2];
        boolean zELbhX59K = iMpOqqn.eLbhX59K();
        long jAXYSYCVY = 0;
        if (zELbhX59K) {
            int iZDWsfFRp3 = iMpOqqn.zDWsfFRp(5) + 1;
            int i10 = 0;
            while (i10 < iZDWsfFRp2) {
                int iZDWsfFRp4 = iMpOqqn.zDWsfFRp(eszJ2B0a(iZDWsfFRp2 - i10));
                for (int i11 = 0; i11 < iZDWsfFRp4 && i10 < iZDWsfFRp2; i11++) {
                    jArr[i10] = iZDWsfFRp3;
                    i10++;
                }
                iZDWsfFRp3++;
            }
        } else {
            boolean zELbhX59K2 = iMpOqqn.eLbhX59K();
            for (int i12 = 0; i12 < iZDWsfFRp2; i12++) {
                if (!zELbhX59K2) {
                    jArr[i12] = iMpOqqn.zDWsfFRp(5) + 1;
                } else if (iMpOqqn.eLbhX59K()) {
                    jArr[i12] = iMpOqqn.zDWsfFRp(5) + 1;
                } else {
                    jArr[i12] = 0;
                }
            }
        }
        int iZDWsfFRp5 = iMpOqqn.zDWsfFRp(4);
        if (iZDWsfFRp5 > 2) {
            StringBuilder sb3 = new StringBuilder(53);
            sb3.append("lookup type greater than 2 not decodable: ");
            sb3.append(iZDWsfFRp5);
            throw IGWlX.createForMalformedContainer(sb3.toString(), null);
        }
        if (iZDWsfFRp5 == 1 || iZDWsfFRp5 == 2) {
            iMpOqqn.ivfTYNl(32);
            iMpOqqn.ivfTYNl(32);
            int iZDWsfFRp6 = iMpOqqn.zDWsfFRp(4) + 1;
            iMpOqqn.ivfTYNl(1);
            if (iZDWsfFRp5 != 1) {
                jAXYSYCVY = ((long) iZDWsfFRp2) * ((long) iZDWsfFRp);
            } else if (iZDWsfFRp != 0) {
                jAXYSYCVY = aXYSYCVY(iZDWsfFRp2, iZDWsfFRp);
            }
            iMpOqqn.ivfTYNl((int) (jAXYSYCVY * ((long) iZDWsfFRp6)));
        }
        return new MY3jR(iZDWsfFRp, iZDWsfFRp2, jArr, iZDWsfFRp5, zELbhX59K);
    }

    public static AAnYcst zPJpxWz(ZKBAd zKBAd, boolean z10, boolean z11) throws IGWlX {
        if (z10) {
            uTIfLNK0(3, zKBAd, false);
        }
        String strETQUrp = zKBAd.eTQUrp((int) zKBAd.oyaOvpOs());
        int length = strETQUrp.length();
        long jOyaOvpOs = zKBAd.oyaOvpOs();
        String[] strArr = new String[(int) jOyaOvpOs];
        int length2 = length + 15;
        for (int i10 = 0; i10 < jOyaOvpOs; i10++) {
            String strETQUrp2 = zKBAd.eTQUrp((int) zKBAd.oyaOvpOs());
            strArr[i10] = strETQUrp2;
            length2 = length2 + 4 + strETQUrp2.length();
        }
        if (z11 && (zKBAd.jdF33N() & 1) == 0) {
            throw IGWlX.createForMalformedContainer("framing bit expected to be set", null);
        }
        return new AAnYcst(strETQUrp, strArr, length2 + 1);
    }
}
