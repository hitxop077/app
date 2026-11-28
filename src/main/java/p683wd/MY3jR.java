package p683wd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MY3jR {
    public static MY3jR aXYSYCVY;
    public InterfaceC2317MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: wd.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2317MY3jR {
        void eszJ2B0a(Boolean bool);
    }

    public static MY3jR eszJ2B0a() {
        if (aXYSYCVY == null) {
            aXYSYCVY = new MY3jR();
        }
        return aXYSYCVY;
    }

    public void aXYSYCVY(InterfaceC2317MY3jR interfaceC2317MY3jR) {
        this.eszJ2B0a = interfaceC2317MY3jR;
    }

    public void eLbhX59K(boolean z10) {
        InterfaceC2317MY3jR interfaceC2317MY3jR = this.eszJ2B0a;
        if (interfaceC2317MY3jR != null) {
            interfaceC2317MY3jR.eszJ2B0a(Boolean.valueOf(z10));
        }
    }
}
