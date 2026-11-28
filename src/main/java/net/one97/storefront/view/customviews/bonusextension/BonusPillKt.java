package net.one97.storefront.view.customviews.bonusextension;

import android.content.Context;
import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.text.BgOcqi;
import androidx.compose.ui.text.CWlPQz9u;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.ZKBAd;
import androidx.compose.ui.text.style.AXWzg4r;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.R;
import net.one97.storefront.view.viewholder.SFComposeFlexKt;
import net.one97.storefront.view.viewholder.ui.theme.TypeKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\u001aQ\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012\"\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012\"\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c\"\u0014\u0010\u001e\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c\"\u0014\u0010\u001f\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c\"\u0014\u0010 \u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001c\"\u0014\u0010!\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001c\"\u0014\u0010\"\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001c\"\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"", "text", "Landroidx/compose/ui/JQAVH;", "modifier", "Lfxz8mb/GU39Hcg;", "maxWidth", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "", "Landroidx/compose/ui/graphics/ANa7XE;", "backgroundGradientColors", "textColor", "", "BonusPill--ukhzSk", "(Ljava/lang/String;Landroidx/compose/ui/JQAVH;FLjava/lang/String;Ljava/util/List;JLandroidx/compose/runtime/SFMiYa;II)V", "BonusPill", "PillLeadingIcon", "(Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "PILL_CORNER_RADIUS_DP", "F", "PILL_HORIZONTAL_PADDING_DP", "PILL_VERTICAL_PADDING_DP", "PILL_ICON_SIZE_DP", "PILL_ICON_TEXT_GAP_DP", "", "PILL_TEXT_FONT_SP", "I", "", "PILL_TEXT_COLOR_ARGB", "J", "GRADIENT_STOP_0_ARGB", "GRADIENT_STOP_1_ARGB", "GRADIENT_STOP_2_ARGB", "GRADIENT_STOP_3_ARGB", "GRADIENT_STOP_4_ARGB", "DefaultPillTextColor", "DefaultPillGradient", "Ljava/util/List;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BonusPillKt {
    private static final float PILL_CORNER_RADIUS_DP;
    private static final float PILL_HORIZONTAL_PADDING_DP;
    private static final float PILL_ICON_SIZE_DP;
    private static final int PILL_TEXT_FONT_SP = 12;
    private static final float PILL_VERTICAL_PADDING_DP;
    private static final float PILL_ICON_TEXT_GAP_DP = fxz8mb.GU39Hcg.qLLw0g(3);
    private static final long PILL_TEXT_COLOR_ARGB = 4280821800L;
    private static final long DefaultPillTextColor = IvVqPzQ.zDWsfFRp(PILL_TEXT_COLOR_ARGB);
    private static final long GRADIENT_STOP_0_ARGB = 48626;
    private static final long GRADIENT_STOP_1_ARGB = 691257293;
    private static final long GRADIENT_STOP_2_ARGB = 687931162;
    private static final long GRADIENT_STOP_3_ARGB = 167837474;
    private static final long GRADIENT_STOP_4_ARGB = 352307000;
    private static final List<ANa7XE> DefaultPillGradient = CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(GRADIENT_STOP_0_ARGB)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(GRADIENT_STOP_1_ARGB)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(GRADIENT_STOP_2_ARGB)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(GRADIENT_STOP_3_ARGB)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(GRADIENT_STOP_4_ARGB))});

    static {
        float f10 = 4;
        PILL_CORNER_RADIUS_DP = fxz8mb.GU39Hcg.qLLw0g(f10);
        float f11 = 14;
        PILL_HORIZONTAL_PADDING_DP = fxz8mb.GU39Hcg.qLLw0g(f11);
        PILL_VERTICAL_PADDING_DP = fxz8mb.GU39Hcg.qLLw0g(f10);
        PILL_ICON_SIZE_DP = fxz8mb.GU39Hcg.qLLw0g(f11);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0128  */
    /* JADX WARN: Code duplicated, block: B:104:0x012c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0132  */
    /* JADX WARN: Code duplicated, block: B:107:0x0147  */
    /* JADX WARN: Code duplicated, block: B:110:0x0183  */
    /* JADX WARN: Code duplicated, block: B:114:0x0191  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9 A[PHI: r0 r2 r7 r11 r12
  0x00e9: PHI (r0v11 androidx.compose.ui.JQAVH) = (r0v5 androidx.compose.ui.JQAVH), (r0v14 androidx.compose.ui.JQAVH) binds: [B:95:0x0108, B:83:0x00e8] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r2v36 int) = (r2v19 int), (r2v37 int) binds: [B:95:0x0108, B:83:0x00e8] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r7v5 float) = (r7v3 float), (r7v2 float) binds: [B:95:0x0108, B:83:0x00e8] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r11v9 java.lang.String) = (r11v3 java.lang.String), (r11v2 java.lang.String) binds: [B:95:0x0108, B:83:0x00e8] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r12v10 java.util.List<androidx.compose.ui.graphics.ANa7XE>) = 
  (r12v7 java.util.List<androidx.compose.ui.graphics.ANa7XE>)
  (r12v6 java.util.List<androidx.compose.ui.graphics.ANa7XE>)
 binds: [B:95:0x0108, B:83:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0103  */
    /* JADX WARN: Code duplicated, block: B:96:0x010a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0118  */
    /* JADX INFO: renamed from: BonusPill--ukhzSk, reason: not valid java name */
    public static final void m2076BonusPillukhzSk(final String text, androidx.compose.ui.JQAVH jqavh, float f10, String str, List<ANa7XE> list, long j10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        float fAXYSYCVY;
        int i14;
        int i15;
        String str2;
        int i16;
        List<ANa7XE> list2;
        int i17;
        long j11;
        int i18;
        androidx.compose.ui.JQAVH jqavh3;
        final float f11;
        final long j12;
        final String str3;
        final List<ANa7XE> list3;
        List<ANa7XE> listListOf;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        final String str4;
        final float f12;
        final List<ANa7XE> list4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(text, "text");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2088358757);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(text) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    fAXYSYCVY = f10;
                    if (sFMiYaMK94T.oyaOvpOs(fAXYSYCVY)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        str2 = str;
                        if (sFMiYaMK94T.mTWLV(str2)) {
                            i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i12 |= i16;
                    }
                    if ((i10 & 24576) == 0) {
                        if ((i11 & 16) == 0) {
                            list2 = list;
                            int i20 = sFMiYaMK94T.aNB31q(list2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                            i12 |= i20;
                        } else {
                            list2 = list;
                        }
                        i12 |= i20;
                    } else {
                        list2 = list;
                    }
                    i17 = i11 & 32;
                    if (i17 != 0) {
                        if ((196608 & i10) == 0) {
                            j11 = j10;
                            if (sFMiYaMK94T.bsO5Vo(j11)) {
                                i18 = 131072;
                            } else {
                                i18 = 65536;
                            }
                            i12 |= i18;
                        }
                        if ((i12 & 74899) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                                if (i19 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                } else {
                                    jqavh3 = jqavh2;
                                }
                                if (i13 != 0) {
                                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                                }
                                if (i15 != 0) {
                                    str2 = null;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    list2 = DefaultPillGradient;
                                }
                                if (i17 != 0) {
                                    f11 = fAXYSYCVY;
                                    j12 = DefaultPillTextColor;
                                    str3 = str2;
                                }
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                                }
                                if (list2.isEmpty()) {
                                    listListOf = DefaultPillGradient;
                                } else {
                                    if (list2.size() == 1) {
                                        listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                                    } else {
                                        list3 = list2;
                                    }
                                    final androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                            int i22;
                                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                            if ((i21 & 6) == 0) {
                                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                            } else {
                                                i22 = i21;
                                            }
                                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                                sFMiYa3.qLLw0g();
                                                return;
                                            }
                                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                            }
                                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                            sFMiYa3.rJCQt16(2051552235);
                                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                            String str5 = text;
                                            Object objSgXstV = sFMiYa3.sgXstV();
                                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                                sFMiYa3.z3luKc(objSgXstV);
                                            }
                                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                            sFMiYa3.uYRSwDm();
                                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh5, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                            String str6 = str3;
                                            String str7 = text;
                                            long j13 = j12;
                                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                            if (sFMiYa3.eTQUrp() == null) {
                                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                                            }
                                            sFMiYa3.rjljd6i();
                                            if (sFMiYa3.eImdmIyv()) {
                                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                                            } else {
                                                sFMiYa3.ivfTYNl();
                                            }
                                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                            }
                                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                            if (z10) {
                                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                            }
                                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                            sFMiYa3.dUI84();
                                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                                            }
                                        }
                                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                                    sFMiYa2 = sFMiYaMK94T;
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                    jqavh4 = jqavh5;
                                    str4 = str3;
                                    f12 = f11;
                                }
                                list3 = listListOf;
                                final androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                        int i22;
                                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                        if ((i21 & 6) == 0) {
                                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                        } else {
                                            i22 = i21;
                                        }
                                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                            sFMiYa3.qLLw0g();
                                            return;
                                        }
                                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                        }
                                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                        sFMiYa3.rJCQt16(2051552235);
                                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                        String str5 = text;
                                        Object objSgXstV = sFMiYa3.sgXstV();
                                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                            sFMiYa3.z3luKc(objSgXstV);
                                        }
                                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                        sFMiYa3.uYRSwDm();
                                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh6, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                        String str6 = str3;
                                        String str7 = text;
                                        long j13 = j12;
                                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                        if (sFMiYa3.eTQUrp() == null) {
                                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                                        }
                                        sFMiYa3.rjljd6i();
                                        if (sFMiYa3.eImdmIyv()) {
                                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                                        } else {
                                            sFMiYa3.ivfTYNl();
                                        }
                                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                        }
                                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                        if (z10) {
                                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                        }
                                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                        sFMiYa3.dUI84();
                                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                                        }
                                    }
                                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                                sFMiYa2 = sFMiYaMK94T;
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                jqavh4 = jqavh6;
                                str4 = str3;
                                f12 = f11;
                            } else {
                                sFMiYaMK94T.qLLw0g();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                jqavh3 = jqavh2;
                            }
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                            }
                            if (list2.isEmpty()) {
                                listListOf = DefaultPillGradient;
                            } else {
                                if (list2.size() == 1) {
                                    listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                                } else {
                                    list3 = list2;
                                }
                                final androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                        int i22;
                                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                        if ((i21 & 6) == 0) {
                                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                        } else {
                                            i22 = i21;
                                        }
                                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                            sFMiYa3.qLLw0g();
                                            return;
                                        }
                                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                        }
                                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                        sFMiYa3.rJCQt16(2051552235);
                                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                        String str5 = text;
                                        Object objSgXstV = sFMiYa3.sgXstV();
                                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                            sFMiYa3.z3luKc(objSgXstV);
                                        }
                                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                        sFMiYa3.uYRSwDm();
                                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh7, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                        String str6 = str3;
                                        String str7 = text;
                                        long j13 = j12;
                                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                        if (sFMiYa3.eTQUrp() == null) {
                                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                                        }
                                        sFMiYa3.rjljd6i();
                                        if (sFMiYa3.eImdmIyv()) {
                                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                                        } else {
                                            sFMiYa3.ivfTYNl();
                                        }
                                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                        }
                                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                        if (z10) {
                                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                        }
                                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                        sFMiYa3.dUI84();
                                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                                        }
                                    }
                                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                                sFMiYa2 = sFMiYaMK94T;
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                jqavh4 = jqavh7;
                                str4 = str3;
                                f12 = f11;
                            }
                            list3 = listListOf;
                            final androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                    int i22;
                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i21 & 6) == 0) {
                                        i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i22 = i21;
                                    }
                                    if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                        sFMiYa3.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                    }
                                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                    CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                    androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                    ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                    sFMiYa3.rJCQt16(2051552235);
                                    boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                    String str5 = text;
                                    Object objSgXstV = sFMiYa3.sgXstV();
                                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                        sFMiYa3.z3luKc(objSgXstV);
                                    }
                                    float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                    sFMiYa3.uYRSwDm();
                                    boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh8, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                    String str6 = str3;
                                    String str7 = text;
                                    long j13 = j12;
                                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                    RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                    if (sFMiYa3.eTQUrp() == null) {
                                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                                    }
                                    sFMiYa3.rjljd6i();
                                    if (sFMiYa3.eImdmIyv()) {
                                        sFMiYa3.rrOpSI(function0EszJ2B0a);
                                    } else {
                                        sFMiYa3.ivfTYNl();
                                    }
                                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                    }
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                    BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                    if (z10) {
                                        jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                    }
                                    HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                    sFMiYa3.dUI84();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                }
                            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                            sFMiYa2 = sFMiYaMK94T;
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh8;
                            str4 = str3;
                            f12 = f11;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            jqavh4 = jqavh2;
                            f12 = fAXYSYCVY;
                            sFMiYa2 = sFMiYaMK94T;
                            str4 = str2;
                            j12 = j11;
                        }
                        list4 = list2;
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i12 |= 196608;
                    j11 = j10;
                    if ((i12 & 74899) == 74898) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        } else {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                        }
                        if (list2.isEmpty()) {
                            listListOf = DefaultPillGradient;
                        } else {
                            if (list2.size() == 1) {
                                listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                            } else {
                                list3 = list2;
                            }
                            final androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                    int i22;
                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i21 & 6) == 0) {
                                        i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i22 = i21;
                                    }
                                    if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                        sFMiYa3.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                    }
                                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                    CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                    androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                    ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                    sFMiYa3.rJCQt16(2051552235);
                                    boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                    String str5 = text;
                                    Object objSgXstV = sFMiYa3.sgXstV();
                                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                        sFMiYa3.z3luKc(objSgXstV);
                                    }
                                    float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                    sFMiYa3.uYRSwDm();
                                    boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh9, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                    String str6 = str3;
                                    String str7 = text;
                                    long j13 = j12;
                                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                    RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                    if (sFMiYa3.eTQUrp() == null) {
                                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                                    }
                                    sFMiYa3.rjljd6i();
                                    if (sFMiYa3.eImdmIyv()) {
                                        sFMiYa3.rrOpSI(function0EszJ2B0a);
                                    } else {
                                        sFMiYa3.ivfTYNl();
                                    }
                                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                    }
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                    BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                    if (z10) {
                                        jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                    }
                                    HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                    sFMiYa3.dUI84();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                }
                            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                            sFMiYa2 = sFMiYaMK94T;
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh9;
                            str4 = str3;
                            f12 = f11;
                        }
                        list3 = listListOf;
                        final androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh10, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh10;
                        str4 = str3;
                        f12 = f11;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        } else {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                        }
                        if (list2.isEmpty()) {
                            listListOf = DefaultPillGradient;
                        } else {
                            if (list2.size() == 1) {
                                listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                            } else {
                                list3 = list2;
                            }
                            final androidx.compose.ui.JQAVH jqavh11 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                    int i22;
                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i21 & 6) == 0) {
                                        i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i22 = i21;
                                    }
                                    if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                        sFMiYa3.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                    }
                                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                    CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                    androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                    ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                    sFMiYa3.rJCQt16(2051552235);
                                    boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                    String str5 = text;
                                    Object objSgXstV = sFMiYa3.sgXstV();
                                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                        sFMiYa3.z3luKc(objSgXstV);
                                    }
                                    float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                    sFMiYa3.uYRSwDm();
                                    boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh11, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                    String str6 = str3;
                                    String str7 = text;
                                    long j13 = j12;
                                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                    RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                    if (sFMiYa3.eTQUrp() == null) {
                                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                                    }
                                    sFMiYa3.rjljd6i();
                                    if (sFMiYa3.eImdmIyv()) {
                                        sFMiYa3.rrOpSI(function0EszJ2B0a);
                                    } else {
                                        sFMiYa3.ivfTYNl();
                                    }
                                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                    }
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                    BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                    if (z10) {
                                        jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                    }
                                    HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                    sFMiYa3.dUI84();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                }
                            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                            sFMiYa2 = sFMiYaMK94T;
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh11;
                            str4 = str3;
                            f12 = f11;
                        }
                        list3 = listListOf;
                        final androidx.compose.ui.JQAVH jqavh12 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh12, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh12;
                        str4 = str3;
                        f12 = f11;
                    }
                    list4 = list2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 3072;
                str2 = str;
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        list2 = list;
                        if (sFMiYaMK94T.aNB31q(list2)) {
                        }
                        i12 |= i20;
                    } else {
                        list2 = list;
                    }
                    i12 |= i20;
                } else {
                    list2 = list;
                }
                i17 = i11 & 32;
                if (i17 != 0) {
                    if ((196608 & i10) == 0) {
                        j11 = j10;
                        if (sFMiYaMK94T.bsO5Vo(j11)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 74899) == 74898) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        } else {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                        }
                        if (list2.isEmpty()) {
                            listListOf = DefaultPillGradient;
                        } else {
                            if (list2.size() == 1) {
                                listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                            } else {
                                list3 = list2;
                            }
                            final androidx.compose.ui.JQAVH jqavh13 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                    int i22;
                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i21 & 6) == 0) {
                                        i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i22 = i21;
                                    }
                                    if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                        sFMiYa3.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                    }
                                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                    CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                    androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                    ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                    sFMiYa3.rJCQt16(2051552235);
                                    boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                    String str5 = text;
                                    Object objSgXstV = sFMiYa3.sgXstV();
                                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                        sFMiYa3.z3luKc(objSgXstV);
                                    }
                                    float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                    sFMiYa3.uYRSwDm();
                                    boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh13, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                    String str6 = str3;
                                    String str7 = text;
                                    long j13 = j12;
                                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                    RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                    if (sFMiYa3.eTQUrp() == null) {
                                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                                    }
                                    sFMiYa3.rjljd6i();
                                    if (sFMiYa3.eImdmIyv()) {
                                        sFMiYa3.rrOpSI(function0EszJ2B0a);
                                    } else {
                                        sFMiYa3.ivfTYNl();
                                    }
                                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                    }
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                    BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                    if (z10) {
                                        jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                    }
                                    HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                    sFMiYa3.dUI84();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                }
                            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                            sFMiYa2 = sFMiYaMK94T;
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh13;
                            str4 = str3;
                            f12 = f11;
                        }
                        list3 = listListOf;
                        final androidx.compose.ui.JQAVH jqavh14 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh14, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh14;
                        str4 = str3;
                        f12 = f11;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        } else {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                        }
                        if (list2.isEmpty()) {
                            listListOf = DefaultPillGradient;
                        } else {
                            if (list2.size() == 1) {
                                listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                            } else {
                                list3 = list2;
                            }
                            final androidx.compose.ui.JQAVH jqavh15 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                    int i22;
                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i21 & 6) == 0) {
                                        i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i22 = i21;
                                    }
                                    if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                        sFMiYa3.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                    }
                                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                    CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                    androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                    ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                    sFMiYa3.rJCQt16(2051552235);
                                    boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                    String str5 = text;
                                    Object objSgXstV = sFMiYa3.sgXstV();
                                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                        sFMiYa3.z3luKc(objSgXstV);
                                    }
                                    float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                    sFMiYa3.uYRSwDm();
                                    boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh15, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                    String str6 = str3;
                                    String str7 = text;
                                    long j13 = j12;
                                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                    RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                    if (sFMiYa3.eTQUrp() == null) {
                                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                                    }
                                    sFMiYa3.rjljd6i();
                                    if (sFMiYa3.eImdmIyv()) {
                                        sFMiYa3.rrOpSI(function0EszJ2B0a);
                                    } else {
                                        sFMiYa3.ivfTYNl();
                                    }
                                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                    }
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                    BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                    if (z10) {
                                        jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                    }
                                    HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                    sFMiYa3.dUI84();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                }
                            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                            sFMiYa2 = sFMiYaMK94T;
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh15;
                            str4 = str3;
                            f12 = f11;
                        }
                        list3 = listListOf;
                        final androidx.compose.ui.JQAVH jqavh16 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh16, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh16;
                        str4 = str3;
                        f12 = f11;
                    }
                    list4 = list2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                j11 = j10;
                if ((i12 & 74899) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh17 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh17, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh17;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh18 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh18, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh18;
                    str4 = str3;
                    f12 = f11;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh19 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh19, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh19;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh110 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh110, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh110;
                    str4 = str3;
                    f12 = f11;
                }
                list4 = list2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            fAXYSYCVY = f10;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    str2 = str;
                    if (sFMiYaMK94T.mTWLV(str2)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        list2 = list;
                        if (sFMiYaMK94T.aNB31q(list2)) {
                        }
                        i12 |= i20;
                    } else {
                        list2 = list;
                    }
                    i12 |= i20;
                } else {
                    list2 = list;
                }
                i17 = i11 & 32;
                if (i17 != 0) {
                    if ((196608 & i10) == 0) {
                        j11 = j10;
                        if (sFMiYaMK94T.bsO5Vo(j11)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 74899) == 74898) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        } else {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                        }
                        if (list2.isEmpty()) {
                            listListOf = DefaultPillGradient;
                        } else {
                            if (list2.size() == 1) {
                                listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                            } else {
                                list3 = list2;
                            }
                            final androidx.compose.ui.JQAVH jqavh111 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                    int i22;
                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i21 & 6) == 0) {
                                        i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i22 = i21;
                                    }
                                    if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                        sFMiYa3.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                    }
                                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                    CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                    androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                    ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                    sFMiYa3.rJCQt16(2051552235);
                                    boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                    String str5 = text;
                                    Object objSgXstV = sFMiYa3.sgXstV();
                                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                        sFMiYa3.z3luKc(objSgXstV);
                                    }
                                    float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                    sFMiYa3.uYRSwDm();
                                    boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh111, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                    String str6 = str3;
                                    String str7 = text;
                                    long j13 = j12;
                                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                    RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                    if (sFMiYa3.eTQUrp() == null) {
                                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                                    }
                                    sFMiYa3.rjljd6i();
                                    if (sFMiYa3.eImdmIyv()) {
                                        sFMiYa3.rrOpSI(function0EszJ2B0a);
                                    } else {
                                        sFMiYa3.ivfTYNl();
                                    }
                                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                    }
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                    BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                    if (z10) {
                                        jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                    }
                                    HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                    sFMiYa3.dUI84();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                }
                            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                            sFMiYa2 = sFMiYaMK94T;
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh111;
                            str4 = str3;
                            f12 = f11;
                        }
                        list3 = listListOf;
                        final androidx.compose.ui.JQAVH jqavh112 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh112, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh112;
                        str4 = str3;
                        f12 = f11;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        } else {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                        }
                        if (list2.isEmpty()) {
                            listListOf = DefaultPillGradient;
                        } else {
                            if (list2.size() == 1) {
                                listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                            } else {
                                list3 = list2;
                            }
                            final androidx.compose.ui.JQAVH jqavh113 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                    int i22;
                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i21 & 6) == 0) {
                                        i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i22 = i21;
                                    }
                                    if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                        sFMiYa3.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                    }
                                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                    CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                    androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                    ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                    sFMiYa3.rJCQt16(2051552235);
                                    boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                    String str5 = text;
                                    Object objSgXstV = sFMiYa3.sgXstV();
                                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                        sFMiYa3.z3luKc(objSgXstV);
                                    }
                                    float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                    sFMiYa3.uYRSwDm();
                                    boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh113, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                    String str6 = str3;
                                    String str7 = text;
                                    long j13 = j12;
                                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                    RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                    if (sFMiYa3.eTQUrp() == null) {
                                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                                    }
                                    sFMiYa3.rjljd6i();
                                    if (sFMiYa3.eImdmIyv()) {
                                        sFMiYa3.rrOpSI(function0EszJ2B0a);
                                    } else {
                                        sFMiYa3.ivfTYNl();
                                    }
                                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                    }
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                    BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                    if (z10) {
                                        jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                    }
                                    HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                    sFMiYa3.dUI84();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                }
                            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                            sFMiYa2 = sFMiYaMK94T;
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh113;
                            str4 = str3;
                            f12 = f11;
                        }
                        list3 = listListOf;
                        final androidx.compose.ui.JQAVH jqavh114 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh114, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh114;
                        str4 = str3;
                        f12 = f11;
                    }
                    list4 = list2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                j11 = j10;
                if ((i12 & 74899) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh115 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh115, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh115;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh116 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh116, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh116;
                    str4 = str3;
                    f12 = f11;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh117 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh117, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh117;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh118 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh118, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh118;
                    str4 = str3;
                    f12 = f11;
                }
                list4 = list2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            str2 = str;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    list2 = list;
                    if (sFMiYaMK94T.aNB31q(list2)) {
                    }
                    i12 |= i20;
                } else {
                    list2 = list;
                }
                i12 |= i20;
            } else {
                list2 = list;
            }
            i17 = i11 & 32;
            if (i17 != 0) {
                if ((196608 & i10) == 0) {
                    j11 = j10;
                    if (sFMiYaMK94T.bsO5Vo(j11)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i12 |= i18;
                }
                if ((i12 & 74899) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh119 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh119, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh119;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh1110 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1110, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh1110;
                    str4 = str3;
                    f12 = f11;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh1111 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1111, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh1111;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh1112 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1112, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh1112;
                    str4 = str3;
                    f12 = f11;
                }
                list4 = list2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            j11 = j10;
            if ((i12 & 74899) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                }
                if (list2.isEmpty()) {
                    listListOf = DefaultPillGradient;
                } else {
                    if (list2.size() == 1) {
                        listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                    } else {
                        list3 = list2;
                    }
                    final androidx.compose.ui.JQAVH jqavh1113 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1113, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh1113;
                    str4 = str3;
                    f12 = f11;
                }
                list3 = listListOf;
                final androidx.compose.ui.JQAVH jqavh1114 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                        int i22;
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i21 & 6) == 0) {
                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i22 = i21;
                        }
                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                        sFMiYa3.rJCQt16(2051552235);
                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                        String str5 = text;
                        Object objSgXstV = sFMiYa3.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                            sFMiYa3.z3luKc(objSgXstV);
                        }
                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                        sFMiYa3.uYRSwDm();
                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1114, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                        String str6 = str3;
                        String str7 = text;
                        long j13 = j12;
                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                        if (z10) {
                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                        }
                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1114;
                str4 = str3;
                f12 = f11;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                }
                if (list2.isEmpty()) {
                    listListOf = DefaultPillGradient;
                } else {
                    if (list2.size() == 1) {
                        listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                    } else {
                        list3 = list2;
                    }
                    final androidx.compose.ui.JQAVH jqavh1115 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1115, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh1115;
                    str4 = str3;
                    f12 = f11;
                }
                list3 = listListOf;
                final androidx.compose.ui.JQAVH jqavh1116 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                        int i22;
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i21 & 6) == 0) {
                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i22 = i21;
                        }
                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                        sFMiYa3.rJCQt16(2051552235);
                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                        String str5 = text;
                        Object objSgXstV = sFMiYa3.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                            sFMiYa3.z3luKc(objSgXstV);
                        }
                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                        sFMiYa3.uYRSwDm();
                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1116, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                        String str6 = str3;
                        String str7 = text;
                        long j13 = j12;
                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                        if (z10) {
                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                        }
                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1116;
                str4 = str3;
                f12 = f11;
            }
            list4 = list2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                fAXYSYCVY = f10;
                if (sFMiYaMK94T.oyaOvpOs(fAXYSYCVY)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    str2 = str;
                    if (sFMiYaMK94T.mTWLV(str2)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        list2 = list;
                        if (sFMiYaMK94T.aNB31q(list2)) {
                        }
                        i12 |= i20;
                    } else {
                        list2 = list;
                    }
                    i12 |= i20;
                } else {
                    list2 = list;
                }
                i17 = i11 & 32;
                if (i17 != 0) {
                    if ((196608 & i10) == 0) {
                        j11 = j10;
                        if (sFMiYaMK94T.bsO5Vo(j11)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 74899) == 74898) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        } else {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                        }
                        if (list2.isEmpty()) {
                            listListOf = DefaultPillGradient;
                        } else {
                            if (list2.size() == 1) {
                                listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                            } else {
                                list3 = list2;
                            }
                            final androidx.compose.ui.JQAVH jqavh1117 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                    int i22;
                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i21 & 6) == 0) {
                                        i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i22 = i21;
                                    }
                                    if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                        sFMiYa3.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                    }
                                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                    CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                    androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                    ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                    sFMiYa3.rJCQt16(2051552235);
                                    boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                    String str5 = text;
                                    Object objSgXstV = sFMiYa3.sgXstV();
                                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                        sFMiYa3.z3luKc(objSgXstV);
                                    }
                                    float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                    sFMiYa3.uYRSwDm();
                                    boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1117, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                    String str6 = str3;
                                    String str7 = text;
                                    long j13 = j12;
                                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                    RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                    if (sFMiYa3.eTQUrp() == null) {
                                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                                    }
                                    sFMiYa3.rjljd6i();
                                    if (sFMiYa3.eImdmIyv()) {
                                        sFMiYa3.rrOpSI(function0EszJ2B0a);
                                    } else {
                                        sFMiYa3.ivfTYNl();
                                    }
                                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                    }
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                    BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                    if (z10) {
                                        jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                    }
                                    HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                    sFMiYa3.dUI84();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                }
                            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                            sFMiYa2 = sFMiYaMK94T;
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh1117;
                            str4 = str3;
                            f12 = f11;
                        }
                        list3 = listListOf;
                        final androidx.compose.ui.JQAVH jqavh1118 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1118, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh1118;
                        str4 = str3;
                        f12 = f11;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        } else {
                            if (i19 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                            }
                            if (i15 != 0) {
                                str2 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                list2 = DefaultPillGradient;
                            }
                            if (i17 != 0) {
                                f11 = fAXYSYCVY;
                                j12 = DefaultPillTextColor;
                                str3 = str2;
                            } else {
                                f11 = fAXYSYCVY;
                                str3 = str2;
                                j12 = j11;
                            }
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                        }
                        if (list2.isEmpty()) {
                            listListOf = DefaultPillGradient;
                        } else {
                            if (list2.size() == 1) {
                                listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                            } else {
                                list3 = list2;
                            }
                            final androidx.compose.ui.JQAVH jqavh1119 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                    int i22;
                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i21 & 6) == 0) {
                                        i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i22 = i21;
                                    }
                                    if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                        sFMiYa3.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                    }
                                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                    CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                    androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                    ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                    sFMiYa3.rJCQt16(2051552235);
                                    boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                    String str5 = text;
                                    Object objSgXstV = sFMiYa3.sgXstV();
                                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                        sFMiYa3.z3luKc(objSgXstV);
                                    }
                                    float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                    sFMiYa3.uYRSwDm();
                                    boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1119, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                    String str6 = str3;
                                    String str7 = text;
                                    long j13 = j12;
                                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                    RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                    if (sFMiYa3.eTQUrp() == null) {
                                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                                    }
                                    sFMiYa3.rjljd6i();
                                    if (sFMiYa3.eImdmIyv()) {
                                        sFMiYa3.rrOpSI(function0EszJ2B0a);
                                    } else {
                                        sFMiYa3.ivfTYNl();
                                    }
                                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                    }
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                    BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                    if (z10) {
                                        jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                    }
                                    HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                    sFMiYa3.dUI84();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                }
                            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                            sFMiYa2 = sFMiYaMK94T;
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh1119;
                            str4 = str3;
                            f12 = f11;
                        }
                        list3 = listListOf;
                        final androidx.compose.ui.JQAVH jqavh11110 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh11110, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh11110;
                        str4 = str3;
                        f12 = f11;
                    }
                    list4 = list2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                j11 = j10;
                if ((i12 & 74899) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh11111 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh11111, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh11111;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh11112 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh11112, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh11112;
                    str4 = str3;
                    f12 = f11;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh11113 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh11113, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh11113;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh11114 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh11114, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh11114;
                    str4 = str3;
                    f12 = f11;
                }
                list4 = list2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            str2 = str;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    list2 = list;
                    if (sFMiYaMK94T.aNB31q(list2)) {
                    }
                    i12 |= i20;
                } else {
                    list2 = list;
                }
                i12 |= i20;
            } else {
                list2 = list;
            }
            i17 = i11 & 32;
            if (i17 != 0) {
                if ((196608 & i10) == 0) {
                    j11 = j10;
                    if (sFMiYaMK94T.bsO5Vo(j11)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i12 |= i18;
                }
                if ((i12 & 74899) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh11115 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh11115, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh11115;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh11116 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh11116, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh11116;
                    str4 = str3;
                    f12 = f11;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh11117 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh11117, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh11117;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh11118 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh11118, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh11118;
                    str4 = str3;
                    f12 = f11;
                }
                list4 = list2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            j11 = j10;
            if ((i12 & 74899) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                }
                if (list2.isEmpty()) {
                    listListOf = DefaultPillGradient;
                } else {
                    if (list2.size() == 1) {
                        listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                    } else {
                        list3 = list2;
                    }
                    final androidx.compose.ui.JQAVH jqavh11119 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh11119, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh11119;
                    str4 = str3;
                    f12 = f11;
                }
                list3 = listListOf;
                final androidx.compose.ui.JQAVH jqavh111110 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                        int i22;
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i21 & 6) == 0) {
                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i22 = i21;
                        }
                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                        sFMiYa3.rJCQt16(2051552235);
                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                        String str5 = text;
                        Object objSgXstV = sFMiYa3.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                            sFMiYa3.z3luKc(objSgXstV);
                        }
                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                        sFMiYa3.uYRSwDm();
                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh111110, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                        String str6 = str3;
                        String str7 = text;
                        long j13 = j12;
                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                        if (z10) {
                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                        }
                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh111110;
                str4 = str3;
                f12 = f11;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                }
                if (list2.isEmpty()) {
                    listListOf = DefaultPillGradient;
                } else {
                    if (list2.size() == 1) {
                        listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                    } else {
                        list3 = list2;
                    }
                    final androidx.compose.ui.JQAVH jqavh111111 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh111111, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh111111;
                    str4 = str3;
                    f12 = f11;
                }
                list3 = listListOf;
                final androidx.compose.ui.JQAVH jqavh111112 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                        int i22;
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i21 & 6) == 0) {
                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i22 = i21;
                        }
                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                        sFMiYa3.rJCQt16(2051552235);
                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                        String str5 = text;
                        Object objSgXstV = sFMiYa3.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                            sFMiYa3.z3luKc(objSgXstV);
                        }
                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                        sFMiYa3.uYRSwDm();
                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh111112, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                        String str6 = str3;
                        String str7 = text;
                        long j13 = j12;
                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                        if (z10) {
                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                        }
                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh111112;
                str4 = str3;
                f12 = f11;
            }
            list4 = list2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        fAXYSYCVY = f10;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                str2 = str;
                if (sFMiYaMK94T.mTWLV(str2)) {
                    i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i16;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    list2 = list;
                    if (sFMiYaMK94T.aNB31q(list2)) {
                    }
                    i12 |= i20;
                } else {
                    list2 = list;
                }
                i12 |= i20;
            } else {
                list2 = list;
            }
            i17 = i11 & 32;
            if (i17 != 0) {
                if ((196608 & i10) == 0) {
                    j11 = j10;
                    if (sFMiYaMK94T.bsO5Vo(j11)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i12 |= i18;
                }
                if ((i12 & 74899) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh111113 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh111113, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh111113;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh111114 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh111114, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh111114;
                    str4 = str3;
                    f12 = f11;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    } else {
                        if (i19 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                        }
                        if (i15 != 0) {
                            str2 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            list2 = DefaultPillGradient;
                        }
                        if (i17 != 0) {
                            f11 = fAXYSYCVY;
                            j12 = DefaultPillTextColor;
                            str3 = str2;
                        } else {
                            f11 = fAXYSYCVY;
                            str3 = str2;
                            j12 = j11;
                        }
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                    }
                    if (list2.isEmpty()) {
                        listListOf = DefaultPillGradient;
                    } else {
                        if (list2.size() == 1) {
                            listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                        } else {
                            list3 = list2;
                        }
                        final androidx.compose.ui.JQAVH jqavh111115 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                                int i22;
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                                }
                                float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                                CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                                androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                                ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                                ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                                sFMiYa3.rJCQt16(2051552235);
                                boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                                String str5 = text;
                                Object objSgXstV = sFMiYa3.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                    sFMiYa3.z3luKc(objSgXstV);
                                }
                                float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                                sFMiYa3.uYRSwDm();
                                boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh111115, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                                String str6 = str3;
                                String str7 = text;
                                long j13 = j12;
                                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                                RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                                if (sFMiYa3.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa3.rjljd6i();
                                if (sFMiYa3.eImdmIyv()) {
                                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                                } else {
                                    sFMiYa3.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                                BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                                if (z10) {
                                    jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                                }
                                HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                                sFMiYa3.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh111115;
                        str4 = str3;
                        f12 = f11;
                    }
                    list3 = listListOf;
                    final androidx.compose.ui.JQAVH jqavh111116 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh111116, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh111116;
                    str4 = str3;
                    f12 = f11;
                }
                list4 = list2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            j11 = j10;
            if ((i12 & 74899) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                }
                if (list2.isEmpty()) {
                    listListOf = DefaultPillGradient;
                } else {
                    if (list2.size() == 1) {
                        listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                    } else {
                        list3 = list2;
                    }
                    final androidx.compose.ui.JQAVH jqavh111117 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh111117, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh111117;
                    str4 = str3;
                    f12 = f11;
                }
                list3 = listListOf;
                final androidx.compose.ui.JQAVH jqavh111118 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                        int i22;
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i21 & 6) == 0) {
                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i22 = i21;
                        }
                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                        sFMiYa3.rJCQt16(2051552235);
                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                        String str5 = text;
                        Object objSgXstV = sFMiYa3.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                            sFMiYa3.z3luKc(objSgXstV);
                        }
                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                        sFMiYa3.uYRSwDm();
                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh111118, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                        String str6 = str3;
                        String str7 = text;
                        long j13 = j12;
                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                        if (z10) {
                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                        }
                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh111118;
                str4 = str3;
                f12 = f11;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                }
                if (list2.isEmpty()) {
                    listListOf = DefaultPillGradient;
                } else {
                    if (list2.size() == 1) {
                        listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                    } else {
                        list3 = list2;
                    }
                    final androidx.compose.ui.JQAVH jqavh111119 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh111119, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh111119;
                    str4 = str3;
                    f12 = f11;
                }
                list3 = listListOf;
                final androidx.compose.ui.JQAVH jqavh1111110 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                        int i22;
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i21 & 6) == 0) {
                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i22 = i21;
                        }
                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                        sFMiYa3.rJCQt16(2051552235);
                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                        String str5 = text;
                        Object objSgXstV = sFMiYa3.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                            sFMiYa3.z3luKc(objSgXstV);
                        }
                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                        sFMiYa3.uYRSwDm();
                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1111110, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                        String str6 = str3;
                        String str7 = text;
                        long j13 = j12;
                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                        if (z10) {
                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                        }
                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1111110;
                str4 = str3;
                f12 = f11;
            }
            list4 = list2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        str2 = str;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                list2 = list;
                if (sFMiYaMK94T.aNB31q(list2)) {
                }
                i12 |= i20;
            } else {
                list2 = list;
            }
            i12 |= i20;
        } else {
            list2 = list;
        }
        i17 = i11 & 32;
        if (i17 != 0) {
            if ((196608 & i10) == 0) {
                j11 = j10;
                if (sFMiYaMK94T.bsO5Vo(j11)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i12 |= i18;
            }
            if ((i12 & 74899) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                }
                if (list2.isEmpty()) {
                    listListOf = DefaultPillGradient;
                } else {
                    if (list2.size() == 1) {
                        listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                    } else {
                        list3 = list2;
                    }
                    final androidx.compose.ui.JQAVH jqavh1111111 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1111111, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh1111111;
                    str4 = str3;
                    f12 = f11;
                }
                list3 = listListOf;
                final androidx.compose.ui.JQAVH jqavh1111112 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                        int i22;
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i21 & 6) == 0) {
                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i22 = i21;
                        }
                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                        sFMiYa3.rJCQt16(2051552235);
                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                        String str5 = text;
                        Object objSgXstV = sFMiYa3.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                            sFMiYa3.z3luKc(objSgXstV);
                        }
                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                        sFMiYa3.uYRSwDm();
                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1111112, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                        String str6 = str3;
                        String str7 = text;
                        long j13 = j12;
                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                        if (z10) {
                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                        }
                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1111112;
                str4 = str3;
                f12 = f11;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                } else {
                    if (i19 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        list2 = DefaultPillGradient;
                    }
                    if (i17 != 0) {
                        f11 = fAXYSYCVY;
                        j12 = DefaultPillTextColor;
                        str3 = str2;
                    } else {
                        f11 = fAXYSYCVY;
                        str3 = str2;
                        j12 = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
                }
                if (list2.isEmpty()) {
                    listListOf = DefaultPillGradient;
                } else {
                    if (list2.size() == 1) {
                        listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                    } else {
                        list3 = list2;
                    }
                    final androidx.compose.ui.JQAVH jqavh1111113 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                            int i22;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i21 & 6) == 0) {
                                i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i22 = i21;
                            }
                            if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                            }
                            float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                            CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                            androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                            ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                            ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                            sFMiYa3.rJCQt16(2051552235);
                            boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                            String str5 = text;
                            Object objSgXstV = sFMiYa3.sgXstV();
                            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                                sFMiYa3.z3luKc(objSgXstV);
                            }
                            float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                            sFMiYa3.uYRSwDm();
                            boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1111113, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                            String str6 = str3;
                            String str7 = text;
                            long j13 = j12;
                            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                            if (z10) {
                                jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                            }
                            HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                            sFMiYa3.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh1111113;
                    str4 = str3;
                    f12 = f11;
                }
                list3 = listListOf;
                final androidx.compose.ui.JQAVH jqavh1111114 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                        int i22;
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i21 & 6) == 0) {
                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i22 = i21;
                        }
                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                        sFMiYa3.rJCQt16(2051552235);
                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                        String str5 = text;
                        Object objSgXstV = sFMiYa3.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                            sFMiYa3.z3luKc(objSgXstV);
                        }
                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                        sFMiYa3.uYRSwDm();
                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1111114, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                        String str6 = str3;
                        String str7 = text;
                        long j13 = j12;
                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                        if (z10) {
                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                        }
                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1111114;
                str4 = str3;
                f12 = f11;
            }
            list4 = list2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 196608;
        j11 = j10;
        if ((i12 & 74899) == 74898) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i19 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                }
                if (i15 != 0) {
                    str2 = null;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    list2 = DefaultPillGradient;
                }
                if (i17 != 0) {
                    f11 = fAXYSYCVY;
                    j12 = DefaultPillTextColor;
                    str3 = str2;
                } else {
                    f11 = fAXYSYCVY;
                    str3 = str2;
                    j12 = j11;
                }
            } else {
                if (i19 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                }
                if (i15 != 0) {
                    str2 = null;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    list2 = DefaultPillGradient;
                }
                if (i17 != 0) {
                    f11 = fAXYSYCVY;
                    j12 = DefaultPillTextColor;
                    str3 = str2;
                } else {
                    f11 = fAXYSYCVY;
                    str3 = str2;
                    j12 = j11;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
            }
            if (list2.isEmpty()) {
                listListOf = DefaultPillGradient;
            } else {
                if (list2.size() == 1) {
                    listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                } else {
                    list3 = list2;
                }
                final androidx.compose.ui.JQAVH jqavh1111115 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                        int i22;
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i21 & 6) == 0) {
                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i22 = i21;
                        }
                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                        sFMiYa3.rJCQt16(2051552235);
                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                        String str5 = text;
                        Object objSgXstV = sFMiYa3.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                            sFMiYa3.z3luKc(objSgXstV);
                        }
                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                        sFMiYa3.uYRSwDm();
                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1111115, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                        String str6 = str3;
                        String str7 = text;
                        long j13 = j12;
                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                        if (z10) {
                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                        }
                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1111115;
                str4 = str3;
                f12 = f11;
            }
            list3 = listListOf;
            final androidx.compose.ui.JQAVH jqavh1111116 = jqavh3;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                    int i22;
                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i21 & 6) == 0) {
                        i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                    } else {
                        i22 = i21;
                    }
                    if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                    }
                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                    CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                    androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                    ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                    sFMiYa3.rJCQt16(2051552235);
                    boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                    String str5 = text;
                    Object objSgXstV = sFMiYa3.sgXstV();
                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                        sFMiYa3.z3luKc(objSgXstV);
                    }
                    float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                    sFMiYa3.uYRSwDm();
                    boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1111116, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                    String str6 = str3;
                    String str7 = text;
                    long j13 = j12;
                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                    RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                    if (sFMiYa3.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa3.rjljd6i();
                    if (sFMiYa3.eImdmIyv()) {
                        sFMiYa3.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYa3.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                    if (z10) {
                        jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                    }
                    HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                    sFMiYa3.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
            sFMiYa2 = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh1111116;
            str4 = str3;
            f12 = f11;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i19 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                }
                if (i15 != 0) {
                    str2 = null;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    list2 = DefaultPillGradient;
                }
                if (i17 != 0) {
                    f11 = fAXYSYCVY;
                    j12 = DefaultPillTextColor;
                    str3 = str2;
                } else {
                    f11 = fAXYSYCVY;
                    str3 = str2;
                    j12 = j11;
                }
            } else {
                if (i19 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    fAXYSYCVY = fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
                }
                if (i15 != 0) {
                    str2 = null;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    list2 = DefaultPillGradient;
                }
                if (i17 != 0) {
                    f11 = fAXYSYCVY;
                    j12 = DefaultPillTextColor;
                    str3 = str2;
                } else {
                    f11 = fAXYSYCVY;
                    str3 = str2;
                    j12 = j11;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2088358757, i12, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill (BonusPill.kt:95)");
            }
            if (list2.isEmpty()) {
                listListOf = DefaultPillGradient;
            } else {
                if (list2.size() == 1) {
                    listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{list2.get(0), list2.get(0)});
                } else {
                    list3 = list2;
                }
                final androidx.compose.ui.JQAVH jqavh1111117 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                        int i22;
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i21 & 6) == 0) {
                            i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i22 = i21;
                        }
                        if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                        }
                        float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                        CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                        androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                        ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                        sFMiYa3.rJCQt16(2051552235);
                        boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                        String str5 = text;
                        Object objSgXstV = sFMiYa3.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                            sFMiYa3.z3luKc(objSgXstV);
                        }
                        float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                        sFMiYa3.uYRSwDm();
                        boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                        androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1111117, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                        String str6 = str3;
                        String str7 = text;
                        long j13 = j12;
                        UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                        if (z10) {
                            jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                        }
                        HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1111117;
                str4 = str3;
                f12 = f11;
            }
            list3 = listListOf;
            final androidx.compose.ui.JQAVH jqavh1111118 = jqavh3;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(449877509, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.customviews.bonusextension.BonusPillKt$BonusPill$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i21) {
                    int i22;
                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i21 & 6) == 0) {
                        i22 = i21 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                    } else {
                        i22 = i21;
                    }
                    if ((i22 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(449877509, i22, -1, "net.one97.storefront.view.customviews.bonusextension.BonusPill.<anonymous> (BonusPill.kt:110)");
                    }
                    float fIvfTYNl = !fxz8mb.GU39Hcg.uTIfLNK0(f11, fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY()) ? f11 : BoxWithConstraints.ivfTYNl();
                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl());
                    CWlPQz9u cWlPQz9uEszJ2B0a = BgOcqi.eszJ2B0a(0, sFMiYa3, 0, 1);
                    long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6);
                    androidx.compose.ui.text.font.VI3TfJlk interFontMedium = TypeKt.getInterFontMedium();
                    ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, nonScaledSp, mY3jR.qLLw0g(), null, null, interFontMedium, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
                    sFMiYa3.rJCQt16(2051552235);
                    boolean zMTWLV = sFMiYa3.mTWLV(text) | sFMiYa3.mTWLV(cWlPQz9uEszJ2B0a) | sFMiYa3.mTWLV(lNd998w);
                    String str5 = text;
                    Object objSgXstV = sFMiYa3.sgXstV();
                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(fxz8mb.NUIvmoc.dUI84(CWlPQz9u.aXYSYCVY(cWlPQz9uEszJ2B0a, str5, zTkvew3, 0, false, 0, 0L, null, null, null, false, 1020, null).nyeBEo())));
                        sFMiYa3.z3luKc(objSgXstV);
                    }
                    float fRJCQt16 = ((fxz8mb.GU39Hcg) objSgXstV).rJCQt16();
                    sFMiYa3.uYRSwDm();
                    boolean z10 = fxz8mb.GU39Hcg.zPJpxWz(fRJCQt16, ((fxz8mb.GU39Hcg) ComparisonsKt.maxOf(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fIvfTYNl - fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BonusPillKt.PILL_HORIZONTAL_PADDING_DP + BonusPillKt.PILL_HORIZONTAL_PADDING_DP) + BonusPillKt.PILL_ICON_SIZE_DP) + BonusPillKt.PILL_ICON_TEXT_GAP_DP))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g((float) 0)))).rJCQt16()) > 0;
                    androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eImdmIyv(jqavh1111118, 0.0f, fIvfTYNl, 1, null).ivfTYNl(z10 ? Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fIvfTYNl) : Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null)), r11p5ikb.GU39Hcg.ivfTYNl(BonusPillKt.PILL_CORNER_RADIUS_DP)), BcXKTU.MY3jR.eLbhX59K(BcXKTU.Companion, list3, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), BonusPillKt.PILL_HORIZONTAL_PADDING_DP, BonusPillKt.PILL_VERTICAL_PADDING_DP);
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                    String str6 = str3;
                    String str7 = text;
                    long j13 = j12;
                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa3, 48);
                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                    RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                    if (sFMiYa3.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa3.rjljd6i();
                    if (sFMiYa3.eImdmIyv()) {
                        sFMiYa3.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYa3.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    BonusPillKt.PillLeadingIcon(str6, sFMiYa3, 0);
                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a;
                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(jqavhIvfTYNl, BonusPillKt.PILL_ICON_TEXT_GAP_DP), sFMiYa3, 6);
                    if (z10) {
                        jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, jqavhIvfTYNl, 1.0f, false, 2, null);
                    }
                    HTDmd.aXYSYCVY(str7, jqavhIvfTYNl, j13, SFComposeFlexKt.getNonScaledSp(12, sFMiYa3, 6), null, mY3jR.qLLw0g(), TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 1769472, 3504, 116624);
                    sFMiYa3.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 3126, 4);
            sFMiYa2 = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh1111118;
            str4 = str3;
            f12 = f11;
        }
        list4 = list2;
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.SFMiYa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BonusPillKt.BonusPill__ukhzSk$lambda$0(text, jqavh4, f12, str4, list4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BonusPill__ukhzSk$lambda$0(String str, androidx.compose.ui.JQAVH jqavh, float f10, String str2, List list, long j10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        m2076BonusPillukhzSk(str, jqavh, f10, str2, list, j10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PillLeadingIcon(final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1827926572);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1827926572, i11, -1, "net.one97.storefront.view.customviews.bonusextension.PillLeadingIcon (BonusPill.kt:170)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = PILL_ICON_SIZE_DP;
            androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR, f10), f10);
            if (str == null || StringsKt.isBlank(str)) {
                sFMiYaMK94T.rJCQt16(193901385);
                O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.sf_bonus_pill_ic, sFMiYaMK94T, 0), "", jqavhRjljd6i, null, null, 0.0f, null, sFMiYaMK94T, 432, 120);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(193548760);
                int i12 = i11;
                com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1807360484);
                boolean z10 = (i12 & 14) == 4;
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.storefront.view.customviews.bonusextension.Bv3FS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BonusPillKt.PillLeadingIcon$lambda$2$lambda$1(str, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                hicDZW.mTWLV((Function1) objSgXstV, "", jqavhRjljd6i, ComposableSingletons$BonusPillKt.INSTANCE.m2086getLambda1$storefront_release(), null, null, null, 0.0f, null, null, sFMiYaMK94T, 3504, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 1008);
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.customviews.bonusextension.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BonusPillKt.PillLeadingIcon$lambda$3(str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR PillLeadingIcon$lambda$2$lambda$1(String str, Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(it2).aXYSYCVY(), str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PillLeadingIcon$lambda$3(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PillLeadingIcon(str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
