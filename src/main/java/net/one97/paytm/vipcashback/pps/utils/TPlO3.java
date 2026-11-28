package net.one97.paytm.vipcashback.pps.utils;

import Oa.zP.COsHXoE;
import Z1.RXa.UMYqOM;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.CashBackTxnOrderStatus;
import net.one97.paytm.common.entity.vipcashback.CashbackAllCards;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.common.entity.vipcashback.Data;
import net.one97.paytm.common.entity.vipcashback.GoldCoinShareConfigStore;
import net.one97.paytm.common.entity.vipcashback.GratificationDataModel;
import net.one97.paytm.common.entity.vipcashback.ProtipData;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardFluxModel;
import net.one97.paytm.common.entity.vipcashback.ScratchCardSectionListData;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.vipcashback.helper.ScratchCardPluginView;
import net.one97.paytm.vipcashback.pps.activity.V4ScratchCardCarouselActivity;
import net.one97.paytm.vipcashback.pps.view.PPSCustomScratchableRelativeLayout;
import net.one97.paytm.vipcashback.pps.viewModel.V4PostTxnCashbackViewModel;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import org.json.JSONObject;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class TPlO3 implements androidx.lifecycle.VaiTyLF, aq.RFQ3AA8.AAnYcst, net.one97.paytm.referral.utility.AAnYcst {
    public boolean bBHqyf;
    public HashMap c7YX1WU9;
    public boolean cOkM2;
    public View ca3iT;
    public ScratchCardPluginView dNE3s;
    public boolean egwiL;
    public W7Cnq5 fdmP9GD;
    public boolean gWHlGdCk;
    public DealOfferViewModel gmzPK;
    public String hPPIn;
    public V4PostTxnCashbackViewModel i2VlO;
    public final Lazy iAc5tE;
    public final Function0 iKLSkMU1;
    public boolean jac3rpKK;
    public String jjhZYMmG;
    public by9d0b1.AAnYcst kEFka3;
    public final Function4 kTQyJgB;
    public boolean lw3QOa;
    public String mmRtg;
    public boolean nhkrxQ;
    public p029aq.RFQ3AA8 pz7TsV;
    public int qLTwSRg;
    public final N1vNRFSd qfNLGfG;
    public boolean rNBr2J6;
    public boolean sRtu3PUY;
    public String tEbMphw;
    public boolean tsE7SX;
    public boolean unpHX;
    public FragmentActivity vo5p9AUA;
    public SFContainer vskcqLTQ;
    public boolean vzUOf;
    public final Function1 xDFeab8G;
    public Lx1jI xINpNt2d;
    public p029aq.GU39Hcg xnFvJEz;
    public int ytgMq;
    public ScratchCardViewModel zYD7SXW6;
    public View zigsCJW;
    public static final MY3jR pl7gz = new MY3jR(null);
    public static final int dUMDR3 = 8;
    public static String utI2b6 = "";
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR njNibPNp = new net.one97.paytm.referral.utility.MY3jR(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()));
    public String gzG2nSGx = "PPS_REVAMP";
    public final String aunfN = "init";
    public final String lxTJQA = "v7ApiCall";

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[XbU7b.values().length];
            try {
                iArr[XbU7b.HIDE_PLUGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XbU7b.SKIP_BLNT_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[XbU7b.SHOW_DUMMY_ANIMATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b aXYSYCVY(boolean z10, boolean z11) {
            if (z10 && z11) {
                return XbU7b.HIDE_PLUGIN;
            }
            return z10 ? XbU7b.SKIP_BLNT_CARD : XbU7b.SHOW_DUMMY_ANIMATION;
        }

        public final void eLbhX59K(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            TPlO3.utI2b6 = str;
        }

        public final String eszJ2B0a() {
            return TPlO3.utI2b6;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SFDataObserver {
        public N1vNRFSd() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationFailure(RequestType requestType, Throwable th2) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            TPlO3.this.r5PETn().dSqtT(requestType, th2);
            super.onSanitizationFailure(requestType, th2);
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            String type;
            String type2;
            String string;
            SFJsonObject propertiesMap;
            Object orDefault;
            SFJsonObject propertiesMap2;
            String string2;
            SFJsonObject propertiesMap3;
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            GoldCoinShareConfigStore.INSTANCE.applyFromStorefrontWidgets(data.getRvWidgets());
            List<net.one97.storefront.modal.sfcommon.View> rvWidgets = data.getRvWidgets();
            if (rvWidgets != null) {
                for (net.one97.storefront.modal.sfcommon.View view : rvWidgets) {
                    String str = "";
                    if (view == null || (type = view.getType()) == null) {
                        type = "";
                    }
                    if (Intrinsics.areEqual("custom", type)) {
                        if (view == null || (propertiesMap3 = view.getPropertiesMap()) == null || (orDefault = propertiesMap3.getOrDefault((Object) "custom_type", (Object) "")) == null) {
                            orDefault = "";
                        }
                        if (Intrinsics.areEqual("pro_tip_info", orDefault)) {
                            if (view != null && (propertiesMap2 = view.getPropertiesMap()) != null && (string2 = propertiesMap2.getString("pro_tip_data")) != null) {
                                str = string2;
                            }
                            if (str.length() > 0) {
                                CommonUtility.eszJ2B0a.r5PETn(str);
                            }
                        }
                    }
                    if (view == null || (type2 = view.getType()) == null) {
                        type2 = "";
                    }
                    if (Intrinsics.areEqual("custom", type2)) {
                        if (Intrinsics.areEqual("blnt_pro_tip_info", (view == null || (propertiesMap = view.getPropertiesMap()) == null) ? null : propertiesMap.getOrDefault((Object) "custom_type", (Object) ""))) {
                            SFJsonObject propertiesMap4 = view.getPropertiesMap();
                            if (propertiesMap4 != null && (string = propertiesMap4.getString("blnt_pro_tip_data")) != null) {
                                str = string;
                            }
                            if (str.length() > 0) {
                                CommonUtility.eszJ2B0a.o2Yc6s8(str);
                            }
                        }
                    }
                }
            }
            TPlO3.this.aJzbOa5L(data.getRvWidgets());
            TPlO3.this.jNLC3lHE(data.getRvWidgets());
            TPlO3.this.r5PETn().xtDvlagA(requestType, data);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ ScratchCardFluxModel $scratchCardFluxModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ScratchCardFluxModel scratchCardFluxModel, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$scratchCardFluxModel = scratchCardFluxModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TPlO3.this.new RFQ3AA8(this.$scratchCardFluxModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                C6.AAnYcst pref = CashbackPreferenceUtility.INSTANCE.getPref(TPlO3.this.u4hrVG5i());
                if (Intrinsics.areEqual(pref.bsO5Vo("spin_wheel_caching_key", "", false), "")) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(this.$scratchCardFluxModel.getUniqueId(), p497q7.ZQB7k.eszJ2B0a.ivfTYNl());
                    pref.wtGiK9b("spin_wheel_caching_key", jSONObject.toString(), false);
                } else {
                    String strBsO5Vo = pref.bsO5Vo("spin_wheel_caching_key", "", false);
                    JSONObject jSONObject2 = strBsO5Vo != null ? new JSONObject(strBsO5Vo) : null;
                    if (jSONObject2 != null && (!jSONObject2.has(this.$scratchCardFluxModel.getUniqueId()))) {
                        jSONObject2.put(this.$scratchCardFluxModel.getUniqueId(), p497q7.ZQB7k.eszJ2B0a.ivfTYNl());
                        pref.wtGiK9b("spin_wheel_caching_key", jSONObject2.toString(), false);
                    }
                }
            } catch (Exception unused) {
                TPlO3.this.cSo0B();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public TPlO3() {
        Boolean bool = Boolean.FALSE;
        this.c7YX1WU9 = MapsKt.hashMapOf(TuplesKt.to("init", bool), TuplesKt.to("v7ApiCall", bool));
        this.hPPIn = "";
        this.tEbMphw = "";
        this.mmRtg = "";
        this.iAc5tE = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.vipcashback.pps.utils.AfGFIA
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TPlO3.iQJlO());
            }
        });
        this.jjhZYMmG = "";
        this.xDFeab8G = new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.FsJiNjAN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.pwNLHN6(this.njNibPNp, (Zp.AAnYcst) obj);
            }
        };
        this.kTQyJgB = new Function4() { // from class: net.one97.paytm.vipcashback.pps.utils.AL02fFI
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TPlO3.yRR2N(this.njNibPNp, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (ViewGroup) obj3, (ScratchCardData) obj4);
            }
        };
        this.qfNLGfG = new N1vNRFSd();
        this.iKLSkMU1 = new Function0() { // from class: net.one97.paytm.vipcashback.pps.utils.VX4rr
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TPlO3.n40GqHTQ(this.njNibPNp);
            }
        };
    }

    private final View aB0u11(String str) {
        try {
            if (r5PETn().getMainViewPager().getCurrentItem() >= 0 && r5PETn().getMainViewPager().getCurrentItem() < pfHToxF().nuVNgEgU().size()) {
                ScratchCardData scratchCardData = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), r5PETn().getMainViewPager().getCurrentItem());
                if (Intrinsics.areEqual(str, scratchCardData != null ? scratchCardData.scratchCardId : null)) {
                    View childAt = r5PETn().getMainViewPager().getChildAt(0);
                    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                    RecyclerView.VI3TfJlk layoutManager = ((RecyclerView) childAt).getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    return ((LinearLayoutManager) layoutManager).findViewByPosition(r5PETn().getMainViewPager().getCurrentItem());
                }
            }
            return null;
        } catch (Exception e10) {
            net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a(this.gzG2nSGx, "getCurrentScratchCardView: failed to get view", e10);
            return null;
        }
    }

    public static final Unit ajI4U(TPlO3 tPlO3, ScratchCardData scratchCardData) {
        tPlO3.ax4dV("V4PostTxnCashbackHelper ->   v4PostTxnCashbackViewModel._dummyBetterLuckCard -> Dummy Response received -> scratchCardData " + scratchCardData);
        MY3jR mY3jR = pl7gz;
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        int i10 = AAnYcst.eszJ2B0a[mY3jR.aXYSYCVY(n1vNRFSd.qTUhfZ(), n1vNRFSd.yRR2N()).ordinal()];
        if (i10 == 1) {
            tPlO3.h50zL1N();
        } else if (i10 == 2) {
            tPlO3.ouycaSm();
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNull(scratchCardData);
            tPlO3.pIeOLUO0(scratchCardData, true);
        }
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = tPlO3.i2VlO;
        if (v4PostTxnCashbackViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            v4PostTxnCashbackViewModel = null;
        }
        v4PostTxnCashbackViewModel.bbHLTg0();
        return Unit.INSTANCE;
    }

    public static final Unit akPTh9t(TPlO3 tPlO3, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
            tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver -> dealOfferViewModel.basicObservable.pagniatedDataobservable -> Pagination event from dealOfferViewModel");
            Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
            p029aq.RFQ3AA8 rfq3aa8 = null;
            ArrayList arrayList = objEszJ2B0a instanceof ArrayList ? (ArrayList) objEszJ2B0a : null;
            if (arrayList == null) {
                return Unit.INSTANCE;
            }
            if (arrayList.isEmpty()) {
                return Unit.INSTANCE;
            }
            int size = tPlO3.pfHToxF().nuVNgEgU().size();
            tPlO3.pfHToxF().ytuWpJ(arrayList);
            if (tPlO3.pz7TsV != null) {
                if (tPlO3.kuaYnerb()) {
                    int size2 = tPlO3.pfHToxF().nuVNgEgU().size() - size;
                    if (size2 > 0) {
                        p029aq.RFQ3AA8 rfq3aa9 = tPlO3.pz7TsV;
                        if (rfq3aa9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
                            rfq3aa9 = null;
                        }
                        rfq3aa9.rtsRj(tPlO3.pfHToxF().nuVNgEgU());
                        p029aq.RFQ3AA8 rfq3aa10 = tPlO3.pz7TsV;
                        if (rfq3aa10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
                        } else {
                            rfq3aa8 = rfq3aa10;
                        }
                        rfq3aa8.notifyItemRangeInserted(size, size2);
                    }
                } else {
                    p029aq.RFQ3AA8 rfq3aa11 = tPlO3.pz7TsV;
                    if (rfq3aa11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
                    } else {
                        rfq3aa8 = rfq3aa11;
                    }
                    rfq3aa8.notifyItemInserted(tPlO3.pfHToxF().nuVNgEgU().size());
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final void asrpyB() {
        SFContainer sFContainer = this.vskcqLTQ;
        if (sFContainer != null) {
            if (sFContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfInstance");
                sFContainer = null;
            }
            SFContainer.DefaultImpls.deAttachObserver$default(sFContainer, this.qfNLGfG, false, 2, null);
        }
    }

    private final void ax4dV(String str) {
        String str2;
        String buildType = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBuildType();
        if (buildType != null) {
            int iHashCode = buildType.hashCode();
            if (iHashCode == -1897523141) {
                buildType.equals(SDKConstants.KEY_STAGING_API);
                return;
            }
            if (iHashCode == 95458899) {
                str2 = "debug";
            } else if (iHashCode != 547382528) {
                return;
            } else {
                str2 = "launchtime";
            }
            buildType.equals(str2);
        }
    }

    public static final Unit bYzRfh(final TPlO3 tPlO3, final ScratchCardFluxModel scratchCardFluxModel) {
        Intrinsics.checkNotNullParameter(scratchCardFluxModel, "scratchCardFluxModel");
        String status = scratchCardFluxModel.getStatus();
        if (Intrinsics.areEqual(status, "incomplete")) {
            tPlO3.vzUOf = true;
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            FragmentActivity fragmentActivityU4hrVG5i = tPlO3.u4hrVG5i();
            String uniqueId = scratchCardFluxModel.getUniqueId();
            if (uniqueId == null) {
                uniqueId = "";
            }
            companion.pv6OM(fragmentActivityU4hrVG5i, "cashback_offers", "/cashback-landing", "spin_banner_incomplete", CollectionsKt.arrayListOf("", uniqueId));
        } else if (Intrinsics.areEqual(status, "complete")) {
            if (tPlO3.gmzPK == null) {
                Ac.HicDZW.zDWsfFRp(new Exception("V4 spin wheel COMPLETE: dealOfferViewModel not initialized"));
                return Unit.INSTANCE;
            }
            String str = "";
            CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
            FragmentActivity fragmentActivityU4hrVG5i2 = tPlO3.u4hrVG5i();
            DealOfferViewModel dealOfferViewModelSgCXktTD = tPlO3.sgCXktTD();
            String uniqueId2 = scratchCardFluxModel.getUniqueId();
            if (uniqueId2 == null) {
                uniqueId2 = str;
            }
            String strFxjjp3L = dealOfferViewModelSgCXktTD.fxjjp3L(uniqueId2);
            String uniqueId3 = scratchCardFluxModel.getUniqueId();
            companion2.pv6OM(fragmentActivityU4hrVG5i2, "cashback_offers", "/cashback-landing", "spin_banner_completed", CollectionsKt.arrayListOf(strFxjjp3L, uniqueId3 != null ? uniqueId3 : ""));
            tPlO3.pRC4y(scratchCardFluxModel);
            tPlO3.sgCXktTD().rJZoEBN(scratchCardFluxModel.getUniqueId(), scratchCardFluxModel.getStatus());
            tPlO3.vzUOf = true;
            tPlO3.u4hrVG5i().runOnUiThread(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.I1KGSb0S
                @Override // java.lang.Runnable
                public final void run() {
                    TPlO3.fDw2PHn(this.njNibPNp, scratchCardFluxModel);
                }
            });
        }
        return Unit.INSTANCE;
    }

    private final void bzHsCEa(ScratchCardData scratchCardData) {
        String str;
        FragmentActivity fragmentActivityU4hrVG5i = u4hrVG5i();
        ArrayList arrayListOZuW0 = oZuW0(scratchCardData);
        if (scratchCardData == null || (str = scratchCardData.originalRedeemptionType) == null) {
            str = "";
        }
        arrayListOZuW0.add(str);
        arrayListOZuW0.add("");
        arrayListOZuW0.add("");
        arrayListOZuW0.add("");
        arrayListOZuW0.add("");
        String str2 = scratchCardData.voucher_brand_description;
        arrayListOZuW0.add(str2 != null ? str2 : "");
        Unit unit = Unit.INSTANCE;
        mnnFu(fragmentActivityU4hrVG5i, "cashback_offers", "ads_deal_viewed", arrayListOZuW0, this.bBHqyf ? "new_mt_post_txn_screen_sdk" : "new_mt_post_txn_screen_sdk_carousel", "cashback");
    }

    public static final Unit cNOKsX(boolean z10, TPlO3 tPlO3, ScratchCardData scratchCardData, ScratchCardData item) {
        TPlO3 tPlO4;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = null;
        if (z10) {
            tPlO3.ax4dV("V4PostTxnCashbackHelper -> Dummy Card Scratching Event received");
            scratchCardData.isCardScratched = true;
            scratchCardData.isCardViewed = true;
            tPlO4 = tPlO3;
            tPlO4.mnnFu(tPlO3.u4hrVG5i(), "cashback_offers", "primary_scratch_card_scratched", oG3PNj(tPlO3, 0, item, null, 5, null), "new_mt_post_txn_screen_sdk", "cashback");
            tPlO4.sRtu3PUY = true;
            String str = tPlO4.jjhZYMmG;
            if (str == null || str.length() == 0 || !Tp.N1vNRFSd.eszJ2B0a.nyeBEo()) {
                tPlO4.pfHToxF().get_scratchCardSingle().postValue(scratchCardData);
            } else if (tPlO4.bBHqyf) {
                tPlO4.pfHToxF().gQqCm(CommonMethods.eszJ2B0a.oFBLnx7());
                V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = tPlO4.i2VlO;
                if (v4PostTxnCashbackViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
                    v4PostTxnCashbackViewModel = null;
                }
                tPlO4.nTsRtF9(0, v4PostTxnCashbackViewModel.getPrimaryCardData());
            }
        } else {
            tPlO4 = tPlO3;
            tPlO4.ax4dV("V4PostTxnCashbackHelper -> Original Scratch Card Scratching Event received");
            tPlO4.ueK9oLv(1, 0, item);
        }
        View view2 = tPlO4.zigsCJW;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryCardView");
        } else {
            view = view2;
        }
        ((PPSCustomScratchableRelativeLayout) view.findViewById(Mp.W7Cnq5.v4scratch_view)).eLbhX59K();
        return Unit.INSTANCE;
    }

    public static final void cn2fu(TPlO3 tPlO3, CJRCommonNetworkCall cJRCommonNetworkCall) {
        if (!tPlO3.lw3QOa || cJRCommonNetworkCall == null) {
            return;
        }
        CommonMethods.eszJ2B0a.elpzZmY(tPlO3.u4hrVG5i(), cJRCommonNetworkCall, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, java.lang.Object] */
    public static final void dhljW(final TPlO3 tPlO3, net.one97.paytm.vipcashback.utils.Qq2TyU2J qq2TyU2J, Pair pair) {
        String str;
        String str2;
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver -> scratchCardViewModel.adsApiTriggered -> Event received :" + tPlO3.bBHqyf);
        if (pair == null) {
            return;
        }
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver -> scratchCardViewModel.adsApiTriggered -> Event received with pair data :" + tPlO3.bBHqyf);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = ((Number) pair.getFirst()).intValue();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? second = pair.getSecond();
        objectRef.element = second;
        if (tPlO3.m8rcW6(intRef.element, (ScratchCardData) second)) {
            tPlO3.ax4dV("V4PostTxnCashbackHelper -> adsApiTriggered skipped (merge already done for " + ((ScratchCardData) objectRef.element).scratchCardId + ")");
            return;
        }
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        if (companion.rD35B((ScratchCardData) objectRef.element)) {
            tPlO3.ax4dV("V4PostTxnCashbackHelper -> adsApiTriggered skipped (share CTA visible for " + ((ScratchCardData) objectRef.element).scratchCardId + ")");
            if (tPlO3.bBHqyf) {
                tPlO3.sRtu3PUY = true;
                if (tPlO3.cOkM2) {
                    tPlO3.pCNha();
                    return;
                }
                return;
            }
            return;
        }
        T t10 = objectRef.element;
        if (!((ScratchCardData) t10).isBetterLuck && !((ScratchCardData) t10).luckyDraw.booleanValue()) {
            T t11 = objectRef.element;
            if (!((ScratchCardData) t11).isAssured && StringsKt.equals("Paytm.Ads", ((ScratchCardData) t11).type, true)) {
                String originalRedeemptionType = ((ScratchCardData) objectRef.element).originalRedeemptionType;
                Intrinsics.checkNotNullExpressionValue(originalRedeemptionType, "originalRedeemptionType");
                if (companion.rCZ0V(originalRedeemptionType)) {
                    FragmentActivity fragmentActivityU4hrVG5i = tPlO3.u4hrVG5i();
                    T t12 = objectRef.element;
                    tPlO3.mnnFu(fragmentActivityU4hrVG5i, "cashback_offers", "ads_deal_requested", CollectionsKt.arrayListOf("", ((ScratchCardData) t12).originalRedeemptionType, "", "", ((ScratchCardData) t12).type), tPlO3.bBHqyf ? "new_mt_post_txn_screen_sdk" : "new_mt_post_txn_screen_sdk_carousel", "cashback");
                    ScratchCardViewModel scratchCardViewModelPfHToxF = tPlO3.pfHToxF();
                    int i10 = intRef.element;
                    T t13 = objectRef.element;
                    String str3 = ((ScratchCardData) t13).txnId;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = ((ScratchCardData) t13).txnSource;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = ((ScratchCardData) t13).type;
                    if (str5 == null) {
                        str5 = "";
                    }
                    String str6 = ((ScratchCardData) t13).gratification_id;
                    if (str6 == null) {
                        str6 = "";
                    }
                    String str7 = ((ScratchCardData) t13).originalRedeemptionType;
                    if (str7 == null) {
                        str2 = str6;
                        str = "";
                    } else {
                        String str8 = str6;
                        str = str7;
                        str2 = str8;
                    }
                    scratchCardViewModelPfHToxF.um2Aw(i10, str3, str4, str5, str2, str);
                    return;
                }
            }
        }
        T t14 = objectRef.element;
        if (!((ScratchCardData) t14).isBetterLuck && !((ScratchCardData) t14).luckyDraw.booleanValue()) {
            T t15 = objectRef.element;
            if (!((ScratchCardData) t15).isAssured && StringsKt.equals("SUPERCASH", ((ScratchCardData) t15).type, true) && "GOLDCOINS".equals(((ScratchCardData) objectRef.element).originalRedeemptionType)) {
                Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
                if (qq2TyU2J.eszJ2B0a("merge_deal_promo", n1vNRFSd.aXYSYCVY())) {
                    qq2TyU2J.eLbhX59K("merge_deal_promo", n1vNRFSd.aXYSYCVY(), new Function0() { // from class: net.one97.paytm.vipcashback.pps.utils.EY5bX
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TPlO3.pXVfQS(this.njNibPNp, intRef, objectRef);
                        }
                    });
                    return;
                }
            }
        }
        T t16 = objectRef.element;
        if (!((ScratchCardData) t16).isBetterLuck && !((ScratchCardData) t16).luckyDraw.booleanValue()) {
            T t17 = objectRef.element;
            if (!((ScratchCardData) t17).isAssured && StringsKt.equals("SUPERCASH", ((ScratchCardData) t17).type, true) && "GOLDCOINS".equals(((ScratchCardData) objectRef.element).originalRedeemptionType)) {
                int i11 = intRef.element;
                String str9 = ((ScratchCardData) objectRef.element).type;
                if (str9 == null) {
                    str9 = "";
                }
                tPlO3.o8XBpFs(i11, str9, tPlO3.iKLSkMU1, Tp.N1vNRFSd.eszJ2B0a.aNB31q());
                return;
            }
        }
        if (tPlO3.bBHqyf) {
            tPlO3.sRtu3PUY = true;
            if (tPlO3.cOkM2) {
                tPlO3.pCNha();
            }
        }
    }

    public static final Unit e0iijGfH(TPlO3 tPlO3) {
        tPlO3.jcL6PiUV();
        return Unit.INSTANCE;
    }

    public static final Unit e13FQ6(TPlO3 tPlO3, ScratchCardData scratchCardData) {
        tPlO3.ax4dV("V4PostTxnCashbackHelper ->  v4PostTxnCashbackViewModel._openScratchCardV7 -> v7 Response received -> scratchCardData " + scratchCardData);
        Intrinsics.checkNotNull(scratchCardData);
        tPlO3.pIeOLUO0(scratchCardData, false);
        CommonUtility.eszJ2B0a.pfHToxF(1);
        net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp.osx7Pl0E();
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = tPlO3.i2VlO;
        if (v4PostTxnCashbackViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            v4PostTxnCashbackViewModel = null;
        }
        v4PostTxnCashbackViewModel.bbHLTg0();
        return Unit.INSTANCE;
    }

    public static final void eeGvX4e(TPlO3 tPlO3, ScratchCardData scratchCardData, Function0 function0) {
        if (!tPlO3.u4hrVG5i().isFinishing() && !tPlO3.u4hrVG5i().isDestroyed()) {
            ScratchCardPluginView scratchCardPluginView = tPlO3.dNE3s;
            V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = null;
            if (scratchCardPluginView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
                scratchCardPluginView = null;
            }
            scratchCardPluginView.ajI4U("", tPlO3.ca3iT, null, scratchCardData);
            V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel2 = tPlO3.i2VlO;
            if (v4PostTxnCashbackViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
                v4PostTxnCashbackViewModel2 = null;
            }
            scratchCardData.childScratchCardDataItem = v4PostTxnCashbackViewModel2.getPrimaryCardData();
            V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel3 = tPlO3.i2VlO;
            if (v4PostTxnCashbackViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            } else {
                v4PostTxnCashbackViewModel = v4PostTxnCashbackViewModel3;
            }
            v4PostTxnCashbackViewModel.znIff(scratchCardData);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final Unit elpzZmY(TPlO3 tPlO3, String scratchCardIdsList) {
        Intrinsics.checkNotNullParameter(scratchCardIdsList, "scratchCardIdsList");
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> ScratchCardIdEventFluxSubscriber -> scratchCardIdsList received on New PPS Carousel screen coming from direct deeplink: " + scratchCardIdsList);
        tPlO3.tF6en9aP(scratchCardIdsList);
        return Unit.INSTANCE;
    }

    public static final void fDw2PHn(final TPlO3 tPlO3, ScratchCardFluxModel scratchCardFluxModel) {
        p029aq.RFQ3AA8 rfq3aa8 = tPlO3.pz7TsV;
        if (rfq3aa8 != null) {
            if (rfq3aa8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
                rfq3aa8 = null;
            }
            rfq3aa8.jAM6dcNA(scratchCardFluxModel, new Function0() { // from class: net.one97.paytm.vipcashback.pps.utils.UvR31Td
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TPlO3.e0iijGfH(this.njNibPNp);
                }
            });
        }
        tPlO3.pfHToxF().qIyFhFZs(scratchCardFluxModel);
        if (tPlO3.pfHToxF().nuVNgEgU().isEmpty()) {
            tPlO3.u4hrVG5i().finish();
        }
    }

    private final void fxjjp3L() {
        pfHToxF().getCashbackVouchersHighlight().observe(u4hrVG5i(), new LNd998w(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.xaBTL6e(this.njNibPNp, (Zp.AAnYcst) obj);
            }
        }));
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    public static final Unit gbFHS2(TPlO3 tPlO3, CashBackTxnOrderStatus cashBackTxnOrderStatus) {
        ScratchCardData primaryCardData;
        ArrayList arrayListNuVNgEgU;
        String str;
        String str2;
        ArrayList<GratificationDataModel> gratificationDataModel;
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver ->  scratchCardViewModel.promoMergeCardSuccessCallback -> Event received :" + tPlO3.bBHqyf);
        tPlO3.pfHToxF().gQqCm(CommonMethods.eszJ2B0a.oFBLnx7());
        if (tPlO3.bBHqyf) {
            V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = tPlO3.i2VlO;
            if (v4PostTxnCashbackViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
                v4PostTxnCashbackViewModel = null;
            }
            primaryCardData = v4PostTxnCashbackViewModel.getPrimaryCardData();
        } else {
            ScratchCardViewModel scratchCardViewModelPfHToxF = tPlO3.pfHToxF();
            primaryCardData = (scratchCardViewModelPfHToxF == null || (arrayListNuVNgEgU = scratchCardViewModelPfHToxF.nuVNgEgU()) == null) ? null : (ScratchCardData) CollectionsKt.getOrNull(arrayListNuVNgEgU, cashBackTxnOrderStatus.getCurrentCardPosition());
        }
        String str3 = "";
        if (cashBackTxnOrderStatus.getData() == null) {
            int currentCardPosition = cashBackTxnOrderStatus.getCurrentCardPosition();
            if (primaryCardData != null && (str = primaryCardData.type) != null) {
                str3 = str;
            }
            tPlO3.o8XBpFs(currentCardPosition, str3, tPlO3.iKLSkMU1, 0L);
        } else {
            Data data = cashBackTxnOrderStatus.getData();
            ArrayList<GratificationDataModel> gratificationDataModel2 = data != null ? data.getGratificationDataModel() : null;
            if (gratificationDataModel2 == null || gratificationDataModel2.isEmpty()) {
                int currentCardPosition2 = cashBackTxnOrderStatus.getCurrentCardPosition();
                if (primaryCardData != null) {
                    str3 = str;
                }
                tPlO3.o8XBpFs(currentCardPosition2, str3, tPlO3.iKLSkMU1, 0L);
            } else {
                Data data2 = cashBackTxnOrderStatus.getData();
                if (((data2 == null || (gratificationDataModel = data2.getGratificationDataModel()) == null) ? 0 : gratificationDataModel.size()) > 0) {
                    ScratchCardViewModel scratchCardViewModelPfHToxF2 = tPlO3.pfHToxF();
                    Intrinsics.checkNotNull(cashBackTxnOrderStatus);
                    ArrayList arrayListROicYIrx = scratchCardViewModelPfHToxF2.rOicYIrx(cashBackTxnOrderStatus);
                    if (arrayListROicYIrx.isEmpty()) {
                        int currentCardPosition3 = cashBackTxnOrderStatus.getCurrentCardPosition();
                        if (primaryCardData != null && (str2 = primaryCardData.type) != null) {
                            str3 = str2;
                        }
                        tPlO3.o8XBpFs(currentCardPosition3, str3, tPlO3.iKLSkMU1, 0L);
                        net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(tPlO3, tPlO3.u4hrVG5i(), "cashback_offers", "promo_deal_not_obtained", null, tPlO3.bBHqyf ? "new_mt_post_txn_screen_sdk" : "new_mt_post_txn_screen_sdk_carousel", "cashback", 8, null);
                    } else {
                        Object obj = arrayListROicYIrx.get(0);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        tPlO3.gUh8W((ScratchCardData) obj, cashBackTxnOrderStatus.getCurrentCardPosition());
                        tPlO3.iKLSkMU1.invoke();
                    }
                } else {
                    int currentCardPosition4 = cashBackTxnOrderStatus.getCurrentCardPosition();
                    if (primaryCardData != null) {
                        str3 = str;
                    }
                    tPlO3.o8XBpFs(currentCardPosition4, str3, tPlO3.iKLSkMU1, 0L);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final void htsFy(TPlO3 tPlO3, ScratchCardData scratchCardData) {
        View view;
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver -> scratchCardViewModel.scratchCardSingle -> Scratching Done event, isPPSFlow : " + tPlO3.bBHqyf);
        if (scratchCardData == null) {
            return;
        }
        boolean z10 = tPlO3.bBHqyf;
        p029aq.RFQ3AA8 rfq3aa8 = null;
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = null;
        if (!z10) {
            scratchCardData.isCardViewedInCarousel = true;
            scratchCardData.isCardScratched = true;
            tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver -> scratchCardViewModel.scratchCardSingle -> update Scratchcard view by calling showCompleteCard() :" + z10);
            String str = scratchCardData.scratchCardId;
            if (str == null) {
                str = "";
            }
            View viewAB0u11 = tPlO3.aB0u11(str);
            if (viewAB0u11 != null) {
                OhhnIqrf.njNibPNp.dhljW(tPlO3.u4hrVG5i(), viewAB0u11, scratchCardData, tPlO3.bBHqyf, tPlO3.xDFeab8G);
                return;
            }
            scratchCardData.isCardViewed = true;
            int iJwHWK = tPlO3.jwHWK(scratchCardData.scratchCardId);
            if (iJwHWK == -1 || iJwHWK >= tPlO3.pfHToxF().nuVNgEgU().size()) {
                return;
            }
            p029aq.RFQ3AA8 rfq3aa9 = tPlO3.pz7TsV;
            if (rfq3aa9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
            } else {
                rfq3aa8 = rfq3aa9;
            }
            rfq3aa8.notifyItemChanged(iJwHWK);
            return;
        }
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver -> scratchCardViewModel.scratchCardSingle -> update Scratchcard view by calling showCompleteCard() :" + z10);
        if (tPlO3.zigsCJW == null) {
            tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver -> primaryCardView not initialized yet, skipping showCompleteCard");
            return;
        }
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel2 = tPlO3.i2VlO;
        if (v4PostTxnCashbackViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            v4PostTxnCashbackViewModel2 = null;
        }
        ScratchCardData primaryCardData = v4PostTxnCashbackViewModel2.getPrimaryCardData();
        if (primaryCardData != null) {
            primaryCardData.isScratchCard = true;
        }
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel3 = tPlO3.i2VlO;
        if (v4PostTxnCashbackViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            v4PostTxnCashbackViewModel3 = null;
        }
        ScratchCardData primaryCardData2 = v4PostTxnCashbackViewModel3.getPrimaryCardData();
        if (primaryCardData2 != null) {
            primaryCardData2.isCardScratched = true;
        }
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel4 = tPlO3.i2VlO;
        if (v4PostTxnCashbackViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            v4PostTxnCashbackViewModel4 = null;
        }
        ScratchCardData primaryCardData3 = v4PostTxnCashbackViewModel4.getPrimaryCardData();
        if (primaryCardData3 == null || !primaryCardData3.isBlntProtTip) {
            OhhnIqrf.MY3jR mY3jR = OhhnIqrf.njNibPNp;
            FragmentActivity fragmentActivityU4hrVG5i = tPlO3.u4hrVG5i();
            View view2 = tPlO3.zigsCJW;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("primaryCardView");
                view = null;
            } else {
                view = view2;
            }
            V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel5 = tPlO3.i2VlO;
            if (v4PostTxnCashbackViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            } else {
                v4PostTxnCashbackViewModel = v4PostTxnCashbackViewModel5;
            }
            ScratchCardData primaryCardData4 = v4PostTxnCashbackViewModel.getPrimaryCardData();
            Intrinsics.checkNotNull(primaryCardData4);
            mY3jR.dhljW(fragmentActivityU4hrVG5i, view, primaryCardData4, tPlO3.bBHqyf, tPlO3.xDFeab8G);
        }
        tPlO3.k1RnCK1W();
    }

    public static final void hykDcAq(TPlO3 tPlO3, ScratchCardData scratchCardData, int i10) {
        String str = scratchCardData.scratchCardId;
        if (str == null) {
            str = "";
        }
        View viewAB0u11 = tPlO3.aB0u11(str);
        LzHtV.MY3jR mY3jR = LzHtV.eszJ2B0a;
        String str2 = scratchCardData.expireAt;
        mY3jR.rjljd6i(str2 != null ? StringsKt.toLongOrNull(str2) : null, i10, viewAB0u11, scratchCardData);
    }

    public static final void iH2Sq1o7(ScratchCardData scratchCardData, int i10) {
        LzHtV.MY3jR.zPJpxWz(LzHtV.eszJ2B0a, scratchCardData.unlocksAtTime, i10, scratchCardData.lockedCardView, null, 8, null);
    }

    public static final boolean iQJlO() {
        return Tp.N1vNRFSd.eszJ2B0a.yiLiUsMh();
    }

    public static final Unit k85yoboL(TPlO3 tPlO3, String scratchCardIdsList) {
        Intrinsics.checkNotNullParameter(scratchCardIdsList, "scratchCardIdsList");
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> ScratchCardIdEventFluxSubscriber -> scratchCardIdsList received on New PPS Carousel screen: " + scratchCardIdsList);
        tPlO3.tF6en9aP(scratchCardIdsList);
        return Unit.INSTANCE;
    }

    private final void kHUok5hr() {
        pfHToxF().getCashbackPointsHighlight().observe(u4hrVG5i(), new LNd998w(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.ZKBAd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.zY0gbzI(this.njNibPNp, (Zp.AAnYcst) obj);
            }
        }));
    }

    public static final Unit kYt7w(ScratchCardData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Unit.INSTANCE;
    }

    public static final void ksKCnVS(TPlO3 tPlO3, int i10) {
        tPlO3.lJEvO(i10);
    }

    public static final Unit kwniG(ScratchCardData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Unit.INSTANCE;
    }

    private final void lAA5v0F() {
        pfHToxF().getCashbackWonHighlight().observe(u4hrVG5i(), new LNd998w(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.GMtmhHQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.lLajV96G(this.njNibPNp, (Zp.AAnYcst) obj);
            }
        }));
    }

    public static final Unit lLajV96G(TPlO3 tPlO3, Zp.AAnYcst aAnYcst) {
        tPlO3.r5PETn().setCashbackWon(aAnYcst, Boolean.valueOf(tPlO3.iqeJCB(tPlO3.u4hrVG5i())));
        return Unit.INSTANCE;
    }

    public static final void leZeY(String str, TPlO3 tPlO3) {
        ScratchCardPluginView scratchCardPluginView;
        ArrayList arrayList = (ArrayList) CollectionsKt.toCollection(StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null), new ArrayList());
        if (tPlO3.zYD7SXW6 != null) {
            int i10 = 0;
            for (ScratchCardData scratchCardData : tPlO3.pfHToxF().nuVNgEgU()) {
                if (arrayList.contains(scratchCardData.scratchCardId)) {
                    scratchCardData.isCardViewed = true;
                    scratchCardData.isCardScratched = true;
                    tPlO3.ax4dV("V4PostTxnCashbackHelpher -> ScratchCardIdEventFluxSubscriber -> scratchCardIdsList received on PPS landing -> position : " + i10 + " ");
                    p029aq.RFQ3AA8 rfq3aa8 = tPlO3.pz7TsV;
                    if (rfq3aa8 != null) {
                        if (rfq3aa8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
                            rfq3aa8 = null;
                        }
                        rfq3aa8.notifyItemChanged(i10, scratchCardData);
                    }
                }
                i10++;
            }
        }
        if (!tPlO3.pe41HzYS(tPlO3.u4hrVG5i()) || (scratchCardPluginView = tPlO3.dNE3s) == null) {
            return;
        }
        if (scratchCardPluginView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
            scratchCardPluginView = null;
        }
        scratchCardPluginView.xtDvlagA(null, null);
    }

    public static /* synthetic */ void mdZSo(TPlO3 tPlO3, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        tPlO3.wsnPLH(z10);
    }

    public static final Unit n40GqHTQ(TPlO3 tPlO3) {
        if (tPlO3.bBHqyf) {
            tPlO3.sRtu3PUY = true;
            if (tPlO3.cOkM2) {
                tPlO3.pCNha();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void nCkWf(TPlO3 tPlO3, int i10) {
        tPlO3.r5PETn().getMainViewPager().setCurrentItem(i10, false);
        tPlO3.p5ixf7A(i10);
    }

    private final ArrayList nZaGFW(int i10, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        ArrayList arrayList = new ArrayList();
        if (pfHToxF().nuVNgEgU().size() > i10) {
            arrayList.add(((ScratchCardData) pfHToxF().nuVNgEgU().get(i10)).originalRedeemptionType);
            String str8 = "";
            if (((ScratchCardData) pfHToxF().nuVNgEgU().get(i10)).luckyDraw.booleanValue()) {
                arrayList.add("lucky_draw_scratchcard");
            } else if (((ScratchCardData) pfHToxF().nuVNgEgU().get(i10)).isBetterLuck) {
                arrayList.add("better_luck");
            } else if (((ScratchCardData) pfHToxF().nuVNgEgU().get(i10)).isLockedCard) {
                arrayList.add("locked_scratchcard");
            } else if (((ScratchCardData) pfHToxF().nuVNgEgU().get(i10)).isGoldCard) {
                arrayList.add("gold_scratchcard");
            } else {
                ScratchCardData scratchCardData = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
                if (scratchCardData == null || !scratchCardData.isCustomType) {
                    arrayList.add("");
                } else {
                    String str9 = ((ScratchCardData) pfHToxF().nuVNgEgU().get(i10)).refrenceId;
                    if (str9 == null) {
                        str9 = "";
                    }
                    arrayList.add(str9);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10);
            arrayList.add(sb2.toString());
            String str10 = ((ScratchCardData) pfHToxF().nuVNgEgU().get(i10)).groupId;
            if (str10 == null || StringsKt.isBlank(str10) || !Intrinsics.areEqual(str, "scratch_card_scratched")) {
                arrayList.add("");
            } else {
                arrayList.add(((ScratchCardData) pfHToxF().nuVNgEgU().get(i10)).groupId);
            }
            if (Intrinsics.areEqual(str, "scratch_card_scratched")) {
                arrayList.add("");
            } else {
                ScratchCardData scratchCardData2 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
                arrayList.add((scratchCardData2 == null || !scratchCardData2.isCardScratched) ? "unscratched" : "scratched");
            }
            ArrayList arrayListNuVNgEgU = pfHToxF().nuVNgEgU();
            int i11 = 0;
            if (arrayListNuVNgEgU == null || !arrayListNuVNgEgU.isEmpty()) {
                Iterator it2 = arrayListNuVNgEgU.iterator();
                while (it2.hasNext()) {
                    if (!Intrinsics.areEqual(((ScratchCardData) it2.next()).originalRedeemptionType, "SPIN_THE_WHEEL") && (i11 = i11 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            arrayList.add(String.valueOf(i11));
            ScratchCardData scratchCardData3 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
            if (Intrinsics.areEqual(scratchCardData3 != null ? scratchCardData3.originalRedeemptionType : null, Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.ivfTYNl())) {
                ScratchCardData scratchCardData4 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
                if (scratchCardData4 == null || (str5 = scratchCardData4.dealId) == null) {
                    str5 = "";
                }
                arrayList.add(str5);
                ScratchCardData scratchCardData5 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
                if (scratchCardData5 == null || (str6 = scratchCardData5.dealBrand) == null) {
                    str6 = "";
                }
                arrayList.add(str6);
                ScratchCardData scratchCardData6 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
                if (scratchCardData6 != null && (str7 = scratchCardData6.voucher_brand_description) != null) {
                    str8 = str7;
                }
                arrayList.add(str8);
                return arrayList;
            }
            ScratchCardData scratchCardData7 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
            if (Intrinsics.areEqual("MGV", scratchCardData7 != null ? scratchCardData7.originalRedeemptionType : null)) {
                ScratchCardData scratchCardData8 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
                if (scratchCardData8 == null || (str3 = scratchCardData8.dealId) == null) {
                    str3 = "";
                }
                arrayList.add(str3);
                ScratchCardData scratchCardData9 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
                if (scratchCardData9 == null || (str4 = scratchCardData9.dealBrand) == null) {
                    str4 = "";
                }
                arrayList.add(str4);
                arrayList.add("");
                return arrayList;
            }
            ScratchCardData scratchCardData10 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
            if (Intrinsics.areEqual("SUPERCASH_GAME", scratchCardData10 != null ? scratchCardData10.originalRedeemptionType : null)) {
                arrayList.add("");
                arrayList.add("");
                ScratchCardData scratchCardData11 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
                if (scratchCardData11 != null && (str2 = scratchCardData11.dealBrand) != null) {
                    str8 = str2;
                }
                arrayList.add(str8);
            }
        }
        return arrayList;
    }

    public static final Unit oFBLnx7(ScratchCardData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ ArrayList oG3PNj(TPlO3 tPlO3, int i10, ScratchCardData scratchCardData, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            str = "";
        }
        return tPlO3.rE2D9ww(i10, scratchCardData, str);
    }

    private final ArrayList oZuW0(ScratchCardData scratchCardData) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(scratchCardData.dealBrand);
        String str = scratchCardData.dealId;
        if (str == null) {
            str = "";
        }
        arrayList.add(str);
        arrayList.add(scratchCardData.dealValue);
        return arrayList;
    }

    public static final void oqgjooY(TPlO3 tPlO3, ArrayList arrayList) {
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver -> scratchCardViewModel.scratchCard -> Event received");
        if (arrayList == null) {
            return;
        }
        boolean z10 = tPlO3.bBHqyf;
        if (z10) {
            tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver -> scratchCardViewModel.scratchCard -> isPPSFlow : " + z10);
            tPlO3.cOkM2 = true;
            if (tPlO3.sRtu3PUY) {
                tPlO3.pCNha();
                return;
            }
            return;
        }
        if (tPlO3.kuaYnerb() && tPlO3.pz7TsV != null) {
            int size = arrayList.size();
            p029aq.RFQ3AA8 rfq3aa8 = tPlO3.pz7TsV;
            if (rfq3aa8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
                rfq3aa8 = null;
            }
            if (size > rfq3aa8.qLLw0g().size()) {
                tPlO3.ax4dV("V4PostTxnCashbackHelper -> scratchCard observer skipped (landing pagination handled)");
                return;
            }
        }
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver -> scratchCardViewModel.scratchCard -> scratchCardListRenderingOnUI : " + tPlO3.bBHqyf + " dealOfferViewModel.getItemClickPosition() : " + tPlO3.sgCXktTD() + ".getItemClickPosition()");
        tPlO3.bbHLTg0(arrayList, tPlO3.qLTwSRg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit pXVfQS(TPlO3 tPlO3, Ref.IntRef intRef, Ref.ObjectRef objectRef) {
        tPlO3.pfHToxF().p9kPGd(intRef.element, (ScratchCardData) objectRef.element);
        FragmentActivity fragmentActivityU4hrVG5i = tPlO3.u4hrVG5i();
        T t10 = objectRef.element;
        tPlO3.mnnFu(fragmentActivityU4hrVG5i, "cashback_offers", "promo_deal_requested", CollectionsKt.arrayListOf("", ((ScratchCardData) t10).originalRedeemptionType, "", "", ((ScratchCardData) t10).type), tPlO3.bBHqyf ? "new_mt_post_txn_screen_sdk" : "new_mt_post_txn_screen_sdk_carousel", "cashback");
        return Unit.INSTANCE;
    }

    public static final Unit pwNLHN6(TPlO3 tPlO3, Zp.AAnYcst data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ScratchCardData scratchCardData = (ScratchCardData) data.getFifth();
        Object second = data.getSecond();
        Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
        ((Integer) second).getClass();
        Object first = data.getFirst();
        if (!Intrinsics.areEqual(first, "COLLECTIBLE")) {
            Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
            if (Intrinsics.areEqual(first, mY3jR.ivfTYNl())) {
                if (scratchCardData == null || !scratchCardData.addToMyVoucher) {
                    tPlO3.pfHToxF().getCashbackVouchersHighlight().setValue(data);
                }
            } else if (!Intrinsics.areEqual(first, "deal_do_not_want_clicked") && !Intrinsics.areEqual(first, "deal_save_to_my_voucher_clicked")) {
                if (Intrinsics.areEqual(first, mY3jR.zDWsfFRp()) || Intrinsics.areEqual(first, "MGV")) {
                    tPlO3.pfHToxF().getCashbackVouchersHighlight().setValue(data);
                } else if (Intrinsics.areEqual(first, "COINS") || Intrinsics.areEqual(first, "GOLDCOINS")) {
                    tPlO3.pfHToxF().getCashbackPointsHighlight().setValue(data);
                } else if (!Intrinsics.areEqual(first, "pro_tip")) {
                    tPlO3.pfHToxF().getCashbackWonHighlight().setValue(data);
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final void rCZ0V(int i10, boolean z10) {
        ViewPager2 mainViewPager = r5PETn().getMainViewPager();
        if (mainViewPager != null) {
            mainViewPager.setCurrentItem(i10, z10);
        }
    }

    public static final void rGuJugJ(int i10, int i11, View page, float f10) {
        Intrinsics.checkNotNullParameter(page, "page");
        ViewParent parent = page.getParent();
        ViewParent parent2 = parent != null ? parent.getParent() : null;
        ViewPager2 viewPager2 = parent2 instanceof ViewPager2 ? (ViewPager2) parent2 : null;
        if (viewPager2 == null) {
            return;
        }
        page.setTranslationX(f10 * (-(((viewPager2.getWidth() - i10) / 2.0f) + (((viewPager2.getWidth() - i10) - i11) / 2.0f))));
    }

    public static final void rJZoEBN(TPlO3 tPlO3, ScratchCardData scratchCardData, int i10) {
        if (!tPlO3.u4hrVG5i().isFinishing() && !tPlO3.u4hrVG5i().isDestroyed()) {
            tPlO3.gUh8W(scratchCardData, i10);
        }
        tPlO3.pfHToxF().get_scratchCardSingle().postValue(scratchCardData);
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> paymentTypeIdentifier condition matched and inside handler code execute");
    }

    public static final Unit supclA(TPlO3 tPlO3, CashBackTxnOrderStatus cashBackTxnOrderStatus) {
        ScratchCardData primaryCardData;
        ArrayList arrayListNuVNgEgU;
        String str;
        int currentCardPosition;
        ScratchCardData scratchCardData = null;
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = null;
        scratchCardData = null;
        if (tPlO3.bBHqyf) {
            V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel2 = tPlO3.i2VlO;
            if (v4PostTxnCashbackViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            } else {
                v4PostTxnCashbackViewModel = v4PostTxnCashbackViewModel2;
            }
            primaryCardData = v4PostTxnCashbackViewModel.getPrimaryCardData();
        } else {
            ScratchCardViewModel scratchCardViewModelPfHToxF = tPlO3.pfHToxF();
            if (scratchCardViewModelPfHToxF != null && (arrayListNuVNgEgU = scratchCardViewModelPfHToxF.nuVNgEgU()) != null) {
                scratchCardData = (ScratchCardData) CollectionsKt.getOrNull(arrayListNuVNgEgU, cashBackTxnOrderStatus.getCurrentCardPosition());
            }
            primaryCardData = scratchCardData;
        }
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver ->  scratchCardViewModel.promoMergeFailureCallback -> Event received :" + tPlO3.bBHqyf);
        int currentCardPosition2 = cashBackTxnOrderStatus.getCurrentCardPosition();
        if (primaryCardData == null || (str = primaryCardData.type) == null) {
            str = "";
        }
        tPlO3.o8XBpFs(currentCardPosition2, str, tPlO3.iKLSkMU1, 0L);
        if (!tPlO3.bBHqyf && (currentCardPosition = cashBackTxnOrderStatus.getCurrentCardPosition()) != -1) {
            Object obj = tPlO3.pfHToxF().nuVNgEgU().get(currentCardPosition);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ScratchCardData scratchCardData2 = (ScratchCardData) obj;
            FragmentActivity fragmentActivityU4hrVG5i = tPlO3.u4hrVG5i();
            String str2 = scratchCardData2.originalRedeemptionType;
            if (str2 == null) {
                str2 = "";
            }
            tPlO3.mnnFu(fragmentActivityU4hrVG5i, "cashback_offers", "promo_request_failed", CollectionsKt.arrayListOf("", str2, "", "", scratchCardData2.type), tPlO3.bBHqyf ? "new_mt_post_txn_screen_sdk" : "new_mt_post_txn_screen_sdk_carousel", "cashback");
        }
        return Unit.INSTANCE;
    }

    public static final void sxIF4R1(String str, TPlO3 tPlO3, ScratchCardPluginView scratchCardPluginView) {
        ArrayList arrayList = (ArrayList) CollectionsKt.toCollection(StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null), new ArrayList());
        if (tPlO3.zYD7SXW6 != null) {
            int i10 = 0;
            for (ScratchCardData scratchCardData : tPlO3.pfHToxF().nuVNgEgU()) {
                if (arrayList.contains(scratchCardData.scratchCardId)) {
                    scratchCardData.isCardViewed = true;
                    scratchCardData.isCardScratched = true;
                    tPlO3.ax4dV("V4PostTxnCashbackHelpher -> ScratchCardIdEventFluxSubscriber -> scratchCardIdsList received on PPS landing -> position : " + i10 + " ");
                    p029aq.GU39Hcg gU39Hcg = tPlO3.xnFvJEz;
                    if (gU39Hcg != null) {
                        if (gU39Hcg == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardRaiAdapter");
                            gU39Hcg = null;
                        }
                        gU39Hcg.notifyItemChanged(i10, scratchCardData);
                    }
                }
                i10++;
            }
        }
        if (!tPlO3.pe41HzYS(tPlO3.u4hrVG5i()) || tPlO3.dNE3s == null) {
            return;
        }
        scratchCardPluginView.xtDvlagA(null, null);
    }

    public static final void tLvuDX9(TPlO3 tPlO3) {
        tPlO3.pv6OM().dSqtT(true);
    }

    public static final Unit tV9jQB5(final TPlO3 tPlO3, final ScratchCardPluginView scratchCardPluginView, final String scratchCardIdsList) {
        Intrinsics.checkNotNullParameter(scratchCardIdsList, "scratchCardIdsList");
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> ScratchCardIdEventFluxSubscriber event received -> scratchCardIdsList received on PPS landing : " + scratchCardIdsList);
        tPlO3.u4hrVG5i().runOnUiThread(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.ZTkvew3
            @Override // java.lang.Runnable
            public final void run() {
                TPlO3.sxIF4R1(scratchCardIdsList, tPlO3, scratchCardPluginView);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void uGNMI(TPlO3 tPlO3, ScratchCardData scratchCardData, Function0 function0) {
        if (!tPlO3.u4hrVG5i().isFinishing() && !tPlO3.u4hrVG5i().isDestroyed()) {
            tPlO3.yRhi0ouT(scratchCardData);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void vY04b(ScratchCardData scratchCardData) {
        FragmentActivity fragmentActivityU4hrVG5i = u4hrVG5i();
        ArrayList arrayListOZuW0 = oZuW0(scratchCardData);
        arrayListOZuW0.add("");
        arrayListOZuW0.add(scratchCardData.type);
        arrayListOZuW0.add("");
        arrayListOZuW0.add("");
        arrayListOZuW0.add("");
        String str = scratchCardData.voucher_brand_description;
        arrayListOZuW0.add(str != null ? str : "");
        Unit unit = Unit.INSTANCE;
        mnnFu(fragmentActivityU4hrVG5i, "cashback_offers", "promo_deal_obtained", arrayListOZuW0, this.bBHqyf ? "new_mt_post_txn_screen_sdk" : "new_mt_post_txn_screen_sdk_carousel", "cashback");
    }

    public static final Unit wZvYQ(TPlO3 tPlO3, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver -> dealOfferViewModel.basicObservable.viewobservable -> Fetch Scratch list event from dealOfferViewModel : isPPSFlow " + tPlO3.bBHqyf);
        if (tPlO3.bBHqyf) {
            if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) && !(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst)) {
                if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
                    tPlO3.q621agW(true);
                } else if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.LNd998w)) {
                    boolean z10 = xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd;
                } else if (!tPlO3.sgCXktTD().getData().isEmpty()) {
                    tPlO3.q621agW(true);
                } else if (tPlO3.rD35B()) {
                    tPlO3.cOkM2 = true;
                    if (tPlO3.sRtu3PUY) {
                        tPlO3.pCNha();
                    }
                }
            }
        } else if (!tPlO3.kuaYnerb()) {
            tPlO3.r5PETn().pe41HzYS(xbU7b);
        }
        return Unit.INSTANCE;
    }

    public static final void wzitIAJ8(TPlO3 tPlO3, int i10) {
        tPlO3.lJEvO(i10);
    }

    public static final Unit xaBTL6e(TPlO3 tPlO3, Zp.AAnYcst aAnYcst) {
        tPlO3.r5PETn().setCashbackVoucher(aAnYcst, Boolean.valueOf(tPlO3.iqeJCB(tPlO3.u4hrVG5i())));
        return Unit.INSTANCE;
    }

    public static final Unit yRR2N(TPlO3 tPlO3, int i10, int i11, ViewGroup viewGroup, ScratchCardData scratchCardData) {
        int i12;
        PPSCustomScratchableRelativeLayout pPSCustomScratchableRelativeLayout;
        if (i10 == 1) {
            try {
                Iterator it2 = tPlO3.pfHToxF().nuVNgEgU().iterator();
                int i13 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i13 = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(((ScratchCardData) it2.next()).scratchCardId, scratchCardData != null ? scratchCardData.scratchCardId : null)) {
                        break;
                    }
                    i13++;
                }
                if (i13 == -1) {
                    net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().logNonFatalExceptionFromCashback("Invalid index found after triggering scratching api on PPS Flow");
                    i12 = i11;
                } else {
                    i12 = i13;
                }
            } catch (Exception e10) {
                net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a(tPlO3.gzG2nSGx, "handleCardClick: exception after index validation", e10);
            }
            if (i12 < tPlO3.pfHToxF().nuVNgEgU().size()) {
                Object obj = tPlO3.pfHToxF().nuVNgEgU().get(i12);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                ScratchCardData scratchCardData2 = (ScratchCardData) obj;
                Boolean bool = scratchCardData2.isDummyCard;
                if (bool != null ? bool.booleanValue() : false) {
                    tPlO3.ax4dV("V4PostTxnCashbackHelper -> Dummy Card Scratching Event received");
                    scratchCardData2.isCardScratched = true;
                    scratchCardData2.isCardViewed = true;
                    tPlO3.sRtu3PUY = true;
                    tPlO3.mnnFu(tPlO3.u4hrVG5i(), "cashback_offers", "primary_scratch_card_scratched", oG3PNj(tPlO3, 0, scratchCardData2, null, 5, null), "new_mt_post_txn_screen_sdk_carousel", "cashback");
                    tPlO3.pfHToxF().get_scratchCardSingle().postValue(scratchCardData);
                } else if (tPlO3.m8rcW6(i12, scratchCardData2)) {
                    tPlO3.ax4dV("V4PostTxnCashbackHelper -> scratch skipped (merge already done for " + scratchCardData2.scratchCardId + ")");
                } else {
                    String str = scratchCardData2.scratchCardId;
                    if (str != null) {
                        if (StringsKt.equals("Paytm.Ads", scratchCardData2.type, true)) {
                            tPlO3.pfHToxF().t6NhO2(i12, scratchCardData2, "PPS_CAROUSEL");
                        } else {
                            tPlO3.pfHToxF().vOPeUOp(str, i12, scratchCardData2, "PPS_CAROUSEL");
                        }
                        tPlO3.mnnFu(tPlO3.u4hrVG5i(), "cashback_offers", "scratch_card_scratched", tPlO3.nZaGFW(i12, "scratch_card_scratched"), "new_mt_post_txn_screen_sdk_carousel", "cashback");
                    }
                    String str2 = scratchCardData2.scratchCardId;
                    if (str2 == null) {
                        str2 = "";
                    }
                    View viewAB0u11 = tPlO3.aB0u11(str2);
                    if (viewAB0u11 != null && "COLLECTIBLE".equals(scratchCardData2.originalRedeemptionType) && (pPSCustomScratchableRelativeLayout = (PPSCustomScratchableRelativeLayout) viewAB0u11.findViewById(Mp.W7Cnq5.scratch_view)) != null) {
                        pPSCustomScratchableRelativeLayout.eLbhX59K();
                    }
                }
            } else {
                Ac.HicDZW.zDWsfFRp(new Exception("Index out of bound in scratch card list"));
            }
        } else if (i10 != 4) {
            if (i10 == 5) {
                tPlO3.ax4dV("V4PostTxnCashbackHelper -> PPS_RAIL_ITEM_CLICK index " + i11);
                if (!tPlO3.nhkrxQ) {
                    tPlO3.nhkrxQ = true;
                    tPlO3.sgCXktTD().eGN7m5();
                    tPlO3.pfHToxF().ahGz5t();
                    Intent intent = new Intent(tPlO3.u4hrVG5i(), (Class<?>) V4ScratchCardCarouselActivity.class);
                    intent.putExtra("is_pps_flow", true);
                    intent.putExtra("pps_item_position", i11);
                    by9d0b1.AAnYcst aAnYcst = tPlO3.kEFka3;
                    if (aAnYcst == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("startForResult");
                        aAnYcst = null;
                    }
                    aAnYcst.aXYSYCVY(intent);
                    tPlO3.mnnFu(tPlO3.u4hrVG5i(), "cashback_offers", "scratch_card_tapped", scratchCardData != null ? tPlO3.rE2D9ww(i11, scratchCardData, "scratch_card_tapped") : null, "new_mt_post_txn_screen_sdk", "cashback");
                }
            }
        } else if (i11 != tPlO3.ytgMq && i11 < tPlO3.pfHToxF().nuVNgEgU().size()) {
            tPlO3.rCZ0V(i11, true);
        }
        return Unit.INSTANCE;
    }

    private final void yeAakhkZ() {
        ax4dV("V4PostTxnCashbackHelper -> initUI()");
        this.pz7TsV = new p029aq.RFQ3AA8(pfHToxF().nuVNgEgU(), this.kTQyJgB, this, u4hrVG5i());
        Lx1jI lx1jIR5PETn = r5PETn();
        p029aq.RFQ3AA8 rfq3aa8 = this.pz7TsV;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
            rfq3aa8 = null;
        }
        lx1jIR5PETn.setAdapter(rfq3aa8);
        if (!TextUtils.isEmpty(this.hPPIn)) {
            int iLfkSI = pfHToxF().lfkSI(this.hPPIn);
            this.qLTwSRg = iLfkSI;
            ax4dV("V4PostTxnCashbackHelper -> initUI() -> ScratchCardId available in Deeplink " + this.hPPIn + " and index fetch from the list is " + iLfkSI + " ");
        }
        int size = pfHToxF().nuVNgEgU().size();
        final int i10 = this.qLTwSRg;
        if (i10 < 0 || i10 >= size) {
            ax4dV("V4PostTxnCashbackHelper -> initUI() -> Invalid itemClickPosition " + i10 + " for list size " + size + ", using position 0");
            Ac.HicDZW.zDWsfFRp(new Exception("initUI: Invalid itemClickPosition " + this.qLTwSRg + ", list size: " + size));
            i10 = 0;
        }
        r5PETn().getMainViewPager().post(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.AliKj1I
            @Override // java.lang.Runnable
            public final void run() {
                TPlO3.nCkWf(this.njNibPNp, i10);
            }
        });
        if (this.ytgMq != 0) {
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.ItX6BnZf
                @Override // java.lang.Runnable
                public final void run() {
                    TPlO3.wzitIAJ8(this.njNibPNp, i10);
                }
            }, 500L);
        }
    }

    public static final Unit zY0gbzI(TPlO3 tPlO3, Zp.AAnYcst aAnYcst) {
        tPlO3.r5PETn().setCashbackPoint(aAnYcst, Boolean.valueOf(tPlO3.iqeJCB(tPlO3.u4hrVG5i())));
        return Unit.INSTANCE;
    }

    private final void zgyCN88q(ScratchCardData scratchCardData) {
        String str;
        FragmentActivity fragmentActivityU4hrVG5i = u4hrVG5i();
        ArrayList arrayListOZuW0 = oZuW0(scratchCardData);
        if (scratchCardData == null || (str = scratchCardData.originalRedeemptionType) == null) {
            str = "";
        }
        arrayListOZuW0.add(str);
        arrayListOZuW0.add(scratchCardData.type);
        arrayListOZuW0.add("");
        arrayListOZuW0.add("");
        arrayListOZuW0.add("");
        String str2 = scratchCardData.voucher_brand_description;
        arrayListOZuW0.add(str2 != null ? str2 : "");
        Unit unit = Unit.INSTANCE;
        mnnFu(fragmentActivityU4hrVG5i, "cashback_offers", "ads_deal_obtained", arrayListOZuW0, this.bBHqyf ? "new_mt_post_txn_screen_sdk" : "new_mt_post_txn_screen_sdk_carousel", "cashback");
    }

    public static final Unit zlPyDfl(TPlO3 tPlO3, CashbackAllCards cashbackAllCards) {
        ArrayList<ScratchCard> scratchCardList;
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver ->  scratchCardViewModel.adsSuccessCallback -> Event received :" + tPlO3.bBHqyf);
        tPlO3.pfHToxF().gQqCm(CommonMethods.eszJ2B0a.oFBLnx7());
        ScratchCardSectionListData scratchCardSectionListData = cashbackAllCards.data;
        if (scratchCardSectionListData == null || (scratchCardList = scratchCardSectionListData.getScratchCardList()) == null || scratchCardList.isEmpty()) {
            net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(tPlO3, tPlO3.u4hrVG5i(), "cashback_offers", "ads_deal_not_obtained", null, tPlO3.bBHqyf ? "new_mt_post_txn_screen_sdk" : "new_mt_post_txn_screen_sdk_carousel", "cashback", 8, null);
        } else {
            ArrayList<ScratchCard> scratchCardList2 = cashbackAllCards.data.getScratchCardList();
            V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = null;
            ScratchCard scratchCard = scratchCardList2 != null ? scratchCardList2.get(0) : null;
            if (scratchCard != null) {
                tPlO3.ax4dV("V4PostTxnCashbackHelper -> Ads MergeCard -> card status " + scratchCard.getScratchCardStatus());
                ScratchCardData scratchCardDataJcL6PiUV = tPlO3.pfHToxF().jcL6PiUV(scratchCard);
                if (scratchCardDataJcL6PiUV != null) {
                    tPlO3.ax4dV("V4PostTxnCashbackHelper -> Ads MergeCard -> isScratchCard " + scratchCardDataJcL6PiUV.isScratchCard);
                    if (!scratchCardDataJcL6PiUV.isScratchCard) {
                        scratchCardDataJcL6PiUV.isScratchCard = true;
                        tPlO3.ax4dV("V4PostTxnCashbackHelper -> Ads MergeCard -> Explicit isScratchCard properties set true true");
                    }
                    if (tPlO3.bBHqyf) {
                        scratchCardDataJcL6PiUV.isCardScratched = true;
                        scratchCardDataJcL6PiUV.isCardViewed = true;
                        tPlO3.ca3iT = LzHtV.eszJ2B0a.dUI84(scratchCardDataJcL6PiUV, tPlO3.u4hrVG5i(), true, false, new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TPlO3.oFBLnx7((ScratchCardData) obj);
                            }
                        });
                        String str = scratchCardDataJcL6PiUV.originalRedeemptionType;
                        if (str == null) {
                            str = "";
                        }
                        if (StringsKt.equals("PROGRAMMATIC", str, true)) {
                            tPlO3.bzHsCEa(scratchCardDataJcL6PiUV);
                        }
                        ScratchCardPluginView scratchCardPluginView = tPlO3.dNE3s;
                        if (scratchCardPluginView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
                            scratchCardPluginView = null;
                        }
                        scratchCardPluginView.ajI4U("", tPlO3.ca3iT, null, scratchCardDataJcL6PiUV);
                        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel2 = tPlO3.i2VlO;
                        if (v4PostTxnCashbackViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
                            v4PostTxnCashbackViewModel2 = null;
                        }
                        scratchCardDataJcL6PiUV.childScratchCardDataItem = v4PostTxnCashbackViewModel2.getPrimaryCardData();
                        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel3 = tPlO3.i2VlO;
                        if (v4PostTxnCashbackViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
                        } else {
                            v4PostTxnCashbackViewModel = v4PostTxnCashbackViewModel3;
                        }
                        v4PostTxnCashbackViewModel.znIff(scratchCardDataJcL6PiUV);
                        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                        int i10 = Integer.parseInt(commonUtility.aNB31q());
                        int i11 = i10 + 1;
                        Zp.AAnYcst aAnYcst = new Zp.AAnYcst(scratchCardDataJcL6PiUV.originalRedeemptionType, Integer.valueOf(i10), Integer.valueOf(i11), Boolean.TRUE, scratchCardDataJcL6PiUV);
                        Function1 function1 = tPlO3.xDFeab8G;
                        if (function1 != null) {
                            function1.invoke(aAnYcst);
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i11);
                        commonUtility.aB0u11(sb2.toString());
                        tPlO3.zgyCN88q(scratchCardDataJcL6PiUV);
                    } else if (cashbackAllCards.currentCardPosition < tPlO3.pfHToxF().nuVNgEgU().size()) {
                        Object obj = tPlO3.pfHToxF().nuVNgEgU().get(cashbackAllCards.currentCardPosition);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        ScratchCardData scratchCardData = (ScratchCardData) obj;
                        tPlO3.pfHToxF().nuVNgEgU().remove(cashbackAllCards.currentCardPosition);
                        scratchCardDataJcL6PiUV.childScratchCardDataItem = scratchCardData;
                        scratchCardDataJcL6PiUV.isCardScratched = scratchCardData.isCardScratched;
                        scratchCardDataJcL6PiUV.isCardViewed = scratchCardData.isCardViewed;
                        tPlO3.pfHToxF().pYrsb(scratchCardDataJcL6PiUV.scratchCardId);
                        if (tPlO3.kuaYnerb()) {
                            scratchCardDataJcL6PiUV.isDealCardAnimationPlayed = true;
                            scratchCardData.isDealCardAnimationPlayed = true;
                        }
                        tPlO3.pfHToxF().nuVNgEgU().add(cashbackAllCards.currentCardPosition, scratchCardDataJcL6PiUV);
                        tPlO3.zgyCN88q(scratchCardDataJcL6PiUV);
                        tPlO3.yRhi0ouT(scratchCardDataJcL6PiUV);
                    }
                }
            }
        }
        if (tPlO3.bBHqyf) {
            tPlO3.sRtu3PUY = true;
            if (tPlO3.cOkM2) {
                tPlO3.pCNha();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit zqwV0() {
        return Unit.INSTANCE;
    }

    public final void aJzbOa5L(List list) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        if (list != null) {
            for (Object obj : list) {
                if (obj instanceof net.one97.storefront.modal.sfcommon.View) {
                    net.one97.storefront.modal.sfcommon.View view = (net.one97.storefront.modal.sfcommon.View) obj;
                    if (ViewHolderFactory.LAYOUT_2X2.equals(view.getType())) {
                        List<Item> list2 = view.mItems;
                        if (list2 != null) {
                            Iterator<Item> it2 = list2.iterator();
                            while (it2.hasNext()) {
                                Item next = it2.next();
                                String str13 = "";
                                if (next == null || (str = next.getmGaCategory()) == null) {
                                    str = "";
                                }
                                if ("CASHBACK".equals(str)) {
                                    Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "CASHBACK", (next == null || (str3 = next.getmTitle()) == null) ? "-1" : str3, false, 4, null);
                                    CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                                    if (next != null && (str2 = next.getmTitle()) != null) {
                                        str13 = str2;
                                    }
                                    String url = next.getUrl();
                                    Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                                    commonUtility.rCZ0V(str13, url);
                                } else {
                                    if (next == null || (str4 = next.getmGaCategory()) == null) {
                                        str4 = "";
                                    }
                                    if ("PAYTM_FIRST_COINS".equals(str4)) {
                                        Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "PAYTM_FIRST_COINS", (next == null || (str6 = next.getmTitle()) == null) ? "-1" : str6, false, 4, null);
                                        CommonUtility commonUtility2 = CommonUtility.eszJ2B0a;
                                        if (next != null && (str5 = next.getmTitle()) != null) {
                                            str13 = str5;
                                        }
                                        String url2 = next.getUrl();
                                        Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                                        commonUtility2.iQPti(str13, url2);
                                    } else {
                                        if (next == null || (str7 = next.getmGaCategory()) == null) {
                                            str7 = "";
                                        }
                                        if ("MY_VOUCHER".equals(str7)) {
                                            Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "MY_VOUCHER", (next == null || (str9 = next.getmTitle()) == null) ? "-1" : str9, false, 4, null);
                                            CommonUtility commonUtility3 = CommonUtility.eszJ2B0a;
                                            if (next != null && (str8 = next.getmTitle()) != null) {
                                                str13 = str8;
                                            }
                                            String url3 = next.getUrl();
                                            Intrinsics.checkNotNullExpressionValue(url3, "getUrl(...)");
                                            commonUtility3.sgCXktTD(str13, url3);
                                        } else {
                                            if (next == null || (str10 = next.getmGaCategory()) == null) {
                                                str10 = "";
                                            }
                                            if ("PAYTM_GOLD_COINS".equals(str10)) {
                                                CommonUtility commonUtility4 = CommonUtility.eszJ2B0a;
                                                commonUtility4.ax4dV(true);
                                                Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "PAYTM_GOLD_COINS", (next == null || (str12 = next.getmTitle()) == null) ? "-1" : str12, false, 4, null);
                                                if (next != null && (str11 = next.getmTitle()) != null) {
                                                    str13 = str11;
                                                }
                                                String url4 = next.getUrl();
                                                Intrinsics.checkNotNullExpressionValue(url4, "getUrl(...)");
                                                commonUtility4.k1RnCK1W(str13, url4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        SFJsonObject propertiesMap = view.getPropertiesMap();
                        if (propertiesMap != null) {
                            this.egwiL = CommonUtility.eszJ2B0a.zlPyDfl(propertiesMap.getOrDefault((Object) "open_carousel", (Object) SDKConstants.FALSE));
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public final void aaT6EaG(ScratchCardViewModel scratchCardViewModel) {
        Intrinsics.checkNotNullParameter(scratchCardViewModel, "<set-?>");
        this.zYD7SXW6 = scratchCardViewModel;
    }

    public final void ahxwvx7() {
        ScratchCardPluginView scratchCardPluginView;
        Iterator it2 = pfHToxF().nuVNgEgU().iterator();
        int i10 = 0;
        while (true) {
            p029aq.RFQ3AA8 rfq3aa8 = null;
            if (!it2.hasNext()) {
                break;
            }
            ScratchCardData scratchCardData = (ScratchCardData) it2.next();
            if (pfHToxF().xaBTL6e(scratchCardData.scratchCardId)) {
                scratchCardData.isCardScratched = true;
                scratchCardData.isCardViewed = true;
                ax4dV("V4PostTxnCashbackHelper -> updateAlreadyScratchCardUIOnCarousel -> position : " + i10 + " ");
                p029aq.RFQ3AA8 rfq3aa9 = this.pz7TsV;
                if (rfq3aa9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
                } else {
                    rfq3aa8 = rfq3aa9;
                }
                rfq3aa8.notifyItemChanged(i10, scratchCardData);
            }
            i10++;
        }
        if (!pe41HzYS(u4hrVG5i()) || (scratchCardPluginView = this.dNE3s) == null) {
            return;
        }
        if (scratchCardPluginView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
            scratchCardPluginView = null;
        }
        scratchCardPluginView.xtDvlagA(null, null);
    }

    public final String bJd1xA(p411nc.O5Z56VT6 o5z56vt6) {
        ArrayList arrayList = new ArrayList();
        String strMTWLV = o5z56vt6.mTWLV();
        if (strMTWLV != null && strMTWLV.length() != 0) {
            arrayList.add(strMTWLV);
        }
        String strRJCQt16 = o5z56vt6.rJCQt16();
        if (strRJCQt16 != null && strRJCQt16.length() != 0) {
            arrayList.add(strRJCQt16);
        }
        String strRtsRj = o5z56vt6.rtsRj();
        if (strRtsRj != null && strRtsRj.length() != 0) {
            arrayList.add(strRtsRj);
        }
        String strUTIfLNK0 = o5z56vt6.uTIfLNK0();
        if (strUTIfLNK0 != null && strUTIfLNK0.length() != 0) {
            arrayList.add(strUTIfLNK0);
        }
        return CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    public final void bbHLTg0(ArrayList arrayList, int i10) {
        yeAakhkZ();
        t6NhO2();
    }

    public final void cS1hSU(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ax4dV("V4PostTxnCashbackHelpher -> setupActivityResultLauncher() function triggered ");
        this.kEFka3 = activity.registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.vipcashback.pps.utils.RkdvoZ
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                TPlO3.hOufK(this.eszJ2B0a, activity, (ActivityResult) obj);
            }
        });
    }

    public final String cSo0B() {
        return this.gzG2nSGx;
    }

    public final void dQccS3() {
        final int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(266);
        final int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(25);
        r5PETn().setSnapMovementsInCards(new ViewPager2.Lx1jI() { // from class: net.one97.paytm.vipcashback.pps.utils.PGzD6265
            @Override // androidx.viewpager2.widget.ViewPager2.Lx1jI
            public final void transformPage(View view, float f10) {
                TPlO3.rGuJugJ(iOsx7Pl0E, iOsx7Pl0E2, view, f10);
            }
        });
    }

    public final void dSqtT() {
        if (k3b39g5("onDestroy")) {
            HashMap map = this.c7YX1WU9;
            String str = this.aunfN;
            Boolean bool = Boolean.FALSE;
            map.put(str, bool);
            this.c7YX1WU9.put(this.lxTJQA, bool);
            this.jac3rpKK = false;
            vZ7b2();
            if (kuaYnerb()) {
                CommonUtility.eszJ2B0a.zPJpxWz();
            }
            this.rNBr2J6 = false;
            ax4dV("V4PostTxnCashbackHelper -> onDestroy() isPPSFlow " + this.bBHqyf + "  isCarousleFlowInVokeFromPPSFlow: " + this.lw3QOa);
            if ((this.bBHqyf || !this.lw3QOa) && !this.tsE7SX) {
                hk3cm();
            }
            asrpyB();
            if (this.gmzPK != null) {
                sgCXktTD().getBasicObservable().ivfTYNl().removeObservers(u4hrVG5i());
                sgCXktTD().getBasicObservable().aXYSYCVY().removeObservers(u4hrVG5i());
            }
            if (this.zYD7SXW6 != null) {
                pfHToxF().rFPiQv6().removeObservers(u4hrVG5i());
                pfHToxF().get_scratchCardSingle().removeObservers(u4hrVG5i());
                pfHToxF().getAdsApiTriggered().removeObservers(u4hrVG5i());
                pfHToxF().getAdsFailureCallback().removeObservers(u4hrVG5i());
                pfHToxF().getAdsSuccessCallback().removeObservers(u4hrVG5i());
                pfHToxF().getPromoMergeCardSuccessCallback().removeObservers(u4hrVG5i());
                pfHToxF().getPromoMergeFailureCallback().removeObservers(u4hrVG5i());
                pfHToxF().getCashbackWonHighlight().removeObservers(u4hrVG5i());
                pfHToxF().getCashbackPointsHighlight().removeObservers(u4hrVG5i());
                pfHToxF().getCashbackVouchersHighlight().removeObservers(u4hrVG5i());
            }
            JQAVH.njNibPNp.osx7Pl0E();
            net.one97.paytm.vipcashback.utils.ItX6BnZf.njNibPNp.osx7Pl0E();
            if (this.gWHlGdCk) {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().openLandingActivity(u4hrVG5i());
            }
        }
    }

    public final void eGN7m5(final ScratchCardData scratchCardData, int i10, final Function0 function0, long j10) {
        PPSCustomScratchableRelativeLayout pPSCustomScratchableRelativeLayout;
        ax4dV("V4PostTxnCashbackHelper -> Ads MergeCard -> isScratchCard " + scratchCardData.isScratchCard);
        if (!scratchCardData.isScratchCard) {
            scratchCardData.isScratchCard = true;
            ax4dV("V4PostTxnCashbackHelper -> Ads MergeCard -> Explicit isScratchCard properties set true true");
        }
        if (!this.bBHqyf) {
            if (i10 < pfHToxF().nuVNgEgU().size()) {
                Object obj = pfHToxF().nuVNgEgU().get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                ScratchCardData scratchCardData2 = (ScratchCardData) obj;
                pfHToxF().nuVNgEgU().remove(i10);
                scratchCardData.childScratchCardDataItem = scratchCardData2;
                scratchCardData.isCardScratched = scratchCardData2.isCardScratched;
                scratchCardData.isCardViewed = scratchCardData2.isCardViewed;
                pfHToxF().pYrsb(scratchCardData.scratchCardId);
                pfHToxF().nuVNgEgU().add(i10, scratchCardData);
                vY04b(scratchCardData);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.CWlPQz9u
                    @Override // java.lang.Runnable
                    public final void run() {
                        TPlO3.uGNMI(this.njNibPNp, scratchCardData, function0);
                    }
                }, j10);
                return;
            }
            return;
        }
        scratchCardData.isCardScratched = true;
        scratchCardData.isCardViewed = true;
        View viewDUI84 = LzHtV.eszJ2B0a.dUI84(scratchCardData, u4hrVG5i(), true, false, new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.QLaNltKD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TPlO3.kwniG((ScratchCardData) obj2);
            }
        });
        this.ca3iT = viewDUI84;
        if (viewDUI84 != null && (pPSCustomScratchableRelativeLayout = (PPSCustomScratchableRelativeLayout) viewDUI84.findViewById(Mp.W7Cnq5.v4scratch_view)) != null) {
            pPSCustomScratchableRelativeLayout.eLbhX59K();
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.YcaGN
            @Override // java.lang.Runnable
            public final void run() {
                TPlO3.eeGvX4e(this.njNibPNp, scratchCardData, function0);
            }
        }, j10);
        if (scratchCardData.isProTipFlow()) {
            return;
        }
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        int i11 = Integer.parseInt(commonUtility.aNB31q());
        int i12 = i11 + 1;
        Zp.AAnYcst aAnYcst = new Zp.AAnYcst(scratchCardData.originalRedeemptionType, Integer.valueOf(i11), Integer.valueOf(i12), Boolean.TRUE, scratchCardData);
        Function1 function1 = this.xDFeab8G;
        if (function1 != null) {
            function1.invoke(aAnYcst);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i12);
        commonUtility.aB0u11(sb2.toString());
    }

    public final void eS7gMnr() {
        iQPti();
        JQAVH.njNibPNp.osx7Pl0E();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = pfHToxF().nuVNgEgU().iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ScratchCardData scratchCardData = (ScratchCardData) it2.next();
            if (scratchCardData.isCardScratched && !scratchCardData.isCustomType) {
                i11++;
                String str = scratchCardData.scratchCardId;
                if (str == null) {
                    str = "";
                }
                arrayList.add(str);
                ScratchCardData scratchCardData2 = scratchCardData.childScratchCardDataItem;
                if (scratchCardData2 != null && scratchCardData2.isCardScratched) {
                    String str2 = scratchCardData2.scratchCardId;
                    arrayList.add(str2 != null ? str2 : "");
                }
            }
            if (scratchCardData.isCardViewedInCarousel) {
                i10++;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = pfHToxF().nuVNgEgU().size();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(size);
        arrayList2.add(sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i10);
        arrayList2.add(sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append(i11);
        arrayList2.add(sb4.toString());
        mnnFu(u4hrVG5i(), "cashback_offers", "SC_Scratch_interaction", arrayList2, "new_mt_post_txn_screen_sdk_carousel", "cashback");
        if (i11 == pfHToxF().nuVNgEgU().size() && i11 > 0) {
            CommonUtility.eszJ2B0a.pfHToxF(0);
            net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp.ivfTYNl();
        }
        if (this.tsE7SX) {
            if (arrayList.size() > 0) {
                ax4dV("V4PostTxnCashbackHelper -> onBackPressed() triggered totalCardsScratched : " + i11 + " alreadyScratchedIds: " + CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null) + " ");
                boolean z10 = this.tsE7SX;
                StringBuilder sb5 = new StringBuilder();
                sb5.append("V4PostTxnCashbackHelper -> onBackPressed() triggered invokeNewCarouselFlowDirect flag value : ");
                sb5.append(z10);
                ax4dV(sb5.toString());
                net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp.zDWsfFRp(EventType.CASHBACK, new p289jd.MY3jR(p289jd.AAnYcst.C1473AAnYcst.aXYSYCVY, "", CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null), "SCRATCH_CARD_IDS_NOTIFY_EVENT"));
                ax4dV("V4PostTxnCashbackHelper -> onBackPressed() triggered postScratchCardIdEvent fired");
            } else {
                ax4dV("V4PostTxnCashbackHelper -> onBackPressed() triggered -> No scratch card scratched, EventFlux not fired ");
            }
        }
        if (i11 > 0 || this.vzUOf) {
            Intent intent = new Intent();
            intent.putExtra("totalScratchedCard", i11);
            intent.putExtra("open_carousel", this.egwiL);
            intent.putExtra("isSpinWheelEventReceived", this.vzUOf);
            u4hrVG5i().setResult(-1, intent);
        }
        this.vzUOf = false;
    }

    public final void fJF5ikJ() {
        p605tp.AAnYcst aAnYcstAXYSYCVY = p605tp.XbU7b.eszJ2B0a().ivfTYNl(new p635up.XbU7b()).eszJ2B0a(new p752yp.MY3jR(this)).zDWsfFRp(new p752yp.JQAVH(u4hrVG5i())).eLbhX59K(new p635up.MY3jR(Zp.RFQ3AA8.AAnYcst.eszJ2B0a.rjljd6i())).aXYSYCVY();
        lRish(aAnYcstAXYSYCVY.ivfTYNl());
        aAnYcstAXYSYCVY.eLbhX59K(sgCXktTD());
        sgCXktTD().mbqfW(this.tEbMphw);
        aaT6EaG(aAnYcstAXYSYCVY.aXYSYCVY());
        aAnYcstAXYSYCVY.eszJ2B0a(pfHToxF());
        ax4dV("V4PostTxnCashbackHelper -> invokeDaggerObject() called : dealOfferViewModel : " + sgCXktTD() + "scratchCardViewModel" + pfHToxF());
    }

    public final void g6RGH0() {
        if (Tp.N1vNRFSd.eszJ2B0a.cn2fu()) {
            try {
                net.one97.paytm.vipcashback.utils.ItX6BnZf.njNibPNp.eLbhX59K(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.IMpOqqn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.bYzRfh(this.njNibPNp, (ScratchCardFluxModel) obj);
                    }
                });
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(new Exception("V4 initializeSpinWheelFluxSubscriber failed", e10));
            }
        }
    }

    public final String gGesuy64(p411nc.O5Z56VT6 o5z56vt6) {
        String strBJd1xA = bJd1xA(o5z56vt6);
        Boolean boolQ1ORKN = o5z56vt6.q1ORKN();
        Boolean bool = Boolean.TRUE;
        String str = "?filter=" + (Intrinsics.areEqual(boolQ1ORKN, bool) ? "BANK_OFFER,SUPERCASH" : "SUPERCASH");
        String strUTIfLNK0 = o5z56vt6.uTIfLNK0();
        if (strUTIfLNK0 != null && strUTIfLNK0.length() != 0) {
            str = ((Object) str) + "&paytm_order_id=" + strUTIfLNK0;
        }
        if (strBJd1xA != null && strBJd1xA.length() != 0 && !p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL.equals(strBJd1xA)) {
            str = ((Object) str) + "&txn_id=" + strBJd1xA;
        }
        if (Intrinsics.areEqual(o5z56vt6.q1ORKN(), bool)) {
            String strUYRSwDm = o5z56vt6.uYRSwDm();
            if (strUYRSwDm != null && strUYRSwDm.length() != 0) {
                str = ((Object) str) + "&pg_mid=" + strUYRSwDm;
            }
            String strYxejkub = o5z56vt6.yxejkub();
            if (strYxejkub != null && strYxejkub.length() != 0) {
                str = ((Object) str) + "&pg_order_id=" + strYxejkub;
            }
        }
        String str2 = ((Object) str) + "&vertical_name=" + o5z56vt6.jAM6dcNA();
        if (str2 == null) {
            str2 = "";
        }
        ax4dV("V4PostTxnCashbackHelper -> getQueryParam() " + ((Object) str2));
        return str2;
    }

    public final void gUh8W(ScratchCardData scratchCardData, int i10) {
        PPSCustomScratchableRelativeLayout pPSCustomScratchableRelativeLayout;
        ax4dV("V4PostTxnCashbackHelper -> Ads MergeCard -> isScratchCard " + scratchCardData.isScratchCard);
        if (!scratchCardData.isScratchCard) {
            scratchCardData.isScratchCard = true;
            ax4dV("V4PostTxnCashbackHelper -> Ads MergeCard -> Explicit isScratchCard properties set true true");
        }
        if (!this.bBHqyf) {
            if (i10 < pfHToxF().nuVNgEgU().size()) {
                Object obj = pfHToxF().nuVNgEgU().get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                ScratchCardData scratchCardData2 = (ScratchCardData) obj;
                pfHToxF().nuVNgEgU().remove(i10);
                scratchCardData.childScratchCardDataItem = scratchCardData2;
                scratchCardData.isCardScratched = scratchCardData2.isCardScratched;
                scratchCardData.isCardViewed = scratchCardData2.isCardViewed;
                pfHToxF().pYrsb(scratchCardData.scratchCardId);
                if (kuaYnerb()) {
                    scratchCardData.isDealCardAnimationPlayed = true;
                    scratchCardData2.isDealCardAnimationPlayed = true;
                }
                pfHToxF().nuVNgEgU().add(i10, scratchCardData);
                vY04b(scratchCardData);
                yRhi0ouT(scratchCardData);
                return;
            }
            return;
        }
        scratchCardData.isCardScratched = true;
        scratchCardData.isCardViewed = true;
        View viewDUI84 = LzHtV.eszJ2B0a.dUI84(scratchCardData, u4hrVG5i(), true, false, new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.O0DWnU
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TPlO3.kYt7w((ScratchCardData) obj2);
            }
        });
        this.ca3iT = viewDUI84;
        if (viewDUI84 != null && (pPSCustomScratchableRelativeLayout = (PPSCustomScratchableRelativeLayout) viewDUI84.findViewById(Mp.W7Cnq5.v4scratch_view)) != null) {
            pPSCustomScratchableRelativeLayout.eLbhX59K();
        }
        ScratchCardPluginView scratchCardPluginView = this.dNE3s;
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = null;
        if (scratchCardPluginView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
            scratchCardPluginView = null;
        }
        scratchCardPluginView.ajI4U("", this.ca3iT, null, scratchCardData);
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel2 = this.i2VlO;
        if (v4PostTxnCashbackViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            v4PostTxnCashbackViewModel2 = null;
        }
        scratchCardData.childScratchCardDataItem = v4PostTxnCashbackViewModel2.getPrimaryCardData();
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel3 = this.i2VlO;
        if (v4PostTxnCashbackViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
        } else {
            v4PostTxnCashbackViewModel = v4PostTxnCashbackViewModel3;
        }
        v4PostTxnCashbackViewModel.znIff(scratchCardData);
        if (scratchCardData.isProTipFlow()) {
            return;
        }
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        int i11 = Integer.parseInt(commonUtility.aNB31q());
        int i12 = i11 + 1;
        Zp.AAnYcst aAnYcst = new Zp.AAnYcst(scratchCardData.originalRedeemptionType, Integer.valueOf(i11), Integer.valueOf(i12), Boolean.TRUE, scratchCardData);
        Function1 function1 = this.xDFeab8G;
        if (function1 != null) {
            function1.invoke(aAnYcst);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i12);
        commonUtility.aB0u11(sb2.toString());
    }

    @Override // androidx.lifecycle.VaiTyLF
    public androidx.lifecycle.PNhZ1c getViewModelStore() {
        if (!kuaYnerb()) {
            return this.tsE7SX ? u4hrVG5i().getViewModelStore() : CommonUtility.eszJ2B0a.yiLiUsMh();
        }
        androidx.lifecycle.PNhZ1c pNhZ1cMyMyVU = CommonUtility.eszJ2B0a.myMyVU();
        return pNhZ1cMyMyVU == null ? u4hrVG5i().getViewModelStore() : pNhZ1cMyMyVU;
    }

    public final void h50zL1N() {
        ScratchCardPluginView scratchCardPluginView = this.dNE3s;
        if (scratchCardPluginView != null) {
            if (scratchCardPluginView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
                scratchCardPluginView = null;
            }
            scratchCardPluginView.rrOpSI();
        }
    }

    public final void hFmLjv(FragmentActivity appCompatActivity, Lx1jI scratchCardInterface, boolean z10, int i10, String scratchCardId, boolean z11, String scIDs, String dummyScId, String deeplinkDealIds) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        Intrinsics.checkNotNullParameter(scratchCardInterface, "scratchCardInterface");
        Intrinsics.checkNotNullParameter(scratchCardId, "scratchCardId");
        Intrinsics.checkNotNullParameter(scIDs, "scIDs");
        Intrinsics.checkNotNullParameter(dummyScId, "dummyScId");
        Intrinsics.checkNotNullParameter(deeplinkDealIds, "deeplinkDealIds");
        this.tEbMphw = scIDs;
        this.mmRtg = dummyScId;
        this.gWHlGdCk = z11;
        this.rNBr2J6 = false;
        this.tsE7SX = true;
        this.hPPIn = scratchCardId;
        this.qLTwSRg = i10;
        this.lw3QOa = z10;
        this.bBHqyf = false;
        mO2eijT(appCompatActivity);
        rOicYIrx(scratchCardInterface);
        net.one97.paytm.vipcashback.utils.GMtmhHQ.eszJ2B0a.aXYSYCVY(u4hrVG5i(), true);
        fJF5ikJ();
        if (!TextUtils.isEmpty(deeplinkDealIds)) {
            sgCXktTD().zqwV0(deeplinkDealIds);
            pfHToxF().uahdTd(deeplinkDealIds);
            ax4dV("V4PostTxnCashbackHelper -> initCarouselFlow applied deeplink dealIds (lucky-draw / scratched parity): " + deeplinkDealIds);
        }
        kOOHmYh();
        ixFdeR(u4hrVG5i());
        k1RnCK1W();
        dQccS3();
        JQAVH.njNibPNp.eLbhX59K(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.elpzZmY(this.njNibPNp, (String) obj);
            }
        });
        ax4dV("V4PostTxnCashbackHelper -> initCarouselFlow  itemClickPosition : " + i10 + " isCarousleFlowInVokeFromPPSFlow : " + this.lw3QOa + " isPPSFlow : " + this.bBHqyf);
        g6RGH0();
    }

    public final void hdY4U1I(p411nc.O5Z56VT6 initializer, p411nc.LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        if (k3b39g5("onTransactionCompleteV7")) {
            if (!Intrinsics.areEqual(this.c7YX1WU9.get(this.lxTJQA), Boolean.FALSE)) {
                ax4dV("V4PostTxnCashbackHelper ->unwanted  onTransactionCompleteV7 function triggered");
                return;
            }
            this.c7YX1WU9.put(this.lxTJQA, Boolean.TRUE);
            CommonUtility.eszJ2B0a.pIeOLUO0(true);
            net.one97.paytm.vipcashback.kmp.gmvstreak.W7Cnq5.eszJ2B0a.aXYSYCVY(true);
            String strBJd1xA = bJd1xA(initializer);
            if (!TextUtils.isEmpty(strBJd1xA) && !p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL.equals(strBJd1xA) && !"NULL".equals(strBJd1xA)) {
                V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = this.i2VlO;
                if (v4PostTxnCashbackViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
                    v4PostTxnCashbackViewModel = null;
                }
                v4PostTxnCashbackViewModel.pYrsb(gGesuy64(initializer));
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("Transaction Id is null case found");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("getPgTxnId " + initializer.mTWLV());
            arrayList2.add("getUPIId " + initializer.rJCQt16());
            arrayList2.add("getWalletId " + initializer.rtsRj());
            arrayList2.add("getOrderId " + initializer.uTIfLNK0());
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendCashbackHawkEyeEvent(arrayList, u4hrVG5i().getClass().getName(), CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null), u4hrVG5i(), "cashback", SDKConstants.EventType.LocalError);
        }
    }

    public final void hk3cm() {
        CommonUtility.eszJ2B0a.supclA();
    }

    public final void i8UtiT() {
        this.cOkM2 = false;
        this.sRtu3PUY = false;
    }

    public final void iQPti() {
        LzHtV.eszJ2B0a.eLbhX59K();
    }

    public final boolean iqeJCB(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ax4dV("V4PostTxnCashbackHelper -> isSFDataAvailable()");
        String strELbhX59K = p497q7.Bv3FS.eLbhX59K(context, false);
        SFContainer companion = SFManager.INSTANCE.getInstance(this, new SFContainerModel((Tp.N1vNRFSd.eszJ2B0a.kuaYnerb() + "?user_id=" + net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getUserId(context) + strELbhX59K) + "&tag=cashback", "CASHBACK", CJRCommonNetworkCall.VerticalId.CASHBACK, (SFUtils.BannerOrientation) null, 0, 24, (DefaultConstructorMarker) null));
        this.vskcqLTQ = companion;
        if (companion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfInstance");
            companion = null;
        }
        return companion.getPreviousSanitizeModel() != null;
    }

    public final void ixFdeR(Context context) {
        ax4dV("V4PostTxnCashbackHelpher -> initSfCall() called : isPPSFlow : ");
        String strELbhX59K = p497q7.Bv3FS.eLbhX59K(context, false);
        SFContainer sFContainerAttachObserver = SFManager.INSTANCE.getInstance(this, new SFContainerModel((Tp.N1vNRFSd.eszJ2B0a.kuaYnerb() + "?user_id=" + net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getUserId(context) + strELbhX59K) + "&tag=cashback,CASHBACK_PPS", "CASHBACK", CJRCommonNetworkCall.VerticalId.CASHBACK, (SFUtils.BannerOrientation) null, 0, 24, (DefaultConstructorMarker) null)).attachObserver(this.qfNLGfG, false);
        this.vskcqLTQ = sFContainerAttachObserver;
        if (sFContainerAttachObserver == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfInstance");
            sFContainerAttachObserver = null;
        }
        SFContainer.DefaultImpls.getStoreFrontReponse$default(sFContainerAttachObserver, CommonMethods.eszJ2B0a.gOqrBax(), null, 2, null);
    }

    public final void jAMNa31d(final int i10) {
        String str;
        ArrayList arrayListNuVNgEgU = pfHToxF().nuVNgEgU();
        if (i10 < 0 || i10 >= arrayListNuVNgEgU.size()) {
            ax4dV("V4PostTxnCashbackHelper -> onPageSelected() -> Invalid position " + i10 + " for list size " + arrayListNuVNgEgU.size());
            Ac.HicDZW.zDWsfFRp(new Exception("onPageSelected: Invalid position " + i10 + ", list size: " + arrayListNuVNgEgU.size()));
            return;
        }
        if (i10 == 0) {
            mnnFu(u4hrVG5i(), "cashback_offers", "scratch_card_viewed", nZaGFW(i10, "scratch_card_viewed"), "new_mt_post_txn_screen_sdk_carousel", "cashback");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(((ScratchCardData) arrayListNuVNgEgU.get(i10)).isCardScratched ? "scratched" : "unscratched");
        String str2 = "";
        arrayList.add("");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        arrayList.add(sb2.toString());
        if (this.ytgMq != i10 && !((ScratchCardData) arrayListNuVNgEgU.get(i10)).isCardScratched) {
            mnnFu(u4hrVG5i(), "cashback_offers", "scratch_card_viewed", nZaGFW(i10, "scratch_card_viewed"), "new_mt_post_txn_screen_sdk_carousel", "cashback");
        }
        if (!this.unpHX) {
            this.ytgMq = i10;
            this.unpHX = true;
        }
        int i11 = this.ytgMq;
        if (i11 < i10) {
            arrayList.add("");
            ScratchCardData scratchCardData = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
            if (scratchCardData != null && (str = scratchCardData.type) != null) {
                str2 = str;
            }
            arrayList.add(str2);
            mnnFu(u4hrVG5i(), "cashback_offers", "scratch_card_left_swipe", arrayList, "new_mt_post_txn_screen_sdk_carousel", "cashback");
        } else if (i11 > i10) {
            mnnFu(u4hrVG5i(), "cashback_offers", "scratch_card_right_swipe", arrayList, "new_mt_post_txn_screen_sdk_carousel", "cashback");
        }
        this.ytgMq = i10;
        ViewPager2 mainViewPager = r5PETn().getMainViewPager();
        Intrinsics.checkNotNullExpressionValue(mainViewPager, "getMainViewPager(...)");
        View viewEszJ2B0a = androidx.core.view.D4KLUvX.eszJ2B0a(mainViewPager, 0);
        LzHtV.eszJ2B0a.aXYSYCVY();
        if (pfHToxF().nuVNgEgU().size() == 0) {
            return;
        }
        final ScratchCardData scratchCardData2 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
        if (scratchCardData2 != null && scratchCardData2.isLockedCard) {
            viewEszJ2B0a.post(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.ZnYtB8l
                @Override // java.lang.Runnable
                public final void run() {
                    TPlO3.iH2Sq1o7(scratchCardData2, i10);
                }
            });
        } else if (scratchCardData2 != null && scratchCardData2.showExpiryTimer && !scratchCardData2.isCardScratched) {
            viewEszJ2B0a.post(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.DrXCNOo9
                @Override // java.lang.Runnable
                public final void run() {
                    TPlO3.hykDcAq(this.njNibPNp, scratchCardData2, i10);
                }
            });
        }
        viewEszJ2B0a.post(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.B7egvu
            @Override // java.lang.Runnable
            public final void run() {
                TPlO3.ksKCnVS(this.njNibPNp, i10);
            }
        });
    }

    public final void jNLC3lHE(List list) {
        Object obj;
        if (Tp.N1vNRFSd.eszJ2B0a.cn2fu() && this.gmzPK != null) {
            if (list != null) {
                obj = null;
                for (Object obj2 : list) {
                    if ((obj2 instanceof net.one97.storefront.modal.sfcommon.View) && Intrinsics.areEqual(ViewHolderFactory.TYPE_CAROUSEL_SCRATCH_CARD, ((net.one97.storefront.modal.sfcommon.View) obj2).getType())) {
                        obj = obj2;
                    }
                }
            } else {
                obj = null;
            }
            if (obj == null) {
                return;
            }
            C6.AAnYcst pref = CashbackPreferenceUtility.INSTANCE.getPref(u4hrVG5i());
            List<Item> items = ((net.one97.storefront.modal.sfcommon.View) obj).getItems();
            List<Item> list2 = items;
            if (list2 == null || list2.isEmpty()) {
                if (pref != null) {
                    pref.wtGiK9b("spin_wheel_caching_key", "", false);
                }
                DealOfferViewModel.mnnFu(sgCXktTD(), null, false, 2, null);
            } else {
                sgCXktTD().ahxwvx7(items, true);
                pGHyP(items, pref);
                CommonMethods.eszJ2B0a.pv6OM(u4hrVG5i(), "cashback_offers", "/cashback-landing", "spin_banner_available", CollectionsKt.arrayListOf(String.valueOf(items.size())));
            }
            if (sgCXktTD().getData().isEmpty()) {
                return;
            }
            sgCXktTD().aJzbOa5L();
            if (this.zYD7SXW6 == null || kuaYnerb()) {
                return;
            }
            pfHToxF().aVvcBYIN(null, sgCXktTD().getData(), CommonMethods.eszJ2B0a.oFBLnx7());
        }
    }

    public final void jQ1un5PA(FragmentActivity appCompatActivity, Lx1jI scratchCardInterface, boolean z10, int i10, String scratchCardId, boolean z11, String scIDs, String dummyScId) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        Intrinsics.checkNotNullParameter(scratchCardInterface, "scratchCardInterface");
        Intrinsics.checkNotNullParameter(scratchCardId, "scratchCardId");
        Intrinsics.checkNotNullParameter(scIDs, "scIDs");
        Intrinsics.checkNotNullParameter(dummyScId, "dummyScId");
        this.rNBr2J6 = false;
        this.tEbMphw = scIDs;
        this.mmRtg = dummyScId;
        this.gWHlGdCk = z11;
        this.tsE7SX = false;
        this.hPPIn = scratchCardId;
        this.qLTwSRg = i10;
        this.lw3QOa = z10;
        this.bBHqyf = false;
        mO2eijT(appCompatActivity);
        rOicYIrx(scratchCardInterface);
        net.one97.paytm.vipcashback.utils.GMtmhHQ.eszJ2B0a.aXYSYCVY(u4hrVG5i(), true);
        fJF5ikJ();
        kOOHmYh();
        if (!pe41HzYS(u4hrVG5i())) {
            ixFdeR(u4hrVG5i());
        }
        sgCXktTD().getBasicObservable().ivfTYNl().removeObservers(u4hrVG5i());
        ax4dV("V4PostTxnCashbackHelper ->  dealOfferViewModel.basicObservable.viewobservable observer removed");
        ArrayList arrayList = (ArrayList) pfHToxF().rFPiQv6().getValue();
        if (arrayList != null) {
            pfHToxF().rFPiQv6().removeObservers(u4hrVG5i());
            ax4dV("V4PostTxnCashbackHelper -> scratchCardViewModel.scratchCard observer removed");
            bbHLTg0(arrayList, i10);
        }
        dQccS3();
        ax4dV("V4PostTxnCashbackHelper -> initCarouselFlowForPPS  itemClickPosition : " + i10 + " isCarousleFlowInVokeFromPPSFlow : " + this.lw3QOa + " isPPSFlow : " + this.bBHqyf);
        JQAVH.njNibPNp.eLbhX59K(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.k85yoboL(this.njNibPNp, (String) obj);
            }
        });
        g6RGH0();
    }

    public final void jcL6PiUV() {
        if (this.pz7TsV == null) {
            return;
        }
        Lx1jI lx1jIR5PETn = r5PETn();
        p029aq.RFQ3AA8 rfq3aa8 = this.pz7TsV;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardCarouselAdapter");
            rfq3aa8 = null;
        }
        lx1jIR5PETn.setAdapter(rfq3aa8);
        ViewPager2 mainViewPager = r5PETn().getMainViewPager();
        ArrayList arrayListNuVNgEgU = pfHToxF().nuVNgEgU();
        if (arrayListNuVNgEgU.isEmpty()) {
            return;
        }
        mainViewPager.setCurrentItem(RangesKt.coerceIn(mainViewPager.getCurrentItem(), 0, arrayListNuVNgEgU.size() - 1), false);
    }

    public final int jwHWK(String str) {
        int i10 = -1;
        int i11 = 0;
        for (Object obj : pfHToxF().nuVNgEgU()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((ScratchCardData) obj).scratchCardId, str)) {
                i10 = i11;
            }
            i11 = i12;
        }
        return i10;
    }

    public final void k1RnCK1W() {
        ax4dV("V4PostTxnCashbackHelper -> fetchScratchCardDataFromServer() ");
        DealOfferViewModel dealOfferViewModelSgCXktTD = sgCXktTD();
        int iRjljd6i = Zp.RFQ3AA8.AAnYcst.eszJ2B0a.rjljd6i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(iRjljd6i);
        dealOfferViewModelSgCXktTD.ajI4U(sb2.toString());
        if (this.bBHqyf || TextUtils.isEmpty(this.mmRtg) || !this.tsE7SX) {
            return;
        }
        ax4dV("V4PostTxnCashbackHelper -> fetchScratchCardDataFromServer() -> dummyScId " + this.mmRtg);
        sgCXktTD().hk3cm(true, this.mmRtg);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean k3b39g5(String str) {
        if (!this.bBHqyf) {
            if (this.gmzPK != null && this.zYD7SXW6 != null) {
                return true;
            }
            String buildType = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBuildType();
            if (buildType != null) {
                switch (buildType.hashCode()) {
                    case -1897523141:
                        buildType.equals(SDKConstants.KEY_STAGING_API);
                        break;
                    case 95458899:
                        buildType.equals("debug");
                        break;
                    case 547382528:
                        buildType.equals("launchtime");
                        break;
                    case 1090594823:
                        if (buildType.equals("release")) {
                            Ac.HicDZW.zDWsfFRp(new Exception("Without Initialized v4PostTxnCashbackHelper calling the " + str + " function."));
                        }
                        break;
                }
            }
            return false;
        }
        if (this.i2VlO != null && this.gmzPK != null && this.zYD7SXW6 != null) {
            return true;
        }
        String buildType2 = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBuildType();
        if (buildType2 != null) {
            switch (buildType2.hashCode()) {
                case -1897523141:
                    buildType2.equals(SDKConstants.KEY_STAGING_API);
                    break;
                case 95458899:
                    buildType2.equals("debug");
                    break;
                case 547382528:
                    buildType2.equals("launchtime");
                    break;
                case 1090594823:
                    if (buildType2.equals("release")) {
                        Ac.HicDZW.zDWsfFRp(new Exception("Without Initialized v4PostTxnCashbackHelper calling the " + str + " function."));
                    }
                    break;
            }
        }
        return false;
    }

    public final void kOOHmYh() {
        if (kuaYnerb() && this.zYD7SXW6 != null) {
            pfHToxF().lAA5v0F();
        }
        sgCXktTD().getBasicObservable().ivfTYNl().observe(u4hrVG5i(), new LNd998w(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.wZvYQ(this.njNibPNp, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
            }
        }));
        if (!this.bBHqyf) {
            sgCXktTD().getBasicObservable().aXYSYCVY().observe(u4hrVG5i(), new LNd998w(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.VI3TfJlk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TPlO3.akPTh9t(this.njNibPNp, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
                }
            }));
        }
        pfHToxF().rFPiQv6().observe(u4hrVG5i(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.pps.utils.Gyx10a
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                TPlO3.oqgjooY(this.njNibPNp, (ArrayList) obj);
            }
        });
        pfHToxF().get_scratchCardSingle().observe(u4hrVG5i(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.pps.utils.NUIvmoc
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                TPlO3.htsFy(this.njNibPNp, (ScratchCardData) obj);
            }
        });
        final net.one97.paytm.vipcashback.utils.Qq2TyU2J qq2TyU2J = new net.one97.paytm.vipcashback.utils.Qq2TyU2J(u4hrVG5i());
        pfHToxF().getAdsApiTriggered().observe(u4hrVG5i(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.pps.utils.O5Z56VT6
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                TPlO3.dhljW(this.njNibPNp, qq2TyU2J, (Pair) obj);
            }
        });
        pfHToxF().getAdsFailureCallback().observe(u4hrVG5i(), new LNd998w(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.baBvqf(this.njNibPNp, (CashbackAllCards) obj);
            }
        }));
        pfHToxF().getAdsSuccessCallback().observe(u4hrVG5i(), new LNd998w(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.zlPyDfl(this.njNibPNp, (CashbackAllCards) obj);
            }
        }));
        pfHToxF().getPromoMergeCardSuccessCallback().observe(u4hrVG5i(), new LNd998w(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.gbFHS2(this.njNibPNp, (CashBackTxnOrderStatus) obj);
            }
        }));
        pfHToxF().getPromoMergeFailureCallback().observe(u4hrVG5i(), new LNd998w(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.XR9Xco
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.supclA(this.njNibPNp, (CashBackTxnOrderStatus) obj);
            }
        }));
        lAA5v0F();
        fxjjp3L();
        kHUok5hr();
        pfHToxF().getShowNetworkError().observe(u4hrVG5i(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.pps.utils.LksRT6
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                TPlO3.cn2fu(this.njNibPNp, (CJRCommonNetworkCall) obj);
            }
        });
    }

    public final boolean kuaYnerb() {
        return this.rNBr2J6 && r1Qlf();
    }

    public final void lJEvO(int i10) {
        View view;
        FrameLayout frameLayout;
        View view2;
        FrameLayout frameLayout2;
        View view3;
        FrameLayout frameLayout3;
        ViewPager2 mainViewPager = r5PETn().getMainViewPager();
        Intrinsics.checkNotNullExpressionValue(mainViewPager, "getMainViewPager(...)");
        View viewEszJ2B0a = androidx.core.view.D4KLUvX.eszJ2B0a(mainViewPager, 0);
        Intrinsics.checkNotNull(viewEszJ2B0a, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewEszJ2B0a;
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i10);
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(i10 - 1);
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition3 = recyclerView.findViewHolderForAdapterPosition(i10 + 1);
        if (gMtmhHQFindViewHolderForAdapterPosition2 != null && (view3 = gMtmhHQFindViewHolderForAdapterPosition2.itemView) != null && (frameLayout3 = (FrameLayout) view3.findViewById(Mp.W7Cnq5.v4DisableScratchLayer)) != null) {
            frameLayout3.setVisibility(0);
        }
        if (gMtmhHQFindViewHolderForAdapterPosition3 != null && (view2 = gMtmhHQFindViewHolderForAdapterPosition3.itemView) != null && (frameLayout2 = (FrameLayout) view2.findViewById(Mp.W7Cnq5.v4DisableScratchLayer)) != null) {
            frameLayout2.setVisibility(0);
        }
        if (gMtmhHQFindViewHolderForAdapterPosition == null || (view = gMtmhHQFindViewHolderForAdapterPosition.itemView) == null || (frameLayout = (FrameLayout) view.findViewById(Mp.W7Cnq5.v4DisableScratchLayer)) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    public final void lRish(DealOfferViewModel dealOfferViewModel) {
        Intrinsics.checkNotNullParameter(dealOfferViewModel, "<set-?>");
        this.gmzPK = dealOfferViewModel;
    }

    public final boolean m8rcW6(int i10, ScratchCardData scratchCardData) {
        if (!kuaYnerb()) {
            return false;
        }
        if ((scratchCardData.isCardScratched && (scratchCardData.isDealCardAnimationPlayed || scratchCardData.childScratchCardDataItem != null)) || scratchCardData.isDealCardAnimationPlayed || scratchCardData.childScratchCardDataItem != null) {
            return true;
        }
        ScratchCardData scratchCardData2 = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), i10);
        return scratchCardData2 != null && ((scratchCardData2.isCardScratched && (scratchCardData2.isDealCardAnimationPlayed || scratchCardData2.childScratchCardDataItem != null)) || scratchCardData2.isDealCardAnimationPlayed || scratchCardData2.childScratchCardDataItem != null);
    }

    public final void mO2eijT(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<set-?>");
        this.vo5p9AUA = fragmentActivity;
    }

    public final void mbqfW() {
        ScratchCardPluginView scratchCardPluginView;
        Iterator it2 = pfHToxF().nuVNgEgU().iterator();
        int i10 = 0;
        while (true) {
            p029aq.GU39Hcg gU39Hcg = null;
            if (!it2.hasNext()) {
                break;
            }
            ScratchCardData scratchCardData = (ScratchCardData) it2.next();
            if (pfHToxF().xaBTL6e(scratchCardData.scratchCardId)) {
                scratchCardData.isCardScratched = true;
                scratchCardData.isCardViewed = true;
                ax4dV("V4PostTxnCashbackHelpher -> setupActivityResultLauncher -> position : " + i10 + " ");
                p029aq.GU39Hcg gU39Hcg2 = this.xnFvJEz;
                if (gU39Hcg2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardRaiAdapter");
                } else {
                    gU39Hcg = gU39Hcg2;
                }
                gU39Hcg.notifyItemChanged(i10, scratchCardData);
            }
            i10++;
        }
        if (!pe41HzYS(u4hrVG5i()) || (scratchCardPluginView = this.dNE3s) == null) {
            return;
        }
        if (scratchCardPluginView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
            scratchCardPluginView = null;
        }
        scratchCardPluginView.xtDvlagA(null, null);
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        this.njNibPNp.mnnFu(context, str, str2, arrayList, str3, str4);
    }

    public final void nTsRtF9(final int i10, ScratchCardData scratchCardData) {
        Object next;
        String str;
        ax4dV("V4PostTxnCashbackHelper -> showProTipCardForBLNT function triggered with paymentTypeIdentifier : " + this.jjhZYMmG + " and currentCardPosition : " + i10);
        Iterator it2 = CommonUtility.eszJ2B0a.rtsRj().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.equals(this.jjhZYMmG, ((ProtipData) next).getType(), true));
        ProtipData protipData = (ProtipData) next;
        String str2 = this.jjhZYMmG;
        if (str2 == null || str2.length() == 0 || protipData == null) {
            pfHToxF().get_scratchCardSingle().postValue(scratchCardData);
            return;
        }
        ScratchCardViewModel scratchCardViewModelPfHToxF = pfHToxF();
        FragmentActivity fragmentActivityU4hrVG5i = u4hrVG5i();
        if (scratchCardData == null || (str = scratchCardData.type) == null) {
            str = "";
        }
        final ScratchCardData scratchCardDataMtvoSHYx = scratchCardViewModelPfHToxF.mtvoSHYx(fragmentActivityU4hrVG5i, str, 2000, 3000);
        if (scratchCardDataMtvoSHYx != null) {
            scratchCardDataMtvoSHYx.isBlntProtTip = true;
            String title = protipData.getTitle();
            if (title == null) {
                title = "";
            }
            scratchCardDataMtvoSHYx.dealValue = title;
            String ctaText = protipData.getCtaText();
            if (ctaText == null) {
                ctaText = "";
            }
            scratchCardDataMtvoSHYx.redemptionCTA = ctaText;
            String ctaDeeplink = protipData.getCtaDeeplink();
            if (ctaDeeplink == null) {
                ctaDeeplink = "";
            }
            scratchCardDataMtvoSHYx.redemptionCTADeeplink = ctaDeeplink;
            String badge = protipData.getBadge();
            if (badge == null) {
                badge = "";
            }
            scratchCardDataMtvoSHYx.dealBrand = badge;
            FragmentActivity fragmentActivityU4hrVG5i2 = u4hrVG5i();
            String str3 = scratchCardDataMtvoSHYx.dealValue;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = scratchCardDataMtvoSHYx.redemptionCTA;
            mnnFu(fragmentActivityU4hrVG5i2, "cashback_voucher", "scratch_card_merged_card_shown", CollectionsKt.arrayListOf("GOLDCOINS", "pro_tip", str3, str4 != null ? str4 : ""), u4hrVG5i() instanceof V4ScratchCardCarouselActivity ? "new_mt_post_txn_screen_sdk_carousel" : "new_mt_post_txn_screen_sdk", "cashback");
            Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
            ax4dV("V4PostTxnCashbackHelper -> paymentTypeIdentifier condition matched and before handler code execute : " + n1vNRFSd.eTQUrp());
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.Db8eU7XV
                @Override // java.lang.Runnable
                public final void run() {
                    TPlO3.rJZoEBN(this.njNibPNp, scratchCardDataMtvoSHYx, i10);
                }
            }, (long) n1vNRFSd.eTQUrp());
        }
    }

    public final long o2Yc6s8() {
        return Tp.N1vNRFSd.eszJ2B0a.nZaGFW() * 3600000;
    }

    public final void o8XBpFs(int i10, String str, Function0 function0, long j10) {
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        ScratchCardData scratchCardDataMtvoSHYx = (n1vNRFSd.rtsRj() && new net.one97.paytm.vipcashback.utils.Qq2TyU2J(u4hrVG5i()).eLbhX59K("pro_tip_timing", n1vNRFSd.elpzZmY(), new Function0() { // from class: net.one97.paytm.vipcashback.pps.utils.QChIE25g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TPlO3.zqwV0();
            }
        })) ? pfHToxF().mtvoSHYx(u4hrVG5i(), str, 1000, 2000) : null;
        if (scratchCardDataMtvoSHYx == null) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        FragmentActivity fragmentActivityU4hrVG5i = u4hrVG5i();
        String str2 = scratchCardDataMtvoSHYx.dealValue;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = scratchCardDataMtvoSHYx.redemptionCTA;
        mnnFu(fragmentActivityU4hrVG5i, "cashback_voucher", "scratch_card_merged_card_shown", CollectionsKt.arrayListOf("GOLDCOINS", "pro_tip", str2, str3 != null ? str3 : ""), u4hrVG5i() instanceof V4ScratchCardCarouselActivity ? "new_mt_post_txn_screen_sdk_carousel" : "new_mt_post_txn_screen_sdk", "cashback");
        eGN7m5(scratchCardDataMtvoSHYx, i10, function0, j10);
    }

    @Override // aq.RFQ3AA8.AAnYcst
    public void onLoadMore() {
        if (!sgCXktTD().lAA5v0F() || sgCXktTD().zY0gbzI()) {
            return;
        }
        ax4dV("V4PostTxnCashbackHelper -> onLoadMore() ");
        sgCXktTD().kuaYnerb();
        int size = ((pfHToxF().nuVNgEgU().size() / 20) + (pfHToxF().nuVNgEgU().size() % 20 == 0 ? 0 : 1)) - 1;
        FragmentActivity fragmentActivityU4hrVG5i = u4hrVG5i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(size);
        mnnFu(fragmentActivityU4hrVG5i, "cashback_offers", "SC_carousel_next", CollectionsKt.arrayListOf("", "", sb2.toString()), "new_mt_post_txn_screen_sdk_carousel", "cashback");
    }

    public final void ouycaSm() {
        ax4dV("dummy card hidden by GTM; purple strip left visible");
        ScratchCardPluginView scratchCardPluginView = this.dNE3s;
        if (scratchCardPluginView != null) {
            if (scratchCardPluginView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
                scratchCardPluginView = null;
            }
            scratchCardPluginView.qCP0O();
        }
    }

    public final void p5ixf7A(int i10) {
        if (Tp.N1vNRFSd.eszJ2B0a.jNLC3lHE() && i10 == 1) {
            RecyclerView.GU39Hcg adapter = r5PETn().getMainViewPager().getAdapter();
            if ((adapter != null ? adapter.getItemCount() : 0) == 2) {
                ViewPager2 mainViewPager = r5PETn().getMainViewPager();
                Intrinsics.checkNotNullExpressionValue(mainViewPager, "getMainViewPager(...)");
                qTUhfZ(mainViewPager, -10000.0f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void pCNha() {
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = this.i2VlO;
        ScratchCardPluginView scratchCardPluginView = null;
        if (v4PostTxnCashbackViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            v4PostTxnCashbackViewModel = null;
        }
        ScratchCardData primaryCardData = v4PostTxnCashbackViewModel.getPrimaryCardData();
        if (primaryCardData != null) {
            pfHToxF().nuVNgEgU().add(0, primaryCardData);
        } else {
            Ac.HicDZW.zDWsfFRp(new Exception("Primary card data object received null"));
        }
        pjLCAo();
        ScratchCardPluginView scratchCardPluginView2 = this.dNE3s;
        if (scratchCardPluginView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
            scratchCardPluginView2 = null;
        }
        p029aq.GU39Hcg gU39Hcg = this.xnFvJEz;
        if (gU39Hcg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardRaiAdapter");
            gU39Hcg = null;
        }
        scratchCardPluginView2.cn2fu(gU39Hcg);
        if (this.egwiL) {
            ScratchCardPluginView scratchCardPluginView3 = this.dNE3s;
            if (scratchCardPluginView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
                scratchCardPluginView3 = null;
            }
            scratchCardPluginView3.myMyVU(this.egwiL, this.kTQyJgB);
        }
        i8UtiT();
        ScratchCardPluginView scratchCardPluginView4 = this.dNE3s;
        if (scratchCardPluginView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
        } else {
            scratchCardPluginView = scratchCardPluginView4;
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                TPlO3.tLvuDX9(this.njNibPNp);
            }
        }, scratchCardPluginView.m7KrVcu() ? 3500L : 0L);
        Pair pairEGN7m5 = pfHToxF().eGN7m5(pfHToxF().nuVNgEgU());
        FragmentActivity fragmentActivityU4hrVG5i = u4hrVG5i();
        Object second = pairEGN7m5.getSecond();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(second);
        mnnFu(fragmentActivityU4hrVG5i, "cashback_offers", "SC_tray_viewed", CollectionsKt.arrayListOf("", "", "", pairEGN7m5.getFirst(), "", sb2.toString()), "new_mt_post_txn_screen_sdk", "cashback");
    }

    public final void pGHyP(List list, C6.AAnYcst aAnYcst) {
        if (list == null) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            String strBsO5Vo = aAnYcst != null ? aAnYcst.bsO5Vo("spin_wheel_caching_key", "", false) : null;
            if (strBsO5Vo != null && strBsO5Vo.length() != 0) {
                JSONObject jSONObject = new JSONObject(strBsO5Vo);
                Iterator it2 = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Item item = (Item) next;
                    String uniqueId = item.getUniqueId();
                    if (uniqueId != null) {
                        if (!jSONObject.has(uniqueId) || p497q7.ZQB7k.eszJ2B0a.ivfTYNl() - jSONObject.getLong(uniqueId) > o2Yc6s8()) {
                            jSONObject.remove(uniqueId);
                        } else {
                            List luckyWheelList = sgCXktTD().getLuckyWheelList();
                            if (luckyWheelList != null) {
                                luckyWheelList.remove(item);
                            }
                        }
                    }
                }
                if (aAnYcst != null) {
                    aAnYcst.wtGiK9b("spin_wheel_caching_key", jSONObject.toString(), false);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void pIeOLUO0(final ScratchCardData scratchCardData, final boolean z10) {
        ax4dV("V4PostTxnCashbackHelper -> funInvokePrimaryCardAnimation");
        this.zigsCJW = LzHtV.eszJ2B0a.dUI84(scratchCardData, u4hrVG5i(), true, false, new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.ZQB7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.cNOKsX(z10, this, scratchCardData, (ScratchCardData) obj);
            }
        });
        ax4dV("V4PostTxnCashbackHelper -> startPrimaryAnimation called : " + scratchCardData.scratch_card_image);
        ScratchCardPluginView scratchCardPluginView = this.dNE3s;
        View view = null;
        if (scratchCardPluginView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
            scratchCardPluginView = null;
        }
        View view2 = this.zigsCJW;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryCardView");
        } else {
            view = view2;
        }
        String scratch_card_image = scratchCardData.scratch_card_image;
        Intrinsics.checkNotNullExpressionValue(scratch_card_image, "scratch_card_image");
        scratchCardPluginView.yRhi0ouT(view, scratch_card_image, this.jac3rpKK);
        mnnFu(u4hrVG5i(), "post_transaction", "mini_scratch_card_strip_viewed", CollectionsKt.arrayListOf(scratchCardData.originalRedeemptionType, "", "", "", scratchCardData.type), "new_mt_post_txn_screen_sdk", "cashback");
        mnnFu(u4hrVG5i(), "cashback_offers", "primary_scratch_card_viewed", oG3PNj(this, 0, scratchCardData, null, 5, null), "new_mt_post_txn_screen_sdk", "cashback");
    }

    public final void pRC4y(ScratchCardFluxModel scratchCardFluxModel) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(u4hrVG5i()), kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new RFQ3AA8(scratchCardFluxModel, null), 2, null);
    }

    public final void pYrsb() {
        if (pfHToxF().nuVNgEgU().size() <= 0 || this.ytgMq >= pfHToxF().nuVNgEgU().size()) {
            return;
        }
        ScratchCardData scratchCardData = (ScratchCardData) CollectionsKt.getOrNull(pfHToxF().nuVNgEgU(), this.ytgMq);
        if (scratchCardData != null && scratchCardData.isLockedCard) {
            LzHtV.MY3jR.zPJpxWz(LzHtV.eszJ2B0a, scratchCardData.unlocksAtTime, this.ytgMq, scratchCardData.lockedCardView, null, 8, null);
            return;
        }
        if (scratchCardData == null || !scratchCardData.showExpiryTimer || scratchCardData.isCardScratched) {
            return;
        }
        LzHtV.MY3jR mY3jR = LzHtV.eszJ2B0a;
        String str = scratchCardData.expireAt;
        Long longOrNull = str != null ? StringsKt.toLongOrNull(str) : null;
        int i10 = this.ytgMq;
        String str2 = scratchCardData.scratchCardId;
        if (str2 == null) {
            str2 = "";
        }
        mY3jR.rjljd6i(longOrNull, i10, aB0u11(str2), scratchCardData);
    }

    public final boolean pe41HzYS(Context context) {
        ax4dV("V4PostTxnCashbackHelper -> isSFDataAvailable()");
        String strELbhX59K = p497q7.Bv3FS.eLbhX59K(context, false);
        SFContainer companion = SFManager.INSTANCE.getInstance(this, new SFContainerModel((Tp.N1vNRFSd.eszJ2B0a.kuaYnerb() + "?user_id=" + net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getUserId(context) + strELbhX59K) + "&tag=cashback", "CASHBACK", CJRCommonNetworkCall.VerticalId.CASHBACK, (SFUtils.BannerOrientation) null, 0, 24, (DefaultConstructorMarker) null));
        this.vskcqLTQ = companion;
        if (companion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfInstance");
            companion = null;
        }
        SanitizedResponseModel previousSanitizeModel = companion.getPreviousSanitizeModel();
        if (previousSanitizeModel == null) {
            return false;
        }
        r5PETn().xtDvlagA(null, previousSanitizeModel);
        return true;
    }

    public final ScratchCardViewModel pfHToxF() {
        ScratchCardViewModel scratchCardViewModel = this.zYD7SXW6;
        if (scratchCardViewModel != null) {
            return scratchCardViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
        return null;
    }

    public final void pjLCAo() {
        ax4dV("V4PostTxnCashbackHelper -> initRailAdapter()");
        this.xnFvJEz = new p029aq.GU39Hcg(pfHToxF().nuVNgEgU(), this.kTQyJgB, u4hrVG5i());
    }

    public final W7Cnq5 pv6OM() {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("helpherInterface");
        return null;
    }

    public final void qCP0O() {
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = this.i2VlO;
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel2 = null;
        if (v4PostTxnCashbackViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            v4PostTxnCashbackViewModel = null;
        }
        v4PostTxnCashbackViewModel.get_openScratchCardV7().observe(u4hrVG5i(), new LNd998w(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.e13FQ6(this.njNibPNp, (ScratchCardData) obj);
            }
        }));
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel3 = this.i2VlO;
        if (v4PostTxnCashbackViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
        } else {
            v4PostTxnCashbackViewModel2 = v4PostTxnCashbackViewModel3;
        }
        v4PostTxnCashbackViewModel2.get_dummyBetterLuckCard().observe(u4hrVG5i(), new LNd998w(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.ECK8f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.ajI4U(this.njNibPNp, (ScratchCardData) obj);
            }
        }));
    }

    public final void qTUhfZ(ViewPager2 viewPager, float f10) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        if (viewPager.osx7Pl0E() || !viewPager.eszJ2B0a()) {
            return;
        }
        viewPager.zDWsfFRp(f10);
        viewPager.aXYSYCVY();
    }

    public final boolean r1Qlf() {
        return ((Boolean) this.iAc5tE.getValue()).booleanValue();
    }

    public final Lx1jI r5PETn() {
        Lx1jI lx1jI = this.xINpNt2d;
        if (lx1jI != null) {
            return lx1jI;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scratchCardInterface");
        return null;
    }

    public final boolean rD35B() {
        String str = "";
        try {
            String strBsO5Vo = CashbackPreferenceUtility.INSTANCE.getPref(u4hrVG5i()).bsO5Vo("spin_wheel_caching_key", "", false);
            if (strBsO5Vo != null) {
                str = strBsO5Vo;
            }
            if (StringsKt.isBlank(str)) {
                return false;
            }
            return new JSONObject(str).keys().hasNext();
        } catch (Exception unused) {
            return false;
        }
    }

    public final ArrayList rE2D9ww(int i10, ScratchCardData scratchCardData, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(scratchCardData.originalRedeemptionType);
        if (scratchCardData.luckyDraw.booleanValue()) {
            arrayList.add("lucky_draw_scratchcard");
        } else if (scratchCardData.isBetterLuck) {
            arrayList.add("better_luck");
        } else if (scratchCardData.isLockedCard) {
            arrayList.add("locked_scratchcard");
        } else if (scratchCardData.isGoldCard) {
            arrayList.add("gold_scratchcard");
        } else if (scratchCardData.isCustomType) {
            String str2 = scratchCardData.refrenceId;
            if (str2 == null) {
                str2 = "";
            }
            arrayList.add(str2);
        } else {
            arrayList.add("");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        arrayList.add(sb2.toString());
        String str3 = scratchCardData.groupId;
        if (str3 == null || StringsKt.isBlank(str3)) {
            arrayList.add("");
        } else {
            arrayList.add(scratchCardData.groupId);
        }
        if (Intrinsics.areEqual(str, "scratch_card_tapped")) {
            arrayList.add(scratchCardData.isCardScratched ? "scratched" : "unscratched");
        } else {
            arrayList.add("");
        }
        arrayList.add(pfHToxF().nuVNgEgU().size() == 0 ? "" : String.valueOf(pfHToxF().nuVNgEgU().size()));
        if (Intrinsics.areEqual(scratchCardData.originalRedeemptionType, Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.ivfTYNl())) {
            String str4 = scratchCardData.dealId;
            if (str4 == null) {
                str4 = "";
            }
            arrayList.add(str4);
            String str5 = scratchCardData.dealBrand;
            if (str5 == null) {
                str5 = "";
            }
            arrayList.add(str5);
            String str6 = scratchCardData.voucher_brand_description;
            arrayList.add(str6 != null ? str6 : "");
            return arrayList;
        }
        if (!Intrinsics.areEqual("MGV", scratchCardData.originalRedeemptionType)) {
            if (Intrinsics.areEqual("SUPERCASH_GAME", scratchCardData.originalRedeemptionType)) {
                arrayList.add("");
                arrayList.add("");
                String str7 = scratchCardData.dealBrand;
                arrayList.add(str7 != null ? str7 : "");
            }
            return arrayList;
        }
        String str8 = scratchCardData.dealId;
        if (str8 == null) {
            str8 = "";
        }
        arrayList.add(str8);
        String str9 = scratchCardData.dealBrand;
        if (str9 == null) {
            str9 = "";
        }
        arrayList.add(str9);
        arrayList.add("");
        return arrayList;
    }

    public final void rOicYIrx(Lx1jI lx1jI) {
        Intrinsics.checkNotNullParameter(lx1jI, "<set-?>");
        this.xINpNt2d = lx1jI;
    }

    public final void rxiMtKDl(FragmentActivity appCompatActivity, Lx1jI scratchCardInterface, int i10) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        Intrinsics.checkNotNullParameter(scratchCardInterface, "scratchCardInterface");
        if (!r1Qlf()) {
            ax4dV("V4PostTxnCashbackHelper -> initCarouselFlowForCashbackLanding aborted (GTM migrate flag off)");
            Ac.HicDZW.zDWsfFRp(new Exception("V4PostTxnCashbackHelper: landing carousel invoked with GTM migrate flag off"));
            appCompatActivity.finish();
            return;
        }
        if (CommonUtility.eszJ2B0a.myMyVU() == null) {
            Ac.HicDZW.zDWsfFRp(new Exception("V4PostTxnCashbackHelper: landing ViewModelStore missing for carousel"));
            appCompatActivity.finish();
            return;
        }
        this.rNBr2J6 = true;
        this.tsE7SX = false;
        this.bBHqyf = false;
        this.lw3QOa = false;
        mO2eijT(appCompatActivity);
        rOicYIrx(scratchCardInterface);
        fJF5ikJ();
        Integer numValueOf = Integer.valueOf(sgCXktTD().getItemClickPosition());
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            i10 = numValueOf.intValue();
        }
        this.qLTwSRg = i10;
        net.one97.paytm.vipcashback.utils.GMtmhHQ.eszJ2B0a.aXYSYCVY(u4hrVG5i(), true);
        kOOHmYh();
        dQccS3();
        ArrayList arrayList = (ArrayList) pfHToxF().rFPiQv6().getValue();
        if (arrayList != null) {
            pfHToxF().rFPiQv6().removeObservers(u4hrVG5i());
            bbHLTg0(arrayList, this.qLTwSRg);
        }
        g6RGH0();
        ax4dV("V4PostTxnCashbackHelper -> initCarouselFlowForCashbackLanding itemClickPosition: " + this.qLTwSRg);
    }

    public final DealOfferViewModel sgCXktTD() {
        DealOfferViewModel dealOfferViewModel = this.gmzPK;
        if (dealOfferViewModel != null) {
            return dealOfferViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dealOfferViewModel");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t6NhO2() {
        Pair pairT6NhO2 = sgCXktTD().t6NhO2(sgCXktTD().getPreviousList());
        mnnFu(u4hrVG5i(), "cashback_offers", "SC_carousel_viewed", CollectionsKt.arrayListOf("", "", "", pairT6NhO2.getFirst(), "", String.valueOf(((Number) pairT6NhO2.getSecond()).intValue())), "new_mt_post_txn_screen_sdk_carousel", "cashback");
    }

    public final void tF6en9aP(final String scratchCardIdsList) {
        Intrinsics.checkNotNullParameter(scratchCardIdsList, "scratchCardIdsList");
        u4hrVG5i().runOnUiThread(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.UjGBKKw
            @Override // java.lang.Runnable
            public final void run() {
                TPlO3.leZeY(scratchCardIdsList, this);
            }
        });
    }

    public final FragmentActivity u4hrVG5i() {
        FragmentActivity fragmentActivity = this.vo5p9AUA;
        if (fragmentActivity != null) {
            return fragmentActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activity");
        return null;
    }

    public final void ueK9oLv(int i10, int i11, ScratchCardData scratchCardData) {
        String str;
        if (i10 != 1) {
            return;
        }
        ax4dV("V4PostTxnCashbackHelper -> Primary Scratch card scratching event received: ");
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = this.i2VlO;
        if (v4PostTxnCashbackViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            v4PostTxnCashbackViewModel = null;
        }
        ScratchCardData primaryCardData = v4PostTxnCashbackViewModel.getPrimaryCardData();
        if (primaryCardData == null || (str = primaryCardData.scratchCardId) == null) {
            return;
        }
        if (StringsKt.equals("Paytm.Ads", primaryCardData.type, true)) {
            ax4dV("V4PostTxnCashbackHelper -> item Type is " + primaryCardData.type + " Ads fulfillment api triggered");
            pfHToxF().znIff(0, primaryCardData, "PPS_PRIMARY_CARD");
        } else {
            ax4dV("V4PostTxnCashbackHelper -> item Type is " + primaryCardData.type + " Promo fulfillment api triggered");
            pfHToxF().jHZuq(str, 0, primaryCardData, "PPS_PRIMARY_CARD");
        }
        mnnFu(u4hrVG5i(), "cashback_offers", "primary_scratch_card_scratched", oG3PNj(this, 0, primaryCardData, null, 5, null), "new_mt_post_txn_screen_sdk", "cashback");
    }

    public final void vBYu1() {
        if (k3b39g5("onResume()")) {
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            ax4dV("V4PostTxnCashbackHelper -> onResume() function triggered: CommonUtility.flowInvokeFromNewPPStoOldFlow -> " + commonUtility.gA0EO());
            if (commonUtility.gA0EO()) {
                if (commonUtility.sVizei().size() > 0) {
                    pfHToxF().hk3cm(commonUtility.sVizei());
                    ax4dV("V4PostTxnCashbackHelper -> onResume() isPPSFlow -> " + this.bBHqyf);
                    if (this.bBHqyf) {
                        mbqfW();
                    } else {
                        ahxwvx7();
                    }
                }
                vZ7b2();
            }
        }
    }

    public final void vZ7b2() {
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        commonUtility.zgyCN88q(false);
        commonUtility.sVizei().clear();
    }

    public final void vtWRdB6(W7Cnq5 w7Cnq5) {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<set-?>");
        this.fdmP9GD = w7Cnq5;
    }

    public final void wsnPLH(boolean z10) {
        ax4dV("V4PostTxnCashbackHelper -> passOnlyDummyCardToScratchCardViewModel");
        sgCXktTD().i8UtiT(this.mmRtg);
        pfHToxF().aVvcBYIN(null, sgCXktTD().getData(), CommonMethods.eszJ2B0a.oFBLnx7());
        if (z10) {
            sgCXktTD().getBasicObservable().ivfTYNl().removeObservers(u4hrVG5i());
        }
    }

    public final void xAepMXB(FragmentActivity appCompatActivity, final ScratchCardPluginView scratchCardPluginView, W7Cnq5 helpherInterface, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        Intrinsics.checkNotNullParameter(scratchCardPluginView, "scratchCardPluginView");
        Intrinsics.checkNotNullParameter(helpherInterface, "helpherInterface");
        if (!Intrinsics.areEqual(this.c7YX1WU9.get(this.aunfN), Boolean.FALSE)) {
            ax4dV("V4PostTxnCashbackHelper -> Unwanted init() called : isPPSFlow : " + this.bBHqyf + " isAdsTakeOver : " + z10);
            return;
        }
        this.c7YX1WU9.put(this.aunfN, Boolean.TRUE);
        this.bBHqyf = true;
        if (Tp.N1vNRFSd.eszJ2B0a.eS7gMnr()) {
            hk3cm();
        }
        vZ7b2();
        this.jac3rpKK = z10;
        mO2eijT(appCompatActivity);
        this.dNE3s = scratchCardPluginView;
        rOicYIrx(scratchCardPluginView.getScratchCardInterface());
        vtWRdB6(helpherInterface);
        this.jjhZYMmG = str;
        net.one97.paytm.vipcashback.utils.GMtmhHQ.eszJ2B0a.aXYSYCVY(u4hrVG5i(), true);
        fJF5ikJ();
        xtDvlagA();
        qCP0O();
        kOOHmYh();
        ixFdeR(u4hrVG5i());
        net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(this, u4hrVG5i(), "post_transaction", "shimmer_strip_viewed", null, "new_mt_post_txn_screen_sdk", "cashback", 8, null);
        if (!z10) {
            net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(this, u4hrVG5i(), "cashback_offers", "primary_animation_autoload", null, "new_mt_post_txn_screen_sdk", "cashback", 8, null);
        }
        JQAVH.njNibPNp.eLbhX59K(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.BgOcqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TPlO3.tV9jQB5(this.njNibPNp, scratchCardPluginView, (String) obj);
            }
        });
        ax4dV("V4PostTxnCashbackHelper -> init() called : isPPSFlow : " + this.bBHqyf + " isAdsTakeOver : " + z10);
    }

    public final void yRhi0ouT(ScratchCardData scratchCardData) {
        ScratchCardData scratchCardData2;
        ax4dV("V4PostTxnCashbackHelper -> callMergeCardAnimation " + scratchCardData);
        ViewPager2 mainViewPager = r5PETn().getMainViewPager();
        Intrinsics.checkNotNullExpressionValue(mainViewPager, "getMainViewPager(...)");
        int i10 = 0;
        View viewEszJ2B0a = androidx.core.view.D4KLUvX.eszJ2B0a(mainViewPager, 0);
        Intrinsics.checkNotNull(viewEszJ2B0a, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewEszJ2B0a;
        Iterator it2 = pfHToxF().nuVNgEgU().iterator();
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (Intrinsics.areEqual(((ScratchCardData) it2.next()).scratchCardId, scratchCardData.scratchCardId)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i10);
        if (gMtmhHQFindViewHolderForLayoutPosition != null) {
            OhhnIqrf.MY3jR mY3jR = OhhnIqrf.njNibPNp;
            Context context = gMtmhHQFindViewHolderForLayoutPosition.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View itemView = gMtmhHQFindViewHolderForLayoutPosition.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            scratchCardData2 = scratchCardData;
            mY3jR.uYRSwDm(context, itemView, scratchCardData2, this.xDFeab8G, this.bBHqyf);
        } else {
            scratchCardData2 = scratchCardData;
        }
        bzHsCEa(scratchCardData2);
    }

    public final void znIff() {
        if (k3b39g5("sendPPSScreenExpandPulseEvent")) {
            net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(this, u4hrVG5i(), "cashback_offers", "pps_expand", null, "new_mt_post_txn_screen_sdk", "cashback", 8, null);
        }
    }

    public static final Unit baBvqf(TPlO3 tPlO3, CashbackAllCards cashbackAllCards) {
        tPlO3.ax4dV("V4PostTxnCashbackHelper -> attachObserver ->  scratchCardViewModel.adsFailureCallback -> Event received :" + tPlO3.bBHqyf);
        if (tPlO3.bBHqyf) {
            tPlO3.sRtu3PUY = true;
            if (tPlO3.cOkM2) {
                tPlO3.pCNha();
            }
        } else {
            int i10 = cashbackAllCards != null ? cashbackAllCards.currentCardPosition : -1;
            if (i10 == -1 || i10 >= tPlO3.pfHToxF().nuVNgEgU().size()) {
                tPlO3.ax4dV("V4PostTxnCashbackHelper -> adsFailureCallback -> stale currentCardPosition=" + i10 + " vs listSize=" + tPlO3.pfHToxF().nuVNgEgU().size() + "; pulse skipped");
            } else {
                Object obj = tPlO3.pfHToxF().nuVNgEgU().get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                ScratchCardData scratchCardData = (ScratchCardData) obj;
                FragmentActivity fragmentActivityU4hrVG5i = tPlO3.u4hrVG5i();
                String str = scratchCardData.originalRedeemptionType;
                if (str == null) {
                    str = "";
                }
                tPlO3.mnnFu(fragmentActivityU4hrVG5i, "cashback_offers", "ads_request_failed", CollectionsKt.arrayListOf("", str, "", "", scratchCardData.type), tPlO3.bBHqyf ? "new_mt_post_txn_screen_sdk" : COsHXoE.tkA, "cashback");
            }
        }
        return Unit.INSTANCE;
    }

    public static final void hOufK(TPlO3 tPlO3, FragmentActivity fragmentActivity, ActivityResult result) {
        Object obj;
        ScratchCardPluginView scratchCardPluginView;
        Bundle extras;
        Bundle extras2;
        Intrinsics.checkNotNullParameter(result, "result");
        tPlO3.ax4dV(UMYqOM.HPxBBFD);
        boolean z10 = false;
        tPlO3.nhkrxQ = false;
        Intent data = result.getData();
        if (data == null || (extras2 = data.getExtras()) == null || (obj = extras2.get("totalScratchedCard")) == null) {
            obj = 0;
        }
        if (Intrinsics.areEqual(obj, (Object) 0)) {
            return;
        }
        tPlO3.ax4dV("V4PostTxnCashbackHelpher -> setupActivityResultLauncher -> totalScratchedCard count is > 0 : ");
        if (tPlO3.zYD7SXW6 != null) {
            Iterator it2 = tPlO3.pfHToxF().nuVNgEgU().iterator();
            int i10 = 0;
            while (true) {
                p029aq.GU39Hcg gU39Hcg = null;
                if (!it2.hasNext()) {
                    break;
                }
                ScratchCardData scratchCardData = (ScratchCardData) it2.next();
                if (scratchCardData.isCardScratched && tPlO3.pfHToxF().xaBTL6e(scratchCardData.scratchCardId)) {
                    tPlO3.ax4dV("V4PostTxnCashbackHelpher -> setupActivityResultLauncher -> position : " + i10 + " ");
                    p029aq.GU39Hcg gU39Hcg2 = tPlO3.xnFvJEz;
                    if (gU39Hcg2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scratchCardRaiAdapter");
                    } else {
                        gU39Hcg = gU39Hcg2;
                    }
                    gU39Hcg.notifyItemChanged(i10, scratchCardData);
                }
                i10++;
            }
            Intent data2 = result.getData();
            if (data2 != null && (extras = data2.getExtras()) != null) {
                z10 = extras.getBoolean("open_carousel", false);
            }
            tPlO3.ax4dV("V4PostTxnCashbackHelpher -> setupActivityResultLauncher -> open_carousel " + z10);
            if (z10) {
                ScratchCardPluginView scratchCardPluginView2 = tPlO3.dNE3s;
                if (scratchCardPluginView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
                    scratchCardPluginView2 = null;
                }
                scratchCardPluginView2.e13FQ6();
                ScratchCardPluginView scratchCardPluginView3 = tPlO3.dNE3s;
                if (scratchCardPluginView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
                    scratchCardPluginView3 = null;
                }
                scratchCardPluginView3.myMyVU(z10, tPlO3.kTQyJgB);
                tPlO3.egwiL = z10;
                tPlO3.ax4dV("V4PostTxnCashbackHelpher -> setupActivityResultLauncher -> open_carousel is true condition matched");
            } else if (tPlO3.egwiL) {
                ScratchCardPluginView scratchCardPluginView4 = tPlO3.dNE3s;
                if (scratchCardPluginView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
                    scratchCardPluginView4 = null;
                }
                scratchCardPluginView4.e13FQ6();
            }
            if (!tPlO3.pe41HzYS(fragmentActivity) || (scratchCardPluginView = tPlO3.dNE3s) == null) {
                return;
            }
            if (scratchCardPluginView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardPluginView");
                scratchCardPluginView = null;
            }
            scratchCardPluginView.xtDvlagA(null, null);
        }
    }

    public final void q621agW(boolean z10) {
        if (kuaYnerb() && this.zYD7SXW6 != null) {
            ArrayList arrayListNuVNgEgU = pfHToxF().nuVNgEgU();
            if (!arrayListNuVNgEgU.isEmpty()) {
                ax4dV("V4PostTxnCashbackHelper -> passCardListToScratchCardViewModel skipped (landing, " + arrayListNuVNgEgU.size() + " cards)");
                ArrayList arrayList = (ArrayList) pfHToxF().rFPiQv6().getValue();
                if (arrayList != null) {
                    bbHLTg0(arrayList, this.qLTwSRg);
                }
                if (z10) {
                    sgCXktTD().getBasicObservable().ivfTYNl().removeObservers(u4hrVG5i());
                    return;
                }
                return;
            }
        }
        ax4dV("V4PostTxnCashbackHelper-> passCardListToScratchCardViewModel : Before scratch card list count : " + sgCXktTD().getData().size());
        sgCXktTD().kwniG();
        ax4dV(lLImZ.JPNA + sgCXktTD().getData().size());
        pfHToxF().aVvcBYIN(null, sgCXktTD().getData(), CommonMethods.eszJ2B0a.oFBLnx7());
        if (z10) {
            sgCXktTD().getBasicObservable().ivfTYNl().removeObservers(u4hrVG5i());
        }
    }

    public final void xtDvlagA() {
        p059bq.RFQ3AA8 rfq3aa8EszJ2B0a = p059bq.MY3jR.eszJ2B0a().aXYSYCVY(new p752yp.JQAVH(u4hrVG5i())).eLbhX59K(new p089cq.LNd998w(u4hrVG5i())).eszJ2B0a();
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModelEszJ2B0a = rfq3aa8EszJ2B0a.eszJ2B0a();
        this.i2VlO = v4PostTxnCashbackViewModelEszJ2B0a;
        String str = qYkcJkCHDCbfS.SKe;
        if (v4PostTxnCashbackViewModelEszJ2B0a == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = this.i2VlO;
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel2 = null;
        if (v4PostTxnCashbackViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            v4PostTxnCashbackViewModel = null;
        }
        rfq3aa8EszJ2B0a.aXYSYCVY(v4PostTxnCashbackViewModel);
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel3 = this.i2VlO;
        if (v4PostTxnCashbackViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        } else {
            v4PostTxnCashbackViewModel2 = v4PostTxnCashbackViewModel3;
        }
        ax4dV("V4PostTxnCashbackHelpher -> invokePPSDaggerObject() called : v4PostTxnCashbackViewModel : " + v4PostTxnCashbackViewModel2);
    }

    public final void owktvLvb(int i10) {
    }
}
