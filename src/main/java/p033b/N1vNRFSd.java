package p033b;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import b9h6jsx2.Bv3FS;
import java.io.IOException;
import p122e.AXWzg4r;
import p122e.AliKj1I;
import p153f.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements Bv3FS {
    public final String aXYSYCVY;
    public final SharedPreferences.Editor eszJ2B0a;

    public N1vNRFSd(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.aXYSYCVY = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.eszJ2B0a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.eszJ2B0a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // b9h6jsx2.Bv3FS
    public void aXYSYCVY(AliKj1I aliKj1I) throws IOException {
        if (!this.eszJ2B0a.putString(this.aXYSYCVY, U080F.aXYSYCVY(aliKj1I.osx7Pl0E())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // b9h6jsx2.Bv3FS
    public void eszJ2B0a(AXWzg4r aXWzg4r) throws IOException {
        if (!this.eszJ2B0a.putString(this.aXYSYCVY, U080F.aXYSYCVY(aXWzg4r.osx7Pl0E())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
