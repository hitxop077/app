package com.paytm.paicommon;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final p6.LNd998w.MY3jR eszJ2B0a;

    public MY3jR(p6.LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        this.eszJ2B0a = sdkType;
    }

    public final void aXYSYCVY(SharedPreferences oldSharedPref, C6.AAnYcst newSharedPref, String key, String prefix) {
        Intrinsics.checkNotNullParameter(oldSharedPref, "oldSharedPref");
        Intrinsics.checkNotNullParameter(newSharedPref, "newSharedPref");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (oldSharedPref.contains(eszJ2B0a(key, prefix))) {
            boolean z10 = oldSharedPref.getBoolean(eszJ2B0a(key, prefix), false);
            newSharedPref.eImdmIyv(key, z10, false);
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.eszJ2B0a).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.eszJ2B0a) + ")(SharedPref) migrating sharedPref to CJRSecurePref. prefix: " + prefix + " key: " + key + " oldValue: " + z10, new Object[0]);
            oldSharedPref.edit().remove(eszJ2B0a(key, prefix)).apply();
        }
    }

    public final void eLbhX59K(SharedPreferences oldSharedPref, C6.AAnYcst newSharedPref, String key, String prefix) {
        Intrinsics.checkNotNullParameter(oldSharedPref, "oldSharedPref");
        Intrinsics.checkNotNullParameter(newSharedPref, "newSharedPref");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (oldSharedPref.contains(eszJ2B0a(key, prefix))) {
            int i10 = oldSharedPref.getInt(eszJ2B0a(key, prefix), -1);
            newSharedPref.eTQUrp(key, i10, false);
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.eszJ2B0a).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.eszJ2B0a) + ")(SharedPref) migrating sharedPref to CJRSecurePref. prefix: " + prefix + " key: " + key + " oldValue: " + i10, new Object[0]);
            oldSharedPref.edit().remove(eszJ2B0a(key, prefix)).apply();
        }
    }

    public final String eszJ2B0a(String newKey, String prefix) {
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        String strSubstring = newKey.substring(prefix.length(), newKey.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void ivfTYNl(SharedPreferences oldSharedPref, C6.AAnYcst newSharedPref, String key, String prefix) {
        Intrinsics.checkNotNullParameter(oldSharedPref, "oldSharedPref");
        Intrinsics.checkNotNullParameter(newSharedPref, "newSharedPref");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (oldSharedPref.contains(eszJ2B0a(key, prefix))) {
            String string = oldSharedPref.getString(eszJ2B0a(key, prefix), null);
            newSharedPref.wtGiK9b(key, string, false);
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.eszJ2B0a).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.eszJ2B0a) + ")(SharedPref) migrating sharedPref to CJRSecurePref. prefix: " + prefix + " key: " + key + " oldValue: " + string, new Object[0]);
            oldSharedPref.edit().remove(eszJ2B0a(key, prefix)).apply();
        }
    }

    public final void zDWsfFRp(SharedPreferences oldSharedPref, C6.AAnYcst newSharedPref, String key, String prefix) {
        Intrinsics.checkNotNullParameter(oldSharedPref, "oldSharedPref");
        Intrinsics.checkNotNullParameter(newSharedPref, "newSharedPref");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (oldSharedPref.contains(eszJ2B0a(key, prefix))) {
            long j10 = oldSharedPref.getLong(eszJ2B0a(key, prefix), -1L);
            newSharedPref.nyeBEo(key, j10, false);
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.eszJ2B0a).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.eszJ2B0a) + ")(SharedPref) migrating sharedPref to CJRSecurePref. prefix: " + prefix + " key: " + key + " oldValue: " + j10, new Object[0]);
            oldSharedPref.edit().remove(eszJ2B0a(key, prefix)).apply();
        }
    }
}
