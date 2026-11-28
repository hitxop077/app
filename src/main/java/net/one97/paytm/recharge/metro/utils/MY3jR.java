package net.one97.paytm.recharge.metro.utils;

import Ml.JQAVH;
import Nl.LNd998w;
import android.content.Context;
import android.net.Uri;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.recharge.common.utils.BgOcqi;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: net.one97.paytm.recharge.metro.utils.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1959MY3jR implements JQAVH {
        public final /* synthetic */ JQAVH njNibPNp;

        public C1959MY3jR(JQAVH jqavh) {
            this.njNibPNp = jqavh;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            this.njNibPNp.pz7TsV(str, i10, iJRPaytmDataModel, networkCustomError, obj);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof CJRActiveMetroTicketModel)) {
                this.njNibPNp.sisiEl(str, null, obj);
            } else {
                this.njNibPNp.sisiEl(str, (CJRActiveMetroTicketModel) iJRPaytmDataModel, obj);
            }
        }
    }

    public static void eszJ2B0a(String str, Context context, String str2, String str3, JQAVH jqavh, Object obj) {
        BgOcqi.eszJ2B0a.eszJ2B0a(str, obj);
        String strETQUrp = GTMLoader.eszJ2B0a.eTQUrp();
        if (strETQUrp.isEmpty()) {
            jqavh.sisiEl(str, null, obj);
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse(strETQUrp).buildUpon();
        builderBuildUpon.appendQueryParameter("passId", str2);
        builderBuildUpon.appendQueryParameter("order_id", str3);
        builderBuildUpon.appendQueryParameter(SFMiYa.CUSTOMER_ID_KEY, Lx1jI.mdZSo(context));
        builderBuildUpon.toString();
        HashMap map = new HashMap();
        map.put("sso_token", VVpVRy.zDWsfFRp(context));
        LNd998w.zDWsfFRp(context).eszJ2B0a(new Nl.AAnYcst(str, builderBuildUpon.toString(), new C1959MY3jR(jqavh), new CJRActiveMetroTicketModel(), map, obj));
    }
}
