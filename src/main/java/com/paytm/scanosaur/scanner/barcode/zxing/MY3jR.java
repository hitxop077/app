package com.paytm.scanosaur.scanner.barcode.zxing;

import M6.LNd998w;
import Z6.N1vNRFSd;
import com.google.zxing.RFQ3AA8;
import com.google.zxing.VI3TfJlk;
import com.google.zxing.VVpVRy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import p095d1.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements com.paytm.scanosaur.scanner.barcode.MY3jR {
    public final p370m1.MY3jR aXYSYCVY;
    public final Map eLbhX59K;
    public final UjGBKKw eszJ2B0a;
    public LNd998w.RFQ3AA8 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ LNd998w.RFQ3AA8 $format;
        final /* synthetic */ U6.MY3jR $frame;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(LNd998w.RFQ3AA8 rfq3aa8, U6.MY3jR mY3jR, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$format = rfq3aa8;
            this.$frame = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = MY3jR.this.new AAnYcst(this.$format, this.$frame, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MY3jR.this.ivfTYNl(this.$format);
            U6.MY3jR mY3jR = this.$frame;
            MY3jR mY3jR2 = MY3jR.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                Pair pair = new Pair(mY3jR2.aXYSYCVY.ivfTYNl(new RFQ3AA8(new JQAVH(new VVpVRy(mY3jR.getData().array(), mY3jR.getWidth(), mY3jR.getHeight(), 0, 0, mY3jR.getWidth(), mY3jR.getHeight(), false))), mY3jR2.eLbhX59K), Boxing.boxLong(System.currentTimeMillis() - System.currentTimeMillis()));
                VI3TfJlk[] vI3TfJlkArr = (VI3TfJlk[]) pair.component1();
                long jLongValue = ((Number) pair.component2()).longValue();
                if (vI3TfJlkArr != null) {
                    ArrayList arrayList = new ArrayList();
                    for (VI3TfJlk vI3TfJlk : vI3TfJlkArr) {
                        Z6.MY3jR.C0258MY3jR c0258MY3jR = Z6.MY3jR.ivfTYNl;
                        Intrinsics.checkNotNull(vI3TfJlk);
                        Z6.MY3jR mY3jRAXYSYCVY = c0258MY3jR.aXYSYCVY(vI3TfJlk);
                        if (mY3jRAXYSYCVY != null) {
                            arrayList.add(mY3jRAXYSYCVY);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        objM429constructorimpl = Result.m429constructorimpl(new N1vNRFSd(arrayList, jLongValue));
                        Object obj2 = Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl;
                        MY3jR.this.aXYSYCVY.reset();
                        return obj2;
                    }
                }
                return null;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super N1vNRFSd> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.scanosaur.scanner.barcode.zxing.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1229MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.RFQ3AA8.values().length];
            try {
                iArr[LNd998w.RFQ3AA8.BARCODE_2D.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LNd998w.RFQ3AA8.BARCODE_1D.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LNd998w.RFQ3AA8.QR_CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public MY3jR(UjGBKKw dispatcher, p370m1.MY3jR barcodeReader) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(barcodeReader, "barcodeReader");
        this.eszJ2B0a = dispatcher;
        this.aXYSYCVY = barcodeReader;
        this.eLbhX59K = new LinkedHashMap();
    }

    @Override // com.paytm.scanosaur.scanner.barcode.MY3jR
    public Object eszJ2B0a(U6.MY3jR mY3jR, LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation) {
        return HicDZW.dUI84(this.eszJ2B0a, new AAnYcst(rfq3aa8, mY3jR, null), continuation);
    }

    public final void ivfTYNl(LNd998w.RFQ3AA8 rfq3aa8) {
        if (this.zDWsfFRp == rfq3aa8) {
            return;
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        int i10 = C1229MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            listCreateListBuilder.add(com.google.zxing.MY3jR.QR_CODE);
            listCreateListBuilder.add(com.google.zxing.MY3jR.AZTEC);
            listCreateListBuilder.add(com.google.zxing.MY3jR.PDF_417);
            listCreateListBuilder.add(com.google.zxing.MY3jR.DATA_MATRIX);
        } else if (i10 == 2) {
            listCreateListBuilder.add(com.google.zxing.MY3jR.CODABAR);
            listCreateListBuilder.add(com.google.zxing.MY3jR.CODE_39);
            listCreateListBuilder.add(com.google.zxing.MY3jR.CODE_93);
            listCreateListBuilder.add(com.google.zxing.MY3jR.CODE_128);
            listCreateListBuilder.add(com.google.zxing.MY3jR.EAN_8);
            listCreateListBuilder.add(com.google.zxing.MY3jR.EAN_13);
            listCreateListBuilder.add(com.google.zxing.MY3jR.ITF);
            listCreateListBuilder.add(com.google.zxing.MY3jR.UPC_A);
            listCreateListBuilder.add(com.google.zxing.MY3jR.UPC_E);
            listCreateListBuilder.add(com.google.zxing.MY3jR.UPC_EAN_EXTENSION);
            listCreateListBuilder.add(com.google.zxing.MY3jR.MAXICODE);
            listCreateListBuilder.add(com.google.zxing.MY3jR.RSS_14);
            listCreateListBuilder.add(com.google.zxing.MY3jR.RSS_EXPANDED);
        } else if (i10 == 3) {
            listCreateListBuilder.add(com.google.zxing.MY3jR.QR_CODE);
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        Map map = this.eLbhX59K;
        map.put(com.google.zxing.N1vNRFSd.CHARACTER_SET, Constants.PROTOCOL_CHARSET);
        map.put(com.google.zxing.N1vNRFSd.TRY_HARDER, Boolean.TRUE);
        map.put(com.google.zxing.N1vNRFSd.POSSIBLE_FORMATS, listBuild);
    }

    public /* synthetic */ MY3jR(UjGBKKw ujGBKKw, p370m1.MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(ujGBKKw, (i10 & 2) != 0 ? new p370m1.MY3jR() : mY3jR);
    }
}
