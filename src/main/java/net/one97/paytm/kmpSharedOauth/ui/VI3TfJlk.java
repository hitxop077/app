package net.one97.paytm.kmpSharedOauth.ui;

import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.layout.ANa7XE;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.IvVqPzQ;
import androidx.compose.foundation.layout.PI2oT3rO;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.RNKsLmd;
import androidx.compose.material3.ROakya;
import androidx.compose.material3.VaiTyLF;
import androidx.compose.material3.YcaGN;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.text.ZTkvew3;
import eq7sm.AliKj1I;
import eq7sm.GMtmhHQ;
import eq7sm.ItX6BnZf;
import eq7sm.ZKBAd;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class VI3TfJlk {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public static final AAnYcst njNibPNp = new AAnYcst();

        public final ANa7XE eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(304074218);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(304074218, i10, -1, "net.one97.paytm.kmpSharedOauth.ui.EmailConnectedScreen.<anonymous> (EmailConnectedScreen.kt:65)");
            }
            ANa7XE aNa7XEAXYSYCVY = IvVqPzQ.aXYSYCVY(0, 0, 0, 0, 14, null);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return aNa7XEAXYSYCVY;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ VaiTyLF $sheetState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(VaiTyLF vaiTyLF, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$sheetState = vaiTyLF;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$sheetState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VaiTyLF vaiTyLF = this.$sheetState;
                this.label = 1;
                if (vaiTyLF.eLbhX59K(this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ androidx.compose.ui.JQAVH njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ androidx.compose.ui.JQAVH njNibPNp;
            public final /* synthetic */ Function0 vo5p9AUA;

            public MY3jR(androidx.compose.ui.JQAVH jqavh, Function0 function0) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = function0;
            }

            public static final Unit eLbhX59K(Function0 function0) {
                p167fe.MY3jR mY3jRAXYSYCVY = p167fe.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                if (mY3jRAXYSYCVY != null) {
                    mY3jRAXYSYCVY.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.eLbhX59K(), new ArrayList(), "", "");
                }
                function0.invoke();
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1898214395, i10, -1, "net.one97.paytm.kmpSharedOauth.ui.EmailConnectedScreen.<anonymous>.<anonymous> (EmailConnectedScreen.kt:69)");
                }
                float f10 = 22;
                float f11 = 0;
                float f12 = 24;
                androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.draw.AXWzg4r.aXYSYCVY(PI2oT3rO.aXYSYCVY(Wg91SLQ.eTQUrp(Wg91SLQ.oZ7qYn(this.njNibPNp, 0.0f, 1, null), null, false, 3, null)), fxz8mb.GU39Hcg.qLLw0g(20), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)), false, 0L, 0L, 24, null), r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11))), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), null, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = mY3jR.dUI84();
                androidx.compose.ui.JQAVH jqavh = this.njNibPNp;
                final Function0 function0 = this.vo5p9AUA;
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstDUI84, sFMiYa, 48);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhQ1ORKN);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                float f13 = 16;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(Wg91SLQ.oZ7qYn(jqavh, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f13)), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), BcXKTU.MY3jR.dUI84(BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294310138L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292604130L))}), 0L, 0L, 0, 14, null), null, 0.0f, 6, null);
                UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR.dUI84(), sFMiYa, 48);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhAXYSYCVY);
                Function0 function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                FjjWA4N.eszJ2B0a(Db8eU7XV.uTIfLNK0(jqavh, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(38), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa, 0);
                androidx.compose.ui.graphics.painter.LNd998w lNd998wQLLw0g = org.jetbrains.compose.resources.W7Cnq5.qLLw0g(AliKj1I.yxejkub(ItX6BnZf.eszJ2B0a), sFMiYa, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                O0DWnU.eszJ2B0a(lNd998wQLLw0g, "Tick", Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(72)), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYa, 25008, 104);
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
                GMtmhHQ gMtmhHQ = GMtmhHQ.eszJ2B0a;
                String strEszJ2B0a = p137ee.N1vNRFSd.eszJ2B0a(ZKBAd.n84TFkA9(gMtmhHQ), sFMiYa, 0);
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                int i11 = RNKsLmd.aXYSYCVY;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strEszJ2B0a, Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 7, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(rNKsLmd.eLbhX59K(sFMiYa, i11).oZ7qYn(), 0L, fxz8mb.XR9Xco.rjljd6i(24), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null), sFMiYa, 48, 0, 65532);
                float f14 = 32;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(p137ee.N1vNRFSd.eszJ2B0a(ZKBAd.bsO5Vo(gMtmhHQ), sFMiYa, 0), Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f14), 7, null), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(rNKsLmd.eszJ2B0a(sFMiYa, i11).sMxPLer(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd.eLbhX59K(sFMiYa, i11).eszJ2B0a(), sFMiYa, 48, 0, 65528);
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f14)), sFMiYa, 6);
                sFMiYa.dUI84();
                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(Wg91SLQ.oZ7qYn(jqavh, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f13));
                UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR.qLLw0g(), sFMiYa, 0);
                int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhQLLw0g);
                Function0 function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a3, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR2.dUI84());
                Function2 function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR2.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhUTIfLNK0 = Db8eU7XV.uTIfLNK0(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(52)), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11));
                androidx.compose.material3.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.compose.material3.XbU7b.eszJ2B0a.aXYSYCVY(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4278207129L), 0L, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4290624957L), 0L, sFMiYa, (androidx.compose.material3.XbU7b.yxejkub << 12) | 390, 10);
                r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(40));
                sFMiYa.rJCQt16(2134321230);
                boolean zMTWLV = sFMiYa.mTWLV(function0);
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.Gyx10a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VI3TfJlk.RFQ3AA8.MY3jR.eLbhX59K(function0);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.material3.GU39Hcg.eszJ2B0a((Function0) objSgXstV, jqavhUTIfLNK0, false, w7Cnq5IvfTYNl, n1vNRFSdAXYSYCVY, null, null, null, null, net.one97.paytm.kmpSharedOauth.ui.AAnYcst.eszJ2B0a.eszJ2B0a(), sFMiYa, 805306416, 484);
                sFMiYa.dUI84();
                sFMiYa.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(androidx.compose.ui.JQAVH jqavh, Function0 function0) {
            this.njNibPNp = jqavh;
            this.vo5p9AUA = function0;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.NUIvmoc ModalBottomSheet, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(899425310, i10, -1, "net.one97.paytm.kmpSharedOauth.ui.EmailConnectedScreen.<anonymous> (EmailConnectedScreen.kt:68)");
            }
            O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1898214395, true, new MY3jR(this.njNibPNp, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.NUIvmoc) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0137  */
    /* JADX WARN: Code duplicated, block: B:60:0x0142  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void eLbhX59K(final Function0 onContinueClick, androidx.compose.ui.JQAVH jqavh, final Function0 onDismissRequest, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        androidx.compose.ui.JQAVH jqavh3;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        VaiTyLF vaiTyLFQ1ORKN;
        boolean zMTWLV;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(onContinueClick, "onContinueClick");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-374716863);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(onContinueClick) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(onDismissRequest)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-374716863, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.EmailConnectedScreen (EmailConnectedScreen.kt:51)");
                }
                sFMiYaMK94T.rJCQt16(-2087055527);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.kmpSharedOauth.ui.SFMiYa
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(VI3TfJlk.zDWsfFRp((ROakya) obj));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                vaiTyLFQ1ORKN = YcaGN.q1ORKN(true, (Function1) objSgXstV, sFMiYaMK94T, 54, 0);
                Unit unit = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(-2087054188);
                zMTWLV = sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new MY3jR(vaiTyLFQ1ORKN, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR2 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                YcaGN.eszJ2B0a(onDismissRequest, null, vaiTyLFQ1ORKN, 0.0f, null, mY3jR2.ivfTYNl(), 0L, fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(mY3jR2.eszJ2B0a(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null, AAnYcst.njNibPNp, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(899425310, true, new RFQ3AA8(jqavh3, onContinueClick), sFMiYaMK94T, 54), sFMiYa2, ((i12 >> 6) & 14) | 918749184, 384, 2138);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.U080F
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VI3TfJlk.ivfTYNl(onContinueClick, jqavh4, onDismissRequest, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(onDismissRequest)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i12 & 147) == 146) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-374716863, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.EmailConnectedScreen (EmailConnectedScreen.kt:51)");
            }
            sFMiYaMK94T.rJCQt16(-2087055527);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.kmpSharedOauth.ui.SFMiYa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(VI3TfJlk.zDWsfFRp((ROakya) obj));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            vaiTyLFQ1ORKN = YcaGN.q1ORKN(true, (Function1) objSgXstV, sFMiYaMK94T, 54, 0);
            Unit unit2 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-2087054188);
            zMTWLV = sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new MY3jR(vaiTyLFQ1ORKN, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(vaiTyLFQ1ORKN, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(unit2, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR3 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            YcaGN.eszJ2B0a(onDismissRequest, null, vaiTyLFQ1ORKN, 0.0f, null, mY3jR3.ivfTYNl(), 0L, fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(mY3jR3.eszJ2B0a(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null, AAnYcst.njNibPNp, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(899425310, true, new RFQ3AA8(jqavh3, onContinueClick), sFMiYaMK94T, 54), sFMiYa2, ((i12 >> 6) & 14) | 918749184, 384, 2138);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-374716863, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.EmailConnectedScreen (EmailConnectedScreen.kt:51)");
            }
            sFMiYaMK94T.rJCQt16(-2087055527);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.kmpSharedOauth.ui.SFMiYa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(VI3TfJlk.zDWsfFRp((ROakya) obj));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            vaiTyLFQ1ORKN = YcaGN.q1ORKN(true, (Function1) objSgXstV, sFMiYaMK94T, 54, 0);
            Unit unit3 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-2087054188);
            zMTWLV = sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new MY3jR(vaiTyLFQ1ORKN, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(vaiTyLFQ1ORKN, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(unit3, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR4 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            YcaGN.eszJ2B0a(onDismissRequest, null, vaiTyLFQ1ORKN, 0.0f, null, mY3jR4.ivfTYNl(), 0L, fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(mY3jR4.eszJ2B0a(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null, AAnYcst.njNibPNp, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(899425310, true, new RFQ3AA8(jqavh3, onContinueClick), sFMiYaMK94T, 54), sFMiYa2, ((i12 >> 6) & 14) | 918749184, 384, 2138);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.U080F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VI3TfJlk.ivfTYNl(onContinueClick, jqavh4, onDismissRequest, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(Function0 function0, androidx.compose.ui.JQAVH jqavh, Function0 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(function0, jqavh, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final boolean zDWsfFRp(ROakya it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }
}
