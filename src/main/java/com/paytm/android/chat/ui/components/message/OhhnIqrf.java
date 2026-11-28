package com.paytm.android.chat.ui.components.message;

import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class OhhnIqrf {
    public static final MCUSO aXYSYCVY;
    public static final com.paytm.android.chat.bean.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function1 {
        public static final AAnYcst njNibPNp = new AAnYcst();

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5.HicDZW $message$inlined;
        final /* synthetic */ Function0 $onHelpersChanged;
        final /* synthetic */ Function0 $rememberCTAClick$inlined;
        final /* synthetic */ androidx.constraintlayout.compose.Bv3FS $scope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(androidx.constraintlayout.compose.Bv3FS bv3FS, int i10, Function0 function0, com.paytm.android.chat.data.models.messages.W7Cnq5.HicDZW hicDZW, Function0 function1) {
            super(2);
            this.$scope = bv3FS;
            this.$onHelpersChanged = function0;
            this.$message$inlined = hicDZW;
            this.$rememberCTAClick$inlined = function1;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v10 */
        /* JADX WARN: Type inference failed for: r11v11 */
        /* JADX WARN: Type inference failed for: r11v12 */
        /* JADX WARN: Type inference failed for: r11v13 */
        /* JADX WARN: Type inference failed for: r11v14 */
        /* JADX WARN: Type inference failed for: r14v8 */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r6v7 */
        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            int i12;
            Object obj;
            int i13;
            int i14;
            ?? r11;
            char c10;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            int i15 = 1;
            char c11 = 2;
            if (((i10 & 11) ^ 2) == 0 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            int iRjljd6i = this.$scope.rjljd6i();
            this.$scope.zPJpxWz();
            androidx.constraintlayout.compose.Bv3FS bv3FS = this.$scope;
            sFMiYa2.rJCQt16(1366150907);
            androidx.constraintlayout.compose.Bv3FS.AAnYcst aAnYcstUYRSwDm = bv3FS.uYRSwDm();
            androidx.constraintlayout.compose.XbU7b xbU7bEszJ2B0a = aAnYcstUYRSwDm.eszJ2B0a();
            aAnYcstUYRSwDm.zDWsfFRp();
            Object obj2 = null;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            int i16 = 1849434622;
            sFMiYa2.rJCQt16(1849434622);
            Object objSgXstV = sFMiYa2.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = MY3jR.njNibPNp;
                sFMiYa2.z3luKc(objSgXstV);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = bv3FS.q1ORKN(jqavhOZ7qYn, xbU7bEszJ2B0a, (Function1) objSgXstV);
            float f10 = 8;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhQ1ORKN, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 5, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYa2, 48);
            ?? r10 = 0;
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYa2.rJCQt16(1973495611);
            int i17 = 0;
            for (Object obj3 : this.$message$inlined.qLLw0g().eszJ2B0a()) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String strEszJ2B0a = ((com.paytm.android.chat.data.models.messages.H8UuVVi) obj3).eszJ2B0a();
                sFMiYa2.rJCQt16(1973497937);
                if (strEszJ2B0a == null) {
                    i11 = i15;
                    i14 = iRjljd6i;
                    c10 = c11;
                    r11 = r10;
                    i12 = i16;
                    obj = obj2;
                    i13 = i18;
                } else {
                    androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhQ1ORKN2 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(mY3jR2, false, null, this.$rememberCTAClick$inlined, 3, null);
                    sFMiYa2.rJCQt16(i16);
                    Object objSgXstV2 = sFMiYa2.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AAnYcst.njNibPNp;
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    int i19 = i17;
                    i11 = i15;
                    i12 = i16;
                    obj = obj2;
                    i13 = i18;
                    i14 = iRjljd6i;
                    androidx.compose.material.HTDmd.aXYSYCVY(strEszJ2B0a, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN2, r10, (Function1) objSgXstV2, i15, obj2), "mlp-chat-new-generic-message-cta-" + i18), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYa2, r10), sFMiYa2, r10), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY(), sFMiYa, 0, 0, 65528);
                    sFMiYa.rJCQt16(-713188186);
                    if (i19 < this.$message$inlined.qLLw0g().eszJ2B0a().size()) {
                        r11 = 0;
                        float f11 = 6;
                        c10 = 2;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chevron_right, sFMiYa, 0), null, androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(2), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 8, null), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(10)), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconPrimaryStrong, sFMiYa, 0), sFMiYa, 0), 0, 2, null), sFMiYa, 48, 56);
                    } else {
                        r11 = 0;
                        c10 = 2;
                    }
                    sFMiYa.uYRSwDm();
                }
                sFMiYa.uYRSwDm();
                sFMiYa2 = sFMiYa;
                r10 = r11;
                c11 = c10;
                i15 = i11;
                i16 = i12;
                obj2 = obj;
                i17 = i13;
                iRjljd6i = i14;
            }
            sFMiYa.uYRSwDm();
            sFMiYa.dUI84();
            sFMiYa.uYRSwDm();
            if (this.$scope.rjljd6i() != iRjljd6i) {
                this.$onHelpersChanged.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function1 {
        public static final MY3jR njNibPNp = new MY3jR();

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), constrainAs.dUI84().zDWsfFRp(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), constrainAs.dUI84().ivfTYNl(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ androidx.constraintlayout.compose.XR9Xco $measurer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.constraintlayout.compose.XR9Xco xR9Xco) {
            super(1);
            this.$measurer = xR9Xco;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.constraintlayout.compose.LksRT6.eszJ2B0a(semantics, this.$measurer);
        }
    }

    static {
        com.paytm.android.chat.bean.MY3jR mY3jR = new com.paytm.android.chat.bean.MY3jR();
        mY3jR.setBtnText("Click Here");
        eszJ2B0a = mY3jR;
        aXYSYCVY = new MCUSO("Sender", "Money Added in Wallet of Chithal", "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged.", new androidx.compose.ui.text.LNd998w("100", null, null, 6, null), "Updated balance is 2000", CollectionsKt.listOf((Object[]) new com.paytm.android.chat.data.models.messages.H8UuVVi[]{new com.paytm.android.chat.data.models.messages.H8UuVVi("Click HereClick Here ", null, null, 6, null), new com.paytm.android.chat.data.models.messages.H8UuVVi("Click Here C", null, null, 6, null)}), "");
    }

    public static final void dUI84(final String str, final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1335727484);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(str) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1335727484, i12, -1, "com.paytm.android.chat.ui.components.message.WalletBlockQuote (NewGenericNotification.kt:276)");
            }
            float f10 = 8;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(jqavh, androidx.compose.foundation.layout.FsJiNjAN.Min), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f11 = 2;
            androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f11)), 0.0f, 1, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.brandSecondaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, sFMiYaMK94T, 390, 8);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa2, i12 & 14, 0, 65528);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.Ctz0A
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OhhnIqrf.oZ7qYn(str, jqavh, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(Function1 function1) {
        String deeplink = eszJ2B0a.getDeeplink();
        if (deeplink == null) {
            deeplink = "";
        }
        function1.invoke(deeplink);
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(String str, androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        dUI84(str, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.HicDZW hicDZW, boolean z10, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(jqavh, hicDZW, z10, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v18 */
    public static final void zDWsfFRp(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.HicDZW message, final boolean z10, final Function1 onCTAClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        float fEszJ2B0a;
        float fEszJ2B0a2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        int i13;
        int i14;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR3;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        float f10;
        int i15;
        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8;
        androidx.compose.runtime.SFMiYa sFMiYa4;
        final androidx.compose.ui.JQAVH jqavh3;
        String strZDWsfFRp;
        String strIvfTYNl;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onCTAClick, "onCTAClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1945417848);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(message) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onCTAClick) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i17 = i12;
        if ((i17 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa4 = sFMiYaMK94T;
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i16 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1945417848, i17, -1, "com.paytm.android.chat.ui.components.message.NewGenericNotification (NewGenericNotification.kt:75)");
            }
            sFMiYaMK94T.rJCQt16(-1235770558);
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            int i18 = com.paytm.android.chat.O5Z56VT6.dimen_16;
            float fWsnPLH = lNd998w.wsnPLH(yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0));
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1235766986);
            fxz8mb.LNd998w lNd998w2 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            int i19 = com.paytm.android.chat.O5Z56VT6.dimen_08;
            float fWsnPLH2 = lNd998w2.wsnPLH(yse280u.XbU7b.eszJ2B0a(i19, sFMiYaMK94T, 0));
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1235763754);
            float fWsnPLH3 = ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(yse280u.XbU7b.eszJ2B0a(com.paytm.android.chat.O5Z56VT6.dimen_12, sFMiYaMK94T, 0));
            sFMiYaMK94T.uYRSwDm();
            if (message.eLbhX59K()) {
                sFMiYaMK94T.rJCQt16(-1235759566);
                fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(com.paytm.android.chat.O5Z56VT6.dimen_80dp, sFMiYaMK94T, 0);
            } else {
                sFMiYaMK94T.rJCQt16(-1235758032);
                fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            if (message.eLbhX59K()) {
                sFMiYaMK94T.rJCQt16(-1235755088);
                fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0);
            } else {
                sFMiYaMK94T.rJCQt16(-1235753614);
                fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(com.paytm.android.chat.O5Z56VT6.dimen_80dp, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            float fEszJ2B0a3 = yse280u.XbU7b.eszJ2B0a(com.paytm.android.chat.O5Z56VT6.dimen_02, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), null, false, 3, null), fEszJ2B0a, z10 ? fxz8mb.GU39Hcg.qLLw0g(8) : fEszJ2B0a3, fEszJ2B0a2, fEszJ2B0a3);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = mY3jR4.qLLw0g();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstQLLw0g, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
            Function2 function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR6, androidx.compose.foundation.layout.FsJiNjAN.Min);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.osx7Pl0E(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            String str = message.eLbhX59K() ? "mlp-chat-generic-message-sender" : "mlp-chat-generic-message-receiver";
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR6, androidx.compose.foundation.layout.FsJiNjAN.Max), fxz8mb.GU39Hcg.qLLw0g(256), 0.0f, 2, null), null, false, 3, null);
            boolean zELbhX59K = message.eLbhX59K();
            long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            int i20 = Kc.AAnYcst.borderNeutralWeak;
            String str2 = str;
            androidx.compose.ui.JQAVH jqavh5 = jqavh4;
            ?? r10 = 0;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(jqavhETQUrp, zELbhX59K, z10, jEszJ2B0a, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i20, sFMiYaMK94T, 0), sFMiYaMK94T, 0), fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(1), (256 & 256) != 0 ? false : false), yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i19, sFMiYaMK94T, 0)), str2);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 48);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(-987969114);
            if (message.eLbhX59K() || (strZDWsfFRp = message.qLLw0g().zDWsfFRp()) == null || strZDWsfFRp.length() == 0 || (strIvfTYNl = message.qLLw0g().ivfTYNl()) == null) {
                mY3jR = mY3jR6;
                sFMiYa2 = sFMiYaMK94T;
                i13 = 3;
            } else {
                i13 = 3;
                mY3jR = mY3jR6;
                androidx.compose.material.HTDmd.aXYSYCVY(strIvfTYNl, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, null, false, 3, null), "mlp-chat-message_sender-name"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc(), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, 48, 0, 65532);
                sFMiYa2 = sFMiYaMK94T;
                Unit unit = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.text.LNd998w lNd998wELbhX59K = message.qLLw0g().eLbhX59K();
            sFMiYa2.rJCQt16(-987944290);
            if (lNd998wELbhX59K != null) {
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR4.rjljd6i(), sFMiYa2, 48);
                int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, mY3jR);
                Function0 function0EszJ2B0a4 = mY3jR5.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
                Function2 function2AXYSYCVY4 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa2;
                androidx.compose.material.HTDmd.eLbhX59K(lNd998wELbhX59K, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "mlp-chat-new-generic-message-amount"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa2, 0), sFMiYa2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rjljd6i(), sFMiYa5, 48, 0, 131064);
                sFMiYa2 = sFMiYa5;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.txn_success_themed, sFMiYa2, 0), null, null, null, null, 0.0f, null, sFMiYa2, 48, 124);
                sFMiYa2.dUI84();
                Unit unit2 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            String strOsx7Pl0E = message.qLLw0g().osx7Pl0E();
            sFMiYa2.rJCQt16(-987917352);
            if (strOsx7Pl0E == null) {
                mY3jR2 = mY3jR;
                i14 = 8;
            } else {
                i14 = 8;
                androidx.compose.ui.JQAVH.MY3jR mY3jR7 = mY3jR;
                mY3jR2 = mY3jR7;
                androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYa2;
                androidx.compose.material.HTDmd.aXYSYCVY(strOsx7Pl0E, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR7, 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 0.0f, 13, null), "mlp-chat-new-generic-message-title"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa2, 0), sFMiYa2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc(), sFMiYa6, 48, 0, 65528);
                sFMiYa2 = sFMiYa6;
                Unit unit3 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            String strDUI84 = message.qLLw0g().dUI84();
            String string = strDUI84 != null ? StringsKt.trim((CharSequence) strDUI84).toString() : null;
            sFMiYa2.rJCQt16(-987899975);
            if (string != null) {
                dUI84(string, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR2, "mlp-chat-new-generic-message-updated-balance-quote"), sFMiYa2, 48);
                Unit unit4 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            String strAXYSYCVY = message.qLLw0g().aXYSYCVY();
            sFMiYa2.rJCQt16(-987890144);
            if (strAXYSYCVY == null || strAXYSYCVY.length() == 0) {
                mY3jR3 = mY3jR2;
            } else {
                mY3jR3 = mY3jR2;
                androidx.compose.runtime.SFMiYa sFMiYa7 = sFMiYa2;
                androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 0.0f, 13, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i20, sFMiYa2, 0), sFMiYa2, 0), 0.0f, 0.0f, sFMiYa7, 6, 12);
                sFMiYa2 = sFMiYa7;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-987877503);
            if (strAXYSYCVY != null && strAXYSYCVY.length() != 0) {
                androidx.compose.runtime.SFMiYa sFMiYa8 = sFMiYa2;
                com.paytm.android.chat.ui.components.common.CWlPQz9u.ivfTYNl(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(i14), 0.0f, 0.0f, 13, null), "mlp-chat-new-generic-message-description"), strAXYSYCVY, 3, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_show_more, sFMiYa2, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_show_less, sFMiYa2, 0), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa2, 0), sFMiYa2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa8, 390, 0, 65472);
                sFMiYa2 = sFMiYa8;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(5004770);
            boolean z11 = (i17 & 112) == 32;
            Object objSgXstV = sFMiYa2.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.components.message.ZIAa4n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OhhnIqrf.ivfTYNl(onCTAClick);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV);
            }
            Function0 function0 = (Function0) objSgXstV;
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-987841661);
            List listEszJ2B0a = message.qLLw0g().eszJ2B0a();
            if (listEszJ2B0a == null || listEszJ2B0a.isEmpty()) {
                sFMiYa3 = sFMiYa2;
                f10 = 0.0f;
                i15 = 1;
                interfaceC0503RFQ3AA8 = null;
            } else {
                sFMiYa2.myMyVU(-270267587);
                sFMiYa2.myMyVU(-3687241);
                Object objSgXstV2 = sFMiYa2.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR8 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR8.eszJ2B0a()) {
                    objSgXstV2 = new androidx.constraintlayout.compose.XR9Xco();
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.bzHsCEa();
                androidx.constraintlayout.compose.XR9Xco xR9Xco = (androidx.constraintlayout.compose.XR9Xco) objSgXstV2;
                sFMiYa2.myMyVU(-3687241);
                Object objSgXstV3 = sFMiYa2.sgXstV();
                if (objSgXstV3 == mY3jR8.eszJ2B0a()) {
                    objSgXstV3 = new androidx.constraintlayout.compose.Bv3FS();
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                sFMiYa2.bzHsCEa();
                androidx.constraintlayout.compose.Bv3FS bv3FS2 = (androidx.constraintlayout.compose.Bv3FS) objSgXstV3;
                sFMiYa2.myMyVU(-3687241);
                Object objSgXstV4 = sFMiYa2.sgXstV();
                if (objSgXstV4 == mY3jR8.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                sFMiYa2.bzHsCEa();
                Pair pairOsx7Pl0E = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS2, (androidx.compose.runtime.FjjWA4N) objSgXstV4, xR9Xco, sFMiYa2, 4544);
                androidx.compose.ui.layout.UvR31Td uvR31Td = (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E.component1();
                Function0 function1 = (Function0) pairOsx7Pl0E.component2();
                i15 = 1;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR3, false, new RFQ3AA8(xR9Xco), 1, null);
                androidx.compose.runtime.internal.MY3jR mY3jRAXYSYCVY = androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYa2, -819894182, true, new LNd998w(bv3FS2, 6, function1, message, function0));
                sFMiYa3 = sFMiYa2;
                interfaceC0503RFQ3AA8 = null;
                r10 = 0;
                f10 = 0.0f;
                androidx.compose.ui.layout.PGzD6265.eszJ2B0a(jqavhZDWsfFRp, mY3jRAXYSYCVY, uvR31Td, sFMiYa3, 48, 0);
                sFMiYa3.bzHsCEa();
            }
            sFMiYa3.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, f10, i15, interfaceC0503RFQ3AA8), interfaceC0503RFQ3AA8, r10, i13, interfaceC0503RFQ3AA8);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.eLbhX59K(), r10);
            int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, r10);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa3.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhETQUrp2);
            Function0 function0EszJ2B0a5 = mY3jR5.eszJ2B0a();
            if (sFMiYa3.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa3.rjljd6i();
            if (sFMiYa3.eImdmIyv()) {
                sFMiYa3.rrOpSI(function0EszJ2B0a5);
            } else {
                sFMiYa3.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa3);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
            Function2 function2AXYSYCVY5 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
            sFMiYa4 = sFMiYa3;
            JmXmcSi.uYRSwDm(mY3jR3, message.uTIfLNK0(), message.q1ORKN(), message.eLbhX59K(), false, 0L, sFMiYa4, 6, 48);
            sFMiYa4.dUI84();
            sFMiYa4.dUI84();
            sFMiYa4.dUI84();
            sFMiYa4.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh5;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa4.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.FjjWA4N
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OhhnIqrf.osx7Pl0E(jqavh3, message, z10, onCTAClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
