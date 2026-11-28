package com.travel.train.model.trainticket;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u001d\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003JW\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR2\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00061"}, d2 = {"Lcom/travel/train/model/trainticket/ViewDetails;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "text", "", "textHolder", "Lcom/travel/train/model/trainticket/TextHolder;", SFMiYa.KEY_BUS_SEARCH_SORT_BY_FARE, "Lcom/google/gson/JsonObject;", "fareDetails", "Ljava/util/ArrayList;", "Lcom/travel/train/model/trainticket/CJRTrainFareDetail;", "Lkotlin/collections/ArrayList;", "travellerDetails", "Lcom/travel/train/model/trainticket/TravellerDetails;", "<init>", "(Ljava/lang/String;Lcom/travel/train/model/trainticket/TextHolder;Lcom/google/gson/JsonObject;Ljava/util/ArrayList;Lcom/travel/train/model/trainticket/TravellerDetails;)V", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "getTextHolder", "()Lcom/travel/train/model/trainticket/TextHolder;", "setTextHolder", "(Lcom/travel/train/model/trainticket/TextHolder;)V", "getFare", "()Lcom/google/gson/JsonObject;", "setFare", "(Lcom/google/gson/JsonObject;)V", "getFareDetails", "()Ljava/util/ArrayList;", "setFareDetails", "(Ljava/util/ArrayList;)V", "getTravellerDetails", "()Lcom/travel/train/model/trainticket/TravellerDetails;", "setTravellerDetails", "(Lcom/travel/train/model/trainticket/TravellerDetails;)V", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ViewDetails extends IJRPaytmDataModel {

    @SerializedName(SFMiYa.KEY_BUS_SEARCH_SORT_BY_FARE)
    private JsonObject fare;

    @SerializedName("fare_details")
    private ArrayList<CJRTrainFareDetail> fareDetails;

    @SerializedName("text")
    private String text;

    @SerializedName("text_holder")
    private TextHolder textHolder;

    @SerializedName("traveller_details")
    private TravellerDetails travellerDetails;

    public ViewDetails() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ViewDetails copy$default(ViewDetails viewDetails, String str, TextHolder textHolder, JsonObject jsonObject, ArrayList arrayList, TravellerDetails travellerDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = viewDetails.text;
        }
        if ((i10 & 2) != 0) {
            textHolder = viewDetails.textHolder;
        }
        if ((i10 & 4) != 0) {
            jsonObject = viewDetails.fare;
        }
        if ((i10 & 8) != 0) {
            arrayList = viewDetails.fareDetails;
        }
        if ((i10 & 16) != 0) {
            travellerDetails = viewDetails.travellerDetails;
        }
        TravellerDetails travellerDetails2 = travellerDetails;
        JsonObject jsonObject2 = jsonObject;
        return viewDetails.copy(str, textHolder, jsonObject2, arrayList, travellerDetails2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextHolder getTextHolder() {
        return this.textHolder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getFare() {
        return this.fare;
    }

    public final ArrayList<CJRTrainFareDetail> component4() {
        return this.fareDetails;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TravellerDetails getTravellerDetails() {
        return this.travellerDetails;
    }

    public final ViewDetails copy(String text, TextHolder textHolder, JsonObject fare, ArrayList<CJRTrainFareDetail> fareDetails, TravellerDetails travellerDetails) {
        return new ViewDetails(text, textHolder, fare, fareDetails, travellerDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewDetails)) {
            return false;
        }
        ViewDetails viewDetails = (ViewDetails) other;
        return Intrinsics.areEqual(this.text, viewDetails.text) && Intrinsics.areEqual(this.textHolder, viewDetails.textHolder) && Intrinsics.areEqual(this.fare, viewDetails.fare) && Intrinsics.areEqual(this.fareDetails, viewDetails.fareDetails) && Intrinsics.areEqual(this.travellerDetails, viewDetails.travellerDetails);
    }

    public final JsonObject getFare() {
        return this.fare;
    }

    public final ArrayList<CJRTrainFareDetail> getFareDetails() {
        return this.fareDetails;
    }

    public final String getText() {
        return this.text;
    }

    public final TextHolder getTextHolder() {
        return this.textHolder;
    }

    public final TravellerDetails getTravellerDetails() {
        return this.travellerDetails;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextHolder textHolder = this.textHolder;
        int iHashCode2 = (iHashCode + (textHolder == null ? 0 : textHolder.hashCode())) * 31;
        JsonObject jsonObject = this.fare;
        int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        ArrayList<CJRTrainFareDetail> arrayList = this.fareDetails;
        int iHashCode4 = (iHashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        TravellerDetails travellerDetails = this.travellerDetails;
        return iHashCode4 + (travellerDetails != null ? travellerDetails.hashCode() : 0);
    }

    public final void setFare(JsonObject jsonObject) {
        this.fare = jsonObject;
    }

    public final void setFareDetails(ArrayList<CJRTrainFareDetail> arrayList) {
        this.fareDetails = arrayList;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextHolder(TextHolder textHolder) {
        this.textHolder = textHolder;
    }

    public final void setTravellerDetails(TravellerDetails travellerDetails) {
        this.travellerDetails = travellerDetails;
    }

    public String toString() {
        return "ViewDetails(text=" + this.text + ", textHolder=" + this.textHolder + ", fare=" + this.fare + ", fareDetails=" + this.fareDetails + ", travellerDetails=" + this.travellerDetails + ")";
    }

    public /* synthetic */ ViewDetails(String str, TextHolder textHolder, JsonObject jsonObject, ArrayList arrayList, TravellerDetails travellerDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : textHolder, (i10 & 4) != 0 ? null : jsonObject, (i10 & 8) != 0 ? null : arrayList, (i10 & 16) != 0 ? null : travellerDetails);
    }

    public ViewDetails(String str, TextHolder textHolder, JsonObject jsonObject, ArrayList<CJRTrainFareDetail> arrayList, TravellerDetails travellerDetails) {
        this.text = str;
        this.textHolder = textHolder;
        this.fare = jsonObject;
        this.fareDetails = arrayList;
        this.travellerDetails = travellerDetails;
    }
}
