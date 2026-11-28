package com.paytm.network.download.domain.use_cases;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/paytm/network/download/domain/use_cases/SerializerUseCases;", "", "updateEntryInDatabase", "Lcom/paytm/network/download/domain/use_cases/UpdateEntryInDatabase;", "checkDataInCache", "Lcom/paytm/network/download/domain/use_cases/CheckDataInCache;", "deleteFileFromCache", "Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache;", "<init>", "(Lcom/paytm/network/download/domain/use_cases/UpdateEntryInDatabase;Lcom/paytm/network/download/domain/use_cases/CheckDataInCache;Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache;)V", "getUpdateEntryInDatabase", "()Lcom/paytm/network/download/domain/use_cases/UpdateEntryInDatabase;", "getCheckDataInCache", "()Lcom/paytm/network/download/domain/use_cases/CheckDataInCache;", "getDeleteFileFromCache", "()Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SerializerUseCases {
    private final CheckDataInCache checkDataInCache;
    private final DeleteFileFromCache deleteFileFromCache;
    private final UpdateEntryInDatabase updateEntryInDatabase;

    public SerializerUseCases(UpdateEntryInDatabase updateEntryInDatabase, CheckDataInCache checkDataInCache, DeleteFileFromCache deleteFileFromCache) {
        Intrinsics.checkNotNullParameter(updateEntryInDatabase, "updateEntryInDatabase");
        Intrinsics.checkNotNullParameter(checkDataInCache, "checkDataInCache");
        Intrinsics.checkNotNullParameter(deleteFileFromCache, "deleteFileFromCache");
        this.updateEntryInDatabase = updateEntryInDatabase;
        this.checkDataInCache = checkDataInCache;
        this.deleteFileFromCache = deleteFileFromCache;
    }

    public static /* synthetic */ SerializerUseCases copy$default(SerializerUseCases serializerUseCases, UpdateEntryInDatabase updateEntryInDatabase, CheckDataInCache checkDataInCache, DeleteFileFromCache deleteFileFromCache, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            updateEntryInDatabase = serializerUseCases.updateEntryInDatabase;
        }
        if ((i10 & 2) != 0) {
            checkDataInCache = serializerUseCases.checkDataInCache;
        }
        if ((i10 & 4) != 0) {
            deleteFileFromCache = serializerUseCases.deleteFileFromCache;
        }
        return serializerUseCases.copy(updateEntryInDatabase, checkDataInCache, deleteFileFromCache);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UpdateEntryInDatabase getUpdateEntryInDatabase() {
        return this.updateEntryInDatabase;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CheckDataInCache getCheckDataInCache() {
        return this.checkDataInCache;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeleteFileFromCache getDeleteFileFromCache() {
        return this.deleteFileFromCache;
    }

    public final SerializerUseCases copy(UpdateEntryInDatabase updateEntryInDatabase, CheckDataInCache checkDataInCache, DeleteFileFromCache deleteFileFromCache) {
        Intrinsics.checkNotNullParameter(updateEntryInDatabase, "updateEntryInDatabase");
        Intrinsics.checkNotNullParameter(checkDataInCache, "checkDataInCache");
        Intrinsics.checkNotNullParameter(deleteFileFromCache, "deleteFileFromCache");
        return new SerializerUseCases(updateEntryInDatabase, checkDataInCache, deleteFileFromCache);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SerializerUseCases)) {
            return false;
        }
        SerializerUseCases serializerUseCases = (SerializerUseCases) other;
        return Intrinsics.areEqual(this.updateEntryInDatabase, serializerUseCases.updateEntryInDatabase) && Intrinsics.areEqual(this.checkDataInCache, serializerUseCases.checkDataInCache) && Intrinsics.areEqual(this.deleteFileFromCache, serializerUseCases.deleteFileFromCache);
    }

    public final CheckDataInCache getCheckDataInCache() {
        return this.checkDataInCache;
    }

    public final DeleteFileFromCache getDeleteFileFromCache() {
        return this.deleteFileFromCache;
    }

    public final UpdateEntryInDatabase getUpdateEntryInDatabase() {
        return this.updateEntryInDatabase;
    }

    public int hashCode() {
        return this.deleteFileFromCache.hashCode() + ((this.checkDataInCache.hashCode() + (this.updateEntryInDatabase.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "SerializerUseCases(updateEntryInDatabase=" + this.updateEntryInDatabase + ", checkDataInCache=" + this.checkDataInCache + ", deleteFileFromCache=" + this.deleteFileFromCache + ")";
    }
}
