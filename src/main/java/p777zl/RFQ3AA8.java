package p777zl;

import C6.AAnYcst;
import Ml.JQAVH;
import Nl.LNd998w;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.paytm.recharge.common.utils.CWlPQz9u;
import net.one97.paytm.recharge.common.utils.EY5bX;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionCheckModel;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 implements JQAVH {
    public static final MY3jR fdmP9GD = new MY3jR(null);
    public static final int vskcqLTQ = 2;
    public Context gmzPK;
    public final String njNibPNp;
    public N1vNRFSd vo5p9AUA;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 aXYSYCVY(Context context, N1vNRFSd listener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(listener, "listener");
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            rfq3aa8.vo5p9AUA = listener;
            rfq3aa8.gmzPK = context;
            return rfq3aa8;
        }

        public final int eszJ2B0a() {
            return RFQ3AA8.vskcqLTQ;
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8() {
        String simpleName = RFQ3AA8.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.njNibPNp = simpleName;
        this.xINpNt2d = 1;
    }

    public final void ivfTYNl(String tag, String rechargeNumber, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(rechargeNumber, "rechargeNumber");
        String strHtsFy = GTMLoader.eszJ2B0a.htsFy();
        CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
        Context context = this.gmzPK;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        String CUSTOMER_ID_SMS = SFMiYa.CUSTOMER_ID_SMS;
        Intrinsics.checkNotNullExpressionValue(CUSTOMER_ID_SMS, "CUSTOMER_ID_SMS");
        String strBsO5Vo = aAnYcstAXYSYCVY.bsO5Vo(CUSTOMER_ID_SMS, "", true);
        Context context3 = this.gmzPK;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context3 = null;
        }
        if (!EY5bX.ivfTYNl(context3) || TextUtils.isEmpty(strBsO5Vo)) {
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse(strHtsFy).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        String string = LNd998w.eszJ2B0a(LNd998w.eszJ2B0a(builderBuildUpon, SFMiYa.CUST_ID, strBsO5Vo), "rech_num", rechargeNumber).build().toString();
        if (URLUtil.isValidUrl(string)) {
            HashMap map = new HashMap();
            Context context4 = this.gmzPK;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context4 = null;
            }
            HashMap mapOsx7Pl0E = Lx1jI.osx7Pl0E(map, context4);
            Context context5 = this.gmzPK;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context2 = context5;
            }
            LNd998w.zDWsfFRp(context2).eszJ2B0a(new Nl.AAnYcst(tag, string, this, new CJRAutomaticSubscriptionCheckModel(), mapOsx7Pl0E, obj));
        }
    }

    @Override // Ml.JQAVH
    public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        N1vNRFSd n1vNRFSd = this.vo5p9AUA;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListener");
            n1vNRFSd = null;
        }
        n1vNRFSd.aXYSYCVY();
    }

    public final void zDWsfFRp(CJRAutomaticSubscriptionCheckModel cJRAutomaticSubscriptionCheckModel) {
        Integer status = cJRAutomaticSubscriptionCheckModel.getStatus();
        int i10 = this.zYD7SXW6;
        N1vNRFSd n1vNRFSd = null;
        if (status != null && status.intValue() == i10) {
            N1vNRFSd n1vNRFSd2 = this.vo5p9AUA;
            if (n1vNRFSd2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mListener");
                n1vNRFSd2 = null;
            }
            n1vNRFSd2.eszJ2B0a(false, null, cJRAutomaticSubscriptionCheckModel.getStatus());
            return;
        }
        int i11 = this.xINpNt2d;
        if (status == null || status.intValue() != i11) {
            int i12 = vskcqLTQ;
            if (status == null || status.intValue() != i12) {
                N1vNRFSd n1vNRFSd3 = this.vo5p9AUA;
                if (n1vNRFSd3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mListener");
                } else {
                    n1vNRFSd = n1vNRFSd3;
                }
                n1vNRFSd.aXYSYCVY();
                return;
            }
        }
        N1vNRFSd n1vNRFSd4 = this.vo5p9AUA;
        if (n1vNRFSd4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListener");
        } else {
            n1vNRFSd = n1vNRFSd4;
        }
        n1vNRFSd.eszJ2B0a(true, cJRAutomaticSubscriptionCheckModel.getMessage(), cJRAutomaticSubscriptionCheckModel.getStatus());
    }

    @Override // Ml.JQAVH
    public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
        Intrinsics.checkNotNullParameter(str, gVZkz.Pdf);
        if (iJRPaytmDataModel instanceof CJRAutomaticSubscriptionCheckModel) {
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionCheckModel");
            zDWsfFRp((CJRAutomaticSubscriptionCheckModel) iJRPaytmDataModel);
            return;
        }
        N1vNRFSd n1vNRFSd = this.vo5p9AUA;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListener");
            n1vNRFSd = null;
        }
        n1vNRFSd.aXYSYCVY();
    }
}
