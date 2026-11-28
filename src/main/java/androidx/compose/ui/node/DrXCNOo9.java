package androidx.compose.ui.node;

import androidx.compose.ui.graphics.EcP69;
import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.graphics.PEHS84h;
import androidx.compose.ui.graphics.Xz7dCg;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class DrXCNOo9 extends QLaNltKD implements androidx.compose.ui.layout.QChIE25g, androidx.compose.ui.layout.Jg4Z0Io9, VaiTyLF {
    public Function1 aunfN;
    public Map egwiL;
    public boolean gzG2nSGx;
    public FtRxP0tp iAc5tE;
    public androidx.compose.ui.layout.O0DWnU jac3rpKK;
    public androidx.compose.ui.graphics.layer.RFQ3AA8 jjhZYMmG;
    public DrXCNOo9 kEFka3;
    public boolean lw3QOa;
    public boolean mmRtg;
    public boolean nhkrxQ;
    public DrXCNOo9 qLTwSRg;
    public final EY5bX sRtu3PUY;
    public float tEbMphw;
    public RkdvoZ tsE7SX;
    public fu36n3.N1vNRFSd vzUOf;
    public boolean ytgMq;
    public static final N1vNRFSd xDFeab8G = new N1vNRFSd(null);
    public static final Function1 kTQyJgB = LNd998w.INSTANCE;
    public static final Function1 qfNLGfG = RFQ3AA8.INSTANCE;
    public static final Xz7dCg iKLSkMU1 = new Xz7dCg();
    public static final RkdvoZ pl7gz = new RkdvoZ();
    public static final float[] dUMDR3 = EcP69.eLbhX59K(null, 1, null);
    public static final XbU7b utI2b6 = new MY3jR();
    public static final XbU7b qIFPdAS = new AAnYcst();
    public fxz8mb.LNd998w lxTJQA = jwHWK().ydGaB1bU();
    public fxz8mb.AXWzg4r c7YX1WU9 = jwHWK().getLayoutDirection();
    public float unpHX = 0.8f;
    public long hPPIn = fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
    public final Function2 rNBr2J6 = new W7Cnq5();
    public final Function0 gWHlGdCk = new JQAVH();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements XbU7b {
        @Override // androidx.compose.ui.node.DrXCNOo9.XbU7b
        public boolean aXYSYCVY(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
            return false;
        }

        @Override // androidx.compose.ui.node.DrXCNOo9.XbU7b
        public void eLbhX59K(EY5bX eY5bX, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11) {
            eY5bX.sgCXktTD(j10, jmXmcSi, z10, z11);
        }

        @Override // androidx.compose.ui.node.DrXCNOo9.XbU7b
        public int eszJ2B0a() {
            return Db8eU7XV.eszJ2B0a(8);
        }

        @Override // androidx.compose.ui.node.DrXCNOo9.XbU7b
        public boolean zDWsfFRp(EY5bX eY5bX) {
            androidx.compose.ui.semantics.JQAVH jqavhMyMyVU = eY5bX.myMyVU();
            boolean z10 = false;
            if (jqavhMyMyVU != null && jqavhMyMyVU.c1pvtY()) {
                z10 = true;
            }
            return !z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function0 {
        final /* synthetic */ Function1<JmDWKvbs, Unit> $layerBlock;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Bv3FS(Function1<? super JmDWKvbs, Unit> function1) {
            super(0);
            this.$layerBlock = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m207invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m207invoke() {
            this.$layerBlock.invoke(DrXCNOo9.iKLSkMU1);
            DrXCNOo9.iKLSkMU1.wZvYQ();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function0 {
        final /* synthetic */ JmXmcSi $hitTestResult;
        final /* synthetic */ XbU7b $hitTestSource;
        final /* synthetic */ boolean $isInLayer;
        final /* synthetic */ boolean $isTouchEvent;
        final /* synthetic */ long $pointerPosition;
        final /* synthetic */ androidx.compose.ui.JQAVH.RFQ3AA8 $this_hit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, XbU7b xbU7b, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11) {
            super(0);
            this.$this_hit = rfq3aa8;
            this.$hitTestSource = xbU7b;
            this.$pointerPosition = j10;
            this.$hitTestResult = jmXmcSi;
            this.$isTouchEvent = z10;
            this.$isInLayer = z11;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m208invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m208invoke() {
            DrXCNOo9.this.cSLNcU(B7egvu.aXYSYCVY(this.$this_hit, this.$hitTestSource.eszJ2B0a(), Db8eU7XV.eszJ2B0a(2)), this.$hitTestSource, this.$pointerPosition, this.$hitTestResult, this.$isTouchEvent, this.$isInLayer);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function0 {
        final /* synthetic */ float $distanceFromEdge;
        final /* synthetic */ JmXmcSi $hitTestResult;
        final /* synthetic */ XbU7b $hitTestSource;
        final /* synthetic */ boolean $isInLayer;
        final /* synthetic */ boolean $isTouchEvent;
        final /* synthetic */ long $pointerPosition;
        final /* synthetic */ androidx.compose.ui.JQAVH.RFQ3AA8 $this_hitNear;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, XbU7b xbU7b, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11, float f10) {
            super(0);
            this.$this_hitNear = rfq3aa8;
            this.$hitTestSource = xbU7b;
            this.$pointerPosition = j10;
            this.$hitTestResult = jmXmcSi;
            this.$isTouchEvent = z10;
            this.$isInLayer = z11;
            this.$distanceFromEdge = f10;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m209invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m209invoke() {
            DrXCNOo9.this.hLnhOuCL(B7egvu.aXYSYCVY(this.$this_hitNear, this.$hitTestSource.eszJ2B0a(), Db8eU7XV.eszJ2B0a(2)), this.$hitTestSource, this.$pointerPosition, this.$hitTestResult, this.$isTouchEvent, this.$isInLayer, this.$distanceFromEdge);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function0 {
        public JQAVH() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m210invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m210invoke() {
            DrXCNOo9 drXCNOo9E6rmnLZn = DrXCNOo9.this.e6rmnLZn();
            if (drXCNOo9E6rmnLZn != null) {
                drXCNOo9E6rmnLZn.sjlceay();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((DrXCNOo9) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(DrXCNOo9 drXCNOo9) {
            if (drXCNOo9.cn2fu()) {
                RkdvoZ rkdvoZ = drXCNOo9.tsE7SX;
                if (rkdvoZ == null) {
                    DrXCNOo9.jeZdGEk(drXCNOo9, false, 1, null);
                    return;
                }
                DrXCNOo9.pl7gz.aXYSYCVY(rkdvoZ);
                DrXCNOo9.jeZdGEk(drXCNOo9, false, 1, null);
                if (DrXCNOo9.pl7gz.eLbhX59K(rkdvoZ)) {
                    return;
                }
                EY5bX eY5bXJwHWK = drXCNOo9.jwHWK();
                UjGBKKw ujGBKKwBzHsCEa = eY5bXJwHWK.bzHsCEa();
                if (ujGBKKwBzHsCEa.rtsRj() > 0) {
                    if (ujGBKKwBzHsCEa.n84TFkA9() || ujGBKKwBzHsCEa.bsO5Vo()) {
                        EY5bX.pCNha(eY5bXJwHWK, false, 1, null);
                    }
                    ujGBKKwBzHsCEa.ceTXybVl().vtWRdB6();
                }
                PNhZ1c pNhZ1cIQPti = eY5bXJwHWK.iQPti();
                if (pNhZ1cIQPti != null) {
                    pNhZ1cIQPti.eLbhX59K(eY5bXJwHWK);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function0 {
        final /* synthetic */ float $distanceFromEdge;
        final /* synthetic */ JmXmcSi $hitTestResult;
        final /* synthetic */ XbU7b $hitTestSource;
        final /* synthetic */ boolean $isInLayer;
        final /* synthetic */ boolean $isTouchEvent;
        final /* synthetic */ long $pointerPosition;
        final /* synthetic */ androidx.compose.ui.JQAVH.RFQ3AA8 $this_speculativeHit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, XbU7b xbU7b, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11, float f10) {
            super(0);
            this.$this_speculativeHit = rfq3aa8;
            this.$hitTestSource = xbU7b;
            this.$pointerPosition = j10;
            this.$hitTestResult = jmXmcSi;
            this.$isTouchEvent = z10;
            this.$isInLayer = z11;
            this.$distanceFromEdge = f10;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m211invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m211invoke() {
            DrXCNOo9.this.uahdTd(B7egvu.aXYSYCVY(this.$this_speculativeHit, this.$hitTestSource.eszJ2B0a(), Db8eU7XV.eszJ2B0a(2)), this.$hitTestSource, this.$pointerPosition, this.$hitTestResult, this.$isTouchEvent, this.$isInLayer, this.$distanceFromEdge);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements XbU7b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
        /* JADX WARN: Type inference failed for: r10v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
        /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.runtime.collection.AAnYcst] */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.runtime.collection.AAnYcst] */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX WARN: Type inference failed for: r3v9 */
        /* JADX WARN: Type inference failed for: r5v4 */
        @Override // androidx.compose.ui.node.DrXCNOo9.XbU7b
        public boolean aXYSYCVY(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
            int iEszJ2B0a = Db8eU7XV.eszJ2B0a(16);
            ?? aAnYcst = 0;
            while (rfq3aa8 != 0) {
                if (rfq3aa8 instanceof Wg91SLQ) {
                    if (((Wg91SLQ) rfq3aa8).hOK23P5()) {
                        return true;
                    }
                } else if ((rfq3aa8.lRish() & iEszJ2B0a) != 0 && (rfq3aa8 instanceof VVpVRy)) {
                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) rfq3aa8).aJzbOa5L();
                    int i10 = 0;
                    aAnYcst = aAnYcst;
                    rfq3aa8 = rfq3aa8;
                    while (rfq3aa8AJzbOa5L != null) {
                        if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                            i10++;
                            aAnYcst = aAnYcst;
                            if (i10 == 1) {
                                rfq3aa8 = rfq3aa8AJzbOa5L;
                            } else {
                                if (aAnYcst == 0) {
                                    aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                }
                                if (rfq3aa8 != 0) {
                                    aAnYcst.eLbhX59K(rfq3aa8);
                                    rfq3aa8 = 0;
                                }
                                aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                            }
                        }
                        rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                        aAnYcst = aAnYcst;
                        rfq3aa8 = rfq3aa8;
                    }
                    if (i10 == 1) {
                    }
                }
                rfq3aa8 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
            }
            return false;
        }

        @Override // androidx.compose.ui.node.DrXCNOo9.XbU7b
        public void eLbhX59K(EY5bX eY5bX, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11) {
            eY5bX.u4hrVG5i(j10, jmXmcSi, z10, z11);
        }

        @Override // androidx.compose.ui.node.DrXCNOo9.XbU7b
        public int eszJ2B0a() {
            return Db8eU7XV.eszJ2B0a(16);
        }

        @Override // androidx.compose.ui.node.DrXCNOo9.XbU7b
        public boolean zDWsfFRp(EY5bX eY5bX) {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public /* synthetic */ N1vNRFSd(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b aXYSYCVY() {
            return DrXCNOo9.qIFPdAS;
        }

        public final XbU7b eszJ2B0a() {
            return DrXCNOo9.utI2b6;
        }

        public N1vNRFSd() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((DrXCNOo9) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(DrXCNOo9 drXCNOo9) {
            FtRxP0tp ftRxP0tpRFPiQv6 = drXCNOo9.rFPiQv6();
            if (ftRxP0tpRFPiQv6 != null) {
                ftRxP0tpRFPiQv6.invalidate();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.ui.graphics.Wg91SLQ $canvas;
            final /* synthetic */ androidx.compose.ui.graphics.layer.RFQ3AA8 $parentLayer;
            final /* synthetic */ DrXCNOo9 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(DrXCNOo9 drXCNOo9, androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
                super(0);
                this.this$0 = drXCNOo9;
                this.$canvas = wg91SLQ;
                this.$parentLayer = rfq3aa8;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m212invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m212invoke() {
                this.this$0.mnnFu(this.$canvas, this.$parentLayer);
            }
        }

        public W7Cnq5() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.ui.graphics.Wg91SLQ) obj, (androidx.compose.ui.graphics.layer.RFQ3AA8) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
            if (!DrXCNOo9.this.jwHWK().bsO5Vo()) {
                DrXCNOo9.this.mmRtg = true;
            } else {
                DrXCNOo9.this.jG8vLKI().rjljd6i(DrXCNOo9.this, DrXCNOo9.qfNLGfG, new MY3jR(DrXCNOo9.this, wg91SLQ, rfq3aa8));
                DrXCNOo9.this.mmRtg = false;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        boolean aXYSYCVY(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8);

        void eLbhX59K(EY5bX eY5bX, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11);

        int eszJ2B0a();

        boolean zDWsfFRp(EY5bX eY5bX);
    }

    public DrXCNOo9(EY5bX eY5bX) {
        this.sRtu3PUY = eY5bX;
    }

    public static /* synthetic */ long gSaZIdj(DrXCNOo9 drXCNOo9, long j10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return drXCNOo9.iu8f9oI(j10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ROakya jG8vLKI() {
        return I1KGSb0S.aXYSYCVY(jwHWK()).getSnapshotObserver();
    }

    public static /* synthetic */ void jU0WYe(DrXCNOo9 drXCNOo9, Function1 function1, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerBlock");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        drXCNOo9.dalcauvV(function1, z10);
    }

    public static /* synthetic */ void jeZdGEk(DrXCNOo9 drXCNOo9, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerParameters");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        drXCNOo9.eexffCIX(z10);
    }

    public static /* synthetic */ long mpAwBV(DrXCNOo9 drXCNOo9, long j10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return drXCNOo9.ygu2r(j10, z10);
    }

    public static /* synthetic */ void vvJ24K(DrXCNOo9 drXCNOo9, fu36n3.N1vNRFSd n1vNRFSd, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rectInParent");
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        drXCNOo9.bxY7oY(n1vNRFSd, z10, z11);
    }

    public final DrXCNOo9 aJzbOa5L(DrXCNOo9 drXCNOo9) {
        EY5bX eY5bXJwHWK = drXCNOo9.jwHWK();
        EY5bX eY5bXJwHWK2 = jwHWK();
        if (eY5bXJwHWK == eY5bXJwHWK2) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8YFlnvGrD = drXCNOo9.yFlnvGrD();
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8YFlnvGrD2 = yFlnvGrD();
            int iEszJ2B0a = Db8eU7XV.eszJ2B0a(2);
            if (!rfq3aa8YFlnvGrD2.wtGiK9b().aaT6EaG()) {
                hery3p.MY3jR.aXYSYCVY("visitLocalAncestors called on an unattached node");
            }
            for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = rfq3aa8YFlnvGrD2.wtGiK9b().rOicYIrx(); rfq3aa8ROicYIrx != null; rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx()) {
                if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0 && rfq3aa8ROicYIrx == rfq3aa8YFlnvGrD) {
                    return drXCNOo9;
                }
            }
            return this;
        }
        while (eY5bXJwHWK.aNB31q() > eY5bXJwHWK2.aNB31q()) {
            eY5bXJwHWK = eY5bXJwHWK.rCZ0V();
            Intrinsics.checkNotNull(eY5bXJwHWK);
        }
        while (eY5bXJwHWK2.aNB31q() > eY5bXJwHWK.aNB31q()) {
            eY5bXJwHWK2 = eY5bXJwHWK2.rCZ0V();
            Intrinsics.checkNotNull(eY5bXJwHWK2);
        }
        while (eY5bXJwHWK != eY5bXJwHWK2) {
            eY5bXJwHWK = eY5bXJwHWK.rCZ0V();
            eY5bXJwHWK2 = eY5bXJwHWK2.rCZ0V();
            if (eY5bXJwHWK == null || eY5bXJwHWK2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (eY5bXJwHWK2 != jwHWK()) {
            if (eY5bXJwHWK != drXCNOo9.jwHWK()) {
                return eY5bXJwHWK.m7KrVcu();
            }
            return drXCNOo9;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public final boolean aVvcBYIN() {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8POWyalWZ = pOWyalWZ(TPlO3.rjljd6i(Db8eU7XV.eszJ2B0a(16)));
        if (rfq3aa8POWyalWZ != null && rfq3aa8POWyalWZ.aaT6EaG()) {
            int iEszJ2B0a = Db8eU7XV.eszJ2B0a(16);
            if (!rfq3aa8POWyalWZ.wtGiK9b().aaT6EaG()) {
                hery3p.MY3jR.aXYSYCVY("visitLocalDescendants called on an unattached node");
            }
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = rfq3aa8POWyalWZ.wtGiK9b();
            if ((rfq3aa8WtGiK9b.zY0gbzI() & iEszJ2B0a) != 0) {
                while (rfq3aa8WtGiK9b != null) {
                    if ((rfq3aa8WtGiK9b.lRish() & iEszJ2B0a) != 0) {
                        ?? DUI84 = rfq3aa8WtGiK9b;
                        ?? aAnYcst = 0;
                        while (DUI84 != 0) {
                            if (DUI84 instanceof Wg91SLQ) {
                                if (((Wg91SLQ) DUI84).vZ7b2()) {
                                    return true;
                                }
                            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                                int i10 = 0;
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                                while (rfq3aa8AJzbOa5L != null) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        aAnYcst = aAnYcst;
                                        if (i10 == 1) {
                                            DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst == 0) {
                                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (DUI84 != 0) {
                                                aAnYcst.eLbhX59K(DUI84);
                                                DUI84 = 0;
                                            }
                                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                    rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                }
                                if (i10 == 1) {
                                }
                            }
                            DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                        }
                    }
                    rfq3aa8WtGiK9b = rfq3aa8WtGiK9b.fxjjp3L();
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public final long aXYSYCVY() {
        return rxiMtKDl();
    }

    public final void ahGz5t(boolean z10) {
        this.ytgMq = z10;
    }

    public final void ahxwvx7(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, PEHS84h pEHS84h) {
        wg91SLQ.jAM6dcNA(new fu36n3.HicDZW(0.5f, 0.5f, fxz8mb.NUIvmoc.dUI84(rxiMtKDl()) - 0.5f, fxz8mb.NUIvmoc.osx7Pl0E(rxiMtKDl()) - 0.5f), pEHS84h);
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long akPTh9t(long j10) {
        if (!oyaOvpOs()) {
            hery3p.MY3jR.aXYSYCVY("LayoutCoordinate operations are only valid when isAttached is true");
        }
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp = androidx.compose.ui.layout.XR9Xco.zDWsfFRp(this);
        return bzHsCEa(jg4Z0Io9ZDWsfFRp, fu36n3.W7Cnq5.rJCQt16(I1KGSb0S.aXYSYCVY(jwHWK()).rjljd6i(j10), androidx.compose.ui.layout.XR9Xco.ivfTYNl(jg4Z0Io9ZDWsfFRp)));
    }

    public final void b1ka9() {
        jwHWK().bzHsCEa().rrOpSI();
    }

    public final fu36n3.HicDZW bJqVw() {
        if (!oyaOvpOs()) {
            return fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
        }
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp = androidx.compose.ui.layout.XR9Xco.zDWsfFRp(this);
        fu36n3.N1vNRFSd n1vNRFSdXh7Miikf = xh7Miikf();
        long jZqwV0 = zqwV0(nuVNgEgU());
        n1vNRFSdXh7Miikf.rjljd6i(-fu36n3.VVpVRy.rjljd6i(jZqwV0));
        n1vNRFSdXh7Miikf.qLLw0g(-fu36n3.VVpVRy.dUI84(jZqwV0));
        n1vNRFSdXh7Miikf.zPJpxWz(k85yoboL() + fu36n3.VVpVRy.rjljd6i(jZqwV0));
        n1vNRFSdXh7Miikf.oZ7qYn(hFmLjv() + fu36n3.VVpVRy.dUI84(jZqwV0));
        DrXCNOo9 drXCNOo9 = this;
        while (drXCNOo9 != jg4Z0Io9ZDWsfFRp) {
            drXCNOo9.bxY7oY(n1vNRFSdXh7Miikf, false, true);
            if (n1vNRFSdXh7Miikf.osx7Pl0E()) {
                return fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
            }
            drXCNOo9 = drXCNOo9.kEFka3;
            Intrinsics.checkNotNull(drXCNOo9);
        }
        return fu36n3.XbU7b.eszJ2B0a(n1vNRFSdXh7Miikf);
    }

    @Override // androidx.compose.ui.layout.CuakH3s9
    public void bYzRfh(long j10, float f10, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        if (!this.ytgMq) {
            mVyDwN(j10, f10, null, rfq3aa8);
            return;
        }
        YcaGN ycaGNLfkSI = lfkSI();
        Intrinsics.checkNotNull(ycaGNLfkSI);
        mVyDwN(ycaGNLfkSI.pYrsb(), f10, null, rfq3aa8);
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public void baBvqf(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9, float[] fArr) {
        DrXCNOo9 drXCNOo9MHsPVeZ1 = mHsPVeZ1(jg4Z0Io9);
        drXCNOo9MHsPVeZ1.b1ka9();
        DrXCNOo9 drXCNOo9AJzbOa5L = aJzbOa5L(drXCNOo9MHsPVeZ1);
        EcP69.oZ7qYn(fArr);
        drXCNOo9MHsPVeZ1.vX83xAS8(drXCNOo9AJzbOa5L, fArr);
        gQqCm(drXCNOo9AJzbOa5L, fArr);
    }

    public final boolean bx8pGa(long j10) {
        if (!fu36n3.GU39Hcg.aXYSYCVY(j10)) {
            return false;
        }
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        return ftRxP0tp == null || !this.gzG2nSGx || ftRxP0tp.dUI84(j10);
    }

    public final void bxY7oY(fu36n3.N1vNRFSd n1vNRFSd, boolean z10, boolean z11) {
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        if (ftRxP0tp != null) {
            if (this.gzG2nSGx) {
                if (z11) {
                    long jNuVNgEgU = nuVNgEgU();
                    float fRjljd6i = fu36n3.VVpVRy.rjljd6i(jNuVNgEgU) / 2.0f;
                    float fDUI84 = fu36n3.VVpVRy.dUI84(jNuVNgEgU) / 2.0f;
                    n1vNRFSd.ivfTYNl(-fRjljd6i, -fDUI84, fxz8mb.NUIvmoc.dUI84(aXYSYCVY()) + fRjljd6i, fxz8mb.NUIvmoc.osx7Pl0E(aXYSYCVY()) + fDUI84);
                } else if (z10) {
                    n1vNRFSd.ivfTYNl(0.0f, 0.0f, fxz8mb.NUIvmoc.dUI84(aXYSYCVY()), fxz8mb.NUIvmoc.osx7Pl0E(aXYSYCVY()));
                }
                if (n1vNRFSd.osx7Pl0E()) {
                    return;
                }
            }
            ftRxP0tp.eLbhX59K(n1vNRFSd, false);
        }
        float fZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(pYrsb());
        n1vNRFSd.rjljd6i(n1vNRFSd.aXYSYCVY() + fZPJpxWz);
        n1vNRFSd.zPJpxWz(n1vNRFSd.eLbhX59K() + fZPJpxWz);
        float fQLLw0g = fxz8mb.SFMiYa.qLLw0g(pYrsb());
        n1vNRFSd.qLLw0g(n1vNRFSd.zDWsfFRp() + fQLLw0g);
        n1vNRFSd.oZ7qYn(n1vNRFSd.eszJ2B0a() + fQLLw0g);
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long bzHsCEa(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9, long j10) {
        return gA0EO(jg4Z0Io9, j10, true);
    }

    public final boolean c8t6q(long j10) {
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(j10);
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(j10);
        return fUTIfLNK0 >= 0.0f && fUYRSwDm >= 0.0f && fUTIfLNK0 < ((float) k85yoboL()) && fUYRSwDm < ((float) hFmLjv());
    }

    public final void cC1u7(boolean z10) {
        this.lw3QOa = z10;
    }

    public final void cSLNcU(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, XbU7b xbU7b, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11) {
        if (rfq3aa8 == null) {
            m9CVKvQy(xbU7b, j10, jmXmcSi, z10, z11);
        } else {
            jmXmcSi.wtGiK9b(rfq3aa8, z11, new GU39Hcg(rfq3aa8, xbU7b, j10, jmXmcSi, z10, z11));
        }
    }

    @Override // androidx.compose.ui.node.VaiTyLF
    public boolean cn2fu() {
        return (this.iAc5tE == null || this.nhkrxQ || !jwHWK().oyaOvpOs()) ? false : true;
    }

    public final void dalcauvV(Function1 function1, boolean z10) {
        PNhZ1c pNhZ1cIQPti;
        if (!(function1 == null || this.jjhZYMmG == null)) {
            hery3p.MY3jR.eszJ2B0a("layerBlock can't be provided when explicitLayer is provided");
        }
        EY5bX eY5bXJwHWK = jwHWK();
        boolean z11 = (!z10 && this.aunfN == function1 && Intrinsics.areEqual(this.lxTJQA, eY5bXJwHWK.ydGaB1bU()) && this.c7YX1WU9 == eY5bXJwHWK.getLayoutDirection()) ? false : true;
        this.lxTJQA = eY5bXJwHWK.ydGaB1bU();
        this.c7YX1WU9 = eY5bXJwHWK.getLayoutDirection();
        if (!eY5bXJwHWK.oyaOvpOs() || function1 == null) {
            this.aunfN = null;
            FtRxP0tp ftRxP0tp = this.iAc5tE;
            if (ftRxP0tp != null) {
                ftRxP0tp.destroy();
                eY5bXJwHWK.ksKCnVS(true);
                this.gWHlGdCk.invoke();
                if (oyaOvpOs() && (pNhZ1cIQPti = eY5bXJwHWK.iQPti()) != null) {
                    pNhZ1cIQPti.mTWLV(eY5bXJwHWK);
                }
            }
            this.iAc5tE = null;
            this.mmRtg = false;
            return;
        }
        this.aunfN = function1;
        if (this.iAc5tE != null) {
            if (z11) {
                jeZdGEk(this, false, 1, null);
                return;
            }
            return;
        }
        FtRxP0tp ftRxP0tpJAM6dcNA = PNhZ1c.jAM6dcNA(I1KGSb0S.aXYSYCVY(eY5bXJwHWK), this.rNBr2J6, this.gWHlGdCk, null, 4, null);
        ftRxP0tpJAM6dcNA.osx7Pl0E(rxiMtKDl());
        ftRxP0tpJAM6dcNA.zPJpxWz(pYrsb());
        this.iAc5tE = ftRxP0tpJAM6dcNA;
        jeZdGEk(this, false, 1, null);
        eY5bXJwHWK.ksKCnVS(true);
        this.gWHlGdCk.invoke();
    }

    public final DrXCNOo9 e6rmnLZn() {
        return this.kEFka3;
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long eImdmIyv(long j10) {
        if (!oyaOvpOs()) {
            hery3p.MY3jR.aXYSYCVY("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return I1KGSb0S.aXYSYCVY(jwHWK()).eImdmIyv(sVizei(j10));
    }

    public final void eeLOeo0r() {
        if (this.iAc5tE != null) {
            if (this.jjhZYMmG != null) {
                this.jjhZYMmG = null;
            }
            jU0WYe(this, null, false, 2, null);
            EY5bX.pCNha(jwHWK(), false, 1, null);
        }
    }

    public final void eexffCIX(boolean z10) {
        PNhZ1c pNhZ1cIQPti;
        if (this.jjhZYMmG != null) {
            return;
        }
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        if (ftRxP0tp == null) {
            if (this.aunfN == null) {
                return;
            }
            hery3p.MY3jR.aXYSYCVY("null layer with a non-null layerBlock");
            return;
        }
        Function1 function1 = this.aunfN;
        if (function1 == null) {
            hery3p.MY3jR.eLbhX59K("updateLayerParameters requires a non-null layerBlock");
            throw new KotlinNothingValueException();
        }
        Xz7dCg xz7dCg = iKLSkMU1;
        xz7dCg.sVizei();
        xz7dCg.hOK23P5(jwHWK().ydGaB1bU());
        xz7dCg.gOqrBax(jwHWK().getLayoutDirection());
        xz7dCg.bzHsCEa(fxz8mb.O5Z56VT6.ivfTYNl(aXYSYCVY()));
        jG8vLKI().rjljd6i(this, kTQyJgB, new Bv3FS(function1));
        RkdvoZ rkdvoZ = this.tsE7SX;
        if (rkdvoZ == null) {
            rkdvoZ = new RkdvoZ();
            this.tsE7SX = rkdvoZ;
        }
        rkdvoZ.eszJ2B0a(xz7dCg);
        ftRxP0tp.oZ7qYn(xz7dCg);
        this.gzG2nSGx = xz7dCg.jAM6dcNA();
        this.unpHX = xz7dCg.osx7Pl0E();
        if (!z10 || (pNhZ1cIQPti = jwHWK().iQPti()) == null) {
            return;
        }
        pNhZ1cIQPti.mTWLV(jwHWK());
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long egsKh(long j10) {
        return I1KGSb0S.aXYSYCVY(jwHWK()).uYRSwDm(sVizei(j10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    public void ewis9(int i10, int i11) {
        DrXCNOo9 drXCNOo9;
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        if (ftRxP0tp != null) {
            ftRxP0tp.osx7Pl0E(fxz8mb.O5Z56VT6.eszJ2B0a(i10, i11));
        } else if (jwHWK().bsO5Vo() && (drXCNOo9 = this.kEFka3) != null) {
            drXCNOo9.sjlceay();
        }
        iQJlO(fxz8mb.O5Z56VT6.eszJ2B0a(i10, i11));
        if (this.aunfN != null) {
            eexffCIX(false);
        }
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(4);
        boolean zRjljd6i = TPlO3.rjljd6i(iEszJ2B0a);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8YFlnvGrD = yFlnvGrD();
        if (zRjljd6i || (rfq3aa8YFlnvGrD = rfq3aa8YFlnvGrD.rOicYIrx()) != null) {
            for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8POWyalWZ = pOWyalWZ(zRjljd6i); rfq3aa8POWyalWZ != null && (rfq3aa8POWyalWZ.zY0gbzI() & iEszJ2B0a) != 0; rfq3aa8POWyalWZ = rfq3aa8POWyalWZ.fxjjp3L()) {
                if ((rfq3aa8POWyalWZ.lRish() & iEszJ2B0a) != 0) {
                    ?? DUI84 = rfq3aa8POWyalWZ;
                    ?? aAnYcst = 0;
                    while (DUI84 != 0) {
                        if (DUI84 instanceof NUIvmoc) {
                            ((NUIvmoc) DUI84).pIeOLUO0();
                        } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                            int i12 = 0;
                            DUI84 = DUI84;
                            aAnYcst = aAnYcst;
                            while (rfq3aa8AJzbOa5L != null) {
                                if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                    i12++;
                                    aAnYcst = aAnYcst;
                                    if (i12 == 1) {
                                        DUI84 = rfq3aa8AJzbOa5L;
                                    } else {
                                        if (aAnYcst == 0) {
                                            aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                        }
                                        if (DUI84 != 0) {
                                            aAnYcst.eLbhX59K(DUI84);
                                            DUI84 = 0;
                                        }
                                        aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                    }
                                }
                                rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                            }
                            if (i12 == 1) {
                            }
                        }
                        DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                    }
                }
                if (rfq3aa8POWyalWZ == rfq3aa8YFlnvGrD) {
                    break;
                }
            }
        }
        PNhZ1c pNhZ1cIQPti = jwHWK().iQPti();
        if (pNhZ1cIQPti != null) {
            pNhZ1cIQPti.mTWLV(jwHWK());
        }
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public fu36n3.HicDZW f4bPf(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9, boolean z10) {
        if (!oyaOvpOs()) {
            hery3p.MY3jR.aXYSYCVY("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!jg4Z0Io9.oyaOvpOs()) {
            hery3p.MY3jR.aXYSYCVY("LayoutCoordinates " + jg4Z0Io9 + " is not attached!");
        }
        DrXCNOo9 drXCNOo9MHsPVeZ1 = mHsPVeZ1(jg4Z0Io9);
        drXCNOo9MHsPVeZ1.b1ka9();
        DrXCNOo9 drXCNOo9AJzbOa5L = aJzbOa5L(drXCNOo9MHsPVeZ1);
        fu36n3.N1vNRFSd n1vNRFSdXh7Miikf = xh7Miikf();
        n1vNRFSdXh7Miikf.rjljd6i(0.0f);
        n1vNRFSdXh7Miikf.qLLw0g(0.0f);
        n1vNRFSdXh7Miikf.zPJpxWz(fxz8mb.NUIvmoc.dUI84(jg4Z0Io9.aXYSYCVY()));
        n1vNRFSdXh7Miikf.oZ7qYn(fxz8mb.NUIvmoc.osx7Pl0E(jg4Z0Io9.aXYSYCVY()));
        DrXCNOo9 drXCNOo9 = drXCNOo9MHsPVeZ1;
        while (drXCNOo9 != drXCNOo9AJzbOa5L) {
            boolean z11 = z10;
            vvJ24K(drXCNOo9, n1vNRFSdXh7Miikf, z11, false, 4, null);
            if (n1vNRFSdXh7Miikf.osx7Pl0E()) {
                return fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
            }
            drXCNOo9 = drXCNOo9.kEFka3;
            Intrinsics.checkNotNull(drXCNOo9);
            z10 = z11;
        }
        uGNMI(drXCNOo9AJzbOa5L, n1vNRFSdXh7Miikf, z10);
        return fu36n3.XbU7b.eszJ2B0a(n1vNRFSdXh7Miikf);
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long gA0EO(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9, long j10, boolean z10) {
        if (jg4Z0Io9 instanceof androidx.compose.ui.layout.Qq2TyU2J) {
            ((androidx.compose.ui.layout.Qq2TyU2J) jg4Z0Io9).eszJ2B0a().b1ka9();
            return fu36n3.W7Cnq5.n84TFkA9(jg4Z0Io9.gA0EO(this, fu36n3.W7Cnq5.n84TFkA9(j10), z10));
        }
        DrXCNOo9 drXCNOo9MHsPVeZ1 = mHsPVeZ1(jg4Z0Io9);
        drXCNOo9MHsPVeZ1.b1ka9();
        DrXCNOo9 drXCNOo9AJzbOa5L = aJzbOa5L(drXCNOo9MHsPVeZ1);
        while (drXCNOo9MHsPVeZ1 != drXCNOo9AJzbOa5L) {
            j10 = drXCNOo9MHsPVeZ1.iu8f9oI(j10, z10);
            drXCNOo9MHsPVeZ1 = drXCNOo9MHsPVeZ1.kEFka3;
            Intrinsics.checkNotNull(drXCNOo9MHsPVeZ1);
        }
        return o8XBpFs(drXCNOo9AJzbOa5L, j10, z10);
    }

    public final void gQqCm(DrXCNOo9 drXCNOo9, float[] fArr) {
        if (Intrinsics.areEqual(drXCNOo9, this)) {
            return;
        }
        DrXCNOo9 drXCNOo10 = this.kEFka3;
        Intrinsics.checkNotNull(drXCNOo10);
        drXCNOo10.gQqCm(drXCNOo9, fArr);
        if (!fxz8mb.SFMiYa.rjljd6i(pYrsb(), fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a())) {
            float[] fArr2 = dUMDR3;
            EcP69.oZ7qYn(fArr2);
            EcP69.rJCQt16(fArr2, -fxz8mb.SFMiYa.zPJpxWz(pYrsb()), -fxz8mb.SFMiYa.qLLw0g(pYrsb()), 0.0f, 4, null);
            EcP69.uYRSwDm(fArr, fArr2);
        }
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        if (ftRxP0tp != null) {
            ftRxP0tp.rjljd6i(fArr);
        }
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return jwHWK().ydGaB1bU().getDensity();
    }

    @Override // androidx.compose.ui.layout.NUIvmoc
    public fxz8mb.AXWzg4r getLayoutDirection() {
        return jwHWK().getLayoutDirection();
    }

    public final void hLnhOuCL(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, XbU7b xbU7b, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11, float f10) {
        if (rfq3aa8 == null) {
            m9CVKvQy(xbU7b, j10, jmXmcSi, z10, z11);
        } else {
            jmXmcSi.fk0tr(rfq3aa8, f10, z11, new HicDZW(rfq3aa8, xbU7b, j10, jmXmcSi, z10, z11, f10));
        }
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return jwHWK().ydGaB1bU().hdY4U1I();
    }

    public long iu8f9oI(long j10, boolean z10) {
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        if (ftRxP0tp != null) {
            j10 = ftRxP0tp.ivfTYNl(j10, false);
        }
        return (z10 || !fxjjp3L()) ? fxz8mb.U080F.eLbhX59K(j10, pYrsb()) : j10;
    }

    public final boolean j7Fl83() {
        return this.mmRtg;
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public QLaNltKD jAMNa31d() {
        return this.qLTwSRg;
    }

    public final void jHZuq(DrXCNOo9 drXCNOo9) {
        this.kEFka3 = drXCNOo9;
    }

    public final void jcL6PiUV(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        if (ftRxP0tp != null) {
            ftRxP0tp.aXYSYCVY(wg91SLQ, rfq3aa8);
            return;
        }
        float fZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(pYrsb());
        float fQLLw0g = fxz8mb.SFMiYa.qLLw0g(pYrsb());
        wg91SLQ.eLbhX59K(fZPJpxWz, fQLLw0g);
        mnnFu(wg91SLQ, rfq3aa8);
        wg91SLQ.eLbhX59K(-fZPJpxWz, -fQLLw0g);
    }

    @Override // androidx.compose.ui.node.QLaNltKD, androidx.compose.ui.node.BgOcqi
    public EY5bX jwHWK() {
        return this.sRtu3PUY;
    }

    @Override // androidx.compose.ui.layout.CuakH3s9
    public void k3b39g5(long j10, float f10, Function1 function1) {
        if (!this.ytgMq) {
            mVyDwN(j10, f10, function1, null);
            return;
        }
        YcaGN ycaGNLfkSI = lfkSI();
        Intrinsics.checkNotNull(ycaGNLfkSI);
        mVyDwN(ycaGNLfkSI.pYrsb(), f10, function1, null);
    }

    public final void kD6QDVn(XbU7b xbU7b, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8RjEcYLh = rjEcYLh(xbU7b.eszJ2B0a());
        if (!bx8pGa(j10)) {
            if (z10) {
                float fOuycaSm = ouycaSm(j10, nuVNgEgU());
                if (Float.isInfinite(fOuycaSm) || Float.isNaN(fOuycaSm) || !jmXmcSi.ceTXybVl(fOuycaSm, false)) {
                    return;
                }
                hLnhOuCL(rfq3aa8RjEcYLh, xbU7b, j10, jmXmcSi, z10, false, fOuycaSm);
                return;
            }
            return;
        }
        if (rfq3aa8RjEcYLh == null) {
            m9CVKvQy(xbU7b, j10, jmXmcSi, z10, z11);
            return;
        }
        if (c8t6q(j10)) {
            cSLNcU(rfq3aa8RjEcYLh, xbU7b, j10, jmXmcSi, z10, z11);
            return;
        }
        float fOuycaSm2 = !z10 ? Float.POSITIVE_INFINITY : ouycaSm(j10, nuVNgEgU());
        if (Float.isInfinite(fOuycaSm2) || Float.isNaN(fOuycaSm2) || !jmXmcSi.ceTXybVl(fOuycaSm2, z11)) {
            uahdTd(rfq3aa8RjEcYLh, xbU7b, j10, jmXmcSi, z10, z11, fOuycaSm2);
        } else {
            hLnhOuCL(rfq3aa8RjEcYLh, xbU7b, j10, jmXmcSi, z10, z11, fOuycaSm2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void l7N8t() {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(128);
        boolean zRjljd6i = TPlO3.rjljd6i(iEszJ2B0a);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8YFlnvGrD = yFlnvGrD();
        if (!zRjljd6i && (rfq3aa8YFlnvGrD = rfq3aa8YFlnvGrD.rOicYIrx()) == null) {
            return;
        }
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8POWyalWZ = pOWyalWZ(zRjljd6i); rfq3aa8POWyalWZ != null && (rfq3aa8POWyalWZ.zY0gbzI() & iEszJ2B0a) != 0; rfq3aa8POWyalWZ = rfq3aa8POWyalWZ.fxjjp3L()) {
            if ((rfq3aa8POWyalWZ.lRish() & iEszJ2B0a) != 0) {
                ?? DUI84 = rfq3aa8POWyalWZ;
                ?? aAnYcst = 0;
                while (DUI84 != 0) {
                    if (DUI84 instanceof IMpOqqn) {
                        ((IMpOqqn) DUI84).ydGaB1bU(this);
                    } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                        int i10 = 0;
                        DUI84 = DUI84;
                        aAnYcst = aAnYcst;
                        while (rfq3aa8AJzbOa5L != null) {
                            if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                i10++;
                                aAnYcst = aAnYcst;
                                if (i10 == 1) {
                                    DUI84 = rfq3aa8AJzbOa5L;
                                } else {
                                    if (aAnYcst == 0) {
                                        aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                    }
                                    if (DUI84 != 0) {
                                        aAnYcst.eLbhX59K(DUI84);
                                        DUI84 = 0;
                                    }
                                    aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                }
                            }
                            rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                            DUI84 = DUI84;
                            aAnYcst = aAnYcst;
                        }
                        if (i10 == 1) {
                        }
                    }
                    DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                }
            }
            if (rfq3aa8POWyalWZ == rfq3aa8YFlnvGrD) {
                return;
            }
        }
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public void lRish() {
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8 = this.jjhZYMmG;
        if (rfq3aa8 != null) {
            bYzRfh(pYrsb(), this.tEbMphw, rfq3aa8);
        } else {
            k3b39g5(pYrsb(), this.tEbMphw, this.aunfN);
        }
    }

    public abstract YcaGN lfkSI();

    public void m9CVKvQy(XbU7b xbU7b, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11) {
        DrXCNOo9 drXCNOo9 = this.qLTwSRg;
        if (drXCNOo9 != null) {
            drXCNOo9.kD6QDVn(xbU7b, mpAwBV(drXCNOo9, j10, false, 2, null), jmXmcSi, z10, z11);
        }
    }

    public final DrXCNOo9 mHsPVeZ1(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        DrXCNOo9 drXCNOo9EszJ2B0a;
        androidx.compose.ui.layout.Qq2TyU2J qq2TyU2J = jg4Z0Io9 instanceof androidx.compose.ui.layout.Qq2TyU2J ? (androidx.compose.ui.layout.Qq2TyU2J) jg4Z0Io9 : null;
        if (qq2TyU2J != null && (drXCNOo9EszJ2B0a = qq2TyU2J.eszJ2B0a()) != null) {
            return drXCNOo9EszJ2B0a;
        }
        Intrinsics.checkNotNull(jg4Z0Io9, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (DrXCNOo9) jg4Z0Io9;
    }

    public final void mVdmkF() {
        dalcauvV(this.aunfN, true);
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        if (ftRxP0tp != null) {
            ftRxP0tp.invalidate();
        }
    }

    public final void mVyDwN(long j10, float f10, Function1 function1, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 != null) {
            if (!(function1 == null)) {
                hery3p.MY3jR.eszJ2B0a("both ways to create layers shouldn't be used together");
            }
            if (this.jjhZYMmG != rfq3aa8) {
                this.jjhZYMmG = null;
                jU0WYe(this, null, false, 2, null);
                this.jjhZYMmG = rfq3aa8;
            }
            if (this.iAc5tE == null) {
                FtRxP0tp ftRxP0tpDUI84 = I1KGSb0S.aXYSYCVY(jwHWK()).dUI84(this.rNBr2J6, this.gWHlGdCk, rfq3aa8);
                ftRxP0tpDUI84.osx7Pl0E(rxiMtKDl());
                ftRxP0tpDUI84.zPJpxWz(j10);
                this.iAc5tE = ftRxP0tpDUI84;
                jwHWK().ksKCnVS(true);
                this.gWHlGdCk.invoke();
            }
        } else {
            if (this.jjhZYMmG != null) {
                this.jjhZYMmG = null;
                jU0WYe(this, null, false, 2, null);
            }
            jU0WYe(this, function1, false, 2, null);
        }
        if (!fxz8mb.SFMiYa.rjljd6i(pYrsb(), j10)) {
            ziEMq(j10);
            jwHWK().bzHsCEa().ceTXybVl().vtWRdB6();
            FtRxP0tp ftRxP0tp = this.iAc5tE;
            if (ftRxP0tp != null) {
                ftRxP0tp.zPJpxWz(j10);
            } else {
                DrXCNOo9 drXCNOo9 = this.kEFka3;
                if (drXCNOo9 != null) {
                    drXCNOo9.sjlceay();
                }
            }
            kHUok5hr(this);
            PNhZ1c pNhZ1cIQPti = jwHWK().iQPti();
            if (pNhZ1cIQPti != null) {
                pNhZ1cIQPti.mTWLV(jwHWK());
            }
        }
        this.tEbMphw = f10;
        if (xaBTL6e()) {
            return;
        }
        tLvuDX9(mdZSo());
    }

    public final boolean mam7B() {
        if (this.iAc5tE != null && this.unpHX <= 0.0f) {
            return true;
        }
        DrXCNOo9 drXCNOo9 = this.kEFka3;
        if (drXCNOo9 != null) {
            return drXCNOo9.mam7B();
        }
        return false;
    }

    public abstract void mbqfW();

    @Override // androidx.compose.ui.node.QLaNltKD
    public androidx.compose.ui.layout.O0DWnU mdZSo() {
        androidx.compose.ui.layout.O0DWnU o0DWnU = this.jac3rpKK;
        if (o0DWnU != null) {
            return o0DWnU;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    public final void mnnFu(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8RjEcYLh = rjEcYLh(Db8eU7XV.eszJ2B0a(4));
        if (rfq3aa8RjEcYLh == null) {
            p9kPGd(wg91SLQ, rfq3aa8);
        } else {
            jwHWK().dhljW().osx7Pl0E(wg91SLQ, fxz8mb.O5Z56VT6.ivfTYNl(aXYSYCVY()), this, rfq3aa8RjEcYLh, rfq3aa8);
        }
    }

    public androidx.compose.ui.node.AAnYcst mtvoSHYx() {
        return jwHWK().bzHsCEa().jAM6dcNA();
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public QLaNltKD n40GqHTQ() {
        return this.kEFka3;
    }

    public final float nMgzJAb() {
        return this.tEbMphw;
    }

    public final long nuVNgEgU() {
        return this.lxTJQA.r5PETn(jwHWK().asrpyB().dUI84());
    }

    public final long o8XBpFs(DrXCNOo9 drXCNOo9, long j10, boolean z10) {
        if (drXCNOo9 == this) {
            return j10;
        }
        DrXCNOo9 drXCNOo10 = this.kEFka3;
        return (drXCNOo10 == null || Intrinsics.areEqual(drXCNOo9, drXCNOo10)) ? ygu2r(j10, z10) : ygu2r(drXCNOo10.o8XBpFs(drXCNOo9, j10, z10), z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // androidx.compose.ui.layout.YcaGN, androidx.compose.ui.layout.Gyx10a
    public Object osx7Pl0E() {
        if (!jwHWK().e13FQ6().jAM6dcNA(Db8eU7XV.eszJ2B0a(64))) {
            return null;
        }
        yFlnvGrD();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8MTWLV = jwHWK().e13FQ6().mTWLV(); rfq3aa8MTWLV != null; rfq3aa8MTWLV = rfq3aa8MTWLV.rOicYIrx()) {
            if ((Db8eU7XV.eszJ2B0a(64) & rfq3aa8MTWLV.lRish()) != 0) {
                int iEszJ2B0a = Db8eU7XV.eszJ2B0a(64);
                ?? aAnYcst = 0;
                ?? DUI84 = rfq3aa8MTWLV;
                while (DUI84 != 0) {
                    if (DUI84 instanceof CPitRVD) {
                        objectRef.element = ((CPitRVD) DUI84).fk0tr(jwHWK().ydGaB1bU(), objectRef.element);
                    } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                        int i10 = 0;
                        DUI84 = DUI84;
                        aAnYcst = aAnYcst;
                        while (rfq3aa8AJzbOa5L != null) {
                            if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                i10++;
                                aAnYcst = aAnYcst;
                                if (i10 == 1) {
                                    DUI84 = rfq3aa8AJzbOa5L;
                                } else {
                                    if (aAnYcst == 0) {
                                        aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                    }
                                    if (DUI84 != 0) {
                                        aAnYcst.eLbhX59K(DUI84);
                                        DUI84 = 0;
                                    }
                                    aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                }
                            }
                            rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                            DUI84 = DUI84;
                            aAnYcst = aAnYcst;
                        }
                        if (i10 == 1) {
                        }
                    }
                    DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                }
            }
        }
        return objectRef.element;
    }

    public final float ouycaSm(long j10, long j11) {
        if (k85yoboL() >= fu36n3.VVpVRy.rjljd6i(j11) && hFmLjv() >= fu36n3.VVpVRy.dUI84(j11)) {
            return Float.POSITIVE_INFINITY;
        }
        long jZqwV0 = zqwV0(j11);
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(jZqwV0);
        float fDUI84 = fu36n3.VVpVRy.dUI84(jZqwV0);
        long jRJf1uA1G = rJf1uA1G(j10);
        if ((fRjljd6i > 0.0f || fDUI84 > 0.0f) && fu36n3.W7Cnq5.uTIfLNK0(jRJf1uA1G) <= fRjljd6i && fu36n3.W7Cnq5.uYRSwDm(jRJf1uA1G) <= fDUI84) {
            return fu36n3.W7Cnq5.q1ORKN(jRJf1uA1G);
        }
        return Float.POSITIVE_INFINITY;
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public boolean oyaOvpOs() {
        return yFlnvGrD().aaT6EaG();
    }

    public abstract void p9kPGd(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8);

    public final androidx.compose.ui.JQAVH.RFQ3AA8 pOWyalWZ(boolean z10) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8YFlnvGrD;
        if (jwHWK().yRhi0ouT() == this) {
            return jwHWK().e13FQ6().qLLw0g();
        }
        if (!z10) {
            DrXCNOo9 drXCNOo9 = this.kEFka3;
            if (drXCNOo9 != null) {
                return drXCNOo9.yFlnvGrD();
            }
            return null;
        }
        DrXCNOo9 drXCNOo10 = this.kEFka3;
        if (drXCNOo10 == null || (rfq3aa8YFlnvGrD = drXCNOo10.yFlnvGrD()) == null) {
            return null;
        }
        return rfq3aa8YFlnvGrD.fxjjp3L();
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public long pYrsb() {
        return this.hPPIn;
    }

    public final void qIyFhFZs(long j10, float f10, Function1 function1, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        mVyDwN(fxz8mb.SFMiYa.uYRSwDm(j10, xAepMXB()), f10, function1, rfq3aa8);
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public void rCZ0V(float[] fArr) {
        PNhZ1c pNhZ1cAXYSYCVY = I1KGSb0S.aXYSYCVY(jwHWK());
        vX83xAS8(mHsPVeZ1(androidx.compose.ui.layout.XR9Xco.zDWsfFRp(this)), fArr);
        pNhZ1cAXYSYCVY.mK94T(fArr);
    }

    public final FtRxP0tp rFPiQv6() {
        return this.iAc5tE;
    }

    public final long rJf1uA1G(long j10) {
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(j10);
        float fMax = Math.max(0.0f, fUTIfLNK0 < 0.0f ? -fUTIfLNK0 : fUTIfLNK0 - k85yoboL());
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(j10);
        return fu36n3.GU39Hcg.eszJ2B0a(fMax, Math.max(0.0f, fUYRSwDm < 0.0f ? -fUYRSwDm : fUYRSwDm - hFmLjv()));
    }

    public final androidx.compose.ui.JQAVH.RFQ3AA8 rjEcYLh(int i10) {
        boolean zRjljd6i = TPlO3.rjljd6i(i10);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8YFlnvGrD = yFlnvGrD();
        if (!zRjljd6i && (rfq3aa8YFlnvGrD = rfq3aa8YFlnvGrD.rOicYIrx()) == null) {
            return null;
        }
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8POWyalWZ = pOWyalWZ(zRjljd6i); rfq3aa8POWyalWZ != null && (rfq3aa8POWyalWZ.zY0gbzI() & i10) != 0; rfq3aa8POWyalWZ = rfq3aa8POWyalWZ.fxjjp3L()) {
            if ((rfq3aa8POWyalWZ.lRish() & i10) != 0) {
                return rfq3aa8POWyalWZ;
            }
            if (rfq3aa8POWyalWZ == rfq3aa8YFlnvGrD) {
                return null;
            }
        }
        return null;
    }

    public final DrXCNOo9 roOlr() {
        return this.qLTwSRg;
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long sVizei(long j10) {
        if (!oyaOvpOs()) {
            hery3p.MY3jR.aXYSYCVY("LayoutCoordinate operations are only valid when isAttached is true");
        }
        b1ka9();
        long jGSaZIdj = j10;
        for (DrXCNOo9 drXCNOo9 = this; drXCNOo9 != null; drXCNOo9 = drXCNOo9.kEFka3) {
            jGSaZIdj = gSaZIdj(drXCNOo9, jGSaZIdj, false, 2, null);
        }
        return jGSaZIdj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r9v7, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
    public final void sgsBv() {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx;
        if (wbdsoq(Db8eU7XV.eszJ2B0a(128))) {
            androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
            Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
            try {
                int iEszJ2B0a = Db8eU7XV.eszJ2B0a(128);
                boolean zRjljd6i = TPlO3.rjljd6i(iEszJ2B0a);
                if (!zRjljd6i) {
                    rfq3aa8ROicYIrx = yFlnvGrD().rOicYIrx();
                    if (rfq3aa8ROicYIrx == null) {
                    }
                    Unit unit = Unit.INSTANCE;
                }
                rfq3aa8ROicYIrx = yFlnvGrD();
                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8POWyalWZ = pOWyalWZ(zRjljd6i); rfq3aa8POWyalWZ != null && (rfq3aa8POWyalWZ.zY0gbzI() & iEszJ2B0a) != 0; rfq3aa8POWyalWZ = rfq3aa8POWyalWZ.fxjjp3L()) {
                    if ((rfq3aa8POWyalWZ.lRish() & iEszJ2B0a) != 0) {
                        ?? aAnYcst = 0;
                        ?? DUI84 = rfq3aa8POWyalWZ;
                        while (DUI84 != 0) {
                            if (DUI84 instanceof IMpOqqn) {
                                ((IMpOqqn) DUI84).hFmLjv(rxiMtKDl());
                            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                                int i10 = 0;
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                                while (rfq3aa8AJzbOa5L != null) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        aAnYcst = aAnYcst;
                                        if (i10 == 1) {
                                            DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst == 0) {
                                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (DUI84 != 0) {
                                                aAnYcst.eLbhX59K(DUI84);
                                                DUI84 = 0;
                                            }
                                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                    rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                }
                                if (i10 == 1) {
                                }
                            }
                            DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                        }
                    }
                    if (rfq3aa8POWyalWZ == rfq3aa8ROicYIrx) {
                        break;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
            } finally {
                mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
            }
        }
    }

    public void sisiEl(androidx.compose.ui.layout.O0DWnU o0DWnU) {
        androidx.compose.ui.layout.O0DWnU o0DWnU2 = this.jac3rpKK;
        if (o0DWnU != o0DWnU2) {
            this.jac3rpKK = o0DWnU;
            if (o0DWnU2 == null || o0DWnU.getWidth() != o0DWnU2.getWidth() || o0DWnU.getHeight() != o0DWnU2.getHeight()) {
                ewis9(o0DWnU.getWidth(), o0DWnU.getHeight());
            }
            Map map = this.egwiL;
            if (((map == null || map.isEmpty()) && o0DWnU.jAM6dcNA().isEmpty()) || Intrinsics.areEqual(o0DWnU.jAM6dcNA(), this.egwiL)) {
                return;
            }
            mtvoSHYx().jAM6dcNA().uTIfLNK0();
            Map linkedHashMap = this.egwiL;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.egwiL = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(o0DWnU.jAM6dcNA());
        }
    }

    public void sjlceay() {
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        if (ftRxP0tp != null) {
            ftRxP0tp.invalidate();
            return;
        }
        DrXCNOo9 drXCNOo9 = this.kEFka3;
        if (drXCNOo9 != null) {
            drXCNOo9.sjlceay();
        }
    }

    public void smw6jwGK() {
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        if (ftRxP0tp != null) {
            ftRxP0tp.invalidate();
        }
    }

    public final void uGNMI(DrXCNOo9 drXCNOo9, fu36n3.N1vNRFSd n1vNRFSd, boolean z10) {
        if (drXCNOo9 == this) {
            return;
        }
        DrXCNOo9 drXCNOo10 = this.kEFka3;
        if (drXCNOo10 != null) {
            drXCNOo10.uGNMI(drXCNOo9, n1vNRFSd, z10);
        }
        ytuWpJ(n1vNRFSd, z10);
    }

    public final void uahdTd(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, XbU7b xbU7b, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11, float f10) {
        if (rfq3aa8 == null) {
            m9CVKvQy(xbU7b, j10, jmXmcSi, z10, z11);
        } else if (xbU7b.aXYSYCVY(rfq3aa8)) {
            jmXmcSi.sgXstV(rfq3aa8, f10, z11, new Lx1jI(rfq3aa8, xbU7b, j10, jmXmcSi, z10, z11, f10));
        } else {
            uahdTd(B7egvu.aXYSYCVY(rfq3aa8, xbU7b.eszJ2B0a(), Db8eU7XV.eszJ2B0a(2)), xbU7b, j10, jmXmcSi, z10, z11, f10);
        }
    }

    public final void um2Aw() {
        this.nhkrxQ = true;
        this.gWHlGdCk.invoke();
        eeLOeo0r();
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public boolean vBYu1() {
        return this.jac3rpKK != null;
    }

    public final void vOPeUOp(DrXCNOo9 drXCNOo9) {
        this.qLTwSRg = drXCNOo9;
    }

    public final void vX83xAS8(DrXCNOo9 drXCNOo9, float[] fArr) {
        DrXCNOo9 drXCNOo10 = this;
        while (!Intrinsics.areEqual(drXCNOo10, drXCNOo9)) {
            FtRxP0tp ftRxP0tp = drXCNOo10.iAc5tE;
            if (ftRxP0tp != null) {
                ftRxP0tp.zDWsfFRp(fArr);
            }
            long jPYrsb = drXCNOo10.pYrsb();
            if (!fxz8mb.SFMiYa.rjljd6i(jPYrsb, fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a())) {
                float[] fArr2 = dUMDR3;
                EcP69.oZ7qYn(fArr2);
                EcP69.rJCQt16(fArr2, fxz8mb.SFMiYa.zPJpxWz(jPYrsb), fxz8mb.SFMiYa.qLLw0g(jPYrsb), 0.0f, 4, null);
                EcP69.uYRSwDm(fArr, fArr2);
            }
            drXCNOo10 = drXCNOo10.kEFka3;
            Intrinsics.checkNotNull(drXCNOo10);
        }
    }

    public final boolean wbdsoq(int i10) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8POWyalWZ = pOWyalWZ(TPlO3.rjljd6i(i10));
        return rfq3aa8POWyalWZ != null && androidx.compose.ui.node.Lx1jI.ivfTYNl(rfq3aa8POWyalWZ, i10);
    }

    public final fu36n3.N1vNRFSd xh7Miikf() {
        fu36n3.N1vNRFSd n1vNRFSd = this.vzUOf;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        fu36n3.N1vNRFSd n1vNRFSd2 = new fu36n3.N1vNRFSd(0.0f, 0.0f, 0.0f, 0.0f);
        this.vzUOf = n1vNRFSd2;
        return n1vNRFSd2;
    }

    public final boolean xtQACAHT() {
        return this.lw3QOa;
    }

    public abstract androidx.compose.ui.JQAVH.RFQ3AA8 yFlnvGrD();

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public final androidx.compose.ui.layout.Jg4Z0Io9 ydGaB1bU() {
        if (!oyaOvpOs()) {
            hery3p.MY3jR.aXYSYCVY("LayoutCoordinate operations are only valid when isAttached is true");
        }
        b1ka9();
        return jwHWK().yRhi0ouT().kEFka3;
    }

    public long ygu2r(long j10, boolean z10) {
        if (z10 || !fxjjp3L()) {
            j10 = fxz8mb.U080F.aXYSYCVY(j10, pYrsb());
        }
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        return ftRxP0tp != null ? ftRxP0tp.ivfTYNl(j10, true) : j10;
    }

    public final void ytuWpJ(fu36n3.N1vNRFSd n1vNRFSd, boolean z10) {
        float fZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(pYrsb());
        n1vNRFSd.rjljd6i(n1vNRFSd.aXYSYCVY() - fZPJpxWz);
        n1vNRFSd.zPJpxWz(n1vNRFSd.eLbhX59K() - fZPJpxWz);
        float fQLLw0g = fxz8mb.SFMiYa.qLLw0g(pYrsb());
        n1vNRFSd.qLLw0g(n1vNRFSd.zDWsfFRp() - fQLLw0g);
        n1vNRFSd.oZ7qYn(n1vNRFSd.eszJ2B0a() - fQLLw0g);
        FtRxP0tp ftRxP0tp = this.iAc5tE;
        if (ftRxP0tp != null) {
            ftRxP0tp.eLbhX59K(n1vNRFSd, true);
            if (this.gzG2nSGx && z10) {
                n1vNRFSd.ivfTYNl(0.0f, 0.0f, fxz8mb.NUIvmoc.dUI84(aXYSYCVY()), fxz8mb.NUIvmoc.osx7Pl0E(aXYSYCVY()));
                n1vNRFSd.osx7Pl0E();
            }
        }
    }

    public final long ywA25jds() {
        return ixFdeR();
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long yxejkub(long j10) {
        if (!oyaOvpOs()) {
            hery3p.MY3jR.aXYSYCVY("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return bzHsCEa(androidx.compose.ui.layout.XR9Xco.zDWsfFRp(this), I1KGSb0S.aXYSYCVY(jwHWK()).yxejkub(j10));
    }

    public void ziEMq(long j10) {
        this.hPPIn = j10;
    }

    public final long zqwV0(long j10) {
        return fu36n3.SFMiYa.eszJ2B0a(Math.max(0.0f, (fu36n3.VVpVRy.rjljd6i(j10) - k85yoboL()) / 2.0f), Math.max(0.0f, (fu36n3.VVpVRy.dUI84(j10) - hFmLjv()) / 2.0f));
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public androidx.compose.ui.layout.Jg4Z0Io9 iH2Sq1o7() {
        return this;
    }
}
