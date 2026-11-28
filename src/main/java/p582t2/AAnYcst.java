package p582t2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final long aXYSYCVY;
    public final String eszJ2B0a;

    public AAnYcst(String channelUrl, long j10) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        this.eszJ2B0a = channelUrl;
        this.aXYSYCVY = j10;
    }

    public final long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Long.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "DBChannelUserEntryCrossRef(channelUrl=" + this.eszJ2B0a + ", userPrimaryKey=" + this.aXYSYCVY + ")";
    }
}
