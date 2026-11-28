package com.paytm.network.download.data_source.repository;

import com.paytm.network.download.data_source.database.FileDownloadTrackerDao;
import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import java.util.List;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingLRUStrategy$data$1", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
public final class FileDownloadCacheRepoImpl$deleteFileDataUsingLRUStrategy$data$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super List<? extends FileDownloadTrackerEntity>>, Object> {
    int label;
    final /* synthetic */ FileDownloadCacheRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileDownloadCacheRepoImpl$deleteFileDataUsingLRUStrategy$data$1(FileDownloadCacheRepoImpl fileDownloadCacheRepoImpl, Continuation<? super FileDownloadCacheRepoImpl$deleteFileDataUsingLRUStrategy$data$1> continuation) {
        super(2, continuation);
        this.this$0 = fileDownloadCacheRepoImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileDownloadCacheRepoImpl$deleteFileDataUsingLRUStrategy$data$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<? extends FileDownloadTrackerEntity>> continuation) {
        return invoke2(qLaNltKD, (Continuation<? super List<FileDownloadTrackerEntity>>) continuation);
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
        this.label = 1;
        Object recordArrangedByLastAccessedAt = fileDownloadTrackerDao.getRecordArrangedByLastAccessedAt(this);
        return recordArrangedByLastAccessedAt == coroutine_suspended ? coroutine_suspended : recordArrangedByLastAccessedAt;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(QLaNltKD qLaNltKD, Continuation<? super List<FileDownloadTrackerEntity>> continuation) {
        return ((FileDownloadCacheRepoImpl$deleteFileDataUsingLRUStrategy$data$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
