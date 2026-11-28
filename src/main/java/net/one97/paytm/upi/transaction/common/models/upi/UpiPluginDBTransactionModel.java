package net.one97.paytm.upi.transaction.common.models.upi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class UpiPluginDBTransactionModel extends SFMiYa implements Parcelable {
    public static final Parcelable.Creator<UpiPluginDBTransactionModel> CREATOR = new MY3jR();

    @SerializedName("bank_name")
    private String bank_name;

    @SerializedName("beneficiary_name")
    private String beneficiary_name;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("isSelected")
    private boolean isSelected;

    @SerializedName("isSelf")
    private boolean isSelf;

    @SerializedName("timestamp")
    private String timestamp;

    @SerializedName("txn_amount")
    private String txn_amount;

    @SerializedName("txn_mode")
    private String txn_mode;

    @SerializedName("txn_type")
    private String txn_type;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public UpiPluginDBTransactionModel[] newArray(int i10) {
            return new UpiPluginDBTransactionModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public UpiPluginDBTransactionModel createFromParcel(Parcel parcel) {
            return new UpiPluginDBTransactionModel(parcel);
        }
    }

    public UpiPluginDBTransactionModel() {
        this.isSelf = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBank_name() {
        return this.bank_name;
    }

    public String getBeneficiary_name() {
        return this.beneficiary_name;
    }

    public String getIfsc() {
        return this.ifsc;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public String getTxn_amount() {
        return this.txn_amount;
    }

    public String getTxn_mode() {
        return this.txn_mode;
    }

    public String getTxn_type() {
        return this.txn_type;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean isSelf() {
        return this.isSelf;
    }

    public void setBank_name(String str) {
        this.bank_name = str;
    }

    public void setBeneficiary_name(String str) {
        this.beneficiary_name = str;
    }

    public void setIfsc(String str) {
        this.ifsc = str;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public void setSelf(boolean z10) {
        this.isSelf = z10;
    }

    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    public void setTxn_amount(String str) {
        this.txn_amount = str;
    }

    public void setTxn_mode(String str) {
        this.txn_mode = str;
    }

    public void setTxn_type(String str) {
        this.txn_type = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.txn_type);
        parcel.writeString(this.txn_mode);
        parcel.writeString(this.beneficiary_name);
        parcel.writeString(this.bank_name);
        parcel.writeString(this.txn_amount);
        parcel.writeString(this.timestamp);
        parcel.writeString(this.ifsc);
        parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSelf ? (byte) 1 : (byte) 0);
    }

    public UpiPluginDBTransactionModel(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.isSelf = false;
        this.txn_type = str;
        this.txn_mode = str2;
        this.beneficiary_name = str3;
        this.bank_name = str4;
        this.txn_amount = str6;
        this.timestamp = str7;
        this.ifsc = str5;
    }

    public UpiPluginDBTransactionModel(Parcel parcel) {
        this.isSelf = false;
        this.txn_type = parcel.readString();
        this.txn_mode = parcel.readString();
        this.beneficiary_name = parcel.readString();
        this.bank_name = parcel.readString();
        this.txn_amount = parcel.readString();
        this.timestamp = parcel.readString();
        this.ifsc = parcel.readString();
        this.isSelected = parcel.readByte() != 0;
        this.isSelf = parcel.readByte() != 0;
        this.isSelf = parcel.readByte() != 0;
    }
}
