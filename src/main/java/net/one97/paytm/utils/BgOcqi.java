package net.one97.paytm.utils;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import net.one97.paytm.common.entity.shopping.WishList;
import net.one97.paytm.common.entity.shopping.WishListProduct;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BgOcqi {
    public static ArrayList eszJ2B0a = new ArrayList();

    public static void aXYSYCVY(Context context) {
        CPitRVD.aXYSYCVY(context.getApplicationContext()).wtGiK9b(p497q7.SFMiYa.KEY_WISH_LIST_RESPONSE, null, true);
    }

    public static void eLbhX59K(Context context, PaytmCommonApiListener paytmCommonApiListener) {
        String strAJzbOa5L = GTMLoader.pGHyP().aJzbOa5L();
        if (TextUtils.isEmpty(strAJzbOa5L)) {
            return;
        }
        p601tl.LNd998w.aXYSYCVY(context, p497q7.Bv3FS.osx7Pl0E(strAJzbOa5L, context), paytmCommonApiListener, p497q7.LNd998w.aXYSYCVY(new HashMap(), context), null, CJRCommonNetworkCall.MethodType.GET, null, new WishList(), CJRCommonNetworkCall.VerticalId.MALL, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
    }

    public static void ivfTYNl(Context context) {
        CPitRVD.aXYSYCVY(context.getApplicationContext()).wtGiK9b(p497q7.SFMiYa.KEY_WISH_LIST_RESPONSE, new Gson().toJson(eszJ2B0a), true);
    }

    public static void osx7Pl0E(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            eszJ2B0a.add(((WishListProduct) it2.next()).getProductId());
        }
    }

    public static void zDWsfFRp(Context context) {
        if (p497q7.LNd998w.iQPti(context)) {
            eLbhX59K(context, new MY3jR(context));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Context njNibPNp;

        public MY3jR(Context context) {
            this.njNibPNp = context;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            WishList wishList;
            if (!(iJRPaytmDataModel instanceof WishList) || (wishList = (WishList) iJRPaytmDataModel) == null) {
                return;
            }
            BgOcqi.osx7Pl0E(wishList.getmProduct());
            BgOcqi.ivfTYNl(this.njNibPNp);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }
}
