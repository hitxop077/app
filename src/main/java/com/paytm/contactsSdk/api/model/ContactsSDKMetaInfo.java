package com.paytm.contactsSdk.api.model;

import com.paytm.contactsSdk.api.enumeration.SyncStage;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/paytm/contactsSdk/api/model/ContactsSDKMetaInfo;", "", "userConsentStatus", "", "syncStage", "Lcom/paytm/contactsSdk/api/enumeration/SyncStage;", "syncProgressInPercent", "", "pendingSyncContactCount", "", "(ZLcom/paytm/contactsSdk/api/enumeration/SyncStage;DI)V", "getPendingSyncContactCount", "()I", "getSyncProgressInPercent", "()D", "getSyncStage", "()Lcom/paytm/contactsSdk/api/enumeration/SyncStage;", "getUserConsentStatus", "()Z", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ContactsSDKMetaInfo {
    private final int pendingSyncContactCount;
    private final double syncProgressInPercent;
    private final SyncStage syncStage;
    private final boolean userConsentStatus;

    public ContactsSDKMetaInfo(boolean z10, SyncStage syncStage, double d10, int i10) {
        Intrinsics.checkNotNullParameter(syncStage, "syncStage");
        this.userConsentStatus = z10;
        this.syncStage = syncStage;
        this.syncProgressInPercent = d10;
        this.pendingSyncContactCount = i10;
    }

    public static /* synthetic */ ContactsSDKMetaInfo copy$default(ContactsSDKMetaInfo contactsSDKMetaInfo, boolean z10, SyncStage syncStage, double d10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = contactsSDKMetaInfo.userConsentStatus;
        }
        if ((i11 & 2) != 0) {
            syncStage = contactsSDKMetaInfo.syncStage;
        }
        if ((i11 & 4) != 0) {
            d10 = contactsSDKMetaInfo.syncProgressInPercent;
        }
        if ((i11 & 8) != 0) {
            i10 = contactsSDKMetaInfo.pendingSyncContactCount;
        }
        int i12 = i10;
        return contactsSDKMetaInfo.copy(z10, syncStage, d10, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getUserConsentStatus() {
        return this.userConsentStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SyncStage getSyncStage() {
        return this.syncStage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getSyncProgressInPercent() {
        return this.syncProgressInPercent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPendingSyncContactCount() {
        return this.pendingSyncContactCount;
    }

    public final ContactsSDKMetaInfo copy(boolean userConsentStatus, SyncStage syncStage, double syncProgressInPercent, int pendingSyncContactCount) {
        Intrinsics.checkNotNullParameter(syncStage, "syncStage");
        return new ContactsSDKMetaInfo(userConsentStatus, syncStage, syncProgressInPercent, pendingSyncContactCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactsSDKMetaInfo)) {
            return false;
        }
        ContactsSDKMetaInfo contactsSDKMetaInfo = (ContactsSDKMetaInfo) other;
        return this.userConsentStatus == contactsSDKMetaInfo.userConsentStatus && this.syncStage == contactsSDKMetaInfo.syncStage && Double.compare(this.syncProgressInPercent, contactsSDKMetaInfo.syncProgressInPercent) == 0 && this.pendingSyncContactCount == contactsSDKMetaInfo.pendingSyncContactCount;
    }

    public final int getPendingSyncContactCount() {
        return this.pendingSyncContactCount;
    }

    public final double getSyncProgressInPercent() {
        return this.syncProgressInPercent;
    }

    public final SyncStage getSyncStage() {
        return this.syncStage;
    }

    public final boolean getUserConsentStatus() {
        return this.userConsentStatus;
    }

    public int hashCode() {
        return Integer.hashCode(this.pendingSyncContactCount) + ((Double.hashCode(this.syncProgressInPercent) + ((this.syncStage.hashCode() + (Boolean.hashCode(this.userConsentStatus) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "Consent Status - " + this.userConsentStatus + " and Sync Stage = " + this.syncStage + " and Sync Percentage = " + this.syncProgressInPercent + " and Contacts Count = " + this.pendingSyncContactCount;
    }
}
