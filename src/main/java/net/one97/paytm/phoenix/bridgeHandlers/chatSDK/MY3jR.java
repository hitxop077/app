package net.one97.paytm.phoenix.bridgeHandlers.chatSDK;

import Yc.W7Cnq5;
import android.content.Context;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.usecase.channel.UjGBKKw;
import com.paytm.android.chat.usecase.channel.UvR31Td;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.content.model.ChatQueryResult;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.common.entity.pd.SuggestedPayeeData;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.deeplink.PDDeeplinkHandler;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.bridgeHandlers.BridgeHandlerUtils;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Fi.RFQ3AA8 $bridgeContext;
        final /* synthetic */ Context $context;
        final /* synthetic */ H5Event $event;
        final /* synthetic */ int $limit;
        final /* synthetic */ String $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, String str, int i10, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$source = str;
            this.$limit = i10;
            this.$event = h5Event;
            this.$bridgeContext = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, this.$source, this.$limit, this.$event, this.$bridgeContext, continuation);
        }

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
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    PDDeeplinkHandler pDDeeplinkHandler = PDDeeplinkHandler.eszJ2B0a;
                    Context applicationContext = this.$context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    String str = this.$source;
                    int i11 = this.$limit;
                    this.label = 1;
                    obj = pDDeeplinkHandler.rjljd6i(applicationContext, str, i11, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", true);
                JSONArray jSONArray = new JSONArray();
                for (SuggestedPayeeData suggestedPayeeData : (List) obj) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("name", suggestedPayeeData.getName());
                    String photo = suggestedPayeeData.getPhoto();
                    if (photo == null) {
                        photo = "";
                    }
                    jSONObject3.put("photo", photo);
                    jSONObject3.put("deeplink", suggestedPayeeData.getDeeplink());
                    jSONObject3.put("source", suggestedPayeeData.getSource());
                    jSONObject3.put("nameInitials", suggestedPayeeData.getNameInitials());
                    jSONArray.put(jSONObject3);
                }
                Unit unit = Unit.INSTANCE;
                jSONObject2.put("payees", jSONArray);
                jSONObject.put("data", jSONObject2);
                PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(this.$event, jSONObject, this.$bridgeContext);
            } catch (Exception unused) {
                PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(this.$event, Fi.AAnYcst.NOT_FOUND, "error while fetching suggested payees", this.$bridgeContext);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.bridgeHandlers.chatSDK.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1820MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Fi.RFQ3AA8 $bridgeContext;
        final /* synthetic */ Context $context;
        final /* synthetic */ JSONArray $customTypes;
        final /* synthetic */ H5Event $event;
        final /* synthetic */ Long $fromTimestamp;
        final /* synthetic */ Integer $limit;
        final /* synthetic */ String $searchQuery;
        final /* synthetic */ Boolean $shouldFetchLastMessage;
        final /* synthetic */ String $source;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.phoenix.bridgeHandlers.chatSDK.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1821MY3jR implements HicDZW {
            public final /* synthetic */ HicDZW njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.phoenix.bridgeHandlers.chatSDK.MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1822MY3jR implements JQAVH {
                public final /* synthetic */ JQAVH njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.phoenix.bridgeHandlers.chatSDK.MY3jR$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1823MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C1823MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C1822MY3jR.this.emit(null, this);
                    }
                }

                public C1822MY3jR(JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1823MY3jR c1823MY3jR;
                    if (continuation instanceof C1823MY3jR) {
                        c1823MY3jR = (C1823MY3jR) continuation;
                        int i10 = c1823MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1823MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1823MY3jR = new C1823MY3jR(continuation);
                        }
                    } else {
                        c1823MY3jR = new C1823MY3jR(continuation);
                    }
                    Object obj2 = c1823MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1823MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        JQAVH jqavh = this.njNibPNp;
                        if (obj instanceof ChatQueryResult.ChatChannels) {
                            c1823MY3jR.label = 1;
                            if (jqavh.emit(obj, c1823MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public C1821MY3jR(HicDZW hicDZW) {
                this.njNibPNp = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new C1822MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1820MY3jR(Context context, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, String str, Long l10, Boolean bool, JSONArray jSONArray, Integer num, String str2, Continuation<? super C1820MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$event = h5Event;
            this.$bridgeContext = rfq3aa8;
            this.$searchQuery = str;
            this.$fromTimestamp = l10;
            this.$shouldFetchLastMessage = bool;
            this.$customTypes = jSONArray;
            this.$limit = num;
            this.$source = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1820MY3jR(this.$context, this.$event, this.$bridgeContext, this.$searchQuery, this.$fromTimestamp, this.$shouldFetchLastMessage, this.$customTypes, this.$limit, this.$source, continuation);
        }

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
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Context applicationContext = this.$context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    com.paytm.android.chat.RFQ3AA8 rfq3aa8UTIfLNK0 = ChatDeepLinkHandler.uTIfLNK0(applicationContext);
                    CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.f809H5;
                    String str = this.$searchQuery;
                    Long l10 = this.$fromTimestamp;
                    Boolean bool = this.$shouldFetchLastMessage;
                    JSONArray jSONArray = this.$customTypes;
                    Integer num = this.$limit;
                    ChatChannelQuery.Builder builder = new ChatChannelQuery.Builder();
                    if (str != null) {
                        builder.searchQuery = str;
                    }
                    if (l10 != null) {
                        builder.fromTimestamp = l10.longValue();
                    }
                    if (bool != null) {
                        builder.shouldFetchLastMessage = bool.booleanValue();
                    }
                    if (jSONArray != null) {
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArray.length();
                        for (int i11 = 0; i11 < length; i11++) {
                            String strOptString = jSONArray.optString(i11, "");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            arrayList.add(strOptString);
                        }
                        builder.customTypes = SetsKt.setOf(new ChannelCustomType.Custom(CollectionsKt.toSet(arrayList)));
                    }
                    builder.limit = num != null ? num.intValue() : IntCompanionObject.MAX_VALUE;
                    Unit unit = Unit.INSTANCE;
                    C1821MY3jR c1821MY3jR = new C1821MY3jR(rfq3aa8UTIfLNK0.zDWsfFRp(verticalId, builder.build()));
                    this.label = 1;
                    obj = Lx1jI.nyeBEo(c1821MY3jR, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ChatQueryResult.ChatChannels chatChannels = (ChatQueryResult.ChatChannels) obj;
                if (chatChannels != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    String str2 = this.$source;
                    jSONObject2.put("success", true);
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator<T> it2 = chatChannels.channels.iterator();
                    while (it2.hasNext()) {
                        jSONArray2.put(new JSONObject(MY3jR.eszJ2B0a.dUI84((MPCChatChannel) it2.next(), str2)));
                    }
                    Unit unit2 = Unit.INSTANCE;
                    jSONObject2.put("channels", jSONArray2);
                    jSONObject.put("data", jSONObject2);
                    PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(this.$event, jSONObject, this.$bridgeContext);
                } else {
                    PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(this.$event, Fi.AAnYcst.NOT_FOUND, "No data found", this.$bridgeContext);
                }
            } catch (Exception e10) {
                PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
                H5Event h5Event = this.$event;
                Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
                String message = e10.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                companion.sMxPLer(h5Event, aAnYcst, message, this.$bridgeContext);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1820MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Fi.RFQ3AA8 $bridgeContext;
        final /* synthetic */ Context $context;
        final /* synthetic */ H5Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$event = h5Event;
            this.$bridgeContext = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$context, this.$event, this.$bridgeContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    UvR31Td uvR31TdGA0EO = ChatDeepLinkHandler.eszJ2B0a.rJCQt16(this.$context).gA0EO();
                    this.label = 1;
                    obj = uvR31TdGA0EO.eszJ2B0a(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                UjGBKKw ujGBKKw = (UjGBKKw) obj;
                ujGBKKw.eszJ2B0a();
                Reflection.getOrCreateKotlinClass(ujGBKKw.getClass()).getSimpleName();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", ujGBKKw instanceof UjGBKKw.RFQ3AA8);
                jSONObject.toString();
                PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(this.$event, jSONObject, this.$bridgeContext);
            } catch (Exception e10) {
                PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
                H5Event h5Event = this.$event;
                Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
                String message = e10.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                companion.sMxPLer(h5Event, aAnYcst, message, this.$bridgeContext);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ void osx7Pl0E(MY3jR mY3jR, Context context, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, QLaNltKD qLaNltKD, kotlinx.coroutines.UjGBKKw ujGBKKw, int i10, Object obj) throws JSONException {
        if ((i10 & 16) != 0) {
            ujGBKKw = Q5YIo.aXYSYCVY();
        }
        mY3jR.ivfTYNl(context, h5Event, rfq3aa8, qLaNltKD, ujGBKKw);
    }

    public final void aXYSYCVY(Context context, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, JSONObject jSONObject, QLaNltKD qLaNltKD, kotlinx.coroutines.UjGBKKw ujGBKKw) throws JSONException {
        Object objM429constructorimpl;
        Long lValueOf;
        Object objM429constructorimpl2;
        String strGA0EO = Bv3FS.gA0EO(jSONObject != null ? jSONObject.optString("source") : null);
        if (strGA0EO == null) {
            PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "mandatory parameter(s) missing in request", rfq3aa8);
            return;
        }
        String strGA0EO2 = Bv3FS.gA0EO(jSONObject != null ? jSONObject.optString("searchQuery") : null);
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("customTypes") : null;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(jSONObject != null ? Integer.valueOf(jSONObject.getInt("limit")) : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        Integer num = (Integer) objM429constructorimpl;
        if (jSONObject != null) {
            try {
                lValueOf = Long.valueOf(jSONObject.getLong("fromTimestamp"));
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
        } else {
            lValueOf = null;
        }
        objM429constructorimpl2 = Result.m429constructorimpl(lValueOf);
        if (Result.m435isFailureimpl(objM429constructorimpl2)) {
            objM429constructorimpl2 = null;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, ujGBKKw, null, new C1820MY3jR(context, h5Event, rfq3aa8, strGA0EO2, (Long) objM429constructorimpl2, jSONObject != null ? Boolean.valueOf(jSONObject.optBoolean("shouldFetchLastMessage", false)) : null, jSONArrayOptJSONArray, num, strGA0EO, null), 2, null);
    }

    public final String dUI84(MPCChatChannel mPCChatChannel, String str) throws JSONException {
        JSONObject jSONObject;
        String str2;
        LastMessage lastMessage = mPCChatChannel.lastMessage;
        if (lastMessage instanceof LastMessage.PaymentMessage) {
            LastMessage.PaymentMessage paymentMessage = (LastMessage.PaymentMessage) lastMessage;
            if (paymentMessage.getIsHidden()) {
                str2 = "";
            } else if (paymentMessage.isSender()) {
                int txnStatus = paymentMessage.getTxnStatus();
                if (txnStatus == 0) {
                    str2 = "₹" + paymentMessage.getAmount() + " Sent";
                } else if (txnStatus != 1) {
                    str2 = "Your payment of ₹" + paymentMessage.getAmount() + " is pending";
                } else {
                    str2 = "Your payment of ₹" + paymentMessage.getAmount() + " failed";
                }
            } else {
                int txnStatus2 = paymentMessage.getTxnStatus();
                if (txnStatus2 == 0) {
                    str2 = "₹" + paymentMessage.getAmount() + " Received";
                } else if (txnStatus2 != 1) {
                    str2 = "₹" + paymentMessage.getAmount() + " is pending";
                } else {
                    str2 = "₹" + paymentMessage.getAmount() + " failed";
                }
            }
            jSONObject = new JSONObject();
            jSONObject.put("type", "PaymentMessage");
            jSONObject.put("timestamp", paymentMessage.getTxnTimestamp());
            jSONObject.put("isSender", paymentMessage.isSender());
            jSONObject.put(SDKConstants.CUI_KEY_PAYMENT_STATUS, paymentMessage.getTxnStatus());
            jSONObject.put("messageType", paymentMessage.getMessageType());
            jSONObject.put("previewText", str2);
        } else if (lastMessage instanceof LastMessage.OtherMessage) {
            jSONObject = new JSONObject();
            jSONObject.put("type", "OtherMessage");
            LastMessage.OtherMessage otherMessage = (LastMessage.OtherMessage) lastMessage;
            jSONObject.put("timestamp", otherMessage.getTimestamp());
            jSONObject.put("isSender", otherMessage.isSender());
            jSONObject.put("messageType", otherMessage.getMessageType());
            jSONObject.put("previewText", otherMessage.getPreviewText());
        } else {
            if (lastMessage != null) {
                throw new NoWhenBranchMatchedException();
            }
            jSONObject = null;
        }
        Pair pairELbhX59K = W7Cnq5.eLbhX59K(mPCChatChannel.channelName);
        String str3 = (String) pairELbhX59K.getFirst();
        String str4 = (String) pairELbhX59K.getSecond();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("channelUrl", mPCChatChannel.channelUrl);
        jSONObject2.put(PayUtility.CREATED_AT, mPCChatChannel.createdAt);
        jSONObject2.put("name", mPCChatChannel.channelName);
        jSONObject2.put("subtitle", mPCChatChannel.subtitle);
        jSONObject2.put("logo", mPCChatChannel.channelImageUrl);
        jSONObject2.put("avatarBGColor", str3);
        jSONObject2.put("avatarTextColor", str4);
        jSONObject2.put("initials", mPCChatChannel.getInitials());
        jSONObject2.put("verifiedName", mPCChatChannel.verifiedName);
        jSONObject2.put("lastMessage", jSONObject);
        if (!Intrinsics.areEqual(mPCChatChannel.customType, "p2p::group")) {
            jSONObject2.put("deeplink", "paytmmp://chat?featuretype=start_chat&groupChannelUrl=" + mPCChatChannel.channelUrl + "&source=" + str);
        }
        String string = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void eLbhX59K(Context context, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, JSONObject jSONObject, QLaNltKD qLaNltKD, kotlinx.coroutines.UjGBKKw ujGBKKw) throws JSONException {
        Object objM429constructorimpl;
        String strGA0EO = Bv3FS.gA0EO(jSONObject != null ? jSONObject.optString("source") : null);
        if (strGA0EO == null) {
            PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "mandatory parameter(s) missing in request", rfq3aa8);
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(jSONObject != null ? Integer.valueOf(jSONObject.getInt("limit")) : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Integer num = (Integer) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, ujGBKKw, null, new AAnYcst(context, strGA0EO, num != null ? num.intValue() : 0, h5Event, rfq3aa8, null), 2, null);
    }

    public final void ivfTYNl(Context context, H5Event event, Fi.RFQ3AA8 bridgeContext, QLaNltKD scope, kotlinx.coroutines.UjGBKKw dispatcher) throws JSONException {
        H5Event h5Event;
        Fi.RFQ3AA8 rfq3aa8;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        BridgeHandlerUtils bridgeHandlerUtils = BridgeHandlerUtils.eszJ2B0a;
        bridgeHandlerUtils.osx7Pl0E(event);
        String strZDWsfFRp = bridgeHandlerUtils.zDWsfFRp(event);
        JSONObject params = event.getParams();
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
        Objects.toString(event.getParams());
        if (bridgeHandlerUtils.dUI84(jSONObjectOptJSONObject)) {
            PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(event, Fi.AAnYcst.INVALID_PARAM, "data must not be empty", bridgeContext);
            return;
        }
        if (strZDWsfFRp == null) {
            h5Event = event;
            rfq3aa8 = bridgeContext;
        } else {
            int iHashCode = strZDWsfFRp.hashCode();
            if (iHashCode == -1640456890) {
                h5Event = event;
                rfq3aa8 = bridgeContext;
                if (strZDWsfFRp.equals("querySuggestedPayees")) {
                    eLbhX59K(context, h5Event, rfq3aa8, jSONObjectOptJSONObject, scope, dispatcher);
                    return;
                }
            } else if (iHashCode != -1505633104) {
                if (iHashCode == -1303997117 && strZDWsfFRp.equals("queryRecent")) {
                    aXYSYCVY(context, event, bridgeContext, jSONObjectOptJSONObject, scope, dispatcher);
                    return;
                }
                h5Event = event;
                rfq3aa8 = bridgeContext;
            } else {
                h5Event = event;
                rfq3aa8 = bridgeContext;
                if (strZDWsfFRp.equals("refreshChatChannel")) {
                    zDWsfFRp(context, h5Event, rfq3aa8, jSONObjectOptJSONObject, scope, dispatcher);
                    return;
                }
            }
        }
        PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(h5Event, Fi.AAnYcst.INVALID_PARAM, "invalid function name", rfq3aa8);
    }

    public final void zDWsfFRp(Context context, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, JSONObject jSONObject, QLaNltKD qLaNltKD, kotlinx.coroutines.UjGBKKw ujGBKKw) throws JSONException {
        if (Bv3FS.gA0EO(jSONObject != null ? jSONObject.optString("source") : null) == null) {
            PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "mandatory parameter(s) missing in request", rfq3aa8);
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, ujGBKKw, null, new RFQ3AA8(context, h5Event, rfq3aa8, null), 2, null);
        }
    }
}
