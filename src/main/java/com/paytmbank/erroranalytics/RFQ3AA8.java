package com.paytmbank.erroranalytics;

import com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager;
import kotlin.Triple;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RFQ3AA8 {
    public static boolean eszJ2B0a() {
        PBHawkEyeUploadManager hawkEyeUploadManager = PaytmBankErrorAnalytics.INSTANCE.getInstance().getHawkEyeUploadManager();
        Triple<Boolean, Boolean, Boolean> userAndAppData = hawkEyeUploadManager != null ? hawkEyeUploadManager.getUserAndAppData() : null;
        boolean zBooleanValue = userAndAppData != null ? userAndAppData.getFirst().booleanValue() : false;
        boolean zBooleanValue2 = userAndAppData != null ? userAndAppData.getSecond().booleanValue() : false;
        boolean zBooleanValue3 = userAndAppData != null ? userAndAppData.getThird().booleanValue() : false;
        Reflection.getOrCreateKotlinClass(RFQ3AA8.class).getSimpleName();
        if (zBooleanValue && !zBooleanValue2) {
            return zBooleanValue3;
        }
        return true;
    }
}
