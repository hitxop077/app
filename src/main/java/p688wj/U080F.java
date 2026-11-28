package p688wj;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class U080F implements XbU7b {
    public final String aXYSYCVY;
    public final SFMiYa eszJ2B0a;

    public U080F(SFMiYa screenName, String str) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a = screenName;
        this.aXYSYCVY = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return this.eszJ2B0a == u080f.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, u080f.aXYSYCVY);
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
        return "ScreenRenderedDescription(screenName=" + this.eszJ2B0a + ", extra=" + this.aXYSYCVY + ")";
    }
}
