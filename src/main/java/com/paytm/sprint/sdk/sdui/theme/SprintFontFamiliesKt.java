package com.paytm.sprint.sdk.sdui.theme;

import androidx.compose.material3.FOuNY;
import androidx.compose.material3.I1KGSb0S;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.material3.RNKsLmd;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.VI3TfJlk;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.font.SprintFontFamilyDelegate;
import com.paytm.sprint.sdk.font.SprintFontFamilyResolver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a'\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\r\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0012\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\"T\u0010\u0018\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0015\u0012\b\b\u0004\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0015\u0012\b\b\u0004\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/paytm/sprint/sdk/font/SprintFontFamilyDelegate;", "configuredFontFamilyDelegate", "()Lcom/paytm/sprint/sdk/font/SprintFontFamilyDelegate;", "", "name", "delegate", "Landroidx/compose/ui/text/font/VI3TfJlk;", "resolveSprintFontFamily", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/font/SprintFontFamilyDelegate;)Landroidx/compose/ui/text/font/VI3TfJlk;", "defaultSprintFontFamily", "(Lcom/paytm/sprint/sdk/font/SprintFontFamilyDelegate;)Landroidx/compose/ui/text/font/VI3TfJlk;", "Landroidx/compose/material3/FOuNY;", "family", "withFontFamily", "(Landroidx/compose/material3/FOuNY;Landroidx/compose/ui/text/font/VI3TfJlk;)Landroidx/compose/material3/FOuNY;", "Lkotlin/Function0;", "", "content", "ProvideSprintDefaultFontFamily", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/SFMiYa;I)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "requestedName", "reason", "fontResolutionFailureSink", "Lkotlin/jvm/functions/Function2;", "getFontResolutionFailureSink", "()Lkotlin/jvm/functions/Function2;", "setFontResolutionFailureSink", "(Lkotlin/jvm/functions/Function2;)V", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintFontFamiliesKt {
    private static Function2<? super String, ? super String, Unit> fontResolutionFailureSink;

    public static final void ProvideSprintDefaultFontFamily(final Function2<? super SFMiYa, ? super Integer, Unit> content, SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(content, "content");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2139516055);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(content) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-2139516055, i11, -1, "com.paytm.sprint.sdk.sdui.theme.ProvideSprintDefaultFontFamily (SprintFontFamilies.kt:109)");
            }
            final VI3TfJlk vI3TfJlkDefaultSprintFontFamily$default = defaultSprintFontFamily$default(null, 1, null);
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            int i12 = RNKsLmd.aXYSYCVY;
            FOuNY fOuNYELbhX59K = rNKsLmd.eLbhX59K(sFMiYaMK94T, i12);
            sFMiYaMK94T.rJCQt16(-1466345456);
            if (Intrinsics.areEqual(fOuNYELbhX59K.eszJ2B0a().q1ORKN(), vI3TfJlkDefaultSprintFontFamily$default)) {
                content.invoke(sFMiYaMK94T, Integer.valueOf(i11 & 14));
                sFMiYaMK94T.uYRSwDm();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.theme.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SprintFontFamiliesKt.ProvideSprintDefaultFontFamily$lambda$7(content, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            sFMiYaMK94T.uYRSwDm();
            final ZTkvew3 zTkvew3 = (ZTkvew3) sFMiYaMK94T.gA0EO(IvVqPzQ.zDWsfFRp());
            sFMiYaMK94T.rJCQt16(-1466340325);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(fOuNYELbhX59K) | sFMiYaMK94T.mTWLV(vI3TfJlkDefaultSprintFontFamily$default);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = withFontFamily(fOuNYELbhX59K, vI3TfJlkDefaultSprintFontFamily$default);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            I1KGSb0S.eszJ2B0a(rNKsLmd.eszJ2B0a(sFMiYaMK94T, i12), rNKsLmd.aXYSYCVY(sFMiYaMK94T, i12), (FOuNY) objSgXstV, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277944597, true, new Function2<SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.theme.SprintFontFamiliesKt.ProvideSprintDefaultFontFamily.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(SFMiYa sFMiYa2, Integer num) {
                    invoke(sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(SFMiYa sFMiYa2, int i13) {
                    if ((i13 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                        sFMiYa2.qLLw0g();
                        return;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(277944597, i13, -1, "com.paytm.sprint.sdk.sdui.theme.ProvideSprintDefaultFontFamily.<anonymous> (SprintFontFamilies.kt:123)");
                    }
                    HTDmd hTDmdZDWsfFRp = IvVqPzQ.zDWsfFRp().zDWsfFRp(ZTkvew3.ivfTYNl(zTkvew3, 0L, 0L, null, null, null, vI3TfJlkDefaultSprintFontFamily$default, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null));
                    final Function2<SFMiYa, Integer, Unit> function2 = content;
                    LksRT6.eszJ2B0a(hTDmdZDWsfFRp, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-608334379, true, new Function2<SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.theme.SprintFontFamiliesKt.ProvideSprintDefaultFontFamily.2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(SFMiYa sFMiYa3, Integer num) {
                            invoke(sFMiYa3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SFMiYa sFMiYa3, int i14) {
                            if ((i14 & 3) == 2 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(-608334379, i14, -1, "com.paytm.sprint.sdk.sdui.theme.ProvideSprintDefaultFontFamily.<anonymous>.<anonymous> (SprintFontFamilies.kt:124)");
                            }
                            function2.invoke(sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYa2, 54), sFMiYa2, HTDmd.rjljd6i | 48);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.theme.GU39Hcg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SprintFontFamiliesKt.ProvideSprintDefaultFontFamily$lambda$9(content, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProvideSprintDefaultFontFamily$lambda$7(Function2 function2, int i10, SFMiYa sFMiYa, int i11) {
        ProvideSprintDefaultFontFamily(function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProvideSprintDefaultFontFamily$lambda$9(Function2 function2, int i10, SFMiYa sFMiYa, int i11) {
        ProvideSprintDefaultFontFamily(function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final SprintFontFamilyDelegate configuredFontFamilyDelegate() {
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        if (config != null) {
            return config.getFontFamilyDelegate();
        }
        return null;
    }

    public static final VI3TfJlk defaultSprintFontFamily(SprintFontFamilyDelegate sprintFontFamilyDelegate) {
        Object objDefaultFontFamily = sprintFontFamilyDelegate != null ? sprintFontFamilyDelegate.defaultFontFamily() : null;
        VI3TfJlk vI3TfJlk = objDefaultFontFamily instanceof VI3TfJlk ? (VI3TfJlk) objDefaultFontFamily : null;
        return vI3TfJlk == null ? SprintFonts.INSTANCE.getInter() : vI3TfJlk;
    }

    public static /* synthetic */ VI3TfJlk defaultSprintFontFamily$default(SprintFontFamilyDelegate sprintFontFamilyDelegate, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sprintFontFamilyDelegate = configuredFontFamilyDelegate();
        }
        return defaultSprintFontFamily(sprintFontFamilyDelegate);
    }

    public static final Function2<String, String, Unit> getFontResolutionFailureSink() {
        return fontResolutionFailureSink;
    }

    public static final VI3TfJlk resolveSprintFontFamily(String str, final SprintFontFamilyDelegate sprintFontFamilyDelegate) {
        Function2<? super String, ? super String, Unit> function2;
        String string;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        VI3TfJlk vI3TfJlk = (VI3TfJlk) SprintFontFamilyResolver.INSTANCE.resolve(str, new Function1() { // from class: com.paytm.sprint.sdk.sdui.theme.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintFontFamiliesKt.resolveSprintFontFamily$lambda$1(sprintFontFamilyDelegate, booleanRef, (String) obj);
            }
        }, new Function1() { // from class: com.paytm.sprint.sdk.sdui.theme.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintFontFamiliesKt.resolveSprintFontFamily$lambda$3(booleanRef, (String) obj);
            }
        }, new Function0() { // from class: com.paytm.sprint.sdk.sdui.theme.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SprintFontFamiliesKt.resolveSprintFontFamily$lambda$4(sprintFontFamilyDelegate);
            }
        }, new Function0() { // from class: com.paytm.sprint.sdk.sdui.theme.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SprintFontFamiliesKt.resolveSprintFontFamily$lambda$5();
            }
        });
        String str2 = null;
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null && string.length() > 0) {
            str2 = string;
        }
        if (str2 != null && !booleanRef.element && (function2 = fontResolutionFailureSink) != null) {
            function2.invoke(str2, sprintFontFamilyDelegate == null ? "no font delegate registered → default family" : "not recognized by host or built-in → default family");
        }
        return vI3TfJlk;
    }

    public static /* synthetic */ VI3TfJlk resolveSprintFontFamily$default(String str, SprintFontFamilyDelegate sprintFontFamilyDelegate, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            sprintFontFamilyDelegate = configuredFontFamilyDelegate();
        }
        return resolveSprintFontFamily(str, sprintFontFamilyDelegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VI3TfJlk resolveSprintFontFamily$lambda$1(SprintFontFamilyDelegate sprintFontFamilyDelegate, Ref.BooleanRef booleanRef, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Object objResolveFontFamily = sprintFontFamilyDelegate != null ? sprintFontFamilyDelegate.resolveFontFamily(it2) : null;
        VI3TfJlk vI3TfJlk = objResolveFontFamily instanceof VI3TfJlk ? (VI3TfJlk) objResolveFontFamily : null;
        if (vI3TfJlk == null) {
            return null;
        }
        booleanRef.element = true;
        return vI3TfJlk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VI3TfJlk resolveSprintFontFamily$lambda$3(Ref.BooleanRef booleanRef, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        VI3TfJlk vI3TfJlkBuiltInFontFamily = SprintFonts.INSTANCE.builtInFontFamily(it2);
        if (vI3TfJlkBuiltInFontFamily == null) {
            return null;
        }
        booleanRef.element = true;
        return vI3TfJlkBuiltInFontFamily;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VI3TfJlk resolveSprintFontFamily$lambda$4(SprintFontFamilyDelegate sprintFontFamilyDelegate) {
        Object objDefaultFontFamily = sprintFontFamilyDelegate != null ? sprintFontFamilyDelegate.defaultFontFamily() : null;
        if (objDefaultFontFamily instanceof VI3TfJlk) {
            return (VI3TfJlk) objDefaultFontFamily;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VI3TfJlk resolveSprintFontFamily$lambda$5() {
        return SprintFonts.INSTANCE.getInter();
    }

    public static final void setFontResolutionFailureSink(Function2<? super String, ? super String, Unit> function2) {
        fontResolutionFailureSink = function2;
    }

    public static final FOuNY withFontFamily(FOuNY fOuNY, VI3TfJlk family) {
        Intrinsics.checkNotNullParameter(fOuNY, "<this>");
        Intrinsics.checkNotNullParameter(family, "family");
        return new FOuNY(ZTkvew3.ivfTYNl(fOuNY.zDWsfFRp(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.ivfTYNl(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.osx7Pl0E(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.dUI84(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.oZ7qYn(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.rjljd6i(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.uTIfLNK0(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.uYRSwDm(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.yxejkub(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.eszJ2B0a(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.aXYSYCVY(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.eLbhX59K(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.zPJpxWz(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.qLLw0g(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), ZTkvew3.ivfTYNl(fOuNY.q1ORKN(), 0L, 0L, null, null, null, family, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null));
    }
}
