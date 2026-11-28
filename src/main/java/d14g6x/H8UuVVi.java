package d14g6x;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class H8UuVVi implements wtq3v5k.XbU7b {
    public static final wjvz9nzo.GU39Hcg zPJpxWz = new wjvz9nzo.GU39Hcg(50);
    public final hw7y7j.AAnYcst aXYSYCVY;
    public final Class dUI84;
    public final wtq3v5k.XbU7b eLbhX59K;
    public final int ivfTYNl;
    public final wtq3v5k.HicDZW oZ7qYn;
    public final int osx7Pl0E;
    public final wtq3v5k.VVpVRy rjljd6i;
    public final wtq3v5k.XbU7b zDWsfFRp;

    public H8UuVVi(hw7y7j.AAnYcst aAnYcst, wtq3v5k.XbU7b xbU7b, wtq3v5k.XbU7b xbU7b2, int i10, int i11, wtq3v5k.VVpVRy vVpVRy, Class cls, wtq3v5k.HicDZW hicDZW) {
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = xbU7b;
        this.zDWsfFRp = xbU7b2;
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
        this.rjljd6i = vVpVRy;
        this.dUI84 = cls;
        this.oZ7qYn = hicDZW;
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.aXYSYCVY.zDWsfFRp(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.ivfTYNl).putInt(this.osx7Pl0E).array();
        this.zDWsfFRp.aXYSYCVY(messageDigest);
        this.eLbhX59K.aXYSYCVY(messageDigest);
        messageDigest.update(bArr);
        wtq3v5k.VVpVRy vVpVRy = this.rjljd6i;
        if (vVpVRy != null) {
            vVpVRy.aXYSYCVY(messageDigest);
        }
        this.oZ7qYn.aXYSYCVY(messageDigest);
        messageDigest.update(eLbhX59K());
        this.aXYSYCVY.put(bArr);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final byte[] eLbhX59K() {
        wjvz9nzo.GU39Hcg gU39Hcg = zPJpxWz;
        byte[] bArr = (byte[]) gU39Hcg.dUI84(this.dUI84);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.dUI84.getName().getBytes(wtq3v5k.XbU7b.eszJ2B0a);
        gU39Hcg.qLLw0g(this.dUI84, bytes);
        return bytes;
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        if (obj instanceof H8UuVVi) {
            H8UuVVi h8UuVVi = (H8UuVVi) obj;
            if (this.osx7Pl0E == h8UuVVi.osx7Pl0E && this.ivfTYNl == h8UuVVi.ivfTYNl && wjvz9nzo.Bv3FS.ivfTYNl(this.rjljd6i, h8UuVVi.rjljd6i) && this.dUI84.equals(h8UuVVi.dUI84) && this.eLbhX59K.equals(h8UuVVi.eLbhX59K) && this.zDWsfFRp.equals(h8UuVVi.zDWsfFRp) && this.oZ7qYn.equals(h8UuVVi.oZ7qYn)) {
                return true;
            }
        }
        return false;
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        int iHashCode = (((((this.eLbhX59K.hashCode() * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl) * 31) + this.osx7Pl0E;
        wtq3v5k.VVpVRy vVpVRy = this.rjljd6i;
        if (vVpVRy != null) {
            iHashCode = (iHashCode * 31) + vVpVRy.hashCode();
        }
        return (((iHashCode * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.eLbhX59K + ", signature=" + this.zDWsfFRp + ", width=" + this.ivfTYNl + ", height=" + this.osx7Pl0E + ", decodedResourceClass=" + this.dUI84 + ", transformation='" + this.rjljd6i + "', options=" + this.oZ7qYn + '}';
    }
}
