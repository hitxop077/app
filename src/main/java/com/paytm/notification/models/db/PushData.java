package com.paytm.notification.models.db;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/paytm/notification/models/db/PushData;", "", "pushIdentifier", "", "expiry", "", "<init>", "(Ljava/lang/String;J)V", "id", "getId", "()J", "setId", "(J)V", "getPushIdentifier", "()Ljava/lang/String;", "setPushIdentifier", "(Ljava/lang/String;)V", "getExpiry", "setExpiry", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PushData {

    @SerializedName("expiry")
    private long expiry;
    private long id;

    @SerializedName("pushIdentifier")
    private String pushIdentifier;

    public PushData(String str, long j10) {
        this.pushIdentifier = str;
        this.expiry = j10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(PushData.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.paytm.notification.models.db.PushData");
        return Intrinsics.areEqual(this.pushIdentifier, ((PushData) other).pushIdentifier);
    }

    public final long getExpiry() {
        return this.expiry;
    }

    public final long getId() {
        return this.id;
    }

    public final String getPushIdentifier() {
        return this.pushIdentifier;
    }

    public int hashCode() {
        String str = this.pushIdentifier;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setExpiry(long j10) {
        this.expiry = j10;
    }

    public final void setId(long j10) {
        this.id = j10;
    }

    public final void setPushIdentifier(String str) {
        this.pushIdentifier = str;
    }
}
