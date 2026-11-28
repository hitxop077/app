package net.one97.paytm.homepage.helper;

import android.content.Context;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ItX6BnZf {
    public static final MY3jR uYRSwDm = new MY3jR(null);
    public static final int yxejkub = 8;
    public final String aXYSYCVY;
    public D7.RFQ3AA8 dUI84;
    public boolean eLbhX59K;
    public final int eszJ2B0a;
    public D7.RFQ3AA8 ivfTYNl;
    public volatile SFContainer oZ7qYn;
    public HashMap osx7Pl0E;
    public String q1ORKN;
    public boolean qLLw0g;
    public final Lazy rjljd6i;
    public String uTIfLNK0;
    public D7.RFQ3AA8 zDWsfFRp;
    public final Lazy zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SFDataObserver {
        public AAnYcst() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            LogUtils.d("SFHomeVM", "clearSFManager() onRenderComplete -> for fragPos " + ItX6BnZf.this.q1ORKN() + " || requestType = " + requestType);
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
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $flowType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$flowType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItX6BnZf.this.new RFQ3AA8(this.$flowType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = SFArtifact.getInstance().getContext();
            if (context != null) {
                ItX6BnZf itX6BnZf = ItX6BnZf.this;
                String str = this.$flowType;
                ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
                HashMap<String, Object> map = new HashMap<>();
                map.put("event_action", "home_first_sanity");
                map.put("vertical_name", "/");
                map.put(GAUtil.EVENT, "custom_event");
                map.put("event_label", Boxing.boxBoolean(itX6BnZf.bsO5Vo()));
                map.put("event_label2", str);
                Unit unit = Unit.INSTANCE;
                communicationListener.sendCustomEventWithMap("custom_event", map, context);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ItX6BnZf(int i10, String sfUrl) {
        Intrinsics.checkNotNullParameter(sfUrl, "sfUrl");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = sfUrl;
        this.rjljd6i = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.helper.IMpOqqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItX6BnZf.d3penA();
            }
        });
        this.zPJpxWz = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.helper.PGzD6265
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItX6BnZf.jAM6dcNA(this.njNibPNp);
            }
        });
        this.q1ORKN = "";
    }

    public static final XR9Xco d3penA() {
        return new XR9Xco();
    }

    public static final void eImdmIyv(ItX6BnZf itX6BnZf, Context context) {
        net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().osx7Pl0E(itX6BnZf.rjljd6i().c1pvtY(context));
        net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().dUI84(false);
    }

    public static final net.one97.paytm.homepage.utils.Lx1jI jAM6dcNA(ItX6BnZf itX6BnZf) {
        return itX6BnZf.qLLw0g(itX6BnZf.eszJ2B0a, itX6BnZf.aXYSYCVY);
    }

    public static /* synthetic */ SFContainer uYRSwDm(ItX6BnZf itX6BnZf, Context context, String str, MetaDetails metaDetails, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "v1";
        }
        if ((i10 & 4) != 0) {
            metaDetails = null;
        }
        return itX6BnZf.uTIfLNK0(context, str, metaDetails);
    }

    public final boolean bsO5Vo() {
        return this.qLLw0g;
    }

    public final void c1pvtY(final Context context) {
        if (net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().aXYSYCVY() == null) {
            net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().dUI84(true);
            net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.ivfTYNl("loadHomeData >> homeResponse is null", false);
            net.one97.paytm.homepage.utils.GU39Hcg.eszJ2B0a(new Runnable() { // from class: net.one97.paytm.homepage.helper.AliKj1I
                @Override // java.lang.Runnable
                public final void run() {
                    ItX6BnZf.eImdmIyv(this.njNibPNp, context);
                }
            });
        }
    }

    public final void ceTXybVl(boolean z10) {
        D7.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("cache_ready", String.valueOf(z10));
        }
        D7.RFQ3AA8 rfq3aa9 = this.ivfTYNl;
        if (rfq3aa9 != null) {
            rfq3aa9.aXYSYCVY("status", "complete");
        }
        D7.RFQ3AA8 rfq3aa10 = this.ivfTYNl;
        if (rfq3aa10 != null) {
            rfq3aa10.eszJ2B0a(true);
        }
        eTQUrp(this.osx7Pl0E, "complete");
        this.ivfTYNl = null;
        this.osx7Pl0E = null;
        String str = this.q1ORKN;
        if (str != null) {
            if (str.length() > 0) {
                wtGiK9b(str);
            }
            this.q1ORKN = null;
        }
    }

    public final void dUI84() {
        try {
            D7.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
            if (rfq3aa8 != null) {
                rfq3aa8.aXYSYCVY("status", "cancelled");
            }
            D7.RFQ3AA8 rfq3aa9 = this.ivfTYNl;
            if (rfq3aa9 != null) {
                rfq3aa9.eszJ2B0a(false);
            }
            eTQUrp(this.osx7Pl0E, "cancelled");
            this.ivfTYNl = null;
            this.osx7Pl0E = null;
            osx7Pl0E();
        } catch (Exception e10) {
            if (e10.getMessage() == null) {
                e10.toString();
            }
        }
    }

    public final void eTQUrp(HashMap map, String str) {
        ISFCommunicationListener communicationListener;
        if (map != null) {
            Context context = SFArtifact.getInstance().getContext();
            if (!map.keySet().containsAll(CollectionsKt.listOf((Object[]) new String[]{"event_label", "event_label2"})) || (communicationListener = SFArtifact.getInstance().getCommunicationListener()) == null) {
                return;
            }
            map.put("vertical_name", "/");
            map.put("event_action", "home_render");
            map.put(GAUtil.EVENT, "custom_event");
            map.put("event_label3", str);
            Unit unit = Unit.INSTANCE;
            communicationListener.sendCustomEventWithMap("custom_event", map, context);
        }
    }

    public final void egsKh() {
        D7.RFQ3AA8 rfq3aa8 = this.dUI84;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("status", "complete");
        }
        D7.RFQ3AA8 rfq3aa9 = this.dUI84;
        if (rfq3aa9 != null) {
            rfq3aa9.eszJ2B0a(true);
        }
        this.dUI84 = null;
    }

    public final void fk0tr() {
        try {
            D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new D7.GU39Hcg("launch_trace", "home_launch", CollectionsKt.arrayListOf(D7.MY3jR.PULSE, D7.MY3jR.FIREBASE), "/"));
            rfq3aa8AXYSYCVY.uTIfLNK0("cache_render_to_network_render_" + yxejkub());
            this.dUI84 = rfq3aa8AXYSYCVY;
        } catch (Error e10) {
            if (e10.getMessage() == null) {
                e10.toString();
            }
        } catch (Exception e11) {
            if (e11.getMessage() == null) {
                e11.toString();
            }
        }
    }

    public final void gA0EO() {
        try {
            D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new D7.GU39Hcg("launch_trace", "home_launch", CollectionsKt.arrayListOf(D7.MY3jR.PULSE, D7.MY3jR.FIREBASE), "/"));
            rfq3aa8AXYSYCVY.uTIfLNK0("home_launch_home_flow_trace_" + yxejkub());
            this.zDWsfFRp = rfq3aa8AXYSYCVY;
        } catch (Error e10) {
            if (e10.getMessage() == null) {
                e10.toString();
            }
        } catch (Exception e11) {
            if (e11.getMessage() == null) {
                e11.toString();
            }
        }
    }

    public final void ivfTYNl(String key, String value) {
        HashMap map;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        D7.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY(key, value);
        }
        if (!Intrinsics.areEqual(key, "first_render_source")) {
            if (!Intrinsics.areEqual(key, "launchType") || (map = this.osx7Pl0E) == null) {
                return;
            }
            map.put("event_label2", value);
            return;
        }
        if (this.q1ORKN != null) {
            this.q1ORKN = value;
        }
        HashMap map2 = this.osx7Pl0E;
        if (map2 != null) {
            map2.put("event_label", value);
        }
    }

    public final void jdF33N(boolean z10) {
        this.eLbhX59K = z10;
    }

    public final void mK94T(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Jg4Z0Io9.eszJ2B0a.kOOHmYh("SFHomeHelper" + this.eszJ2B0a, msg);
    }

    public final XR9Xco mTWLV() {
        return (XR9Xco) this.rjljd6i.getValue();
    }

    public final boolean n84TFkA9() {
        return this.eLbhX59K;
    }

    public final void nyeBEo(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        HashMap<String, Object> map = new HashMap<>();
        map.put("vertical_name", "/");
        map.put("event_action", eventType);
        map.put(GAUtil.EVENT, "custom_event");
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void oZ7qYn() {
        this.eLbhX59K = false;
        mK94T("Clearing home Repo LiveData");
        mTWLV().eszJ2B0a();
        LogUtils.d("SFHomeVM", "clearSFManager() onRenderComplete -> for fragPos " + this.eszJ2B0a);
        try {
            SFContainer sFContainer = this.oZ7qYn;
            if (sFContainer != null) {
                sFContainer.deAttachObserver(new AAnYcst(), true);
            }
        } catch (Exception e10) {
            if (e10.getMessage() == null) {
                e10.toString();
            }
        }
        this.oZ7qYn = null;
    }

    public final void osx7Pl0E() {
        D7.RFQ3AA8 rfq3aa8 = this.dUI84;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("status", "cancelled");
        }
        D7.RFQ3AA8 rfq3aa9 = this.dUI84;
        if (rfq3aa9 != null) {
            rfq3aa9.eszJ2B0a(false);
        }
        this.dUI84 = null;
    }

    public final void oyaOvpOs() {
        try {
            D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new D7.GU39Hcg("launch_trace", "home_launch", CollectionsKt.arrayListOf(D7.MY3jR.PULSE, D7.MY3jR.FIREBASE), "/"));
            rfq3aa8AXYSYCVY.uTIfLNK0("app_launch_network_render_" + yxejkub());
            this.ivfTYNl = rfq3aa8AXYSYCVY;
        } catch (Error e10) {
            if (e10.getMessage() == null) {
                e10.toString();
            }
        } catch (Exception e11) {
            if (e11.getMessage() == null) {
                e11.toString();
            }
        }
        this.osx7Pl0E = new HashMap();
    }

    public final int q1ORKN() {
        return this.eszJ2B0a;
    }

    public final net.one97.paytm.homepage.utils.Lx1jI qLLw0g(int i10, String str) {
        if (i10 == -1) {
            return Jg4Z0Io9.eszJ2B0a.pXVfQS() ? new net.one97.paytm.homepage.utils.Lx1jI(i10, str, "dark_home_page_assets_data.json") : new net.one97.paytm.homepage.utils.Lx1jI(i10, str, p497q7.SFMiYa.HOME_PAGE_ASSETS_DATA);
        }
        if (i10 != 0) {
            return new net.one97.paytm.homepage.utils.Lx1jI(i10, str, "");
        }
        return Jg4Z0Io9.eszJ2B0a.baBvqf() ? new net.one97.paytm.homepage.utils.Lx1jI(i10, str, "dark_home_page_assets_data.json") : new net.one97.paytm.homepage.utils.Lx1jI(i10, str, "home_page_assets_data_tabbed_bar.json");
    }

    public final void rJCQt16(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        mK94T("SFHomeHelper :: hitHomeApi : " + this + " : " + Thread.currentThread().getName() + " : " + str);
        if (!p497q7.LNd998w.dhljW(context)) {
            mK94T("Home API Pre hit failed due to no network");
            return;
        }
        this.eLbhX59K = true;
        this.uTIfLNK0 = str;
        int i10 = this.eszJ2B0a;
        SFContainer sFContainerUYRSwDm = uYRSwDm(this, context, null, (i10 == -1 || i10 == 0) ? new MetaDetails("home") : null, 2, null);
        HashMap<String, String> map = new HashMap<>();
        if (sMxPLer()) {
            map.put("Accept-Encoding", "br,gzip");
            map.put(CJRNetworkConstants.ENABLE_BOTF_KEY, "true");
        }
        sFContainerUYRSwDm.getStoreFrontReponse(map, YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a().plus(S104V.aXYSYCVY(null, 1, null))));
        this.uTIfLNK0 = null;
        gA0EO();
    }

    public final net.one97.paytm.homepage.utils.Lx1jI rjljd6i() {
        return (net.one97.paytm.homepage.utils.Lx1jI) this.zPJpxWz.getValue();
    }

    public final void rtsRj() {
        Context context = SFArtifact.getInstance().getContext();
        if (context != null) {
            oZ7qYn();
            c1pvtY(context);
        }
    }

    public final boolean sMxPLer() {
        int i10 = this.eszJ2B0a;
        return i10 == 0 || i10 == -1;
    }

    public final SFContainer uTIfLNK0(Context context, String defaultSFUiType, MetaDetails metaDetails) throws Throwable {
        ItX6BnZf itX6BnZf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultSFUiType, "defaultSFUiType");
        if (this.oZ7qYn == null) {
            mK94T("getSFContainer() called for position = " + this.eszJ2B0a + " for Thread " + Thread.currentThread().getName() + " , " + Thread.currentThread().getId());
            synchronized (this) {
                try {
                    try {
                        if (this.oZ7qYn == null) {
                            mK94T("Making SF Container Service defaultSFUiType -> " + defaultSFUiType + " || is isDarkMode -> for Thread " + Thread.currentThread().getName() + " , " + Thread.currentThread().getId() + " ");
                            net.one97.paytm.homepage.utils.Lx1jI.MY3jR mY3jR = net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl;
                            String strOyaOvpOs = net.one97.paytm.homepage.utils.Lx1jI.MY3jR.oyaOvpOs(mY3jR, context, mY3jR.jAM6dcNA(this.aXYSYCVY, this.eszJ2B0a), null, 4, null);
                            itX6BnZf = this;
                            SFContainer sFContainerELbhX59K = net.one97.paytm.homepage.utils.HicDZW.eLbhX59K(mTWLV(), context, this.aXYSYCVY, itX6BnZf, strOyaOvpOs == null ? defaultSFUiType : strOyaOvpOs, Boolean.FALSE, metaDetails);
                            Intrinsics.checkNotNullExpressionValue(sFContainerELbhX59K, "getSFContainer(...)");
                            sFContainerELbhX59K.enableCache(true);
                            sFContainerELbhX59K.strictCacheMode(true);
                            itX6BnZf.oZ7qYn = sFContainerELbhX59K;
                        } else {
                            itX6BnZf = this;
                            mK94T("getSFContainer() called , Threading issue , handled through synchronization for Thread " + Thread.currentThread().getName() + " , " + Thread.currentThread().getId());
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } else {
            itX6BnZf = this;
        }
        SFContainer sFContainer = itX6BnZf.oZ7qYn;
        Intrinsics.checkNotNull(sFContainer, "null cannot be cast to non-null type net.one97.storefront.client.SFContainer");
        return sFContainer;
    }

    public final void wtGiK9b(String str) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(str, null), 3, null);
    }

    public final String yxejkub() {
        return this.eszJ2B0a == 0 ? "bottomtabs" : "bottomtabs_false";
    }

    public final void z3luKc(boolean z10) {
        try {
            D7.RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
            if (rfq3aa8 != null) {
                rfq3aa8.aXYSYCVY("status", z10 ? "Complete" : AddMoneyConstants.THIRD_PARTY_ERROR);
            }
            D7.RFQ3AA8 rfq3aa9 = this.ivfTYNl;
            if (rfq3aa9 != null) {
                rfq3aa9.eszJ2B0a(true);
            }
            this.ivfTYNl = null;
        } catch (Error e10) {
            if (e10.getMessage() == null) {
                e10.toString();
            }
        } catch (Exception e11) {
            if (e11.getMessage() == null) {
                e11.toString();
            }
        }
    }

    public final void zDWsfFRp(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        ivfTYNl(str, str2);
    }

    public final String zPJpxWz() {
        return this.uTIfLNK0;
    }
}
