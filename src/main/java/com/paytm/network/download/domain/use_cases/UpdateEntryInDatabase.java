package com.paytm.network.download.domain.use_cases;

import com.paytm.network.download.BaseResponse;
import com.paytm.network.download.FileDownloadRequest;
import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import com.paytm.network.download.domain.repository.FileDownloadCacheRepo;
import com.paytm.network.download.utils.CacheDataValidationType;
import com.paytm.network.download.utils.FileDownloadStatus;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0080B¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u0014J.\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u0019J.\u0010\u001a\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u0019J.\u0010\u001b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u0019J\u0018\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/paytm/network/download/domain/use_cases/UpdateEntryInDatabase;", "", "fileDownloadCacheRepository", "Lcom/paytm/network/download/domain/repository/FileDownloadCacheRepo;", "makeSpaceForFile", "Lcom/paytm/network/download/domain/use_cases/MakeFileSpace;", "<init>", "(Lcom/paytm/network/download/domain/repository/FileDownloadCacheRepo;Lcom/paytm/network/download/domain/use_cases/MakeFileSpace;)V", "invoke", "", "request", "Lcom/paytm/network/download/FileDownloadRequest;", "response", "Lcom/paytm/network/download/BaseResponse;", "invoke$networkmodule_release", "(Lcom/paytm/network/download/FileDownloadRequest;Lcom/paytm/network/download/BaseResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleFileDownloadResponse", "Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "(Lcom/paytm/network/download/FileDownloadRequest;Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleFileDownloadError", "(Lcom/paytm/network/download/FileDownloadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertNewEntry", "currentTime", "", "expiryTime", "(Lcom/paytm/network/download/FileDownloadRequest;Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateExistingEntry", "handleForceDownload", "calculateExpiryTime", "maxAge", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateEntryInDatabase {
    private static final String TAG = "UpdateEntryInDatabase";
    private final FileDownloadCacheRepo fileDownloadCacheRepository;
    private final MakeFileSpace makeSpaceForFile;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CacheDataValidationType.values().length];
            try {
                iArr[CacheDataValidationType.NO_ENTRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CacheDataValidationType.FILE_EXPIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CacheDataValidationType.STATUS_IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CacheDataValidationType.INVALID_FILE_PATH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CacheDataValidationType.FORCE_DOWNLOAD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.domain.use_cases.UpdateEntryInDatabase$handleFileDownloadResponse$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.domain.use_cases.UpdateEntryInDatabase", f = "UpdateEntryInDatabase.kt", i = {0, 0, 0, 0, 0}, l = {67, 70, 80, 87}, m = "handleFileDownloadResponse", n = {"this", "request", "response", "currentTime", "expiryTime"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdateEntryInDatabase.this.handleFileDownloadResponse(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.domain.use_cases.UpdateEntryInDatabase$handleForceDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.domain.use_cases.UpdateEntryInDatabase", f = "UpdateEntryInDatabase.kt", i = {0, 0, 0, 0, 0}, l = {184, 186}, m = "handleForceDownload", n = {"this", "request", "response", "currentTime", "expiryTime"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1"})
    public static final class C24441 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C24441(Continuation<? super C24441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdateEntryInDatabase.this.handleForceDownload(null, null, 0L, 0L, this);
        }
    }

    public UpdateEntryInDatabase(FileDownloadCacheRepo fileDownloadCacheRepository, MakeFileSpace makeSpaceForFile) {
        Intrinsics.checkNotNullParameter(fileDownloadCacheRepository, "fileDownloadCacheRepository");
        Intrinsics.checkNotNullParameter(makeSpaceForFile, "makeSpaceForFile");
        this.fileDownloadCacheRepository = fileDownloadCacheRepository;
        this.makeSpaceForFile = makeSpaceForFile;
    }

    private final long calculateExpiryTime(long currentTime, long maxAge) {
        return (maxAge * ((long) 1000)) + currentTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleFileDownloadError(FileDownloadRequest fileDownloadRequest, Continuation<? super Unit> continuation) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[fileDownloadRequest.getDownloadReason$networkmodule_release().ordinal()];
        if (i10 != 2 && i10 != 4) {
            return Unit.INSTANCE;
        }
        Object objDeleteFileDataUsingUrl = this.fileDownloadCacheRepository.deleteFileDataUsingUrl(fileDownloadRequest.getFileDownloadEntity$networkmodule_release(), continuation);
        return objDeleteFileDataUsingUrl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteFileDataUsingUrl : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c0, code lost:
    
        if (r3.handleForceDownload(r13, r15, r11, r8, r10) == r2) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00db, code lost:
    
        if (r3.updateExistingEntry(r4, r15, r11, r8, r10) == r2) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f0, code lost:
    
        if (r3.insertNewEntry(r13, r15, r11, r8, r10) == r2) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object handleFileDownloadResponse(com.paytm.network.download.FileDownloadRequest r17, com.paytm.network.download.BaseResponse.FileDownloadResponse r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.network.download.domain.use_cases.UpdateEntryInDatabase.handleFileDownloadResponse(com.paytm.network.download.FileDownloadRequest, com.paytm.network.download.BaseResponse$FileDownloadResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a6, code lost:
    
        if (r8 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ef, code lost:
    
        if (r1.insertFileData(r14, r6) == r7) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object handleForceDownload(com.paytm.network.download.FileDownloadRequest r33, com.paytm.network.download.BaseResponse.FileDownloadResponse r34, long r35, long r37, kotlin.coroutines.Continuation<? super kotlin.Unit> r39) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.network.download.domain.use_cases.UpdateEntryInDatabase.handleForceDownload(com.paytm.network.download.FileDownloadRequest, com.paytm.network.download.BaseResponse$FileDownloadResponse, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object insertNewEntry(FileDownloadRequest fileDownloadRequest, BaseResponse.FileDownloadResponse fileDownloadResponse, long j10, long j11, Continuation<? super Unit> continuation) {
        FileDownloadCacheRepo fileDownloadCacheRepo = this.fileDownloadCacheRepository;
        String strSubstringBefore$default = StringsKt.substringBefore$default(fileDownloadRequest.getFinalUrl(), "?", (String) null, 2, (Object) null);
        String cacheKey = fileDownloadRequest.getCacheKey();
        Long contentLength = fileDownloadResponse.getContentLength();
        Object objInsertFileData = fileDownloadCacheRepo.insertFileData(new FileDownloadTrackerEntity(null, strSubstringBefore$default, cacheKey, fileDownloadResponse.getResponseDesPath(), FileDownloadStatus.COMPLETED, j10, j10, j10, contentLength != null ? contentLength.longValue() : 0L, j11), continuation);
        return objInsertFileData == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertFileData : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateExistingEntry(FileDownloadRequest fileDownloadRequest, BaseResponse.FileDownloadResponse fileDownloadResponse, long j10, long j11, Continuation<? super Unit> continuation) {
        Objects.toString(fileDownloadRequest.getDownloadReason$networkmodule_release());
        FileDownloadTrackerEntity fileDownloadEntity$networkmodule_release = fileDownloadRequest.getFileDownloadEntity$networkmodule_release();
        if (fileDownloadEntity$networkmodule_release != null) {
            fileDownloadEntity$networkmodule_release.setFilePath(fileDownloadResponse.getResponseDesPath());
            fileDownloadEntity$networkmodule_release.setStatus(FileDownloadStatus.COMPLETED);
            fileDownloadEntity$networkmodule_release.setUpdatedAt(j10);
            fileDownloadEntity$networkmodule_release.setLastAccessedAt(j10);
            Long contentLength = fileDownloadResponse.getContentLength();
            fileDownloadEntity$networkmodule_release.setTotalBytes(contentLength != null ? contentLength.longValue() : 0L);
            fileDownloadEntity$networkmodule_release.setExpiryTime(j11);
            Object objUpdateFileData = this.fileDownloadCacheRepository.updateFileData(fileDownloadEntity$networkmodule_release, continuation);
            if (objUpdateFileData == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objUpdateFileData;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke$networkmodule_release(FileDownloadRequest fileDownloadRequest, BaseResponse baseResponse, Continuation<? super Unit> continuation) {
        if (baseResponse instanceof BaseResponse.FileDownloadResponse) {
            Object objHandleFileDownloadResponse = handleFileDownloadResponse(fileDownloadRequest, (BaseResponse.FileDownloadResponse) baseResponse, continuation);
            return objHandleFileDownloadResponse == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleFileDownloadResponse : Unit.INSTANCE;
        }
        if (!(baseResponse instanceof BaseResponse.FileDownloadError)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objHandleFileDownloadError = handleFileDownloadError(fileDownloadRequest, continuation);
        return objHandleFileDownloadError == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleFileDownloadError : Unit.INSTANCE;
    }

    public /* synthetic */ UpdateEntryInDatabase(FileDownloadCacheRepo fileDownloadCacheRepo, MakeFileSpace makeFileSpace, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fileDownloadCacheRepo, (i10 & 2) != 0 ? new MakeFileSpace(fileDownloadCacheRepo) : makeFileSpace);
    }
}
