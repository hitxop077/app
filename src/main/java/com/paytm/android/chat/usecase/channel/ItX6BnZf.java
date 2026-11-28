package com.paytm.android.chat.usecase.channel;

import com.paytm.android.chat.bean.DBPinnedChannelData;
import com.paytm.android.chat.bean.PinnedChannelData;
import com.paytm.android.chat.bean.jsonbean.PinnedChannelRequest;
import com.paytm.android.chat.bean.jsonbean.PinnedChat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.model.RefreshSuggestionModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf implements Gyx10a {
    public final com.paytm.android.chat.data.MY3jR aXYSYCVY;
    public final com.paytm.android.chat.AAnYcst eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public final Set ivfTYNl;
    public final com.paytm.android.chat.usecase.messaging.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ItX6BnZf.this.bsO5Vo(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ItX6BnZf.this.fk0tr(false, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ItX6BnZf.this.n84TFkA9(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ItX6BnZf.this.eLbhX59K(null, null, null, null, null, this);
        }
    }

    public ItX6BnZf(com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.AAnYcst communicator, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = configStore;
        this.eLbhX59K = communicator;
        this.zDWsfFRp = daakRolloutUseCase;
        this.ivfTYNl = new LinkedHashSet();
    }

    public static final boolean c1pvtY(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean ceTXybVl(PinnedChannelData pinnedChannelData, V2.VVpVRy.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(pinnedChannelData.getChannelUrl(), it2.getChannelUrl());
    }

    public static final boolean d3penA(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean eImdmIyv(String str, V2.VVpVRy.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.getChannelUrl(), str);
    }

    public static final boolean eTQUrp(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean egsKh(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean jdF33N(PinnedChannelData pinnedChannelData, PinnedChannelData it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(pinnedChannelData.getChannelUrl(), it2.getChannelUrl());
    }

    public static final boolean mK94T(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean nyeBEo(PinnedChannelData pinnedChannelData, V2.VVpVRy.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(pinnedChannelData.getChannelUrl(), it2.getChannelUrl());
    }

    public static final boolean sMxPLer(p672w2.U080F u080f, p672w2.U080F it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(u080f.myMyVU(), it2.myMyVU());
    }

    public static final boolean wtGiK9b(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean z3luKc(PinnedChannelData pinnedChannelData, PinnedChannelData it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(pinnedChannelData.getChannelUrl(), it2.getChannelUrl());
    }

    @Override // com.paytm.android.chat.usecase.channel.Gyx10a
    public Set aXYSYCVY() {
        return this.ivfTYNl;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0101  */
    /* JADX WARN: Code duplicated, block: B:47:0x010d  */
    /* JADX WARN: Code duplicated, block: B:48:0x011b  */
    /* JADX WARN: Code duplicated, block: B:53:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object bsO5Vo(com.paytm.android.chat.usecase.messaging.MY3jR mY3jR, Continuation continuation) {
        AAnYcst aAnYcst;
        Set<p672w2.U080F> mutableSet;
        Set set;
        ArrayList arrayList;
        Long lD3penA;
        PinnedChannelData pinnedChannelData;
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
        Object objJdF33N = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objJdF33N);
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
            aAnYcst.L$0 = mY3jR;
            aAnYcst.label = 1;
            objJdF33N = rfq3aa8.jdF33N(aAnYcst);
            if (objJdF33N != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            mY3jR = (com.paytm.android.chat.usecase.messaging.MY3jR) aAnYcst.L$0;
            ResultKt.throwOnFailure(objJdF33N);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            set = (Set) aAnYcst.L$0;
            ResultKt.throwOnFailure(objJdF33N);
        }
        mutableSet = set;
        arrayList = new ArrayList();
        for (p672w2.U080F u080f : mutableSet) {
            lD3penA = u080f.d3penA();
            if (lD3penA != null) {
                pinnedChannelData = new PinnedChannelData(u080f.myMyVU(), lD3penA.longValue());
            } else {
                pinnedChannelData = null;
            }
            if (pinnedChannelData != null) {
                arrayList.add(pinnedChannelData);
            }
        }
        return CollectionsKt.toMutableSet(arrayList);
        mutableSet = CollectionsKt.toMutableSet((Iterable) objJdF33N);
        ArrayList<p672w2.U080F> arrayList2 = new ArrayList();
        for (Object obj : mutableSet) {
            if (CollectionsKt.contains(this.aXYSYCVY.pXVfQS(), ((p672w2.U080F) obj).fIz14cTt())) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty() && mY3jR.eLbhX59K()) {
            for (final p672w2.U080F u080f2 : arrayList2) {
                final Function1 function1 = new Function1() { // from class: com.paytm.android.chat.usecase.channel.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(ItX6BnZf.sMxPLer(u080f2, (p672w2.U080F) obj2));
                    }
                };
                mutableSet.removeIf(new Predicate() { // from class: com.paytm.android.chat.usecase.channel.AXWzg4r
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return ItX6BnZf.c1pvtY(function1, obj2);
                    }
                });
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (p672w2.U080F u080f3 : arrayList2) {
                u080f3.myMyVU();
                u080f3.fIz14cTt();
                arrayList3.add(new DBPinnedChannelData(u080f3.myMyVU(), false, null));
            }
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa9 = this.eszJ2B0a;
            aAnYcst.L$0 = mutableSet;
            aAnYcst.label = 2;
            if (rfq3aa9.mK94T(arrayList3, aAnYcst) != coroutine_suspended) {
                set = mutableSet;
                mutableSet = set;
            }
            return coroutine_suspended;
        }
        arrayList = new ArrayList();
        while (r11.hasNext()) {
            lD3penA = u080f.d3penA();
            if (lD3penA != null) {
                pinnedChannelData = new PinnedChannelData(u080f.myMyVU(), lD3penA.longValue());
            } else {
                pinnedChannelData = null;
            }
            if (pinnedChannelData != null) {
                arrayList.add(pinnedChannelData);
            }
        }
        return CollectionsKt.toMutableSet(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:104:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:105:0x02de  */
    /* JADX WARN: Code duplicated, block: B:109:0x02f9 A[LOOP:0: B:107:0x02f3->B:109:0x02f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x032a  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01f3 A[EDGE_INSN: B:128:0x01f3->B:74:0x01f3 BREAK  A[LOOP:2: B:68:0x01ca->B:73:0x01e8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x015f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x014a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0176 A[LOOP:8: B:54:0x0170->B:56:0x0176, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0199  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:77:0x0202  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0228  */
    /* JADX WARN: Code duplicated, block: B:85:0x023a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0241  */
    /* JADX WARN: Code duplicated, block: B:91:0x0264 A[LOOP:5: B:89:0x025e->B:91:0x0264, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x0290 A[LOOP:6: B:93:0x028a->B:95:0x0290, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x02c1  */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0325, code lost:
    
        if (r3.dUI84(r1, r2, r4) == r5) goto L113;
     */
    @Override // com.paytm.android.chat.usecase.channel.Gyx10a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object eLbhX59K(java.util.List r21, net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation r22, com.paytm.network.CJRCommonNetworkCall.VerticalId r23, java.lang.String r24, java.lang.String r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instruction units count: 816
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.channel.ItX6BnZf.eLbhX59K(java.util.List, net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation, com.paytm.network.CJRCommonNetworkCall$VerticalId, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.paytm.android.chat.usecase.channel.Gyx10a
    public void eszJ2B0a(final String channelUrl) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Set setAXYSYCVY = aXYSYCVY();
        final Function1 function1 = new Function1() { // from class: com.paytm.android.chat.usecase.channel.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ItX6BnZf.eImdmIyv(channelUrl, (V2.VVpVRy.AAnYcst) obj));
            }
        };
        setAXYSYCVY.removeIf(new Predicate() { // from class: com.paytm.android.chat.usecase.channel.JmXmcSi
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ItX6BnZf.mK94T(function1, obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0306 A[LOOP:0: B:98:0x0300->B:100:0x0306, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x0346  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0185  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b1 A[LOOP:7: B:52:0x01ab->B:54:0x01b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x020f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0221  */
    /* JADX WARN: Code duplicated, block: B:71:0x022b  */
    /* JADX WARN: Code duplicated, block: B:76:0x024c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0270  */
    /* JADX WARN: Code duplicated, block: B:84:0x0282  */
    /* JADX WARN: Code duplicated, block: B:85:0x028a  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a4 A[LOOP:5: B:88:0x029e->B:90:0x02a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ef  */
    public final Object fk0tr(boolean z10, List list, String str, String str2, Continuation continuation) {
        LNd998w lNd998w;
        List list2;
        List list3;
        String str3;
        String str4;
        String str5;
        List list4;
        Set set;
        String str6;
        String str7;
        List list5;
        List arrayList;
        ArrayList arrayList2;
        Iterator it2;
        String str8;
        ArrayList<DBPinnedChannelData> arrayList3;
        ArrayList arrayList4;
        Object obj;
        List list6;
        ArrayList arrayList5;
        ArrayList<PinnedChannelData> arrayList6;
        Iterator it3;
        com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8;
        List list7;
        String str9;
        List list8;
        Long channelPinnedAt;
        long jLongValue;
        Long channelPinnedAt2;
        long jLongValue2;
        ArrayList arrayList7;
        PinnedChannelRequest pinnedChannelRequest;
        List list9;
        List list10;
        com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa9;
        boolean z11 = z10;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objBsO5Vo = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objBsO5Vo);
            Long lBoxLong = z11 ? Boxing.boxLong(com.paytm.android.chat.utils.SFMiYa.eszJ2B0a()) : null;
            List list11 = list;
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list11, 10));
            Iterator it4 = list11.iterator();
            while (it4.hasNext()) {
                arrayList8.add(new DBPinnedChannelData(((p672w2.U080F) ((Pair) it4.next()).component1()).myMyVU(), z11, lBoxLong));
            }
            com.paytm.android.chat.usecase.messaging.MY3jR mY3jR = this.zDWsfFRp;
            lNd998w.L$0 = list;
            lNd998w.L$1 = str;
            lNd998w.L$2 = str2;
            lNd998w.L$3 = arrayList8;
            lNd998w.Z$0 = z11;
            lNd998w.label = 1;
            objBsO5Vo = bsO5Vo(mY3jR, lNd998w);
            if (objBsO5Vo != coroutine_suspended) {
                list2 = list;
                list3 = arrayList8;
                str3 = str;
                str4 = str2;
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            z11 = lNd998w.Z$0;
            list3 = (List) lNd998w.L$3;
            str4 = (String) lNd998w.L$2;
            str3 = (String) lNd998w.L$1;
            list2 = (List) lNd998w.L$0;
            ResultKt.throwOnFailure(objBsO5Vo);
        } else {
            if (i11 == 2) {
                z11 = lNd998w.Z$0;
                set = (Set) lNd998w.L$4;
                list4 = (List) lNd998w.L$3;
                str5 = (String) lNd998w.L$2;
                str3 = (String) lNd998w.L$1;
                list2 = (List) lNd998w.L$0;
                ResultKt.throwOnFailure(objBsO5Vo);
                str6 = str5;
                str7 = str3;
                list5 = list2;
                List listFilterNotNull = CollectionsKt.filterNotNull((Iterable) objBsO5Vo);
                arrayList = new ArrayList();
                for (Object obj2 : listFilterNotNull) {
                    if (Intrinsics.areEqual(((p672w2.U080F) obj2).rD35B(), Boxing.boxBoolean(true))) {
                        arrayList.add(obj2);
                    }
                }
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((p672w2.U080F) it2.next()).myMyVU());
                }
                arrayList2.toString();
                lNd998w.L$0 = list5;
                lNd998w.L$1 = str7;
                lNd998w.L$2 = str6;
                lNd998w.L$3 = list4;
                lNd998w.L$4 = set;
                lNd998w.Z$0 = z11;
                lNd998w.label = 3;
                if (n84TFkA9(arrayList, lNd998w) != coroutine_suspended) {
                    str8 = str6;
                    List list12 = list4;
                    arrayList3 = new ArrayList();
                    for (Object obj3 : list12) {
                        if (((DBPinnedChannelData) obj3).isPinned()) {
                            arrayList3.add(obj3);
                        }
                    }
                    arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                    for (DBPinnedChannelData dBPinnedChannelData : arrayList3) {
                        String channelUrl = dBPinnedChannelData.getChannelUrl();
                        channelPinnedAt2 = dBPinnedChannelData.getChannelPinnedAt();
                        if (channelPinnedAt2 != null) {
                            jLongValue2 = channelPinnedAt2.longValue();
                        } else {
                            jLongValue2 = 0;
                        }
                        arrayList4.add(new PinnedChannelData(channelUrl, jLongValue2));
                        list4 = list4;
                        coroutine_suspended = coroutine_suspended;
                    }
                    obj = coroutine_suspended;
                    list6 = list4;
                    arrayList5 = new ArrayList();
                    for (Object obj4 : list12) {
                        if (!((DBPinnedChannelData) obj4).isPinned()) {
                            arrayList5.add(obj4);
                        }
                    }
                    arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                    for (it3 = arrayList5.iterator(); it3.hasNext(); it3 = it3) {
                        DBPinnedChannelData dBPinnedChannelData2 = (DBPinnedChannelData) it3.next();
                        String channelUrl2 = dBPinnedChannelData2.getChannelUrl();
                        channelPinnedAt = dBPinnedChannelData2.getChannelPinnedAt();
                        if (channelPinnedAt != null) {
                            jLongValue = channelPinnedAt.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        arrayList6.add(new PinnedChannelData(channelUrl2, jLongValue));
                    }
                    set.addAll(arrayList4);
                    for (final PinnedChannelData pinnedChannelData : arrayList6) {
                        final Function1 function1 = new Function1() { // from class: com.paytm.android.chat.usecase.channel.RkdvoZ
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return Boolean.valueOf(ItX6BnZf.z3luKc(pinnedChannelData, (PinnedChannelData) obj5));
                            }
                        };
                        set.removeIf(new Predicate() { // from class: com.paytm.android.chat.usecase.channel.IMpOqqn
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj5) {
                                return ItX6BnZf.egsKh(function1, obj5);
                            }
                        });
                        Set setAXYSYCVY = aXYSYCVY();
                        final Function1 function2 = new Function1() { // from class: com.paytm.android.chat.usecase.channel.PGzD6265
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return Boolean.valueOf(ItX6BnZf.ceTXybVl(pinnedChannelData, (V2.VVpVRy.AAnYcst) obj5));
                            }
                        };
                        setAXYSYCVY.removeIf(new Predicate() { // from class: com.paytm.android.chat.usecase.channel.AliKj1I
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj5) {
                                return ItX6BnZf.d3penA(function2, obj5);
                            }
                        });
                    }
                    if (set.size() > this.aXYSYCVY.pGHyP()) {
                        return Bv3FS.MY3jR.eszJ2B0a;
                    }
                    rfq3aa8 = this.eszJ2B0a;
                    lNd998w.L$0 = list5;
                    lNd998w.L$1 = str7;
                    lNd998w.L$2 = str8;
                    list7 = list6;
                    lNd998w.L$3 = list7;
                    lNd998w.L$4 = set;
                    lNd998w.Z$0 = z11;
                    lNd998w.label = 4;
                    if (rfq3aa8.mK94T(list7, lNd998w) == obj) {
                        return obj;
                    }
                    str9 = str7;
                    list8 = list5;
                    Set<PinnedChannelData> set2 = set;
                    arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
                    for (PinnedChannelData pinnedChannelData2 : set2) {
                        arrayList7.add(new PinnedChat(pinnedChannelData2.getChannelUrl(), pinnedChannelData2.getChannelPinnedAt()));
                    }
                    pinnedChannelRequest = new PinnedChannelRequest(arrayList7);
                    rfq3aa9 = this.eszJ2B0a;
                    lNd998w.L$0 = list8;
                    lNd998w.L$1 = str9;
                    lNd998w.L$2 = list7;
                    lNd998w.L$3 = null;
                    lNd998w.L$4 = null;
                    lNd998w.Z$0 = z11;
                    lNd998w.label = 5;
                    if (rfq3aa9.dUI84(pinnedChannelRequest, str8, lNd998w) == obj) {
                        return obj;
                    }
                    list9 = list7;
                    list10 = list8;
                }
                return coroutine_suspended;
            }
            if (i11 == 3) {
                z11 = lNd998w.Z$0;
                set = (Set) lNd998w.L$4;
                list4 = (List) lNd998w.L$3;
                String str10 = (String) lNd998w.L$2;
                str7 = (String) lNd998w.L$1;
                list5 = (List) lNd998w.L$0;
                ResultKt.throwOnFailure(objBsO5Vo);
                str8 = str10;
                List list13 = list4;
                arrayList3 = new ArrayList();
                while (r9.hasNext()) {
                    if (((DBPinnedChannelData) obj3).isPinned()) {
                        arrayList3.add(obj3);
                    }
                }
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                while (r7.hasNext()) {
                    String channelUrl3 = dBPinnedChannelData.getChannelUrl();
                    channelPinnedAt2 = dBPinnedChannelData.getChannelPinnedAt();
                    if (channelPinnedAt2 != null) {
                        jLongValue2 = channelPinnedAt2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    arrayList4.add(new PinnedChannelData(channelUrl3, jLongValue2));
                    list4 = list4;
                    coroutine_suspended = coroutine_suspended;
                }
                obj = coroutine_suspended;
                list6 = list4;
                arrayList5 = new ArrayList();
                while (r3.hasNext()) {
                    if (!((DBPinnedChannelData) obj4).isPinned()) {
                        arrayList5.add(obj4);
                    }
                }
                arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                while (it3.hasNext()) {
                    DBPinnedChannelData dBPinnedChannelData3 = (DBPinnedChannelData) it3.next();
                    String channelUrl4 = dBPinnedChannelData3.getChannelUrl();
                    channelPinnedAt = dBPinnedChannelData3.getChannelPinnedAt();
                    if (channelPinnedAt != null) {
                        jLongValue = channelPinnedAt.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    arrayList6.add(new PinnedChannelData(channelUrl4, jLongValue));
                }
                set.addAll(arrayList4);
                while (r3.hasNext()) {
                    final Function1 function3 = new Function1() { // from class: com.paytm.android.chat.usecase.channel.RkdvoZ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return Boolean.valueOf(ItX6BnZf.z3luKc(pinnedChannelData, (PinnedChannelData) obj5));
                        }
                    };
                    set.removeIf(new Predicate() { // from class: com.paytm.android.chat.usecase.channel.IMpOqqn
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj5) {
                            return ItX6BnZf.egsKh(function3, obj5);
                        }
                    });
                    Set setAXYSYCVY2 = aXYSYCVY();
                    final Function1 function4 = new Function1() { // from class: com.paytm.android.chat.usecase.channel.PGzD6265
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return Boolean.valueOf(ItX6BnZf.ceTXybVl(pinnedChannelData, (V2.VVpVRy.AAnYcst) obj5));
                        }
                    };
                    setAXYSYCVY2.removeIf(new Predicate() { // from class: com.paytm.android.chat.usecase.channel.AliKj1I
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj5) {
                            return ItX6BnZf.d3penA(function4, obj5);
                        }
                    });
                }
                if (set.size() > this.aXYSYCVY.pGHyP()) {
                    return Bv3FS.MY3jR.eszJ2B0a;
                }
                rfq3aa8 = this.eszJ2B0a;
                lNd998w.L$0 = list5;
                lNd998w.L$1 = str7;
                lNd998w.L$2 = str8;
                list7 = list6;
                lNd998w.L$3 = list7;
                lNd998w.L$4 = set;
                lNd998w.Z$0 = z11;
                lNd998w.label = 4;
                if (rfq3aa8.mK94T(list7, lNd998w) == obj) {
                    return obj;
                }
                str9 = str7;
                list8 = list5;
                Set<PinnedChannelData> set3 = set;
                arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set3, 10));
                while (r2.hasNext()) {
                    arrayList7.add(new PinnedChat(pinnedChannelData2.getChannelUrl(), pinnedChannelData2.getChannelPinnedAt()));
                }
                pinnedChannelRequest = new PinnedChannelRequest(arrayList7);
                rfq3aa9 = this.eszJ2B0a;
                lNd998w.L$0 = list8;
                lNd998w.L$1 = str9;
                lNd998w.L$2 = list7;
                lNd998w.L$3 = null;
                lNd998w.L$4 = null;
                lNd998w.Z$0 = z11;
                lNd998w.label = 5;
                if (rfq3aa9.dUI84(pinnedChannelRequest, str8, lNd998w) == obj) {
                    return obj;
                }
                list9 = list7;
                list10 = list8;
            } else if (i11 == 4) {
                z11 = lNd998w.Z$0;
                set = (Set) lNd998w.L$4;
                list7 = (List) lNd998w.L$3;
                str8 = (String) lNd998w.L$2;
                String str11 = (String) lNd998w.L$1;
                list8 = (List) lNd998w.L$0;
                ResultKt.throwOnFailure(objBsO5Vo);
                obj = coroutine_suspended;
                str9 = str11;
                Set<PinnedChannelData> set4 = set;
                arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set4, 10));
                while (r2.hasNext()) {
                    arrayList7.add(new PinnedChat(pinnedChannelData2.getChannelUrl(), pinnedChannelData2.getChannelPinnedAt()));
                }
                pinnedChannelRequest = new PinnedChannelRequest(arrayList7);
                try {
                    rfq3aa9 = this.eszJ2B0a;
                    lNd998w.L$0 = list8;
                    lNd998w.L$1 = str9;
                    lNd998w.L$2 = list7;
                    lNd998w.L$3 = null;
                    lNd998w.L$4 = null;
                    lNd998w.Z$0 = z11;
                    lNd998w.label = 5;
                    if (rfq3aa9.dUI84(pinnedChannelRequest, str8, lNd998w) == obj) {
                        return obj;
                    }
                } catch (Exception unused) {
                }
                list9 = list7;
                list10 = list8;
            } else {
                if (i11 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z11 = lNd998w.Z$0;
                list9 = (List) lNd998w.L$2;
                str9 = (String) lNd998w.L$1;
                list10 = (List) lNd998w.L$0;
                try {
                    ResultKt.throwOnFailure(objBsO5Vo);
                } catch (Exception unused2) {
                }
            }
        }
        gA0EO(z11);
        return new Bv3FS.AAnYcst(list9, list10, str9);
        Set set5 = (Set) objBsO5Vo;
        com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa10 = this.eszJ2B0a;
        List list14 = list2;
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list14, 10));
        Iterator it5 = list14.iterator();
        while (it5.hasNext()) {
            arrayList9.add(((p672w2.U080F) ((Pair) it5.next()).getFirst()).myMyVU());
        }
        lNd998w.L$0 = list2;
        lNd998w.L$1 = str3;
        lNd998w.L$2 = str4;
        lNd998w.L$3 = list3;
        lNd998w.L$4 = set5;
        lNd998w.Z$0 = z11;
        lNd998w.label = 2;
        Object objK1RnCK1W = rfq3aa10.k1RnCK1W(arrayList9, lNd998w);
        if (objK1RnCK1W != coroutine_suspended) {
            str5 = str4;
            list4 = list3;
            set = set5;
            objBsO5Vo = objK1RnCK1W;
            str6 = str5;
            str7 = str3;
            list5 = list2;
            List listFilterNotNull2 = CollectionsKt.filterNotNull((Iterable) objBsO5Vo);
            arrayList = new ArrayList();
            while (r3.hasNext()) {
                if (Intrinsics.areEqual(((p672w2.U080F) obj2).rD35B(), Boxing.boxBoolean(true))) {
                    arrayList.add(obj2);
                }
            }
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((p672w2.U080F) it2.next()).myMyVU());
            }
            arrayList2.toString();
            lNd998w.L$0 = list5;
            lNd998w.L$1 = str7;
            lNd998w.L$2 = str6;
            lNd998w.L$3 = list4;
            lNd998w.L$4 = set;
            lNd998w.Z$0 = z11;
            lNd998w.label = 3;
            if (n84TFkA9(arrayList, lNd998w) != coroutine_suspended) {
                str8 = str6;
                List list15 = list4;
                arrayList3 = new ArrayList();
                while (r9.hasNext()) {
                    if (((DBPinnedChannelData) obj3).isPinned()) {
                        arrayList3.add(obj3);
                    }
                }
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                while (r7.hasNext()) {
                    String channelUrl5 = dBPinnedChannelData.getChannelUrl();
                    channelPinnedAt2 = dBPinnedChannelData.getChannelPinnedAt();
                    if (channelPinnedAt2 != null) {
                        jLongValue2 = channelPinnedAt2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    arrayList4.add(new PinnedChannelData(channelUrl5, jLongValue2));
                    list4 = list4;
                    coroutine_suspended = coroutine_suspended;
                }
                obj = coroutine_suspended;
                list6 = list4;
                arrayList5 = new ArrayList();
                while (r3.hasNext()) {
                    if (!((DBPinnedChannelData) obj4).isPinned()) {
                        arrayList5.add(obj4);
                    }
                }
                arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                while (it3.hasNext()) {
                    DBPinnedChannelData dBPinnedChannelData4 = (DBPinnedChannelData) it3.next();
                    String channelUrl6 = dBPinnedChannelData4.getChannelUrl();
                    channelPinnedAt = dBPinnedChannelData4.getChannelPinnedAt();
                    if (channelPinnedAt != null) {
                        jLongValue = channelPinnedAt.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    arrayList6.add(new PinnedChannelData(channelUrl6, jLongValue));
                }
                set.addAll(arrayList4);
                while (r3.hasNext()) {
                    final Function1 function5 = new Function1() { // from class: com.paytm.android.chat.usecase.channel.RkdvoZ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return Boolean.valueOf(ItX6BnZf.z3luKc(pinnedChannelData, (PinnedChannelData) obj5));
                        }
                    };
                    set.removeIf(new Predicate() { // from class: com.paytm.android.chat.usecase.channel.IMpOqqn
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj5) {
                            return ItX6BnZf.egsKh(function5, obj5);
                        }
                    });
                    Set setAXYSYCVY3 = aXYSYCVY();
                    final Function1 function6 = new Function1() { // from class: com.paytm.android.chat.usecase.channel.PGzD6265
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return Boolean.valueOf(ItX6BnZf.ceTXybVl(pinnedChannelData, (V2.VVpVRy.AAnYcst) obj5));
                        }
                    };
                    setAXYSYCVY3.removeIf(new Predicate() { // from class: com.paytm.android.chat.usecase.channel.AliKj1I
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj5) {
                            return ItX6BnZf.d3penA(function6, obj5);
                        }
                    });
                }
                if (set.size() > this.aXYSYCVY.pGHyP()) {
                    return Bv3FS.MY3jR.eszJ2B0a;
                }
                rfq3aa8 = this.eszJ2B0a;
                lNd998w.L$0 = list5;
                lNd998w.L$1 = str7;
                lNd998w.L$2 = str8;
                list7 = list6;
                lNd998w.L$3 = list7;
                lNd998w.L$4 = set;
                lNd998w.Z$0 = z11;
                lNd998w.label = 4;
                if (rfq3aa8.mK94T(list7, lNd998w) == obj) {
                    return obj;
                }
                str9 = str7;
                list8 = list5;
                Set<PinnedChannelData> set6 = set;
                arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set6, 10));
                while (r2.hasNext()) {
                    arrayList7.add(new PinnedChat(pinnedChannelData2.getChannelUrl(), pinnedChannelData2.getChannelPinnedAt()));
                }
                pinnedChannelRequest = new PinnedChannelRequest(arrayList7);
                rfq3aa9 = this.eszJ2B0a;
                lNd998w.L$0 = list8;
                lNd998w.L$1 = str9;
                lNd998w.L$2 = list7;
                lNd998w.L$3 = null;
                lNd998w.L$4 = null;
                lNd998w.Z$0 = z11;
                lNd998w.label = 5;
                if (rfq3aa9.dUI84(pinnedChannelRequest, str8, lNd998w) == obj) {
                    return obj;
                }
                list9 = list7;
                list10 = list8;
                gA0EO(z11);
                return new Bv3FS.AAnYcst(list9, list10, str9);
            }
        }
        return coroutine_suspended;
    }

    public final void gA0EO(boolean z10) {
        this.eLbhX59K.gOqrBax(new RefreshSuggestionModel(z10 ? p289jd.Lx1jI.MARK_AS_FAVOURITE : p289jd.Lx1jI.MARK_AS_UNFAVOURITE));
        try {
            Result.Companion companion = Result.INSTANCE;
            this.eLbhX59K.wZvYQ();
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    @Override // com.paytm.android.chat.usecase.channel.Gyx10a
    public Object ivfTYNl(boolean z10, String str, Map map, String str2, Continuation continuation) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            p217h2.Gyx10a gyx10a = (p217h2.Gyx10a) entry.getValue();
            Pair pair = gyx10a instanceof h2.Gyx10a.RFQ3AA8 ? new Pair(((h2.Gyx10a.RFQ3AA8) gyx10a).aXYSYCVY(), Boxing.boxInt(iIntValue)) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((p672w2.U080F) ((Pair) obj).getFirst()).jwHWK() != z10) {
                arrayList2.add(obj);
            }
        }
        return fk0tr(z10, arrayList2, str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1 A[LOOP:0: B:19:0x0051->B:48:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[PHI: r2 r4
  PHI (r2v6 com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR) = 
  (r2v2 com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR)
  (r2v3 com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR)
  (r2v5 com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR)
  (r2v5 com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR)
  (r2v5 com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR)
  (r2v5 com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR)
  (r2v5 com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR)
  (r2v2 com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR)
 binds: [B:18:0x0045, B:58:0x0051, B:37:0x008e, B:39:0x0092, B:59:0x0051, B:44:0x00a2, B:46:0x00ae, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
  PHI (r4v5 java.util.Iterator) = 
  (r4v1 java.util.Iterator)
  (r4v2 java.util.Iterator)
  (r4v4 java.util.Iterator)
  (r4v4 java.util.Iterator)
  (r4v4 java.util.Iterator)
  (r4v4 java.util.Iterator)
  (r4v4 java.util.Iterator)
  (r4v9 java.util.Iterator)
 binds: [B:18:0x0045, B:58:0x0051, B:37:0x008e, B:39:0x0092, B:59:0x0051, B:44:0x00a2, B:46:0x00ae, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0092 -> B:19:0x0051). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00ae -> B:19:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n84TFkA9(java.util.List r18, kotlin.coroutines.Continuation r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof com.paytm.android.chat.usecase.channel.ItX6BnZf.MY3jR
            if (r2 == 0) goto L17
            r2 = r1
            com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR r2 = (com.paytm.android.chat.usecase.channel.ItX6BnZf.MY3jR) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR r2 = new com.paytm.android.chat.usecase.channel.ItX6BnZf$MY3jR
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 2
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L45
            if (r4 == r6) goto L3d
            if (r4 != r5) goto L35
            java.lang.Object r4 = r2.L$0
            java.util.Iterator r4 = (java.util.Iterator) r4
            kotlin.ResultKt.throwOnFailure(r1)
            goto L51
        L35:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3d:
            java.lang.Object r4 = r2.L$0
            java.util.Iterator r4 = (java.util.Iterator) r4
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L8d
            goto L85
        L45:
            kotlin.ResultKt.throwOnFailure(r1)
            r1 = r18
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            r4 = r1
        L51:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Lb4
            java.lang.Object r1 = r4.next()
            w2.U080F r1 = (p672w2.U080F) r1
            G2.VI3TfJlk r1 = r1.gbFHS2()
            if (r1 == 0) goto L69
            net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r1 = r1.f4bPf()
            r9 = r1
            goto L6a
        L69:
            r9 = r7
        L6a:
            if (r9 == 0) goto Lb1
            com.paytm.android.chat.data.repository.RFQ3AA8 r8 = r0.eszJ2B0a     // Catch: java.lang.Exception -> L8b
            com.paytm.network.CJRCommonNetworkCall$UserFacing r10 = com.paytm.network.CJRCommonNetworkCall.UserFacing.SILENT     // Catch: java.lang.Exception -> L8b
            java.lang.String r11 = "ChatBackground"
            r2.L$0 = r4     // Catch: java.lang.Exception -> L8b
            r2.label = r6     // Catch: java.lang.Exception -> L8b
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 1
            r16 = r2
            java.lang.Object r1 = r8.supclA(r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> L88
            if (r1 != r3) goto L83
            goto Lb0
        L83:
            r2 = r16
        L85:
            V2.AAnYcst r1 = (V2.AAnYcst) r1     // Catch: java.lang.Exception -> L8d
            goto L8e
        L88:
            r2 = r16
            goto L8d
        L8b:
            r16 = r2
        L8d:
            r1 = r7
        L8e:
            if (r1 == 0) goto L51
            boolean r8 = r1 instanceof V2.AAnYcst.C0207AAnYcst
            if (r8 == 0) goto L51
            V2.AAnYcst$AAnYcst r1 = (V2.AAnYcst.C0207AAnYcst) r1
            V2.AAnYcst$AAnYcst r1 = r1.eszJ2B0a()
            if (r1 == 0) goto La1
            w2.U080F r1 = r1.eLbhX59K()
            goto La2
        La1:
            r1 = r7
        La2:
            if (r1 == 0) goto L51
            com.paytm.android.chat.data.repository.RFQ3AA8 r8 = r0.eszJ2B0a
            r2.L$0 = r4
            r2.label = r5
            java.lang.Object r1 = r8.pIeOLUO0(r1, r2)
            if (r1 != r3) goto L51
        Lb0:
            return r3
        Lb1:
            r16 = r2
            goto L51
        Lb4:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.channel.ItX6BnZf.n84TFkA9(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.paytm.android.chat.usecase.channel.Gyx10a
    public Object zDWsfFRp(boolean z10, String str, HashMap map, Map map2, String str2, Continuation continuation) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            p672w2.U080F u080f = (p672w2.U080F) map2.get(str3);
            Pair pair = u080f != null ? new Pair(u080f, Boxing.boxInt(iIntValue - 1)) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((p672w2.U080F) ((Pair) obj).getFirst()).jwHWK() != z10) {
                arrayList2.add(obj);
            }
        }
        return fk0tr(z10, arrayList2, str, str2, continuation);
    }
}
