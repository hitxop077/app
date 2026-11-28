package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lh2/EY5bX;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "", "group", "Ljava/lang/Integer;", "getGroup", "()Ljava/lang/Integer;", "chat", "getChat", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EY5bX implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("chat")
    private final Integer chat;

    @SerializedName("group")
    private final Integer group;

    public final Integer getChat() {
        return this.chat;
    }

    public final Integer getGroup() {
        return this.group;
    }
}
