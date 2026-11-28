package net.one97.paytm.passbook.syncmanager.domain;

import Hg.PaymentHistoryResponse;
import com.google.gson.JsonObject;
import com.paytm.network.ApiRequestPriority;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.RNKsLmd;
import p597th.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public final net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aXYSYCVY;
    public final p325ki.MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.syncmanager.domain.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1762AAnYcst extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C1762AAnYcst(Continuation<? super C1762AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eszJ2B0a(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[XbU7b.values().length];
            try {
                iArr[XbU7b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XbU7b.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public AAnYcst(p325ki.MY3jR repository, net.one97.paytm.passbook.caching.db.uthListing.AAnYcst uthListingCacheRules) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(uthListingCacheRules, "uthListingCacheRules");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = uthListingCacheRules;
    }

    public final boolean aXYSYCVY(long j10, long j11) {
        return j10 <= j11;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:22:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:25:0x0114  */
    /* JADX WARN: Code duplicated, block: B:26:0x011d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0129  */
    /* JADX WARN: Code duplicated, block: B:30:0x0130  */
    /* JADX WARN: Code duplicated, block: B:33:0x0138  */
    /* JADX WARN: Code duplicated, block: B:42:0x0180  */
    /* JADX WARN: Code duplicated, block: B:45:0x0184  */
    /* JADX WARN: Code duplicated, block: B:47:0x018a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x015c -> B:39:0x016b). Please report as a decompilation issue!!! */
    public final Object eszJ2B0a(JsonObject jsonObject, String str, String str2, String str3, String str4, Continuation continuation) {
        C1762AAnYcst c1762AAnYcst;
        AAnYcst aAnYcst;
        String str5;
        String str6;
        AAnYcst aAnYcst2;
        long jRD35B;
        long jOZuW0;
        String str7;
        String str8;
        int iNZaGFW;
        C1762AAnYcst c1762AAnYcst2;
        JsonObject jsonObject2;
        String str9;
        long j10;
        int i10;
        JsonObject jsonObject3;
        String str10;
        long j11;
        String str11;
        AAnYcst aAnYcst3;
        String str12;
        int i11;
        p597th.AAnYcst aAnYcst4;
        RNKsLmd rNKsLmd;
        PaymentHistoryResponse paymentHistoryResponse;
        String responseCode;
        PaymentHistoryResponse paymentHistoryResponse2;
        Integer httpCode;
        int i12;
        JsonObject jsonObject4;
        String str13;
        String str14;
        String str15;
        String str16;
        C1762AAnYcst c1762AAnYcst3;
        if (continuation instanceof C1762AAnYcst) {
            c1762AAnYcst = (C1762AAnYcst) continuation;
            int i13 = c1762AAnYcst.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c1762AAnYcst.label = i13 - Integer.MIN_VALUE;
                aAnYcst = this;
            } else {
                aAnYcst = this;
                c1762AAnYcst = aAnYcst.new C1762AAnYcst(continuation);
            }
        } else {
            aAnYcst = this;
            c1762AAnYcst = aAnYcst.new C1762AAnYcst(continuation);
        }
        Object objELbhX59K = c1762AAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i14 = c1762AAnYcst.label;
        int i15 = -1;
        if (i14 == 0) {
            str5 = null;
            ResultKt.throwOnFailure(objELbhX59K);
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            str6 = str2;
            aAnYcst2 = aAnYcst;
            jRD35B = gTMLoader.rD35B();
            jOZuW0 = gTMLoader.oZuW0();
            str7 = str3;
            str8 = str4;
            iNZaGFW = gTMLoader.nZaGFW();
            c1762AAnYcst2 = c1762AAnYcst;
            jsonObject2 = jsonObject;
            str9 = str;
            if (iNZaGFW > i15) {
                p325ki.MY3jR mY3jR = aAnYcst2.eszJ2B0a;
                ApiRequestPriority apiRequestPriority = ApiRequestPriority.LOW;
                c1762AAnYcst2.L$0 = aAnYcst2;
                c1762AAnYcst2.L$1 = jsonObject2;
                c1762AAnYcst2.L$2 = str9;
                c1762AAnYcst2.L$3 = str6;
                c1762AAnYcst2.L$4 = str7;
                c1762AAnYcst2.L$5 = str8;
                c1762AAnYcst2.J$0 = jRD35B;
                c1762AAnYcst2.J$1 = jOZuW0;
                c1762AAnYcst2.I$0 = iNZaGFW;
                i10 = i15;
                c1762AAnYcst2.label = 1;
                jsonObject4 = jsonObject2;
                str13 = str9;
                str14 = str6;
                str15 = str7;
                str16 = str8;
                c1762AAnYcst3 = c1762AAnYcst2;
                objELbhX59K = mY3jR.eLbhX59K(jsonObject4, str13, str14, str15, str16, apiRequestPriority, c1762AAnYcst3);
                if (objELbhX59K != coroutine_suspended) {
                    i11 = iNZaGFW;
                    aAnYcst3 = aAnYcst2;
                    jsonObject3 = jsonObject4;
                    str11 = str14;
                    str7 = str15;
                    str12 = str16;
                    c1762AAnYcst = c1762AAnYcst3;
                    j10 = jOZuW0;
                    str10 = str13;
                    j11 = jRD35B;
                    long j12 = j10;
                    aAnYcst4 = (p597th.AAnYcst) objELbhX59K;
                    rNKsLmd = RNKsLmd.eszJ2B0a;
                    paymentHistoryResponse = (PaymentHistoryResponse) aAnYcst4.eszJ2B0a();
                    if (paymentHistoryResponse != null) {
                        responseCode = paymentHistoryResponse.getResponseCode();
                    } else {
                        responseCode = str5;
                    }
                    paymentHistoryResponse2 = (PaymentHistoryResponse) aAnYcst4.eszJ2B0a();
                    if (paymentHistoryResponse2 != null) {
                        httpCode = paymentHistoryResponse2.getHttpCode();
                    } else {
                        httpCode = str5;
                    }
                    if (!rNKsLmd.q1ORKN(responseCode, httpCode)) {
                    }
                    i12 = MY3jR.eszJ2B0a[aAnYcst4.eLbhX59K().ordinal()];
                    if (i12 == 1) {
                        return (PaymentHistoryResponse) aAnYcst4.eszJ2B0a();
                    }
                    if (i12 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return coroutine_suspended;
            }
            return str5;
        }
        if (i14 == 1) {
            str5 = null;
            i11 = c1762AAnYcst.I$0;
            long j13 = c1762AAnYcst.J$1;
            long j14 = c1762AAnYcst.J$0;
            String str17 = (String) c1762AAnYcst.L$5;
            String str18 = (String) c1762AAnYcst.L$4;
            String str19 = (String) c1762AAnYcst.L$3;
            str10 = (String) c1762AAnYcst.L$2;
            jsonObject3 = (JsonObject) c1762AAnYcst.L$1;
            AAnYcst aAnYcst5 = (AAnYcst) c1762AAnYcst.L$0;
            ResultKt.throwOnFailure(objELbhX59K);
            i10 = -1;
            str12 = str17;
            j10 = j13;
            str7 = str18;
            aAnYcst3 = aAnYcst5;
            str11 = str19;
            j11 = j14;
            long j15 = j10;
            aAnYcst4 = (p597th.AAnYcst) objELbhX59K;
            rNKsLmd = RNKsLmd.eszJ2B0a;
            paymentHistoryResponse = (PaymentHistoryResponse) aAnYcst4.eszJ2B0a();
            if (paymentHistoryResponse != null) {
                responseCode = paymentHistoryResponse.getResponseCode();
            } else {
                responseCode = str5;
            }
            paymentHistoryResponse2 = (PaymentHistoryResponse) aAnYcst4.eszJ2B0a();
            if (paymentHistoryResponse2 != null) {
                httpCode = paymentHistoryResponse2.getHttpCode();
            } else {
                httpCode = str5;
            }
            if (!rNKsLmd.q1ORKN(responseCode, httpCode) && aAnYcst3.aXYSYCVY(j11, j15)) {
                int i16 = i11 - 1;
                c1762AAnYcst.L$0 = aAnYcst3;
                c1762AAnYcst.L$1 = jsonObject3;
                c1762AAnYcst.L$2 = str10;
                c1762AAnYcst.L$3 = str11;
                c1762AAnYcst.L$4 = str7;
                c1762AAnYcst.L$5 = str12;
                c1762AAnYcst.J$0 = j11;
                c1762AAnYcst.J$1 = j15;
                c1762AAnYcst.I$0 = i16;
                c1762AAnYcst.label = 2;
                if (VX4rr.aXYSYCVY(j11, c1762AAnYcst) != coroutine_suspended) {
                    jsonObject2 = jsonObject3;
                    aAnYcst2 = aAnYcst3;
                    str8 = str12;
                    String str20 = str11;
                    c1762AAnYcst2 = c1762AAnYcst;
                    str9 = str10;
                    iNZaGFW = i16;
                    str6 = str20;
                    jRD35B = j11;
                    jOZuW0 = j15;
                }
                return coroutine_suspended;
            }
            i12 = MY3jR.eszJ2B0a[aAnYcst4.eLbhX59K().ordinal()];
            if (i12 == 1) {
                return (PaymentHistoryResponse) aAnYcst4.eszJ2B0a();
            }
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return str5;
        }
        if (i14 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i17 = c1762AAnYcst.I$0;
        long j16 = c1762AAnYcst.J$1;
        long j17 = c1762AAnYcst.J$0;
        String str21 = (String) c1762AAnYcst.L$5;
        String str22 = (String) c1762AAnYcst.L$4;
        String str23 = (String) c1762AAnYcst.L$3;
        str5 = null;
        String str24 = (String) c1762AAnYcst.L$2;
        JsonObject jsonObject5 = (JsonObject) c1762AAnYcst.L$1;
        AAnYcst aAnYcst6 = (AAnYcst) c1762AAnYcst.L$0;
        ResultKt.throwOnFailure(objELbhX59K);
        c1762AAnYcst2 = c1762AAnYcst;
        str9 = str24;
        i10 = -1;
        jsonObject2 = jsonObject5;
        str7 = str22;
        aAnYcst2 = aAnYcst6;
        str8 = str21;
        iNZaGFW = i17;
        jRD35B = j17;
        str6 = str23;
        jOZuW0 = j16;
        i15 = i10;
        if (iNZaGFW > i15) {
            p325ki.MY3jR mY3jR2 = aAnYcst2.eszJ2B0a;
            ApiRequestPriority apiRequestPriority2 = ApiRequestPriority.LOW;
            c1762AAnYcst2.L$0 = aAnYcst2;
            c1762AAnYcst2.L$1 = jsonObject2;
            c1762AAnYcst2.L$2 = str9;
            c1762AAnYcst2.L$3 = str6;
            c1762AAnYcst2.L$4 = str7;
            c1762AAnYcst2.L$5 = str8;
            c1762AAnYcst2.J$0 = jRD35B;
            c1762AAnYcst2.J$1 = jOZuW0;
            c1762AAnYcst2.I$0 = iNZaGFW;
            i10 = i15;
            c1762AAnYcst2.label = 1;
            jsonObject4 = jsonObject2;
            str13 = str9;
            str14 = str6;
            str15 = str7;
            str16 = str8;
            c1762AAnYcst3 = c1762AAnYcst2;
            objELbhX59K = mY3jR2.eLbhX59K(jsonObject4, str13, str14, str15, str16, apiRequestPriority2, c1762AAnYcst3);
            if (objELbhX59K != coroutine_suspended) {
                i11 = iNZaGFW;
                aAnYcst3 = aAnYcst2;
                jsonObject3 = jsonObject4;
                str11 = str14;
                str7 = str15;
                str12 = str16;
                c1762AAnYcst = c1762AAnYcst3;
                j10 = jOZuW0;
                str10 = str13;
                j11 = jRD35B;
                long j18 = j10;
                aAnYcst4 = (p597th.AAnYcst) objELbhX59K;
                rNKsLmd = RNKsLmd.eszJ2B0a;
                paymentHistoryResponse = (PaymentHistoryResponse) aAnYcst4.eszJ2B0a();
                if (paymentHistoryResponse != null) {
                    responseCode = paymentHistoryResponse.getResponseCode();
                } else {
                    responseCode = str5;
                }
                paymentHistoryResponse2 = (PaymentHistoryResponse) aAnYcst4.eszJ2B0a();
                if (paymentHistoryResponse2 != null) {
                    httpCode = paymentHistoryResponse2.getHttpCode();
                } else {
                    httpCode = str5;
                }
                if (!rNKsLmd.q1ORKN(responseCode, httpCode)) {
                }
                i12 = MY3jR.eszJ2B0a[aAnYcst4.eLbhX59K().ordinal()];
                if (i12 == 1) {
                    return (PaymentHistoryResponse) aAnYcst4.eszJ2B0a();
                }
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return coroutine_suspended;
        }
        return str5;
    }
}
