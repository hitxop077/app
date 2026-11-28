package com.paytm.network.download.data_source.repository;

import com.paytm.network.download.data_source.database.FileDownloadTrackerDao;
import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$fileDownloadTrackerEntity$1", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
public final class FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$fileDownloadTrackerEntity$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super FileDownloadTrackerEntity>, Object> {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ FileDownloadCacheRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$fileDownloadTrackerEntity$1(FileDownloadCacheRepoImpl fileDownloadCacheRepoImpl, String str, String str2, Continuation<? super FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$fileDownloadTrackerEntity$1> continuation) {
        super(2, continuation);
        this.this$0 = fileDownloadCacheRepoImpl;
        this.$url = str;
        this.$cacheKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$fileDownloadTrackerEntity$1(this.this$0, this.$url, this.$cacheKey, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        FileDownloadTrackerDao fileDownloadTrackerDao = this.this$0.fileDownloadTrackerDao;
        String str = this.$url;
        String str2 = this.$cacheKey;
        this.label = 1;
        Object recordUsingUrl = fileDownloadTrackerDao.getRecordUsingUrl(str, str2, this);
        return recordUsingUrl == coroutine_suspended ? coroutine_suspended : recordUsingUrl;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super FileDownloadTrackerEntity> continuation) {
        return ((FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$fileDownloadTrackerEntity$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
