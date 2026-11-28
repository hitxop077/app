package net.one97.paytm.phoenix.plugin;

import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixCJRSecuredSharedPrefProvider;
import net.one97.paytm.phoenix.provider.PhoenixGtmDataProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class XR9Xco extends net.one97.paytm.phoenix.core.AAnYcst implements Fi.GU39Hcg {
    public final String bBHqyf;
    public final String cOkM2;
    public final String ca3iT;
    public final String dNE3s;
    public final String fdmP9GD;
    public final String gmzPK;
    public final String i2VlO;
    public final String njNibPNp;
    public final String pz7TsV;
    public final String sRtu3PUY;
    public final String vo5p9AUA;
    public final String vskcqLTQ;
    public final String xINpNt2d;
    public final String xnFvJEz;
    public final String ytgMq;
    public final String zYD7SXW6;
    public final String zigsCJW;

    public XR9Xco() {
        super("paytmSaveData", "paytmGetData", "paytmRemoveData");
        this.njNibPNp = "forNativeData";
        this.vo5p9AUA = HawkEyeUtils.FILE_NAME;
        this.gmzPK = "prefName";
        this.zYD7SXW6 = "data";
        this.xINpNt2d = CJRConstants.KEY_KEYS;
        this.fdmP9GD = "keysNotFound";
        this.vskcqLTQ = "invalid filename";
        this.pz7TsV = "invalid prefname";
        this.dNE3s = "invalid parameter";
        this.i2VlO = "invalid params";
        this.zigsCJW = "Not authorized!";
        this.ca3iT = "cannot remove data";
        this.bBHqyf = "cannot handle this data type";
        this.xnFvJEz = "cannot get data";
        this.cOkM2 = "Failed to delete value against key";
        this.sRtu3PUY = "Failed to get data!";
        this.ytgMq = "whitelisted_aids_get_set_remove_data";
    }

    @Override // Fi.HicDZW
    public int aXYSYCVY() {
        return Fi.GU39Hcg.MY3jR.eszJ2B0a(this);
    }

    public final boolean bsO5Vo(H5Event h5Event, boolean z10, JSONObject jSONObject, String str, String str2, PhoenixCJRSecuredSharedPrefProvider phoenixCJRSecuredSharedPrefProvider) throws JSONException {
        boolean z11;
        JSONArray jSONArray = null;
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray(this.xINpNt2d) : null;
        if (StringsKt.isBlank(str)) {
            z11 = false;
        } else {
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.dNE3s);
                return false;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = jSONArrayOptJSONArray.get(i10);
                if (obj instanceof String) {
                    if (!(z10 ? phoenixCJRSecuredSharedPrefProvider != null ? phoenixCJRSecuredSharedPrefProvider.removeData((String) obj, str, str2) : false : net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.osx7Pl0E((String) obj, str))) {
                        if (jSONArray == null) {
                            jSONArray = new JSONArray();
                        }
                        jSONArray.put(obj);
                    }
                }
            }
            z11 = true;
        }
        if (!z11) {
            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, this.cOkM2);
            return false;
        }
        if (jSONArray != null) {
            addDataInResult(this.fdmP9GD, jSONArray);
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }

    public final boolean c1pvtY(H5Event h5Event, boolean z10, JSONObject jSONObject, String str, String str2, PhoenixCJRSecuredSharedPrefProvider phoenixCJRSecuredSharedPrefProvider) throws JSONException {
        boolean data;
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject(this.zYD7SXW6) : null;
        if (!StringsKt.isBlank(str) && jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            loop0: while (true) {
                data = false;
                while (true) {
                    if (!itKeys.hasNext()) {
                        break loop0;
                    }
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (next != null && !StringsKt.isBlank(next)) {
                        if (!z10) {
                            if (!(objOpt instanceof Integer)) {
                                if (!(objOpt instanceof Float)) {
                                    if (!(objOpt instanceof Long)) {
                                        if (!(objOpt instanceof Boolean)) {
                                            if (!(objOpt instanceof String)) {
                                                break;
                                            }
                                            net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.q1ORKN(next, (String) objOpt, str);
                                        } else {
                                            net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.dUI84(next, ((Boolean) objOpt).booleanValue(), str);
                                        }
                                    } else {
                                        net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.qLLw0g(next, ((Number) objOpt).longValue(), str);
                                    }
                                } else {
                                    net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.oZ7qYn(next, ((Number) objOpt).floatValue(), str);
                                }
                            } else {
                                net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.zPJpxWz(next, ((Number) objOpt).intValue(), str);
                            }
                            data = true;
                        } else {
                            if (phoenixCJRSecuredSharedPrefProvider == null) {
                                break;
                            }
                            data = phoenixCJRSecuredSharedPrefProvider.setData(next, objOpt, str, str2);
                        }
                    }
                }
            }
        } else {
            data = false;
        }
        if (!data) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.dNE3s);
            return false;
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }

    @Override // Fi.HicDZW
    public boolean dUI84(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.aXYSYCVY(this, h5Event, rfq3aa8);
    }

    public final String jAM6dcNA(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return aid;
    }

    public final boolean mTWLV(H5Event h5Event, boolean z10, JSONObject jSONObject, String str, String str2, PhoenixCJRSecuredSharedPrefProvider phoenixCJRSecuredSharedPrefProvider) throws JSONException {
        boolean z11;
        Object obj = null;
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray(this.xINpNt2d) : null;
        if (StringsKt.isBlank(str)) {
            z11 = false;
        } else {
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.dNE3s);
                return false;
            }
            int length = jSONArrayOptJSONArray.length();
            JSONArray jSONArray = null;
            for (int i10 = 0; i10 < length; i10++) {
                Object obj2 = jSONArrayOptJSONArray.get(i10);
                if (obj2 instanceof String) {
                    Object data = z10 ? phoenixCJRSecuredSharedPrefProvider != null ? phoenixCJRSecuredSharedPrefProvider.getData((String) obj2, str, str2) : null : net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.eszJ2B0a((String) obj2, str);
                    if (data != null) {
                        addDataInResult((String) obj2, data);
                    } else {
                        if (jSONArray == null) {
                            jSONArray = new JSONArray();
                        }
                        jSONArray.put(obj2);
                    }
                }
            }
            z11 = true;
            obj = jSONArray;
        }
        if (!z11) {
            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, this.sRtu3PUY);
            return false;
        }
        if (obj != null) {
            addDataInResult(this.fdmP9GD, obj);
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }

    public final boolean n84TFkA9(H5Event h5Event, boolean z10, JSONObject jSONObject, String str, String str2, PhoenixCJRSecuredSharedPrefProvider phoenixCJRSecuredSharedPrefProvider) throws JSONException {
        boolean zRemoveData;
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray(this.xINpNt2d) : null;
        if (StringsKt.isBlank(str) || jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            zRemoveData = false;
        } else {
            int length = jSONArrayOptJSONArray.length();
            zRemoveData = false;
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = jSONArrayOptJSONArray.get(i10);
                if (obj instanceof String) {
                    if (z10) {
                        zRemoveData = phoenixCJRSecuredSharedPrefProvider != null ? phoenixCJRSecuredSharedPrefProvider.removeData((String) obj, str, str2) : false;
                    } else {
                        net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.osx7Pl0E((String) obj, str);
                        zRemoveData = true;
                    }
                }
            }
        }
        if (!zRemoveData) {
            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, this.ca3iT);
            return false;
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }

    @Override // Fi.HicDZW
    public boolean oZ7qYn(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.eLbhX59K(this, h5Event, rfq3aa8);
    }

    public final boolean oyaOvpOs(String str, H5Event h5Event) throws JSONException {
        String gtmData;
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixGtmDataProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixGtmDataProvider == null || (gtmData = phoenixGtmDataProvider.getGtmData(this.ytgMq, "[\"fd0f0ecc57a10b7ddd45e29d12415dd1b9e5147e\",\"appIdSample\"]")) == null) {
            gtmData = "";
        }
        List listOZuW0 = PhoenixCommonUtils.eszJ2B0a.oZuW0(gtmData);
        if (listOZuW0 != null && listOZuW0.contains(str)) {
            return true;
        }
        sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, this.zigsCJW);
        return false;
    }

    public final String rJCQt16(boolean z10, JSONObject jSONObject, String str) {
        String strOptString;
        if (z10) {
            return (jSONObject == null || (strOptString = jSONObject.optString(this.vo5p9AUA)) == null) ? "" : strOptString;
        }
        String strJAM6dcNA = jAM6dcNA(str);
        net.one97.paytm.phoenix.util.ZQB7k.MY3jR mY3jR = net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a;
        mY3jR.zDWsfFRp(mY3jR.eLbhX59K()).edit().putBoolean(strJAM6dcNA, true).apply();
        return strJAM6dcNA;
    }

    @Override // Fi.HicDZW
    public boolean rjljd6i(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.zDWsfFRp(this, h5Event, rfq3aa8);
    }

    public final String rtsRj(boolean z10, JSONObject jSONObject) {
        if (!z10 || jSONObject == null) {
            return null;
        }
        return jSONObject.optString(this.gmzPK, null);
    }

    public final boolean sMxPLer(H5Event h5Event, boolean z10, JSONObject jSONObject, String str, String str2, PhoenixCJRSecuredSharedPrefProvider phoenixCJRSecuredSharedPrefProvider) throws JSONException {
        boolean data;
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject(this.zYD7SXW6) : null;
        if (!StringsKt.isBlank(str) && jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            loop0: while (true) {
                data = false;
                while (true) {
                    if (!itKeys.hasNext()) {
                        break loop0;
                    }
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (next != null && !StringsKt.isBlank(next)) {
                        if (!z10) {
                            if (!(objOpt instanceof Integer)) {
                                if (!(objOpt instanceof Float)) {
                                    if (!(objOpt instanceof Long)) {
                                        if (!(objOpt instanceof Boolean)) {
                                            if (!(objOpt instanceof String)) {
                                                break;
                                            }
                                            net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.q1ORKN(next, (String) objOpt, str);
                                        } else {
                                            net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.dUI84(next, ((Boolean) objOpt).booleanValue(), str);
                                        }
                                    } else {
                                        net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.qLLw0g(next, ((Number) objOpt).longValue(), str);
                                    }
                                } else {
                                    net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.oZ7qYn(next, ((Number) objOpt).floatValue(), str);
                                }
                            } else {
                                net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.zPJpxWz(next, ((Number) objOpt).intValue(), str);
                            }
                            data = true;
                        } else {
                            if (phoenixCJRSecuredSharedPrefProvider == null) {
                                break;
                            }
                            data = phoenixCJRSecuredSharedPrefProvider.setData(next, objOpt, str, str2);
                        }
                    }
                }
            }
        } else {
            data = false;
        }
        if (!data) {
            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, this.bBHqyf);
            return false;
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }

    public final boolean yxejkub(H5Event h5Event, boolean z10, JSONObject jSONObject, String str, String str2, PhoenixCJRSecuredSharedPrefProvider phoenixCJRSecuredSharedPrefProvider) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray(this.xINpNt2d) : null;
        if (StringsKt.isBlank(str)) {
            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, this.xnFvJEz);
            return false;
        }
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = jSONArrayOptJSONArray.get(i10);
                if (obj instanceof String) {
                    Object data = z10 ? phoenixCJRSecuredSharedPrefProvider != null ? phoenixCJRSecuredSharedPrefProvider.getData((String) obj, str, str2) : null : net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a.eszJ2B0a((String) obj, str);
                    String str3 = (String) obj;
                    if (data == null) {
                        data = "";
                    }
                    addDataInResult(str3, data);
                }
            }
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }

    @Override // Fi.HicDZW
    public boolean zDWsfFRp(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        String strFk0tr;
        Object objEszJ2B0a;
        H5Event h5Event;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        JSONObject params = event.getParams();
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null || (strFk0tr = mY3jRQ1ORKN.fk0tr()) == null) {
            strFk0tr = "";
        }
        boolean zOptBoolean = params != null ? params.optBoolean(this.njNibPNp, false) : false;
        String strRJCQt16 = rJCQt16(zOptBoolean, params, strFk0tr);
        String strRtsRj = rtsRj(zOptBoolean, params);
        if (!zOptBoolean) {
            objEszJ2B0a = null;
        } else {
            if (!oyaOvpOs(strFk0tr, event)) {
                return false;
            }
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixCJRSecuredSharedPrefProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            objEszJ2B0a = jqavhAXYSYCVY.eszJ2B0a(name);
            PhoenixCJRSecuredSharedPrefProvider phoenixCJRSecuredSharedPrefProvider = (PhoenixCJRSecuredSharedPrefProvider) objEszJ2B0a;
            if (phoenixCJRSecuredSharedPrefProvider != null && !phoenixCJRSecuredSharedPrefProvider.isValidFileName(strRJCQt16)) {
                sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, this.vskcqLTQ);
                return false;
            }
            if (strRtsRj != null && phoenixCJRSecuredSharedPrefProvider != null && !phoenixCJRSecuredSharedPrefProvider.isValidPrefName(strRJCQt16, strRtsRj)) {
                sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, this.pz7TsV);
                return false;
            }
        }
        String action$phoenix_release = event.getAction$phoenix_release();
        if (action$phoenix_release == null) {
            h5Event = event;
        } else {
            int iHashCode = action$phoenix_release.hashCode();
            if (iHashCode == -26278136) {
                h5Event = event;
                if (action$phoenix_release.equals("paytmSaveData")) {
                    return c1pvtY(h5Event, zOptBoolean, params, strRJCQt16, strRtsRj, (PhoenixCJRSecuredSharedPrefProvider) objEszJ2B0a);
                }
            } else if (iHashCode != 128967615) {
                if (iHashCode == 991581775 && action$phoenix_release.equals("paytmRemoveData")) {
                    return bsO5Vo(event, zOptBoolean, params, strRJCQt16, strRtsRj, (PhoenixCJRSecuredSharedPrefProvider) objEszJ2B0a);
                }
                h5Event = event;
            } else {
                h5Event = event;
                if (action$phoenix_release.equals("paytmGetData")) {
                    return mTWLV(h5Event, zOptBoolean, params, strRJCQt16, strRtsRj, (PhoenixCJRSecuredSharedPrefProvider) objEszJ2B0a);
                }
            }
        }
        sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.i2VlO);
        return false;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        String strFk0tr;
        Object objEszJ2B0a;
        H5Event h5Event;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(rfq3aa8, lqJkkIVotwJU.yqCdvd);
        super.handleEvent(event, rfq3aa8);
        if (!isValidParam(event)) {
            return false;
        }
        JSONObject params = event.getParams();
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null || (strFk0tr = mY3jRQ1ORKN.fk0tr()) == null) {
            strFk0tr = "";
        }
        boolean zOptBoolean = params != null ? params.optBoolean(this.njNibPNp, false) : false;
        String strRJCQt16 = rJCQt16(zOptBoolean, params, strFk0tr);
        String strRtsRj = rtsRj(zOptBoolean, params);
        if (!zOptBoolean) {
            objEszJ2B0a = null;
        } else {
            if (!oyaOvpOs(strFk0tr, event)) {
                return false;
            }
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixCJRSecuredSharedPrefProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            objEszJ2B0a = jqavhAXYSYCVY.eszJ2B0a(name);
            PhoenixCJRSecuredSharedPrefProvider phoenixCJRSecuredSharedPrefProvider = (PhoenixCJRSecuredSharedPrefProvider) objEszJ2B0a;
            if (phoenixCJRSecuredSharedPrefProvider != null && !phoenixCJRSecuredSharedPrefProvider.isValidFileName(strRJCQt16)) {
                sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, this.vskcqLTQ);
                return false;
            }
            if (strRtsRj != null && phoenixCJRSecuredSharedPrefProvider != null && !phoenixCJRSecuredSharedPrefProvider.isValidPrefName(strRJCQt16, strRtsRj)) {
                sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, this.pz7TsV);
                return false;
            }
        }
        String action$phoenix_release = event.getAction$phoenix_release();
        if (action$phoenix_release == null) {
            h5Event = event;
        } else {
            int iHashCode = action$phoenix_release.hashCode();
            if (iHashCode == -26278136) {
                h5Event = event;
                if (action$phoenix_release.equals("paytmSaveData")) {
                    return sMxPLer(h5Event, zOptBoolean, params, strRJCQt16, strRtsRj, (PhoenixCJRSecuredSharedPrefProvider) objEszJ2B0a);
                }
            } else if (iHashCode != 128967615) {
                if (iHashCode == 991581775 && action$phoenix_release.equals("paytmRemoveData")) {
                    return n84TFkA9(event, zOptBoolean, params, strRJCQt16, strRtsRj, (PhoenixCJRSecuredSharedPrefProvider) objEszJ2B0a);
                }
                h5Event = event;
            } else {
                h5Event = event;
                if (action$phoenix_release.equals("paytmGetData")) {
                    return yxejkub(h5Event, zOptBoolean, params, strRJCQt16, strRtsRj, (PhoenixCJRSecuredSharedPrefProvider) objEszJ2B0a);
                }
            }
        }
        sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.i2VlO);
        return false;
    }
}
