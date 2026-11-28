package net.one97.paytm.pd;

import com.google.gson.Gson;
import easypay.manager.Constants;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.H5ToDiscoveryModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b implements com.paytm.eventflux.sdk.Lx1jI {
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final int zYD7SXW6 = 8;
    public WeakReference njNibPNp;
    public IDClkQ0 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(String payload) {
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(payload, "payload");
            String string = StringsKt.trim((CharSequence) payload).toString();
            boolean z10 = false;
            if (!StringsKt.startsWith$default(string, "{", false, 2, (Object) null)) {
                return false;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONObject jSONObject = new JSONObject(string);
                Object objOpt = jSONObject.opt("data");
                if (objOpt instanceof JSONObject) {
                    jSONObject = (JSONObject) objOpt;
                } else if ((objOpt instanceof String) && !StringsKt.isBlank((CharSequence) objOpt) && StringsKt.startsWith$default(StringsKt.trim((CharSequence) objOpt).toString(), "{", false, 2, (Object) null)) {
                    jSONObject = new JSONObject((String) objOpt);
                }
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{"account-provider", "accountProvider", Constants.EVENTS_BANK_NAME, "name"});
                if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                    Iterator it2 = listListOf.iterator();
                    while (it2.hasNext()) {
                        String strOptString = jSONObject.optString((String) it2.next());
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        if (StringsKt.trim((CharSequence) strOptString).toString().length() > 0) {
                            z10 = true;
                            break;
                        }
                    }
                }
                objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(z10));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = bool;
            }
            return ((Boolean) objM429constructorimpl).booleanValue();
        }

        /* JADX WARN: Code duplicated, block: B:20:0x003e  */
        public final String eszJ2B0a(String str) {
            Object objM429constructorimpl;
            String string;
            if (str == null || StringsKt.isBlank(str)) {
                return null;
            }
            String string2 = StringsKt.trim((CharSequence) str).toString();
            try {
                Result.Companion companion = Result.INSTANCE;
                Object objOpt = new JSONObject(string2).opt("data");
                if (objOpt instanceof JSONObject) {
                    string = ((JSONObject) objOpt).toString();
                } else if (objOpt instanceof String) {
                    String str2 = (String) (StringsKt.isBlank((String) objOpt) ? null : objOpt);
                    string = str2;
                    if (str2 == null) {
                        string = string2;
                    }
                } else {
                    string = string2;
                }
                objM429constructorimpl = Result.m429constructorimpl(string);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Object obj = string2;
            if (!Result.m435isFailureimpl(objM429constructorimpl)) {
                obj = objM429constructorimpl;
            }
            return (String) obj;
        }

        public MY3jR() {
        }
    }

    public static final boolean ivfTYNl(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public static final boolean osx7Pl0E(XbU7b xbU7b, com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        xbU7b.eLbhX59K(event.eszJ2B0a());
        return true;
    }

    public final void dUI84() {
        IDClkQ0 iDClkQ0 = this.vo5p9AUA;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.vo5p9AUA = null;
        this.njNibPNp = null;
    }

    public final void eLbhX59K(Object obj) {
        p493q3.MY3jR mY3jR;
        Object objM429constructorimpl;
        WeakReference weakReference = this.njNibPNp;
        if (weakReference == null || (mY3jR = (p493q3.MY3jR) weakReference.get()) == null) {
            return;
        }
        if (obj instanceof H5ToDiscoveryModel) {
            H5ToDiscoveryModel h5ToDiscoveryModel = (H5ToDiscoveryModel) obj;
            String type = h5ToDiscoveryModel.getType();
            if (type == null) {
                type = "";
            }
            String data = h5ToDiscoveryModel.getData();
            String str = data != null ? data : "";
            if (!Intrinsics.areEqual(type, "h5_bank_selection_return") || StringsKt.isBlank(str)) {
                return;
            }
            mY3jR.gbFHS2(str);
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(new JSONObject(new Gson().toJson(obj)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) objM429constructorimpl;
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("data");
        if (Intrinsics.areEqual(strOptString, "h5_bank_selection_return")) {
            Intrinsics.checkNotNull(strOptString2);
            if (!StringsKt.isBlank(strOptString2)) {
                mY3jR.gbFHS2(strOptString2);
                return;
            }
        }
        Intrinsics.checkNotNull(strOptString2);
        String string = StringsKt.isBlank(strOptString2) ? null : strOptString2;
        if (string == null) {
            string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        MY3jR mY3jR2 = gmzPK;
        String strEszJ2B0a = mY3jR2.eszJ2B0a(string);
        if (strEszJ2B0a != null && mY3jR2.aXYSYCVY(strEszJ2B0a)) {
            mY3jR.gbFHS2(strEszJ2B0a);
        }
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return "PAYTM_DISCOVERY_EBD_BANK_SELECTION";
    }

    public final void zDWsfFRp(p493q3.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = new WeakReference(listener);
        IDClkQ0 iDClkQ0 = this.vo5p9AUA;
        if (iDClkQ0 == null || !iDClkQ0.isActive()) {
            this.vo5p9AUA = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.rJCQt16(this, CollectionsKt.listOf((Object[]) new EventType[]{EventType.EVENT_PHOENIX, EventType.H5_TO_DISCOVERY}), new Function1() { // from class: net.one97.paytm.pd.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(XbU7b.ivfTYNl((com.paytm.eventflux.sdk.MY3jR) obj));
                }
            }, new Function1() { // from class: net.one97.paytm.pd.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(XbU7b.osx7Pl0E(this.njNibPNp, (com.paytm.eventflux.sdk.MY3jR) obj));
                }
            });
        }
    }
}
