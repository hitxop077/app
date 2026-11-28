package net.one97.storefront.view.customviews;

import android.content.Context;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.ZKBAd;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.constant.TimerDateFormat;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFDateUtils;
import net.one97.storefront.view.customviews.bonusextension.DayFlipController;
import net.one97.storefront.view.customviews.bonusextension.DayFlipPhase;
import net.one97.storefront.view.util.TimerUtils;
import net.one97.storefront.view.viewholder.SFComposeFlexKt;
import net.one97.storefront.view.viewholder.ui.theme.TypeKt;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\f\n\u0002\b%\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010'\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0017H\u0003¢\u0006\u0004\b%\u0010&Jm\u00103\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020)2\b\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b3\u00104JE\u00109\u001a\u00020\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u0006052\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u00108\u001a\u00020)H\u0007¢\u0006\u0004\b9\u0010:J;\u0010@\u001a\u00020\u00062\u0006\u0010<\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020\u00172\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u0006052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b>\u0010?J;\u0010F\u001a\u00020\u00062\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A2\u0006\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\bD\u0010EJ\r\u0010G\u001a\u00020\u0006¢\u0006\u0004\bG\u0010\u0003J\u0015\u0010I\u001a\u00020\u00062\u0006\u0010H\u001a\u00020)¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020;¢\u0006\u0004\bL\u0010MR\u0018\u0010(\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010NR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010NR\u0018\u00102\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010NR\u0018\u0010$\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010NR\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010OR\u0016\u0010,\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010NR\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010NR\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010PR+\u0010W\u001a\u00020)2\u0006\u0010Q\u001a\u00020)8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010JR+\u0010/\u001a\u00020)2\u0006\u0010Q\u001a\u00020)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bX\u0010S\u001a\u0004\b/\u0010U\"\u0004\bY\u0010JR\"\u0010Z\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010O\u001a\u0004\bZ\u0010U\"\u0004\b[\u0010JR$\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R+\u0010f\u001a\u00020-2\u0006\u0010Q\u001a\u00020-8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010S\u001a\u0004\bb\u0010c\"\u0004\bd\u0010e¨\u0006g²\u0006\u000e\u0010<\u001a\u00020;8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lnet/one97/storefront/view/customviews/TimerView;", "", "<init>", "()V", "", "secondDigits", "", "HandleSSComposeUI", "(Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "minuteDigits", "HandleMMSSComposeUI", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "hourDigits", "HandleHHMMSSComposeUI", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "dayDigits", "Lnet/one97/storefront/view/customviews/bonusextension/DayFlipController;", "dayFlipController", "HandleDDHHMMSSComposeUI", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/view/customviews/bonusextension/DayFlipController;Landroidx/compose/runtime/SFMiYa;II)V", "Separator", "(Landroidx/compose/runtime/SFMiYa;I)V", "format", "Landroidx/compose/ui/graphics/ANa7XE;", "labelTextColor", "Label-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/SFMiYa;I)V", "Label", "firstDigit", "secondDigit", "Digit", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/view/customviews/bonusextension/DayFlipController;Landroidx/compose/runtime/SFMiYa;II)V", "liveFirst", "liveSecond", "controller", "boxBgColor", "digitTextColor", "FlippingDayDigit-ZkgLGzA", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/view/customviews/bonusextension/DayFlipController;JJLandroidx/compose/runtime/SFMiYa;I)V", "FlippingDayDigit", "bgColor", "", "shouldShowLabel", "dateFormat", p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE, "", "bannerHeight", "isRunning", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "digitBoxBgColor", "dataBinding", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;IZLnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Function0;", "onClick", "onExpired", "holdAtZero", "TimerApp", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lnet/one97/storefront/view/customviews/bonusextension/DayFlipController;ZLandroidx/compose/runtime/SFMiYa;II)V", "", "timeInSeconds", "fallbackBgColor", "TimerDisplay-sW7UJKQ", "(JJLkotlin/jvm/functions/Function0;Lnet/one97/storefront/view/customviews/bonusextension/DayFlipController;Landroidx/compose/runtime/SFMiYa;II)V", "TimerDisplay", "", "", "digit", "DigitDisplay-cf5BqRc", "(Ljava/util/List;Ljava/lang/String;JLnet/one97/storefront/view/customviews/bonusextension/DayFlipController;Landroidx/compose/runtime/SFMiYa;II)V", "DigitDisplay", "stopRunning", p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, "startRunning", "(Z)V", "newExpiryMillis", "updateExpiryMillis", "(J)V", "Ljava/lang/String;", "Z", "I", "<set-?>", "isVisible$delegate", "Landroidx/compose/runtime/FjjWA4N;", "isVisible$storefront_release", "()Z", "setVisible$storefront_release", "isVisible", "isRunning$delegate", "setRunning", "isAttached", "setAttached", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "restartKey$delegate", "getRestartKey", "()I", "setRestartKey", "(I)V", "restartKey", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TimerView {
    public static final int $stable = 8;
    private int bannerHeight;
    private String bgColor;
    private CustomAction customAction;
    private String dateFormat;
    private String digitBoxBgColor;
    private String digitTextColor;
    private String expiryDate;
    private boolean isAttached;

    /* JADX INFO: renamed from: isRunning$delegate, reason: from kotlin metadata */
    private final FjjWA4N isRunning;

    /* JADX INFO: renamed from: isVisible$delegate, reason: from kotlin metadata */
    private final FjjWA4N isVisible;
    private String labelTextColor;

    /* JADX INFO: renamed from: restartKey$delegate, reason: from kotlin metadata */
    private final FjjWA4N restartKey;
    private boolean shouldShowLabel;

    public TimerView() {
        Boolean bool = Boolean.FALSE;
        this.isVisible = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.isRunning = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.restartKey = AWBQ0Hz.ivfTYNl(0, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:104:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:74:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0189  */
    /* JADX WARN: Code duplicated, block: B:78:0x018d  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x0203  */
    /* JADX WARN: Code duplicated, block: B:90:0x0207  */
    /* JADX WARN: Code duplicated, block: B:93:0x0226  */
    /* JADX WARN: Code duplicated, block: B:95:0x0234  */
    /* JADX WARN: Code duplicated, block: B:98:0x025d  */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x0091, please report this as an issue */
    private final void Digit(final String str, final String str2, DayFlipController dayFlipController, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        String str3;
        int i12;
        String str4;
        int i13;
        DayFlipController dayFlipController2;
        int i14;
        int i15;
        int i16;
        long jAXYSYCVY;
        final long jAXYSYCVY2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Object objSgXstV2;
        final DayFlipController dayFlipController3;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1152281397);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            str3 = str;
        } else if ((i10 & 6) == 0) {
            str3 = str;
            i12 = (sFMiYaMK94T.mTWLV(str3) ? 4 : 2) | i10;
        } else {
            str3 = str;
            i12 = i10;
        }
        if ((i11 & 2) == 0) {
            if ((i10 & 48) == 0) {
                str4 = str2;
                i12 |= sFMiYaMK94T.mTWLV(str4) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    dayFlipController2 = dayFlipController;
                    if (sFMiYaMK94T.mTWLV(dayFlipController2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i11 & 8) != 0) {
                    i12 |= 3072;
                } else if ((i10 & 3072) == 0) {
                    if (sFMiYaMK94T.aNB31q(this)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i15;
                }
                i16 = i12;
                if ((i16 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i13 != 0) {
                        dayFlipController2 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1152281397, i16, -1, "net.one97.storefront.view.customviews.TimerView.Digit (TimerView.kt:486)");
                    }
                    jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfBgColor(SFPalette.BG.ICON_BG_COLOR, R.color.color_ffa400, this.digitBoxBgColor, this.customAction), false, 4, null));
                    jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_101010, this.digitTextColor, this.customAction), false, 4, null));
                    DayFlipPhase phase = dayFlipController2 != null ? dayFlipController2.getPhase() : null;
                    sFMiYaMK94T.rJCQt16(-252140592);
                    if (dayFlipController2 == null && phase != DayFlipPhase.Idle) {
                        String str5 = str3;
                        final DayFlipController dayFlipController4 = dayFlipController2;
                        m2055FlippingDayDigitZkgLGzA(str5, str4, dayFlipController4, jAXYSYCVY, jAXYSYCVY2, sFMiYaMK94T, (i16 & 1022) | (458752 & (i16 << 6)));
                        sFMiYaMK94T.uYRSwDm();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo2 != null) {
                            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.GU39Hcg
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TimerView.Digit$lambda$19(this.njNibPNp, str, str2, dayFlipController4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    DayFlipController dayFlipController5 = dayFlipController2;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR2, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_26dp, sFMiYaMK94T, 0)), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_21dp, sFMiYaMK94T, 0)), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0))), jAXYSYCVY, null, 2, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.ivfTYNl(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                    function2AXYSYCVY = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), mY3jR3.rjljd6i(), sFMiYaMK94T, 54);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR2);
                    function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                    function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-446816568);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: net.one97.storefront.view.customviews.HicDZW
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TimerView.Digit$lambda$29$lambda$28$lambda$23$lambda$22((androidx.compose.animation.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.animation.AAnYcst.aXYSYCVY(str, null, (Function1) objSgXstV, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1368908511, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$2
                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                            invoke(lNd998w, str6, sFMiYa3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                            Intrinsics.checkNotNullParameter(digit, "digit");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1368908511, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:544)");
                            }
                            int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                            HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYa2, (i16 & 14) | 1573248, 58);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Db8eU7XV.zPJpxWz(mY3jR2, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0_5dp, sFMiYa2, 0)), sFMiYa2, 0);
                    sFMiYa2.rJCQt16(-446787224);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.customviews.JQAVH
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TimerView.Digit$lambda$29$lambda$28$lambda$27$lambda$26((androidx.compose.animation.XbU7b) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.animation.AAnYcst.aXYSYCVY(str2, null, (Function1) objSgXstV2, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2140855734, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$4
                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                            invoke(lNd998w, str6, sFMiYa3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                            Intrinsics.checkNotNullParameter(digit, "digit");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2140855734, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:563)");
                            }
                            int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                            HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYa2, 54), sFMiYa2, ((i16 >> 3) & 14) | 1573248, 58);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    dayFlipController3 = dayFlipController5;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    dayFlipController3 = dayFlipController2;
                    sFMiYa2 = sFMiYaMK94T;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.Lx1jI
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TimerView.Digit$lambda$30(this.njNibPNp, str, str2, dayFlipController3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            dayFlipController2 = dayFlipController;
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(this)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i15;
            }
            i16 = i12;
            if ((i16 & 1171) == 1170) {
                if (i13 != 0) {
                    dayFlipController2 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1152281397, i16, -1, "net.one97.storefront.view.customviews.TimerView.Digit (TimerView.kt:486)");
                }
                jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfBgColor(SFPalette.BG.ICON_BG_COLOR, R.color.color_ffa400, this.digitBoxBgColor, this.customAction), false, 4, null));
                jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_101010, this.digitTextColor, this.customAction), false, 4, null));
                if (dayFlipController2 != null) {
                }
                sFMiYaMK94T.rJCQt16(-252140592);
                if (dayFlipController2 == null) {
                }
                DayFlipController dayFlipController6 = dayFlipController2;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR5, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_26dp, sFMiYaMK94T, 0)), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_21dp, sFMiYaMK94T, 0)), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0))), jAXYSYCVY, null, 2, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR6.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR7.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR7.dUI84());
                function2AXYSYCVY = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR7.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), mY3jR6.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR5);
                function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR7.dUI84());
                function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR7.osx7Pl0E());
                BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-446816568);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.storefront.view.customviews.HicDZW
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimerView.Digit$lambda$29$lambda$28$lambda$23$lambda$22((androidx.compose.animation.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.animation.AAnYcst.aXYSYCVY(str, null, (Function1) objSgXstV, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1368908511, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                        invoke(lNd998w, str6, sFMiYa3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                        Intrinsics.checkNotNullParameter(digit, "digit");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1368908511, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:544)");
                        }
                        int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                        HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYa2, (i16 & 14) | 1573248, 58);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Db8eU7XV.zPJpxWz(mY3jR5, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0_5dp, sFMiYa2, 0)), sFMiYa2, 0);
                sFMiYa2.rJCQt16(-446787224);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.customviews.JQAVH
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimerView.Digit$lambda$29$lambda$28$lambda$27$lambda$26((androidx.compose.animation.XbU7b) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.animation.AAnYcst.aXYSYCVY(str2, null, (Function1) objSgXstV2, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2140855734, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$4
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                        invoke(lNd998w, str6, sFMiYa3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                        Intrinsics.checkNotNullParameter(digit, "digit");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2140855734, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:563)");
                        }
                        int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                        HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYa2, 54), sFMiYa2, ((i16 >> 3) & 14) | 1573248, 58);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                dayFlipController3 = dayFlipController6;
            } else {
                if (i13 != 0) {
                    dayFlipController2 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1152281397, i16, -1, "net.one97.storefront.view.customviews.TimerView.Digit (TimerView.kt:486)");
                }
                jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfBgColor(SFPalette.BG.ICON_BG_COLOR, R.color.color_ffa400, this.digitBoxBgColor, this.customAction), false, 4, null));
                jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_101010, this.digitTextColor, this.customAction), false, 4, null));
                if (dayFlipController2 != null) {
                }
                sFMiYaMK94T.rJCQt16(-252140592);
                if (dayFlipController2 == null) {
                }
                DayFlipController dayFlipController7 = dayFlipController2;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR8, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_26dp, sFMiYaMK94T, 0)), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_21dp, sFMiYaMK94T, 0)), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0))), jAXYSYCVY, null, 2, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR9.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR10.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR10.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR10.dUI84());
                function2AXYSYCVY = mY3jR10.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR10.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), mY3jR9.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR8);
                function0EszJ2B0a2 = mY3jR10.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR10.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR10.dUI84());
                function2AXYSYCVY2 = mY3jR10.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR10.osx7Pl0E());
                BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-446816568);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.storefront.view.customviews.HicDZW
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimerView.Digit$lambda$29$lambda$28$lambda$23$lambda$22((androidx.compose.animation.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.animation.AAnYcst.aXYSYCVY(str, null, (Function1) objSgXstV, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1368908511, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                        invoke(lNd998w, str6, sFMiYa3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                        Intrinsics.checkNotNullParameter(digit, "digit");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1368908511, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:544)");
                        }
                        int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                        HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYa2, (i16 & 14) | 1573248, 58);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Db8eU7XV.zPJpxWz(mY3jR8, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0_5dp, sFMiYa2, 0)), sFMiYa2, 0);
                sFMiYa2.rJCQt16(-446787224);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.customviews.JQAVH
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimerView.Digit$lambda$29$lambda$28$lambda$27$lambda$26((androidx.compose.animation.XbU7b) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.animation.AAnYcst.aXYSYCVY(str2, null, (Function1) objSgXstV2, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2140855734, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$4
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                        invoke(lNd998w, str6, sFMiYa3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                        Intrinsics.checkNotNullParameter(digit, "digit");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2140855734, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:563)");
                        }
                        int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                        HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYa2, 54), sFMiYa2, ((i16 >> 3) & 14) | 1573248, 58);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                dayFlipController3 = dayFlipController7;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.Lx1jI
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimerView.Digit$lambda$30(this.njNibPNp, str, str2, dayFlipController3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        str4 = str2;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                dayFlipController2 = dayFlipController;
                if (sFMiYaMK94T.mTWLV(dayFlipController2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(this)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i15;
            }
            i16 = i12;
            if ((i16 & 1171) == 1170) {
                if (i13 != 0) {
                    dayFlipController2 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1152281397, i16, -1, "net.one97.storefront.view.customviews.TimerView.Digit (TimerView.kt:486)");
                }
                jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfBgColor(SFPalette.BG.ICON_BG_COLOR, R.color.color_ffa400, this.digitBoxBgColor, this.customAction), false, 4, null));
                jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_101010, this.digitTextColor, this.customAction), false, 4, null));
                if (dayFlipController2 != null) {
                }
                sFMiYaMK94T.rJCQt16(-252140592);
                if (dayFlipController2 == null) {
                }
                DayFlipController dayFlipController8 = dayFlipController2;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR11 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR11, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_26dp, sFMiYaMK94T, 0)), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_21dp, sFMiYaMK94T, 0)), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0))), jAXYSYCVY, null, 2, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR12 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR12.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR13 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR13.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR13.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR13.dUI84());
                function2AXYSYCVY = mY3jR13.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR13.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY4 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), mY3jR12.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11);
                function0EszJ2B0a2 = mY3jR13.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY4, mY3jR13.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR13.dUI84());
                function2AXYSYCVY2 = mY3jR13.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR13.osx7Pl0E());
                BcXKTU bcXKTU4 = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-446816568);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.storefront.view.customviews.HicDZW
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimerView.Digit$lambda$29$lambda$28$lambda$23$lambda$22((androidx.compose.animation.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.animation.AAnYcst.aXYSYCVY(str, null, (Function1) objSgXstV, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1368908511, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                        invoke(lNd998w, str6, sFMiYa3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                        Intrinsics.checkNotNullParameter(digit, "digit");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1368908511, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:544)");
                        }
                        int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                        HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYa2, (i16 & 14) | 1573248, 58);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Db8eU7XV.zPJpxWz(mY3jR11, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0_5dp, sFMiYa2, 0)), sFMiYa2, 0);
                sFMiYa2.rJCQt16(-446787224);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.customviews.JQAVH
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimerView.Digit$lambda$29$lambda$28$lambda$27$lambda$26((androidx.compose.animation.XbU7b) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.animation.AAnYcst.aXYSYCVY(str2, null, (Function1) objSgXstV2, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2140855734, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$4
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                        invoke(lNd998w, str6, sFMiYa3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                        Intrinsics.checkNotNullParameter(digit, "digit");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2140855734, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:563)");
                        }
                        int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                        HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYa2, 54), sFMiYa2, ((i16 >> 3) & 14) | 1573248, 58);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                dayFlipController3 = dayFlipController8;
            } else {
                if (i13 != 0) {
                    dayFlipController2 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1152281397, i16, -1, "net.one97.storefront.view.customviews.TimerView.Digit (TimerView.kt:486)");
                }
                jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfBgColor(SFPalette.BG.ICON_BG_COLOR, R.color.color_ffa400, this.digitBoxBgColor, this.customAction), false, 4, null));
                jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_101010, this.digitTextColor, this.customAction), false, 4, null));
                if (dayFlipController2 != null) {
                }
                sFMiYaMK94T.rJCQt16(-252140592);
                if (dayFlipController2 == null) {
                }
                DayFlipController dayFlipController9 = dayFlipController2;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR14 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR14, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_26dp, sFMiYaMK94T, 0)), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_21dp, sFMiYaMK94T, 0)), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0))), jAXYSYCVY, null, 2, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR15 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR15.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR16 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR16.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR16.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR16.dUI84());
                function2AXYSYCVY = mY3jR16.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR16.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY5 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), mY3jR15.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR14);
                function0EszJ2B0a2 = mY3jR16.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY5, mY3jR16.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR16.dUI84());
                function2AXYSYCVY2 = mY3jR16.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR16.osx7Pl0E());
                BcXKTU bcXKTU5 = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-446816568);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.storefront.view.customviews.HicDZW
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimerView.Digit$lambda$29$lambda$28$lambda$23$lambda$22((androidx.compose.animation.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.animation.AAnYcst.aXYSYCVY(str, null, (Function1) objSgXstV, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1368908511, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                        invoke(lNd998w, str6, sFMiYa3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                        Intrinsics.checkNotNullParameter(digit, "digit");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1368908511, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:544)");
                        }
                        int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                        HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYa2, (i16 & 14) | 1573248, 58);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Db8eU7XV.zPJpxWz(mY3jR14, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0_5dp, sFMiYa2, 0)), sFMiYa2, 0);
                sFMiYa2.rJCQt16(-446787224);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.customviews.JQAVH
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimerView.Digit$lambda$29$lambda$28$lambda$27$lambda$26((androidx.compose.animation.XbU7b) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.animation.AAnYcst.aXYSYCVY(str2, null, (Function1) objSgXstV2, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2140855734, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$4
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                        invoke(lNd998w, str6, sFMiYa3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                        Intrinsics.checkNotNullParameter(digit, "digit");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2140855734, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:563)");
                        }
                        int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                        HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYa2, 54), sFMiYa2, ((i16 >> 3) & 14) | 1573248, 58);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                dayFlipController3 = dayFlipController9;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.Lx1jI
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimerView.Digit$lambda$30(this.njNibPNp, str, str2, dayFlipController3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        dayFlipController2 = dayFlipController;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(this)) {
                i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i15 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i15;
        }
        i16 = i12;
        if ((i16 & 1171) == 1170) {
            if (i13 != 0) {
                dayFlipController2 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1152281397, i16, -1, "net.one97.storefront.view.customviews.TimerView.Digit (TimerView.kt:486)");
            }
            jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfBgColor(SFPalette.BG.ICON_BG_COLOR, R.color.color_ffa400, this.digitBoxBgColor, this.customAction), false, 4, null));
            jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_101010, this.digitTextColor, this.customAction), false, 4, null));
            if (dayFlipController2 != null) {
            }
            sFMiYaMK94T.rJCQt16(-252140592);
            if (dayFlipController2 == null) {
            }
            DayFlipController dayFlipController10 = dayFlipController2;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR17 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR17, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_26dp, sFMiYaMK94T, 0)), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_21dp, sFMiYaMK94T, 0)), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0))), jAXYSYCVY, null, 2, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR18 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR18.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR19 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR19.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR19.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR19.dUI84());
            function2AXYSYCVY = mY3jR19.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR19.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY6 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), mY3jR18.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR17);
            function0EszJ2B0a2 = mY3jR19.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY6, mY3jR19.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp12, mY3jR19.dUI84());
            function2AXYSYCVY2 = mY3jR19.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E12, mY3jR19.osx7Pl0E());
            BcXKTU bcXKTU6 = BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-446816568);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.storefront.view.customviews.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimerView.Digit$lambda$29$lambda$28$lambda$23$lambda$22((androidx.compose.animation.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.animation.AAnYcst.aXYSYCVY(str, null, (Function1) objSgXstV, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1368908511, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$2
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                    invoke(lNd998w, str6, sFMiYa3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                    Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                    Intrinsics.checkNotNullParameter(digit, "digit");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1368908511, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:544)");
                    }
                    int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                    androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                    HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYa2, (i16 & 14) | 1573248, 58);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Db8eU7XV.zPJpxWz(mY3jR17, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0_5dp, sFMiYa2, 0)), sFMiYa2, 0);
            sFMiYa2.rJCQt16(-446787224);
            objSgXstV2 = sFMiYa2.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.customviews.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimerView.Digit$lambda$29$lambda$28$lambda$27$lambda$26((androidx.compose.animation.XbU7b) obj);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV2);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.animation.AAnYcst.aXYSYCVY(str2, null, (Function1) objSgXstV2, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2140855734, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$4
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                    invoke(lNd998w, str6, sFMiYa3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                    Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                    Intrinsics.checkNotNullParameter(digit, "digit");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2140855734, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:563)");
                    }
                    int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                    androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                    HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYa2, 54), sFMiYa2, ((i16 >> 3) & 14) | 1573248, 58);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            dayFlipController3 = dayFlipController10;
        } else {
            if (i13 != 0) {
                dayFlipController2 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1152281397, i16, -1, "net.one97.storefront.view.customviews.TimerView.Digit (TimerView.kt:486)");
            }
            jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfBgColor(SFPalette.BG.ICON_BG_COLOR, R.color.color_ffa400, this.digitBoxBgColor, this.customAction), false, 4, null));
            jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_101010, this.digitTextColor, this.customAction), false, 4, null));
            if (dayFlipController2 != null) {
            }
            sFMiYaMK94T.rJCQt16(-252140592);
            if (dayFlipController2 == null) {
            }
            DayFlipController dayFlipController11 = dayFlipController2;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR110 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR110, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_26dp, sFMiYaMK94T, 0)), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_21dp, sFMiYaMK94T, 0)), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0))), jAXYSYCVY, null, 2, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR112 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR112.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR112.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR112.dUI84());
            function2AXYSYCVY = mY3jR112.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR112.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY7 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), mY3jR111.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR110);
            function0EszJ2B0a2 = mY3jR112.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY7, mY3jR112.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR112.dUI84());
            function2AXYSYCVY2 = mY3jR112.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR112.osx7Pl0E());
            BcXKTU bcXKTU7 = BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-446816568);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.storefront.view.customviews.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimerView.Digit$lambda$29$lambda$28$lambda$23$lambda$22((androidx.compose.animation.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.animation.AAnYcst.aXYSYCVY(str, null, (Function1) objSgXstV, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1368908511, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$2
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                    invoke(lNd998w, str6, sFMiYa3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                    Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                    Intrinsics.checkNotNullParameter(digit, "digit");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1368908511, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:544)");
                    }
                    int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                    androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                    HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYa2, (i16 & 14) | 1573248, 58);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Db8eU7XV.zPJpxWz(mY3jR110, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0_5dp, sFMiYa2, 0)), sFMiYa2, 0);
            sFMiYa2.rJCQt16(-446787224);
            objSgXstV2 = sFMiYa2.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.customviews.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimerView.Digit$lambda$29$lambda$28$lambda$27$lambda$26((androidx.compose.animation.XbU7b) obj);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV2);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.animation.AAnYcst.aXYSYCVY(str2, null, (Function1) objSgXstV2, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2140855734, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.TimerView$Digit$2$1$4
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str6, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                    invoke(lNd998w, str6, sFMiYa3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String digit, androidx.compose.runtime.SFMiYa sFMiYa3, int i17) {
                    Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                    Intrinsics.checkNotNullParameter(digit, "digit");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2140855734, i17, -1, "net.one97.storefront.view.customviews.TimerView.Digit.<anonymous>.<anonymous>.<anonymous> (TimerView.kt:563)");
                    }
                    int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYa3, 6);
                    androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
                    HTDmd.aXYSYCVY(digit, null, jAXYSYCVY2, nonScaledSp, null, ZKBAd.vo5p9AUA.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa3, ((i17 >> 3) & 14) | 196608, 0, 130450);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYa2, 54), sFMiYa2, ((i16 >> 3) & 14) | 1573248, 58);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            dayFlipController3 = dayFlipController11;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.Lx1jI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimerView.Digit$lambda$30(this.njNibPNp, str, str2, dayFlipController3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Digit$lambda$19(TimerView timerView, String str, String str2, DayFlipController dayFlipController, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        timerView.Digit(str, str2, dayFlipController, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.NUIvmoc Digit$lambda$29$lambda$28$lambda$23$lambda$22(androidx.compose.animation.XbU7b AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return androidx.compose.animation.AAnYcst.ivfTYNl(androidx.compose.animation.Jg4Z0Io9.fk0tr(null, new Function1() { // from class: net.one97.storefront.view.customviews.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(TimerView.Digit$lambda$29$lambda$28$lambda$23$lambda$22$lambda$20(((Integer) obj).intValue()));
            }
        }, 1, null), androidx.compose.animation.Jg4Z0Io9.f4bPf(null, new Function1() { // from class: net.one97.storefront.view.customviews.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(TimerView.Digit$lambda$29$lambda$28$lambda$23$lambda$22$lambda$21(((Integer) obj).intValue()));
            }
        }, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Digit$lambda$29$lambda$28$lambda$23$lambda$22$lambda$20(int i10) {
        return -i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.NUIvmoc Digit$lambda$29$lambda$28$lambda$27$lambda$26(androidx.compose.animation.XbU7b AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return androidx.compose.animation.AAnYcst.ivfTYNl(androidx.compose.animation.Jg4Z0Io9.fk0tr(null, new Function1() { // from class: net.one97.storefront.view.customviews.LksRT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(TimerView.Digit$lambda$29$lambda$28$lambda$27$lambda$26$lambda$24(((Integer) obj).intValue()));
            }
        }, 1, null), androidx.compose.animation.Jg4Z0Io9.f4bPf(null, new Function1() { // from class: net.one97.storefront.view.customviews.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(TimerView.Digit$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(((Integer) obj).intValue()));
            }
        }, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Digit$lambda$29$lambda$28$lambda$27$lambda$26$lambda$24(int i10) {
        return -i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Digit$lambda$30(TimerView timerView, String str, String str2, DayFlipController dayFlipController, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        timerView.Digit(str, str2, dayFlipController, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DigitDisplay_cf5BqRc$lambda$17(TimerView timerView, List list, String str, long j10, DayFlipController dayFlipController, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        timerView.m2057DigitDisplaycf5BqRc(list, str, j10, dayFlipController, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FlippingDayDigit-ZkgLGzA, reason: not valid java name */
    private final void m2055FlippingDayDigitZkgLGzA(String str, String str2, final DayFlipController dayFlipController, final long j10, final long j11, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        String str3;
        int i11;
        String str4;
        String str5;
        String str6;
        String string;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(685449352);
        if ((i10 & 6) == 0) {
            str3 = str;
            i11 = (sFMiYaMK94T.mTWLV(str3) ? 4 : 2) | i10;
        } else {
            str3 = str;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            str4 = str2;
            i11 |= sFMiYaMK94T.mTWLV(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(dayFlipController) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(685449352, i11, -1, "net.one97.storefront.view.customviews.TimerView.FlippingDayDigit (TimerView.kt:590)");
            }
            sFMiYaMK94T.rJCQt16(-1496223522);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            final androidx.compose.animation.core.MY3jR mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            DayFlipPhase phase = dayFlipController.getPhase();
            sFMiYaMK94T.rJCQt16(-1496205124);
            boolean zANB31q = ((i11 & 896) == 256) | sFMiYaMK94T.aNB31q(mY3jR2);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                str5 = null;
                objSgXstV2 = new TimerView$FlippingDayDigit$1$1(dayFlipController, mY3jR2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                str5 = null;
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(phase, (Function2) objSgXstV2, sFMiYaMK94T, 0);
            boolean z10 = dayFlipController.getPhase() == DayFlipPhase.Flipped;
            String overrideDayDigits = dayFlipController.getOverrideDayDigits();
            if (!z10 || overrideDayDigits == null) {
                str6 = str3;
            } else {
                Character orNull = StringsKt.getOrNull(overrideDayDigits, 0);
                String string2 = orNull != null ? orNull.toString() : str5;
                str6 = string2 == null ? "" : string2;
            }
            if (!z10 || overrideDayDigits == null) {
                string = str4;
            } else {
                Character orNull2 = StringsKt.getOrNull(overrideDayDigits, 1);
                string = orNull2 != null ? orNull2.toString() : str5;
                if (string == null) {
                    string = "";
                }
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR3, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_26dp, sFMiYaMK94T, 0)), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_21dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(-1496159463);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(mY3jR2);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q2 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.customviews.AXWzg4r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimerView.FlippingDayDigit_ZkgLGzA$lambda$34$lambda$33(mY3jR2, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhRjljd6i, (Function1) objSgXstV3), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0))), j10, null, 2, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            String str7 = string;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
            Function2 function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), mY3jR4.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR3);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            int iEszJ2B0a3 = mY3jR6.eszJ2B0a();
            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(14, sFMiYaMK94T, 6);
            androidx.compose.ui.text.font.VI3TfJlk interFontBold = TypeKt.getInterFontBold();
            ZKBAd.MY3jR mY3jR7 = ZKBAd.vo5p9AUA;
            int i12 = ((i11 >> 6) & 896) | 196608;
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(str6, null, j11, nonScaledSp, null, mY3jR7.uTIfLNK0(), interFontBold, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, null, sFMiYa2, i12, 0, 130450);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Db8eU7XV.zPJpxWz(mY3jR3, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0_5dp, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            HTDmd.aXYSYCVY(str7, null, j11, SFComposeFlexKt.getNonScaledSp(14, sFMiYaMK94T, 6), null, mY3jR7.uTIfLNK0(), TypeKt.getInterFontBold(), 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR6.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYa2, i12, 0, 130450);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final String str8 = str3;
            final String str9 = str4;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.JmXmcSi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimerView.FlippingDayDigit_ZkgLGzA$lambda$37(this.njNibPNp, str8, str9, dayFlipController, j10, j11, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlippingDayDigit_ZkgLGzA$lambda$34$lambda$33(androidx.compose.animation.core.MY3jR mY3jR, JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.dUI84(((Number) mY3jR.uYRSwDm()).floatValue());
        graphicsLayer.ivfTYNl(graphicsLayer.getDensity() * 12.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlippingDayDigit_ZkgLGzA$lambda$37(TimerView timerView, String str, String str2, DayFlipController dayFlipController, long j10, long j11, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        timerView.m2055FlippingDayDigitZkgLGzA(str, str2, dayFlipController, j10, j11, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x0124  */
    /* JADX WARN: Code duplicated, block: B:82:0x012d  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    private final void HandleDDHHMMSSComposeUI(String str, String str2, String str3, String str4, DayFlipController dayFlipController, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        String str5;
        int i12;
        String str6;
        String str7;
        String str8;
        DayFlipController dayFlipController2;
        int i13;
        int i14;
        DayFlipController dayFlipController3;
        DayFlipController dayFlipController4;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(837884356);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            str5 = str;
        } else {
            str5 = str;
            if ((i10 & 6) == 0) {
                i12 = (sFMiYaMK94T.mTWLV(str5) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            str6 = str2;
        } else {
            str6 = str2;
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str6) ? 32 : 16;
            }
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
            str7 = str3;
        } else {
            str7 = str3;
            if ((i10 & 384) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str7) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
            str8 = str4;
        } else {
            str8 = str4;
            if ((i10 & 3072) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str8) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
        }
        int i15 = i11 & 16;
        if (i15 == 0) {
            if ((i10 & 24576) == 0) {
                dayFlipController2 = dayFlipController;
                i12 |= sFMiYaMK94T.mTWLV(dayFlipController2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(this)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i12 |= i13;
            }
            i14 = i12;
            if ((74899 & i14) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    dayFlipController3 = null;
                } else {
                    dayFlipController3 = dayFlipController2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(837884356, i14, -1, "net.one97.storefront.view.customviews.TimerView.HandleDDHHMMSSComposeUI (TimerView.kt:372)");
                }
                int i16 = i14 >> 3;
                int i17 = i16 & 57344;
                m2057DigitDisplaycf5BqRc(StringsKt.toList(str5), SFConstants.TIME_UNIT_DAYS, 0L, dayFlipController3, sFMiYaMK94T, (i16 & 7168) | 48 | i17, 4);
                dayFlipController4 = dayFlipController3;
                int i18 = (i14 >> 15) & 14;
                Separator(sFMiYaMK94T, i18);
                int i19 = i17 | 48;
                m2057DigitDisplaycf5BqRc(StringsKt.toList(str6), SFConstants.TIME_UNIT_HRS, 0L, null, sFMiYaMK94T, i19, 12);
                Separator(sFMiYaMK94T, i18);
                m2057DigitDisplaycf5BqRc(StringsKt.toList(str7), SFConstants.TIME_UNIT_MINS, 0L, null, sFMiYaMK94T, i19, 12);
                Separator(sFMiYaMK94T, i18);
                m2057DigitDisplaycf5BqRc(StringsKt.toList(str8), SFConstants.TIME_UNIT_SECS, 0L, null, sFMiYaMK94T, i19, 12);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                dayFlipController4 = dayFlipController2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final String str9 = str5;
                final String str10 = str6;
                final String str11 = str7;
                final String str12 = str8;
                final DayFlipController dayFlipController5 = dayFlipController4;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimerView.HandleDDHHMMSSComposeUI$lambda$14(this.njNibPNp, str9, str10, str11, str12, dayFlipController5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        dayFlipController2 = dayFlipController;
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.aNB31q(this)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i12 |= i13;
        }
        i14 = i12;
        if ((74899 & i14) == 74898) {
            if (i15 != 0) {
                dayFlipController3 = null;
            } else {
                dayFlipController3 = dayFlipController2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(837884356, i14, -1, "net.one97.storefront.view.customviews.TimerView.HandleDDHHMMSSComposeUI (TimerView.kt:372)");
            }
            int i110 = i14 >> 3;
            int i111 = i110 & 57344;
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str5), SFConstants.TIME_UNIT_DAYS, 0L, dayFlipController3, sFMiYaMK94T, (i110 & 7168) | 48 | i111, 4);
            dayFlipController4 = dayFlipController3;
            int i112 = (i14 >> 15) & 14;
            Separator(sFMiYaMK94T, i112);
            int i113 = i111 | 48;
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str6), SFConstants.TIME_UNIT_HRS, 0L, null, sFMiYaMK94T, i113, 12);
            Separator(sFMiYaMK94T, i112);
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str7), SFConstants.TIME_UNIT_MINS, 0L, null, sFMiYaMK94T, i113, 12);
            Separator(sFMiYaMK94T, i112);
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str8), SFConstants.TIME_UNIT_SECS, 0L, null, sFMiYaMK94T, i113, 12);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i15 != 0) {
                dayFlipController3 = null;
            } else {
                dayFlipController3 = dayFlipController2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(837884356, i14, -1, "net.one97.storefront.view.customviews.TimerView.HandleDDHHMMSSComposeUI (TimerView.kt:372)");
            }
            int i114 = i14 >> 3;
            int i115 = i114 & 57344;
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str5), SFConstants.TIME_UNIT_DAYS, 0L, dayFlipController3, sFMiYaMK94T, (i114 & 7168) | 48 | i115, 4);
            dayFlipController4 = dayFlipController3;
            int i116 = (i14 >> 15) & 14;
            Separator(sFMiYaMK94T, i116);
            int i117 = i115 | 48;
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str6), SFConstants.TIME_UNIT_HRS, 0L, null, sFMiYaMK94T, i117, 12);
            Separator(sFMiYaMK94T, i116);
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str7), SFConstants.TIME_UNIT_MINS, 0L, null, sFMiYaMK94T, i117, 12);
            Separator(sFMiYaMK94T, i116);
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str8), SFConstants.TIME_UNIT_SECS, 0L, null, sFMiYaMK94T, i117, 12);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final String str13 = str5;
            final String str14 = str6;
            final String str15 = str7;
            final String str16 = str8;
            final DayFlipController dayFlipController6 = dayFlipController4;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimerView.HandleDDHHMMSSComposeUI$lambda$14(this.njNibPNp, str13, str14, str15, str16, dayFlipController6, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleDDHHMMSSComposeUI$lambda$14(TimerView timerView, String str, String str2, String str3, String str4, DayFlipController dayFlipController, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        timerView.HandleDDHHMMSSComposeUI(str, str2, str3, str4, dayFlipController, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    private final void HandleHHMMSSComposeUI(final String str, final String str2, final String str3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-172615864);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i12 = i11;
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-172615864, i12, -1, "net.one97.storefront.view.customviews.TimerView.HandleHHMMSSComposeUI (TimerView.kt:354)");
            }
            int i13 = ((i12 << 3) & 57344) | 48;
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str), "Hrs", 0L, null, sFMiYaMK94T, i13, 12);
            int i14 = (i12 >> 9) & 14;
            Separator(sFMiYaMK94T, i14);
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str2), "Min", 0L, null, sFMiYaMK94T, i13, 12);
            Separator(sFMiYaMK94T, i14);
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str3), "Sec", 0L, null, sFMiYaMK94T, i13, 12);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimerView.HandleHHMMSSComposeUI$lambda$13(this.njNibPNp, str, str2, str3, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleHHMMSSComposeUI$lambda$13(TimerView timerView, String str, String str2, String str3, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        timerView.HandleHHMMSSComposeUI(str, str2, str3, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private final void HandleMMSSComposeUI(final String str, final String str2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1213927261);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1213927261, i11, -1, "net.one97.storefront.view.customviews.TimerView.HandleMMSSComposeUI (TimerView.kt:341)");
            }
            int i12 = ((i11 << 6) & 57344) | 48;
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str), "Min", 0L, null, sFMiYaMK94T, i12, 12);
            Separator(sFMiYaMK94T, (i11 >> 6) & 14);
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str2), "Sec", 0L, null, sFMiYaMK94T, i12, 12);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.Gyx10a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimerView.HandleMMSSComposeUI$lambda$12(this.njNibPNp, str, str2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleMMSSComposeUI$lambda$12(TimerView timerView, String str, String str2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        timerView.HandleMMSSComposeUI(str, str2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private final void HandleSSComposeUI(final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(251895944);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(251895944, i11, -1, "net.one97.storefront.view.customviews.TimerView.HandleSSComposeUI (TimerView.kt:335)");
            }
            m2057DigitDisplaycf5BqRc(StringsKt.toList(str), "Sec", 0L, null, sFMiYaMK94T, ((i11 << 9) & 57344) | 48, 12);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.SFMiYa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimerView.HandleSSComposeUI$lambda$11(this.njNibPNp, str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleSSComposeUI$lambda$11(TimerView timerView, String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        timerView.HandleSSComposeUI(str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Label-RPmYEkk, reason: not valid java name */
    private final void m2056LabelRPmYEkk(final String str, final long j10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        long j11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(668614407);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(str) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            j11 = j10;
            i11 |= sFMiYaMK94T.bsO5Vo(j11) ? 32 : 16;
        } else {
            j11 = j10;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(668614407, i11, -1, "net.one97.storefront.view.customviews.TimerView.Label (TimerView.kt:463)");
            }
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(str, null, j11, SFComposeFlexKt.getNonScaledSp(10, sFMiYaMK94T, 6), null, ZKBAd.vo5p9AUA.q1ORKN(), TypeKt.getInterFontSemiBold(), 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYa2, (i11 & 14) | 196608 | ((i11 << 3) & 896), 0, 130450);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.O5Z56VT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimerView.Label_RPmYEkk$lambda$18(this.njNibPNp, str, j10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Label_RPmYEkk$lambda$18(TimerView timerView, String str, long j10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        timerView.m2056LabelRPmYEkk(str, j10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private final void Separator(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        float fEszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2062913088);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2062913088, i11, -1, "net.one97.storefront.view.customviews.TimerView.Separator (TimerView.kt:387)");
            }
            if (this.shouldShowLabel) {
                sFMiYaMK94T.rJCQt16(1765139582);
                fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_29dp, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1765141566);
                fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_16dp, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(10, sFMiYaMK94T, 6);
            ZKBAd zKBAdQ1ORKN = ZKBAd.vo5p9AUA.q1ORKN();
            androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fEszJ2B0a);
            int i12 = R.dimen.dimen_3dp;
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(p497q7.SFMiYa.COLON, Db8eU7XV.uTIfLNK0(jqavhRjljd6i, yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_2dp, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0dp, sFMiYaMK94T, 0)), IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, this.labelTextColor, this.customAction), false, 4, null)), nonScaledSp, null, zKBAdQ1ORKN, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 196614, 0, 131024);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.U080F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimerView.Separator$lambda$15(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Separator$lambda$15(TimerView timerView, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        timerView.Separator(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long TimerApp$lambda$1(FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimerApp$lambda$2(FjjWA4N fjjWA4N, long j10) {
        fjjWA4N.setValue(Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimerApp$lambda$4(TimerView timerView, Function0 function0, Function0 function1, DayFlipController dayFlipController, boolean z10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        timerView.TimerApp(function0, function1, dayFlipController, z10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimerDisplay_sW7UJKQ$lambda$10(TimerView timerView, long j10, long j11, Function0 function0, DayFlipController dayFlipController, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        timerView.m2058TimerDisplaysW7UJKQ(j10, j11, function0, dayFlipController, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimerDisplay_sW7UJKQ$lambda$8$lambda$7(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final int getRestartKey() {
        return ((Number) this.restartKey.getValue()).intValue();
    }

    private final void setRestartKey(int i10) {
        this.restartKey.setValue(Integer.valueOf(i10));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:82:0x0132  */
    /* JADX WARN: Code duplicated, block: B:85:0x013e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0142  */
    /* JADX WARN: Code duplicated, block: B:89:0x0161  */
    /* JADX WARN: Code duplicated, block: B:91:0x016f  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f0  */
    /* JADX INFO: renamed from: DigitDisplay-cf5BqRc, reason: not valid java name */
    public final void m2057DigitDisplaycf5BqRc(final List<Character> digit, final String format, long j10, DayFlipController dayFlipController, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        long j11;
        DayFlipController dayFlipController2;
        int i13;
        long jAXYSYCVY;
        int i14;
        DayFlipController dayFlipController3;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int i15;
        long j12;
        final DayFlipController dayFlipController4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(digit, "digit");
        Intrinsics.checkNotNullParameter(format, "format");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1773886855);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(digit) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(format) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            j11 = j10;
            i12 |= ((i11 & 4) == 0 && sFMiYaMK94T.bsO5Vo(j11)) ? 256 : 128;
        } else {
            j11 = j10;
        }
        int i16 = i11 & 8;
        if (i16 == 0) {
            if ((i10 & 3072) == 0) {
                dayFlipController2 = dayFlipController;
                i12 |= sFMiYaMK94T.mTWLV(dayFlipController2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(this)) {
                    i13 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i13 = 8192;
                }
                i12 |= i13;
            }
            if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                    if ((i11 & 4) != 0) {
                        jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, this.labelTextColor, this.customAction), false, 4, null));
                        i12 &= -897;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    i14 = i12;
                    if (i16 != 0) {
                        dayFlipController3 = null;
                    } else {
                        dayFlipController3 = dayFlipController2;
                    }
                } else {
                    sFMiYaMK94T.qLLw0g();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    jAXYSYCVY = j11;
                    dayFlipController3 = dayFlipController2;
                    i14 = i12;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1773886855, i14, -1, "net.one97.storefront.view.customviews.TimerView.DigitDisplay (TimerView.kt:438)");
                }
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84();
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY();
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(xbU7bAXYSYCVY, aAnYcstDUI84, sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                i15 = i14 >> 3;
                Digit(String.valueOf(digit.get(0).charValue()), String.valueOf(digit.get(1).charValue()), dayFlipController3, sFMiYaMK94T, i15 & 8064, 0);
                DayFlipController dayFlipController5 = dayFlipController3;
                sFMiYaMK94T.rJCQt16(-1793800287);
                if (this.shouldShowLabel) {
                    int i17 = R.dimen.dimen_0dp;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Db8eU7XV.uTIfLNK0(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_3dp, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
                    j12 = jAXYSYCVY;
                    m2056LabelRPmYEkk(format, j12, sFMiYaMK94T, (i15 & 126) | ((i14 >> 6) & 896));
                } else {
                    j12 = jAXYSYCVY;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j11 = j12;
                dayFlipController4 = dayFlipController5;
            } else {
                sFMiYaMK94T.qLLw0g();
                dayFlipController4 = dayFlipController2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final long j13 = j11;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.NUIvmoc
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimerView.DigitDisplay_cf5BqRc$lambda$17(this.njNibPNp, digit, format, j13, dayFlipController4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        dayFlipController2 = dayFlipController;
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(this)) {
                i13 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i13 = 8192;
            }
            i12 |= i13;
        }
        if ((i12 & 9363) == 9362) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i11 & 4) != 0) {
                    jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, this.labelTextColor, this.customAction), false, 4, null));
                    i12 &= -897;
                } else {
                    jAXYSYCVY = j11;
                }
                i14 = i12;
                if (i16 != 0) {
                    dayFlipController3 = null;
                } else {
                    dayFlipController3 = dayFlipController2;
                }
            } else {
                if ((i11 & 4) != 0) {
                    jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, this.labelTextColor, this.customAction), false, 4, null));
                    i12 &= -897;
                } else {
                    jAXYSYCVY = j11;
                }
                i14 = i12;
                if (i16 != 0) {
                    dayFlipController3 = null;
                } else {
                    dayFlipController3 = dayFlipController2;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1773886855, i14, -1, "net.one97.storefront.view.customviews.TimerView.DigitDisplay (TimerView.kt:438)");
            }
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI85 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84();
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY();
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(xbU7bAXYSYCVY2, aAnYcstDUI85, sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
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
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            i15 = i14 >> 3;
            Digit(String.valueOf(digit.get(0).charValue()), String.valueOf(digit.get(1).charValue()), dayFlipController3, sFMiYaMK94T, i15 & 8064, 0);
            DayFlipController dayFlipController6 = dayFlipController3;
            sFMiYaMK94T.rJCQt16(-1793800287);
            if (this.shouldShowLabel) {
                int i18 = R.dimen.dimen_0dp;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Db8eU7XV.uTIfLNK0(mY3jR, yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_3dp, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
                j12 = jAXYSYCVY;
                m2056LabelRPmYEkk(format, j12, sFMiYaMK94T, (i15 & 126) | ((i14 >> 6) & 896));
            } else {
                j12 = jAXYSYCVY;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j11 = j12;
            dayFlipController4 = dayFlipController6;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i11 & 4) != 0) {
                    jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, this.labelTextColor, this.customAction), false, 4, null));
                    i12 &= -897;
                } else {
                    jAXYSYCVY = j11;
                }
                i14 = i12;
                if (i16 != 0) {
                    dayFlipController3 = null;
                } else {
                    dayFlipController3 = dayFlipController2;
                }
            } else {
                if ((i11 & 4) != 0) {
                    jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, this.labelTextColor, this.customAction), false, 4, null));
                    i12 &= -897;
                } else {
                    jAXYSYCVY = j11;
                }
                i14 = i12;
                if (i16 != 0) {
                    dayFlipController3 = null;
                } else {
                    dayFlipController3 = dayFlipController2;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1773886855, i14, -1, "net.one97.storefront.view.customviews.TimerView.DigitDisplay (TimerView.kt:438)");
            }
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI86 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84();
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY();
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(xbU7bAXYSYCVY3, aAnYcstDUI86, sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            i15 = i14 >> 3;
            Digit(String.valueOf(digit.get(0).charValue()), String.valueOf(digit.get(1).charValue()), dayFlipController3, sFMiYaMK94T, i15 & 8064, 0);
            DayFlipController dayFlipController7 = dayFlipController3;
            sFMiYaMK94T.rJCQt16(-1793800287);
            if (this.shouldShowLabel) {
                int i19 = R.dimen.dimen_0dp;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Db8eU7XV.uTIfLNK0(mY3jR, yse280u.XbU7b.eszJ2B0a(i19, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_3dp, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i19, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i19, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
                j12 = jAXYSYCVY;
                m2056LabelRPmYEkk(format, j12, sFMiYaMK94T, (i15 & 126) | ((i14 >> 6) & 896));
            } else {
                j12 = jAXYSYCVY;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j11 = j12;
            dayFlipController4 = dayFlipController7;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final long j14 = j11;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.NUIvmoc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimerView.DigitDisplay_cf5BqRc$lambda$17(this.njNibPNp, digit, format, j14, dayFlipController4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0143 A[PHI: r22
  0x0143: PHI (r22v3 double) = (r22v1 double), (r22v2 double) binds: [B:85:0x0141, B:88:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: TimerDisplay-sW7UJKQ, reason: not valid java name */
    public final void m2058TimerDisplaysW7UJKQ(final long j10, long j11, final Function0<Unit> onClick, DayFlipController dayFlipController, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        long jAXYSYCVY;
        DayFlipController dayFlipController2;
        DayFlipController dayFlipController3;
        final DayFlipController dayFlipController4;
        final long j12;
        double d10;
        float fCoerceAtMost;
        float fEszJ2B0a;
        float fEszJ2B0a2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-107029028);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.bsO5Vo(j10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            jAXYSYCVY = j11;
            i12 |= ((i11 & 2) == 0 && sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) ? 32 : 16;
        } else {
            jAXYSYCVY = j11;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onClick) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i12 |= 3072;
            dayFlipController2 = dayFlipController;
        } else if ((i10 & 3072) == 0) {
            dayFlipController2 = dayFlipController;
            i12 |= sFMiYaMK94T.mTWLV(dayFlipController2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        } else {
            dayFlipController2 = dayFlipController;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(this) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            dayFlipController4 = dayFlipController2;
            j12 = jAXYSYCVY;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) == 0 || sFMiYaMK94T.q1ORKN()) {
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                    jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), SFPaletteUtility.createSfBgColor(SFPalette.BG.BG_TRANSPARENT, R.color.transparent, this.bgColor, this.customAction), false, 4, null));
                }
                dayFlipController2 = i13 != 0 ? null : dayFlipController;
            } else {
                sFMiYaMK94T.qLLw0g();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
            }
            long j13 = jAXYSYCVY;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-107029028, i12, -1, "net.one97.storefront.view.customviews.TimerView.TimerDisplay (TimerView.kt:206)");
            }
            if (!isVisible$storefront_release() || j10 < 0) {
                dayFlipController3 = dayFlipController2;
            } else {
                if (this.shouldShowLabel) {
                    d10 = ((double) this.bannerHeight) * 0.2432d;
                    TimerUtils.timerLogs$storefront_release$default(TimerUtils.INSTANCE, null, "TimerDisplay before " + d10, 1, null);
                    double d11 = 40.0d;
                    if (d10 < 40.0d) {
                        d10 = d11;
                    } else {
                        d11 = 50.0d;
                        if (d10 > 50.0d) {
                            d10 = d11;
                        }
                    }
                    fCoerceAtMost = RangesKt.coerceAtLeast((float) ((d10 - ((double) 36)) / ((double) 2)), 2.0f);
                } else {
                    double d12 = ((double) this.bannerHeight) * 0.1824d;
                    TimerUtils.timerLogs$storefront_release$default(TimerUtils.INSTANCE, null, "TimerDisplay before " + d12, 1, null);
                    d10 = 25.0d;
                    if (d12 >= 25.0d) {
                        d10 = 38.0d;
                        if (d12 <= 38.0d) {
                            d10 = d12;
                        }
                    }
                    fCoerceAtMost = RangesKt.coerceAtMost((float) ((d10 - ((double) 21)) / ((double) 2)), 2.0f);
                }
                TimerUtils timerUtils = TimerUtils.INSTANCE;
                TimerUtils.timerLogs$storefront_release$default(timerUtils, null, "bannerHeight " + this.bannerHeight, 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils, null, "TimerDisplay " + d10, 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils, null, "padding  " + fCoerceAtMost, 1, null);
                if (this.shouldShowLabel) {
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.rJCQt16(-1155615268);
                    fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_40dp, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.rJCQt16(-1155613156);
                    fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_25dp, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                if (this.shouldShowLabel) {
                    sFMiYaMK94T.rJCQt16(-1155609636);
                    fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_50dp, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-1155607524);
                    fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_38dp, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1155601646);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR2.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.storefront.view.customviews.Jg4Z0Io9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimerView.TimerDisplay_sW7UJKQ$lambda$6$lambda$5((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.zPJpxWz(Wg91SLQ.gA0EO(androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(mY3jR, (Function1) objSgXstV), null, false, 3, null), fEszJ2B0a, fEszJ2B0a2), fxz8mb.GU39Hcg.qLLw0g((float) d10)), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_2dp, sFMiYaMK94T, 0))), j13, null, 2, null);
                float f10 = 2;
                androidx.compose.ui.JQAVH jqavhUTIfLNK0 = Db8eU7XV.uTIfLNK0(jqavhZDWsfFRp, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(4));
                sFMiYaMK94T.rJCQt16(-1155584387);
                int i14 = i12;
                boolean z10 = (i14 & 896) == 256;
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV2 == mY3jR2.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.storefront.view.customviews.XR9Xco
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimerView.TimerDisplay_sW7UJKQ$lambda$8$lambda$7(onClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhUTIfLNK0, false, null, null, (Function0) objSgXstV2, 7, null);
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                String str = this.dateFormat;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dateFormat");
                    str = null;
                }
                String upperCase = str.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (Intrinsics.areEqual(upperCase, TimerDateFormat.DAY.getFormat())) {
                    sFMiYaMK94T.rJCQt16(921256590);
                    dayFlipController3 = dayFlipController2;
                    String dateFormatterForDDHHMMSS = timerUtils.getDateFormatterForDDHHMMSS(j10);
                    String hoursFormatterForDDHHMMSS = timerUtils.getHoursFormatterForDDHHMMSS(j10);
                    String minutesFormatterForDDHHMMSSorHHMMSS = timerUtils.getMinutesFormatterForDDHHMMSSorHHMMSS(j10);
                    String secondsFormatterForMMSSorHHMMSSorDDHHMMSS = timerUtils.getSecondsFormatterForMMSSorHHMMSSorDDHHMMSS(j10);
                    if (Integer.parseInt(dateFormatterForDDHHMMSS) <= 99) {
                        HandleDDHHMMSSComposeUI(dateFormatterForDDHHMMSS, hoursFormatterForDDHHMMSS, minutesFormatterForDDHHMMSSorHHMMSS, secondsFormatterForMMSSorHHMMSSorDDHHMMSS, dayFlipController3, sFMiYaMK94T, 516096 & (i14 << 3), 0);
                    } else {
                        setVisible$storefront_release(false);
                    }
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    dayFlipController3 = dayFlipController2;
                    if (Intrinsics.areEqual(upperCase, TimerDateFormat.MINUTE.getFormat())) {
                        sFMiYaMK94T.rJCQt16(922313411);
                        String minutesFormatterForMMSS = timerUtils.getMinutesFormatterForMMSS(j10);
                        String secondsFormatterForMMSSorHHMMSSorDDHHMMSS2 = timerUtils.getSecondsFormatterForMMSSorHHMMSSorDDHHMMSS(j10);
                        if (Integer.parseInt(minutesFormatterForMMSS) <= 99) {
                            HandleMMSSComposeUI(minutesFormatterForMMSS, secondsFormatterForMMSSorHHMMSSorDDHHMMSS2, sFMiYaMK94T, (i14 >> 6) & 896);
                        } else {
                            setVisible$storefront_release(false);
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else if (Intrinsics.areEqual(upperCase, TimerDateFormat.SECOND.getFormat())) {
                        sFMiYaMK94T.rJCQt16(922822276);
                        String secondsFormatterForSS = timerUtils.getSecondsFormatterForSS(j10);
                        if (Integer.parseInt(secondsFormatterForSS) <= 99) {
                            HandleSSComposeUI(secondsFormatterForSS, sFMiYaMK94T, (i14 >> 9) & 112);
                        } else {
                            setVisible$storefront_release(false);
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(923161137);
                        String hoursFormatterForHHMMSS = timerUtils.getHoursFormatterForHHMMSS(j10);
                        String minutesFormatterForDDHHMMSSorHHMMSS2 = timerUtils.getMinutesFormatterForDDHHMMSSorHHMMSS(j10);
                        String secondsFormatterForMMSSorHHMMSSorDDHHMMSS3 = timerUtils.getSecondsFormatterForMMSSorHHMMSSorDDHHMMSS(j10);
                        if (Integer.parseInt(hoursFormatterForHHMMSS) <= 99) {
                            HandleHHMMSSComposeUI(hoursFormatterForHHMMSS, minutesFormatterForDDHHMMSSorHHMMSS2, secondsFormatterForMMSSorHHMMSSorDDHHMMSS3, sFMiYaMK94T, (i14 >> 3) & 7168);
                        } else {
                            setVisible$storefront_release(false);
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
                sFMiYaMK94T.dUI84();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            dayFlipController4 = dayFlipController3;
            j12 = j13;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.H8UuVVi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimerView.TimerDisplay_sW7UJKQ$lambda$10(this.njNibPNp, j10, j12, onClick, dayFlipController4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void dataBinding(String bgColor, String labelTextColor, boolean shouldShowLabel, String dateFormat, String expiryDate, int bannerHeight, boolean isRunning, CustomAction customAction, String digitBoxBgColor, String digitTextColor) {
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
        TimerUtils.timerLogs$storefront_release$default(TimerUtils.INSTANCE, null, "bgColor == " + bgColor + ", labelTextColor == " + labelTextColor + ", expiryDate == " + expiryDate + ", shouldShowLabel == " + shouldShowLabel + ", isRunning == " + isRunning, 1, null);
        this.bgColor = bgColor;
        this.labelTextColor = labelTextColor;
        this.shouldShowLabel = shouldShowLabel;
        this.expiryDate = expiryDate;
        this.dateFormat = dateFormat;
        this.bannerHeight = bannerHeight;
        setRunning(isRunning);
        this.customAction = customAction;
        this.digitBoxBgColor = digitBoxBgColor;
        this.digitTextColor = digitTextColor;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    /* JADX INFO: renamed from: isAttached, reason: from getter */
    public final boolean getIsAttached() {
        return this.isAttached;
    }

    public final boolean isRunning() {
        return ((Boolean) this.isRunning.getValue()).booleanValue();
    }

    public final boolean isVisible$storefront_release() {
        return ((Boolean) this.isVisible.getValue()).booleanValue();
    }

    public final void setAttached(boolean z10) {
        this.isAttached = z10;
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setRunning(boolean z10) {
        this.isRunning.setValue(Boolean.valueOf(z10));
    }

    public final void setVisible$storefront_release(boolean z10) {
        this.isVisible.setValue(Boolean.valueOf(z10));
    }

    public final void startRunning(boolean visible) {
        setRunning(true);
        setVisible$storefront_release(visible);
        TimerUtils.INSTANCE.timerLogs$storefront_release("TimerRunning", "start running inside compose");
    }

    public final void stopRunning() {
        setRunning(false);
        TimerUtils.INSTANCE.timerLogs$storefront_release("TimerRunning", "stop running inside compose");
    }

    public final void updateExpiryMillis(long newExpiryMillis) {
        this.expiryDate = SFDateUtils.INSTANCE.formatMillisToSFDate(newExpiryMillis);
        setRestartKey(getRestartKey() + 1);
        TimerUtils timerUtils = TimerUtils.INSTANCE;
        String str = this.expiryDate;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
            str = null;
        }
        timerUtils.timerLogs$storefront_release("TimerRunning", "expiry updated to " + str + " (millis=" + newExpiryMillis + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimerDisplay_sW7UJKQ$lambda$6$lambda$5(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
        Intrinsics.checkNotNullParameter(xR9Xco, YiyAhAFssd.JCFEqwoUmvJsB);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0218  */
    /* JADX WARN: Code duplicated, block: B:108:0x0225  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:86:0x015b  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:90:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d6  */
    public final void TimerApp(final Function0<Unit> onClick, Function0<Unit> function0, DayFlipController dayFlipController, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Function0<Unit> function1;
        int i13;
        DayFlipController dayFlipController2;
        int i14;
        int i15;
        boolean z11;
        int i16;
        int i17;
        int i18;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        FjjWA4N fjjWA4N;
        String str;
        boolean z12;
        boolean z13;
        Object objSgXstV2;
        FjjWA4N fjjWA4N2;
        Function0<Unit> function2;
        final DayFlipController dayFlipController3;
        final Function0<Unit> function3;
        String str2;
        long timeDifference;
        final boolean z14;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2019008650);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(onClick) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                function1 = function0;
                i12 |= sFMiYaMK94T.aNB31q(function1) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    dayFlipController2 = dayFlipController;
                    if (sFMiYaMK94T.mTWLV(dayFlipController2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        z11 = z10;
                        if (sFMiYaMK94T.rtsRj(z11)) {
                            i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i12 |= i16;
                    }
                    if ((i11 & 16) != 0) {
                        i12 |= 24576;
                    } else if ((i10 & 24576) == 0) {
                        if (sFMiYaMK94T.aNB31q(this)) {
                            i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i17 = 8192;
                        }
                        i12 |= i17;
                    }
                    i18 = i12;
                    if ((i18 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                        if (i19 != 0) {
                            function1 = null;
                        }
                        if (i13 != 0) {
                            dayFlipController2 = null;
                        }
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                        }
                        sFMiYaMK94T.rJCQt16(-764486141);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            TimerUtils timerUtils = TimerUtils.INSTANCE;
                            str2 = this.expiryDate;
                            if (str2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                                str2 = null;
                            }
                            timeDifference = timerUtils.getTimeDifference(str2) / ((long) 1000);
                            if (z11) {
                                timeDifference = Math.max(0L, timeDifference);
                            }
                            objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        TimerUtils timerUtils2 = TimerUtils.INSTANCE;
                        TimerUtils.timerLogs$storefront_release$default(timerUtils2, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                        TimerUtils.timerLogs$storefront_release$default(timerUtils2, null, "System " + System.currentTimeMillis(), 1, null);
                        TimerUtils.timerLogs$storefront_release$default(timerUtils2, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                        SFDateUtils.Companion companion = SFDateUtils.INSTANCE;
                        str = this.expiryDate;
                        if (str == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                            str = null;
                        }
                        TimerUtils.timerLogs$storefront_release$default(timerUtils2, null, "sfDateInUTCMillis(expiryDate) " + companion.sfDateInUTCMillis(str), 1, null);
                        timerUtils2.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                        Boolean boolValueOf = Boolean.valueOf(isRunning());
                        Integer numValueOf = Integer.valueOf(getRestartKey());
                        sFMiYaMK94T.rJCQt16(-764459894);
                        boolean zANB31q = sFMiYaMK94T.aNB31q(this);
                        if ((i18 & 7168) == 2048) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = zANB31q | z12 | ((i18 & 112) == 32);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (!z13 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                            fjjWA4N2 = fjjWA4N;
                            boolean z15 = z11;
                            Function0<Unit> function4 = function1;
                            TimerView$TimerApp$1$1 timerView$TimerApp$1$1 = new TimerView$TimerApp$1$1(this, z15, function4, fjjWA4N2, null);
                            z11 = z15;
                            function2 = function4;
                            sFMiYaMK94T.z3luKc(timerView$TimerApp$1$1);
                            objSgXstV2 = timerView$TimerApp$1$1;
                        } else {
                            z11 = z11;
                            fjjWA4N2 = fjjWA4N;
                            function2 = function1;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.osx7Pl0E(boolValueOf, numValueOf, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                        DayFlipController dayFlipController4 = dayFlipController2;
                        m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController4, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        dayFlipController3 = dayFlipController4;
                        function3 = function2;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        function3 = function1;
                        dayFlipController3 = dayFlipController2;
                    }
                    z14 = z11;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.VVpVRy
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TimerView.TimerApp$lambda$4(this.njNibPNp, onClick, function3, dayFlipController3, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 3072;
                z11 = z10;
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if (sFMiYaMK94T.aNB31q(this)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                i18 = i12;
                if ((i18 & 9363) == 9362) {
                    if (i19 != 0) {
                        function1 = null;
                    }
                    if (i13 != 0) {
                        dayFlipController2 = null;
                    }
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                    }
                    sFMiYaMK94T.rJCQt16(-764486141);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        TimerUtils timerUtils3 = TimerUtils.INSTANCE;
                        str2 = this.expiryDate;
                        if (str2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                            str2 = null;
                        }
                        timeDifference = timerUtils3.getTimeDifference(str2) / ((long) 1000);
                        if (z11) {
                            timeDifference = Math.max(0L, timeDifference);
                        }
                        objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    TimerUtils timerUtils4 = TimerUtils.INSTANCE;
                    TimerUtils.timerLogs$storefront_release$default(timerUtils4, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils4, null, "System " + System.currentTimeMillis(), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils4, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                    SFDateUtils.Companion companion2 = SFDateUtils.INSTANCE;
                    str = this.expiryDate;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str = null;
                    }
                    TimerUtils.timerLogs$storefront_release$default(timerUtils4, null, "sfDateInUTCMillis(expiryDate) " + companion2.sfDateInUTCMillis(str), 1, null);
                    timerUtils4.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                    Boolean boolValueOf2 = Boolean.valueOf(isRunning());
                    Integer numValueOf2 = Integer.valueOf(getRestartKey());
                    sFMiYaMK94T.rJCQt16(-764459894);
                    boolean zANB31q2 = sFMiYaMK94T.aNB31q(this);
                    if ((i18 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zANB31q2 | z12 | ((i18 & 112) == 32);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z13) {
                        fjjWA4N2 = fjjWA4N;
                        boolean z16 = z11;
                        Function0<Unit> function5 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$2 = new TimerView$TimerApp$1$1(this, z16, function5, fjjWA4N2, null);
                        z11 = z16;
                        function2 = function5;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$2);
                        objSgXstV2 = timerView$TimerApp$1$2;
                    } else {
                        fjjWA4N2 = fjjWA4N;
                        boolean z17 = z11;
                        Function0<Unit> function6 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$3 = new TimerView$TimerApp$1$1(this, z17, function6, fjjWA4N2, null);
                        z11 = z17;
                        function2 = function6;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$3);
                        objSgXstV2 = timerView$TimerApp$1$3;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(boolValueOf2, numValueOf2, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    DayFlipController dayFlipController5 = dayFlipController2;
                    m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController5, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    dayFlipController3 = dayFlipController5;
                    function3 = function2;
                } else {
                    if (i19 != 0) {
                        function1 = null;
                    }
                    if (i13 != 0) {
                        dayFlipController2 = null;
                    }
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                    }
                    sFMiYaMK94T.rJCQt16(-764486141);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        TimerUtils timerUtils5 = TimerUtils.INSTANCE;
                        str2 = this.expiryDate;
                        if (str2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                            str2 = null;
                        }
                        timeDifference = timerUtils5.getTimeDifference(str2) / ((long) 1000);
                        if (z11) {
                            timeDifference = Math.max(0L, timeDifference);
                        }
                        objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    TimerUtils timerUtils6 = TimerUtils.INSTANCE;
                    TimerUtils.timerLogs$storefront_release$default(timerUtils6, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils6, null, "System " + System.currentTimeMillis(), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils6, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                    SFDateUtils.Companion companion3 = SFDateUtils.INSTANCE;
                    str = this.expiryDate;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str = null;
                    }
                    TimerUtils.timerLogs$storefront_release$default(timerUtils6, null, "sfDateInUTCMillis(expiryDate) " + companion3.sfDateInUTCMillis(str), 1, null);
                    timerUtils6.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                    Boolean boolValueOf3 = Boolean.valueOf(isRunning());
                    Integer numValueOf3 = Integer.valueOf(getRestartKey());
                    sFMiYaMK94T.rJCQt16(-764459894);
                    boolean zANB31q3 = sFMiYaMK94T.aNB31q(this);
                    if ((i18 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zANB31q3 | z12 | ((i18 & 112) == 32);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z13) {
                        fjjWA4N2 = fjjWA4N;
                        boolean z18 = z11;
                        Function0<Unit> function7 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$4 = new TimerView$TimerApp$1$1(this, z18, function7, fjjWA4N2, null);
                        z11 = z18;
                        function2 = function7;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$4);
                        objSgXstV2 = timerView$TimerApp$1$4;
                    } else {
                        fjjWA4N2 = fjjWA4N;
                        boolean z19 = z11;
                        Function0<Unit> function8 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$5 = new TimerView$TimerApp$1$1(this, z19, function8, fjjWA4N2, null);
                        z11 = z19;
                        function2 = function8;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$5);
                        objSgXstV2 = timerView$TimerApp$1$5;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(boolValueOf3, numValueOf3, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    DayFlipController dayFlipController6 = dayFlipController2;
                    m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController6, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    dayFlipController3 = dayFlipController6;
                    function3 = function2;
                }
                z14 = z11;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.VVpVRy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TimerView.TimerApp$lambda$4(this.njNibPNp, onClick, function3, dayFlipController3, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            dayFlipController2 = dayFlipController;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if (sFMiYaMK94T.aNB31q(this)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                i18 = i12;
                if ((i18 & 9363) == 9362) {
                    if (i19 != 0) {
                        function1 = null;
                    }
                    if (i13 != 0) {
                        dayFlipController2 = null;
                    }
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                    }
                    sFMiYaMK94T.rJCQt16(-764486141);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        TimerUtils timerUtils7 = TimerUtils.INSTANCE;
                        str2 = this.expiryDate;
                        if (str2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                            str2 = null;
                        }
                        timeDifference = timerUtils7.getTimeDifference(str2) / ((long) 1000);
                        if (z11) {
                            timeDifference = Math.max(0L, timeDifference);
                        }
                        objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    TimerUtils timerUtils8 = TimerUtils.INSTANCE;
                    TimerUtils.timerLogs$storefront_release$default(timerUtils8, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils8, null, "System " + System.currentTimeMillis(), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils8, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                    SFDateUtils.Companion companion4 = SFDateUtils.INSTANCE;
                    str = this.expiryDate;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str = null;
                    }
                    TimerUtils.timerLogs$storefront_release$default(timerUtils8, null, "sfDateInUTCMillis(expiryDate) " + companion4.sfDateInUTCMillis(str), 1, null);
                    timerUtils8.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                    Boolean boolValueOf4 = Boolean.valueOf(isRunning());
                    Integer numValueOf4 = Integer.valueOf(getRestartKey());
                    sFMiYaMK94T.rJCQt16(-764459894);
                    boolean zANB31q4 = sFMiYaMK94T.aNB31q(this);
                    if ((i18 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zANB31q4 | z12 | ((i18 & 112) == 32);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z13) {
                        fjjWA4N2 = fjjWA4N;
                        boolean z110 = z11;
                        Function0<Unit> function9 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$6 = new TimerView$TimerApp$1$1(this, z110, function9, fjjWA4N2, null);
                        z11 = z110;
                        function2 = function9;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$6);
                        objSgXstV2 = timerView$TimerApp$1$6;
                    } else {
                        fjjWA4N2 = fjjWA4N;
                        boolean z111 = z11;
                        Function0<Unit> function10 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$7 = new TimerView$TimerApp$1$1(this, z111, function10, fjjWA4N2, null);
                        z11 = z111;
                        function2 = function10;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$7);
                        objSgXstV2 = timerView$TimerApp$1$7;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(boolValueOf4, numValueOf4, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    DayFlipController dayFlipController7 = dayFlipController2;
                    m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController7, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    dayFlipController3 = dayFlipController7;
                    function3 = function2;
                } else {
                    if (i19 != 0) {
                        function1 = null;
                    }
                    if (i13 != 0) {
                        dayFlipController2 = null;
                    }
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                    }
                    sFMiYaMK94T.rJCQt16(-764486141);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        TimerUtils timerUtils9 = TimerUtils.INSTANCE;
                        str2 = this.expiryDate;
                        if (str2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                            str2 = null;
                        }
                        timeDifference = timerUtils9.getTimeDifference(str2) / ((long) 1000);
                        if (z11) {
                            timeDifference = Math.max(0L, timeDifference);
                        }
                        objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    TimerUtils timerUtils10 = TimerUtils.INSTANCE;
                    TimerUtils.timerLogs$storefront_release$default(timerUtils10, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils10, null, "System " + System.currentTimeMillis(), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils10, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                    SFDateUtils.Companion companion5 = SFDateUtils.INSTANCE;
                    str = this.expiryDate;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str = null;
                    }
                    TimerUtils.timerLogs$storefront_release$default(timerUtils10, null, "sfDateInUTCMillis(expiryDate) " + companion5.sfDateInUTCMillis(str), 1, null);
                    timerUtils10.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                    Boolean boolValueOf5 = Boolean.valueOf(isRunning());
                    Integer numValueOf5 = Integer.valueOf(getRestartKey());
                    sFMiYaMK94T.rJCQt16(-764459894);
                    boolean zANB31q5 = sFMiYaMK94T.aNB31q(this);
                    if ((i18 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zANB31q5 | z12 | ((i18 & 112) == 32);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z13) {
                        fjjWA4N2 = fjjWA4N;
                        boolean z112 = z11;
                        Function0<Unit> function11 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$8 = new TimerView$TimerApp$1$1(this, z112, function11, fjjWA4N2, null);
                        z11 = z112;
                        function2 = function11;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$8);
                        objSgXstV2 = timerView$TimerApp$1$8;
                    } else {
                        fjjWA4N2 = fjjWA4N;
                        boolean z113 = z11;
                        Function0<Unit> function12 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$9 = new TimerView$TimerApp$1$1(this, z113, function12, fjjWA4N2, null);
                        z11 = z113;
                        function2 = function12;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$9);
                        objSgXstV2 = timerView$TimerApp$1$9;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(boolValueOf5, numValueOf5, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    DayFlipController dayFlipController8 = dayFlipController2;
                    m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController8, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    dayFlipController3 = dayFlipController8;
                    function3 = function2;
                }
                z14 = z11;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.VVpVRy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TimerView.TimerApp$lambda$4(this.njNibPNp, onClick, function3, dayFlipController3, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            z11 = z10;
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(this)) {
                    i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i17 = 8192;
                }
                i12 |= i17;
            }
            i18 = i12;
            if ((i18 & 9363) == 9362) {
                if (i19 != 0) {
                    function1 = null;
                }
                if (i13 != 0) {
                    dayFlipController2 = null;
                }
                if (i15 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                }
                sFMiYaMK94T.rJCQt16(-764486141);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    TimerUtils timerUtils11 = TimerUtils.INSTANCE;
                    str2 = this.expiryDate;
                    if (str2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str2 = null;
                    }
                    timeDifference = timerUtils11.getTimeDifference(str2) / ((long) 1000);
                    if (z11) {
                        timeDifference = Math.max(0L, timeDifference);
                    }
                    objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                TimerUtils timerUtils12 = TimerUtils.INSTANCE;
                TimerUtils.timerLogs$storefront_release$default(timerUtils12, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils12, null, "System " + System.currentTimeMillis(), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils12, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                SFDateUtils.Companion companion6 = SFDateUtils.INSTANCE;
                str = this.expiryDate;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                    str = null;
                }
                TimerUtils.timerLogs$storefront_release$default(timerUtils12, null, "sfDateInUTCMillis(expiryDate) " + companion6.sfDateInUTCMillis(str), 1, null);
                timerUtils12.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                Boolean boolValueOf6 = Boolean.valueOf(isRunning());
                Integer numValueOf6 = Integer.valueOf(getRestartKey());
                sFMiYaMK94T.rJCQt16(-764459894);
                boolean zANB31q6 = sFMiYaMK94T.aNB31q(this);
                if ((i18 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zANB31q6 | z12 | ((i18 & 112) == 32);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    fjjWA4N2 = fjjWA4N;
                    boolean z114 = z11;
                    Function0<Unit> function13 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$10 = new TimerView$TimerApp$1$1(this, z114, function13, fjjWA4N2, null);
                    z11 = z114;
                    function2 = function13;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$10);
                    objSgXstV2 = timerView$TimerApp$1$10;
                } else {
                    fjjWA4N2 = fjjWA4N;
                    boolean z115 = z11;
                    Function0<Unit> function14 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$11 = new TimerView$TimerApp$1$1(this, z115, function14, fjjWA4N2, null);
                    z11 = z115;
                    function2 = function14;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$11);
                    objSgXstV2 = timerView$TimerApp$1$11;
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.osx7Pl0E(boolValueOf6, numValueOf6, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                DayFlipController dayFlipController9 = dayFlipController2;
                m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController9, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                dayFlipController3 = dayFlipController9;
                function3 = function2;
            } else {
                if (i19 != 0) {
                    function1 = null;
                }
                if (i13 != 0) {
                    dayFlipController2 = null;
                }
                if (i15 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                }
                sFMiYaMK94T.rJCQt16(-764486141);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    TimerUtils timerUtils13 = TimerUtils.INSTANCE;
                    str2 = this.expiryDate;
                    if (str2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str2 = null;
                    }
                    timeDifference = timerUtils13.getTimeDifference(str2) / ((long) 1000);
                    if (z11) {
                        timeDifference = Math.max(0L, timeDifference);
                    }
                    objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                TimerUtils timerUtils14 = TimerUtils.INSTANCE;
                TimerUtils.timerLogs$storefront_release$default(timerUtils14, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils14, null, "System " + System.currentTimeMillis(), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils14, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                SFDateUtils.Companion companion7 = SFDateUtils.INSTANCE;
                str = this.expiryDate;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                    str = null;
                }
                TimerUtils.timerLogs$storefront_release$default(timerUtils14, null, "sfDateInUTCMillis(expiryDate) " + companion7.sfDateInUTCMillis(str), 1, null);
                timerUtils14.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                Boolean boolValueOf7 = Boolean.valueOf(isRunning());
                Integer numValueOf7 = Integer.valueOf(getRestartKey());
                sFMiYaMK94T.rJCQt16(-764459894);
                boolean zANB31q7 = sFMiYaMK94T.aNB31q(this);
                if ((i18 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zANB31q7 | z12 | ((i18 & 112) == 32);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    fjjWA4N2 = fjjWA4N;
                    boolean z116 = z11;
                    Function0<Unit> function15 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$12 = new TimerView$TimerApp$1$1(this, z116, function15, fjjWA4N2, null);
                    z11 = z116;
                    function2 = function15;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$12);
                    objSgXstV2 = timerView$TimerApp$1$12;
                } else {
                    fjjWA4N2 = fjjWA4N;
                    boolean z117 = z11;
                    Function0<Unit> function16 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$13 = new TimerView$TimerApp$1$1(this, z117, function16, fjjWA4N2, null);
                    z11 = z117;
                    function2 = function16;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$13);
                    objSgXstV2 = timerView$TimerApp$1$13;
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.osx7Pl0E(boolValueOf7, numValueOf7, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                DayFlipController dayFlipController10 = dayFlipController2;
                m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController10, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                dayFlipController3 = dayFlipController10;
                function3 = function2;
            }
            z14 = z11;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.VVpVRy
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimerView.TimerApp$lambda$4(this.njNibPNp, onClick, function3, dayFlipController3, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        function1 = function0;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                dayFlipController2 = dayFlipController;
                if (sFMiYaMK94T.mTWLV(dayFlipController2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if (sFMiYaMK94T.aNB31q(this)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                i18 = i12;
                if ((i18 & 9363) == 9362) {
                    if (i19 != 0) {
                        function1 = null;
                    }
                    if (i13 != 0) {
                        dayFlipController2 = null;
                    }
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                    }
                    sFMiYaMK94T.rJCQt16(-764486141);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        TimerUtils timerUtils15 = TimerUtils.INSTANCE;
                        str2 = this.expiryDate;
                        if (str2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                            str2 = null;
                        }
                        timeDifference = timerUtils15.getTimeDifference(str2) / ((long) 1000);
                        if (z11) {
                            timeDifference = Math.max(0L, timeDifference);
                        }
                        objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    TimerUtils timerUtils16 = TimerUtils.INSTANCE;
                    TimerUtils.timerLogs$storefront_release$default(timerUtils16, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils16, null, "System " + System.currentTimeMillis(), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils16, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                    SFDateUtils.Companion companion8 = SFDateUtils.INSTANCE;
                    str = this.expiryDate;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str = null;
                    }
                    TimerUtils.timerLogs$storefront_release$default(timerUtils16, null, "sfDateInUTCMillis(expiryDate) " + companion8.sfDateInUTCMillis(str), 1, null);
                    timerUtils16.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                    Boolean boolValueOf8 = Boolean.valueOf(isRunning());
                    Integer numValueOf8 = Integer.valueOf(getRestartKey());
                    sFMiYaMK94T.rJCQt16(-764459894);
                    boolean zANB31q8 = sFMiYaMK94T.aNB31q(this);
                    if ((i18 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zANB31q8 | z12 | ((i18 & 112) == 32);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z13) {
                        fjjWA4N2 = fjjWA4N;
                        boolean z118 = z11;
                        Function0<Unit> function17 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$14 = new TimerView$TimerApp$1$1(this, z118, function17, fjjWA4N2, null);
                        z11 = z118;
                        function2 = function17;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$14);
                        objSgXstV2 = timerView$TimerApp$1$14;
                    } else {
                        fjjWA4N2 = fjjWA4N;
                        boolean z119 = z11;
                        Function0<Unit> function18 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$15 = new TimerView$TimerApp$1$1(this, z119, function18, fjjWA4N2, null);
                        z11 = z119;
                        function2 = function18;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$15);
                        objSgXstV2 = timerView$TimerApp$1$15;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(boolValueOf8, numValueOf8, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    DayFlipController dayFlipController11 = dayFlipController2;
                    m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController11, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    dayFlipController3 = dayFlipController11;
                    function3 = function2;
                } else {
                    if (i19 != 0) {
                        function1 = null;
                    }
                    if (i13 != 0) {
                        dayFlipController2 = null;
                    }
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                    }
                    sFMiYaMK94T.rJCQt16(-764486141);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        TimerUtils timerUtils17 = TimerUtils.INSTANCE;
                        str2 = this.expiryDate;
                        if (str2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                            str2 = null;
                        }
                        timeDifference = timerUtils17.getTimeDifference(str2) / ((long) 1000);
                        if (z11) {
                            timeDifference = Math.max(0L, timeDifference);
                        }
                        objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    TimerUtils timerUtils18 = TimerUtils.INSTANCE;
                    TimerUtils.timerLogs$storefront_release$default(timerUtils18, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils18, null, "System " + System.currentTimeMillis(), 1, null);
                    TimerUtils.timerLogs$storefront_release$default(timerUtils18, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                    SFDateUtils.Companion companion9 = SFDateUtils.INSTANCE;
                    str = this.expiryDate;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str = null;
                    }
                    TimerUtils.timerLogs$storefront_release$default(timerUtils18, null, "sfDateInUTCMillis(expiryDate) " + companion9.sfDateInUTCMillis(str), 1, null);
                    timerUtils18.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                    Boolean boolValueOf9 = Boolean.valueOf(isRunning());
                    Integer numValueOf9 = Integer.valueOf(getRestartKey());
                    sFMiYaMK94T.rJCQt16(-764459894);
                    boolean zANB31q9 = sFMiYaMK94T.aNB31q(this);
                    if ((i18 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zANB31q9 | z12 | ((i18 & 112) == 32);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z13) {
                        fjjWA4N2 = fjjWA4N;
                        boolean z1110 = z11;
                        Function0<Unit> function19 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$16 = new TimerView$TimerApp$1$1(this, z1110, function19, fjjWA4N2, null);
                        z11 = z1110;
                        function2 = function19;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$16);
                        objSgXstV2 = timerView$TimerApp$1$16;
                    } else {
                        fjjWA4N2 = fjjWA4N;
                        boolean z1111 = z11;
                        Function0<Unit> function110 = function1;
                        TimerView$TimerApp$1$1 timerView$TimerApp$1$17 = new TimerView$TimerApp$1$1(this, z1111, function110, fjjWA4N2, null);
                        z11 = z1111;
                        function2 = function110;
                        sFMiYaMK94T.z3luKc(timerView$TimerApp$1$17);
                        objSgXstV2 = timerView$TimerApp$1$17;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(boolValueOf9, numValueOf9, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    DayFlipController dayFlipController12 = dayFlipController2;
                    m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController12, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    dayFlipController3 = dayFlipController12;
                    function3 = function2;
                }
                z14 = z11;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.VVpVRy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TimerView.TimerApp$lambda$4(this.njNibPNp, onClick, function3, dayFlipController3, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            z11 = z10;
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(this)) {
                    i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i17 = 8192;
                }
                i12 |= i17;
            }
            i18 = i12;
            if ((i18 & 9363) == 9362) {
                if (i19 != 0) {
                    function1 = null;
                }
                if (i13 != 0) {
                    dayFlipController2 = null;
                }
                if (i15 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                }
                sFMiYaMK94T.rJCQt16(-764486141);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    TimerUtils timerUtils19 = TimerUtils.INSTANCE;
                    str2 = this.expiryDate;
                    if (str2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str2 = null;
                    }
                    timeDifference = timerUtils19.getTimeDifference(str2) / ((long) 1000);
                    if (z11) {
                        timeDifference = Math.max(0L, timeDifference);
                    }
                    objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                TimerUtils timerUtils110 = TimerUtils.INSTANCE;
                TimerUtils.timerLogs$storefront_release$default(timerUtils110, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils110, null, "System " + System.currentTimeMillis(), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils110, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                SFDateUtils.Companion companion10 = SFDateUtils.INSTANCE;
                str = this.expiryDate;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                    str = null;
                }
                TimerUtils.timerLogs$storefront_release$default(timerUtils110, null, "sfDateInUTCMillis(expiryDate) " + companion10.sfDateInUTCMillis(str), 1, null);
                timerUtils110.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                Boolean boolValueOf10 = Boolean.valueOf(isRunning());
                Integer numValueOf10 = Integer.valueOf(getRestartKey());
                sFMiYaMK94T.rJCQt16(-764459894);
                boolean zANB31q10 = sFMiYaMK94T.aNB31q(this);
                if ((i18 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zANB31q10 | z12 | ((i18 & 112) == 32);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    fjjWA4N2 = fjjWA4N;
                    boolean z1112 = z11;
                    Function0<Unit> function111 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$18 = new TimerView$TimerApp$1$1(this, z1112, function111, fjjWA4N2, null);
                    z11 = z1112;
                    function2 = function111;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$18);
                    objSgXstV2 = timerView$TimerApp$1$18;
                } else {
                    fjjWA4N2 = fjjWA4N;
                    boolean z1113 = z11;
                    Function0<Unit> function112 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$19 = new TimerView$TimerApp$1$1(this, z1113, function112, fjjWA4N2, null);
                    z11 = z1113;
                    function2 = function112;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$19);
                    objSgXstV2 = timerView$TimerApp$1$19;
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.osx7Pl0E(boolValueOf10, numValueOf10, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                DayFlipController dayFlipController13 = dayFlipController2;
                m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController13, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                dayFlipController3 = dayFlipController13;
                function3 = function2;
            } else {
                if (i19 != 0) {
                    function1 = null;
                }
                if (i13 != 0) {
                    dayFlipController2 = null;
                }
                if (i15 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                }
                sFMiYaMK94T.rJCQt16(-764486141);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    TimerUtils timerUtils111 = TimerUtils.INSTANCE;
                    str2 = this.expiryDate;
                    if (str2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str2 = null;
                    }
                    timeDifference = timerUtils111.getTimeDifference(str2) / ((long) 1000);
                    if (z11) {
                        timeDifference = Math.max(0L, timeDifference);
                    }
                    objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                TimerUtils timerUtils112 = TimerUtils.INSTANCE;
                TimerUtils.timerLogs$storefront_release$default(timerUtils112, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils112, null, "System " + System.currentTimeMillis(), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils112, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                SFDateUtils.Companion companion11 = SFDateUtils.INSTANCE;
                str = this.expiryDate;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                    str = null;
                }
                TimerUtils.timerLogs$storefront_release$default(timerUtils112, null, "sfDateInUTCMillis(expiryDate) " + companion11.sfDateInUTCMillis(str), 1, null);
                timerUtils112.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                Boolean boolValueOf11 = Boolean.valueOf(isRunning());
                Integer numValueOf11 = Integer.valueOf(getRestartKey());
                sFMiYaMK94T.rJCQt16(-764459894);
                boolean zANB31q11 = sFMiYaMK94T.aNB31q(this);
                if ((i18 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zANB31q11 | z12 | ((i18 & 112) == 32);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    fjjWA4N2 = fjjWA4N;
                    boolean z1114 = z11;
                    Function0<Unit> function113 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$110 = new TimerView$TimerApp$1$1(this, z1114, function113, fjjWA4N2, null);
                    z11 = z1114;
                    function2 = function113;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$110);
                    objSgXstV2 = timerView$TimerApp$1$110;
                } else {
                    fjjWA4N2 = fjjWA4N;
                    boolean z1115 = z11;
                    Function0<Unit> function114 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$111 = new TimerView$TimerApp$1$1(this, z1115, function114, fjjWA4N2, null);
                    z11 = z1115;
                    function2 = function114;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$111);
                    objSgXstV2 = timerView$TimerApp$1$111;
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.osx7Pl0E(boolValueOf11, numValueOf11, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                DayFlipController dayFlipController14 = dayFlipController2;
                m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController14, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                dayFlipController3 = dayFlipController14;
                function3 = function2;
            }
            z14 = z11;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.VVpVRy
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimerView.TimerApp$lambda$4(this.njNibPNp, onClick, function3, dayFlipController3, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        dayFlipController2 = dayFlipController;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i16;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(this)) {
                    i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i17 = 8192;
                }
                i12 |= i17;
            }
            i18 = i12;
            if ((i18 & 9363) == 9362) {
                if (i19 != 0) {
                    function1 = null;
                }
                if (i13 != 0) {
                    dayFlipController2 = null;
                }
                if (i15 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                }
                sFMiYaMK94T.rJCQt16(-764486141);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    TimerUtils timerUtils113 = TimerUtils.INSTANCE;
                    str2 = this.expiryDate;
                    if (str2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str2 = null;
                    }
                    timeDifference = timerUtils113.getTimeDifference(str2) / ((long) 1000);
                    if (z11) {
                        timeDifference = Math.max(0L, timeDifference);
                    }
                    objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                TimerUtils timerUtils114 = TimerUtils.INSTANCE;
                TimerUtils.timerLogs$storefront_release$default(timerUtils114, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils114, null, "System " + System.currentTimeMillis(), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils114, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                SFDateUtils.Companion companion12 = SFDateUtils.INSTANCE;
                str = this.expiryDate;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                    str = null;
                }
                TimerUtils.timerLogs$storefront_release$default(timerUtils114, null, "sfDateInUTCMillis(expiryDate) " + companion12.sfDateInUTCMillis(str), 1, null);
                timerUtils114.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                Boolean boolValueOf12 = Boolean.valueOf(isRunning());
                Integer numValueOf12 = Integer.valueOf(getRestartKey());
                sFMiYaMK94T.rJCQt16(-764459894);
                boolean zANB31q12 = sFMiYaMK94T.aNB31q(this);
                if ((i18 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zANB31q12 | z12 | ((i18 & 112) == 32);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    fjjWA4N2 = fjjWA4N;
                    boolean z1116 = z11;
                    Function0<Unit> function115 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$112 = new TimerView$TimerApp$1$1(this, z1116, function115, fjjWA4N2, null);
                    z11 = z1116;
                    function2 = function115;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$112);
                    objSgXstV2 = timerView$TimerApp$1$112;
                } else {
                    fjjWA4N2 = fjjWA4N;
                    boolean z1117 = z11;
                    Function0<Unit> function116 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$113 = new TimerView$TimerApp$1$1(this, z1117, function116, fjjWA4N2, null);
                    z11 = z1117;
                    function2 = function116;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$113);
                    objSgXstV2 = timerView$TimerApp$1$113;
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.osx7Pl0E(boolValueOf12, numValueOf12, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                DayFlipController dayFlipController15 = dayFlipController2;
                m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController15, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                dayFlipController3 = dayFlipController15;
                function3 = function2;
            } else {
                if (i19 != 0) {
                    function1 = null;
                }
                if (i13 != 0) {
                    dayFlipController2 = null;
                }
                if (i15 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
                }
                sFMiYaMK94T.rJCQt16(-764486141);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    TimerUtils timerUtils115 = TimerUtils.INSTANCE;
                    str2 = this.expiryDate;
                    if (str2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                        str2 = null;
                    }
                    timeDifference = timerUtils115.getTimeDifference(str2) / ((long) 1000);
                    if (z11) {
                        timeDifference = Math.max(0L, timeDifference);
                    }
                    objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                TimerUtils timerUtils116 = TimerUtils.INSTANCE;
                TimerUtils.timerLogs$storefront_release$default(timerUtils116, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils116, null, "System " + System.currentTimeMillis(), 1, null);
                TimerUtils.timerLogs$storefront_release$default(timerUtils116, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
                SFDateUtils.Companion companion13 = SFDateUtils.INSTANCE;
                str = this.expiryDate;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                    str = null;
                }
                TimerUtils.timerLogs$storefront_release$default(timerUtils116, null, "sfDateInUTCMillis(expiryDate) " + companion13.sfDateInUTCMillis(str), 1, null);
                timerUtils116.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
                Boolean boolValueOf13 = Boolean.valueOf(isRunning());
                Integer numValueOf13 = Integer.valueOf(getRestartKey());
                sFMiYaMK94T.rJCQt16(-764459894);
                boolean zANB31q13 = sFMiYaMK94T.aNB31q(this);
                if ((i18 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zANB31q13 | z12 | ((i18 & 112) == 32);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    fjjWA4N2 = fjjWA4N;
                    boolean z1118 = z11;
                    Function0<Unit> function117 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$114 = new TimerView$TimerApp$1$1(this, z1118, function117, fjjWA4N2, null);
                    z11 = z1118;
                    function2 = function117;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$114);
                    objSgXstV2 = timerView$TimerApp$1$114;
                } else {
                    fjjWA4N2 = fjjWA4N;
                    boolean z1119 = z11;
                    Function0<Unit> function118 = function1;
                    TimerView$TimerApp$1$1 timerView$TimerApp$1$115 = new TimerView$TimerApp$1$1(this, z1119, function118, fjjWA4N2, null);
                    z11 = z1119;
                    function2 = function118;
                    sFMiYaMK94T.z3luKc(timerView$TimerApp$1$115);
                    objSgXstV2 = timerView$TimerApp$1$115;
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.osx7Pl0E(boolValueOf13, numValueOf13, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                DayFlipController dayFlipController16 = dayFlipController2;
                m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController16, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                dayFlipController3 = dayFlipController16;
                function3 = function2;
            }
            z14 = z11;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.VVpVRy
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimerView.TimerApp$lambda$4(this.njNibPNp, onClick, function3, dayFlipController3, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        z11 = z10;
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(this)) {
                i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i17 = 8192;
            }
            i12 |= i17;
        }
        i18 = i12;
        if ((i18 & 9363) == 9362) {
            if (i19 != 0) {
                function1 = null;
            }
            if (i13 != 0) {
                dayFlipController2 = null;
            }
            if (i15 != 0) {
                z11 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
            }
            sFMiYaMK94T.rJCQt16(-764486141);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                TimerUtils timerUtils117 = TimerUtils.INSTANCE;
                str2 = this.expiryDate;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                    str2 = null;
                }
                timeDifference = timerUtils117.getTimeDifference(str2) / ((long) 1000);
                if (z11) {
                    timeDifference = Math.max(0L, timeDifference);
                }
                objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            TimerUtils timerUtils118 = TimerUtils.INSTANCE;
            TimerUtils.timerLogs$storefront_release$default(timerUtils118, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
            TimerUtils.timerLogs$storefront_release$default(timerUtils118, null, "System " + System.currentTimeMillis(), 1, null);
            TimerUtils.timerLogs$storefront_release$default(timerUtils118, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
            SFDateUtils.Companion companion14 = SFDateUtils.INSTANCE;
            str = this.expiryDate;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                str = null;
            }
            TimerUtils.timerLogs$storefront_release$default(timerUtils118, null, "sfDateInUTCMillis(expiryDate) " + companion14.sfDateInUTCMillis(str), 1, null);
            timerUtils118.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
            Boolean boolValueOf14 = Boolean.valueOf(isRunning());
            Integer numValueOf14 = Integer.valueOf(getRestartKey());
            sFMiYaMK94T.rJCQt16(-764459894);
            boolean zANB31q14 = sFMiYaMK94T.aNB31q(this);
            if ((i18 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = zANB31q14 | z12 | ((i18 & 112) == 32);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z13) {
                fjjWA4N2 = fjjWA4N;
                boolean z11110 = z11;
                Function0<Unit> function119 = function1;
                TimerView$TimerApp$1$1 timerView$TimerApp$1$116 = new TimerView$TimerApp$1$1(this, z11110, function119, fjjWA4N2, null);
                z11 = z11110;
                function2 = function119;
                sFMiYaMK94T.z3luKc(timerView$TimerApp$1$116);
                objSgXstV2 = timerView$TimerApp$1$116;
            } else {
                fjjWA4N2 = fjjWA4N;
                boolean z11111 = z11;
                Function0<Unit> function1110 = function1;
                TimerView$TimerApp$1$1 timerView$TimerApp$1$117 = new TimerView$TimerApp$1$1(this, z11111, function1110, fjjWA4N2, null);
                z11 = z11111;
                function2 = function1110;
                sFMiYaMK94T.z3luKc(timerView$TimerApp$1$117);
                objSgXstV2 = timerView$TimerApp$1$117;
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.osx7Pl0E(boolValueOf14, numValueOf14, (Function2) objSgXstV2, sFMiYaMK94T, 0);
            DayFlipController dayFlipController17 = dayFlipController2;
            m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController17, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            dayFlipController3 = dayFlipController17;
            function3 = function2;
        } else {
            if (i19 != 0) {
                function1 = null;
            }
            if (i13 != 0) {
                dayFlipController2 = null;
            }
            if (i15 != 0) {
                z11 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2019008650, i18, -1, "net.one97.storefront.view.customviews.TimerView.TimerApp (TimerView.kt:121)");
            }
            sFMiYaMK94T.rJCQt16(-764486141);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                TimerUtils timerUtils119 = TimerUtils.INSTANCE;
                str2 = this.expiryDate;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                    str2 = null;
                }
                timeDifference = timerUtils119.getTimeDifference(str2) / ((long) 1000);
                if (z11) {
                    timeDifference = Math.max(0L, timeDifference);
                }
                objSgXstV = AWBQ0Hz.ivfTYNl(Long.valueOf(timeDifference), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            TimerUtils timerUtils1110 = TimerUtils.INSTANCE;
            TimerUtils.timerLogs$storefront_release$default(timerUtils1110, null, "timeInSeconds " + TimerApp$lambda$1(fjjWA4N), 1, null);
            TimerUtils.timerLogs$storefront_release$default(timerUtils1110, null, "System " + System.currentTimeMillis(), 1, null);
            TimerUtils.timerLogs$storefront_release$default(timerUtils1110, null, pdEt.DMSF + SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse(), 1, null);
            SFDateUtils.Companion companion15 = SFDateUtils.INSTANCE;
            str = this.expiryDate;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
                str = null;
            }
            TimerUtils.timerLogs$storefront_release$default(timerUtils1110, null, "sfDateInUTCMillis(expiryDate) " + companion15.sfDateInUTCMillis(str), 1, null);
            timerUtils1110.timerLogs$storefront_release("TimerVisibility ", "Before::::::: isVisible " + isVisible$storefront_release() + " and isRunning " + isRunning());
            Boolean boolValueOf15 = Boolean.valueOf(isRunning());
            Integer numValueOf15 = Integer.valueOf(getRestartKey());
            sFMiYaMK94T.rJCQt16(-764459894);
            boolean zANB31q15 = sFMiYaMK94T.aNB31q(this);
            if ((i18 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = zANB31q15 | z12 | ((i18 & 112) == 32);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z13) {
                fjjWA4N2 = fjjWA4N;
                boolean z11112 = z11;
                Function0<Unit> function1111 = function1;
                TimerView$TimerApp$1$1 timerView$TimerApp$1$118 = new TimerView$TimerApp$1$1(this, z11112, function1111, fjjWA4N2, null);
                z11 = z11112;
                function2 = function1111;
                sFMiYaMK94T.z3luKc(timerView$TimerApp$1$118);
                objSgXstV2 = timerView$TimerApp$1$118;
            } else {
                fjjWA4N2 = fjjWA4N;
                boolean z11113 = z11;
                Function0<Unit> function1112 = function1;
                TimerView$TimerApp$1$1 timerView$TimerApp$1$119 = new TimerView$TimerApp$1$1(this, z11113, function1112, fjjWA4N2, null);
                z11 = z11113;
                function2 = function1112;
                sFMiYaMK94T.z3luKc(timerView$TimerApp$1$119);
                objSgXstV2 = timerView$TimerApp$1$119;
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.osx7Pl0E(boolValueOf15, numValueOf15, (Function2) objSgXstV2, sFMiYaMK94T, 0);
            DayFlipController dayFlipController18 = dayFlipController2;
            m2058TimerDisplaysW7UJKQ(TimerApp$lambda$1(fjjWA4N2), 0L, onClick, dayFlipController18, sFMiYaMK94T, ((i18 << 6) & 896) | ((i18 << 3) & 7168) | (57344 & i18), 2);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            dayFlipController3 = dayFlipController18;
            function3 = function2;
        }
        z14 = z11;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimerView.TimerApp$lambda$4(this.njNibPNp, onClick, function3, dayFlipController3, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Digit$lambda$29$lambda$28$lambda$23$lambda$22$lambda$21(int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Digit$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(int i10) {
        return i10;
    }
}
