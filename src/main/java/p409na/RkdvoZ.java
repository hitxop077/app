package p409na;

import com.android.volley.toolbox.HttpClientStack;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RkdvoZ {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final RkdvoZ dUI84;
    public static final RkdvoZ eLbhX59K;
    public static final RkdvoZ ivfTYNl;
    public static final RkdvoZ oZ7qYn;
    public static final RkdvoZ osx7Pl0E;
    public static final RkdvoZ rjljd6i;
    public static final RkdvoZ zDWsfFRp;
    public static final List zPJpxWz;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RkdvoZ aXYSYCVY() {
            return RkdvoZ.dUI84;
        }

        public final RkdvoZ dUI84() {
            return RkdvoZ.zDWsfFRp;
        }

        public final RkdvoZ eLbhX59K() {
            return RkdvoZ.eLbhX59K;
        }

        public final List eszJ2B0a() {
            return RkdvoZ.zPJpxWz;
        }

        public final RkdvoZ ivfTYNl() {
            return RkdvoZ.rjljd6i;
        }

        public final RkdvoZ oZ7qYn() {
            return RkdvoZ.ivfTYNl;
        }

        public final RkdvoZ osx7Pl0E() {
            return RkdvoZ.osx7Pl0E;
        }

        public final RkdvoZ rjljd6i(String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            if (Intrinsics.areEqual(method, eLbhX59K().rjljd6i())) {
                return eLbhX59K();
            }
            if (Intrinsics.areEqual(method, dUI84().rjljd6i())) {
                return dUI84();
            }
            if (Intrinsics.areEqual(method, oZ7qYn().rjljd6i())) {
                return oZ7qYn();
            }
            if (Intrinsics.areEqual(method, osx7Pl0E().rjljd6i())) {
                return osx7Pl0E();
            }
            if (Intrinsics.areEqual(method, aXYSYCVY().rjljd6i())) {
                return aXYSYCVY();
            }
            if (Intrinsics.areEqual(method, zDWsfFRp().rjljd6i())) {
                return zDWsfFRp();
            }
            return Intrinsics.areEqual(method, ivfTYNl().rjljd6i()) ? ivfTYNl() : new RkdvoZ(method);
        }

        public final RkdvoZ zDWsfFRp() {
            return RkdvoZ.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    static {
        RkdvoZ rkdvoZ = new RkdvoZ("GET");
        eLbhX59K = rkdvoZ;
        RkdvoZ rkdvoZ2 = new RkdvoZ("POST");
        zDWsfFRp = rkdvoZ2;
        RkdvoZ rkdvoZ3 = new RkdvoZ("PUT");
        ivfTYNl = rkdvoZ3;
        RkdvoZ rkdvoZ4 = new RkdvoZ(HttpClientStack.HttpPatch.METHOD_NAME);
        osx7Pl0E = rkdvoZ4;
        RkdvoZ rkdvoZ5 = new RkdvoZ("DELETE");
        dUI84 = rkdvoZ5;
        RkdvoZ rkdvoZ6 = new RkdvoZ("HEAD");
        oZ7qYn = rkdvoZ6;
        RkdvoZ rkdvoZ7 = new RkdvoZ("OPTIONS");
        rjljd6i = rkdvoZ7;
        zPJpxWz = CollectionsKt.listOf((Object[]) new RkdvoZ[]{rkdvoZ, rkdvoZ2, rkdvoZ3, rkdvoZ4, rkdvoZ5, rkdvoZ6, rkdvoZ7});
    }

    public RkdvoZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.eszJ2B0a = value;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RkdvoZ) && Intrinsics.areEqual(this.eszJ2B0a, ((RkdvoZ) obj).eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public final String rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return this.eszJ2B0a;
    }
}
