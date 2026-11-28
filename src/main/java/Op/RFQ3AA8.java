package Op;

import android.content.Context;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.VaiTyLF;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.UpdateCashbackSummaryEventModel;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import p497q7.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 implements Lx1jI {
    public static IDClkQ0 gmzPK;
    public static SFContainer zYD7SXW6;
    public static final RFQ3AA8 njNibPNp = new RFQ3AA8();
    public static final EventType vo5p9AUA = EventType.UPDATE_CASHBACK_SUMMARY_EVENT;
    public static final AAnYcst xINpNt2d = new AAnYcst();
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SFDataObserver {
        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            Objects.toString(requestType);
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            Objects.toString(requestType);
            RFQ3AA8.njNibPNp.qLLw0g(data.getRvWidgets());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements VaiTyLF {
        @Override // androidx.lifecycle.VaiTyLF
        public PNhZ1c getViewModelStore() {
            return new PNhZ1c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dUI84(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean oZ7qYn(com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.eLbhX59K() != vo5p9AUA || !(event.eszJ2B0a() instanceof UpdateCashbackSummaryEventModel)) {
            return true;
        }
        Gson gson = new Gson();
        GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        Intrinsics.checkNotNull(gU39HcgEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.UpdateCashbackSummaryEventModel");
        net.one97.paytm.vipcashback.eventflux.model.MY3jR mY3jR = (net.one97.paytm.vipcashback.eventflux.model.MY3jR) gson.fromJson(((UpdateCashbackSummaryEventModel) gU39HcgEszJ2B0a).getData(), net.one97.paytm.vipcashback.eventflux.model.MY3jR.class);
        String action = mY3jR.getAction();
        if (!Intrinsics.areEqual(action, "UPDATED_SUMMARY_DATA")) {
            if (!Intrinsics.areEqual(action, "FETCH_SUMMARY_DATA")) {
                return true;
            }
            mY3jR.toString();
            SFContainer sFContainer = zYD7SXW6;
            if (sFContainer == null) {
                return true;
            }
            if (sFContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfInstance");
                sFContainer = null;
            }
            SFContainer.DefaultImpls.getStoreFrontReponse$default(sFContainer, CommonMethods.eszJ2B0a.gOqrBax(), null, 2, null);
            return true;
        }
        mY3jR.toString();
        RFQ3AA8 rfq3aa8 = njNibPNp;
        String cashback = mY3jR.getCashback();
        uYRSwDm(rfq3aa8, "CASHBACK", cashback == null ? "-1" : cashback, false, 4, null);
        String points = mY3jR.getPoints();
        uYRSwDm(rfq3aa8, "PAYTM_FIRST_COINS", points == null ? "-1" : points, false, 4, null);
        String voucher = mY3jR.getVoucher();
        uYRSwDm(rfq3aa8, "MY_VOUCHER", voucher == null ? "-1" : voucher, false, 4, null);
        String expiry = mY3jR.getExpiry();
        uYRSwDm(rfq3aa8, "EXPIRYPOINTS", expiry == null ? "-1" : expiry, false, 4, null);
        String gold = mY3jR.getGold();
        uYRSwDm(rfq3aa8, "PAYTM_GOLD_COINS", gold == null ? "-1" : gold, false, 4, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qLLw0g(List list) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Objects.toString(list);
        if (list != null) {
            for (Object obj : list) {
                if (obj instanceof View) {
                    View view = (View) obj;
                    if (ViewHolderFactory.LAYOUT_2X2.equals(view.getType()) || ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON_V2.equals(view.getType())) {
                        List<Item> list2 = view.mItems;
                        if (list2 != null) {
                            Iterator<Item> it2 = list2.iterator();
                            while (it2.hasNext()) {
                                Item next = it2.next();
                                String str13 = "";
                                if (next == null || (str = next.getmGaCategory()) == null) {
                                    str = "";
                                }
                                if ("CASHBACK".equals(str)) {
                                    uYRSwDm(njNibPNp, "CASHBACK", (next == null || (str3 = next.getmTitle()) == null) ? "-1" : str3, false, 4, null);
                                    CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                                    if (next != null && (str2 = next.getmTitle()) != null) {
                                        str13 = str2;
                                    }
                                    String url = next.getUrl();
                                    Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                                    commonUtility.rCZ0V(str13, url);
                                } else {
                                    if (next == null || (str4 = next.getmGaCategory()) == null) {
                                        str4 = "";
                                    }
                                    if ("PAYTM_FIRST_COINS".equals(str4)) {
                                        uYRSwDm(njNibPNp, "PAYTM_FIRST_COINS", (next == null || (str6 = next.getmTitle()) == null) ? "-1" : str6, false, 4, null);
                                        CommonUtility commonUtility2 = CommonUtility.eszJ2B0a;
                                        if (next != null && (str5 = next.getmTitle()) != null) {
                                            str13 = str5;
                                        }
                                        String url2 = next.getUrl();
                                        Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                                        commonUtility2.iQPti(str13, url2);
                                    } else {
                                        if (next == null || (str7 = next.getmGaCategory()) == null) {
                                            str7 = "";
                                        }
                                        if ("MY_VOUCHER".equals(str7)) {
                                            uYRSwDm(njNibPNp, "MY_VOUCHER", (next == null || (str9 = next.getmTitle()) == null) ? "-1" : str9, false, 4, null);
                                            CommonUtility commonUtility3 = CommonUtility.eszJ2B0a;
                                            if (next != null && (str8 = next.getmTitle()) != null) {
                                                str13 = str8;
                                            }
                                            String url3 = next.getUrl();
                                            Intrinsics.checkNotNullExpressionValue(url3, "getUrl(...)");
                                            commonUtility3.sgCXktTD(str13, url3);
                                        } else {
                                            if (next == null || (str10 = next.getmGaCategory()) == null) {
                                                str10 = "";
                                            }
                                            if ("PAYTM_GOLD_COINS".equals(str10)) {
                                                uYRSwDm(njNibPNp, "PAYTM_GOLD_COINS", (next == null || (str12 = next.getmTitle()) == null) ? "-1" : str12, false, 4, null);
                                                CommonUtility commonUtility4 = CommonUtility.eszJ2B0a;
                                                if (next != null && (str11 = next.getmTitle()) != null) {
                                                    str13 = str11;
                                                }
                                                String url4 = next.getUrl();
                                                Intrinsics.checkNotNullExpressionValue(url4, "getUrl(...)");
                                                commonUtility4.k1RnCK1W(str13, url4);
                                            }
                                        }
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public static /* synthetic */ void uYRSwDm(RFQ3AA8 rfq3aa8, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "-1";
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        rfq3aa8.uTIfLNK0(str, str2, z10);
    }

    private final void zDWsfFRp() {
        SFContainer sFContainer = zYD7SXW6;
        if (sFContainer != null) {
            if (sFContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfInstance");
                sFContainer = null;
            }
            SFContainer.DefaultImpls.deAttachObserver$default(sFContainer, xINpNt2d, false, 2, null);
        }
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return "CASHBACK_SUMMARY";
    }

    public final void ivfTYNl(Context context) {
        String strELbhX59K = Bv3FS.eLbhX59K(context, false);
        SFContainer sFContainerAttachObserver = SFManager.INSTANCE.getInstance(new MY3jR(), new SFContainerModel((Tp.N1vNRFSd.eszJ2B0a.kuaYnerb() + "?user_id=" + net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getUserId(context) + strELbhX59K) + "&tag=cashback", "CASHBACK", CJRCommonNetworkCall.VerticalId.CASHBACK, (SFUtils.BannerOrientation) null, 0, 24, (DefaultConstructorMarker) null)).attachObserver(xINpNt2d, false);
        zYD7SXW6 = sFContainerAttachObserver;
        if (sFContainerAttachObserver == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfInstance");
            sFContainerAttachObserver = null;
        }
        Objects.toString(sFContainerAttachObserver);
    }

    public final void osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ivfTYNl(context);
            gmzPK = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.mTWLV(this, vo5p9AUA, new Function1() { // from class: Op.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(RFQ3AA8.dUI84((com.paytm.eventflux.sdk.MY3jR) obj));
                }
            }, new Function1() { // from class: Op.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(RFQ3AA8.oZ7qYn((com.paytm.eventflux.sdk.MY3jR) obj));
                }
            });
        } catch (Exception unused) {
        }
    }

    public final void q1ORKN(SFJsonObject data, IVerticalCallbackListener iVerticalCallbackListener) {
        String asString;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(iVerticalCallbackListener, "iVerticalCallbackListener");
        try {
            JsonArray asJsonArray = ((JsonObject) new Gson().fromJson(data.toString(), JsonObject.class)).getAsJsonArray("cashback_points");
            ArrayList arrayList = new ArrayList();
            int size = asJsonArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                JsonObject asJsonObject = asJsonArray.get(i10).getAsJsonObject();
                if (asJsonObject.has("categoryType") && asJsonObject.has("title") && (asString = asJsonObject.get("categoryType").getAsString()) != null && asString.length() != 0) {
                    String asString2 = asJsonObject.get("title").getAsString();
                    Item item = new Item();
                    item.setTag(asString);
                    item.setmTitle(asString2);
                    arrayList.add(item);
                    zPJpxWz(asString, asString2);
                    Intrinsics.checkNotNull(asString2);
                    uTIfLNK0(asString, asString2, true);
                }
            }
            iVerticalCallbackListener.onSuccess(arrayList);
        } catch (Exception e10) {
            iVerticalCallbackListener.onError(new SFVerticalErrorModel("getWidgetData: failed to process summary widget — " + e10.getMessage(), null, null, null, 14, null));
        }
    }

    public final void rjljd6i() {
        IDClkQ0 iDClkQ0 = gmzPK;
        if (iDClkQ0 != null) {
            if (iDClkQ0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                iDClkQ0 = null;
            }
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            zDWsfFRp();
        }
    }

    public final void uTIfLNK0(String key, String value, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, "-1")) {
            return;
        }
        SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData(key, new SFCacheDataType.StringTypeSF(value), true), z10);
    }

    public final void zPJpxWz(String str, String str2) {
        if ("CASHBACK".equals(str == null ? "" : str)) {
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            if (str2 == null) {
                str2 = "0";
            }
            commonUtility.rCZ0V(str2, "");
            return;
        }
        if ("PAYTM_FIRST_COINS".equals(str == null ? "" : str)) {
            CommonUtility commonUtility2 = CommonUtility.eszJ2B0a;
            if (str2 == null) {
                str2 = "0";
            }
            commonUtility2.iQPti(str2, "");
            return;
        }
        if ("MY_VOUCHER".equals(str == null ? "" : str)) {
            CommonUtility commonUtility3 = CommonUtility.eszJ2B0a;
            if (str2 == null) {
                str2 = "0";
            }
            commonUtility3.sgCXktTD(str2, "");
            return;
        }
        if (str == null) {
            str = "";
        }
        if ("PAYTM_GOLD_COINS".equals(str)) {
            CommonUtility commonUtility4 = CommonUtility.eszJ2B0a;
            if (str2 == null) {
                str2 = "0";
            }
            commonUtility4.k1RnCK1W(str2, "");
        }
    }
}
