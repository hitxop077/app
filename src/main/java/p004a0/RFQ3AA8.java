package p004a0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends Jg4Z0Io9 {
    public static RFQ3AA8 eszJ2B0a;

    public static synchronized RFQ3AA8 zDWsfFRp() {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = new RFQ3AA8();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    @Override // p004a0.Jg4Z0Io9
    public String aXYSYCVY() {
        return "firebase_performance_collection_enabled";
    }

    @Override // p004a0.Jg4Z0Io9
    public String eszJ2B0a() {
        return "isEnabled";
    }
}
