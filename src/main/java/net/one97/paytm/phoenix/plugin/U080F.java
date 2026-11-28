package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.utils.CorrelationIdUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class U080F extends net.one97.paytm.phoenix.core.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements qe.HicDZW.AAnYcst {
        public final /* synthetic */ U080F aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;

        public AAnYcst(Activity activity, U080F u080f, H5Event h5Event) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = u080f;
            this.eLbhX59K = h5Event;
        }

        @Override // qe.HicDZW.AAnYcst
        public void eszJ2B0a(boolean z10) {
            if (!z10) {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this.aXYSYCVY, this.eLbhX59K, DirectFormItemType.CANCEL, false, 4, null);
                return;
            }
            p563se.GU39Hcg.eszJ2B0a.aXYSYCVY();
            Intent intent = new Intent(p497q7.SFMiYa.ACTION_SET_LANGUAGE);
            intent.putExtra(p497q7.SFMiYa.EXTRA_SET_LANGUAGE, true);
            aedbszp.MY3jR.aXYSYCVY(this.eszJ2B0a).zDWsfFRp(intent);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this.aXYSYCVY, this.eLbhX59K, "success", false, 4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements net.one97.paytm.upi.onboarding.helper.MY3jR.C2048MY3jR.InterfaceC2049MY3jR {
        public final /* synthetic */ Fi.RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ H5Event eszJ2B0a;

        public MY3jR(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = h5Event;
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // net.one97.paytm.upi.onboarding.helper.MY3jR.C2048MY3jR.InterfaceC2049MY3jR
        public void eszJ2B0a(JSONObject data) throws JSONException {
            Intrinsics.checkNotNullParameter(data, "data");
            PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(this.eszJ2B0a, data, this.aXYSYCVY);
        }

        @Override // net.one97.paytm.upi.onboarding.helper.MY3jR.C2048MY3jR.InterfaceC2049MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) throws JSONException {
            Intrinsics.checkNotNullParameter(error, "error");
            PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
            H5Event h5Event = this.eszJ2B0a;
            Object obj = error.getmErrorCode();
            if (obj == null) {
                obj = Fi.AAnYcst.UNKNOWN_ERROR;
            }
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(companion, h5Event, obj, "", this.aXYSYCVY, null, null, 48, null);
        }
    }

    public U080F() {
        super("paytmUpdateAppData", "paytmGetUserData", "mtGetLighterCacheData");
    }

    /* JADX WARN: Code duplicated, block: B:72:0x016c  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Activity activity;
        String bridgeName;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidEvent(event, bridgeContext) && (activity = event.getActivity()) != null && (bridgeName = event.getBridgeName()) != null) {
            int iHashCode = bridgeName.hashCode();
            if (iHashCode != -1490725974) {
                if (iHashCode != -1206413119) {
                    if (iHashCode == 1759134616 && bridgeName.equals("mtGetLighterCacheData")) {
                        JSONObject params = event.getParams();
                        string = params != null ? params.getString("umn") : null;
                        if (string != null) {
                            net.one97.paytm.upi.onboarding.helper.MY3jR.eszJ2B0a.eLbhX59K(new MY3jR(event, bridgeContext), string);
                        } else {
                            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, event, "101", "", bridgeContext, null, null, 48, null);
                        }
                    }
                } else if (bridgeName.equals("paytmUpdateAppData")) {
                    JSONObject params2 = event.getParams();
                    string = params2 != null ? params2.getString("languageId") : null;
                    if (string == null || string.length() == 0) {
                        sendError(event, Fi.AAnYcst.INVALID_PARAM, "Language id not passed!");
                        return false;
                    }
                    try {
                        p503qe.HicDZW hicDZW = new p503qe.HicDZW(new AAnYcst(activity, this, event), activity, new p503qe.JQAVH() { // from class: net.one97.paytm.phoenix.plugin.SFMiYa
                            @Override // p503qe.JQAVH
                            public final void eszJ2B0a(boolean z10, boolean z11) {
                                U080F.mTWLV(z10, z11);
                            }
                        });
                        hicDZW.jdF33N(((FragmentActivity) activity).getSupportFragmentManager());
                        hicDZW.fk0tr(string);
                    } catch (Exception unused) {
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, AddMoneyConstants.THIRD_PARTY_ERROR, false, 4, null);
                        sendError(event, Fi.AAnYcst.INVALID_PARAM, "Language id is not valid");
                    }
                }
            } else if (bridgeName.equals("paytmGetUserData")) {
                JSONObject params3 = event.getParams();
                String string2 = params3 != null ? params3.getString("key") : null;
                if (Intrinsics.areEqual(string2, "xAppRid")) {
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, CorrelationIdUtils.getXAppRid(activity), false, 4, null);
                } else if (Intrinsics.areEqual(string2, "profileType")) {
                    new net.one97.paytm.landingpage.utils.Bv3FS().wtGiK9b(activity);
                    String strWtGiK9b = new net.one97.paytm.landingpage.utils.Bv3FS().wtGiK9b(activity);
                    if (strWtGiK9b == null) {
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, -1, false, 4, null);
                    } else {
                        int iHashCode2 = strWtGiK9b.hashCode();
                        if (iHashCode2 != 214856694) {
                            if (iHashCode2 != 277330376) {
                                if (iHashCode2 == 432053106 && strWtGiK9b.equals("RESELLER")) {
                                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, 1, false, 4, null);
                                } else {
                                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, -1, false, 4, null);
                                }
                            } else if (strWtGiK9b.equals("MERCHANT")) {
                                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, 2, false, 4, null);
                            } else {
                                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, -1, false, 4, null);
                            }
                        } else if (strWtGiK9b.equals("CONSUMER")) {
                            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, 0, false, 4, null);
                        } else {
                            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, -1, false, 4, null);
                        }
                    }
                } else {
                    net.one97.paytm.utils.CPitRVD.MY3jR mY3jR = net.one97.paytm.utils.CPitRVD.eszJ2B0a;
                    Context applicationContext = activity.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, string2 != null ? mY3jR.aXYSYCVY(applicationContext).bsO5Vo(string2, "", true) : null, false, 4, null);
                }
            }
        }
        return true;
    }

    public static final void mTWLV(boolean z10, boolean z11) {
    }
}
