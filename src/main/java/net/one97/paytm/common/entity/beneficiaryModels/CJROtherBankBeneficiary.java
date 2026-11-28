package net.one97.paytm.common.entity.beneficiaryModels;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROtherBankBeneficiary implements IJRDataModel {

    @SerializedName("accounts")
    private ArrayList<CJROtherBankAccounts> accounts;

    public ArrayList<CJROtherBankAccounts> getAccounts() {
        return this.accounts;
    }

    public void setAccounts(ArrayList<CJROtherBankAccounts> arrayList) {
        this.accounts = arrayList;
    }
}
