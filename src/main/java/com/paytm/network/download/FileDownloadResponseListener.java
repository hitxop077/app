package com.paytm.network.download;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/paytm/network/download/FileDownloadResponseListener;", "", "onFailed", "", "networkDownloadError", "Lcom/paytm/network/download/BaseResponse$FileDownloadError;", "onSuccess", "networkDownloadResponse", "Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FileDownloadResponseListener {
    void onFailed(BaseResponse.FileDownloadError networkDownloadError);

    void onSuccess(BaseResponse.FileDownloadResponse networkDownloadResponse);
}
