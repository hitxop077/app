package com.paytmbank.commontools.appmanager.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JQ\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/paytmbank/commontools/appmanager/model/AppManagerHawkEyeModel;", "", "flowName", "", "screenName", "customMessage", "customMessage1", "errorMsg", "uri", "verticalName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFlowName", "()Ljava/lang/String;", "getScreenName", "getCustomMessage", "getCustomMessage1", "getErrorMsg", "getUri", "getVerticalName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppManagerHawkEyeModel {
    private final String customMessage;
    private final String customMessage1;
    private final String errorMsg;
    private final String flowName;
    private final String screenName;
    private final String uri;
    private final String verticalName;

    public AppManagerHawkEyeModel(String flowName, String screenName, String customMessage, String str, String errorMsg, String uri, String verticalName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        this.flowName = flowName;
        this.screenName = screenName;
        this.customMessage = customMessage;
        this.customMessage1 = str;
        this.errorMsg = errorMsg;
        this.uri = uri;
        this.verticalName = verticalName;
    }

    public static /* synthetic */ AppManagerHawkEyeModel copy$default(AppManagerHawkEyeModel appManagerHawkEyeModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = appManagerHawkEyeModel.flowName;
        }
        if ((i10 & 2) != 0) {
            str2 = appManagerHawkEyeModel.screenName;
        }
        if ((i10 & 4) != 0) {
            str3 = appManagerHawkEyeModel.customMessage;
        }
        if ((i10 & 8) != 0) {
            str4 = appManagerHawkEyeModel.customMessage1;
        }
        if ((i10 & 16) != 0) {
            str5 = appManagerHawkEyeModel.errorMsg;
        }
        if ((i10 & 32) != 0) {
            str6 = appManagerHawkEyeModel.uri;
        }
        if ((i10 & 64) != 0) {
            str7 = appManagerHawkEyeModel.verticalName;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return appManagerHawkEyeModel.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCustomMessage() {
        return this.customMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCustomMessage1() {
        return this.customMessage1;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVerticalName() {
        return this.verticalName;
    }

    public final AppManagerHawkEyeModel copy(String flowName, String screenName, String customMessage, String customMessage1, String errorMsg, String uri, String verticalName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        return new AppManagerHawkEyeModel(flowName, screenName, customMessage, customMessage1, errorMsg, uri, verticalName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppManagerHawkEyeModel)) {
            return false;
        }
        AppManagerHawkEyeModel appManagerHawkEyeModel = (AppManagerHawkEyeModel) other;
        return Intrinsics.areEqual(this.flowName, appManagerHawkEyeModel.flowName) && Intrinsics.areEqual(this.screenName, appManagerHawkEyeModel.screenName) && Intrinsics.areEqual(this.customMessage, appManagerHawkEyeModel.customMessage) && Intrinsics.areEqual(this.customMessage1, appManagerHawkEyeModel.customMessage1) && Intrinsics.areEqual(this.errorMsg, appManagerHawkEyeModel.errorMsg) && Intrinsics.areEqual(this.uri, appManagerHawkEyeModel.uri) && Intrinsics.areEqual(this.verticalName, appManagerHawkEyeModel.verticalName);
    }

    public final String getCustomMessage() {
        return this.customMessage;
    }

    public final String getCustomMessage1() {
        return this.customMessage1;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getVerticalName() {
        return this.verticalName;
    }

    public int hashCode() {
        int iHashCode = (this.customMessage.hashCode() + ((this.screenName.hashCode() + (this.flowName.hashCode() * 31)) * 31)) * 31;
        String str = this.customMessage1;
        return this.verticalName.hashCode() + ((this.uri.hashCode() + ((this.errorMsg.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "AppManagerHawkEyeModel(flowName=" + this.flowName + ", screenName=" + this.screenName + ", customMessage=" + this.customMessage + ", customMessage1=" + this.customMessage1 + ", errorMsg=" + this.errorMsg + ", uri=" + this.uri + ", verticalName=" + this.verticalName + ")";
    }

    public /* synthetic */ AppManagerHawkEyeModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6, (i10 & 64) != 0 ? "BankAppManager" : str7);
    }
}
