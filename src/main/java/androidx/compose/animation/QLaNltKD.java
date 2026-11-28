package androidx.compose.animation;

import androidx.compose.animation.core.CPitRVD;
import androidx.compose.animation.core.ROakya;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.SvaBAkIt;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD implements O0DWnU, androidx.compose.ui.layout.RNKsLmd {
    public androidx.compose.ui.layout.Jg4Z0Io9 fdmP9GD;
    public final kotlinx.coroutines.QLaNltKD njNibPNp;
    public final /* synthetic */ androidx.compose.ui.layout.RNKsLmd vo5p9AUA;
    public androidx.compose.ui.layout.Jg4Z0Io9 vskcqLTQ;
    public final FjjWA4N gmzPK = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
    public final Function0 zYD7SXW6 = new AAnYcst();
    public final Function1 xINpNt2d = new XbU7b();
    public final androidx.compose.runtime.snapshots.Jg4Z0Io9 pz7TsV = SvaBAkIt.osx7Pl0E();
    public final androidx.collection.I1KGSb0S dNE3s = new androidx.collection.I1KGSb0S(0, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m31invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m31invoke() {
            androidx.collection.I1KGSb0S i1KGSb0S = QLaNltKD.this.dNE3s;
            Object[] objArr = i1KGSb0S.aXYSYCVY;
            Object[] objArr2 = i1KGSb0S.eLbhX59K;
            long[] jArr = i1KGSb0S.eszJ2B0a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            if (((QChIE25g) objArr2[i13]).q1ORKN()) {
                                return;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        return;
                    }
                }
                if (i10 == length) {
                    return;
                } else {
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function3 {
        final /* synthetic */ U080F $boundsTransform;
        final /* synthetic */ O0DWnU.MY3jR $clipInOverlayDuringTransition;
        final /* synthetic */ ROakya $parentTransition;
        final /* synthetic */ O0DWnU.AAnYcst $placeHolderSize;
        final /* synthetic */ boolean $renderInOverlayDuringTransition;
        final /* synthetic */ boolean $renderOnlyWhenVisible;
        final /* synthetic */ O0DWnU.RFQ3AA8 $sharedContentState;
        final /* synthetic */ Function1<Object, Boolean> $visible;
        final /* synthetic */ float $zIndexInOverlay;
        final /* synthetic */ QLaNltKD this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(O0DWnU.RFQ3AA8 rfq3aa8, ROakya rOakya, Function1<Object, Boolean> function1, QLaNltKD qLaNltKD, O0DWnU.AAnYcst aAnYcst, boolean z10, O0DWnU.MY3jR mY3jR, float f10, boolean z11, U080F u080f) {
            super(3);
            this.$sharedContentState = rfq3aa8;
            this.$parentTransition = rOakya;
            this.$visible = function1;
            this.this$0 = qLaNltKD;
            this.$placeHolderSize = aAnYcst;
            this.$renderOnlyWhenVisible = z10;
            this.$clipInOverlayDuringTransition = mY3jR;
            this.$zIndexInOverlay = f10;
            this.$renderInOverlayDuringTransition = z11;
            this.$boundsTransform = u080f;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ROakya rOakyaZDWsfFRp;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            sFMiYa.rJCQt16(-1843478929);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1843478929, i10, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous> (SharedTransitionScope.kt:968)");
            }
            Object objELbhX59K = this.$sharedContentState.eLbhX59K();
            sFMiYa.sVizei(-359675295, objELbhX59K);
            QLaNltKD qLaNltKD = this.this$0;
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = qLaNltKD.rJCQt16(objELbhX59K);
                sFMiYa.z3luKc(objSgXstV);
            }
            QChIE25g qChIE25g = (QChIE25g) objSgXstV;
            sFMiYa.sVizei(-359672306, this.$parentTransition);
            boolean z10 = false;
            if (this.$parentTransition != null) {
                sFMiYa.rJCQt16(1735101820);
                ROakya rOakya = this.$parentTransition;
                String string = objELbhX59K.toString();
                Function1<Object, Boolean> function1 = this.$visible;
                boolean zMTWLV = sFMiYa.mTWLV(rOakya);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = rOakya.oZ7qYn();
                    sFMiYa.z3luKc(objSgXstV2);
                }
                if (rOakya.bsO5Vo()) {
                    objSgXstV2 = rOakya.oZ7qYn();
                }
                sFMiYa.rJCQt16(1329676753);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1329676753, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:974)");
                }
                Boolean boolInvoke = function1.invoke(objSgXstV2);
                boolInvoke.booleanValue();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYa.uYRSwDm();
                Object objMTWLV = rOakya.mTWLV();
                sFMiYa.rJCQt16(1329676753);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1329676753, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:974)");
                }
                Boolean boolInvoke2 = function1.invoke(objMTWLV);
                boolInvoke2.booleanValue();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYa.uYRSwDm();
                rOakyaZDWsfFRp = CPitRVD.eszJ2B0a(rOakya, boolInvoke, boolInvoke2, string, sFMiYa2, 0);
                sFMiYa2 = sFMiYa2;
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(1735245009);
                Function1<Object, Boolean> function2 = this.$visible;
                Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type kotlin.Function1<kotlin.Unit, kotlin.Boolean>");
                Boolean bool = (Boolean) ((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 1)).invoke(Unit.INSTANCE);
                boolean zBooleanValue = bool.booleanValue();
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    if (qChIE25g.eLbhX59K() == null) {
                        z10 = zBooleanValue;
                    } else if (!zBooleanValue) {
                        z10 = true;
                    }
                    objSgXstV3 = new androidx.compose.animation.core.Kuh1mAB7(Boolean.valueOf(z10));
                    sFMiYa.z3luKc(objSgXstV3);
                }
                androidx.compose.animation.core.Kuh1mAB7 kuh1mAB7 = (androidx.compose.animation.core.Kuh1mAB7) objSgXstV3;
                kuh1mAB7.oZ7qYn(bool);
                rOakyaZDWsfFRp = CPitRVD.zDWsfFRp(kuh1mAB7, null, sFMiYa, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp, 2);
                sFMiYa.uYRSwDm();
            }
            sFMiYa.sVizei(-359633642, Boolean.valueOf(this.this$0.osx7Pl0E()));
            ROakya.MY3jR mY3jRAXYSYCVY = CPitRVD.aXYSYCVY(rOakyaZDWsfFRp, androidx.compose.animation.core.FjjWA4N.eLbhX59K(fu36n3.HicDZW.ivfTYNl), null, sFMiYa2, 0, 2);
            sFMiYa.gOqrBax();
            boolean zMTWLV2 = sFMiYa.mTWLV(rOakyaZDWsfFRp);
            QLaNltKD qLaNltKD2 = this.this$0;
            U080F u080f = this.$boundsTransform;
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new VVpVRy(qLaNltKD2, rOakyaZDWsfFRp, mY3jRAXYSYCVY, u080f);
                sFMiYa.z3luKc(objSgXstV4);
            }
            VVpVRy vVpVRy = (VVpVRy) objSgXstV4;
            vVpVRy.uTIfLNK0(mY3jRAXYSYCVY, this.$boundsTransform);
            sFMiYa.gOqrBax();
            UvR31Td uvR31TdQLLw0g = this.this$0.qLLw0g(qChIE25g, vVpVRy, this.$placeHolderSize, this.$renderOnlyWhenVisible, this.$sharedContentState, this.$clipInOverlayDuringTransition, this.$zIndexInOverlay, this.$renderInOverlayDuringTransition, sFMiYa, 0);
            sFMiYa.gOqrBax();
            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavh.ivfTYNl(new SharedBoundsNodeElement(uvR31TdQLLw0g));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhIvfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            ZKBAd zKBAd = (ZKBAd) obj;
            ZKBAd zKBAd2 = (ZKBAd) obj2;
            return ComparisonsKt.compareValues(Float.valueOf((zKBAd.eszJ2B0a() == 0.0f && (zKBAd instanceof UvR31Td) && ((UvR31Td) zKBAd).rjljd6i() == null) ? -1.0f : zKBAd.eszJ2B0a()), Float.valueOf((zKBAd2.eszJ2B0a() == 0.0f && (zKBAd2 instanceof UvR31Td) && ((UvR31Td) zKBAd2).rjljd6i() == null) ? -1.0f : zKBAd2.eszJ2B0a()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(AXWzg4r aXWzg4r) {
            return Boolean.valueOf(aXWzg4r == AXWzg4r.Visible);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ QChIE25g $this_with;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(QChIE25g qChIE25g, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$this_with = qChIE25g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$this_with, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$this_with.dUI84().isEmpty()) {
                this.$this_with.osx7Pl0E().dNE3s.mTWLV(this.$this_with.ivfTYNl());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        public XbU7b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((O0DWnU) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(O0DWnU o0DWnU) {
            QLaNltKD.this.rtsRj();
        }
    }

    public QLaNltKD(androidx.compose.ui.layout.RNKsLmd rNKsLmd, kotlinx.coroutines.QLaNltKD qLaNltKD) {
        this.njNibPNp = qLaNltKD;
        this.vo5p9AUA = rNKsLmd;
    }

    @Override // androidx.compose.animation.O0DWnU
    public androidx.compose.ui.JQAVH bsO5Vo(androidx.compose.ui.JQAVH jqavh, O0DWnU.RFQ3AA8 rfq3aa8, JQAVH jqavh2, U080F u080f, O0DWnU.AAnYcst aAnYcst, boolean z10, float f10, O0DWnU.MY3jR mY3jR) {
        return mTWLV(jqavh, rfq3aa8, jqavh2.eszJ2B0a(), N1vNRFSd.INSTANCE, u080f, aAnYcst, true, z10, f10, mY3jR);
    }

    public final androidx.compose.ui.layout.Jg4Z0Io9 dUI84() {
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9 = this.vskcqLTQ;
        if (jg4Z0Io9 != null) {
            return jg4Z0Io9;
        }
        throw new IllegalArgumentException("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
    }

    public final void ivfTYNl(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.pz7TsV;
        if (jg4Z0Io9.size() > 1) {
            CollectionsKt.sortWith(jg4Z0Io9, new MY3jR());
        }
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io10 = this.pz7TsV;
        int size = jg4Z0Io10.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((ZKBAd) jg4Z0Io10.get(i10)).aXYSYCVY(rfq3aa8);
        }
    }

    public final androidx.compose.ui.JQAVH mTWLV(androidx.compose.ui.JQAVH jqavh, O0DWnU.RFQ3AA8 rfq3aa8, ROakya rOakya, Function1 function1, U080F u080f, O0DWnU.AAnYcst aAnYcst, boolean z10, boolean z11, float f10, O0DWnU.MY3jR mY3jR) {
        return androidx.compose.ui.GU39Hcg.eLbhX59K(jqavh, null, new LNd998w(rfq3aa8, rOakya, function1, this, aAnYcst, z10, mY3jR, f10, z11, u080f), 1, null);
    }

    public final androidx.compose.ui.layout.Jg4Z0Io9 oZ7qYn() {
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9 = this.fdmP9GD;
        if (jg4Z0Io9 != null) {
            return jg4Z0Io9;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    @Override // androidx.compose.animation.O0DWnU
    public boolean osx7Pl0E() {
        return ((Boolean) this.gmzPK.getValue()).booleanValue();
    }

    @Override // androidx.compose.animation.O0DWnU
    public O0DWnU.RFQ3AA8 oyaOvpOs(Object obj, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(799702514);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(799702514, i10, -1, "androidx.compose.animation.SharedTransitionScopeImpl.rememberSharedContentState (SharedTransitionScope.kt:912)");
        }
        boolean zMTWLV = sFMiYa.mTWLV(obj);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new O0DWnU.RFQ3AA8(obj);
            sFMiYa.z3luKc(objSgXstV);
        }
        O0DWnU.RFQ3AA8 rfq3aa8 = (O0DWnU.RFQ3AA8) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return rfq3aa8;
    }

    public final void q1ORKN(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.vskcqLTQ = jg4Z0Io9;
    }

    public final UvR31Td qLLw0g(QChIE25g qChIE25g, VVpVRy vVpVRy, O0DWnU.AAnYcst aAnYcst, boolean z10, O0DWnU.RFQ3AA8 rfq3aa8, O0DWnU.MY3jR mY3jR, float f10, boolean z11, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(2066772852, i10, -1, "androidx.compose.animation.SharedTransitionScopeImpl.rememberSharedElementState (SharedTransitionScope.kt:1032)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new UvR31Td(qChIE25g, vVpVRy, aAnYcst, z10, mY3jR, z11, rfq3aa8, f10);
            sFMiYa.z3luKc(objSgXstV);
        }
        UvR31Td uvR31Td = (UvR31Td) objSgXstV;
        rfq3aa8.osx7Pl0E(uvR31Td);
        uvR31Td.eTQUrp(qChIE25g);
        uvR31Td.mK94T(z10);
        uvR31Td.jAM6dcNA(vVpVRy);
        uvR31Td.c1pvtY(aAnYcst);
        uvR31Td.bsO5Vo(mY3jR);
        uvR31Td.wtGiK9b(f10);
        uvR31Td.eImdmIyv(z11);
        uvR31Td.nyeBEo(rfq3aa8);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return uvR31Td;
    }

    public final QChIE25g rJCQt16(Object obj) {
        QChIE25g qChIE25g = (QChIE25g) this.dNE3s.eLbhX59K(obj);
        if (qChIE25g != null) {
            return qChIE25g;
        }
        QChIE25g qChIE25g2 = new QChIE25g(obj, this);
        this.dNE3s.rtsRj(obj, qChIE25g2);
        return qChIE25g2;
    }

    public final void rjljd6i(UvR31Td uvR31Td) {
        QChIE25g qChIE25gUTIfLNK0 = uvR31Td.uTIfLNK0();
        qChIE25gUTIfLNK0.aXYSYCVY(uvR31Td);
        this.xINpNt2d.invoke(this);
        CWlPQz9u.dUI84().yxejkub(qChIE25gUTIfLNK0.osx7Pl0E(), this.xINpNt2d, this.zYD7SXW6);
        Iterator it2 = this.pz7TsV.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            }
            ZKBAd zKBAd = (ZKBAd) it2.next();
            UvR31Td uvR31Td2 = zKBAd instanceof UvR31Td ? (UvR31Td) zKBAd : null;
            if (Intrinsics.areEqual(uvR31Td2 != null ? uvR31Td2.uTIfLNK0() : null, uvR31Td.uTIfLNK0())) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == this.pz7TsV.size() - 1 || i10 == -1) {
            this.pz7TsV.add(uvR31Td);
        } else {
            this.pz7TsV.add(i10 + 1, uvR31Td);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0051 A[LOOP:0: B:5:0x001b->B:17:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4 A[LOOP:2: B:27:0x0072->B:37:0x00a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea A[LOOP:4: B:42:0x00bb->B:52:0x00ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad A[EDGE_INSN: B:61:0x00ad->B:39:0x00ad BREAK  A[LOOP:2: B:27:0x0072->B:37:0x00a4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad A[EDGE_INSN: B:62:0x00ad->B:39:0x00ad BREAK  A[LOOP:2: B:27:0x0072->B:37:0x00a4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ed A[EDGE_INSN: B:66:0x00ed->B:53:0x00ed BREAK  A[LOOP:4: B:42:0x00bb->B:52:0x00ea], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ed A[EDGE_INSN: B:67:0x00ed->B:53:0x00ed BREAK  A[LOOP:4: B:42:0x00bb->B:52:0x00ea], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e2 A[SYNTHETIC] */
    public final void rtsRj() {
        long j10;
        long j11;
        boolean z10;
        char c10;
        long j12;
        Object[] objArr;
        Object[] objArr2;
        long[] jArr;
        int length;
        int i10;
        long j13;
        int i11;
        int i12;
        Object[] objArr3;
        Object[] objArr4;
        long[] jArr2;
        int length2;
        int i13;
        long j14;
        int i14;
        int i15;
        androidx.collection.I1KGSb0S i1KGSb0S = this.dNE3s;
        Object[] objArr5 = i1KGSb0S.aXYSYCVY;
        Object[] objArr6 = i1KGSb0S.eLbhX59K;
        long[] jArr3 = i1KGSb0S.eszJ2B0a;
        int length3 = jArr3.length - 2;
        char c11 = 7;
        long j15 = -9187201950435737472L;
        if (length3 >= 0) {
            int i16 = 0;
            j10 = 128;
            loop0: while (true) {
                long j16 = jArr3[i16];
                j11 = 255;
                if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8 - ((~(i16 - length3)) >>> 31);
                    for (int i18 = 0; i18 < i17; i18++) {
                        if ((j16 & 255) < 128) {
                            int i19 = (i16 << 3) + i18;
                            Object obj = objArr5[i19];
                            if (((QChIE25g) objArr6[i19]).q1ORKN()) {
                                z10 = true;
                                break loop0;
                            }
                        }
                        j16 >>= 8;
                    }
                    if (i17 == 8) {
                        if (i16 != length3) {
                            i16++;
                        }
                    }
                } else if (i16 != length3) {
                    i16++;
                }
            }
            if (z10 != osx7Pl0E()) {
                uYRSwDm(z10);
                if (z10) {
                    c10 = 7;
                    j12 = -9187201950435737472L;
                } else {
                    androidx.collection.I1KGSb0S i1KGSb0S2 = this.dNE3s;
                    objArr3 = i1KGSb0S2.aXYSYCVY;
                    objArr4 = i1KGSb0S2.eLbhX59K;
                    jArr2 = i1KGSb0S2.eszJ2B0a;
                    length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        i13 = 0;
                        while (true) {
                            j14 = jArr2[i13];
                            c10 = c11;
                            j12 = j15;
                            if ((((~j14) << c10) & j14 & j12) != j12) {
                                i14 = 8 - ((~(i13 - length2)) >>> 31);
                                for (i15 = 0; i15 < i14; i15++) {
                                    if ((j14 & j11) < j10) {
                                        int i20 = (i13 << 3) + i15;
                                        Object obj2 = objArr3[i20];
                                        ((QChIE25g) objArr4[i20]).uYRSwDm();
                                    }
                                    j14 >>= 8;
                                }
                                if (i14 == 8) {
                                    break;
                                }
                                if (i13 != length2) {
                                    break;
                                }
                                i13++;
                                c11 = c10;
                                j15 = j12;
                            } else if (i13 != length2) {
                                break;
                                break;
                            } else {
                                i13++;
                                c11 = c10;
                                j15 = j12;
                            }
                        }
                    } else {
                        c10 = 7;
                        j12 = -9187201950435737472L;
                    }
                }
            } else {
                c10 = 7;
                j12 = -9187201950435737472L;
            }
            androidx.collection.I1KGSb0S i1KGSb0S3 = this.dNE3s;
            objArr = i1KGSb0S3.aXYSYCVY;
            objArr2 = i1KGSb0S3.eLbhX59K;
            jArr = i1KGSb0S3.eszJ2B0a;
            length = jArr.length - 2;
            if (length >= 0) {
                i10 = 0;
                while (true) {
                    j13 = jArr[i10];
                    if ((((~j13) << c10) & j13 & j12) != j12) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (i12 = 0; i12 < i11; i12++) {
                            if ((j13 & j11) < j10) {
                                int i21 = (i10 << 3) + i12;
                                Object obj3 = objArr[i21];
                                ((QChIE25g) objArr2[i21]).rtsRj();
                            }
                            j13 >>= 8;
                        }
                        if (i11 == 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            CWlPQz9u.dUI84().yxejkub(this, this.xINpNt2d, this.zYD7SXW6);
        }
        j10 = 128;
        j11 = 255;
        z10 = false;
        if (z10 != osx7Pl0E()) {
            uYRSwDm(z10);
            if (z10) {
                androidx.collection.I1KGSb0S i1KGSb0S4 = this.dNE3s;
                objArr3 = i1KGSb0S4.aXYSYCVY;
                objArr4 = i1KGSb0S4.eLbhX59K;
                jArr2 = i1KGSb0S4.eszJ2B0a;
                length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    i13 = 0;
                    while (true) {
                        j14 = jArr2[i13];
                        c10 = c11;
                        j12 = j15;
                        if ((((~j14) << c10) & j14 & j12) != j12) {
                            i14 = 8 - ((~(i13 - length2)) >>> 31);
                            while (i15 < i14) {
                                if ((j14 & j11) < j10) {
                                    int i22 = (i13 << 3) + i15;
                                    Object obj4 = objArr3[i22];
                                    ((QChIE25g) objArr4[i22]).uYRSwDm();
                                }
                                j14 >>= 8;
                            }
                            if (i14 == 8) {
                                break;
                                break;
                            } else if (i13 != length2) {
                                break;
                                break;
                            } else {
                                i13++;
                                c11 = c10;
                                j15 = j12;
                            }
                        } else if (i13 != length2) {
                            break;
                            break;
                        } else {
                            i13++;
                            c11 = c10;
                            j15 = j12;
                        }
                    }
                } else {
                    c10 = 7;
                    j12 = -9187201950435737472L;
                }
            } else {
                c10 = 7;
                j12 = -9187201950435737472L;
            }
        } else {
            c10 = 7;
            j12 = -9187201950435737472L;
        }
        androidx.collection.I1KGSb0S i1KGSb0S5 = this.dNE3s;
        objArr = i1KGSb0S5.aXYSYCVY;
        objArr2 = i1KGSb0S5.eLbhX59K;
        jArr = i1KGSb0S5.eszJ2B0a;
        length = jArr.length - 2;
        if (length >= 0) {
            i10 = 0;
            while (true) {
                j13 = jArr[i10];
                if ((((~j13) << c10) & j13 & j12) != j12) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    i11 = 8 - ((~(i10 - length)) >>> 31);
                    while (i12 < i11) {
                        if ((j13 & j11) < j10) {
                            int i23 = (i10 << 3) + i12;
                            Object obj5 = objArr[i23];
                            ((QChIE25g) objArr2[i23]).rtsRj();
                        }
                        j13 >>= 8;
                    }
                    if (i11 == 8) {
                        break;
                        break;
                    } else {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        CWlPQz9u.dUI84().yxejkub(this, this.xINpNt2d, this.zYD7SXW6);
    }

    public final void uTIfLNK0(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.fdmP9GD = jg4Z0Io9;
    }

    public final void uYRSwDm(boolean z10) {
        this.gmzPK.setValue(Boolean.valueOf(z10));
    }

    @Override // androidx.compose.ui.layout.RNKsLmd
    public androidx.compose.ui.layout.Jg4Z0Io9 yxejkub(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        return this.vo5p9AUA.yxejkub(jg4Z0Io9);
    }

    public final void zPJpxWz(UvR31Td uvR31Td) {
        QChIE25g qChIE25gUTIfLNK0 = uvR31Td.uTIfLNK0();
        qChIE25gUTIfLNK0.yxejkub(uvR31Td);
        this.xINpNt2d.invoke(this);
        CWlPQz9u.dUI84().yxejkub(qChIE25gUTIfLNK0.osx7Pl0E(), this.xINpNt2d, this.zYD7SXW6);
        this.pz7TsV.remove(uvR31Td);
        if (qChIE25gUTIfLNK0.dUI84().isEmpty()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qChIE25gUTIfLNK0.osx7Pl0E().njNibPNp, null, null, new RFQ3AA8(qChIE25gUTIfLNK0, null), 3, null);
        }
    }
}
