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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/travel/train/model/trainticket/Station;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "key", "Lcom/travel/train/model/trainticket/Text;", "value", "<init>", "(Lcom/travel/train/model/trainticket/Text;Lcom/travel/train/model/trainticket/Text;)V", "getKey", "()Lcom/travel/train/model/trainticket/Text;", "setKey", "(Lcom/travel/train/model/trainticket/Text;)V", "getValue", "setValue", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Station extends IJRPaytmDataModel {

    @SerializedName("key")
    private Text key;

    @SerializedName("val")
    private Text value;

    public Station() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Station copy$default(Station station, Text text, Text text2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            text = station.key;
        }
        if ((i10 & 2) != 0) {
            text2 = station.value;
        }
        return station.copy(text, text2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Text getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Text getValue() {
        return this.value;
    }

    public final Station copy(Text key, Text value) {
        return new Station(key, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Station)) {
            return false;
        }
        Station station = (Station) other;
        return Intrinsics.areEqual(this.key, station.key) && Intrinsics.areEqual(this.value, station.value);
    }

    public final Text getKey() {
        return this.key;
    }

    public final Text getValue() {
        return this.value;
    }

    public int hashCode() {
        Text text = this.key;
        int iHashCode = (text == null ? 0 : text.hashCode()) * 31;
        Text text2 = this.value;
        return iHashCode + (text2 != null ? text2.hashCode() : 0);
    }

    public final void setKey(Text text) {
        this.key = text;
    }

    public final void setValue(Text text) {
        this.value = text;
    }

    public String toString() {
        return "Station(key=" + this.key + ", value=" + this.value + ")";
    }

    public /* synthetic */ Station(Text text, Text text2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : text, (i10 & 2) != 0 ? null : text2);
    }

    public Station(Text text, Text text2) {
        this.key = text;
        this.value = text2;
    }
}
