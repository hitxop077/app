package com.aa.beans;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class EventResponse implements Parcelable {
    public static final Parcelable.Creator<EventResponse> CREATOR = new Parcelable.Creator<EventResponse>() { // from class: com.aa.beans.EventResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EventResponse createFromParcel(Parcel parcel) {
            return new EventResponse(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EventResponse[] newArray(int i10) {
            return new EventResponse[i10];
        }
    };

    @SerializedName("code")
    String code;

    @SerializedName("timestamp")
    String timestamp;

    @SerializedName("type")
    String type;

    public EventResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCode() {
        return this.code;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public String getType() {
        return this.type;
    }

    public void readFromParcel(Parcel parcel) {
        this.type = parcel.readString();
        this.code = parcel.readString();
        this.timestamp = parcel.readString();
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "EventRes{type:'" + this.type + "', code:'" + this.code + "', timestamp:'" + this.timestamp + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.type);
        parcel.writeString(this.code);
        parcel.writeString(this.timestamp);
    }

    public EventResponse(Parcel parcel) {
        this.type = parcel.readString();
        this.code = parcel.readString();
        this.timestamp = parcel.readString();
    }
}
