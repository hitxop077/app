package net.one97.paytm.smssdk.fraud.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import p423nn.FraudSms;
import p482pn.JmXmcSi;
import p482pn.SmsRegex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final String aXYSYCVY = "FraudSmsProcessor";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        long J$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.eLbhX59K(null, 0L, 0L, null, null, null, this);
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
            return LNd998w.this.eszJ2B0a(null, null, null, null, null, null, this);
        }
    }

    public final List aXYSYCVY(Context context, Cursor cursor, SmsRegex smsRegex, p452on.MY3jR mY3jR) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (cursor != null && cursor.moveToNext()) {
            String string = cursor.getString(cursor.getColumnIndex("_id"));
            String string2 = cursor.getString(cursor.getColumnIndex("address"));
            p512qn.AAnYcst aAnYcst = p512qn.AAnYcst.eszJ2B0a;
            Intrinsics.checkNotNull(string2);
            String senderRegex = smsRegex.getSenderRegex();
            if (senderRegex == null) {
                senderRegex = "";
            }
            if (aAnYcst.eszJ2B0a(string2, senderRegex, false) && JQAVH.eszJ2B0a.oyaOvpOs().getContactName(context, string2) == null) {
                String string3 = cursor.getString(cursor.getColumnIndex(ScanNPayPaymentsConstants.BODY));
                Intrinsics.checkNotNull(string3);
                String bodyRegex = smsRegex.getBodyRegex();
                if (aAnYcst.eszJ2B0a(string3, bodyRegex != null ? bodyRegex : "", false)) {
                    String string4 = cursor.getString(cursor.getColumnIndex("date"));
                    Intrinsics.checkNotNull(string4);
                    long j10 = Long.parseLong(string4);
                    Intrinsics.checkNotNull(string);
                    arrayList.add(new FraudSms(null, string, string2, string3, j10, 1, null));
                }
            }
            i10++;
        }
        if (i10 > 0 && (mY3jR == p452on.MY3jR.HOME_SETTLE || mY3jR == p452on.MY3jR.SECURITY_CENTER)) {
            JQAVH.eszJ2B0a.oyaOvpOs().sendPulseEvent(N1vNRFSd.eszJ2B0a.aXYSYCVY(mY3jR, i10));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object eLbhX59K(Context context, long j10, long j11, SmsRegex smsRegex, p452on.MY3jR mY3jR, Function3 function3, Continuation continuation) {
        AAnYcst aAnYcst;
        long timeInMillis;
        long j12;
        Object obj;
        LNd998w lNd998w;
        Context context2;
        p452on.MY3jR mY3jR2;
        Cursor cursor;
        Function3 function4;
        long j13;
        long j14;
        Integer num;
        Cursor cursor2;
        p452on.MY3jR mY3jR3;
        List list;
        long j15;
        long j16;
        JmXmcSi jmXmcSi;
        long j17 = j10;
        long j18 = j11;
        SmsRegex smsRegex2 = smsRegex;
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
        AAnYcst aAnYcst2 = aAnYcst;
        Object obj2 = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 != 0) {
            if (i11 == 1) {
                long j19 = aAnYcst2.J$2;
                long j20 = aAnYcst2.J$1;
                j17 = aAnYcst2.J$0;
                cursor = (Cursor) aAnYcst2.L$5;
                Function3 function5 = (Function3) aAnYcst2.L$4;
                p452on.MY3jR mY3jR4 = (p452on.MY3jR) aAnYcst2.L$3;
                smsRegex2 = (SmsRegex) aAnYcst2.L$2;
                context2 = (Context) aAnYcst2.L$1;
                obj = obj2;
                LNd998w lNd998w2 = (LNd998w) aAnYcst2.L$0;
                ResultKt.throwOnFailure(obj);
                mY3jR2 = mY3jR4;
                j12 = j19;
                lNd998w = lNd998w2;
                function4 = function5;
                j18 = j20;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j15 = aAnYcst2.J$3;
                j16 = aAnYcst2.J$2;
                j14 = aAnYcst2.J$1;
                j13 = aAnYcst2.J$0;
                list = (List) aAnYcst2.L$3;
                num = (Integer) aAnYcst2.L$2;
                cursor2 = (Cursor) aAnYcst2.L$1;
                mY3jR3 = (p452on.MY3jR) aAnYcst2.L$0;
                ResultKt.throwOnFailure(obj2);
            }
            if (cursor2 != null) {
                cursor2.close();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j21 = jCurrentTimeMillis - j16;
            jmXmcSi = new JmXmcSi(j21, SmsSdkUtils.eszJ2B0a.uYRSwDm(), (int) j21, list.size(), null, null, null, null, Boxing.boxLong(j15 - j16), Boxing.boxLong(jCurrentTimeMillis - j15), Boxing.boxLong(j14), "sms-fraud-scan", Boxing.boxLong(j13), mY3jR3.name(), null, null, null, null, null, null, null, 2081008, null);
            if (num != null) {
                jmXmcSi.setApiStatusCode(num);
                jmXmcSi.setApiErrorMessage("BROADCAST_SMS_READ_ERROR");
            }
            JQAVH.eszJ2B0a.oyaOvpOs().pushEvent(jmXmcSi);
            return list;
        }
        ResultKt.throwOnFailure(obj2);
        Uri uri = Uri.parse("content://sms/inbox");
        if (smsRegex2 == null) {
            return CollectionsKt.emptyList();
        }
        if (j17 == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(14, (int) (-j18));
            timeInMillis = calendar.getTimeInMillis();
        } else {
            timeInMillis = j17;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String str = "date > " + timeInMillis + " ";
        String[] strArr = {"address", ScanNPayPaymentsConstants.BODY, "date", "_id"};
        Cursor cursorQuery = context.getContentResolver().query(uri, strArr, str, null, "date ASC LIMIT 1000");
        if (cursorQuery != null) {
            Boxing.boxInt(cursorQuery.getCount());
        }
        Intrinsics.checkNotNull(uri);
        aAnYcst2.L$0 = this;
        aAnYcst2.L$1 = context;
        aAnYcst2.L$2 = smsRegex2;
        aAnYcst2.L$3 = mY3jR;
        aAnYcst2.L$4 = function3;
        aAnYcst2.L$5 = cursorQuery;
        aAnYcst2.J$0 = j17;
        aAnYcst2.J$1 = j18;
        aAnYcst2.J$2 = jCurrentTimeMillis2;
        aAnYcst2.label = 1;
        Object objEszJ2B0a = eszJ2B0a(cursorQuery, mY3jR, context, uri, strArr, str, aAnYcst2);
        if (objEszJ2B0a != coroutine_suspended) {
            j12 = jCurrentTimeMillis2;
            obj = objEszJ2B0a;
            lNd998w = this;
            context2 = context;
            mY3jR2 = mY3jR;
            cursor = cursorQuery;
            function4 = function3;
        }
        return coroutine_suspended;
        long j22 = j12;
        Pair pair = (Pair) obj;
        Integer num2 = (Integer) pair.component1();
        Cursor cursor3 = (Cursor) pair.component2();
        if (cursor3 != null) {
            if (cursor != null) {
                cursor.close();
            }
            cursor = cursor3;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        List listAXYSYCVY = lNd998w.aXYSYCVY(context2, cursor, smsRegex2, mY3jR2);
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (cursor != null && cursor.getCount() > 0) {
            cursor.moveToLast();
            String string = cursor.getString(cursor.getColumnIndex("date"));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            jCurrentTimeMillis4 = Long.parseLong(string);
        }
        Long lBoxLong = Boxing.boxLong(jCurrentTimeMillis4);
        aAnYcst2.L$0 = mY3jR2;
        aAnYcst2.L$1 = cursor;
        aAnYcst2.L$2 = num2;
        aAnYcst2.L$3 = listAXYSYCVY;
        aAnYcst2.L$4 = null;
        aAnYcst2.L$5 = null;
        aAnYcst2.J$0 = j17;
        aAnYcst2.J$1 = j18;
        aAnYcst2.J$2 = j22;
        aAnYcst2.J$3 = jCurrentTimeMillis3;
        p452on.MY3jR mY3jR5 = mY3jR2;
        aAnYcst2.label = 2;
        if (function4.invoke(listAXYSYCVY, lBoxLong, aAnYcst2) != coroutine_suspended) {
            long j23 = j18;
            j13 = j17;
            j14 = j23;
            num = num2;
            cursor2 = cursor;
            mY3jR3 = mY3jR5;
            list = listAXYSYCVY;
            j15 = jCurrentTimeMillis3;
            j16 = j22;
            if (cursor2 != null) {
                cursor2.close();
            }
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            long j24 = jCurrentTimeMillis5 - j16;
            jmXmcSi = new JmXmcSi(j24, SmsSdkUtils.eszJ2B0a.uYRSwDm(), (int) j24, list.size(), null, null, null, null, Boxing.boxLong(j15 - j16), Boxing.boxLong(jCurrentTimeMillis5 - j15), Boxing.boxLong(j14), "sms-fraud-scan", Boxing.boxLong(j13), mY3jR3.name(), null, null, null, null, null, null, null, 2081008, null);
            if (num != null) {
                jmXmcSi.setApiStatusCode(num);
                jmXmcSi.setApiErrorMessage("BROADCAST_SMS_READ_ERROR");
            }
            JQAVH.eszJ2B0a.oyaOvpOs().pushEvent(jmXmcSi);
            return list;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(Cursor cursor, p452on.MY3jR mY3jR, Context context, Uri uri, String[] strArr, String str, Continuation continuation) {
        MY3jR mY3jR2;
        LNd998w lNd998w;
        if (continuation instanceof MY3jR) {
            mY3jR2 = (MY3jR) continuation;
            int i10 = mY3jR2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR2.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR2 = new MY3jR(continuation);
            }
        } else {
            mY3jR2 = new MY3jR(continuation);
        }
        Object obj = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (mY3jR != p452on.MY3jR.BROADCAST_RECEIVER || cursor == null || cursor.getCount() != 0) {
                return new Pair(null, null);
            }
            long jOsx7Pl0E = RFQ3AA8.eszJ2B0a.osx7Pl0E("sms_read_delay", 500L, net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a.oZ7qYn().qLLw0g());
            mY3jR2.L$0 = this;
            mY3jR2.L$1 = context;
            mY3jR2.L$2 = uri;
            mY3jR2.L$3 = strArr;
            mY3jR2.L$4 = str;
            mY3jR2.label = 1;
            if (VX4rr.aXYSYCVY(jOsx7Pl0E, mY3jR2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            lNd998w = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) mY3jR2.L$4;
            strArr = (String[]) mY3jR2.L$3;
            uri = (Uri) mY3jR2.L$2;
            context = (Context) mY3jR2.L$1;
            lNd998w = (LNd998w) mY3jR2.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return lNd998w.zDWsfFRp(context, uri, strArr, str);
    }

    public final Pair zDWsfFRp(Context context, Uri SMS_INBOX, String[] projection, String filter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(SMS_INBOX, "SMS_INBOX");
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Cursor cursorQuery = context.getContentResolver().query(SMS_INBOX, projection, filter, null, "date ASC LIMIT 1000");
        if (cursorQuery != null) {
            cursorQuery.getCount();
        }
        return (cursorQuery == null || cursorQuery.getCount() <= 0) ? new Pair(529631, null) : new Pair(529632, cursorQuery);
    }
}
