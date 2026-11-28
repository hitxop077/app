package net.one97.paytm.upi.transaction.deeplink;

import Bo.AAnYcst;
import Bo.MY3jR;
import Hj.LNd998w;
import Mj.UpiBankPspDetail;
import Mj.UpiInternationalDetails;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.GU39Hcg;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import net.one97.paytm.upi.transaction.deeplink.UPIQRScanDeeplinkActivity;
import net.one97.paytm.upi.transaction.mandate.confirmation.activity.MandateConfirmationDetailActivity;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p573so.RFQ3AA8;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010&R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00100\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010)\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-R\"\u00106\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010&\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0014\u00108\u001a\u00020#8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u00107R\u0014\u00109\u001a\u00020#8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u00107R\u0014\u0010;\u001a\u00020#8\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u00107R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R!\u0010D\u001a\b\u0012\u0004\u0012\u00020#0@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b(\u0010CR\"\u0010I\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010E\u001a\u0004\bF\u0010\"\"\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lnet/one97/paytm/upi/transaction/deeplink/UPIQRScanDeeplinkActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "ldrPnFf5", "nhkrxQ", "xINpNt2d", "fdmP9GD", "qLTwSRg", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "checkForDeeplink", "xnFvJEz", "Landroid/net/Uri;", "uri", "LBo/AAnYcst;", "mandateIntentModel", "i2VlO", "(Landroid/net/Uri;LBo/AAnYcst;)V", "ytgMq", "(LBo/AAnYcst;)V", "", "gmzPK", "()Z", "", "njNibPNp", "(Landroid/net/Uri;)Ljava/lang/String;", "I", "LOGIN_REQUEST_CODE", "vo5p9AUA", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "getOpaqueUri", "setOpaqueUri", "opaqueUri", "zYD7SXW6", "getSource", "()I", "setSource", "(I)V", "source", "Ljava/lang/String;", "IPO_FETCH_VALUE_KEY", "IPO_PURPOSE_VALUE", "vskcqLTQ", "IPO_MCC_VALUE", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "pz7TsV", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "mUpiProfileRepo", "", "dNE3s", "Lkotlin/Lazy;", "()Ljava/util/List;", "IPO_VPA_LIST", "Z", "getProfileResponseReceived", "setProfileResponseReceived", "(Z)V", "profileResponseReceived", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UPIQRScanDeeplinkActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Uri opaqueUri;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean profileResponseReceived;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public HicDZW mUpiProfileRepo;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Uri uri;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int source;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int LOGIN_REQUEST_CODE = 3;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String IPO_FETCH_VALUE_KEY = "mt_ipo_vpa_prefix_android";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String IPO_PURPOSE_VALUE = WebLogin.RESPONSE_CODE_SUCCESS;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final String IPO_MCC_VALUE = "6211";

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy IPO_VPA_LIST = LazyKt.lazy(new Function0() { // from class: Ao.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UPIQRScanDeeplinkActivity.nimiGA(this.njNibPNp);
        }
    });

    private final void fdmP9GD() {
        ldrPnFf5();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    private final void ldrPnFf5() {
        AAnYcst aAnYcst;
        int i10;
        boolean z10;
        Object obj;
        String queryParameter;
        String str;
        boolean z11;
        Uri uri = this.uri;
        if (uri != null) {
            Intrinsics.checkNotNull(uri);
            Uri uri2 = this.uri;
            String queryParameter2 = uri2 != null ? uri2.getQueryParameter("purpose") : null;
            Uri uri3 = this.uri;
            String queryParameter3 = uri3 != null ? uri3.getQueryParameter("mc") : null;
            Uri uri4 = this.uri;
            String queryParameter4 = uri4 != null ? uri4.getQueryParameter("pa") : null;
            Uri uri5 = this.uri;
            String queryParameter5 = uri5 != null ? uri5.getQueryParameter("url") : null;
            if (queryParameter5 == null || queryParameter5.length() == 0) {
                Uri uri6 = this.uri;
                if (uri6 != null) {
                    queryParameter = uri6.getQueryParameter("refUrl");
                    str = queryParameter;
                } else {
                    str = null;
                }
            } else {
                Uri uri7 = this.uri;
                if (uri7 != null) {
                    queryParameter = uri7.getQueryParameter("url");
                    str = queryParameter;
                } else {
                    str = null;
                }
            }
            if (queryParameter4 != null) {
                Iterator it2 = vo5p9AUA().iterator();
                z11 = false;
                while (it2.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) queryParameter4, (CharSequence) it2.next(), false, 2, (Object) null)) {
                        z11 = true;
                    }
                }
            } else {
                z11 = false;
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
            if (queryParameter13 == null) {
                queryParameter13 = "";
            }
            String queryParameter14 = uri.getQueryParameter("recurtype");
            String str2 = queryParameter14 == null ? "" : queryParameter14;
            String queryParameter15 = uri.getQueryParameter("tr");
            String str3 = queryParameter2 == null ? "" : queryParameter2;
            String str4 = queryParameter4;
            boolean z12 = z11;
            MY3jR mY3jR = new MY3jR(uri.getQueryParameter("mam"), uri.getQueryParameter(SFMiYa.INTENT_QUERY), uri.getQueryParameter("QRexpire"), uri.getQueryParameter("QRts"));
            String str5 = (queryParameter2 == null || queryParameter3 == null || str4 == null || !queryParameter2.equals(this.IPO_PURPOSE_VALUE) || !queryParameter3.equals(this.IPO_MCC_VALUE) || !z12) ? null : "Y";
            String strValueOf2 = String.valueOf(upiUtilsKT.zlPyDfl(uri.getQueryParameter("mam")));
            String strNjNibPNp = njNibPNp(uri);
            String queryParameter16 = uri.getQueryParameter(SFMiYa.EDC_TID);
            String queryParameter17 = uri.getQueryParameter("Rev");
            String str6 = queryParameter17 == null ? "Y" : queryParameter17;
            Uri uri8 = this.uri;
            AAnYcst aAnYcst2 = new AAnYcst(str4, queryParameter6, strValueOf, queryParameter7, queryParameter8, queryParameter9, queryParameter10, queryParameter11, queryParameter12, queryParameter13, str2, queryParameter15, queryParameter3, str, str3, null, null, mY3jR, null, null, null, str5, null, null, null, strValueOf2, strNjNibPNp, SDKConstants.P2M, queryParameter16, null, null, true, str6, uri8 != null ? uri8.toString() : null, null, true, "", 10321920, 4, null);
            String comment = aAnYcst2.getComment();
            if (comment != null && comment.length() != 0) {
                Regex regex = new Regex("[^.A-Za-z0-9 ]");
                String comment2 = aAnYcst2.getComment();
                Intrinsics.checkNotNull(comment2);
                aAnYcst2.setComment(regex.replace(comment2, ""));
            }
            ytgMq(aAnYcst2);
            aAnYcst = aAnYcst2;
        } else {
            aAnYcst = null;
        }
        if (!Lx1jI.ywA25jds(getApplicationContext())) {
            nhkrxQ();
            return;
        }
        Uri uri9 = this.uri;
        if (uri9 != null) {
            i10 = 2;
            z10 = false;
            obj = null;
            if (StringsKt.contains$default((CharSequence) String.valueOf(uri9), (CharSequence) "upi://collect", false, 2, (Object) null)) {
                return;
            }
        } else {
            i10 = 2;
            z10 = false;
            obj = null;
        }
        Uri uri10 = this.uri;
        if (uri10 != null && StringsKt.contains$default(String.valueOf(uri10), SDKConstants.DEEP_LINK_UPI_MANDATE_QUERY, z10, i10, obj) && UpiGTMLoader.pv6OM().vo5p9AUA().booleanValue()) {
            Uri uri11 = this.uri;
            Intrinsics.checkNotNull(uri11);
            Intrinsics.checkNotNull(aAnYcst);
            i2VlO(uri11, aAnYcst);
            return;
        }
        if (getIntent().getBooleanExtra("isProprietaryQr", false)) {
            xnFvJEz();
        } else {
            xINpNt2d();
        }
    }

    private final void nhkrxQ() {
        QChIE25g.zDWsfFRp().ivfTYNl().dhljW(this.LOGIN_REQUEST_CODE, this, true);
    }

    public static final List nimiGA(UPIQRScanDeeplinkActivity uPIQRScanDeeplinkActivity) {
        String strQLLw0g = QChIE25g.zDWsfFRp().ivfTYNl().qLLw0g(uPIQRScanDeeplinkActivity.IPO_FETCH_VALUE_KEY, "");
        Intrinsics.checkNotNull(strQLLw0g);
        return StringsKt.split$default((CharSequence) strQLLw0g, new String[]{","}, false, 0, 6, (Object) null);
    }

    private final void qLTwSRg() {
        String queryParameter;
        p630uk.AAnYcst aAnYcstRjljd6i = Vj.MY3jR.rjljd6i(getApplicationContext(), Vj.MY3jR.aXYSYCVY(getApplicationContext(), null));
        ArrayList arrayList = new ArrayList();
        arrayList.add("Qr_scan");
        boolean zRjljd6i = aAnYcstRjljd6i.rjljd6i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(zRjljd6i);
        arrayList.add(sb2.toString());
        arrayList.add(String.valueOf(this.uri));
        Context applicationContext = getApplicationContext();
        String strValueOf = String.valueOf(aAnYcstRjljd6i.rjljd6i());
        String strValueOf2 = String.valueOf(this.uri);
        Uri uri = this.uri;
        if (uri == null || (queryParameter = uri.getQueryParameter("pa")) == null) {
            queryParameter = "";
        }
        String str = queryParameter;
        Uri uri2 = this.uri;
        Qq2TyU2J.zDWsfFRp(applicationContext, "upi_intent_pay_v1", "deeplink_opened", "upi_intent_link", strValueOf, strValueOf2, str, uri2 != null ? uri2.getQueryParameter("am") : null, "none", "TPAP_UPI");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    public static final Unit sRtu3PUY(UPIQRScanDeeplinkActivity uPIQRScanDeeplinkActivity, GMtmhHQ it2) {
        UpiProfileDetail upiProfileDetail;
        ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts;
        String strE6rmnLZn;
        Collection<UpiBankPspDetail> collectionValues;
        String internationalServiceStatus;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (!(it2 instanceof GMtmhHQ.AAnYcst)) {
            uPIQRScanDeeplinkActivity.xINpNt2d();
        } else if (!uPIQRScanDeeplinkActivity.profileResponseReceived) {
            uPIQRScanDeeplinkActivity.profileResponseReceived = true;
            O0DWnU.aXYSYCVY("InternationalActivation", "Profile Success Called");
            UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) ((GMtmhHQ.AAnYcst) it2).eLbhX59K()).getUpiRespDetails();
            if (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null || (upiMultiPspBankAccounts = upiProfileDetail.getUpiMultiPspBankAccounts()) == null) {
                uPIQRScanDeeplinkActivity.xINpNt2d();
            } else if (upiMultiPspBankAccounts.isEmpty()) {
                strE6rmnLZn = UpiGTMLoader.pv6OM().e6rmnLZn();
                if (strE6rmnLZn != null || StringsKt.isBlank(strE6rmnLZn)) {
                    uPIQRScanDeeplinkActivity.xINpNt2d();
                } else {
                    QChIE25g.zDWsfFRp().ivfTYNl().egsKh(uPIQRScanDeeplinkActivity, UpiGTMLoader.pv6OM().e6rmnLZn());
                    O0DWnU.aXYSYCVY("InternationalActivation", "Activity finish called");
                    uPIQRScanDeeplinkActivity.finish();
                }
            } else {
                Iterator<T> it3 = upiMultiPspBankAccounts.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Map<String, UpiBankPspDetail> pspWiseLinkedDetails = ((UpiMultiPspBankAccount) it3.next()).getPspWiseLinkedDetails();
                        if (pspWiseLinkedDetails != null && (collectionValues = pspWiseLinkedDetails.values()) != null) {
                            Collection<UpiBankPspDetail> collection = collectionValues;
                            if (!(collection instanceof Collection) || !collection.isEmpty()) {
                                Iterator<T> it4 = collection.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        UpiInternationalDetails upiInternationalDetails = ((UpiBankPspDetail) it4.next()).getUpiInternationalDetails();
                                        if (upiInternationalDetails == null || (internationalServiceStatus = upiInternationalDetails.getInternationalServiceStatus()) == null || !StringsKt.equals(internationalServiceStatus, "ACTIVE", true)) {
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                    } else {
                        strE6rmnLZn = UpiGTMLoader.pv6OM().e6rmnLZn();
                        if (strE6rmnLZn != null) {
                        }
                    }
                    uPIQRScanDeeplinkActivity.xINpNt2d();
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final void xINpNt2d() {
        MPCChatSourceTracker mPCChatSourceTrackerD3penA;
        String queryParameter;
        if (gmzPK()) {
            return;
        }
        ScanPaymentModelClass scanPaymentModelClass = new ScanPaymentModelClass();
        Uri uri = this.uri;
        boolean booleanExtra = getIntent().getBooleanExtra("isGalleryScan", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("isMidScan", false);
        long longExtra = getIntent().getLongExtra("eventScanTime", -1L);
        scanPaymentModelClass.ueK9oLv(uri, Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra), Long.valueOf(getIntent().getLongExtra("eventStartTime", -1L)), Long.valueOf(longExtra), Boolean.valueOf(getIntent().getBooleanExtra("isProprietaryQr", false)), this.opaqueUri);
        InstrumentData instrumentData = scanPaymentModelClass.getInstrumentData();
        if (instrumentData != null) {
            instrumentData.jdF33N(getIntent().getBooleanExtra("isPaytmMerchant", false));
        }
        String stringExtra = getIntent().getStringExtra("utm_medium");
        if (stringExtra != null) {
            scanPaymentModelClass.yRR2N(stringExtra);
        }
        net.one97.paytm.upi.GMtmhHQ gMtmhHQIvfTYNl = QChIE25g.zDWsfFRp().ivfTYNl();
        Uri uri2 = this.uri;
        if (uri2 == null || (queryParameter = uri2.getQueryParameter("source")) == null || (mPCChatSourceTrackerD3penA = UpiUtilsKT.eszJ2B0a.ceTXybVl(queryParameter, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", queryParameter), new Pair("event_label5", "activity")))) == null) {
            mPCChatSourceTrackerD3penA = UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null);
        }
        gMtmhHQIvfTYNl.ceTXybVl(this, scanPaymentModelClass, mPCChatSourceTrackerD3penA);
        finish();
    }

    public final void checkForDeeplink() {
        if (getIntent() != null) {
            Uri data = getIntent().getData();
            this.uri = data;
            if (data != null && data.isOpaque()) {
                this.opaqueUri = this.uri;
                this.uri = null;
            }
            this.source = getIntent().getIntExtra("upi_source", 0);
        }
    }

    public final boolean gmzPK() {
        String strK1RnCK1W;
        if (!UpiUtilsKT.eszJ2B0a.e13FQ6(this.uri) || (strK1RnCK1W = UpiGTMLoader.pv6OM().k1RnCK1W()) == null || StringsKt.isBlank(strK1RnCK1W)) {
            return false;
        }
        QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(this, String.valueOf(this.uri), strK1RnCK1W);
        finish();
        return true;
    }

    public final void i2VlO(Uri uri, AAnYcst mandateIntentModel) {
        ytgMq(mandateIntentModel);
        if (UpiGTMLoader.pv6OM().w3z30k()) {
            QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(this, uri.toString(), UpiGTMLoader.pv6OM().u4hrVG5i());
        } else {
            MandateConfirmationDetailActivity.Companion.eLbhX59K(MandateConfirmationDetailActivity.INSTANCE, new Oo.MY3jR.C0149MY3jR(this, mandateIntentModel, false, 4, null), LNd998w.INTENT, 0L, RFQ3AA8.MY3jR.INSTANCE, 4, null);
        }
        finish();
    }

    public final String njNibPNp(Uri uri) {
        return UpiUtilsKT.eszJ2B0a.zlPyDfl(uri.getQueryParameter("am")) > ((double) UpiGTMLoader.pv6OM().jQ1un5PA()) ? "Y" : "N";
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.LOGIN_REQUEST_CODE) {
            if (resultCode == -1) {
                fdmP9GD();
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
        try {
            super.onCreate(savedInstanceState);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            finish();
        }
        this.mUpiProfileRepo = Vj.MY3jR.oZ7qYn(getApplication());
        setContentView(net.one97.paytm.upi.SFMiYa.activity_deeplink);
        checkForDeeplink();
        ldrPnFf5();
        qLTwSRg();
    }

    public final List vo5p9AUA() {
        return (List) this.IPO_VPA_LIST.getValue();
    }

    public final void xnFvJEz() {
        GU39Hcg.eszJ2B0a.sMxPLer(this, new net.one97.paytm.pluginupi.AAnYcst("Scanner", "International", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value, "Scan", null, null, 48, null), new Function1() { // from class: Ao.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UPIQRScanDeeplinkActivity.sRtu3PUY(this.njNibPNp, (GMtmhHQ) obj);
            }
        });
    }

    public final void ytgMq(AAnYcst mandateIntentModel) {
        String strValueOf = String.valueOf(Lx1jI.ywA25jds(this));
        String payeeVpa = mandateIntentModel.getPayeeVpa();
        if (payeeVpa == null) {
            payeeVpa = "";
        }
        Qq2TyU2J.zDWsfFRp(this, "/Automatic_Payment_Intent_Creation", "deeplink_opened", "QR_scan", strValueOf, "", payeeVpa, mandateIntentModel.getAmount(), "", "TPAP_UPI");
    }
}
