package net.one97.paytm.nativesdk.paymethods.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003JQ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R \u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013¨\u0006)"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PayeeDetails;", "Ljava/io/Serializable;", "bankAccount", "", "ifsc", "", "name", Constants.EVENTS_BANK_NAME, "mobile", "custId", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "getBankAccount", "()Ljava/lang/String;", "setBankAccount", "(Ljava/lang/String;)V", "getIfsc", "()Ljava/lang/Object;", "setIfsc", "(Ljava/lang/Object;)V", "getName", "setName", "getBankName", "setBankName", "getMobile", "setMobile", "getCustId", "setCustId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayeeDetails implements Serializable {
    public static final int $stable = 8;

    @SerializedName("bankAccount")
    private String bankAccount;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("custId")
    private Object custId;

    @SerializedName("ifsc")
    private Object ifsc;

    @SerializedName("mobile")
    private Object mobile;

    @SerializedName("name")
    private String name;

    public PayeeDetails(String str, Object obj, String str2, String str3, Object obj2, Object obj3) {
        this.bankAccount = str;
        this.ifsc = obj;
        this.name = str2;
        this.bankName = str3;
        this.mobile = obj2;
        this.custId = obj3;
    }

    public static /* synthetic */ PayeeDetails copy$default(PayeeDetails payeeDetails, String str, Object obj, String str2, String str3, Object obj2, Object obj3, int i10, Object obj4) {
        if ((i10 & 1) != 0) {
            str = payeeDetails.bankAccount;
        }
        if ((i10 & 2) != 0) {
            obj = payeeDetails.ifsc;
        }
        if ((i10 & 4) != 0) {
            str2 = payeeDetails.name;
        }
        if ((i10 & 8) != 0) {
            str3 = payeeDetails.bankName;
        }
        if ((i10 & 16) != 0) {
            obj2 = payeeDetails.mobile;
        }
        if ((i10 & 32) != 0) {
            obj3 = payeeDetails.custId;
        }
        Object obj5 = obj2;
        Object obj6 = obj3;
        return payeeDetails.copy(str, obj, str2, str3, obj5, obj6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBankAccount() {
        return this.bankAccount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Object getMobile() {
        return this.mobile;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Object getCustId() {
        return this.custId;
    }

    public final PayeeDetails copy(String bankAccount, Object ifsc, String name, String bankName, Object mobile, Object custId) {
        return new PayeeDetails(bankAccount, ifsc, name, bankName, mobile, custId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayeeDetails)) {
            return false;
        }
        PayeeDetails payeeDetails = (PayeeDetails) other;
        return Intrinsics.areEqual(this.bankAccount, payeeDetails.bankAccount) && Intrinsics.areEqual(this.ifsc, payeeDetails.ifsc) && Intrinsics.areEqual(this.name, payeeDetails.name) && Intrinsics.areEqual(this.bankName, payeeDetails.bankName) && Intrinsics.areEqual(this.mobile, payeeDetails.mobile) && Intrinsics.areEqual(this.custId, payeeDetails.custId);
    }

    public final String getBankAccount() {
        return this.bankAccount;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final Object getCustId() {
        return this.custId;
    }

    public final Object getIfsc() {
        return this.ifsc;
    }

    public final Object getMobile() {
        return this.mobile;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.bankAccount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.ifsc;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bankName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj2 = this.mobile;
        int iHashCode5 = (iHashCode4 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.custId;
        return iHashCode5 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final void setBankAccount(String str) {
        this.bankAccount = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setCustId(Object obj) {
        this.custId = obj;
    }

    public final void setIfsc(Object obj) {
        this.ifsc = obj;
    }

    public final void setMobile(Object obj) {
        this.mobile = obj;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return "PayeeDetails(bankAccount=" + this.bankAccount + ", ifsc=" + this.ifsc + ", name=" + this.name + ", bankName=" + this.bankName + ", mobile=" + this.mobile + ", custId=" + this.custId + ")";
    }
}
