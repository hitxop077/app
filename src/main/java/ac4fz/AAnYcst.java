package ac4fz;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.common.base.RFQ3AA8;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.UByte;
import t3jmd7k.GMtmhHQ;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;
import zo31g.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends N1vNRFSd {
    public static final MY3jR aXYSYCVY = new MY3jR() { // from class: ac4fz.MY3jR
        @Override // ac4fz.AAnYcst.MY3jR
        public final boolean eszJ2B0a(int i10, int i11, int i12, int i13, int i14) {
            return AAnYcst.eLbhX59K(i10, i11, i12, i13, i14);
        }
    };
    public final MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: ac4fz.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0271AAnYcst {
        public final boolean aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;

        public C0271AAnYcst(int i10, boolean z10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = z10;
            this.eLbhX59K = i11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        boolean eszJ2B0a(int i10, int i11, int i12, int i13, int i14);
    }

    public AAnYcst() {
        this(null);
    }

    public static String bsO5Vo(int i10) {
        if (i10 == 1) {
            return "UTF-16";
        }
        if (i10 != 2) {
            return i10 != 3 ? "ISO-8859-1" : "UTF-8";
        }
        return "UTF-16BE";
    }

    public static int c1pvtY(byte[] bArr, int i10, int i11) {
        int iEImdmIyv = eImdmIyv(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iEImdmIyv;
        }
        while (iEImdmIyv < bArr.length - 1) {
            if ((iEImdmIyv - i10) % 2 == 0 && bArr[iEImdmIyv + 1] == 0) {
                return iEImdmIyv;
            }
            iEImdmIyv = eImdmIyv(bArr, iEImdmIyv + 1);
        }
        return bArr.length;
    }

    public static BinaryFrame dUI84(ZKBAd zKBAd, int i10, String str) {
        byte[] bArr = new byte[i10];
        zKBAd.zPJpxWz(bArr, 0, i10);
        return new BinaryFrame(str, bArr);
    }

    public static int eImdmIyv(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    public static /* synthetic */ boolean eLbhX59K(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
  0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean eTQUrp(ZKBAd zKBAd, int i10, int i11, boolean z10) {
        int iZ3luKc;
        long jZ3luKc;
        int iD3penA;
        int i12;
        int iIvfTYNl = zKBAd.ivfTYNl();
        while (true) {
            try {
                boolean z11 = true;
                if (zKBAd.eszJ2B0a() < i11) {
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return true;
                }
                if (i10 >= 3) {
                    iZ3luKc = zKBAd.uYRSwDm();
                    jZ3luKc = zKBAd.fk0tr();
                    iD3penA = zKBAd.d3penA();
                } else {
                    iZ3luKc = zKBAd.z3luKc();
                    jZ3luKc = zKBAd.z3luKc();
                    iD3penA = 0;
                }
                if (iZ3luKc == 0 && jZ3luKc == 0 && iD3penA == 0) {
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & jZ3luKc) != 0) {
                        zKBAd.fIz14cTt(iIvfTYNl);
                        return false;
                    }
                    jZ3luKc = (((jZ3luKc >> 24) & 255) << 21) | (jZ3luKc & 255) | (((jZ3luKc >> 8) & 255) << 7) | (((jZ3luKc >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    i12 = (iD3penA & 64) != 0 ? 1 : 0;
                    if ((iD3penA & 1) == 0) {
                        z11 = false;
                    }
                } else if (i10 == 3) {
                    i12 = (iD3penA & 32) != 0 ? 1 : 0;
                    if ((iD3penA & 128) == 0) {
                        z11 = false;
                    }
                } else {
                    i12 = 0;
                    z11 = false;
                }
                if (z11) {
                    i12 += 4;
                }
                if (jZ3luKc < i12) {
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return false;
                }
                if (zKBAd.eszJ2B0a() < jZ3luKc) {
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return false;
                }
                zKBAd.sVizei((int) jZ3luKc);
            } catch (Throwable th2) {
                zKBAd.fIz14cTt(iIvfTYNl);
                throw th2;
            }
        }
    }

    public static TextInformationFrame jAM6dcNA(ZKBAd zKBAd, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iJdF33N = zKBAd.jdF33N();
        String strBsO5Vo = bsO5Vo(iJdF33N);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        zKBAd.zPJpxWz(bArr, 0, i11);
        int iC1pvtY = c1pvtY(bArr, 0, iJdF33N);
        String str = new String(bArr, 0, iC1pvtY, strBsO5Vo);
        int iN84TFkA9 = iC1pvtY + n84TFkA9(iJdF33N);
        return new TextInformationFrame("TXXX", str, mTWLV(bArr, iN84TFkA9, c1pvtY(bArr, iN84TFkA9, iJdF33N), strBsO5Vo));
    }

    public static int mK94T(ZKBAd zKBAd, int i10) {
        byte[] bArrZDWsfFRp = zKBAd.zDWsfFRp();
        int iIvfTYNl = zKBAd.ivfTYNl();
        int i11 = iIvfTYNl;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iIvfTYNl + i10) {
                return i10;
            }
            if ((bArrZDWsfFRp[i11] & UByte.MAX_VALUE) == 255 && bArrZDWsfFRp[i12] == 0) {
                System.arraycopy(bArrZDWsfFRp, i11 + 2, bArrZDWsfFRp, i12, (i10 - (i11 - iIvfTYNl)) - 2);
                i10--;
            }
            i11 = i12;
        }
    }

    public static String mTWLV(byte[] bArr, int i10, int i11, String str) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, str);
    }

    public static int n84TFkA9(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    public static ChapterFrame oZ7qYn(ZKBAd zKBAd, int i10, int i11, boolean z10, int i12, MY3jR mY3jR) throws Throwable {
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iEImdmIyv = eImdmIyv(zKBAd.zDWsfFRp(), iIvfTYNl);
        String str = new String(zKBAd.zDWsfFRp(), iIvfTYNl, iEImdmIyv - iIvfTYNl, "ISO-8859-1");
        zKBAd.fIz14cTt(iEImdmIyv + 1);
        int iUYRSwDm = zKBAd.uYRSwDm();
        int iUYRSwDm2 = zKBAd.uYRSwDm();
        long jFk0tr = zKBAd.fk0tr();
        if (jFk0tr == 4294967295L) {
            jFk0tr = -1;
        }
        long jFk0tr2 = zKBAd.fk0tr();
        long j10 = jFk0tr2 == 4294967295L ? -1L : jFk0tr2;
        ArrayList arrayList = new ArrayList();
        int i13 = iIvfTYNl + i10;
        while (zKBAd.ivfTYNl() < i13) {
            Id3Frame id3FrameQLLw0g = qLLw0g(i11, zKBAd, z10, i12, mY3jR);
            if (id3FrameQLLw0g != null) {
                arrayList.add(id3FrameQLLw0g);
            }
        }
        return new ChapterFrame(str, iUYRSwDm, iUYRSwDm2, jFk0tr, j10, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    public static ApicFrame osx7Pl0E(ZKBAd zKBAd, int i10, int i11) {
        int iEImdmIyv;
        String strIvfTYNl;
        int iJdF33N = zKBAd.jdF33N();
        String strBsO5Vo = bsO5Vo(iJdF33N);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        zKBAd.zPJpxWz(bArr, 0, i12);
        if (i11 == 2) {
            String strValueOf = String.valueOf(RFQ3AA8.ivfTYNl(new String(bArr, 0, 3, "ISO-8859-1")));
            strIvfTYNl = strValueOf.length() != 0 ? "image/".concat(strValueOf) : new String("image/");
            if ("image/jpg".equals(strIvfTYNl)) {
                strIvfTYNl = "image/jpeg";
            }
            iEImdmIyv = 2;
        } else {
            iEImdmIyv = eImdmIyv(bArr, 0);
            strIvfTYNl = RFQ3AA8.ivfTYNl(new String(bArr, 0, iEImdmIyv, "ISO-8859-1"));
            if (strIvfTYNl.indexOf(47) == -1) {
                strIvfTYNl = strIvfTYNl.length() != 0 ? "image/".concat(strIvfTYNl) : new String("image/");
            }
        }
        int i13 = bArr[iEImdmIyv + 1] & UByte.MAX_VALUE;
        int i14 = iEImdmIyv + 2;
        int iC1pvtY = c1pvtY(bArr, i14, iJdF33N);
        return new ApicFrame(strIvfTYNl, new String(bArr, i14, iC1pvtY - i14, strBsO5Vo), i13, zDWsfFRp(bArr, iC1pvtY + n84TFkA9(iJdF33N), i12));
    }

    public static UrlLinkFrame oyaOvpOs(ZKBAd zKBAd, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iJdF33N = zKBAd.jdF33N();
        String strBsO5Vo = bsO5Vo(iJdF33N);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        zKBAd.zPJpxWz(bArr, 0, i11);
        int iC1pvtY = c1pvtY(bArr, 0, iJdF33N);
        String str = new String(bArr, 0, iC1pvtY, strBsO5Vo);
        int iN84TFkA9 = iC1pvtY + n84TFkA9(iJdF33N);
        return new UrlLinkFrame("WXXX", str, mTWLV(bArr, iN84TFkA9, eImdmIyv(bArr, iN84TFkA9), "ISO-8859-1"));
    }

    public static GeobFrame q1ORKN(ZKBAd zKBAd, int i10) {
        int iJdF33N = zKBAd.jdF33N();
        String strBsO5Vo = bsO5Vo(iJdF33N);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        zKBAd.zPJpxWz(bArr, 0, i11);
        int iEImdmIyv = eImdmIyv(bArr, 0);
        String str = new String(bArr, 0, iEImdmIyv, "ISO-8859-1");
        int i12 = iEImdmIyv + 1;
        int iC1pvtY = c1pvtY(bArr, i12, iJdF33N);
        String strMTWLV = mTWLV(bArr, i12, iC1pvtY, strBsO5Vo);
        int iN84TFkA9 = iC1pvtY + n84TFkA9(iJdF33N);
        int iC1pvtY2 = c1pvtY(bArr, iN84TFkA9, iJdF33N);
        return new GeobFrame(str, strMTWLV, mTWLV(bArr, iN84TFkA9, iC1pvtY2, strBsO5Vo), zDWsfFRp(bArr, iC1pvtY2 + n84TFkA9(iJdF33N), i11));
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0214 A[Catch: all -> 0x01f5, UnsupportedEncodingException -> 0x0242, TRY_LEAVE, TryCatch #1 {UnsupportedEncodingException -> 0x0242, blocks: (B:174:0x0214, B:162:0x01f0, B:171:0x0205, B:172:0x020a), top: B:185:0x010b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8, types: [com.google.android.exoplayer2.metadata.id3.Id3Frame] */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [t3jmd7k.ZKBAd] */
    /* JADX WARN: Type inference failed for: r1v13, types: [t3jmd7k.ZKBAd] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22, types: [t3jmd7k.ZKBAd] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13, types: [int] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    public static Id3Frame qLLw0g(int i10, ZKBAd zKBAd, boolean z10, int i11, MY3jR mY3jR) throws Throwable {
        int iEgsKh;
        ?? r10;
        boolean z11;
        boolean z12;
        ?? r15;
        boolean z13;
        ?? r16;
        ?? r11;
        int i12;
        Id3Frame id3FrameDUI84;
        ?? r12;
        ?? r17;
        int i13 = i10;
        ZKBAd zKBAd2 = zKBAd;
        int iJdF33N = zKBAd2.jdF33N();
        int iJdF33N2 = zKBAd2.jdF33N();
        int iJdF33N3 = zKBAd2.jdF33N();
        boolean z14 = false;
        int iJdF33N4 = i13 >= 3 ? zKBAd2.jdF33N() : 0;
        if (i13 == 4) {
            iEgsKh = zKBAd2.egsKh();
            if (!z10) {
                iEgsKh = (((iEgsKh >> 24) & 255) << 21) | (iEgsKh & 255) | (((iEgsKh >> 8) & 255) << 7) | (((iEgsKh >> 16) & 255) << 14);
            }
        } else {
            iEgsKh = i13 == 3 ? zKBAd2.egsKh() : zKBAd2.z3luKc();
        }
        int iMK94T = iEgsKh;
        int iD3penA = i13 >= 3 ? zKBAd2.d3penA() : 0;
        if (iJdF33N == 0 && iJdF33N2 == 0 && iJdF33N3 == 0 && iJdF33N4 == 0 && iMK94T == 0 && iD3penA == 0) {
            zKBAd2.fIz14cTt(zKBAd2.osx7Pl0E());
            return null;
        }
        int iIvfTYNl = zKBAd2.ivfTYNl() + iMK94T;
        if (iIvfTYNl > zKBAd2.osx7Pl0E()) {
            O5Z56VT6.rjljd6i("Id3Decoder", "Frame size exceeds remaining tag data");
            zKBAd2.fIz14cTt(zKBAd2.osx7Pl0E());
            return null;
        }
        if (mY3jR != null) {
            boolean zEszJ2B0a = mY3jR.eszJ2B0a(i13, iJdF33N, iJdF33N2, iJdF33N3, iJdF33N4);
            i13 = i13;
            r10 = iJdF33N2;
            if (!zEszJ2B0a) {
                zKBAd2.fIz14cTt(iIvfTYNl);
                return null;
            }
        } else {
            r10 = iJdF33N2;
        }
        if (i13 == 3) {
            z11 = (iD3penA & 128) != 0;
            boolean z15 = (iD3penA & 64) != 0;
            z12 = (iD3penA & 32) != 0;
            z13 = false;
            z14 = z11;
            r15 = z15;
        } else if (i13 == 4) {
            boolean z16 = (iD3penA & 64) != 0;
            boolean z17 = (iD3penA & 8) != 0;
            r16 = (iD3penA & 4) != 0 ? 1 : 0;
            z13 = (iD3penA & 2) != 0;
            z14 = (iD3penA & 1) != 0;
            z12 = z16;
            z11 = z14;
            z14 = z17;
            r15 = r16;
        } else {
            z11 = false;
            z12 = false;
            r15 = 0;
            z13 = false;
        }
        if (z14 || r15 != 0) {
            O5Z56VT6.rjljd6i("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            zKBAd2.fIz14cTt(iIvfTYNl);
            return null;
        }
        if (z12) {
            iMK94T--;
            zKBAd2.sVizei(1);
        }
        if (z11) {
            iMK94T -= 4;
            zKBAd2.sVizei(4);
        }
        if (z13) {
            iMK94T = mK94T(zKBAd2, iMK94T);
        }
        try {
            try {
                try {
                    try {
                        if (iJdF33N == 84 && r10 == 88 && iJdF33N3 == 88 && (i13 == 2 || iJdF33N4 == 88)) {
                            id3FrameDUI84 = jAM6dcNA(zKBAd2, iMK94T);
                        } else if (iJdF33N == 84) {
                            id3FrameDUI84 = rJCQt16(zKBAd2, iMK94T, sMxPLer(i13, iJdF33N, r10, iJdF33N3, iJdF33N4));
                        } else if (iJdF33N == 87 && r10 == 88 && iJdF33N3 == 88 && (i13 == 2 || iJdF33N4 == 88)) {
                            id3FrameDUI84 = oyaOvpOs(zKBAd2, iMK94T);
                        } else if (iJdF33N == 87) {
                            id3FrameDUI84 = rtsRj(zKBAd2, iMK94T, sMxPLer(i13, iJdF33N, r10, iJdF33N3, iJdF33N4));
                        } else {
                            if (iJdF33N != 80 || r10 != 82 || iJdF33N3 != 73 || iJdF33N4 != 86) {
                                if (iJdF33N == 71 && r10 == 69 && iJdF33N3 == 79 && (iJdF33N4 == 66 || i13 == 2)) {
                                    id3FrameDUI84 = q1ORKN(zKBAd2, iMK94T);
                                } else {
                                    r16 = 0;
                                    try {
                                        if (i13 != 2 ? iJdF33N == 65 && r10 == 80 && iJdF33N3 == 73 && iJdF33N4 == 67 : iJdF33N == 80 && r10 == 73 && iJdF33N3 == 67) {
                                            id3FrameDUI84 = osx7Pl0E(zKBAd2, iMK94T, i13);
                                        } else if (iJdF33N == 67 && r10 == 79 && iJdF33N3 == 77 && (iJdF33N4 == 77 || i13 == 2)) {
                                            id3FrameDUI84 = zPJpxWz(zKBAd2, iMK94T);
                                        } else if (iJdF33N == 67 && r10 == 72 && iJdF33N3 == 65 && iJdF33N4 == 80) {
                                            r12 = r10;
                                            iJdF33N3 = iJdF33N3;
                                            iMK94T = iMK94T;
                                            i12 = iJdF33N4;
                                            try {
                                                id3FrameDUI84 = oZ7qYn(zKBAd2, iMK94T, i13, z10, i11, mY3jR);
                                                i13 = i10;
                                                r10 = zKBAd;
                                                r16 = r16;
                                            } catch (UnsupportedEncodingException unused) {
                                                r10 = zKBAd;
                                                O5Z56VT6.rjljd6i("Id3Decoder", "Unsupported character encoding");
                                                r10.fIz14cTt(iIvfTYNl);
                                                return r16;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r11 = zKBAd;
                                                r11.fIz14cTt(iIvfTYNl);
                                                throw th;
                                            }
                                        } else {
                                            ?? r13 = r10;
                                            iJdF33N3 = iJdF33N3;
                                            iMK94T = iMK94T;
                                            i12 = iJdF33N4;
                                            if (iJdF33N == 67 && r13 == 84 && iJdF33N3 == 79 && i12 == 67) {
                                                i13 = i10;
                                                ZKBAd zKBAd3 = zKBAd;
                                                id3FrameDUI84 = rjljd6i(zKBAd3, iMK94T, i13, z10, i11, mY3jR);
                                                r10 = zKBAd3;
                                                r12 = r13;
                                                r16 = r16;
                                            } else {
                                                i13 = i10;
                                                ZKBAd zKBAd4 = zKBAd;
                                                if (iJdF33N == 77 && r13 == 76 && iJdF33N3 == 76 && i12 == 84) {
                                                    id3FrameDUI84 = uYRSwDm(zKBAd4, iMK94T);
                                                    r10 = zKBAd4;
                                                    r12 = r13;
                                                    r16 = r16;
                                                } else {
                                                    id3FrameDUI84 = dUI84(zKBAd4, iMK94T, sMxPLer(i13, iJdF33N, r13, iJdF33N3, i12));
                                                    r10 = zKBAd4;
                                                    r12 = r13;
                                                    r16 = r16;
                                                }
                                            }
                                        }
                                        r17 = r16;
                                        i12 = iJdF33N4;
                                        r10 = zKBAd2;
                                        r12 = r10;
                                        r16 = r17;
                                    } catch (UnsupportedEncodingException unused2) {
                                        r10 = zKBAd2;
                                    }
                                }
                                if (id3FrameDUI84 == null) {
                                    String strSMxPLer = sMxPLer(i13, iJdF33N, r12, iJdF33N3, i12);
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(strSMxPLer).length() + 50);
                                    sb2.append("Failed to decode frame: id=");
                                    sb2.append(strSMxPLer);
                                    sb2.append(", frameSize=");
                                    sb2.append(iMK94T);
                                    O5Z56VT6.rjljd6i("Id3Decoder", sb2.toString());
                                }
                                r10.fIz14cTt(iIvfTYNl);
                                return id3FrameDUI84;
                            }
                            id3FrameDUI84 = yxejkub(zKBAd2, iMK94T);
                        }
                        r17 = 0;
                        i12 = iJdF33N4;
                        r10 = zKBAd2;
                        r12 = r10;
                        r16 = r17;
                        if (id3FrameDUI84 == null) {
                            String strSMxPLer2 = sMxPLer(i13, iJdF33N, r12, iJdF33N3, i12);
                            StringBuilder sb3 = new StringBuilder(String.valueOf(strSMxPLer2).length() + 50);
                            sb3.append("Failed to decode frame: id=");
                            sb3.append(strSMxPLer2);
                            sb3.append(", frameSize=");
                            sb3.append(iMK94T);
                            O5Z56VT6.rjljd6i("Id3Decoder", sb3.toString());
                        }
                        r10.fIz14cTt(iIvfTYNl);
                        return id3FrameDUI84;
                    } catch (UnsupportedEncodingException unused3) {
                        r10 = zKBAd2;
                        r16 = 0;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r11 = r10;
                }
            } catch (Throwable th4) {
                th = th4;
                r11 = zKBAd2;
            }
        } catch (UnsupportedEncodingException unused4) {
        }
    }

    public static TextInformationFrame rJCQt16(ZKBAd zKBAd, int i10, String str) {
        if (i10 < 1) {
            return null;
        }
        int iJdF33N = zKBAd.jdF33N();
        String strBsO5Vo = bsO5Vo(iJdF33N);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        zKBAd.zPJpxWz(bArr, 0, i11);
        return new TextInformationFrame(str, null, new String(bArr, 0, c1pvtY(bArr, 0, iJdF33N), strBsO5Vo));
    }

    public static ChapterTocFrame rjljd6i(ZKBAd zKBAd, int i10, int i11, boolean z10, int i12, MY3jR mY3jR) throws Throwable {
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iEImdmIyv = eImdmIyv(zKBAd.zDWsfFRp(), iIvfTYNl);
        String str = new String(zKBAd.zDWsfFRp(), iIvfTYNl, iEImdmIyv - iIvfTYNl, "ISO-8859-1");
        zKBAd.fIz14cTt(iEImdmIyv + 1);
        int iJdF33N = zKBAd.jdF33N();
        boolean z11 = (iJdF33N & 2) != 0;
        boolean z12 = (iJdF33N & 1) != 0;
        int iJdF33N2 = zKBAd.jdF33N();
        String[] strArr = new String[iJdF33N2];
        for (int i13 = 0; i13 < iJdF33N2; i13++) {
            int iIvfTYNl2 = zKBAd.ivfTYNl();
            int iEImdmIyv2 = eImdmIyv(zKBAd.zDWsfFRp(), iIvfTYNl2);
            strArr[i13] = new String(zKBAd.zDWsfFRp(), iIvfTYNl2, iEImdmIyv2 - iIvfTYNl2, "ISO-8859-1");
            zKBAd.fIz14cTt(iEImdmIyv2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = iIvfTYNl + i10;
        while (zKBAd.ivfTYNl() < i14) {
            Id3Frame id3FrameQLLw0g = qLLw0g(i11, zKBAd, z10, i12, mY3jR);
            if (id3FrameQLLw0g != null) {
                arrayList.add(id3FrameQLLw0g);
            }
        }
        return new ChapterTocFrame(str, z11, z12, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    public static UrlLinkFrame rtsRj(ZKBAd zKBAd, int i10, String str) {
        byte[] bArr = new byte[i10];
        zKBAd.zPJpxWz(bArr, 0, i10);
        return new UrlLinkFrame(str, null, new String(bArr, 0, eImdmIyv(bArr, 0), "ISO-8859-1"));
    }

    public static String sMxPLer(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    public static C0271AAnYcst uTIfLNK0(ZKBAd zKBAd) {
        if (zKBAd.eszJ2B0a() < 10) {
            O5Z56VT6.rjljd6i("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iZ3luKc = zKBAd.z3luKc();
        if (iZ3luKc != 4801587) {
            String str = String.format("%06X", Integer.valueOf(iZ3luKc));
            O5Z56VT6.rjljd6i("Id3Decoder", str.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(str) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
            return null;
        }
        int iJdF33N = zKBAd.jdF33N();
        zKBAd.sVizei(1);
        int iJdF33N2 = zKBAd.jdF33N();
        int iWtGiK9b = zKBAd.wtGiK9b();
        if (iJdF33N == 2) {
            if ((iJdF33N2 & 64) != 0) {
                O5Z56VT6.rjljd6i("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iJdF33N == 3) {
            if ((iJdF33N2 & 64) != 0) {
                int iUYRSwDm = zKBAd.uYRSwDm();
                zKBAd.sVizei(iUYRSwDm);
                iWtGiK9b -= iUYRSwDm + 4;
            }
        } else {
            if (iJdF33N != 4) {
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("Skipped ID3 tag with unsupported majorVersion=");
                sb2.append(iJdF33N);
                O5Z56VT6.rjljd6i("Id3Decoder", sb2.toString());
                return null;
            }
            if ((iJdF33N2 & 64) != 0) {
                int iWtGiK9b2 = zKBAd.wtGiK9b();
                zKBAd.sVizei(iWtGiK9b2 - 4);
                iWtGiK9b -= iWtGiK9b2;
            }
            if ((iJdF33N2 & 16) != 0) {
                iWtGiK9b -= 10;
            }
        }
        return new C0271AAnYcst(iJdF33N, iJdF33N < 4 && (iJdF33N2 & 128) != 0, iWtGiK9b);
    }

    public static MlltFrame uYRSwDm(ZKBAd zKBAd, int i10) {
        int iD3penA = zKBAd.d3penA();
        int iZ3luKc = zKBAd.z3luKc();
        int iZ3luKc2 = zKBAd.z3luKc();
        int iJdF33N = zKBAd.jdF33N();
        int iJdF33N2 = zKBAd.jdF33N();
        GMtmhHQ gMtmhHQ = new GMtmhHQ();
        gMtmhHQ.uTIfLNK0(zKBAd);
        int i11 = ((i10 - 10) * 8) / (iJdF33N + iJdF33N2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iOZ7qYn = gMtmhHQ.oZ7qYn(iJdF33N);
            int iOZ7qYn2 = gMtmhHQ.oZ7qYn(iJdF33N2);
            iArr[i12] = iOZ7qYn;
            iArr2[i12] = iOZ7qYn2;
        }
        return new MlltFrame(iD3penA, iZ3luKc, iZ3luKc2, iArr, iArr2);
    }

    public static PrivFrame yxejkub(ZKBAd zKBAd, int i10) {
        byte[] bArr = new byte[i10];
        zKBAd.zPJpxWz(bArr, 0, i10);
        int iEImdmIyv = eImdmIyv(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iEImdmIyv, "ISO-8859-1"), zDWsfFRp(bArr, iEImdmIyv + 1, i10));
    }

    public static byte[] zDWsfFRp(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? YcaGN.osx7Pl0E : Arrays.copyOfRange(bArr, i10, i11);
    }

    public static CommentFrame zPJpxWz(ZKBAd zKBAd, int i10) {
        if (i10 < 4) {
            return null;
        }
        int iJdF33N = zKBAd.jdF33N();
        String strBsO5Vo = bsO5Vo(iJdF33N);
        byte[] bArr = new byte[3];
        zKBAd.zPJpxWz(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        zKBAd.zPJpxWz(bArr2, 0, i11);
        int iC1pvtY = c1pvtY(bArr2, 0, iJdF33N);
        String str2 = new String(bArr2, 0, iC1pvtY, strBsO5Vo);
        int iN84TFkA9 = iC1pvtY + n84TFkA9(iJdF33N);
        return new CommentFrame(str, str2, mTWLV(bArr2, iN84TFkA9, c1pvtY(bArr2, iN84TFkA9, iJdF33N), strBsO5Vo));
    }

    @Override // zo31g.N1vNRFSd
    public Metadata aXYSYCVY(zo31g.RFQ3AA8 rfq3aa8, ByteBuffer byteBuffer) {
        return ivfTYNl(byteBuffer.array(), byteBuffer.limit());
    }

    public Metadata ivfTYNl(byte[] bArr, int i10) throws Throwable {
        ArrayList arrayList = new ArrayList();
        ZKBAd zKBAd = new ZKBAd(bArr, i10);
        C0271AAnYcst c0271AAnYcstUTIfLNK0 = uTIfLNK0(zKBAd);
        if (c0271AAnYcstUTIfLNK0 == null) {
            return null;
        }
        int iIvfTYNl = zKBAd.ivfTYNl();
        int i11 = c0271AAnYcstUTIfLNK0.eszJ2B0a == 2 ? 6 : 10;
        int iMK94T = c0271AAnYcstUTIfLNK0.eLbhX59K;
        if (c0271AAnYcstUTIfLNK0.aXYSYCVY) {
            iMK94T = mK94T(zKBAd, c0271AAnYcstUTIfLNK0.eLbhX59K);
        }
        zKBAd.aNB31q(iIvfTYNl + iMK94T);
        boolean z10 = false;
        if (!eTQUrp(zKBAd, c0271AAnYcstUTIfLNK0.eszJ2B0a, i11, false)) {
            if (c0271AAnYcstUTIfLNK0.eszJ2B0a != 4 || !eTQUrp(zKBAd, 4, i11, true)) {
                int i12 = c0271AAnYcstUTIfLNK0.eszJ2B0a;
                StringBuilder sb2 = new StringBuilder(56);
                sb2.append("Failed to validate ID3 tag with majorVersion=");
                sb2.append(i12);
                O5Z56VT6.rjljd6i("Id3Decoder", sb2.toString());
                return null;
            }
            z10 = true;
        }
        while (zKBAd.eszJ2B0a() >= i11) {
            Id3Frame id3FrameQLLw0g = qLLw0g(c0271AAnYcstUTIfLNK0.eszJ2B0a, zKBAd, z10, i11, this.eszJ2B0a);
            if (id3FrameQLLw0g != null) {
                arrayList.add(id3FrameQLLw0g);
            }
        }
        return new Metadata(arrayList);
    }

    public AAnYcst(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }
}
