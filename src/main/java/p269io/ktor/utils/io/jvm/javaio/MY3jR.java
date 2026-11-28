package p269io.ktor.utils.io.jvm.javaio;

import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.JQAVH;
import kotlinx.coroutines.QLaNltKD;
import p269io.ktor.utils.io.LNd998w;
import p269io.ktor.utils.io.N1vNRFSd;
import p269io.ktor.utils.io.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static final InputStream eszJ2B0a(LNd998w lNd998w, IDClkQ0 iDClkQ0) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        return new C1432MY3jR(lNd998w);
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1432MY3jR extends InputStream implements AutoCloseable {
        public final /* synthetic */ LNd998w njNibPNp;

        /* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1433MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ LNd998w $this_toInputStream;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1433MY3jR(LNd998w lNd998w, Continuation<? super C1433MY3jR> continuation) {
                super(2, continuation);
                this.$this_toInputStream = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1433MY3jR(this.$this_toInputStream, continuation);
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
                LNd998w lNd998w = this.$this_toInputStream;
                this.label = 1;
                Object objEszJ2B0a = LNd998w.AAnYcst.eszJ2B0a(lNd998w, 0, this, 1, null);
                return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
                return ((C1433MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C1432MY3jR(LNd998w lNd998w) {
            this.njNibPNp = lNd998w;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            N1vNRFSd.eszJ2B0a(this.njNibPNp);
        }

        public final void eszJ2B0a() {
            JQAVH.aXYSYCVY(null, new C1433MY3jR(this.njNibPNp, null), 1, null);
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.njNibPNp.zPJpxWz()) {
                return -1;
            }
            if (this.njNibPNp.rjljd6i().d3penA()) {
                eszJ2B0a();
            }
            if (this.njNibPNp.zPJpxWz()) {
                return -1;
            }
            return this.njNibPNp.rjljd6i().readByte() & UByte.MAX_VALUE;
        }

        @Override // java.io.InputStream
        public int read(byte[] b10, int i10, int i11) {
            Intrinsics.checkNotNullParameter(b10, "b");
            if (this.njNibPNp.zPJpxWz()) {
                return -1;
            }
            if (this.njNibPNp.rjljd6i().d3penA()) {
                eszJ2B0a();
            }
            int iGUh8W = this.njNibPNp.rjljd6i().gUh8W(b10, i10, Math.min(XbU7b.ivfTYNl(this.njNibPNp), i11) + i10);
            if (iGUh8W >= 0) {
                return iGUh8W;
            }
            return this.njNibPNp.zPJpxWz() ? -1 : 0;
        }
    }
}
