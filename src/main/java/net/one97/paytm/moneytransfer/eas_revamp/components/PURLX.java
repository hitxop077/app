package net.one97.paytm.moneytransfer.eas_revamp.components;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p028ap.ScreenLogoConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class PURLX {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $isDarkMode;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isVisible$delegate;
        final /* synthetic */ ScreenLogoConfig $logoConfig;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $logoDrawable$delegate;
        final /* synthetic */ String $screenName;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.components.PURLX$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1660MY3jR implements B7.RFQ3AA8 {
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N aXYSYCVY;
            public final /* synthetic */ Context eszJ2B0a;

            public C1660MY3jR(Context context, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.eszJ2B0a = context;
                this.aXYSYCVY = fjjWA4N;
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                androidx.compose.runtime.FjjWA4N fjjWA4N = this.aXYSYCVY;
                if (drawable == null) {
                    drawable = fc6oya3h.RFQ3AA8.osx7Pl0E(this.eszJ2B0a, net.one97.paytm.moneytransfer.NUIvmoc.ic_powered_by_upi_logo_new);
                }
                PURLX.osx7Pl0E(fjjWA4N, drawable);
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                PURLX.osx7Pl0E(this.aXYSYCVY, fc6oya3h.RFQ3AA8.osx7Pl0E(this.eszJ2B0a, net.one97.paytm.moneytransfer.NUIvmoc.ic_powered_by_upi_logo_new));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ScreenLogoConfig screenLogoConfig, Context context, String str, boolean z10, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$logoConfig = screenLogoConfig;
            this.$context = context;
            this.$screenName = str;
            this.$isDarkMode = z10;
            this.$logoDrawable$delegate = fjjWA4N;
            this.$isVisible$delegate = fjjWA4N2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$logoConfig, this.$context, this.$screenName, this.$isDarkMode, this.$logoDrawable$delegate, this.$isVisible$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ScreenLogoConfig screenLogoConfig = this.$logoConfig;
            if (screenLogoConfig == null) {
                PURLX.osx7Pl0E(this.$logoDrawable$delegate, fc6oya3h.RFQ3AA8.osx7Pl0E(this.$context, net.one97.paytm.moneytransfer.NUIvmoc.ic_powered_by_upi_logo_new));
            } else if (screenLogoConfig.getEnabled()) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.$context).bJd1xA("TPAP_MONEYTRANSFER", this.$screenName), this.$isDarkMode ? this.$logoConfig.getUltraThemeUrl() : this.$logoConfig.getLightThemeUrl(), null, 2, null).gbFHS2(null, new C1660MY3jR(this.$context, this.$logoDrawable$delegate));
            } else {
                PURLX.oZ7qYn(this.$isVisible$delegate, false);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final boolean dUI84(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:105:0x0209  */
    /* JADX WARN: Code duplicated, block: B:107:0x0217  */
    /* JADX WARN: Code duplicated, block: B:111:0x023b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0264  */
    /* JADX WARN: Code duplicated, block: B:119:0x026e  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:65:0x0101  */
    /* JADX WARN: Code duplicated, block: B:66:0x0103  */
    /* JADX WARN: Code duplicated, block: B:69:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x010b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0113  */
    /* JADX WARN: Code duplicated, block: B:77:0x0121  */
    /* JADX WARN: Code duplicated, block: B:80:0x0148  */
    /* JADX WARN: Code duplicated, block: B:82:0x0158  */
    /* JADX WARN: Code duplicated, block: B:85:0x0173  */
    /* JADX WARN: Code duplicated, block: B:89:0x0182  */
    /* JADX WARN: Code duplicated, block: B:92:0x0198  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:98:0x01da  */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v22 */
    public static final void eLbhX59K(final androidx.compose.ui.JQAVH modifier, String screenName, boolean z10, final ScreenLogoConfig screenLogoConfig, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        boolean z11;
        int i13;
        int i14;
        boolean z12;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV2;
        androidx.compose.runtime.FjjWA4N fjjWA4N2;
        Context context;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objSgXstV3;
        androidx.compose.runtime.FjjWA4N fjjWA4N3;
        androidx.compose.runtime.FjjWA4N fjjWA4N4;
        String str;
        Context context2;
        boolean z16;
        Object objSgXstV4;
        long jIvfTYNl;
        ?? r10;
        float fQLLw0g;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Drawable drawableZDWsfFRp;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(71992013);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(screenName) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & 384) == 0) {
                z11 = z10;
                i12 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(screenLogoConfig)) {
                    i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i13;
            }
            i14 = i12;
            if ((i14 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(71992013, i14, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.PoweredByLogo (PoweredByLogo.kt:38)");
                }
                sFMiYaMK94T.rJCQt16(975011668);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(975013769);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                sFMiYaMK94T.rJCQt16(975018212);
                boolean zANB31q = sFMiYaMK94T.aNB31q(screenLogoConfig) | sFMiYaMK94T.aNB31q(context);
                if ((i14 & 112) == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z17 = z13 | zANB31q;
                if ((i14 & 896) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z17;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (!z15 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    fjjWA4N3 = fjjWA4N;
                    fjjWA4N4 = fjjWA4N2;
                    str = screenName;
                    MY3jR mY3jR2 = new MY3jR(screenLogoConfig, context, str, z12, fjjWA4N3, fjjWA4N4, null);
                    boolean z18 = z12;
                    context2 = context;
                    z16 = z18;
                    sFMiYaMK94T.z3luKc(mY3jR2);
                    objSgXstV3 = mY3jR2;
                } else {
                    fjjWA4N3 = fjjWA4N;
                    z16 = z12;
                    context2 = context;
                    fjjWA4N4 = fjjWA4N2;
                    str = screenName;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(screenLogoConfig, (Function2) objSgXstV3, sFMiYaMK94T, (i14 >> 9) & 14);
                if (dUI84(fjjWA4N4)) {
                    sFMiYaMK94T.rJCQt16(975056871);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.SQB1Upd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PURLX.rjljd6i((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(modifier, false, (Function1) objSgXstV4, 1, null);
                    sFMiYaMK94T.rJCQt16(975059886);
                    if (screenLogoConfig == null && screenLogoConfig.getStripEnabled()) {
                        jIvfTYNl = C7hy1o.uYRSwDm(Kc.AAnYcst.surface1, sFMiYaMK94T, 0);
                    } else {
                        jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                    }
                    long j10 = jIvfTYNl;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhZDWsfFRp, j10, null, 2, null);
                    if (screenLogoConfig == null && screenLogoConfig.getStripEnabled()) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(net.one97.paytm.upi.common.util.U080F.eszJ2B0a.ivfTYNl(str, context2));
                        r10 = 0;
                    } else {
                        r10 = 0;
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    }
                    androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavhZDWsfFRp2, 0.0f, fQLLw0g, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), r10);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    drawableZDWsfFRp = zDWsfFRp(fjjWA4N3);
                    sFMiYaMK94T.rJCQt16(-1456557773);
                    if (drawableZDWsfFRp != null) {
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(p677w7.LNd998w.dUI84(drawableZDWsfFRp, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.powered_by_logo, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z11 = z16;
            } else {
                sFMiYaMK94T.qLLw0g();
                str = screenName;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final String str2 = str;
                final boolean z19 = z11;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WhHljYR
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PURLX.ivfTYNl(modifier, str2, z19, screenLogoConfig, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        z11 = z10;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(screenLogoConfig)) {
                i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i13;
        }
        i14 = i12;
        if ((i14 & 1171) == 1170) {
            if (i15 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(71992013, i14, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.PoweredByLogo (PoweredByLogo.kt:38)");
            }
            sFMiYaMK94T.rJCQt16(975011668);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(975013769);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(975018212);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(screenLogoConfig) | sFMiYaMK94T.aNB31q(context);
            if ((i14 & 112) == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z110 = z13 | zANB31q2;
            if ((i14 & 896) == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z14 | z110;
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z15) {
                fjjWA4N3 = fjjWA4N;
                fjjWA4N4 = fjjWA4N2;
                str = screenName;
                MY3jR mY3jR4 = new MY3jR(screenLogoConfig, context, str, z12, fjjWA4N3, fjjWA4N4, null);
                boolean z111 = z12;
                context2 = context;
                z16 = z111;
                sFMiYaMK94T.z3luKc(mY3jR4);
                objSgXstV3 = mY3jR4;
            } else {
                fjjWA4N3 = fjjWA4N;
                fjjWA4N4 = fjjWA4N2;
                str = screenName;
                MY3jR mY3jR5 = new MY3jR(screenLogoConfig, context, str, z12, fjjWA4N3, fjjWA4N4, null);
                boolean z112 = z12;
                context2 = context;
                z16 = z112;
                sFMiYaMK94T.z3luKc(mY3jR5);
                objSgXstV3 = mY3jR5;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(screenLogoConfig, (Function2) objSgXstV3, sFMiYaMK94T, (i14 >> 9) & 14);
            if (dUI84(fjjWA4N4)) {
                sFMiYaMK94T.rJCQt16(975056871);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.SQB1Upd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PURLX.rjljd6i((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(modifier, false, (Function1) objSgXstV4, 1, null);
                sFMiYaMK94T.rJCQt16(975059886);
                if (screenLogoConfig == null) {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                } else {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                }
                long j11 = jIvfTYNl;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhZDWsfFRp3, j11, null, 2, null);
                if (screenLogoConfig == null) {
                    r10 = 0;
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    r10 = 0;
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                }
                androidx.compose.ui.JQAVH jqavhQ1ORKN2 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavhZDWsfFRp4, 0.0f, fQLLw0g, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), r10);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR6.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR6.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR6.dUI84());
                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                drawableZDWsfFRp = zDWsfFRp(fjjWA4N3);
                sFMiYaMK94T.rJCQt16(-1456557773);
                if (drawableZDWsfFRp != null) {
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(p677w7.LNd998w.dUI84(drawableZDWsfFRp, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.powered_by_logo, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z11 = z16;
        } else {
            if (i15 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(71992013, i14, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.PoweredByLogo (PoweredByLogo.kt:38)");
            }
            sFMiYaMK94T.rJCQt16(975011668);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(975013769);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(975018212);
            boolean zANB31q3 = sFMiYaMK94T.aNB31q(screenLogoConfig) | sFMiYaMK94T.aNB31q(context);
            if ((i14 & 112) == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z113 = z13 | zANB31q3;
            if ((i14 & 896) == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z14 | z113;
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z15) {
                fjjWA4N3 = fjjWA4N;
                fjjWA4N4 = fjjWA4N2;
                str = screenName;
                MY3jR mY3jR7 = new MY3jR(screenLogoConfig, context, str, z12, fjjWA4N3, fjjWA4N4, null);
                boolean z114 = z12;
                context2 = context;
                z16 = z114;
                sFMiYaMK94T.z3luKc(mY3jR7);
                objSgXstV3 = mY3jR7;
            } else {
                fjjWA4N3 = fjjWA4N;
                fjjWA4N4 = fjjWA4N2;
                str = screenName;
                MY3jR mY3jR8 = new MY3jR(screenLogoConfig, context, str, z12, fjjWA4N3, fjjWA4N4, null);
                boolean z115 = z12;
                context2 = context;
                z16 = z115;
                sFMiYaMK94T.z3luKc(mY3jR8);
                objSgXstV3 = mY3jR8;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(screenLogoConfig, (Function2) objSgXstV3, sFMiYaMK94T, (i14 >> 9) & 14);
            if (dUI84(fjjWA4N4)) {
                sFMiYaMK94T.rJCQt16(975056871);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.SQB1Upd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PURLX.rjljd6i((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(modifier, false, (Function1) objSgXstV4, 1, null);
                sFMiYaMK94T.rJCQt16(975059886);
                if (screenLogoConfig == null) {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                } else {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                }
                long j12 = jIvfTYNl;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhZDWsfFRp5, j12, null, 2, null);
                if (screenLogoConfig == null) {
                    r10 = 0;
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    r10 = 0;
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                }
                androidx.compose.ui.JQAVH jqavhQ1ORKN3 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavhZDWsfFRp6, 0.0f, fQLLw0g, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), r10);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR9.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR9.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR9.dUI84());
                function2AXYSYCVY = mY3jR9.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR9.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                drawableZDWsfFRp = zDWsfFRp(fjjWA4N3);
                sFMiYaMK94T.rJCQt16(-1456557773);
                if (drawableZDWsfFRp != null) {
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(p677w7.LNd998w.dUI84(drawableZDWsfFRp, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.powered_by_logo, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z11 = z16;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final String str3 = str;
            final boolean z116 = z11;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WhHljYR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PURLX.ivfTYNl(modifier, str3, z116, screenLogoConfig, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(androidx.compose.ui.JQAVH jqavh, String str, boolean z10, ScreenLogoConfig screenLogoConfig, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(jqavh, str, z10, screenLogoConfig, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final void osx7Pl0E(androidx.compose.runtime.FjjWA4N fjjWA4N, Drawable drawable) {
        fjjWA4N.setValue(drawable);
    }

    public static final Unit rjljd6i(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "powered-by-logo");
        return Unit.INSTANCE;
    }

    public static final Drawable zDWsfFRp(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (Drawable) fjjWA4N.getValue();
    }
}
