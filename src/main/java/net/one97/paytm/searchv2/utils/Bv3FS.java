package net.one97.paytm.searchv2.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import net.one97.paytm.searchv2.storage.db.RecentSearchDatabase;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $itemBgColor;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.searchv2.utils.Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2010MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ String $itemBgColor;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2010MY3jR(Context context, String str, Continuation<? super C2010MY3jR> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$itemBgColor = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2010MY3jR(this.$context, this.$itemBgColor, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List listAXYSYCVY = RecentSearchDatabase.INSTANCE.eLbhX59K(this.$context).bsO5Vo().aXYSYCVY("-1");
                Intrinsics.checkNotNull(listAXYSYCVY, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                ArrayList arrayList = (ArrayList) listAXYSYCVY;
                arrayList.size();
                if (this.$itemBgColor != null) {
                    Iterator it2 = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        Item item = (Item) next;
                        Item.LayoutData layout = item.getLayout();
                        if (layout == null) {
                            layout = new Item.LayoutData();
                        }
                        layout.setLabelBgColor(this.$itemBgColor);
                        item.setLayout(layout);
                    }
                }
                return arrayList;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ArrayList<Item>> continuation) {
                return ((C2010MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$itemBgColor = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, this.$itemBgColor, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ZTkvew3 zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C2010MY3jR(this.$context, this.$itemBgColor, null), 3, null);
            this.label = 1;
            Object objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(this);
            return objRjljd6i == coroutine_suspended ? coroutine_suspended : objRjljd6i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ArrayList<Item>> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Item aXYSYCVY(View view) {
        List<Item> items;
        Object obj = null;
        if (view == null || (items = view.getItems()) == null) {
            return null;
        }
        for (Object obj2 : items) {
            Item item = (Item) obj2;
            if (StringsKt.equals(ViewHolderFactory.TYPE_SEARCH_WIDGET, item != null ? item.getTag() : null, true)) {
                obj = obj2;
                break;
            }
        }
        return (Item) obj;
    }

    public final String dUI84(String deeplinkUrl, Context context) {
        Uri uri;
        String queryParameter;
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        if (TextUtils.isEmpty(deeplinkUrl) || (uri = Uri.parse(deeplinkUrl)) == null || (queryParameter = uri.getQueryParameter("landing_url")) == null || queryParameter.length() <= 0) {
            return N1vNRFSd.eszJ2B0a.zDWsfFRp(context);
        }
        String queryParameter2 = uri.getQueryParameter("landing_url");
        return queryParameter2 == null ? "" : queryParameter2;
    }

    public final String eLbhX59K(Bundle bundle) {
        return (bundle != null ? bundle.getString("deeplink") : null) != null ? bundle.getString("deeplink") : "";
    }

    public final Um.MY3jR eszJ2B0a(NetworkCustomError networkCustomError) {
        if (networkCustomError != null) {
            return StringsKt.equals("NoConnectionError", networkCustomError.mErrorType.name(), true) ? Um.MY3jR.NO_CONNECTION : Um.MY3jR.COMMON;
        }
        return Um.MY3jR.NONE;
    }

    public final ArrayList ivfTYNl(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (ArrayList) kotlinx.coroutines.JQAVH.aXYSYCVY(null, new MY3jR(context, str, null), 1, null);
    }

    public final String oZ7qYn(String deeplinkUrl, Context context) {
        Uri uri;
        String queryParameter;
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        if (TextUtils.isEmpty(deeplinkUrl) || (uri = Uri.parse(deeplinkUrl)) == null || (queryParameter = uri.getQueryParameter("no_result_url")) == null || queryParameter.length() <= 0) {
            return N1vNRFSd.eszJ2B0a.aXYSYCVY(context);
        }
        String queryParameter2 = uri.getQueryParameter("no_result_url");
        return queryParameter2 == null ? "" : queryParameter2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013  */
    /* JADX WARN: Code duplicated, block: B:17:0x0022  */
    public final String osx7Pl0E(Item item) {
        String mUrl;
        if (item != null && (mUrl = item.getUrl()) != null) {
            if (mUrl.length() <= 0) {
                mUrl = null;
            }
            if (mUrl == null) {
                if (item != null) {
                    mUrl = null;
                } else {
                    mUrl = null;
                }
            }
        } else if (item != null || (mUrl = item.getMUrl()) == null || mUrl.length() <= 0) {
            mUrl = null;
        }
        if (mUrl == null || StringsKt.equals("javascript://", mUrl, true)) {
            return null;
        }
        return mUrl;
    }

    public final String q1ORKN(String deeplinkUrl) {
        Uri uri;
        String queryParameter;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        return (TextUtils.isEmpty(deeplinkUrl) || (uri = Uri.parse(deeplinkUrl)) == null || (queryParameter = uri.getQueryParameter("voicesearch")) == null || queryParameter.length() <= 0 || (queryParameter2 = uri.getQueryParameter("voicesearch")) == null) ? "" : queryParameter2;
    }

    public final String qLLw0g(String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        if (TextUtils.isEmpty(deeplinkUrl)) {
            return "-1";
        }
        Uri uri = Uri.parse(deeplinkUrl);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        String queryParameter = uri.getQueryParameter("vertical_id");
        return queryParameter == null ? "" : queryParameter;
    }

    public final String rjljd6i(String deeplinkUrl) {
        Uri uri;
        String queryParameter;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        return (TextUtils.isEmpty(deeplinkUrl) || (uri = Uri.parse(deeplinkUrl)) == null || (queryParameter = uri.getQueryParameter("user_query")) == null || queryParameter.length() <= 0 || (queryParameter2 = uri.getQueryParameter("user_query")) == null) ? "" : queryParameter2;
    }

    public final String uTIfLNK0(Item item) {
        String strOsx7Pl0E = osx7Pl0E(item);
        return strOsx7Pl0E == null ? "paytmmp://search" : strOsx7Pl0E;
    }

    public final void uYRSwDm(View view, AfGFIA searchPlaceHolderLiveData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(searchPlaceHolderLiveData, "searchPlaceHolderLiveData");
        if (view.getProperties() == null || view.getProperties().getVerticalProperties() == null) {
            return;
        }
        searchPlaceHolderLiveData.postValue(view.getProperties());
    }

    public final void yxejkub(SanitizedResponseModel sanitizedResponseModel, View view, AfGFIA voiceSearchLiveData) {
        Object next;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(voiceSearchLiveData, "voiceSearchLiveData");
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        Iterator<T> it2 = items.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Item) next).getTag(), "voice_search"));
        Item item = (Item) next;
        if (item == null) {
            voiceSearchLiveData.postValue(net.one97.paytm.searchv2.voicesearch.LNd998w.MY3jR.eszJ2B0a);
            return;
        }
        LogUtils.d("SearchFragmentVM", "Voice search enabled for " + item.getmId() + " " + item.isCacheResponse());
        voiceSearchLiveData.postValue(new net.one97.paytm.searchv2.voicesearch.LNd998w.AAnYcst(item.getmName(), sanitizedResponseModel != null ? sanitizedResponseModel.getScreenNameKey() : null, sanitizedResponseModel != null ? sanitizedResponseModel.getVerticalName() : null, item, item.getMUrl()));
    }

    public final String zDWsfFRp(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return intent.hasExtra("deeplink") ? intent.getStringExtra("deeplink") : "";
    }

    public final String zPJpxWz(String deeplinkUrl) {
        Uri uri;
        String queryParameter;
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        return (TextUtils.isEmpty(deeplinkUrl) || (uri = Uri.parse(deeplinkUrl)) == null || (queryParameter = uri.getQueryParameter("vertical")) == null) ? "" : queryParameter;
    }
}
