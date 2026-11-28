package p340l2;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class MY3jR implements IJRDataModel {

    @SerializedName("amount")
    @Expose
    private String amount;

    @SerializedName("chatAccount")
    @Expose
    private String chatAccount;

    @SerializedName("status")
    @Expose
    private Integer status;

    public MY3jR(String str, String str2, Integer num) {
        this.chatAccount = str;
        this.amount = str2;
        this.status = num;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getChatAccount() {
        return this.chatAccount;
    }

    public Integer getStatus() {
        return this.status;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setChatAccount(String str) {
        this.chatAccount = str;
    }

    public void setStatus(Integer num) {
        this.status = num;
    }
}
