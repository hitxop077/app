package p254i8;

import android.content.Context;
import com.paytmbank.commontools.securesharedprefs.BankSharedPrefUtil;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.erroranalytics.models.PBHawkEyeConfigErrorSdk;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class QLaNltKD {
    public static final void aXYSYCVY(PBHawkEyeConfigErrorSdk configErrorSdk) {
        Intrinsics.checkNotNullParameter(configErrorSdk, "configErrorSdk");
        Jg4Z0Io9.eszJ2B0a("pb_auth_token", configErrorSdk.getAuthToken());
        boolean zIsLocationEnable = configErrorSdk.isLocationEnable();
        Intrinsics.checkNotNullParameter("pb_location_enable", "key");
        BankSharedPrefUtil bankSharedPrefUtil = BankSharedPrefUtil.INSTANCE;
        bankSharedPrefUtil.putBooleanInPref("pb_location_enable", zIsLocationEnable);
        if (configErrorSdk.getServerEndPoints() != null) {
            Jg4Z0Io9.eszJ2B0a("pb_server_end_points", configErrorSdk.getServerEndPoints());
        }
        if (configErrorSdk.getBankServerEndPoint() != null) {
            Jg4Z0Io9.eszJ2B0a("pb_bank_end_points_error_sdk", configErrorSdk.getBankServerEndPoint());
        }
        boolean zIsEnabledBankUploads = configErrorSdk.isEnabledBankUploads();
        Intrinsics.checkNotNullParameter("pb_bank_upload_enabled_error_sdk", "key");
        bankSharedPrefUtil.putBooleanInPref("pb_bank_upload_enabled_error_sdk", zIsEnabledBankUploads);
        if (configErrorSdk.getBankVerticals() != null) {
            JSONArray jSONArray = new JSONArray((Collection) configErrorSdk.getBankVerticals());
            PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
            jSONArray.toString();
            Jg4Z0Io9.eszJ2B0a("pb_bank_verticals_error_sdk", jSONArray.toString());
        }
        Jg4Z0Io9.eszJ2B0a("pb_build_flavour", configErrorSdk.getBuildFlavour());
        Jg4Z0Io9.eszJ2B0a("pb_app_flavour", configErrorSdk.getAppFlavour());
        Jg4Z0Io9.eszJ2B0a("pb_client_name", configErrorSdk.getClientName());
        if (configErrorSdk.getEventUploadSchedulingTime() > 0) {
            int eventUploadSchedulingTime = configErrorSdk.getEventUploadSchedulingTime();
            Intrinsics.checkNotNullParameter("pb_event_upload_time_in_sec", "key");
            bankSharedPrefUtil.putIntInPref("pb_event_upload_time_in_sec", eventUploadSchedulingTime);
        }
        int batchSize = configErrorSdk.getBatchSize();
        Intrinsics.checkNotNullParameter("pb_batch_size", "key");
        bankSharedPrefUtil.putIntInPref("pb_batch_size", batchSize);
        Jg4Z0Io9.eszJ2B0a("pb_channel", configErrorSdk.getChannel());
        PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
    }

    public static final PBHawkEyeConfigErrorSdk eszJ2B0a(Context context) {
        PBHawkEyeConfigErrorSdk.Builder deviceId = new PBHawkEyeConfigErrorSdk.Builder().setCustomerId(LNd998w.gOqrBax(context)).setDeviceId(LNd998w.yxejkub(context));
        Intrinsics.checkNotNullParameter("pb_auth_token", "key");
        Intrinsics.checkNotNullParameter("", "defaultValue");
        BankSharedPrefUtil bankSharedPrefUtil = BankSharedPrefUtil.INSTANCE;
        PBHawkEyeConfigErrorSdk.Builder authToken = deviceId.setAuthToken(bankSharedPrefUtil.getStringFromPref("pb_auth_token", ""));
        Intrinsics.checkNotNullParameter("pb_location_enable", "key");
        PBHawkEyeConfigErrorSdk.Builder locationEnable = authToken.setLocationEnable(bankSharedPrefUtil.getBooleanFromPref("pb_location_enable", false));
        Intrinsics.checkNotNullParameter("pb_server_end_points", "key");
        Intrinsics.checkNotNullParameter("", "defaultValue");
        PBHawkEyeConfigErrorSdk.Builder serverEndPoints = locationEnable.setServerEndPoints(bankSharedPrefUtil.getStringFromPref("pb_server_end_points", ""));
        Intrinsics.checkNotNullParameter("pb_bank_end_points_error_sdk", "key");
        Intrinsics.checkNotNullParameter("", "defaultValue");
        PBHawkEyeConfigErrorSdk.Builder bankServerEndPoint = serverEndPoints.setBankServerEndPoint(bankSharedPrefUtil.getStringFromPref("pb_bank_end_points_error_sdk", ""));
        Intrinsics.checkNotNullParameter("pb_bank_verticals_error_sdk", "key");
        Intrinsics.checkNotNullParameter("", "defaultValue");
        PBHawkEyeConfigErrorSdk.Builder bankVerticals = bankServerEndPoint.setBankVerticals(bankSharedPrefUtil.getStringFromPref("pb_bank_verticals_error_sdk", ""));
        Intrinsics.checkNotNullParameter("pb_bank_upload_enabled_error_sdk", "key");
        PBHawkEyeConfigErrorSdk.Builder builderEnabledBankUploads = bankVerticals.enabledBankUploads(bankSharedPrefUtil.getBooleanFromPref("pb_bank_upload_enabled_error_sdk", true));
        Intrinsics.checkNotNullParameter("pb_build_flavour", "key");
        Intrinsics.checkNotNullParameter("", "defaultValue");
        PBHawkEyeConfigErrorSdk.Builder buildFlavour = builderEnabledBankUploads.setBuildFlavour(bankSharedPrefUtil.getStringFromPref("pb_build_flavour", ""));
        Intrinsics.checkNotNullParameter("pb_app_flavour", "key");
        Intrinsics.checkNotNullParameter("", "defaultValue");
        PBHawkEyeConfigErrorSdk.Builder appFlavour = buildFlavour.setAppFlavour(bankSharedPrefUtil.getStringFromPref("pb_app_flavour", ""));
        Intrinsics.checkNotNullParameter("pb_client_name", "key");
        Intrinsics.checkNotNullParameter("", "defaultValue");
        PBHawkEyeConfigErrorSdk.Builder clientName = appFlavour.setClientName(bankSharedPrefUtil.getStringFromPref("pb_client_name", ""));
        Intrinsics.checkNotNullParameter("pb_event_upload_time_in_sec", "key");
        PBHawkEyeConfigErrorSdk.Builder eventUploadSchedulingTime = clientName.setEventUploadSchedulingTime(bankSharedPrefUtil.getIntFromPref("pb_event_upload_time_in_sec", 0));
        Intrinsics.checkNotNullParameter("pb_batch_size", "key");
        PBHawkEyeConfigErrorSdk.Builder batchSize = eventUploadSchedulingTime.setBatchSize(bankSharedPrefUtil.getLongFromPref("pb_batch_size", 10L));
        Intrinsics.checkNotNullParameter("pb_channel", "key");
        Intrinsics.checkNotNullParameter("paytmbank", "defaultValue");
        PBHawkEyeConfigErrorSdk pBHawkEyeConfigErrorSdkBuild = batchSize.setChannel(bankSharedPrefUtil.getStringFromPref("pb_channel", "paytmbank")).build();
        Intrinsics.checkNotNullExpressionValue(pBHawkEyeConfigErrorSdkBuild, "build(...)");
        return pBHawkEyeConfigErrorSdkBuild;
    }
}
