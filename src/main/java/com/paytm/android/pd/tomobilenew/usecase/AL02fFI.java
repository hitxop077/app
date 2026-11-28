package com.paytm.android.pd.tomobilenew.usecase;

import android.net.Uri;
import easypay.manager.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p554s4.BankDetails;
import p554s4.ContactDetails;
import p554s4.CustIdDetails;
import p554s4.MidDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AL02fFI {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public final O3.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objAXYSYCVY = AL02fFI.this.aXYSYCVY(null, null, this);
            return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Result.m428boximpl(objAXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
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
            Object objELbhX59K = AL02fFI.this.eLbhX59K(null, null, this);
            return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Result.m428boximpl(objELbhX59K);
        }
    }

    public AL02fFI(O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = communicator;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(String str, String str2, Continuation continuation) {
        AAnYcst aAnYcst;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            if (i11 != 0) {
                if (i11 != 1 && i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Result result = (Result) obj;
                return result.getValue();
            }
            ResultKt.throwOnFailure(obj);
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter(p524r4.HicDZW.KEY_CHANNEL_URL);
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("channelUrl");
            }
            if (queryParameter == null || StringsKt.isBlank(queryParameter)) {
                String queryParameter2 = uri.getQueryParameter("userType");
                ChatPayeeUser chatPayeeUserEszJ2B0a = queryParameter2 != null ? eszJ2B0a(uri, queryParameter2, true) : null;
                if (chatPayeeUserEszJ2B0a == null) {
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m429constructorimpl(ResultKt.createFailure(new Exception("Unable to resolve local channel by deeplink: " + str + ". No valid parameters found.")));
                }
                chatPayeeUserEszJ2B0a.toString();
                O3.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                aAnYcst.label = 2;
                Object objIvfTYNl = rfq3aa8.ivfTYNl(chatPayeeUserEszJ2B0a, str2, aAnYcst);
                if (objIvfTYNl != coroutine_suspended) {
                    return objIvfTYNl;
                }
            } else {
                O3.RFQ3AA8 rfq3aa9 = this.eszJ2B0a;
                aAnYcst.label = 1;
                Object objRJCQt16 = rfq3aa9.rJCQt16(queryParameter, str2, aAnYcst);
                if (objRJCQt16 != coroutine_suspended) {
                    return objRJCQt16;
                }
            }
            return coroutine_suspended;
        } catch (Exception e10) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(e10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(String str, String str2, Continuation continuation) {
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
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        try {
            if (i11 != 0) {
                if (i11 != 1 && i11 != 2 && i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Result result = (Result) obj;
                return result.getValue();
            }
            ResultKt.throwOnFailure(obj);
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter(p524r4.HicDZW.KEY_CHANNEL_URL);
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("channelUrl");
            }
            if (queryParameter == null || StringsKt.isBlank(queryParameter)) {
                String queryParameter2 = uri.getQueryParameter("userType");
                if (StringsKt.equals(queryParameter2, SDKConstants.TYPE_BANK, true)) {
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m429constructorimpl(ResultKt.createFailure(new Exception("Cannot resolve remote channel for BANK user type.")));
                }
                ChatPayeeUser chatPayeeUserEszJ2B0a = queryParameter2 != null ? eszJ2B0a(uri, queryParameter2, false) : null;
                if (chatPayeeUserEszJ2B0a == null) {
                    String queryParameter3 = uri.getQueryParameter(p524r4.HicDZW.KEY_PHONE);
                    if (queryParameter3 != null && queryParameter3.length() != 0) {
                        O3.RFQ3AA8 rfq3aa9 = this.eszJ2B0a;
                        String queryParameter4 = uri.getQueryParameter("phoneName");
                        if (queryParameter4 == null) {
                            queryParameter4 = "";
                        }
                        rfq3aa8.label = 3;
                        Object objJAM6dcNA = rfq3aa9.jAM6dcNA(queryParameter3, queryParameter4, str2, rfq3aa8);
                        if (objJAM6dcNA != coroutine_suspended) {
                            return objJAM6dcNA;
                        }
                    }
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m429constructorimpl(ResultKt.createFailure(new Exception("Unable to resolve local channel by deeplink: " + str + ". No valid parameters found.")));
                }
                chatPayeeUserEszJ2B0a.toString();
                O3.RFQ3AA8 rfq3aa10 = this.eszJ2B0a;
                rfq3aa8.label = 2;
                Object objRtsRj = rfq3aa10.rtsRj(chatPayeeUserEszJ2B0a, str2, rfq3aa8);
                if (objRtsRj != coroutine_suspended) {
                    return objRtsRj;
                }
            } else {
                O3.RFQ3AA8 rfq3aa11 = this.eszJ2B0a;
                rfq3aa8.label = 1;
                Object objMTWLV = rfq3aa11.mTWLV(queryParameter, str2, rfq3aa8);
                if (objMTWLV != coroutine_suspended) {
                    return objMTWLV;
                }
            }
            return coroutine_suspended;
        } catch (Exception e10) {
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(e10));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final ChatPayeeUser eszJ2B0a(Uri uri, String str, boolean z10) {
        switch (str) {
            case "VPA":
                String queryParameter = uri.getQueryParameter("vpa");
                if (z10) {
                    if (queryParameter != null && !StringsKt.isBlank(queryParameter)) {
                        return new VpaChatPayeeUser(queryParameter, "dummyName", "dummyTxnCategory", null, null, null, null, null, null);
                    }
                    uri.toString();
                    return null;
                }
                String queryParameter2 = uri.getQueryParameter(p524r4.HicDZW.KEY_TXN_CATEGORY);
                if (queryParameter != null && !StringsKt.isBlank(queryParameter) && queryParameter2 != null && !StringsKt.isBlank(queryParameter2)) {
                    return new VpaChatPayeeUser(queryParameter, queryParameter, queryParameter2, null, null, null, null, null, null);
                }
                uri.toString();
                return null;
            case "BANK":
                String queryParameter3 = uri.getQueryParameter(p524r4.HicDZW.KEY_ACC_REF_ID);
                if (z10) {
                    if (queryParameter3 != null && !StringsKt.isBlank(queryParameter3)) {
                        return new BankChatPayeeUser(queryParameter3, "dummyBankName", queryParameter3, "dummyMaskedAccNo", "dummyName", null, null, "dummyIfsc", null, null);
                    }
                    uri.toString();
                    return null;
                }
                String queryParameter4 = uri.getQueryParameter("name");
                String queryParameter5 = uri.getQueryParameter(Constants.EVENTS_BANK_NAME);
                String queryParameter6 = uri.getQueryParameter("maskedAccNo");
                String queryParameter7 = uri.getQueryParameter("ifsc");
                if (queryParameter3 != null && !StringsKt.isBlank(queryParameter3) && queryParameter5 != null && !StringsKt.isBlank(queryParameter5) && queryParameter6 != null && !StringsKt.isBlank(queryParameter6)) {
                    return new BankChatPayeeUser(queryParameter3, queryParameter5, queryParameter3, queryParameter6, queryParameter4, null, null, queryParameter7, null, null);
                }
                uri.toString();
                return null;
            case "MERCHANT":
                String queryParameter8 = uri.getQueryParameter("mid");
                if (z10) {
                    if (queryParameter8 != null && !StringsKt.isBlank(queryParameter8)) {
                        return new MerchantChatPayeeUser(queryParameter8, "dummyName", null, null);
                    }
                    uri.toString();
                    return null;
                }
                String queryParameter9 = uri.getQueryParameter("name");
                if (queryParameter8 != null && !StringsKt.isBlank(queryParameter8) && queryParameter9 != null && !StringsKt.isBlank(queryParameter9)) {
                    return new MerchantChatPayeeUser(queryParameter8, queryParameter9, null, null);
                }
                uri.toString();
                return null;
            case "CUSTOMER":
                String queryParameter10 = uri.getQueryParameter("custId");
                String queryParameter11 = uri.getQueryParameter("custName");
                String queryParameter12 = uri.getQueryParameter("custPhone");
                if (queryParameter10 != null && !StringsKt.isBlank(queryParameter10)) {
                    return new CustomerChatPayeeUser(queryParameter10, queryParameter11, queryParameter12, null, null);
                }
                uri.toString();
                return null;
            default:
                if (str.equals("VPA")) {
                    String queryParameter13 = uri.getQueryParameter("vpa");
                    if (z10) {
                        if (queryParameter13 != null && !StringsKt.isBlank(queryParameter13)) {
                            return new VpaChatPayeeUser(queryParameter13, "dummyName", "dummyTxnCategory", null, null, null, null, null, null);
                        }
                        uri.toString();
                        return null;
                    }
                    String queryParameter14 = uri.getQueryParameter(p524r4.HicDZW.KEY_TXN_CATEGORY);
                    if (queryParameter13 != null && !StringsKt.isBlank(queryParameter13) && queryParameter14 != null && !StringsKt.isBlank(queryParameter14)) {
                        return new VpaChatPayeeUser(queryParameter13, queryParameter13, queryParameter14, null, null, null, null, null, null);
                    }
                    uri.toString();
                    return null;
                }
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final p554s4.O5Z56VT6 ivfTYNl(r4.PGzD6265.MY3jR mY3jR) {
        Uri uri;
        try {
            uri = Uri.parse(mY3jR.getDeeplink());
        } catch (Exception e10) {
            e10.getMessage();
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        String userTypeFromDeeplink = mY3jR.getUserTypeFromDeeplink();
        if (userTypeFromDeeplink != null) {
            switch (userTypeFromDeeplink.hashCode()) {
                case 85191:
                    if (userTypeFromDeeplink.equals("VPA")) {
                        String queryParameter = uri.getQueryParameter("vpa");
                        if (queryParameter != null && !StringsKt.isBlank(queryParameter)) {
                            return new s4.O5Z56VT6.XbU7b(new p554s4.Jg4Z0Io9(queryParameter, mY3jR.getName(), null, null, null, uri.getQueryParameter(p524r4.HicDZW.KEY_PHONE), 28, null));
                        }
                        uri.toString();
                        return null;
                    }
                    break;
                case 2031164:
                    if (userTypeFromDeeplink.equals(SDKConstants.TYPE_BANK)) {
                        String queryParameter2 = uri.getQueryParameter(p524r4.HicDZW.KEY_ACC_REF_ID);
                        if (queryParameter2 == null || StringsKt.isBlank(queryParameter2)) {
                            uri.toString();
                            return null;
                        }
                        String queryParameter3 = uri.getQueryParameter("name");
                        if (queryParameter3 == null && (queryParameter3 = mY3jR.getName()) == null) {
                            queryParameter3 = "";
                        }
                        return new s4.O5Z56VT6.MY3jR(new BankDetails(queryParameter3, queryParameter2, uri.getQueryParameter(Constants.EVENTS_BANK_NAME), uri.getQueryParameter("ifsc"), uri.getQueryParameter("maskedAccNo"), null, null, null, uri.getQueryParameter(p524r4.HicDZW.KEY_PHONE), 224, null));
                    }
                    break;
                case 277330376:
                    if (userTypeFromDeeplink.equals("MERCHANT")) {
                        String queryParameter4 = uri.getQueryParameter("mid");
                        if (queryParameter4 == null || StringsKt.isBlank(queryParameter4)) {
                            uri.toString();
                            return null;
                        }
                        String queryParameter5 = uri.getQueryParameter("name");
                        if (queryParameter5 == null) {
                            queryParameter5 = mY3jR.getName();
                        }
                        return new s4.O5Z56VT6.LNd998w(new MidDetails(queryParameter4, queryParameter5, null, null, null, uri.getQueryParameter(p524r4.HicDZW.KEY_PHONE), 28, null));
                    }
                    break;
                case 1388802014:
                    if (userTypeFromDeeplink.equals("CUSTOMER")) {
                        String queryParameter6 = uri.getQueryParameter("custId");
                        if (queryParameter6 == null || StringsKt.isBlank(queryParameter6)) {
                            uri.toString();
                            return null;
                        }
                        String queryParameter7 = uri.getQueryParameter("custName");
                        if (queryParameter7 == null) {
                            queryParameter7 = mY3jR.getName();
                        }
                        String str = queryParameter7;
                        String queryParameter8 = uri.getQueryParameter("custPhone");
                        if (queryParameter8 == null) {
                            queryParameter8 = uri.getQueryParameter(p524r4.HicDZW.KEY_PHONE);
                        }
                        return new s4.O5Z56VT6.RFQ3AA8(new CustIdDetails(queryParameter6, str, null, null, null, queryParameter8, 28, null));
                    }
                    break;
            }
        }
        String queryParameter9 = uri.getQueryParameter(p524r4.HicDZW.KEY_PHONE);
        if (queryParameter9 == null || StringsKt.isBlank(queryParameter9)) {
            return null;
        }
        String queryParameter10 = uri.getQueryParameter("phoneName");
        if (queryParameter10 == null) {
            queryParameter10 = mY3jR.getName();
        }
        return new s4.O5Z56VT6.AAnYcst(new ContactDetails(queryParameter9, queryParameter10, null, null, null, 28, null));
    }

    public final p554s4.O5Z56VT6 zDWsfFRp(r4.PGzD6265.MY3jR item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return ivfTYNl(item);
    }
}
