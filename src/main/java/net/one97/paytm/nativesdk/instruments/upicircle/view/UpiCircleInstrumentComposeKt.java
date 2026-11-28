package net.one97.paytm.nativesdk.instruments.upicircle.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.RadioButton;
import androidx.compose.foundation.Kuh1mAB7;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.I1KGSb0S;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.material3.Qq2TyU2J;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.text.GMtmhHQ;
import androidx.compose.ui.text.IMpOqqn;
import androidx.compose.ui.text.PGzD6265;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.ZKBAd;
import com.paytm.network.utils.RedirectTrail;
import fxz8mb.Jg4Z0Io9;
import fxz8mb.XR9Xco;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.instruments.upicircle.viewmodel.UpiCircleInstrumentBlockingUi;
import net.one97.paytm.nativesdk.instruments.upicircle.viewmodel.UpiCircleInstrumentUiState;
import net.one97.paytm.nativesdk.util.ImageLoaderHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a9\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001aq\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b \u0010!\u001aA\u0010(\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b&\u0010'\u001a\u0019\u0010)\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010+\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b+\u0010*\u001a\u0017\u0010.\u001a\u00020$2\u0006\u0010-\u001a\u00020,H\u0003¢\u0006\u0004\b.\u0010/\u001a\u000f\u00100\u001a\u00020\u0003H\u0007¢\u0006\u0004\b0\u00101\u001a\u000f\u00102\u001a\u00020\u0003H\u0007¢\u0006\u0004\b2\u00101\"\u0014\u00103\u001a\u00020,8\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00105\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106\"\u0014\u00107\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00106\"\u0014\u00108\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109\"\u0014\u0010:\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109\"\u0014\u0010;\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00109\"\u0014\u0010<\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00109\"\u001a\u0010>\u001a\u00020=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A¨\u0006C²\u0006\u0012\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\nX\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentUiState;", "uiState", "Lkotlin/Function0;", "", "onRowClick", "", "showLastUsed", "showBhimIcon", "UpiCircleInstrumentSection", "(Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentUiState;Lkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/SFMiYa;II)V", "", "title", "availableLimit", "avatarUrl", SDKConstants.SELECTED, "Landroidx/compose/ui/JQAVH;", "modifier", "rowInteractionEnabled", "tightBottomPaddingBeforeSupplementary", "UpiCircleInstrumentRow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/JQAVH;ZZZZLandroidx/compose/runtime/SFMiYa;II)V", "UpiCircleInstrumentRadio", "(ZLandroidx/compose/ui/JQAVH;Landroidx/compose/runtime/SFMiYa;II)V", "message", "type", "UpiCircleSupplementaryMessage", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/JQAVH;Landroidx/compose/runtime/SFMiYa;II)V", "Lfxz8mb/GU39Hcg;", "upiCircleTextStartInset", "(Landroidx/compose/runtime/SFMiYa;I)F", "Landroid/content/Context;", "context", "UpiCircleAvatar", "(Landroid/content/Context;Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "Landroidx/compose/ui/graphics/ANa7XE;", "titleColor", "Lfxz8mb/Jg4Z0Io9;", "titleFontSize", "PackedTitleWithBadge-l0-w7l0", "(Ljava/lang/String;JJZZLandroidx/compose/ui/JQAVH;Landroidx/compose/runtime/SFMiYa;II)V", "PackedTitleWithBadge", "BhimUpiIcon", "(Landroidx/compose/ui/JQAVH;Landroidx/compose/runtime/SFMiYa;II)V", "LastUsedBadge", "", "dimenId", "fontSizeDimenSp", "(ILandroidx/compose/runtime/SFMiYa;I)J", "UpiCircleInstrumentRowSelectedPreview", "(Landroidx/compose/runtime/SFMiYa;I)V", "UpiCircleInstrumentRowUnselectedPreview", "TITLE_MAX_LINES", "I", "INLINE_ID_BHIM", "Ljava/lang/String;", "INLINE_ID_LAST_USED", "BHIM_ICON_SLOT", "J", "LAST_USED_SLOT_WIDTH", "LAST_USED_SLOT_HEIGHT", "LAST_USED_BADGE_TEXT_SIZE", "Landroidx/compose/ui/text/ZTkvew3;", "lastUsedBadgeTextStyle", "Landroidx/compose/ui/text/ZTkvew3;", "getLastUsedBadgeTextStyle", "()Landroidx/compose/ui/text/ZTkvew3;", "latestClick", "nativesdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UpiCircleInstrumentComposeKt {
    private static final String INLINE_ID_BHIM = "bhim_upi";
    private static final String INLINE_ID_LAST_USED = "last_used";
    private static final long LAST_USED_BADGE_TEXT_SIZE;
    private static final int TITLE_MAX_LINES = 3;
    private static final ZTkvew3 lastUsedBadgeTextStyle;
    private static final long BHIM_ICON_SLOT = XR9Xco.zDWsfFRp(1.25d);
    private static final long LAST_USED_SLOT_WIDTH = XR9Xco.osx7Pl0E(4);
    private static final long LAST_USED_SLOT_HEIGHT = XR9Xco.zDWsfFRp(1.25d);

    static {
        long jRjljd6i = XR9Xco.rjljd6i(10);
        LAST_USED_BADGE_TEXT_SIZE = jRjljd6i;
        XR9Xco.aXYSYCVY(jRjljd6i);
        long jQ1ORKN = XR9Xco.q1ORKN(Jg4Z0Io9.osx7Pl0E(jRjljd6i), Jg4Z0Io9.oZ7qYn(jRjljd6i) * 1.4f);
        lastUsedBadgeTextStyle = new ZTkvew3(0L, jRjljd6i, ZKBAd.vo5p9AUA.dUI84(), null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, XR9Xco.zDWsfFRp(0.02d), null, null, null, 0L, null, null, null, 0, 0, jQ1ORKN, null, new GMtmhHQ(false), new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15073113, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BhimUpiIcon(final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1688485589);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1688485589, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.BhimUpiIcon (UpiCircleInstrumentCompose.kt:499)");
            }
            Qq2TyU2J.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.ic_bhim_upi_fgm, sFMiYaMK94T, 0), null, Wg91SLQ.osx7Pl0E(jqavh, 0.0f, 1, null), ANa7XE.aXYSYCVY.osx7Pl0E(), sFMiYaMK94T, 3120, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.NUIvmoc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiCircleInstrumentComposeKt.BhimUpiIcon$lambda$35(jqavh, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BhimUpiIcon$lambda$35(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        BhimUpiIcon(jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LastUsedBadge(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1672870562);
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
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1672870562, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.LastUsedBadge (UpiCircleInstrumentCompose.kt:516)");
            }
            SafeColors safeColors = SafeColors.INSTANCE;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavh4, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.backgroundPrimaryWeak, R.color.pg_background_primary_weak, sFMiYaMK94T, 384), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(UpiCircleRowMetrics.INSTANCE.getLastUsedBadgeCornerRadius(), sFMiYaMK94T, 6)));
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            String string = ((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())).getString(R.string.pg_last_used);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ZTkvew3 zTkvew3 = lastUsedBadgeTextStyle;
            long jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium, sFMiYaMK94T, 384);
            jqavh3 = jqavh4;
            sFMiYa2 = sFMiYaMK94T;
            IvVqPzQ.aXYSYCVY(string, null, jM1963colorwmQWz5c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, zTkvew3, sFMiYa2, 0, 1575936, 57338);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiCircleInstrumentComposeKt.LastUsedBadge$lambda$37(jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LastUsedBadge$lambda$37(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        LastUsedBadge(jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: PackedTitleWithBadge-l0-w7l0, reason: not valid java name */
    private static final void m1972PackedTitleWithBadgel0w7l0(final String str, final long j10, final long j11, final boolean z10, final boolean z11, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        long j12;
        long j13;
        final androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1707325304);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            j12 = j10;
        } else {
            j12 = j10;
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.bsO5Vo(j12) ? 32 : 16;
            }
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
            j13 = j11;
        } else {
            j13 = j11;
            if ((i10 & 384) == 0) {
                i12 |= sFMiYaMK94T.bsO5Vo(j13) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        int i13 = i11 & 32;
        if (i13 != 0) {
            i12 |= 196608;
            jqavh2 = jqavh;
        } else {
            jqavh2 = jqavh;
            if ((i10 & 196608) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 131072 : 65536;
            }
        }
        if ((i12 & 74899) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            androidx.compose.ui.JQAVH jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1707325304, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.PackedTitleWithBadge (UpiCircleInstrumentCompose.kt:413)");
            }
            sFMiYaMK94T.rJCQt16(-1311414211);
            int i14 = i12 & 7168;
            int i15 = i12 & 57344;
            boolean z12 = (i15 == 16384) | (i14 == 2048);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            int i16 = i12;
            if (z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                if (z10) {
                    long j14 = BHIM_ICON_SLOT;
                    mapCreateMapBuilder.put(INLINE_ID_BHIM, new androidx.compose.foundation.text.Gyx10a(new IMpOqqn(j14, j14, PGzD6265.eszJ2B0a.eLbhX59K(), null), ComposableSingletons$UpiCircleInstrumentComposeKt.INSTANCE.m1966getLambda1$nativesdk_release()));
                }
                if (z11) {
                    mapCreateMapBuilder.put(INLINE_ID_LAST_USED, new androidx.compose.foundation.text.Gyx10a(new IMpOqqn(LAST_USED_SLOT_WIDTH, LAST_USED_SLOT_HEIGHT, PGzD6265.eszJ2B0a.eLbhX59K(), null), ComposableSingletons$UpiCircleInstrumentComposeKt.INSTANCE.m1967getLambda2$nativesdk_release()));
                }
                objSgXstV = MapsKt.build(mapCreateMapBuilder);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Map map = (Map) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1311390283);
            boolean z13 = (i14 == 2048) | ((i16 & 14) == 4) | (i15 == 16384);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z13 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                mY3jR.zPJpxWz(str);
                if (z10) {
                    mY3jR.append(' ');
                    androidx.compose.foundation.text.NUIvmoc.eszJ2B0a(mY3jR, INLINE_ID_BHIM, "[BHIM UPI]");
                }
                if (z11) {
                    mY3jR.append(' ');
                    androidx.compose.foundation.text.NUIvmoc.eszJ2B0a(mY3jR, INLINE_ID_LAST_USED, "[Last Used]");
                }
                objSgXstV2 = mY3jR.rJCQt16();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            int i17 = i16 << 3;
            sFMiYa2 = sFMiYaMK94T;
            IvVqPzQ.eLbhX59K((androidx.compose.ui.text.LNd998w) objSgXstV2, jqavh3, j12, j13, null, ZKBAd.vo5p9AUA.dUI84(), androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), XR9Xco.zDWsfFRp(0.03d), null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 3, 0, map, null, null, sFMiYa2, ((i16 >> 12) & 112) | 12779520 | (i17 & 896) | (i17 & 7168), 3120, 218896);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.VI3TfJlk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiCircleInstrumentComposeKt.PackedTitleWithBadge_l0_w7l0$lambda$34(str, j10, j11, z10, z11, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackedTitleWithBadge_l0_w7l0$lambda$34(String str, long j10, long j11, boolean z10, boolean z11, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        m1972PackedTitleWithBadgel0w7l0(str, j10, j11, z10, z11, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    private static final void UpiCircleAvatar(final Context context, final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1809406738);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(context) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1809406738, i11, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleAvatar (UpiCircleInstrumentCompose.kt:334)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(Db8eU7XV.uYRSwDm(mY3jR, 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null), yse280u.XbU7b.eszJ2B0a(UpiCircleRowMetrics.INSTANCE.getAvatarContainerSize(), sFMiYaMK94T, 6)), r11p5ikb.GU39Hcg.oZ7qYn());
            SafeColors safeColors = SafeColors.INSTANCE;
            int i12 = Kc.AAnYcst.backgroundUniversalLight;
            int i13 = R.color.pg_background_universal_light;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhEszJ2B0a, safeColors.m1963colorwmQWz5c(i12, i13, sFMiYaMK94T, 384), null, 2, null);
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1692321074);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleAvatar$lambda$28$lambda$25$lambda$24((Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function1 function1 = (Function1) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZPJpxWz = Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_32dp, sFMiYaMK94T, 0)), r11p5ikb.GU39Hcg.oZ7qYn()), safeColors.m1963colorwmQWz5c(i12, i13, sFMiYaMK94T, 384), null, 2, null), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_2dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(1692343651);
            boolean zANB31q = sFMiYaMK94T.aNB31q(context) | ((i11 & 112) == 32);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleAvatar$lambda$28$lambda$27$lambda$26(str, context, (ImageView) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function1, jqavhZPJpxWz, (Function1) objSgXstV2, sFMiYaMK94T, 6, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.Lx1jI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiCircleInstrumentComposeKt.UpiCircleAvatar$lambda$29(context, str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView UpiCircleAvatar$lambda$28$lambda$25$lambda$24(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ImageView imageView = new ImageView(ctx);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImportantForAccessibility(4);
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpiCircleAvatar$lambda$28$lambda$27$lambda$26(String str, Context context, ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (str == null || str.length() == 0) {
            imageView.setImageResource(R.drawable.ic_bank_default_icon);
        } else {
            ImageLoaderHelper.INSTANCE.with(context).load(str).placeholder(Integer.valueOf(R.drawable.ic_bank_default_icon)).cacheType(B7.AAnYcst.AUTOMATIC).into(imageView);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpiCircleAvatar$lambda$29(Context context, String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        UpiCircleAvatar(context, str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    private static final void UpiCircleInstrumentRadio(final boolean z10, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.JQAVH jqavh2;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        boolean z11;
        Object objSgXstV2;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1706218428);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1706218428, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentRadio (UpiCircleInstrumentCompose.kt:264)");
                }
                sFMiYaMK94T.rJCQt16(1650832312);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRadio$lambda$17$lambda$16((Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                Function1 function1 = (Function1) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(jqavh2, 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_2dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null);
                androidx.compose.ui.JQAVH jqavh3 = jqavh2;
                sFMiYaMK94T.rJCQt16(1650848373);
                z11 = (i12 & 14) == 4;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z11 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRadio$lambda$19$lambda$18(z10, (RadioButton) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function1, jqavhUYRSwDm, (Function1) objSgXstV2, sFMiYaMK94T, 6, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh3;
            } else {
                sFMiYaMK94T.qLLw0g();
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRadio$lambda$20(z10, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i12 & 19) == 18) {
            if (i13 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1706218428, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentRadio (UpiCircleInstrumentCompose.kt:264)");
            }
            sFMiYaMK94T.rJCQt16(1650832312);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRadio$lambda$17$lambda$16((Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function1 function2 = (Function1) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = Db8eU7XV.uYRSwDm(jqavh2, 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_2dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null);
            androidx.compose.ui.JQAVH jqavh4 = jqavh2;
            sFMiYaMK94T.rJCQt16(1650848373);
            if ((i12 & 14) == 4) {
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRadio$lambda$19$lambda$18(z10, (RadioButton) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRadio$lambda$19$lambda$18(z10, (RadioButton) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function2, jqavhUYRSwDm2, (Function1) objSgXstV2, sFMiYaMK94T, 6, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh4;
        } else {
            if (i13 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1706218428, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentRadio (UpiCircleInstrumentCompose.kt:264)");
            }
            sFMiYaMK94T.rJCQt16(1650832312);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRadio$lambda$17$lambda$16((Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function1 function3 = (Function1) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = Db8eU7XV.uYRSwDm(jqavh2, 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_2dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null);
            androidx.compose.ui.JQAVH jqavh5 = jqavh2;
            sFMiYaMK94T.rJCQt16(1650848373);
            if ((i12 & 14) == 4) {
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRadio$lambda$19$lambda$18(z10, (RadioButton) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRadio$lambda$19$lambda$18(z10, (RadioButton) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function3, jqavhUYRSwDm3, (Function1) objSgXstV2, sFMiYaMK94T, 6, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh5;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.HicDZW
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRadio$lambda$20(z10, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RadioButton UpiCircleInstrumentRadio$lambda$17$lambda$16(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        RadioButton radioButton = new RadioButton(ctx);
        radioButton.setBackgroundResource(R.color.transparent);
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(ctx, R.drawable.radio_drawable);
        if (drawableOsx7Pl0E != null) {
            radioButton.setButtonDrawable(drawableOsx7Pl0E);
        }
        radioButton.setClickable(false);
        radioButton.setFocusable(true);
        radioButton.setImportantForAccessibility(4);
        return radioButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpiCircleInstrumentRadio$lambda$19$lambda$18(boolean z10, RadioButton it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        it2.setChecked(z10);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpiCircleInstrumentRadio$lambda$20(boolean z10, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        UpiCircleInstrumentRadio(z10, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0169  */
    /* JADX WARN: Code duplicated, block: B:113:0x016c  */
    /* JADX WARN: Code duplicated, block: B:115:0x016f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0172  */
    /* JADX WARN: Code duplicated, block: B:118:0x0176  */
    /* JADX WARN: Code duplicated, block: B:119:0x0179  */
    /* JADX WARN: Code duplicated, block: B:121:0x017d  */
    /* JADX WARN: Code duplicated, block: B:122:0x017f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0182  */
    /* JADX WARN: Code duplicated, block: B:125:0x0184  */
    /* JADX WARN: Code duplicated, block: B:128:0x018c  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:136:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01de  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:151:0x022a  */
    /* JADX WARN: Code duplicated, block: B:152:0x022d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0238  */
    /* JADX WARN: Code duplicated, block: B:156:0x0242  */
    /* JADX WARN: Code duplicated, block: B:159:0x0280  */
    /* JADX WARN: Code duplicated, block: B:162:0x028c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0290  */
    /* JADX WARN: Code duplicated, block: B:166:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:168:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:171:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:173:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:176:0x0311  */
    /* JADX WARN: Code duplicated, block: B:178:0x0323  */
    /* JADX WARN: Code duplicated, block: B:181:0x034f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0355  */
    /* JADX WARN: Code duplicated, block: B:185:0x0375  */
    /* JADX WARN: Code duplicated, block: B:188:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:191:0x03af  */
    /* JADX WARN: Code duplicated, block: B:192:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:195:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:197:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:200:0x0440  */
    /* JADX WARN: Code duplicated, block: B:203:0x044c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0450  */
    /* JADX WARN: Code duplicated, block: B:207:0x046f  */
    /* JADX WARN: Code duplicated, block: B:209:0x047d  */
    /* JADX WARN: Code duplicated, block: B:212:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:215:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:216:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:219:0x050b  */
    /* JADX WARN: Code duplicated, block: B:221:0x0519  */
    /* JADX WARN: Code duplicated, block: B:224:0x0562  */
    /* JADX WARN: Code duplicated, block: B:227:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:231:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:233:? A[RETURN, SYNTHETIC] */
    public static final void UpiCircleInstrumentRow(final String title, final String availableLimit, final String str, boolean z10, final Function0<Unit> onRowClick, androidx.compose.ui.JQAVH jqavh, boolean z11, boolean z12, boolean z13, boolean z14, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        boolean z15;
        boolean z16;
        boolean z17;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        final QwG7ExJ qwG7ExJJAM6dcNA;
        int i13;
        boolean z22;
        boolean z23;
        boolean z24;
        Object objSgXstV;
        final String str2;
        float fEszJ2B0a;
        long jM1963colorwmQWz5c;
        long jFontSizeDimenSp;
        float f10;
        float fEszJ2B0a2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.ui.JQAVH jqavhAXYSYCVY;
        boolean zMTWLV;
        Object objSgXstV2;
        androidx.compose.ui.JQAVH jqavh4;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        int i14;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final boolean z25;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        final boolean z26;
        final boolean z27;
        final androidx.compose.ui.JQAVH jqavh5;
        final boolean z28;
        final boolean z29;
        Object objSgXstV3;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        boolean zMTWLV2;
        Object objSgXstV4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(availableLimit, "availableLimit");
        Intrinsics.checkNotNullParameter(onRowClick, "onRowClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2124259322);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = i10 | (sFMiYaMK94T.mTWLV(title) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(availableLimit) ? 32 : 16;
        }
        int i15 = i12;
        if ((i11 & 4) != 0) {
            i15 |= 384;
        } else if ((i10 & 384) == 0) {
            i15 |= sFMiYaMK94T.mTWLV(str) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i15 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i15 |= sFMiYaMK94T.rtsRj(z10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i15 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i15 |= sFMiYaMK94T.aNB31q(onRowClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        int i16 = i11 & 32;
        if (i16 != 0) {
            i15 |= 196608;
            jqavh2 = jqavh;
        } else {
            jqavh2 = jqavh;
            if ((i10 & 196608) == 0) {
                i15 |= sFMiYaMK94T.mTWLV(jqavh2) ? 131072 : 65536;
            }
        }
        int i17 = i11 & 64;
        if (i17 != 0) {
            i15 |= 1572864;
            z15 = z11;
        } else {
            z15 = z11;
            if ((i10 & 1572864) == 0) {
                i15 |= sFMiYaMK94T.rtsRj(z15) ? 1048576 : 524288;
            }
        }
        int i18 = 128 & i11;
        if (i18 != 0) {
            i15 |= 12582912;
            z16 = z12;
        } else {
            z16 = z12;
            if ((i10 & 12582912) == 0) {
                i15 |= sFMiYaMK94T.rtsRj(z16) ? 8388608 : 4194304;
            }
        }
        int i19 = 256 & i11;
        if (i19 != 0) {
            i15 |= 100663296;
            z17 = z13;
        } else {
            z17 = z13;
            if ((i10 & 100663296) == 0) {
                i15 |= sFMiYaMK94T.rtsRj(z17) ? 67108864 : 33554432;
            }
        }
        int i20 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i20 == 0) {
            if ((i10 & 805306368) == 0) {
                i15 |= sFMiYaMK94T.rtsRj(z14) ? 536870912 : 268435456;
            }
            if ((i15 & 306783379) == 306783378 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i17 != 0) {
                    z18 = true;
                } else {
                    z18 = z15;
                }
                if (i18 != 0) {
                    z19 = false;
                } else {
                    z19 = z16;
                }
                if (i19 != 0) {
                    z20 = false;
                } else {
                    z20 = z17;
                }
                if (i20 != 0) {
                    z21 = false;
                } else {
                    z21 = z14;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2124259322, i15, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentRow (UpiCircleInstrumentCompose.kt:155)");
                }
                Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                int i21 = i15 >> 12;
                qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(onRowClick, sFMiYaMK94T, i21 & 14);
                sFMiYaMK94T.rJCQt16(38124434);
                i13 = i15 & 14;
                if (i13 == 4) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                boolean z30 = z21;
                if ((i15 & 112) == 32) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                z24 = z23 | z22;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z24 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    if (!StringsKt.isBlank(title)) {
                        objSgXstV = title;
                    } else if (StringsKt.isBlank(availableLimit)) {
                        objSgXstV = "";
                    } else {
                        objSgXstV = availableLimit;
                    }
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                str2 = (String) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                UpiCircleRowMetrics upiCircleRowMetrics = UpiCircleRowMetrics.INSTANCE;
                float fEszJ2B0a3 = yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics.getRowPaddingHorizontal(), sFMiYaMK94T, 6);
                fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics.getRowPaddingVertical(), sFMiYaMK94T, 6);
                SafeColors safeColors = SafeColors.INSTANCE;
                boolean z31 = z20;
                int i22 = Kc.AAnYcst.textNeutralStrong;
                int i23 = i15;
                int i24 = R.color.pg_text_neutral_strong;
                long jM1963colorwmQWz5c2 = safeColors.m1963colorwmQWz5c(i22, i24, sFMiYaMK94T, 384);
                jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(i22, i24, sFMiYaMK94T, 384);
                long jFontSizeDimenSp2 = fontSizeDimenSp(R.dimen.dimen_16sp, sFMiYaMK94T, 0);
                jFontSizeDimenSp = fontSizeDimenSp(upiCircleRowMetrics.getSubtitleTextSize(), sFMiYaMK94T, 6);
                if (z18) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.4f;
                }
                sFMiYaMK94T.rJCQt16(38149373);
                if (z19) {
                    fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0dp, sFMiYaMK94T, 0);
                } else {
                    fEszJ2B0a2 = fEszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhUTIfLNK0 = Db8eU7XV.uTIfLNK0(androidx.compose.ui.draw.MY3jR.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), f10), fEszJ2B0a3, fEszJ2B0a, fEszJ2B0a3, fEszJ2B0a2);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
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
                androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(1486235721);
                zMTWLV = sFMiYaMK94T.mTWLV(str2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$12$lambda$5$lambda$4(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn, true, (Function1) objSgXstV2);
                sFMiYaMK94T.rJCQt16(1486241011);
                if (z18) {
                    sFMiYaMK94T.rJCQt16(1486244543);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    Kuh1mAB7 kuh1mAB7ELbhX59K = androidx.compose.material3.Db8eU7XV.eLbhX59K(false, 0.0f, 0L, 7, null);
                    sFMiYaMK94T.rJCQt16(1486248681);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$12$lambda$8$lambda$7(qwG7ExJJAM6dcNA);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    jqavh4 = jqavhAXYSYCVY;
                    jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh4, vVpVRy, kuh1mAB7ELbhX59K, false, null, null, (Function0) objSgXstV4, 28, null);
                } else {
                    jqavh4 = jqavhAXYSYCVY;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavhELbhX59K.ivfTYNl(jqavhAXYSYCVY);
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR2.q1ORKN(), sFMiYaMK94T, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavh7 = jqavh4;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, jqavh7, 1.0f, false, 2, null), 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_8dp, sFMiYaMK94T, 0), 0.0f, 11, null);
                UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.q1ORKN(), sFMiYaMK94T, 48);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                sFMiYaMK94T.sVizei(-56979187, str);
                i14 = i23 >> 3;
                UpiCircleAvatar(context, str, sFMiYaMK94T, i14 & 112);
                sFMiYaMK94T.gOqrBax();
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = Db8eU7XV.uYRSwDm(jqavh7, yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics.getTextGutter(), sFMiYaMK94T, 6), 0.0f, 0.0f, 0.0f, 14, null);
                UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm2);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
                function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
                sFMiYa2 = sFMiYaMK94T;
                m1972PackedTitleWithBadgel0w7l0(title, jM1963colorwmQWz5c2, jFontSizeDimenSp2, z30, z31, null, sFMiYa2, i13 | ((i23 >> 18) & 7168) | (i21 & 57344), 32);
                sFMiYa2.rJCQt16(-711281508);
                if (!StringsKt.isBlank(availableLimit)) {
                    IvVqPzQ.aXYSYCVY(availableLimit, null, jM1963colorwmQWz5c, jFontSizeDimenSp, null, ZKBAd.vo5p9AUA.dUI84(), androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), XR9Xco.zDWsfFRp(0.03d), null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, null, sFMiYa2, (i14 & 14) | 12779520, 3120, 120594);
                    sFMiYa2 = sFMiYa2;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                z25 = z10;
                UpiCircleInstrumentRadio(z25, null, sFMiYa2, (i23 >> 9) & 14, 2);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYa3 = sFMiYa2;
                z26 = z18;
                z27 = z19;
                jqavh5 = jqavh6;
                z28 = z31;
                z29 = z30;
            } else {
                sFMiYaMK94T.qLLw0g();
                androidx.compose.ui.JQAVH jqavh8 = jqavh2;
                z26 = z15;
                jqavh5 = jqavh8;
                z27 = z16;
                sFMiYa3 = sFMiYaMK94T;
                z28 = z17;
                z25 = z10;
                z29 = z14;
            }
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.XbU7b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$13(title, availableLimit, str, z25, onRowClick, jqavh5, z26, z27, z28, z29, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 805306368;
        if ((i15 & 306783379) == 306783378) {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i17 != 0) {
                z18 = true;
            } else {
                z18 = z15;
            }
            if (i18 != 0) {
                z19 = false;
            } else {
                z19 = z16;
            }
            if (i19 != 0) {
                z20 = false;
            } else {
                z20 = z17;
            }
            if (i20 != 0) {
                z21 = false;
            } else {
                z21 = z14;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2124259322, i15, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentRow (UpiCircleInstrumentCompose.kt:155)");
            }
            Context context2 = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            int i25 = i15 >> 12;
            qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(onRowClick, sFMiYaMK94T, i25 & 14);
            sFMiYaMK94T.rJCQt16(38124434);
            i13 = i15 & 14;
            if (i13 == 4) {
                z22 = true;
            } else {
                z22 = false;
            }
            boolean z32 = z21;
            if ((i15 & 112) == 32) {
                z23 = true;
            } else {
                z23 = false;
            }
            z24 = z23 | z22;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z24) {
                if (!StringsKt.isBlank(title)) {
                    objSgXstV = title;
                } else if (StringsKt.isBlank(availableLimit)) {
                    objSgXstV = availableLimit;
                } else {
                    objSgXstV = "";
                }
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                if (!StringsKt.isBlank(title)) {
                    objSgXstV = title;
                } else if (StringsKt.isBlank(availableLimit)) {
                    objSgXstV = availableLimit;
                } else {
                    objSgXstV = "";
                }
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            str2 = (String) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            UpiCircleRowMetrics upiCircleRowMetrics2 = UpiCircleRowMetrics.INSTANCE;
            float fEszJ2B0a4 = yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics2.getRowPaddingHorizontal(), sFMiYaMK94T, 6);
            fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics2.getRowPaddingVertical(), sFMiYaMK94T, 6);
            SafeColors safeColors2 = SafeColors.INSTANCE;
            boolean z33 = z20;
            int i26 = Kc.AAnYcst.textNeutralStrong;
            int i27 = i15;
            int i28 = R.color.pg_text_neutral_strong;
            long jM1963colorwmQWz5c3 = safeColors2.m1963colorwmQWz5c(i26, i28, sFMiYaMK94T, 384);
            jM1963colorwmQWz5c = safeColors2.m1963colorwmQWz5c(i26, i28, sFMiYaMK94T, 384);
            long jFontSizeDimenSp3 = fontSizeDimenSp(R.dimen.dimen_16sp, sFMiYaMK94T, 0);
            jFontSizeDimenSp = fontSizeDimenSp(upiCircleRowMetrics2.getSubtitleTextSize(), sFMiYaMK94T, 6);
            if (z18) {
                f10 = 1.0f;
            } else {
                f10 = 0.4f;
            }
            sFMiYaMK94T.rJCQt16(38149373);
            if (z19) {
                fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0dp, sFMiYaMK94T, 0);
            } else {
                fEszJ2B0a2 = fEszJ2B0a;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhUTIfLNK1 = Db8eU7XV.uTIfLNK0(androidx.compose.ui.draw.MY3jR.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), f10), fEszJ2B0a4, fEszJ2B0a, fEszJ2B0a4, fEszJ2B0a2);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK1);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR5.eszJ2B0a();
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
            androidx.compose.ui.JQAVH jqavh9 = jqavh3;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(1486235721);
            zMTWLV = sFMiYaMK94T.mTWLV(str2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$12$lambda$5$lambda$4(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$12$lambda$5$lambda$4(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn2, true, (Function1) objSgXstV2);
            sFMiYaMK94T.rJCQt16(1486241011);
            if (z18) {
                sFMiYaMK94T.rJCQt16(1486244543);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                Kuh1mAB7 kuh1mAB7ELbhX59K2 = androidx.compose.material3.Db8eU7XV.eLbhX59K(false, 0.0f, 0L, 7, null);
                sFMiYaMK94T.rJCQt16(1486248681);
                zMTWLV2 = sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$12$lambda$8$lambda$7(qwG7ExJJAM6dcNA);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$12$lambda$8$lambda$7(qwG7ExJJAM6dcNA);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                jqavh4 = jqavhAXYSYCVY;
                jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh4, vVpVRy2, kuh1mAB7ELbhX59K2, false, null, null, (Function0) objSgXstV4, 28, null);
            } else {
                jqavh4 = jqavhAXYSYCVY;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl2 = jqavhELbhX59K2.ivfTYNl(jqavhAXYSYCVY);
            UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(n1vNRFSd2.ivfTYNl(), mY3jR4.q1ORKN(), sFMiYaMK94T, 54);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl2);
            function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR5.dUI84());
            function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR5.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavh10 = jqavh4;
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = Db8eU7XV.uYRSwDm(CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, jqavh10, 1.0f, false, 2, null), 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_8dp, sFMiYaMK94T, 0), 0.0f, 11, null);
            UvR31Td uvR31TdAXYSYCVY4 = VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR4.q1ORKN(), sFMiYaMK94T, 48);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm3);
            function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY4, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp7, mY3jR5.dUI84());
            function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E7, mY3jR5.osx7Pl0E());
            sFMiYaMK94T.sVizei(-56979187, str);
            i14 = i27 >> 3;
            UpiCircleAvatar(context2, str, sFMiYaMK94T, i14 & 112);
            sFMiYaMK94T.gOqrBax();
            androidx.compose.ui.JQAVH jqavhUYRSwDm4 = Db8eU7XV.uYRSwDm(jqavh10, yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics2.getTextGutter(), sFMiYaMK94T, 6), 0.0f, 0.0f, 0.0f, 14, null);
            UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm4);
            function0EszJ2B0a4 = mY3jR5.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a4, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp8, mY3jR5.dUI84());
            function2AXYSYCVY4 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E8, mY3jR5.osx7Pl0E());
            sFMiYa2 = sFMiYaMK94T;
            m1972PackedTitleWithBadgel0w7l0(title, jM1963colorwmQWz5c3, jFontSizeDimenSp3, z32, z33, null, sFMiYa2, i13 | ((i27 >> 18) & 7168) | (i25 & 57344), 32);
            sFMiYa2.rJCQt16(-711281508);
            if (!StringsKt.isBlank(availableLimit)) {
                IvVqPzQ.aXYSYCVY(availableLimit, null, jM1963colorwmQWz5c, jFontSizeDimenSp, null, ZKBAd.vo5p9AUA.dUI84(), androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), XR9Xco.zDWsfFRp(0.03d), null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, null, sFMiYa2, (i14 & 14) | 12779520, 3120, 120594);
                sFMiYa2 = sFMiYa2;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            z25 = z10;
            UpiCircleInstrumentRadio(z25, null, sFMiYa2, (i27 >> 9) & 14, 2);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa3 = sFMiYa2;
            z26 = z18;
            z27 = z19;
            jqavh5 = jqavh9;
            z28 = z33;
            z29 = z32;
        } else {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i17 != 0) {
                z18 = true;
            } else {
                z18 = z15;
            }
            if (i18 != 0) {
                z19 = false;
            } else {
                z19 = z16;
            }
            if (i19 != 0) {
                z20 = false;
            } else {
                z20 = z17;
            }
            if (i20 != 0) {
                z21 = false;
            } else {
                z21 = z14;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2124259322, i15, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentRow (UpiCircleInstrumentCompose.kt:155)");
            }
            Context context3 = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            int i29 = i15 >> 12;
            qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(onRowClick, sFMiYaMK94T, i29 & 14);
            sFMiYaMK94T.rJCQt16(38124434);
            i13 = i15 & 14;
            if (i13 == 4) {
                z22 = true;
            } else {
                z22 = false;
            }
            boolean z34 = z21;
            if ((i15 & 112) == 32) {
                z23 = true;
            } else {
                z23 = false;
            }
            z24 = z23 | z22;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z24) {
                if (!StringsKt.isBlank(title)) {
                    objSgXstV = title;
                } else if (StringsKt.isBlank(availableLimit)) {
                    objSgXstV = availableLimit;
                } else {
                    objSgXstV = "";
                }
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                if (!StringsKt.isBlank(title)) {
                    objSgXstV = title;
                } else if (StringsKt.isBlank(availableLimit)) {
                    objSgXstV = availableLimit;
                } else {
                    objSgXstV = "";
                }
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            str2 = (String) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            UpiCircleRowMetrics upiCircleRowMetrics3 = UpiCircleRowMetrics.INSTANCE;
            float fEszJ2B0a5 = yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics3.getRowPaddingHorizontal(), sFMiYaMK94T, 6);
            fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics3.getRowPaddingVertical(), sFMiYaMK94T, 6);
            SafeColors safeColors3 = SafeColors.INSTANCE;
            boolean z35 = z20;
            int i210 = Kc.AAnYcst.textNeutralStrong;
            int i211 = i15;
            int i212 = R.color.pg_text_neutral_strong;
            long jM1963colorwmQWz5c4 = safeColors3.m1963colorwmQWz5c(i210, i212, sFMiYaMK94T, 384);
            jM1963colorwmQWz5c = safeColors3.m1963colorwmQWz5c(i210, i212, sFMiYaMK94T, 384);
            long jFontSizeDimenSp4 = fontSizeDimenSp(R.dimen.dimen_16sp, sFMiYaMK94T, 0);
            jFontSizeDimenSp = fontSizeDimenSp(upiCircleRowMetrics3.getSubtitleTextSize(), sFMiYaMK94T, 6);
            if (z18) {
                f10 = 1.0f;
            } else {
                f10 = 0.4f;
            }
            sFMiYaMK94T.rJCQt16(38149373);
            if (z19) {
                fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_0dp, sFMiYaMK94T, 0);
            } else {
                fEszJ2B0a2 = fEszJ2B0a;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhUTIfLNK2 = Db8eU7XV.uTIfLNK0(androidx.compose.ui.draw.MY3jR.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), f10), fEszJ2B0a5, fEszJ2B0a, fEszJ2B0a5, fEszJ2B0a2);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK2);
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
            androidx.compose.ui.JQAVH jqavh11 = jqavh3;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(1486235721);
            zMTWLV = sFMiYaMK94T.mTWLV(str2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$12$lambda$5$lambda$4(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$12$lambda$5$lambda$4(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn3, true, (Function1) objSgXstV2);
            sFMiYaMK94T.rJCQt16(1486241011);
            if (z18) {
                sFMiYaMK94T.rJCQt16(1486244543);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                Kuh1mAB7 kuh1mAB7ELbhX59K3 = androidx.compose.material3.Db8eU7XV.eLbhX59K(false, 0.0f, 0L, 7, null);
                sFMiYaMK94T.rJCQt16(1486248681);
                zMTWLV2 = sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$12$lambda$8$lambda$7(qwG7ExJJAM6dcNA);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$12$lambda$8$lambda$7(qwG7ExJJAM6dcNA);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                jqavh4 = jqavhAXYSYCVY;
                jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh4, vVpVRy3, kuh1mAB7ELbhX59K3, false, null, null, (Function0) objSgXstV4, 28, null);
            } else {
                jqavh4 = jqavhAXYSYCVY;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl3 = jqavhELbhX59K3.ivfTYNl(jqavhAXYSYCVY);
            UvR31Td uvR31TdAXYSYCVY5 = VaiTyLF.aXYSYCVY(n1vNRFSd3.ivfTYNl(), mY3jR6.q1ORKN(), sFMiYaMK94T, 54);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY5, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR7.dUI84());
            function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR7.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavh12 = jqavh4;
            androidx.compose.ui.JQAVH jqavhUYRSwDm5 = Db8eU7XV.uYRSwDm(CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, jqavh12, 1.0f, false, 2, null), 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_8dp, sFMiYaMK94T, 0), 0.0f, 11, null);
            UvR31Td uvR31TdAXYSYCVY6 = VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR6.q1ORKN(), sFMiYaMK94T, 48);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm5);
            function0EszJ2B0a3 = mY3jR7.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY6, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp11, mY3jR7.dUI84());
            function2AXYSYCVY3 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E11, mY3jR7.osx7Pl0E());
            sFMiYaMK94T.sVizei(-56979187, str);
            i14 = i211 >> 3;
            UpiCircleAvatar(context3, str, sFMiYaMK94T, i14 & 112);
            sFMiYaMK94T.gOqrBax();
            androidx.compose.ui.JQAVH jqavhUYRSwDm6 = Db8eU7XV.uYRSwDm(jqavh12, yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics3.getTextGutter(), sFMiYaMK94T, 6), 0.0f, 0.0f, 0.0f, 14, null);
            UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm6);
            function0EszJ2B0a4 = mY3jR7.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a6, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp12, mY3jR7.dUI84());
            function2AXYSYCVY4 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E12, mY3jR7.osx7Pl0E());
            sFMiYa2 = sFMiYaMK94T;
            m1972PackedTitleWithBadgel0w7l0(title, jM1963colorwmQWz5c4, jFontSizeDimenSp4, z34, z35, null, sFMiYa2, i13 | ((i211 >> 18) & 7168) | (i29 & 57344), 32);
            sFMiYa2.rJCQt16(-711281508);
            if (!StringsKt.isBlank(availableLimit)) {
                IvVqPzQ.aXYSYCVY(availableLimit, null, jM1963colorwmQWz5c, jFontSizeDimenSp, null, ZKBAd.vo5p9AUA.dUI84(), androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), XR9Xco.zDWsfFRp(0.03d), null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, null, sFMiYa2, (i14 & 14) | 12779520, 3120, 120594);
                sFMiYa2 = sFMiYa2;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            z25 = z10;
            UpiCircleInstrumentRadio(z25, null, sFMiYa2, (i211 >> 9) & 14, 2);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa3 = sFMiYa2;
            z26 = z18;
            z27 = z19;
            jqavh5 = jqavh11;
            z28 = z35;
            z29 = z34;
        }
        oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.XbU7b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow$lambda$13(title, availableLimit, str, z25, onRowClick, jqavh5, z26, z27, z28, z29, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpiCircleInstrumentRow$lambda$12$lambda$5$lambda$4(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.ivfTYNl());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpiCircleInstrumentRow$lambda$12$lambda$8$lambda$7(QwG7ExJ qwG7ExJ) {
        UpiCircleInstrumentRow$lambda$2(qwG7ExJ).invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpiCircleInstrumentRow$lambda$13(String str, String str2, String str3, boolean z10, Function0 function0, androidx.compose.ui.JQAVH jqavh, boolean z11, boolean z12, boolean z13, boolean z14, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        UpiCircleInstrumentRow(str, str2, str3, z10, function0, jqavh, z11, z12, z13, z14, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    private static final Function0<Unit> UpiCircleInstrumentRow$lambda$2(QwG7ExJ qwG7ExJ) {
        return (Function0) qwG7ExJ.getValue();
    }

    public static final void UpiCircleInstrumentRowSelectedPreview(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1431395837);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1431395837, i10, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentRowSelectedPreview (UpiCircleInstrumentCompose.kt:547)");
            }
            I1KGSb0S.eszJ2B0a(null, null, null, ComposableSingletons$UpiCircleInstrumentComposeKt.INSTANCE.m1969getLambda4$nativesdk_release(), sFMiYaMK94T, 3072, 7);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.SFMiYa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRowSelectedPreview$lambda$38(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpiCircleInstrumentRowSelectedPreview$lambda$38(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        UpiCircleInstrumentRowSelectedPreview(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void UpiCircleInstrumentRowUnselectedPreview(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(782626116);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(782626116, i10, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentRowUnselectedPreview (UpiCircleInstrumentCompose.kt:564)");
            }
            I1KGSb0S.eszJ2B0a(null, null, null, ComposableSingletons$UpiCircleInstrumentComposeKt.INSTANCE.m1971getLambda6$nativesdk_release(), sFMiYaMK94T, 3072, 7);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.Gyx10a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiCircleInstrumentComposeKt.UpiCircleInstrumentRowUnselectedPreview$lambda$39(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpiCircleInstrumentRowUnselectedPreview$lambda$39(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        UpiCircleInstrumentRowUnselectedPreview(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:72:0x0100  */
    /* JADX WARN: Code duplicated, block: B:73:0x0104  */
    /* JADX WARN: Code duplicated, block: B:76:0x0123  */
    /* JADX WARN: Code duplicated, block: B:78:0x0131  */
    /* JADX WARN: Code duplicated, block: B:81:0x015e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0167  */
    /* JADX WARN: Code duplicated, block: B:87:0x0195  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c4  */
    public static final void UpiCircleInstrumentSection(final UpiCircleInstrumentUiState uiState, final Function0<Unit> onRowClick, boolean z10, boolean z11, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        UpiCircleInstrumentBlockingUi blocking;
        String supplementaryMessage;
        String supplementaryType;
        boolean z14;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        boolean z15;
        final boolean z16;
        final boolean z17;
        float f10;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onRowClick, "onRowClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-240086203);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(uiState) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onRowClick) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & 384) == 0) {
                z12 = z10;
                i12 |= sFMiYaMK94T.rtsRj(z12) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    z13 = z11;
                    if (sFMiYaMK94T.rtsRj(z13)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i15 != 0) {
                        z12 = false;
                    }
                    if (i13 != 0) {
                        z13 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-240086203, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentSection (UpiCircleInstrumentCompose.kt:108)");
                    }
                    blocking = uiState.getBlocking();
                    supplementaryMessage = blocking.getSupplementaryMessage();
                    supplementaryType = blocking.getSupplementaryType();
                    if (supplementaryMessage != null || supplementaryMessage.length() == 0 || supplementaryType == null) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                    UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
                    String title = uiState.getTitle();
                    sFMiYa2 = sFMiYaMK94T;
                    boolean z18 = z14;
                    String availableLimit = uiState.getAvailableLimit();
                    boolean z19 = z13;
                    boolean z20 = z12;
                    String avatarUrl = uiState.getAvatarUrl();
                    if (uiState.isRowSelected() || blocking.getSelectionDisabled()) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    int i16 = (i12 << 9) & 57344;
                    int i17 = i12 << 18;
                    UpiCircleInstrumentRow(title, availableLimit, avatarUrl, z15, onRowClick, null, !blocking.getSelectionDisabled(), z18, z20, z19, sFMiYa2, i16 | (234881024 & i17) | (i17 & 1879048192), 32);
                    sFMiYa2.rJCQt16(-1858605248);
                    if (supplementaryMessage != null && supplementaryMessage.length() != 0 && supplementaryType != null) {
                        if (blocking.getSelectionDisabled()) {
                            f10 = 0.6f;
                        } else {
                            f10 = 1.0f;
                        }
                        UpiCircleSupplementaryMessage(supplementaryMessage, supplementaryType, androidx.compose.ui.draw.MY3jR.eszJ2B0a(mY3jR, f10), sFMiYa2, 0, 0);
                    }
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z16 = z20;
                    z17 = z19;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    z16 = z12;
                    sFMiYa2 = sFMiYaMK94T;
                    z17 = z13;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.Bv3FS
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return UpiCircleInstrumentComposeKt.UpiCircleInstrumentSection$lambda$1(uiState, onRowClick, z16, z17, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            z13 = z11;
            if ((i12 & 1171) == 1170) {
                if (i15 != 0) {
                    z12 = false;
                }
                if (i13 != 0) {
                    z13 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-240086203, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentSection (UpiCircleInstrumentCompose.kt:108)");
                }
                blocking = uiState.getBlocking();
                supplementaryMessage = blocking.getSupplementaryMessage();
                supplementaryType = blocking.getSupplementaryType();
                if (supplementaryMessage != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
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
                String title2 = uiState.getTitle();
                sFMiYa2 = sFMiYaMK94T;
                boolean z110 = z14;
                String availableLimit2 = uiState.getAvailableLimit();
                boolean z111 = z13;
                boolean z21 = z12;
                String avatarUrl2 = uiState.getAvatarUrl();
                if (uiState.isRowSelected()) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                int i18 = (i12 << 9) & 57344;
                int i19 = i12 << 18;
                UpiCircleInstrumentRow(title2, availableLimit2, avatarUrl2, z15, onRowClick, null, !blocking.getSelectionDisabled(), z110, z21, z111, sFMiYa2, i18 | (234881024 & i19) | (i19 & 1879048192), 32);
                sFMiYa2.rJCQt16(-1858605248);
                if (supplementaryMessage != null) {
                    if (blocking.getSelectionDisabled()) {
                        f10 = 0.6f;
                    } else {
                        f10 = 1.0f;
                    }
                    UpiCircleSupplementaryMessage(supplementaryMessage, supplementaryType, androidx.compose.ui.draw.MY3jR.eszJ2B0a(mY3jR, f10), sFMiYa2, 0, 0);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z16 = z21;
                z17 = z111;
            } else {
                if (i15 != 0) {
                    z12 = false;
                }
                if (i13 != 0) {
                    z13 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-240086203, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentSection (UpiCircleInstrumentCompose.kt:108)");
                }
                blocking = uiState.getBlocking();
                supplementaryMessage = blocking.getSupplementaryMessage();
                supplementaryType = blocking.getSupplementaryType();
                if (supplementaryMessage != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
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
                String title3 = uiState.getTitle();
                sFMiYa2 = sFMiYaMK94T;
                boolean z112 = z14;
                String availableLimit3 = uiState.getAvailableLimit();
                boolean z113 = z13;
                boolean z22 = z12;
                String avatarUrl3 = uiState.getAvatarUrl();
                if (uiState.isRowSelected()) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                int i110 = (i12 << 9) & 57344;
                int i111 = i12 << 18;
                UpiCircleInstrumentRow(title3, availableLimit3, avatarUrl3, z15, onRowClick, null, !blocking.getSelectionDisabled(), z112, z22, z113, sFMiYa2, i110 | (234881024 & i111) | (i111 & 1879048192), 32);
                sFMiYa2.rJCQt16(-1858605248);
                if (supplementaryMessage != null) {
                    if (blocking.getSelectionDisabled()) {
                        f10 = 0.6f;
                    } else {
                        f10 = 1.0f;
                    }
                    UpiCircleSupplementaryMessage(supplementaryMessage, supplementaryType, androidx.compose.ui.draw.MY3jR.eszJ2B0a(mY3jR, f10), sFMiYa2, 0, 0);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z16 = z22;
                z17 = z113;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.Bv3FS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentSection$lambda$1(uiState, onRowClick, z16, z17, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        z12 = z10;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                z13 = z11;
                if (sFMiYaMK94T.rtsRj(z13)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i12 & 1171) == 1170) {
                if (i15 != 0) {
                    z12 = false;
                }
                if (i13 != 0) {
                    z13 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-240086203, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentSection (UpiCircleInstrumentCompose.kt:108)");
                }
                blocking = uiState.getBlocking();
                supplementaryMessage = blocking.getSupplementaryMessage();
                supplementaryType = blocking.getSupplementaryType();
                if (supplementaryMessage != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn4 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR5.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                String title4 = uiState.getTitle();
                sFMiYa2 = sFMiYaMK94T;
                boolean z114 = z14;
                String availableLimit4 = uiState.getAvailableLimit();
                boolean z115 = z13;
                boolean z23 = z12;
                String avatarUrl4 = uiState.getAvatarUrl();
                if (uiState.isRowSelected()) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                int i112 = (i12 << 9) & 57344;
                int i113 = i12 << 18;
                UpiCircleInstrumentRow(title4, availableLimit4, avatarUrl4, z15, onRowClick, null, !blocking.getSelectionDisabled(), z114, z23, z115, sFMiYa2, i112 | (234881024 & i113) | (i113 & 1879048192), 32);
                sFMiYa2.rJCQt16(-1858605248);
                if (supplementaryMessage != null) {
                    if (blocking.getSelectionDisabled()) {
                        f10 = 0.6f;
                    } else {
                        f10 = 1.0f;
                    }
                    UpiCircleSupplementaryMessage(supplementaryMessage, supplementaryType, androidx.compose.ui.draw.MY3jR.eszJ2B0a(mY3jR, f10), sFMiYa2, 0, 0);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z16 = z23;
                z17 = z115;
            } else {
                if (i15 != 0) {
                    z12 = false;
                }
                if (i13 != 0) {
                    z13 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-240086203, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentSection (UpiCircleInstrumentCompose.kt:108)");
                }
                blocking = uiState.getBlocking();
                supplementaryMessage = blocking.getSupplementaryMessage();
                supplementaryType = blocking.getSupplementaryType();
                if (supplementaryMessage != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn5 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn5);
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
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR6.dUI84());
                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                String title5 = uiState.getTitle();
                sFMiYa2 = sFMiYaMK94T;
                boolean z116 = z14;
                String availableLimit5 = uiState.getAvailableLimit();
                boolean z117 = z13;
                boolean z24 = z12;
                String avatarUrl5 = uiState.getAvatarUrl();
                if (uiState.isRowSelected()) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                int i114 = (i12 << 9) & 57344;
                int i115 = i12 << 18;
                UpiCircleInstrumentRow(title5, availableLimit5, avatarUrl5, z15, onRowClick, null, !blocking.getSelectionDisabled(), z116, z24, z117, sFMiYa2, i114 | (234881024 & i115) | (i115 & 1879048192), 32);
                sFMiYa2.rJCQt16(-1858605248);
                if (supplementaryMessage != null) {
                    if (blocking.getSelectionDisabled()) {
                        f10 = 0.6f;
                    } else {
                        f10 = 1.0f;
                    }
                    UpiCircleSupplementaryMessage(supplementaryMessage, supplementaryType, androidx.compose.ui.draw.MY3jR.eszJ2B0a(mY3jR, f10), sFMiYa2, 0, 0);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z16 = z24;
                z17 = z117;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.Bv3FS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpiCircleInstrumentComposeKt.UpiCircleInstrumentSection$lambda$1(uiState, onRowClick, z16, z17, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        z13 = z11;
        if ((i12 & 1171) == 1170) {
            if (i15 != 0) {
                z12 = false;
            }
            if (i13 != 0) {
                z13 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-240086203, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentSection (UpiCircleInstrumentCompose.kt:108)");
            }
            blocking = uiState.getBlocking();
            supplementaryMessage = blocking.getSupplementaryMessage();
            supplementaryType = blocking.getSupplementaryType();
            if (supplementaryMessage != null) {
                z14 = false;
            } else {
                z14 = false;
            }
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn6 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn6);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            String title6 = uiState.getTitle();
            sFMiYa2 = sFMiYaMK94T;
            boolean z118 = z14;
            String availableLimit6 = uiState.getAvailableLimit();
            boolean z119 = z13;
            boolean z25 = z12;
            String avatarUrl6 = uiState.getAvatarUrl();
            if (uiState.isRowSelected()) {
                z15 = false;
            } else {
                z15 = false;
            }
            int i116 = (i12 << 9) & 57344;
            int i117 = i12 << 18;
            UpiCircleInstrumentRow(title6, availableLimit6, avatarUrl6, z15, onRowClick, null, !blocking.getSelectionDisabled(), z118, z25, z119, sFMiYa2, i116 | (234881024 & i117) | (i117 & 1879048192), 32);
            sFMiYa2.rJCQt16(-1858605248);
            if (supplementaryMessage != null) {
                if (blocking.getSelectionDisabled()) {
                    f10 = 0.6f;
                } else {
                    f10 = 1.0f;
                }
                UpiCircleSupplementaryMessage(supplementaryMessage, supplementaryType, androidx.compose.ui.draw.MY3jR.eszJ2B0a(mY3jR, f10), sFMiYa2, 0, 0);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z16 = z25;
            z17 = z119;
        } else {
            if (i15 != 0) {
                z12 = false;
            }
            if (i13 != 0) {
                z13 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-240086203, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleInstrumentSection (UpiCircleInstrumentCompose.kt:108)");
            }
            blocking = uiState.getBlocking();
            supplementaryMessage = blocking.getSupplementaryMessage();
            supplementaryType = blocking.getSupplementaryType();
            if (supplementaryMessage != null) {
                z14 = false;
            } else {
                z14 = false;
            }
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn7 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR8.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            String title7 = uiState.getTitle();
            sFMiYa2 = sFMiYaMK94T;
            boolean z1110 = z14;
            String availableLimit7 = uiState.getAvailableLimit();
            boolean z1111 = z13;
            boolean z26 = z12;
            String avatarUrl7 = uiState.getAvatarUrl();
            if (uiState.isRowSelected()) {
                z15 = false;
            } else {
                z15 = false;
            }
            int i118 = (i12 << 9) & 57344;
            int i119 = i12 << 18;
            UpiCircleInstrumentRow(title7, availableLimit7, avatarUrl7, z15, onRowClick, null, !blocking.getSelectionDisabled(), z1110, z26, z1111, sFMiYa2, i118 | (234881024 & i119) | (i119 & 1879048192), 32);
            sFMiYa2.rJCQt16(-1858605248);
            if (supplementaryMessage != null) {
                if (blocking.getSelectionDisabled()) {
                    f10 = 0.6f;
                } else {
                    f10 = 1.0f;
                }
                UpiCircleSupplementaryMessage(supplementaryMessage, supplementaryType, androidx.compose.ui.draw.MY3jR.eszJ2B0a(mY3jR, f10), sFMiYa2, 0, 0);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z16 = z26;
            z17 = z1111;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiCircleInstrumentComposeKt.UpiCircleInstrumentSection$lambda$1(uiState, onRowClick, z16, z17, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpiCircleInstrumentSection$lambda$1(UpiCircleInstrumentUiState upiCircleInstrumentUiState, Function0 function0, boolean z10, boolean z11, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        UpiCircleInstrumentSection(upiCircleInstrumentUiState, function0, z10, z11, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x009f  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x013e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0149  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    private static final void UpiCircleSupplementaryMessage(final String str, final String str2, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        String str3;
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        long jM1963colorwmQWz5c;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1445502716);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            str3 = str;
        } else {
            str3 = str;
            if ((i10 & 6) == 0) {
                i12 = (sFMiYaMK94T.mTWLV(str3) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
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
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1445502716, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleSupplementaryMessage (UpiCircleInstrumentCompose.kt:293)");
                }
                if (Intrinsics.areEqual(str2, SDKConstants.UPI_SUBHEADER_TYPE_WARNING)) {
                    sFMiYaMK94T.rJCQt16(-1952849648);
                    jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong, sFMiYaMK94T, 384);
                    sFMiYaMK94T.uYRSwDm();
                } else if (Intrinsics.areEqual(str2, "ERROR")) {
                    sFMiYaMK94T.rJCQt16(-1952845324);
                    jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong, sFMiYaMK94T, 384);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-1952842318);
                    jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium, sFMiYaMK94T, 384);
                    sFMiYaMK94T.uYRSwDm();
                }
                long j10 = jM1963colorwmQWz5c;
                UpiCircleRowMetrics upiCircleRowMetrics = UpiCircleRowMetrics.INSTANCE;
                androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
                IvVqPzQ.aXYSYCVY(str3, Db8eU7XV.uYRSwDm(jqavh2, upiCircleTextStartInset(sFMiYaMK94T, 0), 0.0f, yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics.getRowPaddingHorizontal(), sFMiYaMK94T, 6), yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics.getRowPaddingVertical(), sFMiYaMK94T, 6), 2, null), j10, fontSizeDimenSp(upiCircleRowMetrics.getSubtitleTextSize(), sFMiYaMK94T, 6), null, ZKBAd.vo5p9AUA.dUI84(), androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), XR9Xco.osx7Pl0E(0), null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, null, sFMiYa2, (i12 & 14) | 12779520, 3120, 120592);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh4;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                jqavh3 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.U080F
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpiCircleInstrumentComposeKt.UpiCircleSupplementaryMessage$lambda$21(str, str2, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-1445502716, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleSupplementaryMessage (UpiCircleInstrumentCompose.kt:293)");
            }
            if (Intrinsics.areEqual(str2, SDKConstants.UPI_SUBHEADER_TYPE_WARNING)) {
                sFMiYaMK94T.rJCQt16(-1952849648);
                jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong, sFMiYaMK94T, 384);
                sFMiYaMK94T.uYRSwDm();
            } else if (Intrinsics.areEqual(str2, "ERROR")) {
                sFMiYaMK94T.rJCQt16(-1952845324);
                jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong, sFMiYaMK94T, 384);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1952842318);
                jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium, sFMiYaMK94T, 384);
                sFMiYaMK94T.uYRSwDm();
            }
            long j11 = jM1963colorwmQWz5c;
            UpiCircleRowMetrics upiCircleRowMetrics2 = UpiCircleRowMetrics.INSTANCE;
            androidx.compose.ui.JQAVH jqavh5 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
            IvVqPzQ.aXYSYCVY(str3, Db8eU7XV.uYRSwDm(jqavh2, upiCircleTextStartInset(sFMiYaMK94T, 0), 0.0f, yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics2.getRowPaddingHorizontal(), sFMiYaMK94T, 6), yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics2.getRowPaddingVertical(), sFMiYaMK94T, 6), 2, null), j11, fontSizeDimenSp(upiCircleRowMetrics2.getSubtitleTextSize(), sFMiYaMK94T, 6), null, ZKBAd.vo5p9AUA.dUI84(), androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), XR9Xco.osx7Pl0E(0), null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, null, sFMiYa2, (i12 & 14) | 12779520, 3120, 120592);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh5;
        } else {
            if (i13 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1445502716, i12, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleSupplementaryMessage (UpiCircleInstrumentCompose.kt:293)");
            }
            if (Intrinsics.areEqual(str2, SDKConstants.UPI_SUBHEADER_TYPE_WARNING)) {
                sFMiYaMK94T.rJCQt16(-1952849648);
                jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong, sFMiYaMK94T, 384);
                sFMiYaMK94T.uYRSwDm();
            } else if (Intrinsics.areEqual(str2, "ERROR")) {
                sFMiYaMK94T.rJCQt16(-1952845324);
                jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong, sFMiYaMK94T, 384);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1952842318);
                jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium, sFMiYaMK94T, 384);
                sFMiYaMK94T.uYRSwDm();
            }
            long j12 = jM1963colorwmQWz5c;
            UpiCircleRowMetrics upiCircleRowMetrics3 = UpiCircleRowMetrics.INSTANCE;
            androidx.compose.ui.JQAVH jqavh6 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
            IvVqPzQ.aXYSYCVY(str3, Db8eU7XV.uYRSwDm(jqavh2, upiCircleTextStartInset(sFMiYaMK94T, 0), 0.0f, yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics3.getRowPaddingHorizontal(), sFMiYaMK94T, 6), yse280u.XbU7b.eszJ2B0a(upiCircleRowMetrics3.getRowPaddingVertical(), sFMiYaMK94T, 6), 2, null), j12, fontSizeDimenSp(upiCircleRowMetrics3.getSubtitleTextSize(), sFMiYaMK94T, 6), null, ZKBAd.vo5p9AUA.dUI84(), androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), XR9Xco.osx7Pl0E(0), null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, null, sFMiYa2, (i12 & 14) | 12779520, 3120, 120592);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh6;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.U080F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiCircleInstrumentComposeKt.UpiCircleSupplementaryMessage$lambda$21(str, str2, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpiCircleSupplementaryMessage$lambda$21(String str, String str2, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        UpiCircleSupplementaryMessage(str, str2, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    private static final long fontSizeDimenSp(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(-105359983);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-105359983, i11, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.fontSizeDimenSp (UpiCircleInstrumentCompose.kt:540)");
        }
        Resources resources = ((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84())).getResources();
        long jOZ7qYn = XR9Xco.oZ7qYn(resources.getDimension(i10) / resources.getDisplayMetrics().scaledDensity);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jOZ7qYn;
    }

    public static final ZTkvew3 getLastUsedBadgeTextStyle() {
        return lastUsedBadgeTextStyle;
    }

    private static final float upiCircleTextStartInset(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-883228909);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-883228909, i10, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.upiCircleTextStartInset (UpiCircleInstrumentCompose.kt:323)");
        }
        Resources resources = ((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84())).getResources();
        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(CuakH3s9.ivfTYNl());
        UpiCircleRowMetrics upiCircleRowMetrics = UpiCircleRowMetrics.INSTANCE;
        Intrinsics.checkNotNull(resources);
        float fN84TFkA9 = lNd998w.n84TFkA9(upiCircleRowMetrics.textStartInsetPx(resources));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return fN84TFkA9;
    }
}
