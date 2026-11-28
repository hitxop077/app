package net.one97.paytm.vipcashback.helper;

import com.google.gson.Gson;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.internal.ISFVerticalCacheDataManager;
import net.one97.storefront.client.internal.SFVerticalDataFormatter;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalDataModel;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class GU39Hcg {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public final IVerticalCallbackListener aXYSYCVY;
    public final net.one97.paytm.vipcashback.kmp.gmvstreak.W7Cnq5 eLbhX59K;
    public final SFVerticalDataModel eszJ2B0a;
    public Function1 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.vipcashback.kmp.gmvstreak.GU39Hcg {
        public final SFVerticalDataModel eszJ2B0a;

        public AAnYcst(SFVerticalDataModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.eszJ2B0a = model;
        }

        @Override // net.one97.paytm.vipcashback.kmp.gmvstreak.GU39Hcg
        public String aXYSYCVY() {
            Long id2;
            String string;
            View originalView = this.eszJ2B0a.getOriginalView();
            return (originalView == null || (id2 = originalView.getId()) == null || (string = id2.toString()) == null) ? "" : string;
        }

        @Override // net.one97.paytm.vipcashback.kmp.gmvstreak.GU39Hcg
        public int dUI84() {
            return zPJpxWz("bonusHours");
        }

        @Override // net.one97.paytm.vipcashback.kmp.gmvstreak.GU39Hcg
        public String eLbhX59K() {
            String verticalName;
            View originalView = this.eszJ2B0a.getOriginalView();
            return (originalView == null || (verticalName = originalView.getVerticalName()) == null) ? "" : verticalName;
        }

        @Override // net.one97.paytm.vipcashback.kmp.gmvstreak.GU39Hcg
        public String eszJ2B0a() {
            String storefrontId;
            View originalView = this.eszJ2B0a.getOriginalView();
            return (originalView == null || (storefrontId = originalView.getStorefrontId()) == null) ? "" : storefrontId;
        }

        @Override // net.one97.paytm.vipcashback.kmp.gmvstreak.GU39Hcg
        public String ivfTYNl() {
            String string = this.eszJ2B0a.getVerticalProperties().getString("offer_tag");
            return string == null ? "" : string;
        }

        @Override // net.one97.paytm.vipcashback.kmp.gmvstreak.GU39Hcg
        public int oZ7qYn() {
            return zPJpxWz("expiryTimeinHours");
        }

        @Override // net.one97.paytm.vipcashback.kmp.gmvstreak.GU39Hcg
        public int osx7Pl0E() {
            return zPJpxWz("bonusAttempts");
        }

        public final boolean rjljd6i() {
            Object obj;
            Object destinationItemList = this.eszJ2B0a.getDestinationItemList();
            Object obj2 = null;
            List list = destinationItemList instanceof List ? (List) destinationItemList : null;
            if (list == null) {
                return true;
            }
            for (Object obj3 : list) {
                if (Intrinsics.areEqual(((Item) obj3).getTag(), "inactive")) {
                    obj2 = obj3;
                    break;
                }
            }
            Item item = (Item) obj2;
            if (item == null || (obj = item.getCustomProperties().get((Object) "Interstitial_flag")) == null) {
                return true;
            }
            return !StringsKt.equals(obj instanceof String ? (String) obj : obj.toString(), SDKConstants.FALSE, true);
        }

        @Override // net.one97.paytm.vipcashback.kmp.gmvstreak.GU39Hcg
        public boolean zDWsfFRp() {
            return rjljd6i();
        }

        public final int zPJpxWz(String str) {
            SFJsonObject propertiesMap;
            String string;
            String string2;
            Integer intOrNull;
            View originalView = this.eszJ2B0a.getOriginalView();
            if (originalView == null || (propertiesMap = originalView.getPropertiesMap()) == null) {
                return 0;
            }
            int i10 = propertiesMap.getInt(str);
            return (i10 > 0 || (string = propertiesMap.getString(str)) == null || (string2 = StringsKt.trim((CharSequence) string).toString()) == null || (intOrNull = StringsKt.toIntOrNull(string2)) == null) ? i10 : intOrNull.intValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements ISFVerticalCacheDataManager {
        public final /* synthetic */ String njNibPNp;

        public LNd998w(String str) {
            this.njNibPNp = str;
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public Object getVerticalData(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return this.njNibPNp;
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public SFCacheDataType getVerticalDataEnum(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public void removeData(List listOfKeys, Boolean bool) {
            Intrinsics.checkNotNullParameter(listOfKeys, "listOfKeys");
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public void updateVerticalData(List list, Boolean bool) {
            Intrinsics.checkNotNullParameter(list, "list");
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public void deleteAllVerticalCache(HashSet excludedKeys) {
            Intrinsics.checkNotNullParameter(excludedKeys, "excludedKeys");
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public void deleteAllVerticalCache() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(String templateSubtitle, String successTxnValue, String totalTxnValue) {
            Intrinsics.checkNotNullParameter(templateSubtitle, "templateSubtitle");
            Intrinsics.checkNotNullParameter(successTxnValue, "successTxnValue");
            Intrinsics.checkNotNullParameter(totalTxnValue, "totalTxnValue");
            return StringsKt.replace$default(StringsKt.replace$default(templateSubtitle, "#TOTAL_SUCCESS_TXN_VALUE", successTxnValue, false, 4, (Object) null), "#TOTAL_REQUIRED_TXN_VALUE", totalTxnValue, false, 4, (Object) null);
        }

        public final void eLbhX59K(Item item, String str, String bucketLabel) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(bucketLabel, "bucketLabel");
            SFJsonObject sFJsonObject = new SFJsonObject();
            if (str != null) {
                sFJsonObject.put("id", str);
            }
            sFJsonObject.put("bucket_label", bucketLabel);
            item.setItemExp(sFJsonObject);
        }

        public final String eszJ2B0a(String templateName, String remainingValue, String offerTitle) {
            Intrinsics.checkNotNullParameter(templateName, "templateName");
            Intrinsics.checkNotNullParameter(remainingValue, "remainingValue");
            Intrinsics.checkNotNullParameter(offerTitle, "offerTitle");
            return StringsKt.replace$default(StringsKt.replace$default(templateName, "#REMAINING_VALUE", remainingValue, false, 4, (Object) null), "#OFFER_TITLE", offerTitle, false, 4, (Object) null);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class N1vNRFSd extends FunctionReferenceImpl implements Function1 {
        public N1vNRFSd(Object obj) {
            super(1, obj, Item.class, "setmName", "setmName(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            ((Item) this.receiver).setmName(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GU39Hcg.this.osx7Pl0E(this);
        }
    }

    public GU39Hcg(SFVerticalDataModel sfVerticalDataModel, IVerticalCallbackListener iVerticalCallbackListener) {
        Intrinsics.checkNotNullParameter(sfVerticalDataModel, "sfVerticalDataModel");
        this.eszJ2B0a = sfVerticalDataModel;
        this.aXYSYCVY = iVerticalCallbackListener;
        this.eLbhX59K = new net.one97.paytm.vipcashback.kmp.gmvstreak.W7Cnq5();
        this.zDWsfFRp = new Function1() { // from class: net.one97.paytm.vipcashback.helper.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.dUI84(obj);
            }
        };
    }

    public static final String dUI84(Object it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return new Gson().toJson(it2);
    }

    public final void aXYSYCVY(Item item, String str, String str2) {
        ItemCTA cta = item.getCta();
        if (cta == null) {
            return;
        }
        if (str.length() > 0) {
            uYRSwDm(cta, "label", str);
        }
        if (str2.length() > 0) {
            uYRSwDm(cta, "url", str2);
        }
    }

    public final void eLbhX59K(net.one97.paytm.vipcashback.kmp.gmvstreak.JQAVH result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof net.one97.paytm.vipcashback.kmp.gmvstreak.JQAVH.AAnYcst)) {
            if (!Intrinsics.areEqual(result, net.one97.paytm.vipcashback.kmp.gmvstreak.JQAVH.MY3jR.eszJ2B0a)) {
                throw new NoWhenBranchMatchedException();
            }
            zDWsfFRp("GmvStreakWidgetAndroidBridge: return empty result");
            IVerticalCallbackListener iVerticalCallbackListener = this.aXYSYCVY;
            if (iVerticalCallbackListener != null) {
                iVerticalCallbackListener.onError(new SFVerticalErrorModel("GmvStreakWidgetAndroidBridge: return empty result", null, null, null, 14, null));
                return;
            }
            return;
        }
        List listEszJ2B0a = ((net.one97.paytm.vipcashback.kmp.gmvstreak.JQAVH.AAnYcst) result).eszJ2B0a();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listEszJ2B0a.iterator();
        while (it2.hasNext()) {
            Item itemYxejkub = yxejkub((net.one97.paytm.vipcashback.kmp.gmvstreak.HicDZW) it2.next());
            if (itemYxejkub != null) {
                arrayList.add(itemYxejkub);
            }
        }
        if (arrayList.isEmpty()) {
            zDWsfFRp("GmvStreakWidgetAndroidBridge: return no items to display");
            IVerticalCallbackListener iVerticalCallbackListener2 = this.aXYSYCVY;
            if (iVerticalCallbackListener2 != null) {
                iVerticalCallbackListener2.onError(new SFVerticalErrorModel("GmvStreakWidgetAndroidBridge: return no items to display", null, null, null, 14, null));
                return;
            }
            return;
        }
        oZ7qYn("Returning data to sf " + ivfTYNl(arrayList) + " ");
        IVerticalCallbackListener iVerticalCallbackListener3 = this.aXYSYCVY;
        if (iVerticalCallbackListener3 != null) {
            iVerticalCallbackListener3.onSuccess(arrayList);
        }
    }

    public final String ivfTYNl(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return (String) this.zDWsfFRp.invoke(value);
        } catch (Exception e10) {
            try {
                net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("GmvStreakWidget", "encodeSfItemsForLog: Gson failed", e10);
                return "<unserializable>";
            } catch (Exception unused) {
                return "<unserializable>";
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object osx7Pl0E(Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        GU39Hcg gU39Hcg;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objYxejkub = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objYxejkub);
            net.one97.paytm.vipcashback.kmp.gmvstreak.W7Cnq5 w7Cnq5 = this.eLbhX59K;
            AAnYcst aAnYcst = new AAnYcst(this.eszJ2B0a);
            rfq3aa8.L$0 = this;
            rfq3aa8.label = 1;
            objYxejkub = w7Cnq5.yxejkub(aAnYcst, rfq3aa8);
            if (objYxejkub == coroutine_suspended) {
                return coroutine_suspended;
            }
            gU39Hcg = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gU39Hcg = (GU39Hcg) rfq3aa8.L$0;
            ResultKt.throwOnFailure(objYxejkub);
        }
        gU39Hcg.eLbhX59K((net.one97.paytm.vipcashback.kmp.gmvstreak.JQAVH) objYxejkub);
        return Unit.INSTANCE;
    }

    public final Item q1ORKN(net.one97.paytm.vipcashback.kmp.gmvstreak.HicDZW.RFQ3AA8 rfq3aa8) {
        Object next;
        oZ7qYn("Timer --> resolveInactiveCampaignTemplate function triggered");
        oZ7qYn("Timer --> GmvStreakWidgetItemData.InactiveCampaignTemplateItem) data received : " + ivfTYNl(rfq3aa8));
        Object destinationItemList = this.eszJ2B0a.getDestinationItemList();
        List list = destinationItemList instanceof List ? (List) destinationItemList : null;
        if (list == null) {
            return null;
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Item) next).getTag(), "inactive"));
        Item item = (Item) next;
        if (item == null) {
            return null;
        }
        SFVerticalDataFormatter.INSTANCE.formatField(new LNd998w(rfq3aa8.eLbhX59K()), item.getmName(), new N1vNRFSd(item));
        if (rfq3aa8.aXYSYCVY().length() > 0) {
            item.setmExpiryDate(rfq3aa8.aXYSYCVY());
        }
        ivfTYNl.eLbhX59K(item, rfq3aa8.eszJ2B0a(), "INACTIVE");
        oZ7qYn("Timer --> resolveInactiveCampaignTemplate" + ivfTYNl(item));
        return item;
    }

    public final Item qLLw0g(net.one97.paytm.vipcashback.kmp.gmvstreak.HicDZW.AAnYcst aAnYcst) {
        Object next;
        oZ7qYn("resolveInProgressCampaignTemplate function triggered");
        oZ7qYn("GmvStreakWidgetItemData.InProgressCampaignTemplateItem data received : " + ivfTYNl(aAnYcst));
        Object destinationItemList = this.eszJ2B0a.getDestinationItemList();
        List list = destinationItemList instanceof List ? (List) destinationItemList : null;
        if (list == null) {
            return null;
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Item) next).getTag(), CJRConstants.IN_PROGRESS));
        Item item = (Item) next;
        if (item == null) {
            return null;
        }
        uTIfLNK0(item);
        String strRjljd6i = rjljd6i(item, "GMV_IN_PROGRESS_NAME_TEMPLATE");
        if (strRjljd6i.length() > 0) {
            item.setmName(ivfTYNl.eszJ2B0a(strRjljd6i, aAnYcst.dUI84(), aAnYcst.osx7Pl0E()));
        }
        if (aAnYcst.ivfTYNl().length() > 0) {
            item.setmImageUrl(aAnYcst.ivfTYNl());
        }
        if (aAnYcst.zDWsfFRp().length() > 0) {
            item.setmExpiryDate(aAnYcst.zDWsfFRp());
        }
        String strRjljd6i2 = rjljd6i(item, "GMV_IN_PROGRESS_SUBTITLE_TEMPLATE");
        if (strRjljd6i2.length() > 0) {
            try {
                item.setItemSubtitle(ivfTYNl.aXYSYCVY(strRjljd6i2, aAnYcst.oZ7qYn(), aAnYcst.rjljd6i()));
            } catch (Error unused) {
            }
        }
        if (aAnYcst.oZ7qYn().length() > 0) {
            item.getCustomProperties().put("TOTAL_SUCCESS_TXN_VALUE", aAnYcst.oZ7qYn());
        }
        if (aAnYcst.rjljd6i().length() > 0) {
            item.getCustomProperties().put("TOTAL_REQUIRED_TXN_VALUE", aAnYcst.rjljd6i());
        }
        aXYSYCVY(item, aAnYcst.eLbhX59K(), aAnYcst.aXYSYCVY());
        ivfTYNl.eLbhX59K(item, aAnYcst.eszJ2B0a(), "IN-PROGRESS");
        oZ7qYn("resolveInProgressCampaignTemplate after override value" + ivfTYNl(item));
        return item;
    }

    public final String rjljd6i(Item item, String str) {
        String string;
        Object obj = item.getCustomProperties().get((Object) str);
        String string2 = (obj == null || (string = obj.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        return string2 == null ? "" : string2;
    }

    public final void uTIfLNK0(Item item) {
        SFJsonObject customProperties = item.getCustomProperties();
        if (rjljd6i(item, "GMV_IN_PROGRESS_NAME_TEMPLATE").length() == 0) {
            String str = item.getmName();
            if (str == null) {
                str = "";
            }
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "#REMAINING_VALUE", false, 2, (Object) null)) {
                str = "Spend ₹#REMAINING_VALUE more to #OFFER_TITLE";
            }
            customProperties.put("GMV_IN_PROGRESS_NAME_TEMPLATE", str);
        }
        if (rjljd6i(item, "GMV_IN_PROGRESS_SUBTITLE_TEMPLATE").length() == 0) {
            String itemSubtitle = item.getItemSubtitle();
            String str2 = itemSubtitle != null ? itemSubtitle : "";
            if (!StringsKt.contains$default((CharSequence) str2, (CharSequence) "#TOTAL_SUCCESS_TXN_VALUE", false, 2, (Object) null)) {
                str2 = "Spent ₹#TOTAL_SUCCESS_TXN_VALUE/₹#TOTAL_REQUIRED_TXN_VALUE";
            }
            customProperties.put("GMV_IN_PROGRESS_SUBTITLE_TEMPLATE", str2);
        }
    }

    public final void uYRSwDm(ItemCTA itemCTA, String str, String str2) {
        try {
            Field declaredField = itemCTA.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(itemCTA, str2);
        } catch (Exception e10) {
            net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("GmvStreakWidget", "applyPromoCta: failed to set " + str, e10);
        }
    }

    public final Item yxejkub(net.one97.paytm.vipcashback.kmp.gmvstreak.HicDZW hicDZW) {
        if (hicDZW instanceof net.one97.paytm.vipcashback.kmp.gmvstreak.HicDZW.RFQ3AA8) {
            return q1ORKN((net.one97.paytm.vipcashback.kmp.gmvstreak.HicDZW.RFQ3AA8) hicDZW);
        }
        if (hicDZW instanceof net.one97.paytm.vipcashback.kmp.gmvstreak.HicDZW.MY3jR) {
            return zPJpxWz((net.one97.paytm.vipcashback.kmp.gmvstreak.HicDZW.MY3jR) hicDZW);
        }
        if (hicDZW instanceof net.one97.paytm.vipcashback.kmp.gmvstreak.HicDZW.AAnYcst) {
            return qLLw0g((net.one97.paytm.vipcashback.kmp.gmvstreak.HicDZW.AAnYcst) hicDZW);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void zDWsfFRp(String str) {
        Sp.XbU7b xbU7bIvfTYNl;
        AAnYcst aAnYcst = new AAnYcst(this.eszJ2B0a);
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a == null || (xbU7bIvfTYNl = mY3jREszJ2B0a.ivfTYNl()) == null) {
            return;
        }
        xbU7bIvfTYNl.ivfTYNl("GmvStreakWidget", "GmvStreakWidget_tracking", CollectionsKt.listOf((Object[]) new String[]{str, aAnYcst.aXYSYCVY()}), aAnYcst.eLbhX59K(), "cashback");
    }

    public final Item zPJpxWz(net.one97.paytm.vipcashback.kmp.gmvstreak.HicDZW.MY3jR mY3jR) {
        Object next;
        oZ7qYn("resolveActivatedCampaignTemplate function triggered");
        oZ7qYn("GmvStreakWidgetItemData.ActivatedCampaignTemplateItem data received : " + ivfTYNl(mY3jR));
        Object destinationItemList = this.eszJ2B0a.getDestinationItemList();
        List list = destinationItemList instanceof List ? (List) destinationItemList : null;
        if (list == null) {
            return null;
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Item) next).getTag(), "activated"));
        Item item = (Item) next;
        if (item == null) {
            return null;
        }
        if (mY3jR.osx7Pl0E().length() > 0) {
            item.setmName(mY3jR.osx7Pl0E());
        }
        if (mY3jR.ivfTYNl().length() > 0) {
            item.setmExpiryDate(mY3jR.ivfTYNl());
        }
        if (mY3jR.eszJ2B0a().length() > 0) {
            item.setmImageUrl(mY3jR.eszJ2B0a());
        }
        aXYSYCVY(item, mY3jR.zDWsfFRp(), mY3jR.eLbhX59K());
        ivfTYNl.eLbhX59K(item, mY3jR.aXYSYCVY(), p497q7.SFMiYa.POSTCARD_ACTIVATED);
        oZ7qYn("resolveActivatedCampaignTemplate" + ivfTYNl(item));
        return item;
    }

    public final void oZ7qYn(String str) {
    }
}
