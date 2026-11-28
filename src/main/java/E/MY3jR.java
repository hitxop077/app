package E;

import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class MY3jR {
    public final File eszJ2B0a;

    public MY3jR(C.W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = w7Cnq5.dUI84("com.crashlytics.settings.json");
    }

    public JSONObject aXYSYCVY() throws Throwable {
        Throwable th2;
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Checking for cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileEszJ2B0a = eszJ2B0a();
                if (fileEszJ2B0a.exists()) {
                    fileInputStream = new FileInputStream(fileEszJ2B0a);
                    try {
                        jSONObject = new JSONObject(p669w.HicDZW.eTQUrp(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e10) {
                        e = e10;
                        p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Failed to fetch cached settings", e);
                        p669w.HicDZW.osx7Pl0E(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    p579t.W7Cnq5.osx7Pl0E().rjljd6i("Settings file does not exist.");
                    jSONObject = null;
                }
                p669w.HicDZW.osx7Pl0E(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Exception e11) {
                e = e11;
                fileInputStream = null;
            } catch (Throwable th3) {
                th2 = th3;
                p669w.HicDZW.osx7Pl0E(null, "Error while closing settings cache file.");
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
            p669w.HicDZW.osx7Pl0E(null, "Error while closing settings cache file.");
            throw th2;
        }
    }

    public final File eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public void eLbhX59K(long j10, JSONObject jSONObject) throws Throwable {
        p579t.W7Cnq5.osx7Pl0E().rjljd6i("Writing settings to cache file...");
        if (jSONObject == null) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            try {
                jSONObject.put("expires_at", j10);
                FileWriter fileWriter2 = new FileWriter(eszJ2B0a());
                try {
                    fileWriter2.write(jSONObject.toString());
                    fileWriter2.flush();
                    p669w.HicDZW.osx7Pl0E(fileWriter2, "Failed to close settings writer.");
                } catch (Exception e10) {
                    e = e10;
                    fileWriter = fileWriter2;
                    p579t.W7Cnq5.osx7Pl0E().ivfTYNl(tqdchUKWAvwgVj.TYORNVWgYv, e);
                    p669w.HicDZW.osx7Pl0E(fileWriter, "Failed to close settings writer.");
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter = fileWriter2;
                    p669w.HicDZW.osx7Pl0E(fileWriter, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
