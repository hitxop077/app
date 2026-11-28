package net.one97.storefront.modal.reco;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/modal/reco/RecoDismissModel;", "", "id", "", PaytmDbTables$EventLogColumns.COLUMN_TIME, "", "<init>", "(Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getTime", "()J", "setTime", "(J)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecoDismissModel {
    public static final int $stable = 8;

    @SerializedName("dismiss_id")
    private String id;

    @SerializedName("dismiss_time")
    private long time;

    public RecoDismissModel(String id2, long j10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.id = id2;
        this.time = j10;
    }

    public static /* synthetic */ RecoDismissModel copy$default(RecoDismissModel recoDismissModel, String str, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = recoDismissModel.id;
        }
        if ((i10 & 2) != 0) {
            j10 = recoDismissModel.time;
        }
        return recoDismissModel.copy(str, j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    public final RecoDismissModel copy(String id2, long time) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return new RecoDismissModel(id2, time);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecoDismissModel)) {
            return false;
        }
        RecoDismissModel recoDismissModel = (RecoDismissModel) other;
        return Intrinsics.areEqual(this.id, recoDismissModel.id) && this.time == recoDismissModel.time;
    }

    public final String getId() {
        return this.id;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + Long.hashCode(this.time);
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setTime(long j10) {
        this.time = j10;
    }

    public String toString() {
        return "RecoDismissModel(id=" + this.id + ", time=" + this.time + ")";
    }
}
