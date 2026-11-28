package net.one97.paytm.smssdk.onboarding;

import Ac.HicDZW;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Stream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SmsOnboardingManager {
    public long aXYSYCVY;
    public int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = SmsOnboardingManager.this.new AAnYcst(this.$context, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JQAVH jqavh = (JQAVH) this.L$0;
                HashMap map = new HashMap();
                String[] strArr = {"address", "count(address)"};
                long time = new Date(System.currentTimeMillis() - SmsOnboardingManager.this.dUI84()).getTime();
                try {
                    Cursor cursorQuery = this.$context.getContentResolver().query(Uri.parse("content://sms/inbox"), strArr, "date>?) GROUP BY (address", new String[]{String.valueOf(time)}, "date desc LIMIT " + SmsOnboardingManager.this.oZ7qYn());
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        do {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("address"));
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("count(address)"));
                            Intrinsics.checkNotNull(string);
                            List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER}, false, 0, 6, (Object) null);
                            if (listSplit$default.size() > 1) {
                                string = (String) listSplit$default.get(1);
                            }
                            Integer num = (Integer) map.get(string);
                            map.put(string, Boxing.boxInt(i11 + (num != null ? num.intValue() : 0)));
                        } while (cursorQuery.moveToNext());
                    }
                } catch (Exception e10) {
                    e10.toString();
                    HicDZW.eLbhX59K(e10.toString());
                } catch (Throwable th2) {
                    throw th2;
                }
                map.toString();
                this.label = 1;
                if (jqavh.emit(map, this) == coroutine_suspended) {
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
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        final /* synthetic */ Ref.IntRef $bankFound;
        final /* synthetic */ Context $context;
        final /* synthetic */ Ref.ObjectRef<String> $finalResponse;
        final /* synthetic */ Ref.ObjectRef<String> $label3;
        final /* synthetic */ Ref.ObjectRef<String> $label4;
        final /* synthetic */ Ref.LongRef $startTime;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Ref.IntRef intRef, Ref.ObjectRef<String> objectRef, Context context, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Ref.LongRef longRef, Continuation<? super MY3jR> continuation) {
            super(3, continuation);
            this.$bankFound = intRef;
            this.$label4 = objectRef;
            this.$context = context;
            this.$finalResponse = objectRef2;
            this.$label3 = objectRef3;
            this.$startTime = longRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invokeSuspend$lambda$1(Map.Entry entry, Map.Entry entry2) {
            int iIntValue = ((Number) entry2.getValue()).intValue();
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            return Intrinsics.compare(iIntValue, ((Number) value).intValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invokeSuspend$lambda$2(Function2 function2, Object obj, Object obj2) {
            return ((Number) function2.invoke(obj, obj2)).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit invokeSuspend$lambda$3(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Map.Entry entry) {
            T tValueOf;
            T string;
            if (TextUtils.isEmpty((CharSequence) objectRef.element)) {
                tValueOf = String.valueOf(((Number) entry.getValue()).intValue());
            } else {
                tValueOf = objectRef.element + "," + entry.getValue();
            }
            objectRef.element = tValueOf;
            if (TextUtils.isEmpty((CharSequence) objectRef2.element)) {
                string = ((String) entry.getKey()).toString();
            } else {
                string = objectRef2.element + "," + entry.getKey();
            }
            objectRef2.element = string;
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HashMap map = (HashMap) this.L$0;
            HashMap map2 = (HashMap) this.L$1;
            HashMap map3 = new HashMap();
            for (Object obj2 : map.entrySet()) {
                Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                Map.Entry entry = (Map.Entry) obj2;
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                String str = (String) key;
                Ref.IntRef intRef = new Ref.IntRef();
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                intRef.element = ((Number) value).intValue();
                String str2 = (String) map2.get(str);
                if (str2 != null) {
                    this.$bankFound.element++;
                    Ref.ObjectRef<String> objectRef = this.$label4;
                    T t10 = str;
                    if (!TextUtils.isEmpty(objectRef.element)) {
                        t10 = ((Object) this.$label4.element) + "," + str;
                    }
                    objectRef.element = t10;
                    Integer num = (Integer) map3.get(str2);
                    if (num != null) {
                        intRef.element += num.intValue();
                    }
                    map3.put(str2, Boxing.boxInt(intRef.element));
                }
            }
            Stream stream = map3.entrySet().stream();
            final Function2 function2 = new Function2() { // from class: net.one97.paytm.smssdk.onboarding.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return Integer.valueOf(SmsOnboardingManager.MY3jR.invokeSuspend$lambda$1((Map.Entry) obj3, (Map.Entry) obj4));
                }
            };
            Stream streamSorted = stream.sorted(new Comparator() { // from class: net.one97.paytm.smssdk.onboarding.AAnYcst
                @Override // java.util.Comparator
                public final int compare(Object obj3, Object obj4) {
                    return SmsOnboardingManager.MY3jR.invokeSuspend$lambda$2(function2, obj3, obj4);
                }
            });
            final Ref.ObjectRef<String> objectRef2 = this.$label3;
            final Ref.ObjectRef<String> objectRef3 = this.$finalResponse;
            final Function1 function1 = new Function1() { // from class: net.one97.paytm.smssdk.onboarding.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return SmsOnboardingManager.MY3jR.invokeSuspend$lambda$3(objectRef2, objectRef3, (Map.Entry) obj3);
                }
            };
            streamSorted.forEach(new Consumer() { // from class: net.one97.paytm.smssdk.onboarding.LNd998w
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    function1.invoke(obj3);
                }
            });
            map.toString();
            Objects.toString(map2);
            net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(this.$context).wtGiK9b("sender_id_ifsc_mapped_list", this.$finalResponse.element, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(String.valueOf(this.$bankFound.element));
            arrayList.add(this.$finalResponse.element);
            arrayList.add(this.$label3.element);
            arrayList.add(this.$label4.element);
            arrayList.add((System.currentTimeMillis() - this.$startTime.element) + "ms");
            net.one97.paytm.smssdk.JQAVH.eszJ2B0a.oyaOvpOs().sendPulseEvent("sms_parser_in_ob", "shared_preference_created", arrayList, null, null, "SMS");
            String str3 = this.$finalResponse.element;
            System.currentTimeMillis();
            Objects.toString(str3);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(HashMap<String, Integer> map, HashMap<String, String> map2, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(this.$bankFound, this.$label4, this.$context, this.$finalResponse, this.$label3, this.$startTime, continuation);
            mY3jR.L$0 = map;
            mY3jR.L$1 = map2;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                System.currentTimeMillis();
                SmsOnboardingManager smsOnboardingManager = new SmsOnboardingManager();
                Context context = this.$context;
                this.label = 1;
                if (smsOnboardingManager.aXYSYCVY(context, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            System.currentTimeMillis();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SmsOnboardingManager() {
        this.eszJ2B0a = 100;
        this.aXYSYCVY = 4838400000L;
        net.one97.paytm.smssdk.JQAVH jqavh = net.one97.paytm.smssdk.JQAVH.eszJ2B0a;
        this.eszJ2B0a = jqavh.oyaOvpOs().getIntFromGTM("senderIdLimit_v2", 1000);
        this.aXYSYCVY = jqavh.oyaOvpOs().getLongFromGTM("maxDateFetch", 4838400000L);
    }

    public final Object aXYSYCVY(Context context, Continuation continuation) {
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        System.currentTimeMillis();
        kotlinx.coroutines.flow.HicDZW hicDZWZDWsfFRp = zDWsfFRp(context);
        System.currentTimeMillis();
        kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = eLbhX59K(context);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = "";
        Object objZPJpxWz = Lx1jI.zPJpxWz(Lx1jI.ceTXybVl(hicDZWZDWsfFRp, hicDZWELbhX59K, new MY3jR(new Ref.IntRef(), objectRef3, context, objectRef, objectRef2, longRef, null)), continuation);
        return objZPJpxWz == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZPJpxWz : Unit.INSTANCE;
    }

    public final long dUI84() {
        return this.aXYSYCVY;
    }

    public final kotlinx.coroutines.flow.HicDZW eLbhX59K(Context context) {
        return Lx1jI.ivfTYNl(new SmsOnboardingManager$fetchDataFromCDN$1(context, null));
    }

    public final void ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.smssdk.JQAVH.eszJ2B0a.oyaOvpOs().sendPulseEvent("sms_parser_in_ob", "sms_parser_invoked", null, null, null, "SMS");
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") != 0) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new RFQ3AA8(context, null), 2, null);
    }

    public final int oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final ArrayList osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strSMxPLer = C6.AAnYcst.sMxPLer(net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(context), "sender_id_ifsc_mapped_list", "", false, 4, null);
        ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(strSMxPLer)) {
                arrayList = new ArrayList(strSMxPLer != null ? StringsKt.split$default((CharSequence) strSMxPLer, new String[]{","}, false, 0, 6, (Object) null) : null);
            }
            arrayList.toString();
            return arrayList;
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            arrayList.toString();
            return arrayList;
        }
    }

    public final kotlinx.coroutines.flow.HicDZW zDWsfFRp(Context context) {
        return Lx1jI.egsKh(new AAnYcst(context, null));
    }
}
