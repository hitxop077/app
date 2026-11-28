package net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback;

import Mj.UpiCircleDetails;
import Mj.UpiLrnDetails;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {
    public final QLaNltKD aXYSYCVY;
    public final boolean eLbhX59K;
    public final net.one97.paytm.pluginupi.common.repository.N1vNRFSd eszJ2B0a;
    public static final AAnYcst zDWsfFRp = new AAnYcst(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        REPOSITORY_UNAVAILABLE("repository_unavailable"),
        CACHE_READ_ERROR("cache_read_error"),
        RESPONSE_NOT_MULTI_PSP("response_not_multi_psp"),
        LRN_MISSING("lrn_missing"),
        CIRCLE_MISSING("circle_missing"),
        INSTRUMENT_MAP_FAILED("instrument_map_failed");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String reasonCode;

        MY3jR(String str) {
            this.reasonCode = str;
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        public final String getReasonCode() {
            return this.reasonCode;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<UpiMultiPspProfileResponse, Unit> $onDeliver;
        final /* synthetic */ Function1<net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $onFailure;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 aXYSYCVY;
            public final /* synthetic */ Function1 eLbhX59K;
            public final /* synthetic */ W7Cnq5 eszJ2B0a;

            public MY3jR(W7Cnq5 w7Cnq5, Function1 function1, Function1 function2) {
                this.eszJ2B0a = w7Cnq5;
                this.aXYSYCVY = function1;
                this.eLbhX59K = function2;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(SFMiYa sFMiYa) {
                if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                    this.eLbhX59K.invoke(sFMiYa);
                } else {
                    W7Cnq5.oyaOvpOs(this.eszJ2B0a, MY3jR.RESPONSE_NOT_MULTI_PSP, null, 2, null);
                    this.aXYSYCVY.invoke(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                this.eszJ2B0a.rtsRj(MY3jR.CACHE_READ_ERROR, n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null);
                Function1 function1 = this.aXYSYCVY;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(n1vNRFSd);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function1<? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function1, Function1<? super UpiMultiPspProfileResponse, Unit> function2, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$onFailure = function1;
            this.$onDeliver = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new RFQ3AA8(this.$onFailure, this.$onDeliver, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd = W7Cnq5.this.eszJ2B0a;
            if (n1vNRFSd != null) {
                n1vNRFSd.sgXstV(new MY3jR(W7Cnq5.this, this.$onFailure, this.$onDeliver));
                return Unit.INSTANCE;
            }
            W7Cnq5.oyaOvpOs(W7Cnq5.this, MY3jR.REPOSITORY_UNAVAILABLE, null, 2, null);
            this.$onFailure.invoke(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public W7Cnq5(net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, QLaNltKD hostCoroutineScope, boolean z10) {
        Intrinsics.checkNotNullParameter(hostCoroutineScope, "hostCoroutineScope");
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = hostCoroutineScope;
        this.eLbhX59K = z10;
    }

    public static final Unit jAM6dcNA(kotlinx.coroutines.SFMiYa sFMiYa, net.one97.paytm.pluginupi.common.network.N1vNRFSd err) {
        Intrinsics.checkNotNullParameter(err, "err");
        if (sFMiYa.isActive()) {
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(err)));
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void oyaOvpOs(W7Cnq5 w7Cnq5, MY3jR mY3jR, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        w7Cnq5.rtsRj(mY3jR, str);
    }

    public static final Unit qLLw0g(Function1 function1, net.one97.paytm.pluginupi.common.network.N1vNRFSd err) {
        Intrinsics.checkNotNullParameter(err, "err");
        function1.invoke(new GMtmhHQ.MY3jR(err));
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(kotlinx.coroutines.SFMiYa sFMiYa, Function1 function1, W7Cnq5 w7Cnq5, UpiMultiPspProfileResponse profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!sFMiYa.isActive()) {
            return Unit.INSTANCE;
        }
        GMtmhHQ gMtmhHQ = (GMtmhHQ) function1.invoke(profile);
        if (gMtmhHQ instanceof GMtmhHQ.MY3jR) {
            oyaOvpOs(w7Cnq5, MY3jR.INSTRUMENT_MAP_FAILED, null, 2, null);
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure((Throwable) ((GMtmhHQ.MY3jR) gMtmhHQ).eLbhX59K())));
        } else {
            if (!(gMtmhHQ instanceof GMtmhHQ.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            Iterable iterable = (Iterable) ((GMtmhHQ.AAnYcst) gMtmhHQ).eLbhX59K();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList.add(p078cf.XbU7b.eszJ2B0a.yxejkub((UpiSinglePspBankAccount) it2.next()));
            }
            sFMiYa.jAM6dcNA(arrayList, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(Function1 function1, W7Cnq5 w7Cnq5, UpiMultiPspProfileResponse profile) {
        UpiProfileDetail upiProfileDetail;
        Intrinsics.checkNotNullParameter(profile, "profile");
        UpiRespDetails upiRespDetails = profile.getUpiRespDetails();
        UpiLrnDetails upiLrnDetails = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getUpiLrnDetails();
        if (upiLrnDetails != null) {
            function1.invoke(new GMtmhHQ.AAnYcst(upiLrnDetails));
        } else {
            oyaOvpOs(w7Cnq5, MY3jR.LRN_MISSING, null, 2, null);
            function1.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
        }
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(Function1 function1, net.one97.paytm.pluginupi.common.network.N1vNRFSd err) {
        Intrinsics.checkNotNullParameter(err, "err");
        function1.invoke(new GMtmhHQ.MY3jR(err));
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(Function1 function1, W7Cnq5 w7Cnq5, UpiMultiPspProfileResponse profile) {
        UpiProfileDetail upiProfileDetail;
        Intrinsics.checkNotNullParameter(profile, "profile");
        UpiRespDetails upiRespDetails = profile.getUpiRespDetails();
        UpiCircleDetails upiCircleDetails = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getUpiCircleDetails();
        if (upiCircleDetails != null) {
            function1.invoke(new GMtmhHQ.AAnYcst(upiCircleDetails));
        } else {
            oyaOvpOs(w7Cnq5, MY3jR.CIRCLE_MISSING, null, 2, null);
            function1.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
        }
        return Unit.INSTANCE;
    }

    public final void mTWLV(final kotlinx.coroutines.SFMiYa cont, final Function1 mapProfile) {
        Intrinsics.checkNotNullParameter(cont, "cont");
        Intrinsics.checkNotNullParameter(mapProfile, "mapProfile");
        n84TFkA9(new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.rJCQt16(cont, mapProfile, this, (UpiMultiPspProfileResponse) obj);
            }
        }, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.jAM6dcNA(cont, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj);
            }
        });
    }

    public final void n84TFkA9(Function1 function1, Function1 function2) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, Q5YIo.eszJ2B0a(), null, new RFQ3AA8(function2, function1, null), 2, null);
    }

    public final void q1ORKN(final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        n84TFkA9(new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.uTIfLNK0(callback, this, (UpiMultiPspProfileResponse) obj);
            }
        }, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.uYRSwDm(callback, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj);
            }
        });
    }

    public final void rjljd6i(final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        n84TFkA9(new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.zPJpxWz(callback, this, (UpiMultiPspProfileResponse) obj);
            }
        }, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.qLLw0g(callback, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj);
            }
        });
    }

    public final void rtsRj(MY3jR mY3jR, String str) {
        String str2;
        Object objM429constructorimpl;
        if (str != null) {
            str2 = " errorCode=" + str;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        String str3 = mY3jR.getReasonCode() + str2;
        try {
            Result.Companion companion = Result.INSTANCE;
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
            rfq3aa8ELbhX59K.rjljd6i(rfq3aa8ELbhX59K.getApplicationContext(), p138ef.GU39Hcg.qLLw0g.eszJ2B0a().aXYSYCVY(str3).zPJpxWz(ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EAS).oZ7qYn("eas_fallback_cache_only_profile").qLLw0g("TPAP_MONEYTRANSFER").dUI84(str3).eszJ2B0a());
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    public final boolean yxejkub() {
        return this.eLbhX59K;
    }
}
