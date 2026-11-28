package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0007HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006("}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", "", "family", "", "weight", "style", "size", "", "lineHeight", "", "letterSpacing", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V", "getFamily", "()Ljava/lang/String;", "getWeight", "getStyle", "getSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLineHeight", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLetterSpacing", "getToken", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/engine/FontConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FontConfig {
    public static final int $stable = 0;
    private final String family;
    private final Float letterSpacing;
    private final Float lineHeight;
    private final Integer size;
    private final String style;
    private final String token;
    private final String weight;

    public FontConfig() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ FontConfig copy$default(FontConfig fontConfig, String str, String str2, String str3, Integer num, Float f10, Float f11, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fontConfig.family;
        }
        if ((i10 & 2) != 0) {
            str2 = fontConfig.weight;
        }
        if ((i10 & 4) != 0) {
            str3 = fontConfig.style;
        }
        if ((i10 & 8) != 0) {
            num = fontConfig.size;
        }
        if ((i10 & 16) != 0) {
            f10 = fontConfig.lineHeight;
        }
        if ((i10 & 32) != 0) {
            f11 = fontConfig.letterSpacing;
        }
        if ((i10 & 64) != 0) {
            str4 = fontConfig.token;
        }
        Float f12 = f11;
        String str5 = str4;
        Float f13 = f10;
        String str6 = str3;
        return fontConfig.copy(str, str2, str6, num, f13, f12, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFamily() {
        return this.family;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getLineHeight() {
        return this.lineHeight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getLetterSpacing() {
        return this.letterSpacing;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public final FontConfig copy(String family, String weight, String style, Integer size, Float lineHeight, Float letterSpacing, String token) {
        return new FontConfig(family, weight, style, size, lineHeight, letterSpacing, token);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontConfig)) {
            return false;
        }
        FontConfig fontConfig = (FontConfig) other;
        return Intrinsics.areEqual(this.family, fontConfig.family) && Intrinsics.areEqual(this.weight, fontConfig.weight) && Intrinsics.areEqual(this.style, fontConfig.style) && Intrinsics.areEqual(this.size, fontConfig.size) && Intrinsics.areEqual((Object) this.lineHeight, (Object) fontConfig.lineHeight) && Intrinsics.areEqual((Object) this.letterSpacing, (Object) fontConfig.letterSpacing) && Intrinsics.areEqual(this.token, fontConfig.token);
    }

    public final String getFamily() {
        return this.family;
    }

    public final Float getLetterSpacing() {
        return this.letterSpacing;
    }

    public final Float getLineHeight() {
        return this.lineHeight;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getWeight() {
        return this.weight;
    }

    public int hashCode() {
        String str = this.family;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.weight;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.style;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.size;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Float f10 = this.lineHeight;
        int iHashCode5 = (iHashCode4 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Float f11 = this.letterSpacing;
        int iHashCode6 = (iHashCode5 + (f11 == null ? 0 : f11.hashCode())) * 31;
        String str4 = this.token;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "FontConfig(family=" + this.family + ", weight=" + this.weight + ", style=" + this.style + ", size=" + this.size + ", lineHeight=" + this.lineHeight + ", letterSpacing=" + this.letterSpacing + ", token=" + this.token + ")";
    }

    public FontConfig(String str, String str2, String str3, Integer num, Float f10, Float f11, String str4) {
        this.family = str;
        this.weight = str2;
        this.style = str3;
        this.size = num;
        this.lineHeight = f10;
        this.letterSpacing = f11;
        this.token = str4;
    }

    public /* synthetic */ FontConfig(String str, String str2, String str3, Integer num, Float f10, Float f11, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : f10, (i10 & 32) != 0 ? null : f11, (i10 & 64) != 0 ? null : str4);
    }
}
