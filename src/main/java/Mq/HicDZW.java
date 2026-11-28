package Mq;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW extends ResponseBody {
    public final p090cr.W7Cnq5 gmzPK;
    public final String njNibPNp;
    public final long vo5p9AUA;

    public HicDZW(String str, long j10, p090cr.W7Cnq5 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.njNibPNp = str;
        this.vo5p9AUA = j10;
        this.gmzPK = source;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentLength */
    public long get$contentLength() {
        return this.vo5p9AUA;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentType */
    public MediaType get$contentType() {
        String str = this.njNibPNp;
        if (str != null) {
            return MediaType.INSTANCE.parse(str);
        }
        return null;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: source */
    public p090cr.W7Cnq5 get$this_asResponseBody() {
        return this.gmzPK;
    }
}
