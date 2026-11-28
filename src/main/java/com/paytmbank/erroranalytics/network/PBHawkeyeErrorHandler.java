package com.paytmbank.erroranalytics.network;

import Ac.RFQ3AA8;
import D7.AAnYcst;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p254i8.D4KLUvX;
import p254i8.EY5bX;
import p254i8.FsJiNjAN;
import p254i8.O5Z56VT6;
import p254i8.PBHawkEyeMaskRegex;
import p254i8.PGzD6265;
import p254i8.W7Cnq5;
import p254i8.ZQB7k;
import p254i8.ZTkvew3;
import p497q7.CWlPQz9u;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0006-./012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0019\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u001c\u001a\u0002H\u001b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0002\u0010\"J5\u0010#\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u001c\u001a\u0002H\u001b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0002¢\u0006\u0002\u0010\"J\u0006\u0010$\u001a\u00020\u001aJ \u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0018\u0010*\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020(H\u0002J\u0010\u0010+\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010,\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020(H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0018\u0010\u0015\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0014\u0010%\u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u00063"}, d2 = {"Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler;", "", "<init>", "()V", "VAL_HAWKEYE_PII_MASK_REGEX", "", "SCREEN_NAME", "X_APP_RID", "FLOW_NAME", "MID", "TRANSCATION_ID", "QR_LOG", PBHawkeyeErrorHandler.MTPerformance, "PERF_LOG", "PAY_BUTTON_CLICKED", "EXCEPTION_NAME", "OUT_OF_MEMORY_EXCEPTION", "UPI_AppLogging", "FABRIC_EVENT_OOM", "FABRIC_ATTR_URL", "FABRIC_ATTR_BODY", "SERIAL_EXECUTOR", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "sendEventToPaytmBankErrorAnalytics", "", "T", "t", "eventType", "context", "Landroid/content/Context;", "isFromBankInternalModules", "", "(Ljava/lang/Object;Ljava/lang/String;Landroid/content/Context;Z)V", "sendEvent", "forceUploadHawkEyeData", "isMainThread", "()Z", "setPayloadData", "Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$PBHawkEyePayload;", "payload", "newAttributes", "getNetworkCarrierName", "maskPiiData", "UserFacing", "EventType", "PBHawkEyePayload", "DFMData", "Location", "DeepLinkLogData", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBHawkeyeErrorHandler {
    public static final String EXCEPTION_NAME = "exception_name";
    public static final String FABRIC_ATTR_BODY = "request_body";
    public static final String FABRIC_ATTR_URL = "url";
    public static final String FABRIC_EVENT_OOM = "OOM Error";
    public static final String FLOW_NAME = "flowName";
    public static final String MID = "mid";
    public static final String MTPerformance = "MTPerformance";
    public static final String OUT_OF_MEMORY_EXCEPTION = "out_of_memory_exception";
    public static final String PAY_BUTTON_CLICKED = "pay_button_clicked";
    public static final String PERF_LOG = "performanceLog";
    public static final String QR_LOG = "qrLog";
    public static final String SCREEN_NAME = "screen_name";
    public static final String TRANSCATION_ID = "transactionId";
    public static final String UPI_AppLogging = "UPIAppLogging";
    public static final String VAL_HAWKEYE_PII_MASK_REGEX = "(\\w+@[a-zA-Z]+)|(((([Rr][sS].?)|₹)\\s?)(-?\\d+(\\.\\d+)?))|((?<!(\\+))(\\d{12,}))|((?:(?:\\+|0{0,2})91[\\-\\s]?)?[6789]\\d{9})|([A-Z]{5}[0-9]{4}[A-Z])";
    public static final String X_APP_RID = "x-app-rid";
    public static final PBHawkeyeErrorHandler INSTANCE = new PBHawkeyeErrorHandler();
    private static final ExecutorService SERIAL_EXECUTOR = Executors.newSingleThreadExecutor();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\t\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$DFMData;", "", "<init>", "()V", "moduleName", "", "setModuleName", "", "moduleSize", "setModuleSize", "statusCode", "setStatusCode", "errorCode", "setErrorCode", "downloadTime", "setDownloadTime", "exception", "setException", "availableInternalMemory", "", "setAvailableInternalMemory", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DFMData {

        @SerializedName("availableInternalMemory")
        private float availableInternalMemory;

        @SerializedName("downloadTime")
        private String downloadTime;

        @SerializedName("errorCode")
        private String errorCode;

        @SerializedName("exception")
        private String exception;

        @SerializedName("moduleName")
        private String moduleName;

        @SerializedName("moduleSize")
        private String moduleSize;

        @SerializedName("statusCode")
        private String statusCode;

        public final void setAvailableInternalMemory(float availableInternalMemory) {
            this.availableInternalMemory = availableInternalMemory;
        }

        public final void setDownloadTime(String downloadTime) {
            this.downloadTime = downloadTime;
        }

        public final void setErrorCode(String errorCode) {
            this.errorCode = errorCode;
        }

        public final void setException(String exception) {
            this.exception = exception;
        }

        public final void setModuleName(String moduleName) {
            this.moduleName = moduleName;
        }

        public final void setModuleSize(String moduleSize) {
            this.moduleSize = moduleSize;
        }

        public final void setStatusCode(String statusCode) {
            this.statusCode = statusCode;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0010\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005R$\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$DeepLinkLogData;", "", "<init>", "()V", "value", "", SFMiYa.DEEP_LINK_URL, "getDeepLinkUrl", "()Ljava/lang/String;", "gtmKey", "getGtmKey", "setGtmKey", "(Ljava/lang/String;)V", "setDeepLinkUrl", "", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "setUrlType", "isComingFromNotification", "", "setIsComingFromNotification", "resId", "exceptionType", "setResId", "setValue", "setExceptionType", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DeepLinkLogData {

        @SerializedName(SFMiYa.DEEP_LINK_URL)
        private String deepLinkUrl;

        @SerializedName("exceptionType")
        private String exceptionType;

        @SerializedName("gtmKey")
        private String gtmKey;

        @SerializedName("isComingFromNotification")
        private boolean isComingFromNotification;

        @SerializedName("resId")
        private String resId;

        @SerializedName(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE)
        private String urlType;

        @SerializedName("value")
        private String value;

        public final String getDeepLinkUrl() {
            return this.deepLinkUrl;
        }

        public final String getGtmKey() {
            return this.gtmKey;
        }

        public final void setDeepLinkUrl(String deepLinkUrl) {
            this.deepLinkUrl = deepLinkUrl;
        }

        public final void setExceptionType(String exceptionType) {
            this.exceptionType = exceptionType;
        }

        public final void setGtmKey(String str) {
            this.gtmKey = str;
        }

        public final void setIsComingFromNotification(boolean isComingFromNotification) {
            this.isComingFromNotification = isComingFromNotification;
        }

        public final void setResId(String resId) {
            this.resId = resId;
        }

        public final void setUrlType(String urlType) {
            this.urlType = urlType;
        }

        public final void setValue(String value) {
            this.value = value;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$EventType;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "ApiError", "LocalError", "ApiLog", "DeepLinkLog", "DFMLog", "ImgLog", "ImgLogNew", "PushExtraLog", "PerformanceLog", "toString", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum EventType {
        ApiError(SDKConstants.EventType.ApiError),
        LocalError(SDKConstants.EventType.LocalError),
        ApiLog(SDKConstants.EventType.ApiLog),
        DeepLinkLog("deepLinkLog"),
        DFMLog("dfmLog"),
        ImgLog("imgLog"),
        ImgLogNew("imgLogNew"),
        PushExtraLog("pushExtraLog"),
        PerformanceLog(PBHawkeyeErrorHandler.PERF_LOG);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        EventType(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public final String getStringValue() {
            return this.stringValue;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$Location;", "", "latitude", "", "longitude", "<init>", "(FF)V", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Location {

        @SerializedName(SDKConstants.LATITUDE)
        private final float latitude;

        @SerializedName("lon")
        private final float longitude;

        public Location(float f10, float f11) {
            this.latitude = f10;
            this.longitude = f11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0003\b§\u0001\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\rJ\u0017\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\rJ\u0017\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\rJ\u0017\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001d\u0010\rJ\u0017\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001f\u0010\rJ\u0017\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\n¢\u0006\u0004\b!\u0010\rJ\u0017\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b#\u0010\rJ\u0017\u0010&\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b)\u0010\rJ\u0017\u0010,\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b/\u0010\rJ\u0017\u00101\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b1\u0010\rJ\u0017\u00103\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b3\u0010\rJ\u0015\u00106\u001a\u00020\u00072\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u000e¢\u0006\u0004\b9\u0010\u0011J\u0017\u0010;\u001a\u00020\u00072\b\u0010:\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b;\u0010\rJ\u0015\u0010=\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u000e¢\u0006\u0004\b=\u0010\u0011J\u0017\u0010?\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b?\u0010\rJ\u0017\u0010A\u001a\u00020\u00072\b\u0010@\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bA\u0010\rJ\u000f\u0010B\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bB\u0010\u0015J\u0017\u0010D\u001a\u00020\u00072\b\u0010C\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bD\u0010\rJ\u0017\u0010F\u001a\u00020\u00072\b\u0010E\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bF\u0010\rJ\u0015\u0010H\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u000e¢\u0006\u0004\bH\u0010\u0011J\u0015\u0010J\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u000e¢\u0006\u0004\bJ\u0010\u0011J\u0015\u0010M\u001a\u00020\u00072\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010NJ\u0015\u0010P\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u000e¢\u0006\u0004\bP\u0010\u0011J\u0017\u0010R\u001a\u00020\u00072\b\u0010Q\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bR\u0010\rJ\u0017\u0010T\u001a\u00020\u00072\b\u0010S\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bT\u0010\rJ\u0015\u0010V\u001a\u00020\u00072\u0006\u0010U\u001a\u00020\u000e¢\u0006\u0004\bV\u0010\u0011J\u0017\u0010X\u001a\u00020\u00072\b\u0010W\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bX\u0010\rJ\u000f\u0010Y\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bY\u0010\u0015J\u0017\u0010[\u001a\u00020\u00072\b\u0010Z\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b[\u0010\rJ\u0017\u0010]\u001a\u00020\u00072\b\u0010\\\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b]\u0010\rJ\u0017\u0010`\u001a\u00020\u00072\b\u0010_\u001a\u0004\u0018\u00010^¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\u00072\b\u0010c\u001a\u0004\u0018\u00010b¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020\u00072\b\u0010f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bg\u0010\rJ\u0015\u0010i\u001a\u00020\u00072\u0006\u0010h\u001a\u00020\n¢\u0006\u0004\bi\u0010\rJ\u0017\u0010k\u001a\u00020\u00072\b\u0010j\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bk\u0010\rJ\u0017\u0010m\u001a\u00020\u00072\b\u0010l\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bm\u0010\rJ\u000f\u0010n\u001a\u00020\nH\u0016¢\u0006\u0004\bn\u0010\u0015J\u0015\u0010p\u001a\u00020\u00072\u0006\u0010o\u001a\u000204¢\u0006\u0004\bp\u00107J\u0015\u0010r\u001a\u00020\u00072\u0006\u0010q\u001a\u000204¢\u0006\u0004\br\u00107J\u0015\u0010t\u001a\u00020\u00072\u0006\u0010s\u001a\u000204¢\u0006\u0004\bt\u00107J\u0015\u0010v\u001a\u00020\u00072\u0006\u0010u\u001a\u000204¢\u0006\u0004\bv\u00107J\u0015\u0010x\u001a\u00020\u00072\u0006\u0010w\u001a\u000204¢\u0006\u0004\bx\u00107J\u0015\u0010z\u001a\u00020\u00072\u0006\u0010y\u001a\u000204¢\u0006\u0004\bz\u00107J\u0017\u0010|\u001a\u00020\u00072\b\u0010{\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b|\u0010\rJ\u0017\u0010~\u001a\u00020\u00072\b\u0010}\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b~\u0010\rJ\u0019\u0010\u0080\u0001\u001a\u00020\u00072\b\u0010\u007f\u001a\u0004\u0018\u00010\n¢\u0006\u0005\b\u0080\u0001\u0010\rJ\u0018\u0010\u0082\u0001\u001a\u00020\u00072\u0007\u0010\u0081\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0082\u0001\u0010\u0011J\u0018\u0010\u0084\u0001\u001a\u00020\u00072\u0007\u0010\u0083\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0084\u0001\u0010\u0011J\u001a\u0010\u0086\u0001\u001a\u00020\u00072\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\n¢\u0006\u0005\b\u0086\u0001\u0010\rJ\u001a\u0010\u0088\u0001\u001a\u00020\u00072\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\n¢\u0006\u0005\b\u0088\u0001\u0010\rJ\u001a\u0010\u008a\u0001\u001a\u00020\u00072\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\n¢\u0006\u0005\b\u008a\u0001\u0010\rJ\u001a\u0010\u008c\u0001\u001a\u00020\u00072\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\n¢\u0006\u0005\b\u008c\u0001\u0010\rJ\u001a\u0010\u008e\u0001\u001a\u00020\u00072\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\n¢\u0006\u0005\b\u008e\u0001\u0010\rJ\u0018\u0010\u0090\u0001\u001a\u00020\u00072\u0007\u0010\u008f\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0090\u0001\u0010\u0011J\u0018\u0010\u0092\u0001\u001a\u00020\u00072\u0007\u0010\u0091\u0001\u001a\u00020K¢\u0006\u0005\b\u0092\u0001\u0010NJ\u0018\u0010\u0094\u0001\u001a\u00020\u00072\u0007\u0010\u0093\u0001\u001a\u00020K¢\u0006\u0005\b\u0094\u0001\u0010NR.\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0006\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0005\b\u0098\u0001\u0010\tR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u000b\u0010\u0099\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0012\u0010\u0099\u0001R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0016\u0010\u0099\u0001R)\u0010\u009c\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\b\u009c\u0001\u0010\u0099\u0001\u001a\u0005\b\u009d\u0001\u0010\u0015\"\u0005\b\u009e\u0001\u0010\rR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010\u0099\u0001R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u001a\u0010\u0099\u0001R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u001c\u0010\u0099\u0001R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u001e\u0010\u0099\u0001R\u0019\u0010 \u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b \u0010\u0099\u0001R\u0019\u0010\"\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\"\u0010\u0099\u0001R\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b%\u0010\u009f\u0001R\u0019\u0010(\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b(\u0010\u0099\u0001R\u0019\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b+\u0010 \u0001R\u0019\u0010.\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b.\u0010\u0099\u0001R\u0019\u00100\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b0\u0010\u0099\u0001R\u0019\u00102\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b2\u0010\u0099\u0001R\u0017\u00105\u001a\u0002048\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b5\u0010¡\u0001R\u0017\u00108\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b8\u0010\u009b\u0001R\u0019\u0010:\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b:\u0010\u0099\u0001R\u0017\u0010<\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b<\u0010\u009b\u0001R+\u0010>\u001a\u0004\u0018\u00010\n2\t\u0010¢\u0001\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0005\b>\u0010\u0099\u0001\u001a\u0005\b£\u0001\u0010\u0015R\u0019\u0010@\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b@\u0010\u0099\u0001R+\u0010C\u001a\u0004\u0018\u00010\n2\t\u0010¢\u0001\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0005\bC\u0010\u0099\u0001\u001a\u0005\b¤\u0001\u0010\u0015R+\u0010E\u001a\u0004\u0018\u00010\n2\t\u0010¢\u0001\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0005\bE\u0010\u0099\u0001\u001a\u0005\b¥\u0001\u0010\u0015R\u0017\u0010G\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bG\u0010\u009b\u0001R\u0017\u0010I\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bI\u0010\u009b\u0001R\u0017\u0010L\u001a\u00020K8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bL\u0010¦\u0001R\u0019\u0010§\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b§\u0001\u0010\u009b\u0001R\u0019\u0010Q\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bQ\u0010\u0099\u0001R\u0019\u0010S\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bS\u0010\u0099\u0001R\u0017\u0010U\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bU\u0010\u009b\u0001R\u0019\u0010W\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bW\u0010\u0099\u0001R\u0019\u0010Z\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bZ\u0010\u0099\u0001R\u0019\u0010\\\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\\\u0010\u0099\u0001R\u0019\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b_\u0010¨\u0001R,\u0010c\u001a\u0004\u0018\u00010b2\t\u0010¢\u0001\u001a\u0004\u0018\u00010b8\u0006@BX\u0087\u000e¢\u0006\u000f\n\u0005\bc\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u0019\u0010f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bf\u0010\u0099\u0001R+\u0010h\u001a\u0004\u0018\u00010\n2\t\u0010¢\u0001\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0005\bh\u0010\u0099\u0001\u001a\u0005\b¬\u0001\u0010\u0015R+\u0010}\u001a\u0004\u0018\u00010\n2\t\u0010¢\u0001\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0005\b}\u0010\u0099\u0001\u001a\u0005\b\u00ad\u0001\u0010\u0015R+\u0010\u007f\u001a\u0004\u0018\u00010\n2\t\u0010¢\u0001\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0005\b\u007f\u0010\u0099\u0001\u001a\u0005\b®\u0001\u0010\u0015R\u0019\u0010\u0081\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u009b\u0001R\u0019\u0010\u0083\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u009b\u0001R\u0019\u0010j\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bj\u0010\u0099\u0001R\u0019\u0010l\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bl\u0010\u0099\u0001R\u0017\u0010o\u001a\u0002048\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bo\u0010¡\u0001R\u0017\u0010q\u001a\u0002048\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bq\u0010¡\u0001R\u0017\u0010s\u001a\u0002048\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bs\u0010¡\u0001R\u0017\u0010u\u001a\u0002048\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bu\u0010¡\u0001R\u0017\u0010w\u001a\u0002048\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bw\u0010¡\u0001R\u0017\u0010y\u001a\u0002048\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\by\u0010¡\u0001R)\u0010¯\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\b¯\u0001\u0010\u0099\u0001\u001a\u0005\b°\u0001\u0010\u0015\"\u0005\b±\u0001\u0010\rR)\u0010²\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\b²\u0001\u0010\u0099\u0001\u001a\u0005\b³\u0001\u0010\u0015\"\u0005\b´\u0001\u0010\rR)\u0010µ\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\bµ\u0001\u0010\u0099\u0001\u001a\u0005\b¶\u0001\u0010\u0015\"\u0005\b·\u0001\u0010\rR(\u0010¸\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\b¸\u0001\u0010\u009b\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0005\b»\u0001\u0010\u0011R(\u0010¼\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\b¼\u0001\u0010\u009b\u0001\u001a\u0006\b½\u0001\u0010º\u0001\"\u0005\b¾\u0001\u0010\u0011R)\u0010¿\u0001\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R)\u0010Å\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\bÅ\u0001\u0010\u0099\u0001\u001a\u0005\bÆ\u0001\u0010\u0015\"\u0005\bÇ\u0001\u0010\rR+\u0010È\u0001\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R+\u0010Î\u0001\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010É\u0001\u001a\u0006\bÏ\u0001\u0010Ë\u0001\"\u0006\bÐ\u0001\u0010Í\u0001R+\u0010Ñ\u0001\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010É\u0001\u001a\u0006\bÒ\u0001\u0010Ë\u0001\"\u0006\bÓ\u0001\u0010Í\u0001R(\u0010Ô\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bÔ\u0001\u0010\u009b\u0001\u001a\u0006\bÕ\u0001\u0010º\u0001\"\u0005\bÖ\u0001\u0010\u0011R)\u0010×\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\b×\u0001\u0010\u0099\u0001\u001a\u0005\bØ\u0001\u0010\u0015\"\u0005\bÙ\u0001\u0010\rR)\u0010Ú\u0001\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bÚ\u0001\u0010À\u0001\u001a\u0006\bÛ\u0001\u0010Â\u0001\"\u0006\bÜ\u0001\u0010Ä\u0001R(\u0010Ý\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bÝ\u0001\u0010\u009b\u0001\u001a\u0006\bÞ\u0001\u0010º\u0001\"\u0005\bß\u0001\u0010\u0011R)\u0010à\u0001\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bà\u0001\u0010À\u0001\u001a\u0006\bà\u0001\u0010Â\u0001\"\u0006\bá\u0001\u0010Ä\u0001R(\u0010â\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bâ\u0001\u0010\u009b\u0001\u001a\u0006\bã\u0001\u0010º\u0001\"\u0005\bä\u0001\u0010\u0011R(\u0010å\u0001\u001a\u00020K8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bå\u0001\u0010¦\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001\"\u0005\bè\u0001\u0010NR(\u0010é\u0001\u001a\u00020K8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bé\u0001\u0010¦\u0001\u001a\u0006\bê\u0001\u0010ç\u0001\"\u0005\bë\u0001\u0010NR)\u0010ì\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\bì\u0001\u0010\u0099\u0001\u001a\u0005\bí\u0001\u0010\u0015\"\u0005\bî\u0001\u0010\rR)\u0010ï\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\bï\u0001\u0010\u0099\u0001\u001a\u0005\bð\u0001\u0010\u0015\"\u0005\bñ\u0001\u0010\rR)\u0010ò\u0001\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bò\u0001\u0010À\u0001\u001a\u0006\bò\u0001\u0010Â\u0001\"\u0006\bó\u0001\u0010Ä\u0001R)\u0010ô\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\bô\u0001\u0010\u0099\u0001\u001a\u0005\bõ\u0001\u0010\u0015\"\u0005\bö\u0001\u0010\rR+\u0010{\u001a\u0004\u0018\u00010\n2\t\u0010¢\u0001\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0005\b{\u0010\u0099\u0001\u001a\u0005\b÷\u0001\u0010\u0015R)\u0010ø\u0001\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bø\u0001\u0010À\u0001\u001a\u0006\bø\u0001\u0010Â\u0001\"\u0006\bù\u0001\u0010Ä\u0001R-\u0010\u0085\u0001\u001a\u0004\u0018\u00010\n2\t\u0010¢\u0001\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u000f\n\u0006\b\u0085\u0001\u0010\u0099\u0001\u001a\u0005\bú\u0001\u0010\u0015R-\u0010\u0087\u0001\u001a\u0004\u0018\u00010\n2\t\u0010¢\u0001\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u000f\n\u0006\b\u0087\u0001\u0010\u0099\u0001\u001a\u0005\bû\u0001\u0010\u0015R(\u0010ü\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\bü\u0001\u0010\u009b\u0001\u001a\u0006\bý\u0001\u0010º\u0001\"\u0005\bþ\u0001\u0010\u0011R\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0099\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0099\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0099\u0001R\u001b\u0010ÿ\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R\u0019\u0010\u0081\u0002\u001a\u00020K8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010¦\u0001R\u0019\u0010\u0082\u0002\u001a\u00020K8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010¦\u0001R)\u0010\u0083\u0002\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\b\u0083\u0002\u0010\u0099\u0001\u001a\u0005\b\u0084\u0002\u0010\u0015\"\u0005\b\u0085\u0002\u0010\rR)\u0010\u0086\u0002\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\b\u0086\u0002\u0010\u0099\u0001\u001a\u0005\b\u0087\u0002\u0010\u0015\"\u0005\b\u0088\u0002\u0010\r¨\u0006\u0089\u0002"}, d2 = {"Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$PBHawkEyePayload;", "", "<init>", "()V", "LD7/AAnYcst;", "Lcom/paytmbank/erroranalytics/utility/PBHawkeyeTrace;", "trace", "", "setPerfData", "(LD7/AAnYcst;)V", "", "appVersion", "setAppVersion", "(Ljava/lang/String;)V", "", "standbyBucket", "setStandbyBucket", "(I)V", "appVersionCode", "setAppVersionCode", "getAppVersionCode", "()Ljava/lang/String;", "timestamp", "setTimestamp", "eventName", "setEventName", "eventAction", "setEventAction", "eventScreenName", "setEventScreenName", "eventDescription", "setEventDescription", "eventMeta", "setEventMeta", "eventIdentifier", "setEventIdentifier", "", "isBankSdkEvent", "setIsBankSdkEvent", "(Ljava/lang/Boolean;)V", "eventTime", "setEventTime", "Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$Location;", "location", "setLocation", "(Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$Location;)V", "networkCarrier", "setNetworkCarrier", "networkType", "setNetworkType", "networkSpeed", "setNetworkSpeed", "", "networkStrength", "setNetworkStrength", "(D)V", "storageFreePercentage", "setStorageFreePercentage", "theme", "setTheme", "batteryPercentage", "setBatteryPercentage", "verticalName", "setVerticalName", "screenName", "setScreenName", "getScreenName", "flownName", "setFlownName", "uri", "setUri", "requestSize", "setRequestSize", "responseCode", "setResponseCode", "", "responseTime", "setResponseTime", "(J)V", "response", "setResponseSize", SFMiYa.KEY_RESPONSE_TYPE, "setResponseType", "userFacing", "setUserFacing", "errorCode", "setErrorCode", "errorMsg", "setErrorMsg", "getErrorMsg", "mid", "setMid", "transactionId", "setTransactionId", "Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$DFMData;", "dfmData", "setDfmData", "(Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$DFMData;)V", "Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$DeepLinkLogData;", "deepLinkLogData", "setDeepLinkLogData", "(Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$DeepLinkLogData;)V", "xAppRid", "setxAppRid", "customMessage", "setCustomMessage", "categoryId", "setCategoryId", RFQ3AA8.GTM_KEY_PDP_PID_TXT, "setProductId", "toString", "metricConnectionTime", "setMetricConnectionTime", "metricDomainLookupTime", "setMetricDomainLookupTime", "metricRequestTime", "setMetricRequestTime", "metricResponseTime", "setMetricResponseTime", "metricSecureConnectionTime", "setMetricSecureConnectionTime", "metricTotalTime", "setMetricTotalTime", "tlsVersion", "setTlsVersion", "customMessage1", "setCustomMessage1", "customMessage2", "setCustomMessage2", "customValue", "setCustomValue", "customValue1", "setCustomValue1", "requestMimeType", "setRequestMimeType", "responseMimeType", "setResponseMimeType", "cfRay", "setCfRay", "contentEncoding", "setContentEncoding", "acceptEncoding", "setAcceptEncoding", "newPreconnect", "setNewPreconnect", "deCompTime", "setDeCompTime", "deCompSize", "setDeCompSize", "LD7/AAnYcst;", "getTrace", "()LD7/AAnYcst;", "setTrace", "Ljava/lang/String;", "standByBucket", "I", "eventType", "getEventType", "setEventType", "Ljava/lang/Boolean;", "Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$Location;", SFMiYa.DEBIT_BANK, "value", "getVerticalName", "getFlownName", "getUri", "J", "responseSize", "Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$DFMData;", "Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$DeepLinkLogData;", "getDeepLinkLogData", "()Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$DeepLinkLogData;", "getCustomMessage", "getCustomMessage1", "getCustomMessage2", "ramFreePercentage", "getRamFreePercentage", "setRamFreePercentage", "ramFreeSize", "getRamFreeSize", "setRamFreeSize", "lastOSUpdateTime", "getLastOSUpdateTime", "setLastOSUpdateTime", "simCount", "getSimCount", "()I", "setSimCount", "simSlotCount", "getSimSlotCount", "setSimSlotCount", "Debug", "Z", "getDebug", "()Z", "setDebug", "(Z)V", "processState", "getProcessState", "setProcessState", "installSize", "Ljava/lang/Double;", "getInstallSize", "()Ljava/lang/Double;", "setInstallSize", "(Ljava/lang/Double;)V", "cacheSize", "getCacheSize", "setCacheSize", "appDataSize", "getAppDataSize", "setAppDataSize", "numOfCore", "getNumOfCore", "setNumOfCore", "networkSwitch", "getNetworkSwitch", "setNetworkSwitch", "hotspotOn", "getHotspotOn", "setHotspotOn", "threadCount", "getThreadCount", "setThreadCount", "isRooted", "setRooted", "networkSwitchCount", "getNetworkSwitchCount", "setNetworkSwitchCount", "requestWaitTime", "getRequestWaitTime", "()J", "setRequestWaitTime", "totalRoundTripTime", "getTotalRoundTripTime", "setTotalRoundTripTime", "networkSubType", "getNetworkSubType", "setNetworkSubType", "appSessionId", "getAppSessionId", "setAppSessionId", "isCacheHit", "setCacheHit", "apiPriority", "getApiPriority", "setApiPriority", "getTlsVersion", "isTrueTime", "setTrueTime", "getRequestMimeType", "getResponseMimeType", "retryCount", "getRetryCount", "setRetryCount", "newPreConnect", "Ljava/lang/Integer;", "dcmpTime", "dcmpLen", "deviceClass", "getDeviceClass", "setDeviceClass", "clientIP", "getClientIP", "setClientIP", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PBHawkEyePayload {

        @SerializedName("Debug")
        @Expose
        private boolean Debug;

        @SerializedName("acceptEncoding")
        @Expose
        private String acceptEncoding;

        @SerializedName("apiPriority")
        @Expose
        private String apiPriority;

        @SerializedName("appDataSize")
        @Expose
        private Double appDataSize;

        @SerializedName("appSessionId")
        @Expose
        private String appSessionId;

        @SerializedName("appVersion")
        @Expose
        private String appVersion;

        @SerializedName("appVersionCode")
        @Expose
        private String appVersionCode;

        @SerializedName("batteryPercentage")
        @Expose
        private int batteryPercentage;

        @SerializedName("cacheSize")
        @Expose
        private Double cacheSize;

        @SerializedName("categoryId")
        @Expose
        private String categoryId;

        @SerializedName("cfRay")
        @Expose
        private String cfRay;

        @SerializedName("clientIP")
        @Expose
        private String clientIP;

        @SerializedName("contentEncoding")
        @Expose
        private String contentEncoding;

        @SerializedName("customMessage")
        @Expose
        private String customMessage;

        @SerializedName("customMessage1")
        @Expose
        private String customMessage1;

        @SerializedName("customMessage2")
        @Expose
        private String customMessage2;

        @SerializedName("customValue")
        @Expose
        private int customValue;

        @SerializedName("customValue1")
        @Expose
        private int customValue1;

        @SerializedName("dcmpLen")
        @Expose
        private long dcmpLen;

        @SerializedName("dcmpTime")
        @Expose
        private long dcmpTime;

        @SerializedName("deepLinkLogData")
        @Expose
        private DeepLinkLogData deepLinkLogData;

        @SerializedName("deviceClass")
        @Expose
        private String deviceClass;

        @SerializedName("dfmData")
        @Expose
        private DFMData dfmData;

        @SerializedName("errorCode")
        @Expose
        private int errorCode;

        @SerializedName("errorMsg")
        @Expose
        private String errorMsg;

        @SerializedName("eventAction")
        @Expose
        private String eventAction;

        @SerializedName("eventDescription")
        @Expose
        private String eventDescription;

        @SerializedName("eventIdentifier")
        @Expose
        private String eventIdentifier;

        @SerializedName("eventMeta")
        @Expose
        private String eventMeta;

        @SerializedName("eventName")
        @Expose
        private String eventName;

        @SerializedName("eventScreenName")
        @Expose
        private String eventScreenName;

        @SerializedName("eventTime")
        @Expose
        private String eventTime;

        @SerializedName("eventType")
        @Expose
        private String eventType;

        @SerializedName("flowName")
        @Expose
        private String flownName;

        @SerializedName("hotspotOn")
        @Expose
        private boolean hotspotOn;

        @SerializedName("installSize")
        @Expose
        private Double installSize;

        @SerializedName("cacheHit")
        @Expose
        private boolean isCacheHit;

        @SerializedName("isRooted")
        @Expose
        private boolean isRooted;

        @SerializedName("isTrueTime")
        @Expose
        private boolean isTrueTime;

        @SerializedName("lastOSUpdateTime")
        @Expose
        private String lastOSUpdateTime;

        @SerializedName("location")
        @Expose
        private Location location;

        @SerializedName("metricConnectionTime")
        @Expose
        private double metricConnectionTime;

        @SerializedName("metricDomainLookupTime")
        @Expose
        private double metricDomainLookupTime;

        @SerializedName("metricRequestTime")
        @Expose
        private double metricRequestTime;

        @SerializedName("metricResponseTime")
        @Expose
        private double metricResponseTime;

        @SerializedName("metricSecureConnectionTime")
        @Expose
        private double metricSecureConnectionTime;

        @SerializedName("metricTotalTime")
        @Expose
        private double metricTotalTime;

        @SerializedName("mid")
        @Expose
        private String mid;

        @SerializedName("networkCarrier")
        @Expose
        private String networkCarrier;

        @SerializedName("networkSpeed")
        @Expose
        private String networkSpeed;

        @SerializedName("networkSubType")
        @Expose
        private String networkSubType;

        @SerializedName("networkSwitch")
        @Expose
        private String networkSwitch;

        @SerializedName("networkSwitchCount")
        @Expose
        private int networkSwitchCount;

        @SerializedName("networkType")
        @Expose
        private String networkType;

        @SerializedName("preCon")
        @Expose
        private Integer newPreConnect;

        @SerializedName("numOfCore")
        @Expose
        private int numOfCore;

        @SerializedName("PID")
        @Expose
        private String pid;

        @SerializedName("processState")
        @Expose
        private String processState;

        @SerializedName("ramFreePercentage")
        @Expose
        private String ramFreePercentage;

        @SerializedName("ramFreeSize")
        @Expose
        private String ramFreeSize;

        @Expose
        private String requestMimeType;

        @SerializedName("requestSize")
        @Expose
        private int requestSize;

        @SerializedName("requestWaitTime")
        @Expose
        private long requestWaitTime;

        @SerializedName("responseCode")
        @Expose
        private int responseCode;

        @Expose
        private String responseMimeType;

        @SerializedName("responseSize")
        @Expose
        private int responseSize;

        @SerializedName("responseTime")
        @Expose
        private long responseTime;

        @SerializedName(SFMiYa.KEY_RESPONSE_TYPE)
        @Expose
        private String responseType;

        @SerializedName("retryCount")
        @Expose
        private int retryCount;

        @SerializedName("screenName")
        @Expose
        private String screenName;

        @SerializedName("simCount")
        @Expose
        private int simCount;

        @SerializedName("simSlotCount")
        @Expose
        private int simSlotCount;

        @SerializedName("standByBucket")
        @Expose
        private int standByBucket;

        @SerializedName("storageFreePercentage")
        @Expose
        private int storageFreePercentage;

        @SerializedName("theme")
        @Expose
        private String theme;

        @SerializedName("threadCount")
        @Expose
        private int threadCount;

        @SerializedName("timestamp")
        @Expose
        private String timestamp;

        @SerializedName("tlsVersion")
        @Expose
        private String tlsVersion;

        @SerializedName("totalRoundTripTime")
        @Expose
        private long totalRoundTripTime;

        @SerializedName("perfData")
        private AAnYcst trace;

        @SerializedName("transactionId")
        @Expose
        private String transactionId;

        @SerializedName("uri")
        @Expose
        private String uri;

        @SerializedName("userFacing")
        @Expose
        private String userFacing;

        @SerializedName("verticalName")
        @Expose
        private String verticalName;

        @SerializedName("x-app-rid")
        @Expose
        private String xAppRid;

        @SerializedName("isBankSDKEvent")
        @Expose
        private Boolean isBankSdkEvent = Boolean.TRUE;

        @SerializedName("networkStrength")
        @Expose
        private double networkStrength = -1.0d;

        public final String getApiPriority() {
            return this.apiPriority;
        }

        public final Double getAppDataSize() {
            return this.appDataSize;
        }

        public final String getAppSessionId() {
            return this.appSessionId;
        }

        public final String getAppVersionCode() {
            return this.appVersionCode;
        }

        public final Double getCacheSize() {
            return this.cacheSize;
        }

        public final String getClientIP() {
            return this.clientIP;
        }

        public final String getCustomMessage() {
            return this.customMessage;
        }

        public final String getCustomMessage1() {
            return this.customMessage1;
        }

        public final String getCustomMessage2() {
            return this.customMessage2;
        }

        public final boolean getDebug() {
            return this.Debug;
        }

        public final DeepLinkLogData getDeepLinkLogData() {
            return this.deepLinkLogData;
        }

        public final String getDeviceClass() {
            return this.deviceClass;
        }

        public final String getErrorMsg() {
            return this.errorMsg;
        }

        public final String getEventType() {
            return this.eventType;
        }

        public final String getFlownName() {
            return this.flownName;
        }

        public final boolean getHotspotOn() {
            return this.hotspotOn;
        }

        public final Double getInstallSize() {
            return this.installSize;
        }

        public final String getLastOSUpdateTime() {
            return this.lastOSUpdateTime;
        }

        public final String getNetworkSubType() {
            return this.networkSubType;
        }

        public final String getNetworkSwitch() {
            return this.networkSwitch;
        }

        public final int getNetworkSwitchCount() {
            return this.networkSwitchCount;
        }

        public final int getNumOfCore() {
            return this.numOfCore;
        }

        public final String getProcessState() {
            return this.processState;
        }

        public final String getRamFreePercentage() {
            return this.ramFreePercentage;
        }

        public final String getRamFreeSize() {
            return this.ramFreeSize;
        }

        public final String getRequestMimeType() {
            return this.requestMimeType;
        }

        public final long getRequestWaitTime() {
            return this.requestWaitTime;
        }

        public final String getResponseMimeType() {
            return this.responseMimeType;
        }

        public final int getRetryCount() {
            return this.retryCount;
        }

        public final String getScreenName() {
            return this.screenName;
        }

        public final int getSimCount() {
            return this.simCount;
        }

        public final int getSimSlotCount() {
            return this.simSlotCount;
        }

        public final int getThreadCount() {
            return this.threadCount;
        }

        public final String getTlsVersion() {
            return this.tlsVersion;
        }

        public final long getTotalRoundTripTime() {
            return this.totalRoundTripTime;
        }

        public final AAnYcst getTrace() {
            return this.trace;
        }

        public final String getUri() {
            return this.uri;
        }

        public final String getVerticalName() {
            return this.verticalName;
        }

        /* JADX INFO: renamed from: isCacheHit, reason: from getter */
        public final boolean getIsCacheHit() {
            return this.isCacheHit;
        }

        /* JADX INFO: renamed from: isRooted, reason: from getter */
        public final boolean getIsRooted() {
            return this.isRooted;
        }

        /* JADX INFO: renamed from: isTrueTime, reason: from getter */
        public final boolean getIsTrueTime() {
            return this.isTrueTime;
        }

        public final void setAcceptEncoding(String acceptEncoding) {
            this.acceptEncoding = acceptEncoding;
        }

        public final void setApiPriority(String str) {
            this.apiPriority = str;
        }

        public final void setAppDataSize(Double d10) {
            this.appDataSize = d10;
        }

        public final void setAppSessionId(String str) {
            this.appSessionId = str;
        }

        public final void setAppVersion(String appVersion) {
            this.appVersion = appVersion;
        }

        public final void setAppVersionCode(String appVersionCode) {
            this.appVersionCode = appVersionCode;
        }

        public final void setBatteryPercentage(int batteryPercentage) {
            this.batteryPercentage = batteryPercentage;
        }

        public final void setCacheHit(boolean z10) {
            this.isCacheHit = z10;
        }

        public final void setCacheSize(Double d10) {
            this.cacheSize = d10;
        }

        public final void setCategoryId(String categoryId) {
            this.categoryId = categoryId;
        }

        public final void setCfRay(String cfRay) {
            this.cfRay = cfRay;
        }

        public final void setClientIP(String str) {
            this.clientIP = str;
        }

        public final void setContentEncoding(String contentEncoding) {
            this.contentEncoding = contentEncoding;
        }

        public final void setCustomMessage(String customMessage) {
            Intrinsics.checkNotNullParameter(customMessage, "customMessage");
            if (TextUtils.isEmpty(customMessage)) {
                return;
            }
            String strSubstring = customMessage.substring(0, Math.min(customMessage.length(), 1023));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            this.customMessage = strSubstring;
        }

        public final void setCustomMessage1(String customMessage1) {
            this.customMessage1 = customMessage1;
        }

        public final void setCustomMessage2(String customMessage2) {
            this.customMessage2 = customMessage2;
        }

        public final void setCustomValue(int customValue) {
            this.customValue = customValue;
        }

        public final void setCustomValue1(int customValue1) {
            this.customValue1 = customValue1;
        }

        public final void setDeCompSize(long deCompSize) {
            this.dcmpLen = deCompSize;
        }

        public final void setDeCompTime(long deCompTime) {
            this.dcmpTime = deCompTime;
        }

        public final void setDebug(boolean z10) {
            this.Debug = z10;
        }

        public final void setDeepLinkLogData(DeepLinkLogData deepLinkLogData) {
            this.deepLinkLogData = deepLinkLogData;
        }

        public final void setDeviceClass(String str) {
            this.deviceClass = str;
        }

        public final void setDfmData(DFMData dfmData) {
            this.dfmData = dfmData;
        }

        public final void setErrorCode(int errorCode) {
            this.errorCode = errorCode;
        }

        public final void setErrorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
        }

        public final void setEventAction(String eventAction) {
            this.eventAction = eventAction;
        }

        public final void setEventDescription(String eventDescription) {
            this.eventDescription = eventDescription;
        }

        public final void setEventIdentifier(String eventIdentifier) {
            this.eventIdentifier = eventIdentifier;
        }

        public final void setEventMeta(String eventMeta) {
            this.eventMeta = eventMeta;
        }

        public final void setEventName(String eventName) {
            this.eventName = eventName;
        }

        public final void setEventScreenName(String eventScreenName) {
            this.eventScreenName = eventScreenName;
        }

        public final void setEventTime(String eventTime) {
            this.eventTime = eventTime;
        }

        public final void setEventType(String str) {
            this.eventType = str;
        }

        public final void setFlownName(String flownName) {
            this.flownName = flownName;
        }

        public final void setHotspotOn(boolean z10) {
            this.hotspotOn = z10;
        }

        public final void setInstallSize(Double d10) {
            this.installSize = d10;
        }

        public final void setIsBankSdkEvent(Boolean isBankSdkEvent) {
            this.isBankSdkEvent = isBankSdkEvent;
        }

        public final void setLastOSUpdateTime(String str) {
            this.lastOSUpdateTime = str;
        }

        public final void setLocation(Location location) {
            this.location = location;
        }

        public final void setMetricConnectionTime(double metricConnectionTime) {
            this.metricConnectionTime = metricConnectionTime;
        }

        public final void setMetricDomainLookupTime(double metricDomainLookupTime) {
            this.metricDomainLookupTime = metricDomainLookupTime;
        }

        public final void setMetricRequestTime(double metricRequestTime) {
            this.metricRequestTime = metricRequestTime;
        }

        public final void setMetricResponseTime(double metricResponseTime) {
            this.metricResponseTime = metricResponseTime;
        }

        public final void setMetricSecureConnectionTime(double metricSecureConnectionTime) {
            this.metricSecureConnectionTime = metricSecureConnectionTime;
        }

        public final void setMetricTotalTime(double metricTotalTime) {
            this.metricTotalTime = metricTotalTime;
        }

        public final void setMid(String mid) {
            this.mid = mid;
        }

        public final void setNetworkCarrier(String networkCarrier) {
            this.networkCarrier = networkCarrier;
        }

        public final void setNetworkSpeed(String networkSpeed) {
            this.networkSpeed = networkSpeed;
        }

        public final void setNetworkStrength(double networkStrength) {
            this.networkStrength = networkStrength;
        }

        public final void setNetworkSubType(String str) {
            this.networkSubType = str;
        }

        public final void setNetworkSwitch(String str) {
            this.networkSwitch = str;
        }

        public final void setNetworkSwitchCount(int i10) {
            this.networkSwitchCount = i10;
        }

        public final void setNetworkType(String networkType) {
            this.networkType = networkType;
        }

        public final void setNewPreconnect(int newPreconnect) {
            this.newPreConnect = Integer.valueOf(newPreconnect);
        }

        public final void setNumOfCore(int i10) {
            this.numOfCore = i10;
        }

        public final void setPerfData(AAnYcst trace) {
            this.trace = trace;
        }

        public final void setProcessState(String str) {
            this.processState = str;
        }

        public final void setProductId(String pid) {
            this.pid = pid;
        }

        public final void setRamFreePercentage(String str) {
            this.ramFreePercentage = str;
        }

        public final void setRamFreeSize(String str) {
            this.ramFreeSize = str;
        }

        public final void setRequestMimeType(String requestMimeType) {
            this.requestMimeType = requestMimeType;
        }

        public final void setRequestSize(int requestSize) {
            this.requestSize = requestSize;
        }

        public final void setRequestWaitTime(long j10) {
            this.requestWaitTime = j10;
        }

        public final void setResponseCode(int responseCode) {
            this.responseCode = responseCode;
        }

        public final void setResponseMimeType(String responseMimeType) {
            this.responseMimeType = responseMimeType;
        }

        public final void setResponseSize(int response) {
            this.responseSize = response;
        }

        public final void setResponseTime(long responseTime) {
            this.responseTime = responseTime;
        }

        public final void setResponseType(String responseType) {
            this.responseType = responseType;
        }

        public final void setRetryCount(int i10) {
            this.retryCount = i10;
        }

        public final void setRooted(boolean z10) {
            this.isRooted = z10;
        }

        public final void setScreenName(String screenName) {
            this.screenName = screenName;
        }

        public final void setSimCount(int i10) {
            this.simCount = i10;
        }

        public final void setSimSlotCount(int i10) {
            this.simSlotCount = i10;
        }

        public final void setStandbyBucket(int standbyBucket) {
            this.standByBucket = standbyBucket;
        }

        public final void setStorageFreePercentage(int storageFreePercentage) {
            this.storageFreePercentage = storageFreePercentage;
        }

        public final void setTheme(String theme) {
            this.theme = theme;
        }

        public final void setThreadCount(int i10) {
            this.threadCount = i10;
        }

        public final void setTimestamp(String timestamp) {
            this.timestamp = timestamp;
        }

        public final void setTlsVersion(String tlsVersion) {
            this.tlsVersion = tlsVersion;
        }

        public final void setTotalRoundTripTime(long j10) {
            this.totalRoundTripTime = j10;
        }

        public final void setTrace(AAnYcst aAnYcst) {
            this.trace = aAnYcst;
        }

        public final void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public final void setTrueTime(boolean z10) {
            this.isTrueTime = z10;
        }

        public final void setUri(String uri) {
            this.uri = uri;
        }

        public final void setUserFacing(String userFacing) {
            this.userFacing = userFacing;
        }

        public final void setVerticalName(String verticalName) {
            this.verticalName = verticalName;
        }

        public final void setxAppRid(String xAppRid) {
            this.xAppRid = xAppRid;
        }

        public String toString() {
            return "Payload{, trace=" + this.trace + ", uri='" + this.uri + "', deepLinkLogData=" + this.deepLinkLogData + ", customMessage='" + this.customMessage + "', customMessage1='" + this.customMessage1 + "', customMessage2='" + this.customMessage2 + "', customValue=" + this.customValue + ", customValue1=" + this.customValue1 + "}";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/paytmbank/erroranalytics/network/PBHawkeyeErrorHandler$UserFacing;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "NONE", "USER_FACING", "SILENT", "toString", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum UserFacing {
        NONE("None"),
        USER_FACING("true"),
        SILENT(SDKConstants.FALSE);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        UserFacing(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<UserFacing> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.stringValue;
        }
    }

    private PBHawkeyeErrorHandler() {
    }

    private final String getNetworkCarrierName(Context context) {
        List<SubscriptionInfo> activeSubscriptionInfoList;
        try {
            SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(context);
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") != 0 || subscriptionManagerFrom == null || (activeSubscriptionInfoList = subscriptionManagerFrom.getActiveSubscriptionInfoList()) == null) {
                return "";
            }
            for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                if (subscriptionInfo.getSimSlotIndex() == 0) {
                    return subscriptionInfo.getCarrierName().toString();
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return "";
    }

    private final boolean isMainThread() {
        return Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper());
    }

    private final void maskPiiData(PBHawkEyePayload payload) {
        PBHawkEyeMaskRegex pBHawkEyeMaskRegex = new PBHawkEyeMaskRegex(0);
        Objects.toString(payload);
        if (payload == null) {
            return;
        }
        if (!TextUtils.isEmpty(payload.getCustomMessage())) {
            Lazy lazy = com.paytmbank.erroranalytics.MY3jR.zDWsfFRp;
            com.paytmbank.erroranalytics.MY3jR mY3jREszJ2B0a = W7Cnq5.eszJ2B0a();
            String customMessage = payload.getCustomMessage();
            Intrinsics.checkNotNull(customMessage);
            mY3jREszJ2B0a.getClass();
            String strELbhX59K = com.paytmbank.erroranalytics.MY3jR.eLbhX59K(customMessage, pBHawkEyeMaskRegex);
            if (!TextUtils.isEmpty(strELbhX59K)) {
                payload.setCustomMessage(strELbhX59K);
            }
        }
        if (!TextUtils.isEmpty(payload.getCustomMessage1())) {
            Lazy lazy2 = com.paytmbank.erroranalytics.MY3jR.zDWsfFRp;
            com.paytmbank.erroranalytics.MY3jR mY3jREszJ2B0a2 = W7Cnq5.eszJ2B0a();
            String customMessage1 = payload.getCustomMessage1();
            Intrinsics.checkNotNull(customMessage1);
            mY3jREszJ2B0a2.getClass();
            String strELbhX59K2 = com.paytmbank.erroranalytics.MY3jR.eLbhX59K(customMessage1, pBHawkEyeMaskRegex);
            if (!TextUtils.isEmpty(strELbhX59K2)) {
                payload.setCustomMessage1(strELbhX59K2);
            }
        }
        if (!TextUtils.isEmpty(payload.getCustomMessage2())) {
            Lazy lazy3 = com.paytmbank.erroranalytics.MY3jR.zDWsfFRp;
            com.paytmbank.erroranalytics.MY3jR mY3jREszJ2B0a3 = W7Cnq5.eszJ2B0a();
            String customMessage2 = payload.getCustomMessage2();
            Intrinsics.checkNotNull(customMessage2);
            mY3jREszJ2B0a3.getClass();
            String strELbhX59K3 = com.paytmbank.erroranalytics.MY3jR.eLbhX59K(customMessage2, pBHawkEyeMaskRegex);
            if (!TextUtils.isEmpty(strELbhX59K3)) {
                payload.setCustomMessage2(strELbhX59K3);
            }
        }
        if (!TextUtils.isEmpty(payload.getUri())) {
            Lazy lazy4 = com.paytmbank.erroranalytics.MY3jR.zDWsfFRp;
            com.paytmbank.erroranalytics.MY3jR mY3jREszJ2B0a4 = W7Cnq5.eszJ2B0a();
            String uri = payload.getUri();
            Intrinsics.checkNotNull(uri);
            mY3jREszJ2B0a4.getClass();
            String strELbhX59K4 = com.paytmbank.erroranalytics.MY3jR.eLbhX59K(uri, pBHawkEyeMaskRegex);
            if (!TextUtils.isEmpty(strELbhX59K4)) {
                payload.setUri(strELbhX59K4);
            }
        }
        if (payload.getDeepLinkLogData() != null) {
            DeepLinkLogData deepLinkLogData = payload.getDeepLinkLogData();
            Intrinsics.checkNotNull(deepLinkLogData);
            if (TextUtils.isEmpty(deepLinkLogData.getDeepLinkUrl())) {
                return;
            }
            Lazy lazy5 = com.paytmbank.erroranalytics.MY3jR.zDWsfFRp;
            com.paytmbank.erroranalytics.MY3jR mY3jREszJ2B0a5 = W7Cnq5.eszJ2B0a();
            DeepLinkLogData deepLinkLogData2 = payload.getDeepLinkLogData();
            Intrinsics.checkNotNull(deepLinkLogData2);
            String deepLinkUrl = deepLinkLogData2.getDeepLinkUrl();
            Intrinsics.checkNotNull(deepLinkUrl);
            mY3jREszJ2B0a5.getClass();
            String strELbhX59K5 = com.paytmbank.erroranalytics.MY3jR.eLbhX59K(deepLinkUrl, pBHawkEyeMaskRegex);
            if (TextUtils.isEmpty(strELbhX59K5)) {
                return;
            }
            DeepLinkLogData deepLinkLogData3 = payload.getDeepLinkLogData();
            Intrinsics.checkNotNull(deepLinkLogData3);
            deepLinkLogData3.setDeepLinkUrl(strELbhX59K5);
        }
    }

    private final void newAttributes(Context context, PBHawkEyePayload payload) {
        CWlPQz9u cWlPQz9u = CWlPQz9u.eszJ2B0a;
        payload.setRamFreeSize(String.valueOf(cWlPQz9u.ivfTYNl(context)));
        payload.setRamFreePercentage(String.valueOf(cWlPQz9u.qLLw0g(context)));
        PBHawkEyeUploadManager hawkEyeUploadManager = PaytmBankErrorAnalytics.INSTANCE.getInstance().getHawkEyeUploadManager();
        payload.setDebug(hawkEyeUploadManager != null ? hawkEyeUploadManager.isDebugOrQaBuild() : false);
        payload.setProcessState(cWlPQz9u.zPJpxWz(context));
        List listOZ7qYn = cWlPQz9u.oZ7qYn(context);
        if (listOZ7qYn.size() == 3) {
            double dDoubleValue = ((Number) listOZ7qYn.get(0)).doubleValue();
            double dDoubleValue2 = ((Number) listOZ7qYn.get(1)).doubleValue();
            double dDoubleValue3 = ((Number) listOZ7qYn.get(2)).doubleValue();
            payload.setInstallSize(Double.valueOf(dDoubleValue));
            payload.setAppDataSize(Double.valueOf(dDoubleValue2));
            payload.setCacheSize(Double.valueOf(dDoubleValue3));
        }
        payload.setNumOfCore(Runtime.getRuntime().availableProcessors());
        int iELbhX59K = cWlPQz9u.eLbhX59K(context);
        if (iELbhX59K != -1) {
            payload.setSimCount(iELbhX59K);
        }
        payload.setLastOSUpdateTime(cWlPQz9u.osx7Pl0E());
        int iUTIfLNK0 = cWlPQz9u.uTIfLNK0(context);
        if (iUTIfLNK0 != -1) {
            payload.setSimSlotCount(iUTIfLNK0);
        }
        payload.setRooted(cWlPQz9u.uYRSwDm(context));
        payload.setAppSessionId(Lx1jI.dhljW(context) + System.currentTimeMillis());
        payload.setThreadCount(cWlPQz9u.q1ORKN());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> void sendEvent(T t10, String eventType, Context context, boolean isFromBankInternalModules) {
        PaytmBankErrorAnalytics companion;
        D4KLUvX d4KLUvXEventHandler;
        try {
            try {
                BankAppManager.Companion companion2 = BankAppManager.INSTANCE;
                if (companion2.aXYSYCVY().getBoolean("bankErrorSdkBlockAllEvents", false)) {
                    return;
                }
                if (isFromBankInternalModules || !companion2.aXYSYCVY().getBoolean("bankErrorSdkBlockBankExternalEvents", false)) {
                    Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler.PBHawkEyePayload");
                    PBHawkEyePayload payloadData = setPayloadData((PBHawkEyePayload) t10, context, eventType);
                    payloadData.setEventIdentifier("BANK_HAWKEYE_SDK");
                    payloadData.setEventDescription("isFromBankInternalModules = " + isFromBankInternalModules);
                    try {
                        companion = PaytmBankErrorAnalytics.INSTANCE.getInstance();
                    } catch (IllegalStateException e10) {
                        e10.getMessage();
                        companion = null;
                    }
                    Lazy lazy = com.paytmbank.erroranalytics.MY3jR.zDWsfFRp;
                    if (W7Cnq5.eszJ2B0a().osx7Pl0E(payloadData, isFromBankInternalModules)) {
                        ZTkvew3 zTkvew3 = new ZTkvew3(eventType);
                        zTkvew3.aXYSYCVY = payloadData;
                        ZQB7k zQB7k = new ZQB7k(zTkvew3);
                        if (companion == null || (d4KLUvXEventHandler = companion.eventHandler()) == null) {
                            return;
                        }
                        ((p254i8.MY3jR) d4KLUvXEventHandler).aXYSYCVY(zQB7k);
                    }
                }
            } catch (O5Z56VT6 unused) {
            }
        } catch (Exception e11) {
            e11.getMessage();
        }
    }

    public static /* synthetic */ void sendEvent$default(PBHawkeyeErrorHandler pBHawkeyeErrorHandler, Object obj, String str, Context context, boolean z10, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        pBHawkeyeErrorHandler.sendEvent(obj, str, context, z10);
    }

    public static /* synthetic */ void sendEventToPaytmBankErrorAnalytics$default(PBHawkeyeErrorHandler pBHawkeyeErrorHandler, Object obj, String str, Context context, boolean z10, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        pBHawkeyeErrorHandler.sendEventToPaytmBankErrorAnalytics(obj, str, context, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendEventToPaytmBankErrorAnalytics$lambda$0(Object obj, String str, Context context, boolean z10) {
        INSTANCE.sendEvent(obj, str, context, z10);
    }

    private final PBHawkEyePayload setPayloadData(PBHawkEyePayload payload, Context context, String eventType) {
        String strMK94T = LNd998w.mK94T(context);
        Intrinsics.checkNotNullExpressionValue(strMK94T, "getLatitudeFromPref(...)");
        String strGA0EO = LNd998w.gA0EO(context);
        Intrinsics.checkNotNullExpressionValue(strGA0EO, "getLongitudeFromPref(...)");
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        PBHawkEyeUploadManager hawkEyeUploadManager = companion.getInstance().getHawkEyeUploadManager();
        payload.setAppVersion(hawkEyeUploadManager != null ? hawkEyeUploadManager.getVersionName() : null);
        PBHawkEyeUploadManager hawkEyeUploadManager2 = companion.getInstance().getHawkEyeUploadManager();
        payload.setAppVersionCode(hawkEyeUploadManager2 != null ? hawkEyeUploadManager2.getVersionCode() : null);
        payload.setEventType(eventType);
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        payload.setBatteryPercentage(Math.round(((intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("level", -1) : -1) / (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1)) * 100.0f));
        payload.setStorageFreePercentage(FsJiNjAN.eszJ2B0a());
        PGzD6265 pGzD6265EszJ2B0a = EY5bX.eszJ2B0a(context);
        String str = pGzD6265EszJ2B0a.eszJ2B0a;
        String str2 = pGzD6265EszJ2B0a.aXYSYCVY;
        payload.setNetworkType(str);
        payload.setNetworkSubType(str2);
        new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").setTimeZone(TimeZone.getDefault());
        payload.setNetworkCarrier(getNetworkCarrierName(context));
        payload.setStandbyBucket(LNd998w.sVizei(context));
        newAttributes(context, payload);
        maskPiiData(payload);
        if (strMK94T.length() == 0 || strGA0EO.length() == 0) {
            return payload;
        }
        payload.setLocation(new Location(Float.parseFloat(strMK94T), Float.parseFloat(strGA0EO)));
        return payload;
    }

    public final void forceUploadHawkEyeData() {
        try {
            ((p254i8.MY3jR) PaytmBankErrorAnalytics.INSTANCE.getInstance().eventHandler()).eszJ2B0a();
        } catch (O5Z56VT6 unused) {
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final <T> void sendEventToPaytmBankErrorAnalytics(T t10, String eventType, Context context) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(context, "context");
        sendEventToPaytmBankErrorAnalytics$default(this, t10, eventType, context, false, 8, null);
    }

    public final <T> void sendEventToPaytmBankErrorAnalytics(final T t10, final String eventType, final Context context, final boolean isFromBankInternalModules) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(context, "context");
        if (isMainThread()) {
            SERIAL_EXECUTOR.execute(new Runnable() { // from class: l8.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    PBHawkeyeErrorHandler.sendEventToPaytmBankErrorAnalytics$lambda$0(t10, eventType, context, isFromBankInternalModules);
                }
            });
        } else {
            sendEvent(t10, eventType, context, isFromBankInternalModules);
        }
    }
}
