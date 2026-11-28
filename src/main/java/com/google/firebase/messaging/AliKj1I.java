package com.google.firebase.messaging;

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
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AliKj1I {
    public final Qq2TyU2J aXYSYCVY;
    public final ap6shhu.MY3jR eLbhX59K;
    public final p183g.W7Cnq5 eszJ2B0a;
    public final Q.AAnYcst ivfTYNl;
    public final R.GU39Hcg osx7Pl0E;
    public final Q.AAnYcst zDWsfFRp;

    public AliKj1I(p183g.W7Cnq5 w7Cnq5, Qq2TyU2J qq2TyU2J, Q.AAnYcst aAnYcst, Q.AAnYcst aAnYcst2, R.GU39Hcg gU39Hcg) {
        this(w7Cnq5, qq2TyU2J, new ap6shhu.MY3jR(w7Cnq5.q1ORKN()), aAnYcst, aAnYcst2, gU39Hcg);
    }

    public static String aXYSYCVY(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    public static /* synthetic */ String eszJ2B0a(AliKj1I aliKj1I, Task task) {
        aliKj1I.getClass();
        return aliKj1I.dUI84((Bundle) task.yxejkub(IOException.class));
    }

    public static boolean oZ7qYn(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    public final String dUI84(Bundle bundle) throws IOException {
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
        bundle.toString();
        new Throwable();
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    public final Task eLbhX59K(Task task) {
        return task.qLLw0g(new x5f8mmu.VVpVRy(), new a4dh7ol.RFQ3AA8() { // from class: com.google.firebase.messaging.PGzD6265
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task2) {
                return AliKj1I.eszJ2B0a(this.eszJ2B0a, task2);
            }
        });
    }

    public Task ivfTYNl() {
        return this.eLbhX59K.eszJ2B0a();
    }

    public Task osx7Pl0E() {
        return eLbhX59K(qLLw0g(Qq2TyU2J.eLbhX59K(this.eszJ2B0a), ku.XbU7b.ANY_MARKER, new Bundle()));
    }

    public Task q1ORKN(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return eLbhX59K(qLLw0g(str, "/topics/" + str2, bundle));
    }

    public final Task qLLw0g(String str, String str2, Bundle bundle) {
        try {
            rjljd6i(str, str2, bundle);
            return this.eLbhX59K.eLbhX59K(bundle);
        } catch (InterruptedException | ExecutionException e10) {
            return a4dh7ol.Lx1jI.ivfTYNl(e10);
        }
    }

    public final void rjljd6i(String str, String str2, Bundle bundle) {
        N.JQAVH.MY3jR mY3jREszJ2B0a;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.eszJ2B0a.rJCQt16().eLbhX59K());
        bundle.putString("gmsv", Integer.toString(this.aXYSYCVY.zDWsfFRp()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.aXYSYCVY.eszJ2B0a());
        bundle.putString("app_ver_name", this.aXYSYCVY.aXYSYCVY());
        bundle.putString("firebase-app-name-hash", zDWsfFRp());
        try {
            String strAXYSYCVY = ((R.VVpVRy) a4dh7ol.Lx1jI.eszJ2B0a(this.osx7Pl0E.eszJ2B0a(false))).aXYSYCVY();
            if (!TextUtils.isEmpty(strAXYSYCVY)) {
                bundle.putString("Goog-Firebase-Installations-Auth", strAXYSYCVY);
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
        bundle.putString(AppsFlyerProperties.APP_ID, (String) a4dh7ol.Lx1jI.eszJ2B0a(this.osx7Pl0E.getId()));
        bundle.putString("cliv", "fcm-24.0.1");
        N.JQAVH jqavh = (N.JQAVH) this.ivfTYNl.get();
        p338l0.HicDZW hicDZW = (p338l0.HicDZW) this.zDWsfFRp.get();
        if (jqavh == null || hicDZW == null || (mY3jREszJ2B0a = jqavh.eszJ2B0a("fire-iid")) == N.JQAVH.MY3jR.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(mY3jREszJ2B0a.getCode()));
        bundle.putString("Firebase-Client", hicDZW.getUserAgent());
    }

    public Task uTIfLNK0(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString(SFConstants.DELETE_ITEM, "1");
        return eLbhX59K(qLLw0g(str, "/topics/" + str2, bundle));
    }

    public final String zDWsfFRp() {
        try {
            return aXYSYCVY(MessageDigest.getInstance("SHA-1").digest(this.eszJ2B0a.mTWLV().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    public Task zPJpxWz(boolean z10) {
        return this.eLbhX59K.zDWsfFRp(z10);
    }

    public AliKj1I(p183g.W7Cnq5 w7Cnq5, Qq2TyU2J qq2TyU2J, ap6shhu.MY3jR mY3jR, Q.AAnYcst aAnYcst, Q.AAnYcst aAnYcst2, R.GU39Hcg gU39Hcg) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = qq2TyU2J;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = aAnYcst2;
        this.osx7Pl0E = gU39Hcg;
    }
}
