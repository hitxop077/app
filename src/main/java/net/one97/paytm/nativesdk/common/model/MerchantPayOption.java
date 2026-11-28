package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.SavedMandateBanksItem;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class MerchantPayOption extends BaseDataModel {

    @SerializedName("paymentModes")
    private ArrayList<PaymentModes> paymentModes;

    @SerializedName("savedInstruments")
    private ArrayList<SavedInstruments> savedInstruments;

    @SerializedName("savedMandateBanks")
    private List<SavedMandateBanksItem> savedMandateBanks;

    @SerializedName("upiProfile")
    @Expose
    private UpiProfile upiProfile;

    public ArrayList<PaymentModes> getPaymentModes() {
        return this.paymentModes;
    }

    public ArrayList<SavedInstruments> getSavedInstruments() {
        return this.savedInstruments;
    }

    public List<SavedMandateBanksItem> getSavedMandateBanks() {
        return this.savedMandateBanks;
    }

    public UpiProfile getUpiProfile() {
        return this.upiProfile;
    }

    public void setPaymentModes(ArrayList<PaymentModes> arrayList) {
        this.paymentModes = arrayList;
    }

    public void setSavedInstruments(ArrayList<SavedInstruments> arrayList) {
        this.savedInstruments = arrayList;
    }

    public void setSavedMandateBanks(List<SavedMandateBanksItem> list) {
        this.savedMandateBanks = list;
    }

    public void setUpiProfile(UpiProfile upiProfile) {
        this.upiProfile = upiProfile;
    }

    public String toString() {
        return "ClassPojo [savedInstruments = " + this.savedInstruments + ", paymentModes = " + this.paymentModes + "]";
    }
}
