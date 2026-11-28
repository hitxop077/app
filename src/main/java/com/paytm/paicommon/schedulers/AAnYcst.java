package com.paytm.paicommon.schedulers;

import android.content.Context;
import com.paytm.paicommon.AXWzg4r;
import com.paytm.paicommon.HicDZW;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import p282j6.Bv3FS;
import p349lb.W7Cnq5;
import p466p6.ApiResponse;
import p466p6.LNd998w;
import p466p6.Lx1jI;
import p496q6.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static int zDWsfFRp;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Object aXYSYCVY = new Object();
    public static final p349lb.MY3jR eLbhX59K = W7Cnq5.aXYSYCVY(false, 1, null);

    /* JADX INFO: renamed from: com.paytm.paicommon.schedulers.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1185AAnYcst extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C1185AAnYcst(Continuation<? super C1185AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.zDWsfFRp(null, null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eLbhX59K(null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.ivfTYNl(null, null, null, null, false, false, false, this);
        }
    }

    public static /* synthetic */ Object osx7Pl0E(AAnYcst aAnYcst, LNd998w.MY3jR mY3jR, p466p6.RFQ3AA8 rfq3aa8, ArrayList arrayList, p282j6.MY3jR mY3jR2, boolean z10, boolean z11, boolean z12, Continuation continuation, int i10, Object obj) {
        return aAnYcst.ivfTYNl(mY3jR, rfq3aa8, arrayList, mY3jR2, z10, z11, (i10 & 64) != 0 ? false : z12, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:56:0x0139  */
    /* JADX WARN: Code duplicated, block: B:58:0x013e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0149  */
    /* JADX WARN: Code duplicated, block: B:63:0x0156  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0115 -> B:54:0x011b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0143 -> B:60:0x0147). Please report as a decompilation issue!!! */
    public final Object eLbhX59K(p466p6.RFQ3AA8 rfq3aa8, boolean z10, LNd998w.MY3jR mY3jR, Continuation continuation) {
        MY3jR mY3jR2;
        AAnYcst aAnYcst;
        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp;
        LNd998w.MY3jR mY3jR3;
        HicDZW hicDZWOsx7Pl0E;
        List listZDWsfFRp;
        p466p6.RFQ3AA8 rfq3aa9;
        LNd998w.MY3jR mY3jR4;
        p282j6.MY3jR mY3jR5;
        AAnYcst aAnYcst2;
        boolean z11;
        List list;
        List listEszJ2B0a;
        if (continuation instanceof MY3jR) {
            mY3jR2 = (MY3jR) continuation;
            int i10 = mY3jR2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR2.label = i10 - Integer.MIN_VALUE;
                aAnYcst = this;
            } else {
                aAnYcst = this;
                mY3jR2 = aAnYcst.new MY3jR(continuation);
            }
        } else {
            aAnYcst = this;
            mY3jR2 = aAnYcst.new MY3jR(continuation);
        }
        Object objOsx7Pl0E = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOsx7Pl0E);
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            c1573AAnYcstZDWsfFRp = bv3FS.zDWsfFRp(mY3jR);
            if (mY3jR != LNd998w.MY3jR.PUSH_SIGNAL && ((Intrinsics.areEqual(rfq3aa8.getBankSignalOnSf(), Boxing.boxBoolean(true)) || Intrinsics.areEqual(rfq3aa8.getBankSignalOnVertical(), Boxing.boxBoolean(true))) && (hicDZWOsx7Pl0E = bv3FS.osx7Pl0E((mY3jR3 = LNd998w.MY3jR.BANK_SIGNAL))) != null)) {
                HicDZW.AAnYcst aAnYcst3 = HicDZW.bsO5Vo;
                Context contextSVizei = hicDZWOsx7Pl0E.sVizei();
                HicDZW hicDZWEImdmIyv = aAnYcst3.eImdmIyv(contextSVizei != null ? contextSVizei.getApplicationContext() : null, mY3jR3);
                if (hicDZWEImdmIyv != null) {
                    p282j6.MY3jR mY3jRAXYSYCVY = hicDZWEImdmIyv.kOOHmYh().aXYSYCVY();
                    listZDWsfFRp = z10 ? mY3jRAXYSYCVY.zDWsfFRp(LNd998w.eszJ2B0a.zDWsfFRp()) : mY3jRAXYSYCVY.eszJ2B0a(LNd998w.eszJ2B0a.zDWsfFRp());
                    List list2 = listZDWsfFRp;
                    if (list2 == null || list2.isEmpty()) {
                        c1573AAnYcstZDWsfFRp.eszJ2B0a("No Signal events to upload. Ending task bank signal event uplod", new Object[0]);
                    }
                    rfq3aa9 = rfq3aa8;
                    mY3jR4 = mY3jR;
                    mY3jR5 = mY3jRAXYSYCVY;
                    aAnYcst2 = aAnYcst;
                    z11 = z10;
                    list = listZDWsfFRp;
                    if (list != null) {
                    }
                    c1573AAnYcstZDWsfFRp.eszJ2B0a("Bank Upload complete successfully", new Object[0]);
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z11 = mY3jR2.Z$0;
            p282j6.MY3jR mY3jR6 = (p282j6.MY3jR) mY3jR2.L$4;
            p405n6.AAnYcst.C1573AAnYcst c1573AAnYcst = (p405n6.AAnYcst.C1573AAnYcst) mY3jR2.L$3;
            LNd998w.MY3jR mY3jR7 = (LNd998w.MY3jR) mY3jR2.L$2;
            p466p6.RFQ3AA8 rfq3aa10 = (p466p6.RFQ3AA8) mY3jR2.L$1;
            aAnYcst2 = (AAnYcst) mY3jR2.L$0;
            ResultKt.throwOnFailure(objOsx7Pl0E);
            boolean zBooleanValue = ((Boolean) objOsx7Pl0E).booleanValue();
            c1573AAnYcst.oZ7qYn("bank noramalEvent : upload : " + zBooleanValue, new Object[0]);
            if (!zBooleanValue) {
                return Boxing.boxBoolean(false);
            }
            mY3jR5 = mY3jR6;
            c1573AAnYcstZDWsfFRp = c1573AAnYcst;
            mY3jR4 = mY3jR7;
            rfq3aa9 = rfq3aa10;
            if (z11) {
                listEszJ2B0a = mY3jR5.zDWsfFRp(LNd998w.eszJ2B0a.zDWsfFRp());
            } else {
                listEszJ2B0a = mY3jR5.eszJ2B0a(LNd998w.eszJ2B0a.zDWsfFRp());
            }
            listZDWsfFRp = listEszJ2B0a;
            list = listZDWsfFRp;
            if (list != null || list.isEmpty()) {
                c1573AAnYcstZDWsfFRp.eszJ2B0a("Bank Upload complete successfully", new Object[0]);
            } else {
                c1573AAnYcstZDWsfFRp.oZ7qYn("Bank event upload start", new Object[0]);
                if (list == null || list.isEmpty() || listZDWsfFRp.size() <= 0) {
                    mY3jR2 = mY3jR2;
                } else {
                    mY3jR2.L$0 = aAnYcst2;
                    mY3jR2.L$1 = rfq3aa9;
                    mY3jR2.L$2 = mY3jR4;
                    mY3jR2.L$3 = c1573AAnYcstZDWsfFRp;
                    mY3jR2.L$4 = mY3jR5;
                    mY3jR2.Z$0 = z11;
                    mY3jR2.label = 1;
                    MY3jR mY3jR8 = mY3jR2;
                    objOsx7Pl0E = osx7Pl0E(aAnYcst2, mY3jR4, rfq3aa9, (ArrayList) listZDWsfFRp, mY3jR5, false, true, false, mY3jR8, 64, null);
                    if (objOsx7Pl0E == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c1573AAnYcst = c1573AAnYcstZDWsfFRp;
                    mY3jR7 = mY3jR4;
                    rfq3aa10 = rfq3aa9;
                    mY3jR6 = mY3jR5;
                    mY3jR2 = mY3jR8;
                    boolean zBooleanValue2 = ((Boolean) objOsx7Pl0E).booleanValue();
                    c1573AAnYcst.oZ7qYn("bank noramalEvent : upload : " + zBooleanValue2, new Object[0]);
                    if (!zBooleanValue2) {
                        return Boxing.boxBoolean(false);
                    }
                    mY3jR5 = mY3jR6;
                    c1573AAnYcstZDWsfFRp = c1573AAnYcst;
                    mY3jR4 = mY3jR7;
                    rfq3aa9 = rfq3aa10;
                }
                if (z11) {
                    listEszJ2B0a = mY3jR5.zDWsfFRp(LNd998w.eszJ2B0a.zDWsfFRp());
                } else {
                    listEszJ2B0a = mY3jR5.eszJ2B0a(LNd998w.eszJ2B0a.zDWsfFRp());
                }
                listZDWsfFRp = listEszJ2B0a;
                list = listZDWsfFRp;
                if (list != null) {
                }
                c1573AAnYcstZDWsfFRp.eszJ2B0a("Bank Upload complete successfully", new Object[0]);
            }
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [T, java.lang.String] */
    public final Object ivfTYNl(LNd998w.MY3jR mY3jR, p466p6.RFQ3AA8 rfq3aa8, ArrayList arrayList, p282j6.MY3jR mY3jR2, boolean z10, boolean z11, boolean z12, Continuation continuation) throws p344l6.MY3jR {
        RFQ3AA8 rfq3aa9;
        LNd998w.MY3jR mY3jR3;
        ArrayList arrayList2;
        p282j6.MY3jR mY3jR4;
        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcst;
        long j10;
        boolean z13;
        Integer responseCode;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa9 = (RFQ3AA8) continuation;
            int i10 = rfq3aa9.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa9.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa9 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa9 = new RFQ3AA8(continuation);
        }
        RFQ3AA8 rfq3aa10 = rfq3aa9;
        Object objAXYSYCVY = rfq3aa10.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa10.label;
        boolean z14 = true;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR);
            if (mY3jR == LNd998w.MY3jR.PUSH_SIGNAL) {
                com.paytm.paicommon.util.LNd998w.eszJ2B0a.aXYSYCVY("API called to upload ", mY3jR, String.valueOf(arrayList != null ? Boxing.boxInt(arrayList.size()) : null));
            }
            c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ") SignalSDKLog - PaytmAnalytics Trying to upload events: " + (arrayList != null ? Boxing.boxInt(arrayList.size()) : null) + " bankPushEnable : " + z12, new Object[0]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.paytm.paicommon.network.LNd998w lNd998wAXYSYCVY = AXWzg4r.eszJ2B0a.aXYSYCVY();
            int i12 = zDWsfFRp;
            rfq3aa10.L$0 = this;
            rfq3aa10.L$1 = mY3jR;
            rfq3aa10.L$2 = arrayList;
            rfq3aa10.L$3 = mY3jR2;
            rfq3aa10.L$4 = c1573AAnYcstZDWsfFRp;
            rfq3aa10.J$0 = jCurrentTimeMillis;
            rfq3aa10.label = 1;
            objAXYSYCVY = lNd998wAXYSYCVY.aXYSYCVY(rfq3aa8, arrayList, i12, mY3jR, z10, z11, z12, rfq3aa10);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR3 = mY3jR;
            arrayList2 = arrayList;
            mY3jR4 = mY3jR2;
            c1573AAnYcst = c1573AAnYcstZDWsfFRp;
            j10 = jCurrentTimeMillis;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = rfq3aa10.J$0;
            c1573AAnYcst = (p405n6.AAnYcst.C1573AAnYcst) rfq3aa10.L$4;
            mY3jR4 = (p282j6.MY3jR) rfq3aa10.L$3;
            arrayList2 = (ArrayList) rfq3aa10.L$2;
            mY3jR3 = (LNd998w.MY3jR) rfq3aa10.L$1;
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        ApiResponse apiResponse = (ApiResponse) objAXYSYCVY;
        String strELbhX59K = LNd998w.eszJ2B0a.eLbhX59K(mY3jR3);
        boolean z15 = (apiResponse == null || (responseCode = apiResponse.getResponseCode()) == null || responseCode.intValue() != 202) ? false : true;
        c1573AAnYcst.eszJ2B0a("(" + strELbhX59K + ") SignalSDKLog - PaytmAnalytics Result of upload is: " + z15 + " time taken: " + (System.currentTimeMillis() - j10), new Object[0]);
        if (apiResponse != null ? Intrinsics.areEqual(apiResponse.getIsSuccess(), Boxing.boxBoolean(true)) : false) {
            zDWsfFRp++;
        }
        if (apiResponse == null) {
            return Boxing.boxBoolean(false);
        }
        if (!Intrinsics.areEqual(apiResponse.getIsDiscard(), Boxing.boxBoolean(true))) {
            if (Intrinsics.areEqual(apiResponse.getIsSuccess(), Boxing.boxBoolean(false)) && Intrinsics.areEqual(apiResponse.getIsDoNotRetry(), Boxing.boxBoolean(true))) {
                throw new p344l6.MY3jR();
            }
            if (Intrinsics.areEqual(apiResponse.getIsSuccess(), Boxing.boxBoolean(false))) {
                return Boxing.boxBoolean(false);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i13 = 0; i13 < size; i13++) {
                Long id2 = ((Lx1jI) arrayList2.get(i13)).getId();
                if (id2 != null) {
                    Boxing.boxBoolean(arrayList3.add(Boxing.boxLong(id2.longValue())));
                }
            }
        }
        mY3jR4.aXYSYCVY(arrayList3);
        c1573AAnYcst.eszJ2B0a("Upload successful count: " + (arrayList2 != null ? Boxing.boxInt(arrayList2.size()) : null), new Object[0]);
        if (mY3jR3 == LNd998w.MY3jR.PUSH_SIGNAL) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            Integer responseCode2 = apiResponse.getResponseCode();
            if (responseCode2 != null && responseCode2.intValue() == 202) {
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    int i14 = 0;
                    while (i14 < size2) {
                        if (mY3jR3 == LNd998w.MY3jR.PUSH_SIGNAL) {
                            objectRef.element = objectRef.element + "|" + ((Lx1jI) arrayList2.get(i14)).getPayload();
                        }
                        c1573AAnYcst.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR3) + ") SignalSDKLog - PaytmAnalytics Event uploaded " + ((Lx1jI) arrayList2.get(i14)).getPayload() + " type:" + ((Lx1jI) arrayList2.get(i14)).getEventType(), new Object[0]);
                        i14++;
                        z14 = z14;
                    }
                }
                z13 = z14;
            } else {
                z13 = true;
                objectRef.element = "Failed";
            }
            com.paytm.paicommon.util.LNd998w.eszJ2B0a.eLbhX59K(mY3jR3, apiResponse.getResponseCode(), arrayList2 != null ? arrayList2.size() : 0, (String) objectRef.element);
        } else {
            z13 = true;
            Integer responseCode3 = apiResponse.getResponseCode();
            if ((responseCode3 != null && responseCode3.intValue() == 202) && arrayList2 != null) {
                int size3 = arrayList2.size();
                for (int i15 = 0; i15 < size3; i15++) {
                    c1573AAnYcst.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR3) + ") SignalSDKLog - PaytmAnalytics Event uploaded " + ((Lx1jI) arrayList2.get(i15)).getPayload() + " type:" + ((Lx1jI) arrayList2.get(i15)).getEventType(), new Object[0]);
                }
            }
        }
        return Boxing.boxBoolean(z13);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x029e A[Catch: all -> 0x038d, Exception -> 0x0391, MY3jR -> 0x039b, TryCatch #9 {MY3jR -> 0x039b, blocks: (B:165:0x0458, B:167:0x045c, B:172:0x046e, B:174:0x0476, B:177:0x0487, B:100:0x0299, B:102:0x029e, B:105:0x02a8, B:107:0x0308, B:110:0x0310, B:112:0x0316, B:170:0x0464, B:171:0x0469), top: B:213:0x0458 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:121:0x0377 A[Catch: all -> 0x00c7, Exception -> 0x0380, MY3jR -> 0x0384, TRY_LEAVE, TryCatch #17 {all -> 0x00c7, blocks: (B:151:0x0405, B:153:0x0424, B:119:0x034c, B:121:0x0377, B:140:0x03a9, B:143:0x03b1, B:145:0x03b7, B:147:0x03f4, B:35:0x00b6), top: B:217:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x03af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:143:0x03b1 A[Catch: all -> 0x00c7, Exception -> 0x0436, MY3jR -> 0x0441, TryCatch #3 {Exception -> 0x0436, blocks: (B:140:0x03a9, B:143:0x03b1, B:145:0x03b7, B:147:0x03f4), top: B:209:0x03a9 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:153:0x0424 A[Catch: all -> 0x00c7, Exception -> 0x0380, MY3jR -> 0x0384, TRY_LEAVE, TryCatch #17 {all -> 0x00c7, blocks: (B:151:0x0405, B:153:0x0424, B:119:0x034c, B:121:0x0377, B:140:0x03a9, B:143:0x03b1, B:145:0x03b7, B:147:0x03f4, B:35:0x00b6), top: B:217:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x042d  */
    /* JADX WARN: Code duplicated, block: B:167:0x045c A[ADDED_TO_REGION, Catch: all -> 0x038d, Exception -> 0x0391, MY3jR -> 0x039b, REMOVE, TryCatch #9 {MY3jR -> 0x039b, blocks: (B:165:0x0458, B:167:0x045c, B:172:0x046e, B:174:0x0476, B:177:0x0487, B:100:0x0299, B:102:0x029e, B:105:0x02a8, B:107:0x0308, B:110:0x0310, B:112:0x0316, B:170:0x0464, B:171:0x0469), top: B:213:0x0458 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0462 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x0476 A[Catch: all -> 0x038d, Exception -> 0x0391, MY3jR -> 0x039b, TryCatch #9 {MY3jR -> 0x039b, blocks: (B:165:0x0458, B:167:0x045c, B:172:0x046e, B:174:0x0476, B:177:0x0487, B:100:0x0299, B:102:0x029e, B:105:0x02a8, B:107:0x0308, B:110:0x0310, B:112:0x0316, B:170:0x0464, B:171:0x0469), top: B:213:0x0458 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0481  */
    /* JADX WARN: Code duplicated, block: B:177:0x0487 A[Catch: all -> 0x038d, Exception -> 0x0391, MY3jR -> 0x039b, TRY_LEAVE, TryCatch #9 {MY3jR -> 0x039b, blocks: (B:165:0x0458, B:167:0x045c, B:172:0x046e, B:174:0x0476, B:177:0x0487, B:100:0x0299, B:102:0x029e, B:105:0x02a8, B:107:0x0308, B:110:0x0310, B:112:0x0316, B:170:0x0464, B:171:0x0469), top: B:213:0x0458 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0490  */
    /* JADX WARN: Code duplicated, block: B:184:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:209:0x03a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x03fc -> B:230:0x0405). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:164:0x0445 -> B:157:0x0433). Please report as a decompilation issue!!! */
    public final Object zDWsfFRp(p466p6.RFQ3AA8 rfq3aa8, p282j6.MY3jR mY3jR, com.paytm.paicommon.schedulers.MY3jR mY3jR2, boolean z10, LNd998w.MY3jR mY3jR3, Continuation continuation) {
        C1185AAnYcst c1185AAnYcst;
        p349lb.MY3jR mY3jR4;
        p282j6.MY3jR mY3jR5;
        boolean z11;
        p466p6.RFQ3AA8 rfq3aa9;
        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcst;
        LNd998w.MY3jR mY3jR6;
        N1vNRFSd n1vNRFSdWZvYQ;
        p349lb.MY3jR mY3jR7;
        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcst2;
        p349lb.MY3jR mY3jR8;
        int iIntValue;
        List listZDWsfFRp;
        C1185AAnYcst c1185AAnYcst2;
        LNd998w lNd998w;
        ArrayList arrayList;
        ArrayList arrayList2;
        p349lb.MY3jR mY3jR9;
        ArrayList arrayList3;
        int i10;
        ArrayList arrayList4;
        C1185AAnYcst c1185AAnYcst3;
        p349lb.MY3jR mY3jR10;
        String str;
        String str2;
        p282j6.MY3jR mY3jR11;
        C1185AAnYcst c1185AAnYcst4;
        LNd998w.MY3jR mY3jR12;
        LNd998w.MY3jR mY3jR13;
        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcst3;
        C1185AAnYcst c1185AAnYcst5;
        boolean z12;
        LNd998w.MY3jR mY3jR14;
        C1185AAnYcst c1185AAnYcst6;
        p466p6.RFQ3AA8 rfq3aa10;
        p282j6.MY3jR mY3jR15;
        boolean z13;
        p466p6.RFQ3AA8 rfq3aa11;
        p282j6.MY3jR mY3jR16;
        boolean zBooleanValue;
        List list;
        C1185AAnYcst c1185AAnYcst7;
        AAnYcst aAnYcst;
        LNd998w.MY3jR mY3jR17;
        LNd998w.MY3jR mY3jR18;
        List listEszJ2B0a;
        Map mapEszJ2B0a;
        String str3;
        String str4;
        boolean zBooleanValue2;
        if (continuation instanceof C1185AAnYcst) {
            c1185AAnYcst = (C1185AAnYcst) continuation;
            int i11 = c1185AAnYcst.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1185AAnYcst.label = i11 - Integer.MIN_VALUE;
            } else {
                c1185AAnYcst = new C1185AAnYcst(continuation);
            }
        } else {
            c1185AAnYcst = new C1185AAnYcst(continuation);
        }
        Object objIvfTYNl = c1185AAnYcst.result;
        ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = c1185AAnYcst.label;
        String str5 = "bankPushEventList";
        String str6 = "normalEventList";
        try {
            try {
                try {
                    if (i12 == 0) {
                        ResultKt.throwOnFailure(objIvfTYNl);
                        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                        HicDZW hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(mY3jR3);
                        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = bv3FS.zDWsfFRp(mY3jR3);
                        if (hicDZWOsx7Pl0E != null && (n1vNRFSdWZvYQ = hicDZWOsx7Pl0E.wZvYQ()) != null) {
                            if (!n1vNRFSdWZvYQ.eszJ2B0a()) {
                                c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR3) + ") SignalSDKLog - signalUploadManager - Preventing event upload API!", new Object[0]);
                                return Boxing.boxBoolean(false);
                            }
                            c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR3) + ") SignalSDKLog - signalUploadManager - Allowing event upload API!", new Object[0]);
                        }
                        c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR3) + ") SignalSDKLog - signalUploadManager - upload begins!", new Object[0]);
                        mY3jR4 = eLbhX59K;
                        c1185AAnYcst.L$0 = rfq3aa8;
                        mY3jR5 = mY3jR;
                        c1185AAnYcst.L$1 = mY3jR5;
                        c1185AAnYcst.L$2 = mY3jR3;
                        c1185AAnYcst.L$3 = c1573AAnYcstZDWsfFRp;
                        c1185AAnYcst.L$4 = mY3jR4;
                        z11 = z10;
                        c1185AAnYcst.Z$0 = z11;
                        c1185AAnYcst.label = 1;
                        if (mY3jR4.osx7Pl0E(null, c1185AAnYcst) != coroutine_suspended) {
                            rfq3aa9 = rfq3aa8;
                            c1573AAnYcst = c1573AAnYcstZDWsfFRp;
                            mY3jR6 = mY3jR3;
                        }
                        return coroutine_suspended;
                    }
                    if (i12 == 1) {
                        boolean z14 = c1185AAnYcst.Z$0;
                        mY3jR4 = (p349lb.MY3jR) c1185AAnYcst.L$4;
                        c1573AAnYcst = (p405n6.AAnYcst.C1573AAnYcst) c1185AAnYcst.L$3;
                        LNd998w.MY3jR mY3jR19 = (LNd998w.MY3jR) c1185AAnYcst.L$2;
                        p282j6.MY3jR mY3jR20 = (p282j6.MY3jR) c1185AAnYcst.L$1;
                        rfq3aa9 = (p466p6.RFQ3AA8) c1185AAnYcst.L$0;
                        ResultKt.throwOnFailure(objIvfTYNl);
                        mY3jR6 = mY3jR19;
                        mY3jR5 = mY3jR20;
                        z11 = z14;
                    } else {
                        if (i12 == 2) {
                            i10 = c1185AAnYcst.I$0;
                            boolean z15 = c1185AAnYcst.Z$0;
                            arrayList4 = (ArrayList) c1185AAnYcst.L$5;
                            mY3jR10 = (p349lb.MY3jR) c1185AAnYcst.L$4;
                            p405n6.AAnYcst.C1573AAnYcst c1573AAnYcst4 = (p405n6.AAnYcst.C1573AAnYcst) c1185AAnYcst.L$3;
                            LNd998w.MY3jR mY3jR21 = (LNd998w.MY3jR) c1185AAnYcst.L$2;
                            mY3jR11 = (p282j6.MY3jR) c1185AAnYcst.L$1;
                            rfq3aa9 = (p466p6.RFQ3AA8) c1185AAnYcst.L$0;
                            try {
                                try {
                                    ResultKt.throwOnFailure(objIvfTYNl);
                                    z11 = z15;
                                    c1573AAnYcst2 = c1573AAnYcst4;
                                    str2 = "bankPushEventList";
                                    str = "normalEventList";
                                    c1185AAnYcst4 = c1185AAnYcst;
                                    mY3jR12 = mY3jR21;
                                    zBooleanValue = ((Boolean) objIvfTYNl).booleanValue();
                                    c1573AAnYcst2.oZ7qYn("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR12) + ") SignalSDKLog - >>>>noramalEvent : upload : " + zBooleanValue, new Object[0]);
                                    if (!zBooleanValue) {
                                        Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                                        mY3jR10.dUI84(null);
                                        return boolBoxBoolean;
                                    }
                                    mY3jR13 = mY3jR12;
                                    c1573AAnYcst3 = c1573AAnYcst2;
                                    c1185AAnYcst5 = c1185AAnYcst4;
                                    z12 = z11;
                                    if (arrayList4 != null) {
                                        if (arrayList4.isEmpty()) {
                                            c1573AAnYcst3.oZ7qYn(">>>>>bankPushEventList inside if" + arrayList4, new Object[0]);
                                            AAnYcst aAnYcst2 = eszJ2B0a;
                                            c1185AAnYcst5.L$0 = rfq3aa9;
                                            c1185AAnYcst5.L$1 = mY3jR11;
                                            c1185AAnYcst5.L$2 = mY3jR13;
                                            c1185AAnYcst5.L$3 = c1573AAnYcst3;
                                            c1185AAnYcst5.L$4 = mY3jR10;
                                            c1185AAnYcst5.L$5 = null;
                                            c1185AAnYcst5.Z$0 = z12;
                                            c1185AAnYcst5.I$0 = i10;
                                            c1185AAnYcst5.label = 3;
                                            mY3jR14 = mY3jR13;
                                            c1185AAnYcst6 = c1185AAnYcst5;
                                            rfq3aa10 = rfq3aa9;
                                            mY3jR15 = mY3jR11;
                                            objIvfTYNl = aAnYcst2.ivfTYNl(mY3jR14, rfq3aa10, arrayList4, mY3jR15, false, false, true, c1185AAnYcst6);
                                            if (objIvfTYNl != coroutine_suspended) {
                                                c1573AAnYcst2 = c1573AAnYcst3;
                                                z13 = z12;
                                                mY3jR6 = mY3jR14;
                                                rfq3aa11 = rfq3aa10;
                                                mY3jR16 = mY3jR15;
                                                zBooleanValue2 = ((Boolean) objIvfTYNl).booleanValue();
                                                c1573AAnYcst2.oZ7qYn("bank push Event : upload : " + zBooleanValue2, new Object[0]);
                                                if (!zBooleanValue2) {
                                                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                                                    mY3jR10.dUI84(null);
                                                    return boolBoxBoolean2;
                                                }
                                                p282j6.MY3jR mY3jR22 = mY3jR16;
                                                z11 = z13;
                                                mY3jR9 = mY3jR10;
                                                mY3jR5 = mY3jR22;
                                                mY3jR6 = mY3jR6;
                                                rfq3aa9 = rfq3aa11;
                                                c1185AAnYcst3 = c1185AAnYcst6;
                                                if (mY3jR6 == LNd998w.MY3jR.PUSH_SIGNAL) {
                                                    listEszJ2B0a = mY3jR5.zDWsfFRp(i10);
                                                }
                                                listZDWsfFRp = listEszJ2B0a;
                                                mapEszJ2B0a = p436o6.MY3jR.eszJ2B0a.eszJ2B0a(listZDWsfFRp, rfq3aa9, mY3jR6);
                                                if (mapEszJ2B0a != null) {
                                                    str3 = str;
                                                    arrayList3 = (ArrayList) mapEszJ2B0a.get(str3);
                                                } else {
                                                    str3 = str;
                                                    arrayList3 = null;
                                                }
                                                if (mapEszJ2B0a != null) {
                                                    str4 = str2;
                                                    arrayList4 = (ArrayList) mapEszJ2B0a.get(str4);
                                                } else {
                                                    str4 = str2;
                                                    arrayList4 = null;
                                                }
                                                str6 = str3;
                                                str5 = str4;
                                                list = listZDWsfFRp;
                                                if (list != null) {
                                                    c1185AAnYcst7 = c1185AAnYcst3;
                                                    mY3jR6 = mY3jR6;
                                                    aAnYcst = eszJ2B0a;
                                                    mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                                    c1185AAnYcst7.L$0 = mY3jR6;
                                                    c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                                    c1185AAnYcst7.L$2 = mY3jR9;
                                                    c1185AAnYcst7.L$3 = null;
                                                    c1185AAnYcst7.L$4 = null;
                                                    c1185AAnYcst7.L$5 = null;
                                                    c1185AAnYcst7.label = 4;
                                                    if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                                        mY3jR8 = mY3jR9;
                                                        c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                                        Boolean boolBoxBoolean3 = Boxing.boxBoolean(true);
                                                        mY3jR8.dUI84(null);
                                                        return boolBoxBoolean3;
                                                    }
                                                } else {
                                                    c1185AAnYcst7 = c1185AAnYcst3;
                                                    mY3jR6 = mY3jR6;
                                                    aAnYcst = eszJ2B0a;
                                                    mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                                    c1185AAnYcst7.L$0 = mY3jR6;
                                                    c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                                    c1185AAnYcst7.L$2 = mY3jR9;
                                                    c1185AAnYcst7.L$3 = null;
                                                    c1185AAnYcst7.L$4 = null;
                                                    c1185AAnYcst7.L$5 = null;
                                                    c1185AAnYcst7.label = 4;
                                                    if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                                        mY3jR8 = mY3jR9;
                                                        c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                                        Boolean boolBoxBoolean4 = Boxing.boxBoolean(true);
                                                        mY3jR8.dUI84(null);
                                                        return boolBoxBoolean4;
                                                    }
                                                }
                                                c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - DoNotRetryException", new Object[0]);
                                                throw new p344l6.MY3jR(e.getMessage());
                                            }
                                            return coroutine_suspended;
                                        }
                                    }
                                    c1185AAnYcst6 = c1185AAnYcst5;
                                    z11 = z12;
                                    mY3jR6 = mY3jR13;
                                    rfq3aa9 = rfq3aa9;
                                    c1573AAnYcst2 = c1573AAnYcst3;
                                    mY3jR9 = mY3jR10;
                                    mY3jR5 = mY3jR11;
                                    c1185AAnYcst3 = c1185AAnYcst6;
                                    if (mY3jR6 == LNd998w.MY3jR.PUSH_SIGNAL) {
                                        listEszJ2B0a = mY3jR5.zDWsfFRp(i10);
                                    }
                                    listZDWsfFRp = listEszJ2B0a;
                                    mapEszJ2B0a = p436o6.MY3jR.eszJ2B0a.eszJ2B0a(listZDWsfFRp, rfq3aa9, mY3jR6);
                                    if (mapEszJ2B0a != null) {
                                        str3 = str;
                                        arrayList3 = (ArrayList) mapEszJ2B0a.get(str3);
                                    } else {
                                        str3 = str;
                                        arrayList3 = null;
                                    }
                                    if (mapEszJ2B0a != null) {
                                        str4 = str2;
                                        arrayList4 = (ArrayList) mapEszJ2B0a.get(str4);
                                    } else {
                                        str4 = str2;
                                        arrayList4 = null;
                                    }
                                    str6 = str3;
                                    str5 = str4;
                                    list = listZDWsfFRp;
                                    if (list != null) {
                                        c1185AAnYcst7 = c1185AAnYcst3;
                                        mY3jR6 = mY3jR6;
                                        aAnYcst = eszJ2B0a;
                                        mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                        c1185AAnYcst7.L$0 = mY3jR6;
                                        c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                        c1185AAnYcst7.L$2 = mY3jR9;
                                        c1185AAnYcst7.L$3 = null;
                                        c1185AAnYcst7.L$4 = null;
                                        c1185AAnYcst7.L$5 = null;
                                        c1185AAnYcst7.label = 4;
                                        if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                            mY3jR8 = mY3jR9;
                                            c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                            Boolean boolBoxBoolean5 = Boxing.boxBoolean(true);
                                            mY3jR8.dUI84(null);
                                            return boolBoxBoolean5;
                                        }
                                        return coroutine_suspended;
                                    }
                                    c1185AAnYcst7 = c1185AAnYcst3;
                                    mY3jR6 = mY3jR6;
                                    aAnYcst = eszJ2B0a;
                                    mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                    c1185AAnYcst7.L$0 = mY3jR6;
                                    c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                    c1185AAnYcst7.L$2 = mY3jR9;
                                    c1185AAnYcst7.L$3 = null;
                                    c1185AAnYcst7.L$4 = null;
                                    c1185AAnYcst7.L$5 = null;
                                    c1185AAnYcst7.label = 4;
                                    if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                        mY3jR8 = mY3jR9;
                                        c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                        Boolean boolBoxBoolean6 = Boxing.boxBoolean(true);
                                        mY3jR8.dUI84(null);
                                        return boolBoxBoolean6;
                                    }
                                    return coroutine_suspended;
                                } catch (Exception e10) {
                                    e = e10;
                                    mY3jR8 = mY3jR10;
                                    c1573AAnYcst2 = c1573AAnYcst4;
                                    c1573AAnYcst2.eLbhX59K(e);
                                    Boolean boolBoxBoolean7 = Boxing.boxBoolean(true);
                                    mY3jR8.dUI84(null);
                                    return boolBoxBoolean7;
                                } catch (p344l6.MY3jR e11) {
                                    e = e11;
                                    c1573AAnYcst2 = c1573AAnYcst4;
                                    mY3jR6 = mY3jR21;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                coroutine_suspended = mY3jR10;
                                coroutine_suspended.dUI84(null);
                                throw th;
                            }
                            c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - DoNotRetryException", new Object[0]);
                            throw new p344l6.MY3jR(e.getMessage());
                        }
                        if (i12 == 3) {
                            i10 = c1185AAnYcst.I$0;
                            boolean z16 = c1185AAnYcst.Z$0;
                            p349lb.MY3jR mY3jR23 = (p349lb.MY3jR) c1185AAnYcst.L$4;
                            p405n6.AAnYcst.C1573AAnYcst c1573AAnYcst5 = (p405n6.AAnYcst.C1573AAnYcst) c1185AAnYcst.L$3;
                            LNd998w.MY3jR mY3jR24 = (LNd998w.MY3jR) c1185AAnYcst.L$2;
                            mY3jR16 = (p282j6.MY3jR) c1185AAnYcst.L$1;
                            rfq3aa11 = (p466p6.RFQ3AA8) c1185AAnYcst.L$0;
                            try {
                                ResultKt.throwOnFailure(objIvfTYNl);
                                c1185AAnYcst6 = c1185AAnYcst;
                                z13 = z16;
                                str2 = "bankPushEventList";
                                str = "normalEventList";
                                c1573AAnYcst2 = c1573AAnYcst5;
                                mY3jR6 = mY3jR24;
                                mY3jR10 = mY3jR23;
                                try {
                                    zBooleanValue2 = ((Boolean) objIvfTYNl).booleanValue();
                                    c1573AAnYcst2.oZ7qYn("bank push Event : upload : " + zBooleanValue2, new Object[0]);
                                    if (!zBooleanValue2) {
                                        Boolean boolBoxBoolean8 = Boxing.boxBoolean(false);
                                        mY3jR10.dUI84(null);
                                        return boolBoxBoolean8;
                                    }
                                    try {
                                        try {
                                            p282j6.MY3jR mY3jR25 = mY3jR16;
                                            z11 = z13;
                                            mY3jR9 = mY3jR10;
                                            mY3jR5 = mY3jR25;
                                            mY3jR6 = mY3jR6;
                                            rfq3aa9 = rfq3aa11;
                                            c1185AAnYcst3 = c1185AAnYcst6;
                                            listEszJ2B0a = (mY3jR6 == LNd998w.MY3jR.PUSH_SIGNAL && !z11) ? mY3jR5.eszJ2B0a(i10) : mY3jR5.zDWsfFRp(i10);
                                            listZDWsfFRp = listEszJ2B0a;
                                            mapEszJ2B0a = p436o6.MY3jR.eszJ2B0a.eszJ2B0a(listZDWsfFRp, rfq3aa9, mY3jR6);
                                            if (mapEszJ2B0a != null) {
                                                str3 = str;
                                                arrayList3 = (ArrayList) mapEszJ2B0a.get(str3);
                                            } else {
                                                str3 = str;
                                                arrayList3 = null;
                                            }
                                            if (mapEszJ2B0a != null) {
                                                str4 = str2;
                                                arrayList4 = (ArrayList) mapEszJ2B0a.get(str4);
                                            } else {
                                                str4 = str2;
                                                arrayList4 = null;
                                            }
                                            str6 = str3;
                                            str5 = str4;
                                            list = listZDWsfFRp;
                                            if (list != null || list.isEmpty()) {
                                                c1185AAnYcst7 = c1185AAnYcst3;
                                                mY3jR6 = mY3jR6;
                                                try {
                                                    aAnYcst = eszJ2B0a;
                                                    mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                                    c1185AAnYcst7.L$0 = mY3jR6;
                                                    c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                                    c1185AAnYcst7.L$2 = mY3jR9;
                                                    c1185AAnYcst7.L$3 = null;
                                                    c1185AAnYcst7.L$4 = null;
                                                    c1185AAnYcst7.L$5 = null;
                                                    c1185AAnYcst7.label = 4;
                                                    if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                                        mY3jR8 = mY3jR9;
                                                        c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                                        Boolean boolBoxBoolean9 = Boxing.boxBoolean(true);
                                                        mY3jR8.dUI84(null);
                                                        return boolBoxBoolean9;
                                                    }
                                                    return coroutine_suspended;
                                                } catch (p344l6.MY3jR e12) {
                                                    e = e12;
                                                    c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - DoNotRetryException", new Object[0]);
                                                    throw new p344l6.MY3jR(e.getMessage());
                                                }
                                            }
                                            LNd998w lNd998w2 = LNd998w.eszJ2B0a;
                                            String strELbhX59K = lNd998w2.eLbhX59K(mY3jR6);
                                            int size = listZDWsfFRp.size();
                                            str2 = str5;
                                            StringBuilder sb2 = new StringBuilder();
                                            str = str6;
                                            sb2.append(" (");
                                            sb2.append(strELbhX59K);
                                            sb2.append(") SignalSDKLog - event upload start with event list size : ");
                                            sb2.append(size);
                                            c1573AAnYcst2.oZ7qYn(sb2.toString(), new Object[0]);
                                            c1573AAnYcst2.eszJ2B0a("(" + lNd998w2.eLbhX59K(mY3jR6) + ") SignalSDKLog - Batch Size from Config : " + rfq3aa9.getUploadBatchSize() + " & Batch Size Constant : " + lNd998w2.zDWsfFRp(), new Object[0]);
                                            if (arrayList3 != null && !arrayList3.isEmpty() && arrayList3.size() > 0) {
                                                try {
                                                    AAnYcst aAnYcst3 = eszJ2B0a;
                                                    c1185AAnYcst3.L$0 = rfq3aa9;
                                                    c1185AAnYcst3.L$1 = mY3jR5;
                                                    c1185AAnYcst3.L$2 = mY3jR6;
                                                    c1185AAnYcst3.L$3 = c1573AAnYcst2;
                                                    c1185AAnYcst3.L$4 = mY3jR9;
                                                    c1185AAnYcst3.L$5 = arrayList4;
                                                    c1185AAnYcst3.Z$0 = z11;
                                                    c1185AAnYcst3.I$0 = i10;
                                                    c1185AAnYcst3.label = 2;
                                                    mY3jR18 = mY3jR6;
                                                    C1185AAnYcst c1185AAnYcst8 = c1185AAnYcst3;
                                                    p282j6.MY3jR mY3jR26 = mY3jR5;
                                                    objIvfTYNl = osx7Pl0E(aAnYcst3, mY3jR18, rfq3aa9, arrayList3, mY3jR26, false, false, false, c1185AAnYcst8, 64, null);
                                                    mY3jR12 = mY3jR18;
                                                    c1185AAnYcst4 = c1185AAnYcst8;
                                                    if (objIvfTYNl != coroutine_suspended) {
                                                        mY3jR10 = mY3jR9;
                                                        mY3jR11 = mY3jR26;
                                                        zBooleanValue = ((Boolean) objIvfTYNl).booleanValue();
                                                        c1573AAnYcst2.oZ7qYn("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR12) + ") SignalSDKLog - >>>>noramalEvent : upload : " + zBooleanValue, new Object[0]);
                                                        if (!zBooleanValue) {
                                                            Boolean boolBoxBoolean10 = Boxing.boxBoolean(false);
                                                            mY3jR10.dUI84(null);
                                                            return boolBoxBoolean10;
                                                        }
                                                        mY3jR13 = mY3jR12;
                                                        c1573AAnYcst3 = c1573AAnYcst2;
                                                        c1185AAnYcst5 = c1185AAnYcst4;
                                                        z12 = z11;
                                                        if (arrayList4 != null) {
                                                            try {
                                                                try {
                                                                    if (arrayList4.isEmpty() && arrayList4.size() > 0) {
                                                                        try {
                                                                            c1573AAnYcst3.oZ7qYn(">>>>>bankPushEventList inside if" + arrayList4, new Object[0]);
                                                                            AAnYcst aAnYcst4 = eszJ2B0a;
                                                                            c1185AAnYcst5.L$0 = rfq3aa9;
                                                                            c1185AAnYcst5.L$1 = mY3jR11;
                                                                            c1185AAnYcst5.L$2 = mY3jR13;
                                                                            c1185AAnYcst5.L$3 = c1573AAnYcst3;
                                                                            c1185AAnYcst5.L$4 = mY3jR10;
                                                                            c1185AAnYcst5.L$5 = null;
                                                                            c1185AAnYcst5.Z$0 = z12;
                                                                            c1185AAnYcst5.I$0 = i10;
                                                                            c1185AAnYcst5.label = 3;
                                                                            mY3jR14 = mY3jR13;
                                                                            c1185AAnYcst6 = c1185AAnYcst5;
                                                                            rfq3aa10 = rfq3aa9;
                                                                            mY3jR15 = mY3jR11;
                                                                            objIvfTYNl = aAnYcst4.ivfTYNl(mY3jR14, rfq3aa10, arrayList4, mY3jR15, false, false, true, c1185AAnYcst6);
                                                                            if (objIvfTYNl != coroutine_suspended) {
                                                                                c1573AAnYcst2 = c1573AAnYcst3;
                                                                                z13 = z12;
                                                                                mY3jR6 = mY3jR14;
                                                                                rfq3aa11 = rfq3aa10;
                                                                                mY3jR16 = mY3jR15;
                                                                                zBooleanValue2 = ((Boolean) objIvfTYNl).booleanValue();
                                                                                c1573AAnYcst2.oZ7qYn("bank push Event : upload : " + zBooleanValue2, new Object[0]);
                                                                                if (!zBooleanValue2) {
                                                                                    Boolean boolBoxBoolean11 = Boxing.boxBoolean(false);
                                                                                    mY3jR10.dUI84(null);
                                                                                    return boolBoxBoolean11;
                                                                                }
                                                                                p282j6.MY3jR mY3jR27 = mY3jR16;
                                                                                z11 = z13;
                                                                                mY3jR9 = mY3jR10;
                                                                                mY3jR5 = mY3jR27;
                                                                                mY3jR6 = mY3jR6;
                                                                                rfq3aa9 = rfq3aa11;
                                                                                c1185AAnYcst3 = c1185AAnYcst6;
                                                                                if (mY3jR6 == LNd998w.MY3jR.PUSH_SIGNAL) {
                                                                                    listEszJ2B0a = mY3jR5.zDWsfFRp(i10);
                                                                                }
                                                                                listZDWsfFRp = listEszJ2B0a;
                                                                                mapEszJ2B0a = p436o6.MY3jR.eszJ2B0a.eszJ2B0a(listZDWsfFRp, rfq3aa9, mY3jR6);
                                                                                if (mapEszJ2B0a != null) {
                                                                                    str3 = str;
                                                                                    arrayList3 = (ArrayList) mapEszJ2B0a.get(str3);
                                                                                } else {
                                                                                    str3 = str;
                                                                                    arrayList3 = null;
                                                                                }
                                                                                if (mapEszJ2B0a != null) {
                                                                                    str4 = str2;
                                                                                    arrayList4 = (ArrayList) mapEszJ2B0a.get(str4);
                                                                                } else {
                                                                                    str4 = str2;
                                                                                    arrayList4 = null;
                                                                                }
                                                                                str6 = str3;
                                                                                str5 = str4;
                                                                                list = listZDWsfFRp;
                                                                                if (list != null) {
                                                                                    c1185AAnYcst7 = c1185AAnYcst3;
                                                                                    mY3jR6 = mY3jR6;
                                                                                    aAnYcst = eszJ2B0a;
                                                                                    mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                                                                    c1185AAnYcst7.L$0 = mY3jR6;
                                                                                    c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                                                                    c1185AAnYcst7.L$2 = mY3jR9;
                                                                                    c1185AAnYcst7.L$3 = null;
                                                                                    c1185AAnYcst7.L$4 = null;
                                                                                    c1185AAnYcst7.L$5 = null;
                                                                                    c1185AAnYcst7.label = 4;
                                                                                    if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                                                                        mY3jR8 = mY3jR9;
                                                                                        c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                                                                        Boolean boolBoxBoolean12 = Boxing.boxBoolean(true);
                                                                                        mY3jR8.dUI84(null);
                                                                                        return boolBoxBoolean12;
                                                                                    }
                                                                                } else {
                                                                                    c1185AAnYcst7 = c1185AAnYcst3;
                                                                                    mY3jR6 = mY3jR6;
                                                                                    aAnYcst = eszJ2B0a;
                                                                                    mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                                                                    c1185AAnYcst7.L$0 = mY3jR6;
                                                                                    c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                                                                    c1185AAnYcst7.L$2 = mY3jR9;
                                                                                    c1185AAnYcst7.L$3 = null;
                                                                                    c1185AAnYcst7.L$4 = null;
                                                                                    c1185AAnYcst7.L$5 = null;
                                                                                    c1185AAnYcst7.label = 4;
                                                                                    if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                                                                        mY3jR8 = mY3jR9;
                                                                                        c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                                                                        Boolean boolBoxBoolean13 = Boxing.boxBoolean(true);
                                                                                        mY3jR8.dUI84(null);
                                                                                        return boolBoxBoolean13;
                                                                                    }
                                                                                }
                                                                            }
                                                                        } catch (p344l6.MY3jR e13) {
                                                                            e = e13;
                                                                            c1573AAnYcst2 = c1573AAnYcst3;
                                                                            mY3jR6 = mY3jR14;
                                                                            c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - DoNotRetryException", new Object[0]);
                                                                            throw new p344l6.MY3jR(e.getMessage());
                                                                        }
                                                                    }
                                                                } catch (p344l6.MY3jR e14) {
                                                                    e = e14;
                                                                    mY3jR14 = mY3jR13;
                                                                }
                                                            } catch (Exception e15) {
                                                                e = e15;
                                                                c1573AAnYcst2 = c1573AAnYcst3;
                                                                mY3jR8 = mY3jR10;
                                                                c1573AAnYcst2.eLbhX59K(e);
                                                                Boolean boolBoxBoolean14 = Boxing.boxBoolean(true);
                                                                mY3jR8.dUI84(null);
                                                                return boolBoxBoolean14;
                                                            }
                                                        }
                                                        c1185AAnYcst6 = c1185AAnYcst5;
                                                        z11 = z12;
                                                        mY3jR6 = mY3jR13;
                                                        rfq3aa9 = rfq3aa9;
                                                        c1573AAnYcst2 = c1573AAnYcst3;
                                                        mY3jR9 = mY3jR10;
                                                        mY3jR5 = mY3jR11;
                                                        c1185AAnYcst3 = c1185AAnYcst6;
                                                        if (mY3jR6 == LNd998w.MY3jR.PUSH_SIGNAL) {
                                                            listEszJ2B0a = mY3jR5.zDWsfFRp(i10);
                                                        }
                                                        listZDWsfFRp = listEszJ2B0a;
                                                        mapEszJ2B0a = p436o6.MY3jR.eszJ2B0a.eszJ2B0a(listZDWsfFRp, rfq3aa9, mY3jR6);
                                                        if (mapEszJ2B0a != null) {
                                                            str3 = str;
                                                            arrayList3 = (ArrayList) mapEszJ2B0a.get(str3);
                                                        } else {
                                                            str3 = str;
                                                            arrayList3 = null;
                                                        }
                                                        if (mapEszJ2B0a != null) {
                                                            str4 = str2;
                                                            arrayList4 = (ArrayList) mapEszJ2B0a.get(str4);
                                                        } else {
                                                            str4 = str2;
                                                            arrayList4 = null;
                                                        }
                                                        str6 = str3;
                                                        str5 = str4;
                                                        list = listZDWsfFRp;
                                                        if (list != null) {
                                                            c1185AAnYcst7 = c1185AAnYcst3;
                                                            mY3jR6 = mY3jR6;
                                                            aAnYcst = eszJ2B0a;
                                                            mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                                            c1185AAnYcst7.L$0 = mY3jR6;
                                                            c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                                            c1185AAnYcst7.L$2 = mY3jR9;
                                                            c1185AAnYcst7.L$3 = null;
                                                            c1185AAnYcst7.L$4 = null;
                                                            c1185AAnYcst7.L$5 = null;
                                                            c1185AAnYcst7.label = 4;
                                                            if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                                                mY3jR8 = mY3jR9;
                                                                c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                                                Boolean boolBoxBoolean15 = Boxing.boxBoolean(true);
                                                                mY3jR8.dUI84(null);
                                                                return boolBoxBoolean15;
                                                            }
                                                        } else {
                                                            c1185AAnYcst7 = c1185AAnYcst3;
                                                            mY3jR6 = mY3jR6;
                                                            aAnYcst = eszJ2B0a;
                                                            mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                                            c1185AAnYcst7.L$0 = mY3jR6;
                                                            c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                                            c1185AAnYcst7.L$2 = mY3jR9;
                                                            c1185AAnYcst7.L$3 = null;
                                                            c1185AAnYcst7.L$4 = null;
                                                            c1185AAnYcst7.L$5 = null;
                                                            c1185AAnYcst7.label = 4;
                                                            if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                                                mY3jR8 = mY3jR9;
                                                                c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                                                Boolean boolBoxBoolean16 = Boxing.boxBoolean(true);
                                                                mY3jR8.dUI84(null);
                                                                return boolBoxBoolean16;
                                                            }
                                                        }
                                                    }
                                                    return coroutine_suspended;
                                                } catch (p344l6.MY3jR e16) {
                                                    e = e16;
                                                    mY3jR6 = mY3jR18;
                                                    c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - DoNotRetryException", new Object[0]);
                                                    throw new p344l6.MY3jR(e.getMessage());
                                                }
                                            }
                                            c1185AAnYcst4 = c1185AAnYcst3;
                                            p282j6.MY3jR mY3jR28 = mY3jR5;
                                            mY3jR12 = mY3jR6;
                                            mY3jR10 = mY3jR9;
                                            mY3jR11 = mY3jR28;
                                            mY3jR13 = mY3jR12;
                                            c1573AAnYcst3 = c1573AAnYcst2;
                                            c1185AAnYcst5 = c1185AAnYcst4;
                                            z12 = z11;
                                            if (arrayList4 != null) {
                                                if (arrayList4.isEmpty()) {
                                                    c1573AAnYcst3.oZ7qYn(">>>>>bankPushEventList inside if" + arrayList4, new Object[0]);
                                                    AAnYcst aAnYcst5 = eszJ2B0a;
                                                    c1185AAnYcst5.L$0 = rfq3aa9;
                                                    c1185AAnYcst5.L$1 = mY3jR11;
                                                    c1185AAnYcst5.L$2 = mY3jR13;
                                                    c1185AAnYcst5.L$3 = c1573AAnYcst3;
                                                    c1185AAnYcst5.L$4 = mY3jR10;
                                                    c1185AAnYcst5.L$5 = null;
                                                    c1185AAnYcst5.Z$0 = z12;
                                                    c1185AAnYcst5.I$0 = i10;
                                                    c1185AAnYcst5.label = 3;
                                                    mY3jR14 = mY3jR13;
                                                    c1185AAnYcst6 = c1185AAnYcst5;
                                                    rfq3aa10 = rfq3aa9;
                                                    mY3jR15 = mY3jR11;
                                                    objIvfTYNl = aAnYcst5.ivfTYNl(mY3jR14, rfq3aa10, arrayList4, mY3jR15, false, false, true, c1185AAnYcst6);
                                                    if (objIvfTYNl != coroutine_suspended) {
                                                        c1573AAnYcst2 = c1573AAnYcst3;
                                                        z13 = z12;
                                                        mY3jR6 = mY3jR14;
                                                        rfq3aa11 = rfq3aa10;
                                                        mY3jR16 = mY3jR15;
                                                        zBooleanValue2 = ((Boolean) objIvfTYNl).booleanValue();
                                                        c1573AAnYcst2.oZ7qYn("bank push Event : upload : " + zBooleanValue2, new Object[0]);
                                                        if (!zBooleanValue2) {
                                                            Boolean boolBoxBoolean17 = Boxing.boxBoolean(false);
                                                            mY3jR10.dUI84(null);
                                                            return boolBoxBoolean17;
                                                        }
                                                        p282j6.MY3jR mY3jR29 = mY3jR16;
                                                        z11 = z13;
                                                        mY3jR9 = mY3jR10;
                                                        mY3jR5 = mY3jR29;
                                                        mY3jR6 = mY3jR6;
                                                        rfq3aa9 = rfq3aa11;
                                                        c1185AAnYcst3 = c1185AAnYcst6;
                                                        if (mY3jR6 == LNd998w.MY3jR.PUSH_SIGNAL) {
                                                            listEszJ2B0a = mY3jR5.zDWsfFRp(i10);
                                                        }
                                                        listZDWsfFRp = listEszJ2B0a;
                                                        mapEszJ2B0a = p436o6.MY3jR.eszJ2B0a.eszJ2B0a(listZDWsfFRp, rfq3aa9, mY3jR6);
                                                        if (mapEszJ2B0a != null) {
                                                            str3 = str;
                                                            arrayList3 = (ArrayList) mapEszJ2B0a.get(str3);
                                                        } else {
                                                            str3 = str;
                                                            arrayList3 = null;
                                                        }
                                                        if (mapEszJ2B0a != null) {
                                                            str4 = str2;
                                                            arrayList4 = (ArrayList) mapEszJ2B0a.get(str4);
                                                        } else {
                                                            str4 = str2;
                                                            arrayList4 = null;
                                                        }
                                                        str6 = str3;
                                                        str5 = str4;
                                                        list = listZDWsfFRp;
                                                        if (list != null) {
                                                            c1185AAnYcst7 = c1185AAnYcst3;
                                                            mY3jR6 = mY3jR6;
                                                            aAnYcst = eszJ2B0a;
                                                            mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                                            c1185AAnYcst7.L$0 = mY3jR6;
                                                            c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                                            c1185AAnYcst7.L$2 = mY3jR9;
                                                            c1185AAnYcst7.L$3 = null;
                                                            c1185AAnYcst7.L$4 = null;
                                                            c1185AAnYcst7.L$5 = null;
                                                            c1185AAnYcst7.label = 4;
                                                            if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                                                mY3jR8 = mY3jR9;
                                                                c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                                                Boolean boolBoxBoolean18 = Boxing.boxBoolean(true);
                                                                mY3jR8.dUI84(null);
                                                                return boolBoxBoolean18;
                                                            }
                                                        } else {
                                                            c1185AAnYcst7 = c1185AAnYcst3;
                                                            mY3jR6 = mY3jR6;
                                                            aAnYcst = eszJ2B0a;
                                                            mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                                            c1185AAnYcst7.L$0 = mY3jR6;
                                                            c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                                            c1185AAnYcst7.L$2 = mY3jR9;
                                                            c1185AAnYcst7.L$3 = null;
                                                            c1185AAnYcst7.L$4 = null;
                                                            c1185AAnYcst7.L$5 = null;
                                                            c1185AAnYcst7.label = 4;
                                                            if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                                                mY3jR8 = mY3jR9;
                                                                c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                                                Boolean boolBoxBoolean19 = Boxing.boxBoolean(true);
                                                                mY3jR8.dUI84(null);
                                                                return boolBoxBoolean19;
                                                            }
                                                        }
                                                    }
                                                    return coroutine_suspended;
                                                }
                                            }
                                            c1185AAnYcst6 = c1185AAnYcst5;
                                            z11 = z12;
                                            mY3jR6 = mY3jR13;
                                            rfq3aa9 = rfq3aa9;
                                            c1573AAnYcst2 = c1573AAnYcst3;
                                            mY3jR9 = mY3jR10;
                                            mY3jR5 = mY3jR11;
                                            c1185AAnYcst3 = c1185AAnYcst6;
                                            if (mY3jR6 == LNd998w.MY3jR.PUSH_SIGNAL) {
                                                listEszJ2B0a = mY3jR5.zDWsfFRp(i10);
                                            }
                                            listZDWsfFRp = listEszJ2B0a;
                                            mapEszJ2B0a = p436o6.MY3jR.eszJ2B0a.eszJ2B0a(listZDWsfFRp, rfq3aa9, mY3jR6);
                                            if (mapEszJ2B0a != null) {
                                                str3 = str;
                                                arrayList3 = (ArrayList) mapEszJ2B0a.get(str3);
                                            } else {
                                                str3 = str;
                                                arrayList3 = null;
                                            }
                                            if (mapEszJ2B0a != null) {
                                                str4 = str2;
                                                arrayList4 = (ArrayList) mapEszJ2B0a.get(str4);
                                            } else {
                                                str4 = str2;
                                                arrayList4 = null;
                                            }
                                            str6 = str3;
                                            str5 = str4;
                                            list = listZDWsfFRp;
                                            if (list != null) {
                                                c1185AAnYcst7 = c1185AAnYcst3;
                                                mY3jR6 = mY3jR6;
                                                aAnYcst = eszJ2B0a;
                                                mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                                c1185AAnYcst7.L$0 = mY3jR6;
                                                c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                                c1185AAnYcst7.L$2 = mY3jR9;
                                                c1185AAnYcst7.L$3 = null;
                                                c1185AAnYcst7.L$4 = null;
                                                c1185AAnYcst7.L$5 = null;
                                                c1185AAnYcst7.label = 4;
                                                if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                                    mY3jR8 = mY3jR9;
                                                    c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                                    Boolean boolBoxBoolean110 = Boxing.boxBoolean(true);
                                                    mY3jR8.dUI84(null);
                                                    return boolBoxBoolean110;
                                                }
                                                return coroutine_suspended;
                                            }
                                            c1185AAnYcst7 = c1185AAnYcst3;
                                            mY3jR6 = mY3jR6;
                                            aAnYcst = eszJ2B0a;
                                            mY3jR17 = LNd998w.MY3jR.SIGNAL;
                                            c1185AAnYcst7.L$0 = mY3jR6;
                                            c1185AAnYcst7.L$1 = c1573AAnYcst2;
                                            c1185AAnYcst7.L$2 = mY3jR9;
                                            c1185AAnYcst7.L$3 = null;
                                            c1185AAnYcst7.L$4 = null;
                                            c1185AAnYcst7.L$5 = null;
                                            c1185AAnYcst7.label = 4;
                                            if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                                                mY3jR8 = mY3jR9;
                                                c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                                Boolean boolBoxBoolean111 = Boxing.boxBoolean(true);
                                                mY3jR8.dUI84(null);
                                                return boolBoxBoolean111;
                                            }
                                            return coroutine_suspended;
                                        } catch (Exception e17) {
                                            e = e17;
                                            mY3jR8 = mY3jR9;
                                            c1573AAnYcst2.eLbhX59K(e);
                                            Boolean boolBoxBoolean112 = Boxing.boxBoolean(true);
                                            mY3jR8.dUI84(null);
                                            return boolBoxBoolean112;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            coroutine_suspended = mY3jR9;
                                            coroutine_suspended.dUI84(null);
                                            throw th;
                                        }
                                    } catch (p344l6.MY3jR e18) {
                                        e = e18;
                                        mY3jR6 = mY3jR6;
                                        c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - DoNotRetryException", new Object[0]);
                                        throw new p344l6.MY3jR(e.getMessage());
                                    }
                                    c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - DoNotRetryException", new Object[0]);
                                    throw new p344l6.MY3jR(e.getMessage());
                                } catch (Exception e19) {
                                    e = e19;
                                    mY3jR8 = mY3jR10;
                                    c1573AAnYcst2.eLbhX59K(e);
                                    Boolean boolBoxBoolean113 = Boxing.boxBoolean(true);
                                    mY3jR8.dUI84(null);
                                    return boolBoxBoolean113;
                                } catch (p344l6.MY3jR e20) {
                                    e = e20;
                                }
                            } catch (Exception e21) {
                                e = e21;
                                c1573AAnYcst2 = c1573AAnYcst5;
                                mY3jR8 = mY3jR23;
                                c1573AAnYcst2.eLbhX59K(e);
                                Boolean boolBoxBoolean114 = Boxing.boxBoolean(true);
                                mY3jR8.dUI84(null);
                                return boolBoxBoolean114;
                            } catch (p344l6.MY3jR e22) {
                                e = e22;
                                c1573AAnYcst2 = c1573AAnYcst5;
                                mY3jR6 = mY3jR24;
                            } catch (Throwable th4) {
                                th = th4;
                                coroutine_suspended = mY3jR23;
                                coroutine_suspended.dUI84(null);
                                throw th;
                            }
                        } else {
                            if (i12 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mY3jR8 = (p349lb.MY3jR) c1185AAnYcst.L$2;
                            c1573AAnYcst2 = (p405n6.AAnYcst.C1573AAnYcst) c1185AAnYcst.L$1;
                            mY3jR6 = (LNd998w.MY3jR) c1185AAnYcst.L$0;
                            try {
                                ResultKt.throwOnFailure(objIvfTYNl);
                                c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                                Boolean boolBoxBoolean115 = Boxing.boxBoolean(true);
                                mY3jR8.dUI84(null);
                                return boolBoxBoolean115;
                            } catch (Exception e23) {
                                e = e23;
                                c1573AAnYcst2.eLbhX59K(e);
                                Boolean boolBoxBoolean116 = Boxing.boxBoolean(true);
                                mY3jR8.dUI84(null);
                                return boolBoxBoolean116;
                            } catch (p344l6.MY3jR e24) {
                                e = e24;
                            }
                        }
                    }
                    ArrayList arrayList5 = arrayList;
                    c1573AAnYcst.oZ7qYn("(" + lNd998w.eLbhX59K(mY3jR6) + ") SignalSDKLog - >>>>>normalEventList " + arrayList, new Object[0]);
                    c1573AAnYcst.oZ7qYn("(" + lNd998w.eLbhX59K(mY3jR6) + ") SignalSDKLog - >>>>>bankPushEventList " + arrayList2, new Object[0]);
                    mY3jR9 = mY3jR7;
                    arrayList3 = arrayList5;
                    c1573AAnYcst2 = c1573AAnYcst;
                    i10 = iIntValue;
                    arrayList4 = arrayList2;
                    c1185AAnYcst3 = c1185AAnYcst2;
                    list = listZDWsfFRp;
                    if (list != null) {
                        c1185AAnYcst7 = c1185AAnYcst3;
                        mY3jR6 = mY3jR6;
                        aAnYcst = eszJ2B0a;
                        mY3jR17 = LNd998w.MY3jR.SIGNAL;
                        c1185AAnYcst7.L$0 = mY3jR6;
                        c1185AAnYcst7.L$1 = c1573AAnYcst2;
                        c1185AAnYcst7.L$2 = mY3jR9;
                        c1185AAnYcst7.L$3 = null;
                        c1185AAnYcst7.L$4 = null;
                        c1185AAnYcst7.L$5 = null;
                        c1185AAnYcst7.label = 4;
                        if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                            mY3jR8 = mY3jR9;
                            c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                            Boolean boolBoxBoolean117 = Boxing.boxBoolean(true);
                            mY3jR8.dUI84(null);
                            return boolBoxBoolean117;
                        }
                        return coroutine_suspended;
                    }
                    c1185AAnYcst7 = c1185AAnYcst3;
                    mY3jR6 = mY3jR6;
                    aAnYcst = eszJ2B0a;
                    mY3jR17 = LNd998w.MY3jR.SIGNAL;
                    c1185AAnYcst7.L$0 = mY3jR6;
                    c1185AAnYcst7.L$1 = c1573AAnYcst2;
                    c1185AAnYcst7.L$2 = mY3jR9;
                    c1185AAnYcst7.L$3 = null;
                    c1185AAnYcst7.L$4 = null;
                    c1185AAnYcst7.L$5 = null;
                    c1185AAnYcst7.label = 4;
                    if (aAnYcst.eLbhX59K(rfq3aa9, z11, mY3jR17, c1185AAnYcst7) != coroutine_suspended) {
                        mY3jR8 = mY3jR9;
                        c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - All Upload complete successfully", new Object[0]);
                        Boolean boolBoxBoolean118 = Boxing.boxBoolean(true);
                        mY3jR8.dUI84(null);
                        return boolBoxBoolean118;
                    }
                    return coroutine_suspended;
                } catch (Exception e25) {
                    e = e25;
                    mY3jR8 = mY3jR7;
                    c1573AAnYcst2 = c1573AAnYcst;
                    c1573AAnYcst2.eLbhX59K(e);
                    Boolean boolBoxBoolean119 = Boxing.boxBoolean(true);
                    mY3jR8.dUI84(null);
                    return boolBoxBoolean119;
                } catch (p344l6.MY3jR e26) {
                    e = e26;
                    c1573AAnYcst2 = c1573AAnYcst;
                } catch (Throwable th5) {
                    th = th5;
                    coroutine_suspended = mY3jR7;
                    coroutine_suspended.dUI84(null);
                    throw th;
                }
                LNd998w.MY3jR mY3jR30 = LNd998w.MY3jR.PUSH_SIGNAL;
                if (mY3jR6 == mY3jR30) {
                    try {
                        Integer uploadBatchSize = rfq3aa9.getUploadBatchSize();
                        iIntValue = uploadBatchSize != null ? uploadBatchSize.intValue() : LNd998w.eszJ2B0a.zDWsfFRp();
                    } catch (Exception e27) {
                        e = e27;
                        mY3jR8 = mY3jR4;
                        c1573AAnYcst2 = c1573AAnYcst;
                        c1573AAnYcst2.eLbhX59K(e);
                        Boolean boolBoxBoolean1110 = Boxing.boxBoolean(true);
                        mY3jR8.dUI84(null);
                        return boolBoxBoolean1110;
                    } catch (p344l6.MY3jR e28) {
                        e = e28;
                        c1573AAnYcst2 = c1573AAnYcst;
                    } catch (Throwable th6) {
                        th = th6;
                        coroutine_suspended = mY3jR4;
                        coroutine_suspended.dUI84(null);
                        throw th;
                    }
                } else {
                    iIntValue = LNd998w.eszJ2B0a.zDWsfFRp();
                }
                listZDWsfFRp = (mY3jR6 == mY3jR30 || z11) ? mY3jR5.zDWsfFRp(iIntValue) : mY3jR5.eszJ2B0a(iIntValue);
                List list2 = listZDWsfFRp;
                if (list2 == null || list2.isEmpty()) {
                    c1185AAnYcst2 = c1185AAnYcst;
                    c1573AAnYcst.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - No Signal events to upload. Ending task. check for bank event", new Object[0]);
                    if (mY3jR6 == mY3jR30) {
                        com.paytm.paicommon.util.LNd998w.eszJ2B0a.aXYSYCVY("Ocl Event count Zero for this performTask", mY3jR6, "");
                    }
                } else {
                    c1185AAnYcst2 = c1185AAnYcst;
                }
                lNd998w = LNd998w.eszJ2B0a;
                c1573AAnYcst.oZ7qYn("(" + lNd998w.eLbhX59K(mY3jR6) + ") SignalSDKLog - >>>>event upload start oclEvents" + listZDWsfFRp, new Object[0]);
                Map mapEszJ2B0a2 = p436o6.MY3jR.eszJ2B0a.eszJ2B0a(listZDWsfFRp, rfq3aa9, mY3jR6);
                arrayList = mapEszJ2B0a2 != null ? (ArrayList) mapEszJ2B0a2.get("normalEventList") : null;
                arrayList2 = mapEszJ2B0a2 != null ? (ArrayList) mapEszJ2B0a2.get("bankPushEventList") : null;
                mY3jR7 = mY3jR4;
            } catch (Exception e29) {
                e = e29;
                mY3jR7 = mY3jR4;
            } catch (p344l6.MY3jR e30) {
                e = e30;
                mY3jR7 = mY3jR4;
            } catch (Throwable th7) {
                th = th7;
                mY3jR7 = mY3jR4;
            }
            c1573AAnYcst2.eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR6) + ") SignalSDKLog - DoNotRetryException", new Object[0]);
            throw new p344l6.MY3jR(e.getMessage());
        } catch (Throwable th8) {
            th = th8;
        }
    }
}
