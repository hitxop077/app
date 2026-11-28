package net.one97.paytm.vipcashback.viewmodel;

import Tp.N1vNRFSd;
import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CashbackVoucherDetailsResponse;
import net.one97.paytm.common.entity.vipcashback.VocherCodeModel;
import net.one97.paytm.common.entity.vipcashback.VoucherTermsResponse;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.utils.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001:\u0001&B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u0016\u0010%\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lnet/one97/paytm/vipcashback/viewmodel/MyVoucherDetailsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "", "promoCode", "siteId", "client", "redemptionType", "<init>", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "hdY4U1I", "()I", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/vipcashback/helper/XbU7b;", "wsnPLH", "()Landroidx/lifecycle/ZKBAd;", "termsUrl", "mdZSo", "(Ljava/lang/String;)Landroidx/lifecycle/ZKBAd;", "dealId", "clienReferenceId", "q621agW", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/lifecycle/ZKBAd;", "njNibPNp", "Ljava/lang/String;", "getPromoCode", "()Ljava/lang/String;", "vo5p9AUA", "getSiteId", "gmzPK", "getClient", "zYD7SXW6", "getRedemptionType", "xINpNt2d", "I", "counter", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyVoucherDetailsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String client;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String promoCode;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String siteId;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int counter;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String redemptionType;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final C2110MY3jR eszJ2B0a = new C2110MY3jR(null);
        public static final String aXYSYCVY = "{code}";
        public static final String eLbhX59K = "site_id";
        public static final String zDWsfFRp = "locale";
        public static final String ivfTYNl = "client_id";
        public static final String osx7Pl0E = "type";

        /* JADX INFO: renamed from: net.one97.paytm.vipcashback.viewmodel.MyVoucherDetailsViewModel$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2110MY3jR {
            public /* synthetic */ C2110MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String aXYSYCVY() {
                return MY3jR.zDWsfFRp;
            }

            public final String eLbhX59K() {
                return MY3jR.osx7Pl0E;
            }

            public final String eszJ2B0a() {
                return MY3jR.ivfTYNl;
            }

            public final String zDWsfFRp() {
                return MY3jR.eLbhX59K;
            }

            public C2110MY3jR() {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyVoucherDetailsViewModel(Application application, String promoCode, String siteId, String str, String str2) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(promoCode, "promoCode");
        Intrinsics.checkNotNullParameter(siteId, "siteId");
        this.promoCode = promoCode;
        this.siteId = siteId;
        this.client = str;
        this.redemptionType = str2;
    }

    /* JADX INFO: renamed from: hdY4U1I, reason: from getter */
    public final int getCounter() {
        return this.counter;
    }

    public final ZKBAd mdZSo(String termsUrl) {
        Intrinsics.checkNotNullParameter(termsUrl, "termsUrl");
        AfGFIA afGFIA = new AfGFIA();
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, termsUrl, CommonMethods.eszJ2B0a.gOqrBax(), new VoucherTermsResponse(), null, afGFIA, "voucherterms", CJRCommonNetworkCall.UserFacing.USER_FACING, 2, null, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    public final ZKBAd q621agW(String dealId, String client, String clienReferenceId) {
        Intrinsics.checkNotNullParameter(dealId, "dealId");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(clienReferenceId, "clienReferenceId");
        this.counter++;
        String str = N1vNRFSd.eszJ2B0a.myMyVU() + "?product_id=" + dealId;
        if (!TextUtils.isEmpty(client)) {
            str = str + "&client_id=" + client;
        }
        if (!TextUtils.isEmpty(clienReferenceId)) {
            str = str + "&order_item_id=" + clienReferenceId;
        }
        AfGFIA afGFIA = new AfGFIA();
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, str, CommonMethods.eszJ2B0a.gOqrBax(), new VocherCodeModel(), null, afGFIA, "myvoucherdetails", CJRCommonNetworkCall.UserFacing.USER_FACING, 2, null, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    public final ZKBAd wsnPLH() {
        AfGFIA afGFIA = new AfGFIA();
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        String strZDWsfFRp = XbU7b.eszJ2B0a.zDWsfFRp(this.promoCode, this.siteId, this.client, this.redemptionType);
        if (strZDWsfFRp == null) {
            strZDWsfFRp = jGfEYZZVjlBl.efQceCzuPAQL;
        }
        commonUtility.yxejkub(methodType, strZDWsfFRp, CommonMethods.eszJ2B0a.gOqrBax(), new CashbackVoucherDetailsResponse(), null, afGFIA, "myvoucherdetails", CJRCommonNetworkCall.UserFacing.USER_FACING, 2, null, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }
}
