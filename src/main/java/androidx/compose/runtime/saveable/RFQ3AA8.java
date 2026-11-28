package androidx.compose.runtime.saveable;

import androidx.compose.runtime.B7jyquGm;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements Bv3FS, B7jyquGm {
    public W7Cnq5.MY3jR fdmP9GD;
    public String gmzPK;
    public JQAVH njNibPNp;
    public W7Cnq5 vo5p9AUA;
    public final Function0 vskcqLTQ = new MY3jR();
    public Object[] xINpNt2d;
    public Object zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            JQAVH jqavh = RFQ3AA8.this.njNibPNp;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            Object obj = rfq3aa8.zYD7SXW6;
            if (obj != null) {
                return jqavh.eszJ2B0a(rfq3aa8, obj);
            }
            throw new IllegalArgumentException("Value should be initialized");
        }
    }

    public RFQ3AA8(JQAVH jqavh, W7Cnq5 w7Cnq5, String str, Object obj, Object[] objArr) {
        this.njNibPNp = jqavh;
        this.vo5p9AUA = w7Cnq5;
        this.gmzPK = str;
        this.zYD7SXW6 = obj;
        this.xINpNt2d = objArr;
    }

    @Override // androidx.compose.runtime.saveable.Bv3FS
    public boolean eszJ2B0a(Object obj) {
        W7Cnq5 w7Cnq5 = this.vo5p9AUA;
        return w7Cnq5 == null || w7Cnq5.eszJ2B0a(obj);
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
        W7Cnq5.MY3jR mY3jR = this.fdmP9GD;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        W7Cnq5.MY3jR mY3jR = this.fdmP9GD;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
        ivfTYNl();
    }

    public final void osx7Pl0E(JQAVH jqavh, W7Cnq5 w7Cnq5, String str, Object obj, Object[] objArr) {
        boolean z10;
        boolean z11 = true;
        if (this.vo5p9AUA != w7Cnq5) {
            this.vo5p9AUA = w7Cnq5;
            z10 = true;
        } else {
            z10 = false;
        }
        if (Intrinsics.areEqual(this.gmzPK, str)) {
            z11 = z10;
        } else {
            this.gmzPK = str;
        }
        this.njNibPNp = jqavh;
        this.zYD7SXW6 = obj;
        this.xINpNt2d = objArr;
        W7Cnq5.MY3jR mY3jR = this.fdmP9GD;
        if (mY3jR == null || !z11) {
            return;
        }
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
        this.fdmP9GD = null;
        ivfTYNl();
    }

    public final Object zDWsfFRp(Object[] objArr) {
        if (Arrays.equals(objArr, this.xINpNt2d)) {
            return this.zYD7SXW6;
        }
        return null;
    }

    private final void ivfTYNl() {
        W7Cnq5 w7Cnq5 = this.vo5p9AUA;
        if (this.fdmP9GD == null) {
            if (w7Cnq5 != null) {
                AAnYcst.zDWsfFRp(w7Cnq5, this.vskcqLTQ.invoke());
                this.fdmP9GD = w7Cnq5.aXYSYCVY(this.gmzPK, this.vskcqLTQ);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("entry(" + this.fdmP9GD + fhlIYZ.cLOfIFH).toString());
    }
}
