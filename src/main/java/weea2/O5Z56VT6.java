package weea2;

import androidx.room.Qq2TyU2J;
import androidx.room.ZQB7k;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 implements NUIvmoc {
    public final androidx.room.Lx1jI aXYSYCVY;
    public final ZQB7k eLbhX59K;
    public final Qq2TyU2J eszJ2B0a;
    public final ZQB7k zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ZQB7k {
        public AAnYcst(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.Lx1jI {
        public MY3jR(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // androidx.room.Lx1jI
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public void bind(pg42gf77.W7Cnq5 w7Cnq5, Gyx10a gyx10a) {
            w7Cnq5.oG3PNj(1, gyx10a.aXYSYCVY());
            w7Cnq5.c1pvtY(2, androidx.work.XbU7b.q1ORKN(gyx10a.eszJ2B0a()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends ZQB7k {
        public RFQ3AA8(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "DELETE FROM WorkProgress";
        }
    }

    public O5Z56VT6(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
        this.aXYSYCVY = new MY3jR(qq2TyU2J);
        this.eLbhX59K = new AAnYcst(qq2TyU2J);
        this.zDWsfFRp = new RFQ3AA8(qq2TyU2J);
    }

    public static List eLbhX59K() {
        return Collections.EMPTY_LIST;
    }

    @Override // weea2.NUIvmoc
    public void aXYSYCVY(Gyx10a gyx10a) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        this.eszJ2B0a.beginTransaction();
        try {
            this.aXYSYCVY.insert(gyx10a);
            this.eszJ2B0a.setTransactionSuccessful();
        } finally {
            this.eszJ2B0a.endTransaction();
        }
    }

    @Override // weea2.NUIvmoc
    public void delete(String str) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.eLbhX59K.acquire();
        w7Cnq5Acquire.oG3PNj(1, str);
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.eLbhX59K.release(w7Cnq5Acquire);
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.eLbhX59K.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // weea2.NUIvmoc
    public void eszJ2B0a() {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.zDWsfFRp.acquire();
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.zDWsfFRp.release(w7Cnq5Acquire);
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.zDWsfFRp.release(w7Cnq5Acquire);
            throw th3;
        }
    }
}
