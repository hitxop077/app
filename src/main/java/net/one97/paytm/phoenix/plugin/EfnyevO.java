package net.one97.paytm.phoenix.plugin;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.SFCallbackListener;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.blueprints.SFWidget;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class EfnyevO extends net.one97.paytm.phoenix.core.AAnYcst {
    public final String bBHqyf;
    public IStaticWidget cOkM2;
    public final String ca3iT;
    public final String dNE3s;
    public final String fdmP9GD;
    public final String gmzPK;
    public final String i2VlO;
    public final AAnYcst lw3QOa;
    public final String njNibPNp;
    public final String pz7TsV;
    public H5Event sRtu3PUY;
    public final String vo5p9AUA;
    public final String vskcqLTQ;
    public final String xINpNt2d;
    public final String xnFvJEz;
    public final kotlinx.coroutines.QChIE25g ytgMq;
    public final String zYD7SXW6;
    public final String zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements p411nc.N1vNRFSd {
        public AAnYcst() {
        }

        @Override // p411nc.LNd998w
        public void aXYSYCVY(String identifier) {
            Intrinsics.checkNotNullParameter(identifier, "identifier");
        }

        @Override // p411nc.N1vNRFSd
        public void eLbhX59K(HashMap map) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                if (map.containsKey("totalLoyaltyPoint")) {
                    jSONObject.put("totalLoyaltyPoint", map.get("totalLoyaltyPoint"));
                }
                if (map.containsKey("tiered")) {
                    jSONObject.put("tiered", map.get("tiered"));
                }
                if (map.containsKey("message")) {
                    jSONObject.put("message", map.get("message"));
                }
            }
            EfnyevO.this.addDataInResult("loyaltyInfo", jSONObject);
            H5Event h5Event = EfnyevO.this.sRtu3PUY;
            if (h5Event != null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(EfnyevO.this, h5Event, null, false, 6, null);
            }
        }

        @Override // p411nc.HicDZW
        public void eszJ2B0a(String str, boolean z10) throws JSONException {
            IStaticWidget iStaticWidget;
            if (z10 && str != null && (iStaticWidget = EfnyevO.this.cOkM2) != null) {
                iStaticWidget.animateView(str);
            }
            EfnyevO.this.addDataInResult("success", Boolean.valueOf(z10));
            H5Event h5Event = EfnyevO.this.sRtu3PUY;
            if (h5Event != null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(EfnyevO.this, h5Event, null, false, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ JSONObject $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Activity activity, JSONObject jSONObject, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$params = jSONObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EfnyevO.this.new LNd998w(this.$activity, this.$params, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            EfnyevO.this.eImdmIyv((AppCompatActivity) this.$activity, this.$params);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements SFCallbackListener {
        public final /* synthetic */ Activity aXYSYCVY;

        public MY3jR(Activity activity) {
            this.aXYSYCVY = activity;
        }

        @Override // net.one97.storefront.network.SFCallbackListener
        public void onFailure(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) throws JSONException {
            super.onFailure(i10, iJRPaytmDataModel, networkCustomError);
            EfnyevO.this.c1pvtY(false);
        }

        @Override // net.one97.storefront.network.SFCallbackListener
        public void onSuccess(SanitizedResponseModel sanitizedResponseModel) throws JSONException {
            if (sanitizedResponseModel != null) {
                EfnyevO.this.sMxPLer(sanitizedResponseModel.getSfWidgets(), this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public N1vNRFSd(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Objects.toString(th2);
            System.out.getClass();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Ref.IntRef $index;
        final /* synthetic */ ViewGroup $parentView;
        final /* synthetic */ Ref.BooleanRef $showFloatingView;
        final /* synthetic */ Ref.ObjectRef<String> $storeFrontUrl;
        int label;
        final /* synthetic */ EfnyevO this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Ref.BooleanRef booleanRef, Ref.IntRef intRef, ViewGroup viewGroup, EfnyevO efnyevO, Activity activity, Ref.ObjectRef<String> objectRef, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$showFloatingView = booleanRef;
            this.$index = intRef;
            this.$parentView = viewGroup;
            this.this$0 = efnyevO;
            this.$activity = activity;
            this.$storeFrontUrl = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$showFloatingView, this.$index, this.$parentView, this.this$0, this.$activity, this.$storeFrontUrl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$showFloatingView.element) {
                int i10 = this.$index.element;
                if (i10 != -1) {
                    this.$parentView.getChildAt(i10).setVisibility(0);
                    this.this$0.c1pvtY(true);
                } else {
                    this.this$0.bsO5Vo(this.$activity, this.$storeFrontUrl.element);
                }
            } else {
                int i11 = this.$index.element;
                if (i11 != -1) {
                    this.$parentView.getChildAt(i11).setVisibility(8);
                    this.this$0.c1pvtY(true);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public EfnyevO() {
        super("paytmOpenScratchCard");
        this.njNibPNp = "orderId";
        this.vo5p9AUA = "pgTransactionId";
        this.gmzPK = "upiTransactionId";
        this.zYD7SXW6 = "walletTransactionId";
        this.xINpNt2d = p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID;
        this.fdmP9GD = TxnTagBottomSheetV3.TRANSACTION_TYPE;
        this.vskcqLTQ = "categoryId";
        this.pz7TsV = "merchantCategory";
        this.dNE3s = "eventType";
        this.i2VlO = "eventId";
        this.zigsCJW = "eventValue";
        this.ca3iT = "storeFrontUrl";
        this.bBHqyf = "showFlotingView";
        this.xnFvJEz = "POSTTRANSACTION";
        this.ytgMq = new N1vNRFSd(kotlinx.coroutines.QChIE25g.mK94T);
        this.lw3QOa = new AAnYcst();
    }

    public final void bsO5Vo(Activity activity, String str) {
        SFInterface.INSTANCE.getStoreFrontReponse(str, new HashMap<>(), CJRCommonNetworkCall.VerticalId.CASHBACK, new MY3jR(activity));
    }

    public final void c1pvtY(boolean z10) throws JSONException {
        addDataInResult("success", Boolean.valueOf(z10));
        H5Event h5Event = this.sRtu3PUY;
        if (h5Event != null) {
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        }
    }

    public final void eImdmIyv(AppCompatActivity appCompatActivity, JSONObject jSONObject) throws JSONException {
        String string;
        boolean z10;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        p411nc.Gyx10a gyx10aEszJ2B0a = p411nc.JQAVH.eszJ2B0a();
        JSONObject jSONObject2 = null;
        boolean z11 = true;
        if (jSONObject != null && jSONObject.has("data") && jSONObject != null) {
            jSONObject2 = jSONObject.getJSONObject("data");
        }
        if (jSONObject2 == null || !jSONObject2.has(this.dNE3s) || jSONObject == null || (string = jSONObject.getString(this.dNE3s)) == null || !string.equals(this.xnFvJEz) || jSONObject2 == null) {
            if (jSONObject2 != null) {
                gyx10aEszJ2B0a.hFmLjv(appCompatActivity, this.lw3QOa, jSONObject2.toString());
                return;
            }
            return;
        }
        nc.O5Z56VT6.MY3jR mY3jR = new nc.O5Z56VT6.MY3jR();
        if (!jSONObject2.has(this.njNibPNp) || (string9 = jSONObject2.getString(this.njNibPNp)) == null || string9.length() == 0) {
            z10 = false;
        } else {
            mY3jR.zDWsfFRp(jSONObject2.getString(this.njNibPNp));
            z10 = true;
        }
        if (jSONObject2.has(this.vo5p9AUA) && (string8 = jSONObject2.getString(this.vo5p9AUA)) != null && string8.length() != 0) {
            mY3jR.ivfTYNl(jSONObject2.getString(this.vo5p9AUA));
            z10 = true;
        }
        if (jSONObject2.has(this.gmzPK) && (string7 = jSONObject2.getString(this.gmzPK)) != null && string7.length() != 0) {
            mY3jR.dUI84(jSONObject2.getString(this.gmzPK));
            z10 = true;
        }
        if (!jSONObject2.has(this.zYD7SXW6) || (string6 = jSONObject2.getString(this.zYD7SXW6)) == null || string6.length() == 0) {
            z11 = z10;
        } else {
            mY3jR.rjljd6i(jSONObject2.getString(this.zYD7SXW6));
        }
        if (jSONObject2.has(this.xINpNt2d) && (string5 = jSONObject2.getString(this.xINpNt2d)) != null && string5.length() != 0) {
            mY3jR.oZ7qYn(jSONObject2.getString(this.xINpNt2d));
        }
        if (jSONObject2.has(this.vskcqLTQ) && (string4 = jSONObject2.getString(this.vskcqLTQ)) != null && string4.length() != 0) {
            mY3jR.aXYSYCVY(jSONObject2.getString(this.vskcqLTQ));
        }
        if (jSONObject2.has(this.pz7TsV) && (string3 = jSONObject2.getString(this.pz7TsV)) != null && string3.length() != 0) {
            mY3jR.eLbhX59K(jSONObject2.getString(this.pz7TsV));
        }
        if (jSONObject2.has(this.fdmP9GD) && (string2 = jSONObject2.getString(this.fdmP9GD)) != null && string2.length() != 0) {
            mY3jR.osx7Pl0E(jSONObject2.getString(this.fdmP9GD));
        }
        if (z11) {
            Intrinsics.checkNotNull(appCompatActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            gyx10aEszJ2B0a.unpHX(appCompatActivity);
            gyx10aEszJ2B0a.k85yoboL(mY3jR.eszJ2B0a(), this.lw3QOa);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        View decorView;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return true;
        }
        this.sRtu3PUY = event;
        Activity activity = event.getActivity();
        if (activity != null) {
            JSONObject params = event.getParams();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (params != null && params.has(this.ca3iT)) {
                objectRef.element = params != null ? params.getString(this.ca3iT) : 0;
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            if (params != null && params.has(this.bBHqyf)) {
                booleanRef.element = params != null ? params.getBoolean(this.bBHqyf) : true;
            }
            CharSequence charSequence = (CharSequence) objectRef.element;
            if (charSequence != null && charSequence.length() != 0) {
                Window window = activity.getWindow();
                ViewGroup viewGroup = (window == null || (decorView = window.getDecorView()) == null) ? null : (ViewGroup) decorView.findViewById(R.id.content);
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = -1;
                if (viewGroup != null) {
                    int childCount = viewGroup.getChildCount();
                    for (int i10 = 0; i10 < childCount; i10++) {
                        if (viewGroup.getChildAt(i10).getId() == net.one97.paytm.R.id.acc_floating_nav_cl) {
                            intRef.element = i10;
                        }
                    }
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K().plus(this.ytgMq)), null, null, new RFQ3AA8(booleanRef, intRef, viewGroup, this, activity, objectRef, null), 3, null);
                }
                return true;
            }
            String string = params != null ? params.getString(this.dNE3s) : null;
            if (string != null && string.length() != 0 && (activity instanceof AppCompatActivity)) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K().plus(this.ytgMq)), null, null, new LNd998w(activity, params, null), 3, null);
            }
        }
        return true;
    }

    public final void n84TFkA9(Activity activity, View view) {
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E;
        View decorView;
        Window window = activity.getWindow();
        ViewGroup viewGroup = (window == null || (decorView = window.getDecorView()) == null) ? null : (ViewGroup) decorView.findViewById(R.id.content);
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
        int dimensionPixelOffset = activity.getResources().getDimensionPixelOffset(net.one97.paytm.R.dimen.dimen_30dp);
        androidx.core.view.HTDmd hTDmdZ3luKc = androidx.core.view.B7egvu.z3luKc(viewGroup);
        int i10 = dimensionPixelOffset + ((hTDmdZ3luKc == null || (n1vNRFSdOsx7Pl0E = hTDmdZ3luKc.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.osx7Pl0E())) == null) ? 0 : n1vNRFSdOsx7Pl0E.zDWsfFRp);
        if (viewGroup instanceof ConstraintLayout) {
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams.q1ORKN = 0;
            layoutParams.rjljd6i = 0;
            layoutParams.ivfTYNl = 0;
            layoutParams.oZ7qYn = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i10;
            viewGroup.addView(view, layoutParams);
            return;
        }
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(14);
            layoutParams2.setMargins(0, 0, 0, i10);
            viewGroup.addView(view, layoutParams2);
            return;
        }
        if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 81;
            layoutParams3.setMargins(0, 0, 0, i10);
            viewGroup.addView(view, layoutParams3);
            return;
        }
        if (viewGroup instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 1;
            layoutParams4.setMargins(0, 0, 0, i10);
            viewGroup.addView(view, layoutParams4);
        }
    }

    public final void sMxPLer(LinkedHashMap linkedHashMap, Activity activity) throws JSONException {
        if (activity instanceof FragmentActivity) {
            IWidgetProvider iWidgetProvider = (IWidgetProvider) linkedHashMap.get(104);
            SFWidget widget = iWidgetProvider != null ? iWidgetProvider.getWidget((FragmentActivity) activity, null) : null;
            if (widget instanceof IStaticWidget) {
                IStaticWidget iStaticWidget = (IStaticWidget) widget;
                this.cOkM2 = iStaticWidget;
                View view = iStaticWidget.getView();
                Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
                n84TFkA9(activity, view);
                c1pvtY(true);
            }
        }
    }
}
