package p751yo;

import Vn.PYiNAdIe;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LNd998w implements IJRDataModel {
    public static final MY3jR Companion = new MY3jR(null);
    public static final String key_prefix = "label_";
    private String category;
    private Map<String, String> extraInfo;
    private final Map<String, String> labels;
    private final String name;
    private final CJRCommonNetworkCall.VerticalId verticalID;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public LNd998w(String str, CJRCommonNetworkCall.VerticalId verticalID) {
        Intrinsics.checkNotNullParameter(verticalID, "verticalID");
        this.name = str;
        this.verticalID = verticalID;
        this.labels = new LinkedHashMap();
        this.extraInfo = MapsKt.emptyMap();
        this.category = PYiNAdIe.eszJ2B0a.x35p4();
    }

    public final void addLabel(int i10, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.labels.put(key_prefix + i10, label);
    }

    public final String getCategory() {
        return this.category;
    }

    public final Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final String getLabel(int i10) {
        String str = this.labels.get(key_prefix + i10);
        return str == null ? "" : str;
    }

    public final Map<String, String> getLabels() {
        return this.labels;
    }

    public final String getName() {
        return this.name;
    }

    public final CJRCommonNetworkCall.VerticalId getVerticalID() {
        return this.verticalID;
    }

    public final void setCategory(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.category = category;
    }

    public final void setExtraInfo(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraInfo = map;
    }
}
