package com.travel.train.model.irctc.response;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006 "}, d2 = {"Lcom/travel/train/model/irctc/response/CJRIrctcBackOptions;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "title", "", "callbackUrl", "eventLabel", "isFromBottomSheet", "", "optionType", SDKConstants.ICON_URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getCallbackUrl", "getEventLabel", "()Z", "getOptionType", "getIconUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CJRIrctcBackOptions extends IJRPaytmDataModel {

    @SerializedName("callback_url")
    private final String callbackUrl;

    @SerializedName("event_label")
    private final String eventLabel;

    @SerializedName("icon_url")
    private final String iconUrl;

    @SerializedName("from_bottom_sheet")
    private final boolean isFromBottomSheet;

    @SerializedName("option_type")
    private final String optionType;

    @SerializedName("title")
    private final String title;

    public CJRIrctcBackOptions() {
        this(null, null, null, false, null, null, 63, null);
    }

    public static /* synthetic */ CJRIrctcBackOptions copy$default(CJRIrctcBackOptions cJRIrctcBackOptions, String str, String str2, String str3, boolean z10, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRIrctcBackOptions.title;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRIrctcBackOptions.callbackUrl;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRIrctcBackOptions.eventLabel;
        }
        if ((i10 & 8) != 0) {
            z10 = cJRIrctcBackOptions.isFromBottomSheet;
        }
        if ((i10 & 16) != 0) {
            str4 = cJRIrctcBackOptions.optionType;
        }
        if ((i10 & 32) != 0) {
            str5 = cJRIrctcBackOptions.iconUrl;
        }
        String str6 = str4;
        String str7 = str5;
        return cJRIrctcBackOptions.copy(str, str2, str3, z10, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEventLabel() {
        return this.eventLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsFromBottomSheet() {
        return this.isFromBottomSheet;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOptionType() {
        return this.optionType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final CJRIrctcBackOptions copy(String title, String callbackUrl, String eventLabel, boolean isFromBottomSheet, String optionType, String iconUrl) {
        return new CJRIrctcBackOptions(title, callbackUrl, eventLabel, isFromBottomSheet, optionType, iconUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRIrctcBackOptions)) {
            return false;
        }
        CJRIrctcBackOptions cJRIrctcBackOptions = (CJRIrctcBackOptions) other;
        return Intrinsics.areEqual(this.title, cJRIrctcBackOptions.title) && Intrinsics.areEqual(this.callbackUrl, cJRIrctcBackOptions.callbackUrl) && Intrinsics.areEqual(this.eventLabel, cJRIrctcBackOptions.eventLabel) && this.isFromBottomSheet == cJRIrctcBackOptions.isFromBottomSheet && Intrinsics.areEqual(this.optionType, cJRIrctcBackOptions.optionType) && Intrinsics.areEqual(this.iconUrl, cJRIrctcBackOptions.iconUrl);
    }

    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    public final String getEventLabel() {
        return this.eventLabel;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getOptionType() {
        return this.optionType;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.callbackUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eventLabel;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.isFromBottomSheet)) * 31;
        String str4 = this.optionType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.iconUrl;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isFromBottomSheet() {
        return this.isFromBottomSheet;
    }

    public String toString() {
        return "CJRIrctcBackOptions(title=" + this.title + ", callbackUrl=" + this.callbackUrl + ", eventLabel=" + this.eventLabel + ", isFromBottomSheet=" + this.isFromBottomSheet + ", optionType=" + this.optionType + ", iconUrl=" + this.iconUrl + ")";
    }

    public /* synthetic */ CJRIrctcBackOptions(String str, String str2, String str3, boolean z10, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5);
    }

    public CJRIrctcBackOptions(String str, String str2, String str3, boolean z10, String str4, String str5) {
        this.title = str;
        this.callbackUrl = str2;
        this.eventLabel = str3;
        this.isFromBottomSheet = z10;
        this.optionType = str4;
        this.iconUrl = str5;
    }
}
