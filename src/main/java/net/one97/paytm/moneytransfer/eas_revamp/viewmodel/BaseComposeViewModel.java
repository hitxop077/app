package net.one97.paytm.moneytransfer.eas_revamp.viewmodel;

import Je.HicDZW.AAnYcst;
import Je.HicDZW.MY3jR;
import Je.HicDZW.RFQ3AA8;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CuakH3s9;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u0003*\b\b\u0002\u0010\u0006*\u00020\u00052\u00020\u0007B1\u0012\u0006\u0010\b\u001a\u00028\u0000\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00028\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00028\u0001¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR&\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010'R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00028\u0000008F¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas_revamp/viewmodel/BaseComposeViewModel;", "LJe/HicDZW$RFQ3AA8;", "State", "LJe/HicDZW$AAnYcst;", "Event", "LJe/HicDZW$MY3jR;", "Effect", "Landroidx/lifecycle/AndroidViewModel;", "initialState", "LJe/HicDZW;", "reducer", "Landroid/app/Application;", "application", "<init>", "(LJe/HicDZW$RFQ3AA8;LJe/HicDZW;Landroid/app/Application;)V", "effect", "", "ueK9oLv", "(LJe/HicDZW$MY3jR;)V", GAUtil.EVENT, "vY04b", "(LJe/HicDZW$AAnYcst;)V", "i8UtiT", "n40GqHTQ", "", "pRC4y", "(LJe/HicDZW$AAnYcst;)Z", "njNibPNp", "LJe/HicDZW;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "vo5p9AUA", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_state", "Lkotlinx/coroutines/flow/AliKj1I;", "gmzPK", "Lkotlinx/coroutines/flow/AliKj1I;", "_event", "Lkotlinx/coroutines/channels/W7Cnq5;", "zYD7SXW6", "Lkotlinx/coroutines/channels/W7Cnq5;", "_effects", "Lkotlinx/coroutines/flow/HicDZW;", "xINpNt2d", "Lkotlinx/coroutines/flow/HicDZW;", "wsnPLH", "()Lkotlinx/coroutines/flow/HicDZW;", "fdmP9GD", "_eventChannel", "Lkotlinx/coroutines/flow/CWlPQz9u;", "mdZSo", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "state", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseComposeViewModel<State extends Je.HicDZW.RFQ3AA8, Event extends Je.HicDZW.AAnYcst, Effect extends Je.HicDZW.MY3jR> extends AndroidViewModel {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final kotlinx.coroutines.channels.W7Cnq5 _eventChannel;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AliKj1I _event;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Je.HicDZW reducer;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final ItX6BnZf _state;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.HicDZW effect;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final kotlinx.coroutines.channels.W7Cnq5 _effects;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        Object L$0;
        int label;
        final /* synthetic */ BaseComposeViewModel<State, Event, Effect> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(BaseComposeViewModel<State, Event, Effect> baseComposeViewModel, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.this$0 = baseComposeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0033 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x003c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0031 -> B:12:0x0034). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r4.L$0
                kotlinx.coroutines.channels.HicDZW r1 = (kotlinx.coroutines.channels.HicDZW) r1
                kotlin.ResultKt.throwOnFailure(r5)
                goto L34
            L13:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1b:
                kotlin.ResultKt.throwOnFailure(r5)
                net.one97.paytm.moneytransfer.eas_revamp.viewmodel.BaseComposeViewModel<State extends Je.HicDZW$RFQ3AA8, Event extends Je.HicDZW$AAnYcst, Effect extends Je.HicDZW$MY3jR> r5 = r4.this$0
                kotlinx.coroutines.channels.W7Cnq5 r5 = net.one97.paytm.moneytransfer.eas_revamp.viewmodel.BaseComposeViewModel.hdY4U1I(r5)
                kotlinx.coroutines.channels.HicDZW r5 = r5.iterator()
                r1 = r5
            L29:
                r4.L$0 = r1
                r4.label = r2
                java.lang.Object r5 = r1.eszJ2B0a(r4)
                if (r5 != r0) goto L34
                return r0
            L34:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L48
                java.lang.Object r5 = r1.next()
                Je.HicDZW$AAnYcst r5 = (Je.HicDZW.AAnYcst) r5
                net.one97.paytm.moneytransfer.eas_revamp.viewmodel.BaseComposeViewModel<State extends Je.HicDZW$RFQ3AA8, Event extends Je.HicDZW$AAnYcst, Effect extends Je.HicDZW$MY3jR> r3 = r4.this$0
                net.one97.paytm.moneytransfer.eas_revamp.viewmodel.BaseComposeViewModel.q621agW(r3, r5)
                goto L29
            L48:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.viewmodel.BaseComposeViewModel.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseComposeViewModel(State initialState, Je.HicDZW reducer, Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        Intrinsics.checkNotNullParameter(application, "application");
        this.reducer = reducer;
        this._state = FsJiNjAN.eszJ2B0a(initialState);
        this._event = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        kotlinx.coroutines.channels.W7Cnq5 w7Cnq5AXYSYCVY = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(-1, null, null, 6, null);
        this._effects = w7Cnq5AXYSYCVY;
        this.effect = kotlinx.coroutines.flow.Lx1jI.gOqrBax(w7Cnq5AXYSYCVY);
        this._eventChannel = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(IntCompanionObject.MAX_VALUE, null, null, 6, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(this, null), 3, null);
    }

    public final void i8UtiT(Je.HicDZW.AAnYcst event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (pRC4y(event)) {
            n40GqHTQ(event);
        } else {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(this._eventChannel.eLbhX59K(event));
        }
    }

    public final CWlPQz9u mdZSo() {
        return kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(this._state);
    }

    public final void n40GqHTQ(Je.HicDZW.AAnYcst event) {
        Pair pairEszJ2B0a = this.reducer.eszJ2B0a((Je.HicDZW.RFQ3AA8) this._state.getValue(), event);
        Je.HicDZW.RFQ3AA8 rfq3aa8 = (Je.HicDZW.RFQ3AA8) pairEszJ2B0a.component1();
        Je.HicDZW.MY3jR mY3jR = (Je.HicDZW.MY3jR) pairEszJ2B0a.component2();
        this._state.eLbhX59K(rfq3aa8);
        if (mY3jR != null) {
            ueK9oLv(mY3jR);
        }
    }

    public final boolean pRC4y(Je.HicDZW.AAnYcst event) {
        return (event instanceof kf.MY3jR.RFQ3AA8.GU39Hcg) || (event instanceof kf.MY3jR.RFQ3AA8.H8UuVVi) || (event instanceof kf.MY3jR.RFQ3AA8.XbU7b) || (event instanceof kf.MY3jR.RFQ3AA8.RkdvoZ) || (event instanceof kf.MY3jR.RFQ3AA8.Gyx10a);
    }

    public final void ueK9oLv(Je.HicDZW.MY3jR effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this._effects.eLbhX59K(effect);
    }

    public final void vY04b(Je.HicDZW.AAnYcst event) {
        Intrinsics.checkNotNullParameter(event, "event");
        i8UtiT(event);
    }

    /* JADX INFO: renamed from: wsnPLH, reason: from getter */
    public final kotlinx.coroutines.flow.HicDZW getEffect() {
        return this.effect;
    }
}
