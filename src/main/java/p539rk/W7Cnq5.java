package p539rk;

import Mj.UpiLrnDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.Arrays;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.network.Bv3FS;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.O5Z56VT6;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.pluginupi.lite.XVd5q;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteResultReceiver;
import org.npci.upi.security.services.CLServices;
import org.npci.upi.security.services.ServiceConnectionStatusNotifier;
import p497q7.SFMiYa;
import p497q7.U080F;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 {
    public static String dUI84;
    public static W7Cnq5 ivfTYNl;
    public static byte[] osx7Pl0E;
    public Boolean aXYSYCVY = null;
    public final Application eLbhX59K;
    public CLServices eszJ2B0a;
    public Activity zDWsfFRp;
    public static final ExecutorService oZ7qYn = Executors.newCachedThreadPool();
    public static final Handler rjljd6i = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public class AAnYcst extends TimerTask {
        public final /* synthetic */ boolean[] njNibPNp;
        public final /* synthetic */ N1vNRFSd vo5p9AUA;

        public AAnYcst(boolean[] zArr, N1vNRFSd n1vNRFSd) {
            this.njNibPNp = zArr;
            this.vo5p9AUA = n1vNRFSd;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.njNibPNp[0] = false;
            this.vo5p9AUA.eszJ2B0a(false, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public interface LNd998w {
        void eszJ2B0a(boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public class MY3jR implements ServiceConnectionStatusNotifier {
        public final /* synthetic */ XbU7b eszJ2B0a;

        public MY3jR(XbU7b xbU7b) {
            this.eszJ2B0a = xbU7b;
        }

        @Override // org.npci.upi.security.services.ServiceConnectionStatusNotifier
        public void serviceConnected(CLServices cLServices) {
            W7Cnq5.this.eszJ2B0a = cLServices;
            W7Cnq5.dUI84 = cLServices.getClVersion();
            XbU7b xbU7b = this.eszJ2B0a;
            if (xbU7b != null) {
                xbU7b.onServiceConnected();
            }
            O0DWnU.eszJ2B0a("CL_LIB", "Service connected");
        }

        @Override // org.npci.upi.security.services.ServiceConnectionStatusNotifier
        public void serviceDisconnected() {
            W7Cnq5.this.eszJ2B0a = null;
            XbU7b xbU7b = this.eszJ2B0a;
            if (xbU7b != null) {
                xbU7b.onServiceDisconnected();
            }
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(W7Cnq5.this.eLbhX59K, "Service disconnected", "Mpin", "clservice");
            O0DWnU.eszJ2B0a(YiyAhAFssd.gVNcdq, "Service disconnected");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public interface N1vNRFSd {
        void eszJ2B0a(boolean z10, CLServices cLServices);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public class RFQ3AA8 implements XbU7b {
        public final /* synthetic */ boolean[] gmzPK;
        public final /* synthetic */ Timer njNibPNp;
        public final /* synthetic */ N1vNRFSd vo5p9AUA;

        public RFQ3AA8(Timer timer, N1vNRFSd n1vNRFSd, boolean[] zArr) {
            this.njNibPNp = timer;
            this.vo5p9AUA = n1vNRFSd;
            this.gmzPK = zArr;
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceConnected() {
            this.njNibPNp.cancel();
            N1vNRFSd n1vNRFSd = this.vo5p9AUA;
            if (n1vNRFSd == null || !this.gmzPK[0]) {
                return;
            }
            n1vNRFSd.eszJ2B0a(true, W7Cnq5.this.eszJ2B0a);
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceDisconnected() {
            this.njNibPNp.cancel();
            N1vNRFSd n1vNRFSd = this.vo5p9AUA;
            if (n1vNRFSd == null || !this.gmzPK[0]) {
                return;
            }
            n1vNRFSd.eszJ2B0a(false, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        void onServiceConnected();

        void onServiceDisconnected();
    }

    public W7Cnq5(Context context, XbU7b xbU7b) {
        if (context instanceof Application) {
            this.eLbhX59K = (Application) context;
        } else {
            this.eLbhX59K = (Application) context.getApplicationContext();
        }
        try {
            c1pvtY(xbU7b);
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "CL Service init failed " + e10.getLocalizedMessage(), "Mpin", "Creds");
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public static synchronized W7Cnq5 rJCQt16(Context context, XbU7b xbU7b) {
        try {
            if (ivfTYNl == null) {
                ivfTYNl = new W7Cnq5(context, xbU7b);
            } else if (xbU7b != null) {
                xbU7b.onServiceConnected();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return ivfTYNl;
    }

    public static String uTIfLNK0() {
        O0DWnU.eszJ2B0a("CL_LIB", "getCLVersion() result -> " + dUI84);
        return dUI84;
    }

    public final void aNB31q(String str, String str2, String str3) {
        try {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().f4bPf(this.eLbhX59K, "", "", XVd5q.eszJ2B0a.k1RnCK1W(), "getLiteIdentityCredential() : salt: " + str + ", trust: " + str2 + ", controlsJson: " + str3, null, null);
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("CL_LIB", "logLiteIdentityInputs :: Exception: " + e10.getMessage());
        }
    }

    public final void bsO5Vo(XbU7b xbU7b) {
        CLServices.initService(this.eLbhX59K, new MY3jR(xbU7b));
    }

    public final void c1pvtY(final XbU7b xbU7b) {
        final Handler handler = new Handler(Looper.getMainLooper());
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: rk.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.ceTXybVl(handler, xbU7b);
            }
        });
    }

    public final /* synthetic */ void ceTXybVl(Handler handler, final XbU7b xbU7b) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strIsDeviceSupported = CLServices.isDeviceSupported(this.eLbhX59K);
        ydGaB1bU(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), strIsDeviceSupported);
        O0DWnU.eszJ2B0a("CL_LIB", Thread.currentThread().getName() + " - isDeviceSupported -> " + strIsDeviceSupported);
        QLaNltKD.eLbhX59K(this.eLbhX59K.getApplicationContext(), QLaNltKD.eszJ2B0a.eszJ2B0a(), U080F.LAUNCH).wtGiK9b("clDeviceSupported", strIsDeviceSupported, false);
        handler.post(new Runnable() { // from class: rk.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.egsKh(xbU7b);
            }
        });
    }

    public final /* synthetic */ void d3penA(LNd998w lNd998w, String str, boolean z10, CLServices cLServices) {
        if (z10) {
            lNd998w.eszJ2B0a(nyeBEo(str));
        } else {
            lNd998w.eszJ2B0a(false);
        }
    }

    public final void eImdmIyv() {
        try {
            c1pvtY(null);
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "CL Exception " + e10.getMessage(), "Mpin", "clservice");
        }
    }

    public boolean eTQUrp() {
        return this.eszJ2B0a != null;
    }

    public final /* synthetic */ void egsKh(XbU7b xbU7b) {
        String str;
        try {
            bsO5Vo(xbU7b);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            if (!UpiGTMLoader.pv6OM().nDrscDv(this.eLbhX59K) || CLServices.getClServicesInstance() == null) {
                str = "skipped";
            } else {
                try {
                    CLServices.getClServicesInstance().unbindService();
                    str = "success";
                } catch (Exception e11) {
                    String str2 = "failed:" + e11.getLocalizedMessage();
                    ZKBAd.zDWsfFRp(e11);
                    str = str2;
                }
                if (xbU7b != null) {
                    xbU7b.onServiceDisconnected();
                }
            }
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "CL init failed, unbind:" + str + ", err:" + e10.getLocalizedMessage(), "Mpin", "clservice");
        }
    }

    public final /* synthetic */ void f4bPf(String str, LNd998w lNd998w) {
        lNd998w.eszJ2B0a(jdF33N(str));
    }

    public final Pair fIz14cTt(String str, String str2, String str3, String str4, String str5, byte[] bArr) {
        O0DWnU.eszJ2B0a("CL_LIB", "token " + str3);
        StringBuilder sb2 = new StringBuilder();
        O0DWnU.eszJ2B0a("CL_LIB", "token " + str3);
        String strEncodeToString = null;
        try {
            byte[] bArrZDWsfFRp = O5Z56VT6.zDWsfFRp(str + "|" + str2 + "|" + str4, str5);
            String string = Arrays.toString(bArrZDWsfFRp);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("sha256Bytes ");
            sb3.append(string);
            O0DWnU.eszJ2B0a("CL_LIB", sb3.toString());
            byte[] bArrAXYSYCVY = O5Z56VT6.aXYSYCVY(str3);
            O0DWnU.eszJ2B0a("CL_LIB", "hexByte " + Arrays.toString(bArrAXYSYCVY));
            byte[] bArrEszJ2B0a = O5Z56VT6.eszJ2B0a(bArrZDWsfFRp, bArrAXYSYCVY, bArr);
            O0DWnU.eszJ2B0a("CL_LIB", "hmacBytes " + Arrays.toString(bArrEszJ2B0a));
            strEncodeToString = Base64.encodeToString(bArrEszJ2B0a, 0);
            O0DWnU.eszJ2B0a("CL_LIB", "deCodedHmacBytesString " + Arrays.toString(Base64.decode(strEncodeToString, 0)));
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "HMAC Exception " + e10.getMessage(), "", "CL_Register_Failure");
            O0DWnU.eszJ2B0a("CL_LIB", "exception " + e10);
            ZKBAd.ivfTYNl(e10);
        }
        return new Pair(strEncodeToString, sb2.toString());
    }

    public boolean fk0tr(Context context) {
        boolean zEqualsIgnoreCase;
        String strIsDeviceSupported = CLServices.isDeviceSupported(this.eLbhX59K);
        try {
            zEqualsIgnoreCase = SDKConstants.FALSE.equalsIgnoreCase(new JSONObject(strIsDeviceSupported).optString("isDeviceRooted"));
        } catch (Exception unused) {
            zEqualsIgnoreCase = false;
        }
        O0DWnU.eszJ2B0a("CL_LIB", Thread.currentThread().getName() + " - isUpiLiteSupported -> " + strIsDeviceSupported);
        return zEqualsIgnoreCase;
    }

    public void gA0EO(final String str, final LNd998w lNd998w) {
        O0DWnU.eszJ2B0a("CL_LIB", "NpciServices -> isUpiLiteBindedAsync()");
        try {
            qLLw0g(new N1vNRFSd() { // from class: rk.LNd998w
                @Override // rk.W7Cnq5.N1vNRFSd
                public final void eszJ2B0a(boolean z10, CLServices cLServices) {
                    this.eszJ2B0a.myMyVU(lNd998w, str, z10, cLServices);
                }
            });
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(this.eLbhX59K, "", "", "lite_binded", "CL Service exception " + e10.getMessage());
            lNd998w.eszJ2B0a(false);
        }
    }

    public boolean gOqrBax(String str) {
        if (this.eszJ2B0a == null) {
            O0DWnU.eszJ2B0a("CL_LIB", "CL Service is null");
            O0DWnU.eszJ2B0a("CL_LIB", "returning false for unbindLite()");
            return false;
        }
        boolean zUnBindDevice = this.eszJ2B0a.unBindDevice(ZTkvew3.fk0tr(this.eLbhX59K, Boolean.TRUE), ZTkvew3.c1pvtY(this.eLbhX59K), str);
        O0DWnU.eszJ2B0a("CL_LIB", "unbindLite -> " + zUnBindDevice);
        return zUnBindDevice;
    }

    public void hOK23P5(Activity activity) {
        this.zDWsfFRp = activity;
    }

    public void jAM6dcNA(String str, String str2, String str3, int i10, UpiLrnDetails upiLrnDetails, String str4, CLRemoteResultReceiver cLRemoteResultReceiver) {
        UpiLrnDetails upiLrnDetails2;
        O0DWnU.eszJ2B0a("CL_LIB", "getLiteIdentityCredential :: called");
        Pair pairELbhX59K = O5Z56VT6.eLbhX59K();
        String strDUI84 = Bv3FS.dUI84();
        String type = NUIvmoc.Binding.getType();
        String strC1pvtY = TextUtils.isEmpty(str2) ? Bv3FS.c1pvtY(this.eLbhX59K) : str2;
        if (TextUtils.isEmpty(upiLrnDetails.getVpa())) {
            upiLrnDetails2 = upiLrnDetails;
            upiLrnDetails2.setVpa(" ");
        } else {
            upiLrnDetails2 = upiLrnDetails;
        }
        String strWZvYQ = ZTkvew3.wZvYQ(upiLrnDetails2.getVpa());
        String strN84TFkA9 = Bv3FS.n84TFkA9(str, this.eLbhX59K, type, (String) pairELbhX59K.second, upiLrnDetails2.getVpa(), "0.00", upiLrnDetails2.getAccRefId(), str4);
        String strBsO5Vo = Bv3FS.bsO5Vo(str, str3, this.eLbhX59K, type, (String) pairELbhX59K.second, upiLrnDetails2.getVpa(), (byte[]) pairELbhX59K.first, upiLrnDetails2.getAccRefId(), str4);
        aNB31q(strN84TFkA9, strBsO5Vo, strDUI84);
        if (ECK8f.eszJ2B0a.zDWsfFRp(this.zDWsfFRp, "lite_identity_method_invoke")) {
            yxejkub(Bv3FS.uYRSwDm(), strC1pvtY, strDUI84, Bv3FS.zDWsfFRp(upiLrnDetails2), strN84TFkA9, Bv3FS.oyaOvpOs(str, strWZvYQ), strBsO5Vo, Bv3FS.yxejkub(), cLRemoteResultReceiver);
            return;
        }
        Intent intentMTWLV = mTWLV(Bv3FS.uYRSwDm(), strC1pvtY, strDUI84, Bv3FS.zDWsfFRp(upiLrnDetails2), strN84TFkA9, Bv3FS.oyaOvpOs(str, strWZvYQ), strBsO5Vo, Bv3FS.yxejkub(), cLRemoteResultReceiver);
        if (intentMTWLV != null) {
            this.zDWsfFRp.startActivity(intentMTWLV);
        } else {
            try {
                Qq2TyU2J.zDWsfFRp(net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eszJ2B0a(), XVd5q.eszJ2B0a.pIeOLUO0(), "identity_intent_null", "", "", "", "", null, "lite_binding", "upi");
            } catch (Exception unused) {
            }
        }
    }

    public boolean jdF33N(String str) {
        if (this.eszJ2B0a == null) {
            O0DWnU.eszJ2B0a("CL_LIB", "CL Service is null");
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(this.eLbhX59K, "", "", "lite_binded", "CL Service is null");
            return false;
        }
        String strC1pvtY = ZTkvew3.c1pvtY(this.eLbhX59K);
        String strFk0tr = ZTkvew3.fk0tr(this.eLbhX59K, Boolean.TRUE);
        try {
            String strIsBound = this.eszJ2B0a.isBound(strFk0tr, strC1pvtY, str);
            if (TextUtils.isEmpty(strIsBound)) {
                net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(this.eLbhX59K, "", "", "lite_binded", "CL Bound Json is empty : " + strFk0tr + " | " + strC1pvtY + " | " + str);
                return false;
            }
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(this.eLbhX59K, "", strFk0tr + " | " + strC1pvtY + " | " + str, "lite_binded", "isBoundJson : " + strIsBound);
            O0DWnU.eszJ2B0a("CL_LIB", "isUpiLiteBinded from CL service -> " + strIsBound);
            String strMyMyVU = ZTkvew3.myMyVU(strIsBound, "syncRequired");
            if (strMyMyVU != null) {
                VVpVRy.rrOpSI(this.eLbhX59K, Boolean.valueOf(strMyMyVU.equalsIgnoreCase("true")));
            }
            String strMyMyVU2 = ZTkvew3.myMyVU(strIsBound, "status");
            if (strMyMyVU2 == null) {
                return false;
            }
            return strMyMyVU2.equalsIgnoreCase("BOUND");
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(this.eLbhX59K, "", "", "clLiteBinded", "Bound exception " + e10.getMessage());
            return false;
        }
    }

    public synchronized boolean m7KrVcu(String str) {
        Throwable th2;
        try {
            try {
                if (this.eszJ2B0a == null) {
                    try {
                        O0DWnU.eszJ2B0a("CL_LIB", "clServices is null during app register");
                        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "clServices is null during app register", "", "CL_Register_Failure");
                        return false;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } else {
                    O0DWnU.eszJ2B0a("CL_LIB", "registerApp");
                    String strC1pvtY = ZTkvew3.c1pvtY(this.eLbhX59K);
                    String strFk0tr = ZTkvew3.fk0tr(this.eLbhX59K, Boolean.TRUE);
                    String strYxejkub = ZTkvew3.yxejkub(this.eLbhX59K);
                    Pair pairELbhX59K = O5Z56VT6.eLbhX59K();
                    byte[] bArr = (byte[]) pairELbhX59K.first;
                    osx7Pl0E = bArr;
                    String str2 = (String) pairELbhX59K.second;
                    try {
                        Pair pairFIz14cTt = fIz14cTt(strYxejkub, strFk0tr, str, strC1pvtY, str2, bArr);
                        String str3 = (String) pairFIz14cTt.first;
                        O0DWnU.eszJ2B0a("CL_LIB", "deviceId =>" + strC1pvtY + ",mobile =>" + strFk0tr + ", appId =>" + strYxejkub + ",random =>" + str2 + ",hmac =>" + str3);
                        boolean zRegisterApp = this.eszJ2B0a.registerApp(strYxejkub, strFk0tr, strC1pvtY, str3, str2);
                        if (!zRegisterApp) {
                            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "Register data : deviceId => " + strC1pvtY + ",mobile => " + strFk0tr + ", appId => " + strYxejkub, "", "CL_Register_Failure");
                        }
                        O0DWnU.eszJ2B0a("CL_LIB", "status =>" + zRegisterApp);
                        VVpVRy.yiLiUsMh(this.eLbhX59K, Boolean.valueOf(zRegisterApp));
                        return zRegisterApp;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        th2 = th;
        throw th2;
    }

    public boolean mK94T() {
        return this.eszJ2B0a != null;
    }

    public Intent mTWLV(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, CLRemoteResultReceiver cLRemoteResultReceiver) {
        if (this.eszJ2B0a == null) {
            eImdmIyv();
            return null;
        }
        if (!str3.contains("ARQC")) {
            VVpVRy.rjljd6i();
        }
        try {
            String str9 = "trust ->" + str7 + "\nsalt ->" + str5 + "\ncredBlock ->" + str3;
            if (str5.contains(NUIvmoc.Binding.getType())) {
                Zj.N1vNRFSd.eszJ2B0a.eszJ2B0a("identity ->" + str + " | " + str3 + " | " + str5 + " | " + str7);
            } else {
                Zj.N1vNRFSd.eszJ2B0a.eszJ2B0a(str9);
            }
        } catch (Exception unused) {
        }
        return this.eszJ2B0a.getCredentialIntent(str, str2, str3, str4, str5, str6, str7, str8, cLRemoteResultReceiver);
    }

    public final /* synthetic */ void myMyVU(final LNd998w lNd998w, final String str, boolean z10, CLServices cLServices) {
        if (z10) {
            new Thread(new Runnable() { // from class: rk.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.f4bPf(str, lNd998w);
                }
            }).start();
        } else {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(this.eLbhX59K, "", "", "lite_binded", "CL Service is unavailable");
            lNd998w.eszJ2B0a(false);
        }
    }

    public Pair n84TFkA9(String str) {
        String str2;
        String strUYRSwDm = null;
        if (this.eszJ2B0a == null) {
            O0DWnU.eszJ2B0a("CL_LIB", "CL Service is null");
            O0DWnU.eszJ2B0a("CL_LIB", "returning null for getUpiLiteBalance()");
            return new Pair(null, "cl service is null, hence can not fetch balance");
        }
        String balance = this.eszJ2B0a.getBalance(ZTkvew3.fk0tr(this.eLbhX59K, Boolean.TRUE), ZTkvew3.c1pvtY(this.eLbhX59K), str);
        if (balance == null) {
            strUYRSwDm = "Received Null balance from CL";
        } else if (balance.isEmpty() || com.paytm.network.MY3jR.eszJ2B0a(balance)) {
            strUYRSwDm = "Received Empty balance from CL";
        } else {
            try {
                String strOptString = new JSONObject(balance).optString(SFConstants.UPI_LITE_BALANCE);
                if (strOptString == null || com.paytm.network.MY3jR.eszJ2B0a(strOptString)) {
                    str2 = "Balance value is null or empty in json";
                } else {
                    strUYRSwDm = VVpVRy.uYRSwDm(VVpVRy.d3penA(strOptString));
                    str2 = null;
                }
                String str3 = strUYRSwDm;
                strUYRSwDm = str2;
                balance = str3;
            } catch (Exception unused) {
                balance = strUYRSwDm;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UpiPluginNpciServices.getUpiLiteBalanceWithErrorDetail() ->  ");
        sb2.append(strUYRSwDm != null ? strUYRSwDm : balance);
        O0DWnU.eszJ2B0a("CL_LIB", sb2.toString());
        return new Pair(balance, strUYRSwDm);
    }

    public boolean nyeBEo(String str) {
        if (VVpVRy.jdF33N(this.eLbhX59K).booleanValue()) {
            O0DWnU.eszJ2B0a("CL_LIB", "isSyncRequired() - force sync required : true");
            return true;
        }
        if (this.eszJ2B0a == null) {
            O0DWnU.eszJ2B0a("CL_LIB", "CL Service is null");
            O0DWnU.eszJ2B0a("CL_LIB", "returning false for isSyncRequired()");
            return false;
        }
        String strIsBound = this.eszJ2B0a.isBound(ZTkvew3.fk0tr(this.eLbhX59K, Boolean.TRUE), ZTkvew3.c1pvtY(this.eLbhX59K), str);
        if (TextUtils.isEmpty(strIsBound)) {
            return false;
        }
        O0DWnU.eszJ2B0a("CL_LIB", "isUpiLiteBinded from CL service -> " + strIsBound);
        String strMyMyVU = ZTkvew3.myMyVU(strIsBound, "syncRequired");
        if (strMyMyVU != null) {
            return strMyMyVU.equalsIgnoreCase("true");
        }
        O0DWnU.eszJ2B0a("CL_LIB", "syncRequired is null, returning false");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    public String oyaOvpOs(String str) {
        String str2;
        String str3 = null;
        if (this.eszJ2B0a == null) {
            O0DWnU.eszJ2B0a("CL_LIB", "CL Service is null");
            O0DWnU.eszJ2B0a("CL_LIB", "returning null for getUpiLiteBalance()");
            return null;
        }
        String balance = this.eszJ2B0a.getBalance(ZTkvew3.fk0tr(this.eLbhX59K, Boolean.TRUE), ZTkvew3.c1pvtY(this.eLbhX59K), str);
        if (balance == null) {
            str3 = "Received Null balance from CL";
        } else {
            if (!balance.isEmpty() && !com.paytm.network.MY3jR.eszJ2B0a(balance)) {
                try {
                    String strOptString = new JSONObject(balance).optString(SFConstants.UPI_LITE_BALANCE);
                    if (strOptString == null || com.paytm.network.MY3jR.eszJ2B0a(strOptString)) {
                        str2 = "Balance value is null or empty in json";
                    } else {
                        balance = VVpVRy.uYRSwDm(VVpVRy.d3penA(strOptString));
                    }
                } catch (Exception unused) {
                    str2 = null;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("UpiPluginNpciServices.getUpiLiteBalance() ->  ");
                if (str2 == null) {
                    str2 = str3;
                }
                sb2.append(str2);
                O0DWnU.eszJ2B0a("CL_LIB", sb2.toString());
                return str3;
            }
            str3 = "Received Empty balance from CL";
        }
        String str4 = str3;
        str3 = balance;
        str2 = str4;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("UpiPluginNpciServices.getUpiLiteBalance() ->  ");
        if (str2 == null) {
            str2 = str3;
        }
        sb3.append(str2);
        O0DWnU.eszJ2B0a("CL_LIB", sb3.toString());
        return str3;
    }

    public final void q1ORKN(N1vNRFSd n1vNRFSd, long j10) {
        CLServices cLServices = this.eszJ2B0a;
        if (cLServices != null) {
            n1vNRFSd.eszJ2B0a(true, cLServices);
            return;
        }
        if (!UpiGTMLoader.pv6OM().nDrscDv(this.eLbhX59K) && UpiGTMLoader.pv6OM().dUI84() && CLServices.getClServicesInstance() != null) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "CL Service null but instance found", "mpin", "clservice");
            CLServices clServicesInstance = CLServices.getClServicesInstance();
            this.eszJ2B0a = clServicesInstance;
            n1vNRFSd.eszJ2B0a(true, clServicesInstance);
            return;
        }
        boolean[] zArr = {true};
        Timer timer = new Timer();
        timer.schedule(new AAnYcst(zArr, n1vNRFSd), j10);
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "CL Service null, initializing", "mpin", "clservice");
        c1pvtY(new RFQ3AA8(timer, n1vNRFSd, zArr));
    }

    public final void qLLw0g(N1vNRFSd n1vNRFSd) {
        q1ORKN(n1vNRFSd, SprintConfig.DEFAULT_CACHE_TIMEOUT);
    }

    public Boolean rjljd6i(String str) {
        if (this.eszJ2B0a == null) {
            O0DWnU.eszJ2B0a("CL_LIB", "CL Service is null");
            O0DWnU.eszJ2B0a("CL_LIB", "mClServices == null |  returning false for deregisterBioAuth()");
            return Boolean.FALSE;
        }
        String strYxejkub = ZTkvew3.yxejkub(this.eLbhX59K);
        String strC1pvtY = ZTkvew3.c1pvtY(this.eLbhX59K);
        String strFk0tr = ZTkvew3.fk0tr(this.eLbhX59K, Boolean.TRUE);
        O0DWnU.eszJ2B0a("CL_LIB", "NpciServices -> deregisterBioAuth() started : device id " + strC1pvtY + " appid : " + strYxejkub + " mobile: " + strFk0tr + " bioAuthRef :" + str);
        boolean zRemoveBioAuthData = this.eszJ2B0a.removeBioAuthData(strFk0tr, strC1pvtY, strYxejkub, str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("deregisterBioAuth() result -> ");
        sb2.append(zRemoveBioAuthData);
        O0DWnU.eszJ2B0a("CL_LIB", sb2.toString());
        return Boolean.valueOf(zRemoveBioAuthData);
    }

    public boolean rrOpSI(String str, String str2) {
        if (this.eszJ2B0a == null) {
            O0DWnU.eszJ2B0a("CL_LIB", "CL Service is null");
            O0DWnU.eszJ2B0a("CL_LIB", "returning false for registerUpiLite()");
            Zj.N1vNRFSd.eszJ2B0a.eszJ2B0a("register -> null");
            return false;
        }
        String strC1pvtY = ZTkvew3.c1pvtY(this.eLbhX59K);
        String strFk0tr = ZTkvew3.fk0tr(this.eLbhX59K, Boolean.TRUE);
        O0DWnU.eszJ2B0a("DeviceID", strC1pvtY);
        O0DWnU.eszJ2B0a(SFMiYa.MOBILE_TYPE, strFk0tr);
        O0DWnU.eszJ2B0a("accountRef", str);
        O0DWnU.eszJ2B0a("xmlPayload", str2);
        boolean zRegisterVaultOnboarding = this.eszJ2B0a.registerVaultOnboarding(strFk0tr, strC1pvtY, str, str2);
        UpiPluginUPILiteInteractor.eszJ2B0a.ahxwvx7(zRegisterVaultOnboarding);
        if (!zRegisterVaultOnboarding) {
            Zj.N1vNRFSd.eszJ2B0a.eszJ2B0a("register ->" + strFk0tr + " | " + strC1pvtY + " | " + str);
        }
        O0DWnU.eszJ2B0a("CL_LIB", "registerUpiLite -> " + zRegisterVaultOnboarding);
        return zRegisterVaultOnboarding;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    public void rtsRj(String str, String str2, String str3, int i10, UpiSinglePspBankAccount upiSinglePspBankAccount, String str4, CLRemoteResultReceiver cLRemoteResultReceiver) {
        String strOsx7Pl0E;
        String type;
        String str5;
        String str6;
        String strC1pvtY;
        UpiSinglePspBankAccount upiSinglePspBankAccount2;
        String maskedAccountNumber;
        O0DWnU.eszJ2B0a("CL_LIB", "getProfileCredential :: called");
        Pair pairELbhX59K = O5Z56VT6.eLbhX59K();
        if (i10 == 0) {
            strOsx7Pl0E = Bv3FS.osx7Pl0E(upiSinglePspBankAccount);
            type = NUIvmoc.ReqBalEnq.getType();
        } else if (i10 == 1) {
            strOsx7Pl0E = Bv3FS.ivfTYNl(upiSinglePspBankAccount);
            type = NUIvmoc.ChangeMpin.getType();
        } else if (i10 == 2) {
            strOsx7Pl0E = Bv3FS.oZ7qYn(upiSinglePspBankAccount);
            type = NUIvmoc.SetMpin.getType();
        } else {
            if (i10 != 3) {
                if (i10 != 4) {
                    str6 = "";
                    str5 = "";
                } else {
                    strOsx7Pl0E = Bv3FS.dUI84();
                    type = NUIvmoc.Binding.getType();
                }
                if (TextUtils.isEmpty(str2)) {
                    strC1pvtY = Bv3FS.c1pvtY(this.eLbhX59K);
                } else {
                    strC1pvtY = str2;
                }
                if (TextUtils.isEmpty(upiSinglePspBankAccount.getMaskedAccountNumber())) {
                    upiSinglePspBankAccount2 = upiSinglePspBankAccount;
                    upiSinglePspBankAccount2.setMaskedAccountNumber(" ");
                } else {
                    upiSinglePspBankAccount2 = upiSinglePspBankAccount;
                }
                maskedAccountNumber = upiSinglePspBankAccount2.getMaskedAccountNumber();
                if (i10 == 4 || this.zDWsfFRp == null) {
                    String str7 = str6;
                    String str8 = strC1pvtY;
                    yxejkub(Bv3FS.uYRSwDm(), str8, str5, Bv3FS.eLbhX59K(upiSinglePspBankAccount2), Bv3FS.n84TFkA9(str, this.eLbhX59K, str7, (String) pairELbhX59K.second, upiSinglePspBankAccount2.getPspLinkedAccount().getVpa(), "0.00", upiSinglePspBankAccount2.getDerivedAccRefId(), str4), Bv3FS.oyaOvpOs(str, maskedAccountNumber), Bv3FS.sMxPLer(str, str3, this.eLbhX59K, str7, (String) pairELbhX59K.second, upiSinglePspBankAccount2.getPspLinkedAccount().getVpa(), (byte[]) pairELbhX59K.first), Bv3FS.yxejkub(), cLRemoteResultReceiver);
                }
                String str9 = str6;
                String str10 = strC1pvtY;
                Intent intentMTWLV = mTWLV(Bv3FS.uYRSwDm(), str10, str5, Bv3FS.eLbhX59K(upiSinglePspBankAccount2), Bv3FS.n84TFkA9(str, this.eLbhX59K, str6, (String) pairELbhX59K.second, upiSinglePspBankAccount2.getPspLinkedAccount().getVpa(), "0.00", upiSinglePspBankAccount2.getDerivedAccRefId(), str4), Bv3FS.oyaOvpOs(str, maskedAccountNumber), Bv3FS.bsO5Vo(str, str3, this.eLbhX59K, str9, (String) pairELbhX59K.second, upiSinglePspBankAccount2.getPspLinkedAccount().getVpa(), (byte[]) pairELbhX59K.first, upiSinglePspBankAccount2.getDerivedAccRefId(), str4), Bv3FS.yxejkub(), cLRemoteResultReceiver);
                if (intentMTWLV != null) {
                    this.zDWsfFRp.startActivity(intentMTWLV);
                    return;
                }
                return;
            }
            strOsx7Pl0E = Bv3FS.rjljd6i(upiSinglePspBankAccount);
            type = NUIvmoc.SetMpin.getType();
        }
        str5 = strOsx7Pl0E;
        str6 = type;
        if (TextUtils.isEmpty(str2)) {
            strC1pvtY = Bv3FS.c1pvtY(this.eLbhX59K);
        } else {
            strC1pvtY = str2;
        }
        if (TextUtils.isEmpty(upiSinglePspBankAccount.getMaskedAccountNumber())) {
            upiSinglePspBankAccount2 = upiSinglePspBankAccount;
            upiSinglePspBankAccount2.setMaskedAccountNumber(" ");
        } else {
            upiSinglePspBankAccount2 = upiSinglePspBankAccount;
        }
        maskedAccountNumber = upiSinglePspBankAccount2.getMaskedAccountNumber();
        if (i10 == 4) {
        }
        String str11 = str6;
        String str12 = strC1pvtY;
        yxejkub(Bv3FS.uYRSwDm(), str12, str5, Bv3FS.eLbhX59K(upiSinglePspBankAccount2), Bv3FS.n84TFkA9(str, this.eLbhX59K, str11, (String) pairELbhX59K.second, upiSinglePspBankAccount2.getPspLinkedAccount().getVpa(), "0.00", upiSinglePspBankAccount2.getDerivedAccRefId(), str4), Bv3FS.oyaOvpOs(str, maskedAccountNumber), Bv3FS.sMxPLer(str, str3, this.eLbhX59K, str11, (String) pairELbhX59K.second, upiSinglePspBankAccount2.getPspLinkedAccount().getVpa(), (byte[]) pairELbhX59K.first), Bv3FS.yxejkub(), cLRemoteResultReceiver);
    }

    public void sMxPLer() {
        c1pvtY(null);
    }

    public Boolean sVizei() {
        Boolean bool = this.aXYSYCVY;
        if (bool != null) {
            return bool;
        }
        try {
            String strBsO5Vo = QLaNltKD.eLbhX59K(this.eLbhX59K.getApplicationContext(), QLaNltKD.eszJ2B0a.eszJ2B0a(), U080F.LAUNCH).bsO5Vo("clDeviceSupported", null, false);
            if (TextUtils.isEmpty(strBsO5Vo)) {
                this.aXYSYCVY = Boolean.FALSE;
            } else {
                try {
                    this.aXYSYCVY = Boolean.valueOf(SDKConstants.FALSE.equalsIgnoreCase(new JSONObject(strBsO5Vo).optString("isDeviceRooted")));
                } catch (Exception unused) {
                    this.aXYSYCVY = Boolean.FALSE;
                }
            }
        } catch (Exception unused2) {
            this.aXYSYCVY = Boolean.FALSE;
        }
        return this.aXYSYCVY;
    }

    public final /* synthetic */ void sgXstV(LNd998w lNd998w) {
        lNd998w.eszJ2B0a(fk0tr(this.eLbhX59K));
    }

    public String uYRSwDm(String str) {
        if (this.eszJ2B0a == null) {
            O0DWnU.eszJ2B0a("CL_LIB", "cl service is null during getChallenge");
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "clServices is null during getChallenge", "", "CL_Register_Failure");
            return null;
        }
        String challenge = this.eszJ2B0a.getChallenge(str, ZTkvew3.c1pvtY(this.eLbhX59K));
        if (TextUtils.isEmpty(challenge)) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "Challenge Failed", "", "CL_Register");
            return null;
        }
        if (UpiGTMLoader.pv6OM().quq9gmL().booleanValue()) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "Challenge Success", "", "CL_Register");
        }
        return "NPCI,20150822," + challenge;
    }

    public void wtGiK9b(final String str, final LNd998w lNd998w) {
        O0DWnU.eszJ2B0a("CL_LIB", "NpciServices -> isSyncRequiredAsync()");
        try {
            qLLw0g(new N1vNRFSd() { // from class: rk.XbU7b
                @Override // rk.W7Cnq5.N1vNRFSd
                public final void eszJ2B0a(boolean z10, CLServices cLServices) {
                    this.eszJ2B0a.d3penA(lNd998w, str, z10, cLServices);
                }
            });
        } catch (Exception e10) {
            lNd998w.eszJ2B0a(false);
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eLbhX59K, "Exception " + e10.getMessage(), "sync", "clsync");
        }
    }

    public final void ydGaB1bU(Long l10, String str) {
        O0DWnU.eszJ2B0a("CL_LIB", "deviceSupportedTime -> " + l10 + "ms");
        try {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().f4bPf(this.eLbhX59K, "cl_lib", "mpin", "cl_device_supported", str, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.name(), l10 != null ? String.valueOf(l10) : null);
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("CL_LIB", "logDeviceSupportedTime :: Exception: " + e10.getMessage());
        }
    }

    public boolean yiLiUsMh(String str, String str2) {
        O0DWnU.eszJ2B0a("CL_LIB", "starting NpciServices -> syncUpiLite()");
        if (this.eszJ2B0a == null) {
            O0DWnU.eszJ2B0a("CL_LIB", "CL Service is null");
            O0DWnU.eszJ2B0a("CL_LIB", "returning false for syncUpiLite()");
            return false;
        }
        boolean zRegisterState = this.eszJ2B0a.registerState(ZTkvew3.fk0tr(this.eLbhX59K, Boolean.TRUE), ZTkvew3.c1pvtY(this.eLbhX59K), str, str2);
        VVpVRy.rrOpSI(this.eLbhX59K, Boolean.valueOf(zRegisterState));
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(this.eLbhX59K, "", "", "clsync", "ARPC updated " + zRegisterState);
        O0DWnU.eszJ2B0a("CL_LIB", "syncUpiLite status from CL service -> " + zRegisterState);
        if (zRegisterState) {
            VVpVRy.fIz14cTt(this.eLbhX59K, Boolean.FALSE);
        }
        return zRegisterState;
    }

    public void yxejkub(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, CLRemoteResultReceiver cLRemoteResultReceiver) {
        String str9;
        String str10;
        if (!str3.contains("ARQC")) {
            VVpVRy.rjljd6i();
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("trust ->");
            str10 = str7;
            try {
                sb2.append(str10);
                sb2.append("\nsalt ->");
                str9 = str5;
                try {
                    sb2.append(str5);
                    sb2.append("\ncredBlock ->");
                    sb2.append(str3);
                    Zj.N1vNRFSd.eszJ2B0a.eszJ2B0a(sb2.toString());
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                str9 = str5;
            }
        } catch (Exception unused3) {
            str9 = str5;
            str10 = str7;
        }
        CLServices cLServices = this.eszJ2B0a;
        if (cLServices != null) {
            cLServices.getCredential(str, str2, str3, str4, str9, str6, str10, str8, cLRemoteResultReceiver);
        } else {
            eImdmIyv();
        }
    }

    public void z3luKc(final LNd998w lNd998w) {
        oZ7qYn.execute(new Runnable() { // from class: rk.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.sgXstV(lNd998w);
            }
        });
    }

    public void zPJpxWz(String str) {
        this.eszJ2B0a.execute(str);
    }
}
