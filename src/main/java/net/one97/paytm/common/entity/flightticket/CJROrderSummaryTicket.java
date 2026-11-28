package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryTicket implements IJRDataModel {

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    @SerializedName("O1")
    private String f3901O1;

    /* JADX INFO: renamed from: O2, reason: collision with root package name */
    @SerializedName("O2")
    private String f3902O2;

    public String getO1() {
        return this.f3901O1;
    }

    public String getO2() {
        return this.f3902O2;
    }

    public void setO1(String str) {
        this.f3901O1 = str;
    }

    public void setO2(String str) {
        this.f3902O2 = str;
    }
}
