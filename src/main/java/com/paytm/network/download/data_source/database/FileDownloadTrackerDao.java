package com.paytm.network.download.data_source.database;

import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import com.paytm.network.download.utils.FileDownloadStatus;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0016\u0010\n\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u001c\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH§@¢\u0006\u0002\u0010\u000eJ \u0010\n\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H§@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0015J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H§@¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001bH§@¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001fH§@¢\u0006\u0002\u0010 J\u001e\u0010!\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001fH§@¢\u0006\u0002\u0010 J \u0010%\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\b\b\u0002\u0010&\u001a\u00020\u001fH§@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rH§@¢\u0006\u0002\u0010)J\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\u0006\u0010+\u001a\u00020\u001fH§@¢\u0006\u0002\u0010'J\u000e\u0010,\u001a\u00020\u001fH§@¢\u0006\u0002\u0010)¨\u0006-"}, d2 = {"Lcom/paytm/network/download/data_source/database/FileDownloadTrackerDao;", "", "insert", "", TooltipItemAddressModel.TYPE_ITEM, "Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "(Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFileData", "", "entity", SFConstants.DELETE_ITEM, "deleteGivenList", "items", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "", "cacheKey", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRecord", "filePath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecordUsingUrl", "getRecordUsingPath", "updateStatus", AddMoneyConstants.KEY_UID, "status", "Lcom/paytm/network/download/utils/FileDownloadStatus;", "(ILcom/paytm/network/download/utils/FileDownloadStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateLastAccessedAt", "lastAccessedAt", "", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFilePath", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTotalBytes", "totalBytes", "findExpiredRecords", "currentTime", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecordArrangedByLastAccessedAt", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecordsLimitedByTotalBytes", "totalByteLimit", "getOccupiedSpace", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FileDownloadTrackerDao {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object findExpiredRecords$default(FileDownloadTrackerDao fileDownloadTrackerDao, long j10, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findExpiredRecords");
            }
            if ((i10 & 1) != 0) {
                j10 = System.currentTimeMillis();
            }
            return fileDownloadTrackerDao.findExpiredRecords(j10, continuation);
        }
    }

    Object delete(FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Integer> continuation);

    Object delete(String str, String str2, Continuation<? super Integer> continuation);

    Object deleteGivenList(List<FileDownloadTrackerEntity> list, Continuation<? super Integer> continuation);

    Object deleteRecord(String str, Continuation<? super Unit> continuation);

    Object findExpiredRecords(long j10, Continuation<? super List<FileDownloadTrackerEntity>> continuation);

    Object getOccupiedSpace(Continuation<? super Long> continuation);

    Object getRecordArrangedByLastAccessedAt(Continuation<? super List<FileDownloadTrackerEntity>> continuation);

    Object getRecordUsingPath(String str, Continuation<? super FileDownloadTrackerEntity> continuation);

    Object getRecordUsingUrl(String str, String str2, Continuation<? super FileDownloadTrackerEntity> continuation);

    Object getRecordsLimitedByTotalBytes(long j10, Continuation<? super List<FileDownloadTrackerEntity>> continuation);

    Object insert(FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Unit> continuation);

    Object updateFileData(FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Integer> continuation);

    Object updateFilePath(int i10, String str, Continuation<? super Unit> continuation);

    Object updateLastAccessedAt(int i10, long j10, Continuation<? super Unit> continuation);

    Object updateStatus(int i10, FileDownloadStatus fileDownloadStatus, Continuation<? super Integer> continuation);

    Object updateTotalBytes(int i10, long j10, Continuation<? super Unit> continuation);
}
