package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.color.SprintColorDelegateKt;
import easypay.manager.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J¿\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u00100JQ\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u001b2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u00109J0\u0010:\u001a\u00020;2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00112\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u001bH\u0002JM\u0010@\u001a\u00020A2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=H\u0002¢\u0006\u0002\u0010EJM\u0010F\u001a\u00020G2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=H\u0002¢\u0006\u0002\u0010JJ(\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u001b2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0011H\u0002J1\u0010O\u001a\u00020;2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0002\u0010PJ\u0010\u0010Q\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u0007H\u0002J\u0010\u0010S\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u0007H\u0002J\u0010\u0010T\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u0007H\u0002J\u0010\u0010U\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u0007H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TopBarBuilder;", "", "<init>", "()V", "toCollapsingLayout", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$CollapsingLayout;", "component", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$TopBar;", "toCollapsingLayoutHonoringMaterialStyle", "SMALL_TOPBAR_HEIGHT", "", "PINNED_CHROME_HEIGHT", "BIG_TITLE_FADE", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RangedFactor;", "SMALL_TITLE_FADE", "HERO_BG_FADE", "tbMod", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "fillMaxSize", "", "fillMaxWidth", "fillMaxHeight", p497q7.SFMiYa.WIDTH, "height", "weight", "", "background", "", "gradient", "Lcom/paytm/sprint/sdk/sdui/engine/GradientValues;", "paddingAll", "paddingHorizontal", "paddingVertical", "paddingTop", "paddingBottom", "paddingStart", "paddingEnd", "alpha", "alphaBind", "offsetX", "offsetXBind", "offsetY", "offsetYBind", "scaleX", "scaleXBind", "scaleY", "scaleYBind", "cornerRadius", "(ZZZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/GradientValues;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Integer;)Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "tbText", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Text;", "content", "fontSize", "fontWeight", "color", "maxLines", "modifier", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Text;", "tbBox", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Box;", "children", "", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "contentAlignment", "tbRow", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Row;", "horizontalArrangement", "verticalAlignment", "spacing", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Row;", "tbColumn", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;", "verticalArrangement", "horizontalAlignment", "(Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;", "tbImage", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Image;", "url", "contentScale", "tbSpacer", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Box;", "buildSmallTopBar", "c", "buildMediumTopBar", "buildLargeTopBar", "buildHeroTopBar", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TopBarBuilder {
    public static final int $stable = 0;
    private static final int PINNED_CHROME_HEIGHT = 56;
    private static final int SMALL_TOPBAR_HEIGHT = 64;
    public static final TopBarBuilder INSTANCE = new TopBarBuilder();
    private static final LayoutComponent.RangedFactor BIG_TITLE_FADE = new LayoutComponent.RangedFactor(1.0f, 0.0f, 0.0f, 0.45f);
    private static final LayoutComponent.RangedFactor SMALL_TITLE_FADE = new LayoutComponent.RangedFactor(0.0f, 1.0f, 0.55f, 1.0f);
    private static final LayoutComponent.RangedFactor HERO_BG_FADE = new LayoutComponent.RangedFactor(0.0f, 1.0f, 0.3f, 1.0f);

    private TopBarBuilder() {
    }

    private final LayoutComponent.CollapsingLayout buildHeroTopBar(LayoutComponent.TopBar c10) {
        TopBarBuilder topBarBuilder;
        LayoutComponent.Image imageTbImage;
        String titleColor = c10.getTitleColor();
        if (titleColor == null) {
            titleColor = "#FFFFFF";
        }
        String str = titleColor;
        String subtitleColor = c10.getSubtitleColor();
        if (subtitleColor == null) {
            subtitleColor = "#E5E7EB";
        }
        String str2 = subtitleColor;
        String toolbarColor = c10.getToolbarColor();
        if (toolbarColor == null) {
            toolbarColor = "#0F172A";
        }
        String str3 = toolbarColor;
        String heroImageUrl = c10.getHeroImageUrl();
        if (heroImageUrl == null || StringsKt.isBlank(heroImageUrl)) {
            topBarBuilder = this;
            imageTbImage = null;
        } else {
            topBarBuilder = this;
            imageTbImage = topBarBuilder.tbImage(c10.getHeroImageUrl(), "crop", tbMod$default(topBarBuilder, true, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108862, null));
        }
        LayoutComponent.Image image = imageTbImage;
        LayoutComponent.Box boxTbBox$default = tbBox$default(this, tbMod$default(topBarBuilder, true, false, false, null, null, null, null, new GradientValues(CollectionsKt.listOf((Object[]) new String[]{"#00000000", "#80000000"}), 90.0f), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108734, null), null, null, 6, null);
        LayoutComponent.Box boxTbBox$default2 = tbBox$default(this, tbMod$default(this, true, false, false, null, null, null, str3, null, null, null, null, null, null, null, null, null, "{collapsing.heroBgAlpha}", null, null, null, null, null, null, null, null, null, 67043262, null), null, null, 6, null);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        TopBarBuilder topBarBuilder2 = INSTANCE;
        listCreateListBuilder.add(topBarBuilder2.tbText(c10.getTitle(), 24, "bold", str, 2, tbMod$default(topBarBuilder2, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, "{collapsing.bigTitleAlpha}", null, null, null, null, null, null, null, null, null, 67043327, null)));
        String subtitle = c10.getSubtitle();
        if (subtitle != null && !StringsKt.isBlank(subtitle)) {
            listCreateListBuilder.add(tbSpacer$default(topBarBuilder2, null, 4, null, 5, null));
            listCreateListBuilder.add(tbText$default(topBarBuilder2, c10.getSubtitle(), 13, null, str2, 2, tbMod$default(topBarBuilder2, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, "{collapsing.bigTitleAlpha}", null, null, null, null, null, null, null, null, null, 67043327, null), 4, null));
        }
        LayoutComponent.Box boxTbBox = tbBox(tbMod$default(this, true, false, false, null, null, null, null, null, null, 20, null, null, 20, null, null, null, null, null, null, null, null, null, null, null, null, null, 67104254, null), CollectionsKt.listOf(tbColumn$default(this, tbMod$default(this, false, true, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108861, null), null, "start", null, CollectionsKt.build(listCreateListBuilder), 10, null)), "bottomStart");
        String collapsedTitle = c10.getCollapsedTitle();
        if (collapsedTitle == null) {
            collapsedTitle = c10.getTitle();
        }
        LayoutComponent.Text textTbText = tbText(collapsedTitle, 18, "bold", str, 1, tbMod$default(this, false, false, false, null, null, Float.valueOf(1.0f), null, null, null, null, null, null, null, 4, null, null, "{collapsing.smallTitleAlpha}", null, null, null, null, null, null, null, null, null, 67035103, null));
        ComponentModifier componentModifierTbMod$default = tbMod$default(this, false, true, false, null, 56, null, null, null, null, 12, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108333, null);
        List listCreateListBuilder2 = CollectionsKt.createListBuilder();
        if (c10.getNavigationIcon() != null) {
            listCreateListBuilder2.add(c10.getNavigationIcon());
        }
        listCreateListBuilder2.add(textTbText);
        Iterator<T> it2 = c10.getToolbarActions().iterator();
        while (it2.hasNext()) {
            listCreateListBuilder2.add((LayoutComponent) it2.next());
        }
        Unit unit = Unit.INSTANCE;
        LayoutComponent.Row rowTbRow$default = tbRow$default(this, componentModifierTbMod$default, "start", SFConstants.CENTER, null, CollectionsKt.build(listCreateListBuilder2), 8, null);
        List listCreateListBuilder3 = CollectionsKt.createListBuilder();
        if (image != null) {
            listCreateListBuilder3.add(image);
        }
        listCreateListBuilder3.add(boxTbBox$default);
        listCreateListBuilder3.add(boxTbBox$default2);
        listCreateListBuilder3.add(boxTbBox);
        listCreateListBuilder3.add(rowTbRow$default);
        LayoutComponent.Box boxTbBox$default3 = tbBox$default(this, tbMod$default(this, true, false, false, null, null, null, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108798, null), CollectionsKt.build(listCreateListBuilder3), null, 4, null);
        LayoutComponent content = c10.getContent();
        String scrollBehavior = c10.getScrollBehavior();
        boolean enableSnap = c10.getEnableSnap();
        String statusBarScrimColor = c10.getStatusBarScrimColor();
        return new LayoutComponent.CollapsingLayout(null, null, c10.getEventActions(), null, null, null, null, null, null, boxTbBox$default3, content, 280, 56, scrollBehavior, enableSnap, null, 0.3f, null, statusBarScrimColor == null ? str3 : statusBarScrimColor, null, MapsKt.mapOf(TuplesKt.to("bigTitleAlpha", BIG_TITLE_FADE), TuplesKt.to("smallTitleAlpha", SMALL_TITLE_FADE), TuplesKt.to("heroBgAlpha", HERO_BG_FADE)), null, 2785787, null);
    }

    private final LayoutComponent.CollapsingLayout buildLargeTopBar(LayoutComponent.TopBar c10) {
        List list;
        String titleColor = c10.getTitleColor();
        if (titleColor == null) {
            titleColor = "#0F172A";
        }
        String str = titleColor;
        String subtitleColor = c10.getSubtitleColor();
        if (subtitleColor == null) {
            subtitleColor = "#6B7280";
        }
        String str2 = subtitleColor;
        String toolbarColor = c10.getToolbarColor();
        if (toolbarColor == null) {
            toolbarColor = "#FFFFFF";
        }
        String str3 = toolbarColor;
        String collapsedTitle = c10.getCollapsedTitle();
        if (collapsedTitle == null) {
            collapsedTitle = c10.getTitle();
        }
        LayoutComponent.Text textTbText = tbText(collapsedTitle, 18, "bold", str, 1, tbMod$default(this, false, false, false, null, null, Float.valueOf(1.0f), null, null, null, null, null, null, null, 4, null, null, "{collapsing.smallTitleAlpha}", null, null, null, null, null, null, null, null, null, 67035103, null));
        ComponentModifier componentModifierTbMod$default = tbMod$default(this, false, true, false, null, 56, null, null, null, null, 12, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108333, null);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (c10.getNavigationIcon() != null) {
            listCreateListBuilder.add(c10.getNavigationIcon());
        }
        listCreateListBuilder.add(textTbText);
        Iterator<T> it2 = c10.getToolbarActions().iterator();
        while (it2.hasNext()) {
            listCreateListBuilder.add((LayoutComponent) it2.next());
        }
        Unit unit = Unit.INSTANCE;
        LayoutComponent.Row rowTbRow$default = tbRow$default(this, componentModifierTbMod$default, "start", SFConstants.CENTER, null, CollectionsKt.build(listCreateListBuilder), 8, null);
        List listCreateListBuilder2 = CollectionsKt.createListBuilder();
        TopBarBuilder topBarBuilder = INSTANCE;
        listCreateListBuilder2.add(topBarBuilder.tbText(c10.getTitle(), 28, "bold", str, 1, tbMod$default(topBarBuilder, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, "{collapsing.bigTitleAlpha}", null, null, null, null, null, null, null, null, null, 67043327, null)));
        String subtitle = c10.getSubtitle();
        if (subtitle == null || StringsKt.isBlank(subtitle)) {
            list = listCreateListBuilder2;
        } else {
            listCreateListBuilder2.add(tbSpacer$default(topBarBuilder, null, 4, null, 5, null));
            list = listCreateListBuilder2;
            list.add(tbText$default(topBarBuilder, c10.getSubtitle(), 13, null, str2, 2, tbMod$default(topBarBuilder, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, "{collapsing.bigTitleAlpha}", null, null, null, null, null, null, null, null, null, 67043327, null), 4, null));
        }
        return new LayoutComponent.CollapsingLayout(null, null, c10.getEventActions(), null, null, null, null, null, null, tbBox$default(this, tbMod$default(this, true, false, false, null, null, null, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108798, null), CollectionsKt.listOf((Object[]) new LayoutComponent[]{tbColumn$default(this, tbMod$default(this, true, false, false, null, null, null, null, null, null, 20, null, null, 16, null, null, null, null, null, null, null, null, null, null, null, null, null, 67104254, null), "bottom", "start", null, CollectionsKt.build(list), 8, null), rowTbRow$default}), null, 4, null), c10.getContent(), Constants.ACTION_DELAY_PASSWORD_FOUND, 56, c10.getScrollBehavior(), c10.getEnableSnap(), null, 0.0f, null, c10.getStatusBarScrimColor(), null, MapsKt.mapOf(TuplesKt.to("bigTitleAlpha", BIG_TITLE_FADE), TuplesKt.to("smallTitleAlpha", SMALL_TITLE_FADE)), null, 2851323, null);
    }

    private final LayoutComponent.CollapsingLayout buildMediumTopBar(LayoutComponent.TopBar c10) {
        String titleColor = c10.getTitleColor();
        if (titleColor == null) {
            titleColor = "#0F172A";
        }
        String str = titleColor;
        String toolbarColor = c10.getToolbarColor();
        if (toolbarColor == null) {
            toolbarColor = "#FFFFFF";
        }
        String str2 = toolbarColor;
        String collapsedTitle = c10.getCollapsedTitle();
        if (collapsedTitle == null) {
            collapsedTitle = c10.getTitle();
        }
        LayoutComponent.Text textTbText = tbText(collapsedTitle, 18, "bold", str, 1, tbMod$default(this, false, false, false, null, null, Float.valueOf(1.0f), null, null, null, null, null, null, null, 4, null, null, "{collapsing.smallTitleAlpha}", null, null, null, null, null, null, null, null, null, 67035103, null));
        ComponentModifier componentModifierTbMod$default = tbMod$default(this, false, true, false, null, 56, null, null, null, null, 12, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108333, null);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (c10.getNavigationIcon() != null) {
            listCreateListBuilder.add(c10.getNavigationIcon());
        }
        listCreateListBuilder.add(textTbText);
        Iterator<T> it2 = c10.getToolbarActions().iterator();
        while (it2.hasNext()) {
            listCreateListBuilder.add((LayoutComponent) it2.next());
        }
        Unit unit = Unit.INSTANCE;
        LayoutComponent.Row rowTbRow$default = tbRow$default(this, componentModifierTbMod$default, "start", SFConstants.CENTER, null, CollectionsKt.build(listCreateListBuilder), 8, null);
        return new LayoutComponent.CollapsingLayout(null, null, c10.getEventActions(), null, null, null, null, null, null, tbBox$default(this, tbMod$default(this, true, false, false, null, null, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108798, null), CollectionsKt.listOf((Object[]) new LayoutComponent[]{tbColumn$default(this, tbMod$default(this, true, false, false, null, null, null, null, null, null, 20, null, null, 12, null, null, null, null, null, null, null, null, null, null, null, null, null, 67104254, null), "bottom", "start", null, CollectionsKt.listOf(tbText(c10.getTitle(), 22, "bold", str, 1, tbMod$default(this, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, "{collapsing.bigTitleAlpha}", null, null, null, null, null, null, null, null, null, 67043327, null))), 8, null), rowTbRow$default}), null, 4, null), c10.getContent(), 112, 56, c10.getScrollBehavior(), c10.getEnableSnap(), null, 0.0f, null, c10.getStatusBarScrimColor(), null, MapsKt.mapOf(TuplesKt.to("bigTitleAlpha", BIG_TITLE_FADE), TuplesKt.to("smallTitleAlpha", SMALL_TITLE_FADE)), null, 2851323, null);
    }

    private final LayoutComponent.CollapsingLayout buildSmallTopBar(LayoutComponent.TopBar c10) {
        String titleColor = c10.getTitleColor();
        if (titleColor == null) {
            titleColor = "#0F172A";
        }
        String str = titleColor;
        String toolbarColor = c10.getToolbarColor();
        if (toolbarColor == null) {
            toolbarColor = "#FFFFFF";
        }
        String str2 = toolbarColor;
        ComponentModifier componentModifierTbMod$default = tbMod$default(this, true, false, false, null, null, null, null, null, null, 12, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108350, null);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (c10.getNavigationIcon() != null) {
            listCreateListBuilder.add(c10.getNavigationIcon());
            listCreateListBuilder.add(tbSpacer$default(INSTANCE, 8, null, null, 6, null));
        }
        TopBarBuilder topBarBuilder = INSTANCE;
        String collapsedTitle = c10.getCollapsedTitle();
        if (collapsedTitle == null) {
            collapsedTitle = c10.getTitle();
        }
        listCreateListBuilder.add(topBarBuilder.tbText(collapsedTitle, 20, "bold", str, 1, tbMod$default(topBarBuilder, false, false, false, null, null, Float.valueOf(1.0f), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108831, null)));
        Iterator<T> it2 = c10.getToolbarActions().iterator();
        while (it2.hasNext()) {
            listCreateListBuilder.add((LayoutComponent) it2.next());
        }
        Unit unit = Unit.INSTANCE;
        return new LayoutComponent.CollapsingLayout(null, null, c10.getEventActions(), null, null, null, null, null, null, tbBox$default(this, tbMod$default(this, true, false, false, null, null, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108798, null), CollectionsKt.listOf(tbRow$default(this, componentModifierTbMod$default, "start", SFConstants.CENTER, null, CollectionsKt.build(listCreateListBuilder), 8, null)), null, 4, null), c10.getContent(), 64, 56, "pinned", false, null, 0.0f, null, c10.getStatusBarScrimColor(), null, null, null, 3899899, null);
    }

    private final LayoutComponent.Box tbBox(ComponentModifier modifier, List<? extends LayoutComponent> children, String contentAlignment) {
        return new LayoutComponent.Box(modifier, null, null, null, null, null, null, null, null, null, children, contentAlignment, false, null, 13310, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LayoutComponent.Box tbBox$default(TopBarBuilder topBarBuilder, ComponentModifier componentModifier, List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            componentModifier = null;
        }
        if ((i10 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        return topBarBuilder.tbBox(componentModifier, list, str);
    }

    private final LayoutComponent.Column tbColumn(ComponentModifier modifier, String verticalArrangement, String horizontalAlignment, Integer spacing, List<? extends LayoutComponent> children) {
        return new LayoutComponent.Column(modifier, null, null, null, null, null, null, null, null, null, children, verticalArrangement, horizontalAlignment, spacing, false, false, null, null, 246782, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LayoutComponent.Column tbColumn$default(TopBarBuilder topBarBuilder, ComponentModifier componentModifier, String str, String str2, Integer num, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            componentModifier = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            num = null;
        }
        if ((i10 & 16) != 0) {
            list = CollectionsKt.emptyList();
        }
        return topBarBuilder.tbColumn(componentModifier, str, str2, num, list);
    }

    private final LayoutComponent.Image tbImage(String url, String contentScale, ComponentModifier modifier) {
        return new LayoutComponent.Image(modifier, null, null, null, null, null, null, null, null, null, url, contentScale, null, null, null, null, null, null, null, null, null, null, null, 8385534, null);
    }

    public static /* synthetic */ LayoutComponent.Image tbImage$default(TopBarBuilder topBarBuilder, String str, String str2, ComponentModifier componentModifier, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "crop";
        }
        if ((i10 & 4) != 0) {
            componentModifier = null;
        }
        return topBarBuilder.tbImage(str, str2, componentModifier);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private final ComponentModifier tbMod(boolean fillMaxSize, boolean fillMaxWidth, boolean fillMaxHeight, Integer width, Integer height, Float weight, String background, GradientValues gradient, Integer paddingAll, Integer paddingHorizontal, Integer paddingVertical, Integer paddingTop, Integer paddingBottom, Integer paddingStart, Integer paddingEnd, Float alpha, String alphaBind, Integer offsetX, String offsetXBind, Integer offsetY, String offsetYBind, Float scaleX, String scaleXBind, Float scaleY, String scaleYBind, Integer cornerRadius) {
        List<String> listEmptyList;
        List<String> listPlus;
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{alphaBind, offsetXBind, offsetYBind, scaleXBind, scaleYBind});
        boolean z10 = false;
        if (!(listListOfNotNull instanceof Collection) || !listListOfNotNull.isEmpty()) {
            Iterator it2 = listListOfNotNull.iterator();
            while (true) {
                if (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (StringsKt.contains$default((CharSequence) str, '{', false, 2, (Object) null) || StringsKt.startsWith$default(str, "$", false, 2, (Object) null)) {
                    }
                } else {
                    List listListOfNotNull2 = CollectionsKt.listOfNotNull(background);
                    if (gradient != null) {
                        listEmptyList = gradient.getColors();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    listPlus = CollectionsKt.plus((Collection) listListOfNotNull2, (Iterable) listEmptyList);
                    if ((listPlus instanceof Collection) || !listPlus.isEmpty()) {
                        for (String str2 : listPlus) {
                            if (!StringsKt.contains$default((CharSequence) str2, '{', false, 2, (Object) null) || StringsKt.startsWith$default(str2, "$", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) SprintColorDelegateKt.COLOR_TOKEN_PREFIX, false, 2, (Object) null)) {
                            }
                        }
                    }
                }
                z10 = true;
                break;
            }
        }
        List listListOfNotNull3 = CollectionsKt.listOfNotNull(background);
        if (gradient != null) {
            listEmptyList = gradient.getColors();
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        listPlus = CollectionsKt.plus((Collection) listListOfNotNull3, (Iterable) listEmptyList);
        if (listPlus instanceof Collection) {
            while (r5.hasNext()) {
                if (!StringsKt.contains$default((CharSequence) str2, '{', false, 2, (Object) null)) {
                }
                z10 = true;
            }
        } else {
            while (r5.hasNext()) {
                if (!StringsKt.contains$default((CharSequence) str2, '{', false, 2, (Object) null)) {
                }
                z10 = true;
            }
        }
        return new ComponentModifier(fillMaxWidth, fillMaxHeight, fillMaxSize, null, null, width, null, height, null, null, null, null, null, null, null, null, weight, (paddingAll == null && paddingHorizontal == null && paddingVertical == null && paddingTop == null && paddingBottom == null && paddingStart == null && paddingEnd == null) ? null : new PaddingValues(paddingAll, paddingStart, paddingTop, paddingEnd, paddingBottom, paddingHorizontal, paddingVertical), null, background, gradient, cornerRadius, null, null, null, null, null, null, alpha, alphaBind, null, null, null, false, false, false, offsetX, offsetXBind, offsetY, offsetYBind, null, null, scaleX, scaleXBind, scaleY, scaleYBind, null, false, null, false, null, z10, null, -809173160, 1557263, null);
    }

    public static /* synthetic */ ComponentModifier tbMod$default(TopBarBuilder topBarBuilder, boolean z10, boolean z11, boolean z12, Integer num, Integer num2, Float f10, String str, GradientValues gradientValues, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Float f11, String str2, Integer num10, String str3, Integer num11, String str4, Float f12, String str5, Float f13, String str6, Integer num12, int i10, Object obj) {
        return topBarBuilder.tbMod((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) == 0 ? z12 : false, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : num2, (i10 & 32) != 0 ? null : f10, (i10 & 64) != 0 ? null : str, (i10 & 128) != 0 ? null : gradientValues, (i10 & 256) != 0 ? null : num3, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : num4, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : num5, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : num6, (i10 & 4096) != 0 ? null : num7, (i10 & 8192) != 0 ? null : num8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : num9, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : f11, (i10 & 65536) != 0 ? null : str2, (i10 & 131072) != 0 ? null : num10, (i10 & 262144) != 0 ? null : str3, (i10 & 524288) != 0 ? null : num11, (i10 & 1048576) != 0 ? null : str4, (i10 & 2097152) != 0 ? null : f12, (i10 & 4194304) != 0 ? null : str5, (i10 & 8388608) != 0 ? null : f13, (i10 & 16777216) != 0 ? null : str6, (i10 & 33554432) != 0 ? null : num12);
    }

    private final LayoutComponent.Row tbRow(ComponentModifier modifier, String horizontalArrangement, String verticalAlignment, Integer spacing, List<? extends LayoutComponent> children) {
        return new LayoutComponent.Row(modifier, null, null, null, null, null, null, null, null, null, children, horizontalArrangement, verticalAlignment, spacing, null, 17406, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LayoutComponent.Row tbRow$default(TopBarBuilder topBarBuilder, ComponentModifier componentModifier, String str, String str2, Integer num, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            componentModifier = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            num = null;
        }
        if ((i10 & 16) != 0) {
            list = CollectionsKt.emptyList();
        }
        return topBarBuilder.tbRow(componentModifier, str, str2, num, list);
    }

    private final LayoutComponent.Box tbSpacer(Integer width, Integer height, Float weight) {
        return tbBox$default(this, tbMod$default(this, false, false, false, width, height, weight, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108807, null), null, null, 6, null);
    }

    public static /* synthetic */ LayoutComponent.Box tbSpacer$default(TopBarBuilder topBarBuilder, Integer num, Integer num2, Float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            num2 = null;
        }
        if ((i10 & 4) != 0) {
            f10 = null;
        }
        return topBarBuilder.tbSpacer(num, num2, f10);
    }

    private final LayoutComponent.Text tbText(String content, Integer fontSize, String fontWeight, String color, Integer maxLines, ComponentModifier modifier) {
        return new LayoutComponent.Text(modifier, null, null, null, null, null, null, null, null, null, content, null, fontSize, null, fontWeight, null, null, null, null, null, null, color, null, maxLines, null, null, null, null, 257928190, null);
    }

    public static /* synthetic */ LayoutComponent.Text tbText$default(TopBarBuilder topBarBuilder, String str, Integer num, String str2, String str3, Integer num2, ComponentModifier componentModifier, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            num2 = null;
        }
        if ((i10 & 32) != 0) {
            componentModifier = null;
        }
        return topBarBuilder.tbText(str, num, str2, str3, num2, componentModifier);
    }

    public final LayoutComponent.CollapsingLayout toCollapsingLayout(LayoutComponent.TopBar component) {
        Intrinsics.checkNotNullParameter(component, "component");
        String variant = component.getVariant();
        int iHashCode = variant.hashCode();
        if (iHashCode != -1078030475) {
            if (iHashCode != 3198970) {
                if (iHashCode == 102742843 && variant.equals(ViewHolderFactory.LARGE)) {
                    return buildLargeTopBar(component);
                }
            } else if (variant.equals("hero")) {
                return buildHeroTopBar(component);
            }
        } else if (variant.equals("medium")) {
            return buildMediumTopBar(component);
        }
        return buildSmallTopBar(component);
    }

    public final LayoutComponent.CollapsingLayout toCollapsingLayoutHonoringMaterialStyle(LayoutComponent.TopBar component) {
        ComponentModifier modifier;
        ComponentModifier componentModifierCopy;
        MaterialStyle materialStyle;
        Intrinsics.checkNotNullParameter(component, "component");
        LayoutComponent.CollapsingLayout collapsingLayout = toCollapsingLayout(component);
        ComponentModifier modifier2 = component.getModifier();
        if (Intrinsics.areEqual((modifier2 == null || (materialStyle = modifier2.getMaterialStyle()) == null) ? null : materialStyle.getType(), "glass") && !Intrinsics.areEqual(component.getVariant(), "hero")) {
            LayoutComponent topBar = collapsingLayout.getTopBar();
            LayoutComponent.Box box = topBar instanceof LayoutComponent.Box ? (LayoutComponent.Box) topBar : null;
            if (box != null && (modifier = box.getModifier()) != null && (componentModifierCopy = modifier.copy(((-524289) & 1) != 0 ? modifier.fillMaxWidth : false, ((-524289) & 2) != 0 ? modifier.fillMaxHeight : false, ((-524289) & 4) != 0 ? modifier.fillMaxSize : false, ((-524289) & 8) != 0 ? modifier.widthPercent : null, ((-524289) & 16) != 0 ? modifier.heightPercent : null, ((-524289) & 32) != 0 ? modifier.width : null, ((-524289) & 64) != 0 ? modifier.widthBind : null, ((-524289) & 128) != 0 ? modifier.height : null, ((-524289) & 256) != 0 ? modifier.heightBind : null, ((-524289) & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? modifier.maxHeight : null, ((-524289) & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? modifier.maxHeightBind : null, ((-524289) & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? modifier.minHeight : null, ((-524289) & 4096) != 0 ? modifier.minHeightBind : null, ((-524289) & 8192) != 0 ? modifier.defaultMinHeight : null, ((-524289) & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? modifier.defaultMinHeightBind : null, ((-524289) & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? modifier.size : null, ((-524289) & 65536) != 0 ? modifier.weight : null, ((-524289) & 131072) != 0 ? modifier.padding : null, ((-524289) & 262144) != 0 ? modifier.margin : null, ((-524289) & 524288) != 0 ? modifier.background : null, ((-524289) & 1048576) != 0 ? modifier.gradient : null, ((-524289) & 2097152) != 0 ? modifier.cornerRadius : null, ((-524289) & 4194304) != 0 ? modifier.cornerRadiusTopStart : null, ((-524289) & 8388608) != 0 ? modifier.cornerRadiusTopEnd : null, ((-524289) & 16777216) != 0 ? modifier.cornerRadiusBottomStart : null, ((-524289) & 33554432) != 0 ? modifier.cornerRadiusBottomEnd : null, ((-524289) & 67108864) != 0 ? modifier.border : null, ((-524289) & 134217728) != 0 ? modifier.clickId : null, ((-524289) & 268435456) != 0 ? modifier.alpha : null, ((-524289) & 536870912) != 0 ? modifier.alphaBind : null, ((-524289) & 1073741824) != 0 ? modifier.shadow : null, ((-524289) & Integer.MIN_VALUE) != 0 ? modifier.materialStyle : null, (2097151 & 1) != 0 ? modifier.aspectRatio : null, (2097151 & 2) != 0 ? modifier.wrapContentWidth : false, (2097151 & 4) != 0 ? modifier.wrapContentHeight : false, (2097151 & 8) != 0 ? modifier.wrapContentSize : false, (2097151 & 16) != 0 ? modifier.offsetX : null, (2097151 & 32) != 0 ? modifier.offsetXBind : null, (2097151 & 64) != 0 ? modifier.offsetY : null, (2097151 & 128) != 0 ? modifier.offsetYBind : null, (2097151 & 256) != 0 ? modifier.rotate : null, (2097151 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? modifier.rotateBind : null, (2097151 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? modifier.scaleX : null, (2097151 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? modifier.scaleXBind : null, (2097151 & 4096) != 0 ? modifier.scaleY : null, (2097151 & 8192) != 0 ? modifier.scaleYBind : null, (2097151 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? modifier.align : null, (2097151 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? modifier.matchParentSize : false, (2097151 & 65536) != 0 ? modifier.zIndex : null, (2097151 & 131072) != 0 ? modifier.clipToBounds : false, (2097151 & 262144) != 0 ? modifier.pressFeedback : null, (2097151 & 524288) != 0 ? modifier.hasTemplatePlaceholders : false, (2097151 & 1048576) != 0 ? modifier.bindings : null)) != null) {
                return LayoutComponent.CollapsingLayout.copy$default(collapsingLayout, null, null, null, null, null, null, null, null, null, box.copy((16382 & 1) != 0 ? box.modifier : componentModifierCopy, (16382 & 2) != 0 ? box.actions : null, (16382 & 4) != 0 ? box.eventActions : null, (16382 & 8) != 0 ? box.visibility : null, (16382 & 16) != 0 ? box.animation : null, (16382 & 32) != 0 ? box.id : null, (16382 & 64) != 0 ? box.analytics : null, (16382 & 128) != 0 ? box.dataProvider : null, (16382 & 256) != 0 ? box.transitions : null, (16382 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? box.nudge : null, (16382 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? box.children : null, (16382 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? box.contentAlignment : null, (16382 & 4096) != 0 ? box.propagateMinConstraints : false, (16382 & 8192) != 0 ? box.bindings : null), null, 0, 0, null, false, null, 0.0f, null, null, null, null, null, 4193791, null);
            }
        }
        return collapsingLayout;
    }
}
