package p402n2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ln2/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "userId", "previewText", "Ln2/N1vNRFSd;", "data", "Ln2/HicDZW;", "uiInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ln2/N1vNRFSd;Ln2/HicDZW;)V", "Ljava/lang/String;", "getUserId", "()Ljava/lang/String;", "getPreviewText", "Ln2/N1vNRFSd;", "getData", "()Ln2/N1vNRFSd;", "Ln2/HicDZW;", "getUiInfo", "()Ln2/HicDZW;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("d")
    private final N1vNRFSd data;

    @SerializedName("preview_text")
    private final String previewText;

    @SerializedName("uiInfo")
    private final HicDZW uiInfo;

    @SerializedName("u_id")
    private final String userId;

    public AAnYcst() {
        this(null, null, null, null, 15, null);
    }

    public final N1vNRFSd getData() {
        return this.data;
    }

    public final String getPreviewText() {
        return this.previewText;
    }

    public final HicDZW getUiInfo() {
        return this.uiInfo;
    }

    public final String getUserId() {
        return this.userId;
    }

    public AAnYcst(String str, String str2, N1vNRFSd n1vNRFSd, HicDZW hicDZW) {
        this.userId = str;
        this.previewText = str2;
        this.data = n1vNRFSd;
        this.uiInfo = hicDZW;
    }

    public /* synthetic */ AAnYcst(String str, String str2, N1vNRFSd n1vNRFSd, HicDZW hicDZW, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : n1vNRFSd, (i10 & 8) != 0 ? null : hicDZW);
    }
}
