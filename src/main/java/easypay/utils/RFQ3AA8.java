package easypay.utils;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RFQ3AA8 implements SharedPreferences {
    public Context aXYSYCVY;
    public SharedPreferences eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements SharedPreferences.Editor {
        public SharedPreferences.Editor eszJ2B0a;

        public MY3jR() {
            this.eszJ2B0a = RFQ3AA8.this.eszJ2B0a.edit();
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public MY3jR remove(String str) {
            this.eszJ2B0a.remove(str);
            this.eszJ2B0a.apply();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.eszJ2B0a.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.eszJ2B0a.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public MY3jR putBoolean(String str, boolean z10) {
            this.eszJ2B0a.putBoolean(str, z10);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public MY3jR putFloat(String str, float f10) {
            this.eszJ2B0a.putFloat(str, f10);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public MY3jR clear() {
            this.eszJ2B0a.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public MY3jR putLong(String str, long j10) {
            this.eszJ2B0a.putLong(str, j10);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public MY3jR putString(String str, String str2) {
            this.eszJ2B0a.putString(str, str2);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set set) {
            return null;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public MY3jR putInt(String str, int i10) {
            this.eszJ2B0a.putInt(str, i10);
            return this;
        }
    }

    public RFQ3AA8(Context context, String str) {
        if (context != null) {
            this.aXYSYCVY = context;
            try {
                this.eszJ2B0a = vlyoa43.MY3jR.eszJ2B0a(str, vlyoa43.AAnYcst.eLbhX59K(vlyoa43.AAnYcst.eszJ2B0a), context, vlyoa43.MY3jR.LNd998w.AES256_SIV, vlyoa43.MY3jR.N1vNRFSd.AES256_GCM);
            } catch (IOException | GeneralSecurityException e10) {
                AssistLogs.printError("EncryptedSharedPreferences init failed", RFQ3AA8.class.getSimpleName(), e10);
            }
        }
    }

    @Override // android.content.SharedPreferences
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR edit() {
        return new MY3jR();
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return this.eszJ2B0a.contains(str);
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z10) {
        SharedPreferences sharedPreferences = this.eszJ2B0a;
        return sharedPreferences != null ? sharedPreferences.getBoolean(str, z10) : z10;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f10) {
        SharedPreferences sharedPreferences = this.eszJ2B0a;
        return sharedPreferences != null ? sharedPreferences.getFloat(str, f10) : f10;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i10) {
        SharedPreferences sharedPreferences = this.eszJ2B0a;
        return sharedPreferences != null ? sharedPreferences.getInt(str, i10) : i10;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j10) {
        SharedPreferences sharedPreferences = this.eszJ2B0a;
        return sharedPreferences != null ? sharedPreferences.getLong(str, j10) : j10;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        SharedPreferences sharedPreferences = this.eszJ2B0a;
        return sharedPreferences != null ? sharedPreferences.getString(str, str2) : str2;
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        return this.eszJ2B0a.getStringSet(str, set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.eszJ2B0a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.eszJ2B0a.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
