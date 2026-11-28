package net.one97.paytm.upi.transaction.mandate.deeplink;

import Bo.AAnYcst;
import Bo.MY3jR;
import Hj.LNd998w;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.transaction.mandate.confirmation.activity.MandateConfirmationDetailActivity;
import net.one97.paytm.upi.transaction.mandate.deeplink.UpiMandateDeepLinkActivity;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p573so.RFQ3AA8;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001c\u0010\u0003J)\u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u001f\u0010(\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b+\u0010\u0017R\u0016\u0010-\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010/R\u0014\u00101\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010,R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u0010:\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u00109R\u0014\u0010=\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u00109R!\u0010B\u001a\b\u0012\u0004\u0012\u00020\b0>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b8\u0010A¨\u0006C"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/deeplink/UpiMandateDeepLinkActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "ldrPnFf5", "Landroid/net/Uri;", "uri", "", "njNibPNp", "(Landroid/net/Uri;)Ljava/lang/String;", "LBo/AAnYcst;", "mandateIntentModel", "ytgMq", "(LBo/AAnYcst;)V", "Landroid/content/Context;", "context", "xnFvJEz", "(Landroid/content/Context;)V", "qLTwSRg", "i2VlO", "message", "fdmP9GD", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "gmzPK", "nimiGA", "applicationContext", "vo5p9AUA", "(LBo/AAnYcst;Landroid/content/Context;)V", "customMessage", "sRtu3PUY", "I", "isMandateH5FlowCount", "", "Z", "isMandateFlow", "LOGIN_REQUEST_CODE", "zYD7SXW6", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "xINpNt2d", "Ljava/lang/String;", "IPO_FETCH_VALUE_KEY", "IPO_PURPOSE_VALUE", "vskcqLTQ", "IPO_MCC_VALUE", "", "pz7TsV", "Lkotlin/Lazy;", "()Ljava/util/List;", "IPO_VPA_LIST", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiMandateDeepLinkActivity extends PaytmActivity {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isMandateFlow;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Uri uri;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int isMandateH5FlowCount = -1;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int LOGIN_REQUEST_CODE = 3;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String IPO_FETCH_VALUE_KEY = "mt_ipo_vpa_prefix_android";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String IPO_PURPOSE_VALUE = WebLogin.RESPONSE_CODE_SUCCESS;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final String IPO_MCC_VALUE = "6211";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy IPO_VPA_LIST = LazyKt.lazy(new Function0() { // from class: Ko.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiMandateDeepLinkActivity.kbvYIwF(this.njNibPNp);
        }
    });

    private final void i2VlO() {
        ldrPnFf5();
    }

    public static final List kbvYIwF(UpiMandateDeepLinkActivity upiMandateDeepLinkActivity) {
        String strQLLw0g = QChIE25g.zDWsfFRp().ivfTYNl().qLLw0g(upiMandateDeepLinkActivity.IPO_FETCH_VALUE_KEY, "");
        Intrinsics.checkNotNull(strQLLw0g);
        return StringsKt.split$default((CharSequence) strQLLw0g, new String[]{","}, false, 0, 6, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    private final void ldrPnFf5() {
        AAnYcst aAnYcst;
        String queryParameter;
        String str;
        boolean z10;
        Uri uri = this.uri;
        if (uri != null) {
            String queryParameter2 = uri != null ? uri.getQueryParameter("purpose") : null;
            Uri uri2 = this.uri;
            String queryParameter3 = uri2 != null ? uri2.getQueryParameter("mc") : null;
            Uri uri3 = this.uri;
            String queryParameter4 = uri3 != null ? uri3.getQueryParameter("pa") : null;
            Uri uri4 = this.uri;
            String queryParameter5 = uri4 != null ? uri4.getQueryParameter("url") : null;
            if (queryParameter5 == null || queryParameter5.length() == 0) {
                Uri uri5 = this.uri;
                if (uri5 != null) {
                    queryParameter = uri5.getQueryParameter("refUrl");
                    str = queryParameter;
                } else {
                    str = null;
                }
            } else {
                Uri uri6 = this.uri;
                if (uri6 != null) {
                    queryParameter = uri6.getQueryParameter("url");
                    str = queryParameter;
                } else {
                    str = null;
                }
            }
            if (queryParameter4 != null) {
                Iterator it2 = xINpNt2d().iterator();
                z10 = false;
                while (it2.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) queryParameter4, (CharSequence) it2.next(), false, 2, (Object) null)) {
                        z10 = true;
                    }
                }
            } else {
                z10 = false;
            }
            String queryParameter6 = uri.getQueryParameter("pn");
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            String strValueOf = String.valueOf(upiUtilsKT.zlPyDfl(uri.getQueryParameter("am")));
            String queryParameter7 = uri.getQueryParameter("validitystart");
            String queryParameter8 = uri.getQueryParameter("validityend");
            String queryParameter9 = uri.getQueryParameter("mn");
            String queryParameter10 = uri.getQueryParameter("tn");
            String queryParameter11 = uri.getQueryParameter("amrule");
            String queryParameter12 = uri.getQueryParameter("recur");
            String queryParameter13 = uri.getQueryParameter("recurvalue");
            String str2 = queryParameter13 == null ? "" : queryParameter13;
            String queryParameter14 = uri.getQueryParameter("recurtype");
            String str3 = queryParameter14 == null ? "" : queryParameter14;
            String queryParameter15 = uri.getQueryParameter("tr");
            String str4 = queryParameter2 == null ? "" : queryParameter2;
            String str5 = queryParameter4;
            MY3jR mY3jR = new MY3jR(uri.getQueryParameter("mam"), uri.getQueryParameter(SFMiYa.INTENT_QUERY), uri.getQueryParameter("QRexpire"), uri.getQueryParameter("QRts"));
            String str6 = (queryParameter2 == null || queryParameter3 == null || str5 == null || !queryParameter2.equals(this.IPO_PURPOSE_VALUE) || !queryParameter3.equals(this.IPO_MCC_VALUE) || !z10) ? null : "Y";
            String strValueOf2 = String.valueOf(upiUtilsKT.zlPyDfl(uri.getQueryParameter("mam")));
            String strNjNibPNp = njNibPNp(uri);
            String queryParameter16 = uri.getQueryParameter(SFMiYa.EDC_TID);
            String queryParameter17 = uri.getQueryParameter("Rev");
            String str7 = queryParameter17 == null ? "Y" : queryParameter17;
            Uri uri7 = this.uri;
            AAnYcst aAnYcst2 = new AAnYcst(str5, queryParameter6, strValueOf, queryParameter7, queryParameter8, queryParameter9, queryParameter10, queryParameter11, queryParameter12, str2, str3, queryParameter15, queryParameter3, str, str4, null, null, mY3jR, null, null, null, str6, null, null, null, strValueOf2, strNjNibPNp, SDKConstants.P2M, queryParameter16, null, null, false, str7, uri7 != null ? uri7.toString() : null, null, true, "", 10321920, 4, null);
            ytgMq(aAnYcst2);
            aAnYcst = aAnYcst2;
        } else {
            aAnYcst = null;
        }
        if (!Lx1jI.ywA25jds(getApplicationContext())) {
            qLTwSRg();
            return;
        }
        fdmP9GD("uri -> " + this.uri);
        Uri uri8 = this.uri;
        if (uri8 == null || !StringsKt.contains$default((CharSequence) String.valueOf(uri8), (CharSequence) SDKConstants.DEEP_LINK_UPI_MANDATE_QUERY, false, 2, (Object) null)) {
            Uri uri9 = this.uri;
            if (uri9 != null) {
                StringsKt.contains$default((CharSequence) String.valueOf(uri9), (CharSequence) "upi://collect", false, 2, (Object) null);
                return;
            }
            return;
        }
        if (aAnYcst == null) {
            fdmP9GD("mandateIntentModel is null");
            return;
        }
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        vo5p9AUA(aAnYcst, applicationContext);
    }

    private final String njNibPNp(Uri uri) {
        return UpiUtilsKT.eszJ2B0a.zlPyDfl(uri.getQueryParameter("am")) > ((double) UpiGTMLoader.pv6OM().jQ1un5PA()) ? "Y" : "N";
    }

    private final void qLTwSRg() {
        QChIE25g.zDWsfFRp().ivfTYNl().dhljW(this.LOGIN_REQUEST_CODE, this, true);
    }

    private final List xINpNt2d() {
        return (List) this.IPO_VPA_LIST.getValue();
    }

    private final void xnFvJEz(Context context) {
        if (context != null) {
            try {
                Object systemService = context.getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
                if (appTasks == null || appTasks.size() <= 0) {
                    return;
                }
                appTasks.get(0).finishAndRemoveTask();
                fdmP9GD("UpiMandateDeepLinkActivity --> openAndCloseDummyDeepLinkActivity task size " + appTasks.size());
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
    }

    public final void gmzPK() {
        finishAndRemoveTask();
    }

    public final void nimiGA() throws IllegalAccessException {
        String string;
        String authority;
        if (getIntent() != null) {
            Uri data = getIntent().getData();
            this.uri = data;
            Boolean boolValueOf = null;
            sRtu3PUY(data != null ? data.toString() : null);
            Uri uri = this.uri;
            if (uri != null) {
                if (!StringsKt.equals((uri == null || (authority = uri.getAuthority()) == null) ? null : StringsKt.trim((CharSequence) authority).toString(), "pay", true)) {
                    Uri uri2 = this.uri;
                    if (uri2 != null && (string = uri2.toString()) != null) {
                        boolValueOf = Boolean.valueOf(StringsKt.contains$default((CharSequence) string, (CharSequence) SDKConstants.DEEP_LINK_UPI_QUERY, false, 2, (Object) null));
                    }
                    Intrinsics.checkNotNull(boolValueOf);
                    if (!boolValueOf.booleanValue()) {
                        return;
                    }
                }
                throw new IllegalAccessException("Deep Link not supported");
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.LOGIN_REQUEST_CODE) {
            if (resultCode == -1) {
                i2VlO();
            } else {
                finish();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(net.one97.paytm.upi.SFMiYa.activity_deeplink);
        if (Build.VERSION.SDK_INT == 26) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(1);
        }
        try {
            nimiGA();
            ldrPnFf5();
        } catch (Exception e10) {
            try {
                if (e10 instanceof IllegalAccessException) {
                    try {
                        Toast.makeText(this, getString(Gyx10a.wrong_deep_link_mandate), 0).show();
                    } catch (Exception unused) {
                        gmzPK();
                    }
                }
            } finally {
                gmzPK();
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        int i10 = this.isMandateH5FlowCount;
        if (i10 >= 1) {
            finish();
            this.isMandateH5FlowCount = -1;
            this.isMandateFlow = false;
        } else if (this.isMandateFlow) {
            this.isMandateH5FlowCount = i10 + 1;
        }
    }

    public final void sRtu3PUY(String customMessage) {
        if (customMessage == null || StringsKt.isBlank(customMessage)) {
            return;
        }
        QChIE25g.zDWsfFRp().ivfTYNl().sMxPLer(this, customMessage, "upimandate_deeplink_activity", "upimandate_deeplink_uri");
    }

    public final void vo5p9AUA(AAnYcst mandateIntentModel, Context applicationContext) {
        fdmP9GD("checkMandateIntentRequest()");
        xnFvJEz(applicationContext);
        if (UpiGTMLoader.pv6OM().sTQ00MK()) {
            if (UpiGTMLoader.pv6OM().hE6Cgm()) {
                QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(this, String.valueOf(this.uri), UpiGTMLoader.pv6OM().pIeOLUO0());
                finish();
                return;
            } else {
                QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(this, String.valueOf(this.uri), UpiGTMLoader.pv6OM().cNOKsX());
                this.isMandateFlow = true;
                this.isMandateH5FlowCount++;
                return;
            }
        }
        Long lOqgjooY = QChIE25g.zDWsfFRp().ivfTYNl().oqgjooY();
        getIntent().setFlags(33554432);
        MandateConfirmationDetailActivity.Companion companion = MandateConfirmationDetailActivity.INSTANCE;
        Oo.MY3jR.C0149MY3jR c0149MY3jR = new Oo.MY3jR.C0149MY3jR(this, mandateIntentModel, true);
        LNd998w lNd998w = LNd998w.INTENT;
        Intrinsics.checkNotNull(lOqgjooY);
        companion.eszJ2B0a(c0149MY3jR, lNd998w, lOqgjooY.longValue(), RFQ3AA8.MY3jR.INSTANCE);
        finish();
    }

    private final void ytgMq(AAnYcst mandateIntentModel) {
        String strValueOf = String.valueOf(Lx1jI.ywA25jds(this));
        String payeeVpa = mandateIntentModel.getPayeeVpa();
        if (payeeVpa == null) {
            payeeVpa = "";
        }
        String amount = mandateIntentModel.getAmount();
        Qq2TyU2J.zDWsfFRp(this, "/Automatic_Payment_Intent_Creation", "deeplink_opened", tqdchUKWAvwgVj.TIVujHEzp, strValueOf, "", payeeVpa, amount, "", "TPAP_UPI");
    }

    private final void fdmP9GD(String message) {
    }
}
