package X9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class MY3jR implements JQAVH {
        public final /* synthetic */ p134eb.MY3jR aXYSYCVY;

        public MY3jR(p134eb.MY3jR mY3jR) {
            this.aXYSYCVY = mY3jR;
        }

        @Override // p134eb.MY3jR
        public Object get() {
            return this.aXYSYCVY.get();
        }
    }

    public static JQAVH eszJ2B0a(p134eb.MY3jR mY3jR) {
        HicDZW.aXYSYCVY(mY3jR);
        return mY3jR instanceof JQAVH ? (JQAVH) mY3jR : new MY3jR(mY3jR);
    }
}
