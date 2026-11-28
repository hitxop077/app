package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/MetaData;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "npciHealthCategory", "", "npciHealthMsg", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getNpciHealthCategory", "()Ljava/lang/String;", "setNpciHealthCategory", "(Ljava/lang/String;)V", "getNpciHealthMsg", "setNpciHealthMsg", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MetaData extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("npciHealthCategory")
    private String npciHealthCategory;

    @SerializedName("npciHealthMsg")
    private String npciHealthMsg;

    public MetaData(String str, String str2) {
        this.npciHealthCategory = str;
        this.npciHealthMsg = str2;
    }

    public static /* synthetic */ MetaData copy$default(MetaData metaData, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = metaData.npciHealthCategory;
        }
        if ((i10 & 2) != 0) {
            str2 = metaData.npciHealthMsg;
        }
        return metaData.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNpciHealthCategory() {
        return this.npciHealthCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNpciHealthMsg() {
        return this.npciHealthMsg;
    }

    public final MetaData copy(String npciHealthCategory, String npciHealthMsg) {
        return new MetaData(npciHealthCategory, npciHealthMsg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaData)) {
            return false;
        }
        MetaData metaData = (MetaData) other;
        return Intrinsics.areEqual(this.npciHealthCategory, metaData.npciHealthCategory) && Intrinsics.areEqual(this.npciHealthMsg, metaData.npciHealthMsg);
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
        return "MetaData(npciHealthCategory=" + this.npciHealthCategory + ", npciHealthMsg=" + this.npciHealthMsg + ")";
    }
}
