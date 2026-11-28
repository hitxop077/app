package net.one97.paytm.kmpSharedOauth.ui;

import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.layout.ANa7XE;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.IvVqPzQ;
import androidx.compose.foundation.layout.PI2oT3rO;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.RNKsLmd;
import androidx.compose.material3.ROakya;
import androidx.compose.material3.VaiTyLF;
import androidx.compose.material3.YcaGN;
import androidx.compose.material3.ZQB7k;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.AliKj1I;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.text.ZTkvew3;
import com.paytm.network.utils.RedirectTrail;
import eq7sm.GMtmhHQ;
import eq7sm.ItX6BnZf;
import eq7sm.ZKBAd;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scannpay.BR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ Function0 gmzPK;
        public final /* synthetic */ Function0 njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;
        public final /* synthetic */ boolean xINpNt2d;
        public final /* synthetic */ QwG7ExJ zYD7SXW6;

        /* JADX INFO: renamed from: net.one97.paytm.kmpSharedOauth.ui.Lx1jI$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1637AAnYcst implements Function2 {
            public static final C1637AAnYcst njNibPNp = new C1637AAnYcst();

            public final ANa7XE eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                sFMiYa.rJCQt16(1504182711);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1504182711, i10, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen.<anonymous>.<anonymous> (ConnectEmailScreen.kt:133)");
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
            public final /* synthetic */ String fdmP9GD;
            public final /* synthetic */ Function0 gmzPK;
            public final /* synthetic */ Function0 njNibPNp;
            public final /* synthetic */ Function0 vo5p9AUA;
            public final /* synthetic */ boolean xINpNt2d;
            public final /* synthetic */ QwG7ExJ zYD7SXW6;

            public RFQ3AA8(Function0 function0, Function0 function1, Function0 function2, QwG7ExJ qwG7ExJ, boolean z10, String str) {
                this.njNibPNp = function0;
                this.vo5p9AUA = function1;
                this.gmzPK = function2;
                this.zYD7SXW6 = qwG7ExJ;
                this.xINpNt2d = z10;
                this.fdmP9GD = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit eLbhX59K(Function0 function0) {
                function0.invoke();
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.foundation.layout.NUIvmoc ModalBottomSheet, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2128318723, i10, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen.<anonymous>.<anonymous> (ConnectEmailScreen.kt:136)");
                }
                Function0 function0 = this.njNibPNp;
                sFMiYa.rJCQt16(1043782829);
                boolean zMTWLV = sFMiYa.mTWLV(this.vo5p9AUA);
                final Function0 function1 = this.vo5p9AUA;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.VVpVRy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Lx1jI.AAnYcst.RFQ3AA8.eLbhX59K(function1);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                Lx1jI.rjljd6i(function0, (Function0) objSgXstV, this.gmzPK, (net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR) this.zYD7SXW6.getValue(), this.xINpNt2d, this.fdmP9GD, null, sFMiYa, 0, 64);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                aXYSYCVY((androidx.compose.foundation.layout.NUIvmoc) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(Function0 function0, Function0 function1, Function0 function2, QwG7ExJ qwG7ExJ, boolean z10, String str) {
            this.njNibPNp = function0;
            this.vo5p9AUA = function1;
            this.gmzPK = function2;
            this.zYD7SXW6 = qwG7ExJ;
            this.xINpNt2d = z10;
            this.fdmP9GD = str;
        }

        public static final boolean eLbhX59K(ROakya it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return true;
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(378228608, i10, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen.<anonymous> (ConnectEmailScreen.kt:118)");
            }
            sFMiYa.rJCQt16(-2103856899);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.kmpSharedOauth.ui.Bv3FS
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(Lx1jI.AAnYcst.eLbhX59K((ROakya) obj));
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            VaiTyLF vaiTyLFQ1ORKN = YcaGN.q1ORKN(true, (Function1) objSgXstV, sFMiYa, 54, 0);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                Object aliKj1I = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa));
                sFMiYa.z3luKc(aliKj1I);
                objSgXstV2 = aliKj1I;
            }
            ((AliKj1I) objSgXstV2).eszJ2B0a();
            Unit unit = Unit.INSTANCE;
            sFMiYa.rJCQt16(-2103853440);
            boolean zMTWLV = sFMiYa.mTWLV(vaiTyLFQ1ORKN);
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new MY3jR(vaiTyLFQ1ORKN, null);
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            CWlPQz9u.dUI84(unit, (Function2) objSgXstV3, sFMiYa, 6);
            androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR2 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
            long jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(mY3jR2.eszJ2B0a(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
            long jIvfTYNl = mY3jR2.ivfTYNl();
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
            Function0 function0 = this.njNibPNp;
            YcaGN.eszJ2B0a(function0, null, vaiTyLFQ1ORKN, 0.0f, null, jIvfTYNl, 0L, fQLLw0g, jUTIfLNK0, null, C1637AAnYcst.njNibPNp, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2128318723, true, new RFQ3AA8(function0, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD), sFMiYa, 54), sFMiYa, 918749184, 384, 2138);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR njNibPNp;

        public MY3jR(net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        public final void eszJ2B0a(CPitRVD Button, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1611579735, i10, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailContent.<anonymous>.<anonymous>.<anonymous> (ConnectEmailScreen.kt:473)");
            }
            if (this.njNibPNp.zDWsfFRp()) {
                sFMiYa.rJCQt16(1074903668);
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYa, 6);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOZ7qYn);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                ZQB7k.aXYSYCVY(Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(20)), RNKsLmd.eszJ2B0a.eszJ2B0a(sFMiYa, RNKsLmd.aXYSYCVY).rtsRj(), fxz8mb.GU39Hcg.qLLw0g(2), 0L, 0, sFMiYa, 390, 24);
                sFMiYa.dUI84();
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(1075372357);
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null);
                net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR mY3jR4 = this.njNibPNp;
                UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY, interfaceC0503RFQ3AA8Rjljd6i, sFMiYa, 54);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOZ7qYn2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                O0DWnU.eszJ2B0a(org.jetbrains.compose.resources.W7Cnq5.qLLw0g(eq7sm.AliKj1I.oyaOvpOs(ItX6BnZf.eszJ2B0a), sFMiYa, 0), "Google icon", Db8eU7XV.uYRSwDm(Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(21)), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 11, null), null, null, 0.0f, null, sFMiYa, 432, 120);
                sFMiYa.rJCQt16(78846568);
                String strEszJ2B0a = mY3jR4.zDWsfFRp() ? "Please wait..." : p137ee.N1vNRFSd.eszJ2B0a(ZKBAd.oyaOvpOs(GMtmhHQ.eszJ2B0a), sFMiYa, 0);
                sFMiYa.uYRSwDm();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strEszJ2B0a, null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), 0L, null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, RNKsLmd.eszJ2B0a.eLbhX59K(sFMiYa, RNKsLmd.aXYSYCVY).eszJ2B0a(), sFMiYa, 196992, 0, 65498);
                sFMiYa.dUI84();
                sFMiYa.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((CPitRVD) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit jAM6dcNA(boolean z10, Function0 function0, Function0 function1, Function0 function2, androidx.compose.ui.JQAVH jqavh, net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        yxejkub(z10, function0, function1, function2, jqavh, aAnYcst, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit mTWLV() {
        return Unit.INSTANCE;
    }

    public static final Unit n84TFkA9(String str, String str2, org.jetbrains.compose.resources.N1vNRFSd n1vNRFSd, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        oyaOvpOs(str, str2, n1vNRFSd, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:107:0x035c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0366  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0114  */
    /* JADX WARN: Code duplicated, block: B:68:0x0122  */
    /* JADX WARN: Code duplicated, block: B:71:0x0160  */
    /* JADX WARN: Code duplicated, block: B:74:0x016c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0170  */
    /* JADX WARN: Code duplicated, block: B:78:0x018f  */
    /* JADX WARN: Code duplicated, block: B:80:0x019d  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:90:0x020f  */
    /* JADX WARN: Code duplicated, block: B:92:0x021d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0291  */
    /* JADX WARN: Code duplicated, block: B:98:0x029d  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a1  */
    public static final void oyaOvpOs(final String str, final String str2, final org.jetbrains.compose.resources.N1vNRFSd n1vNRFSd, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        androidx.compose.ui.JQAVH jqavh2;
        int i15;
        androidx.compose.ui.JQAVH jqavh3;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1486239451);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) == 0) {
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.mTWLV(n1vNRFSd)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            i14 = i11 & 8;
            if (i14 != 0) {
                if ((i10 & 3072) == 0) {
                    jqavh2 = jqavh;
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i15;
                }
                if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1486239451, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.HowItWorksItem (ConnectEmailScreen.kt:528)");
                    }
                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(0));
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI84 = n1vNRFSd2.dUI84();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI84, mY3jR.rjljd6i(), sFMiYaMK94T, 54);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null);
                    UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
                    function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                    function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(24));
                    UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.ivfTYNl(), false);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhJAM6dcNA);
                    function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR2.dUI84());
                    function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    int i16 = i12;
                    O0DWnU.eszJ2B0a(org.jetbrains.compose.resources.W7Cnq5.qLLw0g(n1vNRFSd, sFMiYaMK94T, (i12 >> 6) & 14), "mail", null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 24624, 108);
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhZPJpxWz = Db8eU7XV.zPJpxWz(Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(13));
                    UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
                    function0EszJ2B0a4 = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR2.dUI84());
                    function2AXYSYCVY4 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR2.osx7Pl0E());
                    RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                    int i17 = RNKsLmd.aXYSYCVY;
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eszJ2B0a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd.eLbhX59K(sFMiYaMK94T, i17).uYRSwDm(), sFMiYa2, (i16 & 14) | 384, 0, 65530);
                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa2, 6);
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, null, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282532418L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd.eLbhX59K(sFMiYa2, i17).aXYSYCVY(), sFMiYa2, ((i16 >> 3) & 14) | 384, 0, 65530);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh4 = jqavh2;
                    sFMiYa2 = sFMiYaMK94T;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.JQAVH
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Lx1jI.n84TFkA9(str, str2, n1vNRFSd, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            jqavh2 = jqavh;
            if ((i12 & 1171) == 1170) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1486239451, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.HowItWorksItem (ConnectEmailScreen.kt:528)");
                }
                androidx.compose.ui.JQAVH jqavhQLLw0g2 = Db8eU7XV.qLLw0g(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(0));
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI85 = n1vNRFSd3.dUI84();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI85, mY3jR4.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
                BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null);
                UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a3, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR5.dUI84());
                function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(24));
                UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.ivfTYNl(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhJAM6dcNA2);
                function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp7, mY3jR5.dUI84());
                function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E7, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                int i18 = i12;
                O0DWnU.eszJ2B0a(org.jetbrains.compose.resources.W7Cnq5.qLLw0g(n1vNRFSd, sFMiYaMK94T, (i12 >> 6) & 14), "mail", null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 24624, 108);
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhZPJpxWz2 = Db8eU7XV.zPJpxWz(Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(13));
                UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz2);
                function0EszJ2B0a4 = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a4, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp8, mY3jR5.dUI84());
                function2AXYSYCVY4 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E8, mY3jR5.osx7Pl0E());
                RNKsLmd rNKsLmd2 = RNKsLmd.eszJ2B0a;
                int i19 = RNKsLmd.aXYSYCVY;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eszJ2B0a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd2.eLbhX59K(sFMiYaMK94T, i19).uYRSwDm(), sFMiYa2, (i18 & 14) | 384, 0, 65530);
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa2, 6);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, null, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282532418L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd2.eLbhX59K(sFMiYa2, i19).aXYSYCVY(), sFMiYa2, ((i18 >> 3) & 14) | 384, 0, 65530);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1486239451, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.HowItWorksItem (ConnectEmailScreen.kt:528)");
                }
                androidx.compose.ui.JQAVH jqavhQLLw0g3 = Db8eU7XV.qLLw0g(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(0));
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI86 = n1vNRFSd4.dUI84();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI86, mY3jR7.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR8.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR8.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR8.dUI84());
                function2AXYSYCVY = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR8.osx7Pl0E());
                BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null);
                UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd4.oZ7qYn(), mY3jR7.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
                function0EszJ2B0a2 = mY3jR8.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a5, mY3jR8.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR8.dUI84());
                function2AXYSYCVY2 = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR8.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR9 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = Wg91SLQ.jAM6dcNA(mY3jR9, fxz8mb.GU39Hcg.qLLw0g(24));
                UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR7.ivfTYNl(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhJAM6dcNA3);
                function0EszJ2B0a3 = mY3jR8.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn3, mY3jR8.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp11, mY3jR8.dUI84());
                function2AXYSYCVY3 = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E11, mY3jR8.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                int i110 = i12;
                O0DWnU.eszJ2B0a(org.jetbrains.compose.resources.W7Cnq5.qLLw0g(n1vNRFSd, sFMiYaMK94T, (i12 >> 6) & 14), "mail", null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 24624, 108);
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhZPJpxWz3 = Db8eU7XV.zPJpxWz(Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(13));
                UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd4.oZ7qYn(), mY3jR7.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz3);
                function0EszJ2B0a4 = mY3jR8.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a6, mY3jR8.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp12, mY3jR8.dUI84());
                function2AXYSYCVY4 = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E12, mY3jR8.osx7Pl0E());
                RNKsLmd rNKsLmd3 = RNKsLmd.eszJ2B0a;
                int i111 = RNKsLmd.aXYSYCVY;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eszJ2B0a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd3.eLbhX59K(sFMiYaMK94T, i111).uYRSwDm(), sFMiYa2, (i110 & 14) | 384, 0, 65530);
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR9, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa2, 6);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, null, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282532418L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd3.eLbhX59K(sFMiYa2, i111).aXYSYCVY(), sFMiYa2, ((i110 >> 3) & 14) | 384, 0, 65530);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.JQAVH
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Lx1jI.n84TFkA9(str, str2, n1vNRFSd, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.mTWLV(n1vNRFSd)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        i14 = i11 & 8;
        if (i14 != 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i15;
            }
            if ((i12 & 1171) == 1170) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1486239451, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.HowItWorksItem (ConnectEmailScreen.kt:528)");
                }
                androidx.compose.ui.JQAVH jqavhQLLw0g4 = Db8eU7XV.qLLw0g(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(0));
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI87 = n1vNRFSd5.dUI84();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR10 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI87, mY3jR10.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY4, mY3jR11.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR11.dUI84());
                function2AXYSYCVY = mY3jR11.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR11.osx7Pl0E());
                BcXKTU bcXKTU4 = BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null);
                UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd5.oZ7qYn(), mY3jR10.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
                function0EszJ2B0a2 = mY3jR11.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a7, mY3jR11.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR11.dUI84());
                function2AXYSYCVY2 = mY3jR11.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR11.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR12 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA4 = Wg91SLQ.jAM6dcNA(mY3jR12, fxz8mb.GU39Hcg.qLLw0g(24));
                UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR10.ivfTYNl(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhJAM6dcNA4);
                function0EszJ2B0a3 = mY3jR11.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn4, mY3jR11.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp15, mY3jR11.dUI84());
                function2AXYSYCVY3 = mY3jR11.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E15, mY3jR11.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                int i112 = i12;
                O0DWnU.eszJ2B0a(org.jetbrains.compose.resources.W7Cnq5.qLLw0g(n1vNRFSd, sFMiYaMK94T, (i12 >> 6) & 14), "mail", null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 24624, 108);
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhZPJpxWz4 = Db8eU7XV.zPJpxWz(Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(13));
                UvR31Td uvR31TdEszJ2B0a8 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd5.oZ7qYn(), mY3jR10.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz4);
                function0EszJ2B0a4 = mY3jR11.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a8, mY3jR11.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp16, mY3jR11.dUI84());
                function2AXYSYCVY4 = mY3jR11.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E16, mY3jR11.osx7Pl0E());
                RNKsLmd rNKsLmd4 = RNKsLmd.eszJ2B0a;
                int i113 = RNKsLmd.aXYSYCVY;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eszJ2B0a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd4.eLbhX59K(sFMiYaMK94T, i113).uYRSwDm(), sFMiYa2, (i112 & 14) | 384, 0, 65530);
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR12, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa2, 6);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, null, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282532418L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd4.eLbhX59K(sFMiYa2, i113).aXYSYCVY(), sFMiYa2, ((i112 >> 3) & 14) | 384, 0, 65530);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1486239451, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.HowItWorksItem (ConnectEmailScreen.kt:528)");
                }
                androidx.compose.ui.JQAVH jqavhQLLw0g5 = Db8eU7XV.qLLw0g(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(0));
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI88 = n1vNRFSd6.dUI84();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR13 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI88, mY3jR13.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g5);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR14.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY5, mY3jR14.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp17, mY3jR14.dUI84());
                function2AXYSYCVY = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E17, mY3jR14.osx7Pl0E());
                BcXKTU bcXKTU5 = BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null);
                UvR31Td uvR31TdEszJ2B0a9 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd6.oZ7qYn(), mY3jR13.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
                function0EszJ2B0a2 = mY3jR14.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a9, mY3jR14.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp18, mY3jR14.dUI84());
                function2AXYSYCVY2 = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E18, mY3jR14.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR15 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA5 = Wg91SLQ.jAM6dcNA(mY3jR15, fxz8mb.GU39Hcg.qLLw0g(24));
                UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR13.ivfTYNl(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhJAM6dcNA5);
                function0EszJ2B0a3 = mY3jR14.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn5, mY3jR14.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp19, mY3jR14.dUI84());
                function2AXYSYCVY3 = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E19, mY3jR14.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                int i114 = i12;
                O0DWnU.eszJ2B0a(org.jetbrains.compose.resources.W7Cnq5.qLLw0g(n1vNRFSd, sFMiYaMK94T, (i12 >> 6) & 14), "mail", null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 24624, 108);
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhZPJpxWz5 = Db8eU7XV.zPJpxWz(Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(13));
                UvR31Td uvR31TdEszJ2B0a10 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd6.oZ7qYn(), mY3jR13.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz5);
                function0EszJ2B0a4 = mY3jR14.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a10, mY3jR14.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp110, mY3jR14.dUI84());
                function2AXYSYCVY4 = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E110, mY3jR14.osx7Pl0E());
                RNKsLmd rNKsLmd5 = RNKsLmd.eszJ2B0a;
                int i115 = RNKsLmd.aXYSYCVY;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eszJ2B0a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd5.eLbhX59K(sFMiYaMK94T, i115).uYRSwDm(), sFMiYa2, (i114 & 14) | 384, 0, 65530);
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR15, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa2, 6);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, null, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282532418L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd5.eLbhX59K(sFMiYa2, i115).aXYSYCVY(), sFMiYa2, ((i114 >> 3) & 14) | 384, 0, 65530);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.JQAVH
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Lx1jI.n84TFkA9(str, str2, n1vNRFSd, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        if ((i12 & 1171) == 1170) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1486239451, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.HowItWorksItem (ConnectEmailScreen.kt:528)");
            }
            androidx.compose.ui.JQAVH jqavhQLLw0g6 = Db8eU7XV.qLLw0g(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(0));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI89 = n1vNRFSd7.dUI84();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR16 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI89, mY3jR16.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR17 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR17.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY6, mY3jR17.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111, mY3jR17.dUI84());
            function2AXYSYCVY = mY3jR17.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111, mY3jR17.osx7Pl0E());
            BcXKTU bcXKTU6 = BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null);
            UvR31Td uvR31TdEszJ2B0a11 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd7.oZ7qYn(), mY3jR16.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp112 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp6);
            function0EszJ2B0a2 = mY3jR17.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a11, mY3jR17.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp112, mY3jR17.dUI84());
            function2AXYSYCVY2 = mY3jR17.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E112, mY3jR17.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR18 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA6 = Wg91SLQ.jAM6dcNA(mY3jR18, fxz8mb.GU39Hcg.qLLw0g(24));
            UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR16.ivfTYNl(), false);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp113 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhJAM6dcNA6);
            function0EszJ2B0a3 = mY3jR17.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn6, mY3jR17.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp113, mY3jR17.dUI84());
            function2AXYSYCVY3 = mY3jR17.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E113, mY3jR17.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            int i116 = i12;
            O0DWnU.eszJ2B0a(org.jetbrains.compose.resources.W7Cnq5.qLLw0g(n1vNRFSd, sFMiYaMK94T, (i12 >> 6) & 14), "mail", null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 24624, 108);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhZPJpxWz6 = Db8eU7XV.zPJpxWz(Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(13));
            UvR31Td uvR31TdEszJ2B0a12 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd7.oZ7qYn(), mY3jR16.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp114 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz6);
            function0EszJ2B0a4 = mY3jR17.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a12, mY3jR17.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp114, mY3jR17.dUI84());
            function2AXYSYCVY4 = mY3jR17.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E114, mY3jR17.osx7Pl0E());
            RNKsLmd rNKsLmd6 = RNKsLmd.eszJ2B0a;
            int i117 = RNKsLmd.aXYSYCVY;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eszJ2B0a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd6.eLbhX59K(sFMiYaMK94T, i117).uYRSwDm(), sFMiYa2, (i116 & 14) | 384, 0, 65530);
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR18, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa2, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, null, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282532418L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd6.eLbhX59K(sFMiYa2, i117).aXYSYCVY(), sFMiYa2, ((i116 >> 3) & 14) | 384, 0, 65530);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1486239451, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.HowItWorksItem (ConnectEmailScreen.kt:528)");
            }
            androidx.compose.ui.JQAVH jqavhQLLw0g7 = Db8eU7XV.qLLw0g(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(0));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd8 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI810 = n1vNRFSd8.dUI84();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR19 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY7 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI810, mY3jR19.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp115 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR110 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR110.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY7, mY3jR110.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp115, mY3jR110.dUI84());
            function2AXYSYCVY = mY3jR110.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E115, mY3jR110.osx7Pl0E());
            BcXKTU bcXKTU7 = BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null);
            UvR31Td uvR31TdEszJ2B0a13 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd8.oZ7qYn(), mY3jR19.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp116 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp7);
            function0EszJ2B0a2 = mY3jR110.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a13, mY3jR110.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp116, mY3jR110.dUI84());
            function2AXYSYCVY2 = mY3jR110.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E116, mY3jR110.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR111 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA7 = Wg91SLQ.jAM6dcNA(mY3jR111, fxz8mb.GU39Hcg.qLLw0g(24));
            UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR19.ivfTYNl(), false);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp117 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhJAM6dcNA7);
            function0EszJ2B0a3 = mY3jR110.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn7, mY3jR110.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp117, mY3jR110.dUI84());
            function2AXYSYCVY3 = mY3jR110.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E117, mY3jR110.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            int i118 = i12;
            O0DWnU.eszJ2B0a(org.jetbrains.compose.resources.W7Cnq5.qLLw0g(n1vNRFSd, sFMiYaMK94T, (i12 >> 6) & 14), "mail", null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 24624, 108);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhZPJpxWz7 = Db8eU7XV.zPJpxWz(Wg91SLQ.zDWsfFRp(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(13));
            UvR31Td uvR31TdEszJ2B0a14 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd8.oZ7qYn(), mY3jR19.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp118 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz7);
            function0EszJ2B0a4 = mY3jR110.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a14, mY3jR110.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp118, mY3jR110.dUI84());
            function2AXYSYCVY4 = mY3jR110.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E118, mY3jR110.osx7Pl0E());
            RNKsLmd rNKsLmd7 = RNKsLmd.eszJ2B0a;
            int i119 = RNKsLmd.aXYSYCVY;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eszJ2B0a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd7.eLbhX59K(sFMiYaMK94T, i119).uYRSwDm(), sFMiYa2, (i118 & 14) | 384, 0, 65530);
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR111, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa2, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, null, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282532418L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd7.eLbhX59K(sFMiYa2, i119).aXYSYCVY(), sFMiYa2, ((i118 >> 3) & 14) | 384, 0, 65530);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.JQAVH
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Lx1jI.n84TFkA9(str, str2, n1vNRFSd, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        qLLw0g(fjjWA4N, z10);
        return Unit.INSTANCE;
    }

    public static final void qLLw0g(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit rJCQt16() {
        return Unit.INSTANCE;
    }

    public static final void rjljd6i(final Function0 function0, final Function0 function1, final Function0 function2, net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR mY3jR, final boolean z10, final String str, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        Function0 function3;
        int i12;
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        float f10;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        int i14;
        org.jetbrains.compose.resources.RkdvoZ rkdvoZJAM6dcNA;
        int i15;
        org.jetbrains.compose.resources.RkdvoZ rkdvoZRJCQt16;
        int i16;
        float f11;
        int i17;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR mY3jR2;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1352492294);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function3 = function0;
        } else if ((i10 & 6) == 0) {
            function3 = function0;
            i12 = i10 | (sFMiYaMK94T.aNB31q(function3) ? 4 : 2);
        } else {
            function3 = function0;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function1) ? 32 : 16;
        }
        int i18 = i12;
        if ((i11 & 4) != 0) {
            i18 |= 384;
            i13 = 32;
        } else {
            i13 = 32;
            if ((i10 & 384) == 0) {
                i18 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i18 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i18 |= sFMiYaMK94T.mTWLV(mY3jR) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i18 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i18 |= sFMiYaMK94T.rtsRj(z10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i18 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i18 |= sFMiYaMK94T.mTWLV(str) ? 131072 : 65536;
        }
        int i19 = i11 & 64;
        if (i19 != 0) {
            i18 |= 1572864;
            jqavh2 = jqavh;
        } else {
            jqavh2 = jqavh;
            if ((i10 & 1572864) == 0) {
                i18 |= sFMiYaMK94T.mTWLV(jqavh2) ? 1048576 : 524288;
            }
        }
        if ((i18 & 599187) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            mY3jR2 = mY3jR;
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i19 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1352492294, i18, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailContent (ConnectEmailScreen.kt:159)");
            }
            sFMiYaMK94T.rJCQt16(1703346672);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            boolean z11 = (!z10 || str == null || StringsKt.isBlank(str)) ? false : true;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = PI2oT3rO.aXYSYCVY(PI2oT3rO.zDWsfFRp(Wg91SLQ.eTQUrp(Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), null, false, 3, null)));
            float f12 = 20;
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f12);
            float f13 = 22;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY2 = androidx.compose.ui.draw.AXWzg4r.aXYSYCVY(jqavhAXYSYCVY, fQLLw0g, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13)), false, 0L, 0L, 24, null);
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f13);
            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(f13);
            float f14 = 0;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhAXYSYCVY2, r11p5ikb.GU39Hcg.osx7Pl0E(fQLLw0g2, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(f14)));
            androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR3 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
            float f15 = 16;
            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhEszJ2B0a, mY3jR3.dUI84(), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(f15));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.ui.JQAVH jqavh5 = jqavh4;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
            Function2 function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(androidx.compose.foundation.VaiTyLF.osx7Pl0E(mY3jR6, androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null), 0.0f, 1, null), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(BR.viewModel), 7, null);
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = mY3jR4.dUI84();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstDUI84, sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
            Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null);
            UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.eLbhX59K(), mY3jR4.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
            Function0 function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            float f16 = 24;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f16)), r11p5ikb.GU39Hcg.oZ7qYn()), false, null, null, function3, 7, null);
            UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.ivfTYNl(), false);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
            Function0 function0EszJ2B0a4 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wQLLw0g = org.jetbrains.compose.resources.W7Cnq5.qLLw0g(eq7sm.AliKj1I.uYRSwDm(itX6BnZf), sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f12));
            androidx.compose.ui.layout.Lx1jI.MY3jR mY3jR7 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a;
            boolean z12 = z11;
            int i20 = i18;
            O0DWnU.eszJ2B0a(lNd998wQLLw0g, "Close", jqavhJAM6dcNA, null, mY3jR7.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 25008, 104);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f15)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), mY3jR3.dUI84(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13)));
            float f17 = 1;
            float fQLLw0g4 = fxz8mb.GU39Hcg.qLLw0g(f17);
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            int i21 = RNKsLmd.aXYSYCVY;
            float f18 = 8;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = Db8eU7XV.zPJpxWz(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhELbhX59K, fQLLw0g4, rNKsLmd.eszJ2B0a(sFMiYaMK94T, i21).mTWLV(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), fxz8mb.GU39Hcg.qLLw0g(f18));
            UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
            Function0 function0EszJ2B0a5 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
            Function2 function2AXYSYCVY5 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), rNKsLmd.eszJ2B0a(sFMiYaMK94T, i21).mTWLV(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13)));
            float f19 = 6;
            androidx.compose.ui.JQAVH jqavhZPJpxWz2 = Db8eU7XV.zPJpxWz(jqavhELbhX59K2, fxz8mb.GU39Hcg.qLLw0g(f19));
            UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz2);
            Function0 function0EszJ2B0a6 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a6);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a6 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdEszJ2B0a3, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp6, mY3jR5.dUI84());
            Function2 function2AXYSYCVY6 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E6, mY3jR5.osx7Pl0E());
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f16)), sFMiYaMK94T, 6);
            if (z12) {
                sFMiYaMK94T.rJCQt16(-1861616900);
                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null);
                UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.ivfTYNl(), false);
                int iEszJ2B0a7 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
                Function0 function0EszJ2B0a7 = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a7);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a7 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, uvR31TdOZ7qYn3, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, rkdvoZZDWsfFRp7, mY3jR5.dUI84());
                Function2 function2AXYSYCVY7 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a7.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a7.sgXstV(), Integer.valueOf(iEszJ2B0a7))) {
                    sFMiYaEszJ2B0a7.z3luKc(Integer.valueOf(iEszJ2B0a7));
                    sFMiYaEszJ2B0a7.eLbhX59K(Integer.valueOf(iEszJ2B0a7), function2AXYSYCVY7);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, jqavhOsx7Pl0E7, mY3jR5.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(72)), r11p5ikb.GU39Hcg.oZ7qYn()), mY3jR3.dUI84(), null, 2, null);
                UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.ivfTYNl(), false);
                int iEszJ2B0a8 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                Function0 function0EszJ2B0a8 = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a8);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a8 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a8, uvR31TdOZ7qYn4, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a8, rkdvoZZDWsfFRp8, mY3jR5.dUI84());
                Function2 function2AXYSYCVY8 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a8.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a8.sgXstV(), Integer.valueOf(iEszJ2B0a8))) {
                    sFMiYaEszJ2B0a8.z3luKc(Integer.valueOf(iEszJ2B0a8));
                    sFMiYaEszJ2B0a8.eLbhX59K(Integer.valueOf(iEszJ2B0a8), function2AXYSYCVY8);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a8, jqavhOsx7Pl0E8, mY3jR5.osx7Pl0E());
                f10 = f17;
                O0DWnU.eszJ2B0a(org.jetbrains.compose.resources.W7Cnq5.qLLw0g(eq7sm.AliKj1I.mTWLV(itX6BnZf), sFMiYaMK94T, 0), "Error", null, null, mY3jR7.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 24624, 108);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            } else {
                f10 = f17;
                sFMiYaMK94T.rJCQt16(-1860518787);
                androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null);
                UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.aXYSYCVY(), mY3jR4.rjljd6i(), sFMiYaMK94T, 54);
                int iEszJ2B0a9 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
                Function0 function0EszJ2B0a9 = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a9);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a9 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a9, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a9, rkdvoZZDWsfFRp9, mY3jR5.dUI84());
                Function2 function2AXYSYCVY9 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a9.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a9.sgXstV(), Integer.valueOf(iEszJ2B0a9))) {
                    sFMiYaEszJ2B0a9.z3luKc(Integer.valueOf(iEszJ2B0a9));
                    sFMiYaEszJ2B0a9.eLbhX59K(Integer.valueOf(iEszJ2B0a9), function2AXYSYCVY9);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a9, jqavhOsx7Pl0E9, mY3jR5.osx7Pl0E());
                float f20 = 72;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f20)), r11p5ikb.GU39Hcg.oZ7qYn()), mY3jR3.dUI84(), null, 2, null);
                UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.ivfTYNl(), false);
                int iEszJ2B0a10 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
                Function0 function0EszJ2B0a10 = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a10);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a10 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a10, uvR31TdOZ7qYn5, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a10, rkdvoZZDWsfFRp10, mY3jR5.dUI84());
                Function2 function2AXYSYCVY10 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a10.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a10.sgXstV(), Integer.valueOf(iEszJ2B0a10))) {
                    sFMiYaEszJ2B0a10.z3luKc(Integer.valueOf(iEszJ2B0a10));
                    sFMiYaEszJ2B0a10.eLbhX59K(Integer.valueOf(iEszJ2B0a10), function2AXYSYCVY10);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a10, jqavhOsx7Pl0E10, mY3jR5.osx7Pl0E());
                O0DWnU.eszJ2B0a(org.jetbrains.compose.resources.W7Cnq5.qLLw0g(eq7sm.AliKj1I.jAM6dcNA(itX6BnZf), sFMiYaMK94T, 0), "Logo", null, null, mY3jR7.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 24624, 108);
                sFMiYaMK94T.dUI84();
                float f21 = 2;
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f21)), sFMiYaMK94T, 6);
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(4));
                androidx.compose.ui.JQAVH jqavhSMxPLer = Wg91SLQ.sMxPLer(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(80));
                UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bYxejkub, mY3jR4.q1ORKN(), sFMiYaMK94T, 6);
                int iEszJ2B0a11 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhSMxPLer);
                Function0 function0EszJ2B0a11 = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a11);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a11 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a11, uvR31TdAXYSYCVY3, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a11, rkdvoZZDWsfFRp11, mY3jR5.dUI84());
                Function2 function2AXYSYCVY11 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a11.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a11.sgXstV(), Integer.valueOf(iEszJ2B0a11))) {
                    sFMiYaEszJ2B0a11.z3luKc(Integer.valueOf(iEszJ2B0a11));
                    sFMiYaEszJ2B0a11.eLbhX59K(Integer.valueOf(iEszJ2B0a11), function2AXYSYCVY11);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a11, jqavhOsx7Pl0E11, mY3jR5.osx7Pl0E());
                sFMiYaMK94T.rJCQt16(-154642281);
                for (int i22 = 0; i22 < 24; i22++) {
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f21)), LuF0Mbnr.eszJ2B0a()), RNKsLmd.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, RNKsLmd.aXYSYCVY).wtGiK9b(), null, 2, null), sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR8, fxz8mb.GU39Hcg.qLLw0g(f21)), sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR8, fxz8mb.GU39Hcg.qLLw0g(f20)), r11p5ikb.GU39Hcg.oZ7qYn()), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), null, 2, null);
                UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                int iEszJ2B0a12 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a12 = mY3jR9.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a12);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a12 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a12, uvR31TdOZ7qYn6, mY3jR9.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a12, rkdvoZZDWsfFRp12, mY3jR9.dUI84());
                Function2 function2AXYSYCVY12 = mY3jR9.aXYSYCVY();
                if (sFMiYaEszJ2B0a12.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a12.sgXstV(), Integer.valueOf(iEszJ2B0a12))) {
                    sFMiYaEszJ2B0a12.z3luKc(Integer.valueOf(iEszJ2B0a12));
                    sFMiYaEszJ2B0a12.eLbhX59K(Integer.valueOf(iEszJ2B0a12), function2AXYSYCVY12);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a12, jqavhOsx7Pl0E12, mY3jR9.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                O0DWnU.eszJ2B0a(org.jetbrains.compose.resources.W7Cnq5.qLLw0g(eq7sm.AliKj1I.uTIfLNK0(ItX6BnZf.eszJ2B0a), sFMiYaMK94T, 0), "mail", null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 24624, 108);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR10 = androidx.compose.ui.JQAVH.eszJ2B0a;
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(f16)), sFMiYa2, 6);
            if (z10) {
                sFMiYa2.rJCQt16(78618550);
                rkdvoZJAM6dcNA = ZKBAd.gA0EO(GMtmhHQ.eszJ2B0a);
                i14 = 0;
            } else {
                i14 = 0;
                sFMiYa2.rJCQt16(78620121);
                rkdvoZJAM6dcNA = ZKBAd.jAM6dcNA(GMtmhHQ.eszJ2B0a);
            }
            String strEszJ2B0a = p137ee.N1vNRFSd.eszJ2B0a(rkdvoZJAM6dcNA, sFMiYa2, i14);
            sFMiYa2.uYRSwDm();
            RNKsLmd rNKsLmd2 = RNKsLmd.eszJ2B0a;
            int i23 = RNKsLmd.aXYSYCVY;
            ZTkvew3 zTkvew3UTIfLNK0 = rNKsLmd2.eLbhX59K(sFMiYa2, i23).uTIfLNK0();
            androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR11 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            androidx.compose.ui.text.font.ZKBAd zKBAdAXYSYCVY = mY3jR11.aXYSYCVY();
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR12 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            float f22 = f10;
            androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYa2;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strEszJ2B0a, Wg91SLQ.oZ7qYn(mY3jR10, 0.0f, 1, null), 0L, fxz8mb.XR9Xco.rjljd6i(22), null, zKBAdAXYSYCVY, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR12.eszJ2B0a()), 0L, 0, false, 0, 0, null, zTkvew3UTIfLNK0, sFMiYa3, 199728, 0, 64980);
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(f18)), sFMiYa3, 6);
            if (z10) {
                sFMiYa3.rJCQt16(78636829);
                rkdvoZRJCQt16 = ZKBAd.sMxPLer(GMtmhHQ.eszJ2B0a);
                i15 = 0;
            } else {
                i15 = 0;
                sFMiYa3.rJCQt16(78638617);
                rkdvoZRJCQt16 = ZKBAd.rJCQt16(GMtmhHQ.eszJ2B0a);
            }
            String strEszJ2B0a2 = p137ee.N1vNRFSd.eszJ2B0a(rkdvoZRJCQt16, sFMiYa3, i15);
            sFMiYa3.uYRSwDm();
            ZTkvew3 zTkvew3AXYSYCVY = rNKsLmd2.eLbhX59K(sFMiYa3, i23).aXYSYCVY();
            long jFk0tr = rNKsLmd2.eszJ2B0a(sFMiYa3, i23).fk0tr();
            int iEszJ2B0a13 = mY3jR12.eszJ2B0a();
            float f23 = 2;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strEszJ2B0a2, Db8eU7XV.uTIfLNK0(Wg91SLQ.oZ7qYn(mY3jR10, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f23), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f13)), jFk0tr, 0L, null, mY3jR11.dUI84(), null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a13), 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY, sFMiYa3, 196656, 0, 64984);
            androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa3;
            sFMiYa4.rJCQt16(78653745);
            if (!z10 || str == null || StringsKt.isBlank(str)) {
                i16 = i23;
                f11 = f23;
                i17 = 6;
            } else {
                float f24 = 12;
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(f24)), sFMiYa4, 6);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.oZ7qYn(mY3jR10, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f15)));
                androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR13 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
                androidx.compose.ui.JQAVH jqavhQLLw0g2 = Db8eU7XV.qLLw0g(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhEszJ2B0a2, mY3jR13.dUI84(), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(f22), androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292927712L), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f15))), fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(f24));
                UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa4, 0);
                int iEszJ2B0a14 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa4, 0);
                RkdvoZ rkdvoZZDWsfFRp13 = sFMiYa4.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa4, jqavhQLLw0g2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a13 = mY3jR14.eszJ2B0a();
                if (sFMiYa4.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa4.rjljd6i();
                if (sFMiYa4.eImdmIyv()) {
                    sFMiYa4.rrOpSI(function0EszJ2B0a13);
                } else {
                    sFMiYa4.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a13 = WEiZIW.eszJ2B0a(sFMiYa4);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a13, uvR31TdEszJ2B0a4, mY3jR14.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a13, rkdvoZZDWsfFRp13, mY3jR14.dUI84());
                Function2 function2AXYSYCVY13 = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a13.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a13.sgXstV(), Integer.valueOf(iEszJ2B0a14))) {
                    sFMiYaEszJ2B0a13.z3luKc(Integer.valueOf(iEszJ2B0a14));
                    sFMiYaEszJ2B0a13.eLbhX59K(Integer.valueOf(iEszJ2B0a14), function2AXYSYCVY13);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a13, jqavhOsx7Pl0E13, mY3jR14.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY("Linked Email ID", null, mY3jR13.eszJ2B0a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd2.eLbhX59K(sFMiYa4, i23).aXYSYCVY(), sFMiYa4, 390, 0, 65530);
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa4, 6);
                i16 = i23;
                i17 = 6;
                f11 = f23;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, mY3jR13.eszJ2B0a(), 0L, null, mY3jR11.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, rNKsLmd2.eLbhX59K(sFMiYa4, i23).uYRSwDm(), sFMiYa4, ((i20 >> 15) & 14) | 196992, 0, 65498);
                sFMiYa4 = sFMiYa4;
                sFMiYa4.dUI84();
            }
            sFMiYa4.uYRSwDm();
            sFMiYa4.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa4, i17);
            float f25 = 10;
            androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa4;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("How it works", Db8eU7XV.uTIfLNK0(Wg91SLQ.oZ7qYn(mY3jR10, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f25), fxz8mb.GU39Hcg.qLLw0g(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0cf7: INVOKE 
                  ("How it works")
                  (wrap androidx.compose.ui.JQAVH:0x0ccb: INVOKE 
                  (wrap androidx.compose.ui.JQAVH:0x0cb4: INVOKE (r1v64 'mY3jR10' androidx.compose.ui.JQAVH$MY3jR), (0.0f float), (1 int), (null java.lang.Object) STATIC call: androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH, float, int, java.lang.Object):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, float, int, java.lang.Object):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:433))
                  (wrap float:0x0cbb: INVOKE (r7v57 'f25' float) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED] (LINE:434))
                  (wrap float:0x0cbf: INVOKE (r59v2 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED])
                  (wrap float:0x0cc3: INVOKE (r7v57 'f25' float) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED])
                  (wrap float:0x0cc7: INVOKE (r31v4 'f11' float) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED])
                 STATIC call: androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.ui.JQAVH, float, float, float, float):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, float, float, float, float):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:435))
                  (0 long)
                  (0 long)
                  (null androidx.compose.ui.text.font.IMpOqqn)
                  (wrap androidx.compose.ui.text.font.ZKBAd:0x0cad: INVOKE (r46v1 'mY3jR11' androidx.compose.ui.text.font.ZKBAd$MY3jR) VIRTUAL call: androidx.compose.ui.text.font.ZKBAd.MY3jR.aXYSYCVY():androidx.compose.ui.text.font.ZKBAd A[MD:():androidx.compose.ui.text.font.ZKBAd (m), WRAPPED] (LINE:432))
                  (null androidx.compose.ui.text.font.VI3TfJlk)
                  (0 long)
                  (null androidx.compose.ui.text.style.Lx1jI)
                  (null androidx.compose.ui.text.style.JQAVH)
                  (0 long)
                  (0 int)
                  false
                  (0 int)
                  (0 int)
                  (null kotlin.jvm.functions.Function1)
                  (wrap androidx.compose.ui.text.ZTkvew3:0x0ca9: INVOKE 
                  (wrap androidx.compose.material3.FOuNY:0x0ca5: INVOKE 
                  (r3v25 'rNKsLmd2' androidx.compose.material3.RNKsLmd)
                  (r15v12 'sFMiYa4' androidx.compose.runtime.SFMiYa)
                  (r4v2 'i16' int)
                 VIRTUAL call: androidx.compose.material3.RNKsLmd.eLbhX59K(androidx.compose.runtime.SFMiYa, int):androidx.compose.material3.FOuNY A[MD:(androidx.compose.runtime.SFMiYa, int):androidx.compose.material3.FOuNY (m), WRAPPED] (LINE:431))
                 VIRTUAL call: androidx.compose.material3.FOuNY.uTIfLNK0():androidx.compose.ui.text.ZTkvew3 A[MD:():androidx.compose.ui.text.ZTkvew3 (m), WRAPPED] (LINE:431))
                  (r32v3 'sFMiYa5' androidx.compose.runtime.SFMiYa)
                  (196662 int)
                  (0 int)
                  (65500 int)
                 STATIC call: androidx.compose.material3.IvVqPzQ.aXYSYCVY(java.lang.String, androidx.compose.ui.JQAVH, long, long, androidx.compose.ui.text.font.IMpOqqn, androidx.compose.ui.text.font.ZKBAd, androidx.compose.ui.text.font.VI3TfJlk, long, androidx.compose.ui.text.style.Lx1jI, androidx.compose.ui.text.style.JQAVH, long, int, boolean, int, int, kotlin.jvm.functions.Function1, androidx.compose.ui.text.ZTkvew3, androidx.compose.runtime.SFMiYa, int, int, int):void A[MD:(java.lang.String, androidx.compose.ui.JQAVH, long, long, androidx.compose.ui.text.font.IMpOqqn, androidx.compose.ui.text.font.ZKBAd, androidx.compose.ui.text.font.VI3TfJlk, long, androidx.compose.ui.text.style.Lx1jI, androidx.compose.ui.text.style.JQAVH, long, int, boolean, int, int, kotlin.jvm.functions.Function1, androidx.compose.ui.text.ZTkvew3, androidx.compose.runtime.SFMiYa, int, int, int):void (m)] (LINE:436) in method: net.one97.paytm.kmpSharedOauth.ui.Lx1jI.rjljd6i(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR, boolean, java.lang.String, androidx.compose.ui.JQAVH, androidx.compose.runtime.SFMiYa, int, int):void, file: classes12.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r59v2 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 4305
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.kmpSharedOauth.ui.Lx1jI.rjljd6i(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR, boolean, java.lang.String, androidx.compose.ui.JQAVH, androidx.compose.runtime.SFMiYa, int, int):void");
        }

        public static final Unit rtsRj(boolean z10, Function0 function0, Function0 function1, Function0 function2, androidx.compose.ui.JQAVH jqavh, net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
            yxejkub(z10, function0, function1, function2, jqavh, aAnYcst, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
            return Unit.INSTANCE;
        }

        public static final Unit uTIfLNK0(Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            if (zPJpxWz(fjjWA4N)) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        public static final Unit uYRSwDm(Function0 function0, Function0 function1, Function0 function2, net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR mY3jR, boolean z10, String str, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
            rjljd6i(function0, function1, function2, mY3jR, z10, str, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x016a  */
        /* JADX WARN: Code duplicated, block: B:103:0x0179  */
        /* JADX WARN: Code duplicated, block: B:105:0x0183  */
        /* JADX WARN: Code duplicated, block: B:107:0x0187  */
        /* JADX WARN: Code duplicated, block: B:108:0x018c  */
        /* JADX WARN: Code duplicated, block: B:111:0x0194  */
        /* JADX WARN: Code duplicated, block: B:112:0x0196  */
        /* JADX WARN: Code duplicated, block: B:116:0x01ae  */
        /* JADX WARN: Code duplicated, block: B:118:0x01be  */
        /* JADX WARN: Code duplicated, block: B:120:0x01c4 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:121:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:122:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:125:0x01dd  */
        /* JADX WARN: Code duplicated, block: B:128:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:129:0x01e8  */
        /* JADX WARN: Code duplicated, block: B:132:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:133:0x01f4  */
        /* JADX WARN: Code duplicated, block: B:136:0x0204  */
        /* JADX WARN: Code duplicated, block: B:138:0x0214  */
        /* JADX WARN: Code duplicated, block: B:142:0x024f  */
        /* JADX WARN: Code duplicated, block: B:146:0x025d  */
        /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:36:0x0062  */
        /* JADX WARN: Code duplicated, block: B:38:0x0067  */
        /* JADX WARN: Code duplicated, block: B:40:0x006b  */
        /* JADX WARN: Code duplicated, block: B:42:0x0073  */
        /* JADX WARN: Code duplicated, block: B:43:0x0076  */
        /* JADX WARN: Code duplicated, block: B:47:0x007f  */
        /* JADX WARN: Code duplicated, block: B:49:0x0083  */
        /* JADX WARN: Code duplicated, block: B:51:0x0086  */
        /* JADX WARN: Code duplicated, block: B:53:0x008e  */
        /* JADX WARN: Code duplicated, block: B:54:0x0091  */
        /* JADX WARN: Code duplicated, block: B:58:0x009d  */
        /* JADX WARN: Code duplicated, block: B:63:0x00ae A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:66:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:68:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:70:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:72:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:76:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:77:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:83:0x0106  */
        /* JADX WARN: Code duplicated, block: B:86:0x0118  */
        /* JADX WARN: Code duplicated, block: B:89:0x0135  */
        /* JADX WARN: Code duplicated, block: B:90:0x0140  */
        /* JADX WARN: Code duplicated, block: B:93:0x014d  */
        /* JADX WARN: Code duplicated, block: B:94:0x0158  */
        /* JADX WARN: Code duplicated, block: B:96:0x015b  */
        /* JADX WARN: Code duplicated, block: B:98:0x0161  */
        public static final void yxejkub(final boolean z10, final Function0 onDismissRequest, Function0 function0, Function0 function1, androidx.compose.ui.JQAVH jqavh, net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
            int i12;
            Function0 function2;
            int i13;
            Function0 function3;
            int i14;
            int i15;
            net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst2;
            int i16;
            Function0 function4;
            androidx.compose.ui.JQAVH jqavh2;
            Object objSgXstV;
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
            QLaNltKD qLaNltKDEszJ2B0a;
            p167fe.RFQ3AA8 rfq3aa8;
            p167fe.MY3jR mY3jRAXYSYCVY;
            String strQ1ORKN;
            boolean zAreEqual;
            p167fe.MY3jR mY3jRAXYSYCVY2;
            String strQ1ORKN2;
            p167fe.MY3jR mY3jRAXYSYCVY3;
            p167fe.MY3jR mY3jRAXYSYCVY4;
            net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst3;
            kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uELbhX59K;
            QwG7ExJ qwG7ExJAXYSYCVY;
            final Function0 function5;
            final androidx.compose.ui.JQAVH jqavh3;
            final Function0 function6;
            Object objSgXstV2;
            boolean zMTWLV;
            Object objSgXstV3;
            defpackage.RFQ3AA8 rfq3aa9;
            String strZPJpxWz;
            String str;
            OTtpwH oTtpwHNyeBEo;
            Object objSgXstV4;
            Object objSgXstV5;
            final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst4;
            OTtpwH oTtpwHNyeBEo2;
            Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
            androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(362377533);
            if ((i11 & 1) != 0) {
                i12 = i10 | 6;
            } else if ((i10 & 6) == 0) {
                i12 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
            if ((i11 & 2) != 0) {
                i12 |= 48;
            } else if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.aNB31q(onDismissRequest) ? 32 : 16;
            }
            int i17 = i11 & 4;
            if (i17 == 0) {
                if ((i10 & 384) == 0) {
                    function2 = function0;
                    i12 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
                }
                i13 = i11 & 8;
                if (i13 != 0) {
                    if ((i10 & 3072) == 0) {
                        function3 = function1;
                        if (sFMiYaMK94T.aNB31q(function3)) {
                            i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i12 |= i14;
                    }
                    i15 = i11 & 32;
                    if (i15 != 0) {
                        if ((196608 & i10) == 0) {
                            aAnYcst2 = aAnYcst;
                            if (sFMiYaMK94T.aNB31q(aAnYcst2)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i12 |= i16;
                        }
                        if ((66707 & i12) == 66706 || !sFMiYaMK94T.aXYSYCVY()) {
                            if (i17 != 0) {
                                sFMiYaMK94T.rJCQt16(-2005947080);
                                objSgXstV5 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Lx1jI.mTWLV();
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV5);
                                }
                                function4 = (Function0) objSgXstV5;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function4 = function2;
                            }
                            if (i13 != 0) {
                                sFMiYaMK94T.rJCQt16(-2005945960);
                                objSgXstV4 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Lx1jI.rJCQt16();
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV4);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                function3 = (Function0) objSgXstV4;
                            }
                            if ((i11 & 16) != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i15 != 0) {
                                aAnYcst2 = null;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                            }
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                            if (objSgXstV == mY3jR.eszJ2B0a()) {
                                AliKj1I aliKj1I = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                                sFMiYaMK94T.z3luKc(aliKj1I);
                                objSgXstV = aliKj1I;
                            }
                            qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                            rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                            mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                            if (mY3jRAXYSYCVY != null) {
                                strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                            } else {
                                strQ1ORKN = null;
                            }
                            zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                            mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                            if (mY3jRAXYSYCVY2 != null) {
                                strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                            } else {
                                strQ1ORKN2 = null;
                            }
                            if (!z10) {
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                                if (oTtpwHNyeBEo != null) {
                                    final Function0 function7 = function4;
                                    final androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                                    final Function0 function8 = function3;
                                    final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst5 = aAnYcst2;
                                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return Lx1jI.jAM6dcNA(z10, onDismissRequest, function7, function8, jqavh4, aAnYcst5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            Function0 function9 = function4;
                            androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                            Function0 function10 = function3;
                            mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                            if (mY3jRAXYSYCVY3 != null) {
                                rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                                if (zAreEqual) {
                                    strZPJpxWz = rfq3aa9.zDWsfFRp();
                                } else {
                                    strZPJpxWz = rfq3aa9.zPJpxWz();
                                }
                                if (strQ1ORKN2 == null) {
                                    str = "";
                                } else {
                                    str = strQ1ORKN2;
                                }
                                mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                            }
                            mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                            sFMiYaMK94T.rJCQt16(-2005920665);
                            if (aAnYcst2 == null) {
                                sFMiYaMK94T.rJCQt16(-2005920262);
                                zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                                    if (mY3jRAXYSYCVY4 != null) {
                                        objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                    } else {
                                        objSgXstV3 = null;
                                    }
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                aAnYcst3 = aAnYcst2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (aAnYcst3 != null) {
                                cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                            } else {
                                cWlPQz9uELbhX59K = null;
                            }
                            sFMiYaMK94T.rJCQt16(-2005912666);
                            if (cWlPQz9uELbhX59K == null) {
                                qwG7ExJAXYSYCVY = null;
                            } else {
                                qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-2005913480);
                            if (qwG7ExJAXYSYCVY == null) {
                                sFMiYaMK94T.rJCQt16(-2005911992);
                                objSgXstV2 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                    objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                                    sFMiYaMK94T.z3luKc(objSgXstV2);
                                }
                                qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                                sFMiYaMK94T.uYRSwDm();
                            }
                            sFMiYaMK94T.uYRSwDm();
                            O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function9, function10, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            function5 = function10;
                            jqavh3 = jqavh5;
                            function6 = function9;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            jqavh3 = jqavh;
                            function6 = function2;
                            function5 = function3;
                        }
                        aAnYcst4 = aAnYcst2;
                        oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo2 != null) {
                            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.XbU7b
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return Lx1jI.rtsRj(z10, onDismissRequest, function6, function5, jqavh3, aAnYcst4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i12 |= 196608;
                    aAnYcst2 = aAnYcst;
                    if ((66707 & i12) == 66706) {
                        if (i17 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005947080);
                            objSgXstV5 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.mTWLV();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV5);
                            }
                            function4 = (Function0) objSgXstV5;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function4 = function2;
                        }
                        if (i13 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005945960);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.rJCQt16();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function3 = (Function0) objSgXstV4;
                        }
                        if ((i11 & 16) != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i15 != 0) {
                            aAnYcst2 = null;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            AliKj1I aliKj1I2 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I2);
                            objSgXstV = aliKj1I2;
                        }
                        qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                        rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                        mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY != null) {
                            strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                        } else {
                            strQ1ORKN = null;
                        }
                        zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                        mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY2 != null) {
                            strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                        } else {
                            strQ1ORKN2 = null;
                        }
                        if (!z10) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final Function0 function11 = function4;
                                final androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                                final Function0 function12 = function3;
                                final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst6 = aAnYcst2;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return Lx1jI.jAM6dcNA(z10, onDismissRequest, function11, function12, jqavh6, aAnYcst6, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        Function0 function13 = function4;
                        androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                        Function0 function14 = function3;
                        mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY3 != null) {
                            rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                            if (zAreEqual) {
                                strZPJpxWz = rfq3aa9.zDWsfFRp();
                            } else {
                                strZPJpxWz = rfq3aa9.zPJpxWz();
                            }
                            if (strQ1ORKN2 == null) {
                                str = "";
                            } else {
                                str = strQ1ORKN2;
                            }
                            mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                        }
                        mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-2005920665);
                        if (aAnYcst2 == null) {
                            sFMiYaMK94T.rJCQt16(-2005920262);
                            zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV) {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            aAnYcst3 = aAnYcst2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (aAnYcst3 != null) {
                            cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                        } else {
                            cWlPQz9uELbhX59K = null;
                        }
                        sFMiYaMK94T.rJCQt16(-2005912666);
                        if (cWlPQz9uELbhX59K == null) {
                            qwG7ExJAXYSYCVY = null;
                        } else {
                            qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-2005913480);
                        if (qwG7ExJAXYSYCVY == null) {
                            sFMiYaMK94T.rJCQt16(-2005911992);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function13, function14, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function5 = function14;
                        jqavh3 = jqavh7;
                        function6 = function13;
                    } else {
                        if (i17 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005947080);
                            objSgXstV5 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.mTWLV();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV5);
                            }
                            function4 = (Function0) objSgXstV5;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function4 = function2;
                        }
                        if (i13 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005945960);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.rJCQt16();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function3 = (Function0) objSgXstV4;
                        }
                        if ((i11 & 16) != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i15 != 0) {
                            aAnYcst2 = null;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            AliKj1I aliKj1I3 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I3);
                            objSgXstV = aliKj1I3;
                        }
                        qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                        rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                        mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY != null) {
                            strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                        } else {
                            strQ1ORKN = null;
                        }
                        zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                        mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY2 != null) {
                            strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                        } else {
                            strQ1ORKN2 = null;
                        }
                        if (!z10) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final Function0 function15 = function4;
                                final androidx.compose.ui.JQAVH jqavh8 = jqavh2;
                                final Function0 function16 = function3;
                                final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst7 = aAnYcst2;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return Lx1jI.jAM6dcNA(z10, onDismissRequest, function15, function16, jqavh8, aAnYcst7, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        Function0 function17 = function4;
                        androidx.compose.ui.JQAVH jqavh9 = jqavh2;
                        Function0 function18 = function3;
                        mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY3 != null) {
                            rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                            if (zAreEqual) {
                                strZPJpxWz = rfq3aa9.zDWsfFRp();
                            } else {
                                strZPJpxWz = rfq3aa9.zPJpxWz();
                            }
                            if (strQ1ORKN2 == null) {
                                str = "";
                            } else {
                                str = strQ1ORKN2;
                            }
                            mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                        }
                        mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-2005920665);
                        if (aAnYcst2 == null) {
                            sFMiYaMK94T.rJCQt16(-2005920262);
                            zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV) {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            aAnYcst3 = aAnYcst2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (aAnYcst3 != null) {
                            cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                        } else {
                            cWlPQz9uELbhX59K = null;
                        }
                        sFMiYaMK94T.rJCQt16(-2005912666);
                        if (cWlPQz9uELbhX59K == null) {
                            qwG7ExJAXYSYCVY = null;
                        } else {
                            qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-2005913480);
                        if (qwG7ExJAXYSYCVY == null) {
                            sFMiYaMK94T.rJCQt16(-2005911992);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function17, function18, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function5 = function18;
                        jqavh3 = jqavh9;
                        function6 = function17;
                    }
                    aAnYcst4 = aAnYcst2;
                    oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.XbU7b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Lx1jI.rtsRj(z10, onDismissRequest, function6, function5, jqavh3, aAnYcst4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 3072;
                function3 = function1;
                i15 = i11 & 32;
                if (i15 != 0) {
                    if ((196608 & i10) == 0) {
                        aAnYcst2 = aAnYcst;
                        if (sFMiYaMK94T.aNB31q(aAnYcst2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((66707 & i12) == 66706) {
                        if (i17 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005947080);
                            objSgXstV5 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.mTWLV();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV5);
                            }
                            function4 = (Function0) objSgXstV5;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function4 = function2;
                        }
                        if (i13 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005945960);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.rJCQt16();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function3 = (Function0) objSgXstV4;
                        }
                        if ((i11 & 16) != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i15 != 0) {
                            aAnYcst2 = null;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            AliKj1I aliKj1I4 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I4);
                            objSgXstV = aliKj1I4;
                        }
                        qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                        rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                        mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY != null) {
                            strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                        } else {
                            strQ1ORKN = null;
                        }
                        zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                        mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY2 != null) {
                            strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                        } else {
                            strQ1ORKN2 = null;
                        }
                        if (!z10) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final Function0 function19 = function4;
                                final androidx.compose.ui.JQAVH jqavh10 = jqavh2;
                                final Function0 function110 = function3;
                                final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst8 = aAnYcst2;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return Lx1jI.jAM6dcNA(z10, onDismissRequest, function19, function110, jqavh10, aAnYcst8, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        Function0 function111 = function4;
                        androidx.compose.ui.JQAVH jqavh11 = jqavh2;
                        Function0 function112 = function3;
                        mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY3 != null) {
                            rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                            if (zAreEqual) {
                                strZPJpxWz = rfq3aa9.zDWsfFRp();
                            } else {
                                strZPJpxWz = rfq3aa9.zPJpxWz();
                            }
                            if (strQ1ORKN2 == null) {
                                str = "";
                            } else {
                                str = strQ1ORKN2;
                            }
                            mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                        }
                        mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-2005920665);
                        if (aAnYcst2 == null) {
                            sFMiYaMK94T.rJCQt16(-2005920262);
                            zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV) {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            aAnYcst3 = aAnYcst2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (aAnYcst3 != null) {
                            cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                        } else {
                            cWlPQz9uELbhX59K = null;
                        }
                        sFMiYaMK94T.rJCQt16(-2005912666);
                        if (cWlPQz9uELbhX59K == null) {
                            qwG7ExJAXYSYCVY = null;
                        } else {
                            qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-2005913480);
                        if (qwG7ExJAXYSYCVY == null) {
                            sFMiYaMK94T.rJCQt16(-2005911992);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function111, function112, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function5 = function112;
                        jqavh3 = jqavh11;
                        function6 = function111;
                    } else {
                        if (i17 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005947080);
                            objSgXstV5 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.mTWLV();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV5);
                            }
                            function4 = (Function0) objSgXstV5;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function4 = function2;
                        }
                        if (i13 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005945960);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.rJCQt16();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function3 = (Function0) objSgXstV4;
                        }
                        if ((i11 & 16) != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i15 != 0) {
                            aAnYcst2 = null;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            AliKj1I aliKj1I5 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I5);
                            objSgXstV = aliKj1I5;
                        }
                        qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                        rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                        mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY != null) {
                            strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                        } else {
                            strQ1ORKN = null;
                        }
                        zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                        mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY2 != null) {
                            strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                        } else {
                            strQ1ORKN2 = null;
                        }
                        if (!z10) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final Function0 function113 = function4;
                                final androidx.compose.ui.JQAVH jqavh12 = jqavh2;
                                final Function0 function114 = function3;
                                final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst9 = aAnYcst2;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return Lx1jI.jAM6dcNA(z10, onDismissRequest, function113, function114, jqavh12, aAnYcst9, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        Function0 function115 = function4;
                        androidx.compose.ui.JQAVH jqavh13 = jqavh2;
                        Function0 function116 = function3;
                        mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY3 != null) {
                            rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                            if (zAreEqual) {
                                strZPJpxWz = rfq3aa9.zDWsfFRp();
                            } else {
                                strZPJpxWz = rfq3aa9.zPJpxWz();
                            }
                            if (strQ1ORKN2 == null) {
                                str = "";
                            } else {
                                str = strQ1ORKN2;
                            }
                            mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                        }
                        mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-2005920665);
                        if (aAnYcst2 == null) {
                            sFMiYaMK94T.rJCQt16(-2005920262);
                            zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV) {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            aAnYcst3 = aAnYcst2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (aAnYcst3 != null) {
                            cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                        } else {
                            cWlPQz9uELbhX59K = null;
                        }
                        sFMiYaMK94T.rJCQt16(-2005912666);
                        if (cWlPQz9uELbhX59K == null) {
                            qwG7ExJAXYSYCVY = null;
                        } else {
                            qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-2005913480);
                        if (qwG7ExJAXYSYCVY == null) {
                            sFMiYaMK94T.rJCQt16(-2005911992);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function115, function116, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function5 = function116;
                        jqavh3 = jqavh13;
                        function6 = function115;
                    }
                    aAnYcst4 = aAnYcst2;
                    oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.XbU7b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Lx1jI.rtsRj(z10, onDismissRequest, function6, function5, jqavh3, aAnYcst4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                aAnYcst2 = aAnYcst;
                if ((66707 & i12) == 66706) {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005947080);
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.mTWLV();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        function4 = (Function0) objSgXstV5;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005945960);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.rJCQt16();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function0) objSgXstV4;
                    }
                    if ((i11 & 16) != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i15 != 0) {
                        aAnYcst2 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        AliKj1I aliKj1I6 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I6);
                        objSgXstV = aliKj1I6;
                    }
                    qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                    rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                    mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY != null) {
                        strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                    } else {
                        strQ1ORKN = null;
                    }
                    zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                    mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY2 != null) {
                        strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                    } else {
                        strQ1ORKN2 = null;
                    }
                    if (!z10) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Function0 function117 = function4;
                            final androidx.compose.ui.JQAVH jqavh14 = jqavh2;
                            final Function0 function118 = function3;
                            final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst10 = aAnYcst2;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return Lx1jI.jAM6dcNA(z10, onDismissRequest, function117, function118, jqavh14, aAnYcst10, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    Function0 function119 = function4;
                    androidx.compose.ui.JQAVH jqavh15 = jqavh2;
                    Function0 function1110 = function3;
                    mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY3 != null) {
                        rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                        if (zAreEqual) {
                            strZPJpxWz = rfq3aa9.zDWsfFRp();
                        } else {
                            strZPJpxWz = rfq3aa9.zPJpxWz();
                        }
                        if (strQ1ORKN2 == null) {
                            str = "";
                        } else {
                            str = strQ1ORKN2;
                        }
                        mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                    }
                    mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                    sFMiYaMK94T.rJCQt16(-2005920665);
                    if (aAnYcst2 == null) {
                        sFMiYaMK94T.rJCQt16(-2005920262);
                        zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV) {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        aAnYcst3 = aAnYcst2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (aAnYcst3 != null) {
                        cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                    } else {
                        cWlPQz9uELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2005912666);
                    if (cWlPQz9uELbhX59K == null) {
                        qwG7ExJAXYSYCVY = null;
                    } else {
                        qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2005913480);
                    if (qwG7ExJAXYSYCVY == null) {
                        sFMiYaMK94T.rJCQt16(-2005911992);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function119, function1110, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function5 = function1110;
                    jqavh3 = jqavh15;
                    function6 = function119;
                } else {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005947080);
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.mTWLV();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        function4 = (Function0) objSgXstV5;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005945960);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.rJCQt16();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function0) objSgXstV4;
                    }
                    if ((i11 & 16) != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i15 != 0) {
                        aAnYcst2 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        AliKj1I aliKj1I7 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I7);
                        objSgXstV = aliKj1I7;
                    }
                    qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                    rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                    mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY != null) {
                        strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                    } else {
                        strQ1ORKN = null;
                    }
                    zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                    mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY2 != null) {
                        strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                    } else {
                        strQ1ORKN2 = null;
                    }
                    if (!z10) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Function0 function1111 = function4;
                            final androidx.compose.ui.JQAVH jqavh16 = jqavh2;
                            final Function0 function1112 = function3;
                            final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst11 = aAnYcst2;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return Lx1jI.jAM6dcNA(z10, onDismissRequest, function1111, function1112, jqavh16, aAnYcst11, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    Function0 function1113 = function4;
                    androidx.compose.ui.JQAVH jqavh17 = jqavh2;
                    Function0 function1114 = function3;
                    mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY3 != null) {
                        rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                        if (zAreEqual) {
                            strZPJpxWz = rfq3aa9.zDWsfFRp();
                        } else {
                            strZPJpxWz = rfq3aa9.zPJpxWz();
                        }
                        if (strQ1ORKN2 == null) {
                            str = "";
                        } else {
                            str = strQ1ORKN2;
                        }
                        mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                    }
                    mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                    sFMiYaMK94T.rJCQt16(-2005920665);
                    if (aAnYcst2 == null) {
                        sFMiYaMK94T.rJCQt16(-2005920262);
                        zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV) {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        aAnYcst3 = aAnYcst2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (aAnYcst3 != null) {
                        cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                    } else {
                        cWlPQz9uELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2005912666);
                    if (cWlPQz9uELbhX59K == null) {
                        qwG7ExJAXYSYCVY = null;
                    } else {
                        qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2005913480);
                    if (qwG7ExJAXYSYCVY == null) {
                        sFMiYaMK94T.rJCQt16(-2005911992);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function1113, function1114, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function5 = function1114;
                    jqavh3 = jqavh17;
                    function6 = function1113;
                }
                aAnYcst4 = aAnYcst2;
                oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.XbU7b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Lx1jI.rtsRj(z10, onDismissRequest, function6, function5, jqavh3, aAnYcst4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            function2 = function0;
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    function3 = function1;
                    if (sFMiYaMK94T.aNB31q(function3)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 32;
                if (i15 != 0) {
                    if ((196608 & i10) == 0) {
                        aAnYcst2 = aAnYcst;
                        if (sFMiYaMK94T.aNB31q(aAnYcst2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((66707 & i12) == 66706) {
                        if (i17 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005947080);
                            objSgXstV5 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.mTWLV();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV5);
                            }
                            function4 = (Function0) objSgXstV5;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function4 = function2;
                        }
                        if (i13 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005945960);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.rJCQt16();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function3 = (Function0) objSgXstV4;
                        }
                        if ((i11 & 16) != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i15 != 0) {
                            aAnYcst2 = null;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            AliKj1I aliKj1I8 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I8);
                            objSgXstV = aliKj1I8;
                        }
                        qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                        rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                        mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY != null) {
                            strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                        } else {
                            strQ1ORKN = null;
                        }
                        zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                        mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY2 != null) {
                            strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                        } else {
                            strQ1ORKN2 = null;
                        }
                        if (!z10) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final Function0 function1115 = function4;
                                final androidx.compose.ui.JQAVH jqavh18 = jqavh2;
                                final Function0 function1116 = function3;
                                final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst12 = aAnYcst2;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return Lx1jI.jAM6dcNA(z10, onDismissRequest, function1115, function1116, jqavh18, aAnYcst12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        Function0 function1117 = function4;
                        androidx.compose.ui.JQAVH jqavh19 = jqavh2;
                        Function0 function1118 = function3;
                        mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY3 != null) {
                            rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                            if (zAreEqual) {
                                strZPJpxWz = rfq3aa9.zDWsfFRp();
                            } else {
                                strZPJpxWz = rfq3aa9.zPJpxWz();
                            }
                            if (strQ1ORKN2 == null) {
                                str = "";
                            } else {
                                str = strQ1ORKN2;
                            }
                            mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                        }
                        mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-2005920665);
                        if (aAnYcst2 == null) {
                            sFMiYaMK94T.rJCQt16(-2005920262);
                            zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV) {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            aAnYcst3 = aAnYcst2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (aAnYcst3 != null) {
                            cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                        } else {
                            cWlPQz9uELbhX59K = null;
                        }
                        sFMiYaMK94T.rJCQt16(-2005912666);
                        if (cWlPQz9uELbhX59K == null) {
                            qwG7ExJAXYSYCVY = null;
                        } else {
                            qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-2005913480);
                        if (qwG7ExJAXYSYCVY == null) {
                            sFMiYaMK94T.rJCQt16(-2005911992);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function1117, function1118, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function5 = function1118;
                        jqavh3 = jqavh19;
                        function6 = function1117;
                    } else {
                        if (i17 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005947080);
                            objSgXstV5 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.mTWLV();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV5);
                            }
                            function4 = (Function0) objSgXstV5;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function4 = function2;
                        }
                        if (i13 != 0) {
                            sFMiYaMK94T.rJCQt16(-2005945960);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Lx1jI.rJCQt16();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function3 = (Function0) objSgXstV4;
                        }
                        if ((i11 & 16) != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i15 != 0) {
                            aAnYcst2 = null;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            AliKj1I aliKj1I9 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I9);
                            objSgXstV = aliKj1I9;
                        }
                        qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                        rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                        mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY != null) {
                            strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                        } else {
                            strQ1ORKN = null;
                        }
                        zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                        mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY2 != null) {
                            strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                        } else {
                            strQ1ORKN2 = null;
                        }
                        if (!z10) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final Function0 function1119 = function4;
                                final androidx.compose.ui.JQAVH jqavh110 = jqavh2;
                                final Function0 function11110 = function3;
                                final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst13 = aAnYcst2;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return Lx1jI.jAM6dcNA(z10, onDismissRequest, function1119, function11110, jqavh110, aAnYcst13, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        Function0 function11111 = function4;
                        androidx.compose.ui.JQAVH jqavh111 = jqavh2;
                        Function0 function11112 = function3;
                        mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                        if (mY3jRAXYSYCVY3 != null) {
                            rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                            if (zAreEqual) {
                                strZPJpxWz = rfq3aa9.zDWsfFRp();
                            } else {
                                strZPJpxWz = rfq3aa9.zPJpxWz();
                            }
                            if (strQ1ORKN2 == null) {
                                str = "";
                            } else {
                                str = strQ1ORKN2;
                            }
                            mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                        }
                        mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-2005920665);
                        if (aAnYcst2 == null) {
                            sFMiYaMK94T.rJCQt16(-2005920262);
                            zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV) {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                if (mY3jRAXYSYCVY4 != null) {
                                    objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                                } else {
                                    objSgXstV3 = null;
                                }
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            aAnYcst3 = aAnYcst2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (aAnYcst3 != null) {
                            cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                        } else {
                            cWlPQz9uELbhX59K = null;
                        }
                        sFMiYaMK94T.rJCQt16(-2005912666);
                        if (cWlPQz9uELbhX59K == null) {
                            qwG7ExJAXYSYCVY = null;
                        } else {
                            qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-2005913480);
                        if (qwG7ExJAXYSYCVY == null) {
                            sFMiYaMK94T.rJCQt16(-2005911992);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function11111, function11112, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function5 = function11112;
                        jqavh3 = jqavh111;
                        function6 = function11111;
                    }
                    aAnYcst4 = aAnYcst2;
                    oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.XbU7b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Lx1jI.rtsRj(z10, onDismissRequest, function6, function5, jqavh3, aAnYcst4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                aAnYcst2 = aAnYcst;
                if ((66707 & i12) == 66706) {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005947080);
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.mTWLV();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        function4 = (Function0) objSgXstV5;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005945960);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.rJCQt16();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function0) objSgXstV4;
                    }
                    if ((i11 & 16) != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i15 != 0) {
                        aAnYcst2 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        AliKj1I aliKj1I10 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I10);
                        objSgXstV = aliKj1I10;
                    }
                    qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                    rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                    mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY != null) {
                        strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                    } else {
                        strQ1ORKN = null;
                    }
                    zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                    mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY2 != null) {
                        strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                    } else {
                        strQ1ORKN2 = null;
                    }
                    if (!z10) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Function0 function11113 = function4;
                            final androidx.compose.ui.JQAVH jqavh112 = jqavh2;
                            final Function0 function11114 = function3;
                            final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst14 = aAnYcst2;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return Lx1jI.jAM6dcNA(z10, onDismissRequest, function11113, function11114, jqavh112, aAnYcst14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    Function0 function11115 = function4;
                    androidx.compose.ui.JQAVH jqavh113 = jqavh2;
                    Function0 function11116 = function3;
                    mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY3 != null) {
                        rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                        if (zAreEqual) {
                            strZPJpxWz = rfq3aa9.zDWsfFRp();
                        } else {
                            strZPJpxWz = rfq3aa9.zPJpxWz();
                        }
                        if (strQ1ORKN2 == null) {
                            str = "";
                        } else {
                            str = strQ1ORKN2;
                        }
                        mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                    }
                    mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                    sFMiYaMK94T.rJCQt16(-2005920665);
                    if (aAnYcst2 == null) {
                        sFMiYaMK94T.rJCQt16(-2005920262);
                        zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV) {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        aAnYcst3 = aAnYcst2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (aAnYcst3 != null) {
                        cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                    } else {
                        cWlPQz9uELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2005912666);
                    if (cWlPQz9uELbhX59K == null) {
                        qwG7ExJAXYSYCVY = null;
                    } else {
                        qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2005913480);
                    if (qwG7ExJAXYSYCVY == null) {
                        sFMiYaMK94T.rJCQt16(-2005911992);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function11115, function11116, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function5 = function11116;
                    jqavh3 = jqavh113;
                    function6 = function11115;
                } else {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005947080);
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.mTWLV();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        function4 = (Function0) objSgXstV5;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005945960);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.rJCQt16();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function0) objSgXstV4;
                    }
                    if ((i11 & 16) != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i15 != 0) {
                        aAnYcst2 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        AliKj1I aliKj1I11 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I11);
                        objSgXstV = aliKj1I11;
                    }
                    qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                    rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                    mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY != null) {
                        strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                    } else {
                        strQ1ORKN = null;
                    }
                    zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                    mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY2 != null) {
                        strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                    } else {
                        strQ1ORKN2 = null;
                    }
                    if (!z10) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Function0 function11117 = function4;
                            final androidx.compose.ui.JQAVH jqavh114 = jqavh2;
                            final Function0 function11118 = function3;
                            final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst15 = aAnYcst2;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return Lx1jI.jAM6dcNA(z10, onDismissRequest, function11117, function11118, jqavh114, aAnYcst15, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    Function0 function11119 = function4;
                    androidx.compose.ui.JQAVH jqavh115 = jqavh2;
                    Function0 function111110 = function3;
                    mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY3 != null) {
                        rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                        if (zAreEqual) {
                            strZPJpxWz = rfq3aa9.zDWsfFRp();
                        } else {
                            strZPJpxWz = rfq3aa9.zPJpxWz();
                        }
                        if (strQ1ORKN2 == null) {
                            str = "";
                        } else {
                            str = strQ1ORKN2;
                        }
                        mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                    }
                    mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                    sFMiYaMK94T.rJCQt16(-2005920665);
                    if (aAnYcst2 == null) {
                        sFMiYaMK94T.rJCQt16(-2005920262);
                        zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV) {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        aAnYcst3 = aAnYcst2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (aAnYcst3 != null) {
                        cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                    } else {
                        cWlPQz9uELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2005912666);
                    if (cWlPQz9uELbhX59K == null) {
                        qwG7ExJAXYSYCVY = null;
                    } else {
                        qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2005913480);
                    if (qwG7ExJAXYSYCVY == null) {
                        sFMiYaMK94T.rJCQt16(-2005911992);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function11119, function111110, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function5 = function111110;
                    jqavh3 = jqavh115;
                    function6 = function11119;
                }
                aAnYcst4 = aAnYcst2;
                oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.XbU7b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Lx1jI.rtsRj(z10, onDismissRequest, function6, function5, jqavh3, aAnYcst4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            function3 = function1;
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    aAnYcst2 = aAnYcst;
                    if (sFMiYaMK94T.aNB31q(aAnYcst2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((66707 & i12) == 66706) {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005947080);
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.mTWLV();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        function4 = (Function0) objSgXstV5;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005945960);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.rJCQt16();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function0) objSgXstV4;
                    }
                    if ((i11 & 16) != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i15 != 0) {
                        aAnYcst2 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        AliKj1I aliKj1I12 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I12);
                        objSgXstV = aliKj1I12;
                    }
                    qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                    rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                    mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY != null) {
                        strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                    } else {
                        strQ1ORKN = null;
                    }
                    zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                    mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY2 != null) {
                        strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                    } else {
                        strQ1ORKN2 = null;
                    }
                    if (!z10) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Function0 function111111 = function4;
                            final androidx.compose.ui.JQAVH jqavh116 = jqavh2;
                            final Function0 function111112 = function3;
                            final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst16 = aAnYcst2;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return Lx1jI.jAM6dcNA(z10, onDismissRequest, function111111, function111112, jqavh116, aAnYcst16, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    Function0 function111113 = function4;
                    androidx.compose.ui.JQAVH jqavh117 = jqavh2;
                    Function0 function111114 = function3;
                    mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY3 != null) {
                        rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                        if (zAreEqual) {
                            strZPJpxWz = rfq3aa9.zDWsfFRp();
                        } else {
                            strZPJpxWz = rfq3aa9.zPJpxWz();
                        }
                        if (strQ1ORKN2 == null) {
                            str = "";
                        } else {
                            str = strQ1ORKN2;
                        }
                        mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                    }
                    mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                    sFMiYaMK94T.rJCQt16(-2005920665);
                    if (aAnYcst2 == null) {
                        sFMiYaMK94T.rJCQt16(-2005920262);
                        zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV) {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        aAnYcst3 = aAnYcst2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (aAnYcst3 != null) {
                        cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                    } else {
                        cWlPQz9uELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2005912666);
                    if (cWlPQz9uELbhX59K == null) {
                        qwG7ExJAXYSYCVY = null;
                    } else {
                        qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2005913480);
                    if (qwG7ExJAXYSYCVY == null) {
                        sFMiYaMK94T.rJCQt16(-2005911992);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function111113, function111114, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function5 = function111114;
                    jqavh3 = jqavh117;
                    function6 = function111113;
                } else {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005947080);
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.mTWLV();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        function4 = (Function0) objSgXstV5;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(-2005945960);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Lx1jI.rJCQt16();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function0) objSgXstV4;
                    }
                    if ((i11 & 16) != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i15 != 0) {
                        aAnYcst2 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        AliKj1I aliKj1I13 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I13);
                        objSgXstV = aliKj1I13;
                    }
                    qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                    rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                    mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY != null) {
                        strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                    } else {
                        strQ1ORKN = null;
                    }
                    zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                    mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY2 != null) {
                        strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                    } else {
                        strQ1ORKN2 = null;
                    }
                    if (!z10) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Function0 function111115 = function4;
                            final androidx.compose.ui.JQAVH jqavh118 = jqavh2;
                            final Function0 function111116 = function3;
                            final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst17 = aAnYcst2;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return Lx1jI.jAM6dcNA(z10, onDismissRequest, function111115, function111116, jqavh118, aAnYcst17, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    Function0 function111117 = function4;
                    androidx.compose.ui.JQAVH jqavh119 = jqavh2;
                    Function0 function111118 = function3;
                    mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                    if (mY3jRAXYSYCVY3 != null) {
                        rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                        if (zAreEqual) {
                            strZPJpxWz = rfq3aa9.zDWsfFRp();
                        } else {
                            strZPJpxWz = rfq3aa9.zPJpxWz();
                        }
                        if (strQ1ORKN2 == null) {
                            str = "";
                        } else {
                            str = strQ1ORKN2;
                        }
                        mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                    }
                    mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                    sFMiYaMK94T.rJCQt16(-2005920665);
                    if (aAnYcst2 == null) {
                        sFMiYaMK94T.rJCQt16(-2005920262);
                        zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV) {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            if (mY3jRAXYSYCVY4 != null) {
                                objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                            } else {
                                objSgXstV3 = null;
                            }
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        aAnYcst3 = aAnYcst2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (aAnYcst3 != null) {
                        cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                    } else {
                        cWlPQz9uELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2005912666);
                    if (cWlPQz9uELbhX59K == null) {
                        qwG7ExJAXYSYCVY = null;
                    } else {
                        qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2005913480);
                    if (qwG7ExJAXYSYCVY == null) {
                        sFMiYaMK94T.rJCQt16(-2005911992);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function111117, function111118, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function5 = function111118;
                    jqavh3 = jqavh119;
                    function6 = function111117;
                }
                aAnYcst4 = aAnYcst2;
                oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.XbU7b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Lx1jI.rtsRj(z10, onDismissRequest, function6, function5, jqavh3, aAnYcst4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            aAnYcst2 = aAnYcst;
            if ((66707 & i12) == 66706) {
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(-2005947080);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Lx1jI.mTWLV();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    function4 = (Function0) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(-2005945960);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Lx1jI.rJCQt16();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function3 = (Function0) objSgXstV4;
                }
                if ((i11 & 16) != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i15 != 0) {
                    aAnYcst2 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    AliKj1I aliKj1I14 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I14);
                    objSgXstV = aliKj1I14;
                }
                qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                if (mY3jRAXYSYCVY != null) {
                    strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                } else {
                    strQ1ORKN = null;
                }
                zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                if (mY3jRAXYSYCVY2 != null) {
                    strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                } else {
                    strQ1ORKN2 = null;
                }
                if (!z10) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final Function0 function111119 = function4;
                        final androidx.compose.ui.JQAVH jqavh1110 = jqavh2;
                        final Function0 function1111110 = function3;
                        final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst18 = aAnYcst2;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Lx1jI.jAM6dcNA(z10, onDismissRequest, function111119, function1111110, jqavh1110, aAnYcst18, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                Function0 function1111111 = function4;
                androidx.compose.ui.JQAVH jqavh1111 = jqavh2;
                Function0 function1111112 = function3;
                mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                if (mY3jRAXYSYCVY3 != null) {
                    rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                    if (zAreEqual) {
                        strZPJpxWz = rfq3aa9.zDWsfFRp();
                    } else {
                        strZPJpxWz = rfq3aa9.zPJpxWz();
                    }
                    if (strQ1ORKN2 == null) {
                        str = "";
                    } else {
                        str = strQ1ORKN2;
                    }
                    mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                }
                mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                sFMiYaMK94T.rJCQt16(-2005920665);
                if (aAnYcst2 == null) {
                    sFMiYaMK94T.rJCQt16(-2005920262);
                    zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        if (mY3jRAXYSYCVY4 != null) {
                            objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                        } else {
                            objSgXstV3 = null;
                        }
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        if (mY3jRAXYSYCVY4 != null) {
                            objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                        } else {
                            objSgXstV3 = null;
                        }
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    aAnYcst3 = aAnYcst2;
                }
                sFMiYaMK94T.uYRSwDm();
                if (aAnYcst3 != null) {
                    cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                } else {
                    cWlPQz9uELbhX59K = null;
                }
                sFMiYaMK94T.rJCQt16(-2005912666);
                if (cWlPQz9uELbhX59K == null) {
                    qwG7ExJAXYSYCVY = null;
                } else {
                    qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-2005913480);
                if (qwG7ExJAXYSYCVY == null) {
                    sFMiYaMK94T.rJCQt16(-2005911992);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
                O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function1111111, function1111112, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function5 = function1111112;
                jqavh3 = jqavh1111;
                function6 = function1111111;
            } else {
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(-2005947080);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Lx1jI.mTWLV();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    function4 = (Function0) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(-2005945960);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Lx1jI.rJCQt16();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function3 = (Function0) objSgXstV4;
                }
                if ((i11 & 16) != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i15 != 0) {
                    aAnYcst2 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(362377533, i12, -1, "net.one97.paytm.kmpSharedOauth.ui.ConnectEmailScreen (ConnectEmailScreen.kt:96)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    AliKj1I aliKj1I15 = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I15);
                    objSgXstV = aliKj1I15;
                }
                qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
                rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
                if (mY3jRAXYSYCVY != null) {
                    strQ1ORKN = mY3jRAXYSYCVY.q1ORKN(defpackage.LNd998w.eszJ2B0a.zDWsfFRp());
                } else {
                    strQ1ORKN = null;
                }
                zAreEqual = Intrinsics.areEqual(strQ1ORKN, "2");
                mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                if (mY3jRAXYSYCVY2 != null) {
                    strQ1ORKN2 = mY3jRAXYSYCVY2.q1ORKN(defpackage.LNd998w.eszJ2B0a.ivfTYNl());
                } else {
                    strQ1ORKN2 = null;
                }
                if (!z10) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final Function0 function1111113 = function4;
                        final androidx.compose.ui.JQAVH jqavh1112 = jqavh2;
                        final Function0 function1111114 = function3;
                        final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst19 = aAnYcst2;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Lx1jI.jAM6dcNA(z10, onDismissRequest, function1111113, function1111114, jqavh1112, aAnYcst19, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                Function0 function1111115 = function4;
                androidx.compose.ui.JQAVH jqavh1113 = jqavh2;
                Function0 function1111116 = function3;
                mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                if (mY3jRAXYSYCVY3 != null) {
                    rfq3aa9 = defpackage.RFQ3AA8.eszJ2B0a;
                    if (zAreEqual) {
                        strZPJpxWz = rfq3aa9.zDWsfFRp();
                    } else {
                        strZPJpxWz = rfq3aa9.zPJpxWz();
                    }
                    if (strQ1ORKN2 == null) {
                        str = "";
                    } else {
                        str = strQ1ORKN2;
                    }
                    mY3jRAXYSYCVY3.eLbhX59K(strZPJpxWz, CollectionsKt.arrayListOf(str), "", "");
                }
                mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                sFMiYaMK94T.rJCQt16(-2005920665);
                if (aAnYcst2 == null) {
                    sFMiYaMK94T.rJCQt16(-2005920262);
                    zMTWLV = sFMiYaMK94T.mTWLV(mY3jRAXYSYCVY4);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        if (mY3jRAXYSYCVY4 != null) {
                            objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                        } else {
                            objSgXstV3 = null;
                        }
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        if (mY3jRAXYSYCVY4 != null) {
                            objSgXstV3 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(mY3jRAXYSYCVY4), qLaNltKDEszJ2B0a);
                        } else {
                            objSgXstV3 = null;
                        }
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    aAnYcst3 = (net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    aAnYcst3 = aAnYcst2;
                }
                sFMiYaMK94T.uYRSwDm();
                if (aAnYcst3 != null) {
                    cWlPQz9uELbhX59K = aAnYcst3.eLbhX59K();
                } else {
                    cWlPQz9uELbhX59K = null;
                }
                sFMiYaMK94T.rJCQt16(-2005912666);
                if (cWlPQz9uELbhX59K == null) {
                    qwG7ExJAXYSYCVY = null;
                } else {
                    qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(cWlPQz9uELbhX59K, null, sFMiYaMK94T, 0, 1);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-2005913480);
                if (qwG7ExJAXYSYCVY == null) {
                    sFMiYaMK94T.rJCQt16(-2005911992);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    qwG7ExJAXYSYCVY = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
                O5Z56VT6.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(378228608, true, new AAnYcst(onDismissRequest, function1111115, function1111116, qwG7ExJAXYSYCVY, zAreEqual, strQ1ORKN2), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function5 = function1111116;
                jqavh3 = jqavh1113;
                function6 = function1111115;
            }
            aAnYcst4 = aAnYcst2;
            oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.XbU7b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Lx1jI.rtsRj(z10, onDismissRequest, function6, function5, jqavh3, aAnYcst4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public static final boolean zPJpxWz(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }
    }
