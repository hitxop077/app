package com.paytm.network.download;

import com.paytm.network.download.domain.use_cases.SerializerUseCases;
import com.paytm.network.download.domain.use_cases.UpdateEntryInDatabase;
import com.paytm.network.download.utils.CacheDataValidationType;
import com.paytm.network.download.utils.RequestQueueManager;
import com.paytm.network.download.utils.ValidationResult;
import com.paytm.network.utils.CommonRequestUtils;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 42\u00020\u0001:\u00014B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001d\u0010!J#\u0010$\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\b\"\u0010#J\u001d\u0010'\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b)\u0010\u0018J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b+\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/paytm/network/download/FileDownloadSerializer;", "Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/network/download/utils/RequestQueueManager;", "requestQueueManager", "Lcom/paytm/network/download/domain/use_cases/SerializerUseCases;", "serializerUseCases", "Lkotlinx/coroutines/UjGBKKw;", "dispatcher", "<init>", "(Lcom/paytm/network/download/utils/RequestQueueManager;Lcom/paytm/network/download/domain/use_cases/SerializerUseCases;Lkotlinx/coroutines/UjGBKKw;)V", "Lcom/paytm/network/download/FileDownloadRequest;", "request", "Lcom/paytm/network/download/utils/ValidationResult$Success;", "result", "", "handleSuccessResult", "(Lcom/paytm/network/download/FileDownloadRequest;Lcom/paytm/network/download/utils/ValidationResult$Success;)V", "Lcom/paytm/network/download/utils/ValidationResult$Error;", "handleErrorResult", "(Lcom/paytm/network/download/FileDownloadRequest;Lcom/paytm/network/download/utils/ValidationResult$Error;)V", "Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "createFileDownloadResponse", "(Lcom/paytm/network/download/utils/ValidationResult$Success;)Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "initiateDownload$networkmodule_release", "(Lcom/paytm/network/download/FileDownloadRequest;)V", "initiateDownload", "", "url", "cacheKey", "deleteFileFromCache$networkmodule_release", "(Ljava/lang/String;Ljava/lang/String;)V", "deleteFileFromCache", "filePath", "(Ljava/lang/String;)V", "getFileFromCache$networkmodule_release", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getFileFromCache", "Lcom/paytm/network/download/BaseResponse;", "response", "updateDataInDb", "(Lcom/paytm/network/download/FileDownloadRequest;Lcom/paytm/network/download/BaseResponse;)V", "cancelRequest$networkmodule_release", "cancelRequest", "finishRequest$networkmodule_release", "finishRequest", "Lcom/paytm/network/download/utils/RequestQueueManager;", "Lcom/paytm/network/download/domain/use_cases/SerializerUseCases;", "Lkotlinx/coroutines/UjGBKKw;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownloadSerializer implements QLaNltKD {
    private static final String TAG = "FileDownloadSerializer";
    private UjGBKKw dispatcher;
    private final RequestQueueManager requestQueueManager;
    private final SerializerUseCases serializerUseCases;

    /* JADX INFO: renamed from: com.paytm.network.download.FileDownloadSerializer$updateDataInDb$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.download.FileDownloadSerializer$updateDataInDb$1", f = "FileDownloadSerializer.kt", i = {}, l = {SFConstants.STATIC_COMBO_48_RATIO_WIDTH}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ FileDownloadRequest $request;
        final /* synthetic */ BaseResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FileDownloadRequest fileDownloadRequest, BaseResponse baseResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$request = fileDownloadRequest;
            this.$response = baseResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileDownloadSerializer.this.new AnonymousClass1(this.$request, this.$response, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UpdateEntryInDatabase updateEntryInDatabase = FileDownloadSerializer.this.serializerUseCases.getUpdateEntryInDatabase();
                FileDownloadRequest fileDownloadRequest = this.$request;
                BaseResponse baseResponse = this.$response;
                this.label = 1;
                if (updateEntryInDatabase.invoke$networkmodule_release(fileDownloadRequest, baseResponse, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public FileDownloadSerializer(RequestQueueManager requestQueueManager, SerializerUseCases serializerUseCases, UjGBKKw dispatcher) {
        Intrinsics.checkNotNullParameter(requestQueueManager, "requestQueueManager");
        Intrinsics.checkNotNullParameter(serializerUseCases, "serializerUseCases");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.requestQueueManager = requestQueueManager;
        this.serializerUseCases = serializerUseCases;
        this.dispatcher = dispatcher;
    }

    private final BaseResponse.FileDownloadResponse createFileDownloadResponse(ValidationResult.Success result) {
        HashMap map = new HashMap();
        map.put(CommonRequestUtils.CACHE_CONTROL_HEADER, CollectionsKt.listOf("max-age=" + ((System.currentTimeMillis() - result.getData().getExpiryTime()) / ((long) 60000))));
        map.put("Content-Length", CollectionsKt.listOf(String.valueOf(result.getData().getTotalBytes())));
        BaseResponse.FileDownloadResponse fileDownloadResponse = new BaseResponse.FileDownloadResponse(200, map);
        fileDownloadResponse.setCached$networkmodule_release(true);
        String filePath = result.getData().getFilePath();
        if (filePath != null) {
            fileDownloadResponse.setResponseDestinationPath$networkmodule_release(filePath);
        }
        return fileDownloadResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleErrorResult(FileDownloadRequest request, ValidationResult.Error result) {
        CacheDataValidationType validationType = result.getValidationType();
        result.getMessage();
        Objects.toString(validationType);
        request.setDownloadReason$networkmodule_release(result.getValidationType());
        request.setFileDownloadEntity$networkmodule_release(result.getEntity());
        this.requestQueueManager.addRequest(request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccessResult(FileDownloadRequest request, ValidationResult.Success result) {
        result.getData().getFilePath();
        request.getResponseListener().onSuccess(createFileDownloadResponse(result));
        this.requestQueueManager.finishRequest(request);
    }

    public final void cancelRequest$networkmodule_release(FileDownloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.requestQueueManager.cancelRequest(request);
    }

    public final void deleteFileFromCache$networkmodule_release(String url, String cacheKey) {
        Intrinsics.checkNotNullParameter(url, "url");
        Lx1jI.zDWsfFRp(this, null, null, new FileDownloadSerializer$deleteFileFromCache$1(this, url, cacheKey, null), 3, null);
    }

    public final void finishRequest$networkmodule_release(FileDownloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.requestQueueManager.finishRequest(request);
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.dispatcher;
    }

    public final String getFileFromCache$networkmodule_release(String url, String cacheKey) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            return (String) HicDZW.ivfTYNl(getCoroutineContext(), new FileDownloadSerializer$getFileFromCache$1(this, url, cacheKey, null));
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }

    public final void initiateDownload$networkmodule_release(FileDownloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Objects.toString(request);
        Lx1jI.zDWsfFRp(this, null, null, new FileDownloadSerializer$initiateDownload$1(this, request, null), 3, null);
    }

    public final void updateDataInDb(FileDownloadRequest request, BaseResponse response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Lx1jI.zDWsfFRp(this, null, null, new AnonymousClass1(request, response, null), 3, null);
    }

    public final void deleteFileFromCache$networkmodule_release(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Lx1jI.zDWsfFRp(this, null, null, new FileDownloadSerializer$deleteFileFromCache$2(this, filePath, null), 3, null);
    }

    public /* synthetic */ FileDownloadSerializer(RequestQueueManager requestQueueManager, SerializerUseCases serializerUseCases, UjGBKKw ujGBKKw, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(requestQueueManager, serializerUseCases, (i10 & 4) != 0 ? Q5YIo.aXYSYCVY() : ujGBKKw);
    }
}
