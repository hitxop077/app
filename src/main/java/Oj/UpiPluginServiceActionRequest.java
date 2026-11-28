package Oj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import org.json.JSONObject;

/* JADX INFO: renamed from: Oj.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000eJj\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000eJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b(\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b)\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b*\u0010\u000e¨\u0006+"}, d2 = {"LOj/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "mobile", "serviceName", "action", "accountRefId", "virtualAddress", "source", "verificationData", "bioAuthCred", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toRequestBody", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LOj/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMobile", "getServiceName", "getAction", "getAccountRefId", "getVirtualAddress", "getSource", "getVerificationData", "getBioAuthCred", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginServiceActionRequest extends SFMiYa {
    public static final int $stable = 0;

    @SerializedName("accountRefId")
    private final String accountRefId;

    @SerializedName("action")
    private final String action;

    @SerializedName("bioAuthCred")
    private final String bioAuthCred;

    @SerializedName("mobile")
    private final String mobile;

    @SerializedName("serviceName")
    private final String serviceName;

    @SerializedName("source")
    private final String source;

    @SerializedName("verificationData")
    private final String verificationData;

    @SerializedName("virtualAddress")
    private final String virtualAddress;

    public /* synthetic */ UpiPluginServiceActionRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8);
    }

    public static /* synthetic */ UpiPluginServiceActionRequest copy$default(UpiPluginServiceActionRequest upiPluginServiceActionRequest, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginServiceActionRequest.mobile;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginServiceActionRequest.serviceName;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginServiceActionRequest.action;
        }
        if ((i10 & 8) != 0) {
            str4 = upiPluginServiceActionRequest.accountRefId;
        }
        if ((i10 & 16) != 0) {
            str5 = upiPluginServiceActionRequest.virtualAddress;
        }
        if ((i10 & 32) != 0) {
            str6 = upiPluginServiceActionRequest.source;
        }
        if ((i10 & 64) != 0) {
            str7 = upiPluginServiceActionRequest.verificationData;
        }
        if ((i10 & 128) != 0) {
            str8 = upiPluginServiceActionRequest.bioAuthCred;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return upiPluginServiceActionRequest.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServiceName() {
        return this.serviceName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccountRefId() {
        return this.accountRefId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVirtualAddress() {
        return this.virtualAddress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVerificationData() {
        return this.verificationData;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBioAuthCred() {
        return this.bioAuthCred;
    }

    public final UpiPluginServiceActionRequest copy(String mobile, String serviceName, String action, String accountRefId, String virtualAddress, String source, String verificationData, String bioAuthCred) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(action, "action");
        return new UpiPluginServiceActionRequest(mobile, serviceName, action, accountRefId, virtualAddress, source, verificationData, bioAuthCred);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginServiceActionRequest)) {
            return false;
        }
        UpiPluginServiceActionRequest upiPluginServiceActionRequest = (UpiPluginServiceActionRequest) other;
        return Intrinsics.areEqual(this.mobile, upiPluginServiceActionRequest.mobile) && Intrinsics.areEqual(this.serviceName, upiPluginServiceActionRequest.serviceName) && Intrinsics.areEqual(this.action, upiPluginServiceActionRequest.action) && Intrinsics.areEqual(this.accountRefId, upiPluginServiceActionRequest.accountRefId) && Intrinsics.areEqual(this.virtualAddress, upiPluginServiceActionRequest.virtualAddress) && Intrinsics.areEqual(this.source, upiPluginServiceActionRequest.source) && Intrinsics.areEqual(this.verificationData, upiPluginServiceActionRequest.verificationData) && Intrinsics.areEqual(this.bioAuthCred, upiPluginServiceActionRequest.bioAuthCred);
    }

    public final String getAccountRefId() {
        return this.accountRefId;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getBioAuthCred() {
        return this.bioAuthCred;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getServiceName() {
        return this.serviceName;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getVerificationData() {
        return this.verificationData;
    }

    public final String getVirtualAddress() {
        return this.virtualAddress;
    }

    public int hashCode() {
        int iHashCode = ((((this.mobile.hashCode() * 31) + this.serviceName.hashCode()) * 31) + this.action.hashCode()) * 31;
        String str = this.accountRefId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.virtualAddress;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.source;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.verificationData;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bioAuthCred;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "UpiPluginServiceActionRequest(mobile=" + this.mobile + ", serviceName=" + this.serviceName + ", action=" + this.action + ", accountRefId=" + this.accountRefId + ", virtualAddress=" + this.virtualAddress + ", source=" + this.source + ", verificationData=" + this.verificationData + ", bioAuthCred=" + this.bioAuthCred + ")";
    }

    public UpiPluginServiceActionRequest(String mobile, String serviceName, String action, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(action, "action");
        this.mobile = mobile;
        this.serviceName = serviceName;
        this.action = action;
        this.accountRefId = str;
        this.virtualAddress = str2;
        this.source = str3;
        this.verificationData = str4;
        this.bioAuthCred = str5;
    }

    public final String toRequestBody() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mobile", this.mobile);
            jSONObject.put("serviceName", this.serviceName);
            jSONObject.put("action", this.action);
            jSONObject.put("accountRefId", this.accountRefId);
            jSONObject.put("virtualAddress", this.virtualAddress);
            String str = this.verificationData;
            if (str != null) {
                jSONObject.put(vCeOCsg.WmqLKaotz, str);
            }
            String str2 = this.bioAuthCred;
            if (str2 != null) {
                jSONObject.put("bioAuthCred", str2);
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
