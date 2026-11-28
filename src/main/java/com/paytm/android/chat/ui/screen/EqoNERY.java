package com.paytm.android.chat.ui.screen;

import android.content.Context;
import android.view.View;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class EqoNERY {
    public static final Unit jAM6dcNA(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final View mTWLV(androidx.compose.runtime.FjjWA4N fjjWA4N, Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        View view = new View(it2);
        yxejkub(fjjWA4N, view);
        return view;
    }

    public static final Unit n84TFkA9(String str, int i10, String str2, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Function0 function0, Function0 function1, Function1 function2, Function1 function3, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        zPJpxWz(str, i10, str2, str3, str4, z10, z11, z12, z13, z14, function0, function1, function2, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i12));
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.eImdmIyv(semantics, str, null);
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N) {
        View viewUYRSwDm = uYRSwDm(fjjWA4N);
        if (viewUYRSwDm != null) {
            function1.invoke(viewUYRSwDm);
        }
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(androidx.activity.EY5bX eY5bX) {
        if (eY5bX != null) {
            eY5bX.q1ORKN();
        }
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(Function1 function1, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function1.invoke(it2);
        return Unit.INSTANCE;
    }

    public static final View uYRSwDm(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (View) fjjWA4N.getValue();
    }

    public static final void yxejkub(androidx.compose.runtime.FjjWA4N fjjWA4N, View view) {
        fjjWA4N.setValue(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [int] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r17v1, types: [androidx.compose.foundation.layout.BcXKTU, androidx.compose.foundation.layout.CPitRVD] */
    /* JADX WARN: Type inference failed for: r35v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void zPJpxWz(final String title, final int i10, final String initials, String str, final String str2, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final Function0 onProfileClick, final Function0 onReminderButtonClick, final Function1 onReminderButtonGloballyPositioned, Function1 onMoreOptionClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        String str3;
        final Function1 function1;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int i15;
        ?? r11;
        androidx.compose.runtime.KeEzd6Yp keEzd6Yp;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        float f10;
        int i16;
        int i17;
        ?? r13;
        char c10;
        int i18;
        boolean z15;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        int i19;
        int i20;
        int i21;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(onProfileClick, "onProfileClick");
        Intrinsics.checkNotNullParameter(onReminderButtonClick, "onReminderButtonClick");
        Intrinsics.checkNotNullParameter(onReminderButtonGloballyPositioned, "onReminderButtonGloballyPositioned");
        Intrinsics.checkNotNullParameter(onMoreOptionClick, "onMoreOptionClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2089127812);
        if ((i11 & 6) == 0) {
            i13 = i11 | (sFMiYaMK94T.mTWLV(title) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 384) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(initials) ? 256 : 128;
        }
        int i22 = i11 & 3072;
        int i23 = RedirectTrail.MAX_SERIALIZED_LEN;
        if (i22 == 0) {
            i13 |= sFMiYaMK94T.mTWLV(str) ? EmiUtil.EMI_PLAN_REQUEST_CODE : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(str2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= sFMiYaMK94T.rtsRj(z10) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            i13 |= sFMiYaMK94T.rtsRj(z11) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i13 |= sFMiYaMK94T.rtsRj(z12) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i13 |= sFMiYaMK94T.rtsRj(z13) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i13 |= sFMiYaMK94T.rtsRj(z14) ? 536870912 : 268435456;
        }
        int i24 = i13;
        if ((i12 & 6) == 0) {
            i14 = i12 | (sFMiYaMK94T.aNB31q(onProfileClick) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(onReminderButtonClick) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(onReminderButtonGloballyPositioned) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(onMoreOptionClick)) {
                i23 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            }
            i14 |= i23;
        }
        int i25 = i14;
        if ((i24 & 306783363) == 306783362 && (i25 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            str3 = str;
            function1 = onMoreOptionClick;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2089127812, i24, i25, "com.paytm.android.chat.ui.screen.MessageListingToolbar (MessageListToolbar.kt:76)");
            }
            long jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0);
            final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_module_view_profile, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
            androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.PI2oT3rO.zDWsfFRp(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR3, jRtsRj, null, 2, null)), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(80));
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.BB13E1gA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EqoNERY.qLLw0g(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhRjljd6i, false, (Function1) objSgXstV, 1, null), !z11, null, onProfileClick, 2, null), "mlp-toolbar");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR4.rjljd6i(), sFMiYa2, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a);
            Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            ?? r17 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.activity.RNKsLmd rNKsLmdEszJ2B0a = androidx.activity.compose.N1vNRFSd.eszJ2B0a.eszJ2B0a(sFMiYa2, androidx.activity.compose.N1vNRFSd.eLbhX59K);
            final androidx.activity.EY5bX onBackPressedDispatcher = rNKsLmdEszJ2B0a != null ? rNKsLmdEszJ2B0a.getOnBackPressedDispatcher() : null;
            float f11 = 8;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa2, 6);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYa2, 0);
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYa2, 0);
            sFMiYa2.rJCQt16(5004770);
            boolean zANB31q = sFMiYa2.aNB31q(onBackPressedDispatcher);
            Object objSgXstV2 = sFMiYa2.sgXstV();
            if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.DVb0tc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EqoNERY.rtsRj(onBackPressedDispatcher);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV2);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(mY3jR3, false, null, (Function0) objSgXstV2, 3, null);
            sFMiYa2.rJCQt16(1849434622);
            Object objSgXstV3 = sFMiYa2.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR6 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV3 == mY3jR6.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.ZCSXESq
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EqoNERY.oyaOvpOs((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV3);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV3, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11));
            float f12 = 24;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(jqavhZPJpxWz, fxz8mb.GU39Hcg.qLLw0g(f12));
            int i26 = Kc.AAnYcst.iconNeutralStrong;
            androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY2, jqavhJAM6dcNA, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i26, sFMiYa2, 0), sFMiYa2, 0), sFMiYa2, 0, 0);
            sFMiYa2.rJCQt16(2136984672);
            if (z11) {
                str3 = str;
                function1 = onMoreOptionClick;
                mY3jR = mY3jR3;
                i15 = 1;
                r11 = 0;
                keEzd6Yp = null;
            } else {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa2, 6);
                if (StringsKt.isBlank(title) && StringsKt.isBlank(initials) && (str2 == null || StringsKt.isBlank(str2))) {
                    sFMiYa2.rJCQt16(1821986998);
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(48)), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface3, sFMiYa2, 0), sFMiYa2, 0), r11p5ikb.GU39Hcg.oZ7qYn()), sFMiYa2, 0);
                    sFMiYa2.uYRSwDm();
                    mY3jR2 = mY3jR3;
                    f10 = f11;
                    i16 = i26;
                    c10 = 2;
                    i17 = 4;
                    r13 = 0;
                } else {
                    sFMiYa2.rJCQt16(1822405901);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.ivfTYNl(), false);
                    int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, mY3jR3);
                    Function0 function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
                    Function2 function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    float f13 = 48;
                    mY3jR2 = mY3jR3;
                    f10 = f11;
                    i16 = i26;
                    i17 = 4;
                    r13 = 0;
                    com.paytm.android.chat.ui.components.chat.Bv3FS.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f13)), title, initials, str2, 0.0f, null, false, sFMiYa2, ((i24 << 3) & 112) | 6 | (i24 & 896) | ((i24 >> 3) & 7168), 112);
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.rJCQt16(-961391075);
                    if (z12) {
                        c10 = 2;
                        androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_toolbar_business_tag, sFMiYa2, 0), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 0.0f, 13, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundNeutralWeak, sFMiYa2, 0), sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(64))), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(2)), "mlp-toolbar-business-tag"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYa2, 0), sFMiYa2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa2, 0, 0, 65528);
                    } else {
                        c10 = 2;
                    }
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.dUI84();
                    sFMiYa2.uYRSwDm();
                }
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(z12 ? i17 : 12)), sFMiYa2, r13);
                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(r17, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 1.0f, false, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYa2, r13);
                int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, r13);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhIvfTYNl);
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
                Function2 function2AXYSYCVY4 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR4.rjljd6i(), sFMiYa2, 48);
                int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, r13);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, mY3jR2);
                Function0 function0EszJ2B0a5 = mY3jR5.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a5);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
                Function2 function2AXYSYCVY5 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
                long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa2, r13), sFMiYa2, r13);
                androidx.compose.ui.text.style.AXWzg4r.MY3jR mY3jR7 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
                mY3jR = mY3jR2;
                androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa2;
                androidx.compose.material.HTDmd.aXYSYCVY(title, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(r17.eszJ2B0a(mY3jR2, 1.0f, r13), "mlp-toolbar-title"), jEszJ2B0a, 0L, null, null, null, 0L, null, null, 0L, mY3jR7.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa4, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x06ac: INVOKE 
                      (r59v0 'title' java.lang.String)
                      (wrap androidx.compose.ui.JQAVH:0x066b: INVOKE 
                      (wrap androidx.compose.ui.JQAVH:0x0665: INVOKE 
                      (r17v1 'r17' ?? I:androidx.compose.foundation.layout.CPitRVD)
                      (r2v23 'mY3jR2' androidx.compose.ui.JQAVH$MY3jR)
                      (1.0f float)
                      (r13v4 'r13' ?? I:boolean)
                     INTERFACE call: androidx.compose.foundation.layout.CPitRVD.eszJ2B0a(androidx.compose.ui.JQAVH, float, boolean):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, float, boolean):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:182))
                      ("mlp-toolbar-title")
                     STATIC call: androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH, java.lang.String):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, java.lang.String):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:182))
                      (r0v40 'jEszJ2B0a' long)
                      (0 long)
                      (null androidx.compose.ui.text.font.IMpOqqn)
                      (null androidx.compose.ui.text.font.ZKBAd)
                      (null androidx.compose.ui.text.font.VI3TfJlk)
                      (0 long)
                      (null androidx.compose.ui.text.style.Lx1jI)
                      (null androidx.compose.ui.text.style.JQAVH)
                      (0 long)
                      (wrap int:0x065f: INVOKE (r28v0 'mY3jR7' androidx.compose.ui.text.style.AXWzg4r$MY3jR) VIRTUAL call: androidx.compose.ui.text.style.AXWzg4r.MY3jR.aXYSYCVY():int A[MD:():int (m), WRAPPED])
                      false
                      (1 int)
                      (0 int)
                      (null kotlin.jvm.functions.Function1)
                      (wrap androidx.compose.ui.text.ZTkvew3:0x0679: INVOKE 
                      (wrap Xc.W7Cnq5:0x0677: CHECK_CAST (Xc.W7Cnq5) (wrap java.lang.Object:0x0673: INVOKE 
                      (r3v13 'sFMiYa2' androidx.compose.runtime.SFMiYa)
                      (wrap androidx.compose.runtime.HUx1xD:0x066f: INVOKE  STATIC call: Xc.XbU7b.uYRSwDm():androidx.compose.runtime.HUx1xD A[MD:():androidx.compose.runtime.HUx1xD (m), WRAPPED] (LINE:183))
                     INTERFACE call: androidx.compose.runtime.SFMiYa.gA0EO(androidx.compose.runtime.XR9Xco):java.lang.Object A[MD:(androidx.compose.runtime.XR9Xco):java.lang.Object (m), WRAPPED] (LINE:184)))
                     VIRTUAL call: Xc.W7Cnq5.egsKh():androidx.compose.ui.text.ZTkvew3 A[MD:():androidx.compose.ui.text.ZTkvew3 (m), WRAPPED] (LINE:185))
                      (r39v2 'sFMiYa4' androidx.compose.runtime.SFMiYa)
                      (wrap int:0x067d: ARITH (r13v1 int) & (14 int) A[WRAPPED])
                      (3120 int)
                      (55288 int)
                     STATIC call: androidx.compose.material.HTDmd.aXYSYCVY(java.lang.String, androidx.compose.ui.JQAVH, long, long, androidx.compose.ui.text.font.IMpOqqn, androidx.compose.ui.text.font.ZKBAd, androidx.compose.ui.text.font.VI3TfJlk, long, androidx.compose.ui.text.style.Lx1jI, androidx.compose.ui.text.style.JQAVH, long, int, boolean, int, int, kotlin.jvm.functions.Function1, androidx.compose.ui.text.ZTkvew3, androidx.compose.runtime.SFMiYa, int, int, int):void A[MD:(java.lang.String, androidx.compose.ui.JQAVH, long, long, androidx.compose.ui.text.font.IMpOqqn, androidx.compose.ui.text.font.ZKBAd, androidx.compose.ui.text.font.VI3TfJlk, long, androidx.compose.ui.text.style.Lx1jI, androidx.compose.ui.text.style.JQAVH, long, int, boolean, int, int, kotlin.jvm.functions.Function1, androidx.compose.ui.text.ZTkvew3, androidx.compose.runtime.SFMiYa, int, int, int):void (m)] (LINE:186) in method: com.paytm.android.chat.ui.screen.EqoNERY.zPJpxWz(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.SFMiYa, int, int):void, file: classes9.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v1 int
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2695
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.ui.screen.EqoNERY.zPJpxWz(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.SFMiYa, int, int):void");
            }
        }
