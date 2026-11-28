package net.one97.paytm.upi.transaction.common.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.JQAVH, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ:\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001eR6\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/JQAVH;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/upi/transaction/common/models/Lx1jI;", "meta", "Ljava/util/ArrayList;", "Lnet/one97/paytm/upi/transaction/common/models/HicDZW;", "Lkotlin/collections/ArrayList;", "bankList", "<init>", "(Lnet/one97/paytm/upi/transaction/common/models/Lx1jI;Ljava/util/ArrayList;)V", "component1", "()Lnet/one97/paytm/upi/transaction/common/models/Lx1jI;", "component2", "()Ljava/util/ArrayList;", "copy", "(Lnet/one97/paytm/upi/transaction/common/models/Lx1jI;Ljava/util/ArrayList;)Lnet/one97/paytm/upi/transaction/common/models/JQAVH;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/upi/transaction/common/models/Lx1jI;", "getMeta", "setMeta", "(Lnet/one97/paytm/upi/transaction/common/models/Lx1jI;)V", "Ljava/util/ArrayList;", "getBankList", "setBankList", "(Ljava/util/ArrayList;)V", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MTUpiProfile extends IJRPaytmDataModel {

    @SerializedName("pillsDetails")
    private ArrayList<MTSFAccountDetail> bankList;

    @SerializedName("meta")
    private Meta meta;

    public MTUpiProfile(Meta meta, ArrayList<MTSFAccountDetail> arrayList) {
        this.meta = meta;
        this.bankList = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MTUpiProfile copy$default(MTUpiProfile mTUpiProfile, Meta meta, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            meta = mTUpiProfile.meta;
        }
        if ((i10 & 2) != 0) {
            arrayList = mTUpiProfile.bankList;
        }
        return mTUpiProfile.copy(meta, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Meta getMeta() {
        return this.meta;
    }

    public final ArrayList<MTSFAccountDetail> component2() {
        return this.bankList;
    }

    public final MTUpiProfile copy(Meta meta, ArrayList<MTSFAccountDetail> bankList) {
        return new MTUpiProfile(meta, bankList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MTUpiProfile)) {
            return false;
        }
        MTUpiProfile mTUpiProfile = (MTUpiProfile) other;
        return Intrinsics.areEqual(this.meta, mTUpiProfile.meta) && Intrinsics.areEqual(this.bankList, mTUpiProfile.bankList);
    }

    public final ArrayList<MTSFAccountDetail> getBankList() {
        return this.bankList;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public int hashCode() {
        Meta meta = this.meta;
        int iHashCode = (meta == null ? 0 : meta.hashCode()) * 31;
        ArrayList<MTSFAccountDetail> arrayList = this.bankList;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setBankList(ArrayList<MTSFAccountDetail> arrayList) {
        this.bankList = arrayList;
    }

    public final void setMeta(Meta meta) {
        this.meta = meta;
    }

    public String toString() {
        return "MTUpiProfile(meta=" + this.meta + ", bankList=" + this.bankList + ")";
    }
}
