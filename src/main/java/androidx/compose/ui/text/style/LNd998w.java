package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BcXKTU;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements SFMiYa {
    public final long aXYSYCVY;

    public /* synthetic */ LNd998w(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LNd998w) && ANa7XE.yxejkub(this.aXYSYCVY, ((LNd998w) obj).aXYSYCVY);
    }

    @Override // androidx.compose.ui.text.style.SFMiYa
    public float eszJ2B0a() {
        return ANa7XE.mTWLV(zDWsfFRp());
    }

    public int hashCode() {
        return ANa7XE.n84TFkA9(this.aXYSYCVY);
    }

    @Override // androidx.compose.ui.text.style.SFMiYa
    public BcXKTU ivfTYNl() {
        return null;
    }

    public String toString() {
        return "ColorStyle(value=" + ((Object) ANa7XE.bsO5Vo(this.aXYSYCVY)) + ')';
    }

    @Override // androidx.compose.ui.text.style.SFMiYa
    public long zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public LNd998w(long j10) {
        this.aXYSYCVY = j10;
        if (j10 == 16) {
            throw new IllegalArgumentException(jGfEYZZVjlBl.oDDXLoRaoI);
        }
    }
}
