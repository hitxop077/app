package nuw20tz;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final androidx.camera.core.impl.ANa7XE aXYSYCVY;
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ O5Z56VT6 zDWsfFRp(MY3jR mY3jR, String str, String str2, androidx.camera.core.impl.ANa7XE aNa7XE, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            if ((i10 & 4) != 0) {
                aNa7XE = null;
            }
            return mY3jR.aXYSYCVY(str, str2, aNa7XE);
        }

        public final O5Z56VT6 aXYSYCVY(String primaryCameraId, String str, androidx.camera.core.impl.ANa7XE aNa7XE) {
            Intrinsics.checkNotNullParameter(primaryCameraId, "primaryCameraId");
            List listMutableListOf = CollectionsKt.mutableListOf(primaryCameraId);
            if (str != null) {
                listMutableListOf.add(str);
            }
            return eLbhX59K(listMutableListOf, aNa7XE);
        }

        public final O5Z56VT6 eLbhX59K(List cameraIds, androidx.camera.core.impl.ANa7XE aNa7XE) {
            Intrinsics.checkNotNullParameter(cameraIds, "cameraIds");
            return new O5Z56VT6(cameraIds, aNa7XE, null);
        }

        public final O5Z56VT6 eszJ2B0a(String primaryCameraId) {
            Intrinsics.checkNotNullParameter(primaryCameraId, "primaryCameraId");
            return zDWsfFRp(this, primaryCameraId, null, null, 6, null);
        }

        public final O5Z56VT6 ivfTYNl(androidx.camera.core.impl.LNd998w primaryInfo, androidx.camera.core.impl.LNd998w lNd998w) {
            Intrinsics.checkNotNullParameter(primaryInfo, "primaryInfo");
            String strIvfTYNl = lNd998w != null ? lNd998w.ivfTYNl() : null;
            androidx.camera.core.impl.ANa7XE aNa7XEGA0EO = primaryInfo.wtGiK9b().gA0EO();
            Intrinsics.checkNotNullExpressionValue(aNa7XEGA0EO, "getCompatibilityId(...)");
            String strIvfTYNl2 = primaryInfo.ivfTYNl();
            Intrinsics.checkNotNullExpressionValue(strIvfTYNl2, "getCameraId(...)");
            return aXYSYCVY(strIvfTYNl2, strIvfTYNl, aNa7XEGA0EO);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ O5Z56VT6(List list, androidx.camera.core.impl.ANa7XE aNa7XE, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, aNa7XE);
    }

    public static final O5Z56VT6 aXYSYCVY(androidx.camera.core.impl.LNd998w lNd998w, androidx.camera.core.impl.LNd998w lNd998w2) {
        return eLbhX59K.ivfTYNl(lNd998w, lNd998w2);
    }

    public static final O5Z56VT6 eszJ2B0a(String str) {
        return eLbhX59K.eszJ2B0a(str);
    }

    public final String eLbhX59K() {
        wodoxfe.HicDZW.zPJpxWz(this.eszJ2B0a.size() == 1, "getInternalId() is only available for single-camera identifiers.");
        return (String) CollectionsKt.first(this.eszJ2B0a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, o5z56vt6.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, o5z56vt6.aXYSYCVY);
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        androidx.camera.core.impl.ANa7XE aNa7XE = this.aXYSYCVY;
        return iHashCode + (aNa7XE != null ? aNa7XE.hashCode() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0037  */
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CameraIdentifier{cameraIds=");
        sb2.append(CollectionsKt.joinToString$default(this.eszJ2B0a, ",", null, null, 0, null, null, 62, null));
        androidx.camera.core.impl.ANa7XE aNa7XE = this.aXYSYCVY;
        if (aNa7XE != null) {
            str = ", compatId=" + aNa7XE;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append('}');
        return sb2.toString();
    }

    public O5Z56VT6(List list, androidx.camera.core.impl.ANa7XE aNa7XE) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = aNa7XE;
        wodoxfe.HicDZW.aXYSYCVY(!list.isEmpty(), "Camera ID set cannot be empty.");
    }
}
