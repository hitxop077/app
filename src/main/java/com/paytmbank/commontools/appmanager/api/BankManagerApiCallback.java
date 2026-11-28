package com.paytmbank.commontools.appmanager.api;

import com.paytmbank.commontools.appmanager.model.RawKeyManagerModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¨\u0006\n"}, d2 = {"Lcom/paytmbank/commontools/appmanager/api/BankManagerApiCallback;", "", "onSuccess", "", "response", "Lcom/paytmbank/commontools/appmanager/model/RawKeyManagerModel;", "onError", "errorCode", "", "errorMessage", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BankManagerApiCallback {
    void onError(String errorCode, String errorMessage);

    void onSuccess(RawKeyManagerModel response);
}
