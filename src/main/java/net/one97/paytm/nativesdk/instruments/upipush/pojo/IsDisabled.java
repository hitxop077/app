package net.one97.paytm.nativesdk.instruments.upipush.pojo;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class IsDisabled implements Serializable {
    private boolean merchantAccept;
    private String msg;
    private boolean status;
    private boolean userAccountExist;

    public boolean getMerchantAccept() {
        return this.merchantAccept;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean getStatus() {
        return this.status;
    }

    public boolean getUserAccountExist() {
        return this.userAccountExist;
    }

    public void setMerchantAccept(boolean z10) {
        this.merchantAccept = z10;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setStatus(boolean z10) {
        this.status = z10;
    }

    public void setUserAccountExist(boolean z10) {
        this.userAccountExist = z10;
    }

    public String toString() {
        return "ClassPojo [merchantAccept = " + this.merchantAccept + ", status = " + this.status + ", userAccountExist = " + this.userAccountExist + ", msg = " + this.msg + "]";
    }
}
