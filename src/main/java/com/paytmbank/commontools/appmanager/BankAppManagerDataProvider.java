package com.paytmbank.commontools.appmanager;

import android.content.Context;
import com.paytmbank.commontools.appmanager.api.BankManagerApiCallback;
import com.paytmbank.commontools.appmanager.model.AppManagerHawkEyeModel;
import com.paytmbank.commontools.securesharedprefs.LastSharedPrefData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H&J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0013H&J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0015H&J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0017H&J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0019H&J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0015H&¨\u0006\u001f"}, d2 = {"Lcom/paytmbank/commontools/appmanager/BankAppManagerDataProvider;", "", "getApplicationContext", "Landroid/content/Context;", "fetchAppManagerData", "", "url", "", "headers", "", "callback", "Lcom/paytmbank/commontools/appmanager/api/BankManagerApiCallback;", "logHawkEyeEvent", "model", "Lcom/paytmbank/commontools/appmanager/model/AppManagerHawkEyeModel;", "getStringFromGTM", "key", "defaultValue", "getBooleanFromGTM", "", "getIntFromGTM", "", "getLongFromGTM", "", "getSharedPrefData", "", "requiredPrefList", "Lcom/paytmbank/commontools/securesharedprefs/LastSharedPrefData;", "getUserMobile", "context", "getRoomDbBusyTimeout", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BankAppManagerDataProvider {
    void fetchAppManagerData(String url, Map<String, String> headers, BankManagerApiCallback callback);

    Context getApplicationContext();

    boolean getBooleanFromGTM(String key, boolean defaultValue);

    int getIntFromGTM(String key, int defaultValue);

    long getLongFromGTM(String key, long defaultValue);

    int getRoomDbBusyTimeout();

    List<Object> getSharedPrefData(List<LastSharedPrefData> requiredPrefList);

    String getStringFromGTM(String key, String defaultValue);

    String getUserMobile(Context context);

    void logHawkEyeEvent(AppManagerHawkEyeModel model);
}
