package androidx.compose.foundation.text.input.internal;

import android.graphics.PointF;
import androidx.compose.ui.platform.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class D4KLUvX {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.text.input.HicDZW {
        public final /* synthetic */ androidx.compose.ui.text.input.HicDZW[] eszJ2B0a;

        public MY3jR(androidx.compose.ui.text.input.HicDZW[] hicDZWArr) {
            this.eszJ2B0a = hicDZWArr;
        }

        @Override // androidx.compose.ui.text.input.HicDZW
        public void eszJ2B0a(androidx.compose.ui.text.input.Bv3FS bv3FS) {
            for (androidx.compose.ui.text.input.HicDZW hicDZW : this.eszJ2B0a) {
                hicDZW.eszJ2B0a(bv3FS);
            }
        }
    }

    public static final long bsO5Vo(androidx.compose.foundation.text.PGzD6265 pGzD6265, fu36n3.HicDZW hicDZW, int i10, androidx.compose.ui.text.QChIE25g qChIE25g) {
        androidx.compose.ui.text.QLaNltKD qLaNltKDOsx7Pl0E;
        androidx.compose.foundation.text.B7egvu b7egvuZPJpxWz = pGzD6265.zPJpxWz();
        return n84TFkA9((b7egvuZPJpxWz == null || (qLaNltKDOsx7Pl0E = b7egvuZPJpxWz.osx7Pl0E()) == null) ? null : qLaNltKDOsx7Pl0E.sMxPLer(), hicDZW, pGzD6265.rjljd6i(), i10, qChIE25g);
    }

    public static final long c1pvtY(androidx.compose.foundation.text.PGzD6265 pGzD6265, fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2, int i10, androidx.compose.ui.text.QChIE25g qChIE25g) {
        long jBsO5Vo = bsO5Vo(pGzD6265, hicDZW, i10, qChIE25g);
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jBsO5Vo)) {
            return androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a();
        }
        long jBsO5Vo2 = bsO5Vo(pGzD6265, hicDZW2, i10, qChIE25g);
        return androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jBsO5Vo2) ? androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a() : yxejkub(jBsO5Vo, jBsO5Vo2);
    }

    public static final long eImdmIyv(MCUSO mcuso, fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2, int i10, androidx.compose.ui.text.QChIE25g qChIE25g) {
        long jSMxPLer = sMxPLer(mcuso, hicDZW, i10, qChIE25g);
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jSMxPLer)) {
            return androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a();
        }
        long jSMxPLer2 = sMxPLer(mcuso, hicDZW2, i10, qChIE25g);
        return androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jSMxPLer2) ? androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a() : yxejkub(jSMxPLer, jSMxPLer2);
    }

    public static final boolean eTQUrp(int i10) {
        int type = Character.getType(i10);
        return type == 14 || type == 13 || i10 == 10;
    }

    public static final long fk0tr(PointF pointF) {
        return fu36n3.GU39Hcg.eszJ2B0a(pointF.x, pointF.y);
    }

    public static final long gA0EO(CharSequence charSequence, int i10) {
        int iCharCount = i10;
        while (iCharCount > 0) {
            int iELbhX59K = XbU7b.eLbhX59K(charSequence, iCharCount);
            if (!wtGiK9b(iELbhX59K)) {
                break;
            }
            iCharCount -= Character.charCount(iELbhX59K);
        }
        while (i10 < charSequence.length()) {
            int iAXYSYCVY = XbU7b.aXYSYCVY(charSequence, i10);
            if (!wtGiK9b(iAXYSYCVY)) {
                break;
            }
            i10 += XbU7b.eszJ2B0a(iAXYSYCVY);
        }
        return androidx.compose.ui.text.ECK8f.aXYSYCVY(iCharCount, i10);
    }

    public static final int jAM6dcNA(MCUSO mcuso, long j10, TEyEX tEyEX) {
        throw null;
    }

    public static final boolean jdF33N(int i10) {
        return wtGiK9b(i10) && !eTQUrp(i10);
    }

    public static final boolean mK94T(androidx.compose.ui.text.QLaNltKD qLaNltKD, int i10) {
        int iRJCQt16 = qLaNltKD.rJCQt16(i10);
        if (i10 == qLaNltKD.n84TFkA9(iRJCQt16) || i10 == androidx.compose.ui.text.QLaNltKD.mTWLV(qLaNltKD, iRJCQt16, false, 2, null)) {
            return qLaNltKD.eImdmIyv(i10) != qLaNltKD.eLbhX59K(i10);
        }
        return qLaNltKD.eLbhX59K(i10) != qLaNltKD.eLbhX59K(i10 - 1);
    }

    public static final int mTWLV(androidx.compose.ui.text.SFMiYa sFMiYa, long j10, TEyEX tEyEX) {
        float fZDWsfFRp = tEyEX != null ? tEyEX.zDWsfFRp() : 0.0f;
        int iMTWLV = sFMiYa.mTWLV(fu36n3.W7Cnq5.uYRSwDm(j10));
        if (fu36n3.W7Cnq5.uYRSwDm(j10) < sFMiYa.oyaOvpOs(iMTWLV) - fZDWsfFRp || fu36n3.W7Cnq5.uYRSwDm(j10) > sFMiYa.q1ORKN(iMTWLV) + fZDWsfFRp || fu36n3.W7Cnq5.uTIfLNK0(j10) < (-fZDWsfFRp) || fu36n3.W7Cnq5.uTIfLNK0(j10) > sFMiYa.eTQUrp() + fZDWsfFRp) {
            return -1;
        }
        return iMTWLV;
    }

    public static final long n84TFkA9(androidx.compose.ui.text.SFMiYa sFMiYa, fu36n3.HicDZW hicDZW, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9, int i10, androidx.compose.ui.text.QChIE25g qChIE25g) {
        return (sFMiYa == null || jg4Z0Io9 == null) ? androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a() : sFMiYa.mK94T(hicDZW.oyaOvpOs(jg4Z0Io9.yxejkub(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K())), i10, qChIE25g);
    }

    public static final boolean nyeBEo(int i10) {
        int type = Character.getType(i10);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final long oyaOvpOs(androidx.compose.ui.text.QLaNltKD qLaNltKD, long j10, long j11, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9, TEyEX tEyEX) {
        if (qLaNltKD == null || jg4Z0Io9 == null) {
            return androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a();
        }
        long jYxejkub = jg4Z0Io9.yxejkub(j10);
        long jYxejkub2 = jg4Z0Io9.yxejkub(j11);
        int iMTWLV = mTWLV(qLaNltKD.sMxPLer(), jYxejkub, tEyEX);
        int iMTWLV2 = mTWLV(qLaNltKD.sMxPLer(), jYxejkub2, tEyEX);
        if (iMTWLV != -1) {
            if (iMTWLV2 != -1) {
                iMTWLV = Math.min(iMTWLV, iMTWLV2);
            }
            iMTWLV2 = iMTWLV;
        } else if (iMTWLV2 == -1) {
            return androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a();
        }
        float fBsO5Vo = (qLaNltKD.bsO5Vo(iMTWLV2) + qLaNltKD.uTIfLNK0(iMTWLV2)) / 2;
        return qLaNltKD.sMxPLer().mK94T(new fu36n3.HicDZW(Math.min(fu36n3.W7Cnq5.uTIfLNK0(jYxejkub), fu36n3.W7Cnq5.uTIfLNK0(jYxejkub2)), fBsO5Vo - 0.1f, Math.max(fu36n3.W7Cnq5.uTIfLNK0(jYxejkub), fu36n3.W7Cnq5.uTIfLNK0(jYxejkub2)), fBsO5Vo + 0.1f), androidx.compose.ui.text.AfGFIA.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.QChIE25g.eszJ2B0a.dUI84());
    }

    public static final int rJCQt16(androidx.compose.foundation.text.PGzD6265 pGzD6265, long j10, TEyEX tEyEX) {
        androidx.compose.ui.text.QLaNltKD qLaNltKDOsx7Pl0E;
        androidx.compose.ui.text.SFMiYa sFMiYaSMxPLer;
        androidx.compose.foundation.text.B7egvu b7egvuZPJpxWz = pGzD6265.zPJpxWz();
        if (b7egvuZPJpxWz == null || (qLaNltKDOsx7Pl0E = b7egvuZPJpxWz.osx7Pl0E()) == null || (sFMiYaSMxPLer = qLaNltKDOsx7Pl0E.sMxPLer()) == null) {
            return -1;
        }
        return rtsRj(sFMiYaSMxPLer, j10, pGzD6265.rjljd6i(), tEyEX);
    }

    public static final int rtsRj(androidx.compose.ui.text.SFMiYa sFMiYa, long j10, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9, TEyEX tEyEX) {
        long jYxejkub;
        int iMTWLV;
        if (jg4Z0Io9 == null || (iMTWLV = mTWLV(sFMiYa, (jYxejkub = jg4Z0Io9.yxejkub(j10)), tEyEX)) == -1) {
            return -1;
        }
        return sFMiYa.n84TFkA9(fu36n3.W7Cnq5.dUI84(jYxejkub, 0.0f, (sFMiYa.oyaOvpOs(iMTWLV) + sFMiYa.q1ORKN(iMTWLV)) / 2.0f, 1, null));
    }

    public static final long sMxPLer(MCUSO mcuso, fu36n3.HicDZW hicDZW, int i10, androidx.compose.ui.text.QChIE25g qChIE25g) {
        throw null;
    }

    public static final long uTIfLNK0(long j10, CharSequence charSequence) {
        int iUYRSwDm = androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(j10);
        int iRjljd6i = androidx.compose.ui.text.Kuh1mAB7.rjljd6i(j10);
        int iCodePointBefore = iUYRSwDm > 0 ? Character.codePointBefore(charSequence, iUYRSwDm) : 10;
        int iCodePointAt = iRjljd6i < charSequence.length() ? Character.codePointAt(charSequence, iRjljd6i) : 10;
        if (jdF33N(iCodePointBefore) && (wtGiK9b(iCodePointAt) || nyeBEo(iCodePointAt))) {
            do {
                iUYRSwDm -= Character.charCount(iCodePointBefore);
                if (iUYRSwDm == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iUYRSwDm);
            } while (jdF33N(iCodePointBefore));
            return androidx.compose.ui.text.ECK8f.aXYSYCVY(iUYRSwDm, iRjljd6i);
        }
        if (!jdF33N(iCodePointAt)) {
            return j10;
        }
        if (!wtGiK9b(iCodePointBefore) && !nyeBEo(iCodePointBefore)) {
            return j10;
        }
        do {
            iRjljd6i += Character.charCount(iCodePointAt);
            if (iRjljd6i == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iRjljd6i);
        } while (jdF33N(iCodePointAt));
        return androidx.compose.ui.text.ECK8f.aXYSYCVY(iUYRSwDm, iRjljd6i);
    }

    public static final androidx.compose.ui.text.input.HicDZW uYRSwDm(androidx.compose.ui.text.input.HicDZW... hicDZWArr) {
        return new MY3jR(hicDZWArr);
    }

    public static final boolean wtGiK9b(int i10) {
        return Character.isWhitespace(i10) || i10 == 160;
    }

    public static final long yxejkub(long j10, long j11) {
        return androidx.compose.ui.text.ECK8f.aXYSYCVY(Math.min(androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(j10), androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(j10)), Math.max(androidx.compose.ui.text.Kuh1mAB7.rjljd6i(j11), androidx.compose.ui.text.Kuh1mAB7.rjljd6i(j11)));
    }
}
