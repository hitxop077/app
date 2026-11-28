package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = ivfTYNl(0);
    public static final int zDWsfFRp = ivfTYNl(1);
    public static final int ivfTYNl = ivfTYNl(2);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return JQAVH.eLbhX59K;
        }

        public final int eLbhX59K() {
            return JQAVH.zDWsfFRp;
        }

        public final int eszJ2B0a() {
            return JQAVH.ivfTYNl;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ JQAVH(int i10) {
        this.eszJ2B0a = i10;
    }

    public static final boolean dUI84(int i10, int i11) {
        return i10 == i11;
    }

    public static int oZ7qYn(int i10) {
        return Integer.hashCode(i10);
    }

    public static boolean osx7Pl0E(int i10, Object obj) {
        return (obj instanceof JQAVH) && i10 == ((JQAVH) obj).zPJpxWz();
    }

    public static String rjljd6i(int i10) {
        if (i10 == eLbhX59K) {
            return "EmojiSupportMatch.Default";
        }
        if (i10 == zDWsfFRp) {
            return "EmojiSupportMatch.None";
        }
        if (i10 == ivfTYNl) {
            return "EmojiSupportMatch.All";
        }
        return "Invalid(value=" + i10 + ')';
    }

    public static final /* synthetic */ JQAVH zDWsfFRp(int i10) {
        return new JQAVH(i10);
    }

    public boolean equals(Object obj) {
        return osx7Pl0E(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return oZ7qYn(this.eszJ2B0a);
    }

    public String toString() {
        return rjljd6i(this.eszJ2B0a);
    }

    public final /* synthetic */ int zPJpxWz() {
        return this.eszJ2B0a;
    }

    public static int ivfTYNl(int i10) {
        return i10;
    }
}
