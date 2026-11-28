package N;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Gyx10a {
    public final SharedPreferences eszJ2B0a;

    public Gyx10a(Context context, String str) {
        this.eszJ2B0a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    public synchronized void aXYSYCVY() {
        try {
            SharedPreferences.Editor editorEdit = this.eszJ2B0a.edit();
            int i10 = 0;
            for (Map.Entry<String, ?> entry : this.eszJ2B0a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    String strZDWsfFRp = zDWsfFRp(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (set.contains(strZDWsfFRp)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(strZDWsfFRp);
                        i10++;
                        editorEdit.putStringSet(key, hashSet);
                    } else {
                        editorEdit.remove(key);
                    }
                }
            }
            if (i10 == 0) {
                editorEdit.remove("fire-count");
            } else {
                editorEdit.putLong("fire-count", i10);
            }
            editorEdit.commit();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void dUI84() {
        String strZDWsfFRp = zDWsfFRp(System.currentTimeMillis());
        this.eszJ2B0a.edit().putString("last-used-date", strZDWsfFRp).commit();
        oZ7qYn(strZDWsfFRp);
    }

    public synchronized List eLbhX59K() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.eszJ2B0a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(zDWsfFRp(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(NUIvmoc.eszJ2B0a(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            q1ORKN(System.currentTimeMillis());
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public final synchronized void eszJ2B0a() {
        try {
            long j10 = this.eszJ2B0a.getLong("fire-count", 0L);
            String key = "";
            String str = null;
            for (Map.Entry<String, ?> entry : this.eszJ2B0a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str2 : (Set) entry.getValue()) {
                        if (str == null || str.compareTo(str2) > 0) {
                            key = entry.getKey();
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet(this.eszJ2B0a.getStringSet(key, new HashSet()));
            hashSet.remove(str);
            this.eszJ2B0a.edit().putStringSet(key, hashSet).putLong("fire-count", j10 - 1).commit();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized String ivfTYNl(String str) {
        for (Map.Entry<String, ?> entry : this.eszJ2B0a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it2 = ((Set) entry.getValue()).iterator();
                while (it2.hasNext()) {
                    if (str.equals((String) it2.next())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    public final synchronized void oZ7qYn(String str) {
        try {
            String strIvfTYNl = ivfTYNl(str);
            if (strIvfTYNl == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.eszJ2B0a.getStringSet(strIvfTYNl, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.eszJ2B0a.edit().remove(strIvfTYNl).commit();
            } else {
                this.eszJ2B0a.edit().putStringSet(strIvfTYNl, hashSet).commit();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean osx7Pl0E(long j10, long j11) {
        return zDWsfFRp(j10).equals(zDWsfFRp(j11));
    }

    public synchronized void q1ORKN(long j10) {
        this.eszJ2B0a.edit().putLong("fire-global", j10).commit();
    }

    public synchronized void qLLw0g(long j10, String str) {
        String strZDWsfFRp = zDWsfFRp(j10);
        if (this.eszJ2B0a.getString("last-used-date", "").equals(strZDWsfFRp)) {
            String strIvfTYNl = ivfTYNl(strZDWsfFRp);
            if (strIvfTYNl == null) {
                return;
            }
            if (strIvfTYNl.equals(str)) {
                return;
            }
            uTIfLNK0(str, strZDWsfFRp);
            return;
        }
        long j11 = this.eszJ2B0a.getLong("fire-count", 0L);
        if (j11 + 1 == 30) {
            eszJ2B0a();
            j11 = this.eszJ2B0a.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.eszJ2B0a.getStringSet(str, new HashSet()));
        hashSet.add(strZDWsfFRp);
        this.eszJ2B0a.edit().putStringSet(str, hashSet).putLong("fire-count", j11 + 1).putString("last-used-date", strZDWsfFRp).commit();
    }

    public synchronized boolean rjljd6i(long j10) {
        return zPJpxWz("fire-global", j10);
    }

    public final synchronized void uTIfLNK0(String str, String str2) {
        oZ7qYn(str2);
        HashSet hashSet = new HashSet(this.eszJ2B0a.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.eszJ2B0a.edit().putStringSet(str, hashSet).commit();
    }

    public final synchronized String zDWsfFRp(long j10) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new Date(j10).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j10));
    }

    public synchronized boolean zPJpxWz(String str, long j10) {
        if (!this.eszJ2B0a.contains(str)) {
            this.eszJ2B0a.edit().putLong(str, j10).commit();
            return true;
        }
        if (osx7Pl0E(this.eszJ2B0a.getLong(str, -1L), j10)) {
            return false;
        }
        this.eszJ2B0a.edit().putLong(str, j10).commit();
        return true;
    }
}
