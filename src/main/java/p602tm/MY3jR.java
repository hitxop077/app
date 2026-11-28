package p602tm;

import Tp.N1vNRFSd;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.callback.ContactsQueryCallback;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.referral.model.Gyx10a;
import net.one97.paytm.referral.model.IMpOqqn;
import net.one97.paytm.referral.model.JQAVH;
import net.one97.paytm.referral.model.JmXmcSi;
import net.one97.paytm.referral.model.NUIvmoc;
import net.one97.paytm.referral.model.XbU7b;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import p691wm.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR implements LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ContactsQueryCallback {
        public final /* synthetic */ AfGFIA eszJ2B0a;

        public AAnYcst(AfGFIA afGFIA) {
            this.eszJ2B0a = afGFIA;
        }

        @Override // com.paytm.contactsSdk.api.callback.ContactsQueryCallback
        public void onContactsAvailable(List list, ContactsErrorType contactsErrorType) {
            Intrinsics.checkNotNullParameter(contactsErrorType, "contactsErrorType");
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                this.eszJ2B0a.postValue(p720xm.MY3jR.osx7Pl0E.aXYSYCVY(list, false));
                return;
            }
            NetworkCustomError networkCustomError = new NetworkCustomError();
            networkCustomError.setStatusCode(contactsErrorType.ordinal());
            networkCustomError.setAlertMessage(contactsErrorType.name());
            this.eszJ2B0a.postValue(p720xm.MY3jR.osx7Pl0E.eszJ2B0a(networkCustomError, networkCustomError.getStatusCode()));
        }
    }

    /* JADX INFO: renamed from: tm.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2269MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ AfGFIA njNibPNp;

        public C2269MY3jR(AfGFIA afGFIA) {
            this.njNibPNp = afGFIA;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            this.njNibPNp.postValue(p720xm.MY3jR.osx7Pl0E.eszJ2B0a(networkCustomError, i10));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.njNibPNp.postValue(p720xm.MY3jR.C2341MY3jR.eLbhX59K(p720xm.MY3jR.osx7Pl0E, response, false, 2, null));
        }
    }

    @Override // p691wm.LNd998w
    public ZKBAd aXYSYCVY(String termsUrl) {
        Intrinsics.checkNotNullParameter(termsUrl, "termsUrl");
        AfGFIA afGFIA = new AfGFIA();
        rjljd6i(CJRCommonNetworkCall.MethodType.GET, termsUrl, new HashMap(), new IMpOqqn(), null, afGFIA, "ReferralOfferActivity", CJRCommonNetworkCall.UserFacing.USER_FACING);
        return afGFIA;
    }

    @Override // p691wm.LNd998w
    public ZKBAd dUI84() {
        AfGFIA afGFIA = new AfGFIA();
        String strIQPti = N1vNRFSd.eszJ2B0a.iQPti();
        if (strIQPti == null) {
            strIQPti = "";
        }
        rjljd6i(CJRCommonNetworkCall.MethodType.GET, strIQPti, CommonMethods.eszJ2B0a.baBvqf(), new XbU7b(), null, afGFIA, "Coms Keywords", CJRCommonNetworkCall.UserFacing.USER_FACING);
        return afGFIA;
    }

    @Override // p691wm.LNd998w
    public ZKBAd eLbhX59K(String campaignName) {
        Intrinsics.checkNotNullParameter(campaignName, "campaignName");
        AfGFIA afGFIA = new AfGFIA();
        rjljd6i(CJRCommonNetworkCall.MethodType.POST, (CommonUtility.eszJ2B0a.wZvYQ() ? N1vNRFSd.eszJ2B0a.h50zL1N() : N1vNRFSd.eszJ2B0a.pjLCAo()) + "?identifier=" + campaignName, CommonMethods.eszJ2B0a.baBvqf(), new JQAVH(), null, afGFIA, "ReferralLandingActivity", CJRCommonNetworkCall.UserFacing.SILENT);
        return afGFIA;
    }

    @Override // p691wm.LNd998w
    public ZKBAd eszJ2B0a(List numbers) {
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        AfGFIA afGFIA = new AfGFIA();
        ContactsProvider.INSTANCE.getContactsByPhoneNumbers(numbers, new AAnYcst(afGFIA), CJRCommonNetworkCall.VerticalId.CASHBACK);
        return afGFIA;
    }

    @Override // p691wm.LNd998w
    public void ivfTYNl(String link, String shortUrl, String screenName) {
        String str;
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(shortUrl, "shortUrl");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (CommonUtility.eszJ2B0a.wZvYQ()) {
            str = N1vNRFSd.eszJ2B0a.pwNLHN6() + "?link=" + link + "&shortUrl=" + shortUrl;
        } else {
            str = N1vNRFSd.eszJ2B0a.jQ1un5PA() + "?link=" + link + "&short_url=" + shortUrl;
        }
        rjljd6i(CJRCommonNetworkCall.MethodType.POST, str, CommonMethods.eszJ2B0a.baBvqf(), new JQAVH(), null, new AfGFIA(), "ReferralLandingActivity", CJRCommonNetworkCall.UserFacing.SILENT);
    }

    @Override // p691wm.LNd998w
    public ZKBAd oZ7qYn(String referralCode) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(referralCode, "referralCode");
        AfGFIA afGFIA = new AfGFIA();
        String strEncode = URLEncoder.encode(referralCode, "UTF-8");
        rjljd6i(CJRCommonNetworkCall.MethodType.POST, N1vNRFSd.eszJ2B0a.ajI4U() + "?code=" + strEncode, CommonMethods.eszJ2B0a.baBvqf(), new NUIvmoc(), null, afGFIA, "Referral", CJRCommonNetworkCall.UserFacing.USER_FACING);
        return afGFIA;
    }

    @Override // p691wm.LNd998w
    public ZKBAd osx7Pl0E(String str, String screenName, String group, boolean z10) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(group, "group");
        AfGFIA afGFIA = new AfGFIA();
        String strRCZ0V = (!CommonUtility.eszJ2B0a.wZvYQ() || z10) ? N1vNRFSd.eszJ2B0a.rCZ0V() : N1vNRFSd.eszJ2B0a.wZvYQ();
        rjljd6i(CJRCommonNetworkCall.MethodType.GET, strRCZ0V + "?tag=" + str + "&rcg=" + group + "&linkMandatory=" + z10, CommonMethods.eszJ2B0a.baBvqf(), new JmXmcSi(), null, afGFIA, "Referral Landing", CJRCommonNetworkCall.UserFacing.USER_FACING);
        return afGFIA;
    }

    public final void rjljd6i(CJRCommonNetworkCall.MethodType type, String url, Map header, IJRPaytmDataModel model, String str, AfGFIA result, String screenName, CJRCommonNetworkCall.UserFacing userFacing) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = CommonMethods.eszJ2B0a.aNB31q().setType(type).setUrl(url).setVerticalId(CJRCommonNetworkCall.VerticalId.CASHBACK).setUserFacing(userFacing).setScreenName(screenName).setRequestBody(str).setRequestHeaders(header).setModel(model).setPaytmCommonApiListener(new C2269MY3jR(result)).build();
        if (cJRCommonNetworkCallBuild != null) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    @Override // p691wm.LNd998w
    public ZKBAd zDWsfFRp(String userId, String rcg, String referralStatus, String excludeIds, String beforeId) {
        String str;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(rcg, "rcg");
        Intrinsics.checkNotNullParameter(referralStatus, "referralStatus");
        Intrinsics.checkNotNullParameter(excludeIds, "excludeIds");
        Intrinsics.checkNotNullParameter(beforeId, "beforeId");
        AfGFIA afGFIA = new AfGFIA();
        String strYRhi0ouT = N1vNRFSd.eszJ2B0a.yRhi0ouT();
        String str2 = "";
        if (excludeIds.length() == 0) {
            str = "";
        } else {
            str = "&excludeIds=" + excludeIds;
        }
        if (beforeId.length() != 0) {
            str2 = "&beforeId=" + beforeId;
        }
        Gyx10a gyx10a = new Gyx10a();
        gyx10a.setUniqueRequestId(referralStatus);
        rjljd6i(CJRCommonNetworkCall.MethodType.GET, strYRhi0ouT + "?pageSize=10&rcgList=" + rcg + "&referralStatus=" + referralStatus + str + str2, CommonMethods.eszJ2B0a.baBvqf(), gyx10a, null, afGFIA, "referees_landing_screen", CJRCommonNetworkCall.UserFacing.USER_FACING);
        return afGFIA;
    }
}
