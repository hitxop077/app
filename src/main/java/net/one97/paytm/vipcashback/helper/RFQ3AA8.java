package net.one97.paytm.vipcashback.helper;

import com.google.gson.Gson;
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
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.internal.ISFVerticalCacheDataManager;
import net.one97.storefront.client.internal.SFVerticalDataFormatter;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalDataModel;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.sfcommon.Accessibility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public final IVerticalCallbackListener aXYSYCVY;
    public final net.one97.paytm.vipcashback.kmp.journey.LNd998w eLbhX59K;
    public final SFVerticalDataModel eszJ2B0a;
    public Function1 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.vipcashback.kmp.journey.MY3jR {
        public final SFVerticalDataModel eszJ2B0a;

        public AAnYcst(SFVerticalDataModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.eszJ2B0a = model;
        }

        @Override // net.one97.paytm.vipcashback.kmp.journey.MY3jR
        public String aXYSYCVY() {
            Long id2;
            String string;
            View originalView = this.eszJ2B0a.getOriginalView();
            return (originalView == null || (id2 = originalView.getId()) == null || (string = id2.toString()) == null) ? "" : string;
        }

        @Override // net.one97.paytm.vipcashback.kmp.journey.MY3jR
        public String eLbhX59K() {
            String verticalName;
            View originalView = this.eszJ2B0a.getOriginalView();
            return (originalView == null || (verticalName = originalView.getVerticalName()) == null) ? "" : verticalName;
        }

        @Override // net.one97.paytm.vipcashback.kmp.journey.MY3jR
        public String eszJ2B0a() {
            String storefrontId;
            View originalView = this.eszJ2B0a.getOriginalView();
            return (originalView == null || (storefrontId = originalView.getStorefrontId()) == null) ? "" : storefrontId;
        }

        @Override // net.one97.paytm.vipcashback.kmp.journey.MY3jR
        public String getString(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return this.eszJ2B0a.getVerticalProperties().getString(key);
        }

        @Override // net.one97.paytm.vipcashback.kmp.journey.MY3jR
        public String ivfTYNl() {
            String string = this.eszJ2B0a.getVerticalProperties().getString("offer_tag");
            return string == null ? "" : string;
        }

        @Override // net.one97.paytm.vipcashback.kmp.journey.MY3jR
        public boolean zDWsfFRp(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return this.eszJ2B0a.getVerticalProperties().getBoolean(key);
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

        public final void eszJ2B0a(Item item, String str, String bucketLabel) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(bucketLabel, "bucketLabel");
            SFJsonObject sFJsonObject = new SFJsonObject();
            if (str != null) {
                sFJsonObject.put("id", str);
            }
            sFJsonObject.put("bucket_label", bucketLabel);
            item.setItemExp(sFJsonObject);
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

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.helper.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2100RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C2100RFQ3AA8(Continuation<? super C2100RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.oZ7qYn(this);
        }
    }

    public RFQ3AA8(SFVerticalDataModel sfVerticalDataModel, IVerticalCallbackListener iVerticalCallbackListener) {
        Intrinsics.checkNotNullParameter(sfVerticalDataModel, "sfVerticalDataModel");
        this.eszJ2B0a = sfVerticalDataModel;
        this.aXYSYCVY = iVerticalCallbackListener;
        this.eLbhX59K = new net.one97.paytm.vipcashback.kmp.journey.LNd998w();
        this.zDWsfFRp = new Function1() { // from class: net.one97.paytm.vipcashback.helper.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFQ3AA8.rjljd6i(obj);
            }
        };
    }

    public static final String rjljd6i(Object it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return new Gson().toJson(it2);
    }

    public final Item aXYSYCVY(net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.AAnYcst aAnYcst) {
        View originalView;
        Item item = new Item();
        if (aAnYcst.uTIfLNK0().length() > 0) {
            item.setmId(aAnYcst.uTIfLNK0());
        }
        item.setTag("current");
        if (aAnYcst.uYRSwDm().length() > 0) {
            item.setmImageUrl(aAnYcst.uYRSwDm());
        }
        if (aAnYcst.rtsRj().length() > 0) {
            item.setUrlType(aAnYcst.rtsRj());
        }
        if (aAnYcst.rJCQt16().length() > 0) {
            item.setmSource(aAnYcst.rJCQt16());
        }
        if (aAnYcst.q1ORKN().length() > 0) {
            item.setmExpiryDate(aAnYcst.q1ORKN());
        }
        if (aAnYcst.jAM6dcNA().length() > 0) {
            try {
                item.setItemSubtitle(aAnYcst.jAM6dcNA());
            } catch (Error unused) {
            }
        }
        if (aAnYcst.oyaOvpOs()) {
            SFJsonObject customProperties = item.getCustomProperties();
            Intrinsics.checkNotNullExpressionValue(customProperties, "getCustomProperties(...)");
            customProperties.put("isHaptic", Boolean.valueOf(aAnYcst.oyaOvpOs()));
        }
        if (aAnYcst.eszJ2B0a().length() > 0) {
            Accessibility accessibility = new Accessibility();
            accessibility.setAccessibilityLabel(aAnYcst.eszJ2B0a());
            item.setAccessibility(accessibility);
        }
        Item.LayoutData layoutData = new Item.LayoutData();
        layoutData.setBgColor(aAnYcst.yxejkub());
        layoutData.setBorderColor(aAnYcst.mTWLV());
        item.setLayout(layoutData);
        item.setCta(new ItemCTA(aAnYcst.dUI84(), aAnYcst.zDWsfFRp(), aAnYcst.rjljd6i(), "", aAnYcst.eLbhX59K(), "", "", "", "", "", aAnYcst.oZ7qYn(), aAnYcst.ivfTYNl(), aAnYcst.osx7Pl0E(), "", ""));
        if (aAnYcst.qLLw0g().length() > 0) {
            SFJsonObject customProperties2 = item.getCustomProperties();
            Intrinsics.checkNotNullExpressionValue(customProperties2, "getCustomProperties(...)");
            customProperties2.put(p497q7.SFMiYa.DATE_FORMAT, aAnYcst.qLLw0g());
        }
        if (aAnYcst.zPJpxWz().length() > 0 && (originalView = this.eszJ2B0a.getOriginalView()) != null) {
            originalView.setTitle(aAnYcst.zPJpxWz());
        }
        ivfTYNl.eszJ2B0a(item, aAnYcst.aXYSYCVY(), "IN-PROGRESS");
        return item;
    }

    public final String dUI84(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return (String) this.zDWsfFRp.invoke(value);
        } catch (Exception e10) {
            try {
                net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("JourneyWidgetBulkTag", "encodeSfItemsForLog: Gson failed", e10);
                return "<unserializable>";
            } catch (Exception unused) {
                return "<unserializable>";
            }
        }
    }

    public final Item eLbhX59K(net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.C2102RFQ3AA8 c2102rfq3aa8) {
        View originalView;
        Item item = new Item();
        if (c2102rfq3aa8.eLbhX59K().length() > 0) {
            item.setmId(c2102rfq3aa8.eLbhX59K());
        }
        if (c2102rfq3aa8.zDWsfFRp().length() > 0) {
            item.setmImageUrl(c2102rfq3aa8.zDWsfFRp());
        }
        if (c2102rfq3aa8.ivfTYNl().length() > 0) {
            item.setUrlType(c2102rfq3aa8.ivfTYNl());
        }
        if (c2102rfq3aa8.aXYSYCVY().length() > 0 && (originalView = this.eszJ2B0a.getOriginalView()) != null) {
            originalView.setTitle(c2102rfq3aa8.aXYSYCVY());
        }
        ivfTYNl.eszJ2B0a(item, c2102rfq3aa8.eszJ2B0a(), "IN-PROGRESS");
        return item;
    }

    public final void ivfTYNl(net.one97.paytm.vipcashback.kmp.journey.AAnYcst result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof net.one97.paytm.vipcashback.kmp.journey.AAnYcst.C2101AAnYcst)) {
            if (!Intrinsics.areEqual(result, net.one97.paytm.vipcashback.kmp.journey.AAnYcst.MY3jR.eszJ2B0a)) {
                throw new NoWhenBranchMatchedException();
            }
            osx7Pl0E("BulkJourneyWidgetAndroidBridge: return empty result");
            IVerticalCallbackListener iVerticalCallbackListener = this.aXYSYCVY;
            if (iVerticalCallbackListener != null) {
                iVerticalCallbackListener.onError(new SFVerticalErrorModel("BulkJourneyWidgetAndroidBridge: return empty result", null, null, null, 14, null));
                return;
            }
            return;
        }
        List listEszJ2B0a = ((net.one97.paytm.vipcashback.kmp.journey.AAnYcst.C2101AAnYcst) result).eszJ2B0a();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listEszJ2B0a.iterator();
        while (it2.hasNext()) {
            Item itemUTIfLNK0 = uTIfLNK0((net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8) it2.next());
            if (itemUTIfLNK0 != null) {
                arrayList.add(itemUTIfLNK0);
            }
        }
        if (arrayList.isEmpty()) {
            osx7Pl0E("BulkJourneyWidgetAndroidBridge: return no items to display");
            IVerticalCallbackListener iVerticalCallbackListener2 = this.aXYSYCVY;
            if (iVerticalCallbackListener2 != null) {
                iVerticalCallbackListener2.onError(new SFVerticalErrorModel("BulkJourneyWidgetAndroidBridge: return no items to display", null, null, null, 14, null));
                return;
            }
            return;
        }
        zPJpxWz("Returning data to sf " + dUI84(arrayList) + " ");
        IVerticalCallbackListener iVerticalCallbackListener3 = this.aXYSYCVY;
        if (iVerticalCallbackListener3 != null) {
            iVerticalCallbackListener3.onSuccess(arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oZ7qYn(Continuation continuation) {
        C2100RFQ3AA8 c2100rfq3aa8;
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof C2100RFQ3AA8) {
            c2100rfq3aa8 = (C2100RFQ3AA8) continuation;
            int i10 = c2100rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2100rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                c2100rfq3aa8 = new C2100RFQ3AA8(continuation);
            }
        } else {
            c2100rfq3aa8 = new C2100RFQ3AA8(continuation);
        }
        Object objZPJpxWz = c2100rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c2100rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZPJpxWz);
            net.one97.paytm.vipcashback.kmp.journey.LNd998w lNd998w = this.eLbhX59K;
            AAnYcst aAnYcst = new AAnYcst(this.eszJ2B0a);
            c2100rfq3aa8.L$0 = this;
            c2100rfq3aa8.label = 1;
            objZPJpxWz = lNd998w.zPJpxWz(aAnYcst, c2100rfq3aa8);
            if (objZPJpxWz == coroutine_suspended) {
                return coroutine_suspended;
            }
            rfq3aa8 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rfq3aa8 = (RFQ3AA8) c2100rfq3aa8.L$0;
            ResultKt.throwOnFailure(objZPJpxWz);
        }
        rfq3aa8.ivfTYNl((net.one97.paytm.vipcashback.kmp.journey.AAnYcst) objZPJpxWz);
        return Unit.INSTANCE;
    }

    public final void osx7Pl0E(String str) {
        Sp.W7Cnq5 w7Cnq5DUI84;
        AAnYcst aAnYcst = new AAnYcst(this.eszJ2B0a);
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a == null || (w7Cnq5DUI84 = mY3jREszJ2B0a.dUI84()) == null) {
            return;
        }
        w7Cnq5DUI84.dUI84("BulkJourneyWidget", "BulkJourneyWidget_tracking", CollectionsKt.listOf((Object[]) new String[]{str, aAnYcst.aXYSYCVY()}), aAnYcst.eLbhX59K(), "cashback");
    }

    public final Item q1ORKN(net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.LNd998w lNd998w) {
        Object next;
        View originalView;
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
        item.setUrlType(lNd998w.osx7Pl0E());
        SFVerticalDataFormatter.INSTANCE.formatField(new LNd998w(lNd998w.zDWsfFRp()), item.getmName(), new N1vNRFSd(item));
        if (lNd998w.ivfTYNl().length() > 0) {
            item.setmSource(lNd998w.ivfTYNl());
        }
        if (lNd998w.eLbhX59K().length() > 0) {
            item.setmExpiryDate(lNd998w.eLbhX59K());
        }
        if (lNd998w.aXYSYCVY().length() > 0 && (originalView = this.eszJ2B0a.getOriginalView()) != null) {
            originalView.setTitle(lNd998w.aXYSYCVY());
        }
        ivfTYNl.eszJ2B0a(item, lNd998w.eszJ2B0a(), "INACTIVE");
        return item;
    }

    public final Item qLLw0g(net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.MY3jR mY3jR) {
        Object next;
        View originalView;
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
        item.setUrlType(mY3jR.rjljd6i());
        if (mY3jR.osx7Pl0E().length() > 0) {
            item.setmName(mY3jR.osx7Pl0E());
        }
        if (mY3jR.dUI84().length() > 0) {
            item.setmSource(mY3jR.dUI84());
        }
        if (mY3jR.zDWsfFRp().length() > 0) {
            item.setmExpiryDate(mY3jR.zDWsfFRp());
        }
        if (mY3jR.oZ7qYn().length() > 0) {
            try {
                item.setItemSubtitle(mY3jR.oZ7qYn());
            } catch (Error unused) {
            }
        }
        if (mY3jR.eszJ2B0a().length() > 0) {
            item.setmImageUrl(mY3jR.eszJ2B0a());
        }
        if (mY3jR.ivfTYNl().length() > 0) {
            item.setmUrl(mY3jR.ivfTYNl());
        }
        if (mY3jR.eLbhX59K().length() > 0 && (originalView = this.eszJ2B0a.getOriginalView()) != null) {
            originalView.setTitle(mY3jR.eLbhX59K());
        }
        ivfTYNl.eszJ2B0a(item, mY3jR.aXYSYCVY(), p497q7.SFMiYa.POSTCARD_ACTIVATED);
        return item;
    }

    public final Item uTIfLNK0(net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 instanceof net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.LNd998w) {
            return q1ORKN((net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.LNd998w) rfq3aa8);
        }
        if (rfq3aa8 instanceof net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.MY3jR) {
            return qLLw0g((net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.MY3jR) rfq3aa8);
        }
        if (rfq3aa8 instanceof net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.C2102RFQ3AA8) {
            return eLbhX59K((net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.C2102RFQ3AA8) rfq3aa8);
        }
        if (rfq3aa8 instanceof net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.AAnYcst) {
            return aXYSYCVY((net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.AAnYcst) rfq3aa8);
        }
        if (rfq3aa8 instanceof net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.N1vNRFSd) {
            return zDWsfFRp((net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.N1vNRFSd) rfq3aa8);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Item zDWsfFRp(net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8.N1vNRFSd n1vNRFSd) {
        View originalView;
        Item item = new Item();
        if (n1vNRFSd.eLbhX59K().length() > 0) {
            item.setmId(n1vNRFSd.eLbhX59K());
        }
        if (n1vNRFSd.zDWsfFRp().length() > 0) {
            item.setmImageUrl(n1vNRFSd.zDWsfFRp());
        }
        if (n1vNRFSd.ivfTYNl().length() > 0) {
            item.setUrlType(n1vNRFSd.ivfTYNl());
        }
        if (n1vNRFSd.aXYSYCVY().length() > 0 && (originalView = this.eszJ2B0a.getOriginalView()) != null) {
            originalView.setTitle(n1vNRFSd.aXYSYCVY());
        }
        ivfTYNl.eszJ2B0a(item, n1vNRFSd.eszJ2B0a(), "IN-PROGRESS");
        return item;
    }

    public final void zPJpxWz(String str) {
    }
}
