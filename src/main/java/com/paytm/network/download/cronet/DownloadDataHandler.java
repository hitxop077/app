package com.paytm.network.download.cronet;

import com.paytm.network.download.BaseResponse;
import com.paytm.network.download.FileDownloadRequest;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.RNKsLmd;
import org.chromium.net.RequestFinishedInfo;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/paytm/network/download/cronet/DownloadDataHandler;", "", "Lcom/paytm/network/download/FileDownloadRequest;", "request", "Lkotlinx/coroutines/flow/AliKj1I;", "Lcom/paytm/network/download/BaseResponse;", "fileDownloadReceiveCallback", "Lorg/chromium/net/RequestFinishedInfo;", "fileDownloadInfoCallback", "", "retryCount", "<init>", "(Lcom/paytm/network/download/FileDownloadRequest;Lkotlinx/coroutines/flow/AliKj1I;Lkotlinx/coroutines/flow/AliKj1I;I)V", "", "waitForDownloadToFinishAndLogOnHawkeye", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/network/download/FileDownloadRequest;", "Lkotlinx/coroutines/flow/AliKj1I;", "getFileDownloadReceiveCallback", "()Lkotlinx/coroutines/flow/AliKj1I;", "getFileDownloadInfoCallback", "I", "getRetryCount", "()I", "setRetryCount", "(I)V", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadDataHandler {
    private final AliKj1I fileDownloadInfoCallback;
    private final AliKj1I fileDownloadReceiveCallback;
    private final FileDownloadRequest request;
    private int retryCount;

    /* JADX INFO: renamed from: com.paytm.network.download.cronet.DownloadDataHandler$waitForDownloadToFinishAndLogOnHawkeye$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/paytm/network/download/BaseResponse;", "Lorg/chromium/net/RequestFinishedInfo;", "data", SFMiYa.KEY_SEATS_INFO}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.cronet.DownloadDataHandler$waitForDownloadToFinishAndLogOnHawkeye$2", f = "DownloadDataHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<BaseResponse, RequestFinishedInfo, Continuation<? super Pair<? extends BaseResponse, ? extends RequestFinishedInfo>>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(BaseResponse baseResponse, RequestFinishedInfo requestFinishedInfo, Continuation<? super Pair<? extends BaseResponse, ? extends RequestFinishedInfo>> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = baseResponse;
            anonymousClass2.L$1 = requestFinishedInfo;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new Pair((BaseResponse) this.L$0, (RequestFinishedInfo) this.L$1);
        }
    }

    public DownloadDataHandler(FileDownloadRequest request, AliKj1I fileDownloadReceiveCallback, AliKj1I fileDownloadInfoCallback, int i10) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(fileDownloadReceiveCallback, "fileDownloadReceiveCallback");
        Intrinsics.checkNotNullParameter(fileDownloadInfoCallback, "fileDownloadInfoCallback");
        this.request = request;
        this.fileDownloadReceiveCallback = fileDownloadReceiveCallback;
        this.fileDownloadInfoCallback = fileDownloadInfoCallback;
        this.retryCount = i10;
    }

    public final AliKj1I getFileDownloadInfoCallback() {
        return this.fileDownloadInfoCallback;
    }

    public final AliKj1I getFileDownloadReceiveCallback() {
        return this.fileDownloadReceiveCallback;
    }

    public final int getRetryCount() {
        return this.retryCount;
    }

    public final void setRetryCount(int i10) {
        this.retryCount = i10;
    }

    public final Object waitForDownloadToFinishAndLogOnHawkeye(Continuation<? super Unit> continuation) {
        Object objCollect = Lx1jI.q1ORKN(this.fileDownloadReceiveCallback, this.fileDownloadInfoCallback, new AnonymousClass2(null)).collect(new JQAVH() { // from class: com.paytm.network.download.cronet.DownloadDataHandler.waitForDownloadToFinishAndLogOnHawkeye.3
            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Pair<? extends BaseResponse, ? extends RequestFinishedInfo>) obj, (Continuation<? super Unit>) continuation2);
            }

            public final Object emit(Pair<? extends BaseResponse, ? extends RequestFinishedInfo> pair, Continuation<? super Unit> continuation2) {
                BaseResponse first = pair.getFirst();
                RequestFinishedInfo second = pair.getSecond();
                Objects.toString(first);
                Objects.toString(second);
                CronetHawkeyeLogger.INSTANCE.uploadDataLog(pair.getFirst(), pair.getSecond(), DownloadDataHandler.this.request, DownloadDataHandler.this.getRetryCount());
                return Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public /* synthetic */ DownloadDataHandler(FileDownloadRequest fileDownloadRequest, AliKj1I aliKj1I, AliKj1I aliKj1I2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fileDownloadRequest, (i11 & 2) != 0 ? RNKsLmd.aXYSYCVY(0, 1, null, 5, null) : aliKj1I, (i11 & 4) != 0 ? RNKsLmd.aXYSYCVY(0, 1, null, 5, null) : aliKj1I2, (i11 & 8) != 0 ? 0 : i10);
    }
}
