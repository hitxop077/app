package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FjjWA4N implements SharedPreferences.Editor {
    public Set aXYSYCVY;
    public Map eLbhX59K;
    public boolean eszJ2B0a;
    public final /* synthetic */ Ctz0A zDWsfFRp;

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.eszJ2B0a = true;
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        if (this.eszJ2B0a) {
            this.zDWsfFRp.eszJ2B0a.clear();
        }
        this.zDWsfFRp.eszJ2B0a.keySet().removeAll(this.aXYSYCVY);
        for (Map.Entry entry : this.eLbhX59K.entrySet()) {
            this.zDWsfFRp.eszJ2B0a.put((String) entry.getKey(), entry.getValue());
        }
        for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : this.zDWsfFRp.aXYSYCVY) {
            com.google.common.collect.Acgsei acgseiAXYSYCVY = com.google.common.collect.NrgHOGN.qLLw0g(this.aXYSYCVY, this.eLbhX59K.keySet()).iterator();
            while (acgseiAXYSYCVY.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.zDWsfFRp, (String) acgseiAXYSYCVY.next());
            }
        }
        return (!this.eszJ2B0a && this.aXYSYCVY.isEmpty() && this.eLbhX59K.isEmpty()) ? false : true;
    }

    public final void eszJ2B0a(String str, Object obj) {
        if (obj != null) {
            this.eLbhX59K.put(str, obj);
        } else {
            remove(str);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z10) {
        eszJ2B0a(str, Boolean.valueOf(z10));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f10) {
        eszJ2B0a(str, Float.valueOf(f10));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i10) {
        eszJ2B0a(str, Integer.valueOf(i10));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j10) {
        eszJ2B0a(str, Long.valueOf(j10));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        eszJ2B0a(str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        eszJ2B0a(str, set);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        this.aXYSYCVY.add(str);
        return this;
    }

    public FjjWA4N(Ctz0A ctz0A) {
        this.zDWsfFRp = ctz0A;
        this.eszJ2B0a = false;
        this.aXYSYCVY = new HashSet();
        this.eLbhX59K = new HashMap();
    }
}
