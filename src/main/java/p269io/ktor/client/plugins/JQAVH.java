package p269io.ktor.client.plugins;

import java.io.IOException;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.IDClkQ0;
import p269io.ktor.client.statement.LNd998w;
import p269io.ktor.client.statement.XbU7b;
import p269io.ktor.util.pipeline.N1vNRFSd;
import p409na.JmXmcSi;
import p409na.W7Cnq5;
import p469pa.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends InputStream implements AutoCloseable {
            public final /* synthetic */ InputStream njNibPNp;

            public MY3jR(InputStream inputStream) {
                this.njNibPNp = inputStream;
            }

            @Override // java.io.InputStream
            public int available() {
                return this.njNibPNp.available();
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                super.close();
                this.njNibPNp.close();
            }

            @Override // java.io.InputStream
            public int read() {
                return this.njNibPNp.read();
            }

            @Override // java.io.InputStream
            public int read(byte[] b10, int i10, int i11) {
                Intrinsics.checkNotNullParameter(b10, "b");
                return this.njNibPNp.read(b10, i10, i11);
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, LNd998w lNd998w, Continuation<? super Unit> continuation) {
            AAnYcst aAnYcst = new AAnYcst(continuation);
            aAnYcst.L$0 = n1vNRFSd;
            aAnYcst.L$1 = lNd998w;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                N1vNRFSd n1vNRFSd = (N1vNRFSd) this.L$0;
                LNd998w lNd998w = (LNd998w) this.L$1;
                p651va.MY3jR mY3jREszJ2B0a = lNd998w.eszJ2B0a();
                Object objAXYSYCVY = lNd998w.aXYSYCVY();
                if (!(objAXYSYCVY instanceof p269io.ktor.utils.io.LNd998w)) {
                    return Unit.INSTANCE;
                }
                if (Intrinsics.areEqual(mY3jREszJ2B0a.eszJ2B0a(), Reflection.getOrCreateKotlinClass(InputStream.class))) {
                    LNd998w lNd998w2 = new LNd998w(mY3jREszJ2B0a, new MY3jR(p269io.ktor.utils.io.jvm.javaio.MY3jR.eszJ2B0a((p269io.ktor.utils.io.LNd998w) objAXYSYCVY, (IDClkQ0) ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).getCoroutineContext().get(IDClkQ0.eTQUrp))));
                    this.L$0 = null;
                    this.label = 1;
                    if (n1vNRFSd.ivfTYNl(lNd998w2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
    public static final class MY3jR extends RFQ3AA8.AbstractC2160RFQ3AA8 {
        public final W7Cnq5 aXYSYCVY;
        public final /* synthetic */ Object eLbhX59K;
        public final Long eszJ2B0a;

        public MY3jR(p317ka.LNd998w lNd998w, W7Cnq5 w7Cnq5, Object obj) {
            this.eLbhX59K = obj;
            String strRjljd6i = lNd998w.eszJ2B0a().rjljd6i(JmXmcSi.eszJ2B0a.osx7Pl0E());
            this.eszJ2B0a = strRjljd6i != null ? Long.valueOf(Long.parseLong(strRjljd6i)) : null;
            this.aXYSYCVY = w7Cnq5 == null ? W7Cnq5.MY3jR.eszJ2B0a.eszJ2B0a() : w7Cnq5;
        }

        @Override // p469pa.RFQ3AA8
        public W7Cnq5 aXYSYCVY() {
            return this.aXYSYCVY;
        }

        @Override // p469pa.RFQ3AA8
        public Long eszJ2B0a() {
            return this.eszJ2B0a;
        }

        @Override // p469pa.RFQ3AA8.AbstractC2160RFQ3AA8
        public p269io.ktor.utils.io.LNd998w zDWsfFRp() {
            return p269io.ktor.utils.io.jvm.javaio.RFQ3AA8.eLbhX59K((InputStream) this.eLbhX59K, null, null, 3, null);
        }
    }

    public static final void aXYSYCVY(p269io.ktor.client.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        rfq3aa8.q1ORKN().q1ORKN(XbU7b.dUI84.eszJ2B0a(), new AAnYcst(null));
    }

    public static final RFQ3AA8 eszJ2B0a(W7Cnq5 w7Cnq5, p317ka.LNd998w context, Object body) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(body, "body");
        if (body instanceof InputStream) {
            return new MY3jR(context, w7Cnq5, body);
        }
        return null;
    }
}
