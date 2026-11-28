package p688wj;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class VVpVRy implements XbU7b {
    public final String aXYSYCVY;
    public final SFMiYa eszJ2B0a;

    public VVpVRy(SFMiYa screenName, String str) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a = screenName;
        this.aXYSYCVY = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return this.eszJ2B0a == vVpVRy.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, vVpVRy.aXYSYCVY);
    }

    @Override // p688wj.XbU7b
    public String eszJ2B0a() {
        String json = new Gson().toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "OpenScreenDescription(screenName=" + this.eszJ2B0a + ", extra=" + this.aXYSYCVY + ")";
    }
}
