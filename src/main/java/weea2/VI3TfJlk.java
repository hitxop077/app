package weea2;

import android.database.Cursor;
import androidx.room.FsJiNjAN;
import androidx.room.Qq2TyU2J;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk implements U080F {
    public final androidx.room.Lx1jI aXYSYCVY;
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.Lx1jI {
        public MY3jR(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // androidx.room.Lx1jI
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public void bind(pg42gf77.W7Cnq5 w7Cnq5, SFMiYa sFMiYa) {
            w7Cnq5.oG3PNj(1, sFMiYa.eszJ2B0a());
            w7Cnq5.oG3PNj(2, sFMiYa.aXYSYCVY());
        }
    }

    public VI3TfJlk(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
        this.aXYSYCVY = new MY3jR(qq2TyU2J);
    }

    public static List eLbhX59K() {
        return Collections.EMPTY_LIST;
    }

    @Override // weea2.U080F
    public void aXYSYCVY(SFMiYa sFMiYa) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        this.eszJ2B0a.beginTransaction();
        try {
            this.aXYSYCVY.insert(sFMiYa);
            this.eszJ2B0a.setTransactionSuccessful();
        } finally {
            this.eszJ2B0a.endTransaction();
        }
    }

    @Override // weea2.U080F
    public List eszJ2B0a(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT name FROM workname WHERE work_spec_id=?", 1);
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
}
