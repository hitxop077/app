package wjevkne;

import java.util.Queue;
import wjvz9nzo.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public final wjvz9nzo.GU39Hcg eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final Queue zDWsfFRp = Bv3FS.dUI84(0);
        public int aXYSYCVY;
        public Object eLbhX59K;
        public int eszJ2B0a;

        public static AAnYcst eszJ2B0a(Object obj, int i10, int i11) {
            AAnYcst aAnYcst;
            Queue queue = zDWsfFRp;
            synchronized (queue) {
                aAnYcst = (AAnYcst) queue.poll();
            }
            if (aAnYcst == null) {
                aAnYcst = new AAnYcst();
            }
            aAnYcst.aXYSYCVY(obj, i10, i11);
            return aAnYcst;
        }

        public final void aXYSYCVY(Object obj, int i10, int i11) {
            this.eLbhX59K = obj;
            this.aXYSYCVY = i10;
            this.eszJ2B0a = i11;
        }

        public void eLbhX59K() {
            Queue queue = zDWsfFRp;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof AAnYcst) {
                AAnYcst aAnYcst = (AAnYcst) obj;
                if (this.aXYSYCVY == aAnYcst.aXYSYCVY && this.eszJ2B0a == aAnYcst.eszJ2B0a && this.eLbhX59K.equals(aAnYcst.eLbhX59K)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.eszJ2B0a * 31) + this.aXYSYCVY) * 31) + this.eLbhX59K.hashCode();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends wjvz9nzo.GU39Hcg {
        public MY3jR(long j10) {
            super(j10);
        }

        @Override // wjvz9nzo.GU39Hcg
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public void zPJpxWz(AAnYcst aAnYcst, Object obj) {
            aAnYcst.eLbhX59K();
        }
    }

    public XbU7b(long j10) {
        this.eszJ2B0a = new MY3jR(j10);
    }

    public void aXYSYCVY(Object obj, int i10, int i11, Object obj2) {
        this.eszJ2B0a.qLLw0g(AAnYcst.eszJ2B0a(obj, i10, i11), obj2);
    }

    public Object eszJ2B0a(Object obj, int i10, int i11) {
        AAnYcst aAnYcstEszJ2B0a = AAnYcst.eszJ2B0a(obj, i10, i11);
        Object objDUI84 = this.eszJ2B0a.dUI84(aAnYcstEszJ2B0a);
        aAnYcstEszJ2B0a.eLbhX59K();
        return objDUI84;
    }
}
