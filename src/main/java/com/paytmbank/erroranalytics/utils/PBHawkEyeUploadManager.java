package com.paytmbank.erroranalytics.utils;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Triple;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u001a\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fH&¨\u0006\r"}, d2 = {"Lcom/paytmbank/erroranalytics/utils/PBHawkEyeUploadManager;", "", "isBuildTypeLaunchTime", "", "getAppContext", "Landroid/content/Context;", "getVersionName", "", "getVersionCode", "isDebugOrQaBuild", "isFilterEnabledFromDebugSetting", "getUserAndAppData", "Lkotlin/Triple;", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PBHawkEyeUploadManager {
    Context getAppContext();

    Triple<Boolean, Boolean, Boolean> getUserAndAppData();

    String getVersionCode();

    String getVersionName();

    boolean isBuildTypeLaunchTime();

    boolean isDebugOrQaBuild();

    boolean isFilterEnabledFromDebugSetting();
}
