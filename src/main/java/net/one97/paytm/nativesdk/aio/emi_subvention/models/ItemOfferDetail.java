package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ItemOfferDetail implements Parcelable {
    public static final Parcelable.Creator<ItemOfferDetail> CREATOR = new Parcelable.Creator<ItemOfferDetail>() { // from class: net.one97.paytm.nativesdk.aio.emi_subvention.models.ItemOfferDetail.1
        @Override // android.os.Parcelable.Creator
        public ItemOfferDetail createFromParcel(Parcel parcel) {
            return new ItemOfferDetail(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ItemOfferDetail[] newArray(int i10) {
            return new ItemOfferDetail[i10];
        }
    };

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @Expose
    private String f3964id;

    @SerializedName(SDKConstants.OFFER_ID)
    @Expose
    private String offerId;

    public ItemOfferDetail(String str, String str2) {
        this.f3964id = str;
        this.offerId = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.f3964id;
    }

    public String getOfferId() {
        return this.offerId;
    }

    public void setId(String str) {
        this.f3964id = str;
    }

    public void setOfferId(String str) {
        this.offerId = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f3964id);
        parcel.writeString(this.offerId);
    }

    public ItemOfferDetail(Parcel parcel) {
        this.f3964id = parcel.readString();
        this.offerId = parcel.readString();
    }
}
