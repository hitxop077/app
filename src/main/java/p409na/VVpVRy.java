package p409na;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VVpVRy {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final List aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public VVpVRy(String content, List parameters) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.eszJ2B0a = content;
        this.aXYSYCVY = parameters;
    }

    public final List aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int lastIndex = CollectionsKt.getLastIndex(this.aXYSYCVY);
        if (lastIndex < 0) {
            return null;
        }
        int i10 = 0;
        while (true) {
            Bv3FS bv3FS = (Bv3FS) this.aXYSYCVY.get(i10);
            if (StringsKt.equals(bv3FS.eLbhX59K(), name, true)) {
                return bv3FS.zDWsfFRp();
            }
            if (i10 == lastIndex) {
                return null;
            }
            i10++;
        }
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public String toString() {
        if (this.aXYSYCVY.isEmpty()) {
            return this.eszJ2B0a;
        }
        int length = this.eszJ2B0a.length();
        int i10 = 0;
        int length2 = 0;
        for (Bv3FS bv3FS : this.aXYSYCVY) {
            length2 += bv3FS.eLbhX59K().length() + bv3FS.zDWsfFRp().length() + 3;
        }
        StringBuilder sb2 = new StringBuilder(length + length2);
        sb2.append(this.eszJ2B0a);
        int lastIndex = CollectionsKt.getLastIndex(this.aXYSYCVY);
        if (lastIndex >= 0) {
            while (true) {
                Bv3FS bv3FS2 = (Bv3FS) this.aXYSYCVY.get(i10);
                sb2.append("; ");
                sb2.append(bv3FS2.eLbhX59K());
                sb2.append(SFMiYa.EQUAL_TO);
                String strZDWsfFRp = bv3FS2.zDWsfFRp();
                if (SFMiYa.eLbhX59K(strZDWsfFRp)) {
                    sb2.append(SFMiYa.zDWsfFRp(strZDWsfFRp));
                } else {
                    sb2.append(strZDWsfFRp);
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNull(string);
        return string;
    }
}
