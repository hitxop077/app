package Z9;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LksRT6 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;
    public final /* synthetic */ List yDLVZ;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LksRT6(Context context, Rule rule, List list, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
        this.zhrt = rule;
        this.yDLVZ = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LksRT6(this.ihueSqAL, this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LksRT6) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            JSONObject jSONObjectHFmLjv = ANa7XE.hFmLjv(this.ihueSqAL);
            JSONArray jSONArrayOptJSONArray = jSONObjectHFmLjv.optJSONArray("assetList");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectHFmLjv.optJSONObject("detected");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            jSONObjectOptJSONObject.toString();
            logUtil.getClass();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : sequenceAsSequence) {
                linkedHashMap.put(obj2, jSONObjectOptJSONObject.getString((String) obj2));
            }
            int i10 = 0;
            IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it2 = intRangeUntil.iterator();
            while (it2.hasNext()) {
                arrayList.add(jSONArrayOptJSONArray.optString(((IntIterator) it2).nextInt()));
            }
            List<String> list = this.yDLVZ;
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i10 < size) {
                Object obj3 = arrayList.get(i10);
                i10++;
                String str = (String) obj3;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (String str2 : list) {
                        Intrinsics.checkNotNull(str);
                        if (StringsKt.contains((CharSequence) str, (CharSequence) str2, true)) {
                            arrayList2.add(obj3);
                            break;
                        }
                    }
                }
            }
            LogUtil logUtil2 = LogUtil.INSTANCE;
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            arrayList2.toString();
            logUtil2.getClass();
            if (!arrayList2.isEmpty() && !linkedHashMap.isEmpty()) {
                Rule rule = this.zhrt;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                String resultInfo = arrayList2 + "|" + linkedHashMap + "|" + ANa7XE.asrpyB(NVYHbAY.yDLVZ());
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo, null), 2, null);
            } else if (!arrayList2.isEmpty()) {
                Rule rule2 = this.zhrt;
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                String resultInfo2 = "V" + arrayList2 + "|" + ANa7XE.asrpyB(NVYHbAY.yDLVZ());
                Intrinsics.checkNotNullParameter(rule2, "rule");
                Intrinsics.checkNotNullParameter(resultInfo2, "resultInfo");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule2, resultInfo2, null), 2, null);
            } else if (!linkedHashMap.isEmpty()) {
                Rule rule3 = this.zhrt;
                NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                String resultInfo3 = p497q7.SFMiYa.DEBIT_BANK + linkedHashMap + "|" + ANa7XE.asrpyB(NVYHbAY.yDLVZ());
                Intrinsics.checkNotNullParameter(rule3, "rule");
                Intrinsics.checkNotNullParameter(resultInfo3, "resultInfo");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule3, resultInfo3, null), 2, null);
            }
            return Unit.INSTANCE;
        } catch (Exception e10) {
            ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
            return Boxing.boxInt(Log.e("ScanCore", "failed: " + e10.getMessage()));
        }
    }
}
