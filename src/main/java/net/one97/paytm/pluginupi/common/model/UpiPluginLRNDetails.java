package net.one97.paytm.pluginupi.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.O5Z56VT6, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J \u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J~\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0011J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010(R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010%\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010%\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010(R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010%\u001a\u0004\b1\u0010\u0011\"\u0004\b2\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010%\u001a\u0004\b3\u0010\u0011\"\u0004\b4\u0010(R2\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00105\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u00108¨\u00069"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/O5Z56VT6;", "Ljava/io/Serializable;", "", PayUtility.LRN, p524r4.HicDZW.KEY_ACC_REF_ID, "status", SDKConstants.KEY_PER_TXN_LIMIT, "title", "subTitle", "logo", "Ljava/util/ArrayList;", "Lnet/one97/paytm/pluginupi/common/model/Lx1jI;", "Lkotlin/collections/ArrayList;", "upiPluginCredsAllowed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/ArrayList;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)Lnet/one97/paytm/pluginupi/common/model/O5Z56VT6;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLrn", "setLrn", "(Ljava/lang/String;)V", "getAccRefId", "setAccRefId", "getStatus", "setStatus", "getPerTxnLimit", "setPerTxnLimit", "getTitle", "setTitle", "getSubTitle", "setSubTitle", "getLogo", "setLogo", "Ljava/util/ArrayList;", "getUpiPluginCredsAllowed", "setUpiPluginCredsAllowed", "(Ljava/util/ArrayList;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginLRNDetails implements Serializable {
    public static final int $stable = 8;

    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName(alternate = {"logo"}, value = "logo-url")
    private String logo;

    @SerializedName(PayUtility.LRN)
    private String lrn;

    @SerializedName(SDKConstants.KEY_PER_TXN_LIMIT)
    private String perTxnLimit;

    @SerializedName("status")
    private String status;

    @SerializedName("subTitle")
    private String subTitle;

    @SerializedName("title")
    private String title;

    @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
    private ArrayList<Lx1jI> upiPluginCredsAllowed;

    public UpiPluginLRNDetails() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiPluginLRNDetails copy$default(UpiPluginLRNDetails upiPluginLRNDetails, String str, String str2, String str3, String str4, String str5, String str6, String str7, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginLRNDetails.lrn;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginLRNDetails.accRefId;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginLRNDetails.status;
        }
        if ((i10 & 8) != 0) {
            str4 = upiPluginLRNDetails.perTxnLimit;
        }
        if ((i10 & 16) != 0) {
            str5 = upiPluginLRNDetails.title;
        }
        if ((i10 & 32) != 0) {
            str6 = upiPluginLRNDetails.subTitle;
        }
        if ((i10 & 64) != 0) {
            str7 = upiPluginLRNDetails.logo;
        }
        if ((i10 & 128) != 0) {
            arrayList = upiPluginLRNDetails.upiPluginCredsAllowed;
        }
        String str8 = str7;
        ArrayList arrayList2 = arrayList;
        String str9 = str5;
        String str10 = str6;
        return upiPluginLRNDetails.copy(str, str2, str3, str4, str9, str10, str8, arrayList2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLrn() {
        return this.lrn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    public final ArrayList<Lx1jI> component8() {
        return this.upiPluginCredsAllowed;
    }

    public final UpiPluginLRNDetails copy(String lrn, String accRefId, String status, String perTxnLimit, String title, String subTitle, String logo, ArrayList<Lx1jI> upiPluginCredsAllowed) {
        Intrinsics.checkNotNullParameter(upiPluginCredsAllowed, "upiPluginCredsAllowed");
        return new UpiPluginLRNDetails(lrn, accRefId, status, perTxnLimit, title, subTitle, logo, upiPluginCredsAllowed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginLRNDetails)) {
            return false;
        }
        UpiPluginLRNDetails upiPluginLRNDetails = (UpiPluginLRNDetails) other;
        return Intrinsics.areEqual(this.lrn, upiPluginLRNDetails.lrn) && Intrinsics.areEqual(this.accRefId, upiPluginLRNDetails.accRefId) && Intrinsics.areEqual(this.status, upiPluginLRNDetails.status) && Intrinsics.areEqual(this.perTxnLimit, upiPluginLRNDetails.perTxnLimit) && Intrinsics.areEqual(this.title, upiPluginLRNDetails.title) && Intrinsics.areEqual(this.subTitle, upiPluginLRNDetails.subTitle) && Intrinsics.areEqual(this.logo, upiPluginLRNDetails.logo) && Intrinsics.areEqual(this.upiPluginCredsAllowed, upiPluginLRNDetails.upiPluginCredsAllowed);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getLrn() {
        return this.lrn;
    }

    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ArrayList<Lx1jI> getUpiPluginCredsAllowed() {
        return this.upiPluginCredsAllowed;
    }

    public int hashCode() {
        String str = this.lrn;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accRefId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.perTxnLimit;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.logo;
        return ((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.upiPluginCredsAllowed.hashCode();
    }

    public final void setAccRefId(String str) {
        this.accRefId = str;
    }

    public final void setLogo(String str) {
        this.logo = str;
    }

    public final void setLrn(String str) {
        this.lrn = str;
    }

    public final void setPerTxnLimit(String str) {
        this.perTxnLimit = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUpiPluginCredsAllowed(ArrayList<Lx1jI> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.upiPluginCredsAllowed = arrayList;
    }

    public String toString() {
        return "UpiPluginLRNDetails(lrn=" + this.lrn + ", accRefId=" + this.accRefId + ", status=" + this.status + ", perTxnLimit=" + this.perTxnLimit + ", title=" + this.title + ", subTitle=" + this.subTitle + ", logo=" + this.logo + ", upiPluginCredsAllowed=" + this.upiPluginCredsAllowed + ")";
    }

    public UpiPluginLRNDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, ArrayList<Lx1jI> upiPluginCredsAllowed) {
        Intrinsics.checkNotNullParameter(upiPluginCredsAllowed, "upiPluginCredsAllowed");
        this.lrn = str;
        this.accRefId = str2;
        this.status = str3;
        this.perTxnLimit = str4;
        this.title = str5;
        this.subTitle = str6;
        this.logo = str7;
        this.upiPluginCredsAllowed = upiPluginCredsAllowed;
    }

    public /* synthetic */ UpiPluginLRNDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? new ArrayList() : arrayList);
    }
}
