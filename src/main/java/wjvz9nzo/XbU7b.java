package wjvz9nzo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        Object get();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AAnYcst {
        public final /* synthetic */ AAnYcst aXYSYCVY;
        public volatile Object eszJ2B0a;

        public MY3jR(AAnYcst aAnYcst) {
            this.aXYSYCVY = aAnYcst;
        }

        @Override // wjvz9nzo.XbU7b.AAnYcst
        public Object get() {
            if (this.eszJ2B0a == null) {
                synchronized (this) {
                    try {
                        if (this.eszJ2B0a == null) {
                            this.eszJ2B0a = Lx1jI.zDWsfFRp(this.aXYSYCVY.get());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.eszJ2B0a;
        }
    }

    public static AAnYcst eszJ2B0a(AAnYcst aAnYcst) {
        return new MY3jR(aAnYcst);
    }
}
