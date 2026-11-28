package net.one97.storefront.view.viewholder;

import X7.bmQ.LXsi;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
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
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SmartGrid2XNCardRow;
import net.one97.storefront.view.viewholder.ui.theme.ThemeKt;
import net.one97.storefront.view.viewholder.ui.theme.TypeKt;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\n\u0010\t\u001a)\u0010\r\u001a\u0004\u0018\u00010\u00002\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u000b\"\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\t\u001a\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001aC\u0010!\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a-\u0010\"\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b\"\u0010#\u001aÏ\u0001\u00104\u001a\u00020/2\u0006\u0010$\u001a\u00020\u00102\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2`\u00100\u001a\\\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020/0(2<\u00103\u001a8\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020/01H\u0007¢\u0006\u0004\b4\u00105\u001aÏ\u0001\u0010@\u001a\u00020/2\u0006\u0010-\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u00102\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u001b2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020/0<2K\u00103\u001aG\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(=\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020/01H\u0003¢\u0006\u0004\b>\u0010?\u001aY\u0010I\u001a\u00020/2\u0006\u0010B\u001a\u00020A2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u00106\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010C\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020/0EH\u0003¢\u0006\u0004\bG\u0010H\"\u0014\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L\"\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010L\"\u0014\u0010N\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010L\"\u0014\u0010O\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010L\"\u0014\u0010P\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010L\"\u0014\u0010Q\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010L\"\u0014\u0010R\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010L\"\u0014\u0010S\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010L¨\u0006T"}, d2 = {"", "line1", "line2", "Lnet/one97/storefront/view/viewholder/SmartGridItemLineLayout;", "resolveSmartGridItemLineLayout", "(Ljava/lang/String;Ljava/lang/String;)Lnet/one97/storefront/view/viewholder/SmartGridItemLineLayout;", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "smartGridItemPrimaryLine", "(Lnet/one97/storefront/modal/sfcommon/Item;)Ljava/lang/String;", "smartGridItemSubtitleLine", "", "candidates", "firstNonBlank", "([Ljava/lang/String;)Ljava/lang/String;", "resolveSmartGridItemTitleColorHex", "Lnet/one97/storefront/modal/sfcommon/View;", "cardView", "resolveSmartGridCardBorderColorHex", "(Lnet/one97/storefront/modal/sfcommon/View;)Ljava/lang/String;", "Landroid/content/Context;", "context", "hex", "Lnet/one97/storefront/color/SFPalette$TEXT;", "paletteFallback", "", "defaultRes", "Landroidx/compose/ui/graphics/ANa7XE;", "defaultCompose", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "resolveSfTextColorOrDefault-jzV_Hc0", "(Landroid/content/Context;Ljava/lang/String;Lnet/one97/storefront/color/SFPalette$TEXT;IJLnet/one97/storefront/widgets/callback/CustomAction;)J", "resolveSfTextColorOrDefault", "resolveSfBorderColorOrNull", "(Landroid/content/Context;Ljava/lang/String;Lnet/one97/storefront/widgets/callback/CustomAction;)Landroidx/compose/ui/graphics/ANa7XE;", SFConstants.VIEW, "", "Lnet/one97/storefront/utils/SmartGrid2XNCardRow;", "cardRows", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "parentView", "subView", "cardIndex", GAUtil.EVENT, "", "onHeaderEvent", "Lkotlin/Function3;", "itemSlotIndex", "onItemEvent", "SmartGrid2XNWidget", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Lnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/SFMiYa;I)V", "widgetView", "gridItems", "headerTitleColor", "itemTextStrong", "itemTextMedium", "divider", "Lkotlin/Function1;", "slot", "SmartGridCard-3w2XnYc", "(ILnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Lnet/one97/storefront/widgets/callback/CustomAction;JJJJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/SFMiYa;II)V", "SmartGridCard", "Landroidx/compose/ui/JQAVH;", "outerModifier", "textStrong", "textMedium", "Lkotlin/Function0;", "onClick", "SmartGridItemSlot-nBX6wN0", "(Landroidx/compose/ui/JQAVH;Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;JJLnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "SmartGridItemSlot", "Lfxz8mb/GU39Hcg;", "SmartGridCardViewLevelTopMargin", "F", "SmartGridCardHeaderBandHeight", "SmartGridCardHeaderToItemsGap", "SmartGridCardItemSlotHeight", "SmartGridCardAfterFirstItemMargin", "SmartGridCardDividerToSecondItemMargin", "SmartGridCardBottomMargin", "SmartGridRowSpacingBelowCards", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SmartGrid2XNComposeKt {
    private static final float SmartGridCardAfterFirstItemMargin;
    private static final float SmartGridCardBottomMargin;
    private static final float SmartGridCardDividerToSecondItemMargin;
    private static final float SmartGridCardHeaderToItemsGap;
    private static final float SmartGridCardViewLevelTopMargin;
    private static final float SmartGridRowSpacingBelowCards;
    private static final float SmartGridCardHeaderBandHeight = fxz8mb.GU39Hcg.qLLw0g(32);
    private static final float SmartGridCardItemSlotHeight = fxz8mb.GU39Hcg.qLLw0g(48);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SmartGridItemLineLayout.values().length];
            try {
                iArr[SmartGridItemLineLayout.BOTH_SINGLE_LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SmartGridItemLineLayout.TITLE_ONLY_MULTILINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SmartGridItemLineLayout.SUBTITLE_ONLY_MULTILINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SmartGridItemLineLayout.EMPTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        float f10 = 12;
        SmartGridCardViewLevelTopMargin = fxz8mb.GU39Hcg.qLLw0g(f10);
        SmartGridCardHeaderToItemsGap = fxz8mb.GU39Hcg.qLLw0g(f10);
        float f11 = 4;
        SmartGridCardAfterFirstItemMargin = fxz8mb.GU39Hcg.qLLw0g(f11);
        SmartGridCardDividerToSecondItemMargin = fxz8mb.GU39Hcg.qLLw0g(f11);
        float f12 = 8;
        SmartGridCardBottomMargin = fxz8mb.GU39Hcg.qLLw0g(f12);
        SmartGridRowSpacingBelowCards = fxz8mb.GU39Hcg.qLLw0g(f12);
    }

    public static final void SmartGrid2XNWidget(final View view, final List<SmartGrid2XNCardRow> cardRows, final CustomAction customAction, final Function4<? super View, ? super View, ? super Integer, ? super String, Unit> onHeaderEvent, final Function3<? super Item, ? super Integer, ? super String, Unit> onItemEvent, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cardRows, "cardRows");
        Intrinsics.checkNotNullParameter(onHeaderEvent, "onHeaderEvent");
        Intrinsics.checkNotNullParameter(onItemEvent, "onItemEvent");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-256586980);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(view) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(cardRows) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(customAction) : sFMiYaMK94T.aNB31q(customAction) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onHeaderEvent) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onItemEvent) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-256586980, i11, -1, "net.one97.storefront.view.viewholder.SmartGrid2XNWidget (SmartGrid2XNCompose.kt:184)");
            }
            if (cardRows.isEmpty()) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.Mck3C6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SmartGrid2XNComposeKt.SmartGrid2XNWidget$lambda$0(view, cardRows, customAction, onHeaderEvent, onItemEvent, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            final long jAXYSYCVY = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_141414, null, customAction), false, 4, null));
            SFPalette.TEXT text = SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR;
            int i12 = R.color.color_282828;
            final long jAXYSYCVY2 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(text, i12, null, customAction), false, 4, null));
            final long jAXYSYCVY3 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(text, i12, null, customAction), false, 4, null));
            final long jAXYSYCVY4 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.color_7E7E7E, null, customAction), false, 4, null));
            final long jAXYSYCVY5 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_COLOR, R.color.divider_smart_button_2xn, null, customAction), false, 4, null));
            final String title = view.getTitle();
            sFMiYa2 = sFMiYaMK94T;
            ThemeKt.AndroidmodulestorefrontTheme(false, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(419188337, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SmartGrid2XNComposeKt.SmartGrid2XNWidget.2

                /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SmartGrid2XNComposeKt$SmartGrid2XNWidget$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Obfuscated */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
                    final /* synthetic */ List<SmartGrid2XNCardRow> $cardRows;
                    final /* synthetic */ CustomAction $customAction;
                    final /* synthetic */ long $divider;
                    final /* synthetic */ long $headerRowTitleColor;
                    final /* synthetic */ long $itemTextNeutralMedium;
                    final /* synthetic */ long $itemTextNeutralStrong;
                    final /* synthetic */ Function4<View, View, Integer, String, Unit> $onHeaderEvent;
                    final /* synthetic */ Function3<Item, Integer, String, Unit> $onItemEvent;
                    final /* synthetic */ String $titleText;
                    final /* synthetic */ View $view;
                    final /* synthetic */ long $widgetTitleColor;

                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(String str, long j10, List<SmartGrid2XNCardRow> list, View view, CustomAction customAction, long j11, long j12, long j13, long j14, Function4<? super View, ? super View, ? super Integer, ? super String, Unit> function4, Function3<? super Item, ? super Integer, ? super String, Unit> function3) {
                        this.$titleText = str;
                        this.$widgetTitleColor = j10;
                        this.$cardRows = list;
                        this.$view = view;
                        this.$customAction = customAction;
                        this.$headerRowTitleColor = j11;
                        this.$itemTextNeutralStrong = j12;
                        this.$itemTextNeutralMedium = j13;
                        this.$divider = j14;
                        this.$onHeaderEvent = function4;
                        this.$onItemEvent = function3;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(Function4 function4, View view, SmartGrid2XNCardRow smartGrid2XNCardRow, int i10, String event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        function4.invoke(view, smartGrid2XNCardRow.getSubView(), Integer.valueOf(i10), event);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(Function3 function3, Item item, int i10, String event) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(event, "event");
                        function3.invoke(item, Integer.valueOf(i10), event);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                        invoke(sFMiYa, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                        Function4<View, View, Integer, String, Unit> function4;
                        Function3<Item, Integer, String, Unit> function3;
                        View view;
                        long j10;
                        int i11;
                        androidx.compose.ui.JQAVH jqavh;
                        androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
                        if ((i10 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                            sFMiYa2.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1462092593, i10, -1, "net.one97.storefront.view.viewholder.SmartGrid2XNWidget.<anonymous>.<anonymous> (SmartGrid2XNCompose.kt:260)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                        float f10 = 12;
                        androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(0));
                        String str = this.$titleText;
                        long j11 = this.$widgetTitleColor;
                        List<SmartGrid2XNCardRow> list = this.$cardRows;
                        View view2 = this.$view;
                        CustomAction customAction = this.$customAction;
                        long j12 = this.$headerRowTitleColor;
                        long j13 = this.$itemTextNeutralStrong;
                        long j14 = this.$itemTextNeutralMedium;
                        long j15 = this.$divider;
                        Function4<View, View, Integer, String, Unit> function5 = this.$onHeaderEvent;
                        Function3<Item, Integer, String, Unit> function6 = this.$onItemEvent;
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa2, 0);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK0);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYa2.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa2.rjljd6i();
                        if (sFMiYa2.eImdmIyv()) {
                            sFMiYa2.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa2.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        sFMiYa2.rJCQt16(-1270679748);
                        if (StringUtils.isEmpty(str)) {
                            function4 = function5;
                            function3 = function6;
                            view = view2;
                            j10 = j15;
                            i11 = 2;
                        } else {
                            Intrinsics.checkNotNull(str);
                            j10 = j15;
                            function4 = function5;
                            function3 = function6;
                            i11 = 2;
                            view = view2;
                            androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 7, null), j11, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(0L, SFComposeFlexKt.getNonScaledSp(24, sFMiYa2, 6), null, null, null, TypeKt.getInterFontBold(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777181, null), sFMiYa, 48, 3120, 55288);
                            sFMiYa2 = sFMiYa;
                        }
                        sFMiYa2.uYRSwDm();
                        List listChunked = CollectionsKt.chunked(list, i11);
                        sFMiYa2.rJCQt16(-1270658124);
                        int size = listChunked.size();
                        int i12 = 0;
                        final int i13 = 0;
                        while (i12 < size) {
                            List<SmartGrid2XNCardRow> list2 = (List) listChunked.get(i12);
                            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.ui.JQAVH.eszJ2B0a;
                            Object obj = null;
                            boolean z10 = true;
                            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavhUYRSwDm, 0.0f, 1, null);
                            if (i12 < CollectionsKt.getLastIndex(listChunked)) {
                                jqavh = jqavhOZ7qYn;
                                jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhUYRSwDm, 0.0f, 0.0f, 0.0f, SmartGrid2XNComposeKt.SmartGridRowSpacingBelowCards, 7, null);
                            } else {
                                jqavh = jqavhOZ7qYn;
                            }
                            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavh.ivfTYNl(jqavhUYRSwDm);
                            char c10 = 6;
                            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8)), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYa2, 6);
                            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhIvfTYNl);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                            if (sFMiYa2.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa2.rjljd6i();
                            if (sFMiYa2.eImdmIyv()) {
                                sFMiYa2.rrOpSI(function0EszJ2B0a2);
                            } else {
                                sFMiYa2.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                            }
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            sFMiYa2.rJCQt16(-1494509815);
                            for (final SmartGrid2XNCardRow smartGrid2XNCardRow : list2) {
                                int i14 = i13 + 1;
                                androidx.compose.ui.JQAVH jqavhIvfTYNl2 = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, false, 2, null);
                                androidx.compose.foundation.layout.BcXKTU bcXKTU2 = bcXKTU;
                                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                                int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhIvfTYNl2);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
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
                                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
                                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                                Function2 function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                                }
                                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                                int i15 = i12;
                                View subView = smartGrid2XNCardRow.getSubView();
                                List<Item> items = smartGrid2XNCardRow.getItems();
                                sFMiYa2.rJCQt16(1018048566);
                                final Function4<View, View, Integer, String, Unit> function7 = function4;
                                final View view3 = view;
                                boolean zMTWLV = sFMiYa2.mTWLV(function7) | sFMiYa2.aNB31q(view3) | sFMiYa2.aNB31q(smartGrid2XNCardRow) | sFMiYa2.n84TFkA9(i13);
                                Object objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: net.one97.storefront.view.viewholder.WKileomV
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return SmartGrid2XNComposeKt.AnonymousClass2.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(function7, view3, smartGrid2XNCardRow, i13, (String) obj2);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                Function1 function1 = (Function1) objSgXstV;
                                sFMiYa2.uYRSwDm();
                                sFMiYa2.rJCQt16(1018054162);
                                final Function3<Item, Integer, String, Unit> function8 = function3;
                                boolean zMTWLV2 = sFMiYa2.mTWLV(function8);
                                Object objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV2 = new Function3() { // from class: net.one97.storefront.view.viewholder.M5kWDf
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                            return SmartGrid2XNComposeKt.AnonymousClass2.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(function8, (Item) obj2, ((Integer) obj3).intValue(), (String) obj4);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYa2;
                                int i16 = i13;
                                long j16 = j10;
                                long j17 = j14;
                                SmartGrid2XNComposeKt.m2109SmartGridCard3w2XnYc(i16, view3, subView, items, customAction, j12, j13, j17, j16, function1, (Function3) objSgXstV2, sFMiYa3, CustomAction.$stable << 12, 0);
                                view = view3;
                                sFMiYa.dUI84();
                                sFMiYa2 = sFMiYa;
                                bcXKTU = bcXKTU2;
                                size = size;
                                i12 = i15;
                                i13 = i14;
                                obj = obj;
                                function4 = function7;
                                function3 = function8;
                                c10 = c10;
                                z10 = z10;
                                j10 = j16;
                                j14 = j17;
                            }
                            sFMiYa.uYRSwDm();
                            sFMiYa.dUI84();
                            i12++;
                            j10 = j10;
                            sFMiYa2 = sFMiYa;
                            j14 = j14;
                        }
                        sFMiYa.uYRSwDm();
                        sFMiYa.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                    invoke(sFMiYa3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa3, int i13) {
                    if ((i13 & 3) == 2 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(419188337, i13, -1, "net.one97.storefront.view.viewholder.SmartGrid2XNWidget.<anonymous> (SmartGrid2XNCompose.kt:256)");
                    }
                    androidx.compose.runtime.LksRT6.eszJ2B0a(androidx.compose.material.D4KLUvX.zDWsfFRp().zDWsfFRp(SFComposeFlexKt.MyRippleConfiguration("v1", customAction, sFMiYa3, (CustomAction.$stable << 3) | 6)), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1462092593, true, new AnonymousClass1(title, jAXYSYCVY, cardRows, view, customAction, jAXYSYCVY2, jAXYSYCVY3, jAXYSYCVY4, jAXYSYCVY5, onHeaderEvent, onItemEvent), sFMiYa3, 54), sFMiYa3, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYa2, 54), sFMiYa2, 384, 3);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo2 = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.W8ZYB
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartGrid2XNComposeKt.SmartGrid2XNWidget$lambda$1(view, cardRows, customAction, onHeaderEvent, onItemEvent, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartGrid2XNWidget$lambda$0(View view, List list, CustomAction customAction, Function4 function4, Function3 function3, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        SmartGrid2XNWidget(view, list, customAction, function4, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartGrid2XNWidget$lambda$1(View view, List list, CustomAction customAction, Function4 function4, Function3 function3, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        SmartGrid2XNWidget(view, list, customAction, function4, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r6v26, types: [int] */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: SmartGridCard-3w2XnYc, reason: not valid java name */
    public static final void m2109SmartGridCard3w2XnYc(final int i10, final View view, final View view2, final List<? extends Item> list, final CustomAction customAction, final long j10, final long j11, final long j12, final long j13, final Function1<? super String, Unit> function1, final Function3<? super Item, ? super Integer, ? super String, Unit> function3, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        int i14;
        View view3;
        int i15;
        int i16;
        final String string;
        r11p5ikb.W7Cnq5 w7Cnq5;
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E;
        int i17;
        boolean z10;
        int i18;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Object obj;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        boolean z11;
        boolean z12;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp;
        boolean z13;
        boolean z14;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp2;
        String imageUrl;
        CustomAction customAction2 = customAction;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2078857909);
        if ((i11 & 6) == 0) {
            i13 = i10;
            i14 = (sFMiYaMK94T.n84TFkA9(i13) ? 4 : 2) | i11;
        } else {
            i13 = i10;
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(view) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            view3 = view2;
            i14 |= sFMiYaMK94T.aNB31q(view3) ? 256 : 128;
        } else {
            view3 = view2;
        }
        if ((i11 & 3072) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(list) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i14 |= (32768 & i11) == 0 ? sFMiYaMK94T.mTWLV(customAction2) : sFMiYaMK94T.aNB31q(customAction2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i11) == 0) {
            i15 = i14 | (sFMiYaMK94T.bsO5Vo(j10) ? 131072 : 65536);
        } else {
            i15 = i14;
        }
        if ((i11 & 1572864) == 0) {
            i15 |= sFMiYaMK94T.bsO5Vo(j11) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i15 |= sFMiYaMK94T.bsO5Vo(j12) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i15 |= sFMiYaMK94T.bsO5Vo(j13) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i15 |= sFMiYaMK94T.aNB31q(function1) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i16 = i12 | (sFMiYaMK94T.aNB31q(function3) ? 4 : 2);
        } else {
            i16 = i12;
        }
        if ((306783379 & i15) == 306783378 && (i16 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2078857909, i15, i16, "net.one97.storefront.view.viewholder.SmartGridCard (SmartGrid2XNCompose.kt:336)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            androidx.compose.ui.graphics.ANa7XE aNa7XEResolveSfBorderColorOrNull = resolveSfBorderColorOrNull(context, resolveSmartGridCardBorderColorHex(view3), customAction2);
            SFPalette.BG bg2 = SFPalette.BG.ITEM_BG_COLOR;
            int i19 = R.color.white;
            MetaLayout metaLayout = view3.getmMetaLayout();
            int i20 = i16;
            long jAXYSYCVY = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i19, metaLayout != null ? metaLayout.getBgColor() : null, customAction2), false, 4, null));
            r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(18));
            String imageUrl2 = view3.getImageUrl();
            String str = imageUrl2 == null ? "" : imageUrl2;
            String title = view3.getTitle();
            String str2 = title == null ? "" : title;
            ViewTab viewTab = view3.getViewTab();
            String str3 = (viewTab == null || (imageUrl = viewTab.getImageUrl()) == null) ? "" : imageUrl;
            Long id2 = view3.getId();
            Integer numValueOf = Integer.valueOf(i13);
            sFMiYaMK94T.rJCQt16(1500600397);
            int i21 = 1879048192 & i15;
            boolean z15 = i21 == 536870912;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z15 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new SmartGrid2XNComposeKt$SmartGridCard$1$1(function1, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            int i22 = i15 << 3;
            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(id2, numValueOf, (Function2) objSgXstV, sFMiYaMK94T, i22 & 112);
            sFMiYaMK94T.rJCQt16(1500602951);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            boolean z16 = str.length() > 0;
            if (StringsKt.isBlank(str2)) {
                string = context.getString(R.string.smart_grid_2xn_header_actions);
                Intrinsics.checkNotNull(string);
            } else {
                string = str2;
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            boolean z17 = z16;
            int i23 = i15;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            if (aNa7XEResolveSfBorderColorOrNull != null) {
                w7Cnq5 = w7Cnq5IvfTYNl;
                jqavhOsx7Pl0E = androidx.compose.foundation.GU39Hcg.osx7Pl0E(mY3jR2, fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), aNa7XEResolveSfBorderColorOrNull.sMxPLer(), w7Cnq5);
            } else {
                w7Cnq5 = w7Cnq5IvfTYNl;
                jqavhOsx7Pl0E = mY3jR2;
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhOZ7qYn.ivfTYNl(jqavhOsx7Pl0E), w7Cnq5), jAXYSYCVY, null, 2, null), 0.0f, 0.0f, 0.0f, SmartGridCardBottomMargin, 7, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR3.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR3.rjljd6i();
            float f10 = 12;
            androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), 0.0f, SmartGridCardViewLevelTopMargin, 0.0f, 0.0f, 13, null), SmartGridCardHeaderBandHeight);
            sFMiYaMK94T.rJCQt16(-1402299760);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(string);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.RwTuuqnz
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SmartGrid2XNComposeKt.SmartGridCard_3w2XnYc$lambda$28$lambda$5$lambda$4(string, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhRjljd6i, false, (Function1) objSgXstV3, 1, null);
            androidx.compose.foundation.Kuh1mAB7 kuh1mAB7Osx7Pl0E = androidx.compose.material.D4KLUvX.osx7Pl0E(true, 0.0f, 0L, 6, null);
            sFMiYaMK94T.rJCQt16(-1402291933);
            boolean z18 = i21 == 536870912;
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (z18 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function0() { // from class: net.one97.storefront.view.viewholder.AJaMBK
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SmartGrid2XNComposeKt.SmartGridCard_3w2XnYc$lambda$28$lambda$7$lambda$6(function1);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhZDWsfFRp3, vVpVRy, kuh1mAB7Osx7Pl0E, false, null, null, (Function0) objSgXstV4, 28, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(2003138150);
            if (z17) {
                com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(2003139451);
                final String str4 = str;
                boolean zMTWLV2 = sFMiYaMK94T.mTWLV(str4);
                Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.IstGFG
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return SmartGrid2XNComposeKt.SmartGridCard_3w2XnYc$lambda$28$lambda$20$lambda$9$lambda$8(str4, (Context) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                Function1 function2 = (Function1) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(32)), r11p5ikb.GU39Hcg.oZ7qYn());
                sFMiYaMK94T.rJCQt16(2003154114);
                if (StringsKt.isBlank(str2)) {
                    z13 = true;
                    z14 = false;
                    jqavhZDWsfFRp2 = mY3jR2;
                } else {
                    sFMiYaMK94T.rJCQt16(2003156691);
                    Object objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: net.one97.storefront.view.viewholder.UUkLID
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return SmartGrid2XNComposeKt.SmartGridCard_3w2XnYc$lambda$28$lambda$20$lambda$11$lambda$10((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    z13 = true;
                    z14 = false;
                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV6, 1, null);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavhEszJ2B0a.ivfTYNl(jqavhZDWsfFRp2);
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1900021403, z13, new SmartGrid2XNComposeKt$SmartGridCard$2$3$3(context, customAction2), sFMiYaMK94T, 54);
                sFMiYaMK94T.rJCQt16(2003197408);
                Object objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = new Function1() { // from class: net.one97.storefront.view.viewholder.BlcPEwBI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return SmartGrid2XNComposeKt.SmartGridCard_3w2XnYc$lambda$28$lambda$20$lambda$13$lambda$12((com.paytm.utility.imagelib.compose.core.RFQ3AA8) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                z10 = z14;
                i18 = 16;
                i17 = i20;
                hicDZW.mTWLV(function2, "", jqavhIvfTYNl, null, mY3jRIvfTYNl, null, null, 0.0f, null, (Function1) objSgXstV7, sFMiYaMK94T, 805330992, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 488);
                sFMiYaMK94T = sFMiYaMK94T;
            } else {
                i17 = i20;
                z10 = false;
                i18 = 16;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYaMK94T;
            String str5 = str2;
            androidx.compose.material.HTDmd.aXYSYCVY(str5, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(z17 ? 8 : z10 ? 1.0f : 0.0f), 0.0f, 0.0f, 0.0f, 14, null), j10, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(0L, SFComposeFlexKt.getNonScaledSp(14, sFMiYaMK94T, 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0578: INVOKE 
                  (r8v26 'str5' java.lang.String)
                  (wrap androidx.compose.ui.JQAVH:0x0542: INVOKE 
                  (wrap androidx.compose.ui.JQAVH:0x0526: INVOKE 
                  (r38v4 'bcXKTU' androidx.compose.foundation.layout.BcXKTU)
                  (r10v2 'mY3jR2' androidx.compose.ui.JQAVH$MY3jR)
                  (1.0f float)
                  false
                  (2 int)
                  (null java.lang.Object)
                 STATIC call: androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.CPitRVD, androidx.compose.ui.JQAVH, float, boolean, int, java.lang.Object):androidx.compose.ui.JQAVH A[MD:(androidx.compose.foundation.layout.CPitRVD, androidx.compose.ui.JQAVH, float, boolean, int, java.lang.Object):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:132))
                  (wrap float:0x052f: INVOKE 
                  (wrap float:?: TERNARY null = ((r46v0 'z17' boolean) != false) ? (8 int) : (wrap ??:0x0536: TERNARY null = ((r6v25 'z10' boolean) == true) ? (1.0f float) : (0.0f float)))
                 STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED] (LINE:133))
                  (0.0f float)
                  (0.0f float)
                  (0.0f float)
                  (14 int)
                  (null java.lang.Object)
                 STATIC call: androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH, float, float, float, float, int, java.lang.Object):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, float, float, float, float, int, java.lang.Object):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:134))
                  (r89v0 'j10' long)
                  (0 long)
                  (null androidx.compose.ui.text.font.IMpOqqn)
                  (null androidx.compose.ui.text.font.ZKBAd)
                  (null androidx.compose.ui.text.font.VI3TfJlk)
                  (0 long)
                  (null androidx.compose.ui.text.style.Lx1jI)
                  (null androidx.compose.ui.text.style.JQAVH)
                  (0 long)
                  (wrap int:0x051a: INVOKE 
                  (wrap androidx.compose.ui.text.style.AXWzg4r$MY3jR:0x0518: SGET  A[WRAPPED] (LINE:131) androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a androidx.compose.ui.text.style.AXWzg4r$MY3jR)
                 VIRTUAL call: androidx.compose.ui.text.style.AXWzg4r.MY3jR.aXYSYCVY():int A[MD:():int (m), WRAPPED] (LINE:131))
                  false
                  (1 int)
                  (0 int)
                  (null kotlin.jvm.functions.Function1)
                  (wrap androidx.compose.ui.text.ZTkvew3:0x0515: CONSTRUCTOR 
                  (0 long)
                  (wrap long:0x04de: INVOKE 
                  (14 int)
                  (r15v1 'sFMiYaMK94T' androidx.compose.runtime.SFMiYa)
                  (r99v1 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
                 STATIC call: net.one97.storefront.view.viewholder.SFComposeFlexKt.getNonScaledSp(int, androidx.compose.runtime.SFMiYa, int):long A[MD:(int, androidx.compose.runtime.SFMiYa, int):long (m), WRAPPED])
                  (null androidx.compose.ui.text.font.ZKBAd)
                  (null androidx.compose.ui.text.font.IMpOqqn)
                  (null androidx.compose.ui.text.font.PGzD6265)
                  (wrap androidx.compose.ui.text.font.VI3TfJlk:0x04d8: INVOKE  STATIC call: net.one97.storefront.view.viewholder.ui.theme.TypeKt.getInterFontSemiBold():androidx.compose.ui.text.font.VI3TfJlk A[MD:():androidx.compose.ui.text.font.VI3TfJlk (m), WRAPPED] (LINE:130))
                  (null java.lang.String)
                  (0 long)
                  (null androidx.compose.ui.text.style.MY3jR)
                  (null androidx.compose.ui.text.style.U080F)
                  (null yerx2.N1vNRFSd)
                  (0 long)
                  (null androidx.compose.ui.text.style.Lx1jI)
                  (null androidx.compose.ui.graphics.IY86dI)
                  (null androidx.compose.ui.graphics.drawscope.W7Cnq5)
                  (0 int)
                  (0 int)
                  (0 long)
                  (null androidx.compose.ui.text.style.Gyx10a)
                  (null androidx.compose.ui.text.GMtmhHQ)
                  (null androidx.compose.ui.text.style.GU39Hcg)
                  (0 int)
                  (0 int)
                  (null androidx.compose.ui.text.style.O5Z56VT6)
                  (16777181 int)
                  (null kotlin.jvm.internal.DefaultConstructorMarker)
                 A[MD:(long, long, androidx.compose.ui.text.font.ZKBAd, androidx.compose.ui.text.font.IMpOqqn, androidx.compose.ui.text.font.PGzD6265, androidx.compose.ui.text.font.VI3TfJlk, java.lang.String, long, androidx.compose.ui.text.style.MY3jR, androidx.compose.ui.text.style.U080F, yerx2.N1vNRFSd, long, androidx.compose.ui.text.style.Lx1jI, androidx.compose.ui.graphics.IY86dI, androidx.compose.ui.graphics.drawscope.W7Cnq5, int, int, long, androidx.compose.ui.text.style.Gyx10a, androidx.compose.ui.text.GMtmhHQ, androidx.compose.ui.text.style.GU39Hcg, int, int, androidx.compose.ui.text.style.O5Z56VT6, int, kotlin.jvm.internal.DefaultConstructorMarker):void (m), WRAPPED] (LINE:130) call: androidx.compose.ui.text.ZTkvew3.<init>(long, long, androidx.compose.ui.text.font.ZKBAd, androidx.compose.ui.text.font.IMpOqqn, androidx.compose.ui.text.font.PGzD6265, androidx.compose.ui.text.font.VI3TfJlk, java.lang.String, long, androidx.compose.ui.text.style.MY3jR, androidx.compose.ui.text.style.U080F, yerx2.N1vNRFSd, long, androidx.compose.ui.text.style.Lx1jI, androidx.compose.ui.graphics.IY86dI, androidx.compose.ui.graphics.drawscope.W7Cnq5, int, int, long, androidx.compose.ui.text.style.Gyx10a, androidx.compose.ui.text.GMtmhHQ, androidx.compose.ui.text.style.GU39Hcg, int, int, androidx.compose.ui.text.style.O5Z56VT6, int, kotlin.jvm.internal.DefaultConstructorMarker):void type: CONSTRUCTOR)
                  (r19v1 'sFMiYa4' androidx.compose.runtime.SFMiYa)
                  (wrap int:0x0548: ARITH (wrap int:0x0546: ARITH (r48v0 'i23' int) >> (9 int) A[WRAPPED]) & (896 int) A[WRAPPED])
                  (3120 int)
                  (55288 int)
                 STATIC call: androidx.compose.material.HTDmd.aXYSYCVY(java.lang.String, androidx.compose.ui.JQAVH, long, long, androidx.compose.ui.text.font.IMpOqqn, androidx.compose.ui.text.font.ZKBAd, androidx.compose.ui.text.font.VI3TfJlk, long, androidx.compose.ui.text.style.Lx1jI, androidx.compose.ui.text.style.JQAVH, long, int, boolean, int, int, kotlin.jvm.functions.Function1, androidx.compose.ui.text.ZTkvew3, androidx.compose.runtime.SFMiYa, int, int, int):void A[MD:(java.lang.String, androidx.compose.ui.JQAVH, long, long, androidx.compose.ui.text.font.IMpOqqn, androidx.compose.ui.text.font.ZKBAd, androidx.compose.ui.text.font.VI3TfJlk, long, androidx.compose.ui.text.style.Lx1jI, androidx.compose.ui.text.style.JQAVH, long, int, boolean, int, int, kotlin.jvm.functions.Function1, androidx.compose.ui.text.ZTkvew3, androidx.compose.runtime.SFMiYa, int, int, int):void (m)] (LINE:135) in method: net.one97.storefront.view.viewholder.SmartGrid2XNComposeKt.SmartGridCard-3w2XnYc(int, net.one97.storefront.modal.sfcommon.View, net.one97.storefront.modal.sfcommon.View, java.util.List<? extends net.one97.storefront.modal.sfcommon.Item>, net.one97.storefront.widgets.callback.CustomAction, long, long, long, long, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>, kotlin.jvm.functions.Function3<? super net.one97.storefront.modal.sfcommon.Item, ? super java.lang.Integer, ? super java.lang.String, kotlin.Unit>, androidx.compose.runtime.SFMiYa, int, int):void, file: classes5.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r99v1 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 2016
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.viewholder.SmartGrid2XNComposeKt.m2109SmartGridCard3w2XnYc(int, net.one97.storefront.modal.sfcommon.View, net.one97.storefront.modal.sfcommon.View, java.util.List, net.one97.storefront.widgets.callback.CustomAction, long, long, long, long, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.SFMiYa, int, int):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SmartGridCard_3w2XnYc$lambda$28$lambda$20$lambda$11$lambda$10(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SmartGridCard_3w2XnYc$lambda$28$lambda$20$lambda$13$lambda$12(com.paytm.utility.imagelib.compose.core.RFQ3AA8 it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR SmartGridCard_3w2XnYc$lambda$28$lambda$20$lambda$15$lambda$14(String str, Context reqCtx) {
            Intrinsics.checkNotNullParameter(reqCtx, "reqCtx");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(reqCtx);
            int i10 = R.dimen.dimen_16dp;
            return com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a.nZaGFW(i10, i10), str, null, 2, null).pwNLHN6(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SmartGridCard_3w2XnYc$lambda$28$lambda$20$lambda$17$lambda$16(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SmartGridCard_3w2XnYc$lambda$28$lambda$20$lambda$19$lambda$18(com.paytm.utility.imagelib.compose.core.RFQ3AA8 it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR SmartGridCard_3w2XnYc$lambda$28$lambda$20$lambda$9$lambda$8(String str, Context reqCtx) {
            Intrinsics.checkNotNullParameter(reqCtx, "reqCtx");
            return com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(reqCtx).aXYSYCVY(), str, null, 2, null).pwNLHN6(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SmartGridCard_3w2XnYc$lambda$28$lambda$27$lambda$24$lambda$23(Item item, Function3 function3, int i10) {
            if (item != null) {
                function3.invoke(item, Integer.valueOf(i10), SFConstants.CLICK);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SmartGridCard_3w2XnYc$lambda$28$lambda$27$lambda$26$lambda$25(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SmartGridCard_3w2XnYc$lambda$28$lambda$5$lambda$4(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SmartGridCard_3w2XnYc$lambda$28$lambda$7$lambda$6(Function1 function1) {
            function1.invoke(SFConstants.CLICK);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SmartGridCard_3w2XnYc$lambda$29(int i10, View view, View view2, List list, CustomAction customAction, long j10, long j11, long j12, long j13, Function1 function1, Function3 function3, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
            m2109SmartGridCard3w2XnYc(i10, view, view2, list, customAction, j10, j11, j12, j13, function1, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i12));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: SmartGridItemSlot-nBX6wN0, reason: not valid java name */
        private static final void m2110SmartGridItemSlotnBX6wN0(final androidx.compose.ui.JQAVH jqavh, final Item item, final View view, final View view2, final long j10, final long j11, final CustomAction customAction, final Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
            int i11;
            final String str;
            androidx.compose.runtime.SFMiYa sFMiYa2;
            Item.LayoutData layout;
            androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2093842415);
            if ((i10 & 6) == 0) {
                i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= sFMiYaMK94T.aNB31q(item) ? 32 : 16;
            }
            if ((i10 & 24576) == 0) {
                i11 |= sFMiYaMK94T.bsO5Vo(j10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((196608 & i10) == 0) {
                i11 |= sFMiYaMK94T.bsO5Vo(j11) ? 131072 : 65536;
            }
            if ((1572864 & i10) == 0) {
                i11 |= (2097152 & i10) == 0 ? sFMiYaMK94T.mTWLV(customAction) : sFMiYaMK94T.aNB31q(customAction) ? 1048576 : 524288;
            }
            if ((12582912 & i10) == 0) {
                i11 |= sFMiYaMK94T.aNB31q(function0) ? 8388608 : 4194304;
            }
            if ((4792339 & i11) == 4792338 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
            } else {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2093842415, i11, -1, "net.one97.storefront.view.viewholder.SmartGridItemSlot (SmartGrid2XNCompose.kt:550)");
                }
                Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                long jM2112resolveSfTextColorOrDefaultjzV_Hc0 = m2112resolveSfTextColorOrDefaultjzV_Hc0(context, (item == null || (layout = item.getLayout()) == null) ? null : layout.getTitleTextColor(), SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, j10, customAction);
                long jM2112resolveSfTextColorOrDefaultjzV_Hc1 = m2112resolveSfTextColorOrDefaultjzV_Hc0(context, item != null ? item.getSubTitleColor() : null, SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.color_7E7E7E, j11, customAction);
                String strSmartGridItemPrimaryLine = smartGridItemPrimaryLine(item);
                String strSmartGridItemSubtitleLine = smartGridItemSubtitleLine(item);
                SmartGridItemLineLayout smartGridItemLineLayoutResolveSmartGridItemLineLayout = resolveSmartGridItemLineLayout(strSmartGridItemPrimaryLine, strSmartGridItemSubtitleLine);
                if (!StringsKt.isBlank(strSmartGridItemPrimaryLine) && !StringsKt.isBlank(strSmartGridItemSubtitleLine)) {
                    str = strSmartGridItemPrimaryLine + ". " + strSmartGridItemSubtitleLine;
                } else if (StringsKt.isBlank(strSmartGridItemPrimaryLine)) {
                    str = !StringsKt.isBlank(strSmartGridItemSubtitleLine) ? strSmartGridItemSubtitleLine : " ";
                } else {
                    str = strSmartGridItemPrimaryLine;
                }
                sFMiYaMK94T.rJCQt16(734747176);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.text.font.VI3TfJlk interFontSemiBold = TypeKt.getInterFontSemiBold();
                long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYaMK94T, 6);
                androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
                androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(0L, nonScaledSp, null, null, null, interFontSemiBold, null, 0L, null, null, null, 0L, null, null, null, mY3jR2.osx7Pl0E(), 0, 0L, null, null, null, 0, 0, null, 16744413, null);
                androidx.compose.ui.text.ZTkvew3 zTkvew4 = new androidx.compose.ui.text.ZTkvew3(0L, SFComposeFlexKt.getNonScaledSp(12, sFMiYaMK94T, 6), null, null, null, TypeKt.getInterFontMedium(), null, 0L, null, null, null, 0L, null, null, null, mY3jR2.osx7Pl0E(), 0, 0L, null, null, null, 0, 0, null, 16744413, null);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh, 0.0f, 1, null), SmartGridCardItemSlotHeight), androidx.compose.ui.graphics.LuF0Mbnr.eszJ2B0a());
                sFMiYaMK94T.rJCQt16(734765317);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(str);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.viewholder.IxACKa
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmartGrid2XNComposeKt.SmartGridItemSlot_nBX6wN0$lambda$32$lambda$31(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV2, 1, null).ivfTYNl(item != null ? androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, vVpVRy, androidx.compose.material.D4KLUvX.osx7Pl0E(true, 0.0f, 0L, 6, null), false, null, null, function0, 28, null) : androidx.compose.ui.JQAVH.eszJ2B0a), fxz8mb.GU39Hcg.qLLw0g(12), 0.0f, 2, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.oZ7qYn(), false);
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
                androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(mY3jR5, 0.0f, 1, null), 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), mY3jR3.qLLw0g(), sFMiYaMK94T, 6);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                int i12 = WhenMappings.$EnumSwitchMapping$0[smartGridItemLineLayoutResolveSmartGridItemLineLayout.ordinal()];
                if (i12 == 1) {
                    sFMiYaMK94T.rJCQt16(-1007348680);
                    androidx.compose.ui.text.style.AXWzg4r.MY3jR mY3jR6 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.material.HTDmd.aXYSYCVY(strSmartGridItemPrimaryLine, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, 1, null), jM2112resolveSfTextColorOrDefaultjzV_Hc0, 0L, null, null, null, 0L, null, null, 0L, mY3jR6.aXYSYCVY(), false, 1, 0, null, zTkvew3, sFMiYa2, 48, 3120, 55288);
                    androidx.compose.material.HTDmd.aXYSYCVY(strSmartGridItemSubtitleLine, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, 1, null), jM2112resolveSfTextColorOrDefaultjzV_Hc1, 0L, null, null, null, 0L, null, null, 0L, mY3jR6.aXYSYCVY(), false, 1, 0, null, zTkvew4, sFMiYa2, 48, 3120, 55288);
                    sFMiYa2.uYRSwDm();
                    Unit unit = Unit.INSTANCE;
                } else if (i12 == 2) {
                    sFMiYaMK94T.rJCQt16(-1006617049);
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.material.HTDmd.aXYSYCVY(strSmartGridItemPrimaryLine, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, 1, null), jM2112resolveSfTextColorOrDefaultjzV_Hc0, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, zTkvew3, sFMiYa2, 48, 3120, 55288);
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit2 = Unit.INSTANCE;
                } else if (i12 == 3) {
                    sFMiYaMK94T.rJCQt16(-1006204191);
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.material.HTDmd.aXYSYCVY(strSmartGridItemSubtitleLine, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, 1, null), jM2112resolveSfTextColorOrDefaultjzV_Hc1, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, zTkvew4, sFMiYa2, 48, 3120, 55288);
                    sFMiYa2.uYRSwDm();
                    Unit unit3 = Unit.INSTANCE;
                } else {
                    if (i12 != 4) {
                        sFMiYaMK94T.rJCQt16(798787419);
                        sFMiYaMK94T.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYaMK94T.rJCQt16(-1005814335);
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit4 = Unit.INSTANCE;
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.B56B0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SmartGrid2XNComposeKt.SmartGridItemSlot_nBX6wN0$lambda$35(jqavh, item, view, view2, j10, j11, customAction, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SmartGridItemSlot_nBX6wN0$lambda$35(androidx.compose.ui.JQAVH jqavh, Item item, View view, View view2, long j10, long j11, CustomAction customAction, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            m2110SmartGridItemSlotnBX6wN0(jqavh, item, view, view2, j10, j11, customAction, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
            return Unit.INSTANCE;
        }

        public static final String firstNonBlank(String... candidates) {
            Intrinsics.checkNotNullParameter(candidates, "candidates");
            int length = candidates.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    return null;
                }
                String str = candidates[i10];
                String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
                if (string != null && string.length() != 0) {
                    return string;
                }
                i10++;
            }
        }

        public static final androidx.compose.ui.graphics.ANa7XE resolveSfBorderColorOrNull(Context context, String str, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (str == null || StringsKt.isBlank(str)) {
                return null;
            }
            return androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_COLOR, R.color.divider_smart_button_2xn, StringsKt.trim((CharSequence) str).toString(), customAction), false, 4, null)));
        }

        /* JADX INFO: renamed from: resolveSfTextColorOrDefault-jzV_Hc0, reason: not valid java name */
        public static final long m2112resolveSfTextColorOrDefaultjzV_Hc0(Context context, String str, SFPalette.TEXT paletteFallback, int i10, long j10, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paletteFallback, "paletteFallback");
            return (str == null || StringsKt.isBlank(str)) ? j10 : androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(paletteFallback, i10, str, customAction), false, 4, null));
        }

        public static final String resolveSmartGridCardBorderColorHex(View cardView) {
            Intrinsics.checkNotNullParameter(cardView, "cardView");
            SFJsonObject viewLayout = cardView.getViewLayout();
            String string = viewLayout != null ? viewLayout.getString(Item.KEY_CTA_BORDER_COLOR) : null;
            MetaLayout metaLayout = cardView.getmMetaLayout();
            return firstNonBlank(string, metaLayout != null ? metaLayout.getmBoundaryColor() : null);
        }

        public static final SmartGridItemLineLayout resolveSmartGridItemLineLayout(String line1, String line2) {
            Intrinsics.checkNotNullParameter(line1, "line1");
            Intrinsics.checkNotNullParameter(line2, "line2");
            boolean zIsBlank = StringsKt.isBlank(line1);
            boolean zIsBlank2 = StringsKt.isBlank(line2);
            if (!zIsBlank && !zIsBlank2) {
                return SmartGridItemLineLayout.BOTH_SINGLE_LINE;
            }
            if (zIsBlank) {
                return !zIsBlank2 ? SmartGridItemLineLayout.SUBTITLE_ONLY_MULTILINE : SmartGridItemLineLayout.EMPTY;
            }
            return SmartGridItemLineLayout.TITLE_ONLY_MULTILINE;
        }

        public static final String resolveSmartGridItemTitleColorHex(Item item) {
            Item.LayoutData layout;
            if (item == null || (layout = item.getLayout()) == null) {
                return null;
            }
            return layout.getTitleTextColor();
        }

        public static final String smartGridItemPrimaryLine(Item item) {
            String str;
            return (item == null || (str = item.getmTitle()) == null) ? "" : str;
        }

        public static final String smartGridItemSubtitleLine(Item item) {
            String itemSubtitle;
            return (item == null || (itemSubtitle = item.getItemSubtitle()) == null) ? "" : itemSubtitle;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SmartGridItemSlot_nBX6wN0$lambda$32$lambda$31(String str, androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            Intrinsics.checkNotNullParameter(xR9Xco, LXsi.UxbbQmxmxcP);
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(xR9Xco, str);
            return Unit.INSTANCE;
        }
    }
