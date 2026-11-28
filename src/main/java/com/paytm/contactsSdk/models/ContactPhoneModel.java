package com.paytm.contactsSdk.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/paytm/contactsSdk/models/ContactPhoneModel;", "", HicDZW.KEY_PHONE, "", "sanitisedNumber", "(Ljava/lang/String;Ljava/lang/String;)V", "getPhone", "()Ljava/lang/String;", "getSanitisedNumber", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ContactPhoneModel {
    private final String phone;
    private final String sanitisedNumber;

    public ContactPhoneModel(String phone, String sanitisedNumber) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(sanitisedNumber, "sanitisedNumber");
        this.phone = phone;
        this.sanitisedNumber = sanitisedNumber;
    }

    public static /* synthetic */ ContactPhoneModel copy$default(ContactPhoneModel contactPhoneModel, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = contactPhoneModel.phone;
        }
        if ((i10 & 2) != 0) {
            str2 = contactPhoneModel.sanitisedNumber;
        }
        return contactPhoneModel.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSanitisedNumber() {
        return this.sanitisedNumber;
    }

    public final ContactPhoneModel copy(String phone, String sanitisedNumber) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(sanitisedNumber, "sanitisedNumber");
        return new ContactPhoneModel(phone, sanitisedNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactPhoneModel)) {
            return false;
        }
        ContactPhoneModel contactPhoneModel = (ContactPhoneModel) other;
        return Intrinsics.areEqual(this.phone, contactPhoneModel.phone) && Intrinsics.areEqual(this.sanitisedNumber, contactPhoneModel.sanitisedNumber);
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getSanitisedNumber() {
        return this.sanitisedNumber;
    }

    public int hashCode() {
        return this.sanitisedNumber.hashCode() + (this.phone.hashCode() * 31);
    }

    public String toString() {
        return "ContactPhoneModel(phone=" + this.phone + ", sanitisedNumber=" + this.sanitisedNumber + ")";
    }
}
