package net.one97.storefront.view.viewholder;

import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.R;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewholder.ui.theme.TypeKt;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u0099\u0001\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\u00002\u001e\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001f\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b$\u0010%\u001a'\u0010(\u001a\u00020#2\u0006\u0010\"\u001a\u00020!2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0000H\u0000¢\u0006\u0004\b(\u0010)¨\u0006+²\u0006\u000e\u0010*\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "starResetKey", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "title", "subtitle", "Landroidx/compose/ui/graphics/ANa7XE;", "titleColor", "subtitleColor", "borderColor", "surfaceBgColor", "", "gradientColors", "gradientAlignment", "", "cornerRadiusDp", "emptyStarRes", "Lkotlin/Function3;", "", "onItemClick", "InlineRatingContent-txrcZTo", "(ILnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Ljava/lang/String;JJJJLjava/util/List;Ljava/lang/String;FILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/SFMiYa;II)V", "InlineRatingContent", "colors", "alignment", "Landroidx/compose/ui/graphics/BcXKTU;", "inlineRatingGradientBrush", "(Ljava/util/List;Ljava/lang/String;)Landroidx/compose/ui/graphics/BcXKTU;", "borderRadius", "defaultDp", "resolveInlineRatingCornerRadiusDp", "(Ljava/lang/String;F)F", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "shouldShowInAppRating", "(Lnet/one97/storefront/modal/sfcommon/View;)Z", "rating", "redirectThreshold", "shouldOpenInAppRatingPopup", "(Lnet/one97/storefront/modal/sfcommon/View;II)Z", "selectedRating", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class InlineRatingVHKt {
    /* JADX INFO: renamed from: InlineRatingContent-txrcZTo, reason: not valid java name */
    public static final void m2103InlineRatingContenttxrcZTo(final int i10, final Item item, final String title, final String subtitle, final long j10, final long j11, final long j12, final long j13, final List<androidx.compose.ui.graphics.ANa7XE> gradientColors, final String str, final float f10, final int i11, final Function3<? super Item, ? super Integer, ? super String, Unit> onItemClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i12, final int i13) {
        int i14;
        int i15;
        r11p5ikb.W7Cnq5 w7Cnq5;
        androidx.compose.ui.JQAVH jqavhELbhX59K;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Function3<? super Item, ? super Integer, ? super String, Unit> function3;
        final androidx.compose.runtime.AjKBk ajKBk;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(gradientColors, "gradientColors");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(174735175);
        if ((i12 & 6) == 0) {
            i14 = i12 | (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(item) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(title) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(subtitle) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 24576) == 0) {
            i14 |= sFMiYaMK94T.bsO5Vo(j10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 196608) == 0) {
            i14 |= sFMiYaMK94T.bsO5Vo(j11) ? 131072 : 65536;
        }
        if ((i12 & 1572864) == 0) {
            i14 |= sFMiYaMK94T.bsO5Vo(j12) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i14 |= sFMiYaMK94T.bsO5Vo(j13) ? 8388608 : 4194304;
        }
        if ((i12 & 100663296) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(gradientColors) ? 67108864 : 33554432;
        }
        if ((i12 & 805306368) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(str) ? 536870912 : 268435456;
        }
        int i16 = i14;
        if ((i13 & 6) == 0) {
            i15 = i13 | (sFMiYaMK94T.oyaOvpOs(f10) ? 4 : 2);
        } else {
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i15 |= sFMiYaMK94T.n84TFkA9(i11) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i15 |= sFMiYaMK94T.aNB31q(onItemClick) ? 256 : 128;
        }
        int i17 = i15;
        if ((i16 & 306783379) == 306783378 && (i17 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            function3 = onItemClick;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(174735175, i16, i17, "net.one97.storefront.view.viewholder.InlineRatingContent (InlineRatingVH.kt:333)");
            }
            onItemClick.invoke(item, 0, SFConstants.GA);
            sFMiYaMK94T.sVizei(-1707084483, Integer.valueOf(i10));
            sFMiYaMK94T.rJCQt16(-1707086427);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.ANdw3bYe.eszJ2B0a(0);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.AjKBk ajKBk2 = (androidx.compose.runtime.AjKBk) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10));
            if (gradientColors.size() >= 2) {
                jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, inlineRatingGradientBrush(gradientColors, str), w7Cnq5IvfTYNl, 0.0f, 4, null);
                w7Cnq5 = w7Cnq5IvfTYNl;
            } else {
                w7Cnq5 = w7Cnq5IvfTYNl;
                jqavhELbhX59K = gradientColors.size() == 1 ? androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.JQAVH.eszJ2B0a, gradientColors.get(0).sMxPLer(), w7Cnq5) : androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.JQAVH.eszJ2B0a, j13, w7Cnq5);
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f11 = 12;
            float f12 = 6;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f12)).ivfTYNl(jqavhELbhX59K), fxz8mb.GU39Hcg.qLLw0g(1), j12, w7Cnq5), fxz8mb.GU39Hcg.qLLw0g(f11));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f11)), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR, 1.0f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            String upperCase = title.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(j10, SFComposeFlexKt.getNonScaledSp(12, sFMiYaMK94T, 6), null, null, null, TypeKt.getInterFont(), null, fxz8mb.XR9Xco.dUI84(0.6d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777052, null);
            androidx.compose.ui.text.style.AXWzg4r.MY3jR mY3jR4 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
            androidx.compose.material.HTDmd.aXYSYCVY(upperCase, null, 0L, 0L, null, null, null, 0L, null, null, 0L, mY3jR4.aXYSYCVY(), false, 1, 1, null, zTkvew3, sFMiYaMK94T, 0, 27696, 38910);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
            androidx.compose.runtime.AjKBk ajKBk3 = ajKBk2;
            int i18 = i17;
            androidx.compose.material.HTDmd.aXYSYCVY(subtitle, null, 0L, 0L, null, null, null, 0L, null, null, 0L, mY3jR4.aXYSYCVY(), false, 1, 1, null, new androidx.compose.ui.text.ZTkvew3(j11, SFComposeFlexKt.getNonScaledSp(14, sFMiYaMK94T, 6), null, null, null, TypeKt.getInterFontBold(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYaMK94T, (i16 >> 9) & 14, 27696, 38910);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYa2, 48);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, mY3jR);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            sFMiYa2.rJCQt16(1876933381);
            int i19 = 0;
            while (i19 < 5) {
                final int i20 = i19 + 1;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(i20 <= ajKBk3.zDWsfFRp() ? R.drawable.sf_star_v2_fill : i11, sFMiYa2, 0);
                String str2 = i20 + " star";
                androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(20));
                sFMiYa2.rJCQt16(-825612249);
                Object objSgXstV2 = sFMiYa2.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR6 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR6.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-825607814);
                int i21 = i18;
                boolean zN84TFkA9 = sFMiYa2.n84TFkA9(i20) | ((i21 & 896) == 256) | sFMiYa2.aNB31q(item);
                Object objSgXstV3 = sFMiYa2.sgXstV();
                if (zN84TFkA9 || objSgXstV3 == mY3jR6.eszJ2B0a()) {
                    ajKBk = ajKBk3;
                    objSgXstV3 = new Function0() { // from class: net.one97.storefront.view.viewholder.TPlO3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineRatingVHKt.InlineRatingContent_txrcZTo$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(i20, onItemClick, item, ajKBk);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV3);
                } else {
                    ajKBk = ajKBk3;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, str2, androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhJAM6dcNA, vVpVRy, null, false, null, null, (Function0) objSgXstV3, 28, null), null, null, 0.0f, null, sFMiYa2, 0, 120);
                sFMiYa2.rJCQt16(1876963619);
                if (i19 < 4) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
                }
                sFMiYa2.uYRSwDm();
                i19 = i20;
                ajKBk3 = ajKBk;
                i18 = i21;
            }
            function3 = onItemClick;
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            sFMiYa2.gOqrBax();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final Function3<? super Item, ? super Integer, ? super String, Unit> function4 = function3;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.Q5YIo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineRatingVHKt.InlineRatingContent_txrcZTo$lambda$10(i10, item, title, subtitle, j10, j11, j12, j13, gradientColors, str, f10, i11, function4, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineRatingContent_txrcZTo$lambda$10(int i10, Item item, String str, String str2, long j10, long j11, long j12, long j13, List list, String str3, float f10, int i11, Function3 function3, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        m2103InlineRatingContenttxrcZTo(i10, item, str, str2, j10, j11, j12, j13, list, str3, f10, i11, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i12 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i13));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineRatingContent_txrcZTo$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(int i10, Function3 function3, Item item, androidx.compose.runtime.AjKBk ajKBk) {
        ajKBk.dUI84(i10);
        function3.invoke(item, Integer.valueOf(i10 - 1), SFConstants.CLICK);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.graphics.BcXKTU inlineRatingGradientBrush(List<androidx.compose.ui.graphics.ANa7XE> colors, String str) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        if (StringsKt.equals(str, SFConstants.DIAGONAL_TOP_LEFT, true)) {
            return androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, colors, fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K(), fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY), 0, 8, null);
        }
        if (StringsKt.equals(str, SFConstants.DIAGONAL_TOP_RIGHT, true)) {
            return androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, colors, fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(0.0f, Float.POSITIVE_INFINITY), 0, 8, null);
        }
        if (StringsKt.equals(str, SFConstants.VERTICAL_TOP, true)) {
            return androidx.compose.ui.graphics.BcXKTU.MY3jR.rJCQt16(androidx.compose.ui.graphics.BcXKTU.Companion, colors, 0.0f, 0.0f, 0, 14, null);
        }
        return (StringsKt.equals(str, SFConstants.HORIZONTAL_LEFT, true) || str == null || StringsKt.isBlank(str)) ? androidx.compose.ui.graphics.BcXKTU.MY3jR.eLbhX59K(androidx.compose.ui.graphics.BcXKTU.Companion, colors, 0.0f, 0.0f, 0, 14, null) : androidx.compose.ui.graphics.BcXKTU.MY3jR.eLbhX59K(androidx.compose.ui.graphics.BcXKTU.Companion, colors, 0.0f, 0.0f, 0, 14, null);
    }

    public static final float resolveInlineRatingCornerRadiusDp(String str, float f10) {
        Float floatOrNull;
        return (StringUtils.isEmpty(str) || str == null || (floatOrNull = StringsKt.toFloatOrNull(str)) == null) ? f10 : Math.abs(floatOrNull.floatValue());
    }

    public static /* synthetic */ float resolveInlineRatingCornerRadiusDp$default(String str, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 18.0f;
        }
        return resolveInlineRatingCornerRadiusDp(str, f10);
    }

    public static final boolean shouldOpenInAppRatingPopup(View view, int i10, int i11) {
        Intrinsics.checkNotNullParameter(view, "view");
        return shouldShowInAppRating(view) && i10 >= i11;
    }

    public static final boolean shouldShowInAppRating(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SFJsonObject propertiesMap = view.getPropertiesMap();
        if (propertiesMap != null) {
            return propertiesMap.getBooleanWithDefValue(RatingViewModel.KEY_SHOW_IN_APP_RATING, false);
        }
        return false;
    }
}
