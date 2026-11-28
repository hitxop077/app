package com.travel.train.model.trainticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003J]\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\fHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006:"}, d2 = {"Lcom/travel/train/model/trainticket/ReviewCard;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "source", "Lcom/travel/train/model/trainticket/Station;", "destination", "trainDetail", "Lcom/travel/train/model/trainticket/TrainDetail;", "availabilityUpdated", "Lcom/travel/train/model/trainticket/AvailabilityUpdated;", "ticketInfo", "Lcom/travel/train/model/trainticket/TicketInfo;", "ctaText", "", SDKConstants.CTA_ID_VIEW_DETAILS, "Lcom/travel/train/model/trainticket/ViewDetails;", "<init>", "(Lcom/travel/train/model/trainticket/Station;Lcom/travel/train/model/trainticket/Station;Lcom/travel/train/model/trainticket/TrainDetail;Lcom/travel/train/model/trainticket/AvailabilityUpdated;Lcom/travel/train/model/trainticket/TicketInfo;Ljava/lang/String;Lcom/travel/train/model/trainticket/ViewDetails;)V", "getSource", "()Lcom/travel/train/model/trainticket/Station;", "setSource", "(Lcom/travel/train/model/trainticket/Station;)V", "getDestination", "setDestination", "getTrainDetail", "()Lcom/travel/train/model/trainticket/TrainDetail;", "setTrainDetail", "(Lcom/travel/train/model/trainticket/TrainDetail;)V", "getAvailabilityUpdated", "()Lcom/travel/train/model/trainticket/AvailabilityUpdated;", "setAvailabilityUpdated", "(Lcom/travel/train/model/trainticket/AvailabilityUpdated;)V", "getTicketInfo", "()Lcom/travel/train/model/trainticket/TicketInfo;", "setTicketInfo", "(Lcom/travel/train/model/trainticket/TicketInfo;)V", "getCtaText", "()Ljava/lang/String;", "setCtaText", "(Ljava/lang/String;)V", "getViewDetails", "()Lcom/travel/train/model/trainticket/ViewDetails;", "setViewDetails", "(Lcom/travel/train/model/trainticket/ViewDetails;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReviewCard extends IJRPaytmDataModel {

    @SerializedName("availability_updated")
    private AvailabilityUpdated availabilityUpdated;

    @SerializedName("cta_text")
    private String ctaText;

    @SerializedName("destination")
    private Station destination;

    @SerializedName("source")
    private Station source;

    @SerializedName("ticket_info")
    private TicketInfo ticketInfo;

    @SerializedName(SFMiYa.TRAIN_DETAIL)
    private TrainDetail trainDetail;

    @SerializedName("view_details")
    private ViewDetails viewDetails;

    public ReviewCard() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ ReviewCard copy$default(ReviewCard reviewCard, Station station, Station station2, TrainDetail trainDetail, AvailabilityUpdated availabilityUpdated, TicketInfo ticketInfo, String str, ViewDetails viewDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            station = reviewCard.source;
        }
        if ((i10 & 2) != 0) {
            station2 = reviewCard.destination;
        }
        if ((i10 & 4) != 0) {
            trainDetail = reviewCard.trainDetail;
        }
        if ((i10 & 8) != 0) {
            availabilityUpdated = reviewCard.availabilityUpdated;
        }
        if ((i10 & 16) != 0) {
            ticketInfo = reviewCard.ticketInfo;
        }
        if ((i10 & 32) != 0) {
            str = reviewCard.ctaText;
        }
        if ((i10 & 64) != 0) {
            viewDetails = reviewCard.viewDetails;
        }
        String str2 = str;
        ViewDetails viewDetails2 = viewDetails;
        TicketInfo ticketInfo2 = ticketInfo;
        TrainDetail trainDetail2 = trainDetail;
        return reviewCard.copy(station, station2, trainDetail2, availabilityUpdated, ticketInfo2, str2, viewDetails2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Station getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Station getDestination() {
        return this.destination;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TrainDetail getTrainDetail() {
        return this.trainDetail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AvailabilityUpdated getAvailabilityUpdated() {
        return this.availabilityUpdated;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TicketInfo getTicketInfo() {
        return this.ticketInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ViewDetails getViewDetails() {
        return this.viewDetails;
    }

    public final ReviewCard copy(Station source, Station destination, TrainDetail trainDetail, AvailabilityUpdated availabilityUpdated, TicketInfo ticketInfo, String ctaText, ViewDetails viewDetails) {
        return new ReviewCard(source, destination, trainDetail, availabilityUpdated, ticketInfo, ctaText, viewDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewCard)) {
            return false;
        }
        ReviewCard reviewCard = (ReviewCard) other;
        return Intrinsics.areEqual(this.source, reviewCard.source) && Intrinsics.areEqual(this.destination, reviewCard.destination) && Intrinsics.areEqual(this.trainDetail, reviewCard.trainDetail) && Intrinsics.areEqual(this.availabilityUpdated, reviewCard.availabilityUpdated) && Intrinsics.areEqual(this.ticketInfo, reviewCard.ticketInfo) && Intrinsics.areEqual(this.ctaText, reviewCard.ctaText) && Intrinsics.areEqual(this.viewDetails, reviewCard.viewDetails);
    }

    public final AvailabilityUpdated getAvailabilityUpdated() {
        return this.availabilityUpdated;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final Station getDestination() {
        return this.destination;
    }

    public final Station getSource() {
        return this.source;
    }

    public final TicketInfo getTicketInfo() {
        return this.ticketInfo;
    }

    public final TrainDetail getTrainDetail() {
        return this.trainDetail;
    }

    public final ViewDetails getViewDetails() {
        return this.viewDetails;
    }

    public int hashCode() {
        Station station = this.source;
        int iHashCode = (station == null ? 0 : station.hashCode()) * 31;
        Station station2 = this.destination;
        int iHashCode2 = (iHashCode + (station2 == null ? 0 : station2.hashCode())) * 31;
        TrainDetail trainDetail = this.trainDetail;
        int iHashCode3 = (iHashCode2 + (trainDetail == null ? 0 : trainDetail.hashCode())) * 31;
        AvailabilityUpdated availabilityUpdated = this.availabilityUpdated;
        int iHashCode4 = (iHashCode3 + (availabilityUpdated == null ? 0 : availabilityUpdated.hashCode())) * 31;
        TicketInfo ticketInfo = this.ticketInfo;
        int iHashCode5 = (iHashCode4 + (ticketInfo == null ? 0 : ticketInfo.hashCode())) * 31;
        String str = this.ctaText;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        ViewDetails viewDetails = this.viewDetails;
        return iHashCode6 + (viewDetails != null ? viewDetails.hashCode() : 0);
    }

    public final void setAvailabilityUpdated(AvailabilityUpdated availabilityUpdated) {
        this.availabilityUpdated = availabilityUpdated;
    }

    public final void setCtaText(String str) {
        this.ctaText = str;
    }

    public final void setDestination(Station station) {
        this.destination = station;
    }

    public final void setSource(Station station) {
        this.source = station;
    }

    public final void setTicketInfo(TicketInfo ticketInfo) {
        this.ticketInfo = ticketInfo;
    }

    public final void setTrainDetail(TrainDetail trainDetail) {
        this.trainDetail = trainDetail;
    }

    public final void setViewDetails(ViewDetails viewDetails) {
        this.viewDetails = viewDetails;
    }

    public String toString() {
        return "ReviewCard(source=" + this.source + ", destination=" + this.destination + ", trainDetail=" + this.trainDetail + ", availabilityUpdated=" + this.availabilityUpdated + ", ticketInfo=" + this.ticketInfo + ", ctaText=" + this.ctaText + ", viewDetails=" + this.viewDetails + ")";
    }

    public /* synthetic */ ReviewCard(Station station, Station station2, TrainDetail trainDetail, AvailabilityUpdated availabilityUpdated, TicketInfo ticketInfo, String str, ViewDetails viewDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : station, (i10 & 2) != 0 ? null : station2, (i10 & 4) != 0 ? null : trainDetail, (i10 & 8) != 0 ? null : availabilityUpdated, (i10 & 16) != 0 ? null : ticketInfo, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : viewDetails);
    }

    public ReviewCard(Station station, Station station2, TrainDetail trainDetail, AvailabilityUpdated availabilityUpdated, TicketInfo ticketInfo, String str, ViewDetails viewDetails) {
        this.source = station;
        this.destination = station2;
        this.trainDetail = trainDetail;
        this.availabilityUpdated = availabilityUpdated;
        this.ticketInfo = ticketInfo;
        this.ctaText = str;
        this.viewDetails = viewDetails;
    }
}
