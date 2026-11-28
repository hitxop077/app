package com.paytm.contactsSdk.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0002\u0010\u000eJ\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u00100\u001a\u00020\u000bHÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003Jn\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\tHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010\u0012¨\u0006:"}, d2 = {"Lcom/paytm/contactsSdk/models/HawkEyeModel;", "", "flowName", "", "screenName", "customMessage", "errorMsg", "uri", "responseCode", "", "responseTime", "", "customVal1", "customVal2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;JII)V", "getCustomMessage", "()Ljava/lang/String;", "setCustomMessage", "(Ljava/lang/String;)V", "getCustomVal1", "()I", "setCustomVal1", "(I)V", "getCustomVal2", "setCustomVal2", "getErrorMsg", "setErrorMsg", "getFlowName", "setFlowName", "getResponseCode", "()Ljava/lang/Integer;", "setResponseCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getResponseTime", "()J", "setResponseTime", "(J)V", "getScreenName", "setScreenName", "getUri", "setUri", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;JII)Lcom/paytm/contactsSdk/models/HawkEyeModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class HawkEyeModel {
    private String customMessage;
    private int customVal1;
    private int customVal2;
    private String errorMsg;
    private String flowName;
    private Integer responseCode;
    private long responseTime;
    private String screenName;
    private String uri;

    public HawkEyeModel(String flowName, String screenName, String str, String str2, String uri, Integer num, long j10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.flowName = flowName;
        this.screenName = screenName;
        this.customMessage = str;
        this.errorMsg = str2;
        this.uri = uri;
        this.responseCode = num;
        this.responseTime = j10;
        this.customVal1 = i10;
        this.customVal2 = i11;
    }

    public static /* synthetic */ HawkEyeModel copy$default(HawkEyeModel hawkEyeModel, String str, String str2, String str3, String str4, String str5, Integer num, long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = hawkEyeModel.flowName;
        }
        if ((i12 & 2) != 0) {
            str2 = hawkEyeModel.screenName;
        }
        if ((i12 & 4) != 0) {
            str3 = hawkEyeModel.customMessage;
        }
        if ((i12 & 8) != 0) {
            str4 = hawkEyeModel.errorMsg;
        }
        if ((i12 & 16) != 0) {
            str5 = hawkEyeModel.uri;
        }
        if ((i12 & 32) != 0) {
            num = hawkEyeModel.responseCode;
        }
        if ((i12 & 64) != 0) {
            j10 = hawkEyeModel.responseTime;
        }
        if ((i12 & 128) != 0) {
            i10 = hawkEyeModel.customVal1;
        }
        if ((i12 & 256) != 0) {
            i11 = hawkEyeModel.customVal2;
        }
        long j11 = j10;
        String str6 = str5;
        Integer num2 = num;
        String str7 = str3;
        String str8 = str4;
        return hawkEyeModel.copy(str, str2, str7, str8, str6, num2, j11, i10, i11);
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
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getResponseTime() {
        return this.responseTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getCustomVal1() {
        return this.customVal1;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getCustomVal2() {
        return this.customVal2;
    }

    public final HawkEyeModel copy(String flowName, String screenName, String customMessage, String errorMsg, String uri, Integer responseCode, long responseTime, int customVal1, int customVal2) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new HawkEyeModel(flowName, screenName, customMessage, errorMsg, uri, responseCode, responseTime, customVal1, customVal2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkEyeModel)) {
            return false;
        }
        HawkEyeModel hawkEyeModel = (HawkEyeModel) other;
        return Intrinsics.areEqual(this.flowName, hawkEyeModel.flowName) && Intrinsics.areEqual(this.screenName, hawkEyeModel.screenName) && Intrinsics.areEqual(this.customMessage, hawkEyeModel.customMessage) && Intrinsics.areEqual(this.errorMsg, hawkEyeModel.errorMsg) && Intrinsics.areEqual(this.uri, hawkEyeModel.uri) && Intrinsics.areEqual(this.responseCode, hawkEyeModel.responseCode) && this.responseTime == hawkEyeModel.responseTime && this.customVal1 == hawkEyeModel.customVal1 && this.customVal2 == hawkEyeModel.customVal2;
    }

    public final String getCustomMessage() {
        return this.customMessage;
    }

    public final int getCustomVal1() {
        return this.customVal1;
    }

    public final int getCustomVal2() {
        return this.customVal2;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final long getResponseTime() {
        return this.responseTime;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iHashCode = (this.screenName.hashCode() + (this.flowName.hashCode() * 31)) * 31;
        String str = this.customMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorMsg;
        int iHashCode3 = (this.uri.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Integer num = this.responseCode;
        return Integer.hashCode(this.customVal2) + ((Integer.hashCode(this.customVal1) + ((Long.hashCode(this.responseTime) + ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final void setCustomMessage(String str) {
        this.customMessage = str;
    }

    public final void setCustomVal1(int i10) {
        this.customVal1 = i10;
    }

    public final void setCustomVal2(int i10) {
        this.customVal2 = i10;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setFlowName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.flowName = str;
    }

    public final void setResponseCode(Integer num) {
        this.responseCode = num;
    }

    public final void setResponseTime(long j10) {
        this.responseTime = j10;
    }

    public final void setScreenName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenName = str;
    }

    public final void setUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uri = str;
    }

    public String toString() {
        return "HawkEyeModel(flowName=" + this.flowName + ", screenName=" + this.screenName + ", customMessage=" + this.customMessage + ", errorMsg=" + this.errorMsg + ", uri=" + this.uri + ", responseCode=" + this.responseCode + ", responseTime=" + this.responseTime + ", customVal1=" + this.customVal1 + ", customVal2=" + this.customVal2 + ")";
    }
}
