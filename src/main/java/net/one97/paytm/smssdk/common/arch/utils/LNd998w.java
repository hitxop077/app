package net.one97.paytm.smssdk.common.arch.utils;

import Ac.HicDZW;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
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
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import p482pn.Payload;
import p482pn.SmsReceiverData;
import p482pn.SmsRegexV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final String aXYSYCVY = "SmsDbReader";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final p086cn.AAnYcst eszJ2B0a;

        public AAnYcst(p086cn.AAnYcst range, String filter, String sortOrder) {
            Intrinsics.checkNotNullParameter(range, "range");
            Intrinsics.checkNotNullParameter(filter, "filter");
            Intrinsics.checkNotNullParameter(sortOrder, "sortOrder");
            this.eszJ2B0a = range;
            this.aXYSYCVY = filter;
            this.eLbhX59K = sortOrder;
        }

        public final p086cn.AAnYcst aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "DbQuery(range=" + this.eszJ2B0a + ", filter=" + this.aXYSYCVY + ", sortOrder=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.arch.utils.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2022MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ Cursor $cursor;
            final /* synthetic */ p086cn.LNd998w $smsTaskAnalytics;
            int I$0;
            long J$0;
            long J$1;
            long J$2;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2022MY3jR(Cursor cursor, Context context, p086cn.LNd998w lNd998w, Continuation<? super C2022MY3jR> continuation) {
                super(2, continuation);
                this.$cursor = cursor;
                this.$context = context;
                this.$smsTaskAnalytics = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C2022MY3jR c2022MY3jR = new C2022MY3jR(this.$cursor, this.$context, this.$smsTaskAnalytics, continuation);
                c2022MY3jR.L$0 = obj;
                return c2022MY3jR;
            }

            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00f1 -> B:26:0x00f4). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                long j10;
                JQAVH jqavh;
                int subscriberId;
                String str;
                long jCurrentTimeMillis;
                Cursor cursor;
                String receiverNumber;
                long jCurrentTimeMillis2;
                String receiverOperator;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    JQAVH jqavh2 = (JQAVH) this.L$0;
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    net.one97.paytm.smssdk.JQAVH jqavh3 = net.one97.paytm.smssdk.JQAVH.eszJ2B0a;
                    String phoneNo = jqavh3.oyaOvpOs().getPhoneNo();
                    j10 = 0;
                    jqavh = jqavh2;
                    subscriberId = jqavh3.oyaOvpOs().getSubscriberId();
                    str = phoneNo;
                    jCurrentTimeMillis = jCurrentTimeMillis3;
                    cursor = this.$cursor;
                    if (cursor != null || !cursor.moveToNext()) {
                        this.$smsTaskAnalytics.rtsRj(j10 + (System.currentTimeMillis() - jCurrentTimeMillis));
                        return Unit.INSTANCE;
                    }
                    Cursor cursor2 = this.$cursor;
                    String string = cursor2.getString(cursor2.getColumnIndex("_id"));
                    Cursor cursor3 = this.$cursor;
                    String string2 = cursor3.getString(cursor3.getColumnIndex("address"));
                    Cursor cursor4 = this.$cursor;
                    int i11 = cursor4.getInt(cursor4.getColumnIndex("sub_id"));
                    Cursor cursor5 = this.$cursor;
                    String string3 = cursor5.getString(cursor5.getColumnIndex(ScanNPayPaymentsConstants.BODY));
                    Cursor cursor6 = this.$cursor;
                    String string4 = cursor6.getString(cursor6.getColumnIndex("date"));
                    SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
                    SmsReceiverData smsReceiverDataN84TFkA9 = companion.n84TFkA9(this.$context, i11, str, subscriberId);
                    Intrinsics.checkNotNull(string);
                    Intrinsics.checkNotNull(string3);
                    Intrinsics.checkNotNull(string4);
                    long j11 = Long.parseLong(string4);
                    Intrinsics.checkNotNull(string2);
                    String str2 = "";
                    if (smsReceiverDataN84TFkA9 == null || (receiverNumber = smsReceiverDataN84TFkA9.getReceiverNumber()) == null) {
                        receiverNumber = "";
                    }
                    if (smsReceiverDataN84TFkA9 != null && (receiverOperator = smsReceiverDataN84TFkA9.getReceiverOperator()) != null) {
                        str2 = receiverOperator;
                    }
                    Payload payload = new Payload(string, string3, j11, string2, receiverNumber, str2, 0, companion.rjljd6i());
                    jCurrentTimeMillis2 = System.currentTimeMillis();
                    String unused = LNd998w.aXYSYCVY;
                    String.valueOf(payload);
                    this.L$0 = jqavh;
                    this.L$1 = str;
                    this.J$0 = j10;
                    this.J$1 = jCurrentTimeMillis;
                    this.I$0 = subscriberId;
                    this.J$2 = jCurrentTimeMillis2;
                    this.label = 1;
                    if (jqavh.emit(payload, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jCurrentTimeMillis2 = this.J$2;
                    subscriberId = this.I$0;
                    jCurrentTimeMillis = this.J$1;
                    j10 = this.J$0;
                    str = (String) this.L$1;
                    jqavh = (JQAVH) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                j10 += jCurrentTimeMillis2 - jCurrentTimeMillis;
                jCurrentTimeMillis = System.currentTimeMillis();
                cursor = this.$cursor;
                if (cursor != null) {
                }
                this.$smsTaskAnalytics.rtsRj(j10 + (System.currentTimeMillis() - jCurrentTimeMillis));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
                return ((C2022MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final CharSequence aXYSYCVY(String str, String str2, String it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return str + " COLLATE NOCASE " + str2 + " ?";
        }

        public final String dUI84() {
            return "(LENGTH(address) < 9 OR address GLOB '*[^0-9]*') AND (address NOT GLOB '0*' AND address NOT GLOB '+*')";
        }

        public final Pair eLbhX59K(String str, final String column, boolean z10) {
            Intrinsics.checkNotNullParameter(column, "column");
            if (str == null || str.length() == 0) {
                return null;
            }
            List listIvfTYNl = ivfTYNl(str);
            if (listIvfTYNl.isEmpty()) {
                return null;
            }
            final String str2 = z10 ? "LIKE" : "NOT LIKE";
            List list = listIvfTYNl;
            String strJoinToString$default = CollectionsKt.joinToString$default(list, z10 ? " OR " : " AND ", null, null, 0, null, new Function1() { // from class: net.one97.paytm.smssdk.common.arch.utils.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LNd998w.MY3jR.aXYSYCVY(column, str2, (String) obj);
                }
            }, 30, null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE + ((String) it2.next()) + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
            }
            return new Pair("(" + strJoinToString$default + ")", arrayList);
        }

        public final List ivfTYNl(String regex) {
            Intrinsics.checkNotNullParameter(regex, "regex");
            List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim(StringsKt.trimEnd(StringsKt.trimStart(StringsKt.trim((CharSequence) new Regex("\\(\\?[imsxU]+\\)").replace(regex, "")).toString(), '^'), Typography.dollar), '(', ')'), new String[]{"|"}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }

        public final String oZ7qYn() {
            return "(address NOT GLOB '*[^0-9]*') AND (LENGTH(address) < 9) AND (address NOT GLOB '0*' AND address NOT GLOB '+*')";
        }

        public final Cursor osx7Pl0E(Context context, p116dn.MY3jR task, p086cn.LNd998w smsTaskAnalytics, SmsRegexV2 smsRegexV2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(smsTaskAnalytics, "smsTaskAnalytics");
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                AAnYcst aAnYcstAXYSYCVY = task.aXYSYCVY();
                Pair pairZDWsfFRp = zDWsfFRp(aAnYcstAXYSYCVY, smsRegexV2);
                String str = (String) pairZDWsfFRp.component1();
                String[] strArr = (String[]) pairZDWsfFRp.component2();
                String unused = LNd998w.aXYSYCVY;
                if (strArr != null) {
                    Intrinsics.checkNotNullExpressionValue(Arrays.toString(strArr), "toString(...)");
                }
                Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://sms/inbox"), new String[]{"address", ScanNPayPaymentsConstants.BODY, "date", "_id", "sub_id"}, str, strArr, aAnYcstAXYSYCVY.eLbhX59K());
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                String unused2 = LNd998w.aXYSYCVY;
                if (cursorQuery != null) {
                    cursorQuery.getCount();
                }
                smsTaskAnalytics.eTQUrp(cursorQuery != null ? cursorQuery.getCount() : 0);
                smsTaskAnalytics.oyaOvpOs(jCurrentTimeMillis2 - jCurrentTimeMillis);
                return cursorQuery;
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
                return null;
            }
        }

        public final String rjljd6i(AAnYcst dbQuery) {
            Intrinsics.checkNotNullParameter(dbQuery, "dbQuery");
            long jEszJ2B0a = dbQuery.aXYSYCVY().aXYSYCVY().eszJ2B0a();
            long jEszJ2B0a2 = dbQuery.aXYSYCVY().eszJ2B0a().eszJ2B0a();
            String unused = LNd998w.aXYSYCVY;
            String str = "date > " + jEszJ2B0a + " AND date < " + jEszJ2B0a2;
            if (dbQuery.eszJ2B0a().length() > 0) {
                str = str + " AND " + dbQuery.eszJ2B0a();
            }
            String unused2 = LNd998w.aXYSYCVY;
            return str;
        }

        public final Pair zDWsfFRp(AAnYcst dbQuery, SmsRegexV2 smsRegexV2) {
            String str;
            Intrinsics.checkNotNullParameter(dbQuery, "dbQuery");
            String strRjljd6i = rjljd6i(dbQuery);
            String strDUI84 = dUI84();
            if (smsRegexV2 == null) {
                return new Pair(((Object) strRjljd6i) + " AND " + strDUI84, null);
            }
            ArrayList arrayList = new ArrayList();
            Pair pairELbhX59K = eLbhX59K(smsRegexV2.getSenderPosRegex(), "address", true);
            String strOZ7qYn = oZ7qYn();
            if (pairELbhX59K != null) {
                String str2 = (String) pairELbhX59K.component1();
                str = ((Object) strRjljd6i) + " AND ((" + ("(address GLOB '*[^0-9]*' AND (" + str2 + " OR (address GLOB '??-*-?' OR address GLOB '??-?*')))") + " OR " + strOZ7qYn + ") AND (address NOT GLOB '0*' AND address NOT GLOB '+*'))";
                arrayList.addAll((List) pairELbhX59K.component2());
            } else {
                str = ((Object) strRjljd6i) + " AND " + strDUI84;
            }
            Pair pairELbhX59K2 = eLbhX59K(smsRegexV2.getBodyNegRegex(), ScanNPayPaymentsConstants.BODY, false);
            if (pairELbhX59K2 != null) {
                String str3 = (String) pairELbhX59K2.component1();
                str = ((Object) str) + " AND " + str3;
                arrayList.addAll((List) pairELbhX59K2.component2());
            }
            return new Pair(str, arrayList.isEmpty() ? null : (String[]) arrayList.toArray(new String[0]));
        }

        public final kotlinx.coroutines.flow.HicDZW zPJpxWz(Context context, p086cn.LNd998w smsTaskAnalytics, Cursor cursor) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(smsTaskAnalytics, "smsTaskAnalytics");
            return Lx1jI.egsKh(new C2022MY3jR(cursor, context, smsTaskAnalytics, null));
        }

        public MY3jR() {
        }
    }
}
