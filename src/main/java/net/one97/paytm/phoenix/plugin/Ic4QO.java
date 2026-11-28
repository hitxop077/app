package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.AddressDialog.PhoenixSaveAddressActivity;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.provider.PhoenixSelectAddressProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Ic4QO extends net.one97.paytm.phoenix.core.AAnYcst implements Si.NUIvmoc {
    public final PhoenixCommonUtils.RFQ3AA8 fdmP9GD;
    public H5Event gmzPK;
    public final ArrayList njNibPNp;
    public int vo5p9AUA;
    public Fi.RFQ3AA8 xINpNt2d;
    public FragmentActivity zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PhoenixCommonUtils.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.phoenix.util.PhoenixCommonUtils.RFQ3AA8
        public void aXYSYCVY() {
            Ic4QO.this.vo5p9AUA = 0;
        }

        @Override // net.one97.paytm.phoenix.util.PhoenixCommonUtils.RFQ3AA8
        public void eLbhX59K(PhoenixSaveAddressActivity activity, Object obj) {
            Si.NUIvmoc nUIvmocAXYSYCVY;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (obj != null && Intrinsics.areEqual(obj, Boolean.FALSE)) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("AuthHandlerChange12:", p497q7.SFMiYa.TOGGLE_ON);
                H5Event h5EventN84TFkA9 = Ic4QO.this.n84TFkA9();
                if (h5EventN84TFkA9 == null || (nUIvmocAXYSYCVY = Si.VI3TfJlk.eszJ2B0a.aXYSYCVY()) == null) {
                    return;
                }
                nUIvmocAXYSYCVY.um2Aw(h5EventN84TFkA9);
                return;
            }
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            ycaGN.eszJ2B0a("AuthHandlerChange13:", "mEvent");
            ycaGN.eszJ2B0a("AuthHandlerChange14:", "bridgeCntx");
            H5Event h5EventN84TFkA10 = Ic4QO.this.n84TFkA9();
            if (h5EventN84TFkA10 != null) {
                Ic4QO ic4QO = Ic4QO.this;
                if (ic4QO.oyaOvpOs() != null) {
                    ycaGN.eszJ2B0a("AuthHandlerChange15:", "bridgeCntx");
                    Si.VI3TfJlk vI3TfJlk = Si.VI3TfJlk.eszJ2B0a;
                    vI3TfJlk.ivfTYNl(activity);
                    Si.NUIvmoc nUIvmocAXYSYCVY2 = vI3TfJlk.aXYSYCVY();
                    if (nUIvmocAXYSYCVY2 != null) {
                        nUIvmocAXYSYCVY2.lJEvO(h5EventN84TFkA10, activity, ic4QO.getArchServiceProviderImpl());
                    }
                }
            }
        }

        @Override // net.one97.paytm.phoenix.util.PhoenixCommonUtils.RFQ3AA8
        public void eszJ2B0a(String str, Si.NUIvmoc nUIvmoc) throws JSONException {
            Ic4QO ic4QO;
            FragmentActivity fragmentActivityJAM6dcNA;
            if (str != null) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("SendErrorAddress1", str);
            }
            JSONObject jSONObject = new JSONObject();
            if (StringsKt.equals(str, "ApiError", true)) {
                jSONObject.put("message", "Address Api Error");
                jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, 2);
                H5Event h5EventN84TFkA9 = Ic4QO.this.n84TFkA9();
                if (h5EventN84TFkA9 != null) {
                    Ic4QO.this.sendError(h5EventN84TFkA9, jSONObject);
                    return;
                }
                return;
            }
            if (StringsKt.equals(str, p497q7.SFMiYa.CST_MINIWIDGET_CANCELED, true)) {
                jSONObject.put("message", "User cancelled the request");
                jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, 3);
                H5Event h5EventN84TFkA10 = Ic4QO.this.n84TFkA9();
                if (h5EventN84TFkA10 != null) {
                    Ic4QO.this.sendError(h5EventN84TFkA10, jSONObject);
                    return;
                }
                return;
            }
            if (StringsKt.equals(str, "ConnectionError", true)) {
                jSONObject.put("message", "No Internet Connection");
                jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, 4);
                H5Event h5EventN84TFkA11 = Ic4QO.this.n84TFkA9();
                if (h5EventN84TFkA11 != null) {
                    Ic4QO.this.sendError(h5EventN84TFkA11, jSONObject);
                    return;
                }
                return;
            }
            if (StringsKt.equals(str, "AuthError", true)) {
                jSONObject.put("message", "Auth Error");
                jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, 5);
                H5Event h5EventN84TFkA12 = Ic4QO.this.n84TFkA9();
                if (h5EventN84TFkA12 != null) {
                    Ic4QO.this.sendError(h5EventN84TFkA12, jSONObject);
                    return;
                }
                return;
            }
            if (StringsKt.equals(str, "Forbidden", true)) {
                jSONObject.put("message", "No implementation found for 'PhoenixAuthProvider");
                jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, 7);
                H5Event h5EventN84TFkA13 = Ic4QO.this.n84TFkA9();
                if (h5EventN84TFkA13 != null) {
                    Ic4QO.this.sendError(h5EventN84TFkA13, jSONObject);
                    return;
                }
                return;
            }
            if (!StringsKt.equals(str, "SessionExpiry", true)) {
                if (StringsKt.equals(str, "SkipLogin", true)) {
                    jSONObject.put("message", "Login Skipped");
                    jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, 3);
                    H5Event h5EventN84TFkA14 = Ic4QO.this.n84TFkA9();
                    if (h5EventN84TFkA14 != null) {
                        Ic4QO.this.sendError(h5EventN84TFkA14, jSONObject);
                        return;
                    }
                    return;
                }
                jSONObject.put("message", "Something went wrong");
                jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, 6);
                H5Event h5EventN84TFkA15 = Ic4QO.this.n84TFkA9();
                if (h5EventN84TFkA15 != null) {
                    Ic4QO.this.sendError(h5EventN84TFkA15, jSONObject);
                    return;
                }
                return;
            }
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            ycaGN.eszJ2B0a("AuthHandlerChange2:", p497q7.SFMiYa.TOGGLE_ON);
            if (Ic4QO.this.vo5p9AUA <= 0) {
                ycaGN.eszJ2B0a("AuthHandlerChange3:", p497q7.SFMiYa.TOGGLE_ON);
                Ic4QO.this.vo5p9AUA++;
                Si.VI3TfJlk vI3TfJlk = Si.VI3TfJlk.eszJ2B0a;
                vI3TfJlk.ivfTYNl(nUIvmoc);
                H5Event h5EventN84TFkA16 = Ic4QO.this.n84TFkA9();
                if (h5EventN84TFkA16 == null || (fragmentActivityJAM6dcNA = (ic4QO = Ic4QO.this).jAM6dcNA()) == null) {
                    return;
                }
                vI3TfJlk.eLbhX59K(h5EventN84TFkA16, fragmentActivityJAM6dcNA, ic4QO.getArchServiceProviderImpl());
                return;
            }
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixAppUtilityProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixAppUtilityProvider == null) {
                H5Event h5EventN84TFkA17 = Ic4QO.this.n84TFkA9();
                if (h5EventN84TFkA17 != null) {
                    Ic4QO.this.sendError(h5EventN84TFkA17, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'PhoenixSessionTimeOutPopUpProvider'");
                    return;
                }
                return;
            }
            FragmentActivity fragmentActivityJAM6dcNA2 = Ic4QO.this.jAM6dcNA();
            if (fragmentActivityJAM6dcNA2 != null) {
                phoenixAppUtilityProvider.showSessionTimeOutPopup(fragmentActivityJAM6dcNA2);
            }
        }

        @Override // net.one97.paytm.phoenix.util.PhoenixCommonUtils.RFQ3AA8
        public void zDWsfFRp(Di.JQAVH jqavh) throws JSONException {
            String name;
            String address1;
            String address2;
            String state;
            String city;
            String mobile;
            String pin;
            Ic4QO ic4QO = Ic4QO.this;
            String str = "";
            if (jqavh == null || (name = jqavh.getName()) == null) {
                name = "";
            }
            ic4QO.addDataInResult("Name", name);
            Ic4QO ic4QO2 = Ic4QO.this;
            if (jqavh == null || (address1 = jqavh.getAddress1()) == null) {
                address1 = "";
            }
            ic4QO2.addDataInResult("Address", address1);
            Ic4QO ic4QO3 = Ic4QO.this;
            if (jqavh == null || (address2 = jqavh.getAddress2()) == null) {
                address2 = "";
            }
            ic4QO3.addDataInResult("Street Address", address2);
            Ic4QO ic4QO4 = Ic4QO.this;
            if (jqavh == null || (state = jqavh.getState()) == null) {
                state = "";
            }
            ic4QO4.addDataInResult("State", state);
            Ic4QO ic4QO5 = Ic4QO.this;
            if (jqavh == null || (city = jqavh.getCity()) == null) {
                city = "";
            }
            ic4QO5.addDataInResult("City", city);
            Ic4QO ic4QO6 = Ic4QO.this;
            if (jqavh == null || (mobile = jqavh.getMobile()) == null) {
                mobile = "";
            }
            ic4QO6.addDataInResult("Contact No.", mobile);
            Ic4QO ic4QO7 = Ic4QO.this;
            if (jqavh != null && (pin = jqavh.getPin()) != null) {
                str = pin;
            }
            ic4QO7.addDataInResult("Pincode", str);
            H5Event h5EventN84TFkA9 = Ic4QO.this.n84TFkA9();
            if (h5EventN84TFkA9 != null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(Ic4QO.this, h5EventN84TFkA9, null, false, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener {
        public final /* synthetic */ FragmentActivity aXYSYCVY;

        public MY3jR(FragmentActivity fragmentActivity) {
            this.aXYSYCVY = fragmentActivity;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener
        public void onError(String str) {
            PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
            if (rfq3aa8FIz14cTt != null) {
                rfq3aa8FIz14cTt.eszJ2B0a(str, Ic4QO.this);
            }
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener
        public void onResponse(String str) throws JSONException {
            Ic4QO.this.njNibPNp.clear();
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("addressess");
            if (jSONArrayOptJSONArray == null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, 6);
                jSONObject.put("message", "Something went wrong");
                H5Event h5EventN84TFkA9 = Ic4QO.this.n84TFkA9();
                if (h5EventN84TFkA9 != null) {
                    Ic4QO.this.sendError(h5EventN84TFkA9, jSONObject);
                    return;
                }
                return;
            }
            if (jSONArrayOptJSONArray.length() == 0) {
                Di.SFMiYa.Companion mY3jR = Di.SFMiYa.INSTANCE;
                Yi.O5Z56VT6.MY3jR containerData = Ic4QO.this.getContainerData();
                Di.SFMiYa sFMiYaEszJ2B0a = mY3jR.eszJ2B0a(containerData != null ? containerData.oG3PNj() : Xi.AAnYcst.eszJ2B0a.eLbhX59K());
                FragmentActivity fragmentActivity = this.aXYSYCVY;
                if (fragmentActivity != null) {
                    sFMiYaEszJ2B0a.show(fragmentActivity.getSupportFragmentManager(), sFMiYaEszJ2B0a.getTag());
                    return;
                }
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                Ic4QO.this.njNibPNp.add(new Di.JQAVH(jSONObject2.optString("name"), jSONObject2.optString(p497q7.SFMiYa.KEY_ADDRESS_1), jSONObject2.optString(p497q7.SFMiYa.KEY_ADDRESS_2), jSONObject2.optString("city"), jSONObject2.optString("state"), jSONObject2.optString(p497q7.SFMiYa.KEY_PIN), jSONObject2.optString("mobile"), jSONObject2.optString("id_str")));
            }
            FragmentActivity fragmentActivity2 = this.aXYSYCVY;
            if (fragmentActivity2 != null) {
                Ic4QO ic4QO = Ic4QO.this;
                Di.HicDZW.Companion mY3jR2 = Di.HicDZW.INSTANCE;
                ArrayList arrayList = ic4QO.njNibPNp;
                Yi.O5Z56VT6.MY3jR containerData2 = ic4QO.getContainerData();
                Di.HicDZW hicDZWEszJ2B0a = mY3jR2.eszJ2B0a(arrayList, containerData2 != null ? containerData2.oG3PNj() : Xi.AAnYcst.eszJ2B0a.eLbhX59K());
                hicDZWEszJ2B0a.show(fragmentActivity2.getSupportFragmentManager(), hicDZWEszJ2B0a.getTag());
            }
        }
    }

    public Ic4QO() {
        super("paytmSelectUserAddress");
        this.njNibPNp = new ArrayList();
        this.fdmP9GD = new AAnYcst();
    }

    public final boolean bsO5Vo(H5Event h5Event) {
        PhoenixCommonUtils.eszJ2B0a.oG3PNj(this.fdmP9GD);
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return false;
        }
        this.zYD7SXW6 = containerActivity;
        this.gmzPK = h5Event;
        return rtsRj(h5Event, containerActivity);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("SendErrorAddress0", "true");
        this.xINpNt2d = bridgeContext;
        this.vo5p9AUA = 0;
        return bsO5Vo(event);
    }

    public final FragmentActivity jAM6dcNA() {
        return this.zYD7SXW6;
    }

    @Override // Si.NUIvmoc
    public void lJEvO(H5Event event, Activity activity, Pi.MY3jR mY3jR) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        rtsRj(event, activity instanceof FragmentActivity ? (FragmentActivity) activity : null);
    }

    public final H5Event n84TFkA9() {
        return this.gmzPK;
    }

    public final Fi.RFQ3AA8 oyaOvpOs() {
        return this.xINpNt2d;
    }

    public final boolean rtsRj(H5Event h5Event, FragmentActivity fragmentActivity) throws JSONException {
        PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
        if (rfq3aa8FIz14cTt != null) {
            rfq3aa8FIz14cTt.aXYSYCVY();
        }
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixSelectAddressProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixSelectAddressProvider phoenixSelectAddressProvider = (PhoenixSelectAddressProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixSelectAddressProvider == null) {
            H5Event h5Event2 = this.gmzPK;
            if (h5Event2 == null) {
                return false;
            }
            sendError(h5Event2, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'AnalyticsProvider'");
            return false;
        }
        MY3jR mY3jR = new MY3jR(fragmentActivity);
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        Oi.AAnYcst aAnYcstOZ7qYn = archServiceProviderImpl != null ? archServiceProviderImpl.oZ7qYn() : null;
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        phoenixSelectAddressProvider.getAddress(fragmentActivity, "GET", mY3jR, null, aAnYcstOZ7qYn, archServiceProviderImpl2 != null ? archServiceProviderImpl2.eszJ2B0a() : null);
        return true;
    }

    @Override // Si.NUIvmoc
    public void um2Aw(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
        if (rfq3aa8FIz14cTt != null) {
            rfq3aa8FIz14cTt.eszJ2B0a("SkipLogin", this);
        }
    }
}
