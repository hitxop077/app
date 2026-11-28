package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.design.element.PaytmVoiceSearchConfiguration;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixPermissionCallback;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.storefront.constant.SearchCostants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class F2eIDhA8 extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);
    public static final String vo5p9AUA = F2eIDhA8.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements net.one97.paytm.design.element.RVm1H {
        public final /* synthetic */ FragmentActivity fdmP9GD;
        public final /* synthetic */ H5Event gmzPK;
        public final /* synthetic */ Ref.BooleanRef njNibPNp;
        public final /* synthetic */ JSONObject vo5p9AUA;
        public final /* synthetic */ net.one97.paytm.design.element.IY86dI vskcqLTQ;
        public final /* synthetic */ F2eIDhA8 xINpNt2d;
        public final /* synthetic */ Fi.RFQ3AA8 zYD7SXW6;

        public AAnYcst(Ref.BooleanRef booleanRef, JSONObject jSONObject, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, F2eIDhA8 f2eIDhA8, FragmentActivity fragmentActivity, net.one97.paytm.design.element.IY86dI iY86dI) {
            this.njNibPNp = booleanRef;
            this.vo5p9AUA = jSONObject;
            this.gmzPK = h5Event;
            this.zYD7SXW6 = rfq3aa8;
            this.xINpNt2d = f2eIDhA8;
            this.fdmP9GD = fragmentActivity;
            this.vskcqLTQ = iY86dI;
        }

        @Override // net.one97.paytm.design.element.RVm1H
        public void fgJ48(Function1 onPermissionResult) throws JSONException {
            Intrinsics.checkNotNullParameter(onPermissionResult, "onPermissionResult");
            PhoenixPermissionProvider phoenixPermissionProvider = (PhoenixPermissionProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixPermissionProvider.class.getName());
            if (phoenixPermissionProvider != null) {
                this.xINpNt2d.rtsRj(phoenixPermissionProvider, this.fdmP9GD, this.gmzPK, onPermissionResult);
                return;
            }
            onPermissionResult.invoke(Boolean.FALSE);
            Ref.BooleanRef booleanRef = this.njNibPNp;
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            this.xINpNt2d.sendErrorWithAdditionalMessage(this.gmzPK, Fi.AAnYcst.FORBIDDEN, "Audio permission not granted.");
        }

        @Override // net.one97.paytm.design.element.RVm1H
        public void kOOHmYh(String text) throws JSONException {
            Intrinsics.checkNotNullParameter(text, "text");
            Ref.BooleanRef booleanRef = this.njNibPNp;
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            this.vskcqLTQ.dUI84(this.fdmP9GD);
            this.vo5p9AUA.put(SearchCostants.SEARCH_URL_SUFFIX, text);
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            String strEszJ2B0a = F2eIDhA8.njNibPNp.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "<get-TAG>(...)");
            ycaGN.eszJ2B0a(strEszJ2B0a, "Bridge: " + this.gmzPK.getBridgeName() + "  " + this.vo5p9AUA);
            this.zYD7SXW6.zDWsfFRp(this.gmzPK, this.vo5p9AUA);
        }

        @Override // net.one97.paytm.design.element.RVm1H
        public void sjlceay() throws JSONException {
            Ref.BooleanRef booleanRef = this.njNibPNp;
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            this.vo5p9AUA.put(AddMoneyConstants.THIRD_PARTY_ERROR, "dismiss");
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            String strEszJ2B0a = F2eIDhA8.njNibPNp.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "<get-TAG>(...)");
            ycaGN.eszJ2B0a(strEszJ2B0a, "Bridge: " + this.gmzPK.getBridgeName() + " error event " + this.vo5p9AUA + " ");
            this.zYD7SXW6.zDWsfFRp(this.gmzPK, this.vo5p9AUA);
        }

        @Override // net.one97.paytm.design.element.RVm1H
        public void wF4dOnYr() throws JSONException {
            Ref.BooleanRef booleanRef = this.njNibPNp;
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            this.vo5p9AUA.put("openKeyboard", true);
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            String strEszJ2B0a = F2eIDhA8.njNibPNp.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "<get-TAG>(...)");
            ycaGN.eszJ2B0a(strEszJ2B0a, "Bridge: " + this.gmzPK.getBridgeName() + " sent openKeyboard event " + this.vo5p9AUA + " ");
            this.zYD7SXW6.zDWsfFRp(this.gmzPK, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return F2eIDhA8.vo5p9AUA;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements PhoenixPermissionCallback {
        public final /* synthetic */ String[] aXYSYCVY;
        public final /* synthetic */ Function1 eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;
        public final /* synthetic */ H5Event ivfTYNl;
        public final /* synthetic */ F2eIDhA8 zDWsfFRp;

        public RFQ3AA8(Activity activity, String[] strArr, Function1 function1, F2eIDhA8 f2eIDhA8, H5Event h5Event) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = strArr;
            this.eLbhX59K = function1;
            this.zDWsfFRp = f2eIDhA8;
            this.ivfTYNl = h5Event;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixPermissionCallback
        public void onPermissionResultReceived(String[] permissionsAsked) throws JSONException {
            Intrinsics.checkNotNullParameter(permissionsAsked, "permissionsAsked");
            if (Si.W7Cnq5.dUI84(this.eszJ2B0a, new Si.Bv3FS(this.aXYSYCVY, null, 2, null)) == 1) {
                this.eLbhX59K.invoke(Boolean.TRUE);
            } else {
                this.eLbhX59K.invoke(Boolean.FALSE);
                this.zDWsfFRp.sendCustomErrorMessage(this.ivfTYNl, Fi.AAnYcst.FORBIDDEN, "Audio permission not granted.");
            }
        }
    }

    public F2eIDhA8() {
        super("paytmVoiceSearch");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Pi.MY3jR archServiceProviderImpl;
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        if (!isValidParam(event) || (archServiceProviderImpl = getArchServiceProviderImpl()) == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
            return false;
        }
        rJCQt16(event, containerActivity, bridgeContext);
        return true;
    }

    public final String jAM6dcNA(JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString(str);
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public final void oyaOvpOs(FragmentActivity fragmentActivity, net.one97.paytm.design.element.IY86dI iY86dI, net.one97.paytm.design.element.RVm1H rVm1H) {
        iY86dI.zDWsfFRp(rVm1H);
        iY86dI.ivfTYNl(fragmentActivity);
    }

    public final void rJCQt16(H5Event h5Event, FragmentActivity fragmentActivity, Fi.RFQ3AA8 rfq3aa8) {
        String strOptString;
        String strOptString2;
        JSONObject params = h5Event.getParams();
        JSONObject jSONObject = new JSONObject();
        String str = "";
        if (params == null || (strOptString = params.optString("screenName")) == null) {
            strOptString = "";
        }
        if (params != null && (strOptString2 = params.optString("verticalName")) != null) {
            str = strOptString2;
        }
        String str2 = strOptString;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        PaytmVoiceSearchConfiguration paytmVoiceSearchConfiguration = new PaytmVoiceSearchConfiguration(fragmentActivity);
        if (params != null) {
            String strJAM6dcNA = jAM6dcNA(params, "suggestionLocalizedText");
            if (strJAM6dcNA != null) {
                paytmVoiceSearchConfiguration.q1ORKN(strJAM6dcNA);
            }
            String strJAM6dcNA2 = jAM6dcNA(params, "useKeyboardLocalizedText");
            if (strJAM6dcNA2 != null) {
                paytmVoiceSearchConfiguration.mTWLV(strJAM6dcNA2);
            }
            String strJAM6dcNA3 = jAM6dcNA(params, "useKeyboardInsteadLocalizedText");
            if (strJAM6dcNA3 != null) {
                paytmVoiceSearchConfiguration.yxejkub(strJAM6dcNA3);
            }
            String strJAM6dcNA4 = jAM6dcNA(params, "listeningLocalizedText");
            if (strJAM6dcNA4 != null) {
                paytmVoiceSearchConfiguration.zPJpxWz(strJAM6dcNA4);
            }
            String strJAM6dcNA5 = jAM6dcNA(params, "errorLocalizedText");
            if (strJAM6dcNA5 != null) {
                paytmVoiceSearchConfiguration.rjljd6i(strJAM6dcNA5);
            }
            String strJAM6dcNA6 = jAM6dcNA(params, "tryAgainLocalizedText");
            if (strJAM6dcNA6 != null) {
                paytmVoiceSearchConfiguration.uTIfLNK0(strJAM6dcNA6);
            }
            String strJAM6dcNA7 = jAM6dcNA(params, "trySayingLocalizedText");
            if (strJAM6dcNA7 != null) {
                paytmVoiceSearchConfiguration.uYRSwDm(strJAM6dcNA7);
            }
            int iOptInt = params.optInt("speechInputCompleteSilenceLength");
            if (iOptInt != 0) {
                paytmVoiceSearchConfiguration.qLLw0g(iOptInt);
            }
        }
        net.one97.paytm.design.element.IY86dI iY86dI = new net.one97.paytm.design.element.IY86dI(paytmVoiceSearchConfiguration, str2, str);
        oyaOvpOs(fragmentActivity, iY86dI, new AAnYcst(booleanRef, jSONObject, h5Event, rfq3aa8, this, fragmentActivity, iY86dI));
    }

    public final void rtsRj(PhoenixPermissionProvider phoenixPermissionProvider, Activity activity, H5Event h5Event, Function1 function1) {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        String[] strArr = {"android.permission.RECORD_AUDIO"};
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(activity, strArr, function1, this, h5Event);
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        phoenixPermissionProvider.requestPermission(activity, strArr, true, phoenixCommonUtils.gOqrBax(h5Event, (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null) ? null : mY3jRDUI84.q1ORKN()), "Bridge Analytics", rfq3aa8);
    }
}
