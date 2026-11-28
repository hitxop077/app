package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RequestInfo implements Parcelable {
    public static final Parcelable.Creator<RequestInfo> CREATOR = new Parcelable.Creator<RequestInfo>() { // from class: ai.protectt.app.security.api.shouldnotobfuscated.dto.RequestInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RequestInfo createFromParcel(Parcel parcel) {
            return new RequestInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RequestInfo[] newArray(int i10) {
            return new RequestInfo[i10];
        }
    };

    @SerializedName("pspId")
    @Expose
    public String pspId;

    @SerializedName("pspRefNo")
    @Expose
    public String pspRefNo;
    public String pspRespRefNo;

    public RequestInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.pspId);
        parcel.writeString(this.pspRefNo);
        parcel.writeString(this.pspRespRefNo);
    }

    public RequestInfo(Parcel parcel) {
        this.pspId = parcel.readString();
        this.pspRefNo = parcel.readString();
        this.pspRespRefNo = parcel.readString();
    }
}
