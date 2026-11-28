package net.one97.paytm.moneytransfer.eas.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.model.JmXmcSi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010JF\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u001fR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/JmXmcSi;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "status", "respCode", "respMessage", "", "Lnet/one97/paytm/moneytransfer/eas/model/AXWzg4r;", "accountList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lnet/one97/paytm/moneytransfer/eas/model/JmXmcSi;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "setStatus", "(Ljava/lang/String;)V", "getRespCode", "setRespCode", "getRespMessage", "setRespMessage", "Ljava/util/List;", "getAccountList", "setAccountList", "(Ljava/util/List;)V", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginBankHealthApiResponse extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("accountList")
    private List<UpiPluginBankHealthAccount> accountList;

    @SerializedName("respCode")
    private String respCode;

    @SerializedName("respMessage")
    private String respMessage;

    @SerializedName("status")
    private String status;

    public UpiPluginBankHealthApiResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiPluginBankHealthApiResponse copy$default(UpiPluginBankHealthApiResponse upiPluginBankHealthApiResponse, String str, String str2, String str3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginBankHealthApiResponse.status;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginBankHealthApiResponse.respCode;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginBankHealthApiResponse.respMessage;
        }
        if ((i10 & 8) != 0) {
            list = upiPluginBankHealthApiResponse.accountList;
        }
        return upiPluginBankHealthApiResponse.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    public final List<UpiPluginBankHealthAccount> component4() {
        return this.accountList;
    }

    public final UpiPluginBankHealthApiResponse copy(String status, String respCode, String respMessage, List<UpiPluginBankHealthAccount> accountList) {
        return new UpiPluginBankHealthApiResponse(status, respCode, respMessage, accountList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginBankHealthApiResponse)) {
            return false;
        }
        UpiPluginBankHealthApiResponse upiPluginBankHealthApiResponse = (UpiPluginBankHealthApiResponse) other;
        return Intrinsics.areEqual(this.status, upiPluginBankHealthApiResponse.status) && Intrinsics.areEqual(this.respCode, upiPluginBankHealthApiResponse.respCode) && Intrinsics.areEqual(this.respMessage, upiPluginBankHealthApiResponse.respMessage) && Intrinsics.areEqual(this.accountList, upiPluginBankHealthApiResponse.accountList);
    }

    public final List<UpiPluginBankHealthAccount> getAccountList() {
        return this.accountList;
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
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.respCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.respMessage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<UpiPluginBankHealthAccount> list = this.accountList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final void setAccountList(List<UpiPluginBankHealthAccount> list) {
        this.accountList = list;
    }

    public final void setRespCode(String str) {
        this.respCode = str;
    }

    public final void setRespMessage(String str) {
        this.respMessage = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "UpiPluginBankHealthApiResponse(status=" + this.status + ", respCode=" + this.respCode + ", respMessage=" + this.respMessage + ", accountList=" + this.accountList + ")";
    }

    public /* synthetic */ UpiPluginBankHealthApiResponse(String str, String str2, String str3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : list);
    }

    public UpiPluginBankHealthApiResponse(String str, String str2, String str3, List<UpiPluginBankHealthAccount> list) {
        this.status = str;
        this.respCode = str2;
        this.respMessage = str3;
        this.accountList = list;
    }
}
