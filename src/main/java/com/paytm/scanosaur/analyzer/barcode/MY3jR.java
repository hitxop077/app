package com.paytm.scanosaur.analyzer.barcode;

import com.paytm.scanosaur.scanner.barcode.AAnYcst;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements com.paytm.scanosaur.analyzer.MY3jR {
    public final AliKj1I aXYSYCVY;
    public final HicDZW eLbhX59K;
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: renamed from: com.paytm.scanosaur.analyzer.barcode.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1217MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C1217MY3jR(Continuation<? super C1217MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eszJ2B0a(null, this);
        }
    }

    public MY3jR(AAnYcst barcodeScanner) {
        Intrinsics.checkNotNullParameter(barcodeScanner, "barcodeScanner");
        this.eszJ2B0a = barcodeScanner;
        AliKj1I aliKj1IEszJ2B0a = RNKsLmd.eszJ2B0a(0, 64, kotlinx.coroutines.channels.MY3jR.SUSPEND);
        this.aXYSYCVY = aliKj1IEszJ2B0a;
        this.eLbhX59K = Lx1jI.eszJ2B0a(aliKj1IEszJ2B0a);
    }

    public final HicDZW aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // com.paytm.scanosaur.analyzer.MY3jR
    public boolean eLbhX59K() {
        return ((Number) this.aXYSYCVY.zDWsfFRp().getValue()).intValue() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        if (r2.emit(r4, r0) == r1) goto L32;
     */
    @Override // com.paytm.scanosaur.analyzer.MY3jR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object eszJ2B0a(U6.MY3jR r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.paytm.scanosaur.analyzer.barcode.MY3jR.C1217MY3jR
            if (r0 == 0) goto L13
            r0 = r11
            com.paytm.scanosaur.analyzer.barcode.MY3jR$MY3jR r0 = (com.paytm.scanosaur.analyzer.barcode.MY3jR.C1217MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.scanosaur.analyzer.barcode.MY3jR$MY3jR r0 = new com.paytm.scanosaur.analyzer.barcode.MY3jR$MY3jR
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L2c
            goto L90
        L2c:
            r10 = move-exception
            goto L98
        L2e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L36:
            java.lang.Object r10 = r0.L$1
            U6.MY3jR r10 = (U6.MY3jR) r10
            java.lang.Object r2 = r0.L$0
            com.paytm.scanosaur.analyzer.barcode.MY3jR r2 = (com.paytm.scanosaur.analyzer.barcode.MY3jR) r2
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L2c
            goto L57
        L42:
            kotlin.ResultKt.throwOnFailure(r11)
            com.paytm.scanosaur.scanner.barcode.AAnYcst r11 = r9.eszJ2B0a     // Catch: java.lang.Throwable -> L2c
            M6.LNd998w$RFQ3AA8 r2 = M6.LNd998w.RFQ3AA8.QR_CODE     // Catch: java.lang.Throwable -> L2c
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L2c
            r0.L$1 = r10     // Catch: java.lang.Throwable -> L2c
            r0.label = r4     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r11 = r11.eLbhX59K(r10, r2, r0)     // Catch: java.lang.Throwable -> L2c
            if (r11 != r1) goto L56
            goto L8f
        L56:
            r2 = r9
        L57:
            Z6.N1vNRFSd r11 = (Z6.N1vNRFSd) r11     // Catch: java.lang.Throwable -> L2c
            if (r11 != 0) goto L5e
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2c
            return r10
        L5e:
            I6.AAnYcst r4 = I6.RFQ3AA8.eszJ2B0a()     // Catch: java.lang.Throwable -> L2c
            long r5 = r11.eszJ2B0a()     // Catch: java.lang.Throwable -> L2c
            J6.AAnYcst$RFQ3AA8 r7 = new J6.AAnYcst$RFQ3AA8     // Catch: java.lang.Throwable -> L2c
            int r8 = r10.getWidth()     // Catch: java.lang.Throwable -> L2c
            int r10 = r10.getHeight()     // Catch: java.lang.Throwable -> L2c
            r7.<init>(r8, r10)     // Catch: java.lang.Throwable -> L2c
            J6.AAnYcst$MY3jR r10 = r4.eLbhX59K(r5, r7)     // Catch: java.lang.Throwable -> L2c
            kotlinx.coroutines.flow.AliKj1I r2 = r2.aXYSYCVY     // Catch: java.lang.Throwable -> L2c
            Z6.AAnYcst r4 = new Z6.AAnYcst     // Catch: java.lang.Throwable -> L2c
            java.util.List r11 = r11.aXYSYCVY()     // Catch: java.lang.Throwable -> L2c
            r4.<init>(r11, r10)     // Catch: java.lang.Throwable -> L2c
            r10 = 0
            r0.L$0 = r10     // Catch: java.lang.Throwable -> L2c
            r0.L$1 = r10     // Catch: java.lang.Throwable -> L2c
            r0.label = r3     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r10 = r2.emit(r4, r0)     // Catch: java.lang.Throwable -> L2c
            if (r10 != r1) goto L90
        L8f:
            return r1
        L90:
            I6.AAnYcst r10 = I6.RFQ3AA8.eszJ2B0a()     // Catch: java.lang.Throwable -> L2c
            r10.rjljd6i()     // Catch: java.lang.Throwable -> L2c
            goto L9f
        L98:
            I6.AAnYcst r11 = I6.RFQ3AA8.eszJ2B0a()
            r11.aXYSYCVY(r10)
        L9f:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.scanosaur.analyzer.barcode.MY3jR.eszJ2B0a(U6.MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
