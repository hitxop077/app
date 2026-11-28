package net.one97.paytm.bank.bankutil;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ValidatePasscode extends IJRPaytmDataModel implements Parcelable {
    public static final Parcelable.Creator<ValidatePasscode> CREATOR = new MY3jR();

    @SerializedName("message")
    private String mMessage;

    @SerializedName("response_code")
    private int mResponseCode;

    @SerializedName("status")
    private String mStatus;

    @SerializedName("request_id")
    private String requestId;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ValidatePasscode[] newArray(int i10) {
            return new ValidatePasscode[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ValidatePasscode createFromParcel(Parcel parcel) {
            return new ValidatePasscode(parcel);
        }
    }

    public ValidatePasscode() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public int getResponseCode() {
        return this.mResponseCode;
    }

    public String getStatus() {
        return this.mStatus;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.mStatus);
        parcel.writeInt(this.mResponseCode);
        parcel.writeString(this.mMessage);
        parcel.writeString(this.requestId);
    }

    public ValidatePasscode(Parcel parcel) {
        this.mStatus = parcel.readString();
        this.mResponseCode = parcel.readInt();
        this.mMessage = parcel.readString();
        this.requestId = parcel.readString();
    }
}
