package com.paytm.scanosaur.scanner.barcode.mlkit;

import J6.RFQ3AA8;
import M6.LNd998w;
import Z6.N1vNRFSd;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements com.paytm.scanosaur.scanner.barcode.MY3jR {
    public boolean aXYSYCVY;
    public int eLbhX59K;
    public final com.paytm.scannerx.scan.barcode.MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: com.paytm.scanosaur.scanner.barcode.mlkit.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1228MY3jR extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C1228MY3jR(Continuation<? super C1228MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eszJ2B0a(null, null, this);
        }
    }

    public MY3jR(com.paytm.scannerx.scan.barcode.MY3jR barcodeScanner) {
        Intrinsics.checkNotNullParameter(barcodeScanner, "barcodeScanner");
        this.eszJ2B0a = barcodeScanner;
    }

    public final boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final void eLbhX59K(boolean z10) {
        this.aXYSYCVY = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.paytm.scanosaur.scanner.barcode.MY3jR
    public Object eszJ2B0a(U6.MY3jR mY3jR, LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation) {
        C1228MY3jR c1228MY3jR;
        U6.MY3jR mY3jR2;
        int i10;
        Object value;
        MY3jR mY3jR3;
        if (continuation instanceof C1228MY3jR) {
            c1228MY3jR = (C1228MY3jR) continuation;
            int i11 = c1228MY3jR.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1228MY3jR.label = i11 - Integer.MIN_VALUE;
            } else {
                c1228MY3jR = new C1228MY3jR(continuation);
            }
        } else {
            c1228MY3jR = new C1228MY3jR(continuation);
        }
        Object obj = c1228MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = c1228MY3jR.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            long jNanoTime = System.nanoTime();
            int i13 = this.eLbhX59K + 1;
            this.eLbhX59K = i13;
            ByteBuffer data = mY3jR.getData();
            int i14 = this.aXYSYCVY ? 90 : 0;
            long jNanoTime2 = System.nanoTime();
            com.paytm.scannerx.scan.barcode.MY3jR mY3jR4 = this.eszJ2B0a;
            I0.MY3jR mY3jRAXYSYCVY = I0.MY3jR.aXYSYCVY(data, mY3jR.getWidth(), mY3jR.getHeight(), i14, 17);
            Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "fromByteBuffer(...)");
            c1228MY3jR.L$0 = this;
            c1228MY3jR.L$1 = mY3jR;
            c1228MY3jR.J$0 = jNanoTime;
            c1228MY3jR.I$0 = i13;
            c1228MY3jR.I$1 = i14;
            c1228MY3jR.J$1 = jNanoTime2;
            c1228MY3jR.label = 1;
            Object objAXYSYCVY = mY3jR4.aXYSYCVY(mY3jRAXYSYCVY, rfq3aa8, c1228MY3jR);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR2 = mY3jR;
            i10 = i13;
            value = objAXYSYCVY;
            mY3jR3 = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = c1228MY3jR.I$0;
            mY3jR2 = (U6.MY3jR) c1228MY3jR.L$1;
            mY3jR3 = (MY3jR) c1228MY3jR.L$0;
            ResultKt.throwOnFailure(obj);
            value = ((Result) obj).getValue();
        }
        if (Result.m435isFailureimpl(value)) {
            value = null;
        }
        RFQ3AA8 rfq3aa9 = (RFQ3AA8) value;
        if (rfq3aa9 == null) {
            System.nanoTime();
            return null;
        }
        System.nanoTime();
        if (!mY3jR3.aXYSYCVY) {
            System.nanoTime();
            List listAXYSYCVY = rfq3aa9.aXYSYCVY();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = listAXYSYCVY.iterator();
            while (it2.hasNext()) {
                Z6.MY3jR mY3jRELbhX59K = Z6.MY3jR.C0258MY3jR.eLbhX59K(Z6.MY3jR.ivfTYNl, (F0.MY3jR) it2.next(), null, 2, null);
                if (mY3jRELbhX59K != null) {
                    arrayList.add(mY3jRELbhX59K);
                }
            }
            boolean zIsEmpty = arrayList.isEmpty();
            if (i10 <= 10 || !zIsEmpty) {
                arrayList.size();
            }
            return new N1vNRFSd(arrayList, rfq3aa9.eszJ2B0a());
        }
        System.nanoTime();
        List<F0.MY3jR> listAXYSYCVY2 = rfq3aa9.aXYSYCVY();
        ArrayList arrayList2 = new ArrayList();
        for (F0.MY3jR mY3jR5 : listAXYSYCVY2) {
            Z6.MY3jR mY3jREszJ2B0a = Z6.MY3jR.ivfTYNl.eszJ2B0a(mY3jR5, mY3jR5.eszJ2B0a());
            if (mY3jREszJ2B0a != null) {
                arrayList2.add(mY3jREszJ2B0a);
            }
        }
        boolean zIsEmpty2 = arrayList2.isEmpty();
        if (i10 <= 10 || !zIsEmpty2) {
            arrayList2.size();
            mY3jR2.getWidth();
            mY3jR2.getHeight();
        }
        return new N1vNRFSd(arrayList2, rfq3aa9.eszJ2B0a());
    }
}
