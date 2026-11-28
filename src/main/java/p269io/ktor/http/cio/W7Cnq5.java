package p269io.ktor.http.cio;

import java.io.EOFException;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.channels.O5Z56VT6;
import kotlinx.coroutines.channels.XR9Xco;
import p269io.ktor.utils.io.HicDZW;
import p269io.ktor.utils.io.ItX6BnZf;
import p269io.ktor.utils.io.JmXmcSi;
import p439oa.Bv3FS;
import p709xa.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class W7Cnq5 {
    public static final p622ub.MY3jR eszJ2B0a = new p622ub.MY3jR(XbU7b.zDWsfFRp("\r\n", null, 1, null), 0, 0, 6, null);
    public static final p622ub.MY3jR aXYSYCVY = p622ub.RFQ3AA8.eszJ2B0a(45, 45);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return W7Cnq5.q1ORKN(null, null, null, null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return W7Cnq5.yxejkub(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ p622ub.MY3jR $boundaryPrefixed;
        final /* synthetic */ p269io.ktor.utils.io.LNd998w $input;
        final /* synthetic */ long $maxPartSize;
        final /* synthetic */ Long $totalLength;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX INFO: renamed from: io.ktor.http.cio.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1424MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ JmXmcSi $countedInput;
            final /* synthetic */ p622ub.MY3jR $firstBoundary;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1424MY3jR(p622ub.MY3jR mY3jR, JmXmcSi jmXmcSi, Continuation<? super C1424MY3jR> continuation) {
                super(2, continuation);
                this.$firstBoundary = mY3jR;
                this.$countedInput = jmXmcSi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1424MY3jR c1424MY3jR = new C1424MY3jR(this.$firstBoundary, this.$countedInput, continuation);
                c1424MY3jR.L$0 = obj;
                return c1424MY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ItX6BnZf itX6BnZf, Continuation<? super Unit> continuation) {
                return ((C1424MY3jR) create(itX6BnZf, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
            
                if (r11.aXYSYCVY(r10) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r10.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L24
                    if (r1 == r3) goto L1b
                    if (r1 != r2) goto L13
                    kotlin.ResultKt.throwOnFailure(r11)
                    r9 = r10
                    goto L52
                L13:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L1b:
                    java.lang.Object r1 = r10.L$0
                    io.ktor.utils.io.ItX6BnZf r1 = (p269io.ktor.utils.io.ItX6BnZf) r1
                    kotlin.ResultKt.throwOnFailure(r11)
                    r9 = r10
                    goto L42
                L24:
                    kotlin.ResultKt.throwOnFailure(r11)
                    java.lang.Object r11 = r10.L$0
                    r1 = r11
                    io.ktor.utils.io.ItX6BnZf r1 = (p269io.ktor.utils.io.ItX6BnZf) r1
                    ub.MY3jR r4 = r10.$firstBoundary
                    io.ktor.utils.io.JmXmcSi r5 = r10.$countedInput
                    io.ktor.utils.io.HicDZW r6 = r1.eszJ2B0a()
                    r10.L$0 = r1
                    r10.label = r3
                    r7 = 8193(0x2001, double:4.048E-320)
                    r9 = r10
                    java.lang.Object r11 = p269io.ktor.http.cio.W7Cnq5.ivfTYNl(r4, r5, r6, r7, r9)
                    if (r11 != r0) goto L42
                    goto L51
                L42:
                    io.ktor.utils.io.HicDZW r11 = r1.eszJ2B0a()
                    r1 = 0
                    r9.L$0 = r1
                    r9.label = r2
                    java.lang.Object r11 = r11.aXYSYCVY(r10)
                    if (r11 != r0) goto L52
                L51:
                    return r0
                L52:
                    kotlin.Unit r11 = kotlin.Unit.INSTANCE
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.W7Cnq5.MY3jR.C1424MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(p269io.ktor.utils.io.LNd998w lNd998w, p622ub.MY3jR mY3jR, long j10, Long l10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$input = lNd998w;
            this.$boundaryPrefixed = mY3jR;
            this.$maxPartSize = j10;
            this.$totalLength = l10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$input, this.$boundaryPrefixed, this.$maxPartSize, this.$totalLength, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0229 -> B:121:0x022e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 8201. Try increasing type updates limit count.
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 820
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.W7Cnq5.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return W7Cnq5.uTIfLNK0(null, this);
        }
    }

    public static final /* synthetic */ p622ub.MY3jR aXYSYCVY() {
        return aXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0038  */
    public static final int dUI84(CharSequence charSequence) {
        int length = charSequence.length();
        char c10 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (c10 != 0) {
                if (c10 != 1) {
                    if (c10 != 2) {
                        if (c10 != 3) {
                            if (c10 == 4) {
                                c10 = 3;
                            }
                        } else if (cCharAt == '\"') {
                            i10 = 0;
                            c10 = 1;
                        } else if (cCharAt == '\\') {
                            c10 = 4;
                        }
                    } else if (cCharAt == '\"') {
                        c10 = 3;
                    } else if (cCharAt == ',') {
                        c10 = 0;
                    } else if (cCharAt == ';') {
                        i10 = 0;
                        c10 = 1;
                    }
                } else if (cCharAt == '=') {
                    c10 = 2;
                } else if (cCharAt == ';') {
                    i10 = 0;
                } else if (cCharAt == ',') {
                    c10 = 0;
                } else if (cCharAt == ' ') {
                    continue;
                } else {
                    if (i10 == 0 && StringsKt.startsWith(charSequence, (CharSequence) "boundary=", i11, true)) {
                        return i11;
                    }
                    i10++;
                }
            } else if (cCharAt == ';') {
                i10 = 0;
                c10 = 1;
            }
        }
        return -1;
    }

    public static final /* synthetic */ Object eLbhX59K(p622ub.MY3jR mY3jR, p269io.ktor.utils.io.LNd998w lNd998w, HicDZW hicDZW, p269io.ktor.http.cio.RFQ3AA8 rfq3aa8, long j10, Continuation continuation) {
        return q1ORKN(mY3jR, lNd998w, hicDZW, rfq3aa8, j10, continuation);
    }

    public static final /* synthetic */ p622ub.MY3jR eszJ2B0a() {
        return eszJ2B0a;
    }

    public static final Void mTWLV(long j10, long j11) throws IOException {
        throw new IOException("Multipart content length exceeds limit " + j10 + " > " + j11 + "; limit is defined using 'formFieldLimit' argument");
    }

    public static final byte[] oZ7qYn(CharSequence contentType) throws IOException {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        int iDUI84 = dUI84(contentType);
        if (iDUI84 == -1) {
            throw new IOException("Failed to parse multipart: Content-Type's boundary parameter is missing");
        }
        byte[] bArr = new byte[74];
        Ref.IntRef intRef = new Ref.IntRef();
        rjljd6i(intRef, bArr, (byte) 13);
        rjljd6i(intRef, bArr, (byte) 10);
        rjljd6i(intRef, bArr, (byte) 45);
        rjljd6i(intRef, bArr, (byte) 45);
        int length = contentType.length();
        char c10 = 0;
        for (int i10 = iDUI84 + 9; i10 < length; i10++) {
            char cCharAt = contentType.charAt(i10);
            int i11 = cCharAt & CharCompanionObject.MAX_VALUE;
            if ((65535 & cCharAt) > 127) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Failed to parse multipart: wrong boundary byte 0x");
                String string = Integer.toString(i11, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                sb2.append(" - should be 7bit character");
                throw new IOException(sb2.toString());
            }
            if (c10 != 0) {
                if (c10 == 1) {
                    if (cCharAt == ' ' || cCharAt == ',' || cCharAt == ';') {
                        break;
                    }
                    rjljd6i(intRef, bArr, (byte) i11);
                } else if (c10 == 2) {
                    if (cCharAt == '\"') {
                        break;
                    }
                    if (cCharAt != '\\') {
                        rjljd6i(intRef, bArr, (byte) i11);
                    } else {
                        c10 = 3;
                    }
                } else if (c10 == 3) {
                    rjljd6i(intRef, bArr, (byte) i11);
                    c10 = 2;
                }
            } else if (cCharAt == ' ') {
                continue;
            } else if (cCharAt == '\"') {
                c10 = 2;
            } else {
                if (cCharAt == ',' || cCharAt == ';') {
                    break;
                }
                rjljd6i(intRef, bArr, (byte) i11);
                c10 = 1;
            }
        }
        int i12 = intRef.element;
        if (i12 != 4) {
            return ArraysKt.copyOfRange(bArr, 0, i12);
        }
        throw new IOException("Empty multipart boundary is not allowed");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f8, code lost:
    
        if (r3.eszJ2B0a(r6) == r7) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object q1ORKN(p622ub.MY3jR r16, p269io.ktor.utils.io.LNd998w r17, p269io.ktor.utils.io.HicDZW r18, p269io.ktor.http.cio.RFQ3AA8 r19, long r20, kotlin.coroutines.Continuation r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p269io.ktor.http.cio.W7Cnq5.q1ORKN(ub.MY3jR, io.ktor.utils.io.LNd998w, io.ktor.utils.io.HicDZW, io.ktor.http.cio.RFQ3AA8, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final XR9Xco qLLw0g(QLaNltKD qLaNltKD, p622ub.MY3jR mY3jR, p269io.ktor.utils.io.LNd998w lNd998w, Long l10, long j10) {
        return O5Z56VT6.dUI84(qLaNltKD, null, 0, new MY3jR(lNd998w, mY3jR, j10, l10, null), 3, null);
    }

    public static final void rjljd6i(Ref.IntRef intRef, byte[] bArr, byte b10) throws IOException {
        int i10 = intRef.element;
        if (i10 >= bArr.length) {
            throw new IOException("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        }
        intRef.element = i10 + 1;
        bArr[i10] = b10;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object uTIfLNK0(p269io.ktor.utils.io.LNd998w lNd998w, Continuation continuation) throws Throwable {
        RFQ3AA8 rfq3aa8;
        Throwable th2;
        p439oa.LNd998w lNd998w2;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        Object objOZ7qYn = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa9.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOZ7qYn);
            p439oa.LNd998w lNd998w3 = new p439oa.LNd998w(null, 1, null);
            try {
                rfq3aa9.L$0 = lNd998w3;
                rfq3aa9.label = 1;
                objOZ7qYn = N1vNRFSd.oZ7qYn(lNd998w, lNd998w3, null, rfq3aa9, 4, null);
                if (objOZ7qYn == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lNd998w2 = lNd998w3;
            } catch (Throwable th3) {
                th2 = th3;
                lNd998w2 = lNd998w3;
                lNd998w2.yxejkub();
                throw th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lNd998w2 = (p439oa.LNd998w) rfq3aa9.L$0;
            try {
                ResultKt.throwOnFailure(objOZ7qYn);
            } catch (Throwable th4) {
                th2 = th4;
                lNd998w2.yxejkub();
                throw th2;
            }
        }
        p269io.ktor.http.cio.RFQ3AA8 rfq3aa10 = (p269io.ktor.http.cio.RFQ3AA8) objOZ7qYn;
        if (rfq3aa10 != null) {
            return rfq3aa10;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    public static final Object uYRSwDm(p622ub.MY3jR mY3jR, p269io.ktor.utils.io.LNd998w lNd998w, HicDZW hicDZW, long j10, Continuation continuation) {
        return p269io.ktor.utils.io.XbU7b.uTIfLNK0(lNd998w, mY3jR, hicDZW, j10, true, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object yxejkub(p269io.ktor.utils.io.LNd998w lNd998w, p622ub.MY3jR mY3jR, Continuation continuation) {
        LNd998w lNd998w2;
        if (continuation instanceof LNd998w) {
            lNd998w2 = (LNd998w) continuation;
            int i10 = lNd998w2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w2.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w2 = new LNd998w(continuation);
            }
        } else {
            lNd998w2 = new LNd998w(continuation);
        }
        Object objRtsRj = lNd998w2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRtsRj);
            lNd998w2.L$0 = mY3jR;
            lNd998w2.label = 1;
            objRtsRj = p269io.ktor.utils.io.XbU7b.rtsRj(lNd998w, mY3jR, lNd998w2);
            if (objRtsRj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (p622ub.MY3jR) lNd998w2.L$0;
            ResultKt.throwOnFailure(objRtsRj);
        }
        return Boxing.boxLong(((Boolean) objRtsRj).booleanValue() ? mY3jR.rjljd6i() : 0L);
    }

    public static final /* synthetic */ Object zDWsfFRp(p269io.ktor.utils.io.LNd998w lNd998w, Continuation continuation) {
        return uTIfLNK0(lNd998w, continuation);
    }

    public static final XR9Xco zPJpxWz(QLaNltKD qLaNltKD, p269io.ktor.utils.io.LNd998w input, CharSequence contentType, Long l10, long j10) throws Bv3FS {
        Intrinsics.checkNotNullParameter(qLaNltKD, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        if (na.W7Cnq5.RFQ3AA8.eszJ2B0a.eszJ2B0a(contentType)) {
            return qLLw0g(qLaNltKD, new p622ub.MY3jR(oZ7qYn(contentType), 0, 0, 6, null), input, l10, j10);
        }
        throw new Bv3FS("Failed to parse multipart: Content-Type should be multipart/* but it is " + ((Object) contentType));
    }
}
