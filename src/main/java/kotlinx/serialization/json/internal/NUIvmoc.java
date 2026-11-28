package kotlinx.serialization.json.internal;

import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc extends SFMiYa {
    public final boolean eLbhX59K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NUIvmoc(XR9Xco writer, boolean z10) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.eLbhX59K = z10;
    }

    @Override // kotlinx.serialization.json.internal.SFMiYa
    public void ivfTYNl(byte b10) {
        boolean z10 = this.eLbhX59K;
        String strM491toStringimpl = UByte.m491toStringimpl(UByte.m447constructorimpl(b10));
        if (z10) {
            uYRSwDm(strM491toStringimpl);
        } else {
            qLLw0g(strM491toStringimpl);
        }
    }

    @Override // kotlinx.serialization.json.internal.SFMiYa
    public void q1ORKN(short s10) {
        boolean z10 = this.eLbhX59K;
        String strM754toStringimpl = UShort.m754toStringimpl(UShort.m710constructorimpl(s10));
        if (z10) {
            uYRSwDm(strM754toStringimpl);
        } else {
            qLLw0g(strM754toStringimpl);
        }
    }

    @Override // kotlinx.serialization.json.internal.SFMiYa
    public void rjljd6i(int i10) {
        boolean z10 = this.eLbhX59K;
        String string = Long.toString(((long) UInt.m524constructorimpl(i10)) & 4294967295L, 10);
        if (z10) {
            uYRSwDm(string);
        } else {
            qLLw0g(string);
        }
    }

    @Override // kotlinx.serialization.json.internal.SFMiYa
    public void zPJpxWz(long j10) {
        boolean z10 = this.eLbhX59K;
        long jM603constructorimpl = ULong.m603constructorimpl(j10);
        if (z10) {
            uYRSwDm(GU39Hcg.eszJ2B0a(jM603constructorimpl, 10));
        } else {
            qLLw0g(GU39Hcg.eszJ2B0a(jM603constructorimpl, 10));
        }
    }
}
