package Z1;

import com.paytm.ads.LNd998w;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static final C0253MY3jR eszJ2B0a = new C0253MY3jR(null);
    public static final Map aXYSYCVY = MapsKt.mutableMapOf(TuplesKt.to("vertical_name", "ads"), TuplesKt.to("event_category", "Ads_SDK"));

    /* JADX INFO: renamed from: Z1.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0253MY3jR {
        public /* synthetic */ C0253MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(ConcurrentHashMap concurrentHashMap) {
            Objects.toString(concurrentHashMap);
        }

        public final void eszJ2B0a(Map signalEvents) {
            Intrinsics.checkNotNullParameter(signalEvents, "signalEvents");
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            concurrentHashMap.putAll(MY3jR.aXYSYCVY);
            concurrentHashMap.putAll(signalEvents);
            LNd998w.eszJ2B0a.eszJ2B0a(concurrentHashMap);
            aXYSYCVY(concurrentHashMap);
        }

        public C0253MY3jR() {
        }
    }
}
