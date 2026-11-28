package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.SprintScreenStateHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class DynamicLayoutKt$RenderSearchBar$7$7 implements Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ String $chromeKey;
    final /* synthetic */ LayoutComponent.SearchBar $component;
    final /* synthetic */ String $componentId;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2<String, String, Unit> $persistState;
    final /* synthetic */ SprintScreenStateHolder $stateHolder;
    final /* synthetic */ boolean $switchNumeric;

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderSearchBar$7$7(LayoutComponent.SearchBar searchBar, BindsValue bindsValue, boolean z10, boolean z11, Function2<? super String, ? super String, Unit> function2, String str, SprintScreenStateHolder sprintScreenStateHolder, String str2) {
        this.$component = searchBar;
        this.$bindValue = bindsValue;
        this.$switchNumeric = z10;
        this.$enabled = z11;
        this.$persistState = function2;
        this.$chromeKey = str;
        this.$stateHolder = sprintScreenStateHolder;
        this.$componentId = str2;
    }

    private static final float invoke$lambda$0(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return ((fxz8mb.GU39Hcg) qwG7ExJ.getValue()).rJCQt16();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$14$lambda$13$lambda$11$lambda$10(LayoutComponent.SearchBar searchBar, String str, boolean z10, SprintScreenStateHolder sprintScreenStateHolder, String str2, Function2 function2) {
        String switchStateKey = searchBar.getSwitchStateKey();
        if (switchStateKey != null) {
            function2.invoke(switchStateKey, "true");
        }
        if (str != null) {
            function2.invoke(str, "true");
        }
        if (z10 && sprintScreenStateHolder != null) {
            sprintScreenStateHolder.requestFocus(str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$14$lambda$13$lambda$6$lambda$5(LayoutComponent.SearchBar searchBar, String str, boolean z10, SprintScreenStateHolder sprintScreenStateHolder, String str2, Function2 function2) {
        String switchStateKey = searchBar.getSwitchStateKey();
        if (switchStateKey != null) {
            function2.invoke(switchStateKey, SDKConstants.FALSE);
        }
        if (str != null) {
            function2.invoke(str, "true");
        }
        if (z10 && sprintScreenStateHolder != null) {
            sprintScreenStateHolder.requestFocus(str2);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        invoke(jqavh, sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        final boolean z10;
        LayoutComponent.SearchBar searchBar;
        String str;
        SprintScreenStateHolder sprintScreenStateHolder;
        String str2;
        Function2<String, String, Unit> function2;
        final boolean z11;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(747283629, i10, -1, "com.paytm.sprint.sdk.sdui.engine.RenderSearchBar.<anonymous>.<anonymous> (DynamicLayout.kt:6296)");
        }
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(84);
        float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(36);
        float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(38);
        float fQLLw0g4 = fxz8mb.GU39Hcg.qLLw0g(28);
        float fQLLw0g5 = fxz8mb.GU39Hcg.qLLw0g(19);
        Integer numResolveBoundInt = DynamicLayoutKt.resolveBoundInt(this.$component.getBindings(), "focusAnimationDurationMs", this.$bindValue);
        int iIntValue = (numResolveBoundInt == null && (numResolveBoundInt = this.$component.getFocusAnimationDurationMs()) == null) ? 250 : numResolveBoundInt.intValue();
        if (!this.$switchNumeric) {
            fQLLw0g5 = fxz8mb.GU39Hcg.qLLw0g(-fQLLw0g5);
        }
        androidx.compose.runtime.QwG7ExJ qwG7ExJELbhX59K = androidx.compose.animation.core.RFQ3AA8.eLbhX59K(fQLLw0g5, androidx.compose.animation.core.JQAVH.uYRSwDm(iIntValue, 0, null, 6, null), "abc123-toggle-offset", null, sFMiYa, 384, 8);
        androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR, fQLLw0g, fQLLw0g2), r11p5ikb.GU39Hcg.eszJ2B0a(50)), androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293718776L), null, 2, null);
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
        androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = mY3jR2.ivfTYNl();
        boolean z12 = this.$enabled;
        final LayoutComponent.SearchBar searchBar2 = this.$component;
        final Function2<String, String, Unit> function3 = this.$persistState;
        final String str3 = this.$chromeKey;
        final SprintScreenStateHolder sprintScreenStateHolder2 = this.$stateHolder;
        final String str4 = this.$componentId;
        boolean z13 = this.$switchNumeric;
        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl, false);
        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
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
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
        Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
        }
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.VX4rr.eLbhX59K(mY3jR, invoke$lambda$0(qwG7ExJELbhX59K), 0.0f, 2, null), fQLLw0g3, fQLLw0g4), r11p5ikb.GU39Hcg.eszJ2B0a(50)), androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4279242768L), null, 2, null), sFMiYa, 0);
        sFMiYa.rJCQt16(489244488);
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR4.eszJ2B0a()) {
            objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
            sFMiYa.z3luKc(objSgXstV);
        }
        androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(489246952);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
            sFMiYa.z3luKc(objSgXstV2);
        }
        androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
        sFMiYa.uYRSwDm();
        androidx.compose.ui.JQAVH jqavhZPJpxWz = bv3FS.zPJpxWz(mY3jR);
        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR2.q1ORKN(), sFMiYa, 0);
        int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZPJpxWz);
        Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
        if (sFMiYa.eTQUrp() == null) {
            androidx.compose.runtime.Lx1jI.eLbhX59K();
        }
        sFMiYa.rjljd6i();
        if (sFMiYa.eImdmIyv()) {
            sFMiYa.rrOpSI(function0EszJ2B0a2);
        } else {
            sFMiYa.ivfTYNl();
        }
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
        Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
        }
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), 0.0f, 1, null);
        sFMiYa.rJCQt16(-286922689);
        boolean zMTWLV = sFMiYa.mTWLV(searchBar2) | sFMiYa.mTWLV(function3) | sFMiYa.mTWLV(str3) | sFMiYa.rtsRj(z12) | sFMiYa.aNB31q(sprintScreenStateHolder2) | sFMiYa.mTWLV(str4);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV3 == mY3jR4.eszJ2B0a()) {
            z10 = z12;
            objSgXstV3 = new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.JH85XRg6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DynamicLayoutKt$RenderSearchBar$7$7.invoke$lambda$14$lambda$13$lambda$6$lambda$5(searchBar2, str3, z10, sprintScreenStateHolder2, str4, function3);
                }
            };
            searchBar = searchBar2;
            str = str3;
            sprintScreenStateHolder = sprintScreenStateHolder2;
            str2 = str4;
            function2 = function3;
            sFMiYa.z3luKc(objSgXstV3);
        } else {
            sprintScreenStateHolder = sprintScreenStateHolder2;
            searchBar = searchBar2;
            str2 = str4;
            function2 = function3;
            z10 = z12;
            str = str3;
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhZDWsfFRp2, vVpVRy, null, z10, null, null, (Function0) objSgXstV3, 24, null);
        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
        int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa.zDWsfFRp();
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhAXYSYCVY);
        Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
        if (sFMiYa.eTQUrp() == null) {
            androidx.compose.runtime.Lx1jI.eLbhX59K();
        }
        sFMiYa.rjljd6i();
        if (sFMiYa.eImdmIyv()) {
            sFMiYa.rrOpSI(function0EszJ2B0a3);
        } else {
            sFMiYa.ivfTYNl();
        }
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
        Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
        if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
            sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
            sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
        }
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
        final String str5 = str;
        long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(10);
        androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR5 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
        final String str6 = str2;
        final SprintScreenStateHolder sprintScreenStateHolder3 = sprintScreenStateHolder;
        final Function2<String, String, Unit> function4 = function2;
        boolean z14 = z10;
        final LayoutComponent.SearchBar searchBar3 = searchBar;
        androidx.compose.material3.IvVqPzQ.aXYSYCVY("ABC", null, !z13 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84() : androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4280821800L), jRjljd6i, null, !z13 ? mY3jR5.oZ7qYn() : mY3jR5.dUI84(), null, 0L, null, null, 0L, 0, false, 1, 0, null, null, sFMiYa, 3078, 3072, 122834);
        sFMiYa.dUI84();
        androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), 0.0f, 1, null);
        sFMiYa.rJCQt16(-286885218);
        boolean zMTWLV2 = sFMiYa.mTWLV(searchBar3) | sFMiYa.mTWLV(function4) | sFMiYa.mTWLV(str5) | sFMiYa.rtsRj(z14) | sFMiYa.aNB31q(sprintScreenStateHolder3) | sFMiYa.mTWLV(str6);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (zMTWLV2 || objSgXstV4 == mY3jR4.eszJ2B0a()) {
            z11 = z14;
            objSgXstV4 = new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.PiBgHC
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DynamicLayoutKt$RenderSearchBar$7$7.invoke$lambda$14$lambda$13$lambda$11$lambda$10(searchBar3, str5, z11, sprintScreenStateHolder3, str6, function4);
                }
            };
            sFMiYa.z3luKc(objSgXstV4);
        } else {
            z11 = z14;
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.JQAVH jqavhAXYSYCVY2 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhZDWsfFRp3, vVpVRy2, null, z11, null, null, (Function0) objSgXstV4, 24, null);
        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
        int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa.zDWsfFRp();
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhAXYSYCVY2);
        Function0 function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
        if (sFMiYa.eTQUrp() == null) {
            androidx.compose.runtime.Lx1jI.eLbhX59K();
        }
        sFMiYa.rjljd6i();
        if (sFMiYa.eImdmIyv()) {
            sFMiYa.rrOpSI(function0EszJ2B0a4);
        } else {
            sFMiYa.ivfTYNl();
        }
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
        Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
        if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
        }
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
        long jRjljd6i2 = fxz8mb.XR9Xco.rjljd6i(10);
        androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR6 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
        androidx.compose.material3.IvVqPzQ.aXYSYCVY("123", null, z13 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84() : androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4280821800L), jRjljd6i2, null, z13 ? mY3jR6.oZ7qYn() : mY3jR6.dUI84(), null, 0L, null, null, 0L, 0, false, 1, 0, null, null, sFMiYa, 3078, 3072, 122834);
        sFMiYa.dUI84();
        sFMiYa.dUI84();
        sFMiYa.dUI84();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
