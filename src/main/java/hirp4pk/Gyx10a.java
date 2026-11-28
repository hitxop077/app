package hirp4pk;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Gyx10a implements y2bg43qq.VVpVRy {
    public final Context eszJ2B0a;

    public Gyx10a(Context context) {
        this.eszJ2B0a = context.getApplicationContext();
    }

    @Override // y2bg43qq.VVpVRy
    public void aXYSYCVY(y2bg43qq.JQAVH jqavh) {
        SharedPreferences sharedPreferencesEszJ2B0a = Bv3FS.eszJ2B0a(this.eszJ2B0a);
        if (jqavh == null) {
            sharedPreferencesEszJ2B0a.edit().remove("SharedPreferencesTokenStore.TOKEN").apply();
        } else {
            sharedPreferencesEszJ2B0a.edit().putString("SharedPreferencesTokenStore.TOKEN", Base64.encodeToString(jqavh.zDWsfFRp(), 3)).apply();
        }
    }

    @Override // y2bg43qq.VVpVRy
    public y2bg43qq.JQAVH eszJ2B0a() {
        String string = Bv3FS.eszJ2B0a(this.eszJ2B0a).getString("SharedPreferencesTokenStore.TOKEN", null);
        if (string == null) {
            return null;
        }
        return y2bg43qq.JQAVH.aXYSYCVY(Base64.decode(string, 3));
    }
}
