package net.one97.paytm.searchv2.voicesearch;

import android.app.Activity;
import android.app.Application;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.XR9Xco;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.searchv2.model.N1vNRFSd;
import net.one97.paytm.searchv2.utils.Lx1jI;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.view.activity.SFSliderActivity;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.view.viewmodel.UserContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements net.one97.paytm.searchv2.voicesearch.MY3jR, XR9Xco {
    public final String gmzPK;
    public final Wm.MY3jR njNibPNp;
    public final String vo5p9AUA;
    public final QLaNltKD xINpNt2d;
    public final VI3TfJlk zYD7SXW6;

    /* JADX INFO: renamed from: net.one97.paytm.searchv2.voicesearch.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2011AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Function1<Lx1jI, Unit> $onVoiceSearchResult;
        final /* synthetic */ String $query;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.searchv2.voicesearch.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ Lx1jI $it;
            final /* synthetic */ Function1<Lx1jI, Unit> $onVoiceSearchResult;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Lx1jI lx1jI, Function1<? super Lx1jI, Unit> function1, AAnYcst aAnYcst, Activity activity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$it = lx1jI;
                this.$onVoiceSearchResult = function1;
                this.this$0 = aAnYcst;
                this.$activity = activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$it, this.$onVoiceSearchResult, this.this$0, this.$activity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Lx1jI lx1jI = this.$it;
                if (lx1jI instanceof Lx1jI.XbU7b) {
                    this.$onVoiceSearchResult.invoke(lx1jI);
                    if ((((Lx1jI.XbU7b) this.$it).eszJ2B0a() instanceof net.one97.paytm.searchv2.model.LNd998w) && ((net.one97.paytm.searchv2.model.LNd998w) ((Lx1jI.XbU7b) this.$it).eszJ2B0a()).getData().getDigital().getItemCount() == 1) {
                        List<Page> page = ((net.one97.paytm.searchv2.model.LNd998w) ((Lx1jI.XbU7b) this.$it).eszJ2B0a()).getData().getDigital().getPage();
                        Intrinsics.checkNotNullExpressionValue(page, "getPage(...)");
                        List<View> views = ((Page) CollectionsKt.first((List) page)).getViews();
                        Intrinsics.checkNotNullExpressionValue(views, "getViews(...)");
                        View view = (View) CollectionsKt.first((List) views);
                        List<Item> items = view.getItems();
                        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                        Item item = (Item) CollectionsKt.first((List) items);
                        AAnYcst aAnYcst = this.this$0;
                        Application application = this.$activity.getApplication();
                        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                        aAnYcst.rjljd6i(application, (net.one97.paytm.searchv2.model.LNd998w) ((Lx1jI.XbU7b) this.$it).eszJ2B0a(), item.getmId(), view.getId().toString(), item.getmName(), view.getViewExp(), item.getItemExp());
                        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
                        Activity activity = this.$activity;
                        List<Page> page2 = ((net.one97.paytm.searchv2.model.LNd998w) ((Lx1jI.XbU7b) this.$it).eszJ2B0a()).getData().getDigital().getPage();
                        Intrinsics.checkNotNullExpressionValue(page2, "getPage(...)");
                        List<View> views2 = ((Page) CollectionsKt.first((List) page2)).getViews();
                        Intrinsics.checkNotNullExpressionValue(views2, "getViews(...)");
                        List<Item> items2 = ((View) CollectionsKt.first((List) views2)).getItems();
                        Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
                        mY3jRAXYSYCVY.checkDeepLinking(activity, ((Item) CollectionsKt.first((List) items2)).getUrl());
                    } else {
                        AAnYcst aAnYcst2 = this.this$0;
                        Application application2 = this.$activity.getApplication();
                        Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
                        Object objEszJ2B0a = ((Lx1jI.XbU7b) this.$it).eszJ2B0a();
                        Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.searchv2.model.SearchResponse");
                        AAnYcst.zPJpxWz(aAnYcst2, application2, (net.one97.paytm.searchv2.model.LNd998w) objEszJ2B0a, null, null, null, null, null, 124, null);
                        AAnYcst aAnYcst3 = this.this$0;
                        Activity activity2 = this.$activity;
                        N1vNRFSd digital = ((net.one97.paytm.searchv2.model.LNd998w) ((Lx1jI.XbU7b) this.$it).eszJ2B0a()).getData().getDigital();
                        Intrinsics.checkNotNull(digital, "null cannot be cast to non-null type net.one97.storefront.view.viewmodel.HomeResponse");
                        aAnYcst3.qLLw0g(activity2, digital);
                    }
                } else {
                    this.$onVoiceSearchResult.invoke(lx1jI);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2011AAnYcst(String str, Function1<? super Lx1jI, Unit> function1, Activity activity, Continuation<? super C2011AAnYcst> continuation) {
            super(2, continuation);
            this.$query = str;
            this.$onVoiceSearchResult = function1;
            this.$activity = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(AAnYcst aAnYcst, Function1 function1, Activity activity, Lx1jI lx1jI) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(aAnYcst.xINpNt2d, Q5YIo.eLbhX59K(), null, new MY3jR(lx1jI, function1, aAnYcst, activity, null), 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new C2011AAnYcst(this.$query, this.$onVoiceSearchResult, this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Wm.MY3jR mY3jR = AAnYcst.this.njNibPNp;
                String str = AAnYcst.this.vo5p9AUA;
                String str2 = this.$query;
                String str3 = AAnYcst.this.gmzPK;
                final AAnYcst aAnYcst = AAnYcst.this;
                final Function1<Lx1jI, Unit> function1 = this.$onVoiceSearchResult;
                final Activity activity = this.$activity;
                Function1 function2 = new Function1() { // from class: net.one97.paytm.searchv2.voicesearch.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AAnYcst.C2011AAnYcst.invokeSuspend$lambda$0(aAnYcst, function1, activity, (Lx1jI) obj2);
                    }
                };
                this.label = 1;
                if (mY3jR.zDWsfFRp(str, str2, str3, function2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C2011AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[VI3TfJlk.MY3jR.values().length];
            try {
                iArr[VI3TfJlk.MY3jR.ON_STOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    public AAnYcst(Wm.MY3jR repo, String url, String verticalId, VI3TfJlk lifeCycle) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        this.njNibPNp = repo;
        this.vo5p9AUA = url;
        this.gmzPK = verticalId;
        this.zYD7SXW6 = lifeCycle;
        this.xINpNt2d = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
        lifeCycle.eszJ2B0a(this);
    }

    public static /* synthetic */ void zPJpxWz(AAnYcst aAnYcst, Application application, net.one97.paytm.searchv2.model.LNd998w lNd998w, String str, String str2, String str3, SFJsonObject sFJsonObject, SFJsonObject sFJsonObject2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            str3 = null;
        }
        if ((i10 & 32) != 0) {
            sFJsonObject = null;
        }
        if ((i10 & 64) != 0) {
            sFJsonObject2 = null;
        }
        aAnYcst.rjljd6i(application, lNd998w, str, str2, str3, sFJsonObject, sFJsonObject2);
    }

    @Override // net.one97.paytm.searchv2.voicesearch.MY3jR
    public void eszJ2B0a(String query, Activity activity, Function1 onVoiceSearchResult) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onVoiceSearchResult, "onVoiceSearchResult");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.xINpNt2d, null, null, new C2011AAnYcst(query, onVoiceSearchResult, activity, null), 3, null);
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (MY3jR.eszJ2B0a[event.ordinal()] == 1) {
            HUx1xD.zPJpxWz(this.xINpNt2d.getCoroutineContext(), null, 1, null);
        }
    }

    public final void qLLw0g(Activity activity, HomeResponse homeResponse) {
        activity.startActivity(SFSliderActivity.INSTANCE.getIntentForPreFetchedResponse(activity, homeResponse));
    }

    public final void rjljd6i(Application application, net.one97.paytm.searchv2.model.LNd998w lNd998w, String str, String str2, String str3, SFJsonObject sFJsonObject, SFJsonObject sFJsonObject2) {
        N1vNRFSd digital;
        Object objOyaOvpOs;
        if (lNd998w.getData() == null || (digital = lNd998w.getData().getDigital()) == null) {
            return;
        }
        HashMap map = new HashMap();
        String verticalName = digital.getVerticalName();
        if (verticalName != null) {
            map.put("vertical_name", verticalName);
        }
        p740yc.LNd998w lNd998wELbhX59K = p740yc.RFQ3AA8.eLbhX59K();
        if (lNd998wELbhX59K == null || (objOyaOvpOs = lNd998wELbhX59K.oyaOvpOs(application)) == null) {
            objOyaOvpOs = "";
        }
        map.put(GAUtil.CUSTOMER_ID, objOyaOvpOs);
        String userQuery = lNd998w.getData().getUserQuery();
        if (userQuery != null) {
            map.put("search_term", userQuery);
        }
        map.put(GAUtil.STOREFRONT_ID, digital.getPageId());
        map.put(GAUtil.ITEM_COUNT, Integer.valueOf(digital.getItemCount()));
        UserContext context = digital.getContext();
        if (context != null && context.getMrequestid() != null) {
            UserContext context2 = digital.getContext();
            String mrequestid = context2 != null ? context2.getMrequestid() : null;
            Intrinsics.checkNotNull(mrequestid, "null cannot be cast to non-null type kotlin.String");
            map.put("request_id", mrequestid);
        }
        map.put("eventName", "page_details");
        map.put("event_category", "voice_search");
        if (str != null) {
            map.put("id", str);
        }
        if (str2 != null) {
            map.put("view_id", str2);
        }
        if (str3 != null) {
            map.put(GAUtil.CREATIVE, str3);
        }
        if (sFJsonObject != null) {
            map.put(GAUtil.KEY_VIEW_EXP, sFJsonObject);
        }
        if (sFJsonObject2 != null) {
            map.put(GAUtil.KEY_ITEM_EXP, sFJsonObject2);
        }
        if (digital.getPageExp() != null) {
            SFJsonObject pageExp = digital.getPageExp();
            Intrinsics.checkNotNull(pageExp, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.SFJsonObject");
            map.put(GAUtil.KEY_PAGE_EXP, pageExp);
        }
        if (digital.getGaKey() != null) {
            map.put("screenName", digital.getGaKey());
        }
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        if (mY3jRAXYSYCVY != null) {
            mY3jRAXYSYCVY.sendCustomEventWithMap("custom_event", map, application);
        }
    }

    public /* synthetic */ AAnYcst(Wm.MY3jR mY3jR, String str, String str2, VI3TfJlk vI3TfJlk, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, (i10 & 2) != 0 ? "" : str, str2, vI3TfJlk);
    }
}
