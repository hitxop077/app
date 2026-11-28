package com.aa;

import com.aa.perfiossdk.PerfiosSDK;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface PerfiosSDKCallback extends Serializable {
    void onError(String str, String str2, String str3);

    void onEvent(String str, PerfiosSDK.RequestType requestType, String str2);

    void onResponse(String str, PerfiosSDK.RequestType requestType, String str2);
}
