package net.one97.paytm.phoenix.util;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.h5sdk.PaytmH5GtmDataLoader;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PhoenixDomainControlHelper {
    public static List dUI84;
    public static List eLbhX59K;
    public static List ivfTYNl;
    public static Map jAM6dcNA;
    public static String mTWLV;
    public static List oZ7qYn;
    public static List osx7Pl0E;
    public static String q1ORKN;
    public static List qLLw0g;
    public static String rJCQt16;
    public static List rjljd6i;
    public static Set rtsRj;
    public static List uTIfLNK0;
    public static List uYRSwDm;
    public static List yxejkub;
    public static List zDWsfFRp;
    public static List zPJpxWz;
    public static final PhoenixDomainControlHelper eszJ2B0a = new PhoenixDomainControlHelper();
    public static final String aXYSYCVY = PhoenixDomainControlHelper.class.getSimpleName() + "Url Redirection";
    public static final int oyaOvpOs = 8;

    public static /* synthetic */ String aXYSYCVY(PhoenixDomainControlHelper phoenixDomainControlHelper, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "h5_aid_map";
        }
        return phoenixDomainControlHelper.eszJ2B0a(str);
    }

    public static /* synthetic */ String zPJpxWz(PhoenixDomainControlHelper phoenixDomainControlHelper, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "h5_uri_miniapp_map";
        }
        return phoenixDomainControlHelper.rjljd6i(str);
    }

    public final void bsO5Vo(List list) {
        eLbhX59K = list;
    }

    public final List dUI84() {
        if (rjljd6i == null) {
            rjljd6i = PaytmH5GtmDataLoader.getInstance().getBlackListExtension("h5_mini_app_blocked_url_schemes");
        }
        return rjljd6i;
    }

    public final List eLbhX59K() {
        return zDWsfFRp;
    }

    public final String eszJ2B0a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (TextUtils.isEmpty(mTWLV)) {
            mTWLV = PaytmH5GtmDataLoader.getInstance().getCustomSchemeMappingData(key);
        }
        return mTWLV;
    }

    public final List ivfTYNl() {
        if (dUI84 == null) {
            dUI84 = PaytmH5GtmDataLoader.getInstance().getBlackListExtension("h5_mini_app_blocked_extensions");
        }
        return dUI84;
    }

    public final List jAM6dcNA() {
        if (uYRSwDm == null) {
            uYRSwDm = PaytmH5GtmDataLoader.getInstance().getAppManagerData("internalWhiteListedWebViewDomain");
        }
        return uYRSwDm;
    }

    public final Set mTWLV() {
        Object objM429constructorimpl;
        Set setEmptySet;
        if (rtsRj == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("whitelisted_aid_network_switch", "86b957da98ca491aa8ca8a49fcfdfdcf");
                if (strKHUok5hr == null || strKHUok5hr.length() == 0) {
                    setEmptySet = SetsKt.emptySet();
                } else {
                    List listSplit$default = StringsKt.split$default((CharSequence) strKHUok5hr, new String[]{","}, false, 0, 6, (Object) null);
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                    Iterator it2 = listSplit$default.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    setEmptySet = CollectionsKt.toSet(arrayList2);
                }
                objM429constructorimpl = Result.m429constructorimpl(setEmptySet);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                thM432exceptionOrNullimpl.getMessage();
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            rtsRj = (Set) objM429constructorimpl;
        }
        return rtsRj;
    }

    public final void n84TFkA9(List list) {
        zDWsfFRp = list;
    }

    public final List oZ7qYn() {
        List listJAM6dcNA = jAM6dcNA();
        List listRJCQt16 = rJCQt16();
        ArrayList arrayList = new ArrayList();
        if (listJAM6dcNA != null) {
            arrayList.addAll(listJAM6dcNA);
        }
        if (listRJCQt16 != null) {
            arrayList.addAll(listRJCQt16);
        }
        return arrayList;
    }

    public final List osx7Pl0E() {
        if (oZ7qYn == null) {
            oZ7qYn = PaytmH5GtmDataLoader.getInstance().getBlackListMimeTypes("h5_mini_app_blocked_mime_types");
        }
        return oZ7qYn;
    }

    public final List oyaOvpOs(String str) {
        uTIfLNK0();
        ArrayList arrayList = new ArrayList();
        List list = ivfTYNl;
        if (list != null) {
            if (!CollectionsKt.contains(list, str)) {
                arrayList.add(str);
            }
            List<String> list2 = eLbhX59K;
            if (list2 != null) {
                for (String str2 : list2) {
                    if (!list.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
            }
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public final String q1ORKN() {
        if (rJCQt16 == null) {
            rJCQt16 = PaytmH5GtmDataLoader.getInstance().getMaxContactBatchSize("jwtTokenJson");
        }
        String str = rJCQt16;
        return str == null ? "" : str;
    }

    public final Map qLLw0g() {
        Object objM429constructorimpl;
        if (jAM6dcNA == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl((Map) new Gson().fromJson(PaytmH5GtmDataLoader.getInstance().getMaxContactBatchSize("external_scheme_whitelisting"), new TypeToken<Map<String, ? extends Set<? extends String>>>() { // from class: net.one97.paytm.phoenix.util.PhoenixDomainControlHelper$getExternalRedirectionAidUrlSchemeMap$1$1
                }.getType()));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                thM432exceptionOrNullimpl.getMessage();
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            jAM6dcNA = (Map) objM429constructorimpl;
        }
        return jAM6dcNA;
    }

    public final List rJCQt16() {
        if (yxejkub == null) {
            yxejkub = PaytmH5GtmDataLoader.getInstance().getAppManagerData("externalWhiteListedWebViewDomain");
        }
        return yxejkub;
    }

    public final String rjljd6i(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (q1ORKN == null) {
            q1ORKN = PaytmH5GtmDataLoader.getInstance().getCustomSchemeMappingData(key);
        }
        return q1ORKN;
    }

    public final List rtsRj() {
        if (uTIfLNK0 == null) {
            List<String> whitelistedRedirectedUrl = PaytmH5GtmDataLoader.getInstance().getWhitelistedRedirectedUrl("whitelisted_redirect_deeplink_schema");
            if (whitelistedRedirectedUrl == null) {
                whitelistedRedirectedUrl = CollectionsKt.listOf("paytmmp://");
            }
            uTIfLNK0 = whitelistedRedirectedUrl;
        }
        return uTIfLNK0;
    }

    public final List uTIfLNK0() {
        if (ivfTYNl == null) {
            ivfTYNl = oZ7qYn();
        }
        return ivfTYNl;
    }

    public final List uYRSwDm() {
        if (qLLw0g == null) {
            qLLw0g = PaytmH5GtmDataLoader.getInstance().getWhiteListExtension("h5_mini_app_allowed_extensions");
        }
        return qLLw0g;
    }

    public final List yxejkub() {
        if (zPJpxWz == null) {
            zPJpxWz = PaytmH5GtmDataLoader.getInstance().getWhiteListRequestHeader("h5_mini_app_allowed_request_headers");
        }
        return zPJpxWz;
    }

    public final List zDWsfFRp() {
        if (osx7Pl0E == null) {
            osx7Pl0E = PaytmH5GtmDataLoader.getInstance().getWhitelistAid("miniapp_global_domain_blacklist");
        }
        return osx7Pl0E;
    }
}
