package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.compose.ui.graphics.TeLT1;
import androidx.compose.ui.platform.TEyEX;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IJQvNt {
    public static final IJQvNt eszJ2B0a = new IJQvNt();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Ref.IntRef $firstMatchStart;
        final /* synthetic */ Ref.IntRef $lastMatchEnd;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Ref.IntRef intRef, Ref.IntRef intRef2) {
            super(1);
            this.$firstMatchStart = intRef;
            this.$lastMatchEnd = intRef2;
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(MatchResult matchResult) {
            Ref.IntRef intRef = this.$firstMatchStart;
            if (intRef.element == -1) {
                intRef.element = matchResult.getRange().getFirst();
            }
            this.$lastMatchEnd.element = matchResult.getRange().getLast() + 1;
            return "";
        }
    }

    private final int bsO5Vo(HUwff hUwff, SelectGesture selectGesture, MCUSO mcuso) {
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(D4KLUvX.sMxPLer(mcuso, TeLT1.osx7Pl0E(selectGesture.getSelectionArea()), myMyVU(selectGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn()))) {
            return eszJ2B0a.eLbhX59K(hUwff, B7egvu.eszJ2B0a(selectGesture));
        }
        throw null;
    }

    private final int c1pvtY(HUwff hUwff, SelectRangeGesture selectRangeGesture, MCUSO mcuso) {
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(D4KLUvX.eImdmIyv(mcuso, TeLT1.osx7Pl0E(selectRangeGesture.getSelectionStartArea()), TeLT1.osx7Pl0E(selectRangeGesture.getSelectionEndArea()), myMyVU(selectRangeGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn()))) {
            return eszJ2B0a.eLbhX59K(hUwff, B7egvu.eszJ2B0a(selectRangeGesture));
        }
        throw null;
    }

    private final void ceTXybVl(HUwff hUwff, SelectGesture selectGesture, MCUSO mcuso) {
        ivfTYNl(hUwff, D4KLUvX.sMxPLer(mcuso, TeLT1.osx7Pl0E(selectGesture.getSelectionArea()), myMyVU(selectGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn()), rf4w7co.LNd998w.eszJ2B0a.aXYSYCVY());
    }

    private final void d3penA(androidx.compose.foundation.text.PGzD6265 pGzD6265, SelectRangeGesture selectRangeGesture, androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
        if (zKBAd != null) {
            zKBAd.zlPyDfl(D4KLUvX.c1pvtY(pGzD6265, TeLT1.osx7Pl0E(selectRangeGesture.getSelectionStartArea()), TeLT1.osx7Pl0E(selectRangeGesture.getSelectionEndArea()), myMyVU(selectRangeGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn()));
        }
    }

    private final int dUI84(HUwff hUwff, DeleteGesture deleteGesture, MCUSO mcuso) {
        int iMyMyVU = myMyVU(deleteGesture.getGranularity());
        long jSMxPLer = D4KLUvX.sMxPLer(mcuso, TeLT1.osx7Pl0E(deleteGesture.getDeletionArea()), iMyMyVU, androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn());
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jSMxPLer)) {
            return eszJ2B0a.eLbhX59K(hUwff, B7egvu.eszJ2B0a(deleteGesture));
        }
        zPJpxWz(hUwff, jSMxPLer, androidx.compose.ui.text.AfGFIA.zDWsfFRp(iMyMyVU, androidx.compose.ui.text.AfGFIA.eszJ2B0a.aXYSYCVY()));
        return 1;
    }

    private final void eImdmIyv(long j10, androidx.compose.foundation.text.selection.ZKBAd zKBAd, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        function1.invoke(new androidx.compose.ui.text.input.YcaGN(androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(j10), androidx.compose.ui.text.Kuh1mAB7.rjljd6i(j10)));
        if (zKBAd != null) {
            zKBAd.bsO5Vo(true);
        }
    }

    private final int eLbhX59K(HUwff hUwff, HandwritingGesture handwritingGesture) {
        HUwff.aXYSYCVY(hUwff);
        HUwff.eszJ2B0a(hUwff);
        v4on80m.MY3jR mY3jR = v4on80m.MY3jR.MergeIfPossible;
        throw null;
    }

    private final void eTQUrp(HUwff hUwff, DeleteGesture deleteGesture, MCUSO mcuso) {
        ivfTYNl(hUwff, D4KLUvX.sMxPLer(mcuso, TeLT1.osx7Pl0E(deleteGesture.getDeletionArea()), myMyVU(deleteGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn()), rf4w7co.LNd998w.eszJ2B0a.eszJ2B0a());
    }

    private final void egsKh(androidx.compose.foundation.text.PGzD6265 pGzD6265, SelectGesture selectGesture, androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
        if (zKBAd != null) {
            zKBAd.zlPyDfl(D4KLUvX.bsO5Vo(pGzD6265, TeLT1.osx7Pl0E(selectGesture.getSelectionArea()), myMyVU(selectGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn()));
        }
    }

    private final void f4bPf(HUwff hUwff, SelectRangeGesture selectRangeGesture, MCUSO mcuso) {
        ivfTYNl(hUwff, D4KLUvX.eImdmIyv(mcuso, TeLT1.osx7Pl0E(selectRangeGesture.getSelectionStartArea()), TeLT1.osx7Pl0E(selectRangeGesture.getSelectionEndArea()), myMyVU(selectRangeGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn()), rf4w7co.LNd998w.eszJ2B0a.aXYSYCVY());
    }

    public static final void fk0tr(HUwff hUwff) {
        HUwff.aXYSYCVY(hUwff);
        HUwff.eszJ2B0a(hUwff);
        v4on80m.MY3jR mY3jR = v4on80m.MY3jR.MergeIfPossible;
        throw null;
    }

    private final int jAM6dcNA(HUwff hUwff, JoinOrSplitGesture joinOrSplitGesture, MCUSO mcuso, TEyEX tEyEX) {
        throw null;
    }

    private final void mK94T(androidx.compose.foundation.text.PGzD6265 pGzD6265, DeleteGesture deleteGesture, androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
        if (zKBAd != null) {
            zKBAd.jNLC3lHE(D4KLUvX.bsO5Vo(pGzD6265, TeLT1.osx7Pl0E(deleteGesture.getDeletionArea()), myMyVU(deleteGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn()));
        }
    }

    private final void mTWLV(int i10, String str, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        function1.invoke(D4KLUvX.uYRSwDm(new androidx.compose.ui.text.input.YcaGN(i10, i10), new androidx.compose.ui.text.input.MY3jR(str, 1)));
    }

    private final int myMyVU(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? androidx.compose.ui.text.AfGFIA.eszJ2B0a.eszJ2B0a() : androidx.compose.ui.text.AfGFIA.eszJ2B0a.eszJ2B0a();
        }
        return androidx.compose.ui.text.AfGFIA.eszJ2B0a.aXYSYCVY();
    }

    private final int n84TFkA9(androidx.compose.foundation.text.PGzD6265 pGzD6265, SelectGesture selectGesture, androidx.compose.foundation.text.selection.ZKBAd zKBAd, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        long jBsO5Vo = D4KLUvX.bsO5Vo(pGzD6265, TeLT1.osx7Pl0E(selectGesture.getSelectionArea()), myMyVU(selectGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn());
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jBsO5Vo)) {
            return eszJ2B0a.zDWsfFRp(B7egvu.eszJ2B0a(selectGesture), function1);
        }
        eImdmIyv(jBsO5Vo, zKBAd, function1);
        return 1;
    }

    private final void nyeBEo(androidx.compose.foundation.text.PGzD6265 pGzD6265, DeleteRangeGesture deleteRangeGesture, androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
        if (zKBAd != null) {
            zKBAd.jNLC3lHE(D4KLUvX.c1pvtY(pGzD6265, TeLT1.osx7Pl0E(deleteRangeGesture.getDeletionStartArea()), TeLT1.osx7Pl0E(deleteRangeGesture.getDeletionEndArea()), myMyVU(deleteRangeGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn()));
        }
    }

    private final int oZ7qYn(androidx.compose.foundation.text.PGzD6265 pGzD6265, DeleteRangeGesture deleteRangeGesture, androidx.compose.ui.text.LNd998w lNd998w, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        int iMyMyVU = myMyVU(deleteRangeGesture.getGranularity());
        long jC1pvtY = D4KLUvX.c1pvtY(pGzD6265, TeLT1.osx7Pl0E(deleteRangeGesture.getDeletionStartArea()), TeLT1.osx7Pl0E(deleteRangeGesture.getDeletionEndArea()), iMyMyVU, androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn());
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jC1pvtY)) {
            return eszJ2B0a.zDWsfFRp(B7egvu.eszJ2B0a(deleteRangeGesture), function1);
        }
        qLLw0g(jC1pvtY, lNd998w, androidx.compose.ui.text.AfGFIA.zDWsfFRp(iMyMyVU, androidx.compose.ui.text.AfGFIA.eszJ2B0a.aXYSYCVY()), function1);
        return 1;
    }

    private final int osx7Pl0E(androidx.compose.foundation.text.PGzD6265 pGzD6265, DeleteGesture deleteGesture, androidx.compose.ui.text.LNd998w lNd998w, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        int iMyMyVU = myMyVU(deleteGesture.getGranularity());
        long jBsO5Vo = D4KLUvX.bsO5Vo(pGzD6265, TeLT1.osx7Pl0E(deleteGesture.getDeletionArea()), iMyMyVU, androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn());
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jBsO5Vo)) {
            return eszJ2B0a.zDWsfFRp(B7egvu.eszJ2B0a(deleteGesture), function1);
        }
        qLLw0g(jBsO5Vo, lNd998w, androidx.compose.ui.text.AfGFIA.zDWsfFRp(iMyMyVU, androidx.compose.ui.text.AfGFIA.eszJ2B0a.aXYSYCVY()), function1);
        return 1;
    }

    private final int oyaOvpOs(HUwff hUwff, RemoveSpaceGesture removeSpaceGesture, MCUSO mcuso, TEyEX tEyEX) {
        throw null;
    }

    private final void qLLw0g(long j10, androidx.compose.ui.text.LNd998w lNd998w, boolean z10, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        if (z10) {
            j10 = D4KLUvX.uTIfLNK0(j10, lNd998w);
        }
        function1.invoke(D4KLUvX.uYRSwDm(new androidx.compose.ui.text.input.YcaGN(androidx.compose.ui.text.Kuh1mAB7.rjljd6i(j10), androidx.compose.ui.text.Kuh1mAB7.rjljd6i(j10)), new androidx.compose.ui.text.input.W7Cnq5(androidx.compose.ui.text.Kuh1mAB7.zPJpxWz(j10), 0)));
    }

    private final int rJCQt16(androidx.compose.foundation.text.PGzD6265 pGzD6265, JoinOrSplitGesture joinOrSplitGesture, androidx.compose.ui.text.LNd998w lNd998w, TEyEX tEyEX, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        androidx.compose.foundation.text.B7egvu b7egvuZPJpxWz;
        androidx.compose.ui.text.QLaNltKD qLaNltKDOsx7Pl0E;
        if (tEyEX == null) {
            return zDWsfFRp(B7egvu.eszJ2B0a(joinOrSplitGesture), function1);
        }
        int iRJCQt16 = D4KLUvX.rJCQt16(pGzD6265, D4KLUvX.fk0tr(joinOrSplitGesture.getJoinOrSplitPoint()), tEyEX);
        if (iRJCQt16 == -1 || !((b7egvuZPJpxWz = pGzD6265.zPJpxWz()) == null || (qLaNltKDOsx7Pl0E = b7egvuZPJpxWz.osx7Pl0E()) == null || !D4KLUvX.mK94T(qLaNltKDOsx7Pl0E, iRJCQt16))) {
            return zDWsfFRp(B7egvu.eszJ2B0a(joinOrSplitGesture), function1);
        }
        long jGA0EO = D4KLUvX.gA0EO(lNd998w, iRJCQt16);
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jGA0EO)) {
            mTWLV(androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(jGA0EO), " ", function1);
        } else {
            qLLw0g(jGA0EO, lNd998w, false, function1);
        }
        return 1;
    }

    private final int rjljd6i(HUwff hUwff, DeleteRangeGesture deleteRangeGesture, MCUSO mcuso) {
        int iMyMyVU = myMyVU(deleteRangeGesture.getGranularity());
        long jEImdmIyv = D4KLUvX.eImdmIyv(mcuso, TeLT1.osx7Pl0E(deleteRangeGesture.getDeletionStartArea()), TeLT1.osx7Pl0E(deleteRangeGesture.getDeletionEndArea()), iMyMyVU, androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn());
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jEImdmIyv)) {
            return eszJ2B0a.eLbhX59K(hUwff, B7egvu.eszJ2B0a(deleteRangeGesture));
        }
        zPJpxWz(hUwff, jEImdmIyv, androidx.compose.ui.text.AfGFIA.zDWsfFRp(iMyMyVU, androidx.compose.ui.text.AfGFIA.eszJ2B0a.aXYSYCVY()));
        return 1;
    }

    private final int rtsRj(androidx.compose.foundation.text.PGzD6265 pGzD6265, RemoveSpaceGesture removeSpaceGesture, androidx.compose.ui.text.LNd998w lNd998w, TEyEX tEyEX, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        androidx.compose.foundation.text.B7egvu b7egvuZPJpxWz = pGzD6265.zPJpxWz();
        long jOyaOvpOs = D4KLUvX.oyaOvpOs(b7egvuZPJpxWz != null ? b7egvuZPJpxWz.osx7Pl0E() : null, D4KLUvX.fk0tr(removeSpaceGesture.getStartPoint()), D4KLUvX.fk0tr(removeSpaceGesture.getEndPoint()), pGzD6265.rjljd6i(), tEyEX);
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jOyaOvpOs)) {
            return eszJ2B0a.zDWsfFRp(B7egvu.eszJ2B0a(removeSpaceGesture), function1);
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        String strReplace = new Regex("\\s+").replace(androidx.compose.ui.text.ECK8f.ivfTYNl(lNd998w, jOyaOvpOs), new MY3jR(intRef, intRef2));
        if (intRef.element == -1 || intRef2.element == -1) {
            return zDWsfFRp(B7egvu.eszJ2B0a(removeSpaceGesture), function1);
        }
        int iUYRSwDm = androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(jOyaOvpOs) + intRef.element;
        int iUYRSwDm2 = androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(jOyaOvpOs) + intRef2.element;
        String strSubstring = strReplace.substring(intRef.element, strReplace.length() - (androidx.compose.ui.text.Kuh1mAB7.zPJpxWz(jOyaOvpOs) - intRef2.element));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        function1.invoke(D4KLUvX.uYRSwDm(new androidx.compose.ui.text.input.YcaGN(iUYRSwDm, iUYRSwDm2), new androidx.compose.ui.text.input.MY3jR(strSubstring, 1)));
        return 1;
    }

    private final int sMxPLer(androidx.compose.foundation.text.PGzD6265 pGzD6265, SelectRangeGesture selectRangeGesture, androidx.compose.foundation.text.selection.ZKBAd zKBAd, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        long jC1pvtY = D4KLUvX.c1pvtY(pGzD6265, TeLT1.osx7Pl0E(selectRangeGesture.getSelectionStartArea()), TeLT1.osx7Pl0E(selectRangeGesture.getSelectionEndArea()), myMyVU(selectRangeGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn());
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jC1pvtY)) {
            return eszJ2B0a.zDWsfFRp(B7egvu.eszJ2B0a(selectRangeGesture), function1);
        }
        eImdmIyv(jC1pvtY, zKBAd, function1);
        return 1;
    }

    private final int uYRSwDm(androidx.compose.foundation.text.PGzD6265 pGzD6265, InsertGesture insertGesture, TEyEX tEyEX, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        androidx.compose.foundation.text.B7egvu b7egvuZPJpxWz;
        androidx.compose.ui.text.QLaNltKD qLaNltKDOsx7Pl0E;
        if (tEyEX == null) {
            return zDWsfFRp(B7egvu.eszJ2B0a(insertGesture), function1);
        }
        int iRJCQt16 = D4KLUvX.rJCQt16(pGzD6265, D4KLUvX.fk0tr(insertGesture.getInsertionPoint()), tEyEX);
        if (iRJCQt16 == -1 || !((b7egvuZPJpxWz = pGzD6265.zPJpxWz()) == null || (qLaNltKDOsx7Pl0E = b7egvuZPJpxWz.osx7Pl0E()) == null || !D4KLUvX.mK94T(qLaNltKDOsx7Pl0E, iRJCQt16))) {
            return zDWsfFRp(B7egvu.eszJ2B0a(insertGesture), function1);
        }
        mTWLV(iRJCQt16, insertGesture.getTextToInsert(), function1);
        return 1;
    }

    private final void wtGiK9b(HUwff hUwff, DeleteRangeGesture deleteRangeGesture, MCUSO mcuso) {
        ivfTYNl(hUwff, D4KLUvX.eImdmIyv(mcuso, TeLT1.osx7Pl0E(deleteRangeGesture.getDeletionStartArea()), TeLT1.osx7Pl0E(deleteRangeGesture.getDeletionEndArea()), myMyVU(deleteRangeGesture.getGranularity()), androidx.compose.ui.text.QChIE25g.eszJ2B0a.oZ7qYn()), rf4w7co.LNd998w.eszJ2B0a.eszJ2B0a());
    }

    private final int yxejkub(HUwff hUwff, InsertGesture insertGesture, MCUSO mcuso, TEyEX tEyEX) {
        int iJAM6dcNA = D4KLUvX.jAM6dcNA(mcuso, D4KLUvX.fk0tr(insertGesture.getInsertionPoint()), tEyEX);
        if (iJAM6dcNA == -1) {
            return eLbhX59K(hUwff, B7egvu.eszJ2B0a(insertGesture));
        }
        HUwff.eLbhX59K(hUwff, insertGesture.getTextToInsert(), androidx.compose.ui.text.ECK8f.eszJ2B0a(iJAM6dcNA), null, false, 12, null);
        return 1;
    }

    public static final void z3luKc(androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
        if (zKBAd != null) {
            zKBAd.uYRSwDm();
        }
    }

    private final int zDWsfFRp(HandwritingGesture handwritingGesture, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        function1.invoke(new androidx.compose.ui.text.input.MY3jR(fallbackText, 1));
        return 5;
    }

    private final void zPJpxWz(HUwff hUwff, long j10, boolean z10) {
        if (z10) {
            throw null;
        }
        HUwff.eLbhX59K(hUwff, "", j10, null, false, 12, null);
    }

    public final boolean gA0EO(final HUwff hUwff, PreviewableHandwritingGesture previewableHandwritingGesture, MCUSO mcuso, CancellationSignal cancellationSignal) {
        if (Db8eU7XV.eszJ2B0a(previewableHandwritingGesture)) {
            ceTXybVl(hUwff, TPlO3.eszJ2B0a(previewableHandwritingGesture), mcuso);
        } else if (PGzD6265.eszJ2B0a(previewableHandwritingGesture)) {
            eTQUrp(hUwff, AliKj1I.eszJ2B0a(previewableHandwritingGesture), mcuso);
        } else if (ItX6BnZf.eszJ2B0a(previewableHandwritingGesture)) {
            f4bPf(hUwff, GMtmhHQ.eszJ2B0a(previewableHandwritingGesture), mcuso);
        } else {
            if (!ZKBAd.eszJ2B0a(previewableHandwritingGesture)) {
                return false;
            }
            wtGiK9b(hUwff, EY5bX.eszJ2B0a(previewableHandwritingGesture), mcuso);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener(hUwff) { // from class: androidx.compose.foundation.text.input.internal.CuakH3s9
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                IJQvNt.fk0tr(null);
            }
        });
        return true;
    }

    public final void ivfTYNl(HUwff hUwff, long j10, int i10) {
        if (!androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(j10)) {
            throw null;
        }
        HUwff.aXYSYCVY(hUwff);
        HUwff.eszJ2B0a(hUwff);
        v4on80m.MY3jR mY3jR = v4on80m.MY3jR.MergeIfPossible;
        throw null;
    }

    public final boolean jdF33N(androidx.compose.foundation.text.PGzD6265 pGzD6265, PreviewableHandwritingGesture previewableHandwritingGesture, final androidx.compose.foundation.text.selection.ZKBAd zKBAd, CancellationSignal cancellationSignal) {
        androidx.compose.ui.text.QLaNltKD qLaNltKDOsx7Pl0E;
        androidx.compose.ui.text.O0DWnU o0DWnUQ1ORKN;
        androidx.compose.ui.text.LNd998w lNd998wSMxPLer = pGzD6265.sMxPLer();
        if (lNd998wSMxPLer == null) {
            return false;
        }
        androidx.compose.foundation.text.B7egvu b7egvuZPJpxWz = pGzD6265.zPJpxWz();
        if (!Intrinsics.areEqual(lNd998wSMxPLer, (b7egvuZPJpxWz == null || (qLaNltKDOsx7Pl0E = b7egvuZPJpxWz.osx7Pl0E()) == null || (o0DWnUQ1ORKN = qLaNltKDOsx7Pl0E.q1ORKN()) == null) ? null : o0DWnUQ1ORKN.zPJpxWz())) {
            return false;
        }
        if (Db8eU7XV.eszJ2B0a(previewableHandwritingGesture)) {
            egsKh(pGzD6265, TPlO3.eszJ2B0a(previewableHandwritingGesture), zKBAd);
        } else if (PGzD6265.eszJ2B0a(previewableHandwritingGesture)) {
            mK94T(pGzD6265, AliKj1I.eszJ2B0a(previewableHandwritingGesture), zKBAd);
        } else if (ItX6BnZf.eszJ2B0a(previewableHandwritingGesture)) {
            d3penA(pGzD6265, GMtmhHQ.eszJ2B0a(previewableHandwritingGesture), zKBAd);
        } else {
            if (!ZKBAd.eszJ2B0a(previewableHandwritingGesture)) {
                return false;
            }
            nyeBEo(pGzD6265, EY5bX.eszJ2B0a(previewableHandwritingGesture), zKBAd);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.compose.foundation.text.input.internal.Q5YIo
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                IJQvNt.z3luKc(zKBAd);
            }
        });
        return true;
    }

    public final int q1ORKN(androidx.compose.foundation.text.PGzD6265 pGzD6265, HandwritingGesture handwritingGesture, androidx.compose.foundation.text.selection.ZKBAd zKBAd, TEyEX tEyEX, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        androidx.compose.ui.text.QLaNltKD qLaNltKDOsx7Pl0E;
        androidx.compose.ui.text.O0DWnU o0DWnUQ1ORKN;
        androidx.compose.ui.text.LNd998w lNd998wSMxPLer = pGzD6265.sMxPLer();
        if (lNd998wSMxPLer == null) {
            return 3;
        }
        androidx.compose.foundation.text.B7egvu b7egvuZPJpxWz = pGzD6265.zPJpxWz();
        if (!Intrinsics.areEqual(lNd998wSMxPLer, (b7egvuZPJpxWz == null || (qLaNltKDOsx7Pl0E = b7egvuZPJpxWz.osx7Pl0E()) == null || (o0DWnUQ1ORKN = qLaNltKDOsx7Pl0E.q1ORKN()) == null) ? null : o0DWnUQ1ORKN.zPJpxWz())) {
            return 3;
        }
        if (Db8eU7XV.eszJ2B0a(handwritingGesture)) {
            return n84TFkA9(pGzD6265, TPlO3.eszJ2B0a(handwritingGesture), zKBAd, function1);
        }
        if (PGzD6265.eszJ2B0a(handwritingGesture)) {
            return osx7Pl0E(pGzD6265, AliKj1I.eszJ2B0a(handwritingGesture), lNd998wSMxPLer, function1);
        }
        if (ItX6BnZf.eszJ2B0a(handwritingGesture)) {
            return sMxPLer(pGzD6265, GMtmhHQ.eszJ2B0a(handwritingGesture), zKBAd, function1);
        }
        if (ZKBAd.eszJ2B0a(handwritingGesture)) {
            return oZ7qYn(pGzD6265, EY5bX.eszJ2B0a(handwritingGesture), lNd998wSMxPLer, function1);
        }
        if (O0DWnU.eszJ2B0a(handwritingGesture)) {
            return rJCQt16(pGzD6265, QLaNltKD.eszJ2B0a(handwritingGesture), lNd998wSMxPLer, tEyEX, function1);
        }
        if (RNKsLmd.eszJ2B0a(handwritingGesture)) {
            return uYRSwDm(pGzD6265, I1KGSb0S.eszJ2B0a(handwritingGesture), tEyEX, function1);
        }
        if (QChIE25g.eszJ2B0a(handwritingGesture)) {
            return rtsRj(pGzD6265, UvR31Td.eszJ2B0a(handwritingGesture), lNd998wSMxPLer, tEyEX, function1);
        }
        return 2;
    }

    public final int uTIfLNK0(HUwff hUwff, HandwritingGesture handwritingGesture, MCUSO mcuso, TEyEX tEyEX) {
        if (Db8eU7XV.eszJ2B0a(handwritingGesture)) {
            return bsO5Vo(hUwff, TPlO3.eszJ2B0a(handwritingGesture), mcuso);
        }
        if (PGzD6265.eszJ2B0a(handwritingGesture)) {
            return dUI84(hUwff, AliKj1I.eszJ2B0a(handwritingGesture), mcuso);
        }
        if (ItX6BnZf.eszJ2B0a(handwritingGesture)) {
            return c1pvtY(hUwff, GMtmhHQ.eszJ2B0a(handwritingGesture), mcuso);
        }
        if (ZKBAd.eszJ2B0a(handwritingGesture)) {
            return rjljd6i(hUwff, EY5bX.eszJ2B0a(handwritingGesture), mcuso);
        }
        if (O0DWnU.eszJ2B0a(handwritingGesture)) {
            return jAM6dcNA(hUwff, QLaNltKD.eszJ2B0a(handwritingGesture), mcuso, tEyEX);
        }
        if (RNKsLmd.eszJ2B0a(handwritingGesture)) {
            return yxejkub(hUwff, I1KGSb0S.eszJ2B0a(handwritingGesture), mcuso, tEyEX);
        }
        if (QChIE25g.eszJ2B0a(handwritingGesture)) {
            return oyaOvpOs(hUwff, UvR31Td.eszJ2B0a(handwritingGesture), mcuso, tEyEX);
        }
        return 2;
    }
}
