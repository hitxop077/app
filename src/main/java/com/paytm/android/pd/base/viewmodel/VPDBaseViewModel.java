package com.paytm.android.pd.base.viewmodel;

import Ac.HicDZW;
import O3.RFQ3AA8;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J@\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\u0002\b\r¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/paytm/android/pd/base/viewmodel/VPDBaseViewModel;", "Landroidx/lifecycle/Q5YIo;", "LO3/RFQ3AA8;", "communicator", "<init>", "(LO3/RFQ3AA8;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/Function2;", "Lkotlinx/coroutines/QLaNltKD;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/IDClkQ0;", "wsnPLH", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/IDClkQ0;", "njNibPNp", "LO3/RFQ3AA8;", "hdY4U1I", "()LO3/RFQ3AA8;", "", "vo5p9AUA", "Z", "q621agW", "()Z", "isDebugBuild", "Lkotlinx/coroutines/QChIE25g;", "gmzPK", "Lkotlinx/coroutines/QChIE25g;", "exceptionHandler", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class VPDBaseViewModel extends Q5YIo {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final QChIE25g exceptionHandler;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final RFQ3AA8 communicator;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final boolean isDebugBuild;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AbstractCoroutineContextElement implements QChIE25g {
        public final /* synthetic */ VPDBaseViewModel njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(QChIE25g.MY3jR mY3jR, VPDBaseViewModel vPDBaseViewModel) {
            super(mY3jR);
            this.njNibPNp = vPDBaseViewModel;
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) throws Throwable {
            RuntimeException runtimeException = new RuntimeException("Failed in " + this.njNibPNp.getClass().getSimpleName() + " at CoroutineVMExceptionHandler", th2);
            HicDZW.zDWsfFRp(runtimeException);
            if (this.njNibPNp.getIsDebugBuild()) {
                runtimeException.printStackTrace();
                throw th2;
            }
        }
    }

    public VPDBaseViewModel(RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.communicator = communicator;
        this.isDebugBuild = StringsKt.contains((CharSequence) communicator.n84TFkA9(), (CharSequence) "debug", true);
        this.exceptionHandler = new MY3jR(QChIE25g.mK94T, this);
    }

    public static /* synthetic */ IDClkQ0 mdZSo(VPDBaseViewModel vPDBaseViewModel, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launch");
        }
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return vPDBaseViewModel.wsnPLH(coroutineContext, function2);
    }

    /* JADX INFO: renamed from: hdY4U1I, reason: from getter */
    public final RFQ3AA8 getCommunicator() {
        return this.communicator;
    }

    /* JADX INFO: renamed from: q621agW, reason: from getter */
    public final boolean getIsDebugBuild() {
        return this.isDebugBuild;
    }

    public final IDClkQ0 wsnPLH(CoroutineContext context, Function2 block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        return Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), context.plus(this.exceptionHandler), null, block, 2, null);
    }
}
