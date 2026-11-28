package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u001d\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R2\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010¨\u0006%"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/PSPWiseLinkedDetail;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "vpa", "", "mpinSet", CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED, "Ljava/util/ArrayList;", "Lnet/one97/paytm/scanner/models/singleapi/CredsAllowedV2;", "Lkotlin/collections/ArrayList;", "pspName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "getVpa", "()Ljava/lang/String;", "setVpa", "(Ljava/lang/String;)V", "getMpinSet", "setMpinSet", "getCredsAllowed", "()Ljava/util/ArrayList;", "setCredsAllowed", "(Ljava/util/ArrayList;)V", "getPspName", "setPspName", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PSPWiseLinkedDetail extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
    private ArrayList<CredsAllowedV2> credsAllowed;

    @SerializedName("mpinSet")
    private String mpinSet;

    @SerializedName("pspName")
    private String pspName;

    @SerializedName("vpa")
    private String vpa;

    public PSPWiseLinkedDetail(String str, String str2, ArrayList<CredsAllowedV2> arrayList, String str3) {
        this.vpa = str;
        this.mpinSet = str2;
        this.credsAllowed = arrayList;
        this.pspName = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PSPWiseLinkedDetail copy$default(PSPWiseLinkedDetail pSPWiseLinkedDetail, String str, String str2, ArrayList arrayList, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pSPWiseLinkedDetail.vpa;
        }
        if ((i10 & 2) != 0) {
            str2 = pSPWiseLinkedDetail.mpinSet;
        }
        if ((i10 & 4) != 0) {
            arrayList = pSPWiseLinkedDetail.credsAllowed;
        }
        if ((i10 & 8) != 0) {
            str3 = pSPWiseLinkedDetail.pspName;
        }
        return pSPWiseLinkedDetail.copy(str, str2, arrayList, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMpinSet() {
        return this.mpinSet;
    }

    public final ArrayList<CredsAllowedV2> component3() {
        return this.credsAllowed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    public final PSPWiseLinkedDetail copy(String vpa, String mpinSet, ArrayList<CredsAllowedV2> credsAllowed, String pspName) {
        return new PSPWiseLinkedDetail(vpa, mpinSet, credsAllowed, pspName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PSPWiseLinkedDetail)) {
            return false;
        }
        PSPWiseLinkedDetail pSPWiseLinkedDetail = (PSPWiseLinkedDetail) other;
        return Intrinsics.areEqual(this.vpa, pSPWiseLinkedDetail.vpa) && Intrinsics.areEqual(this.mpinSet, pSPWiseLinkedDetail.mpinSet) && Intrinsics.areEqual(this.credsAllowed, pSPWiseLinkedDetail.credsAllowed) && Intrinsics.areEqual(this.pspName, pSPWiseLinkedDetail.pspName);
    }

    public final ArrayList<CredsAllowedV2> getCredsAllowed() {
        return this.credsAllowed;
    }

    public final String getMpinSet() {
        return this.mpinSet;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.vpa;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mpinSet;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<CredsAllowedV2> arrayList = this.credsAllowed;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str3 = this.pspName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setCredsAllowed(ArrayList<CredsAllowedV2> arrayList) {
        this.credsAllowed = arrayList;
    }

    public final void setMpinSet(String str) {
        this.mpinSet = str;
    }

    public final void setPspName(String str) {
        this.pspName = str;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public String toString() {
        return "PSPWiseLinkedDetail(vpa=" + this.vpa + ", mpinSet=" + this.mpinSet + ", credsAllowed=" + this.credsAllowed + ", pspName=" + this.pspName + ")";
    }
}
