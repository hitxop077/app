package net.one97.paytm.recharge.metro.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import androidx.appcompat.widget.W7Cnq5;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketQRItemModel;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.CWlPQz9u;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import org.json.JSONException;
import p298jm.HicDZW;
import p329km.XbU7b;
import p360lm.GU39Hcg;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class CJRMetroUtils {
    public static final int osx7Pl0E = 0;
    public static List rjljd6i;
    public static boolean zPJpxWz;
    public static final Companion eszJ2B0a = new Companion(null);
    public static final int aXYSYCVY = 4;
    public static final String eLbhX59K = "Trip Pass";
    public static final String zDWsfFRp = "Metro QR Ticket";
    public static final String ivfTYNl = "Store Value Pass";
    public static final int dUI84 = 1;
    public static final int oZ7qYn = 2;
    public static HashMap qLLw0g = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        MUMBAI_METRO_QR(0),
        MUMBAI_METRO_TP(1),
        MUMBAI_METRO_SVP(2),
        MUMBAI_METRO_SMC(3),
        NONE(4),
        MUMBAI_METRO_QR_TICKET(5),
        MUMBAI_METRO_TP_TICKET(6),
        MUMBAI_METRO_SVP_TICKET(7),
        SUB_METRO_HEADING(9),
        METRO_HEADING(8),
        METRO_ACTIVE_TRIP_PASS(10),
        METRO_ACTIVE_SVP(11),
        METRO_RECENTS_VIEW_TYPE(13),
        METRO_ACTIVE_QR_TICKET(12);

        private final int value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static final MY3jR Companion = new MY3jR(null);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int aXYSYCVY(String str) {
                if (Intrinsics.areEqual(str, RFQ3AA8.RETURN.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.OUTWARD.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.PENALTY.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.SJT.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.RJT.getValue())) {
                    return AAnYcst.MUMBAI_METRO_QR.getValue();
                }
                if (Intrinsics.areEqual(str, RFQ3AA8.SVP.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.STORE_VALUE.getValue())) {
                    return AAnYcst.MUMBAI_METRO_SVP.getValue();
                }
                return (Intrinsics.areEqual(str, MY3jR.TRIPPASS_10.getValue()) || Intrinsics.areEqual(str, MY3jR.TRIPPASS_30.getValue()) || Intrinsics.areEqual(str, MY3jR.TRIPPASS_45.getValue()) || Intrinsics.areEqual(str, MY3jR.TRIPPASS.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.TP.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.TRIP_PASS.getValue())) ? AAnYcst.MUMBAI_METRO_TP.getValue() : AAnYcst.NONE.getValue();
            }

            public final AAnYcst eLbhX59K(int i10) {
                AAnYcst aAnYcst = AAnYcst.MUMBAI_METRO_QR;
                if (i10 == aAnYcst.getValue()) {
                    return aAnYcst;
                }
                AAnYcst aAnYcst2 = AAnYcst.MUMBAI_METRO_SVP;
                if (i10 == aAnYcst2.getValue()) {
                    return aAnYcst2;
                }
                AAnYcst aAnYcst3 = AAnYcst.MUMBAI_METRO_TP;
                if (i10 == aAnYcst3.getValue()) {
                    return aAnYcst3;
                }
                AAnYcst aAnYcst4 = AAnYcst.MUMBAI_METRO_QR_TICKET;
                if (i10 == aAnYcst4.getValue()) {
                    return aAnYcst4;
                }
                AAnYcst aAnYcst5 = AAnYcst.MUMBAI_METRO_SVP_TICKET;
                if (i10 == aAnYcst5.getValue()) {
                    return aAnYcst5;
                }
                AAnYcst aAnYcst6 = AAnYcst.MUMBAI_METRO_TP_TICKET;
                if (i10 == aAnYcst6.getValue()) {
                    return aAnYcst6;
                }
                AAnYcst aAnYcst7 = AAnYcst.METRO_HEADING;
                if (i10 == aAnYcst7.getValue()) {
                    return aAnYcst7;
                }
                AAnYcst aAnYcst8 = AAnYcst.SUB_METRO_HEADING;
                if (i10 == aAnYcst8.getValue()) {
                    return aAnYcst8;
                }
                AAnYcst aAnYcst9 = AAnYcst.METRO_ACTIVE_TRIP_PASS;
                if (i10 == aAnYcst9.getValue()) {
                    return aAnYcst9;
                }
                AAnYcst aAnYcst10 = AAnYcst.METRO_ACTIVE_SVP;
                if (i10 == aAnYcst10.getValue()) {
                    return aAnYcst10;
                }
                AAnYcst aAnYcst11 = AAnYcst.METRO_ACTIVE_QR_TICKET;
                if (i10 == aAnYcst11.getValue()) {
                    return aAnYcst11;
                }
                AAnYcst aAnYcst12 = AAnYcst.METRO_RECENTS_VIEW_TYPE;
                return i10 == aAnYcst12.getValue() ? aAnYcst12 : AAnYcst.NONE;
            }

            public final String eszJ2B0a(String str) {
                if (Intrinsics.areEqual(str, RFQ3AA8.RETURN.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.OUTWARD.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.PENALTY.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.SJT.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.RJT.getValue())) {
                    return CJRMetroUtils.eszJ2B0a.osx7Pl0E();
                }
                if (Intrinsics.areEqual(str, RFQ3AA8.SVP.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.STORE_VALUE.getValue())) {
                    return CJRMetroUtils.eszJ2B0a.dUI84();
                }
                if (Intrinsics.areEqual(str, RFQ3AA8.TP.getValue()) || Intrinsics.areEqual(str, RFQ3AA8.TRIP_PASS.getValue())) {
                    return CJRMetroUtils.eszJ2B0a.oZ7qYn();
                }
                return null;
            }

            public MY3jR() {
            }
        }

        AAnYcst(int i10) {
            this.value = i10;
        }

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void gA0EO(Companion companion, Activity activity, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = SFMiYa.METRO_CATEGORY_ID;
            }
            companion.jdF33N(activity, str);
        }

        public final String aXYSYCVY(String str) {
            if (str == null) {
                return "";
            }
            String string = Long.toString(System.currentTimeMillis() / ((long) 1000), CharsKt.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String str2 = str + "{" + string + "||||}";
            return str2 == null ? "" : str2;
        }

        public final boolean bsO5Vo(List tickets) {
            Intrinsics.checkNotNullParameter(tickets, "tickets");
            ArrayList arrayList = new ArrayList();
            for (Object obj : tickets) {
                if (!TextUtils.isEmpty(((CJRActiveMetroTicketModel) obj).getPassId())) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                return true;
            }
            Iterator it2 = tickets.iterator();
            while (it2.hasNext()) {
                CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) it2.next();
                if (StringsKt.equals("PENALTY", cJRActiveMetroTicketModel.getType(), true)) {
                    return false;
                }
                if (cJRActiveMetroTicketModel.getQrCodes() == null) {
                    return !TextUtils.isEmpty(cJRActiveMetroTicketModel.getPassId());
                }
                Iterator<CJRActiveMetroTicketQRItemModel> it3 = cJRActiveMetroTicketModel.getQrCodes().iterator();
                while (it3.hasNext()) {
                    if (!StringsKt.equals("ACTIVE", it3.next().getStatus(), true)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public final boolean c1pvtY(CJROrderSummary cJROrderSummary, long j10) {
            if (eImdmIyv(cJROrderSummary, j10)) {
                return true;
            }
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            return gTMLoader.hOK23P5().contains(Long.valueOf(j10)) || gTMLoader.rrOpSI().contains(Long.valueOf(j10));
        }

        public final List ceTXybVl(List list, CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
            if ((cJROrderSummaryProductDetail != null ? Long.valueOf(cJROrderSummaryProductDetail.getId()) : null) != null && list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) it2.next();
                    if (cJRActiveMetroTicketModel.getProductId() == cJROrderSummaryProductDetail.getId()) {
                        CJRAttributes attributes = cJROrderSummaryProductDetail.getAttributes();
                        if ((attributes != null ? attributes.getIsDynamicQR() : null) != null) {
                            cJRActiveMetroTicketModel.setIsDynamicQR(cJROrderSummaryProductDetail.getAttributes().getIsDynamicQR());
                        }
                        CJRAttributes attributes2 = cJROrderSummaryProductDetail.getAttributes();
                        if ((attributes2 != null ? attributes2.getQrRefreshRateInSecs() : null) != null) {
                            cJRActiveMetroTicketModel.setQrRefreshRateInSecs(cJROrderSummaryProductDetail.getAttributes().getQrRefreshRateInSecs());
                        }
                    }
                }
            }
            return list;
        }

        public final void d3penA(boolean z10) {
            CJRMetroUtils.zPJpxWz = z10;
        }

        public final String dUI84() {
            return CJRMetroUtils.ivfTYNl;
        }

        public final boolean eImdmIyv(CJROrderSummary orderSummary, long j10) {
            CJROrderedCart cJROrderedCart;
            CJROrderSummaryProductDetail productDetail;
            CJRAttributes attributes;
            Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
            ArrayList<CJROrderedCart> orderedCartList = orderSummary.getOrderedCartList();
            return ((orderedCartList == null || (cJROrderedCart = orderedCartList.get(0)) == null || (productDetail = cJROrderedCart.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null) ? false : attributes.isMetroQrTicketFLow()) || GTMLoader.eszJ2B0a.m7KrVcu().contains(Long.valueOf(j10));
        }

        public final List eLbhX59K() {
            return CJRMetroUtils.rjljd6i;
        }

        public final boolean eTQUrp() {
            return CJRMetroUtils.zPJpxWz;
        }

        public final void egsKh(CJRActiveMetroTicketModel ticket, Context context) {
            Intrinsics.checkNotNullParameter(ticket, "ticket");
            Intrinsics.checkNotNullParameter(context, "context");
            List listJAM6dcNA = jAM6dcNA(context);
            if (listJAM6dcNA == null) {
                listJAM6dcNA = new ArrayList();
            }
            listJAM6dcNA.add(ticket);
            CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
            String strMdZSo = Lx1jI.mdZSo(context);
            Intrinsics.checkNotNullExpressionValue(strMdZSo, "getUserId(...)");
            aAnYcstAXYSYCVY.wtGiK9b(strMdZSo, new Gson().toJson(listJAM6dcNA), false);
            aAnYcstAXYSYCVY.wtGiK9b("metroActiveTickets", Lx1jI.mdZSo(context), false);
        }

        public final String eszJ2B0a(String str, int i10) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            Integer numValueOf = str != null ? Integer.valueOf(str.length()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() <= i10) {
                return str;
            }
            String strSubstring = str.substring(0, i10 - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring + SFMiYa.ELLIPSIZE;
        }

        public final void fk0tr(Context context, String userId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(userId, "userId");
            CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
            aAnYcstAXYSYCVY.wtGiK9b(userId, new Gson().toJson((JsonElement) null), false);
            aAnYcstAXYSYCVY.wtGiK9b("metroActiveTickets", userId, false);
        }

        public final String ivfTYNl(int i10) {
            if (i10 == uYRSwDm()) {
                return "metro_qr_ticket";
            }
            if (i10 == mTWLV()) {
                return "trip_pass";
            }
            return i10 == yxejkub() ? "store_value_pass" : "metro_qr_ticket";
        }

        public final List jAM6dcNA(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
            String strBsO5Vo = aAnYcstAXYSYCVY.bsO5Vo("metroActiveTickets", "", false);
            if (!TextUtils.isEmpty(strBsO5Vo) && !TextUtils.isEmpty(Lx1jI.mdZSo(context)) && !Lx1jI.mdZSo(context).equals(strBsO5Vo)) {
                Intrinsics.checkNotNull(strBsO5Vo);
                fk0tr(context, strBsO5Vo);
            }
            String strMdZSo = Lx1jI.mdZSo(context);
            Intrinsics.checkNotNullExpressionValue(strMdZSo, "getUserId(...)");
            try {
                return (List) new Gson().fromJson(aAnYcstAXYSYCVY.bsO5Vo(strMdZSo, "", false), new TypeToken<List<? extends CJRActiveMetroTicketModel>>() { // from class: net.one97.paytm.recharge.metro.utils.CJRMetroUtils$Companion$getTicketsFromSharedPreference$1
                }.getType());
            } catch (JSONException e10) {
                CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
                return null;
            }
        }

        public final void jdF33N(Activity activity, String categoryId) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            AL02fFI.fk0tr(null, true, activity);
            CJRRechargeUtilities.INSTANCE.launchDeeplinkOnRecreate(activity, categoryId, null);
        }

        public final boolean mK94T(Context context, String categoryId, long j10) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            if (gTMLoader.rE2D9ww(context).contains(Long.valueOf(j10))) {
                return true;
            }
            if (gTMLoader.m7KrVcu().contains(Long.valueOf(j10))) {
                return gTMLoader.h50zL1N(Long.valueOf(j10));
            }
            return false;
        }

        public final int mTWLV() {
            return CJRMetroUtils.dUI84;
        }

        public final boolean n84TFkA9(Activity activity, CJROrderSummary orderSummary, long j10, long j11, String str) {
            String string;
            CJROrderedCart cJROrderedCart;
            CJROrderSummaryProductDetail productDetail;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
            ArrayList<CJROrderedCart> orderedCartList = orderSummary.getOrderedCartList();
            if (orderedCartList == null || (cJROrderedCart = orderedCartList.get(0)) == null || (productDetail = cJROrderedCart.getProductDetail()) == null || (string = Long.valueOf(productDetail.getCategoryId()).toString()) == null) {
                string = "-1";
            }
            if (!c1pvtY(orderSummary, j10) && !mK94T(activity, string, j10)) {
                return false;
            }
            Intent intentPutExtra = new Intent(activity, (Class<?>) AJRechargeOrderSummaryActivity.class).putExtra("Order_summary", orderSummary);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            Intent intent = activity.getIntent();
            if ((intent != null ? intent.getExtras() : null) != null) {
                Intent intent2 = activity.getIntent();
                Bundle extras = intent2 != null ? intent2.getExtras() : null;
                Intrinsics.checkNotNull(extras);
                intentPutExtra.putExtras(extras);
            }
            intentPutExtra.addFlags(536870912);
            activity.startActivity(intentPutExtra);
            return true;
        }

        public final boolean nyeBEo(List tickets) {
            Intrinsics.checkNotNullParameter(tickets, "tickets");
            List list = tickets;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((CJRActiveMetroTicketModel) it2.next()).getType());
            }
            return arrayList.contains(RFQ3AA8.RETURN.getValue());
        }

        public final String oZ7qYn() {
            return CJRMetroUtils.eLbhX59K;
        }

        public final String osx7Pl0E() {
            return CJRMetroUtils.zDWsfFRp;
        }

        public final int oyaOvpOs(CJRActiveMetroTicketModel cJRActiveMetroTicketModel) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.STORE_VALUE;
            if (!StringsKt.equals(rfq3aa8.getValue(), cJRActiveMetroTicketModel != null ? cJRActiveMetroTicketModel.getProductType() : null, true)) {
                RFQ3AA8 rfq3aa9 = RFQ3AA8.SVP;
                if (!StringsKt.equals(rfq3aa9.getValue(), cJRActiveMetroTicketModel != null ? cJRActiveMetroTicketModel.getProductType() : null, true)) {
                    if (!StringsKt.equals(rfq3aa8.getValue(), cJRActiveMetroTicketModel != null ? cJRActiveMetroTicketModel.getSubType() : null, true)) {
                        if (!StringsKt.equals(rfq3aa9.getValue(), cJRActiveMetroTicketModel != null ? cJRActiveMetroTicketModel.getSubType() : null, true)) {
                            RFQ3AA8 rfq3aa10 = RFQ3AA8.TRIP_PASS;
                            if (!StringsKt.equals(rfq3aa10.getValue(), cJRActiveMetroTicketModel != null ? cJRActiveMetroTicketModel.getProductType() : null, true)) {
                                RFQ3AA8 rfq3aa11 = RFQ3AA8.TP;
                                if (!StringsKt.equals(rfq3aa11.getValue(), cJRActiveMetroTicketModel != null ? cJRActiveMetroTicketModel.getProductType() : null, true)) {
                                    if (!StringsKt.equals(rfq3aa10.getValue(), cJRActiveMetroTicketModel != null ? cJRActiveMetroTicketModel.getSubType() : null, true)) {
                                        if (!StringsKt.equals(rfq3aa11.getValue(), cJRActiveMetroTicketModel != null ? cJRActiveMetroTicketModel.getSubType() : null, true)) {
                                            return uYRSwDm();
                                        }
                                    }
                                }
                            }
                            return mTWLV();
                        }
                    }
                }
            }
            return yxejkub();
        }

        public final HashMap q1ORKN(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            int iAXYSYCVY = AAnYcst.Companion.aXYSYCVY(str);
            if (iAXYSYCVY == AAnYcst.MUMBAI_METRO_SVP.getValue()) {
                map.put(0, context.getString(Gyx10a.mm_qr_detail_balance_left));
                map.put(1, context.getString(Gyx10a.mm_qr_detail_expire_on));
                map.put(2, context.getString(Gyx10a.mm_qr_detail_reference_id));
                map.put(3, context.getString(Gyx10a.mm_qr_detail_trip_id));
                return map;
            }
            if (iAXYSYCVY != AAnYcst.MUMBAI_METRO_TP.getValue()) {
                map.put(0, context.getString(Gyx10a.mm_qr_detail_issued_on));
                map.put(1, context.getString(Gyx10a.mm_qr_detail_reference_id));
                map.put(2, context.getString(Gyx10a.mm_qr_detail_trip_id));
                return map;
            }
            map.put(0, context.getString(Gyx10a.mm_qr_detail_trip_remaining));
            map.put(1, context.getString(Gyx10a.mm_qr_detail_expire_on));
            map.put(2, context.getString(Gyx10a.mm_qr_detail_amount_paid));
            map.put(3, context.getString(Gyx10a.mm_qr_detail_reference_id));
            map.put(4, context.getString(Gyx10a.mm_qr_detail_trip_id));
            return map;
        }

        public final SpannableString qLLw0g(Context context, String str, String str2, String str3, String str4, boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            int iAXYSYCVY = AAnYcst.Companion.aXYSYCVY(str);
            int value = AAnYcst.MUMBAI_METRO_SVP.getValue();
            String str5 = Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
            if (iAXYSYCVY == value) {
                int i10 = Gyx10a.metro_mumbai_balance;
                if (str4 != null) {
                    str5 = str4;
                }
                return new SpannableString(context.getString(i10, str5));
            }
            if (iAXYSYCVY == AAnYcst.MUMBAI_METRO_TP.getValue()) {
                int i11 = Gyx10a.metro_mumbai_station;
                String str6 = eszJ2B0a(str2, 12) + "  ";
                if (str6 == null) {
                    str6 = Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
                }
                String strEszJ2B0a = eszJ2B0a(str3, 12);
                if (strEszJ2B0a != null) {
                    str5 = strEszJ2B0a;
                }
                SpannableString spannableString = new SpannableString(context.getString(i11, str6, "  " + str5));
                String string = context.getString(i11, "", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = spannableString.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string2, string, 0, false, 6, (Object) null);
                Drawable drawableELbhX59K = W7Cnq5.aXYSYCVY().eLbhX59K(context, Bv3FS.ic_trip_pass_arrow);
                if (z10) {
                    drawableELbhX59K.setBounds(0, 0, Lx1jI.bsO5Vo(25), Lx1jI.bsO5Vo(25));
                } else {
                    drawableELbhX59K.setBounds(0, 0, Lx1jI.bsO5Vo(20), Lx1jI.bsO5Vo(20));
                }
                spannableString.setSpan(new ImageSpan(drawableELbhX59K), iIndexOf$default, string.length() + iIndexOf$default, 33);
                return spannableString;
            }
            int i12 = Gyx10a.metro_mumbai_station;
            String str7 = eszJ2B0a(str2, 12) + "  ";
            if (str7 == null) {
                str7 = Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
            }
            String strEszJ2B0a2 = eszJ2B0a(str3, 12);
            if (strEszJ2B0a2 != null) {
                str5 = strEszJ2B0a2;
            }
            SpannableString spannableString2 = new SpannableString(context.getString(i12, str7, "  " + str5));
            String string3 = context.getString(i12, "", "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = spannableString2.toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) string4, string3, 0, false, 6, (Object) null);
            Drawable drawableELbhX59K2 = W7Cnq5.aXYSYCVY().eLbhX59K(context, Bv3FS.ic_to_arrow);
            if (z10) {
                drawableELbhX59K2.setBounds(0, 0, Lx1jI.bsO5Vo(25), Lx1jI.bsO5Vo(25));
            } else {
                drawableELbhX59K2.setBounds(0, 0, Lx1jI.bsO5Vo(16), Lx1jI.bsO5Vo(16));
            }
            spannableString2.setSpan(new ImageSpan(drawableELbhX59K2), iIndexOf$default2, string3.length() + iIndexOf$default2, 33);
            return spannableString2;
        }

        public final List rJCQt16(List list, List list2) {
            int size = list != null ? list.size() : 0;
            int size2 = list2 != null ? list2.size() : 0;
            ArrayList arrayList = new ArrayList(size + size2);
            if (size > 0) {
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) it2.next();
                        List<CJRActiveMetroTicketQRItemModel> qrCodes = cJRActiveMetroTicketModel.getQrCodes();
                        if (qrCodes != null) {
                            Iterator<T> it3 = qrCodes.iterator();
                            while (it3.hasNext()) {
                                ((CJRActiveMetroTicketQRItemModel) it3.next()).setPenaltyTicket(StringsKt.equals("PENALTY", cJRActiveMetroTicketModel.getType(), true));
                            }
                        }
                    }
                }
                Intrinsics.checkNotNull(list);
                arrayList.addAll(list);
            }
            if (size2 > 0) {
                if (list2 != null) {
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        ((CJRActiveMetroTicketModel) it4.next()).setPass(true);
                    }
                }
                Intrinsics.checkNotNull(list2);
                arrayList.addAll(list2);
            }
            if (arrayList.size() > 0) {
                return arrayList;
            }
            return null;
        }

        public final HicDZW rjljd6i(Context context, long j10) {
            Intrinsics.checkNotNullParameter(context, "context");
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            if (gTMLoader.rE2D9ww(context).contains(Long.valueOf(j10))) {
                return new p329km.HicDZW(new XbU7b(), new GU39Hcg(context));
            }
            if (gTMLoader.m7KrVcu().contains(Long.valueOf(j10))) {
                return gTMLoader.h50zL1N(Long.valueOf(j10)) ? new p329km.GU39Hcg(new XbU7b(), new GU39Hcg(context)) : new Tl.MY3jR(new XbU7b(), new GU39Hcg(context));
            }
            return new Tl.MY3jR(new XbU7b(), new GU39Hcg(context));
        }

        public final Integer rtsRj(CJRActiveMetroTicketModel ticketModel) {
            Intrinsics.checkNotNullParameter(ticketModel, "ticketModel");
            try {
                List listELbhX59K = CJRMetroUtils.eszJ2B0a.eLbhX59K();
                if (listELbhX59K == null) {
                    return null;
                }
                int size = listELbhX59K.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (ticketModel.getProductId() == ((CJRActiveMetroTicketModel) listELbhX59K.get(i10)).getProductId() && ((CJRActiveMetroTicketModel) listELbhX59K.get(i10)).getQrCodes() == null) {
                        return Integer.valueOf(((CJRActiveMetroTicketModel) listELbhX59K.get(i10)).getBalanceTrip_2());
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            return 0;
        }

        public final boolean sMxPLer(String categoryId) {
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            List list = (List) GTMLoader.eszJ2B0a.q1ORKN().get(SFMiYa.URL_TYPE_METRO);
            if (list != null) {
                return list.contains(categoryId);
            }
            return false;
        }

        public final HashMap uTIfLNK0(Context context, String str, CJRActiveMetroTicketModel ticket, CJRActiveMetroTicketQRItemModel qrCode, String balanceAmount) {
            String amount;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(ticket, "ticket");
            Intrinsics.checkNotNullParameter(qrCode, "qrCode");
            Intrinsics.checkNotNullParameter(balanceAmount, "balanceAmount");
            HashMap map = new HashMap();
            int iAXYSYCVY = AAnYcst.Companion.aXYSYCVY(str);
            if (iAXYSYCVY == AAnYcst.MUMBAI_METRO_SVP.getValue()) {
                map.put(0, context.getString(Gyx10a.rupees_amount_re, balanceAmount));
                map.put(1, qrCode.getExpiry());
                map.put(2, qrCode.getOperatorRefId());
                map.put(3, qrCode.getQrCodeId());
                return map;
            }
            if (iAXYSYCVY != AAnYcst.MUMBAI_METRO_TP.getValue()) {
                map.put(0, qrCode.getIssuedOn());
                map.put(1, qrCode.getOperatorRefId());
                map.put(2, qrCode.getQrCodeId());
                return map;
            }
            try {
                amount = qrCode.getAmount();
            } catch (Exception e10) {
                CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
                amount = "0";
            }
            map.put(0, String.valueOf(ticket.getBalanceTrip_2()));
            map.put(1, qrCode.getExpiry());
            map.put(2, context.getString(Gyx10a.rupees_amount_re, amount));
            map.put(3, qrCode.getOperatorRefId());
            map.put(4, qrCode.getQrCodeId());
            return map;
        }

        public final int uYRSwDm() {
            return CJRMetroUtils.osx7Pl0E;
        }

        public final int yxejkub() {
            return CJRMetroUtils.oZ7qYn;
        }

        public final void z3luKc(String prevQrCodeId, CJRActiveMetroTicketModel newtTicket, Context context) {
            Intrinsics.checkNotNullParameter(prevQrCodeId, "prevQrCodeId");
            Intrinsics.checkNotNullParameter(newtTicket, "newtTicket");
            Intrinsics.checkNotNullParameter(context, "context");
            List listJAM6dcNA = jAM6dcNA(context);
            if (listJAM6dcNA != null) {
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listJAM6dcNA);
                Iterator it2 = copyOnWriteArraySet.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) it2.next();
                    if (!TextUtils.isEmpty(prevQrCodeId) && cJRActiveMetroTicketModel.getQrCodes() != null) {
                        for (CJRActiveMetroTicketQRItemModel cJRActiveMetroTicketQRItemModel : cJRActiveMetroTicketModel.getQrCodes()) {
                            if (prevQrCodeId.equals(cJRActiveMetroTicketQRItemModel.getQrCodeId())) {
                                if (cJRActiveMetroTicketModel.getQrCodes().size() == 1) {
                                    copyOnWriteArraySet.remove(cJRActiveMetroTicketModel);
                                } else {
                                    cJRActiveMetroTicketModel.getQrCodes().remove(cJRActiveMetroTicketQRItemModel);
                                }
                                copyOnWriteArraySet.add(newtTicket);
                                CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
                                Context applicationContext = context.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
                                String strMdZSo = Lx1jI.mdZSo(context);
                                Intrinsics.checkNotNullExpressionValue(strMdZSo, "getUserId(...)");
                                aAnYcstAXYSYCVY.wtGiK9b(strMdZSo, new Gson().toJson(copyOnWriteArraySet), false);
                                aAnYcstAXYSYCVY.wtGiK9b("metroActiveTickets", Lx1jI.mdZSo(context), false);
                                return;
                            }
                        }
                    }
                }
            }
        }

        public final String zDWsfFRp(CJRActiveMetroTicketModel ticketModel) {
            Intrinsics.checkNotNullParameter(ticketModel, "ticketModel");
            try {
                List listELbhX59K = CJRMetroUtils.eszJ2B0a.eLbhX59K();
                if (listELbhX59K == null) {
                    return null;
                }
                int size = listELbhX59K.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (ticketModel.getProductId() == ((CJRActiveMetroTicketModel) listELbhX59K.get(i10)).getProductId() && ((CJRActiveMetroTicketModel) listELbhX59K.get(i10)).getQrCodes() == null) {
                        return ((CJRActiveMetroTicketModel) listELbhX59K.get(i10)).getBalanceAmount();
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            return null;
        }

        public final String zPJpxWz(String str) {
            String lowerCase;
            if (str != null) {
                lowerCase = str.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            String lowerCase2 = SFMiYa.MUMBAI_METRO.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                String lowerCase3 = "MUMBAI_METRO".toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                return lowerCase3;
            }
            String lowerCase4 = "Delhi Metro".toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase4)) {
                String lowerCase5 = "DELHI_METRO".toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                return lowerCase5;
            }
            String lowerCase6 = "Hyderabad Metro".toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase6)) {
                String lowerCase7 = "HYDERABAD_METRO".toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                return lowerCase7;
            }
            String lowerCase8 = "MUMBAI_METRO".toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase8)) {
                String lowerCase9 = "MUMBAI_METRO".toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase9, "toLowerCase(...)");
                return lowerCase9;
            }
            String lowerCase10 = "DELHI_METRO".toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase10, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase10)) {
                String lowerCase11 = "DELHI_METRO".toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase11, "toLowerCase(...)");
                return lowerCase11;
            }
            String lowerCase12 = "HYDERABAD_METRO".toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase12, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase12)) {
                String lowerCase13 = "HYDERABAD_METRO".toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase13, "toLowerCase(...)");
                return lowerCase13;
            }
            String lowerCase14 = SFMiYa.URL_TYPE_METRO.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase14, "toLowerCase(...)");
            return lowerCase14;
        }

        public Companion() {
        }

        public final boolean wtGiK9b(String expiryDateString) {
            Intrinsics.checkNotNullParameter(expiryDateString, "expiryDateString");
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
            Date time = calendar.getTime();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(lkIInf.NrLmyhKkXO);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
            try {
                return time.after(simpleDateFormat.parse(expiryDateString));
            } catch (ParseException e10) {
                e10.getMessage();
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        RETURN("RETURN"),
        OUTWARD("OUTWARD"),
        PENALTY("PENALTY"),
        NONE("NA"),
        QR("DELHI_METRO_QR"),
        SJT("DELHI_METRO_SJT"),
        TRIPPASS_10("DELHI_METRO_TP_10"),
        TRIPPASS_30("DELHI_METRO_TP_30"),
        TRIPPASS_45("DELHI_METRO_TP_45"),
        TRIPPASS("DELHI_METRO_TP");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        MY3jR(String str) {
            this.value = str;
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        RETURN("RETURN"),
        OUTWARD("OUTWARD"),
        PENALTY("PENALTY"),
        SJT("MUMBAI_METRO_SJT"),
        RJT("MUMBAI_METRO_RJT"),
        SVP("MUMBAI_METRO_SVP"),
        TP("MUMBAI_METRO_TP"),
        STORE_VALUE("STORE_VALUE"),
        TRIP_PASS("TRIP_PASS"),
        QR("MUMBAI_METRO_QR"),
        NONE("NA");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        RFQ3AA8(String str) {
            this.value = str;
        }

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }
}
