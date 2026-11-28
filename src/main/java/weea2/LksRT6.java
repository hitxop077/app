package weea2;

import android.database.Cursor;
import androidx.lifecycle.ZKBAd;
import androidx.room.FsJiNjAN;
import androidx.room.Qq2TyU2J;
import androidx.room.ZQB7k;
import androidx.work.EY5bX;
import androidx.work.QLaNltKD;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import n6gcj6.sMYe.vCeOCsg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class LksRT6 implements Jg4Z0Io9 {
    public final androidx.room.Lx1jI aXYSYCVY;
    public final ZQB7k dUI84;
    public final androidx.room.HicDZW eLbhX59K;
    public final Qq2TyU2J eszJ2B0a;
    public final ZQB7k ivfTYNl;
    public final ZQB7k jAM6dcNA;
    public final ZQB7k mTWLV;
    public final ZQB7k oZ7qYn;
    public final ZQB7k osx7Pl0E;
    public final ZQB7k q1ORKN;
    public final ZQB7k qLLw0g;
    public final ZQB7k rJCQt16;
    public final ZQB7k rjljd6i;
    public final ZQB7k uTIfLNK0;
    public final ZQB7k uYRSwDm;
    public final ZQB7k yxejkub;
    public final ZQB7k zDWsfFRp;
    public final ZQB7k zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class AAnYcst extends ZQB7k {
        public AAnYcst(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class AXWzg4r extends ZQB7k {
        public AXWzg4r(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class Bv3FS implements Callable {
        public final /* synthetic */ FsJiNjAN njNibPNp;

        public Bv3FS(FsJiNjAN fsJiNjAN) {
            this.njNibPNp = fsJiNjAN;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Boolean boolValueOf;
            Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(LksRT6.this.eszJ2B0a, this.njNibPNp, false, null);
            try {
                if (cursorDUI84.moveToFirst()) {
                    boolValueOf = Boolean.valueOf(cursorDUI84.getInt(0) != 0);
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                return boolValueOf;
            } finally {
                cursorDUI84.close();
            }
        }

        public void finalize() {
            this.njNibPNp.q1ORKN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class GU39Hcg extends ZQB7k {
        public GU39Hcg(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET stop_reason=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class Gyx10a extends ZQB7k {
        public Gyx10a(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class HicDZW implements Callable {
        public final /* synthetic */ FsJiNjAN njNibPNp;

        public HicDZW(FsJiNjAN fsJiNjAN) {
            this.njNibPNp = fsJiNjAN;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public List call() {
            LksRT6.this.eszJ2B0a.beginTransaction();
            try {
                Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(LksRT6.this.eszJ2B0a, this.njNibPNp, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorDUI84.moveToNext()) {
                        String string = cursorDUI84.getString(0);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorDUI84.getString(0);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorDUI84.moveToPosition(-1);
                    LksRT6.this.f4bPf(map);
                    LksRT6.this.d3penA(map2);
                    ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                    while (cursorDUI84.moveToNext()) {
                        String string3 = cursorDUI84.getString(0);
                        QLaNltKD.RFQ3AA8 rfq3aa8DUI84 = ItX6BnZf.dUI84(cursorDUI84.getInt(1));
                        androidx.work.XbU7b xbU7bAXYSYCVY = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(2));
                        int i10 = cursorDUI84.getInt(3);
                        int i11 = cursorDUI84.getInt(4);
                        arrayList.add(new JmXmcSi.RFQ3AA8(string3, rfq3aa8DUI84, xbU7bAXYSYCVY, cursorDUI84.getLong(14), cursorDUI84.getLong(15), cursorDUI84.getLong(16), new androidx.work.N1vNRFSd(ItX6BnZf.q1ORKN(cursorDUI84.getBlob(6)), ItX6BnZf.ivfTYNl(cursorDUI84.getInt(5)), cursorDUI84.getInt(7) != 0, cursorDUI84.getInt(8) != 0, cursorDUI84.getInt(9) != 0, cursorDUI84.getInt(10) != 0, cursorDUI84.getLong(11), cursorDUI84.getLong(12), ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(13))), i10, ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(17)), cursorDUI84.getLong(18), cursorDUI84.getLong(19), cursorDUI84.getInt(20), i11, cursorDUI84.getLong(21), cursorDUI84.getInt(22), (ArrayList) map.get(cursorDUI84.getString(0)), (ArrayList) map2.get(cursorDUI84.getString(0))));
                    }
                    LksRT6.this.eszJ2B0a.setTransactionSuccessful();
                    cursorDUI84.close();
                    LksRT6.this.eszJ2B0a.endTransaction();
                    return arrayList;
                } catch (Throwable th2) {
                    cursorDUI84.close();
                    throw th2;
                }
            } catch (Throwable th3) {
                LksRT6.this.eszJ2B0a.endTransaction();
                throw th3;
            }
        }

        public void finalize() {
            this.njNibPNp.q1ORKN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class JQAVH extends androidx.room.Lx1jI {
        public JQAVH(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.Lx1jI
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public void bind(pg42gf77.W7Cnq5 w7Cnq5, JmXmcSi jmXmcSi) {
            w7Cnq5.oG3PNj(1, jmXmcSi.eszJ2B0a);
            ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
            w7Cnq5.sMxPLer(2, ItX6BnZf.qLLw0g(jmXmcSi.aXYSYCVY));
            w7Cnq5.oG3PNj(3, jmXmcSi.eLbhX59K);
            w7Cnq5.oG3PNj(4, jmXmcSi.zDWsfFRp);
            w7Cnq5.c1pvtY(5, androidx.work.XbU7b.q1ORKN(jmXmcSi.ivfTYNl));
            w7Cnq5.c1pvtY(6, androidx.work.XbU7b.q1ORKN(jmXmcSi.osx7Pl0E));
            w7Cnq5.sMxPLer(7, jmXmcSi.dUI84);
            w7Cnq5.sMxPLer(8, jmXmcSi.oZ7qYn);
            w7Cnq5.sMxPLer(9, jmXmcSi.rjljd6i);
            w7Cnq5.sMxPLer(10, jmXmcSi.qLLw0g);
            w7Cnq5.sMxPLer(11, ItX6BnZf.eszJ2B0a(jmXmcSi.q1ORKN));
            w7Cnq5.sMxPLer(12, jmXmcSi.uTIfLNK0);
            w7Cnq5.sMxPLer(13, jmXmcSi.uYRSwDm);
            w7Cnq5.sMxPLer(14, jmXmcSi.yxejkub);
            w7Cnq5.sMxPLer(15, jmXmcSi.mTWLV);
            w7Cnq5.sMxPLer(16, jmXmcSi.rJCQt16 ? 1L : 0L);
            w7Cnq5.sMxPLer(17, ItX6BnZf.rjljd6i(jmXmcSi.jAM6dcNA));
            w7Cnq5.sMxPLer(18, jmXmcSi.rjljd6i());
            w7Cnq5.sMxPLer(19, jmXmcSi.osx7Pl0E());
            w7Cnq5.sMxPLer(20, jmXmcSi.dUI84());
            w7Cnq5.sMxPLer(21, jmXmcSi.oZ7qYn());
            w7Cnq5.sMxPLer(22, jmXmcSi.zPJpxWz());
            if (jmXmcSi.qLLw0g() == null) {
                w7Cnq5.eImdmIyv(23);
            } else {
                w7Cnq5.oG3PNj(23, jmXmcSi.qLLw0g());
            }
            androidx.work.N1vNRFSd n1vNRFSd = jmXmcSi.zPJpxWz;
            w7Cnq5.sMxPLer(24, ItX6BnZf.oZ7qYn(n1vNRFSd.osx7Pl0E()));
            w7Cnq5.c1pvtY(25, ItX6BnZf.eLbhX59K(n1vNRFSd.ivfTYNl()));
            w7Cnq5.sMxPLer(26, n1vNRFSd.rjljd6i() ? 1L : 0L);
            w7Cnq5.sMxPLer(27, n1vNRFSd.zPJpxWz() ? 1L : 0L);
            w7Cnq5.sMxPLer(28, n1vNRFSd.oZ7qYn() ? 1L : 0L);
            w7Cnq5.sMxPLer(29, n1vNRFSd.qLLw0g() ? 1L : 0L);
            w7Cnq5.sMxPLer(30, n1vNRFSd.aXYSYCVY());
            w7Cnq5.sMxPLer(31, n1vNRFSd.eszJ2B0a());
            w7Cnq5.c1pvtY(32, ItX6BnZf.zPJpxWz(n1vNRFSd.eLbhX59K()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends ZQB7k {
        public LNd998w(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return vCeOCsg.WeLRzvwwRUubgF;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class Lx1jI implements Callable {
        public final /* synthetic */ FsJiNjAN njNibPNp;

        public Lx1jI(FsJiNjAN fsJiNjAN) {
            this.njNibPNp = fsJiNjAN;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public List call() {
            LksRT6.this.eszJ2B0a.beginTransaction();
            try {
                Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(LksRT6.this.eszJ2B0a, this.njNibPNp, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorDUI84.moveToNext()) {
                        String string = cursorDUI84.getString(0);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorDUI84.getString(0);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorDUI84.moveToPosition(-1);
                    LksRT6.this.f4bPf(map);
                    LksRT6.this.d3penA(map2);
                    ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                    while (cursorDUI84.moveToNext()) {
                        String string3 = cursorDUI84.getString(0);
                        QLaNltKD.RFQ3AA8 rfq3aa8DUI84 = ItX6BnZf.dUI84(cursorDUI84.getInt(1));
                        androidx.work.XbU7b xbU7bAXYSYCVY = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(2));
                        int i10 = cursorDUI84.getInt(3);
                        int i11 = cursorDUI84.getInt(4);
                        arrayList.add(new JmXmcSi.RFQ3AA8(string3, rfq3aa8DUI84, xbU7bAXYSYCVY, cursorDUI84.getLong(14), cursorDUI84.getLong(15), cursorDUI84.getLong(16), new androidx.work.N1vNRFSd(ItX6BnZf.q1ORKN(cursorDUI84.getBlob(6)), ItX6BnZf.ivfTYNl(cursorDUI84.getInt(5)), cursorDUI84.getInt(7) != 0, cursorDUI84.getInt(8) != 0, cursorDUI84.getInt(9) != 0, cursorDUI84.getInt(10) != 0, cursorDUI84.getLong(11), cursorDUI84.getLong(12), ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(13))), i10, ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(17)), cursorDUI84.getLong(18), cursorDUI84.getLong(19), cursorDUI84.getInt(20), i11, cursorDUI84.getLong(21), cursorDUI84.getInt(22), (ArrayList) map.get(cursorDUI84.getString(0)), (ArrayList) map2.get(cursorDUI84.getString(0))));
                    }
                    LksRT6.this.eszJ2B0a.setTransactionSuccessful();
                    cursorDUI84.close();
                    LksRT6.this.eszJ2B0a.endTransaction();
                    return arrayList;
                } catch (Throwable th2) {
                    cursorDUI84.close();
                    throw th2;
                }
            } catch (Throwable th3) {
                LksRT6.this.eszJ2B0a.endTransaction();
                throw th3;
            }
        }

        public void finalize() {
            this.njNibPNp.q1ORKN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class MY3jR extends ZQB7k {
        public MY3jR(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class N1vNRFSd extends ZQB7k {
        public N1vNRFSd(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class NUIvmoc extends ZQB7k {
        public NUIvmoc(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class O5Z56VT6 extends ZQB7k {
        public O5Z56VT6(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class RFQ3AA8 extends ZQB7k {
        public RFQ3AA8(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class SFMiYa extends ZQB7k {
        public SFMiYa(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class U080F extends ZQB7k {
        public U080F(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class VI3TfJlk extends ZQB7k {
        public VI3TfJlk(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class VVpVRy extends androidx.room.HicDZW {
        public VVpVRy(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.HicDZW
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public void bind(pg42gf77.W7Cnq5 w7Cnq5, JmXmcSi jmXmcSi) {
            w7Cnq5.oG3PNj(1, jmXmcSi.eszJ2B0a);
            ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
            w7Cnq5.sMxPLer(2, ItX6BnZf.qLLw0g(jmXmcSi.aXYSYCVY));
            w7Cnq5.oG3PNj(3, jmXmcSi.eLbhX59K);
            w7Cnq5.oG3PNj(4, jmXmcSi.zDWsfFRp);
            w7Cnq5.c1pvtY(5, androidx.work.XbU7b.q1ORKN(jmXmcSi.ivfTYNl));
            w7Cnq5.c1pvtY(6, androidx.work.XbU7b.q1ORKN(jmXmcSi.osx7Pl0E));
            w7Cnq5.sMxPLer(7, jmXmcSi.dUI84);
            w7Cnq5.sMxPLer(8, jmXmcSi.oZ7qYn);
            w7Cnq5.sMxPLer(9, jmXmcSi.rjljd6i);
            w7Cnq5.sMxPLer(10, jmXmcSi.qLLw0g);
            w7Cnq5.sMxPLer(11, ItX6BnZf.eszJ2B0a(jmXmcSi.q1ORKN));
            w7Cnq5.sMxPLer(12, jmXmcSi.uTIfLNK0);
            w7Cnq5.sMxPLer(13, jmXmcSi.uYRSwDm);
            w7Cnq5.sMxPLer(14, jmXmcSi.yxejkub);
            w7Cnq5.sMxPLer(15, jmXmcSi.mTWLV);
            w7Cnq5.sMxPLer(16, jmXmcSi.rJCQt16 ? 1L : 0L);
            w7Cnq5.sMxPLer(17, ItX6BnZf.rjljd6i(jmXmcSi.jAM6dcNA));
            w7Cnq5.sMxPLer(18, jmXmcSi.rjljd6i());
            w7Cnq5.sMxPLer(19, jmXmcSi.osx7Pl0E());
            w7Cnq5.sMxPLer(20, jmXmcSi.dUI84());
            w7Cnq5.sMxPLer(21, jmXmcSi.oZ7qYn());
            w7Cnq5.sMxPLer(22, jmXmcSi.zPJpxWz());
            if (jmXmcSi.qLLw0g() == null) {
                w7Cnq5.eImdmIyv(23);
            } else {
                w7Cnq5.oG3PNj(23, jmXmcSi.qLLw0g());
            }
            androidx.work.N1vNRFSd n1vNRFSd = jmXmcSi.zPJpxWz;
            w7Cnq5.sMxPLer(24, ItX6BnZf.oZ7qYn(n1vNRFSd.osx7Pl0E()));
            w7Cnq5.c1pvtY(25, ItX6BnZf.eLbhX59K(n1vNRFSd.ivfTYNl()));
            w7Cnq5.sMxPLer(26, n1vNRFSd.rjljd6i() ? 1L : 0L);
            w7Cnq5.sMxPLer(27, n1vNRFSd.zPJpxWz() ? 1L : 0L);
            w7Cnq5.sMxPLer(28, n1vNRFSd.oZ7qYn() ? 1L : 0L);
            w7Cnq5.sMxPLer(29, n1vNRFSd.qLLw0g() ? 1L : 0L);
            w7Cnq5.sMxPLer(30, n1vNRFSd.aXYSYCVY());
            w7Cnq5.sMxPLer(31, n1vNRFSd.eszJ2B0a());
            w7Cnq5.c1pvtY(32, ItX6BnZf.zPJpxWz(n1vNRFSd.eLbhX59K()));
            w7Cnq5.oG3PNj(33, jmXmcSi.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class W7Cnq5 extends ZQB7k {
        public W7Cnq5(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class XbU7b extends ZQB7k {
        public XbU7b(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J);
        }

        @Override // androidx.room.ZQB7k
        public String createQuery() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public LksRT6(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
        this.aXYSYCVY = new JQAVH(qq2TyU2J);
        this.eLbhX59K = new VVpVRy(qq2TyU2J);
        this.zDWsfFRp = new SFMiYa(qq2TyU2J);
        this.ivfTYNl = new U080F(qq2TyU2J);
        this.osx7Pl0E = new VI3TfJlk(qq2TyU2J);
        this.dUI84 = new Gyx10a(qq2TyU2J);
        this.oZ7qYn = new NUIvmoc(qq2TyU2J);
        this.rjljd6i = new O5Z56VT6(qq2TyU2J);
        this.zPJpxWz = new AXWzg4r(qq2TyU2J);
        this.qLLw0g = new MY3jR(qq2TyU2J);
        this.q1ORKN = new AAnYcst(qq2TyU2J);
        this.uTIfLNK0 = new RFQ3AA8(qq2TyU2J);
        this.uYRSwDm = new LNd998w(qq2TyU2J);
        this.yxejkub = new N1vNRFSd(qq2TyU2J);
        this.mTWLV = new XbU7b(qq2TyU2J);
        this.rJCQt16 = new W7Cnq5(qq2TyU2J);
        this.jAM6dcNA = new GU39Hcg(qq2TyU2J);
    }

    public static List aNB31q() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Unit ceTXybVl(LksRT6 lksRT6, HashMap map) {
        lksRT6.f4bPf(map);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit egsKh(LksRT6 lksRT6, HashMap map) {
        lksRT6.d3penA(map);
        return Unit.INSTANCE;
    }

    @Override // weea2.Jg4Z0Io9
    public void aXYSYCVY(JmXmcSi jmXmcSi) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        this.eszJ2B0a.beginTransaction();
        try {
            this.eLbhX59K.osx7Pl0E(jmXmcSi);
            this.eszJ2B0a.setTransactionSuccessful();
        } finally {
            this.eszJ2B0a.endTransaction();
        }
    }

    @Override // weea2.Jg4Z0Io9
    public List bsO5Vo() throws Throwable {
        FsJiNjAN fsJiNjAN;
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            int iIvfTYNl = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "id");
            int iIvfTYNl2 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "state");
            int iIvfTYNl3 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "worker_class_name");
            int iIvfTYNl4 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input_merger_class_name");
            int iIvfTYNl5 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input");
            int iIvfTYNl6 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "output");
            int iIvfTYNl7 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "initial_delay");
            int iIvfTYNl8 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "interval_duration");
            int iIvfTYNl9 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "flex_duration");
            int iIvfTYNl10 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_attempt_count");
            int iIvfTYNl11 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_policy");
            int iIvfTYNl12 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_delay_duration");
            int iIvfTYNl13 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "last_enqueue_time");
            int iIvfTYNl14 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "minimum_retention_duration");
            fsJiNjAN = fsJiNjANOZ7qYn;
            try {
                int iIvfTYNl15 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "schedule_requested_at");
                int iIvfTYNl16 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_in_foreground");
                int iIvfTYNl17 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "out_of_quota_policy");
                int iIvfTYNl18 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "period_count");
                int iIvfTYNl19 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "generation");
                int iIvfTYNl20 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override");
                int iIvfTYNl21 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override_generation");
                int iIvfTYNl22 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "stop_reason");
                int iIvfTYNl23 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trace_tag");
                int iIvfTYNl24 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_type");
                int iIvfTYNl25 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_request");
                int iIvfTYNl26 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_charging");
                int iIvfTYNl27 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_device_idle");
                int iIvfTYNl28 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_battery_not_low");
                int iIvfTYNl29 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_storage_not_low");
                int iIvfTYNl30 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_content_update_delay");
                int iIvfTYNl31 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_max_content_delay");
                int iIvfTYNl32 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "content_uri_triggers");
                int i10 = iIvfTYNl14;
                ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                while (cursorDUI84.moveToNext()) {
                    String string = cursorDUI84.getString(iIvfTYNl);
                    QLaNltKD.RFQ3AA8 rfq3aa8DUI84 = ItX6BnZf.dUI84(cursorDUI84.getInt(iIvfTYNl2));
                    String string2 = cursorDUI84.getString(iIvfTYNl3);
                    String string3 = cursorDUI84.getString(iIvfTYNl4);
                    androidx.work.XbU7b xbU7bAXYSYCVY = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl5));
                    androidx.work.XbU7b xbU7bAXYSYCVY2 = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl6));
                    long j10 = cursorDUI84.getLong(iIvfTYNl7);
                    long j11 = cursorDUI84.getLong(iIvfTYNl8);
                    long j12 = cursorDUI84.getLong(iIvfTYNl9);
                    int i11 = cursorDUI84.getInt(iIvfTYNl10);
                    androidx.work.MY3jR mY3jRZDWsfFRp = ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(iIvfTYNl11));
                    long j13 = cursorDUI84.getLong(iIvfTYNl12);
                    long j14 = cursorDUI84.getLong(iIvfTYNl13);
                    int i12 = i10;
                    long j15 = cursorDUI84.getLong(i12);
                    int i13 = iIvfTYNl;
                    int i14 = iIvfTYNl15;
                    long j16 = cursorDUI84.getLong(i14);
                    iIvfTYNl15 = i14;
                    int i15 = iIvfTYNl16;
                    boolean z10 = cursorDUI84.getInt(i15) != 0;
                    iIvfTYNl16 = i15;
                    int i16 = iIvfTYNl17;
                    EY5bX eY5bXOsx7Pl0E = ItX6BnZf.osx7Pl0E(cursorDUI84.getInt(i16));
                    iIvfTYNl17 = i16;
                    int i17 = iIvfTYNl18;
                    int i18 = cursorDUI84.getInt(i17);
                    iIvfTYNl18 = i17;
                    int i19 = iIvfTYNl19;
                    int i20 = cursorDUI84.getInt(i19);
                    iIvfTYNl19 = i19;
                    int i21 = iIvfTYNl20;
                    long j17 = cursorDUI84.getLong(i21);
                    iIvfTYNl20 = i21;
                    int i22 = iIvfTYNl21;
                    int i23 = cursorDUI84.getInt(i22);
                    iIvfTYNl21 = i22;
                    int i24 = iIvfTYNl22;
                    int i25 = cursorDUI84.getInt(i24);
                    iIvfTYNl22 = i24;
                    int i26 = iIvfTYNl23;
                    String string4 = cursorDUI84.isNull(i26) ? null : cursorDUI84.getString(i26);
                    iIvfTYNl23 = i26;
                    int i27 = iIvfTYNl24;
                    androidx.work.LksRT6 lksRT6IvfTYNl = ItX6BnZf.ivfTYNl(cursorDUI84.getInt(i27));
                    iIvfTYNl24 = i27;
                    int i28 = iIvfTYNl25;
                    androidx.work.impl.utils.IMpOqqn iMpOqqnQ1ORKN = ItX6BnZf.q1ORKN(cursorDUI84.getBlob(i28));
                    iIvfTYNl25 = i28;
                    int i29 = iIvfTYNl26;
                    boolean z11 = cursorDUI84.getInt(i29) != 0;
                    iIvfTYNl26 = i29;
                    int i30 = iIvfTYNl27;
                    boolean z12 = cursorDUI84.getInt(i30) != 0;
                    iIvfTYNl27 = i30;
                    int i31 = iIvfTYNl28;
                    boolean z13 = cursorDUI84.getInt(i31) != 0;
                    iIvfTYNl28 = i31;
                    int i32 = iIvfTYNl29;
                    boolean z14 = cursorDUI84.getInt(i32) != 0;
                    iIvfTYNl29 = i32;
                    int i33 = iIvfTYNl30;
                    long j18 = cursorDUI84.getLong(i33);
                    iIvfTYNl30 = i33;
                    int i34 = iIvfTYNl31;
                    long j19 = cursorDUI84.getLong(i34);
                    iIvfTYNl31 = i34;
                    int i35 = iIvfTYNl32;
                    iIvfTYNl32 = i35;
                    arrayList.add(new JmXmcSi(string, rfq3aa8DUI84, string2, string3, xbU7bAXYSYCVY, xbU7bAXYSYCVY2, j10, j11, j12, new androidx.work.N1vNRFSd(iMpOqqnQ1ORKN, lksRT6IvfTYNl, z11, z12, z13, z14, j18, j19, ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(i35))), i11, mY3jRZDWsfFRp, j13, j14, j15, j16, z10, eY5bXOsx7Pl0E, i18, i20, j17, i23, i25, string4));
                    iIvfTYNl = i13;
                    i10 = i12;
                }
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fsJiNjAN = fsJiNjANOZ7qYn;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public int c1pvtY() {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.yxejkub.acquire();
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                int iHOK23P5 = w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.yxejkub.release(w7Cnq5Acquire);
                return iHOK23P5;
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.yxejkub.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    public final void d3penA(HashMap map) {
        Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            androidx.room.util.HicDZW.aXYSYCVY(map, true, new Function1() { // from class: weea2.H8UuVVi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LksRT6.egsKh(this.njNibPNp, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbAXYSYCVY = androidx.room.util.Gyx10a.aXYSYCVY();
        sbAXYSYCVY.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sbAXYSYCVY, size);
        sbAXYSYCVY.append(")");
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn(sbAXYSYCVY.toString(), size);
        Iterator it2 = setKeySet.iterator();
        int i10 = 1;
        while (it2.hasNext()) {
            fsJiNjANOZ7qYn.oG3PNj(i10, (String) it2.next());
            i10++;
        }
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            int iZDWsfFRp = androidx.room.util.MY3jR.zDWsfFRp(cursorDUI84, "work_spec_id");
            if (iZDWsfFRp == -1) {
                cursorDUI84.close();
                return;
            }
            while (cursorDUI84.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorDUI84.getString(iZDWsfFRp));
                if (arrayList != null) {
                    arrayList.add(androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(0)));
                }
            }
            cursorDUI84.close();
        } catch (Throwable th2) {
            cursorDUI84.close();
            throw th2;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public List dUI84(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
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

    @Override // weea2.Jg4Z0Io9
    public void delete(String str) {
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

    @Override // weea2.Jg4Z0Io9
    public int eImdmIyv(String str, long j10) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.uYRSwDm.acquire();
        w7Cnq5Acquire.sMxPLer(1, j10);
        w7Cnq5Acquire.oG3PNj(2, str);
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                int iHOK23P5 = w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.uYRSwDm.release(w7Cnq5Acquire);
                return iHOK23P5;
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.uYRSwDm.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public void eLbhX59K(String str, int i10) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.jAM6dcNA.acquire();
        w7Cnq5Acquire.sMxPLer(1, i10);
        w7Cnq5Acquire.oG3PNj(2, str);
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.jAM6dcNA.release(w7Cnq5Acquire);
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.jAM6dcNA.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public kotlinx.coroutines.flow.HicDZW eTQUrp() {
        return androidx.room.N1vNRFSd.eszJ2B0a(this.eszJ2B0a, false, new String[]{"workspec"}, new Bv3FS(FsJiNjAN.oZ7qYn("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0)));
    }

    @Override // weea2.Jg4Z0Io9
    public void eszJ2B0a(JmXmcSi jmXmcSi) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        this.eszJ2B0a.beginTransaction();
        try {
            this.aXYSYCVY.insert(jmXmcSi);
            this.eszJ2B0a.setTransactionSuccessful();
        } finally {
            this.eszJ2B0a.endTransaction();
        }
    }

    public final void f4bPf(HashMap map) {
        Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            androidx.room.util.HicDZW.aXYSYCVY(map, true, new Function1() { // from class: weea2.XR9Xco
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LksRT6.ceTXybVl(this.njNibPNp, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbAXYSYCVY = androidx.room.util.Gyx10a.aXYSYCVY();
        sbAXYSYCVY.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sbAXYSYCVY, size);
        sbAXYSYCVY.append(")");
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn(sbAXYSYCVY.toString(), size);
        Iterator it2 = setKeySet.iterator();
        int i10 = 1;
        while (it2.hasNext()) {
            fsJiNjANOZ7qYn.oG3PNj(i10, (String) it2.next());
            i10++;
        }
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            int iZDWsfFRp = androidx.room.util.MY3jR.zDWsfFRp(cursorDUI84, "work_spec_id");
            if (iZDWsfFRp == -1) {
                cursorDUI84.close();
                return;
            }
            while (cursorDUI84.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorDUI84.getString(iZDWsfFRp));
                if (arrayList != null) {
                    arrayList.add(cursorDUI84.getString(0));
                }
            }
            cursorDUI84.close();
        } catch (Throwable th2) {
            cursorDUI84.close();
            throw th2;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public int fk0tr(String str) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.zPJpxWz.acquire();
        w7Cnq5Acquire.oG3PNj(1, str);
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                int iHOK23P5 = w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.zPJpxWz.release(w7Cnq5Acquire);
                return iHOK23P5;
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.zPJpxWz.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public List gA0EO(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        fsJiNjANOZ7qYn.oG3PNj(1, str);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        this.eszJ2B0a.beginTransaction();
        try {
            Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, true, null);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorDUI84.moveToNext()) {
                    String string = cursorDUI84.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorDUI84.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList());
                    }
                }
                cursorDUI84.moveToPosition(-1);
                f4bPf(map);
                d3penA(map2);
                ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                while (cursorDUI84.moveToNext()) {
                    String string3 = cursorDUI84.getString(0);
                    QLaNltKD.RFQ3AA8 rfq3aa8DUI84 = ItX6BnZf.dUI84(cursorDUI84.getInt(1));
                    androidx.work.XbU7b xbU7bAXYSYCVY = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(2));
                    int i10 = cursorDUI84.getInt(3);
                    int i11 = cursorDUI84.getInt(4);
                    arrayList.add(new JmXmcSi.RFQ3AA8(string3, rfq3aa8DUI84, xbU7bAXYSYCVY, cursorDUI84.getLong(14), cursorDUI84.getLong(15), cursorDUI84.getLong(16), new androidx.work.N1vNRFSd(ItX6BnZf.q1ORKN(cursorDUI84.getBlob(6)), ItX6BnZf.ivfTYNl(cursorDUI84.getInt(5)), cursorDUI84.getInt(7) != 0, cursorDUI84.getInt(8) != 0, cursorDUI84.getInt(9) != 0, cursorDUI84.getInt(10) != 0, cursorDUI84.getLong(11), cursorDUI84.getLong(12), ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(13))), i10, ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(17)), cursorDUI84.getLong(18), cursorDUI84.getLong(19), cursorDUI84.getInt(20), i11, cursorDUI84.getLong(21), cursorDUI84.getInt(22), (ArrayList) map.get(cursorDUI84.getString(0)), (ArrayList) map2.get(cursorDUI84.getString(0))));
                }
                this.eszJ2B0a.setTransactionSuccessful();
                cursorDUI84.close();
                fsJiNjANOZ7qYn.q1ORKN();
                this.eszJ2B0a.endTransaction();
                return arrayList;
            } catch (Throwable th2) {
                cursorDUI84.close();
                fsJiNjANOZ7qYn.q1ORKN();
                throw th2;
            }
        } catch (Throwable th3) {
            this.eszJ2B0a.endTransaction();
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public QLaNltKD.RFQ3AA8 ivfTYNl(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT state FROM workspec WHERE id=?", 1);
        fsJiNjANOZ7qYn.oG3PNj(1, str);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        QLaNltKD.RFQ3AA8 rfq3aa8DUI84 = null;
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            if (cursorDUI84.moveToFirst()) {
                Integer numValueOf = cursorDUI84.isNull(0) ? null : Integer.valueOf(cursorDUI84.getInt(0));
                if (numValueOf != null) {
                    ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
                    rfq3aa8DUI84 = ItX6BnZf.dUI84(numValueOf.intValue());
                }
            }
            return rfq3aa8DUI84;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // weea2.Jg4Z0Io9
    public int jAM6dcNA() {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            return cursorDUI84.moveToFirst() ? cursorDUI84.getInt(0) : 0;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // weea2.Jg4Z0Io9
    public List jdF33N() throws Throwable {
        FsJiNjAN fsJiNjAN;
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM workspec WHERE state=1", 0);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            int iIvfTYNl = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "id");
            int iIvfTYNl2 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "state");
            int iIvfTYNl3 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "worker_class_name");
            int iIvfTYNl4 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input_merger_class_name");
            int iIvfTYNl5 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input");
            int iIvfTYNl6 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "output");
            int iIvfTYNl7 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "initial_delay");
            int iIvfTYNl8 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "interval_duration");
            int iIvfTYNl9 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "flex_duration");
            int iIvfTYNl10 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_attempt_count");
            int iIvfTYNl11 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_policy");
            int iIvfTYNl12 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_delay_duration");
            int iIvfTYNl13 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "last_enqueue_time");
            int iIvfTYNl14 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "minimum_retention_duration");
            fsJiNjAN = fsJiNjANOZ7qYn;
            try {
                int iIvfTYNl15 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "schedule_requested_at");
                int iIvfTYNl16 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_in_foreground");
                int iIvfTYNl17 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "out_of_quota_policy");
                int iIvfTYNl18 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "period_count");
                int iIvfTYNl19 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "generation");
                int iIvfTYNl20 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override");
                int iIvfTYNl21 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override_generation");
                int iIvfTYNl22 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "stop_reason");
                int iIvfTYNl23 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trace_tag");
                int iIvfTYNl24 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_type");
                int iIvfTYNl25 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_request");
                int iIvfTYNl26 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_charging");
                int iIvfTYNl27 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_device_idle");
                int iIvfTYNl28 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_battery_not_low");
                int iIvfTYNl29 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_storage_not_low");
                int iIvfTYNl30 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_content_update_delay");
                int iIvfTYNl31 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_max_content_delay");
                int iIvfTYNl32 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "content_uri_triggers");
                int i10 = iIvfTYNl14;
                ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                while (cursorDUI84.moveToNext()) {
                    String string = cursorDUI84.getString(iIvfTYNl);
                    QLaNltKD.RFQ3AA8 rfq3aa8DUI84 = ItX6BnZf.dUI84(cursorDUI84.getInt(iIvfTYNl2));
                    String string2 = cursorDUI84.getString(iIvfTYNl3);
                    String string3 = cursorDUI84.getString(iIvfTYNl4);
                    androidx.work.XbU7b xbU7bAXYSYCVY = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl5));
                    androidx.work.XbU7b xbU7bAXYSYCVY2 = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl6));
                    long j10 = cursorDUI84.getLong(iIvfTYNl7);
                    long j11 = cursorDUI84.getLong(iIvfTYNl8);
                    long j12 = cursorDUI84.getLong(iIvfTYNl9);
                    int i11 = cursorDUI84.getInt(iIvfTYNl10);
                    androidx.work.MY3jR mY3jRZDWsfFRp = ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(iIvfTYNl11));
                    long j13 = cursorDUI84.getLong(iIvfTYNl12);
                    long j14 = cursorDUI84.getLong(iIvfTYNl13);
                    int i12 = i10;
                    long j15 = cursorDUI84.getLong(i12);
                    int i13 = iIvfTYNl;
                    int i14 = iIvfTYNl15;
                    long j16 = cursorDUI84.getLong(i14);
                    iIvfTYNl15 = i14;
                    int i15 = iIvfTYNl16;
                    boolean z10 = cursorDUI84.getInt(i15) != 0;
                    iIvfTYNl16 = i15;
                    int i16 = iIvfTYNl17;
                    EY5bX eY5bXOsx7Pl0E = ItX6BnZf.osx7Pl0E(cursorDUI84.getInt(i16));
                    iIvfTYNl17 = i16;
                    int i17 = iIvfTYNl18;
                    int i18 = cursorDUI84.getInt(i17);
                    iIvfTYNl18 = i17;
                    int i19 = iIvfTYNl19;
                    int i20 = cursorDUI84.getInt(i19);
                    iIvfTYNl19 = i19;
                    int i21 = iIvfTYNl20;
                    long j17 = cursorDUI84.getLong(i21);
                    iIvfTYNl20 = i21;
                    int i22 = iIvfTYNl21;
                    int i23 = cursorDUI84.getInt(i22);
                    iIvfTYNl21 = i22;
                    int i24 = iIvfTYNl22;
                    int i25 = cursorDUI84.getInt(i24);
                    iIvfTYNl22 = i24;
                    int i26 = iIvfTYNl23;
                    String string4 = cursorDUI84.isNull(i26) ? null : cursorDUI84.getString(i26);
                    iIvfTYNl23 = i26;
                    int i27 = iIvfTYNl24;
                    androidx.work.LksRT6 lksRT6IvfTYNl = ItX6BnZf.ivfTYNl(cursorDUI84.getInt(i27));
                    iIvfTYNl24 = i27;
                    int i28 = iIvfTYNl25;
                    androidx.work.impl.utils.IMpOqqn iMpOqqnQ1ORKN = ItX6BnZf.q1ORKN(cursorDUI84.getBlob(i28));
                    iIvfTYNl25 = i28;
                    int i29 = iIvfTYNl26;
                    boolean z11 = cursorDUI84.getInt(i29) != 0;
                    iIvfTYNl26 = i29;
                    int i30 = iIvfTYNl27;
                    boolean z12 = cursorDUI84.getInt(i30) != 0;
                    iIvfTYNl27 = i30;
                    int i31 = iIvfTYNl28;
                    boolean z13 = cursorDUI84.getInt(i31) != 0;
                    iIvfTYNl28 = i31;
                    int i32 = iIvfTYNl29;
                    boolean z14 = cursorDUI84.getInt(i32) != 0;
                    iIvfTYNl29 = i32;
                    int i33 = iIvfTYNl30;
                    long j18 = cursorDUI84.getLong(i33);
                    iIvfTYNl30 = i33;
                    int i34 = iIvfTYNl31;
                    long j19 = cursorDUI84.getLong(i34);
                    iIvfTYNl31 = i34;
                    int i35 = iIvfTYNl32;
                    iIvfTYNl32 = i35;
                    arrayList.add(new JmXmcSi(string, rfq3aa8DUI84, string2, string3, xbU7bAXYSYCVY, xbU7bAXYSYCVY2, j10, j11, j12, new androidx.work.N1vNRFSd(iMpOqqnQ1ORKN, lksRT6IvfTYNl, z11, z12, z13, z14, j18, j19, ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(i35))), i11, mY3jRZDWsfFRp, j13, j14, j15, j16, z10, eY5bXOsx7Pl0E, i18, i20, j17, i23, i25, string4));
                    iIvfTYNl = i13;
                    i10 = i12;
                }
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fsJiNjAN = fsJiNjANOZ7qYn;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public List mK94T(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        fsJiNjANOZ7qYn.oG3PNj(1, str);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
            while (cursorDUI84.moveToNext()) {
                arrayList.add(new JmXmcSi.AAnYcst(cursorDUI84.getString(0), ItX6BnZf.dUI84(cursorDUI84.getInt(1))));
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

    @Override // weea2.Jg4Z0Io9
    public int mTWLV(String str) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.qLLw0g.acquire();
        w7Cnq5Acquire.oG3PNj(1, str);
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                int iHOK23P5 = w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.qLLw0g.release(w7Cnq5Acquire);
                return iHOK23P5;
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.qLLw0g.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public List n84TFkA9(long j10) throws Throwable {
        FsJiNjAN fsJiNjAN;
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        fsJiNjANOZ7qYn.sMxPLer(1, j10);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            int iIvfTYNl = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "id");
            int iIvfTYNl2 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "state");
            int iIvfTYNl3 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "worker_class_name");
            int iIvfTYNl4 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input_merger_class_name");
            int iIvfTYNl5 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input");
            int iIvfTYNl6 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "output");
            int iIvfTYNl7 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "initial_delay");
            int iIvfTYNl8 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "interval_duration");
            int iIvfTYNl9 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "flex_duration");
            int iIvfTYNl10 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_attempt_count");
            int iIvfTYNl11 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_policy");
            int iIvfTYNl12 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_delay_duration");
            int iIvfTYNl13 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "last_enqueue_time");
            int iIvfTYNl14 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "minimum_retention_duration");
            fsJiNjAN = fsJiNjANOZ7qYn;
            try {
                int iIvfTYNl15 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "schedule_requested_at");
                int iIvfTYNl16 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_in_foreground");
                int iIvfTYNl17 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "out_of_quota_policy");
                int iIvfTYNl18 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "period_count");
                int iIvfTYNl19 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "generation");
                int iIvfTYNl20 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override");
                int iIvfTYNl21 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override_generation");
                int iIvfTYNl22 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "stop_reason");
                int iIvfTYNl23 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trace_tag");
                int iIvfTYNl24 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_type");
                int iIvfTYNl25 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_request");
                int iIvfTYNl26 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_charging");
                int iIvfTYNl27 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_device_idle");
                int iIvfTYNl28 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_battery_not_low");
                int iIvfTYNl29 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_storage_not_low");
                int iIvfTYNl30 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_content_update_delay");
                int iIvfTYNl31 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_max_content_delay");
                int iIvfTYNl32 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "content_uri_triggers");
                int i10 = iIvfTYNl14;
                ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                while (cursorDUI84.moveToNext()) {
                    String string = cursorDUI84.getString(iIvfTYNl);
                    QLaNltKD.RFQ3AA8 rfq3aa8DUI84 = ItX6BnZf.dUI84(cursorDUI84.getInt(iIvfTYNl2));
                    String string2 = cursorDUI84.getString(iIvfTYNl3);
                    String string3 = cursorDUI84.getString(iIvfTYNl4);
                    androidx.work.XbU7b xbU7bAXYSYCVY = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl5));
                    androidx.work.XbU7b xbU7bAXYSYCVY2 = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl6));
                    long j11 = cursorDUI84.getLong(iIvfTYNl7);
                    long j12 = cursorDUI84.getLong(iIvfTYNl8);
                    long j13 = cursorDUI84.getLong(iIvfTYNl9);
                    int i11 = cursorDUI84.getInt(iIvfTYNl10);
                    androidx.work.MY3jR mY3jRZDWsfFRp = ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(iIvfTYNl11));
                    long j14 = cursorDUI84.getLong(iIvfTYNl12);
                    long j15 = cursorDUI84.getLong(iIvfTYNl13);
                    int i12 = i10;
                    long j16 = cursorDUI84.getLong(i12);
                    int i13 = iIvfTYNl;
                    int i14 = iIvfTYNl15;
                    long j17 = cursorDUI84.getLong(i14);
                    iIvfTYNl15 = i14;
                    int i15 = iIvfTYNl16;
                    boolean z10 = cursorDUI84.getInt(i15) != 0;
                    iIvfTYNl16 = i15;
                    int i16 = iIvfTYNl17;
                    EY5bX eY5bXOsx7Pl0E = ItX6BnZf.osx7Pl0E(cursorDUI84.getInt(i16));
                    iIvfTYNl17 = i16;
                    int i17 = iIvfTYNl18;
                    int i18 = cursorDUI84.getInt(i17);
                    iIvfTYNl18 = i17;
                    int i19 = iIvfTYNl19;
                    int i20 = cursorDUI84.getInt(i19);
                    iIvfTYNl19 = i19;
                    int i21 = iIvfTYNl20;
                    long j18 = cursorDUI84.getLong(i21);
                    iIvfTYNl20 = i21;
                    int i22 = iIvfTYNl21;
                    int i23 = cursorDUI84.getInt(i22);
                    iIvfTYNl21 = i22;
                    int i24 = iIvfTYNl22;
                    int i25 = cursorDUI84.getInt(i24);
                    iIvfTYNl22 = i24;
                    int i26 = iIvfTYNl23;
                    String string4 = cursorDUI84.isNull(i26) ? null : cursorDUI84.getString(i26);
                    iIvfTYNl23 = i26;
                    int i27 = iIvfTYNl24;
                    androidx.work.LksRT6 lksRT6IvfTYNl = ItX6BnZf.ivfTYNl(cursorDUI84.getInt(i27));
                    iIvfTYNl24 = i27;
                    int i28 = iIvfTYNl25;
                    androidx.work.impl.utils.IMpOqqn iMpOqqnQ1ORKN = ItX6BnZf.q1ORKN(cursorDUI84.getBlob(i28));
                    iIvfTYNl25 = i28;
                    int i29 = iIvfTYNl26;
                    boolean z11 = cursorDUI84.getInt(i29) != 0;
                    iIvfTYNl26 = i29;
                    int i30 = iIvfTYNl27;
                    boolean z12 = cursorDUI84.getInt(i30) != 0;
                    iIvfTYNl27 = i30;
                    int i31 = iIvfTYNl28;
                    boolean z13 = cursorDUI84.getInt(i31) != 0;
                    iIvfTYNl28 = i31;
                    int i32 = iIvfTYNl29;
                    boolean z14 = cursorDUI84.getInt(i32) != 0;
                    iIvfTYNl29 = i32;
                    int i33 = iIvfTYNl30;
                    long j19 = cursorDUI84.getLong(i33);
                    iIvfTYNl30 = i33;
                    int i34 = iIvfTYNl31;
                    long j20 = cursorDUI84.getLong(i34);
                    iIvfTYNl31 = i34;
                    int i35 = iIvfTYNl32;
                    iIvfTYNl32 = i35;
                    arrayList.add(new JmXmcSi(string, rfq3aa8DUI84, string2, string3, xbU7bAXYSYCVY, xbU7bAXYSYCVY2, j11, j12, j13, new androidx.work.N1vNRFSd(iMpOqqnQ1ORKN, lksRT6IvfTYNl, z11, z12, z13, z14, j19, j20, ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(i35))), i11, mY3jRZDWsfFRp, j14, j15, j16, j17, z10, eY5bXOsx7Pl0E, i18, i20, j18, i23, i25, string4));
                    iIvfTYNl = i13;
                    i10 = i12;
                }
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fsJiNjAN = fsJiNjANOZ7qYn;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public List nyeBEo(int i10) throws Throwable {
        FsJiNjAN fsJiNjAN;
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        fsJiNjANOZ7qYn.sMxPLer(1, i10);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            int iIvfTYNl = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "id");
            int iIvfTYNl2 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "state");
            int iIvfTYNl3 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "worker_class_name");
            int iIvfTYNl4 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input_merger_class_name");
            int iIvfTYNl5 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input");
            int iIvfTYNl6 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "output");
            int iIvfTYNl7 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "initial_delay");
            int iIvfTYNl8 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "interval_duration");
            int iIvfTYNl9 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "flex_duration");
            int iIvfTYNl10 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_attempt_count");
            int iIvfTYNl11 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_policy");
            int iIvfTYNl12 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_delay_duration");
            int iIvfTYNl13 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "last_enqueue_time");
            int iIvfTYNl14 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "minimum_retention_duration");
            fsJiNjAN = fsJiNjANOZ7qYn;
            try {
                int iIvfTYNl15 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "schedule_requested_at");
                int iIvfTYNl16 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_in_foreground");
                int iIvfTYNl17 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "out_of_quota_policy");
                int iIvfTYNl18 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "period_count");
                int iIvfTYNl19 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "generation");
                int iIvfTYNl20 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override");
                int iIvfTYNl21 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override_generation");
                int iIvfTYNl22 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "stop_reason");
                int iIvfTYNl23 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trace_tag");
                int iIvfTYNl24 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_type");
                int iIvfTYNl25 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_request");
                int iIvfTYNl26 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_charging");
                int iIvfTYNl27 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_device_idle");
                int iIvfTYNl28 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_battery_not_low");
                int iIvfTYNl29 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_storage_not_low");
                int iIvfTYNl30 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_content_update_delay");
                int iIvfTYNl31 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_max_content_delay");
                int iIvfTYNl32 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "content_uri_triggers");
                int i11 = iIvfTYNl14;
                ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                while (cursorDUI84.moveToNext()) {
                    String string = cursorDUI84.getString(iIvfTYNl);
                    QLaNltKD.RFQ3AA8 rfq3aa8DUI84 = ItX6BnZf.dUI84(cursorDUI84.getInt(iIvfTYNl2));
                    String string2 = cursorDUI84.getString(iIvfTYNl3);
                    String string3 = cursorDUI84.getString(iIvfTYNl4);
                    androidx.work.XbU7b xbU7bAXYSYCVY = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl5));
                    androidx.work.XbU7b xbU7bAXYSYCVY2 = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl6));
                    long j10 = cursorDUI84.getLong(iIvfTYNl7);
                    long j11 = cursorDUI84.getLong(iIvfTYNl8);
                    long j12 = cursorDUI84.getLong(iIvfTYNl9);
                    int i12 = cursorDUI84.getInt(iIvfTYNl10);
                    androidx.work.MY3jR mY3jRZDWsfFRp = ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(iIvfTYNl11));
                    long j13 = cursorDUI84.getLong(iIvfTYNl12);
                    long j14 = cursorDUI84.getLong(iIvfTYNl13);
                    int i13 = i11;
                    long j15 = cursorDUI84.getLong(i13);
                    int i14 = iIvfTYNl;
                    int i15 = iIvfTYNl15;
                    long j16 = cursorDUI84.getLong(i15);
                    iIvfTYNl15 = i15;
                    int i16 = iIvfTYNl16;
                    boolean z10 = cursorDUI84.getInt(i16) != 0;
                    iIvfTYNl16 = i16;
                    int i17 = iIvfTYNl17;
                    EY5bX eY5bXOsx7Pl0E = ItX6BnZf.osx7Pl0E(cursorDUI84.getInt(i17));
                    iIvfTYNl17 = i17;
                    int i18 = iIvfTYNl18;
                    int i19 = cursorDUI84.getInt(i18);
                    iIvfTYNl18 = i18;
                    int i20 = iIvfTYNl19;
                    int i21 = cursorDUI84.getInt(i20);
                    iIvfTYNl19 = i20;
                    int i22 = iIvfTYNl20;
                    long j17 = cursorDUI84.getLong(i22);
                    iIvfTYNl20 = i22;
                    int i23 = iIvfTYNl21;
                    int i24 = cursorDUI84.getInt(i23);
                    iIvfTYNl21 = i23;
                    int i25 = iIvfTYNl22;
                    int i26 = cursorDUI84.getInt(i25);
                    iIvfTYNl22 = i25;
                    int i27 = iIvfTYNl23;
                    String string4 = cursorDUI84.isNull(i27) ? null : cursorDUI84.getString(i27);
                    iIvfTYNl23 = i27;
                    int i28 = iIvfTYNl24;
                    androidx.work.LksRT6 lksRT6IvfTYNl = ItX6BnZf.ivfTYNl(cursorDUI84.getInt(i28));
                    iIvfTYNl24 = i28;
                    int i29 = iIvfTYNl25;
                    androidx.work.impl.utils.IMpOqqn iMpOqqnQ1ORKN = ItX6BnZf.q1ORKN(cursorDUI84.getBlob(i29));
                    iIvfTYNl25 = i29;
                    int i30 = iIvfTYNl26;
                    boolean z11 = cursorDUI84.getInt(i30) != 0;
                    iIvfTYNl26 = i30;
                    int i31 = iIvfTYNl27;
                    boolean z12 = cursorDUI84.getInt(i31) != 0;
                    iIvfTYNl27 = i31;
                    int i32 = iIvfTYNl28;
                    boolean z13 = cursorDUI84.getInt(i32) != 0;
                    iIvfTYNl28 = i32;
                    int i33 = iIvfTYNl29;
                    boolean z14 = cursorDUI84.getInt(i33) != 0;
                    iIvfTYNl29 = i33;
                    int i34 = iIvfTYNl30;
                    long j18 = cursorDUI84.getLong(i34);
                    iIvfTYNl30 = i34;
                    int i35 = iIvfTYNl31;
                    long j19 = cursorDUI84.getLong(i35);
                    iIvfTYNl31 = i35;
                    int i36 = iIvfTYNl32;
                    iIvfTYNl32 = i36;
                    arrayList.add(new JmXmcSi(string, rfq3aa8DUI84, string2, string3, xbU7bAXYSYCVY, xbU7bAXYSYCVY2, j10, j11, j12, new androidx.work.N1vNRFSd(iMpOqqnQ1ORKN, lksRT6IvfTYNl, z11, z12, z13, z14, j18, j19, ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(i36))), i12, mY3jRZDWsfFRp, j13, j14, j15, j16, z10, eY5bXOsx7Pl0E, i19, i21, j17, i24, i26, string4));
                    iIvfTYNl = i14;
                    i11 = i13;
                }
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fsJiNjAN = fsJiNjANOZ7qYn;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public List oZ7qYn(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        fsJiNjANOZ7qYn.oG3PNj(1, str);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
            while (cursorDUI84.moveToNext()) {
                arrayList.add(androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(0)));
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

    @Override // weea2.Jg4Z0Io9
    public int osx7Pl0E(String str) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.osx7Pl0E.acquire();
        w7Cnq5Acquire.oG3PNj(1, str);
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                int iHOK23P5 = w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.osx7Pl0E.release(w7Cnq5Acquire);
                return iHOK23P5;
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.osx7Pl0E.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public void oyaOvpOs(String str) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.dUI84.acquire();
        w7Cnq5Acquire.oG3PNj(1, str);
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.dUI84.release(w7Cnq5Acquire);
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.dUI84.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public void q1ORKN(String str, long j10) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.rjljd6i.acquire();
        w7Cnq5Acquire.sMxPLer(1, j10);
        w7Cnq5Acquire.oG3PNj(2, str);
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.rjljd6i.release(w7Cnq5Acquire);
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.rjljd6i.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public int qLLw0g(QLaNltKD.RFQ3AA8 rfq3aa8, String str) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.ivfTYNl.acquire();
        w7Cnq5Acquire.sMxPLer(1, ItX6BnZf.qLLw0g(rfq3aa8));
        w7Cnq5Acquire.oG3PNj(2, str);
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                int iHOK23P5 = w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.ivfTYNl.release(w7Cnq5Acquire);
                return iHOK23P5;
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.ivfTYNl.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public ZKBAd rJCQt16(List list) {
        StringBuilder sbAXYSYCVY = androidx.room.util.Gyx10a.aXYSYCVY();
        sbAXYSYCVY.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sbAXYSYCVY, size);
        sbAXYSYCVY.append(")");
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn(sbAXYSYCVY.toString(), size);
        Iterator it2 = list.iterator();
        int i10 = 1;
        while (it2.hasNext()) {
            fsJiNjANOZ7qYn.oG3PNj(i10, (String) it2.next());
            i10++;
        }
        return this.eszJ2B0a.getInvalidationTracker().uTIfLNK0(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new HicDZW(fsJiNjANOZ7qYn));
    }

    @Override // weea2.Jg4Z0Io9
    public List rjljd6i(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        fsJiNjANOZ7qYn.oG3PNj(1, str);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        this.eszJ2B0a.beginTransaction();
        try {
            Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, true, null);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorDUI84.moveToNext()) {
                    String string = cursorDUI84.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorDUI84.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList());
                    }
                }
                cursorDUI84.moveToPosition(-1);
                f4bPf(map);
                d3penA(map2);
                ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                while (cursorDUI84.moveToNext()) {
                    String string3 = cursorDUI84.getString(0);
                    QLaNltKD.RFQ3AA8 rfq3aa8DUI84 = ItX6BnZf.dUI84(cursorDUI84.getInt(1));
                    androidx.work.XbU7b xbU7bAXYSYCVY = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(2));
                    int i10 = cursorDUI84.getInt(3);
                    int i11 = cursorDUI84.getInt(4);
                    arrayList.add(new JmXmcSi.RFQ3AA8(string3, rfq3aa8DUI84, xbU7bAXYSYCVY, cursorDUI84.getLong(14), cursorDUI84.getLong(15), cursorDUI84.getLong(16), new androidx.work.N1vNRFSd(ItX6BnZf.q1ORKN(cursorDUI84.getBlob(6)), ItX6BnZf.ivfTYNl(cursorDUI84.getInt(5)), cursorDUI84.getInt(7) != 0, cursorDUI84.getInt(8) != 0, cursorDUI84.getInt(9) != 0, cursorDUI84.getInt(10) != 0, cursorDUI84.getLong(11), cursorDUI84.getLong(12), ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(13))), i10, ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(17)), cursorDUI84.getLong(18), cursorDUI84.getLong(19), cursorDUI84.getInt(20), i11, cursorDUI84.getLong(21), cursorDUI84.getInt(22), (ArrayList) map.get(cursorDUI84.getString(0)), (ArrayList) map2.get(cursorDUI84.getString(0))));
                }
                this.eszJ2B0a.setTransactionSuccessful();
                cursorDUI84.close();
                fsJiNjANOZ7qYn.q1ORKN();
                this.eszJ2B0a.endTransaction();
                return arrayList;
            } catch (Throwable th2) {
                cursorDUI84.close();
                fsJiNjANOZ7qYn.q1ORKN();
                throw th2;
            }
        } catch (Throwable th3) {
            this.eszJ2B0a.endTransaction();
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public void rtsRj(String str, int i10) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.uTIfLNK0.acquire();
        w7Cnq5Acquire.oG3PNj(1, str);
        w7Cnq5Acquire.sMxPLer(2, i10);
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.uTIfLNK0.release(w7Cnq5Acquire);
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.uTIfLNK0.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public JmXmcSi sMxPLer(String str) throws Throwable {
        FsJiNjAN fsJiNjAN;
        JmXmcSi jmXmcSi;
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM workspec WHERE id=?", 1);
        fsJiNjANOZ7qYn.oG3PNj(1, str);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            int iIvfTYNl = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "id");
            int iIvfTYNl2 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "state");
            int iIvfTYNl3 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "worker_class_name");
            int iIvfTYNl4 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input_merger_class_name");
            int iIvfTYNl5 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input");
            int iIvfTYNl6 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "output");
            int iIvfTYNl7 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "initial_delay");
            int iIvfTYNl8 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "interval_duration");
            int iIvfTYNl9 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "flex_duration");
            int iIvfTYNl10 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_attempt_count");
            int iIvfTYNl11 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_policy");
            int iIvfTYNl12 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_delay_duration");
            int iIvfTYNl13 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "last_enqueue_time");
            int iIvfTYNl14 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "minimum_retention_duration");
            fsJiNjAN = fsJiNjANOZ7qYn;
            try {
                int iIvfTYNl15 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "schedule_requested_at");
                int iIvfTYNl16 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_in_foreground");
                int iIvfTYNl17 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "out_of_quota_policy");
                int iIvfTYNl18 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "period_count");
                int iIvfTYNl19 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "generation");
                int iIvfTYNl20 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override");
                int iIvfTYNl21 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override_generation");
                int iIvfTYNl22 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "stop_reason");
                int iIvfTYNl23 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trace_tag");
                int iIvfTYNl24 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_type");
                int iIvfTYNl25 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_request");
                int iIvfTYNl26 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_charging");
                int iIvfTYNl27 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_device_idle");
                int iIvfTYNl28 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_battery_not_low");
                int iIvfTYNl29 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_storage_not_low");
                int iIvfTYNl30 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_content_update_delay");
                int iIvfTYNl31 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_max_content_delay");
                int iIvfTYNl32 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "content_uri_triggers");
                if (cursorDUI84.moveToFirst()) {
                    jmXmcSi = new JmXmcSi(cursorDUI84.getString(iIvfTYNl), ItX6BnZf.dUI84(cursorDUI84.getInt(iIvfTYNl2)), cursorDUI84.getString(iIvfTYNl3), cursorDUI84.getString(iIvfTYNl4), androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl5)), androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl6)), cursorDUI84.getLong(iIvfTYNl7), cursorDUI84.getLong(iIvfTYNl8), cursorDUI84.getLong(iIvfTYNl9), new androidx.work.N1vNRFSd(ItX6BnZf.q1ORKN(cursorDUI84.getBlob(iIvfTYNl25)), ItX6BnZf.ivfTYNl(cursorDUI84.getInt(iIvfTYNl24)), cursorDUI84.getInt(iIvfTYNl26) != 0, cursorDUI84.getInt(iIvfTYNl27) != 0, cursorDUI84.getInt(iIvfTYNl28) != 0, cursorDUI84.getInt(iIvfTYNl29) != 0, cursorDUI84.getLong(iIvfTYNl30), cursorDUI84.getLong(iIvfTYNl31), ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl32))), cursorDUI84.getInt(iIvfTYNl10), ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(iIvfTYNl11)), cursorDUI84.getLong(iIvfTYNl12), cursorDUI84.getLong(iIvfTYNl13), cursorDUI84.getLong(iIvfTYNl14), cursorDUI84.getLong(iIvfTYNl15), cursorDUI84.getInt(iIvfTYNl16) != 0, ItX6BnZf.osx7Pl0E(cursorDUI84.getInt(iIvfTYNl17)), cursorDUI84.getInt(iIvfTYNl18), cursorDUI84.getInt(iIvfTYNl19), cursorDUI84.getLong(iIvfTYNl20), cursorDUI84.getInt(iIvfTYNl21), cursorDUI84.getInt(iIvfTYNl22), cursorDUI84.isNull(iIvfTYNl23) ? null : cursorDUI84.getString(iIvfTYNl23));
                } else {
                    jmXmcSi = null;
                }
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                return jmXmcSi;
            } catch (Throwable th2) {
                th = th2;
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fsJiNjAN = fsJiNjANOZ7qYn;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public ZKBAd uTIfLNK0(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        fsJiNjANOZ7qYn.oG3PNj(1, str);
        return this.eszJ2B0a.getInvalidationTracker().uTIfLNK0(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, new Lx1jI(fsJiNjANOZ7qYn));
    }

    @Override // weea2.Jg4Z0Io9
    public List uYRSwDm() {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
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

    @Override // weea2.Jg4Z0Io9
    public void wtGiK9b(String str, androidx.work.XbU7b xbU7b) {
        this.eszJ2B0a.assertNotSuspendingTransaction();
        pg42gf77.W7Cnq5 w7Cnq5Acquire = this.oZ7qYn.acquire();
        w7Cnq5Acquire.c1pvtY(1, androidx.work.XbU7b.q1ORKN(xbU7b));
        w7Cnq5Acquire.oG3PNj(2, str);
        try {
            this.eszJ2B0a.beginTransaction();
            try {
                w7Cnq5Acquire.hOK23P5();
                this.eszJ2B0a.setTransactionSuccessful();
                this.eszJ2B0a.endTransaction();
                this.oZ7qYn.release(w7Cnq5Acquire);
            } catch (Throwable th2) {
                this.eszJ2B0a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.oZ7qYn.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public List yxejkub() throws Throwable {
        FsJiNjAN fsJiNjAN;
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            int iIvfTYNl = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "id");
            int iIvfTYNl2 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "state");
            int iIvfTYNl3 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "worker_class_name");
            int iIvfTYNl4 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input_merger_class_name");
            int iIvfTYNl5 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input");
            int iIvfTYNl6 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "output");
            int iIvfTYNl7 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "initial_delay");
            int iIvfTYNl8 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "interval_duration");
            int iIvfTYNl9 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "flex_duration");
            int iIvfTYNl10 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_attempt_count");
            int iIvfTYNl11 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_policy");
            int iIvfTYNl12 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_delay_duration");
            int iIvfTYNl13 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "last_enqueue_time");
            int iIvfTYNl14 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "minimum_retention_duration");
            fsJiNjAN = fsJiNjANOZ7qYn;
            try {
                int iIvfTYNl15 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "schedule_requested_at");
                int iIvfTYNl16 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_in_foreground");
                int iIvfTYNl17 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "out_of_quota_policy");
                int iIvfTYNl18 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "period_count");
                int iIvfTYNl19 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "generation");
                int iIvfTYNl20 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override");
                int iIvfTYNl21 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override_generation");
                int iIvfTYNl22 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "stop_reason");
                int iIvfTYNl23 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trace_tag");
                int iIvfTYNl24 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_type");
                int iIvfTYNl25 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_request");
                int iIvfTYNl26 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_charging");
                int iIvfTYNl27 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_device_idle");
                int iIvfTYNl28 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_battery_not_low");
                int iIvfTYNl29 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_storage_not_low");
                int iIvfTYNl30 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_content_update_delay");
                int iIvfTYNl31 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_max_content_delay");
                int iIvfTYNl32 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "content_uri_triggers");
                int i10 = iIvfTYNl14;
                ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                while (cursorDUI84.moveToNext()) {
                    String string = cursorDUI84.getString(iIvfTYNl);
                    QLaNltKD.RFQ3AA8 rfq3aa8DUI84 = ItX6BnZf.dUI84(cursorDUI84.getInt(iIvfTYNl2));
                    String string2 = cursorDUI84.getString(iIvfTYNl3);
                    String string3 = cursorDUI84.getString(iIvfTYNl4);
                    androidx.work.XbU7b xbU7bAXYSYCVY = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl5));
                    androidx.work.XbU7b xbU7bAXYSYCVY2 = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl6));
                    long j10 = cursorDUI84.getLong(iIvfTYNl7);
                    long j11 = cursorDUI84.getLong(iIvfTYNl8);
                    long j12 = cursorDUI84.getLong(iIvfTYNl9);
                    int i11 = cursorDUI84.getInt(iIvfTYNl10);
                    androidx.work.MY3jR mY3jRZDWsfFRp = ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(iIvfTYNl11));
                    long j13 = cursorDUI84.getLong(iIvfTYNl12);
                    long j14 = cursorDUI84.getLong(iIvfTYNl13);
                    int i12 = i10;
                    long j15 = cursorDUI84.getLong(i12);
                    int i13 = iIvfTYNl;
                    int i14 = iIvfTYNl15;
                    long j16 = cursorDUI84.getLong(i14);
                    iIvfTYNl15 = i14;
                    int i15 = iIvfTYNl16;
                    boolean z10 = cursorDUI84.getInt(i15) != 0;
                    iIvfTYNl16 = i15;
                    int i16 = iIvfTYNl17;
                    EY5bX eY5bXOsx7Pl0E = ItX6BnZf.osx7Pl0E(cursorDUI84.getInt(i16));
                    iIvfTYNl17 = i16;
                    int i17 = iIvfTYNl18;
                    int i18 = cursorDUI84.getInt(i17);
                    iIvfTYNl18 = i17;
                    int i19 = iIvfTYNl19;
                    int i20 = cursorDUI84.getInt(i19);
                    iIvfTYNl19 = i19;
                    int i21 = iIvfTYNl20;
                    long j17 = cursorDUI84.getLong(i21);
                    iIvfTYNl20 = i21;
                    int i22 = iIvfTYNl21;
                    int i23 = cursorDUI84.getInt(i22);
                    iIvfTYNl21 = i22;
                    int i24 = iIvfTYNl22;
                    int i25 = cursorDUI84.getInt(i24);
                    iIvfTYNl22 = i24;
                    int i26 = iIvfTYNl23;
                    String string4 = cursorDUI84.isNull(i26) ? null : cursorDUI84.getString(i26);
                    iIvfTYNl23 = i26;
                    int i27 = iIvfTYNl24;
                    androidx.work.LksRT6 lksRT6IvfTYNl = ItX6BnZf.ivfTYNl(cursorDUI84.getInt(i27));
                    iIvfTYNl24 = i27;
                    int i28 = iIvfTYNl25;
                    androidx.work.impl.utils.IMpOqqn iMpOqqnQ1ORKN = ItX6BnZf.q1ORKN(cursorDUI84.getBlob(i28));
                    iIvfTYNl25 = i28;
                    int i29 = iIvfTYNl26;
                    boolean z11 = cursorDUI84.getInt(i29) != 0;
                    iIvfTYNl26 = i29;
                    int i30 = iIvfTYNl27;
                    boolean z12 = cursorDUI84.getInt(i30) != 0;
                    iIvfTYNl27 = i30;
                    int i31 = iIvfTYNl28;
                    boolean z13 = cursorDUI84.getInt(i31) != 0;
                    iIvfTYNl28 = i31;
                    int i32 = iIvfTYNl29;
                    boolean z14 = cursorDUI84.getInt(i32) != 0;
                    iIvfTYNl29 = i32;
                    int i33 = iIvfTYNl30;
                    long j18 = cursorDUI84.getLong(i33);
                    iIvfTYNl30 = i33;
                    int i34 = iIvfTYNl31;
                    long j19 = cursorDUI84.getLong(i34);
                    iIvfTYNl31 = i34;
                    int i35 = iIvfTYNl32;
                    iIvfTYNl32 = i35;
                    arrayList.add(new JmXmcSi(string, rfq3aa8DUI84, string2, string3, xbU7bAXYSYCVY, xbU7bAXYSYCVY2, j10, j11, j12, new androidx.work.N1vNRFSd(iMpOqqnQ1ORKN, lksRT6IvfTYNl, z11, z12, z13, z14, j18, j19, ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(i35))), i11, mY3jRZDWsfFRp, j13, j14, j15, j16, z10, eY5bXOsx7Pl0E, i18, i20, j17, i23, i25, string4));
                    iIvfTYNl = i13;
                    i10 = i12;
                }
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fsJiNjAN = fsJiNjANOZ7qYn;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public List z3luKc(List list) {
        StringBuilder sbAXYSYCVY = androidx.room.util.Gyx10a.aXYSYCVY();
        sbAXYSYCVY.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sbAXYSYCVY, size);
        sbAXYSYCVY.append(")");
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn(sbAXYSYCVY.toString(), size);
        Iterator it2 = list.iterator();
        int i10 = 1;
        while (it2.hasNext()) {
            fsJiNjANOZ7qYn.oG3PNj(i10, (String) it2.next());
            i10++;
        }
        this.eszJ2B0a.assertNotSuspendingTransaction();
        this.eszJ2B0a.beginTransaction();
        try {
            Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, true, null);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorDUI84.moveToNext()) {
                    String string = cursorDUI84.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorDUI84.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList());
                    }
                }
                cursorDUI84.moveToPosition(-1);
                f4bPf(map);
                d3penA(map2);
                ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                while (cursorDUI84.moveToNext()) {
                    arrayList.add(new JmXmcSi.RFQ3AA8(cursorDUI84.getString(0), ItX6BnZf.dUI84(cursorDUI84.getInt(1)), androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(2)), cursorDUI84.getLong(14), cursorDUI84.getLong(15), cursorDUI84.getLong(16), new androidx.work.N1vNRFSd(ItX6BnZf.q1ORKN(cursorDUI84.getBlob(6)), ItX6BnZf.ivfTYNl(cursorDUI84.getInt(5)), cursorDUI84.getInt(7) != 0, cursorDUI84.getInt(8) != 0, cursorDUI84.getInt(9) != 0, cursorDUI84.getInt(10) != 0, cursorDUI84.getLong(11), cursorDUI84.getLong(12), ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(13))), cursorDUI84.getInt(3), ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(17)), cursorDUI84.getLong(18), cursorDUI84.getLong(19), cursorDUI84.getInt(20), cursorDUI84.getInt(4), cursorDUI84.getLong(21), cursorDUI84.getInt(22), (ArrayList) map.get(cursorDUI84.getString(0)), (ArrayList) map2.get(cursorDUI84.getString(0))));
                }
                this.eszJ2B0a.setTransactionSuccessful();
                cursorDUI84.close();
                fsJiNjANOZ7qYn.q1ORKN();
                this.eszJ2B0a.endTransaction();
                return arrayList;
            } catch (Throwable th2) {
                cursorDUI84.close();
                fsJiNjANOZ7qYn.q1ORKN();
                throw th2;
            }
        } catch (Throwable th3) {
            this.eszJ2B0a.endTransaction();
            throw th3;
        }
    }

    @Override // weea2.Jg4Z0Io9
    public List zDWsfFRp(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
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

    @Override // weea2.Jg4Z0Io9
    public List zPJpxWz(int i10) throws Throwable {
        FsJiNjAN fsJiNjAN;
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        fsJiNjANOZ7qYn.sMxPLer(1, i10);
        this.eszJ2B0a.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = androidx.room.util.AAnYcst.dUI84(this.eszJ2B0a, fsJiNjANOZ7qYn, false, null);
        try {
            int iIvfTYNl = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "id");
            int iIvfTYNl2 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "state");
            int iIvfTYNl3 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "worker_class_name");
            int iIvfTYNl4 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input_merger_class_name");
            int iIvfTYNl5 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "input");
            int iIvfTYNl6 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "output");
            int iIvfTYNl7 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "initial_delay");
            int iIvfTYNl8 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "interval_duration");
            int iIvfTYNl9 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "flex_duration");
            int iIvfTYNl10 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_attempt_count");
            int iIvfTYNl11 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_policy");
            int iIvfTYNl12 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "backoff_delay_duration");
            int iIvfTYNl13 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "last_enqueue_time");
            int iIvfTYNl14 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "minimum_retention_duration");
            fsJiNjAN = fsJiNjANOZ7qYn;
            try {
                int iIvfTYNl15 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "schedule_requested_at");
                int iIvfTYNl16 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "run_in_foreground");
                int iIvfTYNl17 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "out_of_quota_policy");
                int iIvfTYNl18 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "period_count");
                int iIvfTYNl19 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "generation");
                int iIvfTYNl20 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override");
                int iIvfTYNl21 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "next_schedule_time_override_generation");
                int iIvfTYNl22 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "stop_reason");
                int iIvfTYNl23 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, cGjUweLtXwkulA.tHtgbEYR);
                int iIvfTYNl24 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_type");
                int iIvfTYNl25 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "required_network_request");
                int iIvfTYNl26 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_charging");
                int iIvfTYNl27 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_device_idle");
                int iIvfTYNl28 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_battery_not_low");
                int iIvfTYNl29 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "requires_storage_not_low");
                int iIvfTYNl30 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_content_update_delay");
                int iIvfTYNl31 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "trigger_max_content_delay");
                int iIvfTYNl32 = androidx.room.util.MY3jR.ivfTYNl(cursorDUI84, "content_uri_triggers");
                int i11 = iIvfTYNl14;
                ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                while (cursorDUI84.moveToNext()) {
                    String string = cursorDUI84.getString(iIvfTYNl);
                    QLaNltKD.RFQ3AA8 rfq3aa8DUI84 = ItX6BnZf.dUI84(cursorDUI84.getInt(iIvfTYNl2));
                    String string2 = cursorDUI84.getString(iIvfTYNl3);
                    String string3 = cursorDUI84.getString(iIvfTYNl4);
                    androidx.work.XbU7b xbU7bAXYSYCVY = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl5));
                    androidx.work.XbU7b xbU7bAXYSYCVY2 = androidx.work.XbU7b.aXYSYCVY(cursorDUI84.getBlob(iIvfTYNl6));
                    long j10 = cursorDUI84.getLong(iIvfTYNl7);
                    long j11 = cursorDUI84.getLong(iIvfTYNl8);
                    long j12 = cursorDUI84.getLong(iIvfTYNl9);
                    int i12 = cursorDUI84.getInt(iIvfTYNl10);
                    androidx.work.MY3jR mY3jRZDWsfFRp = ItX6BnZf.zDWsfFRp(cursorDUI84.getInt(iIvfTYNl11));
                    long j13 = cursorDUI84.getLong(iIvfTYNl12);
                    long j14 = cursorDUI84.getLong(iIvfTYNl13);
                    int i13 = i11;
                    long j15 = cursorDUI84.getLong(i13);
                    int i14 = iIvfTYNl;
                    int i15 = iIvfTYNl15;
                    long j16 = cursorDUI84.getLong(i15);
                    iIvfTYNl15 = i15;
                    int i16 = iIvfTYNl16;
                    boolean z10 = cursorDUI84.getInt(i16) != 0;
                    iIvfTYNl16 = i16;
                    int i17 = iIvfTYNl17;
                    EY5bX eY5bXOsx7Pl0E = ItX6BnZf.osx7Pl0E(cursorDUI84.getInt(i17));
                    iIvfTYNl17 = i17;
                    int i18 = iIvfTYNl18;
                    int i19 = cursorDUI84.getInt(i18);
                    iIvfTYNl18 = i18;
                    int i20 = iIvfTYNl19;
                    int i21 = cursorDUI84.getInt(i20);
                    iIvfTYNl19 = i20;
                    int i22 = iIvfTYNl20;
                    long j17 = cursorDUI84.getLong(i22);
                    iIvfTYNl20 = i22;
                    int i23 = iIvfTYNl21;
                    int i24 = cursorDUI84.getInt(i23);
                    iIvfTYNl21 = i23;
                    int i25 = iIvfTYNl22;
                    int i26 = cursorDUI84.getInt(i25);
                    iIvfTYNl22 = i25;
                    int i27 = iIvfTYNl23;
                    String string4 = cursorDUI84.isNull(i27) ? null : cursorDUI84.getString(i27);
                    iIvfTYNl23 = i27;
                    int i28 = iIvfTYNl24;
                    androidx.work.LksRT6 lksRT6IvfTYNl = ItX6BnZf.ivfTYNl(cursorDUI84.getInt(i28));
                    iIvfTYNl24 = i28;
                    int i29 = iIvfTYNl25;
                    androidx.work.impl.utils.IMpOqqn iMpOqqnQ1ORKN = ItX6BnZf.q1ORKN(cursorDUI84.getBlob(i29));
                    iIvfTYNl25 = i29;
                    int i30 = iIvfTYNl26;
                    boolean z11 = cursorDUI84.getInt(i30) != 0;
                    iIvfTYNl26 = i30;
                    int i31 = iIvfTYNl27;
                    boolean z12 = cursorDUI84.getInt(i31) != 0;
                    iIvfTYNl27 = i31;
                    int i32 = iIvfTYNl28;
                    boolean z13 = cursorDUI84.getInt(i32) != 0;
                    iIvfTYNl28 = i32;
                    int i33 = iIvfTYNl29;
                    boolean z14 = cursorDUI84.getInt(i33) != 0;
                    iIvfTYNl29 = i33;
                    int i34 = iIvfTYNl30;
                    long j18 = cursorDUI84.getLong(i34);
                    iIvfTYNl30 = i34;
                    int i35 = iIvfTYNl31;
                    long j19 = cursorDUI84.getLong(i35);
                    iIvfTYNl31 = i35;
                    int i36 = iIvfTYNl32;
                    iIvfTYNl32 = i36;
                    arrayList.add(new JmXmcSi(string, rfq3aa8DUI84, string2, string3, xbU7bAXYSYCVY, xbU7bAXYSYCVY2, j10, j11, j12, new androidx.work.N1vNRFSd(iMpOqqnQ1ORKN, lksRT6IvfTYNl, z11, z12, z13, z14, j18, j19, ItX6BnZf.aXYSYCVY(cursorDUI84.getBlob(i36))), i12, mY3jRZDWsfFRp, j13, j14, j15, j16, z10, eY5bXOsx7Pl0E, i19, i21, j17, i24, i26, string4));
                    iIvfTYNl = i14;
                    i11 = i13;
                }
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorDUI84.close();
                fsJiNjAN.q1ORKN();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fsJiNjAN = fsJiNjANOZ7qYn;
        }
    }
}
