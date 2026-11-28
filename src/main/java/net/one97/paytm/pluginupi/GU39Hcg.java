package net.one97.paytm.pluginupi;

import Kj.MandateMetadata;
import Kj.RespDetails;
import Kj.UpiLiteAutoPayModel;
import Mj.UpiBankPspDetail;
import Mj.UpiCircleDetails;
import Mj.UpiLrnDetails;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.checkbalance.UPICheckBalanceHelper;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.pluginupi.common.utils.UjGBKKw;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import p688wj.O5Z56VT6;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg implements net.one97.paytm.pluginupi.RFQ3AA8 {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Context $context;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 eszJ2B0a;

            public MY3jR(Function1 function1) {
                this.eszJ2B0a = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiProfileDetail upiProfileDetail;
                if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                    this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                    return;
                }
                UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
                UpiCircleDetails upiCircleDetails = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getUpiCircleDetails();
                if (upiCircleDetails != null) {
                    this.eszJ2B0a.invoke(new GMtmhHQ.AAnYcst(upiCircleDetails));
                } else {
                    this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.eszJ2B0a;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Context context, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Vj.MY3jR.zDWsfFRp(this.$context, null).oZ7qYn(new MY3jR(this.$callback), "", "");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Activity $context;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 eszJ2B0a;

            public MY3jR(Function1 function1) {
                this.eszJ2B0a = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiProfileDetail upiProfileDetail;
                if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                    this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                    return;
                }
                UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
                List<UpiSinglePspBankAccount> singlePspInstrumentList = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getSinglePspInstrumentList();
                if (singlePspInstrumentList != null) {
                    this.eszJ2B0a.invoke(new GMtmhHQ.AAnYcst(singlePspInstrumentList));
                } else {
                    this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.eszJ2B0a;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Bv3FS(Activity activity, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$context = activity;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Bv3FS(this.$context, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Vj.MY3jR.zDWsfFRp(this.$context, null).oZ7qYn(new MY3jR(this.$callback), "", "");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1857GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ net.one97.paytm.pluginupi.common.repository.N1vNRFSd $commonRepository;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.GU39Hcg$GU39Hcg$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 aXYSYCVY;
            public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.N1vNRFSd eszJ2B0a;

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.GU39Hcg$GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1858MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
                public final /* synthetic */ Function1 aXYSYCVY;
                public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.N1vNRFSd eszJ2B0a;

                public C1858MY3jR(net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, Function1 function1) {
                    this.eszJ2B0a = n1vNRFSd;
                    this.aXYSYCVY = function1;
                }

                @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
                public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                    MandateMetadata mandateMetadata;
                    MandateMetadata mandateMetadata2;
                    Objects.toString(sFMiYa);
                    if (!(sFMiYa instanceof UpiLiteAutoPayModel)) {
                        this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                        return;
                    }
                    Objects.toString(sFMiYa);
                    this.eszJ2B0a.asrpyB(false);
                    UpiLiteAutoPayModel upiLiteAutoPayModel = (UpiLiteAutoPayModel) sFMiYa;
                    RespDetails respDetails = upiLiteAutoPayModel.getRespDetails();
                    String mandateStatus = null;
                    String balanceThreshold = (respDetails == null || (mandateMetadata2 = respDetails.getMandateMetadata()) == null) ? null : mandateMetadata2.getBalanceThreshold();
                    RespDetails respDetails2 = upiLiteAutoPayModel.getRespDetails();
                    if (respDetails2 != null && (mandateMetadata = respDetails2.getMandateMetadata()) != null) {
                        mandateStatus = mandateMetadata.getMandateStatus();
                    }
                    if (!Intrinsics.areEqual(mandateStatus, "REVOKED")) {
                        this.eszJ2B0a.k1RnCK1W(balanceThreshold);
                    }
                    this.aXYSYCVY.invoke(new GMtmhHQ.AAnYcst(balanceThreshold));
                }

                @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
                public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                    Function1 function1 = this.aXYSYCVY;
                    if (n1vNRFSd == null) {
                        n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                    }
                    function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
                }
            }

            public MY3jR(net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, Function1 function1) {
                this.eszJ2B0a = n1vNRFSd;
                this.aXYSYCVY = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiProfileDetail upiProfileDetail;
                UpiProfileDetail upiProfileDetail2;
                UpiLrnDetails upiLrnDetails;
                if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                    this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                    return;
                }
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
                Boolean boolIsLiteAutopayEligible = (upiRespDetails == null || (upiProfileDetail2 = upiRespDetails.getUpiProfileDetail()) == null || (upiLrnDetails = upiProfileDetail2.getUpiLrnDetails()) == null) ? null : upiLrnDetails.isLiteAutopayEligible();
                UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
                UpiLrnDetails upiLrnDetails2 = (upiRespDetails2 == null || (upiProfileDetail = upiRespDetails2.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getUpiLrnDetails();
                if (upiLrnDetails2 != null) {
                    upiLrnDetails2.getLrn();
                }
                if (boolIsLiteAutopayEligible == null || upiLrnDetails2 == null) {
                    this.aXYSYCVY.invoke(new GMtmhHQ.AAnYcst(null));
                } else if (!boolIsLiteAutopayEligible.booleanValue()) {
                    this.aXYSYCVY.invoke(new GMtmhHQ.AAnYcst(null));
                } else {
                    net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
                    n1vNRFSd.gOqrBax(new C1858MY3jR(n1vNRFSd, this.aXYSYCVY), upiLrnDetails2.getLrn(), "", "");
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.aXYSYCVY;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1857GU39Hcg(net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super C1857GU39Hcg> continuation) {
            super(2, continuation);
            this.$commonRepository = n1vNRFSd;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1857GU39Hcg(this.$commonRepository, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd = this.$commonRepository;
            n1vNRFSd.oZ7qYn(new MY3jR(n1vNRFSd, this.$callback), "", "");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1857GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Context $context;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 eszJ2B0a;

            public MY3jR(Function1 function1) {
                this.eszJ2B0a = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiProfileDetail upiProfileDetail;
                if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                    this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                    return;
                }
                UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
                UpiLrnDetails upiLrnDetails = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getUpiLrnDetails();
                if (upiLrnDetails != null) {
                    this.eszJ2B0a.invoke(new GMtmhHQ.AAnYcst(upiLrnDetails));
                } else {
                    this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.eszJ2B0a;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HicDZW(Context context, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$context, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Vj.MY3jR.zDWsfFRp(this.$context, null).oZ7qYn(new MY3jR(this.$callback), "", "");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Activity $context;
        final /* synthetic */ net.one97.paytm.pluginupi.AAnYcst $metaInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public JQAVH(Activity activity, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$context = activity;
            this.$metaInfo = aAnYcst;
            this.$callback = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Function1 function1, ZKBAd zKBAd) {
            function1.invoke(new GMtmhHQ.AAnYcst(zKBAd));
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new JQAVH(this.$context, this.$metaInfo, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Wj.AAnYcst aAnYcstIvfTYNl = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl();
            Activity activity = this.$context;
            net.one97.paytm.pluginupi.AAnYcst aAnYcst = this.$metaInfo;
            final Function1<GMtmhHQ, Unit> function1 = this.$callback;
            aAnYcstIvfTYNl.dUI84(activity, aAnYcst, new Function1() { // from class: net.one97.paytm.pluginupi.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return GU39Hcg.JQAVH.invokeSuspend$lambda$0(function1, (ZKBAd) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRefId;
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Activity $context;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 aXYSYCVY;
            public final /* synthetic */ String eszJ2B0a;

            public MY3jR(String str, Function1 function1) {
                this.eszJ2B0a = str;
                this.aXYSYCVY = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiProfileDetail upiProfileDetail;
                if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                    this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                    return;
                }
                UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
                UpiSinglePspBankAccount singlePspInstrumentByAccRefId = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getSinglePspInstrumentByAccRefId(this.eszJ2B0a);
                if (singlePspInstrumentByAccRefId != null) {
                    this.aXYSYCVY.invoke(new GMtmhHQ.AAnYcst(singlePspInstrumentByAccRefId));
                } else {
                    this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.aXYSYCVY;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Activity activity, String str, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$context = activity;
            this.$accRefId = str;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$context, this.$accRefId, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Vj.MY3jR.zDWsfFRp(this.$context, null).oZ7qYn(new MY3jR(this.$accRefId, this.$callback), "", "");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRefId;
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Context $context;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 aXYSYCVY;
            public final /* synthetic */ String eszJ2B0a;

            public MY3jR(String str, Function1 function1) {
                this.eszJ2B0a = str;
                this.aXYSYCVY = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiBankPspDetail pspLinkedAccount;
                String pspName;
                UpiProfileDetail upiProfileDetail;
                if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                    this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                    return;
                }
                UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
                UpiSinglePspBankAccount singlePspInstrumentByAccRefId = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getSinglePspInstrumentByAccRefId(this.eszJ2B0a);
                if (singlePspInstrumentByAccRefId == null || (pspLinkedAccount = singlePspInstrumentByAccRefId.getPspLinkedAccount()) == null || (pspName = pspLinkedAccount.getPspName()) == null) {
                    this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                } else {
                    this.aXYSYCVY.invoke(new GMtmhHQ.AAnYcst(pspName));
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.aXYSYCVY;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Lx1jI(Context context, String str, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$accRefId = str;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Lx1jI(this.$context, this.$accRefId, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Vj.MY3jR.zDWsfFRp(this.$context, null).oZ7qYn(new MY3jR(this.$accRefId, this.$callback), "", "");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        dontShow,
        successWithNewProfile,
        successWithOldProfile,
        failureWithNoResponse;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Activity $context;
        final /* synthetic */ String $featureType;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ String aXYSYCVY;
            public final /* synthetic */ Function1 eszJ2B0a;

            public MY3jR(Function1 function1, String str) {
                this.eszJ2B0a = function1;
                this.aXYSYCVY = str;
            }

            /* JADX WARN: Code duplicated, block: B:42:0x00ae A[EDGE_INSN: B:42:0x00ae->B:43:0x00af BREAK  A[LOOP:1: B:31:0x0079->B:57:0x0079]] */
            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiProfileDetail upiProfileDetail;
                UpiSinglePspBankAccount singlePspInstrumentByAccRefId;
                UpiBankPspDetail upiBankPspDetail;
                ArrayList<String> bankAccountFeatureList;
                UpiProfileDetail upiProfileDetail2;
                UpiProfileDetail upiProfileDetail3;
                if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                    this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                    return;
                }
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
                ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts = (upiRespDetails == null || (upiProfileDetail3 = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail3.getUpiMultiPspBankAccounts();
                ArrayList arrayList = new ArrayList();
                if (upiMultiPspBankAccounts != null) {
                    String str = this.aXYSYCVY;
                    for (UpiMultiPspBankAccount upiMultiPspBankAccount : upiMultiPspBankAccounts) {
                        Map<String, UpiBankPspDetail> pspWiseLinkedDetails = upiMultiPspBankAccount.getPspWiseLinkedDetails();
                        if (upiMultiPspBankAccount.getPrefferedAccRefId() == null || pspWiseLinkedDetails == null || (upiBankPspDetail = pspWiseLinkedDetails.get(upiMultiPspBankAccount.getPrefferedAccRefId())) == null || (bankAccountFeatureList = upiBankPspDetail.getBankAccountFeatureList()) == null || !bankAccountFeatureList.contains(str)) {
                            if (pspWiseLinkedDetails == null) {
                                singlePspInstrumentByAccRefId = null;
                                break;
                            }
                            Iterator<Map.Entry<String, UpiBankPspDetail>> it2 = pspWiseLinkedDetails.entrySet().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Map.Entry<String, UpiBankPspDetail> next = it2.next();
                                    String key = next.getKey();
                                    ArrayList<String> bankAccountFeatureList2 = next.getValue().getBankAccountFeatureList();
                                    if (bankAccountFeatureList2 != null && bankAccountFeatureList2.contains(str)) {
                                        UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
                                        if (upiRespDetails2 != null && (upiProfileDetail = upiRespDetails2.getUpiProfileDetail()) != null) {
                                            singlePspInstrumentByAccRefId = upiProfileDetail.getSinglePspInstrumentByAccRefId(key);
                                            break;
                                        }
                                        break;
                                    }
                                }
                                singlePspInstrumentByAccRefId = null;
                                break;
                            }
                        }
                        UpiRespDetails upiRespDetails3 = upiMultiPspProfileResponse.getUpiRespDetails();
                        if (upiRespDetails3 == null || (upiProfileDetail2 = upiRespDetails3.getUpiProfileDetail()) == null) {
                            singlePspInstrumentByAccRefId = null;
                            break;
                        } else {
                            String prefferedAccRefId = upiMultiPspBankAccount.getPrefferedAccRefId();
                            Intrinsics.checkNotNull(prefferedAccRefId);
                            singlePspInstrumentByAccRefId = upiProfileDetail2.getSinglePspInstrumentByAccRefId(prefferedAccRefId);
                        }
                        if (singlePspInstrumentByAccRefId != null) {
                            arrayList.add(singlePspInstrumentByAccRefId);
                        }
                    }
                }
                this.eszJ2B0a.invoke(new GMtmhHQ.AAnYcst(arrayList));
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.eszJ2B0a;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(Activity activity, Function1<? super GMtmhHQ, Unit> function1, String str, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$context = activity;
            this.$callback = function1;
            this.$featureType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$context, this.$callback, this.$featureType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Vj.MY3jR.zDWsfFRp(this.$context, null).oZ7qYn(new MY3jR(this.$callback, this.$featureType), "", "");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ net.one97.paytm.pluginupi.AAnYcst $metaInfo;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 eszJ2B0a;

            public MY3jR(Function1 function1) {
                this.eszJ2B0a = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiProfileDetail upiProfileDetail;
                if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                    this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                } else {
                    UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
                    this.eszJ2B0a.invoke(new GMtmhHQ.AAnYcst((upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getUpiCmIdDetails()));
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.eszJ2B0a;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Context context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$metaInfo = aAnYcst;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$context, this.$metaInfo, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdZDWsfFRp = Vj.MY3jR.zDWsfFRp(this.$context, null);
            MY3jR mY3jR = new MY3jR(this.$callback);
            net.one97.paytm.pluginupi.AAnYcst aAnYcst = this.$metaInfo;
            n1vNRFSdZDWsfFRp.oZ7qYn(mY3jR, "", aAnYcst != null ? aAnYcst.zDWsfFRp() : null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Context $context;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 eszJ2B0a;

            public MY3jR(Function1 function1) {
                this.eszJ2B0a = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                    this.eszJ2B0a.invoke(new GMtmhHQ.AAnYcst(sFMiYa));
                } else {
                    this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.eszJ2B0a;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SFMiYa(Context context, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new SFMiYa(this.$context, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Vj.MY3jR.zDWsfFRp(this.$context, null).oZ7qYn(new MY3jR(this.$callback), "", "");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Activity $context;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 eszJ2B0a;

            public MY3jR(Function1 function1) {
                this.eszJ2B0a = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                    this.eszJ2B0a.invoke(new GMtmhHQ.AAnYcst(sFMiYa));
                } else {
                    this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.eszJ2B0a;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public VVpVRy(Activity activity, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$context = activity;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$context, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Vj.MY3jR.zDWsfFRp(this.$context, null).oZ7qYn(new MY3jR(this.$callback), "", "");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Activity $context;
        final /* synthetic */ String $vpa;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 aXYSYCVY;
            public final /* synthetic */ String eszJ2B0a;

            public MY3jR(String str, Function1 function1) {
                this.eszJ2B0a = str;
                this.aXYSYCVY = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiProfileDetail upiProfileDetail;
                if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                    this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                    return;
                }
                UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
                List<UpiSinglePspBankAccount> instrumentListForGivenVpa = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getInstrumentListForGivenVpa(this.eszJ2B0a);
                if (instrumentListForGivenVpa != null) {
                    this.aXYSYCVY.invoke(new GMtmhHQ.AAnYcst(instrumentListForGivenVpa));
                } else {
                    this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.aXYSYCVY;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public W7Cnq5(Activity activity, String str, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$context = activity;
            this.$vpa = str;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$context, this.$vpa, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Vj.MY3jR.zDWsfFRp(this.$context, null).oZ7qYn(new MY3jR(this.$vpa, this.$callback), "", "");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ Activity $context;
        final /* synthetic */ String $pspName;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function1 aXYSYCVY;
            public final /* synthetic */ String eszJ2B0a;

            public MY3jR(String str, Function1 function1) {
                this.eszJ2B0a = str;
                this.aXYSYCVY = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiProfileDetail upiProfileDetail;
                if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                    this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                    return;
                }
                UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
                List<UpiSinglePspBankAccount> instrumentListForGivenPsp = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getInstrumentListForGivenPsp(this.eszJ2B0a);
                if (instrumentListForGivenPsp != null) {
                    this.aXYSYCVY.invoke(new GMtmhHQ.AAnYcst(instrumentListForGivenPsp));
                } else {
                    this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Function1 function1 = this.aXYSYCVY;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(Activity activity, String str, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$context = activity;
            this.$pspName = str;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$context, this.$pspName, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Vj.MY3jR.zDWsfFRp(this.$context, null).oZ7qYn(new MY3jR(this.$pspName, this.$callback), "", "");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit gA0EO(Ref.ObjectRef objectRef, UjGBKKw ujGBKKw, Context context, String str, Function1 function1, net.one97.paytm.pluginupi.common.network.N1vNRFSd it2) {
        T t10;
        Intrinsics.checkNotNullParameter(it2, "it");
        UpiGTMLoader.pv6OM().unpHX();
        if (UpiGTMLoader.pv6OM().unpHX()) {
            t10 = MY3jR.dontShow;
        } else {
            ujGBKKw.osx7Pl0E(context);
            if (ujGBKKw.osx7Pl0E(context)) {
                String str2 = it2.getmErrorCode();
                Qq2TyU2J.ivfTYNl(context, "upi_id_activation_homepage", "new_cache_available_check", new ArrayList(CollectionsKt.mutableListOf("new_cache_not_available", "", "", "", str2 == null ? "" : str2, str)), "", "/upi_id_activation_homepage", "TPAP_UPI");
                ujGBKKw.q1ORKN(context);
                MY3jR mY3jR = ujGBKKw.q1ORKN(context) ? MY3jR.successWithOldProfile : MY3jR.dontShow;
                Qq2TyU2J.ivfTYNl(context, "upi_id_activation_homepage", "old_cache_available_check", new ArrayList(CollectionsKt.mutableListOf("old_cache_available", ujGBKKw.q1ORKN(context) ? "true" : SDKConstants.FALSE, mY3jR.name(), "", "", str)), "", "/upi_id_activation_homepage", "TPAP_UPI");
                t10 = mY3jR;
            } else {
                MY3jR mY3jR2 = UpiGTMLoader.pv6OM().cOkM2() ? MY3jR.failureWithNoResponse : MY3jR.dontShow;
                String strName = mY3jR2.name();
                String str3 = it2.getmErrorCode();
                Qq2TyU2J.ivfTYNl(context, "upi_id_activation_homepage", "new_cache_available_check", new ArrayList(CollectionsKt.mutableListOf("new_cache_not_available", "", strName, "", str3 == null ? "" : str3, str)), "", "/upi_id_activation_homepage", "TPAP_UPI");
                t10 = mY3jR2;
                if (!UpiGTMLoader.pv6OM().unpHX()) {
                    String strName2 = mY3jR2.name();
                    String str4 = it2.getmErrorCode();
                    Qq2TyU2J.ivfTYNl(context, "upi_id_activation_homepage", "old_cache_available_check", new ArrayList(CollectionsKt.mutableListOf("old_cache_not_available", "", strName2, "", str4 == null ? "" : str4, str)), "", "/upi_id_activation_homepage", "TPAP_UPI");
                    t10 = mY3jR2;
                }
            }
        }
        objectRef.element = t10;
        Objects.toString(t10);
        function1.invoke(objectRef.element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit jdF33N(UjGBKKw ujGBKKw, Context context, Ref.ObjectRef objectRef, String str, Function1 function1, p023ak.MY3jR it2) {
        Context context2;
        T t10;
        Intrinsics.checkNotNullParameter(it2, "it");
        Objects.toString(it2);
        if (ujGBKKw.qLLw0g(context)) {
            context2 = context;
            t10 = MY3jR.successWithNewProfile;
        } else {
            List listDUI84 = ujGBKKw.dUI84(context);
            int iRNBr2J6 = UpiGTMLoader.pv6OM().rNBr2J6();
            int iQLTwSRg = UpiGTMLoader.pv6OM().qLTwSRg();
            List listRjljd6i = ujGBKKw.rjljd6i(context);
            if (listRjljd6i.isEmpty()) {
                MY3jR mY3jR = MY3jR.dontShow;
            }
            String strFk0tr = UpiGTMLoader.pv6OM().fk0tr();
            Intrinsics.checkNotNullExpressionValue(strFk0tr, "getBlockedPSPs(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) strFk0tr, new String[]{","}, false, 0, 6, (Object) null);
            int size = listRjljd6i.size() - CollectionsKt.intersect(listRjljd6i, listSplit$default).size();
            listRjljd6i.toString();
            Objects.toString(listSplit$default);
            if (size > 0) {
                context2 = context;
                O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, context2, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "HomeInterstitial", p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("InterstitialDebugUPI", "countToConsider:MoreThan0 with countToConsider:" + size), null, 64, null);
                Objects.toString(listDUI84);
                GU39Hcg gU39Hcg = eszJ2B0a;
                gU39Hcg.mK94T(context2, null);
                if (gU39Hcg.mK94T(context2, null) && listDUI84.size() < iRNBr2J6) {
                    t10 = MY3jR.successWithNewProfile;
                } else if (!gU39Hcg.mK94T(context2, null) || (gU39Hcg.mK94T(context2, null) && listDUI84.size() >= iQLTwSRg)) {
                    t10 = MY3jR.dontShow;
                } else {
                    Objects.toString(objectRef.element);
                    t10 = (MY3jR) objectRef.element;
                }
            } else {
                context2 = context;
                O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, context2, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "HomeInterstitial", p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("InterstitialDebugUPI", "countToConsider:LessThan0 with countToConsider:" + size), null, 64, null);
                t10 = MY3jR.dontShow;
            }
        }
        objectRef.element = t10;
        Qq2TyU2J.ivfTYNl(context, "upi_id_activation_homepage", "new_cache_available_check", new ArrayList(CollectionsKt.mutableListOf("new_cache_available", eszJ2B0a.mK94T(context2, null) ? "true" : SDKConstants.FALSE, ((MY3jR) objectRef.element).name(), String.valueOf(ujGBKKw.dUI84(context).size()), "", str)), "", "/upi_id_activation_homepage", "TPAP_UPI");
        function1.invoke(objectRef.element);
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(Function1 function1, net.one97.paytm.pluginupi.common.network.N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function1.invoke(new GMtmhHQ.MY3jR(it2));
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(Function1 function1, p023ak.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function1.invoke(new GMtmhHQ.AAnYcst(it2));
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.pluginupi.RFQ3AA8
    public void aXYSYCVY(String accRefId, Function1 callback) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strXaBTL6e = UpiGTMLoader.pv6OM().xaBTL6e();
        if (strXaBTL6e != null && strXaBTL6e.length() != 0) {
            callback.invoke(new GMtmhHQ.AAnYcst(UpiGTMLoader.pv6OM().xaBTL6e()));
        } else {
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new Lx1jI(rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.getApplicationContext() : null, accRefId, callback, null), 3, null);
        }
    }

    public void bsO5Vo(Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new Bv3FS(context, callback, null), 3, null);
    }

    public void c1pvtY(Context context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new SFMiYa(context, callback, null), 3, null);
    }

    public void eImdmIyv(Context context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdZDWsfFRp = Vj.MY3jR.zDWsfFRp(context, null);
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        Intrinsics.checkNotNull(n1vNRFSdZDWsfFRp);
        upiUtilsKT.osx7Pl0E(context, n1vNRFSdZDWsfFRp, j10, aAnYcst);
        n1vNRFSdZDWsfFRp.dUI84();
        n1vNRFSdZDWsfFRp.ceTXybVl();
        n1vNRFSdZDWsfFRp.rCZ0V(false);
        n1vNRFSdZDWsfFRp.ax4dV(false);
        upiUtilsKT.sMxPLer(context, j10, n1vNRFSdZDWsfFRp, true, aAnYcst);
    }

    public void eTQUrp(Activity context, String accRefId, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Zj.AAnYcst.eszJ2B0a.eszJ2B0a().osx7Pl0E(context, accRefId, aAnYcst, callback);
    }

    @Override // net.one97.paytm.pluginupi.RFQ3AA8
    public void eszJ2B0a(Context context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, boolean z10, final Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Zj.GU39Hcg.ivfTYNl.eszJ2B0a().qLLw0g(context, new Function1() { // from class: net.one97.paytm.pluginupi.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.qLLw0g(callback, (p023ak.MY3jR) obj);
            }
        }, new Function1() { // from class: net.one97.paytm.pluginupi.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.q1ORKN(callback, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj);
            }
        }, z10);
    }

    public void fk0tr(Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, String str, String str2, by9d0b1.AAnYcst aAnYcst2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) UpiPluginBankLAPActivity.class);
        intent.putExtra("upi_bank_linking_source", aAnYcst != null ? aAnYcst.ivfTYNl() : null);
        intent.putExtra("initiateCompleteFlow", false);
        intent.putExtra("lapPageTitle", str);
        intent.putExtra("lapPageSubTitle", str2);
        intent.putExtra("extra_screenName", aAnYcst != null ? aAnYcst.zDWsfFRp() : null);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, aAnYcst != null ? aAnYcst.eszJ2B0a() : null);
        if (aAnYcst2 != null) {
            aAnYcst2.aXYSYCVY(intent);
        }
    }

    public void jAM6dcNA(Activity context, String vpa, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new W7Cnq5(context, vpa, callback, null), 3, null);
    }

    public boolean mK94T(Context context, net.one97.paytm.pluginupi.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj().eImdmIyv(context);
    }

    public void mTWLV(Activity context, String featureType, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new N1vNRFSd(context, callback, featureType, null), 3, null);
    }

    public void n84TFkA9(Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new JQAVH(context, aAnYcst, callback, null), 3, null);
    }

    public void nyeBEo(String accRefId, Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, by9d0b1.AAnYcst aAnYcst2) {
        Boolean boolDUI84;
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().eLbhX59K(context);
        if (intentELbhX59K != null) {
            intentELbhX59K.putExtra("extra_screenName", aAnYcst != null ? aAnYcst.zDWsfFRp() : null);
            intentELbhX59K.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, aAnYcst != null ? aAnYcst.eszJ2B0a() : null);
            intentELbhX59K.putExtra("selected_acc_ref_id", accRefId);
            intentELbhX59K.putExtra("is_from_merchant_sdk", (aAnYcst == null || (boolDUI84 = aAnYcst.dUI84()) == null) ? false : boolDUI84.booleanValue());
        }
        if (intentELbhX59K != null) {
            if (aAnYcst2 != null) {
                aAnYcst2.aXYSYCVY(intentELbhX59K);
            } else {
                context.startActivity(intentELbhX59K);
            }
        }
    }

    public void oZ7qYn(String accRefId, Activity context, int i10, net.one97.paytm.pluginupi.AAnYcst aAnYcst, UPICheckBalanceWrapper.UPICheckBalanceListener callback) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        new UPICheckBalanceHelper.MY3jR(context, callback).ivfTYNl(context).aXYSYCVY(aAnYcst).eszJ2B0a().nyeBEo(accRefId);
    }

    public void oyaOvpOs(Context context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new HicDZW(context, callback, null), 3, null);
    }

    public void rJCQt16(Activity context, String pspName, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new XbU7b(context, pspName, callback, null), 3, null);
    }

    public void rjljd6i(String accRefId, Activity context, String requestId, net.one97.paytm.pluginupi.AAnYcst aAnYcst, UPICheckBalanceWrapper.UPICheckBalanceListener callback) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        new UPICheckBalanceHelper.MY3jR(context, callback).ivfTYNl(context).dUI84(requestId).aXYSYCVY(aAnYcst).eszJ2B0a().nyeBEo(accRefId);
    }

    public void rtsRj(Context context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdZDWsfFRp = Vj.MY3jR.zDWsfFRp(context, null);
        if (n1vNRFSdZDWsfFRp.m7KrVcu()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new C1857GU39Hcg(n1vNRFSdZDWsfFRp, callback, null), 3, null);
            return;
        }
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        if (upiUtilsKT.ajI4U(context)) {
            callback.invoke(new GMtmhHQ.AAnYcst(upiUtilsKT.fIz14cTt(context)));
        } else {
            callback.invoke(new GMtmhHQ.AAnYcst(null));
        }
    }

    public void sMxPLer(Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new VVpVRy(context, callback, null), 3, null);
    }

    public void uTIfLNK0(Context context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new AAnYcst(context, callback, null), 3, null);
    }

    public void uYRSwDm(Context context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, boolean z10, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z10) {
            ZTkvew3.zlPyDfl(context);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new RFQ3AA8(context, aAnYcst, callback, null), 3, null);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, net.one97.paytm.pluginupi.GU39Hcg$MY3jR] */
    public void wtGiK9b(final Context context, final Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = MY3jR.dontShow;
        Zj.GU39Hcg.MY3jR mY3jR = Zj.GU39Hcg.ivfTYNl;
        final UjGBKKw ujGBKKwRtsRj = mY3jR.eszJ2B0a().rtsRj();
        String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
        if (strGOqrBax == null) {
            strGOqrBax = "";
        }
        final String str = strGOqrBax;
        Qq2TyU2J.ivfTYNl(context, "upi_id_activation_homepage", "invocation_logic_triggered", new ArrayList(CollectionsKt.mutableListOf("", "", "", "", "", str)), "", "/upi_id_activation_homepage", "TPAP_UPI");
        mY3jR.eszJ2B0a().uTIfLNK0(context, new Function1() { // from class: net.one97.paytm.pluginupi.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.jdF33N(ujGBKKwRtsRj, context, objectRef, str, callback, (p023ak.MY3jR) obj);
            }
        }, new Function1() { // from class: net.one97.paytm.pluginupi.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.gA0EO(objectRef, ujGBKKwRtsRj, context, str, callback, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj);
            }
        }, false);
    }

    public void yxejkub(Activity context, String accRefId, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new LNd998w(context, accRefId, callback, null), 3, null);
    }

    public void zPJpxWz(Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        net.one97.paytm.pluginupi.mapperhome.repository.helper.RFQ3AA8.eszJ2B0a.eLbhX59K(context, aAnYcst, callback, str);
    }

    public void z3luKc(Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, String str, String str2, by9d0b1.AAnYcst aAnYcst2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) UpiPluginBankLAPActivity.class);
        intent.putExtra("upi_bank_linking_source", aAnYcst != null ? aAnYcst.ivfTYNl() : null);
        intent.putExtra(tqdchUKWAvwgVj.hNOceFM, str);
        intent.putExtra("lapPageSubTitle", str2);
        intent.putExtra("extra_screenName", aAnYcst != null ? aAnYcst.zDWsfFRp() : null);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, aAnYcst != null ? aAnYcst.eszJ2B0a() : null);
        if (aAnYcst2 != null) {
            aAnYcst2.aXYSYCVY(intent);
        }
    }
}
