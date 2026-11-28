package net.one97.paytm.pluginupi.common.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RNKsLmd {
    public static List aXYSYCVY;
    public static int eLbhX59K;
    public static boolean ivfTYNl;
    public static final RNKsLmd eszJ2B0a = new RNKsLmd();
    public static Handler zDWsfFRp = new Handler(Looper.getMainLooper());
    public static final int osx7Pl0E = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        static /* synthetic */ void eLbhX59K(AAnYcst aAnYcst, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, MY3jR mY3jR, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
            }
            if ((i10 & 2) != 0) {
                mY3jR = null;
            }
            aAnYcst.eszJ2B0a(n1vNRFSd, mY3jR);
        }

        void aXYSYCVY(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa, MY3jR mY3jR);

        void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, MY3jR mY3jR);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public RFQ3AA8 aXYSYCVY;
        public Integer eszJ2B0a;

        public MY3jR(Integer num, RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = num;
            this.aXYSYCVY = rfq3aa8;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public final Integer eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            Integer num = this.eszJ2B0a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            return iHashCode + (rfq3aa8 != null ? rfq3aa8.hashCode() : 0);
        }

        public String toString() {
            return "StatusAPIMetaInfo(totalPollingCount=" + this.eszJ2B0a + ", upiPluginPollingErrorType=" + this.aXYSYCVY + ")";
        }

        public /* synthetic */ MY3jR(Integer num, RFQ3AA8 rfq3aa8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : rfq3aa8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        POLLING_EXHAUSTED,
        NETWORK_ERROR,
        POLLING_STOPPED_MANUALLY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }
    }

    public static final void osx7Pl0E(Context context, net.one97.paytm.pluginupi.common.model.U080F u080f, AAnYcst aAnYcst) {
        if (!eszJ2B0a.zDWsfFRp()) {
            eLbhX59K++;
            net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, context, u080f, null, null, 0, 0, false, false, null, null, 988, null);
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        p746yj.ZKBAd zKBAd = p746yj.ZKBAd.UPI_POLLING_STOPPED_MANUALLY;
        n1vNRFSd.setmErrorCode(zKBAd.getErrorCode());
        n1vNRFSd.setAlertMessage(zKBAd.getErrorMessage());
        aAnYcst.eszJ2B0a(n1vNRFSd, new MY3jR(Integer.valueOf(eLbhX59K), RFQ3AA8.POLLING_STOPPED_MANUALLY));
    }

    public static final void uYRSwDm(List list, AAnYcst aAnYcst, String str, Context context, String str2, HashMap map, HashMap map2, String str3, Lj.N1vNRFSd n1vNRFSd, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof Lj.N1vNRFSd) {
            eszJ2B0a.rjljd6i((Lj.N1vNRFSd) iJRPaytmDataModel, list, aAnYcst, str, context, str2, map, map2, str3, n1vNRFSd);
        }
    }

    public static final void yxejkub(AAnYcst aAnYcst, List list, String str, Context context, String str2, HashMap map, HashMap map2, String str3, Lj.N1vNRFSd n1vNRFSd, VolleyError volleyError) {
        RNKsLmd rNKsLmd = eszJ2B0a;
        if (rNKsLmd.q1ORKN(volleyError instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd ? (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError : null)) {
            AAnYcst.eLbhX59K(aAnYcst, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError), null, 2, null);
            return;
        }
        Lj.N1vNRFSd n1vNRFSd2 = new Lj.N1vNRFSd();
        n1vNRFSd2.setStatus("PENDING");
        n1vNRFSd2.setRespCode("106");
        rNKsLmd.rjljd6i(n1vNRFSd2, list, aAnYcst, str, context, str2, map, map2, str3, n1vNRFSd);
    }

    public final List dUI84() {
        Integer intOrNull;
        String strBaBvqf = UpiGTMLoader.pv6OM().baBvqf();
        if (strBaBvqf == null || StringsKt.isBlank(strBaBvqf)) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) strBaBvqf, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            try {
                intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it2.next()).toString());
            } catch (NumberFormatException unused) {
                intOrNull = null;
            }
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        if (arrayList.isEmpty()) {
            List listSplit$default2 = StringsKt.split$default((CharSequence) "100,150,200,400,800,1600", new String[]{","}, false, 0, 6, (Object) null);
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
            Iterator it3 = listSplit$default2.iterator();
            while (it3.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt(StringsKt.trim((CharSequence) it3.next()).toString())));
            }
        }
        return arrayList;
    }

    public final void ivfTYNl(List list, final Context mContext, final net.one97.paytm.pluginupi.common.model.U080F requestModel, final AAnYcst callback) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int size = list != null ? list.size() : 0;
        int i10 = eLbhX59K;
        if (i10 >= size) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            p746yj.ZKBAd zKBAd = p746yj.ZKBAd.UPI_POLLING_EXHAUSTED_ERROR;
            n1vNRFSd.setmErrorCode(zKBAd.getErrorCode());
            n1vNRFSd.setAlertMessage(zKBAd.getErrorMessage());
            callback.eszJ2B0a(n1vNRFSd, new MY3jR(Integer.valueOf(eLbhX59K), RFQ3AA8.POLLING_EXHAUSTED));
            Unit unit = Unit.INSTANCE;
            return;
        }
        RFQ3AA8 rfq3aa8 = null;
        byte b10 = 0;
        if (list != null) {
            long jIntValue = ((Number) list.get(i10)).intValue();
            Handler handlerOZ7qYn = eszJ2B0a.oZ7qYn();
            if ((handlerOZ7qYn != null ? Boolean.valueOf(handlerOZ7qYn.postDelayed(new Runnable() { // from class: net.one97.paytm.pluginupi.common.utils.AfGFIA
                @Override // java.lang.Runnable
                public final void run() {
                    RNKsLmd.osx7Pl0E(mContext, requestModel, callback);
                }
            }, jIntValue)) : null) != null) {
                return;
            }
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        p746yj.ZKBAd zKBAd2 = p746yj.ZKBAd.UPI_POLLING_EXHAUSTED_ERROR;
        n1vNRFSd2.setmErrorCode(zKBAd2.getErrorCode());
        n1vNRFSd2.setAlertMessage(zKBAd2.getErrorMessage());
        callback.eszJ2B0a(n1vNRFSd2, new MY3jR(Integer.valueOf(eLbhX59K), rfq3aa8, 2, b10 == true ? 1 : 0));
        Unit unit2 = Unit.INSTANCE;
    }

    public final Handler oZ7qYn() {
        return zDWsfFRp;
    }

    public final boolean q1ORKN(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        NetworkResponse networkResponse;
        String strKYt7w = UpiGTMLoader.pv6OM().kYt7w();
        Intrinsics.checkNotNullExpressionValue(strKYt7w, "getStatusApiFailureErrorCodes(...)");
        return StringsKt.contains((CharSequence) strKYt7w, (CharSequence) String.valueOf((n1vNRFSd == null || (networkResponse = n1vNRFSd.networkResponse) == null) ? null : Integer.valueOf(networkResponse.statusCode)), false);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f  */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    public final boolean qLLw0g(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String strSgCXktTD;
        NetworkResponse networkResponse;
        String strKEFka3 = UpiGTMLoader.pv6OM().kEFka3();
        Intrinsics.checkNotNullExpressionValue(strKEFka3, "networkErrorCode(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) strKEFka3, new String[]{","}, false, 0, 6, (Object) null);
        Integer numValueOf = null;
        if (CollectionsKt.contains(listSplit$default, n1vNRFSd != null ? Integer.valueOf(n1vNRFSd.getStatusCode()).toString() : null)) {
            if (!(n1vNRFSd != null ? n1vNRFSd.isRequestSent() : false)) {
                strSgCXktTD = UpiGTMLoader.pv6OM().sgCXktTD();
                Intrinsics.checkNotNullExpressionValue(strSgCXktTD, "getInitApiPendingErrorCodes(...)");
                if (n1vNRFSd != null) {
                    numValueOf = Integer.valueOf(networkResponse.statusCode);
                }
                if (StringsKt.contains((CharSequence) strSgCXktTD, (CharSequence) String.valueOf(numValueOf), false)) {
                    return false;
                }
            }
        } else {
            strSgCXktTD = UpiGTMLoader.pv6OM().sgCXktTD();
            Intrinsics.checkNotNullExpressionValue(strSgCXktTD, "getInitApiPendingErrorCodes(...)");
            if (n1vNRFSd != null && (networkResponse = n1vNRFSd.networkResponse) != null) {
                numValueOf = Integer.valueOf(networkResponse.statusCode);
            }
            if (StringsKt.contains((CharSequence) strSgCXktTD, (CharSequence) String.valueOf(numValueOf), false)) {
                return false;
            }
        }
        return true;
    }

    public final void rjljd6i(Lj.N1vNRFSd n1vNRFSd, List list, AAnYcst aAnYcst, String str, Context context, String str2, HashMap map, HashMap map2, String str3, Lj.N1vNRFSd n1vNRFSd2) {
        if (StringsKt.equals(n1vNRFSd.getStatus(), "PENDING", true) && Intrinsics.areEqual(n1vNRFSd.getRespCode(), "106")) {
            uTIfLNK0(list, aAnYcst, str, context, str2, map, map2, str3, n1vNRFSd2);
            return;
        }
        int i10 = 2;
        RFQ3AA8 rfq3aa8 = null;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        if (StringsKt.equals(n1vNRFSd.getStatus(), "SUCCESS", true) && Intrinsics.areEqual(n1vNRFSd.getRespCode(), "0")) {
            aAnYcst.aXYSYCVY(n1vNRFSd, new MY3jR(Integer.valueOf(eLbhX59K), rfq3aa8, i10, b12 == true ? 1 : 0));
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd3 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd3.setmErrorCode(n1vNRFSd.getRespCode());
        n1vNRFSd3.setAlertMessage(n1vNRFSd.getRespMessage());
        aAnYcst.eszJ2B0a(n1vNRFSd3, new MY3jR(Integer.valueOf(eLbhX59K), b11 == true ? 1 : 0, i10, b10 == true ? 1 : 0));
    }

    public final void uTIfLNK0(final List list, final AAnYcst callback, final String str, final Context mContext, final String url, final HashMap map, final HashMap map2, final String str2, final Lj.N1vNRFSd upiPluginBaseGetPollingStatus) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(upiPluginBaseGetPollingStatus, "upiPluginBaseGetPollingStatus");
        if (!Gyx10a.sVizei(mContext)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            p746yj.ZKBAd zKBAd = p746yj.ZKBAd.UPI_POLLING_NETWORK_ERROR;
            n1vNRFSd.setmErrorCode(zKBAd.getErrorCode());
            n1vNRFSd.setAlertMessage(zKBAd.getErrorMessage());
            callback.eszJ2B0a(n1vNRFSd, new MY3jR(Integer.valueOf(eLbhX59K), RFQ3AA8.NETWORK_ERROR));
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        if (!TextUtils.isEmpty(strValueOf) && map2 != null) {
            map2.put("timestamp", strValueOf);
        }
        int i10 = eLbhX59K + 1;
        if (map2 != null) {
            map2.put("pollIterationCount", String.valueOf(i10));
        }
        ivfTYNl(list, mContext, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.GET, url, upiPluginBaseGetPollingStatus, map2, map, str2, new Response.Listener() { // from class: net.one97.paytm.pluginupi.common.utils.EY5bX
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                RNKsLmd.uYRSwDm(list, callback, str, mContext, url, map, map2, str2, upiPluginBaseGetPollingStatus, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.pluginupi.common.utils.Qq2TyU2J
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                RNKsLmd.yxejkub(callback, list, str, mContext, url, map, map2, str2, upiPluginBaseGetPollingStatus, volleyError);
            }
        }, ""), callback);
    }

    public final boolean zDWsfFRp() {
        return ivfTYNl;
    }

    public final void zPJpxWz(List list, AAnYcst callback, String str, Context mContext, String url, HashMap map, HashMap map2, String str2, Lj.N1vNRFSd upiPluginBaseGetPollingStatus) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(upiPluginBaseGetPollingStatus, "upiPluginBaseGetPollingStatus");
        aXYSYCVY = list;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            aXYSYCVY = dUI84();
        }
        eLbhX59K = 0;
        ivfTYNl = false;
        uTIfLNK0(aXYSYCVY, callback, str, mContext, url, map, map2, str2, upiPluginBaseGetPollingStatus);
    }
}
