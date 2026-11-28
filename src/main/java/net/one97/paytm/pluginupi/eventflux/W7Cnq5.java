package net.one97.paytm.pluginupi.eventflux;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.gson.GsonBuilder;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.PhoenixEventModel;
import net.one97.paytm.eventflux.model.ProfileState;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.BgOcqi;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import org.json.JSONObject;
import p688wj.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 implements com.paytm.eventflux.sdk.Lx1jI {
    public static net.one97.paytm.pluginupi.eventflux.AAnYcst gmzPK;
    public static IDClkQ0 vo5p9AUA;
    public static final W7Cnq5 njNibPNp = new W7Cnq5();
    public static String zYD7SXW6 = "UPI_OB";
    public static String xINpNt2d = "[UpiEventFluxImpl]";
    public static final QChIE25g fdmP9GD = new MY3jR(QChIE25g.mK94T);
    public static final List vskcqLTQ = CollectionsKt.listOf((Object[]) new EventType[]{EventType.STOREFRONT_EVENT, EventType.KYC_ONBOARDING, EventType.UPI_ONBOARDING, EventType.CHAT_EVENT, EventType.H5_TO_ONBOARDING_JSON, EventType.UPI_PROFILE_CHANGE_EVENT, EventType.EVENT_PHOENIX, EventType.OAUTH_SILENT_DEVICE_BINDING});
    public static final int pz7TsV = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long jJAMNa31d = UpiGTMLoader.pv6OM().jAMNa31d();
                this.label = 1;
                if (VX4rr.aXYSYCVY(jJAMNa31d, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
            Context applicationContext = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.getApplicationContext() : null;
            net.one97.paytm.pluginupi.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.AAnYcst("/migration_on_eas_cashier", "auth", CJRCommonNetworkCall.VerticalId.TPAP_UPI.toString(), null, null, null, 56, null);
            if (applicationContext != null) {
                net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.eImdmIyv(applicationContext, aAnYcst, UpiGTMLoader.pv6OM().gUh8W());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AbstractCoroutineContextElement implements QChIE25g {
        public MY3jR(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            BgOcqi.eszJ2B0a.aXYSYCVY(W7Cnq5.zYD7SXW6, "Coroutine exception", th2, TuplesKt.to("message", th2.getMessage()), TuplesKt.to("flow", "event_flux"));
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            Context contextEszJ2B0a = mY3jR.eszJ2B0a();
            if (contextEszJ2B0a != null) {
                mY3jR.eLbhX59K().rtsRj(contextEszJ2B0a, "", "UpiEventFluxImpl", "coroutineExceptionCrash", "Coroutine exception: " + th2.getMessage());
            }
        }
    }

    private final void osx7Pl0E() {
        GU39Hcg gU39Hcg = GU39Hcg.njNibPNp;
        gU39Hcg.uTIfLNK0();
        String strLRish = UpiGTMLoader.pv6OM().lRish();
        Intrinsics.checkNotNullExpressionValue(strLRish, "getRefreshTAG(...)");
        gU39Hcg.eLbhX59K(gU39Hcg.eszJ2B0a(strLRish));
    }

    public static final Unit qLLw0g(Context context, JSONObject jSONObject, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        Context applicationContext;
        if (n1vNRFSd != null) {
            try {
                Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                if (rfq3aa8Osx7Pl0E != null && (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) != null) {
                    O5Z56VT6.eszJ2B0a.eLbhX59K(applicationContext, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "UpiEventFluxImpl", p688wj.N1vNRFSd.FAIL, new p688wj.Lx1jI("LiteAutoPayError", "Error " + n1vNRFSd.getAlertTitle() + " Status" + n1vNRFSd.networkResponse.statusCode + "msg" + n1vNRFSd.getAlertMessage()), new p688wj.JQAVH(String.valueOf(jSONObject)));
                }
            } catch (Exception e10) {
                BgOcqi.eszJ2B0a.aXYSYCVY(zYD7SXW6, "LiteAutoPayError push failed", e10, TuplesKt.to("flow", "chat_event"));
            }
        }
        p717xj.LNd998w.eszJ2B0a.zDWsfFRp(context, String.valueOf(jSONObject), true, z10 ? "sync successful" : "sync failed", n1vNRFSd != null ? n1vNRFSd.getErrorBodyForLogging() : null);
        Objects.toString(n1vNRFSd);
        return Unit.INSTANCE;
    }

    public static final boolean rjljd6i(final com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.pluginupi.eventflux.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                W7Cnq5.zPJpxWz(event);
            }
        });
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:210:0x01ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final void zPJpxWz(com.paytm.eventflux.sdk.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.eventflux.AAnYcst aAnYcst;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E;
        Context applicationContext;
        Context applicationContext2;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E2;
        Context applicationContext3;
        Context applicationContext4;
        Context applicationContext5;
        Context applicationContext6;
        final Context applicationContext7;
        Context applicationContext8;
        com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = mY3jR.eszJ2B0a();
        if (gU39HcgEszJ2B0a instanceof SFEventModel) {
            return;
        }
        if (gU39HcgEszJ2B0a instanceof p289jd.GU39Hcg) {
            try {
                com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a2 = mY3jR.eszJ2B0a();
                Intrinsics.checkNotNull(gU39HcgEszJ2B0a2, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.OAuthEventModel");
                if (((p289jd.GU39Hcg) gU39HcgEszJ2B0a2).getStatus()) {
                    String str = xINpNt2d;
                    com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a3 = mY3jR.eszJ2B0a();
                    Intrinsics.checkNotNull(gU39HcgEszJ2B0a3, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.OAuthEventModel");
                    O0DWnU.aXYSYCVY("Silent_Deb_Status", str + " OAuthEventModel : status -  " + ((p289jd.GU39Hcg) gU39HcgEszJ2B0a3).getStatus());
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY().plus(fdmP9GD), null, new AAnYcst(null), 2, null);
                }
                Xj.RFQ3AA8 rfq3aa8Osx7Pl0E3 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                Context applicationContext9 = rfq3aa8Osx7Pl0E3 != null ? rfq3aa8Osx7Pl0E3.getApplicationContext() : null;
                if (applicationContext9 != null) {
                    O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                    p688wj.HicDZW hicDZW = p688wj.HicDZW.LOCAL;
                    p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.ImplicitEvent;
                    p688wj.N1vNRFSd n1vNRFSd = p688wj.N1vNRFSd.SUCCESS;
                    com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a4 = mY3jR.eszJ2B0a();
                    Intrinsics.checkNotNull(gU39HcgEszJ2B0a4, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.OAuthEventModel");
                    o5z56vt6.eLbhX59K(applicationContext9, hicDZW, gU39Hcg, "UpiEventFluxImpl", n1vNRFSd, new p688wj.Lx1jI("Silent_Deb_Status", "OAuthEventModel_silent_deb_status:" + ((p289jd.GU39Hcg) gU39HcgEszJ2B0a4).getStatus()), new p688wj.JQAVH("UpiEventFluxImpl subscriber OAuthEventModel Silent Deb"));
                    return;
                }
                return;
            } catch (Exception e10) {
                e10.getMessage();
                return;
            }
        }
        boolean z10 = false;
        if (gU39HcgEszJ2B0a instanceof ChatEventModel) {
            net.one97.paytm.pluginupi.MY3jR mY3jR2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            Xj.AAnYcst aAnYcstELbhX59K = mY3jR2.eLbhX59K();
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a5 = mY3jR.eszJ2B0a();
            Intrinsics.checkNotNull(gU39HcgEszJ2B0a5, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.chat.ChatEventModel");
            aAnYcstELbhX59K.osx7Pl0E((ChatEventModel) gU39HcgEszJ2B0a5);
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a6 = mY3jR.eszJ2B0a();
            Intrinsics.checkNotNull(gU39HcgEszJ2B0a6, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.chat.ChatEventModel");
            ChatEventModel chatEventModel = (ChatEventModel) gU39HcgEszJ2B0a6;
            try {
                if (Intrinsics.areEqual("8_21", chatEventModel.getBck())) {
                    String bcv = chatEventModel.getBcv();
                    JSONObject jSONObject = bcv != null ? new JSONObject(bcv) : null;
                    String string = "0";
                    if (jSONObject != null) {
                        try {
                            if (jSONObject.has("delay")) {
                                string = jSONObject.getString("delay");
                            }
                        } catch (Exception unused) {
                        }
                    }
                    Xj.RFQ3AA8 rfq3aa8Osx7Pl0E4 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                    Context applicationContext10 = rfq3aa8Osx7Pl0E4 != null ? rfq3aa8Osx7Pl0E4.getApplicationContext() : null;
                    net.one97.paytm.pluginupi.AAnYcst aAnYcst2 = new net.one97.paytm.pluginupi.AAnYcst("ChatEventFlux", "UpiEventFluxImpl", CJRCommonNetworkCall.VerticalId.TPAP_UPI.toString(), null, null, null, 56, null);
                    if (applicationContext10 != null) {
                        net.one97.paytm.pluginupi.GU39Hcg gU39Hcg2 = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
                        Intrinsics.checkNotNull(string);
                        gU39Hcg2.eImdmIyv(applicationContext10, aAnYcst2, Long.parseLong(string));
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual("38_21", chatEventModel.getBck())) {
                    String bcv2 = chatEventModel.getBcv();
                    final JSONObject jSONObject2 = bcv2 != null ? new JSONObject(bcv2) : null;
                    try {
                        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E5 = mY3jR2.osx7Pl0E();
                        if (rfq3aa8Osx7Pl0E5 != null && (applicationContext8 = rfq3aa8Osx7Pl0E5.getApplicationContext()) != null) {
                            O5Z56VT6.eszJ2B0a.eLbhX59K(applicationContext8, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "UpiEventFluxImpl", p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("LiteAutoPayEvent", "bcV " + chatEventModel.getBcv()), new p688wj.JQAVH(String.valueOf(jSONObject2)));
                        }
                    } catch (Exception e11) {
                        BgOcqi.eszJ2B0a.aXYSYCVY(zYD7SXW6, "LiteAutoPayEvent push failed", e11, TuplesKt.to("flow", "chat_event"), TuplesKt.to("bck", chatEventModel.getBck()));
                    }
                    if (jSONObject2 != null) {
                        try {
                            try {
                                if (jSONObject2.has("sync")) {
                                    z10 = jSONObject2.getBoolean("sync");
                                } else {
                                    try {
                                        rfq3aa8Osx7Pl0E2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                                        if (rfq3aa8Osx7Pl0E2 != null && (applicationContext3 = rfq3aa8Osx7Pl0E2.getApplicationContext()) != null) {
                                            O5Z56VT6.eszJ2B0a.eLbhX59K(applicationContext3, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "UpiEventFluxImpl", p688wj.N1vNRFSd.FAIL, new p688wj.Lx1jI("LiteAutoPaySync", "sync failed while parsing"), new p688wj.JQAVH(String.valueOf(jSONObject2)));
                                        }
                                    } catch (Exception e12) {
                                        BgOcqi.eszJ2B0a.aXYSYCVY(zYD7SXW6, "LiteAutoPaySync push failed", e12, TuplesKt.to("flow", "chat_event"), TuplesKt.to("bck", "38_21"));
                                    }
                                }
                            } catch (Exception unused2) {
                                Xj.RFQ3AA8 rfq3aa8Osx7Pl0E6 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                                if (rfq3aa8Osx7Pl0E6 != null && (applicationContext4 = rfq3aa8Osx7Pl0E6.getApplicationContext()) != null) {
                                    O5Z56VT6.eszJ2B0a.eLbhX59K(applicationContext4, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "UpiEventFluxImpl", p688wj.N1vNRFSd.FAIL, new p688wj.Lx1jI("LiteAutoPayParsing", "sync failed exception"), new p688wj.JQAVH(String.valueOf(jSONObject2)));
                                }
                            }
                        } catch (Exception e13) {
                            BgOcqi.eszJ2B0a.aXYSYCVY(zYD7SXW6, "LiteAutoPayParsing push failed", e13, TuplesKt.to("flow", "chat_event"), TuplesKt.to("bck", "38_21"));
                        }
                    } else {
                        rfq3aa8Osx7Pl0E2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                        if (rfq3aa8Osx7Pl0E2 != null) {
                            O5Z56VT6.eszJ2B0a.eLbhX59K(applicationContext3, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "UpiEventFluxImpl", p688wj.N1vNRFSd.FAIL, new p688wj.Lx1jI("LiteAutoPaySync", "sync failed while parsing"), new p688wj.JQAVH(String.valueOf(jSONObject2)));
                        }
                    }
                    if (!z10) {
                        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E7 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                        if (rfq3aa8Osx7Pl0E7 == null || (applicationContext5 = rfq3aa8Osx7Pl0E7.getApplicationContext()) == null) {
                            return;
                        }
                        p717xj.LNd998w.eszJ2B0a.zDWsfFRp(applicationContext5, String.valueOf(jSONObject2), false, null, "shouldsync = false");
                        return;
                    }
                    net.one97.paytm.pluginupi.MY3jR mY3jR3 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
                    Xj.RFQ3AA8 rfq3aa8Osx7Pl0E8 = mY3jR3.osx7Pl0E();
                    if (rfq3aa8Osx7Pl0E8 != null && (applicationContext7 = rfq3aa8Osx7Pl0E8.getApplicationContext()) != null) {
                        VVpVRy.fIz14cTt(applicationContext7, Boolean.TRUE);
                        if (VVpVRy.wtGiK9b(applicationContext7).booleanValue()) {
                            VVpVRy.osx7Pl0E(applicationContext7, "FLUX", "Event_Received");
                        }
                        UpiPluginUPILiteInteractor.eszJ2B0a.lAA5v0F(applicationContext7, OhhnIqrf.njNibPNp, new Function2() { // from class: net.one97.paytm.pluginupi.eventflux.XbU7b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return W7Cnq5.qLLw0g(applicationContext7, jSONObject2, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                            }
                        });
                        return;
                    }
                    try {
                        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E9 = mY3jR3.osx7Pl0E();
                        if (rfq3aa8Osx7Pl0E9 == null || (applicationContext6 = rfq3aa8Osx7Pl0E9.getApplicationContext()) == null) {
                            return;
                        }
                        O5Z56VT6.eszJ2B0a.eLbhX59K(applicationContext6, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "UpiEventFluxImpl", p688wj.N1vNRFSd.FAIL, new p688wj.Lx1jI("LiteAutoPayContext", "sync failed context is null"), new p688wj.JQAVH(String.valueOf(jSONObject2)));
                        Unit unit = Unit.INSTANCE;
                        return;
                    } catch (Exception e14) {
                        BgOcqi.eszJ2B0a.aXYSYCVY(zYD7SXW6, "LiteAutoPayContext push failed", e14, TuplesKt.to("flow", "chat_event"));
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                }
                return;
            } catch (Exception e15) {
                e15.getMessage();
                return;
            }
        }
        if (gU39HcgEszJ2B0a instanceof UpiProfileEventFluxModel) {
            String str2 = zYD7SXW6;
            String str3 = xINpNt2d;
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a7 = mY3jR.eszJ2B0a();
            Intrinsics.checkNotNull(gU39HcgEszJ2B0a7, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.UpiProfileEventFluxModel");
            boolean upiProfileUpdated = ((UpiProfileEventFluxModel) gU39HcgEszJ2B0a7).getUpiProfileUpdated();
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a8 = mY3jR.eszJ2B0a();
            Intrinsics.checkNotNull(gU39HcgEszJ2B0a8, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.UpiProfileEventFluxModel");
            ProfileState profileState = ((UpiProfileEventFluxModel) gU39HcgEszJ2B0a8).getProfileState();
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a9 = mY3jR.eszJ2B0a();
            Intrinsics.checkNotNull(gU39HcgEszJ2B0a9, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.UpiProfileEventFluxModel");
            O0DWnU.zDWsfFRp(str2, str3 + " UpiProfileEventFluxModel : upiProfileUpdated - " + upiProfileUpdated + " : Profile State changed - " + profileState + " : accRefId - " + ((UpiProfileEventFluxModel) gU39HcgEszJ2B0a9).getAccRefId() + " : " + mY3jR.eLbhX59K());
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a10 = mY3jR.eszJ2B0a();
            UpiProfileEventFluxModel upiProfileEventFluxModel = gU39HcgEszJ2B0a10 instanceof UpiProfileEventFluxModel ? (UpiProfileEventFluxModel) gU39HcgEszJ2B0a10 : null;
            if ((upiProfileEventFluxModel != null ? upiProfileEventFluxModel.getProfileState() : null) instanceof ProfileState.BankAccountAdded) {
                com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a11 = mY3jR.eszJ2B0a();
                UpiProfileEventFluxModel upiProfileEventFluxModel2 = gU39HcgEszJ2B0a11 instanceof UpiProfileEventFluxModel ? (UpiProfileEventFluxModel) gU39HcgEszJ2B0a11 : null;
                ProfileState profileState2 = upiProfileEventFluxModel2 != null ? upiProfileEventFluxModel2.getProfileState() : null;
                ProfileState.BankAccountAdded bankAccountAdded = profileState2 instanceof ProfileState.BankAccountAdded ? (ProfileState.BankAccountAdded) profileState2 : null;
                if (bankAccountAdded == null || true != bankAccountAdded.getValue()) {
                    return;
                }
                net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().gA0EO();
                return;
            }
            return;
        }
        if (gU39HcgEszJ2B0a instanceof PhoenixEventModel) {
            try {
                com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a12 = mY3jR.eszJ2B0a();
                Intrinsics.checkNotNull(gU39HcgEszJ2B0a12, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.PhoenixEventModel");
                String data = ((PhoenixEventModel) gU39HcgEszJ2B0a12).getData();
                JSONObject jSONObject3 = data != null ? new JSONObject(data) : null;
                com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a13 = mY3jR.eszJ2B0a();
                Intrinsics.checkNotNull(gU39HcgEszJ2B0a13, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.PhoenixEventModel");
                String data2 = ((PhoenixEventModel) gU39HcgEszJ2B0a13).getData();
                O0DWnU.eszJ2B0a(zYD7SXW6, xINpNt2d + " isIfscAvailable " + data2);
                if (jSONObject3 != null && jSONObject3.has("isVpaChanged")) {
                    z10 = jSONObject3.getBoolean("isVpaChanged");
                }
                if (jSONObject3 != null && jSONObject3.has("exitManageVPAFlow")) {
                    jSONObject3.getBoolean("exitManageVPAFlow");
                }
                if (z10) {
                    net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.rjljd6i();
                    Xj.RFQ3AA8 rfq3aa8Osx7Pl0E10 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                    if (rfq3aa8Osx7Pl0E10 != null) {
                        Vj.MY3jR.zDWsfFRp(rfq3aa8Osx7Pl0E10.getApplicationContext(), null).dUI84();
                        Vj.MY3jR.zDWsfFRp(rfq3aa8Osx7Pl0E10.getApplicationContext(), null).oZ7qYn(new RFQ3AA8(), "", "");
                    }
                }
                if (jSONObject3 != null && jSONObject3.has("profileState")) {
                    com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a14 = mY3jR.eszJ2B0a();
                    Intrinsics.checkNotNull(gU39HcgEszJ2B0a14, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.PhoenixEventModel");
                    String data3 = ((PhoenixEventModel) gU39HcgEszJ2B0a14).getData();
                    if (data3 != null) {
                        njNibPNp.ivfTYNl(data3);
                    }
                }
                String string2 = (jSONObject3 == null || !jSONObject3.has("operation")) ? "" : jSONObject3.getString("operation");
                String string3 = (jSONObject3 == null || !jSONObject3.has("liteAutoPayBalanceThreshold")) ? null : jSONObject3.getString("liteAutoPayBalanceThreshold");
                Intrinsics.checkNotNull(string2);
                if (string2.length() > 0) {
                    if (!Intrinsics.areEqual(string2, "ADD")) {
                        if (!Intrinsics.areEqual(string2, "REMOVE") || (rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E()) == null || (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) == null) {
                            return;
                        }
                        UpiUtilsKT.eszJ2B0a.xAepMXB(applicationContext, null);
                        return;
                    }
                    Xj.RFQ3AA8 rfq3aa8Osx7Pl0E11 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                    if (rfq3aa8Osx7Pl0E11 == null || (applicationContext2 = rfq3aa8Osx7Pl0E11.getApplicationContext()) == null || string3 == null) {
                        return;
                    }
                    UpiUtilsKT.eszJ2B0a.xAepMXB(applicationContext2, string3);
                }
            } catch (Exception unused3) {
                com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a15 = mY3jR.eszJ2B0a();
                Intrinsics.checkNotNull(gU39HcgEszJ2B0a15, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.PhoenixEventModel");
                String data4 = ((PhoenixEventModel) gU39HcgEszJ2B0a15).getData();
                String str4 = data4 != null ? data4 : "";
                O0DWnU.eszJ2B0a(zYD7SXW6, xINpNt2d + " isIfscAvailable " + str4);
                if (str4.length() == 0 || (aAnYcst = gmzPK) == null) {
                    return;
                }
                aAnYcst.z3luKc(str4);
            }
        }
    }

    public final void dUI84(net.one97.paytm.pluginupi.eventflux.AAnYcst instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        gmzPK = instance;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.toString();
    }

    public final void ivfTYNl(String str) {
        Context applicationContext;
        try {
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
            if (rfq3aa8Osx7Pl0E == null || (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) == null) {
                return;
            }
            p630uk.AAnYcst aAnYcstRjljd6i = Vj.MY3jR.rjljd6i(applicationContext, Vj.MY3jR.aXYSYCVY(applicationContext, null));
            net.one97.paytm.pluginupi.common.repository.HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(applicationContext);
            UpiProfileEventFluxModel upiProfileEventFluxModel = (UpiProfileEventFluxModel) new GsonBuilder().registerTypeHierarchyAdapter(ProfileState.class, new ProfileStateAdapter()).create().fromJson(str, UpiProfileEventFluxModel.class);
            O0DWnU.eszJ2B0a(zYD7SXW6, xINpNt2d + " handleProfileStateChangeFlux: model : " + upiProfileEventFluxModel);
            ProfileState profileState = upiProfileEventFluxModel.getProfileState();
            if (profileState instanceof ProfileState.ProfileDeactivated) {
                O0DWnU.eszJ2B0a(zYD7SXW6, xINpNt2d + " handleProfileStateChangeFlux: case : ProfileDeactivated");
                if (aAnYcstRjljd6i != null) {
                    aAnYcstRjljd6i.eLbhX59K(false);
                }
                if (aAnYcstRjljd6i != null) {
                    aAnYcstRjljd6i.zDWsfFRp(false);
                }
                hicDZWOZ7qYn.zPJpxWz(false);
                Vj.MY3jR.zDWsfFRp(null, null).dUI84();
                njNibPNp.osx7Pl0E();
                net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.osx7Pl0E();
                if (UpiGTMLoader.pv6OM().dqdxF()) {
                    UpiUtilsKT.eszJ2B0a.gGesuy64();
                    return;
                }
                return;
            }
            if (profileState instanceof ProfileState.DefaultAccountUpdated) {
                O0DWnU.eszJ2B0a(zYD7SXW6, xINpNt2d + " handleProfileStateChangeFlux: case : DefaultAccountUpdated");
                Vj.MY3jR.zDWsfFRp(null, null).dUI84();
                net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.zDWsfFRp();
                mY3jR.eLbhX59K().gA0EO();
                Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(null, net.one97.paytm.pluginupi.common.repository.HicDZW.class.getSimpleName(), net.one97.paytm.pluginupi.common.repository.HicDZW.class.getSimpleName());
                return;
            }
            if (!(profileState instanceof ProfileState.BankAccountRemoved)) {
                O0DWnU.eszJ2B0a(zYD7SXW6, xINpNt2d + " handleProfileStateChangeFlux: case : else");
                return;
            }
            O0DWnU.eszJ2B0a(zYD7SXW6, xINpNt2d + " handleProfileStateChangeFlux: case : BankAccountRemoved");
            Vj.MY3jR.zDWsfFRp(null, null).dUI84();
            njNibPNp.osx7Pl0E();
            mY3jR.eLbhX59K().gA0EO();
            net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.ivfTYNl();
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a(zYD7SXW6, xINpNt2d + " handleProfileStateChangeFlux: exception : " + e10.getMessage());
        }
    }

    public final void oZ7qYn() {
        IDClkQ0 iDClkQ0 = vo5p9AUA;
        if (iDClkQ0 != null) {
            Boolean boolValueOf = iDClkQ0 != null ? Boolean.valueOf(iDClkQ0.isCancelled()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue()) {
                return;
            }
        }
        vo5p9AUA = com.paytm.eventflux.sdk.N1vNRFSd.rtsRj(com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a, this, vskcqLTQ, null, new Function1() { // from class: net.one97.paytm.pluginupi.eventflux.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(W7Cnq5.rjljd6i((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, 4, null);
    }

    public final void q1ORKN() {
        gmzPK = null;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RFQ3AA8 implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        }
    }
}
