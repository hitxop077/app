package net.one97.paytm.smssdk.consent;

import android.content.Context;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.model.NetworkResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.smssdk.JQAVH;
import p482pn.ConsentStatus;
import p482pn.ConsentStatusResponse;
import p482pn.Preference;
import p482pn.StatusInfo;
import p482pn.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.consent.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFQ3AA8.mTWLV();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.consent.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFQ3AA8.n84TFkA9();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.zPJpxWz(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $consentKeys;
        final /* synthetic */ LNd998w $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(List<String> list, LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$consentKeys = list;
            this.$listener = lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$consentKeys, this.$listener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.smssdk.consent.fetch.MY3jR mY3jRQ1ORKN = RFQ3AA8.eszJ2B0a.q1ORKN();
                List<String> list = this.$consentKeys;
                this.label = 1;
                obj = mY3jRQ1ORKN.eszJ2B0a(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p238hn.MY3jR mY3jR = (p238hn.MY3jR) obj;
            Objects.toString(mY3jR);
            RFQ3AA8.eszJ2B0a.yxejkub(mY3jR, this.$listener);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final net.one97.paytm.smssdk.consent.fetch.AAnYcst mTWLV() {
        return new net.one97.paytm.smssdk.consent.fetch.AAnYcst();
    }

    public static final p330kn.LNd998w n84TFkA9() {
        return new p330kn.LNd998w();
    }

    public static /* synthetic */ void rjljd6i(RFQ3AA8 rfq3aa8, Context context, List list, LNd998w lNd998w, CoroutineContext coroutineContext, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            coroutineContext = Q5YIo.aXYSYCVY();
        }
        rfq3aa8.oZ7qYn(context, list, lNd998w, coroutineContext);
    }

    public final void bsO5Vo(Context context, String consentKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        if (Intrinsics.areEqual(consentKey, "ocl.user.consent.security_center_autoscan_enabled")) {
            return;
        }
        net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
        Set setC1pvtY = c2013MY3jR.eszJ2B0a(context).c1pvtY("sms_consent_set", new HashSet(), false);
        Intrinsics.checkNotNull(setC1pvtY, "null cannot be cast to non-null type java.util.HashSet<kotlin.String>");
        HashSet hashSet = (HashSet) setC1pvtY;
        if (hashSet.contains(consentKey)) {
            return;
        }
        hashSet.add(consentKey);
        c2013MY3jR.eszJ2B0a(context).jdF33N("sms_consent_set", hashSet, false);
    }

    public final HashMap dUI84(Context context, List consentKeys) {
        boolean zQLLw0g;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        HashMap map = new HashMap();
        net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
        if (c2013MY3jR.eszJ2B0a(context).dUI84("sms_consent_set", false)) {
            Set setC1pvtY = c2013MY3jR.eszJ2B0a(context).c1pvtY("sms_consent_set", new HashSet(), false);
            Intrinsics.checkNotNull(setC1pvtY, "null cannot be cast to non-null type java.util.HashSet<kotlin.String>");
            Iterator it2 = ((HashSet) setC1pvtY).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str = (String) next;
                if (!StringsKt.equals("ocl.permission.universal.whatsapp_consent", str, true) && consentKeys.contains(str) && (zQLLw0g = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(context).qLLw0g(str, false, false))) {
                    map.put(str, Boolean.valueOf(zQLLw0g));
                }
            }
        }
        return map;
    }

    public final boolean eLbhX59K(String consentKey) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        return net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(JQAVH.eszJ2B0a.oyaOvpOs().getContext()).qLLw0g(consentKey, false, false);
    }

    public final Map ivfTYNl(Context context, List consentKeys) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = consentKeys.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
            if (c2013MY3jR.eszJ2B0a(context).dUI84(str, false)) {
                linkedHashMap.put(str, Boolean.valueOf(c2013MY3jR.eszJ2B0a(context).qLLw0g(str, false, false)));
            } else {
                linkedHashMap.put(str, Boolean.FALSE);
            }
        }
        return linkedHashMap;
    }

    public final void jAM6dcNA(Context context, boolean z10, Map consentMap, N1vNRFSd listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentMap, "consentMap");
        Intrinsics.checkNotNullParameter(listener, "listener");
        uTIfLNK0().aXYSYCVY(z10, consentMap, listener);
    }

    public final void oZ7qYn(Context context, List consentKeys, LNd998w listener, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Objects.toString(consentKeys);
        Map mapZDWsfFRp = zDWsfFRp(context, consentKeys);
        if (mapZDWsfFRp == null) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(coroutineContext), null, null, new MY3jR(consentKeys, listener, null), 3, null);
        } else {
            mapZDWsfFRp.toString();
            listener.eszJ2B0a(mapZDWsfFRp, 0, null, null, null);
        }
    }

    public final boolean osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JQAVH jqavh = JQAVH.eszJ2B0a;
        if (!jqavh.q1ORKN().isEmpty()) {
            List listQ1ORKN = jqavh.q1ORKN();
            if ((listQ1ORKN instanceof Collection) && listQ1ORKN.isEmpty()) {
                return true;
            }
            Iterator it2 = listQ1ORKN.iterator();
            while (it2.hasNext()) {
                if (!net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(context).qLLw0g((String) it2.next(), false, false)) {
                }
            }
            return true;
        }
        return false;
    }

    public final void oyaOvpOs(String consentKey, boolean z10) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(JQAVH.eszJ2B0a.mTWLV().getContext()).eImdmIyv(consentKey, z10, false);
    }

    public final net.one97.paytm.smssdk.consent.fetch.MY3jR q1ORKN() {
        return (net.one97.paytm.smssdk.consent.fetch.MY3jR) aXYSYCVY.getValue();
    }

    public final List qLLw0g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
        if (c2013MY3jR.eszJ2B0a(context).dUI84("sms_consent_set", false)) {
            Set setC1pvtY = c2013MY3jR.eszJ2B0a(context).c1pvtY("sms_consent_set", new HashSet(), false);
            Intrinsics.checkNotNull(setC1pvtY, "null cannot be cast to non-null type java.util.HashSet<kotlin.String>");
            Iterator it2 = ((HashSet) setC1pvtY).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str = (String) next;
                if (!StringsKt.equals(ContactsConstant.CONTACTS_CONSENT_KEY, str, true)) {
                    arrayList.add(new Preference("permission", str, "sms consent"));
                }
            }
        }
        return arrayList;
    }

    public final void rJCQt16(Context context, String consentKey, boolean z10, LNd998w listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        Intrinsics.checkNotNullParameter(listener, "listener");
        uTIfLNK0().eszJ2B0a(true, consentKey, z10, listener);
    }

    public final void rtsRj(Context context, boolean z10, String consentKey, boolean z11, LNd998w listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        Intrinsics.checkNotNullParameter(listener, "listener");
        uTIfLNK0().eszJ2B0a(z10, consentKey, z11, listener);
    }

    public final p330kn.MY3jR uTIfLNK0() {
        return (p330kn.MY3jR) eLbhX59K.getValue();
    }

    public final boolean uYRSwDm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
        if (c2013MY3jR.eszJ2B0a(context).dUI84("sms_consent_set", false)) {
            Set setC1pvtY = c2013MY3jR.eszJ2B0a(context).c1pvtY("sms_consent_set", new HashSet(), false);
            Intrinsics.checkNotNull(setC1pvtY, "null cannot be cast to non-null type java.util.HashSet<kotlin.String>");
            Iterator it2 = ((HashSet) setC1pvtY).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str = (String) next;
                if (!StringsKt.equals(ContactsConstant.CONTACTS_CONSENT_KEY, str, true) && !StringsKt.equals("ocl.permission.universal.whatsapp_consent", str, true) && net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(context).dUI84(str, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void yxejkub(p238hn.MY3jR mY3jR, LNd998w listener) {
        LinkedHashMap linkedHashMap;
        StatusInfo statusInfo;
        StatusInfo statusInfo2;
        StatusInfo statusInfo3;
        ConsentStatusResponse response;
        List<XbU7b> preferences;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (mY3jR != null) {
            if (mY3jR.getStatusCode() == 200) {
                ConsentStatus consentStatus = mY3jR.getConsentStatus();
                String statusMessage = null;
                if (consentStatus == null || (response = consentStatus.getResponse()) == null || (preferences = response.getPreferences()) == null) {
                    linkedHashMap = null;
                } else {
                    List<XbU7b> list = preferences;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                    for (XbU7b xbU7b : list) {
                        Pair pair = TuplesKt.to(xbU7b.getKey(), Boolean.valueOf(xbU7b.getValue()));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                }
                NetworkResponse networkResponse = mY3jR.getNetworkResponse();
                int i10 = networkResponse != null ? networkResponse.statusCode : 200;
                ConsentStatus consentStatus2 = mY3jR.getConsentStatus();
                String status = (consentStatus2 == null || (statusInfo3 = consentStatus2.getStatusInfo()) == null) ? null : statusInfo3.getStatus();
                ConsentStatus consentStatus3 = mY3jR.getConsentStatus();
                String statusCode = (consentStatus3 == null || (statusInfo2 = consentStatus3.getStatusInfo()) == null) ? null : statusInfo2.getStatusCode();
                ConsentStatus consentStatus4 = mY3jR.getConsentStatus();
                if (consentStatus4 != null && (statusInfo = consentStatus4.getStatusInfo()) != null) {
                    statusMessage = statusInfo.getStatusMessage();
                }
                listener.eszJ2B0a(linkedHashMap, i10, status, statusCode, statusMessage);
                return;
            }
        }
        listener.eszJ2B0a(null, mY3jR != null ? mY3jR.getStatusCode() : 0, null, null, null);
    }

    public final Map zDWsfFRp(Context context, List consentKeys) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        HashMap map = new HashMap();
        Iterator it2 = consentKeys.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
            if (!c2013MY3jR.eszJ2B0a(context).dUI84(str, false)) {
                return null;
            }
            map.put(str, Boolean.valueOf(c2013MY3jR.eszJ2B0a(context).qLLw0g(str, false, false)));
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zPJpxWz(Context context, List list, Continuation continuation) {
        AAnYcst aAnYcst;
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
        Object objEszJ2B0a = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            Objects.toString(list);
            net.one97.paytm.smssdk.consent.fetch.MY3jR mY3jRQ1ORKN = q1ORKN();
            aAnYcst.label = 1;
            objEszJ2B0a = mY3jRQ1ORKN.eszJ2B0a(list, aAnYcst);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        p238hn.MY3jR mY3jR = (p238hn.MY3jR) objEszJ2B0a;
        if (mY3jR != null) {
            return Boxing.boxInt(mY3jR.getStatusCode());
        }
        return null;
    }
}
