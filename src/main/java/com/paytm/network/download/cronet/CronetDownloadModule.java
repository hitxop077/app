package com.paytm.network.download.cronet;

import com.paytm.network.CJRVolley;
import com.paytm.network.cronet.PaytmCronet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.chromium.net.CronetEngine;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000f\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/paytm/network/download/cronet/CronetDownloadModule;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "cronetEngine", "Lkotlin/Lazy;", "Lorg/chromium/net/CronetEngine;", "fileDownloadExecutor", "Ljava/util/concurrent/ExecutorService;", "getFileDownloadExecutor", "()Lkotlin/Lazy;", "downloadThreadPool", "getDownloadThreadPool", "getCronetEngine", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetDownloadModule {
    private static final String TAG = "CronetDownloadModule";
    public static final CronetDownloadModule INSTANCE = new CronetDownloadModule();
    private static Lazy<? extends CronetEngine> cronetEngine = LazyKt.lazy(new Function0() { // from class: com.paytm.network.download.cronet.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CronetDownloadModule.cronetEngine$lambda$0();
        }
    });
    private static final Lazy<ExecutorService> fileDownloadExecutor = LazyKt.lazy(new Function0() { // from class: com.paytm.network.download.cronet.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CronetDownloadModule.fileDownloadExecutor$lambda$1();
        }
    });
    private static final Lazy<ExecutorService> downloadThreadPool = LazyKt.lazy(new Function0() { // from class: com.paytm.network.download.cronet.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CronetDownloadModule.downloadThreadPool$lambda$2();
        }
    });

    private CronetDownloadModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CronetEngine cronetEngine$lambda$0() {
        CJRVolley.getTimeDiffFromStart();
        CronetEngine cronetEngineCreateCronetEngine$networkmodule_release = PaytmCronet.INSTANCE.createCronetEngine$networkmodule_release(PaytmCronet.CronetEngineType.FILE_DOWNLOAD_MANAGER);
        CJRVolley.getTimeDiffFromStart();
        return cronetEngineCreateCronetEngine$networkmodule_release;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExecutorService downloadThreadPool$lambda$2() {
        return Executors.newFixedThreadPool(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExecutorService fileDownloadExecutor$lambda$1() {
        return Executors.newFixedThreadPool(1);
    }

    public final CronetEngine getCronetEngine() {
        return cronetEngine.getValue();
    }

    public final Lazy<ExecutorService> getDownloadThreadPool() {
        return downloadThreadPool;
    }

    public final Lazy<ExecutorService> getFileDownloadExecutor() {
        return fileDownloadExecutor;
    }
}
