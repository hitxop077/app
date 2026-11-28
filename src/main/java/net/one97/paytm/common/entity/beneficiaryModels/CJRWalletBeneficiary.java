package net.one97.paytm.common.entity.beneficiaryModels;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRWalletBeneficiary implements IJRDataModel {

    @SerializedName("accounts")
    private ArrayList<CJRWalletAccounts> accounts;

    public ArrayList<CJRWalletAccounts> getAccounts() {
        return this.accounts;
    }

    public void setAccounts(ArrayList<CJRWalletAccounts> arrayList) {
        this.accounts = arrayList;
    }
}
