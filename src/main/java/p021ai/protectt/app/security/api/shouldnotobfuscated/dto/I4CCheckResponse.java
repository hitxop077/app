package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006 "}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/I4CCheckResponse;", "", "status", "", "statusDesc", "listOfPackageName", "", "listOfBaseAppHash", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getListOfBaseAppHash", "()Ljava/util/List;", "setListOfBaseAppHash", "(Ljava/util/List;)V", "getListOfPackageName", "setListOfPackageName", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "getStatusDesc", "setStatusDesc", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class I4CCheckResponse {

    @SerializedName("listOfBaseAppHash")
    private List<String> listOfBaseAppHash;

    @SerializedName("listOfPackageName")
    private List<String> listOfPackageName;

    @SerializedName("status")
    private String status;

    @SerializedName("statusDesc")
    private String statusDesc;

    public I4CCheckResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ I4CCheckResponse copy$default(I4CCheckResponse i4CCheckResponse, String str, String str2, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = i4CCheckResponse.status;
        }
        if ((i10 & 2) != 0) {
            str2 = i4CCheckResponse.statusDesc;
        }
        if ((i10 & 4) != 0) {
            list = i4CCheckResponse.listOfPackageName;
        }
        if ((i10 & 8) != 0) {
            list2 = i4CCheckResponse.listOfBaseAppHash;
        }
        return i4CCheckResponse.copy(str, str2, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatusDesc() {
        return this.statusDesc;
    }

    public final List<String> component3() {
        return this.listOfPackageName;
    }

    public final List<String> component4() {
        return this.listOfBaseAppHash;
    }

    public final I4CCheckResponse copy(String status, String statusDesc, List<String> listOfPackageName, List<String> listOfBaseAppHash) {
        Intrinsics.checkNotNullParameter(listOfPackageName, "listOfPackageName");
        Intrinsics.checkNotNullParameter(listOfBaseAppHash, "listOfBaseAppHash");
        return new I4CCheckResponse(status, statusDesc, listOfPackageName, listOfBaseAppHash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof I4CCheckResponse)) {
            return false;
        }
        I4CCheckResponse i4CCheckResponse = (I4CCheckResponse) other;
        return Intrinsics.areEqual(this.status, i4CCheckResponse.status) && Intrinsics.areEqual(this.statusDesc, i4CCheckResponse.statusDesc) && Intrinsics.areEqual(this.listOfPackageName, i4CCheckResponse.listOfPackageName) && Intrinsics.areEqual(this.listOfBaseAppHash, i4CCheckResponse.listOfBaseAppHash);
    }

    public final List<String> getListOfBaseAppHash() {
        return this.listOfBaseAppHash;
    }

    public final List<String> getListOfPackageName() {
        return this.listOfPackageName;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusDesc() {
        return this.statusDesc;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.statusDesc;
        return this.listOfBaseAppHash.hashCode() + ((this.listOfPackageName.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public final void setListOfBaseAppHash(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.listOfBaseAppHash = list;
    }

    public final void setListOfPackageName(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.listOfPackageName = list;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setStatusDesc(String str) {
        this.statusDesc = str;
    }

    public String toString() {
        return "I4CCheckResponse(status=" + this.status + ", statusDesc=" + this.statusDesc + ", listOfPackageName=" + this.listOfPackageName + ", listOfBaseAppHash=" + this.listOfBaseAppHash + ")";
    }

    public I4CCheckResponse(String str, String str2, List<String> listOfPackageName, List<String> listOfBaseAppHash) {
        Intrinsics.checkNotNullParameter(listOfPackageName, "listOfPackageName");
        Intrinsics.checkNotNullParameter(listOfBaseAppHash, "listOfBaseAppHash");
        this.status = str;
        this.statusDesc = str2;
        this.listOfPackageName = listOfPackageName;
        this.listOfBaseAppHash = listOfBaseAppHash;
    }

    public /* synthetic */ I4CCheckResponse(String str, String str2, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list, (i10 & 8) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
