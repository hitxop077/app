package Qo;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class N1vNRFSd extends LNd998w {
    public Object eLbhX59K;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends N1vNRFSd {
        public Object zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Object dataScheduleRequest) {
            super(dataScheduleRequest, null);
            Intrinsics.checkNotNullParameter(dataScheduleRequest, "dataScheduleRequest");
            this.zDWsfFRp = dataScheduleRequest;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends N1vNRFSd {
        public Object zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Object dataPaymentHistoryHeader) {
            super(dataPaymentHistoryHeader, null);
            Intrinsics.checkNotNullParameter(dataPaymentHistoryHeader, "dataPaymentHistoryHeader");
            this.zDWsfFRp = dataPaymentHistoryHeader;
        }
    }

    public /* synthetic */ N1vNRFSd(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj);
    }

    public N1vNRFSd(Object obj) {
        super(obj, null);
        this.eLbhX59K = obj;
    }
}
