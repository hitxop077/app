package com.paytm.android.chat.data.db.room.dao;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class FOuNY {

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
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FOuNY.rJCQt16(FOuNY.this, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FOuNY.yxejkub(FOuNY.this, null, false, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:23:0x00be  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:31:0x0102  */
    /* JADX WARN: Code duplicated, block: B:39:0x0125  */
    /* JADX WARN: Code duplicated, block: B:45:0x013c  */
    /* JADX WARN: Code duplicated, block: B:46:0x013e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0146 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x015a  */
    /* JADX WARN: Code duplicated, block: B:56:0x015f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0162  */
    /* JADX WARN: Code duplicated, block: B:60:0x017c  */
    /* JADX WARN: Code duplicated, block: B:61:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00ea -> B:28:0x00f4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static /* synthetic */ java.lang.Object rJCQt16(com.paytm.android.chat.data.db.room.dao.FOuNY r63, java.util.List r64, kotlin.coroutines.Continuation r65) {
        /*
            Method dump skipped, instruction units count: 668
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.db.room.dao.FOuNY.rJCQt16(com.paytm.android.chat.data.db.room.dao.FOuNY, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:26:0x0086  */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x009e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2 A[LOOP:1: B:19:0x0062->B:37:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:57:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:? A[LOOP:0: B:39:0x00c0->B:59:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static /* synthetic */ Object yxejkub(FOuNY fOuNY, Map map, boolean z10, Continuation continuation) {
        MY3jR mY3jR;
        FOuNY fOuNY2;
        FOuNY fOuNY3;
        Iterator it2;
        FOuNY fOuNY4;
        Iterator it3;
        String str;
        p643v2.MY3jR mY3jR2;
        String strAXYSYCVY;
        String strELbhX59K;
        String strIvfTYNl;
        String strEszJ2B0a;
        long jEszJ2B0a;
        MY3jR mY3jR3;
        String str2;
        p643v2.MY3jR mY3jR4;
        String strAXYSYCVY2;
        String strELbhX59K2;
        String strIvfTYNl2;
        long jEszJ2B0a2;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
                fOuNY2 = fOuNY;
            } else {
                fOuNY2 = fOuNY;
                mY3jR = fOuNY2.new MY3jR(continuation);
            }
        } else {
            fOuNY2 = fOuNY;
            mY3jR = fOuNY2.new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!z10) {
                fOuNY3 = fOuNY2;
                it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    str2 = (String) entry.getKey();
                    mY3jR4 = (p643v2.MY3jR) entry.getValue();
                    if (mY3jR4 != null) {
                        strAXYSYCVY2 = mY3jR4.aXYSYCVY();
                    } else {
                        strAXYSYCVY2 = null;
                    }
                    if (mY3jR4 != null) {
                        strELbhX59K2 = mY3jR4.eLbhX59K();
                    } else {
                        strELbhX59K2 = null;
                    }
                    if (mY3jR4 != null) {
                        strIvfTYNl2 = mY3jR4.ivfTYNl();
                    } else {
                        strIvfTYNl2 = null;
                    }
                    jEszJ2B0a2 = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
                    mY3jR.L$0 = fOuNY3;
                    mY3jR.L$1 = it2;
                    mY3jR.label = 2;
                    if (fOuNY3.q1ORKN(str2, strAXYSYCVY2, strELbhX59K2, strIvfTYNl2, jEszJ2B0a2, mY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            fOuNY4 = fOuNY2;
            it3 = map.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                str = (String) entry2.getKey();
                mY3jR2 = (p643v2.MY3jR) entry2.getValue();
                if (mY3jR2 != null) {
                    strAXYSYCVY = mY3jR2.aXYSYCVY();
                } else {
                    strAXYSYCVY = null;
                }
                if (mY3jR2 != null) {
                    strELbhX59K = mY3jR2.eLbhX59K();
                } else {
                    strELbhX59K = null;
                }
                if (mY3jR2 != null) {
                    strIvfTYNl = mY3jR2.ivfTYNl();
                } else {
                    strIvfTYNl = null;
                }
                if (mY3jR2 != null) {
                    strEszJ2B0a = mY3jR2.eszJ2B0a();
                } else {
                    strEszJ2B0a = null;
                }
                jEszJ2B0a = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
                mY3jR.L$0 = fOuNY4;
                mY3jR.L$1 = it3;
                mY3jR.label = 1;
                mY3jR3 = mY3jR;
                if (fOuNY4.uTIfLNK0(str, strAXYSYCVY, strELbhX59K, strIvfTYNl, strEszJ2B0a, jEszJ2B0a, mY3jR3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mY3jR = mY3jR3;
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) mY3jR.L$1;
            FOuNY fOuNY5 = (FOuNY) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
            fOuNY3 = fOuNY5;
            while (it2.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it2.next();
                str2 = (String) entry3.getKey();
                mY3jR4 = (p643v2.MY3jR) entry3.getValue();
                if (mY3jR4 != null) {
                    strAXYSYCVY2 = mY3jR4.aXYSYCVY();
                } else {
                    strAXYSYCVY2 = null;
                }
                if (mY3jR4 != null) {
                    strELbhX59K2 = mY3jR4.eLbhX59K();
                } else {
                    strELbhX59K2 = null;
                }
                if (mY3jR4 != null) {
                    strIvfTYNl2 = mY3jR4.ivfTYNl();
                } else {
                    strIvfTYNl2 = null;
                }
                jEszJ2B0a2 = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
                mY3jR.L$0 = fOuNY3;
                mY3jR.L$1 = it2;
                mY3jR.label = 2;
                if (fOuNY3.q1ORKN(str2, strAXYSYCVY2, strELbhX59K2, strIvfTYNl2, jEszJ2B0a2, mY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        it3 = (Iterator) mY3jR.L$1;
        FOuNY fOuNY6 = (FOuNY) mY3jR.L$0;
        ResultKt.throwOnFailure(obj);
        fOuNY4 = fOuNY6;
        while (it3.hasNext()) {
            Map.Entry entry4 = (Map.Entry) it3.next();
            str = (String) entry4.getKey();
            mY3jR2 = (p643v2.MY3jR) entry4.getValue();
            if (mY3jR2 != null) {
                strAXYSYCVY = mY3jR2.aXYSYCVY();
            } else {
                strAXYSYCVY = null;
            }
            if (mY3jR2 != null) {
                strELbhX59K = mY3jR2.eLbhX59K();
            } else {
                strELbhX59K = null;
            }
            if (mY3jR2 != null) {
                strIvfTYNl = mY3jR2.ivfTYNl();
            } else {
                strIvfTYNl = null;
            }
            if (mY3jR2 != null) {
                strEszJ2B0a = mY3jR2.eszJ2B0a();
            } else {
                strEszJ2B0a = null;
            }
            jEszJ2B0a = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
            mY3jR.L$0 = fOuNY4;
            mY3jR.L$1 = it3;
            mY3jR.label = 1;
            mY3jR3 = mY3jR;
            if (fOuNY4.uTIfLNK0(str, strAXYSYCVY, strELbhX59K, strIvfTYNl, strEszJ2B0a, jEszJ2B0a, mY3jR3) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR = mY3jR3;
        }
        return Unit.INSTANCE;
    }

    public abstract kotlinx.coroutines.flow.HicDZW aXYSYCVY();

    public abstract Object dUI84(String str, String str2, Continuation continuation);

    public abstract kotlinx.coroutines.flow.HicDZW eLbhX59K();

    public abstract Object eszJ2B0a(Continuation continuation);

    public abstract Object ivfTYNl(String str, Continuation continuation);

    public Object mTWLV(List list, Continuation continuation) {
        return rJCQt16(this, list, continuation);
    }

    public abstract Object oZ7qYn(String str, String str2, Continuation continuation);

    public abstract Object osx7Pl0E(long j10, Continuation continuation);

    public abstract Object q1ORKN(String str, String str2, String str3, String str4, long j10, Continuation continuation);

    public abstract Object qLLw0g(List list, Continuation continuation);

    public abstract Object rjljd6i(List list, Continuation continuation);

    public abstract Object uTIfLNK0(String str, String str2, String str3, String str4, String str5, long j10, Continuation continuation);

    public Object uYRSwDm(Map map, boolean z10, Continuation continuation) {
        return yxejkub(this, map, z10, continuation);
    }

    public abstract Object zDWsfFRp(List list, Continuation continuation);

    public abstract Object zPJpxWz(List list, long j10, Continuation continuation);
}
