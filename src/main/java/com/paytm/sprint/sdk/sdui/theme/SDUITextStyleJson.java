package com.paytm.sprint.sdk.sdui.theme;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003JD\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006 "}, d2 = {"Lcom/paytm/sprint/sdk/sdui/theme/SDUITextStyleJson;", "", "fontSizeSp", "", "fontWeight", "", "colorHex", "lineHeightSp", "fontFamily", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getFontSizeSp", "()I", "getFontWeight", "()Ljava/lang/String;", "getColorHex", "getLineHeightSp", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFontFamily", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/theme/SDUITextStyleJson;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SDUITextStyleJson {
    public static final int $stable = 0;
    private final String colorHex;
    private final String fontFamily;
    private final int fontSizeSp;
    private final String fontWeight;
    private final Integer lineHeightSp;

    public SDUITextStyleJson() {
        this(0, null, null, null, null, 31, null);
    }

    public static /* synthetic */ SDUITextStyleJson copy$default(SDUITextStyleJson sDUITextStyleJson, int i10, String str, String str2, Integer num, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = sDUITextStyleJson.fontSizeSp;
        }
        if ((i11 & 2) != 0) {
            str = sDUITextStyleJson.fontWeight;
        }
        if ((i11 & 4) != 0) {
            str2 = sDUITextStyleJson.colorHex;
        }
        if ((i11 & 8) != 0) {
            num = sDUITextStyleJson.lineHeightSp;
        }
        if ((i11 & 16) != 0) {
            str3 = sDUITextStyleJson.fontFamily;
        }
        String str4 = str3;
        String str5 = str2;
        return sDUITextStyleJson.copy(i10, str, str5, num, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFontSizeSp() {
        return this.fontSizeSp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColorHex() {
        return this.colorHex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getLineHeightSp() {
        return this.lineHeightSp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final SDUITextStyleJson copy(int fontSizeSp, String fontWeight, String colorHex, Integer lineHeightSp, String fontFamily) {
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        return new SDUITextStyleJson(fontSizeSp, fontWeight, colorHex, lineHeightSp, fontFamily);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITextStyleJson)) {
            return false;
        }
        SDUITextStyleJson sDUITextStyleJson = (SDUITextStyleJson) other;
        return this.fontSizeSp == sDUITextStyleJson.fontSizeSp && Intrinsics.areEqual(this.fontWeight, sDUITextStyleJson.fontWeight) && Intrinsics.areEqual(this.colorHex, sDUITextStyleJson.colorHex) && Intrinsics.areEqual(this.lineHeightSp, sDUITextStyleJson.lineHeightSp) && Intrinsics.areEqual(this.fontFamily, sDUITextStyleJson.fontFamily);
    }

    public final String getColorHex() {
        return this.colorHex;
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final int getFontSizeSp() {
        return this.fontSizeSp;
    }

    public final String getFontWeight() {
        return this.fontWeight;
    }

    public final Integer getLineHeightSp() {
        return this.lineHeightSp;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.fontSizeSp) * 31) + this.fontWeight.hashCode()) * 31;
        String str = this.colorHex;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.lineHeightSp;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.fontFamily.hashCode();
    }

    public String toString() {
        return "SDUITextStyleJson(fontSizeSp=" + this.fontSizeSp + ", fontWeight=" + this.fontWeight + ", colorHex=" + this.colorHex + ", lineHeightSp=" + this.lineHeightSp + ", fontFamily=" + this.fontFamily + ")";
    }

    public SDUITextStyleJson(int i10, String fontWeight, String str, Integer num, String fontFamily) {
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        this.fontSizeSp = i10;
        this.fontWeight = fontWeight;
        this.colorHex = str;
        this.lineHeightSp = num;
        this.fontFamily = fontFamily;
    }

    public /* synthetic */ SDUITextStyleJson(int i10, String str, String str2, Integer num, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 14 : i10, (i11 & 2) != 0 ? "normal" : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : num, (i11 & 16) != 0 ? FontDefaults.DEFAULT_FONT_FAMILY : str3);
    }
}
