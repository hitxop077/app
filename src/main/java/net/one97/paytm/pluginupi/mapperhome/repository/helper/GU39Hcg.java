package net.one97.paytm.pluginupi.mapperhome.repository.helper;

import Mj.UpiBankPspDetail;
import Mj.UpiCmIdDetails;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiVpaDetails;
import android.app.Activity;
import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p235hk.CreateMapperStatusModel;
import p235hk.StatusRespDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public JSONObject aXYSYCVY;
    public volatile boolean dUI84;
    public Function1 eLbhX59K;
    public Activity eszJ2B0a;
    public IDClkQ0 ivfTYNl;
    public volatile boolean osx7Pl0E;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.mapperhome.repository.helper.GU39Hcg$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1886AAnYcst extends AAnYcst {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1886AAnYcst(String errorMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.eszJ2B0a = errorMessage;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1886AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((C1886AAnYcst) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Error(errorMessage=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String selectedVpa) {
                super(null);
                Intrinsics.checkNotNullParameter(selectedVpa, "selectedVpa");
                this.eszJ2B0a = selectedVpa;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "DeviceBinded(selectedVpa=" + this.eszJ2B0a + ")";
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ GU39Hcg eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;
        public final /* synthetic */ Function1 ivfTYNl;
        public final /* synthetic */ Function2 zDWsfFRp;

        public LNd998w(String str, String str2, GU39Hcg gU39Hcg, Function2 function2, Function1 function1) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = gU39Hcg;
            this.zDWsfFRp = function2;
            this.ivfTYNl = function1;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof CreateMapperStatusModel)) {
                JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.UNABLE_GET_MAPPER_STATUS, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0(), null, "Looks like something went wrong, please try after sometime!", null, 40, null);
                this.ivfTYNl.invoke("Looks like something went wrong, please try after sometime!");
                return;
            }
            if (Intrinsics.areEqual(this.eszJ2B0a, "PORT")) {
                CreateMapperStatusModel createMapperStatusModel = (CreateMapperStatusModel) sFMiYa;
                if (Intrinsics.areEqual(createMapperStatusModel.getRespCode(), "0")) {
                    StatusRespDetails respDetails = createMapperStatusModel.getRespDetails();
                    if (respDetails != null) {
                        respDetails.getPspVpa();
                    }
                    JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.ACTIVATE_MAPPER_SUCCESS, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0(), null, createMapperStatusModel.getRespCode(), "activate_mapper", 8, null);
                    this.zDWsfFRp.invoke(sFMiYa, Boolean.TRUE);
                    return;
                }
                if (Intrinsics.areEqual(createMapperStatusModel.getRespCode(), "INT-1758")) {
                    JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.ACTIVATE_MAPPER_FAILED, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0(), null, createMapperStatusModel.getRespCode(), null, 40, null);
                    StatusRespDetails respDetails2 = createMapperStatusModel.getRespDetails();
                    if (respDetails2 != null) {
                        respDetails2.getPspVpa();
                    }
                    this.zDWsfFRp.invoke(sFMiYa, Boolean.FALSE);
                    return;
                }
                if (Intrinsics.areEqual(createMapperStatusModel.getRespCode(), "INT-1749")) {
                    JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.ACTIVATE_MAPPER_FAILED, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0(), null, createMapperStatusModel.getRespCode(), null, 40, null);
                    StatusRespDetails respDetails3 = createMapperStatusModel.getRespDetails();
                    if (respDetails3 != null) {
                        respDetails3.getPspVpa();
                    }
                    this.zDWsfFRp.invoke(sFMiYa, Boolean.TRUE);
                    return;
                }
                JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.UNABLE_ACTIVATE_MAPPER, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0(), null, "Something went wrong:" + createMapperStatusModel.getRespCode(), null, 40, null);
                StatusRespDetails respDetails4 = createMapperStatusModel.getRespDetails();
                if (respDetails4 != null) {
                    respDetails4.getPspVpa();
                }
                this.zDWsfFRp.invoke(sFMiYa, Boolean.FALSE);
                return;
            }
            CreateMapperStatusModel createMapperStatusModel2 = (CreateMapperStatusModel) sFMiYa;
            if (Intrinsics.areEqual(createMapperStatusModel2.getRespCode(), "0")) {
                StatusRespDetails respDetails5 = createMapperStatusModel2.getRespDetails();
                if (respDetails5 != null) {
                    respDetails5.getPspVpa();
                }
                JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.CREATE_MAPPER_SUCCESS, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0(), null, createMapperStatusModel2.getRespCode(), "create_mapper", 8, null);
                this.zDWsfFRp.invoke(sFMiYa, Boolean.FALSE);
                return;
            }
            if (Intrinsics.areEqual(createMapperStatusModel2.getRespCode(), "INT-1758")) {
                JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.CREATE_MAPPER_FAILED, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0(), null, createMapperStatusModel2.getRespCode(), "consent-true", 8, null);
                StatusRespDetails respDetails6 = createMapperStatusModel2.getRespDetails();
                if (respDetails6 != null) {
                    respDetails6.getPspVpa();
                }
                this.zDWsfFRp.invoke(sFMiYa, Boolean.TRUE);
                return;
            }
            if (Intrinsics.areEqual(createMapperStatusModel2.getRespCode(), "INT-1749")) {
                JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.CREATE_MAPPER_FAILED, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0(), null, createMapperStatusModel2.getRespCode(), "consent-false", 8, null);
                StatusRespDetails respDetails7 = createMapperStatusModel2.getRespDetails();
                if (respDetails7 != null) {
                    respDetails7.getPspVpa();
                }
                this.zDWsfFRp.invoke(sFMiYa, Boolean.FALSE);
                return;
            }
            JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.UNABLE_GET_MAPPER_STATUS, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0(), null, "Looks like something went wrong, please try after sometime: " + createMapperStatusModel2.getRespCode(), null, 40, null);
            StatusRespDetails respDetails8 = createMapperStatusModel2.getRespDetails();
            if (respDetails8 != null) {
                respDetails8.getPspVpa();
            }
            this.zDWsfFRp.invoke(sFMiYa, Boolean.FALSE);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String alertMessage;
            if (n1vNRFSd == null || (alertMessage = n1vNRFSd.getAlertMessage()) == null) {
                alertMessage = Constants.UNKNOWN_ERROR;
            }
            String str = alertMessage;
            JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.UNABLE_GET_MAPPER_STATUS, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0(), null, str, null, 40, null);
            this.ivfTYNl.invoke(str);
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
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $source;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ String $source;
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(GU39Hcg gU39Hcg, String str, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
                this.$source = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$1(String str, GU39Hcg gU39Hcg, GMtmhHQ gMtmhHQ) throws JSONException {
                Object next;
                UpiRespDetails upiRespDetails = gMtmhHQ instanceof GMtmhHQ.AAnYcst ? ((UpiMultiPspProfileResponse) ((GMtmhHQ.AAnYcst) gMtmhHQ).eLbhX59K()).getUpiRespDetails() : null;
                if (upiRespDetails == null) {
                    JQAVH jqavh = JQAVH.eszJ2B0a;
                    JQAVH.MY3jR mY3jR = JQAVH.MY3jR.PROFILE_EMPTY;
                    JQAVH.aXYSYCVY(jqavh, mY3jR, str, gU39Hcg.uTIfLNK0(), null, null, null, 56, null);
                    gU39Hcg.oyaOvpOs(false, null, mY3jR.getValue(), net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS);
                } else if (gU39Hcg.rtsRj()) {
                    UpiProfileDetail upiProfileDetail = upiRespDetails.getUpiProfileDetail();
                    ArrayList<UpiCmIdDetails> upiCmIdDetails = upiProfileDetail != null ? upiProfileDetail.getUpiCmIdDetails() : null;
                    if (upiCmIdDetails == null || upiCmIdDetails.isEmpty()) {
                        JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.CMID_DETAILS_NOT_FOUND, str, gU39Hcg.uTIfLNK0(), null, null, null, 56, null);
                        AAnYcst aAnYcstJAM6dcNA = gU39Hcg.jAM6dcNA(upiRespDetails, str);
                        if (aAnYcstJAM6dcNA instanceof AAnYcst.MY3jR) {
                            gU39Hcg.dUI84(gU39Hcg.uTIfLNK0(), ((AAnYcst.MY3jR) aAnYcstJAM6dcNA).eszJ2B0a(), str);
                        } else {
                            if (!(aAnYcstJAM6dcNA instanceof AAnYcst.C1886AAnYcst)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            gU39Hcg.oyaOvpOs(false, null, ((AAnYcst.C1886AAnYcst) aAnYcstJAM6dcNA).eszJ2B0a(), net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS);
                        }
                    } else {
                        Iterator<T> it2 = upiCmIdDetails.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            UpiCmIdDetails upiCmIdDetails2 = (UpiCmIdDetails) next;
                            if (Intrinsics.areEqual(upiCmIdDetails2.getStatus(), Mj.GU39Hcg.ACTIVE.getValue()) && Intrinsics.areEqual(upiCmIdDetails2.getCmIdType(), Mj.HicDZW.MOBILE.getValue())) {
                                break;
                            }
                        }
                        if (((UpiCmIdDetails) next) != null) {
                            JQAVH jqavh2 = JQAVH.eszJ2B0a;
                            JQAVH.MY3jR mY3jR2 = JQAVH.MY3jR.SEEDED_ON_PAYTM;
                            JQAVH.aXYSYCVY(jqavh2, mY3jR2, str, gU39Hcg.uTIfLNK0(), null, null, null, 56, null);
                            gU39Hcg.oyaOvpOs(false, null, mY3jR2.getValue(), net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS);
                        } else {
                            AAnYcst aAnYcstJAM6dcNA2 = gU39Hcg.jAM6dcNA(upiRespDetails, str);
                            if (aAnYcstJAM6dcNA2 instanceof AAnYcst.MY3jR) {
                                gU39Hcg.dUI84(gU39Hcg.uTIfLNK0(), ((AAnYcst.MY3jR) aAnYcstJAM6dcNA2).eszJ2B0a(), str);
                            } else {
                                if (!(aAnYcstJAM6dcNA2 instanceof AAnYcst.C1886AAnYcst)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                gU39Hcg.oyaOvpOs(false, null, ((AAnYcst.C1886AAnYcst) aAnYcstJAM6dcNA2).eszJ2B0a(), net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS);
                            }
                        }
                    }
                } else {
                    JQAVH jqavh3 = JQAVH.eszJ2B0a;
                    JQAVH.MY3jR mY3jR3 = JQAVH.MY3jR.NON_UPI_USER;
                    JQAVH.aXYSYCVY(jqavh3, mY3jR3, str, gU39Hcg.uTIfLNK0(), null, null, null, 56, null);
                    gU39Hcg.oyaOvpOs(false, null, mY3jR3.getValue(), net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$source, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws JSONException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                try {
                    net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
                    Activity activityUTIfLNK0 = this.this$0.uTIfLNK0();
                    net.one97.paytm.pluginupi.AAnYcst aAnYcstRJCQt16 = GU39Hcg.rJCQt16(this.this$0, this.$source, "upi_mapper", "upi_mapper", null, 8, null);
                    final String str = this.$source;
                    final GU39Hcg gU39Hcg2 = this.this$0;
                    gU39Hcg.sMxPLer(activityUTIfLNK0, aAnYcstRJCQt16, new Function1() { // from class: net.one97.paytm.pluginupi.mapperhome.repository.helper.HicDZW
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return GU39Hcg.N1vNRFSd.AAnYcst.invokeSuspend$lambda$1(str, gU39Hcg2, (GMtmhHQ) obj2);
                        }
                    });
                } catch (Exception e10) {
                    e10.getMessage();
                    this.this$0.oyaOvpOs(false, null, "Exception: " + e10.getMessage(), net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $source;
            int I$0;
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GU39Hcg gU39Hcg, String str, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
                this.$source = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$source, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws JSONException {
                int i10;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    int iPXVfQS = UpiGTMLoader.pv6OM().pXVfQS();
                    if (iPXVfQS > 0) {
                        this.I$0 = iPXVfQS;
                        this.label = 1;
                        if (VX4rr.aXYSYCVY(iPXVfQS, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i10 = iPXVfQS;
                    }
                    return Unit.INSTANCE;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.I$0;
                ResultKt.throwOnFailure(obj);
                IDClkQ0 iDClkQ0 = this.this$0.ivfTYNl;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                if (!this.this$0.osx7Pl0E) {
                    JQAVH jqavh = JQAVH.eszJ2B0a;
                    JQAVH.MY3jR mY3jR = JQAVH.MY3jR.TIMEOUT_BREACHED;
                    JQAVH.aXYSYCVY(jqavh, mY3jR, this.$source, this.this$0.uTIfLNK0(), null, String.valueOf(i10), null, 40, null);
                    this.this$0.oyaOvpOs(false, null, mY3jR.toString(), net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = GU39Hcg.this.new N1vNRFSd(this.$source, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.aXYSYCVY(), null, new MY3jR(GU39Hcg.this, this.$source, null), 2, null);
            Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.aXYSYCVY(), null, new AAnYcst(GU39Hcg.this, this.$source, null), 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.values().length];
            try {
                iArr[net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.ACTIVATE_MAPPER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public GU39Hcg(Activity activity, JSONObject jSONObject, Function1 bridgeResult, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bridgeResult, "bridgeResult");
        this.eszJ2B0a = activity;
        this.aXYSYCVY = jSONObject;
        this.eLbhX59K = bridgeResult;
        this.zDWsfFRp = z10;
    }

    public static final Unit oZ7qYn(GU39Hcg gU39Hcg, String str, String str2, Object obj, boolean z10) throws JSONException {
        if (z10) {
            str = str2;
        }
        gU39Hcg.oyaOvpOs(z10, obj, str, net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void qLLw0g(GU39Hcg gU39Hcg, Context context, String str, String str2, String str3, Function2 function2, Function1 function1, String str4, String str5, String str6, net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd n1vNRFSd, int i10, Object obj) {
        gU39Hcg.zPJpxWz(context, str, str2, str3, function2, function1, (i10 & 64) != 0 ? PostPaymentConstants.MANDATE_SUBTYPE_CREATE : str4, (i10 & 128) != 0 ? Ac.RFQ3AA8.GTM_KEY_MOBILE : str5, (i10 & 256) != 0 ? "" : str6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS : n1vNRFSd);
    }

    public static /* synthetic */ net.one97.paytm.pluginupi.AAnYcst rJCQt16(GU39Hcg gU39Hcg, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        return gU39Hcg.mTWLV(str, str2, str3, str4);
    }

    public static final Unit rjljd6i(GU39Hcg gU39Hcg, String errorMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        gU39Hcg.oyaOvpOs(false, null, errorMessage, net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS);
        return Unit.INSTANCE;
    }

    public final void dUI84(Activity activity, String str, String str2) throws JSONException {
        if (str != null && str.length() != 0) {
            final String str3 = "Mapping done since CMID was empty";
            final String str4 = "Mapped on another psp";
            qLLw0g(this, activity, str, str2, "UpiSDKInteractor", new Function2() { // from class: net.one97.paytm.pluginupi.mapperhome.repository.helper.XbU7b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GU39Hcg.oZ7qYn(this.njNibPNp, str3, str4, obj, ((Boolean) obj2).booleanValue());
                }
            }, new Function1() { // from class: net.one97.paytm.pluginupi.mapperhome.repository.helper.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GU39Hcg.rjljd6i(this.njNibPNp, (String) obj);
                }
            }, null, null, null, null, 960, null);
        } else {
            JQAVH jqavh = JQAVH.eszJ2B0a;
            JQAVH.MY3jR mY3jR = JQAVH.MY3jR.PRIMARY_VPA_EMPTY;
            JQAVH.aXYSYCVY(jqavh, mY3jR, str2, activity, null, null, null, 56, null);
            oyaOvpOs(false, null, mY3jR.getValue(), net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01f8  */
    public final AAnYcst jAM6dcNA(UpiRespDetails upiRespDetails, String source) {
        UpiVpaDetails upiVpaDetails;
        String name;
        UpiMultiPspBankAccount upiMultiPspBankAccount;
        List listEmptyList;
        Collection<UpiBankPspDetail> collectionValues;
        Object next;
        Collection<UpiBankPspDetail> collectionValues2;
        ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts;
        Object next2;
        String pspName;
        Object next3;
        UpiProfileDetail upiProfileDetail;
        ArrayList<UpiVpaDetails> upiVpaDetails2;
        Object next4;
        Intrinsics.checkNotNullParameter(source, "source");
        String vpa = null;
        if (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null || (upiVpaDetails2 = upiProfileDetail.getUpiVpaDetails()) == null) {
            upiVpaDetails = null;
        } else {
            Iterator<T> it2 = upiVpaDetails2.iterator();
            do {
                if (!it2.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it2.next();
            } while (!Intrinsics.areEqual(((UpiVpaDetails) next4).isPrimary(), Boolean.TRUE));
            upiVpaDetails = (UpiVpaDetails) next4;
        }
        if (upiVpaDetails == null) {
            JQAVH jqavh = JQAVH.eszJ2B0a;
            JQAVH.MY3jR mY3jR = JQAVH.MY3jR.PRIMARY_VPA_EMPTY;
            JQAVH.aXYSYCVY(jqavh, mY3jR, source, this.eszJ2B0a, null, null, null, 56, null);
            return new AAnYcst.C1886AAnYcst(mY3jR.getValue());
        }
        upiVpaDetails.getName();
        upiVpaDetails.getPspName();
        String pspName2 = upiVpaDetails.getPspName();
        String pspName3 = upiVpaDetails.getPspName();
        if (pspName3 == null || pspName3.length() == 0) {
            JQAVH jqavh2 = JQAVH.eszJ2B0a;
            JQAVH.MY3jR mY3jR2 = JQAVH.MY3jR.PRIMARY_VPA_EMPTY;
            JQAVH.aXYSYCVY(jqavh2, mY3jR2, source, this.eszJ2B0a, null, null, null, 56, null);
            return new AAnYcst.C1886AAnYcst(mY3jR2.getValue());
        }
        if (Intrinsics.areEqual(pspName2, "paytm")) {
            JQAVH jqavh3 = JQAVH.eszJ2B0a;
            JQAVH.MY3jR mY3jR3 = JQAVH.MY3jR.PAYTM_PRIMARY_PSP;
            JQAVH.aXYSYCVY(jqavh3, mY3jR3, source, this.eszJ2B0a, null, null, null, 56, null);
            return new AAnYcst.C1886AAnYcst(mY3jR3.getValue());
        }
        UpiProfileDetail upiProfileDetail2 = upiRespDetails.getUpiProfileDetail();
        List upiVpaDetails3 = upiProfileDetail2 != null ? upiProfileDetail2.getUpiVpaDetails() : null;
        if (upiVpaDetails3 == null) {
            upiVpaDetails3 = CollectionsKt.emptyList();
        }
        upiVpaDetails3.size();
        List list = upiVpaDetails3;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((UpiVpaDetails) obj).isPrimary(), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        arrayList.size();
        UpiVpaDetails upiVpaDetails4 = (UpiVpaDetails) CollectionsKt.firstOrNull((List) arrayList);
        if (upiVpaDetails4 != null) {
            upiVpaDetails4.getPspName();
        }
        List listEmptyList2 = CollectionsKt.emptyList();
        if (upiVpaDetails4 == null || (pspName = upiVpaDetails4.getPspName()) == null || StringsKt.isBlank(pspName)) {
            name = null;
        } else {
            String pspName4 = upiVpaDetails4.getPspName();
            Intrinsics.checkNotNull(pspName4);
            List listUYRSwDm = uYRSwDm(CollectionsKt.listOf(pspName4));
            Objects.toString(listUYRSwDm);
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it3.next();
                UpiVpaDetails upiVpaDetails5 = (UpiVpaDetails) next3;
                if (Intrinsics.areEqual(upiVpaDetails5.getPspName(), pspName4) && Intrinsics.areEqual(upiVpaDetails5.isPrimary(), Boolean.TRUE)) {
                    break;
                }
            }
            UpiVpaDetails upiVpaDetails6 = (UpiVpaDetails) next3;
            name = upiVpaDetails6 != null ? upiVpaDetails6.getName() : null;
            listEmptyList2 = listUYRSwDm;
        }
        if (upiVpaDetails4 != null && !listEmptyList2.isEmpty() && name != null && !StringsKt.isBlank(name)) {
            return new AAnYcst.MY3jR(name);
        }
        UpiProfileDetail upiProfileDetail3 = upiRespDetails.getUpiProfileDetail();
        if (upiProfileDetail3 == null || (upiMultiPspBankAccounts = upiProfileDetail3.getUpiMultiPspBankAccounts()) == null) {
            upiMultiPspBankAccount = null;
        } else {
            Iterator<T> it4 = upiMultiPspBankAccounts.iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
            } while (!Intrinsics.areEqual(((UpiMultiPspBankAccount) next2).isPrimary(), Boolean.TRUE));
            upiMultiPspBankAccount = (UpiMultiPspBankAccount) next2;
        }
        if (upiMultiPspBankAccount == null) {
            JQAVH jqavh4 = JQAVH.eszJ2B0a;
            JQAVH.MY3jR mY3jR4 = JQAVH.MY3jR.NO_PRIMARY_BANK_EXIST;
            JQAVH.aXYSYCVY(jqavh4, mY3jR4, source, this.eszJ2B0a, null, null, null, 56, null);
            return new AAnYcst.C1886AAnYcst(mY3jR4.getValue());
        }
        Map<String, UpiBankPspDetail> pspWiseLinkedDetails = upiMultiPspBankAccount.getPspWiseLinkedDetails();
        if (pspWiseLinkedDetails == null || (collectionValues2 = pspWiseLinkedDetails.values()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it5 = collectionValues2.iterator();
            while (it5.hasNext()) {
                String pspName5 = ((UpiBankPspDetail) it5.next()).getPspName();
                if (pspName5 != null) {
                    arrayList2.add(pspName5);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!Intrinsics.areEqual(lowerCase, "paytm")) {
                    arrayList3.add(obj2);
                }
            }
            listEmptyList = CollectionsKt.distinct(arrayList3);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        }
        Objects.toString(listEmptyList);
        List listUYRSwDm2 = uYRSwDm(listEmptyList);
        Objects.toString(listUYRSwDm2);
        String str = (String) CollectionsKt.firstOrNull(listUYRSwDm2);
        if (str == null) {
            JQAVH jqavh5 = JQAVH.eszJ2B0a;
            JQAVH.MY3jR mY3jR5 = JQAVH.MY3jR.NO_PSP_DEB;
            JQAVH.aXYSYCVY(jqavh5, mY3jR5, source, this.eszJ2B0a, null, null, null, 56, null);
            return new AAnYcst.C1886AAnYcst(mY3jR5.getValue());
        }
        Map<String, UpiBankPspDetail> pspWiseLinkedDetails2 = upiMultiPspBankAccount.getPspWiseLinkedDetails();
        if (pspWiseLinkedDetails2 != null && (collectionValues = pspWiseLinkedDetails2.values()) != null) {
            Iterator<T> it6 = collectionValues.iterator();
            do {
                if (!it6.hasNext()) {
                    next = null;
                    break;
                }
                next = it6.next();
            } while (!Intrinsics.areEqual(((UpiBankPspDetail) next).getPspName(), str));
            UpiBankPspDetail upiBankPspDetail = (UpiBankPspDetail) next;
            if (upiBankPspDetail != null) {
                vpa = upiBankPspDetail.getVpa();
            }
        }
        if (vpa != null && vpa.length() != 0) {
            return new AAnYcst.MY3jR(vpa);
        }
        JQAVH jqavh6 = JQAVH.eszJ2B0a;
        JQAVH.MY3jR mY3jR6 = JQAVH.MY3jR.VPA_CORRESPONDING_TO_PSP_NOT_FOUND;
        JQAVH.aXYSYCVY(jqavh6, mY3jR6, source, this.eszJ2B0a, null, null, null, 56, null);
        return new AAnYcst.C1886AAnYcst(mY3jR6.getValue());
    }

    public final net.one97.paytm.pluginupi.AAnYcst mTWLV(String str, String str2, String str3, String str4) {
        return new net.one97.paytm.pluginupi.AAnYcst(str3, str2, "TPAP_UPI", str, Boolean.FALSE, str4);
    }

    public final void oyaOvpOs(boolean z10, Object obj, String str, net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd n1vNRFSd) throws JSONException {
        int i10 = RFQ3AA8.eszJ2B0a[n1vNRFSd.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                n1vNRFSd.toString();
            } else if (this.dUI84) {
                return;
            } else {
                this.dUI84 = true;
            }
        } else if (this.osx7Pl0E) {
            return;
        } else {
            this.osx7Pl0E = true;
        }
        n1vNRFSd.toString();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, str);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("isSuccess", z10);
            if (obj != null) {
                JsonObject asJsonObject = new Gson().toJsonTree(obj).getAsJsonObject();
                asJsonObject.remove("networkResponse");
                jSONObject2.put("response", asJsonObject);
            }
            jSONObject2.put("meta", jSONObject);
            jSONObject2.toString();
            this.eLbhX59K.invoke(jSONObject2);
        } catch (JSONException e10) {
            e10.getMessage();
        }
    }

    public final Map q1ORKN(List list) {
        Objects.toString(list);
        Map mapOZ7qYn = Zj.LNd998w.eszJ2B0a.oZ7qYn(list, "createCMIDForMapper", "UpiSDKInteractor");
        Objects.toString(mapOZ7qYn);
        return mapOZ7qYn;
    }

    public final boolean rtsRj() {
        return this.zDWsfFRp;
    }

    public final Activity uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public final List uYRSwDm(List list) {
        Objects.toString(list);
        Map mapQ1ORKN = q1ORKN(list);
        if (mapQ1ORKN == null) {
            mapQ1ORKN = MapsKt.emptyMap();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(mapQ1ORKN.get((String) obj), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void yxejkub() {
        String strOptString;
        JSONObject jSONObject = this.aXYSYCVY;
        String strOptString2 = jSONObject != null ? jSONObject.optString("source") : null;
        if (this.aXYSYCVY == null || strOptString2 == null || strOptString2.length() == 0) {
            JQAVH jqavh = JQAVH.eszJ2B0a;
            JQAVH.MY3jR mY3jR = JQAVH.MY3jR.PARAMETERS_MISSING;
            JQAVH.aXYSYCVY(jqavh, mY3jR, "", this.eszJ2B0a, null, "", null, 40, null);
            oyaOvpOs(false, null, mY3jR.getValue(), net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd.GET_MAPPER_PORT_DETAILS);
            return;
        }
        JSONObject jSONObject2 = this.aXYSYCVY;
        if (jSONObject2 == null || (strOptString = jSONObject2.optString("source")) == null) {
            strOptString = "NA";
        }
        this.ivfTYNl = Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new N1vNRFSd(strOptString, null), 3, null);
    }

    public final void zPJpxWz(Context context, String vpa, String source, String screenName, Function2 onSuccess, Function1 onError, String operationType, String cmIdType, String prevVpa, net.one97.paytm.pluginupi.mapperhome.repository.helper.N1vNRFSd caller) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(cmIdType, "cmIdType");
        Intrinsics.checkNotNullParameter(prevVpa, "prevVpa");
        Intrinsics.checkNotNullParameter(caller, "caller");
        Objects.toString(caller);
        JQAVH.aXYSYCVY(JQAVH.eszJ2B0a, JQAVH.MY3jR.CREATE_CMID_CALLED, source, this.eszJ2B0a, null, null, null, 56, null);
        p173fk.MY3jR mY3jROsx7Pl0E = Vj.MY3jR.osx7Pl0E(context);
        if (mY3jROsx7Pl0E != null) {
            mY3jROsx7Pl0E.eLbhX59K(vpa, source, screenName, new LNd998w(operationType, source, this, onSuccess, onError), operationType);
        }
    }
}
