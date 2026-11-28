package net.one97.storefront.widgets.component.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/widgets/component/model/RatingL1;", "Ljava/io/Serializable;", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", "isSelected", "", "()Z", "setSelected", "(Z)V", "l2List", "Lnet/one97/storefront/widgets/component/model/RatingL2;", "getL2List", "()Lnet/one97/storefront/widgets/component/model/RatingL2;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RatingL1 implements Serializable {
    public static final int $stable = 8;
    private boolean isSelected;

    @SerializedName("key")
    private final String key = "";

    @SerializedName("l2")
    private final RatingL2 l2List;

    public final String getKey() {
        return this.key;
    }

    public final RatingL2 getL2List() {
        return this.l2List;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }
}
