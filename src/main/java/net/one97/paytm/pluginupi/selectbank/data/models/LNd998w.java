package net.one97.paytm.pluginupi.selectbank.data.models;

import kotlin.jvm.internal.Intrinsics;
import p776zk.UpiPluginIfscDetailsDto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LNd998w {
    public static final UpiPluginIfscDetailsDto eszJ2B0a(IfscResponseV2 ifscResponseV2) {
        Intrinsics.checkNotNullParameter(ifscResponseV2, "<this>");
        IfscResultV2 result = ifscResponseV2.getResult();
        BankIfscDetails bankIfscDetailsEszJ2B0a = result != null ? XbU7b.eszJ2B0a(result) : null;
        String status = ifscResponseV2.getStatus();
        String str = status == null ? "" : status;
        String statusCode = ifscResponseV2.getStatusCode();
        String str2 = statusCode == null ? "" : statusCode;
        String statusMessage = ifscResponseV2.getStatusMessage();
        return new UpiPluginIfscDetailsDto("", "", bankIfscDetailsEszJ2B0a, str, str2, statusMessage == null ? "" : statusMessage);
    }
}
