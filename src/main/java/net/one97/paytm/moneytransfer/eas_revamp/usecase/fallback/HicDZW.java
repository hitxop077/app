package net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback;

import Mj.UpiCircleDetails;
import Mj.UpiCircleMetaDetails;
import Mj.UpiCircleSecondaryAccountDetail;
import Mj.UpiLrnDetails;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.pluginupi.common.model.LksRT6;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class HicDZW implements net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg {
    public final net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 aXYSYCVY;
    public final QLaNltKD eLbhX59K;
    public final Activity eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function1 {
        public final /* synthetic */ String njNibPNp;

        public AAnYcst(String str) {
            this.njNibPNp = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final GMtmhHQ invoke(UpiMultiPspProfileResponse response) {
            UpiProfileDetail upiProfileDetail;
            Intrinsics.checkNotNullParameter(response, "response");
            UpiRespDetails upiRespDetails = response.getUpiRespDetails();
            UpiSinglePspBankAccount singlePspInstrumentByAccRefId = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getSinglePspInstrumentByAccRefId(this.njNibPNp);
            return singlePspInstrumentByAccRefId != null ? new GMtmhHQ.AAnYcst(CollectionsKt.listOf(singlePspInstrumentByAccRefId)) : new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Function1 {
        public static final GU39Hcg njNibPNp = new GU39Hcg();

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final GMtmhHQ invoke(UpiMultiPspProfileResponse response) {
            UpiProfileDetail upiProfileDetail;
            Intrinsics.checkNotNullParameter(response, "response");
            UpiRespDetails upiRespDetails = response.getUpiRespDetails();
            List<UpiSinglePspBankAccount> singlePspInstrumentList = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getSinglePspInstrumentList();
            return singlePspInstrumentList != null ? new GMtmhHQ.AAnYcst(singlePspInstrumentList) : new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.HicDZW$HicDZW, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1667HicDZW implements Function1 {
        public final /* synthetic */ SFMiYa njNibPNp;

        public C1667HicDZW(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        public final void eszJ2B0a(GMtmhHQ it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (this.njNibPNp.isActive()) {
                if (it2 instanceof GMtmhHQ.MY3jR) {
                    SFMiYa sFMiYa = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure((Throwable) ((GMtmhHQ.MY3jR) it2).eLbhX59K())));
                    return;
                }
                SFMiYa sFMiYa2 = this.njNibPNp;
                Iterable<UpiSinglePspBankAccount> iterable = (Iterable) ((GMtmhHQ.AAnYcst) it2).eLbhX59K();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                for (UpiSinglePspBankAccount upiSinglePspBankAccount : iterable) {
                    Objects.toString(upiSinglePspBankAccount);
                    arrayList.add(p078cf.XbU7b.eszJ2B0a.yxejkub(upiSinglePspBankAccount));
                }
                sFMiYa2.jAM6dcNA(arrayList, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((GMtmhHQ) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements Function1 {
        public final /* synthetic */ SFMiYa njNibPNp;

        public JQAVH(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        public final void eszJ2B0a(GMtmhHQ circleEither) {
            Intrinsics.checkNotNullParameter(circleEither, "circleEither");
            if (!this.njNibPNp.isActive()) {
                SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Circle Status Not Valid"))));
                return;
            }
            if (circleEither instanceof GMtmhHQ.MY3jR) {
                SFMiYa sFMiYa2 = this.njNibPNp;
                Result.Companion companion2 = Result.INSTANCE;
                sFMiYa2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure((Throwable) ((GMtmhHQ.MY3jR) circleEither).eLbhX59K())));
                return;
            }
            if (circleEither instanceof GMtmhHQ.AAnYcst) {
                UpiCircleDetails upiCircleDetails = (UpiCircleDetails) ((GMtmhHQ.AAnYcst) circleEither).eLbhX59K();
                UpiCircleSecondaryAccountDetail upiCircleSecondaryAccountDetail = (UpiCircleSecondaryAccountDetail) CollectionsKt.firstOrNull((List) upiCircleDetails.getSecondaryAccountDetails());
                if (upiCircleSecondaryAccountDetail == null) {
                    SFMiYa sFMiYa3 = this.njNibPNp;
                    Result.Companion companion3 = Result.INSTANCE;
                    sFMiYa3.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "No circle secondary account"))));
                    return;
                }
                UpiCircleMetaDetails metaDetails = upiCircleDetails.getMetaDetails();
                net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b = new net.one97.paytm.moneytransfer.eas.model.XbU7b(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, -1, null);
                xbU7b.setVpa(upiCircleSecondaryAccountDetail.getSecondaryVpa());
                xbU7b.setPrefferedVpa(upiCircleSecondaryAccountDetail.getSecondaryVpa());
                xbU7b.setPspName(upiCircleSecondaryAccountDetail.getSecondaryPsp());
                xbU7b.setAccountType("FULL_DELEGATION");
                xbU7b.setTitle(metaDetails != null ? metaDetails.getTitle() : null);
                xbU7b.setLogoUrl(metaDetails != null ? metaDetails.getLogoUrl() : null);
                xbU7b.setPerTxnLimit(metaDetails != null ? metaDetails.getPerTxnLimit() : null);
                xbU7b.setCircleId(upiCircleSecondaryAccountDetail.getCircleId());
                xbU7b.setPrimaryVpaId(upiCircleSecondaryAccountDetail.getPrimaryVpa());
                xbU7b.setBank(metaDetails != null ? metaDetails.getTitle() : null);
                xbU7b.setPaymentMode(LksRT6.MY3jR.UPICIRCLE);
                xbU7b.setPurposeCode(upiCircleSecondaryAccountDetail.getPurposeCode());
                xbU7b.setUmn(upiCircleSecondaryAccountDetail.getUmn());
                this.njNibPNp.jAM6dcNA(xbU7b, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((GMtmhHQ) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function1 {
        public final /* synthetic */ String njNibPNp;

        public LNd998w(String str) {
            this.njNibPNp = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final GMtmhHQ invoke(UpiMultiPspProfileResponse response) {
            UpiProfileDetail upiProfileDetail;
            Intrinsics.checkNotNullParameter(response, "response");
            UpiRespDetails upiRespDetails = response.getUpiRespDetails();
            List<UpiSinglePspBankAccount> instrumentListForGivenVpa = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getInstrumentListForGivenVpa(this.njNibPNp);
            return instrumentListForGivenVpa != null ? new GMtmhHQ.AAnYcst(instrumentListForGivenVpa) : new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements Function1 {
        public final /* synthetic */ HicDZW gmzPK;
        public final /* synthetic */ SFMiYa njNibPNp;
        public final /* synthetic */ net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 vo5p9AUA;
        public final /* synthetic */ net.one97.paytm.pluginupi.AAnYcst zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ String $accRef;
            final /* synthetic */ SFMiYa $continuation;
            final /* synthetic */ net.one97.paytm.pluginupi.AAnYcst $fallbackMeta;
            final /* synthetic */ Ref.ObjectRef<String> $liteBalance;
            final /* synthetic */ UpiLrnDetails $lrnDetails;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HicDZW this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(HicDZW hicDZW, String str, net.one97.paytm.pluginupi.AAnYcst aAnYcst, UpiLrnDetails upiLrnDetails, Ref.ObjectRef<String> objectRef, SFMiYa sFMiYa, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = hicDZW;
                this.$accRef = str;
                this.$fallbackMeta = aAnYcst;
                this.$lrnDetails = upiLrnDetails;
                this.$liteBalance = objectRef;
                this.$continuation = sFMiYa;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.this$0, this.$accRef, this.$fallbackMeta, this.$lrnDetails, this.$liteBalance, this.$continuation, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM429constructorimpl;
                net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        HicDZW hicDZW = this.this$0;
                        String str = this.$accRef;
                        net.one97.paytm.pluginupi.AAnYcst aAnYcst = this.$fallbackMeta;
                        Result.Companion companion = Result.INSTANCE;
                        this.label = 1;
                        obj = hicDZW.ivfTYNl(str, aAnYcst, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    List list = (List) obj;
                    if (list == null || (xbU7b = (net.one97.paytm.moneytransfer.eas.model.XbU7b) CollectionsKt.firstOrNull(list)) == null) {
                        throw new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                    }
                    objM429constructorimpl = Result.m429constructorimpl(xbU7b);
                    UpiLrnDetails upiLrnDetails = this.$lrnDetails;
                    Ref.ObjectRef<String> objectRef = this.$liteBalance;
                    SFMiYa sFMiYa = this.$continuation;
                    if (Result.m436isSuccessimpl(objM429constructorimpl)) {
                        net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7bELbhX59K = net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.JQAVH.eLbhX59K((net.one97.paytm.moneytransfer.eas.model.XbU7b) objM429constructorimpl, upiLrnDetails, objectRef.element);
                        if (sFMiYa.isActive()) {
                            sFMiYa.jAM6dcNA(xbU7bELbhX59K, null);
                        }
                    }
                    SFMiYa sFMiYa2 = this.$continuation;
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                    if (thM432exceptionOrNullimpl != null && sFMiYa2.isActive()) {
                        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = thM432exceptionOrNullimpl instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd ? (net.one97.paytm.pluginupi.common.network.N1vNRFSd) thM432exceptionOrNullimpl : null;
                        if (n1vNRFSd == null) {
                            n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                        }
                        sFMiYa2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd)));
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $accRef;
            final /* synthetic */ Ref.ObjectRef<String> $liteBalance;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Ref.ObjectRef<String> objectRef, String str, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$liteBalance = objectRef;
                this.$accRef = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$liteBalance, this.$accRef, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Ref.ObjectRef<String> objectRef;
                T t10;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref.ObjectRef<String> objectRef2 = this.$liteBalance;
                    UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                    String str = this.$accRef;
                    this.L$0 = objectRef2;
                    this.label = 1;
                    Object objE0iijGfH = upiPluginUPILiteInteractor.e0iijGfH(str, "EAS", this);
                    if (objE0iijGfH == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef = objectRef2;
                    t10 = objE0iijGfH;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t10 = obj;
                }
                objectRef.element = t10;
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements Function1 {
            public final /* synthetic */ Ref.ObjectRef gmzPK;
            public final /* synthetic */ SFMiYa njNibPNp;
            public final /* synthetic */ UpiLrnDetails vo5p9AUA;

            public RFQ3AA8(SFMiYa sFMiYa, UpiLrnDetails upiLrnDetails, Ref.ObjectRef objectRef) {
                this.njNibPNp = sFMiYa;
                this.vo5p9AUA = upiLrnDetails;
                this.gmzPK = objectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void eszJ2B0a(GMtmhHQ it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                if (!this.njNibPNp.isActive()) {
                    SFMiYa sFMiYa = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new net.one97.paytm.pluginupi.common.network.N1vNRFSd())));
                } else if (it2 instanceof GMtmhHQ.MY3jR) {
                    SFMiYa sFMiYa2 = this.njNibPNp;
                    Result.Companion companion2 = Result.INSTANCE;
                    sFMiYa2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure((Throwable) ((GMtmhHQ.MY3jR) it2).eLbhX59K())));
                } else if (it2 instanceof GMtmhHQ.AAnYcst) {
                    this.njNibPNp.jAM6dcNA(net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.JQAVH.eLbhX59K(p078cf.XbU7b.eszJ2B0a.yxejkub((UpiSinglePspBankAccount) ((GMtmhHQ.AAnYcst) it2).eLbhX59K()), this.vo5p9AUA, (String) this.gmzPK.element), null);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                eszJ2B0a((GMtmhHQ) obj);
                return Unit.INSTANCE;
            }
        }

        public Lx1jI(SFMiYa sFMiYa, net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 w7Cnq5, HicDZW hicDZW, net.one97.paytm.pluginupi.AAnYcst aAnYcst) {
            this.njNibPNp = sFMiYa;
            this.vo5p9AUA = w7Cnq5;
            this.gmzPK = hicDZW;
            this.zYD7SXW6 = aAnYcst;
        }

        public final void eszJ2B0a(GMtmhHQ lrnEither) {
            Intrinsics.checkNotNullParameter(lrnEither, "lrnEither");
            if (!this.njNibPNp.isActive()) {
                SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Lite Status Not Valid"))));
                return;
            }
            if (lrnEither instanceof GMtmhHQ.MY3jR) {
                SFMiYa sFMiYa2 = this.njNibPNp;
                Result.Companion companion2 = Result.INSTANCE;
                sFMiYa2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure((Throwable) ((GMtmhHQ.MY3jR) lrnEither).eLbhX59K())));
                return;
            }
            if (lrnEither instanceof GMtmhHQ.AAnYcst) {
                UpiLrnDetails upiLrnDetails = (UpiLrnDetails) ((GMtmhHQ.AAnYcst) lrnEither).eLbhX59K();
                String accRefId = upiLrnDetails.getAccRefId();
                if (accRefId == null || accRefId.length() == 0) {
                    SFMiYa sFMiYa3 = this.njNibPNp;
                    Result.Companion companion3 = Result.INSTANCE;
                    sFMiYa3.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Accref is empty"))));
                } else {
                    if (!StringsKt.equals(upiLrnDetails.getStatus(), "EXPIRED_PENDING", true) && !StringsKt.equals$default(upiLrnDetails.getStatus(), "ACTIVE", false, 2, null)) {
                        SFMiYa sFMiYa4 = this.njNibPNp;
                        Result.Companion companion4 = Result.INSTANCE;
                        sFMiYa4.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Lite Status Not Valid"))));
                        return;
                    }
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    kotlinx.coroutines.JQAVH.aXYSYCVY(null, new MY3jR(objectRef, accRefId, null), 1, null);
                    Objects.toString(objectRef.element);
                    if (this.vo5p9AUA != null) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.gmzPK.eLbhX59K, null, null, new AAnYcst(this.gmzPK, accRefId, this.zYD7SXW6, upiLrnDetails, objectRef, this.njNibPNp, null), 3, null);
                    } else {
                        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.yxejkub(this.gmzPK.eszJ2B0a, accRefId, this.zYD7SXW6, new RFQ3AA8(this.njNibPNp, upiLrnDetails, objectRef));
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((GMtmhHQ) obj);
            return Unit.INSTANCE;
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function1 {
        public final /* synthetic */ SFMiYa njNibPNp;

        public N1vNRFSd(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        public final void eszJ2B0a(GMtmhHQ it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (this.njNibPNp.isActive()) {
                if (it2 instanceof GMtmhHQ.MY3jR) {
                    SFMiYa sFMiYa = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure((Throwable) ((GMtmhHQ.MY3jR) it2).eLbhX59K())));
                    return;
                }
                SFMiYa sFMiYa2 = this.njNibPNp;
                Iterable iterable = (Iterable) ((GMtmhHQ.AAnYcst) it2).eLbhX59K();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    arrayList.add(p078cf.XbU7b.eszJ2B0a.yxejkub((UpiSinglePspBankAccount) it3.next()));
                }
                sFMiYa2.jAM6dcNA(arrayList, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((GMtmhHQ) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function1 {
        public final /* synthetic */ SFMiYa njNibPNp;

        public RFQ3AA8(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        public final void eszJ2B0a(GMtmhHQ it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (this.njNibPNp.isActive()) {
                if (it2.eszJ2B0a()) {
                    this.njNibPNp.jAM6dcNA(CollectionsKt.listOf(p078cf.XbU7b.eszJ2B0a.yxejkub((UpiSinglePspBankAccount) ((GMtmhHQ.AAnYcst) it2).eLbhX59K())), null);
                } else {
                    SFMiYa sFMiYa = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure((Throwable) ((GMtmhHQ.MY3jR) it2).eLbhX59K())));
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((GMtmhHQ) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Function1 {
        public final /* synthetic */ SFMiYa njNibPNp;

        public W7Cnq5(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        public final void eszJ2B0a(GMtmhHQ it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (this.njNibPNp.isActive()) {
                if (it2 instanceof GMtmhHQ.MY3jR) {
                    SFMiYa sFMiYa = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure((Throwable) ((GMtmhHQ.MY3jR) it2).eLbhX59K())));
                    return;
                }
                SFMiYa sFMiYa2 = this.njNibPNp;
                Iterable iterable = (Iterable) ((GMtmhHQ.AAnYcst) it2).eLbhX59K();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    arrayList.add(p078cf.XbU7b.eszJ2B0a.yxejkub((UpiSinglePspBankAccount) it3.next()));
                }
                sFMiYa2.jAM6dcNA(arrayList, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((GMtmhHQ) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function1 {
        public final /* synthetic */ String njNibPNp;

        public XbU7b(String str) {
            this.njNibPNp = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final GMtmhHQ invoke(UpiMultiPspProfileResponse response) {
            UpiProfileDetail upiProfileDetail;
            Intrinsics.checkNotNullParameter(response, "response");
            UpiRespDetails upiRespDetails = response.getUpiRespDetails();
            List<UpiSinglePspBankAccount> instrumentListForGivenPsp = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getInstrumentListForGivenPsp(this.njNibPNp);
            return instrumentListForGivenPsp != null ? new GMtmhHQ.AAnYcst(instrumentListForGivenPsp) : new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
        }
    }

    public HicDZW(Activity activity, net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 w7Cnq5, QLaNltKD qLaNltKD) {
        this.eszJ2B0a = activity;
        this.aXYSYCVY = w7Cnq5;
        this.eLbhX59K = qLaNltKD;
    }

    @Override // net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg
    public Object aXYSYCVY(net.one97.paytm.pluginupi.AAnYcst aAnYcst, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 w7Cnq5ZPJpxWz = zPJpxWz();
        JQAVH jqavh = new JQAVH(vI3TfJlk);
        if (w7Cnq5ZPJpxWz != null) {
            w7Cnq5ZPJpxWz.rjljd6i(jqavh);
        } else {
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.uTIfLNK0(this.eszJ2B0a, aAnYcst, jqavh);
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg
    public Object eLbhX59K(String str, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 w7Cnq5ZPJpxWz = zPJpxWz();
        if (w7Cnq5ZPJpxWz != null) {
            w7Cnq5ZPJpxWz.mTWLV(vI3TfJlk, new XbU7b(str));
        } else {
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.rJCQt16(this.eszJ2B0a, str, aAnYcst, new W7Cnq5(vI3TfJlk));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg
    public Object eszJ2B0a(net.one97.paytm.pluginupi.AAnYcst aAnYcst, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 w7Cnq5ZPJpxWz = zPJpxWz();
        Lx1jI lx1jI = new Lx1jI(vI3TfJlk, w7Cnq5ZPJpxWz, this, aAnYcst);
        if (w7Cnq5ZPJpxWz != null) {
            w7Cnq5ZPJpxWz.q1ORKN(lx1jI);
        } else {
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.oyaOvpOs(this.eszJ2B0a, aAnYcst, lx1jI);
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg
    public Object ivfTYNl(String str, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 w7Cnq5ZPJpxWz = zPJpxWz();
        if (w7Cnq5ZPJpxWz != null) {
            w7Cnq5ZPJpxWz.mTWLV(vI3TfJlk, new AAnYcst(str));
        } else {
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.yxejkub(this.eszJ2B0a, str, aAnYcst, new RFQ3AA8(vI3TfJlk));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg
    public Object osx7Pl0E(String str, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 w7Cnq5ZPJpxWz = zPJpxWz();
        if (w7Cnq5ZPJpxWz != null) {
            w7Cnq5ZPJpxWz.mTWLV(vI3TfJlk, new LNd998w(str));
        } else {
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.jAM6dcNA(this.eszJ2B0a, str, aAnYcst, new N1vNRFSd(vI3TfJlk));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg
    public Object zDWsfFRp(net.one97.paytm.pluginupi.AAnYcst aAnYcst, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 w7Cnq5ZPJpxWz = zPJpxWz();
        if (w7Cnq5ZPJpxWz != null) {
            w7Cnq5ZPJpxWz.mTWLV(vI3TfJlk, GU39Hcg.njNibPNp);
        } else {
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.bsO5Vo(this.eszJ2B0a, aAnYcst, new C1667HicDZW(vI3TfJlk));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 zPJpxWz() {
        net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.W7Cnq5 w7Cnq5 = this.aXYSYCVY;
        if (w7Cnq5 != null && w7Cnq5.yxejkub()) {
            return w7Cnq5;
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HicDZW(Activity activity, boolean z10, QLaNltKD hostCoroutineScope) {
        this(activity, net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.JQAVH.zDWsfFRp(activity, z10, hostCoroutineScope), hostCoroutineScope);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(hostCoroutineScope, "hostCoroutineScope");
    }
}
