package net.one97.paytm.vipcashback.kmp.gmvstreak;

import Xp.NUIvmoc;
import Xp.SFMiYa;
import Xp.U080F;
import Xp.VVpVRy;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.H8UuVVi;
import kotlinx.coroutines.RkdvoZ;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class W7Cnq5 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final HashMap aXYSYCVY = new HashMap();
    public static final p349lb.MY3jR eLbhX59K = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return W7Cnq5.this.q1ORKN(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(boolean z10) {
            XbU7b.eszJ2B0a.oZ7qYn(z10);
        }

        public final boolean eszJ2B0a() {
            return XbU7b.eszJ2B0a.zDWsfFRp();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return W7Cnq5.this.uTIfLNK0(null, null, this);
        }
    }

    public static /* synthetic */ void eTQUrp(W7Cnq5 w7Cnq5, String str, Sp.LNd998w lNd998w, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        w7Cnq5.mK94T(str, lNd998w, str2, str3, str4);
    }

    public final String bsO5Vo(String str, String str2) {
        long jEImdmIyv = eImdmIyv(str);
        return jEImdmIyv > 0 ? oZ7qYn(jEImdmIyv, str2) : "";
    }

    public final long c1pvtY(Object obj) {
        Long longOrNull;
        if (obj instanceof Long) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof Double) {
            return (long) ((Number) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        if (!(obj instanceof String) || (longOrNull = StringsKt.toLongOrNull((String) obj)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    public final void dUI84() {
        Sp.LNd998w lNd998wZPJpxWz;
        XbU7b.eszJ2B0a.eszJ2B0a();
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a == null || (lNd998wZPJpxWz = mY3jREszJ2B0a.zPJpxWz()) == null) {
            return;
        }
        eTQUrp(this, "clearAllGmvStreakWidgetData", lNd998wZPJpxWz, "cb_gmv_tags", "{}", null, 16, null);
        eTQUrp(this, "clearAllGmvStreakWidgetData", lNd998wZPJpxWz, "cb_gmv_activate_tags", "{}", null, 16, null);
        eTQUrp(this, "clearAllGmvStreakWidgetData", lNd998wZPJpxWz, "gmv_bonus_time", "{}", null, 16, null);
        Sp.XbU7b xbU7bMTWLV = mTWLV();
        if (xbU7bMTWLV != null) {
            xbU7bMTWLV.osx7Pl0E();
        }
    }

    public final long eImdmIyv(String isoDate) {
        Intrinsics.checkNotNullParameter(isoDate, "isoDate");
        if (isoDate.length() == 0) {
            return 0L;
        }
        try {
            return net.one97.paytm.vipcashback.kmp.journey.N1vNRFSd.aXYSYCVY(isoDate);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final HicDZW.MY3jR eLbhX59K(SFMiYa sFMiYa, String str, String str2) {
        String strZPJpxWz;
        String strDUI84;
        String strELbhX59K;
        String strAXYSYCVY;
        if (sFMiYa == null || (strZPJpxWz = sFMiYa.getShortDescription()) == null) {
            strZPJpxWz = "";
        }
        if (sFMiYa == null || (strDUI84 = sFMiYa.getOfferImageUrl()) == null) {
            strDUI84 = "";
        }
        if (str == null) {
            str = "";
        }
        String strBsO5Vo = bsO5Vo(str, "EEE, dd MMM yyyy HH:mm:ss 'GMT'");
        if (sFMiYa == null || (strELbhX59K = sFMiYa.getCtaText()) == null) {
            strELbhX59K = "";
        }
        return new HicDZW.MY3jR(strZPJpxWz, strDUI84, strBsO5Vo, strELbhX59K, (sFMiYa == null || (strAXYSYCVY = sFMiYa.getCtaDeeplink()) == null) ? "" : strAXYSYCVY, str2);
    }

    public final void fk0tr(String str) {
        Sp.LNd998w lNd998wZPJpxWz;
        oyaOvpOs("updateH5LocallyActivatedCampaignStatus for tag=" + str);
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a == null || (lNd998wZPJpxWz = mY3jREszJ2B0a.zPJpxWz()) == null) {
            return;
        }
        z3luKc(lNd998wZPJpxWz, "cb_gmv_activate_tags", str, SDKConstants.FALSE, "updateH5LocallyActivatedCampaignStatus");
        z3luKc(lNd998wZPJpxWz, "cb_gmv_tags", str, "0", "updateH5LocallyActivatedCampaignStatus");
    }

    public final void gA0EO(String str, GU39Hcg gU39Hcg) {
        Up.MY3jR mY3jREszJ2B0a;
        Sp.LNd998w lNd998wZPJpxWz;
        if (gU39Hcg.zDWsfFRp() || gU39Hcg.oZ7qYn() <= 0 || (mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a()) == null || (lNd998wZPJpxWz = mY3jREszJ2B0a.zPJpxWz()) == null) {
            return;
        }
        long jRjljd6i = rjljd6i();
        long jRJCQt16 = rJCQt16(gU39Hcg.oZ7qYn());
        long j10 = jRjljd6i + jRJCQt16;
        oyaOvpOs("Timer --> seedKmpInactiveExpiry: currentTime " + jRjljd6i + " =  expiryTimeInHours " + jRJCQt16 + " = expiry " + j10);
        z3luKc(lNd998wZPJpxWz, "cb_gmv_tags", str, String.valueOf(j10), "seedKmpInactiveExpiry");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Timer --> seedKmpInactiveExpiry: stored first KMP inactive expiry for ");
        sb2.append(str);
        sb2.append(" = ");
        sb2.append(j10);
        oyaOvpOs(sb2.toString());
    }

    public final List ivfTYNl(String str, GU39Hcg gU39Hcg) {
        String strELbhX59K = XbU7b.eszJ2B0a.eLbhX59K(str);
        return strELbhX59K == null ? CollectionsKt.emptyList() : jAM6dcNA(str, gU39Hcg, N1vNRFSd.eszJ2B0a.aXYSYCVY(strELbhX59K), false);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01b4 A[PHI: r13
  0x01b4: PHI (r13v12 java.lang.Integer) = (r13v2 java.lang.Integer), (r13v5 java.lang.Integer), (r13v7 java.lang.Integer) binds: [B:61:0x01b2, B:67:0x01c5, B:72:0x01d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x01e7  */
    public final List jAM6dcNA(String str, GU39Hcg gU39Hcg, U080F u080f, boolean z10) {
        int iIntValue;
        String upperCase;
        String strAXYSYCVY;
        String strELbhX59K;
        Map mapZDWsfFRp;
        String str2;
        String strOZ7qYn;
        Integer numOsx7Pl0E;
        oyaOvpOs("internalLogicToMakeSFItem for tag=" + str + " isApiCall=" + z10);
        if (u080f == null) {
            String str3 = "CASE A: detailData is null for tag=" + str;
            oyaOvpOs(str3);
            qLLw0g(gU39Hcg, str3);
            return CollectionsKt.emptyList();
        }
        if (z10) {
            XbU7b.eszJ2B0a.osx7Pl0E(str, N1vNRFSd.eszJ2B0a.osx7Pl0E(u080f), rjljd6i());
        }
        NUIvmoc nUIvmocAXYSYCVY = u080f.getGame();
        SFMiYa sFMiYaEszJ2B0a = u080f.getCampaign();
        String string = null;
        if (nUIvmocAXYSYCVY == null) {
            if (sFMiYaEszJ2B0a != null ? Intrinsics.areEqual(sFMiYaEszJ2B0a.getGmv(), Boolean.FALSE) : false) {
                String str4 = "CASE C (gmv=false): campaign.gmv=false for tag=" + str + ", resetting local data";
                oyaOvpOs(str4);
                jdF33N(str);
                wtGiK9b(str);
                qLLw0g(gU39Hcg, str4);
                return CollectionsKt.emptyList();
            }
            oyaOvpOs("CASE C: campaign not activated for tag=" + str);
            if (!(sFMiYaEszJ2B0a != null ? Intrinsics.areEqual(sFMiYaEszJ2B0a.getOptedIn(), Boolean.TRUE) : false)) {
                Map mapNyeBEo = nyeBEo("cb_gmv_tags");
                long jC1pvtY = c1pvtY(mapNyeBEo != null ? mapNyeBEo.get(str) : null);
                String strOZ7qYn2 = jC1pvtY != 0 ? oZ7qYn(jC1pvtY, "EEE, dd MMM yyyy HH:mm:ss 'GMT'") : "";
                Sp.XbU7b xbU7bMTWLV = mTWLV();
                String strZDWsfFRp = xbU7bMTWLV != null ? xbU7bMTWLV.zDWsfFRp() : null;
                if (sFMiYaEszJ2B0a != null && (numOsx7Pl0E = sFMiYaEszJ2B0a.getId()) != null) {
                    string = numOsx7Pl0E.toString();
                }
                return CollectionsKt.listOf(new HicDZW.RFQ3AA8(strZDWsfFRp, strOZ7qYn2, string));
            }
            oyaOvpOs("CASE C B5: campaign opted_in=true for tag=" + str);
            wtGiK9b(str);
            String strQ1ORKN = sFMiYaEszJ2B0a.getValidUpto();
            long jEImdmIyv = eImdmIyv(strQ1ORKN != null ? strQ1ORKN : "");
            if (jEImdmIyv <= 0 || jEImdmIyv >= rjljd6i()) {
                String strQ1ORKN2 = sFMiYaEszJ2B0a.getValidUpto();
                Integer numOsx7Pl0E2 = sFMiYaEszJ2B0a.getId();
                return CollectionsKt.listOf(eLbhX59K(sFMiYaEszJ2B0a, strQ1ORKN2, numOsx7Pl0E2 != null ? numOsx7Pl0E2.toString() : null));
            }
            String str5 = "Campaign expired for tag=" + str + " (validUpto=" + jEImdmIyv + " < now), resetting local data (Reset Case 3 B5)";
            oyaOvpOs(str5);
            jdF33N(str);
            qLLw0g(gU39Hcg, str5);
            return CollectionsKt.emptyList();
        }
        if (Intrinsics.areEqual(nUIvmocAXYSYCVY.getGmv(), Boolean.FALSE)) {
            String str6 = "CASE D (gmv=false): game.gmv=false for tag=" + str + ", resetting local data";
            oyaOvpOs(str6);
            jdF33N(str);
            wtGiK9b(str);
            qLLw0g(gU39Hcg, str6);
            return CollectionsKt.emptyList();
        }
        wtGiK9b(str);
        Integer numOZ7qYn = nUIvmocAXYSYCVY.getTotalSuccessTxnValue();
        int iIntValue2 = numOZ7qYn != null ? numOZ7qYn.intValue() : 0;
        Integer numDUI84 = nUIvmocAXYSYCVY.getTotalRequiredTxnValue();
        if (numDUI84 == null) {
            SFMiYa sFMiYaAXYSYCVY = nUIvmocAXYSYCVY.getCampaign();
            numDUI84 = sFMiYaAXYSYCVY != null ? sFMiYaAXYSYCVY.getTotalRequiredTxnValue() : null;
            if (numDUI84 == null) {
                numDUI84 = sFMiYaEszJ2B0a != null ? sFMiYaEszJ2B0a.getTotalRequiredTxnValue() : null;
                if (numDUI84 != null) {
                    iIntValue = numDUI84.intValue();
                } else {
                    iIntValue = 0;
                }
            } else {
                iIntValue = numDUI84.intValue();
            }
        } else {
            iIntValue = numDUI84.intValue();
        }
        String strOsx7Pl0E = nUIvmocAXYSYCVY.getStatus();
        if (strOsx7Pl0E != null) {
            upperCase = strOsx7Pl0E.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (upperCase == null) {
                upperCase = "";
            }
        } else {
            upperCase = "";
        }
        if (Intrinsics.areEqual(upperCase, "COMPLETED") || Intrinsics.areEqual(upperCase, "COMPLETE") || (iIntValue > 0 && iIntValue2 >= iIntValue)) {
            String str7 = "CASE D3: journey complete for tag=" + str + ", resetting local data (Reset Case 2)";
            oyaOvpOs(str7);
            jdF33N(str);
            qLLw0g(gU39Hcg, str7);
            return CollectionsKt.emptyList();
        }
        String strELbhX59K2 = nUIvmocAXYSYCVY.getGameExpiry();
        if (strELbhX59K2 == null) {
            strELbhX59K2 = "";
        }
        long jEImdmIyv2 = eImdmIyv(strELbhX59K2);
        if (jEImdmIyv2 > 0 && jEImdmIyv2 < rjljd6i()) {
            String str8 = "Game expired for tag=" + str + " (expiry=" + jEImdmIyv2 + lkIInf.MXxIMeFQUCT;
            oyaOvpOs(str8);
            jdF33N(str);
            qLLw0g(gU39Hcg, str8);
            return CollectionsKt.emptyList();
        }
        SFMiYa sFMiYaAXYSYCVY2 = nUIvmocAXYSYCVY.getCampaign();
        if (sFMiYaAXYSYCVY2 != null) {
            sFMiYaEszJ2B0a = sFMiYaAXYSYCVY2;
        }
        if (iIntValue2 == 0) {
            oyaOvpOs("CASE D1: activated with zero transactions for tag=" + str);
            XbU7b.eszJ2B0a.osx7Pl0E(str, N1vNRFSd.eszJ2B0a.osx7Pl0E(u080f), rjljd6i());
            String strELbhX59K3 = nUIvmocAXYSYCVY.getGameExpiry();
            Long lIvfTYNl = nUIvmocAXYSYCVY.getId();
            return CollectionsKt.listOf(eLbhX59K(sFMiYaEszJ2B0a, strELbhX59K3, lIvfTYNl != null ? lIvfTYNl.toString() : null));
        }
        oyaOvpOs("CASE D2: building in-progress item for tag=" + str + " (success=" + iIntValue2 + ", total=" + iIntValue + ')');
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue - iIntValue2, 0);
        String str9 = (sFMiYaEszJ2B0a == null || (strOZ7qYn = sFMiYaEszJ2B0a.getOfferTitle()) == null) ? "" : strOZ7qYn;
        String strUYRSwDm = uYRSwDm(iCoerceAtLeast);
        String strUYRSwDm2 = uYRSwDm(iIntValue2);
        String strUYRSwDm3 = uYRSwDm(iIntValue);
        String str10 = (sFMiYaEszJ2B0a == null || (mapZDWsfFRp = sFMiYaEszJ2B0a.getCustomKv()) == null || (str2 = (String) mapZDWsfFRp.get("reward_image")) == null) ? "" : str2;
        String strELbhX59K4 = nUIvmocAXYSYCVY.getGameExpiry();
        if (strELbhX59K4 == null) {
            strELbhX59K4 = "";
        }
        String strBsO5Vo = bsO5Vo(strELbhX59K4, "EEE, dd MMM yyyy HH:mm:ss 'GMT'");
        String str11 = (sFMiYaEszJ2B0a == null || (strELbhX59K = sFMiYaEszJ2B0a.getCtaText()) == null) ? "" : strELbhX59K;
        String str12 = (sFMiYaEszJ2B0a == null || (strAXYSYCVY = sFMiYaEszJ2B0a.getCtaDeeplink()) == null) ? "" : strAXYSYCVY;
        Long lIvfTYNl2 = nUIvmocAXYSYCVY.getId();
        HicDZW.AAnYcst aAnYcst = new HicDZW.AAnYcst(strUYRSwDm, str9, strUYRSwDm2, strUYRSwDm3, str10, strBsO5Vo, str11, str12, lIvfTYNl2 != null ? lIvfTYNl2.toString() : null);
        oyaOvpOs("CASE D2: items with transaction data returned for tag=" + str);
        XbU7b.eszJ2B0a.osx7Pl0E(str, N1vNRFSd.eszJ2B0a.osx7Pl0E(u080f), rjljd6i());
        return CollectionsKt.listOf(aAnYcst);
    }

    public final void jdF33N(String str) {
        Sp.LNd998w lNd998wZPJpxWz;
        XbU7b.eszJ2B0a.dUI84(str);
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a == null || (lNd998wZPJpxWz = mY3jREszJ2B0a.zPJpxWz()) == null) {
            return;
        }
        z3luKc(lNd998wZPJpxWz, "cb_gmv_tags", str, "0", "resetLocalDataForTag");
        z3luKc(lNd998wZPJpxWz, "cb_gmv_activate_tags", str, SDKConstants.FALSE, "resetLocalDataForTag");
        mK94T("resetLocalDataForTag", lNd998wZPJpxWz, "gmv_bonus_time", net.one97.paytm.vipcashback.kmp.gmvstreak.RFQ3AA8.rjljd6i(lNd998wZPJpxWz.getString("gmv_bonus_time", ""), str), str);
    }

    public final void mK94T(String str, Sp.LNd998w lNd998w, String str2, String str3, String str4) {
        n84TFkA9(str, str2, lNd998w.getString(str2, ""), str3, str4);
        lNd998w.putString(str2, str3);
    }

    public final Sp.XbU7b mTWLV() {
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            return mY3jREszJ2B0a.ivfTYNl();
        }
        return null;
    }

    public final void n84TFkA9(String str, String str2, String str3, String str4, String str5) {
        String str6;
        if (str5 != null) {
            str6 = " mapKey=" + str5;
        } else {
            str6 = "";
        }
        oyaOvpOs("SharedPref update caller=" + str + " spKey=" + str2 + str6 + " previous=" + str3 + " updated=" + str4);
    }

    public final Map nyeBEo(String str) {
        Sp.LNd998w lNd998wZPJpxWz;
        String string;
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a == null || (lNd998wZPJpxWz = mY3jREszJ2B0a.zPJpxWz()) == null || (string = lNd998wZPJpxWz.getString(str, "")) == null || string.length() == 0) {
            return null;
        }
        try {
            return net.one97.paytm.vipcashback.kmp.journey.XbU7b.eszJ2B0a(string);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String oZ7qYn(long j10, String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            return net.one97.paytm.vipcashback.kmp.journey.N1vNRFSd.eszJ2B0a(j10, format);
        } catch (Exception unused) {
            return "";
        }
    }

    public final long osx7Pl0E() {
        Sp.XbU7b xbU7bMTWLV = mTWLV();
        if (xbU7bMTWLV != null) {
            return xbU7bMTWLV.dUI84();
        }
        return 900000L;
    }

    public final void oyaOvpOs(String str) {
        Sp.N1vNRFSd n1vNRFSdQLLw0g;
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a == null || (n1vNRFSdQLLw0g = mY3jREszJ2B0a.qLLw0g()) == null) {
            return;
        }
        n1vNRFSdQLLw0g.aXYSYCVY("GmvStreakWidget", str);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x012b A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:41:0x0121, B:43:0x012b, B:46:0x0139), top: B:94:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0139 A[Catch: all -> 0x0135, TRY_LEAVE, TryCatch #0 {all -> 0x0135, blocks: (B:41:0x0121, B:43:0x012b, B:46:0x0139), top: B:94:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x015d  */
    /* JADX WARN: Code duplicated, block: B:52:0x018b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x018c  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x021a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x015d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x018c, please report this as an issue */
    public final Object q1ORKN(GU39Hcg gU39Hcg, String str, Continuation continuation) throws Throwable {
        AAnYcst aAnYcst;
        Throwable th2;
        String str2;
        p349lb.MY3jR mY3jR;
        GU39Hcg gU39Hcg2;
        p349lb.MY3jR mY3jR2;
        String str3;
        W7Cnq5 w7Cnq5;
        HashMap map;
        H8UuVVi h8UuVVi;
        Pair pair;
        H8UuVVi h8UuVVi2;
        GU39Hcg gU39Hcg3;
        W7Cnq5 w7Cnq6;
        Object objRjljd6i;
        JQAVH.MY3jR mY3jR3;
        p349lb.MY3jR mY3jR4;
        H8UuVVi h8UuVVi3;
        String str4;
        JQAVH jqavh;
        p349lb.MY3jR mY3jR5;
        JQAVH jqavh2;
        p349lb.MY3jR mY3jR6;
        String str5;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        AAnYcst aAnYcst2 = aAnYcst;
        Object objUTIfLNK0 = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (aAnYcst2.label) {
                case 0:
                    ResultKt.throwOnFailure(objUTIfLNK0);
                    if (str.length() == 0) {
                        return JQAVH.MY3jR.eszJ2B0a;
                    }
                    if (XbU7b.eszJ2B0a.ivfTYNl(str, rjljd6i(), osx7Pl0E())) {
                        List listIvfTYNl = ivfTYNl(str, gU39Hcg);
                        if (!listIvfTYNl.isEmpty()) {
                            oyaOvpOs("STEP 10: returning cache for tag=" + str);
                            return new JQAVH.AAnYcst(listIvfTYNl);
                        }
                        oyaOvpOs("STEP 10: tag=" + str + " cache produced no items (reset case), falling through to server");
                    }
                    str = gU39Hcg.eszJ2B0a();
                    p349lb.MY3jR mY3jR7 = eLbhX59K;
                    aAnYcst2.L$0 = this;
                    aAnYcst2.L$1 = gU39Hcg;
                    aAnYcst2.L$2 = str;
                    aAnYcst2.L$3 = str;
                    aAnYcst2.L$4 = mY3jR7;
                    aAnYcst2.label = 1;
                    if (mY3jR7.osx7Pl0E(null, aAnYcst2) != coroutine_suspended) {
                        gU39Hcg2 = gU39Hcg;
                        mY3jR2 = mY3jR7;
                        str3 = str;
                        w7Cnq5 = this;
                        try {
                            map = aXYSYCVY;
                            h8UuVVi = (H8UuVVi) map.get(str);
                            if (h8UuVVi != null) {
                                pair = TuplesKt.to(h8UuVVi, Boxing.boxBoolean(false));
                            } else {
                                H8UuVVi h8UuVViAXYSYCVY = RkdvoZ.aXYSYCVY(null, 1, null);
                                map.put(str, h8UuVViAXYSYCVY);
                                pair = TuplesKt.to(h8UuVViAXYSYCVY, Boxing.boxBoolean(true));
                            }
                            mY3jR2.dUI84(null);
                            h8UuVVi2 = (H8UuVVi) pair.component1();
                            if (((Boolean) pair.component2()).booleanValue()) {
                                w7Cnq5.oyaOvpOs("fetchDataFromServerOrCache -> Calling offer tag api for tag: " + str3);
                                try {
                                    aAnYcst2.L$0 = w7Cnq5;
                                    aAnYcst2.L$1 = gU39Hcg2;
                                    aAnYcst2.L$2 = str;
                                    aAnYcst2.L$3 = h8UuVVi2;
                                    aAnYcst2.L$4 = null;
                                    aAnYcst2.label = 3;
                                    objUTIfLNK0 = w7Cnq5.uTIfLNK0(gU39Hcg2, str3, aAnYcst2);
                                    if (objUTIfLNK0 != coroutine_suspended) {
                                        gU39Hcg3 = gU39Hcg2;
                                        w7Cnq6 = w7Cnq5;
                                        jqavh2 = (JQAVH) objUTIfLNK0;
                                        mY3jR6 = eLbhX59K;
                                        aAnYcst2.L$0 = str;
                                        aAnYcst2.L$1 = h8UuVVi2;
                                        aAnYcst2.L$2 = jqavh2;
                                        aAnYcst2.L$3 = mY3jR6;
                                        aAnYcst2.label = 4;
                                        if (mY3jR6.osx7Pl0E(null, aAnYcst2) != coroutine_suspended) {
                                            h8UuVVi3 = h8UuVVi2;
                                            str5 = str;
                                            jqavh = jqavh2;
                                            mY3jR5 = mY3jR6;
                                            try {
                                                mY3jR5.dUI84(null);
                                                h8UuVVi3.uYRSwDm(jqavh);
                                                return jqavh;
                                            } catch (Throwable th3) {
                                                mY3jR5.dUI84(null);
                                                throw th3;
                                            }
                                        }
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    gU39Hcg3 = gU39Hcg2;
                                    w7Cnq6 = w7Cnq5;
                                    String str6 = "exception in fetchFromServer: " + e.getMessage();
                                    w7Cnq6.oyaOvpOs(str6);
                                    w7Cnq6.qLLw0g(gU39Hcg3, str6);
                                    mY3jR3 = JQAVH.MY3jR.eszJ2B0a;
                                    mY3jR4 = eLbhX59K;
                                    aAnYcst2.L$0 = str;
                                    aAnYcst2.L$1 = h8UuVVi2;
                                    aAnYcst2.L$2 = mY3jR3;
                                    aAnYcst2.L$3 = mY3jR4;
                                    aAnYcst2.L$4 = null;
                                    aAnYcst2.label = 5;
                                    if (mY3jR4.osx7Pl0E(null, aAnYcst2) != coroutine_suspended) {
                                        h8UuVVi3 = h8UuVVi2;
                                        str4 = str;
                                        jqavh = mY3jR3;
                                        mY3jR5 = mY3jR4;
                                        try {
                                            mY3jR5.dUI84(null);
                                            h8UuVVi3.uYRSwDm(jqavh);
                                            return jqavh;
                                        } catch (Throwable th4) {
                                            mY3jR5.dUI84(null);
                                            throw th4;
                                        }
                                    }
                                }
                            } else {
                                w7Cnq5.oyaOvpOs("GMV offer-tag fetch already in flight for storefrontId: " + str + " — awaiting shared result");
                                aAnYcst2.L$0 = null;
                                aAnYcst2.L$1 = null;
                                aAnYcst2.L$2 = null;
                                aAnYcst2.L$3 = null;
                                aAnYcst2.L$4 = null;
                                aAnYcst2.label = 2;
                                objRjljd6i = h8UuVVi2.rjljd6i(aAnYcst2);
                                if (objRjljd6i == coroutine_suspended) {
                                    return objRjljd6i;
                                }
                            }
                        } catch (Throwable th5) {
                            mY3jR2.dUI84(null);
                            throw th5;
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    mY3jR2 = (p349lb.MY3jR) aAnYcst2.L$4;
                    str = (String) aAnYcst2.L$3;
                    str3 = (String) aAnYcst2.L$2;
                    gU39Hcg2 = (GU39Hcg) aAnYcst2.L$1;
                    w7Cnq5 = (W7Cnq5) aAnYcst2.L$0;
                    ResultKt.throwOnFailure(objUTIfLNK0);
                    map = aXYSYCVY;
                    h8UuVVi = (H8UuVVi) map.get(str);
                    if (h8UuVVi != null) {
                        pair = TuplesKt.to(h8UuVVi, Boxing.boxBoolean(false));
                    } else {
                        H8UuVVi h8UuVViAXYSYCVY2 = RkdvoZ.aXYSYCVY(null, 1, null);
                        map.put(str, h8UuVViAXYSYCVY2);
                        pair = TuplesKt.to(h8UuVViAXYSYCVY2, Boxing.boxBoolean(true));
                    }
                    mY3jR2.dUI84(null);
                    h8UuVVi2 = (H8UuVVi) pair.component1();
                    if (((Boolean) pair.component2()).booleanValue()) {
                        w7Cnq5.oyaOvpOs("GMV offer-tag fetch already in flight for storefrontId: " + str + " — awaiting shared result");
                        aAnYcst2.L$0 = null;
                        aAnYcst2.L$1 = null;
                        aAnYcst2.L$2 = null;
                        aAnYcst2.L$3 = null;
                        aAnYcst2.L$4 = null;
                        aAnYcst2.label = 2;
                        objRjljd6i = h8UuVVi2.rjljd6i(aAnYcst2);
                        if (objRjljd6i == coroutine_suspended) {
                            return objRjljd6i;
                        }
                    } else {
                        w7Cnq5.oyaOvpOs("fetchDataFromServerOrCache -> Calling offer tag api for tag: " + str3);
                        aAnYcst2.L$0 = w7Cnq5;
                        aAnYcst2.L$1 = gU39Hcg2;
                        aAnYcst2.L$2 = str;
                        aAnYcst2.L$3 = h8UuVVi2;
                        aAnYcst2.L$4 = null;
                        aAnYcst2.label = 3;
                        objUTIfLNK0 = w7Cnq5.uTIfLNK0(gU39Hcg2, str3, aAnYcst2);
                        if (objUTIfLNK0 != coroutine_suspended) {
                            gU39Hcg3 = gU39Hcg2;
                            w7Cnq6 = w7Cnq5;
                            jqavh2 = (JQAVH) objUTIfLNK0;
                            mY3jR6 = eLbhX59K;
                            aAnYcst2.L$0 = str;
                            aAnYcst2.L$1 = h8UuVVi2;
                            aAnYcst2.L$2 = jqavh2;
                            aAnYcst2.L$3 = mY3jR6;
                            aAnYcst2.label = 4;
                            if (mY3jR6.osx7Pl0E(null, aAnYcst2) != coroutine_suspended) {
                                h8UuVVi3 = h8UuVVi2;
                                str5 = str;
                                jqavh = jqavh2;
                                mY3jR5 = mY3jR6;
                                mY3jR5.dUI84(null);
                                h8UuVVi3.uYRSwDm(jqavh);
                                return jqavh;
                            }
                        }
                    }
                    return coroutine_suspended;
                case 2:
                    ResultKt.throwOnFailure(objUTIfLNK0);
                    return objUTIfLNK0;
                case 3:
                    h8UuVVi2 = (H8UuVVi) aAnYcst2.L$3;
                    str = (String) aAnYcst2.L$2;
                    gU39Hcg3 = (GU39Hcg) aAnYcst2.L$1;
                    w7Cnq6 = (W7Cnq5) aAnYcst2.L$0;
                    try {
                        ResultKt.throwOnFailure(objUTIfLNK0);
                        jqavh2 = (JQAVH) objUTIfLNK0;
                        mY3jR6 = eLbhX59K;
                        aAnYcst2.L$0 = str;
                        aAnYcst2.L$1 = h8UuVVi2;
                        aAnYcst2.L$2 = jqavh2;
                        aAnYcst2.L$3 = mY3jR6;
                        aAnYcst2.label = 4;
                        if (mY3jR6.osx7Pl0E(null, aAnYcst2) != coroutine_suspended) {
                            h8UuVVi3 = h8UuVVi2;
                            str5 = str;
                            jqavh = jqavh2;
                            mY3jR5 = mY3jR6;
                            mY3jR5.dUI84(null);
                            h8UuVVi3.uYRSwDm(jqavh);
                            return jqavh;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        String str7 = "exception in fetchFromServer: " + e.getMessage();
                        w7Cnq6.oyaOvpOs(str7);
                        w7Cnq6.qLLw0g(gU39Hcg3, str7);
                        mY3jR3 = JQAVH.MY3jR.eszJ2B0a;
                        mY3jR4 = eLbhX59K;
                        aAnYcst2.L$0 = str;
                        aAnYcst2.L$1 = h8UuVVi2;
                        aAnYcst2.L$2 = mY3jR3;
                        aAnYcst2.L$3 = mY3jR4;
                        aAnYcst2.L$4 = null;
                        aAnYcst2.label = 5;
                        if (mY3jR4.osx7Pl0E(null, aAnYcst2) != coroutine_suspended) {
                            h8UuVVi3 = h8UuVVi2;
                            str4 = str;
                            jqavh = mY3jR3;
                            mY3jR5 = mY3jR4;
                            mY3jR5.dUI84(null);
                            h8UuVVi3.uYRSwDm(jqavh);
                            return jqavh;
                        }
                    }
                    return coroutine_suspended;
                case 4:
                    mY3jR5 = (p349lb.MY3jR) aAnYcst2.L$3;
                    jqavh = (JQAVH) aAnYcst2.L$2;
                    h8UuVVi3 = (H8UuVVi) aAnYcst2.L$1;
                    str5 = (String) aAnYcst2.L$0;
                    ResultKt.throwOnFailure(objUTIfLNK0);
                    mY3jR5.dUI84(null);
                    h8UuVVi3.uYRSwDm(jqavh);
                    return jqavh;
                case 5:
                    mY3jR5 = (p349lb.MY3jR) aAnYcst2.L$3;
                    jqavh = (JQAVH) aAnYcst2.L$2;
                    h8UuVVi3 = (H8UuVVi) aAnYcst2.L$1;
                    str4 = (String) aAnYcst2.L$0;
                    ResultKt.throwOnFailure(objUTIfLNK0);
                    mY3jR5.dUI84(null);
                    h8UuVVi3.uYRSwDm(jqavh);
                    return jqavh;
                case 6:
                    mY3jR = (p349lb.MY3jR) aAnYcst2.L$2;
                    th2 = (Throwable) aAnYcst2.L$1;
                    str2 = (String) aAnYcst2.L$0;
                    ResultKt.throwOnFailure(objUTIfLNK0);
                    try {
                        throw th2;
                    } finally {
                        mY3jR.dUI84(null);
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th6) {
            String str8 = str;
            th2 = th6;
            p349lb.MY3jR mY3jR8 = eLbhX59K;
            aAnYcst2.L$0 = str8;
            aAnYcst2.L$1 = th2;
            aAnYcst2.L$2 = mY3jR8;
            aAnYcst2.L$3 = null;
            aAnYcst2.L$4 = null;
            aAnYcst2.label = 6;
            if (mY3jR8.osx7Pl0E(null, aAnYcst2) != coroutine_suspended) {
                str2 = str8;
                mY3jR = mY3jR8;
            }
            return coroutine_suspended;
        }
    }

    public final void qLLw0g(GU39Hcg gU39Hcg, String str) {
        Sp.XbU7b xbU7bMTWLV = mTWLV();
        if (xbU7bMTWLV != null) {
            xbU7bMTWLV.ivfTYNl("GmvStreakWidget", "GmvStreakWidget_tracking", CollectionsKt.listOf((Object[]) new String[]{str, gU39Hcg.aXYSYCVY()}), gU39Hcg.eLbhX59K(), "cashback");
        }
    }

    public final long rJCQt16(int i10) {
        return ((long) i10) * BonusExtensionDefaults.MILLIS_PER_HOUR;
    }

    public final long rjljd6i() {
        Sp.N1vNRFSd n1vNRFSdQLLw0g;
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a == null || (n1vNRFSdQLLw0g = mY3jREszJ2B0a.qLLw0g()) == null) {
            return 0L;
        }
        return n1vNRFSdQLLw0g.eszJ2B0a();
    }

    public final boolean rtsRj(String str) {
        Map mapNyeBEo = nyeBEo("cb_gmv_activate_tags");
        boolean z10 = false;
        if (mapNyeBEo == null) {
            return false;
        }
        if (mapNyeBEo.containsKey(str) && sMxPLer(mapNyeBEo.get(str))) {
            z10 = true;
        }
        oyaOvpOs("isH5LocallyActivatedCampaign=" + z10 + " for tag=" + str);
        return z10;
    }

    public final boolean sMxPLer(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return StringsKt.equals((String) obj, "true", true);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uTIfLNK0(GU39Hcg gU39Hcg, String str, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        W7Cnq5 w7Cnq5;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objAXYSYCVY = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            net.one97.paytm.vipcashback.kmp.repository.RFQ3AA8 rfq3aa9 = new net.one97.paytm.vipcashback.kmp.repository.RFQ3AA8();
            rfq3aa8.L$0 = this;
            rfq3aa8.L$1 = gU39Hcg;
            rfq3aa8.L$2 = str;
            rfq3aa8.label = 1;
            objAXYSYCVY = rfq3aa9.aXYSYCVY(str, rfq3aa8);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            w7Cnq5 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) rfq3aa8.L$2;
            gU39Hcg = (GU39Hcg) rfq3aa8.L$1;
            w7Cnq5 = (W7Cnq5) rfq3aa8.L$0;
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        Sp.GU39Hcg gU39Hcg2 = (Sp.GU39Hcg) objAXYSYCVY;
        if (!(gU39Hcg2 instanceof Sp.GU39Hcg.AAnYcst)) {
            if (!(gU39Hcg2 instanceof Sp.GU39Hcg.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            Sp.GU39Hcg.MY3jR mY3jR = (Sp.GU39Hcg.MY3jR) gU39Hcg2;
            VVpVRy vVpVRyIvfTYNl = N1vNRFSd.eszJ2B0a.ivfTYNl(mY3jR.eszJ2B0a());
            String str2 = "GMV campaign-games api -> error (statusCode=" + mY3jR.aXYSYCVY() + ')' + (vVpVRyIvfTYNl != null ? vVpVRyIvfTYNl.toString() : null);
            w7Cnq5.oyaOvpOs(str2);
            w7Cnq5.dUI84();
            w7Cnq5.qLLw0g(gU39Hcg, str2);
            return JQAVH.MY3jR.eszJ2B0a;
        }
        w7Cnq5.oyaOvpOs("GMV campaign-games API -> success for tag: " + str);
        try {
            U080F u080fZDWsfFRp = N1vNRFSd.eszJ2B0a.zDWsfFRp(((Sp.GU39Hcg.AAnYcst) gU39Hcg2).eszJ2B0a());
            if (u080fZDWsfFRp != null && (u080fZDWsfFRp.getCampaign() != null || u080fZDWsfFRp.getGame() != null)) {
                List listJAM6dcNA = w7Cnq5.jAM6dcNA(str, gU39Hcg, u080fZDWsfFRp, true);
                if (!listJAM6dcNA.isEmpty()) {
                    return new JQAVH.AAnYcst(listJAM6dcNA);
                }
                String str3 = "GMV response all item is empty: " + listJAM6dcNA.isEmpty();
                w7Cnq5.qLLw0g(gU39Hcg, str3);
                w7Cnq5.oyaOvpOs(str3);
                return JQAVH.MY3jR.eszJ2B0a;
            }
            w7Cnq5.oyaOvpOs("GMV response data is null or empty");
            w7Cnq5.qLLw0g(gU39Hcg, "GMV response data is null or empty");
            return JQAVH.MY3jR.eszJ2B0a;
        } catch (Exception e10) {
            String str4 = "GMV response parse error: " + e10.getMessage();
            w7Cnq5.oyaOvpOs(str4);
            w7Cnq5.dUI84();
            w7Cnq5.qLLw0g(gU39Hcg, str4);
            return JQAVH.MY3jR.eszJ2B0a;
        }
    }

    public final String uYRSwDm(int i10) {
        boolean z10 = i10 < 0;
        if (z10) {
            i10 = -i10;
        }
        String strValueOf = String.valueOf(i10);
        if (strValueOf.length() <= 3) {
            if (!z10) {
                return strValueOf;
            }
            return '-' + strValueOf;
        }
        String strTakeLast = StringsKt.takeLast(strValueOf, 3);
        String strDropLast = StringsKt.dropLast(strValueOf, 3);
        ArrayDeque arrayDeque = new ArrayDeque();
        while (strDropLast.length() > 2) {
            arrayDeque.addFirst(StringsKt.takeLast(strDropLast, 2));
            strDropLast = StringsKt.dropLast(strDropLast, 2);
        }
        if (strDropLast.length() > 0) {
            arrayDeque.addFirst(strDropLast);
        }
        String str = CollectionsKt.joinToString$default(arrayDeque, ",", null, null, 0, null, null, 62, null) + ',' + strTakeLast;
        if (!z10) {
            return str;
        }
        return '-' + str;
    }

    public final void wtGiK9b(String str) {
        Sp.LNd998w lNd998wZPJpxWz;
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a == null || (lNd998wZPJpxWz = mY3jREszJ2B0a.zPJpxWz()) == null) {
            return;
        }
        z3luKc(lNd998wZPJpxWz, "cb_gmv_tags", str, "0", "resetExpiryTimeInPrefs");
        oyaOvpOs("resetting expiry time for tag=" + str + " to 0 in cb_gmv_tags");
    }

    public final Object yxejkub(GU39Hcg gU39Hcg, Continuation continuation) {
        oyaOvpOs("triggered getGmvStreakWidgetData function");
        String string = StringsKt.trim((CharSequence) gU39Hcg.ivfTYNl()).toString();
        if (string.length() == 0 || StringsKt.contains$default((CharSequence) string, (CharSequence) ",", false, 2, (Object) null)) {
            String str = StringsKt.contains$default((CharSequence) string, (CharSequence) ",", false, 2, (Object) null) ? "GMV streak supports a single offer tag" : "Offer tag is empty";
            oyaOvpOs(str);
            qLLw0g(gU39Hcg, str);
            return JQAVH.MY3jR.eszJ2B0a;
        }
        Sp.XbU7b xbU7bMTWLV = mTWLV();
        if (xbU7bMTWLV == null || !xbU7bMTWLV.aXYSYCVY()) {
            oyaOvpOs("User is Already LogOut");
            dUI84();
            qLLw0g(gU39Hcg, "User is Already LogOut");
            return JQAVH.MY3jR.eszJ2B0a;
        }
        oyaOvpOs("Received offer tag: " + string);
        if (rtsRj(string)) {
            oyaOvpOs("campaign was activated from H5 for tag: " + string);
            eszJ2B0a.aXYSYCVY(true);
            fk0tr(string);
        }
        Sp.XbU7b xbU7bMTWLV2 = mTWLV();
        if (xbU7bMTWLV2 != null && xbU7bMTWLV2.eLbhX59K()) {
            oyaOvpOs("Referral Association Called");
            qLLw0g(gU39Hcg, "Referral Association Called");
            return JQAVH.MY3jR.eszJ2B0a;
        }
        if (eszJ2B0a.eszJ2B0a()) {
            oyaOvpOs("Data is marked as stale so clearing all data and fetching from server");
            dUI84();
            return q1ORKN(gU39Hcg, string, continuation);
        }
        Map mapNyeBEo = nyeBEo("cb_gmv_tags");
        if (mapNyeBEo == null || !mapNyeBEo.containsKey(string)) {
            gA0EO(string, gU39Hcg);
            oyaOvpOs("H5 data does not exist for tag " + string + ", calling api or cache");
        } else {
            long jC1pvtY = c1pvtY(mapNyeBEo.get(string));
            if (jC1pvtY == 0) {
                oyaOvpOs("fetch promo data from api or cache, h5 expiry exists for tag: " + string + " = " + jC1pvtY);
            } else if (jC1pvtY > rjljd6i()) {
                oyaOvpOs("Timer --> InActive state condition, h5ExpiryTime > currentTimeMillis() " + string + " = " + jC1pvtY);
            } else {
                if (!zDWsfFRp(string, jC1pvtY, gU39Hcg)) {
                    oyaOvpOs("Campaign H5 expiry passed for " + string + " (" + jC1pvtY + " < now), resetting local data");
                    zPJpxWz(string);
                    String str2 = "Campaign H5 expiry passed for " + string + " (" + jC1pvtY + " < now), resetting local data";
                    oyaOvpOs(str2);
                    qLLw0g(gU39Hcg, str2);
                    return JQAVH.MY3jR.eszJ2B0a;
                }
                oyaOvpOs("getGmvStreakWidgetData: KMP bonus expiry applied for " + string + ", fetching promo data");
            }
        }
        return q1ORKN(gU39Hcg, string, continuation);
    }

    public final void z3luKc(Sp.LNd998w lNd998w, String str, String str2, String str3, String str4) {
        String string = lNd998w.getString(str, "");
        String strRJCQt16 = net.one97.paytm.vipcashback.kmp.gmvstreak.RFQ3AA8.rJCQt16(string, str2, str3);
        n84TFkA9(str4, str, string, strRJCQt16, str2);
        lNd998w.putString(str, strRJCQt16);
    }

    public final boolean zDWsfFRp(String str, long j10, GU39Hcg gU39Hcg) {
        Up.MY3jR mY3jREszJ2B0a;
        Sp.LNd998w lNd998wZPJpxWz;
        if (gU39Hcg.zDWsfFRp() || gU39Hcg.dUI84() <= 0 || gU39Hcg.osx7Pl0E() <= 0 || (mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a()) == null || (lNd998wZPJpxWz = mY3jREszJ2B0a.zPJpxWz()) == null) {
            return false;
        }
        int iOZ7qYn = net.one97.paytm.vipcashback.kmp.gmvstreak.RFQ3AA8.oZ7qYn(lNd998wZPJpxWz.getString("gmv_bonus_time", ""), str);
        oyaOvpOs("Timer --> Previous used bonusAttempts " + iOZ7qYn);
        if (iOZ7qYn >= gU39Hcg.osx7Pl0E()) {
            return false;
        }
        oyaOvpOs("Timer --> Previous used bonusAttempts " + iOZ7qYn + "  input.bonusAttempts " + gU39Hcg + ".bonusAttempts");
        long jRJCQt16 = j10 + rJCQt16(gU39Hcg.dUI84());
        z3luKc(lNd998wZPJpxWz, "cb_gmv_tags", str, String.valueOf(jRJCQt16), "applyKmpBonusExpiry");
        int i10 = iOZ7qYn + 1;
        mK94T("applyKmpBonusExpiry", lNd998wZPJpxWz, "gmv_bonus_time", net.one97.paytm.vipcashback.kmp.gmvstreak.RFQ3AA8.mTWLV(lNd998wZPJpxWz.getString("gmv_bonus_time", ""), str, i10), str);
        oyaOvpOs("Timer --> applyKmpBonusExpiry: stored KMP bonus expiry for " + str + " = " + jRJCQt16 + " attemptsUsed=" + i10);
        return true;
    }

    public final void zPJpxWz(String str) {
        Sp.LNd998w lNd998wZPJpxWz;
        XbU7b.eszJ2B0a.dUI84(str);
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a == null || (lNd998wZPJpxWz = mY3jREszJ2B0a.zPJpxWz()) == null) {
            return;
        }
        mK94T("deleteTagDataFromCache", lNd998wZPJpxWz, "cb_gmv_tags", net.one97.paytm.vipcashback.kmp.gmvstreak.RFQ3AA8.zPJpxWz(lNd998wZPJpxWz.getString("cb_gmv_tags", ""), str), str);
        mK94T("deleteTagDataFromCache", lNd998wZPJpxWz, "cb_gmv_activate_tags", net.one97.paytm.vipcashback.kmp.gmvstreak.RFQ3AA8.zPJpxWz(lNd998wZPJpxWz.getString("cb_gmv_activate_tags", ""), str), str);
        mK94T("deleteTagDataFromCache", lNd998wZPJpxWz, "gmv_bonus_time", net.one97.paytm.vipcashback.kmp.gmvstreak.RFQ3AA8.rjljd6i(lNd998wZPJpxWz.getString("gmv_bonus_time", ""), str), str);
    }
}
