package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\"\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u000b¨\u0006$"}, d2 = {"Lnet/one97/paytm/common/entity/wallet/ContactInfo;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "contactName", "", "phoneNumber", "contactImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContactName", "()Ljava/lang/String;", "setContactName", "(Ljava/lang/String;)V", "getPhoneNumber", "setPhoneNumber", "getContactImageUrl", "setContactImageUrl", "hasPayInstrumentPresent", "", "getHasPayInstrumentPresent", "()Ljava/lang/Boolean;", "setHasPayInstrumentPresent", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "timestamp", "getTimestamp", "setTimestamp", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ContactInfo implements IJRDataModel {

    @SerializedName("contactImageUrl")
    private String contactImageUrl;

    @SerializedName("contactName")
    private String contactName;

    @SerializedName("hasPayInstrumentPresent")
    private Boolean hasPayInstrumentPresent;

    @SerializedName("phoneNumber")
    private String phoneNumber;

    @SerializedName("timestamp")
    private String timestamp;

    public ContactInfo(String str, String phoneNumber, String str2) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        this.contactName = str;
        this.phoneNumber = phoneNumber;
        this.contactImageUrl = str2;
    }

    public static /* synthetic */ ContactInfo copy$default(ContactInfo contactInfo, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = contactInfo.contactName;
        }
        if ((i10 & 2) != 0) {
            str2 = contactInfo.phoneNumber;
        }
        if ((i10 & 4) != 0) {
            str3 = contactInfo.contactImageUrl;
        }
        return contactInfo.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContactName() {
        return this.contactName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContactImageUrl() {
        return this.contactImageUrl;
    }

    public final ContactInfo copy(String contactName, String phoneNumber, String contactImageUrl) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        return new ContactInfo(contactName, phoneNumber, contactImageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactInfo)) {
            return false;
        }
        ContactInfo contactInfo = (ContactInfo) other;
        return Intrinsics.areEqual(this.contactName, contactInfo.contactName) && Intrinsics.areEqual(this.phoneNumber, contactInfo.phoneNumber) && Intrinsics.areEqual(this.contactImageUrl, contactInfo.contactImageUrl);
    }

    public final String getContactImageUrl() {
        return this.contactImageUrl;
    }

    public final String getContactName() {
        return this.contactName;
    }

    public final Boolean getHasPayInstrumentPresent() {
        return this.hasPayInstrumentPresent;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        String str = this.contactName;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.phoneNumber.hashCode()) * 31;
        String str2 = this.contactImageUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setContactImageUrl(String str) {
        this.contactImageUrl = str;
    }

    public final void setContactName(String str) {
        this.contactName = str;
    }

    public final void setHasPayInstrumentPresent(Boolean bool) {
        this.hasPayInstrumentPresent = bool;
    }

    public final void setPhoneNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.phoneNumber = str;
    }

    public final void setTimestamp(String str) {
        this.timestamp = str;
    }

    public String toString() {
        return "ContactInfo(contactName=" + this.contactName + ", phoneNumber=" + this.phoneNumber + ", contactImageUrl=" + this.contactImageUrl + ")";
    }
}
