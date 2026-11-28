package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.android.chat.view.MenuItem;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lh2/Db8eU7XV;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "", "Lcom/paytm/android/chat/view/MenuItem;", "menuItems", "Ljava/util/List;", "getMenuItems", "()Ljava/util/List;", "setMenuItems", "(Ljava/util/List;)V", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Db8eU7XV implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("menuItems")
    private List<MenuItem> menuItems;

    public final List<MenuItem> getMenuItems() {
        return this.menuItems;
    }

    public final void setMenuItems(List<MenuItem> list) {
        this.menuItems = list;
    }
}
