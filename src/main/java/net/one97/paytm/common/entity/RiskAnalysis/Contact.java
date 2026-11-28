package net.one97.paytm.common.entity.RiskAnalysis;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class Contact {
    private boolean isContactExits;
    private String number;
    private String updatedTime;

    public Contact(String str, boolean z10, String str2) {
        this.number = str;
        this.isContactExits = z10;
        this.updatedTime = str2;
    }

    public String getNumber() {
        return this.number;
    }

    public String getUpdatedTime() {
        return this.updatedTime;
    }

    public boolean isContactExits() {
        return this.isContactExits;
    }
}
