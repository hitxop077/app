package com.paytm.android.receivemoney.viewholders.composables.qrsection;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.FjpcyPCD;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.view.util.TimerUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ECK8f {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $qrCampaignExpiryDate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $timeInSeconds$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$qrCampaignExpiryDate = str;
            this.$timeInSeconds$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$qrCampaignExpiryDate, this.$timeInSeconds$delegate, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0026  */
        /* JADX WARN: Code duplicated, block: B:13:0x007f A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x007d -> B:14:0x0080). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r8)
                goto L80
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L17:
                kotlin.ResultKt.throwOnFailure(r8)
            L1a:
                androidx.compose.runtime.FjjWA4N r8 = r7.$timeInSeconds$delegate
                long r3 = com.paytm.android.receivemoney.viewholders.composables.qrsection.ECK8f.sgXstV(r8)
                r5 = 0
                int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r8 <= 0) goto L8d
                androidx.compose.runtime.FjjWA4N r8 = r7.$timeInSeconds$delegate
                long r3 = com.paytm.android.receivemoney.viewholders.composables.qrsection.ECK8f.sgXstV(r8)
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r1 = "New time -> "
                r8.append(r1)
                r8.append(r3)
                java.lang.String r8 = r8.toString()
                r1 = 0
                com.paytm.android.receivemoney.viewholders.composables.qrsection.ECK8f.sVizei(r1, r8, r2, r1)
                long r3 = java.lang.System.currentTimeMillis()
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r5 = "System "
                r8.append(r5)
                r8.append(r3)
                java.lang.String r8 = r8.toString()
                com.paytm.android.receivemoney.viewholders.composables.qrsection.ECK8f.sVizei(r1, r8, r2, r1)
                net.one97.storefront.utils.SFDateUtils$Companion r8 = net.one97.storefront.utils.SFDateUtils.INSTANCE
                java.lang.String r3 = r7.$qrCampaignExpiryDate
                java.lang.Long r8 = r8.sfDateInUTCMillis(r3)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "sfDateInUTCMillis(expiryDate) "
                r3.append(r4)
                r3.append(r8)
                java.lang.String r8 = r3.toString()
                com.paytm.android.receivemoney.viewholders.composables.qrsection.ECK8f.sVizei(r1, r8, r2, r1)
                r7.label = r2
                r3 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r8 = kotlinx.coroutines.VX4rr.aXYSYCVY(r3, r7)
                if (r8 != r0) goto L80
                return r0
            L80:
                androidx.compose.runtime.FjjWA4N r8 = r7.$timeInSeconds$delegate
                long r3 = com.paytm.android.receivemoney.viewholders.composables.qrsection.ECK8f.sgXstV(r8)
                r5 = 1
                long r3 = r3 - r5
                com.paytm.android.receivemoney.viewholders.composables.qrsection.ECK8f.ydGaB1bU(r8, r3)
                goto L1a
            L8d:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.receivemoney.viewholders.composables.qrsection.ECK8f.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(boolean z10, String str) {
            this.njNibPNp = z10;
            this.vo5p9AUA = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit eLbhX59K(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.foundation.layout.Lx1jI GoldenQRTimerContainer, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            Intrinsics.checkNotNullParameter(GoldenQRTimerContainer, "$this$GoldenQRTimerContainer");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa.mTWLV(GoldenQRTimerContainer) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1487909387, i11, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.GoldenQRTimer.<anonymous> (GoldenQRTimer.kt:73)");
            }
            if (!this.njNibPNp) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(7));
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhDUI84 = GoldenQRTimerContainer.dUI84(jqavhQLLw0g, mY3jR2.ivfTYNl());
                sFMiYa.rJCQt16(1935105830);
                Object objSgXstV = sFMiYa.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.Kuh1mAB7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ECK8f.MY3jR.eLbhX59K((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhDUI84, true, (Function1) objSgXstV);
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY();
                String str = this.vo5p9AUA;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY, interfaceC0503RFQ3AA8Rjljd6i, sFMiYa, 54);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhELbhX59K);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.material3.IvVqPzQ.aXYSYCVY("Ending in", androidx.compose.foundation.layout.BcXKTU.eszJ2B0a.eszJ2B0a(mY3jR, 1.0f, false), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textUniversalLight, sFMiYa, 0), fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(0.0f, fxz8mb.H8UuVVi.aXYSYCVY.aXYSYCVY()), null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744316, null), sFMiYa, 6, 3120, 55292);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa, 6);
                ECK8f.sMxPLer(str, sFMiYa, 0, 0);
                sFMiYa.dUI84();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            aXYSYCVY((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function4 {
        public final /* synthetic */ long njNibPNp;

        public RFQ3AA8(long j10) {
            this.njNibPNp = j10;
        }

        public final void eszJ2B0a(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            Intrinsics.checkNotNullParameter(digit, "digit");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-117710403, i10, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.TickingDigit.<anonymous> (GoldenQRTimer.kt:267)");
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3BsO5Vo = ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo();
            long jEszJ2B0a = fxz8mb.XR9Xco.eszJ2B0a(0.0f, fxz8mb.H8UuVVi.aXYSYCVY.aXYSYCVY());
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(digit, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3BsO5Vo, this.njNibPNp, fxz8mb.XR9Xco.rjljd6i(10), null, null, null, null, null, jEszJ2B0a, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744316, null), sFMiYa, (i10 >> 3) & 14, 0, 65534);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            eszJ2B0a((androidx.compose.animation.LNd998w) obj, (String) obj2, (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final long aNB31q(String str) {
        return Math.max(TimerUtils.INSTANCE.getTimeDifference(str) / ((long) 1000), 0L);
    }

    public static final Unit bsO5Vo(androidx.compose.ui.JQAVH jqavh, Function3 function3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        n84TFkA9(jqavh, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY(String str, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        sMxPLer(str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit ceTXybVl(String str, long j10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        gA0EO(str, j10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void d3penA(final Pair digits, final String unit, final long j10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(digits, "digits");
        Intrinsics.checkNotNullParameter(unit, "unit");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-570935466);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(digits) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(unit) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j10) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-570935466, i11, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.TimerDisplay (GoldenQRTimer.kt:240)");
            }
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(24), fxz8mb.GU39Hcg.qLLw0g(20)), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(1845493760), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(4)));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            int i12 = i11 >> 3;
            int i13 = i12 & 112;
            gA0EO(String.valueOf(((Character) digits.getFirst()).charValue()), j10, sFMiYaMK94T, i13);
            gA0EO(String.valueOf(((Character) digits.getSecond()).charValue()), j10, sFMiYaMK94T, i13);
            uYRSwDm(unit, j10, sFMiYaMK94T, i12 & 126);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.RNKsLmd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ECK8f.f4bPf(digits, unit, j10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final long eImdmIyv(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).longValue();
    }

    public static final void eTQUrp(final Pair pair, final Pair pair2, final Pair pair3, final Pair pair4, final long j10, final long j11, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        Pair pair5;
        int i11;
        long j12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(865616571);
        if ((i10 & 6) == 0) {
            pair5 = pair;
            i11 = (sFMiYaMK94T.mTWLV(pair5) ? 4 : 2) | i10;
        } else {
            pair5 = pair;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(pair2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(pair3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(pair4) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            j12 = j10;
            i11 |= sFMiYaMK94T.bsO5Vo(j12) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            j12 = j10;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j11) ? 131072 : 65536;
        }
        int i12 = i11;
        if ((74899 & i12) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(865616571, i12, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.HandleDDHHMMSSComposeUI (GoldenQRTimer.kt:219)");
            }
            int i13 = i12 >> 6;
            int i14 = i13 & 896;
            d3penA(pair5, "d", j12, sFMiYaMK94T, (i12 & 14) | 48 | i14);
            int i15 = (i12 >> 15) & 14;
            wtGiK9b(j11, sFMiYaMK94T, i15);
            d3penA(pair2, "h", j10, sFMiYaMK94T, ((i12 >> 3) & 14) | 48 | i14);
            wtGiK9b(j11, sFMiYaMK94T, i15);
            d3penA(pair3, p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, j10, sFMiYaMK94T, (i13 & 14) | 48 | i14);
            wtGiK9b(j11, sFMiYaMK94T, i15);
            d3penA(pair4, "s", j10, sFMiYaMK94T, ((i12 >> 9) & 14) | 48 | i14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.AfGFIA
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ECK8f.nyeBEo(pair, pair2, pair3, pair4, j10, j11, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit f4bPf(Pair pair, String str, long j10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        d3penA(pair, str, j10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final androidx.compose.animation.NUIvmoc fk0tr(androidx.compose.animation.XbU7b AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return androidx.compose.animation.AAnYcst.ivfTYNl(androidx.compose.animation.Jg4Z0Io9.fk0tr(null, new Function1() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.UvR31Td
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(ECK8f.z3luKc(((Integer) obj).intValue()));
            }
        }, 1, null), androidx.compose.animation.Jg4Z0Io9.f4bPf(null, new Function1() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.O0DWnU
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(ECK8f.egsKh(((Integer) obj).intValue()));
            }
        }, 1, null));
    }

    public static final void gA0EO(String str, final long j10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        final String str2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(109912467);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            str2 = str;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(109912467, i11, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.TickingDigit (GoldenQRTimer.kt:261)");
            }
            sFMiYaMK94T.rJCQt16(-2008894602);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ECK8f.fk0tr((androidx.compose.animation.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            str2 = str;
            androidx.compose.animation.AAnYcst.aXYSYCVY(str2, null, (Function1) objSgXstV, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-117710403, true, new RFQ3AA8(j10), sFMiYaMK94T, 54), sFMiYaMK94T, (i11 & 14) | 1573248, 58);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.UjGBKKw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ECK8f.ceTXybVl(str2, j10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void jAM6dcNA(final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(636891987);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(636891987, i12, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.GoldenQRTimerBackgroundWithCurves (GoldenQRTimer.kt:317)");
            }
            sFMiYaMK94T.rJCQt16(-437917685);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ECK8f.rtsRj((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavh, (Function1) objSgXstV, sFMiYaMK94T, (i12 & 14) | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.BgOcqi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ECK8f.oyaOvpOs(jqavh, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit jdF33N(long j10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        wtGiK9b(j10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Pair m7KrVcu(String str) {
        int length = str.length();
        if (length != 0) {
            return length != 1 ? new Pair(Character.valueOf(str.charAt(str.length() - 2)), Character.valueOf(str.charAt(str.length() - 1))) : new Pair('0', Character.valueOf(str.charAt(0)));
        }
        return new Pair('0', '0');
    }

    public static final void mK94T(androidx.compose.runtime.FjjWA4N fjjWA4N, long j10) {
        fjjWA4N.setValue(Long.valueOf(j10));
    }

    public static final void mTWLV(androidx.compose.ui.JQAVH jqavh, String str, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1509728864);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i14 != 0) {
                str = null;
            }
            if (i15 != 0) {
                z10 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1509728864, i12, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.GoldenQRTimer (GoldenQRTimer.kt:70)");
            }
            n84TFkA9(jqavh, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1487909387, true, new MY3jR(z10, str), sFMiYaMK94T, 54), sFMiYaMK94T, (i12 & 14) | 48, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        final androidx.compose.ui.JQAVH jqavh2 = jqavh;
        final String str2 = str;
        final boolean z11 = z10;
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.QLaNltKD
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ECK8f.rJCQt16(jqavh2, str2, z11, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:58:0x0203  */
    /* JADX WARN: Code duplicated, block: B:61:0x0222  */
    /* JADX WARN: Code duplicated, block: B:63:0x0230  */
    /* JADX WARN: Code duplicated, block: B:66:0x025c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0267  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void n84TFkA9(androidx.compose.ui.JQAVH jqavh, Function3 function3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        final androidx.compose.ui.JQAVH jqavh2;
        int i12;
        Function3 function4;
        int i13;
        androidx.compose.ui.JQAVH jqavh3;
        Function3 function3EszJ2B0a;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        final Function3 function5;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1489726724);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 == 0) {
            if ((i10 & 48) == 0) {
                function4 = function3;
                i12 |= sFMiYaMK94T.aNB31q(function4) ? 32 : 16;
            }
            i13 = i12;
            if ((i13 & 19) == 18 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i15 != 0) {
                    function3EszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a();
                } else {
                    function3EszJ2B0a = function4;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1489726724, i13, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.GoldenQRTimerContainer (GoldenQRTimer.kt:110)");
                }
                androidx.compose.ui.JQAVH jqavhEImdmIyv = androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(34)), fxz8mb.GU39Hcg.qLLw0g(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN), 0.0f, 2, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEImdmIyv);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                int i16 = p760z3.Lx1jI.golden_qr_timer_bg_notch;
                Function3 function6 = function3EszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(i16, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                float f10 = 19;
                float f11 = 6;
                androidx.compose.ui.JQAVH jqavh4 = jqavh3;
                function5 = function6;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, null, bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11)), mY3jR.yxejkub()), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i16, sFMiYaMK94T, 0), null, bv3FS.dUI84(androidx.compose.ui.graphics.WEiZIW.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11)), -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131070, null), mY3jR.uYRSwDm()), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
                float f12 = 7;
                jAM6dcNA(bv3FS.dUI84(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, 2, null), mY3jR.ivfTYNl()), sFMiYaMK94T, 0, 0);
                androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, 2, null), 0.0f, 1, null), mY3jR.ivfTYNl());
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI84);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                function5.invoke(bv3FS, sFMiYaMK94T, Integer.valueOf(6 | (i13 & 112)));
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh4;
            } else {
                sFMiYaMK94T.qLLw0g();
                function5 = function4;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.YcaGN
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ECK8f.bsO5Vo(jqavh2, function5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        function4 = function3;
        i13 = i12;
        if ((i13 & 19) == 18) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i15 != 0) {
                function3EszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a();
            } else {
                function3EszJ2B0a = function4;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1489726724, i13, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.GoldenQRTimerContainer (GoldenQRTimer.kt:110)");
            }
            androidx.compose.ui.JQAVH jqavhEImdmIyv2 = androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(34)), fxz8mb.GU39Hcg.qLLw0g(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN), 0.0f, 2, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEImdmIyv2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            int i17 = p760z3.Lx1jI.golden_qr_timer_bg_notch;
            Function3 function7 = function3EszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(i17, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f13 = 19;
            float f14 = 6;
            androidx.compose.ui.JQAVH jqavh5 = jqavh3;
            function5 = function7;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K2, null, bv3FS2.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f14)), mY3jR4.yxejkub()), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i17, sFMiYaMK94T, 0), null, bv3FS2.dUI84(androidx.compose.ui.graphics.WEiZIW.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f14)), -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131070, null), mY3jR4.uYRSwDm()), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
            float f15 = 7;
            jAM6dcNA(bv3FS2.dUI84(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR6, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f15), 0.0f, 2, null), mY3jR4.ivfTYNl()), sFMiYaMK94T, 0, 0);
            androidx.compose.ui.JQAVH jqavhDUI85 = bv3FS2.dUI84(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f15), 0.0f, 2, null), 0.0f, 1, null), mY3jR4.ivfTYNl());
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI85);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn4, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            function5.invoke(bv3FS2, sFMiYaMK94T, Integer.valueOf(6 | (i13 & 112)));
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh5;
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i15 != 0) {
                function3EszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a();
            } else {
                function3EszJ2B0a = function4;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1489726724, i13, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.GoldenQRTimerContainer (GoldenQRTimer.kt:110)");
            }
            androidx.compose.ui.JQAVH jqavhEImdmIyv3 = androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(34)), fxz8mb.GU39Hcg.qLLw0g(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN), 0.0f, 2, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR7.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEImdmIyv3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            int i18 = p760z3.Lx1jI.golden_qr_timer_bg_notch;
            Function3 function8 = function3EszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(i18, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR9 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f16 = 19;
            float f17 = 6;
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            function5 = function8;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K3, null, bv3FS3.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR9, fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(f17)), mY3jR7.yxejkub()), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i18, sFMiYaMK94T, 0), null, bv3FS3.dUI84(androidx.compose.ui.graphics.WEiZIW.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR9, fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(f17)), -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131070, null), mY3jR7.uYRSwDm()), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
            float f18 = 7;
            jAM6dcNA(bv3FS3.dUI84(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR9, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f18), 0.0f, 2, null), mY3jR7.ivfTYNl()), sFMiYaMK94T, 0, 0);
            androidx.compose.ui.JQAVH jqavhDUI86 = bv3FS3.dUI84(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR9, fxz8mb.GU39Hcg.qLLw0g(f18), 0.0f, 2, null), 0.0f, 1, null), mY3jR7.ivfTYNl());
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR7.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI86);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn6, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR8.dUI84());
            function2AXYSYCVY2 = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR8.osx7Pl0E());
            function5.invoke(bv3FS3, sFMiYaMK94T, Integer.valueOf(6 | (i13 & 112)));
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh6;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.YcaGN
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ECK8f.bsO5Vo(jqavh2, function5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit nyeBEo(Pair pair, Pair pair2, Pair pair3, Pair pair4, long j10, long j11, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        eTQUrp(pair, pair2, pair3, pair4, j10, j11, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        jAM6dcNA(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(androidx.compose.ui.JQAVH jqavh, String str, boolean z10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        mTWLV(jqavh, str, z10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(androidx.compose.ui.graphics.drawscope.XbU7b Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(Canvas.eszJ2B0a());
        float fDUI84 = fu36n3.VVpVRy.dUI84(Canvas.eszJ2B0a());
        float fWsnPLH = Canvas.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(20));
        float f10 = 4;
        float fWsnPLH2 = Canvas.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10)) + 0;
        float fWsnPLH3 = (fRjljd6i - fWsnPLH) - Canvas.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
        FjpcyPCD fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
        fjpcyPCDEszJ2B0a.eszJ2B0a(fWsnPLH2, 0.0f);
        float f11 = fDUI84 * 0.1f;
        float f12 = fDUI84 * 0.9f;
        fjpcyPCDEszJ2B0a.eLbhX59K(fWsnPLH2 + (0.3f * fWsnPLH), f11, fWsnPLH2 + (0.1f * fWsnPLH), f12, fWsnPLH2 + fWsnPLH, fDUI84);
        fjpcyPCDEszJ2B0a.aXYSYCVY(fWsnPLH3, fDUI84);
        fjpcyPCDEszJ2B0a.eLbhX59K(fWsnPLH3 + (0.9f * fWsnPLH), f12, (0.7f * fWsnPLH) + fWsnPLH3, f11, fWsnPLH3 + fWsnPLH, 0.0f);
        fjpcyPCDEszJ2B0a.aXYSYCVY(fWsnPLH2, 0.0f);
        fjpcyPCDEszJ2B0a.close();
        androidx.compose.ui.graphics.drawscope.XbU7b.pv6OM(Canvas, fjpcyPCDEszJ2B0a, androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292256579L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4285551907L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292256579L))}), fu36n3.GU39Hcg.eszJ2B0a(0.0f, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(Canvas.eszJ2B0a()), 0.0f), 0, 8, null), 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    public static final void sMxPLer(final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-917481059);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                str = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-917481059, i12, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.GoldenQRTimerDisplay (GoldenQRTimer.kt:161)");
            }
            sFMiYaMK94T.rJCQt16(-953429705);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(aNB31q(str)), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-953424843);
            boolean z10 = (i12 & 14) == 4;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new AAnYcst(str, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            long jEImdmIyv = eImdmIyv(fjjWA4N);
            sFMiYaMK94T.rJCQt16(-953412194);
            boolean zBsO5Vo = sFMiYaMK94T.bsO5Vo(jEImdmIyv);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zBsO5Vo || objSgXstV3 == mY3jR.eszJ2B0a()) {
                String dateFormatterForDDHHMMSS = TimerUtils.INSTANCE.getDateFormatterForDDHHMMSS(eImdmIyv(fjjWA4N));
                if (dateFormatterForDDHHMMSS.length() == 0) {
                    dateFormatterForDDHHMMSS = "00";
                } else if (dateFormatterForDDHHMMSS.compareTo("99") > 0) {
                    dateFormatterForDDHHMMSS = "99";
                }
                objSgXstV3 = m7KrVcu(dateFormatterForDDHHMMSS);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Pair pair = (Pair) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            long jEImdmIyv2 = eImdmIyv(fjjWA4N);
            sFMiYaMK94T.rJCQt16(-953402422);
            boolean zBsO5Vo2 = sFMiYaMK94T.bsO5Vo(jEImdmIyv2);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zBsO5Vo2 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = m7KrVcu(TimerUtils.INSTANCE.getHoursFormatterForDDHHMMSS(eImdmIyv(fjjWA4N)));
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            Pair pair2 = (Pair) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            long jEImdmIyv3 = eImdmIyv(fjjWA4N);
            sFMiYaMK94T.rJCQt16(-953398156);
            boolean zBsO5Vo3 = sFMiYaMK94T.bsO5Vo(jEImdmIyv3);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zBsO5Vo3 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = m7KrVcu(TimerUtils.INSTANCE.getMinutesFormatterForDDHHMMSSorHHMMSS(eImdmIyv(fjjWA4N)));
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            Pair pair3 = (Pair) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            long jEImdmIyv4 = eImdmIyv(fjjWA4N);
            sFMiYaMK94T.rJCQt16(-953393574);
            boolean zBsO5Vo4 = sFMiYaMK94T.bsO5Vo(jEImdmIyv4);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zBsO5Vo4 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = m7KrVcu(TimerUtils.INSTANCE.getSecondsFormatterForMMSSorHHMMSSorDDHHMMSS(eImdmIyv(fjjWA4N)));
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            int i14 = Kc.AAnYcst.textUniversalLight;
            eTQUrp(pair, pair2, pair3, (Pair) objSgXstV6, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i14, sFMiYaMK94T, 0), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i14, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.FsJiNjAN
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ECK8f.c1pvtY(str, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static /* synthetic */ void sVizei(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "GoldenQRTimer";
        }
        fIz14cTt(str, str2);
    }

    public static final void uYRSwDm(final String str, final long j10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1879189854);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(str) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1879189854, i11, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.FixedDigit (GoldenQRTimer.kt:283)");
            }
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), j10, fxz8mb.XR9Xco.rjljd6i(10), null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(0.0f, fxz8mb.H8UuVVi.aXYSYCVY.aXYSYCVY()), null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744316, null), sFMiYa2, i11 & 14, 0, 65534);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.QChIE25g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ECK8f.yxejkub(str, j10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void wtGiK9b(long j10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final long j11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(816967467);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.bsO5Vo(j10) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            j11 = j10;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(816967467, i11, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.Separator (GoldenQRTimer.kt:296)");
            }
            sFMiYa2 = sFMiYaMK94T;
            j11 = j10;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(p497q7.SFMiYa.COLON, androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(12)), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(3), 0.0f, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), j10, fxz8mb.XR9Xco.rjljd6i(10), null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(0.0f, fxz8mb.H8UuVVi.aXYSYCVY.aXYSYCVY()), null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744316, null), sFMiYa2, 54, 0, 65532);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.I1KGSb0S
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ECK8f.jdF33N(j11, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit yxejkub(String str, long j10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        uYRSwDm(str, j10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final int z3luKc(int i10) {
        return -i10;
    }

    public static final int egsKh(int i10) {
        return i10;
    }

    public static final void fIz14cTt(String str, String str2) {
    }
}
