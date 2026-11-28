package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td {
    public final int eszJ2B0a;

    public /* synthetic */ UvR31Td(int i10) {
        this.eszJ2B0a = i10;
    }

    public static boolean eLbhX59K(int i10, Object obj) {
        return (obj instanceof UvR31Td) && i10 == ((UvR31Td) obj).osx7Pl0E();
    }

    public static final /* synthetic */ UvR31Td eszJ2B0a(int i10) {
        return new UvR31Td(i10);
    }

    public static String ivfTYNl(int i10) {
        return "PointerKeyboardModifiers(packedValue=" + i10 + ')';
    }

    public static int zDWsfFRp(int i10) {
        return Integer.hashCode(i10);
    }

    public boolean equals(Object obj) {
        return eLbhX59K(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return zDWsfFRp(this.eszJ2B0a);
    }

    public final /* synthetic */ int osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return ivfTYNl(this.eszJ2B0a);
    }

    public static int aXYSYCVY(int i10) {
        return i10;
    }
}
