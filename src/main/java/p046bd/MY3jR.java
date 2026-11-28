package p046bd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final int oZ7qYn = 8;
    public final String aXYSYCVY;
    public final String dUI84;
    public final Integer eLbhX59K;
    public final Object eszJ2B0a;
    public final boolean ivfTYNl;
    public final String osx7Pl0E;
    public final Integer zDWsfFRp;

    /* JADX INFO: renamed from: bd.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0760MY3jR {
        public final String aXYSYCVY;
        public Integer dUI84;
        public boolean eLbhX59K;
        public final Object eszJ2B0a;
        public String ivfTYNl;
        public Integer osx7Pl0E;
        public String zDWsfFRp;

        public C0760MY3jR(Object obj, String contentDescription) {
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            this.eszJ2B0a = obj;
            this.aXYSYCVY = contentDescription;
        }

        public final C0760MY3jR aXYSYCVY(int i10) {
            this.dUI84 = Integer.valueOf(i10);
            return this;
        }

        public final C0760MY3jR eLbhX59K(boolean z10) {
            this.eLbhX59K = z10;
            return this;
        }

        public final MY3jR eszJ2B0a() {
            return new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.osx7Pl0E, this.dUI84, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, null);
        }
    }

    public /* synthetic */ MY3jR(Object obj, String str, Integer num, Integer num2, boolean z10, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, str, num, num2, z10, str2, str3);
    }

    public final Integer aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final String dUI84() {
        return this.osx7Pl0E;
    }

    public final Object eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final String ivfTYNl() {
        return this.dUI84;
    }

    public final boolean osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final Integer zDWsfFRp() {
        return this.eLbhX59K;
    }

    public MY3jR(Object obj, String str, Integer num, Integer num2, boolean z10, String str2, String str3) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = str;
        this.eLbhX59K = num;
        this.zDWsfFRp = num2;
        this.ivfTYNl = z10;
        this.osx7Pl0E = str2;
        this.dUI84 = str3;
    }
}
