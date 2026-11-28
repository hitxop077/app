package com.paytm.contactsSdk.api.model;

import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\rJ\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010(\u001a\u00020\u000bHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001eJV\u0010*\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0006HÖ\u0001J\b\u0010/\u001a\u000200H\u0016R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 ¨\u00061"}, d2 = {"Lcom/paytm/contactsSdk/api/model/ContactSDKProfileData;", "", "contacts", "", "Lcom/paytm/contactsSdk/models/ContactModel;", "progress", "", "errorType", "Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "totalNumberOfBatches", "isLastBatch", "", "totalContactCount", "(Ljava/util/List;ILcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;Ljava/lang/Integer;ZLjava/lang/Integer;)V", "getContacts", "()Ljava/util/List;", "setContacts", "(Ljava/util/List;)V", "getErrorType", "()Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "setErrorType", "(Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;)V", "()Z", "setLastBatch", "(Z)V", "getProgress", "()I", "setProgress", "(I)V", "getTotalContactCount", "()Ljava/lang/Integer;", "setTotalContactCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTotalNumberOfBatches", "setTotalNumberOfBatches", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;ILcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;Ljava/lang/Integer;ZLjava/lang/Integer;)Lcom/paytm/contactsSdk/api/model/ContactSDKProfileData;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ContactSDKProfileData {
    private List<ContactModel> contacts;
    private ContactsErrorType errorType;
    private boolean isLastBatch;
    private int progress;
    private Integer totalContactCount;
    private Integer totalNumberOfBatches;

    public ContactSDKProfileData(List<ContactModel> list, int i10, ContactsErrorType errorType, Integer num, boolean z10, Integer num2) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.contacts = list;
        this.progress = i10;
        this.errorType = errorType;
        this.totalNumberOfBatches = num;
        this.isLastBatch = z10;
        this.totalContactCount = num2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactSDKProfileData copy$default(ContactSDKProfileData contactSDKProfileData, List list, int i10, ContactsErrorType contactsErrorType, Integer num, boolean z10, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = contactSDKProfileData.contacts;
        }
        if ((i11 & 2) != 0) {
            i10 = contactSDKProfileData.progress;
        }
        if ((i11 & 4) != 0) {
            contactsErrorType = contactSDKProfileData.errorType;
        }
        if ((i11 & 8) != 0) {
            num = contactSDKProfileData.totalNumberOfBatches;
        }
        if ((i11 & 16) != 0) {
            z10 = contactSDKProfileData.isLastBatch;
        }
        if ((i11 & 32) != 0) {
            num2 = contactSDKProfileData.totalContactCount;
        }
        boolean z11 = z10;
        Integer num3 = num2;
        return contactSDKProfileData.copy(list, i10, contactsErrorType, num, z11, num3);
    }

    public final List<ContactModel> component1() {
        return this.contacts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContactsErrorType getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTotalNumberOfBatches() {
        return this.totalNumberOfBatches;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsLastBatch() {
        return this.isLastBatch;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getTotalContactCount() {
        return this.totalContactCount;
    }

    public final ContactSDKProfileData copy(List<ContactModel> contacts, int progress, ContactsErrorType errorType, Integer totalNumberOfBatches, boolean isLastBatch, Integer totalContactCount) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        return new ContactSDKProfileData(contacts, progress, errorType, totalNumberOfBatches, isLastBatch, totalContactCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactSDKProfileData)) {
            return false;
        }
        ContactSDKProfileData contactSDKProfileData = (ContactSDKProfileData) other;
        return Intrinsics.areEqual(this.contacts, contactSDKProfileData.contacts) && this.progress == contactSDKProfileData.progress && this.errorType == contactSDKProfileData.errorType && Intrinsics.areEqual(this.totalNumberOfBatches, contactSDKProfileData.totalNumberOfBatches) && this.isLastBatch == contactSDKProfileData.isLastBatch && Intrinsics.areEqual(this.totalContactCount, contactSDKProfileData.totalContactCount);
    }

    public final List<ContactModel> getContacts() {
        return this.contacts;
    }

    public final ContactsErrorType getErrorType() {
        return this.errorType;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final Integer getTotalContactCount() {
        return this.totalContactCount;
    }

    public final Integer getTotalNumberOfBatches() {
        return this.totalNumberOfBatches;
    }

    public int hashCode() {
        List<ContactModel> list = this.contacts;
        int iHashCode = (this.errorType.hashCode() + ((Integer.hashCode(this.progress) + ((list == null ? 0 : list.hashCode()) * 31)) * 31)) * 31;
        Integer num = this.totalNumberOfBatches;
        int iHashCode2 = (Boolean.hashCode(this.isLastBatch) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        Integer num2 = this.totalContactCount;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final boolean isLastBatch() {
        return this.isLastBatch;
    }

    public final void setContacts(List<ContactModel> list) {
        this.contacts = list;
    }

    public final void setErrorType(ContactsErrorType contactsErrorType) {
        Intrinsics.checkNotNullParameter(contactsErrorType, "<set-?>");
        this.errorType = contactsErrorType;
    }

    public final void setLastBatch(boolean z10) {
        this.isLastBatch = z10;
    }

    public final void setProgress(int i10) {
        this.progress = i10;
    }

    public final void setTotalContactCount(Integer num) {
        this.totalContactCount = num;
    }

    public final void setTotalNumberOfBatches(Integer num) {
        this.totalNumberOfBatches = num;
    }

    public String toString() {
        return "ContactSDKProfileData(contacts=" + this.contacts + " , progress=" + this.progress + " , errorType=" + this.errorType + " , isLastBatch=" + this.isLastBatch + " , totalNumberOfBatches=" + this.totalNumberOfBatches + " , totalContactCount=" + this.totalContactCount + ")";
    }
}
