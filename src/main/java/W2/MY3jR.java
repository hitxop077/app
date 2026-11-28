package W2;

import V2.Bv3FS;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import p309k2.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\u000b"}, d2 = {"LW2/MY3jR;", "LV2/Bv3FS;", "LW2/MY3jR$MY3jR;", "data", "<init>", "(LW2/MY3jR$MY3jR;)V", "LW2/MY3jR$MY3jR;", "getData", "()LW2/MY3jR$MY3jR;", "setData", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends Bv3FS {
    public static final int $stable = 8;

    @SerializedName("data")
    private C0216MY3jR data;

    /* JADX INFO: renamed from: W2.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"LW2/MY3jR$MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "Lk2/LNd998w;", "usersNotOnPaytm", "usersBlockedByOperator", "currentUserBlockedByUsers", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Ljava/util/List;", "getUsersNotOnPaytm", "()Ljava/util/List;", "setUsersNotOnPaytm", "(Ljava/util/List;)V", "getUsersBlockedByOperator", "setUsersBlockedByOperator", "getCurrentUserBlockedByUsers", "setCurrentUserBlockedByUsers", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0216MY3jR implements IJRDataModel {
        public static final int $stable = 8;

        @SerializedName("blockedByUsers")
        private List<? extends LNd998w> currentUserBlockedByUsers;

        @SerializedName("blockedByOperator")
        private List<? extends LNd998w> usersBlockedByOperator;

        @SerializedName("notOnPaytmUsers")
        private List<? extends LNd998w> usersNotOnPaytm;

        public C0216MY3jR() {
            this(null, null, null, 7, null);
        }

        public final List<LNd998w> getCurrentUserBlockedByUsers() {
            return this.currentUserBlockedByUsers;
        }

        public final List<LNd998w> getUsersBlockedByOperator() {
            return this.usersBlockedByOperator;
        }

        public final List<LNd998w> getUsersNotOnPaytm() {
            return this.usersNotOnPaytm;
        }

        public final void setCurrentUserBlockedByUsers(List<? extends LNd998w> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.currentUserBlockedByUsers = list;
        }

        public final void setUsersBlockedByOperator(List<? extends LNd998w> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.usersBlockedByOperator = list;
        }

        public final void setUsersNotOnPaytm(List<? extends LNd998w> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.usersNotOnPaytm = list;
        }

        public C0216MY3jR(List<? extends LNd998w> usersNotOnPaytm, List<? extends LNd998w> usersBlockedByOperator, List<? extends LNd998w> currentUserBlockedByUsers) {
            Intrinsics.checkNotNullParameter(usersNotOnPaytm, "usersNotOnPaytm");
            Intrinsics.checkNotNullParameter(usersBlockedByOperator, "usersBlockedByOperator");
            Intrinsics.checkNotNullParameter(currentUserBlockedByUsers, "currentUserBlockedByUsers");
            this.usersNotOnPaytm = usersNotOnPaytm;
            this.usersBlockedByOperator = usersBlockedByOperator;
            this.currentUserBlockedByUsers = currentUserBlockedByUsers;
        }

        public /* synthetic */ C0216MY3jR(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? CollectionsKt.emptyList() : list, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list2, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list3);
        }
    }

    public MY3jR() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final C0216MY3jR getData() {
        return this.data;
    }

    public final void setData(C0216MY3jR c0216MY3jR) {
        this.data = c0216MY3jR;
    }

    public /* synthetic */ MY3jR(C0216MY3jR c0216MY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : c0216MY3jR);
    }

    public MY3jR(C0216MY3jR c0216MY3jR) {
        this.data = c0216MY3jR;
    }
}
