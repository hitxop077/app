package p562sd;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayoutV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.entity.shopping.LayoutType;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.adapter.CJRHomeFragmentWidgetAdapterTravel;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.LksRT6;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.manager.CJRCustomObservableRecyclerView;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class LNd998w extends p562sd.RFQ3AA8 implements SwipeRefreshLayout.JQAVH, CJRHomeFragmentWidgetAdapterTravel.MY3jR {
    public static final Interpolator fhDfH = new u59z72tu.AAnYcst();
    public static final String lMYBjm1Z = "LNd998w";
    public String cOkM2;
    public ViewPager dNE3s;
    public boolean dUMDR3;
    public String egwiL;
    public String fdmP9GD;
    public String gWHlGdCk;
    public String hPPIn;
    public View i2VlO;
    public View iKLSkMU1;
    public boolean jG3Kcwxd;
    public String jac3rpKK;
    public CJRItem lw3QOa;
    public CJRHomeFragmentWidgetAdapterTravel nhkrxQ;
    public RelativeLayout pl7gz;
    public CJRItem pz7TsV;
    public String qLTwSRg;
    public int qfNLGfG;
    public ImageView rNBr2J6;
    public boolean rVVCuD;
    public ViewGroup sRtu3PUY;
    public String unpHX;
    public boolean utI2b6;
    public CJRHomePageV2 vskcqLTQ;
    public WeakReference xINpNt2d;
    public CJRCustomObservableRecyclerView zigsCJW;
    public boolean ca3iT = false;
    public boolean bBHqyf = false;
    public boolean xnFvJEz = false;
    public HashMap ytgMq = new HashMap();
    public boolean kEFka3 = false;
    public boolean gzG2nSGx = false;
    public boolean aunfN = true;
    public boolean lxTJQA = false;
    public boolean c7YX1WU9 = false;
    public int tEbMphw = 0;
    public float vzUOf = 0.0f;
    public boolean tsE7SX = false;
    public final String mmRtg = "Mall";
    public String iAc5tE = "";
    public String jjhZYMmG = "";
    public String xDFeab8G = "";
    public String kTQyJgB = "";
    public final int qIFPdAS = 1;
    public final int rIHX3 = 100;
    public XbU7b pLwVUFgf = XbU7b.UNINITIALIZED;
    public Handler x7Pg0Y = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LNd998w.this.xINpNt2d != null) {
                if (LNd998w.this.xINpNt2d.get() instanceof ScrollView) {
                    ((ScrollView) LNd998w.this.xINpNt2d.get()).scrollTo(0, 0);
                } else if (LNd998w.this.xINpNt2d.get() instanceof NestedScrollView) {
                    ((NestedScrollView) LNd998w.this.xINpNt2d.get()).scrollTo(0, 0);
                } else {
                    LNd998w.this.zigsCJW.scrollToPosition(0);
                }
            }
        }
    }

    /* JADX INFO: renamed from: sd.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2242LNd998w implements PaytmCommonApiListener {
        public C2242LNd998w() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (LNd998w.this.getActivity() == null) {
                return;
            }
            if (LNd998w.this.vskcqLTQ == null) {
                LNd998w.this.pl7gz.setVisibility(8);
            }
            LNd998w lNd998w = LNd998w.this;
            lNd998w.zqnm7T(lNd998w.getActivity().getResources().getString(R.string.unexpected_error_title), LNd998w.this.getActivity().getResources().getString(R.string.unexpected_error_message));
            LNd998w.this.hideProgressBar();
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (LNd998w.this.isAdded() && !LNd998w.this.isDetached() && (iJRPaytmDataModel instanceof CJRHomePageV2)) {
                LNd998w.this.vskcqLTQ = (CJRHomePageV2) iJRPaytmDataModel;
                LNd998w.this.kNsovV(new Gson().toJson(iJRPaytmDataModel));
                LNd998w.this.hideProgressBar();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Handler {
        public MY3jR() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (!LNd998w.this.isAdded() || LNd998w.this.isDetached()) {
                return;
            }
            XbU7b xbU7b = LNd998w.this.pLwVUFgf;
            XbU7b xbU7b2 = XbU7b.IS_PROCESSING;
            if (xbU7b == xbU7b2) {
                return;
            }
            LNd998w.this.pLwVUFgf = xbU7b2;
            if (message.what == 1) {
                LNd998w.this.rVUZ0kT();
            }
            LNd998w.this.pLwVUFgf = XbU7b.IDLE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Function0 {
        public final /* synthetic */ String njNibPNp;

        public N1vNRFSd(String str) {
            this.njNibPNp = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public Unit invoke() {
            if (TextUtils.isEmpty(this.njNibPNp) || !LNd998w.this.isAdded() || LNd998w.this.isDetached()) {
                return null;
            }
            final SanitizedResponseModel sanitizedResponse = SFInterface.INSTANCE.getSanitizedResponse((HomeResponse) new Gson().fromJson(this.njNibPNp, HomeResponse.class), false);
            if (sanitizedResponse == null) {
                return null;
            }
            if (sanitizedResponse.getRvWidgets() != null && sanitizedResponse.getRvWidgets().size() > 0) {
                sanitizedResponse.getRvWidgets();
                for (net.one97.storefront.modal.sfcommon.View view : sanitizedResponse.getRvWidgets()) {
                    if (TextUtils.isEmpty(LNd998w.this.cOkM2)) {
                        LNd998w.this.cOkM2 = view.getGaKey();
                    }
                    if (view.getType().equalsIgnoreCase(ViewHolderFactory.TYPE_H1_BANNER)) {
                        view.setAutoScroll("true");
                        view.setClassName("home");
                        Iterator<Item> it2 = view.getItems().iterator();
                        while (it2.hasNext()) {
                            it2.next().setmClassName("home");
                        }
                    }
                }
            }
            if (LNd998w.this.zigsCJW == null) {
                return null;
            }
            if (LNd998w.this.nhkrxQ == null) {
                LNd998w.this.zigsCJW.post(new Runnable() { // from class: sd.N1vNRFSd
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.zDWsfFRp(sanitizedResponse);
                    }
                });
            } else {
                LNd998w.this.zigsCJW.post(new Runnable() { // from class: sd.XbU7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.ivfTYNl(sanitizedResponse);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        public final /* synthetic */ void ivfTYNl(SanitizedResponseModel sanitizedResponseModel) {
            if (!LNd998w.this.isAdded() || LNd998w.this.isDetached()) {
                return;
            }
            LNd998w.this.nhkrxQ.n84TFkA9(sanitizedResponseModel.getRvWidgets());
        }

        public final /* synthetic */ void zDWsfFRp(SanitizedResponseModel sanitizedResponseModel) {
            if (!LNd998w.this.isAdded() || LNd998w.this.isDetached()) {
                return;
            }
            LNd998w lNd998w = LNd998w.this;
            FragmentActivity activity = lNd998w.getActivity();
            List<net.one97.storefront.modal.sfcommon.View> rvWidgets = sanitizedResponseModel.getRvWidgets();
            FragmentManager childFragmentManager = LNd998w.this.getChildFragmentManager();
            WeakReference weakReference = LNd998w.this.xINpNt2d;
            LNd998w lNd998w2 = LNd998w.this;
            lNd998w.nhkrxQ = new CJRHomeFragmentWidgetAdapterTravel(activity, rvWidgets, childFragmentManager, weakReference, lNd998w2, lNd998w2.jjhZYMmG);
            LNd998w.this.pLwVUFgf = XbU7b.IDLE;
            if (LNd998w.this.rVVCuD) {
                LNd998w.this.gPR8wSDL();
            }
            LNd998w.this.zigsCJW.setAdapter(LNd998w.this.nhkrxQ);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LNd998w.this.loadData();
            LNd998w.this.sRtu3PUY.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum XbU7b {
        UNINITIALIZED,
        IDLE,
        IS_PROCESSING,
        TERMINATED
    }

    public LNd998w() {
    }

    private int getPageCount() {
        if (!iQdQxA()) {
            throw new IllegalStateException("Pagination Not Supported");
        }
        if (this.qfNLGfG == 0) {
            this.qfNLGfG = l67YuttP();
        }
        return this.qfNLGfG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideProgressBar() {
        View view = this.iKLSkMU1;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kNsovV(String str) {
        com.paytm.utility.storage.MY3jR.eszJ2B0a(new N1vNRFSd(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rVUZ0kT() {
        CJRHomeFragmentWidgetAdapterTravel cJRHomeFragmentWidgetAdapterTravel = this.nhkrxQ;
        if (cJRHomeFragmentWidgetAdapterTravel != null) {
            cJRHomeFragmentWidgetAdapterTravel.rJCQt16();
        }
    }

    private void showProgressBar() {
        View view = this.iKLSkMU1;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public void aDAs2Wj() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey(SFMiYa.BUNDLE_EXTRA_CATEGORY_ITEM) && arguments.getSerializable(SFMiYa.BUNDLE_EXTRA_CATEGORY_ITEM) != null) {
                CJRItem cJRItem = (CJRItem) arguments.getSerializable(SFMiYa.BUNDLE_EXTRA_CATEGORY_ITEM);
                this.pz7TsV = cJRItem;
                cJRItem.toString();
            }
            if (arguments.containsKey("first_tab_home")) {
                this.xnFvJEz = arguments.getBoolean("first_tab_home");
            }
            if (arguments.containsKey("bundle_extra_secondary_home")) {
                this.gzG2nSGx = arguments.getBoolean("bundle_extra_secondary_home");
            }
            if (arguments.containsKey("bundle_extra_clp_parallax_animation_required")) {
                this.aunfN = arguments.getBoolean("bundle_extra_clp_parallax_animation_required");
            }
            if (arguments.containsKey(SFMiYa.BUNDLE_EXTRA_SECONDARY_HOME_USER_VISIBLE)) {
                this.c7YX1WU9 = arguments.getBoolean(SFMiYa.BUNDLE_EXTRA_SECONDARY_HOME_USER_VISIBLE);
            }
            if (arguments.containsKey("qrcode_id")) {
                this.unpHX = (String) arguments.getSerializable("qrcode_id");
            }
            if (arguments.containsKey(SFMiYa.AFFILIATE_ID)) {
                this.egwiL = (String) arguments.getSerializable(SFMiYa.AFFILIATE_ID);
            }
            if (arguments.containsKey("timestamp")) {
                this.hPPIn = (String) arguments.getSerializable("timestamp");
            }
            if (arguments.containsKey("deeplink")) {
                this.jac3rpKK = (String) arguments.getSerializable("deeplink");
            }
            if (arguments.containsKey("source")) {
                this.gWHlGdCk = arguments.getString("source", null);
            }
            if (arguments.containsKey(SFMiYa.CALLING_FROM)) {
                this.iAc5tE = arguments.getString(SFMiYa.CALLING_FROM, "");
            }
            if (arguments.containsKey("origin")) {
                this.jjhZYMmG = arguments.getString("origin", "");
            }
            if (arguments.containsKey(SFMiYa.EXTRA_STORE_FRONT_URL_KEY)) {
                this.xDFeab8G = arguments.getString(SFMiYa.EXTRA_STORE_FRONT_URL_KEY, "");
            }
            if (arguments.containsKey("EXTRA_STORE_FRONT_ALTERNATE_URL")) {
                this.kTQyJgB = arguments.getString("EXTRA_STORE_FRONT_ALTERNATE_URL");
            }
            if (arguments.containsKey("DISABLE_PAGINATION")) {
                this.dUMDR3 = arguments.getBoolean("DISABLE_PAGINATION");
            }
            zHXKq7();
        }
    }

    public final void b2Rm3GCi() {
        if (this.pLwVUFgf == XbU7b.IDLE) {
            this.x7Pg0Y.sendEmptyMessageDelayed(1, 100L);
        }
    }

    public final void bbm3Ae8Q() {
        String name;
        String strIQJlO = Lx1jI.iQJlO(getActivity().getApplicationContext());
        if (strIQJlO == null) {
            strIQJlO = "";
        }
        HashMap map = new HashMap();
        map.put(Ac.RFQ3AA8.GTM_KEY_GDR_REFERRER, strIQJlO);
        CJRItem cJRItem = this.pz7TsV;
        if (cJRItem != null && (name = cJRItem.getName()) != null) {
            map.put(Ac.RFQ3AA8.GTM_KEY_CATEGORY_NAME, name);
        }
        net.one97.paytm.gtm.XbU7b.eszJ2B0a(Ac.RFQ3AA8.GTM_EVENT_CATEGORY_SCREEN_LOADED_CATEGORY, map, getActivity());
    }

    public final String dtqdTx(String str) {
        this.fdmP9GD = this.jjhZYMmG;
        CJRItem cJRItem = this.pz7TsV;
        if (cJRItem != null) {
            this.fdmP9GD = cJRItem.getName();
        }
        return PGzD6265.mK94T(getContext(), "Mall".equalsIgnoreCase(this.fdmP9GD) ? "paytm-home" : "Mall", this.fdmP9GD);
    }

    public final void eLTtT(String str, String str2, Map map) {
        showProgressBar();
        new CJRCommonNetworkCallBuilder().setContext(CJRJarvisApplication.getAppContext()).setUrl(str).setScreenName(LNd998w.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setModel(new CJRHomePageV2()).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setType(CJRCommonNetworkCall.MethodType.POST).setRequestBody(str2).setRequestHeaders(map).setPaytmCommonApiListener(new C2242LNd998w()).build().performNetworkRequest();
    }

    public void egPsQi() {
        hideProgressBar();
        CJRHomePageV2 cJRHomePageV2 = this.vskcqLTQ;
        if (cJRHomePageV2 != null) {
            if (!cJRHomePageV2.hasMore()) {
                this.rNBr2J6.setVisibility(0);
                return;
            }
            int i10 = Integer.parseInt(this.vskcqLTQ.getTotalViewCount());
            int i11 = this.qfNLGfG;
            if (i11 < i10) {
                int iL67YuttP = i11 + l67YuttP();
                this.qfNLGfG = iL67YuttP;
                if (iL67YuttP > i10) {
                    this.qfNLGfG = i10;
                }
                if (TextUtils.isEmpty(this.xDFeab8G)) {
                    ii763sXT();
                } else {
                    ujRx4Hw0();
                }
            }
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.JQAVH
    public void gOqrBax() {
        this.ca3iT = false;
        this.bBHqyf = false;
        this.nhkrxQ = null;
        loadData();
    }

    public final void gPR8wSDL() {
        this.utI2b6 = true;
        CJRHomeFragmentWidgetAdapterTravel cJRHomeFragmentWidgetAdapterTravel = this.nhkrxQ;
        if (cJRHomeFragmentWidgetAdapterTravel != null) {
            cJRHomeFragmentWidgetAdapterTravel.jAM6dcNA();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean getUserVisibleHint() {
        return super.getUserVisibleHint();
    }

    public final boolean iQdQxA() {
        return !this.dUMDR3;
    }

    public final void ii763sXT() {
        if (this.pz7TsV == null) {
            zPJpxWz();
            return;
        }
        String strVerQq = verQq();
        if (strVerQq == null) {
            return;
        }
        String strDtqdTx = dtqdTx(strVerQq);
        HashMap mapZgyCN88q = p497q7.LNd998w.zgyCN88q();
        mapZgyCN88q.put("sso_token", p497q7.LNd998w.d3penA(getActivity()));
        if (p497q7.LNd998w.dhljW(getActivity())) {
            eLTtT(strVerQq, strDtqdTx, mapZgyCN88q);
            return;
        }
        if (this.lxTJQA) {
            return;
        }
        this.bBHqyf = false;
        this.ca3iT = false;
        ViewGroup viewGroup = this.sRtu3PUY;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        zPJpxWz();
    }

    public final void k5jtefQd() {
        if (this.xnFvJEz || this.gzG2nSGx) {
            loadData();
        } else if (wfoNLtWI()) {
            this.ca3iT = false;
            this.bBHqyf = false;
            loadData();
        }
    }

    public int l67YuttP() {
        return 5;
    }

    public void loadData() {
        if (getActivity() == null || isDetached() || this.ca3iT || this.bBHqyf) {
            return;
        }
        this.bBHqyf = true;
        p497q7.LNd998w.rCZ0V(lMYBjm1Z, "Loading data");
        if (TextUtils.isEmpty(this.xDFeab8G)) {
            ii763sXT();
        } else {
            ujRx4Hw0();
        }
    }

    @Override // net.one97.paytm.landingpage.adapter.CJRHomeFragmentWidgetAdapterTravel.MY3jR
    public void nimiGA(CJRHomePageItem cJRHomePageItem, int i10, String str, String str2) {
        String strJdF33N = PGzD6265.jdF33N(cJRHomePageItem);
        if (!TextUtils.isEmpty(strJdF33N)) {
            cJRHomePageItem.setCategoryId(strJdF33N);
        }
        if (cJRHomePageItem != null && TextUtils.isEmpty(cJRHomePageItem.getParentItem())) {
            cJRHomePageItem.setParentItem(str2);
        }
        nixfT0(cJRHomePageItem, i10, str);
        if (cJRHomePageItem.getLayoutType().equals(LayoutType.LAYOUT_THIN_BANNER.getName())) {
            LksRT6.aXYSYCVY(getContext(), Ac.RFQ3AA8.GTM_KEY_TRAVEL_OFFERS_SCREEN, Ac.RFQ3AA8.GTM_KEY_TRAVEL_OFFERS, Ac.RFQ3AA8.GTM_KEY_TRAVEL_ACTION_THIN_BANNER_CLICKED, cJRHomePageItem.getItemID(), this.jjhZYMmG);
        } else if (cJRHomePageItem.getLayoutType().equals(LayoutType.LAYOUT_BANNER_2XN.getName())) {
            LksRT6.eLbhX59K(getContext(), Ac.RFQ3AA8.GTM_KEY_TRAVEL_OFFERS_SCREEN, Ac.RFQ3AA8.GTM_KEY_TRAVEL_OFFERS, Ac.RFQ3AA8.GTM_KEY_TRAVEL_ACTION_GRID_CLICKED, cJRHomePageItem.getItemID(), "" + (i10 + 1), this.jjhZYMmG);
        } else if (cJRHomePageItem.getLayoutType().equals(LayoutType.LAYOUT_H1_BANNER.getName())) {
            LksRT6.eLbhX59K(getContext(), Ac.RFQ3AA8.GTM_KEY_TRAVEL_OFFERS_SCREEN, Ac.RFQ3AA8.GTM_KEY_TRAVEL_OFFERS, Ac.RFQ3AA8.GTM_KEY_TRAVEL_ACTION_CAROUSAL_CLICKED, cJRHomePageItem.getItemID(), "" + (i10 + 1), this.jjhZYMmG);
        }
        if (cJRHomePageItem.getURLType().equalsIgnoreCase(SFMiYa.NATIVE)) {
            mEx3H(cJRHomePageItem.getURLType(), cJRHomePageItem, this.fdmP9GD, 0, null, false, "homepage");
        }
    }

    public final void nixfT0(CJRHomePageItem cJRHomePageItem, int i10, String str) {
        if (getActivity() == null || getActivity().getApplicationContext() == null) {
            return;
        }
        if (str != null) {
            cJRHomePageItem.setmContainerInstanceID(str);
        } else {
            cJRHomePageItem.setmContainerInstanceID("");
        }
        net.one97.paytm.gtm.XbU7b.eLbhX59K(cJRHomePageItem, getActivity().getApplicationContext(), i10, LksRT6.eszJ2B0a(this.jjhZYMmG), this.cOkM2 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
    }

    public final String oTNo2() {
        String strVtWRdB6 = !TextUtils.isEmpty(this.xDFeab8G) ? GTMLoader.pGHyP().vtWRdB6(this.xDFeab8G) : "";
        if (strVtWRdB6 == null || TextUtils.isEmpty(strVtWRdB6)) {
            strVtWRdB6 = this.kTQyJgB;
        }
        if (strVtWRdB6 != null) {
            strVtWRdB6 = strVtWRdB6.trim();
        }
        try {
            Uri.Builder builderBuildUpon = Uri.parse(strVtWRdB6).buildUpon();
            builderBuildUpon.appendQueryParameter("page_count", String.valueOf(1));
            builderBuildUpon.appendQueryParameter("views_per_page", String.valueOf(getPageCount()));
            return builderBuildUpon.build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            return strVtWRdB6;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
    }

    @Override // p562sd.RFQ3AA8, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        aDAs2Wj();
        View viewInflate = layoutInflater.inflate(R.layout.secondary_home_layout_travel, (ViewGroup) null);
        this.i2VlO = viewInflate;
        this.pl7gz = (RelativeLayout) viewInflate.findViewById(R.id.container);
        CJRCustomObservableRecyclerView cJRCustomObservableRecyclerView = (CJRCustomObservableRecyclerView) this.i2VlO.findViewById(R.id.home_list);
        this.zigsCJW = cJRCustomObservableRecyclerView;
        cJRCustomObservableRecyclerView.setNestedScrollingEnabled(false);
        PGzD6265.zPJpxWz(lMYBjm1Z, "");
        this.sRtu3PUY = (ViewGroup) this.i2VlO.findViewById(R.id.no_network);
        ImageView imageView = (ImageView) this.i2VlO.findViewById(R.id.iv_scroll_to_top);
        this.rNBr2J6 = imageView;
        imageView.setOnClickListener(new AAnYcst());
        this.gmzPK = (ProgressBar) this.i2VlO.findViewById(R.id.secondary_home_page_item_loading);
        RelativeLayout relativeLayout = (RelativeLayout) this.i2VlO.findViewById(R.id.rel_homepage_loading);
        this.zYD7SXW6 = relativeLayout;
        relativeLayout.setVisibility(8);
        this.iKLSkMU1 = this.i2VlO.findViewById(R.id.progress_bar_recycler);
        this.zigsCJW.setLayoutManager(new LinearLayoutManager(getActivity().getBaseContext()));
        this.i2VlO.findViewById(R.id.network_retry_btn).setOnClickListener(new RFQ3AA8());
        if (getArguments() != null) {
            if (getArguments().containsKey(SFMiYa.BUNDLE_EXTRA_CATEGORY_ITEM) && getArguments().getSerializable(SFMiYa.BUNDLE_EXTRA_CATEGORY_ITEM) != null) {
                CJRItem cJRItem = (CJRItem) getArguments().getSerializable(SFMiYa.BUNDLE_EXTRA_CATEGORY_ITEM);
                this.pz7TsV = cJRItem;
                cJRItem.toString();
            }
            this.rVVCuD = getArguments().getBoolean("trigger-impression-on-visibility", false);
            this.dUMDR3 = getArguments().getBoolean("disable-pagination", false);
            this.jG3Kcwxd = getArguments().getBoolean("is-offer", false);
        }
        TypedValue typedValue = new TypedValue();
        if (getActivity() != null && getActivity().getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true)) {
            int iComplexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
            this.tEbMphw = iComplexToDimensionPixelSize;
            this.vzUOf = iComplexToDimensionPixelSize * 3;
        }
        if (getArguments() != null) {
            if (getArguments().getBoolean(SFMiYa.KEY_ACTIONBAR_HEIGHT_PADDING_REQURED) && getArguments().getBoolean(SFMiYa.KEY_ACTIONBAR_HEIGHT_PADDING_REQURED_AT_BOTTOM)) {
                View view = this.i2VlO;
                int i10 = this.tEbMphw;
                view.setPadding(0, i10, 0, i10);
            } else if (getArguments().getBoolean(SFMiYa.KEY_ACTIONBAR_HEIGHT_PADDING_REQURED)) {
                this.i2VlO.setPadding(0, this.tEbMphw, 0, 0);
            }
        }
        this.qLTwSRg = O0DWnU.oZ7qYn(getActivity());
        return this.i2VlO;
    }

    @Override // p562sd.RFQ3AA8, androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.zigsCJW != null) {
            this.zigsCJW = null;
        }
        super.onDestroy();
    }

    @Override // p562sd.RFQ3AA8, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.i2VlO = null;
        this.rNBr2J6 = null;
        this.sRtu3PUY = null;
        this.gmzPK = null;
        try {
            CJRHomeFragmentWidgetAdapterTravel cJRHomeFragmentWidgetAdapterTravel = this.nhkrxQ;
            if (cJRHomeFragmentWidgetAdapterTravel != null) {
                cJRHomeFragmentWidgetAdapterTravel.rtsRj();
            }
            CJRHomePageV2 cJRHomePageV2 = this.vskcqLTQ;
            if (cJRHomePageV2 != null) {
                cJRHomePageV2.getmPage().clear();
                ArrayList<CJRHomePageLayoutV2> mobileLayoutList = this.vskcqLTQ.getMobileLayoutList();
                Iterator<CJRHomePageLayoutV2> it2 = mobileLayoutList.iterator();
                while (it2.hasNext()) {
                    it2.next().getHomePageItemList().clear();
                }
                mobileLayoutList.clear();
            }
            ViewPager viewPager = this.dNE3s;
            if (viewPager != null) {
                viewPager.removeAllViews();
                this.dNE3s = null;
            }
            this.vskcqLTQ = null;
            this.zYD7SXW6 = null;
            if (this.nhkrxQ != null) {
                this.nhkrxQ = null;
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        catQJwg();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // p562sd.RFQ3AA8, androidx.fragment.app.Fragment
    public void onResume() {
        ProgressBar progressBar = this.gmzPK;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        super.onResume();
        if (getUserVisibleHint() && this.jG3Kcwxd) {
            k5jtefQd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z10) {
        super.setUserVisibleHint(z10);
        if (z10) {
            if (this.xnFvJEz) {
                this.kEFka3 = true;
                try {
                    bbm3Ae8Q();
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            if (isResumed() && this.jG3Kcwxd) {
                k5jtefQd();
            }
        }
    }

    public final void ujRx4Hw0() {
        String strOTNo2 = oTNo2();
        if (getActivity() == null || strOTNo2 == null || TextUtils.isEmpty(this.xDFeab8G)) {
            return;
        }
        String strDtqdTx = dtqdTx(this.xDFeab8G);
        HashMap mapZgyCN88q = p497q7.LNd998w.zgyCN88q();
        mapZgyCN88q.put("sso_token", p497q7.LNd998w.d3penA(getActivity()));
        if (p497q7.LNd998w.dhljW(getActivity())) {
            eLTtT(strOTNo2, strDtqdTx, mapZgyCN88q);
            return;
        }
        if (this.lxTJQA) {
            return;
        }
        this.bBHqyf = false;
        this.ca3iT = false;
        ViewGroup viewGroup = this.sRtu3PUY;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        zPJpxWz();
    }

    public final String verQq() {
        String url = this.pz7TsV.getURL();
        if (!URLUtil.isValidUrl(url)) {
            Lx1jI.iu8f9oI(getActivity(), getResources().getString(R.string.error), getResources().getString(R.string.msg_invalid_url));
            return null;
        }
        CPitRVD.aXYSYCVY(getActivity().getApplicationContext()).wtGiK9b("home_url", url, true);
        if (url != null) {
            url = url.trim();
        }
        try {
            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
            builderBuildUpon.appendQueryParameter("page_count", String.valueOf(1));
            builderBuildUpon.appendQueryParameter("views_per_page", String.valueOf(getPageCount()));
            return builderBuildUpon.build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            return url;
        }
    }

    public final boolean wfoNLtWI() {
        String strOZ7qYn = O0DWnU.oZ7qYn(getActivity());
        boolean z10 = true;
        if ((!TextUtils.isEmpty(this.qLTwSRg) || TextUtils.isEmpty(strOZ7qYn)) && ((TextUtils.isEmpty(this.qLTwSRg) || !TextUtils.isEmpty(strOZ7qYn)) && (TextUtils.isEmpty(this.qLTwSRg) || TextUtils.isEmpty(strOZ7qYn) || this.qLTwSRg.equalsIgnoreCase(strOZ7qYn)))) {
            z10 = false;
        }
        this.qLTwSRg = strOZ7qYn;
        return z10;
    }

    public void xUx1Ru() {
        if (this.nhkrxQ != null) {
            b2Rm3GCi();
        }
    }

    public final void zHXKq7() {
        CJRItem cJRItem = (CJRItem) getArguments().getSerializable("extra_home_data");
        this.lw3QOa = cJRItem;
        if (cJRItem != null) {
            this.ytgMq.put("search_type", cJRItem.getSearchType());
            this.ytgMq.put("search_category", this.lw3QOa.getSearchCategory());
            this.ytgMq.put("search_term", this.lw3QOa.getSearchTerm());
            this.ytgMq.put("search_result_type", this.lw3QOa.getSearchResultType());
        }
    }

    public void zPJpxWz() {
        RelativeLayout relativeLayout = this.zYD7SXW6;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            return;
        }
        this.zYD7SXW6.setVisibility(8);
    }

    public final void zqnm7T(String str, String str2) {
        ViewGroup viewGroup = this.sRtu3PUY;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ((TextView) this.sRtu3PUY.findViewById(R.id.no_network_title)).setText(str);
        ((TextView) this.sRtu3PUY.findViewById(R.id.no_network_message)).setText(str2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!this.jG3Kcwxd) {
            k5jtefQd();
        }
        LksRT6.aXYSYCVY(getContext(), Ac.RFQ3AA8.GTM_KEY_TRAVEL_OFFERS_SCREEN, Ac.RFQ3AA8.GTM_KEY_TRAVEL_OFFERS, gVZkz.cLnH, null, this.jjhZYMmG);
    }

    public LNd998w(E9.MY3jR mY3jR, WeakReference weakReference) {
        this.xINpNt2d = weakReference;
    }

    @Override // net.one97.paytm.widget.EditView.AAnYcst
    public void onEditViewClick(View view) {
    }

    @Override // net.one97.paytm.LV4CzgpJ
    public void zYD7SXW6(IJRPaytmDataModel iJRPaytmDataModel, String str) {
    }
}
