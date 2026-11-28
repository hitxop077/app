package com.paytm.android.chat.data.models.sync.user;

import com.paytm.android.chat.data.models.sync.base.MPCSyncInfo;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006+"}, d2 = {"Lcom/paytm/android/chat/data/models/sync/user/MPCUserSyncStatus;", "", "localSync", "Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;", "sendbirdSync", "mtSync", "contactSync", "getInfoSync", "getPaymentInfoSync", "pushSync", "<init>", "(Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;)V", "getLocalSync", "()Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;", "setLocalSync", "(Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;)V", "getSendbirdSync", "setSendbirdSync", "getMtSync", "setMtSync", "getContactSync", "setContactSync", "getGetInfoSync", "setGetInfoSync", "getGetPaymentInfoSync", "setGetPaymentInfoSync", "getPushSync", "setPushSync", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MPCUserSyncStatus {
    public static final int $stable = 8;
    private MPCSyncInfo contactSync;
    private MPCSyncInfo getInfoSync;
    private MPCSyncInfo getPaymentInfoSync;
    private MPCSyncInfo localSync;
    private MPCSyncInfo mtSync;
    private MPCSyncInfo pushSync;
    private MPCSyncInfo sendbirdSync;

    public MPCUserSyncStatus(MPCSyncInfo mPCSyncInfo, MPCSyncInfo mPCSyncInfo2, MPCSyncInfo mPCSyncInfo3, MPCSyncInfo mPCSyncInfo4, MPCSyncInfo mPCSyncInfo5, MPCSyncInfo mPCSyncInfo6, MPCSyncInfo mPCSyncInfo7) {
        this.localSync = mPCSyncInfo;
        this.sendbirdSync = mPCSyncInfo2;
        this.mtSync = mPCSyncInfo3;
        this.contactSync = mPCSyncInfo4;
        this.getInfoSync = mPCSyncInfo5;
        this.getPaymentInfoSync = mPCSyncInfo6;
        this.pushSync = mPCSyncInfo7;
    }

    public static /* synthetic */ MPCUserSyncStatus copy$default(MPCUserSyncStatus mPCUserSyncStatus, MPCSyncInfo mPCSyncInfo, MPCSyncInfo mPCSyncInfo2, MPCSyncInfo mPCSyncInfo3, MPCSyncInfo mPCSyncInfo4, MPCSyncInfo mPCSyncInfo5, MPCSyncInfo mPCSyncInfo6, MPCSyncInfo mPCSyncInfo7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mPCSyncInfo = mPCUserSyncStatus.localSync;
        }
        if ((i10 & 2) != 0) {
            mPCSyncInfo2 = mPCUserSyncStatus.sendbirdSync;
        }
        if ((i10 & 4) != 0) {
            mPCSyncInfo3 = mPCUserSyncStatus.mtSync;
        }
        if ((i10 & 8) != 0) {
            mPCSyncInfo4 = mPCUserSyncStatus.contactSync;
        }
        if ((i10 & 16) != 0) {
            mPCSyncInfo5 = mPCUserSyncStatus.getInfoSync;
        }
        if ((i10 & 32) != 0) {
            mPCSyncInfo6 = mPCUserSyncStatus.getPaymentInfoSync;
        }
        if ((i10 & 64) != 0) {
            mPCSyncInfo7 = mPCUserSyncStatus.pushSync;
        }
        MPCSyncInfo mPCSyncInfo8 = mPCSyncInfo6;
        MPCSyncInfo mPCSyncInfo9 = mPCSyncInfo7;
        MPCSyncInfo mPCSyncInfo10 = mPCSyncInfo5;
        MPCSyncInfo mPCSyncInfo11 = mPCSyncInfo3;
        return mPCUserSyncStatus.copy(mPCSyncInfo, mPCSyncInfo2, mPCSyncInfo11, mPCSyncInfo4, mPCSyncInfo10, mPCSyncInfo8, mPCSyncInfo9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MPCSyncInfo getLocalSync() {
        return this.localSync;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MPCSyncInfo getSendbirdSync() {
        return this.sendbirdSync;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MPCSyncInfo getMtSync() {
        return this.mtSync;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MPCSyncInfo getContactSync() {
        return this.contactSync;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MPCSyncInfo getGetInfoSync() {
        return this.getInfoSync;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MPCSyncInfo getGetPaymentInfoSync() {
        return this.getPaymentInfoSync;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MPCSyncInfo getPushSync() {
        return this.pushSync;
    }

    public final MPCUserSyncStatus copy(MPCSyncInfo localSync, MPCSyncInfo sendbirdSync, MPCSyncInfo mtSync, MPCSyncInfo contactSync, MPCSyncInfo getInfoSync, MPCSyncInfo getPaymentInfoSync, MPCSyncInfo pushSync) {
        return new MPCUserSyncStatus(localSync, sendbirdSync, mtSync, contactSync, getInfoSync, getPaymentInfoSync, pushSync);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MPCUserSyncStatus)) {
            return false;
        }
        MPCUserSyncStatus mPCUserSyncStatus = (MPCUserSyncStatus) other;
        return Intrinsics.areEqual(this.localSync, mPCUserSyncStatus.localSync) && Intrinsics.areEqual(this.sendbirdSync, mPCUserSyncStatus.sendbirdSync) && Intrinsics.areEqual(this.mtSync, mPCUserSyncStatus.mtSync) && Intrinsics.areEqual(this.contactSync, mPCUserSyncStatus.contactSync) && Intrinsics.areEqual(this.getInfoSync, mPCUserSyncStatus.getInfoSync) && Intrinsics.areEqual(this.getPaymentInfoSync, mPCUserSyncStatus.getPaymentInfoSync) && Intrinsics.areEqual(this.pushSync, mPCUserSyncStatus.pushSync);
    }

    public final MPCSyncInfo getContactSync() {
        return this.contactSync;
    }

    public final MPCSyncInfo getGetInfoSync() {
        return this.getInfoSync;
    }

    public final MPCSyncInfo getGetPaymentInfoSync() {
        return this.getPaymentInfoSync;
    }

    public final MPCSyncInfo getLocalSync() {
        return this.localSync;
    }

    public final MPCSyncInfo getMtSync() {
        return this.mtSync;
    }

    public final MPCSyncInfo getPushSync() {
        return this.pushSync;
    }

    public final MPCSyncInfo getSendbirdSync() {
        return this.sendbirdSync;
    }

    public int hashCode() {
        MPCSyncInfo mPCSyncInfo = this.localSync;
        int iHashCode = (mPCSyncInfo == null ? 0 : mPCSyncInfo.hashCode()) * 31;
        MPCSyncInfo mPCSyncInfo2 = this.sendbirdSync;
        int iHashCode2 = (iHashCode + (mPCSyncInfo2 == null ? 0 : mPCSyncInfo2.hashCode())) * 31;
        MPCSyncInfo mPCSyncInfo3 = this.mtSync;
        int iHashCode3 = (iHashCode2 + (mPCSyncInfo3 == null ? 0 : mPCSyncInfo3.hashCode())) * 31;
        MPCSyncInfo mPCSyncInfo4 = this.contactSync;
        int iHashCode4 = (iHashCode3 + (mPCSyncInfo4 == null ? 0 : mPCSyncInfo4.hashCode())) * 31;
        MPCSyncInfo mPCSyncInfo5 = this.getInfoSync;
        int iHashCode5 = (iHashCode4 + (mPCSyncInfo5 == null ? 0 : mPCSyncInfo5.hashCode())) * 31;
        MPCSyncInfo mPCSyncInfo6 = this.getPaymentInfoSync;
        int iHashCode6 = (iHashCode5 + (mPCSyncInfo6 == null ? 0 : mPCSyncInfo6.hashCode())) * 31;
        MPCSyncInfo mPCSyncInfo7 = this.pushSync;
        return iHashCode6 + (mPCSyncInfo7 != null ? mPCSyncInfo7.hashCode() : 0);
    }

    public final void setContactSync(MPCSyncInfo mPCSyncInfo) {
        this.contactSync = mPCSyncInfo;
    }

    public final void setGetInfoSync(MPCSyncInfo mPCSyncInfo) {
        this.getInfoSync = mPCSyncInfo;
    }

    public final void setGetPaymentInfoSync(MPCSyncInfo mPCSyncInfo) {
        this.getPaymentInfoSync = mPCSyncInfo;
    }

    public final void setLocalSync(MPCSyncInfo mPCSyncInfo) {
        this.localSync = mPCSyncInfo;
    }

    public final void setMtSync(MPCSyncInfo mPCSyncInfo) {
        this.mtSync = mPCSyncInfo;
    }

    public final void setPushSync(MPCSyncInfo mPCSyncInfo) {
        this.pushSync = mPCSyncInfo;
    }

    public final void setSendbirdSync(MPCSyncInfo mPCSyncInfo) {
        this.sendbirdSync = mPCSyncInfo;
    }

    public String toString() {
        return "MPCUserSyncStatus(localSync=" + this.localSync + ", sendbirdSync=" + this.sendbirdSync + ", mtSync=" + this.mtSync + ", contactSync=" + this.contactSync + ", getInfoSync=" + this.getInfoSync + ", getPaymentInfoSync=" + this.getPaymentInfoSync + ", pushSync=" + this.pushSync + ")";
    }
}
