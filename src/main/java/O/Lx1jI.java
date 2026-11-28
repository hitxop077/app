package O;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.tasks.Task;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Lx1jI {
    public final SFMiYa aXYSYCVY;
    public final ap6shhu.MY3jR eLbhX59K;
    public final p183g.W7Cnq5 eszJ2B0a;
    public final Q.AAnYcst ivfTYNl;
    public final R.GU39Hcg osx7Pl0E;
    public final Q.AAnYcst zDWsfFRp;

    public Lx1jI(p183g.W7Cnq5 w7Cnq5, SFMiYa sFMiYa, ap6shhu.MY3jR mY3jR, Q.AAnYcst aAnYcst, Q.AAnYcst aAnYcst2, R.GU39Hcg gU39Hcg) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = sFMiYa;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = aAnYcst2;
        this.osx7Pl0E = gU39Hcg;
    }

    public static String eszJ2B0a(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    public static boolean osx7Pl0E(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    public final Task aXYSYCVY(Task task) {
        return task.qLLw0g(AAnYcst.eszJ2B0a(), new a4dh7ol.RFQ3AA8(this) { // from class: O.JQAVH
            public final Lx1jI eszJ2B0a;

            {
                this.eszJ2B0a = this;
            }

            @Override // a4dh7ol.RFQ3AA8
            public Object eszJ2B0a(Task task2) {
                return this.eszJ2B0a.dUI84(task2);
            }
        });
    }

    public final /* synthetic */ String dUI84(Task task) {
        return ivfTYNl((Bundle) task.yxejkub(IOException.class));
    }

    public final String eLbhX59K() {
        try {
            return eszJ2B0a(MessageDigest.getInstance("SHA-1").digest(this.eszJ2B0a.mTWLV().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    public final String ivfTYNl(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        new StringBuilder(String.valueOf(bundle).length() + 21);
        new Throwable();
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    public final Bundle oZ7qYn(String str, String str2, String str3, Bundle bundle) {
        N.JQAVH.MY3jR mY3jREszJ2B0a;
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString(AppsFlyerProperties.APP_ID, str);
        bundle.putString("gmp_app_id", this.eszJ2B0a.rJCQt16().eLbhX59K());
        bundle.putString("gmsv", Integer.toString(this.aXYSYCVY.zDWsfFRp()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.aXYSYCVY.eszJ2B0a());
        bundle.putString("app_ver_name", this.aXYSYCVY.aXYSYCVY());
        bundle.putString("firebase-app-name-hash", eLbhX59K());
        try {
            String strAXYSYCVY = ((R.VVpVRy) a4dh7ol.Lx1jI.eszJ2B0a(this.osx7Pl0E.eszJ2B0a(false))).aXYSYCVY();
            if (!TextUtils.isEmpty(strAXYSYCVY)) {
                bundle.putString("Goog-Firebase-Installations-Auth", strAXYSYCVY);
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
        bundle.putString("cliv", "fiid-21.1.0");
        N.JQAVH jqavh = (N.JQAVH) this.ivfTYNl.get();
        p338l0.HicDZW hicDZW = (p338l0.HicDZW) this.zDWsfFRp.get();
        if (jqavh != null && hicDZW != null && (mY3jREszJ2B0a = jqavh.eszJ2B0a("fire-iid")) != N.JQAVH.MY3jR.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(mY3jREszJ2B0a.getCode()));
            bundle.putString("Firebase-Client", hicDZW.getUserAgent());
        }
        return bundle;
    }

    public final Task rjljd6i(String str, String str2, String str3, Bundle bundle) {
        oZ7qYn(str, str2, str3, bundle);
        return this.eLbhX59K.eLbhX59K(bundle);
    }

    public Task zDWsfFRp(String str, String str2, String str3) {
        return aXYSYCVY(rjljd6i(str, str2, str3, new Bundle()));
    }

    public Lx1jI(p183g.W7Cnq5 w7Cnq5, SFMiYa sFMiYa, Q.AAnYcst aAnYcst, Q.AAnYcst aAnYcst2, R.GU39Hcg gU39Hcg) {
        this(w7Cnq5, sFMiYa, new ap6shhu.MY3jR(w7Cnq5.q1ORKN()), aAnYcst, aAnYcst2, gU39Hcg);
    }
}
