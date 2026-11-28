package xt;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static final LNd998w eszJ2B0a = new AAnYcst();

    public static byte[] aXYSYCVY(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((bArr.length / 4) * 3);
        try {
            eszJ2B0a.decode(bArr, 0, bArr.length, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            throw new RFQ3AA8("unable to decode base64 data: " + e10.getMessage(), e10);
        }
    }

    public static byte[] eLbhX59K(byte[] bArr) {
        return zDWsfFRp(bArr, 0, bArr.length);
    }

    public static byte[] eszJ2B0a(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((str.length() / 4) * 3);
        try {
            eszJ2B0a.decode(str, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            throw new RFQ3AA8("unable to decode base64 string: " + e10.getMessage(), e10);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static byte[] zDWsfFRp(byte[] bArr, int i10, int i11) {
        LNd998w lNd998w = eszJ2B0a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(lNd998w.getEncodedLength(i11));
        try {
            lNd998w.encode(bArr, i10, i11, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            throw new N1vNRFSd("exception encoding base64 string: " + e10.getMessage(), e10);
        }
    }
}
