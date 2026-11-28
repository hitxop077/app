package com.appsflyer.internal.components.network.http.exceptions;

import com.appsflyer.internal.AFe1xSDK;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ParsingException extends IOException {
    private final AFe1xSDK<String> getCurrencyIso4217Code;

    public ParsingException(String str, Throwable th2, AFe1xSDK<String> aFe1xSDK) {
        super(str, th2);
        this.getCurrencyIso4217Code = aFe1xSDK;
    }

    public AFe1xSDK<String> getRawResponse() {
        return this.getCurrencyIso4217Code;
    }
}
