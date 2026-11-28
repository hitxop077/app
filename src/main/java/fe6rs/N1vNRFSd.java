package fe6rs;

import android.app.PendingIntent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static N1vNRFSd aXYSYCVY(int i10, int i11, int i12, long j10, long j11, List list, List list2) {
        if (i11 != 8) {
            return new W7Cnq5(i10, i11, i12, j10, j11, list, list2, null, null);
        }
        throw new IllegalArgumentException("REQUIRES_USER_CONFIRMATION state not supported.");
    }

    public static N1vNRFSd uYRSwDm(Bundle bundle) {
        return new W7Cnq5(bundle.getInt(p497q7.SFMiYa.SESSION_ID), bundle.getInt("status"), bundle.getInt("error_code"), bundle.getLong("bytes_downloaded"), bundle.getLong("total_bytes_to_download"), bundle.getStringArrayList("module_names"), bundle.getStringArrayList("languages"), (PendingIntent) bundle.getParcelable("user_confirmation_intent"), bundle.getParcelableArrayList("split_file_intents"));
    }

    public abstract PendingIntent dUI84();

    public abstract int eLbhX59K();

    public abstract long eszJ2B0a();

    public List ivfTYNl() {
        return qLLw0g() != null ? new ArrayList(qLLw0g()) : new ArrayList();
    }

    public abstract int oZ7qYn();

    public List osx7Pl0E() {
        return q1ORKN() != null ? new ArrayList(q1ORKN()) : new ArrayList();
    }

    public abstract List q1ORKN();

    public abstract List qLLw0g();

    public abstract int rjljd6i();

    public abstract List uTIfLNK0();

    public boolean zDWsfFRp() {
        int iRjljd6i = rjljd6i();
        return iRjljd6i == 0 || iRjljd6i == 5 || iRjljd6i == 6 || iRjljd6i == 7;
    }

    public abstract long zPJpxWz();
}
