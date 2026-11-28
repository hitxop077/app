package com.paytm.android.chat.ui.screen;

import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class JjvEnYw {
    public static final Unit dUI84(androidx.compose.ui.JQAVH jqavh, boolean z10, Function0 function0, Function0 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(jqavh, z10, function0, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit ivfTYNl(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(androidx.compose.ui.JQAVH jqavh, final boolean z10, final Function0 allowContactAccess, final Function0 navigateToPrivacyPolicy, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(allowContactAccess, "allowContactAccess");
        Intrinsics.checkNotNullParameter(navigateToPrivacyPolicy, "navigateToPrivacyPolicy");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1291961690);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(allowContactAccess) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(navigateToPrivacyPolicy) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1155) == 1154 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1291961690, i12, -1, "com.paytm.android.chat.ui.screen.ContactAccessBanner (ContactAccessBanner.kt:49)");
            }
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh4, fxz8mb.GU39Hcg.qLLw0g(40));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = mY3jR.dUI84();
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 10;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, aAnYcstDUI84, sFMiYaMK94T, 54);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
            Function0 function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.ic_contact_permission_new, sFMiYaMK94T, 0), null, androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(56), fxz8mb.GU39Hcg.qLLw0g(70)), null, null, 0.0f, null, sFMiYaMK94T, 432, 120);
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_permission_banner_title, sFMiYaMK94T, 0);
            androidx.compose.material.AL02fFI aL02fFI = androidx.compose.material.AL02fFI.eszJ2B0a;
            int i14 = androidx.compose.material.AL02fFI.aXYSYCVY;
            androidx.compose.ui.text.ZTkvew3 zTkvew3DUI84 = aL02fFI.eLbhX59K(sFMiYaMK94T, i14).dUI84();
            long jM7KrVcu = Ncz6mJ.m7KrVcu(14, sFMiYaMK94T, 6);
            androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR4 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            androidx.compose.ui.text.font.ZKBAd zKBAdOZ7qYn = mY3jR4.oZ7qYn();
            long jDUI84 = fxz8mb.XR9Xco.dUI84(0.02d);
            fxz8mb.XR9Xco.aXYSYCVY(jDUI84);
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3DUI84, 0L, jM7KrVcu, zKBAdOZ7qYn, null, null, null, null, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jDUI84), -fxz8mb.Jg4Z0Io9.oZ7qYn(jDUI84)), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777081, null);
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            int iEszJ2B0a3 = mY3jR5.eszJ2B0a();
            int i15 = Kc.AAnYcst.textNeutralStrong;
            androidx.compose.material.HTDmd.aXYSYCVY(strAXYSYCVY, null, AppUtilKt.rtsRj(i15, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 0, 65018);
            float f11 = 4;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
            androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_permission_banner_title_to_mobile, sFMiYaMK94T, 0), null, AppUtilKt.rtsRj(i15, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR5.eszJ2B0a()), 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(aL02fFI.eLbhX59K(sFMiYaMK94T, i14).dUI84(), 0L, Ncz6mJ.m7KrVcu(12, sFMiYaMK94T, 6), mY3jR4.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null), sFMiYaMK94T, 0, 0, 65018);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_permission_banner_privacy_to_mobile, sFMiYaMK94T, 0);
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl2 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(aL02fFI.eLbhX59K(sFMiYaMK94T, i14).dUI84(), 0L, Ncz6mJ.m7KrVcu(12, sFMiYaMK94T, 6), mY3jR4.dUI84(), null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16773113, null);
            int iEszJ2B0a4 = mY3jR5.eszJ2B0a();
            long jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.textPrimaryMedium, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(5004770);
            boolean z11 = (i12 & 7168) == 2048;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IY86dI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JjvEnYw.ivfTYNl(navigateToPrivacyPolicy);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR3, false, null, null, (Function0) objSgXstV, 7, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.Sg6cNNJ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JjvEnYw.osx7Pl0E((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material.HTDmd.aXYSYCVY(strAXYSYCVY2, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp, false, (Function1) objSgXstV2, 1, null), jRtsRj, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a4), 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl2, sFMiYaMK94T, 0, 0, 65016);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(16)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavh5 = jqavh4;
            androidx.compose.material.GU39Hcg.zDWsfFRp(allowContactAccess, null, false, null, null, r11p5ikb.GU39Hcg.eLbhX59K(r11p5ikb.RFQ3AA8.aXYSYCVY(fxz8mb.GU39Hcg.qLLw0g(18))), null, androidx.compose.material.XbU7b.eszJ2B0a.eszJ2B0a(AppUtilKt.rtsRj(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0), 0L, 0L, 0L, sFMiYaMK94T, androidx.compose.material.XbU7b.q1ORKN << 12, 14), null, Uax1Qkb.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, ((i12 >> 6) & 14) | 805306368, 350);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh5;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.H2DWl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JjvEnYw.dUI84(jqavh3, z10, allowContactAccess, navigateToPrivacyPolicy, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
