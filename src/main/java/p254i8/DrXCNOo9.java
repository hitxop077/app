package p254i8;

import androidx.room.JQAVH;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class DrXCNOo9 extends JQAVH {
    @Override // androidx.room.JQAVH
    public final void bind(LNd998w lNd998w, Object obj) {
        VX4rr vX4rr = (VX4rr) obj;
        lNd998w.sMxPLer(1, vX4rr.eszJ2B0a);
        String str = vX4rr.aXYSYCVY;
        if (str == null) {
            lNd998w.eImdmIyv(2);
        } else {
            lNd998w.mdZSo(2, str);
        }
        String str2 = vX4rr.eLbhX59K;
        if (str2 == null) {
            lNd998w.eImdmIyv(3);
        } else {
            lNd998w.mdZSo(3, str2);
        }
        String str3 = vX4rr.zDWsfFRp;
        if (str3 == null) {
            lNd998w.eImdmIyv(4);
        } else {
            lNd998w.mdZSo(4, str3);
        }
        String str4 = vX4rr.ivfTYNl;
        if (str4 == null) {
            lNd998w.eImdmIyv(5);
        } else {
            lNd998w.mdZSo(5, str4);
        }
        lNd998w.sMxPLer(6, vX4rr.osx7Pl0E ? 1L : 0L);
        String str5 = vX4rr.dUI84;
        if (str5 == null) {
            lNd998w.eImdmIyv(7);
        } else {
            lNd998w.mdZSo(7, str5);
        }
        String str6 = vX4rr.oZ7qYn;
        if (str6 == null) {
            lNd998w.eImdmIyv(8);
        } else {
            lNd998w.mdZSo(8, str6);
        }
        lNd998w.sMxPLer(9, vX4rr.rjljd6i ? 1L : 0L);
        lNd998w.sMxPLer(10, vX4rr.zPJpxWz);
        lNd998w.sMxPLer(11, vX4rr.qLLw0g);
        lNd998w.sMxPLer(12, vX4rr.q1ORKN);
        String str7 = vX4rr.uTIfLNK0;
        if (str7 == null) {
            lNd998w.eImdmIyv(13);
        } else {
            lNd998w.mdZSo(13, str7);
        }
    }

    @Override // androidx.room.JQAVH
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `PBHawkEyeEvent` (`id`,`event_type`,`device_id`,`customer_id`,`event_data`,`filter_dimensions`,`longitude`,`latitude`,`default_location`,`priority`,`date_time`,`event_log_time`,`network_type`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
