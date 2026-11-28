package androidx.room;

import android.content.Context;
import android.content.Intent;
import com.paytm.network.utils.RedirectTrail;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public final String aXYSYCVY;
    public final boolean bsO5Vo;
    public final Qq2TyU2J.LNd998w dUI84;
    public final pg42gf77.LNd998w.RFQ3AA8 eLbhX59K;
    public final Context eszJ2B0a;
    public final List ivfTYNl;
    public final List jAM6dcNA;
    public final Callable mTWLV;
    public final CoroutineContext n84TFkA9;
    public final Executor oZ7qYn;
    public final boolean osx7Pl0E;
    public final subv8.RFQ3AA8 oyaOvpOs;
    public final boolean q1ORKN;
    public final boolean qLLw0g;
    public final List rJCQt16;
    public final Executor rjljd6i;
    public final boolean rtsRj;
    public boolean sMxPLer;
    public final Set uTIfLNK0;
    public final String uYRSwDm;
    public final File yxejkub;
    public final Qq2TyU2J.N1vNRFSd zDWsfFRp;
    public final Intent zPJpxWz;

    public XbU7b(Context context, String str, pg42gf77.LNd998w.RFQ3AA8 rfq3aa8, Qq2TyU2J.N1vNRFSd migrationContainer, List list, boolean z10, Qq2TyU2J.LNd998w journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, Qq2TyU2J.XbU7b xbU7b, List typeConverters, List autoMigrationSpecs, boolean z13, subv8.RFQ3AA8 rfq3aa9, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(migrationContainer, "migrationContainer");
        Intrinsics.checkNotNullParameter(journalMode, "journalMode");
        Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
        Intrinsics.checkNotNullParameter(transactionExecutor, "transactionExecutor");
        Intrinsics.checkNotNullParameter(typeConverters, "typeConverters");
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        this.eszJ2B0a = context;
        this.aXYSYCVY = str;
        this.eLbhX59K = rfq3aa8;
        this.zDWsfFRp = migrationContainer;
        this.ivfTYNl = list;
        this.osx7Pl0E = z10;
        this.dUI84 = journalMode;
        this.oZ7qYn = queryExecutor;
        this.rjljd6i = transactionExecutor;
        this.zPJpxWz = intent;
        this.qLLw0g = z11;
        this.q1ORKN = z12;
        this.uTIfLNK0 = set;
        this.uYRSwDm = str2;
        this.yxejkub = file;
        this.mTWLV = callable;
        this.rJCQt16 = typeConverters;
        this.jAM6dcNA = autoMigrationSpecs;
        this.rtsRj = z13;
        this.oyaOvpOs = rfq3aa9;
        this.n84TFkA9 = coroutineContext;
        this.bsO5Vo = intent != null;
        this.sMxPLer = true;
    }

    public static /* synthetic */ XbU7b aXYSYCVY(XbU7b xbU7b, Context context, String str, pg42gf77.LNd998w.RFQ3AA8 rfq3aa8, Qq2TyU2J.N1vNRFSd n1vNRFSd, List list, boolean z10, Qq2TyU2J.LNd998w lNd998w, Executor executor, Executor executor2, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, Qq2TyU2J.XbU7b xbU7b2, List list2, List list3, boolean z13, subv8.RFQ3AA8 rfq3aa9, CoroutineContext coroutineContext, int i10, Object obj) {
        Qq2TyU2J.XbU7b xbU7b3;
        CoroutineContext coroutineContext2;
        subv8.RFQ3AA8 rfq3aa10;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        Context context2 = (i10 & 1) != 0 ? xbU7b.eszJ2B0a : context;
        String str3 = (i10 & 2) != 0 ? xbU7b.aXYSYCVY : str;
        pg42gf77.LNd998w.RFQ3AA8 rfq3aa11 = (i10 & 4) != 0 ? xbU7b.eLbhX59K : rfq3aa8;
        Qq2TyU2J.N1vNRFSd n1vNRFSd2 = (i10 & 8) != 0 ? xbU7b.zDWsfFRp : n1vNRFSd;
        List list4 = (i10 & 16) != 0 ? xbU7b.ivfTYNl : list;
        boolean z14 = (i10 & 32) != 0 ? xbU7b.osx7Pl0E : z10;
        Qq2TyU2J.LNd998w lNd998w2 = (i10 & 64) != 0 ? xbU7b.dUI84 : lNd998w;
        Executor executor3 = (i10 & 128) != 0 ? xbU7b.oZ7qYn : executor;
        Executor executor4 = (i10 & 256) != 0 ? xbU7b.rjljd6i : executor2;
        Intent intent2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? xbU7b.zPJpxWz : intent;
        boolean z15 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? xbU7b.qLLw0g : z11;
        boolean z16 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? xbU7b.q1ORKN : z12;
        Set set2 = (i10 & 4096) != 0 ? xbU7b.uTIfLNK0 : set;
        String str4 = (i10 & 8192) != 0 ? xbU7b.uYRSwDm : str2;
        Context context3 = context2;
        File file2 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? xbU7b.yxejkub : file;
        Callable callable2 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? xbU7b.mTWLV : callable;
        if ((i10 & 65536) != 0) {
            xbU7b.getClass();
            xbU7b3 = null;
        } else {
            xbU7b3 = xbU7b2;
        }
        Callable callable3 = callable2;
        List list5 = (i10 & 131072) != 0 ? xbU7b.rJCQt16 : list2;
        List list6 = (i10 & 262144) != 0 ? xbU7b.jAM6dcNA : list3;
        boolean z17 = (i10 & 524288) != 0 ? xbU7b.rtsRj : z13;
        subv8.RFQ3AA8 rfq3aa12 = (i10 & 1048576) != 0 ? xbU7b.oyaOvpOs : rfq3aa9;
        if ((i10 & 2097152) != 0) {
            rfq3aa10 = rfq3aa12;
            coroutineContext2 = xbU7b.n84TFkA9;
        } else {
            coroutineContext2 = coroutineContext;
            rfq3aa10 = rfq3aa12;
        }
        return xbU7b.eszJ2B0a(context3, str3, rfq3aa11, n1vNRFSd2, list4, z14, lNd998w2, executor3, executor4, intent2, z15, z16, set2, str4, file2, callable3, xbU7b3, list5, list6, z17, rfq3aa10, coroutineContext2);
    }

    public final Set eLbhX59K() {
        return this.uTIfLNK0;
    }

    public final XbU7b eszJ2B0a(Context context, String str, pg42gf77.LNd998w.RFQ3AA8 rfq3aa8, Qq2TyU2J.N1vNRFSd migrationContainer, List list, boolean z10, Qq2TyU2J.LNd998w journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, Qq2TyU2J.XbU7b xbU7b, List typeConverters, List autoMigrationSpecs, boolean z13, subv8.RFQ3AA8 rfq3aa9, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(migrationContainer, "migrationContainer");
        Intrinsics.checkNotNullParameter(journalMode, "journalMode");
        Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
        Intrinsics.checkNotNullParameter(transactionExecutor, "transactionExecutor");
        Intrinsics.checkNotNullParameter(typeConverters, "typeConverters");
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new XbU7b(context, str, rfq3aa8, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z11, z12, set, str2, file, callable, xbU7b, typeConverters, autoMigrationSpecs, z13, rfq3aa9, coroutineContext);
    }

    public boolean ivfTYNl(int i10, int i11) {
        return androidx.room.util.GU39Hcg.zDWsfFRp(this, i10, i11);
    }

    public final void osx7Pl0E(boolean z10) {
        this.sMxPLer = z10;
    }

    public final boolean zDWsfFRp() {
        return this.sMxPLer;
    }
}
