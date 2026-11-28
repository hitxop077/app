package S;

import Tm.Ulw.WLAGPlVMjw;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import p183g.W7Cnq5;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class RFQ3AA8 {
    public final W7Cnq5 aXYSYCVY;
    public File eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public enum MY3jR {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public RFQ3AA8(W7Cnq5 w7Cnq5) {
        this.aXYSYCVY = w7Cnq5;
    }

    public LNd998w aXYSYCVY(LNd998w lNd998w) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", lNd998w.zDWsfFRp());
            jSONObject.put("Status", lNd998w.dUI84().ordinal());
            jSONObject.put("AuthToken", lNd998w.aXYSYCVY());
            jSONObject.put("RefreshToken", lNd998w.osx7Pl0E());
            jSONObject.put("TokenCreationEpochInSecs", lNd998w.oZ7qYn());
            jSONObject.put("ExpiresInSecs", lNd998w.eLbhX59K());
            jSONObject.put("FisError", lNd998w.ivfTYNl());
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", this.aXYSYCVY.q1ORKN().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!fileCreateTempFile.renameTo(eszJ2B0a())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
        return lNd998w;
    }

    public final JSONObject eLbhX59K() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE];
        try {
            FileInputStream fileInputStream = new FileInputStream(eszJ2B0a());
            while (true) {
                try {
                    int i10 = fileInputStream.read(bArr, 0, SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (i10 < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    public final File eszJ2B0a() {
        if (this.eszJ2B0a == null) {
            synchronized (this) {
                try {
                    if (this.eszJ2B0a == null) {
                        this.eszJ2B0a = new File(this.aXYSYCVY.q1ORKN().getFilesDir(), "PersistedInstallation." + this.aXYSYCVY.jAM6dcNA() + ".json");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.eszJ2B0a;
    }

    public LNd998w zDWsfFRp() {
        JSONObject jSONObjectELbhX59K = eLbhX59K();
        String strOptString = jSONObjectELbhX59K.optString("Fid", null);
        int iOptInt = jSONObjectELbhX59K.optInt("Status", MY3jR.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONObjectELbhX59K.optString("AuthToken", null);
        String strOptString3 = jSONObjectELbhX59K.optString("RefreshToken", null);
        long jOptLong = jSONObjectELbhX59K.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObjectELbhX59K.optLong(WLAGPlVMjw.RNiTnBZBjhftPH, 0L);
        return LNd998w.eszJ2B0a().zDWsfFRp(strOptString).dUI84(MY3jR.values()[iOptInt]).aXYSYCVY(strOptString2).osx7Pl0E(strOptString3).oZ7qYn(jOptLong).eLbhX59K(jOptLong2).ivfTYNl(jSONObjectELbhX59K.optString("FisError", null)).eszJ2B0a();
    }
}
