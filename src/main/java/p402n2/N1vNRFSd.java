package p402n2;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0014\u0010\u000fR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ln2/N1vNRFSd;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "message", "Ln2/RFQ3AA8;", "ctaDetail", "previewText", "title", "", "Ln2/W7Cnq5;", "ctaList", "<init>", "(Ljava/lang/String;Ln2/RFQ3AA8;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "Ln2/RFQ3AA8;", "getCtaDetail", "()Ln2/RFQ3AA8;", "getPreviewText", "getTitle", "Ljava/util/List;", "getCtaList", "()Ljava/util/List;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("cta_d")
    private final RFQ3AA8 ctaDetail;

    @SerializedName("cta")
    private final List<W7Cnq5> ctaList;

    @SerializedName("msg")
    private final String message;

    @SerializedName("preview_text")
    private final String previewText;

    @SerializedName("title")
    private final String title;

    public N1vNRFSd() {
        this(null, null, null, null, null, 31, null);
    }

    public final RFQ3AA8 getCtaDetail() {
        return this.ctaDetail;
    }

    public final List<W7Cnq5> getCtaList() {
        return this.ctaList;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getPreviewText() {
        return this.previewText;
    }

    public final String getTitle() {
        return this.title;
    }

    public N1vNRFSd(String str, RFQ3AA8 rfq3aa8, String str2, String str3, List<W7Cnq5> list) {
        this.message = str;
        this.ctaDetail = rfq3aa8;
        this.previewText = str2;
        this.title = str3;
        this.ctaList = list;
    }

    public /* synthetic */ N1vNRFSd(String str, RFQ3AA8 rfq3aa8, String str2, String str3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : rfq3aa8, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : list);
    }
}
