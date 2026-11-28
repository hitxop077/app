package net.one97.paytm.nativesdk.common.helpers;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Item;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.ItemOfferDetails;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.OfferDetail;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.UnifiedOffer;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ\u001c\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ*\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\tJ\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/ItemWiseDiscountHelper;", "", "<init>", "()V", "hasEmiItemWiseOffer", "", "offer", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", SDKConstants.PAY_METHOD, "", "shouldShowItemWiseDiscountStrip", "buildItemTitle", "context", "Landroid/content/Context;", "indexOneBased", "", "itemId", SFMiYa.FAV_PRODUCT_ID, "isEmiPayMethod", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ItemWiseDiscountHelper {
    public static final int $stable = 0;
    public static final ItemWiseDiscountHelper INSTANCE = new ItemWiseDiscountHelper();

    private ItemWiseDiscountHelper() {
    }

    public static /* synthetic */ boolean hasEmiItemWiseOffer$default(ItemWiseDiscountHelper itemWiseDiscountHelper, ApplyPromoResponse.PaymentOffer paymentOffer, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return itemWiseDiscountHelper.hasEmiItemWiseOffer(paymentOffer, str);
    }

    private final boolean isEmiPayMethod(String payMethod) {
        if (payMethod == null || StringsKt.isBlank(payMethod)) {
            return false;
        }
        return StringsKt.equals(payMethod, "EMI", true) || StringsKt.equals(payMethod, "EMI", true) || StringsKt.equals(payMethod, SDKConstants.EMI_DC, true) || StringsKt.equals(payMethod, SDKConstants.EMI_CARDLESS, true) || StringsKt.equals(payMethod, SDKConstants.GA_KEY_EMI, true);
    }

    public static /* synthetic */ boolean shouldShowItemWiseDiscountStrip$default(ItemWiseDiscountHelper itemWiseDiscountHelper, ApplyPromoResponse.PaymentOffer paymentOffer, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return itemWiseDiscountHelper.shouldShowItemWiseDiscountStrip(paymentOffer, str);
    }

    public final String buildItemTitle(Context context, int indexOneBased, String itemId, String productId) {
        Intrinsics.checkNotNullParameter(context, "context");
        List listMutableListOf = CollectionsKt.mutableListOf(context.getString(R.string.pg_item_label, String.valueOf(indexOneBased)));
        if (itemId != null && !StringsKt.isBlank(itemId)) {
            listMutableListOf.add(StringsKt.trim((CharSequence) itemId).toString());
        }
        if (productId != null && !StringsKt.isBlank(productId)) {
            listMutableListOf.add(StringsKt.trim((CharSequence) productId).toString());
        }
        List list = listMutableListOf;
        String string = context.getString(R.string.pg_item_title_separator);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return CollectionsKt.joinToString$default(list, string, null, null, 0, null, null, 62, null);
    }

    public final boolean hasEmiItemWiseOffer(ApplyPromoResponse.PaymentOffer offer, String payMethod) {
        UnifiedOfferBody unifiedOfferObject;
        List<UnifiedOffer> unifiedOffer;
        UnifiedOffer unifiedOffer2;
        List<OfferDetail> offerDetails;
        OfferDetail offerDetail;
        if (isEmiPayMethod(payMethod)) {
            return true;
        }
        List<Item> items = (offer == null || (unifiedOfferObject = offer.getUnifiedOfferObject()) == null || (unifiedOffer = unifiedOfferObject.getUnifiedOffer()) == null || (unifiedOffer2 = (UnifiedOffer) CollectionsKt.firstOrNull((List) unifiedOffer)) == null || (offerDetails = unifiedOffer2.getOfferDetails()) == null || (offerDetail = (OfferDetail) CollectionsKt.firstOrNull((List) offerDetails)) == null) ? null : offerDetail.getItems();
        if (items != null) {
            List<Item> list = items;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    ItemOfferDetails itemOfferDetails = ((Item) it2.next()).getItemOfferDetails();
                    if (ExtensionsKt.isNotNullNotEmpty(itemOfferDetails != null ? itemOfferDetails.getEmiOfferDetails() : null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean shouldShowItemWiseDiscountStrip(ApplyPromoResponse.PaymentOffer offer, String payMethod) {
        if (offer == null || hasEmiItemWiseOffer(offer, payMethod) || !offer.isMultiItem() || !ExtensionsKt.isNotNullNotEmpty(offer.getItemDetailsList())) {
            return false;
        }
        Double effectivePromoDeduction = offer.getEffectivePromoDeduction();
        return (effectivePromoDeduction != null ? effectivePromoDeduction.doubleValue() : 0.0d) > 0.0d;
    }
}
