package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/MetaDetailsV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "npciHealthCategory", "", "npciHealthMsg", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getNpciHealthCategory", "()Ljava/lang/String;", "setNpciHealthCategory", "(Ljava/lang/String;)V", "getNpciHealthMsg", "setNpciHealthMsg", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MetaDetailsV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("npciHealthCategory")
    private String npciHealthCategory;

    @SerializedName("npciHealthMsg")
    private String npciHealthMsg;

    public MetaDetailsV2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ MetaDetailsV2 copy$default(MetaDetailsV2 metaDetailsV2, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = metaDetailsV2.npciHealthCategory;
        }
        if ((i10 & 2) != 0) {
            str2 = metaDetailsV2.npciHealthMsg;
        }
        return metaDetailsV2.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNpciHealthCategory() {
        return this.npciHealthCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNpciHealthMsg() {
        return this.npciHealthMsg;
    }

    public final MetaDetailsV2 copy(String npciHealthCategory, String npciHealthMsg) {
        return new MetaDetailsV2(npciHealthCategory, npciHealthMsg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaDetailsV2)) {
            return false;
        }
        MetaDetailsV2 metaDetailsV2 = (MetaDetailsV2) other;
        return Intrinsics.areEqual(this.npciHealthCategory, metaDetailsV2.npciHealthCategory) && Intrinsics.areEqual(this.npciHealthMsg, metaDetailsV2.npciHealthMsg);
    }

    public final String getNpciHealthCategory() {
        return this.npciHealthCategory;
    }

    public final String getNpciHealthMsg() {
        return this.npciHealthMsg;
    }

    public int hashCode() {
        String str = this.npciHealthCategory;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.npciHealthMsg;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setNpciHealthCategory(String str) {
        this.npciHealthCategory = str;
    }

    public final void setNpciHealthMsg(String str) {
        this.npciHealthMsg = str;
    }

    public String toString() {
        return "MetaDetailsV2(npciHealthCategory=" + this.npciHealthCategory + ", npciHealthMsg=" + this.npciHealthMsg + ")";
    }

    public /* synthetic */ MetaDetailsV2(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public MetaDetailsV2(String str, String str2) {
        this.npciHealthCategory = str;
        this.npciHealthMsg = str2;
    }
}
