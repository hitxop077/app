package net.one97.paytm.home;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.LV4CzgpJ;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.PxxW8Q1;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.deeplink.PDDeeplinkHandler;
import net.one97.paytm.pd.search.DiscoverySearchProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b implements net.one97.paytm.pd.search.MY3jR {
    public String aXYSYCVY;
    public final QLaNltKD dUI84;
    public long eLbhX59K;
    public Context eszJ2B0a;
    public int ivfTYNl;
    public IDClkQ0 oZ7qYn;
    public Vm.RFQ3AA8 osx7Pl0E;
    public final Lazy rjljd6i;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $searchQuery;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.home.XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1630MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $searchQuery;
            int label;
            final /* synthetic */ XbU7b this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1630MY3jR(XbU7b xbU7b, String str, Continuation<? super C1630MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = xbU7b;
                this.$searchQuery = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1630MY3jR(this.this$0, this.$searchQuery, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    DiscoverySearchProvider discoverySearchProviderDUI84 = this.this$0.dUI84();
                    String str = this.$searchQuery;
                    int iRjljd6i = this.this$0.rjljd6i();
                    int iIvfTYNl = this.this$0.ivfTYNl();
                    long jOsx7Pl0E = this.this$0.osx7Pl0E();
                    this.label = 1;
                    if (discoverySearchProviderDUI84.m7KrVcu(str, null, iRjljd6i, iIvfTYNl, jOsx7Pl0E, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1630MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$searchQuery = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new MY3jR(this.$searchQuery, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    C1630MY3jR c1630MY3jR = new C1630MY3jR(XbU7b.this, this.$searchQuery, null);
                    this.label = 1;
                    if (PxxW8Q1.eLbhX59K(10000L, c1630MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (LV4CzgpJ unused) {
                Vm.RFQ3AA8 rfq3aa8OZ7qYn = XbU7b.this.oZ7qYn();
                if (rfq3aa8OZ7qYn != null) {
                    rfq3aa8OZ7qYn.oZ7qYn();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public XbU7b(Context context, String sourceName, long j10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        this.eszJ2B0a = context;
        this.aXYSYCVY = sourceName;
        this.eLbhX59K = j10;
        this.zDWsfFRp = i10;
        this.ivfTYNl = i11;
        this.dUI84 = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null));
        this.rjljd6i = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.home.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.qLLw0g(this.njNibPNp);
            }
        });
    }

    public static final DiscoverySearchProvider qLLw0g(XbU7b xbU7b) {
        return PDDeeplinkHandler.eszJ2B0a.eLbhX59K(xbU7b.eszJ2B0a, xbU7b.dUI84, new MPCChatSourceTracker(xbU7b.aXYSYCVY, CJRCommonNetworkCall.VerticalId.HOME, null, null, 12, null), xbU7b);
    }

    @Override // net.one97.paytm.pd.search.MY3jR
    public void aXYSYCVY(List items, net.one97.paytm.searchv2.model.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (aAnYcst != null) {
            aAnYcst.name();
        }
        Objects.toString(items);
        Vm.RFQ3AA8 rfq3aa8 = this.osx7Pl0E;
        if (rfq3aa8 != null) {
            rfq3aa8.eLbhX59K(items, aAnYcst);
        }
    }

    public final DiscoverySearchProvider dUI84() {
        return (DiscoverySearchProvider) this.rjljd6i.getValue();
    }

    @Override // net.one97.paytm.pd.search.MY3jR
    public void eszJ2B0a() {
        Vm.RFQ3AA8 rfq3aa8 = this.osx7Pl0E;
        if (rfq3aa8 != null) {
            rfq3aa8.rjljd6i();
        }
    }

    public final int ivfTYNl() {
        return this.ivfTYNl;
    }

    public final Vm.RFQ3AA8 oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final long osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final void q1ORKN(Vm.RFQ3AA8 rfq3aa8) {
        this.osx7Pl0E = rfq3aa8;
    }

    public final int rjljd6i() {
        return this.zDWsfFRp;
    }

    public final void zPJpxWz(String searchQuery) {
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        IDClkQ0 iDClkQ0 = this.oZ7qYn;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.oZ7qYn = Lx1jI.zDWsfFRp(this.dUI84, null, null, new MY3jR(searchQuery, null), 3, null);
    }
}
