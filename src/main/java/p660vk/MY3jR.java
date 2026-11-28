package p660vk;

import Zj.GU39Hcg;
import Zj.LNd998w;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.util.Pair;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import p021ai.protectt.app.security.attestation.U080F;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR implements p630uk.MY3jR {
    public static MY3jR aXYSYCVY;
    public final Context eszJ2B0a;

    public MY3jR(Context context) {
        this.eszJ2B0a = context.getApplicationContext();
    }

    public static synchronized MY3jR q1ORKN(Context context) {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new MY3jR(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aXYSYCVY;
    }

    @Override // p630uk.MY3jR
    public boolean aXYSYCVY() {
        return GU39Hcg.mTWLV().rtsRj().eszJ2B0a(this.eszJ2B0a.getApplicationContext());
    }

    @Override // p630uk.MY3jR
    public void dUI84() {
        boolean zAXYSYCVY = aXYSYCVY();
        boolean zOsx7Pl0E = osx7Pl0E();
        boolean zRjljd6i = rjljd6i();
        boolean zYxejkub = yxejkub();
        boolean zUYRSwDm = uYRSwDm();
        boolean zRJCQt16 = rJCQt16();
        boolean zMTWLV = mTWLV();
        boolean z10 = false;
        boolean z11 = zAXYSYCVY && zOsx7Pl0E && zRjljd6i && zRJCQt16 && zMTWLV;
        if (zUYRSwDm && zRJCQt16 && zMTWLV) {
            z10 = true;
        }
        if (z11 || z10) {
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            mY3jR.eLbhX59K().ceTXybVl(this.eszJ2B0a, new ComponentName(this.eszJ2B0a.getPackageName(), "net.one97.paytm.upi.transaction.deeplink.UPIDeeplinkActivity"), 1, 1);
            mY3jR.eLbhX59K().ceTXybVl(this.eszJ2B0a, new ComponentName(this.eszJ2B0a.getPackageName(), "net.one97.paytm.upi.transaction.mandate.deeplink.UpiMandateDeepLinkActivity"), 1, 1);
            try {
                Pair pairUTIfLNK0 = uTIfLNK0(this.eszJ2B0a);
                Qq2TyU2J.zDWsfFRp(this.eszJ2B0a, "smart_intent", "smart_intent_enabled", "", (String) pairUTIfLNK0.first, ((Integer) pairUTIfLNK0.second).toString(), "", "", "", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value);
            } catch (Exception unused) {
                Qq2TyU2J.aXYSYCVY(this.eszJ2B0a, "smart_intent", "smart_intent_enabled", "", "", "", "", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value);
            }
        } else {
            net.one97.paytm.pluginupi.MY3jR mY3jR2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            mY3jR2.eLbhX59K().ceTXybVl(this.eszJ2B0a, new ComponentName(this.eszJ2B0a.getPackageName(), "net.one97.paytm.upi.transaction.deeplink.UPIDeeplinkActivity"), 2, 1);
            mY3jR2.eLbhX59K().ceTXybVl(this.eszJ2B0a, new ComponentName(this.eszJ2B0a.getPackageName(), "net.one97.paytm.upi.transaction.mandate.deeplink.UpiMandateDeepLinkActivity"), 2, 1);
            String str = "{\n    \"isMpinSet\": " + zAXYSYCVY + ",\n    \"isBankAccountAdded\": " + zOsx7Pl0E + ",\n    \"isUpiUser\": " + zRjljd6i + ",\n    \"isUpiCircleVpaExists\": " + zYxejkub + ",\n    \"upiCircleSecondaryUser\": " + zUYRSwDm + ",\n    \"isUserLoggedIn\": " + zRJCQt16 + ",\n    \"isDeviceBindedOnAnyPsp\": " + zMTWLV + "\n}";
            try {
                Pair pairUTIfLNK1 = uTIfLNK0(this.eszJ2B0a);
                Qq2TyU2J.zDWsfFRp(this.eszJ2B0a, "smart_intent", "smart_intent_disabled", str, (String) pairUTIfLNK1.first, ((Integer) pairUTIfLNK1.second).toString(), "", "", "", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value);
            } catch (Exception unused2) {
                Qq2TyU2J.aXYSYCVY(this.eszJ2B0a, "smart_intent", "smart_intent_disabled", str, "", "", "", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value);
            }
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eszJ2B0a, str, "", "smart_intent_disabled");
        }
        UpiPluginUPILiteInteractor.eszJ2B0a.xtDvlagA();
    }

    @Override // p630uk.MY3jR
    public void eLbhX59K(boolean z10) {
        GU39Hcg.mTWLV().rtsRj().oZ7qYn(this.eszJ2B0a.getApplicationContext(), z10);
    }

    @Override // p630uk.MY3jR
    public String ivfTYNl() {
        String strBsO5Vo = QLaNltKD.aXYSYCVY(this.eszJ2B0a.getApplicationContext()).bsO5Vo("upi_plugin_common_token", "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public final boolean mTWLV() {
        Map mapOZ7qYn;
        List listAXYSYCVY = GU39Hcg.mTWLV().rtsRj().aXYSYCVY(this.eszJ2B0a.getApplicationContext());
        boolean zIvfTYNl = GU39Hcg.mTWLV().rtsRj().ivfTYNl(this.eszJ2B0a.getApplicationContext());
        if (listAXYSYCVY.isEmpty() && zIvfTYNl) {
            listAXYSYCVY = GU39Hcg.mTWLV().rtsRj().uYRSwDm(this.eszJ2B0a.getApplicationContext());
        } else if (listAXYSYCVY.isEmpty()) {
            return false;
        }
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        Map mapOZ7qYn2 = lNd998w.oZ7qYn(listAXYSYCVY, "smart_intent_onboarded_psp", "MainActivity");
        boolean zContainsValue = (mapOZ7qYn2 == null || mapOZ7qYn2.size() <= 0) ? false : mapOZ7qYn2.containsValue(Boolean.TRUE);
        if (zContainsValue) {
            return zContainsValue;
        }
        List listRjljd6i = GU39Hcg.mTWLV().rtsRj().rjljd6i(this.eszJ2B0a.getApplicationContext());
        if (listRjljd6i.isEmpty() || (mapOZ7qYn = lNd998w.oZ7qYn(listRjljd6i, "smart_intent_preffered_psp", "MainActivity")) == null || mapOZ7qYn.size() <= 0) {
            return false;
        }
        return mapOZ7qYn.containsValue(Boolean.TRUE);
    }

    @Override // p630uk.MY3jR
    public boolean osx7Pl0E() {
        return GU39Hcg.mTWLV().rtsRj().mK94T(this.eszJ2B0a.getApplicationContext());
    }

    public final boolean rJCQt16() {
        return (p497q7.LNd998w.d3penA(this.eszJ2B0a) == null || p497q7.LNd998w.d3penA(this.eszJ2B0a).isEmpty()) ? false : true;
    }

    @Override // p630uk.MY3jR
    public boolean rjljd6i() {
        O0DWnU.eszJ2B0a("UPI_AVAIL", "UpiPluginRegistrationLocalDataSource:: getUpiUserFromPref");
        return GU39Hcg.mTWLV().rtsRj().eImdmIyv(this.eszJ2B0a.getApplicationContext());
    }

    public Pair uTIfLNK0(Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(SDKConstants.DEEP_LINK_UPI_QUERY));
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        ArrayList arrayList = new ArrayList();
        Iterator<ResolveInfo> it2 = listQueryIntentActivities.iterator();
        while (it2.hasNext()) {
            String string = it2.next().loadLabel(packageManager).toString();
            if (!"Paytm".equals(string)) {
                arrayList.add(string);
            }
        }
        return new Pair(U080F.eszJ2B0a(", ", arrayList), Integer.valueOf(arrayList.size()));
    }

    public final boolean uYRSwDm() {
        return GU39Hcg.mTWLV().rtsRj().ivfTYNl(this.eszJ2B0a.getApplicationContext());
    }

    public final boolean yxejkub() {
        return GU39Hcg.mTWLV().rtsRj().n84TFkA9(this.eszJ2B0a.getApplicationContext());
    }

    @Override // p630uk.MY3jR
    public void zDWsfFRp(boolean z10) {
        GU39Hcg.mTWLV().rtsRj().yxejkub(this.eszJ2B0a.getApplicationContext(), z10);
    }

    @Override // p630uk.MY3jR
    public boolean zPJpxWz() {
        return GU39Hcg.mTWLV().rtsRj().nyeBEo(this.eszJ2B0a.getApplicationContext());
    }

    @Override // p630uk.MY3jR
    public void eszJ2B0a(String str) {
    }

    @Override // p630uk.MY3jR
    public void qLLw0g(Gj.MY3jR mY3jR) {
    }

    @Override // p630uk.MY3jR
    public void oZ7qYn(String str, String str2, String str3, JQAVH jqavh, String str4) {
    }
}
