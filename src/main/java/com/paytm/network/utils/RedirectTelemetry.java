package com.paytm.network.utils;

import com.paytm.network.model.ConnectionMatrices;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\u000e"}, d2 = {"Lcom/paytm/network/utils/RedirectTelemetry;", "", "<init>", "()V", "maybeAdd", "", "additionalParam", "", "", "connectionMatrices", "Lcom/paytm/network/model/ConnectionMatrices;", "finalStatus", "", "finalMessage", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RedirectTelemetry {
    public static final RedirectTelemetry INSTANCE = new RedirectTelemetry();

    private RedirectTelemetry() {
    }

    @JvmStatic
    public static final void maybeAdd(Map<String, String> additionalParam, ConnectionMatrices connectionMatrices, int finalStatus, String finalMessage) {
        RedirectTrail redirectTrail;
        if (additionalParam == null) {
            return;
        }
        try {
            if (NetworkModule.isRedirectTelemetryEnabled() && connectionMatrices != null && (redirectTrail = connectionMatrices.getRedirectTrail()) != null && !redirectTrail.isEmpty()) {
                redirectTrail.recordFinal(finalStatus, connectionMatrices.getUrl(), finalMessage);
                additionalParam.put(PaytmNetworkConstants.REDIRECT_CHAIN, redirectTrail.serialize());
            }
        } catch (Exception unused) {
        }
    }
}
