package net.one97.paytm.moneytransfer.eas_revamp.components;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class OTtpwH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ Function2 vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.components.OTtpwH$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1658MY3jR implements androidx.compose.ui.platform.HTDmd {
            public final /* synthetic */ boolean eszJ2B0a;

            /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.components.OTtpwH$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1659MY3jR extends ContinuationImpl {
                int label;
                /* synthetic */ Object result;

                public C1659MY3jR(Continuation<? super C1659MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1658MY3jR.this.eszJ2B0a(null, null, this);
                }
            }

            public C1658MY3jR(boolean z10) {
                this.eszJ2B0a = z10;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
            
                if (r7.eszJ2B0a(r6, r0) == r1) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
            
                if (kotlinx.coroutines.VX4rr.eszJ2B0a(r0) == r1) goto L25;
             */
            @Override // androidx.compose.ui.platform.HTDmd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object eszJ2B0a(androidx.compose.ui.platform.GJpNs6 r6, androidx.compose.ui.platform.C7hy1o r7, kotlin.coroutines.Continuation r8) {
                /*
                    r5 = this;
                    boolean r0 = r8 instanceof net.one97.paytm.moneytransfer.eas_revamp.components.OTtpwH.MY3jR.C1658MY3jR.C1659MY3jR
                    if (r0 == 0) goto L13
                    r0 = r8
                    net.one97.paytm.moneytransfer.eas_revamp.components.OTtpwH$MY3jR$MY3jR$MY3jR r0 = (net.one97.paytm.moneytransfer.eas_revamp.components.OTtpwH.MY3jR.C1658MY3jR.C1659MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    net.one97.paytm.moneytransfer.eas_revamp.components.OTtpwH$MY3jR$MY3jR$MY3jR r0 = new net.one97.paytm.moneytransfer.eas_revamp.components.OTtpwH$MY3jR$MY3jR$MY3jR
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L38
                    if (r2 == r4) goto L34
                    if (r2 == r3) goto L30
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L30:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L57
                L34:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L48
                L38:
                    kotlin.ResultKt.throwOnFailure(r8)
                    boolean r8 = r5.eszJ2B0a
                    if (r8 != 0) goto L4e
                    r0.label = r4
                    java.lang.Object r6 = r7.eszJ2B0a(r6, r0)
                    if (r6 != r1) goto L48
                    goto L56
                L48:
                    kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
                    r6.<init>()
                    throw r6
                L4e:
                    r0.label = r3
                    java.lang.Object r6 = kotlinx.coroutines.VX4rr.eszJ2B0a(r0)
                    if (r6 != r1) goto L57
                L56:
                    return r1
                L57:
                    kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
                    r6.<init>()
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.components.OTtpwH.MY3jR.C1658MY3jR.eszJ2B0a(androidx.compose.ui.platform.GJpNs6, androidx.compose.ui.platform.C7hy1o, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public MY3jR(boolean z10, Function2 function2) {
            this.njNibPNp = z10;
            this.vo5p9AUA = function2;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1893522749, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.DisableSoftKeyboard.<anonymous> (DisableSoftKeyboard.kt:18)");
            }
            sFMiYa.rJCQt16(1567331054);
            boolean zRtsRj = sFMiYa.rtsRj(this.njNibPNp);
            boolean z10 = this.njNibPNp;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zRtsRj || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new C1658MY3jR(z10);
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.platform.FOuNY.eszJ2B0a((androidx.compose.ui.platform.HTDmd) objSgXstV, this.vo5p9AUA, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void aXYSYCVY(final boolean z10, final Function2 content, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(content, "content");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1600139389);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(content) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                z10 = true;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1600139389, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.DisableSoftKeyboard (DisableSoftKeyboard.kt:14)");
            }
            androidx.compose.runtime.LksRT6.eszJ2B0a(androidx.compose.ui.platform.CuakH3s9.mTWLV().zDWsfFRp(null), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1893522749, true, new MY3jR(z10, content), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.UhFXwfhx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OTtpwH.eLbhX59K(z10, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(boolean z10, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(z10, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
