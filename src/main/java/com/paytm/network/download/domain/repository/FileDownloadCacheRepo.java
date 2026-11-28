package com.paytm.network.download.domain.repository;

import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0002\u0010\rJ\"\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H¦@¢\u0006\u0002\u0010\u0014J \u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H¦@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/paytm/network/download/domain/repository/FileDownloadCacheRepo;", "", "deleteExpiredFileData", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOccupiedSpace", "deleteFileDataUsingLRUStrategy", "requiredSize", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFileData", "", "fileDownloadTrackerEntity", "Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "(Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertFileData", "deleteFileDataUsingUrl", "getFileEntity", "url", "", "cacheKey", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFileDataUsingFilePath", "filePath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FileDownloadCacheRepo {
    Object deleteExpiredFileData(Continuation<? super Long> continuation);

    Object deleteFileDataUsingFilePath(String str, Continuation<? super Unit> continuation);

    Object deleteFileDataUsingLRUStrategy(long j10, Continuation<? super Long> continuation);

    Object deleteFileDataUsingUrl(FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Unit> continuation);

    Object deleteFileDataUsingUrl(String str, String str2, Continuation<? super Unit> continuation);

    Object getFileEntity(String str, String str2, Continuation<? super FileDownloadTrackerEntity> continuation);

    Object getOccupiedSpace(Continuation<? super Long> continuation);

    Object insertFileData(FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Unit> continuation);

    Object updateFileData(FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Unit> continuation);
}
