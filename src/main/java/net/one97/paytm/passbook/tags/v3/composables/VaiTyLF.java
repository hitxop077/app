package net.one97.paytm.passbook.tags.v3.composables;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.design.element.BUkEd;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class VaiTyLF {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $onSearchBoxClicked;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $wasPressed$delegate;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ Function0<Unit> $onSearchBoxClicked;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $wasPressed$delegate;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Function0<Unit> function0, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$onSearchBoxClicked = function0;
                this.$wasPressed$delegate = fjjWA4N;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$onSearchBoxClicked, this.$wasPressed$delegate, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0051  */
            /* JADX WARN: Code duplicated, block: B:31:0x005d A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:32:? A[LOOP:0: B:18:0x004b->B:32:?, LOOP_END, SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.label
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r5.L$0
                    androidx.compose.ui.input.pointer.AAnYcst r1 = (androidx.compose.ui.input.pointer.AAnYcst) r1
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L30
                L13:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L1b:
                    kotlin.ResultKt.throwOnFailure(r6)
                    java.lang.Object r6 = r5.L$0
                    androidx.compose.ui.input.pointer.AAnYcst r6 = (androidx.compose.ui.input.pointer.AAnYcst) r6
                    r1 = r6
                L23:
                    androidx.compose.ui.input.pointer.Gyx10a r6 = androidx.compose.ui.input.pointer.Gyx10a.Final
                    r5.L$0 = r1
                    r5.label = r2
                    java.lang.Object r6 = r1.iqeJCB(r6, r5)
                    if (r6 != r0) goto L30
                    return r0
                L30:
                    androidx.compose.ui.input.pointer.U080F r6 = (androidx.compose.ui.input.pointer.U080F) r6
                    java.util.List r6 = r6.eLbhX59K()
                    java.lang.Iterable r6 = (java.lang.Iterable) r6
                    boolean r3 = r6 instanceof java.util.Collection
                    r4 = 0
                    if (r3 == 0) goto L47
                    r3 = r6
                    java.util.Collection r3 = (java.util.Collection) r3
                    boolean r3 = r3.isEmpty()
                    if (r3 == 0) goto L47
                    goto L5e
                L47:
                    java.util.Iterator r6 = r6.iterator()
                L4b:
                    boolean r3 = r6.hasNext()
                    if (r3 == 0) goto L5e
                    java.lang.Object r3 = r6.next()
                    androidx.compose.ui.input.pointer.IMpOqqn r3 = (androidx.compose.ui.input.pointer.IMpOqqn) r3
                    boolean r3 = r3.rjljd6i()
                    if (r3 == 0) goto L4b
                    r4 = r2
                L5e:
                    if (r4 == 0) goto L6f
                    androidx.compose.runtime.FjjWA4N r6 = r5.$wasPressed$delegate
                    boolean r6 = net.one97.paytm.passbook.tags.v3.composables.VaiTyLF.jAM6dcNA(r6)
                    if (r6 != 0) goto L6f
                    kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r5.$onSearchBoxClicked
                    if (r6 == 0) goto L6f
                    r6.invoke()
                L6f:
                    androidx.compose.runtime.FjjWA4N r6 = r5.$wasPressed$delegate
                    net.one97.paytm.passbook.tags.v3.composables.VaiTyLF.rtsRj(r6, r4)
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.tags.v3.composables.VaiTyLF.AAnYcst.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Function0<Unit> function0, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$onSearchBoxClicked = function0;
            this.$wasPressed$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$onSearchBoxClicked, this.$wasPressed$delegate, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                MY3jR mY3jR = new MY3jR(this.$onSearchBoxClicked, this.$wasPressed$delegate, null);
                this.label = 1;
                if (rNKsLmd.jQ1un5PA(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $localValue$delegate;
        final /* synthetic */ String $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$query = str;
            this.$localValue$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$query, this.$localValue$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(VaiTyLF.dUI84(this.$localValue$delegate).oZ7qYn(), this.$query)) {
                androidx.compose.runtime.FjjWA4N fjjWA4N = this.$localValue$delegate;
                String str = this.$query;
                VaiTyLF.q1ORKN(fjjWA4N, new androidx.compose.ui.text.input.CWlPQz9u(str, androidx.compose.ui.text.ECK8f.eszJ2B0a(str.length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final androidx.compose.ui.text.input.CWlPQz9u dUI84(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (androidx.compose.ui.text.input.CWlPQz9u) fjjWA4N.getValue();
    }

    public static final Unit oZ7qYn(Function0 function0, androidx.compose.foundation.text.LksRT6 KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x015e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0160  */
    /* JADX WARN: Code duplicated, block: B:106:0x0167  */
    /* JADX WARN: Code duplicated, block: B:108:0x016d  */
    /* JADX WARN: Code duplicated, block: B:111:0x018d  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01db  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:126:0x0215  */
    /* JADX WARN: Code duplicated, block: B:129:0x0221  */
    /* JADX WARN: Code duplicated, block: B:130:0x0225  */
    /* JADX WARN: Code duplicated, block: B:133:0x0246  */
    /* JADX WARN: Code duplicated, block: B:135:0x0254  */
    /* JADX WARN: Code duplicated, block: B:138:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:139:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:142:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:144:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:148:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:151:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:152:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:155:0x0300  */
    /* JADX WARN: Code duplicated, block: B:157:0x0306  */
    /* JADX WARN: Code duplicated, block: B:160:0x031f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0322  */
    /* JADX WARN: Code duplicated, block: B:164:0x032a  */
    /* JADX WARN: Code duplicated, block: B:166:0x0330  */
    /* JADX WARN: Code duplicated, block: B:169:0x0397  */
    /* JADX WARN: Code duplicated, block: B:173:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x0103  */
    /* JADX WARN: Code duplicated, block: B:88:0x0106  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x012c  */
    /* JADX WARN: Code duplicated, block: B:99:0x014d  */
    public static final void osx7Pl0E(final String query, final Function1 onQueryChanged, final Function0 onClearClicked, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.focus.LksRT6 lksRT6, Function0 function0, Function0 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        androidx.compose.ui.focus.LksRT6 lksRT7;
        int i14;
        int i15;
        Function0 function2;
        int i16;
        int i17;
        final Function0 function3;
        int i18;
        androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.ui.focus.LksRT6 lksRT8;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        int i19;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        int i20;
        boolean z10;
        Object objSgXstV2;
        Object objSgXstV3;
        androidx.compose.runtime.FjjWA4N fjjWA4N2;
        Object objSgXstV4;
        boolean z11;
        Object objSgXstV5;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        boolean z12;
        Object objSgXstV6;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objSgXstV7;
        boolean z16;
        Object objSgXstV8;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Function0 function4;
        final androidx.compose.ui.focus.LksRT6 lksRT9;
        final Function0 function5;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(onQueryChanged, "onQueryChanged");
        Intrinsics.checkNotNullParameter(onClearClicked, "onClearClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(117588491);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(query) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onQueryChanged) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onClearClicked) ? 256 : 128;
        }
        int i21 = i11 & 8;
        if (i21 == 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    lksRT7 = lksRT6;
                    if (sFMiYaMK94T.mTWLV(lksRT7)) {
                        i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i14 = 8192;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 32;
                if (i15 != 0) {
                    i12 |= 196608;
                    function2 = function0;
                } else {
                    function2 = function0;
                    if ((i10 & 196608) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                }
                i17 = i11 & 64;
                if (i17 != 0) {
                    i12 |= 1572864;
                    function3 = function1;
                } else {
                    function3 = function1;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(function3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i12 |= i18;
                    }
                }
                if ((i12 & 599187) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i21 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        lksRT8 = null;
                    } else {
                        lksRT8 = lksRT7;
                    }
                    if (i15 != 0) {
                        function2 = null;
                    }
                    if (i17 != 0) {
                        function3 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(117588491, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.SelectScreenInlineSearchBar (SelectScreenInlineSearchBar.kt:36)");
                    }
                    sFMiYaMK94T.rJCQt16(949460797);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        i19 = i12;
                        objSgXstV = AWBQ0Hz.ivfTYNl(new androidx.compose.ui.text.input.CWlPQz9u(query, androidx.compose.ui.text.ECK8f.eszJ2B0a(query.length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        i19 = i12;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(949464903);
                    i20 = i19 & 14;
                    if (i20 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z10 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(query, (Function2) objSgXstV2, sFMiYaMK94T, i20);
                    sFMiYaMK94T.rJCQt16(949470076);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(949476157);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.IJQvNt
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VaiTyLF.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh3, true, (Function1) objSgXstV4), "net.one97.paytm:id/search-bar");
                    Unit unit = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(949478937);
                    if ((458752 & i19) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z11 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhEszJ2B0a, unit, (Function2) objSgXstV5);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uDUI84 = dUI84(fjjWA4N);
                    BUkEd.AAnYcst aAnYcst = new BUkEd.AAnYcst(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_search_or_add_new_tag, sFMiYaMK94T, 0));
                    androidx.compose.foundation.text.IMpOqqn iMpOqqnELbhX59K = androidx.compose.foundation.text.IMpOqqn.eLbhX59K(androidx.compose.foundation.text.IMpOqqn.dUI84.eszJ2B0a(), 0, null, 0, androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.aXYSYCVY(), null, null, null, 119, null);
                    sFMiYaMK94T.rJCQt16(-120173747);
                    if ((3670016 & i19) == 1048576) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (z12 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.text.RkdvoZ rkdvoZ = new androidx.compose.foundation.text.RkdvoZ((Function1) objSgXstV6, null, null, null, null, null, 62, null);
                    net.one97.paytm.design.v3.components.compose.CPitRVD cPitRVD = new net.one97.paytm.design.v3.components.compose.CPitRVD(0.0f, null, 30, null, null, 27, null);
                    sFMiYaMK94T.rJCQt16(-120200045);
                    if (i20 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i19 & 112) == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z13 | z14;
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (z15 || objSgXstV7 == mY3jR.eszJ2B0a()) {
                        objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    Function1 function6 = (Function1) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-120184173);
                    if ((i19 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    objSgXstV8 = sFMiYaMK94T.sgXstV();
                    if (z16 || objSgXstV8 == mY3jR.eszJ2B0a()) {
                        objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV8);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Function0 function7 = function3;
                    jqavh4 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.focus.LksRT6 lksRT10 = lksRT8;
                    net.one97.paytm.design.v3.components.compose.Q5YIo.fk0tr(cWlPQz9uDUI84, function6, null, aAnYcst, cPitRVD, true, false, 0, 0, 0, null, lksRT10, (Function0) objSgXstV8, null, null, null, false, null, null, false, false, null, iMpOqqnELbhX59K, rkdvoZ, 0, null, false, 0L, null, false, sFMiYa2, (BUkEd.AAnYcst.eLbhX59K << 9) | 221184, (i19 >> 9) & 112, 0, 1061152708);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function7;
                    lksRT9 = lksRT10;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh4 = jqavh2;
                    lksRT9 = lksRT7;
                    sFMiYa2 = sFMiYaMK94T;
                    function4 = function3;
                }
                function5 = function2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.PNhZ1c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VaiTyLF.qLLw0g(query, onQueryChanged, onClearClicked, jqavh4, lksRT9, function5, function4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            lksRT7 = lksRT6;
            i15 = i11 & 32;
            if (i15 != 0) {
                i12 |= 196608;
                function2 = function0;
            } else {
                function2 = function0;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
            }
            i17 = i11 & 64;
            if (i17 != 0) {
                i12 |= 1572864;
                function3 = function1;
            } else {
                function3 = function1;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
            }
            if ((i12 & 599187) == 599186) {
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    lksRT8 = null;
                } else {
                    lksRT8 = lksRT7;
                }
                if (i15 != 0) {
                    function2 = null;
                }
                if (i17 != 0) {
                    function3 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(117588491, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.SelectScreenInlineSearchBar (SelectScreenInlineSearchBar.kt:36)");
                }
                sFMiYaMK94T.rJCQt16(949460797);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    i19 = i12;
                    objSgXstV = AWBQ0Hz.ivfTYNl(new androidx.compose.ui.text.input.CWlPQz9u(query, androidx.compose.ui.text.ECK8f.eszJ2B0a(query.length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    i19 = i12;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(949464903);
                i20 = i19 & 14;
                if (i20 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(query, (Function2) objSgXstV2, sFMiYaMK94T, i20);
                sFMiYaMK94T.rJCQt16(949470076);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(949476157);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.IJQvNt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh3, true, (Function1) objSgXstV4), "net.one97.paytm:id/search-bar");
                Unit unit2 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(949478937);
                if ((458752 & i19) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhEszJ2B0a2, unit2, (Function2) objSgXstV5);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uDUI85 = dUI84(fjjWA4N);
                BUkEd.AAnYcst aAnYcst2 = new BUkEd.AAnYcst(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_search_or_add_new_tag, sFMiYaMK94T, 0));
                androidx.compose.foundation.text.IMpOqqn iMpOqqnELbhX59K2 = androidx.compose.foundation.text.IMpOqqn.eLbhX59K(androidx.compose.foundation.text.IMpOqqn.dUI84.eszJ2B0a(), 0, null, 0, androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.aXYSYCVY(), null, null, null, 119, null);
                sFMiYaMK94T.rJCQt16(-120173747);
                if ((3670016 & i19) == 1048576) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.RkdvoZ rkdvoZ2 = new androidx.compose.foundation.text.RkdvoZ((Function1) objSgXstV6, null, null, null, null, null, 62, null);
                net.one97.paytm.design.v3.components.compose.CPitRVD cPitRVD2 = new net.one97.paytm.design.v3.components.compose.CPitRVD(0.0f, null, 30, null, null, 27, null);
                sFMiYaMK94T.rJCQt16(-120200045);
                if (i20 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i19 & 112) == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                Function1 function8 = (Function1) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-120184173);
                if ((i19 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                } else {
                    objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                sFMiYaMK94T.uYRSwDm();
                Function0 function9 = function3;
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.focus.LksRT6 lksRT11 = lksRT8;
                net.one97.paytm.design.v3.components.compose.Q5YIo.fk0tr(cWlPQz9uDUI85, function8, null, aAnYcst2, cPitRVD2, true, false, 0, 0, 0, null, lksRT11, (Function0) objSgXstV8, null, null, null, false, null, null, false, false, null, iMpOqqnELbhX59K2, rkdvoZ2, 0, null, false, 0L, null, false, sFMiYa2, (BUkEd.AAnYcst.eLbhX59K << 9) | 221184, (i19 >> 9) & 112, 0, 1061152708);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function9;
                lksRT9 = lksRT11;
            } else {
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    lksRT8 = null;
                } else {
                    lksRT8 = lksRT7;
                }
                if (i15 != 0) {
                    function2 = null;
                }
                if (i17 != 0) {
                    function3 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(117588491, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.SelectScreenInlineSearchBar (SelectScreenInlineSearchBar.kt:36)");
                }
                sFMiYaMK94T.rJCQt16(949460797);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    i19 = i12;
                    objSgXstV = AWBQ0Hz.ivfTYNl(new androidx.compose.ui.text.input.CWlPQz9u(query, androidx.compose.ui.text.ECK8f.eszJ2B0a(query.length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    i19 = i12;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(949464903);
                i20 = i19 & 14;
                if (i20 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(query, (Function2) objSgXstV2, sFMiYaMK94T, i20);
                sFMiYaMK94T.rJCQt16(949470076);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(949476157);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.IJQvNt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh3, true, (Function1) objSgXstV4), "net.one97.paytm:id/search-bar");
                Unit unit3 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(949478937);
                if ((458752 & i19) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhEszJ2B0a3, unit3, (Function2) objSgXstV5);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uDUI86 = dUI84(fjjWA4N);
                BUkEd.AAnYcst aAnYcst3 = new BUkEd.AAnYcst(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_search_or_add_new_tag, sFMiYaMK94T, 0));
                androidx.compose.foundation.text.IMpOqqn iMpOqqnELbhX59K3 = androidx.compose.foundation.text.IMpOqqn.eLbhX59K(androidx.compose.foundation.text.IMpOqqn.dUI84.eszJ2B0a(), 0, null, 0, androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.aXYSYCVY(), null, null, null, 119, null);
                sFMiYaMK94T.rJCQt16(-120173747);
                if ((3670016 & i19) == 1048576) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.RkdvoZ rkdvoZ3 = new androidx.compose.foundation.text.RkdvoZ((Function1) objSgXstV6, null, null, null, null, null, 62, null);
                net.one97.paytm.design.v3.components.compose.CPitRVD cPitRVD3 = new net.one97.paytm.design.v3.components.compose.CPitRVD(0.0f, null, 30, null, null, 27, null);
                sFMiYaMK94T.rJCQt16(-120200045);
                if (i20 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i19 & 112) == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                Function1 function10 = (Function1) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-120184173);
                if ((i19 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                } else {
                    objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                sFMiYaMK94T.uYRSwDm();
                Function0 function11 = function3;
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.focus.LksRT6 lksRT12 = lksRT8;
                net.one97.paytm.design.v3.components.compose.Q5YIo.fk0tr(cWlPQz9uDUI86, function10, null, aAnYcst3, cPitRVD3, true, false, 0, 0, 0, null, lksRT12, (Function0) objSgXstV8, null, null, null, false, null, null, false, false, null, iMpOqqnELbhX59K3, rkdvoZ3, 0, null, false, 0L, null, false, sFMiYa2, (BUkEd.AAnYcst.eLbhX59K << 9) | 221184, (i19 >> 9) & 112, 0, 1061152708);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function11;
                lksRT9 = lksRT12;
            }
            function5 = function2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.PNhZ1c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VaiTyLF.qLLw0g(query, onQueryChanged, onClearClicked, jqavh4, lksRT9, function5, function4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        i13 = i11 & 16;
        if (i13 != 0) {
            if ((i10 & 24576) == 0) {
                lksRT7 = lksRT6;
                if (sFMiYaMK94T.mTWLV(lksRT7)) {
                    i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i14 = 8192;
                }
                i12 |= i14;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                i12 |= 196608;
                function2 = function0;
            } else {
                function2 = function0;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
            }
            i17 = i11 & 64;
            if (i17 != 0) {
                i12 |= 1572864;
                function3 = function1;
            } else {
                function3 = function1;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
            }
            if ((i12 & 599187) == 599186) {
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    lksRT8 = null;
                } else {
                    lksRT8 = lksRT7;
                }
                if (i15 != 0) {
                    function2 = null;
                }
                if (i17 != 0) {
                    function3 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(117588491, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.SelectScreenInlineSearchBar (SelectScreenInlineSearchBar.kt:36)");
                }
                sFMiYaMK94T.rJCQt16(949460797);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    i19 = i12;
                    objSgXstV = AWBQ0Hz.ivfTYNl(new androidx.compose.ui.text.input.CWlPQz9u(query, androidx.compose.ui.text.ECK8f.eszJ2B0a(query.length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    i19 = i12;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(949464903);
                i20 = i19 & 14;
                if (i20 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(query, (Function2) objSgXstV2, sFMiYaMK94T, i20);
                sFMiYaMK94T.rJCQt16(949470076);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(949476157);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.IJQvNt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh3, true, (Function1) objSgXstV4), "net.one97.paytm:id/search-bar");
                Unit unit4 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(949478937);
                if ((458752 & i19) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhEszJ2B0a4, unit4, (Function2) objSgXstV5);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uDUI87 = dUI84(fjjWA4N);
                BUkEd.AAnYcst aAnYcst4 = new BUkEd.AAnYcst(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_search_or_add_new_tag, sFMiYaMK94T, 0));
                androidx.compose.foundation.text.IMpOqqn iMpOqqnELbhX59K4 = androidx.compose.foundation.text.IMpOqqn.eLbhX59K(androidx.compose.foundation.text.IMpOqqn.dUI84.eszJ2B0a(), 0, null, 0, androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.aXYSYCVY(), null, null, null, 119, null);
                sFMiYaMK94T.rJCQt16(-120173747);
                if ((3670016 & i19) == 1048576) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.RkdvoZ rkdvoZ4 = new androidx.compose.foundation.text.RkdvoZ((Function1) objSgXstV6, null, null, null, null, null, 62, null);
                net.one97.paytm.design.v3.components.compose.CPitRVD cPitRVD4 = new net.one97.paytm.design.v3.components.compose.CPitRVD(0.0f, null, 30, null, null, 27, null);
                sFMiYaMK94T.rJCQt16(-120200045);
                if (i20 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i19 & 112) == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                Function1 function12 = (Function1) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-120184173);
                if ((i19 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                } else {
                    objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                sFMiYaMK94T.uYRSwDm();
                Function0 function13 = function3;
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.focus.LksRT6 lksRT13 = lksRT8;
                net.one97.paytm.design.v3.components.compose.Q5YIo.fk0tr(cWlPQz9uDUI87, function12, null, aAnYcst4, cPitRVD4, true, false, 0, 0, 0, null, lksRT13, (Function0) objSgXstV8, null, null, null, false, null, null, false, false, null, iMpOqqnELbhX59K4, rkdvoZ4, 0, null, false, 0L, null, false, sFMiYa2, (BUkEd.AAnYcst.eLbhX59K << 9) | 221184, (i19 >> 9) & 112, 0, 1061152708);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function13;
                lksRT9 = lksRT13;
            } else {
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    lksRT8 = null;
                } else {
                    lksRT8 = lksRT7;
                }
                if (i15 != 0) {
                    function2 = null;
                }
                if (i17 != 0) {
                    function3 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(117588491, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.SelectScreenInlineSearchBar (SelectScreenInlineSearchBar.kt:36)");
                }
                sFMiYaMK94T.rJCQt16(949460797);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    i19 = i12;
                    objSgXstV = AWBQ0Hz.ivfTYNl(new androidx.compose.ui.text.input.CWlPQz9u(query, androidx.compose.ui.text.ECK8f.eszJ2B0a(query.length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    i19 = i12;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(949464903);
                i20 = i19 & 14;
                if (i20 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(query, (Function2) objSgXstV2, sFMiYaMK94T, i20);
                sFMiYaMK94T.rJCQt16(949470076);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(949476157);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.IJQvNt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh3, true, (Function1) objSgXstV4), "net.one97.paytm:id/search-bar");
                Unit unit5 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(949478937);
                if ((458752 & i19) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhEszJ2B0a5, unit5, (Function2) objSgXstV5);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR6.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR6.dUI84());
                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uDUI88 = dUI84(fjjWA4N);
                BUkEd.AAnYcst aAnYcst5 = new BUkEd.AAnYcst(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_search_or_add_new_tag, sFMiYaMK94T, 0));
                androidx.compose.foundation.text.IMpOqqn iMpOqqnELbhX59K5 = androidx.compose.foundation.text.IMpOqqn.eLbhX59K(androidx.compose.foundation.text.IMpOqqn.dUI84.eszJ2B0a(), 0, null, 0, androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.aXYSYCVY(), null, null, null, 119, null);
                sFMiYaMK94T.rJCQt16(-120173747);
                if ((3670016 & i19) == 1048576) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.RkdvoZ rkdvoZ5 = new androidx.compose.foundation.text.RkdvoZ((Function1) objSgXstV6, null, null, null, null, null, 62, null);
                net.one97.paytm.design.v3.components.compose.CPitRVD cPitRVD5 = new net.one97.paytm.design.v3.components.compose.CPitRVD(0.0f, null, 30, null, null, 27, null);
                sFMiYaMK94T.rJCQt16(-120200045);
                if (i20 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i19 & 112) == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                Function1 function14 = (Function1) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-120184173);
                if ((i19 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                } else {
                    objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                sFMiYaMK94T.uYRSwDm();
                Function0 function15 = function3;
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.focus.LksRT6 lksRT14 = lksRT8;
                net.one97.paytm.design.v3.components.compose.Q5YIo.fk0tr(cWlPQz9uDUI88, function14, null, aAnYcst5, cPitRVD5, true, false, 0, 0, 0, null, lksRT14, (Function0) objSgXstV8, null, null, null, false, null, null, false, false, null, iMpOqqnELbhX59K5, rkdvoZ5, 0, null, false, 0L, null, false, sFMiYa2, (BUkEd.AAnYcst.eLbhX59K << 9) | 221184, (i19 >> 9) & 112, 0, 1061152708);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function15;
                lksRT9 = lksRT14;
            }
            function5 = function2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.PNhZ1c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VaiTyLF.qLLw0g(query, onQueryChanged, onClearClicked, jqavh4, lksRT9, function5, function4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        lksRT7 = lksRT6;
        i15 = i11 & 32;
        if (i15 != 0) {
            i12 |= 196608;
            function2 = function0;
        } else {
            function2 = function0;
            if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i12 |= i16;
            }
        }
        i17 = i11 & 64;
        if (i17 != 0) {
            i12 |= 1572864;
            function3 = function1;
        } else {
            function3 = function1;
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i12 |= i18;
            }
        }
        if ((i12 & 599187) == 599186) {
            if (i21 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                lksRT8 = null;
            } else {
                lksRT8 = lksRT7;
            }
            if (i15 != 0) {
                function2 = null;
            }
            if (i17 != 0) {
                function3 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(117588491, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.SelectScreenInlineSearchBar (SelectScreenInlineSearchBar.kt:36)");
            }
            sFMiYaMK94T.rJCQt16(949460797);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                i19 = i12;
                objSgXstV = AWBQ0Hz.ivfTYNl(new androidx.compose.ui.text.input.CWlPQz9u(query, androidx.compose.ui.text.ECK8f.eszJ2B0a(query.length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                i19 = i12;
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(949464903);
            i20 = i19 & 14;
            if (i20 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(query, (Function2) objSgXstV2, sFMiYaMK94T, i20);
            sFMiYaMK94T.rJCQt16(949470076);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(949476157);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.IJQvNt
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VaiTyLF.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh3, true, (Function1) objSgXstV4), "net.one97.paytm:id/search-bar");
            Unit unit6 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(949478937);
            if ((458752 & i19) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhEszJ2B0a6, unit6, (Function2) objSgXstV5);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR7.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uDUI89 = dUI84(fjjWA4N);
            BUkEd.AAnYcst aAnYcst6 = new BUkEd.AAnYcst(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_search_or_add_new_tag, sFMiYaMK94T, 0));
            androidx.compose.foundation.text.IMpOqqn iMpOqqnELbhX59K6 = androidx.compose.foundation.text.IMpOqqn.eLbhX59K(androidx.compose.foundation.text.IMpOqqn.dUI84.eszJ2B0a(), 0, null, 0, androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.aXYSYCVY(), null, null, null, 119, null);
            sFMiYaMK94T.rJCQt16(-120173747);
            if ((3670016 & i19) == 1048576) {
                z12 = true;
            } else {
                z12 = false;
            }
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.text.RkdvoZ rkdvoZ6 = new androidx.compose.foundation.text.RkdvoZ((Function1) objSgXstV6, null, null, null, null, null, 62, null);
            net.one97.paytm.design.v3.components.compose.CPitRVD cPitRVD6 = new net.one97.paytm.design.v3.components.compose.CPitRVD(0.0f, null, 30, null, null, 27, null);
            sFMiYaMK94T.rJCQt16(-120200045);
            if (i20 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((i19 & 112) == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z13 | z14;
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (z15) {
                objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            Function1 function16 = (Function1) objSgXstV7;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-120184173);
            if ((i19 & 896) == 256) {
                z16 = true;
            } else {
                z16 = false;
            }
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (z16) {
                objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV8);
            } else {
                objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            sFMiYaMK94T.uYRSwDm();
            Function0 function17 = function3;
            jqavh4 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.focus.LksRT6 lksRT15 = lksRT8;
            net.one97.paytm.design.v3.components.compose.Q5YIo.fk0tr(cWlPQz9uDUI89, function16, null, aAnYcst6, cPitRVD6, true, false, 0, 0, 0, null, lksRT15, (Function0) objSgXstV8, null, null, null, false, null, null, false, false, null, iMpOqqnELbhX59K6, rkdvoZ6, 0, null, false, 0L, null, false, sFMiYa2, (BUkEd.AAnYcst.eLbhX59K << 9) | 221184, (i19 >> 9) & 112, 0, 1061152708);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function4 = function17;
            lksRT9 = lksRT15;
        } else {
            if (i21 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                lksRT8 = null;
            } else {
                lksRT8 = lksRT7;
            }
            if (i15 != 0) {
                function2 = null;
            }
            if (i17 != 0) {
                function3 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(117588491, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.SelectScreenInlineSearchBar (SelectScreenInlineSearchBar.kt:36)");
            }
            sFMiYaMK94T.rJCQt16(949460797);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                i19 = i12;
                objSgXstV = AWBQ0Hz.ivfTYNl(new androidx.compose.ui.text.input.CWlPQz9u(query, androidx.compose.ui.text.ECK8f.eszJ2B0a(query.length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                i19 = i12;
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(949464903);
            i20 = i19 & 14;
            if (i20 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(query, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(query, (Function2) objSgXstV2, sFMiYaMK94T, i20);
            sFMiYaMK94T.rJCQt16(949470076);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(949476157);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.IJQvNt
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VaiTyLF.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh3, true, (Function1) objSgXstV4), "net.one97.paytm:id/search-bar");
            Unit unit7 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(949478937);
            if ((458752 & i19) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new AAnYcst(function2, fjjWA4N2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhEszJ2B0a7, unit7, (Function2) objSgXstV5);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR8.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uDUI810 = dUI84(fjjWA4N);
            BUkEd.AAnYcst aAnYcst7 = new BUkEd.AAnYcst(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_search_or_add_new_tag, sFMiYaMK94T, 0));
            androidx.compose.foundation.text.IMpOqqn iMpOqqnELbhX59K7 = androidx.compose.foundation.text.IMpOqqn.eLbhX59K(androidx.compose.foundation.text.IMpOqqn.dUI84.eszJ2B0a(), 0, null, 0, androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.aXYSYCVY(), null, null, null, 119, null);
            sFMiYaMK94T.rJCQt16(-120173747);
            if ((3670016 & i19) == 1048576) {
                z12 = true;
            } else {
                z12 = false;
            }
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.D4KLUvX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VaiTyLF.oZ7qYn(function3, (androidx.compose.foundation.text.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.text.RkdvoZ rkdvoZ7 = new androidx.compose.foundation.text.RkdvoZ((Function1) objSgXstV6, null, null, null, null, null, 62, null);
            net.one97.paytm.design.v3.components.compose.CPitRVD cPitRVD7 = new net.one97.paytm.design.v3.components.compose.CPitRVD(0.0f, null, 30, null, null, 27, null);
            sFMiYaMK94T.rJCQt16(-120200045);
            if (i20 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((i19 & 112) == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z13 | z14;
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (z15) {
                objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.KpPYc30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VaiTyLF.rjljd6i(query, onQueryChanged, fjjWA4N, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            Function1 function18 = (Function1) objSgXstV7;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-120184173);
            if ((i19 & 896) == 256) {
                z16 = true;
            } else {
                z16 = false;
            }
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (z16) {
                objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV8);
            } else {
                objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FtRxP0tp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VaiTyLF.zPJpxWz(onClearClicked, fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            sFMiYaMK94T.uYRSwDm();
            Function0 function19 = function3;
            jqavh4 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.focus.LksRT6 lksRT16 = lksRT8;
            net.one97.paytm.design.v3.components.compose.Q5YIo.fk0tr(cWlPQz9uDUI810, function18, null, aAnYcst7, cPitRVD7, true, false, 0, 0, 0, null, lksRT16, (Function0) objSgXstV8, null, null, null, false, null, null, false, false, null, iMpOqqnELbhX59K7, rkdvoZ7, 0, null, false, 0L, null, false, sFMiYa2, (BUkEd.AAnYcst.eLbhX59K << 9) | 221184, (i19 >> 9) & 112, 0, 1061152708);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function4 = function19;
            lksRT9 = lksRT16;
        }
        function5 = function2;
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.PNhZ1c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VaiTyLF.qLLw0g(query, onQueryChanged, onClearClicked, jqavh4, lksRT9, function5, function4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String oyaOvpOs(String str) {
        return new Regex("[\\r\\n]+").replace(new Regex("\\s+").replace(StringsKt.trimStart((CharSequence) str).toString(), " "), "");
    }

    public static final void q1ORKN(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u) {
        fjjWA4N.setValue(cWlPQz9u);
    }

    public static final Unit qLLw0g(String str, Function1 function1, Function0 function0, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.focus.LksRT6 lksRT6, Function0 function2, Function0 function3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        osx7Pl0E(str, function1, function0, jqavh, lksRT6, function2, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(String str, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.text.input.CWlPQz9u newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        String strOyaOvpOs = oyaOvpOs(newValue.oZ7qYn());
        q1ORKN(fjjWA4N, androidx.compose.ui.text.input.CWlPQz9u.zDWsfFRp(newValue, strOyaOvpOs, androidx.compose.ui.text.ECK8f.eszJ2B0a(strOyaOvpOs.length()), null, 4, null));
        if (!Intrinsics.areEqual(strOyaOvpOs, str)) {
            function1.invoke(strOyaOvpOs);
        }
        return Unit.INSTANCE;
    }

    public static final boolean uTIfLNK0(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final void uYRSwDm(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit yxejkub(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N) {
        q1ORKN(fjjWA4N, new androidx.compose.ui.text.input.CWlPQz9u("", androidx.compose.ui.text.ECK8f.eszJ2B0a(0), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null));
        function0.invoke();
        return Unit.INSTANCE;
    }
}
