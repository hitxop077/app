package vdo29;

import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements Runnable {
    public static final zcvq5i.MY3jR gmzPK = new zcvq5i.MY3jR("RevokeAccessOperation", new String[0]);
    public final String njNibPNp;
    public final jcwfs78.AXWzg4r vo5p9AUA = new jcwfs78.AXWzg4r(null);

    public N1vNRFSd(String str) {
        this.njNibPNp = f5zilcb.VVpVRy.dUI84(str);
    }

    public static com.google.android.gms.common.api.W7Cnq5 eszJ2B0a(String str) {
        if (str == null) {
            return com.google.android.gms.common.api.GU39Hcg.eszJ2B0a(new Status(4), null);
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd(str);
        new Thread(n1vNRFSd).start();
        return n1vNRFSd.vo5p9AUA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Status status = Status.pz7TsV;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.njNibPNp).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.fdmP9GD;
            } else {
                gmzPK.aXYSYCVY("Unable to revoke access!", new Object[0]);
            }
            gmzPK.eszJ2B0a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e10) {
            gmzPK.aXYSYCVY("IOException when revoking access: ".concat(String.valueOf(e10.toString())), new Object[0]);
        } catch (Exception e11) {
            gmzPK.aXYSYCVY("Exception when revoking access: ".concat(String.valueOf(e11.toString())), new Object[0]);
        }
        this.vo5p9AUA.qLLw0g(status);
    }
}
