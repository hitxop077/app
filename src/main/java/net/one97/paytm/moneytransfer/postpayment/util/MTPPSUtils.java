package net.one97.paytm.moneytransfer.postpayment.util;

import Ef.ErrorMessageConfigModel;
import Je.GU39Hcg;
import Qf.MY3jR;
import android.app.Activity;
import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.postpayment.util.MTPPSUtils;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MTPPSUtils {
    public static final MTPPSUtils eszJ2B0a = new MTPPSUtils();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: Kf.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MTPPSUtils.aXYSYCVY();
        }
    });
    public static final int eLbhX59K = 8;

    public static final HashMap aXYSYCVY() {
        return eszJ2B0a.ivfTYNl();
    }

    public final void eLbhX59K(Activity activity, Context context, String number, PostPaymentTransactionUIDataModel data, String str) {
        TxnMeta txnMeta;
        TxnReferenceInfo txnReferenceInfo;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(data, "data");
        if (number.equals(data.getTxnId())) {
            GU39Hcg.zDWsfFRp(activity, "transaction_id", number);
            String string = context.getString(XR9Xco.txn_id_copy_msg);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ExtensionsKt.fk0tr(activity, string, 0, 2, null);
            return;
        }
        ArrayList<TxnMeta> txnMeta2 = data.getTxnMeta();
        if (number.equals((txnMeta2 == null || (txnMeta = (TxnMeta) CollectionsKt.getOrNull(txnMeta2, 0)) == null || (txnReferenceInfo = txnMeta.getTxnReferenceInfo()) == null) ? null : txnReferenceInfo.getUmnNo())) {
            GU39Hcg.zDWsfFRp(activity, "umn_id", number);
            String string2 = context.getString(XR9Xco.umn_id_copy_msg);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ExtensionsKt.fk0tr(activity, string2, 0, 2, null);
            return;
        }
        if (number.equals(str)) {
            GU39Hcg.zDWsfFRp(activity, "order_id", number);
            String string3 = context.getString(XR9Xco.order_id_copy_msg);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            ExtensionsKt.fk0tr(activity, string3, 0, 2, null);
            return;
        }
        GU39Hcg.zDWsfFRp(activity, "reference_id", number);
        if (O5Z56VT6.eszJ2B0a.isSuccessScreenRevampEnabled(context, data)) {
            String string4 = context.getString(XR9Xco.ref_no_copy_msg);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            MY3jR.eLbhX59K(activity, string4);
        } else {
            String string5 = context.getString(XR9Xco.ref_id_copy_msg);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            ExtensionsKt.fk0tr(activity, string5, 0, 2, null);
        }
    }

    public final HashMap ivfTYNl() {
        HashMap map = new HashMap();
        try {
            Gson gson = new Gson();
            Type type = new TypeToken<List<? extends ErrorMessageConfigModel>>() { // from class: net.one97.paytm.moneytransfer.postpayment.util.MTPPSUtils$getErrorMessageForPPS$listType$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            List<ErrorMessageConfigModel> list = (List) gson.fromJson(UhFXwfhx.pOWyalWZ.q1ORKN().p6iT88D(), type);
            if (list != null && !list.isEmpty()) {
                for (ErrorMessageConfigModel errorMessageConfigModel : list) {
                    Set<String> errorCodes = errorMessageConfigModel.getErrorCodes();
                    if (errorCodes != null && !errorCodes.isEmpty()) {
                        Iterator<String> it2 = errorMessageConfigModel.getErrorCodes().iterator();
                        while (it2.hasNext()) {
                            map.put(it2.next(), errorMessageConfigModel);
                        }
                    }
                }
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return map;
    }

    public final HashMap zDWsfFRp() {
        return (HashMap) aXYSYCVY.getValue();
    }
}
