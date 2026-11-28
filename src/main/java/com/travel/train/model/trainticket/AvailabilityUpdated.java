package com.travel.train.model.trainticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/travel/train/model/trainticket/AvailabilityUpdated;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "availableFlag", "", "backgroundHexcode", "textHexcode", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvailableFlag", "()Ljava/lang/String;", "setAvailableFlag", "(Ljava/lang/String;)V", "getBackgroundHexcode", "setBackgroundHexcode", "getTextHexcode", "setTextHexcode", "getText", "setText", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AvailabilityUpdated extends IJRPaytmDataModel {

    @SerializedName("available_flag")
    private String availableFlag;

    @SerializedName("background_hexcode")
    private String backgroundHexcode;

    @SerializedName("text")
    private String text;

    @SerializedName("text_hexcode")
    private String textHexcode;

    public AvailabilityUpdated() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ AvailabilityUpdated copy$default(AvailabilityUpdated availabilityUpdated, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = availabilityUpdated.availableFlag;
        }
        if ((i10 & 2) != 0) {
            str2 = availabilityUpdated.backgroundHexcode;
        }
        if ((i10 & 4) != 0) {
            str3 = availabilityUpdated.textHexcode;
        }
        if ((i10 & 8) != 0) {
            str4 = availabilityUpdated.text;
        }
        return availabilityUpdated.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAvailableFlag() {
        return this.availableFlag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundHexcode() {
        return this.backgroundHexcode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextHexcode() {
        return this.textHexcode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final AvailabilityUpdated copy(String availableFlag, String backgroundHexcode, String textHexcode, String text) {
        return new AvailabilityUpdated(availableFlag, backgroundHexcode, textHexcode, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityUpdated)) {
            return false;
        }
        AvailabilityUpdated availabilityUpdated = (AvailabilityUpdated) other;
        return Intrinsics.areEqual(this.availableFlag, availabilityUpdated.availableFlag) && Intrinsics.areEqual(this.backgroundHexcode, availabilityUpdated.backgroundHexcode) && Intrinsics.areEqual(this.textHexcode, availabilityUpdated.textHexcode) && Intrinsics.areEqual(this.text, availabilityUpdated.text);
    }

    public final String getAvailableFlag() {
        return this.availableFlag;
    }

    public final String getBackgroundHexcode() {
        return this.backgroundHexcode;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextHexcode() {
        return this.textHexcode;
    }

    public int hashCode() {
        String str = this.availableFlag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundHexcode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textHexcode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.text;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setAvailableFlag(String str) {
        this.availableFlag = str;
    }

    public final void setBackgroundHexcode(String str) {
        this.backgroundHexcode = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextHexcode(String str) {
        this.textHexcode = str;
    }

    public String toString() {
        return "AvailabilityUpdated(availableFlag=" + this.availableFlag + ", backgroundHexcode=" + this.backgroundHexcode + ", textHexcode=" + this.textHexcode + ", text=" + this.text + ")";
    }

    public /* synthetic */ AvailabilityUpdated(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    public AvailabilityUpdated(String str, String str2, String str3, String str4) {
        this.availableFlag = str;
        this.backgroundHexcode = str2;
        this.textHexcode = str3;
        this.text = str4;
    }
}
