package com.paytm.sprint.sdk.sdui.theme;

import android.content.Context;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.color.SprintColorDelegate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "baseUiMode", "", SFMiYa.IS_DARK_ENABLED, "hostNightUiMode", "(ILjava/lang/Boolean;)Ljava/lang/Integer;", "Lkotlin/Function0;", "", "content", "ProvideSprintHostNightMode", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/SFMiYa;I)V", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintHostNightMode_androidKt {
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd  */
    public static final void ProvideSprintHostNightMode(final Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> content, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Object obj;
        Object obj2;
        SprintColorDelegate colorDelegate;
        Intrinsics.checkNotNullParameter(content, "content");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2119019519);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(content) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) != 2 || !sFMiYaMK94T.aXYSYCVY()) {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-2119019519, i11, -1, "com.paytm.sprint.sdk.sdui.theme.ProvideSprintHostNightMode (SprintHostNightMode.android.kt:42)");
            }
            Configuration configuration = (Configuration) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E());
            SprintConfig config = SprintSDK.INSTANCE.getConfig();
            Integer numHostNightUiMode = hostNightUiMode(configuration.uiMode, (config == null || (colorDelegate = config.getColorDelegate()) == null) ? null : Boolean.valueOf(colorDelegate.isDarkMode()));
            sFMiYaMK94T.rJCQt16(-1426689069);
            if (numHostNightUiMode != null) {
                if (numHostNightUiMode.intValue() != configuration.uiMode) {
                    sFMiYaMK94T.uYRSwDm();
                    Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    sFMiYaMK94T.rJCQt16(-1426684195);
                    boolean zMTWLV = sFMiYaMK94T.mTWLV(configuration) | sFMiYaMK94T.mTWLV(numHostNightUiMode);
                    Object objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        Configuration configuration2 = new Configuration(configuration);
                        configuration2.uiMode = numHostNightUiMode.intValue();
                        sFMiYaMK94T.z3luKc(configuration2);
                        obj = configuration2;
                    } else {
                        obj = objSgXstV;
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            Configuration configuration3 = new Configuration(configuration);
                            configuration3.uiMode = numHostNightUiMode.intValue();
                            sFMiYaMK94T.z3luKc(configuration3);
                            obj = configuration3;
                        }
                    }
                    Configuration configuration4 = (Configuration) obj;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1426679979);
                    boolean zMTWLV2 = sFMiYaMK94T.mTWLV(context) | sFMiYaMK94T.mTWLV(configuration4);
                    Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, 0);
                        contextThemeWrapper.applyOverrideConfiguration(configuration4);
                        contextThemeWrapper.getTheme().setTo(context.getTheme());
                        sFMiYaMK94T.z3luKc(contextThemeWrapper);
                        obj2 = contextThemeWrapper;
                    } else {
                        obj2 = objSgXstV2;
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            ContextThemeWrapper contextThemeWrapper2 = new ContextThemeWrapper(context, 0);
                            contextThemeWrapper2.applyOverrideConfiguration(configuration4);
                            contextThemeWrapper2.getTheme().setTo(context.getTheme());
                            sFMiYaMK94T.z3luKc(contextThemeWrapper2);
                            obj2 = contextThemeWrapper2;
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    LksRT6.aXYSYCVY(new HTDmd[]{AndroidCompositionLocals_androidKt.dUI84().zDWsfFRp((ContextThemeWrapper) obj2), AndroidCompositionLocals_androidKt.osx7Pl0E().zDWsfFRp(configuration4)}, content, sFMiYaMK94T, ((i11 << 3) & 112) | HTDmd.rjljd6i);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }
            }
            content.invoke(sFMiYaMK94T, Integer.valueOf(i11 & 14));
            sFMiYaMK94T.uYRSwDm();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.theme.Lx1jI
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return SprintHostNightMode_androidKt.ProvideSprintHostNightMode$lambda$0(content, i10, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                    }
                });
                return;
            }
            return;
        }
        sFMiYaMK94T.qLLw0g();
        OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.theme.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return SprintHostNightMode_androidKt.ProvideSprintHostNightMode$lambda$5(content, i10, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProvideSprintHostNightMode$lambda$0(Function2 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ProvideSprintHostNightMode(function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProvideSprintHostNightMode$lambda$5(Function2 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ProvideSprintHostNightMode(function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Integer hostNightUiMode(int i10, Boolean bool) {
        if (bool == null) {
            return null;
        }
        return Integer.valueOf((i10 & (-49)) | (bool.booleanValue() ? 32 : 16));
    }
}
