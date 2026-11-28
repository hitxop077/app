package net.one97.paytm.vipcashback.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.CashBackTxnOrderStatus;
import net.one97.paytm.common.entity.vipcashback.ScratchCardCountModel;
import net.one97.paytm.vipcashback.viewmodel.MyVoucherDetailsViewModel;
import net.one97.storefront.client.internal.SFFluxManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class XbU7b {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String eLbhX59K(MY3jR mY3jR, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return mY3jR.aXYSYCVY(z10);
        }

        public static /* synthetic */ String rjljd6i(MY3jR mY3jR, String str, String str2, boolean z10, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            return mY3jR.oZ7qYn(str, str2, z10);
        }

        public final String aXYSYCVY(boolean z10) {
            String str = Tp.N1vNRFSd.eszJ2B0a.uTIfLNK0() + "?is_merchant=" + z10;
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            MyVoucherDetailsViewModel.MY3jR.C2110MY3jR c2110MY3jR = MyVoucherDetailsViewModel.MY3jR.eszJ2B0a;
            String strRJCQt16 = companion.rJCQt16(companion.rJCQt16(str, c2110MY3jR.eszJ2B0a(), "PROMO,DEAL"), c2110MY3jR.eLbhX59K(), "VOUCHER,DEAL");
            if (TextUtils.isEmpty(strRJCQt16)) {
                return null;
            }
            return strRJCQt16;
        }

        public final CJRCommonNetworkCall dUI84(String txn_id, String source, PaytmCommonApiListener apiListener) {
            Intrinsics.checkNotNullParameter(txn_id, "txn_id");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(apiListener, "apiListener");
            String str = "?txn_id=" + txn_id + "&source=" + source;
            String str2 = Tp.N1vNRFSd.eszJ2B0a.rE2D9ww() + str;
            CashBackTxnOrderStatus cashBackTxnOrderStatus = new CashBackTxnOrderStatus();
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = companion.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str2).setRequestHeaders(companion.bzHsCEa()).setModel(cashBackTxnOrderStatus).setScreenName("scratchCardWidget").setPaytmCommonApiListener(apiListener).build();
            Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
            return cJRCommonNetworkCallBuild;
        }

        public final void eszJ2B0a(List list, Uri.Builder builder) {
            if (list.size() == 2) {
                builder.appendQueryParameter((String) list.get(0), (String) list.get(1));
            }
        }

        public final CJRCommonNetworkCall ivfTYNl(String tag, PaytmCommonApiListener apiListener) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(apiListener, "apiListener");
            String strTV9jQB5 = Tp.N1vNRFSd.eszJ2B0a.tV9jQB5();
            String strEncode = URLEncoder.encode(tag, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            String str = strTV9jQB5 + StringsKt.replace$default(strEncode, ku.XbU7b.ANY_NON_NULL_MARKER, "%20", false, 4, (Object) null);
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String strRJCQt16 = companion.rJCQt16(str, "opted_in_required", "true");
            if (TextUtils.isEmpty(strRJCQt16)) {
                return null;
            }
            return companion.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strRJCQt16).setRequestHeaders(companion.gOqrBax()).setModel(new p411nc.XbU7b()).setScreenName(SFFluxManager.VERTICAL_NAME).setPaytmCommonApiListener(apiListener).build();
        }

        public final String oZ7qYn(String filter, String pageNo, boolean z10) {
            Intrinsics.checkNotNullParameter(filter, "filter");
            Intrinsics.checkNotNullParameter(pageNo, "pageNo");
            try {
                Uri.Builder builderBuildUpon = Uri.parse(Tp.N1vNRFSd.eszJ2B0a.uYRSwDm()).buildUpon();
                List listSplit$default = StringsKt.split$default((CharSequence) filter, new String[]{"&"}, false, 0, 6, (Object) null);
                if (!listSplit$default.isEmpty()) {
                    Iterator it2 = listSplit$default.iterator();
                    while (it2.hasNext()) {
                        List listSplit$default2 = StringsKt.split$default((CharSequence) it2.next(), new String[]{p497q7.SFMiYa.EQUAL_TO}, false, 0, 6, (Object) null);
                        Intrinsics.checkNotNull(builderBuildUpon);
                        eszJ2B0a(listSplit$default2, builderBuildUpon);
                    }
                } else if (filter.length() > 0) {
                    List listSplit$default3 = StringsKt.split$default((CharSequence) filter, new String[]{p497q7.SFMiYa.EQUAL_TO}, false, 0, 6, (Object) null);
                    Intrinsics.checkNotNull(builderBuildUpon);
                    eszJ2B0a(listSplit$default3, builderBuildUpon);
                }
                builderBuildUpon.appendQueryParameter("filter[is_merchant]", String.valueOf(z10));
                if (!z10) {
                    builderBuildUpon.appendQueryParameter(Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_SORT_VALUE, "createdAt,Desc");
                }
                builderBuildUpon.appendQueryParameter(Ac.RFQ3AA8.GTM_KEY_PAGE, pageNo);
                builderBuildUpon.appendQueryParameter("size", "10");
                if (z10) {
                    builderBuildUpon.appendQueryParameter("filter[type]", "VOUCHER");
                } else {
                    builderBuildUpon.appendQueryParameter("filter[type]", "DEAL,VOUCHER");
                }
                if (z10) {
                    builderBuildUpon.appendQueryParameter("filter[client]", "PROMO");
                } else {
                    builderBuildUpon.appendQueryParameter("filter[client]", "PROMO,DEAL");
                }
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                return string;
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }

        public final CJRCommonNetworkCall osx7Pl0E(PaytmCommonApiListener apiListener) {
            Intrinsics.checkNotNullParameter(apiListener, "apiListener");
            String strN84TFkA9 = Tp.N1vNRFSd.eszJ2B0a.n84TFkA9();
            ScratchCardCountModel scratchCardCountModel = new ScratchCardCountModel();
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = companion.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strN84TFkA9).setRequestHeaders(companion.bzHsCEa()).setModel(scratchCardCountModel).setScreenName("scratchCardWidget").setPaytmCommonApiListener(apiListener).build();
            Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
            return cJRCommonNetworkCallBuild;
        }

        public final String zDWsfFRp(String promoCode, String siteId, String str, String str2) {
            Intrinsics.checkNotNullParameter(promoCode, "promoCode");
            Intrinsics.checkNotNullParameter(siteId, "siteId");
            String strQ1ORKN = Tp.N1vNRFSd.eszJ2B0a.q1ORKN();
            if (TextUtils.isEmpty(strQ1ORKN)) {
                return null;
            }
            String str3 = strQ1ORKN + "/" + promoCode;
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            MyVoucherDetailsViewModel.MY3jR.C2110MY3jR c2110MY3jR = MyVoucherDetailsViewModel.MY3jR.eszJ2B0a;
            String strRJCQt16 = companion.rJCQt16(companion.rJCQt16(str3, c2110MY3jR.zDWsfFRp(), siteId), c2110MY3jR.aXYSYCVY(), "en_US");
            return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? strRJCQt16 : companion.rJCQt16(companion.rJCQt16(strRJCQt16, c2110MY3jR.eszJ2B0a(), str), c2110MY3jR.eLbhX59K(), str2);
        }

        public MY3jR() {
        }
    }
}
