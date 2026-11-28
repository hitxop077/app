package p419nj;

import Mj.UpiProfileDetail;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: nj.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJv\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0017J\u0010\u0010#\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b#\u0010\u0015J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b&\u0010'R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010+R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010(\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010+R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010(\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010+R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u00103R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00104\u001a\u0004\b5\u0010\u001d\"\u0004\b6\u00107R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00104\u001a\u0004\b8\u0010\u001d\"\u0004\b9\u00107R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b:\u0010\u001d¨\u0006;"}, d2 = {"Lnj/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "initialDelay", "pollTime", "maxTries", "LMj/Gyx10a;", "profileDetail", "", "", "newAccountAdded", "accountsToLink", "", "pollIntervalList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LMj/Gyx10a;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "getInitialDelayMilliSec", "()J", "getPollingTimeMilliSec", "getMaxRetriesInt", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()LMj/Gyx10a;", "component5", "()Ljava/util/List;", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LMj/Gyx10a;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lnj/AAnYcst;", "toString", "hashCode", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getInitialDelay", "setInitialDelay", "(Ljava/lang/String;)V", "getPollTime", "setPollTime", "getMaxTries", "setMaxTries", "LMj/Gyx10a;", "getProfileDetail", "setProfileDetail", "(LMj/Gyx10a;)V", "Ljava/util/List;", "getNewAccountAdded", "setNewAccountAdded", "(Ljava/util/List;)V", "getAccountsToLink", "setAccountsToLink", "getPollIntervalList", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CreateProfileResponseStatus extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName("accountsToLink")
    private List<Object> accountsToLink;

    @SerializedName("initialDelay")
    private String initialDelay;

    @SerializedName("maxTries")
    private String maxTries;

    @SerializedName("newAccountAdded")
    private List<Object> newAccountAdded;

    @SerializedName("pollIntervalList")
    private final List<Integer> pollIntervalList;

    @SerializedName("pollTime")
    private String pollTime;

    @SerializedName("profileDetail")
    private UpiProfileDetail profileDetail;

    public /* synthetic */ CreateProfileResponseStatus(String str, String str2, String str3, UpiProfileDetail upiProfileDetail, List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : upiProfileDetail, (i10 & 16) != 0 ? CollectionsKt.emptyList() : list, (i10 & 32) != 0 ? CollectionsKt.emptyList() : list2, (i10 & 64) != 0 ? null : list3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateProfileResponseStatus copy$default(CreateProfileResponseStatus createProfileResponseStatus, String str, String str2, String str3, UpiProfileDetail upiProfileDetail, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = createProfileResponseStatus.initialDelay;
        }
        if ((i10 & 2) != 0) {
            str2 = createProfileResponseStatus.pollTime;
        }
        if ((i10 & 4) != 0) {
            str3 = createProfileResponseStatus.maxTries;
        }
        if ((i10 & 8) != 0) {
            upiProfileDetail = createProfileResponseStatus.profileDetail;
        }
        if ((i10 & 16) != 0) {
            list = createProfileResponseStatus.newAccountAdded;
        }
        if ((i10 & 32) != 0) {
            list2 = createProfileResponseStatus.accountsToLink;
        }
        if ((i10 & 64) != 0) {
            list3 = createProfileResponseStatus.pollIntervalList;
        }
        List list4 = list2;
        List list5 = list3;
        List list6 = list;
        String str4 = str3;
        return createProfileResponseStatus.copy(str, str2, str4, upiProfileDetail, list6, list4, list5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInitialDelay() {
        return this.initialDelay;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPollTime() {
        return this.pollTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMaxTries() {
        return this.maxTries;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UpiProfileDetail getProfileDetail() {
        return this.profileDetail;
    }

    public final List<Object> component5() {
        return this.newAccountAdded;
    }

    public final List<Object> component6() {
        return this.accountsToLink;
    }

    public final List<Integer> component7() {
        return this.pollIntervalList;
    }

    public final CreateProfileResponseStatus copy(String initialDelay, String pollTime, String maxTries, UpiProfileDetail profileDetail, List<Object> newAccountAdded, List<Object> accountsToLink, List<Integer> pollIntervalList) {
        return new CreateProfileResponseStatus(initialDelay, pollTime, maxTries, profileDetail, newAccountAdded, accountsToLink, pollIntervalList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateProfileResponseStatus)) {
            return false;
        }
        CreateProfileResponseStatus createProfileResponseStatus = (CreateProfileResponseStatus) other;
        return Intrinsics.areEqual(this.initialDelay, createProfileResponseStatus.initialDelay) && Intrinsics.areEqual(this.pollTime, createProfileResponseStatus.pollTime) && Intrinsics.areEqual(this.maxTries, createProfileResponseStatus.maxTries) && Intrinsics.areEqual(this.profileDetail, createProfileResponseStatus.profileDetail) && Intrinsics.areEqual(this.newAccountAdded, createProfileResponseStatus.newAccountAdded) && Intrinsics.areEqual(this.accountsToLink, createProfileResponseStatus.accountsToLink) && Intrinsics.areEqual(this.pollIntervalList, createProfileResponseStatus.pollIntervalList);
    }

    public final List<Object> getAccountsToLink() {
        return this.accountsToLink;
    }

    public final String getInitialDelay() {
        return this.initialDelay;
    }

    public final long getInitialDelayMilliSec() {
        Long longOrNull;
        String str = this.initialDelay;
        if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    public final int getMaxRetriesInt() {
        Integer intOrNull;
        String str = this.maxTries;
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public final String getMaxTries() {
        return this.maxTries;
    }

    public final List<Object> getNewAccountAdded() {
        return this.newAccountAdded;
    }

    public final List<Integer> getPollIntervalList() {
        return this.pollIntervalList;
    }

    public final String getPollTime() {
        return this.pollTime;
    }

    public final long getPollingTimeMilliSec() {
        Long longOrNull;
        String str = this.pollTime;
        if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    public final UpiProfileDetail getProfileDetail() {
        return this.profileDetail;
    }

    public int hashCode() {
        String str = this.initialDelay;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pollTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.maxTries;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UpiProfileDetail upiProfileDetail = this.profileDetail;
        int iHashCode4 = (iHashCode3 + (upiProfileDetail == null ? 0 : upiProfileDetail.hashCode())) * 31;
        List<Object> list = this.newAccountAdded;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<Object> list2 = this.accountsToLink;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.pollIntervalList;
        return iHashCode6 + (list3 != null ? list3.hashCode() : 0);
    }

    public final void setAccountsToLink(List<Object> list) {
        this.accountsToLink = list;
    }

    public final void setInitialDelay(String str) {
        this.initialDelay = str;
    }

    public final void setMaxTries(String str) {
        this.maxTries = str;
    }

    public final void setNewAccountAdded(List<Object> list) {
        this.newAccountAdded = list;
    }

    public final void setPollTime(String str) {
        this.pollTime = str;
    }

    public final void setProfileDetail(UpiProfileDetail upiProfileDetail) {
        this.profileDetail = upiProfileDetail;
    }

    public String toString() {
        return "CreateProfileResponseStatus(initialDelay=" + this.initialDelay + ", pollTime=" + this.pollTime + ", maxTries=" + this.maxTries + ", profileDetail=" + this.profileDetail + ", newAccountAdded=" + this.newAccountAdded + ", accountsToLink=" + this.accountsToLink + ", pollIntervalList=" + this.pollIntervalList + ")";
    }

    public CreateProfileResponseStatus(String str, String str2, String str3, UpiProfileDetail upiProfileDetail, List<Object> list, List<Object> list2, List<Integer> list3) {
        this.initialDelay = str;
        this.pollTime = str2;
        this.maxTries = str3;
        this.profileDetail = upiProfileDetail;
        this.newAccountAdded = list;
        this.accountsToLink = list2;
        this.pollIntervalList = list3;
    }
}
