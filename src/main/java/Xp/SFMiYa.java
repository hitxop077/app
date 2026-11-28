package Xp;

import Cb.FjjWA4N;
import Cb.GMtmhHQ;
import Cb.HUwff;
import Cb.KpPYc30;
import Cb.QChIE25g;
import Cb.RNKsLmd;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b^\b\u0007\u0018\u0000 \u0082\u00012\u00020\u0001:\u0004\u0083\u0001\u0084\u0001Bÿ\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J'\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u00101\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R0\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b2\u00103\u0012\u0004\b8\u00101\u001a\u0004\b4\u00105\"\u0004\b6\u00107R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b9\u0010:\u0012\u0004\b>\u00101\u001a\u0004\b2\u0010;\"\u0004\b<\u0010=R*\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b?\u0010:\u0012\u0004\bB\u00101\u001a\u0004\b@\u0010;\"\u0004\bA\u0010=R*\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bC\u0010:\u0012\u0004\bF\u00101\u001a\u0004\bD\u0010;\"\u0004\bE\u0010=R*\u0010\f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b,\u0010:\u0012\u0004\bI\u00101\u001a\u0004\bG\u0010;\"\u0004\bH\u0010=R*\u0010\r\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bG\u0010:\u0012\u0004\bL\u00101\u001a\u0004\bJ\u0010;\"\u0004\bK\u0010=R*\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b@\u0010:\u0012\u0004\bN\u00101\u001a\u0004\b9\u0010;\"\u0004\bM\u0010=R*\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bO\u0010:\u0012\u0004\bR\u00101\u001a\u0004\bP\u0010;\"\u0004\bQ\u0010=R*\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bS\u0010:\u0012\u0004\bV\u00101\u001a\u0004\bT\u0010;\"\u0004\bU\u0010=R*\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bW\u0010:\u0012\u0004\bZ\u00101\u001a\u0004\bX\u0010;\"\u0004\bY\u0010=R*\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b[\u0010:\u0012\u0004\b]\u00101\u001a\u0004\b[\u0010;\"\u0004\b\\\u0010=R*\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010:\u0012\u0004\b_\u00101\u001a\u0004\bS\u0010;\"\u0004\b^\u0010=R*\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b`\u0010a\u0012\u0004\bf\u00101\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR*\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bg\u0010a\u0012\u0004\bj\u00101\u001a\u0004\bh\u0010c\"\u0004\bi\u0010eR*\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bk\u0010+\u0012\u0004\bn\u00101\u001a\u0004\bl\u0010-\"\u0004\bm\u0010/R*\u0010\u0018\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bo\u0010a\u0012\u0004\bq\u00101\u001a\u0004\bC\u0010c\"\u0004\bp\u0010eR*\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\br\u0010+\u0012\u0004\bt\u00101\u001a\u0004\bW\u0010-\"\u0004\bs\u0010/R*\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bu\u0010a\u0012\u0004\bw\u00101\u001a\u0004\bO\u0010c\"\u0004\bv\u0010eR*\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bx\u0010:\u0012\u0004\b{\u00101\u001a\u0004\by\u0010;\"\u0004\bz\u0010=R8\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u001a\n\u0004\b|\u0010}\u0012\u0005\b\u0081\u0001\u00101\u001a\u0004\b?\u0010~\"\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0085\u0001"}, d2 = {"LXp/SFMiYa;", "", "", "seen0", "id", "", "LXp/Gyx10a;", "stages", "", "ctaDeeplink", "offerTitle", "backgroundImageUrl", "offerImageUrl", "offerSubtitle", "ctaText", "tnc", "campaignName", "importantTerms", "validUpto", "shortDescription", "", "autoActivate", "showGameProgress", "offerTypeId", "gmv", "totalRequiredTxnValue", "optedIn", "campaignDeeplink", "", "customKv", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILjava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Map;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "uTIfLNK0", "(LXp/SFMiYa;LBb/LNd998w;LAb/XbU7b;)V", "eszJ2B0a", "Ljava/lang/Integer;", "osx7Pl0E", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "getId$annotations", "()V", "aXYSYCVY", "Ljava/util/List;", "getStages", "()Ljava/util/List;", "setStages", "(Ljava/util/List;)V", "getStages$annotations", "eLbhX59K", "Ljava/lang/String;", "()Ljava/lang/String;", "setCtaDeeplink", "(Ljava/lang/String;)V", "getCtaDeeplink$annotations", "zDWsfFRp", "oZ7qYn", "setOfferTitle", "getOfferTitle$annotations", "ivfTYNl", "getBackgroundImageUrl", "setBackgroundImageUrl", "getBackgroundImageUrl$annotations", "dUI84", "setOfferImageUrl", "getOfferImageUrl$annotations", "getOfferSubtitle", "setOfferSubtitle", "getOfferSubtitle$annotations", "setCtaText", "getCtaText$annotations", "rjljd6i", "getTnc", "setTnc", "getTnc$annotations", "zPJpxWz", "getCampaignName", "setCampaignName", "getCampaignName$annotations", "qLLw0g", "getImportantTerms", "setImportantTerms", "getImportantTerms$annotations", "q1ORKN", "setValidUpto", "getValidUpto$annotations", "setShortDescription", "getShortDescription$annotations", "uYRSwDm", "Ljava/lang/Boolean;", "getAutoActivate", "()Ljava/lang/Boolean;", "setAutoActivate", "(Ljava/lang/Boolean;)V", "getAutoActivate$annotations", "yxejkub", "getShowGameProgress", "setShowGameProgress", "getShowGameProgress$annotations", "mTWLV", "getOfferTypeId", "setOfferTypeId", "getOfferTypeId$annotations", "rJCQt16", "setGmv", "getGmv$annotations", "jAM6dcNA", "setTotalRequiredTxnValue", "getTotalRequiredTxnValue$annotations", "rtsRj", "setOptedIn", "getOptedIn$annotations", "oyaOvpOs", "getCampaignDeeplink", "setCampaignDeeplink", "getCampaignDeeplink$annotations", "n84TFkA9", "Ljava/util/Map;", "()Ljava/util/Map;", "setCustomKv", "(Ljava/util/Map;)V", "getCustomKv$annotations", "Companion", "MY3jR", "AAnYcst", "cashback-multiplatform"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMiYa {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final p739yb.AAnYcst[] bsO5Vo;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public List stages;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public String offerSubtitle;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public String ctaDeeplink;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public Integer id;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public String backgroundImageUrl;

    /* JADX INFO: renamed from: jAM6dcNA, reason: from kotlin metadata */
    public Integer totalRequiredTxnValue;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata */
    public Integer offerTypeId;

    /* JADX INFO: renamed from: n84TFkA9, reason: from kotlin metadata */
    public Map customKv;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public String ctaText;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public String offerImageUrl;

    /* JADX INFO: renamed from: oyaOvpOs, reason: from kotlin metadata */
    public String campaignDeeplink;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
    public String validUpto;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    public String importantTerms;

    /* JADX INFO: renamed from: rJCQt16, reason: from kotlin metadata */
    public Boolean gmv;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public String tnc;

    /* JADX INFO: renamed from: rtsRj, reason: from kotlin metadata */
    public Boolean optedIn;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata */
    public String shortDescription;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata */
    public Boolean autoActivate;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata */
    public Boolean showGameProgress;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public String offerTitle;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public String campaignName;

    /* JADX INFO: renamed from: Xp.SFMiYa$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return MY3jR.eszJ2B0a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR implements GMtmhHQ {
        private static final Ab.XbU7b descriptor;
        public static final MY3jR eszJ2B0a;

        static {
            MY3jR mY3jR = new MY3jR();
            eszJ2B0a = mY3jR;
            KpPYc30 kpPYc30 = new KpPYc30("net.one97.paytm.vipcashback.kmp.vipmodel.cashback.SupercashCampaignDetailModel", mY3jR, 21);
            kpPYc30.uYRSwDm("id", true);
            kpPYc30.uYRSwDm("stages", true);
            kpPYc30.uYRSwDm("cta_deeplink", true);
            kpPYc30.uYRSwDm("offer_title", true);
            kpPYc30.uYRSwDm("background_image_url", true);
            kpPYc30.uYRSwDm("offer_image_url", true);
            kpPYc30.uYRSwDm("offer_subtitle", true);
            kpPYc30.uYRSwDm("cta_text", true);
            kpPYc30.uYRSwDm("tnc", true);
            kpPYc30.uYRSwDm("campaign", true);
            kpPYc30.uYRSwDm("important_terms", true);
            kpPYc30.uYRSwDm("valid_upto", true);
            kpPYc30.uYRSwDm("short_description", true);
            kpPYc30.uYRSwDm("auto_activate", true);
            kpPYc30.uYRSwDm("show_game_progress", true);
            kpPYc30.uYRSwDm("offer_type_id", true);
            kpPYc30.uYRSwDm("gmv", true);
            kpPYc30.uYRSwDm("total_required_txn_value", true);
            kpPYc30.uYRSwDm("opted_in", true);
            kpPYc30.uYRSwDm("campaign_deeplink", true);
            kpPYc30.uYRSwDm("custom_kv", true);
            descriptor = kpPYc30;
        }

        @Override // p739yb.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final SFMiYa deserialize(Bb.N1vNRFSd decoder) {
            int i10;
            Integer num;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            String str11;
            Boolean bool;
            Integer num2;
            Boolean bool2;
            Integer num3;
            Boolean bool3;
            List list;
            Boolean bool4;
            String str12;
            Map map;
            List list2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            Ab.XbU7b xbU7b = descriptor;
            Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
            p739yb.AAnYcst[] aAnYcstArr = SFMiYa.bsO5Vo;
            if (rfq3aa8ELbhX59K.rjljd6i()) {
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                Integer num4 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, rNKsLmd, null);
                List list3 = (List) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, aAnYcstArr[1], null);
                HUwff hUwff = HUwff.eszJ2B0a;
                String str13 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 2, hUwff, null);
                String str14 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, hUwff, null);
                String str15 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, hUwff, null);
                String str16 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, hUwff, null);
                String str17 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 6, hUwff, null);
                String str18 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 7, hUwff, null);
                String str19 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 8, hUwff, null);
                String str20 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 9, hUwff, null);
                String str21 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 10, hUwff, null);
                String str22 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 11, hUwff, null);
                String str23 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 12, hUwff, null);
                Cb.GU39Hcg gU39Hcg = Cb.GU39Hcg.eszJ2B0a;
                Boolean bool5 = (Boolean) rfq3aa8ELbhX59K.fk0tr(xbU7b, 13, gU39Hcg, null);
                Boolean bool6 = (Boolean) rfq3aa8ELbhX59K.fk0tr(xbU7b, 14, gU39Hcg, null);
                Integer num5 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 15, rNKsLmd, null);
                Boolean bool7 = (Boolean) rfq3aa8ELbhX59K.fk0tr(xbU7b, 16, gU39Hcg, null);
                Integer num6 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 17, rNKsLmd, null);
                i10 = 2097151;
                num = num4;
                bool = (Boolean) rfq3aa8ELbhX59K.fk0tr(xbU7b, 18, gU39Hcg, null);
                num2 = num6;
                str11 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 19, hUwff, null);
                str7 = str14;
                str10 = str19;
                str6 = str15;
                str12 = str13;
                list = list3;
                map = (Map) rfq3aa8ELbhX59K.fk0tr(xbU7b, 20, aAnYcstArr[20], null);
                str9 = str20;
                str2 = str18;
                str5 = str17;
                bool2 = bool7;
                num3 = num5;
                bool3 = bool6;
                bool4 = bool5;
                str = str23;
                str8 = str22;
                str4 = str21;
                str3 = str16;
            } else {
                int i11 = 20;
                int i12 = 1;
                boolean z10 = true;
                Map map2 = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                String str28 = null;
                String str29 = null;
                List list4 = null;
                String str30 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                Boolean bool8 = null;
                Boolean bool9 = null;
                Integer num7 = null;
                Boolean bool10 = null;
                Integer num8 = null;
                Boolean bool11 = null;
                String str34 = null;
                Integer num9 = null;
                i10 = 0;
                String str35 = null;
                while (z10) {
                    int i13 = i11;
                    int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                    switch (iC1pvtY) {
                        case -1:
                            list2 = list4;
                            z10 = false;
                            list4 = list2;
                            str35 = str35;
                            map2 = map2;
                            i11 = 20;
                            i12 = 1;
                            str34 = str34;
                            break;
                        case 0:
                            list2 = list4;
                            num9 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, RNKsLmd.eszJ2B0a, num9);
                            i10 |= 1;
                            list4 = list2;
                            str35 = str35;
                            map2 = map2;
                            i11 = 20;
                            i12 = 1;
                            str34 = str34;
                            break;
                        case 1:
                            List list5 = list4;
                            str34 = str34;
                            int i14 = i12;
                            i10 |= 2;
                            list4 = (List) rfq3aa8ELbhX59K.fk0tr(xbU7b, i14, aAnYcstArr[i12], list5);
                            str35 = str35;
                            i12 = i14;
                            map2 = map2;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 2:
                            str34 = str34;
                            str35 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 2, HUwff.eszJ2B0a, str35);
                            i10 |= 4;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 3:
                            str34 = str34;
                            str29 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, HUwff.eszJ2B0a, str29);
                            i10 |= 8;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 4:
                            str34 = str34;
                            str28 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, HUwff.eszJ2B0a, str28);
                            i10 |= 16;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 5:
                            str34 = str34;
                            str25 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, HUwff.eszJ2B0a, str25);
                            i10 |= 32;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 6:
                            str34 = str34;
                            str27 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 6, HUwff.eszJ2B0a, str27);
                            i10 |= 64;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 7:
                            str34 = str34;
                            str24 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 7, HUwff.eszJ2B0a, str24);
                            i10 |= 128;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 8:
                            str34 = str34;
                            str32 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 8, HUwff.eszJ2B0a, str32);
                            i10 |= 256;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 9:
                            str34 = str34;
                            str31 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 9, HUwff.eszJ2B0a, str31);
                            i10 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 10:
                            str34 = str34;
                            str26 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 10, HUwff.eszJ2B0a, str26);
                            i10 |= RedirectTrail.MAX_SERIALIZED_LEN;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 11:
                            str34 = str34;
                            str30 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 11, HUwff.eszJ2B0a, str30);
                            i10 |= EmiUtil.EMI_PLAN_REQUEST_CODE;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 12:
                            str34 = str34;
                            str33 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 12, HUwff.eszJ2B0a, str33);
                            i10 |= 4096;
                            bool8 = bool8;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 13:
                            str34 = str34;
                            bool8 = (Boolean) rfq3aa8ELbhX59K.fk0tr(xbU7b, 13, Cb.GU39Hcg.eszJ2B0a, bool8);
                            i10 |= 8192;
                            bool9 = bool9;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 14:
                            str34 = str34;
                            bool9 = (Boolean) rfq3aa8ELbhX59K.fk0tr(xbU7b, 14, Cb.GU39Hcg.eszJ2B0a, bool9);
                            i10 |= p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                            num7 = num7;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 15:
                            str34 = str34;
                            num7 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 15, RNKsLmd.eszJ2B0a, num7);
                            i10 |= p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
                            bool10 = bool10;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 16:
                            str34 = str34;
                            bool10 = (Boolean) rfq3aa8ELbhX59K.fk0tr(xbU7b, 16, Cb.GU39Hcg.eszJ2B0a, bool10);
                            i10 |= 65536;
                            num8 = num8;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 17:
                            str34 = str34;
                            num8 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 17, RNKsLmd.eszJ2B0a, num8);
                            i10 |= 131072;
                            bool11 = bool11;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 18:
                            str34 = str34;
                            bool11 = (Boolean) rfq3aa8ELbhX59K.fk0tr(xbU7b, 18, Cb.GU39Hcg.eszJ2B0a, bool11);
                            i10 |= 262144;
                            map2 = map2;
                            list4 = list4;
                            i11 = 20;
                            str34 = str34;
                            break;
                        case 19:
                            i10 |= 524288;
                            map2 = map2;
                            list4 = list4;
                            str34 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 19, HUwff.eszJ2B0a, str34);
                            i11 = 20;
                            break;
                        case 20:
                            map2 = (Map) rfq3aa8ELbhX59K.fk0tr(xbU7b, i13, aAnYcstArr[i13], map2);
                            i10 |= 1048576;
                            i11 = i13;
                            list4 = list4;
                            break;
                        default:
                            throw new p739yb.AXWzg4r(iC1pvtY);
                    }
                }
                num = num9;
                str = str33;
                str2 = str24;
                str3 = str25;
                str4 = str26;
                str5 = str27;
                str6 = str28;
                str7 = str29;
                str8 = str30;
                str9 = str31;
                str10 = str32;
                str11 = str34;
                bool = bool11;
                num2 = num8;
                bool2 = bool10;
                num3 = num7;
                bool3 = bool9;
                list = list4;
                bool4 = bool8;
                str12 = str35;
                map = map2;
            }
            int i15 = i10;
            rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
            return new SFMiYa(i15, num, list, str12, str7, str6, str3, str5, str2, str10, str9, str4, str8, str, bool4, bool3, num3, bool2, num2, bool, str11, map, null);
        }

        @Override // Cb.GMtmhHQ
        public final p739yb.AAnYcst[] childSerializers() {
            p739yb.AAnYcst[] aAnYcstArr = SFMiYa.bsO5Vo;
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            p739yb.AAnYcst aAnYcstMTWLV = p768zb.MY3jR.mTWLV(rNKsLmd);
            p739yb.AAnYcst aAnYcstMTWLV2 = p768zb.MY3jR.mTWLV(aAnYcstArr[1]);
            HUwff hUwff = HUwff.eszJ2B0a;
            p739yb.AAnYcst aAnYcstMTWLV3 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV4 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV5 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV6 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV7 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV8 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV9 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV10 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV11 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV12 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV13 = p768zb.MY3jR.mTWLV(hUwff);
            Cb.GU39Hcg gU39Hcg = Cb.GU39Hcg.eszJ2B0a;
            return new p739yb.AAnYcst[]{aAnYcstMTWLV, aAnYcstMTWLV2, aAnYcstMTWLV3, aAnYcstMTWLV4, aAnYcstMTWLV5, aAnYcstMTWLV6, aAnYcstMTWLV7, aAnYcstMTWLV8, aAnYcstMTWLV9, aAnYcstMTWLV10, aAnYcstMTWLV11, aAnYcstMTWLV12, aAnYcstMTWLV13, p768zb.MY3jR.mTWLV(gU39Hcg), p768zb.MY3jR.mTWLV(gU39Hcg), p768zb.MY3jR.mTWLV(rNKsLmd), p768zb.MY3jR.mTWLV(gU39Hcg), p768zb.MY3jR.mTWLV(rNKsLmd), p768zb.MY3jR.mTWLV(gU39Hcg), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(aAnYcstArr[20])};
        }

        @Override // p739yb.VI3TfJlk
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public final void serialize(Bb.XbU7b encoder, SFMiYa value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ab.XbU7b xbU7b = descriptor;
            Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
            SFMiYa.uTIfLNK0(value, lNd998wELbhX59K, xbU7b);
            lNd998wELbhX59K.aXYSYCVY(xbU7b);
        }

        @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
        public final Ab.XbU7b getDescriptor() {
            return descriptor;
        }

        @Override // Cb.GMtmhHQ
        public p739yb.AAnYcst[] typeParametersSerializers() {
            return GMtmhHQ.MY3jR.eszJ2B0a(this);
        }
    }

    static {
        Cb.N1vNRFSd n1vNRFSd = new Cb.N1vNRFSd(Gyx10a.MY3jR.eszJ2B0a);
        HUwff hUwff = HUwff.eszJ2B0a;
        bsO5Vo = new p739yb.AAnYcst[]{null, n1vNRFSd, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new QChIE25g(hUwff, hUwff)};
    }

    public /* synthetic */ SFMiYa(int i10, Integer num, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Boolean bool, Boolean bool2, Integer num2, Boolean bool3, Integer num3, Boolean bool4, String str12, Map map, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.id = null;
        } else {
            this.id = num;
        }
        if ((i10 & 2) == 0) {
            this.stages = null;
        } else {
            this.stages = list;
        }
        if ((i10 & 4) == 0) {
            this.ctaDeeplink = null;
        } else {
            this.ctaDeeplink = str;
        }
        if ((i10 & 8) == 0) {
            this.offerTitle = null;
        } else {
            this.offerTitle = str2;
        }
        if ((i10 & 16) == 0) {
            this.backgroundImageUrl = null;
        } else {
            this.backgroundImageUrl = str3;
        }
        if ((i10 & 32) == 0) {
            this.offerImageUrl = null;
        } else {
            this.offerImageUrl = str4;
        }
        if ((i10 & 64) == 0) {
            this.offerSubtitle = null;
        } else {
            this.offerSubtitle = str5;
        }
        if ((i10 & 128) == 0) {
            this.ctaText = null;
        } else {
            this.ctaText = str6;
        }
        if ((i10 & 256) == 0) {
            this.tnc = null;
        } else {
            this.tnc = str7;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0) {
            this.campaignName = null;
        } else {
            this.campaignName = str8;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) == 0) {
            this.importantTerms = null;
        } else {
            this.importantTerms = str9;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0) {
            this.validUpto = null;
        } else {
            this.validUpto = str10;
        }
        if ((i10 & 4096) == 0) {
            this.shortDescription = null;
        } else {
            this.shortDescription = str11;
        }
        if ((i10 & 8192) == 0) {
            this.autoActivate = null;
        } else {
            this.autoActivate = bool;
        }
        if ((i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) == 0) {
            this.showGameProgress = null;
        } else {
            this.showGameProgress = bool2;
        }
        if ((32768 & i10) == 0) {
            this.offerTypeId = null;
        } else {
            this.offerTypeId = num2;
        }
        if ((65536 & i10) == 0) {
            this.gmv = null;
        } else {
            this.gmv = bool3;
        }
        if ((131072 & i10) == 0) {
            this.totalRequiredTxnValue = null;
        } else {
            this.totalRequiredTxnValue = num3;
        }
        if ((262144 & i10) == 0) {
            this.optedIn = null;
        } else {
            this.optedIn = bool4;
        }
        if ((524288 & i10) == 0) {
            this.campaignDeeplink = null;
        } else {
            this.campaignDeeplink = str12;
        }
        if ((i10 & 1048576) == 0) {
            this.customKv = null;
        } else {
            this.customKv = map;
        }
    }

    public static final /* synthetic */ void uTIfLNK0(SFMiYa self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = bsO5Vo;
        if (output.rtsRj(serialDesc, 0) || self.id != null) {
            output.uTIfLNK0(serialDesc, 0, RNKsLmd.eszJ2B0a, self.id);
        }
        if (output.rtsRj(serialDesc, 1) || self.stages != null) {
            output.uTIfLNK0(serialDesc, 1, aAnYcstArr[1], self.stages);
        }
        if (output.rtsRj(serialDesc, 2) || self.ctaDeeplink != null) {
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.ctaDeeplink);
        }
        if (output.rtsRj(serialDesc, 3) || self.offerTitle != null) {
            output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.offerTitle);
        }
        if (output.rtsRj(serialDesc, 4) || self.backgroundImageUrl != null) {
            output.uTIfLNK0(serialDesc, 4, HUwff.eszJ2B0a, self.backgroundImageUrl);
        }
        if (output.rtsRj(serialDesc, 5) || self.offerImageUrl != null) {
            output.uTIfLNK0(serialDesc, 5, HUwff.eszJ2B0a, self.offerImageUrl);
        }
        if (output.rtsRj(serialDesc, 6) || self.offerSubtitle != null) {
            output.uTIfLNK0(serialDesc, 6, HUwff.eszJ2B0a, self.offerSubtitle);
        }
        if (output.rtsRj(serialDesc, 7) || self.ctaText != null) {
            output.uTIfLNK0(serialDesc, 7, HUwff.eszJ2B0a, self.ctaText);
        }
        if (output.rtsRj(serialDesc, 8) || self.tnc != null) {
            output.uTIfLNK0(serialDesc, 8, HUwff.eszJ2B0a, self.tnc);
        }
        if (output.rtsRj(serialDesc, 9) || self.campaignName != null) {
            output.uTIfLNK0(serialDesc, 9, HUwff.eszJ2B0a, self.campaignName);
        }
        if (output.rtsRj(serialDesc, 10) || self.importantTerms != null) {
            output.uTIfLNK0(serialDesc, 10, HUwff.eszJ2B0a, self.importantTerms);
        }
        if (output.rtsRj(serialDesc, 11) || self.validUpto != null) {
            output.uTIfLNK0(serialDesc, 11, HUwff.eszJ2B0a, self.validUpto);
        }
        if (output.rtsRj(serialDesc, 12) || self.shortDescription != null) {
            output.uTIfLNK0(serialDesc, 12, HUwff.eszJ2B0a, self.shortDescription);
        }
        if (output.rtsRj(serialDesc, 13) || self.autoActivate != null) {
            output.uTIfLNK0(serialDesc, 13, Cb.GU39Hcg.eszJ2B0a, self.autoActivate);
        }
        if (output.rtsRj(serialDesc, 14) || self.showGameProgress != null) {
            output.uTIfLNK0(serialDesc, 14, Cb.GU39Hcg.eszJ2B0a, self.showGameProgress);
        }
        if (output.rtsRj(serialDesc, 15) || self.offerTypeId != null) {
            output.uTIfLNK0(serialDesc, 15, RNKsLmd.eszJ2B0a, self.offerTypeId);
        }
        if (output.rtsRj(serialDesc, 16) || self.gmv != null) {
            output.uTIfLNK0(serialDesc, 16, Cb.GU39Hcg.eszJ2B0a, self.gmv);
        }
        if (output.rtsRj(serialDesc, 17) || self.totalRequiredTxnValue != null) {
            output.uTIfLNK0(serialDesc, 17, RNKsLmd.eszJ2B0a, self.totalRequiredTxnValue);
        }
        if (output.rtsRj(serialDesc, 18) || self.optedIn != null) {
            output.uTIfLNK0(serialDesc, 18, Cb.GU39Hcg.eszJ2B0a, self.optedIn);
        }
        if (output.rtsRj(serialDesc, 19) || self.campaignDeeplink != null) {
            output.uTIfLNK0(serialDesc, 19, HUwff.eszJ2B0a, self.campaignDeeplink);
        }
        if (!output.rtsRj(serialDesc, 20) && self.customKv == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 20, aAnYcstArr[20], self.customKv);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getOfferImageUrl() {
        return this.offerImageUrl;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final Boolean getGmv() {
        return this.gmv;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getOfferTitle() {
        return this.offerTitle;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getValidUpto() {
        return this.validUpto;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final Integer getTotalRequiredTxnValue() {
        return this.totalRequiredTxnValue;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final Boolean getOptedIn() {
        return this.optedIn;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final Map getCustomKv() {
        return this.customKv;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getShortDescription() {
        return this.shortDescription;
    }
}
