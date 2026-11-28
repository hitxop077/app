package androidx.compose.ui.text.font;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW {
    public final Object eszJ2B0a = MY3jR.aXYSYCVY(null);
    public final mw1k5sn.AAnYcst aXYSYCVY = new mw1k5sn.AAnYcst(16);
    public final mw1k5sn.RFQ3AA8 eLbhX59K = new mw1k5sn.RFQ3AA8(0, 1, null);
    public final androidx.compose.ui.text.platform.AXWzg4r zDWsfFRp = androidx.compose.ui.text.platform.O5Z56VT6.eszJ2B0a();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Object aXYSYCVY;
        public final U080F eszJ2B0a;

        public AAnYcst(U080F u080f, Object obj) {
            this.eszJ2B0a = u080f;
            this.aXYSYCVY = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            Object obj = this.aXYSYCVY;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        public String toString() {
            return "Key(font=" + this.eszJ2B0a + ", loaderKey=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HicDZW.this.dUI84(null, null, false, null, this);
        }
    }

    public static /* synthetic */ void osx7Pl0E(HicDZW hicDZW, U080F u080f, UvR31Td uvR31Td, Object obj, boolean z10, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        hicDZW.ivfTYNl(u080f, uvR31Td, obj, z10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object dUI84(U080F u080f, UvR31Td uvR31Td, boolean z10, Function1 function1, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        AAnYcst aAnYcst;
        HicDZW hicDZW;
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
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AAnYcst aAnYcst2 = new AAnYcst(u080f, uvR31Td.eszJ2B0a());
            synchronized (this.zDWsfFRp) {
                try {
                    MY3jR mY3jR = (MY3jR) this.aXYSYCVY.zDWsfFRp(aAnYcst2);
                    if (mY3jR == null) {
                        mY3jR = (MY3jR) this.eLbhX59K.aXYSYCVY(aAnYcst2);
                    }
                    if (mY3jR != null) {
                        return mY3jR.dUI84();
                    }
                    Unit unit = Unit.INSTANCE;
                    rfq3aa8.L$0 = this;
                    rfq3aa8.L$1 = aAnYcst2;
                    rfq3aa8.Z$0 = z10;
                    rfq3aa8.label = 1;
                    Object objInvoke = function1.invoke(rfq3aa8);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objInvoke;
                    aAnYcst = aAnYcst2;
                    hicDZW = this;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = rfq3aa8.Z$0;
            aAnYcst = (AAnYcst) rfq3aa8.L$1;
            hicDZW = (HicDZW) rfq3aa8.L$0;
            ResultKt.throwOnFailure(obj);
        }
        synchronized (hicDZW.zDWsfFRp) {
            try {
                if (obj == null) {
                    hicDZW.eLbhX59K.oZ7qYn(aAnYcst, MY3jR.eszJ2B0a(hicDZW.eszJ2B0a));
                } else if (z10) {
                    hicDZW.eLbhX59K.oZ7qYn(aAnYcst, MY3jR.eszJ2B0a(MY3jR.aXYSYCVY(obj)));
                } else {
                    hicDZW.aXYSYCVY.ivfTYNl(aAnYcst, MY3jR.eszJ2B0a(MY3jR.aXYSYCVY(obj)));
                }
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return obj;
    }

    public final void ivfTYNl(U080F u080f, UvR31Td uvR31Td, Object obj, boolean z10) {
        AAnYcst aAnYcst = new AAnYcst(u080f, uvR31Td.eszJ2B0a());
        synchronized (this.zDWsfFRp) {
            try {
                if (obj == null) {
                } else if (z10) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final MY3jR zDWsfFRp(U080F u080f, UvR31Td uvR31Td) {
        MY3jR mY3jR;
        AAnYcst aAnYcst = new AAnYcst(u080f, uvR31Td.eszJ2B0a());
        synchronized (this.zDWsfFRp) {
            mY3jR = (MY3jR) this.aXYSYCVY.zDWsfFRp(aAnYcst);
            if (mY3jR == null) {
                mY3jR = (MY3jR) this.eLbhX59K.aXYSYCVY(aAnYcst);
            }
        }
        return mY3jR;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Object eszJ2B0a;

        public /* synthetic */ MY3jR(Object obj) {
            this.eszJ2B0a = obj;
        }

        public static boolean eLbhX59K(Object obj, Object obj2) {
            return (obj2 instanceof MY3jR) && Intrinsics.areEqual(obj, ((MY3jR) obj2).dUI84());
        }

        public static final /* synthetic */ MY3jR eszJ2B0a(Object obj) {
            return new MY3jR(obj);
        }

        public static final boolean ivfTYNl(Object obj) {
            return obj == null;
        }

        public static String osx7Pl0E(Object obj) {
            return "AsyncTypefaceResult(result=" + obj + ')';
        }

        public static int zDWsfFRp(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public final /* synthetic */ Object dUI84() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            return eLbhX59K(this.eszJ2B0a, obj);
        }

        public int hashCode() {
            return zDWsfFRp(this.eszJ2B0a);
        }

        public String toString() {
            return osx7Pl0E(this.eszJ2B0a);
        }

        public static Object aXYSYCVY(Object obj) {
            return obj;
        }
    }
}
