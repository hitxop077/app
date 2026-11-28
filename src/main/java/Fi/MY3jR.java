package Fi;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public final N1vNRFSd eszJ2B0a;

    public MY3jR(N1vNRFSd imageSource) {
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        this.eszJ2B0a = imageSource;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MY3jR) && this.eszJ2B0a == ((MY3jR) obj).eszJ2B0a;
    }

    public final N1vNRFSd eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "CameraAnalyticsModel(imageSource=" + this.eszJ2B0a + ")";
    }
}
