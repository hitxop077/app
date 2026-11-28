package e2ock;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import ce98vs.Bv3FS;
import ce98vs.VVpVRy;
import ce98vs.W7Cnq5;
import easypay.manager.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.text.Typography;
import net.one97.paytm.scannpay.BR;
import t3jmd7k.GMtmhHQ;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends N1vNRFSd {
    public C1338RFQ3AA8 mTWLV;
    public final AAnYcst[] q1ORKN;
    public final int qLLw0g;
    public int rJCQt16;
    public AAnYcst uTIfLNK0;
    public List uYRSwDm;
    public List yxejkub;
    public final boolean zPJpxWz;
    public final ZKBAd dUI84 = new ZKBAd();
    public final GMtmhHQ oZ7qYn = new GMtmhHQ();
    public int rjljd6i = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final int c1pvtY;
        public static final int eImdmIyv;
        public static final int[] eTQUrp;
        public static final int[] fk0tr;
        public static final int[] gA0EO;
        public static final int[] jdF33N;
        public static final int[] mK94T;
        public static final int[] nyeBEo;
        public static final int sMxPLer = oZ7qYn(2, 2, 2, 0);
        public static final boolean[] wtGiK9b;
        public static final int[] z3luKc;
        public int bsO5Vo;
        public int dUI84;
        public boolean eLbhX59K;
        public int ivfTYNl;
        public int jAM6dcNA;
        public int mTWLV;
        public int n84TFkA9;
        public int oZ7qYn;
        public boolean osx7Pl0E;
        public int oyaOvpOs;
        public int q1ORKN;
        public boolean qLLw0g;
        public int rJCQt16;
        public int rjljd6i;
        public int rtsRj;
        public int uTIfLNK0;
        public int uYRSwDm;
        public int yxejkub;
        public boolean zDWsfFRp;
        public int zPJpxWz;
        public final List eszJ2B0a = new ArrayList();
        public final SpannableStringBuilder aXYSYCVY = new SpannableStringBuilder();

        static {
            int iOZ7qYn = oZ7qYn(0, 0, 0, 0);
            c1pvtY = iOZ7qYn;
            int iOZ7qYn2 = oZ7qYn(0, 0, 0, 3);
            eImdmIyv = iOZ7qYn2;
            mK94T = new int[]{0, 0, 0, 0, 0, 2, 0};
            eTQUrp = new int[]{0, 0, 0, 0, 0, 0, 2};
            nyeBEo = new int[]{3, 3, 3, 3, 3, 3, 1};
            wtGiK9b = new boolean[]{false, false, false, true, true, true, false};
            jdF33N = new int[]{iOZ7qYn, iOZ7qYn2, iOZ7qYn, iOZ7qYn, iOZ7qYn2, iOZ7qYn, iOZ7qYn};
            gA0EO = new int[]{0, 1, 2, 3, 4, 3, 4};
            fk0tr = new int[]{0, 0, 0, 0, 0, 3, 3};
            z3luKc = new int[]{iOZ7qYn, iOZ7qYn, iOZ7qYn, iOZ7qYn, iOZ7qYn, iOZ7qYn2, iOZ7qYn2};
        }

        public AAnYcst() {
            q1ORKN();
        }

        public static int dUI84(int i10, int i11, int i12) {
            return oZ7qYn(i10, i11, i12, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        public static int oZ7qYn(int i10, int i11, int i12, int i13) {
            int i14;
            t3jmd7k.MY3jR.eLbhX59K(i10, 0, 4);
            t3jmd7k.MY3jR.eLbhX59K(i11, 0, 4);
            t3jmd7k.MY3jR.eLbhX59K(i12, 0, 4);
            t3jmd7k.MY3jR.eLbhX59K(i13, 0, 4);
            if (i13 == 0 || i13 == 1) {
                i14 = 255;
            } else if (i13 == 2) {
                i14 = 127;
            } else if (i13 != 3) {
                i14 = 255;
            } else {
                i14 = 0;
            }
            return Color.argb(i14, i10 > 1 ? 255 : 0, i11 > 1 ? 255 : 0, i12 > 1 ? 255 : 0);
        }

        public void aXYSYCVY() {
            int length = this.aXYSYCVY.length();
            if (length > 0) {
                this.aXYSYCVY.delete(length - 1, length);
            }
        }

        public MY3jR eLbhX59K() {
            Layout.Alignment alignment;
            float f10;
            float f11;
            if (zPJpxWz()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i10 = 0; i10 < this.eszJ2B0a.size(); i10++) {
                spannableStringBuilder.append((CharSequence) this.eszJ2B0a.get(i10));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) zDWsfFRp());
            int i11 = this.q1ORKN;
            int i12 = 2;
            if (i11 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i11 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    int i13 = this.q1ORKN;
                    StringBuilder sb2 = new StringBuilder(43);
                    sb2.append("Unexpected justification value: ");
                    sb2.append(i13);
                    throw new IllegalArgumentException(sb2.toString());
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            if (this.osx7Pl0E) {
                f10 = this.oZ7qYn / 99.0f;
                f11 = this.dUI84 / 99.0f;
            } else {
                f10 = this.oZ7qYn / 209.0f;
                f11 = this.dUI84 / 74.0f;
            }
            float f12 = (f10 * 0.9f) + 0.05f;
            float f13 = (f11 * 0.9f) + 0.05f;
            int i14 = this.rjljd6i;
            int i15 = i14 / 3 == 0 ? 0 : i14 / 3 == 1 ? 1 : 2;
            if (i14 % 3 == 0) {
                i12 = 0;
            } else if (i14 % 3 == 1) {
                i12 = 1;
            }
            return new MY3jR(spannableStringBuilder, alignment, f13, 0, i15, f12, i12, -3.4028235E38f, this.yxejkub != c1pvtY, this.yxejkub, this.ivfTYNl);
        }

        public void eszJ2B0a(char c10) {
            if (c10 != '\n') {
                this.aXYSYCVY.append(c10);
                return;
            }
            this.eszJ2B0a.add(zDWsfFRp());
            this.aXYSYCVY.clear();
            if (this.mTWLV != -1) {
                this.mTWLV = 0;
            }
            if (this.rJCQt16 != -1) {
                this.rJCQt16 = 0;
            }
            if (this.jAM6dcNA != -1) {
                this.jAM6dcNA = 0;
            }
            if (this.oyaOvpOs != -1) {
                this.oyaOvpOs = 0;
            }
            while (true) {
                if ((!this.qLLw0g || this.eszJ2B0a.size() < this.zPJpxWz) && this.eszJ2B0a.size() < 15) {
                    return;
                } else {
                    this.eszJ2B0a.remove(0);
                }
            }
        }

        public void ivfTYNl() {
            this.eszJ2B0a.clear();
            this.aXYSYCVY.clear();
            this.mTWLV = -1;
            this.rJCQt16 = -1;
            this.jAM6dcNA = -1;
            this.oyaOvpOs = -1;
            this.bsO5Vo = 0;
        }

        public void mTWLV(boolean z10) {
            this.zDWsfFRp = z10;
        }

        public void osx7Pl0E(boolean z10, boolean z11, boolean z12, int i10, boolean z13, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.eLbhX59K = true;
            this.zDWsfFRp = z10;
            this.qLLw0g = z11;
            this.ivfTYNl = i10;
            this.osx7Pl0E = z13;
            this.dUI84 = i11;
            this.oZ7qYn = i12;
            this.rjljd6i = i15;
            int i18 = i13 + 1;
            if (this.zPJpxWz != i18) {
                this.zPJpxWz = i18;
                while (true) {
                    if ((!z11 || this.eszJ2B0a.size() < this.zPJpxWz) && this.eszJ2B0a.size() < 15) {
                        break;
                    } else {
                        this.eszJ2B0a.remove(0);
                    }
                }
            }
            if (i16 != 0 && this.uTIfLNK0 != i16) {
                this.uTIfLNK0 = i16;
                int i19 = i16 - 1;
                rJCQt16(jdF33N[i19], eImdmIyv, wtGiK9b[i19], 0, eTQUrp[i19], nyeBEo[i19], mK94T[i19]);
            }
            if (i17 == 0 || this.uYRSwDm == i17) {
                return;
            }
            this.uYRSwDm = i17;
            int i20 = i17 - 1;
            uTIfLNK0(0, 1, 1, false, false, fk0tr[i20], gA0EO[i20]);
            uYRSwDm(sMxPLer, z3luKc[i20], c1pvtY);
        }

        public void q1ORKN() {
            ivfTYNl();
            this.eLbhX59K = false;
            this.zDWsfFRp = false;
            this.ivfTYNl = 4;
            this.osx7Pl0E = false;
            this.dUI84 = 0;
            this.oZ7qYn = 0;
            this.rjljd6i = 0;
            this.zPJpxWz = 15;
            this.qLLw0g = true;
            this.q1ORKN = 0;
            this.uTIfLNK0 = 0;
            this.uYRSwDm = 0;
            int i10 = c1pvtY;
            this.yxejkub = i10;
            this.rtsRj = sMxPLer;
            this.n84TFkA9 = i10;
        }

        public boolean qLLw0g() {
            return this.zDWsfFRp;
        }

        public void rJCQt16(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
            this.yxejkub = i10;
            this.q1ORKN = i15;
        }

        public boolean rjljd6i() {
            return this.eLbhX59K;
        }

        public void uTIfLNK0(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
            if (this.mTWLV != -1) {
                if (!z10) {
                    this.aXYSYCVY.setSpan(new StyleSpan(2), this.mTWLV, this.aXYSYCVY.length(), 33);
                    this.mTWLV = -1;
                }
            } else if (z10) {
                this.mTWLV = this.aXYSYCVY.length();
            }
            if (this.rJCQt16 == -1) {
                if (z11) {
                    this.rJCQt16 = this.aXYSYCVY.length();
                }
            } else {
                if (z11) {
                    return;
                }
                this.aXYSYCVY.setSpan(new UnderlineSpan(), this.rJCQt16, this.aXYSYCVY.length(), 33);
                this.rJCQt16 = -1;
            }
        }

        public void uYRSwDm(int i10, int i11, int i12) {
            if (this.jAM6dcNA != -1 && this.rtsRj != i10) {
                this.aXYSYCVY.setSpan(new ForegroundColorSpan(this.rtsRj), this.jAM6dcNA, this.aXYSYCVY.length(), 33);
            }
            if (i10 != sMxPLer) {
                this.jAM6dcNA = this.aXYSYCVY.length();
                this.rtsRj = i10;
            }
            if (this.oyaOvpOs != -1 && this.n84TFkA9 != i11) {
                this.aXYSYCVY.setSpan(new BackgroundColorSpan(this.n84TFkA9), this.oyaOvpOs, this.aXYSYCVY.length(), 33);
            }
            if (i11 != c1pvtY) {
                this.oyaOvpOs = this.aXYSYCVY.length();
                this.n84TFkA9 = i11;
            }
        }

        public void yxejkub(int i10, int i11) {
            if (this.bsO5Vo != i10) {
                eszJ2B0a('\n');
            }
            this.bsO5Vo = i10;
        }

        public SpannableString zDWsfFRp() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.aXYSYCVY);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.mTWLV != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.mTWLV, length, 33);
                }
                if (this.rJCQt16 != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.rJCQt16, length, 33);
                }
                if (this.jAM6dcNA != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.rtsRj), this.jAM6dcNA, length, 33);
                }
                if (this.oyaOvpOs != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.n84TFkA9), this.oyaOvpOs, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public boolean zPJpxWz() {
            if (rjljd6i()) {
                return this.eszJ2B0a.isEmpty() && this.aXYSYCVY.length() == 0;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final Comparator eLbhX59K = new Comparator() { // from class: e2ock.AAnYcst
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((RFQ3AA8.MY3jR) obj2).aXYSYCVY, ((RFQ3AA8.MY3jR) obj).aXYSYCVY);
            }
        };
        public final int aXYSYCVY;
        public final ce98vs.AAnYcst eszJ2B0a;

        public MY3jR(CharSequence charSequence, Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13, int i14) {
            ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcstUYRSwDm = new ce98vs.AAnYcst.C0786AAnYcst().yxejkub(charSequence).mTWLV(alignment).oZ7qYn(f10, i10).rjljd6i(i11).qLLw0g(f11).q1ORKN(i12).uYRSwDm(f12);
            if (z10) {
                c0786AAnYcstUYRSwDm.rtsRj(i13);
            }
            this.eszJ2B0a = c0786AAnYcstUYRSwDm.eszJ2B0a();
            this.aXYSYCVY = i14;
        }
    }

    /* JADX INFO: renamed from: e2ock.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1338RFQ3AA8 {
        public final int aXYSYCVY;
        public final byte[] eLbhX59K;
        public final int eszJ2B0a;
        public int zDWsfFRp = 0;

        public C1338RFQ3AA8(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = new byte[(i11 * 2) - 1];
        }
    }

    public RFQ3AA8(int i10, List list) {
        this.qLLw0g = i10 == -1 ? 1 : i10;
        this.zPJpxWz = list != null && t3jmd7k.N1vNRFSd.osx7Pl0E(list);
        this.q1ORKN = new AAnYcst[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.q1ORKN[i11] = new AAnYcst();
        }
        this.uTIfLNK0 = this.q1ORKN[0];
    }

    private void gA0EO() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.q1ORKN[i10].q1ORKN();
        }
    }

    private List mTWLV() {
        MY3jR mY3jRELbhX59K;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            if (!this.q1ORKN[i10].zPJpxWz() && this.q1ORKN[i10].qLLw0g() && (mY3jRELbhX59K = this.q1ORKN[i10].eLbhX59K()) != null) {
                arrayList.add(mY3jRELbhX59K);
            }
        }
        Collections.sort(arrayList, MY3jR.eLbhX59K);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(((MY3jR) arrayList.get(i11)).eszJ2B0a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    @Override // e2ock.N1vNRFSd, ce98vs.GU39Hcg
    public /* bridge */ /* synthetic */ void aXYSYCVY(long j10) {
        super.aXYSYCVY(j10);
    }

    public final void bsO5Vo(int i10) {
        if (i10 == 127) {
            this.uTIfLNK0.eszJ2B0a((char) 9835);
        } else {
            this.uTIfLNK0.eszJ2B0a((char) (i10 & 255));
        }
    }

    public final void c1pvtY(int i10) {
        if (i10 == 32) {
            this.uTIfLNK0.eszJ2B0a(' ');
            return;
        }
        if (i10 == 33) {
            this.uTIfLNK0.eszJ2B0a(Typography.nbsp);
            return;
        }
        if (i10 == 37) {
            this.uTIfLNK0.eszJ2B0a(Typography.ellipsis);
            return;
        }
        if (i10 == 42) {
            this.uTIfLNK0.eszJ2B0a((char) 352);
            return;
        }
        if (i10 == 44) {
            this.uTIfLNK0.eszJ2B0a((char) 338);
            return;
        }
        if (i10 == 63) {
            this.uTIfLNK0.eszJ2B0a((char) 376);
            return;
        }
        if (i10 == 57) {
            this.uTIfLNK0.eszJ2B0a(Typography.tm);
            return;
        }
        if (i10 == 58) {
            this.uTIfLNK0.eszJ2B0a((char) 353);
            return;
        }
        if (i10 == 60) {
            this.uTIfLNK0.eszJ2B0a((char) 339);
            return;
        }
        if (i10 == 61) {
            this.uTIfLNK0.eszJ2B0a((char) 8480);
            return;
        }
        switch (i10) {
            case 48:
                this.uTIfLNK0.eszJ2B0a((char) 9608);
                break;
            case 49:
                this.uTIfLNK0.eszJ2B0a(Typography.leftSingleQuote);
                break;
            case 50:
                this.uTIfLNK0.eszJ2B0a(Typography.rightSingleQuote);
                break;
            case 51:
                this.uTIfLNK0.eszJ2B0a(Typography.leftDoubleQuote);
                break;
            case 52:
                this.uTIfLNK0.eszJ2B0a(Typography.rightDoubleQuote);
                break;
            case 53:
                this.uTIfLNK0.eszJ2B0a(Typography.bullet);
                break;
            default:
                switch (i10) {
                    case 118:
                        this.uTIfLNK0.eszJ2B0a((char) 8539);
                        break;
                    case 119:
                        this.uTIfLNK0.eszJ2B0a((char) 8540);
                        break;
                    case 120:
                        this.uTIfLNK0.eszJ2B0a((char) 8541);
                        break;
                    case 121:
                        this.uTIfLNK0.eszJ2B0a((char) 8542);
                        break;
                    case 122:
                        this.uTIfLNK0.eszJ2B0a((char) 9474);
                        break;
                    case 123:
                        this.uTIfLNK0.eszJ2B0a((char) 9488);
                        break;
                    case 124:
                        this.uTIfLNK0.eszJ2B0a((char) 9492);
                        break;
                    case 125:
                        this.uTIfLNK0.eszJ2B0a((char) 9472);
                        break;
                    case 126:
                        this.uTIfLNK0.eszJ2B0a((char) 9496);
                        break;
                    case 127:
                        this.uTIfLNK0.eszJ2B0a((char) 9484);
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder(33);
                        sb2.append("Invalid G2 character: ");
                        sb2.append(i10);
                        O5Z56VT6.rjljd6i("Cea708Decoder", sb2.toString());
                        break;
                }
                break;
        }
    }

    @Override // e2ock.N1vNRFSd
    /* JADX INFO: renamed from: dUI84 */
    public /* bridge */ /* synthetic */ Bv3FS eszJ2B0a() {
        return super.eszJ2B0a();
    }

    public final void eImdmIyv(int i10) {
        if (i10 == 160) {
            this.uTIfLNK0.eszJ2B0a((char) 13252);
            return;
        }
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("Invalid G3 character: ");
        sb2.append(i10);
        O5Z56VT6.rjljd6i("Cea708Decoder", sb2.toString());
        this.uTIfLNK0.eszJ2B0a('_');
    }

    public final void eTQUrp() {
        int iOZ7qYn = AAnYcst.oZ7qYn(this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2));
        int iOZ7qYn2 = AAnYcst.oZ7qYn(this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2));
        this.oZ7qYn.jAM6dcNA(2);
        this.uTIfLNK0.uYRSwDm(iOZ7qYn, iOZ7qYn2, AAnYcst.dUI84(this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2)));
    }

    @Override // e2ock.N1vNRFSd, btej7.LNd998w
    public void flush() {
        super.flush();
        this.uYRSwDm = null;
        this.yxejkub = null;
        this.rJCQt16 = 0;
        this.uTIfLNK0 = this.q1ORKN[0];
        gA0EO();
        this.mTWLV = null;
    }

    @Override // e2ock.N1vNRFSd
    public W7Cnq5 ivfTYNl() {
        List list = this.uYRSwDm;
        this.yxejkub = list;
        return new XbU7b((List) t3jmd7k.MY3jR.ivfTYNl(list));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void jAM6dcNA(int i10) {
        int i11 = 1;
        switch (i10) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i12 = i10 - 128;
                if (this.rJCQt16 != i12) {
                    this.rJCQt16 = i12;
                    this.uTIfLNK0 = this.q1ORKN[i12];
                }
                break;
            case 136:
                while (i11 <= 8) {
                    if (this.oZ7qYn.dUI84()) {
                        this.q1ORKN[8 - i11].ivfTYNl();
                    }
                    i11++;
                }
                break;
            case 137:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.oZ7qYn.dUI84()) {
                        this.q1ORKN[8 - i13].mTWLV(true);
                    }
                }
                break;
            case BR.view /* 138 */:
                while (i11 <= 8) {
                    if (this.oZ7qYn.dUI84()) {
                        this.q1ORKN[8 - i11].mTWLV(false);
                    }
                    i11++;
                }
                break;
            case 139:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.oZ7qYn.dUI84()) {
                        AAnYcst aAnYcst = this.q1ORKN[8 - i14];
                        aAnYcst.mTWLV(!aAnYcst.qLLw0g());
                    }
                }
                break;
            case BR.viewModel /* 140 */:
                while (i11 <= 8) {
                    if (this.oZ7qYn.dUI84()) {
                        this.q1ORKN[8 - i11].q1ORKN();
                    }
                    i11++;
                }
                break;
            case 141:
                this.oZ7qYn.jAM6dcNA(8);
                break;
            case 142:
                break;
            case 143:
                gA0EO();
                break;
            case 144:
                if (this.uTIfLNK0.rjljd6i()) {
                    mK94T();
                } else {
                    this.oZ7qYn.jAM6dcNA(16);
                }
                break;
            case 145:
                if (this.uTIfLNK0.rjljd6i()) {
                    eTQUrp();
                } else {
                    this.oZ7qYn.jAM6dcNA(24);
                }
                break;
            case 146:
                if (this.uTIfLNK0.rjljd6i()) {
                    nyeBEo();
                } else {
                    this.oZ7qYn.jAM6dcNA(16);
                }
                break;
            case 147:
            case 148:
            case Constants.ACTION_CAPTCHA_VIEWER /* 149 */:
            case Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN /* 150 */:
            default:
                StringBuilder sb2 = new StringBuilder(31);
                sb2.append("Invalid C1 command: ");
                sb2.append(i10);
                O5Z56VT6.rjljd6i("Cea708Decoder", sb2.toString());
                break;
            case Constants.ACTION_PASSWORD_VIEWER /* 151 */:
                if (this.uTIfLNK0.rjljd6i()) {
                    wtGiK9b();
                } else {
                    this.oZ7qYn.jAM6dcNA(32);
                }
                break;
            case Constants.ACTION_UID_VIEWER /* 152 */:
            case Constants.ACTION_REMOVE_NB_LAYOUT /* 153 */:
            case Constants.ACTION_PASSWORD_FOUND /* 154 */:
            case Constants.ACTION_START_NB_OTP /* 155 */:
            case Constants.ACTION_DELAY_PASSWORD_FOUND /* 156 */:
            case Constants.ACTION_SAVE_CUST_ID /* 157 */:
            case Constants.ACTION_INCORRECT_OTP /* 158 */:
            case Constants.ACTION_NB_NEXT_BTN_CLICKED /* 159 */:
                int i15 = i10 - 152;
                n84TFkA9(i15);
                if (this.rJCQt16 != i15) {
                    this.rJCQt16 = i15;
                    this.uTIfLNK0 = this.q1ORKN[i15];
                }
                break;
        }
    }

    public final void jdF33N() {
        C1338RFQ3AA8 c1338rfq3aa8 = this.mTWLV;
        int i10 = c1338rfq3aa8.zDWsfFRp;
        int i11 = c1338rfq3aa8.aXYSYCVY;
        if (i10 != (i11 * 2) - 1) {
            int i12 = c1338rfq3aa8.eszJ2B0a;
            StringBuilder sb2 = new StringBuilder(115);
            sb2.append("DtvCcPacket ended prematurely; size is ");
            sb2.append((i11 * 2) - 1);
            sb2.append(", but current index is ");
            sb2.append(i10);
            sb2.append(" (sequence number ");
            sb2.append(i12);
            sb2.append(");");
            O5Z56VT6.aXYSYCVY("Cea708Decoder", sb2.toString());
        }
        GMtmhHQ gMtmhHQ = this.oZ7qYn;
        C1338RFQ3AA8 c1338rfq3aa9 = this.mTWLV;
        gMtmhHQ.yxejkub(c1338rfq3aa9.eLbhX59K, c1338rfq3aa9.zDWsfFRp);
        int iOZ7qYn = this.oZ7qYn.oZ7qYn(3);
        int iOZ7qYn2 = this.oZ7qYn.oZ7qYn(5);
        if (iOZ7qYn == 7) {
            this.oZ7qYn.jAM6dcNA(2);
            iOZ7qYn = this.oZ7qYn.oZ7qYn(6);
            if (iOZ7qYn < 7) {
                StringBuilder sb3 = new StringBuilder(44);
                sb3.append("Invalid extended service number: ");
                sb3.append(iOZ7qYn);
                O5Z56VT6.rjljd6i("Cea708Decoder", sb3.toString());
            }
        }
        if (iOZ7qYn2 == 0) {
            if (iOZ7qYn != 0) {
                StringBuilder sb4 = new StringBuilder(59);
                sb4.append("serviceNumber is non-zero (");
                sb4.append(iOZ7qYn);
                sb4.append(") when blockSize is 0");
                O5Z56VT6.rjljd6i("Cea708Decoder", sb4.toString());
                return;
            }
            return;
        }
        if (iOZ7qYn != this.qLLw0g) {
            return;
        }
        int iIvfTYNl = this.oZ7qYn.ivfTYNl() + (iOZ7qYn2 * 8);
        boolean z10 = false;
        while (this.oZ7qYn.aXYSYCVY() > 0 && this.oZ7qYn.ivfTYNl() < iIvfTYNl) {
            int iOZ7qYn3 = this.oZ7qYn.oZ7qYn(8);
            if (iOZ7qYn3 == 16) {
                int iOZ7qYn4 = this.oZ7qYn.oZ7qYn(8);
                if (iOZ7qYn4 <= 31) {
                    rtsRj(iOZ7qYn4);
                } else {
                    if (iOZ7qYn4 <= 127) {
                        c1pvtY(iOZ7qYn4);
                    } else if (iOZ7qYn4 <= 159) {
                        oyaOvpOs(iOZ7qYn4);
                    } else if (iOZ7qYn4 <= 255) {
                        eImdmIyv(iOZ7qYn4);
                    } else {
                        StringBuilder sb5 = new StringBuilder(37);
                        sb5.append("Invalid extended command: ");
                        sb5.append(iOZ7qYn4);
                        O5Z56VT6.rjljd6i("Cea708Decoder", sb5.toString());
                    }
                    z10 = true;
                }
            } else if (iOZ7qYn3 <= 31) {
                rJCQt16(iOZ7qYn3);
            } else {
                if (iOZ7qYn3 <= 127) {
                    bsO5Vo(iOZ7qYn3);
                } else if (iOZ7qYn3 <= 159) {
                    jAM6dcNA(iOZ7qYn3);
                } else if (iOZ7qYn3 <= 255) {
                    sMxPLer(iOZ7qYn3);
                } else {
                    StringBuilder sb6 = new StringBuilder(33);
                    sb6.append("Invalid base command: ");
                    sb6.append(iOZ7qYn3);
                    O5Z56VT6.rjljd6i("Cea708Decoder", sb6.toString());
                }
                z10 = true;
            }
        }
        if (z10) {
            this.uYRSwDm = mTWLV();
        }
    }

    public final void mK94T() {
        this.uTIfLNK0.uTIfLNK0(this.oZ7qYn.oZ7qYn(4), this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.dUI84(), this.oZ7qYn.dUI84(), this.oZ7qYn.oZ7qYn(3), this.oZ7qYn.oZ7qYn(3));
    }

    public final void n84TFkA9(int i10) {
        AAnYcst aAnYcst = this.q1ORKN[i10];
        this.oZ7qYn.jAM6dcNA(2);
        boolean zDUI84 = this.oZ7qYn.dUI84();
        boolean zDUI85 = this.oZ7qYn.dUI84();
        boolean zDUI86 = this.oZ7qYn.dUI84();
        int iOZ7qYn = this.oZ7qYn.oZ7qYn(3);
        boolean zDUI87 = this.oZ7qYn.dUI84();
        int iOZ7qYn2 = this.oZ7qYn.oZ7qYn(7);
        int iOZ7qYn3 = this.oZ7qYn.oZ7qYn(8);
        int iOZ7qYn4 = this.oZ7qYn.oZ7qYn(4);
        int iOZ7qYn5 = this.oZ7qYn.oZ7qYn(4);
        this.oZ7qYn.jAM6dcNA(2);
        int iOZ7qYn6 = this.oZ7qYn.oZ7qYn(6);
        this.oZ7qYn.jAM6dcNA(2);
        aAnYcst.osx7Pl0E(zDUI84, zDUI85, zDUI86, iOZ7qYn, zDUI87, iOZ7qYn2, iOZ7qYn3, iOZ7qYn5, iOZ7qYn6, iOZ7qYn4, this.oZ7qYn.oZ7qYn(3), this.oZ7qYn.oZ7qYn(3));
    }

    public final void nyeBEo() {
        this.oZ7qYn.jAM6dcNA(4);
        int iOZ7qYn = this.oZ7qYn.oZ7qYn(4);
        this.oZ7qYn.jAM6dcNA(2);
        this.uTIfLNK0.yxejkub(iOZ7qYn, this.oZ7qYn.oZ7qYn(6));
    }

    @Override // e2ock.N1vNRFSd
    /* JADX INFO: renamed from: oZ7qYn */
    public /* bridge */ /* synthetic */ VVpVRy eLbhX59K() {
        return super.eLbhX59K();
    }

    @Override // e2ock.N1vNRFSd
    public void osx7Pl0E(Bv3FS bv3FS) {
        ByteBuffer byteBuffer = (ByteBuffer) t3jmd7k.MY3jR.ivfTYNl(bv3FS.gmzPK);
        this.dUI84.ydGaB1bU(byteBuffer.array(), byteBuffer.limit());
        while (this.dUI84.eszJ2B0a() >= 3) {
            int iJdF33N = this.dUI84.jdF33N();
            int i10 = iJdF33N & 3;
            boolean z10 = (iJdF33N & 4) == 4;
            byte bJdF33N = (byte) this.dUI84.jdF33N();
            byte bJdF33N2 = (byte) this.dUI84.jdF33N();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        yxejkub();
                        int i11 = (bJdF33N & 192) >> 6;
                        int i12 = this.rjljd6i;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            gA0EO();
                            int i13 = this.rjljd6i;
                            StringBuilder sb2 = new StringBuilder(71);
                            sb2.append("Sequence number discontinuity. previous=");
                            sb2.append(i13);
                            sb2.append(" current=");
                            sb2.append(i11);
                            O5Z56VT6.rjljd6i("Cea708Decoder", sb2.toString());
                        }
                        this.rjljd6i = i11;
                        int i14 = bJdF33N & 63;
                        if (i14 == 0) {
                            i14 = 64;
                        }
                        C1338RFQ3AA8 c1338rfq3aa8 = new C1338RFQ3AA8(i11, i14);
                        this.mTWLV = c1338rfq3aa8;
                        byte[] bArr = c1338rfq3aa8.eLbhX59K;
                        int i15 = c1338rfq3aa8.zDWsfFRp;
                        c1338rfq3aa8.zDWsfFRp = i15 + 1;
                        bArr[i15] = bJdF33N2;
                    } else {
                        t3jmd7k.MY3jR.eszJ2B0a(i10 == 2);
                        C1338RFQ3AA8 c1338rfq3aa9 = this.mTWLV;
                        if (c1338rfq3aa9 == null) {
                            O5Z56VT6.eLbhX59K("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c1338rfq3aa9.eLbhX59K;
                            int i16 = c1338rfq3aa9.zDWsfFRp;
                            int i17 = i16 + 1;
                            c1338rfq3aa9.zDWsfFRp = i17;
                            bArr2[i16] = bJdF33N;
                            c1338rfq3aa9.zDWsfFRp = i16 + 2;
                            bArr2[i17] = bJdF33N2;
                        }
                    }
                    C1338RFQ3AA8 c1338rfq3aa10 = this.mTWLV;
                    if (c1338rfq3aa10.zDWsfFRp == (c1338rfq3aa10.aXYSYCVY * 2) - 1) {
                        yxejkub();
                    }
                }
            }
        }
    }

    public final void oyaOvpOs(int i10) {
        if (i10 <= 135) {
            this.oZ7qYn.jAM6dcNA(32);
            return;
        }
        if (i10 <= 143) {
            this.oZ7qYn.jAM6dcNA(40);
        } else if (i10 <= 159) {
            this.oZ7qYn.jAM6dcNA(2);
            this.oZ7qYn.jAM6dcNA(this.oZ7qYn.oZ7qYn(6) * 8);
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

    public final void rJCQt16(int i10) {
        if (i10 != 0) {
            if (i10 == 3) {
                this.uYRSwDm = mTWLV();
                return;
            }
            if (i10 == 8) {
                this.uTIfLNK0.aXYSYCVY();
                return;
            }
            switch (i10) {
                case 12:
                    gA0EO();
                    break;
                case 13:
                    this.uTIfLNK0.eszJ2B0a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i10 >= 17 && i10 <= 23) {
                        StringBuilder sb2 = new StringBuilder(55);
                        sb2.append("Currently unsupported COMMAND_EXT1 Command: ");
                        sb2.append(i10);
                        O5Z56VT6.rjljd6i("Cea708Decoder", sb2.toString());
                        this.oZ7qYn.jAM6dcNA(8);
                    } else if (i10 >= 24 && i10 <= 31) {
                        StringBuilder sb3 = new StringBuilder(54);
                        sb3.append("Currently unsupported COMMAND_P16 Command: ");
                        sb3.append(i10);
                        O5Z56VT6.rjljd6i("Cea708Decoder", sb3.toString());
                        this.oZ7qYn.jAM6dcNA(16);
                    } else {
                        StringBuilder sb4 = new StringBuilder(31);
                        sb4.append("Invalid C0 command: ");
                        sb4.append(i10);
                        O5Z56VT6.rjljd6i("Cea708Decoder", sb4.toString());
                    }
                    break;
            }
        }
    }

    @Override // e2ock.N1vNRFSd, btej7.LNd998w
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    public final void rtsRj(int i10) {
        if (i10 <= 7) {
            return;
        }
        if (i10 <= 15) {
            this.oZ7qYn.jAM6dcNA(8);
        } else if (i10 <= 23) {
            this.oZ7qYn.jAM6dcNA(16);
        } else if (i10 <= 31) {
            this.oZ7qYn.jAM6dcNA(24);
        }
    }

    public final void sMxPLer(int i10) {
        this.uTIfLNK0.eszJ2B0a((char) (i10 & 255));
    }

    public final void wtGiK9b() {
        int iOZ7qYn = AAnYcst.oZ7qYn(this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2));
        int iOZ7qYn2 = this.oZ7qYn.oZ7qYn(2);
        int iDUI84 = AAnYcst.dUI84(this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2), this.oZ7qYn.oZ7qYn(2));
        if (this.oZ7qYn.dUI84()) {
            iOZ7qYn2 |= 4;
        }
        boolean zDUI84 = this.oZ7qYn.dUI84();
        int iOZ7qYn3 = this.oZ7qYn.oZ7qYn(2);
        int iOZ7qYn4 = this.oZ7qYn.oZ7qYn(2);
        int iOZ7qYn5 = this.oZ7qYn.oZ7qYn(2);
        this.oZ7qYn.jAM6dcNA(8);
        this.uTIfLNK0.rJCQt16(iOZ7qYn, iDUI84, zDUI84, iOZ7qYn2, iOZ7qYn3, iOZ7qYn4, iOZ7qYn5);
    }

    public final void yxejkub() {
        if (this.mTWLV == null) {
            return;
        }
        jdF33N();
        this.mTWLV = null;
    }
}
