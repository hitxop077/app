package net.one97.paytm.pluginupi.common.utils;

import android.content.Context;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Kuh1mAB7 implements UjGBKKw {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            O0DWnU.eszJ2B0a("UPI_AVAIL", "resetUpiAvailabilityData getUpiAvailability onSuccess");
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            O0DWnU.eszJ2B0a("UPI_AVAIL", "resetUpiAvailabilityData getUpiAvailability onError");
        }
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public List aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("upi_plugin_onboarded_psp_name", "", false);
        String str = strBsO5Vo != null ? strBsO5Vo : "";
        try {
            if (str.length() <= 0) {
                return CollectionsKt.emptyList();
            }
            Object objFromJson = new Gson().fromJson(str, (Type) List.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void bsO5Vo(Context context, List pspList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pspList, "pspList");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstELbhX59K = mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH);
        List listFilterNotNull = CollectionsKt.filterNotNull(pspList);
        aAnYcstELbhX59K.wtGiK9b("upi_plugin_onboarded_psp_name", !listFilterNotNull.isEmpty() ? new Gson().toJson(listFilterNotNull) : "", false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean c1pvtY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("upi_plugin_onboarded_credit_block", false, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public List dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List listAXYSYCVY = aXYSYCVY(context);
        return listAXYSYCVY.contains("paytm") ? CollectionsKt.minus(listAXYSYCVY, "paytm") : listAXYSYCVY;
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean eImdmIyv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
        O0DWnU.eszJ2B0a("UPI_AVAIL", "isUpiUser called :: isAvailabilityFetchedFromServer = " + mY3jR.aXYSYCVY(context, null).pXVfQS());
        if (!mY3jR.aXYSYCVY(context, null).pXVfQS()) {
            jdF33N(context);
        }
        QLaNltKD.MY3jR mY3jR2 = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR2.eLbhX59K(applicationContext, mY3jR2.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("upi_plugin_is_upi_user", false, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void eLbhX59K(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("masterKey", z10, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean eTQUrp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !eImdmIyv(context);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (jAM6dcNA(context)) {
            jdF33N(context);
        }
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("upi_plugin_is_mpin_set", false, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("upi_plugin_circle_secondary_user", false, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean jAM6dcNA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("upi_plugin_is_upi_availability_cache_dirty", false, false);
    }

    public final void jdF33N(Context context) {
        if (p497q7.LNd998w.iQPti(context)) {
            O0DWnU.eszJ2B0a("UPI_AVAIL", "resetUpiAvailabilityData called");
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.aXYSYCVY(context, null).uTIfLNK0(new MY3jR(), "", "");
        }
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean mK94T(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (jAM6dcNA(context)) {
            jdF33N(context);
        }
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("upi_plugin_is_bank_account_added", false, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void mTWLV(Context context, List pspList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pspList, "pspList");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("upi_circle_psp_list", new Gson().toJson(pspList), false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean n84TFkA9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("upi_plugin_circle_vpa_exists", false, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean nyeBEo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !eImdmIyv(context);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void oZ7qYn(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("upi_plugin_is_upi_user", z10, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).dUI84("is_upi_user", false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void oyaOvpOs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Vj.MY3jR.rjljd6i(context, Vj.MY3jR.aXYSYCVY(context, null)).dUI84();
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean q1ORKN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("is_upi_user", false, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean qLLw0g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("masterKey", false, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void rJCQt16(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("upi_plugin_circle_secondary_user", z10, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public List rjljd6i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("upi_plugin_psp_list", "", false);
        String str = strBsO5Vo != null ? strBsO5Vo : "";
        if (str.length() <= 0) {
            return CollectionsKt.emptyList();
        }
        Object objFromJson = new Gson().fromJson(str, (Type) List.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (List) objFromJson;
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void rtsRj(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("lite_onboard_eligible", z10, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void sMxPLer(Context context, List pspList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pspList, "pspList");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("upi_plugin_psp_list", new Gson().toJson(pspList), false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void uTIfLNK0(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("upi_plugin_is_mpin_set", z10, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public List uYRSwDm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("upi_circle_psp_list", "", false);
        String str = strBsO5Vo != null ? strBsO5Vo : "";
        if (str.length() <= 0) {
            return CollectionsKt.emptyList();
        }
        Object objFromJson = new Gson().fromJson(str, (Type) List.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (List) objFromJson;
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void wtGiK9b(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("upi_plugin_onboarded_credit_block", z10, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void yxejkub(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("upi_plugin_is_bank_account_added", z10, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public void zDWsfFRp(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("upi_plugin_circle_vpa_exists", z10, false);
    }

    @Override // net.one97.paytm.pluginupi.common.utils.UjGBKKw
    public boolean zPJpxWz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (jAM6dcNA(context)) {
            jdF33N(context);
        }
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("lite_onboard_eligible", false, false);
    }
}
