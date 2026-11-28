package net.one97.paytm.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.storefront.constant.SFCacheOperation;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.reco.DismissRecoAction;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ZnYtB8l {
    public static final AtomicBoolean eszJ2B0a = new AtomicBoolean(false);
    public static final AtomicReference aXYSYCVY = new AtomicReference();
    public static final AtomicReference eLbhX59K = new AtomicReference();

    public static /* synthetic */ void aXYSYCVY() {
        eszJ2B0a.set(false);
        aXYSYCVY.set(null);
        eLbhX59K.set(null);
    }

    public static void dUI84() {
        ivfTYNl(CJRJarvisApplication.getAppContext(), null, CJRJarvisApplication.getAppContext().getIsHeaderReminderEnabled(), false, true);
    }

    public static /* synthetic */ void eLbhX59K(final Context context, boolean z10, List list) {
        oZ7qYn();
        final ArrayList arrayList = new ArrayList();
        list.forEach(new Consumer() { // from class: net.one97.paytm.utils.AL02fFI
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ZnYtB8l.eszJ2B0a(context, arrayList, (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) obj);
            }
        });
        ECK8f.eLbhX59K(arrayList);
        eszJ2B0a.set(false);
        if (z10) {
            uYRSwDm(context, list);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0183  */
    /* JADX WARN: Code duplicated, block: B:42:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:45:0x01af  */
    /* JADX WARN: Code duplicated, block: B:51:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:59:0x01de  */
    /* JADX WARN: Code duplicated, block: B:60:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f1  */
    public static /* synthetic */ void eszJ2B0a(Context context, ArrayList arrayList, net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String strFk0tr;
        boolean z10;
        String string6;
        String logoUrl;
        String strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g.getAmount());
        String isSebiVerified = qChIE25g.getIsSebiVerified();
        String sebiVerifiedLogoUrl = qChIE25g.getSebiVerifiedLogoUrl();
        if (qChIE25g.getIsIpoTxn() == null || !qChIE25g.getIsIpoTxn().equalsIgnoreCase("Y")) {
            if (q1ORKN(qChIE25g)) {
                string = context.getString(R.string.mt_upi_circle_invitation_title);
                String string7 = context.getString(R.string.view_details);
                String strZPJpxWz = zPJpxWz(qChIE25g.getExpireAfter());
                string2 = string7;
                string3 = TextUtils.isEmpty(strZPJpxWz) ? "" : context.getString(R.string.mt_upi_circle_accept_before, strZPJpxWz);
                string4 = "";
            } else if ((qChIE25g.getType().equalsIgnoreCase(SFConstants.COLLECT) && qChIE25g.getMandateDetails() == null) || qChIE25g.getMandateDetails().getUmn() == null) {
                string = context.getString(R.string.mt_collect_request_header_revamp);
                string5 = context.getString(R.string.upi_pay);
            } else if (TextUtils.isEmpty(qChIE25g.getIsReservePay()) || !qChIE25g.getIsReservePay().equalsIgnoreCase("Y")) {
                string = context.getString(R.string.mt_mandate_request_header_revamp);
                String str = context.getString(R.string.mt_req_popup_max_amount_note) + " " + context.getString(R.string.upi_rupee) + strCeTXybVl;
                if (TextUtils.isEmpty(qChIE25g.getFirstDebitAmount())) {
                    String string8 = context.getString(R.string.mt_amount_header_mandate);
                    string2 = context.getString(R.string.mandate_req_popup_pay_cta2);
                    string3 = str;
                    string4 = string8;
                } else {
                    String string9 = context.getString(R.string.mt_amount_header_first_debit);
                    String strCeTXybVl2 = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g.getFirstDebitAmount());
                    string2 = context.getString(R.string.mandate_req_popup_pay_cta1_revamp, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g.getFirstDebitAmount()));
                    string3 = str;
                    string4 = string9;
                    strCeTXybVl = strCeTXybVl2;
                }
            } else {
                string = context.getString(R.string.mt_mandate_request_header_revamp_reserve_pay);
                String string10 = context.getString(R.string.accept_lc);
                String str2 = context.getString(R.string.mt_req_popup_max_amount_block) + " " + context.getString(R.string.upi_rupee) + strCeTXybVl;
                if (TextUtils.isEmpty(qChIE25g.getFirstDebitAmount())) {
                    string4 = context.getString(R.string.mt_amount_header_mandate);
                } else {
                    string4 = context.getString(R.string.mt_amount_header_first_debit);
                    strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g.getFirstDebitAmount());
                }
                string2 = string10;
                string3 = str2;
            }
            String str3 = context.getString(R.string.upi_rupee) + strCeTXybVl;
            if (q1ORKN(qChIE25g)) {
                if (qChIE25g.getPayerName() != null || TextUtils.isEmpty(qChIE25g.getPayerName().trim())) {
                    strFk0tr = "";
                } else {
                    strFk0tr = Je.GU39Hcg.fk0tr(qChIE25g.getPayerName());
                }
            } else if (qChIE25g.getPayeeName() != null) {
                strFk0tr = Je.GU39Hcg.fk0tr(qChIE25g.getPayeeName());
            } else {
                strFk0tr = "";
            }
            if (isSebiVerified == null && isSebiVerified.equalsIgnoreCase("Y")) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11 = z10;
            if (q1ORKN(qChIE25g)) {
                string6 = "";
            } else {
                string6 = context.getString(R.string.mt_decline);
            }
            String str4 = string;
            if (TextUtils.isEmpty(qChIE25g.getLogoUrl())) {
                logoUrl = "";
            } else {
                logoUrl = qChIE25g.getLogoUrl();
            }
            Nd.XbU7b xbU7b = new Nd.XbU7b(logoUrl, str4, strFk0tr, TextUtils.isEmpty(qChIE25g.getPayeeVa()) ? "" : qChIE25g.getPayeeVa(), string4, str3, string3, string2, new Gson().toJson(qChIE25g), net.one97.paytm.pluginupi.common.utils.ZTkvew3.egsKh(strFk0tr), Integer.toHexString(Je.GU39Hcg.rjljd6i()[new SecureRandom().nextInt(Je.GU39Hcg.rjljd6i().length)]), qChIE25g.getTxnId(), string6, "", z11, sebiVerifiedLogoUrl);
            xbU7b.toString();
            arrayList.add(xbU7b);
        }
        string = context.getString(R.string.mt_ipo_request_header_revamp);
        string5 = context.getString(R.string.confirm);
        string4 = "";
        string3 = string4;
        string2 = string5;
        String str5 = context.getString(R.string.upi_rupee) + strCeTXybVl;
        if (q1ORKN(qChIE25g)) {
            if (qChIE25g.getPayerName() != null) {
                strFk0tr = "";
            } else {
                strFk0tr = "";
            }
        } else if (qChIE25g.getPayeeName() != null) {
            strFk0tr = Je.GU39Hcg.fk0tr(qChIE25g.getPayeeName());
        } else {
            strFk0tr = "";
        }
        if (isSebiVerified == null) {
            z10 = false;
        } else {
            z10 = false;
        }
        boolean z12 = z10;
        if (q1ORKN(qChIE25g)) {
            string6 = "";
        } else {
            string6 = context.getString(R.string.mt_decline);
        }
        String str6 = string;
        if (TextUtils.isEmpty(qChIE25g.getLogoUrl())) {
            logoUrl = "";
        } else {
            logoUrl = qChIE25g.getLogoUrl();
        }
        Nd.XbU7b xbU7b2 = new Nd.XbU7b(logoUrl, str6, strFk0tr, TextUtils.isEmpty(qChIE25g.getPayeeVa()) ? "" : qChIE25g.getPayeeVa(), string4, str5, string3, string2, new Gson().toJson(qChIE25g), net.one97.paytm.pluginupi.common.utils.ZTkvew3.egsKh(strFk0tr), Integer.toHexString(Je.GU39Hcg.rjljd6i()[new SecureRandom().nextInt(Je.GU39Hcg.rjljd6i().length)]), qChIE25g.getTxnId(), string6, "", z12, sebiVerifiedLogoUrl);
        xbU7b2.toString();
        arrayList.add(xbU7b2);
    }

    public static void ivfTYNl(final Context context, androidx.lifecycle.RkdvoZ rkdvoZ, boolean z10, boolean z11, final boolean z12) {
        AtomicBoolean atomicBoolean = eszJ2B0a;
        if (!atomicBoolean.get() && GTMLoader.pGHyP().rJf1uA1G() && p497q7.LNd998w.iQPti(context) && !z11) {
            atomicBoolean.set(true);
            CJRJarvisApplication.getAppContext().setShowCollectPopup(false);
            uTIfLNK0();
            p557s7.XbU7b.eszJ2B0a.jAM6dcNA(CJRJarvisApplication.getAppContext());
            dp.MY3jR.N1vNRFSd n1vNRFSd = new dp.MY3jR.N1vNRFSd() { // from class: net.one97.paytm.utils.ZTkvew3
                @Override // dp.MY3jR.N1vNRFSd
                public final void eszJ2B0a(List list) {
                    ZnYtB8l.eLbhX59K(context, z12, list);
                }
            };
            if (GTMLoader.pGHyP().rJf1uA1G() && p497q7.LNd998w.iQPti(context) && !z11) {
                if (UpiGTMLoader.pv6OM().vo5p9AUA().booleanValue()) {
                    p117dp.MY3jR.oZ7qYn().ivfTYNl(context, p497q7.LNd998w.gOqrBax(context), rkdvoZ, z10, n1vNRFSd);
                } else {
                    p117dp.MY3jR.oZ7qYn().dUI84(context, p497q7.LNd998w.gOqrBax(context), rkdvoZ, z10, n1vNRFSd);
                }
            }
        }
    }

    public static void oZ7qYn() {
        try {
            AtomicReference atomicReference = aXYSYCVY;
            Handler handler = (Handler) atomicReference.get();
            AtomicReference atomicReference2 = eLbhX59K;
            Runnable runnable = (Runnable) atomicReference2.get();
            if (handler != null && runnable != null) {
                handler.removeCallbacks(runnable);
            }
            atomicReference.set(null);
            atomicReference2.set(null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void osx7Pl0E(Context context, androidx.lifecycle.RkdvoZ rkdvoZ, boolean z10, boolean z11, boolean z12) {
        ivfTYNl(context, rkdvoZ, z10, z11, z12);
    }

    public static boolean q1ORKN(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
        return "UPI_CIRCLE".equals(qChIE25g.getMandateFeatureType());
    }

    public static Item rjljd6i(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g, Context context) {
        String string;
        try {
            Item item = new Item();
            item.setItemType(SFConstants.RECCO_TYPE);
            item.setmCreationDate(qChIE25g.getDate());
            item.setmExpiryDate(qChIE25g.getExpireAfter());
            ItemCTA itemCTA = new ItemCTA(context.getString(R.string.payment_widget_cta_label, UpiUtilsKT.eszJ2B0a.eTQUrp(qChIE25g.getAmount())), "paytmmp://collect_request?unique_data=" + new Gson().toJson(qChIE25g), "collect_request", "", "", "", "");
            item.setCta(itemCTA);
            item.setUrl(itemCTA.getUrl());
            item.setUrlType(itemCTA.getUrlType());
            item.setmId(String.valueOf(System.currentTimeMillis()));
            item.setUniqueId(qChIE25g.getTxnId());
            DismissRecoAction dismissRecoAction = new DismissRecoAction(context.getString(R.string.payment_widget_dismiss_action_txt), null, "", "https://assetscdn1.paytm.com/images/catalog/view_item/1095749/1662103069183.png", null, "", "");
            ArrayList arrayList = new ArrayList();
            arrayList.add(dismissRecoAction);
            item.setDismissActions(arrayList);
            if (qChIE25g.getPayeeName() != null) {
                String strFk0tr = Je.GU39Hcg.fk0tr(qChIE25g.getPayeeName());
                item.setmName(qLLw0g(qChIE25g, context, strFk0tr));
                item.setNameIntial(p497q7.Lx1jI.yeAakhkZ(strFk0tr));
                item.setImageBgColor((String) Yc.W7Cnq5.eLbhX59K(strFk0tr).component1());
                item.setLongSubtitle(context.getString(R.string.collect_widget_long_subtitle, strFk0tr));
            }
            item.setDataType(SFConstants.COLLECT);
            JSONObject jSONObjectF4bPf = GTMLoader.pGHyP().f4bPf("mt_sf_collect_recco_config");
            if (qChIE25g.getLogoUrl() != null) {
                string = qChIE25g.getLogoUrl();
            } else {
                string = jSONObjectF4bPf.has("image_url") ? jSONObjectF4bPf.getString("image_url") : null;
            }
            item.setmImageUrl(string);
            item.setmSource(p497q7.SFMiYa.FROM_PUSH_NOTIFICATION);
            return item;
        } catch (Exception e10) {
            e10.getMessage();
            return new Item();
        }
    }

    public static void uTIfLNK0() {
        try {
            oZ7qYn();
            Handler handler = new Handler(Looper.getMainLooper());
            aXYSYCVY.set(handler);
            Runnable runnable = new Runnable() { // from class: net.one97.paytm.utils.ZQB7k
                @Override // java.lang.Runnable
                public final void run() {
                    ZnYtB8l.aXYSYCVY();
                }
            };
            eLbhX59K.set(runnable);
            handler.postDelayed(runnable, 10000L);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void uYRSwDm(Context context, List list) {
        try {
            list.size();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                SFCacheItem sFCacheItem = new SFCacheItem(rjljd6i((net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) it2.next(), context), null, 1);
                arrayList.add(sFCacheItem);
                sFCacheItem.getUniqueId();
            }
            SFCacheUtils.update(SFCacheOperation.UPDATE, arrayList, new Function1() { // from class: net.one97.paytm.utils.VX4rr
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZnYtB8l.zDWsfFRp((List) obj);
                }
            }, new MY3jR());
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static /* synthetic */ Unit zDWsfFRp(List list) {
        return null;
    }

    public static String zPJpxWz(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strIvfTYNl = net.one97.paytm.pluginupi.common.utils.ZTkvew3.ivfTYNl("yyyy-MM-dd HH:mm:ss", "hh:mm a", str.trim());
        if (TextUtils.isEmpty(strIvfTYNl)) {
            return null;
        }
        return strIvfTYNl.replace("am", "AM").replace("pm", "PM");
    }

    public static String qLLw0g(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g, Context context, String str) {
        try {
            String type = qChIE25g.getType();
            if (type != null) {
                String lowerCase = type.toLowerCase();
                if ("mandate".equalsIgnoreCase(lowerCase)) {
                    String type2 = qChIE25g.getMandateDetails().getType();
                    String isIpoTxn = qChIE25g.getIsIpoTxn();
                    String isReservePay = qChIE25g.getIsReservePay();
                    if (type2 != null) {
                        boolean zEqualsIgnoreCase = GAConstants.ONETIME.equalsIgnoreCase(type2);
                        String str2 = HKdYpEQOaC.RtFm;
                        if (zEqualsIgnoreCase && str2.equalsIgnoreCase(isIpoTxn)) {
                            return context.getString(R.string.ipo_request_name, str);
                        }
                        if (GAConstants.ONETIME.equalsIgnoreCase(type2) && !str2.equalsIgnoreCase(isIpoTxn)) {
                            return context.getString(R.string.automatic_payment_request_name, str);
                        }
                        if ("recurring".equalsIgnoreCase(type2) && str2.equalsIgnoreCase(isReservePay)) {
                            return context.getString(R.string.reserve_pay_request_name, str);
                        }
                        if ("recurring".equalsIgnoreCase(type2)) {
                            return context.getString(R.string.automatic_payment_request_name, str);
                        }
                    }
                    return context.getString(R.string.collect_widget_name, str);
                }
                if (SFConstants.COLLECT.equalsIgnoreCase(lowerCase)) {
                    return context.getString(R.string.collect_widget_name, str);
                }
            }
            return context.getString(R.string.collect_widget_name, str);
        } catch (Exception e10) {
            e10.getMessage();
            return context.getString(R.string.collect_widget_name, str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class MY3jR implements Continuation {
        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
        }
    }
}
