package zvuu85k0;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final DataOutputStream aXYSYCVY;
    public final ByteArrayOutputStream eszJ2B0a;

    public AAnYcst() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(ConstantsKt.MINIMUM_BLOCK_SIZE);
        this.eszJ2B0a = byteArrayOutputStream;
        this.aXYSYCVY = new DataOutputStream(byteArrayOutputStream);
    }

    public static void aXYSYCVY(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] eszJ2B0a(EventMessage eventMessage) {
        this.eszJ2B0a.reset();
        try {
            aXYSYCVY(this.aXYSYCVY, eventMessage.njNibPNp);
            String str = eventMessage.vo5p9AUA;
            if (str == null) {
                str = "";
            }
            aXYSYCVY(this.aXYSYCVY, str);
            this.aXYSYCVY.writeLong(eventMessage.gmzPK);
            this.aXYSYCVY.writeLong(eventMessage.zYD7SXW6);
            this.aXYSYCVY.write(eventMessage.xINpNt2d);
            this.aXYSYCVY.flush();
            return this.eszJ2B0a.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}
