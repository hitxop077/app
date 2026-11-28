package p026an;

import Ac.HicDZW;
import C6.AAnYcst;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.travel.train.utils.VI3TfJlk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.smssdk.GU39Hcg;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.MY3jR;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import net.one97.paytm.smssdk.communicators.SmsClassifierCommunicator;
import net.one97.paytm.utils.PI2oT3rO;
import p086cn.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final String aXYSYCVY = "ClassifierUtils";
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: an.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(LNd998w.rjljd6i());
        }
    });
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: an.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(LNd998w.ivfTYNl());
        }
    });
    public static final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: an.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LNd998w.zDWsfFRp();
        }
    });
    public static final int osx7Pl0E = 8;

    public static final int ivfTYNl() {
        return GTMLoader.pGHyP().pIeOLUO0("sms_classifier_batch_size", 1);
    }

    public static final boolean rjljd6i() {
        try {
            int iPIeOLUO0 = GTMLoader.pGHyP().pIeOLUO0("enable_sms_parser", 0);
            if (iPIeOLUO0 == GU39Hcg.MY3jR.ALL.ordinal()) {
                return true;
            }
            if (iPIeOLUO0 != GU39Hcg.MY3jR.CUG.ordinal()) {
                GU39Hcg.MY3jR.NONE.ordinal();
                return false;
            }
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("parserInternalUsers", "");
            Intrinsics.checkNotNull(strKHUok5hr);
            List listSplit$default = StringsKt.split$default((CharSequence) strKHUok5hr, new char[]{','}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
            }
            return arrayList.contains(p497q7.LNd998w.gOqrBax(CJRJarvisApplication.INSTANCE.aXYSYCVY()));
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return false;
        }
    }

    public static final String zDWsfFRp() {
        return GTMLoader.pGHyP().kHUok5hr("classifierConfigUrl", "https://webappsstatic.paytm.com/oclassets/sms/ml/config.json");
    }

    public final int dUI84() {
        return ((Number) zDWsfFRp.getValue()).intValue();
    }

    public final boolean oZ7qYn() {
        return ((Boolean) eLbhX59K.getValue()).booleanValue();
    }

    public final String osx7Pl0E() {
        return (String) ivfTYNl.getValue();
    }

    public final void q1ORKN(String str) {
        HashMap map = new HashMap();
        map.put("event_category", "ml_parser_download");
        map.put("event_action", str);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = "VERTICAL_NAME".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, CJRCommonNetworkCall.VerticalId.JARVIS);
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public final void qLLw0g(Context context, String str) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("debugSmsClassifier");
        n1vNRFSd.pIeOLUO0(str);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
    }

    public final void uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (oZ7qYn()) {
            RFQ3AA8 rfq3aa8SMxPLer = SmsSdkUtils.eszJ2B0a.sMxPLer(context);
            if (!rfq3aa8SMxPLer.eszJ2B0a()) {
                rfq3aa8SMxPLer.toString();
                return;
            }
            AAnYcst aAnYcstEszJ2B0a = MY3jR.eszJ2B0a.eszJ2B0a(context);
            if (zPJpxWz(context)) {
                uYRSwDm();
                VI3TfJlk.MY3jR mY3jR = VI3TfJlk.eszJ2B0a;
                if (VI3TfJlk.MY3jR.aXYSYCVY(mY3jR, aAnYcstEszJ2B0a, "dd_request_tracker_key", false, 2, null)) {
                    int iJAM6dcNA = AAnYcst.jAM6dcNA(aAnYcstEszJ2B0a, "dd_request_tracker_key", 0, false, 4, null);
                    aAnYcstEszJ2B0a = aAnYcstEszJ2B0a;
                    if (iJAM6dcNA == 1) {
                        q1ORKN("dd_success");
                        aAnYcstEszJ2B0a.eTQUrp("dd_request_tracker_key", 2, false);
                        return;
                    }
                }
                if (VI3TfJlk.MY3jR.aXYSYCVY(mY3jR, aAnYcstEszJ2B0a, "dd_request_tracker_key", false, 2, null)) {
                    return;
                }
                aAnYcstEszJ2B0a.eTQUrp("dd_request_tracker_key", 2, false);
                return;
            }
            fe6rs.AAnYcst aAnYcstEszJ2B0a2 = fe6rs.RFQ3AA8.eszJ2B0a(context);
            Intrinsics.checkNotNullExpressionValue(aAnYcstEszJ2B0a2, "create(...)");
            if (p480pl.MY3jR.zPJpxWz()) {
                Intrinsics.checkNotNull(aAnYcstEszJ2B0a2.eLbhX59K(CollectionsKt.listOf("ml_parser")));
            } else {
                fe6rs.LNd998w lNd998wAXYSYCVY = fe6rs.LNd998w.eLbhX59K().eszJ2B0a("ml_parser").aXYSYCVY();
                Intrinsics.checkNotNullExpressionValue(lNd998wAXYSYCVY, "build(...)");
                aAnYcstEszJ2B0a2.osx7Pl0E(lNd998wAXYSYCVY);
                qLLw0g(context, "startInstall : ml_parser");
            }
            if (VI3TfJlk.MY3jR.aXYSYCVY(VI3TfJlk.eszJ2B0a, aAnYcstEszJ2B0a, "dd_request_tracker_key", false, 2, null)) {
                return;
            }
            q1ORKN("dd_trigger");
            aAnYcstEszJ2B0a.eTQUrp("dd_request_tracker_key", 1, false);
        }
    }

    public final void uYRSwDm() {
        SmsClassifierCommunicator smsClassifierCommunicatorRtsRj = JQAVH.eszJ2B0a.rtsRj();
        if (smsClassifierCommunicatorRtsRj != null) {
            smsClassifierCommunicatorRtsRj.downloadParserDependencies();
        }
    }

    public final boolean zPJpxWz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return fe6rs.RFQ3AA8.eszJ2B0a(context).oZ7qYn().contains("ml_parser");
    }
}
