package com.paytm.network.download;

import com.paytm.network.NetworkModuleProvider;
import com.paytm.network.utils.NetworkModule;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.eventflux.EventType;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/paytm/network/download/FileDownload;", "Lcom/paytm/network/download/IBaseFileDownload;", "request", "Lcom/paytm/network/download/FileDownloadRequest;", "<init>", "(Lcom/paytm/network/download/FileDownloadRequest;)V", "getRequest", "()Lcom/paytm/network/download/FileDownloadRequest;", "setRequest", "engine", "Lcom/paytm/network/download/DownloadEngine;", "startDownload", "", "cancelDownload", "", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownload implements IBaseFileDownload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DOWNLOAD_FAILED = "DOWNLOAD FAILED";
    private static final String DOWNLOAD_SUCCESS = "DOWNLOAD SUCCESSFUL";
    private static final String TAG = "FileDownload";
    private DownloadEngine engine;
    private FileDownloadRequest request;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0005J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/paytm/network/download/FileDownload$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "DOWNLOAD_SUCCESS", "DOWNLOAD_FAILED", "sendError", "", "request", "Lcom/paytm/network/download/FileDownloadRequest;", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytm/network/download/BaseResponse$FileDownloadError;", "sendSuccess", "response", "Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "deleteFile", "url", "cacheKey", "filePath", "getFilePath", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void deleteFile(String url, String cacheKey) throws IllegalArgumentException {
            Intrinsics.checkNotNullParameter(url, "url");
            if (StringsKt.isBlank(url)) {
                throw new IllegalArgumentException("Url is empty or blank");
            }
            FileDownloadManager.INSTANCE.getFileDownloadSerializer$networkmodule_release().deleteFileFromCache$networkmodule_release(url, cacheKey);
        }

        public final String getFilePath(String url, String cacheKey) {
            Intrinsics.checkNotNullParameter(url, "url");
            if (StringsKt.isBlank(url)) {
                throw new IllegalArgumentException("Url is empty or blank");
            }
            return FileDownloadManager.INSTANCE.getFileDownloadSerializer$networkmodule_release().getFileFromCache$networkmodule_release(url, cacheKey);
        }

        public final void sendError(FileDownloadRequest request, BaseResponse.FileDownloadError error) {
            NetworkModuleProvider provider;
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(error, "error");
            request.getResponseListener().onFailed(error);
            EventType eventFluxEventType = request.getEventFluxEventType();
            if (eventFluxEventType != null && (provider = NetworkModule.getProvider()) != null) {
                String finalUrl = request.getFinalUrl();
                BaseResponse.FileDownloadResponse networkDownloadResponse = error.getNetworkDownloadResponse();
                provider.sendFileDownloadEvent(eventFluxEventType, finalUrl, FileDownload.DOWNLOAD_FAILED, networkDownloadResponse != null ? Integer.valueOf(networkDownloadResponse.getStatusCode()) : null);
            }
            FileDownloadManager fileDownloadManager = FileDownloadManager.INSTANCE;
            fileDownloadManager.getFileDownloadSerializer$networkmodule_release().finishRequest$networkmodule_release(request);
            fileDownloadManager.getFileDownloadSerializer$networkmodule_release().updateDataInDb(request, error);
        }

        public final void sendSuccess(FileDownloadRequest request, BaseResponse.FileDownloadResponse response) {
            NetworkModuleProvider provider;
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(response, "response");
            request.getResponseListener().onSuccess(response);
            EventType eventFluxEventType = request.getEventFluxEventType();
            if (eventFluxEventType != null && (provider = NetworkModule.getProvider()) != null) {
                provider.sendFileDownloadEvent(eventFluxEventType, request.getFinalUrl(), FileDownload.DOWNLOAD_SUCCESS, Integer.valueOf(response.getStatusCode()));
            }
            FileDownloadManager fileDownloadManager = FileDownloadManager.INSTANCE;
            fileDownloadManager.getFileDownloadSerializer$networkmodule_release().finishRequest$networkmodule_release(request);
            fileDownloadManager.getFileDownloadSerializer$networkmodule_release().updateDataInDb(request, response);
        }

        private Companion() {
        }

        public final void deleteFile(String filePath) throws IllegalArgumentException {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            if (!StringsKt.isBlank(filePath)) {
                FileDownloadManager.INSTANCE.getFileDownloadSerializer$networkmodule_release().deleteFileFromCache$networkmodule_release(filePath);
                return;
            }
            throw new IllegalArgumentException("filePath is empty or blank");
        }
    }

    public FileDownload(FileDownloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
        this.engine = DownloadEngine.CRONET;
    }

    @Override // com.paytm.network.download.IBaseFileDownload
    public boolean cancelDownload() {
        FileDownloadManager.INSTANCE.getFileDownloadSerializer$networkmodule_release().cancelRequest$networkmodule_release(this.request);
        return true;
    }

    public final FileDownloadRequest getRequest() {
        return this.request;
    }

    public final void setRequest(FileDownloadRequest fileDownloadRequest) {
        Intrinsics.checkNotNullParameter(fileDownloadRequest, "<set-?>");
        this.request = fileDownloadRequest;
    }

    @Override // com.paytm.network.download.IBaseFileDownload
    public long startDownload() {
        this.request.setEngine$networkmodule_release(this.engine);
        FileDownloadManager.INSTANCE.getFileDownloadSerializer$networkmodule_release().initiateDownload$networkmodule_release(this.request);
        return 1L;
    }
}
