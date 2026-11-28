package ntxkiwl;

import java.util.Objects;
import nuw20tz.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR {
    public final B7egvu.JQAVH aXYSYCVY;
    public final EnumC2137MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: ntxkiwl.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC2137MY3jR {
        PREVIEW_VIEW,
        SCREEN_FLASH_VIEW
    }

    public MY3jR(EnumC2137MY3jR enumC2137MY3jR, B7egvu.JQAVH jqavh) {
        this.eszJ2B0a = enumC2137MY3jR;
        this.aXYSYCVY = jqavh;
    }

    public B7egvu.JQAVH aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Objects.equals(this.aXYSYCVY, mY3jR.aXYSYCVY);
    }

    public EnumC2137MY3jR eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return Objects.hash(this.eszJ2B0a, this.aXYSYCVY);
    }
}
