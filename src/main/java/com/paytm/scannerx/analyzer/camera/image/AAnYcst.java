package com.paytm.scannerx.analyzer.camera.image;

import Q6.N1vNRFSd;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.RNKsLmd;
import p349lb.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends E6.AAnYcst implements F6.MY3jR {
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public final p349lb.MY3jR dUI84;
    public final long eLbhX59K;
    public final AtomicLong ivfTYNl;
    public final boolean oZ7qYn;
    public final AliKj1I osx7Pl0E;
    public final HicDZW rjljd6i;
    public final float zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.scannerx.analyzer.camera.image.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C1192AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ long $startTime;
        final /* synthetic */ byte[] $yPixels;
        double D$0;
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1192AAnYcst(byte[] bArr, long j10, Continuation<? super C1192AAnYcst> continuation) {
            super(2, continuation);
            this.$yPixels = bArr;
            this.$startTime = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new C1192AAnYcst(this.$yPixels, this.$startTime, continuation);
        }

        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            p349lb.MY3jR mY3jRZPJpxWz;
            byte[] bArr;
            AAnYcst aAnYcst;
            long j10;
            p349lb.MY3jR mY3jR;
            Throwable th2;
            N1vNRFSd n1vNRFSd;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            ?? r10 = 1;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mY3jRZPJpxWz = AAnYcst.this.zPJpxWz();
                    bArr = this.$yPixels;
                    aAnYcst = AAnYcst.this;
                    j10 = this.$startTime;
                    this.L$0 = mY3jRZPJpxWz;
                    this.L$1 = bArr;
                    this.L$2 = aAnYcst;
                    this.J$0 = j10;
                    this.label = 1;
                    if (mY3jRZPJpxWz.osx7Pl0E(null, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n1vNRFSd = (N1vNRFSd) this.L$2;
                    aAnYcst = (AAnYcst) this.L$1;
                    mY3jR = (p349lb.MY3jR) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        I6.RFQ3AA8.eszJ2B0a().q1ORKN(n1vNRFSd);
                        aAnYcst.ivfTYNl.set(System.currentTimeMillis());
                        System.currentTimeMillis();
                        Unit unit = Unit.INSTANCE;
                        mY3jR.dUI84(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th2 = th3;
                        mY3jR.dUI84(null);
                        throw th2;
                    }
                }
                j10 = this.J$0;
                aAnYcst = (AAnYcst) this.L$2;
                bArr = (byte[]) this.L$1;
                p349lb.MY3jR mY3jR2 = (p349lb.MY3jR) this.L$0;
                ResultKt.throwOnFailure(obj);
                mY3jRZPJpxWz = mY3jR2;
                N1vNRFSd n1vNRFSdEszJ2B0a = N1vNRFSd.zDWsfFRp.eszJ2B0a(bArr);
                double dEszJ2B0a = n1vNRFSdEszJ2B0a.eszJ2B0a();
                double dAXYSYCVY = dEszJ2B0a / (((double) n1vNRFSdEszJ2B0a.aXYSYCVY()) + dEszJ2B0a);
                if (dAXYSYCVY < aAnYcst.zDWsfFRp) {
                    r10 = 0;
                }
                AliKj1I aliKj1I = aAnYcst.osx7Pl0E;
                Boolean boolBoxBoolean = Boxing.boxBoolean(r10);
                this.L$0 = mY3jRZPJpxWz;
                this.L$1 = aAnYcst;
                this.L$2 = n1vNRFSdEszJ2B0a;
                this.J$0 = j10;
                this.D$0 = dAXYSYCVY;
                this.I$0 = r10;
                this.label = 2;
                if (aliKj1I.emit(boolBoxBoolean, this) != coroutine_suspended) {
                    mY3jR = mY3jRZPJpxWz;
                    n1vNRFSd = n1vNRFSdEszJ2B0a;
                    I6.RFQ3AA8.eszJ2B0a().q1ORKN(n1vNRFSd);
                    aAnYcst.ivfTYNl.set(System.currentTimeMillis());
                    System.currentTimeMillis();
                    Unit unit2 = Unit.INSTANCE;
                    mY3jR.dUI84(null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                mY3jR = mY3jRZPJpxWz;
                th2 = th4;
                mY3jR.dUI84(null);
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1192AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(UjGBKKw dispatcher, long j10, float f10) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.eLbhX59K = j10;
        this.zDWsfFRp = f10;
        this.ivfTYNl = new AtomicLong(-1L);
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 1, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 1, null);
        this.osx7Pl0E = aliKj1IAXYSYCVY;
        this.dUI84 = W7Cnq5.aXYSYCVY(false, 1, null);
        this.oZ7qYn = true;
        this.rjljd6i = Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
    }

    private final boolean qLLw0g() {
        return System.currentTimeMillis() - this.ivfTYNl.get() > this.eLbhX59K || this.ivfTYNl.get() == -1;
    }

    @Override // F6.MY3jR
    public boolean aXYSYCVY() {
        return this.oZ7qYn;
    }

    @Override // E6.AAnYcst
    public void eLbhX59K() {
        super.eLbhX59K();
        this.ivfTYNl.set(-1L);
    }

    @Override // E6.AAnYcst
    public Object eszJ2B0a(E6.AAnYcst.MY3jR mY3jR, Continuation continuation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrOZ7qYn = mY3jR.oZ7qYn(ModuleDescriptor.MODULE_VERSION);
        if (bArrOZ7qYn == null) {
            return Unit.INSTANCE;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(ivfTYNl(), null, null, new C1192AAnYcst(bArrOZ7qYn, jCurrentTimeMillis, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // E6.AAnYcst
    public boolean osx7Pl0E() {
        return (((Number) this.osx7Pl0E.zDWsfFRp().getValue()).intValue() == 0 || !qLLw0g() || this.dUI84.ivfTYNl()) ? false : true;
    }

    @Override // F6.MY3jR
    public HicDZW zDWsfFRp() {
        return this.rjljd6i;
    }

    public final p349lb.MY3jR zPJpxWz() {
        return this.dUI84;
    }
}
