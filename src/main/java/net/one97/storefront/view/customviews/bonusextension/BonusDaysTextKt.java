package net.one97.storefront.view.customviews.bonusextension;

import androidx.compose.animation.Jg4Z0Io9;
import androidx.compose.animation.core.ItX6BnZf;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.text.BgOcqi;
import androidx.compose.ui.text.QLaNltKD;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.ZKBAd;
import androidx.compose.ui.text.style.AXWzg4r;
import com.paytm.network.utils.RedirectTrail;
import fxz8mb.XR9Xco;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.view.viewholder.SFComposeFlexKt;
import net.one97.storefront.view.viewholder.ui.theme.TypeKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001ae\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010#\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$\u001a'\u0010,\u001a\u00020)2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+\u001a)\u00100\u001a\u00020-2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b.\u0010/\u001a/\u00105\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020'H\u0002¢\u0006\u0004\b5\u00106\u001a!\u0010:\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u00107\u001a\u00020)H\u0003¢\u0006\u0004\b8\u00109\u001a7\u0010?\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0003¢\u0006\u0004\b=\u0010>\"\u0014\u0010@\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010A\"\u0014\u0010B\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\bB\u0010A\"\u0014\u0010C\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010A\"\u0014\u0010D\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E\"\u0014\u0010F\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u0010E\"\u0014\u0010G\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010E\"\u0014\u0010H\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010E\"\u0014\u0010I\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010E\"\u0014\u0010J\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010E\"\u0014\u0010K\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010E\"\u0014\u0010L\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\bL\u0010E\"\u0014\u0010M\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u0010E\"\u0014\u0010N\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\bN\u0010O\"\u0014\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010A\"\u0014\u0010R\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010E\"\u0014\u0010S\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010E\"\u0014\u0010T\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010E\"\u0014\u0010U\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u0010A\"\u0014\u0010V\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bV\u0010A\"\u0014\u0010W\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bW\u0010A\"\u0014\u0010X\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010A\"\u0014\u0010Y\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010A\"\u0014\u0010Z\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010A\"\u0014\u0010[\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b[\u0010\\\"\u0014\u0010]\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b]\u0010\\¨\u0006_²\u0006\u000e\u0010^\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "targetDays", "", "bonusRollDurationMs", "(I)J", "", "bonusRollStepDelaysMs", "(I)Ljava/util/List;", "bonusRollAnimMs", "(I)I", "Landroidx/compose/ui/JQAVH;", "modifier", "Lfxz8mb/GU39Hcg;", "maxWidth", "Landroidx/compose/ui/graphics/ANa7XE;", "textColor", "glowColor", "textShadowColor", "", "daysFormat", "Lkotlin/Function0;", "", "onRollComplete", "BonusDaysText-hdjwHa0", "(ILandroidx/compose/ui/JQAVH;FJJJLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;II)V", "BonusDaysText", "Lkotlin/Pair;", "splitDaysFormat", "(Ljava/lang/String;)Lkotlin/Pair;", "Landroidx/compose/ui/text/CWlPQz9u;", "textMeasurer", "Lfxz8mb/LNd998w;", "density", "Landroidx/compose/ui/text/ZTkvew3;", "style", "measureWidestRollDigitWidth", "(ILandroidx/compose/ui/text/CWlPQz9u;Lfxz8mb/LNd998w;Landroidx/compose/ui/text/ZTkvew3;)F", "totalIntrinsicWidth", "containerWidth", "", "needsEllipsis", "", "haloEllipseRxFraction-Md-fbLM", "(FFZ)F", "haloEllipseRxFraction", "Lnet/one97/storefront/view/customviews/bonusextension/BonusRowMetrics;", "rememberBonusRowMetrics-rAjV9yQ", "(IFLjava/lang/String;Landroidx/compose/runtime/SFMiYa;I)Lnet/one97/storefront/view/customviews/bonusextension/BonusRowMetrics;", "rememberBonusRowMetrics", "prefix", "digit", "suffix", "useDefaultGap", "buildBonusDaysLine", "(Ljava/lang/String;ILjava/lang/String;Z)Ljava/lang/String;", "ellipseRxFraction", "Halo-3J-VO9M", "(JFLandroidx/compose/runtime/SFMiYa;II)V", "Halo", "rollAnimMs", "metrics", "BonusRow-ZkgLGzA", "(IILnet/one97/storefront/view/customviews/bonusextension/BonusRowMetrics;JJLandroidx/compose/runtime/SFMiYa;I)V", "BonusRow", "HOLD_BEFORE_ROLL_MS", "J", "BONUS_ROLL_TOTAL_MS", "BONUS_ROLL_STEP_CAP_MS", "HALO_HEIGHT_DP", "F", "HALO_ELLIPSE_RX_FRAC", "HALO_ELLIPSE_RY_DP", "HALO_BLUR_DP", "HALO_FILL_ALPHA", "HALO_GRADIENT_ALPHA_CENTER", "HALO_GRADIENT_ALPHA_EDGE", "HALO_GRADIENT_STOP_CENTER", "HALO_GRADIENT_STOP_EDGE", "BONUS_TEXT_FONT_SP", "I", "Lfxz8mb/Jg4Z0Io9;", "BONUS_TEXT_LETTER_SPACING_SP", "BONUS_TEXT_GAP_DP", "DIGIT_SLOT_EXTRA_PADDING_DP", "BONUS_TEXT_SHADOW_BLUR_DP", "BONUS_TEXT_COLOR_ARGB", "BONUS_TEXT_SHADOW_ARGB", "BONUS_HALO_COLOR_ARGB", "DefaultBonusTextColor", "DefaultBonusGlowColor", "DefaultBonusTextShadowColor", "DEFAULT_DAYS_PREFIX", "Ljava/lang/String;", "DEFAULT_DAYS_SUFFIX", "currentDigit", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BonusDaysTextKt {
    private static final long BONUS_ROLL_STEP_CAP_MS = 65;
    public static final long BONUS_ROLL_TOTAL_MS = 1000;
    private static final int BONUS_TEXT_FONT_SP = 35;
    private static final long BONUS_TEXT_SHADOW_ARGB = 0;
    private static final String DEFAULT_DAYS_PREFIX = "+";
    private static final String DEFAULT_DAYS_SUFFIX = " DAYS";
    private static final float HALO_ELLIPSE_RX_FRAC = 0.392f;
    private static final float HALO_FILL_ALPHA = 0.3f;
    private static final float HALO_GRADIENT_ALPHA_CENTER = 1.0f;
    private static final float HALO_GRADIENT_ALPHA_EDGE = 0.6f;
    private static final float HALO_GRADIENT_STOP_CENTER = 0.0f;
    private static final float HALO_GRADIENT_STOP_EDGE = 1.0f;
    private static final long HOLD_BEFORE_ROLL_MS = 800;
    private static final float HALO_HEIGHT_DP = fxz8mb.GU39Hcg.qLLw0g(88);
    private static final float HALO_ELLIPSE_RY_DP = fxz8mb.GU39Hcg.qLLw0g(42);
    private static final float HALO_BLUR_DP = fxz8mb.GU39Hcg.qLLw0g(20);
    private static final long BONUS_TEXT_LETTER_SPACING_SP = XR9Xco.dUI84(-0.5d);
    private static final float BONUS_TEXT_GAP_DP = fxz8mb.GU39Hcg.qLLw0g(6);
    private static final float DIGIT_SLOT_EXTRA_PADDING_DP = fxz8mb.GU39Hcg.qLLw0g(2);
    private static final float BONUS_TEXT_SHADOW_BLUR_DP = fxz8mb.GU39Hcg.qLLw0g(5);
    private static final long BONUS_TEXT_COLOR_ARGB = 4278420199L;
    private static final long DefaultBonusTextColor = IvVqPzQ.zDWsfFRp(BONUS_TEXT_COLOR_ARGB);
    private static final long BONUS_HALO_COLOR_ARGB = 4278421993L;
    private static final long DefaultBonusGlowColor = IvVqPzQ.zDWsfFRp(BONUS_HALO_COLOR_ARGB);
    private static final long DefaultBonusTextShadowColor = IvVqPzQ.zDWsfFRp(0);

    /* JADX WARN: Code duplicated, block: B:100:0x0126  */
    /* JADX WARN: Code duplicated, block: B:101:0x012a  */
    /* JADX WARN: Code duplicated, block: B:103:0x012d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0130  */
    /* JADX WARN: Code duplicated, block: B:106:0x0134  */
    /* JADX WARN: Code duplicated, block: B:107:0x0137  */
    /* JADX WARN: Code duplicated, block: B:109:0x013b  */
    /* JADX WARN: Code duplicated, block: B:110:0x013d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0141  */
    /* JADX WARN: Code duplicated, block: B:114:0x0153  */
    /* JADX WARN: Code duplicated, block: B:116:0x0163  */
    /* JADX WARN: Code duplicated, block: B:119:0x016b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0179  */
    /* JADX WARN: Code duplicated, block: B:123:0x0190  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:133:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:144:0x0208  */
    /* JADX WARN: Code duplicated, block: B:147:0x025e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0272  */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9 A[PHI: r21
  0x00d9: PHI (r21v8 int) = (r21v2 int), (r21v5 int), (r21v6 int) binds: [B:78:0x00d7, B:86:0x00ed, B:85:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:81:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:95:0x0119  */
    /* JADX WARN: Code duplicated, block: B:97:0x011c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0123  */
    /* JADX INFO: renamed from: BonusDaysText-hdjwHa0, reason: not valid java name */
    public static final void m2062BonusDaysTexthdjwHa0(final int i10, androidx.compose.ui.JQAVH jqavh, float f10, long j10, long j11, long j12, String str, Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        int i14;
        float f11;
        int i15;
        int i16;
        long j13;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        androidx.compose.ui.JQAVH jqavh3;
        float fAXYSYCVY;
        long j14;
        long j15;
        final long j16;
        String str2;
        Function0<Unit> function1;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final FjjWA4N fjjWA4N;
        int i28;
        boolean z10;
        Object objSgXstV2;
        QwG7ExJ qwG7ExJJAM6dcNA;
        boolean z11;
        boolean zMTWLV;
        Object objSgXstV3;
        Object obj;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final long j17;
        final long j18;
        final long j19;
        final Function0<Unit> function2;
        final androidx.compose.ui.JQAVH jqavh4;
        final String str3;
        final float f12;
        Object objSgXstV4;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1190205979);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i29 = i12 & 2;
        if (i29 == 0) {
            if ((i11 & 48) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 != 0) {
                if ((i11 & 384) == 0) {
                    f11 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i15 = 256;
                    } else {
                        i15 = 128;
                    }
                    i13 |= i15;
                }
                i16 = i12 & 8;
                if (i16 != 0) {
                    if ((i11 & 3072) == 0) {
                        j13 = j10;
                        if (sFMiYaMK94T.bsO5Vo(j13)) {
                            i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i13 |= i17;
                    }
                    i18 = i12 & 16;
                    if (i18 != 0) {
                        if ((i11 & 24576) == 0) {
                            if (sFMiYaMK94T.bsO5Vo(j11)) {
                                i19 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                            } else {
                                i19 = 8192;
                            }
                            i13 |= i19;
                        }
                        i20 = i12 & 32;
                        if (i20 != 0) {
                            i21 = i13 | 196608;
                        } else {
                            i21 = i13;
                            if ((i11 & 196608) == 0) {
                                if (sFMiYaMK94T.bsO5Vo(j12)) {
                                    i22 = 131072;
                                } else {
                                    i22 = 65536;
                                }
                                i21 |= i22;
                            }
                        }
                        i23 = i12 & 64;
                        if (i23 != 0) {
                            i21 |= 1572864;
                        } else if ((i11 & 1572864) == 0) {
                            if (sFMiYaMK94T.mTWLV(str)) {
                                i24 = 1048576;
                            } else {
                                i24 = 524288;
                            }
                            i21 |= i24;
                        }
                        i25 = i12 & 128;
                        i26 = 12582912;
                        if (i25 == 0) {
                            i21 |= i26;
                        } else if ((i11 & 12582912) == 0) {
                            if (sFMiYaMK94T.aNB31q(function0)) {
                                i26 = 8388608;
                            } else {
                                i26 = 4194304;
                            }
                            i21 |= i26;
                        }
                        i27 = i21;
                        if ((i27 & 4793491) == 4793490 || !sFMiYaMK94T.aXYSYCVY()) {
                            if (i29 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i14 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if (i16 != 0) {
                                j14 = DefaultBonusTextColor;
                            } else {
                                j14 = j13;
                            }
                            if (i18 != 0) {
                                j15 = DefaultBonusGlowColor;
                            } else {
                                j15 = j11;
                            }
                            if (i20 != 0) {
                                j16 = DefaultBonusTextShadowColor;
                            } else {
                                j16 = j12;
                            }
                            if (i23 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (i25 != 0) {
                                sFMiYaMK94T.rJCQt16(-207670618);
                                objSgXstV4 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV4);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV4;
                            } else {
                                function1 = function0;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                            }
                            sFMiYaMK94T.rJCQt16(-207669598);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                            if (objSgXstV == mY3jR.eszJ2B0a()) {
                                objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            fjjWA4N = (FjjWA4N) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-207667912);
                            i28 = i27 & 14;
                            if (i28 == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (z10 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            final int iIntValue = ((Number) objSgXstV2).intValue();
                            sFMiYaMK94T.uYRSwDm();
                            qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                            Integer numValueOf = Integer.valueOf(i10);
                            sFMiYaMK94T.rJCQt16(-207662734);
                            if (i28 == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            final long j20 = j14;
                            if (!zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                                obj = null;
                                objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                obj = null;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            CWlPQz9u.dUI84(numValueOf, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                            final String str4 = str2;
                            final long j21 = j15;
                            androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                            final float f13 = fAXYSYCVY;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i30 & 6) == 0) {
                                        i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                    }
                                    if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                        sFMiYa3.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                                    }
                                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f13, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f13 : BoxWithConstraints.ivfTYNl();
                                    BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str4, sFMiYa3, 0);
                                    BonusDaysTextKt.m2064Halo3JVO9M(j21, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                                    BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j20, j16, sFMiYa3, 0);
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                }
                            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                            sFMiYa2 = sFMiYaMK94T;
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            j17 = j21;
                            j18 = j20;
                            j19 = j16;
                            function2 = function1;
                            jqavh4 = jqavh5;
                            str3 = str4;
                            f12 = f13;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            jqavh4 = jqavh2;
                            f12 = f11;
                            j18 = j13;
                            sFMiYa2 = sFMiYaMK94T;
                            j17 = j11;
                            j19 = j12;
                            str3 = str;
                            function2 = function0;
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 24576;
                    i20 = i12 & 32;
                    if (i20 != 0) {
                        i21 = i13 | 196608;
                    } else {
                        i21 = i13;
                        if ((i11 & 196608) == 0) {
                            if (sFMiYaMK94T.bsO5Vo(j12)) {
                                i22 = 131072;
                            } else {
                                i22 = 65536;
                            }
                            i21 |= i22;
                        }
                    }
                    i23 = i12 & 64;
                    if (i23 != 0) {
                        i21 |= 1572864;
                    } else if ((i11 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(str)) {
                            i24 = 1048576;
                        } else {
                            i24 = 524288;
                        }
                        i21 |= i24;
                    }
                    i25 = i12 & 128;
                    i26 = 12582912;
                    if (i25 == 0) {
                        i21 |= i26;
                    } else if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function0)) {
                            i26 = 8388608;
                        } else {
                            i26 = 4194304;
                        }
                        i21 |= i26;
                    }
                    i27 = i21;
                    if ((i27 & 4793491) == 4793490) {
                        if (i29 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if (i16 != 0) {
                            j14 = DefaultBonusTextColor;
                        } else {
                            j14 = j13;
                        }
                        if (i18 != 0) {
                            j15 = DefaultBonusGlowColor;
                        } else {
                            j15 = j11;
                        }
                        if (i20 != 0) {
                            j16 = DefaultBonusTextShadowColor;
                        } else {
                            j16 = j12;
                        }
                        if (i23 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i25 != 0) {
                            sFMiYaMK94T.rJCQt16(-207670618);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV4;
                        } else {
                            function1 = function0;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                        }
                        sFMiYaMK94T.rJCQt16(-207669598);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-207667912);
                        i28 = i27 & 14;
                        if (i28 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        final int iIntValue2 = ((Number) objSgXstV2).intValue();
                        sFMiYaMK94T.uYRSwDm();
                        qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                        Integer numValueOf2 = Integer.valueOf(i10);
                        sFMiYaMK94T.rJCQt16(-207662734);
                        if (i28 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        final long j22 = j14;
                        if (zMTWLV) {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(numValueOf2, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                        final String str5 = str2;
                        final long j23 = j15;
                        androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                        final float f14 = fAXYSYCVY;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i30 & 6) == 0) {
                                    i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f14, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f14 : BoxWithConstraints.ivfTYNl();
                                BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str5, sFMiYa3, 0);
                                BonusDaysTextKt.m2064Halo3JVO9M(j23, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                                BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue2, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j22, j16, sFMiYa3, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j17 = j23;
                        j18 = j22;
                        j19 = j16;
                        function2 = function1;
                        jqavh4 = jqavh6;
                        str3 = str5;
                        f12 = f14;
                    } else {
                        if (i29 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if (i16 != 0) {
                            j14 = DefaultBonusTextColor;
                        } else {
                            j14 = j13;
                        }
                        if (i18 != 0) {
                            j15 = DefaultBonusGlowColor;
                        } else {
                            j15 = j11;
                        }
                        if (i20 != 0) {
                            j16 = DefaultBonusTextShadowColor;
                        } else {
                            j16 = j12;
                        }
                        if (i23 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i25 != 0) {
                            sFMiYaMK94T.rJCQt16(-207670618);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV4;
                        } else {
                            function1 = function0;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                        }
                        sFMiYaMK94T.rJCQt16(-207669598);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-207667912);
                        i28 = i27 & 14;
                        if (i28 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        final int iIntValue3 = ((Number) objSgXstV2).intValue();
                        sFMiYaMK94T.uYRSwDm();
                        qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                        Integer numValueOf3 = Integer.valueOf(i10);
                        sFMiYaMK94T.rJCQt16(-207662734);
                        if (i28 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        final long j24 = j14;
                        if (zMTWLV) {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(numValueOf3, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                        final String str6 = str2;
                        final long j25 = j15;
                        androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                        final float f15 = fAXYSYCVY;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i30 & 6) == 0) {
                                    i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f15, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f15 : BoxWithConstraints.ivfTYNl();
                                BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str6, sFMiYa3, 0);
                                BonusDaysTextKt.m2064Halo3JVO9M(j25, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                                BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue3, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j24, j16, sFMiYa3, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j17 = j25;
                        j18 = j24;
                        j19 = j16;
                        function2 = function1;
                        jqavh4 = jqavh7;
                        str3 = str6;
                        f12 = f15;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i13 |= 3072;
                j13 = j10;
                i18 = i12 & 16;
                if (i18 != 0) {
                    if ((i11 & 24576) == 0) {
                        if (sFMiYaMK94T.bsO5Vo(j11)) {
                            i19 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i19 = 8192;
                        }
                        i13 |= i19;
                    }
                    i20 = i12 & 32;
                    if (i20 != 0) {
                        i21 = i13 | 196608;
                    } else {
                        i21 = i13;
                        if ((i11 & 196608) == 0) {
                            if (sFMiYaMK94T.bsO5Vo(j12)) {
                                i22 = 131072;
                            } else {
                                i22 = 65536;
                            }
                            i21 |= i22;
                        }
                    }
                    i23 = i12 & 64;
                    if (i23 != 0) {
                        i21 |= 1572864;
                    } else if ((i11 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(str)) {
                            i24 = 1048576;
                        } else {
                            i24 = 524288;
                        }
                        i21 |= i24;
                    }
                    i25 = i12 & 128;
                    i26 = 12582912;
                    if (i25 == 0) {
                        i21 |= i26;
                    } else if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function0)) {
                            i26 = 8388608;
                        } else {
                            i26 = 4194304;
                        }
                        i21 |= i26;
                    }
                    i27 = i21;
                    if ((i27 & 4793491) == 4793490) {
                        if (i29 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if (i16 != 0) {
                            j14 = DefaultBonusTextColor;
                        } else {
                            j14 = j13;
                        }
                        if (i18 != 0) {
                            j15 = DefaultBonusGlowColor;
                        } else {
                            j15 = j11;
                        }
                        if (i20 != 0) {
                            j16 = DefaultBonusTextShadowColor;
                        } else {
                            j16 = j12;
                        }
                        if (i23 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i25 != 0) {
                            sFMiYaMK94T.rJCQt16(-207670618);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV4;
                        } else {
                            function1 = function0;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                        }
                        sFMiYaMK94T.rJCQt16(-207669598);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-207667912);
                        i28 = i27 & 14;
                        if (i28 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        final int iIntValue4 = ((Number) objSgXstV2).intValue();
                        sFMiYaMK94T.uYRSwDm();
                        qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                        Integer numValueOf4 = Integer.valueOf(i10);
                        sFMiYaMK94T.rJCQt16(-207662734);
                        if (i28 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        final long j26 = j14;
                        if (zMTWLV) {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(numValueOf4, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                        final String str7 = str2;
                        final long j27 = j15;
                        androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                        final float f16 = fAXYSYCVY;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i30 & 6) == 0) {
                                    i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f16, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f16 : BoxWithConstraints.ivfTYNl();
                                BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str7, sFMiYa3, 0);
                                BonusDaysTextKt.m2064Halo3JVO9M(j27, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                                BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue4, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j26, j16, sFMiYa3, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j17 = j27;
                        j18 = j26;
                        j19 = j16;
                        function2 = function1;
                        jqavh4 = jqavh8;
                        str3 = str7;
                        f12 = f16;
                    } else {
                        if (i29 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if (i16 != 0) {
                            j14 = DefaultBonusTextColor;
                        } else {
                            j14 = j13;
                        }
                        if (i18 != 0) {
                            j15 = DefaultBonusGlowColor;
                        } else {
                            j15 = j11;
                        }
                        if (i20 != 0) {
                            j16 = DefaultBonusTextShadowColor;
                        } else {
                            j16 = j12;
                        }
                        if (i23 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i25 != 0) {
                            sFMiYaMK94T.rJCQt16(-207670618);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV4;
                        } else {
                            function1 = function0;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                        }
                        sFMiYaMK94T.rJCQt16(-207669598);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-207667912);
                        i28 = i27 & 14;
                        if (i28 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        final int iIntValue5 = ((Number) objSgXstV2).intValue();
                        sFMiYaMK94T.uYRSwDm();
                        qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                        Integer numValueOf5 = Integer.valueOf(i10);
                        sFMiYaMK94T.rJCQt16(-207662734);
                        if (i28 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        final long j28 = j14;
                        if (zMTWLV) {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(numValueOf5, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                        final String str8 = str2;
                        final long j29 = j15;
                        androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                        final float f17 = fAXYSYCVY;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i30 & 6) == 0) {
                                    i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f17, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f17 : BoxWithConstraints.ivfTYNl();
                                BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str8, sFMiYa3, 0);
                                BonusDaysTextKt.m2064Halo3JVO9M(j29, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                                BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue5, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j28, j16, sFMiYa3, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j17 = j29;
                        j18 = j28;
                        j19 = j16;
                        function2 = function1;
                        jqavh4 = jqavh9;
                        str3 = str8;
                        f12 = f17;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i13 |= 24576;
                i20 = i12 & 32;
                if (i20 != 0) {
                    i21 = i13 | 196608;
                } else {
                    i21 = i13;
                    if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.bsO5Vo(j12)) {
                            i22 = 131072;
                        } else {
                            i22 = 65536;
                        }
                        i21 |= i22;
                    }
                }
                i23 = i12 & 64;
                if (i23 != 0) {
                    i21 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i24 = 1048576;
                    } else {
                        i24 = 524288;
                    }
                    i21 |= i24;
                }
                i25 = i12 & 128;
                i26 = 12582912;
                if (i25 == 0) {
                    i21 |= i26;
                } else if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i26 = 8388608;
                    } else {
                        i26 = 4194304;
                    }
                    i21 |= i26;
                }
                i27 = i21;
                if ((i27 & 4793491) == 4793490) {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue6 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf6 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j210 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf6, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str9 = str2;
                    final long j211 = j15;
                    androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                    final float f18 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f18, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f18 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str9, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j211, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue6, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j210, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j211;
                    j18 = j210;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh10;
                    str3 = str9;
                    f12 = f18;
                } else {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue7 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf7 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j212 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf7, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str10 = str2;
                    final long j213 = j15;
                    androidx.compose.ui.JQAVH jqavh11 = jqavh3;
                    final float f19 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f19, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f19 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str10, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j213, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue7, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j212, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j213;
                    j18 = j212;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh11;
                    str3 = str10;
                    f12 = f19;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i13 |= 384;
            f11 = f10;
            i16 = i12 & 8;
            if (i16 != 0) {
                if ((i11 & 3072) == 0) {
                    j13 = j10;
                    if (sFMiYaMK94T.bsO5Vo(j13)) {
                        i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i17;
                }
                i18 = i12 & 16;
                if (i18 != 0) {
                    if ((i11 & 24576) == 0) {
                        if (sFMiYaMK94T.bsO5Vo(j11)) {
                            i19 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i19 = 8192;
                        }
                        i13 |= i19;
                    }
                    i20 = i12 & 32;
                    if (i20 != 0) {
                        i21 = i13 | 196608;
                    } else {
                        i21 = i13;
                        if ((i11 & 196608) == 0) {
                            if (sFMiYaMK94T.bsO5Vo(j12)) {
                                i22 = 131072;
                            } else {
                                i22 = 65536;
                            }
                            i21 |= i22;
                        }
                    }
                    i23 = i12 & 64;
                    if (i23 != 0) {
                        i21 |= 1572864;
                    } else if ((i11 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(str)) {
                            i24 = 1048576;
                        } else {
                            i24 = 524288;
                        }
                        i21 |= i24;
                    }
                    i25 = i12 & 128;
                    i26 = 12582912;
                    if (i25 == 0) {
                        i21 |= i26;
                    } else if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function0)) {
                            i26 = 8388608;
                        } else {
                            i26 = 4194304;
                        }
                        i21 |= i26;
                    }
                    i27 = i21;
                    if ((i27 & 4793491) == 4793490) {
                        if (i29 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if (i16 != 0) {
                            j14 = DefaultBonusTextColor;
                        } else {
                            j14 = j13;
                        }
                        if (i18 != 0) {
                            j15 = DefaultBonusGlowColor;
                        } else {
                            j15 = j11;
                        }
                        if (i20 != 0) {
                            j16 = DefaultBonusTextShadowColor;
                        } else {
                            j16 = j12;
                        }
                        if (i23 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i25 != 0) {
                            sFMiYaMK94T.rJCQt16(-207670618);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV4;
                        } else {
                            function1 = function0;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                        }
                        sFMiYaMK94T.rJCQt16(-207669598);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-207667912);
                        i28 = i27 & 14;
                        if (i28 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        final int iIntValue8 = ((Number) objSgXstV2).intValue();
                        sFMiYaMK94T.uYRSwDm();
                        qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                        Integer numValueOf8 = Integer.valueOf(i10);
                        sFMiYaMK94T.rJCQt16(-207662734);
                        if (i28 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        final long j214 = j14;
                        if (zMTWLV) {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(numValueOf8, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                        final String str11 = str2;
                        final long j215 = j15;
                        androidx.compose.ui.JQAVH jqavh12 = jqavh3;
                        final float f110 = fAXYSYCVY;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i30 & 6) == 0) {
                                    i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f110, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f110 : BoxWithConstraints.ivfTYNl();
                                BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str11, sFMiYa3, 0);
                                BonusDaysTextKt.m2064Halo3JVO9M(j215, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                                BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue8, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j214, j16, sFMiYa3, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j17 = j215;
                        j18 = j214;
                        j19 = j16;
                        function2 = function1;
                        jqavh4 = jqavh12;
                        str3 = str11;
                        f12 = f110;
                    } else {
                        if (i29 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if (i16 != 0) {
                            j14 = DefaultBonusTextColor;
                        } else {
                            j14 = j13;
                        }
                        if (i18 != 0) {
                            j15 = DefaultBonusGlowColor;
                        } else {
                            j15 = j11;
                        }
                        if (i20 != 0) {
                            j16 = DefaultBonusTextShadowColor;
                        } else {
                            j16 = j12;
                        }
                        if (i23 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i25 != 0) {
                            sFMiYaMK94T.rJCQt16(-207670618);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV4;
                        } else {
                            function1 = function0;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                        }
                        sFMiYaMK94T.rJCQt16(-207669598);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-207667912);
                        i28 = i27 & 14;
                        if (i28 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        final int iIntValue9 = ((Number) objSgXstV2).intValue();
                        sFMiYaMK94T.uYRSwDm();
                        qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                        Integer numValueOf9 = Integer.valueOf(i10);
                        sFMiYaMK94T.rJCQt16(-207662734);
                        if (i28 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        final long j216 = j14;
                        if (zMTWLV) {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(numValueOf9, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                        final String str12 = str2;
                        final long j217 = j15;
                        androidx.compose.ui.JQAVH jqavh13 = jqavh3;
                        final float f111 = fAXYSYCVY;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i30 & 6) == 0) {
                                    i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f111, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f111 : BoxWithConstraints.ivfTYNl();
                                BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str12, sFMiYa3, 0);
                                BonusDaysTextKt.m2064Halo3JVO9M(j217, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                                BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue9, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j216, j16, sFMiYa3, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j17 = j217;
                        j18 = j216;
                        j19 = j16;
                        function2 = function1;
                        jqavh4 = jqavh13;
                        str3 = str12;
                        f12 = f111;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i13 |= 24576;
                i20 = i12 & 32;
                if (i20 != 0) {
                    i21 = i13 | 196608;
                } else {
                    i21 = i13;
                    if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.bsO5Vo(j12)) {
                            i22 = 131072;
                        } else {
                            i22 = 65536;
                        }
                        i21 |= i22;
                    }
                }
                i23 = i12 & 64;
                if (i23 != 0) {
                    i21 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i24 = 1048576;
                    } else {
                        i24 = 524288;
                    }
                    i21 |= i24;
                }
                i25 = i12 & 128;
                i26 = 12582912;
                if (i25 == 0) {
                    i21 |= i26;
                } else if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i26 = 8388608;
                    } else {
                        i26 = 4194304;
                    }
                    i21 |= i26;
                }
                i27 = i21;
                if ((i27 & 4793491) == 4793490) {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue10 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf10 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j218 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf10, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str13 = str2;
                    final long j219 = j15;
                    androidx.compose.ui.JQAVH jqavh14 = jqavh3;
                    final float f112 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f112, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f112 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str13, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j219, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue10, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j218, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j219;
                    j18 = j218;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh14;
                    str3 = str13;
                    f12 = f112;
                } else {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue11 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf11 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j2110 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf11, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str14 = str2;
                    final long j2111 = j15;
                    androidx.compose.ui.JQAVH jqavh15 = jqavh3;
                    final float f113 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f113, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f113 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str14, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j2111, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue11, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j2110, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j2111;
                    j18 = j2110;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh15;
                    str3 = str14;
                    f12 = f113;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i13 |= 3072;
            j13 = j10;
            i18 = i12 & 16;
            if (i18 != 0) {
                if ((i11 & 24576) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j11)) {
                        i19 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i19 = 8192;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 32;
                if (i20 != 0) {
                    i21 = i13 | 196608;
                } else {
                    i21 = i13;
                    if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.bsO5Vo(j12)) {
                            i22 = 131072;
                        } else {
                            i22 = 65536;
                        }
                        i21 |= i22;
                    }
                }
                i23 = i12 & 64;
                if (i23 != 0) {
                    i21 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i24 = 1048576;
                    } else {
                        i24 = 524288;
                    }
                    i21 |= i24;
                }
                i25 = i12 & 128;
                i26 = 12582912;
                if (i25 == 0) {
                    i21 |= i26;
                } else if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i26 = 8388608;
                    } else {
                        i26 = 4194304;
                    }
                    i21 |= i26;
                }
                i27 = i21;
                if ((i27 & 4793491) == 4793490) {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue12 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf12 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j2112 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf12, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str15 = str2;
                    final long j2113 = j15;
                    androidx.compose.ui.JQAVH jqavh16 = jqavh3;
                    final float f114 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f114, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f114 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str15, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j2113, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue12, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j2112, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j2113;
                    j18 = j2112;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh16;
                    str3 = str15;
                    f12 = f114;
                } else {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue13 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf13 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j2114 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf13, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str16 = str2;
                    final long j2115 = j15;
                    androidx.compose.ui.JQAVH jqavh17 = jqavh3;
                    final float f115 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f115, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f115 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str16, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j2115, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue13, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j2114, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j2115;
                    j18 = j2114;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh17;
                    str3 = str16;
                    f12 = f115;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i13 |= 24576;
            i20 = i12 & 32;
            if (i20 != 0) {
                i21 = i13 | 196608;
            } else {
                i21 = i13;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j12)) {
                        i22 = 131072;
                    } else {
                        i22 = 65536;
                    }
                    i21 |= i22;
                }
            }
            i23 = i12 & 64;
            if (i23 != 0) {
                i21 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(str)) {
                    i24 = 1048576;
                } else {
                    i24 = 524288;
                }
                i21 |= i24;
            }
            i25 = i12 & 128;
            i26 = 12582912;
            if (i25 == 0) {
                i21 |= i26;
            } else if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i26 = 8388608;
                } else {
                    i26 = 4194304;
                }
                i21 |= i26;
            }
            i27 = i21;
            if ((i27 & 4793491) == 4793490) {
                if (i29 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if (i16 != 0) {
                    j14 = DefaultBonusTextColor;
                } else {
                    j14 = j13;
                }
                if (i18 != 0) {
                    j15 = DefaultBonusGlowColor;
                } else {
                    j15 = j11;
                }
                if (i20 != 0) {
                    j16 = DefaultBonusTextShadowColor;
                } else {
                    j16 = j12;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    sFMiYaMK94T.rJCQt16(-207670618);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV4;
                } else {
                    function1 = function0;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                }
                sFMiYaMK94T.rJCQt16(-207669598);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-207667912);
                i28 = i27 & 14;
                if (i28 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                final int iIntValue14 = ((Number) objSgXstV2).intValue();
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                Integer numValueOf14 = Integer.valueOf(i10);
                sFMiYaMK94T.rJCQt16(-207662734);
                if (i28 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                final long j2116 = j14;
                if (zMTWLV) {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(numValueOf14, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                final String str17 = str2;
                final long j2117 = j15;
                androidx.compose.ui.JQAVH jqavh18 = jqavh3;
                final float f116 = fAXYSYCVY;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i30 & 6) == 0) {
                            i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f116, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f116 : BoxWithConstraints.ivfTYNl();
                        BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str17, sFMiYa3, 0);
                        BonusDaysTextKt.m2064Halo3JVO9M(j2117, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                        BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue14, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j2116, j16, sFMiYa3, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j17 = j2117;
                j18 = j2116;
                j19 = j16;
                function2 = function1;
                jqavh4 = jqavh18;
                str3 = str17;
                f12 = f116;
            } else {
                if (i29 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if (i16 != 0) {
                    j14 = DefaultBonusTextColor;
                } else {
                    j14 = j13;
                }
                if (i18 != 0) {
                    j15 = DefaultBonusGlowColor;
                } else {
                    j15 = j11;
                }
                if (i20 != 0) {
                    j16 = DefaultBonusTextShadowColor;
                } else {
                    j16 = j12;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    sFMiYaMK94T.rJCQt16(-207670618);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV4;
                } else {
                    function1 = function0;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                }
                sFMiYaMK94T.rJCQt16(-207669598);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-207667912);
                i28 = i27 & 14;
                if (i28 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                final int iIntValue15 = ((Number) objSgXstV2).intValue();
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                Integer numValueOf15 = Integer.valueOf(i10);
                sFMiYaMK94T.rJCQt16(-207662734);
                if (i28 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                final long j2118 = j14;
                if (zMTWLV) {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(numValueOf15, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                final String str18 = str2;
                final long j2119 = j15;
                androidx.compose.ui.JQAVH jqavh19 = jqavh3;
                final float f117 = fAXYSYCVY;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i30 & 6) == 0) {
                            i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f117, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f117 : BoxWithConstraints.ivfTYNl();
                        BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str18, sFMiYa3, 0);
                        BonusDaysTextKt.m2064Halo3JVO9M(j2119, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                        BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue15, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j2118, j16, sFMiYa3, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j17 = j2119;
                j18 = j2118;
                j19 = j16;
                function2 = function1;
                jqavh4 = jqavh19;
                str3 = str18;
                f12 = f117;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i13 |= 48;
        jqavh2 = jqavh;
        i14 = i12 & 4;
        if (i14 != 0) {
            if ((i11 & 384) == 0) {
                f11 = f10;
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i15 = 256;
                } else {
                    i15 = 128;
                }
                i13 |= i15;
            }
            i16 = i12 & 8;
            if (i16 != 0) {
                if ((i11 & 3072) == 0) {
                    j13 = j10;
                    if (sFMiYaMK94T.bsO5Vo(j13)) {
                        i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i17;
                }
                i18 = i12 & 16;
                if (i18 != 0) {
                    if ((i11 & 24576) == 0) {
                        if (sFMiYaMK94T.bsO5Vo(j11)) {
                            i19 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i19 = 8192;
                        }
                        i13 |= i19;
                    }
                    i20 = i12 & 32;
                    if (i20 != 0) {
                        i21 = i13 | 196608;
                    } else {
                        i21 = i13;
                        if ((i11 & 196608) == 0) {
                            if (sFMiYaMK94T.bsO5Vo(j12)) {
                                i22 = 131072;
                            } else {
                                i22 = 65536;
                            }
                            i21 |= i22;
                        }
                    }
                    i23 = i12 & 64;
                    if (i23 != 0) {
                        i21 |= 1572864;
                    } else if ((i11 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(str)) {
                            i24 = 1048576;
                        } else {
                            i24 = 524288;
                        }
                        i21 |= i24;
                    }
                    i25 = i12 & 128;
                    i26 = 12582912;
                    if (i25 == 0) {
                        i21 |= i26;
                    } else if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function0)) {
                            i26 = 8388608;
                        } else {
                            i26 = 4194304;
                        }
                        i21 |= i26;
                    }
                    i27 = i21;
                    if ((i27 & 4793491) == 4793490) {
                        if (i29 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if (i16 != 0) {
                            j14 = DefaultBonusTextColor;
                        } else {
                            j14 = j13;
                        }
                        if (i18 != 0) {
                            j15 = DefaultBonusGlowColor;
                        } else {
                            j15 = j11;
                        }
                        if (i20 != 0) {
                            j16 = DefaultBonusTextShadowColor;
                        } else {
                            j16 = j12;
                        }
                        if (i23 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i25 != 0) {
                            sFMiYaMK94T.rJCQt16(-207670618);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV4;
                        } else {
                            function1 = function0;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                        }
                        sFMiYaMK94T.rJCQt16(-207669598);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-207667912);
                        i28 = i27 & 14;
                        if (i28 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        final int iIntValue16 = ((Number) objSgXstV2).intValue();
                        sFMiYaMK94T.uYRSwDm();
                        qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                        Integer numValueOf16 = Integer.valueOf(i10);
                        sFMiYaMK94T.rJCQt16(-207662734);
                        if (i28 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        final long j21110 = j14;
                        if (zMTWLV) {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(numValueOf16, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                        final String str19 = str2;
                        final long j21111 = j15;
                        androidx.compose.ui.JQAVH jqavh110 = jqavh3;
                        final float f118 = fAXYSYCVY;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i30 & 6) == 0) {
                                    i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f118, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f118 : BoxWithConstraints.ivfTYNl();
                                BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str19, sFMiYa3, 0);
                                BonusDaysTextKt.m2064Halo3JVO9M(j21111, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                                BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue16, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j21110, j16, sFMiYa3, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j17 = j21111;
                        j18 = j21110;
                        j19 = j16;
                        function2 = function1;
                        jqavh4 = jqavh110;
                        str3 = str19;
                        f12 = f118;
                    } else {
                        if (i29 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i14 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if (i16 != 0) {
                            j14 = DefaultBonusTextColor;
                        } else {
                            j14 = j13;
                        }
                        if (i18 != 0) {
                            j15 = DefaultBonusGlowColor;
                        } else {
                            j15 = j11;
                        }
                        if (i20 != 0) {
                            j16 = DefaultBonusTextShadowColor;
                        } else {
                            j16 = j12;
                        }
                        if (i23 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i25 != 0) {
                            sFMiYaMK94T.rJCQt16(-207670618);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV4;
                        } else {
                            function1 = function0;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                        }
                        sFMiYaMK94T.rJCQt16(-207669598);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-207667912);
                        i28 = i27 & 14;
                        if (i28 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        final int iIntValue17 = ((Number) objSgXstV2).intValue();
                        sFMiYaMK94T.uYRSwDm();
                        qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                        Integer numValueOf17 = Integer.valueOf(i10);
                        sFMiYaMK94T.rJCQt16(-207662734);
                        if (i28 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        final long j21112 = j14;
                        if (zMTWLV) {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            obj = null;
                            objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(numValueOf17, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                        final String str110 = str2;
                        final long j21113 = j15;
                        androidx.compose.ui.JQAVH jqavh111 = jqavh3;
                        final float f119 = fAXYSYCVY;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i30 & 6) == 0) {
                                    i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f119, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f119 : BoxWithConstraints.ivfTYNl();
                                BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str110, sFMiYa3, 0);
                                BonusDaysTextKt.m2064Halo3JVO9M(j21113, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                                BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue17, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j21112, j16, sFMiYa3, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j17 = j21113;
                        j18 = j21112;
                        j19 = j16;
                        function2 = function1;
                        jqavh4 = jqavh111;
                        str3 = str110;
                        f12 = f119;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i13 |= 24576;
                i20 = i12 & 32;
                if (i20 != 0) {
                    i21 = i13 | 196608;
                } else {
                    i21 = i13;
                    if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.bsO5Vo(j12)) {
                            i22 = 131072;
                        } else {
                            i22 = 65536;
                        }
                        i21 |= i22;
                    }
                }
                i23 = i12 & 64;
                if (i23 != 0) {
                    i21 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i24 = 1048576;
                    } else {
                        i24 = 524288;
                    }
                    i21 |= i24;
                }
                i25 = i12 & 128;
                i26 = 12582912;
                if (i25 == 0) {
                    i21 |= i26;
                } else if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i26 = 8388608;
                    } else {
                        i26 = 4194304;
                    }
                    i21 |= i26;
                }
                i27 = i21;
                if ((i27 & 4793491) == 4793490) {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue18 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf18 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j21114 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf18, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str111 = str2;
                    final long j21115 = j15;
                    androidx.compose.ui.JQAVH jqavh112 = jqavh3;
                    final float f1110 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f1110, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f1110 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str111, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j21115, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue18, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j21114, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j21115;
                    j18 = j21114;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh112;
                    str3 = str111;
                    f12 = f1110;
                } else {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue19 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf19 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j21116 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf19, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str112 = str2;
                    final long j21117 = j15;
                    androidx.compose.ui.JQAVH jqavh113 = jqavh3;
                    final float f1111 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f1111, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f1111 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str112, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j21117, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue19, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j21116, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j21117;
                    j18 = j21116;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh113;
                    str3 = str112;
                    f12 = f1111;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i13 |= 3072;
            j13 = j10;
            i18 = i12 & 16;
            if (i18 != 0) {
                if ((i11 & 24576) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j11)) {
                        i19 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i19 = 8192;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 32;
                if (i20 != 0) {
                    i21 = i13 | 196608;
                } else {
                    i21 = i13;
                    if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.bsO5Vo(j12)) {
                            i22 = 131072;
                        } else {
                            i22 = 65536;
                        }
                        i21 |= i22;
                    }
                }
                i23 = i12 & 64;
                if (i23 != 0) {
                    i21 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i24 = 1048576;
                    } else {
                        i24 = 524288;
                    }
                    i21 |= i24;
                }
                i25 = i12 & 128;
                i26 = 12582912;
                if (i25 == 0) {
                    i21 |= i26;
                } else if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i26 = 8388608;
                    } else {
                        i26 = 4194304;
                    }
                    i21 |= i26;
                }
                i27 = i21;
                if ((i27 & 4793491) == 4793490) {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue110 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf110 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j21118 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf110, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str113 = str2;
                    final long j21119 = j15;
                    androidx.compose.ui.JQAVH jqavh114 = jqavh3;
                    final float f1112 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f1112, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f1112 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str113, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j21119, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue110, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j21118, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j21119;
                    j18 = j21118;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh114;
                    str3 = str113;
                    f12 = f1112;
                } else {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue111 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf111 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j211110 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf111, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str114 = str2;
                    final long j211111 = j15;
                    androidx.compose.ui.JQAVH jqavh115 = jqavh3;
                    final float f1113 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f1113, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f1113 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str114, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j211111, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue111, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j211110, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j211111;
                    j18 = j211110;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh115;
                    str3 = str114;
                    f12 = f1113;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i13 |= 24576;
            i20 = i12 & 32;
            if (i20 != 0) {
                i21 = i13 | 196608;
            } else {
                i21 = i13;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j12)) {
                        i22 = 131072;
                    } else {
                        i22 = 65536;
                    }
                    i21 |= i22;
                }
            }
            i23 = i12 & 64;
            if (i23 != 0) {
                i21 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(str)) {
                    i24 = 1048576;
                } else {
                    i24 = 524288;
                }
                i21 |= i24;
            }
            i25 = i12 & 128;
            i26 = 12582912;
            if (i25 == 0) {
                i21 |= i26;
            } else if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i26 = 8388608;
                } else {
                    i26 = 4194304;
                }
                i21 |= i26;
            }
            i27 = i21;
            if ((i27 & 4793491) == 4793490) {
                if (i29 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if (i16 != 0) {
                    j14 = DefaultBonusTextColor;
                } else {
                    j14 = j13;
                }
                if (i18 != 0) {
                    j15 = DefaultBonusGlowColor;
                } else {
                    j15 = j11;
                }
                if (i20 != 0) {
                    j16 = DefaultBonusTextShadowColor;
                } else {
                    j16 = j12;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    sFMiYaMK94T.rJCQt16(-207670618);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV4;
                } else {
                    function1 = function0;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                }
                sFMiYaMK94T.rJCQt16(-207669598);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-207667912);
                i28 = i27 & 14;
                if (i28 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                final int iIntValue112 = ((Number) objSgXstV2).intValue();
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                Integer numValueOf112 = Integer.valueOf(i10);
                sFMiYaMK94T.rJCQt16(-207662734);
                if (i28 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                final long j211112 = j14;
                if (zMTWLV) {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(numValueOf112, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                final String str115 = str2;
                final long j211113 = j15;
                androidx.compose.ui.JQAVH jqavh116 = jqavh3;
                final float f1114 = fAXYSYCVY;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i30 & 6) == 0) {
                            i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f1114, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f1114 : BoxWithConstraints.ivfTYNl();
                        BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str115, sFMiYa3, 0);
                        BonusDaysTextKt.m2064Halo3JVO9M(j211113, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                        BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue112, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j211112, j16, sFMiYa3, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j17 = j211113;
                j18 = j211112;
                j19 = j16;
                function2 = function1;
                jqavh4 = jqavh116;
                str3 = str115;
                f12 = f1114;
            } else {
                if (i29 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if (i16 != 0) {
                    j14 = DefaultBonusTextColor;
                } else {
                    j14 = j13;
                }
                if (i18 != 0) {
                    j15 = DefaultBonusGlowColor;
                } else {
                    j15 = j11;
                }
                if (i20 != 0) {
                    j16 = DefaultBonusTextShadowColor;
                } else {
                    j16 = j12;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    sFMiYaMK94T.rJCQt16(-207670618);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV4;
                } else {
                    function1 = function0;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                }
                sFMiYaMK94T.rJCQt16(-207669598);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-207667912);
                i28 = i27 & 14;
                if (i28 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                final int iIntValue113 = ((Number) objSgXstV2).intValue();
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                Integer numValueOf113 = Integer.valueOf(i10);
                sFMiYaMK94T.rJCQt16(-207662734);
                if (i28 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                final long j211114 = j14;
                if (zMTWLV) {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(numValueOf113, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                final String str116 = str2;
                final long j211115 = j15;
                androidx.compose.ui.JQAVH jqavh117 = jqavh3;
                final float f1115 = fAXYSYCVY;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i30 & 6) == 0) {
                            i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f1115, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f1115 : BoxWithConstraints.ivfTYNl();
                        BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str116, sFMiYa3, 0);
                        BonusDaysTextKt.m2064Halo3JVO9M(j211115, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                        BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue113, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j211114, j16, sFMiYa3, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j17 = j211115;
                j18 = j211114;
                j19 = j16;
                function2 = function1;
                jqavh4 = jqavh117;
                str3 = str116;
                f12 = f1115;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i13 |= 384;
        f11 = f10;
        i16 = i12 & 8;
        if (i16 != 0) {
            if ((i11 & 3072) == 0) {
                j13 = j10;
                if (sFMiYaMK94T.bsO5Vo(j13)) {
                    i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i17;
            }
            i18 = i12 & 16;
            if (i18 != 0) {
                if ((i11 & 24576) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j11)) {
                        i19 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i19 = 8192;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 32;
                if (i20 != 0) {
                    i21 = i13 | 196608;
                } else {
                    i21 = i13;
                    if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.bsO5Vo(j12)) {
                            i22 = 131072;
                        } else {
                            i22 = 65536;
                        }
                        i21 |= i22;
                    }
                }
                i23 = i12 & 64;
                if (i23 != 0) {
                    i21 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i24 = 1048576;
                    } else {
                        i24 = 524288;
                    }
                    i21 |= i24;
                }
                i25 = i12 & 128;
                i26 = 12582912;
                if (i25 == 0) {
                    i21 |= i26;
                } else if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i26 = 8388608;
                    } else {
                        i26 = 4194304;
                    }
                    i21 |= i26;
                }
                i27 = i21;
                if ((i27 & 4793491) == 4793490) {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue114 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf114 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j211116 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf114, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str117 = str2;
                    final long j211117 = j15;
                    androidx.compose.ui.JQAVH jqavh118 = jqavh3;
                    final float f1116 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f1116, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f1116 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str117, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j211117, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue114, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j211116, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j211117;
                    j18 = j211116;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh118;
                    str3 = str117;
                    f12 = f1116;
                } else {
                    if (i29 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if (i16 != 0) {
                        j14 = DefaultBonusTextColor;
                    } else {
                        j14 = j13;
                    }
                    if (i18 != 0) {
                        j15 = DefaultBonusGlowColor;
                    } else {
                        j15 = j11;
                    }
                    if (i20 != 0) {
                        j16 = DefaultBonusTextShadowColor;
                    } else {
                        j16 = j12;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        sFMiYaMK94T.rJCQt16(-207670618);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV4;
                    } else {
                        function1 = function0;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                    }
                    sFMiYaMK94T.rJCQt16(-207669598);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-207667912);
                    i28 = i27 & 14;
                    if (i28 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    final int iIntValue115 = ((Number) objSgXstV2).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                    Integer numValueOf115 = Integer.valueOf(i10);
                    sFMiYaMK94T.rJCQt16(-207662734);
                    if (i28 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    final long j211118 = j14;
                    if (zMTWLV) {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(numValueOf115, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                    final String str118 = str2;
                    final long j211119 = j15;
                    androidx.compose.ui.JQAVH jqavh119 = jqavh3;
                    final float f1117 = fAXYSYCVY;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i30 & 6) == 0) {
                                i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f1117, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f1117 : BoxWithConstraints.ivfTYNl();
                            BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str118, sFMiYa3, 0);
                            BonusDaysTextKt.m2064Halo3JVO9M(j211119, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                            BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue115, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j211118, j16, sFMiYa3, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j17 = j211119;
                    j18 = j211118;
                    j19 = j16;
                    function2 = function1;
                    jqavh4 = jqavh119;
                    str3 = str118;
                    f12 = f1117;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i13 |= 24576;
            i20 = i12 & 32;
            if (i20 != 0) {
                i21 = i13 | 196608;
            } else {
                i21 = i13;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j12)) {
                        i22 = 131072;
                    } else {
                        i22 = 65536;
                    }
                    i21 |= i22;
                }
            }
            i23 = i12 & 64;
            if (i23 != 0) {
                i21 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(str)) {
                    i24 = 1048576;
                } else {
                    i24 = 524288;
                }
                i21 |= i24;
            }
            i25 = i12 & 128;
            i26 = 12582912;
            if (i25 == 0) {
                i21 |= i26;
            } else if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i26 = 8388608;
                } else {
                    i26 = 4194304;
                }
                i21 |= i26;
            }
            i27 = i21;
            if ((i27 & 4793491) == 4793490) {
                if (i29 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if (i16 != 0) {
                    j14 = DefaultBonusTextColor;
                } else {
                    j14 = j13;
                }
                if (i18 != 0) {
                    j15 = DefaultBonusGlowColor;
                } else {
                    j15 = j11;
                }
                if (i20 != 0) {
                    j16 = DefaultBonusTextShadowColor;
                } else {
                    j16 = j12;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    sFMiYaMK94T.rJCQt16(-207670618);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV4;
                } else {
                    function1 = function0;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                }
                sFMiYaMK94T.rJCQt16(-207669598);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-207667912);
                i28 = i27 & 14;
                if (i28 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                final int iIntValue116 = ((Number) objSgXstV2).intValue();
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                Integer numValueOf116 = Integer.valueOf(i10);
                sFMiYaMK94T.rJCQt16(-207662734);
                if (i28 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                final long j2111110 = j14;
                if (zMTWLV) {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(numValueOf116, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                final String str119 = str2;
                final long j2111111 = j15;
                androidx.compose.ui.JQAVH jqavh1110 = jqavh3;
                final float f1118 = fAXYSYCVY;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i30 & 6) == 0) {
                            i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f1118, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f1118 : BoxWithConstraints.ivfTYNl();
                        BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str119, sFMiYa3, 0);
                        BonusDaysTextKt.m2064Halo3JVO9M(j2111111, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                        BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue116, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j2111110, j16, sFMiYa3, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j17 = j2111111;
                j18 = j2111110;
                j19 = j16;
                function2 = function1;
                jqavh4 = jqavh1110;
                str3 = str119;
                f12 = f1118;
            } else {
                if (i29 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if (i16 != 0) {
                    j14 = DefaultBonusTextColor;
                } else {
                    j14 = j13;
                }
                if (i18 != 0) {
                    j15 = DefaultBonusGlowColor;
                } else {
                    j15 = j11;
                }
                if (i20 != 0) {
                    j16 = DefaultBonusTextShadowColor;
                } else {
                    j16 = j12;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    sFMiYaMK94T.rJCQt16(-207670618);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV4;
                } else {
                    function1 = function0;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                }
                sFMiYaMK94T.rJCQt16(-207669598);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-207667912);
                i28 = i27 & 14;
                if (i28 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                final int iIntValue117 = ((Number) objSgXstV2).intValue();
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                Integer numValueOf117 = Integer.valueOf(i10);
                sFMiYaMK94T.rJCQt16(-207662734);
                if (i28 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                final long j2111112 = j14;
                if (zMTWLV) {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(numValueOf117, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                final String str1110 = str2;
                final long j2111113 = j15;
                androidx.compose.ui.JQAVH jqavh1111 = jqavh3;
                final float f1119 = fAXYSYCVY;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i30 & 6) == 0) {
                            i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f1119, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f1119 : BoxWithConstraints.ivfTYNl();
                        BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str1110, sFMiYa3, 0);
                        BonusDaysTextKt.m2064Halo3JVO9M(j2111113, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                        BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue117, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j2111112, j16, sFMiYa3, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j17 = j2111113;
                j18 = j2111112;
                j19 = j16;
                function2 = function1;
                jqavh4 = jqavh1111;
                str3 = str1110;
                f12 = f1119;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i13 |= 3072;
        j13 = j10;
        i18 = i12 & 16;
        if (i18 != 0) {
            if ((i11 & 24576) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j11)) {
                    i19 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i19 = 8192;
                }
                i13 |= i19;
            }
            i20 = i12 & 32;
            if (i20 != 0) {
                i21 = i13 | 196608;
            } else {
                i21 = i13;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j12)) {
                        i22 = 131072;
                    } else {
                        i22 = 65536;
                    }
                    i21 |= i22;
                }
            }
            i23 = i12 & 64;
            if (i23 != 0) {
                i21 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(str)) {
                    i24 = 1048576;
                } else {
                    i24 = 524288;
                }
                i21 |= i24;
            }
            i25 = i12 & 128;
            i26 = 12582912;
            if (i25 == 0) {
                i21 |= i26;
            } else if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i26 = 8388608;
                } else {
                    i26 = 4194304;
                }
                i21 |= i26;
            }
            i27 = i21;
            if ((i27 & 4793491) == 4793490) {
                if (i29 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if (i16 != 0) {
                    j14 = DefaultBonusTextColor;
                } else {
                    j14 = j13;
                }
                if (i18 != 0) {
                    j15 = DefaultBonusGlowColor;
                } else {
                    j15 = j11;
                }
                if (i20 != 0) {
                    j16 = DefaultBonusTextShadowColor;
                } else {
                    j16 = j12;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    sFMiYaMK94T.rJCQt16(-207670618);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV4;
                } else {
                    function1 = function0;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                }
                sFMiYaMK94T.rJCQt16(-207669598);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-207667912);
                i28 = i27 & 14;
                if (i28 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                final int iIntValue118 = ((Number) objSgXstV2).intValue();
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                Integer numValueOf118 = Integer.valueOf(i10);
                sFMiYaMK94T.rJCQt16(-207662734);
                if (i28 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                final long j2111114 = j14;
                if (zMTWLV) {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(numValueOf118, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                final String str1111 = str2;
                final long j2111115 = j15;
                androidx.compose.ui.JQAVH jqavh1112 = jqavh3;
                final float f11110 = fAXYSYCVY;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i30 & 6) == 0) {
                            i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11110, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11110 : BoxWithConstraints.ivfTYNl();
                        BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str1111, sFMiYa3, 0);
                        BonusDaysTextKt.m2064Halo3JVO9M(j2111115, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                        BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue118, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j2111114, j16, sFMiYa3, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j17 = j2111115;
                j18 = j2111114;
                j19 = j16;
                function2 = function1;
                jqavh4 = jqavh1112;
                str3 = str1111;
                f12 = f11110;
            } else {
                if (i29 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if (i16 != 0) {
                    j14 = DefaultBonusTextColor;
                } else {
                    j14 = j13;
                }
                if (i18 != 0) {
                    j15 = DefaultBonusGlowColor;
                } else {
                    j15 = j11;
                }
                if (i20 != 0) {
                    j16 = DefaultBonusTextShadowColor;
                } else {
                    j16 = j12;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    sFMiYaMK94T.rJCQt16(-207670618);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV4;
                } else {
                    function1 = function0;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
                }
                sFMiYaMK94T.rJCQt16(-207669598);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-207667912);
                i28 = i27 & 14;
                if (i28 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                final int iIntValue119 = ((Number) objSgXstV2).intValue();
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
                Integer numValueOf119 = Integer.valueOf(i10);
                sFMiYaMK94T.rJCQt16(-207662734);
                if (i28 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                final long j2111116 = j14;
                if (zMTWLV) {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    obj = null;
                    objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(numValueOf119, (Function2) objSgXstV3, sFMiYaMK94T, i28);
                final String str1112 = str2;
                final long j2111117 = j15;
                androidx.compose.ui.JQAVH jqavh1113 = jqavh3;
                final float f11111 = fAXYSYCVY;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i30 & 6) == 0) {
                            i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11111, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11111 : BoxWithConstraints.ivfTYNl();
                        BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str1112, sFMiYa3, 0);
                        BonusDaysTextKt.m2064Halo3JVO9M(j2111117, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                        BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue119, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j2111116, j16, sFMiYa3, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j17 = j2111117;
                j18 = j2111116;
                j19 = j16;
                function2 = function1;
                jqavh4 = jqavh1113;
                str3 = str1112;
                f12 = f11111;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i13 |= 24576;
        i20 = i12 & 32;
        if (i20 != 0) {
            i21 = i13 | 196608;
        } else {
            i21 = i13;
            if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j12)) {
                    i22 = 131072;
                } else {
                    i22 = 65536;
                }
                i21 |= i22;
            }
        }
        i23 = i12 & 64;
        if (i23 != 0) {
            i21 |= 1572864;
        } else if ((i11 & 1572864) == 0) {
            if (sFMiYaMK94T.mTWLV(str)) {
                i24 = 1048576;
            } else {
                i24 = 524288;
            }
            i21 |= i24;
        }
        i25 = i12 & 128;
        i26 = 12582912;
        if (i25 == 0) {
            i21 |= i26;
        } else if ((i11 & 12582912) == 0) {
            if (sFMiYaMK94T.aNB31q(function0)) {
                i26 = 8388608;
            } else {
                i26 = 4194304;
            }
            i21 |= i26;
        }
        i27 = i21;
        if ((i27 & 4793491) == 4793490) {
            if (i29 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
            } else {
                fAXYSYCVY = f11;
            }
            if (i16 != 0) {
                j14 = DefaultBonusTextColor;
            } else {
                j14 = j13;
            }
            if (i18 != 0) {
                j15 = DefaultBonusGlowColor;
            } else {
                j15 = j11;
            }
            if (i20 != 0) {
                j16 = DefaultBonusTextShadowColor;
            } else {
                j16 = j12;
            }
            if (i23 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (i25 != 0) {
                sFMiYaMK94T.rJCQt16(-207670618);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                function1 = (Function0) objSgXstV4;
            } else {
                function1 = function0;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
            }
            sFMiYaMK94T.rJCQt16(-207669598);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-207667912);
            i28 = i27 & 14;
            if (i28 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            final int iIntValue1110 = ((Number) objSgXstV2).intValue();
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
            Integer numValueOf1110 = Integer.valueOf(i10);
            sFMiYaMK94T.rJCQt16(-207662734);
            if (i28 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            final long j2111118 = j14;
            if (zMTWLV) {
                obj = null;
                objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                obj = null;
                objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(numValueOf1110, (Function2) objSgXstV3, sFMiYaMK94T, i28);
            final String str1113 = str2;
            final long j2111119 = j15;
            androidx.compose.ui.JQAVH jqavh1114 = jqavh3;
            final float f11112 = fAXYSYCVY;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i30 & 6) == 0) {
                        i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                    }
                    if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                    }
                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11112, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11112 : BoxWithConstraints.ivfTYNl();
                    BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str1113, sFMiYa3, 0);
                    BonusDaysTextKt.m2064Halo3JVO9M(j2111119, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                    BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue1110, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j2111118, j16, sFMiYa3, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
            sFMiYa2 = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j17 = j2111119;
            j18 = j2111118;
            j19 = j16;
            function2 = function1;
            jqavh4 = jqavh1114;
            str3 = str1113;
            f12 = f11112;
        } else {
            if (i29 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
            } else {
                fAXYSYCVY = f11;
            }
            if (i16 != 0) {
                j14 = DefaultBonusTextColor;
            } else {
                j14 = j13;
            }
            if (i18 != 0) {
                j15 = DefaultBonusGlowColor;
            } else {
                j15 = j11;
            }
            if (i20 != 0) {
                j16 = DefaultBonusTextShadowColor;
            } else {
                j16 = j12;
            }
            if (i23 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (i25 != 0) {
                sFMiYaMK94T.rJCQt16(-207670618);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.customviews.bonusextension.W7Cnq5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                function1 = (Function0) objSgXstV4;
            } else {
                function1 = function0;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1190205979, i27, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText (BonusDaysText.kt:189)");
            }
            sFMiYaMK94T.rJCQt16(-207669598);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(1, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-207667912);
            i28 = i27 & 14;
            if (i28 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = Integer.valueOf(bonusRollAnimMs(i10));
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            final int iIntValue1111 = ((Number) objSgXstV2).intValue();
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYaMK94T, (i27 >> 21) & 14);
            Integer numValueOf1111 = Integer.valueOf(i10);
            sFMiYaMK94T.rJCQt16(-207662734);
            if (i28 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            zMTWLV = z11 | sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            final long j21111110 = j14;
            if (zMTWLV) {
                obj = null;
                objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                obj = null;
                objSgXstV3 = new BonusDaysTextKt$BonusDaysText$2$1(i10, qwG7ExJJAM6dcNA, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(numValueOf1111, (Function2) objSgXstV3, sFMiYaMK94T, i28);
            final String str1114 = str2;
            final long j21111111 = j15;
            androidx.compose.ui.JQAVH jqavh1115 = jqavh3;
            final float f11113 = fAXYSYCVY;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, HALO_GRADIENT_STOP_CENTER, 1, obj), androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-81774587, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusDaysText$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i30) {
                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i30 & 6) == 0) {
                        i30 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                    }
                    if ((i30 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-81774587, i30, -1, "net.one97.storefront.view.customviews.bonusextension.BonusDaysText.<anonymous> (BonusDaysText.kt:214)");
                    }
                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11113, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11113 : BoxWithConstraints.ivfTYNl();
                    BonusRowMetrics bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ = BonusDaysTextKt.m2070rememberBonusRowMetricsrAjV9yQ(i10, fIvfTYNl, str1114, sFMiYa3, 0);
                    BonusDaysTextKt.m2064Halo3JVO9M(j21111111, BonusDaysTextKt.m2069haloEllipseRxFractionMdfbLM(bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.m2084getTotalIntrinsicWidthD9Ej5fM(), fIvfTYNl, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ.getNeedsEllipsis()), sFMiYa3, 0, 0);
                    BonusDaysTextKt.m2063BonusRowZkgLGzA(BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$4(fjjWA4N), iIntValue1111, bonusRowMetricsM2070rememberBonusRowMetricsrAjV9yQ, j21111110, j16, sFMiYa3, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
            sFMiYa2 = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j17 = j21111111;
            j18 = j21111110;
            j19 = j16;
            function2 = function1;
            jqavh4 = jqavh1115;
            str3 = str1114;
            f12 = f11113;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.GU39Hcg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return BonusDaysTextKt.BonusDaysText_hdjwHa0$lambda$8(i10, jqavh4, f12, j18, j17, j19, str3, function2, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BonusDaysText_hdjwHa0$lambda$4(FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BonusDaysText_hdjwHa0$lambda$5(FjjWA4N fjjWA4N, int i10) {
        fjjWA4N.setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BonusDaysText_hdjwHa0$lambda$8(int i10, androidx.compose.ui.JQAVH jqavh, float f10, long j10, long j11, long j12, String str, Function0 function0, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        m2062BonusDaysTexthdjwHa0(i10, jqavh, f10, j10, j11, j12, str, function0, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: BonusRow-ZkgLGzA, reason: not valid java name */
    public static final void m2063BonusRowZkgLGzA(final int i10, final int i11, final BonusRowMetrics bonusRowMetrics, final long j10, final long j11, androidx.compose.runtime.SFMiYa sFMiYa, final int i12) {
        int i13;
        BonusRowMetrics bonusRowMetrics2;
        long j12;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int i14;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1949313339);
        if ((i12 & 6) == 0) {
            i13 = (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i11) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            bonusRowMetrics2 = bonusRowMetrics;
            i13 |= sFMiYaMK94T.mTWLV(bonusRowMetrics2) ? 256 : 128;
        } else {
            bonusRowMetrics2 = bonusRowMetrics;
        }
        if ((i12 & 3072) == 0) {
            i13 |= sFMiYaMK94T.bsO5Vo(j10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 24576) == 0) {
            j12 = j11;
            i13 |= sFMiYaMK94T.bsO5Vo(j12) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            j12 = j11;
        }
        if ((i13 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1949313339, i13, -1, "net.one97.storefront.view.customviews.bonusextension.BonusRow (BonusDaysText.kt:424)");
            }
            final ZTkvew3 zTkvew3 = new ZTkvew3(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, new IY86dI(j12, fu36n3.GU39Hcg.eszJ2B0a(HALO_GRADIENT_STOP_CENTER, HALO_GRADIENT_STOP_CENTER), ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl())).wsnPLH(BONUS_TEXT_SHADOW_BLUR_DP), null), null, 0, 0, 0L, null, null, null, 0, 0, null, 16769023, null);
            String prefix = bonusRowMetrics2.getPrefix();
            String suffix = bonusRowMetrics2.getSuffix();
            Pair<String, String> formatParts = bonusRowMetrics2.getFormatParts();
            float fM2082getDigitSlotWidthD9Ej5fM = bonusRowMetrics2.m2082getDigitSlotWidthD9Ej5fM();
            float fM2083getMaxWidthD9Ej5fM = bonusRowMetrics2.m2083getMaxWidthD9Ej5fM();
            boolean needsEllipsis = bonusRowMetrics2.getNeedsEllipsis();
            sFMiYaMK94T.rJCQt16(2058122776);
            if (needsEllipsis) {
                HTDmd.aXYSYCVY(buildBonusDaysLine(prefix, i10, suffix, formatParts == null), Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fM2083getMaxWidthD9Ej5fM), j10, SFComposeFlexKt.getNonScaledSp(35, sFMiYaMK94T, 6), null, ZKBAd.vo5p9AUA.uYRSwDm(), TypeKt.getInterFontBold(), BONUS_TEXT_LETTER_SPACING_SP, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew3, sFMiYaMK94T, ((i13 >> 3) & 896) | 14352384, 3504, 50960);
                sFMiYaMK94T.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.MY3jR
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BonusDaysTextKt.BonusRow_ZkgLGzA$lambda$21(i10, i11, bonusRowMetrics, j10, j11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhGA0EO = Wg91SLQ.gA0EO(Wg91SLQ.eImdmIyv(mY3jR2, HALO_GRADIENT_STOP_CENTER, fM2083getMaxWidthD9Ej5fM, 1, null), null, false, 3, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR3.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhGA0EO);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(35, sFMiYaMK94T, 6);
            androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
            ZKBAd.MY3jR mY3jR5 = ZKBAd.vo5p9AUA;
            ZKBAd zKBAdUYRSwDm = mY3jR5.uYRSwDm();
            int i15 = i13;
            long j13 = BONUS_TEXT_LETTER_SPACING_SP;
            int i16 = ((i15 >> 3) & 896) | 14352384;
            HTDmd.aXYSYCVY(prefix, null, j10, nonScaledSp, null, zKBAdUYRSwDm, interFontBold, j13, null, null, 0L, 0, false, 0, 0, null, zTkvew3, sFMiYaMK94T, i16, 0, 65298);
            sFMiYaMK94T.rJCQt16(-881831202);
            if (formatParts == null) {
                mY3jR = mY3jR2;
                i14 = 6;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, BONUS_TEXT_GAP_DP), sFMiYaMK94T, 6);
            } else {
                mY3jR = mY3jR2;
                i14 = 6;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhSMxPLer = Wg91SLQ.sMxPLer(mY3jR, fM2082getDigitSlotWidthD9Ej5fM);
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.ivfTYNl(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhSMxPLer);
            Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, HALO_GRADIENT_STOP_CENTER, 1, null);
            Integer numValueOf = Integer.valueOf(i10);
            sFMiYaMK94T.rJCQt16(1404058397);
            boolean z10 = (i15 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.storefront.view.customviews.bonusextension.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BonusDaysTextKt.BonusRow_ZkgLGzA$lambda$29$lambda$28$lambda$27$lambda$26(i11, (androidx.compose.animation.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.AAnYcst.aXYSYCVY(numValueOf, jqavhOZ7qYn, (Function1) objSgXstV, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-270813295, true, new Function4<androidx.compose.animation.LNd998w, Integer, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusDaysTextKt$BonusRow$2$1$2
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, Integer num, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num2) {
                    invoke(lNd998w, num.intValue(), sFMiYa3, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, int i17, androidx.compose.runtime.SFMiYa sFMiYa3, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-270813295, i18, -1, "net.one97.storefront.view.customviews.bonusextension.BonusRow.<anonymous>.<anonymous>.<anonymous> (BonusDaysText.kt:516)");
                    }
                    String strValueOf = String.valueOf(i17);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                    long nonScaledSp2 = SFComposeFlexKt.getNonScaledSp(35, sFMiYa3, 6);
                    androidx.compose.ui.text.font.VI3TfJlk interFontBold2 = TypeKt.getInterFontBold();
                    HTDmd.aXYSYCVY(strValueOf, jqavhOZ7qYn2, j10, nonScaledSp2, null, ZKBAd.vo5p9AUA.uYRSwDm(), interFontBold2, BonusDaysTextKt.BONUS_TEXT_LETTER_SPACING_SP, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, zTkvew3, sFMiYa3, 14352432, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 52496);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, (i15 & 14) | 1572912, 56);
            sFMiYaMK94T.dUI84();
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(suffix, null, j10, SFComposeFlexKt.getNonScaledSp(35, sFMiYaMK94T, i14), null, mY3jR5.uYRSwDm(), TypeKt.getInterFontBold(), j13, null, null, 0L, 0, false, 0, 0, null, zTkvew3, sFMiYa2, i16, 0, 65298);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BonusDaysTextKt.BonusRow_ZkgLGzA$lambda$30(i10, i11, bonusRowMetrics, j10, j11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BonusRow_ZkgLGzA$lambda$21(int i10, int i11, BonusRowMetrics bonusRowMetrics, long j10, long j11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        m2063BonusRowZkgLGzA(i10, i11, bonusRowMetrics, j10, j11, sFMiYa, FOuNY.eszJ2B0a(i12 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.NUIvmoc BonusRow_ZkgLGzA$lambda$29$lambda$28$lambda$27$lambda$26(int i10, androidx.compose.animation.XbU7b AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i10, 1);
        boolean z10 = iCoerceAtLeast >= 65;
        ItX6BnZf itX6BnZfZDWsfFRp = z10 ? androidx.compose.animation.core.ZKBAd.zDWsfFRp() : androidx.compose.animation.core.ZKBAd.ivfTYNl();
        return z10 ? androidx.compose.animation.AAnYcst.ivfTYNl(Jg4Z0Io9.gA0EO(androidx.compose.animation.core.JQAVH.uYRSwDm(iCoerceAtLeast, 0, itX6BnZfZDWsfFRp, 2, null), new Function1() { // from class: net.one97.storefront.view.customviews.bonusextension.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(BonusDaysTextKt.BonusRow_ZkgLGzA$lambda$29$lambda$28$lambda$27$lambda$26$lambda$22(((Integer) obj).intValue()));
            }
        }).eLbhX59K(Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(iCoerceAtLeast, 0, null, 6, null), HALO_GRADIENT_STOP_CENTER, 2, null)), Jg4Z0Io9.d3penA(androidx.compose.animation.core.JQAVH.uYRSwDm(iCoerceAtLeast, 0, itX6BnZfZDWsfFRp, 2, null), new Function1() { // from class: net.one97.storefront.view.customviews.bonusextension.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(BonusDaysTextKt.BonusRow_ZkgLGzA$lambda$29$lambda$28$lambda$27$lambda$26$lambda$23(((Integer) obj).intValue()));
            }
        }).eLbhX59K(Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(iCoerceAtLeast, 0, null, 6, null), HALO_GRADIENT_STOP_CENTER, 2, null))) : androidx.compose.animation.AAnYcst.ivfTYNl(Jg4Z0Io9.gA0EO(androidx.compose.animation.core.JQAVH.uYRSwDm(iCoerceAtLeast, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), new Function1() { // from class: net.one97.storefront.view.customviews.bonusextension.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(BonusDaysTextKt.BonusRow_ZkgLGzA$lambda$29$lambda$28$lambda$27$lambda$26$lambda$24(((Integer) obj).intValue()));
            }
        }), Jg4Z0Io9.d3penA(androidx.compose.animation.core.JQAVH.uYRSwDm(iCoerceAtLeast, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), new Function1() { // from class: net.one97.storefront.view.customviews.bonusextension.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(BonusDaysTextKt.BonusRow_ZkgLGzA$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(((Integer) obj).intValue()));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BonusRow_ZkgLGzA$lambda$29$lambda$28$lambda$27$lambda$26$lambda$23(int i10) {
        return -i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BonusRow_ZkgLGzA$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(int i10) {
        return -i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BonusRow_ZkgLGzA$lambda$30(int i10, int i11, BonusRowMetrics bonusRowMetrics, long j10, long j11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        m2063BonusRowZkgLGzA(i10, i11, bonusRowMetrics, j10, j11, sFMiYa, FOuNY.eszJ2B0a(i12 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Halo-3J-VO9M, reason: not valid java name */
    public static final void m2064Halo3JVO9M(final long j10, final float f10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-841875395);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.bsO5Vo(j10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.oyaOvpOs(f10) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                f10 = HALO_ELLIPSE_RX_FRAC;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-841875395, i12, -1, "net.one97.storefront.view.customviews.bonusextension.Halo (BonusDaysText.kt:384)");
            }
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.ui.draw.AAnYcst.aXYSYCVY(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, HALO_GRADIENT_STOP_CENTER, 1, null), HALO_HEIGHT_DP), HALO_BLUR_DP, androidx.compose.ui.draw.RFQ3AA8.aXYSYCVY.aXYSYCVY());
            sFMiYaMK94T.rJCQt16(-1267638214);
            boolean z10 = ((i12 & 112) == 32) | ((i12 & 14) == 4);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.storefront.view.customviews.bonusextension.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BonusDaysTextKt.Halo_3J_VO9M$lambda$18$lambda$17(f10, j10, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.draw.Lx1jI.aXYSYCVY(jqavhAXYSYCVY, (Function1) objSgXstV), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        final float f11 = f10;
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.XbU7b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BonusDaysTextKt.Halo_3J_VO9M$lambda$19(j10, f11, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Halo_3J_VO9M$lambda$18$lambda$17(float f10, long j10, androidx.compose.ui.graphics.drawscope.XbU7b drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()) / 2.0f;
        float fDUI84 = fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()) / 2.0f;
        float fRjljd6i2 = fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()) * f10;
        float fWsnPLH = drawBehind.wsnPLH(HALO_ELLIPSE_RY_DP);
        androidx.compose.ui.graphics.BcXKTU bcXKTUQLLw0g = androidx.compose.ui.graphics.BcXKTU.MY3jR.qLLw0g(androidx.compose.ui.graphics.BcXKTU.Companion, new Pair[]{TuplesKt.to(Float.valueOf(HALO_GRADIENT_STOP_CENTER), ANa7XE.rjljd6i(ANa7XE.uTIfLNK0(j10, 1.0f, HALO_GRADIENT_STOP_CENTER, HALO_GRADIENT_STOP_CENTER, HALO_GRADIENT_STOP_CENTER, 14, null))), TuplesKt.to(Float.valueOf(1.0f), ANa7XE.rjljd6i(ANa7XE.uTIfLNK0(j10, HALO_GRADIENT_ALPHA_EDGE, HALO_GRADIENT_STOP_CENTER, HALO_GRADIENT_STOP_CENTER, HALO_GRADIENT_STOP_CENTER, 14, null)))}, fu36n3.GU39Hcg.eszJ2B0a(fRjljd6i, fDUI84), Math.max(fRjljd6i2, fWsnPLH), 0, 8, null);
        long jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(fRjljd6i - fRjljd6i2, fDUI84 - fWsnPLH);
        float f11 = 2;
        androidx.compose.ui.graphics.drawscope.XbU7b.fIz14cTt(drawBehind, bcXKTUQLLw0g, jEszJ2B0a, fu36n3.SFMiYa.eszJ2B0a(fRjljd6i2 * f11, fWsnPLH * f11), HALO_FILL_ALPHA, null, null, 0, 112, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Halo_3J_VO9M$lambda$19(long j10, float f10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        m2064Halo3JVO9M(j10, f10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final int bonusRollAnimMs(int i10) {
        Long l10 = (Long) CollectionsKt.minOrNull((Iterable) bonusRollStepDelaysMs(i10));
        if (l10 != null) {
            return RangesKt.coerceAtLeast((int) l10.longValue(), 1);
        }
        return 0;
    }

    public static final long bonusRollDurationMs(int i10) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i10 - 1, 0);
        if (iCoerceAtLeast == 0) {
            return 0L;
        }
        return Math.min(1000L, ((long) iCoerceAtLeast) * BONUS_ROLL_STEP_CAP_MS);
    }

    public static final List<Long> bonusRollStepDelaysMs(int i10) {
        int i11 = 0;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i10 - 1, 0);
        if (iCoerceAtLeast == 0) {
            return CollectionsKt.emptyList();
        }
        long jBonusRollDurationMs = bonusRollDurationMs(i10);
        long j10 = iCoerceAtLeast;
        long j11 = jBonusRollDurationMs / j10;
        int i12 = (int) (jBonusRollDurationMs % j10);
        ArrayList arrayList = new ArrayList(iCoerceAtLeast);
        while (i11 < iCoerceAtLeast) {
            arrayList.add(Long.valueOf((i11 < i12 ? 1L : 0L) + j11));
            i11++;
        }
        return arrayList;
    }

    private static final String buildBonusDaysLine(String str, int i10, String str2, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        if (z10) {
            sb2.append(' ');
        }
        sb2.append(i10);
        sb2.append(str2);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: haloEllipseRxFraction-Md-fbLM, reason: not valid java name */
    public static final float m2069haloEllipseRxFractionMdfbLM(float f10, float f11, boolean z10) {
        if (fxz8mb.GU39Hcg.zPJpxWz(f11, fxz8mb.GU39Hcg.qLLw0g(0)) > 0 && !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY())) {
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(f11 * HALO_ELLIPSE_RX_FRAC) * 2.0f);
            if (z10 || fxz8mb.GU39Hcg.zPJpxWz(f10, fQLLw0g) > 0) {
                if (z10) {
                    return 0.5f;
                }
                return RangesKt.coerceIn((f10 / f11) / 2.0f, HALO_ELLIPSE_RX_FRAC, 0.5f);
            }
        }
        return HALO_ELLIPSE_RX_FRAC;
    }

    private static final float measureWidestRollDigitWidth(int i10, androidx.compose.ui.text.CWlPQz9u cWlPQz9u, fxz8mb.LNd998w lNd998w, ZTkvew3 zTkvew3) {
        Iterator<Integer> it2 = new IntRange(1, RangesKt.coerceAtLeast(i10, 1)).iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        IntIterator intIterator = (IntIterator) it2;
        int iDUI84 = fxz8mb.NUIvmoc.dUI84(androidx.compose.ui.text.CWlPQz9u.aXYSYCVY(cWlPQz9u, String.valueOf(intIterator.nextInt()), zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo());
        while (it2.hasNext()) {
            int iDUI85 = fxz8mb.NUIvmoc.dUI84(androidx.compose.ui.text.CWlPQz9u.aXYSYCVY(cWlPQz9u, String.valueOf(intIterator.nextInt()), zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo());
            if (iDUI84 < iDUI85) {
                iDUI84 = iDUI85;
            }
        }
        return fxz8mb.GU39Hcg.qLLw0g(lNd998w.n84TFkA9(iDUI84) + DIGIT_SLOT_EXTRA_PADDING_DP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: rememberBonusRowMetrics-rAjV9yQ, reason: not valid java name */
    public static final BonusRowMetrics m2070rememberBonusRowMetricsrAjV9yQ(int i10, float f10, String str, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        String first;
        String second;
        String str2;
        sFMiYa.rJCQt16(1598079645);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1598079645, i11, -1, "net.one97.storefront.view.customviews.bonusextension.rememberBonusRowMetrics (BonusDaysText.kt:307)");
        }
        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(CuakH3s9.ivfTYNl());
        androidx.compose.ui.text.CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa, 0, 1);
        ZTkvew3 zTkvew3 = new ZTkvew3(0L, SFComposeFlexKt.getNonScaledSp(35, sFMiYa, 6), ZKBAd.vo5p9AUA.uYRSwDm(), null, null, TypeKt.getInterFontBold(), null, BONUS_TEXT_LETTER_SPACING_SP, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777049, null);
        Pair<String, String> pairSplitDaysFormat = splitDaysFormat(str);
        if (pairSplitDaysFormat == null || (first = pairSplitDaysFormat.getFirst()) == null) {
            first = "+";
        }
        if (pairSplitDaysFormat == null || (second = pairSplitDaysFormat.getSecond()) == null) {
            second = DEFAULT_DAYS_SUFFIX;
        }
        float fQLLw0g = pairSplitDaysFormat == null ? BONUS_TEXT_GAP_DP : fxz8mb.GU39Hcg.qLLw0g(0);
        sFMiYa.rJCQt16(-2038071986);
        boolean zMTWLV = ((((i11 & 14) ^ 6) > 4 && sFMiYa.n84TFkA9(i10)) || (i11 & 6) == 4) | sFMiYa.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa.mTWLV(lNd998w);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(measureWidestRollDigitWidth(i10, cWlPQz9uEszJ2B0a, lNd998w, zTkvew3));
            sFMiYa.z3luKc(objSgXstV);
        }
        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-2038063577);
        boolean zMTWLV2 = sFMiYa.mTWLV(first) | sFMiYa.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa.mTWLV(lNd998w);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            QLaNltKD qLaNltKDAXYSYCVY = androidx.compose.ui.text.CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, first, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null);
            zTkvew3 = zTkvew3;
            objSgXstV2 = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(qLaNltKDAXYSYCVY.nyeBEo())));
            sFMiYa.z3luKc(objSgXstV2);
        }
        float fRJCQt17 = ((fxz8mb.GU39Hcg) objSgXstV2).rJCQt16();
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-2038057369);
        boolean zMTWLV3 = sFMiYa.mTWLV(second) | sFMiYa.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa.mTWLV(lNd998w);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            ZTkvew3 zTkvew4 = zTkvew3;
            str2 = second;
            objSgXstV3 = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(androidx.compose.ui.text.CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str2, zTkvew4, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
            sFMiYa.z3luKc(objSgXstV3);
        } else {
            str2 = second;
        }
        float fRJCQt18 = ((fxz8mb.GU39Hcg) objSgXstV3).rJCQt16();
        sFMiYa.uYRSwDm();
        float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fRJCQt17 + fQLLw0g) + fRJCQt16) + fRJCQt18);
        BonusRowMetrics bonusRowMetrics = new BonusRowMetrics(first, str2, pairSplitDaysFormat, fRJCQt16, fQLLw0g2, !fxz8mb.GU39Hcg.uTIfLNK0(f10, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) && fxz8mb.GU39Hcg.zPJpxWz(fQLLw0g2, f10) > 0, f10, null);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return bonusRowMetrics;
    }

    private static final Pair<String, String> splitDaysFormat(String str) {
        int iIndexOf$default;
        if (str == null || StringsKt.isBlank(str) || (iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '@', 0, false, 6, (Object) null)) < 0) {
            return null;
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return TuplesKt.to(strSubstring, strSubstring2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BonusRow_ZkgLGzA$lambda$29$lambda$28$lambda$27$lambda$26$lambda$22(int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BonusRow_ZkgLGzA$lambda$29$lambda$28$lambda$27$lambda$26$lambda$24(int i10) {
        return i10;
    }
}
