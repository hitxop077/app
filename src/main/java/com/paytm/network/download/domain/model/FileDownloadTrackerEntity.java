package com.paytm.network.download.domain.model;

import com.paytm.network.download.utils.FileDownloadStatus;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\u000bHÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\t\u00104\u001a\u00020\u000bHÆ\u0003Jx\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0003HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0016\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001a\u0010\u000e\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"¨\u0006<"}, d2 = {"Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "", AddMoneyConstants.KEY_UID, "", "url", "", "cacheKey", "filePath", "status", "Lcom/paytm/network/download/utils/FileDownloadStatus;", PayUtility.CREATED_AT, "", "updatedAt", "lastAccessedAt", "totalBytes", "expiryTime", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/network/download/utils/FileDownloadStatus;JJJJJ)V", "getUid", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUrl", "()Ljava/lang/String;", "getCacheKey", "getFilePath", "setFilePath", "(Ljava/lang/String;)V", "getStatus", "()Lcom/paytm/network/download/utils/FileDownloadStatus;", "setStatus", "(Lcom/paytm/network/download/utils/FileDownloadStatus;)V", "getCreatedAt", "()J", "setCreatedAt", "(J)V", "getUpdatedAt", "setUpdatedAt", "getLastAccessedAt", "setLastAccessedAt", "getTotalBytes", "setTotalBytes", "getExpiryTime", "setExpiryTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/network/download/utils/FileDownloadStatus;JJJJJ)Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FileDownloadTrackerEntity {
    private final String cacheKey;
    private long createdAt;
    private long expiryTime;
    private String filePath;
    private long lastAccessedAt;
    private FileDownloadStatus status;
    private long totalBytes;
    private final Integer uid;
    private long updatedAt;
    private final String url;

    public FileDownloadTrackerEntity(Integer num, String url, String str, String str2, FileDownloadStatus status, long j10, long j11, long j12, long j13, long j14) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(status, "status");
        this.uid = num;
        this.url = url;
        this.cacheKey = str;
        this.filePath = str2;
        this.status = status;
        this.createdAt = j10;
        this.updatedAt = j11;
        this.lastAccessedAt = j12;
        this.totalBytes = j13;
        this.expiryTime = j14;
    }

    public static /* synthetic */ FileDownloadTrackerEntity copy$default(FileDownloadTrackerEntity fileDownloadTrackerEntity, Integer num, String str, String str2, String str3, FileDownloadStatus fileDownloadStatus, long j10, long j11, long j12, long j13, long j14, int i10, Object obj) {
        long j15;
        Integer num2;
        Integer num3 = (i10 & 1) != 0 ? fileDownloadTrackerEntity.uid : num;
        String str4 = (i10 & 2) != 0 ? fileDownloadTrackerEntity.url : str;
        String str5 = (i10 & 4) != 0 ? fileDownloadTrackerEntity.cacheKey : str2;
        String str6 = (i10 & 8) != 0 ? fileDownloadTrackerEntity.filePath : str3;
        FileDownloadStatus fileDownloadStatus2 = (i10 & 16) != 0 ? fileDownloadTrackerEntity.status : fileDownloadStatus;
        long j16 = (i10 & 32) != 0 ? fileDownloadTrackerEntity.createdAt : j10;
        long j17 = (i10 & 64) != 0 ? fileDownloadTrackerEntity.updatedAt : j11;
        long j18 = (i10 & 128) != 0 ? fileDownloadTrackerEntity.lastAccessedAt : j12;
        long j19 = (i10 & 256) != 0 ? fileDownloadTrackerEntity.totalBytes : j13;
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            num2 = num3;
            j15 = fileDownloadTrackerEntity.expiryTime;
        } else {
            j15 = j14;
            num2 = num3;
        }
        return fileDownloadTrackerEntity.copy(num2, str4, str5, str6, fileDownloadStatus2, j16, j17, j18, j19, j15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getExpiryTime() {
        return this.expiryTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCacheKey() {
        return this.cacheKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FileDownloadStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getLastAccessedAt() {
        return this.lastAccessedAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public final FileDownloadTrackerEntity copy(Integer uid, String url, String cacheKey, String filePath, FileDownloadStatus status, long createdAt, long updatedAt, long lastAccessedAt, long totalBytes, long expiryTime) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(status, "status");
        return new FileDownloadTrackerEntity(uid, url, cacheKey, filePath, status, createdAt, updatedAt, lastAccessedAt, totalBytes, expiryTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileDownloadTrackerEntity)) {
            return false;
        }
        FileDownloadTrackerEntity fileDownloadTrackerEntity = (FileDownloadTrackerEntity) other;
        return Intrinsics.areEqual(this.uid, fileDownloadTrackerEntity.uid) && Intrinsics.areEqual(this.url, fileDownloadTrackerEntity.url) && Intrinsics.areEqual(this.cacheKey, fileDownloadTrackerEntity.cacheKey) && Intrinsics.areEqual(this.filePath, fileDownloadTrackerEntity.filePath) && this.status == fileDownloadTrackerEntity.status && this.createdAt == fileDownloadTrackerEntity.createdAt && this.updatedAt == fileDownloadTrackerEntity.updatedAt && this.lastAccessedAt == fileDownloadTrackerEntity.lastAccessedAt && this.totalBytes == fileDownloadTrackerEntity.totalBytes && this.expiryTime == fileDownloadTrackerEntity.expiryTime;
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getExpiryTime() {
        return this.expiryTime;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final long getLastAccessedAt() {
        return this.lastAccessedAt;
    }

    public final FileDownloadStatus getStatus() {
        return this.status;
    }

    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public final Integer getUid() {
        return this.uid;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        Integer num = this.uid;
        int iHashCode = (this.url.hashCode() + ((num == null ? 0 : num.hashCode()) * 31)) * 31;
        String str = this.cacheKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.filePath;
        return Long.hashCode(this.expiryTime) + ((Long.hashCode(this.totalBytes) + ((Long.hashCode(this.lastAccessedAt) + ((Long.hashCode(this.updatedAt) + ((Long.hashCode(this.createdAt) + ((this.status.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final void setCreatedAt(long j10) {
        this.createdAt = j10;
    }

    public final void setExpiryTime(long j10) {
        this.expiryTime = j10;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setLastAccessedAt(long j10) {
        this.lastAccessedAt = j10;
    }

    public final void setStatus(FileDownloadStatus fileDownloadStatus) {
        Intrinsics.checkNotNullParameter(fileDownloadStatus, "<set-?>");
        this.status = fileDownloadStatus;
    }

    public final void setTotalBytes(long j10) {
        this.totalBytes = j10;
    }

    public final void setUpdatedAt(long j10) {
        this.updatedAt = j10;
    }

    public String toString() {
        return "FileDownloadTrackerEntity(uid=" + this.uid + ", url=" + this.url + ", cacheKey=" + this.cacheKey + ", filePath=" + this.filePath + ", status=" + this.status + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", lastAccessedAt=" + this.lastAccessedAt + ", totalBytes=" + this.totalBytes + ", expiryTime=" + this.expiryTime + ")";
    }

    public /* synthetic */ FileDownloadTrackerEntity(Integer num, String str, String str2, String str3, FileDownloadStatus fileDownloadStatus, long j10, long j11, long j12, long j13, long j14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, str2, str3, (i10 & 16) != 0 ? FileDownloadStatus.STARTED : fileDownloadStatus, (i10 & 32) != 0 ? System.currentTimeMillis() : j10, (i10 & 64) != 0 ? System.currentTimeMillis() : j11, (i10 & 128) != 0 ? System.currentTimeMillis() : j12, (i10 & 256) != 0 ? 0L : j13, j14);
    }
}
