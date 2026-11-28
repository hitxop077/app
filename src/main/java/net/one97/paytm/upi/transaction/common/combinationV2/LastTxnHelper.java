package net.one97.paytm.upi.transaction.common.combinationV2;

import C6.AAnYcst;
import android.content.Context;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.UvR31Td;
import net.one97.paytm.upi.transaction.common.combinationV2.LastTxnHelper;
import net.one97.paytm.upi.transaction.common.models.VVpVRy;
import p751yo.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LastTxnHelper {
    public static final LastTxnHelper eszJ2B0a = new LastTxnHelper();

    public static final Unit zDWsfFRp(Context context, RFQ3AA8 rfq3aa8, List list) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        AAnYcst aAnYcstAXYSYCVY = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : QLaNltKD.eszJ2B0a.aXYSYCVY(applicationContext);
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<RFQ3AA8>>() { // from class: net.one97.paytm.upi.transaction.common.combinationV2.LastTxnHelper$saveLastTxnDetail$1$txnTypeToken$1
        }.getType();
        if (Intrinsics.areEqual(rfq3aa8.getTxnStatus(), VVpVRy.SUCCESS.getValue())) {
            int iEGN7m5 = UpiGTMLoader.pv6OM().eGN7m5();
            ArrayList arrayList = (ArrayList) gson.fromJson(aAnYcstAXYSYCVY != null ? aAnYcstAXYSYCVY.bsO5Vo("pps_success_txn_bucket", null, false) : null, type);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            LinkedList linkedList = new LinkedList(arrayList);
            linkedList.addFirst(rfq3aa8);
            if (aAnYcstAXYSYCVY != null) {
                aAnYcstAXYSYCVY.wtGiK9b("pps_success_txn_bucket", gson.toJson(linkedList.subList(0, Math.min(linkedList.size(), iEGN7m5))), false);
            }
        } else {
            int iSupclA = UpiGTMLoader.pv6OM().supclA();
            ArrayList arrayList2 = (ArrayList) gson.fromJson(aAnYcstAXYSYCVY != null ? aAnYcstAXYSYCVY.bsO5Vo("pps_failed_txn_bucket", null, false) : null, type);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            LinkedList linkedList2 = new LinkedList(arrayList2);
            linkedList2.addFirst(rfq3aa8);
            if (aAnYcstAXYSYCVY != null) {
                aAnYcstAXYSYCVY.wtGiK9b("pps_failed_txn_bucket", gson.toJson(linkedList2.subList(0, Math.min(linkedList2.size(), iSupclA))), false);
            }
        }
        return Unit.INSTANCE;
    }

    public final void eLbhX59K(final Context context, final RFQ3AA8 lastTxnDetailModel) {
        Intrinsics.checkNotNullParameter(lastTxnDetailModel, "lastTxnDetailModel");
        try {
            UpiUtilsKT.eszJ2B0a.aB0u11(new Object[]{lastTxnDetailModel.getSenderAccountType(), lastTxnDetailModel.getReceiverIdValue(), lastTxnDetailModel.getTxnAmount(), Intrinsics.areEqual(lastTxnDetailModel.getPaymentMode(), UvR31Td.PAYMENT_TYPE_UPI.getType()) ? lastTxnDetailModel.getSenderAccRefId() : ""}, new Function1() { // from class: to.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LastTxnHelper.zDWsfFRp(context, lastTxnDetailModel, (List) obj);
                }
            });
        } catch (Exception e10) {
            O0DWnU.aXYSYCVY("LastTxn", e10.getMessage());
        }
    }

    public final ArrayList aXYSYCVY(Context context) {
        Context applicationContext;
        String str = DxFIWmn.dwWfrXfLQi;
        ArrayList arrayList = new ArrayList();
        AAnYcst aAnYcstAXYSYCVY = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : QLaNltKD.eszJ2B0a.aXYSYCVY(applicationContext);
        try {
            Gson gson = new Gson();
            Type type = new TypeToken<ArrayList<RFQ3AA8>>() { // from class: net.one97.paytm.upi.transaction.common.combinationV2.LastTxnHelper$getLastTxnDetails$txnTypeToken$1
            }.getType();
            ArrayList arrayList2 = (ArrayList) gson.fromJson(aAnYcstAXYSYCVY != null ? aAnYcstAXYSYCVY.bsO5Vo(str, null, false) : null, type);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            ArrayList arrayList3 = (ArrayList) gson.fromJson(aAnYcstAXYSYCVY != null ? aAnYcstAXYSYCVY.bsO5Vo("pps_failed_txn_bucket", null, false) : null, type);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
            }
            arrayList.addAll(arrayList2);
            arrayList.addAll(arrayList3);
            return arrayList;
        } catch (Exception unused) {
            if (aAnYcstAXYSYCVY != null) {
                aAnYcstAXYSYCVY.oZ7qYn(str, false);
            }
            if (aAnYcstAXYSYCVY != null) {
                aAnYcstAXYSYCVY.oZ7qYn("pps_failed_txn_bucket", false);
            }
            return arrayList;
        }
    }
}
