package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 extends IJRPaytmDataModel {

    @AAnYcst("customerEmail")
    private String customerEmail;

    @AAnYcst(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private String customerId;

    @AAnYcst("customerMobile")
    private String customerMobile;

    @AAnYcst("customerName")
    private String customerName;

    public W7Cnq5() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ W7Cnq5 copy$default(W7Cnq5 w7Cnq5, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = w7Cnq5.customerEmail;
        }
        if ((i10 & 2) != 0) {
            str2 = w7Cnq5.customerMobile;
        }
        if ((i10 & 4) != 0) {
            str3 = w7Cnq5.customerName;
        }
        if ((i10 & 8) != 0) {
            str4 = w7Cnq5.customerId;
        }
        return w7Cnq5.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.customerEmail;
    }

    public final String component2() {
        return this.customerMobile;
    }

    public final String component3() {
        return this.customerName;
    }

    public final String component4() {
        return this.customerId;
    }

    public final W7Cnq5 copy(String str, String str2, String str3, String str4) {
        return new W7Cnq5(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.customerEmail, w7Cnq5.customerEmail) && Intrinsics.areEqual(this.customerMobile, w7Cnq5.customerMobile) && Intrinsics.areEqual(this.customerName, w7Cnq5.customerName) && Intrinsics.areEqual(this.customerId, w7Cnq5.customerId);
    }

    public final String getCustomerEmail() {
        return this.customerEmail;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final String getCustomerMobile() {
        return this.customerMobile;
    }

    public final String getCustomerName() {
        return this.customerName;
    }

    public int hashCode() {
        String str = this.customerEmail;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.customerMobile;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.customerName;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.customerId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setCustomerEmail(String str) {
        this.customerEmail = str;
    }

    public final void setCustomerId(String str) {
        this.customerId = str;
    }

    public final void setCustomerMobile(String str) {
        this.customerMobile = str;
    }

    public final void setCustomerName(String str) {
        this.customerName = str;
    }

    public String toString() {
        return "ActiveSubscriptionsCustomerDetails(customerEmail=" + this.customerEmail + ", customerMobile=" + this.customerMobile + ", customerName=" + this.customerName + ", customerId=" + this.customerId + ")";
    }

    public /* synthetic */ W7Cnq5(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    public W7Cnq5(String str, String str2, String str3, String str4) {
        this.customerEmail = str;
        this.customerMobile = str2;
        this.customerName = str3;
        this.customerId = str4;
    }
}
