package net.one97.paytm.smssdk.common.arch.taskamanager;

import android.content.Context;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.arch.task.smsupload.XbU7b;
import p086cn.TaskSummaryEventModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public final p116dn.RFQ3AA8 aXYSYCVY;
    public final String eLbhX59K;
    public final Context eszJ2B0a;

    public RFQ3AA8(Context context, p116dn.RFQ3AA8 source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        this.eszJ2B0a = context;
        this.aXYSYCVY = source;
        String simpleName = RFQ3AA8.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.eLbhX59K = simpleName;
    }

    public void aXYSYCVY(long j10) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j10;
        if (Intrinsics.areEqual(this.aXYSYCVY, dn.RFQ3AA8.N1vNRFSd.eLbhX59K)) {
            return;
        }
        JQAVH.eszJ2B0a.oyaOvpOs().pushTaskSummaryEvent(new TaskSummaryEventModel(jCurrentTimeMillis, 0L, 0, null, null, this.aXYSYCVY.aXYSYCVY(), null, null, null, "Sms-Task-Summary", null, null, null, null, null, null, null, null, null, null, null, 2096606, null));
    }

    public List eszJ2B0a() {
        p116dn.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
        int i10 = 2;
        p750yn.MY3jR mY3jR = null;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        if (Intrinsics.areEqual(rfq3aa8, dn.RFQ3AA8.N1vNRFSd.eLbhX59K)) {
            return CollectionsKt.listOf(new XbU7b(this.aXYSYCVY, mY3jR, i10, b12 == true ? 1 : 0));
        }
        if (Intrinsics.areEqual(rfq3aa8, p116dn.RFQ3AA8.C1322RFQ3AA8.eLbhX59K)) {
            return CollectionsKt.listOf((Object[]) new p116dn.MY3jR[]{new XbU7b(this.aXYSYCVY, b11 == true ? 1 : 0, i10, b10 == true ? 1 : 0), new net.one97.paytm.smssdk.common.arch.task.fraud.LNd998w(this.aXYSYCVY)});
        }
        if (Intrinsics.areEqual(rfq3aa8, dn.RFQ3AA8.AAnYcst.eLbhX59K)) {
            return CollectionsKt.listOf(new net.one97.paytm.smssdk.common.arch.task.fraud.LNd998w(this.aXYSYCVY));
        }
        if (Intrinsics.areEqual(rfq3aa8, dn.RFQ3AA8.LNd998w.eLbhX59K)) {
            return CollectionsKt.listOf(new net.one97.paytm.smssdk.common.arch.task.upi.RFQ3AA8(this.aXYSYCVY));
        }
        if (Intrinsics.areEqual(rfq3aa8, dn.RFQ3AA8.MY3jR.eLbhX59K)) {
            return CollectionsKt.listOf(new net.one97.paytm.smssdk.common.arch.task.smsupload.MY3jR());
        }
        throw new NoWhenBranchMatchedException();
    }
}
