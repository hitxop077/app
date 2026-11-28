package com.paytm.android.chat.network;

import V2.ChannelData;
import V2.ChatChannelData;
import V2.ChatChannelResponse;
import V2.DaakChangelogPurgeResponse;
import V2.DaakChangelogPurgeResponseData;
import android.content.Context;
import android.net.Uri;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.google.gson.JsonObject;
import com.paytm.android.chat.bean.jsonbean.PinnedChannelRequest;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.channels.H8UuVVi;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatMTResult;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p340l2.UpdateSplitRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements com.paytm.android.chat.network.MY3jR {
    public static final AAnYcst oZ7qYn = new AAnYcst(null);
    public static final int rjljd6i = 8;
    public final UjGBKKw aXYSYCVY;
    public final Lazy dUI84;
    public final p126e3.LNd998w eLbhX59K;
    public final Context eszJ2B0a;
    public final com.paytm.android.chat.data.MY3jR ivfTYNl;
    public final com.paytm.android.chat.usecase.messaging.MY3jR osx7Pl0E;
    public final com.paytm.android.chat.managers.file.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Bv3FS extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.zDWsfFRp(null, null, null, null, null, null, null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;

        public GU39Hcg(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String message;
            if (networkCustomError == null || (message = networkCustomError.getMessage()) == null) {
                message = "Error occurred with code: " + i10;
            }
            Continuation continuation = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new Exception(message))));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            List listEmptyList;
            p672w2.U080F u080fEszJ2B0a;
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type com.paytm.android.chat.network.response.ChatChannelResponse");
            ChannelData data = ((ChatChannelResponse) iJRPaytmDataModel).getData();
            if (data == null) {
                this.njNibPNp.resumeWith(Result.m429constructorimpl(null));
                return;
            }
            List<ChatChannelData> channels = data.getChannels();
            if (channels != null) {
                listEmptyList = new ArrayList();
                Iterator<T> it2 = channels.iterator();
                while (it2.hasNext()) {
                    try {
                        u080fEszJ2B0a = p672w2.U080F.pXVfQS.eszJ2B0a((ChatChannelData) it2.next());
                    } catch (Exception unused) {
                        u080fEszJ2B0a = null;
                    }
                    if (u080fEszJ2B0a != null) {
                        listEmptyList.add(u080fEszJ2B0a);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty()) {
                this.njNibPNp.resumeWith(Result.m429constructorimpl(null));
                return;
            }
            Continuation continuation = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(CollectionsKt.first(listEmptyList)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ Long $fetchFromTimestamp;
        final /* synthetic */ List<String> $forceUpdateUserIds;
        final /* synthetic */ List<String> $optionalUpdateUserIds;
        final /* synthetic */ String $screenName;
        final /* synthetic */ CJRCommonNetworkCall.UserFacing $userFacing;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(CJRCommonNetworkCall.UserFacing userFacing, String str, Long l10, List<String> list, List<String> list2, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$userFacing = userFacing;
            this.$screenName = str;
            this.$fetchFromTimestamp = l10;
            this.$optionalUpdateUserIds = list;
            this.$forceUpdateUserIds = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new HicDZW(this.$userFacing, this.$screenName, this.$fetchFromTimestamp, this.$optionalUpdateUserIds, this.$forceUpdateUserIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super I2.MY3jR> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String strEszJ2B0a = com.paytm.android.chat.network.JQAVH.eszJ2B0a(lOwuPvixBgDWa.vuE);
            JSONObject jSONObject = new JSONObject();
            Long l10 = this.$fetchFromTimestamp;
            List<String> list = this.$optionalUpdateUserIds;
            List<String> list2 = this.$forceUpdateUserIds;
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                jSONArray.put((String) it2.next());
            }
            Unit unit = Unit.INSTANCE;
            jSONObject.put("userIds", jSONArray);
            jSONObject.put("fetchFromTimestamp", l10);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<T> it3 = list2.iterator();
            while (it3.hasNext()) {
                jSONArray2.put((String) it3.next());
            }
            Unit unit2 = Unit.INSTANCE;
            jSONObject.put("forceUpdateUserIds", jSONArray2);
            XbU7b xbU7b = XbU7b.this;
            Context context = xbU7b.eszJ2B0a;
            Intrinsics.checkNotNull(strEszJ2B0a);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            I2.MY3jR mY3jR = new I2.MY3jR(null, 1, null);
            CJRCommonNetworkCall.UserFacing userFacing = this.$userFacing;
            String str = this.$screenName;
            this.label = 1;
            Object objFIz14cTt = XbU7b.fIz14cTt(xbU7b, context, strEszJ2B0a, string, mY3jR, null, userFacing, str, this, 16, null);
            if (objFIz14cTt == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objFIz14cTt;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ String $identifier;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $type;
        final /* synthetic */ CJRCommonNetworkCall.UserFacing $userFacing;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(CJRCommonNetworkCall.UserFacing userFacing, String str, String str2, String str3, String str4, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$userFacing = userFacing;
            this.$screenName = str;
            this.$type = str2;
            this.$identifier = str3;
            this.$userId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new JQAVH(this.$userFacing, this.$screenName, this.$type, this.$identifier, this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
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
            String strEszJ2B0a = com.paytm.android.chat.network.JQAVH.eszJ2B0a("/api/v1/user/getUserInfo");
            JSONObject jSONObject = new JSONObject();
            String str = this.$type;
            String str2 = this.$identifier;
            String str3 = this.$userId;
            jSONObject.put("type", str);
            jSONObject.put("identifier", str2);
            jSONObject.put("sendBirdId", str3);
            XbU7b xbU7b = XbU7b.this;
            Context context = xbU7b.eszJ2B0a;
            Intrinsics.checkNotNull(strEszJ2B0a);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            I2.MY3jR mY3jR = new I2.MY3jR(null, 1, null);
            CJRCommonNetworkCall.UserFacing userFacing = this.$userFacing;
            String str4 = this.$screenName;
            this.label = 1;
            Object objFIz14cTt = XbU7b.fIz14cTt(xbU7b, context, strEszJ2B0a, string, mY3jR, null, userFacing, str4, this, 16, null);
            return objFIz14cTt == coroutine_suspended ? coroutine_suspended : objFIz14cTt;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super I2.MY3jR> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.rJCQt16(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Lx1jI extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.osx7Pl0E(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final Throwable gmzPK;
        public final String njNibPNp;
        public final Continuation vo5p9AUA;

        public MY3jR(String requestType, Continuation continuation, Throwable throwable) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.njNibPNp = requestType;
            this.vo5p9AUA = continuation;
            this.gmzPK = throwable;
        }

        public static final V2.Bv3FS aXYSYCVY(U2.AAnYcst aAnYcst, IJRPaytmDataModel iJRPaytmDataModel) {
            return (V2.Bv3FS) AppUtilKt.sMxPLer().fromJson(aAnYcst.getStringResponse(), (Class) iJRPaytmDataModel.getClass());
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, final IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String mResultMessage;
            U2.MY3jR mY3jR = new U2.MY3jR(i10, iJRPaytmDataModel, networkCustomError, null, null, 24, null);
            StackTraceElement[] stackTrace = mY3jR.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            StackTraceElement[] stackTrace2 = this.gmzPK.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace2, "getStackTrace(...)");
            mY3jR.setStackTrace((StackTraceElement[]) ArraysKt.plus((Object[]) stackTrace, (Object[]) stackTrace2));
            if (i10 == 401 || i10 == 403 || i10 == 410) {
                Continuation continuation = this.vo5p9AUA;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(mY3jR)));
                return;
            }
            if (!(iJRPaytmDataModel instanceof V2.Bv3FS)) {
                Continuation continuation2 = this.vo5p9AUA;
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(mY3jR)));
                return;
            }
            final U2.AAnYcst aAnYcstEszJ2B0a = U2.AAnYcst.Companion.eszJ2B0a(mY3jR);
            V2.Bv3FS bv3FS = (V2.Bv3FS) iJRPaytmDataModel;
            bv3FS.setSuccess(aAnYcstEszJ2B0a.getMSuccess());
            bv3FS.setResultCode(aAnYcstEszJ2B0a.getResultCode());
            bv3FS.setResultMessage(aAnYcstEszJ2B0a.getMResultMessage());
            V2.Bv3FS bv3FS2 = null;
            if (iJRPaytmDataModel == null) {
                bv3FS = null;
            }
            if (bv3FS == null || (mResultMessage = bv3FS.getMResultMessage()) == null || StringsKt.isBlank(mResultMessage)) {
                Object objWZvYQ = AppUtilKt.wZvYQ(null, new Function0() { // from class: com.paytm.android.chat.network.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return XbU7b.MY3jR.aXYSYCVY(aAnYcstEszJ2B0a, iJRPaytmDataModel);
                    }
                }, 1, null);
                if (objWZvYQ instanceof V2.Bv3FS) {
                    bv3FS2 = (V2.Bv3FS) objWZvYQ;
                }
            } else {
                bv3FS2 = bv3FS;
            }
            if (bv3FS2 != null) {
                this.vo5p9AUA.resumeWith(Result.m429constructorimpl(bv3FS2));
                return;
            }
            Continuation continuation3 = this.vo5p9AUA;
            Result.Companion companion3 = Result.INSTANCE;
            continuation3.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(mY3jR)));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if ((iJRPaytmDataModel instanceof V2.Bv3FS ? (V2.Bv3FS) iJRPaytmDataModel : null) != null) {
                this.vo5p9AUA.resumeWith(Result.m429constructorimpl(iJRPaytmDataModel));
                return;
            }
            Continuation continuation = this.vo5p9AUA;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new Exception("Response is null", this.gmzPK))));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ List njNibPNp;
        public final /* synthetic */ XbU7b vo5p9AUA;
        public final /* synthetic */ List xINpNt2d;
        public final /* synthetic */ int zYD7SXW6;

        public N1vNRFSd(List list, XbU7b xbU7b, String str, int i10, List list2, Continuation continuation) {
            this.njNibPNp = list;
            this.vo5p9AUA = xbU7b;
            this.gmzPK = str;
            this.zYD7SXW6 = i10;
            this.xINpNt2d = list2;
            this.fdmP9GD = continuation;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            Continuation continuation = this.fdmP9GD;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(this.vo5p9AUA.fk0tr(i10, iJRPaytmDataModel, networkCustomError))));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            Collection collectionEmptyList;
            p672w2.U080F u080fEszJ2B0a;
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type com.paytm.android.chat.network.response.ChatChannelResponse");
            ChannelData data = ((ChatChannelResponse) iJRPaytmDataModel).getData();
            if (data == null) {
                Continuation continuation = this.fdmP9GD;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(new Triple(CollectionsKt.toList(this.njNibPNp), CollectionsKt.toList(this.xINpNt2d), "")));
                return;
            }
            List<ChatChannelData> channels = data.getChannels();
            if (channels != null) {
                collectionEmptyList = new ArrayList();
                Iterator<T> it2 = channels.iterator();
                while (it2.hasNext()) {
                    try {
                        u080fEszJ2B0a = p672w2.U080F.pXVfQS.eszJ2B0a((ChatChannelData) it2.next());
                    } catch (Exception unused) {
                        u080fEszJ2B0a = null;
                    }
                    if (u080fEszJ2B0a != null) {
                        collectionEmptyList.add(u080fEszJ2B0a);
                    }
                }
            } else {
                collectionEmptyList = CollectionsKt.emptyList();
            }
            this.njNibPNp.addAll(collectionEmptyList);
            if (Intrinsics.areEqual(data.getHasMore(), Boolean.TRUE) && data.getNextPageToken() != null) {
                this.vo5p9AUA.z3luKc(this.vo5p9AUA.gA0EO(this.gmzPK, this.zYD7SXW6, null, data.getNextPageToken()), this.njNibPNp, this.xINpNt2d, this.fdmP9GD, this.gmzPK, this.zYD7SXW6);
                return;
            }
            String nextPageToken = data.getNextPageToken();
            String str = nextPageToken != null ? nextPageToken : "";
            Continuation continuation2 = this.fdmP9GD;
            Result.Companion companion2 = Result.INSTANCE;
            continuation2.resumeWith(Result.m429constructorimpl(new Triple(CollectionsKt.toList(this.njNibPNp), CollectionsKt.toList(this.xINpNt2d), str)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.oZ7qYn(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class SFMiYa extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.yxejkub(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class U080F extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Continuation<V2.Bv3FS>, Unit> $block;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public U080F(Function1<? super Continuation<V2.Bv3FS>, Unit> function1, Continuation<? super U080F> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new U080F(this.$block, continuation);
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
            Function1<Continuation<V2.Bv3FS>, Unit> function1 = this.$block;
            this.L$0 = function1;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            function1.invoke(safeContinuation);
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<V2.Bv3FS> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class VI3TfJlk extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.aXYSYCVY(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class VVpVRy extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.jAM6dcNA(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = XbU7b.this.new W7Cnq5(continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                int iF4bPf = XbU7b.this.ivfTYNl.f4bPf();
                XbU7b.this.ceTXybVl(XbU7b.this.ivfTYNl.qCP0O(), null, iF4bPf, jmXmcSi);
                Function0 function0 = new Function0() { // from class: com.paytm.android.chat.network.W7Cnq5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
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
            return ((W7Cnq5) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.network.XbU7b$XbU7b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C1002XbU7b implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ XbU7b vo5p9AUA;
        public final /* synthetic */ int zYD7SXW6;

        public C1002XbU7b(JmXmcSi jmXmcSi, XbU7b xbU7b, String str, int i10) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = xbU7b;
            this.gmzPK = str;
            this.zYD7SXW6 = i10;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String message;
            if (networkCustomError == null || (message = networkCustomError.getMessage()) == null) {
                message = "Error occurred with code: " + i10;
            }
            this.njNibPNp.c1pvtY(new Exception(message));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            List listEmptyList;
            p672w2.U080F u080fEszJ2B0a;
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type com.paytm.android.chat.network.response.ChatChannelResponse");
            ChatChannelResponse chatChannelResponse = (ChatChannelResponse) iJRPaytmDataModel;
            if (Intrinsics.areEqual(chatChannelResponse.getStatus(), AddMoneyConstants.THIRD_PARTY_ERROR)) {
                H8UuVVi.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
            }
            ChannelData data = chatChannelResponse.getData();
            if (data != null) {
                data.getHasMore();
            }
            if (data == null) {
                H8UuVVi.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
                return;
            }
            List<ChatChannelData> channels = data.getChannels();
            if (channels != null) {
                listEmptyList = new ArrayList();
                Iterator<T> it2 = channels.iterator();
                while (it2.hasNext()) {
                    try {
                        u080fEszJ2B0a = p672w2.U080F.pXVfQS.eszJ2B0a((ChatChannelData) it2.next());
                    } catch (Exception unused) {
                        u080fEszJ2B0a = null;
                    }
                    if (u080fEszJ2B0a != null) {
                        listEmptyList.add(u080fEszJ2B0a);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            boolean zAreEqual = Intrinsics.areEqual(data.getHasMore(), Boolean.TRUE);
            this.njNibPNp.eLbhX59K(new p217h2.UjGBKKw(listEmptyList, !zAreEqual));
            if (!zAreEqual || data.getNextPageToken() == null) {
                H8UuVVi.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
            } else {
                this.vo5p9AUA.ceTXybVl(this.gmzPK, data.getNextPageToken(), this.zYD7SXW6, this.njNibPNp);
            }
        }
    }

    public XbU7b(Context context, UjGBKKw defaultDispatcher, p126e3.LNd998w utility, com.paytm.android.chat.managers.file.MY3jR fileCacheManager, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(fileCacheManager, "fileCacheManager");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        this.eszJ2B0a = context;
        this.aXYSYCVY = defaultDispatcher;
        this.eLbhX59K = utility;
        this.zDWsfFRp = fileCacheManager;
        this.ivfTYNl = configStore;
        this.osx7Pl0E = daakRolloutUseCase;
        this.dUI84 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.network.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(XbU7b.f4bPf(this.njNibPNp));
            }
        });
    }

    public static final boolean f4bPf(XbU7b xbU7b) {
        return xbU7b.osx7Pl0E.eLbhX59K();
    }

    public static /* synthetic */ Object fIz14cTt(XbU7b xbU7b, Context context, String str, String str2, V2.Bv3FS bv3FS, Map map, CJRCommonNetworkCall.UserFacing userFacing, String str3, Continuation continuation, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            map = null;
        }
        return xbU7b.aNB31q(context, str, str2, bv3FS, map, userFacing, str3, continuation);
    }

    public static final Unit hOK23P5(Context context, String str, String str2, V2.Bv3FS bv3FS, Throwable th2, Map map, String str3, CJRCommonNetworkCall.UserFacing userFacing, Continuation continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        com.paytm.android.chat.network.HicDZW.eLbhX59K.osx7Pl0E(context, str, str2, bv3FS, new MY3jR("put", continuation, th2), map, str3, userFacing, CJRCommonNetworkCall.MethodType.PUT);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object rrOpSI(XbU7b xbU7b, Context context, String str, String str2, V2.Bv3FS bv3FS, Map map, CJRCommonNetworkCall.UserFacing userFacing, String str3, Continuation continuation, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            map = null;
        }
        return xbU7b.m7KrVcu(context, str, str2, bv3FS, map, userFacing, str3, continuation);
    }

    public static final Unit sVizei(Context context, String str, String str2, V2.Bv3FS bv3FS, Throwable th2, Map map, String str3, CJRCommonNetworkCall.UserFacing userFacing, Continuation continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        com.paytm.android.chat.network.HicDZW.eLbhX59K.osx7Pl0E(context, str, str2, bv3FS, new MY3jR("post", continuation, th2), map, str3, userFacing, CJRCommonNetworkCall.MethodType.POST);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ V2.AAnYcst ydGaB1bU(XbU7b xbU7b, U2.AAnYcst aAnYcst, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return xbU7b.sgXstV(aAnYcst, z10);
    }

    public final Object aNB31q(final Context context, final String str, final String str2, final V2.Bv3FS bv3FS, final Map map, final CJRCommonNetworkCall.UserFacing userFacing, final String str3, Continuation continuation) {
        final Throwable th2 = new Throwable();
        return yiLiUsMh(new Function1() { // from class: com.paytm.android.chat.network.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.sVizei(context, str, str2, bv3FS, th2, map, str3, userFacing, (Continuation) obj);
            }
        }, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // com.paytm.android.chat.network.MY3jR
    public Object aXYSYCVY(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) throws JSONException {
        VI3TfJlk vI3TfJlk;
        String string;
        if (continuation instanceof VI3TfJlk) {
            vI3TfJlk = (VI3TfJlk) continuation;
            int i10 = vI3TfJlk.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vI3TfJlk.label = i10 - Integer.MIN_VALUE;
            } else {
                vI3TfJlk = new VI3TfJlk(continuation);
            }
        } else {
            vI3TfJlk = new VI3TfJlk(continuation);
        }
        VI3TfJlk vI3TfJlk2 = vI3TfJlk;
        Object objFIz14cTt = vI3TfJlk2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vI3TfJlk2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objFIz14cTt);
            if (d3penA()) {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.put("vendor", "daak");
                string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                string = str;
            }
            U2.AAnYcst aAnYcst = new U2.AAnYcst();
            vI3TfJlk2.label = 1;
            objFIz14cTt = fIz14cTt(this, this.eszJ2B0a, this.ivfTYNl.ceTXybVl(), string, aAnYcst, null, userFacing, str2, vI3TfJlk2, 16, null);
            if (objFIz14cTt == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFIz14cTt);
        }
        return sgXstV((U2.AAnYcst) objFIz14cTt, d3penA());
    }

    public final void ceTXybVl(String str, String str2, int i10, JmXmcSi jmXmcSi) {
        String string = str2 != null ? Uri.parse(str).buildUpon().clearQuery().appendQueryParameter("limit", String.valueOf(i10)).appendQueryParameter("pageToken", str2).build().toString() : Uri.parse(str).buildUpon().clearQuery().appendQueryParameter("limit", String.valueOf(i10)).build().toString();
        Intrinsics.checkNotNull(string);
        com.paytm.android.chat.network.HicDZW.MY3jR.eLbhX59K(com.paytm.android.chat.network.HicDZW.eLbhX59K, this.eszJ2B0a, string, new ChatChannelResponse(null, null, 3, null), new C1002XbU7b(jmXmcSi, this, str, i10), null, "getChannelsFromRemote", CJRCommonNetworkCall.UserFacing.SILENT, 16, null);
    }

    public final boolean d3penA() {
        return ((Boolean) this.dUI84.getValue()).booleanValue();
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object dUI84(PinnedChannelRequest pinnedChannelRequest, String str, Continuation continuation) {
        String strEszJ2B0a = com.paytm.android.chat.network.JQAVH.eszJ2B0a("/api/v1/user/chats/pinAll");
        String json = AppUtilKt.sMxPLer().toJson(pinnedChannelRequest);
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strEszJ2B0a);
        Intrinsics.checkNotNull(json);
        return fIz14cTt(this, context, strEszJ2B0a, json, new V2.Bv3FS(), null, CJRCommonNetworkCall.UserFacing.USER_FACING, str, continuation, 16, null);
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object eLbhX59K(CJRCommonNetworkCall.UserFacing userFacing, String str, boolean z10, Continuation continuation) {
        return fIz14cTt(this, this.eszJ2B0a, com.paytm.android.chat.network.JQAVH.eszJ2B0a("/api/user/register") + "?showPinnedChats=" + z10, "{}", new V2.VVpVRy(), null, userFacing, str, continuation, 16, null);
    }

    public final Object egsKh(String str, int i10, Long l10, String str2, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        z3luKc(gA0EO(str, i10, l10, str2), new ArrayList(), new ArrayList(), safeContinuation, str, i10);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object eszJ2B0a(String str, Continuation continuation) {
        return egsKh(this.ivfTYNl.rJCQt16(), this.ivfTYNl.f4bPf(), null, str, continuation);
    }

    public final U2.MY3jR fk0tr(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        DaakChangelogPurgeResponseData data;
        if (i10 != 410) {
            return new U2.MY3jR(i10, iJRPaytmDataModel, networkCustomError, null, null, 24, null);
        }
        DaakChangelogPurgeResponse daakChangelogPurgeResponseEszJ2B0a = DaakChangelogPurgeResponse.INSTANCE.eszJ2B0a(networkCustomError, AppUtilKt.sMxPLer());
        Long lastSyncTimestamp = null;
        String statusCode = daakChangelogPurgeResponseEszJ2B0a != null ? daakChangelogPurgeResponseEszJ2B0a.getStatusCode() : null;
        if (daakChangelogPurgeResponseEszJ2B0a != null && (data = daakChangelogPurgeResponseEszJ2B0a.getData()) != null) {
            lastSyncTimestamp = data.getLastSyncTimestamp();
        }
        return new U2.MY3jR(i10, iJRPaytmDataModel, networkCustomError, statusCode, lastSyncTimestamp);
    }

    public final String gA0EO(String str, int i10, Long l10, String str2) {
        if (str2 != null) {
            String string = Uri.parse(str).buildUpon().clearQuery().appendQueryParameter("limit", String.valueOf(i10)).appendQueryParameter("pageToken", str2).build().toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (l10 != null) {
            String string2 = Uri.parse(str).buildUpon().clearQuery().appendQueryParameter("limit", String.valueOf(i10)).appendQueryParameter("sinceTimeStamp", l10.toString()).build().toString();
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        String string3 = Uri.parse(str).buildUpon().clearQuery().appendQueryParameter("limit", String.valueOf(i10)).build().toString();
        Intrinsics.checkNotNull(string3);
        return string3;
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object ivfTYNl(String str, Continuation continuation) {
        String strRCZ0V = this.ivfTYNl.rCZ0V();
        String json = AppUtilKt.sMxPLer().toJson(CollectionsKt.listOf(str));
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        com.paytm.android.chat.network.HicDZW.MY3jR mY3jR = com.paytm.android.chat.network.HicDZW.eLbhX59K;
        Context context = this.eszJ2B0a;
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        Intrinsics.checkNotNull(json);
        mY3jR.osx7Pl0E(context, strRCZ0V, json, new ChatChannelResponse(null, null, 3, null), new GU39Hcg(safeContinuation), (32 & 32) != 0 ? null : null, "getMPCChannelByUrlFromDaak", CJRCommonNetworkCall.UserFacing.SILENT, methodType);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // com.paytm.android.chat.network.MY3jR
    public Object jAM6dcNA(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, String str3, String str4, Continuation continuation) {
        VVpVRy vVpVRy;
        if (continuation instanceof VVpVRy) {
            vVpVRy = (VVpVRy) continuation;
            int i10 = vVpVRy.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVpVRy.label = i10 - Integer.MIN_VALUE;
            } else {
                vVpVRy = new VVpVRy(continuation);
            }
        } else {
            vVpVRy = new VVpVRy(continuation);
        }
        VVpVRy vVpVRy2 = vVpVRy;
        Object objFIz14cTt = vVpVRy2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vVpVRy2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objFIz14cTt);
            Context context = this.eszJ2B0a;
            String strCeTXybVl = this.ivfTYNl.ceTXybVl();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("type", "SENDBIRD");
            jsonObject.addProperty("identifier", str);
            if (str3 != null) {
                jsonObject.addProperty("paymentSource", str3);
            }
            if (str4 != null) {
                jsonObject.addProperty("sourceMethod", str4);
            }
            if (d3penA()) {
                jsonObject.addProperty("vendor", "daak");
            }
            Unit unit = Unit.INSTANCE;
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            U2.AAnYcst aAnYcst = new U2.AAnYcst();
            vVpVRy2.label = 1;
            objFIz14cTt = fIz14cTt(this, context, strCeTXybVl, string, aAnYcst, null, userFacing, str2, vVpVRy2, 16, null);
            if (objFIz14cTt == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFIz14cTt);
        }
        return sgXstV((U2.AAnYcst) objFIz14cTt, d3penA());
    }

    public final Object m7KrVcu(final Context context, final String str, final String str2, final V2.Bv3FS bv3FS, final Map map, final CJRCommonNetworkCall.UserFacing userFacing, final String str3, Continuation continuation) {
        final Throwable th2 = new Throwable();
        return yiLiUsMh(new Function1() { // from class: com.paytm.android.chat.network.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.hOK23P5(context, str, str2, bv3FS, th2, map, str3, userFacing, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object mTWLV(List list, Long l10, List list2, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.aXYSYCVY, new HicDZW(userFacing, str, l10, list, list2, null), continuation);
    }

    public final ChatMTResult myMyVU(U2.AAnYcst aAnYcst) {
        String stringResponse = aAnYcst.getStringResponse();
        int responseCode = aAnYcst.getResponseCode();
        if (Intrinsics.areEqual(aAnYcst.getMSuccess(), Boolean.FALSE) && (stringResponse == null || StringsKt.isBlank(stringResponse))) {
            return new ChatMTResult.Error(aAnYcst.getMResultMessage(), responseCode);
        }
        if (stringResponse == null || StringsKt.isBlank(stringResponse)) {
            return new ChatMTResult.Error("Failed to parse body", responseCode);
        }
        try {
            V2.MY3jR mY3jR = (V2.MY3jR) AppUtilKt.sMxPLer().fromJson(stringResponse, V2.MY3jR.class);
            return Intrinsics.areEqual(mY3jR.getMSuccess(), Boolean.TRUE) ? new ChatMTResult.Success(mY3jR.getData()) : new ChatMTResult.Error(mY3jR.getMResultMessage(), responseCode);
        } catch (Exception e10) {
            return new ChatMTResult.Error(e10.getMessage(), responseCode);
        }
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object nyeBEo(String str, p309k2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        String str3 = com.paytm.android.chat.network.JQAVH.eszJ2B0a("/v1/api/user/groups") + "/" + str;
        String json = AppUtilKt.sMxPLer().toJson(aAnYcst);
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(json);
        return rrOpSI(this, context, str3, json, new V2.Bv3FS(), null, userFacing, str2, continuation, 16, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // com.paytm.android.chat.network.MY3jR
    public Object oZ7qYn(String str, p309k2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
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
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        Object objRrOpSI = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa9.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRrOpSI);
            String str3 = com.paytm.android.chat.network.JQAVH.eszJ2B0a("/v1/api/user/groups") + "/" + str;
            String json = AppUtilKt.sMxPLer().toJson(aAnYcst);
            Context context = this.eszJ2B0a;
            Intrinsics.checkNotNull(json);
            U2.AAnYcst aAnYcst2 = new U2.AAnYcst();
            rfq3aa9.label = 1;
            objRrOpSI = rrOpSI(this, context, str3, json, aAnYcst2, null, userFacing, str2, rfq3aa9, 16, null);
            if (objRrOpSI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRrOpSI);
        }
        return ydGaB1bU(this, (U2.AAnYcst) objRrOpSI, false, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.paytm.android.chat.network.MY3jR
    public Object osx7Pl0E(ChatBankBeneficiary chatBankBeneficiary, String str, Continuation continuation) {
        Lx1jI lx1jI;
        Exception exc;
        String json;
        if (continuation instanceof Lx1jI) {
            lx1jI = (Lx1jI) continuation;
            int i10 = lx1jI.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lx1jI.label = i10 - Integer.MIN_VALUE;
            } else {
                lx1jI = new Lx1jI(continuation);
            }
        } else {
            lx1jI = new Lx1jI(continuation);
        }
        Lx1jI lx1jI2 = lx1jI;
        Object objFIz14cTt = lx1jI2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lx1jI2.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objFIz14cTt);
                try {
                    String strYxejkub = this.ivfTYNl.yxejkub();
                    if (d3penA()) {
                        JSONObject jSONObject = new JSONObject(AppUtilKt.sMxPLer().toJson(chatBankBeneficiary));
                        jSONObject.put("vendor", "daak");
                        json = jSONObject.toString();
                    } else {
                        json = AppUtilKt.sMxPLer().toJson(chatBankBeneficiary);
                    }
                    String str2 = json;
                    Context context = this.eszJ2B0a;
                    Intrinsics.checkNotNull(str2);
                    U2.AAnYcst aAnYcst = new U2.AAnYcst();
                    CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.SILENT;
                    lx1jI2.label = 1;
                    try {
                        objFIz14cTt = fIz14cTt(this, context, strYxejkub, str2, aAnYcst, null, userFacing, str, lx1jI2, 16, null);
                        if (objFIz14cTt == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        exc = e;
                        return new ChatMTResult.Error(exc.getMessage(), -1);
                    }
                } catch (Exception e11) {
                    e = e11;
                    exc = e;
                    return new ChatMTResult.Error(exc.getMessage(), -1);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objFIz14cTt);
            }
            return myMyVU((U2.AAnYcst) objFIz14cTt);
        } catch (Exception e12) {
            exc = e12;
        }
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public kotlinx.coroutines.flow.HicDZW oyaOvpOs() {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new W7Cnq5(null));
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object q1ORKN(com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        String strEszJ2B0a = com.paytm.android.chat.network.JQAVH.eszJ2B0a("/api/user/block/delete");
        String json = AppUtilKt.sMxPLer().toJson(mY3jR);
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strEszJ2B0a);
        Intrinsics.checkNotNull(json);
        return fIz14cTt(this, context, strEszJ2B0a, json, new U2.AAnYcst(), null, userFacing, str, continuation, 16, null);
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object qLLw0g(p309k2.RFQ3AA8 rfq3aa8, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        String strEszJ2B0a = com.paytm.android.chat.network.JQAVH.eszJ2B0a("/v1/api/user/groups/validate");
        String json = AppUtilKt.sMxPLer().toJson(rfq3aa8);
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strEszJ2B0a);
        Intrinsics.checkNotNull(json);
        return fIz14cTt(this, context, strEszJ2B0a, json, new W2.MY3jR(null, 1, null), null, userFacing, str, continuation, 16, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // com.paytm.android.chat.network.MY3jR
    public Object rJCQt16(p309k2.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        LNd998w lNd998w;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        LNd998w lNd998w2 = lNd998w;
        Object objFIz14cTt = lNd998w2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objFIz14cTt);
            String strEszJ2B0a = com.paytm.android.chat.network.JQAVH.eszJ2B0a("/v1/api/user/groups");
            String json = AppUtilKt.sMxPLer().toJson(mY3jR);
            Context context = this.eszJ2B0a;
            Intrinsics.checkNotNull(strEszJ2B0a);
            Intrinsics.checkNotNull(json);
            U2.AAnYcst aAnYcst = new U2.AAnYcst();
            lNd998w2.label = 1;
            objFIz14cTt = fIz14cTt(this, context, strEszJ2B0a, json, aAnYcst, null, userFacing, str, lNd998w2, 16, null);
            if (objFIz14cTt == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFIz14cTt);
        }
        return ydGaB1bU(this, (U2.AAnYcst) objFIz14cTt, false, 2, null);
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object rjljd6i(p340l2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        String strEszJ2B0a = com.paytm.android.chat.network.JQAVH.eszJ2B0a("/api/v1/split");
        String json = AppUtilKt.sMxPLer().toJson(aAnYcst);
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strEszJ2B0a);
        Intrinsics.checkNotNull(json);
        return fIz14cTt(this, context, strEszJ2B0a, json, new X2.LNd998w(), null, userFacing, str, continuation, 16, null);
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object rtsRj(Long l10, Continuation continuation) {
        return egsKh(this.ivfTYNl.rJCQt16(), this.ivfTYNl.f4bPf(), l10, null, continuation);
    }

    public final V2.AAnYcst sgXstV(U2.AAnYcst aAnYcst, boolean z10) throws Exception {
        String stringResponse = aAnYcst.getStringResponse();
        int responseCode = aAnYcst.getResponseCode();
        if (Intrinsics.areEqual(aAnYcst.getMSuccess(), Boolean.FALSE) && (stringResponse == null || StringsKt.isBlank(stringResponse))) {
            return new V2.AAnYcst.RFQ3AA8(aAnYcst.getMResultMessage());
        }
        if (stringResponse == null || StringsKt.isBlank(stringResponse)) {
            throw new Exception("Failed to parse body");
        }
        return V2.AAnYcst.eszJ2B0a.aXYSYCVY(stringResponse, responseCode, d3penA());
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object uTIfLNK0(com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        String strEszJ2B0a = com.paytm.android.chat.network.JQAVH.eszJ2B0a("/api/user/block/add");
        String json = AppUtilKt.sMxPLer().toJson(mY3jR);
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strEszJ2B0a);
        Intrinsics.checkNotNull(json);
        return fIz14cTt(this, context, strEszJ2B0a, json, new U2.AAnYcst(), null, userFacing, str, continuation, 16, null);
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object uYRSwDm(String str, String str2, String str3, CJRCommonNetworkCall.UserFacing userFacing, String str4, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.aXYSYCVY, new JQAVH(userFacing, str4, str2, str3, str, null), continuation);
    }

    public final Object yiLiUsMh(Function1 function1, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(continuation.get$context(), new U080F(function1, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0081, code lost:
    
        if (r15 == r0) goto L23;
     */
    @Override // com.paytm.android.chat.network.MY3jR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object yxejkub(java.lang.String r11, com.paytm.network.CJRCommonNetworkCall.UserFacing r12, java.lang.String r13, java.util.HashMap r14, kotlin.coroutines.Continuation r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof com.paytm.android.chat.network.XbU7b.SFMiYa
            if (r0 == 0) goto L14
            r0 = r15
            com.paytm.android.chat.network.XbU7b$SFMiYa r0 = (com.paytm.android.chat.network.XbU7b.SFMiYa) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            com.paytm.android.chat.network.XbU7b$SFMiYa r0 = new com.paytm.android.chat.network.XbU7b$SFMiYa
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r9.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L4c
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            kotlin.ResultKt.throwOnFailure(r15)
            goto L84
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            java.lang.Object r11 = r9.L$2
            r14 = r11
            java.util.HashMap r14 = (java.util.HashMap) r14
            java.lang.Object r11 = r9.L$1
            r13 = r11
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r11 = r9.L$0
            r12 = r11
            com.paytm.network.CJRCommonNetworkCall$UserFacing r12 = (com.paytm.network.CJRCommonNetworkCall.UserFacing) r12
            kotlin.ResultKt.throwOnFailure(r15)
        L48:
            r7 = r12
            r8 = r13
            r6 = r14
            goto L66
        L4c:
            kotlin.ResultKt.throwOnFailure(r15)
            e3.LNd998w r15 = r10.eLbhX59K
            java.lang.String r11 = r15.qLLw0g(r11)
            e3.LNd998w r15 = r10.eLbhX59K
            r9.L$0 = r12
            r9.L$1 = r13
            r9.L$2 = r14
            r9.label = r3
            java.lang.Object r15 = r15.ivfTYNl(r11, r9)
            if (r15 != r0) goto L48
            goto L83
        L66:
            r3 = r15
            java.lang.String r3 = (java.lang.String) r3
            r11 = r2
            android.content.Context r2 = r10.eszJ2B0a
            U2.AAnYcst r5 = new U2.AAnYcst
            r5.<init>()
            r12 = 0
            r9.L$0 = r12
            r9.L$1 = r12
            r9.L$2 = r12
            r9.label = r11
            java.lang.String r4 = ""
            r1 = r10
            java.lang.Object r15 = r1.aNB31q(r2, r3, r4, r5, r6, r7, r8, r9)
            if (r15 != r0) goto L84
        L83:
            return r0
        L84:
            U2.AAnYcst r15 = (U2.AAnYcst) r15
            com.google.gson.Gson r11 = com.paytm.android.chat.utils.AppUtilKt.sMxPLer()
            java.lang.String r12 = r15.getStringResponse()
            java.lang.Class<net.one97.storefront.view.viewmodel.HomeResponse> r13 = net.one97.storefront.view.viewmodel.HomeResponse.class
            java.lang.Object r11 = r11.fromJson(r12, r13)
            java.lang.String r12 = "fromJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.network.XbU7b.yxejkub(java.lang.String, com.paytm.network.CJRCommonNetworkCall$UserFacing, java.lang.String, java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void z3luKc(String str, List list, List list2, Continuation continuation, String str2, int i10) {
        com.paytm.android.chat.network.HicDZW.MY3jR.eLbhX59K(com.paytm.android.chat.network.HicDZW.eLbhX59K, this.eszJ2B0a, str, new ChatChannelResponse(null, null, 3, null), new N1vNRFSd(list, this, str2, i10, list2, continuation), null, "getChangeLogFromDaak", CJRCommonNetworkCall.UserFacing.SILENT, 16, null);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x011d  */
    /* JADX WARN: Code duplicated, block: B:44:0x012d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.String] */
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
    @Override // com.paytm.android.chat.network.MY3jR
    public Object zDWsfFRp(ChatPayeeUser chatPayeeUser, TxNotifyData txNotifyData, CJRCommonNetworkCall.UserFacing userFacing, String str, String str2, String str3, String str4, boolean z10, Continuation continuation) throws Exception {
        Bv3FS bv3FS;
        Ref.ObjectRef objectRef;
        CJRCommonNetworkCall.UserFacing userFacing2;
        String str5;
        TxNotifyData txNotifyData2;
        String str6;
        CJRCommonNetworkCall.UserFacing userFacing3;
        TxNotifyData txNotifyData3;
        Ref.ObjectRef objectRef2;
        TxNotifyData txNotifyData4;
        Ref.ObjectRef objectRef3;
        V2.AAnYcst aAnYcstSgXstV;
        T t10;
        if (continuation instanceof Bv3FS) {
            bv3FS = (Bv3FS) continuation;
            int i10 = bv3FS.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bv3FS.label = i10 - Integer.MIN_VALUE;
            } else {
                bv3FS = new Bv3FS(continuation);
            }
        } else {
            bv3FS = new Bv3FS(continuation);
        }
        Bv3FS bv3FS2 = bv3FS;
        Object objFIz14cTt = bv3FS2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = bv3FS2.label;
        if (i11 != 0) {
            if (i11 == 1) {
                objectRef = (Ref.ObjectRef) bv3FS2.L$4;
                str6 = (String) bv3FS2.L$3;
                String str7 = (String) bv3FS2.L$2;
                userFacing3 = (CJRCommonNetworkCall.UserFacing) bv3FS2.L$1;
                txNotifyData3 = (TxNotifyData) bv3FS2.L$0;
                ResultKt.throwOnFailure(objFIz14cTt);
                ((Result) objFIz14cTt).getValue();
                str5 = str7;
            } else {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    V2.AAnYcst aAnYcst = (V2.AAnYcst) bv3FS2.L$0;
                    ResultKt.throwOnFailure(objFIz14cTt);
                    ((Result) objFIz14cTt).getValue();
                    return aAnYcst;
                }
                objectRef3 = (Ref.ObjectRef) bv3FS2.L$1;
                txNotifyData4 = (TxNotifyData) bv3FS2.L$0;
                ResultKt.throwOnFailure(objFIz14cTt);
            }
            aAnYcstSgXstV = sgXstV((U2.AAnYcst) objFIz14cTt, d3penA());
            if ((aAnYcstSgXstV instanceof V2.AAnYcst.C0207AAnYcst) && txNotifyData4 != null && (t10 = objectRef3.element) != 0) {
                bv3FS2.L$0 = aAnYcstSgXstV;
                bv3FS2.L$1 = null;
                bv3FS2.label = 3;
                if (this.zDWsfFRp.rJCQt16((String) t10, bv3FS2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return aAnYcstSgXstV;
        }
        ResultKt.throwOnFailure(objFIz14cTt);
        String strEszJ2B0a = new com.paytm.android.chat.bean.jsonbean.JQAVH(chatPayeeUser, txNotifyData, str2, str3, str4).eszJ2B0a();
        if (d3penA()) {
            JSONObject jSONObject = new JSONObject(strEszJ2B0a);
            jSONObject.put("vendor", "daak");
            if ((str4 != null && !StringsKt.isBlank(str4)) || z10) {
                jSONObject.put("createChannel", true);
            }
            strEszJ2B0a = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "toString(...)");
        }
        objectRef = new Ref.ObjectRef();
        if (txNotifyData != null) {
            ?? r10 = txNotifyData.getTxnId() + ".txNotify";
            objectRef.element = r10;
            com.paytm.android.chat.managers.file.MY3jR mY3jR = this.zDWsfFRp;
            bv3FS2.L$0 = txNotifyData;
            bv3FS2.L$1 = userFacing;
            str5 = str;
            bv3FS2.L$2 = str5;
            bv3FS2.L$3 = strEszJ2B0a;
            bv3FS2.L$4 = objectRef;
            bv3FS2.label = 1;
            if (mY3jR.uTIfLNK0(r10, strEszJ2B0a, bv3FS2) != coroutine_suspended) {
                userFacing3 = userFacing;
                txNotifyData3 = txNotifyData;
                str6 = strEszJ2B0a;
            }
        } else {
            userFacing2 = userFacing;
            str5 = str;
            txNotifyData2 = txNotifyData;
            str6 = strEszJ2B0a;
            objectRef2 = objectRef;
            Context context = this.eszJ2B0a;
            String strCeTXybVl = this.ivfTYNl.ceTXybVl();
            U2.AAnYcst aAnYcst2 = new U2.AAnYcst();
            bv3FS2.L$0 = txNotifyData2;
            bv3FS2.L$1 = objectRef2;
            bv3FS2.L$2 = null;
            bv3FS2.L$3 = null;
            bv3FS2.L$4 = null;
            bv3FS2.label = 2;
            objFIz14cTt = fIz14cTt(this, context, strCeTXybVl, str6, aAnYcst2, null, userFacing2, str5, bv3FS2, 16, null);
            if (objFIz14cTt != coroutine_suspended) {
                txNotifyData4 = txNotifyData2;
                objectRef3 = objectRef2;
                aAnYcstSgXstV = sgXstV((U2.AAnYcst) objFIz14cTt, d3penA());
                if (aAnYcstSgXstV instanceof V2.AAnYcst.C0207AAnYcst) {
                    bv3FS2.L$0 = aAnYcstSgXstV;
                    bv3FS2.L$1 = null;
                    bv3FS2.label = 3;
                    if (this.zDWsfFRp.rJCQt16((String) t10, bv3FS2) == coroutine_suspended) {
                    }
                }
                return aAnYcstSgXstV;
            }
        }
        return coroutine_suspended;
        txNotifyData2 = txNotifyData3;
        userFacing2 = userFacing3;
        objectRef2 = objectRef;
        Context context2 = this.eszJ2B0a;
        String strCeTXybVl2 = this.ivfTYNl.ceTXybVl();
        U2.AAnYcst aAnYcst3 = new U2.AAnYcst();
        bv3FS2.L$0 = txNotifyData2;
        bv3FS2.L$1 = objectRef2;
        bv3FS2.L$2 = null;
        bv3FS2.L$3 = null;
        bv3FS2.L$4 = null;
        bv3FS2.label = 2;
        objFIz14cTt = fIz14cTt(this, context2, strCeTXybVl2, str6, aAnYcst3, null, userFacing2, str5, bv3FS2, 16, null);
        if (objFIz14cTt != coroutine_suspended) {
            txNotifyData4 = txNotifyData2;
            objectRef3 = objectRef2;
            aAnYcstSgXstV = sgXstV((U2.AAnYcst) objFIz14cTt, d3penA());
            if (aAnYcstSgXstV instanceof V2.AAnYcst.C0207AAnYcst) {
                bv3FS2.L$0 = aAnYcstSgXstV;
                bv3FS2.L$1 = null;
                bv3FS2.label = 3;
                if (this.zDWsfFRp.rJCQt16((String) t10, bv3FS2) == coroutine_suspended) {
                }
            }
            return aAnYcstSgXstV;
        }
        return coroutine_suspended;
    }

    @Override // com.paytm.android.chat.network.MY3jR
    public Object zPJpxWz(String str, UpdateSplitRequest updateSplitRequest, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        String strEszJ2B0a = com.paytm.android.chat.network.JQAVH.eszJ2B0a("/api/v1/split/" + str);
        String json = AppUtilKt.sMxPLer().toJson(updateSplitRequest);
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strEszJ2B0a);
        Intrinsics.checkNotNull(json);
        return rrOpSI(this, context, strEszJ2B0a, json, new X2.LNd998w(), null, userFacing, str2, continuation, 16, null);
    }
}
