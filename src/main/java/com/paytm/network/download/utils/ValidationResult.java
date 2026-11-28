package com.paytm.network.download.utils;

import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/network/download/utils/ValidationResult;", "", "<init>", "()V", "Success", "Error", "Lcom/paytm/network/download/utils/ValidationResult$Error;", "Lcom/paytm/network/download/utils/ValidationResult$Success;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ValidationResult {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/paytm/network/download/utils/ValidationResult$Error;", "Lcom/paytm/network/download/utils/ValidationResult;", "validationType", "Lcom/paytm/network/download/utils/CacheDataValidationType;", "message", "", "entity", "Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "<init>", "(Lcom/paytm/network/download/utils/CacheDataValidationType;Ljava/lang/String;Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;)V", "getValidationType", "()Lcom/paytm/network/download/utils/CacheDataValidationType;", "getMessage", "()Ljava/lang/String;", "getEntity", "()Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Error extends ValidationResult {
        private final FileDownloadTrackerEntity entity;
        private final String message;
        private final CacheDataValidationType validationType;

        public /* synthetic */ Error(CacheDataValidationType cacheDataValidationType, String str, FileDownloadTrackerEntity fileDownloadTrackerEntity, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(cacheDataValidationType, str, (i10 & 4) != 0 ? null : fileDownloadTrackerEntity);
        }

        public static /* synthetic */ Error copy$default(Error error, CacheDataValidationType cacheDataValidationType, String str, FileDownloadTrackerEntity fileDownloadTrackerEntity, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                cacheDataValidationType = error.validationType;
            }
            if ((i10 & 2) != 0) {
                str = error.message;
            }
            if ((i10 & 4) != 0) {
                fileDownloadTrackerEntity = error.entity;
            }
            return error.copy(cacheDataValidationType, str, fileDownloadTrackerEntity);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CacheDataValidationType getValidationType() {
            return this.validationType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final FileDownloadTrackerEntity getEntity() {
            return this.entity;
        }

        public final Error copy(CacheDataValidationType validationType, String message, FileDownloadTrackerEntity entity) {
            Intrinsics.checkNotNullParameter(validationType, "validationType");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(validationType, message, entity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return this.validationType == error.validationType && Intrinsics.areEqual(this.message, error.message) && Intrinsics.areEqual(this.entity, error.entity);
        }

        public final FileDownloadTrackerEntity getEntity() {
            return this.entity;
        }

        public final String getMessage() {
            return this.message;
        }

        public final CacheDataValidationType getValidationType() {
            return this.validationType;
        }

        public int hashCode() {
            int iHashCode = (this.message.hashCode() + (this.validationType.hashCode() * 31)) * 31;
            FileDownloadTrackerEntity fileDownloadTrackerEntity = this.entity;
            return iHashCode + (fileDownloadTrackerEntity == null ? 0 : fileDownloadTrackerEntity.hashCode());
        }

        public String toString() {
            return "Error(validationType=" + this.validationType + ", message=" + this.message + ", entity=" + this.entity + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(CacheDataValidationType validationType, String message, FileDownloadTrackerEntity fileDownloadTrackerEntity) {
            super(null);
            Intrinsics.checkNotNullParameter(validationType, "validationType");
            Intrinsics.checkNotNullParameter(message, "message");
            this.validationType = validationType;
            this.message = message;
            this.entity = fileDownloadTrackerEntity;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/network/download/utils/ValidationResult$Success;", "Lcom/paytm/network/download/utils/ValidationResult;", "data", "Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "<init>", "(Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;)V", "getData", "()Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Success extends ValidationResult {
        private final FileDownloadTrackerEntity data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(FileDownloadTrackerEntity data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public final FileDownloadTrackerEntity getData() {
            return this.data;
        }
    }

    public /* synthetic */ ValidationResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ValidationResult() {
    }
}
