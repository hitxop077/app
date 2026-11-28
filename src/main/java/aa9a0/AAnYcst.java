package aa9a0;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements U080F {
    public final IDClkQ0 njNibPNp;

    public /* synthetic */ AAnYcst(IDClkQ0 iDClkQ0) {
        this.njNibPNp = iDClkQ0;
    }

    public static boolean eLbhX59K(IDClkQ0 iDClkQ0, Object obj) {
        return (obj instanceof AAnYcst) && Intrinsics.areEqual(iDClkQ0, ((AAnYcst) obj).dUI84());
    }

    public static final /* synthetic */ AAnYcst eszJ2B0a(IDClkQ0 iDClkQ0) {
        return new AAnYcst(iDClkQ0);
    }

    public static String osx7Pl0E(IDClkQ0 iDClkQ0) {
        return "BaseRequestDelegate(job=" + iDClkQ0 + ')';
    }

    public static int zDWsfFRp(IDClkQ0 iDClkQ0) {
        return iDClkQ0.hashCode();
    }

    public final /* synthetic */ IDClkQ0 dUI84() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        return eLbhX59K(this.njNibPNp, obj);
    }

    public int hashCode() {
        return zDWsfFRp(this.njNibPNp);
    }

    public String toString() {
        return osx7Pl0E(this.njNibPNp);
    }

    public static IDClkQ0 aXYSYCVY(IDClkQ0 iDClkQ0) {
        return iDClkQ0;
    }
}
