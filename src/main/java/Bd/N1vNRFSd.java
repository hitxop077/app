package Bd;

import Ac.HicDZW;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.PI2oT3rO;
import p497q7.FtRxP0tp;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public HawkEyeEngineRule aXYSYCVY;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;
    public static final Lazy oZ7qYn = LazyKt.lazy(new Function0() { // from class: Bd.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.qLLw0g();
        }
    });
    public final String eszJ2B0a = "HawkEyeFilterEngine";
    public HashSet eLbhX59K = new HashSet();
    public HashMap zDWsfFRp = new HashMap();
    public final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: Bd.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.ivfTYNl();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd aXYSYCVY() {
            return eszJ2B0a();
        }

        public final N1vNRFSd eszJ2B0a() {
            return (N1vNRFSd) N1vNRFSd.oZ7qYn.getValue();
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd() {
        String strOZ7qYn = oZ7qYn();
        if (strOZ7qYn != null) {
            try {
                HawkEyeEngineRule hawkEyeEngineRule = (HawkEyeEngineRule) new Gson().fromJson(strOZ7qYn, HawkEyeEngineRule.class);
                this.aXYSYCVY = hawkEyeEngineRule;
                if (hawkEyeEngineRule != null) {
                    Intrinsics.checkNotNull(hawkEyeEngineRule);
                    osx7Pl0E(hawkEyeEngineRule);
                    mTWLV();
                }
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
            }
        }
    }

    public static final Set ivfTYNl() {
        List listRJCQt16 = GTMLoader.pGHyP().rJCQt16();
        Intrinsics.checkNotNullExpressionValue(listRJCQt16, "getBankSignalVerticalNameList(...)");
        List<String> list = listRJCQt16;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            Intrinsics.checkNotNull(str);
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        return CollectionsKt.toSet(arrayList);
    }

    public static final CharSequence oyaOvpOs(HawkEyeMaskRegex hawkEyeMaskRegex, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        String value = matchResult.getValue();
        int length = (int) (((double) value.length()) * (((double) hawkEyeMaskRegex.getBodyMaskPercent()) / ((double) 100)));
        String strRepeat = StringsKt.repeat(ku.XbU7b.ANY_MARKER, length);
        String strSubstring = value.substring(length);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strRepeat + strSubstring;
    }

    public static final N1vNRFSd qLLw0g() {
        return new N1vNRFSd();
    }

    public static /* synthetic */ List zPJpxWz(N1vNRFSd n1vNRFSd, PI2oT3rO.N1vNRFSd n1vNRFSd2, HashMap map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            n1vNRFSd2 = null;
        }
        if ((i10 & 2) != 0) {
            map = null;
        }
        return n1vNRFSd.rjljd6i(n1vNRFSd2, map);
    }

    public final boolean bsO5Vo(HashMap hawkEyeData) {
        Intrinsics.checkNotNullParameter(hawkEyeData, "hawkEyeData");
        return uTIfLNK0(zPJpxWz(this, null, hawkEyeData, 1, null));
    }

    public final Set dUI84() {
        return (Set) this.ivfTYNl.getValue();
    }

    public final boolean jAM6dcNA() {
        return this.eLbhX59K.contains(Lx1jI.mdZSo(CJRJarvisApplication.INSTANCE.aXYSYCVY()));
    }

    public final boolean mTWLV() {
        return GTMLoader.pGHyP().mK94T("isHawkeyeFilterEnabled", false);
    }

    public final boolean n84TFkA9(PI2oT3rO.N1vNRFSd payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return uTIfLNK0(zPJpxWz(this, payload, null, 2, null));
    }

    public final String oZ7qYn() {
        return GTMLoader.pGHyP().mO2eijT("hawkeyeEngineRule");
    }

    public final void osx7Pl0E(HawkEyeEngineRule hawkEyeEngineRule) {
        ArrayList<Rule> rules;
        ArrayList<String> whiteListedUsers;
        if (hawkEyeEngineRule != null && (whiteListedUsers = hawkEyeEngineRule.getWhiteListedUsers()) != null) {
            Iterator<T> it2 = whiteListedUsers.iterator();
            while (it2.hasNext()) {
                this.eLbhX59K.add((String) it2.next());
            }
        }
        if (hawkEyeEngineRule == null || (rules = hawkEyeEngineRule.getRules()) == null) {
            return;
        }
        for (Rule rule : rules) {
            StringBuilder sb2 = new StringBuilder();
            if (rule.getEventType() != null) {
                String eventType = rule.getEventType();
                Intrinsics.checkNotNull(eventType);
                String lowerCase = eventType.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                sb2.append(lowerCase);
            }
            if (rule.getFlowName() != null) {
                String flowName = rule.getFlowName();
                Intrinsics.checkNotNull(flowName);
                String lowerCase2 = flowName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                sb2.append(lowerCase2);
            }
            if (rule.getVerticalName() != null) {
                String verticalName = rule.getVerticalName();
                Intrinsics.checkNotNull(verticalName);
                String lowerCase3 = verticalName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                sb2.append(lowerCase3);
            }
            if (rule.getLastKillReason() != null) {
                String lastKillReason = rule.getLastKillReason();
                Intrinsics.checkNotNull(lastKillReason);
                String lowerCase4 = lastKillReason.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                sb2.append(lowerCase4);
            }
            if (rule.getTraceName() != null) {
                String traceName = rule.getTraceName();
                Intrinsics.checkNotNull(traceName);
                String lowerCase5 = traceName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                sb2.append(lowerCase5);
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (string.length() > 0) {
                HashMap map = this.zDWsfFRp;
                Boolean block = rule.getBlock();
                map.put(string, Boolean.valueOf(block != null ? block.booleanValue() : false));
            }
        }
    }

    public final boolean q1ORKN(List list) {
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Object orDefault = this.zDWsfFRp.getOrDefault((String) it2.next(), Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
            if (((Boolean) orDefault).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean rJCQt16() {
        return uTIfLNK0(CollectionsKt.listOf((Object[]) new String[]{"localerrortask-logging", "localerrortask-enqueue"}));
    }

    public final List rjljd6i(PI2oT3rO.N1vNRFSd n1vNRFSd, HashMap map) {
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        ArrayList arrayList = new ArrayList();
        if ((n1vNRFSd != null ? n1vNRFSd.akPTh9t() : null) != null) {
            String strAkPTh9t = n1vNRFSd.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(strAkPTh9t, "getEventType(...)");
            lowerCase = strAkPTh9t.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        } else {
            if ((map != null ? map.get("eventType") : null) != null) {
                lowerCase = String.valueOf(map.get("eventType")).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList.add(lowerCase);
            } else {
                lowerCase = null;
            }
        }
        if ((n1vNRFSd != null ? n1vNRFSd.oqgjooY() : null) != null) {
            String strOqgjooY = n1vNRFSd.oqgjooY();
            Intrinsics.checkNotNullExpressionValue(strOqgjooY, "getFlownName(...)");
            lowerCase2 = strOqgjooY.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            arrayList.add(lowerCase2);
        } else {
            if ((map != null ? map.get("flowName") : null) != null) {
                lowerCase2 = String.valueOf(map.get("flowName")).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                arrayList.add(lowerCase2);
            } else {
                lowerCase2 = null;
            }
        }
        if ((n1vNRFSd != null ? n1vNRFSd.zlPyDfl() : null) != null) {
            String strZlPyDfl = n1vNRFSd.zlPyDfl();
            Intrinsics.checkNotNullExpressionValue(strZlPyDfl, "getVerticalName(...)");
            lowerCase3 = strZlPyDfl.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            arrayList.add(lowerCase3);
        } else {
            if ((map != null ? map.get("verticalName") : null) != null) {
                lowerCase3 = String.valueOf(map.get("verticalName")).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                arrayList.add(lowerCase3);
            } else {
                lowerCase3 = null;
            }
        }
        if ((n1vNRFSd != null ? n1vNRFSd.htsFy() : null) != null) {
            String strHtsFy = n1vNRFSd.htsFy();
            Intrinsics.checkNotNullExpressionValue(strHtsFy, "getLastKillReason(...)");
            String lowerCase4 = strHtsFy.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            arrayList.add(lowerCase4);
        } else {
            if ((map != null ? map.get("lkr") : null) != null) {
                String lowerCase5 = String.valueOf(map.get("lkr")).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                arrayList.add(lowerCase5);
            }
        }
        if ((n1vNRFSd != null ? n1vNRFSd.baBvqf() : null) != null) {
            String strBaBvqf = n1vNRFSd.baBvqf();
            Intrinsics.checkNotNullExpressionValue(strBaBvqf, "getTraceName(...)");
            String lowerCase6 = strBaBvqf.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
            arrayList.add(lowerCase6);
        } else {
            if ((map != null ? map.get("tn") : null) != null) {
                String lowerCase7 = String.valueOf(map.get("tn")).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                arrayList.add(lowerCase7);
            }
        }
        if (lowerCase2 != null && lowerCase3 != null) {
            arrayList.add(lowerCase2 + lowerCase3);
        }
        if (lowerCase != null && lowerCase3 != null) {
            arrayList.add(lowerCase + lowerCase3);
        }
        if (lowerCase != null && lowerCase2 != null) {
            arrayList.add(lowerCase + lowerCase2);
        }
        if (lowerCase != null && lowerCase2 != null && lowerCase3 != null) {
            arrayList.add(lowerCase + lowerCase2 + lowerCase3);
        }
        return arrayList;
    }

    public final String rtsRj(String piiDataBody, final HawkEyeMaskRegex maskRegex) {
        Intrinsics.checkNotNullParameter(piiDataBody, "piiDataBody");
        Intrinsics.checkNotNullParameter(maskRegex, "maskRegex");
        String bodyMaskRegex = maskRegex.getBodyMaskRegex();
        if (bodyMaskRegex == null) {
            return piiDataBody;
        }
        if (bodyMaskRegex.length() <= 0) {
            bodyMaskRegex = null;
        }
        if (bodyMaskRegex == null) {
            return piiDataBody;
        }
        Regex regex = new Regex(bodyMaskRegex);
        maskRegex.getBodyMaskPercent();
        maskRegex.getBodyMaskRegex();
        return regex.replace(piiDataBody, new Function1() { // from class: Bd.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.oyaOvpOs(maskRegex, (MatchResult) obj);
            }
        });
    }

    public final boolean uTIfLNK0(List list) {
        if (FtRxP0tp.dUI84()) {
            return true;
        }
        if ((p480pl.MY3jR.oZ7qYn() && !uYRSwDm()) || jAM6dcNA() || !yxejkub(list)) {
            return true;
        }
        if (q1ORKN(list)) {
            return false;
        }
        return mTWLV();
    }

    public final boolean uYRSwDm() {
        return CPitRVD.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY()).qLLw0g("hawkeye_filter_enabled_for_launch", false, false);
    }

    public final boolean yxejkub(List list) {
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (this.zDWsfFRp.containsKey((String) it2.next())) {
                return true;
            }
        }
        return false;
    }
}
