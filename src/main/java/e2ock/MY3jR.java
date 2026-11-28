package e2ock;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import ce98vs.Bv3FS;
import ce98vs.VVpVRy;
import ce98vs.W7Cnq5;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.manager.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends N1vNRFSd {
    public long c1pvtY;
    public boolean jAM6dcNA;
    public int mTWLV;
    public byte n84TFkA9;
    public final int oZ7qYn;
    public byte oyaOvpOs;
    public final long qLLw0g;
    public int rJCQt16;
    public final int rjljd6i;
    public boolean rtsRj;
    public boolean sMxPLer;
    public List uYRSwDm;
    public List yxejkub;
    public final int zPJpxWz;
    public static final int[] eImdmIyv = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] mK94T = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] eTQUrp = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] nyeBEo = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, Constants.EASY_PAY_GENERIC_CALLBACK, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    public static final int[] wtGiK9b = {174, SFConstants.STATIC_COMBO_52_RATIO_WIDTH, SFMiYa.PP_GOLD_PAYMENT_REQUEST_CODE, 191, 8482, 162, SFConstants.STATIC_COMBO_48_RATIO_WIDTH, 9834, 224, 32, 232, 226, SDKConstants.REQUEST_CODE_UPI_SET_PIN, 238, 244, 251};
    public static final int[] jdF33N = {193, 201, 211, 218, SFMiYa.REQUEST_CHECK_SETTINGS, 252, 8216, Constants.ACTION_NB_WV_LOGIN_CLICKED, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, SFMiYa.PP_SAVED_CARD_REQUEST_CODE, 200, 202, 203, CJRWalletConstants.BALANCE_INSUFFICIENT, 206, 207, 239, SFMiYa.REQUEST_CODE_CAMERA_UPLOAD, 217, 249, 219, 171, UpiCollectViewNew.REQUEST_CODE_UPI_APP};
    public static final int[] gA0EO = {195, 227, 205, 204, 236, 210, 242, SFMiYa.REQUEST_CODE_PIC_UPLOAD, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, SFMiYa.REQUEST_CODE_IMAGE_CROP, 246, 223, 165, HomeRevampV3.BANNER_2XN_CELL_HEIGHT_DP, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] fk0tr = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public final ZKBAd dUI84 = new ZKBAd();
    public final ArrayList q1ORKN = new ArrayList();
    public C1336MY3jR uTIfLNK0 = new C1336MY3jR(0, 4);
    public int bsO5Vo = 0;

    /* JADX INFO: renamed from: e2ock.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1336MY3jR {
        public int dUI84;
        public int ivfTYNl;
        public int oZ7qYn;
        public int osx7Pl0E;
        public int zDWsfFRp;
        public final List eszJ2B0a = new ArrayList();
        public final List aXYSYCVY = new ArrayList();
        public final StringBuilder eLbhX59K = new StringBuilder();

        /* JADX INFO: renamed from: e2ock.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C1337MY3jR {
            public final boolean aXYSYCVY;
            public int eLbhX59K;
            public final int eszJ2B0a;

            public C1337MY3jR(int i10, boolean z10, int i11) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = z10;
                this.eLbhX59K = i11;
            }
        }

        public C1336MY3jR(int i10, int i11) {
            zPJpxWz(i10);
            this.oZ7qYn = i11;
        }

        public static void rJCQt16(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }

        public static void uYRSwDm(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12) {
            if (i12 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
        }

        public static void yxejkub(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
        }

        public ce98vs.AAnYcst dUI84(int i10) {
            float f10;
            int i11 = this.ivfTYNl + this.osx7Pl0E;
            int i12 = 32 - i11;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i13 = 0; i13 < this.aXYSYCVY.size(); i13++) {
                spannableStringBuilder.append(YcaGN.oZuW0((CharSequence) this.aXYSYCVY.get(i13), i12));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(YcaGN.oZuW0(oZ7qYn(), i12));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i12 - spannableStringBuilder.length();
            int i14 = i11 - length;
            if (i10 == Integer.MIN_VALUE) {
                i10 = (this.dUI84 != 2 || (Math.abs(i14) >= 3 && length >= 0)) ? (this.dUI84 != 2 || i14 <= 0) ? 0 : 2 : 1;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i11 = 32 - length;
                }
                f10 = ((i11 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i15 = this.zDWsfFRp;
            if (i15 > 7) {
                i15 -= 17;
            } else if (this.dUI84 == 1) {
                i15 -= this.oZ7qYn - 1;
            }
            return new ce98vs.AAnYcst.C0786AAnYcst().yxejkub(spannableStringBuilder).mTWLV(Layout.Alignment.ALIGN_NORMAL).oZ7qYn(i15, 1).qLLw0g(f10).q1ORKN(i10).eszJ2B0a();
        }

        public void ivfTYNl(char c10) {
            if (this.eLbhX59K.length() < 32) {
                this.eLbhX59K.append(c10);
            }
        }

        public void mTWLV(int i10, boolean z10) {
            this.eszJ2B0a.add(new C1337MY3jR(i10, z10, this.eLbhX59K.length()));
        }

        public final SpannableString oZ7qYn() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.eLbhX59K);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 < this.eszJ2B0a.size()) {
                C1337MY3jR c1337MY3jR = (C1337MY3jR) this.eszJ2B0a.get(i14);
                boolean z11 = c1337MY3jR.aXYSYCVY;
                int i16 = c1337MY3jR.eszJ2B0a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = MY3jR.eTQUrp[i16];
                    }
                    z10 = z12;
                }
                int i17 = c1337MY3jR.eLbhX59K;
                i14++;
                if (i17 != (i14 < this.eszJ2B0a.size() ? ((C1337MY3jR) this.eszJ2B0a.get(i14)).eLbhX59K : length)) {
                    if (i10 != -1 && !z11) {
                        rJCQt16(spannableStringBuilder, i10, i17);
                        i10 = -1;
                    } else if (i10 == -1 && z11) {
                        i10 = i17;
                    }
                    if (i11 != -1 && !z10) {
                        yxejkub(spannableStringBuilder, i11, i17);
                        i11 = -1;
                    } else if (i11 == -1 && z10) {
                        i11 = i17;
                    }
                    if (i13 != i12) {
                        uYRSwDm(spannableStringBuilder, i15, i17, i12);
                        i12 = i13;
                        i15 = i17;
                    }
                }
            }
            if (i10 != -1 && i10 != length) {
                rJCQt16(spannableStringBuilder, i10, length);
            }
            if (i11 != -1 && i11 != length) {
                yxejkub(spannableStringBuilder, i11, length);
            }
            if (i15 != length) {
                uYRSwDm(spannableStringBuilder, i15, length, i12);
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void osx7Pl0E() {
            int length = this.eLbhX59K.length();
            if (length > 0) {
                this.eLbhX59K.delete(length - 1, length);
                for (int size = this.eszJ2B0a.size() - 1; size >= 0; size--) {
                    C1337MY3jR c1337MY3jR = (C1337MY3jR) this.eszJ2B0a.get(size);
                    int i10 = c1337MY3jR.eLbhX59K;
                    if (i10 != length) {
                        return;
                    }
                    c1337MY3jR.eLbhX59K = i10 - 1;
                }
            }
        }

        public void q1ORKN(int i10) {
            this.dUI84 = i10;
        }

        public void qLLw0g() {
            this.aXYSYCVY.add(oZ7qYn());
            this.eLbhX59K.setLength(0);
            this.eszJ2B0a.clear();
            int iMin = Math.min(this.oZ7qYn, this.zDWsfFRp);
            while (this.aXYSYCVY.size() >= iMin) {
                this.aXYSYCVY.remove(0);
            }
        }

        public boolean rjljd6i() {
            return this.eszJ2B0a.isEmpty() && this.aXYSYCVY.isEmpty() && this.eLbhX59K.length() == 0;
        }

        public void uTIfLNK0(int i10) {
            this.oZ7qYn = i10;
        }

        public void zPJpxWz(int i10) {
            this.dUI84 = i10;
            this.eszJ2B0a.clear();
            this.aXYSYCVY.clear();
            this.eLbhX59K.setLength(0);
            this.zDWsfFRp = 15;
            this.ivfTYNl = 0;
            this.osx7Pl0E = 0;
        }
    }

    public MY3jR(String str, int i10, long j10) {
        this.qLLw0g = j10 > 0 ? j10 * 1000 : -9223372036854775807L;
        this.oZ7qYn = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.zPJpxWz = 0;
            this.rjljd6i = 0;
        } else if (i10 == 2) {
            this.zPJpxWz = 1;
            this.rjljd6i = 0;
        } else if (i10 == 3) {
            this.zPJpxWz = 0;
            this.rjljd6i = 1;
        } else if (i10 != 4) {
            O5Z56VT6.rjljd6i("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.zPJpxWz = 0;
            this.rjljd6i = 0;
        } else {
            this.zPJpxWz = 1;
            this.rjljd6i = 1;
        }
        sgXstV(0);
        myMyVU();
        this.sMxPLer = true;
        this.c1pvtY = -9223372036854775807L;
    }

    public static char bsO5Vo(byte b10) {
        return (char) wtGiK9b[b10 & 15];
    }

    public static boolean ceTXybVl(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    public static boolean d3penA(byte b10) {
        return 1 <= b10 && b10 <= 15;
    }

    public static boolean eTQUrp(byte b10, byte b11) {
        return (b10 & 246) == 18 && (b11 & 224) == 32;
    }

    public static boolean egsKh(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 48;
    }

    public static boolean gA0EO(byte b10) {
        return (b10 & 240) == 16;
    }

    public static boolean jdF33N(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & 192) == 64;
    }

    public static boolean mK94T(byte b10) {
        return (b10 & 224) == 0;
    }

    public static char mTWLV(byte b10) {
        return (char) nyeBEo[(b10 & ByteCompanionObject.MAX_VALUE) - 32];
    }

    public static char n84TFkA9(byte b10, byte b11) {
        return (b10 & 1) == 0 ? rtsRj(b11) : oyaOvpOs(b11);
    }

    public static boolean nyeBEo(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    public static char oyaOvpOs(byte b10) {
        return (char) gA0EO[b10 & 31];
    }

    public static int rJCQt16(byte b10) {
        return (b10 >> 3) & 1;
    }

    public static char rtsRj(byte b10) {
        return (char) jdF33N[b10 & 31];
    }

    public static boolean wtGiK9b(byte b10, byte b11) {
        return (b10 & 246) == 20 && (b11 & 240) == 32;
    }

    public static boolean z3luKc(byte b10) {
        return (b10 & 247) == 20;
    }

    public final boolean aNB31q() {
        return (this.qLLw0g == -9223372036854775807L || this.c1pvtY == -9223372036854775807L || zPJpxWz() - this.c1pvtY < this.qLLw0g) ? false : true;
    }

    @Override // e2ock.N1vNRFSd, ce98vs.GU39Hcg
    public /* bridge */ /* synthetic */ void aXYSYCVY(long j10) {
        super.aXYSYCVY(j10);
    }

    public final void c1pvtY(byte b10) {
        if (b10 == 32) {
            sgXstV(2);
            return;
        }
        if (b10 == 41) {
            sgXstV(3);
            return;
        }
        switch (b10) {
            case 37:
                sgXstV(1);
                ydGaB1bU(2);
                break;
            case 38:
                sgXstV(1);
                ydGaB1bU(3);
                break;
            case 39:
                sgXstV(1);
                ydGaB1bU(4);
                break;
            default:
                int i10 = this.mTWLV;
                if (i10 != 0) {
                    if (b10 != 33) {
                        switch (b10) {
                            case 44:
                                this.uYRSwDm = Collections.EMPTY_LIST;
                                if (i10 == 1 || i10 == 3) {
                                    myMyVU();
                                }
                                break;
                            case 45:
                                if (i10 == 1 && !this.uTIfLNK0.rjljd6i()) {
                                    this.uTIfLNK0.qLLw0g();
                                    break;
                                }
                                break;
                            case 46:
                                myMyVU();
                                break;
                            case 47:
                                this.uYRSwDm = jAM6dcNA();
                                myMyVU();
                                break;
                        }
                    } else {
                        this.uTIfLNK0.osx7Pl0E();
                        break;
                    }
                }
                break;
        }
    }

    @Override // e2ock.N1vNRFSd
    /* JADX INFO: renamed from: dUI84 */
    public /* bridge */ /* synthetic */ Bv3FS eszJ2B0a() {
        return super.eszJ2B0a();
    }

    public final void eImdmIyv(byte b10, byte b11) {
        int i10 = eImdmIyv[b10 & 7];
        if ((b11 & 32) != 0) {
            i10++;
        }
        if (i10 != this.uTIfLNK0.zDWsfFRp) {
            if (this.mTWLV != 1 && !this.uTIfLNK0.rjljd6i()) {
                C1336MY3jR c1336MY3jR = new C1336MY3jR(this.mTWLV, this.rJCQt16);
                this.uTIfLNK0 = c1336MY3jR;
                this.q1ORKN.add(c1336MY3jR);
            }
            this.uTIfLNK0.zDWsfFRp = i10;
        }
        boolean z10 = (b11 & 16) == 16;
        boolean z11 = (b11 & 1) == 1;
        int i11 = (b11 >> 1) & 7;
        this.uTIfLNK0.mTWLV(z10 ? 8 : i11, z11);
        if (z10) {
            this.uTIfLNK0.ivfTYNl = mK94T[i11];
        }
    }

    public final void f4bPf(byte b10, byte b11) {
        if (d3penA(b10)) {
            this.sMxPLer = false;
            return;
        }
        if (z3luKc(b10)) {
            if (b11 != 32 && b11 != 47) {
                switch (b11) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b11) {
                            case 42:
                            case 43:
                                this.sMxPLer = false;
                                break;
                        }
                        return;
                }
            }
            this.sMxPLer = true;
        }
    }

    public final boolean fIz14cTt(byte b10) {
        if (mK94T(b10)) {
            this.bsO5Vo = rJCQt16(b10);
        }
        return this.bsO5Vo == this.zPJpxWz;
    }

    public final boolean fk0tr(boolean z10, byte b10, byte b11) {
        if (!z10 || !gA0EO(b10)) {
            this.rtsRj = false;
        } else {
            if (this.rtsRj && this.oyaOvpOs == b10 && this.n84TFkA9 == b11) {
                this.rtsRj = false;
                return true;
            }
            this.rtsRj = true;
            this.oyaOvpOs = b10;
            this.n84TFkA9 = b11;
        }
        return false;
    }

    @Override // e2ock.N1vNRFSd, btej7.LNd998w
    public void flush() {
        super.flush();
        this.uYRSwDm = null;
        this.yxejkub = null;
        sgXstV(0);
        ydGaB1bU(4);
        myMyVU();
        this.jAM6dcNA = false;
        this.rtsRj = false;
        this.oyaOvpOs = (byte) 0;
        this.n84TFkA9 = (byte) 0;
        this.bsO5Vo = 0;
        this.sMxPLer = true;
        this.c1pvtY = -9223372036854775807L;
    }

    @Override // e2ock.N1vNRFSd
    public W7Cnq5 ivfTYNl() {
        List list = this.uYRSwDm;
        this.yxejkub = list;
        return new XbU7b((List) t3jmd7k.MY3jR.ivfTYNl(list));
    }

    public final List jAM6dcNA() {
        int size = this.q1ORKN.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            ce98vs.AAnYcst aAnYcstDUI84 = ((C1336MY3jR) this.q1ORKN.get(i10)).dUI84(Integer.MIN_VALUE);
            arrayList.add(aAnYcstDUI84);
            if (aAnYcstDUI84 != null) {
                iMin = Math.min(iMin, aAnYcstDUI84.dNE3s);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            ce98vs.AAnYcst aAnYcst = (ce98vs.AAnYcst) arrayList.get(i11);
            if (aAnYcst != null) {
                if (aAnYcst.dNE3s != iMin) {
                    aAnYcst = (ce98vs.AAnYcst) t3jmd7k.MY3jR.ivfTYNl(((C1336MY3jR) this.q1ORKN.get(i11)).dUI84(iMin));
                }
                arrayList2.add(aAnYcst);
            }
        }
        return arrayList2;
    }

    public final void myMyVU() {
        this.uTIfLNK0.zPJpxWz(this.mTWLV);
        this.q1ORKN.clear();
        this.q1ORKN.add(this.uTIfLNK0);
    }

    @Override // e2ock.N1vNRFSd, btej7.LNd998w
    /* JADX INFO: renamed from: oZ7qYn */
    public VVpVRy eLbhX59K() {
        VVpVRy vVpVRyRjljd6i;
        VVpVRy vVpVRyELbhX59K = super.eLbhX59K();
        if (vVpVRyELbhX59K != null) {
            return vVpVRyELbhX59K;
        }
        if (!aNB31q() || (vVpVRyRjljd6i = rjljd6i()) == null) {
            return null;
        }
        this.uYRSwDm = Collections.EMPTY_LIST;
        this.c1pvtY = -9223372036854775807L;
        vVpVRyRjljd6i.oyaOvpOs(zPJpxWz(), ivfTYNl(), LongCompanionObject.MAX_VALUE);
        return vVpVRyRjljd6i;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    @Override // e2ock.N1vNRFSd
    public void osx7Pl0E(Bv3FS bv3FS) {
        boolean z10;
        ByteBuffer byteBuffer = (ByteBuffer) t3jmd7k.MY3jR.ivfTYNl(bv3FS.gmzPK);
        this.dUI84.ydGaB1bU(byteBuffer.array(), byteBuffer.limit());
        boolean z11 = false;
        while (true) {
            int iEszJ2B0a = this.dUI84.eszJ2B0a();
            int i10 = this.oZ7qYn;
            if (iEszJ2B0a < i10) {
                break;
            }
            byte bJdF33N = i10 == 2 ? (byte) -4 : (byte) this.dUI84.jdF33N();
            int iJdF33N = this.dUI84.jdF33N();
            int iJdF33N2 = this.dUI84.jdF33N();
            if ((bJdF33N & 2) == 0 && (bJdF33N & 1) == this.rjljd6i) {
                byte b10 = (byte) (iJdF33N & 127);
                byte b11 = (byte) (iJdF33N2 & 127);
                if (b10 != 0 || b11 != 0) {
                    boolean z12 = this.jAM6dcNA;
                    if ((bJdF33N & 4) == 4) {
                        boolean[] zArr = fk0tr;
                        if (zArr[iJdF33N] && zArr[iJdF33N2]) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    this.jAM6dcNA = z10;
                    if (!fk0tr(z10, b10, b11)) {
                        if (this.jAM6dcNA) {
                            f4bPf(b10, b11);
                            if (this.sMxPLer && fIz14cTt(b10)) {
                                if (!mK94T(b10)) {
                                    this.uTIfLNK0.ivfTYNl(mTWLV(b10));
                                    if ((b11 & 224) != 0) {
                                        this.uTIfLNK0.ivfTYNl(mTWLV(b11));
                                    }
                                } else if (egsKh(b10, b11)) {
                                    this.uTIfLNK0.ivfTYNl(bsO5Vo(b11));
                                } else if (eTQUrp(b10, b11)) {
                                    this.uTIfLNK0.osx7Pl0E();
                                    this.uTIfLNK0.ivfTYNl(n84TFkA9(b10, b11));
                                } else if (nyeBEo(b10, b11)) {
                                    sMxPLer(b11);
                                } else if (jdF33N(b10, b11)) {
                                    eImdmIyv(b10, b11);
                                } else if (ceTXybVl(b10, b11)) {
                                    this.uTIfLNK0.osx7Pl0E = b11 - 32;
                                } else if (wtGiK9b(b10, b11)) {
                                    c1pvtY(b11);
                                }
                                z11 = true;
                            }
                        } else if (z12) {
                            myMyVU();
                            z11 = true;
                        }
                    }
                }
            }
        }
        if (z11) {
            int i11 = this.mTWLV;
            if (i11 == 1 || i11 == 3) {
                this.uYRSwDm = jAM6dcNA();
                this.c1pvtY = zPJpxWz();
            }
        }
    }

    @Override // e2ock.N1vNRFSd
    /* JADX INFO: renamed from: q1ORKN */
    public /* bridge */ /* synthetic */ void zDWsfFRp(Bv3FS bv3FS) {
        super.zDWsfFRp(bv3FS);
    }

    @Override // e2ock.N1vNRFSd
    public boolean qLLw0g() {
        return this.uYRSwDm != this.yxejkub;
    }

    public final void sMxPLer(byte b10) {
        this.uTIfLNK0.ivfTYNl(' ');
        this.uTIfLNK0.mTWLV((b10 >> 1) & 7, (b10 & 1) == 1);
    }

    public final void sgXstV(int i10) {
        int i11 = this.mTWLV;
        if (i11 == i10) {
            return;
        }
        this.mTWLV = i10;
        if (i10 == 3) {
            for (int i12 = 0; i12 < this.q1ORKN.size(); i12++) {
                ((C1336MY3jR) this.q1ORKN.get(i12)).q1ORKN(i10);
            }
            return;
        }
        myMyVU();
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.uYRSwDm = Collections.EMPTY_LIST;
        }
    }

    public final void ydGaB1bU(int i10) {
        this.rJCQt16 = i10;
        this.uTIfLNK0.uTIfLNK0(i10);
    }

    @Override // e2ock.N1vNRFSd, btej7.LNd998w
    public void release() {
    }
}
