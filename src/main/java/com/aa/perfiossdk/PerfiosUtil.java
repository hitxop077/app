package com.aa.perfiossdk;

import com.aa.util.Constant;
import java.io.File;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PerfiosUtil {
    private static final String TAG = "PerfiosUtil";

    public static MultipartBody.Part createMultipartBody(File file, String str) {
        file.getName();
        return MultipartBody.Part.createFormData(str, file.getName(), createRequestBody(file));
    }

    public static RequestBody createRequestBody(File file) {
        return RequestBody.create(MediaType.parse("text/plain"), file);
    }

    public static String getAnumatiEnvironementURL(String str) {
        str.getClass();
        switch (str) {
            case "QA":
                return Constant.BASE_URL;
            case "UAT":
                return "https://uatapp.anumati.co.in/";
            case "PROD":
                return "https://app.anumati.co.in/";
            default:
                return null;
        }
    }

    public static String getEnvironmentURL(PerfiosSDK.Environment environment) {
        if (environment == PerfiosSDK.Environment.QA) {
            return "https://qa-fiu.perfios.com/analysis-bridge/";
        }
        if (environment == PerfiosSDK.Environment.UAT) {
            return "https://uat-analysis-bridge.perfios.com/analysis-bridge/";
        }
        if (environment == PerfiosSDK.Environment.PROD) {
            return "https://analysis-bridge.perfios.com/analysis-bridge/";
        }
        return null;
    }

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty() || str.equals("");
    }
}
