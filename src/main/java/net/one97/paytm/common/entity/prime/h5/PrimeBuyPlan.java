package net.one97.paytm.common.entity.prime.h5;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/common/entity/prime/h5/PrimeBuyPlan;", "Lnet/one97/paytm/common/entity/IJRDataModel;", SFMiYa.EMI_PLAN_ID, "", "priority", "plan_text", "plan_description", "amount_payable", "amount", "plan_customer_text_button", "storefront_url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlan_id", "()Ljava/lang/String;", "setPlan_id", "(Ljava/lang/String;)V", "getPriority", "setPriority", "getPlan_text", "setPlan_text", "getPlan_description", "setPlan_description", "getAmount_payable", "setAmount_payable", "getAmount", "setAmount", "getPlan_customer_text_button", "setPlan_customer_text_button", "getStorefront_url", "setStorefront_url", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrimeBuyPlan implements IJRDataModel {

    @SerializedName("amount")
    private String amount;

    @SerializedName("amount_payable")
    private String amount_payable;

    @SerializedName("plan_customer_text_button")
    private String plan_customer_text_button;

    @SerializedName("plan_description")
    private String plan_description;

    @SerializedName(SFMiYa.EMI_PLAN_ID)
    private String plan_id;

    @SerializedName("plan_text")
    private String plan_text;

    @SerializedName("priority")
    private String priority;

    @SerializedName("storefront_url")
    private String storefront_url;

    public PrimeBuyPlan(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.plan_id = str;
        this.priority = str2;
        this.plan_text = str3;
        this.plan_description = str4;
        this.amount_payable = str5;
        this.amount = str6;
        this.plan_customer_text_button = str7;
        this.storefront_url = str8;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getAmount_payable() {
        return this.amount_payable;
    }

    public final String getPlan_customer_text_button() {
        return this.plan_customer_text_button;
    }

    public final String getPlan_description() {
        return this.plan_description;
    }

    public final String getPlan_id() {
        return this.plan_id;
    }

    public final String getPlan_text() {
        return this.plan_text;
    }

    public final String getPriority() {
        return this.priority;
    }

    public final String getStorefront_url() {
        return this.storefront_url;
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setAmount_payable(String str) {
        this.amount_payable = str;
    }

    public final void setPlan_customer_text_button(String str) {
        this.plan_customer_text_button = str;
    }

    public final void setPlan_description(String str) {
        this.plan_description = str;
    }

    public final void setPlan_id(String str) {
        this.plan_id = str;
    }

    public final void setPlan_text(String str) {
        this.plan_text = str;
    }

    public final void setPriority(String str) {
        this.priority = str;
    }

    public final void setStorefront_url(String str) {
        this.storefront_url = str;
    }
}
