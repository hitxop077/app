package net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo;

import Je.JQAVH;
import android.content.Context;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.NUIvmoc;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas_revamp.components.ComposeList;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import p291jf.Gyx10a;
import p713xf.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final RFQ3AA8 aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final Context eszJ2B0a;
    public final LNd998w ivfTYNl;
    public final JQAVH osx7Pl0E;
    public final net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eszJ2B0a(null, false, null, this);
        }
    }

    public AAnYcst(Context context, RFQ3AA8 fetchCacheUseCase, N1vNRFSd updateDataByCache, net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo.MY3jR evaluatePayeeLogic, LNd998w profileImageUseCase, JQAVH resourceProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fetchCacheUseCase, "fetchCacheUseCase");
        Intrinsics.checkNotNullParameter(updateDataByCache, "updateDataByCache");
        Intrinsics.checkNotNullParameter(evaluatePayeeLogic, "evaluatePayeeLogic");
        Intrinsics.checkNotNullParameter(profileImageUseCase, "profileImageUseCase");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.eszJ2B0a = context;
        this.aXYSYCVY = fetchCacheUseCase;
        this.eLbhX59K = updateDataByCache;
        this.zDWsfFRp = evaluatePayeeLogic;
        this.ivfTYNl = profileImageUseCase;
        this.osx7Pl0E = resourceProvider;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x021c  */
    /* JADX WARN: Code duplicated, block: B:105:0x021e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0233  */
    /* JADX WARN: Code duplicated, block: B:113:0x0237 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0239  */
    /* JADX WARN: Code duplicated, block: B:115:0x023e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0248  */
    /* JADX WARN: Code duplicated, block: B:129:0x026a  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:138:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:141:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:142:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:146:0x02db  */
    /* JADX WARN: Code duplicated, block: B:149:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:154:0x0303  */
    /* JADX WARN: Code duplicated, block: B:157:0x030b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0312  */
    /* JADX WARN: Code duplicated, block: B:161:0x0324  */
    /* JADX WARN: Code duplicated, block: B:162:0x032b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0333  */
    /* JADX WARN: Code duplicated, block: B:166:0x033a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0342  */
    /* JADX WARN: Code duplicated, block: B:172:0x034f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0353 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x0355  */
    /* JADX WARN: Code duplicated, block: B:176:0x035a  */
    /* JADX WARN: Code duplicated, block: B:178:0x035d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0366  */
    /* JADX WARN: Code duplicated, block: B:184:0x036c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0378  */
    /* JADX WARN: Code duplicated, block: B:192:0x038b  */
    /* JADX WARN: Code duplicated, block: B:197:0x039d  */
    /* JADX WARN: Code duplicated, block: B:199:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:201:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:204:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:205:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:208:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:211:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:214:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:216:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:218:0x0401  */
    /* JADX WARN: Code duplicated, block: B:221:0x0409  */
    /* JADX WARN: Code duplicated, block: B:223:0x0413  */
    /* JADX WARN: Code duplicated, block: B:224:0x0418  */
    /* JADX WARN: Code duplicated, block: B:226:0x0422  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.Object[], xf.N1vNRFSd[]] */
    /* JADX WARN: Type inference failed for: r31v0, types: [xf.MY3jR] */
    /* JADX WARN: Type inference failed for: r36v0 */
    /* JADX WARN: Type inference failed for: r36v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r36v2 */
    /* JADX WARN: Type inference failed for: r42v0 */
    /* JADX WARN: Type inference failed for: r42v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r46v0 */
    /* JADX WARN: Type inference failed for: r46v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r46v2 */
    /* JADX WARN: Type inference failed for: r47v0 */
    /* JADX WARN: Type inference failed for: r47v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r47v2 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v32, types: [net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo.MY3jR] */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    public final Object eszJ2B0a(PaymentBaseClass paymentBaseClass, boolean z10, String str, Continuation continuation) {
        MY3jR mY3jR;
        char c10;
        String str2;
        AAnYcst aAnYcst;
        boolean z11;
        PaymentBaseClass paymentBaseClassEszJ2B0a;
        String strUYRSwDm;
        String name;
        String str3;
        boolean z12;
        String str4;
        String str5;
        AAnYcst aAnYcst2;
        Te.MY3jR mY3jR2;
        ?? r10;
        PaymentBaseClass paymentBaseClass2;
        int i10;
        PaymentInstrumentItem selectedReceiverInstrument;
        PaymentInstrumentItem selectedReceiverInstrument2;
        InstrumentData instrumentData;
        ReceiverData receiverData;
        char c11;
        ComposeList composeList;
        InstrumentData instrumentData2;
        String bankLogoUrl;
        ComposeList composeList2;
        ?? r16;
        String str6;
        String str7;
        AAnYcst aAnYcst3;
        Object objEszJ2B0a;
        boolean z13;
        PaymentBaseClass paymentBaseClass3;
        Te.MY3jR mY3jR3;
        String str8;
        AAnYcst aAnYcst4;
        String strAXYSYCVY;
        PaymentInstrumentItem selectedReceiverInstrument3;
        Gyx10a gyx10a;
        ReceiverData receiverData2;
        String contactBookName;
        ReceiverData receiverData3;
        String name2;
        ReceiverData receiverData4;
        String userVerifiedName;
        ReceiverData receiverData5;
        String phoneNumber;
        ExtraDataPlugin extraDataPlugin;
        ?? AreEqual;
        ReceiverData receiverData6;
        String imageURL;
        PaymentData paymentData;
        String mcc;
        InstrumentData instrumentData3;
        String receiverVPA;
        InstrumentData instrumentData4;
        String title;
        ?? r42;
        InstrumentData instrumentData5;
        Object aAnYcst5;
        Object aAnYcst6;
        ExtraDataPlugin extraDataPlugin2;
        ?? AreEqual2;
        InstrumentData instrumentData6;
        ?? r47;
        PaymentData paymentData2;
        String strOsx7Pl0E;
        InstrumentData instrumentData7;
        String receiverVPA2;
        String strOsx7Pl0E2;
        InstrumentData instrumentData8;
        String receiverVPA3;
        PaymentInstrumentItem selectedReceiverInstrument4;
        String bankLogoUrl2;
        String strAXYSYCVY2;
        String strAXYSYCVY3;
        PaymentInstrumentItem selectedReceiverInstrument5;
        PaymentBaseClass paymentBaseClass4 = paymentBaseClass;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i11 = mY3jR.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i11 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        MY3jR mY3jR4 = mY3jR;
        Object objEszJ2B0a2 = mY3jR4.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = mY3jR4.label;
        if (i12 == 0) {
            c10 = 0;
            ResultKt.throwOnFailure(objEszJ2B0a2);
            InstrumentData instrumentData9 = paymentBaseClass4.getInstrumentData();
            Objects.toString(instrumentData9 != null ? instrumentData9.getSelectedReceiverInstrument() : null);
            RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            mY3jR4.L$0 = this;
            mY3jR4.L$1 = paymentBaseClass4;
            str2 = str;
            mY3jR4.L$2 = str2;
            mY3jR4.Z$0 = z10;
            mY3jR4.label = 1;
            objEszJ2B0a2 = rfq3aa8.eszJ2B0a(paymentBaseClass4, mY3jR4);
            if (objEszJ2B0a2 != coroutine_suspended) {
                aAnYcst = this;
                z11 = z10;
            }
            return coroutine_suspended;
        }
        if (i12 == 1) {
            c10 = 0;
            boolean z14 = mY3jR4.Z$0;
            str2 = (String) mY3jR4.L$2;
            PaymentBaseClass paymentBaseClass5 = (PaymentBaseClass) mY3jR4.L$1;
            aAnYcst = (AAnYcst) mY3jR4.L$0;
            ResultKt.throwOnFailure(objEszJ2B0a2);
            z11 = z14;
            paymentBaseClass4 = paymentBaseClass5;
        } else {
            if (i12 == 2) {
                int i13 = mY3jR4.I$0;
                boolean z15 = mY3jR4.Z$0;
                str5 = (String) mY3jR4.L$9;
                String str9 = (String) mY3jR4.L$8;
                String str10 = (String) mY3jR4.L$7;
                String str11 = (String) mY3jR4.L$6;
                c10 = 0;
                net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo.MY3jR mY3jR5 = (net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo.MY3jR) mY3jR4.L$5;
                strUYRSwDm = (String) mY3jR4.L$4;
                PaymentBaseClass paymentBaseClass6 = (PaymentBaseClass) mY3jR4.L$3;
                mY3jR2 = (Te.MY3jR) mY3jR4.L$2;
                paymentBaseClass2 = (PaymentBaseClass) mY3jR4.L$1;
                AAnYcst aAnYcst7 = (AAnYcst) mY3jR4.L$0;
                ResultKt.throwOnFailure(objEszJ2B0a2);
                str4 = str9;
                str3 = str10;
                z12 = z15;
                r10 = mY3jR5;
                paymentBaseClassEszJ2B0a = paymentBaseClass6;
                name = str11;
                aAnYcst2 = aAnYcst7;
                i10 = i13;
                if (i10 != 0) {
                    c11 = 1;
                } else {
                    c11 = c10;
                }
                composeList = (ComposeList) objEszJ2B0a2;
                instrumentData2 = paymentBaseClassEszJ2B0a.getInstrumentData();
                if (instrumentData2 != null || (selectedReceiverInstrument3 = instrumentData2.getSelectedReceiverInstrument()) == null) {
                    bankLogoUrl = null;
                } else {
                    bankLogoUrl = selectedReceiverInstrument3.getBankLogoUrl();
                }
                if (!z12) {
                    if (mY3jR2 != null) {
                        strAXYSYCVY = mY3jR2.aXYSYCVY();
                    } else {
                        strAXYSYCVY = null;
                    }
                    if (strAXYSYCVY == null && strAXYSYCVY.length() != 0) {
                        composeList2 = composeList;
                        if (!StringsKt.equals(mY3jR2 != null ? mY3jR2.aXYSYCVY() : null, "0000", true)) {
                        }
                        str6 = null;
                        mY3jR4.L$0 = aAnYcst2;
                        mY3jR4.L$1 = paymentBaseClass2;
                        mY3jR4.L$2 = mY3jR2;
                        mY3jR4.L$3 = paymentBaseClassEszJ2B0a;
                        mY3jR4.L$4 = strUYRSwDm;
                        mY3jR4.L$5 = null;
                        mY3jR4.L$6 = null;
                        mY3jR4.L$7 = null;
                        mY3jR4.L$8 = null;
                        mY3jR4.L$9 = null;
                        mY3jR4.Z$0 = z12;
                        mY3jR4.label = 3;
                        String str12 = str5;
                        String str13 = name;
                        str7 = strUYRSwDm;
                        aAnYcst3 = aAnYcst2;
                        objEszJ2B0a = r10.eszJ2B0a(str13, str3, str4, c11, str12, composeList2, bankLogoUrl, str7, r16, mY3jR4);
                        if (objEszJ2B0a != coroutine_suspended) {
                            z13 = z12;
                            paymentBaseClass3 = paymentBaseClass2;
                            mY3jR3 = mY3jR2;
                            str8 = str7;
                            aAnYcst4 = aAnYcst3;
                        }
                        return coroutine_suspended;
                    }
                    c11 = c11;
                    composeList2 = composeList;
                    r16 = c10;
                    str6 = null;
                    mY3jR4.L$0 = aAnYcst2;
                    mY3jR4.L$1 = paymentBaseClass2;
                    mY3jR4.L$2 = mY3jR2;
                    mY3jR4.L$3 = paymentBaseClassEszJ2B0a;
                    mY3jR4.L$4 = strUYRSwDm;
                    mY3jR4.L$5 = null;
                    mY3jR4.L$6 = null;
                    mY3jR4.L$7 = null;
                    mY3jR4.L$8 = null;
                    mY3jR4.L$9 = null;
                    mY3jR4.Z$0 = z12;
                    mY3jR4.label = 3;
                    String str14 = str5;
                    String str15 = name;
                    str7 = strUYRSwDm;
                    aAnYcst3 = aAnYcst2;
                    objEszJ2B0a = r10.eszJ2B0a(str15, str3, str4, c11, str14, composeList2, bankLogoUrl, str7, r16, mY3jR4);
                    if (objEszJ2B0a != coroutine_suspended) {
                        z13 = z12;
                        paymentBaseClass3 = paymentBaseClass2;
                        mY3jR3 = mY3jR2;
                        str8 = str7;
                        aAnYcst4 = aAnYcst3;
                    }
                    return coroutine_suspended;
                }
                c11 = c11;
                composeList2 = composeList;
                r16 = 1;
                str6 = null;
                mY3jR4.L$0 = aAnYcst2;
                mY3jR4.L$1 = paymentBaseClass2;
                mY3jR4.L$2 = mY3jR2;
                mY3jR4.L$3 = paymentBaseClassEszJ2B0a;
                mY3jR4.L$4 = strUYRSwDm;
                mY3jR4.L$5 = null;
                mY3jR4.L$6 = null;
                mY3jR4.L$7 = null;
                mY3jR4.L$8 = null;
                mY3jR4.L$9 = null;
                mY3jR4.Z$0 = z12;
                mY3jR4.label = 3;
                String str16 = str5;
                String str17 = name;
                str7 = strUYRSwDm;
                aAnYcst3 = aAnYcst2;
                objEszJ2B0a = r10.eszJ2B0a(str17, str3, str4, c11, str16, composeList2, bankLogoUrl, str7, r16, mY3jR4);
                if (objEszJ2B0a != coroutine_suspended) {
                    z13 = z12;
                    paymentBaseClass3 = paymentBaseClass2;
                    mY3jR3 = mY3jR2;
                    str8 = str7;
                    aAnYcst4 = aAnYcst3;
                }
                return coroutine_suspended;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z16 = mY3jR4.Z$0;
            str8 = (String) mY3jR4.L$4;
            PaymentBaseClass paymentBaseClass7 = (PaymentBaseClass) mY3jR4.L$3;
            mY3jR3 = (Te.MY3jR) mY3jR4.L$2;
            paymentBaseClass3 = (PaymentBaseClass) mY3jR4.L$1;
            aAnYcst4 = (AAnYcst) mY3jR4.L$0;
            ResultKt.throwOnFailure(objEszJ2B0a2);
            z13 = z16;
            paymentBaseClassEszJ2B0a = paymentBaseClass7;
            str6 = null;
            c10 = 0;
            objEszJ2B0a = objEszJ2B0a2;
        }
        gyx10a = (Gyx10a) objEszJ2B0a;
        ?? mY3jR6 = new p713xf.MY3jR();
        receiverData2 = paymentBaseClassEszJ2B0a.getReceiverData();
        if (receiverData2 != null) {
            contactBookName = receiverData2.getContactBookName();
        } else {
            contactBookName = str6;
        }
        receiverData3 = paymentBaseClassEszJ2B0a.getReceiverData();
        if (receiverData3 != null) {
            name2 = receiverData3.getName();
        } else {
            name2 = str6;
        }
        receiverData4 = paymentBaseClassEszJ2B0a.getReceiverData();
        if (receiverData4 != null) {
            userVerifiedName = receiverData4.getUserVerifiedName();
        } else {
            userVerifiedName = str6;
        }
        receiverData5 = paymentBaseClassEszJ2B0a.getReceiverData();
        if (receiverData5 != null) {
            phoneNumber = receiverData5.getPhoneNumber();
        } else {
            phoneNumber = str6;
        }
        extraDataPlugin = paymentBaseClassEszJ2B0a.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        if (extraDataPlugin != null) {
            AreEqual = Intrinsics.areEqual(extraDataPlugin.isMobileNumberMasked(), Boxing.boxBoolean(true));
        } else {
            AreEqual = c10;
        }
        receiverData6 = paymentBaseClassEszJ2B0a.getReceiverData();
        if (receiverData6 != null) {
            imageURL = receiverData6.getImageURL();
        } else {
            imageURL = str6;
        }
        String strJbJcSKo = UhFXwfhx.pOWyalWZ.q1ORKN().jbJcSKo();
        paymentData = paymentBaseClassEszJ2B0a.getPaymentData();
        if (paymentData != null) {
            mcc = paymentData.getMcc();
        } else {
            mcc = str6;
        }
        instrumentData3 = paymentBaseClassEszJ2B0a.getInstrumentData();
        if (instrumentData3 != null) {
            receiverVPA = instrumentData3.getReceiverVPA();
        } else {
            receiverVPA = str6;
        }
        instrumentData4 = paymentBaseClassEszJ2B0a.getInstrumentData();
        if (instrumentData4 != null || (selectedReceiverInstrument5 = instrumentData4.getSelectedReceiverInstrument()) == null) {
            title = str6;
        } else {
            title = selectedReceiverInstrument5.getTitle();
        }
        if (z13) {
            r42 = 1;
        } else {
            if (mY3jR3 != null) {
                strAXYSYCVY2 = mY3jR3.aXYSYCVY();
            } else {
                strAXYSYCVY2 = str6;
            }
            if (strAXYSYCVY2 != null && strAXYSYCVY2.length() != 0) {
                if (mY3jR3 != null) {
                    strAXYSYCVY3 = mY3jR3.aXYSYCVY();
                } else {
                    strAXYSYCVY3 = str6;
                }
                if (!StringsKt.equals(strAXYSYCVY3, "0000", true)) {
                    r42 = 1;
                }
            }
            r42 = c10;
        }
        List listListOf = CollectionsKt.listOf(new xf.N1vNRFSd.MY3jR(NUIvmoc.ic_circle_tick));
        instrumentData5 = paymentBaseClassEszJ2B0a.getInstrumentData();
        if (instrumentData5 != null || (selectedReceiverInstrument4 = instrumentData5.getSelectedReceiverInstrument()) == null || (bankLogoUrl2 = selectedReceiverInstrument4.getBankLogoUrl()) == null) {
            aAnYcst5 = str6;
        } else {
            aAnYcst5 = new xf.N1vNRFSd.AAnYcst(bankLogoUrl2);
        }
        if (str8 != null) {
            aAnYcst6 = new xf.N1vNRFSd.AAnYcst(str8);
        } else {
            aAnYcst6 = str6;
        }
        ?? r11 = new p713xf.N1vNRFSd[2];
        r11[c10] = aAnYcst5;
        r11[1] = aAnYcst6;
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) r11);
        List listListOf2 = CollectionsKt.listOf(new xf.N1vNRFSd.MY3jR(NUIvmoc.contacts));
        extraDataPlugin2 = paymentBaseClassEszJ2B0a.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        if (extraDataPlugin2 != null) {
            AreEqual2 = Intrinsics.areEqual(extraDataPlugin2.isVpaEntered(), Boxing.boxBoolean(true));
        } else {
            AreEqual2 = c10;
        }
        instrumentData6 = paymentBaseClassEszJ2B0a.getInstrumentData();
        if (instrumentData6 == null && instrumentData6.oyaOvpOs()) {
            r47 = 1;
        } else {
            r47 = c10;
        }
        W7Cnq5 w7Cnq5EszJ2B0a = mY3jR6.eszJ2B0a(contactBookName, name2, userVerifiedName, phoneNumber, AreEqual, imageURL, strJbJcSKo, mcc, receiverVPA, title, r42, listListOf, listListOfNotNull, listListOf2, AreEqual2, r47);
        paymentData2 = paymentBaseClass3.getPaymentData();
        if (paymentData2 != null) {
            strOsx7Pl0E = gyx10a.osx7Pl0E();
            instrumentData7 = paymentBaseClass3.getInstrumentData();
            if (instrumentData7 != null) {
                receiverVPA2 = instrumentData7.getReceiverVPA();
            } else {
                receiverVPA2 = str6;
            }
            if (StringsKt.equals(strOsx7Pl0E, receiverVPA2, true)) {
                JQAVH jqavh = aAnYcst4.osx7Pl0E;
                int i14 = XR9Xco.money_transfer_upi_id_placeholder;
                instrumentData8 = paymentBaseClass3.getInstrumentData();
                if (instrumentData8 != null) {
                    receiverVPA3 = instrumentData8.getReceiverVPA();
                } else {
                    receiverVPA3 = str6;
                }
                strOsx7Pl0E2 = jqavh.eszJ2B0a(i14, receiverVPA3);
            } else {
                strOsx7Pl0E2 = gyx10a.osx7Pl0E();
            }
            paymentData2.fk0tr(strOsx7Pl0E2);
        }
        Objects.toString(gyx10a);
        Objects.toString(w7Cnq5EszJ2B0a);
        return new Pair(Gyx10a.aXYSYCVY(gyx10a, null, null, null, null, null, null, null, false, z13, str8, 255, null), w7Cnq5EszJ2B0a);
        Te.MY3jR mY3jR7 = (Te.MY3jR) objEszJ2B0a2;
        paymentBaseClassEszJ2B0a = aAnYcst.eLbhX59K.eszJ2B0a(paymentBaseClass4, mY3jR7);
        IntentPaymentModelClass intentPaymentModelClass = paymentBaseClassEszJ2B0a instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) paymentBaseClassEszJ2B0a : null;
        if ((intentPaymentModelClass != null ? intentPaymentModelClass.pwNLHN6() : null) != null) {
            InstrumentData instrumentData10 = paymentBaseClassEszJ2B0a.getInstrumentData();
            String receiverVPA4 = instrumentData10 != null ? instrumentData10.getReceiverVPA() : null;
            if (receiverVPA4 != null && !StringsKt.isBlank(receiverVPA4) && str2 != null && !StringsKt.isBlank(str2) && (instrumentData = paymentBaseClass4.getInstrumentData()) != null && (!instrumentData.oyaOvpOs()) && (receiverData = paymentBaseClassEszJ2B0a.getReceiverData()) != null) {
                receiverData.wtGiK9b(str2);
            }
        }
        InstrumentData instrumentData11 = paymentBaseClassEszJ2B0a.getInstrumentData();
        String ifsc = (instrumentData11 == null || (selectedReceiverInstrument2 = instrumentData11.getSelectedReceiverInstrument()) == null) ? null : selectedReceiverInstrument2.getIfsc();
        strUYRSwDm = (UhFXwfhx.pOWyalWZ.q1ORKN().jm5yZfKh(ifsc) || ifsc == null) ? null : net.one97.paytm.pluginupi.common.utils.Gyx10a.uYRSwDm(aAnYcst.eszJ2B0a, ifsc);
        net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo.MY3jR mY3jR8 = aAnYcst.zDWsfFRp;
        ReceiverData receiverData7 = paymentBaseClassEszJ2B0a.getReceiverData();
        name = receiverData7 != null ? receiverData7.getName() : null;
        ReceiverData receiverData8 = paymentBaseClassEszJ2B0a.getReceiverData();
        String userVerifiedName2 = receiverData8 != null ? receiverData8.getUserVerifiedName() : null;
        ReceiverData receiverData9 = paymentBaseClassEszJ2B0a.getReceiverData();
        String subHeaderFromApi = receiverData9 != null ? receiverData9.getSubHeaderFromApi() : null;
        ExtraDataPlugin extraDataPlugin3 = paymentBaseClassEszJ2B0a.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        ?? AreEqual3 = extraDataPlugin3 != null ? Intrinsics.areEqual(extraDataPlugin3.isMobileNumberMasked(), Boxing.boxBoolean(true)) : c10;
        InstrumentData instrumentData12 = paymentBaseClassEszJ2B0a.getInstrumentData();
        String title2 = (instrumentData12 == null || (selectedReceiverInstrument = instrumentData12.getSelectedReceiverInstrument()) == null) ? null : selectedReceiverInstrument.getTitle();
        LNd998w lNd998w = aAnYcst.ivfTYNl;
        ReceiverData receiverData10 = paymentBaseClassEszJ2B0a.getReceiverData();
        String imageURL2 = receiverData10 != null ? receiverData10.getImageURL() : null;
        InstrumentData instrumentData13 = paymentBaseClassEszJ2B0a.getInstrumentData();
        String receiverVPA5 = instrumentData13 != null ? instrumentData13.getReceiverVPA() : null;
        PaymentData paymentData3 = paymentBaseClassEszJ2B0a.getPaymentData();
        String mcc2 = paymentData3 != null ? paymentData3.getMcc() : null;
        mY3jR4.L$0 = aAnYcst;
        mY3jR4.L$1 = paymentBaseClass4;
        mY3jR4.L$2 = mY3jR7;
        mY3jR4.L$3 = paymentBaseClassEszJ2B0a;
        mY3jR4.L$4 = strUYRSwDm;
        mY3jR4.L$5 = mY3jR8;
        mY3jR4.L$6 = name;
        mY3jR4.L$7 = userVerifiedName2;
        mY3jR4.L$8 = subHeaderFromApi;
        mY3jR4.L$9 = title2;
        mY3jR4.Z$0 = z11;
        mY3jR4.I$0 = AreEqual3;
        mY3jR4.label = 2;
        String str18 = imageURL2;
        String str19 = subHeaderFromApi;
        String str20 = receiverVPA5;
        ?? r20 = AreEqual3;
        String str21 = mcc2;
        String str22 = title2;
        String str23 = userVerifiedName2;
        Object objEszJ2B0a3 = lNd998w.eszJ2B0a(str18, str20, str21, z11, mY3jR4);
        if (objEszJ2B0a3 != coroutine_suspended) {
            str3 = str23;
            z12 = z11;
            str4 = str19;
            str5 = str22;
            aAnYcst2 = aAnYcst;
            mY3jR2 = mY3jR7;
            objEszJ2B0a2 = objEszJ2B0a3;
            r10 = mY3jR8;
            paymentBaseClass2 = paymentBaseClass4;
            i10 = r20 == true ? 1 : 0;
            if (i10 != 0) {
                c11 = 1;
            } else {
                c11 = c10;
            }
            composeList = (ComposeList) objEszJ2B0a2;
            instrumentData2 = paymentBaseClassEszJ2B0a.getInstrumentData();
            if (instrumentData2 != null) {
                bankLogoUrl = null;
            } else {
                bankLogoUrl = null;
            }
            if (!z12) {
                if (mY3jR2 != null) {
                    strAXYSYCVY = mY3jR2.aXYSYCVY();
                } else {
                    strAXYSYCVY = null;
                }
                if (strAXYSYCVY == null) {
                    c11 = c11;
                    composeList2 = composeList;
                } else {
                    c11 = c11;
                    composeList2 = composeList;
                }
                r16 = c10;
                str6 = null;
                mY3jR4.L$0 = aAnYcst2;
                mY3jR4.L$1 = paymentBaseClass2;
                mY3jR4.L$2 = mY3jR2;
                mY3jR4.L$3 = paymentBaseClassEszJ2B0a;
                mY3jR4.L$4 = strUYRSwDm;
                mY3jR4.L$5 = null;
                mY3jR4.L$6 = null;
                mY3jR4.L$7 = null;
                mY3jR4.L$8 = null;
                mY3jR4.L$9 = null;
                mY3jR4.Z$0 = z12;
                mY3jR4.label = 3;
                String str110 = str5;
                String str111 = name;
                str7 = strUYRSwDm;
                aAnYcst3 = aAnYcst2;
                objEszJ2B0a = r10.eszJ2B0a(str111, str3, str4, c11, str110, composeList2, bankLogoUrl, str7, r16, mY3jR4);
                if (objEszJ2B0a != coroutine_suspended) {
                    z13 = z12;
                    paymentBaseClass3 = paymentBaseClass2;
                    mY3jR3 = mY3jR2;
                    str8 = str7;
                    aAnYcst4 = aAnYcst3;
                    gyx10a = (Gyx10a) objEszJ2B0a;
                    ?? mY3jR9 = new p713xf.MY3jR();
                    receiverData2 = paymentBaseClassEszJ2B0a.getReceiverData();
                    if (receiverData2 != null) {
                        contactBookName = receiverData2.getContactBookName();
                    } else {
                        contactBookName = str6;
                    }
                    receiverData3 = paymentBaseClassEszJ2B0a.getReceiverData();
                    if (receiverData3 != null) {
                        name2 = receiverData3.getName();
                    } else {
                        name2 = str6;
                    }
                    receiverData4 = paymentBaseClassEszJ2B0a.getReceiverData();
                    if (receiverData4 != null) {
                        userVerifiedName = receiverData4.getUserVerifiedName();
                    } else {
                        userVerifiedName = str6;
                    }
                    receiverData5 = paymentBaseClassEszJ2B0a.getReceiverData();
                    if (receiverData5 != null) {
                        phoneNumber = receiverData5.getPhoneNumber();
                    } else {
                        phoneNumber = str6;
                    }
                    extraDataPlugin = paymentBaseClassEszJ2B0a.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                    if (extraDataPlugin != null) {
                        AreEqual = Intrinsics.areEqual(extraDataPlugin.isMobileNumberMasked(), Boxing.boxBoolean(true));
                    } else {
                        AreEqual = c10;
                    }
                    receiverData6 = paymentBaseClassEszJ2B0a.getReceiverData();
                    if (receiverData6 != null) {
                        imageURL = receiverData6.getImageURL();
                    } else {
                        imageURL = str6;
                    }
                    String strJbJcSKo2 = UhFXwfhx.pOWyalWZ.q1ORKN().jbJcSKo();
                    paymentData = paymentBaseClassEszJ2B0a.getPaymentData();
                    if (paymentData != null) {
                        mcc = paymentData.getMcc();
                    } else {
                        mcc = str6;
                    }
                    instrumentData3 = paymentBaseClassEszJ2B0a.getInstrumentData();
                    if (instrumentData3 != null) {
                        receiverVPA = instrumentData3.getReceiverVPA();
                    } else {
                        receiverVPA = str6;
                    }
                    instrumentData4 = paymentBaseClassEszJ2B0a.getInstrumentData();
                    if (instrumentData4 != null) {
                        title = str6;
                    } else {
                        title = str6;
                    }
                    if (z13) {
                        r42 = 1;
                    } else {
                        if (mY3jR3 != null) {
                            strAXYSYCVY2 = mY3jR3.aXYSYCVY();
                        } else {
                            strAXYSYCVY2 = str6;
                        }
                        if (strAXYSYCVY2 != null) {
                            if (mY3jR3 != null) {
                                strAXYSYCVY3 = mY3jR3.aXYSYCVY();
                            } else {
                                strAXYSYCVY3 = str6;
                            }
                            if (!StringsKt.equals(strAXYSYCVY3, "0000", true)) {
                                r42 = 1;
                            }
                        }
                        r42 = c10;
                    }
                    List listListOf3 = CollectionsKt.listOf(new xf.N1vNRFSd.MY3jR(NUIvmoc.ic_circle_tick));
                    instrumentData5 = paymentBaseClassEszJ2B0a.getInstrumentData();
                    if (instrumentData5 != null) {
                        aAnYcst5 = str6;
                    } else {
                        aAnYcst5 = str6;
                    }
                    if (str8 != null) {
                        aAnYcst6 = new xf.N1vNRFSd.AAnYcst(str8);
                    } else {
                        aAnYcst6 = str6;
                    }
                    ?? r12 = new p713xf.N1vNRFSd[2];
                    r12[c10] = aAnYcst5;
                    r12[1] = aAnYcst6;
                    List listListOfNotNull2 = CollectionsKt.listOfNotNull((Object[]) r12);
                    List listListOf4 = CollectionsKt.listOf(new xf.N1vNRFSd.MY3jR(NUIvmoc.contacts));
                    extraDataPlugin2 = paymentBaseClassEszJ2B0a.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                    if (extraDataPlugin2 != null) {
                        AreEqual2 = Intrinsics.areEqual(extraDataPlugin2.isVpaEntered(), Boxing.boxBoolean(true));
                    } else {
                        AreEqual2 = c10;
                    }
                    instrumentData6 = paymentBaseClassEszJ2B0a.getInstrumentData();
                    if (instrumentData6 == null) {
                        r47 = c10;
                    } else {
                        r47 = c10;
                    }
                    W7Cnq5 w7Cnq5EszJ2B0a2 = mY3jR9.eszJ2B0a(contactBookName, name2, userVerifiedName, phoneNumber, AreEqual, imageURL, strJbJcSKo2, mcc, receiverVPA, title, r42, listListOf3, listListOfNotNull2, listListOf4, AreEqual2, r47);
                    paymentData2 = paymentBaseClass3.getPaymentData();
                    if (paymentData2 != null) {
                        strOsx7Pl0E = gyx10a.osx7Pl0E();
                        instrumentData7 = paymentBaseClass3.getInstrumentData();
                        if (instrumentData7 != null) {
                            receiverVPA2 = instrumentData7.getReceiverVPA();
                        } else {
                            receiverVPA2 = str6;
                        }
                        if (StringsKt.equals(strOsx7Pl0E, receiverVPA2, true)) {
                            JQAVH jqavh2 = aAnYcst4.osx7Pl0E;
                            int i15 = XR9Xco.money_transfer_upi_id_placeholder;
                            instrumentData8 = paymentBaseClass3.getInstrumentData();
                            if (instrumentData8 != null) {
                                receiverVPA3 = instrumentData8.getReceiverVPA();
                            } else {
                                receiverVPA3 = str6;
                            }
                            strOsx7Pl0E2 = jqavh2.eszJ2B0a(i15, receiverVPA3);
                        } else {
                            strOsx7Pl0E2 = gyx10a.osx7Pl0E();
                        }
                        paymentData2.fk0tr(strOsx7Pl0E2);
                    }
                    Objects.toString(gyx10a);
                    Objects.toString(w7Cnq5EszJ2B0a2);
                    return new Pair(Gyx10a.aXYSYCVY(gyx10a, null, null, null, null, null, null, null, false, z13, str8, 255, null), w7Cnq5EszJ2B0a2);
                }
            } else {
                c11 = c11;
                composeList2 = composeList;
            }
            r16 = 1;
            str6 = null;
            mY3jR4.L$0 = aAnYcst2;
            mY3jR4.L$1 = paymentBaseClass2;
            mY3jR4.L$2 = mY3jR2;
            mY3jR4.L$3 = paymentBaseClassEszJ2B0a;
            mY3jR4.L$4 = strUYRSwDm;
            mY3jR4.L$5 = null;
            mY3jR4.L$6 = null;
            mY3jR4.L$7 = null;
            mY3jR4.L$8 = null;
            mY3jR4.L$9 = null;
            mY3jR4.Z$0 = z12;
            mY3jR4.label = 3;
            String str112 = str5;
            String str113 = name;
            str7 = strUYRSwDm;
            aAnYcst3 = aAnYcst2;
            objEszJ2B0a = r10.eszJ2B0a(str113, str3, str4, c11, str112, composeList2, bankLogoUrl, str7, r16, mY3jR4);
            if (objEszJ2B0a != coroutine_suspended) {
                z13 = z12;
                paymentBaseClass3 = paymentBaseClass2;
                mY3jR3 = mY3jR2;
                str8 = str7;
                aAnYcst4 = aAnYcst3;
                gyx10a = (Gyx10a) objEszJ2B0a;
                ?? mY3jR10 = new p713xf.MY3jR();
                receiverData2 = paymentBaseClassEszJ2B0a.getReceiverData();
                if (receiverData2 != null) {
                    contactBookName = receiverData2.getContactBookName();
                } else {
                    contactBookName = str6;
                }
                receiverData3 = paymentBaseClassEszJ2B0a.getReceiverData();
                if (receiverData3 != null) {
                    name2 = receiverData3.getName();
                } else {
                    name2 = str6;
                }
                receiverData4 = paymentBaseClassEszJ2B0a.getReceiverData();
                if (receiverData4 != null) {
                    userVerifiedName = receiverData4.getUserVerifiedName();
                } else {
                    userVerifiedName = str6;
                }
                receiverData5 = paymentBaseClassEszJ2B0a.getReceiverData();
                if (receiverData5 != null) {
                    phoneNumber = receiverData5.getPhoneNumber();
                } else {
                    phoneNumber = str6;
                }
                extraDataPlugin = paymentBaseClassEszJ2B0a.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                if (extraDataPlugin != null) {
                    AreEqual = Intrinsics.areEqual(extraDataPlugin.isMobileNumberMasked(), Boxing.boxBoolean(true));
                } else {
                    AreEqual = c10;
                }
                receiverData6 = paymentBaseClassEszJ2B0a.getReceiverData();
                if (receiverData6 != null) {
                    imageURL = receiverData6.getImageURL();
                } else {
                    imageURL = str6;
                }
                String strJbJcSKo3 = UhFXwfhx.pOWyalWZ.q1ORKN().jbJcSKo();
                paymentData = paymentBaseClassEszJ2B0a.getPaymentData();
                if (paymentData != null) {
                    mcc = paymentData.getMcc();
                } else {
                    mcc = str6;
                }
                instrumentData3 = paymentBaseClassEszJ2B0a.getInstrumentData();
                if (instrumentData3 != null) {
                    receiverVPA = instrumentData3.getReceiverVPA();
                } else {
                    receiverVPA = str6;
                }
                instrumentData4 = paymentBaseClassEszJ2B0a.getInstrumentData();
                if (instrumentData4 != null) {
                    title = str6;
                } else {
                    title = str6;
                }
                if (z13) {
                    r42 = 1;
                } else {
                    if (mY3jR3 != null) {
                        strAXYSYCVY2 = mY3jR3.aXYSYCVY();
                    } else {
                        strAXYSYCVY2 = str6;
                    }
                    if (strAXYSYCVY2 != null) {
                        if (mY3jR3 != null) {
                            strAXYSYCVY3 = mY3jR3.aXYSYCVY();
                        } else {
                            strAXYSYCVY3 = str6;
                        }
                        if (!StringsKt.equals(strAXYSYCVY3, "0000", true)) {
                            r42 = 1;
                        }
                    }
                    r42 = c10;
                }
                List listListOf5 = CollectionsKt.listOf(new xf.N1vNRFSd.MY3jR(NUIvmoc.ic_circle_tick));
                instrumentData5 = paymentBaseClassEszJ2B0a.getInstrumentData();
                if (instrumentData5 != null) {
                    aAnYcst5 = str6;
                } else {
                    aAnYcst5 = str6;
                }
                if (str8 != null) {
                    aAnYcst6 = new xf.N1vNRFSd.AAnYcst(str8);
                } else {
                    aAnYcst6 = str6;
                }
                ?? r13 = new p713xf.N1vNRFSd[2];
                r13[c10] = aAnYcst5;
                r13[1] = aAnYcst6;
                List listListOfNotNull3 = CollectionsKt.listOfNotNull((Object[]) r13);
                List listListOf6 = CollectionsKt.listOf(new xf.N1vNRFSd.MY3jR(NUIvmoc.contacts));
                extraDataPlugin2 = paymentBaseClassEszJ2B0a.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                if (extraDataPlugin2 != null) {
                    AreEqual2 = Intrinsics.areEqual(extraDataPlugin2.isVpaEntered(), Boxing.boxBoolean(true));
                } else {
                    AreEqual2 = c10;
                }
                instrumentData6 = paymentBaseClassEszJ2B0a.getInstrumentData();
                if (instrumentData6 == null) {
                    r47 = c10;
                } else {
                    r47 = c10;
                }
                W7Cnq5 w7Cnq5EszJ2B0a3 = mY3jR10.eszJ2B0a(contactBookName, name2, userVerifiedName, phoneNumber, AreEqual, imageURL, strJbJcSKo3, mcc, receiverVPA, title, r42, listListOf5, listListOfNotNull3, listListOf6, AreEqual2, r47);
                paymentData2 = paymentBaseClass3.getPaymentData();
                if (paymentData2 != null) {
                    strOsx7Pl0E = gyx10a.osx7Pl0E();
                    instrumentData7 = paymentBaseClass3.getInstrumentData();
                    if (instrumentData7 != null) {
                        receiverVPA2 = instrumentData7.getReceiverVPA();
                    } else {
                        receiverVPA2 = str6;
                    }
                    if (StringsKt.equals(strOsx7Pl0E, receiverVPA2, true)) {
                        JQAVH jqavh3 = aAnYcst4.osx7Pl0E;
                        int i16 = XR9Xco.money_transfer_upi_id_placeholder;
                        instrumentData8 = paymentBaseClass3.getInstrumentData();
                        if (instrumentData8 != null) {
                            receiverVPA3 = instrumentData8.getReceiverVPA();
                        } else {
                            receiverVPA3 = str6;
                        }
                        strOsx7Pl0E2 = jqavh3.eszJ2B0a(i16, receiverVPA3);
                    } else {
                        strOsx7Pl0E2 = gyx10a.osx7Pl0E();
                    }
                    paymentData2.fk0tr(strOsx7Pl0E2);
                }
                Objects.toString(gyx10a);
                Objects.toString(w7Cnq5EszJ2B0a3);
                return new Pair(Gyx10a.aXYSYCVY(gyx10a, null, null, null, null, null, null, null, false, z13, str8, 255, null), w7Cnq5EszJ2B0a3);
            }
        }
        return coroutine_suspended;
    }
}
