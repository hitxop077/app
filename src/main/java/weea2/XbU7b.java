package weea2;

import android.database.Cursor;
import androidx.room.FsJiNjAN;
import androidx.room.Qq2TyU2J;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements N1vNRFSd {
    public final androidx.room.Lx1jI aXYSYCVY;
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.Lx1jI {
        public MY3jR(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // androidx.room.Lx1jI
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public void bind(pg42gf77.W7Cnq5 w7Cnq5, LNd998w lNd998w) {
            w7Cnq5.oG3PNj(1, lNd998w.eszJ2B0a());
            if (lNd998w.aXYSYCVY() == null) {
                w7Cnq5.eImdmIyv(2);
            } else {
                w7Cnq5.sMxPLer(2, lNd998w.aXYSYCVY().longValue());
            }
        }
    }

    public XbU7b(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
        this.aXYSYCVY = new MY3jR(qq2TyU2J);
    }

    public static List eLbhX59K() {
        return Collections.EMPTY_LIST;
    }

    @Override // weea2.N1vNRFSd
    public Long aXYSYCVY(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT long_value FROM Preference where `key`=?", 1);
        fsJiNjANOZ7qYn.oG3PNj(1, str);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Long lValueOf = null;
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            if (cursorDUI84.moveToFirst() && !cursorDUI84.isNull(0)) {
                lValueOf = Long.valueOf(cursorDUI84.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // weea2.N1vNRFSd
    public void eszJ2B0a(LNd998w lNd998w) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        this.eszJ2B0a.beginTransaction();
        try {
            this.aXYSYCVY.insert(lNd998w);
            this.eszJ2B0a.setTransactionSuccessful();
        } finally {
            this.eszJ2B0a.endTransaction();
        }
    }
}
