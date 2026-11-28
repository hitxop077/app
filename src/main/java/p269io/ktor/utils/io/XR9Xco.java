package p269io.ktor.utils.io;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XR9Xco implements Externalizable {
    public static final MY3jR Companion = new MY3jR(null);
    private static final long serialVersionUID = 0;
    private RkdvoZ serializer;
    private Object value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public XR9Xco(RkdvoZ rkdvoZ, Object obj) {
        this.serializer = rkdvoZ;
        this.value = obj;
    }

    private final Object readResolve() {
        Object obj = this.value;
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput in2) throws ClassNotFoundException, IOException {
        Intrinsics.checkNotNullParameter(in2, "in");
        Object object = in2.readObject();
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type io.ktor.utils.io.JvmSerializer<T of io.ktor.utils.io.DefaultJvmSerializerReplacement>");
        RkdvoZ rkdvoZ = (RkdvoZ) object;
        this.serializer = rkdvoZ;
        Intrinsics.checkNotNull(rkdvoZ);
        Object object2 = in2.readObject();
        Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type kotlin.ByteArray");
        this.value = rkdvoZ.jvmDeserialize((byte[]) object2);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeObject(this.serializer);
        RkdvoZ rkdvoZ = this.serializer;
        Intrinsics.checkNotNull(rkdvoZ);
        Object obj = this.value;
        Intrinsics.checkNotNull(obj);
        out.writeObject(rkdvoZ.jvmSerialize(obj));
    }

    public XR9Xco() {
        this(null, null);
    }
}
