package net.one97.paytm.scanner.fastscan.delegates;

import kotlin.Function;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;
import net.one97.paytm.scanner.viewmodel.PaySendWalletViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RNKsLmd {
    public final net.one97.paytm.scanner.fastscan.AXWzg4r eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RNKsLmd.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RNKsLmd.this.eszJ2B0a.mCGnzV2j();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RNKsLmd.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RNKsLmd.this.eszJ2B0a.gVPJ4();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RNKsLmd(net.one97.paytm.scanner.fastscan.AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = fragment;
    }

    public static final Unit oZ7qYn(RNKsLmd rNKsLmd, Pair pair) {
        androidx.lifecycle.AfGFIA afGFIAUeK9oLv;
        if (pair.getFirst() == null) {
            return Unit.INSTANCE;
        }
        Integer num = (Integer) pair.getFirst();
        if (num != null && num.intValue() == 1) {
            rNKsLmd.eszJ2B0a.h0P4LE();
        } else if (num != null && num.intValue() == 2) {
            rNKsLmd.eszJ2B0a.ag50RLn1();
        } else if (num != null && num.intValue() == 3) {
            PaySendWalletViewModel paySendWalletViewModelGPR8wSDL = rNKsLmd.eszJ2B0a.gPR8wSDL();
            String str = (String) pair.getSecond();
            if (str == null) {
                str = "";
            }
            paySendWalletViewModelGPR8wSDL.j7Fl83(str);
        }
        BaseScanViewModel baseScanViewModelYx4qN1St = rNKsLmd.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St != null && (afGFIAUeK9oLv = baseScanViewModelYx4qN1St.ueK9oLv()) != null) {
            afGFIAUeK9oLv.postValue(new Pair(null, null));
        }
        return Unit.INSTANCE;
    }

    public static final void q1ORKN(RNKsLmd rNKsLmd, net.one97.paytm.scanner.QRHandler.XbU7b xbU7b) {
        if (xbU7b != null) {
            rNKsLmd.eszJ2B0a.aIDER().rJCQt16(xbU7b, "", false);
        }
    }

    public static final void qLLw0g(RNKsLmd rNKsLmd, boolean z10) {
        rNKsLmd.eszJ2B0a.eHqOrL0f(true);
        if (z10) {
            rNKsLmd.eszJ2B0a.hjl7J();
        }
    }

    public static final void uTIfLNK0(RNKsLmd rNKsLmd, Boolean bool) {
        rNKsLmd.eszJ2B0a.gPR8wSDL().m9CVKvQy(bool.booleanValue());
    }

    public static final Unit zPJpxWz(RNKsLmd rNKsLmd, Pair pair) {
        String strIvfTYNl;
        BaseScanViewModel baseScanViewModelYx4qN1St;
        if (pair == null) {
            return Unit.INSTANCE;
        }
        rNKsLmd.eszJ2B0a.gPR8wSDL().mbqfW();
        net.one97.paytm.scanner.QRHandler.XbU7b xbU7b = (net.one97.paytm.scanner.QRHandler.XbU7b) pair.getSecond();
        net.one97.paytm.scanner.fastscan.I1KGSb0S i1KGSb0S = (net.one97.paytm.scanner.fastscan.I1KGSb0S) pair.getFirst();
        if (i1KGSb0S != null && (strIvfTYNl = i1KGSb0S.ivfTYNl()) != null) {
            if (!rNKsLmd.eszJ2B0a.k3ZBqHt3() && (baseScanViewModelYx4qN1St = rNKsLmd.eszJ2B0a.yx4qN1St()) != null && baseScanViewModelYx4qN1St.i8UtiT()) {
                rNKsLmd.eszJ2B0a.uQYm2Wum();
            }
            rNKsLmd.eszJ2B0a.aIDER().rJCQt16(xbU7b, strIvfTYNl, rNKsLmd.eszJ2B0a.k3ZBqHt3());
        }
        return Unit.INSTANCE;
    }

    public final void dUI84() {
        androidx.lifecycle.AfGFIA afGFIAUeK9oLv;
        BaseScanViewModel baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St == null || (afGFIAUeK9oLv = baseScanViewModelYx4qN1St.ueK9oLv()) == null) {
            return;
        }
        afGFIAUeK9oLv.observe(this.eszJ2B0a.getViewLifecycleOwner(), new MY3jR(new Function1() { // from class: net.one97.paytm.scanner.fastscan.delegates.AfGFIA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RNKsLmd.oZ7qYn(this.njNibPNp, (Pair) obj);
            }
        }));
    }

    public final void rjljd6i() {
        androidx.lifecycle.AfGFIA afGFIAKHUok5hr;
        kotlinx.coroutines.flow.Qq2TyU2J qq2TyU2JVZ7b2;
        kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a;
        kotlinx.coroutines.flow.HicDZW hicDZWRrOpSI;
        kotlinx.coroutines.flow.Qq2TyU2J qq2TyU2JHk3cm;
        kotlinx.coroutines.flow.HicDZW hicDZWRrOpSI2;
        androidx.lifecycle.AfGFIA afGFIAZnIff;
        BaseScanViewModel baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St != null) {
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.eszJ2B0a.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            baseScanViewModelYx4qN1St.t6NhO2(viewLifecycleOwner, this.eszJ2B0a.oUtADv(), this.eszJ2B0a.k3ZBqHt3());
        }
        BaseScanViewModel baseScanViewModelYx4qN1St2 = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St2 != null && (afGFIAZnIff = baseScanViewModelYx4qN1St2.znIff()) != null) {
            afGFIAZnIff.observe(this.eszJ2B0a.getViewLifecycleOwner(), new MY3jR(new Function1() { // from class: net.one97.paytm.scanner.fastscan.delegates.GMtmhHQ
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RNKsLmd.zPJpxWz(this.njNibPNp, (Pair) obj);
                }
            }));
        }
        BaseScanViewModel baseScanViewModelYx4qN1St3 = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St3 != null && (qq2TyU2JHk3cm = baseScanViewModelYx4qN1St3.hk3cm()) != null && (hicDZWRrOpSI2 = kotlinx.coroutines.flow.Lx1jI.rrOpSI(qq2TyU2JHk3cm, new AAnYcst(null))) != null) {
            androidx.lifecycle.RkdvoZ viewLifecycleOwner2 = this.eszJ2B0a.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(hicDZWRrOpSI2, androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner2));
        }
        BaseScanViewModel baseScanViewModelYx4qN1St4 = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St4 != null && (qq2TyU2JVZ7b2 = baseScanViewModelYx4qN1St4.vZ7b2()) != null && (hicDZWEszJ2B0a = androidx.lifecycle.JQAVH.eszJ2B0a(qq2TyU2JVZ7b2, this.eszJ2B0a.getViewLifecycleOwner().getLifecycle(), androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED)) != null && (hicDZWRrOpSI = kotlinx.coroutines.flow.Lx1jI.rrOpSI(hicDZWEszJ2B0a, new RFQ3AA8(null))) != null) {
            androidx.lifecycle.RkdvoZ viewLifecycleOwner3 = this.eszJ2B0a.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(hicDZWRrOpSI, androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner3));
        }
        net.one97.paytm.upi.transaction.mandate.utils.JQAVH closeScannerOnSlideDown = this.eszJ2B0a.gPR8wSDL().getCloseScannerOnSlideDown();
        if (closeScannerOnSlideDown != null) {
            androidx.lifecycle.RkdvoZ viewLifecycleOwner4 = this.eszJ2B0a.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
            closeScannerOnSlideDown.observe(viewLifecycleOwner4, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.scanner.fastscan.delegates.ZKBAd
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    RNKsLmd.qLLw0g(this.njNibPNp, ((Boolean) obj).booleanValue());
                }
            });
        }
        androidx.lifecycle.AfGFIA handleDeeplinkOperation = this.eszJ2B0a.gPR8wSDL().getHandleDeeplinkOperation();
        if (handleDeeplinkOperation != null) {
            handleDeeplinkOperation.observe(this.eszJ2B0a.getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.scanner.fastscan.delegates.EY5bX
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    RNKsLmd.q1ORKN(this.njNibPNp, (net.one97.paytm.scanner.QRHandler.XbU7b) obj);
                }
            });
        }
        BaseScanViewModel baseScanViewModelYx4qN1St5 = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St5 != null && (afGFIAKHUok5hr = baseScanViewModelYx4qN1St5.kHUok5hr()) != null) {
            afGFIAKHUok5hr.observe(this.eszJ2B0a.getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.scanner.fastscan.delegates.Qq2TyU2J
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    RNKsLmd.uTIfLNK0(this.njNibPNp, (Boolean) obj);
                }
            });
        }
        this.eszJ2B0a.aIDER().sMxPLer();
    }
}
