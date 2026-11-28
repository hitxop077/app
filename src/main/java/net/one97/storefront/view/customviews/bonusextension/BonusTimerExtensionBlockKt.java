package net.one97.storefront.view.customviews.bonusextension;

import Jk.lHPv.dmEsJK;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VX4rr;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.layout.UvR31Td;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.H8UuVVi;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.ExtensionUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\t\u001a[\u0010\r\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0014\u001a\u00020\u0010*\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015*\b\u0012\u0004\u0012\u00020\u000f0\u00152\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001f\"\u0014\u0010\"\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010$\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010#\"\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'\"\u0014\u0010(\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010#\"\u0014\u0010)\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'\"\u0014\u0010*\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010#\"\u0014\u0010+\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010#\"\u0014\u0010,\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010'\"\u0014\u0010-\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010'\"\u0014\u0010.\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010'\"\u0014\u00100\u001a\u00020/8\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010'\"\u0014\u00101\u001a\u00020/8\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010'\"\u0014\u00102\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010\u001f\"\u0014\u00103\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010'\"\u0014\u00104\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010'\"\u0014\u00105\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010'¨\u00068²\u0006\u000e\u00106\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00107\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "trigger", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionConfig;", "config", "Lkotlin/Function0;", "", "expiringInLabelSlot", "Lkotlin/Function1;", "Lnet/one97/storefront/view/customviews/bonusextension/DayFlipController;", "timerSlot", "Landroidx/compose/ui/JQAVH;", "modifier", "onAnimationComplete", "BonusTimerExtensionBlock", "(ZLnet/one97/storefront/view/customviews/bonusextension/BonusExtensionConfig;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/JQAVH;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;II)V", "", "Landroidx/compose/ui/graphics/ANa7XE;", "default", "toComposeColorOrDefault-4WTKRHQ", "(Ljava/lang/String;J)J", "toComposeColorOrDefault", "", "toComposeColorListOrDefault", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "ConfiguredBonusPill", "(Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionConfig;Landroidx/compose/ui/JQAVH;Landroidx/compose/runtime/SFMiYa;II)V", "onRollComplete", "ConfiguredBonusDaysText", "(Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionConfig;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/JQAVH;Landroidx/compose/runtime/SFMiYa;II)V", "", "HOLD_BEFORE_ROLL_MS", "J", "POST_ROLL_HOLD_MS", "", "BONUS_REVEAL_MS", "I", "BONUS_EXIT_MS", "Lfxz8mb/GU39Hcg;", "BONUS_EXIT_SLIDE_DISTANCE_DP", "F", "BONUS_EXIT_TOTAL_MS", "BONUS_SLOT_NATURAL_HEIGHT_DP", "PILL_ENTER_MS", "PILL_EXIT_MS", "PILL_ENTER_SLIDE_DISTANCE_DP", "PILL_SLOT_NATURAL_HEIGHT_DP", "BONUS_CONTENT_HORIZONTAL_MARGIN_DP", "", "Z_INDEX_TIMER", "Z_INDEX_PILL", "POST_COMPLETE_RESET_DELAY_MS", "GAP_PILL_TO_LABEL_DP", "GAP_LABEL_TO_TIMER_DP", "TIMER_BOTTOM_NATURAL_PADDING_DP", "pillVisible", "bonusTextVisible", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BonusTimerExtensionBlockKt {
    private static final int BONUS_EXIT_MS = 400;
    private static final int BONUS_EXIT_TOTAL_MS = 400;
    private static final int BONUS_REVEAL_MS = 300;
    private static final float GAP_LABEL_TO_TIMER_DP;
    private static final float GAP_PILL_TO_LABEL_DP;
    private static final long HOLD_BEFORE_ROLL_MS = 800;
    private static final int PILL_ENTER_MS = 400;
    private static final int PILL_EXIT_MS = 200;
    private static final long POST_COMPLETE_RESET_DELAY_MS = 60;
    private static final long POST_ROLL_HOLD_MS = 350;
    private static final float Z_INDEX_PILL = 0.5f;
    private static final float Z_INDEX_TIMER = 1.0f;
    private static final float BONUS_EXIT_SLIDE_DISTANCE_DP = fxz8mb.GU39Hcg.qLLw0g(70);
    private static final float BONUS_SLOT_NATURAL_HEIGHT_DP = fxz8mb.GU39Hcg.qLLw0g(88);
    private static final float PILL_ENTER_SLIDE_DISTANCE_DP = fxz8mb.GU39Hcg.qLLw0g(60);
    private static final float PILL_SLOT_NATURAL_HEIGHT_DP = fxz8mb.GU39Hcg.qLLw0g(24);
    private static final float BONUS_CONTENT_HORIZONTAL_MARGIN_DP = fxz8mb.GU39Hcg.qLLw0g(12);
    private static final float TIMER_BOTTOM_NATURAL_PADDING_DP = fxz8mb.GU39Hcg.qLLw0g(28);

    static {
        float f10 = 8;
        GAP_PILL_TO_LABEL_DP = fxz8mb.GU39Hcg.qLLw0g(f10);
        GAP_LABEL_TO_TIMER_DP = fxz8mb.GU39Hcg.qLLw0g(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BonusTimerExtensionBlock$lambda$24$lambda$23$lambda$22$lambda$21(FjjWA4N fjjWA4N) {
        H8UuVVi h8UuVVi = (H8UuVVi) fjjWA4N.getValue();
        if (h8UuVVi != null) {
            if (h8UuVVi.yxejkub()) {
                h8UuVVi = null;
            }
            if (h8UuVVi != null) {
                h8UuVVi.uYRSwDm(Unit.INSTANCE);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BonusTimerExtensionBlock$lambda$25(boolean z10, BonusExtensionConfig bonusExtensionConfig, Function2 function2, Function3 function3, androidx.compose.ui.JQAVH jqavh, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        BonusTimerExtensionBlock(z10, bonusExtensionConfig, function2, function3, jqavh, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BonusTimerExtensionBlock$lambda$3(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BonusTimerExtensionBlock$lambda$4(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BonusTimerExtensionBlock$lambda$6(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BonusTimerExtensionBlock$lambda$7(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00db  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    private static final void ConfiguredBonusDaysText(BonusExtensionConfig bonusExtensionConfig, final Function0<Unit> function0, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        BonusExtensionConfig bonusExtensionConfig2;
        int i12;
        Function0<Unit> function1;
        androidx.compose.ui.JQAVH jqavh2;
        String daysBgColorHex;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1534401739);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            bonusExtensionConfig2 = bonusExtensionConfig;
        } else if ((i10 & 6) == 0) {
            bonusExtensionConfig2 = bonusExtensionConfig;
            i12 = (sFMiYaMK94T.aNB31q(bonusExtensionConfig2) ? 4 : 2) | i10;
        } else {
            bonusExtensionConfig2 = bonusExtensionConfig;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.aNB31q(function1) ? 32 : 16;
            }
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1534401739, i12, -1, "net.one97.storefront.view.customviews.bonusextension.ConfiguredBonusDaysText (BonusTimerExtensionBlock.kt:433)");
                }
                int bonusDays = bonusExtensionConfig2.getBonusDays();
                String daysFormat = bonusExtensionConfig2.getDaysFormat();
                daysBgColorHex = bonusExtensionConfig2.getDaysBgColorHex();
                if (daysBgColorHex == null) {
                    daysBgColorHex = bonusExtensionConfig2.getHaloColorHex();
                }
                BonusDaysTextDefaults bonusDaysTextDefaults = BonusDaysTextDefaults.INSTANCE;
                sFMiYa2 = sFMiYaMK94T;
                BonusDaysTextKt.m2062BonusDaysTexthdjwHa0(bonusDays, jqavh2, 0.0f, m2085toComposeColorOrDefault4WTKRHQ(bonusExtensionConfig2.getTextColorHex(), bonusDaysTextDefaults.m2060getTextColor0d7_KjU()), m2085toComposeColorOrDefault4WTKRHQ(daysBgColorHex, bonusDaysTextDefaults.m2059getGlowColor0d7_KjU()), m2085toComposeColorOrDefault4WTKRHQ(bonusExtensionConfig2.getTextShadowColorHex(), bonusDaysTextDefaults.m2061getTextShadowColor0d7_KjU()), daysFormat, function1, sFMiYa2, ((i12 >> 3) & 112) | ((i12 << 18) & 29360128), 4);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
            }
            jqavh3 = jqavh2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final BonusExtensionConfig bonusExtensionConfig3 = bonusExtensionConfig2;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BonusTimerExtensionBlockKt.ConfiguredBonusDaysText$lambda$29(bonusExtensionConfig3, function0, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        if ((i12 & 147) == 146) {
            if (i13 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1534401739, i12, -1, "net.one97.storefront.view.customviews.bonusextension.ConfiguredBonusDaysText (BonusTimerExtensionBlock.kt:433)");
            }
            int bonusDays2 = bonusExtensionConfig2.getBonusDays();
            String daysFormat2 = bonusExtensionConfig2.getDaysFormat();
            daysBgColorHex = bonusExtensionConfig2.getDaysBgColorHex();
            if (daysBgColorHex == null) {
                daysBgColorHex = bonusExtensionConfig2.getHaloColorHex();
            }
            BonusDaysTextDefaults bonusDaysTextDefaults2 = BonusDaysTextDefaults.INSTANCE;
            sFMiYa2 = sFMiYaMK94T;
            BonusDaysTextKt.m2062BonusDaysTexthdjwHa0(bonusDays2, jqavh2, 0.0f, m2085toComposeColorOrDefault4WTKRHQ(bonusExtensionConfig2.getTextColorHex(), bonusDaysTextDefaults2.m2060getTextColor0d7_KjU()), m2085toComposeColorOrDefault4WTKRHQ(daysBgColorHex, bonusDaysTextDefaults2.m2059getGlowColor0d7_KjU()), m2085toComposeColorOrDefault4WTKRHQ(bonusExtensionConfig2.getTextShadowColorHex(), bonusDaysTextDefaults2.m2061getTextShadowColor0d7_KjU()), daysFormat2, function1, sFMiYa2, ((i12 >> 3) & 112) | ((i12 << 18) & 29360128), 4);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i13 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1534401739, i12, -1, "net.one97.storefront.view.customviews.bonusextension.ConfiguredBonusDaysText (BonusTimerExtensionBlock.kt:433)");
            }
            int bonusDays3 = bonusExtensionConfig2.getBonusDays();
            String daysFormat3 = bonusExtensionConfig2.getDaysFormat();
            daysBgColorHex = bonusExtensionConfig2.getDaysBgColorHex();
            if (daysBgColorHex == null) {
                daysBgColorHex = bonusExtensionConfig2.getHaloColorHex();
            }
            BonusDaysTextDefaults bonusDaysTextDefaults3 = BonusDaysTextDefaults.INSTANCE;
            sFMiYa2 = sFMiYaMK94T;
            BonusDaysTextKt.m2062BonusDaysTexthdjwHa0(bonusDays3, jqavh2, 0.0f, m2085toComposeColorOrDefault4WTKRHQ(bonusExtensionConfig2.getTextColorHex(), bonusDaysTextDefaults3.m2060getTextColor0d7_KjU()), m2085toComposeColorOrDefault4WTKRHQ(daysBgColorHex, bonusDaysTextDefaults3.m2059getGlowColor0d7_KjU()), m2085toComposeColorOrDefault4WTKRHQ(bonusExtensionConfig2.getTextShadowColorHex(), bonusDaysTextDefaults3.m2061getTextShadowColor0d7_KjU()), daysFormat3, function1, sFMiYa2, ((i12 >> 3) & 112) | ((i12 << 18) & 29360128), 4);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        jqavh3 = jqavh2;
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final BonusExtensionConfig bonusExtensionConfig4 = bonusExtensionConfig2;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.O5Z56VT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BonusTimerExtensionBlockKt.ConfiguredBonusDaysText$lambda$29(bonusExtensionConfig4, function0, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfiguredBonusDaysText$lambda$29(BonusExtensionConfig bonusExtensionConfig, Function0 function0, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ConfiguredBonusDaysText(bonusExtensionConfig, function0, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    private static final void ConfiguredBonusPill(final BonusExtensionConfig bonusExtensionConfig, final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        List<ANa7XE> backgroundGradient;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1878060938);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(bonusExtensionConfig) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            androidx.compose.ui.JQAVH jqavh2 = jqavh;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1878060938, i12, -1, "net.one97.storefront.view.customviews.bonusextension.ConfiguredBonusPill (BonusTimerExtensionBlock.kt:410)");
            }
            String pillText = bonusExtensionConfig.getPillText();
            String pillImageUrl = bonusExtensionConfig.getPillImageUrl();
            List<String> pillBackgroundGradientHex = bonusExtensionConfig.getPillBackgroundGradientHex();
            if (pillBackgroundGradientHex == null || (backgroundGradient = toComposeColorListOrDefault(pillBackgroundGradientHex, BonusPillDefaults.INSTANCE.getBackgroundGradient())) == null) {
                backgroundGradient = BonusPillDefaults.INSTANCE.getBackgroundGradient();
            }
            List<ANa7XE> list = backgroundGradient;
            ANa7XE aNa7XEM2074getPillTextColorQN2ZGVo = bonusExtensionConfig.m2074getPillTextColorQN2ZGVo();
            BonusPillKt.m2076BonusPillukhzSk(pillText, jqavh2, 0.0f, pillImageUrl, list, aNa7XEM2074getPillTextColorQN2ZGVo != null ? aNa7XEM2074getPillTextColorQN2ZGVo.sMxPLer() : BonusPillDefaults.INSTANCE.m2075getTextColor0d7_KjU(), sFMiYaMK94T, i12 & 112, 4);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh = jqavh2;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.U080F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BonusTimerExtensionBlockKt.ConfiguredBonusPill$lambda$28(bonusExtensionConfig, jqavh, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfiguredBonusPill$lambda$28(BonusExtensionConfig bonusExtensionConfig, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ConfiguredBonusPill(bonusExtensionConfig, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    private static final List<ANa7XE> toComposeColorListOrDefault(List<String> list, List<ANa7XE> list2) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            Integer parsedColor = ExtensionUtils.INSTANCE.toParsedColor((String) it2.next());
            ANa7XE aNa7XERjljd6i = parsedColor != null ? ANa7XE.rjljd6i(IvVqPzQ.aXYSYCVY(parsedColor.intValue())) : null;
            if (aNa7XERjljd6i != null) {
                arrayList.add(aNa7XERjljd6i);
            }
        }
        if (!arrayList.isEmpty()) {
            list2 = arrayList;
        }
        return list2;
    }

    /* JADX INFO: renamed from: toComposeColorOrDefault-4WTKRHQ, reason: not valid java name */
    private static final long m2085toComposeColorOrDefault4WTKRHQ(String str, long j10) {
        Integer parsedColor = ExtensionUtils.INSTANCE.toParsedColor(str);
        return parsedColor != null ? IvVqPzQ.aXYSYCVY(parsedColor.intValue()) : j10;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:107:0x0203  */
    /* JADX WARN: Code duplicated, block: B:110:0x020f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0213  */
    /* JADX WARN: Code duplicated, block: B:114:0x0234  */
    /* JADX WARN: Code duplicated, block: B:116:0x0242  */
    /* JADX WARN: Code duplicated, block: B:119:0x026a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0274  */
    /* JADX WARN: Code duplicated, block: B:123:0x028b  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:129:0x02db  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:136:0x0310  */
    /* JADX WARN: Code duplicated, block: B:140:0x032c  */
    /* JADX WARN: Code duplicated, block: B:142:0x0373  */
    /* JADX WARN: Code duplicated, block: B:145:0x037f  */
    /* JADX WARN: Code duplicated, block: B:146:0x0383  */
    /* JADX WARN: Code duplicated, block: B:149:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:155:0x043d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0449  */
    /* JADX WARN: Code duplicated, block: B:159:0x044d  */
    /* JADX WARN: Code duplicated, block: B:162:0x046c  */
    /* JADX WARN: Code duplicated, block: B:164:0x047a  */
    /* JADX WARN: Code duplicated, block: B:167:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:168:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:171:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:174:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:177:0x051f  */
    /* JADX WARN: Code duplicated, block: B:181:0x052d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0588  */
    /* JADX WARN: Code duplicated, block: B:187:0x0594  */
    /* JADX WARN: Code duplicated, block: B:188:0x0598  */
    /* JADX WARN: Code duplicated, block: B:191:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:193:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:196:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:199:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:200:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:203:0x062b  */
    /* JADX WARN: Code duplicated, block: B:207:0x0657  */
    /* JADX WARN: Code duplicated, block: B:211:0x0663  */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:80:0x010d  */
    /* JADX WARN: Code duplicated, block: B:83:0x012b  */
    /* JADX WARN: Code duplicated, block: B:86:0x014b  */
    /* JADX WARN: Code duplicated, block: B:89:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0186  */
    /* JADX WARN: Code duplicated, block: B:93:0x0188  */
    /* JADX WARN: Code duplicated, block: B:96:0x019a  */
    /* JADX WARN: Code duplicated, block: B:97:0x019c  */
    public static final void BonusTimerExtensionBlock(final boolean z10, final BonusExtensionConfig config, final Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, final Function3<? super DayFlipController, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> timerSlot, androidx.compose.ui.JQAVH jqavh, Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        boolean z11;
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        Function0<Unit> function1;
        int i14;
        androidx.compose.ui.JQAVH jqavh3;
        DayFlipController dayFlipControllerRememberDayFlipController;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        FjjWA4N fjjWA4N;
        Object objSgXstV2;
        FjjWA4N fjjWA4N2;
        Object objSgXstV3;
        FjjWA4N fjjWA4N3;
        boolean z12;
        boolean z13;
        boolean z14;
        Object bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1;
        FjjWA4N fjjWA4N4;
        final FjjWA4N fjjWA4N5;
        BonusExtensionConfig bonusExtensionConfig;
        Function0<Unit> function3;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2;
        int iEszJ2B0a;
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Object objSgXstV4;
        int i15;
        Object obj;
        androidx.compose.animation.core.MY3jR mY3jR4;
        Object objSgXstV5;
        androidx.compose.animation.core.MY3jR mY3jR5;
        Object objSgXstV6;
        androidx.compose.animation.core.MY3jR mY3jR6;
        boolean zANB31q;
        Object objSgXstV7;
        androidx.compose.animation.core.MY3jR mY3jR7;
        androidx.compose.animation.core.MY3jR mY3jR8;
        androidx.compose.animation.core.MY3jR mY3jR9;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        Object objSgXstV8;
        float f10;
        Object obj2;
        int i16;
        androidx.compose.animation.core.MY3jR mY3jR10;
        Object objSgXstV9;
        androidx.compose.animation.core.MY3jR mY3jR11;
        Object objSgXstV10;
        androidx.compose.animation.core.MY3jR mY3jR12;
        boolean zANB31q2;
        Object objSgXstV11;
        androidx.compose.animation.core.MY3jR mY3jR13;
        androidx.compose.animation.core.MY3jR mY3jR14;
        androidx.compose.animation.core.MY3jR mY3jR15;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        float f11;
        Object objSgXstV12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        final Function0<Unit> function4;
        Object objSgXstV13;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(function2, dmEsJK.eZwcACbPfcZmn);
        Intrinsics.checkNotNullParameter(timerSlot, "timerSlot");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1581325941);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z11 = z10;
        } else if ((i10 & 6) == 0) {
            z11 = z10;
            i12 = (sFMiYaMK94T.rtsRj(z11) ? 4 : 2) | i10;
        } else {
            z11 = z10;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(config) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(timerSlot) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i17 = i11 & 16;
        if (i17 == 0) {
            if ((i10 & 24576) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                i12 |= 196608;
                function1 = function0;
            } else {
                function1 = function0;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i12 |= i14;
                }
            }
            if ((i12 & 74899) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(-233896779);
                    objSgXstV13 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV13 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV13 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV13;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1581325941, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlock (BonusTimerExtensionBlock.kt:162)");
                }
                dayFlipControllerRememberDayFlipController = DayFlipControllerKt.rememberDayFlipController(sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-233894091);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-233892075);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N2 = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-233890000);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N3 = (FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf = Boolean.valueOf(z11);
                sFMiYaMK94T.rJCQt16(-233884980);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zMTWLV = z12 | sFMiYaMK94T.mTWLV(dayFlipControllerRememberDayFlipController) | sFMiYaMK94T.aNB31q(config);
                if ((458752 & i12) == 131072) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zMTWLV | z13;
                Object objSgXstV14 = sFMiYaMK94T.sgXstV();
                if (!z14 || objSgXstV14 == mY3jR.eszJ2B0a()) {
                    Function0<Unit> function5 = function1;
                    fjjWA4N4 = fjjWA4N2;
                    bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1(z11, fjjWA4N3, dayFlipControllerRememberDayFlipController, config, function5, fjjWA4N, fjjWA4N4, null);
                    fjjWA4N5 = fjjWA4N3;
                    bonusExtensionConfig = config;
                    function3 = function5;
                    sFMiYaMK94T.z3luKc(bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1);
                } else {
                    bonusExtensionConfig = config;
                    bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1 = objSgXstV14;
                    function3 = function1;
                    fjjWA4N5 = fjjWA4N3;
                    fjjWA4N4 = fjjWA4N2;
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.osx7Pl0E(boolValueOf, bonusExtensionConfig, (Function2) bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1, sFMiYaMK94T, i12 & 126);
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR2.dUI84(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1691638477);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    i15 = 2;
                    obj = null;
                    objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    i15 = 2;
                    obj = null;
                }
                mY3jR4 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1691640141);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, i15, obj);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                mY3jR5 = (androidx.compose.animation.core.MY3jR) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1691642029);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                Function0<Unit> function6 = function3;
                if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, i15, obj);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                mY3jR6 = (androidx.compose.animation.core.MY3jR) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf2 = Boolean.valueOf(BonusTimerExtensionBlock$lambda$3(fjjWA4N));
                sFMiYaMK94T.rJCQt16(1691644918);
                zANB31q = sFMiYaMK94T.aNB31q(mY3jR4) | sFMiYaMK94T.aNB31q(mY3jR5) | sFMiYaMK94T.aNB31q(mY3jR6);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (!zANB31q || objSgXstV7 == mY3jR.eszJ2B0a()) {
                    mY3jR7 = mY3jR4;
                    mY3jR8 = mY3jR5;
                    mY3jR9 = mY3jR6;
                    objSgXstV7 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$1$1(mY3jR7, fjjWA4N, mY3jR8, mY3jR9, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    mY3jR7 = mY3jR4;
                    mY3jR8 = mY3jR5;
                    mY3jR9 = mY3jR6;
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(boolValueOf2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(1691672786);
                if (BonusTimerExtensionBlock$lambda$3(fjjWA4N) || ((Number) mY3jR8.uYRSwDm()).floatValue() > 0.0f || ((Number) mY3jR9.uYRSwDm()).floatValue() > 0.0f) {
                    androidx.compose.ui.JQAVH.MY3jR mY3jR16 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(androidx.compose.ui.NUIvmoc.eszJ2B0a(mY3jR16, Z_INDEX_PILL), 0.0f, 1, obj), BONUS_CONTENT_HORIZONTAL_MARGIN_DP, 0.0f, 2, obj), fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR9.uYRSwDm()).floatValue()));
                    UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.uTIfLNK0(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    ConfiguredBonusPill(bonusExtensionConfig, androidx.compose.ui.draw.MY3jR.eszJ2B0a(VX4rr.eLbhX59K(mY3jR16, 0.0f, fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR7.uYRSwDm()).floatValue()), 1, null), ((Number) mY3jR8.uYRSwDm()).floatValue()), sFMiYaMK94T, (i12 >> 3) & 14, 0);
                    sFMiYaMK94T.dUI84();
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR17 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR17, GAP_PILL_TO_LABEL_DP), sFMiYaMK94T, 6);
                int i18 = i12 >> 6;
                function2.invoke(sFMiYaMK94T, Integer.valueOf(i18 & 14));
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR17, GAP_LABEL_TO_TIMER_DP), sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.NUIvmoc.eszJ2B0a(mY3jR17, 1.0f);
                UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                timerSlot.invoke(dayFlipControllerRememberDayFlipController, sFMiYaMK94T, Integer.valueOf(i18 & 112));
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(1691779117);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                    f10 = 0.0f;
                    obj2 = null;
                    i16 = 2;
                    objSgXstV8 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                } else {
                    f10 = 0.0f;
                    obj2 = null;
                    i16 = 2;
                }
                mY3jR10 = (androidx.compose.animation.core.MY3jR) objSgXstV8;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1691780813);
                objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f10, f10, i16, obj2);
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                mY3jR11 = (androidx.compose.animation.core.MY3jR) objSgXstV9;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1691782788);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                    objSgXstV10 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(TIMER_BOTTOM_NATURAL_PADDING_DP, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                }
                mY3jR12 = (androidx.compose.animation.core.MY3jR) objSgXstV10;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf3 = Boolean.valueOf(BonusTimerExtensionBlock$lambda$6(fjjWA4N4));
                sFMiYaMK94T.rJCQt16(1691788451);
                zANB31q2 = sFMiYaMK94T.aNB31q(mY3jR10) | sFMiYaMK94T.aNB31q(mY3jR11) | sFMiYaMK94T.aNB31q(mY3jR12);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (!zANB31q2 || objSgXstV11 == mY3jR.eszJ2B0a()) {
                    mY3jR13 = mY3jR10;
                    mY3jR14 = mY3jR11;
                    mY3jR15 = mY3jR12;
                    objSgXstV11 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1(mY3jR13, fjjWA4N4, mY3jR14, mY3jR15, null);
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                } else {
                    mY3jR13 = mY3jR10;
                    mY3jR14 = mY3jR11;
                    mY3jR15 = mY3jR12;
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(boolValueOf3, (Function2) objSgXstV11, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhRjljd6i2 = Wg91SLQ.rjljd6i(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR17, 0.0f, 1, null), BONUS_CONTENT_HORIZONTAL_MARGIN_DP, 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR15.uYRSwDm()).floatValue()));
                UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i2);
                function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
                function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
                sFMiYaMK94T.rJCQt16(985158457);
                if (BonusTimerExtensionBlock$lambda$6(fjjWA4N4)) {
                    f11 = 0.0f;
                } else {
                    f11 = 0.0f;
                    if (((Number) mY3jR14.uYRSwDm()).floatValue() <= 0.0f) {
                        sFMiYa2 = sFMiYaMK94T;
                    }
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    function4 = function6;
                }
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.draw.MY3jR.eszJ2B0a(VX4rr.eLbhX59K(mY3jR17, f11, fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR13.uYRSwDm()).floatValue()), 1, null), ((Number) mY3jR14.uYRSwDm()).floatValue());
                sFMiYaMK94T.rJCQt16(985168159);
                objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                    objSgXstV12 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.Gyx10a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonusTimerExtensionBlockKt.BonusTimerExtensionBlock$lambda$24$lambda$23$lambda$22$lambda$21(fjjWA4N5);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV12);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                ConfiguredBonusDaysText(config, (Function0) objSgXstV12, jqavhEszJ2B0a2, sFMiYa2, ((i12 >> 3) & 14) | 48, 0);
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                function4 = function6;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
                function4 = function1;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.NUIvmoc
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return BonusTimerExtensionBlockKt.BonusTimerExtensionBlock$lambda$25(z10, config, function2, timerSlot, jqavh4, function4, i10, i11, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        jqavh2 = jqavh;
        i13 = i11 & 32;
        if (i13 != 0) {
            i12 |= 196608;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i12 |= i14;
            }
        }
        if ((i12 & 74899) == 74898) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                sFMiYaMK94T.rJCQt16(-233896779);
                objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (objSgXstV13 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV13 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                function1 = (Function0) objSgXstV13;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1581325941, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlock (BonusTimerExtensionBlock.kt:162)");
            }
            dayFlipControllerRememberDayFlipController = DayFlipControllerKt.rememberDayFlipController(sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(-233894091);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-233892075);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N2 = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-233890000);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N3 = (FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf4 = Boolean.valueOf(z11);
            sFMiYaMK94T.rJCQt16(-233884980);
            if ((i12 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zMTWLV2 = z12 | sFMiYaMK94T.mTWLV(dayFlipControllerRememberDayFlipController) | sFMiYaMK94T.aNB31q(config);
            if ((458752 & i12) == 131072) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zMTWLV2 | z13;
            Object objSgXstV15 = sFMiYaMK94T.sgXstV();
            if (z14) {
                Function0<Unit> function7 = function1;
                fjjWA4N4 = fjjWA4N2;
                bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1(z11, fjjWA4N3, dayFlipControllerRememberDayFlipController, config, function7, fjjWA4N, fjjWA4N4, null);
                fjjWA4N5 = fjjWA4N3;
                bonusExtensionConfig = config;
                function3 = function7;
                sFMiYaMK94T.z3luKc(bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1);
            } else {
                Function0<Unit> function8 = function1;
                fjjWA4N4 = fjjWA4N2;
                bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1(z11, fjjWA4N3, dayFlipControllerRememberDayFlipController, config, function8, fjjWA4N, fjjWA4N4, null);
                fjjWA4N5 = fjjWA4N3;
                bonusExtensionConfig = config;
                function3 = function8;
                sFMiYaMK94T.z3luKc(bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.osx7Pl0E(boolValueOf4, bonusExtensionConfig, (Function2) bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1, sFMiYaMK94T, i12 & 126);
            mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR2.dUI84(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1691638477);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                i15 = 2;
                obj = null;
                objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                i15 = 2;
                obj = null;
            }
            mY3jR4 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1691640141);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, i15, obj);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            mY3jR5 = (androidx.compose.animation.core.MY3jR) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1691642029);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            Function0<Unit> function9 = function3;
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, i15, obj);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            mY3jR6 = (androidx.compose.animation.core.MY3jR) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf5 = Boolean.valueOf(BonusTimerExtensionBlock$lambda$3(fjjWA4N));
            sFMiYaMK94T.rJCQt16(1691644918);
            zANB31q = sFMiYaMK94T.aNB31q(mY3jR4) | sFMiYaMK94T.aNB31q(mY3jR5) | sFMiYaMK94T.aNB31q(mY3jR6);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                mY3jR7 = mY3jR4;
                mY3jR8 = mY3jR5;
                mY3jR9 = mY3jR6;
                objSgXstV7 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$1$1(mY3jR7, fjjWA4N, mY3jR8, mY3jR9, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                mY3jR7 = mY3jR4;
                mY3jR8 = mY3jR5;
                mY3jR9 = mY3jR6;
                objSgXstV7 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$1$1(mY3jR7, fjjWA4N, mY3jR8, mY3jR9, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(boolValueOf5, (Function2) objSgXstV7, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(1691672786);
            if (BonusTimerExtensionBlock$lambda$3(fjjWA4N)) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR18 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhRjljd6i3 = Wg91SLQ.rjljd6i(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(androidx.compose.ui.NUIvmoc.eszJ2B0a(mY3jR18, Z_INDEX_PILL), 0.0f, 1, obj), BONUS_CONTENT_HORIZONTAL_MARGIN_DP, 0.0f, 2, obj), fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR9.uYRSwDm()).floatValue()));
                UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.uTIfLNK0(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i3);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn4, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                ConfiguredBonusPill(bonusExtensionConfig, androidx.compose.ui.draw.MY3jR.eszJ2B0a(VX4rr.eLbhX59K(mY3jR18, 0.0f, fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR7.uYRSwDm()).floatValue()), 1, null), ((Number) mY3jR8.uYRSwDm()).floatValue()), sFMiYaMK94T, (i12 >> 3) & 14, 0);
                sFMiYaMK94T.dUI84();
            } else {
                androidx.compose.ui.JQAVH.MY3jR mY3jR19 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhRjljd6i4 = Wg91SLQ.rjljd6i(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(androidx.compose.ui.NUIvmoc.eszJ2B0a(mY3jR19, Z_INDEX_PILL), 0.0f, 1, obj), BONUS_CONTENT_HORIZONTAL_MARGIN_DP, 0.0f, 2, obj), fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR9.uYRSwDm()).floatValue()));
                UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.uTIfLNK0(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i4);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn5, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp7, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E7, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                ConfiguredBonusPill(bonusExtensionConfig, androidx.compose.ui.draw.MY3jR.eszJ2B0a(VX4rr.eLbhX59K(mY3jR19, 0.0f, fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR7.uYRSwDm()).floatValue()), 1, null), ((Number) mY3jR8.uYRSwDm()).floatValue()), sFMiYaMK94T, (i12 >> 3) & 14, 0);
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR110 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR110, GAP_PILL_TO_LABEL_DP), sFMiYaMK94T, 6);
            int i19 = i12 >> 6;
            function2.invoke(sFMiYaMK94T, Integer.valueOf(i19 & 14));
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR110, GAP_LABEL_TO_TIMER_DP), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.NUIvmoc.eszJ2B0a(mY3jR110, 1.0f);
            UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
            function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn6, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp8, mY3jR3.dUI84());
            function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E8, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            timerSlot.invoke(dayFlipControllerRememberDayFlipController, sFMiYaMK94T, Integer.valueOf(i19 & 112));
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(1691779117);
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                f10 = 0.0f;
                obj2 = null;
                i16 = 2;
                objSgXstV8 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV8);
            } else {
                f10 = 0.0f;
                obj2 = null;
                i16 = 2;
            }
            mY3jR10 = (androidx.compose.animation.core.MY3jR) objSgXstV8;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1691780813);
            objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                objSgXstV9 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f10, f10, i16, obj2);
                sFMiYaMK94T.z3luKc(objSgXstV9);
            }
            mY3jR11 = (androidx.compose.animation.core.MY3jR) objSgXstV9;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1691782788);
            objSgXstV10 = sFMiYaMK94T.sgXstV();
            if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                objSgXstV10 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(TIMER_BOTTOM_NATURAL_PADDING_DP, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV10);
            }
            mY3jR12 = (androidx.compose.animation.core.MY3jR) objSgXstV10;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf6 = Boolean.valueOf(BonusTimerExtensionBlock$lambda$6(fjjWA4N4));
            sFMiYaMK94T.rJCQt16(1691788451);
            zANB31q2 = sFMiYaMK94T.aNB31q(mY3jR10) | sFMiYaMK94T.aNB31q(mY3jR11) | sFMiYaMK94T.aNB31q(mY3jR12);
            objSgXstV11 = sFMiYaMK94T.sgXstV();
            if (zANB31q2) {
                mY3jR13 = mY3jR10;
                mY3jR14 = mY3jR11;
                mY3jR15 = mY3jR12;
                objSgXstV11 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1(mY3jR13, fjjWA4N4, mY3jR14, mY3jR15, null);
                sFMiYaMK94T.z3luKc(objSgXstV11);
            } else {
                mY3jR13 = mY3jR10;
                mY3jR14 = mY3jR11;
                mY3jR15 = mY3jR12;
                objSgXstV11 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1(mY3jR13, fjjWA4N4, mY3jR14, mY3jR15, null);
                sFMiYaMK94T.z3luKc(objSgXstV11);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(boolValueOf6, (Function2) objSgXstV11, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhRjljd6i5 = Wg91SLQ.rjljd6i(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR110, 0.0f, 1, null), BONUS_CONTENT_HORIZONTAL_MARGIN_DP, 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR15.uYRSwDm()).floatValue()));
            UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i5);
            function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn7, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp9, mY3jR3.dUI84());
            function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E9, mY3jR3.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(985158457);
            if (BonusTimerExtensionBlock$lambda$6(fjjWA4N4)) {
                f11 = 0.0f;
                if (((Number) mY3jR14.uYRSwDm()).floatValue() <= 0.0f) {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                function4 = function9;
            } else {
                f11 = 0.0f;
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.draw.MY3jR.eszJ2B0a(VX4rr.eLbhX59K(mY3jR110, f11, fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR13.uYRSwDm()).floatValue()), 1, null), ((Number) mY3jR14.uYRSwDm()).floatValue());
            sFMiYaMK94T.rJCQt16(985168159);
            objSgXstV12 = sFMiYaMK94T.sgXstV();
            if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                objSgXstV12 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.Gyx10a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BonusTimerExtensionBlockKt.BonusTimerExtensionBlock$lambda$24$lambda$23$lambda$22$lambda$21(fjjWA4N5);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV12);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            ConfiguredBonusDaysText(config, (Function0) objSgXstV12, jqavhEszJ2B0a4, sFMiYa2, ((i12 >> 3) & 14) | 48, 0);
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
            function4 = function9;
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                sFMiYaMK94T.rJCQt16(-233896779);
                objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (objSgXstV13 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV13 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                function1 = (Function0) objSgXstV13;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1581325941, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlock (BonusTimerExtensionBlock.kt:162)");
            }
            dayFlipControllerRememberDayFlipController = DayFlipControllerKt.rememberDayFlipController(sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(-233894091);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-233892075);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N2 = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-233890000);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N3 = (FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf7 = Boolean.valueOf(z11);
            sFMiYaMK94T.rJCQt16(-233884980);
            if ((i12 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zMTWLV3 = z12 | sFMiYaMK94T.mTWLV(dayFlipControllerRememberDayFlipController) | sFMiYaMK94T.aNB31q(config);
            if ((458752 & i12) == 131072) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zMTWLV3 | z13;
            Object objSgXstV16 = sFMiYaMK94T.sgXstV();
            if (z14) {
                Function0<Unit> function10 = function1;
                fjjWA4N4 = fjjWA4N2;
                bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1(z11, fjjWA4N3, dayFlipControllerRememberDayFlipController, config, function10, fjjWA4N, fjjWA4N4, null);
                fjjWA4N5 = fjjWA4N3;
                bonusExtensionConfig = config;
                function3 = function10;
                sFMiYaMK94T.z3luKc(bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1);
            } else {
                Function0<Unit> function11 = function1;
                fjjWA4N4 = fjjWA4N2;
                bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1(z11, fjjWA4N3, dayFlipControllerRememberDayFlipController, config, function11, fjjWA4N, fjjWA4N4, null);
                fjjWA4N5 = fjjWA4N3;
                bonusExtensionConfig = config;
                function3 = function11;
                sFMiYaMK94T.z3luKc(bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.osx7Pl0E(boolValueOf7, bonusExtensionConfig, (Function2) bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1, sFMiYaMK94T, i12 & 126);
            mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR2.dUI84(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1691638477);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                i15 = 2;
                obj = null;
                objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                i15 = 2;
                obj = null;
            }
            mY3jR4 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1691640141);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, i15, obj);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            mY3jR5 = (androidx.compose.animation.core.MY3jR) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1691642029);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            Function0<Unit> function12 = function3;
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, i15, obj);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            mY3jR6 = (androidx.compose.animation.core.MY3jR) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf8 = Boolean.valueOf(BonusTimerExtensionBlock$lambda$3(fjjWA4N));
            sFMiYaMK94T.rJCQt16(1691644918);
            zANB31q = sFMiYaMK94T.aNB31q(mY3jR4) | sFMiYaMK94T.aNB31q(mY3jR5) | sFMiYaMK94T.aNB31q(mY3jR6);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                mY3jR7 = mY3jR4;
                mY3jR8 = mY3jR5;
                mY3jR9 = mY3jR6;
                objSgXstV7 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$1$1(mY3jR7, fjjWA4N, mY3jR8, mY3jR9, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                mY3jR7 = mY3jR4;
                mY3jR8 = mY3jR5;
                mY3jR9 = mY3jR6;
                objSgXstV7 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$1$1(mY3jR7, fjjWA4N, mY3jR8, mY3jR9, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(boolValueOf8, (Function2) objSgXstV7, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(1691672786);
            if (BonusTimerExtensionBlock$lambda$3(fjjWA4N)) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR111 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhRjljd6i6 = Wg91SLQ.rjljd6i(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(androidx.compose.ui.NUIvmoc.eszJ2B0a(mY3jR111, Z_INDEX_PILL), 0.0f, 1, obj), BONUS_CONTENT_HORIZONTAL_MARGIN_DP, 0.0f, 2, obj), fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR9.uYRSwDm()).floatValue()));
                UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.uTIfLNK0(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i6);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn8, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                ConfiguredBonusPill(bonusExtensionConfig, androidx.compose.ui.draw.MY3jR.eszJ2B0a(VX4rr.eLbhX59K(mY3jR111, 0.0f, fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR7.uYRSwDm()).floatValue()), 1, null), ((Number) mY3jR8.uYRSwDm()).floatValue()), sFMiYaMK94T, (i12 >> 3) & 14, 0);
                sFMiYaMK94T.dUI84();
            } else {
                androidx.compose.ui.JQAVH.MY3jR mY3jR112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhRjljd6i7 = Wg91SLQ.rjljd6i(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(androidx.compose.ui.NUIvmoc.eszJ2B0a(mY3jR112, Z_INDEX_PILL), 0.0f, 1, obj), BONUS_CONTENT_HORIZONTAL_MARGIN_DP, 0.0f, 2, obj), fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR9.uYRSwDm()).floatValue()));
                UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.uTIfLNK0(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i7);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn9, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp12, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E12, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                ConfiguredBonusPill(bonusExtensionConfig, androidx.compose.ui.draw.MY3jR.eszJ2B0a(VX4rr.eLbhX59K(mY3jR112, 0.0f, fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR7.uYRSwDm()).floatValue()), 1, null), ((Number) mY3jR8.uYRSwDm()).floatValue()), sFMiYaMK94T, (i12 >> 3) & 14, 0);
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR113 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR113, GAP_PILL_TO_LABEL_DP), sFMiYaMK94T, 6);
            int i110 = i12 >> 6;
            function2.invoke(sFMiYaMK94T, Integer.valueOf(i110 & 14));
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR113, GAP_LABEL_TO_TIMER_DP), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.NUIvmoc.eszJ2B0a(mY3jR113, 1.0f);
            UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
            function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn10, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp13, mY3jR3.dUI84());
            function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E13, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS8 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            timerSlot.invoke(dayFlipControllerRememberDayFlipController, sFMiYaMK94T, Integer.valueOf(i110 & 112));
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(1691779117);
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                f10 = 0.0f;
                obj2 = null;
                i16 = 2;
                objSgXstV8 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV8);
            } else {
                f10 = 0.0f;
                obj2 = null;
                i16 = 2;
            }
            mY3jR10 = (androidx.compose.animation.core.MY3jR) objSgXstV8;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1691780813);
            objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                objSgXstV9 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f10, f10, i16, obj2);
                sFMiYaMK94T.z3luKc(objSgXstV9);
            }
            mY3jR11 = (androidx.compose.animation.core.MY3jR) objSgXstV9;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1691782788);
            objSgXstV10 = sFMiYaMK94T.sgXstV();
            if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                objSgXstV10 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(TIMER_BOTTOM_NATURAL_PADDING_DP, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV10);
            }
            mY3jR12 = (androidx.compose.animation.core.MY3jR) objSgXstV10;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf9 = Boolean.valueOf(BonusTimerExtensionBlock$lambda$6(fjjWA4N4));
            sFMiYaMK94T.rJCQt16(1691788451);
            zANB31q2 = sFMiYaMK94T.aNB31q(mY3jR10) | sFMiYaMK94T.aNB31q(mY3jR11) | sFMiYaMK94T.aNB31q(mY3jR12);
            objSgXstV11 = sFMiYaMK94T.sgXstV();
            if (zANB31q2) {
                mY3jR13 = mY3jR10;
                mY3jR14 = mY3jR11;
                mY3jR15 = mY3jR12;
                objSgXstV11 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1(mY3jR13, fjjWA4N4, mY3jR14, mY3jR15, null);
                sFMiYaMK94T.z3luKc(objSgXstV11);
            } else {
                mY3jR13 = mY3jR10;
                mY3jR14 = mY3jR11;
                mY3jR15 = mY3jR12;
                objSgXstV11 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1(mY3jR13, fjjWA4N4, mY3jR14, mY3jR15, null);
                sFMiYaMK94T.z3luKc(objSgXstV11);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(boolValueOf9, (Function2) objSgXstV11, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhRjljd6i8 = Wg91SLQ.rjljd6i(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR113, 0.0f, 1, null), BONUS_CONTENT_HORIZONTAL_MARGIN_DP, 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR15.uYRSwDm()).floatValue()));
            UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i8);
            function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn11, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp14, mY3jR3.dUI84());
            function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E14, mY3jR3.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(985158457);
            if (BonusTimerExtensionBlock$lambda$6(fjjWA4N4)) {
                f11 = 0.0f;
                if (((Number) mY3jR14.uYRSwDm()).floatValue() <= 0.0f) {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                function4 = function12;
            } else {
                f11 = 0.0f;
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.draw.MY3jR.eszJ2B0a(VX4rr.eLbhX59K(mY3jR113, f11, fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR13.uYRSwDm()).floatValue()), 1, null), ((Number) mY3jR14.uYRSwDm()).floatValue());
            sFMiYaMK94T.rJCQt16(985168159);
            objSgXstV12 = sFMiYaMK94T.sgXstV();
            if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                objSgXstV12 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.Gyx10a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BonusTimerExtensionBlockKt.BonusTimerExtensionBlock$lambda$24$lambda$23$lambda$22$lambda$21(fjjWA4N5);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV12);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            ConfiguredBonusDaysText(config, (Function0) objSgXstV12, jqavhEszJ2B0a6, sFMiYa2, ((i12 >> 3) & 14) | 48, 0);
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
            function4 = function12;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.NUIvmoc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return BonusTimerExtensionBlockKt.BonusTimerExtensionBlock$lambda$25(z10, config, function2, timerSlot, jqavh4, function4, i10, i11, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }
}
