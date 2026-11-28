package net.one97.paytm.utils;

import com.paytm.network.model.ConnectionMatrices;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MCUSO {
    public static void aXYSYCVY(long j10, int i10, String str, String str2, String str3, String str4, String str5, String str6) {
        p497q7.Lx1jI.sgsBv(str);
        p497q7.Lx1jI.sgsBv(str);
    }

    public static void eszJ2B0a(ConnectionMatrices connectionMatrices, int i10, String str, HashMap map, long j10) {
        if (connectionMatrices != null) {
            connectionMatrices.getUrl();
            connectionMatrices.getMetricDomainLookupTime();
            connectionMatrices.getMetricSecureConnectionTime();
            connectionMatrices.getMetricConnectionTime();
            connectionMatrices.getMetricRequestTime();
            connectionMatrices.getMetricResponseTime();
            connectionMatrices.getMetricTotalTime();
            connectionMatrices.isCustomDNSUsed();
            connectionMatrices.getMetricDomainLookupTime();
            connectionMatrices.getMetricSecureConnectionTime();
            connectionMatrices.getMetricConnectionTime();
            connectionMatrices.getMetricRequestTime();
            connectionMatrices.getServerResponseTime();
            connectionMatrices.getMetricResponseTime();
            connectionMatrices.getMetricTotalTime();
        }
    }
}
