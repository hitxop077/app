package p258ic;

import C6.AAnYcst;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.bank.bankutil.ValidatePasscode;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.CPitRVD;
import p497q7.Bv3FS;
import p497q7.LNd998w;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final String aXYSYCVY(String mainUrl, boolean... isICA) {
        Intrinsics.checkNotNullParameter(mainUrl, "mainUrl");
        Intrinsics.checkNotNullParameter(isICA, "isICA");
        CJRJarvisApplication.INSTANCE.aXYSYCVY();
        if (!TextUtils.isEmpty(mainUrl)) {
            mainUrl = StringsKt.contains$default((CharSequence) mainUrl, (CharSequence) "product.paytmbank.com", false, 2, (Object) null) ? StringsKt.replace$default(mainUrl, "product.paytmbank.com", "veneer.paytmbank.com", false, 4, (Object) null) : StringsKt.replace$default(mainUrl, "product-ite.paytmbank.com", "veneer-ite.paytmbank.com", false, 4, (Object) null);
        }
        if (!(isICA.length > 0 ? isICA[0] : false) || TextUtils.isEmpty(mainUrl)) {
            return mainUrl;
        }
        if (StringsKt.contains$default((CharSequence) mainUrl, (CharSequence) "?", false, 2, (Object) null)) {
            return mainUrl + "&accType=ICA";
        }
        return mainUrl + "?accType=ICA";
    }

    public final void dUI84(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).eImdmIyv(BankSharedPrefs.KEY_IS_PASSCODE_SET, z10, true);
    }

    public final AAnYcst eLbhX59K(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z10) {
            CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return mY3jR.aXYSYCVY(applicationContext);
        }
        AAnYcst.MY3jR mY3jR2 = AAnYcst.aXYSYCVY;
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        return mY3jR2.dUI84(applicationContext2, CJRCommonNetworkCall.VerticalId.PAYMENTSBANK, U080F.PPB_ICA);
    }

    public final CJRCommonNetworkCall eszJ2B0a(Context context, PaytmCommonApiListener listener, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing, String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        HashMap map = new HashMap();
        map.put("Authorization", LNd998w.d3penA(context));
        map.put("Content-Type", "application/json");
        map.put("client", "ANDROID");
        map.put("User-Agent", "B2C_ANDROID");
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("passcodeExistsURL");
        if (!URLUtil.isValidUrl(strMO2eijT)) {
            return null;
        }
        return new CJRCommonNetworkCallBuilder().setUrl(strMO2eijT + Bv3FS.eLbhX59K(context, false)).setRequestHeaders(map).setType(CJRCommonNetworkCall.MethodType.GET).setVerticalId(verticalId).setContext(context).setUserFacing(userFacing).setPaytmCommonApiListener(listener).setModel(new ValidatePasscode()).setShouldSkipCache(true).setScreenName(screenName).build();
    }

    public final void ivfTYNl(Context context, String bankType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bankType, "bankType");
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).wtGiK9b(BankSharedPrefs.KEY_BANK_TYPE, bankType, true);
    }

    public final void osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        eLbhX59K(applicationContext, false).eTQUrp(BankSharedPrefs.KEY_ACC_STATUS, 3, true);
    }

    public final void zDWsfFRp(Context appContext, int i10) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = appContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        if (i10 == net.one97.paytm.utils.MY3jR.NOT_APPLIED.getNumVal()) {
            aAnYcstAXYSYCVY.eTQUrp(BankSharedPrefs.KEY_ACC_STATUS, 1, true);
        } else if (i10 == net.one97.paytm.utils.MY3jR.PROCESSING.getNumVal()) {
            aAnYcstAXYSYCVY.eTQUrp(BankSharedPrefs.KEY_ACC_STATUS, 2, true);
        } else if (i10 == net.one97.paytm.utils.MY3jR.ISSUED.getNumVal()) {
            aAnYcstAXYSYCVY.eTQUrp(BankSharedPrefs.KEY_ACC_STATUS, 3, true);
        }
    }
}
