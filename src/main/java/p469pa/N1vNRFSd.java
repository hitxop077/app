package p469pa;

import java.nio.charset.Charset;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import p409na.GU39Hcg;
import p409na.PGzD6265;
import p409na.W7Cnq5;
import p709xa.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd extends RFQ3AA8.MY3jR {
    public final W7Cnq5 aXYSYCVY;
    public final PGzD6265 eLbhX59K;
    public final String eszJ2B0a;
    public final byte[] zDWsfFRp;

    public /* synthetic */ N1vNRFSd(String str, W7Cnq5 w7Cnq5, PGzD6265 pGzD6265, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, w7Cnq5, (i10 & 4) != 0 ? null : pGzD6265);
    }

    @Override // p469pa.RFQ3AA8
    public W7Cnq5 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // p469pa.RFQ3AA8
    public Long eszJ2B0a() {
        return Long.valueOf(this.zDWsfFRp.length);
    }

    public String toString() {
        return "TextContent[" + aXYSYCVY() + "] \"" + StringsKt.take(this.eszJ2B0a, 30) + Typography.quote;
    }

    @Override // pa.RFQ3AA8.MY3jR
    public byte[] zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public N1vNRFSd(String text, W7Cnq5 contentType, PGzD6265 pGzD6265) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.eszJ2B0a = text;
        this.aXYSYCVY = contentType;
        this.eLbhX59K = pGzD6265;
        Charset charsetEszJ2B0a = GU39Hcg.eszJ2B0a(aXYSYCVY());
        this.zDWsfFRp = XbU7b.eLbhX59K(text, charsetEszJ2B0a == null ? Charsets.UTF_8 : charsetEszJ2B0a);
    }
}
