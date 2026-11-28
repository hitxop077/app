package net.one97.paytm.gtm;

import Jq.nWf.npHpAFFKC;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Base64;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.UrlUtils;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import hby71.NwCF.cGjUweLtXwkulA;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.concurrent.internal.IXFl.pdEt;
import net.one97.paytm.Mxizm49z;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRItem;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.shopping.CJRGridProduct;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRParcelTrackingInfo;
import net.one97.paytm.common.entity.shopping.CJRTrackingInfo;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.paytm.recharge.model.utility.CJRUtilityVariantV2;
import net.one97.paytm.utils.CPitRVD;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p184g0.JD.AKXHYEfN;
import p346l8.IjfY.LwAUqfUpxBRxY;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LNd998w {
    public static Handler aXYSYCVY = null;
    public static String eLbhX59K = "vertical_name";
    public static HandlerThread eszJ2B0a;
    public static ArrayList zDWsfFRp = new ArrayList();
    public static String ivfTYNl = "Device_Brand";
    public static String osx7Pl0E = "Device_Name";
    public static String dUI84 = "Custom_Device_ID";
    public static String oZ7qYn = "Contact_Number";
    public static String rjljd6i = p497q7.SFMiYa.USER_EMAIL;
    public static String zPJpxWz = GAUtil.EVENT_PRODUCT_IMPRESSION;
    public static String qLLw0g = "dimension24";
    public static String q1ORKN = "dimension25";
    public static String uTIfLNK0 = "dimension26";
    public static String uYRSwDm = "dimension27";
    public static String yxejkub = "dimension28";
    public static String mTWLV = "dimension29";
    public static String rJCQt16 = "dimension31";
    public static String jAM6dcNA = "dimension38";
    public static String rtsRj = "dimension39";
    public static String oyaOvpOs = "dimension40";
    public static String n84TFkA9 = "dimension41";
    public static String bsO5Vo = "dimension43";
    public static String sMxPLer = "dimension53";
    public static String c1pvtY = GAUtil.EVENT_PRODUCT_CLICK;
    public static String eImdmIyv = "promotionImpression";
    public static String mK94T = p497q7.SFMiYa.PROMO_VIEW;
    public static String eTQUrp = "promotions";
    public static String nyeBEo = GAUtil.CREATIVE;
    public static String wtGiK9b = "promotionClick";
    public static String jdF33N = p497q7.SFMiYa.PROMO_CLICK;
    public static String gA0EO = "promo_layout_type";
    public static String fk0tr = "promo_widget_position";
    public static String z3luKc = "transaction_id";
    public static String egsKh = "utm_campaign";
    public static String ceTXybVl = "utm_medium";
    public static String d3penA = "utm_source";
    public static String f4bPf = "utm_term";
    public static String myMyVU = "utm_content";
    public static String sgXstV = Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_BUSINESS_SUB_VERTICAL;
    public static String ydGaB1bU = p497q7.SFMiYa.GCLID;
    public static String aNB31q = "successful";
    public static String fIz14cTt = "failed";
    public static String sVizei = "processing";
    public static String m7KrVcu = "mini_app";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public AAnYcst(String str, String str2, Context context) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                map.put(GAUtil.EVENT, this.njNibPNp);
                map.put("screenName", this.vo5p9AUA);
                LNd998w.hOK23P5(this.gmzPK, map);
                LNd998w.wzitIAJ8(map, this.njNibPNp, true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class AL02fFI implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ CJRUtilityVariantV2 vo5p9AUA;

        public AL02fFI(int i10, CJRUtilityVariantV2 cJRUtilityVariantV2, Context context) {
            this.njNibPNp = i10;
            this.vo5p9AUA = cJRUtilityVariantV2;
            this.gmzPK = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(pdEt.cCDxFtrLRJBGBlI, LNd998w.u4hrVG5i(Ac.RFQ3AA8.GTM_DEVOTION_SCREEN_NAME), LNd998w.gA0EO, "", Ac.RFQ3AA8.GTM_KEY_DESTINATION_URL, "", GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.gmzPK), LNd998w.eLbhX59K, "", "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.jdF33N, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("name", Ac.RFQ3AA8.GTM_DEVOTION_SCREEN_NAME, LNd998w.nyeBEo, this.vo5p9AUA.getFilterName(), "position", "slot" + (this.njNibPNp + 1))))));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.gmzPK));
                LNd998w.hOK23P5(this.gmzPK, mapAXYSYCVY);
                LNd998w.fDw2PHn(mapAXYSYCVY, "promotion_click", LNd998w.wtGiK9b, true, true, false);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class AXWzg4r implements Runnable {
        public final /* synthetic */ CJRHomePageItem gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ Context zYD7SXW6;

        public AXWzg4r(int i10, String str, CJRHomePageItem cJRHomePageItem, Context context, String str2) {
            this.njNibPNp = i10;
            this.vo5p9AUA = str;
            this.gmzPK = cJRHomePageItem;
            this.zYD7SXW6 = context;
            this.xINpNt2d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String str = "slot" + (this.njNibPNp + 1);
                String str2 = this.vo5p9AUA;
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("screenName", LNd998w.u4hrVG5i(str2), Ac.RFQ3AA8.GTM_KEY_DESTINATION_URL, this.gmzPK.getURL(), GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6), LNd998w.eLbhX59K, this.xINpNt2d, "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.jdF33N, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.oyaOvpOs, this.gmzPK.getmContainerInstanceID(), "id", this.gmzPK.getItemID(), "name", str2, LNd998w.nyeBEo, this.gmzPK.getName(), "position", str)))));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, mapAXYSYCVY);
                LNd998w.fDw2PHn(mapAXYSYCVY, "promotion_click", LNd998w.wtGiK9b, true, false, false);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class AfGFIA implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public AfGFIA(String str, String str2, Context context) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, this.njNibPNp, "screenName", this.vo5p9AUA);
                mapAXYSYCVY.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.gmzPK));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.gmzPK));
                LNd998w.hOK23P5(this.gmzPK, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, "screen_name", false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class AliKj1I implements Runnable {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public AliKj1I(Context context, String str) {
            this.njNibPNp = context;
            this.vo5p9AUA = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp == null) {
                return;
            }
            try {
                HashMap map = new HashMap();
                map.put(GAUtil.EVENT, UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
                map.put("screenName", this.vo5p9AUA);
                map.put(LNd998w.eLbhX59K, "Recharge");
                LNd998w.fIz14cTt(map, this.njNibPNp);
                map.put("appLanguage", LNd998w.oFBLnx7(this.njNibPNp));
                LNd998w.wzitIAJ8(map, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class B7egvu implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        public B7egvu(Context context, String str, String str2, String str3) {
            this.njNibPNp = context;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
            this.zYD7SXW6 = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp == null) {
                return;
            }
            try {
                HashMap map = new HashMap();
                LNd998w.sVizei(map, this.vo5p9AUA, this.gmzPK, this.njNibPNp);
                map.put("appLanguage", LNd998w.oFBLnx7(this.njNibPNp));
                if (!"all".equalsIgnoreCase(this.zYD7SXW6) && !"signal".equalsIgnoreCase(this.zYD7SXW6)) {
                    return;
                }
                net.one97.paytm.notification.MY3jR.eszJ2B0a().zDWsfFRp(CJRConstants.EVENT_OPEN_SCREEN_WITH_DEVICE, map, this.zYD7SXW6);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class BgOcqi implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context zYD7SXW6;

        public BgOcqi(String str, String str2, String str3, Context context) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                map.put("event_category", "credit_card");
                if (!TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_action", this.njNibPNp);
                }
                if (!TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_label", this.vo5p9AUA);
                }
                if (!TextUtils.isEmpty(this.gmzPK)) {
                    map.put("event_label2", this.gmzPK);
                }
                String strGOqrBax = p497q7.LNd998w.gOqrBax(this.zYD7SXW6);
                if (!TextUtils.isEmpty(strGOqrBax)) {
                    map.put("user_id", strGOqrBax);
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6));
                }
                map.put("VERTICAL_NAME".toLowerCase(), Ac.RFQ3AA8.VERTICAL_CREDIT_CARD);
                map.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class Bv3FS implements Runnable {
        public final /* synthetic */ Context fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public Bv3FS(String str, String str2, String str3, String str4, String str5, Context context, String str6, String str7) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = str4;
            this.xINpNt2d = str5;
            this.fdmP9GD = context;
            this.vskcqLTQ = str6;
            this.pz7TsV = str7;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                if (TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_category", "");
                } else {
                    map.put("event_category", this.njNibPNp);
                }
                if (TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_action", "");
                } else {
                    map.put("event_action", this.vo5p9AUA);
                }
                if (TextUtils.isEmpty(this.gmzPK)) {
                    map.put("event_label", "");
                } else {
                    map.put("event_label", this.gmzPK);
                }
                if (TextUtils.isEmpty(this.zYD7SXW6)) {
                    map.put("event_label2", "");
                } else {
                    map.put("event_label2", this.zYD7SXW6);
                }
                if (TextUtils.isEmpty(this.xINpNt2d)) {
                    map.put("event_value", 0);
                } else {
                    map.put("event_value", this.xINpNt2d);
                }
                if (!TextUtils.isEmpty(LNd998w.akPTh9t(this.fdmP9GD))) {
                    map.put("user_id", LNd998w.akPTh9t(this.fdmP9GD));
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.fdmP9GD));
                }
                if (!TextUtils.isEmpty(this.vskcqLTQ)) {
                    map.put("screenName", this.vskcqLTQ);
                }
                if (!TextUtils.isEmpty(this.pz7TsV)) {
                    map.put("VERTICAL_NAME".toLowerCase(), this.pz7TsV);
                }
                map.put("appLanguage", LNd998w.oFBLnx7(this.fdmP9GD));
                LNd998w.hOK23P5(this.fdmP9GD, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class CWlPQz9u implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context zYD7SXW6;

        public CWlPQz9u(String str, String str2, String str3, Context context) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_category", this.njNibPNp);
                }
                if (!TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_action", this.vo5p9AUA);
                }
                if (!TextUtils.isEmpty(this.gmzPK)) {
                    map.put("event_label", this.gmzPK);
                }
                String strGOqrBax = p497q7.LNd998w.gOqrBax(this.zYD7SXW6);
                if (!TextUtils.isEmpty(strGOqrBax)) {
                    map.put("user_id", strGOqrBax);
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6));
                }
                map.put("VERTICAL_NAME".toLowerCase(), Ac.RFQ3AA8.POSTPAID_PREPAID_VERTICLE_NAME);
                map.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class CuakH3s9 implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Map vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ Context zYD7SXW6;

        public CuakH3s9(String str, Map map, String str2, Context context, String str3) {
            this.njNibPNp = str;
            this.vo5p9AUA = map;
            this.gmzPK = str2;
            this.zYD7SXW6 = context;
            this.xINpNt2d = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                map.put(LNd998w.eLbhX59K, this.njNibPNp);
                Map map2 = this.vo5p9AUA;
                if (map2 != null) {
                    map.putAll(map2);
                }
                map.put("screenName", this.gmzPK);
                map.put(GAUtil.CUSTOMER_ID, map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6)));
                map.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, map);
                String str = this.xINpNt2d;
                LNd998w.fDw2PHn(map, str, str, true, str.equalsIgnoreCase("custom_event"), false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class D4KLUvX implements Runnable {
        public final /* synthetic */ boolean fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Map njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;
        public final /* synthetic */ boolean xINpNt2d;
        public final /* synthetic */ boolean zYD7SXW6;

        public D4KLUvX(Map map, Context context, String str, boolean z10, boolean z11, boolean z12) {
            this.njNibPNp = map;
            this.vo5p9AUA = context;
            this.gmzPK = str;
            this.zYD7SXW6 = z10;
            this.xINpNt2d = z11;
            this.fdmP9GD = z12;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.njNibPNp.put("appLanguage", LNd998w.oFBLnx7(this.vo5p9AUA));
                LNd998w.hOK23P5(this.vo5p9AUA, this.njNibPNp);
                LNd998w.g6RGH0(this.njNibPNp, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class Db8eU7XV implements Runnable {
        public final /* synthetic */ Map njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public Db8eU7XV(Map map, Context context) {
            this.njNibPNp = map;
            this.vo5p9AUA = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                map.put(LNd998w.eLbhX59K, LNd998w.m7KrVcu);
                Map map2 = this.njNibPNp;
                if (map2 != null) {
                    map.putAll(map2);
                }
                map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.vo5p9AUA));
                map.put("appLanguage", LNd998w.oFBLnx7(this.vo5p9AUA));
                LNd998w.hOK23P5(this.vo5p9AUA, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class DrXCNOo9 implements Runnable {
        public final /* synthetic */ String dNE3s;
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ Context xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public DrXCNOo9(String str, String str2, String str3, String str4, Context context, String str5, String str6, String str7, String str8) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = str4;
            this.xINpNt2d = context;
            this.fdmP9GD = str5;
            this.vskcqLTQ = str6;
            this.pz7TsV = str7;
            this.dNE3s = str8;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapGbFHS2 = LNd998w.gbFHS2(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
                mapGbFHS2.put("appLanguage", LNd998w.oFBLnx7(this.xINpNt2d));
                LNd998w.hOK23P5(this.xINpNt2d, mapGbFHS2);
                if (TextUtils.isEmpty(this.pz7TsV)) {
                    mapGbFHS2.put("event_label2", "");
                } else {
                    mapGbFHS2.put("event_label2", this.pz7TsV);
                }
                if ("all".equalsIgnoreCase(this.dNE3s) || "signal".equalsIgnoreCase(this.dNE3s)) {
                    HashMap map = new HashMap();
                    map.put(GAUtil.EVENT, mapGbFHS2);
                    net.one97.paytm.notification.MY3jR.eszJ2B0a().zDWsfFRp(GAUtil.KEY_CUSTOM_EVENT, map, this.dNE3s);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class ECK8f implements Runnable {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public ECK8f(String str, Context context) {
            this.njNibPNp = str;
            this.vo5p9AUA = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                map.put("screenName", this.njNibPNp);
                map.put("appLanguage", LNd998w.oFBLnx7(this.vo5p9AUA));
                LNd998w.hOK23P5(this.vo5p9AUA, map);
                LNd998w.fDw2PHn(map, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, true, false, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class EY5bX implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ CJRHomePageItem vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ Context zYD7SXW6;

        public EY5bX(int i10, CJRHomePageItem cJRHomePageItem, String str, Context context, String str2) {
            this.njNibPNp = i10;
            this.vo5p9AUA = cJRHomePageItem;
            this.gmzPK = str;
            this.zYD7SXW6 = context;
            this.xINpNt2d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            String str2;
            try {
                String str3 = "slot_" + (this.njNibPNp + 1) + "_" + (this.vo5p9AUA.getWidgetPosition() + 1);
                String str4 = "";
                if (this.vo5p9AUA.getParentItem() != null) {
                    str2 = this.gmzPK + this.vo5p9AUA.getParentItem();
                    if (!TextUtils.isEmpty(this.vo5p9AUA.getLayoutType())) {
                        str2 = str2 + "_" + this.vo5p9AUA.getLayoutType();
                    }
                } else {
                    if (TextUtils.isEmpty(this.vo5p9AUA.getLayoutType())) {
                        str = this.gmzPK;
                    } else {
                        str = this.gmzPK + this.vo5p9AUA.getLayoutType();
                    }
                    str2 = str;
                }
                String str5 = str2;
                if (this.vo5p9AUA.getDisplaymetadata() != null && this.vo5p9AUA.getDisplaymetadata().getMmetadata() != null) {
                    str4 = "ads";
                }
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("screenName", LNd998w.u4hrVG5i(this.gmzPK), LNd998w.gA0EO, this.vo5p9AUA.getLayoutType(), Ac.RFQ3AA8.GTM_KEY_DESTINATION_URL, this.vo5p9AUA.getURL(), GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6), LNd998w.eLbhX59K, "", "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.jdF33N, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.oyaOvpOs, this.vo5p9AUA.getmContainerInstanceID(), "id", this.vo5p9AUA.getItemID(), "name", str5, LNd998w.nyeBEo, net.one97.paytm.utils.UvR31Td.zPJpxWz(this.vo5p9AUA), "position", str3, "type", str4)))));
                Map<String, Object> sourceInfo = this.vo5p9AUA.getSourceInfo();
                if (sourceInfo != null) {
                    mapAXYSYCVY.put(Ac.RFQ3AA8.BANNER_HIT_CONTAINER_ID, sourceInfo.get(p497q7.SFMiYa.SOURCE_CONTAINER_ID_KEY));
                    mapAXYSYCVY.put(Ac.RFQ3AA8.BANNER_HIT_CONTAINER_INSTANCE_ID, sourceInfo.get(p497q7.SFMiYa.SOURCE_CONTAINER_INSTANCE_ID_KEY));
                }
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                if (!TextUtils.isEmpty(this.xINpNt2d)) {
                    mapAXYSYCVY.put("VERTICAL_NAME".toLowerCase(), this.xINpNt2d);
                }
                LNd998w.hOK23P5(this.zYD7SXW6, mapAXYSYCVY);
                LNd998w.fDw2PHn(mapAXYSYCVY, "promotion_click", LNd998w.wtGiK9b, true, false, false);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class FsJiNjAN implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ Context zYD7SXW6;

        public FsJiNjAN(String str, String str2, String str3, Context context, String str4) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = context;
            this.xINpNt2d = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_category", this.njNibPNp);
                }
                if (!TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_action", this.vo5p9AUA);
                }
                if (!TextUtils.isEmpty(this.gmzPK)) {
                    map.put("screenName", this.gmzPK);
                }
                String strGOqrBax = p497q7.LNd998w.gOqrBax(this.zYD7SXW6);
                if (!TextUtils.isEmpty(strGOqrBax)) {
                    map.put("user_id", strGOqrBax);
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6));
                }
                if (!TextUtils.isEmpty(this.xINpNt2d)) {
                    map.put("event_label", this.xINpNt2d);
                }
                map.put("VERTICAL_NAME".toLowerCase(), Ac.RFQ3AA8.POSTPAID_PREPAID_VERTICLE_NAME);
                map.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class FtRxP0tp implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public FtRxP0tp(String str, Context context, String str2, String str3, String str4) {
            this.njNibPNp = str;
            this.vo5p9AUA = context;
            this.gmzPK = str2;
            this.zYD7SXW6 = str3;
            this.xINpNt2d = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, LNd998w.eImdmIyv, "screenName", LNd998w.u4hrVG5i(this.njNibPNp), GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.vo5p9AUA), LNd998w.eLbhX59K, this.gmzPK, "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.mK94T, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("internal_promotion_name", this.zYD7SXW6, "internal_promotion_creative", this.xINpNt2d)))));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.vo5p9AUA));
                LNd998w.hOK23P5(this.vo5p9AUA, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, "promotionImpression", true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class GMtmhHQ implements Runnable {
        public final /* synthetic */ CJRHomePageItem gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ CJROrderSummaryProductDetail zYD7SXW6;

        public GMtmhHQ(Context context, String str, CJRHomePageItem cJRHomePageItem, CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
            this.njNibPNp = context;
            this.vo5p9AUA = str;
            this.gmzPK = cJRHomePageItem;
            this.zYD7SXW6 = cJROrderSummaryProductDetail;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, SFConstants.CLICK, "eventName", LNd998w.c1pvtY, "screenName", "/summary", "VERTICAL_NAME", "", GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.njNibPNp), "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("currencyCode", "INR", SFConstants.CLICK, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("actionField", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("list", this.vo5p9AUA), p497q7.SFMiYa.UTILITY_KEY_PRODUCTS, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(LNd998w.yRhi0ouT(this.gmzPK, this.zYD7SXW6)))));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.njNibPNp));
                LNd998w.hOK23P5(this.njNibPNp, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, GAUtil.EVENT_PRODUCT_CLICK, true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class GU39Hcg implements Runnable {
        public final /* synthetic */ CJROrderSummary njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public GU39Hcg(CJROrderSummary cJROrderSummary, Context context) {
            this.njNibPNp = cJROrderSummary;
            this.vo5p9AUA = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                CJROrderSummary cJROrderSummary = this.njNibPNp;
                if (cJROrderSummary != null) {
                    CJROrderSummaryProductDetail productDetail = cJROrderSummary.getOrderedCartList().get(0).getProductDetail();
                    Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, "order_pg_cd", "dimension2", this.njNibPNp.getPaymentMethodForGA());
                    if (productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) && !productDetail.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TICKETS) && !productDetail.getVertical().equalsIgnoreCase("Wallet")) {
                        mapAXYSYCVY.put("dimension3", this.njNibPNp.getShippingAndBillingAddressForGA());
                    }
                    mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.vo5p9AUA));
                    LNd998w.hOK23P5(this.vo5p9AUA, mapAXYSYCVY);
                    LNd998w.wzitIAJ8(mapAXYSYCVY, "order_summary", true);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class Gyx10a implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ CJRHomePageItem vo5p9AUA;

        public Gyx10a(Context context, CJRHomePageItem cJRHomePageItem, String str) {
            this.njNibPNp = context;
            this.vo5p9AUA = cJRHomePageItem;
            this.gmzPK = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            CJRHomePageItem cJRHomePageItem;
            if (this.njNibPNp == null || (cJRHomePageItem = this.vo5p9AUA) == null) {
                return;
            }
            try {
                String utmCampaign = cJRHomePageItem.getUtmCampaign();
                String utmMedium = this.vo5p9AUA.getUtmMedium();
                String utmSource = this.vo5p9AUA.getUtmSource();
                String utmTerm = this.vo5p9AUA.getUtmTerm();
                String utmContent = this.vo5p9AUA.getUtmContent();
                if (this.vo5p9AUA.isDeepLinking()) {
                    if (utmCampaign == null && utmMedium == null && utmSource == null && utmTerm == null && utmContent == null) {
                        return;
                    }
                    HashMap map = new HashMap();
                    map.put(GAUtil.EVENT, "deepLinkOpen");
                    map.put("screenName", this.gmzPK);
                    if (utmCampaign != null) {
                        map.put(LNd998w.egsKh, utmCampaign);
                    }
                    if (utmMedium != null) {
                        map.put(LNd998w.ceTXybVl, utmMedium);
                    }
                    if (utmSource != null) {
                        map.put(LNd998w.d3penA, utmSource);
                    }
                    if (utmTerm != null) {
                        map.put(LNd998w.f4bPf, utmTerm);
                    }
                    if (utmContent != null) {
                        map.put(LNd998w.myMyVU, utmContent);
                    }
                    map.put("appLanguage", LNd998w.oFBLnx7(this.njNibPNp));
                    LNd998w.hOK23P5(this.njNibPNp, map);
                    LNd998w.wzitIAJ8(map, "deepLinkOpen", false);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class H8UuVVi implements Runnable {
        public final /* synthetic */ String dNE3s;
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ Map pz7TsV;
        public final /* synthetic */ List vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ int xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public H8UuVVi(Context context, List list, String str, String str2, int i10, String str3, String str4, Map map, String str5) {
            this.njNibPNp = context;
            this.vo5p9AUA = list;
            this.gmzPK = str;
            this.zYD7SXW6 = str2;
            this.xINpNt2d = i10;
            this.fdmP9GD = str3;
            this.vskcqLTQ = str4;
            this.pz7TsV = map;
            this.dNE3s = str5;
        }

        @Override // java.lang.Runnable
        public void run() {
            List list;
            try {
                if (this.njNibPNp != null && (list = this.vo5p9AUA) != null) {
                    Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, LNd998w.zPJpxWz, "screenName", this.dNE3s, "VERTICAL_NAME", "marketplace", GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.njNibPNp), pJAFbdR.zrfVtWOwGSONv, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("currencyCode", "INR", "impressions", LNd998w.pXVfQS(list, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, null, false, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV)));
                    mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.njNibPNp));
                    LNd998w.hOK23P5(this.njNibPNp, mapAXYSYCVY);
                    LNd998w.wzitIAJ8(mapAXYSYCVY, GAUtil.EVENT_PRODUCT_IMPRESSION, true);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class HicDZW implements Runnable {
        public final /* synthetic */ CJRHomePageItem gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public HicDZW(int i10, String str, CJRHomePageItem cJRHomePageItem, String str2, Context context) {
            this.njNibPNp = i10;
            this.vo5p9AUA = str;
            this.gmzPK = cJRHomePageItem;
            this.zYD7SXW6 = str2;
            this.xINpNt2d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String str = "slot" + (this.njNibPNp + 1);
                String str2 = this.vo5p9AUA + this.gmzPK.getParentItem();
                String strU4hrVG5i = LNd998w.u4hrVG5i(this.vo5p9AUA);
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, LNd998w.eImdmIyv, "screenName", strU4hrVG5i, LNd998w.gA0EO, this.zYD7SXW6, Ac.RFQ3AA8.GTM_KEY_DESTINATION_URL, this.gmzPK.getURL(), GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.xINpNt2d), LNd998w.eLbhX59K, "", LNd998w.fk0tr, (this.gmzPK.getWidgetPosition() + 1) + "", "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.mK94T, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.oyaOvpOs, this.gmzPK.getmContainerInstanceID(), "id", this.gmzPK.getItemID(), "name", str2, LNd998w.nyeBEo, this.gmzPK.getName(), "position", str)))));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.xINpNt2d));
                LNd998w.hOK23P5(this.xINpNt2d, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, "promotionImpression", true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class I1KGSb0S implements Runnable {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ CJRGridProduct njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ CJRItem xINpNt2d;
        public final /* synthetic */ int zYD7SXW6;

        public I1KGSb0S(CJRGridProduct cJRGridProduct, String str, Context context, int i10, CJRItem cJRItem, String str2) {
            this.njNibPNp = cJRGridProduct;
            this.vo5p9AUA = str;
            this.gmzPK = context;
            this.zYD7SXW6 = i10;
            this.xINpNt2d = cJRItem;
            this.fdmP9GD = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.njNibPNp != null) {
                    Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, SFConstants.CLICK, "eventName", "addToCart", "screenName", this.vo5p9AUA, GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.gmzPK), LNd998w.eLbhX59K, "", "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("currencyCode", "INR", "add", LNd998w.cNOKsX(this.njNibPNp, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD)));
                    LNd998w.hOK23P5(this.gmzPK, mapAXYSYCVY);
                    LNd998w.wzitIAJ8(mapAXYSYCVY, "addToCart", true);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class IJQvNt implements Runnable {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ Map njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public IJQvNt(Map map, String str, Context context, String str2, String str3, String str4) {
            this.njNibPNp = map;
            this.vo5p9AUA = str;
            this.gmzPK = context;
            this.zYD7SXW6 = str2;
            this.xINpNt2d = str3;
            this.fdmP9GD = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                map.put(LNd998w.eLbhX59K, LNd998w.m7KrVcu);
                Map map2 = this.njNibPNp;
                if (map2 != null) {
                    map.putAll(map2);
                }
                map.put("screenName", this.vo5p9AUA);
                map.put(GAUtil.CUSTOMER_ID, LNd998w.oqgjooY(this.gmzPK, this.zYD7SXW6));
                map.put("appLanguage", LNd998w.oFBLnx7(this.gmzPK));
                map.put("aid", this.xINpNt2d);
                LNd998w.hOK23P5(this.gmzPK, map);
                String str = this.fdmP9GD;
                LNd998w.fDw2PHn(map, str, str, true, str.equalsIgnoreCase("custom_event"), false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class IMpOqqn implements Runnable {
        public final /* synthetic */ Context fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ CJROrderSummary njNibPNp;
        public final /* synthetic */ String pz7TsV;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ CJRParcelTrackingInfo vskcqLTQ;
        public final /* synthetic */ long xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public IMpOqqn(CJROrderSummary cJROrderSummary, boolean z10, String str, String str2, long j10, Context context, CJRParcelTrackingInfo cJRParcelTrackingInfo, String str3) {
            this.njNibPNp = cJROrderSummary;
            this.vo5p9AUA = z10;
            this.gmzPK = str;
            this.zYD7SXW6 = str2;
            this.xINpNt2d = j10;
            this.fdmP9GD = context;
            this.vskcqLTQ = cJRParcelTrackingInfo;
            this.pz7TsV = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.njNibPNp != null) {
                    String strZgyCN88q = this.vo5p9AUA ? this.gmzPK : LNd998w.zgyCN88q(this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
                    HashMap map = new HashMap();
                    map.put(GAUtil.EVENT, UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
                    map.put("screenName", "/summary");
                    map.put(LNd998w.eLbhX59K, strZgyCN88q);
                    LNd998w.fIz14cTt(map, this.fdmP9GD);
                    map.put("ecommerce", LNd998w.qCP0O(this.njNibPNp, this.vskcqLTQ, this.pz7TsV));
                    map.put("appLanguage", LNd998w.oFBLnx7(this.fdmP9GD));
                    LNd998w.wzitIAJ8(map, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, true);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class ItX6BnZf implements Runnable {
        public final /* synthetic */ HashMap fdmP9GD;
        public final /* synthetic */ CJRHomePageItem gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public ItX6BnZf(int i10, String str, CJRHomePageItem cJRHomePageItem, String str2, Context context, HashMap map) {
            this.njNibPNp = i10;
            this.vo5p9AUA = str;
            this.gmzPK = cJRHomePageItem;
            this.zYD7SXW6 = str2;
            this.xINpNt2d = context;
            this.fdmP9GD = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = "Similar Products";
            try {
                int i10 = this.njNibPNp + 1;
                String str2 = this.vo5p9AUA;
                if (!this.gmzPK.getParentItem().contains("Similar Products") || !this.zYD7SXW6.equalsIgnoreCase("PDP")) {
                    if (this.gmzPK.getSource() != null) {
                        str = str2 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + this.gmzPK.getParentItem() + "/" + this.gmzPK.getSource();
                    } else {
                        str = str2 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + this.gmzPK.getParentItem();
                    }
                }
                String str3 = str;
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, SFConstants.CLICK, "screenName", this.zYD7SXW6, "eventName", LNd998w.c1pvtY, LNd998w.eLbhX59K, "", GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.xINpNt2d), "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("currencyCode", "INR", SFConstants.CLICK, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("actionField", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("list", str3), p497q7.SFMiYa.UTILITY_KEY_PRODUCTS, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(LNd998w.zlPyDfl(this.fdmP9GD, this.gmzPK, str3, i10, "", "")))));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.xINpNt2d));
                LNd998w.hOK23P5(this.xINpNt2d, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, GAUtil.EVENT_PRODUCT_CLICK, true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class JQAVH implements Runnable {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Boolean pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ Context xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public JQAVH(String str, String str2, String str3, String str4, Context context, String str5, String str6, Boolean bool) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = str4;
            this.xINpNt2d = context;
            this.fdmP9GD = str5;
            this.vskcqLTQ = str6;
            this.pz7TsV = bool;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                if (TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_category", "");
                } else {
                    map.put("event_category", this.njNibPNp);
                }
                if (TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_action", "");
                } else {
                    map.put("event_action", this.vo5p9AUA);
                }
                if (TextUtils.isEmpty(this.gmzPK)) {
                    map.put("event_label", "");
                } else {
                    map.put("event_label", this.gmzPK);
                }
                if (TextUtils.isEmpty(this.zYD7SXW6)) {
                    map.put("event_value", 0);
                } else {
                    map.put("event_value", this.zYD7SXW6);
                }
                if (!TextUtils.isEmpty(LNd998w.akPTh9t(this.xINpNt2d))) {
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.xINpNt2d));
                }
                if (!TextUtils.isEmpty(this.fdmP9GD)) {
                    map.put("screenName", this.fdmP9GD);
                }
                if (!TextUtils.isEmpty(this.vskcqLTQ)) {
                    map.put("VERTICAL_NAME".toLowerCase(), this.vskcqLTQ);
                }
                if (this.njNibPNp.equalsIgnoreCase(Ac.RFQ3AA8.GTM_KEY_LEFT_NAV_EVENT_CATEGORY)) {
                    GTMLoader.pGHyP().smw6jwGK();
                }
                Boolean bool = this.pz7TsV;
                if (bool != null) {
                    map.put("is_dark", bool);
                }
                map.put("appLanguage", LNd998w.oFBLnx7(this.xINpNt2d));
                LNd998w.hOK23P5(this.xINpNt2d, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class Jg4Z0Io9 implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ Map njNibPNp;
        public final /* synthetic */ CJRItem vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        public Jg4Z0Io9(Map map, CJRItem cJRItem, Context context, String str) {
            this.njNibPNp = map;
            this.vo5p9AUA = cJRItem;
            this.gmzPK = context;
            this.zYD7SXW6 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.njNibPNp.put(LNd998w.sgXstV, this.vo5p9AUA.getName());
                this.njNibPNp.put("screenName", "/" + this.vo5p9AUA.getName().toLowerCase());
                if (!TextUtils.isEmpty(LNd998w.akPTh9t(this.gmzPK))) {
                    this.njNibPNp.put("user_id", LNd998w.akPTh9t(this.gmzPK));
                }
                LNd998w.jwHWK(this.zYD7SXW6, this.njNibPNp, this.gmzPK);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class JmXmcSi implements Runnable {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ CJRHomePageItem xINpNt2d;
        public final /* synthetic */ Context zYD7SXW6;

        public JmXmcSi(String str, String str2, String str3, Context context, CJRHomePageItem cJRHomePageItem, String str4, String str5) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = context;
            this.xINpNt2d = cJRHomePageItem;
            this.fdmP9GD = str4;
            this.vskcqLTQ = str5;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                new StringBuilder(this.njNibPNp);
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("screenName", LNd998w.u4hrVG5i(this.njNibPNp), Ac.RFQ3AA8.GTM_KEY_DESTINATION_URL, this.gmzPK, GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6), LNd998w.eLbhX59K, this.vo5p9AUA, "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.jdF33N, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.oyaOvpOs, this.xINpNt2d.getmContainerInstanceID(), "id", this.xINpNt2d.getItemID(), "name", this.fdmP9GD, Item.KEY_TAG, this.xINpNt2d.getLayoutParam() != null ? this.xINpNt2d.getLayoutParam().getLabel() : "", LNd998w.nyeBEo, net.one97.paytm.utils.UvR31Td.zPJpxWz(this.xINpNt2d), "position", this.vskcqLTQ)))));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, mapAXYSYCVY);
                if (!TextUtils.isEmpty(this.fdmP9GD) && this.fdmP9GD.contains("category")) {
                    LNd998w.fDw2PHn(mapAXYSYCVY, "promotion_click", LNd998w.wtGiK9b, true, false, false);
                } else if (TextUtils.isEmpty(this.fdmP9GD) || !this.fdmP9GD.contains("wallet")) {
                    LNd998w.fDw2PHn(mapAXYSYCVY, "promotion_click", LNd998w.wtGiK9b, true, false, false);
                } else {
                    mapAXYSYCVY.put(LNd998w.eLbhX59K, "blue_strip");
                    LNd998w.fDw2PHn(mapAXYSYCVY, "promotion_click", LNd998w.wtGiK9b, true, false, false);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class KpPYc30 implements Runnable {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public KpPYc30(String str, String str2, String str3, String str4, Context context, String str5) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = str4;
            this.xINpNt2d = context;
            this.fdmP9GD = str5;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("screenName", LNd998w.u4hrVG5i(this.njNibPNp), "event_category", this.gmzPK, "storefront_ui_type", this.zYD7SXW6, LNd998w.gA0EO, null, Ac.RFQ3AA8.GTM_KEY_DESTINATION_URL, null, GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.xINpNt2d), LNd998w.eLbhX59K, this.fdmP9GD, "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.jdF33N, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.oyaOvpOs, null, "id", null, LNd998w.nyeBEo, this.vo5p9AUA, "position", null)))));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.xINpNt2d));
                LNd998w.hOK23P5(this.xINpNt2d, mapAXYSYCVY);
                LNd998w.fDw2PHn(mapAXYSYCVY, "promotion_click", LNd998w.wtGiK9b, true, false, false);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class Kuh1mAB7 implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context zYD7SXW6;

        public Kuh1mAB7(String str, String str2, String str3, Context context) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                map.put("event_category", this.njNibPNp + " (new)");
                map.put(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_BUSINESS_SUB_VERTICAL, this.njNibPNp + " (new)");
                if (!TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_action", this.vo5p9AUA);
                }
                map.put("screenName", this.gmzPK);
                String strGOqrBax = p497q7.LNd998w.gOqrBax(this.zYD7SXW6);
                if (!TextUtils.isEmpty(strGOqrBax)) {
                    map.put("user_id", strGOqrBax);
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6));
                }
                map.put("VERTICAL_NAME".toLowerCase(), Ac.RFQ3AA8.POSTPAID_PREPAID_VERTICLE_NAME);
                map.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.gtm.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class RunnableC1628LNd998w implements Runnable {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public RunnableC1628LNd998w(String str, Context context) {
            this.njNibPNp = str;
            this.vo5p9AUA = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, this.njNibPNp);
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.vo5p9AUA));
                LNd998w.hOK23P5(this.vo5p9AUA, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, this.njNibPNp, true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class LksRT6 implements Runnable {
        public final /* synthetic */ Context fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public LksRT6(boolean z10, boolean z11, String str, String str2, String str3, Context context) {
            this.njNibPNp = z10;
            this.vo5p9AUA = z11;
            this.gmzPK = str;
            this.zYD7SXW6 = str2;
            this.xINpNt2d = str3;
            this.fdmP9GD = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_MESSAGE_DISPLAYED, Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_MESSAGE_TYPE, this.njNibPNp ? "operator_specific" : "general", Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_DISPLAY_TYPE, this.vo5p9AUA ? "popup" : "non_popup", LNd998w.sgXstV, this.gmzPK, Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_SERVICE_TYPE, this.zYD7SXW6, "recharge_utilities_message_text", this.xINpNt2d);
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.fdmP9GD));
                LNd998w.hOK23P5(this.fdmP9GD, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_MESSAGE_DISPLAYED, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class Lx1jI implements Runnable {
        public final /* synthetic */ String dNE3s;
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String i2VlO;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Context pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public Lx1jI(String str, String str2, String str3, String str4, String str5, String str6, String str7, Context context, String str8, String str9) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = str4;
            this.xINpNt2d = str5;
            this.fdmP9GD = str6;
            this.vskcqLTQ = str7;
            this.pz7TsV = context;
            this.dNE3s = str8;
            this.i2VlO = str9;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                if (TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_category", "");
                } else {
                    map.put("event_category", this.njNibPNp);
                }
                if (TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_action", "");
                } else {
                    map.put("event_action", this.vo5p9AUA);
                }
                if (TextUtils.isEmpty(this.gmzPK)) {
                    map.put("event_label", "");
                } else {
                    map.put("event_label", this.gmzPK);
                }
                if (TextUtils.isEmpty(this.zYD7SXW6)) {
                    map.put("event_label2", "");
                } else {
                    map.put("event_label2", this.zYD7SXW6);
                }
                if (TextUtils.isEmpty(this.xINpNt2d)) {
                    map.put("event_label3", "");
                } else {
                    map.put("event_label3", this.xINpNt2d);
                }
                if (TextUtils.isEmpty(this.fdmP9GD)) {
                    map.put(LNd998w.z3luKc, "");
                } else {
                    map.put(LNd998w.z3luKc, this.fdmP9GD);
                }
                if (TextUtils.isEmpty(this.vskcqLTQ)) {
                    map.put("event_value", 0);
                } else {
                    map.put("event_value", this.vskcqLTQ);
                }
                if (!TextUtils.isEmpty(LNd998w.akPTh9t(this.pz7TsV))) {
                    map.put("user_id", LNd998w.akPTh9t(this.pz7TsV));
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.pz7TsV));
                }
                if (!TextUtils.isEmpty(this.dNE3s)) {
                    map.put("screenName", this.dNE3s);
                }
                if (!TextUtils.isEmpty(this.i2VlO)) {
                    map.put("VERTICAL_NAME".toLowerCase(), this.i2VlO);
                }
                map.put("appLanguage", LNd998w.oFBLnx7(this.pz7TsV));
                LNd998w.hOK23P5(this.pz7TsV, map);
                LNd998w.g6RGH0(map, GAUtil.KEY_CUSTOM_EVENT, true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class MY3jR implements Runnable {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ ArrayList gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ Context xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public MY3jR(String str, String str2, ArrayList arrayList, String str3, Context context, String str4, String str5) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = arrayList;
            this.zYD7SXW6 = str3;
            this.xINpNt2d = context;
            this.fdmP9GD = str4;
            this.vskcqLTQ = str5;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                if (TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_category", "");
                } else {
                    map.put("event_category", this.njNibPNp);
                }
                if (TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_action", "");
                } else {
                    map.put("event_action", this.vo5p9AUA);
                }
                ArrayList arrayList = this.gmzPK;
                if (arrayList == null || arrayList.size() <= 0) {
                    map.put("event_label", "");
                } else {
                    int i10 = 1;
                    for (String str : this.gmzPK) {
                        map.put("event_label" + (i10 == 1 ? "" : i10 + ""), str);
                        i10++;
                    }
                }
                if (TextUtils.isEmpty(this.zYD7SXW6)) {
                    map.put("event_value", 0);
                } else {
                    map.put("event_value", this.zYD7SXW6);
                }
                if (!TextUtils.isEmpty(LNd998w.akPTh9t(this.xINpNt2d))) {
                    map.put("user_id", LNd998w.akPTh9t(this.xINpNt2d));
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.xINpNt2d));
                }
                if (!TextUtils.isEmpty(this.fdmP9GD)) {
                    map.put("screenName", this.fdmP9GD);
                }
                if (!TextUtils.isEmpty(this.vskcqLTQ)) {
                    map.put("VERTICAL_NAME".toLowerCase(), this.vskcqLTQ);
                }
                map.put("appLanguage", LNd998w.oFBLnx7(this.xINpNt2d));
                LNd998w.hOK23P5(this.xINpNt2d, map);
                LNd998w.fDw2PHn(map, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, true, false, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class N1vNRFSd implements Runnable {
        public final /* synthetic */ CJRHomePageItem gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ Context zYD7SXW6;

        public N1vNRFSd(int i10, String str, CJRHomePageItem cJRHomePageItem, Context context, String str2) {
            this.njNibPNp = i10;
            this.vo5p9AUA = str;
            this.gmzPK = cJRHomePageItem;
            this.zYD7SXW6 = context;
            this.xINpNt2d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String str = "slot" + (this.njNibPNp + 1);
                String str2 = this.vo5p9AUA;
                if (!TextUtils.isEmpty(this.gmzPK.getParentItem())) {
                    str2 = str2 + this.gmzPK.getParentItem();
                }
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, LNd998w.eImdmIyv, "screenName", LNd998w.u4hrVG5i(this.vo5p9AUA), Ac.RFQ3AA8.GTM_KEY_DESTINATION_URL, this.gmzPK.getURL(), GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6), LNd998w.eLbhX59K, this.xINpNt2d, "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.mK94T, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.oyaOvpOs, this.gmzPK.getmContainerInstanceID(), "id", this.gmzPK.getItemID(), "name", str2, LNd998w.nyeBEo, this.gmzPK.getName(), "position", str)))));
                Map<String, Object> sourceInfo = this.gmzPK.getSourceInfo();
                if (sourceInfo != null) {
                    mapAXYSYCVY.put(Ac.RFQ3AA8.BANNER_HIT_CONTAINER_ID, sourceInfo.get(p497q7.SFMiYa.SOURCE_CONTAINER_ID_KEY));
                    mapAXYSYCVY.put(Ac.RFQ3AA8.BANNER_HIT_CONTAINER_INSTANCE_ID, sourceInfo.get(p497q7.SFMiYa.SOURCE_CONTAINER_INSTANCE_ID_KEY));
                }
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, "promotionImpression", true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class NUIvmoc implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ CJROrderSummary njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ Context xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public NUIvmoc(CJROrderSummary cJROrderSummary, boolean z10, String str, String str2, Context context) {
            this.njNibPNp = cJROrderSummary;
            this.vo5p9AUA = z10;
            this.gmzPK = str;
            this.zYD7SXW6 = str2;
            this.xINpNt2d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            try {
                CJROrderSummary cJROrderSummary = this.njNibPNp;
                if (cJROrderSummary == null) {
                    return;
                }
                if (this.vo5p9AUA) {
                    str = "ty_screen_" + this.gmzPK;
                } else {
                    long categoryId = cJROrderSummary.getOrderedCartList().get(0).getProductDetail().getCategoryId();
                    Long.toString(categoryId);
                    if (this.gmzPK.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TICKETS)) {
                        str = "ty_screen_bus";
                    } else if (this.gmzPK.equalsIgnoreCase("Wallet")) {
                        str = "ty_screen_wall";
                    } else if (LNd998w.k1RnCK1W(this.zYD7SXW6, this.gmzPK)) {
                        String strPGHyP = LNd998w.pGHyP(this.zYD7SXW6, categoryId, this.gmzPK);
                        if (TextUtils.isEmpty(strPGHyP)) {
                            str = "ty_screen_rech";
                        } else {
                            str = "ty_screen_" + strPGHyP;
                        }
                    } else {
                        str = "ty_screen_mp";
                    }
                }
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str)) {
                    return;
                }
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("transaction_revenue", String.valueOf(this.njNibPNp.getGrandTotal()), LNd998w.z3luKc, this.njNibPNp.getId());
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.xINpNt2d));
                LNd998w.hOK23P5(this.xINpNt2d, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, str, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class O0DWnU implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ List njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        public O0DWnU(List list, String str, Context context, String str2) {
            this.njNibPNp = list;
            this.vo5p9AUA = str;
            this.gmzPK = context;
            this.zYD7SXW6 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                List list = this.njNibPNp;
                if (list != null && !list.isEmpty() && !((Map) this.njNibPNp.get(0)).isEmpty() && ((Map) this.njNibPNp.get(0)).containsKey("name")) {
                    String str = (String) ((Map) this.njNibPNp.get(0)).get("name");
                    if (!TextUtils.isEmpty(str) && !str.contains("/-")) {
                        ((Map) this.njNibPNp.get(0)).put("name", "/-" + str);
                    }
                }
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, LNd998w.eImdmIyv, "screenName", this.vo5p9AUA, GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.gmzPK), "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.mK94T, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, this.njNibPNp)));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.gmzPK));
                if (!TextUtils.isEmpty(this.zYD7SXW6)) {
                    mapAXYSYCVY.put(LNd998w.eLbhX59K, this.zYD7SXW6);
                }
                LNd998w.hOK23P5(this.gmzPK, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, "promotionImpression", true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class O5Z56VT6 implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ Map vo5p9AUA;

        public O5Z56VT6(Context context, Map map, String str) {
            this.njNibPNp = context;
            this.vo5p9AUA = map;
            this.gmzPK = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp == null) {
                return;
            }
            try {
                Map map = this.vo5p9AUA;
                if (map != null && map.size() > 0) {
                    LNd998w.hOK23P5(this.njNibPNp, this.vo5p9AUA);
                }
                LNd998w.wzitIAJ8(this.vo5p9AUA, this.gmzPK, true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class PGzD6265 implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public PGzD6265(String str, String str2, String str3, String str4, Context context) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = str4;
            this.xINpNt2d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, this.njNibPNp, "screenName", this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.xINpNt2d));
                LNd998w.hOK23P5(this.xINpNt2d, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, this.njNibPNp, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class PNhZ1c implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Map vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        public PNhZ1c(String str, Map map, Context context, String str2) {
            this.njNibPNp = str;
            this.vo5p9AUA = map;
            this.gmzPK = context;
            this.zYD7SXW6 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("screenName", LNd998w.u4hrVG5i(this.njNibPNp), GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.gmzPK), LNd998w.eLbhX59K, this.zYD7SXW6, LNd998w.fk0tr, "", "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.jdF33N, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("internal_promotion_name", this.vo5p9AUA.get("name"), "internal_promotion_creative", this.vo5p9AUA.get(LNd998w.nyeBEo), "response", this.vo5p9AUA.get("response"))))));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.gmzPK));
                LNd998w.hOK23P5(this.gmzPK, mapAXYSYCVY);
                LNd998w.fDw2PHn(mapAXYSYCVY, "promotion_click", LNd998w.wtGiK9b, true, false, false);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class Q5YIo implements Runnable {
        public final /* synthetic */ Map njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public Q5YIo(Map map, Context context) {
            this.njNibPNp = map;
            this.vo5p9AUA = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                Map map2 = this.njNibPNp;
                if (map2 != null) {
                    map.putAll(map2);
                }
                map.put(LNd998w.eLbhX59K, Ac.RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME);
                LNd998w.hOK23P5(this.vo5p9AUA, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, GAUtil.KEY_CUSTOM_EVENT, true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class QChIE25g implements Runnable {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ ArrayList gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ Context xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public QChIE25g(String str, String str2, ArrayList arrayList, String str3, Context context, String str4, String str5) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = arrayList;
            this.zYD7SXW6 = str3;
            this.xINpNt2d = context;
            this.fdmP9GD = str4;
            this.vskcqLTQ = str5;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                if (TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_category", "");
                } else {
                    map.put("event_category", this.njNibPNp);
                }
                if (TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_action", "");
                } else {
                    map.put("event_action", this.vo5p9AUA);
                }
                ArrayList arrayList = this.gmzPK;
                if (arrayList == null || arrayList.size() <= 0) {
                    map.put("event_label", "");
                } else {
                    int i10 = 1;
                    for (String str : this.gmzPK) {
                        map.put("event_label" + (i10 == 1 ? "" : i10 + ""), str);
                        i10++;
                    }
                }
                if (TextUtils.isEmpty(this.zYD7SXW6)) {
                    map.put("event_value", 0);
                } else {
                    map.put("event_value", this.zYD7SXW6);
                }
                if (!TextUtils.isEmpty(LNd998w.akPTh9t(this.xINpNt2d))) {
                    map.put("user_id", LNd998w.akPTh9t(this.xINpNt2d));
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.xINpNt2d));
                }
                if (!TextUtils.isEmpty(this.fdmP9GD)) {
                    map.put("screenName", this.fdmP9GD);
                }
                if (!TextUtils.isEmpty(this.vskcqLTQ)) {
                    map.put("VERTICAL_NAME".toLowerCase(), this.vskcqLTQ);
                }
                map.put("appLanguage", LNd998w.oFBLnx7(this.xINpNt2d));
                LNd998w.hOK23P5(this.xINpNt2d, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class QLaNltKD implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Map vo5p9AUA;
        public final /* synthetic */ boolean xINpNt2d;
        public final /* synthetic */ int zYD7SXW6;

        public QLaNltKD(String str, Map map, Context context, int i10, boolean z10) {
            this.njNibPNp = str;
            this.vo5p9AUA = map;
            this.gmzPK = context;
            this.zYD7SXW6 = i10;
            this.xINpNt2d = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (LNd998w.c1pvtY.endsWith(this.njNibPNp)) {
                    this.vo5p9AUA.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.gmzPK));
                    this.vo5p9AUA.put("appLanguage", LNd998w.oFBLnx7(this.gmzPK));
                    LNd998w.hOK23P5(this.gmzPK, this.vo5p9AUA);
                    LNd998w.wzitIAJ8(this.vo5p9AUA, GAUtil.EVENT_PRODUCT_CLICK, true);
                    return;
                }
                this.vo5p9AUA.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.gmzPK));
                this.vo5p9AUA.put("appLanguage", LNd998w.oFBLnx7(this.gmzPK));
                LNd998w.hOK23P5(this.gmzPK, this.vo5p9AUA);
                LNd998w.bYzRfh(this.vo5p9AUA, this.njNibPNp, true, true, false, this.zYD7SXW6, this.xINpNt2d);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class Qq2TyU2J implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ CJRHomePageItem vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ Context zYD7SXW6;

        public Qq2TyU2J(int i10, CJRHomePageItem cJRHomePageItem, String str, Context context, String str2) {
            this.njNibPNp = i10;
            this.vo5p9AUA = cJRHomePageItem;
            this.gmzPK = str;
            this.zYD7SXW6 = context;
            this.xINpNt2d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            String str2;
            try {
                String str3 = "slot_" + (this.njNibPNp + 1) + "_" + (this.vo5p9AUA.getWidgetPosition() + 1);
                String str4 = "";
                if (this.vo5p9AUA.getParentItem() != null) {
                    str2 = this.gmzPK + this.vo5p9AUA.getParentItem();
                    if (!TextUtils.isEmpty(this.vo5p9AUA.getLayoutType())) {
                        str2 = str2 + "_" + this.vo5p9AUA.getLayoutType();
                    }
                } else {
                    if (TextUtils.isEmpty(this.vo5p9AUA.getLayoutType())) {
                        str = this.gmzPK;
                    } else {
                        str = this.gmzPK + this.vo5p9AUA.getLayoutType();
                    }
                    str2 = str;
                }
                String str5 = str2;
                if (this.vo5p9AUA.getDisplaymetadata() != null && this.vo5p9AUA.getDisplaymetadata().getMmetadata() != null) {
                    str4 = "ads";
                }
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("screenName", LNd998w.u4hrVG5i(this.gmzPK), LNd998w.gA0EO, this.vo5p9AUA.getLayoutType(), Ac.RFQ3AA8.GTM_KEY_DESTINATION_URL, this.vo5p9AUA.getURL(), GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6), LNd998w.eLbhX59K, this.xINpNt2d, "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.jdF33N, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.oyaOvpOs, this.vo5p9AUA.getmContainerInstanceID(), "id", this.vo5p9AUA.getItemID(), "name", str5, LNd998w.nyeBEo, net.one97.paytm.utils.UvR31Td.zPJpxWz(this.vo5p9AUA), "position", str3, "type", str4)))));
                Map<String, Object> sourceInfo = this.vo5p9AUA.getSourceInfo();
                if (sourceInfo != null) {
                    mapAXYSYCVY.put(Ac.RFQ3AA8.BANNER_HIT_CONTAINER_ID, sourceInfo.get(p497q7.SFMiYa.SOURCE_CONTAINER_ID_KEY));
                    mapAXYSYCVY.put(Ac.RFQ3AA8.BANNER_HIT_CONTAINER_INSTANCE_ID, sourceInfo.get(p497q7.SFMiYa.SOURCE_CONTAINER_INSTANCE_ID_KEY));
                }
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, mapAXYSYCVY);
                LNd998w.fDw2PHn(mapAXYSYCVY, "promotion_click", LNd998w.wtGiK9b, true, false, false);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ Context zYD7SXW6;

        public RFQ3AA8(String str, String str2, String str3, Context context, String str4) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = context;
            this.xINpNt2d = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, "screenName", this.gmzPK);
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, mapAXYSYCVY);
                LNd998w.fDw2PHn(mapAXYSYCVY, GAUtil.KEY_CUSTOM_EVENT, this.xINpNt2d, true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class RNKsLmd implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ CJRGridProduct vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ Context zYD7SXW6;

        public RNKsLmd(int i10, CJRGridProduct cJRGridProduct, String str, Context context, String str2) {
            this.njNibPNp = i10;
            this.vo5p9AUA = cJRGridProduct;
            this.gmzPK = str;
            this.zYD7SXW6 = context;
            this.xINpNt2d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int i10 = this.njNibPNp + 1;
                String str = "";
                if (this.vo5p9AUA.getSource() != null) {
                    str = "/" + this.vo5p9AUA.getSource();
                }
                String str2 = str;
                String str3 = this.gmzPK;
                String str4 = LNd998w.c1pvtY;
                String strAkPTh9t = LNd998w.akPTh9t(this.zYD7SXW6);
                String str5 = LNd998w.eLbhX59K;
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("list", str2);
                CJRGridProduct cJRGridProduct = this.vo5p9AUA;
                Map mapAXYSYCVY2 = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, SFConstants.CLICK, "screenName", str3, "eventName", str4, GAUtil.CUSTOMER_ID, strAkPTh9t, str5, "", "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("currencyCode", "INR", SFConstants.CLICK, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("actionField", mapAXYSYCVY, p497q7.SFMiYa.UTILITY_KEY_PRODUCTS, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(LNd998w.dhljW(null, cJRGridProduct, str2, this.xINpNt2d, i10, cJRGridProduct.getAncestorID())))));
                mapAXYSYCVY2.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, mapAXYSYCVY2);
                LNd998w.wzitIAJ8(mapAXYSYCVY2, GAUtil.EVENT_PRODUCT_CLICK, true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class ROakya implements Runnable {
        public final /* synthetic */ Map njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public ROakya(Map map, Context context) {
            this.njNibPNp = map;
            this.vo5p9AUA = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map map = this.njNibPNp;
                if (map != null && map.size() > 0) {
                    LNd998w.hOK23P5(this.vo5p9AUA, this.njNibPNp);
                }
                LNd998w.wzitIAJ8(this.njNibPNp, GAUtil.KEY_CUSTOM_EVENT, true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class RkdvoZ implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ CJRCartProduct njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public RkdvoZ(CJRCartProduct cJRCartProduct, String str, Context context) {
            this.njNibPNp = cJRCartProduct;
            this.vo5p9AUA = str;
            this.gmzPK = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                CJRCartProduct cJRCartProduct = this.njNibPNp;
                if (cJRCartProduct != null) {
                    Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, SFConstants.CLICK, "eventName", "addToCart", "screenName", this.vo5p9AUA, "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("currencyCode", "INR", "add", LNd998w.ajI4U(this.njNibPNp, cJRCartProduct.getCategoryPathForGTM())));
                    mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.gmzPK));
                    LNd998w.hOK23P5(this.gmzPK, mapAXYSYCVY);
                    LNd998w.wzitIAJ8(mapAXYSYCVY, "addToCart", false);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class SFMiYa implements Runnable {
        public final /* synthetic */ ArrayList gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ HashMap vo5p9AUA;

        public SFMiYa(Context context, HashMap map, ArrayList arrayList) {
            this.njNibPNp = context;
            this.vo5p9AUA = map;
            this.gmzPK = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            String strKOOHmYh = LNd998w.kOOHmYh(this.njNibPNp);
            if (!TextUtils.isEmpty(strKOOHmYh)) {
                this.vo5p9AUA.put(Ac.RFQ3AA8.GTM_KEY_GDR_USER_ID, strKOOHmYh);
            }
            int price = 0;
            try {
                Iterator it2 = this.gmzPK.iterator();
                while (it2.hasNext()) {
                    CJROrderSummaryProductDetail productDetail = ((CJROrderedCart) it2.next()).getProductDetail();
                    String name = productDetail.getName();
                    String string = Long.toString(productDetail.getId());
                    String gAkey = productDetail.getGAkey();
                    String string2 = Long.toString(productDetail.getCategoryId());
                    arrayList.add(name);
                    arrayList3.add(string);
                    arrayList2.add(gAkey);
                    arrayList4.add(string2);
                    price += (int) productDetail.getPrice();
                }
            } catch (NumberFormatException e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
            this.vo5p9AUA.put(Ac.RFQ3AA8.GTM_KEY_GDR_PRODUCT_NAME, arrayList);
            this.vo5p9AUA.put(Ac.RFQ3AA8.GTM_KEY_GDR_PRODUCT_ID, arrayList3);
            this.vo5p9AUA.put(Ac.RFQ3AA8.GTM_KEY_GDR_PRODUCT_CATEGORY_NAME, arrayList2);
            this.vo5p9AUA.put(Ac.RFQ3AA8.GTM_KEY_GDR_PRODUCT_CATEGORY_ID, arrayList4);
            this.vo5p9AUA.put(Ac.RFQ3AA8.GTM_KEY_GDR_TOTAL_VALUE, Integer.valueOf(price));
            LNd998w.jwHWK(Ac.RFQ3AA8.GTM_EVENT_GDR_MARKET_PLACE_SUMMARY, this.vo5p9AUA, this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class TPlO3 implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Map njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public TPlO3(Map map, String str, String str2) {
            this.njNibPNp = map;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                map.put(LNd998w.eLbhX59K, LNd998w.m7KrVcu);
                Map map2 = this.njNibPNp;
                if (map2 != null) {
                    map.putAll(map2);
                }
                if (CJRJarvisApplication.getAppContext() != null) {
                    LNd998w.hOK23P5(CJRJarvisApplication.getAppContext(), map);
                }
                LNd998w.fDw2PHn(map, this.vo5p9AUA, this.gmzPK, true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class U080F implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public U080F(boolean z10, String str, Context context, String str2, String str3) {
            this.njNibPNp = z10;
            this.vo5p9AUA = str;
            this.gmzPK = context;
            this.zYD7SXW6 = str2;
            this.xINpNt2d = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp) {
                LNd998w.wsnPLH(Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, this.vo5p9AUA, this.gmzPK);
                LNd998w.xAepMXB("screen_loaded_order_details_" + this.vo5p9AUA, Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, this.gmzPK);
                return;
            }
            if (this.vo5p9AUA.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TICKETS)) {
                LNd998w.wsnPLH(Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, Ac.RFQ3AA8.GTM_VERTICAL_BUS, this.gmzPK);
                LNd998w.xAepMXB(Ac.RFQ3AA8.GTM_EVENT_ORDER_DETAILS_TICKETS, Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, this.gmzPK);
                return;
            }
            if (this.vo5p9AUA.equalsIgnoreCase("Wallet")) {
                LNd998w.wsnPLH(Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, "Wallet", this.gmzPK);
                LNd998w.xAepMXB(cGjUweLtXwkulA.xKi, Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, this.gmzPK);
                return;
            }
            if (!LNd998w.k1RnCK1W(this.zYD7SXW6, this.vo5p9AUA)) {
                if (this.vo5p9AUA.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_HOTELS)) {
                    LNd998w.wsnPLH(Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, Ac.RFQ3AA8.GTM_VERTICAL_HOTEL, this.gmzPK);
                    LNd998w.xAepMXB(Ac.RFQ3AA8.GTM_EVENT_ORDER_DETAILS_HOTELS, Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, this.gmzPK);
                    return;
                }
                return;
            }
            try {
                String str = this.xINpNt2d;
                String strPGHyP = str != null ? LNd998w.pGHyP(this.zYD7SXW6, Long.parseLong(str), this.vo5p9AUA) : null;
                if (strPGHyP == null || TextUtils.isEmpty(strPGHyP)) {
                    LNd998w.wsnPLH(Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, "Recharge", this.gmzPK);
                    LNd998w.oG3PNj(Ac.RFQ3AA8.GTM_EVENT_ORD_DTL_SCREEN_LOADED_ORDER_DETAILS, Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, "VERTICAL_NAME", "recharge", this.gmzPK);
                    return;
                }
                LNd998w.wsnPLH(Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, "Recharge", this.gmzPK);
                LNd998w.xAepMXB("screen_loaded_order_details_" + strPGHyP, Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_DETAIL, this.gmzPK);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class UjGBKKw implements Runnable {
        public final /* synthetic */ Context fdmP9GD;
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ CJRGridProduct njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ CJRItem zYD7SXW6;

        public UjGBKKw(CJRGridProduct cJRGridProduct, String str, int i10, CJRItem cJRItem, String str2, Context context) {
            this.njNibPNp = cJRGridProduct;
            this.vo5p9AUA = str;
            this.gmzPK = i10;
            this.zYD7SXW6 = cJRItem;
            this.xINpNt2d = str2;
            this.fdmP9GD = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                CJRGridProduct cJRGridProduct = this.njNibPNp;
                if (cJRGridProduct != null) {
                    Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, SFConstants.CLICK, "eventName", "removeFromCart", "screenName", this.vo5p9AUA, "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("currencyCode", "INR", "remove", LNd998w.cNOKsX(cJRGridProduct, this.gmzPK, this.zYD7SXW6, this.xINpNt2d)));
                    LNd998w.hOK23P5(this.fdmP9GD, mapAXYSYCVY);
                    LNd998w.wzitIAJ8(mapAXYSYCVY, "removeFromCart", true);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class UvR31Td implements Runnable {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ ArrayList gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Map vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ Context zYD7SXW6;

        public UvR31Td(String str, String str2, ArrayList arrayList, Context context, String str3, String str4, Map map, String str5) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = arrayList;
            this.zYD7SXW6 = context;
            this.xINpNt2d = str3;
            this.fdmP9GD = str4;
            this.vskcqLTQ = map;
            this.pz7TsV = str5;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                if (TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_category", "");
                } else {
                    map.put("event_category", this.njNibPNp);
                }
                if (TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_action", "");
                } else {
                    map.put("event_action", this.vo5p9AUA);
                }
                ArrayList arrayList = this.gmzPK;
                if (arrayList == null || arrayList.size() <= 0) {
                    map.put("event_label", "");
                } else {
                    int i10 = 1;
                    for (String str : this.gmzPK) {
                        map.put("event_label" + (i10 == 1 ? "" : i10 + ""), str);
                        i10++;
                    }
                }
                if (!TextUtils.isEmpty(LNd998w.akPTh9t(this.zYD7SXW6))) {
                    map.put("user_id", LNd998w.akPTh9t(this.zYD7SXW6));
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6));
                }
                if (!TextUtils.isEmpty(this.xINpNt2d)) {
                    map.put("screenName", this.xINpNt2d);
                }
                if (!TextUtils.isEmpty(this.fdmP9GD)) {
                    map.put("VERTICAL_NAME".toLowerCase(), this.fdmP9GD);
                }
                Map map2 = this.vskcqLTQ;
                if (map2 != null && !map2.isEmpty()) {
                    for (Map.Entry entry : this.vskcqLTQ.entrySet()) {
                        map.put((String) entry.getKey(), entry.getValue());
                    }
                }
                map.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, map);
                String str2 = this.pz7TsV;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "0";
                }
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, str2, true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VI3TfJlk implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public VI3TfJlk(Context context, String str, String str2) {
            this.njNibPNp = context;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp == null) {
                return;
            }
            try {
                HashMap map = new HashMap();
                map.put(GAUtil.EVENT, UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
                map.put("screenName", this.vo5p9AUA);
                map.put(LNd998w.eLbhX59K, this.gmzPK);
                map.put(LNd998w.ivfTYNl, p497q7.LNd998w.oyaOvpOs());
                map.put(LNd998w.osx7Pl0E, p497q7.LNd998w.rtsRj());
                LNd998w.hOK23P5(this.njNibPNp, map);
                String strRCZ0V = LNd998w.rCZ0V(this.njNibPNp);
                if (strRCZ0V != null) {
                    map.put("IMEI", Base64.encodeToString(strRCZ0V.getBytes(), 0));
                }
                String strYxejkub = p497q7.LNd998w.yxejkub(this.njNibPNp);
                if (strYxejkub != null) {
                    map.put(LNd998w.dUI84, Base64.encodeToString(strYxejkub.getBytes(), 0));
                }
                if (p497q7.LNd998w.d3penA(this.njNibPNp) != null) {
                    if (!TextUtils.isEmpty(p497q7.LNd998w.gOqrBax(this.njNibPNp))) {
                        map.put(cGjUweLtXwkulA.dQdJziMVejn, p497q7.LNd998w.gOqrBax(this.njNibPNp));
                    }
                    map.put("login_status", "loggedin");
                    String strFk0tr = p497q7.LNd998w.fk0tr(this.njNibPNp);
                    if (strFk0tr != null) {
                        map.put(LNd998w.oZ7qYn, Base64.encodeToString(strFk0tr.getBytes(), 0));
                    }
                    String strBsO5Vo = p497q7.LNd998w.bsO5Vo(this.njNibPNp);
                    if (strBsO5Vo != null) {
                        map.put(LNd998w.rjljd6i, Base64.encodeToString(strBsO5Vo.getBytes(), 0));
                    }
                    if (Zj.GU39Hcg.mTWLV().rtsRj().eImdmIyv(this.njNibPNp.getApplicationContext())) {
                        map.put("upi_status", Boolean.TRUE);
                    } else {
                        map.put("upi_status", Boolean.FALSE);
                    }
                    if (K7.AAnYcst.eszJ2B0a.zDWsfFRp(this.njNibPNp) == 1) {
                        map.put("kyc_status", Boolean.TRUE);
                    } else {
                        map.put("kyc_status", Boolean.FALSE);
                    }
                } else {
                    map.put("login_status", "loggedOut");
                }
                String strELbhX59K = p497q7.BgOcqi.eLbhX59K(this.njNibPNp);
                if (strELbhX59K != null) {
                    map.put("appLanguage", strELbhX59K);
                }
                map.put("appLanguage", LNd998w.oFBLnx7(this.njNibPNp));
                LNd998w.wzitIAJ8(map, CJRConstants.EVENT_OPEN_SCREEN_WITH_DEVICE, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class VVpVRy implements Runnable {
        public final /* synthetic */ String dNE3s;
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String i2VlO;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Context pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public VVpVRy(String str, String str2, String str3, String str4, String str5, String str6, String str7, Context context, String str8, String str9) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = str4;
            this.xINpNt2d = str5;
            this.fdmP9GD = str6;
            this.vskcqLTQ = str7;
            this.pz7TsV = context;
            this.dNE3s = str8;
            this.i2VlO = str9;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                if (TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_category", "");
                } else {
                    map.put("event_category", this.njNibPNp);
                }
                if (TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_action", "");
                } else {
                    map.put("event_action", this.vo5p9AUA);
                }
                if (TextUtils.isEmpty(this.gmzPK)) {
                    map.put(Ac.RFQ3AA8.GTM_KEY_USER_ACTION, "");
                } else {
                    map.put(Ac.RFQ3AA8.GTM_KEY_USER_ACTION, this.gmzPK);
                }
                if (TextUtils.isEmpty(this.zYD7SXW6)) {
                    map.put("event_label", "");
                } else {
                    map.put("event_label", this.zYD7SXW6);
                }
                if (TextUtils.isEmpty(this.xINpNt2d)) {
                    map.put("event_label2", "");
                } else {
                    map.put("event_label2", this.xINpNt2d);
                }
                boolean zIsEmpty = TextUtils.isEmpty(this.fdmP9GD);
                String str = npHpAFFKC.qSQbX;
                if (zIsEmpty) {
                    map.put(str, "");
                } else {
                    map.put(str, this.fdmP9GD);
                }
                if (TextUtils.isEmpty(this.vskcqLTQ)) {
                    map.put("event_value", 0);
                } else {
                    map.put("event_value", this.vskcqLTQ);
                }
                if (!TextUtils.isEmpty(LNd998w.akPTh9t(this.pz7TsV))) {
                    map.put("user_id", LNd998w.akPTh9t(this.pz7TsV));
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.pz7TsV));
                }
                if (!TextUtils.isEmpty(this.dNE3s)) {
                    map.put("screenName", this.dNE3s);
                }
                if (!TextUtils.isEmpty(this.i2VlO)) {
                    map.put("VERTICAL_NAME".toLowerCase(), this.i2VlO);
                }
                map.put("appLanguage", LNd998w.oFBLnx7(this.pz7TsV));
                LNd998w.hOK23P5(this.pz7TsV, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class VX4rr implements Runnable {
        public final /* synthetic */ CJRUtilityVariantV2 gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public VX4rr(int i10, Context context, CJRUtilityVariantV2 cJRUtilityVariantV2) {
            this.njNibPNp = i10;
            this.vo5p9AUA = context;
            this.gmzPK = cJRUtilityVariantV2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, LNd998w.eImdmIyv, "screenName", LNd998w.u4hrVG5i(Ac.RFQ3AA8.GTM_DEVOTION_SCREEN_NAME), LNd998w.gA0EO, "", Ac.RFQ3AA8.GTM_KEY_DESTINATION_URL, "", GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.vo5p9AUA), LNd998w.eLbhX59K, "", LNd998w.fk0tr, "", "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.mK94T, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("name", Ac.RFQ3AA8.GTM_DEVOTION_SCREEN_NAME, LNd998w.nyeBEo, this.gmzPK.getFilterName(), "position", "slot" + (this.njNibPNp + 1))))));
                if (mapAXYSYCVY != null) {
                    LNd998w.hOK23P5(this.vo5p9AUA, mapAXYSYCVY);
                }
                LNd998w.wzitIAJ8(mapAXYSYCVY, LNd998w.eImdmIyv, true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class VaiTyLF implements Runnable {
        public final /* synthetic */ String dNE3s;
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String i2VlO;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Context pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public VaiTyLF(String str, String str2, String str3, String str4, String str5, String str6, String str7, Context context, String str8, String str9) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = str4;
            this.xINpNt2d = str5;
            this.fdmP9GD = str6;
            this.vskcqLTQ = str7;
            this.pz7TsV = context;
            this.dNE3s = str8;
            this.i2VlO = str9;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                String str = this.njNibPNp;
                if (str != null) {
                    map.put(GAUtil.KEY_VIEW_EXP, str);
                }
                String str2 = this.vo5p9AUA;
                if (str2 != null) {
                    map.put(GAUtil.KEY_PAGE_EXP, str2);
                }
                String str3 = this.gmzPK;
                if (str3 != null) {
                    map.put(GAUtil.KEY_ITEM_EXP, str3);
                }
                if (TextUtils.isEmpty(this.zYD7SXW6)) {
                    map.put("event_category", "");
                } else {
                    map.put("event_category", this.zYD7SXW6);
                }
                if (TextUtils.isEmpty(this.xINpNt2d)) {
                    map.put("event_action", "");
                } else {
                    map.put("event_action", this.xINpNt2d);
                }
                if (TextUtils.isEmpty(this.fdmP9GD)) {
                    map.put("event_label", "");
                } else {
                    map.put("event_label", this.fdmP9GD);
                }
                if (TextUtils.isEmpty(this.vskcqLTQ)) {
                    map.put("event_value", 0);
                } else {
                    map.put("event_value", this.vskcqLTQ);
                }
                if (!TextUtils.isEmpty(LNd998w.akPTh9t(this.pz7TsV))) {
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.pz7TsV));
                }
                if (!TextUtils.isEmpty(this.dNE3s)) {
                    map.put("screenName", this.dNE3s);
                }
                if (!TextUtils.isEmpty(this.i2VlO)) {
                    map.put("VERTICAL_NAME".toLowerCase(), this.i2VlO);
                }
                if (this.zYD7SXW6.equalsIgnoreCase(Ac.RFQ3AA8.GTM_KEY_LEFT_NAV_EVENT_CATEGORY)) {
                    GTMLoader.pGHyP().smw6jwGK();
                }
                map.put("appLanguage", LNd998w.oFBLnx7(this.pz7TsV));
                LNd998w.hOK23P5(this.pz7TsV, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class W7Cnq5 implements Runnable {
        public final /* synthetic */ CJRItem gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context zYD7SXW6;

        public W7Cnq5(int i10, String str, CJRItem cJRItem, Context context) {
            this.njNibPNp = i10;
            this.vo5p9AUA = str;
            this.gmzPK = cJRItem;
            this.zYD7SXW6 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String str = "slot" + (this.njNibPNp + 1);
                String strEszJ2B0a = p497q7.IJQvNt.eszJ2B0a(this.vo5p9AUA, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "C1");
                LNd998w.u4hrVG5i(this.vo5p9AUA);
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, LNd998w.eImdmIyv, "screenName", this.vo5p9AUA, Ac.RFQ3AA8.GTM_KEY_DESTINATION_URL, "", GAUtil.CUSTOMER_ID, "", LNd998w.eLbhX59K, "", "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.mK94T, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.oyaOvpOs, "", "id", this.gmzPK.getItemID(), "name", strEszJ2B0a, LNd998w.nyeBEo, this.gmzPK.getName(), "position", str)))));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, "promotionImpression", true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class XR9Xco implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ Map njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        public XR9Xco(Map map, String str, Context context, String str2) {
            this.njNibPNp = map;
            this.vo5p9AUA = str;
            this.gmzPK = context;
            this.zYD7SXW6 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.njNibPNp.put(LNd998w.sgXstV, this.vo5p9AUA);
                this.njNibPNp.put("screenName", lLImZ.sbhEpzceay + this.vo5p9AUA.toLowerCase());
                if (!TextUtils.isEmpty(LNd998w.akPTh9t(this.gmzPK))) {
                    this.njNibPNp.put("user_id", LNd998w.akPTh9t(this.gmzPK));
                }
                LNd998w.jwHWK(this.zYD7SXW6, this.njNibPNp, this.gmzPK);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class XbU7b implements Runnable {
        public final /* synthetic */ CJRHomePageItem gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context zYD7SXW6;

        public XbU7b(int i10, String str, CJRHomePageItem cJRHomePageItem, Context context) {
            this.njNibPNp = i10;
            this.vo5p9AUA = str;
            this.gmzPK = cJRHomePageItem;
            this.zYD7SXW6 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, LNd998w.eImdmIyv, "screenName", LNd998w.u4hrVG5i(this.vo5p9AUA), Ac.RFQ3AA8.GTM_KEY_DESTINATION_URL, this.gmzPK.getImageUrl(), GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6), LNd998w.eLbhX59K, "", "ecommerce", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.mK94T, net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.eTQUrp, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(LNd998w.oyaOvpOs, null, "id", this.gmzPK.getItemID(), "name", "/-flyout-banner", LNd998w.nyeBEo, net.one97.paytm.utils.UvR31Td.zPJpxWz(this.gmzPK), "position", "slot" + (this.njNibPNp + 1))))));
                mapAXYSYCVY.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, mapAXYSYCVY);
                LNd998w.wzitIAJ8(mapAXYSYCVY, "promotionImpression", true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class YcaGN implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public YcaGN(String str, Context context, String str2) {
            this.njNibPNp = str;
            this.vo5p9AUA = context;
            this.gmzPK = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                map.put("event_category", "credit_card");
                map.put(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_BUSINESS_SUB_VERTICAL, "credit_card");
                if (!TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_action", this.njNibPNp);
                }
                String strGOqrBax = p497q7.LNd998w.gOqrBax(this.vo5p9AUA);
                if (!TextUtils.isEmpty(strGOqrBax)) {
                    map.put("user_id", strGOqrBax);
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.vo5p9AUA));
                }
                if (!TextUtils.isEmpty(this.gmzPK)) {
                    map.put("event_label", this.gmzPK);
                }
                map.put("VERTICAL_NAME".toLowerCase(), Ac.RFQ3AA8.VERTICAL_CREDIT_CARD);
                map.put("appLanguage", LNd998w.oFBLnx7(this.vo5p9AUA));
                LNd998w.hOK23P5(this.vo5p9AUA, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class ZKBAd implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ int vo5p9AUA;
        public final /* synthetic */ Context xINpNt2d;
        public final /* synthetic */ boolean zYD7SXW6;

        public ZKBAd(ArrayList arrayList, int i10, String str, boolean z10, Context context) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = i10;
            this.gmzPK = str;
            this.zYD7SXW6 = z10;
            this.xINpNt2d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ArrayList arrayList = this.njNibPNp;
                if (arrayList != null && arrayList.size() != 0) {
                    HashMap map = new HashMap();
                    map.put(GAUtil.EVENT, SFConstants.CLICK);
                    map.put("eventName", "checkout");
                    map.put("screenName", "cart");
                    map.put("ecommerce", LNd998w.gOqrBax(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6));
                    map.put("appLanguage", LNd998w.oFBLnx7(this.xINpNt2d));
                    LNd998w.hOK23P5(this.xINpNt2d, map);
                    LNd998w.wzitIAJ8(map, "checkout", true);
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class ZQB7k implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context zYD7SXW6;

        public ZQB7k(String str, String str2, String str3, Context context) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                map.put("event_category", Ac.RFQ3AA8.GTM_DEVOTION_EVENT_CATEGORY);
                if (!TextUtils.isEmpty(this.njNibPNp)) {
                    map.put("event_action", this.njNibPNp);
                }
                if (!TextUtils.isEmpty(this.vo5p9AUA)) {
                    map.put("event_label", this.vo5p9AUA);
                }
                if (!TextUtils.isEmpty(this.gmzPK)) {
                    map.put("event_label2", this.gmzPK);
                }
                map.put("screenName", Ac.RFQ3AA8.GTM_DEVOTION_SCREEN_NAME);
                String strGOqrBax = p497q7.LNd998w.gOqrBax(this.zYD7SXW6);
                if (!TextUtils.isEmpty(strGOqrBax)) {
                    map.put("user_id", strGOqrBax);
                    map.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.zYD7SXW6));
                }
                map.put("VERTICAL_NAME".toLowerCase(), "wallet");
                map.put("appLanguage", LNd998w.oFBLnx7(this.zYD7SXW6));
                LNd998w.hOK23P5(this.zYD7SXW6, map);
                LNd998w.fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class ZTkvew3 implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Map vo5p9AUA;

        public ZTkvew3(String str, Map map, Context context) {
            this.njNibPNp = str;
            this.vo5p9AUA = map;
            this.gmzPK = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (LNd998w.c1pvtY.endsWith(this.njNibPNp)) {
                    this.vo5p9AUA.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.gmzPK));
                    this.vo5p9AUA.put("appLanguage", LNd998w.oFBLnx7(this.gmzPK));
                    LNd998w.hOK23P5(this.gmzPK, this.vo5p9AUA);
                    LNd998w.wzitIAJ8(this.vo5p9AUA, GAUtil.EVENT_PRODUCT_CLICK, true);
                    return;
                }
                this.vo5p9AUA.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.gmzPK));
                this.vo5p9AUA.put("appLanguage", LNd998w.oFBLnx7(this.gmzPK));
                LNd998w.hOK23P5(this.gmzPK, this.vo5p9AUA);
                LNd998w.fDw2PHn(this.vo5p9AUA, GAUtil.KEY_CUSTOM_EVENT, this.njNibPNp, true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class ZnYtB8l implements Runnable {
        public final /* synthetic */ Map njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public ZnYtB8l(Map map, Context context) {
            this.njNibPNp = map;
            this.vo5p9AUA = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.njNibPNp.put(GAUtil.CUSTOMER_ID, LNd998w.akPTh9t(this.vo5p9AUA));
                this.njNibPNp.put("appLanguage", LNd998w.oFBLnx7(this.vo5p9AUA));
                LNd998w.hOK23P5(this.vo5p9AUA, this.njNibPNp);
                LNd998w.fDw2PHn(this.njNibPNp, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("GTMHandlerThread");
        eszJ2B0a = handlerThread;
        handlerThread.start();
        aXYSYCVY = new Handler(eszJ2B0a.getLooper());
    }

    public static void aB0u11(Map map, String str, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new TPlO3(map, str2, str));
        }
    }

    public static /* synthetic */ void aXYSYCVY(String str, String str2, HashMap map, Context context, String str3, String str4, String str5, boolean z10) {
        try {
            Map mapSupclA = supclA(str, str2, map, context, str3, str4);
            mapSupclA.put(GAUtil.CUSTOMER_ID, akPTh9t(context));
            hOK23P5(context, mapSupclA);
            if ("all".equalsIgnoreCase(str5) || "signal".equalsIgnoreCase(str5)) {
                if (z10) {
                    mapSupclA.put(GAUtil.EVENT, "custom_event");
                    net.one97.paytm.notification.MY3jR.eszJ2B0a().zDWsfFRp("custom_event", mapSupclA, str5);
                } else {
                    HashMap map2 = new HashMap();
                    map2.put(GAUtil.EVENT, mapSupclA);
                    net.one97.paytm.notification.MY3jR.eszJ2B0a().zDWsfFRp(GAUtil.KEY_CUSTOM_EVENT, map2, str5);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static Map ajI4U(CJRCartProduct cJRCartProduct, String str) {
        if (TextUtils.isEmpty(str)) {
            str = cJRCartProduct.getVerticalLabel();
        }
        return net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(p497q7.SFMiYa.UTILITY_KEY_PRODUCTS, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("id", cJRCartProduct.getProductId(), "name", cJRCartProduct.getName(), "category", str, "brand", cJRCartProduct.getBrand(), p497q7.SFMiYa.INSURANCE_VARIENT, "", "price", cJRCartProduct.getDiscountedPrice(), "quantity", 1)));
    }

    public static String akPTh9t(Context context) {
        return p497q7.LNd998w.d3penA(context) != null ? p497q7.LNd998w.gOqrBax(context) : "";
    }

    /* JADX WARN: Code duplicated, block: B:9:0x005a  */
    public static void asrpyB(Context context, Intent intent) {
        Bundle bundle;
        Uri uri = null;
        if (intent != null) {
            try {
                if (intent.getExtras() != null) {
                    bundle = intent.getExtras().getBundle(p497q7.SFMiYa.NOTIFICATION_BUNDLE);
                    if (bundle != null) {
                        String strReplace = Uri.parse(bundle.getString("url")).toString().replace("$", "&");
                        int iIndexOf = strReplace.indexOf("?") + 1;
                        uri = Uri.parse(strReplace.substring(0, iIndexOf) + strReplace.substring(iIndexOf, strReplace.length()).replace("?", "&"));
                    }
                } else {
                    bundle = null;
                }
            } catch (Exception unused) {
                return;
            }
        } else {
            bundle = null;
        }
        vBYu1(context, uri, bundle);
    }

    public static void ax4dV(Context context, Intent intent) {
        Uri data;
        String stringExtra;
        String string;
        Bundle bundle = null;
        if (intent != null) {
            try {
                data = intent.getData();
                if (data == null && (stringExtra = intent.getStringExtra("url")) != null) {
                    data = Uri.parse(stringExtra);
                }
            } catch (Exception unused) {
                return;
            }
        } else {
            data = null;
        }
        if (data != null) {
            data = Uri.parse(data.toString().replace("$", "&"));
        }
        if (intent != null && intent.getExtras() != null && (bundle = intent.getExtras().getBundle(p497q7.SFMiYa.NOTIFICATION_BUNDLE)) != null && (string = bundle.getString("url")) != null && !string.isEmpty()) {
            String strReplace = Uri.parse(string).toString().replace("$", "&");
            int iIndexOf = strReplace.indexOf("?") + 1;
            data = Uri.parse(strReplace.substring(0, iIndexOf) + strReplace.substring(iIndexOf, strReplace.length()).replace("?", "&"));
        }
        vBYu1(context, data, bundle);
    }

    public static void bJd1xA(Map map, Context context) {
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                hOK23P5(context, map);
                map.put("appVersion", "10.86.13");
                if (p497q7.LNd998w.ajI4U(CJRJarvisApplication.getAppContext()).booleanValue()) {
                    map.put("ui_theme", SFConstants.UI_TYPE_DARK);
                } else {
                    map.put("ui_theme", "light");
                }
                p066c2.MY3jR.qLLw0g(new p466p6.Lx1jI(GAUtil.KEY_CUSTOM_EVENT, map, 0, false));
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public static synchronized void bYzRfh(Object obj, String str, boolean z10, boolean z11, boolean z12, int i10, boolean z13) {
        try {
            if (!GTMLoader.pGHyP().e6rmnLZn() && !GTMLoader.pGHyP().nMgzJAb()) {
                p066c2.MY3jR.aXYSYCVY();
                return;
            }
            if (obj instanceof Map) {
                if (((Map) obj).isEmpty()) {
                    return;
                }
                ((Map) obj).put("appVersion", "10.86.13");
                if (p497q7.LNd998w.ajI4U(CJRJarvisApplication.getAppContext()).booleanValue()) {
                    ((Map) obj).put("ui_theme", SFConstants.UI_TYPE_DARK);
                } else {
                    ((Map) obj).put("ui_theme", "light");
                }
            }
            p066c2.MY3jR.qLLw0g(new p466p6.Lx1jI(str, obj, Integer.valueOf(i10), z13));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void bbHLTg0(Context context, String str, String str2, Map map) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new PNhZ1c(str, map, context, str2));
        }
    }

    public static List bzHsCEa(ArrayList arrayList, String str, boolean z10) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(jNLC3lHE((CJRCartProduct) it2.next(), str, z10));
        }
        return arrayList2;
    }

    public static Map cNOKsX(CJRGridProduct cJRGridProduct, int i10, CJRItem cJRItem, String str) {
        Map mapRrOpSI = rrOpSI(cJRItem);
        if (!mapRrOpSI.containsKey("list") && cJRGridProduct != null && cJRGridProduct.getSource() != null && !cJRGridProduct.getSource().isEmpty()) {
            mapRrOpSI.put("list", "/" + cJRGridProduct.getSource());
        }
        return net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("actionField", mapRrOpSI, p497q7.SFMiYa.UTILITY_KEY_PRODUCTS, net.one97.paytm.gtm.N1vNRFSd.eszJ2B0a(e13FQ6(cJRGridProduct, i10, cJRItem, str)));
    }

    public static void cSo0B(Map map, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new ROakya(map, context));
        }
    }

    public static Map cn2fu(CJROrderSummary cJROrderSummary, String str, CJRParcelTrackingInfo cJRParcelTrackingInfo) {
        CJRCartProduct cJRCartProduct;
        CJRTrackingInfo trackingInfo;
        CJRTrackingInfo trackingInfo2;
        if (TextUtils.isEmpty(str) || str.trim().length() <= 0) {
            str = "Paytm Store - Android";
        }
        String promoCode = TextUtils.isEmpty(cJROrderSummary.getPromoCode()) ? "" : cJROrderSummary.getPromoCode();
        HashMap map = new HashMap();
        map.put("id", cJROrderSummary.getId());
        map.put("affiliation", str);
        map.put("revenue", String.valueOf(cJROrderSummary.getGrandTotal()));
        map.put("tax", "0");
        map.put("shipping", String.valueOf(cJROrderSummary.getShippingAmount()));
        if (cJRParcelTrackingInfo != null) {
            if (cJRParcelTrackingInfo.getCartItemsForTrackingInfo() != null && cJRParcelTrackingInfo.getCartItemsForTrackingInfo().size() == 1) {
                CJRCartProduct cJRCartProduct2 = cJRParcelTrackingInfo.getCartItemsForTrackingInfo().get(0);
                if (cJRCartProduct2 != null && (trackingInfo2 = cJRCartProduct2.getTrackingInfo()) != null && trackingInfo2.getListName() != null) {
                    map.put("list", String.valueOf(trackingInfo2.getListName()));
                }
            } else if (cJRParcelTrackingInfo.getCartItemsForTrackingInfo() != null && (cJRCartProduct = cJRParcelTrackingInfo.getCartItemsForTrackingInfo().get(cJRParcelTrackingInfo.getCartItemsForTrackingInfo().size() - 1)) != null && (trackingInfo = cJRCartProduct.getTrackingInfo()) != null && trackingInfo.getListName() != null) {
                map.put("list", String.valueOf(trackingInfo.getListName()));
            }
        }
        if (!TextUtils.isEmpty(promoCode)) {
            map.put("coupon", promoCode);
        }
        return map;
    }

    public static void dSqtT(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new VVpVRy(str, str2, str3, str4, str5, str6, str7, context, str8, str9));
        }
    }

    public static Map dhljW(HashMap map, CJRGridProduct cJRGridProduct, String str, String str2, int i10, String str3) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (map != null) {
            str4 = (String) map.get("search_type");
            str6 = (String) map.get("search_category");
            str7 = (String) map.get("search_term");
            str8 = (String) map.get("search_result_type");
            str5 = (String) map.get(p497q7.SFMiYa.SEARCH_AB_VALUE);
        } else {
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
        }
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(cJRGridProduct.getmContainerInstanceID())) {
            map2.put(oyaOvpOs, cJRGridProduct.getmContainerInstanceID());
        }
        map2.put("id", cJRGridProduct.getProductID());
        map2.put("name", cJRGridProduct.getName());
        map2.put("brand", cJRGridProduct.getBrand());
        map2.put(p497q7.SFMiYa.INSURANCE_VARIENT, "");
        map2.put("category", str2);
        map2.put("price", cJRGridProduct.getDiscountedPrice());
        map2.put(qLLw0g, str);
        map2.put(q1ORKN, Integer.valueOf(i10));
        map2.put("position", Integer.valueOf(i10));
        if (str4 != null) {
            map2.put(uTIfLNK0, str4);
        }
        if (str6 != null) {
            map2.put(uYRSwDm, str6);
        }
        if (str7 != null) {
            map2.put(yxejkub, str7);
        }
        if (str8 != null) {
            map2.put(mTWLV, str8);
        }
        if (str5 != null) {
            map2.put(sMxPLer, str5);
        }
        map2.put(rJCQt16, cJRGridProduct.getParentID());
        map2.put(jAM6dcNA, cJRGridProduct.getListId());
        map2.put(bsO5Vo, str3);
        m7KrVcu(map2, cJRGridProduct.getSourceInfo());
        return map2;
    }

    public static void e0iijGfH(CJRHomePageItem cJRHomePageItem, Context context, int i10, String str) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new XbU7b(i10, str, cJRHomePageItem, context));
        }
    }

    public static Map e13FQ6(CJRGridProduct cJRGridProduct, int i10, CJRItem cJRItem, String str) {
        HashMap mapWZvYQ = wZvYQ(cJRItem, cJRGridProduct.getParentID());
        if (!mapWZvYQ.containsKey(qLLw0g) && cJRGridProduct.getSource() != null && !cJRGridProduct.getSource().isEmpty()) {
            mapWZvYQ.put(qLLw0g, "/" + cJRGridProduct.getSource());
        }
        mapWZvYQ.put("id", cJRGridProduct.getProductID());
        mapWZvYQ.put("name", cJRGridProduct.getName());
        mapWZvYQ.put("category", str);
        mapWZvYQ.put("brand", cJRGridProduct.getBrand());
        mapWZvYQ.put("price", cJRGridProduct.getDiscountedPrice());
        mapWZvYQ.put("quantity", Integer.valueOf(i10));
        mapWZvYQ.put(bsO5Vo, cJRGridProduct.getAncestorID());
        if (cJRItem != null) {
            mapWZvYQ.put("position", "" + (cJRItem.getListPosition() + 1));
        }
        return mapWZvYQ;
    }

    public static /* synthetic */ void eLbhX59K(Context context, Map map) {
        try {
            if (!TextUtils.isEmpty(akPTh9t(context))) {
                map.put("user_id", akPTh9t(context));
                map.put(GAUtil.CUSTOMER_ID, akPTh9t(context));
            }
            map.put("appLanguage", oFBLnx7(context));
            hOK23P5(context, map);
            fDw2PHn(map, GAUtil.KEY_CUSTOM_EVENT, "custom_event", true, true, false);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void eS7gMnr(CJRHomePageItem cJRHomePageItem, int i10, String str, String str2, Context context, String str3, String str4) {
        if (!TextUtils.isEmpty(str3) && !String.valueOf(str3.charAt(str3.length() - 1)).equals(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
            str3 = str3 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        }
        xaBTL6e(cJRHomePageItem, context, i10, str3, str4);
    }

    public static void elpzZmY(Map map, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new ZnYtB8l(map, context));
        }
    }

    public static /* synthetic */ void eszJ2B0a(String str, String str2, String str3, String str4, Context context, String str5) {
        try {
            Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY(GAUtil.EVENT, str, "screenName", str2, str3, str4);
            mapAXYSYCVY.put("appLanguage", oFBLnx7(context));
            if (!TextUtils.isEmpty(str5)) {
                mapAXYSYCVY.put("VERTICAL_NAME".toLowerCase(), str5);
            }
            hOK23P5(context, mapAXYSYCVY);
            wzitIAJ8(mapAXYSYCVY, str, false);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void fIz14cTt(Map map, Context context) {
        if (map != null) {
            try {
                map.put(ivfTYNl, p497q7.LNd998w.oyaOvpOs());
                map.put(osx7Pl0E, p497q7.LNd998w.rtsRj());
                hOK23P5(context, map);
                String strRCZ0V = rCZ0V(context);
                if (strRCZ0V != null) {
                    map.put(dUI84, Base64.encodeToString(strRCZ0V.getBytes(), 0));
                }
                if (p497q7.LNd998w.d3penA(context) != null) {
                    if (!TextUtils.isEmpty(p497q7.LNd998w.gOqrBax(context))) {
                        map.put(GAUtil.CUSTOMER_ID, p497q7.LNd998w.gOqrBax(context));
                    }
                    String strFk0tr = p497q7.LNd998w.fk0tr(context);
                    if (strFk0tr != null) {
                        map.put(oZ7qYn, Base64.encodeToString(strFk0tr.getBytes(), 0));
                    }
                    String strBsO5Vo = p497q7.LNd998w.bsO5Vo(context);
                    if (strBsO5Vo != null) {
                        map.put(rjljd6i, Base64.encodeToString(strBsO5Vo.getBytes(), 0));
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public static void fJF5ikJ(Context context, Map map, String str, boolean z10, boolean z11, boolean z12, boolean z13) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new D4KLUvX(map, context, str, z10, z11, z12));
        }
    }

    public static void fxjjp3L(Context context, List list, String str, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new O0DWnU(list, str, context, str2));
        }
    }

    public static synchronized void g6RGH0(Object obj, String str, boolean z10, boolean z11, boolean z12) {
        bYzRfh(obj, str, z10, z11, z12, 0, false);
    }

    public static void gGesuy64(final String str, final String str2, final String str3, final String str4, final String str5, final Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new Runnable() { // from class: net.one97.paytm.gtm.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.eszJ2B0a(str, str2, str3, str4, context, str5);
                }
            });
        }
    }

    public static Map gOqrBax(ArrayList arrayList, int i10, String str, boolean z10) {
        return net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("checkout", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("actionField", yiLiUsMh(i10, arrayList), p497q7.SFMiYa.UTILITY_KEY_PRODUCTS, bzHsCEa(arrayList, str, z10)));
    }

    public static Map gbFHS2(String str, String str2, String str3, String str4, Context context, String str5, String str6) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            map.put("event_category", "");
        } else {
            map.put("event_category", str);
        }
        if (TextUtils.isEmpty(str2)) {
            map.put("event_action", "");
        } else {
            map.put("event_action", str2);
        }
        if (TextUtils.isEmpty(str3)) {
            map.put("event_label", "");
        } else {
            map.put("event_label", str3);
        }
        if (TextUtils.isEmpty(str4)) {
            map.put("event_value", 0);
        } else {
            map.put("event_value", str4);
        }
        if (!TextUtils.isEmpty(akPTh9t(context))) {
            map.put("user_id", akPTh9t(context));
        }
        if (!TextUtils.isEmpty(str5)) {
            map.put("screenName", str5);
        }
        if (!TextUtils.isEmpty(str6)) {
            map.put("VERTICAL_NAME".toLowerCase(), str6);
        }
        return map;
    }

    public static void h50zL1N(final Context context, final String str, final String str2, final HashMap map, final String str3, final String str4, final String str5, final boolean z10) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new Runnable() { // from class: net.one97.paytm.gtm.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.aXYSYCVY(str, str2, map, context, str3, str4, str5, z10);
                }
            });
        }
    }

    public static void hFmLjv(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new VaiTyLF(str8, str7, str9, str, str2, str3, str4, context, str5, str6));
        }
    }

    public static void hOK23P5(Context context, Map map) {
        String strBsO5Vo = CPitRVD.eszJ2B0a(context.getApplicationContext()).bsO5Vo(p497q7.SFMiYa.KEY_ADVERTISING_ID, "", false);
        if (strBsO5Vo.equals("")) {
            return;
        }
        map.put("Advertising_ID", strBsO5Vo);
    }

    public static void hdY4U1I(Context context, String str) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new ECK8f(str, context));
        }
    }

    public static void hk3cm(Context context, CJRHomePageItem cJRHomePageItem, String str, CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new GMtmhHQ(context, str, cJRHomePageItem, cJROrderSummaryProductDetail));
        }
    }

    public static String htsFy(CJROrderSummary cJROrderSummary) {
        try {
            if (cJROrderSummary.getPaymentText().contains(DirectFormItemType.CANCEL)) {
                return DirectFormItemType.CANCEL;
            }
            return cJROrderSummary.getPaymentText().contains("back") ? "back" : StateTabSnapshotBuilder.GROUP_OTHER;
        } catch (Exception e10) {
            e10.getMessage();
            return StateTabSnapshotBuilder.GROUP_OTHER;
        }
    }

    public static void hykDcAq(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5, Map map) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new UvR31Td(str, str2, arrayList, context, str4, str5, map, str3));
        }
    }

    public static void i8UtiT(Context context, CJRGridProduct cJRGridProduct, int i10, String str, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new RNKsLmd(i10, cJRGridProduct, str2, context, str));
        }
    }

    public static void iH2Sq1o7(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new QChIE25g(str, str2, arrayList, str3, context, str4, str5));
        }
    }

    public static void iQJlO(Context context, HashMap map, ArrayList arrayList) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new SFMiYa(context, map, arrayList));
        }
    }

    public static List iQPti(CJROrderSummary cJROrderSummary, CJRParcelTrackingInfo cJRParcelTrackingInfo) {
        String str;
        ArrayList<CJROrderedCart> orderedCartList = cJROrderSummary.getOrderedCartList();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap mapPIeOLUO0 = pIeOLUO0(cJRParcelTrackingInfo);
        ArrayList arrayList2 = new ArrayList();
        for (CJROrderedCart cJROrderedCart : orderedCartList) {
            if (cJROrderedCart.getProductDetail() != null) {
                CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
                String strValueOf = String.valueOf(productDetail.getId());
                productDetail.setDiscountedPrice(cJROrderedCart.getDiscountedPrice());
                arrayList2.add(String.valueOf(cJROrderedCart.getMerchantId()));
                ArrayList arrayList3 = (ArrayList) map.get(strValueOf);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    map.put(strValueOf, arrayList3);
                }
                arrayList3.add(productDetail);
            }
        }
        int i10 = 0;
        for (String str2 : map.keySet()) {
            ArrayList arrayList4 = (ArrayList) map.get(str2);
            CJRTrackingInfo cJRTrackingInfo = (CJRTrackingInfo) mapPIeOLUO0.get(str2);
            CJROrderSummaryProductDetail cJROrderSummaryProductDetail = (CJROrderSummaryProductDetail) arrayList4.get(0);
            String categoryMapPath = cJROrderSummaryProductDetail.getCategoryMapPath().trim().length() > 0 ? cJROrderSummaryProductDetail.getCategoryMapPath() : cJROrderSummaryProductDetail.getVertical();
            String categoryIdMapPath = cJROrderSummaryProductDetail.getCategoryIdMapPath().trim().length() > 0 ? cJROrderSummaryProductDetail.getCategoryIdMapPath() : String.valueOf(cJROrderSummaryProductDetail.getVerticalId());
            String brandName = cJROrderSummaryProductDetail.getBrandName();
            String name = cJROrderSummaryProductDetail.getName();
            if (i10 >= arrayList2.size() || arrayList2.get(i10) == null) {
                str = "";
            } else {
                String str3 = (String) arrayList2.get(i10);
                i10++;
                str = str3;
            }
            String promoCode = TextUtils.isEmpty(cJROrderSummary.getPromoCode()) ? "" : cJROrderSummary.getPromoCode();
            double discountedPrice = cJROrderSummaryProductDetail.getDiscountedPrice();
            if (TextUtils.isEmpty(name)) {
                name = "";
            }
            String str4 = promoCode;
            Map mapAXYSYCVY = net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("id", str2, "name", name, "category", categoryMapPath, "brand", brandName, p497q7.SFMiYa.INSURANCE_VARIENT, "", "price", String.valueOf(discountedPrice), "quantity", Integer.valueOf(arrayList4.size()), n84TFkA9, str, bsO5Vo, categoryIdMapPath);
            if (cJRTrackingInfo != null) {
                String listName = cJRTrackingInfo.getListName();
                String str5 = "" + (cJRTrackingInfo.getListPosition() + 1);
                String searchType = cJRTrackingInfo.getSearchType();
                String searchCategory = cJRTrackingInfo.getSearchCategory();
                String searchTerm = cJRTrackingInfo.getSearchTerm();
                String searchResultType = cJRTrackingInfo.getSearchResultType();
                cJRTrackingInfo.getSearchABValue();
                mapAXYSYCVY.put(qLLw0g, listName);
                mapAXYSYCVY.put(q1ORKN, str5);
                mapAXYSYCVY.put("position", str5);
                if (!TextUtils.isEmpty(searchType)) {
                    mapAXYSYCVY.put(uTIfLNK0, searchType);
                }
                if (!TextUtils.isEmpty(searchCategory)) {
                    mapAXYSYCVY.put(uYRSwDm, searchCategory);
                }
                if (!TextUtils.isEmpty(searchTerm)) {
                    mapAXYSYCVY.put(yxejkub, searchTerm);
                }
                if (!TextUtils.isEmpty(searchResultType)) {
                    mapAXYSYCVY.put(mTWLV, searchResultType);
                }
                if (!TextUtils.isEmpty(cJRTrackingInfo.getListId())) {
                    mapAXYSYCVY.put(jAM6dcNA, cJRTrackingInfo.getListId());
                }
                if (!TextUtils.isEmpty(cJRTrackingInfo.getSearchABValue())) {
                    mapAXYSYCVY.put(sMxPLer, cJRTrackingInfo.getSearchABValue());
                }
                if (!TextUtils.isEmpty(cJRTrackingInfo.getContainerID())) {
                    mapAXYSYCVY.put(oyaOvpOs, cJRTrackingInfo.getContainerID());
                }
                mapAXYSYCVY.put(rJCQt16, cJRTrackingInfo.getParentId());
                mapAXYSYCVY.put(Ac.RFQ3AA8.BANNER_PRODUCT_CONTAINER_INSTANCE_ID, cJRTrackingInfo.getmSourceContainerInstanceId());
                mapAXYSYCVY.put(Ac.RFQ3AA8.BANNER_PRODUCT_CONTAINER_ID, cJRTrackingInfo.getmSourceContainerId());
                mapAXYSYCVY.put(Ac.RFQ3AA8.BANNER_ID, cJRTrackingInfo.getmSourceId());
                mapAXYSYCVY.put(Ac.RFQ3AA8.BANNER_POSITION, cJRTrackingInfo.getmSourcePosition());
            }
            if (!TextUtils.isEmpty(str4)) {
                mapAXYSYCVY.put("coupon", str4);
            }
            arrayList.add(mapAXYSYCVY);
        }
        return arrayList;
    }

    public static void iqeJCB(Context context, CJROrderSummary cJROrderSummary, CJRParcelTrackingInfo cJRParcelTrackingInfo, String str, boolean z10, String str2, String str3, long j10) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new IMpOqqn(cJROrderSummary, z10, str2, str3, j10, context, cJRParcelTrackingInfo, str));
        }
    }

    public static void ixFdeR(String str, String str2, String str3, String str4, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new RFQ3AA8(str2, str3, str4, context, str));
        }
    }

    public static void jAMNa31d(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new DrXCNOo9(str, str2, str3, str5, context, str6, str7, str4, str8));
        }
    }

    public static Map jNLC3lHE(CJRCartProduct cJRCartProduct, String str, boolean z10) {
        String categoryPathForGTM = cJRCartProduct.getCategoryPathForGTM();
        String categoryIdForGTM = cJRCartProduct.getCategoryIdForGTM();
        if (TextUtils.isEmpty(categoryPathForGTM)) {
            categoryPathForGTM = cJRCartProduct.getVerticalLabel();
            categoryIdForGTM = cJRCartProduct.getVerticalId();
        }
        String promoCode = TextUtils.isEmpty(cJRCartProduct.getPromoCode()) ? "" : cJRCartProduct.getPromoCode();
        HashMap map = new HashMap();
        map.put("id", cJRCartProduct.getProductId());
        map.put("name", cJRCartProduct.getName());
        map.put("category", categoryPathForGTM);
        map.put("brand", cJRCartProduct.getBrand());
        map.put(p497q7.SFMiYa.INSURANCE_VARIENT, "");
        map.put("price", cJRCartProduct.getSellingPrice());
        map.put("quantity", cJRCartProduct.getQuantity());
        map.put(bsO5Vo, categoryIdForGTM);
        map.put(n84TFkA9, cJRCartProduct.getMerchantId());
        if (cJRCartProduct.getTrackingInfo() != null) {
            CJRTrackingInfo trackingInfo = cJRCartProduct.getTrackingInfo();
            if (!TextUtils.isEmpty(trackingInfo.getListName())) {
                map.put(qLLw0g, trackingInfo.getListName());
            }
            if (trackingInfo.getListPosition() != -1) {
                map.put(q1ORKN, "" + (trackingInfo.getListPosition() + 1));
                map.put("position", "" + (trackingInfo.getListPosition() + 1));
            }
            if (!TextUtils.isEmpty(trackingInfo.getSearchType())) {
                map.put(uTIfLNK0, trackingInfo.getSearchType());
            }
            if (!TextUtils.isEmpty(trackingInfo.getSearchType())) {
                map.put(uYRSwDm, trackingInfo.getSearchCategory());
            }
            if (!TextUtils.isEmpty(trackingInfo.getSearchType())) {
                map.put(yxejkub, trackingInfo.getSearchTerm());
            }
            if (!TextUtils.isEmpty(trackingInfo.getSearchType())) {
                map.put(mTWLV, trackingInfo.getSearchResultType());
            }
            if (!TextUtils.isEmpty(trackingInfo.getListId())) {
                map.put(jAM6dcNA, trackingInfo.getListId());
            }
            if (!TextUtils.isEmpty(trackingInfo.getContainerID())) {
                map.put(oyaOvpOs, trackingInfo.getContainerID());
            }
            if (!TextUtils.isEmpty(trackingInfo.getSearchABValue())) {
                map.put(sMxPLer, trackingInfo.getSearchABValue());
            }
            map.put(rJCQt16, trackingInfo.getParentId());
            if (!TextUtils.isEmpty(trackingInfo.getmSourceContainerId())) {
                map.put(Ac.RFQ3AA8.BANNER_PRODUCT_CONTAINER_ID, trackingInfo.getmSourceContainerId());
            }
            if (!TextUtils.isEmpty(trackingInfo.getmSourceContainerInstanceId())) {
                map.put(Ac.RFQ3AA8.BANNER_PRODUCT_CONTAINER_INSTANCE_ID, trackingInfo.getmSourceContainerInstanceId());
            }
            if (!TextUtils.isEmpty(trackingInfo.getmSourceId())) {
                map.put(Ac.RFQ3AA8.BANNER_ID, trackingInfo.getmSourceId());
            }
            if (!TextUtils.isEmpty(trackingInfo.getmSourcePosition())) {
                map.put(Ac.RFQ3AA8.BANNER_POSITION, trackingInfo.getmSourcePosition());
            }
        } else {
            map.put(rJCQt16, cJRCartProduct.getParentID());
        }
        if (!TextUtils.isEmpty(promoCode)) {
            map.put("coupon", promoCode);
        }
        return map;
    }

    public static void jQ1un5PA(String str, CJRHomePageItem cJRHomePageItem, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new Gyx10a(context, cJRHomePageItem, str));
        }
    }

    public static void jwHWK(String str, Map map, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new ZTkvew3(str, map, context));
        }
    }

    public static boolean k1RnCK1W(String str, String str2) {
        try {
            return new JSONObject(str).has(str2.toLowerCase());
        } catch (JSONException e10) {
            e10.getMessage();
            return false;
        }
    }

    public static void k3b39g5(CJRCartProduct cJRCartProduct, Context context, String str, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new RkdvoZ(cJRCartProduct, str2, context));
        }
    }

    public static void k85yoboL(CJRUtilityVariantV2 cJRUtilityVariantV2, Context context, int i10, String str) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new AL02fFI(i10, cJRUtilityVariantV2, context));
        }
    }

    public static void kHUok5hr(Context context, String str, String str2, String str3, String str4) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new FtRxP0tp(str, context, str2, str3, str4));
        }
    }

    public static String kOOHmYh(Context context) {
        try {
            String strGOqrBax = p497q7.LNd998w.iQPti(context) ? p497q7.LNd998w.gOqrBax(context) : null;
            if (strGOqrBax != null && !TextUtils.isEmpty(strGOqrBax)) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(strGOqrBax.getBytes());
                return Base64.encodeToString(messageDigest.digest(), 11);
            }
        } catch (NoSuchAlgorithmException unused) {
        }
        return null;
    }

    public static void ksKCnVS(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new Lx1jI(str, str2, str3, str4, str5, str6, str7, context, str8, str9));
        }
    }

    public static void kuaYnerb(CJRGridProduct cJRGridProduct, int i10, Context context, String str, CJRItem cJRItem, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new I1KGSb0S(cJRGridProduct, str, context, i10, cJRItem, str2));
        }
    }

    public static void lAA5v0F(Context context, Map map) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new Q5YIo(map, context));
        }
    }

    public static void lLajV96G(boolean z10, boolean z11, String str, Context context, String str2, String str3) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new LksRT6(z10, z11, str, str2, str3, context));
        }
    }

    public static void lRish(p572sn.MY3jR mY3jR) {
        HashMap map = new HashMap();
        map.put("event_category", mY3jR.aXYSYCVY());
        map.put("event_action", mY3jR.eszJ2B0a());
        map.put("event_label", mY3jR.eLbhX59K());
        if (mY3jR.zDWsfFRp() != null) {
            map.put("event_label2", mY3jR.zDWsfFRp());
        }
        if (mY3jR.ivfTYNl() != null) {
            map.put("event_label3", mY3jR.ivfTYNl());
        }
        map.put("screen_name", mY3jR.osx7Pl0E());
        map.put("screenName", mY3jR.osx7Pl0E());
        if (CJRJarvisApplication.getAppContext() != null) {
            hOK23P5(CJRJarvisApplication.getAppContext(), map);
        }
        wzitIAJ8(map, "custom_event", false);
    }

    public static void leZeY(Context context, boolean z10, CJROrderSummary cJROrderSummary, String str, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new NUIvmoc(cJROrderSummary, z10, str, str2, context));
        }
    }

    public static void mO2eijT(CJRHomePageItem cJRHomePageItem, Context context, int i10, String str, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new AXWzg4r(i10, str, cJRHomePageItem, context, str2));
        }
    }

    public static void mdZSo(String str, String str2, Context context, String str3) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new B7egvu(context, str, str2, str3));
        }
    }

    public static void n40GqHTQ(String str, String str2, boolean z10, String str3, String str4, Context context, ArrayList arrayList, String str5) {
        try {
            HashMap map = new HashMap();
            map.put("screenName", "/summary");
            map.put(Ac.RFQ3AA8.GTM_KEY_GDR_CHKOUT_AMOUNT, str3);
            map.put(Ac.RFQ3AA8.GTM_KEY_GDR_REFERRER, str4);
            map.put("appLanguage", oFBLnx7(context));
            if (z10) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                wsnPLH("/summary", str, context);
                return;
            }
            if (str != null && str.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_HOTELS)) {
                wsnPLH("hotel_order_summary", Ac.RFQ3AA8.GTM_VERTICAL_HOTEL, context);
                jwHWK(Ac.RFQ3AA8.GTM_EVENT_SCREEN_LOADED_ORDER_SUMMARY, map, context);
                wzitIAJ8(map, Ac.RFQ3AA8.GTM_EVENT_SCREEN_LOADED_ORDER_SUMMARY, false);
                return;
            }
            if (str.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TICKETS)) {
                wsnPLH("/summary", Ac.RFQ3AA8.GTM_VERTICAL_BUS, context);
                return;
            }
            if (str.equalsIgnoreCase("Flights")) {
                wsnPLH("/summary", "Flights", context);
                jwHWK(Ac.RFQ3AA8.GTM_EVENT_FLIGHTS_SUMMARY, map, context);
                wzitIAJ8(map, "order_summary_for_flights", false);
                return;
            }
            if (str.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_MOVIES)) {
                wsnPLH("/summary", "Movies", context);
                return;
            }
            if (str.equalsIgnoreCase("Trains")) {
                wsnPLH("/summary", "Trains", context);
                return;
            }
            if (str.equalsIgnoreCase("Wallet")) {
                wsnPLH("/summary", "Wallet", context);
                jwHWK(Ac.RFQ3AA8.GTM_EVENT_WALLET_SUMMARY, map, context);
                wzitIAJ8(map, "order_summary_for_wallets", false);
            } else {
                if (!k1RnCK1W(str5, str)) {
                    wsnPLH("/summary", "marketplace", context);
                    jwHWK(Ac.RFQ3AA8.GTM_EVENT_MARKET_PLACE_SUMMARY, map, context);
                    wzitIAJ8(map, Ac.RFQ3AA8.GTM_EVENT_MARKET_PLACE_SUMMARY, false);
                    iQJlO(context, map, arrayList);
                    return;
                }
                String strPGHyP = pGHyP(str5, Long.parseLong(str2), str);
                if (strPGHyP != null && !TextUtils.isEmpty(strPGHyP)) {
                    wsnPLH("/summary", strPGHyP, context);
                    return;
                }
                wsnPLH("/summary", "Recharge", context);
                jwHWK(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_SUMMARY, map, context);
                wzitIAJ8(map, "order_summary_for_recharge", false);
            }
        } catch (Exception unused) {
        }
    }

    public static void nCkWf(Context context, String str, String str2, String str3) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new Kuh1mAB7(str, str2, str3, context));
        }
    }

    public static void nZaGFW(Context context, String str, String str2, String str3) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new BgOcqi(str, str2, str3, context));
        }
    }

    public static void o2Yc6s8(CJRItem cJRItem, Map map, String str, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new Jg4Z0Io9(map, cJRItem, context, str));
        }
    }

    public static String oFBLnx7(Context context) {
        String strELbhX59K = p497q7.BgOcqi.eLbhX59K(context);
        if (strELbhX59K.contains("-IN")) {
            return strELbhX59K;
        }
        return strELbhX59K + "-IN";
    }

    public static void oG3PNj(String str, String str2, String str3, String str4, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new PGzD6265(str, str2, str3, str4, context));
        }
    }

    public static void oZuW0(Context context, String str, String str2, String str3, Map map, String str4) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new IJQvNt(map, str3, context, str4, str, str2));
        }
    }

    public static String oqgjooY(Context context, String str) {
        return p497q7.LNd998w.d3penA(context) != null ? p497q7.LNd998w.bzHsCEa(context, str) : "";
    }

    public static void owktvLvb(final Context context, final Map map) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new Runnable() { // from class: net.one97.paytm.gtm.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.eLbhX59K(context, map);
                }
            });
        }
    }

    public static void p5ixf7A(CJRHomePageItem cJRHomePageItem, Context context, int i10, String str, String str2, String str3) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new EY5bX(i10, cJRHomePageItem, str2, context, str3));
        }
    }

    public static void pCNha(Context context, String str, String str2, String str3) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new CWlPQz9u(str, str2, str3, context));
        }
    }

    public static String pGHyP(String str, long j10, String str2) {
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            return (jSONObject2.has(str2.toLowerCase()) && (jSONObject = jSONObject2.getJSONObject(str2.toLowerCase())) != null && jSONObject.has(String.valueOf(j10))) ? jSONObject.getJSONObject(String.valueOf(j10)).getString("n") : "";
        } catch (JSONException e10) {
            e10.getMessage();
            return "";
        }
    }

    public static HashMap pIeOLUO0(CJRParcelTrackingInfo cJRParcelTrackingInfo) {
        HashMap map = new HashMap();
        if (cJRParcelTrackingInfo != null) {
            for (CJRCartProduct cJRCartProduct : cJRParcelTrackingInfo.getCartItemsForTrackingInfo()) {
                String productId = cJRCartProduct.getProductId();
                if (((CJRTrackingInfo) map.get(productId)) == null) {
                    map.put(productId, cJRCartProduct.getTrackingInfo());
                }
            }
        }
        return map;
    }

    public static void pRC4y(String str, boolean z10, Context context, String str2, String str3) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new U080F(z10, str, context, str2, str3));
        }
    }

    public static ArrayList pXVfQS(List list, String str, String str2, int i10, HashMap map, boolean z10, String str3, String str4, Map map2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(list);
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            Map mapBaBvqf = baBvqf((CJRGridProduct) list.get(i11), z10, str, str2, i10 + i11 + 1, map, str3, str4);
            if (map2 != null) {
                m7KrVcu(mapBaBvqf, map2);
            }
            arrayList.add(mapBaBvqf);
        }
        return arrayList;
    }

    public static void pYrsb(CJRHomePageItem cJRHomePageItem, String str, Context context, String str2, String str3, String str4, String str5) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new JmXmcSi(str2, str4, str, context, cJRHomePageItem, str5, str3));
        }
    }

    public static void pe41HzYS(Context context, List list, String str, String str2, String str3, int i10, String str4, String str5, Map map) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new H8UuVVi(context, list, str, str2, i10, str4, str5, map, str3));
        }
    }

    public static void pfHToxF(String str, Map map, String str2, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new XR9Xco(map, str, context, str2));
        }
    }

    public static void pjLCAo(CJRUtilityVariantV2 cJRUtilityVariantV2, Context context, int i10) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new VX4rr(i10, context, cJRUtilityVariantV2));
        }
    }

    public static void pv6OM(ArrayList arrayList, Context context, int i10, String str, boolean z10) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new ZKBAd(arrayList, i10, str, z10, context));
        }
    }

    public static void pwNLHN6(String str, String str2, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new AAnYcst(str, str2, context));
        }
    }

    public static void q621agW(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new MY3jR(str, str2, arrayList, str3, context, str4, str5));
        }
    }

    public static Map qCP0O(CJROrderSummary cJROrderSummary, CJRParcelTrackingInfo cJRParcelTrackingInfo, String str) {
        return net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("purchase", net.one97.paytm.gtm.N1vNRFSd.aXYSYCVY("actionField", cn2fu(cJROrderSummary, str, cJRParcelTrackingInfo), p497q7.SFMiYa.UTILITY_KEY_PRODUCTS, iQPti(cJROrderSummary, cJRParcelTrackingInfo)));
    }

    public static void qTUhfZ(Context context, String str, String str2, Map map, String str3) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new CuakH3s9(str3, map, str2, context, str));
        }
    }

    public static void r1Qlf(Context context, String str, String str2, String str3) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new ZQB7k(str, str2, str3, context));
        }
    }

    public static void r5PETn(Context context, Map map, String str) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new Db8eU7XV(map, context));
        }
    }

    public static String rCZ0V(Context context) {
        if (context != null) {
            return p497q7.LNd998w.rrOpSI(context);
        }
        return null;
    }

    public static void rD35B(String str, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new RunnableC1628LNd998w(str, context));
        }
    }

    public static void rE2D9ww(Context context, String str, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new YcaGN(str, context, str2));
        }
    }

    public static Map rrOpSI(CJRItem cJRItem) {
        String listName;
        HashMap map = new HashMap();
        if (cJRItem != null && (listName = cJRItem.getListName()) != null && !listName.isEmpty()) {
            String source = cJRItem.getSource();
            if (source != null && !source.isEmpty()) {
                listName = listName + "/" + source;
            }
            map.put("list", listName);
        }
        return map;
    }

    public static void rxiMtKDl(String str, Map map, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new O5Z56VT6(context, map, str));
        }
    }

    public static void sVizei(HashMap map, String str, String str2, Context context) {
        map.put(GAUtil.EVENT, UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
        map.put("screenName", str);
        map.put(eLbhX59K, str2);
        map.put(ivfTYNl, p497q7.LNd998w.oyaOvpOs());
        map.put(osx7Pl0E, p497q7.LNd998w.rtsRj());
        hOK23P5(context, map);
        String strRCZ0V = rCZ0V(context);
        if (strRCZ0V != null) {
            map.put("IMEI", Base64.encodeToString(strRCZ0V.getBytes(), 0));
        }
        String strYxejkub = p497q7.LNd998w.yxejkub(context);
        if (strYxejkub != null) {
            map.put(dUI84, Base64.encodeToString(strYxejkub.getBytes(), 0));
        }
        if (p497q7.LNd998w.d3penA(context) != null) {
            if (!TextUtils.isEmpty(p497q7.LNd998w.gOqrBax(context))) {
                map.put(GAUtil.CUSTOMER_ID, p497q7.LNd998w.gOqrBax(context));
            }
            String strFk0tr = p497q7.LNd998w.fk0tr(context);
            if (strFk0tr != null) {
                map.put(oZ7qYn, Base64.encodeToString(strFk0tr.getBytes(), 0));
            }
            String strBsO5Vo = p497q7.LNd998w.bsO5Vo(context);
            if (strBsO5Vo != null) {
                map.put(rjljd6i, Base64.encodeToString(strBsO5Vo.getBytes(), 0));
            }
        }
    }

    public static void sgCXktTD(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("event_category", p497q7.SFMiYa.AUTH_EVENT_CATEGORY_POPUP_ERROR);
        map.put("event_action", str);
        map.put("event_label", str2);
        map.put("event_label2", str3);
        map.put(eLbhX59K, CJRCommonNetworkCall.VerticalId.AUTH.toString().toLowerCase());
        map.put("screen_name", p497q7.SFMiYa.AUTH_EVENT_SCREEN_NAME_LOADER);
        if (CJRJarvisApplication.getAppContext() != null) {
            hOK23P5(CJRJarvisApplication.getAppContext(), map);
        }
        wzitIAJ8(map, "custom_event", false);
    }

    public static Map supclA(String str, String str2, HashMap map, Context context, String str3, String str4) {
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        map2.put("event_category", str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        map2.put("event_action", str2);
        if (map != null) {
            map2.putAll(map);
        }
        if (!TextUtils.isEmpty(akPTh9t(context))) {
            map2.put("user_id", akPTh9t(context));
        }
        if (!TextUtils.isEmpty(str3)) {
            map2.put("screenName", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map2.put("VERTICAL_NAME".toLowerCase(), str4);
        }
        return map2;
    }

    public static void sxIF4R1(Context context, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new JQAVH(str, str2, str3, str4, context, str5, str6, bool));
        }
    }

    public static void t6NhO2(Context context, String str, String str2, String str3, String str4, String str5) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new KpPYc30(str, str3, str4, str5, context, str2));
        }
    }

    public static void tF6en9aP(CJRGridProduct cJRGridProduct, int i10, Context context, String str, CJRItem cJRItem, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new UjGBKKw(cJRGridProduct, str, i10, cJRItem, str2, context));
        }
    }

    public static void tLvuDX9(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new Bv3FS(str, str2, str3, str4, str5, context, str6, str7));
        }
    }

    public static void tV9jQB5(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        sxIF4R1(context, str, str2, str3, str4, str5, str6, null);
    }

    public static String u4hrVG5i(String str) {
        return (str.length() <= 0 || str.charAt(str.length() + (-1)) != '-') ? str : str.substring(0, str.length() - 1);
    }

    public static void ueK9oLv(Context context, CJROrderSummary cJROrderSummary) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new GU39Hcg(cJROrderSummary, context));
        }
    }

    public static void vBYu1(Context context, Uri uri, Bundle bundle) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        String strValueOf4;
        String strValueOf5;
        String str;
        String strValueOf6 = null;
        if (uri != null) {
            String strValueOf7 = uri.getQueryParameter(ydGaB1bU) != null ? String.valueOf(uri.getQueryParameter(ydGaB1bU)) : null;
            strValueOf2 = uri.getQueryParameter(d3penA) != null ? String.valueOf(uri.getQueryParameter(d3penA)) : null;
            strValueOf3 = uri.getQueryParameter(ceTXybVl) != null ? String.valueOf(uri.getQueryParameter(ceTXybVl)) : null;
            strValueOf4 = uri.getQueryParameter(egsKh) != null ? String.valueOf(uri.getQueryParameter(egsKh)) : null;
            strValueOf5 = uri.getQueryParameter(myMyVU) != null ? String.valueOf(uri.getQueryParameter(myMyVU)) : null;
            String str2 = strValueOf7;
            strValueOf = uri.getQueryParameter(f4bPf) != null ? String.valueOf(uri.getQueryParameter(f4bPf)) : null;
            strValueOf6 = str2;
        } else {
            strValueOf = null;
            strValueOf2 = null;
            strValueOf3 = null;
            strValueOf4 = null;
            strValueOf5 = null;
        }
        if (bundle != null) {
            if (bundle.getString(ydGaB1bU) != null) {
                strValueOf6 = String.valueOf(bundle.getString(ydGaB1bU));
            }
            if (bundle.getString(d3penA) != null) {
                strValueOf2 = String.valueOf(bundle.getString(d3penA));
            }
            if (bundle.getString(ceTXybVl) != null) {
                strValueOf3 = String.valueOf(bundle.getString(ceTXybVl));
            }
            if (bundle.getString(egsKh) != null) {
                strValueOf4 = String.valueOf(bundle.getString(egsKh));
            }
            if (bundle.getString(myMyVU) != null) {
                strValueOf5 = String.valueOf(bundle.getString(myMyVU));
            }
            if (bundle.getString(f4bPf) != null) {
                strValueOf = String.valueOf(bundle.getString(f4bPf));
            }
        }
        HashMap map = new HashMap();
        if (strValueOf6 != null) {
            map.put(ydGaB1bU, strValueOf6);
        }
        if (strValueOf2 != null) {
            map.put(d3penA, strValueOf2);
        }
        if (strValueOf3 != null) {
            map.put(ceTXybVl, strValueOf3);
        }
        if (strValueOf4 != null) {
            map.put(egsKh, strValueOf4);
        }
        if (strValueOf5 != null) {
            map.put(myMyVU, strValueOf5);
        }
        if (strValueOf != null) {
            map.put(f4bPf, strValueOf);
        }
        map.put("screenName", "Splash");
        map.put("appLanguage", oFBLnx7(context));
        map.put("deviceFontSize", String.valueOf(context.getApplicationContext().getResources().getConfiguration().fontScale));
        if (uri != null) {
            map.put("deeplink_full", String.valueOf(uri));
            map.put("deeplink_without_utm", UrlUtils.removeParamsFromUrl(String.valueOf(uri), d3penA, ceTXybVl, egsKh, myMyVU, f4bPf, ydGaB1bU));
            str = "splashWithParameters";
        } else {
            str = "splash";
        }
        String str3 = str;
        hOK23P5(context, map);
        fDw2PHn(map, "splash", str3, true, false, false);
    }

    public static void vY04b(CJROrderSummary cJROrderSummary, Mxizm49z mxizm49z, Context context) {
        if (mxizm49z == null) {
            return;
        }
        try {
            String paymentStatus = cJROrderSummary.getPaymentStatus();
            if (paymentStatus.equalsIgnoreCase("SUCCESS")) {
                HashMap map = new HashMap();
                map.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_ORDER_ID, cJROrderSummary.getId() != null ? cJROrderSummary.getId() : "");
                map.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_ORDER_STATUS, aNB31q);
                jwHWK(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_TRANSACTION, map, context);
                mxizm49z.setPaytmAssistOrderStatus(aNB31q);
            } else if (paymentStatus.equalsIgnoreCase("FAILED")) {
                HashMap map2 = new HashMap();
                map2.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_ORDER_ID, cJROrderSummary.getId() != null ? cJROrderSummary.getId() : "");
                map2.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_ORDER_STATUS, fIz14cTt);
                map2.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_TRANSACTION_FAILURE_REASON, htsFy(cJROrderSummary));
                jwHWK(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_TRANSACTION, map2, context);
                mxizm49z.setPaytmAssistOrderStatus(fIz14cTt);
            } else {
                HashMap map3 = new HashMap();
                map3.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_ORDER_ID, cJROrderSummary.getId() != null ? cJROrderSummary.getId() : "");
                map3.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_ORDER_STATUS, sVizei);
                jwHWK(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_TRANSACTION, map3, context);
                mxizm49z.setPaytmAssistOrderStatus(sVizei);
            }
            boolean zQLLw0g = CPitRVD.aXYSYCVY(context).qLLw0g("enableEasyPay", false, true);
            HashMap map4 = new HashMap();
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_ORDER_ID, mxizm49z.getPaytmAssistOrderId());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_TOGGLE_STATE, zQLLw0g ? "on" : "off");
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_OPEN_YES_NO, mxizm49z.getPaytmAssistOpenYesNo());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_OTP_READ_YES_OR_NO, mxizm49z.getPaytmAssistOtpReadYesNo());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_OTP_SUBMIT_YES_OR_NO, mxizm49z.getPaytmAssistOtpSubmitYesNo());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_OTP_DIGITS, mxizm49z.getPaytmAssistOtpDigits());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_ORDER_STATUS, mxizm49z.getPaytmAssistOrderStatus());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_POPUP_URL, mxizm49z.getPaytmAssistPopupUrl());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_LAST_URL, mxizm49z.getPaytmAssistLastUrl());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_FINAL_URL_KEY, mxizm49z.getPaytmAssistFinalUrlKey());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_PASSWORD_HELPER_OPENED_YES_OR_NO, mxizm49z.getPaytmAssistPasswordHelperOpenYesNo());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_PASSWORD_HELPER_URL, mxizm49z.getPaytmAssistPasswordHelperUrl());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_RADIO_HELPER_OPENED_YES_OR_NO, mxizm49z.getPaytmAssistRadioHelperOpenYesNo());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_RADIO_HELPER_URL, mxizm49z.getPaytmAssistRadioHelperUrl());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_PROCEED_HELPER_OPENED_YES_OR_NO, mxizm49z.getPaytmAssistProceedHelperOpenYesNo());
            map4.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_PROCEED_HELPER_URL, mxizm49z.getPaytmAssistProceedHelperUrl());
            jwHWK(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_FINAL_SUMMARY, map4, context);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void vZ7b2(Context context, CJRHomePageItem cJRHomePageItem, int i10, String str, String str2, HashMap map) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new ItX6BnZf(i10, str, cJRHomePageItem, str2, context, map));
        }
    }

    public static void vtWRdB6(CJRItem cJRItem, Context context, int i10, String str) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new W7Cnq5(i10, str, cJRItem, context));
        }
    }

    public static HashMap wZvYQ(CJRItem cJRItem, String str) {
        String listName;
        int listPosition;
        String str2;
        String searchType;
        String searchCategory;
        String searchTerm;
        String searchResultType;
        String listId;
        String str3;
        String searchABValue;
        String layoutType = null;
        int widgetPosition = 0;
        if (cJRItem != null) {
            listName = cJRItem.getListName();
            listPosition = cJRItem.getListPosition();
            searchType = cJRItem.getSearchType();
            searchCategory = cJRItem.getSearchCategory();
            searchTerm = cJRItem.getSearchTerm();
            searchResultType = cJRItem.getSearchResultType();
            listId = cJRItem.getListId();
            str3 = cJRItem.getmContainerInstanceID();
            searchABValue = cJRItem.getSearchABValue();
            String source = cJRItem.getSource();
            if (cJRItem instanceof CJRHomePageItem) {
                CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) cJRItem;
                widgetPosition = cJRHomePageItem.getWidgetPosition();
                layoutType = cJRHomePageItem.getLayoutType();
            }
            str2 = layoutType;
            layoutType = source;
        } else {
            listName = "";
            listPosition = -1;
            str2 = null;
            searchType = null;
            searchCategory = null;
            searchTerm = null;
            searchResultType = null;
            listId = null;
            str3 = null;
            searchABValue = null;
        }
        if (layoutType != null && !layoutType.isEmpty()) {
            listName = listName + "/" + layoutType;
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(listName)) {
            map.put(qLLw0g, listName);
        }
        if (listPosition != -1) {
            map.put(q1ORKN, "" + (listPosition + 1));
        }
        if (!TextUtils.isEmpty(searchType)) {
            map.put(uTIfLNK0, searchType);
        }
        if (!TextUtils.isEmpty(searchCategory)) {
            map.put(uYRSwDm, searchCategory);
        }
        if (!TextUtils.isEmpty(searchTerm)) {
            map.put(yxejkub, searchTerm);
        }
        if (!TextUtils.isEmpty(searchResultType)) {
            map.put(mTWLV, searchResultType);
        }
        if (!TextUtils.isEmpty(str)) {
            map.put(rJCQt16, str);
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put(oyaOvpOs, str3);
        }
        if (!TextUtils.isEmpty(searchABValue)) {
            map.put(sMxPLer, searchABValue);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("dimension67", str2);
        }
        if (widgetPosition != 0) {
            map.put("dimension70", Integer.valueOf(widgetPosition));
        }
        map.put(jAM6dcNA, listId);
        return map;
    }

    public static void wsnPLH(String str, String str2, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new VI3TfJlk(context, str, str2));
        }
    }

    public static synchronized void wzitIAJ8(Object obj, String str, boolean z10) {
        g6RGH0(obj, str, z10, false, false);
    }

    public static void xAepMXB(String str, String str2, Context context) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new AfGFIA(str, str2, context));
        }
    }

    public static void xaBTL6e(CJRHomePageItem cJRHomePageItem, Context context, int i10, String str, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new HicDZW(i10, str, cJRHomePageItem, str2, context));
        }
    }

    public static void xtDvlagA(String str, Map map, Context context, int i10, boolean z10) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new QLaNltKD(str, map, context, i10, z10));
        }
    }

    public static void yRR2N(Context context, String str) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new AliKj1I(context, str));
        }
    }

    public static Map yRhi0ouT(CJRHomePageItem cJRHomePageItem, CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
        String searchType;
        int listPosition;
        String searchCategory;
        String searchTerm;
        String searchResultType;
        String listName;
        if (cJRHomePageItem != null) {
            searchType = cJRHomePageItem.getSearchType();
            searchCategory = cJRHomePageItem.getSearchCategory();
            searchTerm = cJRHomePageItem.getSearchTerm();
            searchResultType = cJRHomePageItem.getSearchResultType();
            listName = cJRHomePageItem.getListName();
            listPosition = cJRHomePageItem.getListPosition() + 1;
        } else {
            searchType = null;
            listPosition = 0;
            searchCategory = null;
            searchTerm = null;
            searchResultType = null;
            listName = null;
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(cJRHomePageItem.getmContainerInstanceID())) {
            map.put(oyaOvpOs, cJRHomePageItem.getmContainerInstanceID());
        }
        map.put("id", String.valueOf(cJROrderSummaryProductDetail.getId()));
        map.put("name", cJROrderSummaryProductDetail.getName());
        map.put("brand", cJROrderSummaryProductDetail.getBrandName());
        map.put("price", Double.valueOf(cJROrderSummaryProductDetail.getDiscountedPrice()));
        map.put("position", "" + listPosition);
        if (listName != null) {
            map.put(qLLw0g, listName);
        }
        map.put(q1ORKN, "" + listPosition);
        map.put("position", Integer.valueOf(listPosition));
        if (searchType != null) {
            map.put(uTIfLNK0, searchType);
        }
        if (searchCategory != null) {
            map.put(uYRSwDm, searchCategory);
        }
        if (searchTerm != null) {
            map.put(yxejkub, searchTerm);
        }
        if (searchResultType != null) {
            map.put(mTWLV, searchResultType);
        }
        map.put(rJCQt16, cJROrderSummaryProductDetail.getParentId());
        map.put(jAM6dcNA, cJRHomePageItem.getListId());
        return map;
    }

    public static void yeAakhkZ(Context context, String str, String str2, String str3, String str4) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new FsJiNjAN(str, str2, str3, context, str4));
        }
    }

    public static Map yiLiUsMh(int i10, ArrayList arrayList) {
        HashMap map = new HashMap();
        map.put("step", Integer.valueOf(i10));
        if (arrayList.size() == 1 && ((CJRCartProduct) arrayList.get(0)).getTrackingInfo() != null && ((CJRCartProduct) arrayList.get(0)).getTrackingInfo().getListName() != null) {
            map.put("list", ((CJRCartProduct) arrayList.get(0)).getTrackingInfo().getListName());
            return map;
        }
        if (((CJRCartProduct) arrayList.get(0)).getVerticalLabel().equalsIgnoreCase("recharge") && ((CJRCartProduct) arrayList.get(arrayList.size() - 1)).getTrackingInfo() != null) {
            map.put("list", ((CJRCartProduct) arrayList.get(arrayList.size() - 1)).getTrackingInfo().getListName());
        }
        return map;
    }

    public static void zY0gbzI(CJRHomePageItem cJRHomePageItem, Context context, int i10, String str, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new N1vNRFSd(i10, str, cJRHomePageItem, context, str2));
        }
    }

    public static String zgyCN88q(String str, String str2, long j10) {
        if (str.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TICKETS)) {
            return Ac.RFQ3AA8.GTM_VERTICAL_BUS;
        }
        if (str.equalsIgnoreCase("Wallet")) {
            return "Wallet";
        }
        if (!k1RnCK1W(str2, str)) {
            return str.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_HOTELS) ? Ac.RFQ3AA8.GTM_VERTICAL_HOTEL : "marketplace";
        }
        String strPGHyP = pGHyP(str2, j10, str);
        return !TextUtils.isEmpty(strPGHyP) ? strPGHyP : "Recharge";
    }

    public static Map zlPyDfl(HashMap map, CJRHomePageItem cJRHomePageItem, String str, int i10, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        String str7;
        if (map != null) {
            str4 = (String) map.get("search_type");
            str6 = (String) map.get("search_category");
            str7 = (String) map.get("search_term");
            str5 = (String) map.get("search_result_type");
        } else {
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
        }
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(cJRHomePageItem.getmContainerInstanceID())) {
            map2.put(oyaOvpOs, cJRHomePageItem.getmContainerInstanceID());
        }
        map2.put("id", cJRHomePageItem.getItemID());
        map2.put("name", cJRHomePageItem.getName());
        map2.put("brand", cJRHomePageItem.getBrand());
        map2.put("price", Float.toString(cJRHomePageItem.getOfferPrice()));
        map2.put(qLLw0g, str);
        map2.put(q1ORKN, Integer.valueOf(i10));
        map2.put("dimension70", (cJRHomePageItem.getWidgetPosition() + 1) + "");
        map2.put("position", Integer.valueOf(i10));
        if (str4 != null) {
            map2.put(uTIfLNK0, str4);
        }
        if (str6 != null) {
            map2.put(uYRSwDm, str6);
        }
        if (str7 != null) {
            map2.put(yxejkub, str7);
        }
        if (str5 != null) {
            map2.put(mTWLV, str5);
        }
        map2.put(rJCQt16, cJRHomePageItem.getParentId());
        map2.put(jAM6dcNA, cJRHomePageItem.getListId());
        if (cJRHomePageItem.getLayoutType() != null) {
            map2.put("dimension67", cJRHomePageItem.getLayoutType());
        }
        if (str2 != null && !str2.isEmpty()) {
            map2.put(rtsRj, str2);
        }
        if (str3 != null && !str3.isEmpty()) {
            map2.put(qLLw0g, str3);
        }
        return map2;
    }

    public static void znIff(CJRHomePageItem cJRHomePageItem, Context context, int i10, String str, String str2) {
        Handler handler = aXYSYCVY;
        if (handler != null) {
            handler.post(new Qq2TyU2J(i10, cJRHomePageItem, str2, context, str));
        }
    }

    public static Map baBvqf(CJRGridProduct cJRGridProduct, boolean z10, String str, String str2, int i10, HashMap map, String str3, String str4) {
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        if (map != null) {
            str5 = (String) map.get("search_type");
            str7 = (String) map.get("search_category");
            str8 = (String) map.get("search_term");
            str9 = (String) map.get("search_result_type");
            str6 = (String) map.get(p497q7.SFMiYa.SEARCH_AB_VALUE);
        } else {
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
        }
        if (z10) {
            str = "search-" + str8;
        }
        if (cJRGridProduct != null && cJRGridProduct.getSource() != null && !cJRGridProduct.getSource().isEmpty()) {
            str = str + "/" + cJRGridProduct.getSource();
        }
        HashMap map2 = new HashMap();
        map2.put("id", cJRGridProduct.getProductID());
        map2.put("name", cJRGridProduct.getName());
        map2.put("list", str);
        map2.put(LwAUqfUpxBRxY.aOrbvCt, str2);
        map2.put("brand", cJRGridProduct.getBrand());
        map2.put("price", String.valueOf(cJRGridProduct.getDiscountedPrice()));
        map2.put("quantity", 1);
        map2.put("position", "" + i10);
        map2.put(qLLw0g, str);
        map2.put(q1ORKN, "" + i10);
        map2.put(bsO5Vo, cJRGridProduct.getAncestorID());
        map2.put(n84TFkA9, "");
        map2.put(oyaOvpOs, str4);
        if (str5 != null) {
            map2.put(uTIfLNK0, str5);
        }
        if (str7 != null) {
            map2.put(uYRSwDm, str7);
        }
        if (str8 != null) {
            map2.put(yxejkub, str8);
        }
        if (str9 != null) {
            map2.put(mTWLV, str9);
        }
        if (str6 != null) {
            map2.put(sMxPLer, str6);
        }
        try {
            map2.put(rJCQt16, cJRGridProduct.getParentID());
            map2.put(jAM6dcNA, cJRGridProduct.getListId());
            return map2;
        } catch (Exception e10) {
            e10.getMessage();
            return map2;
        }
    }

    public static synchronized void fDw2PHn(Map map, String str, String str2, boolean z10, boolean z11, boolean z12) {
        try {
            try {
                if (str2 != null) {
                    HashMap map2 = new HashMap(map);
                    map2.put(AKXHYEfN.kdDsZuYYGVV, str2);
                    g6RGH0(map2, str, z10, z11, z12);
                } else {
                    g6RGH0(map, str, z10, z11, z12);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void m7KrVcu(Map map, Map map2) {
        if (map2 != null) {
            map.put(Ac.RFQ3AA8.BANNER_PRODUCT_CONTAINER_INSTANCE_ID, map2.get(p497q7.SFMiYa.SOURCE_CONTAINER_INSTANCE_ID_KEY));
            map.put(lOwuPvixBgDWa.HdnsJsGJtl, map2.get(p497q7.SFMiYa.SOURCE_CONTAINER_ID_KEY));
            map.put(Ac.RFQ3AA8.BANNER_ID, map2.get(p497q7.SFMiYa.SOURCE_ID_KEY));
            map.put(Ac.RFQ3AA8.BANNER_POSITION, map2.get("source_position"));
        }
    }
}
