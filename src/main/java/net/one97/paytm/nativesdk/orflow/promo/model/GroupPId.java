package net.one97.paytm.nativesdk.orflow.promo.model;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class GroupPId implements Serializable {
    private Integer pid;
    private String pidKey;
    private Integer qty;

    public Integer getPid() {
        return this.pid;
    }

    public String getPidKey() {
        return this.pidKey;
    }

    public Integer getQty() {
        return this.qty;
    }

    public void setPid(Integer num) {
        this.pid = num;
    }

    public void setPidKey(String str) {
        this.pidKey = str;
    }

    public void setQty(Integer num) {
        this.qty = num;
    }
}
