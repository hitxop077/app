package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p104db.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/HarmfulListData;", "", "harmfulListLastRuleModify", "", "lastFetchedParamId", "", "addparmsList", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/Params;", "harmfulListUpdateFlag", "", "(Ljava/lang/String;ILjava/util/List;Z)V", "getAddparmsList", "()Ljava/util/List;", "getHarmfulListLastRuleModify", "()Ljava/lang/String;", "getHarmfulListUpdateFlag", "()Z", "getLastFetchedParamId", "()I", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class HarmfulListData {
    private final List<Params> addparmsList;
    private final String harmfulListLastRuleModify;
    private final boolean harmfulListUpdateFlag;
    private final int lastFetchedParamId;

    public HarmfulListData(String harmfulListLastRuleModify, int i10, List<Params> addparmsList, boolean z10) {
        Intrinsics.checkNotNullParameter(harmfulListLastRuleModify, "harmfulListLastRuleModify");
        Intrinsics.checkNotNullParameter(addparmsList, "addparmsList");
        this.harmfulListLastRuleModify = harmfulListLastRuleModify;
        this.lastFetchedParamId = i10;
        this.addparmsList = addparmsList;
        this.harmfulListUpdateFlag = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HarmfulListData copy$default(HarmfulListData harmfulListData, String str, int i10, List list, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = harmfulListData.harmfulListLastRuleModify;
        }
        if ((i11 & 2) != 0) {
            i10 = harmfulListData.lastFetchedParamId;
        }
        if ((i11 & 4) != 0) {
            list = harmfulListData.addparmsList;
        }
        if ((i11 & 8) != 0) {
            z10 = harmfulListData.harmfulListUpdateFlag;
        }
        return harmfulListData.copy(str, i10, list, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHarmfulListLastRuleModify() {
        return this.harmfulListLastRuleModify;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLastFetchedParamId() {
        return this.lastFetchedParamId;
    }

    public final List<Params> component3() {
        return this.addparmsList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHarmfulListUpdateFlag() {
        return this.harmfulListUpdateFlag;
    }

    public final HarmfulListData copy(String harmfulListLastRuleModify, int lastFetchedParamId, List<Params> addparmsList, boolean harmfulListUpdateFlag) {
        Intrinsics.checkNotNullParameter(harmfulListLastRuleModify, "harmfulListLastRuleModify");
        Intrinsics.checkNotNullParameter(addparmsList, "addparmsList");
        return new HarmfulListData(harmfulListLastRuleModify, lastFetchedParamId, addparmsList, harmfulListUpdateFlag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HarmfulListData)) {
            return false;
        }
        HarmfulListData harmfulListData = (HarmfulListData) other;
        return Intrinsics.areEqual(this.harmfulListLastRuleModify, harmfulListData.harmfulListLastRuleModify) && this.lastFetchedParamId == harmfulListData.lastFetchedParamId && Intrinsics.areEqual(this.addparmsList, harmfulListData.addparmsList) && this.harmfulListUpdateFlag == harmfulListData.harmfulListUpdateFlag;
    }

    public final List<Params> getAddparmsList() {
        return this.addparmsList;
    }

    public final String getHarmfulListLastRuleModify() {
        return this.harmfulListLastRuleModify;
    }

    public final boolean getHarmfulListUpdateFlag() {
        return this.harmfulListUpdateFlag;
    }

    public final int getLastFetchedParamId() {
        return this.lastFetchedParamId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public int hashCode() {
        int iHashCode = (this.addparmsList.hashCode() + Gyx10a.eszJ2B0a(this.lastFetchedParamId, this.harmfulListLastRuleModify.hashCode() * 31, 31)) * 31;
        boolean z10 = this.harmfulListUpdateFlag;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public String toString() {
        return "HarmfulListData(harmfulListLastRuleModify=" + this.harmfulListLastRuleModify + ", lastFetchedParamId=" + this.lastFetchedParamId + ", addparmsList=" + this.addparmsList + ", harmfulListUpdateFlag=" + this.harmfulListUpdateFlag + ")";
    }
}
