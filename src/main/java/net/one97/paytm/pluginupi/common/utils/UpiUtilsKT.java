package net.one97.paytm.pluginupi.common.utils;

import Ij.UpiMultiPspAvailabilityModel;
import Jq.nWf.npHpAFFKC;
import Mj.UpiBankPspDetail;
import Mj.UpiCmIdDetails;
import Mj.UpiLrnDetails;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiPspBindingDetails;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import Mj.UpiVpaDetails;
import Nj.UpiBankAccount;
import Nj.UpiRefreshAccountRespDetails;
import Nj.UpiRefreshAccountResponse;
import X7.bmQ.LXsi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.PPSLiteProcessingAnimModel;
import net.one97.paytm.pluginupi.common.model.transaction.DestinationPayment;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.Limits;
import net.one97.paytm.pluginupi.common.model.transaction.PCError;
import net.one97.paytm.pluginupi.common.model.transaction.PaymentCombinationAPIResponse;
import net.one97.paytm.pluginupi.common.model.transaction.ReceiverInfo;
import net.one97.paytm.pluginupi.common.model.transaction.SenderInfo;
import net.one97.paytm.pluginupi.common.model.transaction.SourcePayment;
import net.one97.paytm.pluginupi.common.model.transaction.TransactionMatrixNode;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginInternationalTxnReqDetails;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginInvoiceDetails;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class UpiUtilsKT {
    public static final UpiUtilsKT eszJ2B0a = new UpiUtilsKT();
    public static final kotlinx.coroutines.QChIE25g aXYSYCVY = new GU39Hcg(kotlinx.coroutines.QChIE25g.mK94T);
    public static final Regex eLbhX59K = new Regex("(?<![A-Za-z])IIN=", RegexOption.IGNORE_CASE);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public AAnYcst(String sender, String receiver) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            Intrinsics.checkNotNullParameter(receiver, "receiver");
            this.eszJ2B0a = sender;
            this.aXYSYCVY = receiver;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "EventFluxSFID(sender=" + this.eszJ2B0a + ", receiver=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class GU39Hcg extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public GU39Hcg(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getMessage();
            ZKBAd.zDWsfFRp(th2);
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            Context contextEszJ2B0a = mY3jR.eszJ2B0a();
            if (contextEszJ2B0a != null) {
                mY3jR.eLbhX59K().rtsRj(contextEszJ2B0a, "", "UpiUtilsKT", "coroutineExceptionCrash", "Coroutine exception: " + th2.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.H8UuVVi $availabilityDeferred;
        final /* synthetic */ Context $context;
        final /* synthetic */ long $delayInMillis;
        final /* synthetic */ String $flowName;
        final /* synthetic */ boolean $isAfterInvalidate;
        final /* synthetic */ kotlinx.coroutines.H8UuVVi $profileDeferred;
        final /* synthetic */ net.one97.paytm.pluginupi.common.repository.N1vNRFSd $providePluginCommonRepository;
        final /* synthetic */ String $screenName;
        Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Context aXYSYCVY;
            public final /* synthetic */ String eLbhX59K;
            public final /* synthetic */ boolean eszJ2B0a;
            public final /* synthetic */ kotlinx.coroutines.H8UuVVi ivfTYNl;
            public final /* synthetic */ String zDWsfFRp;

            public AAnYcst(boolean z10, Context context, String str, String str2, kotlinx.coroutines.H8UuVVi h8UuVVi) {
                this.eszJ2B0a = z10;
                this.aXYSYCVY = context;
                this.eLbhX59K = str;
                this.zDWsfFRp = str2;
                this.ivfTYNl = h8UuVVi;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                    UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                    Context context = this.aXYSYCVY;
                    String strFxjjp3L = UpiGTMLoader.pv6OM().fxjjp3L();
                    Intrinsics.checkNotNullExpressionValue(strFxjjp3L, "getProfileUrl(...)");
                    upiUtilsKT.pfHToxF(context, strFxjjp3L, "Success", this.eLbhX59K, this.zDWsfFRp);
                    this.ivfTYNl.uYRSwDm(Result.m428boximpl(Result.m429constructorimpl(sFMiYa)));
                    return;
                }
                UpiUtilsKT upiUtilsKT2 = UpiUtilsKT.eszJ2B0a;
                Context context2 = this.aXYSYCVY;
                String strFxjjp3L2 = UpiGTMLoader.pv6OM().fxjjp3L();
                Intrinsics.checkNotNullExpressionValue(strFxjjp3L2, "getProfileUrl(...)");
                upiUtilsKT2.pfHToxF(context2, strFxjjp3L2, "Failure", this.eLbhX59K, this.zDWsfFRp);
                this.ivfTYNl.uYRSwDm(Result.m428boximpl(Result.m429constructorimpl(null)));
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                Context context = this.aXYSYCVY;
                String strFxjjp3L = UpiGTMLoader.pv6OM().fxjjp3L();
                Intrinsics.checkNotNullExpressionValue(strFxjjp3L, "getProfileUrl(...)");
                upiUtilsKT.pfHToxF(context, strFxjjp3L, "Failure", this.eLbhX59K, this.zDWsfFRp);
                this.ivfTYNl.uYRSwDm(Result.m428boximpl(Result.m429constructorimpl(null)));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Context aXYSYCVY;
            public final /* synthetic */ String eLbhX59K;
            public final /* synthetic */ boolean eszJ2B0a;
            public final /* synthetic */ Ref.ObjectRef ivfTYNl;
            public final /* synthetic */ kotlinx.coroutines.H8UuVVi osx7Pl0E;
            public final /* synthetic */ String zDWsfFRp;

            public MY3jR(boolean z10, Context context, String str, String str2, Ref.ObjectRef objectRef, kotlinx.coroutines.H8UuVVi h8UuVVi) {
                this.eszJ2B0a = z10;
                this.aXYSYCVY = context;
                this.eLbhX59K = str;
                this.zDWsfFRp = str2;
                this.ivfTYNl = objectRef;
                this.osx7Pl0E = h8UuVVi;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [T, ak.MY3jR] */
            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiMultiPspAvailabilityModel aAnYcst = (UpiMultiPspAvailabilityModel) sFMiYa;
                if (aAnYcst == null) {
                    UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                    Context context = this.aXYSYCVY;
                    String strEImdmIyv = UpiGTMLoader.pv6OM().eImdmIyv();
                    Intrinsics.checkNotNullExpressionValue(strEImdmIyv, "getAvailabilityUrl(...)");
                    upiUtilsKT.pfHToxF(context, strEImdmIyv, "Failure", this.eLbhX59K, this.zDWsfFRp);
                    this.osx7Pl0E.uYRSwDm(Result.m428boximpl(Result.m429constructorimpl(null)));
                    return;
                }
                if (!StringsKt.equals("success", aAnYcst.getStatus(), true)) {
                    UpiUtilsKT upiUtilsKT2 = UpiUtilsKT.eszJ2B0a;
                    Context context2 = this.aXYSYCVY;
                    String strEImdmIyv2 = UpiGTMLoader.pv6OM().eImdmIyv();
                    Intrinsics.checkNotNullExpressionValue(strEImdmIyv2, "getAvailabilityUrl(...)");
                    upiUtilsKT2.pfHToxF(context2, strEImdmIyv2, "Failure", this.eLbhX59K, this.zDWsfFRp);
                    this.osx7Pl0E.uYRSwDm(Result.m428boximpl(Result.m429constructorimpl(null)));
                    return;
                }
                UpiUtilsKT upiUtilsKT3 = UpiUtilsKT.eszJ2B0a;
                Context context3 = this.aXYSYCVY;
                String strEImdmIyv3 = UpiGTMLoader.pv6OM().eImdmIyv();
                Intrinsics.checkNotNullExpressionValue(strEImdmIyv3, "getAvailabilityUrl(...)");
                upiUtilsKT3.pfHToxF(context3, strEImdmIyv3, "Success", this.eLbhX59K, this.zDWsfFRp);
                this.ivfTYNl.element = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().uYRSwDm(this.aXYSYCVY);
                this.osx7Pl0E.uYRSwDm(Result.m428boximpl(Result.m429constructorimpl(sFMiYa)));
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                Context context = this.aXYSYCVY;
                String strEImdmIyv = UpiGTMLoader.pv6OM().eImdmIyv();
                Intrinsics.checkNotNullExpressionValue(strEImdmIyv, "getAvailabilityUrl(...)");
                upiUtilsKT.pfHToxF(context, strEImdmIyv, "Failure", this.eLbhX59K, this.zDWsfFRp);
                this.osx7Pl0E.uYRSwDm(Result.m428boximpl(Result.m429constructorimpl(null)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(boolean z10, long j10, Context context, String str, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, kotlinx.coroutines.H8UuVVi h8UuVVi, kotlinx.coroutines.H8UuVVi h8UuVVi2, String str2, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$isAfterInvalidate = z10;
            this.$delayInMillis = j10;
            this.$context = context;
            this.$screenName = str;
            this.$providePluginCommonRepository = n1vNRFSd;
            this.$availabilityDeferred = h8UuVVi;
            this.$profileDeferred = h8UuVVi2;
            this.$flowName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$isAfterInvalidate, this.$delayInMillis, this.$context, this.$screenName, this.$providePluginCommonRepository, this.$availabilityDeferred, this.$profileDeferred, this.$flowName, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00d3  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Object objRjljd6i;
            Object objRjljd6i2;
            Ref.ObjectRef objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j10 = this.$delayInMillis;
                    this.label = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 == 2) {
                        Ref.ObjectRef objectRef3 = (Ref.ObjectRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objectRef = objectRef3;
                        objRjljd6i = obj;
                        ((Result) objRjljd6i).getValue();
                        kotlinx.coroutines.H8UuVVi h8UuVVi = this.$profileDeferred;
                        this.L$0 = objectRef;
                        this.label = 3;
                        objRjljd6i2 = h8UuVVi.rjljd6i(this);
                        if (objRjljd6i2 != coroutine_suspended) {
                            objectRef2 = objectRef;
                        }
                        return coroutine_suspended;
                    }
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objRjljd6i2 = obj;
                }
                UpiUtilsKT.cSo0B(UpiUtilsKT.eszJ2B0a, this.$context, (p023ak.MY3jR) objectRef2.element, ((Result) objRjljd6i2).getValue(), this.$isAfterInvalidate, false, this.$providePluginCommonRepository, this.$screenName, this.$flowName, this.$delayInMillis, 16, null);
                return Unit.INSTANCE;
                p688wj.O5Z56VT6.zDWsfFRp(p688wj.O5Z56VT6.eszJ2B0a, this.$context, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, this.$screenName, p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("ProfileInvalidation", "Calling Availability & profile API after delayInMillis:" + this.$delayInMillis), null, 64, null);
                Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                objectRef = objectRef4;
                this.$providePluginCommonRepository.uTIfLNK0(new MY3jR(this.$isAfterInvalidate, this.$context, this.$screenName, this.$flowName, objectRef4, this.$availabilityDeferred), "", this.$screenName);
                this.$providePluginCommonRepository.oZ7qYn(new AAnYcst(this.$isAfterInvalidate, this.$context, this.$screenName, this.$flowName, this.$profileDeferred), "", this.$screenName);
                kotlinx.coroutines.H8UuVVi h8UuVVi2 = this.$availabilityDeferred;
                this.L$0 = objectRef;
                this.label = 2;
                objRjljd6i = h8UuVVi2.rjljd6i(this);
                if (objRjljd6i != coroutine_suspended) {
                    ((Result) objRjljd6i).getValue();
                    kotlinx.coroutines.H8UuVVi h8UuVVi3 = this.$profileDeferred;
                    this.L$0 = objectRef;
                    this.label = 3;
                    objRjljd6i2 = h8UuVVi3.rjljd6i(this);
                    if (objRjljd6i2 != coroutine_suspended) {
                        objectRef2 = objectRef;
                        UpiUtilsKT.cSo0B(UpiUtilsKT.eszJ2B0a, this.$context, (p023ak.MY3jR) objectRef2.element, ((Result) objRjljd6i2).getValue(), this.$isAfterInvalidate, false, this.$providePluginCommonRepository, this.$screenName, this.$flowName, this.$delayInMillis, 16, null);
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            } catch (Exception e10) {
                e10.getMessage();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();
        public static final Map aXYSYCVY = MapsKt.mapOf(TuplesKt.to("8_11", new AAnYcst("1000", "1343183")), TuplesKt.to("11_11", new AAnYcst("1001", "1343184")), TuplesKt.to("3_11", new AAnYcst("1002", "1343186")), TuplesKt.to("36_11", new AAnYcst("1003", "1343801")), TuplesKt.to("8_12", new AAnYcst("2000", "2010")), TuplesKt.to("8_13", new AAnYcst(p497q7.SFMiYa.DEFAULT_COMMON_REGEX_REQUEST_TIMEOUT, "3010")), TuplesKt.to("11_13", new AAnYcst("3001", "3011")), TuplesKt.to("3_13", new AAnYcst("3002", "3012")), TuplesKt.to("36_13", new AAnYcst("3003", "3013")), TuplesKt.to("10_14", new AAnYcst("4000", "4010")));

        public final Map eszJ2B0a() {
            return aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class N1vNRFSd implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ Function2 eszJ2B0a;

        public N1vNRFSd(Function2 function2) {
            this.eszJ2B0a = function2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (sFMiYa == null || !(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                this.eszJ2B0a.invoke(null, null);
            } else {
                this.eszJ2B0a.invoke(sFMiYa, null);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.invoke(null, n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class RFQ3AA8 {
        public String eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends RFQ3AA8 {
            public String aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(String chatValue) {
                super(chatValue, null);
                Intrinsics.checkNotNullParameter(chatValue, "chatValue");
                this.aXYSYCVY = chatValue;
            }

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public /* synthetic */ AAnYcst(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? "chat" : str);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends RFQ3AA8 {
            public String aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(String otherValue) {
                super(otherValue, null);
                Intrinsics.checkNotNullParameter(otherValue, "otherValue");
                this.aXYSYCVY = otherValue;
            }

            public /* synthetic */ LNd998w(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? "OTHERS" : str);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RFQ3AA8 {
            public String aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String bankValue) {
                super(bankValue, null);
                Intrinsics.checkNotNullParameter(bankValue, "bankValue");
                this.aXYSYCVY = bankValue;
            }

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public /* synthetic */ MY3jR(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? "bank" : str);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends RFQ3AA8 {
            public String aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1vNRFSd(String passValue) {
                super(passValue, null);
                Intrinsics.checkNotNullParameter(passValue, "passValue");
                this.aXYSYCVY = passValue;
            }

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public /* synthetic */ N1vNRFSd(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? "passbook" : str);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.utils.UpiUtilsKT$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1879RFQ3AA8 extends RFQ3AA8 {
            public String aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1879RFQ3AA8(String internalValue) {
                super(internalValue, null);
                Intrinsics.checkNotNullParameter(internalValue, "internalValue");
                this.aXYSYCVY = internalValue;
            }

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public /* synthetic */ C1879RFQ3AA8(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? LXsi.WdBDevCOlohUnBC : str);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends RFQ3AA8 {
            public String aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XbU7b(String str) {
                super(str, null);
                Intrinsics.checkNotNullParameter(str, npHpAFFKC.aTOvbm);
                this.aXYSYCVY = str;
            }

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public /* synthetic */ XbU7b(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? p497q7.SFMiYa.URL_TYPE_SCAN : str);
            }
        }

        public /* synthetic */ RFQ3AA8(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public RFQ3AA8(String str) {
            this.eszJ2B0a = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fileURL;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, Context context, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$fileURL = str;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$fileURL, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$fileURL;
            if (str == null) {
                str = "https://pwebassets.paytm.com/ocl-upi/upi/files/payment_success.wav";
            }
            net.one97.paytm.pluginupi.common.utils.filedownload.JQAVH jqavh = net.one97.paytm.pluginupi.common.utils.filedownload.JQAVH.eszJ2B0a;
            Context applicationContext = this.$context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (jqavh.eLbhX59K(applicationContext, str)) {
                UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                Context applicationContext2 = this.$context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                upiUtilsKT.pv6OM(jqavh.osx7Pl0E(applicationContext2, str));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class XbU7b implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function2 eszJ2B0a;

        public XbU7b(Function2 function2) {
            this.eszJ2B0a = function2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (sFMiYa == null || !(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                this.eszJ2B0a.invoke(null, null);
            } else {
                this.eszJ2B0a.invoke(sFMiYa, null);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.invoke(null, n1vNRFSd);
        }
    }

    public static final UpiSinglePspBankAccount cNOKsX(UpiSinglePspBankAccount upiSinglePspBankAccount, UpiRefreshAccountResponse refreshAccountResponse) {
        Intrinsics.checkNotNullParameter(refreshAccountResponse, "refreshAccountResponse");
        UpiRefreshAccountRespDetails respDetails = refreshAccountResponse.getRespDetails();
        UpiBankAccount upiBankAccount = respDetails != null ? respDetails.getUpiBankAccount() : null;
        UpiSinglePspBankAccount upiSinglePspBankAccount2 = upiSinglePspBankAccount == null ? new UpiSinglePspBankAccount(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, 536870911, null) : upiSinglePspBankAccount;
        upiSinglePspBankAccount2.setBank(upiBankAccount != null ? upiBankAccount.getBank() : null);
        upiSinglePspBankAccount2.setIfsc(upiBankAccount != null ? upiBankAccount.getIfsc() : null);
        upiSinglePspBankAccount2.setMaskedAccountNumber(upiBankAccount != null ? upiBankAccount.getMaskedAccountNumber() : null);
        upiSinglePspBankAccount2.setAccountType(upiBankAccount != null ? upiBankAccount.getAccountType() : null);
        upiSinglePspBankAccount2.setDerivedAccRefId(upiBankAccount != null ? upiBankAccount.getAccRefId() : null);
        upiSinglePspBankAccount2.setName(upiBankAccount != null ? upiBankAccount.getName() : null);
        upiSinglePspBankAccount2.setTxnAllowed(upiBankAccount != null ? upiBankAccount.getTxnAllowed() : null);
        upiSinglePspBankAccount2.setLogoUrl(upiBankAccount != null ? upiBankAccount.getLogoUrl() : null);
        UpiRefreshAccountRespDetails respDetails2 = refreshAccountResponse.getRespDetails();
        upiSinglePspBankAccount2.setAeba(respDetails2 != null ? respDetails2.getAeba() : null);
        UpiRefreshAccountRespDetails respDetails3 = refreshAccountResponse.getRespDetails();
        upiSinglePspBankAccount2.setSupportedRegMobFormats(respDetails3 != null ? respDetails3.getSupportedRegMobFormats() : null);
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount2.getPspLinkedAccount();
        if (pspLinkedAccount != null) {
            pspLinkedAccount.setMpinSet(upiBankAccount != null ? upiBankAccount.getMpinSet() : null);
        }
        UpiBankPspDetail pspLinkedAccount2 = upiSinglePspBankAccount2.getPspLinkedAccount();
        if (pspLinkedAccount2 != null) {
            pspLinkedAccount2.setAOTPSupportedOnBank(upiBankAccount != null ? upiBankAccount.isAOTPSupportedOnBank() : null);
        }
        UpiBankPspDetail pspLinkedAccount3 = upiSinglePspBankAccount2.getPspLinkedAccount();
        if (pspLinkedAccount3 != null) {
            pspLinkedAccount3.setAsbaEnabled(upiBankAccount != null ? upiBankAccount.isAsbaEnabled() : null);
        }
        UpiBankPspDetail pspLinkedAccount4 = upiSinglePspBankAccount2.getPspLinkedAccount();
        if (pspLinkedAccount4 != null) {
            pspLinkedAccount4.setBankAccountFeatureList(upiBankAccount != null ? upiBankAccount.getBankAccountFeatureList() : null);
        }
        UpiBankPspDetail pspLinkedAccount5 = upiSinglePspBankAccount2.getPspLinkedAccount();
        if (pspLinkedAccount5 != null) {
            pspLinkedAccount5.setUpiCredsAllowed(upiBankAccount != null ? upiBankAccount.getCredsAllowed() : null);
        }
        return upiSinglePspBankAccount2;
    }

    public static /* synthetic */ void cSo0B(UpiUtilsKT upiUtilsKT, Context context, p023ak.MY3jR mY3jR, Object obj, boolean z10, boolean z11, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, String str, String str2, long j10, int i10, Object obj2) {
        upiUtilsKT.o2Yc6s8(context, mY3jR, obj, z10, (i10 & 16) != 0 ? true : z11, n1vNRFSd, str, str2, j10);
    }

    public static /* synthetic */ MPCChatSourceTracker d3penA(UpiUtilsKT upiUtilsKT, String str, CJRCommonNetworkCall.VerticalId verticalId, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            verticalId = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER;
        }
        if ((i10 & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return upiUtilsKT.ceTXybVl(str, verticalId, map);
    }

    public static final boolean dUI84(String input, String ending) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(ending, "ending");
        return StringsKt.endsWith(input, ending, true);
    }

    public static final String fk0tr(long j10) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(j10));
        } catch (Exception e10) {
            return e10.toString();
        }
    }

    public static final void ivfTYNl(Context context, String screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            zDWsfFRp(activity, screenType);
        }
    }

    public static final String mTWLV(long j10) {
        SimpleDateFormat simpleDateFormat;
        SimpleDateFormat simpleDateFormat2;
        try {
            String strUYRSwDm = UpiGTMLoader.pv6OM().uYRSwDm();
            UpiUtilsKT upiUtilsKT = eszJ2B0a;
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            if (upiUtilsKT.yRhi0ouT(ENGLISH)) {
                simpleDateFormat = new SimpleDateFormat(strUYRSwDm, ENGLISH);
                simpleDateFormat2 = new SimpleDateFormat("HH:mm:ss+05:30", ENGLISH);
            } else {
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                if (!upiUtilsKT.yRhi0ouT(US)) {
                    return "";
                }
                simpleDateFormat = new SimpleDateFormat(strUYRSwDm, US);
                simpleDateFormat2 = new SimpleDateFormat("HH:mm:ss+05:30", US);
            }
            Date date = new Date(j10);
            return simpleDateFormat.format(date) + "T" + simpleDateFormat2.format(date);
        } catch (Exception e10) {
            return e10.toString();
        }
    }

    public static final void nZaGFW(MediaPlayer mp2) {
        Intrinsics.checkNotNullParameter(mp2, "mp");
        mp2.start();
    }

    public static final String rD35B(JSONObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return eszJ2B0a.oZuW0(root);
    }

    public static final void rE2D9ww(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.reset();
            mediaPlayer.release();
        }
    }

    public static final UpiSinglePspBankAccount rjljd6i(String accRefId, UpiMultiPspBankAccount multiPspInstrument) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(multiPspInstrument, "multiPspInstrument");
        UpiSinglePspBankAccount upiSinglePspBankAccount = new UpiSinglePspBankAccount(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, 536870911, null);
        upiSinglePspBankAccount.setBank(multiPspInstrument.getBank());
        upiSinglePspBankAccount.setIfsc(multiPspInstrument.getIfsc());
        upiSinglePspBankAccount.setMaskedAccountNumber(multiPspInstrument.getMaskedAccountNumber());
        upiSinglePspBankAccount.setDisplayAccountNumber(multiPspInstrument.getDisplayAccountNumber());
        upiSinglePspBankAccount.setAccountType(multiPspInstrument.getAccountType());
        upiSinglePspBankAccount.setPrimary(multiPspInstrument.isPrimary());
        upiSinglePspBankAccount.setDerivedAccRefId(accRefId);
        upiSinglePspBankAccount.setPspToLink(multiPspInstrument.getPspToLink());
        upiSinglePspBankAccount.setName(multiPspInstrument.getName());
        upiSinglePspBankAccount.setTxnAllowed(multiPspInstrument.getTxnAllowed());
        upiSinglePspBankAccount.setAccPvdIfsc(multiPspInstrument.getAccPvdIfsc());
        upiSinglePspBankAccount.setPgBankCode(multiPspInstrument.getPgBankCode());
        upiSinglePspBankAccount.setBranchAddress(multiPspInstrument.getBranchAddress());
        upiSinglePspBankAccount.setWarningMessage(multiPspInstrument.getWarningMessage());
        upiSinglePspBankAccount.setLogoUrl(multiPspInstrument.getLogoUrl());
        upiSinglePspBankAccount.setUpiBankMetaData(multiPspInstrument.getUpiBankMetaData());
        upiSinglePspBankAccount.setAeba(multiPspInstrument.getAeba());
        upiSinglePspBankAccount.setSupportedRegMobFormats(multiPspInstrument.getSupportedRegMobFormats());
        upiSinglePspBankAccount.setCardType(multiPspInstrument.getCardType());
        upiSinglePspBankAccount.setCreditAccountReferenceNumber(multiPspInstrument.getCreditAccountReferenceNumber());
        Map<String, UpiBankPspDetail> pspWiseLinkedDetails = multiPspInstrument.getPspWiseLinkedDetails();
        upiSinglePspBankAccount.setPspLinkedAccount(pspWiseLinkedDetails != null ? pspWiseLinkedDetails.get(accRefId) : null);
        upiSinglePspBankAccount.setPostpaidUser(multiPspInstrument.isPostpaidUser());
        upiSinglePspBankAccount.setBin(multiPspInstrument.getBin());
        return upiSinglePspBankAccount;
    }

    public static final String wtGiK9b(HashMap paramsMap, HashMap map, UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails, UpiPluginInvoiceDetails upiPluginInvoiceDetails) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        return rD35B(eszJ2B0a.nyeBEo(paramsMap, map, upiPluginInternationalTxnReqDetails, upiPluginInvoiceDetails));
    }

    public static final void zDWsfFRp(Activity activity, String screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        if (activity != null) {
            try {
                p497q7.Lx1jI.pYrsb(activity, eszJ2B0a.supclA(screenType));
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
    }

    public final Unit aB0u11(Object[] variables, Function1 block) {
        Intrinsics.checkNotNullParameter(variables, "variables");
        Intrinsics.checkNotNullParameter(block, "block");
        for (Object obj : variables) {
            if (obj == null) {
                return null;
            }
        }
        block.invoke(ArraysKt.filterNotNull(variables));
        return Unit.INSTANCE;
    }

    public final int aNB31q(UpiProfileDetail gyx10a) {
        List<UpiMultiPspBankAccount> accountListExceptCCAndCL;
        if (gyx10a == null || (accountListExceptCCAndCL = gyx10a.getAccountListExceptCCAndCL()) == null) {
            return 0;
        }
        return accountListExceptCCAndCL.size();
    }

    public final boolean ajI4U(Context context) {
        return Vj.MY3jR.zDWsfFRp(context, null).oFBLnx7();
    }

    public final String akPTh9t(String str) {
        String strReplace = str != null ? new Regex("[^0-9]").replace(str, "") : null;
        if ((strReplace != null ? strReplace.length() : 0) <= 10) {
            return strReplace;
        }
        Intrinsics.checkNotNull(strReplace);
        return StringsKt.takeLast(strReplace, 10);
    }

    public final int asrpyB(String str) {
        String upperCase;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        return (Intrinsics.areEqual(upperCase, "ACTIVE") || Intrinsics.areEqual(upperCase, "EXPIRED_PENDING")) ? 1 : 0;
    }

    public final boolean ax4dV(Context context, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        if (UpiGTMLoader.pv6OM().ax4dV()) {
            if (source.length() > 0) {
                String strPGHyP = UpiGTMLoader.pv6OM().pGHyP();
                Intrinsics.checkNotNullExpressionValue(strPGHyP, "getGtmKeyOfNativeSourceArray(...)");
                if (StringsKt.contains$default((CharSequence) strPGHyP, (CharSequence) source, false, 2, (Object) null)) {
                    return false;
                }
            }
            if (ECK8f.eszJ2B0a.zDWsfFRp(context, "BANK_LINKING_ON_H5_V2")) {
                return true;
            }
        }
        return false;
    }

    public final String bJd1xA(JSONArray jSONArray) throws JSONException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            UpiUtilsKT upiUtilsKT = eszJ2B0a;
            Object obj = jSONArray.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            sb2.append(upiUtilsKT.pwNLHN6(null, obj));
        }
        sb2.append(']');
        return sb2.toString();
    }

    public final String baBvqf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strWsnPLH = p497q7.Lx1jI.wsnPLH(context);
        if (TextUtils.isEmpty(strWsnPLH)) {
            return "91";
        }
        Intrinsics.checkNotNull(strWsnPLH);
        return strWsnPLH;
    }

    public final String bsO5Vo(p023ak.MY3jR mY3jR, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd) {
        List listDUI84;
        int size = ((mY3jR == null || (listDUI84 = mY3jR.dUI84()) == null) ? 0 : listDUI84.size()) - n1vNRFSd.myMyVU();
        return size == 0 ? "no_change" : String.valueOf(Math.abs(size));
    }

    public final void bzHsCEa(Context context, boolean z10, Function2 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!z10) {
            Vj.MY3jR.zDWsfFRp(context, null).oZ7qYn(new XbU7b(callback), "ProfileApiCall", "UpiUtilsKt");
            return;
        }
        net.one97.paytm.pluginupi.common.repository.local.XbU7b xbU7bDUI84 = net.one97.paytm.pluginupi.common.repository.local.XbU7b.dUI84(context);
        if (xbU7bDUI84 != null) {
            xbU7bDUI84.rjljd6i(new N1vNRFSd(callback));
        }
    }

    public final MPCChatSourceTracker ceTXybVl(String str, CJRCommonNetworkCall.VerticalId verticalId, Map map) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(map, "map");
        return new MPCChatSourceTracker(str, verticalId, map, null, 8, null);
    }

    public final boolean cn2fu(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        double dOyaOvpOs = oyaOvpOs(uri.getQueryParameter("am"));
        double dOyaOvpOs2 = oyaOvpOs(uri.getQueryParameter("mam"));
        if (dOyaOvpOs < 0.0d || dOyaOvpOs2 < 0.0d) {
            throw new NumberFormatException();
        }
        if (dOyaOvpOs2 == 0.0d && dOyaOvpOs == 0.0d) {
            return true;
        }
        if (dOyaOvpOs >= dOyaOvpOs2 || dOyaOvpOs == 0.0d) {
            return (dOyaOvpOs > dOyaOvpOs2 && dOyaOvpOs2 != 0.0d) || dOyaOvpOs < dOyaOvpOs2;
        }
        throw new NumberFormatException();
    }

    public final net.one97.paytm.pluginupi.common.model.ItX6BnZf dhljW(UpiSinglePspBankAccount upiSinglePspBankAccount, String primaryVpa) {
        Intrinsics.checkNotNullParameter(primaryVpa, "primaryVpa");
        ArrayList arrayList = new ArrayList();
        if (upiSinglePspBankAccount != null) {
            arrayList.add(upiSinglePspBankAccount);
        }
        return new net.one97.paytm.pluginupi.common.model.ItX6BnZf.MY3jR(null, primaryVpa).dUI84(arrayList).eszJ2B0a();
    }

    public final boolean e13FQ6(Uri uri) {
        String query;
        return uri != null && (query = uri.getQuery()) != null && eLbhX59K.containsMatchIn(query) && StringsKt.contains((CharSequence) query, (CharSequence) "ctxtCode", true);
    }

    public final int eImdmIyv(UpiProfileDetail gyx10a) {
        ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts;
        Collection<UpiBankPspDetail> collectionValues;
        if (gyx10a == null || (upiMultiPspBankAccounts = gyx10a.getUpiMultiPspBankAccounts()) == null || upiMultiPspBankAccounts.isEmpty()) {
            return 0;
        }
        Iterator<T> it2 = upiMultiPspBankAccounts.iterator();
        while (it2.hasNext()) {
            Map<String, UpiBankPspDetail> pspWiseLinkedDetails = ((UpiMultiPspBankAccount) it2.next()).getPspWiseLinkedDetails();
            if (pspWiseLinkedDetails != null && (collectionValues = pspWiseLinkedDetails.values()) != null) {
                Collection<UpiBankPspDetail> collection = collectionValues;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    for (UpiBankPspDetail upiBankPspDetail : collection) {
                        if (Intrinsics.areEqual(upiBankPspDetail != null ? upiBankPspDetail.getBioAuthStatus() : null, Hj.NUIvmoc.eszJ2B0a.uTIfLNK0())) {
                            return 1;
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final String eTQUrp(String str) {
        if (str == null) {
            return "";
        }
        String strGOqrBax = p497q7.Lx1jI.gOqrBax(str);
        try {
            Intrinsics.checkNotNull(strGOqrBax);
            return StringsKt.contains$default((CharSequence) strGOqrBax, (CharSequence) ".", false, 2, (Object) null) ? q1ORKN(strGOqrBax) : uTIfLNK0(strGOqrBax);
        } catch (Exception unused) {
            return str;
        }
    }

    public final String egsKh(String str) {
        int length = (str.length() - 1) - StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
        String str2 = "";
        if (length == 0) {
            return "00";
        }
        for (int i10 = 0; i10 < length && i10 < 2; i10++) {
            str2 = str2 + "0";
        }
        return str2;
    }

    public final String f4bPf(String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SDKConstants.PAYMENT_SUCCESS_TIME_FORMAT_WITH_YEAR);
                Intrinsics.checkNotNull(str);
                String str2 = simpleDateFormat.format(new Date(Long.parseLong(str)));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
        return "";
    }

    public final String fIz14cTt(Context context) {
        return Vj.MY3jR.zDWsfFRp(context, null).bzHsCEa();
    }

    public final Calendar gA0EO() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(p497q7.SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
        calendar.setTimeInMillis(p497q7.ZQB7k.eszJ2B0a.ivfTYNl());
        Intrinsics.checkNotNullExpressionValue(calendar, "apply(...)");
        return calendar;
    }

    public final void gGesuy64() {
        try {
            HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("link_bank_account", "0"), TuplesKt.to("activate_upi_lite", "0"), TuplesKt.to("activate_rupay_cc", "0"), TuplesKt.to("activate_upi_id", "0"), TuplesKt.to("activate_upi_all", "0"), TuplesKt.to("mapper_consent", "0"), TuplesKt.to("bio_metric", "0"), TuplesKt.to("credit_line_activate", "0"), TuplesKt.to("postpaid_activate", "0"));
            Objects.toString(mapHashMapOf);
            mapHashMapOf.size();
            mapHashMapOf.toString();
            if (FtRxP0tp.dUI84()) {
                MapsKt.hashMapOf(TuplesKt.to("lb", "0"), TuplesKt.to("li", "0"), TuplesKt.to("cc", "0"), TuplesKt.to("id", "0"), TuplesKt.to("all", "0"), TuplesKt.to("cm", "0"));
            }
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
            if (rfq3aa8Osx7Pl0E != null) {
                rfq3aa8Osx7Pl0E.zPJpxWz(mapHashMapOf);
            }
        } catch (Exception e10) {
            e10.getLocalizedMessage();
        }
    }

    public final PPSLiteProcessingAnimModel gOqrBax(boolean z10) {
        try {
            PPSLiteProcessingAnimModel pPSLiteProcessingAnimModel = (PPSLiteProcessingAnimModel) new Gson().fromJson(z10 ? UpiGTMLoader.pv6OM().pwNLHN6() : UpiGTMLoader.pv6OM().rD35B(), PPSLiteProcessingAnimModel.class);
            if (pPSLiteProcessingAnimModel == null) {
                return null;
            }
            pPSLiteProcessingAnimModel.toString();
            return pPSLiteProcessingAnimModel;
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            e10.toString();
            return null;
        }
    }

    public final String gbFHS2(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        try {
            return new SimpleDateFormat("dd MMM yyyy").format(new SimpleDateFormat("ddMMyyyy").parse(str));
        } catch (Exception unused) {
            return str;
        }
    }

    public final void h50zL1N(ArrayList arrayList, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, p023ak.MY3jR mY3jR) {
        List listOsx7Pl0E;
        List listDUI84;
        Iterator it2 = (arrayList != null ? arrayList : CollectionsKt.emptyList()).iterator();
        int i10 = 0;
        int i11 = 0;
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(((UpiPspBindingDetails) it2.next()).getUserOnboarded(), Boolean.TRUE)) {
                i11++;
            }
        }
        n1vNRFSd.cNOKsX(i11);
        List listEmptyList = arrayList;
        if (arrayList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Iterator it3 = listEmptyList.iterator();
        while (it3.hasNext()) {
            if (Intrinsics.areEqual(((UpiPspBindingDetails) it3.next()).isDeviceBinded(), Boolean.TRUE)) {
                i10++;
            }
        }
        n1vNRFSd.zgyCN88q(i10);
        if (mY3jR != null && (listDUI84 = mY3jR.dUI84()) != null) {
            n1vNRFSd.iQPti(listDUI84.size());
        }
        if (mY3jR == null || (listOsx7Pl0E = mY3jR.osx7Pl0E()) == null) {
            return;
        }
        n1vNRFSd.yRhi0ouT(listOsx7Pl0E.size());
    }

    public final int hOK23P5(UpiProfileDetail gyx10a) {
        ArrayList<UpiCmIdDetails> upiCmIdDetails;
        if (gyx10a == null || (upiCmIdDetails = gyx10a.getUpiCmIdDetails()) == null || upiCmIdDetails.isEmpty()) {
            return 0;
        }
        for (UpiCmIdDetails upiCmIdDetails2 : upiCmIdDetails) {
            if (Intrinsics.areEqual(upiCmIdDetails2.getStatus(), Mj.GU39Hcg.ACTIVE.getValue()) && Intrinsics.areEqual(upiCmIdDetails2.getCmIdType(), Mj.HicDZW.MOBILE.getValue())) {
                return 1;
            }
        }
        return 0;
    }

    public final String htsFy(Intent intent, String key, String defaultValue) {
        String string;
        Bundle extras;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (intent == null || !intent.hasExtra(key) || (extras = intent.getExtras()) == null || (string = extras.getString(key, defaultValue)) == null) {
            string = defaultValue;
        }
        return TextUtils.isEmpty(string) ? defaultValue : string;
    }

    public final boolean iQPti(int i10) {
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                return true;
            default:
                return false;
        }
    }

    public final int jAM6dcNA(UpiProfileDetail gyx10a) {
        ArrayList<UpiVpaDetails> upiVpaDetails;
        if (gyx10a == null || (upiVpaDetails = gyx10a.getUpiVpaDetails()) == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = upiVpaDetails.iterator();
        while (it2.hasNext()) {
            String pspName = ((UpiVpaDetails) it2.next()).getPspName();
            if (pspName != null) {
                arrayList.add(pspName);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!Intrinsics.areEqual(lowerCase, "paytm")) {
                arrayList2.add(obj);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList2);
        if (listDistinct != null) {
            return listDistinct.size();
        }
        return 0;
    }

    public final String jNLC3lHE(UpiMultiPspProfileResponse upiMultiPspProfileResponse, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd) {
        UpiRespDetails upiRespDetails;
        UpiProfileDetail upiProfileDetail;
        ArrayList<UpiPspBindingDetails> upiPspBindingDetails;
        int iWZvYQ = n1vNRFSd.wZvYQ();
        int i10 = 0;
        if (upiMultiPspProfileResponse != null && (upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails()) != null && (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) != null && (upiPspBindingDetails = upiProfileDetail.getUpiPspBindingDetails()) != null) {
            Iterator<UpiPspBindingDetails> it2 = upiPspBindingDetails.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                UpiPspBindingDetails next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (Intrinsics.areEqual(next.getUserOnboarded(), Boolean.TRUE)) {
                    i10++;
                }
            }
        }
        int i11 = i10 - iWZvYQ;
        return i11 == 0 ? "no_change" : String.valueOf(Math.abs(i11));
    }

    public final int jdF33N(UpiProfileDetail gyx10a) {
        ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts;
        if (gyx10a == null || (upiMultiPspBankAccounts = gyx10a.getUpiMultiPspBankAccounts()) == null || upiMultiPspBankAccounts.isEmpty()) {
            return 0;
        }
        Iterator<T> it2 = upiMultiPspBankAccounts.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(((UpiMultiPspBankAccount) it2.next()).isUpiCreditLine(), Boolean.TRUE)) {
                return 1;
            }
        }
        return 0;
    }

    public final String jwHWK(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() + 16);
        sb2.append(Typography.quote);
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt == 92) {
                sb2.append("\\\\");
            } else if (iCodePointAt == 34) {
                sb2.append("\\\"");
            } else if (iCodePointAt == 8) {
                sb2.append("\\b");
            } else if (iCodePointAt == 9) {
                sb2.append("\\t");
            } else if (iCodePointAt == 10) {
                sb2.append("\\n");
            } else if (iCodePointAt == 12) {
                sb2.append("\\f");
            } else if (iCodePointAt == 13) {
                sb2.append("\\r");
            } else if (iCodePointAt < 32) {
                sb2.append("\\u");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format(Locale.US, "%04X", Arrays.copyOf(new Object[]{Integer.valueOf(iCodePointAt)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb2.append(str2);
            } else if (iCodePointAt < 128) {
                sb2.appendCodePoint(iCodePointAt);
            } else {
                char[] chars = Character.toChars(iCodePointAt);
                Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
                for (char c10 : chars) {
                    sb2.append("\\u");
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String str3 = String.format(Locale.US, "%04X", Arrays.copyOf(new Object[]{Integer.valueOf(c10)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    sb2.append(str3);
                }
                Unit unit = Unit.INSTANCE;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        sb2.append(Typography.quote);
        return sb2.toString();
    }

    public final boolean k1RnCK1W(PaymentCombinationAPIResponse jmXmcSi, SourcePayment iMpOqqn) {
        ArrayList<TransactionMatrixNode> arrayList;
        TransactionMatrixNode itX6BnZf;
        Limits limits;
        String amount;
        if (!Intrinsics.areEqual(iMpOqqn.getPaymentMode(), "UPI_LITE")) {
            return true;
        }
        ExtraDataPlugin extraData = jmXmcSi.getExtraData();
        Double doubleOrNull = (extraData == null || (amount = extraData.getAmount()) == null) ? null : StringsKt.toDoubleOrNull(amount);
        String accRefId = iMpOqqn.getAccRefId();
        HashMap<String, ArrayList<TransactionMatrixNode>> transactionMatrix = jmXmcSi.getTransactionMatrix();
        Double upiMaxLimit = (transactionMatrix == null || (arrayList = transactionMatrix.get(iMpOqqn.getSourcePaymentIdentifier())) == null || (itX6BnZf = (TransactionMatrixNode) CollectionsKt.getOrNull(arrayList, 0)) == null || (limits = itX6BnZf.getLimits()) == null) ? null : limits.getUpiMaxLimit();
        String strBYzRfh = UpiPluginUPILiteInteractor.eszJ2B0a.bYzRfh(accRefId);
        if (upiMaxLimit != null) {
            if ((strBYzRfh != null ? StringsKt.toDoubleOrNull(strBYzRfh) : null) != null) {
                if (doubleOrNull == null) {
                    return true;
                }
                if (doubleOrNull.doubleValue() <= upiMaxLimit.doubleValue() && doubleOrNull.doubleValue() <= Double.parseDouble(strBYzRfh)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Pair kOOHmYh(String liteBalance, net.one97.paytm.pluginupi.common.model.W7Cnq5 rangeMappings) {
        net.one97.paytm.pluginupi.common.model.XbU7b next;
        Double upperLimit;
        Intrinsics.checkNotNullParameter(liteBalance, "liteBalance");
        Intrinsics.checkNotNullParameter(rangeMappings, "rangeMappings");
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(VVpVRy.uYRSwDm(liteBalance));
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "convertToTwoPlaces(...)");
        Double doubleOrNull = StringsKt.toDoubleOrNull(strOsx7Pl0E);
        if (doubleOrNull != null) {
            double dDoubleValue = doubleOrNull.doubleValue();
            List<net.one97.paytm.pluginupi.common.model.XbU7b> rangeList = rangeMappings.getRangeList();
            if (rangeList == null) {
                rangeList = CollectionsKt.emptyList();
            }
            Iterator<net.one97.paytm.pluginupi.common.model.XbU7b> it2 = rangeList.iterator();
            while (it2.hasNext() && (upperLimit = (next = it2.next()).getUpperLimit()) != null) {
                double dDoubleValue2 = upperLimit.doubleValue();
                Double lowerLimit = next.getLowerLimit();
                if (lowerLimit == null) {
                    break;
                }
                if (lowerLimit.doubleValue() <= dDoubleValue && dDoubleValue <= dDoubleValue2) {
                    return new Pair(next.getRange(), next.getDefinition());
                }
            }
        }
        return null;
    }

    public final Pair m7KrVcu(double d10, double d11, boolean z10) {
        Pair pairSVizei = sVizei(String.valueOf(z10 ? d10 - d11 : d11 + d10));
        String str = pairSVizei != null ? (String) pairSVizei.getFirst() : null;
        Pair pairSVizei2 = sVizei(String.valueOf(d10));
        return new Pair(str, pairSVizei2 != null ? (String) pairSVizei2.getFirst() : null);
    }

    public final String mK94T(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "str");
        String strReplace$default = StringsKt.replace$default(new Regex("[₹, ]").replace(str, ""), String.valueOf(str2), "", false, 4, (Object) null);
        int length = strReplace$default.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) strReplace$default.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return new Regex("^\\s+").replace(strReplace$default.subSequence(i10, length + 1).toString(), "");
    }

    public final String myMyVU(long j10) {
        try {
            return new SimpleDateFormat("dd MMM, hh:mm a").format(new Date(j10));
        } catch (Exception e10) {
            return e10.toString();
        }
    }

    public final String n84TFkA9(p023ak.MY3jR mY3jR, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd) {
        List listOsx7Pl0E;
        int size = ((mY3jR == null || (listOsx7Pl0E = mY3jR.osx7Pl0E()) == null) ? 0 : listOsx7Pl0E.size()) - n1vNRFSd.f4bPf();
        return size == 0 ? "no_change" : String.valueOf(Math.abs(size));
    }

    public final JSONObject nyeBEo(HashMap paramsMap, HashMap map, UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails, UpiPluginInvoiceDetails upiPluginInvoiceDetails) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        JSONObject jSONObject = new JSONObject(paramsMap);
        if (map != null) {
            try {
                if (map.size() > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Object obj : map.entrySet()) {
                        Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                        Map.Entry entry = (Map.Entry) obj;
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        if (str == null) {
                            str = "";
                        }
                        try {
                            jSONObject2.put(str, str2);
                        } catch (JSONException e10) {
                            ZKBAd.zDWsfFRp(e10);
                        }
                    }
                    jSONObject.put("extendedInfo", jSONObject2);
                }
            } catch (JSONException e11) {
                ZKBAd.zDWsfFRp(e11);
            }
        }
        try {
            jSONObject.put("intlTxnReqDetails", new JSONObject(new Gson().toJson(upiPluginInternationalTxnReqDetails)));
        } catch (JSONException e12) {
            ZKBAd.zDWsfFRp(e12);
        }
        try {
            jSONObject.put("invoice", new JSONObject(new Gson().toJson(upiPluginInvoiceDetails)));
        } catch (JSONException e13) {
            ZKBAd.zDWsfFRp(e13);
        }
        return jSONObject;
    }

    public final void o2Yc6s8(Context context, p023ak.MY3jR mY3jR, Object obj, boolean z10, boolean z11, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, String str, String str2, long j10) {
        String json;
        UpiProfileDetail upiProfileDetail;
        String json2;
        String json3;
        String json4;
        UpiRespDetails upiRespDetails;
        UpiProfileDetail upiProfileDetail2;
        p688wj.O5Z56VT6.zDWsfFRp(p688wj.O5Z56VT6.eszJ2B0a, context, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str, p688wj.N1vNRFSd.SUCCESS, null, null, 96, null);
        UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) (Result.m435isFailureimpl(obj) ? null : obj);
        HashMap map = new HashMap();
        String json5 = "Failure";
        if (z10) {
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, "TPAP_UPI");
            map.put("screenName", str);
            map.put("event_category", "migration_on_eas_cashier");
            map.put("event_action", "Refreshed");
            map.put("event_label", String.valueOf(z11));
            map.put("event_label2", String.valueOf(j10));
            if (upiMultiPspProfileResponse == null) {
                json = "Failure";
            } else {
                try {
                    Gson gsonEszJ2B0a = com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a();
                    UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
                    json = gsonEszJ2B0a.toJson((upiRespDetails2 == null || (upiProfileDetail = upiRespDetails2.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getUpiPspBindingDetails());
                } catch (Exception unused) {
                    json = "Failure";
                }
            }
            map.put("event_label3", json);
            if (mY3jR == null) {
                json2 = "Failure";
            } else {
                try {
                    json2 = com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a().toJson(mY3jR.dUI84());
                } catch (Exception unused2) {
                    json2 = "Failure";
                }
            }
            map.put("event_label4", json2);
            if (mY3jR != null) {
                try {
                    json5 = com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a().toJson(mY3jR.osx7Pl0E());
                } catch (Exception unused3) {
                }
            }
            map.put("event_label5", json5);
            map.put("event_label6", z3luKc(upiMultiPspProfileResponse, n1vNRFSd));
            map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, jNLC3lHE(upiMultiPspProfileResponse, n1vNRFSd));
            map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_2, bsO5Vo(mY3jR, n1vNRFSd));
            map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_3, n84TFkA9(mY3jR, n1vNRFSd));
            map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_4, str2);
        } else {
            Locale ENGLISH2 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH2, "ENGLISH");
            String lowerCase2 = "VERTICAL_NAME".toLowerCase(ENGLISH2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            map.put(lowerCase2, "TPAP_UPI");
            map.put("screenName", str);
            map.put("event_category", "migration_on_eas_cashier");
            map.put("event_action", "Invoked");
            map.put("event_label", String.valueOf(z11));
            map.put("event_label2", String.valueOf(j10));
            ArrayList<UpiPspBindingDetails> upiPspBindingDetails = (upiMultiPspProfileResponse == null || (upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails()) == null || (upiProfileDetail2 = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail2.getUpiPspBindingDetails();
            h50zL1N(upiPspBindingDetails, n1vNRFSd, mY3jR);
            if (upiMultiPspProfileResponse == null) {
                json3 = "Failure";
            } else {
                try {
                    json3 = com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a().toJson(upiPspBindingDetails);
                } catch (Exception unused4) {
                    json3 = "Failure";
                }
            }
            map.put("event_label3", json3);
            if (mY3jR == null) {
                json4 = "Failure";
            } else {
                try {
                    json4 = com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a().toJson(mY3jR.dUI84());
                } catch (Exception unused5) {
                    json4 = "Failure";
                }
            }
            map.put("event_label4", json4);
            if (mY3jR != null) {
                try {
                    json5 = com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a().toJson(mY3jR.osx7Pl0E());
                } catch (Exception unused6) {
                }
            }
            map.put("event_label5", json5);
            map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_4, str2);
        }
        map.toString();
        p746yj.Qq2TyU2J.eszJ2B0a.eLbhX59K(context, map);
    }

    public final String oFBLnx7(String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            try {
                return new SimpleDateFormat("dd MMM yyyy").format(new Date(str != null ? Long.parseLong(str) : 0L));
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
        return null;
    }

    public final void oG3PNj(net.one97.paytm.pluginupi.common.model.SFMiYa multiPspProfileResponse) {
        UpiProfileDetail upiProfileDetail;
        UpiLrnDetails upiLrnDetails;
        Intrinsics.checkNotNullParameter(multiPspProfileResponse, "multiPspProfileResponse");
        try {
            if (multiPspProfileResponse instanceof UpiMultiPspProfileResponse) {
                UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) multiPspProfileResponse).getUpiRespDetails();
                int iAsrpyB = asrpyB((upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null || (upiLrnDetails = upiProfileDetail.getUpiLrnDetails()) == null) ? null : upiLrnDetails.getStatus());
                UpiRespDetails upiRespDetails2 = ((UpiMultiPspProfileResponse) multiPspProfileResponse).getUpiRespDetails();
                UpiProfileDetail upiProfileDetail2 = upiRespDetails2 != null ? upiRespDetails2.getUpiProfileDetail() : null;
                int iANB31q = aNB31q(upiProfileDetail2);
                int iRJCQt16 = rJCQt16(upiProfileDetail2);
                int iRtsRj = rtsRj(upiProfileDetail2);
                int iJAM6dcNA = jAM6dcNA(upiProfileDetail2);
                int iHOK23P5 = hOK23P5(upiProfileDetail2);
                HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("link_bank_account", String.valueOf(iANB31q)), TuplesKt.to("activate_upi_lite", String.valueOf(iAsrpyB)), TuplesKt.to("activate_rupay_cc", String.valueOf(iRJCQt16)), TuplesKt.to("activate_upi_id", String.valueOf(iRtsRj)), TuplesKt.to("activate_upi_all", String.valueOf(iJAM6dcNA)), TuplesKt.to("mapper_consent", String.valueOf(iHOK23P5)), TuplesKt.to("bio_metric", String.valueOf(eImdmIyv(upiProfileDetail2))), TuplesKt.to("credit_line_activate", String.valueOf(jdF33N(upiProfileDetail2))), TuplesKt.to("postpaid_activate", String.valueOf(yiLiUsMh(upiProfileDetail2))));
                Objects.toString(mapHashMapOf);
                mapHashMapOf.size();
                mapHashMapOf.toString();
                if (FtRxP0tp.dUI84()) {
                    MapsKt.hashMapOf(TuplesKt.to("lb", String.valueOf(iANB31q)), TuplesKt.to("li", String.valueOf(iAsrpyB)), TuplesKt.to("cc", String.valueOf(iRJCQt16)), TuplesKt.to("id", String.valueOf(iRtsRj)), TuplesKt.to("all", String.valueOf(iJAM6dcNA)), TuplesKt.to("cm", String.valueOf(iHOK23P5)));
                }
                Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                if (rfq3aa8Osx7Pl0E != null) {
                    rfq3aa8Osx7Pl0E.zPJpxWz(mapHashMapOf);
                }
            }
        } catch (Exception e10) {
            e10.getLocalizedMessage();
        }
    }

    public final boolean oZ7qYn(String... items) {
        Intrinsics.checkNotNullParameter(items, "items");
        for (String str : items) {
            if (str == null || StringsKt.isBlank(str)) {
                return false;
            }
        }
        return true;
    }

    public final String oZuW0(JSONObject jSONObject) throws JSONException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('{');
        Iterator<String> itKeys = jSONObject.keys();
        boolean z10 = true;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(JSONObject.quote(next));
            sb2.append(':');
            UpiUtilsKT upiUtilsKT = eszJ2B0a;
            Object obj = jSONObject.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            sb2.append(upiUtilsKT.pwNLHN6(next, obj));
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    public final String oqgjooY(Bundle bundle, String key, String defaultValue) {
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (bundle == null || !bundle.containsKey(key) || (string = bundle.getString(key, defaultValue)) == null) {
            string = defaultValue;
        }
        return TextUtils.isEmpty(string) ? defaultValue : string;
    }

    public final void osx7Pl0E(Context context, net.one97.paytm.pluginupi.common.repository.N1vNRFSd providePluginCommonRepository, long j10, net.one97.paytm.pluginupi.AAnYcst aAnYcst) {
        String strEszJ2B0a;
        String strZDWsfFRp;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(providePluginCommonRepository, "providePluginCommonRepository");
        try {
            O0DWnU.aXYSYCVY("UpiPluginSdkInteractor", "UpiUtilsKt - beforeInvalidatePulse() called with");
            String str = (aAnYcst == null || (strZDWsfFRp = aAnYcst.zDWsfFRp()) == null) ? "" : strZDWsfFRp;
            String str2 = (aAnYcst == null || (strEszJ2B0a = aAnYcst.eszJ2B0a()) == null) ? "" : strEszJ2B0a;
            p023ak.MY3jR mY3jRUYRSwDm = providePluginCommonRepository.pXVfQS() ? Zj.GU39Hcg.ivfTYNl.eszJ2B0a().uYRSwDm(context) : null;
            Result.Companion companion = Result.INSTANCE;
            cSo0B(this, context, mY3jRUYRSwDm, Result.m429constructorimpl(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.aXYSYCVY(context, null).aNB31q()), false, false, providePluginCommonRepository, str, str2, j10, 16, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final double oyaOvpOs(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return 0.0d;
        }
        String strUYRSwDm = VVpVRy.uYRSwDm(str != null ? StringsKt.trim((CharSequence) str).toString() : null);
        Intrinsics.checkNotNull(strUYRSwDm);
        Double doubleOrNull = StringsKt.toDoubleOrNull(strUYRSwDm);
        if (doubleOrNull != null) {
            return doubleOrNull.doubleValue();
        }
        return 0.0d;
    }

    public final boolean pGHyP(String str, String str2) {
        Double doubleOrNull;
        Double doubleOrNull2;
        double dDoubleValue = (str == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(str)) == null) ? 0.0d : doubleOrNull2.doubleValue();
        double dDoubleValue2 = (str2 == null || (doubleOrNull = StringsKt.toDoubleOrNull(str2)) == null) ? 0.0d : doubleOrNull.doubleValue();
        return dDoubleValue >= 0.0d && dDoubleValue2 >= 0.0d && (dDoubleValue == 0.0d || dDoubleValue >= dDoubleValue2);
    }

    public final boolean pIeOLUO0(SourcePayment iMpOqqn) {
        if (iMpOqqn == null) {
            return false;
        }
        return (Intrinsics.areEqual(lqJkkIVotwJU.xFErTwyQAKY, iMpOqqn.getPaymentType()) || Intrinsics.areEqual("BALANCE", iMpOqqn.getPaymentType()) || Intrinsics.areEqual("MGV", iMpOqqn.getPaymentType()) || Intrinsics.areEqual("UPI", iMpOqqn.getPaymentType())) && Intrinsics.areEqual("ENABLED", iMpOqqn.getPaymentInstrumentStatus());
    }

    public final net.one97.paytm.pluginupi.common.model.ItX6BnZf pXVfQS(UpiSinglePspBankAccount upiSinglePspBankAccount, String primaryVpa, Boolean bool) {
        Intrinsics.checkNotNullParameter(primaryVpa, "primaryVpa");
        ArrayList arrayList = new ArrayList();
        if (upiSinglePspBankAccount != null) {
            arrayList.add(upiSinglePspBankAccount);
        }
        return new net.one97.paytm.pluginupi.common.model.ItX6BnZf.MY3jR(null, primaryVpa, bool).dUI84(arrayList).eszJ2B0a();
    }

    public final void pfHToxF(Context context, String action, String label, String screenName, String flowName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        HashMap map = new HashMap();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, "TPAP_UPI");
        map.put("screenName", screenName);
        map.put("event_category", "migration_on_eas_cashier");
        map.put("event_action", action);
        map.put("event_label", label);
        map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_4, flowName);
        p746yj.Qq2TyU2J.eszJ2B0a.eLbhX59K(context, map);
    }

    public final void pv6OM(String str) {
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(str);
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: net.one97.paytm.pluginupi.common.utils.ZQB7k
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    UpiUtilsKT.nZaGFW(mediaPlayer2);
                }
            });
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: net.one97.paytm.pluginupi.common.utils.AL02fFI
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    UpiUtilsKT.rE2D9ww(mediaPlayer2);
                }
            });
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final String pwNLHN6(String str, Object obj) throws JSONException {
        if (obj == JSONObject.NULL) {
            return p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? "true" : SDKConstants.FALSE;
        }
        if (obj instanceof String) {
            if (Intrinsics.areEqual(str, "note") || Intrinsics.areEqual(str, "txnNote")) {
                return jwHWK((String) obj);
            }
            String strQuote = JSONObject.quote((String) obj);
            Intrinsics.checkNotNull(strQuote);
            return strQuote;
        }
        if (obj instanceof JSONObject) {
            return oZuW0((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            return bJd1xA((JSONArray) obj);
        }
        if (obj instanceof Double) {
            String strNumberToString = JSONObject.numberToString((Number) obj);
            Intrinsics.checkNotNullExpressionValue(strNumberToString, "numberToString(...)");
            return strNumberToString;
        }
        if (obj instanceof Float) {
            String strNumberToString2 = JSONObject.numberToString(Double.valueOf(((Number) obj).floatValue()));
            Intrinsics.checkNotNullExpressionValue(strNumberToString2, "numberToString(...)");
            return strNumberToString2;
        }
        if (obj instanceof Number) {
            return obj.toString();
        }
        String strQuote2 = JSONObject.quote(obj.toString());
        Intrinsics.checkNotNullExpressionValue(strQuote2, "quote(...)");
        return strQuote2;
    }

    public final String q1ORKN(String str) {
        String str2 = new DecimalFormat("##,##,##,##,###." + egsKh(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final boolean qCP0O(UpiMultiPspBankAccount sFMiYa) {
        Intrinsics.checkNotNullParameter(sFMiYa, "<this>");
        Map<String, UpiBankPspDetail> pspWiseLinkedDetails = sFMiYa.getPspWiseLinkedDetails();
        if (pspWiseLinkedDetails == null) {
            return false;
        }
        Iterator<UpiBankPspDetail> it2 = pspWiseLinkedDetails.values().iterator();
        while (it2.hasNext()) {
            if (it2.next().isMpinSet()) {
                return true;
            }
        }
        return false;
    }

    public final PaymentCombinationAPIResponse qLLw0g(String str, String str2, String str3, String str4, String receiverVPA) {
        Intrinsics.checkNotNullParameter(receiverVPA, "receiverVPA");
        PaymentCombinationAPIResponse jmXmcSi = new PaymentCombinationAPIResponse(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 536870911, null);
        SenderInfo senderInfo = new SenderInfo(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        senderInfo.setName(str);
        senderInfo.setPhoneNumber(str2);
        jmXmcSi.setSenderInfo(senderInfo);
        ReceiverInfo receiverInfo = new ReceiverInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        receiverInfo.setName(str3);
        receiverInfo.setPhoneNumber(str4);
        jmXmcSi.setReceiverInfo(receiverInfo);
        jmXmcSi.setCategory("P2P");
        jmXmcSi.setStatus("SUCCESS");
        jmXmcSi.setRespCode("0000");
        jmXmcSi.setRespMessage("SUCCESS");
        ExtraDataPlugin extraData = jmXmcSi.getExtraData();
        if (extraData == null) {
            extraData = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
        }
        extraData.setDisplayName(str3);
        jmXmcSi.setExtraData(extraData);
        receiverInfo.setVpa(receiverVPA);
        return jmXmcSi;
    }

    public final String r5PETn(PaymentCombinationAPIResponse jmXmcSi, String str) {
        List<SourcePayment> sourcePaymentOptionsList;
        Object next;
        String sourcePaymentIdentifier;
        if (str != null && !StringsKt.isBlank(str) && (sourcePaymentOptionsList = jmXmcSi.getSourcePaymentOptionsList()) != null) {
            Iterator<T> it2 = sourcePaymentOptionsList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                SourcePayment iMpOqqn = (SourcePayment) next;
                if (Intrinsics.areEqual(iMpOqqn.getAccRefId(), str)) {
                    UpiUtilsKT upiUtilsKT = eszJ2B0a;
                    if (upiUtilsKT.pIeOLUO0(iMpOqqn) && upiUtilsKT.k1RnCK1W(jmXmcSi, iMpOqqn)) {
                        break;
                    }
                }
            }
            SourcePayment iMpOqqn2 = (SourcePayment) next;
            if (iMpOqqn2 != null && (sourcePaymentIdentifier = iMpOqqn2.getSourcePaymentIdentifier()) != null && !StringsKt.isBlank(sourcePaymentIdentifier)) {
                return sourcePaymentIdentifier;
            }
        }
        return null;
    }

    public final boolean rCZ0V(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            if (str.length() > 1) {
                return false;
            }
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException | Exception unused) {
            return false;
        }
    }

    public final int rJCQt16(UpiProfileDetail gyx10a) {
        List<UpiSinglePspBankAccount> creditBankAccountList;
        return ((gyx10a == null || (creditBankAccountList = gyx10a.getCreditBankAccountList()) == null) ? 0 : creditBankAccountList.size()) > 0 ? 1 : 0;
    }

    public final Pair rrOpSI(String liteBalance, String txnAmount, boolean z10) {
        Intrinsics.checkNotNullParameter(liteBalance, "liteBalance");
        Intrinsics.checkNotNullParameter(txnAmount, "txnAmount");
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(VVpVRy.uYRSwDm(liteBalance));
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "convertToTwoPlaces(...)");
        Double doubleOrNull = StringsKt.toDoubleOrNull(strOsx7Pl0E);
        if (doubleOrNull != null) {
            double dDoubleValue = doubleOrNull.doubleValue();
            String strOsx7Pl0E2 = ZTkvew3.osx7Pl0E(VVpVRy.uYRSwDm(txnAmount));
            Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E2, "convertToTwoPlaces(...)");
            Double doubleOrNull2 = StringsKt.toDoubleOrNull(strOsx7Pl0E2);
            if (doubleOrNull2 != null) {
                return m7KrVcu(dDoubleValue, doubleOrNull2.doubleValue(), z10);
            }
        }
        return null;
    }

    public final int rtsRj(UpiProfileDetail gyx10a) {
        ArrayList<UpiVpaDetails> upiVpaDetails;
        return ((gyx10a == null || (upiVpaDetails = gyx10a.getUpiVpaDetails()) == null) ? 0 : upiVpaDetails.size()) > 0 ? 1 : 0;
    }

    public final void sMxPLer(Context context, long j10, net.one97.paytm.pluginupi.common.repository.N1vNRFSd providePluginCommonRepository, boolean z10, net.one97.paytm.pluginupi.AAnYcst aAnYcst) {
        String strEszJ2B0a;
        String strZDWsfFRp;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(providePluginCommonRepository, "providePluginCommonRepository");
        O0DWnU.aXYSYCVY("UpiPluginSdkInteractor", "UpiUtilsKt - invalidateAndUpdateUpiCache() called with isAfterInvalidate : " + z10);
        String str = "";
        String str2 = (aAnYcst == null || (strZDWsfFRp = aAnYcst.zDWsfFRp()) == null) ? "" : strZDWsfFRp;
        if (aAnYcst != null && (strEszJ2B0a = aAnYcst.eszJ2B0a()) != null) {
            str = strEszJ2B0a;
        }
        p688wj.O5Z56VT6.zDWsfFRp(p688wj.O5Z56VT6.eszJ2B0a, context, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str2, p688wj.N1vNRFSd.SUCCESS, null, null, 96, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY().plus(aXYSYCVY), null, new LNd998w(z10, j10, context, str2, providePluginCommonRepository, kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null), kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null), str, null), 2, null);
    }

    public final Pair sVizei(String str) {
        net.one97.paytm.pluginupi.common.model.W7Cnq5 w7Cnq5WZvYQ;
        if (str == null || str.length() == 0 || (w7Cnq5WZvYQ = wZvYQ()) == null) {
            return null;
        }
        return kOOHmYh(str, w7Cnq5WZvYQ);
    }

    public final void sgCXktTD(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new W7Cnq5(str, context, null), 3, null);
    }

    public final String sgXstV(double d10) {
        StringBuilder sb2;
        String str;
        if (10000.0d <= d10 && d10 <= 99999.0d) {
            double d11 = 1000;
            double d12 = d10 % d11;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(d12 > 0.0d ? "%.1f thousand" : "%.0f thousand", Arrays.copyOf(new Object[]{Double.valueOf(d10 / d11)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (d10 <= 99999.0d) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str3 = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d10)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
        double d13 = 100000;
        double d14 = d10 / d13;
        String str4 = d14 > 1.0d ? "lakhs" : "lakh";
        double d15 = d10 % d13;
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        if (d15 > 0.0d) {
            sb2 = new StringBuilder();
            str = "%.1f ";
        } else {
            sb2 = new StringBuilder();
            str = "%.0f ";
        }
        sb2.append(str);
        sb2.append(str4);
        String str5 = String.format(sb2.toString(), Arrays.copyOf(new Object[]{Double.valueOf(d14)}, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        return str5;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e6 A[Catch: Exception -> 0x0063, TryCatch #1 {Exception -> 0x0063, blocks: (B:9:0x0057, B:11:0x005c, B:14:0x0066, B:16:0x0075, B:18:0x008f, B:35:0x00e6, B:25:0x00c6, B:28:0x00cf, B:30:0x00d3, B:32:0x00db, B:33:0x00de, B:36:0x00e9), top: B:43:0x0057 }] */
    public final q7.Lx1jI.AAnYcst supclA(String screenName) {
        JsonObject jsonObject;
        q7.Lx1jI.AAnYcst aAnYcst;
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        q7.Lx1jI.AAnYcst aAnYcst2 = q7.Lx1jI.AAnYcst.Allowed;
        try {
            try {
                Gson gsonEszJ2B0a = com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a();
                String strZY0gbzI = UpiGTMLoader.pv6OM().zY0gbzI("mt_ss_access_control_v2");
                Intrinsics.checkNotNullExpressionValue(strZY0gbzI, "getPostTxnSSAccess(...)");
                jsonObject = (JsonObject) gsonEszJ2B0a.fromJson(new Regex("\\s+").replace(strZY0gbzI, " "), JsonObject.class);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
                jsonObject = null;
            }
        } catch (Exception unused) {
            jsonObject = (JsonObject) com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a().fromJson(new Regex("\\s+").replace("{\"data\":[{\"screen\":\"collect_request_pop_up_hp\",\"value\":\"RESTRICTED\"},{\"screen\":\"upi_automatic_payments\",\"value\":\"RESTRICTED\"},{\"screen\":\"ipo_bid_requests\",\"value\":\"RESTRICTED\"},{\"screen\":\"enter_bank_details\",\"value\":\"RESTRICTED\"},{\"screen\":\"find_ifsc\",\"value\":\"RESTRICTED\"},{\"screen\":\"to_self\",\"value\":\"ALLOWED\"},{\"screen\":\"mandate_enter_amount\",\"value\":\"RESTRICTED\"},{\"screen\":\"collect_post_payment\",\"value\":\"RESTRICTED\"},{\"screen\":\"mt_enter_amount\",\"value\":\"ALLOWED\"}]}", " "), JsonObject.class);
        }
        try {
            Objects.toString(jsonObject);
            JsonElement jsonElement = jsonObject != null ? jsonObject.get("data") : null;
            Intrinsics.checkNotNull(jsonElement, "null cannot be cast to non-null type com.google.gson.JsonArray");
            JsonArray jsonArray = (JsonArray) jsonElement;
            int size = jsonArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                JsonElement jsonElement2 = jsonArray.get(i10);
                Intrinsics.checkNotNull(jsonElement2, "null cannot be cast to non-null type com.google.gson.JsonObject");
                if (Intrinsics.areEqual(((JsonObject) jsonElement2).get("screen").getAsString(), screenName)) {
                    JsonElement jsonElement3 = jsonArray.get(i10);
                    Intrinsics.checkNotNull(jsonElement3, "null cannot be cast to non-null type com.google.gson.JsonObject");
                    String asString = ((JsonObject) jsonElement3).get("value").getAsString();
                    Intrinsics.checkNotNull(asString);
                    String upperCase = asString.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    int iHashCode = upperCase.hashCode();
                    if (iHashCode != -1606705235) {
                        if (iHashCode != -812190629) {
                            if (iHashCode == -193360504 && upperCase.equals("ALLOWED")) {
                                aAnYcst = q7.Lx1jI.AAnYcst.Allowed;
                            } else {
                                aAnYcst = q7.Lx1jI.AAnYcst.Allowed;
                            }
                        } else if (upperCase.equals("RESTRICTED")) {
                            aAnYcst = q7.Lx1jI.AAnYcst.Restricted;
                        } else {
                            aAnYcst = q7.Lx1jI.AAnYcst.Allowed;
                        }
                    } else if (upperCase.equals("SECURED")) {
                        aAnYcst = q7.Lx1jI.AAnYcst.Secured;
                    } else {
                        aAnYcst = q7.Lx1jI.AAnYcst.Allowed;
                    }
                    return aAnYcst;
                }
            }
            return aAnYcst2;
        } catch (Exception e11) {
            ZKBAd.zDWsfFRp(e11);
            return aAnYcst2;
        }
    }

    public final void tV9jQB5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().checkDeepLinking(context, UpiGTMLoader.pv6OM().zqwV0());
    }

    public final String u4hrVG5i(String str) {
        String strAkPTh9t = akPTh9t(str);
        if (strAkPTh9t == null || StringsKt.isBlank(strAkPTh9t) || strAkPTh9t.length() < 10) {
            return str;
        }
        return "+91 " + StringsKt.take(strAkPTh9t, 3) + "XXXX" + StringsKt.takeLast(strAkPTh9t, 3);
    }

    public final String uTIfLNK0(String str) {
        String str2 = new DecimalFormat("##,##,##,##,###", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final String uYRSwDm(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return "";
        }
        String str2 = new SimpleDateFormat("hh:mm a").format(new Date(str != null ? Long.parseLong(str) : 0L));
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    public final net.one97.paytm.pluginupi.common.model.W7Cnq5 wZvYQ() {
        try {
            Object objFromJson = com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a().fromJson(UpiGTMLoader.pv6OM().bJd1xA(), new TypeToken<net.one97.paytm.pluginupi.common.model.W7Cnq5>() { // from class: net.one97.paytm.pluginupi.common.utils.UpiUtilsKT$getRangeMappingFromJson$rangeMapping$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (net.one97.paytm.pluginupi.common.model.W7Cnq5) objFromJson;
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }

    public final void xAepMXB(Context context, String str) {
        Vj.MY3jR.zDWsfFRp(context, null).k1RnCK1W(str);
    }

    public final boolean yRhi0ouT(Locale locale) {
        Locale[] availableLocales = Locale.getAvailableLocales();
        Intrinsics.checkNotNullExpressionValue(availableLocales, "getAvailableLocales(...)");
        return ArraysKt.contains(availableLocales, locale);
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0195  */
    public final Pair ydGaB1bU(PaymentCombinationAPIResponse paymentCombinationAPIResponse, ZTkvew3.AAnYcst aAnYcst, String str, String str2, boolean z10, String str3) {
        String str4;
        DestinationPayment xbU7b;
        ArrayList<TransactionMatrixNode> arrayList;
        TransactionMatrixNode itX6BnZf;
        String destinationPaymentIdentifier;
        HashMap<String, ArrayList<TransactionMatrixNode>> transactionMatrix;
        SourcePayment iMpOqqn;
        Set<String> setKeySet;
        ArrayList<String> orDefault;
        Intrinsics.checkNotNullParameter(paymentCombinationAPIResponse, "paymentCombinationAPIResponse");
        List<SourcePayment> sourcePaymentOptionsList = paymentCombinationAPIResponse.getSourcePaymentOptionsList();
        String destinationPaymentIdentifier2 = "";
        Object obj = null;
        Pair pair = null;
        Pair pair2 = null;
        if (sourcePaymentOptionsList != null) {
            int i10 = 0;
            if (aAnYcst == ZTkvew3.AAnYcst.PAY_FROM_OTHER_ACCOUNT && str != null && str.length() != 0) {
                Iterator<SourcePayment> it2 = sourcePaymentOptionsList.iterator();
                int i11 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i11 = -1;
                        break;
                    }
                    SourcePayment next = it2.next();
                    if (Intrinsics.areEqual(next.getBankAccountNumber(), str) && eszJ2B0a.pIeOLUO0(next)) {
                        break;
                    }
                    i11++;
                }
                if (i11 != -1) {
                    int size = sourcePaymentOptionsList.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        if (i11 != (-i12) && eszJ2B0a.pIeOLUO0(sourcePaymentOptionsList.get(i12))) {
                            List<DestinationPayment> destinationPaymentOptionsList = paymentCombinationAPIResponse.getDestinationPaymentOptionsList();
                            if (destinationPaymentOptionsList != null) {
                                Iterator<DestinationPayment> it3 = destinationPaymentOptionsList.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        i10 = -1;
                                        break;
                                    }
                                    if (Intrinsics.areEqual(str2, it3.next().getDestinationPaymentIdentifier())) {
                                        break;
                                    }
                                    i10++;
                                }
                                if (i10 != -1) {
                                    String sourcePaymentIdentifier = sourcePaymentOptionsList.get(i12).getSourcePaymentIdentifier();
                                    Intrinsics.checkNotNull(sourcePaymentIdentifier);
                                    String destinationPaymentIdentifier3 = destinationPaymentOptionsList.get(i10).getDestinationPaymentIdentifier();
                                    Intrinsics.checkNotNull(destinationPaymentIdentifier3);
                                    pair = new Pair(sourcePaymentIdentifier, destinationPaymentIdentifier3);
                                } else {
                                    String sourcePaymentIdentifier2 = sourcePaymentOptionsList.get(i12).getSourcePaymentIdentifier();
                                    Intrinsics.checkNotNull(sourcePaymentIdentifier2);
                                    pair = new Pair(sourcePaymentIdentifier2, "");
                                }
                            }
                            Intrinsics.checkNotNull(pair);
                            return pair;
                        }
                    }
                }
            } else if (z10 && aAnYcst == ZTkvew3.AAnYcst.RETRY) {
                Iterator<SourcePayment> it4 = sourcePaymentOptionsList.iterator();
                int i13 = 0;
                while (true) {
                    if (!it4.hasNext()) {
                        i13 = -1;
                        break;
                    }
                    SourcePayment next2 = it4.next();
                    if (Intrinsics.areEqual(next2.getBankAccountNumber(), str) && eszJ2B0a.pIeOLUO0(next2)) {
                        break;
                    }
                    i13++;
                }
                if (i13 != -1) {
                    List<DestinationPayment> destinationPaymentOptionsList2 = paymentCombinationAPIResponse.getDestinationPaymentOptionsList();
                    if (destinationPaymentOptionsList2 != null) {
                        Iterator<DestinationPayment> it5 = destinationPaymentOptionsList2.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                i10 = -1;
                                break;
                            }
                            if (Intrinsics.areEqual(str2, it5.next().getDestinationPaymentIdentifier())) {
                                break;
                            }
                            i10++;
                        }
                        if (i10 != -1) {
                            String sourcePaymentIdentifier3 = sourcePaymentOptionsList.get(i13).getSourcePaymentIdentifier();
                            Intrinsics.checkNotNull(sourcePaymentIdentifier3);
                            String destinationPaymentIdentifier4 = destinationPaymentOptionsList2.get(i10).getDestinationPaymentIdentifier();
                            Intrinsics.checkNotNull(destinationPaymentIdentifier4);
                            pair2 = new Pair(sourcePaymentIdentifier3, destinationPaymentIdentifier4);
                        } else {
                            String sourcePaymentIdentifier4 = sourcePaymentOptionsList.get(i13).getSourcePaymentIdentifier();
                            Intrinsics.checkNotNull(sourcePaymentIdentifier4);
                            pair2 = new Pair(sourcePaymentIdentifier4, "");
                        }
                    }
                    Intrinsics.checkNotNull(pair2);
                    return pair2;
                }
            }
        }
        String strR5PETn = r5PETn(paymentCombinationAPIResponse, str3);
        if (strR5PETn == null) {
            strR5PETn = "";
        }
        if (StringsKt.isBlank(strR5PETn)) {
            List<SourcePayment> sourcePaymentOptionsList2 = paymentCombinationAPIResponse.getSourcePaymentOptionsList();
            if (sourcePaymentOptionsList2 != null) {
                for (Object obj2 : sourcePaymentOptionsList2) {
                    SourcePayment iMpOqqn2 = (SourcePayment) obj2;
                    UpiUtilsKT upiUtilsKT = eszJ2B0a;
                    if (upiUtilsKT.pIeOLUO0(iMpOqqn2) && upiUtilsKT.k1RnCK1W(paymentCombinationAPIResponse, iMpOqqn2)) {
                        obj = obj2;
                        break;
                    }
                }
                SourcePayment iMpOqqn3 = (SourcePayment) obj;
                if (iMpOqqn3 == null || (strR5PETn = iMpOqqn3.getSourcePaymentIdentifier()) == null) {
                    strR5PETn = "";
                }
            } else {
                strR5PETn = "";
            }
        }
        HashMap<String, ArrayList<String>> combinationMatrix = paymentCombinationAPIResponse.getCombinationMatrix();
        if (combinationMatrix == null || (orDefault = combinationMatrix.getOrDefault(strR5PETn, CollectionsKt.arrayListOf(""))) == null || (str4 = (String) CollectionsKt.firstOrNull((List) orDefault)) == null) {
            str4 = "";
        }
        if (StringsKt.isBlank(strR5PETn) || StringsKt.isBlank(str4)) {
            if (StringsKt.isBlank(strR5PETn) && ((transactionMatrix = paymentCombinationAPIResponse.getTransactionMatrix()) == null || (setKeySet = transactionMatrix.keySet()) == null || (strR5PETn = (String) CollectionsKt.firstOrNull(setKeySet)) == null)) {
                List<SourcePayment> sourcePaymentOptionsList3 = paymentCombinationAPIResponse.getSourcePaymentOptionsList();
                strR5PETn = (sourcePaymentOptionsList3 == null || (iMpOqqn = (SourcePayment) CollectionsKt.firstOrNull((List) sourcePaymentOptionsList3)) == null) ? "" : iMpOqqn.getSourcePaymentIdentifier();
            }
            if (StringsKt.isBlank(str4)) {
                HashMap<String, ArrayList<TransactionMatrixNode>> transactionMatrix2 = paymentCombinationAPIResponse.getTransactionMatrix();
                if (transactionMatrix2 == null || (arrayList = transactionMatrix2.get(strR5PETn)) == null || (itX6BnZf = (TransactionMatrixNode) CollectionsKt.firstOrNull((List) arrayList)) == null || (destinationPaymentIdentifier = itX6BnZf.getDestinationPaymentIdentifier()) == null) {
                    List<DestinationPayment> destinationPaymentOptionsList3 = paymentCombinationAPIResponse.getDestinationPaymentOptionsList();
                    if (destinationPaymentOptionsList3 != null && (xbU7b = (DestinationPayment) CollectionsKt.firstOrNull((List) destinationPaymentOptionsList3)) != null) {
                        destinationPaymentIdentifier2 = xbU7b.getDestinationPaymentIdentifier();
                    }
                } else {
                    destinationPaymentIdentifier2 = destinationPaymentIdentifier;
                }
                str4 = destinationPaymentIdentifier2;
            }
        }
        return new Pair(strR5PETn, str4);
    }

    public final int yiLiUsMh(UpiProfileDetail gyx10a) {
        ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts;
        if (gyx10a == null || (upiMultiPspBankAccounts = gyx10a.getUpiMultiPspBankAccounts()) == null || upiMultiPspBankAccounts.isEmpty()) {
            return 0;
        }
        Iterator<T> it2 = upiMultiPspBankAccounts.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(((UpiMultiPspBankAccount) it2.next()).isPostpaidUser(), Boolean.TRUE)) {
                return 1;
            }
        }
        return 0;
    }

    public final ArrayList yxejkub(ArrayList upiMultiPspBankAccounts) {
        Intrinsics.checkNotNullParameter(upiMultiPspBankAccounts, "upiMultiPspBankAccounts");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = upiMultiPspBankAccounts.iterator();
        while (it2.hasNext()) {
            ArrayList<String> tempAccRefId = ((UpiMultiPspBankAccount) it2.next()).getTempAccRefId();
            if (tempAccRefId != null) {
                arrayList.addAll(tempAccRefId);
            }
        }
        return arrayList;
    }

    public final String z3luKc(UpiMultiPspProfileResponse upiMultiPspProfileResponse, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd) {
        UpiRespDetails upiRespDetails;
        UpiProfileDetail upiProfileDetail;
        ArrayList<UpiPspBindingDetails> upiPspBindingDetails;
        int iSVizei = n1vNRFSd.sVizei();
        int i10 = 0;
        if (upiMultiPspProfileResponse != null && (upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails()) != null && (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) != null && (upiPspBindingDetails = upiProfileDetail.getUpiPspBindingDetails()) != null) {
            Iterator<UpiPspBindingDetails> it2 = upiPspBindingDetails.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                UpiPspBindingDetails next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (Intrinsics.areEqual(next.isDeviceBinded(), Boolean.TRUE)) {
                    i10++;
                }
            }
        }
        int i11 = i10 - iSVizei;
        return i11 == 0 ? "no_change" : String.valueOf(Math.abs(i11));
    }

    public final PaymentCombinationAPIResponse zPJpxWz(String str, String str2, String str3, String str4, String str5, String str6, PCError pCError) {
        PaymentCombinationAPIResponse jmXmcSi = new PaymentCombinationAPIResponse(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 536870911, null);
        SenderInfo senderInfo = new SenderInfo(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        senderInfo.setName(str);
        senderInfo.setPhoneNumber(str2);
        jmXmcSi.setSenderInfo(senderInfo);
        ReceiverInfo receiverInfo = new ReceiverInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        receiverInfo.setName(str3);
        receiverInfo.setPhoneNumber(str4);
        receiverInfo.setCustId(str5);
        receiverInfo.setMerchantId(str6);
        jmXmcSi.setReceiverInfo(receiverInfo);
        jmXmcSi.setCategory("P2P");
        jmXmcSi.setStatus("SUCCESS");
        jmXmcSi.setRespCode("0000");
        jmXmcSi.setRespMessage("SUCCESS");
        if (pCError != null) {
            if (jmXmcSi.getExtraData() != null) {
                ExtraDataPlugin extraData = jmXmcSi.getExtraData();
                if (extraData != null) {
                    extraData.setCustomError(pCError);
                }
            } else {
                jmXmcSi.setExtraData(new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null));
                ExtraDataPlugin extraData2 = jmXmcSi.getExtraData();
                if (extraData2 != null) {
                    extraData2.setCustomError(pCError);
                }
            }
        }
        ExtraDataPlugin extraData3 = jmXmcSi.getExtraData();
        if (extraData3 == null) {
            extraData3 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
        }
        extraData3.setDisplayName(str3);
        jmXmcSi.setExtraData(extraData3);
        return jmXmcSi;
    }

    public final boolean zgyCN88q(String screenName) {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        JsonElement jsonElement = null;
        try {
            try {
                Gson gsonEszJ2B0a = com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a();
                String strZY0gbzI = UpiGTMLoader.pv6OM().zY0gbzI("mt_ss_access_control");
                Intrinsics.checkNotNullExpressionValue(strZY0gbzI, "getPostTxnSSAccess(...)");
                jsonObject = (JsonObject) gsonEszJ2B0a.fromJson(new Regex("\\s+").replace(strZY0gbzI, " "), JsonObject.class);
            } catch (Exception unused) {
                jsonObject = (JsonObject) com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a().fromJson(new Regex("\\s+").replace("{\"data\":[{\"screen\":\"collect_request_pop_up_hp\",\"value\":\"RESTRICTED\"},{\"screen\":\"upi_automatic_payments\",\"value\":\"RESTRICTED\"},{\"screen\":\"ipo_bid_requests\",\"value\":\"RESTRICTED\"},{\"screen\":\"enter_bank_details\",\"value\":\"RESTRICTED\"},{\"screen\":\"find_ifsc\",\"value\":\"RESTRICTED\"},{\"screen\":\"to_self\",\"value\":\"ALLOWED\"},{\"screen\":\"mandate_enter_amount\",\"value\":\"RESTRICTED\"},{\"screen\":\"collect_post_payment\",\"value\":\"RESTRICTED\"},{\"screen\":\"mt_enter_amount\",\"value\":\"ALLOWED\"}]}", " "), JsonObject.class);
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            jsonObject = null;
        }
        if (jsonObject != null) {
            try {
                jsonElement = jsonObject.get("data");
            } catch (Exception e11) {
                ZKBAd.zDWsfFRp(e11);
                return false;
            }
        }
        Intrinsics.checkNotNull(jsonElement, "null cannot be cast to non-null type com.google.gson.JsonArray");
        JsonArray jsonArray = (JsonArray) jsonElement;
        int size = jsonArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            JsonElement jsonElement2 = jsonArray.get(i10);
            Intrinsics.checkNotNull(jsonElement2, "null cannot be cast to non-null type com.google.gson.JsonObject");
            if (Intrinsics.areEqual(((JsonObject) jsonElement2).get("screen").getAsString(), screenName)) {
                JsonElement jsonElement3 = jsonArray.get(i10);
                Intrinsics.checkNotNull(jsonElement3, "null cannot be cast to non-null type com.google.gson.JsonObject");
                if (Intrinsics.areEqual(((JsonObject) jsonElement3).get("value").getAsString(), "RESTRICTED")) {
                    return true;
                }
            }
        }
        return false;
    }

    public final double zlPyDfl(String str) {
        int i10;
        if (str != null && !StringsKt.isBlank(str)) {
            String strUYRSwDm = VVpVRy.uYRSwDm(str != null ? StringsKt.trim((CharSequence) str).toString() : null);
            if (ZTkvew3.hOK23P5(strUYRSwDm)) {
                Intrinsics.checkNotNull(strUYRSwDm);
                return Double.parseDouble(strUYRSwDm);
            }
            try {
                Intrinsics.checkNotNull(strUYRSwDm);
                Intrinsics.checkNotNull(strUYRSwDm);
                int length = strUYRSwDm.length();
                int i11 = 0;
                while (true) {
                    i10 = -1;
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    }
                    if (Character.isDigit(strUYRSwDm.charAt(i11))) {
                        break;
                    }
                    i11++;
                }
                Intrinsics.checkNotNull(strUYRSwDm);
                int length2 = strUYRSwDm.length() - 1;
                if (length2 >= 0) {
                    while (true) {
                        int i12 = length2 - 1;
                        if (Character.isDigit(strUYRSwDm.charAt(length2))) {
                            i10 = length2;
                            break;
                        }
                        if (i12 < 0) {
                            break;
                        }
                        length2 = i12;
                    }
                }
                String strSubstring = strUYRSwDm.substring(i11, i10 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                StringBuilder sb2 = new StringBuilder();
                int length3 = strSubstring.length();
                for (int i13 = 0; i13 < length3; i13++) {
                    char cCharAt = strSubstring.charAt(i13);
                    if (Character.isDigit(cCharAt) || cCharAt == '.') {
                        sb2.append(cCharAt);
                    }
                }
                String string = sb2.toString();
                if (string != null && !StringsKt.isBlank(string) && ZTkvew3.hOK23P5(string)) {
                    return Double.parseDouble(string);
                }
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
        return 0.0d;
    }

    public final AAnYcst c1pvtY(String str) {
        Intrinsics.checkNotNullParameter(str, DxFIWmn.SvHgY);
        return (AAnYcst) MY3jR.eszJ2B0a.eszJ2B0a().get(str);
    }
}
