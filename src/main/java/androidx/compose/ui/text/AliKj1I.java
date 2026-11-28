package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AliKj1I {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final AliKj1I zDWsfFRp = new AliKj1I();
    public final int aXYSYCVY;
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AliKj1I eszJ2B0a() {
            return AliKj1I.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ AliKj1I(int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10);
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AliKj1I)) {
            return false;
        }
        AliKj1I aliKj1I = (AliKj1I) obj;
        return this.eszJ2B0a == aliKj1I.eszJ2B0a && JQAVH.dUI84(this.aXYSYCVY, aliKj1I.aXYSYCVY);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.eszJ2B0a) * 31) + JQAVH.oZ7qYn(this.aXYSYCVY);
    }

    public String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.eszJ2B0a + ", emojiSupportMatch=" + ((Object) JQAVH.rjljd6i(this.aXYSYCVY)) + ')';
    }

    public final AliKj1I zDWsfFRp(AliKj1I aliKj1I) {
        return aliKj1I == null ? this : aliKj1I;
    }

    public AliKj1I(boolean z10) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = JQAVH.aXYSYCVY.aXYSYCVY();
    }

    public AliKj1I(int i10, boolean z10) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
    }

    public AliKj1I() {
        this(JQAVH.aXYSYCVY.aXYSYCVY(), false, null);
    }
}
