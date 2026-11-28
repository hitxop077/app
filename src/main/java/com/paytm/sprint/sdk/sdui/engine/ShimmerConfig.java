package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;", "", "type", "", "lines", "", "height", p497q7.SFMiYa.WIDTH, "borderRadius", "baseColor", "highlightColor", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getLines", "()I", "getHeight", "getWidth", "getBorderRadius", "getBaseColor", "getHighlightColor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShimmerConfig {
    public static final int $stable = 0;
    private final String baseColor;
    private final String borderRadius;
    private final String height;
    private final String highlightColor;
    private final int lines;
    private final String type;
    private final String width;

    public ShimmerConfig() {
        this(null, 0, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ ShimmerConfig copy$default(ShimmerConfig shimmerConfig, String str, int i10, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = shimmerConfig.type;
        }
        if ((i11 & 2) != 0) {
            i10 = shimmerConfig.lines;
        }
        if ((i11 & 4) != 0) {
            str2 = shimmerConfig.height;
        }
        if ((i11 & 8) != 0) {
            str3 = shimmerConfig.width;
        }
        if ((i11 & 16) != 0) {
            str4 = shimmerConfig.borderRadius;
        }
        if ((i11 & 32) != 0) {
            str5 = shimmerConfig.baseColor;
        }
        if ((i11 & 64) != 0) {
            str6 = shimmerConfig.highlightColor;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return shimmerConfig.copy(str, i10, str10, str3, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLines() {
        return this.lines;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBorderRadius() {
        return this.borderRadius;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBaseColor() {
        return this.baseColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getHighlightColor() {
        return this.highlightColor;
    }

    public final ShimmerConfig copy(String type, int lines, String height, String width, String borderRadius, String baseColor, String highlightColor) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ShimmerConfig(type, lines, height, width, borderRadius, baseColor, highlightColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShimmerConfig)) {
            return false;
        }
        ShimmerConfig shimmerConfig = (ShimmerConfig) other;
        return Intrinsics.areEqual(this.type, shimmerConfig.type) && this.lines == shimmerConfig.lines && Intrinsics.areEqual(this.height, shimmerConfig.height) && Intrinsics.areEqual(this.width, shimmerConfig.width) && Intrinsics.areEqual(this.borderRadius, shimmerConfig.borderRadius) && Intrinsics.areEqual(this.baseColor, shimmerConfig.baseColor) && Intrinsics.areEqual(this.highlightColor, shimmerConfig.highlightColor);
    }

    public final String getBaseColor() {
        return this.baseColor;
    }

    public final String getBorderRadius() {
        return this.borderRadius;
    }

    public final String getHeight() {
        return this.height;
    }

    public final String getHighlightColor() {
        return this.highlightColor;
    }

    public final int getLines() {
        return this.lines;
    }

    public final String getType() {
        return this.type;
    }

    public final String getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + Integer.hashCode(this.lines)) * 31;
        String str = this.height;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.width;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.borderRadius;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.baseColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.highlightColor;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "ShimmerConfig(type=" + this.type + ", lines=" + this.lines + ", height=" + this.height + ", width=" + this.width + ", borderRadius=" + this.borderRadius + ", baseColor=" + this.baseColor + ", highlightColor=" + this.highlightColor + ")";
    }

    public ShimmerConfig(String type, int i10, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.lines = i10;
        this.height = str;
        this.width = str2;
        this.borderRadius = str3;
        this.baseColor = str4;
        this.highlightColor = str5;
    }

    public /* synthetic */ ShimmerConfig(String str, int i10, String str2, String str3, String str4, String str5, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? p497q7.SFMiYa.FILTER_TYPE_RECTANGULAR : str, (i11 & 2) != 0 ? 1 : i10, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : str6);
    }
}
