package net.one97.storefront.utils;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0010J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0010J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0010Jt\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b3\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b4\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b5\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b6\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b7\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b8\u0010\u0010R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b9\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b:\u0010\u0010R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b;\u0010\u0010¨\u0006<"}, d2 = {"Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;", "", "Landroidx/compose/ui/graphics/ANa7XE;", "containerBg", "widgetTitle", "ctaText", "itemTextStrong", "itemTextMedium", "carouselItemText", "columnBackground", "imagePlaceholder", "scrollIndicatorThumb", "scrollIndicatorTrack", "<init>", "(JJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-0d7_KjU", "()J", "component1", "component2-0d7_KjU", "component2", "component3-0d7_KjU", "component3", "component4-0d7_KjU", "component4", "component5-0d7_KjU", "component5", "component6-0d7_KjU", "component6", "component7-0d7_KjU", "component7", "component8-0d7_KjU", "component8", "component9-0d7_KjU", "component9", "component10-0d7_KjU", "component10", "copy--K518z4", "(JJJJJJJJJJ)Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "J", "getContainerBg-0d7_KjU", "getWidgetTitle-0d7_KjU", "getCtaText-0d7_KjU", "getItemTextStrong-0d7_KjU", "getItemTextMedium-0d7_KjU", "getCarouselItemText-0d7_KjU", "getColumnBackground-0d7_KjU", "getImagePlaceholder-0d7_KjU", "getScrollIndicatorThumb-0d7_KjU", "getScrollIndicatorTrack-0d7_KjU", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmartCarouselCard2XNPalette {
    public static final int $stable = 0;
    private final long carouselItemText;
    private final long columnBackground;
    private final long containerBg;
    private final long ctaText;
    private final long imagePlaceholder;
    private final long itemTextMedium;
    private final long itemTextStrong;
    private final long scrollIndicatorThumb;
    private final long scrollIndicatorTrack;
    private final long widgetTitle;

    public /* synthetic */ SmartCarouselCard2XNPalette(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19);
    }

    /* JADX INFO: renamed from: copy--K518z4$default, reason: not valid java name */
    public static /* synthetic */ SmartCarouselCard2XNPalette m2028copyK518z4$default(SmartCarouselCard2XNPalette smartCarouselCard2XNPalette, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, int i10, Object obj) {
        long j20;
        long j21;
        long j22 = (i10 & 1) != 0 ? smartCarouselCard2XNPalette.containerBg : j10;
        long j23 = (i10 & 2) != 0 ? smartCarouselCard2XNPalette.widgetTitle : j11;
        long j24 = (i10 & 4) != 0 ? smartCarouselCard2XNPalette.ctaText : j12;
        long j25 = (i10 & 8) != 0 ? smartCarouselCard2XNPalette.itemTextStrong : j13;
        long j26 = (i10 & 16) != 0 ? smartCarouselCard2XNPalette.itemTextMedium : j14;
        long j27 = (i10 & 32) != 0 ? smartCarouselCard2XNPalette.carouselItemText : j15;
        long j28 = (i10 & 64) != 0 ? smartCarouselCard2XNPalette.columnBackground : j16;
        long j29 = j22;
        long j30 = (i10 & 128) != 0 ? smartCarouselCard2XNPalette.imagePlaceholder : j17;
        long j31 = (i10 & 256) != 0 ? smartCarouselCard2XNPalette.scrollIndicatorThumb : j18;
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            j21 = j31;
            j20 = smartCarouselCard2XNPalette.scrollIndicatorTrack;
        } else {
            j20 = j19;
            j21 = j31;
        }
        return smartCarouselCard2XNPalette.m2039copyK518z4(j29, j23, j24, j25, j26, j27, j28, j30, j21, j20);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getContainerBg() {
        return this.containerBg;
    }

    /* JADX INFO: renamed from: component10-0d7_KjU, reason: not valid java name and from getter */
    public final long getScrollIndicatorTrack() {
        return this.scrollIndicatorTrack;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getWidgetTitle() {
        return this.widgetTitle;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getItemTextStrong() {
        return this.itemTextStrong;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getItemTextMedium() {
        return this.itemTextMedium;
    }

    /* JADX INFO: renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
    public final long getCarouselItemText() {
        return this.carouselItemText;
    }

    /* JADX INFO: renamed from: component7-0d7_KjU, reason: not valid java name and from getter */
    public final long getColumnBackground() {
        return this.columnBackground;
    }

    /* JADX INFO: renamed from: component8-0d7_KjU, reason: not valid java name and from getter */
    public final long getImagePlaceholder() {
        return this.imagePlaceholder;
    }

    /* JADX INFO: renamed from: component9-0d7_KjU, reason: not valid java name and from getter */
    public final long getScrollIndicatorThumb() {
        return this.scrollIndicatorThumb;
    }

    /* JADX INFO: renamed from: copy--K518z4, reason: not valid java name */
    public final SmartCarouselCard2XNPalette m2039copyK518z4(long containerBg, long widgetTitle, long ctaText, long itemTextStrong, long itemTextMedium, long carouselItemText, long columnBackground, long imagePlaceholder, long scrollIndicatorThumb, long scrollIndicatorTrack) {
        return new SmartCarouselCard2XNPalette(containerBg, widgetTitle, ctaText, itemTextStrong, itemTextMedium, carouselItemText, columnBackground, imagePlaceholder, scrollIndicatorThumb, scrollIndicatorTrack, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartCarouselCard2XNPalette)) {
            return false;
        }
        SmartCarouselCard2XNPalette smartCarouselCard2XNPalette = (SmartCarouselCard2XNPalette) other;
        return androidx.compose.ui.graphics.ANa7XE.yxejkub(this.containerBg, smartCarouselCard2XNPalette.containerBg) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.widgetTitle, smartCarouselCard2XNPalette.widgetTitle) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.ctaText, smartCarouselCard2XNPalette.ctaText) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.itemTextStrong, smartCarouselCard2XNPalette.itemTextStrong) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.itemTextMedium, smartCarouselCard2XNPalette.itemTextMedium) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.carouselItemText, smartCarouselCard2XNPalette.carouselItemText) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.columnBackground, smartCarouselCard2XNPalette.columnBackground) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.imagePlaceholder, smartCarouselCard2XNPalette.imagePlaceholder) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.scrollIndicatorThumb, smartCarouselCard2XNPalette.scrollIndicatorThumb) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.scrollIndicatorTrack, smartCarouselCard2XNPalette.scrollIndicatorTrack);
    }

    /* JADX INFO: renamed from: getCarouselItemText-0d7_KjU, reason: not valid java name */
    public final long m2040getCarouselItemText0d7_KjU() {
        return this.carouselItemText;
    }

    /* JADX INFO: renamed from: getColumnBackground-0d7_KjU, reason: not valid java name */
    public final long m2041getColumnBackground0d7_KjU() {
        return this.columnBackground;
    }

    /* JADX INFO: renamed from: getContainerBg-0d7_KjU, reason: not valid java name */
    public final long m2042getContainerBg0d7_KjU() {
        return this.containerBg;
    }

    /* JADX INFO: renamed from: getCtaText-0d7_KjU, reason: not valid java name */
    public final long m2043getCtaText0d7_KjU() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: getImagePlaceholder-0d7_KjU, reason: not valid java name */
    public final long m2044getImagePlaceholder0d7_KjU() {
        return this.imagePlaceholder;
    }

    /* JADX INFO: renamed from: getItemTextMedium-0d7_KjU, reason: not valid java name */
    public final long m2045getItemTextMedium0d7_KjU() {
        return this.itemTextMedium;
    }

    /* JADX INFO: renamed from: getItemTextStrong-0d7_KjU, reason: not valid java name */
    public final long m2046getItemTextStrong0d7_KjU() {
        return this.itemTextStrong;
    }

    /* JADX INFO: renamed from: getScrollIndicatorThumb-0d7_KjU, reason: not valid java name */
    public final long m2047getScrollIndicatorThumb0d7_KjU() {
        return this.scrollIndicatorThumb;
    }

    /* JADX INFO: renamed from: getScrollIndicatorTrack-0d7_KjU, reason: not valid java name */
    public final long m2048getScrollIndicatorTrack0d7_KjU() {
        return this.scrollIndicatorTrack;
    }

    /* JADX INFO: renamed from: getWidgetTitle-0d7_KjU, reason: not valid java name */
    public final long m2049getWidgetTitle0d7_KjU() {
        return this.widgetTitle;
    }

    public int hashCode() {
        return (((((((((((((((((androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.containerBg) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.widgetTitle)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.ctaText)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.itemTextStrong)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.itemTextMedium)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.carouselItemText)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.columnBackground)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.imagePlaceholder)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.scrollIndicatorThumb)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.scrollIndicatorTrack);
    }

    public String toString() {
        return "SmartCarouselCard2XNPalette(containerBg=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.containerBg) + ", widgetTitle=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.widgetTitle) + ", ctaText=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.ctaText) + ", itemTextStrong=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.itemTextStrong) + ", itemTextMedium=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.itemTextMedium) + ", carouselItemText=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.carouselItemText) + ", columnBackground=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.columnBackground) + ", imagePlaceholder=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.imagePlaceholder) + ", scrollIndicatorThumb=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.scrollIndicatorThumb) + ", scrollIndicatorTrack=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.scrollIndicatorTrack) + ")";
    }

    private SmartCarouselCard2XNPalette(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        this.containerBg = j10;
        this.widgetTitle = j11;
        this.ctaText = j12;
        this.itemTextStrong = j13;
        this.itemTextMedium = j14;
        this.carouselItemText = j15;
        this.columnBackground = j16;
        this.imagePlaceholder = j17;
        this.scrollIndicatorThumb = j18;
        this.scrollIndicatorTrack = j19;
    }
}
