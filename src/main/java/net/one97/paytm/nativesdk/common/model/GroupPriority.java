package net.one97.paytm.nativesdk.common.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0000H\u0096\u0002J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/GroupPriority;", "", "groupPriority", "", "groupName", "", "<init>", "(ILjava/lang/String;)V", "getGroupPriority", "()I", "setGroupPriority", "(I)V", "getGroupName", "()Ljava/lang/String;", "setGroupName", "(Ljava/lang/String;)V", "compareTo", StateTabSnapshotBuilder.GROUP_OTHER, "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", "", "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GroupPriority implements Comparable<GroupPriority> {
    public static final int $stable = 8;
    private String groupName;
    private int groupPriority;

    public GroupPriority(int i10, String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.groupPriority = i10;
        this.groupName = groupName;
    }

    public static /* synthetic */ GroupPriority copy$default(GroupPriority groupPriority, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = groupPriority.groupPriority;
        }
        if ((i11 & 2) != 0) {
            str = groupPriority.groupName;
        }
        return groupPriority.copy(i10, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getGroupPriority() {
        return this.groupPriority;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    public final GroupPriority copy(int groupPriority, String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        return new GroupPriority(groupPriority, groupName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupPriority)) {
            return false;
        }
        GroupPriority groupPriority = (GroupPriority) other;
        return this.groupPriority == groupPriority.groupPriority && Intrinsics.areEqual(this.groupName, groupPriority.groupName);
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final int getGroupPriority() {
        return this.groupPriority;
    }

    public int hashCode() {
        return (Integer.hashCode(this.groupPriority) * 31) + this.groupName.hashCode();
    }

    public final void setGroupName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupName = str;
    }

    public final void setGroupPriority(int i10) {
        this.groupPriority = i10;
    }

    public String toString() {
        return "GroupPriority(groupPriority=" + this.groupPriority + ", groupName=" + this.groupName + ")";
    }

    @Override // java.lang.Comparable
    public int compareTo(GroupPriority other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int i10 = this.groupPriority;
        int i11 = other.groupPriority;
        if (i10 == i11) {
            return 0;
        }
        return i10 < i11 ? -1 : 1;
    }
}
