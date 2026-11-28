package Bn;

import An.UpiSmsActionItem;
import An.UpiSmsConfig;
import android.content.Context;
import android.net.Uri;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import p482pn.Payload;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final p086cn.LNd998w aXYSYCVY = new p086cn.LNd998w("", "");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ SFMiYa vo5p9AUA;

        public AAnYcst(String str, SFMiYa sFMiYa) {
            this.njNibPNp = str;
            this.vo5p9AUA = sFMiYa;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkCustomError.ErrorType errorType = networkCustomError != null ? networkCustomError.getErrorType() : null;
            if (networkCustomError != null) {
                networkCustomError.getMessage();
            }
            Objects.toString(errorType);
            this.vo5p9AUA.resumeWith(Result.m429constructorimpl(null));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            String path;
            if (iJRPaytmDataModel instanceof UpiSmsConfig) {
                UpiSmsConfig upiSmsConfig = (UpiSmsConfig) iJRPaytmDataModel;
                byte[] data = upiSmsConfig.getNetworkResponse().data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                new String(data, charsetForName);
                try {
                    path = Uri.parse(this.njNibPNp).getPath();
                } catch (Exception unused) {
                    path = null;
                }
                String source = upiSmsConfig.getSource();
                if (source == null || source.length() == 0) {
                    upiSmsConfig.setSource(path);
                }
                this.vo5p9AUA.resumeWith(Result.m429constructorimpl(iJRPaytmDataModel));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[An.AAnYcst.values().length];
            try {
                iArr[An.AAnYcst.HEADER_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[An.AAnYcst.HEADER_AND_BODY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((Number) ((Pair) obj2).component2()).intValue()), Integer.valueOf(((Number) ((Pair) obj).component2()).intValue()));
        }
    }

    public static final HashMap bsO5Vo(Function2 function2, Object obj, Object obj2) {
        return (HashMap) function2.invoke(obj, obj2);
    }

    public static final boolean dUI84(String str, String str2) {
        return eszJ2B0a.qLLw0g(str, str2);
    }

    public static final HashMap n84TFkA9(int i10, String str, HashMap value) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(value, "value");
        XbU7b xbU7b = eszJ2B0a;
        List list = MapsKt.toList(value);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) ((Pair) obj).component2()).intValue() > 0) {
                arrayList.add(obj);
            }
        }
        return xbU7b.c1pvtY(CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new RFQ3AA8()), i10));
    }

    public static final boolean rjljd6i(String str, String str2) {
        return eszJ2B0a.qLLw0g(str, str2);
    }

    public final LinkedHashMap c1pvtY(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final void eImdmIyv(String ifscCode, String str, HashMap resultMap) throws Exception {
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        HashMap map = (HashMap) resultMap.get(str);
        if (map == null) {
            throw new Exception("Action Label not found");
        }
        Integer num = (Integer) map.get(ifscCode);
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        Objects.toString(map.get(ifscCode));
        map.put(ifscCode, Integer.valueOf(iIntValue + 1));
    }

    public final void ivfTYNl() {
        p086cn.LNd998w lNd998w = aXYSYCVY;
        lNd998w.eTQUrp(1);
        lNd998w.eszJ2B0a();
    }

    public final HashMap jAM6dcNA(List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UpiSmsActionItem upiSmsActionItem = (UpiSmsActionItem) obj;
            String actionLabel = upiSmsActionItem.getActionLabel();
            if (actionLabel == null || actionLabel.length() == 0) {
                upiSmsActionItem.setActionLabel("label" + i11);
            }
            HashMap map2 = new HashMap();
            HashMap<String, String> ifscMap = upiSmsActionItem.getIfscMap();
            if (ifscMap != null) {
                Iterator<Map.Entry<String, String>> it2 = ifscMap.entrySet().iterator();
                while (it2.hasNext()) {
                    String upperCase = it2.next().getValue().toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    map2.put(upperCase, 0);
                }
            }
            String actionLabel2 = upiSmsActionItem.getActionLabel();
            if (actionLabel2 != null) {
                map.put(actionLabel2, map2);
            }
            i10 = i11;
        }
        return map;
    }

    public final boolean mTWLV(String senderId, UpiSmsActionItem actionItem, boolean z10, String str, HashMap resultMap) throws Exception {
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        Intrinsics.checkNotNullParameter(actionItem, "actionItem");
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        String strYxejkub = yxejkub(senderId, actionItem);
        if (strYxejkub == null || strYxejkub.length() == 0) {
            return false;
        }
        if (z10 && (str == null || str.length() == 0 || !zPJpxWz(str, actionItem.getBodyPosRegex(), actionItem.getBodyNegRegex()))) {
            return false;
        }
        eImdmIyv(strYxejkub, actionItem.getActionLabel(), resultMap);
        return true;
    }

    public final boolean oZ7qYn(final String str, final String str2) {
        if (str == null || str.length() == 0) {
            return true;
        }
        Pair pairRtsRj = rtsRj(new Function0() { // from class: Bn.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(XbU7b.rjljd6i(str2, str));
            }
        });
        boolean zBooleanValue = ((Boolean) pairRtsRj.component1()).booleanValue();
        long jLongValue = ((Number) pairRtsRj.component2()).longValue();
        p086cn.LNd998w lNd998w = aXYSYCVY;
        lNd998w.mK94T(lNd998w.mTWLV().copy(Long.valueOf(((Number) lNd998w.mTWLV().getFirst()).longValue() + jLongValue), Long.valueOf(((Number) lNd998w.mTWLV().getSecond()).longValue() + 1)));
        return zBooleanValue;
    }

    public final boolean osx7Pl0E(final String str, final String str2) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Pair pairRtsRj = rtsRj(new Function0() { // from class: Bn.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(XbU7b.dUI84(str2, str));
            }
        });
        boolean zBooleanValue = ((Boolean) pairRtsRj.component1()).booleanValue();
        long jLongValue = ((Number) pairRtsRj.component2()).longValue();
        p086cn.LNd998w lNd998w = aXYSYCVY;
        lNd998w.eImdmIyv(lNd998w.yxejkub().copy(Long.valueOf(((Number) lNd998w.yxejkub().getFirst()).longValue() + jLongValue), Long.valueOf(((Number) lNd998w.yxejkub().getSecond()).longValue() + 1)));
        return zBooleanValue;
    }

    public final List oyaOvpOs(UpiSmsConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        List<UpiSmsActionItem> actionList = config.getActionList();
        if (actionList == null) {
            return CollectionsKt.emptyList();
        }
        List<UpiSmsActionItem> list = actionList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (UpiSmsActionItem upiSmsActionItem : list) {
            HashMap<String, String> map = new HashMap<>();
            HashMap<String, String> ifscMap = upiSmsActionItem.getIfscMap();
            if (ifscMap != null) {
                for (Map.Entry<String, String> entry : ifscMap.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    String upperCase = key.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    map.put(upperCase, value);
                }
            }
            upiSmsActionItem.setIfscMap(map);
            arrayList.add(upiSmsActionItem);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003c  */
    public final boolean q1ORKN(Payload sms, List actionItemList, HashMap resultMap) throws Exception {
        An.AAnYcst aAnYcstEszJ2B0a;
        HashMap map;
        boolean zMTWLV;
        Intrinsics.checkNotNullParameter(sms, "sms");
        Intrinsics.checkNotNullParameter(actionItemList, "actionItemList");
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        Iterator it2 = actionItemList.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            UpiSmsActionItem upiSmsActionItem = (UpiSmsActionItem) it2.next();
            String actionType = upiSmsActionItem.getActionType();
            if (actionType != null) {
                An.AAnYcst.MY3jR mY3jR = An.AAnYcst.Companion;
                String lowerCase = actionType.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(lowerCase);
                if (aAnYcstEszJ2B0a == null) {
                    aAnYcstEszJ2B0a = An.AAnYcst.HEADER_ONLY;
                }
            } else {
                aAnYcstEszJ2B0a = An.AAnYcst.HEADER_ONLY;
            }
            int i10 = MY3jR.eszJ2B0a[aAnYcstEszJ2B0a.ordinal()];
            if (i10 == 1) {
                map = resultMap;
                upiSmsActionItem.getActionLabel();
                sms.getSmsSenderID();
                sms.getSmsBody();
                zMTWLV = eszJ2B0a.mTWLV(sms.getSmsSenderID(), upiSmsActionItem, false, null, map);
                if (zMTWLV) {
                    upiSmsActionItem.getActionLabel();
                    sms.getSmsSenderID();
                    sms.getSmsBody();
                } else {
                    upiSmsActionItem.getActionLabel();
                }
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                upiSmsActionItem.getActionLabel();
                sms.getSmsSenderID();
                sms.getSmsBody();
                map = resultMap;
                zMTWLV = eszJ2B0a.mTWLV(sms.getSmsSenderID(), upiSmsActionItem, true, sms.getSmsBody(), map);
                if (zMTWLV) {
                    upiSmsActionItem.getActionLabel();
                    sms.getSmsSenderID();
                    sms.getSmsBody();
                } else {
                    upiSmsActionItem.getActionLabel();
                }
            }
            z10 = zMTWLV;
            resultMap = map;
        }
        return z10;
    }

    public final boolean qLLw0g(String str, String str2) {
        if (str2 == null) {
            return true;
        }
        return p512qn.AAnYcst.eszJ2B0a.eszJ2B0a(str, str2, false);
    }

    public final Pair rJCQt16(List list) {
        Set<String> setKeySet;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return new Pair(null, 0);
        }
        Set mutableSet = CollectionsKt.toMutableSet(CollectionsKt.emptyList());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            HashMap<String, String> ifscMap = ((UpiSmsActionItem) it2.next()).getIfscMap();
            if (ifscMap != null && (setKeySet = ifscMap.keySet()) != null) {
                Set<String> set = setKeySet;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
                Iterator<T> it3 = set.iterator();
                while (it3.hasNext()) {
                    arrayList.add((String) it3.next());
                }
                mutableSet.addAll(arrayList);
            }
        }
        return mutableSet.isEmpty() ? new Pair(null, 0) : new Pair(CollectionsKt.joinToString$default(mutableSet, "|", null, null, 0, null, null, 62, null), Integer.valueOf(mutableSet.size()));
    }

    public final Pair rtsRj(Function0 function0) {
        long jNanoTime = System.nanoTime();
        Boolean bool = (Boolean) function0.invoke();
        bool.booleanValue();
        return new Pair(bool, Long.valueOf(System.nanoTime() - jNanoTime));
    }

    public final void sMxPLer(HashMap resultMap, final int i10) {
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        final Function2 function2 = new Function2() { // from class: Bn.LNd998w
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return XbU7b.n84TFkA9(i10, (String) obj, (HashMap) obj2);
            }
        };
        resultMap.replaceAll(new BiFunction() { // from class: Bn.N1vNRFSd
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return XbU7b.bsO5Vo(function2, obj, obj2);
            }
        });
    }

    public final Object uTIfLNK0(Context context, String str, Continuation continuation) {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        CJRCommonNetworkCall cJRCommonNetworkCallOsx7Pl0E = net.one97.paytm.smssdk.MY3jR.osx7Pl0E(net.one97.paytm.smssdk.MY3jR.eszJ2B0a, context, new AAnYcst(str, vI3TfJlk), str, null, new UpiSmsConfig(null, null, null, 7, null), "upi_sms_config", 8, null);
        if (cJRCommonNetworkCallOsx7Pl0E != null) {
            cJRCommonNetworkCallOsx7Pl0E.performNetworkRequest();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final p086cn.LNd998w uYRSwDm() {
        return aXYSYCVY;
    }

    public final String yxejkub(String senderId, UpiSmsActionItem actionItem) {
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        Intrinsics.checkNotNullParameter(actionItem, "actionItem");
        List listSplit$default = StringsKt.split$default((CharSequence) senderId, new String[]{Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER}, false, 0, 6, (Object) null);
        String upperCase = ((String) (listSplit$default.size() > 2 ? listSplit$default.get(1) : CollectionsKt.last(listSplit$default))).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        HashMap<String, String> ifscMap = actionItem.getIfscMap();
        if (ifscMap != null) {
            return ifscMap.get(upperCase);
        }
        return null;
    }

    public final boolean zPJpxWz(String str, String str2, String str3) {
        return oZ7qYn(str2, str) && !osx7Pl0E(str3, str);
    }
}
