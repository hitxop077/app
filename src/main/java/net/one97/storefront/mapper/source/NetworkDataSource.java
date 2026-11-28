package net.one97.storefront.mapper.source;

import android.content.Context;
import android.net.Uri;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.H8UuVVi;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.mapper.JSONMapper;
import net.one97.storefront.mapper.JsonMapperException;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010#\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J.\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b&\u0010'J+\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lnet/one97/storefront/mapper/source/NetworkDataSource;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lorg/json/JSONObject;", "config", "Lkotlinx/coroutines/flow/HicDZW;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;", "", "makeApiCall", "(Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dataJson", "Lnet/one97/storefront/modal/sfcommon/View;", "parentView", "", "resPos", "", "isForceDeeplink", "extractViewFromConfig", "(Lorg/json/JSONObject;Lorg/json/JSONObject;Lnet/one97/storefront/modal/sfcommon/View;IZ)Lnet/one97/storefront/modal/sfcommon/View;", "Lnet/one97/storefront/modal/sfcommon/Item$LayoutData;", "itemLayoutData", "(Lorg/json/JSONObject;)Lnet/one97/storefront/modal/sfcommon/Item$LayoutData;", "Lnet/one97/storefront/modal/sfcommon/MetaLayout;", "viewMetaLayout", "(Lorg/json/JSONObject;)Lnet/one97/storefront/modal/sfcommon/MetaLayout;", "", "viewList", "reorderedList", "(Ljava/util/List;Lorg/json/JSONObject;)Ljava/util/List;", "Lorg/json/JSONArray;", "viewMapping", "res", "getViewBasedOnViewConfig", "(Lnet/one97/storefront/modal/sfcommon/View;Lorg/json/JSONArray;Lorg/json/JSONObject;)Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "getProcessedOutput", "(Lnet/one97/storefront/modal/sfcommon/View;Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offerResJson", "processApiResponse", "(Lnet/one97/storefront/modal/sfcommon/View;Lorg/json/JSONObject;Lorg/json/JSONObject;)Ljava/util/List;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkDataSource {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: net.one97.storefront.mapper.source.NetworkDataSource$getProcessedOutput$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.mapper.source.NetworkDataSource", f = "NetworkDataSource.kt", i = {0, 0, 0, 0, 1}, l = {32, 32}, m = "getProcessedOutput", n = {"this", SFConstants.VIEW, "config", "ret", "ret"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkDataSource.this.getProcessedOutput(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.mapper.source.NetworkDataSource$makeApiCall$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/channels/JmXmcSi;", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Response;", "", "", "<anonymous>", "(Lkotlinx/coroutines/channels/JmXmcSi;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.mapper.source.NetworkDataSource$makeApiCall$2", f = "NetworkDataSource.kt", i = {}, l = {SFConstants.STATIC_COMBO_52_RATIO_WIDTH}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27602 extends SuspendLambda implements Function2<JmXmcSi, Continuation<? super Unit>, Object> {
        final /* synthetic */ JSONObject $config;
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27602(JSONObject jSONObject, Context context, Continuation<? super C27602> continuation) {
            super(2, continuation);
            this.$config = jSONObject;
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3() {
            LogUtils.d("SFBaseViewHolder", "closing api channel on response");
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C27602 c27602 = new C27602(this.$config, this.$context, continuation);
            c27602.L$0 = obj;
            return c27602;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v5, types: [T, java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v8, types: [T, org.json.JSONObject] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                Uri.Builder builderBuildUpon = Uri.parse(this.$config.getString("url")).buildUpon();
                CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
                if (StringsKt.equals(this.$config.getString("method"), "POST", true)) {
                    methodType = CJRCommonNetworkCall.MethodType.POST;
                }
                boolean z10 = false;
                if (this.$config.has("apiPath")) {
                    String string = this.$config.getString("apiPath");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (string.charAt(0) == '/') {
                        string = string.substring(1);
                        Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                    }
                    builderBuildUpon.appendEncodedPath(string);
                }
                if (this.$config.has(SFMiYa.INTENT_QUERY)) {
                    JSONObject jSONObject = this.$config.getJSONObject(SFMiYa.INTENT_QUERY);
                    Iterator<String> itKeys = jSONObject.keys();
                    boolean zOptBoolean = this.$config.optBoolean("is_query_encoded", false);
                    int i11 = 0;
                    String str = "";
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (i11 > 0) {
                            str = str + "&";
                        }
                        if (zOptBoolean) {
                            str = str + next + SFMiYa.EQUAL_TO + jSONObject.getString(next);
                        } else {
                            builderBuildUpon.appendQueryParameter(next, jSONObject.getString(next));
                        }
                        i11++;
                    }
                    if (zOptBoolean) {
                        builderBuildUpon.encodedQuery(str);
                    }
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? string2 = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                objectRef.element = string2;
                HashMap map = new HashMap();
                if (this.$config.has("headers")) {
                    JSONObject jSONObject2 = this.$config.getJSONObject("headers");
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        String string3 = jSONObject2.getString(next2);
                        if (StringsKt.equals$default(string3, "$cust_id", z10, 2, null)) {
                            string3 = SFArtifact.getInstance().getCommunicationListener().getUserId(this.$context);
                        } else if (StringsKt.equals$default(string3, "$sso_token", z10, 2, null)) {
                            string3 = SFArtifact.getInstance().getCommunicationListener().getSSOToken(this.$context);
                        }
                        if (string3 != null) {
                            map.put(next2, string3);
                        }
                        z10 = false;
                    }
                }
                LogUtils.d("SFBaseViewHolder", "makeApiCall headers is : " + map);
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = "";
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                if (this.$config.has(PBHawkeyeErrorHandler.FABRIC_ATTR_BODY)) {
                    objectRef3.element = new JSONObject();
                    JSONObject jSONObject3 = this.$config.getJSONObject(PBHawkeyeErrorHandler.FABRIC_ATTR_BODY);
                    Iterator<String> itKeys3 = jSONObject3.keys();
                    while (itKeys3.hasNext()) {
                        String next3 = itKeys3.next();
                        Iterator<String> it2 = itKeys3;
                        String string4 = jSONObject3.getString(next3);
                        JSONObject jSONObject4 = jSONObject3;
                        if (StringsKt.equals$default(string4, "$cust_id", false, 2, null)) {
                            string4 = SFArtifact.getInstance().getCommunicationListener().getUserId(this.$context);
                        } else if (StringsKt.equals$default(string4, "$sso_token", false, 2, null)) {
                            string4 = SFArtifact.getInstance().getCommunicationListener().getSSOToken(this.$context);
                        }
                        if (string4 != null) {
                            ((JSONObject) objectRef3.element).put(next3, string4);
                        }
                        itKeys3 = it2;
                        jSONObject3 = jSONObject4;
                    }
                }
                LogUtils.d("SFBaseViewHolder", " url is : " + objectRef.element);
                CJRCommonNetworkCallBuilder paytmCommonApiListener = new CJRCommonNetworkCallBuilder().setContext(this.$context).setUrl((String) objectRef.element).setRequestHeaders(map).setType(methodType).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setModel(new StringResponseModel()).setScreenName("storefront-widget").setDefaultParamsNeeded(true).setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: net.one97.storefront.mapper.source.NetworkDataSource$makeApiCall$2$network$1
                    @Override // com.paytm.network.listener.PaytmCommonApiListener
                    public void handleErrorCode(int p10, IJRPaytmDataModel p11, NetworkCustomError p12) {
                        LogUtils.d("SFBaseViewHolder", "error response for url : " + ((Object) objectRef.element) + " : " + p10);
                        jmXmcSi.eLbhX59K(new SFAsyncDataSourceManager.Response(SFAsyncDataSourceManager.Status.FAILURE, ""));
                        jmXmcSi.c1pvtY(p12);
                    }

                    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.String] */
                    @Override // com.paytm.network.listener.PaytmCommonApiListener
                    public void onApiSuccess(IJRPaytmDataModel p10) {
                        LogUtils.d("SFBaseViewHolder", "success response for url : " + ((Object) objectRef.element));
                        if (p10 != null) {
                            Ref.ObjectRef<String> objectRef4 = objectRef2;
                            JmXmcSi jmXmcSi2 = jmXmcSi;
                            ?? rawResponse = ((StringResponseModel) p10).getRawResponse();
                            if (rawResponse != 0) {
                                objectRef4.element = rawResponse;
                                jmXmcSi2.eLbhX59K(new SFAsyncDataSourceManager.Response(SFAsyncDataSourceManager.Status.SUCCESS, objectRef4.element));
                                H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi2, null, 1, null);
                            }
                        }
                    }
                });
                JSONObject jSONObject5 = (JSONObject) objectRef3.element;
                if (jSONObject5 != null) {
                    paytmCommonApiListener.setRequestBody(jSONObject5.toString());
                }
                paytmCommonApiListener.build().performNetworkRequest();
                Function0 function0 = new Function0() { // from class: net.one97.storefront.mapper.source.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkDataSource.C27602.invokeSuspend$lambda$3();
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((C27602) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final View extractViewFromConfig(JSONObject config, JSONObject dataJson, View parentView, int resPos, boolean isForceDeeplink) throws JSONException, JsonMapperException {
        Object tagItemLayoutModel;
        String string;
        List<Item> listMapReqToResJson = new JSONMapper().mapReqToResJson(config, dataJson, isForceDeeplink, Item.class);
        if (listMapReqToResJson.isEmpty()) {
            return null;
        }
        for (Item item : listMapReqToResJson) {
            String str = item.getmId();
            if (str == null || str.length() == 0) {
                item.toString();
                item.setmId(String.valueOf(SFUtils.INSTANCE.getAsciiItemId(item.getmTitle(), item.getItemSubtitle(), item.getmName(), item.getUrl(), item.getIconUrl())));
            }
        }
        View viewBasedOnViewConfig = getViewBasedOnViewConfig(parentView, config.optJSONArray("viewMapping"), dataJson);
        if (dataJson.has("title")) {
            viewBasedOnViewConfig.setTitle(dataJson.getString("title"));
        }
        if (dataJson.has("tags")) {
            viewBasedOnViewConfig.setOfferTag(dataJson.getString("tags"));
        }
        if (dataJson.has(SFConstants.KEY_VIEW_LAYOUT)) {
            JSONObject jSONObject = dataJson.getJSONObject(SFConstants.KEY_VIEW_LAYOUT);
            if (jSONObject.has("view_type") && (string = jSONObject.getString("view_type")) != null && string.length() != 0 && Intrinsics.areEqual(string, ViewHolderFactory.TYPE_LIST_SMALL_TI)) {
                viewBasedOnViewConfig.setType(string);
            }
        }
        boolean zOptBoolean = config.optBoolean("is_bulk", false);
        if (viewBasedOnViewConfig.getId() == null || Intrinsics.areEqual(viewBasedOnViewConfig.getId(), parentView.getId())) {
            if (zOptBoolean) {
                SFUtils sFUtils = SFUtils.INSTANCE;
                Long id2 = parentView.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                viewBasedOnViewConfig.setId(Long.valueOf(sFUtils.getAsciiViewId(id2.longValue(), viewBasedOnViewConfig.getTitle())));
            } else {
                viewBasedOnViewConfig.setId(parentView.getId());
            }
            viewBasedOnViewConfig.getId();
        } else {
            Long id3 = parentView.getId();
            Long id4 = viewBasedOnViewConfig.getId();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(id3);
            sb2.append(id4);
            viewBasedOnViewConfig.setId(Long.valueOf(Long.parseLong(sb2.toString())));
        }
        viewBasedOnViewConfig.setParentId(parentView.getId().toString());
        if (zOptBoolean) {
            try {
                Uri uri = Uri.parse(parentView.getSeourl());
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Uri.Builder builderBuildUpon = Uri.parse(parentView.getSeourl()).buildUpon();
                builderBuildUpon.clearQuery();
                for (String str2 : queryParameterNames) {
                    if (str2.equals(SFMiYa.CASHBACK_OFFER_TAG)) {
                        builderBuildUpon.appendQueryParameter(str2, viewBasedOnViewConfig.getOfferTag());
                    } else {
                        builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
                    }
                    uri.getQueryParameter(str2);
                    builderBuildUpon.toString();
                }
                viewBasedOnViewConfig.setSeourl(builderBuildUpon.build().toString());
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }
        if (viewBasedOnViewConfig.getmMetaLayout() == null) {
            viewBasedOnViewConfig.setMetaLayout(new MetaLayout());
        }
        MetaLayout metaLayout = viewBasedOnViewConfig.getmMetaLayout();
        String bgColor = metaLayout != null ? metaLayout.getBgColor() : null;
        viewBasedOnViewConfig.getType();
        viewBasedOnViewConfig.getStorefrontUiType();
        if (bgColor == null || bgColor.length() == 0) {
            bgColor = "#FFFFFF";
        }
        viewBasedOnViewConfig.getType();
        MetaLayout metaLayout2 = viewBasedOnViewConfig.getmMetaLayout();
        if (metaLayout2 != null) {
            metaLayout2.setBgColor(dataJson.optString(Item.KEY_CTA_BG_COLOR, bgColor));
        }
        MetaLayout metaLayoutViewMetaLayout = viewMetaLayout(dataJson);
        if (metaLayoutViewMetaLayout != null) {
            viewBasedOnViewConfig.setMetaLayout(metaLayoutViewMetaLayout);
        }
        List<Item> items = viewBasedOnViewConfig.getItems();
        if (items == null) {
            items = new ArrayList<>();
        }
        viewBasedOnViewConfig.setItems(items);
        viewBasedOnViewConfig.getItems().addAll(listMapReqToResJson);
        Properties properties = parentView.getProperties();
        if (properties != null && (tagItemLayoutModel = properties.getTagItemLayoutModel()) != null && (tagItemLayoutModel instanceof Map)) {
            dataJson.put(SFConstants.KEY_ITEM_LAYOUT, JSONObject.wrap(tagItemLayoutModel));
        }
        Item.LayoutData layoutDataItemLayoutData = itemLayoutData(dataJson);
        if (layoutDataItemLayoutData != null) {
            List<Item> items2 = viewBasedOnViewConfig.getItems();
            Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
            List<Item> list = items2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ((Item) it2.next()).setLayout(layoutDataItemLayoutData);
                arrayList.add(Unit.INSTANCE);
            }
        }
        viewBasedOnViewConfig.setItemData(parentView.isCacheResponse());
        return viewBasedOnViewConfig;
    }

    public static /* synthetic */ View extractViewFromConfig$default(NetworkDataSource networkDataSource, JSONObject jSONObject, JSONObject jSONObject2, View view, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return networkDataSource.extractViewFromConfig(jSONObject, jSONObject2, view, i10, z10);
    }

    private final View getViewBasedOnViewConfig(View parentView, JSONArray viewMapping, JSONObject res) {
        View view = new View();
        try {
            JSONObject jSONObject = new JSONObject(SFGsonUtils.INSTANCE.getMGson().toJson(parentView));
            if (viewMapping != null) {
                int length = viewMapping.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObjectOptJSONObject = viewMapping.optJSONObject(i10);
                    String strOptString = jSONObjectOptJSONObject.optString("field");
                    Object objOpt = res.opt(jSONObjectOptJSONObject.optString("path"));
                    if (objOpt != null) {
                        jSONObject.put(strOptString, objOpt);
                    }
                }
            }
            return (View) SFGsonUtils.INSTANCE.getMGson().fromJson(jSONObject.toString(), View.class);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return view;
        }
    }

    private final Item.LayoutData itemLayoutData(JSONObject dataJson) {
        Item.LayoutData layoutData;
        if (!dataJson.has(SFConstants.KEY_ITEM_LAYOUT) || (layoutData = (Item.LayoutData) SFGsonUtils.getPojo$default(SFGsonUtils.INSTANCE, dataJson.getJSONObject(SFConstants.KEY_ITEM_LAYOUT).toString(), Item.LayoutData.class, false, 4, null)) == null) {
            return null;
        }
        return layoutData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object makeApiCall(Context context, JSONObject jSONObject, Continuation<? super HicDZW> continuation) {
        return Lx1jI.ivfTYNl(new C27602(jSONObject, context, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<View> reorderedList(List<? extends View> viewList, JSONObject config) throws JSONException {
        if (!config.has(SFMiYa.INTENT_QUERY)) {
            return viewList;
        }
        JSONObject jSONObject = config.getJSONObject(SFMiYa.INTENT_QUERY);
        if (!jSONObject.has("offer_tag")) {
            return viewList;
        }
        String string = jSONObject.getString("offer_tag");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Iterable<IndexedValue> iterableWithIndex = CollectionsKt.withIndex(StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null));
        final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
        for (IndexedValue indexedValue : iterableWithIndex) {
            Pair pair = TuplesKt.to(indexedValue.getValue(), Integer.valueOf(indexedValue.getIndex()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        final Comparator comparatorNullsLast = ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
        return CollectionsKt.sortedWith(viewList, new Comparator() { // from class: net.one97.storefront.mapper.source.NetworkDataSource$reorderedList$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return comparatorNullsLast.compare((Integer) linkedHashMap.get(((View) t10).getOfferTag()), (Integer) linkedHashMap.get(((View) t11).getOfferTag()));
            }
        });
    }

    private final MetaLayout viewMetaLayout(JSONObject dataJson) {
        MetaLayout metaLayout;
        if (!dataJson.has(SFConstants.KEY_VIEW_LAYOUT) || (metaLayout = (MetaLayout) SFGsonUtils.getPojo$default(SFGsonUtils.INSTANCE, dataJson.getJSONObject(SFConstants.KEY_VIEW_LAYOUT).toString(), MetaLayout.class, false, 4, null)) == null) {
            return null;
        }
        return metaLayout;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        if (((kotlinx.coroutines.flow.HicDZW) r9).collect(r4, r0) == r1) goto L22;
     */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getProcessedOutput(net.one97.storefront.modal.sfcommon.View r6, android.content.Context r7, final org.json.JSONObject r8, kotlin.coroutines.Continuation<? super java.util.List<? extends net.one97.storefront.modal.sfcommon.View>> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof net.one97.storefront.mapper.source.NetworkDataSource.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            net.one97.storefront.mapper.source.NetworkDataSource$getProcessedOutput$1 r0 = (net.one97.storefront.mapper.source.NetworkDataSource.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.storefront.mapper.source.NetworkDataSource$getProcessedOutput$1 r0 = new net.one97.storefront.mapper.source.NetworkDataSource$getProcessedOutput$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8b
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.L$3
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            java.lang.Object r7 = r0.L$2
            r8 = r7
            org.json.JSONObject r8 = (org.json.JSONObject) r8
            java.lang.Object r7 = r0.L$1
            net.one97.storefront.modal.sfcommon.View r7 = (net.one97.storefront.modal.sfcommon.View) r7
            java.lang.Object r2 = r0.L$0
            net.one97.storefront.mapper.source.NetworkDataSource r2 = (net.one97.storefront.mapper.source.NetworkDataSource) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L72
        L4d:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r9.element = r2
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r8
            r0.L$3 = r9
            r0.label = r4
            java.lang.Object r7 = r5.makeApiCall(r7, r8, r0)
            if (r7 != r1) goto L6d
            goto L8a
        L6d:
            r2 = r7
            r7 = r6
            r6 = r9
            r9 = r2
            r2 = r5
        L72:
            kotlinx.coroutines.flow.HicDZW r9 = (kotlinx.coroutines.flow.HicDZW) r9
            net.one97.storefront.mapper.source.NetworkDataSource$getProcessedOutput$2 r4 = new net.one97.storefront.mapper.source.NetworkDataSource$getProcessedOutput$2
            r4.<init>()
            r0.L$0 = r6
            r7 = 0
            r0.L$1 = r7
            r0.L$2 = r7
            r0.L$3 = r7
            r0.label = r3
            java.lang.Object r7 = r9.collect(r4, r0)
            if (r7 != r1) goto L8b
        L8a:
            return r1
        L8b:
            T r6 = r6.element
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.mapper.source.NetworkDataSource.getProcessedOutput(net.one97.storefront.modal.sfcommon.View, android.content.Context, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<View> processApiResponse(View parentView, JSONObject config, JSONObject offerResJson) throws JSONException, JsonMapperException {
        JSONObject jSONObject;
        View view;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(offerResJson, "offerResJson");
        new ArrayList();
        ArrayList arrayList = new ArrayList();
        boolean zOptBoolean = config.optBoolean("is_bulk", false);
        String strOptString = config.optString("bulk_root", "");
        boolean zOptBoolean2 = config.optBoolean("is_force_deeplink", false);
        if (zOptBoolean) {
            JSONArray jSONArray = offerResJson.getJSONArray(strOptString);
            int length = jSONArray.length();
            int i10 = 0;
            while (i10 < length) {
                try {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    Intrinsics.checkNotNull(jSONObject3);
                    view = parentView;
                    jSONObject2 = config;
                    try {
                        View viewExtractViewFromConfig = extractViewFromConfig(jSONObject2, jSONObject3, view, i10, zOptBoolean2);
                        if (viewExtractViewFromConfig != null) {
                            HashMap<Object, Object> stateMap = viewExtractViewFromConfig.getStateMap();
                            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                            stateMap.put(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
                            arrayList.add(viewExtractViewFromConfig);
                        }
                    } catch (JsonMapperException e10) {
                        e = e10;
                        LogUtils.printStackTrace(e);
                    }
                } catch (JsonMapperException e11) {
                    e = e11;
                    view = parentView;
                    jSONObject2 = config;
                }
                i10++;
                config = jSONObject2;
                parentView = view;
            }
            jSONObject = config;
        } else {
            jSONObject = config;
            View viewExtractViewFromConfig2 = extractViewFromConfig(jSONObject, offerResJson, parentView, 0, zOptBoolean2);
            if (viewExtractViewFromConfig2 != null) {
                HashMap<Object, Object> stateMap2 = viewExtractViewFromConfig2.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
                stateMap2.put(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
                arrayList.add(viewExtractViewFromConfig2);
            }
        }
        return reorderedList(arrayList, jSONObject);
    }
}
