package net.one97.paytm.common.entity.cst;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTTicketDetail implements IJRDataModel {

    @SerializedName("caseNumber")
    private String caseNumber;

    @SerializedName("errors")
    private String errors;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3891id;

    @SerializedName("success")
    private boolean success;

    public String getCaseNumber() {
        return this.caseNumber;
    }

    public String getErrors() {
        return this.errors;
    }

    public String getId() {
        return this.f3891id;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setCaseNumber(String str) {
        this.caseNumber = str;
    }

    public void setErrors(String str) {
        this.errors = str;
    }

    public void setId(String str) {
        this.f3891id = str;
    }

    public void setSuccess(boolean z10) {
        this.success = z10;
    }
}
