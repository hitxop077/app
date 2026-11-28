package net.one97.paytm.oauth.utils;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.navigation.internal.BX.meAnPBps;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.asynctask.EncryptedTokenWorker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class CuakH3s9 {
    public static boolean eLbhX59K;
    public static String ivfTYNl;
    public static String osx7Pl0E;
    public static String zDWsfFRp;
    public static final CuakH3s9 eszJ2B0a = new CuakH3s9();
    public static Queue aXYSYCVY = new LinkedList();
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public AAnYcst(boolean z10, String str) {
            this.njNibPNp = z10;
            this.vo5p9AUA = str;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkResponse networkResponse;
            if (i10 == -1) {
                CuakH3s9.mTWLV(CuakH3s9.eszJ2B0a, false, -1, null, false, 12, null);
            } else {
                CuakH3s9.mTWLV(CuakH3s9.eszJ2B0a, false, (networkCustomError == null || (networkResponse = networkCustomError.networkResponse) == null) ? i10 : networkResponse.statusCode, networkCustomError, false, 8, null);
            }
            CuakH3s9.eszJ2B0a.q1ORKN("paytm_token_not_refreshed", CollectionsKt.arrayListOf("", "", "", "", String.valueOf(i10)));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel resModel) {
            Intrinsics.checkNotNullParameter(resModel, "resModel");
            if (resModel instanceof p475pg.ZKBAd) {
                UjGBKKw.q1ORKN((p475pg.ZKBAd) resModel);
                if (this.njNibPNp) {
                    EncryptedTokenWorker.INSTANCE.eszJ2B0a();
                }
                CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
                CuakH3s9.mTWLV(cuakH3s9, true, 200, null, true, 4, null);
                cuakH3s9.q1ORKN("paytm_token_refreshed", CollectionsKt.arrayListOf("", "", "at_refreshed"));
                cuakH3s9.uTIfLNK0("paytm_rt_success", this.vo5p9AUA);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements PaytmCommonApiListener {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;

        public LNd998w(String str, boolean z10) {
            this.njNibPNp = str;
            this.vo5p9AUA = z10;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkResponse networkResponse;
            if (i10 == -1) {
                CuakH3s9.mTWLV(CuakH3s9.eszJ2B0a, false, -1, null, false, 12, null);
            } else {
                CuakH3s9.mTWLV(CuakH3s9.eszJ2B0a, false, (networkCustomError == null || (networkResponse = networkCustomError.networkResponse) == null) ? i10 : networkResponse.statusCode, networkCustomError, false, 8, null);
            }
            CuakH3s9.eszJ2B0a.q1ORKN("wallet_token_not_refreshed", CollectionsKt.arrayListOf("", "", "", "", String.valueOf(i10)));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel resModel) {
            Intrinsics.checkNotNullParameter(resModel, "resModel");
            if (resModel instanceof p475pg.ZKBAd) {
                UjGBKKw.q1ORKN((p475pg.ZKBAd) resModel);
                CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
                cuakH3s9.uTIfLNK0("wallet_rt_success", this.njNibPNp);
                cuakH3s9.zDWsfFRp(this.vo5p9AUA, this.njNibPNp);
                cuakH3s9.q1ORKN("wallet_token_refreshed", CollectionsKt.arrayListOf("", "", "at_refreshed"));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ AAnYcst njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(AAnYcst aAnYcst, String str) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = str;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkResponse networkResponse;
            NetworkResponse networkResponse2;
            if (i10 == -1) {
                CuakH3s9.mTWLV(CuakH3s9.eszJ2B0a, false, -1, null, false, 12, null);
                return;
            }
            if (Intrinsics.areEqual((networkCustomError == null || (networkResponse2 = networkCustomError.networkResponse) == null) ? null : Integer.valueOf(networkResponse2.statusCode), QChIE25g.mTWLV)) {
                CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
                if (networkCustomError != null && (networkResponse = networkCustomError.networkResponse) != null) {
                    i10 = networkResponse.statusCode;
                }
                CuakH3s9.mTWLV(cuakH3s9, false, i10, networkCustomError, false, 8, null);
                return;
            }
            String str = meAnPBps.oUlSFfeKR;
            CuakH3s9.eszJ2B0a.q1ORKN("paytm_token_validity_check", CollectionsKt.arrayListOf(str, str, "at_invalid", "rt_valid", "logoutifrequired:no error : " + i10));
            p323kg.RFQ3AA8.c1pvtY(OAuthPreferenceHelper.eszJ2B0a.oyaOvpOs(), this.njNibPNp, this.vo5p9AUA);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof p475pg.AXWzg4r) {
                if (((p475pg.AXWzg4r) iJRPaytmDataModel).getLoggedout()) {
                    p323kg.RFQ3AA8.c1pvtY(OAuthPreferenceHelper.eszJ2B0a.oyaOvpOs(), this.njNibPNp, this.vo5p9AUA);
                    CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
                    cuakH3s9.q1ORKN("paytm_token_validity_check", CollectionsKt.arrayListOf("", "", "at_invalid", "rt_valid", "logoutifrequired:yes"));
                    cuakH3s9.uTIfLNK0("paytm_token_expired", this.vo5p9AUA);
                    return;
                }
                CuakH3s9 cuakH3s10 = CuakH3s9.eszJ2B0a;
                cuakH3s10.uTIfLNK0("paytm_token_not_expired", this.vo5p9AUA);
                cuakH3s10.q1ORKN("paytm_token_validity_check", CollectionsKt.arrayListOf("", "", "at_valid", "rt_valid", "logoutifrequired:no"));
                CuakH3s9.mTWLV(cuakH3s10, true, 200, null, false, 4, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ LNd998w njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public RFQ3AA8(LNd998w lNd998w, String str, boolean z10) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = str;
            this.gmzPK = z10;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkResponse networkResponse;
            NetworkResponse networkResponse2;
            if (i10 == -1) {
                CuakH3s9.mTWLV(CuakH3s9.eszJ2B0a, false, -1, null, false, 12, null);
            } else {
                if (Intrinsics.areEqual((networkCustomError == null || (networkResponse2 = networkCustomError.networkResponse) == null) ? null : Integer.valueOf(networkResponse2.statusCode), QChIE25g.mTWLV)) {
                    CuakH3s9.mTWLV(CuakH3s9.eszJ2B0a, false, (networkCustomError == null || (networkResponse = networkCustomError.networkResponse) == null) ? i10 : networkResponse.statusCode, networkCustomError, false, 8, null);
                } else {
                    p323kg.RFQ3AA8.eImdmIyv(OAuthPreferenceHelper.eszJ2B0a.gA0EO(), this.njNibPNp, this.vo5p9AUA);
                }
            }
            CuakH3s9.eszJ2B0a.q1ORKN("wallet_token_validity_check", CollectionsKt.arrayListOf("", "", "at_invalid", "rt_valid", "logoutifrequired:no error : " + i10));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof p475pg.AXWzg4r) {
                if (((p475pg.AXWzg4r) iJRPaytmDataModel).getLoggedout()) {
                    CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
                    cuakH3s9.q1ORKN("wallet_token_validity_check", CollectionsKt.arrayListOf("", "", "at_invalid", "rt_valid", "logoutifrequired:yes"));
                    p323kg.RFQ3AA8.eImdmIyv(OAuthPreferenceHelper.eszJ2B0a.gA0EO(), this.njNibPNp, this.vo5p9AUA);
                    cuakH3s9.uTIfLNK0("wallet_token_expired", this.vo5p9AUA);
                    return;
                }
                CuakH3s9 cuakH3s10 = CuakH3s9.eszJ2B0a;
                cuakH3s10.zDWsfFRp(this.gmzPK, this.vo5p9AUA);
                cuakH3s10.uTIfLNK0("wallet_token_not_expired", this.vo5p9AUA);
                cuakH3s10.q1ORKN("wallet_token_validity_check", CollectionsKt.arrayListOf("", "", "at_valid", "rt_valid", "logoutifrequired:no"));
            }
        }
    }

    public static /* synthetic */ void mTWLV(CuakH3s9 cuakH3s9, boolean z10, int i10, NetworkCustomError networkCustomError, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            networkCustomError = null;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        cuakH3s9.yxejkub(z10, i10, networkCustomError, z11);
    }

    public static /* synthetic */ void zPJpxWz(CuakH3s9 cuakH3s9, p497q7.XbU7b xbU7b, String str, Bundle bundle, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            bundle = null;
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        cuakH3s9.rjljd6i(xbU7b, str, bundle, z10);
    }

    public final void dUI84(p497q7.XbU7b xbU7b, String sourceVerticalName) {
        Intrinsics.checkNotNullParameter(sourceVerticalName, "sourceVerticalName");
        zPJpxWz(this, xbU7b, sourceVerticalName, null, false, 12, null);
    }

    public final void ivfTYNl(boolean z10, String str) {
        LNd998w lNd998w = new LNd998w(str, z10);
        if (TextUtils.isEmpty(OauthModule.uTIfLNK0().getWalletScopeToken())) {
            p323kg.RFQ3AA8.eImdmIyv(OAuthPreferenceHelper.eszJ2B0a.gA0EO(), lNd998w, str);
        } else {
            p323kg.RFQ3AA8.rtsRj(OauthModule.uTIfLNK0().getWalletScopeToken(), new RFQ3AA8(lNd998w, str, z10), str);
        }
    }

    public final void oZ7qYn(p497q7.XbU7b xbU7b, String sourceVerticalName, Bundle bundle) {
        Intrinsics.checkNotNullParameter(sourceVerticalName, "sourceVerticalName");
        zPJpxWz(this, xbU7b, sourceVerticalName, bundle, false, 8, null);
    }

    public final void osx7Pl0E(Bundle bundle) {
        if (bundle != null) {
            osx7Pl0E = bundle.getString(p497q7.SFMiYa.SOURCE_ID_KEY, "");
            zDWsfFRp = bundle.getString("custom_message", "");
            ivfTYNl = bundle.getString("custom_message_1", "");
        } else {
            zDWsfFRp = null;
            ivfTYNl = null;
            osx7Pl0E = null;
        }
    }

    public final void q1ORKN(String str, ArrayList arrayList) {
        OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(OauthModule.uTIfLNK0().getApplicationContext(), "login_signup", str, arrayList, null, "", "oauth", null);
    }

    public final boolean qLLw0g(int i10, NetworkCustomError networkCustomError) {
        Integer num = QChIE25g.qLLw0g;
        if (num != null && i10 == num.intValue()) {
            return false;
        }
        if (i10 != -1) {
            return 400 <= i10 && i10 < 600;
        }
        return true;
    }

    public final void rjljd6i(p497q7.XbU7b xbU7b, String sourceVerticalName, Bundle bundle, boolean z10) {
        Intrinsics.checkNotNullParameter(sourceVerticalName, "sourceVerticalName");
        osx7Pl0E(bundle);
        if (xbU7b != null) {
            aXYSYCVY.offer(xbU7b);
        }
        uYRSwDm(sourceVerticalName);
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        if (!TextUtils.isEmpty(oAuthPreferenceHelper.gA0EO())) {
            if (eLbhX59K) {
                return;
            }
            eLbhX59K = true;
            ivfTYNl(z10, sourceVerticalName);
            return;
        }
        if (TextUtils.isEmpty(oAuthPreferenceHelper.oyaOvpOs())) {
            mTWLV(this, false, 0, null, false, 12, null);
        } else {
            if (eLbhX59K) {
                return;
            }
            eLbhX59K = true;
            zDWsfFRp(z10, sourceVerticalName);
        }
    }

    public final void uTIfLNK0(String str, String str2) {
        String simpleName = CuakH3s9.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        String simpleName2 = CuakH3s9.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
        String str3 = zDWsfFRp;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = osx7Pl0E;
        String str5 = ivfTYNl;
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a(simpleName, simpleName2, str3, str2, str, 0, null, str4, str5 == null ? "" : str5, 96, null));
    }

    public final void uYRSwDm(String str) {
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("auth_token_queue", "", "Added to refresh token queue", (String) null, (String) null, 0, str, 56, (DefaultConstructorMarker) null));
    }

    public final synchronized void yxejkub(boolean z10, int i10, NetworkCustomError networkCustomError, boolean z11) {
        try {
            aXYSYCVY.size();
            boolean zQLLw0g = qLLw0g(i10, networkCustomError);
            if (!zQLLw0g) {
                OAuthPreferenceHelper.eszJ2B0a.pXVfQS(!z10);
                OauthModule.uTIfLNK0().publishEventFluxEvent(EventType.OAUTH_USER_LOGGED_IN, z10);
            }
            for (p497q7.XbU7b xbU7b : aXYSYCVY) {
                try {
                    if (xbU7b != null) {
                        if (z10) {
                            xbU7b.onSuccess(z11);
                        } else {
                            xbU7b.onFailure(new p497q7.N1vNRFSd(!zQLLw0g, i10));
                        }
                    }
                } catch (NullPointerException unused) {
                }
            }
            aXYSYCVY.clear();
            eLbhX59K = false;
            aXYSYCVY.size();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void zDWsfFRp(boolean z10, String str) {
        String sSOToken = OauthModule.uTIfLNK0().getSSOToken();
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        String strRtsRj = oAuthPreferenceHelper.rtsRj();
        if (TextUtils.isEmpty(sSOToken) && !TextUtils.isEmpty(strRtsRj)) {
            OauthModule.uTIfLNK0().saveSSOToken(strRtsRj);
            sSOToken = strRtsRj;
        }
        AAnYcst aAnYcst = new AAnYcst(z10, str);
        if (TextUtils.isEmpty(sSOToken)) {
            p323kg.RFQ3AA8.c1pvtY(oAuthPreferenceHelper.oyaOvpOs(), aAnYcst, str);
        } else {
            p323kg.RFQ3AA8.rtsRj(sSOToken, new MY3jR(aAnYcst, str), str);
        }
    }
}
