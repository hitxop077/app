package net.one97.paytm.pluginupi.common.repository;

import Ij.UpiAvailabilityRespDetails;
import Ij.UpiMultiPspAvailabilityModel;
import Jq.nWf.npHpAFFKC;
import Qj.U080F;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.exoplayer2.OTtpwH;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.IMpOqqn;
import net.one97.paytm.pluginupi.common.model.ListKeyServiceData;
import net.one97.paytm.pluginupi.common.model.UpiPluginListKeysResponse;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UjGBKKw;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.lite.XVd5q;
import net.one97.storefront.utils.GAUtil;
import p688wj.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements net.one97.paytm.pluginupi.common.repository.MY3jR {
    public static final MY3jR q1ORKN = new MY3jR(null);
    public static final int uTIfLNK0 = 8;
    public static volatile N1vNRFSd uYRSwDm;
    public final net.one97.paytm.pluginupi.common.repository.local.N1vNRFSd aXYSYCVY;
    public net.one97.paytm.pluginupi.common.model.SFMiYa dUI84;
    public p539rk.W7Cnq5 eLbhX59K;
    public final U080F eszJ2B0a;
    public final AtomicBoolean ivfTYNl;
    public ExecutorService oZ7qYn;
    public boolean osx7Pl0E;
    public final CopyOnWriteArrayList qLLw0g;
    public Handler rjljd6i;
    public final List zDWsfFRp;
    public boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH aXYSYCVY;

        public AAnYcst(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
            this.aXYSYCVY = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            N1vNRFSd.this.pGHyP(false);
            N1vNRFSd.this.dUI84 = sFMiYa;
            if (UpiGTMLoader.pv6OM().dqdxF() && sFMiYa != null) {
                UpiUtilsKT.eszJ2B0a.oG3PNj(sFMiYa);
            }
            if (N1vNRFSd.this.qLLw0g.isEmpty()) {
                net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.aXYSYCVY;
                if (jqavh != null) {
                    jqavh.eszJ2B0a(sFMiYa);
                }
            } else {
                Iterator it2 = N1vNRFSd.this.qLLw0g.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    ((net.one97.paytm.pluginupi.common.repository.JQAVH) it2.next()).eszJ2B0a(N1vNRFSd.this.dUI84);
                }
                N1vNRFSd.this.qLLw0g.clear();
            }
            if (sFMiYa != null) {
                N1vNRFSd.this.cn2fu(sFMiYa);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (N1vNRFSd.this.zlPyDfl()) {
                N1vNRFSd.this.dUI84 = null;
            }
            if (N1vNRFSd.this.qLLw0g.isEmpty()) {
                net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.aXYSYCVY;
                if (jqavh != null) {
                    jqavh.onError(n1vNRFSd);
                    return;
                }
                return;
            }
            Iterator it2 = N1vNRFSd.this.qLLw0g.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                ((net.one97.paytm.pluginupi.common.repository.JQAVH) it2.next()).onError(n1vNRFSd);
                if (n1vNRFSd != null) {
                    n1vNRFSd.getmErrorCode();
                }
                if (n1vNRFSd != null) {
                    n1vNRFSd.getAlertMessage();
                }
            }
            N1vNRFSd.this.qLLw0g.clear();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Bv3FS implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH aXYSYCVY;

        public Bv3FS(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
            this.aXYSYCVY = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            List<String> listEmptyList;
            List<String> listEmptyList2;
            List<String> listEmptyList3;
            Boolean upiCircleSecondaryUser;
            Boolean upiCircleVpaExists;
            Boolean shouldShowInterstitial;
            O0DWnU.eszJ2B0a("UPI_AVAIL", "UpiPluginCommonRepository:: getUpiAvailability:: onSuccess");
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
            Context applicationContext = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.getApplicationContext() : null;
            UpiMultiPspAvailabilityModel aAnYcst = (UpiMultiPspAvailabilityModel) sFMiYa;
            if (aAnYcst != null) {
                boolean zBooleanValue = false;
                if (StringsKt.equals("success", aAnYcst.getStatus(), true)) {
                    if (aAnYcst != null) {
                        aAnYcst.toString();
                    }
                    O0DWnU.eszJ2B0a("UPI_AVAIL", "UpiPluginCommonRepository:: getUpiAvailability:: changing isAvailabilityFetchedFromServer to true");
                    UpiAvailabilityRespDetails response = aAnYcst.getResponse();
                    N1vNRFSd.this.aXYSYCVY.yiLiUsMh(false);
                    N1vNRFSd.this.aXYSYCVY.rrOpSI(true);
                    UjGBKKw ujGBKKwRtsRj = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
                    if (applicationContext != null) {
                        ujGBKKwRtsRj.oZ7qYn(applicationContext, response != null ? response.isUpiUser() : false);
                        ujGBKKwRtsRj.yxejkub(applicationContext, response != null ? response.isBankAccountAdded() : false);
                        ujGBKKwRtsRj.uTIfLNK0(applicationContext, response != null ? response.getMPinSet() : false);
                        if (response == null || (listEmptyList = response.getOnboardedPspName()) == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        ujGBKKwRtsRj.bsO5Vo(applicationContext, listEmptyList);
                        if (response == null || (listEmptyList2 = response.getPrefferedPspList()) == null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        ujGBKKwRtsRj.sMxPLer(applicationContext, listEmptyList2);
                        ujGBKKwRtsRj.rtsRj(applicationContext, response != null ? response.getLiteOnboardEligible() : false);
                        ujGBKKwRtsRj.wtGiK9b(applicationContext, response != null ? response.getCreditBlocked() : false);
                        ujGBKKwRtsRj.eLbhX59K(applicationContext, (response == null || (shouldShowInterstitial = response.getShouldShowInterstitial()) == null) ? false : shouldShowInterstitial.booleanValue());
                        ujGBKKwRtsRj.zDWsfFRp(applicationContext, (response == null || (upiCircleVpaExists = response.getUpiCircleVpaExists()) == null) ? false : upiCircleVpaExists.booleanValue());
                        if (response == null || (listEmptyList3 = response.getUpiCirclePrefferedPspNameList()) == null) {
                            listEmptyList3 = CollectionsKt.emptyList();
                        }
                        ujGBKKwRtsRj.mTWLV(applicationContext, listEmptyList3);
                        if (response != null && (upiCircleSecondaryUser = response.getUpiCircleSecondaryUser()) != null) {
                            zBooleanValue = upiCircleSecondaryUser.booleanValue();
                        }
                        ujGBKKwRtsRj.rJCQt16(applicationContext, zBooleanValue);
                        ujGBKKwRtsRj.oyaOvpOs(applicationContext);
                    }
                } else {
                    N1vNRFSd.this.zPJpxWz = false;
                }
                net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.aXYSYCVY;
                if (jqavh != null) {
                    jqavh.eszJ2B0a(aAnYcst);
                }
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            N1vNRFSd.this.zPJpxWz = false;
            O0DWnU.eszJ2B0a("UPI_AVAIL", "UpiPluginCommonRepository:: getUpiAvailability:: onError");
            net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.aXYSYCVY;
            if (jqavh != null) {
                jqavh.onError(n1vNRFSd);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class LNd998w implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ N1vNRFSd aXYSYCVY;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ net.one97.paytm.pluginupi.common.model.SFMiYa $response;
            int label;
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = n1vNRFSd;
                this.$response = sFMiYa;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$response, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String serviceResponse;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.pluginupi.common.repository.local.N1vNRFSd n1vNRFSd = this.this$0.aXYSYCVY;
                ListKeyServiceData respDetails = ((UpiPluginListKeysResponse) this.$response).getRespDetails();
                if (respDetails == null || (serviceResponse = respDetails.getServiceResponse()) == null) {
                    serviceResponse = "";
                }
                n1vNRFSd.sgXstV(serviceResponse);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public LNd998w(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = jqavh;
            this.aXYSYCVY = n1vNRFSd;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                this.eszJ2B0a.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
                return;
            }
            UpiPluginListKeysResponse aXWzg4r = (UpiPluginListKeysResponse) sFMiYa;
            if (!StringsKt.equals("0", aXWzg4r.getRespCode(), true)) {
                this.eszJ2B0a.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
                return;
            }
            ListKeyServiceData respDetails = aXWzg4r.getRespDetails();
            if ((respDetails != null ? respDetails.getServiceResponse() : null) == null) {
                this.eszJ2B0a.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
                return;
            }
            try {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new MY3jR(this.aXYSYCVY, sFMiYa, null), 3, null);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Lx1jI implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH aXYSYCVY;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Gj.AAnYcst {
            public final /* synthetic */ N1vNRFSd aXYSYCVY;
            public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH eLbhX59K;
            public final /* synthetic */ net.one97.paytm.pluginupi.common.model.SFMiYa eszJ2B0a;

            public MY3jR(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa, N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
                this.eszJ2B0a = sFMiYa;
                this.aXYSYCVY = n1vNRFSd;
                this.eLbhX59K = jqavh;
            }

            @Override // Gj.AAnYcst
            public void aXYSYCVY(String challenge) {
                Intrinsics.checkNotNullParameter(challenge, "challenge");
                O0DWnU.eszJ2B0a("CL_LIB", "onChallengeReceived");
            }

            @Override // Gj.AAnYcst
            public void eszJ2B0a(boolean z10) {
                O0DWnU.eszJ2B0a("CL_LIB", "onAppRegistered : " + z10);
                if (z10) {
                    O0DWnU.eszJ2B0a("CL_LIB", "New Token generated :: " + ((IMpOqqn) this.eszJ2B0a).getUpiToken());
                    this.aXYSYCVY.aXYSYCVY.ydGaB1bU(((IMpOqqn) this.eszJ2B0a).getUpiToken());
                    if (UpiGTMLoader.pv6OM().pVONR3()) {
                        this.aXYSYCVY.ajI4U(this.eszJ2B0a);
                        return;
                    } else {
                        this.eLbhX59K.eszJ2B0a(this.eszJ2B0a);
                        return;
                    }
                }
                O0DWnU.eszJ2B0a("CL_LIB", "Retry Disable");
                O0DWnU.eszJ2B0a("CL_LIB", "getTokenNetworkCall - Token generation failed");
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd.setAlertMessage("App registration with CL failed");
                n1vNRFSd.setUrl("get-token");
                n1vNRFSd.setmErrorCode(XVd5q.eszJ2B0a.cn2fu());
                if (UpiGTMLoader.pv6OM().pVONR3()) {
                    this.aXYSYCVY.e13FQ6(n1vNRFSd);
                } else {
                    this.eLbhX59K.onError(n1vNRFSd);
                }
            }
        }

        public Lx1jI(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
            this.aXYSYCVY = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            O0DWnU.eszJ2B0a("CL_LIB", "Get Token Called : onError");
            if (UpiGTMLoader.pv6OM().pVONR3()) {
                N1vNRFSd.this.e13FQ6(n1vNRFSd);
            } else {
                this.aXYSYCVY.onError(n1vNRFSd);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            O0DWnU.eszJ2B0a("CL_LIB", npHpAFFKC.iNBDYebP);
            if (sFMiYa instanceof IMpOqqn) {
                O0DWnU.eszJ2B0a("CL_LIB", "registerAppWithCommonLibrary");
                N1vNRFSd.this.aXYSYCVY.d3penA(new MY3jR(sFMiYa, N1vNRFSd.this, this.aXYSYCVY), N1vNRFSd.this.eLbhX59K, ((IMpOqqn) sFMiYa).getUpiToken());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ N1vNRFSd eLbhX59K(MY3jR mY3jR, Context context, p539rk.W7Cnq5 w7Cnq5, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                w7Cnq5 = null;
            }
            return mY3jR.aXYSYCVY(context, w7Cnq5);
        }

        public final N1vNRFSd aXYSYCVY(Context context, p539rk.W7Cnq5 w7Cnq5) {
            N1vNRFSd n1vNRFSd;
            Intrinsics.checkNotNullParameter(context, "context");
            N1vNRFSd n1vNRFSd2 = N1vNRFSd.uYRSwDm;
            if (n1vNRFSd2 != null) {
                return n1vNRFSd2;
            }
            synchronized (this) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    n1vNRFSd = N1vNRFSd.uYRSwDm;
                    if (n1vNRFSd == null) {
                        U080F.MY3jR mY3jR = U080F.oZ7qYn;
                        Intrinsics.checkNotNull(applicationContext);
                        n1vNRFSd = new N1vNRFSd(mY3jR.eszJ2B0a(applicationContext), net.one97.paytm.pluginupi.common.repository.local.N1vNRFSd.eLbhX59K.eszJ2B0a(applicationContext), null);
                        if (w7Cnq5 == null) {
                            n1vNRFSd.dhljW(context);
                        } else {
                            n1vNRFSd.eLbhX59K = w7Cnq5;
                        }
                        N1vNRFSd.uYRSwDm = n1vNRFSd;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return n1vNRFSd;
        }

        public final N1vNRFSd eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return eLbhX59K(this, context, null, 2, null);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.repository.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C1874N1vNRFSd implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH zDWsfFRp;

        public C1874N1vNRFSd(Context context, String str, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str2) {
            this.aXYSYCVY = context;
            this.eLbhX59K = str;
            this.zDWsfFRp = jqavh;
            this.ivfTYNl = str2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            String serviceResponse;
            if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                N1vNRFSd.yiLiUsMh(this.aXYSYCVY, this.eLbhX59K, this.ivfTYNl, this.zDWsfFRp, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), "wrong_model");
                return;
            }
            UpiPluginListKeysResponse aXWzg4r = (UpiPluginListKeysResponse) sFMiYa;
            String str = "";
            if (!StringsKt.equals("0", aXWzg4r.getRespCode(), true)) {
                Context context = this.aXYSYCVY;
                String str2 = this.eLbhX59K;
                String str3 = this.ivfTYNl;
                net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.zDWsfFRp;
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                String respCode = aXWzg4r.getRespCode();
                N1vNRFSd.yiLiUsMh(context, str2, str3, jqavh, n1vNRFSd, respCode == null ? "" : respCode);
                return;
            }
            ListKeyServiceData respDetails = aXWzg4r.getRespDetails();
            if ((respDetails != null ? respDetails.getServiceResponse() : null) == null) {
                N1vNRFSd.yiLiUsMh(this.aXYSYCVY, this.eLbhX59K, this.ivfTYNl, this.zDWsfFRp, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), "invalid_body");
                return;
            }
            net.one97.paytm.pluginupi.common.repository.local.N1vNRFSd.oZ7qYn(N1vNRFSd.this.aXYSYCVY, false, null, 3, null);
            try {
                net.one97.paytm.pluginupi.common.repository.local.N1vNRFSd n1vNRFSd2 = N1vNRFSd.this.aXYSYCVY;
                ListKeyServiceData respDetails2 = ((UpiPluginListKeysResponse) sFMiYa).getRespDetails();
                if (respDetails2 != null && (serviceResponse = respDetails2.getServiceResponse()) != null) {
                    str = serviceResponse;
                }
                n1vNRFSd2.sgXstV(str);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
                Context context2 = this.aXYSYCVY;
                if (context2 != null) {
                    O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                    p688wj.HicDZW hicDZW = p688wj.HicDZW.LOCAL;
                    p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.Error;
                    p688wj.N1vNRFSd n1vNRFSd3 = p688wj.N1vNRFSd.FAIL;
                    String message = e10.getMessage();
                    if (message == null) {
                        message = e10.getClass().getSimpleName();
                    }
                    o5z56vt6.eLbhX59K(context2, hicDZW, gU39Hcg, "UpiPluginCommonRepository#saveListKeysResponse", n1vNRFSd3, new p688wj.Lx1jI("saveListKeysResponse", message), null);
                }
            }
            p746yj.MY3jR.aXYSYCVY(p746yj.MY3jR.eszJ2B0a, this.aXYSYCVY, "SUCCESS", "api_success", this.eLbhX59K, null, 16, null);
            this.zDWsfFRp.eszJ2B0a(sFMiYa);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0016 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:14:0x0018  */
        /* JADX WARN: Code duplicated, block: B:16:0x0026  */
        /* JADX WARN: Code duplicated, block: B:18:0x0029  */
        /* JADX WARN: Code duplicated, block: B:19:0x002e  */
        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String string;
            Integer num;
            if (n1vNRFSd != null && (string = n1vNRFSd.getmErrorCode()) != null) {
                if (StringsKt.isBlank(string)) {
                    string = null;
                }
                if (string == null) {
                    if (n1vNRFSd != null) {
                        Integer numValueOf = Integer.valueOf(n1vNRFSd.getStatusCode());
                        if (numValueOf.intValue() != 0) {
                        }
                        if (num != null) {
                            string = num.toString();
                        } else {
                            string = "";
                        }
                    } else {
                        string = "";
                    }
                }
            } else if (n1vNRFSd != null) {
                Integer numValueOf2 = Integer.valueOf(n1vNRFSd.getStatusCode());
                num = numValueOf2.intValue() != 0 ? numValueOf2 : null;
                if (num != null) {
                    string = num.toString();
                } else {
                    string = "";
                }
            } else {
                string = "";
            }
            N1vNRFSd.yiLiUsMh(this.aXYSYCVY, this.eLbhX59K, this.ivfTYNl, this.zDWsfFRp, n1vNRFSd, string);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RFQ3AA8 implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH aXYSYCVY;

        public RFQ3AA8(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
            this.aXYSYCVY = jqavh;
        }

        public static final void eLbhX59K(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            O0DWnU.eszJ2B0a("UPI_PROFILE", "[Profile] Returned from Pref");
            if (jqavh != null) {
                jqavh.eszJ2B0a(sFMiYa);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(final net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            Handler handler = N1vNRFSd.this.rjljd6i;
            final net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.aXYSYCVY;
            handler.post(new Runnable() { // from class: net.one97.paytm.pluginupi.common.repository.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    N1vNRFSd.RFQ3AA8.eLbhX59K(jqavh, sFMiYa);
                }
            });
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            O0DWnU.eszJ2B0a("UPI_PROFILE", "[Profile] Returned from Pref in error");
            net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.aXYSYCVY;
            if (jqavh != null) {
                jqavh.onError(n1vNRFSd);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class VVpVRy implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH aXYSYCVY;

        public VVpVRy(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
            this.aXYSYCVY = jqavh;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void eLbhX59K(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (jqavh != null) {
                jqavh.eszJ2B0a(sFMiYa);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(final net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            Handler handler = N1vNRFSd.this.rjljd6i;
            final net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.aXYSYCVY;
            handler.post(new Runnable() { // from class: net.one97.paytm.pluginupi.common.repository.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    N1vNRFSd.VVpVRy.eLbhX59K(jqavh, sFMiYa);
                }
            });
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.aXYSYCVY;
            if (jqavh != null) {
                jqavh.onError(n1vNRFSd);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class XbU7b implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH eszJ2B0a;

        public XbU7b(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
            this.eszJ2B0a = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            Objects.toString(sFMiYa);
            net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.eszJ2B0a;
            if (jqavh != null) {
                jqavh.eszJ2B0a(sFMiYa);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.eszJ2B0a;
            if (jqavh != null) {
                jqavh.onError(n1vNRFSd);
            }
        }
    }

    public /* synthetic */ N1vNRFSd(U080F u080f, net.one97.paytm.pluginupi.common.repository.local.N1vNRFSd n1vNRFSd, DefaultConstructorMarker defaultConstructorMarker) {
        this(u080f, n1vNRFSd);
    }

    public static final void oqgjooY(N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
        n1vNRFSd.aXYSYCVY.mK94T(n1vNRFSd.new VVpVRy(jqavh));
    }

    public static final Boolean qCP0O(N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
        return Boolean.valueOf(n1vNRFSd.supclA(sFMiYa));
    }

    public static final void ydGaB1bU(N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
        n1vNRFSd.aXYSYCVY.mK94T(n1vNRFSd.new RFQ3AA8(jqavh));
    }

    public static final void yiLiUsMh(Context context, String str, String str2, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str3) {
        p746yj.MY3jR mY3jR = p746yj.MY3jR.eszJ2B0a;
        mY3jR.eszJ2B0a(context, "FAILED_FROM_SERVER", GAUtil.API_FAILURE, str, str3);
        if (!UpiGTMLoader.pv6OM().d1Kf5()) {
            mY3jR.eszJ2B0a(context, "FAILED_FROM_SERVER", "blocking_error", str, str3);
            jqavh.onError(n1vNRFSd);
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            mY3jR.eszJ2B0a(context, "FAILED_FROM_SERVER", "non_blocking_no_cache", str, str3);
            jqavh.onError(n1vNRFSd);
            return;
        }
        mY3jR.eszJ2B0a(context, "SUCCESS", "non_blocking_cache_fallback", str, str3);
        UpiPluginListKeysResponse aXWzg4r = new UpiPluginListKeysResponse(null, null, null, null, 15, null);
        ListKeyServiceData rfq3aa8 = new ListKeyServiceData(null, 1, 0 == true ? 1 : 0);
        rfq3aa8.setServiceResponse(str2);
        aXWzg4r.setRespDetails(rfq3aa8);
        aXWzg4r.setRespCode("0");
        aXWzg4r.setStatus("success");
        jqavh.eszJ2B0a(aXWzg4r);
    }

    public final net.one97.paytm.pluginupi.common.model.SFMiYa aNB31q() {
        return this.aXYSYCVY.eImdmIyv();
    }

    @Override // net.one97.paytm.pluginupi.common.repository.MY3jR
    public boolean aXYSYCVY() {
        return this.aXYSYCVY.z3luKc();
    }

    public final void ajI4U(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
        O0DWnU.eszJ2B0a("CL_LIB", "callbacks size in success :: " + this.zDWsfFRp.size());
        ArrayList arrayList = new ArrayList(this.zDWsfFRp);
        this.zDWsfFRp.clear();
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            try {
                ((net.one97.paytm.pluginupi.common.repository.JQAVH) next).eszJ2B0a(sFMiYa);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
        O0DWnU.eszJ2B0a("CL_LIB", "callbacks size in success :: " + this.zDWsfFRp.size());
        this.ivfTYNl.set(false);
    }

    public final void akPTh9t(String str, String str2, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str3, String str4, String str5) {
        if (!this.zDWsfFRp.contains(jqavh)) {
            this.zDWsfFRp.add(jqavh);
        }
        O0DWnU.eszJ2B0a("CL_LIB", "getTokenNetworkCall - Get Token Called");
        this.aXYSYCVY.rjljd6i();
        this.eszJ2B0a.nyeBEo(str, str2, new Lx1jI(jqavh), str3, str4, str5);
    }

    public final void asrpyB(boolean z10) {
        this.aXYSYCVY.hOK23P5(z10);
    }

    public final void ax4dV(boolean z10) {
        this.aXYSYCVY.rrOpSI(z10);
    }

    public final boolean baBvqf() {
        return this.zPJpxWz;
    }

    public final String bzHsCEa() {
        this.aXYSYCVY.n84TFkA9();
        return this.aXYSYCVY.n84TFkA9();
    }

    public final void cNOKsX(int i10) {
        this.aXYSYCVY.kOOHmYh(i10);
    }

    public final void ceTXybVl() {
        this.aXYSYCVY.zPJpxWz();
    }

    public final Future cn2fu(final net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
        return this.oZ7qYn.submit(new Callable() { // from class: net.one97.paytm.pluginupi.common.repository.RFQ3AA8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return N1vNRFSd.qCP0O(this.njNibPNp, sFMiYa);
            }
        });
    }

    public final void d3penA(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2) {
        String string;
        Context applicationContext;
        Resources resources;
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
        if (p497q7.LNd998w.iQPti(rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.getApplicationContext() : null)) {
            if (jqavh != null) {
                this.qLLw0g.add(jqavh);
            }
            this.eszJ2B0a.myMyVU(new AAnYcst(jqavh), str, str2);
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setStatusCode(401);
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E2 = mY3jR.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E2 == null || (applicationContext = rfq3aa8Osx7Pl0E2.getApplicationContext()) == null || (resources = applicationContext.getResources()) == null || (string = resources.getString(p363lp.GU39Hcg.upi_plugin_user_not_signed_in)) == null) {
            string = "User is not signed in";
        }
        n1vNRFSd.setAlertMessage(string);
        if (jqavh != null) {
            jqavh.onError(n1vNRFSd);
        }
    }

    @Override // net.one97.paytm.pluginupi.common.repository.MY3jR
    public void dUI84() {
        this.osx7Pl0E = true;
    }

    public final void dhljW(Context context) {
        this.eLbhX59K = p539rk.W7Cnq5.rJCQt16(context, new SFMiYa());
    }

    public final void e13FQ6(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        O0DWnU.eszJ2B0a("CL_LIB", "callbacks size in error :: " + this.zDWsfFRp.size());
        ArrayList arrayList = new ArrayList(this.zDWsfFRp);
        this.zDWsfFRp.clear();
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            try {
                ((net.one97.paytm.pluginupi.common.repository.JQAVH) next).onError(n1vNRFSd);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
        O0DWnU.eszJ2B0a("CL_LIB", "callbacks size in error :: " + this.zDWsfFRp.size());
        this.ivfTYNl.set(false);
    }

    @Override // net.one97.paytm.pluginupi.common.repository.MY3jR
    public void eLbhX59K(boolean z10) {
        this.aXYSYCVY.akPTh9t(z10);
    }

    public void egsKh() {
        this.aXYSYCVY.dUI84(true, "clearClTrustCache");
        this.aXYSYCVY.rjljd6i();
    }

    public final int f4bPf() {
        return this.aXYSYCVY.qLLw0g();
    }

    public final void fIz14cTt(Gj.AAnYcst aAnYcst, p539rk.W7Cnq5 w7Cnq5, String str) {
        O0DWnU.eszJ2B0a("CL_LIB", "Get Challenge Called");
        this.aXYSYCVY.uTIfLNK0(aAnYcst, w7Cnq5, str);
    }

    public void gOqrBax(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2, String str3) {
        this.eszJ2B0a.c1pvtY(new XbU7b(jqavh), str, str2, str3);
    }

    public final boolean gbFHS2() {
        return this.aXYSYCVY.egsKh();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0023 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0025  */
    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    public final void hOK23P5(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2, String str3) {
        String str4;
        String strOyaOvpOs = this.aXYSYCVY.oyaOvpOs();
        String str5 = strOyaOvpOs == null ? "" : strOyaOvpOs;
        String str6 = null;
        byte b10 = 0;
        if (str2 != null) {
            String str7 = !StringsKt.isBlank(str2) ? str2 : null;
            if (str7 != null) {
                str4 = str7;
            } else if (str == null) {
                str4 = "";
            } else {
                str4 = str;
            }
        } else if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        Context applicationContext = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.getApplicationContext() : null;
        boolean zIsEmpty = TextUtils.isEmpty(str5);
        int i10 = 1;
        boolean z10 = !zIsEmpty && this.aXYSYCVY.gA0EO();
        if (zIsEmpty || z10) {
            p746yj.MY3jR.aXYSYCVY(p746yj.MY3jR.eszJ2B0a, applicationContext, "CACHE_READ_FAILED", zIsEmpty ? "empty_list_key_in_cache" : "list_key_expired", str4, null, 16, null);
            this.eszJ2B0a.n84TFkA9(new C1874N1vNRFSd(applicationContext, str4, jqavh, str5), str, str3);
            return;
        }
        p746yj.MY3jR.aXYSYCVY(p746yj.MY3jR.eszJ2B0a, applicationContext, "SUCCESS", "cache_hit", str4, null, 16, null);
        UpiPluginListKeysResponse aXWzg4r = new UpiPluginListKeysResponse(null, null, null, null, 15, null);
        ListKeyServiceData rfq3aa8 = new ListKeyServiceData(str6, i10, b10 == true ? 1 : 0);
        rfq3aa8.setServiceResponse(str5);
        aXWzg4r.setRespDetails(rfq3aa8);
        aXWzg4r.setRespCode("0");
        aXWzg4r.setStatus("success");
        jqavh.eszJ2B0a(aXWzg4r);
    }

    public boolean htsFy() {
        return this.aXYSYCVY.wtGiK9b();
    }

    public final void iQPti(int i10) {
        this.aXYSYCVY.sVizei(i10);
    }

    public final int jNLC3lHE() {
        return this.aXYSYCVY.bsO5Vo();
    }

    public final void k1RnCK1W(String str) {
        this.aXYSYCVY.gOqrBax(str);
    }

    public final long kOOHmYh() {
        return this.aXYSYCVY.sMxPLer();
    }

    public final boolean m7KrVcu() {
        this.aXYSYCVY.jAM6dcNA();
        return this.aXYSYCVY.jAM6dcNA();
    }

    public final int myMyVU() {
        return this.aXYSYCVY.q1ORKN();
    }

    public final boolean oFBLnx7() {
        this.aXYSYCVY.fk0tr();
        return this.aXYSYCVY.fk0tr();
    }

    @Override // net.one97.paytm.pluginupi.common.repository.MY3jR
    public void oZ7qYn(final net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2) {
        Context applicationContext;
        Boolean bool;
        Boolean boolValueOf;
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
        Context applicationContext2 = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.getApplicationContext() : null;
        if (applicationContext2 != null) {
            ECK8f eCK8f = ECK8f.eszJ2B0a;
            boolean zZDWsfFRp = eCK8f.zDWsfFRp(applicationContext2, "profile_availability_gate_v2");
            boolean zZDWsfFRp2 = eCK8f.zDWsfFRp(applicationContext2, "profile_availability_gate_block_unknown");
            boolean zPXVfQS = pXVfQS();
            if (zPXVfQS) {
                UjGBKKw ujGBKKwRtsRj = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
                Boolean boolValueOf2 = Boolean.valueOf(ujGBKKwRtsRj.eImdmIyv(applicationContext2));
                boolValueOf = Boolean.valueOf(ujGBKKwRtsRj.n84TFkA9(applicationContext2));
                bool = boolValueOf2;
            } else {
                bool = null;
                boolValueOf = null;
            }
            Boolean bool2 = Boolean.TRUE;
            boolean z10 = zZDWsfFRp && ((zPXVfQS && !(Intrinsics.areEqual(bool, bool2) || Intrinsics.areEqual(boolValueOf, bool2))) || (!zPXVfQS && zZDWsfFRp2));
            if (zZDWsfFRp) {
                p746yj.AAnYcst.eszJ2B0a.eszJ2B0a(applicationContext2, str2, str, zZDWsfFRp, zZDWsfFRp2, bool, boolValueOf, !z10);
            }
            if (z10) {
                if (jqavh != null) {
                    jqavh.onError(z3luKc(applicationContext2));
                    return;
                }
                return;
            }
        }
        if (this.osx7Pl0E || (this.dUI84 == null && !this.aXYSYCVY.egsKh())) {
            d3penA(jqavh, str, str2);
            return;
        }
        if (this.dUI84 == null && this.aXYSYCVY.egsKh()) {
            this.oZ7qYn.execute(new Runnable() { // from class: net.one97.paytm.pluginupi.common.repository.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    N1vNRFSd.oqgjooY(this.njNibPNp, jqavh);
                }
            });
            d3penA(null, str, str2);
            return;
        }
        net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa = this.dUI84;
        if (sFMiYa != null) {
            if (jqavh != null) {
                jqavh.eszJ2B0a(sFMiYa);
                return;
            }
            return;
        }
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E2 = mY3jR.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E2 != null && (applicationContext = rfq3aa8Osx7Pl0E2.getApplicationContext()) != null) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            p688wj.HicDZW hicDZW = p688wj.HicDZW.LOCAL;
            p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.Error;
            p688wj.N1vNRFSd n1vNRFSd = p688wj.N1vNRFSd.FAIL;
            boolean z11 = this.dUI84 == null;
            o5z56vt6.eLbhX59K(applicationContext, hicDZW, gU39Hcg, "UpiPluginCommonRepository#getUpiProfileDetails", n1vNRFSd, new p688wj.Lx1jI("UpiPluginCommonRepository#getUpiProfileDetails", "Else case occurred isCacheDirty :false, mUpiProfileCachedModel:" + z11 + ", isProfilePresentInPref: " + this.aXYSYCVY.egsKh()), null);
        }
        d3penA(jqavh, str, str2);
    }

    @Override // net.one97.paytm.pluginupi.common.repository.MY3jR
    public boolean osx7Pl0E() {
        return this.aXYSYCVY.jdF33N();
    }

    public final void pGHyP(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public final void pIeOLUO0(int i10, long j10) {
        this.aXYSYCVY.jNLC3lHE(i10, j10);
    }

    public final boolean pXVfQS() {
        return this.aXYSYCVY.rJCQt16();
    }

    @Override // net.one97.paytm.pluginupi.common.repository.MY3jR
    public void q1ORKN(boolean z10) {
        this.aXYSYCVY.wZvYQ(z10);
    }

    @Override // net.one97.paytm.pluginupi.common.repository.MY3jR
    public void qLLw0g(boolean z10) {
        this.aXYSYCVY.bzHsCEa(z10);
    }

    public final void rCZ0V(boolean z10) {
        this.zPJpxWz = z10;
    }

    @Override // net.one97.paytm.pluginupi.common.repository.MY3jR
    public void rjljd6i(net.one97.paytm.pluginupi.common.repository.JQAVH callback, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        Context applicationContext = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.getApplicationContext() : null;
        if (applicationContext == null || !UpiGTMLoader.pv6OM().neHFWC(applicationContext)) {
            rrOpSI(callback, str, str2, str3);
        } else {
            hOK23P5(callback, str, str2, str3);
        }
    }

    public final void rrOpSI(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2, String str3) {
        String strOyaOvpOs = this.aXYSYCVY.oyaOvpOs();
        if (strOyaOvpOs == null) {
            strOyaOvpOs = "";
        }
        if (TextUtils.isEmpty(strOyaOvpOs)) {
            this.eszJ2B0a.n84TFkA9(new LNd998w(jqavh, this), str, str3);
            return;
        }
        UpiPluginListKeysResponse aXWzg4r = new UpiPluginListKeysResponse(null, null, null, null, 15, null);
        ListKeyServiceData rfq3aa8 = new ListKeyServiceData(null, 1, 0 == true ? 1 : 0);
        rfq3aa8.setServiceResponse(strOyaOvpOs);
        aXWzg4r.setRespDetails(rfq3aa8);
        aXWzg4r.setRespCode("0");
        aXWzg4r.setStatus("success");
        jqavh.eszJ2B0a(aXWzg4r);
    }

    public final int sVizei() {
        return this.aXYSYCVY.mTWLV();
    }

    public void sgXstV(final net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
        if (this.dUI84 != null) {
            O0DWnU.eszJ2B0a("UPI_PROFILE", "[Profile] sending cached profile model");
            if (jqavh != null) {
                jqavh.eszJ2B0a(this.dUI84);
                return;
            }
            return;
        }
        if (this.aXYSYCVY.egsKh()) {
            O0DWnU.eszJ2B0a("UPI_PROFILE", "[Profile] sending pref profile model");
            this.oZ7qYn.execute(new Runnable() { // from class: net.one97.paytm.pluginupi.common.repository.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    N1vNRFSd.ydGaB1bU(this.njNibPNp, jqavh);
                }
            });
        } else {
            O0DWnU.eszJ2B0a("UPI_PROFILE", "[Profile] sending null model in case no cached response found");
            if (jqavh != null) {
                jqavh.onError(null);
            }
        }
    }

    public final boolean supclA(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
        return this.aXYSYCVY.aNB31q(sFMiYa);
    }

    @Override // net.one97.paytm.pluginupi.common.repository.MY3jR
    public void uTIfLNK0(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2) {
        Context applicationContext;
        Resources resources;
        O0DWnU.eszJ2B0a("UPI_AVAIL", "UpiPluginCommonRepository:: getUpiAvailability:: isAvailabilityFetchedFromServer Pref = " + this.aXYSYCVY.rJCQt16());
        O0DWnU.eszJ2B0a("UPI_AVAIL", "UpiPluginCommonRepository:: getUpiAvailability:: isAvailabilityFetchedFromServer Local = " + this.zPJpxWz);
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
        if (p497q7.LNd998w.iQPti(rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.getApplicationContext() : null)) {
            if (!this.aXYSYCVY.rJCQt16()) {
                asrpyB(true);
            }
            this.zPJpxWz = true;
            this.eszJ2B0a.ceTXybVl(new Bv3FS(jqavh), str, str2);
            return;
        }
        O0DWnU.eszJ2B0a("UPI_AVAIL", "UpiPluginCommonRepository:: getUpiAvailability:: onError with User not signed in");
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setStatusCode(401);
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E2 = mY3jR.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E2 != null && (applicationContext = rfq3aa8Osx7Pl0E2.getApplicationContext()) != null && (resources = applicationContext.getResources()) != null) {
            resources.getString(p363lp.GU39Hcg.upi_plugin_user_not_signed_in);
        }
        if (jqavh != null) {
            jqavh.onError(n1vNRFSd);
        }
    }

    public final int wZvYQ() {
        return this.aXYSYCVY.c1pvtY();
    }

    public final void yRhi0ouT(int i10) {
        this.aXYSYCVY.fIz14cTt(i10);
    }

    @Override // net.one97.paytm.pluginupi.common.repository.MY3jR
    public void yxejkub(net.one97.paytm.pluginupi.common.repository.JQAVH callback, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!UpiGTMLoader.pv6OM().pVONR3()) {
            String strETQUrp = this.aXYSYCVY.eTQUrp();
            if (strETQUrp == null || strETQUrp.length() == 0) {
                fIz14cTt(new HicDZW("initial", callback, str, str2, str3), this.eLbhX59K, "initial");
                return;
            }
            boolean zCeTXybVl = this.aXYSYCVY.ceTXybVl();
            O0DWnU.eszJ2B0a("CL_LIB", "isTokenExpired " + zCeTXybVl);
            if (zCeTXybVl) {
                fIz14cTt(new JQAVH("initial", callback, str, str2, str3), this.eLbhX59K, "initial");
                return;
            }
            IMpOqqn iMpOqqn = new IMpOqqn();
            iMpOqqn.setUpiToken(strETQUrp);
            callback.eszJ2B0a(iMpOqqn);
            O0DWnU.eszJ2B0a("CL_LIB", "upiToken " + strETQUrp);
            return;
        }
        String strETQUrp2 = this.aXYSYCVY.eTQUrp();
        this.zDWsfFRp.add(callback);
        if (strETQUrp2 == null || strETQUrp2.length() == 0) {
            if (this.ivfTYNl.compareAndSet(false, true)) {
                fIz14cTt(new W7Cnq5("initial", callback, str, str2, str3), this.eLbhX59K, "initial");
                return;
            }
            return;
        }
        boolean zCeTXybVl2 = this.aXYSYCVY.ceTXybVl();
        O0DWnU.eszJ2B0a("CL_LIB", "isTokenExpired " + zCeTXybVl2);
        if (zCeTXybVl2) {
            if (this.ivfTYNl.compareAndSet(false, true)) {
                fIz14cTt(new GU39Hcg("initial", callback, str, str2, str3), this.eLbhX59K, "initial");
                return;
            }
            return;
        }
        IMpOqqn iMpOqqn2 = new IMpOqqn();
        iMpOqqn2.setUpiToken(strETQUrp2);
        ajI4U(iMpOqqn2);
        O0DWnU.eszJ2B0a("CL_LIB", "upiToken " + strETQUrp2);
    }

    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd z3luKc(Context context) {
        String string;
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setStatusCode(OTtpwH.ERROR_CODE_DECODER_INIT_FAILED);
        Resources resources = context.getResources();
        if (resources == null || (string = resources.getString(p363lp.GU39Hcg.upi_plugin_profile_not_eligible)) == null) {
            string = "Something went wrong, please try again after some time";
        }
        n1vNRFSd.setAlertMessage(string);
        return n1vNRFSd;
    }

    @Override // net.one97.paytm.pluginupi.common.repository.MY3jR
    public void zDWsfFRp(boolean z10) {
        this.aXYSYCVY.wZvYQ(z10);
    }

    public final void zgyCN88q(int i10) {
        this.aXYSYCVY.m7KrVcu(i10);
    }

    public final boolean zlPyDfl() {
        return this.osx7Pl0E;
    }

    public N1vNRFSd(U080F u080f, net.one97.paytm.pluginupi.common.repository.local.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = u080f;
        this.aXYSYCVY = n1vNRFSd;
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.zDWsfFRp = listSynchronizedList;
        this.ivfTYNl = new AtomicBoolean();
        this.oZ7qYn = Executors.newCachedThreadPool();
        this.rjljd6i = new Handler(Looper.getMainLooper());
        this.qLLw0g = new CopyOnWriteArrayList();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements rk.W7Cnq5.XbU7b {
        @Override // rk.W7Cnq5.XbU7b
        public void onServiceConnected() {
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceDisconnected() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class GU39Hcg implements Gj.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH eLbhX59K;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ String zDWsfFRp;

        public GU39Hcg(String str, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str2, String str3, String str4) {
            this.aXYSYCVY = str;
            this.eLbhX59K = jqavh;
            this.zDWsfFRp = str2;
            this.ivfTYNl = str3;
            this.osx7Pl0E = str4;
        }

        @Override // Gj.AAnYcst
        public void aXYSYCVY(String challenge) {
            Intrinsics.checkNotNullParameter(challenge, "challenge");
            if (!TextUtils.isEmpty(challenge)) {
                O0DWnU.eszJ2B0a("CL_LIB", "Challenge Received :: " + challenge);
                N1vNRFSd.this.akPTh9t(this.aXYSYCVY, challenge, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
                return;
            }
            O0DWnU.eszJ2B0a("CL_LIB", "Challenge Not Received");
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage("Get challenge with CL failed");
            n1vNRFSd.setUrl("get-token");
            n1vNRFSd.setmErrorCode(XVd5q.eszJ2B0a.oG3PNj());
            N1vNRFSd.this.e13FQ6(n1vNRFSd);
        }

        @Override // Gj.AAnYcst
        public void eszJ2B0a(boolean z10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class HicDZW implements Gj.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH eLbhX59K;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ String zDWsfFRp;

        public HicDZW(String str, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str2, String str3, String str4) {
            this.aXYSYCVY = str;
            this.eLbhX59K = jqavh;
            this.zDWsfFRp = str2;
            this.ivfTYNl = str3;
            this.osx7Pl0E = str4;
        }

        @Override // Gj.AAnYcst
        public void aXYSYCVY(String challenge) {
            Intrinsics.checkNotNullParameter(challenge, "challenge");
            if (!TextUtils.isEmpty(challenge)) {
                O0DWnU.eszJ2B0a("CL_LIB", "Challenge Received");
                N1vNRFSd.this.akPTh9t(this.aXYSYCVY, challenge, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
                return;
            }
            O0DWnU.eszJ2B0a("CL_LIB", "Challenge Not Received");
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage("Get challenge with CL failed");
            n1vNRFSd.setUrl("get-token");
            n1vNRFSd.setmErrorCode(XVd5q.eszJ2B0a.oG3PNj());
            this.eLbhX59K.onError(n1vNRFSd);
        }

        @Override // Gj.AAnYcst
        public void eszJ2B0a(boolean z10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class JQAVH implements Gj.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH eLbhX59K;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ String zDWsfFRp;

        public JQAVH(String str, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str2, String str3, String str4) {
            this.aXYSYCVY = str;
            this.eLbhX59K = jqavh;
            this.zDWsfFRp = str2;
            this.ivfTYNl = str3;
            this.osx7Pl0E = str4;
        }

        @Override // Gj.AAnYcst
        public void aXYSYCVY(String challenge) {
            Intrinsics.checkNotNullParameter(challenge, "challenge");
            if (!TextUtils.isEmpty(challenge)) {
                O0DWnU.eszJ2B0a("CL_LIB", "Challenge Received :: " + challenge);
                N1vNRFSd.this.akPTh9t(this.aXYSYCVY, challenge, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
                return;
            }
            O0DWnU.eszJ2B0a("CL_LIB", "Challenge Not Received");
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage("Get challenge with CL failed");
            n1vNRFSd.setUrl("get-token");
            n1vNRFSd.setmErrorCode(XVd5q.eszJ2B0a.oG3PNj());
            this.eLbhX59K.onError(n1vNRFSd);
        }

        @Override // Gj.AAnYcst
        public void eszJ2B0a(boolean z10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class W7Cnq5 implements Gj.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH eLbhX59K;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ String zDWsfFRp;

        public W7Cnq5(String str, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str2, String str3, String str4) {
            this.aXYSYCVY = str;
            this.eLbhX59K = jqavh;
            this.zDWsfFRp = str2;
            this.ivfTYNl = str3;
            this.osx7Pl0E = str4;
        }

        @Override // Gj.AAnYcst
        public void aXYSYCVY(String challenge) {
            Intrinsics.checkNotNullParameter(challenge, "challenge");
            if (!TextUtils.isEmpty(challenge)) {
                O0DWnU.eszJ2B0a("CL_LIB", "Challenge Received");
                N1vNRFSd.this.akPTh9t(this.aXYSYCVY, challenge, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
                return;
            }
            O0DWnU.eszJ2B0a("CL_LIB", "Challenge Not Received");
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage("Get challenge with CL failed");
            n1vNRFSd.setUrl("get-token");
            n1vNRFSd.setmErrorCode(XVd5q.eszJ2B0a.oG3PNj());
            N1vNRFSd.this.e13FQ6(n1vNRFSd);
        }

        @Override // Gj.AAnYcst
        public void eszJ2B0a(boolean z10) {
        }
    }
}
