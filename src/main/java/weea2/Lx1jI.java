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
public final class Lx1jI implements JQAVH {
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
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.Lx1jI {
        public MY3jR(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        @Override // androidx.room.Lx1jI
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public void bind(pg42gf77.W7Cnq5 w7Cnq5, HicDZW hicDZW) {
            w7Cnq5.oG3PNj(1, hicDZW.eszJ2B0a);
            w7Cnq5.sMxPLer(2, hicDZW.eszJ2B0a());
            w7Cnq5.sMxPLer(3, hicDZW.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends ZQB7k {
        public RFQ3AA8(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public Lx1jI(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
        this.aXYSYCVY = new MY3jR(qq2TyU2J);
        this.eLbhX59K = new AAnYcst(qq2TyU2J);
        this.zDWsfFRp = new RFQ3AA8(qq2TyU2J);
    }

    public static List oZ7qYn() {
        return Collections.EMPTY_LIST;
    }

    @Override // weea2.JQAVH
    public HicDZW aXYSYCVY(String str, int i10) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        fsJiNjANOZ7qYn.oG3PNj(1, str);
        fsJiNjANOZ7qYn.sMxPLer(2, i10);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            return cursorDUI84.moveToFirst() ? new HicDZW(cursorDUI84.getString(androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "work_spec_id")), cursorDUI84.getInt(androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "generation")), cursorDUI84.getInt(androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "system_id"))) : null;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // weea2.JQAVH
    public void dUI84(String str) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.zDWsfFRp.acquire();
        w7Cnq5Acquire.oG3PNj(1, str);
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

    @Override // weea2.JQAVH
    public List ivfTYNl() {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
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

    @Override // weea2.JQAVH
    public void osx7Pl0E(String str, int i10) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.eLbhX59K.acquire();
        w7Cnq5Acquire.oG3PNj(1, str);
        w7Cnq5Acquire.sMxPLer(2, i10);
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

    @Override // weea2.JQAVH
    public void zDWsfFRp(HicDZW hicDZW) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        this.eszJ2B0a.beginTransaction();
        try {
            this.aXYSYCVY.insert(hicDZW);
            this.eszJ2B0a.setTransactionSuccessful();
        } finally {
            this.eszJ2B0a.endTransaction();
        }
    }
}
