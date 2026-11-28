package net.one97.paytm.eventflux.model.permission;

import com.paytm.eventflux.sdk.GU39Hcg;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/eventflux/model/permission/PermissionEvent;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "Lnet/one97/paytm/eventflux/model/permission/PermissionEvent$EventType;", "type", "", "", "permissions", "<init>", "(Lnet/one97/paytm/eventflux/model/permission/PermissionEvent$EventType;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "Lnet/one97/paytm/eventflux/model/permission/PermissionEvent$EventType;", "getType", "()Lnet/one97/paytm/eventflux/model/permission/PermissionEvent$EventType;", "Ljava/util/List;", "getPermissions", "()Ljava/util/List;", "EventType", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PermissionEvent extends GU39Hcg {
    private final List<String> permissions;
    private final EventType type;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/eventflux/model/permission/PermissionEvent$EventType;", "", "<init>", "(Ljava/lang/String;I)V", "GRANTED", "DENIED", "BLOCKED", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum EventType {
        GRANTED,
        DENIED,
        BLOCKED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }
    }

    public PermissionEvent(EventType type, List<String> permissions) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.type = type;
        this.permissions = permissions;
    }

    public final List<String> getPermissions() {
        return this.permissions;
    }

    public final EventType getType() {
        return this.type;
    }

    public String toString() {
        return "PermissionEvent(type=" + this.type + ", permissions=" + this.permissions + ")";
    }
}
