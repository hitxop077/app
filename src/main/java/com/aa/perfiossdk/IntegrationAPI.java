package com.aa.perfiossdk;

import Qa.NUIvmoc;
import com.aa.perfiossdk.beans.AnalyzeDataRes;
import com.aa.perfiossdk.beans.CrashAnalyticsReq;
import com.aa.perfiossdk.beans.CrashAnalyticsRes;
import com.aa.perfiossdk.beans.RegisterConsentReq;
import com.aa.perfiossdk.beans.RegisterConsentRes;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import uu.Bv3FS;
import uu.Gyx10a;
import uu.HicDZW;
import uu.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
interface IntegrationAPI {
    @U080F("api/v1/analyse-data")
    @Bv3FS
    NUIvmoc<AnalyzeDataRes> postAnalyzeData(@HicDZW("Perfios-Bridge-API-Key") String str, @Gyx10a List<MultipartBody.Part> list, @uu.NUIvmoc Map<String, RequestBody> map);

    @U080F("api/v1/crash-analytics")
    NUIvmoc<CrashAnalyticsRes> postCrashAnalytics(@HicDZW("Perfios-Bridge-API-Key") String str, @uu.MY3jR CrashAnalyticsReq crashAnalyticsReq);

    @U080F("api/v1/consent-creation")
    NUIvmoc<RegisterConsentRes> postRegisterConsent(@HicDZW("Perfios-Bridge-API-Key") String str, @uu.MY3jR RegisterConsentReq registerConsentReq);
}
