package net.one97.storefront.view.viewmodel;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.storefront.modal.sfcommon.User;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/viewmodel/UserContext;", "Ljava/io/Serializable;", PaytmDbTables$ContactLogColumns.USER, "Lnet/one97/storefront/modal/sfcommon/User;", "mrequestid", "", "<init>", "(Lnet/one97/storefront/modal/sfcommon/User;Ljava/lang/String;)V", "getUser", "()Lnet/one97/storefront/modal/sfcommon/User;", "getMrequestid", "()Ljava/lang/String;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserContext implements Serializable {
    public static final int $stable = 8;

    @SerializedName("request_id")
    private final String mrequestid;

    @SerializedName(PaytmDbTables$ContactLogColumns.USER)
    private final User user;

    public UserContext(User user, String str) {
        this.user = user;
        this.mrequestid = str;
    }

    public static /* synthetic */ UserContext copy$default(UserContext userContext, User user, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            user = userContext.user;
        }
        if ((i10 & 2) != 0) {
            str = userContext.mrequestid;
        }
        return userContext.copy(user, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final User getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMrequestid() {
        return this.mrequestid;
    }

    public final UserContext copy(User user, String mrequestid) {
        return new UserContext(user, mrequestid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserContext)) {
            return false;
        }
        UserContext userContext = (UserContext) other;
        return Intrinsics.areEqual(this.user, userContext.user) && Intrinsics.areEqual(this.mrequestid, userContext.mrequestid);
    }

    public final String getMrequestid() {
        return this.mrequestid;
    }

    public final User getUser() {
        return this.user;
    }

    public int hashCode() {
        User user = this.user;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        String str = this.mrequestid;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "UserContext(user=" + this.user + ", mrequestid=" + this.mrequestid + ")";
    }

    public /* synthetic */ UserContext(User user, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(user, (i10 & 2) != 0 ? null : str);
    }
}
