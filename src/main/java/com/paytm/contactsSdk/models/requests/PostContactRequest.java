package com.paytm.contactsSdk.models.requests;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\u000bHÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006 "}, d2 = {"Lcom/paytm/contactsSdk/models/requests/PostContactRequest;", "", "syncType", "", "deviceId", "contactType", "contacts", "Ljava/util/ArrayList;", "Lcom/paytm/contactsSdk/models/requests/ContactDetail;", "Lkotlin/collections/ArrayList;", "reSync", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Z)V", "getContactType", "()Ljava/lang/String;", "getContacts", "()Ljava/util/ArrayList;", "getDeviceId", "getReSync", "()Z", "getSyncType", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PostContactRequest {
    private final String contactType;
    private final ArrayList<ContactDetail> contacts;
    private final String deviceId;
    private final boolean reSync;
    private final String syncType;

    public PostContactRequest(String syncType, String deviceId, String contactType, ArrayList<ContactDetail> contacts, boolean z10) {
        Intrinsics.checkNotNullParameter(syncType, "syncType");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(contactType, "contactType");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        this.syncType = syncType;
        this.deviceId = deviceId;
        this.contactType = contactType;
        this.contacts = contacts;
        this.reSync = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostContactRequest copy$default(PostContactRequest postContactRequest, String str, String str2, String str3, ArrayList arrayList, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = postContactRequest.syncType;
        }
        if ((i10 & 2) != 0) {
            str2 = postContactRequest.deviceId;
        }
        if ((i10 & 4) != 0) {
            str3 = postContactRequest.contactType;
        }
        if ((i10 & 8) != 0) {
            arrayList = postContactRequest.contacts;
        }
        if ((i10 & 16) != 0) {
            z10 = postContactRequest.reSync;
        }
        boolean z11 = z10;
        String str4 = str3;
        return postContactRequest.copy(str, str2, str4, arrayList, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSyncType() {
        return this.syncType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContactType() {
        return this.contactType;
    }

    public final ArrayList<ContactDetail> component4() {
        return this.contacts;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getReSync() {
        return this.reSync;
    }

    public final PostContactRequest copy(String syncType, String deviceId, String contactType, ArrayList<ContactDetail> contacts, boolean reSync) {
        Intrinsics.checkNotNullParameter(syncType, "syncType");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(contactType, "contactType");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        return new PostContactRequest(syncType, deviceId, contactType, contacts, reSync);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostContactRequest)) {
            return false;
        }
        PostContactRequest postContactRequest = (PostContactRequest) other;
        return Intrinsics.areEqual(this.syncType, postContactRequest.syncType) && Intrinsics.areEqual(this.deviceId, postContactRequest.deviceId) && Intrinsics.areEqual(this.contactType, postContactRequest.contactType) && Intrinsics.areEqual(this.contacts, postContactRequest.contacts) && this.reSync == postContactRequest.reSync;
    }

    public final String getContactType() {
        return this.contactType;
    }

    public final ArrayList<ContactDetail> getContacts() {
        return this.contacts;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final boolean getReSync() {
        return this.reSync;
    }

    public final String getSyncType() {
        return this.syncType;
    }

    public int hashCode() {
        return Boolean.hashCode(this.reSync) + ((this.contacts.hashCode() + ((this.contactType.hashCode() + ((this.deviceId.hashCode() + (this.syncType.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "PostContactRequest(syncType=" + this.syncType + ", deviceId=" + this.deviceId + ", contactType=" + this.contactType + ", contacts=" + this.contacts + ", reSync=" + this.reSync + ")";
    }
}
