package decofa;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import ce98vs.HicDZW;
import ce98vs.W7Cnq5;
import ce98vs.XbU7b;
import com.google.common.base.N1vNRFSd;
import java.util.List;
import kotlin.UByte;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends XbU7b {
    public final int jAM6dcNA;
    public final boolean mTWLV;
    public final int n84TFkA9;
    public final float oyaOvpOs;
    public final int rJCQt16;
    public final String rtsRj;
    public final ZKBAd yxejkub;

    public MY3jR(List list) {
        super("Tx3gDecoder");
        this.yxejkub = new ZKBAd();
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.rJCQt16 = 0;
            this.jAM6dcNA = -1;
            this.rtsRj = "sans-serif";
            this.mTWLV = false;
            this.oyaOvpOs = 0.85f;
            this.n84TFkA9 = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.rJCQt16 = bArr[24];
        this.jAM6dcNA = ((bArr[26] & UByte.MAX_VALUE) << 24) | ((bArr[27] & UByte.MAX_VALUE) << 16) | ((bArr[28] & UByte.MAX_VALUE) << 8) | (bArr[29] & UByte.MAX_VALUE);
        this.rtsRj = "Serif".equals(YcaGN.nyeBEo(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.n84TFkA9 = i10;
        boolean z10 = (bArr[0] & 32) != 0;
        this.mTWLV = z10;
        if (z10) {
            this.oyaOvpOs = YcaGN.yxejkub(((bArr[11] & UByte.MAX_VALUE) | ((bArr[10] & UByte.MAX_VALUE) << 8)) / i10, 0.0f, 0.95f);
        } else {
            this.oyaOvpOs = 0.85f;
        }
    }

    public static void fk0tr(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i10, i11, 16711713);
        }
    }

    public static void gA0EO(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z10 = (i10 & 1) != 0;
            boolean z11 = (i10 & 2) != 0;
            if (z10) {
                if (z11) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                }
            } else if (z11) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            }
            boolean z12 = (i10 & 4) != 0;
            if (z12) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (z12 || z10 || z11) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
        }
    }

    public static void jdF33N(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    public static void wtGiK9b(boolean z10) throws HicDZW {
        if (!z10) {
            throw new HicDZW("Unexpected subtitle format.");
        }
    }

    public static String z3luKc(ZKBAd zKBAd) throws HicDZW {
        char cDUI84;
        wtGiK9b(zKBAd.eszJ2B0a() >= 2);
        int iD3penA = zKBAd.d3penA();
        if (iD3penA == 0) {
            return "";
        }
        return (zKBAd.eszJ2B0a() < 2 || !((cDUI84 = zKBAd.dUI84()) == 65279 || cDUI84 == 65534)) ? zKBAd.nyeBEo(iD3penA, N1vNRFSd.eLbhX59K) : zKBAd.nyeBEo(iD3penA, N1vNRFSd.osx7Pl0E);
    }

    @Override // ce98vs.XbU7b
    public W7Cnq5 mK94T(byte[] bArr, int i10, boolean z10) throws HicDZW {
        this.yxejkub.ydGaB1bU(bArr, i10);
        String strZ3luKc = z3luKc(this.yxejkub);
        if (strZ3luKc.isEmpty()) {
            return AAnYcst.vo5p9AUA;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strZ3luKc);
        gA0EO(spannableStringBuilder, this.rJCQt16, 0, 0, spannableStringBuilder.length(), 16711680);
        jdF33N(spannableStringBuilder, this.jAM6dcNA, -1, 0, spannableStringBuilder.length(), 16711680);
        fk0tr(spannableStringBuilder, this.rtsRj, 0, spannableStringBuilder.length());
        float fYxejkub = this.oyaOvpOs;
        while (this.yxejkub.eszJ2B0a() >= 8) {
            int iIvfTYNl = this.yxejkub.ivfTYNl();
            int iUYRSwDm = this.yxejkub.uYRSwDm();
            int iUYRSwDm2 = this.yxejkub.uYRSwDm();
            if (iUYRSwDm2 == 1937013100) {
                wtGiK9b(this.yxejkub.eszJ2B0a() >= 2);
                int iD3penA = this.yxejkub.d3penA();
                for (int i11 = 0; i11 < iD3penA; i11++) {
                    nyeBEo(this.yxejkub, spannableStringBuilder);
                }
            } else if (iUYRSwDm2 == 1952608120 && this.mTWLV) {
                wtGiK9b(this.yxejkub.eszJ2B0a() >= 2);
                fYxejkub = YcaGN.yxejkub(this.yxejkub.d3penA() / this.n84TFkA9, 0.0f, 0.95f);
            }
            this.yxejkub.fIz14cTt(iIvfTYNl + iUYRSwDm);
        }
        return new AAnYcst(new ce98vs.AAnYcst.C0786AAnYcst().yxejkub(spannableStringBuilder).oZ7qYn(fYxejkub, 0).rjljd6i(0).eszJ2B0a());
    }

    public final void nyeBEo(ZKBAd zKBAd, SpannableStringBuilder spannableStringBuilder) throws HicDZW {
        wtGiK9b(zKBAd.eszJ2B0a() >= 12);
        int iD3penA = zKBAd.d3penA();
        int iD3penA2 = zKBAd.d3penA();
        zKBAd.sVizei(2);
        int iJdF33N = zKBAd.jdF33N();
        zKBAd.sVizei(1);
        int iUYRSwDm = zKBAd.uYRSwDm();
        if (iD3penA2 > spannableStringBuilder.length()) {
            int length = spannableStringBuilder.length();
            StringBuilder sb2 = new StringBuilder(68);
            sb2.append("Truncating styl end (");
            sb2.append(iD3penA2);
            sb2.append(") to cueText.length() (");
            sb2.append(length);
            sb2.append(").");
            O5Z56VT6.rjljd6i("Tx3gDecoder", sb2.toString());
            iD3penA2 = spannableStringBuilder.length();
        }
        int i10 = iD3penA2;
        if (iD3penA < i10) {
            gA0EO(spannableStringBuilder, iJdF33N, this.rJCQt16, iD3penA, i10, 0);
            jdF33N(spannableStringBuilder, iUYRSwDm, this.jAM6dcNA, iD3penA, i10, 0);
            return;
        }
        StringBuilder sb3 = new StringBuilder(60);
        sb3.append("Ignoring styl with start (");
        sb3.append(iD3penA);
        sb3.append(") >= end (");
        sb3.append(i10);
        sb3.append(").");
        O5Z56VT6.rjljd6i("Tx3gDecoder", sb3.toString());
    }
}
