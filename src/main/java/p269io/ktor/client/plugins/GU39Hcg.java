package p269io.ktor.client.plugins;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.YcaGN;
import ku.RFQ3AA8;
import p269io.ktor.util.pipeline.N1vNRFSd;
import p269io.ktor.utils.io.AliKj1I;
import p269io.ktor.utils.io.H8UuVVi;
import p269io.ktor.utils.io.HicDZW;
import p269io.ktor.utils.io.ItX6BnZf;
import p269io.ktor.utils.io.LNd998w;
import p269io.ktor.utils.io.VVpVRy;
import p269io.ktor.utils.io.XbU7b;
import p409na.JmXmcSi;
import p409na.LksRT6;
import p409na.PGzD6265;
import p409na.RkdvoZ;
import p409na.U080F;
import p409na.VI3TfJlk;
import p409na.W7Cnq5;
import p497q7.SFMiYa;
import p591tb.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GU39Hcg {
    public static final RFQ3AA8 eszJ2B0a = p621ua.MY3jR.eszJ2B0a("io.ktor.client.plugins.defaultTransformers");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        final /* synthetic */ p269io.ktor.client.RFQ3AA8 $this_defaultTransformers;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Object $body;
            final /* synthetic */ p269io.ktor.client.statement.RFQ3AA8 $response;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Object obj, p269io.ktor.client.statement.RFQ3AA8 rfq3aa8, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$body = obj;
                this.$response = rfq3aa8;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$body, this.$response, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ItX6BnZf itX6BnZf, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(itX6BnZf, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ItX6BnZf itX6BnZf = (ItX6BnZf) this.L$0;
                        LNd998w lNd998w = (LNd998w) this.$body;
                        HicDZW hicDZWEszJ2B0a = itX6BnZf.eszJ2B0a();
                        this.label = 1;
                        obj = XbU7b.eLbhX59K(lNd998w, hicDZWEszJ2B0a, LongCompanionObject.MAX_VALUE, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    ((Number) obj).longValue();
                    return Unit.INSTANCE;
                } catch (CancellationException e10) {
                    YcaGN.zDWsfFRp(this.$response, e10);
                    throw e10;
                } catch (Throwable th2) {
                    YcaGN.eLbhX59K(this.$response, "Receive failed", th2);
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(p269io.ktor.client.RFQ3AA8 rfq3aa8, Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
            this.$this_defaultTransformers = rfq3aa8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(IMpOqqn iMpOqqn) {
            iMpOqqn.ivfTYNl();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, p269io.ktor.client.statement.LNd998w lNd998w, Continuation<? super Unit> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$this_defaultTransformers, continuation);
            aAnYcst.L$0 = n1vNRFSd;
            aAnYcst.L$1 = lNd998w;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0352  */
        /* JADX WARN: Code duplicated, block: B:37:0x0169  */
        /* JADX WARN: Code duplicated, block: B:52:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:56:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:97:0x034a  */
        /* JADX WARN: Instruction removed from duplicated block: B:100:0x0352, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws p409na.MY3jR {
            N1vNRFSd n1vNRFSd;
            p651va.MY3jR mY3jREszJ2B0a;
            Object objZPJpxWz;
            N1vNRFSd n1vNRFSd2;
            p651va.MY3jR mY3jR;
            Object objIvfTYNl;
            p651va.MY3jR mY3jR2;
            Object objIvfTYNl2;
            Object objIvfTYNl3;
            Object objOyaOvpOs;
            N1vNRFSd n1vNRFSd3;
            Object objZPJpxWz2;
            N1vNRFSd n1vNRFSd4;
            p651va.MY3jR mY3jR3;
            Object objIvfTYNl4;
            Object objIvfTYNl5;
            Object objIvfTYNl6;
            byte[] bArr;
            Long lAXYSYCVY;
            Object objIvfTYNl7;
            p651va.MY3jR mY3jR4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object obj2 = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    n1vNRFSd = (N1vNRFSd) this.L$0;
                    p269io.ktor.client.statement.LNd998w lNd998w = (p269io.ktor.client.statement.LNd998w) this.L$1;
                    mY3jREszJ2B0a = lNd998w.eszJ2B0a();
                    Object objAXYSYCVY = lNd998w.aXYSYCVY();
                    if (!(objAXYSYCVY instanceof LNd998w)) {
                        return Unit.INSTANCE;
                    }
                    p269io.ktor.client.statement.RFQ3AA8 rfq3aa8IvfTYNl = ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).ivfTYNl();
                    KClass kClassEszJ2B0a = mY3jREszJ2B0a.eszJ2B0a();
                    if (Intrinsics.areEqual(kClassEszJ2B0a, Reflection.getOrCreateKotlinClass(Unit.class))) {
                        p269io.ktor.utils.io.N1vNRFSd.eszJ2B0a((LNd998w) objAXYSYCVY);
                        p269io.ktor.client.statement.LNd998w lNd998w2 = new p269io.ktor.client.statement.LNd998w(mY3jREszJ2B0a, Unit.INSTANCE);
                        this.L$0 = n1vNRFSd;
                        this.L$1 = mY3jREszJ2B0a;
                        this.label = 1;
                        objIvfTYNl4 = n1vNRFSd.ivfTYNl(lNd998w2, this);
                        if (objIvfTYNl4 != coroutine_suspended) {
                            mY3jR2 = mY3jREszJ2B0a;
                            obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl4;
                            mY3jREszJ2B0a = mY3jR2;
                            if (obj2 != null) {
                                GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                            }
                            return Unit.INSTANCE;
                        }
                    } else if (Intrinsics.areEqual(kClassEszJ2B0a, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                        this.L$0 = n1vNRFSd;
                        this.L$1 = mY3jREszJ2B0a;
                        this.L$2 = n1vNRFSd;
                        this.L$3 = mY3jREszJ2B0a;
                        this.label = 2;
                        objZPJpxWz2 = XbU7b.zPJpxWz((LNd998w) objAXYSYCVY, this);
                        if (objZPJpxWz2 != coroutine_suspended) {
                            n1vNRFSd4 = n1vNRFSd;
                            mY3jR3 = mY3jREszJ2B0a;
                            p269io.ktor.client.statement.LNd998w lNd998w3 = new p269io.ktor.client.statement.LNd998w(mY3jREszJ2B0a, Boxing.boxInt(Integer.parseInt(H8UuVVi.eszJ2B0a((Gyx10a) objZPJpxWz2))));
                            this.L$0 = n1vNRFSd;
                            this.L$1 = mY3jR3;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 3;
                            objIvfTYNl5 = n1vNRFSd4.ivfTYNl(lNd998w3, this);
                            if (objIvfTYNl5 != coroutine_suspended) {
                                mY3jR2 = mY3jR3;
                                obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl5;
                                mY3jREszJ2B0a = mY3jR2;
                                if (obj2 != null) {
                                    GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else if (Intrinsics.areEqual(kClassEszJ2B0a, Reflection.getOrCreateKotlinClass(Gyx10a.class)) || Intrinsics.areEqual(kClassEszJ2B0a, Reflection.getOrCreateKotlinClass(Gyx10a.class))) {
                        this.L$0 = n1vNRFSd;
                        this.L$1 = mY3jREszJ2B0a;
                        this.L$2 = n1vNRFSd;
                        this.L$3 = mY3jREszJ2B0a;
                        this.label = 4;
                        objZPJpxWz = XbU7b.zPJpxWz((LNd998w) objAXYSYCVY, this);
                        if (objZPJpxWz != coroutine_suspended) {
                            n1vNRFSd2 = n1vNRFSd;
                            mY3jR = mY3jREszJ2B0a;
                            p269io.ktor.client.statement.LNd998w lNd998w4 = new p269io.ktor.client.statement.LNd998w(mY3jREszJ2B0a, objZPJpxWz);
                            this.L$0 = n1vNRFSd;
                            this.L$1 = mY3jR;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 5;
                            objIvfTYNl6 = n1vNRFSd2.ivfTYNl(lNd998w4, this);
                            if (objIvfTYNl6 != coroutine_suspended) {
                                mY3jR2 = mY3jR;
                                obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl6;
                                mY3jREszJ2B0a = mY3jR2;
                                if (obj2 != null) {
                                    GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else if (Intrinsics.areEqual(kClassEszJ2B0a, Reflection.getOrCreateKotlinClass(byte[].class))) {
                        this.L$0 = n1vNRFSd;
                        this.L$1 = mY3jREszJ2B0a;
                        this.label = 6;
                        objOyaOvpOs = XbU7b.oyaOvpOs((LNd998w) objAXYSYCVY, this);
                        if (objOyaOvpOs != coroutine_suspended) {
                            n1vNRFSd3 = n1vNRFSd;
                            bArr = (byte[]) objOyaOvpOs;
                            lAXYSYCVY = LksRT6.aXYSYCVY(((p269io.ktor.client.call.AAnYcst) n1vNRFSd3.aXYSYCVY()).ivfTYNl());
                            if (!Intrinsics.areEqual(((p269io.ktor.client.call.AAnYcst) n1vNRFSd3.aXYSYCVY()).zDWsfFRp().getMethod(), RkdvoZ.aXYSYCVY.zDWsfFRp())) {
                                GU39Hcg.eLbhX59K(lAXYSYCVY, bArr.length);
                            }
                            p269io.ktor.client.statement.LNd998w lNd998w5 = new p269io.ktor.client.statement.LNd998w(mY3jREszJ2B0a, bArr);
                            this.L$0 = n1vNRFSd3;
                            this.L$1 = mY3jREszJ2B0a;
                            this.label = 7;
                            objIvfTYNl7 = n1vNRFSd3.ivfTYNl(lNd998w5, this);
                            if (objIvfTYNl7 != coroutine_suspended) {
                                mY3jR4 = mY3jREszJ2B0a;
                                mY3jREszJ2B0a = mY3jR4;
                                n1vNRFSd = n1vNRFSd3;
                                obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl7;
                                if (obj2 != null) {
                                    GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else if (Intrinsics.areEqual(kClassEszJ2B0a, Reflection.getOrCreateKotlinClass(LNd998w.class))) {
                        final IMpOqqn iMpOqqnEszJ2B0a = FtzTzIH2.eszJ2B0a((IDClkQ0) rfq3aa8IvfTYNl.getCoroutineContext().get(IDClkQ0.eTQUrp));
                        AliKj1I aliKj1IUYRSwDm = VVpVRy.uYRSwDm(n1vNRFSd, this.$this_defaultTransformers.getCoroutineContext(), false, new MY3jR(objAXYSYCVY, rfq3aa8IvfTYNl, null), 2, null);
                        VVpVRy.ivfTYNl(aliKj1IUYRSwDm, new Function0() { // from class: io.ktor.client.plugins.HicDZW
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GU39Hcg.AAnYcst.invokeSuspend$lambda$1$lambda$0(iMpOqqnEszJ2B0a);
                            }
                        });
                        p269io.ktor.client.statement.LNd998w lNd998w6 = new p269io.ktor.client.statement.LNd998w(mY3jREszJ2B0a, aliKj1IUYRSwDm.aXYSYCVY());
                        this.L$0 = n1vNRFSd;
                        this.L$1 = mY3jREszJ2B0a;
                        this.label = 8;
                        objIvfTYNl3 = n1vNRFSd.ivfTYNl(lNd998w6, this);
                        if (objIvfTYNl3 != coroutine_suspended) {
                            mY3jR2 = mY3jREszJ2B0a;
                            obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl3;
                            mY3jREszJ2B0a = mY3jR2;
                            if (obj2 != null) {
                                GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                            }
                            return Unit.INSTANCE;
                        }
                    } else {
                        if (!Intrinsics.areEqual(kClassEszJ2B0a, Reflection.getOrCreateKotlinClass(PGzD6265.class))) {
                            if (Intrinsics.areEqual(kClassEszJ2B0a, Reflection.getOrCreateKotlinClass(p469pa.MY3jR.class))) {
                                U080F u080fEszJ2B0a = ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).ivfTYNl().eszJ2B0a();
                                JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
                                String str = u080fEszJ2B0a.get(jmXmcSi.dUI84());
                                if (str == null) {
                                    throw new IllegalStateException("No content type provided for multipart");
                                }
                                W7Cnq5 w7Cnq5AXYSYCVY = W7Cnq5.osx7Pl0E.aXYSYCVY(str);
                                if (!w7Cnq5AXYSYCVY.dUI84(W7Cnq5.RFQ3AA8.eszJ2B0a.aXYSYCVY())) {
                                    throw new IllegalStateException(("Expected multipart/form-data, got " + w7Cnq5AXYSYCVY).toString());
                                }
                                String str2 = ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).ivfTYNl().eszJ2B0a().get(jmXmcSi.osx7Pl0E());
                                p269io.ktor.client.statement.LNd998w lNd998w7 = new p269io.ktor.client.statement.LNd998w(mY3jREszJ2B0a, new p269io.ktor.http.cio.MY3jR(n1vNRFSd.getCoroutineContext(), (LNd998w) objAXYSYCVY, str, str2 != null ? Boxing.boxLong(Long.parseLong(str2)) : null, 0L, 16, null));
                                this.L$0 = n1vNRFSd;
                                this.L$1 = mY3jREszJ2B0a;
                                this.label = 10;
                                objIvfTYNl = n1vNRFSd.ivfTYNl(lNd998w7, this);
                                if (objIvfTYNl != coroutine_suspended) {
                                    mY3jR2 = mY3jREszJ2B0a;
                                    obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl;
                                    mY3jREszJ2B0a = mY3jR2;
                                }
                            }
                            if (obj2 != null) {
                                GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                            }
                            return Unit.INSTANCE;
                        }
                        p269io.ktor.utils.io.N1vNRFSd.eszJ2B0a((LNd998w) objAXYSYCVY);
                        p269io.ktor.client.statement.LNd998w lNd998w8 = new p269io.ktor.client.statement.LNd998w(mY3jREszJ2B0a, rfq3aa8IvfTYNl.ivfTYNl());
                        this.L$0 = n1vNRFSd;
                        this.L$1 = mY3jREszJ2B0a;
                        this.label = 9;
                        objIvfTYNl2 = n1vNRFSd.ivfTYNl(lNd998w8, this);
                        if (objIvfTYNl2 != coroutine_suspended) {
                            mY3jR2 = mY3jREszJ2B0a;
                            obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl2;
                            mY3jREszJ2B0a = mY3jR2;
                            if (obj2 != null) {
                                GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    mY3jR2 = (p651va.MY3jR) this.L$1;
                    N1vNRFSd n1vNRFSd5 = (N1vNRFSd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    n1vNRFSd = n1vNRFSd5;
                    objIvfTYNl4 = obj;
                    obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl4;
                    mY3jREszJ2B0a = mY3jR2;
                    if (obj2 != null) {
                        GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                    }
                    return Unit.INSTANCE;
                case 2:
                    p651va.MY3jR mY3jR5 = (p651va.MY3jR) this.L$3;
                    N1vNRFSd n1vNRFSd6 = (N1vNRFSd) this.L$2;
                    mY3jR3 = (p651va.MY3jR) this.L$1;
                    N1vNRFSd n1vNRFSd7 = (N1vNRFSd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    n1vNRFSd4 = n1vNRFSd6;
                    n1vNRFSd = n1vNRFSd7;
                    mY3jREszJ2B0a = mY3jR5;
                    objZPJpxWz2 = obj;
                    p269io.ktor.client.statement.LNd998w lNd998w9 = new p269io.ktor.client.statement.LNd998w(mY3jREszJ2B0a, Boxing.boxInt(Integer.parseInt(H8UuVVi.eszJ2B0a((Gyx10a) objZPJpxWz2))));
                    this.L$0 = n1vNRFSd;
                    this.L$1 = mY3jR3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    objIvfTYNl5 = n1vNRFSd4.ivfTYNl(lNd998w9, this);
                    if (objIvfTYNl5 != coroutine_suspended) {
                        mY3jR2 = mY3jR3;
                        obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl5;
                        mY3jREszJ2B0a = mY3jR2;
                        if (obj2 != null) {
                            GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 3:
                    mY3jR2 = (p651va.MY3jR) this.L$1;
                    N1vNRFSd n1vNRFSd8 = (N1vNRFSd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    n1vNRFSd = n1vNRFSd8;
                    objIvfTYNl5 = obj;
                    obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl5;
                    mY3jREszJ2B0a = mY3jR2;
                    if (obj2 != null) {
                        GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                    }
                    return Unit.INSTANCE;
                case 4:
                    p651va.MY3jR mY3jR6 = (p651va.MY3jR) this.L$3;
                    N1vNRFSd n1vNRFSd9 = (N1vNRFSd) this.L$2;
                    mY3jR = (p651va.MY3jR) this.L$1;
                    N1vNRFSd n1vNRFSd10 = (N1vNRFSd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    n1vNRFSd2 = n1vNRFSd9;
                    n1vNRFSd = n1vNRFSd10;
                    mY3jREszJ2B0a = mY3jR6;
                    objZPJpxWz = obj;
                    p269io.ktor.client.statement.LNd998w lNd998w10 = new p269io.ktor.client.statement.LNd998w(mY3jREszJ2B0a, objZPJpxWz);
                    this.L$0 = n1vNRFSd;
                    this.L$1 = mY3jR;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 5;
                    objIvfTYNl6 = n1vNRFSd2.ivfTYNl(lNd998w10, this);
                    if (objIvfTYNl6 != coroutine_suspended) {
                        mY3jR2 = mY3jR;
                        obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl6;
                        mY3jREszJ2B0a = mY3jR2;
                        if (obj2 != null) {
                            GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 5:
                    mY3jR2 = (p651va.MY3jR) this.L$1;
                    N1vNRFSd n1vNRFSd11 = (N1vNRFSd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    n1vNRFSd = n1vNRFSd11;
                    objIvfTYNl6 = obj;
                    obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl6;
                    mY3jREszJ2B0a = mY3jR2;
                    if (obj2 != null) {
                        GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                    }
                    return Unit.INSTANCE;
                case 6:
                    p651va.MY3jR mY3jR7 = (p651va.MY3jR) this.L$1;
                    n1vNRFSd3 = (N1vNRFSd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mY3jREszJ2B0a = mY3jR7;
                    objOyaOvpOs = obj;
                    bArr = (byte[]) objOyaOvpOs;
                    lAXYSYCVY = LksRT6.aXYSYCVY(((p269io.ktor.client.call.AAnYcst) n1vNRFSd3.aXYSYCVY()).ivfTYNl());
                    if (!Intrinsics.areEqual(((p269io.ktor.client.call.AAnYcst) n1vNRFSd3.aXYSYCVY()).zDWsfFRp().getMethod(), RkdvoZ.aXYSYCVY.zDWsfFRp())) {
                        GU39Hcg.eLbhX59K(lAXYSYCVY, bArr.length);
                    }
                    p269io.ktor.client.statement.LNd998w lNd998w11 = new p269io.ktor.client.statement.LNd998w(mY3jREszJ2B0a, bArr);
                    this.L$0 = n1vNRFSd3;
                    this.L$1 = mY3jREszJ2B0a;
                    this.label = 7;
                    objIvfTYNl7 = n1vNRFSd3.ivfTYNl(lNd998w11, this);
                    if (objIvfTYNl7 != coroutine_suspended) {
                        mY3jR4 = mY3jREszJ2B0a;
                        mY3jREszJ2B0a = mY3jR4;
                        n1vNRFSd = n1vNRFSd3;
                        obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl7;
                        if (obj2 != null) {
                            GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 7:
                    mY3jR4 = (p651va.MY3jR) this.L$1;
                    N1vNRFSd n1vNRFSd12 = (N1vNRFSd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    n1vNRFSd3 = n1vNRFSd12;
                    objIvfTYNl7 = obj;
                    mY3jREszJ2B0a = mY3jR4;
                    n1vNRFSd = n1vNRFSd3;
                    obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl7;
                    if (obj2 != null) {
                        GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                    }
                    return Unit.INSTANCE;
                case 8:
                    mY3jR2 = (p651va.MY3jR) this.L$1;
                    N1vNRFSd n1vNRFSd13 = (N1vNRFSd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    n1vNRFSd = n1vNRFSd13;
                    objIvfTYNl3 = obj;
                    obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl3;
                    mY3jREszJ2B0a = mY3jR2;
                    if (obj2 != null) {
                        GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                    }
                    return Unit.INSTANCE;
                case 9:
                    mY3jR2 = (p651va.MY3jR) this.L$1;
                    N1vNRFSd n1vNRFSd14 = (N1vNRFSd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    n1vNRFSd = n1vNRFSd14;
                    objIvfTYNl2 = obj;
                    obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl2;
                    mY3jREszJ2B0a = mY3jR2;
                    if (obj2 != null) {
                        GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                    }
                    return Unit.INSTANCE;
                case 10:
                    mY3jR2 = (p651va.MY3jR) this.L$1;
                    N1vNRFSd n1vNRFSd15 = (N1vNRFSd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    n1vNRFSd = n1vNRFSd15;
                    objIvfTYNl = obj;
                    obj2 = (p269io.ktor.client.statement.LNd998w) objIvfTYNl;
                    mY3jREszJ2B0a = mY3jR2;
                    if (obj2 != null) {
                        GU39Hcg.eszJ2B0a.trace("Transformed with default transformers response body for " + ((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).zDWsfFRp().getUrl() + " to " + mY3jREszJ2B0a.eszJ2B0a());
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends p469pa.RFQ3AA8.AbstractC2160RFQ3AA8 {
            public final W7Cnq5 aXYSYCVY;
            public final /* synthetic */ Object eLbhX59K;
            public final Long eszJ2B0a;

            public AAnYcst(N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5, Object obj) {
                this.eLbhX59K = obj;
                String strRjljd6i = ((p317ka.LNd998w) n1vNRFSd.aXYSYCVY()).eszJ2B0a().rjljd6i(JmXmcSi.eszJ2B0a.osx7Pl0E());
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
            public LNd998w zDWsfFRp() {
                return (LNd998w) this.eLbhX59K;
            }
        }

        /* JADX INFO: renamed from: io.ktor.client.plugins.GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1420MY3jR extends pa.RFQ3AA8.MY3jR {
            public final long aXYSYCVY;
            public final /* synthetic */ Object eLbhX59K;
            public final W7Cnq5 eszJ2B0a;

            public C1420MY3jR(W7Cnq5 w7Cnq5, Object obj) {
                this.eLbhX59K = obj;
                this.eszJ2B0a = w7Cnq5 == null ? W7Cnq5.MY3jR.eszJ2B0a.eszJ2B0a() : w7Cnq5;
                this.aXYSYCVY = ((byte[]) obj).length;
            }

            @Override // p469pa.RFQ3AA8
            public W7Cnq5 aXYSYCVY() {
                return this.eszJ2B0a;
            }

            @Override // p469pa.RFQ3AA8
            public Long eszJ2B0a() {
                return Long.valueOf(this.aXYSYCVY);
            }

            @Override // pa.RFQ3AA8.MY3jR
            public byte[] zDWsfFRp() {
                return (byte[]) this.eLbhX59K;
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, Object obj, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(continuation);
            mY3jR.L$0 = n1vNRFSd;
            mY3jR.L$1 = obj;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p469pa.RFQ3AA8 rfq3aa8EszJ2B0a;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                N1vNRFSd n1vNRFSd = (N1vNRFSd) this.L$0;
                Object obj2 = this.L$1;
                VI3TfJlk vI3TfJlkEszJ2B0a = ((p317ka.LNd998w) n1vNRFSd.aXYSYCVY()).eszJ2B0a();
                JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
                if (vI3TfJlkEszJ2B0a.rjljd6i(jmXmcSi.eLbhX59K()) == null) {
                    ((p317ka.LNd998w) n1vNRFSd.aXYSYCVY()).eszJ2B0a().zDWsfFRp(jmXmcSi.eLbhX59K(), SFMiYa.ACCEPT_VALUE);
                }
                W7Cnq5 w7Cnq5ZDWsfFRp = LksRT6.zDWsfFRp((p409na.H8UuVVi) n1vNRFSd.aXYSYCVY());
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    if (w7Cnq5ZDWsfFRp == null) {
                        w7Cnq5ZDWsfFRp = W7Cnq5.LNd998w.eszJ2B0a.eszJ2B0a();
                    }
                    rfq3aa8EszJ2B0a = new p469pa.N1vNRFSd(str, w7Cnq5ZDWsfFRp, null, 4, null);
                } else if (obj2 instanceof byte[]) {
                    rfq3aa8EszJ2B0a = new C1420MY3jR(w7Cnq5ZDWsfFRp, obj2);
                } else if (obj2 instanceof LNd998w) {
                    rfq3aa8EszJ2B0a = new AAnYcst(n1vNRFSd, w7Cnq5ZDWsfFRp, obj2);
                } else {
                    rfq3aa8EszJ2B0a = obj2 instanceof p469pa.RFQ3AA8 ? (p469pa.RFQ3AA8) obj2 : JQAVH.eszJ2B0a(w7Cnq5ZDWsfFRp, (p317ka.LNd998w) n1vNRFSd.aXYSYCVY(), obj2);
                }
                if ((rfq3aa8EszJ2B0a != null ? rfq3aa8EszJ2B0a.aXYSYCVY() : null) != null) {
                    ((p317ka.LNd998w) n1vNRFSd.aXYSYCVY()).eszJ2B0a().qLLw0g(jmXmcSi.dUI84());
                    GU39Hcg.eszJ2B0a.trace("Transformed with default transformers request body for " + ((p317ka.LNd998w) n1vNRFSd.aXYSYCVY()).zPJpxWz() + " from " + Reflection.getOrCreateKotlinClass(obj2.getClass()));
                    this.L$0 = null;
                    this.label = 1;
                    if (n1vNRFSd.ivfTYNl(rfq3aa8EszJ2B0a, this) == coroutine_suspended) {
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

    public static final void eLbhX59K(Long l10, long j10) {
        if (l10 == null || l10.longValue() == j10) {
            return;
        }
        throw new IllegalStateException(("Content-Length mismatch: expected " + l10 + " bytes, but received " + j10 + " bytes").toString());
    }

    public static final void zDWsfFRp(p269io.ktor.client.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        rfq3aa8.qLLw0g().q1ORKN(p317ka.W7Cnq5.dUI84.aXYSYCVY(), new MY3jR(null));
        rfq3aa8.q1ORKN().q1ORKN(p269io.ktor.client.statement.XbU7b.dUI84.eszJ2B0a(), new AAnYcst(rfq3aa8, null));
        JQAVH.aXYSYCVY(rfq3aa8);
    }
}
