package p278j2;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR6\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lj2/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Ljava/util/ArrayList;", "Lj2/AAnYcst;", "Lkotlin/collections/ArrayList;", "hintText", "", "defaultMessage", "defaultMessageKey", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/ArrayList;", "getHintText", "()Ljava/util/ArrayList;", "setHintText", "(Ljava/util/ArrayList;)V", "Ljava/lang/String;", "getDefaultMessage", "()Ljava/lang/String;", "setDefaultMessage", "(Ljava/lang/String;)V", "getDefaultMessageKey", "setDefaultMessageKey", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("default_message")
    private String defaultMessage;

    @SerializedName("default_message_key")
    private String defaultMessageKey;

    @SerializedName("hintText")
    private ArrayList<AAnYcst> hintText;

    public MY3jR() {
        this(null, null, null, 7, null);
    }

    public final String getDefaultMessage() {
        return this.defaultMessage;
    }

    public final String getDefaultMessageKey() {
        return this.defaultMessageKey;
    }

    public final ArrayList<AAnYcst> getHintText() {
        return this.hintText;
    }

    public final void setDefaultMessage(String str) {
        this.defaultMessage = str;
    }

    public final void setDefaultMessageKey(String str) {
        this.defaultMessageKey = str;
    }

    public final void setHintText(ArrayList<AAnYcst> arrayList) {
        this.hintText = arrayList;
    }

    public MY3jR(ArrayList<AAnYcst> arrayList, String str, String str2) {
        this.hintText = arrayList;
        this.defaultMessage = str;
        this.defaultMessageKey = str2;
    }

    public /* synthetic */ MY3jR(ArrayList arrayList, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : arrayList, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
    }
}
