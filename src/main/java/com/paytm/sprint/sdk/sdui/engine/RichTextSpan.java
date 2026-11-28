package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003Jl\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0006HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/RichTextSpan;", "", "text", "", "color", "fontSize", "", "fontWeight", "fontFamily", "fontStyle", "textDecoration", "eventActions", "Lkotlinx/serialization/json/JsonElement;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;)V", "getText", "()Ljava/lang/String;", "getColor", "getFontSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFontWeight", "getFontFamily", "getFontStyle", "getTextDecoration", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/engine/RichTextSpan;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RichTextSpan {
    public static final int $stable = 0;
    private final String color;
    private final JsonElement eventActions;
    private final String fontFamily;
    private final Integer fontSize;
    private final String fontStyle;
    private final String fontWeight;
    private final String text;
    private final String textDecoration;

    public RichTextSpan() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ RichTextSpan copy$default(RichTextSpan richTextSpan, String str, String str2, Integer num, String str3, String str4, String str5, String str6, JsonElement jsonElement, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = richTextSpan.text;
        }
        if ((i10 & 2) != 0) {
            str2 = richTextSpan.color;
        }
        if ((i10 & 4) != 0) {
            num = richTextSpan.fontSize;
        }
        if ((i10 & 8) != 0) {
            str3 = richTextSpan.fontWeight;
        }
        if ((i10 & 16) != 0) {
            str4 = richTextSpan.fontFamily;
        }
        if ((i10 & 32) != 0) {
            str5 = richTextSpan.fontStyle;
        }
        if ((i10 & 64) != 0) {
            str6 = richTextSpan.textDecoration;
        }
        if ((i10 & 128) != 0) {
            jsonElement = richTextSpan.eventActions;
        }
        String str7 = str6;
        JsonElement jsonElement2 = jsonElement;
        String str8 = str4;
        String str9 = str5;
        return richTextSpan.copy(str, str2, num, str3, str8, str9, str7, jsonElement2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFontStyle() {
        return this.fontStyle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTextDecoration() {
        return this.textDecoration;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final JsonElement getEventActions() {
        return this.eventActions;
    }

    public final RichTextSpan copy(String text, String color, Integer fontSize, String fontWeight, String fontFamily, String fontStyle, String textDecoration, JsonElement eventActions) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new RichTextSpan(text, color, fontSize, fontWeight, fontFamily, fontStyle, textDecoration, eventActions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RichTextSpan)) {
            return false;
        }
        RichTextSpan richTextSpan = (RichTextSpan) other;
        return Intrinsics.areEqual(this.text, richTextSpan.text) && Intrinsics.areEqual(this.color, richTextSpan.color) && Intrinsics.areEqual(this.fontSize, richTextSpan.fontSize) && Intrinsics.areEqual(this.fontWeight, richTextSpan.fontWeight) && Intrinsics.areEqual(this.fontFamily, richTextSpan.fontFamily) && Intrinsics.areEqual(this.fontStyle, richTextSpan.fontStyle) && Intrinsics.areEqual(this.textDecoration, richTextSpan.textDecoration) && Intrinsics.areEqual(this.eventActions, richTextSpan.eventActions);
    }

    public final String getColor() {
        return this.color;
    }

    public final JsonElement getEventActions() {
        return this.eventActions;
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final Integer getFontSize() {
        return this.fontSize;
    }

    public final String getFontStyle() {
        return this.fontStyle;
    }

    public final String getFontWeight() {
        return this.fontWeight;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextDecoration() {
        return this.textDecoration;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.color;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.fontSize;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.fontWeight;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fontFamily;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fontStyle;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.textDecoration;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        JsonElement jsonElement = this.eventActions;
        return iHashCode7 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public String toString() {
        return "RichTextSpan(text=" + this.text + ", color=" + this.color + ", fontSize=" + this.fontSize + ", fontWeight=" + this.fontWeight + ", fontFamily=" + this.fontFamily + ", fontStyle=" + this.fontStyle + ", textDecoration=" + this.textDecoration + ", eventActions=" + this.eventActions + ")";
    }

    public RichTextSpan(String text, String str, Integer num, String str2, String str3, String str4, String str5, JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.color = str;
        this.fontSize = num;
        this.fontWeight = str2;
        this.fontFamily = str3;
        this.fontStyle = str4;
        this.textDecoration = str5;
        this.eventActions = jsonElement;
    }

    public /* synthetic */ RichTextSpan(String str, String str2, Integer num, String str3, String str4, String str5, String str6, JsonElement jsonElement, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : jsonElement);
    }
}
