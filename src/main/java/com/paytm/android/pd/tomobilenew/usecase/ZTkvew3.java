package com.paytm.android.pd.tomobilenew.usecase;

import android.net.Uri;
import com.paytm.network.CJRCommonNetworkCall;
import easypay.manager.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChatQueryResult;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p524r4.SuggestedFavouritesSheetConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ZTkvew3 implements Kuh1mAB7 {
    public final K3.MY3jR aXYSYCVY;
    public final O3.RFQ3AA8 eLbhX59K;
    public final H3.MY3jR eszJ2B0a;
    public final Lazy ivfTYNl;
    public int osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.usecase.ZTkvew3$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1148MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C1148MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1148MY3jR c1148MY3jR;
                if (continuation instanceof C1148MY3jR) {
                    c1148MY3jR = (C1148MY3jR) continuation;
                    int i10 = c1148MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1148MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1148MY3jR = new C1148MY3jR(continuation);
                    }
                } else {
                    c1148MY3jR = new C1148MY3jR(continuation);
                }
                Object obj2 = c1148MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1148MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    if (obj instanceof ChatQueryResult.ChatChannels) {
                        c1148MY3jR.label = 1;
                        if (jqavh.emit(obj, c1148MY3jR) == coroutine_suspended) {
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

        public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objRJCQt16 = ZTkvew3.this.rJCQt16(null, null, this);
            return objRJCQt16 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRJCQt16 : Result.m428boximpl(objRJCQt16);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZTkvew3.this.aXYSYCVY(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objJAM6dcNA = ZTkvew3.this.jAM6dcNA(null, null, this);
            return objJAM6dcNA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJAM6dcNA : Result.m428boximpl(objJAM6dcNA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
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
            return ZTkvew3.this.uTIfLNK0(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZTkvew3.this.eszJ2B0a(null, this);
        }
    }

    public ZTkvew3(H3.MY3jR configStore, K3.MY3jR sharedPref, O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(sharedPref, "sharedPref");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = configStore;
        this.aXYSYCVY = sharedPref;
        this.eLbhX59K = communicator;
        this.zDWsfFRp = "SuggestedFavouritesSheetManager";
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.usecase.ECK8f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZTkvew3.zPJpxWz(this.njNibPNp);
            }
        });
    }

    public static /* synthetic */ void mTWLV(ZTkvew3 zTkvew3, String str, Throwable th2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        zTkvew3.yxejkub(str, th2);
    }

    public static final SuggestedFavouritesSheetConfig zPJpxWz(ZTkvew3 zTkvew3) {
        return zTkvew3.eszJ2B0a.m7KrVcu();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:22:0x00be  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:43:0x0123  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ce -> B:29:0x00e7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00f6 -> B:30:0x00e8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0111 -> B:38:0x0115). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.paytm.android.pd.tomobilenew.usecase.Kuh1mAB7
    public java.lang.Object aXYSYCVY(java.util.List r12, java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.usecase.ZTkvew3.aXYSYCVY(java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.paytm.android.pd.tomobilenew.usecase.Kuh1mAB7
    public Long eLbhX59K() {
        return q1ORKN().getInitialLaunchDelay();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.pd.tomobilenew.usecase.Kuh1mAB7
    public Object eszJ2B0a(List list, Continuation continuation) {
        XbU7b xbU7b;
        ZTkvew3 zTkvew3;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object objUTIfLNK0 = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objUTIfLNK0);
            if (!Intrinsics.areEqual(q1ORKN().getEnable(), Boxing.boxBoolean(true))) {
                uYRSwDm("Suggested Favourites Sheet is disabled via config.");
                return Boxing.boxBoolean(false);
            }
            int size = list.size();
            Integer minSuggestionsCount = q1ORKN().getMinSuggestionsCount();
            if (size < (minSuggestionsCount != null ? minSuggestionsCount.intValue() : 1)) {
                uYRSwDm("Suggested Favourites Sheet: Not showing sheet as suggestions count is less than minSuggestionsCount. Suggestions count: " + list.size() + ", minSuggestionsCount: " + q1ORKN().getMinSuggestionsCount());
                return Boxing.boxBoolean(false);
            }
            Integer perSessionLimit = q1ORKN().getPerSessionLimit();
            if (perSessionLimit != null) {
                if (this.osx7Pl0E >= perSessionLimit.intValue()) {
                    uYRSwDm("Suggested Favourites Sheet: Not showing sheet as perSessionLimit reached. Limit: " + q1ORKN().getPerSessionLimit());
                    return Boxing.boxBoolean(false);
                }
            } else {
                uYRSwDm("Suggested Favourites Sheet: perSessionLimit not set in config. Skipping this check.");
            }
            Long lELbhX59K = this.aXYSYCVY.eLbhX59K();
            if (lELbhX59K != null) {
                long jCurrentTimeMillis = (System.currentTimeMillis() - lELbhX59K.longValue()) / ((long) 86400000);
                Integer showAfterDays = q1ORKN().getShowAfterDays();
                if (showAfterDays == null) {
                    uYRSwDm("Suggested Favourites Sheet: showAfterDays not set in config. Skipping this check.");
                } else if (jCurrentTimeMillis < showAfterDays.intValue()) {
                    uYRSwDm("Suggested Favourites Sheet: Not showing sheet as showAfterDays condition not met. Days since last shown: " + jCurrentTimeMillis);
                    return Boxing.boxBoolean(false);
                }
                Integer showUntilDays = q1ORKN().getShowUntilDays();
                if (showUntilDays == null) {
                    uYRSwDm("Suggested Favourites Sheet: showUntilDays not set in config. Skipping this check.");
                } else if (jCurrentTimeMillis > showUntilDays.intValue()) {
                    uYRSwDm("Suggested Favourites Sheet: Not showing sheet as showUntilDays condition exceeded. Days since last shown: " + jCurrentTimeMillis);
                    return Boxing.boxBoolean(false);
                }
                uYRSwDm("Suggested Favourites Sheet: Days since last shown: " + jCurrentTimeMillis);
            }
            xbU7b.L$0 = this;
            xbU7b.label = 1;
            objUTIfLNK0 = uTIfLNK0(xbU7b);
            if (objUTIfLNK0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            zTkvew3 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zTkvew3 = (ZTkvew3) xbU7b.L$0;
            ResultKt.throwOnFailure(objUTIfLNK0);
        }
        if (!((Boolean) objUTIfLNK0).booleanValue()) {
            return Boxing.boxBoolean(true);
        }
        zTkvew3.uYRSwDm("Suggested Favourites Sheet: Not showing sheet as favourite channels already exist.");
        return Boxing.boxBoolean(false);
    }

    @Override // com.paytm.android.pd.tomobilenew.usecase.Kuh1mAB7
    public Integer ivfTYNl() {
        return q1ORKN().getMaxSuggestionsCount();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v14 */
    public final Object jAM6dcNA(String str, String str2, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        Result result;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object obj = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 != 0) {
            try {
                if (i11 == 1) {
                    ResultKt.throwOnFailure(obj);
                    result = (Result) obj;
                } else if (i11 == 2) {
                    ResultKt.throwOnFailure(obj);
                    result = (Result) obj;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    result = (Result) obj;
                }
                return result.getValue();
            } catch (Exception e10) {
                e = e10;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter(p524r4.HicDZW.KEY_CHANNEL_URL);
                if (queryParameter == null) {
                    queryParameter = uri.getQueryParameter("channelUrl");
                }
                if (queryParameter == null || StringsKt.isBlank(queryParameter)) {
                    String queryParameter2 = uri.getQueryParameter("userType");
                    if (StringsKt.equals(queryParameter2, SDKConstants.TYPE_BANK, true)) {
                        uYRSwDm("Skipping remote channel resolution for BANK user type.");
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m429constructorimpl(ResultKt.createFailure(new Exception("Cannot resolve remote channel for BANK user type.")));
                    }
                    ChatPayeeUser chatPayeeUserQLLw0g = queryParameter2 != null ? qLLw0g(uri, queryParameter2, false) : null;
                    if (chatPayeeUserQLLw0g == null) {
                        String queryParameter3 = uri.getQueryParameter(p524r4.HicDZW.KEY_PHONE);
                        if (queryParameter3 != null && queryParameter3.length() != 0) {
                            uYRSwDm("Resolving remote channel by phone number: " + queryParameter3);
                            O3.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
                            String queryParameter4 = uri.getQueryParameter("phoneName");
                            if (queryParameter4 == null) {
                                queryParameter4 = "";
                            }
                            n1vNRFSd.L$0 = this;
                            n1vNRFSd.label = 3;
                            Object objJAM6dcNA = rfq3aa8.jAM6dcNA(queryParameter3, queryParameter4, str2, n1vNRFSd);
                            if (objJAM6dcNA != coroutine_suspended) {
                                return objJAM6dcNA;
                            }
                        }
                        Result.Companion companion2 = Result.INSTANCE;
                        return Result.m429constructorimpl(ResultKt.createFailure(new Exception("Unable to resolve remote channel by deeplink: " + str + ". No valid parameters found.")));
                    }
                    uYRSwDm("Resolving remote channel by chat payee user: " + chatPayeeUserQLLw0g);
                    O3.RFQ3AA8 rfq3aa9 = this.eLbhX59K;
                    n1vNRFSd.L$0 = this;
                    n1vNRFSd.label = 2;
                    Object objRtsRj = rfq3aa9.rtsRj(chatPayeeUserQLLw0g, str2, n1vNRFSd);
                    if (objRtsRj != coroutine_suspended) {
                        return objRtsRj;
                    }
                } else {
                    uYRSwDm("Resolving remote channel by channelUrl: " + queryParameter);
                    O3.RFQ3AA8 rfq3aa10 = this.eLbhX59K;
                    n1vNRFSd.L$0 = this;
                    n1vNRFSd.label = 1;
                    Object objMTWLV = rfq3aa10.mTWLV(queryParameter, str2, n1vNRFSd);
                    if (objMTWLV != coroutine_suspended) {
                        return objMTWLV;
                    }
                }
                return coroutine_suspended;
            } catch (Exception e11) {
                e = e11;
                str = this;
            }
        }
        str.yxejkub("Error resolving remote channel by deeplink", e);
        Result.Companion companion3 = Result.INSTANCE;
        return Result.m429constructorimpl(ResultKt.createFailure(e));
    }

    public final SuggestedFavouritesSheetConfig q1ORKN() {
        return (SuggestedFavouritesSheetConfig) this.ivfTYNl.getValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ChatPayeeUser qLLw0g(Uri uri, String str, boolean z10) {
        switch (str.hashCode()) {
            case 85191:
                if (str.equals("VPA")) {
                    String queryParameter = uri.getQueryParameter("vpa");
                    if (z10) {
                        if (queryParameter != null && !StringsKt.isBlank(queryParameter)) {
                            return new VpaChatPayeeUser(queryParameter, "dummyName", "dummyTxnCategory", null, null, null, null, null, null);
                        }
                        mTWLV(this, "VPA is missing in the URI: " + uri, null, 2, null);
                        return null;
                    }
                    String queryParameter2 = uri.getQueryParameter(p524r4.HicDZW.KEY_TXN_CATEGORY);
                    if (queryParameter != null && !StringsKt.isBlank(queryParameter) && queryParameter2 != null && !StringsKt.isBlank(queryParameter2)) {
                        return new VpaChatPayeeUser(queryParameter, queryParameter, queryParameter2, null, null, null, null, null, null);
                    }
                    mTWLV(this, "VPA or transaction category is missing in the URI: " + uri, null, 2, null);
                    return null;
                }
                break;
            case 2031164:
                if (str.equals(SDKConstants.TYPE_BANK)) {
                    String queryParameter3 = uri.getQueryParameter(p524r4.HicDZW.KEY_ACC_REF_ID);
                    if (z10) {
                        if (queryParameter3 != null && !StringsKt.isBlank(queryParameter3)) {
                            return new BankChatPayeeUser(queryParameter3, "dummyBankName", queryParameter3, "dummyMaskedAccNo", "dummyName", null, null, "dummyIfsc", null, null);
                        }
                        mTWLV(this, "Bank accRefID is missing in the URI: " + uri, null, 2, null);
                        return null;
                    }
                    String queryParameter4 = uri.getQueryParameter("name");
                    String queryParameter5 = uri.getQueryParameter(Constants.EVENTS_BANK_NAME);
                    String queryParameter6 = uri.getQueryParameter("maskedAccNo");
                    String queryParameter7 = uri.getQueryParameter("ifsc");
                    if (queryParameter3 != null && !StringsKt.isBlank(queryParameter3) && queryParameter5 != null && !StringsKt.isBlank(queryParameter5) && queryParameter6 != null && !StringsKt.isBlank(queryParameter6)) {
                        return new BankChatPayeeUser(queryParameter3, queryParameter5, queryParameter3, queryParameter6, queryParameter4, null, null, queryParameter7, null, null);
                    }
                    mTWLV(this, "Bank details are missing in the URI: " + uri, null, 2, null);
                    return null;
                }
                break;
            case 277330376:
                if (str.equals("MERCHANT")) {
                    String queryParameter8 = uri.getQueryParameter("mid");
                    if (z10) {
                        if (queryParameter8 != null && !StringsKt.isBlank(queryParameter8)) {
                            return new MerchantChatPayeeUser(queryParameter8, "dummyName", null, null);
                        }
                        mTWLV(this, "Merchant ID or name is missing in the URI: " + uri, null, 2, null);
                        return null;
                    }
                    String queryParameter9 = uri.getQueryParameter("name");
                    if (queryParameter8 != null && !StringsKt.isBlank(queryParameter8) && queryParameter9 != null && !StringsKt.isBlank(queryParameter9)) {
                        return new MerchantChatPayeeUser(queryParameter8, queryParameter9, null, null);
                    }
                    mTWLV(this, "Merchant ID or name is missing in the URI: " + uri, null, 2, null);
                    return null;
                }
                break;
            case 1388802014:
                if (str.equals("CUSTOMER")) {
                    String queryParameter10 = uri.getQueryParameter("custId");
                    String queryParameter11 = uri.getQueryParameter("custName");
                    String queryParameter12 = uri.getQueryParameter("custPhone");
                    if (queryParameter10 != null && !StringsKt.isBlank(queryParameter10)) {
                        return new CustomerChatPayeeUser(queryParameter10, queryParameter11, queryParameter12, null, null);
                    }
                    mTWLV(this, "Customer ID is missing in the URI: " + uri, null, 2, null);
                    return null;
                }
                break;
        }
        mTWLV(this, "Unknown user type: " + str, null, 2, null);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    public final Object rJCQt16(String str, String str2, Continuation continuation) {
        LNd998w lNd998w;
        Result result;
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
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 != 0) {
            try {
                if (i11 == 1) {
                    ResultKt.throwOnFailure(obj);
                    result = (Result) obj;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    result = (Result) obj;
                }
                return result.getValue();
            } catch (Exception e10) {
                e = e10;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter(p524r4.HicDZW.KEY_CHANNEL_URL);
                if (queryParameter == null) {
                    queryParameter = uri.getQueryParameter("channelUrl");
                }
                if (queryParameter == null || StringsKt.isBlank(queryParameter)) {
                    String queryParameter2 = uri.getQueryParameter("userType");
                    ChatPayeeUser chatPayeeUserQLLw0g = queryParameter2 != null ? qLLw0g(uri, queryParameter2, true) : null;
                    if (chatPayeeUserQLLw0g == null) {
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m429constructorimpl(ResultKt.createFailure(new Exception("Unable to resolve local channel by deeplink: " + str + ". No valid parameters found.")));
                    }
                    uYRSwDm("Resolving local channel by chat payee user: " + chatPayeeUserQLLw0g);
                    O3.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
                    lNd998w.L$0 = this;
                    lNd998w.label = 2;
                    Object objIvfTYNl = rfq3aa8.ivfTYNl(chatPayeeUserQLLw0g, str2, lNd998w);
                    if (objIvfTYNl != coroutine_suspended) {
                        return objIvfTYNl;
                    }
                } else {
                    uYRSwDm("Resolving local channel by channelUrl: " + queryParameter);
                    O3.RFQ3AA8 rfq3aa9 = this.eLbhX59K;
                    lNd998w.L$0 = this;
                    lNd998w.label = 1;
                    Object objRJCQt16 = rfq3aa9.rJCQt16(queryParameter, str2, lNd998w);
                    if (objRJCQt16 != coroutine_suspended) {
                        return objRJCQt16;
                    }
                }
                return coroutine_suspended;
            } catch (Exception e11) {
                e = e11;
                str = this;
            }
        }
        str.yxejkub("Error resolving local channel by deeplink", e);
        Result.Companion companion2 = Result.INSTANCE;
        return Result.m429constructorimpl(ResultKt.createFailure(e));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uTIfLNK0(Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        List<MPCChatChannel> listEmptyList;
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
        Object objNyeBEo = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objNyeBEo);
            AAnYcst aAnYcst = new AAnYcst(this.eLbhX59K.asrpyB(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY, new ChatChannelQuery.Builder().setPinnedChannelsOnly(true).build()).aXYSYCVY());
            rfq3aa8.label = 1;
            objNyeBEo = kotlinx.coroutines.flow.Lx1jI.nyeBEo(aAnYcst, rfq3aa8);
            if (objNyeBEo == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objNyeBEo);
        }
        ChatQueryResult.ChatChannels chatChannels = (ChatQueryResult.ChatChannels) objNyeBEo;
        if (chatChannels == null || (listEmptyList = chatChannels.channels) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return Boxing.boxBoolean(!listEmptyList.isEmpty());
    }

    @Override // com.paytm.android.pd.tomobilenew.usecase.Kuh1mAB7
    public Object zDWsfFRp(Continuation continuation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.aXYSYCVY.uTIfLNK0(jCurrentTimeMillis);
        uYRSwDm("Suggested Favourites Sheet: Marked bottom sheet as shown at " + jCurrentTimeMillis);
        int i10 = this.osx7Pl0E + 1;
        this.osx7Pl0E = i10;
        uYRSwDm("Suggested Favourites Sheet: Incremented per session count to " + i10);
        return Unit.INSTANCE;
    }

    public final void uYRSwDm(String str) {
    }

    public final void yxejkub(String str, Throwable th2) {
    }
}
