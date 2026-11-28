package net.one97.paytm.pluginupi.common.model;

import Mj.UpiCredsAllowed;
import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class GMtmhHQ extends SFMiYa {

    @SerializedName("accountNum")
    private String accountNum;

    @SerializedName("bankCredsAllowed")
    private List<UpiCredsAllowed> bankCredsAllowed;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("isMpinSet")
    private boolean isMpinSet;

    @SerializedName("isPrimaryVpa")
    private boolean isPrimaryVpa;

    @SerializedName("vpa")
    private String vpa;

    public String getAccountNum() {
        return this.accountNum;
    }

    public List<UpiCredsAllowed> getBankCredsAllowed() {
        return this.bankCredsAllowed;
    }

    public String getBankName() {
        return this.bankName;
    }

    public String getVpa() {
        return this.vpa;
    }

    public boolean isMpinSet() {
        return this.isMpinSet;
    }

    public boolean isPrimaryVpa() {
        return this.isPrimaryVpa;
    }

    public void setAccountNum(String str) {
        this.accountNum = str;
    }

    public void setBankCredsAllowed(List<UpiCredsAllowed> list) {
        this.bankCredsAllowed = list;
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public void setIsMpinSet(boolean z10) {
        this.isMpinSet = z10;
    }

    public void setPrimaryVpa(boolean z10) {
        this.isPrimaryVpa = z10;
    }

    public void setVpa(String str) {
        this.vpa = str;
    }
}
