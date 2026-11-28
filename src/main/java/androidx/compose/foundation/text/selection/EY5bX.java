package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.B7egvu;
import androidx.compose.foundation.text.UvR31Td;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.input.pointer.BgOcqi;
import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.QLaNltKD;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class EY5bX {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ UvR31Td $observer;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(UvR31Td uvR31Td, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$observer = uvR31Td;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$observer, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                UvR31Td uvR31Td = this.$observer;
                this.label = 1;
                if (androidx.compose.foundation.text.GMtmhHQ.eLbhX59K(rNKsLmd, uvR31Td, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[androidx.compose.foundation.text.VVpVRy.values().length];
            try {
                iArr[androidx.compose.foundation.text.VVpVRy.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.foundation.text.VVpVRy.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.foundation.text.VVpVRy.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ ZKBAd eszJ2B0a;

        public MY3jR(ZKBAd zKBAd, boolean z10) {
            this.eszJ2B0a = zKBAd;
            this.aXYSYCVY = z10;
        }

        @Override // androidx.compose.foundation.text.selection.HicDZW
        public final long eszJ2B0a() {
            return this.eszJ2B0a.z3luKc(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ androidx.compose.ui.text.style.HicDZW $direction;
        final /* synthetic */ boolean $isStartHandle;
        final /* synthetic */ ZKBAd $manager;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(boolean z10, androidx.compose.ui.text.style.HicDZW hicDZW, ZKBAd zKBAd, int i10) {
            super(2);
            this.$isStartHandle = z10;
            this.$direction = hicDZW;
            this.$manager = zKBAd;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            EY5bX.eszJ2B0a(this.$isStartHandle, this.$direction, this.$manager, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public static final long aXYSYCVY(ZKBAd zKBAd, long j10) {
        int iUYRSwDm;
        B7egvu b7egvuZPJpxWz;
        androidx.compose.foundation.text.UjGBKKw ujGBKKwBsO5Vo;
        androidx.compose.ui.text.LNd998w lNd998wQLLw0g;
        fu36n3.W7Cnq5 w7Cnq5ETQUrp = zKBAd.eTQUrp();
        if (w7Cnq5ETQUrp == null) {
            return fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
        }
        long jBsO5Vo = w7Cnq5ETQUrp.bsO5Vo();
        androidx.compose.ui.text.LNd998w lNd998wYdGaB1bU = zKBAd.ydGaB1bU();
        if (lNd998wYdGaB1bU == null || lNd998wYdGaB1bU.length() == 0) {
            return fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
        }
        androidx.compose.foundation.text.VVpVRy vVpVRyWtGiK9b = zKBAd.wtGiK9b();
        int i10 = vVpVRyWtGiK9b == null ? -1 : LNd998w.eszJ2B0a[vVpVRyWtGiK9b.ordinal()];
        if (i10 == -1) {
            return fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
        }
        if (i10 == 1 || i10 == 2) {
            iUYRSwDm = Kuh1mAB7.uYRSwDm(zKBAd.aNB31q().dUI84());
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iUYRSwDm = Kuh1mAB7.rjljd6i(zKBAd.aNB31q().dUI84());
        }
        androidx.compose.foundation.text.PGzD6265 pGzD6265MyMyVU = zKBAd.myMyVU();
        if (pGzD6265MyMyVU == null || (b7egvuZPJpxWz = pGzD6265MyMyVU.zPJpxWz()) == null) {
            return fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
        }
        androidx.compose.foundation.text.PGzD6265 pGzD6265MyMyVU2 = zKBAd.myMyVU();
        if (pGzD6265MyMyVU2 == null || (ujGBKKwBsO5Vo = pGzD6265MyMyVU2.bsO5Vo()) == null || (lNd998wQLLw0g = ujGBKKwBsO5Vo.qLLw0g()) == null) {
            return fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
        }
        int iCoerceIn = RangesKt.coerceIn(zKBAd.d3penA().aXYSYCVY(iUYRSwDm), 0, lNd998wQLLw0g.length());
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(b7egvuZPJpxWz.zPJpxWz(jBsO5Vo));
        QLaNltKD qLaNltKDOsx7Pl0E = b7egvuZPJpxWz.osx7Pl0E();
        int iRJCQt16 = qLaNltKDOsx7Pl0E.rJCQt16(iCoerceIn);
        float fRtsRj = qLaNltKDOsx7Pl0E.rtsRj(iRJCQt16);
        float fOyaOvpOs = qLaNltKDOsx7Pl0E.oyaOvpOs(iRJCQt16);
        float fCoerceIn = RangesKt.coerceIn(fUTIfLNK0, Math.min(fRtsRj, fOyaOvpOs), Math.max(fRtsRj, fOyaOvpOs));
        if (!fxz8mb.NUIvmoc.ivfTYNl(j10, fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a()) && Math.abs(fUTIfLNK0 - fCoerceIn) > fxz8mb.NUIvmoc.dUI84(j10) / 2) {
            return fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
        }
        float fBsO5Vo = qLaNltKDOsx7Pl0E.bsO5Vo(iRJCQt16);
        return fu36n3.GU39Hcg.eszJ2B0a(fCoerceIn, ((qLaNltKDOsx7Pl0E.uTIfLNK0(iRJCQt16) - fBsO5Vo) / 2) + fBsO5Vo);
    }

    public static final boolean eLbhX59K(ZKBAd zKBAd, boolean z10) {
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9Rjljd6i;
        fu36n3.HicDZW hicDZWAXYSYCVY;
        androidx.compose.foundation.text.PGzD6265 pGzD6265MyMyVU = zKBAd.myMyVU();
        if (pGzD6265MyMyVU == null || (jg4Z0Io9Rjljd6i = pGzD6265MyMyVU.rjljd6i()) == null || (hicDZWAXYSYCVY = RkdvoZ.aXYSYCVY(jg4Z0Io9Rjljd6i)) == null) {
            return false;
        }
        return RkdvoZ.eszJ2B0a(hicDZWAXYSYCVY, zKBAd.z3luKc(z10));
    }

    public static final void eszJ2B0a(boolean z10, androidx.compose.ui.text.style.HicDZW hicDZW, ZKBAd zKBAd, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        boolean z11;
        androidx.compose.ui.text.style.HicDZW hicDZW2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1344558920);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(hicDZW) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(zKBAd) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            z11 = z10;
            hicDZW2 = hicDZW;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1344558920, i11, -1, "androidx.compose.foundation.text.selection.TextFieldSelectionHandle (TextFieldSelectionManager.kt:1000)");
            }
            int i12 = i11 & 14;
            boolean zMTWLV = (i12 == 4) | sFMiYaMK94T.mTWLV(zKBAd);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = zKBAd.sVizei(z10);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            UvR31Td uvR31Td = (UvR31Td) objSgXstV;
            boolean zANB31q = sFMiYaMK94T.aNB31q(zKBAd) | (i12 == 4);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(zKBAd, z10);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            HicDZW hicDZW3 = (HicDZW) objSgXstV2;
            boolean zUTIfLNK0 = Kuh1mAB7.uTIfLNK0(zKBAd.aNB31q().dUI84());
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(uvR31Td);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new AAnYcst(uvR31Td, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            z11 = z10;
            hicDZW2 = hicDZW;
            androidx.compose.foundation.text.selection.MY3jR.aXYSYCVY(hicDZW3, z11, hicDZW2, zUTIfLNK0, 0L, BgOcqi.zDWsfFRp(mY3jR, uvR31Td, (Function2) objSgXstV3), sFMiYaMK94T, (i11 << 3) & 1008, 16);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(z11, hicDZW2, zKBAd, i10));
        }
    }
}
