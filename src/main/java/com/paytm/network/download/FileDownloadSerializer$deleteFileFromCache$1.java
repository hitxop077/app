package com.paytm.network.download;

import com.paytm.network.download.domain.use_cases.DeleteFileFromCache;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.network.download.FileDownloadSerializer$deleteFileFromCache$1", f = "FileDownloadSerializer.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
public final class FileDownloadSerializer$deleteFileFromCache$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ FileDownloadSerializer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileDownloadSerializer$deleteFileFromCache$1(FileDownloadSerializer fileDownloadSerializer, String str, String str2, Continuation<? super FileDownloadSerializer$deleteFileFromCache$1> continuation) {
        super(2, continuation);
        this.this$0 = fileDownloadSerializer;
        this.$url = str;
        this.$cacheKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileDownloadSerializer$deleteFileFromCache$1(this.this$0, this.$url, this.$cacheKey, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            DeleteFileFromCache deleteFileFromCache = this.this$0.serializerUseCases.getDeleteFileFromCache();
            DeleteFileFromCache.FileDeletionType.ByUrl byUrl = new DeleteFileFromCache.FileDeletionType.ByUrl(this.$url, this.$cacheKey);
            this.label = 1;
            if (deleteFileFromCache.invoke(byUrl, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((FileDownloadSerializer$deleteFileFromCache$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
