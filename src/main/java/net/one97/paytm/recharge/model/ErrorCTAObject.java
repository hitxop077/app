package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012,\b\u0002\u0010\t\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nj\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u0001`\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010'\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nj\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u0001`\fHÆ\u0003J\u007f\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032,\b\u0002\u0010\t\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nj\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u0001`\fHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012RB\u0010\t\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nj\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u0001`\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lnet/one97/paytm/recharge/model/ErrorCTAObject;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "textColor", "", "bgColor", "borderColor", "deeplink", "label", "buttonAction", "additionalInfo", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "getTextColor", "()Ljava/lang/String;", "setTextColor", "(Ljava/lang/String;)V", "getBgColor", "setBgColor", "getBorderColor", "setBorderColor", "getDeeplink", "setDeeplink", "getLabel", "setLabel", "getButtonAction", "setButtonAction", "getAdditionalInfo", "()Ljava/util/HashMap;", "setAdditionalInfo", "(Ljava/util/HashMap;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ErrorCTAObject extends IJRPaytmDataModel {

    @SerializedName("additionalInfo")
    private HashMap<String, Object> additionalInfo;

    @SerializedName(Item.KEY_CTA_BG_COLOR)
    private String bgColor;

    @SerializedName(Item.KEY_CTA_BORDER_COLOR)
    private String borderColor;

    @SerializedName("button_action")
    private String buttonAction;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("label")
    private String label;

    @SerializedName(Item.KEY_CTA_TEXT_COLOR)
    private String textColor;

    public ErrorCTAObject() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ErrorCTAObject copy$default(ErrorCTAObject errorCTAObject, String str, String str2, String str3, String str4, String str5, String str6, HashMap map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = errorCTAObject.textColor;
        }
        if ((i10 & 2) != 0) {
            str2 = errorCTAObject.bgColor;
        }
        if ((i10 & 4) != 0) {
            str3 = errorCTAObject.borderColor;
        }
        if ((i10 & 8) != 0) {
            str4 = errorCTAObject.deeplink;
        }
        if ((i10 & 16) != 0) {
            str5 = errorCTAObject.label;
        }
        if ((i10 & 32) != 0) {
            str6 = errorCTAObject.buttonAction;
        }
        if ((i10 & 64) != 0) {
            map = errorCTAObject.additionalInfo;
        }
        String str7 = str6;
        HashMap map2 = map;
        String str8 = str5;
        String str9 = str3;
        return errorCTAObject.copy(str, str2, str9, str4, str8, str7, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBorderColor() {
        return this.borderColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getButtonAction() {
        return this.buttonAction;
    }

    public final HashMap<String, Object> component7() {
        return this.additionalInfo;
    }

    public final ErrorCTAObject copy(String textColor, String bgColor, String borderColor, String deeplink, String label, String buttonAction, HashMap<String, Object> additionalInfo) {
        return new ErrorCTAObject(textColor, bgColor, borderColor, deeplink, label, buttonAction, additionalInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorCTAObject)) {
            return false;
        }
        ErrorCTAObject errorCTAObject = (ErrorCTAObject) other;
        return Intrinsics.areEqual(this.textColor, errorCTAObject.textColor) && Intrinsics.areEqual(this.bgColor, errorCTAObject.bgColor) && Intrinsics.areEqual(this.borderColor, errorCTAObject.borderColor) && Intrinsics.areEqual(this.deeplink, errorCTAObject.deeplink) && Intrinsics.areEqual(this.label, errorCTAObject.label) && Intrinsics.areEqual(this.buttonAction, errorCTAObject.buttonAction) && Intrinsics.areEqual(this.additionalInfo, errorCTAObject.additionalInfo);
    }

    public final HashMap<String, Object> getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final String getButtonAction() {
        return this.buttonAction;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        String str = this.textColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bgColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.borderColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deeplink;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.label;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.buttonAction;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        HashMap<String, Object> map = this.additionalInfo;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public final void setAdditionalInfo(HashMap<String, Object> map) {
        this.additionalInfo = map;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setBorderColor(String str) {
        this.borderColor = str;
    }

    public final void setButtonAction(String str) {
        this.buttonAction = str;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public String toString() {
        return "ErrorCTAObject(textColor=" + this.textColor + ", bgColor=" + this.bgColor + ", borderColor=" + this.borderColor + ", deeplink=" + this.deeplink + ", label=" + this.label + ", buttonAction=" + this.buttonAction + ", additionalInfo=" + this.additionalInfo + ")";
    }

    public /* synthetic */ ErrorCTAObject(String str, String str2, String str3, String str4, String str5, String str6, HashMap map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : map);
    }

    public ErrorCTAObject(String str, String str2, String str3, String str4, String str5, String str6, HashMap<String, Object> map) {
        this.textColor = str;
        this.bgColor = str2;
        this.borderColor = str3;
        this.deeplink = str4;
        this.label = str5;
        this.buttonAction = str6;
        this.additionalInfo = map;
    }
}
