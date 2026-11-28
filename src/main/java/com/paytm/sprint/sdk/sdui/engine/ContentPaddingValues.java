package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006("}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ContentPaddingValues;", "", "start", "", SFConstants.TOP, "end", "bottom", "startBind", "", "topBind", "endBind", "bottomBind", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStart", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTop", "getEnd", "getBottom", "getStartBind", "()Ljava/lang/String;", "getTopBind", "getEndBind", "getBottomBind", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/engine/ContentPaddingValues;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContentPaddingValues {
    public static final int $stable = 0;
    private final Integer bottom;
    private final String bottomBind;
    private final Integer end;
    private final String endBind;
    private final Integer start;
    private final String startBind;
    private final Integer top;
    private final String topBind;

    public ContentPaddingValues() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ ContentPaddingValues copy$default(ContentPaddingValues contentPaddingValues, Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = contentPaddingValues.start;
        }
        if ((i10 & 2) != 0) {
            num2 = contentPaddingValues.top;
        }
        if ((i10 & 4) != 0) {
            num3 = contentPaddingValues.end;
        }
        if ((i10 & 8) != 0) {
            num4 = contentPaddingValues.bottom;
        }
        if ((i10 & 16) != 0) {
            str = contentPaddingValues.startBind;
        }
        if ((i10 & 32) != 0) {
            str2 = contentPaddingValues.topBind;
        }
        if ((i10 & 64) != 0) {
            str3 = contentPaddingValues.endBind;
        }
        if ((i10 & 128) != 0) {
            str4 = contentPaddingValues.bottomBind;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str;
        String str8 = str2;
        return contentPaddingValues.copy(num, num2, num3, num4, str7, str8, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStartBind() {
        return this.startBind;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTopBind() {
        return this.topBind;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEndBind() {
        return this.endBind;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBottomBind() {
        return this.bottomBind;
    }

    public final ContentPaddingValues copy(Integer start, Integer top, Integer end, Integer bottom, String startBind, String topBind, String endBind, String bottomBind) {
        return new ContentPaddingValues(start, top, end, bottom, startBind, topBind, endBind, bottomBind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentPaddingValues)) {
            return false;
        }
        ContentPaddingValues contentPaddingValues = (ContentPaddingValues) other;
        return Intrinsics.areEqual(this.start, contentPaddingValues.start) && Intrinsics.areEqual(this.top, contentPaddingValues.top) && Intrinsics.areEqual(this.end, contentPaddingValues.end) && Intrinsics.areEqual(this.bottom, contentPaddingValues.bottom) && Intrinsics.areEqual(this.startBind, contentPaddingValues.startBind) && Intrinsics.areEqual(this.topBind, contentPaddingValues.topBind) && Intrinsics.areEqual(this.endBind, contentPaddingValues.endBind) && Intrinsics.areEqual(this.bottomBind, contentPaddingValues.bottomBind);
    }

    public final Integer getBottom() {
        return this.bottom;
    }

    public final String getBottomBind() {
        return this.bottomBind;
    }

    public final Integer getEnd() {
        return this.end;
    }

    public final String getEndBind() {
        return this.endBind;
    }

    public final Integer getStart() {
        return this.start;
    }

    public final String getStartBind() {
        return this.startBind;
    }

    public final Integer getTop() {
        return this.top;
    }

    public final String getTopBind() {
        return this.topBind;
    }

    public int hashCode() {
        Integer num = this.start;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.top;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.end;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.bottom;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.startBind;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.topBind;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endBind;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bottomBind;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "ContentPaddingValues(start=" + this.start + ", top=" + this.top + ", end=" + this.end + ", bottom=" + this.bottom + ", startBind=" + this.startBind + ", topBind=" + this.topBind + ", endBind=" + this.endBind + ", bottomBind=" + this.bottomBind + ")";
    }

    public ContentPaddingValues(Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, String str3, String str4) {
        this.start = num;
        this.top = num2;
        this.end = num3;
        this.bottom = num4;
        this.startBind = str;
        this.topBind = str2;
        this.endBind = str3;
        this.bottomBind = str4;
    }

    public /* synthetic */ ContentPaddingValues(Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : num4, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : str3, (i10 & 128) != 0 ? null : str4);
    }
}
