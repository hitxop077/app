package com.paytm.network.errorlogging;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010+\u001a\u00020\u0003H\u0016J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0003Ju\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006;"}, d2 = {"Lcom/paytm/network/errorlogging/ErrorLoggingModel;", "", "vertical", "", "errorCode", "errorType", CJRConstants.APP, "appVersion", "apiUrl", "context", "Lcom/paytm/network/errorlogging/Context;", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytm/network/errorlogging/Error;", "events", "Lcom/paytm/network/errorlogging/Events;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/network/errorlogging/Context;Lcom/paytm/network/errorlogging/Error;Lcom/paytm/network/errorlogging/Events;)V", "getVertical", "()Ljava/lang/String;", "setVertical", "(Ljava/lang/String;)V", "getErrorCode", "setErrorCode", "getErrorType", "setErrorType", "getApp", "setApp", "getAppVersion", "setAppVersion", "getApiUrl", "setApiUrl", "getContext", "()Lcom/paytm/network/errorlogging/Context;", "setContext", "(Lcom/paytm/network/errorlogging/Context;)V", "getError", "()Lcom/paytm/network/errorlogging/Error;", "setError", "(Lcom/paytm/network/errorlogging/Error;)V", "getEvents", "()Lcom/paytm/network/errorlogging/Events;", "setEvents", "(Lcom/paytm/network/errorlogging/Events;)V", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ErrorLoggingModel {
    private String apiUrl;
    private String app;
    private String appVersion;
    private Context context;
    private Error error;
    private String errorCode;
    private String errorType;
    private Events events;
    private String vertical;

    public ErrorLoggingModel(String str, String str2, String str3, String str4, String str5, String str6, Context context, Error error, Events events) {
        this.vertical = str;
        this.errorCode = str2;
        this.errorType = str3;
        this.app = str4;
        this.appVersion = str5;
        this.apiUrl = str6;
        this.context = context;
        this.error = error;
        this.events = events;
    }

    public static /* synthetic */ ErrorLoggingModel copy$default(ErrorLoggingModel errorLoggingModel, String str, String str2, String str3, String str4, String str5, String str6, Context context, Error error, Events events, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = errorLoggingModel.vertical;
        }
        if ((i10 & 2) != 0) {
            str2 = errorLoggingModel.errorCode;
        }
        if ((i10 & 4) != 0) {
            str3 = errorLoggingModel.errorType;
        }
        if ((i10 & 8) != 0) {
            str4 = errorLoggingModel.app;
        }
        if ((i10 & 16) != 0) {
            str5 = errorLoggingModel.appVersion;
        }
        if ((i10 & 32) != 0) {
            str6 = errorLoggingModel.apiUrl;
        }
        if ((i10 & 64) != 0) {
            context = errorLoggingModel.context;
        }
        if ((i10 & 128) != 0) {
            error = errorLoggingModel.error;
        }
        if ((i10 & 256) != 0) {
            events = errorLoggingModel.events;
        }
        Error error2 = error;
        Events events2 = events;
        String str7 = str6;
        Context context2 = context;
        String str8 = str5;
        String str9 = str3;
        return errorLoggingModel.copy(str, str2, str9, str4, str8, str7, context2, error2, events2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVertical() {
        return this.vertical;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getApiUrl() {
        return this.apiUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Error getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Events getEvents() {
        return this.events;
    }

    public final ErrorLoggingModel copy(String vertical, String errorCode, String errorType, String app2, String appVersion, String apiUrl, Context context, Error error, Events events) {
        return new ErrorLoggingModel(vertical, errorCode, errorType, app2, appVersion, apiUrl, context, error, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorLoggingModel)) {
            return false;
        }
        ErrorLoggingModel errorLoggingModel = (ErrorLoggingModel) other;
        return Intrinsics.areEqual(this.vertical, errorLoggingModel.vertical) && Intrinsics.areEqual(this.errorCode, errorLoggingModel.errorCode) && Intrinsics.areEqual(this.errorType, errorLoggingModel.errorType) && Intrinsics.areEqual(this.app, errorLoggingModel.app) && Intrinsics.areEqual(this.appVersion, errorLoggingModel.appVersion) && Intrinsics.areEqual(this.apiUrl, errorLoggingModel.apiUrl) && Intrinsics.areEqual(this.context, errorLoggingModel.context) && Intrinsics.areEqual(this.error, errorLoggingModel.error) && Intrinsics.areEqual(this.events, errorLoggingModel.events);
    }

    public final String getApiUrl() {
        return this.apiUrl;
    }

    public final String getApp() {
        return this.app;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Error getError() {
        return this.error;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final Events getEvents() {
        return this.events;
    }

    public final String getVertical() {
        return this.vertical;
    }

    public int hashCode() {
        String str = this.vertical;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.app;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.appVersion;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.apiUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Context context = this.context;
        int iHashCode7 = (iHashCode6 + (context == null ? 0 : context.hashCode())) * 31;
        Error error = this.error;
        int iHashCode8 = (iHashCode7 + (error == null ? 0 : error.hashCode())) * 31;
        Events events = this.events;
        return iHashCode8 + (events != null ? events.hashCode() : 0);
    }

    public final void setApiUrl(String str) {
        this.apiUrl = str;
    }

    public final void setApp(String str) {
        this.app = str;
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setError(Error error) {
        this.error = error;
    }

    public final void setErrorCode(String str) {
        this.errorCode = str;
    }

    public final void setErrorType(String str) {
        this.errorType = str;
    }

    public final void setEvents(Events events) {
        this.events = events;
    }

    public final void setVertical(String str) {
        this.vertical = str;
    }

    public String toString() {
        return "ErrorLoggingModel{vertical='" + this.vertical + "', errorCode='" + this.errorCode + "', errorType='" + this.errorType + "', app='" + this.app + "', appVersion='" + this.appVersion + "', apiUrl='" + this.apiUrl + "', context=" + this.context + ", error=" + this.error + ", events=" + this.events + "}";
    }
}
