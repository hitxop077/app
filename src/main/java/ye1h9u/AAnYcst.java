package ye1h9u;

import android.view.KeyEvent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final KeyEvent eszJ2B0a;

    public /* synthetic */ AAnYcst(KeyEvent keyEvent) {
        this.eszJ2B0a = keyEvent;
    }

    public static boolean eLbhX59K(KeyEvent keyEvent, Object obj) {
        return (obj instanceof AAnYcst) && Intrinsics.areEqual(keyEvent, ((AAnYcst) obj).osx7Pl0E());
    }

    public static final /* synthetic */ AAnYcst eszJ2B0a(KeyEvent keyEvent) {
        return new AAnYcst(keyEvent);
    }

    public static String ivfTYNl(KeyEvent keyEvent) {
        return "KeyEvent(nativeKeyEvent=" + keyEvent + ')';
    }

    public static int zDWsfFRp(KeyEvent keyEvent) {
        return keyEvent.hashCode();
    }

    public boolean equals(Object obj) {
        return eLbhX59K(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return zDWsfFRp(this.eszJ2B0a);
    }

    public final /* synthetic */ KeyEvent osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return ivfTYNl(this.eszJ2B0a);
    }

    public static KeyEvent aXYSYCVY(KeyEvent keyEvent) {
        return keyEvent;
    }
}
