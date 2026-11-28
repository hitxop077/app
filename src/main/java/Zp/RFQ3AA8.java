package Zp;

import android.content.Context;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRLifafa;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseNewOffersListModal;
import net.one97.paytm.common.entity.vipcashback.GetVIPCashBackOffersListModal;
import net.one97.paytm.common.entity.vipcashback.MerchantCashbackOffer;
import net.one97.paytm.common.entity.vipcashback.MerchantTransactions;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 {
    public static boolean rJCQt16;
    public final Context aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public int q1ORKN;
    public int qLLw0g;
    public final String rjljd6i;
    public int uTIfLNK0;
    public String uYRSwDm;
    public final String zDWsfFRp;
    public final String zPJpxWz;
    public static final C0265RFQ3AA8 yxejkub = new C0265RFQ3AA8(null);
    public static final int mTWLV = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final int aXYSYCVY = 0;
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final int eLbhX59K = 1;
        public static final int zDWsfFRp = 2;
        public static final int ivfTYNl = 3;
        public static final int osx7Pl0E = 4;
        public static final int dUI84 = 5;
        public static final int oZ7qYn = 6;
        public static final int rjljd6i = 7;
        public static final int zPJpxWz = 8;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int aXYSYCVY() {
                return AAnYcst.ivfTYNl;
            }

            public final int dUI84() {
                return AAnYcst.zDWsfFRp;
            }

            public final int eLbhX59K() {
                return AAnYcst.dUI84;
            }

            public final int eszJ2B0a() {
                return AAnYcst.osx7Pl0E;
            }

            public final int ivfTYNl() {
                return AAnYcst.oZ7qYn;
            }

            public final int oZ7qYn() {
                return AAnYcst.eLbhX59K;
            }

            public final int osx7Pl0E() {
                return AAnYcst.aXYSYCVY;
            }

            public final int rjljd6i() {
                return AAnYcst.zPJpxWz;
            }

            public final int zDWsfFRp() {
                return AAnYcst.rjljd6i;
            }

            public MY3jR() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final String aXYSYCVY = "SUCCESS";
        public static final String eLbhX59K = "CANCELLED";

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String aXYSYCVY() {
                return Bv3FS.aXYSYCVY;
            }

            public final String eszJ2B0a() {
                return Bv3FS.eLbhX59K;
            }

            public MY3jR() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final String aXYSYCVY = AddMoneyConstants.STATUS_IN_PROGRESS;
        public static final String eLbhX59K = "INITIALIZED";
        public static final String zDWsfFRp = "ACTIVITING";
        public static final String ivfTYNl = "OFFER_ACTIVATED";
        public static final String osx7Pl0E = "OFFER_ACTIVATED_FAILED";
        public static final String dUI84 = "COMPLETED";
        public static final String oZ7qYn = "EXPIRED";
        public static final String rjljd6i = "GAME_EXPIRED";
        public static final String zPJpxWz = "OFFER_EXPIRED";
        public static final String qLLw0g = "DENIED";
        public static final String q1ORKN = "OFFER_UNACKED";
        public static final String uTIfLNK0 = "USER_OPT_OUT";

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String aXYSYCVY() {
                return GU39Hcg.dUI84;
            }

            public final String dUI84() {
                return GU39Hcg.aXYSYCVY;
            }

            public final String eLbhX59K() {
                return GU39Hcg.qLLw0g;
            }

            public final String eszJ2B0a() {
                return GU39Hcg.zDWsfFRp;
            }

            public final String ivfTYNl() {
                return GU39Hcg.rjljd6i;
            }

            public final String oZ7qYn() {
                return GU39Hcg.ivfTYNl;
            }

            public final String osx7Pl0E() {
                return GU39Hcg.eLbhX59K;
            }

            public final String q1ORKN() {
                return GU39Hcg.uTIfLNK0;
            }

            public final String qLLw0g() {
                return GU39Hcg.q1ORKN;
            }

            public final String rjljd6i() {
                return GU39Hcg.osx7Pl0E;
            }

            public final String zDWsfFRp() {
                return GU39Hcg.oZ7qYn;
            }

            public final String zPJpxWz() {
                return GU39Hcg.zPJpxWz;
            }

            public MY3jR() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final String aXYSYCVY = "EXPIRED";
        public static final String eLbhX59K = "CANCELLED";
        public static final String zDWsfFRp = "INIT";
        public static final String ivfTYNl = "UNSCRATCHED";
        public static final String osx7Pl0E = "SCRATCHED";
        public static final String dUI84 = SFMiYa.TYPE_DIGITAL_GOLD_REDEEMED;
        public static final String oZ7qYn = "LOCKED";
        public static final String rjljd6i = "SPIN_WHEEL";

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String aXYSYCVY() {
                return HicDZW.aXYSYCVY;
            }

            public final String dUI84() {
                return HicDZW.rjljd6i;
            }

            public final String eLbhX59K() {
                return HicDZW.zDWsfFRp;
            }

            public final String eszJ2B0a() {
                return HicDZW.eLbhX59K;
            }

            public final String ivfTYNl() {
                return HicDZW.dUI84;
            }

            public final String oZ7qYn() {
                return HicDZW.ivfTYNl;
            }

            public final String osx7Pl0E() {
                return HicDZW.osx7Pl0E;
            }

            public final String zDWsfFRp() {
                return HicDZW.oZ7qYn;
            }

            public MY3jR() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final String aXYSYCVY = "COMPLETED";

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String eszJ2B0a() {
                return JQAVH.aXYSYCVY;
            }

            public MY3jR() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final String aXYSYCVY = "scratch_card";

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String eszJ2B0a() {
                return LNd998w.aXYSYCVY;
            }

            public MY3jR() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final String aXYSYCVY = "{id}";

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String eszJ2B0a() {
                return Lx1jI.aXYSYCVY;
            }

            public MY3jR() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final int aXYSYCVY = 0;
        public static final C0264MY3jR eszJ2B0a = new C0264MY3jR(null);
        public static final int eLbhX59K = 1;
        public static final int zDWsfFRp = 2;
        public static final int ivfTYNl = 3;
        public static final int osx7Pl0E = 4;
        public static final int dUI84 = 5;
        public static final int oZ7qYn = 6;
        public static final int rjljd6i = 7;
        public static final int zPJpxWz = 8;
        public static final int qLLw0g = 9;
        public static final int q1ORKN = 10;
        public static final int uTIfLNK0 = 11;
        public static final int uYRSwDm = 12;

        /* JADX INFO: renamed from: Zp.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0264MY3jR {
            public /* synthetic */ C0264MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int aXYSYCVY() {
                return MY3jR.rjljd6i;
            }

            public final int dUI84() {
                return MY3jR.osx7Pl0E;
            }

            public final int eLbhX59K() {
                return MY3jR.zPJpxWz;
            }

            public final int eszJ2B0a() {
                return MY3jR.aXYSYCVY;
            }

            public final int ivfTYNl() {
                return MY3jR.ivfTYNl;
            }

            public final int oZ7qYn() {
                return MY3jR.uYRSwDm;
            }

            public final int osx7Pl0E() {
                return MY3jR.uTIfLNK0;
            }

            public final int q1ORKN() {
                return MY3jR.dUI84;
            }

            public final int qLLw0g() {
                return MY3jR.q1ORKN;
            }

            public final int rjljd6i() {
                return MY3jR.zDWsfFRp;
            }

            public final int uTIfLNK0() {
                return MY3jR.qLLw0g;
            }

            public final int zDWsfFRp() {
                return MY3jR.oZ7qYn;
            }

            public final int zPJpxWz() {
                return MY3jR.eLbhX59K;
            }

            public C0264MY3jR() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final String aXYSYCVY = CJRLifafa.LIFAFA_TYPE_GOLDBACK;
        public static final String eLbhX59K = "CASHBACK";
        public static final String zDWsfFRp = "CROSS_PROMO";
        public static final String ivfTYNl = CJRLifafa.LIFAFA_TYPE_DEAL;
        public static final String osx7Pl0E = "CLUB_DEAL_CASHBACK";
        public static final String dUI84 = "CLUB_DEAL_COINS";

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String aXYSYCVY() {
                return N1vNRFSd.osx7Pl0E;
            }

            public final String eLbhX59K() {
                return N1vNRFSd.dUI84;
            }

            public final String eszJ2B0a() {
                return N1vNRFSd.eLbhX59K;
            }

            public final String ivfTYNl() {
                return N1vNRFSd.ivfTYNl;
            }

            public final String osx7Pl0E() {
                return N1vNRFSd.aXYSYCVY;
            }

            public final String zDWsfFRp() {
                return N1vNRFSd.zDWsfFRp;
            }

            public MY3jR() {
            }
        }
    }

    /* JADX INFO: renamed from: Zp.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0265RFQ3AA8 {
        public /* synthetic */ C0265RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(boolean z10) {
            RFQ3AA8.rJCQt16 = z10;
        }

        public C0265RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final String aXYSYCVY = SFMiYa.TYPE_DIGITAL_GOLD_BACK;
        public static final String eLbhX59K = "cashback";
        public static final String zDWsfFRp = "crosspromo";
        public static final String ivfTYNl = "deal";
        public static final String osx7Pl0E = "upi";
        public static final String dUI84 = "ppbl";

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String aXYSYCVY() {
                return W7Cnq5.zDWsfFRp;
            }

            public final String eLbhX59K() {
                return W7Cnq5.ivfTYNl;
            }

            public final String eszJ2B0a() {
                return W7Cnq5.eLbhX59K;
            }

            public final String ivfTYNl() {
                return W7Cnq5.dUI84;
            }

            public final String osx7Pl0E() {
                return W7Cnq5.osx7Pl0E;
            }

            public final String zDWsfFRp() {
                return W7Cnq5.aXYSYCVY;
            }

            public MY3jR() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final String aXYSYCVY = SFMiYa.TYPE_DIGITAL_GOLD_REDEEMED;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String eszJ2B0a() {
                return XbU7b.aXYSYCVY;
            }

            public MY3jR() {
            }
        }
    }

    public RFQ3AA8(boolean z10) {
        this.eszJ2B0a = z10;
        Context applicationContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.aXYSYCVY = applicationContext;
        this.eLbhX59K = "after_id";
        this.zDWsfFRp = "status";
        this.ivfTYNl = SFConstants.VIEW_TAG_STAGE;
        this.osx7Pl0E = "page_number";
        this.dUI84 = "page_size";
        this.oZ7qYn = "offer_tag";
        this.rjljd6i = "page_offset";
        this.zPJpxWz = "oldest_txn_time";
        this.qLLw0g = 1;
        this.q1ORKN = 1;
        this.uTIfLNK0 = 1;
        this.uYRSwDm = "";
    }

    public final CJRCommonNetworkCall aXYSYCVY(PaytmCommonApiListener apiListener, String str, String screenName, boolean z10, boolean z11) throws UnsupportedEncodingException {
        String str2;
        IJRPaytmDataModel getVIPCashBackOffersListModal;
        Intrinsics.checkNotNullParameter(apiListener, "apiListener");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (z11) {
            this.qLLw0g = 1;
        }
        if (z10) {
            String strBJd1xA = Tp.N1vNRFSd.eszJ2B0a.bJd1xA();
            str2 = strBJd1xA != null ? strBJd1xA : "";
            getVIPCashBackOffersListModal = new MerchantCashbackOffer();
        } else {
            String strELbhX59K = Tp.N1vNRFSd.eszJ2B0a.eLbhX59K();
            str2 = strELbhX59K != null ? strELbhX59K : "";
            getVIPCashBackOffersListModal = new GetVIPCashBackOffersListModal();
        }
        String str3 = this.zDWsfFRp;
        GU39Hcg.MY3jR mY3jR = GU39Hcg.eszJ2B0a;
        String str4 = str2 + "?" + str3 + SFMiYa.EQUAL_TO + mY3jR.osx7Pl0E() + "," + mY3jR.dUI84() + "," + mY3jR.aXYSYCVY() + "," + mY3jR.q1ORKN() + "&" + this.osx7Pl0E + SFMiYa.EQUAL_TO + this.qLLw0g + "&" + this.dUI84 + "=20";
        if (!TextUtils.isEmpty(str)) {
            String str5 = this.oZ7qYn;
            String strEncode = URLEncoder.encode(str, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            str4 = str4 + "&" + str5 + SFMiYa.EQUAL_TO + StringsKt.replace$default(strEncode, ku.XbU7b.ANY_NON_NULL_MARKER, "%20", false, 4, (Object) null);
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = CommonMethods.eszJ2B0a.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str4).setRequestHeaders(ivfTYNl()).setModel(getVIPCashBackOffersListModal).setScreenName(screenName).setPaytmCommonApiListener(apiListener).build();
        Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
        return cJRCommonNetworkCallBuild;
    }

    public final CJRCommonNetworkCall dUI84(PaytmCommonApiListener apiListener, String str, int i10, int i11, String screenName) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(apiListener, "apiListener");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        String strCSo0B = this.eszJ2B0a ? Tp.N1vNRFSd.eszJ2B0a.cSo0B() : Tp.N1vNRFSd.eszJ2B0a.xAepMXB();
        String str2 = strCSo0B + "?" + this.eLbhX59K + SFMiYa.EQUAL_TO + i10 + "&" + this.osx7Pl0E + SFMiYa.EQUAL_TO + this.uTIfLNK0 + "&" + this.dUI84 + "=20&" + this.rjljd6i + SFMiYa.EQUAL_TO + i11;
        if (!TextUtils.isEmpty(str)) {
            String str3 = this.oZ7qYn;
            String strEncode = URLEncoder.encode(str, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            str2 = str2 + "&" + str3 + SFMiYa.EQUAL_TO + StringsKt.replace$default(strEncode, ku.XbU7b.ANY_NON_NULL_MARKER, "%20", false, 4, (Object) null);
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = CommonMethods.eszJ2B0a.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str2).setRequestHeaders(ivfTYNl()).setModel(new CashBackBaseNewOffersListModal()).setScreenName(screenName).setPaytmCommonApiListener(apiListener).build();
        Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
        return cJRCommonNetworkCallBuild;
    }

    public final Context eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final HashMap ivfTYNl() {
        return CommonMethods.eszJ2B0a.gOqrBax();
    }

    public final int oZ7qYn() {
        return this.qLLw0g;
    }

    public final CJRCommonNetworkCall osx7Pl0E(PaytmCommonApiListener apiListener, String gameId, String stages, String screenName) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(apiListener, "apiListener");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(stages, "stages");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        String strOZuW0 = Tp.N1vNRFSd.eszJ2B0a.oZuW0();
        if (strOZuW0 == null) {
            strOZuW0 = "";
        }
        if (strOZuW0.length() == 0) {
            strOZuW0 = "https://gateway.paytm.com/api/v1/mpromocard/supercash/{id}/transactions";
        }
        String strReplace$default = StringsKt.replace$default(strOZuW0, Lx1jI.eszJ2B0a.eszJ2B0a(), gameId, false, 4, (Object) null);
        String str = this.ivfTYNl;
        String str2 = this.dUI84;
        String str3 = this.zPJpxWz;
        String strEncode = URLEncoder.encode(this.uYRSwDm, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = CommonMethods.eszJ2B0a.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strReplace$default + "?game_id=" + gameId + "&" + str + SFMiYa.EQUAL_TO + stages + "&" + str2 + "=20&" + str3 + SFMiYa.EQUAL_TO + StringsKt.replace$default(strEncode, " ", "%20", false, 4, (Object) null)).setRequestHeaders(ivfTYNl()).setModel(new MerchantTransactions()).setScreenName(screenName).setPaytmCommonApiListener(apiListener).build();
        Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
        return cJRCommonNetworkCallBuild;
    }

    public final void q1ORKN(int i10) {
        this.qLLw0g = i10;
    }

    public final void qLLw0g(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uYRSwDm = str;
    }

    public final int rjljd6i() {
        return this.q1ORKN;
    }

    public final void uTIfLNK0(int i10) {
        this.q1ORKN = i10;
    }

    public final void uYRSwDm(int i10) {
        this.uTIfLNK0 = i10;
    }

    public final CJRCommonNetworkCall zDWsfFRp(PaytmCommonApiListener apiListener, String str, String screenName, boolean z10) throws UnsupportedEncodingException {
        String str2;
        IJRPaytmDataModel getVIPCashBackOffersListModal;
        Intrinsics.checkNotNullParameter(apiListener, "apiListener");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (z10) {
            String strBJd1xA = Tp.N1vNRFSd.eszJ2B0a.bJd1xA();
            str2 = strBJd1xA != null ? strBJd1xA : "";
            getVIPCashBackOffersListModal = new MerchantCashbackOffer();
        } else {
            String strELbhX59K = Tp.N1vNRFSd.eszJ2B0a.eLbhX59K();
            str2 = strELbhX59K != null ? strELbhX59K : "";
            getVIPCashBackOffersListModal = new GetVIPCashBackOffersListModal();
        }
        String str3 = this.zDWsfFRp;
        GU39Hcg.MY3jR mY3jR = GU39Hcg.eszJ2B0a;
        String str4 = str2 + "?" + str3 + SFMiYa.EQUAL_TO + mY3jR.zDWsfFRp() + "," + mY3jR.ivfTYNl() + "," + mY3jR.zPJpxWz() + "," + mY3jR.qLLw0g() + "," + mY3jR.eLbhX59K() + "&" + this.osx7Pl0E + SFMiYa.EQUAL_TO + this.q1ORKN + "&" + this.dUI84 + "=20";
        if (!TextUtils.isEmpty(str)) {
            String str5 = this.oZ7qYn;
            String strEncode = URLEncoder.encode(str, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            str4 = str4 + "&" + str5 + SFMiYa.EQUAL_TO + StringsKt.replace$default(strEncode, ku.XbU7b.ANY_NON_NULL_MARKER, "%20", false, 4, (Object) null);
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = CommonMethods.eszJ2B0a.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str4).setRequestHeaders(ivfTYNl()).setModel(getVIPCashBackOffersListModal).setScreenName(screenName).setPaytmCommonApiListener(apiListener).build();
        Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
        return cJRCommonNetworkCallBuild;
    }

    public final int zPJpxWz() {
        return this.uTIfLNK0;
    }
}
