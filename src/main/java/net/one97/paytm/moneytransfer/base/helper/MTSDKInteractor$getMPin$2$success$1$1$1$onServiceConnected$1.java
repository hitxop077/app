package net.one97.paytm.moneytransfer.base.helper;

import Oj.UpiPluginServiceActionResponse;
import Vn.GlDZha1l;
import Vn.PYiNAdIe;
import Vn.ZbNvtLI;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¨\u0006\b"}, d2 = {"net/one97/paytm/moneytransfer/base/helper/MTSDKInteractor$getMPin$2$success$1$1$1$onServiceConnected$1", "Landroid/os/ResultReceiver;", "onReceiveResult", "", SDKConstants.GA_KEY_RESULT_CODE, "", "resultData", "Landroid/os/Bundle;", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MTSDKInteractor$getMPin$2$success$1$1$1$onServiceConnected$1 extends ResultReceiver {
    public final /* synthetic */ String dNE3s;
    public final /* synthetic */ CJRCommonNetworkCall.VerticalId fdmP9GD;
    public final /* synthetic */ Activity gmzPK;
    public final /* synthetic */ net.one97.paytm.pluginupi.common.utils.NUIvmoc njNibPNp;
    public final /* synthetic */ String pz7TsV;
    public final /* synthetic */ Ref.BooleanRef vo5p9AUA;
    public final /* synthetic */ Ref.BooleanRef vskcqLTQ;
    public final /* synthetic */ Ref.ObjectRef xINpNt2d;
    public final /* synthetic */ Function7 zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MTSDKInteractor.MY3jR.values().length];
            try {
                iArr[MTSDKInteractor.MY3jR.ATTEMPT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MTSDKInteractor.MY3jR.FAILURE_AFTER_RETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MTSDKInteractor.MY3jR.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MTSDKInteractor$getMPin$2$success$1$1$1$onServiceConnected$1(net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc, Ref.BooleanRef booleanRef, Activity activity, Function7 function7, Ref.ObjectRef objectRef, CJRCommonNetworkCall.VerticalId verticalId, Ref.BooleanRef booleanRef2, String str, String str2, Handler handler) {
        super(handler);
        this.njNibPNp = nUIvmoc;
        this.vo5p9AUA = booleanRef;
        this.gmzPK = activity;
        this.zYD7SXW6 = function7;
        this.xINpNt2d = objectRef;
        this.fdmP9GD = verticalId;
        this.vskcqLTQ = booleanRef2;
        this.pz7TsV = str;
        this.dNE3s = str2;
    }

    public static final Unit oZ7qYn(UpiPluginServiceActionResponse upiPluginServiceActionResponse, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (upiPluginServiceActionResponse != null) {
            net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.q1ORKN(EventType.BIO_AUTH_DEREGISTER, new net.one97.paytm.pluginupi.eventflux.MY3jR());
        }
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(String message, String flow, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(flow, "flow");
        MTSDKInteractor.eszJ2B0a.kOOHmYh(message, flow, str);
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g() {
        MTSDKInteractor.eszJ2B0a.m7KrVcu().egsKh();
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i() {
        MTSDKInteractor.eszJ2B0a.fk0tr();
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(Activity activity, CJRCommonNetworkCall.VerticalId verticalId, String str, String str2) {
        String str3 = verticalId.value;
        String strX4oUodZ = ZbNvtLI.eszJ2B0a.x4oUodZ();
        String strYiLiUsMh = GlDZha1l.eszJ2B0a.yiLiUsMh();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        Je.MY3jR.eLbhX59K(activity, str3, strX4oUodZ, strYiLiUsMh, CollectionsKt.arrayListOf("trust_recovery_attempt", str, str2), "");
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(Ref.ObjectRef objectRef) {
        UpiPluginAuthHelper.MY3jR mY3jR = (UpiPluginAuthHelper.MY3jR) objectRef.element;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(String message, String type, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(type, "type");
        MTSDKInteractor.eszJ2B0a.kOOHmYh(message, type, str);
        return Unit.INSTANCE;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int resultCode, Bundle resultData) {
        String str;
        String str2;
        String str3;
        String str4;
        ArrayList arrayListArrayListOf;
        String alertMessage;
        String str5;
        String alertMessage2;
        String str6;
        String alertMessage3;
        String str7;
        String alertMessage4;
        String str8;
        net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc;
        net.one97.paytm.pluginupi.common.utils.JQAVH.LNd998w lNd998wMyMyVU;
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        super.onReceiveResult(resultCode, resultData);
        MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
        mTSDKInteractor.sVizei();
        Objects.toString(resultData);
        final String string = resultData.getString("errorCode");
        final String string2 = resultData.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        String strAXYSYCVY = UpiGTMLoader.pv6OM().aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "bioAuthErrorCodeToMpin(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) strAXYSYCVY, new String[]{"||"}, false, 0, 6, (Object) null);
        String strZDWsfFRp = UpiGTMLoader.pv6OM().zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "bioAuthErrorMsgToMpin(...)");
        List listSplit$default2 = StringsKt.split$default((CharSequence) strZDWsfFRp, new String[]{"||"}, false, 0, 6, (Object) null);
        boolean z10 = false;
        if (!StringsKt.equals$default(string2, SDKConstants.MPIN_BACK_PRESS_MESSAGE, false, 2, null) && (((string2 != null && !StringsKt.isBlank(string2)) || (string != null && !StringsKt.isBlank(string))) && !CollectionsKt.contains(listSplit$default, string) && !CollectionsKt.contains(listSplit$default2, string2) && (((nUIvmoc = this.njNibPNp) == net.one97.paytm.pluginupi.common.utils.NUIvmoc.Pay || nUIvmoc == net.one97.paytm.pluginupi.common.utils.NUIvmoc.Collect) && this.vo5p9AUA.element))) {
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(mTSDKInteractor.sVizei(), "**** getMPin() onReceiveResult : Err msg = " + string2 + " Err Code = " + string + " | BioAuth failed , switching to MPin flow ***");
            net.one97.paytm.pluginupi.common.utils.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a;
            if (mY3jR.rJCQt16(this.gmzPK)) {
                new Ik.XbU7b().qLLw0g(this.gmzPK, true, true, null, null, "deregister_call_from_threshold_gtm", mTSDKInteractor.fIz14cTt(), Oj.MY3jR.SYSTEM_CL_ERROR, new Function2() { // from class: net.one97.paytm.moneytransfer.base.helper.SiyNFU
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MTSDKInteractor$getMPin$2$success$1$1$1$onServiceConnected$1.oZ7qYn((UpiPluginServiceActionResponse) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                    }
                });
            } else {
                mY3jR.oZ7qYn(this.gmzPK);
            }
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().f4bPf(this.gmzPK, "bio_auth", mTSDKInteractor.fIz14cTt(), "bio_auth_error_mpin", "bioErrorCode -> " + string, "TPAP_UPI", "bioErrorMsg -> " + string2);
            this.vo5p9AUA.element = false;
            net.one97.paytm.pluginupi.common.utils.JQAVH jqavh = net.one97.paytm.pluginupi.common.utils.JQAVH.eszJ2B0a;
            if (jqavh.myMyVU() == null || (lNd998wMyMyVU = jqavh.myMyVU()) == null || !lNd998wMyMyVU.eszJ2B0a()) {
                UpiPluginAuthHelper.MY3jR mY3jR2 = (UpiPluginAuthHelper.MY3jR) this.xINpNt2d.element;
                if (mY3jR2 != null) {
                    mY3jR2.eszJ2B0a();
                }
                z10 = true;
            } else {
                net.one97.paytm.pluginupi.common.utils.JQAVH.LNd998w lNd998wMyMyVU2 = jqavh.myMyVU();
                if (lNd998wMyMyVU2 != null) {
                    lNd998wMyMyVU2.jAM6dcNA(false);
                }
                MTSDKInteractor.jNLC3lHE(mTSDKInteractor, false, null, null, false, mTSDKInteractor.ceTXybVl("ACCESSIBILITY_APP", "ACCESSIBILITY_APP", "ACCESSIBILITY_APP"), true, null, this.zYD7SXW6, 70, null);
            }
            Je.MY3jR.eLbhX59K(this.gmzPK, this.fdmP9GD.value, ZbNvtLI.eszJ2B0a.x4oUodZ(), GlDZha1l.eszJ2B0a.yiLiUsMh(), CollectionsKt.arrayListOf(PYiNAdIe.eszJ2B0a.d2QUN(), string, string2, "bioAuthMpinInvocation", String.valueOf(z10)), "");
            return;
        }
        if (resultCode == 3) {
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(mTSDKInteractor.sVizei(), "**** getMPin() onReceiveResult : ResultCode = 3 , ForgetMpinCase ***");
            MTSDKInteractor.jNLC3lHE(mTSDKInteractor, false, null, null, true, null, false, null, this.zYD7SXW6, 118, null);
            return;
        }
        Triple tripleRjljd6i = AAnYcst.eszJ2B0a.rjljd6i(resultData, new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.LV4CzgpJ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MTSDKInteractor$getMPin$2$success$1$1$1$onServiceConnected$1.rjljd6i();
            }
        }, new Function3() { // from class: net.one97.paytm.moneytransfer.base.helper.GAJbYy
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MTSDKInteractor$getMPin$2$success$1$1$1$onServiceConnected$1.zPJpxWz((String) obj, (String) obj2, (String) obj3);
            }
        });
        boolean zBooleanValue = ((Boolean) tripleRjljd6i.getFirst()).booleanValue();
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) tripleRjljd6i.getThird();
        if (!zBooleanValue && n1vNRFSd != null) {
            boolean zGW1Jxr = UpiGTMLoader.pv6OM().gW1Jxr();
            boolean z11 = this.vskcqLTQ.element;
            String strSgXstV = UpiGTMLoader.pv6OM().sgXstV();
            Intrinsics.checkNotNullExpressionValue(strSgXstV, "getClMpinTrustRecoveryErrorCodes(...)");
            int i10 = MY3jR.eszJ2B0a[mTSDKInteractor.htsFy(zGW1Jxr, z11, string, strSgXstV).ordinal()];
            if (i10 == 1) {
                this.vskcqLTQ.element = true;
                Function0 function0 = new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.PxxW8Q1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MTSDKInteractor$getMPin$2$success$1$1$1$onServiceConnected$1.qLLw0g();
                    }
                };
                Function3 function3 = new Function3() { // from class: net.one97.paytm.moneytransfer.base.helper.KPH7ZX6
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MTSDKInteractor$getMPin$2$success$1$1$1$onServiceConnected$1.q1ORKN((String) obj, (String) obj2, (String) obj3);
                    }
                };
                final Activity activity = this.gmzPK;
                final CJRCommonNetworkCall.VerticalId verticalId = this.fdmP9GD;
                Function0 function1 = new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.S9Hj6Bxi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MTSDKInteractor$getMPin$2$success$1$1$1$onServiceConnected$1.uTIfLNK0(activity, verticalId, string, string2);
                    }
                };
                final Ref.ObjectRef objectRef = this.xINpNt2d;
                mTSDKInteractor.oqgjooY(function0, function3, function1, new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.KeEzd6Yp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MTSDKInteractor$getMPin$2$success$1$1$1$onServiceConnected$1.uYRSwDm(objectRef);
                    }
                });
                return;
            }
            if (i10 == 2) {
                mTSDKInteractor.kOOHmYh(string2 + "," + string, "mpin_trust_recovery_failure", null);
            } else if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (zBooleanValue && this.vskcqLTQ.element) {
            mTSDKInteractor.kOOHmYh("Trust recovery succeeded", "mpin_trust_recovery_success", null);
        }
        Map map = (Map) tripleRjljd6i.getSecond();
        if (map != null) {
            Object obj = map.get(Ae.AAnYcst.EnumC0002AAnYcst.INITIAL.getType());
            if (obj == null) {
                obj = null;
            }
            str = (String) obj;
        } else {
            str = null;
        }
        if (this.vo5p9AUA.element && (str8 = this.pz7TsV) != null && !StringsKt.isBlank(str8) && str != null && str.length() != 0) {
            net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a.eszJ2B0a(this.gmzPK, this.pz7TsV);
        }
        Map map2 = (Map) tripleRjljd6i.getSecond();
        if (map2 != null) {
            Object obj2 = map2.get(Ae.AAnYcst.EnumC0002AAnYcst.MPIN.getType());
            if (obj2 == null) {
                obj2 = null;
            }
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        Map map3 = (Map) tripleRjljd6i.getSecond();
        if (map3 != null) {
            Object obj3 = map3.get(Ae.AAnYcst.EnumC0002AAnYcst.DS.getType());
            if (obj3 == null) {
                obj3 = null;
            }
            str3 = (String) obj3;
        } else {
            str3 = null;
        }
        if (str3 != null && str3.length() != 0) {
            net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a.yxejkub(this.gmzPK);
            str3 = str3 + "," + this.dNE3s;
        }
        boolean z12 = this.vskcqLTQ.element;
        if (z12 && zBooleanValue) {
            arrayListArrayListOf = CollectionsKt.arrayListOf("trust_recovery_success", PYiNAdIe.eszJ2B0a.dtrT3nRz());
        } else {
            String str9 = "";
            if (z12 && !zBooleanValue) {
                if (n1vNRFSd == null || (str7 = n1vNRFSd.getmErrorCode()) == null) {
                    str7 = "";
                }
                if (n1vNRFSd != null && (alertMessage4 = n1vNRFSd.getAlertMessage()) != null) {
                    str9 = alertMessage4;
                }
                arrayListArrayListOf = CollectionsKt.arrayListOf("trust_recovery_failure", str7, str9);
            } else if (str3 != null && str3.length() != 0) {
                String strWrHAsM = PYiNAdIe.eszJ2B0a.wrHAsM();
                if (n1vNRFSd == null || (str6 = n1vNRFSd.getmErrorCode()) == null) {
                    str6 = "";
                }
                if (n1vNRFSd != null && (alertMessage3 = n1vNRFSd.getAlertMessage()) != null) {
                    str9 = alertMessage3;
                }
                arrayListArrayListOf = CollectionsKt.arrayListOf(strWrHAsM, str6, str9);
            } else if (str2 == null || StringsKt.isBlank(str2)) {
                String strD2QUN = PYiNAdIe.eszJ2B0a.d2QUN();
                if (n1vNRFSd == null || (str4 = n1vNRFSd.getmErrorCode()) == null) {
                    str4 = "";
                }
                if (n1vNRFSd != null && (alertMessage = n1vNRFSd.getAlertMessage()) != null) {
                    str9 = alertMessage;
                }
                arrayListArrayListOf = CollectionsKt.arrayListOf(strD2QUN, str4, str9);
            } else {
                String strDtrT3nRz = PYiNAdIe.eszJ2B0a.dtrT3nRz();
                if (n1vNRFSd == null || (str5 = n1vNRFSd.getmErrorCode()) == null) {
                    str5 = "";
                }
                if (n1vNRFSd != null && (alertMessage2 = n1vNRFSd.getAlertMessage()) != null) {
                    str9 = alertMessage2;
                }
                arrayListArrayListOf = CollectionsKt.arrayListOf(strDtrT3nRz, str5, str9);
            }
        }
        Je.MY3jR.eLbhX59K(this.gmzPK, this.fdmP9GD.value, ZbNvtLI.eszJ2B0a.x4oUodZ(), GlDZha1l.eszJ2B0a.yiLiUsMh(), arrayListArrayListOf, "");
        String strSVizei = mTSDKInteractor.sVizei();
        String errorBodyForLogging = n1vNRFSd != null ? n1vNRFSd.getErrorBodyForLogging() : null;
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(strSVizei, "**** getMPin() onReceiveResult ***\n\n isSuccess : " + zBooleanValue + " |\n mpinBlock : " + str2 + " |\n initialBlock : " + str + " |\n errorData : " + errorBodyForLogging + " |\n useBioAuth : " + this.vo5p9AUA.element + " ");
        String str10 = this.dNE3s;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(",");
        sb2.append(str10);
        MTSDKInteractor.jNLC3lHE(mTSDKInteractor, zBooleanValue, str2, sb2.toString(), false, n1vNRFSd, false, str3, this.zYD7SXW6, 40, null);
    }
}
