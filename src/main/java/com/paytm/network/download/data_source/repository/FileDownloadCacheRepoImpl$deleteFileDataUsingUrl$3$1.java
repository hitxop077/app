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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)I"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$3$1", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
public final class FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$3$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Integer>, Object> {
    final /* synthetic */ FileDownloadTrackerEntity $it;
    int label;
    final /* synthetic */ FileDownloadCacheRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$3$1(FileDownloadCacheRepoImpl fileDownloadCacheRepoImpl, FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$3$1> continuation) {
        super(2, continuation);
        this.this$0 = fileDownloadCacheRepoImpl;
        this.$it = fileDownloadTrackerEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$3$1(this.this$0, this.$it, continuation);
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
        FileDownloadTrackerEntity fileDownloadTrackerEntity = this.$it;
        this.label = 1;
        Object objDelete = fileDownloadTrackerDao.delete(fileDownloadTrackerEntity, this);
        return objDelete == coroutine_suspended ? coroutine_suspended : objDelete;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
        return ((FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$3$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
