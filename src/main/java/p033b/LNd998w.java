package p033b;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import b9h6jsx2.Lx1jI;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import java.io.CharConversionException;
import java.io.FileNotFoundException;
import p122e.AXWzg4r;
import p122e.AliKj1I;
import p153f.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements Lx1jI {
    public final String aXYSYCVY;
    public final SharedPreferences eszJ2B0a;

    public LNd998w(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.aXYSYCVY = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.eszJ2B0a = PreferenceManager.getDefaultSharedPreferences(applicationContext);
        } else {
            this.eszJ2B0a = applicationContext.getSharedPreferences(str2, 0);
        }
    }

    public final byte[] aXYSYCVY() throws CharConversionException {
        try {
            String string = this.eszJ2B0a.getString(this.aXYSYCVY, null);
            if (string != null) {
                return U080F.eszJ2B0a(string);
            }
            throw new FileNotFoundException(String.format("can't read keyset; the pref value %s does not exist", this.aXYSYCVY));
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", this.aXYSYCVY));
        }
    }

    @Override // b9h6jsx2.Lx1jI
    public AXWzg4r eszJ2B0a() {
        return AXWzg4r.fIz14cTt(aXYSYCVY(), Gyx10a.aXYSYCVY());
    }

    @Override // b9h6jsx2.Lx1jI
    public AliKj1I read() {
        return AliKj1I.yiLiUsMh(aXYSYCVY(), Gyx10a.aXYSYCVY());
    }
}
