package p358lk;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.AAnYcst;
import p389mk.UpiPluginCommonMapperStatusDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR extends AAnYcst {
    public static final int $stable = 0;
    private final AAnYcst createCMIdCall;
    private final AAnYcst createCMIdStatusCall;
    private final UpiPluginCommonMapperStatusDetail details;
    private final String requestId;
    private final String respCode;
    private final String respMessage;
    private final String status;

    public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, UpiPluginCommonMapperStatusDetail upiPluginCommonMapperStatusDetail, AAnYcst aAnYcst, AAnYcst aAnYcst2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? null : upiPluginCommonMapperStatusDetail, (i10 & 32) != 0 ? null : aAnYcst, (i10 & 64) != 0 ? null : aAnYcst2);
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, String str3, String str4, UpiPluginCommonMapperStatusDetail upiPluginCommonMapperStatusDetail, AAnYcst aAnYcst, AAnYcst aAnYcst2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mY3jR.status;
        }
        if ((i10 & 2) != 0) {
            str2 = mY3jR.requestId;
        }
        if ((i10 & 4) != 0) {
            str3 = mY3jR.respMessage;
        }
        if ((i10 & 8) != 0) {
            str4 = mY3jR.respCode;
        }
        if ((i10 & 16) != 0) {
            upiPluginCommonMapperStatusDetail = mY3jR.details;
        }
        if ((i10 & 32) != 0) {
            aAnYcst = mY3jR.createCMIdCall;
        }
        if ((i10 & 64) != 0) {
            aAnYcst2 = mY3jR.createCMIdStatusCall;
        }
        AAnYcst aAnYcst3 = aAnYcst;
        AAnYcst aAnYcst4 = aAnYcst2;
        UpiPluginCommonMapperStatusDetail upiPluginCommonMapperStatusDetail2 = upiPluginCommonMapperStatusDetail;
        String str5 = str3;
        return mY3jR.copy(str, str2, str5, str4, upiPluginCommonMapperStatusDetail2, aAnYcst3, aAnYcst4);
    }

    public final String component1() {
        return this.status;
    }

    public final String component2() {
        return this.requestId;
    }

    public final String component3() {
        return this.respMessage;
    }

    public final String component4() {
        return this.respCode;
    }

    public final UpiPluginCommonMapperStatusDetail component5() {
        return this.details;
    }

    public final AAnYcst component6() {
        return this.createCMIdCall;
    }

    public final AAnYcst component7() {
        return this.createCMIdStatusCall;
    }

    public final MY3jR copy(String status, String requestId, String respMessage, String respCode, UpiPluginCommonMapperStatusDetail upiPluginCommonMapperStatusDetail, AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        return new MY3jR(status, requestId, respMessage, respCode, upiPluginCommonMapperStatusDetail, aAnYcst, aAnYcst2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.status, mY3jR.status) && Intrinsics.areEqual(this.requestId, mY3jR.requestId) && Intrinsics.areEqual(this.respMessage, mY3jR.respMessage) && Intrinsics.areEqual(this.respCode, mY3jR.respCode) && Intrinsics.areEqual(this.details, mY3jR.details) && Intrinsics.areEqual(this.createCMIdCall, mY3jR.createCMIdCall) && Intrinsics.areEqual(this.createCMIdStatusCall, mY3jR.createCMIdStatusCall);
    }

    public final AAnYcst getCreateCMIdCall() {
        return this.createCMIdCall;
    }

    public final AAnYcst getCreateCMIdStatusCall() {
        return this.createCMIdStatusCall;
    }

    public final UpiPluginCommonMapperStatusDetail getDetails() {
        return this.details;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((this.status.hashCode() * 31) + this.requestId.hashCode()) * 31) + this.respMessage.hashCode()) * 31) + this.respCode.hashCode()) * 31;
        UpiPluginCommonMapperStatusDetail upiPluginCommonMapperStatusDetail = this.details;
        int iHashCode2 = (iHashCode + (upiPluginCommonMapperStatusDetail == null ? 0 : upiPluginCommonMapperStatusDetail.hashCode())) * 31;
        AAnYcst aAnYcst = this.createCMIdCall;
        int iHashCode3 = (iHashCode2 + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
        AAnYcst aAnYcst2 = this.createCMIdStatusCall;
        return iHashCode3 + (aAnYcst2 != null ? aAnYcst2.hashCode() : 0);
    }

    public String toString() {
        return "UpiPluginCommonMapperData(status=" + this.status + ", requestId=" + this.requestId + ", respMessage=" + this.respMessage + ", respCode=" + this.respCode + ", details=" + this.details + ", createCMIdCall=" + this.createCMIdCall + ", createCMIdStatusCall=" + this.createCMIdStatusCall + ")";
    }

    public MY3jR(String status, String requestId, String respMessage, String respCode, UpiPluginCommonMapperStatusDetail upiPluginCommonMapperStatusDetail, AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        this.status = status;
        this.requestId = requestId;
        this.respMessage = respMessage;
        this.respCode = respCode;
        this.details = upiPluginCommonMapperStatusDetail;
        this.createCMIdCall = aAnYcst;
        this.createCMIdStatusCall = aAnYcst2;
    }
}
