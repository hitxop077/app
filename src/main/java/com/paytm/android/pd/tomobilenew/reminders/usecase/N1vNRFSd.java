package com.paytm.android.pd.tomobilenew.reminders.usecase;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import p554s4.ReminderPaginationData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements LNd998w {
    public final JmXmcSi aXYSYCVY;
    public boolean dUI84;
    public final G3.MY3jR eLbhX59K;
    public final com.paytm.android.pd.common.repo.MY3jR eszJ2B0a;
    public final Bv3FS ivfTYNl;
    public boolean oZ7qYn;
    public final NUIvmoc osx7Pl0E;
    public boolean rjljd6i;
    public final K3.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.osx7Pl0E(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.ivfTYNl(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.eszJ2B0a(null, null, this);
        }
    }

    public N1vNRFSd(com.paytm.android.pd.common.repo.MY3jR repo, JmXmcSi syncRemindersWithComs, G3.MY3jR analyticsManager, K3.MY3jR prefs, Bv3FS publishReminderData, NUIvmoc removeRemindersFromHome) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(syncRemindersWithComs, "syncRemindersWithComs");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(publishReminderData, "publishReminderData");
        Intrinsics.checkNotNullParameter(removeRemindersFromHome, "removeRemindersFromHome");
        this.eszJ2B0a = repo;
        this.aXYSYCVY = syncRemindersWithComs;
        this.eLbhX59K = analyticsManager;
        this.zDWsfFRp = prefs;
        this.ivfTYNl = publishReminderData;
        this.osx7Pl0E = removeRemindersFromHome;
    }

    public final boolean dUI84(JSONArray jSONArray) {
        if (jSONArray.length() < 2) {
            return false;
        }
        int length = jSONArray.length();
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < length; i10++) {
            int iOptInt = jSONArray.optInt(i10);
            if (iOptInt == 1) {
                z10 = true;
            } else if (iOptInt == 2) {
                z11 = true;
            }
            if (z10 && z11) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.paytm.android.pd.tomobilenew.reminders.usecase.LNd998w
    public Object eszJ2B0a(JSONArray jSONArray, String str, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        Object objZPJpxWz;
        N1vNRFSd n1vNRFSd;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        Object obj = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa9.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z10 = false;
            Iterable iterableUntil = RangesKt.until(0, jSONArray.length());
            if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                Iterator it2 = iterableUntil.iterator();
                while (it2.hasNext()) {
                    if (jSONArray.optInt(((IntIterator) it2).nextInt()) == 2) {
                        z10 = true;
                        break;
                    }
                }
            }
            this.oZ7qYn = z10;
            this.rjljd6i = dUI84(jSONArray);
            com.paytm.android.pd.common.repo.MY3jR mY3jR = this.eszJ2B0a;
            rfq3aa9.L$0 = this;
            rfq3aa9.L$1 = jSONArray;
            rfq3aa9.L$2 = str;
            rfq3aa9.label = 1;
            objZPJpxWz = mY3jR.zPJpxWz("reminder_pagination_cache", rfq3aa9);
            if (objZPJpxWz != coroutine_suspended) {
                n1vNRFSd = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        str = (String) rfq3aa9.L$2;
        jSONArray = (JSONArray) rfq3aa9.L$1;
        n1vNRFSd = (N1vNRFSd) rfq3aa9.L$0;
        ResultKt.throwOnFailure(obj);
        objZPJpxWz = ((Result) obj).getValue();
        JSONArray jSONArray2 = jSONArray;
        String str2 = str;
        if (Result.m435isFailureimpl(objZPJpxWz)) {
            objZPJpxWz = null;
        }
        com.paytm.android.pd.common.repo.MY3jR mY3jR2 = n1vNRFSd.eszJ2B0a;
        JmXmcSi jmXmcSi = n1vNRFSd.aXYSYCVY;
        Bv3FS bv3FS = n1vNRFSd.ivfTYNl;
        NUIvmoc nUIvmoc = n1vNRFSd.osx7Pl0E;
        rfq3aa9.L$0 = null;
        rfq3aa9.L$1 = null;
        rfq3aa9.L$2 = null;
        rfq3aa9.label = 2;
        Object objZDWsfFRp = n1vNRFSd.zDWsfFRp((ReminderPaginationData) objZPJpxWz, mY3jR2, jmXmcSi, bv3FS, nUIvmoc, jSONArray2, str2, rfq3aa9);
        return objZDWsfFRp == coroutine_suspended ? coroutine_suspended : objZDWsfFRp;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02fa A[Catch: Exception -> 0x0046, TryCatch #8 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x032b, B:119:0x0348, B:121:0x0357, B:123:0x035d, B:125:0x0363, B:127:0x0372, B:129:0x0378, B:131:0x037e, B:133:0x0389, B:136:0x0394, B:104:0x02d9, B:106:0x02eb, B:108:0x02fa, B:110:0x0300, B:113:0x0308, B:45:0x0125, B:84:0x0263, B:86:0x0267, B:78:0x023e), top: B:220:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0305  */
    /* JADX WARN: Code duplicated, block: B:113:0x0308 A[Catch: Exception -> 0x0046, TryCatch #8 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x032b, B:119:0x0348, B:121:0x0357, B:123:0x035d, B:125:0x0363, B:127:0x0372, B:129:0x0378, B:131:0x037e, B:133:0x0389, B:136:0x0394, B:104:0x02d9, B:106:0x02eb, B:108:0x02fa, B:110:0x0300, B:113:0x0308, B:45:0x0125, B:84:0x0263, B:86:0x0267, B:78:0x023e), top: B:220:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0327  */
    /* JADX WARN: Code duplicated, block: B:116:0x0329  */
    /* JADX WARN: Code duplicated, block: B:118:0x0346  */
    /* JADX WARN: Code duplicated, block: B:121:0x0357 A[Catch: Exception -> 0x0046, TryCatch #8 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x032b, B:119:0x0348, B:121:0x0357, B:123:0x035d, B:125:0x0363, B:127:0x0372, B:129:0x0378, B:131:0x037e, B:133:0x0389, B:136:0x0394, B:104:0x02d9, B:106:0x02eb, B:108:0x02fa, B:110:0x0300, B:113:0x0308, B:45:0x0125, B:84:0x0263, B:86:0x0267, B:78:0x023e), top: B:220:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0362  */
    /* JADX WARN: Code duplicated, block: B:127:0x0372 A[Catch: Exception -> 0x0046, TryCatch #8 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x032b, B:119:0x0348, B:121:0x0357, B:123:0x035d, B:125:0x0363, B:127:0x0372, B:129:0x0378, B:131:0x037e, B:133:0x0389, B:136:0x0394, B:104:0x02d9, B:106:0x02eb, B:108:0x02fa, B:110:0x0300, B:113:0x0308, B:45:0x0125, B:84:0x0263, B:86:0x0267, B:78:0x023e), top: B:220:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:130:0x037d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0389 A[Catch: Exception -> 0x0046, TryCatch #8 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x032b, B:119:0x0348, B:121:0x0357, B:123:0x035d, B:125:0x0363, B:127:0x0372, B:129:0x0378, B:131:0x037e, B:133:0x0389, B:136:0x0394, B:104:0x02d9, B:106:0x02eb, B:108:0x02fa, B:110:0x0300, B:113:0x0308, B:45:0x0125, B:84:0x0263, B:86:0x0267, B:78:0x023e), top: B:220:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:135:0x038f  */
    /* JADX WARN: Code duplicated, block: B:147:0x03d8 A[Catch: Exception -> 0x03bd, TryCatch #4 {Exception -> 0x03bd, blocks: (B:187:0x04c7, B:184:0x04b7, B:179:0x049f, B:181:0x04a3, B:171:0x0479, B:138:0x039e, B:139:0x03a9, B:141:0x03af, B:144:0x03c0, B:145:0x03c8, B:147:0x03d8, B:149:0x03de, B:151:0x03e4, B:153:0x03e9, B:156:0x03f0, B:157:0x0401, B:159:0x0407, B:160:0x0415, B:161:0x041d), top: B:212:0x039e }] */
    /* JADX WARN: Code duplicated, block: B:150:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:153:0x03e9 A[Catch: Exception -> 0x03bd, TryCatch #4 {Exception -> 0x03bd, blocks: (B:187:0x04c7, B:184:0x04b7, B:179:0x049f, B:181:0x04a3, B:171:0x0479, B:138:0x039e, B:139:0x03a9, B:141:0x03af, B:144:0x03c0, B:145:0x03c8, B:147:0x03d8, B:149:0x03de, B:151:0x03e4, B:153:0x03e9, B:156:0x03f0, B:157:0x0401, B:159:0x0407, B:160:0x0415, B:161:0x041d), top: B:212:0x039e }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0407 A[Catch: Exception -> 0x03bd, LOOP:1: B:157:0x0401->B:159:0x0407, LOOP_END, TryCatch #4 {Exception -> 0x03bd, blocks: (B:187:0x04c7, B:184:0x04b7, B:179:0x049f, B:181:0x04a3, B:171:0x0479, B:138:0x039e, B:139:0x03a9, B:141:0x03af, B:144:0x03c0, B:145:0x03c8, B:147:0x03d8, B:149:0x03de, B:151:0x03e4, B:153:0x03e9, B:156:0x03f0, B:157:0x0401, B:159:0x0407, B:160:0x0415, B:161:0x041d), top: B:212:0x039e }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0443  */
    /* JADX WARN: Code duplicated, block: B:167:0x0455 A[Catch: Exception -> 0x047c, TRY_LEAVE, TryCatch #6 {Exception -> 0x047c, blocks: (B:165:0x044b, B:167:0x0455, B:175:0x047f), top: B:216:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0478  */
    /* JADX WARN: Code duplicated, block: B:175:0x047f A[Catch: Exception -> 0x047c, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x047c, blocks: (B:165:0x044b, B:167:0x0455, B:175:0x047f), top: B:216:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:178:0x049d  */
    /* JADX WARN: Code duplicated, block: B:181:0x04a3 A[Catch: Exception -> 0x03bd, TryCatch #4 {Exception -> 0x03bd, blocks: (B:187:0x04c7, B:184:0x04b7, B:179:0x049f, B:181:0x04a3, B:171:0x0479, B:138:0x039e, B:139:0x03a9, B:141:0x03af, B:144:0x03c0, B:145:0x03c8, B:147:0x03d8, B:149:0x03de, B:151:0x03e4, B:153:0x03e9, B:156:0x03f0, B:157:0x0401, B:159:0x0407, B:160:0x0415, B:161:0x041d), top: B:212:0x039e }] */
    /* JADX WARN: Code duplicated, block: B:183:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:184:0x04b7 A[Catch: Exception -> 0x03bd, PHI: r0 r2 r4 r6 r17
  0x04b7: PHI (r0v86 com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc) = 
  (r0v82 com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc)
  (r0v89 com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc)
 binds: [B:182:0x04b4, B:20:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x04b7: PHI (r2v63 ??) = (r2v68 ??), (r2v69 ??) binds: [B:182:0x04b4, B:20:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x04b7: PHI (r4v39 java.util.Date) = (r4v38 java.util.Date), (r4v40 java.util.Date) binds: [B:182:0x04b4, B:20:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x04b7: PHI (r6v36 ??) = (r6v39 ??), (r6v40 ??) binds: [B:182:0x04b4, B:20:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x04b7: PHI (r17v20 java.lang.String) = (r17v16 java.lang.String), (r17v21 java.lang.String) binds: [B:182:0x04b4, B:20:0x0056] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {Exception -> 0x03bd, blocks: (B:187:0x04c7, B:184:0x04b7, B:179:0x049f, B:181:0x04a3, B:171:0x0479, B:138:0x039e, B:139:0x03a9, B:141:0x03af, B:144:0x03c0, B:145:0x03c8, B:147:0x03d8, B:149:0x03de, B:151:0x03e4, B:153:0x03e9, B:156:0x03f0, B:157:0x0401, B:159:0x0407, B:160:0x0415, B:161:0x041d), top: B:212:0x039e }] */
    /* JADX WARN: Code duplicated, block: B:192:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:201:0x0503  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c5 A[Catch: Exception -> 0x0191, TRY_ENTER, TryCatch #11 {Exception -> 0x0191, blocks: (B:59:0x018d, B:70:0x01c5, B:72:0x0213, B:74:0x0222, B:98:0x02aa, B:100:0x02ae), top: B:221:0x018d }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0252  */
    /* JADX WARN: Code duplicated, block: B:81:0x0254  */
    /* JADX WARN: Code duplicated, block: B:86:0x0267 A[Catch: Exception -> 0x0046, TRY_LEAVE, TryCatch #8 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x032b, B:119:0x0348, B:121:0x0357, B:123:0x035d, B:125:0x0363, B:127:0x0372, B:129:0x0378, B:131:0x037e, B:133:0x0389, B:136:0x0394, B:104:0x02d9, B:106:0x02eb, B:108:0x02fa, B:110:0x0300, B:113:0x0308, B:45:0x0125, B:84:0x0263, B:86:0x0267, B:78:0x023e), top: B:220:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0281  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0298 A[Catch: Exception -> 0x04cf, TRY_ENTER, TryCatch #1 {Exception -> 0x04cf, blocks: (B:68:0x01bf, B:94:0x0298, B:96:0x029c), top: B:206:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:96:0x029c A[Catch: Exception -> 0x04cf, TRY_LEAVE, TryCatch #1 {Exception -> 0x04cf, blocks: (B:68:0x01bf, B:94:0x0298, B:96:0x029c), top: B:206:0x01bf }] */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x04c4, code lost:
    
        if (com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc.MY3jR.eszJ2B0a(r0, r4, r14, 1, r4) == r5) goto L215;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x01c5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v8, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.paytm.android.pd.common.repo.MY3jR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.paytm.android.pd.tomobilenew.reminders.usecase.N1vNRFSd] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v58, types: [com.paytm.android.pd.tomobilenew.reminders.usecase.N1vNRFSd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r33v0, types: [com.paytm.android.pd.common.repo.MY3jR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v29, types: [com.paytm.android.pd.tomobilenew.reminders.usecase.N1vNRFSd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v22, types: [com.paytm.android.pd.common.repo.MY3jR] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.paytm.android.pd.common.repo.MY3jR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [com.paytm.android.pd.common.repo.MY3jR] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ivfTYNl(com.paytm.android.pd.common.repo.MY3jR r33, com.paytm.android.pd.tomobilenew.reminders.usecase.JmXmcSi r34, com.paytm.android.pd.tomobilenew.reminders.usecase.Bv3FS r35, com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc r36, p554s4.ReminderPaginationData r37, org.json.JSONArray r38, java.lang.String r39, kotlin.coroutines.Continuation r40) {
        /*
            Method dump skipped, instruction units count: 1338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.reminders.usecase.N1vNRFSd.ivfTYNl(com.paytm.android.pd.common.repo.MY3jR, com.paytm.android.pd.tomobilenew.reminders.usecase.JmXmcSi, com.paytm.android.pd.tomobilenew.reminders.usecase.Bv3FS, com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc, s4.Bv3FS, org.json.JSONArray, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:108:0x030e A[Catch: Exception -> 0x0046, TryCatch #5 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x033f, B:119:0x035c, B:121:0x036b, B:123:0x0371, B:125:0x0377, B:127:0x0386, B:129:0x038c, B:131:0x0392, B:133:0x039d, B:136:0x03a8, B:104:0x02ed, B:106:0x02ff, B:108:0x030e, B:110:0x0314, B:113:0x031c, B:45:0x0125, B:84:0x027c, B:86:0x0280, B:78:0x0257), top: B:215:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0319  */
    /* JADX WARN: Code duplicated, block: B:113:0x031c A[Catch: Exception -> 0x0046, TryCatch #5 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x033f, B:119:0x035c, B:121:0x036b, B:123:0x0371, B:125:0x0377, B:127:0x0386, B:129:0x038c, B:131:0x0392, B:133:0x039d, B:136:0x03a8, B:104:0x02ed, B:106:0x02ff, B:108:0x030e, B:110:0x0314, B:113:0x031c, B:45:0x0125, B:84:0x027c, B:86:0x0280, B:78:0x0257), top: B:215:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:115:0x033b  */
    /* JADX WARN: Code duplicated, block: B:116:0x033d  */
    /* JADX WARN: Code duplicated, block: B:118:0x035a  */
    /* JADX WARN: Code duplicated, block: B:121:0x036b A[Catch: Exception -> 0x0046, TryCatch #5 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x033f, B:119:0x035c, B:121:0x036b, B:123:0x0371, B:125:0x0377, B:127:0x0386, B:129:0x038c, B:131:0x0392, B:133:0x039d, B:136:0x03a8, B:104:0x02ed, B:106:0x02ff, B:108:0x030e, B:110:0x0314, B:113:0x031c, B:45:0x0125, B:84:0x027c, B:86:0x0280, B:78:0x0257), top: B:215:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0376  */
    /* JADX WARN: Code duplicated, block: B:127:0x0386 A[Catch: Exception -> 0x0046, TryCatch #5 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x033f, B:119:0x035c, B:121:0x036b, B:123:0x0371, B:125:0x0377, B:127:0x0386, B:129:0x038c, B:131:0x0392, B:133:0x039d, B:136:0x03a8, B:104:0x02ed, B:106:0x02ff, B:108:0x030e, B:110:0x0314, B:113:0x031c, B:45:0x0125, B:84:0x027c, B:86:0x0280, B:78:0x0257), top: B:215:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0391  */
    /* JADX WARN: Code duplicated, block: B:133:0x039d A[Catch: Exception -> 0x0046, TryCatch #5 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x033f, B:119:0x035c, B:121:0x036b, B:123:0x0371, B:125:0x0377, B:127:0x0386, B:129:0x038c, B:131:0x0392, B:133:0x039d, B:136:0x03a8, B:104:0x02ed, B:106:0x02ff, B:108:0x030e, B:110:0x0314, B:113:0x031c, B:45:0x0125, B:84:0x027c, B:86:0x0280, B:78:0x0257), top: B:215:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:135:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:147:0x03ec A[Catch: Exception -> 0x03d1, TryCatch #11 {Exception -> 0x03d1, blocks: (B:187:0x04db, B:184:0x04cb, B:179:0x04b3, B:181:0x04b7, B:171:0x048d, B:138:0x03b2, B:139:0x03bd, B:141:0x03c3, B:144:0x03d4, B:145:0x03dc, B:147:0x03ec, B:149:0x03f2, B:151:0x03f8, B:153:0x03fd, B:156:0x0404, B:157:0x0415, B:159:0x041b, B:160:0x0429, B:161:0x0431), top: B:221:0x03b2 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:153:0x03fd A[Catch: Exception -> 0x03d1, TryCatch #11 {Exception -> 0x03d1, blocks: (B:187:0x04db, B:184:0x04cb, B:179:0x04b3, B:181:0x04b7, B:171:0x048d, B:138:0x03b2, B:139:0x03bd, B:141:0x03c3, B:144:0x03d4, B:145:0x03dc, B:147:0x03ec, B:149:0x03f2, B:151:0x03f8, B:153:0x03fd, B:156:0x0404, B:157:0x0415, B:159:0x041b, B:160:0x0429, B:161:0x0431), top: B:221:0x03b2 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x041b A[Catch: Exception -> 0x03d1, LOOP:1: B:157:0x0415->B:159:0x041b, LOOP_END, TryCatch #11 {Exception -> 0x03d1, blocks: (B:187:0x04db, B:184:0x04cb, B:179:0x04b3, B:181:0x04b7, B:171:0x048d, B:138:0x03b2, B:139:0x03bd, B:141:0x03c3, B:144:0x03d4, B:145:0x03dc, B:147:0x03ec, B:149:0x03f2, B:151:0x03f8, B:153:0x03fd, B:156:0x0404, B:157:0x0415, B:159:0x041b, B:160:0x0429, B:161:0x0431), top: B:221:0x03b2 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0457  */
    /* JADX WARN: Code duplicated, block: B:167:0x0469 A[Catch: Exception -> 0x0490, TRY_LEAVE, TryCatch #2 {Exception -> 0x0490, blocks: (B:165:0x045f, B:167:0x0469, B:175:0x0493), top: B:209:0x045f }] */
    /* JADX WARN: Code duplicated, block: B:170:0x048c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0493 A[Catch: Exception -> 0x0490, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0490, blocks: (B:165:0x045f, B:167:0x0469, B:175:0x0493), top: B:209:0x045f }] */
    /* JADX WARN: Code duplicated, block: B:178:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:181:0x04b7 A[Catch: Exception -> 0x03d1, TryCatch #11 {Exception -> 0x03d1, blocks: (B:187:0x04db, B:184:0x04cb, B:179:0x04b3, B:181:0x04b7, B:171:0x048d, B:138:0x03b2, B:139:0x03bd, B:141:0x03c3, B:144:0x03d4, B:145:0x03dc, B:147:0x03ec, B:149:0x03f2, B:151:0x03f8, B:153:0x03fd, B:156:0x0404, B:157:0x0415, B:159:0x041b, B:160:0x0429, B:161:0x0431), top: B:221:0x03b2 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:184:0x04cb A[Catch: Exception -> 0x03d1, PHI: r0 r2 r4 r6 r17
  0x04cb: PHI (r0v90 com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc) = 
  (r0v86 com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc)
  (r0v93 com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc)
 binds: [B:182:0x04c8, B:20:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x04cb: PHI (r2v64 ??) = (r2v69 ??), (r2v70 ??) binds: [B:182:0x04c8, B:20:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x04cb: PHI (r4v39 java.util.Date) = (r4v38 java.util.Date), (r4v40 java.util.Date) binds: [B:182:0x04c8, B:20:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x04cb: PHI (r6v36 ??) = (r6v39 ??), (r6v40 ??) binds: [B:182:0x04c8, B:20:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x04cb: PHI (r17v20 java.lang.String) = (r17v16 java.lang.String), (r17v21 java.lang.String) binds: [B:182:0x04c8, B:20:0x0056] A[DONT_GENERATE, DONT_INLINE], TryCatch #11 {Exception -> 0x03d1, blocks: (B:187:0x04db, B:184:0x04cb, B:179:0x04b3, B:181:0x04b7, B:171:0x048d, B:138:0x03b2, B:139:0x03bd, B:141:0x03c3, B:144:0x03d4, B:145:0x03dc, B:147:0x03ec, B:149:0x03f2, B:151:0x03f8, B:153:0x03fd, B:156:0x0404, B:157:0x0415, B:159:0x041b, B:160:0x0429, B:161:0x0431), top: B:221:0x03b2 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:201:0x0517  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c5 A[Catch: Exception -> 0x0191, TRY_ENTER, TryCatch #10 {Exception -> 0x0191, blocks: (B:59:0x018d, B:70:0x01c5, B:72:0x022c, B:74:0x023b, B:98:0x02be, B:100:0x02c2), top: B:220:0x018d }] */
    /* JADX WARN: Code duplicated, block: B:80:0x026b  */
    /* JADX WARN: Code duplicated, block: B:81:0x026d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0280 A[Catch: Exception -> 0x0046, TRY_LEAVE, TryCatch #5 {Exception -> 0x0046, blocks: (B:14:0x003f, B:19:0x0053, B:27:0x007a, B:117:0x033f, B:119:0x035c, B:121:0x036b, B:123:0x0371, B:125:0x0377, B:127:0x0386, B:129:0x038c, B:131:0x0392, B:133:0x039d, B:136:0x03a8, B:104:0x02ed, B:106:0x02ff, B:108:0x030e, B:110:0x0314, B:113:0x031c, B:45:0x0125, B:84:0x027c, B:86:0x0280, B:78:0x0257), top: B:215:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:89:0x029a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:94:0x02b1 A[Catch: Exception -> 0x04e3, TRY_ENTER, TryCatch #7 {Exception -> 0x04e3, blocks: (B:68:0x01bf, B:94:0x02b1, B:96:0x02b5), top: B:216:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:96:0x02b5 A[Catch: Exception -> 0x04e3, TRY_LEAVE, TryCatch #7 {Exception -> 0x04e3, blocks: (B:68:0x01bf, B:94:0x02b1, B:96:0x02b5), top: B:216:0x01bf }] */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x04d8, code lost:
    
        if (com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc.MY3jR.eszJ2B0a(r0, r4, r14, 1, r4) == r5) goto L208;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x01c5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v8, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.paytm.android.pd.common.repo.MY3jR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.paytm.android.pd.tomobilenew.reminders.usecase.N1vNRFSd] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v59, types: [com.paytm.android.pd.tomobilenew.reminders.usecase.N1vNRFSd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r33v0, types: [com.paytm.android.pd.common.repo.MY3jR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v29, types: [com.paytm.android.pd.tomobilenew.reminders.usecase.N1vNRFSd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v22, types: [com.paytm.android.pd.common.repo.MY3jR] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.paytm.android.pd.common.repo.MY3jR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [com.paytm.android.pd.common.repo.MY3jR] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object osx7Pl0E(com.paytm.android.pd.common.repo.MY3jR r33, com.paytm.android.pd.tomobilenew.reminders.usecase.JmXmcSi r34, com.paytm.android.pd.tomobilenew.reminders.usecase.Bv3FS r35, com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc r36, p554s4.ReminderPaginationData r37, org.json.JSONArray r38, java.lang.String r39, kotlin.coroutines.Continuation r40) {
        /*
            Method dump skipped, instruction units count: 1358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.reminders.usecase.N1vNRFSd.osx7Pl0E(com.paytm.android.pd.common.repo.MY3jR, com.paytm.android.pd.tomobilenew.reminders.usecase.JmXmcSi, com.paytm.android.pd.tomobilenew.reminders.usecase.Bv3FS, com.paytm.android.pd.tomobilenew.reminders.usecase.NUIvmoc, s4.Bv3FS, org.json.JSONArray, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object zDWsfFRp(ReminderPaginationData reminderPaginationData, com.paytm.android.pd.common.repo.MY3jR mY3jR, JmXmcSi jmXmcSi, Bv3FS bv3FS, NUIvmoc nUIvmoc, JSONArray jSONArray, String str, Continuation continuation) {
        return (reminderPaginationData != null ? reminderPaginationData.getDateTime() : null) != null ? osx7Pl0E(mY3jR, jmXmcSi, bv3FS, nUIvmoc, reminderPaginationData, jSONArray, str, continuation) : ivfTYNl(mY3jR, jmXmcSi, bv3FS, nUIvmoc, reminderPaginationData, jSONArray, str, continuation);
    }

    public final void oZ7qYn(String str) {
    }
}
