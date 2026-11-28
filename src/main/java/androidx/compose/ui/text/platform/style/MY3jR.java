package androidx.compose.ui.text.platform.style;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.ui.graphics.C0PPI;
import androidx.compose.ui.graphics.DVb0tc;
import androidx.compose.ui.graphics.ZCSXESq;
import androidx.compose.ui.graphics.ZTkvew3;
import androidx.compose.ui.graphics.drawscope.JQAVH;
import androidx.compose.ui.graphics.drawscope.Lx1jI;
import androidx.compose.ui.graphics.drawscope.W7Cnq5;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends CharacterStyle implements UpdateAppearance {
    public final W7Cnq5 njNibPNp;

    public MY3jR(W7Cnq5 w7Cnq5) {
        this.njNibPNp = w7Cnq5;
    }

    public final Paint.Join aXYSYCVY(int i10) {
        ZCSXESq.MY3jR mY3jR = ZCSXESq.eszJ2B0a;
        if (ZCSXESq.ivfTYNl(i10, mY3jR.aXYSYCVY())) {
            return Paint.Join.MITER;
        }
        if (ZCSXESq.ivfTYNl(i10, mY3jR.eLbhX59K())) {
            return Paint.Join.ROUND;
        }
        return ZCSXESq.ivfTYNl(i10, mY3jR.eszJ2B0a()) ? Paint.Join.BEVEL : Paint.Join.MITER;
    }

    public final Paint.Cap eszJ2B0a(int i10) {
        DVb0tc.MY3jR mY3jR = DVb0tc.eszJ2B0a;
        if (DVb0tc.ivfTYNl(i10, mY3jR.eszJ2B0a())) {
            return Paint.Cap.BUTT;
        }
        if (DVb0tc.ivfTYNl(i10, mY3jR.aXYSYCVY())) {
            return Paint.Cap.ROUND;
        }
        return DVb0tc.ivfTYNl(i10, mY3jR.eLbhX59K()) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            W7Cnq5 w7Cnq5 = this.njNibPNp;
            if (Intrinsics.areEqual(w7Cnq5, JQAVH.eszJ2B0a)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (w7Cnq5 instanceof Lx1jI) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((Lx1jI) this.njNibPNp).osx7Pl0E());
                textPaint.setStrokeMiter(((Lx1jI) this.njNibPNp).zDWsfFRp());
                textPaint.setStrokeJoin(aXYSYCVY(((Lx1jI) this.njNibPNp).eLbhX59K()));
                textPaint.setStrokeCap(eszJ2B0a(((Lx1jI) this.njNibPNp).aXYSYCVY()));
                C0PPI c0ppiIvfTYNl = ((Lx1jI) this.njNibPNp).ivfTYNl();
                textPaint.setPathEffect(c0ppiIvfTYNl != null ? ZTkvew3.aXYSYCVY(c0ppiIvfTYNl) : null);
            }
        }
    }
}
