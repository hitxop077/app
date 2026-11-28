package net.one97.paytm.passbook.utility;

import Hg.LogoOrder;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JmXmcSi {
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();

    /* JADX INFO: compiled from: Obfuscated */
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
            return JmXmcSi.this.ivfTYNl(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JmXmcSi.this.osx7Pl0E(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JmXmcSi.this.zDWsfFRp(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JmXmcSi.this.dUI84(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $mobileNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$mobileNumber = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$mobileNumber, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            String str = this.$mobileNumber;
            this.label = 1;
            Object objOqgjooY = rNKsLmd.oqgjooY(str, this);
            return objOqgjooY == coroutine_suspended ? coroutine_suspended : objOqgjooY;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ String $mobileNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$mobileNumber = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$mobileNumber, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            String str = this.$mobileNumber;
            this.label = 1;
            Object objKOOHmYh = rNKsLmd.kOOHmYh(str, "", this);
            return objKOOHmYh == coroutine_suspended ? coroutine_suspended : objKOOHmYh;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object dUI84(String str, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object objDUI84 = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
            XbU7b xbU7b = new XbU7b(str, null);
            n1vNRFSd.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, xbU7b, n1vNRFSd);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        String str2 = (String) objDUI84;
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        return new LogoOrder(PassbookAppUtils.TYPE_CONTACT_INITIALS, p497q7.Lx1jI.yeAakhkZ(str2), false, false, str2, 12, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
    
        if (r1 == r3) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ivfTYNl(java.lang.String r17, kotlin.coroutines.Continuation r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            boolean r2 = r1 instanceof net.one97.paytm.passbook.utility.JmXmcSi.AAnYcst
            if (r2 == 0) goto L17
            r2 = r1
            net.one97.paytm.passbook.utility.JmXmcSi$AAnYcst r2 = (net.one97.paytm.passbook.utility.JmXmcSi.AAnYcst) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            net.one97.paytm.passbook.utility.JmXmcSi$AAnYcst r2 = new net.one97.paytm.passbook.utility.JmXmcSi$AAnYcst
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
            java.lang.Object r2 = r2.L$0
            net.one97.paytm.passbook.utility.JmXmcSi r2 = (net.one97.paytm.passbook.utility.JmXmcSi) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto L8d
        L35:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3d:
            java.lang.Object r4 = r2.L$0
            net.one97.paytm.passbook.utility.JmXmcSi r4 = (net.one97.paytm.passbook.utility.JmXmcSi) r4
            kotlin.ResultKt.throwOnFailure(r1)
            goto L5f
        L45:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.UjGBKKw r1 = kotlinx.coroutines.Q5YIo.aXYSYCVY()
            net.one97.paytm.passbook.utility.JmXmcSi$RFQ3AA8 r4 = new net.one97.paytm.passbook.utility.JmXmcSi$RFQ3AA8
            r8 = r17
            r4.<init>(r8, r7)
            r2.L$0 = r0
            r2.label = r6
            java.lang.Object r1 = kotlinx.coroutines.HicDZW.dUI84(r1, r4, r2)
            if (r1 != r3) goto L5e
            goto L8c
        L5e:
            r4 = r0
        L5f:
            r10 = r1
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L6c
            int r1 = r10.length()
            if (r1 != 0) goto L6b
            goto L6c
        L6b:
            r6 = 0
        L6c:
            if (r6 != 0) goto L70
            r1 = r4
            goto L71
        L70:
            r1 = r7
        L71:
            if (r1 == 0) goto La2
            net.one97.paytm.passbook.utility.RNKsLmd r1 = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a
            Hg.VI3TfJlk r8 = new Hg.VI3TfJlk
            r14 = 28
            r15 = 0
            java.lang.String r9 = "PHONENUMBER"
            r11 = 0
            r12 = 0
            r13 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r2.L$0 = r4
            r2.label = r5
            java.lang.Object r1 = r1.bzHsCEa(r8, r2)
            if (r1 != r3) goto L8d
        L8c:
            return r3
        L8d:
            r2 = r1
            Hg.VI3TfJlk r2 = (Hg.LogoOrder) r2
            boolean r2 = r2.isLoadable()
            if (r2 == 0) goto L97
            goto L98
        L97:
            r1 = r7
        L98:
            Hg.VI3TfJlk r1 = (Hg.LogoOrder) r1
            if (r1 == 0) goto L9d
            goto L9e
        L9d:
            r1 = r7
        L9e:
            if (r1 != 0) goto La1
            goto La2
        La1:
            return r1
        La2:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.utility.JmXmcSi.ivfTYNl(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:70:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:83:0x0059 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009a, code lost:
    
        if (r11 == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b5, code lost:
    
        if (r11 == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00cf, code lost:
    
        if (r11 == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d1, code lost:
    
        return r1;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x009f -> B:21:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00b5 -> B:49:0x00b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x00df -> B:21:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object osx7Pl0E(java.util.List r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.utility.JmXmcSi.osx7Pl0E(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [Hg.VI3TfJlk, T] */
    public final Object zDWsfFRp(List list, String str, Continuation continuation) {
        MY3jR mY3jR;
        Ref.ObjectRef objectRef;
        String str2;
        Ref.ObjectRef objectRef2;
        String str3;
        String value;
        Object objBzHsCEa;
        Ref.ObjectRef objectRef3;
        T t10;
        Object obj;
        ?? r10;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj2 = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 != 0) {
            if (i11 == 1) {
                objectRef = (Ref.ObjectRef) mY3jR.L$2;
                objectRef2 = (Ref.ObjectRef) mY3jR.L$1;
                str3 = (String) mY3jR.L$0;
                ResultKt.throwOnFailure(obj2);
                t10 = obj2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef3 = (Ref.ObjectRef) mY3jR.L$0;
                ResultKt.throwOnFailure(obj2);
                obj = obj2;
            }
            r10 = (LogoOrder) (((LogoOrder) obj).isLoadable() ? obj : null);
            if (r10 != 0) {
                objectRef3.element = r10;
            }
            objectRef = objectRef3;
            return objectRef.element;
        }
        ResultKt.throwOnFailure(obj2);
        objectRef = new Ref.ObjectRef();
        if (list == null) {
            str2 = str;
            if (objectRef.element == 0) {
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                LogoOrder logoOrder = new LogoOrder(PassbookAppUtils.TYPE_URL, str2, false, false, null, 28, null);
                mY3jR.L$0 = objectRef;
                mY3jR.L$1 = null;
                mY3jR.L$2 = null;
                mY3jR.label = 2;
                objBzHsCEa = rNKsLmd.bzHsCEa(logoOrder, mY3jR);
                if (objBzHsCEa != coroutine_suspended) {
                    objectRef3 = objectRef;
                    obj = objBzHsCEa;
                    r10 = (LogoOrder) (((LogoOrder) obj).isLoadable() ? obj : null);
                    if (r10 != 0) {
                        objectRef3.element = r10;
                    }
                    objectRef = objectRef3;
                }
            }
            return objectRef.element;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            LogoOrder logoOrder2 = (LogoOrder) obj3;
            String type = logoOrder2.getType();
            if (type != null && type.length() != 0 && (value = logoOrder2.getValue()) != null && value.length() != 0) {
                arrayList.add(obj3);
            }
        }
        JmXmcSi jmXmcSi = eszJ2B0a;
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        mY3jR.L$0 = str;
        mY3jR.L$1 = objectRef;
        mY3jR.L$2 = objectRef;
        mY3jR.label = 1;
        Object objOsx7Pl0E = jmXmcSi.osx7Pl0E(mutableList, mY3jR);
        if (objOsx7Pl0E != coroutine_suspended) {
            objectRef2 = objectRef;
            str3 = str;
            t10 = objOsx7Pl0E;
        }
        return coroutine_suspended;
        objectRef.element = t10;
        objectRef = objectRef2;
        str2 = str3;
        if (objectRef.element == 0) {
            RNKsLmd rNKsLmd2 = RNKsLmd.eszJ2B0a;
            LogoOrder logoOrder3 = new LogoOrder(PassbookAppUtils.TYPE_URL, str2, false, false, null, 28, null);
            mY3jR.L$0 = objectRef;
            mY3jR.L$1 = null;
            mY3jR.L$2 = null;
            mY3jR.label = 2;
            objBzHsCEa = rNKsLmd2.bzHsCEa(logoOrder3, mY3jR);
            if (objBzHsCEa != coroutine_suspended) {
                objectRef3 = objectRef;
                obj = objBzHsCEa;
                r10 = (LogoOrder) (((LogoOrder) obj).isLoadable() ? obj : null);
                if (r10 != 0) {
                    objectRef3.element = r10;
                }
                objectRef = objectRef3;
            }
            return coroutine_suspended;
        }
        return objectRef.element;
    }
}
