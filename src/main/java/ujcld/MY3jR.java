package ujcld;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import wodoxfe.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final W7Cnq5 eszJ2B0a = new C2285MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements LNd998w {
        @Override // ujcld.MY3jR.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public List create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface LNd998w {
        Object create();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements wodoxfe.XbU7b {
        public final W7Cnq5 aXYSYCVY;
        public final wodoxfe.XbU7b eLbhX59K;
        public final LNd998w eszJ2B0a;

        public N1vNRFSd(wodoxfe.XbU7b xbU7b, LNd998w lNd998w, W7Cnq5 w7Cnq5) {
            this.eLbhX59K = xbU7b;
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = w7Cnq5;
        }

        @Override // wodoxfe.XbU7b
        public Object acquire() {
            Object objAcquire = this.eLbhX59K.acquire();
            if (objAcquire == null) {
                objAcquire = this.eszJ2B0a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    objAcquire.getClass().toString();
                }
            }
            if (objAcquire instanceof XbU7b) {
                ((XbU7b) objAcquire).osx7Pl0E().aXYSYCVY(false);
            }
            return objAcquire;
        }

        @Override // wodoxfe.XbU7b
        public boolean eszJ2B0a(Object obj) {
            if (obj instanceof XbU7b) {
                ((XbU7b) obj).osx7Pl0E().aXYSYCVY(true);
            }
            this.aXYSYCVY.eszJ2B0a(obj);
            return this.eLbhX59K.eszJ2B0a(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements W7Cnq5 {
        @Override // ujcld.MY3jR.W7Cnq5
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(List list) {
            list.clear();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface W7Cnq5 {
        void eszJ2B0a(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface XbU7b {
        ujcld.RFQ3AA8 osx7Pl0E();
    }

    public static wodoxfe.XbU7b aXYSYCVY(wodoxfe.XbU7b xbU7b, LNd998w lNd998w, W7Cnq5 w7Cnq5) {
        return new N1vNRFSd(xbU7b, lNd998w, w7Cnq5);
    }

    public static W7Cnq5 eLbhX59K() {
        return eszJ2B0a;
    }

    public static wodoxfe.XbU7b eszJ2B0a(wodoxfe.XbU7b xbU7b, LNd998w lNd998w) {
        return aXYSYCVY(xbU7b, lNd998w, eLbhX59K());
    }

    public static wodoxfe.XbU7b ivfTYNl() {
        return osx7Pl0E(20);
    }

    public static wodoxfe.XbU7b osx7Pl0E(int i10) {
        return aXYSYCVY(new GU39Hcg(i10), new AAnYcst(), new RFQ3AA8());
    }

    public static wodoxfe.XbU7b zDWsfFRp(int i10, LNd998w lNd998w) {
        return eszJ2B0a(new GU39Hcg(i10), lNd998w);
    }

    /* JADX INFO: renamed from: ujcld.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2285MY3jR implements W7Cnq5 {
        @Override // ujcld.MY3jR.W7Cnq5
        public void eszJ2B0a(Object obj) {
        }
    }
}
