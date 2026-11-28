package com.paytm.network.download;

import com.paytm.network.download.domain.model.ValidationRequest;
import com.paytm.network.download.domain.use_cases.CheckDataInCache;
import com.paytm.network.download.utils.ValidationResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.network.download.FileDownloadSerializer$getFileFromCache$1", f = "FileDownloadSerializer.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
public final class FileDownloadSerializer$getFileFromCache$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super String>, Object> {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ FileDownloadSerializer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileDownloadSerializer$getFileFromCache$1(FileDownloadSerializer fileDownloadSerializer, String str, String str2, Continuation<? super FileDownloadSerializer$getFileFromCache$1> continuation) {
        super(2, continuation);
        this.this$0 = fileDownloadSerializer;
        this.$url = str;
        this.$cacheKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileDownloadSerializer$getFileFromCache$1(this.this$0, this.$url, this.$cacheKey, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            CheckDataInCache checkDataInCache = this.this$0.serializerUseCases.getCheckDataInCache();
            ValidationRequest validationRequest = new ValidationRequest(this.$url, this.$cacheKey, false);
            this.label = 1;
            obj = checkDataInCache.invoke(validationRequest, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ValidationResult validationResult = (ValidationResult) obj;
        if (validationResult instanceof ValidationResult.Success) {
            return ((ValidationResult.Success) validationResult).getData().getFilePath();
        }
        if (validationResult instanceof ValidationResult.Error) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
        return ((FileDownloadSerializer$getFileFromCache$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
