package Tp;

import Db.JQAVH;
import Db.Jg4Z0Io9;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final Db.AAnYcst aXYSYCVY = Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: Tp.LNd998w
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return N1vNRFSd.dSqtT((Db.N1vNRFSd) obj);
        }
    }, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst {
        public static final MY3jR eszJ2B0a = new MY3jR();

        @Override // Tp.AAnYcst
        public boolean getBoolean(String key, boolean z10) {
            Intrinsics.checkNotNullParameter(key, "key");
            return z10;
        }

        @Override // Tp.AAnYcst
        public int getInt(String key, int i10) {
            Intrinsics.checkNotNullParameter(key, "key");
            return i10;
        }

        @Override // Tp.AAnYcst
        public String getString(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }
    }

    public static final Unit dSqtT(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ int jwHWK(N1vNRFSd n1vNRFSd, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return n1vNRFSd.gGesuy64(str, i10);
    }

    public final String aB0u11() {
        return k3b39g5("adDealUnSubscribeVoucherUrl");
    }

    public final int aNB31q() {
        return jwHWK(this, "goldCoinProTipDelay", 0, 2, null);
    }

    public final int aXYSYCVY() {
        String strK3b39g5 = k3b39g5("adsApiImpCount");
        if (leZeY(strK3b39g5)) {
            return 1;
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return vBYu1(strK3b39g5, 0);
    }

    public final String ajI4U() {
        return k3b39g5("referralCodeApi");
    }

    public final String akPTh9t() {
        String strK3b39g5 = k3b39g5("orderdetail");
        if (leZeY(strK3b39g5)) {
            return "https://cart.paytm.com/v1/myOrders/";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final String asrpyB() {
        return k3b39g5("scratchCardDealApi");
    }

    public final String ax4dV() {
        return k3b39g5("adDealSubscribeVoucherUrl");
    }

    public final String bJd1xA() {
        return k3b39g5("merchantCashbackGameListV2");
    }

    public final int bYzRfh() {
        return jwHWK(this, "v2androidScratchThreshold", 0, 2, null);
    }

    public final String baBvqf() {
        String strK3b39g5 = k3b39g5("points_detail_redeempoints_deeplink");
        if (leZeY(strK3b39g5)) {
            return "paytmmp://mini-app?aId=c16ff022b4bd1378ca02214ec26e41250ed5b542&data=eyJwYXJhbXMiOiIiLCJwYXRoIjoiL2g1ZGVhbHN2dWUvdjEvaW5kZXguaHRtbCIsInNwYXJhbXMiOnsicHVsbFJlZnJlc2giOmZhbHNlLCJjYW5QdWxsRG93biI6ZmFsc2UsInNob3dUaXRsZUJhciI6ZmFsc2V9fQ==&url=https://webappsstatic.paytm.com&utm_source=paytm_points_passbook_redeem_now";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final int bsO5Vo() {
        return jwHWK(this, "adsApiRepeatInterval", 0, 2, null);
    }

    public final boolean bzHsCEa() {
        return ivfTYNl("isScratchCardRedemptionVisible", true);
    }

    public final String c1pvtY() {
        return k3b39g5("reserveAdsCard");
    }

    public final String cNOKsX() {
        return k3b39g5("scratchCardsListImagesv1");
    }

    public final String cSo0B() {
        return k3b39g5("merchantCashbackCampaignList");
    }

    public final String ceTXybVl() {
        String strK3b39g5 = k3b39g5("contactSupportDeeplink");
        if (leZeY(strK3b39g5)) {
            return "paytmmp://csttree?featuretype=cst_issue&cstentity=upi-ocl&urlType=launchBot&calledFrom=upi&botParams=Y29udGV4dD1jYXNoYmFjaw==";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final boolean cn2fu() {
        return ivfTYNl("cbPpsAddSpinWheelV2", false);
    }

    public final int d3penA() {
        return gGesuy64("criteoDelayTime", 4);
    }

    public final String dUI84() {
        return k3b39g5("cashbackPostTxnAsyncV4Url");
    }

    public final String dhljW() {
        String strK3b39g5 = k3b39g5("points_bluestar_url");
        if (leZeY(strK3b39g5)) {
            return "https://assetscdn1.paytm.com/images/catalog/view_item/854901/1626162244532.png";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final int e0iijGfH() {
        return gGesuy64("scWidgetCacheTime", 1);
    }

    public final String e13FQ6() {
        String strK3b39g5 = k3b39g5("claimNowDeeplink");
        if (leZeY(strK3b39g5)) {
            return "paytmmp://cash_wallet?featuretype=vip&screen=ppsscratchcards";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final boolean eImdmIyv() {
        return ivfTYNl("cb_android_7_handle", true);
    }

    public final String eLbhX59K() {
        return k3b39g5("cashbackAllOffersV3Url");
    }

    public final boolean eS7gMnr() {
        return ivfTYNl("resetViewStoreInCB", true);
    }

    public final int eTQUrp() {
        return jwHWK(this, "blntProTipDelay", 0, 2, null);
    }

    public final String egsKh() {
        return k3b39g5("privacyPolicyUrl");
    }

    public final int elpzZmY() {
        String strK3b39g5 = k3b39g5("proTipImpCount");
        if (leZeY(strK3b39g5)) {
            return 1;
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return vBYu1(strK3b39g5, 0);
    }

    public final String f4bPf() {
        return k3b39g5("points_expired_redeem_text");
    }

    public final int fDw2PHn() {
        return gGesuy64("ptsScratchThreshold", 10);
    }

    public final boolean fIz14cTt() {
        return ivfTYNl("isGcRfShareEnabled", false);
    }

    public final String fJF5ikJ() {
        String strK3b39g5 = k3b39g5("cashbackScratchCardById");
        if (strK3b39g5 == null) {
            return null;
        }
        return strK3b39g5 + "getCardListByIds?scratchCardIds=";
    }

    public final String fk0tr() {
        String strK3b39g5 = k3b39g5("cbPpsDeeplink");
        if (leZeY(strK3b39g5)) {
            return "paytmmp://cash_wallet?featuretype=vip&screen=ppsscratchcards";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final int g6RGH0() {
        return jwHWK(this, "cbScratchCardExpiryLimitHour", 0, 2, null);
    }

    public final String gA0EO() {
        return k3b39g5("cashbackVoucherDetailH5");
    }

    public final int gGesuy64(String str, int i10) {
        return hykDcAq(str, i10);
    }

    public final boolean gOqrBax() {
        return ivfTYNl("isReferralKeySupportOn", true);
    }

    public final String gbFHS2() {
        String strK3b39g5 = k3b39g5("ppsRailBGColor");
        if (leZeY(strK3b39g5)) {
            return "";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final String h50zL1N() {
        return k3b39g5("merchant_referral_offer_link");
    }

    public final String hFmLjv() {
        String strK3b39g5 = k3b39g5("cashbackPostTxnAsyncV7Url");
        if (leZeY(strK3b39g5)) {
            return "https://gateway.paytm.com/api/v7/promocard/supercash/check/txn-order-status";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final boolean hOK23P5() {
        return ivfTYNl("isReferralDashboardEntryVisible", false);
    }

    public final boolean hdY4U1I() {
        return ivfTYNl("showGoldCoinEarnedText", true);
    }

    public final String htsFy() {
        String strK3b39g5 = k3b39g5("paytmCoinsPassbookV1");
        String str = pCNha() ? "https://loyalty-stg.paytm.com/api/fund-service/fundproxy/public/loyaltypoints/v1/passbook" : "https://loyalty-service.paytm.com/api/fund-service/fundproxy/public/loyaltypoints/v1/passbook";
        if (leZeY(strK3b39g5)) {
            return str;
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final int hykDcAq(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return nCkWf().aXYSYCVY(key, i10);
    }

    public final boolean iH2Sq1o7(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return nCkWf().eszJ2B0a(key, z10);
    }

    public final String iQJlO() {
        return k3b39g5("pathFetchGameDetail");
    }

    public final String iQPti() {
        return k3b39g5("referralKeywordsUrl");
    }

    public final boolean iqeJCB() {
        return ivfTYNl("cashbackFeatureEnabled", false);
    }

    public final boolean ivfTYNl(String str, boolean z10) {
        return iH2Sq1o7(str, z10);
    }

    public final String ixFdeR() {
        String strK3b39g5 = k3b39g5("referralRcgValue");
        if (leZeY(strK3b39g5)) {
            return "GLOBAL";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final String jAM6dcNA() {
        String strK3b39g5 = k3b39g5("proTipConfig");
        if (leZeY(strK3b39g5)) {
            return "[\n  {\n    \"title\": \"Send higher amounts to win more Gold Coins\",\n    \"ctaText\": \"Send Money\",\n    \"ctaDeeplink\": \"paytmmp://discovery?featuretype=standalone_tomobile&keyboard_state=0&keyboard_type=0&url=https://storefront.paytm.com/v2/h/mt-to-mobile-fullscreen&source=gold_coin_protip&login_required=true\"\n  },\n  {\n    \"title\": \"Earn 2 Gold Coins when you scan and pay ₹100 with RuPay credit card\",\n    \"ctaText\": \"Add RuPay Credit Card\",\n    \"ctaDeeplink\": \"paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXRoIjoiLyMvbXQvaDUtY2MtbGFwIn0=&srcValue=gold_coin_protip\"\n  },\n  {\n    \"title\": \"You get 1 Gold Coin for every ₹100 paid\",\n    \"ctaText\": \"Send Money\",\n    \"ctaDeeplink\": \"paytmmp://discovery?featuretype=standalone_tomobile&keyboard_state=0&keyboard_type=0&url=https://storefront.paytm.com/v2/h/mt-to-mobile-fullscreen&source=gold_coin_protip&login_required=true\"\n  },\n  {\n    \"title\": \"Every payment is golden on Paytm\",\n    \"ctaText\": \"Send Money\",\n    \"ctaDeeplink\": \"paytmmp://discovery?featuretype=standalone_tomobile&keyboard_state=0&keyboard_type=0&url=https://storefront.paytm.com/v2/h/mt-to-mobile-fullscreen&source=gold_coin_protip&login_required=true\"\n  },\n  {\n    \"title\": \"100 Gold Coins are equivalent to real gold worth Re 1\",\n    \"ctaText\": \"View Gold Coins\",\n    \"ctaDeeplink\": \"paytmmp://mini-app?aId=3e27a3eae1834d5c886e42594189574e&data=eyJzcGFyYW1zIjp7InBheXRtU2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvaDVjYXNoYmFjay92MS9pbmRleC5odG1sIy9nb2xkLXJlZGVtcHRpb24ifQ==\"\n  },\n  {\n    \"title\": \"A minimum of 1,500 Gold Coins are required for redeeming\",\n    \"ctaText\": \"View Gold Coins\",\n    \"ctaDeeplink\": \"paytmmp://mini-app?aId=3e27a3eae1834d5c886e42594189574e&data=eyJzcGFyYW1zIjp7InBheXRtU2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvaDVjYXNoYmFjay92MS9pbmRleC5odG1sIy9nb2xkLXJlZGVtcHRpb24ifQ==\"\n  },\n  {\n    \"title\": \"Earn 2 Gold Coins when you pay ₹100 with UPI Lite\",\n    \"ctaText\": \"Activate UPI Lite\",\n    \"ctaDeeplink\": \"paytmmp://mini-app?aId=11bc187071194661952fc4514e85ba4b&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZSwicGF5dG1DaGFuZ2VTdGF0dXNCYXJDb2xvciI6IiNjZWVjZmYiLCJzdGF0dXNCYXJTdHlsZSI6MX0sInBhdGgiOiIvdXBpLWFscGhhLyMvbXQvdXBpLWxpdGUvYmFuay1zZWxlY3Rpb24ifQ==\"\n  },\n  {\n    \"title\": \"Earn 3 Gold Coins when you pay ₹100 with Paytm Postpaid\",\n    \"ctaText\": \"Activate Postpaid\",\n    \"ctaDeeplink\": \"paytmmp://mini-app?aId=f3fa36bde9af49cfb8d4adc8f1738bab&data=ewogICJwYXRoIjogIi9sZW5kaW5nLWxvYy9pbmRleC5odG1sIiwKICAicGFyYW1zIjogIj9wcm9kdWN0VHlwZT1sb2MiLAogInNwYXJhbXMiOiB7CiAgICAic2hvd1RpdGxlQmFyIjogZmFsc2UsCiAgICAiY2FuUHVsbERvd24iOiBmYWxzZQogIH0KfQ==\"\n  },\n  {\n    \"title\": \"Make more payments to earn more gold coins\",\n    \"ctaText\": \"Send Money\",\n    \"ctaDeeplink\": \"paytmmp://discovery?featuretype=standalone_tomobile&keyboard_state=0&keyboard_type=0&url=https://storefront.paytm.com/v2/h/mt-to-mobile-fullscreen&source=gold_coin_protip&login_required=true\"\n  },\n  {\n    \"title\": \"Scratch all unscratched cards to earn gold coins\",\n    \"ctaText\": \"View Gold Coins\",\n    \"ctaDeeplink\": \"paytmmp://mini-app?aId=3e27a3eae1834d5c886e42594189574e&data=eyJzcGFyYW1zIjp7InBheXRtU2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvaDVjYXNoYmFjay92MS9pbmRleC5odG1sIy9nb2xkLXJlZGVtcHRpb24ifQ==\"\n  }\n]";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final List jAMNa31d(String str) {
        Object objM429constructorimpl;
        if (leZeY(str)) {
            return CollectionsKt.emptyList();
        }
        try {
            Db.AAnYcst aAnYcst = aXYSYCVY;
            Intrinsics.checkNotNull(str);
            Object objOZ7qYn = aAnYcst.oZ7qYn(str);
            if (!(objOZ7qYn instanceof JsonArray)) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : (Iterable) objOZ7qYn) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(JQAVH.mTWLV(jsonElement).dUI84());
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = null;
                }
                String str2 = (String) objM429constructorimpl;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final boolean jNLC3lHE() {
        return ivfTYNl("isVPNudgingEnabled", true);
    }

    public final String jQ1un5PA() {
        return k3b39g5("referral_caching_short_url");
    }

    public final String jdF33N() {
        String strK3b39g5 = k3b39g5("cbCampaignGamesV5Url");
        if (leZeY(strK3b39g5)) {
            return "https://gateway.paytm.com/api/v5/promocard/supercash/campaign-games";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final int k1RnCK1W() {
        int iJwHWK = jwHWK(this, "scDelay", 0, 2, null);
        if (iJwHWK == -1 || iJwHWK == 0) {
            return 300;
        }
        return iJwHWK;
    }

    public final String k3b39g5(String str) {
        return ksKCnVS(str);
    }

    public final List k85yoboL() {
        return jAMNa31d(k3b39g5("referralContactKeyword"));
    }

    public final String kOOHmYh() {
        return k3b39g5("loyalty_tier_images");
    }

    public final String ksKCnVS(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return nCkWf().eLbhX59K(key);
    }

    public final String kuaYnerb() {
        return tF6en9aP() ? k3b39g5("cashbackLandingP4bSFV2") : k3b39g5("cashbackLandingSFV2");
    }

    public final boolean leZeY(String str) {
        return str == null || str.length() == 0;
    }

    public final int m7KrVcu() {
        return gGesuy64("rfGCSHareTimeout", 1000);
    }

    public final int mK94T() {
        return gGesuy64("cb_bitmap_opt_factor", 50);
    }

    public final List mTWLV() {
        return jAMNa31d(k3b39g5("defaultComsCategories"));
    }

    public final String myMyVU() {
        return k3b39g5("fetchDealCodeUrl");
    }

    public final String n84TFkA9() {
        String strK3b39g5 = k3b39g5("cbScratchCardCount");
        if (leZeY(strK3b39g5)) {
            return "https://gateway.paytm.com/api/v1/scratch-card/ext/unscratched-cards-count";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final XbU7b nCkWf() {
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        return mY3jREszJ2B0a != null ? new XbU7b(mY3jREszJ2B0a.oZ7qYn(), mY3jREszJ2B0a.zDWsfFRp(), mY3jREszJ2B0a.eLbhX59K()) : new XbU7b(MY3jR.eszJ2B0a, new Rp.MY3jR("", "", false, false, 12, null), null, 4, null);
    }

    public final int nZaGFW() {
        return jwHWK(this, "kSFResponseSLA", 0, 2, null);
    }

    public final boolean nyeBEo() {
        return ivfTYNl("blntProTipEnabled", false);
    }

    public final String o2Yc6s8() {
        return k3b39g5("merchantCashbackActivateOfferV2");
    }

    public final String oFBLnx7() {
        return k3b39g5("pointDetailCta");
    }

    public final String oG3PNj() {
        return k3b39g5("cashback_myvouchers_h5_deeplink");
    }

    public final String oZ7qYn() {
        String strK3b39g5 = k3b39g5("carouselPageSFV3");
        if (leZeY(strK3b39g5)) {
            return "https://storefront.paytm.com/v2/h/scratchcard-carousal-page";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final String oZuW0() {
        return k3b39g5("merchantCashbackGameTransactionsAndroid");
    }

    public final String oqgjooY() {
        return k3b39g5("paytmCoinsCheckBalanceV1");
    }

    public final String osx7Pl0E() {
        return k3b39g5("cashbackCampaignDetailV4Url");
    }

    public final List owktvLvb(String str) {
        Object objM429constructorimpl;
        if (leZeY(str)) {
            return CollectionsKt.emptyList();
        }
        try {
            Db.AAnYcst aAnYcst = aXYSYCVY;
            Intrinsics.checkNotNull(str);
            Object objOZ7qYn = aAnYcst.oZ7qYn(str);
            if (!(objOZ7qYn instanceof JsonArray)) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : (Iterable) objOZ7qYn) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(Integer.parseInt(JQAVH.mTWLV(jsonElement).dUI84())));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = null;
                }
                Integer num = (Integer) objM429constructorimpl;
                if (num != null) {
                    arrayList.add(num);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final String oyaOvpOs() {
        return k3b39g5("intEmbed");
    }

    public final boolean pCNha() {
        Rp.MY3jR mY3jRZDWsfFRp;
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        return StringsKt.equals((mY3jREszJ2B0a == null || (mY3jRZDWsfFRp = mY3jREszJ2B0a.zDWsfFRp()) == null) ? null : mY3jRZDWsfFRp.eszJ2B0a(), SDKConstants.KEY_STAGING_API, true);
    }

    public final String pGHyP() {
        return k3b39g5("referralTncUrl");
    }

    public final String pIeOLUO0() {
        String strK3b39g5 = k3b39g5("scSimulateUrl");
        if (leZeY(strK3b39g5)) {
            return "https://gateway.paytm.com/api/v1/scratch-card/ext/simulate";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final String pXVfQS() {
        String strK3b39g5 = k3b39g5("points_detail_viewdetails_deeplink");
        if (leZeY(strK3b39g5)) {
            return "paytmmp://cash_wallet?featuretype=vip&screen=myvouchers&utm_source=paytm_points_passbook_my_voucher_detail";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final boolean pe41HzYS() {
        return ivfTYNl("merchant_points_hidden", false);
    }

    public final String pfHToxF() {
        return k3b39g5("merchantCashbackActivateGame");
    }

    public final String pjLCAo() {
        return k3b39g5("referral_offer_link");
    }

    public final boolean pv6OM() {
        return ivfTYNl("refLanSnackBarVisibility", false);
    }

    public final String pwNLHN6() {
        return k3b39g5("merchant_referral_caching_short_url");
    }

    public final String q1ORKN() {
        return k3b39g5("cashBackMyVouchersDetailV3Url");
    }

    public final String qCP0O() {
        String strK3b39g5 = k3b39g5("promoMergeUrl");
        if (leZeY(strK3b39g5)) {
            return "https://gateway.paytm.com/api/v5/promocard/supercash/eventOffer";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final List qLLw0g() {
        return owktvLvb(k3b39g5("cbPostTransRetryList1"));
    }

    public final boolean qTUhfZ() {
        return ivfTYNl("ptsHideDummyCard", false);
    }

    public final int r1Qlf() {
        return jwHWK(this, "suggestedRowCount", 0, 2, null);
    }

    public final String r5PETn() {
        return k3b39g5("cblandingMergedOffers");
    }

    public final String rCZ0V() {
        return k3b39g5("referral_landing_v6");
    }

    public final String rD35B() {
        return k3b39g5("merchant_points_deeplink");
    }

    public final String rE2D9ww() {
        String strK3b39g5 = k3b39g5("cbV6Gratification");
        if (leZeY(strK3b39g5)) {
            return "https://gateway.paytm.com/api/v6/promocard/supercash/gratifications";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final String rJCQt16() {
        String strK3b39g5 = k3b39g5("fbcashbackAllOffersV4Url");
        if (strK3b39g5 == null) {
            return null;
        }
        return strK3b39g5 + "/eventOffer";
    }

    public final String rjljd6i() {
        String strK3b39g5 = k3b39g5("cashbackScratchCardById");
        if (strK3b39g5 == null) {
            return null;
        }
        return strK3b39g5 + "getCardListByUser?userType=CUSTOMER";
    }

    public final String rrOpSI() {
        String strK3b39g5 = k3b39g5("rfGcTag");
        if (leZeY(strK3b39g5)) {
            return "referral_all";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final boolean rtsRj() {
        return ivfTYNl("isProTipV1Enabled", false);
    }

    public final long rxiMtKDl() {
        return ((long) (gGesuy64("redCarpetCacheTimeInMin", 15) * 60)) * 1000;
    }

    public final String sVizei() {
        String strK3b39g5 = k3b39g5("rfGCShareFallback");
        if (leZeY(strK3b39g5)) {
            return "https://p.paytm.me/xCTH/jsnkcyor";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final boolean sgCXktTD() {
        return ivfTYNl("cbAddSpinWheel", true);
    }

    public final Map sgXstV() {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String strK3b39g5 = k3b39g5("cashbackFlyoutScratchCard");
            if (!leZeY(strK3b39g5)) {
                Db.AAnYcst aAnYcst = aXYSYCVY;
                Intrinsics.checkNotNull(strK3b39g5);
                JsonObject jsonObjectYxejkub = JQAVH.yxejkub(aAnYcst.oZ7qYn(strK3b39g5));
                JsonElement jsonElement = (JsonElement) jsonObjectYxejkub.get("scratch_card_deeplink_url");
                String strDUI84 = null;
                String strDUI85 = (jsonElement == null || (jsonPrimitiveMTWLV6 = JQAVH.mTWLV(jsonElement)) == null) ? null : jsonPrimitiveMTWLV6.dUI84();
                String str = "";
                if (strDUI85 == null) {
                    strDUI85 = "";
                }
                linkedHashMap.put("scratch_card_deeplink_url", strDUI85);
                JsonElement jsonElement2 = (JsonElement) jsonObjectYxejkub.get("earn_scratch_card_deeplink_url");
                String strDUI86 = (jsonElement2 == null || (jsonPrimitiveMTWLV5 = JQAVH.mTWLV(jsonElement2)) == null) ? null : jsonPrimitiveMTWLV5.dUI84();
                if (strDUI86 == null) {
                    strDUI86 = "";
                }
                linkedHashMap.put("earn_scratch_card_deeplink_url", strDUI86);
                JsonElement jsonElement3 = (JsonElement) jsonObjectYxejkub.get("scratch_card_image_url");
                String strDUI87 = (jsonElement3 == null || (jsonPrimitiveMTWLV4 = JQAVH.mTWLV(jsonElement3)) == null) ? null : jsonPrimitiveMTWLV4.dUI84();
                if (strDUI87 == null) {
                    strDUI87 = "";
                }
                linkedHashMap.put("scratch_card_image_url", strDUI87);
                JsonElement jsonElement4 = (JsonElement) jsonObjectYxejkub.get("active_offer_back_arrow_url");
                String strDUI88 = (jsonElement4 == null || (jsonPrimitiveMTWLV3 = JQAVH.mTWLV(jsonElement4)) == null) ? null : jsonPrimitiveMTWLV3.dUI84();
                if (strDUI88 == null) {
                    strDUI88 = "";
                }
                linkedHashMap.put("active_offer_back_arrow_url", strDUI88);
                JsonElement jsonElement5 = (JsonElement) jsonObjectYxejkub.get("scratch_card_item_id");
                String strDUI89 = (jsonElement5 == null || (jsonPrimitiveMTWLV2 = JQAVH.mTWLV(jsonElement5)) == null) ? null : jsonPrimitiveMTWLV2.dUI84();
                if (strDUI89 == null) {
                    strDUI89 = "";
                }
                linkedHashMap.put("scratch_card_item_id", strDUI89);
                JsonElement jsonElement6 = (JsonElement) jsonObjectYxejkub.get("active_offer_item_id");
                if (jsonElement6 != null && (jsonPrimitiveMTWLV = JQAVH.mTWLV(jsonElement6)) != null) {
                    strDUI84 = jsonPrimitiveMTWLV.dUI84();
                }
                if (strDUI84 != null) {
                    str = strDUI84;
                }
                linkedHashMap.put("active_offer_item_id", str);
            }
        } catch (Exception unused) {
        }
        return linkedHashMap;
    }

    public final String supclA() {
        String strK3b39g5 = k3b39g5("ppsScLandingBg");
        if (leZeY(strK3b39g5)) {
            return "#F0000000";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final String sxIF4R1() {
        return k3b39g5("cashbackPostTxnAsyncV6Url");
    }

    public final boolean tF6en9aP() {
        Rp.MY3jR mY3jRZDWsfFRp;
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        return StringsKt.equals((mY3jREszJ2B0a == null || (mY3jRZDWsfFRp = mY3jREszJ2B0a.zDWsfFRp()) == null) ? null : mY3jRZDWsfFRp.aXYSYCVY(), "p4b", true);
    }

    public final boolean tLvuDX9() {
        return ivfTYNl("dtStampAppendInReferralLink", false);
    }

    public final String tV9jQB5() {
        return k3b39g5("cashbackOfferWithTagV4OfferTag");
    }

    public final String u4hrVG5i() {
        String strK3b39g5 = k3b39g5("scratchCardsListImagesv4");
        if (leZeY(strK3b39g5)) {
            return "{\"path\":\"https://webappsstatic.paytm.com/growth/assets/cb/sc_pps/\",\"sclist\":[\"image11.webp\",\"image21.webp\",\"image31.webp\",\"image41.webp\",\"image51.webp\"],\"gold\":\"\",\"collectible\":\"\",\"luckyDraw\":\"lucky_draw1.webp\",\"luckyDrawTop\":\"luckdraw_bg1.webp\",\"locked\":\"Locked1.webp\",\"deal\":\"\",\"postTxn\":\"\",\"collectibleBg\":\"\",\"unsupported\":\"\",\"bonusReward\":\"bonus_reward1.webp\",\"sc_cashback\":\"sc_cashback1.webp\",\"sc_coins\":\"sc_coins1.webp\",\"un_lucky_mega\":\"un_luck_with_mega.webp\",\"lo_lucky_mega\":\"lo_luck_with_mega.webp\",\"un_lucky\":\"un_luckd_without_mega.webp\",\"lo_lucky\":\"lo_luck_without_mega.webp\",\"goldBonusReward\":\"goldBonusReward.webp\"}";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final String uTIfLNK0() {
        return k3b39g5("cashbackMyVoucherFilterV1Url");
    }

    public final String uYRSwDm() {
        return k3b39g5("cashBackMyVouchersV3Url");
    }

    public final int vBYu1(String str, int i10) {
        Integer intOrNull = StringsKt.toIntOrNull(str);
        return intOrNull != null ? intOrNull.intValue() : i10;
    }

    public final String wZvYQ() {
        return k3b39g5("merchant_referral_landing");
    }

    public final String wtGiK9b() {
        String strK3b39g5 = k3b39g5("cbBulkOfferTagUrl");
        if (leZeY(strK3b39g5)) {
            return "https://gateway.paytm.com/api/v4/promocard/supercash/campaigns/bulk-tag";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final String wzitIAJ8() {
        return k3b39g5("cashbackScratchCardById");
    }

    public final String xAepMXB() {
        return k3b39g5("cashbackNewOffersV4");
    }

    public final String xtDvlagA() {
        return k3b39g5("cashbackSelectOfferV4Url");
    }

    public final boolean yRR2N() {
        return ivfTYNl("hidePurpelStrip", false);
    }

    public final String yRhi0ouT() {
        return k3b39g5("referralDashboardV7");
    }

    public final int ydGaB1bU() {
        return jwHWK(this, "goldbackAmount", 0, 2, null);
    }

    public final int yeAakhkZ() {
        return jwHWK(this, "refLandingSnackBarFrequency", 0, 2, null);
    }

    public final boolean yiLiUsMh() {
        return ivfTYNl("isMigrateToNewPps", false);
    }

    public final String yxejkub() {
        return k3b39g5("cbPointPassbookDeeplinkKey");
    }

    public final String z3luKc() {
        return k3b39g5("v2cashbackWordCupGameMapping");
    }

    public final String zDWsfFRp() {
        return k3b39g5("fbcashbackAllOffersV4Url");
    }

    public final List zPJpxWz() {
        return owktvLvb(k3b39g5("cashbackPostTxnEnabledOfferIds"));
    }

    public final String zgyCN88q() {
        String strK3b39g5 = k3b39g5("rfDashboardGcVersion");
        if (leZeY(strK3b39g5)) {
            return "";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final String zlPyDfl() {
        String strK3b39g5 = k3b39g5("points_redeem_points");
        if (leZeY(strK3b39g5)) {
            return "Redeem Points";
        }
        Intrinsics.checkNotNull(strK3b39g5);
        return strK3b39g5;
    }

    public final String sMxPLer() {
        return k3b39g5(aOrlEQzSQza.UWzXVzQLykY);
    }
}
