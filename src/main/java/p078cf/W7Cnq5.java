package p078cf;

import android.app.Activity;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;
import net.one97.paytm.moneytransfer.eas.helper.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class W7Cnq5 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW aXYSYCVY(Activity activity, String refId, MTSDKReceiverDetail receiverDetail, MPCChatSourceTracker source, HashMap map, QLaNltKD scope) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(refId, "refId");
            Intrinsics.checkNotNullParameter(receiverDetail, "receiverDetail");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(scope, "scope");
            return GU39Hcg.eszJ2B0a.rrOpSI(activity, refId, receiverDetail, source, map, scope);
        }

        public final HicDZW eszJ2B0a(String refId) {
            Intrinsics.checkNotNullParameter(refId, "refId");
            return GU39Hcg.eszJ2B0a.oyaOvpOs(refId);
        }

        public MY3jR() {
        }
    }
}
