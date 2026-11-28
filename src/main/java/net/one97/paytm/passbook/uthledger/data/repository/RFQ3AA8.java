package net.one97.paytm.passbook.uthledger.data.repository;

import android.content.Context;
import androidx.paging.ECK8f;
import androidx.paging.QLaNltKD;
import androidx.paging.YcaGN;
import com.paytm.network.CJRCommonNetworkCall;
import dagger.hilt.android.EntryPointAccessors;
import java.util.Locale;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 implements net.one97.paytm.passbook.uthledger.data.repository.MY3jR {
    public p325ki.MY3jR aXYSYCVY;
    public PassbookCacheDB eLbhX59K;
    public Context eszJ2B0a;
    public JQAVH zDWsfFRp;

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
            return RFQ3AA8.this.eszJ2B0a(null, null, null, null, this);
        }
    }

    public RFQ3AA8() throws Exception {
        LNd998w lNd998w = (LNd998w) EntryPointAccessors.fromApplication(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), LNd998w.class);
        this.aXYSYCVY = lNd998w.getPaymentHistoryRepository();
        this.zDWsfFRp = lNd998w.getMetadataUseCase();
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        this.eszJ2B0a = applicationContext;
        PassbookCacheDB passbookCacheDBELbhX59K = PassbookCacheDB.INSTANCE.eLbhX59K(applicationContext);
        if (passbookCacheDBELbhX59K != null) {
            this.eLbhX59K = passbookCacheDBELbhX59K;
            return;
        }
        throw new Exception("Database Init error " + (this.eszJ2B0a == null));
    }

    public static final ECK8f zDWsfFRp(String str, String str2, RFQ3AA8 rfq3aa8) {
        String lowerCase;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo = rfq3aa8.eLbhX59K.bsO5Vo();
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return rfq3aa8BsO5Vo.yxejkub(lowerCase, Intrinsics.areEqual(str2, "p2c::self_transfer"));
    }

    @Override // net.one97.paytm.passbook.uthledger.data.repository.MY3jR
    public HicDZW aXYSYCVY(final String str, final String customType, boolean z10, int i10, String source, CJRCommonNetworkCall.VerticalId vertical, String requestId) {
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new QLaNltKD(new YcaGN(i10, 0, z10, 0, 0, 0, 58, null), null, new net.one97.paytm.passbook.uthledger.data.paging.RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY, this.zDWsfFRp, this.eLbhX59K, str, customType, source, vertical, requestId), new Function0() { // from class: net.one97.paytm.passbook.uthledger.data.repository.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.zDWsfFRp(str, customType, this);
            }
        }, 2, null).eszJ2B0a();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // net.one97.paytm.passbook.uthledger.data.repository.MY3jR
    public Object eszJ2B0a(String str, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, Continuation continuation) {
        MY3jR mY3jR;
        String string;
        String str4;
        String str5;
        String str6;
        CJRCommonNetworkCall.VerticalId verticalId2;
        String str7;
        String str8;
        String str9;
        String str10;
        CJRCommonNetworkCall.VerticalId verticalId3;
        String str11;
        String str12;
        CJRCommonNetworkCall.VerticalId verticalId4;
        String str13;
        boolean z10;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        MY3jR mY3jR2 = mY3jR;
        Object objEImdmIyv = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        boolean z11 = false;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEImdmIyv);
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            try {
                str4 = str;
                str5 = str2;
                try {
                    p171fi.AAnYcst.eszJ2B0a.osx7Pl0E(string, str4, str5, str3, verticalId);
                    try {
                        boolean zAreEqual = Intrinsics.areEqual(str5, "p2c::self_transfer");
                        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo = this.eLbhX59K.bsO5Vo();
                        String lowerCase = str4.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        mY3jR2.L$0 = str4;
                        mY3jR2.L$1 = str5;
                        str6 = str3;
                        try {
                            mY3jR2.L$2 = str6;
                            verticalId2 = verticalId;
                            try {
                                mY3jR2.L$3 = verticalId2;
                                mY3jR2.L$4 = string;
                                mY3jR2.label = 1;
                                objEImdmIyv = rfq3aa8BsO5Vo.eImdmIyv(lowerCase, zAreEqual, mY3jR2);
                                if (objEImdmIyv == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str11 = str4;
                                str12 = str6;
                                verticalId4 = verticalId2;
                                str13 = string;
                                if (((Number) objEImdmIyv).intValue() > 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                p171fi.AAnYcst.eszJ2B0a.ivfTYNl(str13, str11, z10, str12, verticalId4);
                                z11 = z10;
                            } catch (Exception unused) {
                                str7 = string;
                                str8 = str4;
                                str9 = str5;
                                str10 = str6;
                                verticalId3 = verticalId2;
                                p171fi.AAnYcst.eszJ2B0a.zDWsfFRp(str7, str8, str9, str10, verticalId3);
                                return Boxing.boxBoolean(z11);
                            }
                        } catch (Exception unused2) {
                            verticalId2 = verticalId;
                            str7 = string;
                            str8 = str4;
                            str9 = str5;
                            str10 = str6;
                            verticalId3 = verticalId2;
                            p171fi.AAnYcst.eszJ2B0a.zDWsfFRp(str7, str8, str9, str10, verticalId3);
                            return Boxing.boxBoolean(z11);
                        }
                    } catch (Exception unused3) {
                        str6 = str3;
                        verticalId2 = verticalId;
                        str7 = string;
                        str8 = str4;
                        str9 = str5;
                        str10 = str6;
                        verticalId3 = verticalId2;
                        p171fi.AAnYcst.eszJ2B0a.zDWsfFRp(str7, str8, str9, str10, verticalId3);
                        return Boxing.boxBoolean(z11);
                    }
                } catch (Exception unused4) {
                    str6 = str3;
                    verticalId2 = verticalId;
                }
            } catch (Exception unused5) {
                str4 = str;
                str5 = str2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            string = (String) mY3jR2.L$4;
            CJRCommonNetworkCall.VerticalId verticalId5 = (CJRCommonNetworkCall.VerticalId) mY3jR2.L$3;
            String str14 = (String) mY3jR2.L$2;
            String str15 = (String) mY3jR2.L$1;
            String str16 = (String) mY3jR2.L$0;
            try {
                ResultKt.throwOnFailure(objEImdmIyv);
                verticalId4 = verticalId5;
                str12 = str14;
                str5 = str15;
                str11 = str16;
                str13 = string;
                try {
                    if (((Number) objEImdmIyv).intValue() > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    p171fi.AAnYcst.eszJ2B0a.ivfTYNl(str13, str11, z10, str12, verticalId4);
                    z11 = z10;
                } catch (Exception unused6) {
                    str9 = str5;
                    str7 = str13;
                    str8 = str11;
                    str10 = str12;
                    verticalId3 = verticalId4;
                    p171fi.AAnYcst.eszJ2B0a.zDWsfFRp(str7, str8, str9, str10, verticalId3);
                }
            } catch (Exception unused7) {
                str7 = string;
                verticalId3 = verticalId5;
                str10 = str14;
                str9 = str15;
                str8 = str16;
                p171fi.AAnYcst.eszJ2B0a.zDWsfFRp(str7, str8, str9, str10, verticalId3);
                return Boxing.boxBoolean(z11);
            }
        }
        return Boxing.boxBoolean(z11);
    }
}
