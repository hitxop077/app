package com.appsflyer.deeplink;

import com.appsflyer.AFLogger;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class DeepLinkResult {
    private final DeepLink deepLink;
    private final Error error;
    private final Status status;

    /* JADX INFO: compiled from: Obfuscated */
    public enum Error {
        TIMEOUT,
        NETWORK,
        HTTP_STATUS_CODE,
        UNEXPECTED,
        DEVELOPER_ERROR
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum Status {
        FOUND,
        NOT_FOUND,
        ERROR
    }

    public DeepLinkResult(DeepLink deepLink, Error error) {
        this.deepLink = deepLink;
        this.error = error;
        if (error != null) {
            this.status = Status.ERROR;
        } else if (deepLink != null) {
            this.status = Status.FOUND;
        } else {
            this.status = Status.NOT_FOUND;
        }
    }

    public DeepLink getDeepLink() {
        return this.deepLink;
    }

    public Error getError() {
        return this.error;
    }

    public Status getStatus() {
        return this.status;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deepLink", this.deepLink);
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, this.error);
            jSONObject.put("status", this.status);
        } catch (JSONException e10) {
            AFLogger.afErrorLogForExcManagerOnly("error while creating deep link json", e10);
        }
        return jSONObject.toString();
    }
}
