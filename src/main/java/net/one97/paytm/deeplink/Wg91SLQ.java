package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.OhhnIqrf;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.home.threePWebView.ThreePWebViewActivity;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.constant.SFCacheOperation;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfpopuplanding.ui.SFPopupLandingActivity;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.apprating.PaytmAppRatingWidget;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Wg91SLQ {
    public static final Wg91SLQ eszJ2B0a = new Wg91SLQ();
    public static final String aXYSYCVY = "storefront";
    public static final String eLbhX59K = "3PRedeem";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ SFCacheOperation vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ SFCacheOperation $operation;
            final /* synthetic */ SFCacheItem $sFCacheItemNew;
            int label;

            /* JADX INFO: renamed from: net.one97.paytm.deeplink.Wg91SLQ$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1609MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Context $context;
                final /* synthetic */ String $msg;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1609MY3jR(Context context, String str, Continuation<? super C1609MY3jR> continuation) {
                    super(2, continuation);
                    this.$context = context;
                    this.$msg = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1609MY3jR(this.$context, this.$msg, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Toast.makeText(this.$context, this.$msg, 0).show();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1609MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(SFCacheOperation sFCacheOperation, SFCacheItem sFCacheItem, Context context, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$operation = sFCacheOperation;
                this.$sFCacheItemNew = sFCacheItem;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$operation, this.$sFCacheItemNew, this.$context, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0076, code lost:
            
                if (kotlinx.coroutines.HicDZW.dUI84(r1, r3, r6) == r0) goto L19;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r6.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L79
                L12:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1a:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L30
                L1e:
                    kotlin.ResultKt.throwOnFailure(r7)
                    net.one97.storefront.utils.SFCacheUtils$Companion r7 = net.one97.storefront.utils.SFCacheUtils.INSTANCE
                    net.one97.storefront.constant.SFCacheOperation r1 = r6.$operation
                    net.one97.storefront.modal.SFCacheItem r4 = r6.$sFCacheItemNew
                    r6.label = r3
                    java.lang.Object r7 = r7.update(r1, r4, r6)
                    if (r7 != r0) goto L30
                    goto L78
                L30:
                    java.lang.Boolean r7 = (java.lang.Boolean) r7
                    boolean r7 = r7.booleanValue()
                    if (r7 == 0) goto L51
                    net.one97.storefront.constant.SFCacheOperation r7 = r6.$operation
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>()
                    java.lang.String r3 = "Successfully done SfCacheItem operation -> "
                    r1.append(r3)
                    r1.append(r7)
                    java.lang.String r7 = " "
                    r1.append(r7)
                    java.lang.String r7 = r1.toString()
                    goto L64
                L51:
                    net.one97.storefront.constant.SFCacheOperation r7 = r6.$operation
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>()
                    java.lang.String r3 = "Failed operation -> "
                    r1.append(r3)
                    r1.append(r7)
                    java.lang.String r7 = r1.toString()
                L64:
                    kotlinx.coroutines.MNBnd r1 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                    net.one97.paytm.deeplink.Wg91SLQ$AAnYcst$MY3jR$MY3jR r3 = new net.one97.paytm.deeplink.Wg91SLQ$AAnYcst$MY3jR$MY3jR
                    android.content.Context r4 = r6.$context
                    r5 = 0
                    r3.<init>(r4, r7, r5)
                    r6.label = r2
                    java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r1, r3, r6)
                    if (r7 != r0) goto L79
                L78:
                    return r0
                L79:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.deeplink.Wg91SLQ.AAnYcst.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(boolean z10, SFCacheOperation sFCacheOperation, Context context) {
            this.njNibPNp = z10;
            this.vo5p9AUA = sFCacheOperation;
            this.gmzPK = context;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            Toast.makeText(this.gmzPK, "Sf Cache Item operation failed from API", 0).show();
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            try {
                if (iJRPaytmDataModel instanceof StringResponseModel) {
                    SFCacheItem sFCacheItem = (SFCacheItem) new Gson().fromJson(((StringResponseModel) iJRPaytmDataModel).getRawResponse(), SFCacheItem.class);
                    if (this.njNibPNp) {
                        String strValueOf = String.valueOf(Random.INSTANCE.nextInt(100, 1000));
                        sFCacheItem.setUniqueId(strValueOf);
                        sFCacheItem.getItem().setUniqueId(strValueOf);
                    }
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, null, null, new MY3jR(this.vo5p9AUA, new SFCacheItem(sFCacheItem.getItem(), sFCacheItem.getPageId(), sFCacheItem.getEventPriority()), this.gmzPK, null), 3, null);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ SFCacheOperation vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.deeplink.Wg91SLQ$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1610MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ boolean $isRandomIsGenEnable;
            final /* synthetic */ SFCacheOperation $operation;
            final /* synthetic */ IJRPaytmDataModel $p0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1610MY3jR(Context context, IJRPaytmDataModel iJRPaytmDataModel, SFCacheOperation sFCacheOperation, boolean z10, Continuation<? super C1610MY3jR> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$p0 = iJRPaytmDataModel;
                this.$operation = sFCacheOperation;
                this.$isRandomIsGenEnable = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1610MY3jR(this.$context, this.$p0, this.$operation, this.$isRandomIsGenEnable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                    Context context = this.$context;
                    Intrinsics.checkNotNull(context);
                    String rawResponse = ((StringResponseModel) this.$p0).getRawResponse();
                    int i11 = SFCacheOperation.UPDATE == this.$operation ? 0 : 1;
                    boolean z10 = this.$isRandomIsGenEnable;
                    this.label = 1;
                    if (companion.updateProgressItemsFromH5(context, rawResponse, i11, z10, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1610MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(Context context, SFCacheOperation sFCacheOperation, boolean z10) {
            this.njNibPNp = context;
            this.vo5p9AUA = sFCacheOperation;
            this.gmzPK = z10;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            Toast.makeText(this.njNibPNp, "Sf Cache Item operation failed from API", 0).show();
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof StringResponseModel) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new C1610MY3jR(this.njNibPNp, iJRPaytmDataModel, this.vo5p9AUA, this.gmzPK, null), 3, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<String> $pageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Ref.ObjectRef<String> objectRef, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$pageId = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$pageId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                String str = this.$pageId.element;
                this.label = 1;
                obj = companion.fetch(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List<Item> list = (List) obj;
            if (!list.isEmpty()) {
                for (Item item : list) {
                    item.getUniqueId();
                    item.getmTitle();
                    item.getStorefrontId();
                    item.getmDueDate();
                    item.getmExpiryDate();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final String aXYSYCVY(Uri uri) {
        String encodedQuery;
        int i10;
        int iIndexOf$default;
        if (uri == null || (encodedQuery = uri.getEncodedQuery()) == null) {
            return null;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= encodedQuery.length() || (iIndexOf$default = StringsKt.indexOf$default((CharSequence) encodedQuery, p497q7.SFMiYa.DEEPLINK_URL_PREFIX, i11, false, 4, (Object) null)) < 0) {
                i10 = -1;
            } else if (iIndexOf$default == 0 || encodedQuery.charAt(iIndexOf$default - 1) == '&') {
                i10 = iIndexOf$default + 4;
            } else {
                i11 = iIndexOf$default + 1;
            }
            int i12 = i10;
            if (i12 < 0) {
                return null;
            }
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"id", "flow", "flowname"});
            int length = encodedQuery.length();
            Iterator it2 = listListOf.iterator();
            while (it2.hasNext()) {
                int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) encodedQuery, "&" + ((String) it2.next()) + p497q7.SFMiYa.EQUAL_TO, i12, false, 4, (Object) null);
                if (i12 <= iIndexOf$default2 && iIndexOf$default2 < length) {
                    length = iIndexOf$default2;
                }
            }
            String strSubstring = encodedQuery.substring(i12, length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Uri.decode(strSubstring);
        }
    }

    public final SFEventType dUI84(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1073110228) {
                if (iHashCode != -260025288) {
                    if (iHashCode == 1869953037 && str.equals("SF_REMINDER_REMOVE_ITEM")) {
                        return SFEventType.SF_REMINDER_REMOVE_ITEM.INSTANCE;
                    }
                } else if (str.equals("SF_REMOVE_URGENT_COMMS")) {
                    return SFEventType.SF_REMOVE_URGENT_COMMS.INSTANCE;
                }
            } else if (str.equals("SF_WIDGET_REFRESH")) {
                return SFEventType.SF_WIDGET_REFRESH.INSTANCE;
            }
        }
        return SFEventType.SF_UNKNOWN_ACTION.INSTANCE;
    }

    public final String eLbhX59K(Uri uri, String str) {
        String encodedQuery;
        if (uri != null && (encodedQuery = uri.getEncodedQuery()) != null) {
            for (String str2 : StringsKt.split$default((CharSequence) encodedQuery, new String[]{"&"}, false, 0, 6, (Object) null)) {
                if (StringsKt.startsWith$default(str2, str + p497q7.SFMiYa.EQUAL_TO, false, 2, (Object) null)) {
                    String strSubstring = str2.substring(str.length() + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return strSubstring;
                }
            }
        }
        return null;
    }

    public final boolean eszJ2B0a(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String strRjljd6i = rjljd6i(deepLinkData);
        if (StringsKt.equals$default(strRjljd6i, SFConstants.SF_POPUP, false, 2, null) || StringsKt.equals$default(strRjljd6i, SFConstants.SF_GOOGLE_RATING, false, 2, null) || StringsKt.equals$default(strRjljd6i, SFConstants.SF_PLAY_STORE, false, 2, null)) {
            return true;
        }
        if (p480pl.MY3jR.oZ7qYn() && StringsKt.equals$default(strRjljd6i, "sfCacheItem", false, 2, null)) {
            return true;
        }
        return (p480pl.MY3jR.oZ7qYn() && StringsKt.equals$default(strRjljd6i, "sfRecentCacheItem", false, 2, null)) || StringsKt.equals(eLbhX59K, strRjljd6i, true);
    }

    public final void ivfTYNl(String str, SFCacheOperation sFCacheOperation, String str2) {
        boolean z10 = !StringsKt.equals("0", str2, true);
        Context context = SFArtifact.getInstance().getContext();
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setType(CJRCommonNetworkCall.MethodType.GET).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("/").setUrl(str).setModel(new StringResponseModel()).setPaytmCommonApiListener(new AAnYcst(z10, sFCacheOperation, context)).build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }

    public final HashMap oZ7qYn(String str) {
        Object queryParameter;
        HashMap map = new HashMap();
        try {
            Uri uri = Uri.parse(str);
            for (String str2 : uri.getQueryParameterNames()) {
                if (StringsKt.equals("sfEventType", str2, true)) {
                    String queryParameter2 = uri.getQueryParameter(str2);
                    queryParameter = queryParameter2 != null ? eszJ2B0a.dUI84(queryParameter2) : null;
                } else {
                    queryParameter = uri.getQueryParameter(str2);
                }
                map.put(str2, queryParameter);
            }
        } catch (Exception unused) {
        }
        return map;
    }

    public final SFEventModel osx7Pl0E(String str) {
        HashMap mapOZ7qYn = oZ7qYn(str);
        Gson gson = new Gson();
        JsonElement jsonTree = gson.toJsonTree(mapOZ7qYn);
        Intrinsics.checkNotNullExpressionValue(jsonTree, "toJsonTree(...)");
        Object objFromJson = gson.fromJson(jsonTree, (Class<Object>) SFEventModel.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        SFEventModel sFEventModel = (SFEventModel) objFromJson;
        Object obj = mapOZ7qYn.get("sfEventType");
        if (obj == null) {
            return null;
        }
        sFEventModel.setSfEventType((SFEventType) obj);
        return sFEventModel;
    }

    public final void qLLw0g(String str) {
        String str2;
        SFCacheOperation sFCacheOperationFromValue;
        Uri uri = Uri.parse(str);
        String strValueOf = "";
        String strValueOf2 = "1";
        if (uri != null) {
            String strValueOf3 = uri.getQueryParameter("operation") != null ? String.valueOf(uri.getQueryParameter("operation")) : "";
            strValueOf = uri.getQueryParameter("url") != null ? String.valueOf(uri.getQueryParameter("url")) : "";
            strValueOf2 = uri.getQueryParameter("random") != null ? String.valueOf(uri.getQueryParameter("random")) : "1";
            str2 = strValueOf;
            strValueOf = strValueOf3;
        } else {
            str2 = "";
        }
        if (StringsKt.isBlank(strValueOf) || (sFCacheOperationFromValue = SFCacheOperation.INSTANCE.fromValue(Integer.parseInt(strValueOf))) == null) {
            return;
        }
        eszJ2B0a.zDWsfFRp(str2, sFCacheOperationFromValue, strValueOf2);
    }

    public final String rjljd6i(DeepLinkData deepLinkData) {
        if (TextUtils.isEmpty(deepLinkData.getUrlType())) {
            return Intrinsics.areEqual("paytmmp://", deepLinkData.getMDeepLinkUrl()) ? Uri.parse(deepLinkData.getMDeepLinkUrl()).getHost() : "";
        }
        return deepLinkData.getUrlType();
    }

    public final void zDWsfFRp(String str, SFCacheOperation sFCacheOperation, String str2) {
        boolean z10 = !StringsKt.equals("0", str2, true);
        Context context = SFArtifact.getInstance().getContext();
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setType(CJRCommonNetworkCall.MethodType.GET).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("/").setUrl(str).setModel(new StringResponseModel()).setPaytmCommonApiListener(new MY3jR(context, sFCacheOperation, z10)).build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [T, java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final JmXmcSi zPJpxWz(Context context, DeepLinkData deepLinkData) {
        String str;
        SFEventModel sFEventModelOsx7Pl0E;
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intent intent = new Intent();
        sFEventModel = null;
        SFEventModel sFEventModel = null;
        if (StringsKt.equals$default(deepLinkData.getUrlType(), SFConstants.SF_POPUP, false, 2, null)) {
            intent.setClass(context, SFPopupLandingActivity.class);
            intent.putExtra("deeplink", deepLinkData.getMDeepLinkUrl());
        } else {
            String strValueOf = "";
            if (StringsKt.equals$default(deepLinkData.getUrlType(), SFConstants.SF_GOOGLE_RATING, false, 2, null)) {
                if (!(context instanceof Activity)) {
                    return new JmXmcSi.MY3jR("Context is not an activity");
                }
                Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri == null || (queryParameter = mDeepLinkUri.getQueryParameter("vertical")) == null) {
                    queryParameter = aXYSYCVY;
                }
                PaytmAppRatingWidget.INSTANCE.displayGooglePopup((Activity) context, queryParameter, (mDeepLinkUri == null || (queryParameter3 = mDeepLinkUri.getQueryParameter(SFConstants.INTENT_PARAM_VERTICAL_KEY)) == null) ? "" : queryParameter3, (mDeepLinkUri == null || (queryParameter2 = mDeepLinkUri.getQueryParameter("transaction_detail")) == null) ? "" : queryParameter2, null);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (StringsKt.equals$default(deepLinkData.getUrlType(), SFConstants.SF_PLAY_STORE, false, 2, null)) {
                p497q7.Lx1jI.sjlceay(context);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (p480pl.MY3jR.oZ7qYn() && Intrinsics.areEqual("sfflux", deepLinkData.getUrlType())) {
                String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
                if (mDeepLinkUrl != null && (sFEventModelOsx7Pl0E = eszJ2B0a.osx7Pl0E(mDeepLinkUrl)) != null) {
                    sFEventModel = sFEventModelOsx7Pl0E;
                }
                if (sFEventModel == null) {
                    Toast.makeText(context, "Invalid event type", 0).show();
                    return new JmXmcSi.MY3jR("Invalid event type");
                }
                p259id.AAnYcst.njNibPNp.eszJ2B0a(EventType.STOREFRONT_EVENT, sFEventModel);
                Toast.makeText(context, "Event published", 0).show();
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (StringsKt.equals(eLbhX59K, deepLinkData.getUrlType(), true)) {
                Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
                String strAXYSYCVY = aXYSYCVY(uri);
                String queryParameter4 = uri != null ? uri.getQueryParameter("flow") : null;
                String str2 = DxFIWmn.yRTlFNIiMMtsvz;
                String strELbhX59K = eLbhX59K(uri, str2);
                if (strAXYSYCVY == null) {
                    return new JmXmcSi.MY3jR("No Url present");
                }
                Intent intent2 = new Intent(context, (Class<?>) ThreePWebViewActivity.class);
                intent2.putExtra("url", strAXYSYCVY);
                intent2.putExtra(str2, strELbhX59K);
                intent2.putExtra("flow", queryParameter4);
                context.startActivity(intent2);
            } else {
                if (p480pl.MY3jR.oZ7qYn() && Intrinsics.areEqual("sfCacheItem", deepLinkData.getUrlType())) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    Uri uri2 = Uri.parse(deepLinkData.getMDeepLinkUrl());
                    String strValueOf2 = "1";
                    if (uri2 != null) {
                        String strValueOf3 = uri2.getQueryParameter("operation") != null ? String.valueOf(uri2.getQueryParameter("operation")) : "";
                        if (uri2.getQueryParameter(SFConstants.PAGE_ID) != null) {
                            objectRef.element = String.valueOf(uri2.getQueryParameter(SFConstants.PAGE_ID));
                        }
                        strValueOf = uri2.getQueryParameter("url") != null ? String.valueOf(uri2.getQueryParameter("url")) : "";
                        strValueOf2 = uri2.getQueryParameter("random") != null ? String.valueOf(uri2.getQueryParameter("random")) : "1";
                        str = strValueOf;
                        strValueOf = strValueOf3;
                    } else {
                        str = "";
                    }
                    if (StringsKt.isBlank(strValueOf)) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, null, null, new RFQ3AA8(objectRef, null), 3, null);
                        return new JmXmcSi.MY3jR("OPERATION Blank");
                    }
                    SFCacheOperation sFCacheOperationFromValue = SFCacheOperation.INSTANCE.fromValue(Integer.parseInt(strValueOf));
                    if (sFCacheOperationFromValue != null) {
                        eszJ2B0a.ivfTYNl(str, sFCacheOperationFromValue, strValueOf2);
                    }
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                if (p480pl.MY3jR.oZ7qYn() && Intrinsics.areEqual("sfRecentCacheItem", deepLinkData.getUrlType())) {
                    qLLw0g(deepLinkData.getMDeepLinkUrl());
                }
            }
        }
        try {
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            context.startActivity(intent);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        } catch (ActivityNotFoundException e10) {
            e10.getMessage();
            return new JmXmcSi.MY3jR("Something went wrong");
        } catch (NullPointerException e11) {
            intent.getPackage();
            e11.getMessage();
            return new JmXmcSi.MY3jR("Something went wrong");
        }
    }
}
