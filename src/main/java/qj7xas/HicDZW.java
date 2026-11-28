package qj7xas;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.collection.Jg4Z0Io9;
import bdf11f7.Gyx10a;
import bdf11f7.U080F;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;
import gvghbx0k.JmXmcSi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ue0wz.Bv3FS;
import ue0wz.Lx1jI;
import ue0wz.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW extends qj7xas.AAnYcst {
    public final com.airbnb.lottie.HicDZW aNB31q;
    public bdf11f7.MY3jR akPTh9t;
    public bdf11f7.MY3jR bzHsCEa;
    public final Paint ceTXybVl;
    public final Map d3penA;
    public bdf11f7.MY3jR dhljW;
    public final Paint egsKh;
    public final Jg4Z0Io9 f4bPf;
    public JmXmcSi fIz14cTt;
    public final RectF fk0tr;
    public final StringBuilder gA0EO;
    public bdf11f7.MY3jR gOqrBax;
    public bdf11f7.MY3jR hOK23P5;
    public bdf11f7.MY3jR htsFy;
    public bdf11f7.MY3jR jNLC3lHE;
    public bdf11f7.MY3jR kOOHmYh;
    public bdf11f7.MY3jR m7KrVcu;
    public final List myMyVU;
    public bdf11f7.MY3jR oqgjooY;
    public bdf11f7.MY3jR rrOpSI;
    public bdf11f7.MY3jR sVizei;
    public final U080F sgXstV;
    public bdf11f7.MY3jR wZvYQ;
    public final QChIE25g ydGaB1bU;
    public bdf11f7.MY3jR yiLiUsMh;
    public final Matrix z3luKc;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Paint {
        public AAnYcst(int i10) {
            super(i10);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Paint {
        public MY3jR(int i10) {
            super(i10);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[h7sblt.AAnYcst.MY3jR.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[h7sblt.AAnYcst.MY3jR.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[h7sblt.AAnYcst.MY3jR.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[h7sblt.AAnYcst.MY3jR.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public HicDZW(QChIE25g qChIE25g, N1vNRFSd n1vNRFSd) {
        Bv3FS bv3FS;
        Bv3FS bv3FS2;
        ue0wz.LNd998w lNd998w;
        Bv3FS bv3FS3;
        ue0wz.LNd998w lNd998w2;
        Bv3FS bv3FS4;
        ue0wz.LNd998w lNd998w3;
        VVpVRy vVpVRy;
        ue0wz.LNd998w lNd998w4;
        VVpVRy vVpVRy2;
        ue0wz.AAnYcst aAnYcst;
        VVpVRy vVpVRy3;
        ue0wz.AAnYcst aAnYcst2;
        VVpVRy vVpVRy4;
        ue0wz.MY3jR mY3jR;
        VVpVRy vVpVRy5;
        ue0wz.MY3jR mY3jR2;
        super(qChIE25g, n1vNRFSd);
        this.gA0EO = new StringBuilder(2);
        this.fk0tr = new RectF();
        this.z3luKc = new Matrix();
        this.egsKh = new MY3jR(1);
        this.ceTXybVl = new AAnYcst(1);
        this.d3penA = new HashMap();
        this.f4bPf = new Jg4Z0Io9();
        this.myMyVU = new ArrayList();
        this.fIz14cTt = JmXmcSi.INDEX;
        this.ydGaB1bU = qChIE25g;
        this.aNB31q = n1vNRFSd.eLbhX59K();
        U080F u080fEszJ2B0a = n1vNRFSd.oyaOvpOs().eszJ2B0a();
        this.sgXstV = u080fEszJ2B0a;
        u080fEszJ2B0a.eszJ2B0a(this);
        rjljd6i(u080fEszJ2B0a);
        Lx1jI lx1jIN84TFkA9 = n1vNRFSd.n84TFkA9();
        if (lx1jIN84TFkA9 != null && (vVpVRy5 = lx1jIN84TFkA9.eszJ2B0a) != null && (mY3jR2 = vVpVRy5.eszJ2B0a) != null) {
            bdf11f7.MY3jR mY3jREszJ2B0a = mY3jR2.eszJ2B0a();
            this.sVizei = mY3jREszJ2B0a;
            mY3jREszJ2B0a.eszJ2B0a(this);
            rjljd6i(this.sVizei);
        }
        if (lx1jIN84TFkA9 != null && (vVpVRy4 = lx1jIN84TFkA9.eszJ2B0a) != null && (mY3jR = vVpVRy4.aXYSYCVY) != null) {
            bdf11f7.MY3jR mY3jREszJ2B0a2 = mY3jR.eszJ2B0a();
            this.rrOpSI = mY3jREszJ2B0a2;
            mY3jREszJ2B0a2.eszJ2B0a(this);
            rjljd6i(this.rrOpSI);
        }
        if (lx1jIN84TFkA9 != null && (vVpVRy3 = lx1jIN84TFkA9.eszJ2B0a) != null && (aAnYcst2 = vVpVRy3.eLbhX59K) != null) {
            bdf11f7.LNd998w lNd998wEszJ2B0a = aAnYcst2.eszJ2B0a();
            this.yiLiUsMh = lNd998wEszJ2B0a;
            lNd998wEszJ2B0a.eszJ2B0a(this);
            rjljd6i(this.yiLiUsMh);
        }
        if (lx1jIN84TFkA9 != null && (vVpVRy2 = lx1jIN84TFkA9.eszJ2B0a) != null && (aAnYcst = vVpVRy2.zDWsfFRp) != null) {
            bdf11f7.LNd998w lNd998wEszJ2B0a2 = aAnYcst.eszJ2B0a();
            this.bzHsCEa = lNd998wEszJ2B0a2;
            lNd998wEszJ2B0a2.eszJ2B0a(this);
            rjljd6i(this.bzHsCEa);
        }
        if (lx1jIN84TFkA9 != null && (vVpVRy = lx1jIN84TFkA9.eszJ2B0a) != null && (lNd998w4 = vVpVRy.ivfTYNl) != null) {
            bdf11f7.MY3jR mY3jREszJ2B0a3 = lNd998w4.eszJ2B0a();
            this.kOOHmYh = mY3jREszJ2B0a3;
            mY3jREszJ2B0a3.eszJ2B0a(this);
            rjljd6i(this.kOOHmYh);
        }
        if (lx1jIN84TFkA9 != null && (bv3FS4 = lx1jIN84TFkA9.aXYSYCVY) != null && (lNd998w3 = bv3FS4.eszJ2B0a) != null) {
            bdf11f7.MY3jR mY3jREszJ2B0a4 = lNd998w3.eszJ2B0a();
            this.oqgjooY = mY3jREszJ2B0a4;
            mY3jREszJ2B0a4.eszJ2B0a(this);
            rjljd6i(this.oqgjooY);
        }
        if (lx1jIN84TFkA9 != null && (bv3FS3 = lx1jIN84TFkA9.aXYSYCVY) != null && (lNd998w2 = bv3FS3.aXYSYCVY) != null) {
            bdf11f7.MY3jR mY3jREszJ2B0a5 = lNd998w2.eszJ2B0a();
            this.htsFy = mY3jREszJ2B0a5;
            mY3jREszJ2B0a5.eszJ2B0a(this);
            rjljd6i(this.htsFy);
        }
        if (lx1jIN84TFkA9 != null && (bv3FS2 = lx1jIN84TFkA9.aXYSYCVY) != null && (lNd998w = bv3FS2.eLbhX59K) != null) {
            bdf11f7.MY3jR mY3jREszJ2B0a6 = lNd998w.eszJ2B0a();
            this.dhljW = mY3jREszJ2B0a6;
            mY3jREszJ2B0a6.eszJ2B0a(this);
            rjljd6i(this.dhljW);
        }
        if (lx1jIN84TFkA9 == null || (bv3FS = lx1jIN84TFkA9.aXYSYCVY) == null) {
            return;
        }
        this.fIz14cTt = bv3FS.zDWsfFRp;
    }

    public final String aNB31q(String str, int i10) {
        int iCodePointAt = str.codePointAt(i10);
        int iCharCount = Character.charCount(iCodePointAt) + i10;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!dhljW(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j10 = iCodePointAt;
        if (this.f4bPf.eLbhX59K(j10)) {
            return (String) this.f4bPf.zDWsfFRp(j10);
        }
        this.gA0EO.setLength(0);
        while (i10 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i10);
            this.gA0EO.appendCodePoint(iCodePointAt3);
            i10 += Character.charCount(iCodePointAt3);
        }
        String string = this.gA0EO.toString();
        this.f4bPf.rjljd6i(j10, string);
        return string;
    }

    @Override // qj7xas.AAnYcst, f3xyot.N1vNRFSd
    public void aXYSYCVY(RectF rectF, Matrix matrix, boolean z10) {
        super.aXYSYCVY(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, this.aNB31q.aXYSYCVY().width(), this.aNB31q.aXYSYCVY().height());
    }

    public final List akPTh9t(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    public final List baBvqf(String str, float f10, h7sblt.RFQ3AA8 rfq3aa8, float f11, float f12, boolean z10) {
        float fMeasureText;
        int i10 = 0;
        int i11 = 0;
        boolean z11 = false;
        int i12 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char cCharAt = str.charAt(i13);
            if (z10) {
                h7sblt.LNd998w lNd998w = (h7sblt.LNd998w) this.aNB31q.eLbhX59K().ivfTYNl(h7sblt.LNd998w.eLbhX59K(cCharAt, rfq3aa8.eszJ2B0a(), rfq3aa8.eLbhX59K()));
                if (lNd998w != null) {
                    fMeasureText = ((float) lNd998w.aXYSYCVY()) * f11 * j05nfv3.Bv3FS.ivfTYNl();
                }
            } else {
                fMeasureText = this.egsKh.measureText(str.substring(i13, i13 + 1));
            }
            float f16 = fMeasureText + f12;
            if (cCharAt == ' ') {
                z11 = true;
                f15 = f16;
            } else if (z11) {
                z11 = false;
                i12 = i13;
                f14 = f16;
            } else {
                f14 += f16;
            }
            f13 += f16;
            if (f10 > 0.0f && f13 >= f10 && cCharAt != ' ') {
                i10++;
                LNd998w lNd998wKOOHmYh = kOOHmYh(i10);
                if (i12 == i11) {
                    String strSubstring = str.substring(i11, i13);
                    String strTrim = strSubstring.trim();
                    lNd998wKOOHmYh.eLbhX59K(strTrim, (f13 - f16) - ((strTrim.length() - strSubstring.length()) * f15));
                    i11 = i13;
                    i12 = i11;
                    f13 = f16;
                    f14 = f13;
                } else {
                    String strSubstring2 = str.substring(i11, i12 - 1);
                    String strTrim2 = strSubstring2.trim();
                    lNd998wKOOHmYh.eLbhX59K(strTrim2, ((f13 - f14) - ((strSubstring2.length() - strTrim2.length()) * f15)) - f15);
                    f13 = f14;
                    i11 = i12;
                }
            }
        }
        if (f13 > 0.0f) {
            i10++;
            kOOHmYh(i10).eLbhX59K(str.substring(i11), f13);
        }
        return this.myMyVU.subList(0, i10);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:22:0x0095  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00be  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cb  */
    public final void bzHsCEa(h7sblt.AAnYcst aAnYcst, h7sblt.RFQ3AA8 rfq3aa8, Canvas canvas, int i10) {
        float fFloatValue;
        float fIvfTYNl;
        List listAkPTh9t;
        int size;
        int i11;
        int i12;
        int length;
        PointF pointF;
        float f10;
        float f11;
        List listBaBvqf;
        int i13;
        LNd998w lNd998w;
        float f12;
        int i14;
        HicDZW hicDZW = this;
        h7sblt.AAnYcst aAnYcst2 = aAnYcst;
        h7sblt.RFQ3AA8 rfq3aa9 = rfq3aa8;
        Typeface typefaceOqgjooY = hicDZW.oqgjooY(rfq3aa9);
        if (typefaceOqgjooY == null) {
            return;
        }
        String str = aAnYcst2.eszJ2B0a;
        hicDZW.ydGaB1bU.zlPyDfl();
        hicDZW.egsKh.setTypeface(typefaceOqgjooY);
        bdf11f7.MY3jR mY3jR = hicDZW.wZvYQ;
        float fFloatValue2 = mY3jR != null ? ((Float) mY3jR.oZ7qYn()).floatValue() : aAnYcst2.eLbhX59K;
        hicDZW.egsKh.setTextSize(j05nfv3.Bv3FS.ivfTYNl() * fFloatValue2);
        hicDZW.ceTXybVl.setTypeface(hicDZW.egsKh.getTypeface());
        hicDZW.ceTXybVl.setTextSize(hicDZW.egsKh.getTextSize());
        float f13 = aAnYcst2.ivfTYNl / 10.0f;
        bdf11f7.MY3jR mY3jR2 = hicDZW.jNLC3lHE;
        if (mY3jR2 == null) {
            bdf11f7.MY3jR mY3jR3 = hicDZW.bzHsCEa;
            if (mY3jR3 != null) {
                fFloatValue = ((Float) mY3jR3.oZ7qYn()).floatValue();
            }
            fIvfTYNl = ((f13 * j05nfv3.Bv3FS.ivfTYNl()) * fFloatValue2) / 100.0f;
            listAkPTh9t = hicDZW.akPTh9t(str);
            size = listAkPTh9t.size();
            i11 = -1;
            i12 = 0;
            length = 0;
            while (i12 < size) {
                String str2 = (String) listAkPTh9t.get(i12);
                pointF = aAnYcst2.uTIfLNK0;
                if (pointF == null) {
                    f10 = 0.0f;
                } else {
                    f10 = pointF.x;
                }
                f11 = fIvfTYNl;
                listBaBvqf = hicDZW.baBvqf(str2, f10, rfq3aa9, 0.0f, f11, false);
                i13 = 0;
                while (i13 < listBaBvqf.size()) {
                    lNd998w = (LNd998w) listBaBvqf.get(i13);
                    i11++;
                    canvas.save();
                    if (hicDZW.pXVfQS(canvas, aAnYcst2, i11, lNd998w.aXYSYCVY)) {
                        f12 = f11;
                        i14 = length;
                        hicDZW.hOK23P5(lNd998w.eszJ2B0a, aAnYcst2, canvas, f12, i14, i10);
                    } else {
                        f12 = f11;
                        i14 = length;
                    }
                    length = i14 + lNd998w.eszJ2B0a.length();
                    canvas.restore();
                    i13++;
                    hicDZW = this;
                    aAnYcst2 = aAnYcst;
                    f11 = f12;
                }
                fIvfTYNl = f11;
                i12++;
                hicDZW = this;
                aAnYcst2 = aAnYcst;
                rfq3aa9 = rfq3aa8;
            }
        }
        fFloatValue = ((Float) mY3jR2.oZ7qYn()).floatValue();
        f13 += fFloatValue;
        fIvfTYNl = ((f13 * j05nfv3.Bv3FS.ivfTYNl()) * fFloatValue2) / 100.0f;
        listAkPTh9t = hicDZW.akPTh9t(str);
        size = listAkPTh9t.size();
        i11 = -1;
        i12 = 0;
        length = 0;
        while (i12 < size) {
            String str3 = (String) listAkPTh9t.get(i12);
            pointF = aAnYcst2.uTIfLNK0;
            if (pointF == null) {
                f10 = 0.0f;
            } else {
                f10 = pointF.x;
            }
            f11 = fIvfTYNl;
            listBaBvqf = hicDZW.baBvqf(str3, f10, rfq3aa9, 0.0f, f11, false);
            i13 = 0;
            while (i13 < listBaBvqf.size()) {
                lNd998w = (LNd998w) listBaBvqf.get(i13);
                i11++;
                canvas.save();
                if (hicDZW.pXVfQS(canvas, aAnYcst2, i11, lNd998w.aXYSYCVY)) {
                    f12 = f11;
                    i14 = length;
                    hicDZW.hOK23P5(lNd998w.eszJ2B0a, aAnYcst2, canvas, f12, i14, i10);
                } else {
                    f12 = f11;
                    i14 = length;
                }
                length = i14 + lNd998w.eszJ2B0a.length();
                canvas.restore();
                i13++;
                hicDZW = this;
                aAnYcst2 = aAnYcst;
                f11 = f12;
            }
            fIvfTYNl = f11;
            i12++;
            hicDZW = this;
            aAnYcst2 = aAnYcst;
            rfq3aa9 = rfq3aa8;
        }
    }

    public final boolean dhljW(int i10) {
        return Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 8 || Character.getType(i10) == 19;
    }

    @Override // qj7xas.AAnYcst, h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        super.eszJ2B0a(obj, rfq3aa8);
        if (obj == FsJiNjAN.eszJ2B0a) {
            bdf11f7.MY3jR mY3jR = this.m7KrVcu;
            if (mY3jR != null) {
                z3luKc(mY3jR);
            }
            if (rfq3aa8 == null) {
                this.m7KrVcu = null;
                return;
            }
            Gyx10a gyx10a = new Gyx10a(rfq3aa8);
            this.m7KrVcu = gyx10a;
            gyx10a.eszJ2B0a(this);
            rjljd6i(this.m7KrVcu);
            return;
        }
        if (obj == FsJiNjAN.aXYSYCVY) {
            bdf11f7.MY3jR mY3jR2 = this.hOK23P5;
            if (mY3jR2 != null) {
                z3luKc(mY3jR2);
            }
            if (rfq3aa8 == null) {
                this.hOK23P5 = null;
                return;
            }
            Gyx10a gyx10a2 = new Gyx10a(rfq3aa8);
            this.hOK23P5 = gyx10a2;
            gyx10a2.eszJ2B0a(this);
            rjljd6i(this.hOK23P5);
            return;
        }
        if (obj == FsJiNjAN.rtsRj) {
            bdf11f7.MY3jR mY3jR3 = this.gOqrBax;
            if (mY3jR3 != null) {
                z3luKc(mY3jR3);
            }
            if (rfq3aa8 == null) {
                this.gOqrBax = null;
                return;
            }
            Gyx10a gyx10a3 = new Gyx10a(rfq3aa8);
            this.gOqrBax = gyx10a3;
            gyx10a3.eszJ2B0a(this);
            rjljd6i(this.gOqrBax);
            return;
        }
        if (obj == FsJiNjAN.oyaOvpOs) {
            bdf11f7.MY3jR mY3jR4 = this.jNLC3lHE;
            if (mY3jR4 != null) {
                z3luKc(mY3jR4);
            }
            if (rfq3aa8 == null) {
                this.jNLC3lHE = null;
                return;
            }
            Gyx10a gyx10a4 = new Gyx10a(rfq3aa8);
            this.jNLC3lHE = gyx10a4;
            gyx10a4.eszJ2B0a(this);
            rjljd6i(this.jNLC3lHE);
            return;
        }
        if (obj == FsJiNjAN.fk0tr) {
            bdf11f7.MY3jR mY3jR5 = this.wZvYQ;
            if (mY3jR5 != null) {
                z3luKc(mY3jR5);
            }
            if (rfq3aa8 == null) {
                this.wZvYQ = null;
                return;
            }
            Gyx10a gyx10a5 = new Gyx10a(rfq3aa8);
            this.wZvYQ = gyx10a5;
            gyx10a5.eszJ2B0a(this);
            rjljd6i(this.wZvYQ);
            return;
        }
        if (obj != FsJiNjAN.sgXstV) {
            if (obj == FsJiNjAN.aNB31q) {
                this.sgXstV.jAM6dcNA(rfq3aa8);
                return;
            }
            return;
        }
        bdf11f7.MY3jR mY3jR6 = this.akPTh9t;
        if (mY3jR6 != null) {
            z3luKc(mY3jR6);
        }
        if (rfq3aa8 == null) {
            this.akPTh9t = null;
            return;
        }
        Gyx10a gyx10a6 = new Gyx10a(rfq3aa8);
        this.akPTh9t = gyx10a6;
        gyx10a6.eszJ2B0a(this);
        rjljd6i(this.akPTh9t);
    }

    public final void fIz14cTt(h7sblt.AAnYcst aAnYcst, int i10, int i11) {
        bdf11f7.MY3jR mY3jR = this.m7KrVcu;
        if (mY3jR != null) {
            this.egsKh.setColor(((Integer) mY3jR.oZ7qYn()).intValue());
        } else if (this.sVizei == null || !htsFy(i11)) {
            this.egsKh.setColor(aAnYcst.oZ7qYn);
        } else {
            this.egsKh.setColor(((Integer) this.sVizei.oZ7qYn()).intValue());
        }
        bdf11f7.MY3jR mY3jR2 = this.hOK23P5;
        if (mY3jR2 != null) {
            this.ceTXybVl.setColor(((Integer) mY3jR2.oZ7qYn()).intValue());
        } else if (this.rrOpSI == null || !htsFy(i11)) {
            this.ceTXybVl.setColor(aAnYcst.rjljd6i);
        } else {
            this.ceTXybVl.setColor(((Integer) this.rrOpSI.oZ7qYn()).intValue());
        }
        int iIntValue = 100;
        int iIntValue2 = this.c1pvtY.oZ7qYn() == null ? 100 : ((Integer) this.c1pvtY.oZ7qYn().oZ7qYn()).intValue();
        if (this.kOOHmYh != null && htsFy(i11)) {
            iIntValue = ((Integer) this.kOOHmYh.oZ7qYn()).intValue();
        }
        int iRound = Math.round(((((iIntValue2 * 255.0f) / 100.0f) * (iIntValue / 100.0f)) * i10) / 255.0f);
        this.egsKh.setAlpha(iRound);
        this.ceTXybVl.setAlpha(iRound);
        bdf11f7.MY3jR mY3jR3 = this.gOqrBax;
        if (mY3jR3 != null) {
            this.ceTXybVl.setStrokeWidth(((Float) mY3jR3.oZ7qYn()).floatValue());
        } else if (this.yiLiUsMh == null || !htsFy(i11)) {
            this.ceTXybVl.setStrokeWidth(aAnYcst.zPJpxWz * j05nfv3.Bv3FS.ivfTYNl());
        } else {
            this.ceTXybVl.setStrokeWidth(((Float) this.yiLiUsMh.oZ7qYn()).floatValue());
        }
    }

    public final void gOqrBax(String str, h7sblt.AAnYcst aAnYcst, h7sblt.RFQ3AA8 rfq3aa8, Canvas canvas, float f10, float f11, float f12, int i10) {
        h7sblt.AAnYcst aAnYcst2;
        Canvas canvas2;
        float f13;
        int i11;
        int i12 = 0;
        while (i12 < str.length()) {
            h7sblt.LNd998w lNd998w = (h7sblt.LNd998w) this.aNB31q.eLbhX59K().ivfTYNl(h7sblt.LNd998w.eLbhX59K(str.charAt(i12), rfq3aa8.eszJ2B0a(), rfq3aa8.eLbhX59K()));
            if (lNd998w == null) {
                aAnYcst2 = aAnYcst;
                canvas2 = canvas;
                f13 = f11;
                i11 = i10;
            } else {
                aAnYcst2 = aAnYcst;
                canvas2 = canvas;
                f13 = f11;
                i11 = i10;
                m7KrVcu(lNd998w, f13, aAnYcst2, canvas2, i12, i11);
                canvas2.translate((((float) lNd998w.aXYSYCVY()) * f13 * j05nfv3.Bv3FS.ivfTYNl()) + f12, 0.0f);
            }
            i12++;
            f11 = f13;
            aAnYcst = aAnYcst2;
            canvas = canvas2;
            i10 = i11;
        }
    }

    public final void hOK23P5(String str, h7sblt.AAnYcst aAnYcst, Canvas canvas, float f10, int i10, int i11) {
        int length = 0;
        while (length < str.length()) {
            String strANB31q = aNB31q(str, length);
            h7sblt.AAnYcst aAnYcst2 = aAnYcst;
            Canvas canvas2 = canvas;
            rrOpSI(strANB31q, aAnYcst2, canvas2, i10 + length, i11);
            canvas2.translate(this.egsKh.measureText(strANB31q) + f10, 0.0f);
            length += strANB31q.length();
            aAnYcst = aAnYcst2;
            canvas = canvas2;
        }
    }

    public final boolean htsFy(int i10) {
        int length = ((h7sblt.AAnYcst) this.sgXstV.oZ7qYn()).eszJ2B0a.length();
        bdf11f7.MY3jR mY3jR = this.oqgjooY;
        if (mY3jR == null || this.htsFy == null) {
            return true;
        }
        int iMin = Math.min(((Integer) mY3jR.oZ7qYn()).intValue(), ((Integer) this.htsFy.oZ7qYn()).intValue());
        int iMax = Math.max(((Integer) this.oqgjooY.oZ7qYn()).intValue(), ((Integer) this.htsFy.oZ7qYn()).intValue());
        bdf11f7.MY3jR mY3jR2 = this.dhljW;
        if (mY3jR2 != null) {
            int iIntValue = ((Integer) mY3jR2.oZ7qYn()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.fIz14cTt == JmXmcSi.INDEX) {
            return i10 >= iMin && i10 < iMax;
        }
        float f10 = (i10 / length) * 100.0f;
        return f10 >= ((float) iMin) && f10 < ((float) iMax);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    public final void jNLC3lHE(h7sblt.AAnYcst aAnYcst, Matrix matrix, h7sblt.RFQ3AA8 rfq3aa8, Canvas canvas, int i10) {
        float fFloatValue;
        float f10;
        int i11;
        int i12;
        PointF pointF;
        float f11;
        List listBaBvqf;
        int i13;
        LNd998w lNd998w;
        float f12;
        float f13;
        HicDZW hicDZW = this;
        h7sblt.AAnYcst aAnYcst2 = aAnYcst;
        bdf11f7.MY3jR mY3jR = hicDZW.wZvYQ;
        float fFloatValue2 = (mY3jR != null ? ((Float) mY3jR.oZ7qYn()).floatValue() : aAnYcst2.eLbhX59K) / 100.0f;
        float fDUI84 = j05nfv3.Bv3FS.dUI84(matrix);
        List listAkPTh9t = hicDZW.akPTh9t(aAnYcst2.eszJ2B0a);
        int size = listAkPTh9t.size();
        float f14 = aAnYcst2.ivfTYNl / 10.0f;
        bdf11f7.MY3jR mY3jR2 = hicDZW.jNLC3lHE;
        if (mY3jR2 == null) {
            bdf11f7.MY3jR mY3jR3 = hicDZW.bzHsCEa;
            if (mY3jR3 != null) {
                fFloatValue = ((Float) mY3jR3.oZ7qYn()).floatValue();
            }
            f10 = f14;
            i11 = -1;
            i12 = 0;
            while (i12 < size) {
                String str = (String) listAkPTh9t.get(i12);
                pointF = aAnYcst2.uTIfLNK0;
                if (pointF == null) {
                    f11 = 0.0f;
                } else {
                    f11 = pointF.x;
                }
                listBaBvqf = hicDZW.baBvqf(str, f11, rfq3aa8, fFloatValue2, f10, true);
                i13 = 0;
                while (i13 < listBaBvqf.size()) {
                    lNd998w = (LNd998w) listBaBvqf.get(i13);
                    i11++;
                    canvas.save();
                    if (hicDZW.pXVfQS(canvas, aAnYcst2, i11, lNd998w.aXYSYCVY)) {
                        float f15 = fFloatValue2;
                        h7sblt.AAnYcst aAnYcst3 = aAnYcst2;
                        f12 = f10;
                        f13 = fDUI84;
                        hicDZW.gOqrBax(lNd998w.eszJ2B0a, aAnYcst3, rfq3aa8, canvas, f13, f15, f12, i10);
                        fFloatValue2 = f15;
                    } else {
                        f12 = f10;
                        f13 = fDUI84;
                    }
                    canvas.restore();
                    i13++;
                    hicDZW = this;
                    fDUI84 = f13;
                    f10 = f12;
                    aAnYcst2 = aAnYcst;
                }
                i12++;
                hicDZW = this;
                f10 = f10;
                aAnYcst2 = aAnYcst;
            }
        }
        fFloatValue = ((Float) mY3jR2.oZ7qYn()).floatValue();
        f14 += fFloatValue;
        f10 = f14;
        i11 = -1;
        i12 = 0;
        while (i12 < size) {
            String str2 = (String) listAkPTh9t.get(i12);
            pointF = aAnYcst2.uTIfLNK0;
            if (pointF == null) {
                f11 = 0.0f;
            } else {
                f11 = pointF.x;
            }
            listBaBvqf = hicDZW.baBvqf(str2, f11, rfq3aa8, fFloatValue2, f10, true);
            i13 = 0;
            while (i13 < listBaBvqf.size()) {
                lNd998w = (LNd998w) listBaBvqf.get(i13);
                i11++;
                canvas.save();
                if (hicDZW.pXVfQS(canvas, aAnYcst2, i11, lNd998w.aXYSYCVY)) {
                    float f16 = fFloatValue2;
                    h7sblt.AAnYcst aAnYcst4 = aAnYcst2;
                    f12 = f10;
                    f13 = fDUI84;
                    hicDZW.gOqrBax(lNd998w.eszJ2B0a, aAnYcst4, rfq3aa8, canvas, f13, f16, f12, i10);
                    fFloatValue2 = f16;
                } else {
                    f12 = f10;
                    f13 = fDUI84;
                }
                canvas.restore();
                i13++;
                hicDZW = this;
                fDUI84 = f13;
                f10 = f12;
                aAnYcst2 = aAnYcst;
            }
            i12++;
            hicDZW = this;
            f10 = f10;
            aAnYcst2 = aAnYcst;
        }
    }

    public final LNd998w kOOHmYh(int i10) {
        for (int size = this.myMyVU.size(); size < i10; size++) {
            this.myMyVU.add(new LNd998w(null));
        }
        return (LNd998w) this.myMyVU.get(i10 - 1);
    }

    public final void m7KrVcu(h7sblt.LNd998w lNd998w, float f10, h7sblt.AAnYcst aAnYcst, Canvas canvas, int i10, int i11) {
        fIz14cTt(aAnYcst, i11, i10);
        List listWZvYQ = wZvYQ(lNd998w);
        for (int i12 = 0; i12 < listWZvYQ.size(); i12++) {
            Path path = ((f3xyot.LNd998w) listWZvYQ.get(i12)).getPath();
            path.computeBounds(this.fk0tr, false);
            this.z3luKc.reset();
            this.z3luKc.preTranslate(0.0f, (-aAnYcst.dUI84) * j05nfv3.Bv3FS.ivfTYNl());
            this.z3luKc.preScale(f10, f10);
            path.transform(this.z3luKc);
            if (aAnYcst.qLLw0g) {
                yiLiUsMh(path, this.egsKh, canvas);
                yiLiUsMh(path, this.ceTXybVl, canvas);
            } else {
                yiLiUsMh(path, this.ceTXybVl, canvas);
                yiLiUsMh(path, this.egsKh, canvas);
            }
        }
    }

    public final Typeface oqgjooY(h7sblt.RFQ3AA8 rfq3aa8) {
        Typeface typeface;
        bdf11f7.MY3jR mY3jR = this.akPTh9t;
        if (mY3jR != null && (typeface = (Typeface) mY3jR.oZ7qYn()) != null) {
            return typeface;
        }
        Typeface typefaceOFBLnx7 = this.ydGaB1bU.oFBLnx7(rfq3aa8);
        return typefaceOFBLnx7 != null ? typefaceOFBLnx7 : rfq3aa8.zDWsfFRp();
    }

    @Override // qj7xas.AAnYcst
    public void oyaOvpOs(Canvas canvas, Matrix matrix, int i10) {
        Canvas canvas2;
        h7sblt.AAnYcst aAnYcst = (h7sblt.AAnYcst) this.sgXstV.oZ7qYn();
        h7sblt.RFQ3AA8 rfq3aa8 = (h7sblt.RFQ3AA8) this.aNB31q.dUI84().get(aAnYcst.aXYSYCVY);
        if (rfq3aa8 == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        fIz14cTt(aAnYcst, i10, 0);
        if (this.ydGaB1bU.k3b39g5()) {
            canvas2 = canvas;
            jNLC3lHE(aAnYcst, matrix, rfq3aa8, canvas2, i10);
        } else {
            canvas2 = canvas;
            bzHsCEa(aAnYcst, rfq3aa8, canvas2, i10);
        }
        canvas2.restore();
    }

    public final boolean pXVfQS(Canvas canvas, h7sblt.AAnYcst aAnYcst, int i10, float f10) {
        PointF pointF = aAnYcst.q1ORKN;
        PointF pointF2 = aAnYcst.uTIfLNK0;
        float fIvfTYNl = j05nfv3.Bv3FS.ivfTYNl();
        float f11 = (i10 * aAnYcst.osx7Pl0E * fIvfTYNl) + (pointF == null ? 0.0f : (aAnYcst.osx7Pl0E * fIvfTYNl) + pointF.y);
        if (this.ydGaB1bU.ydGaB1bU() && pointF2 != null && pointF != null && f11 >= pointF.y + pointF2.y + aAnYcst.eLbhX59K) {
            return false;
        }
        float f12 = pointF == null ? 0.0f : pointF.x;
        float f13 = pointF2 != null ? pointF2.x : 0.0f;
        int i11 = RFQ3AA8.eszJ2B0a[aAnYcst.zDWsfFRp.ordinal()];
        if (i11 == 1) {
            canvas.translate(f12, f11);
        } else if (i11 == 2) {
            canvas.translate((f12 + f13) - f10, f11);
        } else if (i11 == 3) {
            canvas.translate((f12 + (f13 / 2.0f)) - (f10 / 2.0f), f11);
        }
        return true;
    }

    public final void rrOpSI(String str, h7sblt.AAnYcst aAnYcst, Canvas canvas, int i10, int i11) {
        fIz14cTt(aAnYcst, i11, i10);
        if (aAnYcst.qLLw0g) {
            sVizei(str, this.egsKh, canvas);
            sVizei(str, this.ceTXybVl, canvas);
        } else {
            sVizei(str, this.ceTXybVl, canvas);
            sVizei(str, this.egsKh, canvas);
        }
    }

    public final void sVizei(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public final List wZvYQ(h7sblt.LNd998w lNd998w) {
        if (this.d3penA.containsKey(lNd998w)) {
            return (List) this.d3penA.get(lNd998w);
        }
        List listEszJ2B0a = lNd998w.eszJ2B0a();
        int size = listEszJ2B0a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new f3xyot.LNd998w(this.ydGaB1bU, this, (gvghbx0k.Gyx10a) listEszJ2B0a.get(i10), this.aNB31q));
        }
        this.d3penA.put(lNd998w, arrayList);
        return arrayList;
    }

    public final void yiLiUsMh(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public float aXYSYCVY;
        public String eszJ2B0a;

        public LNd998w() {
            this.eszJ2B0a = "";
            this.aXYSYCVY = 0.0f;
        }

        public void eLbhX59K(String str, float f10) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = f10;
        }

        public /* synthetic */ LNd998w(MY3jR mY3jR) {
            this();
        }
    }
}
