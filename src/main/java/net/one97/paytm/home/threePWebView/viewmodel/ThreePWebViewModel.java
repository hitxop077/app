package net.one97.paytm.home.threePWebView.viewmodel;

import Id.CodeInfo;
import Id.DealData;
import Id.DealResponse;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import java.util.HashMap;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.JQAVH;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.utils.GAUtil;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\"0&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010$R\u001f\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040&8\u0006¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010$R\u001d\u00106\u001a\b\u0012\u0004\u0012\u0002010&8\u0006¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b5\u0010*R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010$R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u0002010&8\u0006¢\u0006\f\n\u0004\b9\u0010(\u001a\u0004\b:\u0010*¨\u0006<"}, d2 = {"Lnet/one97/paytm/home/threePWebView/viewmodel/ThreePWebViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "id", SDKConstants.KEY_SSO_TOKEN, "flowName", "", "n40GqHTQ", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "action", "LId/RFQ3AA8;", "dealResponse", "hk3cm", "(Ljava/lang/String;LId/RFQ3AA8;Ljava/lang/String;)V", "response", "pYrsb", "(LId/RFQ3AA8;)V", "p5ixf7A", "njNibPNp", "Ljava/lang/String;", RkpDetection.RKP_TAG, "Lnet/one97/paytm/home/threePWebView/repository/MY3jR;", "vo5p9AUA", "Lnet/one97/paytm/home/threePWebView/repository/MY3jR;", "repository", "gmzPK", "DEAL_IN_APP_REDEMPTION", "zYD7SXW6", "PAYTM_POINT", "xINpNt2d", "ONLINE_DEALS", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/home/threePWebView/viewmodel/AAnYcst;", "fdmP9GD", "Landroidx/lifecycle/AfGFIA;", "_uiState", "Landroidx/lifecycle/ZKBAd;", "vskcqLTQ", "Landroidx/lifecycle/ZKBAd;", "getUiState", "()Landroidx/lifecycle/ZKBAd;", "uiState", "pz7TsV", "_voucherCode", "dNE3s", "i8UtiT", "voucherCode", "", "i2VlO", "_bottomSheetHeight", "zigsCJW", "vY04b", "bottomSheetHeight", "ca3iT", "_webViewBottomMargin", "bBHqyf", "vZ7b2", "webViewBottomMargin", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThreePWebViewModel extends Q5YIo {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final ZKBAd webViewBottomMargin;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final AfGFIA _webViewBottomMargin;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final ZKBAd voucherCode;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final AfGFIA _uiState;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final AfGFIA _bottomSheetHeight;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final AfGFIA _voucherCode;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final ZKBAd uiState;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final ZKBAd bottomSheetHeight;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = "ThreePWebViewModel";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final net.one97.paytm.home.threePWebView.repository.MY3jR repository = new net.one97.paytm.home.threePWebView.repository.MY3jR();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String DEAL_IN_APP_REDEMPTION = "/deal_in_app_redemption";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String PAYTM_POINT = "paytm_points";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String ONLINE_DEALS = "online_deals";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $success;
        int label;
        final /* synthetic */ ThreePWebViewModel this$0;

        /* JADX INFO: renamed from: net.one97.paytm.home.threePWebView.viewmodel.ThreePWebViewModel$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1634MY3jR implements JQAVH {
            public final /* synthetic */ ThreePWebViewModel njNibPNp;

            public C1634MY3jR(ThreePWebViewModel threePWebViewModel) {
                this.njNibPNp = threePWebViewModel;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(DealResponse dealResponse, Continuation continuation) {
                if (dealResponse != null) {
                    ThreePWebViewModel threePWebViewModel = this.njNibPNp;
                    threePWebViewModel.pYrsb(dealResponse);
                    threePWebViewModel.p5ixf7A(dealResponse);
                    threePWebViewModel._uiState.setValue(new AAnYcst.RFQ3AA8(dealResponse));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, ThreePWebViewModel threePWebViewModel, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$success = z10;
            this.this$0 = threePWebViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$success, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$success) {
                    this.this$0._uiState.setValue(new AAnYcst.MY3jR("Failed to fetch deal details"));
                    return Unit.INSTANCE;
                }
                CWlPQz9u cWlPQz9uOsx7Pl0E = this.this$0.repository.osx7Pl0E();
                C1634MY3jR c1634MY3jR = new C1634MY3jR(this.this$0);
                this.label = 1;
                if (cWlPQz9uOsx7Pl0E.collect(c1634MY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ThreePWebViewModel() {
        AfGFIA afGFIA = new AfGFIA();
        this._uiState = afGFIA;
        this.uiState = afGFIA;
        AfGFIA afGFIA2 = new AfGFIA();
        this._voucherCode = afGFIA2;
        this.voucherCode = afGFIA2;
        AfGFIA afGFIA3 = new AfGFIA();
        this._bottomSheetHeight = afGFIA3;
        this.bottomSheetHeight = afGFIA3;
        AfGFIA afGFIA4 = new AfGFIA();
        this._webViewBottomMargin = afGFIA4;
        this.webViewBottomMargin = afGFIA4;
    }

    public static final Unit ueK9oLv(ThreePWebViewModel threePWebViewModel, boolean z10) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(threePWebViewModel), null, null, new MY3jR(z10, threePWebViewModel, null), 3, null);
        return Unit.INSTANCE;
    }

    public final ZKBAd getUiState() {
        return this.uiState;
    }

    public final void hk3cm(String action, DealResponse dealResponse, String flowName) {
        String productId;
        String productName;
        String categoryName;
        DealData res;
        String name;
        DealData res2;
        DealData res3;
        DealData res4;
        Intrinsics.checkNotNullParameter(action, "action");
        Context context = SFArtifact.getInstance().getContext();
        if (context == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("screenName", this.DEAL_IN_APP_REDEMPTION);
        map.put("event_category", this.PAYTM_POINT);
        map.put("event_action", action);
        map.put("vertical_name", this.ONLINE_DEALS);
        String strGOqrBax = LNd998w.gOqrBax(context);
        String str = "";
        if (strGOqrBax == null) {
            strGOqrBax = "";
        }
        map.put("event_label", strGOqrBax);
        if (dealResponse == null || (res4 = dealResponse.getRes()) == null || (productId = res4.getProductId()) == null) {
            productId = "";
        }
        map.put("event_label3", productId);
        if (dealResponse == null || (res3 = dealResponse.getRes()) == null || (productName = res3.getProductName()) == null) {
            productName = "";
        }
        map.put("event_label4", productName);
        if (dealResponse == null || (res2 = dealResponse.getRes()) == null || (categoryName = res2.getCategoryName()) == null) {
            categoryName = "";
        }
        map.put("event_label5", categoryName);
        if (flowName == null) {
            flowName = "";
        }
        map.put("event_label6", flowName);
        if (dealResponse != null && (res = dealResponse.getRes()) != null && (name = res.getName()) != null) {
            str = name;
        }
        map.put("event_value", str);
        map.toString();
        net.one97.paytm.gtm.LNd998w.xtDvlagA("custom_event", map, context, 5, false);
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final ZKBAd getVoucherCode() {
        return this.voucherCode;
    }

    public final void n40GqHTQ(String id2, String ssoToken, String flowName) {
        this._uiState.setValue(AAnYcst.C1633AAnYcst.eszJ2B0a);
        this.repository.ivfTYNl(id2, ssoToken, flowName, new Function1() { // from class: net.one97.paytm.home.threePWebView.viewmodel.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThreePWebViewModel.ueK9oLv(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void p5ixf7A(DealResponse response) {
        CodeInfo codeInfo;
        String code;
        DealData res = response.getRes();
        boolean z10 = false;
        if (res != null && (codeInfo = res.getCodeInfo()) != null && (code = codeInfo.getCode()) != null && code.length() > 0) {
            z10 = true;
        }
        net.one97.paytm.home.threePWebView.AAnYcst aAnYcst = net.one97.paytm.home.threePWebView.AAnYcst.eszJ2B0a;
        int iEszJ2B0a = aAnYcst.eszJ2B0a(z10);
        this._bottomSheetHeight.setValue(Integer.valueOf(iEszJ2B0a));
        this._webViewBottomMargin.setValue(Integer.valueOf(aAnYcst.aXYSYCVY(iEszJ2B0a)));
    }

    public final void pYrsb(DealResponse response) {
        CodeInfo codeInfo;
        AfGFIA afGFIA = this._voucherCode;
        DealData res = response.getRes();
        afGFIA.setValue((res == null || (codeInfo = res.getCodeInfo()) == null) ? null : codeInfo.getCode());
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final ZKBAd getBottomSheetHeight() {
        return this.bottomSheetHeight;
    }

    /* JADX INFO: renamed from: vZ7b2, reason: from getter */
    public final ZKBAd getWebViewBottomMargin() {
        return this.webViewBottomMargin;
    }
}
