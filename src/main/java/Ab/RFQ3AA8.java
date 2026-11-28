package Ab;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 implements XbU7b {
    public final KClass aXYSYCVY;
    public final String eLbhX59K;
    public final XbU7b eszJ2B0a;

    public RFQ3AA8(XbU7b original, KClass kClass) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        this.eszJ2B0a = original;
        this.aXYSYCVY = kClass;
        this.eLbhX59K = original.oZ7qYn() + Typography.less + kClass.getSimpleName() + Typography.greater;
    }

    @Override // Ab.XbU7b
    public boolean aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    @Override // Ab.XbU7b
    public List dUI84(int i10) {
        return this.eszJ2B0a.dUI84(i10);
    }

    @Override // Ab.XbU7b
    public int eLbhX59K(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.eszJ2B0a.eLbhX59K(name);
    }

    public boolean equals(Object obj) {
        RFQ3AA8 rfq3aa8 = obj instanceof RFQ3AA8 ? (RFQ3AA8) obj : null;
        return rfq3aa8 != null && Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(rfq3aa8.aXYSYCVY, this.aXYSYCVY);
    }

    @Override // Ab.XbU7b
    public List getAnnotations() {
        return this.eszJ2B0a.getAnnotations();
    }

    @Override // Ab.XbU7b
    public VVpVRy getKind() {
        return this.eszJ2B0a.getKind();
    }

    public int hashCode() {
        return (this.aXYSYCVY.hashCode() * 31) + oZ7qYn().hashCode();
    }

    @Override // Ab.XbU7b
    public boolean isInline() {
        return this.eszJ2B0a.isInline();
    }

    @Override // Ab.XbU7b
    public int ivfTYNl() {
        return this.eszJ2B0a.ivfTYNl();
    }

    @Override // Ab.XbU7b
    public String oZ7qYn() {
        return this.eLbhX59K;
    }

    @Override // Ab.XbU7b
    public String osx7Pl0E(int i10) {
        return this.eszJ2B0a.osx7Pl0E(i10);
    }

    @Override // Ab.XbU7b
    public boolean rjljd6i(int i10) {
        return this.eszJ2B0a.rjljd6i(i10);
    }

    public String toString() {
        return "ContextDescriptor(kClass: " + this.aXYSYCVY + ", original: " + this.eszJ2B0a + ')';
    }

    @Override // Ab.XbU7b
    public XbU7b zDWsfFRp(int i10) {
        return this.eszJ2B0a.zDWsfFRp(i10);
    }
}
