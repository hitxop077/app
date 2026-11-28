package com.paytmbank.walletnew.walletlanding.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.MYv3LMK;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJX\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\f¨\u0006$"}, d2 = {"Lcom/paytmbank/walletnew/walletlanding/model/HawkEyeFlowName;", "Lcom/paytmbank/walletnew/MYv3LMK;", "", HawkEyeUtils.FILE_NAME, HawkEyeUtils.FUNCTION_NAME, HawkEyeUtils.LINE_NUMBER, "origin", "flowType", "errorCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytmbank/walletnew/walletlanding/model/HawkEyeFlowName;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFileName", "getFunctionName", "getLineNumber", "getOrigin", "getFlowType", "getErrorCode", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HawkEyeFlowName extends MYv3LMK {
    private final String errorCode;
    private final String fileName;
    private final String flowType;
    private final String functionName;
    private final String lineNumber;
    private final String origin;

    public HawkEyeFlowName() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ HawkEyeFlowName copy$default(HawkEyeFlowName hawkEyeFlowName, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hawkEyeFlowName.fileName;
        }
        if ((i10 & 2) != 0) {
            str2 = hawkEyeFlowName.functionName;
        }
        if ((i10 & 4) != 0) {
            str3 = hawkEyeFlowName.lineNumber;
        }
        if ((i10 & 8) != 0) {
            str4 = hawkEyeFlowName.origin;
        }
        if ((i10 & 16) != 0) {
            str5 = hawkEyeFlowName.flowType;
        }
        if ((i10 & 32) != 0) {
            str6 = hawkEyeFlowName.errorCode;
        }
        String str7 = str5;
        String str8 = str6;
        return hawkEyeFlowName.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFunctionName() {
        return this.functionName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLineNumber() {
        return this.lineNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFlowType() {
        return this.flowType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    public final HawkEyeFlowName copy(String fileName, String functionName, String lineNumber, String origin, String flowType, String errorCode) {
        return new HawkEyeFlowName(fileName, functionName, lineNumber, origin, flowType, errorCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkEyeFlowName)) {
            return false;
        }
        HawkEyeFlowName hawkEyeFlowName = (HawkEyeFlowName) other;
        return Intrinsics.areEqual(this.fileName, hawkEyeFlowName.fileName) && Intrinsics.areEqual(this.functionName, hawkEyeFlowName.functionName) && Intrinsics.areEqual(this.lineNumber, hawkEyeFlowName.lineNumber) && Intrinsics.areEqual(this.origin, hawkEyeFlowName.origin) && Intrinsics.areEqual(this.flowType, hawkEyeFlowName.flowType) && Intrinsics.areEqual(this.errorCode, hawkEyeFlowName.errorCode);
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getFlowType() {
        return this.flowType;
    }

    public final String getFunctionName() {
        return this.functionName;
    }

    public final String getLineNumber() {
        return this.lineNumber;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public int hashCode() {
        String str = this.fileName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.functionName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lineNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.origin;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.flowType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.errorCode;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "HawkEyeFlowName(fileName=" + this.fileName + ", functionName=" + this.functionName + ", lineNumber=" + this.lineNumber + ", origin=" + this.origin + ", flowType=" + this.flowType + ", errorCode=" + this.errorCode + ")";
    }

    public /* synthetic */ HawkEyeFlowName(String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6);
    }

    public HawkEyeFlowName(String str, String str2, String str3, String str4, String str5, String str6) {
        this.fileName = str;
        this.functionName = str2;
        this.lineNumber = str3;
        this.origin = str4;
        this.flowType = str5;
        this.errorCode = str6;
    }
}
