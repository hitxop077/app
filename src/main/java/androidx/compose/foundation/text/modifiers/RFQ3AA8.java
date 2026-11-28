package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.text.H8UuVVi;
import androidx.compose.ui.text.ZQB7k;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.VI3TfJlk;
import fxz8mb.AXWzg4r;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public static RFQ3AA8 zPJpxWz;
    public final ZTkvew3 aXYSYCVY;
    public float dUI84;
    public final fxz8mb.LNd998w eLbhX59K;
    public final AXWzg4r eszJ2B0a;
    public final ZTkvew3 ivfTYNl;
    public float osx7Pl0E;
    public final VI3TfJlk.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a(RFQ3AA8 rfq3aa8, AXWzg4r aXWzg4r, ZTkvew3 zTkvew3, fxz8mb.LNd998w lNd998w, VI3TfJlk.AAnYcst aAnYcst) {
            if (rfq3aa8 != null && aXWzg4r == rfq3aa8.dUI84() && Intrinsics.areEqual(zTkvew3, rfq3aa8.osx7Pl0E()) && lNd998w.getDensity() == rfq3aa8.zDWsfFRp().getDensity() && aAnYcst == rfq3aa8.ivfTYNl()) {
                return rfq3aa8;
            }
            RFQ3AA8 rfq3aa9 = RFQ3AA8.zPJpxWz;
            if (rfq3aa9 != null && aXWzg4r == rfq3aa9.dUI84() && Intrinsics.areEqual(zTkvew3, rfq3aa9.osx7Pl0E()) && lNd998w.getDensity() == rfq3aa9.zDWsfFRp().getDensity() && aAnYcst == rfq3aa9.ivfTYNl()) {
                return rfq3aa9;
            }
            RFQ3AA8 rfq3aa10 = new RFQ3AA8(aXWzg4r, ZQB7k.zDWsfFRp(zTkvew3, aXWzg4r), fxz8mb.XbU7b.eszJ2B0a(lNd998w.getDensity(), lNd998w.hdY4U1I()), aAnYcst, null);
            RFQ3AA8.zPJpxWz = rfq3aa10;
            return rfq3aa10;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RFQ3AA8(AXWzg4r aXWzg4r, ZTkvew3 zTkvew3, fxz8mb.LNd998w lNd998w, VI3TfJlk.AAnYcst aAnYcst, DefaultConstructorMarker defaultConstructorMarker) {
        this(aXWzg4r, zTkvew3, lNd998w, aAnYcst);
    }

    public final AXWzg4r dUI84() {
        return this.eszJ2B0a;
    }

    public final long eLbhX59K(long j10, int i10) {
        float height = this.dUI84;
        float height2 = this.osx7Pl0E;
        if (Float.isNaN(height) || Float.isNaN(height2)) {
            height = H8UuVVi.eszJ2B0a(LNd998w.eszJ2B0a, this.ivfTYNl, fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null), this.eLbhX59K, this.zDWsfFRp, (64 & 32) != 0 ? CollectionsKt.emptyList() : null, (64 & 64) != 0 ? CollectionsKt.emptyList() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 1, (64 & 256) != 0 ? false : false).getHeight();
            height2 = H8UuVVi.eszJ2B0a(LNd998w.aXYSYCVY, this.ivfTYNl, fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null), this.eLbhX59K, this.zDWsfFRp, (64 & 32) != 0 ? CollectionsKt.emptyList() : null, (64 & 64) != 0 ? CollectionsKt.emptyList() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 2, (64 & 256) != 0 ? false : false).getHeight() - height;
            this.dUI84 = height;
            this.osx7Pl0E = height2;
        }
        return fxz8mb.RFQ3AA8.eszJ2B0a(fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.q1ORKN(j10), i10 != 1 ? RangesKt.coerceAtMost(RangesKt.coerceAtLeast(Math.round(height + (height2 * (i10 - 1))), 0), fxz8mb.AAnYcst.qLLw0g(j10)) : fxz8mb.AAnYcst.uTIfLNK0(j10), fxz8mb.AAnYcst.qLLw0g(j10));
    }

    public final VI3TfJlk.AAnYcst ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final ZTkvew3 osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final fxz8mb.LNd998w zDWsfFRp() {
        return this.eLbhX59K;
    }

    public RFQ3AA8(AXWzg4r aXWzg4r, ZTkvew3 zTkvew3, fxz8mb.LNd998w lNd998w, VI3TfJlk.AAnYcst aAnYcst) {
        this.eszJ2B0a = aXWzg4r;
        this.aXYSYCVY = zTkvew3;
        this.eLbhX59K = lNd998w;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = ZQB7k.zDWsfFRp(zTkvew3, aXWzg4r);
        this.osx7Pl0E = Float.NaN;
        this.dUI84 = Float.NaN;
    }
}
