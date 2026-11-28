package p269io.ktor.client.call;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.QLaNltKD;
import p269io.ktor.client.statement.RFQ3AA8;
import p269io.ktor.utils.io.LNd998w;
import p317ka.GU39Hcg;
import p317ka.N1vNRFSd;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AAnYcst implements QLaNltKD {
    public static final /* synthetic */ AtomicIntegerFieldUpdater fdmP9GD;
    public static final p499qa.MY3jR vskcqLTQ;
    public static final MY3jR xINpNt2d = new MY3jR(0 == true ? 1 : 0);
    public RFQ3AA8 gmzPK;
    public final p269io.ktor.client.RFQ3AA8 njNibPNp;
    private volatile /* synthetic */ int received;
    public p317ka.AAnYcst vo5p9AUA;
    public final boolean zYD7SXW6;

    /* JADX INFO: renamed from: io.ktor.client.call.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1416AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C1416AAnYcst(Continuation<? super C1416AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eszJ2B0a(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        KType kTypeTypeOf = null;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            kTypeTypeOf = Reflection.typeOf(Object.class);
        } catch (Throwable unused) {
        }
        vskcqLTQ = new p499qa.MY3jR("CustomResponse", new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
        fdmP9GD = AtomicIntegerFieldUpdater.newUpdater(AAnYcst.class, "received");
    }

    public AAnYcst(p269io.ktor.client.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, LwAUqfUpxBRxY.ymStYtlqZel);
        this.njNibPNp = rfq3aa8;
        this.received = 0;
    }

    public static /* synthetic */ Object dUI84(AAnYcst aAnYcst, Continuation continuation) {
        return aAnYcst.ivfTYNl().aXYSYCVY();
    }

    public boolean aXYSYCVY() {
        return this.zYD7SXW6;
    }

    public final p269io.ktor.client.RFQ3AA8 eLbhX59K() {
        return this.njNibPNp;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a4, code lost:
    
        if (r7 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eszJ2B0a(p651va.MY3jR r6, kotlin.coroutines.Continuation r7) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p269io.ktor.client.call.AAnYcst.eszJ2B0a(va.MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return ivfTYNl().getCoroutineContext();
    }

    public final RFQ3AA8 ivfTYNl() {
        RFQ3AA8 rfq3aa8 = this.gmzPK;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("response");
        return null;
    }

    public final void oZ7qYn(p317ka.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.vo5p9AUA = aAnYcst;
    }

    public Object osx7Pl0E(Continuation continuation) {
        return dUI84(this, continuation);
    }

    public final void rjljd6i(RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        this.gmzPK = rfq3aa8;
    }

    public String toString() {
        return "HttpClientCall[" + zDWsfFRp().getUrl() + ", " + ivfTYNl().ivfTYNl() + ']';
    }

    public final p499qa.AAnYcst xh7Miikf() {
        return zDWsfFRp().xh7Miikf();
    }

    public final p317ka.AAnYcst zDWsfFRp() {
        p317ka.AAnYcst aAnYcst = this.vo5p9AUA;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("request");
        return null;
    }

    public final void zPJpxWz(RFQ3AA8 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        rjljd6i(response);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AAnYcst(p269io.ktor.client.RFQ3AA8 client, N1vNRFSd requestData, GU39Hcg responseData) {
        this(client);
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(responseData, "responseData");
        oZ7qYn(new p317ka.MY3jR(this, requestData));
        rjljd6i(new p269io.ktor.client.statement.MY3jR(this, responseData));
        p499qa.AAnYcst aAnYcstXh7Miikf = xh7Miikf();
        p499qa.MY3jR mY3jR = vskcqLTQ;
        aAnYcstXh7Miikf.aXYSYCVY(mY3jR);
        if (responseData.eszJ2B0a() instanceof LNd998w) {
            return;
        }
        xh7Miikf().eLbhX59K(mY3jR, responseData.eszJ2B0a());
    }
}
