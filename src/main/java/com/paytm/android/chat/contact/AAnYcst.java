package com.paytm.android.chat.contact;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.paytm.android.chat.utils.AppUtilKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.PxxW8Q1;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.U080F;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import org.json.JSONObject;
import p217h2.BgOcqi;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements GU39Hcg {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public final com.paytm.android.chat.AAnYcst aXYSYCVY;
    public Long dUI84;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public boolean ivfTYNl;
    public final UjGBKKw osx7Pl0E;
    public com.paytm.android.chat.contact.W7Cnq5 zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.android.chat.contact.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C0932AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[HicDZW.values().length];
            try {
                iArr[HicDZW.GET_DATA_WITH_HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HicDZW.FETCH_PAYTM_CONTACTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HicDZW.GET_ALL_CONTACTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ HicDZW $fetchType;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public final /* synthetic */ HicDZW gmzPK;
            public final /* synthetic */ AAnYcst njNibPNp;
            public final /* synthetic */ JQAVH vo5p9AUA;

            public MY3jR(AAnYcst aAnYcst, JQAVH jqavh, HicDZW hicDZW) {
                this.njNibPNp = aAnYcst;
                this.vo5p9AUA = jqavh;
                this.gmzPK = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair pair, Continuation continuation) {
                Object objOyaOvpOs = this.njNibPNp.oyaOvpOs(this.vo5p9AUA, ((Boolean) pair.component1()).booleanValue(), this.gmzPK, (List) pair.component2(), continuation);
                return objOyaOvpOs == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOyaOvpOs : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(HicDZW hicDZW, AAnYcst aAnYcst, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$fetchType = hicDZW;
            this.this$0 = aAnYcst;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invokeSuspend$fetchContacts(AAnYcst aAnYcst, JQAVH jqavh, boolean z10, HicDZW hicDZW, Continuation<? super Unit> continuation) {
            Object objCollect = aAnYcst.aXYSYCVY.mTWLV(z10, hicDZW == HicDZW.FETCH_PAYTM_CONTACTS).collect(new MY3jR(aAnYcst, jqavh, hicDZW), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$fetchType, this.this$0, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (invokeSuspend$fetchContacts(r6, r1, false, r3, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4a
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.L$0
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L39
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                com.paytm.android.chat.contact.AAnYcst r6 = r5.this$0
                com.paytm.android.chat.contact.HicDZW r4 = r5.$fetchType
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = invokeSuspend$fetchContacts(r6, r1, r3, r4, r5)
                if (r6 != r0) goto L39
                goto L49
            L39:
                com.paytm.android.chat.contact.AAnYcst r6 = r5.this$0
                com.paytm.android.chat.contact.HicDZW r3 = r5.$fetchType
                r4 = 0
                r5.L$0 = r4
                r5.label = r2
                r2 = 0
                java.lang.Object r6 = invokeSuspend$fetchContacts(r6, r1, r2, r3, r5)
                if (r6 != r0) goto L4a
            L49:
                return r0
            L4a:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.contact.AAnYcst.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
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
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $phoneNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(List<String> list, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$phoneNumber = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new N1vNRFSd(this.$phoneNumber, continuation);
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
            com.paytm.android.chat.AAnYcst aAnYcst = AAnYcst.this.aXYSYCVY;
            List<String> list = this.$phoneNumber;
            this.label = 1;
            Object objYRhi0ouT = aAnYcst.yRhi0ouT(list, this);
            return objYRhi0ouT == coroutine_suspended ? coroutine_suspended : objYRhi0ouT;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Map<String, Object>> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            return new RFQ3AA8(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $afterTime;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(long j10, AAnYcst aAnYcst, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$afterTime = j10;
            this.this$0 = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$afterTime, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.this$0.eszJ2B0a.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{PaytmDbTables$ContactLogColumns.CONTACT_ID, "data1", "display_name", "photo_uri"}, "contact_last_updated_timestamp >= ?", new String[]{String.valueOf(this.$afterTime)}, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            int columnIndex = cursorQuery.getColumnIndex("data1");
                            String strOsx7Pl0E = AppUtilKt.osx7Pl0E(cursorQuery.isNull(columnIndex) ? null : cursorQuery.getString(columnIndex));
                            if (AppUtilKt.sVizei(strOsx7Pl0E)) {
                                int columnIndex2 = cursorQuery.getColumnIndex(PaytmDbTables$ContactLogColumns.CONTACT_ID);
                                String string = cursorQuery.isNull(columnIndex2) ? null : cursorQuery.getString(columnIndex2);
                                int columnIndex3 = cursorQuery.getColumnIndex("display_name");
                                String string2 = cursorQuery.isNull(columnIndex3) ? null : cursorQuery.getString(columnIndex3);
                                int columnIndex4 = cursorQuery.getColumnIndex("photo_uri");
                                String string3 = cursorQuery.isNull(columnIndex4) ? null : cursorQuery.getString(columnIndex4);
                                if (string != null && string2 != null) {
                                    arrayList.add(new p643v2.MY3jR(string, string2, strOsx7Pl0E, string3, null));
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                            try {
                                th.printStackTrace();
                            } finally {
                                if (cursor != null) {
                                    cursor.close();
                                }
                            }
                        }
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return arrayList;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            return arrayList;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<p643v2.MY3jR>> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ long $afterTime;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(long j10, AAnYcst aAnYcst, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$afterTime = j10;
            this.this$0 = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$afterTime, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.this$0.eszJ2B0a.getContentResolver().query(ContactsContract.DeletedContacts.CONTENT_URI, new String[]{PaytmDbTables$ContactLogColumns.CONTACT_ID}, "contact_deleted_timestamp >= ?", new String[]{String.valueOf(this.$afterTime)}, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            int columnIndex = cursorQuery.getColumnIndex(PaytmDbTables$ContactLogColumns.CONTACT_ID);
                            Long lBoxLong = cursorQuery.isNull(columnIndex) ? null : Boxing.boxLong(cursorQuery.getLong(columnIndex));
                            if (lBoxLong != null) {
                                Boxing.boxBoolean(arrayList.add(Boxing.boxLong(lBoxLong.longValue())));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                            try {
                                th.printStackTrace();
                            } finally {
                                if (cursor != null) {
                                    cursor.close();
                                }
                            }
                        }
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return arrayList;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            return arrayList;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<Long>> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(Context context, com.paytm.android.chat.AAnYcst chatCommunicator, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        this.eszJ2B0a = context;
        this.aXYSYCVY = chatCommunicator;
        this.eLbhX59K = sharedPrefs;
        this.ivfTYNl = true;
        this.osx7Pl0E = p310k3.MY3jR.aXYSYCVY();
    }

    public static final String yxejkub(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (str != null) {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("image") && jSONObject.optJSONObject("image") != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("image");
                Boolean boolValueOf = jSONObjectOptJSONObject2 != null ? Boolean.valueOf(jSONObjectOptJSONObject2.has("value")) : null;
                Intrinsics.checkNotNull(boolValueOf);
                if (boolValueOf.booleanValue()) {
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("image");
                    if (!TextUtils.isEmpty(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("value") : null) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("image")) != null) {
                        return jSONObjectOptJSONObject.optString("value");
                    }
                }
            }
        }
        return null;
    }

    @Override // com.paytm.android.chat.contact.GU39Hcg
    public synchronized kotlinx.coroutines.flow.HicDZW aXYSYCVY(HicDZW fetchType) {
        Intrinsics.checkNotNullParameter(fetchType, "fetchType");
        return Lx1jI.dUI84(uYRSwDm(fetchType), new RFQ3AA8(null));
    }

    public void bsO5Vo(boolean z10) {
        this.ivfTYNl = z10;
    }

    @Override // com.paytm.android.chat.contact.GU39Hcg
    public Object dUI84(long j10, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p310k3.MY3jR.aXYSYCVY(), new W7Cnq5(j10, this, null), continuation);
    }

    @Override // com.paytm.android.chat.contact.GU39Hcg
    public String eLbhX59K(final String str) {
        return (String) AppUtilKt.kOOHmYh("Get Profile Image", new Function0() { // from class: com.paytm.android.chat.contact.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AAnYcst.yxejkub(str);
            }
        });
    }

    @Override // com.paytm.android.chat.contact.GU39Hcg
    public com.paytm.android.chat.contact.W7Cnq5 eszJ2B0a() {
        return this.zDWsfFRp;
    }

    @Override // com.paytm.android.chat.contact.GU39Hcg
    public Object ivfTYNl(List list, Continuation continuation) {
        if (VX4rr.eLbhX59K(this.eszJ2B0a)) {
            return PxxW8Q1.ivfTYNl(500L, new N1vNRFSd(list, null), continuation);
        }
        return null;
    }

    public boolean jAM6dcNA(String str) {
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            if (Character.isLetter(str.charAt(0))) {
                return true;
            }
        }
        return false;
    }

    public String mTWLV(String str) {
        String string;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str) && str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
                Locale ENGLISH = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                String upperCase = string.toUpperCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (upperCase != null) {
                    return Character.valueOf(upperCase.charAt(0)).toString();
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public void n84TFkA9(com.paytm.android.chat.contact.W7Cnq5 w7Cnq5) {
        this.zDWsfFRp = w7Cnq5;
    }

    @Override // com.paytm.android.chat.contact.GU39Hcg
    public boolean oZ7qYn() {
        return this.ivfTYNl;
    }

    @Override // com.paytm.android.chat.contact.GU39Hcg
    public void onLogout() {
        bsO5Vo(false);
        this.eLbhX59K.mTWLV("chat_is_consent_updated", false);
        n84TFkA9(null);
    }

    @Override // com.paytm.android.chat.contact.GU39Hcg
    public Long osx7Pl0E() {
        return this.dUI84;
    }

    public Object oyaOvpOs(JQAVH jqavh, boolean z10, HicDZW hicDZW, List list, Continuation continuation) {
        bsO5Vo(!z10);
        int i10 = C0932AAnYcst.eszJ2B0a[hicDZW.ordinal()];
        if (i10 == 1) {
            n84TFkA9(rtsRj(list, hicDZW));
            Object objEmit = jqavh.emit(eszJ2B0a(), continuation);
            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
        }
        if (i10 != 2) {
            Object objEmit2 = jqavh.emit(rtsRj(list, hicDZW), continuation);
            return objEmit2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit2 : Unit.INSTANCE;
        }
        com.paytm.android.chat.contact.W7Cnq5 w7Cnq5RtsRj = rtsRj(list, hicDZW);
        if (z10) {
            Object objEmit3 = jqavh.emit(w7Cnq5RtsRj, continuation);
            return objEmit3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit3 : Unit.INSTANCE;
        }
        w7Cnq5RtsRj.osx7Pl0E(true);
        ArrayList arrayList = w7Cnq5RtsRj.eszJ2B0a;
        if (arrayList == null || arrayList.isEmpty()) {
            return Unit.INSTANCE;
        }
        Object objEmit4 = jqavh.emit(w7Cnq5RtsRj, continuation);
        return objEmit4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit4 : Unit.INSTANCE;
    }

    public boolean rJCQt16(String str) {
        String mobileNumber = this.eLbhX59K.getMobileNumber();
        if (mobileNumber.length() <= 0 || str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return Intrinsics.areEqual(mobileNumber, str);
    }

    @Override // com.paytm.android.chat.contact.GU39Hcg
    public void rjljd6i(Long l10) {
        this.dUI84 = l10;
    }

    public com.paytm.android.chat.contact.W7Cnq5 rtsRj(List contactsList, HicDZW fetchType) {
        com.paytm.android.chat.contact.W7Cnq5 w7Cnq5;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(contactsList, "contactsList");
        Intrinsics.checkNotNullParameter(fetchType, "fetchType");
        com.paytm.android.chat.contact.W7Cnq5 w7Cnq6 = new com.paytm.android.chat.contact.W7Cnq5();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList6 = new ArrayList();
        Iterator it2 = contactsList.iterator();
        String str = "";
        String str2 = "";
        String str3 = str2;
        BgOcqi bgOcqi = null;
        while (it2.hasNext()) {
            p643v2.MY3jR mY3jR = (p643v2.MY3jR) it2.next();
            String strELbhX59K = mY3jR.eLbhX59K();
            String strZDWsfFRp = mY3jR.zDWsfFRp();
            String strIvfTYNl = mY3jR.ivfTYNl();
            Iterator it3 = it2;
            if (strIvfTYNl == null) {
                strIvfTYNl = eLbhX59K(mY3jR.eszJ2B0a());
            }
            String str4 = str;
            String str5 = strIvfTYNl;
            String strAXYSYCVY = mY3jR.aXYSYCVY();
            String str6 = (strELbhX59K == null || StringsKt.isBlank(strELbhX59K)) ? strZDWsfFRp : strELbhX59K;
            ArrayList arrayList7 = arrayList5;
            if ((str6 != null ? str6.length() : 0) > 79) {
                if (str6 != null) {
                    String strSubstring = str6.substring(0, 79);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    str6 = strSubstring;
                } else {
                    str6 = null;
                }
            }
            if (rJCQt16(strZDWsfFRp) || linkedHashMap.containsKey(strZDWsfFRp)) {
                arrayList = arrayList7;
            } else {
                if (strZDWsfFRp != null) {
                    linkedHashMap.put(strZDWsfFRp, Boolean.TRUE);
                }
                if (fetchType == HicDZW.GET_ALL_CONTACTS || fetchType == HicDZW.FETCH_PAYTM_CONTACTS) {
                    int iCompareTo = str2.compareTo(strAXYSYCVY == null ? str4 : strAXYSYCVY);
                    if (iCompareTo != 0) {
                        if (bgOcqi != null) {
                            if (jAM6dcNA(bgOcqi.getContactName())) {
                                arrayList2.add(new p217h2.QLaNltKD(bgOcqi, false));
                            } else {
                                arrayList3.add(new p217h2.QLaNltKD(bgOcqi, false));
                            }
                        }
                        bgOcqi = new BgOcqi(str6, strZDWsfFRp, str5, strAXYSYCVY);
                        str2 = strAXYSYCVY == null ? str4 : strAXYSYCVY;
                    } else if (iCompareTo == 0 && bgOcqi != null) {
                        bgOcqi.setContactPhone(bgOcqi.getContactPhone() + "," + strZDWsfFRp);
                    }
                }
                if (jAM6dcNA(str6)) {
                    if (fetchType == HicDZW.GET_DATA_WITH_HEADER) {
                        String strMTWLV = mTWLV(str6);
                        if (TextUtils.isEmpty(str3) || !StringsKt.equals(strMTWLV, str3, true)) {
                            com.paytm.android.chat.contact.XbU7b xbU7b = new com.paytm.android.chat.contact.XbU7b(strMTWLV, null, null, null, true, mY3jR.eszJ2B0a());
                            arrayList4.add(xbU7b);
                            arrayList6.add(xbU7b);
                            str3 = strMTWLV;
                        }
                    }
                    arrayList4.add(new com.paytm.android.chat.contact.XbU7b(str6, strZDWsfFRp, str5, strAXYSYCVY, false, mY3jR.eszJ2B0a()));
                    arrayList = arrayList7;
                } else {
                    com.paytm.android.chat.contact.XbU7b xbU7b2 = new com.paytm.android.chat.contact.XbU7b(str6, strZDWsfFRp, str5, strAXYSYCVY, false, mY3jR.eszJ2B0a());
                    arrayList = arrayList7;
                    arrayList.add(xbU7b2);
                }
            }
            arrayList5 = arrayList;
            it2 = it3;
            str = str4;
            w7Cnq6 = w7Cnq6;
        }
        com.paytm.android.chat.contact.W7Cnq5 w7Cnq7 = w7Cnq6;
        ArrayList arrayList8 = arrayList5;
        if (arrayList8.size() > 0) {
            if (fetchType == HicDZW.GET_DATA_WITH_HEADER) {
                com.paytm.android.chat.contact.XbU7b xbU7b3 = new com.paytm.android.chat.contact.XbU7b("#", null, null, null, true, null);
                arrayList4.add(xbU7b3);
                arrayList6.add(xbU7b3);
            }
            arrayList4.addAll(arrayList8);
        }
        int i10 = C0932AAnYcst.eszJ2B0a[fetchType.ordinal()];
        if (i10 == 1) {
            w7Cnq5 = w7Cnq7;
            w7Cnq5.ivfTYNl(arrayList6);
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (bgOcqi != null) {
                arrayList2.add(new p217h2.QLaNltKD(bgOcqi, false));
            }
            if (arrayList3.size() > 0) {
                arrayList2.addAll(arrayList3);
            }
            w7Cnq5 = w7Cnq7;
            w7Cnq5.dUI84(arrayList2);
        }
        w7Cnq5.zDWsfFRp(arrayList4);
        return w7Cnq5;
    }

    public kotlinx.coroutines.flow.HicDZW uYRSwDm(HicDZW fetchType) {
        Intrinsics.checkNotNullParameter(fetchType, "fetchType");
        return U080F.aXYSYCVY(Lx1jI.eImdmIyv(Lx1jI.egsKh(new LNd998w(fetchType, this, null))), 0, null, 3, null);
    }

    @Override // com.paytm.android.chat.contact.GU39Hcg
    public Object zDWsfFRp(long j10, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p310k3.MY3jR.aXYSYCVY(), new XbU7b(j10, this, null), continuation);
    }

    @Override // com.paytm.android.chat.contact.GU39Hcg
    public boolean zPJpxWz() {
        return VX4rr.eLbhX59K(this.eszJ2B0a);
    }
}
