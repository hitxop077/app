package hby71;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final boolean aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VI3TfJlk aXYSYCVY() {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(O5Z56VT6.q1ORKN());
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (defaultSharedPreferences.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage")) {
                return new VI3TfJlk(defaultSharedPreferences.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), defaultSharedPreferences.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false), defaultConstructorMarker);
            }
            return null;
        }

        public final void eszJ2B0a() {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(O5Z56VT6.q1ORKN()).edit();
            editorEdit.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
            editorEdit.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
            editorEdit.apply();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ VI3TfJlk(String str, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10);
    }

    public final void eszJ2B0a() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(O5Z56VT6.q1ORKN()).edit();
        editorEdit.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", this.eszJ2B0a);
        editorEdit.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", this.aXYSYCVY);
        editorEdit.apply();
    }

    public String toString() {
        String str = this.aXYSYCVY ? "Applink" : "Unclassified";
        if (this.eszJ2B0a == null) {
            return str;
        }
        return str + '(' + ((Object) this.eszJ2B0a) + ')';
    }

    public VI3TfJlk(String str, boolean z10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = z10;
    }
}
