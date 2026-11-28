package com.paytm.network.errorlogging;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/network/errorlogging/Context;", "", PaytmDbTables$ContactLogColumns.USER, "Lcom/paytm/network/errorlogging/User;", SFMiYa.COUNTLY_KEY_DEVICE, "Lcom/paytm/network/errorlogging/Device;", "<init>", "(Lcom/paytm/network/errorlogging/User;Lcom/paytm/network/errorlogging/Device;)V", "getUser", "()Lcom/paytm/network/errorlogging/User;", "setUser", "(Lcom/paytm/network/errorlogging/User;)V", "getDevice", "()Lcom/paytm/network/errorlogging/Device;", "setDevice", "(Lcom/paytm/network/errorlogging/Device;)V", "toString", "", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Context {
    private Device device;
    private User user;

    public Context(User user, Device device) {
        this.user = user;
        this.device = device;
    }

    public static /* synthetic */ Context copy$default(Context context, User user, Device device, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            user = context.user;
        }
        if ((i10 & 2) != 0) {
            device = context.device;
        }
        return context.copy(user, device);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final User getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Device getDevice() {
        return this.device;
    }

    public final Context copy(User user, Device device) {
        return new Context(user, device);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Context)) {
            return false;
        }
        Context context = (Context) other;
        return Intrinsics.areEqual(this.user, context.user) && Intrinsics.areEqual(this.device, context.device);
    }

    public final Device getDevice() {
        return this.device;
    }

    public final User getUser() {
        return this.user;
    }

    public int hashCode() {
        User user = this.user;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        Device device = this.device;
        return iHashCode + (device != null ? device.hashCode() : 0);
    }

    public final void setDevice(Device device) {
        this.device = device;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public String toString() {
        return "user=" + this.user + ", device=" + this.device;
    }
}
