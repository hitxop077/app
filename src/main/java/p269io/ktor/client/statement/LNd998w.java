package p269io.ktor.client.statement;

import kotlin.jvm.internal.Intrinsics;
import p651va.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w {
    public final Object aXYSYCVY;
    public final MY3jR eszJ2B0a;

    public LNd998w(MY3jR expectedType, Object response) {
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        Intrinsics.checkNotNullParameter(response, "response");
        this.eszJ2B0a = expectedType;
        this.aXYSYCVY = response;
    }

    public final Object aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Object eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY);
    }

    public final MY3jR eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "HttpResponseContainer(expectedType=" + this.eszJ2B0a + ", response=" + this.aXYSYCVY + ')';
    }
}
