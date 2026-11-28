package net.one97.paytm.pluginupi.common.repository.local;

import Mj.UpiBankPspDetail;
import Mj.UpiLrnDetails;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import Mj.UpiVpaDetails;
import Zj.GU39Hcg;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.GMtmhHQ;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.UjGBKKw;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import p497q7.U080F;
import p539rk.W7Cnq5;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class N1vNRFSd {
    public static volatile N1vNRFSd ivfTYNl;
    public final HashMap aXYSYCVY;
    public final Context eszJ2B0a;
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a(Context context) {
            N1vNRFSd n1vNRFSd;
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            N1vNRFSd n1vNRFSd2 = N1vNRFSd.ivfTYNl;
            if (n1vNRFSd2 != null) {
                return n1vNRFSd2;
            }
            synchronized (this) {
                n1vNRFSd = N1vNRFSd.ivfTYNl;
                if (n1vNRFSd == null) {
                    Intrinsics.checkNotNull(applicationContext);
                    n1vNRFSd = new N1vNRFSd(applicationContext, null);
                    N1vNRFSd.ivfTYNl = n1vNRFSd;
                }
            }
            return n1vNRFSd;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ N1vNRFSd(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final void f4bPf(W7Cnq5 w7Cnq5, String str, final N1vNRFSd n1vNRFSd, final Gj.AAnYcst aAnYcst) {
        final boolean zM7KrVcu = w7Cnq5 != null ? w7Cnq5.m7KrVcu(str) : false;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.pluginupi.common.repository.local.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.myMyVU(zM7KrVcu, n1vNRFSd, aAnYcst);
            }
        });
    }

    public static /* synthetic */ void oZ7qYn(N1vNRFSd n1vNRFSd, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        n1vNRFSd.dUI84(z10, str);
    }

    public static final void uYRSwDm(W7Cnq5 w7Cnq5, String str, final N1vNRFSd n1vNRFSd, final Gj.AAnYcst aAnYcst) {
        final String str2 = "";
        if (w7Cnq5 != null) {
            try {
                String strUYRSwDm = w7Cnq5.uYRSwDm(str);
                if (strUYRSwDm != null) {
                    str2 = strUYRSwDm;
                }
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.pluginupi.common.repository.local.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.yxejkub(str2, n1vNRFSd, aAnYcst);
            }
        });
    }

    public static final void yxejkub(String str, N1vNRFSd n1vNRFSd, Gj.AAnYcst aAnYcst) {
        if (TextUtils.isEmpty(str)) {
            Qq2TyU2J.aXYSYCVY(n1vNRFSd.eszJ2B0a, "upi_onb_v1", "get_challenge_response_failure", "app_CL_error", "", "", "/upi_onb_device_binding_process", "paytm");
        } else {
            Qq2TyU2J.aXYSYCVY(n1vNRFSd.eszJ2B0a, "upi_onb_v1", "get_challenge_response_success", "", "", "", "/upi_onb_device_binding_process", "paytm");
        }
        aAnYcst.aXYSYCVY(str);
    }

    public final boolean aNB31q(SFMiYa sFMiYa) {
        ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts;
        UpiBankPspDetail pspLinkedAccount;
        UpiBankPspDetail pspLinkedAccount2;
        UpiBankPspDetail pspLinkedAccount3;
        if (sFMiYa instanceof UpiMultiPspProfileResponse) {
            UpiMultiPspProfileResponse u080f = (UpiMultiPspProfileResponse) sFMiYa;
            boolean z10 = true;
            if (StringsKt.equals(u080f.getStatus(), "SUCCESS", true) && StringsKt.equals("0", u080f.getRespCode(), true)) {
                UpiRespDetails upiRespDetails = u080f.getUpiRespDetails();
                UpiProfileDetail upiProfileDetail = upiRespDetails != null ? upiRespDetails.getUpiProfileDetail() : null;
                ArrayList<UpiVpaDetails> upiVpaDetails = upiProfileDetail != null ? upiProfileDetail.getUpiVpaDetails() : null;
                ArrayList arrayList = new ArrayList();
                if (upiVpaDetails != null) {
                    Iterator<UpiVpaDetails> it2 = upiVpaDetails.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        UpiVpaDetails next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        UpiVpaDetails jmXmcSi = next;
                        String defaultAccRefId = jmXmcSi.getDefaultAccRefId();
                        if (defaultAccRefId == null) {
                            defaultAccRefId = "";
                        }
                        UpiSinglePspBankAccount singlePspInstrumentByAccRefId = upiProfileDetail.getSinglePspInstrumentByAccRefId(defaultAccRefId);
                        if (upiProfileDetail.getUpiMultiPspBankAccounts() != null && upiProfileDetail.getUpiMultiPspBankAccounts().size() > 0 && Intrinsics.areEqual(jmXmcSi.isPrimary(), Boolean.TRUE)) {
                            String defaultAccRefId2 = jmXmcSi.getDefaultAccRefId();
                            UpiSinglePspBankAccount singlePspInstrumentByAccRefId2 = upiProfileDetail.getSinglePspInstrumentByAccRefId(defaultAccRefId2 != null ? defaultAccRefId2 : "");
                            if (singlePspInstrumentByAccRefId2 != null) {
                                ZTkvew3.oqgjooY(this.eszJ2B0a, singlePspInstrumentByAccRefId2);
                                ZTkvew3.htsFy(this.eszJ2B0a, singlePspInstrumentByAccRefId2);
                            }
                        }
                        if (!TextUtils.isEmpty(jmXmcSi.getName())) {
                            GMtmhHQ gMtmhHQ = new GMtmhHQ();
                            gMtmhHQ.setVpa(jmXmcSi.getName());
                            gMtmhHQ.setAccountNum(singlePspInstrumentByAccRefId != null ? singlePspInstrumentByAccRefId.getDerivedAccRefId() : null);
                            gMtmhHQ.setBankName(singlePspInstrumentByAccRefId != null ? singlePspInstrumentByAccRefId.getName() : null);
                            gMtmhHQ.setIsMpinSet((singlePspInstrumentByAccRefId == null || (pspLinkedAccount3 = singlePspInstrumentByAccRefId.getPspLinkedAccount()) == null) ? false : pspLinkedAccount3.isMpinSet());
                            Boolean boolIsPrimary = jmXmcSi.isPrimary();
                            gMtmhHQ.setPrimaryVpa(boolIsPrimary != null ? boolIsPrimary.booleanValue() : false);
                            if (((singlePspInstrumentByAccRefId == null || (pspLinkedAccount2 = singlePspInstrumentByAccRefId.getPspLinkedAccount()) == null) ? null : pspLinkedAccount2.getUpiCredsAllowed()) != null) {
                                gMtmhHQ.setBankCredsAllowed((singlePspInstrumentByAccRefId == null || (pspLinkedAccount = singlePspInstrumentByAccRefId.getPspLinkedAccount()) == null) ? null : pspLinkedAccount.getUpiCredsAllowed());
                            }
                            arrayList.add(gMtmhHQ);
                        }
                    }
                }
                if (upiProfileDetail != null && (upiMultiPspBankAccounts = upiProfileDetail.getUpiMultiPspBankAccounts()) != null) {
                    Iterator<UpiMultiPspBankAccount> it3 = upiMultiPspBankAccounts.iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        UpiMultiPspBankAccount next2 = it3.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        UpiMultiPspBankAccount sFMiYa2 = next2;
                        this.aXYSYCVY.put(sFMiYa2.getPrefferedAccRefId(), sFMiYa2);
                    }
                }
                UpiLrnDetails upiLrnDetails = upiProfileDetail != null ? upiProfileDetail.getUpiLrnDetails() : null;
                VVpVRy.m7KrVcu(this.eszJ2B0a, upiLrnDetails != null ? upiLrnDetails.getAccRefId() : null);
                O0DWnU.eszJ2B0a("AccRefIdMap", new GsonBuilder().setPrettyPrinting().create().toJson(this.aXYSYCVY));
                if (arrayList.size() > 0) {
                    String json = new Gson().toJson(arrayList);
                    QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
                    Context applicationContext = this.eszJ2B0a.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    mY3jR.aXYSYCVY(applicationContext).wtGiK9b("upi_plugin_vpa_info", json, false);
                } else {
                    z10 = false;
                }
                String json2 = new Gson().toJson(sFMiYa);
                O0DWnU.eszJ2B0a("UPI_PROFILE", "PROFILE DATA SAVED");
                QLaNltKD.MY3jR mY3jR2 = QLaNltKD.eszJ2B0a;
                Context applicationContext2 = this.eszJ2B0a.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                mY3jR2.aXYSYCVY(applicationContext2).wtGiK9b("upi_plugin_profile_info", json2, false);
                return z10;
            }
        }
        return false;
    }

    public final void akPTh9t(boolean z10) {
        UjGBKKw ujGBKKwRtsRj = GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ujGBKKwRtsRj.oZ7qYn(applicationContext, z10);
    }

    public final int bsO5Vo() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rJCQt16("upi_plugin_multi_bank_linking_count", 0, true);
    }

    public final void bzHsCEa(boolean z10) {
        UjGBKKw ujGBKKwRtsRj = GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ujGBKKwRtsRj.uTIfLNK0(applicationContext, z10);
    }

    public final int c1pvtY() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rJCQt16("upi_plugin_pref_key_onboard_changed_count", 0, true);
    }

    public final boolean ceTXybVl() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (!mY3jR.aXYSYCVY(applicationContext).qLLw0g("upi_plugin_lib_2_1_token", false, true)) {
            return true;
        }
        long jNyeBEo = nyeBEo();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Date date = new Date(jNyeBEo);
        Date date2 = new Date(jCurrentTimeMillis);
        O0DWnU.eszJ2B0a("UpiPluginCommonLocalRepository", "from " + date + " toDate " + date2);
        int iZPJpxWz = Gyx10a.eszJ2B0a.zPJpxWz(date, date2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("days ");
        sb2.append(iZPJpxWz);
        O0DWnU.eszJ2B0a("UpiRegistrationRepository", sb2.toString());
        int iP9kPGd = UpiGTMLoader.pv6OM().p9kPGd();
        O0DWnU.eszJ2B0a("UpiPluginCommonLocalRepository", "expiryDays " + iP9kPGd);
        return iZPJpxWz > iP9kPGd;
    }

    public final void d3penA(final Gj.AAnYcst callback, final W7Cnq5 w7Cnq5, final String str) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        new Thread(new Runnable() { // from class: net.one97.paytm.pluginupi.common.repository.local.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.f4bPf(w7Cnq5, str, this, callback);
            }
        }).start();
    }

    public final void dUI84(boolean z10, String str) {
        if (z10) {
            p746yj.MY3jR.eszJ2B0a.eLbhX59K(this.eszJ2B0a, str);
        }
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_lib_2_1_list_keys", true);
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_list_keys_response", true);
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_list_keys_creation_time", true);
    }

    public final SFMiYa eImdmIyv() {
        try {
            QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
            Context applicationContext = this.eszJ2B0a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            String strBsO5Vo = mY3jR.aXYSYCVY(applicationContext).bsO5Vo("upi_plugin_profile_info", "", false);
            if (Intrinsics.areEqual(strBsO5Vo, "")) {
                strBsO5Vo = null;
            }
            return (SFMiYa) new Gson().fromJson(strBsO5Vo, UpiMultiPspProfileResponse.class);
        } catch (Exception e10) {
            O0DWnU.aXYSYCVY("UpiPluginCommonLocalRepository", e10.getMessage());
            return null;
        }
    }

    public final String eTQUrp() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.aXYSYCVY(applicationContext).bsO5Vo("upi_plugin_common_token", "", true);
        if (Intrinsics.areEqual(strBsO5Vo, "")) {
            return null;
        }
        return strBsO5Vo;
    }

    public final boolean egsKh() {
        try {
            QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
            Context applicationContext = this.eszJ2B0a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return mY3jR.aXYSYCVY(applicationContext).dUI84("upi_plugin_profile_info", false);
        } catch (Exception unused) {
            return false;
        }
    }

    public final void fIz14cTt(int i10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).eTQUrp("upi_plugin_pref_key__avail_onboarded_changed_count", i10, true);
    }

    public final boolean fk0tr() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).dUI84("upi_plugin_pref_key_lite_auto_pay_threshold", true);
    }

    public final boolean gA0EO() {
        int iUm2Aw = UpiGTMLoader.pv6OM().um2Aw();
        if (iUm2Aw <= 0) {
            return false;
        }
        int iZPJpxWz = Gyx10a.eszJ2B0a.zPJpxWz(new Date(rtsRj()), new Date(System.currentTimeMillis()));
        O0DWnU.eszJ2B0a("UpiPluginCommonLocalRepository", "listKeys days " + iZPJpxWz + " expiryDays " + iUm2Aw);
        return iZPJpxWz > iUm2Aw;
    }

    public final void gOqrBax(String str) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        C6.AAnYcst aAnYcstDUI84 = C6.AAnYcst.aXYSYCVY.dUI84(this.eszJ2B0a, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
        if (str != null) {
            aAnYcstDUI84.wtGiK9b("upi_plugin_pref_key_lite_auto_pay_threshold", str, true);
            aAnYcstAXYSYCVY.wtGiK9b("upi_plugin_pref_key_lite_auto_pay_threshold", str, true);
        } else {
            aAnYcstDUI84.oZ7qYn("upi_plugin_pref_key_lite_auto_pay_threshold", true);
            aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_pref_key_lite_auto_pay_threshold", true);
        }
    }

    public final void hOK23P5(boolean z10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).eImdmIyv("upi_plugin_pref_key_is_lite_auto_pay_call_needed", z10, true);
    }

    public final boolean jAM6dcNA() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).qLLw0g("upi_plugin_pref_key_is_lite_auto_pay_call_needed", false, true);
    }

    public final void jNLC3lHE(int i10, long j10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        aAnYcstAXYSYCVY.eTQUrp("upi_plugin_multi_bank_linking_count", i10, true);
        aAnYcstAXYSYCVY.nyeBEo("upi_plugin_days_for_multi_bank_link", j10, true);
    }

    public final boolean jdF33N() {
        UjGBKKw ujGBKKwRtsRj = GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return ujGBKKwRtsRj.mK94T(applicationContext);
    }

    public final void kOOHmYh(int i10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).eTQUrp("upi_plugin_pref_key_onboard_changed_count", i10, true);
    }

    public final void m7KrVcu(int i10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).eTQUrp("upi_plugin_pref_key_deb_changed_count", i10, true);
    }

    public final void mK94T(JQAVH callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
            Context applicationContext = this.eszJ2B0a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            String strBsO5Vo = mY3jR.aXYSYCVY(applicationContext).bsO5Vo("upi_plugin_profile_info", "", false);
            if (Intrinsics.areEqual(strBsO5Vo, "")) {
                strBsO5Vo = null;
            }
            callback.eszJ2B0a((SFMiYa) new Gson().fromJson(strBsO5Vo, UpiMultiPspProfileResponse.class));
        } catch (Exception e10) {
            O0DWnU.aXYSYCVY("UpiPluginCommonLocalRepository", e10.getMessage());
            callback.onError(null);
        }
    }

    public final int mTWLV() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rJCQt16("upi_plugin_pref_key_deb_changed_count", 0, true);
    }

    public final String n84TFkA9() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).bsO5Vo("upi_plugin_pref_key_lite_auto_pay_threshold", null, true);
    }

    public final long nyeBEo() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rtsRj("upi_plugin_token_creation_time", 0L, true);
    }

    public final String oyaOvpOs() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        if (!aAnYcstAXYSYCVY.qLLw0g("upi_plugin_lib_2_1_list_keys", false, true)) {
            return null;
        }
        String strBsO5Vo = aAnYcstAXYSYCVY.bsO5Vo("upi_plugin_list_keys_response", "", true);
        if (TextUtils.isEmpty(strBsO5Vo)) {
            return null;
        }
        return strBsO5Vo;
    }

    public final int q1ORKN() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rJCQt16("upi_plugin_pref_key_avail_preffered_changed_count", 0, true);
    }

    public final int qLLw0g() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rJCQt16("upi_plugin_pref_key__avail_onboarded_changed_count", 0, true);
    }

    public final boolean rJCQt16() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).qLLw0g("upi_plugin_pref_key_availability_fetched", false, true);
    }

    public final void rjljd6i() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_common_token", true);
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_lib_2_1_token", true);
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_token_creation_time", true);
    }

    public final void rrOpSI(boolean z10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).eImdmIyv("upi_plugin_pref_key_availability_fetched", z10, true);
    }

    public final long rtsRj() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rtsRj("upi_plugin_list_keys_creation_time", 0L, true);
    }

    public final long sMxPLer() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rtsRj("upi_plugin_days_for_multi_bank_link", 0L, true);
    }

    public final void sVizei(int i10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).eTQUrp("upi_plugin_pref_key_avail_preffered_changed_count", i10, true);
    }

    public final void sgXstV(String str) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        aAnYcstAXYSYCVY.eImdmIyv("upi_plugin_lib_2_1_list_keys", true, true);
        O0DWnU.zDWsfFRp("UPI_PREF", ((str == null || str.length() != 0) ? "Valid" : "Invalid") + " list-keys saved");
        aAnYcstAXYSYCVY.wtGiK9b("upi_plugin_list_keys_response", str, true);
        aAnYcstAXYSYCVY.nyeBEo("upi_plugin_list_keys_creation_time", System.currentTimeMillis(), true);
    }

    public final void uTIfLNK0(final Gj.AAnYcst callback, final W7Cnq5 w7Cnq5, final String str) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        new Thread(new Runnable() { // from class: net.one97.paytm.pluginupi.common.repository.local.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.uYRSwDm(w7Cnq5, str, this, callback);
            }
        }).start();
    }

    public final void wZvYQ(boolean z10) {
        Gyx10a.eszJ2B0a.dhljW(z10);
    }

    public final boolean wtGiK9b() {
        UjGBKKw ujGBKKwRtsRj = GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return ujGBKKwRtsRj.eImdmIyv(applicationContext);
    }

    public final void ydGaB1bU(String str) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        aAnYcstAXYSYCVY.wtGiK9b("upi_plugin_common_token", str, true);
        aAnYcstAXYSYCVY.eImdmIyv("upi_plugin_lib_2_1_token", true, true);
        aAnYcstAXYSYCVY.nyeBEo("upi_plugin_token_creation_time", System.currentTimeMillis(), true);
    }

    public final void yiLiUsMh(boolean z10) {
        Gyx10a.eszJ2B0a.oqgjooY(this.eszJ2B0a, Boolean.valueOf(z10));
    }

    public final boolean z3luKc() {
        UjGBKKw ujGBKKwRtsRj = GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return ujGBKKwRtsRj.eszJ2B0a(applicationContext);
    }

    public final void zPJpxWz() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).oZ7qYn("upi_plugin_profile_info", false);
    }

    public N1vNRFSd(Context context) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = new HashMap();
    }

    public static final void myMyVU(boolean z10, N1vNRFSd n1vNRFSd, Gj.AAnYcst aAnYcst) {
        if (z10) {
            Qq2TyU2J.aXYSYCVY(n1vNRFSd.eszJ2B0a, "upi_onb_v1", "register_app_response_success", "", "", "", "/upi_onb_device_binding_process", "paytm");
        } else {
            Qq2TyU2J.aXYSYCVY(n1vNRFSd.eszJ2B0a, "upi_onb_v1", "register_app_response_failure", RMYshdd.MkiTUOdB, "", "", "/upi_onb_device_binding_process", "paytm");
        }
        aAnYcst.eszJ2B0a(z10);
    }
}
