package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW {
    public final O0DWnU eszJ2B0a;

    public HicDZW(O0DWnU o0DWnU) {
        this.eszJ2B0a = o0DWnU;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        O0DWnU o0DWnU = this.eszJ2B0a;
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(o0DWnU.zPJpxWz(), hicDZW.eszJ2B0a.zPJpxWz()) && o0DWnU.rjljd6i().ceTXybVl(hicDZW.eszJ2B0a.rjljd6i()) && Intrinsics.areEqual(o0DWnU.dUI84(), hicDZW.eszJ2B0a.dUI84()) && o0DWnU.ivfTYNl() == hicDZW.eszJ2B0a.ivfTYNl() && o0DWnU.oZ7qYn() == hicDZW.eszJ2B0a.oZ7qYn() && androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(o0DWnU.osx7Pl0E(), hicDZW.eszJ2B0a.osx7Pl0E()) && Intrinsics.areEqual(o0DWnU.aXYSYCVY(), hicDZW.eszJ2B0a.aXYSYCVY()) && o0DWnU.zDWsfFRp() == hicDZW.eszJ2B0a.zDWsfFRp() && o0DWnU.eLbhX59K() == hicDZW.eszJ2B0a.eLbhX59K() && fxz8mb.AAnYcst.q1ORKN(o0DWnU.eszJ2B0a()) == fxz8mb.AAnYcst.q1ORKN(hicDZW.eszJ2B0a.eszJ2B0a()) && fxz8mb.AAnYcst.qLLw0g(o0DWnU.eszJ2B0a()) == fxz8mb.AAnYcst.qLLw0g(hicDZW.eszJ2B0a.eszJ2B0a());
    }

    public int hashCode() {
        O0DWnU o0DWnU = this.eszJ2B0a;
        return (((((((((((((((((((o0DWnU.zPJpxWz().hashCode() * 31) + o0DWnU.rjljd6i().d3penA()) * 31) + o0DWnU.dUI84().hashCode()) * 31) + o0DWnU.ivfTYNl()) * 31) + Boolean.hashCode(o0DWnU.oZ7qYn())) * 31) + androidx.compose.ui.text.style.AXWzg4r.osx7Pl0E(o0DWnU.osx7Pl0E())) * 31) + o0DWnU.aXYSYCVY().hashCode()) * 31) + o0DWnU.zDWsfFRp().hashCode()) * 31) + o0DWnU.eLbhX59K().hashCode()) * 31) + Integer.hashCode(fxz8mb.AAnYcst.q1ORKN(o0DWnU.eszJ2B0a()))) * 31) + Integer.hashCode(fxz8mb.AAnYcst.qLLw0g(o0DWnU.eszJ2B0a()));
    }
}
