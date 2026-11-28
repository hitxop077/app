package net.one97.paytm.nativesdk.emiSubvention.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankData implements Parcelable {
    public static final Parcelable.Creator<BankData> CREATOR = new Parcelable.Creator<BankData>() { // from class: net.one97.paytm.nativesdk.emiSubvention.models.BankData.1
        @Override // android.os.Parcelable.Creator
        public BankData createFromParcel(Parcel parcel) {
            return new BankData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public BankData[] newArray(int i10) {
            return new BankData[i10];
        }
    };
    private String bankCode;
    private String bankLogoUrl;
    private String bankName;
    private String bankNameRegional;
    private String bankNameToShow;
    private String cardType;
    private boolean isEnabled;
    private boolean isEndData;
    private boolean isLastData;
    private String label;
    private String title;
    private String type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBankCode() {
        return this.bankCode;
    }

    public String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public String getBankName() {
        return TextUtils.isEmpty(this.bankName) ? this.bankCode : this.bankName;
    }

    public String getBankNameRegional() {
        return TextUtils.isEmpty(this.bankNameRegional) ? this.bankName : this.bankNameRegional;
    }

    public String getBankNameToShow() {
        return TextUtils.isEmpty(this.bankNameToShow) ? getBankNameRegional() : this.bankNameToShow;
    }

    public String getCardType() {
        return this.cardType;
    }

    public String getLabel() {
        return this.label;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public boolean isEndData() {
        return this.isEndData;
    }

    public boolean isLastData() {
        return this.isLastData;
    }

    public BankData setBankCode(String str) {
        this.bankCode = str;
        return this;
    }

    public BankData setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
        return this;
    }

    public BankData setBankName(String str) {
        this.bankName = str;
        return this;
    }

    public void setBankNameRegional(String str) {
        this.bankNameRegional = str;
    }

    public BankData setBankNameToShow(String str) {
        this.bankNameToShow = str;
        return this;
    }

    public BankData setCardType(String str) {
        this.cardType = str;
        return this;
    }

    public BankData setEnabled(boolean z10) {
        this.isEnabled = z10;
        return this;
    }

    public void setIsEndData(boolean z10) {
        this.isEndData = z10;
    }

    public BankData setLabel(String str) {
        this.label = str;
        return this;
    }

    public BankData setLastData(boolean z10) {
        this.isLastData = z10;
        return this;
    }

    public BankData setTitle() {
        this.title = SDKConstants.SUBVENTION.equalsIgnoreCase(this.type) ? "Zero/Low Cost EMI" : "Standard EMI";
        return this;
    }

    public BankData setType(String str) {
        this.type = str;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.title);
        parcel.writeString(this.label);
        parcel.writeString(this.type);
        parcel.writeString(this.bankName);
        parcel.writeString(this.bankCode);
        parcel.writeString(this.bankNameRegional);
        parcel.writeString(this.bankLogoUrl);
        parcel.writeInt(this.isEnabled ? 1 : 0);
        parcel.writeInt(this.isLastData ? 1 : 0);
        parcel.writeString(this.cardType);
        parcel.writeString(this.bankNameToShow);
    }

    private BankData(Parcel parcel) {
        this.title = parcel.readString();
        this.label = parcel.readString();
        this.type = parcel.readString();
        this.bankName = parcel.readString();
        this.bankCode = parcel.readString();
        this.bankNameRegional = parcel.readString();
        this.bankLogoUrl = parcel.readString();
        this.isEnabled = parcel.readInt() == 1;
        this.isLastData = parcel.readInt() == 1;
        this.cardType = parcel.readString();
        this.bankNameToShow = parcel.readString();
    }

    public BankData() {
    }
}
