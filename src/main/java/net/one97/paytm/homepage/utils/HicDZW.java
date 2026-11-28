package net.one97.paytm.homepage.utils;

import android.content.Context;
import androidx.lifecycle.VaiTyLF;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import net.one97.paytm.homepage.helper.H8UuVVi;
import net.one97.paytm.homepage.helper.ItX6BnZf;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p497q7.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class HicDZW {
    public static HomeResponse aXYSYCVY() {
        if (MY3jR.eLbhX59K().zDWsfFRp()) {
            return MY3jR.eLbhX59K().aXYSYCVY();
        }
        return null;
    }

    public static SFContainer eLbhX59K(VaiTyLF vaiTyLF, Context context, String str, ItX6BnZf itX6BnZf, String str2, Boolean bool, MetaDetails metaDetails) {
        VRequestModel vRequestModel;
        if (itX6BnZf.sMxPLer()) {
            HashMap map = new HashMap();
            map.put("https://assetscdn1.paytm.com/images/catalog/view_item/3168118/28637343087914704.png", Integer.valueOf(p229he.XbU7b.scan_and_pay));
            map.put("https://assetscdn1.paytm.com/images/catalog/view_item/3168119/28637387338675331.png", Integer.valueOf(p229he.XbU7b.to_mobile));
            map.put("https://assetscdn1.paytm.com/images/catalog/view_item/3168120/35726181055026177.png", Integer.valueOf(p229he.XbU7b.to_bank));
            map.put("https://assetscdn1.paytm.com/images/catalog/view_item/3168122/35726203694422578.png", Integer.valueOf(p229he.XbU7b.to_self));
            map.put("https://assetscdn1.paytm.com/images/wap/production/20251028/1761648756337.png", Integer.valueOf(p229he.XbU7b.scan_and_pay_dark));
            map.put("https://assetscdn1.paytm.com/images/wap/production/20251028/1761648774866.png", Integer.valueOf(p229he.XbU7b.to_mobile_dark));
            map.put("https://assetscdn1.paytm.com/images/wap/production/20251028/1761648794469.png", Integer.valueOf(p229he.XbU7b.to_bank_dark));
            map.put("https://assetscdn1.paytm.com/images/wap/production/20251028/1761648809315.png", Integer.valueOf(p229he.XbU7b.to_self_dark));
            vRequestModel = new VRequestModel(null, false, null, map, metaDetails);
            vRequestModel.setFlavourBypassAllowed(true);
            vRequestModel.setHomeExpEnabled(true);
            vRequestModel.setPaytmColorsSupported(true);
            vRequestModel.setRefreshableApiEnabled(false);
        } else {
            vRequestModel = new VRequestModel(str2, false, null);
        }
        return SFManager.INSTANCE.getInstance(vaiTyLF, new SFContainerModel(eszJ2B0a(context, str, itX6BnZf), "/", CJRCommonNetworkCall.VerticalId.HOME, SFUtils.BannerOrientation.HORIZONTAL, 1001, vRequestModel));
    }

    public static String eszJ2B0a(Context context, String str, ItX6BnZf itX6BnZf) {
        String str2 = str + Bv3FS.eLbhX59K(context, false) + "&device=android&resolution=" + p497q7.LNd998w.zDWsfFRp(context);
        if (itX6BnZf.zPJpxWz() == null) {
            return str2;
        }
        return str2 + "&flow_key=" + itX6BnZf.zPJpxWz();
    }

    public static void zDWsfFRp(H8UuVVi h8UuVVi, boolean z10) {
        MY3jR.eLbhX59K().oZ7qYn(h8UuVVi, z10);
    }
}
