package net.one97.paytm.pluginupi.common.repository.local;

import Mj.UpiMultiPspProfileResponse;
import android.content.Context;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class XbU7b implements GU39Hcg {
    public static XbU7b zDWsfFRp;
    public final String aXYSYCVY = XbU7b.class.getCanonicalName();
    public final HashMap eLbhX59K = new HashMap();
    public final Context eszJ2B0a;

    public XbU7b(Context context) {
        this.eszJ2B0a = context;
    }

    public static synchronized XbU7b dUI84(Context context) {
        try {
            if (zDWsfFRp == null) {
                zDWsfFRp = new XbU7b(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return zDWsfFRp;
    }

    public void ivfTYNl(boolean z10) {
        C6.AAnYcst aAnYcstAXYSYCVY = QLaNltKD.aXYSYCVY(this.eszJ2B0a.getApplicationContext());
        aAnYcstAXYSYCVY.eImdmIyv("has_paytm_bank_in_settings", false, true);
        aAnYcstAXYSYCVY.wtGiK9b(CJRConstants.KEY_SHARED_PREF_VPA_INFO, "", false);
        aAnYcstAXYSYCVY.oZ7qYn("liteEligibleAccRefId", false);
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().gA0EO();
        if (z10) {
            zPJpxWz();
            aAnYcstAXYSYCVY.wtGiK9b("upi_plugin_profile_info", "", false);
            aAnYcstAXYSYCVY.wtGiK9b("user_primary_name", null, true);
            aAnYcstAXYSYCVY.wtGiK9b("home_user_primary_name", null, false);
            aAnYcstAXYSYCVY.wtGiK9b("paytm_accno", "", false);
            zDWsfFRp();
            osx7Pl0E().clear();
        }
    }

    public final C6.AAnYcst oZ7qYn(Context context) {
        return C6.AAnYcst.mTWLV(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
    }

    public HashMap osx7Pl0E() {
        return this.eLbhX59K;
    }

    public void q1ORKN(boolean z10) {
        VVpVRy.sVizei(this.eszJ2B0a, Boolean.valueOf(z10));
    }

    public void qLLw0g(boolean z10) {
        Zj.GU39Hcg.mTWLV().rtsRj().yxejkub(this.eszJ2B0a.getApplicationContext(), z10);
    }

    public void rjljd6i(GU39Hcg.MY3jR mY3jR) {
        try {
            String strBsO5Vo = QLaNltKD.aXYSYCVY(this.eszJ2B0a.getApplicationContext()).bsO5Vo("upi_plugin_profile_info", "", false);
            if (strBsO5Vo.equals("")) {
                strBsO5Vo = null;
            }
            mY3jR.eszJ2B0a((SFMiYa) new Gson().fromJson(strBsO5Vo, UpiMultiPspProfileResponse.class));
        } catch (Exception e10) {
            O0DWnU.aXYSYCVY(this.aXYSYCVY, e10.getMessage());
            mY3jR.onError(null);
        }
    }

    public void uTIfLNK0(boolean z10) {
        ZTkvew3.oFBLnx7(z10);
    }

    public void uYRSwDm(boolean z10) {
        Zj.GU39Hcg.mTWLV().rtsRj().oZ7qYn(this.eszJ2B0a, z10);
    }

    public final void zDWsfFRp() {
        oZ7qYn(this.eszJ2B0a.getApplicationContext()).wtGiK9b("profile_sf_cache", "", false);
    }

    public final void zPJpxWz() {
        qLLw0g(false);
        uYRSwDm(false);
        q1ORKN(true);
        uTIfLNK0(false);
    }

    @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg
    public void eLbhX59K(GU39Hcg.AAnYcst aAnYcst, String str, String str2) {
    }

    @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg
    public void aXYSYCVY(List list, GU39Hcg.MY3jR mY3jR, String str, String str2) {
    }

    @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg
    public void eszJ2B0a(List list, GU39Hcg.MY3jR mY3jR, String str, String str2) {
    }
}
