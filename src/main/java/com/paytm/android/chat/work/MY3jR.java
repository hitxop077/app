package com.paytm.android.chat.work;

import com.paytm.android.chat.contact.GU39Hcg;
import com.paytm.android.chat.utils.SFMiYa;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends com.paytm.android.chat.managers.syncing.RFQ3AA8 {
    public static final C1067MY3jR dUI84 = new C1067MY3jR(null);
    public static final int oZ7qYn = 8;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 aXYSYCVY;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eLbhX59K;
    public final Map eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final GU39Hcg zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {

        /* JADX INFO: renamed from: com.paytm.android.chat.work.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1066MY3jR {
            public static /* synthetic */ MY3jR eszJ2B0a(AAnYcst aAnYcst, Map map, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
                }
                if ((i10 & 1) != 0) {
                    map = MapsKt.emptyMap();
                }
                return aAnYcst.eszJ2B0a(map);
            }
        }

        MY3jR eszJ2B0a(Map map);
    }

    /* JADX INFO: compiled from: Obfuscated */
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
            return MY3jR.this.rjljd6i(this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.work.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1067MY3jR {
        public /* synthetic */ C1067MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1067MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.zPJpxWz(0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        long J$0;
        long J$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.aXYSYCVY(this);
        }
    }

    public MY3jR(Map unsyncedContactsToUpdate, com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs, GU39Hcg contactsManager) {
        Intrinsics.checkNotNullParameter(unsyncedContactsToUpdate, "unsyncedContactsToUpdate");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(contactsManager, "contactsManager");
        this.eszJ2B0a = unsyncedContactsToUpdate;
        this.aXYSYCVY = repository;
        this.eLbhX59K = sharedPrefs;
        this.zDWsfFRp = contactsManager;
        this.ivfTYNl = "contact_sync_work";
        this.osx7Pl0E = "contact_sync_work_01";
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.managers.syncing.RFQ3AA8
    public Object aXYSYCVY(Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        long jEszJ2B0a;
        long j10;
        boolean z10;
        long j11;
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
        Object objRjljd6i = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRjljd6i);
            oZ7qYn("----- BEGIN WORK -----");
            jEszJ2B0a = SFMiYa.eszJ2B0a();
            j10 = this.eLbhX59K.getLong("key_last_contact_sync_time", -1L);
            oZ7qYn("Last sync was attempted at " + j10);
            rfq3aa8.J$0 = jEszJ2B0a;
            rfq3aa8.J$1 = j10;
            rfq3aa8.label = 1;
            objRjljd6i = rjljd6i(rfq3aa8);
            if (objRjljd6i != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            long j12 = rfq3aa8.J$1;
            long j13 = rfq3aa8.J$0;
            ResultKt.throwOnFailure(objRjljd6i);
            j10 = j12;
            jEszJ2B0a = j13;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = rfq3aa8.Z$0;
            j11 = rfq3aa8.J$0;
            ResultKt.throwOnFailure(objRjljd6i);
        }
        boolean zBooleanValue = ((Boolean) objRjljd6i).booleanValue();
        if (z10 || zBooleanValue) {
            this.eLbhX59K.dUI84("key_last_contact_sync_time", j11);
        }
        oZ7qYn("Current contact synced time is persisted: " + j11);
        oZ7qYn("----- FINISH WORK -----");
        return new com.paytm.android.chat.managers.syncing.RFQ3AA8.MY3jR.AAnYcst();
        boolean zBooleanValue2 = ((Boolean) objRjljd6i).booleanValue();
        rfq3aa8.J$0 = jEszJ2B0a;
        rfq3aa8.Z$0 = zBooleanValue2;
        rfq3aa8.label = 2;
        Object objZPJpxWz = zPJpxWz(j10, rfq3aa8);
        if (objZPJpxWz != coroutine_suspended) {
            z10 = zBooleanValue2;
            objRjljd6i = objZPJpxWz;
            j11 = jEszJ2B0a;
            boolean zBooleanValue3 = ((Boolean) objRjljd6i).booleanValue();
            if (z10) {
                this.eLbhX59K.dUI84("key_last_contact_sync_time", j11);
            } else {
                this.eLbhX59K.dUI84("key_last_contact_sync_time", j11);
            }
            oZ7qYn("Current contact synced time is persisted: " + j11);
            oZ7qYn("----- FINISH WORK -----");
            return new com.paytm.android.chat.managers.syncing.RFQ3AA8.MY3jR.AAnYcst();
        }
        return coroutine_suspended;
    }

    @Override // com.paytm.android.chat.managers.syncing.RFQ3AA8
    public boolean eszJ2B0a() {
        return this.zDWsfFRp.zPJpxWz();
    }

    @Override // com.paytm.android.chat.managers.syncing.RFQ3AA8
    public String ivfTYNl() {
        return this.osx7Pl0E;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(Continuation continuation) {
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
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.eszJ2B0a.isEmpty()) {
                return Boxing.boxBoolean(false);
            }
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            Map map = this.eszJ2B0a;
            lNd998w.label = 1;
            if (rfq3aa8.nZaGFW(map, true, lNd998w) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        oZ7qYn("Contacts are synced having phone numbers: " + this.eszJ2B0a.keySet());
        return Boxing.boxBoolean(true);
    }

    @Override // com.paytm.android.chat.managers.syncing.RFQ3AA8
    public String zDWsfFRp() {
        return this.ivfTYNl;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3 A[LOOP:3: B:32:0x00bd->B:34:0x00c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[LOOP:0: B:39:0x00fd->B:41:0x0103, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x0131  */
    /* JADX WARN: Code duplicated, block: B:48:0x0140  */
    /* JADX WARN: Code duplicated, block: B:53:0x015c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0198  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x0149 A[EDGE_INSN: B:71:0x0149->B:50:0x0149 BREAK  A[LOOP:1: B:43:0x0129->B:49:0x0141], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01a4, code lost:
    
        if (r14.nZaGFW(r2, false, r0) == r1) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zPJpxWz(long r12, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.work.MY3jR.zPJpxWz(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void oZ7qYn(String str) {
    }
}
