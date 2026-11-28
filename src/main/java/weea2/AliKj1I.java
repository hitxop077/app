package weea2;

import android.database.Cursor;
import androidx.room.FsJiNjAN;
import androidx.room.Qq2TyU2J;
import androidx.room.ZQB7k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AliKj1I implements PGzD6265 {
    public final androidx.room.Lx1jI aXYSYCVY;
    public final ZQB7k eLbhX59K;
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ZQB7k {
        public AAnYcst(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.Lx1jI {
        public MY3jR(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // androidx.room.Lx1jI
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public void bind(pg42gf77.W7Cnq5 w7Cnq5, IMpOqqn iMpOqqn) {
            w7Cnq5.oG3PNj(1, iMpOqqn.eszJ2B0a());
            w7Cnq5.oG3PNj(2, iMpOqqn.aXYSYCVY());
        }
    }

    public AliKj1I(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
        this.aXYSYCVY = new MY3jR(qq2TyU2J);
        this.eLbhX59K = new AAnYcst(qq2TyU2J);
    }

    public static List ivfTYNl() {
        return Collections.EMPTY_LIST;
    }

    @Override // weea2.PGzD6265
    public List eLbhX59K(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        fsJiNjANOZ7qYn.oG3PNj(1, str);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
            while (cursorDUI84.moveToNext()) {
                arrayList.add(cursorDUI84.getString(0));
            }
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
            return arrayList;
        } catch (Throwable th2) {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
            throw th2;
        }
    }

    @Override // weea2.PGzD6265
    public void eszJ2B0a(String str) {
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

    @Override // weea2.PGzD6265
    public void zDWsfFRp(IMpOqqn iMpOqqn) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        this.eszJ2B0a.beginTransaction();
        try {
            this.aXYSYCVY.insert(iMpOqqn);
            this.eszJ2B0a.setTransactionSuccessful();
        } finally {
            this.eszJ2B0a.endTransaction();
        }
    }
}
