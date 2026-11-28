package net.one97.paytm.network;

import android.content.Context;
import com.paytm.sprint.sdk.SprintConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.utils.PI2oT3rO;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public final long aXYSYCVY;
    public final PI2oT3rO.N1vNRFSd eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final Context zDWsfFRp;

    public N1vNRFSd(String id2, long j10, PI2oT3rO.N1vNRFSd payload, Context context, String eventType) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.eszJ2B0a = id2;
        this.aXYSYCVY = j10;
        this.eLbhX59K = payload;
        this.zDWsfFRp = context;
        this.ivfTYNl = eventType;
    }

    public final String aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final long eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && this.aXYSYCVY == n1vNRFSd.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, n1vNRFSd.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, n1vNRFSd.ivfTYNl);
    }

    public final Context eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a.hashCode() * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
    }

    public final PI2oT3rO.N1vNRFSd ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "EventData(id=" + this.eszJ2B0a + ", expiryTime=" + this.aXYSYCVY + ", payload=" + this.eLbhX59K + ", context=" + this.zDWsfFRp + ", eventType=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ N1vNRFSd(String str, long j10, PI2oT3rO.N1vNRFSd n1vNRFSd, Context context, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? ZQB7k.eszJ2B0a.ivfTYNl() + SprintConfig.DEFAULT_CACHE_TIMEOUT : j10, n1vNRFSd, context, str2);
    }
}
