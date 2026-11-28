package app.metrics.analytics;

import fe722t.FgkUs1;
import java.util.HashMap;
import kotlin.Metadata;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0005\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0006\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0007\u0010\u0004J\u0010\u0010\b\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\b\u0010\u0004J\u0010\u0010\t\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\t\u0010\u0004J\u0010\u0010\n\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\n\u0010\u0004J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086 ¢\u0006\u0004\b\u0011\u0010\u0012J`\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022&\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0016j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0086 ¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lapp/metrics/analytics/NativeSignal;", "", "", "azor", "()Ljava/lang/String;", "txvm", "qbnf", "wlkp", "mvdz", "rhqx", "kfpb", "name", "", "nsyd", "(Ljava/lang/String;)V", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "xqrv", "(Z)V", "sessionId", "deviceId", "sessionTimeStamp", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "args", "", "vulnerableRules", "initRules", "vbxk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;[I[I)Ljava/lang/String;", "", "ruleId", "plqe", "(I)Z", "analytics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NativeSignal {
    public static final NativeSignal eszJ2B0a = new NativeSignal();

    static {
        FgkUs1.eszJ2B0a.eszJ2B0a();
    }

    public final native String azor();

    public final native String kfpb();

    public final native String mvdz();

    public final native void nsyd(String name);

    public final native boolean plqe(int ruleId);

    public final native String qbnf();

    public final native String rhqx();

    public final native String txvm();

    public final native String vbxk(String sessionId, String deviceId, String sessionTimeStamp, HashMap<String, String> args, int[] vulnerableRules, int[] initRules);

    public final native String wlkp();

    public final native void xqrv(boolean enabled);
}
