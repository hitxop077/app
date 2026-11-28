package cjh72uj;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class QChIE25g implements cjh72uj.LNd998w, n78gzh.AAnYcst, cjh72uj.RFQ3AA8 {
    public static final qszy7qz.RFQ3AA8 fdmP9GD = qszy7qz.RFQ3AA8.aXYSYCVY("proto");
    public final ksex6.MY3jR gmzPK;
    public final ECK8f njNibPNp;
    public final ksex6.MY3jR vo5p9AUA;
    public final p134eb.MY3jR xINpNt2d;
    public final N1vNRFSd zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public interface AAnYcst {
        Object apply(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public interface LNd998w {
        Object eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class RFQ3AA8 {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public RFQ3AA8(String str, String str2) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
        }
    }

    public QChIE25g(ksex6.MY3jR mY3jR, ksex6.MY3jR mY3jR2, N1vNRFSd n1vNRFSd, ECK8f eCK8f, p134eb.MY3jR mY3jR3) {
        this.njNibPNp = eCK8f;
        this.vo5p9AUA = mY3jR;
        this.gmzPK = mY3jR2;
        this.zYD7SXW6 = n1vNRFSd;
        this.xINpNt2d = mY3jR3;
    }

    public static /* synthetic */ Long bsO5Vo(QChIE25g qChIE25g, hd07qwtb.HicDZW hicDZW, hd07qwtb.VI3TfJlk vI3TfJlk, SQLiteDatabase sQLiteDatabase) {
        if (qChIE25g.rD35B()) {
            qChIE25g.osx7Pl0E(1L, tl6r9inj.RFQ3AA8.AAnYcst.CACHE_FULL, hicDZW.uYRSwDm());
            return -1L;
        }
        long jCn2fu = qChIE25g.cn2fu(sQLiteDatabase, vI3TfJlk);
        int iIvfTYNl = qChIE25g.zYD7SXW6.ivfTYNl();
        byte[] bArrEszJ2B0a = hicDZW.ivfTYNl().eszJ2B0a();
        boolean z10 = bArrEszJ2B0a.length <= iIvfTYNl;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jCn2fu));
        contentValues.put("transport_name", hicDZW.uYRSwDm());
        contentValues.put("timestamp_ms", Long.valueOf(hicDZW.osx7Pl0E()));
        contentValues.put("uptime_ms", Long.valueOf(hicDZW.yxejkub()));
        contentValues.put("payload_encoding", hicDZW.ivfTYNl().aXYSYCVY().eszJ2B0a());
        contentValues.put("code", hicDZW.zDWsfFRp());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z10));
        contentValues.put("payload", z10 ? bArrEszJ2B0a : new byte[0]);
        contentValues.put("product_id", hicDZW.q1ORKN());
        contentValues.put("pseudonymous_id", hicDZW.uTIfLNK0());
        contentValues.put("experiment_ids_clear_blob", hicDZW.dUI84());
        contentValues.put("experiment_ids_encrypted_blob", hicDZW.oZ7qYn());
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z10) {
            int iCeil = (int) Math.ceil(((double) bArrEszJ2B0a.length) / ((double) iIvfTYNl));
            for (int i10 = 1; i10 <= iCeil; i10++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrEszJ2B0a, (i10 - 1) * iIvfTYNl, Math.min(i10 * iIvfTYNl, bArrEszJ2B0a.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : hicDZW.qLLw0g().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    public static String e0iijGfH(Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            sb2.append(((Lx1jI) it2.next()).eLbhX59K());
            if (it2.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static /* synthetic */ Long eTQUrp(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static /* synthetic */ Integer egsKh(final QChIE25g qChIE25g, long j10, SQLiteDatabase sQLiteDatabase) {
        qChIE25g.getClass();
        String[] strArr = {String.valueOf(j10)};
        xtDvlagA(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new AAnYcst() { // from class: cjh72uj.O5Z56VT6
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.uTIfLNK0(this.eszJ2B0a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ Object f4bPf(QChIE25g qChIE25g, List list, hd07qwtb.VI3TfJlk vI3TfJlk, Cursor cursor) {
        qChIE25g.getClass();
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z10 = cursor.getInt(7) != 0;
            hd07qwtb.HicDZW.MY3jR mY3jRYxejkub = hd07qwtb.HicDZW.eszJ2B0a().uYRSwDm(cursor.getString(1)).rjljd6i(cursor.getLong(2)).yxejkub(cursor.getLong(3));
            if (z10) {
                mY3jRYxejkub.oZ7qYn(new hd07qwtb.GU39Hcg(fDw2PHn(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                mY3jRYxejkub.oZ7qYn(new hd07qwtb.GU39Hcg(fDw2PHn(cursor.getString(4)), qChIE25g.g6RGH0(j10)));
            }
            if (!cursor.isNull(6)) {
                mY3jRYxejkub.dUI84(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                mY3jRYxejkub.q1ORKN(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                mY3jRYxejkub.uTIfLNK0(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                mY3jRYxejkub.zPJpxWz(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                mY3jRYxejkub.qLLw0g(cursor.getBlob(11));
            }
            list.add(Lx1jI.eszJ2B0a(j10, vI3TfJlk, mY3jRYxejkub.zDWsfFRp()));
        }
        return null;
    }

    public static qszy7qz.RFQ3AA8 fDw2PHn(String str) {
        return str == null ? fdmP9GD : qszy7qz.RFQ3AA8.aXYSYCVY(str);
    }

    public static /* synthetic */ Object fIz14cTt(QChIE25g qChIE25g, SQLiteDatabase sQLiteDatabase) {
        qChIE25g.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + qChIE25g.vo5p9AUA.eszJ2B0a()).execute();
        return null;
    }

    public static /* synthetic */ Long gOqrBax(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static byte[] hFmLjv(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    public static /* synthetic */ byte[] jAM6dcNA(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            byte[] bArr2 = (byte[]) arrayList.get(i10);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    public static /* synthetic */ Object jdF33N(Throwable th2) {
        throw new n78gzh.MY3jR("Timed out while trying to acquire the lock.", th2);
    }

    public static /* synthetic */ Object mK94T(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ tl6r9inj.XbU7b oZ7qYn(long j10, Cursor cursor) {
        cursor.moveToNext();
        return tl6r9inj.XbU7b.eLbhX59K().eLbhX59K(cursor.getLong(0)).aXYSYCVY(j10).eszJ2B0a();
    }

    public static /* synthetic */ tl6r9inj.MY3jR oyaOvpOs(QChIE25g qChIE25g, Map map, tl6r9inj.MY3jR.C2268MY3jR c2268MY3jR, Cursor cursor) {
        qChIE25g.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            tl6r9inj.RFQ3AA8.AAnYcst aAnYcstZlPyDfl = qChIE25g.zlPyDfl(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(tl6r9inj.RFQ3AA8.eLbhX59K().eLbhX59K(aAnYcstZlPyDfl).aXYSYCVY(j10).eszJ2B0a());
        }
        qChIE25g.jQ1un5PA(c2268MY3jR, map);
        return c2268MY3jR.ivfTYNl(qChIE25g.aB0u11()).zDWsfFRp(qChIE25g.iQPti()).eLbhX59K((String) qChIE25g.xINpNt2d.get()).aXYSYCVY();
    }

    public static /* synthetic */ SQLiteDatabase q1ORKN(Throwable th2) {
        throw new n78gzh.MY3jR("Timed out while trying to open db.", th2);
    }

    public static /* synthetic */ Object qLLw0g(QChIE25g qChIE25g, Cursor cursor) {
        qChIE25g.getClass();
        while (cursor.moveToNext()) {
            qChIE25g.osx7Pl0E(cursor.getInt(0), tl6r9inj.RFQ3AA8.AAnYcst.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Object rJCQt16(long j10, hd07qwtb.VI3TfJlk vI3TfJlk, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{vI3TfJlk.aXYSYCVY(), String.valueOf(ry9sq.MY3jR.eszJ2B0a(vI3TfJlk.zDWsfFRp()))}) < 1) {
            contentValues.put("backend_name", vI3TfJlk.aXYSYCVY());
            contentValues.put("priority", Integer.valueOf(ry9sq.MY3jR.eszJ2B0a(vI3TfJlk.zDWsfFRp())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ List rjljd6i(QChIE25g qChIE25g, hd07qwtb.VI3TfJlk vI3TfJlk, SQLiteDatabase sQLiteDatabase) {
        List listTV9jQB5 = qChIE25g.tV9jQB5(sQLiteDatabase, vI3TfJlk, qChIE25g.zYD7SXW6.zDWsfFRp());
        for (qszy7qz.XbU7b xbU7b : qszy7qz.XbU7b.values()) {
            if (xbU7b != vI3TfJlk.zDWsfFRp()) {
                int iZDWsfFRp = qChIE25g.zYD7SXW6.zDWsfFRp() - listTV9jQB5.size();
                if (iZDWsfFRp <= 0) {
                    break;
                }
                listTV9jQB5.addAll(qChIE25g.tV9jQB5(sQLiteDatabase, vI3TfJlk.osx7Pl0E(xbU7b), iZDWsfFRp));
            }
        }
        return qChIE25g.pwNLHN6(listTV9jQB5, qChIE25g.sxIF4R1(sQLiteDatabase, listTV9jQB5));
    }

    public static /* synthetic */ tl6r9inj.MY3jR rrOpSI(final QChIE25g qChIE25g, String str, final Map map, final tl6r9inj.MY3jR.C2268MY3jR c2268MY3jR, SQLiteDatabase sQLiteDatabase) {
        qChIE25g.getClass();
        return (tl6r9inj.MY3jR) xtDvlagA(sQLiteDatabase.rawQuery(str, new String[0]), new AAnYcst() { // from class: cjh72uj.IMpOqqn
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.oyaOvpOs(this.eszJ2B0a, map, c2268MY3jR, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ List rtsRj(SQLiteDatabase sQLiteDatabase) {
        return (List) xtDvlagA(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new AAnYcst() { // from class: cjh72uj.I1KGSb0S
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.zPJpxWz((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Object uTIfLNK0(QChIE25g qChIE25g, Cursor cursor) {
        qChIE25g.getClass();
        while (cursor.moveToNext()) {
            qChIE25g.osx7Pl0E(cursor.getInt(0), tl6r9inj.RFQ3AA8.AAnYcst.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Object uYRSwDm(final QChIE25g qChIE25g, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        qChIE25g.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        xtDvlagA(sQLiteDatabase.rawQuery(str2, null), new AAnYcst() { // from class: cjh72uj.Jg4Z0Io9
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.qLLw0g(this.eszJ2B0a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ tl6r9inj.XbU7b wZvYQ(final long j10, SQLiteDatabase sQLiteDatabase) {
        return (tl6r9inj.XbU7b) xtDvlagA(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new AAnYcst() { // from class: cjh72uj.ItX6BnZf
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.oZ7qYn(j10, (Cursor) obj);
            }
        });
    }

    public static Object xtDvlagA(Cursor cursor, AAnYcst aAnYcst) {
        try {
            return aAnYcst.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ Boolean yxejkub(QChIE25g qChIE25g, hd07qwtb.VI3TfJlk vI3TfJlk, SQLiteDatabase sQLiteDatabase) {
        Long lNZaGFW = qChIE25g.nZaGFW(sQLiteDatabase, vI3TfJlk);
        return lNZaGFW == null ? Boolean.FALSE : (Boolean) xtDvlagA(qChIE25g.ajI4U().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lNZaGFW.toString()}), new AAnYcst() { // from class: cjh72uj.JmXmcSi
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    public static /* synthetic */ Object z3luKc(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j10 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j10));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j10), hashSet);
            }
            hashSet.add(new RFQ3AA8(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ List zPJpxWz(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(hd07qwtb.VI3TfJlk.eszJ2B0a().aXYSYCVY(cursor.getString(1)).zDWsfFRp(ry9sq.MY3jR.aXYSYCVY(cursor.getInt(2))).eLbhX59K(hFmLjv(cursor.getString(3))).eszJ2B0a());
        }
        return arrayList;
    }

    public final tl6r9inj.XbU7b aB0u11() {
        final long jEszJ2B0a = this.vo5p9AUA.eszJ2B0a();
        return (tl6r9inj.XbU7b) r5PETn(new AAnYcst() { // from class: cjh72uj.AliKj1I
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.wZvYQ(jEszJ2B0a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // cjh72uj.LNd998w
    public int aNB31q() {
        final long jEszJ2B0a = this.vo5p9AUA.eszJ2B0a() - this.zYD7SXW6.eLbhX59K();
        return ((Integer) r5PETn(new AAnYcst() { // from class: cjh72uj.RNKsLmd
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.egsKh(this.eszJ2B0a, jEszJ2B0a, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    public SQLiteDatabase ajI4U() {
        final ECK8f eCK8f = this.njNibPNp;
        Objects.requireNonNull(eCK8f);
        return (SQLiteDatabase) bYzRfh(new LNd998w() { // from class: cjh72uj.GMtmhHQ
            @Override // cjh72uj.QChIE25g.LNd998w
            public final Object eszJ2B0a() {
                return eCK8f.getWritableDatabase();
            }
        }, new AAnYcst() { // from class: cjh72uj.ZKBAd
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.q1ORKN((Throwable) obj);
            }
        });
    }

    @Override // cjh72uj.LNd998w
    public boolean akPTh9t(final hd07qwtb.VI3TfJlk vI3TfJlk) {
        return ((Boolean) r5PETn(new AAnYcst() { // from class: cjh72uj.U080F
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.yxejkub(this.eszJ2B0a, vI3TfJlk, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    public final Object bYzRfh(LNd998w lNd998w, AAnYcst aAnYcst) {
        long jEszJ2B0a = this.gmzPK.eszJ2B0a();
        while (true) {
            try {
                return lNd998w.eszJ2B0a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.gmzPK.eszJ2B0a() >= ((long) this.zYD7SXW6.aXYSYCVY()) + jEszJ2B0a) {
                    return aAnYcst.apply(e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // cjh72uj.LNd998w
    public Iterable baBvqf(final hd07qwtb.VI3TfJlk vI3TfJlk) {
        return (Iterable) r5PETn(new AAnYcst() { // from class: cjh72uj.VVpVRy
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.rjljd6i(this.eszJ2B0a, vI3TfJlk, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.njNibPNp.close();
    }

    public final long cn2fu(SQLiteDatabase sQLiteDatabase, hd07qwtb.VI3TfJlk vI3TfJlk) {
        Long lNZaGFW = nZaGFW(sQLiteDatabase, vI3TfJlk);
        if (lNZaGFW != null) {
            return lNZaGFW.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", vI3TfJlk.aXYSYCVY());
        contentValues.put("priority", Integer.valueOf(ry9sq.MY3jR.eszJ2B0a(vI3TfJlk.zDWsfFRp())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (vI3TfJlk.eLbhX59K() != null) {
            contentValues.put(p497q7.SFMiYa.EXTRAS, Base64.encodeToString(vI3TfJlk.eLbhX59K(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    @Override // n78gzh.AAnYcst
    public Object dUI84(n78gzh.AAnYcst.MY3jR mY3jR) {
        SQLiteDatabase sQLiteDatabaseAjI4U = ajI4U();
        gbFHS2(sQLiteDatabaseAjI4U);
        try {
            Object objExecute = mY3jR.execute();
            sQLiteDatabaseAjI4U.setTransactionSuccessful();
            return objExecute;
        } finally {
            sQLiteDatabaseAjI4U.endTransaction();
        }
    }

    @Override // cjh72uj.RFQ3AA8
    public void eszJ2B0a() {
        r5PETn(new AAnYcst() { // from class: cjh72uj.Gyx10a
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.fIz14cTt(this.eszJ2B0a, (SQLiteDatabase) obj);
            }
        });
    }

    public final byte[] g6RGH0(long j10) {
        return (byte[]) xtDvlagA(ajI4U().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new AAnYcst() { // from class: cjh72uj.PGzD6265
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.jAM6dcNA((Cursor) obj);
            }
        });
    }

    public final void gbFHS2(final SQLiteDatabase sQLiteDatabase) {
        bYzRfh(new LNd998w() { // from class: cjh72uj.Bv3FS
            @Override // cjh72uj.QChIE25g.LNd998w
            public final Object eszJ2B0a() {
                return QChIE25g.mK94T(sQLiteDatabase);
            }
        }, new AAnYcst() { // from class: cjh72uj.XR9Xco
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.jdF33N((Throwable) obj);
            }
        });
    }

    @Override // cjh72uj.LNd998w
    public Iterable hykDcAq() {
        return (Iterable) r5PETn(new AAnYcst() { // from class: cjh72uj.EY5bX
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.rtsRj((SQLiteDatabase) obj);
            }
        });
    }

    public final tl6r9inj.AAnYcst iQPti() {
        return tl6r9inj.AAnYcst.aXYSYCVY().aXYSYCVY(tl6r9inj.N1vNRFSd.eLbhX59K().aXYSYCVY(qCP0O()).eLbhX59K(N1vNRFSd.eszJ2B0a.osx7Pl0E()).eszJ2B0a()).eszJ2B0a();
    }

    @Override // cjh72uj.RFQ3AA8
    public tl6r9inj.MY3jR ivfTYNl() {
        final tl6r9inj.MY3jR.C2268MY3jR c2268MY3jRIvfTYNl = tl6r9inj.MY3jR.ivfTYNl();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (tl6r9inj.MY3jR) r5PETn(new AAnYcst() { // from class: cjh72uj.AXWzg4r
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.rrOpSI(this.eszJ2B0a, str, map, c2268MY3jRIvfTYNl, (SQLiteDatabase) obj);
            }
        });
    }

    public final void jQ1un5PA(tl6r9inj.MY3jR.C2268MY3jR c2268MY3jR, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c2268MY3jR.eszJ2B0a(tl6r9inj.LNd998w.eLbhX59K().eLbhX59K((String) entry.getKey()).aXYSYCVY((List) entry.getValue()).eszJ2B0a());
        }
    }

    public final long k1RnCK1W() {
        return ajI4U().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    @Override // cjh72uj.LNd998w
    public void kOOHmYh(final hd07qwtb.VI3TfJlk vI3TfJlk, final long j10) {
        r5PETn(new AAnYcst() { // from class: cjh72uj.VI3TfJlk
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.rJCQt16(j10, vI3TfJlk, (SQLiteDatabase) obj);
            }
        });
    }

    public final Long nZaGFW(SQLiteDatabase sQLiteDatabase, hd07qwtb.VI3TfJlk vI3TfJlk) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(vI3TfJlk.aXYSYCVY(), String.valueOf(ry9sq.MY3jR.eszJ2B0a(vI3TfJlk.zDWsfFRp()))));
        if (vI3TfJlk.eLbhX59K() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(vI3TfJlk.eLbhX59K(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) xtDvlagA(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new AAnYcst() { // from class: cjh72uj.SFMiYa
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.eTQUrp((Cursor) obj);
            }
        });
    }

    @Override // cjh72uj.RFQ3AA8
    public void osx7Pl0E(final long j10, final tl6r9inj.RFQ3AA8.AAnYcst aAnYcst, final String str) {
        r5PETn(new AAnYcst() { // from class: cjh72uj.NUIvmoc
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.gA0EO(str, aAnYcst, j10, (SQLiteDatabase) obj);
            }
        });
    }

    public final long pIeOLUO0() {
        return ajI4U().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    @Override // cjh72uj.LNd998w
    public Lx1jI pjLCAo(final hd07qwtb.VI3TfJlk vI3TfJlk, final hd07qwtb.HicDZW hicDZW) {
        ofx4z1.MY3jR.eLbhX59K("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", vI3TfJlk.zDWsfFRp(), hicDZW.uYRSwDm(), vI3TfJlk.aXYSYCVY());
        long jLongValue = ((Long) r5PETn(new AAnYcst() { // from class: cjh72uj.AfGFIA
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.bsO5Vo(this.eszJ2B0a, hicDZW, vI3TfJlk, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return Lx1jI.eszJ2B0a(jLongValue, vI3TfJlk, hicDZW);
    }

    public final List pwNLHN6(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            Lx1jI lx1jI = (Lx1jI) listIterator.next();
            if (map.containsKey(Long.valueOf(lx1jI.eLbhX59K()))) {
                hd07qwtb.HicDZW.MY3jR mY3jRMTWLV = lx1jI.aXYSYCVY().mTWLV();
                for (RFQ3AA8 rfq3aa8 : (Set) map.get(Long.valueOf(lx1jI.eLbhX59K()))) {
                    mY3jRMTWLV.eLbhX59K(rfq3aa8.eszJ2B0a, rfq3aa8.aXYSYCVY);
                }
                listIterator.set(Lx1jI.eszJ2B0a(lx1jI.eLbhX59K(), lx1jI.zDWsfFRp(), mY3jRMTWLV.zDWsfFRp()));
            }
        }
        return list;
    }

    public long qCP0O() {
        return k1RnCK1W() * pIeOLUO0();
    }

    public Object r5PETn(AAnYcst aAnYcst) {
        SQLiteDatabase sQLiteDatabaseAjI4U = ajI4U();
        sQLiteDatabaseAjI4U.beginTransaction();
        try {
            Object objApply = aAnYcst.apply(sQLiteDatabaseAjI4U);
            sQLiteDatabaseAjI4U.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseAjI4U.endTransaction();
        }
    }

    public final boolean rD35B() {
        return k1RnCK1W() * pIeOLUO0() >= this.zYD7SXW6.osx7Pl0E();
    }

    public final Map sxIF4R1(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(((Lx1jI) list.get(i10)).eLbhX59K());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        xtDvlagA(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new AAnYcst() { // from class: cjh72uj.RkdvoZ
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.z3luKc(map, (Cursor) obj);
            }
        });
        return map;
    }

    public final List tV9jQB5(SQLiteDatabase sQLiteDatabase, final hd07qwtb.VI3TfJlk vI3TfJlk, int i10) {
        final ArrayList arrayList = new ArrayList();
        Long lNZaGFW = nZaGFW(sQLiteDatabase, vI3TfJlk);
        if (lNZaGFW == null) {
            return arrayList;
        }
        xtDvlagA(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lNZaGFW.toString()}, null, null, null, String.valueOf(i10)), new AAnYcst() { // from class: cjh72uj.H8UuVVi
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.f4bPf(this.eszJ2B0a, arrayList, vI3TfJlk, (Cursor) obj);
            }
        });
        return arrayList;
    }

    @Override // cjh72uj.LNd998w
    public void vtWRdB6(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + e0iijGfH(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            r5PETn(new AAnYcst() { // from class: cjh72uj.UjGBKKw
                @Override // cjh72uj.QChIE25g.AAnYcst
                public final Object apply(Object obj) {
                    return QChIE25g.uYRSwDm(this.eszJ2B0a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // cjh72uj.LNd998w
    public void yRR2N(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            ajI4U().compileStatement("DELETE FROM events WHERE _id in " + e0iijGfH(iterable)).execute();
        }
    }

    @Override // cjh72uj.LNd998w
    public long yRhi0ouT(hd07qwtb.VI3TfJlk vI3TfJlk) {
        return ((Long) xtDvlagA(ajI4U().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{vI3TfJlk.aXYSYCVY(), String.valueOf(ry9sq.MY3jR.eszJ2B0a(vI3TfJlk.zDWsfFRp()))}), new AAnYcst() { // from class: cjh72uj.Qq2TyU2J
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return QChIE25g.gOqrBax((Cursor) obj);
            }
        })).longValue();
    }

    public final tl6r9inj.RFQ3AA8.AAnYcst zlPyDfl(int i10) {
        tl6r9inj.RFQ3AA8.AAnYcst aAnYcst = tl6r9inj.RFQ3AA8.AAnYcst.REASON_UNKNOWN;
        if (i10 == aAnYcst.getNumber()) {
            return aAnYcst;
        }
        tl6r9inj.RFQ3AA8.AAnYcst aAnYcst2 = tl6r9inj.RFQ3AA8.AAnYcst.MESSAGE_TOO_OLD;
        if (i10 == aAnYcst2.getNumber()) {
            return aAnYcst2;
        }
        tl6r9inj.RFQ3AA8.AAnYcst aAnYcst3 = tl6r9inj.RFQ3AA8.AAnYcst.CACHE_FULL;
        if (i10 == aAnYcst3.getNumber()) {
            return aAnYcst3;
        }
        tl6r9inj.RFQ3AA8.AAnYcst aAnYcst4 = tl6r9inj.RFQ3AA8.AAnYcst.PAYLOAD_TOO_BIG;
        if (i10 == aAnYcst4.getNumber()) {
            return aAnYcst4;
        }
        tl6r9inj.RFQ3AA8.AAnYcst aAnYcst5 = tl6r9inj.RFQ3AA8.AAnYcst.MAX_RETRIES_REACHED;
        if (i10 == aAnYcst5.getNumber()) {
            return aAnYcst5;
        }
        tl6r9inj.RFQ3AA8.AAnYcst aAnYcst6 = tl6r9inj.RFQ3AA8.AAnYcst.INVALID_PAYLOD;
        if (i10 == aAnYcst6.getNumber()) {
            return aAnYcst6;
        }
        tl6r9inj.RFQ3AA8.AAnYcst aAnYcst7 = tl6r9inj.RFQ3AA8.AAnYcst.SERVER_ERROR;
        if (i10 == aAnYcst7.getNumber()) {
            return aAnYcst7;
        }
        ofx4z1.MY3jR.aXYSYCVY("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return aAnYcst;
    }

    public static /* synthetic */ Object gA0EO(String str, tl6r9inj.RFQ3AA8.AAnYcst aAnYcst, long j10, SQLiteDatabase sQLiteDatabase) {
        if (!((Boolean) xtDvlagA(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(aAnYcst.getNumber())}), new AAnYcst() { // from class: cjh72uj.LksRT6
            @Override // cjh72uj.QChIE25g.AAnYcst
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(pJAFbdR.vNiyjxgSGqQq, str);
            contentValues.put("reason", Integer.valueOf(aAnYcst.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j10));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        }
        sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(aAnYcst.getNumber())});
        return null;
    }
}
