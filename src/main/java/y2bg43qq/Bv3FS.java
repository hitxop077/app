package y2bg43qq;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS {
    public String aXYSYCVY;
    public List eLbhX59K;
    public final byte[] eszJ2B0a;

    public Bv3FS(byte[] bArr) {
        this.eszJ2B0a = bArr;
    }

    public static int aXYSYCVY(byte[] bArr, byte[] bArr2) {
        if (bArr == bArr2) {
            return 0;
        }
        if (bArr == null) {
            return -1;
        }
        if (bArr2 == null) {
            return 1;
        }
        for (int i10 = 0; i10 < Math.min(bArr.length, bArr2.length); i10++) {
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            if (b10 != b11) {
                return b10 - b11;
            }
        }
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return 0;
    }

    public static Bv3FS eLbhX59K(String str, List list) {
        return new Bv3FS(zDWsfFRp(str, list), str, list);
    }

    public static Bv3FS ivfTYNl(byte[] bArr) {
        return new Bv3FS(bArr);
    }

    public static byte[] zDWsfFRp(String str, List list) throws IOException {
        Collections.sort(list, new Comparator() { // from class: y2bg43qq.Lx1jI
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Bv3FS.aXYSYCVY((byte[]) obj, (byte[]) obj2);
            }
        });
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeUTF(str);
        dataOutputStream.writeInt(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            byte[] bArr = (byte[]) it2.next();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    public String dUI84() throws IOException {
        oZ7qYn();
        String str = this.aXYSYCVY;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Bv3FS.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.eszJ2B0a, ((Bv3FS) obj).eszJ2B0a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.eszJ2B0a);
    }

    public final void oZ7qYn() throws IOException {
        if (this.aXYSYCVY != null) {
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(this.eszJ2B0a));
        this.aXYSYCVY = dataInputStream.readUTF();
        int i10 = dataInputStream.readInt();
        this.eLbhX59K = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = dataInputStream.readInt();
            byte[] bArr = new byte[i12];
            if (dataInputStream.read(bArr) != i12) {
                throw new IllegalStateException("Could not read fingerprint");
            }
            this.eLbhX59K.add(bArr);
        }
    }

    public byte[] osx7Pl0E(int i10) throws IOException {
        oZ7qYn();
        List list = this.eLbhX59K;
        if (list != null) {
            return Arrays.copyOf((byte[]) list.get(i10), ((byte[]) this.eLbhX59K.get(i10)).length);
        }
        throw new IllegalStateException();
    }

    public byte[] rjljd6i() {
        byte[] bArr = this.eszJ2B0a;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public Bv3FS(byte[] bArr, String str, List list) {
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = str;
        this.eLbhX59K = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            byte[] bArr2 = (byte[]) it2.next();
            this.eLbhX59K.add(Arrays.copyOf(bArr2, bArr2.length));
        }
    }
}
