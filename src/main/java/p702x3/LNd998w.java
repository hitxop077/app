package p702x3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public final int aXYSYCVY;
    public final String eszJ2B0a;

    public LNd998w(String topic, int i10) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.eszJ2B0a = topic;
        this.aXYSYCVY = i10;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && this.aXYSYCVY == lNd998w.aXYSYCVY;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "EMQXTopic(topic=" + this.eszJ2B0a + ", qos=" + this.aXYSYCVY + ")";
    }
}
