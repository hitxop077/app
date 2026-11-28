package net.one97.paytm.upi.transaction.deeplink;

import androidx.lifecycle.Q5YIo;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.repository.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR>\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`\r8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR(\u0010*\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lnet/one97/paytm/upi/transaction/deeplink/DeeplinkResolverViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "upiProfileRepository", "<init>", "(Lnet/one97/paytm/pluginupi/common/repository/HicDZW;)V", "", "q621agW", "()V", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "vo5p9AUA", "Ljava/util/HashMap;", "hdY4U1I", "()Ljava/util/HashMap;", "mdZSo", "(Ljava/util/HashMap;)V", KYCConstants.EXTRA_DEEPLINK_DATA, "gmzPK", "Ljava/lang/String;", "DEEPLINK_RESOLVER_PAGE_API_TAG", "zYD7SXW6", "getPrimaryVpa", "()Ljava/lang/String;", "setPrimaryVpa", "(Ljava/lang/String;)V", "primaryVpa", "xINpNt2d", "getScreenName", "setScreenName", "screenName", "", "Lnet/one97/paytm/pluginupi/common/model/JQAVH;", "fdmP9GD", "Ljava/util/List;", "wsnPLH", "()Ljava/util/List;", "setUpiPluginBankAccountList", "(Ljava/util/List;)V", "upiPluginBankAccountList", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeeplinkResolverViewModel extends Q5YIo {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public List upiPluginBankAccountList;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String DEEPLINK_RESOLVER_PAGE_API_TAG;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final HicDZW upiProfileRepository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public HashMap deeplinkData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String screenName;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String primaryVpa;

    public DeeplinkResolverViewModel(HicDZW upiProfileRepository) {
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        this.upiProfileRepository = upiProfileRepository;
        this.DEEPLINK_RESOLVER_PAGE_API_TAG = "deelplinkResolverPage";
        this.primaryVpa = "";
        this.screenName = "";
    }

    public final HashMap hdY4U1I() {
        HashMap map = this.deeplinkData;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException(KYCConstants.EXTRA_DEEPLINK_DATA);
        return null;
    }

    public final void mdZSo(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.deeplinkData = map;
    }

    public final List wsnPLH() {
        List list = this.upiPluginBankAccountList;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upiPluginBankAccountList");
        return null;
    }

    public final void q621agW() {
    }
}
