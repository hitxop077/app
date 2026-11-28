package Gb;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import org.json.JSONObject;
import p021ai.protectt.app.security.common.helper.LogUtil;
import tf9n8a5.BcXKTU;
import tf9n8a5.O4Wup9pT;
import tf9n8a5.PxxW8Q1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH extends SuspendLambda implements Function2 {
    public long ihueSqAL;
    public final /* synthetic */ RFQ3AA8 jy5Wq;
    public /* synthetic */ Object yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(RFQ3AA8 rfq3aa8, Continuation continuation) {
        super(2, continuation);
        this.jy5Wq = rfq3aa8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        JQAVH jqavh = new JQAVH(this.jy5Wq, continuation);
        jqavh.yDLVZ = obj;
        return jqavh;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        JQAVH jqavh = new JQAVH(this.jy5Wq, (Continuation) obj2);
        jqavh.yDLVZ = (QLaNltKD) obj;
        return jqavh.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x015f A[Catch: Exception -> 0x01b5, TryCatch #1 {Exception -> 0x01b5, blocks: (B:69:0x014f, B:71:0x015f, B:72:0x0191, B:74:0x0197, B:78:0x01c0, B:79:0x01cd, B:81:0x01d3, B:82:0x01e9, B:77:0x01b7), top: B:89:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0197 A[Catch: Exception -> 0x01b5, LOOP:0: B:72:0x0191->B:74:0x0197, LOOP_END, TryCatch #1 {Exception -> 0x01b5, blocks: (B:69:0x014f, B:71:0x015f, B:72:0x0191, B:74:0x0197, B:78:0x01c0, B:79:0x01cd, B:81:0x01d3, B:82:0x01e9, B:77:0x01b7), top: B:89:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01b7 A[Catch: Exception -> 0x01b5, TryCatch #1 {Exception -> 0x01b5, blocks: (B:69:0x014f, B:71:0x015f, B:72:0x0191, B:74:0x0197, B:78:0x01c0, B:79:0x01cd, B:81:0x01d3, B:82:0x01e9, B:77:0x01b7), top: B:89:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01d3 A[Catch: Exception -> 0x01b5, LOOP:1: B:79:0x01cd->B:81:0x01d3, LOOP_END, TryCatch #1 {Exception -> 0x01b5, blocks: (B:69:0x014f, B:71:0x015f, B:72:0x0191, B:74:0x0197, B:78:0x01c0, B:79:0x01cd, B:81:0x01d3, B:82:0x01e9, B:77:0x01b7), top: B:89:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:96:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0069 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        List list;
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        Boolean boolBoxBoolean;
        boolean z10;
        RkdvoZ rkdvoZ;
        Map linkedHashMap;
        JSONObject jSONObject;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zhrt;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.yDLVZ;
            jCurrentTimeMillis = System.currentTimeMillis();
            int iEszJ2B0a = RFQ3AA8.eszJ2B0a(this.jy5Wq);
            O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
            Context context = this.jy5Wq.ivfTYNl;
            this.yDLVZ = qLaNltKD;
            this.ihueSqAL = jCurrentTimeMillis;
            this.zhrt = 1;
            obj = o4Wup9pT.eszJ2B0a(context, iEszJ2B0a, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i10 == 1) {
            jCurrentTimeMillis = this.ihueSqAL;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.yDLVZ;
            ResultKt.throwOnFailure(obj);
        }
        List list2 = (List) obj;
        System.currentTimeMillis();
        LogUtil logUtil = LogUtil.INSTANCE;
        list2.size();
        list.size();
        logUtil.getClass();
        rkdvoZ = this.jy5Wq.osx7Pl0E;
        rkdvoZ.getClass();
        try {
            if (((ConcurrentHashMap) rkdvoZ.aXYSYCVY.getValue()).size() > 300) {
                Set setEntrySet = ((ConcurrentHashMap) rkdvoZ.aXYSYCVY.getValue()).entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                List<Map.Entry> listTakeLast = CollectionsKt.takeLast(CollectionsKt.toList(setEntrySet), 300);
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listTakeLast, 10)), 16));
                for (Map.Entry entry : listTakeLast) {
                    Pair pair = TuplesKt.to(entry.getKey(), entry.getValue());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
            } else {
                linkedHashMap = (ConcurrentHashMap) rkdvoZ.aXYSYCVY.getValue();
            }
            jSONObject = new JSONObject();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                jSONObject.put((String) entry2.getKey(), (String) entry2.getValue());
            }
            vu.U080F u080f = rkdvoZ.eszJ2B0a;
            String json = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(json, "toString(...)");
            u080f.getClass();
            Intrinsics.checkNotNullParameter(json, "json");
            vu.U080F.uTIfLNK0(json, "app_protectt_i4c_hash_cache");
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ApkHashCache", "Failed to persist hash cache", e10);
        }
        Object obj2 = PxxW8Q1.eszJ2B0a;
        PxxW8Q1.ivfTYNl(this.jy5Wq.ivfTYNl);
        return list2;
        List list3 = (List) obj;
        if (list3.isEmpty()) {
            LogUtil.INSTANCE.getClass();
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list3) {
            PackageInfo packageInfo = (PackageInfo) obj3;
            try {
                Result.Companion companion = Result.INSTANCE;
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                GMtmhHQ gMtmhHQ = RFQ3AA8.dUI84;
                if (applicationInfo != null) {
                    int i11 = applicationInfo.flags;
                    boolean z11 = (i11 & 1) != 0;
                    boolean z12 = (i11 & 128) != 0;
                    if (!z11 && !z12) {
                        z10 = true;
                    }
                    objM429constructorimpl2 = Result.m429constructorimpl(Boxing.boxBoolean(z10));
                    boolBoxBoolean = Boxing.boxBoolean(false);
                    if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                        objM429constructorimpl2 = boolBoxBoolean;
                    }
                    if (((Boolean) objM429constructorimpl2).booleanValue()) {
                        arrayList.add(obj3);
                    }
                }
                z10 = false;
                objM429constructorimpl2 = Result.m429constructorimpl(Boxing.boxBoolean(z10));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            boolBoxBoolean = Boxing.boxBoolean(false);
            if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                objM429constructorimpl2 = boolBoxBoolean;
            }
            if (((Boolean) objM429constructorimpl2).booleanValue()) {
                arrayList.add(obj3);
            }
        }
        LogUtil logUtil2 = LogUtil.INSTANCE;
        Objects.toString(this.jy5Wq.aXYSYCVY);
        logUtil2.getClass();
        if (!this.jy5Wq.aXYSYCVY.isEmpty()) {
            RFQ3AA8 rfq3aa8 = this.jy5Wq;
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj4 = arrayList.get(i12);
                i12++;
                PackageInfo packageInfo2 = (PackageInfo) obj4;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(BcXKTU.eszJ2B0a(packageInfo2));
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = null;
                }
                if (!CollectionsKt.contains(rfq3aa8.aXYSYCVY, (String) objM429constructorimpl)) {
                    arrayList2.add(obj4);
                }
            }
            arrayList = arrayList2;
        }
        AliKj1I aliKj1I = new AliKj1I(arrayList, this.jy5Wq, p349lb.Bv3FS.aXYSYCVY(RFQ3AA8.oZ7qYn, 0, 2, null), null);
        this.yDLVZ = arrayList;
        this.ihueSqAL = jCurrentTimeMillis;
        this.zhrt = 2;
        obj = YcaGN.dUI84(aliKj1I, this);
        if (obj != coroutine_suspended) {
            list = arrayList;
            List list4 = (List) obj;
            System.currentTimeMillis();
            LogUtil logUtil3 = LogUtil.INSTANCE;
            list4.size();
            list.size();
            logUtil3.getClass();
            rkdvoZ = this.jy5Wq.osx7Pl0E;
            rkdvoZ.getClass();
            if (((ConcurrentHashMap) rkdvoZ.aXYSYCVY.getValue()).size() > 300) {
                Set setEntrySet2 = ((ConcurrentHashMap) rkdvoZ.aXYSYCVY.getValue()).entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
                List<Map.Entry> listTakeLast2 = CollectionsKt.takeLast(CollectionsKt.toList(setEntrySet2), 300);
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listTakeLast2, 10)), 16));
                while (r1.hasNext()) {
                    Pair pair2 = TuplesKt.to(entry.getKey(), entry.getValue());
                    linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                }
            } else {
                linkedHashMap = (ConcurrentHashMap) rkdvoZ.aXYSYCVY.getValue();
            }
            jSONObject = new JSONObject();
            while (r2.hasNext()) {
                jSONObject.put((String) entry2.getKey(), (String) entry2.getValue());
            }
            vu.U080F u080f2 = rkdvoZ.eszJ2B0a;
            String json2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(json2, "toString(...)");
            u080f2.getClass();
            Intrinsics.checkNotNullParameter(json2, "json");
            vu.U080F.uTIfLNK0(json2, "app_protectt_i4c_hash_cache");
            Object obj5 = PxxW8Q1.eszJ2B0a;
            PxxW8Q1.ivfTYNl(this.jy5Wq.ivfTYNl);
            return list4;
        }
        return coroutine_suspended;
    }
}
