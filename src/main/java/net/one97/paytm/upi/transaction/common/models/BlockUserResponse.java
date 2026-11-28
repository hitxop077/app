package net.one97.paytm.upi.transaction.common.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.H8UuVVi;

/* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ$\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ:\u0010\u000e\u001a\u00020\u00002\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R6\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010 R%\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048F¢\u0006\u0006\u001a\u0004\b!\u0010\u000b¨\u0006#"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/H8UuVVi;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/upi/transaction/common/models/AAnYcst;", "Lkotlin/collections/ArrayList;", "blockUserMap", "", "requestId", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;)V", "component1", "()Ljava/util/ArrayList;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/ArrayList;Ljava/lang/String;)Lnet/one97/paytm/upi/transaction/common/models/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "getBlockUserMap", "setBlockUserMap", "(Ljava/util/ArrayList;)V", "Ljava/lang/String;", "getRequestId", "setRequestId", "(Ljava/lang/String;)V", "getBlockedUserList", "blockedUserList", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BlockUserResponse extends H8UuVVi {

    @SerializedName("respDetails")
    private ArrayList<BlockedUserItem> blockUserMap;

    @SerializedName("requestId")
    private String requestId;

    public BlockUserResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BlockUserResponse copy$default(BlockUserResponse blockUserResponse, ArrayList arrayList, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = blockUserResponse.blockUserMap;
        }
        if ((i10 & 2) != 0) {
            str = blockUserResponse.requestId;
        }
        return blockUserResponse.copy(arrayList, str);
    }

    public final ArrayList<BlockedUserItem> component1() {
        return this.blockUserMap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final BlockUserResponse copy(ArrayList<BlockedUserItem> blockUserMap, String requestId) {
        return new BlockUserResponse(blockUserMap, requestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockUserResponse)) {
            return false;
        }
        BlockUserResponse blockUserResponse = (BlockUserResponse) other;
        return Intrinsics.areEqual(this.blockUserMap, blockUserResponse.blockUserMap) && Intrinsics.areEqual(this.requestId, blockUserResponse.requestId);
    }

    public final ArrayList<BlockedUserItem> getBlockUserMap() {
        return this.blockUserMap;
    }

    public final ArrayList<BlockedUserItem> getBlockedUserList() {
        return this.blockUserMap;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public int hashCode() {
        ArrayList<BlockedUserItem> arrayList = this.blockUserMap;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        String str = this.requestId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setBlockUserMap(ArrayList<BlockedUserItem> arrayList) {
        this.blockUserMap = arrayList;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public String toString() {
        return "BlockUserResponse(blockUserMap=" + this.blockUserMap + ", requestId=" + this.requestId + ")";
    }

    public /* synthetic */ BlockUserResponse(ArrayList arrayList, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : arrayList, (i10 & 2) != 0 ? null : str);
    }

    public BlockUserResponse(ArrayList<BlockedUserItem> arrayList, String str) {
        this.blockUserMap = arrayList;
        this.requestId = str;
    }
}
