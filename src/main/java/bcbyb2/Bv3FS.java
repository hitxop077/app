package bcbyb2;

import Jk.lHPv.dmEsJK;
import android.content.ContentValues;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.android.gms.internal.measurement.DGVjZrdA;
import com.google.android.gms.internal.measurement.KK4Nq;
import com.google.android.gms.internal.measurement.LIN30P;
import com.google.android.gms.internal.measurement.LsVQP;
import com.google.android.gms.internal.measurement.OTXTuV;
import com.google.android.gms.internal.measurement.Sl9a6Nc;
import com.google.android.gms.internal.measurement.TcuEr;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zznk;
import com.google.android.gms.measurement.internal.zzok;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.concurrent.internal.IXFl.pdEt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS extends GJMKnq {
    public final NDCqtK ivfTYNl;
    public final JmXmcSi zDWsfFRp;
    public static final String[] osx7Pl0E = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] dUI84 = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] oZ7qYn = {p497q7.SFMiYa.COUNTLY_KEY_APP_VERSION, "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", YXAkFhvmrjl.wtcohoc, "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;"};
    public static final String[] rjljd6i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] zPJpxWz = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] qLLw0g = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] q1ORKN = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] uTIfLNK0 = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public static final String[] uYRSwDm = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    public static final String[] yxejkub = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    public Bv3FS(YTT5ppK yTT5ppK) {
        super(yTT5ppK);
        this.ivfTYNl = new NDCqtK(zzb());
        this.zDWsfFRp = new JmXmcSi(this, zza(), "google_app_measurement.db");
    }

    public static void m7KrVcu(ContentValues contentValues, String str, Object obj) {
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.uTIfLNK0(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put(str, (Double) obj);
        }
    }

    public final long aB0u11(String str, String str2) {
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.dUI84(str2);
        q1ORKN();
        rtsRj();
        SQLiteDatabase sQLiteDatabaseMK94T = mK94T();
        sQLiteDatabaseMK94T.beginTransaction();
        long j10 = 0;
        try {
            try {
                long jGA0EO = gA0EO("select " + str2 + " from app2 where app_id=?", new String[]{str}, -1L);
                if (jGA0EO == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseMK94T.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        dUI84().gA0EO().eLbhX59K("Failed to insert column (got -1). appId", O4dWSEah.oyaOvpOs(str), str2);
                        return -1L;
                    }
                    jGA0EO = 0;
                    dUI84().gA0EO().zDWsfFRp("Error inserting column. appId", O4dWSEah.oyaOvpOs(str), str2, e);
                    return j10;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put(str2, Long.valueOf(1 + jGA0EO));
                    if (sQLiteDatabaseMK94T.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        dUI84().gA0EO().eLbhX59K("Failed to update column (got 0). appId", O4dWSEah.oyaOvpOs(str), str2);
                        return -1L;
                    }
                    sQLiteDatabaseMK94T.setTransactionSuccessful();
                    return jGA0EO;
                } catch (SQLiteException e10) {
                    long j11 = jGA0EO;
                    e = e10;
                    j10 = j11;
                }
            } catch (SQLiteException e11) {
                e = e11;
            }
        } finally {
            sQLiteDatabaseMK94T.endTransaction();
        }
    }

    public final List aNB31q(String str, int i10, int i11) {
        long jYdGaB1bU;
        long jYdGaB1bU2;
        q1ORKN();
        rtsRj();
        int i12 = 1;
        f5zilcb.VVpVRy.eszJ2B0a(i10 > 0);
        f5zilcb.VVpVRy.eszJ2B0a(i11 > 0);
        f5zilcb.VVpVRy.dUI84(str);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = mK94T().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i10));
                if (!cursorQuery.moveToFirst()) {
                    List list = Collections.EMPTY_LIST;
                    cursorQuery.close();
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                int length = 0;
                while (true) {
                    long j10 = cursorQuery.getLong(0);
                    try {
                        byte[] bArrSupclA = uTIfLNK0().supclA(cursorQuery.getBlob(i12));
                        if (!arrayList.isEmpty() && bArrSupclA.length + length > i11) {
                            break;
                        }
                        try {
                            com.google.android.gms.internal.measurement.MF0hzK.MY3jR mY3jR = (com.google.android.gms.internal.measurement.MF0hzK.MY3jR) A7mylo.gA0EO(com.google.android.gms.internal.measurement.MF0hzK.ouycaSm(), bArrSupclA);
                            if (!arrayList.isEmpty()) {
                                com.google.android.gms.internal.measurement.MF0hzK mF0hzK = (com.google.android.gms.internal.measurement.MF0hzK) ((Pair) arrayList.get(0)).first;
                                com.google.android.gms.internal.measurement.MF0hzK mF0hzK2 = (com.google.android.gms.internal.measurement.MF0hzK) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR.uYRSwDm());
                                if (!mF0hzK.jNLC3lHE().equals(mF0hzK2.jNLC3lHE()) || !mF0hzK.bzHsCEa().equals(mF0hzK2.bzHsCEa()) || mF0hzK.ajI4U() != mF0hzK2.ajI4U() || !mF0hzK.kOOHmYh().equals(mF0hzK2.kOOHmYh())) {
                                    break;
                                }
                                Iterator it2 = mF0hzK.qCP0O().iterator();
                                while (true) {
                                    jYdGaB1bU = -1;
                                    if (!it2.hasNext()) {
                                        jYdGaB1bU2 = -1;
                                        break;
                                    }
                                    com.google.android.gms.internal.measurement.C5n1dZn c5n1dZn = (com.google.android.gms.internal.measurement.C5n1dZn) it2.next();
                                    if ("_npa".equals(c5n1dZn.hOK23P5())) {
                                        jYdGaB1bU2 = c5n1dZn.ydGaB1bU();
                                        break;
                                    }
                                }
                                for (com.google.android.gms.internal.measurement.C5n1dZn c5n1dZn2 : mF0hzK2.qCP0O()) {
                                    if ("_npa".equals(c5n1dZn2.hOK23P5())) {
                                        jYdGaB1bU = c5n1dZn2.ydGaB1bU();
                                        break;
                                    }
                                }
                                if (jYdGaB1bU2 != jYdGaB1bU) {
                                    break;
                                }
                            }
                            if (!cursorQuery.isNull(2)) {
                                mY3jR.sgCXktTD(cursorQuery.getInt(2));
                            }
                            length += bArrSupclA.length;
                            arrayList.add(Pair.create((com.google.android.gms.internal.measurement.MF0hzK) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR.uYRSwDm()), Long.valueOf(j10)));
                        } catch (IOException e10) {
                            dUI84().gA0EO().eLbhX59K("Failed to merge queued bundle. appId", O4dWSEah.oyaOvpOs(str), e10);
                        }
                        if (!cursorQuery.moveToNext() || length > i11) {
                            break;
                        }
                        i12 = 1;
                    } catch (IOException e11) {
                        dUI84().gA0EO().eLbhX59K("Failed to unzip queued bundle. appId", O4dWSEah.oyaOvpOs(str), e11);
                    }
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e12) {
                dUI84().gA0EO().eLbhX59K("Error querying bundles. appId", O4dWSEah.oyaOvpOs(str), e12);
                List list2 = Collections.EMPTY_LIST;
                if (0 != 0) {
                    cursor.close();
                }
                return list2;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final void akPTh9t(List list) {
        q1ORKN();
        rtsRj();
        f5zilcb.VVpVRy.uTIfLNK0(list);
        f5zilcb.VVpVRy.yxejkub(list.size());
        if (e13FQ6()) {
            String str = "(" + TextUtils.join(",", list) + ")";
            if (sgCXktTD("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                dUI84().d3penA().eszJ2B0a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                mK94T().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e10) {
                dUI84().gA0EO().aXYSYCVY("Error incrementing retry count. error", e10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:38:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x005a: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:91), block:B:14:0x0059 */
    public final SFMiYa bJd1xA(String str) throws Throwable {
        Throwable th2;
        Cursor cursorQuery;
        Cursor cursor;
        f5zilcb.VVpVRy.dUI84(str);
        q1ORKN();
        rtsRj();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = mK94T().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    byte[] blob = cursorQuery.getBlob(0);
                    String string = cursorQuery.getString(1);
                    String string2 = cursorQuery.getString(2);
                    if (cursorQuery.moveToNext()) {
                        dUI84().gA0EO().aXYSYCVY("Got multiple records for app config, expected one. appId", O4dWSEah.oyaOvpOs(str));
                    }
                    if (blob == null) {
                        cursorQuery.close();
                        return null;
                    }
                    SFMiYa sFMiYa = new SFMiYa(blob, string, string2);
                    cursorQuery.close();
                    return sFMiYa;
                } catch (SQLiteException e10) {
                    e = e10;
                    dUI84().gA0EO().eLbhX59K("Error querying remote config. appId", O4dWSEah.oyaOvpOs(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e11) {
                e = e11;
                cursorQuery = null;
            } catch (Throwable th3) {
                th2 = th3;
                if (cursor2 != null) {
                    throw th2;
                }
                cursor2.close();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
            cursor2 = cursor;
            if (cursor2 != null) {
                throw th2;
            }
            cursor2.close();
            throw th2;
        }
    }

    public final void bYzRfh() {
        rtsRj();
        mK94T().endTransaction();
    }

    public final boolean baBvqf(zzaf zzafVar) {
        f5zilcb.VVpVRy.uTIfLNK0(zzafVar);
        q1ORKN();
        rtsRj();
        String str = zzafVar.njNibPNp;
        f5zilcb.VVpVRy.uTIfLNK0(str);
        if (cSo0B(str, zzafVar.gmzPK.vo5p9AUA) == null && sgCXktTD("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", zzafVar.vo5p9AUA);
        contentValues.put("name", zzafVar.gmzPK.vo5p9AUA);
        m7KrVcu(contentValues, "value", f5zilcb.VVpVRy.uTIfLNK0(zzafVar.gmzPK.zza()));
        contentValues.put("active", Boolean.valueOf(zzafVar.xINpNt2d));
        contentValues.put("trigger_event_name", zzafVar.fdmP9GD);
        contentValues.put("trigger_timeout", Long.valueOf(zzafVar.pz7TsV));
        oZ7qYn();
        contentValues.put("timed_out_event", UmEcNy.yRhi0ouT(zzafVar.vskcqLTQ));
        contentValues.put("creation_timestamp", Long.valueOf(zzafVar.zYD7SXW6));
        oZ7qYn();
        contentValues.put("triggered_event", UmEcNy.yRhi0ouT(zzafVar.dNE3s));
        contentValues.put("triggered_timestamp", Long.valueOf(zzafVar.gmzPK.gmzPK));
        contentValues.put("time_to_live", Long.valueOf(zzafVar.i2VlO));
        oZ7qYn();
        contentValues.put("expired_event", UmEcNy.yRhi0ouT(zzafVar.zigsCJW));
        try {
            if (mK94T().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            dUI84().gA0EO().aXYSYCVY("Failed to insert/update conditional user property (got -1)", O4dWSEah.oyaOvpOs(str));
            return true;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing conditional user property", O4dWSEah.oyaOvpOs(str), e10);
            return true;
        }
    }

    @Override // bcbyb2.GJMKnq
    public final boolean bsO5Vo() {
        return false;
    }

    public final void bzHsCEa(String str, AliKj1I aliKj1I) {
        f5zilcb.VVpVRy.uTIfLNK0(aliKj1I);
        q1ORKN();
        rtsRj();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", aliKj1I.eszJ2B0a);
        contentValues.put("name", aliKj1I.aXYSYCVY);
        contentValues.put("lifetime_count", Long.valueOf(aliKj1I.eLbhX59K));
        contentValues.put("current_bundle_count", Long.valueOf(aliKj1I.zDWsfFRp));
        contentValues.put("last_fire_timestamp", Long.valueOf(aliKj1I.osx7Pl0E));
        contentValues.put("last_bundled_timestamp", Long.valueOf(aliKj1I.dUI84));
        contentValues.put("last_bundled_day", aliKj1I.oZ7qYn);
        contentValues.put("last_sampled_complex_event_id", aliKj1I.rjljd6i);
        contentValues.put("last_sampling_rate", aliKj1I.zPJpxWz);
        contentValues.put("current_session_count", Long.valueOf(aliKj1I.ivfTYNl));
        Boolean bool = aliKj1I.qLLw0g;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (mK94T().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                dUI84().gA0EO().aXYSYCVY("Failed to insert/update event aggregates (got -1). appId", O4dWSEah.oyaOvpOs(aliKj1I.eszJ2B0a));
            }
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing event aggregates. appId", O4dWSEah.oyaOvpOs(aliKj1I.eszJ2B0a), e10);
        }
    }

    public final long c1pvtY() {
        return gA0EO("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    public final String cNOKsX() {
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        HIlq5 hIlq5 = HIlq5.GOOGLE_SIGNAL;
        return "app_id=? AND (" + ("(upload_type = " + hIlq5.zza() + " AND (ABS(creation_timestamp - " + jCurrentTimeMillis + ") <= CAST(" + GU39Hcg.fIz14cTt() + " AS INTEGER)))") + " OR" + ("(upload_type != " + hIlq5.zza() + " AND (ABS(creation_timestamp - " + jCurrentTimeMillis + ") <= CAST(" + GU39Hcg.m7KrVcu() + " AS INTEGER)))") + ")";
    }

    public final PIpdEzP cSo0B(String str, String str2) {
        Throwable th2;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.dUI84(str2);
        q1ORKN();
        rtsRj();
        Cursor cursor = null;
        try {
            cursorQuery = mK94T().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j10 = cursorQuery.getLong(0);
                    Object objF4bPf = f4bPf(cursorQuery, 1);
                    if (objF4bPf == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        PIpdEzP pIpdEzP = new PIpdEzP(str3, cursorQuery.getString(2), str4, j10, objF4bPf);
                        if (cursorQuery.moveToNext()) {
                            dUI84().gA0EO().aXYSYCVY("Got multiple records for user property, expected one. appId", O4dWSEah.oyaOvpOs(str3));
                        }
                        cursorQuery.close();
                        return pIpdEzP;
                    } catch (SQLiteException e10) {
                        e = e10;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            } catch (SQLiteException e11) {
                e = e11;
                str3 = str;
                str4 = str2;
            }
            sQLiteException = e;
        } catch (SQLiteException e12) {
            str3 = str;
            str4 = str2;
            sQLiteException = e12;
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
        }
        dUI84().gA0EO().zDWsfFRp("Error querying user property. appId", O4dWSEah.oyaOvpOs(str3), ivfTYNl().dUI84(str4), sQLiteException);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final boolean cn2fu(String str, zznk zznkVar) {
        q1ORKN();
        rtsRj();
        f5zilcb.VVpVRy.uTIfLNK0(zznkVar);
        f5zilcb.VVpVRy.dUI84(str);
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        if (zznkVar.vo5p9AUA < jCurrentTimeMillis - GU39Hcg.m7KrVcu() || zznkVar.vo5p9AUA > GU39Hcg.m7KrVcu() + jCurrentTimeMillis) {
            dUI84().d3penA().zDWsfFRp("Storing trigger URI outside of the max retention time span. appId, now, timestamp", O4dWSEah.oyaOvpOs(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zznkVar.vo5p9AUA));
        }
        dUI84().ceTXybVl().eszJ2B0a("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", zznkVar.njNibPNp);
        contentValues.put("source", Integer.valueOf(zznkVar.gmzPK));
        contentValues.put("timestamp_millis", Long.valueOf(zznkVar.vo5p9AUA));
        try {
            if (mK94T().insert("trigger_uris", null, contentValues) != -1) {
                return true;
            }
            dUI84().gA0EO().aXYSYCVY("Failed to insert trigger URI (got -1). appId", O4dWSEah.oyaOvpOs(str));
            return false;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing trigger URI. appId", O4dWSEah.oyaOvpOs(str), e10);
            return false;
        }
    }

    public final void e0iijGfH() {
        rtsRj();
        mK94T().setTransactionSuccessful();
    }

    public final boolean e13FQ6() {
        return zza().getDatabasePath("google_app_measurement.db").exists();
    }

    public final long eImdmIyv() {
        return gA0EO("select max(timestamp) from raw_events", null, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.database.Cursor] */
    public final String eTQUrp() throws Throwable {
        Throwable th2;
        Cursor cursorRawQuery;
        ?? MK94T = mK94T();
        try {
            try {
                cursorRawQuery = MK94T.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e10) {
                    e = e10;
                    dUI84().gA0EO().aXYSYCVY("Database error getting next bundle app id", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e11) {
                e = e11;
                cursorRawQuery = null;
            } catch (Throwable th3) {
                th2 = th3;
                MK94T = 0;
                if (MK94T != 0) {
                    MK94T.close();
                }
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
            if (MK94T != 0) {
                MK94T.close();
            }
            throw th2;
        }
    }

    public final Gyx10a egsKh(long j10, String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        return z3luKc(j10, str, 1L, false, false, z12, false, z14, z15);
    }

    public final List elpzZmY(String str) {
        f5zilcb.VVpVRy.dUI84(str);
        q1ORKN();
        rtsRj();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = mK94T().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str}, null, null, "rowid", null);
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                do {
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    arrayList.add(new zznk(string, cursorQuery.getLong(1), cursorQuery.getInt(2)));
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e10) {
                dUI84().gA0EO().eLbhX59K("Error querying trigger uris. appId", O4dWSEah.oyaOvpOs(str), e10);
                List list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    public final Object f4bPf(Cursor cursor, int i10) {
        int type = cursor.getType(i10);
        if (type == 0) {
            dUI84().gA0EO().eszJ2B0a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i10));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i10));
        }
        if (type == 3) {
            return cursor.getString(i10);
        }
        if (type != 4) {
            dUI84().gA0EO().aXYSYCVY("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        dUI84().gA0EO().eszJ2B0a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    public final void fDw2PHn() {
        int iDelete;
        q1ORKN();
        rtsRj();
        if (e13FQ6()) {
            long jEszJ2B0a = rJCQt16().ivfTYNl.eszJ2B0a();
            long jEszJ2B0a2 = zzb().eszJ2B0a();
            if (Math.abs(jEszJ2B0a2 - jEszJ2B0a) > GU39Hcg.rrOpSI()) {
                rJCQt16().ivfTYNl.aXYSYCVY(jEszJ2B0a2);
                q1ORKN();
                rtsRj();
                if (!e13FQ6() || (iDelete = mK94T().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(zzb().currentTimeMillis()), String.valueOf(GU39Hcg.m7KrVcu())})) <= 0) {
                    return;
                }
                dUI84().ceTXybVl().aXYSYCVY("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
            }
        }
    }

    public final List fIz14cTt(String str, String str2, String str3) {
        f5zilcb.VVpVRy.dUI84(str);
        q1ORKN();
        rtsRj();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb2 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb2.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3 + ku.XbU7b.ANY_MARKER);
            sb2.append(" and name glob ?");
        }
        return sVizei(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final boolean fJF5ikJ() {
        return sgCXktTD("select count(1) > 0 from raw_events", null) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0031: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:50), block:B:10:0x0031 */
    public final Pair fk0tr(String str, Long l10) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        q1ORKN();
        rtsRj();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = mK94T().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l10)});
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        dUI84().ceTXybVl().eszJ2B0a("Main event not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        Pair pairCreate = Pair.create((com.google.android.gms.internal.measurement.Y1YjOjK6) ((com.google.android.gms.internal.measurement.XxnYoM8) ((com.google.android.gms.internal.measurement.Y1YjOjK6.MY3jR) A7mylo.gA0EO(com.google.android.gms.internal.measurement.Y1YjOjK6.m7KrVcu(), cursorRawQuery.getBlob(0))).uYRSwDm()), Long.valueOf(cursorRawQuery.getLong(1)));
                        cursorRawQuery.close();
                        return pairCreate;
                    } catch (IOException e10) {
                        dUI84().gA0EO().zDWsfFRp("Failed to merge main event. appId, eventId", O4dWSEah.oyaOvpOs(str), l10, e10);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    dUI84().gA0EO().aXYSYCVY("Error selecting main event", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e12) {
                e = e12;
                cursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor2 = cursor;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final boolean g6RGH0(String str) {
        if (Sl9a6Nc.eszJ2B0a() && !eLbhX59K().jAM6dcNA(Qq2TyU2J.sgCXktTD)) {
            return false;
        }
        String strCNOKsX = cNOKsX();
        StringBuilder sb2 = new StringBuilder("SELECT COUNT(1) > 0 FROM upload_queue WHERE ");
        sb2.append(strCNOKsX);
        return sgCXktTD(sb2.toString(), new String[]{str}) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    public final long gA0EO(String str, String[] strArr, long j10) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = mK94T().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j10;
                }
                long j11 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j11;
            } catch (SQLiteException e10) {
                dUI84().gA0EO().eLbhX59K("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th2;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final AliKj1I gGesuy64(String str, String str2, String str3) throws Throwable {
        Cursor cursorQuery;
        Boolean boolValueOf;
        f5zilcb.VVpVRy.dUI84(str2);
        f5zilcb.VVpVRy.dUI84(str3);
        q1ORKN();
        rtsRj();
        AbstractWindowedCursor abstractWindowedCursor = 0;
        try {
            try {
                cursorQuery = mK94T().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j10 = cursorQuery.getLong(0);
                    long j11 = cursorQuery.getLong(1);
                    long j12 = cursorQuery.getLong(2);
                    long j13 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    AliKj1I aliKj1I = new AliKj1I(str2, str3, j10, j11, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j12, j13, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        dUI84().gA0EO().aXYSYCVY("Got multiple records for event aggregates, expected one. appId", O4dWSEah.oyaOvpOs(str2));
                    }
                    cursorQuery.close();
                    return aliKj1I;
                } catch (SQLiteException e10) {
                    e = e10;
                    dUI84().gA0EO().zDWsfFRp("Error querying events. appId", O4dWSEah.oyaOvpOs(str2), ivfTYNl().eLbhX59K(str3), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e11) {
                e = e11;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (abstractWindowedCursor != 0) {
                    abstractWindowedCursor.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            abstractWindowedCursor = "current_bundle_count";
            if (abstractWindowedCursor != 0) {
                abstractWindowedCursor.close();
            }
            throw th;
        }
    }

    public final void gOqrBax(String str, LksRT6 lksRT6) {
        f5zilcb.VVpVRy.uTIfLNK0(str);
        f5zilcb.VVpVRy.uTIfLNK0(lksRT6);
        q1ORKN();
        rtsRj();
        if (eLbhX59K().jAM6dcNA(Qq2TyU2J.tV9jQB5)) {
            MoZI6DVe moZI6DVeTV9jQB5 = tV9jQB5(str);
            MoZI6DVe moZI6DVe = MoZI6DVe.eLbhX59K;
            if (moZI6DVeTV9jQB5 == moZI6DVe) {
                nZaGFW(str, moZI6DVe);
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", lksRT6.zPJpxWz());
        kOOHmYh("consent_settings", "app_id", contentValues);
    }

    public final boolean gbFHS2(String str, Bundle bundle) {
        q1ORKN();
        rtsRj();
        byte[] bArrRjljd6i = uTIfLNK0().wtGiK9b(new IMpOqqn(this.eszJ2B0a, "", str, "dep", 0L, 0L, bundle)).rjljd6i();
        dUI84().ceTXybVl().eLbhX59K("Saving default event parameters, appId, data size", ivfTYNl().eLbhX59K(str), Integer.valueOf(bArrRjljd6i.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrRjljd6i);
        try {
            if (mK94T().insertWithOnConflict("default_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            dUI84().gA0EO().aXYSYCVY("Failed to insert default event parameters (got -1). appId", O4dWSEah.oyaOvpOs(str));
            return false;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing default event parameters. appId", O4dWSEah.oyaOvpOs(str), e10);
            return false;
        }
    }

    public final MoZI6DVe h50zL1N(String str) {
        f5zilcb.VVpVRy.uTIfLNK0(str);
        q1ORKN();
        rtsRj();
        return MoZI6DVe.rJCQt16(ydGaB1bU("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}, ""));
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0173  */
    /* JADX WARN: Code duplicated, block: B:72:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final MPwmFsf hFmLjv(String str) throws Throwable {
        Throwable th2;
        Cursor cursorQuery;
        TeLT1 teLT1;
        f5zilcb.VVpVRy.dUI84(str);
        q1ORKN();
        rtsRj();
        ?? r10 = 0;
        if (Sl9a6Nc.eszJ2B0a()) {
            GU39Hcg gU39HcgELbhX59K = eLbhX59K();
            teLT1 = Qq2TyU2J.sgCXktTD;
            if (!gU39HcgELbhX59K.jAM6dcNA(teLT1)) {
                return null;
            }
        }
        try {
            try {
                cursorQuery = mK94T().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count"}, cNOKsX(), new String[]{str}, null, null, "creation_timestamp ASC", "1");
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(3);
                    if (TextUtils.isEmpty(string)) {
                        dUI84().jdF33N().eszJ2B0a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
                        cursorQuery.close();
                        return null;
                    }
                    try {
                        com.google.android.gms.internal.measurement.WNxFDvX.MY3jR mY3jR = (com.google.android.gms.internal.measurement.WNxFDvX.MY3jR) A7mylo.gA0EO(com.google.android.gms.internal.measurement.WNxFDvX.d3penA(), cursorQuery.getBlob(2));
                        HIlq5 hIlq5 = HIlq5.values()[cursorQuery.getInt(5)];
                        if (hIlq5 == HIlq5.SGTM || hIlq5 == HIlq5.GOOGLE_ANALYTICS) {
                            if (cursorQuery.getInt(6) > 0) {
                                ArrayList arrayList = new ArrayList();
                                Iterator it2 = mY3jR.eTQUrp().iterator();
                                while (it2.hasNext()) {
                                    com.google.android.gms.internal.measurement.MF0hzK.MY3jR mY3jR2 = (com.google.android.gms.internal.measurement.MF0hzK.MY3jR) ((com.google.android.gms.internal.measurement.MF0hzK) it2.next()).bsO5Vo();
                                    mY3jR2.sgCXktTD(cursorQuery.getInt(6));
                                    arrayList.add((com.google.android.gms.internal.measurement.MF0hzK) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR2.uYRSwDm()));
                                }
                                mY3jR.c1pvtY();
                                mY3jR.n84TFkA9(arrayList);
                            }
                        }
                        HashMap map = new HashMap();
                        String string2 = cursorQuery.getString(4);
                        if (string2 != null) {
                            for (String str2 : string2.split("\r\n")) {
                                if (str2.isEmpty()) {
                                    break;
                                }
                                String[] strArrSplit = str2.split(p497q7.SFMiYa.EQUAL_TO, 2);
                                if (strArrSplit.length != 2) {
                                    dUI84().gA0EO().aXYSYCVY("Invalid upload header: ", str2);
                                    break;
                                }
                                map.put(strArrSplit[0], strArrSplit[1]);
                            }
                        }
                        MPwmFsf mPwmFsfEszJ2B0a = new JRn7sZ().aXYSYCVY(cursorQuery.getLong(0)).zDWsfFRp((com.google.android.gms.internal.measurement.WNxFDvX) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR.uYRSwDm())).ivfTYNl(string).osx7Pl0E(map).eLbhX59K(hIlq5).eszJ2B0a();
                        cursorQuery.close();
                        return mPwmFsfEszJ2B0a;
                    } catch (IOException e10) {
                        dUI84().gA0EO().eLbhX59K("Failed to queued MeasurementBatch from upload_queue. appId", str, e10);
                        cursorQuery.close();
                        return null;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    dUI84().gA0EO().eLbhX59K("Error to querying MeasurementBatch from upload_queue. appId", str, e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e12) {
                e = e12;
                cursorQuery = null;
            } catch (Throwable th3) {
                th2 = th3;
                if (r10 != 0) {
                    throw th2;
                }
                r10.close();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
            r10 = teLT1;
            if (r10 != 0) {
                throw th2;
            }
            r10.close();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0045  */
    public final void hOK23P5(WNxFDvX wNxFDvX, boolean z10, boolean z11) {
        f5zilcb.VVpVRy.uTIfLNK0(wNxFDvX);
        q1ORKN();
        rtsRj();
        String strQ1ORKN = wNxFDvX.q1ORKN();
        f5zilcb.VVpVRy.uTIfLNK0(strQ1ORKN);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strQ1ORKN);
        if (!TcuEr.eszJ2B0a() || !eLbhX59K().jAM6dcNA(Qq2TyU2J.g6RGH0)) {
            contentValues.put("app_instance_id", wNxFDvX.uTIfLNK0());
        } else if (z10) {
            contentValues.put("app_instance_id", (String) null);
        } else if (this.aXYSYCVY.rrOpSI(strQ1ORKN).uTIfLNK0(MoZI6DVe.MY3jR.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", wNxFDvX.uTIfLNK0());
        }
        contentValues.put("gmp_app_id", wNxFDvX.rJCQt16());
        if (!TcuEr.eszJ2B0a() || !eLbhX59K().jAM6dcNA(Qq2TyU2J.g6RGH0) || this.aXYSYCVY.rrOpSI(strQ1ORKN).uTIfLNK0(MoZI6DVe.MY3jR.AD_STORAGE)) {
            contentValues.put("resettable_device_id_hash", wNxFDvX.rtsRj());
        }
        contentValues.put("last_bundle_index", Long.valueOf(wNxFDvX.gGesuy64()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(wNxFDvX.r5PETn()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(wNxFDvX.rE2D9ww()));
        contentValues.put(p497q7.SFMiYa.COUNTLY_KEY_APP_VERSION, wNxFDvX.yxejkub());
        contentValues.put("app_store", wNxFDvX.uYRSwDm());
        contentValues.put("gmp_version", Long.valueOf(wNxFDvX.aB0u11()));
        contentValues.put("dev_cert_hash", Long.valueOf(wNxFDvX.ax4dV()));
        contentValues.put("measurement_enabled", Boolean.valueOf(wNxFDvX.eTQUrp()));
        contentValues.put("day", Long.valueOf(wNxFDvX.pGHyP()));
        contentValues.put("daily_public_events_count", Long.valueOf(wNxFDvX.e13FQ6()));
        contentValues.put("daily_events_count", Long.valueOf(wNxFDvX.supclA()));
        contentValues.put("daily_conversions_count", Long.valueOf(wNxFDvX.dhljW()));
        contentValues.put("config_fetched_time", Long.valueOf(wNxFDvX.akPTh9t()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(wNxFDvX.cNOKsX()));
        contentValues.put("app_version_int", Long.valueOf(wNxFDvX.yiLiUsMh()));
        contentValues.put("firebase_instance_id", wNxFDvX.mTWLV());
        contentValues.put("daily_error_events_count", Long.valueOf(wNxFDvX.zlPyDfl()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(wNxFDvX.iQPti()));
        contentValues.put("health_monitor_sample", wNxFDvX.jAM6dcNA());
        contentValues.put("android_id", Long.valueOf(wNxFDvX.sVizei()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(wNxFDvX.mK94T()));
        contentValues.put("admob_app_id", wNxFDvX.zPJpxWz());
        contentValues.put("dynamite_version", Long.valueOf(wNxFDvX.k1RnCK1W()));
        if (!TcuEr.eszJ2B0a() || !eLbhX59K().jAM6dcNA(Qq2TyU2J.g6RGH0) || this.aXYSYCVY.rrOpSI(strQ1ORKN).uTIfLNK0(MoZI6DVe.MY3jR.ANALYTICS_STORAGE)) {
            contentValues.put("session_stitching_token", wNxFDvX.n84TFkA9());
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(wNxFDvX.wtGiK9b()));
        contentValues.put("target_os_version", Long.valueOf(wNxFDvX.o2Yc6s8()));
        contentValues.put("session_stitching_token_hash", Long.valueOf(wNxFDvX.pfHToxF()));
        if (LIN30P.eszJ2B0a() && eLbhX59K().fk0tr(strQ1ORKN, Qq2TyU2J.r5PETn)) {
            contentValues.put("ad_services_version", Integer.valueOf(wNxFDvX.eszJ2B0a()));
            contentValues.put("attribution_eligibility_status", Long.valueOf(wNxFDvX.jNLC3lHE()));
        }
        if (LsVQP.eszJ2B0a() && eLbhX59K().fk0tr(strQ1ORKN, Qq2TyU2J.sxIF4R1)) {
            contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(wNxFDvX.jdF33N()));
        }
        contentValues.put("npa_metadata_value", wNxFDvX.cSo0B());
        if (Sl9a6Nc.eszJ2B0a() && eLbhX59K().fk0tr(strQ1ORKN, Qq2TyU2J.cNOKsX)) {
            oZ7qYn();
            if (UmEcNy.gGesuy64(strQ1ORKN)) {
                contentValues.put("bundle_delivery_index", Long.valueOf(wNxFDvX.pv6OM()));
            }
        }
        if (Sl9a6Nc.eszJ2B0a() && eLbhX59K().fk0tr(strQ1ORKN, Qq2TyU2J.u4hrVG5i)) {
            contentValues.put("sgtm_preview_key", wNxFDvX.bsO5Vo());
        }
        contentValues.put("dma_consent_state", Integer.valueOf(wNxFDvX.myMyVU()));
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(wNxFDvX.fk0tr()));
        if (OTXTuV.eszJ2B0a() && eLbhX59K().fk0tr(strQ1ORKN, Qq2TyU2J.k85yoboL)) {
            contentValues.put("serialized_npa_metadata", wNxFDvX.oyaOvpOs());
        }
        List listSMxPLer = wNxFDvX.sMxPLer();
        if (listSMxPLer != null) {
            if (listSMxPLer.isEmpty()) {
                dUI84().d3penA().aXYSYCVY("Safelisted events should not be an empty list. appId", strQ1ORKN);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listSMxPLer));
            }
        }
        if (KK4Nq.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.asrpyB) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        if (eLbhX59K().jAM6dcNA(Qq2TyU2J.yeAakhkZ)) {
            contentValues.put("unmatched_pfo", wNxFDvX.bJd1xA());
            contentValues.put("unmatched_uwa", wNxFDvX.oZuW0());
        }
        if (DGVjZrdA.eszJ2B0a() && eLbhX59K().fk0tr(strQ1ORKN, Qq2TyU2J.elpzZmY)) {
            contentValues.put("ad_campaign_info", wNxFDvX.gA0EO());
        }
        try {
            SQLiteDatabase sQLiteDatabaseMK94T = mK94T();
            if (sQLiteDatabaseMK94T.update("apps", contentValues, "app_id = ?", new String[]{strQ1ORKN}) == 0 && sQLiteDatabaseMK94T.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                dUI84().gA0EO().aXYSYCVY("Failed to insert/update app (got -1). appId", O4dWSEah.oyaOvpOs(strQ1ORKN));
            }
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing app. appId", O4dWSEah.oyaOvpOs(strQ1ORKN), e10);
        }
    }

    public final void ixFdeR() {
        rtsRj();
        mK94T().beginTransaction();
    }

    public final void jNLC3lHE(String str, MoZI6DVe moZI6DVe) {
        f5zilcb.VVpVRy.uTIfLNK0(str);
        f5zilcb.VVpVRy.uTIfLNK0(moZI6DVe);
        q1ORKN();
        rtsRj();
        nZaGFW(str, tV9jQB5(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", moZI6DVe.mK94T());
        kOOHmYh("consent_settings", "app_id", contentValues);
    }

    public final Map jQ1un5PA(String str) {
        rtsRj();
        q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = mK94T().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
                do {
                    int i10 = cursorQuery.getInt(0);
                    try {
                        mY3jR.put(Integer.valueOf(i10), (com.google.android.gms.internal.measurement.TL9Sj) ((com.google.android.gms.internal.measurement.XxnYoM8) ((com.google.android.gms.internal.measurement.TL9Sj.MY3jR) A7mylo.gA0EO(com.google.android.gms.internal.measurement.TL9Sj.sVizei(), cursorQuery.getBlob(1))).uYRSwDm()));
                    } catch (IOException e10) {
                        dUI84().gA0EO().zDWsfFRp("Failed to merge filter results. appId, audienceId, error", O4dWSEah.oyaOvpOs(str), Integer.valueOf(i10), e10);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return mY3jR;
            } catch (SQLiteException e11) {
                dUI84().gA0EO().eLbhX59K("Database error querying filter results. appId", O4dWSEah.oyaOvpOs(str), e11);
                Map map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    public final long jdF33N(String str) {
        f5zilcb.VVpVRy.dUI84(str);
        q1ORKN();
        rtsRj();
        try {
            return mK94T().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, eLbhX59K().sMxPLer(str, Qq2TyU2J.rJCQt16))))});
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error deleting over the limit events. appId", O4dWSEah.oyaOvpOs(str), e10);
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0119  */
    public final zzaf jwHWK(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.dUI84(str2);
        q1ORKN();
        rtsRj();
        Cursor cursor = null;
        try {
            cursorQuery = mK94T().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objF4bPf = f4bPf(cursorQuery, 1);
                    boolean z10 = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j10 = cursorQuery.getLong(4);
                    A7mylo a7myloUTIfLNK0 = uTIfLNK0();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<zzbh> creator = zzbh.CREATOR;
                    zzbh zzbhVar = (zzbh) a7myloUTIfLNK0.nyeBEo(blob, creator);
                    str3 = str2;
                    try {
                        zzaf zzafVar = new zzaf(str, str4, new zzok(str3, cursorQuery.getLong(8), objF4bPf, str4), cursorQuery.getLong(6), z10, string2, zzbhVar, j10, (zzbh) uTIfLNK0().nyeBEo(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (zzbh) uTIfLNK0().nyeBEo(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            dUI84().gA0EO().eLbhX59K("Got multiple records for conditional property, expected one", O4dWSEah.oyaOvpOs(str), ivfTYNl().dUI84(str3));
                        }
                        cursorQuery.close();
                        return zzafVar;
                    } catch (SQLiteException e10) {
                        e = e10;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e11) {
                e = e11;
                str3 = str2;
            }
        } catch (SQLiteException e12) {
            e = e12;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        dUI84().gA0EO().zDWsfFRp("Error querying conditional property", O4dWSEah.oyaOvpOs(str), ivfTYNl().dUI84(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final Map k85yoboL(String str) {
        f5zilcb.VVpVRy.dUI84(str);
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = mK94T().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.XHtY1tQ xHtY1tQ = (com.google.android.gms.internal.measurement.XHtY1tQ) ((com.google.android.gms.internal.measurement.XxnYoM8) ((com.google.android.gms.internal.measurement.XHtY1tQ.MY3jR) A7mylo.gA0EO(com.google.android.gms.internal.measurement.XHtY1tQ.ceTXybVl(), cursorQuery.getBlob(1))).uYRSwDm());
                        if (xHtY1tQ.m7KrVcu()) {
                            int i10 = cursorQuery.getInt(0);
                            List arrayList = (List) mY3jR.get(Integer.valueOf(i10));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                mY3jR.put(Integer.valueOf(i10), arrayList);
                            }
                            arrayList.add(xHtY1tQ);
                        }
                    } catch (IOException e10) {
                        dUI84().gA0EO().eLbhX59K("Failed to merge filter. appId", O4dWSEah.oyaOvpOs(str), e10);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return mY3jR;
            } catch (SQLiteException e11) {
                dUI84().gA0EO().eLbhX59K("Database error querying filters. appId", O4dWSEah.oyaOvpOs(str), e11);
                Map map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    public final void kOOHmYh(String str, String str2, ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseMK94T = mK94T();
            String asString = contentValues.getAsString(str2);
            if (asString == null) {
                dUI84().fk0tr().aXYSYCVY("Value of the primary key is not set.", O4dWSEah.oyaOvpOs(str2));
                return;
            }
            if (sQLiteDatabaseMK94T.update(str, contentValues, str2 + " = ?", new String[]{asString}) == 0 && sQLiteDatabaseMK94T.insertWithOnConflict(str, null, contentValues, 5) == -1) {
                dUI84().gA0EO().eLbhX59K("Failed to insert/update table (got -1). key", O4dWSEah.oyaOvpOs(str), O4dWSEah.oyaOvpOs(str2));
            }
        } catch (SQLiteException e10) {
            dUI84().gA0EO().zDWsfFRp("Error storing into table. key", O4dWSEah.oyaOvpOs(str), O4dWSEah.oyaOvpOs(str2), e10);
        }
    }

    public final boolean kuaYnerb() {
        return sgCXktTD("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    public final SQLiteDatabase mK94T() {
        q1ORKN();
        try {
            return this.zDWsfFRp.getWritableDatabase();
        } catch (SQLiteException e10) {
            dUI84().d3penA().aXYSYCVY("Error opening database", e10);
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    public final Object myMyVU(String str, String[] strArr, NUIvmoc nUIvmoc) throws Throwable {
        Cursor cursorRawQuery;
        ?? r10 = 0;
        try {
            try {
                cursorRawQuery = mK94T().rawQuery(str, strArr);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        Object objEszJ2B0a = nUIvmoc.eszJ2B0a(cursorRawQuery);
                        cursorRawQuery.close();
                        return objEszJ2B0a;
                    }
                    dUI84().ceTXybVl().eszJ2B0a("No data found");
                    cursorRawQuery.close();
                    return null;
                } catch (SQLiteException e10) {
                    e = e10;
                    dUI84().gA0EO().aXYSYCVY("Error querying database.", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e11) {
                e = e11;
                cursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r10 = str;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
    }

    public final void nCkWf(String str) {
        AliKj1I aliKj1IPfHToxF;
        sxIF4R1("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = mK94T().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return;
                }
                do {
                    String string = cursorQuery.getString(0);
                    if (string != null && (aliKj1IPfHToxF = pfHToxF(str, string)) != null) {
                        bzHsCEa("events_snapshot", aliKj1IPfHToxF);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            } catch (SQLiteException e10) {
                dUI84().gA0EO().eLbhX59K("Error creating snapshot. appId", O4dWSEah.oyaOvpOs(str), e10);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    public final void nZaGFW(String str, MoZI6DVe moZI6DVe) {
        f5zilcb.VVpVRy.uTIfLNK0(str);
        f5zilcb.VVpVRy.uTIfLNK0(moZI6DVe);
        q1ORKN();
        rtsRj();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", moZI6DVe.mK94T());
        contentValues.put("consent_source", Integer.valueOf(moZI6DVe.aXYSYCVY()));
        kOOHmYh("consent_settings", "app_id", contentValues);
    }

    public final int nyeBEo(String str, String str2) {
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.dUI84(str2);
        q1ORKN();
        rtsRj();
        try {
            return mK94T().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            dUI84().gA0EO().zDWsfFRp("Error deleting conditional property", O4dWSEah.oyaOvpOs(str), ivfTYNl().dUI84(str2), e10);
            return 0;
        }
    }

    public final WNxFDvX o2Yc6s8(String str) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        f5zilcb.VVpVRy.dUI84(str);
        q1ORKN();
        rtsRj();
        Cursor cursor = null;
        try {
            cursorQuery = mK94T().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", p497q7.SFMiYa.COUNTLY_KEY_APP_VERSION, "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    WNxFDvX wNxFDvX = new WNxFDvX(this.aXYSYCVY.pGHyP(), str);
                    if (!TcuEr.eszJ2B0a() || !eLbhX59K().jAM6dcNA(Qq2TyU2J.g6RGH0) || this.aXYSYCVY.rrOpSI(str).uTIfLNK0(MoZI6DVe.MY3jR.ANALYTICS_STORAGE)) {
                        wNxFDvX.d3penA(cursorQuery.getString(0));
                    }
                    wNxFDvX.wZvYQ(cursorQuery.getString(1));
                    if (!TcuEr.eszJ2B0a() || !eLbhX59K().jAM6dcNA(Qq2TyU2J.g6RGH0) || this.aXYSYCVY.rrOpSI(str).uTIfLNK0(MoZI6DVe.MY3jR.AD_STORAGE)) {
                        wNxFDvX.baBvqf(cursorQuery.getString(2));
                    }
                    wNxFDvX.sgCXktTD(cursorQuery.getLong(3));
                    wNxFDvX.nZaGFW(cursorQuery.getLong(4));
                    wNxFDvX.u4hrVG5i(cursorQuery.getLong(5));
                    wNxFDvX.rrOpSI(cursorQuery.getString(6));
                    wNxFDvX.aNB31q(cursorQuery.getString(7));
                    wNxFDvX.asrpyB(cursorQuery.getLong(8));
                    wNxFDvX.ajI4U(cursorQuery.getLong(9));
                    wNxFDvX.f4bPf(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    wNxFDvX.cn2fu(cursorQuery.getLong(11));
                    wNxFDvX.pXVfQS(cursorQuery.getLong(12));
                    wNxFDvX.oqgjooY(cursorQuery.getLong(13));
                    wNxFDvX.gOqrBax(cursorQuery.getLong(14));
                    wNxFDvX.m7KrVcu(cursorQuery.getLong(15));
                    wNxFDvX.zgyCN88q(cursorQuery.getLong(16));
                    wNxFDvX.egsKh(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    wNxFDvX.bzHsCEa(cursorQuery.getString(18));
                    wNxFDvX.kOOHmYh(cursorQuery.getLong(19));
                    wNxFDvX.oFBLnx7(cursorQuery.getLong(20));
                    wNxFDvX.htsFy(cursorQuery.getString(21));
                    wNxFDvX.oZ7qYn(cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0);
                    wNxFDvX.osx7Pl0E(cursorQuery.getString(24));
                    wNxFDvX.rCZ0V(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        wNxFDvX.dUI84(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                    }
                    if (!TcuEr.eszJ2B0a() || !eLbhX59K().jAM6dcNA(Qq2TyU2J.g6RGH0) || this.aXYSYCVY.rrOpSI(str).uTIfLNK0(MoZI6DVe.MY3jR.ANALYTICS_STORAGE)) {
                        wNxFDvX.qCP0O(cursorQuery.getString(28));
                    }
                    if (Sl9a6Nc.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.cNOKsX)) {
                        oZ7qYn();
                        if (UmEcNy.gGesuy64(str)) {
                            wNxFDvX.fIz14cTt((cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true);
                            wNxFDvX.pIeOLUO0(cursorQuery.getLong(39));
                            if (eLbhX59K().jAM6dcNA(Qq2TyU2J.u4hrVG5i)) {
                                wNxFDvX.yRhi0ouT(cursorQuery.getString(36));
                            }
                        }
                    }
                    wNxFDvX.jwHWK(cursorQuery.getLong(30));
                    wNxFDvX.oG3PNj(cursorQuery.getLong(31));
                    if (LIN30P.eszJ2B0a() && eLbhX59K().fk0tr(str, Qq2TyU2J.r5PETn)) {
                        wNxFDvX.aXYSYCVY(cursorQuery.getInt(32));
                        wNxFDvX.ydGaB1bU(cursorQuery.getLong(35));
                    }
                    if (LsVQP.eszJ2B0a() && eLbhX59K().fk0tr(str, Qq2TyU2J.sxIF4R1)) {
                        wNxFDvX.hOK23P5((cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true);
                    }
                    if (cursorQuery.isNull(34)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                    }
                    wNxFDvX.zDWsfFRp(boolValueOf);
                    wNxFDvX.sgXstV(cursorQuery.getInt(37));
                    wNxFDvX.z3luKc(cursorQuery.getInt(38));
                    if (OTXTuV.eszJ2B0a() && eLbhX59K().fk0tr(str, Qq2TyU2J.k85yoboL)) {
                        String string = cursorQuery.getString(40);
                        if (string == null) {
                            string = "";
                        }
                        wNxFDvX.gbFHS2(string);
                    }
                    if (eLbhX59K().jAM6dcNA(Qq2TyU2J.yeAakhkZ)) {
                        if (!cursorQuery.isNull(41)) {
                            wNxFDvX.ivfTYNl(Long.valueOf(cursorQuery.getLong(41)));
                        }
                        if (!cursorQuery.isNull(42)) {
                            wNxFDvX.ceTXybVl(Long.valueOf(cursorQuery.getLong(42)));
                        }
                    }
                    if (DGVjZrdA.eszJ2B0a() && eLbhX59K().fk0tr(str, Qq2TyU2J.elpzZmY)) {
                        wNxFDvX.rjljd6i(cursorQuery.getBlob(43));
                    }
                    wNxFDvX.c1pvtY();
                    if (cursorQuery.moveToNext()) {
                        dUI84().gA0EO().aXYSYCVY("Got multiple records for app, expected one. appId", O4dWSEah.oyaOvpOs(str));
                    }
                    cursorQuery.close();
                    return wNxFDvX;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                }
            } catch (SQLiteException e10) {
                e = e10;
                dUI84().gA0EO().eLbhX59K("Error querying app. appId", O4dWSEah.oyaOvpOs(str), e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
        th = th2;
        cursor = cursorQuery;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    public final boolean oFBLnx7(String str, int i10, com.google.android.gms.internal.measurement.EmRtIy emRtIy) {
        rtsRj();
        q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.uTIfLNK0(emRtIy);
        if (emRtIy.ceTXybVl().isEmpty()) {
            dUI84().d3penA().zDWsfFRp("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", O4dWSEah.oyaOvpOs(str), Integer.valueOf(i10), String.valueOf(emRtIy.sgXstV() ? Integer.valueOf(emRtIy.zPJpxWz()) : null));
            return false;
        }
        byte[] bArrRjljd6i = emRtIy.rjljd6i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i10));
        contentValues.put("filter_id", emRtIy.sgXstV() ? Integer.valueOf(emRtIy.zPJpxWz()) : null);
        contentValues.put("property_name", emRtIy.ceTXybVl());
        contentValues.put("session_scoped", emRtIy.ydGaB1bU() ? Boolean.valueOf(emRtIy.myMyVU()) : null);
        contentValues.put("data", bArrRjljd6i);
        try {
            if (mK94T().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            dUI84().gA0EO().aXYSYCVY("Failed to insert property filter (got -1). appId", O4dWSEah.oyaOvpOs(str));
            return false;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing property filter. appId", O4dWSEah.oyaOvpOs(str), e10);
            return false;
        }
    }

    public final long oG3PNj(String str) {
        f5zilcb.VVpVRy.dUI84(str);
        return gA0EO("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final Map oZuW0(String str, String str2) {
        rtsRj();
        q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.dUI84(str2);
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = mK94T().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.XHtY1tQ xHtY1tQ = (com.google.android.gms.internal.measurement.XHtY1tQ) ((com.google.android.gms.internal.measurement.XxnYoM8) ((com.google.android.gms.internal.measurement.XHtY1tQ.MY3jR) A7mylo.gA0EO(com.google.android.gms.internal.measurement.XHtY1tQ.ceTXybVl(), cursorQuery.getBlob(1))).uYRSwDm());
                        int i10 = cursorQuery.getInt(0);
                        List arrayList = (List) mY3jR.get(Integer.valueOf(i10));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            mY3jR.put(Integer.valueOf(i10), arrayList);
                        }
                        arrayList.add(xHtY1tQ);
                    } catch (IOException e10) {
                        dUI84().gA0EO().eLbhX59K("Failed to merge filter. appId", O4dWSEah.oyaOvpOs(str), e10);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return mY3jR;
            } catch (SQLiteException e11) {
                dUI84().gA0EO().eLbhX59K("Database error querying filters. appId", O4dWSEah.oyaOvpOs(str), e11);
                Map map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    public final boolean oqgjooY(long j10, IMpOqqn iMpOqqn, long j11, boolean z10) {
        q1ORKN();
        rtsRj();
        f5zilcb.VVpVRy.uTIfLNK0(iMpOqqn);
        f5zilcb.VVpVRy.dUI84(iMpOqqn.eszJ2B0a);
        byte[] bArrRjljd6i = uTIfLNK0().wtGiK9b(iMpOqqn).rjljd6i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", iMpOqqn.eszJ2B0a);
        contentValues.put("name", iMpOqqn.aXYSYCVY);
        contentValues.put("timestamp", Long.valueOf(iMpOqqn.zDWsfFRp));
        contentValues.put("metadata_fingerprint", Long.valueOf(j11));
        contentValues.put("data", bArrRjljd6i);
        contentValues.put("realtime", Integer.valueOf(z10 ? 1 : 0));
        try {
            long jUpdate = mK94T().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j10)});
            if (jUpdate == 1) {
                return true;
            }
            dUI84().gA0EO().eLbhX59K("Failed to update raw event. appId, updatedRows", O4dWSEah.oyaOvpOs(iMpOqqn.eszJ2B0a), Long.valueOf(jUpdate));
            return false;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error updating raw event. appId", O4dWSEah.oyaOvpOs(iMpOqqn.eszJ2B0a), e10);
            return false;
        }
    }

    public final boolean pXVfQS(com.google.android.gms.internal.measurement.MF0hzK mF0hzK, boolean z10) {
        q1ORKN();
        rtsRj();
        f5zilcb.VVpVRy.uTIfLNK0(mF0hzK);
        f5zilcb.VVpVRy.dUI84(mF0hzK.mnnFu());
        f5zilcb.VVpVRy.rJCQt16(mF0hzK.cSo0B());
        fDw2PHn();
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        if (mF0hzK.rOicYIrx() < jCurrentTimeMillis - GU39Hcg.m7KrVcu() || mF0hzK.rOicYIrx() > GU39Hcg.m7KrVcu() + jCurrentTimeMillis) {
            dUI84().d3penA().zDWsfFRp("Storing bundle outside of the max uploading time span. appId, now, timestamp", O4dWSEah.oyaOvpOs(mF0hzK.mnnFu()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(mF0hzK.rOicYIrx()));
        }
        try {
            byte[] bArrZlPyDfl = uTIfLNK0().zlPyDfl(mF0hzK.rjljd6i());
            dUI84().ceTXybVl().aXYSYCVY("Saving bundle, size", Integer.valueOf(bArrZlPyDfl.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", mF0hzK.mnnFu());
            contentValues.put("bundle_end_timestamp", Long.valueOf(mF0hzK.rOicYIrx()));
            contentValues.put("data", bArrZlPyDfl);
            contentValues.put("has_realtime", Integer.valueOf(z10 ? 1 : 0));
            if (mF0hzK.tV9jQB5()) {
                contentValues.put("retry_count", Integer.valueOf(mF0hzK.hykDcAq()));
            }
            try {
                if (mK94T().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                dUI84().gA0EO().aXYSYCVY("Failed to insert bundle (got -1). appId", O4dWSEah.oyaOvpOs(mF0hzK.mnnFu()));
                return false;
            } catch (SQLiteException e10) {
                dUI84().gA0EO().eLbhX59K("Error storing bundle. appId", O4dWSEah.oyaOvpOs(mF0hzK.mnnFu()), e10);
                return false;
            }
        } catch (IOException e11) {
            dUI84().gA0EO().eLbhX59K("Data loss. Failed to serialize bundle. appId", O4dWSEah.oyaOvpOs(mF0hzK.mnnFu()), e11);
            return false;
        }
    }

    public final AliKj1I pfHToxF(String str, String str2) {
        return gGesuy64("events", str, str2);
    }

    public final Map pjLCAo(String str) {
        rtsRj();
        q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = mK94T().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str, str});
                if (!cursorRawQuery.moveToFirst()) {
                    Map map = Collections.EMPTY_MAP;
                    cursorRawQuery.close();
                    return map;
                }
                do {
                    int i10 = cursorRawQuery.getInt(0);
                    List arrayList = (List) mY3jR.get(Integer.valueOf(i10));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        mY3jR.put(Integer.valueOf(i10), arrayList);
                    }
                    arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                } while (cursorRawQuery.moveToNext());
                cursorRawQuery.close();
                return mY3jR;
            } catch (SQLiteException e10) {
                dUI84().gA0EO().eLbhX59K("Database error querying scoped filters. appId", O4dWSEah.oyaOvpOs(str), e10);
                Map map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x010e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0114  */
    public final List pv6OM(String str, String str2, String str3) throws Throwable {
        Bv3FS bv3FS;
        String string;
        f5zilcb.VVpVRy.dUI84(str);
        q1ORKN();
        rtsRj();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str4 = str;
                arrayList2.add(str4);
                StringBuilder sb2 = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    string = str2;
                } else {
                    string = str2;
                    try {
                        arrayList2.add(string);
                        sb2.append(" and origin=?");
                    } catch (SQLiteException e10) {
                        e = e10;
                        bv3FS = this;
                        bv3FS.dUI84().gA0EO().zDWsfFRp("(2)Error querying user properties", O4dWSEah.oyaOvpOs(str), string, e);
                        List list = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list;
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(str3 + ku.XbU7b.ANY_MARKER);
                    sb2.append(" and name glob ?");
                }
                cursorQuery = mK94T().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, sb2.toString(), (String[]) arrayList2.toArray(new String[arrayList2.size()]), null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string2 = cursorQuery.getString(0);
                    long j10 = cursorQuery.getLong(1);
                    bv3FS = this;
                    try {
                        try {
                            Object objF4bPf = bv3FS.f4bPf(cursorQuery, 2);
                            string = cursorQuery.getString(3);
                            if (objF4bPf == null) {
                                bv3FS.dUI84().gA0EO().zDWsfFRp("(2)Read invalid user property value, ignoring it", O4dWSEah.oyaOvpOs(str4), string, str3);
                            } else {
                                arrayList.add(new PIpdEzP(str4, string, string2, j10, objF4bPf));
                            }
                            if (!cursorQuery.moveToNext()) {
                                cursorQuery.close();
                                return arrayList;
                            }
                            str4 = str;
                        } catch (SQLiteException e11) {
                            e = e11;
                            bv3FS.dUI84().gA0EO().zDWsfFRp("(2)Error querying user properties", O4dWSEah.oyaOvpOs(str), string, e);
                            List list2 = Collections.EMPTY_LIST;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return list2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                }
                dUI84().gA0EO().aXYSYCVY("Read more than the max allowed user properties, ignoring excess", 1000);
                cursorQuery.close();
                return arrayList;
            } catch (Throwable th3) {
                th = th3;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e = e12;
            bv3FS = this;
            string = str2;
        }
    }

    public final Map pwNLHN6(String str, String str2) {
        rtsRj();
        q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.dUI84(str2);
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = mK94T().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.EmRtIy emRtIy = (com.google.android.gms.internal.measurement.EmRtIy) ((com.google.android.gms.internal.measurement.XxnYoM8) ((com.google.android.gms.internal.measurement.EmRtIy.MY3jR) A7mylo.gA0EO(com.google.android.gms.internal.measurement.EmRtIy.fk0tr(), cursorQuery.getBlob(1))).uYRSwDm());
                        int i10 = cursorQuery.getInt(0);
                        List arrayList = (List) mY3jR.get(Integer.valueOf(i10));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            mY3jR.put(Integer.valueOf(i10), arrayList);
                        }
                        arrayList.add(emRtIy);
                    } catch (IOException e10) {
                        dUI84().gA0EO().eLbhX59K("Failed to merge filter", O4dWSEah.oyaOvpOs(str), e10);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return mY3jR;
            } catch (SQLiteException e11) {
                dUI84().gA0EO().eLbhX59K("Database error querying filters. appId", O4dWSEah.oyaOvpOs(str), e11);
                Map map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    public final boolean qCP0O(String str, Long l10, long j10, com.google.android.gms.internal.measurement.Y1YjOjK6 y1YjOjK6) {
        q1ORKN();
        rtsRj();
        f5zilcb.VVpVRy.uTIfLNK0(y1YjOjK6);
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.uTIfLNK0(l10);
        byte[] bArrRjljd6i = y1YjOjK6.rjljd6i();
        dUI84().ceTXybVl().eLbhX59K("Saving complex main event, appId, data size", ivfTYNl().eLbhX59K(str), Integer.valueOf(bArrRjljd6i.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l10);
        contentValues.put("children_to_process", Long.valueOf(j10));
        contentValues.put("main_event", bArrRjljd6i);
        try {
            if (mK94T().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            dUI84().gA0EO().aXYSYCVY("Failed to insert complex main event (got -1). appId", O4dWSEah.oyaOvpOs(str));
            return false;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing complex main event. appId", O4dWSEah.oyaOvpOs(str), e10);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x002d: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:46), block:B:10:0x002d */
    public final Bundle r5PETn(String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        q1ORKN();
        rtsRj();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = mK94T().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        dUI84().ceTXybVl().eszJ2B0a("Default event parameters not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        com.google.android.gms.internal.measurement.Y1YjOjK6 y1YjOjK6 = (com.google.android.gms.internal.measurement.Y1YjOjK6) ((com.google.android.gms.internal.measurement.XxnYoM8) ((com.google.android.gms.internal.measurement.Y1YjOjK6.MY3jR) A7mylo.gA0EO(com.google.android.gms.internal.measurement.Y1YjOjK6.m7KrVcu(), cursorRawQuery.getBlob(0))).uYRSwDm());
                        uTIfLNK0();
                        Bundle bundleMK94T = A7mylo.mK94T(y1YjOjK6.yiLiUsMh());
                        cursorRawQuery.close();
                        return bundleMK94T;
                    } catch (IOException e10) {
                        dUI84().gA0EO().eLbhX59K("Failed to retrieve default event parameters. appId", O4dWSEah.oyaOvpOs(str), e10);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    dUI84().gA0EO().aXYSYCVY("Error selecting default event parameters", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e12) {
                e = e12;
                cursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor2 = cursor;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final LksRT6 rD35B(String str) {
        f5zilcb.VVpVRy.uTIfLNK0(str);
        q1ORKN();
        rtsRj();
        return LksRT6.zDWsfFRp(ydGaB1bU("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}, ""));
    }

    public final boolean rE2D9ww(String str, List list) {
        f5zilcb.VVpVRy.dUI84(str);
        rtsRj();
        q1ORKN();
        SQLiteDatabase sQLiteDatabaseMK94T = mK94T();
        try {
            long jSgCXktTD = sgCXktTD("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, eLbhX59K().sMxPLer(str, Qq2TyU2J.ceTXybVl)));
            if (jSgCXktTD <= iMax) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                Integer num = (Integer) list.get(i10);
                if (num == null) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String str2 = "(" + TextUtils.join(",", arrayList) + ")";
            StringBuilder sb2 = new StringBuilder("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb2.append(str2);
            sb2.append(" order by rowid desc limit -1 offset ?)");
            return sQLiteDatabaseMK94T.delete("audience_filter_values", sb2.toString(), new String[]{str, Integer.toString(iMax)}) > 0;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Database error querying filters. appId", O4dWSEah.oyaOvpOs(str), e10);
            return false;
        }
    }

    public final void rrOpSI(AliKj1I aliKj1I) {
        bzHsCEa("events", aliKj1I);
    }

    public final List rxiMtKDl(String str) {
        String str2;
        f5zilcb.VVpVRy.dUI84(str);
        q1ORKN();
        rtsRj();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = mK94T().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str3 = string2;
                    long j10 = cursorQuery.getLong(2);
                    Object objF4bPf = f4bPf(cursorQuery, 3);
                    if (objF4bPf == null) {
                        dUI84().gA0EO().aXYSYCVY("Read invalid user property value, ignoring it. appId", O4dWSEah.oyaOvpOs(str));
                        str2 = str;
                    } else {
                        str2 = str;
                        arrayList.add(new PIpdEzP(str2, str3, string, j10, objF4bPf));
                    }
                    try {
                        if (!cursorQuery.moveToNext()) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        str = str2;
                    } catch (SQLiteException e10) {
                        e = e10;
                    }
                }
            } catch (SQLiteException e11) {
                e = e11;
                str2 = str;
            }
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
        dUI84().gA0EO().eLbhX59K("Error querying user properties. appId", O4dWSEah.oyaOvpOs(str2), e);
        List list = Collections.EMPTY_LIST;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }

    public final long sMxPLer() {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = mK94T().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return -1L;
                }
                long j10 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j10;
            } catch (SQLiteException e10) {
                dUI84().gA0EO().aXYSYCVY("Error querying raw events", e10);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return -1L;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    public final List sVizei(String str, String[] strArr) {
        q1ORKN();
        rtsRj();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = mK94T().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objF4bPf = f4bPf(cursorQuery, 3);
                    boolean z10 = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j10 = cursorQuery.getLong(6);
                    A7mylo a7myloUTIfLNK0 = uTIfLNK0();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<zzbh> creator = zzbh.CREATOR;
                    zzbh zzbhVar = (zzbh) a7myloUTIfLNK0.nyeBEo(blob, creator);
                    arrayList.add(new zzaf(string, string2, new zzok(string3, cursorQuery.getLong(10), objF4bPf, string2), cursorQuery.getLong(8), z10, string4, zzbhVar, j10, (zzbh) uTIfLNK0().nyeBEo(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (zzbh) uTIfLNK0().nyeBEo(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                }
                dUI84().gA0EO().aXYSYCVY("Read more than the max allowed conditional properties, ignoring extra", 1000);
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e10) {
                dUI84().gA0EO().aXYSYCVY("Error querying conditional user property value", e10);
                List list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    public final long sgCXktTD(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = mK94T().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j10 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j10;
            } catch (SQLiteException e10) {
                dUI84().gA0EO().eLbhX59K("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [long] */
    public final String sgXstV(long j10) throws Throwable {
        Cursor cursorRawQuery;
        q1ORKN();
        rtsRj();
        ?? r10 = 0;
        try {
            try {
                cursorRawQuery = mK94T().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf((long) j10)});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                    dUI84().ceTXybVl().eszJ2B0a("No expired configs for apps with pending events");
                    cursorRawQuery.close();
                    return null;
                } catch (SQLiteException e10) {
                    e = e10;
                    dUI84().gA0EO().aXYSYCVY("Error selecting expired configs", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e11) {
                e = e11;
                cursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r10 = j10;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
    }

    public final void sxIF4R1(String str, String str2) {
        f5zilcb.VVpVRy.dUI84(str2);
        q1ORKN();
        rtsRj();
        try {
            mK94T().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error deleting snapshot. appId", O4dWSEah.oyaOvpOs(str2), e10);
        }
    }

    public final MoZI6DVe tV9jQB5(String str) {
        f5zilcb.VVpVRy.uTIfLNK0(str);
        q1ORKN();
        rtsRj();
        MoZI6DVe moZI6DVe = (MoZI6DVe) myMyVU("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str}, new NUIvmoc() { // from class: bcbyb2.U080F
            @Override // bcbyb2.NUIvmoc
            public final Object eszJ2B0a(Cursor cursor) {
                return MoZI6DVe.rjljd6i(cursor.getString(0), cursor.getInt(1));
            }
        });
        return moZI6DVe == null ? MoZI6DVe.eLbhX59K : moZI6DVe;
    }

    public final long u4hrVG5i(String str) {
        f5zilcb.VVpVRy.dUI84(str);
        q1ORKN();
        rtsRj();
        return gA0EO("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
    }

    public final void wZvYQ(String str, List list) {
        boolean z10;
        boolean z11;
        f5zilcb.VVpVRy.uTIfLNK0(list);
        for (int i10 = 0; i10 < list.size(); i10++) {
            com.google.android.gms.internal.measurement.JmDWKvbs.MY3jR mY3jRN84TFkA9 = (com.google.android.gms.internal.measurement.JmDWKvbs.MY3jR) ((com.google.android.gms.internal.measurement.JmDWKvbs) list.get(i10)).bsO5Vo();
            if (mY3jRN84TFkA9.rtsRj() != 0) {
                for (int i11 = 0; i11 < mY3jRN84TFkA9.rtsRj(); i11++) {
                    com.google.android.gms.internal.measurement.XHtY1tQ.MY3jR mY3jR = (com.google.android.gms.internal.measurement.XHtY1tQ.MY3jR) mY3jRN84TFkA9.bsO5Vo(i11).bsO5Vo();
                    com.google.android.gms.internal.measurement.XHtY1tQ.MY3jR mY3jR2 = (com.google.android.gms.internal.measurement.XHtY1tQ.MY3jR) ((com.google.android.gms.internal.measurement.XxnYoM8.AAnYcst) mY3jR.clone());
                    String strAXYSYCVY = GYgUjW6.aXYSYCVY(mY3jR.sMxPLer());
                    if (strAXYSYCVY != null) {
                        mY3jR2.n84TFkA9(strAXYSYCVY);
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    for (int i12 = 0; i12 < mY3jR.rtsRj(); i12++) {
                        com.google.android.gms.internal.measurement.ZwLPSrZ zwLPSrZBsO5Vo = mY3jR.bsO5Vo(i12);
                        String strEszJ2B0a = L6ItbIS.eszJ2B0a(zwLPSrZBsO5Vo.d3penA());
                        if (strEszJ2B0a != null) {
                            mY3jR2.oyaOvpOs(i12, (com.google.android.gms.internal.measurement.ZwLPSrZ) ((com.google.android.gms.internal.measurement.XxnYoM8) ((com.google.android.gms.internal.measurement.ZwLPSrZ.MY3jR) zwLPSrZBsO5Vo.bsO5Vo()).rtsRj(strEszJ2B0a).uYRSwDm()));
                            z11 = true;
                        }
                    }
                    if (z11) {
                        com.google.android.gms.internal.measurement.JmDWKvbs.MY3jR mY3jROyaOvpOs = mY3jRN84TFkA9.oyaOvpOs(i11, mY3jR2);
                        list.set(i10, (com.google.android.gms.internal.measurement.JmDWKvbs) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jROyaOvpOs.uYRSwDm()));
                        mY3jRN84TFkA9 = mY3jROyaOvpOs;
                    }
                }
            }
            if (mY3jRN84TFkA9.sMxPLer() != 0) {
                for (int i13 = 0; i13 < mY3jRN84TFkA9.sMxPLer(); i13++) {
                    com.google.android.gms.internal.measurement.EmRtIy emRtIyC1pvtY = mY3jRN84TFkA9.c1pvtY(i13);
                    String strEszJ2B0a2 = EIrKRl7y.eszJ2B0a(emRtIyC1pvtY.ceTXybVl());
                    if (strEszJ2B0a2 != null) {
                        mY3jRN84TFkA9 = mY3jRN84TFkA9.n84TFkA9(i13, ((com.google.android.gms.internal.measurement.EmRtIy.MY3jR) emRtIyC1pvtY.bsO5Vo()).rtsRj(strEszJ2B0a2));
                        list.set(i10, (com.google.android.gms.internal.measurement.JmDWKvbs) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jRN84TFkA9.uYRSwDm()));
                    }
                }
            }
        }
        rtsRj();
        q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.uTIfLNK0(list);
        SQLiteDatabase sQLiteDatabaseMK94T = mK94T();
        sQLiteDatabaseMK94T.beginTransaction();
        try {
            rtsRj();
            q1ORKN();
            f5zilcb.VVpVRy.dUI84(str);
            SQLiteDatabase sQLiteDatabaseMK94T2 = mK94T();
            sQLiteDatabaseMK94T2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseMK94T2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                com.google.android.gms.internal.measurement.JmDWKvbs jmDWKvbs = (com.google.android.gms.internal.measurement.JmDWKvbs) it2.next();
                rtsRj();
                q1ORKN();
                f5zilcb.VVpVRy.dUI84(str);
                f5zilcb.VVpVRy.uTIfLNK0(jmDWKvbs);
                if (jmDWKvbs.ydGaB1bU()) {
                    int iZPJpxWz = jmDWKvbs.zPJpxWz();
                    Iterator it3 = jmDWKvbs.myMyVU().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (!((com.google.android.gms.internal.measurement.XHtY1tQ) it3.next()).rrOpSI()) {
                                dUI84().d3penA().eLbhX59K("Event filter with no ID. Audience definition ignored. appId, audienceId", O4dWSEah.oyaOvpOs(str), Integer.valueOf(iZPJpxWz));
                                break;
                            }
                        } else {
                            Iterator it4 = jmDWKvbs.sgXstV().iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    Iterator it5 = jmDWKvbs.myMyVU().iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            if (!zlPyDfl(str, iZPJpxWz, (com.google.android.gms.internal.measurement.XHtY1tQ) it5.next())) {
                                                z10 = false;
                                                break;
                                            }
                                        } else {
                                            z10 = true;
                                            break;
                                        }
                                    }
                                    if (z10) {
                                        Iterator it6 = jmDWKvbs.sgXstV().iterator();
                                        while (it6.hasNext()) {
                                            if (!oFBLnx7(str, iZPJpxWz, (com.google.android.gms.internal.measurement.EmRtIy) it6.next())) {
                                                z10 = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z10) {
                                        rtsRj();
                                        q1ORKN();
                                        f5zilcb.VVpVRy.dUI84(str);
                                        SQLiteDatabase sQLiteDatabaseMK94T3 = mK94T();
                                        sQLiteDatabaseMK94T3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iZPJpxWz)});
                                        sQLiteDatabaseMK94T3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iZPJpxWz)});
                                        break;
                                    }
                                    break;
                                }
                                if (!((com.google.android.gms.internal.measurement.EmRtIy) it4.next()).sgXstV()) {
                                    dUI84().d3penA().eLbhX59K("Property filter with no ID. Audience definition ignored. appId, audienceId", O4dWSEah.oyaOvpOs(str), Integer.valueOf(iZPJpxWz));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    dUI84().d3penA().aXYSYCVY("Audience with no ID. appId", O4dWSEah.oyaOvpOs(str));
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it7 = list.iterator();
            while (it7.hasNext()) {
                com.google.android.gms.internal.measurement.JmDWKvbs jmDWKvbs2 = (com.google.android.gms.internal.measurement.JmDWKvbs) it7.next();
                arrayList.add(jmDWKvbs2.ydGaB1bU() ? Integer.valueOf(jmDWKvbs2.zPJpxWz()) : null);
            }
            rE2D9ww(str, arrayList);
            sQLiteDatabaseMK94T.setTransactionSuccessful();
        } finally {
            sQLiteDatabaseMK94T.endTransaction();
        }
    }

    public final long wtGiK9b(com.google.android.gms.internal.measurement.MF0hzK mF0hzK) {
        q1ORKN();
        rtsRj();
        f5zilcb.VVpVRy.uTIfLNK0(mF0hzK);
        f5zilcb.VVpVRy.dUI84(mF0hzK.mnnFu());
        byte[] bArrRjljd6i = mF0hzK.rjljd6i();
        long jEImdmIyv = uTIfLNK0().eImdmIyv(bArrRjljd6i);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", mF0hzK.mnnFu());
        contentValues.put("metadata_fingerprint", Long.valueOf(jEImdmIyv));
        contentValues.put("metadata", bArrRjljd6i);
        try {
            mK94T().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return jEImdmIyv;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing raw event metadata. appId", O4dWSEah.oyaOvpOs(mF0hzK.mnnFu()), e10);
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:70:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0108 A[ADDED_TO_REGION] */
    public final void wzitIAJ8(String str) throws Throwable {
        boolean z10;
        AliKj1I aliKj1IGGesuy64;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        AliKj1I aliKj1IPfHToxF = pfHToxF(str, "_f");
        AliKj1I aliKj1IPfHToxF2 = pfHToxF(str, "_v");
        sxIF4R1("events", str);
        boolean z11 = false;
        Cursor cursorQuery = null;
        try {
            cursorQuery = mK94T().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                if (aliKj1IPfHToxF != null) {
                    bzHsCEa("events", aliKj1IPfHToxF);
                } else if (aliKj1IPfHToxF2 != null) {
                    bzHsCEa("events", aliKj1IPfHToxF2);
                }
                sxIF4R1("events_snapshot", str);
                return;
            }
            boolean z12 = false;
            z10 = false;
            do {
                try {
                    String string = cursorQuery.getString(0);
                    if (eLbhX59K().jAM6dcNA(Qq2TyU2J.fDw2PHn)) {
                        if (cursorQuery.getLong(1) >= 1) {
                            if ("_f".equals(string)) {
                                z12 = true;
                            } else if ("_v".equals(string)) {
                                z10 = true;
                            }
                        }
                    } else if ("_f".equals(string)) {
                        z12 = true;
                    } else if ("_v".equals(string)) {
                        z10 = true;
                    }
                    if (string != null && (aliKj1IGGesuy64 = gGesuy64("events_snapshot", str, string)) != null) {
                        bzHsCEa("events", aliKj1IGGesuy64);
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    z11 = z12;
                    try {
                        dUI84().gA0EO().eLbhX59K("Error querying snapshot. appId", O4dWSEah.oyaOvpOs(str), e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (!z11 && aliKj1IPfHToxF != null) {
                            bzHsCEa("events", aliKj1IPfHToxF);
                        } else if (!z10 && aliKj1IPfHToxF2 != null) {
                            bzHsCEa("events", aliKj1IPfHToxF2);
                        }
                        sxIF4R1("events_snapshot", str);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z11 && aliKj1IPfHToxF != null) {
                            bzHsCEa("events", aliKj1IPfHToxF);
                        } else if (!z10 && aliKj1IPfHToxF2 != null) {
                            bzHsCEa("events", aliKj1IPfHToxF2);
                        }
                        sxIF4R1("events_snapshot", str);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z11 = z12;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (z11) {
                        if (!z10) {
                            bzHsCEa("events", aliKj1IPfHToxF2);
                        }
                    } else if (!z10) {
                        bzHsCEa("events", aliKj1IPfHToxF2);
                    }
                    sxIF4R1("events_snapshot", str);
                    throw th;
                }
            } while (cursorQuery.moveToNext());
            cursorQuery.close();
            if (!z12 && aliKj1IPfHToxF != null) {
                bzHsCEa("events", aliKj1IPfHToxF);
            } else if (!z10 && aliKj1IPfHToxF2 != null) {
                bzHsCEa("events", aliKj1IPfHToxF2);
            }
            sxIF4R1("events_snapshot", str);
        } catch (SQLiteException e11) {
            e = e11;
            z10 = false;
        } catch (Throwable th4) {
            th = th4;
            z10 = false;
        }
    }

    public final void xAepMXB(String str, String str2) {
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.dUI84(str2);
        q1ORKN();
        rtsRj();
        try {
            mK94T().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            dUI84().gA0EO().zDWsfFRp("Error deleting user property. appId", O4dWSEah.oyaOvpOs(str), ivfTYNl().dUI84(str2), e10);
        }
    }

    public final boolean xtDvlagA() {
        return sgCXktTD("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    public final String ydGaB1bU(String str, String[] strArr, String str2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = mK94T().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return str2;
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e10) {
                dUI84().gA0EO().eLbhX59K("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th2;
    }

    public final void yeAakhkZ(String str) {
        q1ORKN();
        rtsRj();
        try {
            mK94T().execSQL("delete from default_event_params where app_id=?", new String[]{str});
        } catch (SQLiteException e10) {
            dUI84().gA0EO().aXYSYCVY("Error clearing default event params", e10);
        }
    }

    public final void yiLiUsMh(Long l10) {
        q1ORKN();
        rtsRj();
        f5zilcb.VVpVRy.uTIfLNK0(l10);
        if ((!Sl9a6Nc.eszJ2B0a() || eLbhX59K().jAM6dcNA(Qq2TyU2J.sgCXktTD)) && e13FQ6()) {
            if (sgCXktTD("SELECT COUNT(1) FROM upload_queue WHERE rowid = " + l10 + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                dUI84().d3penA().eszJ2B0a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                mK94T().execSQL("UPDATE upload_queue SET retry_count = retry_count + 1 WHERE rowid = " + l10 + " AND retry_count < 2147483647");
            } catch (SQLiteException e10) {
                dUI84().gA0EO().aXYSYCVY("Error incrementing retry count. error", e10);
            }
        }
    }

    public final Gyx10a z3luKc(long j10, String str, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        f5zilcb.VVpVRy.dUI84(str);
        q1ORKN();
        rtsRj();
        String[] strArr = {str};
        Gyx10a gyx10a = new Gyx10a();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseMK94T = mK94T();
                Cursor cursorQuery = sQLiteDatabaseMK94T.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    dUI84().d3penA().aXYSYCVY("Not updating daily counts, app is not known. appId", O4dWSEah.oyaOvpOs(str));
                    cursorQuery.close();
                    return gyx10a;
                }
                if (cursorQuery.getLong(0) == j10) {
                    gyx10a.aXYSYCVY = cursorQuery.getLong(1);
                    gyx10a.eszJ2B0a = cursorQuery.getLong(2);
                    gyx10a.eLbhX59K = cursorQuery.getLong(3);
                    gyx10a.zDWsfFRp = cursorQuery.getLong(4);
                    gyx10a.ivfTYNl = cursorQuery.getLong(5);
                    gyx10a.osx7Pl0E = cursorQuery.getLong(6);
                }
                if (z10) {
                    gyx10a.aXYSYCVY += j11;
                }
                if (z11) {
                    gyx10a.eszJ2B0a += j11;
                }
                if (z12) {
                    gyx10a.eLbhX59K += j11;
                }
                if (z13) {
                    gyx10a.zDWsfFRp += j11;
                }
                if (z14) {
                    gyx10a.ivfTYNl += j11;
                }
                if (z15) {
                    gyx10a.osx7Pl0E += j11;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j10));
                contentValues.put("daily_public_events_count", Long.valueOf(gyx10a.eszJ2B0a));
                contentValues.put("daily_events_count", Long.valueOf(gyx10a.aXYSYCVY));
                contentValues.put("daily_conversions_count", Long.valueOf(gyx10a.eLbhX59K));
                contentValues.put("daily_error_events_count", Long.valueOf(gyx10a.zDWsfFRp));
                contentValues.put("daily_realtime_events_count", Long.valueOf(gyx10a.ivfTYNl));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(gyx10a.osx7Pl0E));
                sQLiteDatabaseMK94T.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return gyx10a;
            } catch (SQLiteException e10) {
                dUI84().gA0EO().eLbhX59K("Error updating daily counts. appId", O4dWSEah.oyaOvpOs(str), e10);
                if (0 != 0) {
                    cursor.close();
                }
                return gyx10a;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    public final boolean zlPyDfl(String str, int i10, com.google.android.gms.internal.measurement.XHtY1tQ xHtY1tQ) {
        rtsRj();
        q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.uTIfLNK0(xHtY1tQ);
        if (xHtY1tQ.myMyVU().isEmpty()) {
            dUI84().d3penA().zDWsfFRp("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", O4dWSEah.oyaOvpOs(str), Integer.valueOf(i10), String.valueOf(xHtY1tQ.rrOpSI() ? Integer.valueOf(xHtY1tQ.z3luKc()) : null));
            return false;
        }
        byte[] bArrRjljd6i = xHtY1tQ.rjljd6i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i10));
        contentValues.put("filter_id", xHtY1tQ.rrOpSI() ? Integer.valueOf(xHtY1tQ.z3luKc()) : null);
        contentValues.put(p497q7.SFMiYa.KEY_EVENT_NAME, xHtY1tQ.myMyVU());
        contentValues.put("session_scoped", xHtY1tQ.hOK23P5() ? Boolean.valueOf(xHtY1tQ.sVizei()) : null);
        contentValues.put("data", bArrRjljd6i);
        try {
            if (mK94T().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            dUI84().gA0EO().aXYSYCVY("Failed to insert event filter (got -1). appId", O4dWSEah.oyaOvpOs(str));
            return true;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing event filter. appId", O4dWSEah.oyaOvpOs(str), e10);
            return false;
        }
    }

    public final boolean dhljW(PIpdEzP pIpdEzP) {
        f5zilcb.VVpVRy.uTIfLNK0(pIpdEzP);
        q1ORKN();
        rtsRj();
        if (cSo0B(pIpdEzP.eszJ2B0a, pIpdEzP.eLbhX59K) == null) {
            if (UmEcNy.o2Yc6s8(pIpdEzP.eLbhX59K)) {
                if (sgCXktTD("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{pIpdEzP.eszJ2B0a}) >= eLbhX59K().yxejkub(pIpdEzP.eszJ2B0a, Qq2TyU2J.d3penA, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(pIpdEzP.eLbhX59K) && sgCXktTD("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{pIpdEzP.eszJ2B0a, pIpdEzP.aXYSYCVY}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", pIpdEzP.eszJ2B0a);
        contentValues.put("origin", pIpdEzP.aXYSYCVY);
        contentValues.put("name", pIpdEzP.eLbhX59K);
        contentValues.put("set_timestamp", Long.valueOf(pIpdEzP.zDWsfFRp));
        m7KrVcu(contentValues, "value", pIpdEzP.ivfTYNl);
        try {
            if (mK94T().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                dUI84().gA0EO().aXYSYCVY(pdEt.JMLdbd, O4dWSEah.oyaOvpOs(pIpdEzP.eszJ2B0a));
                return true;
            }
            return true;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing user property. appId", O4dWSEah.oyaOvpOs(pIpdEzP.eszJ2B0a), e10);
            return true;
        }
    }

    public final boolean htsFy(IMpOqqn iMpOqqn, long j10, boolean z10) {
        q1ORKN();
        rtsRj();
        f5zilcb.VVpVRy.uTIfLNK0(iMpOqqn);
        f5zilcb.VVpVRy.dUI84(iMpOqqn.eszJ2B0a);
        byte[] bArrRjljd6i = uTIfLNK0().wtGiK9b(iMpOqqn).rjljd6i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", iMpOqqn.eszJ2B0a);
        contentValues.put("name", iMpOqqn.aXYSYCVY);
        contentValues.put("timestamp", Long.valueOf(iMpOqqn.zDWsfFRp));
        contentValues.put("metadata_fingerprint", Long.valueOf(j10));
        contentValues.put("data", bArrRjljd6i);
        contentValues.put("realtime", Integer.valueOf(z10 ? 1 : 0));
        try {
            if (mK94T().insert(SMGb.uqSNGJDRWEnmfE, null, contentValues) == -1) {
                dUI84().gA0EO().aXYSYCVY("Failed to insert raw event (got -1). appId", O4dWSEah.oyaOvpOs(iMpOqqn.eszJ2B0a));
                return false;
            }
            return true;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing raw event. appId", O4dWSEah.oyaOvpOs(iMpOqqn.eszJ2B0a), e10);
            return false;
        }
    }

    public final boolean supclA(String str, com.google.android.gms.internal.measurement.WNxFDvX wNxFDvX, String str2, Map map, HIlq5 hIlq5) {
        q1ORKN();
        rtsRj();
        f5zilcb.VVpVRy.uTIfLNK0(wNxFDvX);
        f5zilcb.VVpVRy.dUI84(str);
        if (Sl9a6Nc.eszJ2B0a() && !eLbhX59K().jAM6dcNA(Qq2TyU2J.sgCXktTD)) {
            return false;
        }
        q1ORKN();
        rtsRj();
        if (e13FQ6()) {
            long jEszJ2B0a = rJCQt16().osx7Pl0E.eszJ2B0a();
            long jEszJ2B0a2 = zzb().eszJ2B0a();
            if (Math.abs(jEszJ2B0a2 - jEszJ2B0a) > GU39Hcg.rrOpSI()) {
                rJCQt16().osx7Pl0E.aXYSYCVY(jEszJ2B0a2);
                q1ORKN();
                rtsRj();
                if (e13FQ6()) {
                    SQLiteDatabase sQLiteDatabaseMK94T = mK94T();
                    zzb().currentTimeMillis();
                    HIlq5 hIlq6 = HIlq5.GOOGLE_SIGNAL;
                    hIlq6.zza();
                    GU39Hcg.fIz14cTt();
                    hIlq6.zza();
                    GU39Hcg.m7KrVcu();
                    int iDelete = sQLiteDatabaseMK94T.delete("upload_queue", "ABS(creation_timestamp - ?) > CAST(? as integer)", new String[0]);
                    if (iDelete > 0) {
                        dUI84().ceTXybVl().aXYSYCVY("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(((String) entry.getKey()) + p497q7.SFMiYa.EQUAL_TO + ((String) entry.getValue()));
        }
        byte[] bArrRjljd6i = wNxFDvX.rjljd6i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", bArrRjljd6i);
        contentValues.put(dmEsJK.YfwQ, str2);
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        if (size > 0) {
            sb2.append((CharSequence) arrayList.get(0));
            int i10 = 1;
            while (i10 < size) {
                sb2.append((CharSequence) "\r\n");
                Object obj = arrayList.get(i10);
                i10++;
                sb2.append((CharSequence) obj);
            }
        }
        contentValues.put("upload_headers", sb2.toString());
        contentValues.put("upload_type", Integer.valueOf(hIlq5.zza()));
        contentValues.put("creation_timestamp", Long.valueOf(zzb().currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        try {
            if (mK94T().insert("upload_queue", null, contentValues) != -1) {
                return true;
            }
            dUI84().gA0EO().aXYSYCVY("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
            return false;
        } catch (SQLiteException e10) {
            dUI84().gA0EO().eLbhX59K("Error storing MeasurementBatch to upload_queue. appId", str, e10);
            return false;
        }
    }
}
