package net.one97.storefront.view.customviews.bonusextension;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0011\b\u0082\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u001e\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015Jd\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0010J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0010R%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b.\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b0\u0010\u001aR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b1\u0010\u0015¨\u00062"}, d2 = {"Lnet/one97/storefront/view/customviews/bonusextension/BonusRowMetrics;", "", "", "prefix", "suffix", "Lkotlin/Pair;", "formatParts", "Lfxz8mb/GU39Hcg;", "digitSlotWidth", "totalIntrinsicWidth", "", "needsEllipsis", "maxWidth", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;FFZFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lkotlin/Pair;", "component4-D9Ej5fM", "()F", "component4", "component5-D9Ej5fM", "component5", "component6", "()Z", "component7-D9Ej5fM", "component7", "copy-sRyHQac", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;FFZF)Lnet/one97/storefront/view/customviews/bonusextension/BonusRowMetrics;", "copy", "toString", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrefix", "getSuffix", "Lkotlin/Pair;", "getFormatParts", "F", "getDigitSlotWidth-D9Ej5fM", "getTotalIntrinsicWidth-D9Ej5fM", "Z", "getNeedsEllipsis", "getMaxWidth-D9Ej5fM", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class BonusRowMetrics {
    private final float digitSlotWidth;
    private final Pair<String, String> formatParts;
    private final float maxWidth;
    private final boolean needsEllipsis;
    private final String prefix;
    private final String suffix;
    private final float totalIntrinsicWidth;

    public /* synthetic */ BonusRowMetrics(String str, String str2, Pair pair, float f10, float f11, boolean z10, float f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, pair, f10, f11, z10, f12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-sRyHQac$default, reason: not valid java name */
    public static /* synthetic */ BonusRowMetrics m2077copysRyHQac$default(BonusRowMetrics bonusRowMetrics, String str, String str2, Pair pair, float f10, float f11, boolean z10, float f12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bonusRowMetrics.prefix;
        }
        if ((i10 & 2) != 0) {
            str2 = bonusRowMetrics.suffix;
        }
        if ((i10 & 4) != 0) {
            pair = bonusRowMetrics.formatParts;
        }
        if ((i10 & 8) != 0) {
            f10 = bonusRowMetrics.digitSlotWidth;
        }
        if ((i10 & 16) != 0) {
            f11 = bonusRowMetrics.totalIntrinsicWidth;
        }
        if ((i10 & 32) != 0) {
            z10 = bonusRowMetrics.needsEllipsis;
        }
        if ((i10 & 64) != 0) {
            f12 = bonusRowMetrics.maxWidth;
        }
        boolean z11 = z10;
        float f13 = f12;
        float f14 = f11;
        Pair pair2 = pair;
        return bonusRowMetrics.m2081copysRyHQac(str, str2, pair2, f10, f14, z11, f13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrefix() {
        return this.prefix;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSuffix() {
        return this.suffix;
    }

    public final Pair<String, String> component3() {
        return this.formatParts;
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name and from getter */
    public final float getDigitSlotWidth() {
        return this.digitSlotWidth;
    }

    /* JADX INFO: renamed from: component5-D9Ej5fM, reason: not valid java name and from getter */
    public final float getTotalIntrinsicWidth() {
        return this.totalIntrinsicWidth;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getNeedsEllipsis() {
        return this.needsEllipsis;
    }

    /* JADX INFO: renamed from: component7-D9Ej5fM, reason: not valid java name and from getter */
    public final float getMaxWidth() {
        return this.maxWidth;
    }

    /* JADX INFO: renamed from: copy-sRyHQac, reason: not valid java name */
    public final BonusRowMetrics m2081copysRyHQac(String prefix, String suffix, Pair<String, String> formatParts, float digitSlotWidth, float totalIntrinsicWidth, boolean needsEllipsis, float maxWidth) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return new BonusRowMetrics(prefix, suffix, formatParts, digitSlotWidth, totalIntrinsicWidth, needsEllipsis, maxWidth, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BonusRowMetrics)) {
            return false;
        }
        BonusRowMetrics bonusRowMetrics = (BonusRowMetrics) other;
        return Intrinsics.areEqual(this.prefix, bonusRowMetrics.prefix) && Intrinsics.areEqual(this.suffix, bonusRowMetrics.suffix) && Intrinsics.areEqual(this.formatParts, bonusRowMetrics.formatParts) && fxz8mb.GU39Hcg.uTIfLNK0(this.digitSlotWidth, bonusRowMetrics.digitSlotWidth) && fxz8mb.GU39Hcg.uTIfLNK0(this.totalIntrinsicWidth, bonusRowMetrics.totalIntrinsicWidth) && this.needsEllipsis == bonusRowMetrics.needsEllipsis && fxz8mb.GU39Hcg.uTIfLNK0(this.maxWidth, bonusRowMetrics.maxWidth);
    }

    /* JADX INFO: renamed from: getDigitSlotWidth-D9Ej5fM, reason: not valid java name */
    public final float m2082getDigitSlotWidthD9Ej5fM() {
        return this.digitSlotWidth;
    }

    public final Pair<String, String> getFormatParts() {
        return this.formatParts;
    }

    /* JADX INFO: renamed from: getMaxWidth-D9Ej5fM, reason: not valid java name */
    public final float m2083getMaxWidthD9Ej5fM() {
        return this.maxWidth;
    }

    public final boolean getNeedsEllipsis() {
        return this.needsEllipsis;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    /* JADX INFO: renamed from: getTotalIntrinsicWidth-D9Ej5fM, reason: not valid java name */
    public final float m2084getTotalIntrinsicWidthD9Ej5fM() {
        return this.totalIntrinsicWidth;
    }

    public int hashCode() {
        int iHashCode = ((this.prefix.hashCode() * 31) + this.suffix.hashCode()) * 31;
        Pair<String, String> pair = this.formatParts;
        return ((((((((iHashCode + (pair == null ? 0 : pair.hashCode())) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.digitSlotWidth)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.totalIntrinsicWidth)) * 31) + Boolean.hashCode(this.needsEllipsis)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.maxWidth);
    }

    public String toString() {
        return "BonusRowMetrics(prefix=" + this.prefix + ", suffix=" + this.suffix + ", formatParts=" + this.formatParts + ", digitSlotWidth=" + fxz8mb.GU39Hcg.yxejkub(this.digitSlotWidth) + ", totalIntrinsicWidth=" + fxz8mb.GU39Hcg.yxejkub(this.totalIntrinsicWidth) + ", needsEllipsis=" + this.needsEllipsis + ", maxWidth=" + fxz8mb.GU39Hcg.yxejkub(this.maxWidth) + ")";
    }

    private BonusRowMetrics(String prefix, String suffix, Pair<String, String> pair, float f10, float f11, boolean z10, float f12) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        this.prefix = prefix;
        this.suffix = suffix;
        this.formatParts = pair;
        this.digitSlotWidth = f10;
        this.totalIntrinsicWidth = f11;
        this.needsEllipsis = z10;
        this.maxWidth = f12;
    }
}
