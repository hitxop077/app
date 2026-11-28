package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/ProfileData;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "bankAccounts", "", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "<init>", "(Ljava/util/List;)V", "getBankAccounts", "()Ljava/util/List;", "setBankAccounts", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProfileData extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("bankAccounts")
    private List<VpaBankAccountDetail> bankAccounts;

    public ProfileData(List<VpaBankAccountDetail> list) {
        this.bankAccounts = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileData copy$default(ProfileData profileData, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = profileData.bankAccounts;
        }
        return profileData.copy(list);
    }

    public final List<VpaBankAccountDetail> component1() {
        return this.bankAccounts;
    }

    public final ProfileData copy(List<VpaBankAccountDetail> bankAccounts) {
        return new ProfileData(bankAccounts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProfileData) && Intrinsics.areEqual(this.bankAccounts, ((ProfileData) other).bankAccounts);
    }

    public final List<VpaBankAccountDetail> getBankAccounts() {
        return this.bankAccounts;
    }

    public int hashCode() {
        List<VpaBankAccountDetail> list = this.bankAccounts;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setBankAccounts(List<VpaBankAccountDetail> list) {
        this.bankAccounts = list;
    }

    public String toString() {
        return "ProfileData(bankAccounts=" + this.bankAccounts + ")";
    }
}
