package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZSCv5 implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ DbVfpSJ aXYSYCVY;
    public final String eszJ2B0a;

    public ZSCv5(DbVfpSJ dbVfpSJ, String str) {
        this.aXYSYCVY = dbVfpSJ;
        f5zilcb.VVpVRy.uTIfLNK0(str);
        this.eszJ2B0a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th2) {
        this.aXYSYCVY.dUI84().gA0EO().aXYSYCVY(this.eszJ2B0a, th2);
    }
}
