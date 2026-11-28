package com.paytm.scanosaur.analyzer.light;

import I6.AAnYcst;
import I6.RFQ3AA8;
import Q6.N1vNRFSd;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements com.paytm.scanosaur.analyzer.MY3jR, F6.MY3jR {
    public final float aXYSYCVY;
    public final HicDZW dUI84;
    public final long eszJ2B0a;
    public final AliKj1I ivfTYNl;
    public final boolean osx7Pl0E;
    public final p101d7.MY3jR eLbhX59K = new p101d7.MY3jR(MY3jR.class.getSimpleName());
    public final AtomicLong zDWsfFRp = new AtomicLong(-1);

    /* JADX INFO: renamed from: com.paytm.scanosaur.analyzer.light.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1218MY3jR extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C1218MY3jR(Continuation<? super C1218MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eszJ2B0a(null, this);
        }
    }

    public MY3jR(long j10, float f10) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = f10;
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 1, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 1, null);
        this.ivfTYNl = aliKj1IAXYSYCVY;
        this.osx7Pl0E = true;
        this.dUI84 = Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
    }

    @Override // F6.MY3jR
    public boolean aXYSYCVY() {
        return this.osx7Pl0E;
    }

    @Override // com.paytm.scanosaur.analyzer.MY3jR
    public boolean eLbhX59K() {
        return ((Number) this.ivfTYNl.zDWsfFRp().getValue()).intValue() != 0 && ivfTYNl();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:50:0x010a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // com.paytm.scanosaur.analyzer.MY3jR
    public Object eszJ2B0a(U6.MY3jR mY3jR, Continuation continuation) {
        C1218MY3jR c1218MY3jR;
        long jCurrentTimeMillis;
        String str;
        MY3jR mY3jR2;
        int i10;
        int i11;
        int i12;
        int i13;
        String str2;
        ?? r10;
        p101d7.MY3jR mY3jR3;
        StringBuilder sb2;
        boolean z10;
        if (continuation instanceof C1218MY3jR) {
            c1218MY3jR = (C1218MY3jR) continuation;
            int i14 = c1218MY3jR.label;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c1218MY3jR.label = i14 - Integer.MIN_VALUE;
            } else {
                c1218MY3jR = new C1218MY3jR(continuation);
            }
        } else {
            c1218MY3jR = new C1218MY3jR(continuation);
        }
        Object obj = c1218MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i15 = c1218MY3jR.label;
        boolean z11 = true;
        if (i15 == 0) {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            try {
                ByteBuffer data = mY3jR.getData();
                int width = mY3jR.getWidth() * mY3jR.getHeight();
                IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, width), RangesKt.coerceAtLeast(width / ModuleDescriptor.MODULE_VERSION, 1));
                int first = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                    i10 = 0;
                    i11 = 0;
                    i12 = 0;
                } else {
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    while (true) {
                        try {
                            int i19 = data.get(first) & UByte.MAX_VALUE;
                            i16 += i19;
                            if (i19 < 65) {
                                i18++;
                            } else {
                                i17++;
                            }
                            if (first == last) {
                                break;
                            }
                            first += step;
                        } catch (Throwable th2) {
                            th = th2;
                            mY3jR2 = this;
                            str = "ms";
                            mY3jR2.eLbhX59K.eLbhX59K("Error in analyzing light", th);
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            mY3jR3 = mY3jR2.eLbhX59K;
                            sb2 = new StringBuilder();
                            sb2.append("Light analyzer took: ");
                            sb2.append(jCurrentTimeMillis2);
                            sb2.append(str);
                            mY3jR3.aXYSYCVY(sb2.toString());
                            return Unit.INSTANCE;
                        }
                    }
                    i10 = i16;
                    i11 = i17;
                    i12 = i18;
                }
                i13 = i12 + i11;
                double d10 = ((double) i12) / ((double) i13);
                ?? r11 = d10 >= ((double) this.aXYSYCVY) ? 1 : 0;
                p101d7.MY3jR mY3jR4 = this.eLbhX59K;
                ?? sb3 = new StringBuilder();
                str2 = "ms";
                try {
                    sb3.append("Darkness Index = ");
                    sb3.append(d10);
                    sb3.append(", Turn on torch = ");
                    sb3.append(r11);
                    mY3jR4.aXYSYCVY(sb3.toString());
                    AliKj1I aliKj1I = this.ivfTYNl;
                    Boolean boolBoxBoolean = Boxing.boxBoolean(r11);
                    c1218MY3jR.L$0 = this;
                    c1218MY3jR.J$0 = jCurrentTimeMillis;
                    c1218MY3jR.I$0 = i12;
                    c1218MY3jR.I$1 = i11;
                    c1218MY3jR.I$2 = i10;
                    c1218MY3jR.I$3 = i13;
                    c1218MY3jR.I$4 = r11;
                    z11 = true;
                    c1218MY3jR.label = 1;
                    if (aliKj1I.emit(boolBoxBoolean, c1218MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r10 = r11;
                    mY3jR2 = this;
                    N1vNRFSd n1vNRFSd = new N1vNRFSd(i12, i11, (i10 / i13) / 255.0f);
                    AAnYcst aAnYcstEszJ2B0a = RFQ3AA8.eszJ2B0a();
                    if (r10 != 0) {
                        z10 = z11;
                    } else {
                        z10 = false;
                    }
                    aAnYcstEszJ2B0a.qLLw0g(z10);
                    aAnYcstEszJ2B0a.q1ORKN(n1vNRFSd);
                    mY3jR2.zDWsfFRp.set(System.currentTimeMillis());
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    mY3jR3 = mY3jR2.eLbhX59K;
                    sb2 = new StringBuilder();
                    sb2.append("Light analyzer took: ");
                    sb2.append(jCurrentTimeMillis3);
                    str = str2;
                } catch (Throwable th3) {
                    th = th3;
                    str = str2;
                    mY3jR2 = this;
                    mY3jR2.eLbhX59K.eLbhX59K("Error in analyzing light", th);
                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                    mY3jR3 = mY3jR2.eLbhX59K;
                    sb2 = new StringBuilder();
                    sb2.append("Light analyzer took: ");
                    sb2.append(jCurrentTimeMillis4);
                    sb2.append(str);
                    mY3jR3.aXYSYCVY(sb2.toString());
                    return Unit.INSTANCE;
                }
            } catch (Throwable th4) {
                th = th4;
                str = "ms";
            }
        } else {
            if (i15 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i20 = c1218MY3jR.I$4;
            i13 = c1218MY3jR.I$3;
            i10 = c1218MY3jR.I$2;
            i11 = c1218MY3jR.I$1;
            i12 = c1218MY3jR.I$0;
            jCurrentTimeMillis = c1218MY3jR.J$0;
            mY3jR2 = (MY3jR) c1218MY3jR.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                str2 = "ms";
                r10 = i20;
                try {
                    N1vNRFSd n1vNRFSd2 = new N1vNRFSd(i12, i11, (i10 / i13) / 255.0f);
                    AAnYcst aAnYcstEszJ2B0a2 = RFQ3AA8.eszJ2B0a();
                    if (r10 != 0) {
                        z10 = z11;
                    } else {
                        z10 = false;
                    }
                    aAnYcstEszJ2B0a2.qLLw0g(z10);
                    aAnYcstEszJ2B0a2.q1ORKN(n1vNRFSd2);
                    mY3jR2.zDWsfFRp.set(System.currentTimeMillis());
                    long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis;
                    mY3jR3 = mY3jR2.eLbhX59K;
                    sb2 = new StringBuilder();
                    sb2.append("Light analyzer took: ");
                    sb2.append(jCurrentTimeMillis5);
                    str = str2;
                } catch (Throwable th5) {
                    th = th5;
                    str = str2;
                    try {
                        mY3jR2.eLbhX59K.eLbhX59K("Error in analyzing light", th);
                        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis;
                        mY3jR3 = mY3jR2.eLbhX59K;
                        sb2 = new StringBuilder();
                        sb2.append("Light analyzer took: ");
                        sb2.append(jCurrentTimeMillis6);
                    } catch (Throwable th6) {
                        long jCurrentTimeMillis7 = System.currentTimeMillis() - jCurrentTimeMillis;
                        mY3jR2.eLbhX59K.aXYSYCVY("Light analyzer took: " + jCurrentTimeMillis7 + str);
                        throw th6;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                str = "ms";
                mY3jR2.eLbhX59K.eLbhX59K("Error in analyzing light", th);
                long jCurrentTimeMillis8 = System.currentTimeMillis() - jCurrentTimeMillis;
                mY3jR3 = mY3jR2.eLbhX59K;
                sb2 = new StringBuilder();
                sb2.append("Light analyzer took: ");
                sb2.append(jCurrentTimeMillis8);
                sb2.append(str);
                mY3jR3.aXYSYCVY(sb2.toString());
                return Unit.INSTANCE;
            }
        }
        sb2.append(str);
        mY3jR3.aXYSYCVY(sb2.toString());
        return Unit.INSTANCE;
    }

    public final boolean ivfTYNl() {
        return System.currentTimeMillis() - this.zDWsfFRp.get() > this.eszJ2B0a || this.zDWsfFRp.get() == -1;
    }

    @Override // F6.MY3jR
    public HicDZW zDWsfFRp() {
        return this.dUI84;
    }
}
