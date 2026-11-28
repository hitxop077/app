package net.one97.paytm.nativesdk.instruments.upipush.pojo;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.List;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankAccount extends BaseDataModel {

    @SerializedName("accRefNumber")
    @Expose
    private String accRefNumber;

    @SerializedName("account")
    @Expose
    private String account;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    @Expose
    private String accountType;

    @SerializedName("bank")
    @Expose
    private String bank;

    @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
    @Expose
    private List<CredsAllowed__> credsAllowed = null;

    @SerializedName("ifsc")
    @Expose
    private String ifsc;

    @SerializedName("mbeba")
    @Expose
    private String mbeba;

    @SerializedName("name")
    @Expose
    private String name;

    public String getAccRefNumber() {
        return this.accRefNumber;
    }

    public String getAccount() {
        return this.account;
    }

    public String getAccountType() {
        return this.accountType;
    }

    public String getBank() {
        return this.bank;
    }

    public List<CredsAllowed__> getCredsAllowed() {
        return this.credsAllowed;
    }

    public String getIfsc() {
        return this.ifsc;
    }

    public String getMbeba() {
        return this.mbeba;
    }

    public String getName() {
        return this.name;
    }

    public void setAccRefNumber(String str) {
        this.accRefNumber = str;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setAccountType(String str) {
        this.accountType = str;
    }

    public void setBank(String str) {
        this.bank = str;
    }

    public void setCredsAllowed(List<CredsAllowed__> list) {
        this.credsAllowed = list;
    }

    public void setIfsc(String str) {
        this.ifsc = str;
    }

    public void setMbeba(String str) {
        this.mbeba = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
