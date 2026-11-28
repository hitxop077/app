package com.paytm.android.pd.tomobilenew.reminders.usecase;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy implements Bv3FS {
    public final O3.RFQ3AA8 aXYSYCVY;
    public final SimpleDateFormat dUI84;
    public final H3.MY3jR eLbhX59K;
    public final com.paytm.android.pd.common.repo.MY3jR eszJ2B0a;
    public final com.paytm.android.pd.common.manager.utility.MY3jR ivfTYNl;
    public final UjGBKKw osx7Pl0E;
    public final K3.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Date $currentDate;
        int label;

        /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.usecase.VVpVRy$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes9.dex */
        public static final class C1139MY3jR implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.compareValues(((p584t4.MY3jR) obj2).eLbhX59K(), ((p584t4.MY3jR) obj).eLbhX59K());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Date date, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$currentDate = date;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VVpVRy.this.new MY3jR(this.$currentDate, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:65:0x01ed  */
        /* JADX WARN: Code restructure failed: missing block: B:102:0x0463, code lost:
        
            if (r2.wtGiK9b(r7, r33) == r1) goto L103;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r34) {
            /*
                Method dump skipped, instruction units count: 1155
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.reminders.usecase.VVpVRy.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public VVpVRy(com.paytm.android.pd.common.repo.MY3jR pdRepo, O3.RFQ3AA8 communicator, H3.MY3jR configStore, K3.MY3jR pdPrefs, com.paytm.android.pd.common.manager.utility.MY3jR utility, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(pdRepo, "pdRepo");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(pdPrefs, "pdPrefs");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = pdRepo;
        this.aXYSYCVY = communicator;
        this.eLbhX59K = configStore;
        this.zDWsfFRp = pdPrefs;
        this.ivfTYNl = utility;
        this.osx7Pl0E = ioDispatcher;
        this.dUI84 = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
    }

    public static /* synthetic */ void yxejkub(VVpVRy vVpVRy, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "PublishReminderData";
        }
        vVpVRy.uYRSwDm(str, str2);
    }

    @Override // com.paytm.android.pd.tomobilenew.reminders.usecase.Bv3FS
    public Object eszJ2B0a(Date date, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.osx7Pl0E, new MY3jR(date, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final boolean q1ORKN(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date2);
        int i10 = calendar.get(1);
        int i11 = calendar.get(2);
        int i12 = calendar.get(5);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        int i13 = calendar2.get(1);
        int i14 = calendar2.get(2);
        int i15 = calendar2.get(5);
        yxejkub(this, "Checking if due date " + date + " is today: Today - " + i10 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + i11 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + i12 + ", Given - " + i13 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + i14 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + i15, null, 2, null);
        return i10 == i13 && i11 == i14 && i12 == i15;
    }

    public final String qLLw0g() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(calendar.getTime());
        yxejkub(this, "Expiry date for reminders recco widget: " + str, null, 2, null);
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final boolean uTIfLNK0(String str, Date date) {
        Date date2;
        try {
            date2 = this.dUI84.parse(str == null ? "" : str);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            date2 = null;
        }
        if (date2 == null) {
            return true;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        boolean zBefore = date2.before(calendar.getTime());
        yxejkub(this, "Is last published date " + str + " before today: " + this.dUI84.format(date2) + "? " + zBefore, null, 2, null);
        return zBefore;
    }

    public final void uYRSwDm(String str, String str2) {
    }
}
