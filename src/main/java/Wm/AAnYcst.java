package Wm;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.AfGFIA;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRVolley;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.searchv2.model.N1vNRFSd;
import net.one97.paytm.searchv2.utils.LNd998w;
import net.one97.paytm.searchv2.utils.Lx1jI;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.view.viewmodel.UserContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements Wm.MY3jR, Vm.RFQ3AA8 {
    public final AfGFIA aXYSYCVY;
    public Long dUI84;
    public HashMap eLbhX59K;
    public Context eszJ2B0a;
    public net.one97.paytm.searchv2.model.RFQ3AA8 ivfTYNl;
    public boolean oZ7qYn;
    public Long osx7Pl0E;
    public final AfGFIA rjljd6i;
    public final Handler zDWsfFRp;

    /* JADX INFO: renamed from: Wm.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0222AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ AfGFIA vo5p9AUA;

        public C0222AAnYcst(AfGFIA afGFIA) {
            this.vo5p9AUA = afGFIA;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel model, NetworkCustomError networkError) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(networkError, "networkError");
            this.vo5p9AUA.postValue(new Lx1jI.MY3jR(model, networkError, i10, null));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            HomeResponse homeResponseUYRSwDm = AAnYcst.this.uYRSwDm(model);
            if (homeResponseUYRSwDm != null) {
                this.vo5p9AUA.postValue(new Lx1jI.XbU7b(homeResponseUYRSwDm));
            } else {
                this.vo5p9AUA.postValue(new Lx1jI.MY3jR(model, null, 404, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Ref.ObjectRef gmzPK;
        public final /* synthetic */ AfGFIA vo5p9AUA;

        public MY3jR(AfGFIA afGFIA, Ref.ObjectRef objectRef) {
            this.vo5p9AUA = afGFIA;
            this.gmzPK = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel model, NetworkCustomError networkError) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(networkError, "networkError");
            this.vo5p9AUA.postValue(new Lx1jI.MY3jR(model, networkError, i10, (CJRCommonNetworkCall) this.gmzPK.element));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            AAnYcst.this.yxejkub(model, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ Ref.ObjectRef gmzPK;
        public final /* synthetic */ Function1 njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        public RFQ3AA8(Function1 function1, AAnYcst aAnYcst, Ref.ObjectRef objectRef) {
            this.njNibPNp = function1;
            this.vo5p9AUA = aAnYcst;
            this.gmzPK = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel model, NetworkCustomError networkError) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(networkError, "networkError");
            this.njNibPNp.invoke(new Lx1jI.MY3jR(model, networkError, i10, (CJRCommonNetworkCall) this.gmzPK.element));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.njNibPNp.invoke(this.vo5p9AUA.mTWLV(model));
        }
    }

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = new AfGFIA();
        this.eLbhX59K = new HashMap();
        this.zDWsfFRp = new Handler(Looper.getMainLooper());
        this.ivfTYNl = new net.one97.paytm.searchv2.model.RFQ3AA8();
        this.osx7Pl0E = yc.AAnYcst.N1vNRFSd.aXYSYCVY;
        this.dUI84 = yc.AAnYcst.N1vNRFSd.eLbhX59K;
        this.rjljd6i = new AfGFIA();
    }

    @Override // Wm.MY3jR
    public AfGFIA aXYSYCVY() {
        return this.rjljd6i;
    }

    @Override // Wm.MY3jR
    public AfGFIA dUI84() {
        return this.aXYSYCVY;
    }

    @Override // Vm.RFQ3AA8
    public void eLbhX59K(List data, net.one97.paytm.searchv2.model.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.oZ7qYn = true;
        Objects.toString(data);
        Objects.toString(aAnYcst);
        this.eLbhX59K.clear();
        if (data.isEmpty()) {
            this.eLbhX59K.put("search-mt", new ArrayList());
            rJCQt16(null);
        } else {
            this.eLbhX59K.put("search-mt", (ArrayList) data);
            rJCQt16(aAnYcst);
        }
        uTIfLNK0(data.size(), "search-mt", "success");
        List list = (List) this.eLbhX59K.get("search-mt");
        if (list != null) {
            list.size();
        }
    }

    @Override // Wm.MY3jR
    public Object eszJ2B0a(String str, HashMap map, net.one97.paytm.searchv2.model.RFQ3AA8 rfq3aa8, String str2, Continuation continuation) {
        if (rfq3aa8 != null) {
            this.ivfTYNl = rfq3aa8;
        }
        map.put("timeout", this.osx7Pl0E);
        p740yc.RFQ3AA8.eLbhX59K().eszJ2B0a(this, this.eszJ2B0a, str, map, str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.paytm.network.CJRCommonNetworkCall] */
    @Override // Wm.MY3jR
    public Object ivfTYNl(String str, String str2, String str3, Continuation continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AfGFIA afGFIA = new AfGFIA();
        afGFIA.postValue(new Lx1jI.AAnYcst());
        objectRef.element = LNd998w.eszJ2B0a.eszJ2B0a(this.eszJ2B0a, str, str2, str3, new MY3jR(afGFIA, objectRef));
        if (p497q7.LNd998w.dhljW(this.eszJ2B0a)) {
            CJRCommonNetworkCall cJRCommonNetworkCall = (CJRCommonNetworkCall) objectRef.element;
            if (cJRCommonNetworkCall != null) {
                cJRCommonNetworkCall.performNetworkRequest();
            }
            CJRCommonNetworkCall cJRCommonNetworkCall2 = (CJRCommonNetworkCall) objectRef.element;
            if (cJRCommonNetworkCall2 != null) {
                cJRCommonNetworkCall2.setTag("auto_suggest_api_tag");
                return afGFIA;
            }
        } else if (objectRef.element != 0) {
            afGFIA.postValue(new Lx1jI.N1vNRFSd());
        }
        return afGFIA;
    }

    public final Lx1jI mTWLV(IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.searchv2.model.SearchResponse");
        net.one97.paytm.searchv2.model.RFQ3AA8 data = ((net.one97.paytm.searchv2.model.LNd998w) iJRPaytmDataModel).getData();
        if (data == null || data.getDigital() == null) {
            return new Lx1jI.RFQ3AA8(iJRPaytmDataModel);
        }
        return ((data.getDigital() == null || data.getDigital().getPage() == null || data.getDigital().getPage().size() <= 0) ? 0 : data.getDigital().getPage().size()) > 0 ? new Lx1jI.XbU7b(iJRPaytmDataModel) : new Lx1jI.RFQ3AA8(iJRPaytmDataModel);
    }

    @Override // Vm.RFQ3AA8
    public void oZ7qYn() {
        if (this.oZ7qYn) {
            return;
        }
        this.eLbhX59K.put("search-mt", new ArrayList());
        uTIfLNK0(0, "search-mt", "failure");
        rJCQt16(null);
    }

    @Override // Wm.MY3jR
    public Object osx7Pl0E(String str, Continuation continuation) {
        AfGFIA afGFIA = new AfGFIA();
        afGFIA.postValue(new Lx1jI.AAnYcst());
        CJRCommonNetworkCall cJRCommonNetworkCallELbhX59K = LNd998w.eszJ2B0a.eLbhX59K(this.eszJ2B0a, new C0222AAnYcst(afGFIA));
        if (p497q7.LNd998w.dhljW(this.eszJ2B0a)) {
            if (cJRCommonNetworkCallELbhX59K != null) {
                cJRCommonNetworkCallELbhX59K.performNetworkRequest();
                return afGFIA;
            }
        } else if (cJRCommonNetworkCallELbhX59K != null) {
            afGFIA.postValue(new Lx1jI.N1vNRFSd());
        }
        return afGFIA;
    }

    public final void rJCQt16(net.one97.paytm.searchv2.model.AAnYcst aAnYcst) {
        this.aXYSYCVY.postValue(new net.one97.paytm.searchv2.model.MY3jR(new HashMap(this.eLbhX59K), aAnYcst));
    }

    @Override // Vm.RFQ3AA8
    public void rjljd6i() {
        this.oZ7qYn = false;
        this.rjljd6i.postValue(Boolean.TRUE);
    }

    public final void uTIfLNK0(int i10, String eventName, String eventLabel) {
        String verticalName;
        Object pageId;
        String gaKey;
        UserContext context;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        N1vNRFSd digital = this.ivfTYNl.getDigital();
        HashMap map = new HashMap();
        if (digital == null || (verticalName = digital.getVerticalName()) == null) {
            verticalName = "Search";
        }
        map.put("vertical_name", verticalName);
        Object objOyaOvpOs = p740yc.RFQ3AA8.eLbhX59K().oyaOvpOs(this.eszJ2B0a);
        String str = "";
        if (objOyaOvpOs == null) {
            objOyaOvpOs = "";
        }
        map.put(GAUtil.CUSTOMER_ID, objOyaOvpOs);
        String userQuery = this.ivfTYNl.getUserQuery();
        if (userQuery != null) {
            map.put("search_term", userQuery);
        }
        if (digital == null || (pageId = digital.getPageId()) == null) {
            pageId = "";
        }
        map.put(GAUtil.STOREFRONT_ID, pageId);
        map.put(GAUtil.ITEM_COUNT, Integer.valueOf(i10));
        if (digital != null && (context = digital.getContext()) != null && context.getMrequestid() != null) {
            UserContext context2 = digital.getContext();
            String mrequestid = context2 != null ? context2.getMrequestid() : null;
            Intrinsics.checkNotNull(mrequestid, "null cannot be cast to non-null type kotlin.String");
            map.put("request_id", mrequestid);
        }
        map.put("eventName", eventName);
        if ((digital != null ? digital.getPageExp() : null) != null) {
            SFJsonObject pageExp = digital.getPageExp();
            Intrinsics.checkNotNull(pageExp, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.SFJsonObject");
            map.put(GAUtil.KEY_PAGE_EXP, pageExp);
        }
        if (digital != null && (gaKey = digital.getGaKey()) != null) {
            str = gaKey;
        }
        map.put("screenName", str);
        map.put("event_label", eventLabel);
        p740yc.RFQ3AA8.aXYSYCVY().sendCustomEventWithMap("custom_event", map, this.eszJ2B0a);
    }

    public final HomeResponse uYRSwDm(IJRPaytmDataModel iJRPaytmDataModel) {
        net.one97.paytm.homepage.utils.Lx1jI.MY3jR mY3jR = net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl;
        net.one97.paytm.homepage.utils.Lx1jI.MY3jR.osx7Pl0E(mY3jR, "Converting to Home pojo wrt SF" + Thread.currentThread().getName(), false, 2, null);
        HomeResponse homeResponse = iJRPaytmDataModel instanceof Nd.LNd998w ? (HomeResponse) SFGsonUtils.getPojoFromJsonWithoutCoroutine$default(SFGsonUtils.INSTANCE, ((Nd.LNd998w) iJRPaytmDataModel).getRawResponse(), N1vNRFSd.class, false, 4, null) : null;
        if (homeResponse != null) {
            homeResponse.setDataSource(mY3jR.qLLw0g());
        }
        return homeResponse;
    }

    public final void yxejkub(IJRPaytmDataModel model, AfGFIA data) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(data, "data");
        net.one97.paytm.searchv2.model.RFQ3AA8 data2 = ((net.one97.paytm.searchv2.model.LNd998w) model).getData();
        if (data2 == null || data2.getDigital() == null) {
            data.postValue(new Lx1jI.RFQ3AA8(model));
            return;
        }
        if (((data2.getDigital() == null || data2.getDigital().getPage() == null || data2.getDigital().getPage().size() <= 0) ? 0 : data2.getDigital().getPage().size()) > 0) {
            data.postValue(new Lx1jI.XbU7b(model));
        } else {
            data.postValue(new Lx1jI.RFQ3AA8(model));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.paytm.network.CJRCommonNetworkCall] */
    @Override // Wm.MY3jR
    public Object zDWsfFRp(String str, String str2, String str3, Function1 function1, Continuation continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        new AfGFIA().postValue(new Lx1jI.AAnYcst());
        objectRef.element = LNd998w.eszJ2B0a.osx7Pl0E(this.eszJ2B0a, str, str2, str3, new RFQ3AA8(function1, this, objectRef));
        if (p497q7.LNd998w.dhljW(this.eszJ2B0a)) {
            CJRCommonNetworkCall cJRCommonNetworkCall = (CJRCommonNetworkCall) objectRef.element;
            if (cJRCommonNetworkCall != null) {
                cJRCommonNetworkCall.performNetworkRequest();
            }
            CJRCommonNetworkCall cJRCommonNetworkCall2 = (CJRCommonNetworkCall) objectRef.element;
            if (cJRCommonNetworkCall2 != null) {
                cJRCommonNetworkCall2.setTag("voice_search_api_tag");
            }
        } else if (objectRef.element != 0) {
            function1.invoke(new Lx1jI.N1vNRFSd());
        }
        return Unit.INSTANCE;
    }

    @Override // Wm.MY3jR
    public void zPJpxWz() {
        CJRVolley.getRequestQueue(this.eszJ2B0a).cancelAll("auto_suggest_api_tag");
    }
}
