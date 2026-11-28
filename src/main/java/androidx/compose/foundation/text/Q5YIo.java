package androidx.compose.foundation.text;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.OKFkKs;
import androidx.compose.ui.platform.O4Wup9pT;
import java.util.Arrays;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Q5YIo {
    public final FjjWA4N aXYSYCVY = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public androidx.compose.ui.text.LNd998w eLbhX59K;
    public final androidx.compose.ui.text.LNd998w eszJ2B0a;
    public final androidx.compose.runtime.snapshots.Jg4Z0Io9 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ AliKj1I $linkStateObserver;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(AliKj1I aliKj1I, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$linkStateObserver = aliKj1I;
            this.$interactionSource = vVpVRy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$linkStateObserver, this.$interactionSource, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = this.$linkStateObserver;
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.$interactionSource;
                this.label = 1;
                if (aliKj1I.ivfTYNl(vVpVRy, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function0 {
        public GU39Hcg() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            androidx.compose.ui.text.O0DWnU o0DWnUQ1ORKN;
            androidx.compose.ui.text.LNd998w lNd998wZPJpxWz = Q5YIo.this.zPJpxWz();
            androidx.compose.ui.text.QLaNltKD qLaNltKDQLLw0g = Q5YIo.this.qLLw0g();
            return Boolean.valueOf(Intrinsics.areEqual(lNd998wZPJpxWz, (qLaNltKDQLLw0g == null || (o0DWnUQ1ORKN = qLaNltKDQLLw0g.q1ORKN()) == null) ? null : o0DWnUQ1ORKN.zPJpxWz()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function0 {
        final /* synthetic */ fxz8mb.VI3TfJlk $bounds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(fxz8mb.VI3TfJlk vI3TfJlk) {
            super(0);
            this.$bounds = vI3TfJlk;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return fxz8mb.SFMiYa.aXYSYCVY(m111invokenOccac());
        }

        /* JADX INFO: renamed from: invoke-nOcc-ac, reason: not valid java name */
        public final long m111invokenOccac() {
            return this.$bounds.zPJpxWz();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function0 {
        public static final JQAVH INSTANCE = new JQAVH();

        public JQAVH() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return fxz8mb.SFMiYa.aXYSYCVY(m112invokenOccac());
        }

        /* JADX INFO: renamed from: invoke-nOcc-ac, reason: not valid java name */
        public final long m112invokenOccac() {
            return fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(int i10) {
            super(2);
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Q5YIo.this.aXYSYCVY(sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ androidx.compose.ui.text.LNd998w.RFQ3AA8 $range;
        final /* synthetic */ O4Wup9pT $uriHandler;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8, O4Wup9pT o4Wup9pT) {
            super(0);
            this.$range = rfq3aa8;
            this.$uriHandler = o4Wup9pT;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m113invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m113invoke() {
            Q5YIo.this.q1ORKN((androidx.compose.ui.text.Bv3FS) this.$range.ivfTYNl(), this.$uriHandler);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ Function1<RNKsLmd, Unit> $block;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ Function1 aXYSYCVY;
            public final /* synthetic */ Q5YIo eszJ2B0a;

            public MY3jR(Q5YIo q5YIo, Function1 function1) {
                this.eszJ2B0a = q5YIo;
                this.aXYSYCVY = function1;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.zDWsfFRp.remove(this.aXYSYCVY);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(Function1<? super RNKsLmd, Unit> function1) {
            super(1);
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            Q5YIo.this.zDWsfFRp.add(this.$block);
            return new MY3jR(Q5YIo.this, this.$block);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ AliKj1I $linkStateObserver;
        final /* synthetic */ androidx.compose.ui.text.LNd998w.RFQ3AA8 $range;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8, AliKj1I aliKj1I) {
            super(1);
            this.$range = rfq3aa8;
            this.$linkStateObserver = aliKj1I;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((RNKsLmd) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(RNKsLmd rNKsLmd) {
            androidx.compose.ui.text.YcaGN ycaGNAXYSYCVY;
            androidx.compose.ui.text.YcaGN ycaGNAXYSYCVY2;
            androidx.compose.ui.text.YcaGN ycaGNAXYSYCVY3;
            Q5YIo q5YIo = Q5YIo.this;
            androidx.compose.ui.text.YcaGN ycaGNAXYSYCVY4 = ((androidx.compose.ui.text.Bv3FS) this.$range.ivfTYNl()).aXYSYCVY();
            androidx.compose.ui.text.EY5bX eY5bXELbhX59K = null;
            androidx.compose.ui.text.EY5bX eY5bXUTIfLNK0 = q5YIo.uTIfLNK0(q5YIo.uTIfLNK0(ycaGNAXYSYCVY4 != null ? ycaGNAXYSYCVY4.zDWsfFRp() : null, (!this.$linkStateObserver.osx7Pl0E() || (ycaGNAXYSYCVY3 = ((androidx.compose.ui.text.Bv3FS) this.$range.ivfTYNl()).aXYSYCVY()) == null) ? null : ycaGNAXYSYCVY3.eszJ2B0a()), (!this.$linkStateObserver.dUI84() || (ycaGNAXYSYCVY2 = ((androidx.compose.ui.text.Bv3FS) this.$range.ivfTYNl()).aXYSYCVY()) == null) ? null : ycaGNAXYSYCVY2.aXYSYCVY());
            if (this.$linkStateObserver.oZ7qYn() && (ycaGNAXYSYCVY = ((androidx.compose.ui.text.Bv3FS) this.$range.ivfTYNl()).aXYSYCVY()) != null) {
                eY5bXELbhX59K = ycaGNAXYSYCVY.eLbhX59K();
            }
            androidx.compose.ui.text.EY5bX eY5bXUTIfLNK1 = q5YIo.uTIfLNK0(eY5bXUTIfLNK0, eY5bXELbhX59K);
            if (eY5bXUTIfLNK1 != null) {
                androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = this.$range;
                rNKsLmd.eszJ2B0a(eY5bXUTIfLNK1, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements H2DWl {
        public final /* synthetic */ FjpcyPCD eszJ2B0a;

        public W7Cnq5(FjpcyPCD fjpcyPCD) {
            this.eszJ2B0a = fjpcyPCD;
        }

        @Override // androidx.compose.ui.graphics.H2DWl
        public OKFkKs eszJ2B0a(long j10, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w) {
            return new OKFkKs.MY3jR(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function1<RNKsLmd, Unit> $block;
        final /* synthetic */ Object[] $keys;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(Object[] objArr, Function1<? super RNKsLmd, Unit> function1, int i10) {
            super(2);
            this.$keys = objArr;
            this.$block = function1;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Q5YIo q5YIo = Q5YIo.this;
            Object[] objArr = this.$keys;
            q5YIo.eLbhX59K(Arrays.copyOf(objArr, objArr.length), this.$block, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public Q5YIo(androidx.compose.ui.text.LNd998w lNd998w) {
        androidx.compose.ui.text.EY5bX eY5bXZDWsfFRp;
        this.eszJ2B0a = lNd998w;
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(lNd998w);
        List listZDWsfFRp = lNd998w.zDWsfFRp(0, lNd998w.length());
        int size = listZDWsfFRp.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) listZDWsfFRp.get(i10);
            androidx.compose.ui.text.YcaGN ycaGNAXYSYCVY = ((androidx.compose.ui.text.Bv3FS) rfq3aa8.ivfTYNl()).aXYSYCVY();
            if (ycaGNAXYSYCVY != null && (eY5bXZDWsfFRp = ycaGNAXYSYCVY.zDWsfFRp()) != null) {
                mY3jR.zDWsfFRp(eY5bXZDWsfFRp, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp());
            }
        }
        this.eLbhX59K = mY3jR.rJCQt16();
        this.zDWsfFRp = SvaBAkIt.osx7Pl0E();
    }

    public static final KpPYc30 jAM6dcNA(Q5YIo q5YIo, int i10, int i11, FtRxP0tp ftRxP0tp) {
        androidx.compose.ui.text.QLaNltKD qLaNltKDQLLw0g = q5YIo.qLLw0g();
        if (qLaNltKDQLLw0g == null) {
            return ftRxP0tp.eszJ2B0a(0, 0, JQAVH.INSTANCE);
        }
        fxz8mb.VI3TfJlk vI3TfJlkAXYSYCVY = fxz8mb.Gyx10a.aXYSYCVY(qLaNltKDQLLw0g.mK94T(i10, i11).getBounds());
        return ftRxP0tp.eszJ2B0a(vI3TfJlkAXYSYCVY.qLLw0g(), vI3TfJlkAXYSYCVY.ivfTYNl(), new HicDZW(vI3TfJlkAXYSYCVY));
    }

    public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.ui.JQAVH jqavhEszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1154651354);
        int i12 = 2;
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1154651354, i11, -1, "androidx.compose.foundation.text.TextLinkScope.LinksComposables (TextLinkScope.kt:151)");
            }
            O4Wup9pT o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.jAM6dcNA());
            androidx.compose.ui.text.LNd998w lNd998w = this.eLbhX59K;
            List listZDWsfFRp = lNd998w.zDWsfFRp(0, lNd998w.length());
            int size = listZDWsfFRp.size();
            int i13 = 0;
            while (i13 < size) {
                androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) listZDWsfFRp.get(i13);
                if (rfq3aa8.osx7Pl0E() != rfq3aa8.zDWsfFRp()) {
                    sFMiYaMK94T.rJCQt16(1383573569);
                    H2DWl h2DWlMTWLV = mTWLV(rfq3aa8);
                    if (h2DWlMTWLV == null || (jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, h2DWlMTWLV)) == null) {
                        jqavhEszJ2B0a = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    Object objSgXstV = sFMiYaMK94T.sgXstV();
                    androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.ui.input.pointer.XR9Xco.aXYSYCVY(androidx.compose.foundation.QChIE25g.aXYSYCVY(rJCQt16(jqavhEszJ2B0a, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp()), vVpVRy, false, i12, null), androidx.compose.ui.input.pointer.Jg4Z0Io9.eszJ2B0a.aXYSYCVY(), false, i12, null);
                    boolean zANB31q = sFMiYaMK94T.aNB31q(this) | sFMiYaMK94T.mTWLV(rfq3aa8) | sFMiYaMK94T.aNB31q(o4Wup9pT);
                    Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new MY3jR(rfq3aa8, o4Wup9pT);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.SFMiYa.osx7Pl0E(jqavhAXYSYCVY, vVpVRy, null, false, null, null, null, null, null, (Function0) objSgXstV2, 252, null), sFMiYaMK94T, 0);
                    if (CuakH3s9.aXYSYCVY(((androidx.compose.ui.text.Bv3FS) rfq3aa8.ivfTYNl()).aXYSYCVY())) {
                        sFMiYaMK94T.rJCQt16(1386186094);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(1384317910);
                        Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new AliKj1I();
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        AliKj1I aliKj1I = (AliKj1I) objSgXstV3;
                        Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                            objSgXstV4 = new AAnYcst(aliKj1I, vVpVRy, null);
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        androidx.compose.runtime.CWlPQz9u.dUI84(vVpVRy, (Function2) objSgXstV4, sFMiYaMK94T, 6);
                        Boolean boolValueOf = Boolean.valueOf(aliKj1I.dUI84());
                        Boolean boolValueOf2 = Boolean.valueOf(aliKj1I.osx7Pl0E());
                        Boolean boolValueOf3 = Boolean.valueOf(aliKj1I.oZ7qYn());
                        androidx.compose.ui.text.YcaGN ycaGNAXYSYCVY = ((androidx.compose.ui.text.Bv3FS) rfq3aa8.ivfTYNl()).aXYSYCVY();
                        androidx.compose.ui.text.EY5bX eY5bXZDWsfFRp = ycaGNAXYSYCVY != null ? ycaGNAXYSYCVY.zDWsfFRp() : null;
                        androidx.compose.ui.text.YcaGN ycaGNAXYSYCVY2 = ((androidx.compose.ui.text.Bv3FS) rfq3aa8.ivfTYNl()).aXYSYCVY();
                        androidx.compose.ui.text.EY5bX eY5bXEszJ2B0a = ycaGNAXYSYCVY2 != null ? ycaGNAXYSYCVY2.eszJ2B0a() : null;
                        androidx.compose.ui.text.YcaGN ycaGNAXYSYCVY3 = ((androidx.compose.ui.text.Bv3FS) rfq3aa8.ivfTYNl()).aXYSYCVY();
                        androidx.compose.ui.text.EY5bX eY5bXAXYSYCVY = ycaGNAXYSYCVY3 != null ? ycaGNAXYSYCVY3.aXYSYCVY() : null;
                        androidx.compose.ui.text.YcaGN ycaGNAXYSYCVY4 = ((androidx.compose.ui.text.Bv3FS) rfq3aa8.ivfTYNl()).aXYSYCVY();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, eY5bXZDWsfFRp, eY5bXEszJ2B0a, eY5bXAXYSYCVY, ycaGNAXYSYCVY4 != null ? ycaGNAXYSYCVY4.eLbhX59K() : null};
                        boolean zANB31q2 = sFMiYaMK94T.aNB31q(this) | sFMiYaMK94T.mTWLV(rfq3aa8);
                        Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (zANB31q2 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                            objSgXstV5 = new RFQ3AA8(rfq3aa8, aliKj1I);
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        eLbhX59K(objArr, (Function1) objSgXstV5, sFMiYaMK94T, (i11 << 6) & 896);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1386199982);
                    sFMiYaMK94T.uYRSwDm();
                }
                i13++;
                i12 = 2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(i10));
        }
    }

    public final void eLbhX59K(Object[] objArr, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2083052099);
        int i11 = (i10 & 48) == 0 ? (sFMiYaMK94T.aNB31q(function1) ? 32 : 16) | i10 : i10;
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? 256 : 128;
        }
        sFMiYaMK94T.sVizei(-416694679, Integer.valueOf(objArr.length));
        for (Object obj : objArr) {
            i11 |= sFMiYaMK94T.aNB31q(obj) ? 4 : 0;
        }
        sFMiYaMK94T.gOqrBax();
        if ((i11 & 14) == 0) {
            i11 |= 2;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2083052099, i11, -1, "androidx.compose.foundation.text.TextLinkScope.StyleAnnotation (TextLinkScope.kt:249)");
            }
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.add(function1);
            spreadBuilder.addSpread(objArr);
            Object[] array = spreadBuilder.toArray(new Object[spreadBuilder.size()]);
            boolean zANB31q = ((i11 & 112) == 32) | sFMiYaMK94T.aNB31q(this);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new N1vNRFSd(function1);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.CWlPQz9u.zDWsfFRp(array, (Function1) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new XbU7b(objArr, function1, i10));
        }
    }

    public final H2DWl mTWLV(androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8) {
        FjpcyPCD fjpcyPCDUYRSwDm = uYRSwDm(rfq3aa8);
        if (fjpcyPCDUYRSwDm != null) {
            return new W7Cnq5(fjpcyPCDUYRSwDm);
        }
        return null;
    }

    public final androidx.compose.ui.text.LNd998w oZ7qYn() {
        androidx.compose.ui.text.LNd998w lNd998wRJCQt16;
        if (this.zDWsfFRp.isEmpty()) {
            lNd998wRJCQt16 = this.eLbhX59K;
        } else {
            androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            mY3jR.oZ7qYn(this.eszJ2B0a);
            RNKsLmd rNKsLmd = new RNKsLmd(mY3jR);
            androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.zDWsfFRp;
            int size = jg4Z0Io9.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((Function1) jg4Z0Io9.get(i10)).invoke(rNKsLmd);
            }
            lNd998wRJCQt16 = mY3jR.rJCQt16();
        }
        this.eLbhX59K = lNd998wRJCQt16;
        return lNd998wRJCQt16;
    }

    public final void q1ORKN(androidx.compose.ui.text.Bv3FS bv3FS, O4Wup9pT o4Wup9pT) {
        androidx.compose.ui.text.VVpVRy vVpVRyEszJ2B0a;
        Unit unit;
        if (!(bv3FS instanceof androidx.compose.ui.text.Bv3FS.AAnYcst)) {
            if (!(bv3FS instanceof androidx.compose.ui.text.Bv3FS.MY3jR) || (vVpVRyEszJ2B0a = bv3FS.eszJ2B0a()) == null) {
                return;
            }
            vVpVRyEszJ2B0a.eszJ2B0a(bv3FS);
            return;
        }
        androidx.compose.ui.text.VVpVRy vVpVRyEszJ2B0a2 = bv3FS.eszJ2B0a();
        if (vVpVRyEszJ2B0a2 != null) {
            vVpVRyEszJ2B0a2.eszJ2B0a(bv3FS);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            try {
                o4Wup9pT.eszJ2B0a(((androidx.compose.ui.text.Bv3FS.AAnYcst) bv3FS).eLbhX59K());
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    public final androidx.compose.ui.text.QLaNltKD qLLw0g() {
        return (androidx.compose.ui.text.QLaNltKD) this.aXYSYCVY.getValue();
    }

    public final androidx.compose.ui.JQAVH rJCQt16(androidx.compose.ui.JQAVH jqavh, final int i10, final int i11) {
        return jqavh.ivfTYNl(new PNhZ1c(new VaiTyLF() { // from class: androidx.compose.foundation.text.TPlO3
            @Override // androidx.compose.foundation.text.VaiTyLF
            public final KpPYc30 eszJ2B0a(FtRxP0tp ftRxP0tp) {
                return Q5YIo.jAM6dcNA(this.eszJ2B0a, i10, i11, ftRxP0tp);
            }
        }));
    }

    public final Function0 rjljd6i() {
        return new GU39Hcg();
    }

    public final androidx.compose.ui.text.EY5bX uTIfLNK0(androidx.compose.ui.text.EY5bX eY5bX, androidx.compose.ui.text.EY5bX eY5bX2) {
        androidx.compose.ui.text.EY5bX eY5bXEImdmIyv;
        return (eY5bX == null || (eY5bXEImdmIyv = eY5bX.eImdmIyv(eY5bX2)) == null) ? eY5bX2 : eY5bXEImdmIyv;
    }

    public final FjpcyPCD uYRSwDm(androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8) {
        FjpcyPCD fjpcyPCDMK94T = null;
        if (!((Boolean) rjljd6i().invoke()).booleanValue()) {
            return null;
        }
        androidx.compose.ui.text.QLaNltKD qLaNltKDQLLw0g = qLLw0g();
        if (qLaNltKDQLLw0g != null) {
            fjpcyPCDMK94T = qLaNltKDQLLw0g.mK94T(rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp());
            fu36n3.HicDZW hicDZWZDWsfFRp = qLaNltKDQLLw0g.zDWsfFRp(rfq3aa8.osx7Pl0E());
            fjpcyPCDMK94T.rjljd6i(fu36n3.W7Cnq5.n84TFkA9(fu36n3.GU39Hcg.eszJ2B0a(qLaNltKDQLLw0g.rJCQt16(rfq3aa8.osx7Pl0E()) == qLaNltKDQLLw0g.rJCQt16(rfq3aa8.zDWsfFRp()) ? Math.min(qLaNltKDQLLw0g.zDWsfFRp(rfq3aa8.zDWsfFRp() - 1).rjljd6i(), hicDZWZDWsfFRp.rjljd6i()) : 0.0f, hicDZWZDWsfFRp.q1ORKN())));
        }
        return fjpcyPCDMK94T;
    }

    public final void yxejkub(androidx.compose.ui.text.QLaNltKD qLaNltKD) {
        this.aXYSYCVY.setValue(qLaNltKD);
    }

    public final androidx.compose.ui.text.LNd998w zPJpxWz() {
        return this.eLbhX59K;
    }
}
