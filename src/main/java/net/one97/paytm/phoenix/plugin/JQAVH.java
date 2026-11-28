package net.one97.paytm.phoenix.plugin;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.volley.Header;
import com.android.volley.NetworkResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.MTSDKInteractor;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.postpaymentsdk.mandate.MandatePpsOnBackCallback;
import net.one97.paytm.postpaymentsdk.mandate.MandatePpsSessionManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH {
    public static Runnable ivfTYNl;
    public static volatile String zDWsfFRp;
    public static final JQAVH eszJ2B0a = new JQAVH();
    public static final List aXYSYCVY = CollectionsKt.listOf((Object[]) new Integer[]{3, 3, 5, 5, 5});
    public static final Handler eLbhX59K = new Handler(Looper.getMainLooper());
    public static final int osx7Pl0E = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements He.AAnYcst {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ MY3jR eszJ2B0a;
        public final /* synthetic */ List zDWsfFRp;

        public AAnYcst(MY3jR mY3jR, int i10, Context context, List list) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = i10;
            this.eLbhX59K = context;
            this.zDWsfFRp = list;
        }

        @Override // He.AAnYcst
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR mY3jR, String str) {
            if (Intrinsics.areEqual(JQAVH.zDWsfFRp, this.eszJ2B0a.eLbhX59K())) {
                String status = mY3jR != null ? mY3jR.getStatus() : null;
                JQAVH jqavh = JQAVH.eszJ2B0a;
                if (!jqavh.q1ORKN(status) || str == null || StringsKt.isBlank(str)) {
                    jqavh.jAM6dcNA(this.eLbhX59K, this.eszJ2B0a, this.zDWsfFRp, this.aXYSYCVY);
                } else {
                    MandatePpsSessionManager.openOrUpdate$default(MandatePpsSessionManager.INSTANCE, this.eLbhX59K, str, null, 4, null);
                    jqavh.sMxPLer();
                }
            }
        }

        @Override // He.AAnYcst
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (Intrinsics.areEqual(JQAVH.zDWsfFRp, this.eszJ2B0a.eLbhX59K())) {
                JQAVH jqavh = JQAVH.eszJ2B0a;
                int iBsO5Vo = jqavh.bsO5Vo(n1vNRFSd);
                if (iBsO5Vo == -1) {
                    jqavh.jAM6dcNA(this.eLbhX59K, this.eszJ2B0a, this.zDWsfFRp, this.aXYSYCVY);
                    return;
                }
                if (iBsO5Vo != 429) {
                    jqavh.qLLw0g(this.eLbhX59K, this.eszJ2B0a);
                    return;
                }
                String strMTWLV = jqavh.mTWLV(n1vNRFSd);
                if (strMTWLV == null || StringsKt.isBlank(strMTWLV)) {
                    jqavh.qLLw0g(this.eLbhX59K, this.eszJ2B0a);
                    return;
                }
                List listUYRSwDm = jqavh.uYRSwDm(strMTWLV);
                if (listUYRSwDm == null) {
                    listUYRSwDm = this.zDWsfFRp;
                }
                Objects.toString(listUYRSwDm);
                jqavh.jAM6dcNA(this.eLbhX59K, this.eszJ2B0a, listUYRSwDm, this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;

        public MY3jR(String rawJson, String txnId, String screenName) {
            Intrinsics.checkNotNullParameter(rawJson, "rawJson");
            Intrinsics.checkNotNullParameter(txnId, "txnId");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            this.eszJ2B0a = rawJson;
            this.aXYSYCVY = txnId;
            this.eLbhX59K = screenName;
        }

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "Request(rawJson=" + this.eszJ2B0a + ", txnId=" + this.aXYSYCVY + ", screenName=" + this.eLbhX59K + ")";
        }
    }

    public static final boolean n84TFkA9(MY3jR mY3jR) {
        return eszJ2B0a.uTIfLNK0(mY3jR.eLbhX59K());
    }

    public static final void rtsRj(Context context, MY3jR mY3jR, List list, int i10) {
        eszJ2B0a.yxejkub(context, mY3jR, list, i10);
    }

    public final int bsO5Vo(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        NetworkResponse networkResponse;
        if (n1vNRFSd != null && (networkResponse = n1vNRFSd.networkResponse) != null) {
            return networkResponse.statusCode;
        }
        Integer num = null;
        if (n1vNRFSd != null) {
            Integer numValueOf = Integer.valueOf(n1vNRFSd.getStatusCode());
            if (numValueOf.intValue() != 0) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final synchronized String c1pvtY(String rawJson, String status) {
        Object objM429constructorimpl;
        Object obj;
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        Intrinsics.checkNotNullParameter(status, "status");
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(rawJson);
            JSONObject jSONObjectZPJpxWz = zPJpxWz(jSONObject);
            jSONObjectZPJpxWz.put("status", status);
            jSONObjectZPJpxWz.put("txnStatus", status);
            objM429constructorimpl = Result.m429constructorimpl(jSONObject.toString());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl == null) {
            obj = objM429constructorimpl;
        } else {
            thM432exceptionOrNullimpl.getMessage();
            obj = rawJson;
        }
        return (String) obj;
    }

    public final void jAM6dcNA(final Context context, final MY3jR mY3jR, final List list, int i10) {
        final int i11 = i10 + 1;
        if (i11 >= list.size()) {
            qLLw0g(context, mY3jR);
            return;
        }
        long jIntValue = ((long) ((Number) list.get(i10)).intValue()) * 1000;
        Runnable runnable = new Runnable() { // from class: net.one97.paytm.phoenix.plugin.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                JQAVH.rtsRj(context, mY3jR, list, i11);
            }
        };
        ivfTYNl = runnable;
        eLbhX59K.postDelayed(runnable, jIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    public final String mTWLV(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        Object objM429constructorimpl;
        String value;
        NetworkResponse networkResponse;
        List<Header> list;
        Object next;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (n1vNRFSd == null || (networkResponse = n1vNRFSd.networkResponse) == null || (list = networkResponse.allHeaders) == null) {
                value = null;
            } else {
                Iterator<T> it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!StringsKt.equals(((Header) next).getName(), "pollduration", true));
                Header header = (Header) next;
                if (header != null) {
                    value = header.getValue();
                } else {
                    value = null;
                }
            }
            objM429constructorimpl = Result.m429constructorimpl(value);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (String) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public final synchronized void oyaOvpOs(Context context, final MY3jR request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        sMxPLer();
        zDWsfFRp = request.eLbhX59K();
        request.eLbhX59K();
        MandatePpsSessionManager.INSTANCE.openOrUpdate(context, request.eszJ2B0a(), new MandatePpsOnBackCallback() { // from class: net.one97.paytm.phoenix.plugin.GU39Hcg
            @Override // net.one97.paytm.postpaymentsdk.mandate.MandatePpsOnBackCallback
            public final boolean onBack() {
                return JQAVH.n84TFkA9(request);
            }
        });
        List listRJCQt16 = rJCQt16(context);
        listRJCQt16.size();
        listRJCQt16.toString();
        yxejkub(context, request, listRJCQt16, 0);
    }

    public final boolean q1ORKN(String str) {
        return StringsKt.equals(str, "SUCCESS", true) || StringsKt.equals(str, "FAILURE", true) || StringsKt.equals(str, "DEEMED", true);
    }

    public final void qLLw0g(Context context, MY3jR mY3jR) {
        MandatePpsSessionManager.openOrUpdate$default(MandatePpsSessionManager.INSTANCE, context, c1pvtY(mY3jR.eszJ2B0a(), "PENDING"), null, 4, null);
        sMxPLer();
    }

    public final List rJCQt16(Context context) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            List listUYRSwDm = uYRSwDm(UpiGTMLoader.pv6OM().lOS5q(context));
            if (listUYRSwDm == null) {
                listUYRSwDm = aXYSYCVY;
            }
            objM429constructorimpl = Result.m429constructorimpl(listUYRSwDm);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        List list = aXYSYCVY;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = list;
        }
        return (List) objM429constructorimpl;
    }

    public final synchronized void sMxPLer() {
        try {
            Runnable runnable = ivfTYNl;
            if (runnable != null) {
                eLbhX59K.removeCallbacks(runnable);
            }
            ivfTYNl = null;
            zDWsfFRp = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized boolean uTIfLNK0(String str) {
        if (!Intrinsics.areEqual(zDWsfFRp, str)) {
            return false;
        }
        sMxPLer();
        return false;
    }

    public final List uYRSwDm(String str) {
        List listSplit$default;
        if (str != null && (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it2.next()).toString());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    public final void yxejkub(Context context, MY3jR mY3jR, List list, int i10) {
        if (!Intrinsics.areEqual(zDWsfFRp, mY3jR.eLbhX59K())) {
            mY3jR.eLbhX59K();
        } else if (i10 >= list.size()) {
            qLLw0g(context, mY3jR);
        } else {
            MTSDKInteractor.rtsRj(context, mY3jR.eLbhX59K(), new AAnYcst(mY3jR, i10, context, list), mY3jR.aXYSYCVY(), false, 16, null);
        }
    }

    public final JSONObject zPJpxWz(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("redirectToPps")) {
            jSONObject = jSONObject.getJSONObject("redirectToPps");
        }
        Object objOpt = jSONObject.opt("data");
        String str = objOpt instanceof String ? (String) objOpt : null;
        if (str != null && !StringsKt.isBlank(str)) {
            JSONObject jSONObject2 = new JSONObject(str);
            jSONObject.put("data", jSONObject2);
            return jSONObject2;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        Intrinsics.checkNotNull(jSONObject);
        return jSONObject;
    }
}
