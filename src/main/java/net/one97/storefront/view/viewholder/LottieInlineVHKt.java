package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a_\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a9\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006$²\u0006\u000e\u0010\u001f\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\"\u001a\u0004\u0018\u00010!8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"", "lottieUrl", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "", "aspectRatio", "", "isLoop", "hasClickableUrl", "", "cornerRadiusPx", "Lkotlin/Function0;", "", "onItemClick", "onImpression", "LottieInlineContent", "(Ljava/lang/String;Ljava/lang/String;FZZILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "isFullWidth", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "holder", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "resolveLottieInlineCornerRadiusPx", "(ZLnet/one97/storefront/view/viewholder/SFBaseViewHolder;Lnet/one97/storefront/modal/sfcommon/Item;)I", "FallbackImage", "(Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "url", "Landroidx/compose/ui/JQAVH;", "modifier", "onLottieLoaded", "LottiePlayer", "(Ljava/lang/String;ZLandroidx/compose/ui/JQAVH;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;II)V", "hasImpressed", "isLottieLoaded", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "isCompositionLoaded", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LottieInlineVHKt {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.lifecycle.VI3TfJlk.MY3jR.values().length];
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final void FallbackImage(final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1664838475);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1664838475, i11, -1, "net.one97.storefront.view.viewholder.FallbackImage (LottieInlineVH.kt:243)");
            }
            sFMiYaMK94T.rJCQt16(1859919999);
            boolean z10 = (i11 & 14) == 4;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.storefront.view.viewholder.CPitRVD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LottieInlineVHKt.FallbackImage$lambda$15$lambda$14(str, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a((Function1) objSgXstV, androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, sFMiYaMK94T, 48, 4);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.BcXKTU
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LottieInlineVHKt.FallbackImage$lambda$16(str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SFImageView FallbackImage$lambda$15$lambda$14(String str, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SFImageView sFImageView = new SFImageView(ctx, null, 2, null);
        sFImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        ImageUtility.getInstance().loadImageWithOutPlaceHolder(sFImageView, str, true, ctx, null, null);
        return sFImageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FallbackImage$lambda$16(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        FallbackImage(str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LottieInlineContent(final String str, final String str2, final float f10, final boolean z10, final boolean z11, final int i10, final Function0<Unit> function0, final Function0<Unit> function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        Function0<Unit> function2;
        androidx.compose.ui.JQAVH jqavhAXYSYCVY;
        boolean z12;
        boolean z13;
        Continuation continuation;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(255351775);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.oyaOvpOs(f10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            function2 = function0;
            i12 |= sFMiYaMK94T.aNB31q(function2) ? 1048576 : 524288;
        } else {
            function2 = function0;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function1) ? 8388608 : 4194304;
        }
        if ((i12 & 4793491) == 4793490 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(255351775, i12, -1, "net.one97.storefront.view.viewholder.LottieInlineContent (LottieInlineVH.kt:190)");
            }
            sFMiYaMK94T.rJCQt16(-422472956);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-422470993);
            int i13 = i12 & 14;
            boolean z14 = i13 == 4;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z14 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                objSgXstV2 = fjjWA4NIvfTYNl;
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl = i10 > 0 ? r11p5ikb.GU39Hcg.ivfTYNl(((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).n84TFkA9(i10)) : null;
            sFMiYaMK94T.rJCQt16(-422463409);
            if (z11) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-422460966);
                boolean z15 = (57344 & i12) == 16384;
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z15 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(mY3jR2, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV3, androidx.compose.material.D4KLUvX.osx7Pl0E(true, 0.0f, 0L, 6, null), false, null, null, function2, 28, null);
            } else {
                jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            int i14 = i12;
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.XbU7b.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), f10, false, 2, null).ivfTYNl(w7Cnq5IvfTYNl != null ? androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3, w7Cnq5IvfTYNl) : mY3jR3).ivfTYNl(jqavhAXYSYCVY);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-476525996);
            if (StringUtils.isEmpty(str2) || LottieInlineContent$lambda$4(fjjWA4N2)) {
                z12 = false;
            } else {
                Intrinsics.checkNotNull(str2);
                z12 = false;
                FallbackImage(str2, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-476521852);
            if (str == null || StringsKt.isBlank(str)) {
                z13 = true;
                continuation = null;
            } else {
                z13 = true;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR3, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(-476515366);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(fjjWA4N2);
                Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.viewholder.MCUSO
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LottieInlineVHKt.LottieInlineContent$lambda$10$lambda$9$lambda$8(fjjWA4N2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                continuation = null;
                LottiePlayer(str, z10, jqavhOsx7Pl0E2, (Function0) objSgXstV4, sFMiYaMK94T, ((i14 >> 6) & 112) | i13 | 384, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            Unit unit = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-422432917);
            boolean z16 = (i14 & 29360128) == 8388608 ? z13 : z12;
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z16 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new LottieInlineVHKt$LottieInlineContent$2$1(function1, fjjWA4N, continuation);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV5, sFMiYaMK94T, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.HUwff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LottieInlineVHKt.LottieInlineContent$lambda$12(str, str2, f10, z10, z11, i10, function0, function1, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LottieInlineContent$lambda$1(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LottieInlineContent$lambda$10$lambda$9$lambda$8(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        LottieInlineContent$lambda$5(fjjWA4N, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LottieInlineContent$lambda$12(String str, String str2, float f10, boolean z10, boolean z11, int i10, Function0 function0, Function0 function1, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        LottieInlineContent(str, str2, f10, z10, z11, i10, function0, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LottieInlineContent$lambda$2(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    private static final boolean LottieInlineContent$lambda$4(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    private static final void LottieInlineContent$lambda$5(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x0101  */
    /* JADX WARN: Code duplicated, block: B:70:0x011c  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0126  */
    /* JADX WARN: Code duplicated, block: B:76:0x012c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    /* JADX WARN: Code duplicated, block: B:82:0x0177  */
    /* JADX WARN: Code duplicated, block: B:83:0x017a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0181  */
    /* JADX WARN: Code duplicated, block: B:87:0x0184  */
    /* JADX WARN: Code duplicated, block: B:90:0x018c  */
    /* JADX WARN: Code duplicated, block: B:91:0x018f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0198  */
    /* JADX WARN: Code duplicated, block: B:96:0x019e  */
    private static final void LottiePlayer(String str, final boolean z10, androidx.compose.ui.JQAVH jqavh, Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        Function0<Unit> function1;
        int i14;
        Function0<Unit> function2;
        Context context;
        final androidx.lifecycle.RkdvoZ rkdvoZ;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV2;
        androidx.compose.runtime.FjjWA4N fjjWA4N2;
        int i15;
        boolean z11;
        Object objSgXstV3;
        Object objSgXstV4;
        int i16;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Object lottieInlineVHKt$LottiePlayer$4$1;
        int i17;
        final androidx.compose.runtime.FjjWA4N fjjWA4N3;
        final androidx.compose.runtime.FjjWA4N fjjWA4N4;
        boolean zANB31q;
        Object objSgXstV5;
        final Function0<Unit> function3;
        final androidx.compose.ui.JQAVH jqavh3;
        Object objSgXstV6;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        final String str2 = str;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(776974385);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    function1 = function0;
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i18 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(-1535458687);
                        objSgXstV6 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV6 = new Function0() { // from class: net.one97.storefront.view.viewholder.AjKBk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV6);
                        }
                        function2 = (Function0) objSgXstV6;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(776974385, i12, -1, "net.one97.storefront.view.viewholder.LottiePlayer (LottieInlineVH.kt:269)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    rkdvoZ = (androidx.lifecycle.RkdvoZ) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                    sFMiYaMK94T.rJCQt16(-1535454762);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1535451999);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1535449278);
                    i15 = i12 & 112;
                    if (i15 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z11 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    Function1 function4 = (Function1) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1535432720);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.ZIAa4n
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LottieInlineVHKt.LottiePlayer$lambda$29$lambda$28(fjjWA4N, (LottieAnimationView) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                    androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function4, jqavh4, (Function1) objSgXstV4, sFMiYaMK94T, ((i12 >> 3) & 112) | 384, 0);
                    sFMiYaMK94T.rJCQt16(-1535429461);
                    boolean zANB31q2 = sFMiYaMK94T.aNB31q(context);
                    i16 = i12 & 14;
                    if (i16 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean z16 = zANB31q2 | z12;
                    if (i15 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z17 = z16 | z13;
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z17 | z14;
                    Object objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (!z15 || objSgXstV7 == mY3jR.eszJ2B0a()) {
                        i17 = 0;
                        fjjWA4N3 = fjjWA4N2;
                        fjjWA4N4 = fjjWA4N;
                        lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                        str2 = str;
                        sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
                    } else {
                        lottieInlineVHKt$LottiePlayer$4$1 = objSgXstV7;
                        fjjWA4N3 = fjjWA4N2;
                        i17 = 0;
                        fjjWA4N4 = fjjWA4N;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) lottieInlineVHKt$LottiePlayer$4$1, sFMiYaMK94T, i16);
                    sFMiYaMK94T.rJCQt16(-1535405430);
                    zANB31q = sFMiYaMK94T.aNB31q(rkdvoZ);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (zANB31q || objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.eLbhX59K(rkdvoZ, (Function1) objSgXstV5, sFMiYaMK94T, i17);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function3 = function2;
                    jqavh3 = jqavh4;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh3 = jqavh2;
                    function3 = function1;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.Ctz0A
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LottieInlineVHKt.LottiePlayer$lambda$35(str2, z10, jqavh3, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            function1 = function0;
            if ((i12 & 1171) == 1170) {
                if (i18 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(-1535458687);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function0() { // from class: net.one97.storefront.view.viewholder.AjKBk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    function2 = (Function0) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(776974385, i12, -1, "net.one97.storefront.view.viewholder.LottiePlayer (LottieInlineVH.kt:269)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                rkdvoZ = (androidx.lifecycle.RkdvoZ) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                sFMiYaMK94T.rJCQt16(-1535454762);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535451999);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535449278);
                i15 = i12 & 112;
                if (i15 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function5 = (Function1) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535432720);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.ZIAa4n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$29$lambda$28(fjjWA4N, (LottieAnimationView) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function5, jqavh5, (Function1) objSgXstV4, sFMiYaMK94T, ((i12 >> 3) & 112) | 384, 0);
                sFMiYaMK94T.rJCQt16(-1535429461);
                boolean zANB31q3 = sFMiYaMK94T.aNB31q(context);
                i16 = i12 & 14;
                if (i16 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z18 = zANB31q3 | z12;
                if (i15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z19 = z18 | z13;
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z19 | z14;
                Object objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    i17 = 0;
                    fjjWA4N3 = fjjWA4N2;
                    fjjWA4N4 = fjjWA4N;
                    lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                    str2 = str;
                    sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
                } else {
                    i17 = 0;
                    fjjWA4N3 = fjjWA4N2;
                    fjjWA4N4 = fjjWA4N;
                    lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                    str2 = str;
                    sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) lottieInlineVHKt$LottiePlayer$4$1, sFMiYaMK94T, i16);
                sFMiYaMK94T.rJCQt16(-1535405430);
                zANB31q = sFMiYaMK94T.aNB31q(rkdvoZ);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.eLbhX59K(rkdvoZ, (Function1) objSgXstV5, sFMiYaMK94T, i17);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function3 = function2;
                jqavh3 = jqavh5;
            } else {
                if (i18 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(-1535458687);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function0() { // from class: net.one97.storefront.view.viewholder.AjKBk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    function2 = (Function0) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(776974385, i12, -1, "net.one97.storefront.view.viewholder.LottiePlayer (LottieInlineVH.kt:269)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                rkdvoZ = (androidx.lifecycle.RkdvoZ) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                sFMiYaMK94T.rJCQt16(-1535454762);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535451999);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535449278);
                i15 = i12 & 112;
                if (i15 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function6 = (Function1) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535432720);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.ZIAa4n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$29$lambda$28(fjjWA4N, (LottieAnimationView) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function6, jqavh6, (Function1) objSgXstV4, sFMiYaMK94T, ((i12 >> 3) & 112) | 384, 0);
                sFMiYaMK94T.rJCQt16(-1535429461);
                boolean zANB31q4 = sFMiYaMK94T.aNB31q(context);
                i16 = i12 & 14;
                if (i16 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z110 = zANB31q4 | z12;
                if (i15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z111 = z110 | z13;
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z111 | z14;
                Object objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    i17 = 0;
                    fjjWA4N3 = fjjWA4N2;
                    fjjWA4N4 = fjjWA4N;
                    lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                    str2 = str;
                    sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
                } else {
                    i17 = 0;
                    fjjWA4N3 = fjjWA4N2;
                    fjjWA4N4 = fjjWA4N;
                    lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                    str2 = str;
                    sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) lottieInlineVHKt$LottiePlayer$4$1, sFMiYaMK94T, i16);
                sFMiYaMK94T.rJCQt16(-1535405430);
                zANB31q = sFMiYaMK94T.aNB31q(rkdvoZ);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.eLbhX59K(rkdvoZ, (Function1) objSgXstV5, sFMiYaMK94T, i17);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function3 = function2;
                jqavh3 = jqavh6;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.Ctz0A
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LottieInlineVHKt.LottiePlayer$lambda$35(str2, z10, jqavh3, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                function1 = function0;
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i12 & 1171) == 1170) {
                if (i18 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(-1535458687);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function0() { // from class: net.one97.storefront.view.viewholder.AjKBk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    function2 = (Function0) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(776974385, i12, -1, "net.one97.storefront.view.viewholder.LottiePlayer (LottieInlineVH.kt:269)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                rkdvoZ = (androidx.lifecycle.RkdvoZ) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                sFMiYaMK94T.rJCQt16(-1535454762);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535451999);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535449278);
                i15 = i12 & 112;
                if (i15 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function7 = (Function1) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535432720);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.ZIAa4n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$29$lambda$28(fjjWA4N, (LottieAnimationView) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function7, jqavh7, (Function1) objSgXstV4, sFMiYaMK94T, ((i12 >> 3) & 112) | 384, 0);
                sFMiYaMK94T.rJCQt16(-1535429461);
                boolean zANB31q5 = sFMiYaMK94T.aNB31q(context);
                i16 = i12 & 14;
                if (i16 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z112 = zANB31q5 | z12;
                if (i15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z113 = z112 | z13;
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z113 | z14;
                Object objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    i17 = 0;
                    fjjWA4N3 = fjjWA4N2;
                    fjjWA4N4 = fjjWA4N;
                    lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                    str2 = str;
                    sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
                } else {
                    i17 = 0;
                    fjjWA4N3 = fjjWA4N2;
                    fjjWA4N4 = fjjWA4N;
                    lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                    str2 = str;
                    sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) lottieInlineVHKt$LottiePlayer$4$1, sFMiYaMK94T, i16);
                sFMiYaMK94T.rJCQt16(-1535405430);
                zANB31q = sFMiYaMK94T.aNB31q(rkdvoZ);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.eLbhX59K(rkdvoZ, (Function1) objSgXstV5, sFMiYaMK94T, i17);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function3 = function2;
                jqavh3 = jqavh7;
            } else {
                if (i18 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(-1535458687);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function0() { // from class: net.one97.storefront.view.viewholder.AjKBk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    function2 = (Function0) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(776974385, i12, -1, "net.one97.storefront.view.viewholder.LottiePlayer (LottieInlineVH.kt:269)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                rkdvoZ = (androidx.lifecycle.RkdvoZ) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                sFMiYaMK94T.rJCQt16(-1535454762);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535451999);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535449278);
                i15 = i12 & 112;
                if (i15 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function8 = (Function1) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1535432720);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.ZIAa4n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$29$lambda$28(fjjWA4N, (LottieAnimationView) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh8 = jqavh2;
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function8, jqavh8, (Function1) objSgXstV4, sFMiYaMK94T, ((i12 >> 3) & 112) | 384, 0);
                sFMiYaMK94T.rJCQt16(-1535429461);
                boolean zANB31q6 = sFMiYaMK94T.aNB31q(context);
                i16 = i12 & 14;
                if (i16 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z114 = zANB31q6 | z12;
                if (i15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z115 = z114 | z13;
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z115 | z14;
                Object objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    i17 = 0;
                    fjjWA4N3 = fjjWA4N2;
                    fjjWA4N4 = fjjWA4N;
                    lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                    str2 = str;
                    sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
                } else {
                    i17 = 0;
                    fjjWA4N3 = fjjWA4N2;
                    fjjWA4N4 = fjjWA4N;
                    lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                    str2 = str;
                    sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) lottieInlineVHKt$LottiePlayer$4$1, sFMiYaMK94T, i16);
                sFMiYaMK94T.rJCQt16(-1535405430);
                zANB31q = sFMiYaMK94T.aNB31q(rkdvoZ);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.eLbhX59K(rkdvoZ, (Function1) objSgXstV5, sFMiYaMK94T, i17);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function3 = function2;
                jqavh3 = jqavh8;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.Ctz0A
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LottieInlineVHKt.LottiePlayer$lambda$35(str2, z10, jqavh3, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        function1 = function0;
        if ((i12 & 1171) == 1170) {
            if (i18 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                sFMiYaMK94T.rJCQt16(-1535458687);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function0() { // from class: net.one97.storefront.view.viewholder.AjKBk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                function2 = (Function0) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function2 = function1;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(776974385, i12, -1, "net.one97.storefront.view.viewholder.LottiePlayer (LottieInlineVH.kt:269)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            rkdvoZ = (androidx.lifecycle.RkdvoZ) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            sFMiYaMK94T.rJCQt16(-1535454762);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1535451999);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1535449278);
            i15 = i12 & 112;
            if (i15 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Function1 function9 = (Function1) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1535432720);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.ZIAa4n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LottieInlineVHKt.LottiePlayer$lambda$29$lambda$28(fjjWA4N, (LottieAnimationView) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh9 = jqavh2;
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function9, jqavh9, (Function1) objSgXstV4, sFMiYaMK94T, ((i12 >> 3) & 112) | 384, 0);
            sFMiYaMK94T.rJCQt16(-1535429461);
            boolean zANB31q7 = sFMiYaMK94T.aNB31q(context);
            i16 = i12 & 14;
            if (i16 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z116 = zANB31q7 | z12;
            if (i15 == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z117 = z116 | z13;
            if ((i12 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z117 | z14;
            Object objSgXstV12 = sFMiYaMK94T.sgXstV();
            if (z15) {
                i17 = 0;
                fjjWA4N3 = fjjWA4N2;
                fjjWA4N4 = fjjWA4N;
                lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                str2 = str;
                sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
            } else {
                i17 = 0;
                fjjWA4N3 = fjjWA4N2;
                fjjWA4N4 = fjjWA4N;
                lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                str2 = str;
                sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) lottieInlineVHKt$LottiePlayer$4$1, sFMiYaMK94T, i16);
            sFMiYaMK94T.rJCQt16(-1535405430);
            zANB31q = sFMiYaMK94T.aNB31q(rkdvoZ);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(rkdvoZ, (Function1) objSgXstV5, sFMiYaMK94T, i17);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function3 = function2;
            jqavh3 = jqavh9;
        } else {
            if (i18 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                sFMiYaMK94T.rJCQt16(-1535458687);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function0() { // from class: net.one97.storefront.view.viewholder.AjKBk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                function2 = (Function0) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function2 = function1;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(776974385, i12, -1, "net.one97.storefront.view.viewholder.LottiePlayer (LottieInlineVH.kt:269)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            rkdvoZ = (androidx.lifecycle.RkdvoZ) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            sFMiYaMK94T.rJCQt16(-1535454762);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1535451999);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1535449278);
            i15 = i12 & 112;
            if (i15 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.Wg91SLQ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LottieInlineVHKt.LottiePlayer$lambda$27$lambda$26(z10, fjjWA4N, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Function1 function10 = (Function1) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1535432720);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.ZIAa4n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LottieInlineVHKt.LottiePlayer$lambda$29$lambda$28(fjjWA4N, (LottieAnimationView) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh10 = jqavh2;
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function10, jqavh10, (Function1) objSgXstV4, sFMiYaMK94T, ((i12 >> 3) & 112) | 384, 0);
            sFMiYaMK94T.rJCQt16(-1535429461);
            boolean zANB31q8 = sFMiYaMK94T.aNB31q(context);
            i16 = i12 & 14;
            if (i16 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z118 = zANB31q8 | z12;
            if (i15 == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z119 = z118 | z13;
            if ((i12 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z119 | z14;
            Object objSgXstV13 = sFMiYaMK94T.sgXstV();
            if (z15) {
                i17 = 0;
                fjjWA4N3 = fjjWA4N2;
                fjjWA4N4 = fjjWA4N;
                lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                str2 = str;
                sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
            } else {
                i17 = 0;
                fjjWA4N3 = fjjWA4N2;
                fjjWA4N4 = fjjWA4N;
                lottieInlineVHKt$LottiePlayer$4$1 = new LottieInlineVHKt$LottiePlayer$4$1(context, str, fjjWA4N3, fjjWA4N4, z10, function2, null);
                str2 = str;
                sFMiYaMK94T.z3luKc(lottieInlineVHKt$LottiePlayer$4$1);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) lottieInlineVHKt$LottiePlayer$4$1, sFMiYaMK94T, i16);
            sFMiYaMK94T.rJCQt16(-1535405430);
            zANB31q = sFMiYaMK94T.aNB31q(rkdvoZ);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.FjjWA4N
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33(rkdvoZ, fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(rkdvoZ, (Function1) objSgXstV5, sFMiYaMK94T, i17);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function3 = function2;
            jqavh3 = jqavh10;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.Ctz0A
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LottieInlineVHKt.LottiePlayer$lambda$35(str2, z10, jqavh3, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LottieAnimationView LottiePlayer$lambda$20(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (LottieAnimationView) fjjWA4N.getValue();
    }

    private static final boolean LottiePlayer$lambda$23(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LottiePlayer$lambda$24(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LottieAnimationView LottiePlayer$lambda$27$lambda$26(boolean z10, androidx.compose.runtime.FjjWA4N fjjWA4N, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        LottieAnimationView lottieAnimationView = new LottieAnimationView(ctx);
        lottieAnimationView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        lottieAnimationView.setRenderMode(com.airbnb.lottie.ZnYtB8l.AUTOMATIC);
        lottieAnimationView.setRepeatCount(z10 ? -1 : 0);
        fjjWA4N.setValue(lottieAnimationView);
        return lottieAnimationView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LottiePlayer$lambda$29$lambda$28(androidx.compose.runtime.FjjWA4N fjjWA4N, LottieAnimationView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        fjjWA4N.setValue(view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.UvR31Td LottiePlayer$lambda$34$lambda$33(final androidx.lifecycle.RkdvoZ rkdvoZ, final androidx.compose.runtime.FjjWA4N fjjWA4N, final androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final androidx.lifecycle.XR9Xco xR9Xco = new androidx.lifecycle.XR9Xco() { // from class: net.one97.storefront.view.viewholder.OhhnIqrf
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ2, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
                LottieInlineVHKt.LottiePlayer$lambda$34$lambda$33$lambda$31(fjjWA4N, fjjWA4N2, rkdvoZ2, mY3jR);
            }
        };
        rkdvoZ.getLifecycle().eszJ2B0a(xR9Xco);
        return new androidx.compose.runtime.UvR31Td() { // from class: net.one97.storefront.view.viewholder.LottieInlineVHKt$LottiePlayer$lambda$34$lambda$33$$inlined$onDispose$1
            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                rkdvoZ.getLifecycle().zDWsfFRp(xR9Xco);
                LottieAnimationView lottieAnimationViewLottiePlayer$lambda$20 = LottieInlineVHKt.LottiePlayer$lambda$20(fjjWA4N2);
                if (lottieAnimationViewLottiePlayer$lambda$20 != null) {
                    lottieAnimationViewLottiePlayer$lambda$20.cancelAnimation();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LottiePlayer$lambda$34$lambda$33$lambda$31(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        LottieAnimationView lottieAnimationViewLottiePlayer$lambda$20;
        LottieAnimationView lottieAnimationViewLottiePlayer$lambda$21;
        Intrinsics.checkNotNullParameter(rkdvoZ, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i10 = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 && (lottieAnimationViewLottiePlayer$lambda$21 = LottiePlayer$lambda$20(fjjWA4N2)) != null) {
                lottieAnimationViewLottiePlayer$lambda$21.pauseAnimation();
                return;
            }
            return;
        }
        if (!LottiePlayer$lambda$23(fjjWA4N) || (lottieAnimationViewLottiePlayer$lambda$20 = LottiePlayer$lambda$20(fjjWA4N2)) == null) {
            return;
        }
        lottieAnimationViewLottiePlayer$lambda$20.resumeAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LottiePlayer$lambda$35(String str, boolean z10, androidx.compose.ui.JQAVH jqavh, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        LottiePlayer(str, z10, jqavh, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final int resolveLottieInlineCornerRadiusPx(boolean z10, SFBaseViewHolder sFBaseViewHolder, Item item) {
        if (z10) {
            return 0;
        }
        return HomeRevampV3.getBannerCornerRadius(sFBaseViewHolder, item);
    }
}
