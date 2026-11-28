package fe6rs;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class EY5bX {
    public final Context eszJ2B0a;

    public EY5bX(Context context) {
        this.eszJ2B0a = context;
    }

    public final void aXYSYCVY() {
        synchronized (EY5bX.class) {
            ivfTYNl().edit().putStringSet("modules_to_uninstall_if_emulated", new HashSet()).apply();
        }
    }

    public final void eLbhX59K(Collection collection) {
        synchronized (EY5bX.class) {
            HashSet hashSet = new HashSet(eszJ2B0a());
            Iterator it2 = collection.iterator();
            boolean zAdd = false;
            while (it2.hasNext()) {
                zAdd |= hashSet.add((String) it2.next());
            }
            if (zAdd) {
                try {
                    ivfTYNl().edit().putStringSet("modules_to_uninstall_if_emulated", hashSet).apply();
                } catch (Exception unused) {
                }
            }
        }
    }

    public final Set eszJ2B0a() {
        Set<String> hashSet;
        synchronized (EY5bX.class) {
            try {
                hashSet = ivfTYNl().getStringSet("modules_to_uninstall_if_emulated", new HashSet());
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                }
            } catch (Exception unused) {
                hashSet = new HashSet<>();
            }
        }
        return hashSet;
    }

    public final SharedPreferences ivfTYNl() {
        return this.eszJ2B0a.getSharedPreferences("playcore_split_install_internal", 0);
    }

    public final void zDWsfFRp(Collection collection) {
        synchronized (EY5bX.class) {
            Set<String> setEszJ2B0a = eszJ2B0a();
            HashSet hashSet = new HashSet();
            boolean z10 = false;
            for (String str : setEszJ2B0a) {
                if (collection.contains(str)) {
                    z10 = true;
                } else {
                    hashSet.add(str);
                }
            }
            if (z10) {
                try {
                    ivfTYNl().edit().putStringSet("modules_to_uninstall_if_emulated", hashSet).apply();
                } catch (Exception unused) {
                }
            }
        }
    }
}
