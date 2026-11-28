package com.paytm.network.errorlogging;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/paytm/network/errorlogging/Events;", "", "event_json", "", "<init>", "(Ljava/lang/String;)V", "getEvent_json", "()Ljava/lang/String;", "setEvent_json", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Events {
    private String event_json;

    public Events() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Events copy$default(Events events, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = events.event_json;
        }
        return events.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEvent_json() {
        return this.event_json;
    }

    public final Events copy(String event_json) {
        return new Events(event_json);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Events) && Intrinsics.areEqual(this.event_json, ((Events) other).event_json);
    }

    public final String getEvent_json() {
        return this.event_json;
    }

    public int hashCode() {
        String str = this.event_json;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setEvent_json(String str) {
        this.event_json = str;
    }

    public String toString() {
        return "Events(event_json=" + this.event_json + ")";
    }

    public Events(String str) {
        this.event_json = str;
    }

    public /* synthetic */ Events(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
