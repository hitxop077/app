package com.travel.train.model.trainticket;

import com.google.gson.JsonObject;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010=\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jv\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u0010BJ\u0013\u0010C\u001a\u00020\u00032\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020\u000bHÖ\u0001J\t\u0010G\u001a\u00020\rHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0016\"\u0004\b/\u0010\u0018R \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R \u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006H"}, d2 = {"Lcom/travel/train/model/trainticket/Body;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "pgReviewFlow", "", "timerBox", "Lcom/travel/train/model/trainticket/TimerBox;", "reviewCard", "Lcom/travel/train/model/trainticket/ReviewCard;", "cart", "Lcom/google/gson/JsonObject;", "grandTotalKey", "", "transactionId", "", "deferredCheckout", "cpPrompt", "Lcom/travel/train/model/trainticket/CPPrompt;", "pulseData", "Lcom/travel/train/model/trainticket/PulseData;", "<init>", "(ZLcom/travel/train/model/trainticket/TimerBox;Lcom/travel/train/model/trainticket/ReviewCard;Lcom/google/gson/JsonObject;Ljava/lang/Integer;Ljava/lang/String;ZLcom/travel/train/model/trainticket/CPPrompt;Lcom/travel/train/model/trainticket/PulseData;)V", "getPgReviewFlow", "()Z", "setPgReviewFlow", "(Z)V", "getTimerBox", "()Lcom/travel/train/model/trainticket/TimerBox;", "setTimerBox", "(Lcom/travel/train/model/trainticket/TimerBox;)V", "getReviewCard", "()Lcom/travel/train/model/trainticket/ReviewCard;", "setReviewCard", "(Lcom/travel/train/model/trainticket/ReviewCard;)V", "getCart", "()Lcom/google/gson/JsonObject;", "setCart", "(Lcom/google/gson/JsonObject;)V", "getGrandTotalKey", "()Ljava/lang/Integer;", "setGrandTotalKey", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTransactionId", "()Ljava/lang/String;", "setTransactionId", "(Ljava/lang/String;)V", "getDeferredCheckout", "setDeferredCheckout", "getCpPrompt", "()Lcom/travel/train/model/trainticket/CPPrompt;", "setCpPrompt", "(Lcom/travel/train/model/trainticket/CPPrompt;)V", "getPulseData", "()Lcom/travel/train/model/trainticket/PulseData;", "setPulseData", "(Lcom/travel/train/model/trainticket/PulseData;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ZLcom/travel/train/model/trainticket/TimerBox;Lcom/travel/train/model/trainticket/ReviewCard;Lcom/google/gson/JsonObject;Ljava/lang/Integer;Ljava/lang/String;ZLcom/travel/train/model/trainticket/CPPrompt;Lcom/travel/train/model/trainticket/PulseData;)Lcom/travel/train/model/trainticket/Body;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Body extends IJRPaytmDataModel {

    @SerializedName("cart")
    private JsonObject cart;

    @SerializedName("cp_prompt")
    private CPPrompt cpPrompt;

    @SerializedName("deferredCheckout")
    private boolean deferredCheckout;

    @SerializedName(SFMiYa.INTENT_TRAIN_ITINERARY_FARE_GRAND_TOTAL_KEY)
    private Integer grandTotalKey;

    @SerializedName("pg_review_flow")
    private boolean pgReviewFlow;

    @SerializedName("pulse_data")
    private PulseData pulseData;

    @SerializedName("review_card")
    private ReviewCard reviewCard;

    @SerializedName("timer_box")
    private TimerBox timerBox;

    @SerializedName("transaction_id")
    private String transactionId;

    public Body() {
        this(false, null, null, null, null, null, false, null, null, 511, null);
    }

    public static /* synthetic */ Body copy$default(Body body, boolean z10, TimerBox timerBox, ReviewCard reviewCard, JsonObject jsonObject, Integer num, String str, boolean z11, CPPrompt cPPrompt, PulseData pulseData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = body.pgReviewFlow;
        }
        if ((i10 & 2) != 0) {
            timerBox = body.timerBox;
        }
        if ((i10 & 4) != 0) {
            reviewCard = body.reviewCard;
        }
        if ((i10 & 8) != 0) {
            jsonObject = body.cart;
        }
        if ((i10 & 16) != 0) {
            num = body.grandTotalKey;
        }
        if ((i10 & 32) != 0) {
            str = body.transactionId;
        }
        if ((i10 & 64) != 0) {
            z11 = body.deferredCheckout;
        }
        if ((i10 & 128) != 0) {
            cPPrompt = body.cpPrompt;
        }
        if ((i10 & 256) != 0) {
            pulseData = body.pulseData;
        }
        CPPrompt cPPrompt2 = cPPrompt;
        PulseData pulseData2 = pulseData;
        String str2 = str;
        boolean z12 = z11;
        Integer num2 = num;
        ReviewCard reviewCard2 = reviewCard;
        return body.copy(z10, timerBox, reviewCard2, jsonObject, num2, str2, z12, cPPrompt2, pulseData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getPgReviewFlow() {
        return this.pgReviewFlow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TimerBox getTimerBox() {
        return this.timerBox;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReviewCard getReviewCard() {
        return this.reviewCard;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JsonObject getCart() {
        return this.cart;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getGrandTotalKey() {
        return this.grandTotalKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getDeferredCheckout() {
        return this.deferredCheckout;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CPPrompt getCpPrompt() {
        return this.cpPrompt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PulseData getPulseData() {
        return this.pulseData;
    }

    public final Body copy(boolean pgReviewFlow, TimerBox timerBox, ReviewCard reviewCard, JsonObject cart, Integer grandTotalKey, String transactionId, boolean deferredCheckout, CPPrompt cpPrompt, PulseData pulseData) {
        return new Body(pgReviewFlow, timerBox, reviewCard, cart, grandTotalKey, transactionId, deferredCheckout, cpPrompt, pulseData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Body)) {
            return false;
        }
        Body body = (Body) other;
        return this.pgReviewFlow == body.pgReviewFlow && Intrinsics.areEqual(this.timerBox, body.timerBox) && Intrinsics.areEqual(this.reviewCard, body.reviewCard) && Intrinsics.areEqual(this.cart, body.cart) && Intrinsics.areEqual(this.grandTotalKey, body.grandTotalKey) && Intrinsics.areEqual(this.transactionId, body.transactionId) && this.deferredCheckout == body.deferredCheckout && Intrinsics.areEqual(this.cpPrompt, body.cpPrompt) && Intrinsics.areEqual(this.pulseData, body.pulseData);
    }

    public final JsonObject getCart() {
        return this.cart;
    }

    public final CPPrompt getCpPrompt() {
        return this.cpPrompt;
    }

    public final boolean getDeferredCheckout() {
        return this.deferredCheckout;
    }

    public final Integer getGrandTotalKey() {
        return this.grandTotalKey;
    }

    public final boolean getPgReviewFlow() {
        return this.pgReviewFlow;
    }

    public final PulseData getPulseData() {
        return this.pulseData;
    }

    public final ReviewCard getReviewCard() {
        return this.reviewCard;
    }

    public final TimerBox getTimerBox() {
        return this.timerBox;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.pgReviewFlow) * 31;
        TimerBox timerBox = this.timerBox;
        int iHashCode2 = (iHashCode + (timerBox == null ? 0 : timerBox.hashCode())) * 31;
        ReviewCard reviewCard = this.reviewCard;
        int iHashCode3 = (iHashCode2 + (reviewCard == null ? 0 : reviewCard.hashCode())) * 31;
        JsonObject jsonObject = this.cart;
        int iHashCode4 = (iHashCode3 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        Integer num = this.grandTotalKey;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.transactionId;
        int iHashCode6 = (((iHashCode5 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.deferredCheckout)) * 31;
        CPPrompt cPPrompt = this.cpPrompt;
        int iHashCode7 = (iHashCode6 + (cPPrompt == null ? 0 : cPPrompt.hashCode())) * 31;
        PulseData pulseData = this.pulseData;
        return iHashCode7 + (pulseData != null ? pulseData.hashCode() : 0);
    }

    public final void setCart(JsonObject jsonObject) {
        this.cart = jsonObject;
    }

    public final void setCpPrompt(CPPrompt cPPrompt) {
        this.cpPrompt = cPPrompt;
    }

    public final void setDeferredCheckout(boolean z10) {
        this.deferredCheckout = z10;
    }

    public final void setGrandTotalKey(Integer num) {
        this.grandTotalKey = num;
    }

    public final void setPgReviewFlow(boolean z10) {
        this.pgReviewFlow = z10;
    }

    public final void setPulseData(PulseData pulseData) {
        this.pulseData = pulseData;
    }

    public final void setReviewCard(ReviewCard reviewCard) {
        this.reviewCard = reviewCard;
    }

    public final void setTimerBox(TimerBox timerBox) {
        this.timerBox = timerBox;
    }

    public final void setTransactionId(String str) {
        this.transactionId = str;
    }

    public String toString() {
        return "Body(pgReviewFlow=" + this.pgReviewFlow + ", timerBox=" + this.timerBox + ", reviewCard=" + this.reviewCard + ", cart=" + this.cart + ", grandTotalKey=" + this.grandTotalKey + ", transactionId=" + this.transactionId + ", deferredCheckout=" + this.deferredCheckout + ", cpPrompt=" + this.cpPrompt + ", pulseData=" + this.pulseData + ")";
    }

    public /* synthetic */ Body(boolean z10, TimerBox timerBox, ReviewCard reviewCard, JsonObject jsonObject, Integer num, String str, boolean z11, CPPrompt cPPrompt, PulseData pulseData, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : timerBox, (i10 & 4) != 0 ? null : reviewCard, (i10 & 8) != 0 ? null : jsonObject, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? false : z11, (i10 & 128) != 0 ? null : cPPrompt, (i10 & 256) != 0 ? null : pulseData);
    }

    public Body(boolean z10, TimerBox timerBox, ReviewCard reviewCard, JsonObject jsonObject, Integer num, String str, boolean z11, CPPrompt cPPrompt, PulseData pulseData) {
        this.pgReviewFlow = z10;
        this.timerBox = timerBox;
        this.reviewCard = reviewCard;
        this.cart = jsonObject;
        this.grandTotalKey = num;
        this.transactionId = str;
        this.deferredCheckout = z11;
        this.cpPrompt = cPPrompt;
        this.pulseData = pulseData;
    }
}
