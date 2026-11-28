package net.one97.storefront.view.viewholder;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SmartCarouselCard2XNCarouselItemLogic;
import net.one97.storefront.utils.SmartCarouselCard2XNColumnCornerStyle;
import net.one97.storefront.utils.SmartCarouselCard2XNDimens;
import net.one97.storefront.utils.SmartCarouselCard2XNPalette;
import net.one97.storefront.utils.SmartCarouselCard2XNPaletteKt;
import net.one97.storefront.utils.SmartCarouselCard2XNPaletteResolver;
import net.one97.storefront.view.viewholder.ui.theme.ThemeKt;
import net.one97.storefront.view.viewholder.ui.theme.TypeKt;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\u001au\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00042$\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a=\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001aO\u0010\u001e\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u001e\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a5\u0010$\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003¢\u0006\u0004\b$\u0010%\u001a]\u0010(\u001a\u00020\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00000\u00192\u0006\u0010'\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022$\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\nH\u0003¢\u0006\u0004\b(\u0010)\u001a_\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022$\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\nH\u0003¢\u0006\u0004\b-\u0010.\u001ao\u00108\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00052\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003¢\u0006\u0004\b6\u00107\u001aw\u0010<\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00052\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003¢\u0006\u0004\b:\u0010;\u001a\u001f\u0010=\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lkotlin/Function3;", "Lnet/one97/storefront/modal/sfcommon/Item;", "", "", "", "onCarouselItemEvent", "Lkotlin/Function4;", "onColumnItemEvent", "Lkotlin/Function0;", "onViewTabClick", "SmartCarouselCard2XNWidget", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "title", "ctaLabel", "Landroidx/compose/ui/graphics/ANa7XE;", "titleColor", "ctaColor", "onCtaClick", "CarouselCardHeader-eaDK9VM", "(Ljava/lang/String;Ljava/lang/String;JJLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "CarouselCardHeader", "", "items", "Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;", "palette", "onItemEvent", "CarouselItemRow", "(Ljava/util/List;Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;Lnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/SFMiYa;I)V", TooltipItemAddressModel.TYPE_ITEM, "Landroidx/compose/foundation/interaction/VVpVRy;", "clickInteraction", "onClick", "CarouselItemImage", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;Landroidx/compose/foundation/interaction/VVpVRy;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "subViews", "parentView", "CarouselBottomColumns", "(Ljava/util/List;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;Lnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/SFMiYa;I)V", "subView", "subViewPos", "widgetView", "CarouselColumnItems", "(Lnet/one97/storefront/modal/sfcommon/View;ILnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;Lnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/SFMiYa;I)V", "Lr11p5ikb/W7Cnq5;", "shape", "textAlignment", "columnView", "textStrong", "textMedium", "cardBg", "CarouselSubItemT1-RmUXxW8", "(Lnet/one97/storefront/modal/sfcommon/Item;Lr11p5ikb/W7Cnq5;Ljava/lang/String;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;JJJLnet/one97/storefront/utils/SmartCarouselCard2XNPalette;Lnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;II)V", "CarouselSubItemT1", "imagePos", "CarouselSubItemT2-Cq-TASA", "(Lnet/one97/storefront/modal/sfcommon/Item;Lr11p5ikb/W7Cnq5;Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;JJJLnet/one97/storefront/utils/SmartCarouselCard2XNPalette;Lnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;II)V", "CarouselSubItemT2", "CarouselSubItemIcon", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;Landroidx/compose/runtime/SFMiYa;I)V", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SmartCarouselCard2XNComposeKt {

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SmartCarouselCard2XNComposeKt$CarouselItemImage$4, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass4 implements Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> {
        final /* synthetic */ SmartCarouselCard2XNPalette $palette;

        public AnonymousClass4(SmartCarouselCard2XNPalette smartCarouselCard2XNPalette) {
            this.$palette = smartCarouselCard2XNPalette;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(lx1jI, sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.layout.Lx1jI Default, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Default, "$this$Default");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-596216507, i10, -1, "net.one97.storefront.view.viewholder.CarouselItemImage.<anonymous> (SmartCarouselCard2XNCompose.kt:274)");
            }
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, SmartCarouselCard2XNDimens.INSTANCE.m2002getCarousel_item_image_size_32D9Ej5fM()), this.$palette.m2044getImagePlaceholder0d7_KjU(), r11p5ikb.GU39Hcg.eszJ2B0a(100));
            sFMiYa.rJCQt16(1645671933);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.storefront.view.viewholder.OkJT6HP
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmartCarouselCard2XNComposeKt.AnonymousClass4.invoke$lambda$1$lambda$0((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhELbhX59K, false, (Function1) objSgXstV, 1, null), sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SmartCarouselCard2XNComposeKt$CarouselSubItemIcon$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C28064 implements Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> {
        final /* synthetic */ SmartCarouselCard2XNPalette $palette;
        final /* synthetic */ float $size;

        public C28064(float f10, SmartCarouselCard2XNPalette smartCarouselCard2XNPalette) {
            this.$size = f10;
            this.$palette = smartCarouselCard2XNPalette;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(lx1jI, sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.layout.Lx1jI Default, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Default, "$this$Default");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2123577638, i10, -1, "net.one97.storefront.view.viewholder.CarouselSubItemIcon.<anonymous> (SmartCarouselCard2XNCompose.kt:671)");
            }
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, this.$size), this.$palette.m2044getImagePlaceholder0d7_KjU(), r11p5ikb.GU39Hcg.eszJ2B0a(100));
            sFMiYa.rJCQt16(-1713773407);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.storefront.view.viewholder.OQ2mkx
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmartCarouselCard2XNComposeKt.C28064.invoke$lambda$1$lambda$0((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhELbhX59K, false, (Function1) objSgXstV, 1, null), sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CarouselBottomColumns(final List<? extends View> list, final View view, final SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, final CustomAction customAction, final Function4<? super Item, ? super Integer, ? super Integer, ? super String, Unit> function4, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        View view2;
        SmartCarouselCard2XNPalette smartCarouselCard2XNPalette2;
        Function4<? super Item, ? super Integer, ? super Integer, ? super String, Unit> function5;
        CustomAction customAction2 = customAction;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(768117244);
        int i11 = (i10 & 6) == 0 ? (sFMiYaMK94T.aNB31q(list) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            view2 = view;
            i11 |= sFMiYaMK94T.aNB31q(view2) ? 32 : 16;
        } else {
            view2 = view;
        }
        if ((i10 & 384) == 0) {
            smartCarouselCard2XNPalette2 = smartCarouselCard2XNPalette;
            i11 |= sFMiYaMK94T.mTWLV(smartCarouselCard2XNPalette2) ? 256 : 128;
        } else {
            smartCarouselCard2XNPalette2 = smartCarouselCard2XNPalette;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? sFMiYaMK94T.mTWLV(customAction2) : sFMiYaMK94T.aNB31q(customAction2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            function5 = function4;
            i11 |= sFMiYaMK94T.aNB31q(function5) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            function5 = function4;
        }
        int i12 = i11;
        if ((i12 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(768117244, i12, -1, "net.one97.storefront.view.viewholder.CarouselBottomColumns (SmartCarouselCard2XNCompose.kt:292)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            SmartCarouselCard2XNDimens smartCarouselCard2XNDimens = SmartCarouselCard2XNDimens.INSTANCE;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhOZ7qYn, smartCarouselCard2XNDimens.m2015getSubview_section_horizontal_padding_4D9Ej5fM(), 0.0f, smartCarouselCard2XNDimens.m2015getSubview_section_horizontal_padding_4D9Ej5fM(), smartCarouselCard2XNDimens.m2015getSubview_section_horizontal_padding_4D9Ej5fM(), 2, null);
            int i13 = 0;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(smartCarouselCard2XNDimens.m2011getSubview_column_spacing_4D9Ej5fM()), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-653676866);
            int i14 = 0;
            for (View view3 : list) {
                int i15 = i14 + 1;
                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, false, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, i13);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, i13);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                int i16 = i12 << 3;
                CarouselColumnItems(view3, i14, view2, smartCarouselCard2XNPalette2, customAction2, function5, sFMiYaMK94T, (i16 & 8064) | (CustomAction.$stable << 12) | (57344 & i16) | (i16 & 458752));
                sFMiYaMK94T.dUI84();
                view2 = view;
                smartCarouselCard2XNPalette2 = smartCarouselCard2XNPalette;
                customAction2 = customAction;
                function5 = function4;
                i14 = i15;
                i13 = 0;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.GOAYge
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartCarouselCard2XNComposeKt.CarouselBottomColumns$lambda$26(list, view, smartCarouselCard2XNPalette, customAction, function4, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselBottomColumns$lambda$26(List list, View view, SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, CustomAction customAction, Function4 function4, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        CarouselBottomColumns(list, view, smartCarouselCard2XNPalette, customAction, function4, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: CarouselCardHeader-eaDK9VM, reason: not valid java name */
    public static final void m2105CarouselCardHeadereaDK9VM(final String str, final String str2, final long j10, final long j11, final Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        String str3;
        long j12;
        long j13;
        Function0<Unit> function1;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1313688079);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            str3 = str2;
            i11 |= sFMiYaMK94T.mTWLV(str3) ? 32 : 16;
        } else {
            str3 = str2;
        }
        if ((i10 & 384) == 0) {
            j12 = j10;
            i11 |= sFMiYaMK94T.bsO5Vo(j12) ? 256 : 128;
        } else {
            j12 = j10;
        }
        if ((i10 & 3072) == 0) {
            j13 = j11;
            i11 |= sFMiYaMK94T.bsO5Vo(j13) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        } else {
            j13 = j11;
        }
        if ((i10 & 24576) == 0) {
            function1 = function0;
            i11 |= sFMiYaMK94T.aNB31q(function1) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            function1 = function0;
        }
        if ((i11 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1313688079, i11, -1, "net.one97.storefront.view.viewholder.CarouselCardHeader (SmartCarouselCard2XNCompose.kt:126)");
            }
            if (StringUtils.isEmpty(str) && StringUtils.isEmpty(str3)) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final String str4 = str3;
                    final long j14 = j12;
                    final long j15 = j13;
                    final Function0<Unit> function2 = function1;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.RVhqXS
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SmartCarouselCard2XNComposeKt.CarouselCardHeader_eaDK9VM$lambda$1(str, str4, j14, j15, function2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            SmartCarouselCard2XNDimens smartCarouselCard2XNDimens = SmartCarouselCard2XNDimens.INSTANCE;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhOZ7qYn, smartCarouselCard2XNDimens.m2008getHeader_start_padding_16D9Ej5fM(), 0.0f, smartCarouselCard2XNDimens.m2006getHeader_cta_end_padding_16D9Ej5fM(), 0.0f, 10, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.ivfTYNl(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-1522708774);
            if (StringUtils.isEmpty(str)) {
                sFMiYa2 = sFMiYaMK94T;
            } else {
                androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(0L, SFComposeFlexKt.getNonScaledSp(20, sFMiYaMK94T, 0), null, null, null, TypeKt.getInterFontBold(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777181, null);
                int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = bcXKTU.eszJ2B0a(mY3jR, 1.0f, false);
                sFMiYaMK94T.rJCQt16(-1522693454);
                boolean z10 = (i11 & 14) == 4;
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.storefront.view.viewholder.Ic4QO
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmartCarouselCard2XNComposeKt.CarouselCardHeader_eaDK9VM$lambda$5$lambda$3$lambda$2(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV, 1, null), j10, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY, false, 1, 0, null, zTkvew3, sFMiYaMK94T, i11 & 910, 3120, 55288);
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-1522686858);
            if (!StringUtils.isEmpty(str2)) {
                sFMiYa2.rJCQt16(-1522685374);
                Object objSgXstV2 = sFMiYa2.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.text.ZTkvew3 zTkvew4 = new androidx.compose.ui.text.ZTkvew3(0L, SFComposeFlexKt.getNonScaledSp(14, sFMiYa2, 6), null, null, null, TypeKt.getInterFontMedium(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777181, null);
                androidx.compose.material.HTDmd.aXYSYCVY(str2, androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, smartCarouselCard2XNDimens.m2007getHeader_cta_start_padding_2D9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, smartCarouselCard2XNDimens.m2004getCarousel_item_width_96D9Ej5fM(), 1, null), (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2, androidx.compose.material.D4KLUvX.osx7Pl0E(true, 0.0f, 0L, 6, null), false, null, null, function0, 28, null), j11, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew4, sFMiYa2, (i11 >> 3) & 910, 3120, 55288);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo2 = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.JWMyM
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartCarouselCard2XNComposeKt.CarouselCardHeader_eaDK9VM$lambda$6(str, str2, j10, j11, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselCardHeader_eaDK9VM$lambda$1(String str, String str2, long j10, long j11, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        m2105CarouselCardHeadereaDK9VM(str, str2, j10, j11, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselCardHeader_eaDK9VM$lambda$5$lambda$3$lambda$2(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str + " Heading");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselCardHeader_eaDK9VM$lambda$6(String str, String str2, long j10, long j11, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        m2105CarouselCardHeadereaDK9VM(str, str2, j10, j11, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void CarouselColumnItems(final View view, final int i10, final View view2, final SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, final CustomAction customAction, final Function4<? super Item, ? super Integer, ? super Integer, ? super String, Unit> function4, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        final Function4<? super Item, ? super Integer, ? super Integer, ? super String, Unit> function5;
        final int i12;
        String string;
        String string2;
        String string3;
        int i13 = i10;
        CustomAction customAction2 = customAction;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(935195854);
        int i14 = (i11 & 6) == 0 ? (sFMiYaMK94T.aNB31q(view) ? 4 : 2) | i11 : i11;
        if ((i11 & 48) == 0) {
            i14 |= sFMiYaMK94T.n84TFkA9(i13) ? 32 : 16;
        }
        View view3 = view2;
        if ((i11 & 384) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(view3) ? 256 : 128;
        }
        SmartCarouselCard2XNPalette smartCarouselCard2XNPalette2 = smartCarouselCard2XNPalette;
        if ((i11 & 3072) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(smartCarouselCard2XNPalette2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i14 |= (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) == 0 ? sFMiYaMK94T.mTWLV(customAction2) : sFMiYaMK94T.aNB31q(customAction2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i11) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(function4) ? 131072 : 65536;
        }
        if ((74899 & i14) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(935195854, i14, -1, "net.one97.storefront.view.viewholder.CarouselColumnItems (SmartCarouselCard2XNCompose.kt:326)");
            }
            List<Item> items = view.getItems();
            if (items == null) {
                items = CollectionsKt.emptyList();
            }
            List<Item> list = items;
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            boolean z10 = true;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(SmartCarouselCard2XNDimens.INSTANCE.m2013getSubview_item_spacing_4D9Ej5fM()), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-130563603);
            final int i15 = 0;
            for (final Item item : list) {
                int i16 = i15 + 1;
                String str = item.getmId();
                Integer numValueOf = Integer.valueOf(i13);
                Integer numValueOf2 = Integer.valueOf(i15);
                sFMiYaMK94T.rJCQt16(-130562680);
                int i17 = i14 & 458752;
                int i18 = i14 & 112;
                Context context2 = context;
                boolean zANB31q = (i17 == 131072 ? z10 : false) | sFMiYaMK94T.aNB31q(item) | (i18 == 32 ? z10 : false) | sFMiYaMK94T.n84TFkA9(i15);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new SmartCarouselCard2XNComposeKt$CarouselColumnItems$1$1$1(function4, item, i10, i15, null);
                    item = item;
                    function5 = function4;
                    i12 = i10;
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    i12 = i13;
                    function5 = function4;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYaMK94T;
                androidx.compose.runtime.CWlPQz9u.ivfTYNl(str, numValueOf, numValueOf2, (Function2) objSgXstV, sFMiYa2, i18);
                sFMiYaMK94T = sFMiYa2;
                r11p5ikb.W7Cnq5 w7Cnq5ShapeForIndex = SmartCarouselCard2XNColumnCornerStyle.shapeForIndex(i15, list.size(), i12);
                String itemType = item.getItemType();
                if (itemType == null) {
                    itemType = SFConstants.TYPE_T1;
                }
                SFJsonObject customProperties = item.getCustomProperties();
                if (customProperties == null || (string = customProperties.getString(SFConstants.TEXT_ALIGNMENT)) == null) {
                    string = SFConstants.RIGHT;
                }
                String str2 = string;
                SFJsonObject customProperties2 = item.getCustomProperties();
                if (customProperties2 == null || (string2 = customProperties2.getString(SFConstants.TEXT_ALIGNMENT)) == null) {
                    string2 = "bottom";
                }
                SFJsonObject customProperties3 = item.getCustomProperties();
                String str3 = string2;
                if (customProperties3 == null || (string3 = customProperties3.getString(SFConstants.IMAGE_POS)) == null) {
                    string3 = SFConstants.LEFT;
                }
                String str4 = string3;
                String str5 = item.getmId();
                Item.LayoutData layout = item.getLayout();
                String bgColor = layout != null ? layout.getBgColor() : null;
                sFMiYaMK94T.rJCQt16(-130538705);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(str5) | sFMiYaMK94T.mTWLV(bgColor) | (((i14 & 57344) == 16384 || ((i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 && sFMiYaMK94T.mTWLV(customAction2))) ? z10 : false);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    SmartCarouselCard2XNPaletteResolver smartCarouselCard2XNPaletteResolver = SmartCarouselCard2XNPaletteResolver.INSTANCE;
                    Intrinsics.checkNotNull(item);
                    objSgXstV2 = androidx.compose.ui.graphics.ANa7XE.rjljd6i(smartCarouselCard2XNPaletteResolver.m2054resolveItemCardBackgroundXeAY9LY(context2, item, customAction2));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                long jSMxPLer = ((androidx.compose.ui.graphics.ANa7XE) objSgXstV2).sMxPLer();
                sFMiYaMK94T.uYRSwDm();
                boolean z11 = z10;
                if (StringsKt.equals(SFConstants.TYPE_T2, itemType, z11)) {
                    sFMiYaMK94T.rJCQt16(248637335);
                    Intrinsics.checkNotNull(item);
                    long jM2046getItemTextStrong0d7_KjU = smartCarouselCard2XNPalette2.m2046getItemTextStrong0d7_KjU();
                    long jM2045getItemTextMedium0d7_KjU = smartCarouselCard2XNPalette2.m2045getItemTextMedium0d7_KjU();
                    sFMiYaMK94T.rJCQt16(-130507997);
                    boolean zANB31q2 = (i18 == 32 ? z11 : false) | (i17 == 131072 ? z11 : false) | sFMiYaMK94T.aNB31q(item) | sFMiYaMK94T.n84TFkA9(i15);
                    Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zANB31q2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.storefront.view.viewholder.DVb0tc
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SmartCarouselCard2XNComposeKt.CarouselColumnItems$lambda$33$lambda$30$lambda$29(function5, item, i12, i15);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    z10 = z11;
                    m2107CarouselSubItemT2CqTASA(item, w7Cnq5ShapeForIndex, str3, str4, view3, view, jM2046getItemTextStrong0d7_KjU, jM2045getItemTextMedium0d7_KjU, jSMxPLer, smartCarouselCard2XNPalette2, customAction2, (Function0) objSgXstV3, sFMiYaMK94T, ((i14 << 6) & 57344) | ((i14 << 15) & 458752) | ((i14 << 18) & 1879048192), CustomAction.$stable | ((i14 >> 12) & 14));
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    final Item item2 = item;
                    z10 = z11;
                    sFMiYaMK94T.rJCQt16(249423588);
                    Intrinsics.checkNotNull(item2);
                    long jM2046getItemTextStrong0d7_KjU2 = smartCarouselCard2XNPalette.m2046getItemTextStrong0d7_KjU();
                    long jM2045getItemTextMedium0d7_KjU2 = smartCarouselCard2XNPalette.m2045getItemTextMedium0d7_KjU();
                    sFMiYaMK94T.rJCQt16(-130484029);
                    boolean zANB31q3 = (i18 == 32 ? z10 : false) | (i17 == 131072 ? z10 : false) | sFMiYaMK94T.aNB31q(item2) | sFMiYaMK94T.n84TFkA9(i15);
                    Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zANB31q3 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.viewholder.ZCSXESq
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SmartCarouselCard2XNComposeKt.CarouselColumnItems$lambda$33$lambda$32$lambda$31(function4, item2, i10, i15);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i19 = i14 << 15;
                    m2106CarouselSubItemT1RmUXxW8(item2, w7Cnq5ShapeForIndex, str2, view2, view, jM2046getItemTextStrong0d7_KjU2, jM2045getItemTextMedium0d7_KjU2, jSMxPLer, smartCarouselCard2XNPalette, customAction, (Function0) objSgXstV4, sFMiYaMK94T, (i19 & 1879048192) | ((i14 << 3) & 7168) | ((i14 << 12) & 57344) | (i19 & 234881024) | (CustomAction.$stable << 27), 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                i13 = i10;
                view3 = view2;
                smartCarouselCard2XNPalette2 = smartCarouselCard2XNPalette;
                customAction2 = customAction;
                context = context2;
                i15 = i16;
                i14 = i14;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.Kzoay5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartCarouselCard2XNComposeKt.CarouselColumnItems$lambda$34(view, i10, view2, smartCarouselCard2XNPalette, customAction, function4, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselColumnItems$lambda$33$lambda$30$lambda$29(Function4 function4, Item item, int i10, int i11) {
        Intrinsics.checkNotNull(item);
        function4.invoke(item, Integer.valueOf(i10), Integer.valueOf(i11), SFConstants.CLICK);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselColumnItems$lambda$33$lambda$32$lambda$31(Function4 function4, Item item, int i10, int i11) {
        Intrinsics.checkNotNull(item);
        function4.invoke(item, Integer.valueOf(i10), Integer.valueOf(i11), SFConstants.CLICK);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselColumnItems$lambda$34(View view, int i10, View view2, SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, CustomAction customAction, Function4 function4, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        CarouselColumnItems(view, i10, view2, smartCarouselCard2XNPalette, customAction, function4, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    private static final void CarouselItemImage(Item item, final SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, final androidx.compose.foundation.interaction.VVpVRy vVpVRy, final Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        Item item2;
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1108277882);
        if ((i10 & 6) == 0) {
            item2 = item;
            i11 = (sFMiYaMK94T.aNB31q(item2) ? 4 : 2) | i10;
        } else {
            item2 = item;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(smartCarouselCard2XNPalette) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(vVpVRy) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1108277882, i11, -1, "net.one97.storefront.view.viewholder.CarouselItemImage (SmartCarouselCard2XNCompose.kt:247)");
            }
            final String str = item2.getmImageUrl();
            if (str == null) {
                str = "";
            }
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, SmartCarouselCard2XNDimens.INSTANCE.m2002getCarousel_item_image_size_32D9Ej5fM()), vVpVRy, androidx.compose.material.D4KLUvX.osx7Pl0E(true, 0.0f, 0L, 6, null), false, null, null, function0, 28, null);
            if (str.length() == 0) {
                sFMiYaMK94T.rJCQt16(638960677);
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhAXYSYCVY, smartCarouselCard2XNPalette.m2044getImagePlaceholder0d7_KjU(), r11p5ikb.GU39Hcg.eszJ2B0a(100));
                sFMiYaMK94T.rJCQt16(-1780498306);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.storefront.view.viewholder.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmartCarouselCard2XNComposeKt.CarouselItemImage$lambda$16$lambda$15((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhELbhX59K, false, (Function1) objSgXstV, 1, null), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
            } else {
                sFMiYaMK94T.rJCQt16(639193363);
                com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1780494849);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(str);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.viewholder.J91M57db
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmartCarouselCard2XNComposeKt.CarouselItemImage$lambda$18$lambda$17(str, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function1 function1 = (Function1) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1780486434);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.H2DWl
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmartCarouselCard2XNComposeKt.CarouselItemImage$lambda$20$lambda$19((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY, false, (Function1) objSgXstV3, 1, null);
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-596216507, true, new AnonymousClass4(smartCarouselCard2XNPalette), sFMiYaMK94T, 54);
                sFMiYaMK94T.rJCQt16(-1780473429);
                Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.JjvEnYw
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmartCarouselCard2XNComposeKt.CarouselItemImage$lambda$22$lambda$21((com.paytm.utility.imagelib.compose.core.RFQ3AA8) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                hicDZW.mTWLV(function1, "", jqavhZDWsfFRp, null, mY3jRIvfTYNl, null, null, 0.0f, null, (Function1) objSgXstV4, sFMiYa2, 805330992, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 488);
                sFMiYa2.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final Item item3 = item2;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.BB13E1gA
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartCarouselCard2XNComposeKt.CarouselItemImage$lambda$23(item3, smartCarouselCard2XNPalette, vVpVRy, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselItemImage$lambda$16$lambda$15(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR CarouselItemImage$lambda$18$lambda$17(String str, Context reqCtx) {
        Intrinsics.checkNotNullParameter(reqCtx, "reqCtx");
        return com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(reqCtx).aXYSYCVY(), str, null, 2, null).pwNLHN6(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselItemImage$lambda$20$lambda$19(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselItemImage$lambda$22$lambda$21(com.paytm.utility.imagelib.compose.core.RFQ3AA8 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselItemImage$lambda$23(Item item, SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        CarouselItemImage(item, smartCarouselCard2XNPalette, vVpVRy, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CarouselItemRow(final List<? extends Item> list, final SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, final CustomAction customAction, final Function3<? super Item, ? super Integer, ? super String, Unit> function3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        SmartCarouselCard2XNPalette smartCarouselCard2XNPalette2;
        final Function3<? super Item, ? super Integer, ? super String, Unit> function4;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z10;
        Continuation continuation;
        int i16 = 1;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-768885539);
        int i17 = 6;
        int i18 = (i10 & 6) == 0 ? (sFMiYaMK94T.aNB31q(list) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            smartCarouselCard2XNPalette2 = smartCarouselCard2XNPalette;
            i18 |= sFMiYaMK94T.mTWLV(smartCarouselCard2XNPalette2) ? 32 : 16;
        } else {
            smartCarouselCard2XNPalette2 = smartCarouselCard2XNPalette;
        }
        int i19 = i10 & 3072;
        int i20 = EmiUtil.EMI_PLAN_REQUEST_CODE;
        if (i19 == 0) {
            i18 |= sFMiYaMK94T.aNB31q(function3) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i21 = i18;
        if ((i21 & 1043) == 1042 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            function4 = function3;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-768885539, i21, -1, "net.one97.storefront.view.viewholder.CarouselItemRow (SmartCarouselCard2XNCompose.kt:185)");
            }
            if (list.isEmpty()) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final SmartCarouselCard2XNPalette smartCarouselCard2XNPalette3 = smartCarouselCard2XNPalette2;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.Y1YjOjK6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SmartCarouselCard2XNComposeKt.CarouselItemRow$lambda$7(list, smartCarouselCard2XNPalette3, customAction, function3, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            function4 = function3;
            Continuation continuation2 = null;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            SmartCarouselCard2XNDimens smartCarouselCard2XNDimens = SmartCarouselCard2XNDimens.INSTANCE;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavhOZ7qYn, smartCarouselCard2XNDimens.m2005getCarousel_row_edge_padding_12D9Ej5fM(), 0.0f, 2, null);
            int i22 = 0;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(smartCarouselCard2XNDimens.m2003getCarousel_item_spacing_20D9Ej5fM()), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-853189677);
            final int i23 = 0;
            for (final Item item : list) {
                int i24 = i23 + 1;
                String str = item.getmId();
                Integer numValueOf = Integer.valueOf(i23);
                sFMiYaMK94T.rJCQt16(-853188465);
                int i25 = i21 & 7168;
                int i26 = (((i25 == i20 ? i16 : i22) | (sFMiYaMK94T.aNB31q(item) ? 1 : 0)) == true ? 1 : 0) | (sFMiYaMK94T.n84TFkA9(i23) ? 1 : 0);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (i26 != 0 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new SmartCarouselCard2XNComposeKt$CarouselItemRow$2$1$1(function4, item, i23, continuation2);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(str, numValueOf, (Function2) objSgXstV, sFMiYaMK94T, i22);
                String str2 = item.getmId();
                sFMiYaMK94T.rJCQt16(-853184988);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.n84TFkA9(i23);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-853182186);
                int i27 = (((i25 == i20 ? 1 : i22) | (sFMiYaMK94T.aNB31q(item) ? 1 : 0)) == true ? 1 : 0) | (sFMiYaMK94T.n84TFkA9(i23) ? 1 : 0);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (i27 != 0 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.storefront.view.viewholder.BfwhFBL
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SmartCarouselCard2XNComposeKt.CarouselItemRow$lambda$13$lambda$11$lambda$10(function4, item, i23);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function0 function0 = (Function0) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null);
                androidx.compose.foundation.layout.BcXKTU bcXKTU2 = bcXKTU;
                SmartCarouselCard2XNDimens smartCarouselCard2XNDimens2 = SmartCarouselCard2XNDimens.INSTANCE;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(jqavhIvfTYNl, smartCarouselCard2XNDimens2.m2000getCarousel_item_height_84D9Ej5fM()), vVpVRy, null, false, null, null, function0, 28, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, i22);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                CarouselItemImage(item, smartCarouselCard2XNPalette, vVpVRy, function0, sFMiYaMK94T, i21 & 112);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, smartCarouselCard2XNDimens2.m2001getCarousel_item_image_bottom_gap_8D9Ej5fM()), sFMiYaMK94T, i22);
                String strHeaderLabel = SmartCarouselCard2XNCarouselItemLogic.headerLabel(item);
                sFMiYaMK94T.rJCQt16(730293911);
                if (strHeaderLabel.length() > 0) {
                    androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYaMK94T;
                    z10 = false;
                    i13 = i22;
                    i11 = i17;
                    continuation = null;
                    i14 = 2048;
                    i15 = 1;
                    i12 = i21;
                    androidx.compose.material.HTDmd.aXYSYCVY(strHeaderLabel, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), smartCarouselCard2XNPalette.m2040getCarouselItemText0d7_KjU(), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, new androidx.compose.ui.text.ZTkvew3(0L, SFComposeFlexKt.getNonScaledSp(12, sFMiYaMK94T, i17), null, null, null, TypeKt.getInterFontMedium(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777181, null), sFMiYa2, 48, 3120, 54776);
                    sFMiYaMK94T = sFMiYa2;
                } else {
                    i11 = i17;
                    i12 = i21;
                    i13 = i22;
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    i15 = 1;
                    z10 = false;
                    continuation = null;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                i20 = i14;
                i23 = i24;
                i21 = i12;
                bcXKTU = bcXKTU2;
                i16 = i15;
                i22 = i13;
                i17 = i11;
                continuation2 = continuation;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            final Function3<? super Item, ? super Integer, ? super String, Unit> function5 = function4;
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.TL9Sj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartCarouselCard2XNComposeKt.CarouselItemRow$lambda$14(list, smartCarouselCard2XNPalette, customAction, function5, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselItemRow$lambda$13$lambda$11$lambda$10(Function3 function3, Item item, int i10) {
        function3.invoke(item, Integer.valueOf(i10), SFConstants.CLICK);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselItemRow$lambda$14(List list, SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, CustomAction customAction, Function3 function3, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        CarouselItemRow(list, smartCarouselCard2XNPalette, customAction, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselItemRow$lambda$7(List list, SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, CustomAction customAction, Function3 function3, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        CarouselItemRow(list, smartCarouselCard2XNPalette, customAction, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void CarouselSubItemIcon(final Item item, final SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(747854021);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(item) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(smartCarouselCard2XNPalette) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(747854021, i11, -1, "net.one97.storefront.view.viewholder.CarouselSubItemIcon (SmartCarouselCard2XNCompose.kt:648)");
            }
            float fM2012getSubview_icon_size_32D9Ej5fM = SmartCarouselCard2XNDimens.INSTANCE.m2012getSubview_icon_size_32D9Ej5fM();
            final String str = item.getmImageUrl();
            if (str == null) {
                str = "";
            }
            if (str.length() == 0) {
                sFMiYaMK94T.rJCQt16(1907586154);
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fM2012getSubview_icon_size_32D9Ej5fM), smartCarouselCard2XNPalette.m2044getImagePlaceholder0d7_KjU(), r11p5ikb.GU39Hcg.eszJ2B0a(100));
                sFMiYaMK94T.rJCQt16(-1185384862);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.storefront.view.viewholder.EqoNERY
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmartCarouselCard2XNComposeKt.CarouselSubItemIcon$lambda$51$lambda$50((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhELbhX59K, false, (Function1) objSgXstV, 1, null), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1907840633);
                com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1185381405);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(str);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.viewholder.Ln4GY
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmartCarouselCard2XNComposeKt.CarouselSubItemIcon$lambda$53$lambda$52(str, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function1 function1 = (Function1) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fM2012getSubview_icon_size_32D9Ej5fM);
                sFMiYaMK94T.rJCQt16(-1185371710);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.PmBelf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmartCarouselCard2XNComposeKt.CarouselSubItemIcon$lambda$55$lambda$54((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA, false, (Function1) objSgXstV3, 1, null);
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2123577638, true, new C28064(fM2012getSubview_icon_size_32D9Ej5fM, smartCarouselCard2XNPalette), sFMiYaMK94T, 54);
                sFMiYaMK94T.rJCQt16(-1185360305);
                Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.WNxFDvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmartCarouselCard2XNComposeKt.CarouselSubItemIcon$lambda$57$lambda$56((com.paytm.utility.imagelib.compose.core.RFQ3AA8) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                hicDZW.mTWLV(function1, "", jqavhZDWsfFRp, null, mY3jRIvfTYNl, null, null, 0.0f, null, (Function1) objSgXstV4, sFMiYaMK94T, 805330992, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 488);
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.MF0hzK
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartCarouselCard2XNComposeKt.CarouselSubItemIcon$lambda$58(item, smartCarouselCard2XNPalette, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselSubItemIcon$lambda$51$lambda$50(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR CarouselSubItemIcon$lambda$53$lambda$52(String str, Context reqCtx) {
        Intrinsics.checkNotNullParameter(reqCtx, "reqCtx");
        return com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(reqCtx).aXYSYCVY(), str, null, 2, null).pwNLHN6(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselSubItemIcon$lambda$55$lambda$54(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselSubItemIcon$lambda$57$lambda$56(com.paytm.utility.imagelib.compose.core.RFQ3AA8 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselSubItemIcon$lambda$58(Item item, SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        CarouselSubItemIcon(item, smartCarouselCard2XNPalette, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CarouselSubItemT1-RmUXxW8, reason: not valid java name */
    private static final void m2106CarouselSubItemT1RmUXxW8(Item item, final r11p5ikb.W7Cnq5 w7Cnq5, final String str, final View view, final View view2, final long j10, final long j11, final long j12, final SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, final CustomAction customAction, final Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        Item item2;
        String str2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1189020919);
        if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(item) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(w7Cnq5) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 256 : 128;
        }
        if ((196608 & i10) == 0) {
            i12 |= sFMiYaMK94T.bsO5Vo(j10) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= sFMiYaMK94T.bsO5Vo(j11) ? 1048576 : 524288;
        }
        int i16 = i12;
        if ((12582912 & i10) == 0) {
            i13 = i16 | (sFMiYaMK94T.bsO5Vo(j12) ? 8388608 : 4194304);
        } else {
            i13 = i16;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(smartCarouselCard2XNPalette) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i13 |= (i10 & 1073741824) == 0 ? sFMiYaMK94T.mTWLV(customAction) : sFMiYaMK94T.aNB31q(customAction) ? 536870912 : 268435456;
        }
        int i17 = i13;
        if ((i11 & 6) == 0) {
            i14 = i11 | (sFMiYaMK94T.aNB31q(function0) ? 4 : 2);
        } else {
            i14 = i11;
        }
        if ((i17 & 306774163) == 306774162 && (i14 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            item2 = item;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1189020919, i17, i14, "net.one97.storefront.view.viewholder.CarouselSubItemT1 (SmartCarouselCard2XNCompose.kt:415)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            long jM2112resolveSfTextColorOrDefaultjzV_Hc0 = SmartGrid2XNComposeKt.m2112resolveSfTextColorOrDefaultjzV_Hc0(context, SmartGrid2XNComposeKt.resolveSmartGridItemTitleColorHex(item), SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, j10, customAction);
            long jM2112resolveSfTextColorOrDefaultjzV_Hc1 = SmartGrid2XNComposeKt.m2112resolveSfTextColorOrDefaultjzV_Hc0(context, item.getSubTitleColor(), SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.color_7E7E7E, j11, customAction);
            String strSmartGridItemPrimaryLine = SmartGrid2XNComposeKt.smartGridItemPrimaryLine(item);
            String strSmartGridItemSubtitleLine = SmartGrid2XNComposeKt.smartGridItemSubtitleLine(item);
            final String strBuildContentDescription = SmartCarouselCard2XNCarouselItemLogic.buildContentDescription(strSmartGridItemPrimaryLine, strSmartGridItemSubtitleLine);
            sFMiYaMK94T.rJCQt16(-666331528);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            boolean zEquals = StringsKt.equals(SFConstants.LEFT, str, true);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            SmartCarouselCard2XNDimens smartCarouselCard2XNDimens = SmartCarouselCard2XNDimens.INSTANCE;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(jqavhOZ7qYn, smartCarouselCard2XNDimens.m2016getSubview_t1_height_60D9Ej5fM()), w7Cnq5), j12, null, 2, null);
            sFMiYaMK94T.rJCQt16(-666320498);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(strBuildContentDescription);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.viewholder.Qx6rZux1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmartCarouselCard2XNComposeKt.CarouselSubItemT1_RmUXxW8$lambda$37$lambda$36(strBuildContentDescription, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp, false, (Function1) objSgXstV2, 1, null), vVpVRy, androidx.compose.material.D4KLUvX.osx7Pl0E(true, 0.0f, 0L, 6, null), false, null, null, function0, 28, null), smartCarouselCard2XNDimens.m2017getSubview_t1_horizontal_padding_12D9Ej5fM(), 0.0f, 2, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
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
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR3.rjljd6i();
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(78011317);
            if (zEquals) {
                i15 = 0;
                item2 = item;
            } else {
                item2 = item;
                CarouselSubItemIcon(item2, smartCarouselCard2XNPalette, sFMiYaMK94T, (i17 & 14) | ((i17 >> 21) & 112));
                i15 = 0;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, smartCarouselCard2XNDimens.m2018getSubview_t1_icon_text_gap_12D9Ej5fM()), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR3.qLLw0g(), sFMiYaMK94T, i15);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, i15);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            Function0 function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1145520622);
            if (StringsKt.isBlank(strSmartGridItemPrimaryLine)) {
                str2 = strSmartGridItemPrimaryLine;
                sFMiYa2 = sFMiYaMK94T;
            } else {
                str2 = strSmartGridItemPrimaryLine;
                androidx.compose.material.HTDmd.aXYSYCVY(str2, null, jM2112resolveSfTextColorOrDefaultjzV_Hc0, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, StringsKt.isBlank(strSmartGridItemSubtitleLine) ? 2 : 1, 0, null, new androidx.compose.ui.text.ZTkvew3(0L, SFComposeFlexKt.getNonScaledSp(12, sFMiYaMK94T, 6), null, null, null, TypeKt.getInterFontMedium(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777181, null), sFMiYaMK94T, 0, 48, 55290);
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(1145536523);
            if (!StringsKt.isBlank(strSmartGridItemSubtitleLine)) {
                androidx.compose.material.HTDmd.aXYSYCVY(strSmartGridItemSubtitleLine, null, jM2112resolveSfTextColorOrDefaultjzV_Hc1, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, StringsKt.isBlank(str2) ? 2 : 1, 0, null, new androidx.compose.ui.text.ZTkvew3(0L, SFComposeFlexKt.getNonScaledSp(12, sFMiYa2, 6), null, null, null, TypeKt.getInterFont(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777181, null), sFMiYa2, 0, 48, 55290);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            sFMiYa2.rJCQt16(78051990);
            if (zEquals) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, smartCarouselCard2XNDimens.m2018getSubview_t1_icon_text_gap_12D9Ej5fM()), sFMiYa2, 0);
                CarouselSubItemIcon(item2, smartCarouselCard2XNPalette, sFMiYa2, (i17 & 14) | ((i17 >> 21) & 112));
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final Item item3 = item2;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.C5n1dZn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartCarouselCard2XNComposeKt.CarouselSubItemT1_RmUXxW8$lambda$41(item3, w7Cnq5, str, view, view2, j10, j11, j12, smartCarouselCard2XNPalette, customAction, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselSubItemT1_RmUXxW8$lambda$37$lambda$36(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselSubItemT1_RmUXxW8$lambda$41(Item item, r11p5ikb.W7Cnq5 w7Cnq5, String str, View view, View view2, long j10, long j11, long j12, SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, CustomAction customAction, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        m2106CarouselSubItemT1RmUXxW8(item, w7Cnq5, str, view, view2, j10, j11, j12, smartCarouselCard2XNPalette, customAction, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to calculate best type for var: r5v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v29 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v29 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v30 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v41 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v41 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v29 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    /* JADX INFO: renamed from: CarouselSubItemT2-Cq-TASA, reason: not valid java name */
    private static final void m2107CarouselSubItemT2CqTASA(net.one97.storefront.modal.sfcommon.Item r78, r11p5ikb.W7Cnq5 r79, java.lang.String r80, java.lang.String r81, net.one97.storefront.modal.sfcommon.View r82, net.one97.storefront.modal.sfcommon.View r83, long r84, long r86, long r88, net.one97.storefront.utils.SmartCarouselCard2XNPalette r90, net.one97.storefront.widgets.callback.CustomAction r91, kotlin.jvm.functions.Function0<kotlin.Unit> r92, androidx.compose.runtime.SFMiYa r93, int r94, int r95) {
        /*
            Method dump skipped, instruction units count: 1745
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.viewholder.SmartCarouselCard2XNComposeKt.m2107CarouselSubItemT2CqTASA(net.one97.storefront.modal.sfcommon.Item, r11p5ikb.W7Cnq5, java.lang.String, java.lang.String, net.one97.storefront.modal.sfcommon.View, net.one97.storefront.modal.sfcommon.View, long, long, long, net.one97.storefront.utils.SmartCarouselCard2XNPalette, net.one97.storefront.widgets.callback.CustomAction, kotlin.jvm.functions.Function0, androidx.compose.runtime.SFMiYa, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselSubItemT2_Cq_TASA$lambda$44$lambda$43(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselSubItemT2_Cq_TASA$lambda$49(Item item, r11p5ikb.W7Cnq5 w7Cnq5, String str, String str2, View view, View view2, long j10, long j11, long j12, SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, CustomAction customAction, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        m2107CarouselSubItemT2CqTASA(item, w7Cnq5, str, str2, view, view2, j10, j11, j12, smartCarouselCard2XNPalette, customAction, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11));
        return Unit.INSTANCE;
    }

    public static final void SmartCarouselCard2XNWidget(final View view, final CustomAction customAction, final Function3<? super Item, ? super Integer, ? super String, Unit> onCarouselItemEvent, final Function4<? super Item, ? super Integer, ? super Integer, ? super String, Unit> onColumnItemEvent, final Function0<Unit> onViewTabClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onCarouselItemEvent, "onCarouselItemEvent");
        Intrinsics.checkNotNullParameter(onColumnItemEvent, "onColumnItemEvent");
        Intrinsics.checkNotNullParameter(onViewTabClick, "onViewTabClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1560925818);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(view) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? sFMiYaMK94T.mTWLV(customAction) : sFMiYaMK94T.aNB31q(customAction) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onCarouselItemEvent) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onColumnItemEvent) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onViewTabClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1560925818, i11, -1, "net.one97.storefront.view.viewholder.SmartCarouselCard2XNWidget (SmartCarouselCard2XNCompose.kt:65)");
            }
            final SmartCarouselCard2XNPalette smartCarouselCard2XNPaletteRememberSmartCarouselCard2XNPalette = SmartCarouselCard2XNPaletteKt.rememberSmartCarouselCard2XNPalette(view, customAction, sFMiYaMK94T, (i11 & 14) | (CustomAction.$stable << 3) | (i11 & 112));
            sFMiYa2 = sFMiYaMK94T;
            ThemeKt.AndroidmodulestorefrontTheme(false, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(269036101, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SmartCarouselCard2XNComposeKt.SmartCarouselCard2XNWidget.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                    invoke(sFMiYa3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa3, int i12) {
                    if ((i12 & 3) == 2 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(269036101, i12, -1, "net.one97.storefront.view.viewholder.SmartCarouselCard2XNWidget.<anonymous> (SmartCarouselCard2XNCompose.kt:69)");
                    }
                    androidx.compose.runtime.HTDmd hTDmdZDWsfFRp = androidx.compose.material.D4KLUvX.zDWsfFRp().zDWsfFRp(SFComposeFlexKt.MyRippleConfiguration("v1", customAction, sFMiYa3, (CustomAction.$stable << 3) | 6));
                    final SmartCarouselCard2XNPalette smartCarouselCard2XNPalette = smartCarouselCard2XNPaletteRememberSmartCarouselCard2XNPalette;
                    final View view2 = view;
                    final Function0<Unit> function0 = onViewTabClick;
                    final CustomAction customAction2 = customAction;
                    final Function3<Item, Integer, String, Unit> function3 = onCarouselItemEvent;
                    final Function4<Item, Integer, Integer, String, Unit> function4 = onColumnItemEvent;
                    androidx.compose.runtime.LksRT6.eszJ2B0a(hTDmdZDWsfFRp, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-228840059, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SmartCarouselCard2XNComposeKt.SmartCarouselCard2XNWidget.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa4, int i13) {
                            int i14;
                            String label;
                            androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa4;
                            if ((i13 & 3) == 2 && sFMiYa5.aXYSYCVY()) {
                                sFMiYa5.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-228840059, i13, -1, "net.one97.storefront.view.viewholder.SmartCarouselCard2XNWidget.<anonymous>.<anonymous> (SmartCarouselCard2XNCompose.kt:73)");
                            }
                            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                            SmartCarouselCard2XNDimens smartCarouselCard2XNDimens = SmartCarouselCard2XNDimens.INSTANCE;
                            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavhOZ7qYn, smartCarouselCard2XNDimens.m1998getCard_outer_horizontal_padding_12D9Ej5fM(), 0.0f, 2, null), smartCarouselCard2XNDimens.getCard_shape_18()), smartCarouselCard2XNPalette.m2042getContainerBg0d7_KjU(), null, 2, null), smartCarouselCard2XNDimens.m1995getCard_bottom_padding_4D9Ej5fM(), smartCarouselCard2XNDimens.m1999getCard_top_padding_20D9Ej5fM(), smartCarouselCard2XNDimens.m1995getCard_bottom_padding_4D9Ej5fM(), smartCarouselCard2XNDimens.m1995getCard_bottom_padding_4D9Ej5fM());
                            View view3 = view2;
                            SmartCarouselCard2XNPalette smartCarouselCard2XNPalette2 = smartCarouselCard2XNPalette;
                            Function0<Unit> function1 = function0;
                            CustomAction customAction3 = customAction2;
                            Function3<Item, Integer, String, Unit> function5 = function3;
                            Function4<Item, Integer, Integer, String, Unit> function6 = function4;
                            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa5, 0);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa5, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa5.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa5, jqavhUTIfLNK0);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYa5.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa5.rjljd6i();
                            if (sFMiYa5.eImdmIyv()) {
                                sFMiYa5.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYa5.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa5);
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                            sFMiYa5.rJCQt16(-1006301151);
                            String title = view3.getTitle();
                            if (title == null || StringsKt.isBlank(title)) {
                                i14 = 0;
                            } else {
                                String title2 = view3.getTitle();
                                String str = "";
                                if (title2 == null) {
                                    title2 = "";
                                }
                                ViewTab viewTab = view3.getViewTab();
                                if (viewTab != null && (label = viewTab.getLabel()) != null) {
                                    str = label;
                                }
                                String str2 = str;
                                String str3 = title2;
                                i14 = 0;
                                SmartCarouselCard2XNComposeKt.m2105CarouselCardHeadereaDK9VM(str3, str2, smartCarouselCard2XNPalette2.m2049getWidgetTitle0d7_KjU(), smartCarouselCard2XNPalette2.m2043getCtaText0d7_KjU(), function1, sFMiYa4, 0);
                                sFMiYa5 = sFMiYa4;
                                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, smartCarouselCard2XNDimens.m2009getHeader_to_carousel_gap_20D9Ej5fM()), sFMiYa5, 0);
                            }
                            sFMiYa5.uYRSwDm();
                            List<Item> items = view3.getItems();
                            if (items == null) {
                                items = CollectionsKt.emptyList();
                            }
                            int i15 = CustomAction.$stable;
                            SmartCarouselCard2XNComposeKt.CarouselItemRow(items, smartCarouselCard2XNPalette2, customAction3, function5, sFMiYa5, i15 << 6);
                            ArrayList<View> subViews = view3.getSubViews();
                            sFMiYa5.rJCQt16(-1006275259);
                            if (subViews != null && !subViews.isEmpty()) {
                                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, smartCarouselCard2XNDimens.m2010getRecycler_to_subview_gap_4D9Ej5fM()), sFMiYa5, i14);
                                SmartCarouselCard2XNComposeKt.CarouselBottomColumns(subViews, view3, smartCarouselCard2XNPalette2, customAction3, function6, sFMiYa5, i15 << 9);
                            }
                            sFMiYa4.uYRSwDm();
                            sFMiYa4.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYa3, 54), sFMiYa3, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYa2, 384, 3);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.Sg6cNNJ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartCarouselCard2XNComposeKt.SmartCarouselCard2XNWidget$lambda$0(view, customAction, onCarouselItemEvent, onColumnItemEvent, onViewTabClick, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartCarouselCard2XNWidget$lambda$0(View view, CustomAction customAction, Function3 function3, Function4 function4, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        SmartCarouselCard2XNWidget(view, customAction, function3, function4, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
