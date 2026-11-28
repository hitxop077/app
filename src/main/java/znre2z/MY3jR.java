package znre2z;

import android.content.res.AssetManager;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytm.network.utils.RedirectTrail;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class MY3jR {
    public static final HashMap[] ajI4U;
    public static final N1vNRFSd[] akPTh9t;
    public static final Pattern asrpyB;
    public static final Pattern ax4dV;
    public static final N1vNRFSd baBvqf;
    public static final SimpleDateFormat bzHsCEa;
    public static final N1vNRFSd[][] cn2fu;
    public static final N1vNRFSd[] dhljW;
    public static final HashMap[] e13FQ6;
    public static final SimpleDateFormat gOqrBax;
    public static final N1vNRFSd[] gbFHS2;
    public static final N1vNRFSd[] htsFy;
    public static final HashMap iQPti;
    public static final Pattern k1RnCK1W;
    public static final N1vNRFSd[] oFBLnx7;
    public static final N1vNRFSd[] oqgjooY;
    public static final byte[] pGHyP;
    public static final Pattern pIeOLUO0;
    public static final N1vNRFSd[] pXVfQS;
    public static final N1vNRFSd[] qCP0O;
    public static final Charset rCZ0V;
    public static final N1vNRFSd[] supclA;
    public static final Set yRhi0ouT;
    public static final byte[] zgyCN88q;
    public static final N1vNRFSd[] zlPyDfl;
    public FileDescriptor aXYSYCVY;
    public boolean bsO5Vo;
    public Set dUI84;
    public AssetManager.AssetInputStream eLbhX59K;
    public String eszJ2B0a;
    public boolean ivfTYNl;
    public int jAM6dcNA;
    public int mTWLV;
    public LNd998w n84TFkA9;
    public ByteOrder oZ7qYn;
    public final HashMap[] osx7Pl0E;
    public boolean oyaOvpOs;
    public int q1ORKN;
    public boolean qLLw0g;
    public int rJCQt16;
    public boolean rjljd6i;
    public int rtsRj;
    public int uTIfLNK0;
    public byte[] uYRSwDm;
    public int yxejkub;
    public int zDWsfFRp;
    public boolean zPJpxWz;
    public static final boolean sMxPLer = Log.isLoggable("ExifInterface", 3);
    public static final List c1pvtY = Arrays.asList(1, 6, 3, 8);
    public static final List eImdmIyv = Arrays.asList(2, 7, 4, 5);
    public static final int[] mK94T = {8, 8, 8};
    public static final int[] eTQUrp = {4};
    public static final int[] nyeBEo = {8};
    public static final byte[] wtGiK9b = {-1, -40, -1};
    public static final byte[] jdF33N = {102, 116, 121, 112};
    public static final byte[] gA0EO = {109, 105, 102, 49};
    public static final byte[] fk0tr = {104, 101, 105, 99};
    public static final byte[] z3luKc = {97, 118, 105, 102};
    public static final byte[] egsKh = {97, 118, 105, 115};
    public static final byte[] ceTXybVl = {79, 76, 89, 77, 80, 0};
    public static final byte[] d3penA = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] f4bPf = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] myMyVU = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
    public static final byte[] sgXstV = {82, 73, 70, 70};
    public static final byte[] ydGaB1bU = {87, 69, 66, 80};
    public static final byte[] aNB31q = {69, 88, 73, 70};
    public static final byte[] fIz14cTt = {-99, 1, 42};
    public static final byte[] sVizei = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] m7KrVcu = "VP8L".getBytes(Charset.defaultCharset());
    public static final byte[] rrOpSI = "VP8 ".getBytes(Charset.defaultCharset());
    public static final byte[] hOK23P5 = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] yiLiUsMh = "ANMF".getBytes(Charset.defaultCharset());
    public static final String[] jNLC3lHE = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, "IFD"};
    public static final int[] kOOHmYh = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] wZvYQ = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class LNd998w {
        public final int aXYSYCVY;
        public final long eLbhX59K;
        public final int eszJ2B0a;
        public final byte[] zDWsfFRp;

        public LNd998w(int i10, int i11, byte[] bArr) {
            this(i10, i11, -1L, bArr);
        }

        public static LNd998w aXYSYCVY(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[MY3jR.kOOHmYh[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d10 : dArr) {
                byteBufferWrap.putDouble(d10);
            }
            return new LNd998w(12, dArr.length, byteBufferWrap.array());
        }

        public static LNd998w dUI84(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[MY3jR.kOOHmYh[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j10 : jArr) {
                byteBufferWrap.putInt((int) j10);
            }
            return new LNd998w(4, jArr.length, byteBufferWrap.array());
        }

        public static LNd998w eLbhX59K(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[MY3jR.kOOHmYh[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putInt(i10);
            }
            return new LNd998w(9, iArr.length, byteBufferWrap.array());
        }

        public static LNd998w eszJ2B0a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new LNd998w(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(MY3jR.rCZ0V);
            return new LNd998w(1, bytes.length, bytes);
        }

        public static LNd998w ivfTYNl(String str) {
            byte[] bytes = (str + (char) 0).getBytes(MY3jR.rCZ0V);
            return new LNd998w(2, bytes.length, bytes);
        }

        public static LNd998w oZ7qYn(XbU7b xbU7b, ByteOrder byteOrder) {
            return rjljd6i(new XbU7b[]{xbU7b}, byteOrder);
        }

        public static LNd998w osx7Pl0E(long j10, ByteOrder byteOrder) {
            return dUI84(new long[]{j10}, byteOrder);
        }

        public static LNd998w qLLw0g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[MY3jR.kOOHmYh[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putShort((short) i10);
            }
            return new LNd998w(3, iArr.length, byteBufferWrap.array());
        }

        public static LNd998w rjljd6i(XbU7b[] xbU7bArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[MY3jR.kOOHmYh[5] * xbU7bArr.length]);
            byteBufferWrap.order(byteOrder);
            for (XbU7b xbU7b : xbU7bArr) {
                byteBufferWrap.putInt((int) xbU7b.eszJ2B0a);
                byteBufferWrap.putInt((int) xbU7b.aXYSYCVY);
            }
            return new LNd998w(5, xbU7bArr.length, byteBufferWrap.array());
        }

        public static LNd998w zDWsfFRp(XbU7b[] xbU7bArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[MY3jR.kOOHmYh[10] * xbU7bArr.length]);
            byteBufferWrap.order(byteOrder);
            for (XbU7b xbU7b : xbU7bArr) {
                byteBufferWrap.putInt((int) xbU7b.eszJ2B0a);
                byteBufferWrap.putInt((int) xbU7b.aXYSYCVY);
            }
            return new LNd998w(10, xbU7bArr.length, byteBufferWrap.array());
        }

        public static LNd998w zPJpxWz(int i10, ByteOrder byteOrder) {
            return qLLw0g(new int[]{i10}, byteOrder);
        }

        public int mTWLV() {
            return MY3jR.kOOHmYh[this.eszJ2B0a] * this.aXYSYCVY;
        }

        public double q1ORKN(ByteOrder byteOrder) throws Throwable {
            Object objYxejkub = yxejkub(byteOrder);
            if (objYxejkub == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objYxejkub instanceof String) {
                return Double.parseDouble((String) objYxejkub);
            }
            if (objYxejkub instanceof long[]) {
                long[] jArr = (long[]) objYxejkub;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objYxejkub instanceof int[]) {
                int[] iArr = (int[]) objYxejkub;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objYxejkub instanceof double[]) {
                double[] dArr = (double[]) objYxejkub;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objYxejkub instanceof XbU7b[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            XbU7b[] xbU7bArr = (XbU7b[]) objYxejkub;
            if (xbU7bArr.length == 1) {
                return xbU7bArr[0].eszJ2B0a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String toString() {
            return "(" + MY3jR.jNLC3lHE[this.eszJ2B0a] + ", data length:" + this.zDWsfFRp.length + ")";
        }

        public int uTIfLNK0(ByteOrder byteOrder) throws Throwable {
            Object objYxejkub = yxejkub(byteOrder);
            if (objYxejkub == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objYxejkub instanceof String) {
                return Integer.parseInt((String) objYxejkub);
            }
            if (objYxejkub instanceof long[]) {
                long[] jArr = (long[]) objYxejkub;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objYxejkub instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objYxejkub;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String uYRSwDm(ByteOrder byteOrder) throws Throwable {
            Object objYxejkub = yxejkub(byteOrder);
            if (objYxejkub == null) {
                return null;
            }
            if (objYxejkub instanceof String) {
                return (String) objYxejkub;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objYxejkub instanceof long[]) {
                long[] jArr = (long[]) objYxejkub;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objYxejkub instanceof int[]) {
                int[] iArr = (int[]) objYxejkub;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objYxejkub instanceof double[]) {
                double[] dArr = (double[]) objYxejkub;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objYxejkub instanceof XbU7b[])) {
                return null;
            }
            XbU7b[] xbU7bArr = (XbU7b[]) objYxejkub;
            while (i10 < xbU7bArr.length) {
                sb2.append(xbU7bArr[i10].eszJ2B0a);
                sb2.append('/');
                sb2.append(xbU7bArr[i10].aXYSYCVY);
                i10++;
                if (i10 != xbU7bArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        public Object yxejkub(ByteOrder byteOrder) throws Throwable {
            Throwable th2;
            AAnYcst aAnYcst;
            byte b10;
            byte b11;
            int length = 0;
            AAnYcst aAnYcst2 = null;
            try {
                aAnYcst = new AAnYcst(this.zDWsfFRp);
                try {
                    aAnYcst.oZ7qYn(byteOrder);
                    switch (this.eszJ2B0a) {
                        case 1:
                        case 6:
                            byte[] bArr = this.zDWsfFRp;
                            if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                                String str = new String(bArr, MY3jR.rCZ0V);
                                try {
                                    aAnYcst.close();
                                    break;
                                } catch (IOException unused) {
                                }
                                return str;
                            }
                            String str2 = new String(new char[]{(char) (b10 + 48)});
                            try {
                                aAnYcst.close();
                                break;
                            } catch (IOException unused2) {
                            }
                            return str2;
                        case 2:
                        case 7:
                            if (this.aXYSYCVY >= MY3jR.wZvYQ.length) {
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= MY3jR.wZvYQ.length) {
                                        length = MY3jR.wZvYQ.length;
                                    } else if (this.zDWsfFRp[i10] == MY3jR.wZvYQ[i10]) {
                                        i10++;
                                    }
                                }
                            }
                            StringBuilder sb2 = new StringBuilder();
                            while (length < this.aXYSYCVY && (b11 = this.zDWsfFRp[length]) != 0) {
                                if (b11 >= 32) {
                                    sb2.append((char) b11);
                                } else {
                                    sb2.append('?');
                                }
                                length++;
                            }
                            String string = sb2.toString();
                            try {
                                aAnYcst.close();
                                break;
                            } catch (IOException unused3) {
                            }
                            return string;
                        case 3:
                            int[] iArr = new int[this.aXYSYCVY];
                            while (length < this.aXYSYCVY) {
                                iArr[length] = aAnYcst.readUnsignedShort();
                                length++;
                            }
                            try {
                                aAnYcst.close();
                                break;
                            } catch (IOException unused4) {
                            }
                            return iArr;
                        case 4:
                            long[] jArr = new long[this.aXYSYCVY];
                            while (length < this.aXYSYCVY) {
                                jArr[length] = aAnYcst.dUI84();
                                length++;
                            }
                            try {
                                aAnYcst.close();
                                break;
                            } catch (IOException unused5) {
                            }
                            return jArr;
                        case 5:
                            XbU7b[] xbU7bArr = new XbU7b[this.aXYSYCVY];
                            while (length < this.aXYSYCVY) {
                                xbU7bArr[length] = new XbU7b(aAnYcst.dUI84(), aAnYcst.dUI84(), null);
                                length++;
                            }
                            try {
                                aAnYcst.close();
                                break;
                            } catch (IOException unused6) {
                            }
                            return xbU7bArr;
                        case 8:
                            int[] iArr2 = new int[this.aXYSYCVY];
                            while (length < this.aXYSYCVY) {
                                iArr2[length] = aAnYcst.readShort();
                                length++;
                            }
                            try {
                                aAnYcst.close();
                                break;
                            } catch (IOException unused7) {
                            }
                            return iArr2;
                        case 9:
                            int[] iArr3 = new int[this.aXYSYCVY];
                            while (length < this.aXYSYCVY) {
                                iArr3[length] = aAnYcst.readInt();
                                length++;
                            }
                            try {
                                aAnYcst.close();
                                break;
                            } catch (IOException unused8) {
                            }
                            return iArr3;
                        case 10:
                            XbU7b[] xbU7bArr2 = new XbU7b[this.aXYSYCVY];
                            while (length < this.aXYSYCVY) {
                                xbU7bArr2[length] = new XbU7b(aAnYcst.readInt(), aAnYcst.readInt(), null);
                                length++;
                            }
                            try {
                                aAnYcst.close();
                                break;
                            } catch (IOException unused9) {
                            }
                            return xbU7bArr2;
                        case 11:
                            double[] dArr = new double[this.aXYSYCVY];
                            while (length < this.aXYSYCVY) {
                                dArr[length] = aAnYcst.readFloat();
                                length++;
                            }
                            try {
                                aAnYcst.close();
                                break;
                            } catch (IOException unused10) {
                            }
                            return dArr;
                        case 12:
                            double[] dArr2 = new double[this.aXYSYCVY];
                            while (length < this.aXYSYCVY) {
                                dArr2[length] = aAnYcst.readDouble();
                                length++;
                            }
                            try {
                                aAnYcst.close();
                                break;
                            } catch (IOException unused11) {
                            }
                            return dArr2;
                        default:
                            try {
                                aAnYcst.close();
                                break;
                            } catch (IOException unused12) {
                            }
                            return null;
                    }
                } catch (IOException unused13) {
                    if (aAnYcst != null) {
                        try {
                            aAnYcst.close();
                        } catch (IOException unused14) {
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    th2 = th3;
                    aAnYcst2 = aAnYcst;
                    if (aAnYcst2 == null) {
                        throw th2;
                    }
                    try {
                        aAnYcst2.close();
                        throw th2;
                    } catch (IOException unused15) {
                        throw th2;
                    }
                }
            } catch (IOException unused16) {
                aAnYcst = null;
            } catch (Throwable th4) {
                th2 = th4;
            }
        }

        public LNd998w(int i10, int i11, long j10, byte[] bArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = j10;
            this.zDWsfFRp = bArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 extends FilterOutputStream {
        public final DataOutputStream njNibPNp;
        public ByteOrder vo5p9AUA;

        public RFQ3AA8(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.njNibPNp = new DataOutputStream(outputStream);
            this.vo5p9AUA = byteOrder;
        }

        public void dUI84(short s10) throws IOException {
            ByteOrder byteOrder = this.vo5p9AUA;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.njNibPNp.write(s10 & 255);
                this.njNibPNp.write((s10 >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.njNibPNp.write((s10 >>> 8) & 255);
                this.njNibPNp.write(s10 & 255);
            }
        }

        public void eszJ2B0a(ByteOrder byteOrder) {
            this.vo5p9AUA = byteOrder;
        }

        public void ivfTYNl(int i10) throws IOException {
            this.njNibPNp.write(i10);
        }

        public void oZ7qYn(long j10) throws IOException {
            if (j10 > 4294967295L) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
            }
            osx7Pl0E((int) j10);
        }

        public void osx7Pl0E(int i10) throws IOException {
            ByteOrder byteOrder = this.vo5p9AUA;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.njNibPNp.write(i10 & 255);
                this.njNibPNp.write((i10 >>> 8) & 255);
                this.njNibPNp.write((i10 >>> 16) & 255);
                this.njNibPNp.write((i10 >>> 24) & 255);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.njNibPNp.write((i10 >>> 24) & 255);
                this.njNibPNp.write((i10 >>> 16) & 255);
                this.njNibPNp.write((i10 >>> 8) & 255);
                this.njNibPNp.write(i10 & 255);
            }
        }

        public void rjljd6i(int i10) throws IOException {
            if (i10 > 65535) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
            }
            dUI84((short) i10);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.njNibPNp.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.njNibPNp.write(bArr, i10, i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class XbU7b {
        public final long aXYSYCVY;
        public final long eszJ2B0a;

        public /* synthetic */ XbU7b(long j10, long j11, C2404MY3jR c2404MY3jR) {
            this(j10, j11);
        }

        public static XbU7b aXYSYCVY(double d10) {
            long j10;
            long j11;
            long j12 = 1;
            if (d10 >= 9.223372036854776E18d || d10 <= -9.223372036854776E18d) {
                return new XbU7b(d10 > 0.0d ? LongCompanionObject.MAX_VALUE : Long.MIN_VALUE, 1L);
            }
            double dAbs = Math.abs(d10);
            long j13 = 0;
            long j14 = 1;
            double d11 = dAbs;
            long j15 = 0;
            while (true) {
                double d12 = d11 % 1.0d;
                long j16 = (long) (d11 - d12);
                j10 = j15 + (j16 * j12);
                j11 = (j16 * j13) + j14;
                d11 = 1.0d / d12;
                long j17 = j12;
                if (Math.abs(dAbs - (j10 / j11)) <= 1.0E-8d * dAbs) {
                    break;
                }
                j14 = j13;
                j12 = j10;
                j15 = j17;
                j13 = j11;
            }
            if (d10 < 0.0d) {
                j10 = -j10;
            }
            return new XbU7b(j10, j11);
        }

        public double eszJ2B0a() {
            return this.eszJ2B0a / this.aXYSYCVY;
        }

        public String toString() {
            return this.eszJ2B0a + "/" + this.aXYSYCVY;
        }

        public XbU7b(long j10, long j11) {
            if (j11 == 0) {
                this.eszJ2B0a = 0L;
                this.aXYSYCVY = 1L;
            } else {
                this.eszJ2B0a = j10;
                this.aXYSYCVY = j11;
            }
        }
    }

    static {
        N1vNRFSd[] n1vNRFSdArr = {new N1vNRFSd("NewSubfileType", 254, 4), new N1vNRFSd("SubfileType", 255, 4), new N1vNRFSd("ImageWidth", 256, 3, 4), new N1vNRFSd("ImageLength", 257, 3, 4), new N1vNRFSd("BitsPerSample", 258, 3), new N1vNRFSd("Compression", 259, 3), new N1vNRFSd("PhotometricInterpretation", 262, 3), new N1vNRFSd("ImageDescription", 270, 2), new N1vNRFSd("Make", 271, 2), new N1vNRFSd("Model", 272, 2), new N1vNRFSd("StripOffsets", 273, 3, 4), new N1vNRFSd("Orientation", 274, 3), new N1vNRFSd("SamplesPerPixel", 277, 3), new N1vNRFSd("RowsPerStrip", 278, 3, 4), new N1vNRFSd("StripByteCounts", 279, 3, 4), new N1vNRFSd("XResolution", 282, 5), new N1vNRFSd("YResolution", SFMiYa.FINISH_ACTIVITY, 5), new N1vNRFSd("PlanarConfiguration", 284, 3), new N1vNRFSd("ResolutionUnit", 296, 3), new N1vNRFSd("TransferFunction", 301, 3), new N1vNRFSd("Software", 305, 2), new N1vNRFSd("DateTime", 306, 2), new N1vNRFSd("Artist", 315, 2), new N1vNRFSd("WhitePoint", 318, 5), new N1vNRFSd("PrimaryChromaticities", 319, 5), new N1vNRFSd("SubIFDPointer", 330, 4), new N1vNRFSd("JPEGInterchangeFormat", SFMiYa.SIGN_IN_SIGN_UP_EMI, 4), new N1vNRFSd("JPEGInterchangeFormatLength", SFMiYa.GET_ADDRESS_REQUEST, 4), new N1vNRFSd("YCbCrCoefficients", 529, 5), new N1vNRFSd("YCbCrSubSampling", 530, 3), new N1vNRFSd("YCbCrPositioning", 531, 3), new N1vNRFSd("ReferenceBlackWhite", SFMiYa.RESULT_CODE_AUTO_ADD, 5), new N1vNRFSd("Copyright", 33432, 2), new N1vNRFSd("ExifIFDPointer", 34665, 4), new N1vNRFSd("GPSInfoIFDPointer", 34853, 4), new N1vNRFSd("SensorTopBorder", 4, 4), new N1vNRFSd("SensorLeftBorder", 5, 4), new N1vNRFSd("SensorBottomBorder", 6, 4), new N1vNRFSd("SensorRightBorder", 7, 4), new N1vNRFSd("ISO", 23, 3), new N1vNRFSd("JpgFromRaw", 46, 7), new N1vNRFSd("Xmp", 700, 1)};
        akPTh9t = n1vNRFSdArr;
        N1vNRFSd[] n1vNRFSdArr2 = {new N1vNRFSd("ExposureTime", 33434, 5), new N1vNRFSd("FNumber", 33437, 5), new N1vNRFSd("ExposureProgram", 34850, 3), new N1vNRFSd("SpectralSensitivity", 34852, 2), new N1vNRFSd("PhotographicSensitivity", 34855, 3), new N1vNRFSd("OECF", 34856, 7), new N1vNRFSd("SensitivityType", 34864, 3), new N1vNRFSd("StandardOutputSensitivity", 34865, 4), new N1vNRFSd("RecommendedExposureIndex", 34866, 4), new N1vNRFSd("ISOSpeed", 34867, 4), new N1vNRFSd("ISOSpeedLatitudeyyy", 34868, 4), new N1vNRFSd("ISOSpeedLatitudezzz", 34869, 4), new N1vNRFSd("ExifVersion", 36864, 2), new N1vNRFSd("DateTimeOriginal", 36867, 2), new N1vNRFSd("DateTimeDigitized", 36868, 2), new N1vNRFSd("OffsetTime", 36880, 2), new N1vNRFSd("OffsetTimeOriginal", 36881, 2), new N1vNRFSd("OffsetTimeDigitized", 36882, 2), new N1vNRFSd("ComponentsConfiguration", 37121, 7), new N1vNRFSd("CompressedBitsPerPixel", 37122, 5), new N1vNRFSd("ShutterSpeedValue", 37377, 10), new N1vNRFSd("ApertureValue", 37378, 5), new N1vNRFSd("BrightnessValue", 37379, 10), new N1vNRFSd("ExposureBiasValue", 37380, 10), new N1vNRFSd("MaxApertureValue", 37381, 5), new N1vNRFSd("SubjectDistance", 37382, 5), new N1vNRFSd("MeteringMode", 37383, 3), new N1vNRFSd("LightSource", 37384, 3), new N1vNRFSd("Flash", 37385, 3), new N1vNRFSd("FocalLength", 37386, 5), new N1vNRFSd("SubjectArea", 37396, 3), new N1vNRFSd("MakerNote", 37500, 7), new N1vNRFSd("UserComment", 37510, 7), new N1vNRFSd("SubSecTime", 37520, 2), new N1vNRFSd("SubSecTimeOriginal", 37521, 2), new N1vNRFSd("SubSecTimeDigitized", 37522, 2), new N1vNRFSd("FlashpixVersion", 40960, 7), new N1vNRFSd("ColorSpace", 40961, 3), new N1vNRFSd("PixelXDimension", 40962, 3, 4), new N1vNRFSd("PixelYDimension", 40963, 3, 4), new N1vNRFSd("RelatedSoundFile", 40964, 2), new N1vNRFSd("InteroperabilityIFDPointer", 40965, 4), new N1vNRFSd("FlashEnergy", 41483, 5), new N1vNRFSd("SpatialFrequencyResponse", 41484, 7), new N1vNRFSd("FocalPlaneXResolution", 41486, 5), new N1vNRFSd("FocalPlaneYResolution", 41487, 5), new N1vNRFSd("FocalPlaneResolutionUnit", 41488, 3), new N1vNRFSd("SubjectLocation", 41492, 3), new N1vNRFSd("ExposureIndex", 41493, 5), new N1vNRFSd("SensingMethod", 41495, 3), new N1vNRFSd("FileSource", 41728, 7), new N1vNRFSd("SceneType", 41729, 7), new N1vNRFSd("CFAPattern", 41730, 7), new N1vNRFSd("CustomRendered", 41985, 3), new N1vNRFSd("ExposureMode", 41986, 3), new N1vNRFSd("WhiteBalance", 41987, 3), new N1vNRFSd("DigitalZoomRatio", 41988, 5), new N1vNRFSd("FocalLengthIn35mmFilm", 41989, 3), new N1vNRFSd("SceneCaptureType", 41990, 3), new N1vNRFSd("GainControl", 41991, 3), new N1vNRFSd("Contrast", 41992, 3), new N1vNRFSd("Saturation", 41993, 3), new N1vNRFSd("Sharpness", 41994, 3), new N1vNRFSd("DeviceSettingDescription", 41995, 7), new N1vNRFSd("SubjectDistanceRange", 41996, 3), new N1vNRFSd("ImageUniqueID", 42016, 2), new N1vNRFSd("CameraOwnerName", 42032, 2), new N1vNRFSd("BodySerialNumber", 42033, 2), new N1vNRFSd("LensSpecification", 42034, 5), new N1vNRFSd("LensMake", 42035, 2), new N1vNRFSd("LensModel", 42036, 2), new N1vNRFSd("Gamma", 42240, 5), new N1vNRFSd("DNGVersion", 50706, 1), new N1vNRFSd("DefaultCropSize", 50720, 3, 4)};
        oqgjooY = n1vNRFSdArr2;
        N1vNRFSd[] n1vNRFSdArr3 = {new N1vNRFSd("GPSVersionID", 0, 1), new N1vNRFSd("GPSLatitudeRef", 1, 2), new N1vNRFSd("GPSLatitude", 2, 5, 10), new N1vNRFSd("GPSLongitudeRef", 3, 2), new N1vNRFSd("GPSLongitude", 4, 5, 10), new N1vNRFSd("GPSAltitudeRef", 5, 1), new N1vNRFSd("GPSAltitude", 6, 5), new N1vNRFSd("GPSTimeStamp", 7, 5), new N1vNRFSd("GPSSatellites", 8, 2), new N1vNRFSd("GPSStatus", 9, 2), new N1vNRFSd("GPSMeasureMode", 10, 2), new N1vNRFSd("GPSDOP", 11, 5), new N1vNRFSd("GPSSpeedRef", 12, 2), new N1vNRFSd("GPSSpeed", 13, 5), new N1vNRFSd("GPSTrackRef", 14, 2), new N1vNRFSd("GPSTrack", 15, 5), new N1vNRFSd("GPSImgDirectionRef", 16, 2), new N1vNRFSd("GPSImgDirection", 17, 5), new N1vNRFSd("GPSMapDatum", 18, 2), new N1vNRFSd("GPSDestLatitudeRef", 19, 2), new N1vNRFSd("GPSDestLatitude", 20, 5), new N1vNRFSd("GPSDestLongitudeRef", 21, 2), new N1vNRFSd("GPSDestLongitude", 22, 5), new N1vNRFSd("GPSDestBearingRef", 23, 2), new N1vNRFSd("GPSDestBearing", 24, 5), new N1vNRFSd("GPSDestDistanceRef", 25, 2), new N1vNRFSd("GPSDestDistance", 26, 5), new N1vNRFSd("GPSProcessingMethod", 27, 7), new N1vNRFSd("GPSAreaInformation", 28, 7), new N1vNRFSd("GPSDateStamp", 29, 2), new N1vNRFSd("GPSDifferential", 30, 3), new N1vNRFSd("GPSHPositioningError", 31, 5)};
        htsFy = n1vNRFSdArr3;
        N1vNRFSd[] n1vNRFSdArr4 = {new N1vNRFSd("InteroperabilityIndex", 1, 2)};
        dhljW = n1vNRFSdArr4;
        N1vNRFSd[] n1vNRFSdArr5 = {new N1vNRFSd("NewSubfileType", 254, 4), new N1vNRFSd("SubfileType", 255, 4), new N1vNRFSd("ThumbnailImageWidth", 256, 3, 4), new N1vNRFSd("ThumbnailImageLength", 257, 3, 4), new N1vNRFSd("BitsPerSample", 258, 3), new N1vNRFSd("Compression", 259, 3), new N1vNRFSd("PhotometricInterpretation", 262, 3), new N1vNRFSd("ImageDescription", 270, 2), new N1vNRFSd("Make", 271, 2), new N1vNRFSd("Model", 272, 2), new N1vNRFSd("StripOffsets", 273, 3, 4), new N1vNRFSd("ThumbnailOrientation", 274, 3), new N1vNRFSd("SamplesPerPixel", 277, 3), new N1vNRFSd("RowsPerStrip", 278, 3, 4), new N1vNRFSd("StripByteCounts", 279, 3, 4), new N1vNRFSd("XResolution", 282, 5), new N1vNRFSd("YResolution", SFMiYa.FINISH_ACTIVITY, 5), new N1vNRFSd("PlanarConfiguration", 284, 3), new N1vNRFSd("ResolutionUnit", 296, 3), new N1vNRFSd("TransferFunction", 301, 3), new N1vNRFSd("Software", 305, 2), new N1vNRFSd("DateTime", 306, 2), new N1vNRFSd("Artist", 315, 2), new N1vNRFSd("WhitePoint", 318, 5), new N1vNRFSd("PrimaryChromaticities", 319, 5), new N1vNRFSd("SubIFDPointer", 330, 4), new N1vNRFSd("JPEGInterchangeFormat", SFMiYa.SIGN_IN_SIGN_UP_EMI, 4), new N1vNRFSd("JPEGInterchangeFormatLength", SFMiYa.GET_ADDRESS_REQUEST, 4), new N1vNRFSd("YCbCrCoefficients", 529, 5), new N1vNRFSd("YCbCrSubSampling", 530, 3), new N1vNRFSd("YCbCrPositioning", 531, 3), new N1vNRFSd("ReferenceBlackWhite", SFMiYa.RESULT_CODE_AUTO_ADD, 5), new N1vNRFSd("Copyright", 33432, 2), new N1vNRFSd("ExifIFDPointer", 34665, 4), new N1vNRFSd("GPSInfoIFDPointer", 34853, 4), new N1vNRFSd("DNGVersion", 50706, 1), new N1vNRFSd("DefaultCropSize", 50720, 3, 4)};
        pXVfQS = n1vNRFSdArr5;
        baBvqf = new N1vNRFSd("StripOffsets", 273, 3);
        N1vNRFSd[] n1vNRFSdArr6 = {new N1vNRFSd("ThumbnailImage", 256, 7), new N1vNRFSd("CameraSettingsIFDPointer", 8224, 4), new N1vNRFSd("ImageProcessingIFDPointer", 8256, 4)};
        zlPyDfl = n1vNRFSdArr6;
        N1vNRFSd[] n1vNRFSdArr7 = {new N1vNRFSd("PreviewImageStart", 257, 4), new N1vNRFSd("PreviewImageLength", 258, 4)};
        oFBLnx7 = n1vNRFSdArr7;
        N1vNRFSd[] n1vNRFSdArr8 = {new N1vNRFSd("AspectFrame", 4371, 3)};
        gbFHS2 = n1vNRFSdArr8;
        N1vNRFSd[] n1vNRFSdArr9 = {new N1vNRFSd("ColorSpace", 55, 3)};
        supclA = n1vNRFSdArr9;
        N1vNRFSd[][] n1vNRFSdArr10 = {n1vNRFSdArr, n1vNRFSdArr2, n1vNRFSdArr3, n1vNRFSdArr4, n1vNRFSdArr5, n1vNRFSdArr, n1vNRFSdArr6, n1vNRFSdArr7, n1vNRFSdArr8, n1vNRFSdArr9};
        cn2fu = n1vNRFSdArr10;
        qCP0O = new N1vNRFSd[]{new N1vNRFSd("SubIFDPointer", 330, 4), new N1vNRFSd("ExifIFDPointer", 34665, 4), new N1vNRFSd("GPSInfoIFDPointer", 34853, 4), new N1vNRFSd("InteroperabilityIFDPointer", 40965, 4), new N1vNRFSd("CameraSettingsIFDPointer", 8224, 1), new N1vNRFSd("ImageProcessingIFDPointer", 8256, 1)};
        e13FQ6 = new HashMap[n1vNRFSdArr10.length];
        ajI4U = new HashMap[n1vNRFSdArr10.length];
        yRhi0ouT = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        iQPti = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        rCZ0V = charsetForName;
        pGHyP = "Exif\u0000\u0000".getBytes(charsetForName);
        zgyCN88q = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        gOqrBax = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        bzHsCEa = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
        int i10 = 0;
        while (true) {
            N1vNRFSd[][] n1vNRFSdArr11 = cn2fu;
            if (i10 >= n1vNRFSdArr11.length) {
                HashMap map = iQPti;
                N1vNRFSd[] n1vNRFSdArr12 = qCP0O;
                map.put(Integer.valueOf(n1vNRFSdArr12[0].eszJ2B0a), 5);
                map.put(Integer.valueOf(n1vNRFSdArr12[1].eszJ2B0a), 1);
                map.put(Integer.valueOf(n1vNRFSdArr12[2].eszJ2B0a), 2);
                map.put(Integer.valueOf(n1vNRFSdArr12[3].eszJ2B0a), 3);
                map.put(Integer.valueOf(n1vNRFSdArr12[4].eszJ2B0a), 7);
                map.put(Integer.valueOf(n1vNRFSdArr12[5].eszJ2B0a), 8);
                ax4dV = Pattern.compile(".*[1-9].*");
                asrpyB = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                k1RnCK1W = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                pIeOLUO0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            e13FQ6[i10] = new HashMap();
            ajI4U[i10] = new HashMap();
            for (N1vNRFSd n1vNRFSd : n1vNRFSdArr11[i10]) {
                e13FQ6[i10].put(Integer.valueOf(n1vNRFSd.eszJ2B0a), n1vNRFSd);
                ajI4U[i10].put(n1vNRFSd.aXYSYCVY, n1vNRFSd);
            }
            i10++;
        }
    }

    public MY3jR(String str) throws Throwable {
        N1vNRFSd[][] n1vNRFSdArr = cn2fu;
        this.osx7Pl0E = new HashMap[n1vNRFSdArr.length];
        this.dUI84 = new HashSet(n1vNRFSdArr.length);
        this.oZ7qYn = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        z3luKc(str);
    }

    public static boolean aNB31q(FileDescriptor fileDescriptor) {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void ajI4U(CRC32 crc32, int i10) {
        crc32.update(i10 >>> 24);
        crc32.update(i10 >>> 16);
        crc32.update(i10 >>> 8);
        crc32.update(i10);
    }

    public static boolean d3penA(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = wtGiK9b;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    public static double dUI84(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d10 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d11 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d12 = d10 + (d11 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d12;
            }
            return -d12;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static Pair jdF33N(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairJdF33N = jdF33N(strArrSplit[0]);
            if (((Integer) pairJdF33N.first).intValue() == 2) {
                return pairJdF33N;
            }
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                Pair pairJdF33N2 = jdF33N(strArrSplit[i10]);
                int iIntValue = (((Integer) pairJdF33N2.first).equals(pairJdF33N.first) || ((Integer) pairJdF33N2.second).equals(pairJdF33N.first)) ? ((Integer) pairJdF33N.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairJdF33N.second).intValue() == -1 || !(((Integer) pairJdF33N2.first).equals(pairJdF33N.second) || ((Integer) pairJdF33N2.second).equals(pairJdF33N.second))) ? -1 : ((Integer) pairJdF33N.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairJdF33N = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairJdF33N = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairJdF33N;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j10 = Long.parseLong(str);
                    if (j10 < 0 || j10 > 65535) {
                        return j10 < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    Double.parseDouble(str);
                    return new Pair(12, -1);
                }
            } catch (NumberFormatException unused2) {
                return new Pair(2, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j11 >= 0 && j12 >= 0) {
                    if (j11 <= 2147483647L && j12 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public static boolean qCP0O(int i10) {
        return (i10 == 4 || i10 == 9 || i10 == 13 || i10 == 14) ? false : true;
    }

    public static boolean sVizei(int i10) {
        return i10 == 4 || i10 == 13 || i10 == 14;
    }

    public static int wtGiK9b(int i10) {
        if (i10 != 4) {
            return (i10 == 9 || i10 == 15 || i10 == 12 || i10 == 13) ? 2 : 1;
        }
        return 3;
    }

    public final void akPTh9t(int i10, String str, String str2) {
        if (this.osx7Pl0E[i10].isEmpty() || this.osx7Pl0E[i10].get(str) == null) {
            return;
        }
        HashMap map = this.osx7Pl0E[i10];
        map.put(str2, (LNd998w) map.get(str));
        this.osx7Pl0E[i10].remove(str);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01f6 A[Catch: all -> 0x0061, Exception -> 0x0065, TryCatch #5 {Exception -> 0x0065, all -> 0x0061, blocks: (B:7:0x0032, B:9:0x003e, B:11:0x0052, B:12:0x0054, B:80:0x01da, B:82:0x01f6, B:83:0x01ff, B:19:0x0069, B:21:0x0078, B:23:0x0080, B:25:0x0084, B:28:0x0094, B:30:0x009f, B:31:0x00a4, B:32:0x00a6, B:36:0x00b4, B:37:0x00b9, B:38:0x00bd, B:39:0x00c9, B:41:0x00d1, B:45:0x00df, B:47:0x00e7, B:50:0x00ee, B:52:0x00fd, B:54:0x010d, B:69:0x0169, B:71:0x0175, B:72:0x017c, B:74:0x01b6, B:79:0x01d3, B:76:0x01c4, B:78:0x01cc, B:55:0x0121, B:56:0x0128, B:57:0x0129, B:59:0x0133, B:61:0x0139, B:65:0x0152, B:66:0x015a, B:67:0x0161), top: B:98:0x0032 }] */
    public final void baBvqf(InputStream inputStream, OutputStream outputStream) throws Throwable {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iRCZ0V;
        boolean z10;
        if (sMxPLer) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        AAnYcst aAnYcst = new AAnYcst(inputStream, byteOrder);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(outputStream, byteOrder);
        byte[] bArr = sgXstV;
        znre2z.AAnYcst.ivfTYNl(aAnYcst, rfq3aa8, bArr.length);
        int i15 = aAnYcst.readInt();
        byte[] bArr2 = ydGaB1bU;
        aAnYcst.rjljd6i(bArr2.length);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    RFQ3AA8 rfq3aa9 = new RFQ3AA8(byteArrayOutputStream2, byteOrder);
                    int i16 = this.mTWLV;
                    if (i16 == 0) {
                        byte[] bArr3 = new byte[4];
                        aAnYcst.readFully(bArr3);
                        byte[] bArr4 = sVizei;
                        boolean z11 = true;
                        if (Arrays.equals(bArr3, bArr4)) {
                            int i17 = aAnYcst.readInt();
                            byte[] bArr5 = new byte[i17 % 2 == 1 ? i17 + 1 : i17];
                            aAnYcst.readFully(bArr5);
                            byte b10 = (byte) (bArr5[0] | 8);
                            bArr5[0] = b10;
                            boolean z12 = ((b10 >> 1) & 1) == 1;
                            rfq3aa9.write(bArr4);
                            rfq3aa9.osx7Pl0E(i17);
                            rfq3aa9.write(bArr5);
                            if (z12) {
                                oZ7qYn(aAnYcst, rfq3aa9, hOK23P5, null);
                                while (true) {
                                    byte[] bArr6 = new byte[4];
                                    try {
                                        aAnYcst.readFully(bArr6);
                                        z10 = !Arrays.equals(bArr6, yiLiUsMh);
                                    } catch (EOFException unused) {
                                        z10 = true;
                                    }
                                    if (z10) {
                                        break;
                                    } else {
                                        rjljd6i(aAnYcst, rfq3aa9, bArr6);
                                    }
                                }
                                iRCZ0V = rCZ0V(rfq3aa9);
                            } else {
                                oZ7qYn(aAnYcst, rfq3aa9, rrOpSI, m7KrVcu);
                                iRCZ0V = rCZ0V(rfq3aa9);
                            }
                        } else {
                            byte[] bArr7 = rrOpSI;
                            if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, m7KrVcu)) {
                                int i18 = aAnYcst.readInt();
                                int i19 = i18 % 2 == 1 ? i18 + 1 : i18;
                                byte[] bArr8 = new byte[3];
                                if (Arrays.equals(bArr3, bArr7)) {
                                    aAnYcst.readFully(bArr8);
                                    byte[] bArr9 = new byte[3];
                                    aAnYcst.readFully(bArr9);
                                    if (!Arrays.equals(fIz14cTt, bArr9)) {
                                        throw new IOException("Error checking VP8 signature");
                                    }
                                    i13 = aAnYcst.readInt();
                                    i10 = -1;
                                    i12 = (i13 >> 16) & 16383;
                                    i11 = i19 - 10;
                                    i14 = i13 & 16383;
                                    z11 = false;
                                } else {
                                    i10 = -1;
                                    if (!Arrays.equals(bArr3, m7KrVcu)) {
                                        i11 = i19;
                                        i12 = 0;
                                        i13 = 0;
                                        z11 = false;
                                        i14 = 0;
                                    } else {
                                        if (aAnYcst.readByte() != 47) {
                                            throw new IOException("Error checking VP8L signature");
                                        }
                                        i13 = aAnYcst.readInt();
                                        int i20 = (i13 & 16383) + 1;
                                        int i21 = ((i13 & 268419072) >>> 14) + 1;
                                        if ((i13 & 268435456) == 0) {
                                            z11 = false;
                                        }
                                        i11 = i19 - 5;
                                        i14 = i20;
                                        i12 = i21;
                                    }
                                }
                                rfq3aa9.write(bArr4);
                                rfq3aa9.osx7Pl0E(10);
                                byte[] bArr10 = new byte[10];
                                if (z11) {
                                    bArr10[0] = (byte) (bArr10[0] | 16);
                                }
                                bArr10[0] = (byte) (bArr10[0] | 8);
                                int i22 = i14 - 1;
                                int i23 = i12 - 1;
                                bArr10[4] = (byte) i22;
                                bArr10[5] = (byte) (i22 >> 8);
                                bArr10[6] = (byte) (i22 >> 16);
                                bArr10[7] = (byte) i23;
                                bArr10[8] = (byte) (i23 >> 8);
                                bArr10[9] = (byte) (i23 >> 16);
                                rfq3aa9.write(bArr10);
                                rfq3aa9.write(bArr3);
                                rfq3aa9.osx7Pl0E(i18);
                                if (Arrays.equals(bArr3, bArr7)) {
                                    rfq3aa9.write(bArr8);
                                    rfq3aa9.write(fIz14cTt);
                                    rfq3aa9.osx7Pl0E(i13);
                                } else if (Arrays.equals(bArr3, m7KrVcu)) {
                                    rfq3aa9.write(47);
                                    rfq3aa9.osx7Pl0E(i13);
                                }
                                znre2z.AAnYcst.ivfTYNl(aAnYcst, rfq3aa9, i11);
                                iRCZ0V = rCZ0V(rfq3aa9);
                            } else {
                                iRCZ0V = -1;
                                i10 = -1;
                            }
                        }
                        znre2z.AAnYcst.ivfTYNl(aAnYcst, rfq3aa9, (i15 + 8) - aAnYcst.ivfTYNl());
                        int size = byteArrayOutputStream2.size();
                        byte[] bArr11 = ydGaB1bU;
                        rfq3aa8.osx7Pl0E(size + bArr11.length);
                        rfq3aa8.write(bArr11);
                        if (iRCZ0V != i10) {
                            this.mTWLV = rfq3aa8.njNibPNp.size() + iRCZ0V;
                        }
                        byteArrayOutputStream2.writeTo(rfq3aa8);
                        znre2z.AAnYcst.zDWsfFRp(aAnYcst, rfq3aa8);
                        znre2z.AAnYcst.aXYSYCVY(byteArrayOutputStream2);
                    }
                    znre2z.AAnYcst.ivfTYNl(aAnYcst, rfq3aa9, (i16 - ((bArr.length + 4) + bArr2.length)) - 8);
                    aAnYcst.rjljd6i(4);
                    int i24 = aAnYcst.readInt();
                    if (i24 % 2 != 0) {
                        i24++;
                    }
                    aAnYcst.rjljd6i(i24);
                    iRCZ0V = rCZ0V(rfq3aa9);
                    i10 = -1;
                    znre2z.AAnYcst.ivfTYNl(aAnYcst, rfq3aa9, (i15 + 8) - aAnYcst.ivfTYNl());
                    int size2 = byteArrayOutputStream2.size();
                    byte[] bArr12 = ydGaB1bU;
                    rfq3aa8.osx7Pl0E(size2 + bArr12.length);
                    rfq3aa8.write(bArr12);
                    if (iRCZ0V != i10) {
                        this.mTWLV = rfq3aa8.njNibPNp.size() + iRCZ0V;
                    }
                    byteArrayOutputStream2.writeTo(rfq3aa8);
                    znre2z.AAnYcst.zDWsfFRp(aAnYcst, rfq3aa8);
                    znre2z.AAnYcst.aXYSYCVY(byteArrayOutputStream2);
                } catch (Exception e10) {
                    e = e10;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    znre2z.AAnYcst.aXYSYCVY(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final void bsO5Vo(W7Cnq5 w7Cnq5) throws Throwable {
        LNd998w lNd998w;
        yiLiUsMh(w7Cnq5);
        kOOHmYh(w7Cnq5, 0);
        yRhi0ouT(w7Cnq5, 0);
        yRhi0ouT(w7Cnq5, 5);
        yRhi0ouT(w7Cnq5, 4);
        iQPti();
        if (this.zDWsfFRp != 8 || (lNd998w = (LNd998w) this.osx7Pl0E[1].get("MakerNote")) == null) {
            return;
        }
        W7Cnq5 w7Cnq6 = new W7Cnq5(lNd998w.zDWsfFRp);
        w7Cnq6.oZ7qYn(this.oZ7qYn);
        w7Cnq6.rjljd6i(6);
        kOOHmYh(w7Cnq6, 9);
        LNd998w lNd998w2 = (LNd998w) this.osx7Pl0E[9].get("ColorSpace");
        if (lNd998w2 != null) {
            this.osx7Pl0E[1].put("ColorSpace", lNd998w2);
        }
    }

    public final ByteOrder bzHsCEa(AAnYcst aAnYcst) throws IOException {
        short s10 = aAnYcst.readShort();
        if (s10 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    public final void c1pvtY(W7Cnq5 w7Cnq5) throws Throwable {
        if (sMxPLer) {
            Objects.toString(w7Cnq5);
        }
        bsO5Vo(w7Cnq5);
        LNd998w lNd998w = (LNd998w) this.osx7Pl0E[0].get("JpgFromRaw");
        if (lNd998w != null) {
            mTWLV(new AAnYcst(lNd998w.zDWsfFRp), (int) lNd998w.eLbhX59K, 5);
        }
        LNd998w lNd998w2 = (LNd998w) this.osx7Pl0E[0].get("ISO");
        LNd998w lNd998w3 = (LNd998w) this.osx7Pl0E[1].get("PhotographicSensitivity");
        if (lNd998w2 == null || lNd998w3 != null) {
            return;
        }
        this.osx7Pl0E[1].put("PhotographicSensitivity", lNd998w2);
    }

    public final int ceTXybVl(byte[] bArr) throws Throwable {
        long j10;
        AAnYcst aAnYcst = null;
        try {
            AAnYcst aAnYcst2 = new AAnYcst(bArr);
            try {
                long length = aAnYcst2.readInt();
                byte[] bArr2 = new byte[4];
                aAnYcst2.readFully(bArr2);
                if (!Arrays.equals(bArr2, jdF33N)) {
                    aAnYcst2.close();
                    return 0;
                }
                if (length == 1) {
                    length = aAnYcst2.readLong();
                    j10 = 16;
                    if (length < 16) {
                        aAnYcst2.close();
                        return 0;
                    }
                } else {
                    j10 = 8;
                }
                if (length > bArr.length) {
                    length = bArr.length;
                }
                long j11 = length - j10;
                if (j11 < 8) {
                    aAnYcst2.close();
                    return 0;
                }
                byte[] bArr3 = new byte[4];
                boolean z10 = false;
                boolean z11 = false;
                boolean z12 = false;
                for (long j12 = 0; j12 < j11 / 4; j12++) {
                    try {
                        aAnYcst2.readFully(bArr3);
                        if (j12 != 1) {
                            if (Arrays.equals(bArr3, gA0EO)) {
                                z10 = true;
                            } else if (Arrays.equals(bArr3, fk0tr)) {
                                z11 = true;
                            } else if (Arrays.equals(bArr3, z3luKc) || Arrays.equals(bArr3, egsKh)) {
                                z12 = true;
                            }
                            if (!z10) {
                                continue;
                            } else {
                                if (z11) {
                                    aAnYcst2.close();
                                    return 12;
                                }
                                if (z12) {
                                    aAnYcst2.close();
                                    return 15;
                                }
                            }
                        }
                    } catch (EOFException unused) {
                        aAnYcst2.close();
                        return 0;
                    }
                }
                aAnYcst2.close();
            } catch (Exception unused2) {
                aAnYcst = aAnYcst2;
                if (aAnYcst != null) {
                    aAnYcst.close();
                }
            } catch (Throwable th2) {
                th = th2;
                aAnYcst = aAnYcst2;
                if (aAnYcst != null) {
                    aAnYcst.close();
                }
                throw th;
            }
        } catch (Exception unused3) {
        } catch (Throwable th3) {
            th = th3;
        }
        return 0;
    }

    public final void cn2fu(AAnYcst aAnYcst) throws Throwable {
        HashMap map = this.osx7Pl0E[4];
        LNd998w lNd998w = (LNd998w) map.get("Compression");
        if (lNd998w == null) {
            this.yxejkub = 6;
            gA0EO(aAnYcst, map);
            return;
        }
        int iUTIfLNK0 = lNd998w.uTIfLNK0(this.oZ7qYn);
        this.yxejkub = iUTIfLNK0;
        if (iUTIfLNK0 != 1) {
            if (iUTIfLNK0 == 6) {
                gA0EO(aAnYcst, map);
                return;
            } else if (iUTIfLNK0 != 7) {
                return;
            }
        }
        if (fIz14cTt(map)) {
            fk0tr(aAnYcst, map);
        }
    }

    public final void dhljW(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr;
        if (sMxPLer) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        AAnYcst aAnYcst = new AAnYcst(inputStream);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(outputStream, ByteOrder.BIG_ENDIAN);
        if (aAnYcst.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        rfq3aa8.ivfTYNl(-1);
        if (aAnYcst.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        rfq3aa8.ivfTYNl(-40);
        rfq3aa8.ivfTYNl(-1);
        rfq3aa8.ivfTYNl(-31);
        this.mTWLV = rCZ0V(rfq3aa8);
        if (this.n84TFkA9 != null) {
            rfq3aa8.write(-1);
            rfq3aa8.ivfTYNl(-31);
            byte[] bArr2 = zgyCN88q;
            rfq3aa8.rjljd6i(bArr2.length + 2 + this.n84TFkA9.zDWsfFRp.length);
            rfq3aa8.write(bArr2);
            rfq3aa8.write(this.n84TFkA9.zDWsfFRp);
            this.bsO5Vo = true;
        }
        byte[] bArr3 = new byte[4096];
        while (aAnYcst.readByte() == -1) {
            byte b10 = aAnYcst.readByte();
            if (b10 == -39 || b10 == -38) {
                rfq3aa8.ivfTYNl(-1);
                rfq3aa8.ivfTYNl(b10);
                znre2z.AAnYcst.zDWsfFRp(aAnYcst, rfq3aa8);
                return;
            }
            if (b10 != -31) {
                rfq3aa8.ivfTYNl(-1);
                rfq3aa8.ivfTYNl(b10);
                int unsignedShort = aAnYcst.readUnsignedShort();
                rfq3aa8.rjljd6i(unsignedShort);
                int i10 = unsignedShort - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i10 > 0) {
                    int i11 = aAnYcst.read(bArr3, 0, Math.min(i10, 4096));
                    if (i11 < 0) {
                        break;
                    }
                    rfq3aa8.write(bArr3, 0, i11);
                    i10 -= i11;
                }
            } else {
                int unsignedShort2 = aAnYcst.readUnsignedShort();
                int length = unsignedShort2 - 2;
                if (length < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr4 = zgyCN88q;
                if (length >= bArr4.length) {
                    bArr = new byte[bArr4.length];
                } else {
                    byte[] bArr5 = pGHyP;
                    bArr = length >= bArr5.length ? new byte[bArr5.length] : null;
                }
                if (bArr != null) {
                    aAnYcst.readFully(bArr);
                    if (znre2z.AAnYcst.osx7Pl0E(bArr, pGHyP) || znre2z.AAnYcst.osx7Pl0E(bArr, bArr4)) {
                        aAnYcst.rjljd6i(length - bArr.length);
                    }
                }
                rfq3aa8.ivfTYNl(-1);
                rfq3aa8.ivfTYNl(b10);
                rfq3aa8.rjljd6i(unsignedShort2);
                if (bArr != null) {
                    length -= bArr.length;
                    rfq3aa8.write(bArr);
                }
                while (length > 0) {
                    int i12 = aAnYcst.read(bArr3, 0, Math.min(length, 4096));
                    if (i12 < 0) {
                        break;
                    }
                    rfq3aa8.write(bArr3, 0, i12);
                    length -= i12;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    public final boolean eImdmIyv(W7Cnq5 w7Cnq5) throws IOException {
        byte[] bArr = pGHyP;
        byte[] bArr2 = new byte[bArr.length];
        w7Cnq5.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            return false;
        }
        byte[] bArrOsx7Pl0E = w7Cnq5.osx7Pl0E();
        this.mTWLV = bArr.length;
        jNLC3lHE(bArrOsx7Pl0E, 0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:55:? A[SYNTHETIC] */
    public byte[] eTQUrp() throws Throwable {
        Throwable th2;
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Throwable th3;
        InputStream inputStream = null;
        if (!this.rjljd6i) {
            return null;
        }
        byte[] bArr = this.uYRSwDm;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.eLbhX59K;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        znre2z.AAnYcst.aXYSYCVY(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                } catch (Exception unused) {
                    fileDescriptor = null;
                } catch (Throwable th4) {
                    inputStream = fileInputStream;
                    th2 = th4;
                    fileDescriptor = null;
                    znre2z.AAnYcst.aXYSYCVY(inputStream);
                    if (fileDescriptor == null) {
                        throw th2;
                    }
                    znre2z.AAnYcst.eszJ2B0a(fileDescriptor);
                    throw th2;
                }
                znre2z.AAnYcst.aXYSYCVY(fileInputStream);
                if (fileDescriptor != null) {
                    znre2z.AAnYcst.eszJ2B0a(fileDescriptor);
                }
                return null;
            }
            if (this.eszJ2B0a != null) {
                fileInputStream = new FileInputStream(this.eszJ2B0a);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorDup = Os.dup(this.aXYSYCVY);
                try {
                    Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = new FileInputStream(fileDescriptorDup);
                } catch (Exception unused2) {
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = null;
                } catch (Throwable th5) {
                    th3 = th5;
                    fileDescriptor = fileDescriptorDup;
                    th2 = th3;
                    znre2z.AAnYcst.aXYSYCVY(inputStream);
                    if (fileDescriptor == null) {
                        throw th2;
                    }
                    znre2z.AAnYcst.eszJ2B0a(fileDescriptor);
                    throw th2;
                }
            }
            try {
                AAnYcst aAnYcst = new AAnYcst(fileInputStream);
                aAnYcst.rjljd6i(this.q1ORKN + this.mTWLV);
                byte[] bArr2 = new byte[this.uTIfLNK0];
                aAnYcst.readFully(bArr2);
                this.uYRSwDm = bArr2;
                znre2z.AAnYcst.aXYSYCVY(fileInputStream);
                if (fileDescriptor != null) {
                    znre2z.AAnYcst.eszJ2B0a(fileDescriptor);
                }
                return bArr2;
            } catch (Exception unused3) {
            } catch (Throwable th6) {
                th3 = th6;
                inputStream = fileInputStream;
                th2 = th3;
                znre2z.AAnYcst.aXYSYCVY(inputStream);
                if (fileDescriptor == null) {
                    throw th2;
                }
                znre2z.AAnYcst.eszJ2B0a(fileDescriptor);
                throw th2;
            }
        } catch (Exception unused4) {
            fileInputStream = null;
            fileDescriptor = null;
        } catch (Throwable th7) {
            th2 = th7;
            fileDescriptor = null;
        }
    }

    public boolean egsKh() {
        int iUTIfLNK0 = uTIfLNK0("Orientation", 1);
        return iUTIfLNK0 == 2 || iUTIfLNK0 == 7 || iUTIfLNK0 == 4 || iUTIfLNK0 == 5;
    }

    public final boolean f4bPf(byte[] bArr) throws Throwable {
        AAnYcst aAnYcst = null;
        try {
            AAnYcst aAnYcst2 = new AAnYcst(bArr);
            try {
                ByteOrder byteOrderBzHsCEa = bzHsCEa(aAnYcst2);
                this.oZ7qYn = byteOrderBzHsCEa;
                aAnYcst2.oZ7qYn(byteOrderBzHsCEa);
                short s10 = aAnYcst2.readShort();
                boolean z10 = s10 == 20306 || s10 == 21330;
                aAnYcst2.close();
                return z10;
            } catch (Exception unused) {
                aAnYcst = aAnYcst2;
                if (aAnYcst != null) {
                    aAnYcst.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                aAnYcst = aAnYcst2;
                if (aAnYcst != null) {
                    aAnYcst.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean fIz14cTt(HashMap map) throws Throwable {
        LNd998w lNd998w;
        LNd998w lNd998w2 = (LNd998w) map.get("BitsPerSample");
        if (lNd998w2 == null) {
            return false;
        }
        int[] iArr = (int[]) lNd998w2.yxejkub(this.oZ7qYn);
        int[] iArr2 = mK94T;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.zDWsfFRp != 3 || (lNd998w = (LNd998w) map.get("PhotometricInterpretation")) == null) {
            return false;
        }
        int iUTIfLNK0 = lNd998w.uTIfLNK0(this.oZ7qYn);
        return (iUTIfLNK0 == 1 && Arrays.equals(iArr, nyeBEo)) || (iUTIfLNK0 == 6 && Arrays.equals(iArr, iArr2));
    }

    public final void gA0EO(AAnYcst aAnYcst, HashMap map) throws Throwable {
        LNd998w lNd998w = (LNd998w) map.get("JPEGInterchangeFormat");
        LNd998w lNd998w2 = (LNd998w) map.get("JPEGInterchangeFormatLength");
        if (lNd998w == null || lNd998w2 == null) {
            return;
        }
        int iUTIfLNK0 = lNd998w.uTIfLNK0(this.oZ7qYn);
        int iUTIfLNK1 = lNd998w2.uTIfLNK0(this.oZ7qYn);
        if (this.zDWsfFRp == 7) {
            iUTIfLNK0 += this.rJCQt16;
        }
        if (iUTIfLNK0 <= 0 || iUTIfLNK1 <= 0) {
            return;
        }
        this.rjljd6i = true;
        if (this.eszJ2B0a == null && this.eLbhX59K == null && this.aXYSYCVY == null) {
            byte[] bArr = new byte[iUTIfLNK1];
            aAnYcst.rjljd6i(iUTIfLNK0);
            aAnYcst.readFully(bArr);
            this.uYRSwDm = bArr;
        }
        this.q1ORKN = iUTIfLNK0;
        this.uTIfLNK0 = iUTIfLNK1;
    }

    public final void gOqrBax() throws Throwable {
        for (int i10 = 0; i10 < this.osx7Pl0E.length; i10++) {
            this.osx7Pl0E[i10].size();
            for (Map.Entry entry : this.osx7Pl0E[i10].entrySet()) {
                LNd998w lNd998w = (LNd998w) entry.getValue();
                lNd998w.toString();
                lNd998w.uYRSwDm(this.oZ7qYn);
            }
        }
    }

    public void gbFHS2(Location location) {
        if (location == null) {
            return;
        }
        oFBLnx7("GPSProcessingMethod", location.getProvider());
        supclA(location.getLatitude(), location.getLongitude());
        zlPyDfl(location.getAltitude());
        oFBLnx7("GPSSpeedRef", "K");
        oFBLnx7("GPSSpeed", XbU7b.aXYSYCVY((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = gOqrBax.format(new Date(location.getTime())).split("\\s+", -1);
        oFBLnx7("GPSDateStamp", strArrSplit[0]);
        oFBLnx7("GPSTimeStamp", strArrSplit[1]);
    }

    public final void hOK23P5(InputStream inputStream) throws Throwable {
        for (int i10 = 0; i10 < cn2fu.length; i10++) {
            try {
                try {
                    this.osx7Pl0E[i10] = new HashMap();
                } catch (IOException | UnsupportedOperationException unused) {
                    boolean z10 = sMxPLer;
                    ivfTYNl();
                    if (z10) {
                        gOqrBax();
                        return;
                    }
                    return;
                }
            } catch (Throwable th2) {
                ivfTYNl();
                if (sMxPLer) {
                    gOqrBax();
                }
                throw th2;
            }
        }
        if (!this.ivfTYNl) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.zDWsfFRp = jAM6dcNA(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (qCP0O(this.zDWsfFRp)) {
            W7Cnq5 w7Cnq5 = new W7Cnq5(inputStream);
            if (!this.ivfTYNl) {
                int i11 = this.zDWsfFRp;
                if (i11 == 12 || i11 == 15) {
                    yxejkub(w7Cnq5, i11);
                } else if (i11 == 7) {
                    rtsRj(w7Cnq5);
                } else if (i11 == 10) {
                    c1pvtY(w7Cnq5);
                } else {
                    bsO5Vo(w7Cnq5);
                }
            } else if (!eImdmIyv(w7Cnq5)) {
                ivfTYNl();
                if (sMxPLer) {
                    gOqrBax();
                    return;
                }
                return;
            }
            w7Cnq5.zPJpxWz(this.mTWLV);
            cn2fu(w7Cnq5);
        } else {
            AAnYcst aAnYcst = new AAnYcst(inputStream);
            int i12 = this.zDWsfFRp;
            if (i12 == 4) {
                mTWLV(aAnYcst, 0, 0);
            } else if (i12 == 13) {
                oyaOvpOs(aAnYcst);
            } else if (i12 == 9) {
                n84TFkA9(aAnYcst);
            } else if (i12 == 14) {
                nyeBEo(aAnYcst);
            }
        }
        ivfTYNl();
        if (sMxPLer) {
            gOqrBax();
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[Catch: all -> 0x00fa, Exception -> 0x00fd, TryCatch #17 {Exception -> 0x00fd, all -> 0x00fa, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x00ff), top: B:125:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff A[Catch: all -> 0x00fa, Exception -> 0x00fd, TryCatch #17 {Exception -> 0x00fd, all -> 0x00fa, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x00ff), top: B:125:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0152  */
    public void htsFy() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        Exception exc;
        FileOutputStream fileOutputStream3;
        InputStream fileInputStream2;
        Exception e10;
        FileOutputStream fileOutputStream4;
        if (!sVizei(this.zDWsfFRp)) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (this.aXYSYCVY == null && this.eszJ2B0a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.rjljd6i && this.zPJpxWz && !this.qLLw0g) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        this.oyaOvpOs = true;
        this.uYRSwDm = mK94T();
        InputStream inputStream = null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.eszJ2B0a != null) {
                fileInputStream = new FileInputStream(this.eszJ2B0a);
            } else {
                Os.lseek(this.aXYSYCVY, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.aXYSYCVY);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    znre2z.AAnYcst.zDWsfFRp(fileInputStream, fileOutputStream);
                    znre2z.AAnYcst.aXYSYCVY(fileInputStream);
                    znre2z.AAnYcst.aXYSYCVY(fileOutputStream);
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (this.eszJ2B0a != null) {
                                        fileOutputStream3 = new FileOutputStream(this.eszJ2B0a);
                                    } else {
                                        Os.lseek(this.aXYSYCVY, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream3 = new FileOutputStream(this.aXYSYCVY);
                                    }
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream3);
                                            try {
                                                int i10 = this.zDWsfFRp;
                                                if (i10 == 4) {
                                                    dhljW(bufferedInputStream, bufferedOutputStream);
                                                } else if (i10 == 13) {
                                                    pXVfQS(bufferedInputStream, bufferedOutputStream);
                                                } else if (i10 == 14) {
                                                    baBvqf(bufferedInputStream, bufferedOutputStream);
                                                }
                                                znre2z.AAnYcst.aXYSYCVY(bufferedInputStream);
                                                znre2z.AAnYcst.aXYSYCVY(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.uYRSwDm = null;
                                            } catch (Exception e11) {
                                                exc = e11;
                                                inputStream = fileInputStream3;
                                                try {
                                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                    try {
                                                        if (this.eszJ2B0a != null) {
                                                            fileOutputStream4 = new FileOutputStream(this.eszJ2B0a);
                                                        } else {
                                                            Os.lseek(this.aXYSYCVY, 0L, OsConstants.SEEK_SET);
                                                            fileOutputStream4 = new FileOutputStream(this.aXYSYCVY);
                                                        }
                                                        fileOutputStream3 = fileOutputStream4;
                                                        znre2z.AAnYcst.zDWsfFRp(fileInputStream2, fileOutputStream3);
                                                        znre2z.AAnYcst.aXYSYCVY(fileInputStream2);
                                                        znre2z.AAnYcst.aXYSYCVY(fileOutputStream3);
                                                        throw new IOException("Failed to save new file", exc);
                                                    } catch (Exception e12) {
                                                        e10 = e12;
                                                        try {
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e10);
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            inputStream = fileInputStream2;
                                                            znre2z.AAnYcst.aXYSYCVY(inputStream);
                                                            znre2z.AAnYcst.aXYSYCVY(fileOutputStream3);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        inputStream = fileInputStream2;
                                                        znre2z.AAnYcst.aXYSYCVY(inputStream);
                                                        znre2z.AAnYcst.aXYSYCVY(fileOutputStream3);
                                                        throw th;
                                                    }
                                                } catch (Exception e13) {
                                                    fileInputStream2 = inputStream;
                                                    e10 = e13;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    znre2z.AAnYcst.aXYSYCVY(inputStream);
                                                    znre2z.AAnYcst.aXYSYCVY(fileOutputStream3);
                                                    throw th;
                                                }
                                            }
                                        } catch (Exception e14) {
                                            inputStream = fileInputStream3;
                                            exc = e14;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            inputStream = bufferedInputStream;
                                            znre2z.AAnYcst.aXYSYCVY(inputStream);
                                            znre2z.AAnYcst.aXYSYCVY(0);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e15) {
                                        inputStream = fileInputStream3;
                                        exc = e15;
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    fileOutputStream2 = null;
                                    inputStream = fileInputStream3;
                                    exc = e;
                                    fileOutputStream3 = fileOutputStream2;
                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                    if (this.eszJ2B0a != null) {
                                        fileOutputStream4 = new FileOutputStream(this.eszJ2B0a);
                                    } else {
                                        Os.lseek(this.aXYSYCVY, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream4 = new FileOutputStream(this.aXYSYCVY);
                                    }
                                    fileOutputStream3 = fileOutputStream4;
                                    znre2z.AAnYcst.zDWsfFRp(fileInputStream2, fileOutputStream3);
                                    znre2z.AAnYcst.aXYSYCVY(fileInputStream2);
                                    znre2z.AAnYcst.aXYSYCVY(fileOutputStream3);
                                    throw new IOException("Failed to save new file", exc);
                                }
                            } catch (Exception e17) {
                                e = e17;
                                fileOutputStream2 = null;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            znre2z.AAnYcst.aXYSYCVY(inputStream);
                            znre2z.AAnYcst.aXYSYCVY(0);
                            if (0 == 0) {
                                fileCreateTempFile.delete();
                            }
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Exception e18) {
                    e = e18;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th8) {
                        th = th8;
                        znre2z.AAnYcst.aXYSYCVY(inputStream);
                        znre2z.AAnYcst.aXYSYCVY(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    inputStream = fileInputStream;
                    znre2z.AAnYcst.aXYSYCVY(inputStream);
                    znre2z.AAnYcst.aXYSYCVY(fileOutputStream);
                    throw th;
                }
            } catch (Exception e19) {
                e = e19;
                fileOutputStream = null;
            } catch (Throwable th10) {
                th = th10;
                fileOutputStream = null;
            }
        } catch (Exception e20) {
            e = e20;
            fileOutputStream = null;
        } catch (Throwable th11) {
            th = th11;
            fileOutputStream = null;
        }
    }

    public final void iQPti() throws Throwable {
        e13FQ6(0, 5);
        e13FQ6(0, 4);
        e13FQ6(5, 4);
        LNd998w lNd998w = (LNd998w) this.osx7Pl0E[1].get("PixelXDimension");
        LNd998w lNd998w2 = (LNd998w) this.osx7Pl0E[1].get("PixelYDimension");
        if (lNd998w != null && lNd998w2 != null) {
            this.osx7Pl0E[0].put("ImageWidth", lNd998w);
            this.osx7Pl0E[0].put("ImageLength", lNd998w2);
        }
        if (this.osx7Pl0E[4].isEmpty() && m7KrVcu(this.osx7Pl0E[5])) {
            HashMap[] mapArr = this.osx7Pl0E;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        m7KrVcu(this.osx7Pl0E[4]);
        akPTh9t(0, "ThumbnailOrientation", "Orientation");
        akPTh9t(0, "ThumbnailImageLength", "ImageLength");
        akPTh9t(0, "ThumbnailImageWidth", "ImageWidth");
        akPTh9t(5, "ThumbnailOrientation", "Orientation");
        akPTh9t(5, "ThumbnailImageLength", "ImageLength");
        akPTh9t(5, "ThumbnailImageWidth", "ImageWidth");
        akPTh9t(4, "Orientation", "ThumbnailOrientation");
        akPTh9t(4, "ImageLength", "ThumbnailImageLength");
        akPTh9t(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final void ivfTYNl() {
        String strQLLw0g = qLLw0g("DateTimeOriginal");
        if (strQLLw0g != null && qLLw0g("DateTime") == null) {
            this.osx7Pl0E[0].put("DateTime", LNd998w.ivfTYNl(strQLLw0g));
        }
        if (qLLw0g("ImageWidth") == null) {
            this.osx7Pl0E[0].put("ImageWidth", LNd998w.osx7Pl0E(0L, this.oZ7qYn));
        }
        if (qLLw0g("ImageLength") == null) {
            this.osx7Pl0E[0].put("ImageLength", LNd998w.osx7Pl0E(0L, this.oZ7qYn));
        }
        if (qLLw0g("Orientation") == null) {
            this.osx7Pl0E[0].put("Orientation", LNd998w.osx7Pl0E(0L, this.oZ7qYn));
        }
        if (qLLw0g("LightSource") == null) {
            this.osx7Pl0E[1].put("LightSource", LNd998w.osx7Pl0E(0L, this.oZ7qYn));
        }
    }

    public final int jAM6dcNA(BufferedInputStream bufferedInputStream) throws Throwable {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (d3penA(bArr)) {
            return 4;
        }
        if (sgXstV(bArr)) {
            return 9;
        }
        int iCeTXybVl = ceTXybVl(bArr);
        if (iCeTXybVl != 0) {
            return iCeTXybVl;
        }
        if (f4bPf(bArr)) {
            return 7;
        }
        if (ydGaB1bU(bArr)) {
            return 10;
        }
        if (myMyVU(bArr)) {
            return 13;
        }
        return rrOpSI(bArr) ? 14 : 0;
    }

    public final void jNLC3lHE(byte[] bArr, int i10) throws IOException {
        W7Cnq5 w7Cnq5 = new W7Cnq5(bArr);
        yiLiUsMh(w7Cnq5);
        kOOHmYh(w7Cnq5, i10);
    }

    public final boolean m7KrVcu(HashMap map) {
        LNd998w lNd998w = (LNd998w) map.get("ImageLength");
        LNd998w lNd998w2 = (LNd998w) map.get("ImageWidth");
        if (lNd998w == null || lNd998w2 == null) {
            return false;
        }
        return lNd998w.uTIfLNK0(this.oZ7qYn) <= 512 && lNd998w2.uTIfLNK0(this.oZ7qYn) <= 512;
    }

    public byte[] mK94T() {
        int i10 = this.yxejkub;
        if (i10 == 6 || i10 == 7) {
            return eTQUrp();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x010d A[LOOP:0: B:10:0x0024->B:55:0x010d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x005d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0060. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0063. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void mTWLV(znre2z.MY3jR.AAnYcst r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: znre2z.MY3jR.mTWLV(znre2z.MY3jR$AAnYcst, int, int):void");
    }

    public final boolean myMyVU(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f4bPf;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    public final void n84TFkA9(AAnYcst aAnYcst) throws Throwable {
        if (sMxPLer) {
            Objects.toString(aAnYcst);
        }
        aAnYcst.rjljd6i(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        aAnYcst.readFully(bArr);
        aAnYcst.readFully(bArr2);
        aAnYcst.readFully(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        aAnYcst.rjljd6i(i10 - aAnYcst.ivfTYNl());
        aAnYcst.readFully(bArr4);
        mTWLV(new AAnYcst(bArr4), i10, 5);
        aAnYcst.rjljd6i(i12 - aAnYcst.ivfTYNl());
        aAnYcst.oZ7qYn(ByteOrder.BIG_ENDIAN);
        int i13 = aAnYcst.readInt();
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = aAnYcst.readUnsignedShort();
            int unsignedShort2 = aAnYcst.readUnsignedShort();
            if (unsignedShort == baBvqf.eszJ2B0a) {
                short s10 = aAnYcst.readShort();
                short s11 = aAnYcst.readShort();
                LNd998w lNd998wZPJpxWz = LNd998w.zPJpxWz(s10, this.oZ7qYn);
                LNd998w lNd998wZPJpxWz2 = LNd998w.zPJpxWz(s11, this.oZ7qYn);
                this.osx7Pl0E[0].put("ImageLength", lNd998wZPJpxWz);
                this.osx7Pl0E[0].put("ImageWidth", lNd998wZPJpxWz2);
                return;
            }
            aAnYcst.rjljd6i(unsignedShort2);
        }
    }

    public final void nyeBEo(AAnYcst aAnYcst) throws Throwable {
        if (sMxPLer) {
            Objects.toString(aAnYcst);
        }
        aAnYcst.oZ7qYn(ByteOrder.LITTLE_ENDIAN);
        aAnYcst.rjljd6i(sgXstV.length);
        int i10 = aAnYcst.readInt() + 8;
        byte[] bArr = ydGaB1bU;
        aAnYcst.rjljd6i(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                aAnYcst.readFully(bArr2);
                int i11 = aAnYcst.readInt();
                int i12 = length + 8;
                if (Arrays.equals(aNB31q, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i11];
                    aAnYcst.readFully(bArrCopyOfRange);
                    byte[] bArr3 = pGHyP;
                    if (znre2z.AAnYcst.osx7Pl0E(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i11);
                    }
                    this.mTWLV = i12;
                    jNLC3lHE(bArrCopyOfRange, 0);
                    cn2fu(new AAnYcst(bArrCopyOfRange));
                    return;
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                aAnYcst.rjljd6i(i11);
            } catch (EOFException e10) {
                throw new IOException("Encountered corrupt WebP file.", e10);
            }
        }
    }

    public void oFBLnx7(String str, String str2) {
        N1vNRFSd n1vNRFSd;
        int i10;
        int i11;
        String str3 = str;
        String strReplaceAll = str2;
        if (str3 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        int i12 = 1;
        if (strReplaceAll != null) {
            if (yRhi0ouT.contains(str3) && !strReplaceAll.contains("/")) {
                try {
                    strReplaceAll = XbU7b.aXYSYCVY(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    return;
                }
            } else if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = asrpyB.matcher(strReplaceAll);
                if (!matcher.find()) {
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) {
                boolean zFind = k1RnCK1W.matcher(strReplaceAll).find();
                boolean zFind2 = pIeOLUO0.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19) {
                    return;
                }
                if (!zFind && !zFind2) {
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, SFMiYa.COLON);
                }
            }
        }
        if ("Xmp".equals(str3)) {
            boolean z10 = this.osx7Pl0E[0].containsKey("Xmp") || this.osx7Pl0E[5].containsKey("Xmp");
            int iWtGiK9b = wtGiK9b(this.zDWsfFRp);
            if ((iWtGiK9b == 2 && (this.n84TFkA9 != null || !z10)) || (iWtGiK9b == 3 && !z10)) {
                this.n84TFkA9 = strReplaceAll != null ? LNd998w.eszJ2B0a(strReplaceAll) : null;
                return;
            }
        }
        int i13 = 0;
        while (i13 < cn2fu.length) {
            if ((i13 != 4 || this.rjljd6i) && (n1vNRFSd = (N1vNRFSd) ajI4U[i13].get(str3)) != null) {
                if (strReplaceAll != null) {
                    Pair pairJdF33N = jdF33N(strReplaceAll);
                    if (n1vNRFSd.eLbhX59K == ((Integer) pairJdF33N.first).intValue() || n1vNRFSd.eLbhX59K == ((Integer) pairJdF33N.second).intValue()) {
                        i10 = n1vNRFSd.eLbhX59K;
                    } else {
                        int i14 = n1vNRFSd.zDWsfFRp;
                        if (i14 == -1 || !(i14 == ((Integer) pairJdF33N.first).intValue() || n1vNRFSd.zDWsfFRp == ((Integer) pairJdF33N.second).intValue())) {
                            int i15 = n1vNRFSd.eLbhX59K;
                            if (i15 == i12 || i15 == 7 || i15 == 2) {
                                i10 = i15;
                            } else if (sMxPLer) {
                                String[] strArr = jNLC3lHE;
                                String str4 = strArr[n1vNRFSd.eLbhX59K];
                                if (n1vNRFSd.zDWsfFRp != -1) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(", ");
                                    sb2.append(strArr[n1vNRFSd.zDWsfFRp]);
                                }
                                String str5 = strArr[((Integer) pairJdF33N.first).intValue()];
                                if (((Integer) pairJdF33N.second).intValue() != -1) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(", ");
                                    sb3.append(strArr[((Integer) pairJdF33N.second).intValue()]);
                                }
                            }
                        } else {
                            i10 = n1vNRFSd.zDWsfFRp;
                        }
                    }
                    switch (i10) {
                        case 1:
                            i11 = i12;
                            this.osx7Pl0E[i13].put(str3, LNd998w.eszJ2B0a(strReplaceAll));
                            continue;
                        case 2:
                        case 7:
                            i11 = i12;
                            this.osx7Pl0E[i13].put(str3, LNd998w.ivfTYNl(strReplaceAll));
                            continue;
                        case 3:
                            i11 = i12;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                                iArr[i16] = Integer.parseInt(strArrSplit[i16]);
                            }
                            this.osx7Pl0E[i13].put(str3, LNd998w.qLLw0g(iArr, this.oZ7qYn));
                            continue;
                        case 4:
                            i11 = i12;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i17 = 0; i17 < strArrSplit2.length; i17++) {
                                jArr[i17] = Long.parseLong(strArrSplit2[i17]);
                            }
                            this.osx7Pl0E[i13].put(str3, LNd998w.dUI84(jArr, this.oZ7qYn));
                            continue;
                        case 5:
                            i11 = i12;
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            XbU7b[] xbU7bArr = new XbU7b[strArrSplit3.length];
                            for (int i18 = 0; i18 < strArrSplit3.length; i18++) {
                                String[] strArrSplit4 = strArrSplit3[i18].split("/", -1);
                                xbU7bArr[i18] = new XbU7b((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[i11]), null);
                            }
                            this.osx7Pl0E[i13].put(str3, LNd998w.rjljd6i(xbU7bArr, this.oZ7qYn));
                            continue;
                        case 9:
                            i11 = i12;
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i19 = 0; i19 < strArrSplit5.length; i19++) {
                                iArr2[i19] = Integer.parseInt(strArrSplit5[i19]);
                            }
                            this.osx7Pl0E[i13].put(str3, LNd998w.eLbhX59K(iArr2, this.oZ7qYn));
                            continue;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            XbU7b[] xbU7bArr2 = new XbU7b[strArrSplit6.length];
                            int i20 = 0;
                            while (i20 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i20].split("/", -1);
                                xbU7bArr2[i20] = new XbU7b((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i12]), null);
                                i20++;
                                i12 = i12;
                                strArrSplit6 = strArrSplit6;
                            }
                            i11 = i12;
                            this.osx7Pl0E[i13].put(str3, LNd998w.zDWsfFRp(xbU7bArr2, this.oZ7qYn));
                            continue;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i21 = 0; i21 < strArrSplit8.length; i21++) {
                                dArr[i21] = Double.parseDouble(strArrSplit8[i21]);
                            }
                            this.osx7Pl0E[i13].put(str3, LNd998w.aXYSYCVY(dArr, this.oZ7qYn));
                            break;
                    }
                } else {
                    this.osx7Pl0E[i13].remove(str3);
                }
                i11 = i12;
            } else {
                i11 = i12;
            }
            i13++;
            i12 = i11;
        }
    }

    public final void oZ7qYn(AAnYcst aAnYcst, RFQ3AA8 rfq3aa8, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            aAnYcst.readFully(bArr3);
            rjljd6i(aAnYcst, rfq3aa8, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    public final void oqgjooY(W7Cnq5 w7Cnq5, int i10) throws Throwable {
        LNd998w lNd998w = (LNd998w) this.osx7Pl0E[i10].get("ImageLength");
        LNd998w lNd998w2 = (LNd998w) this.osx7Pl0E[i10].get("ImageWidth");
        if (lNd998w == null || lNd998w2 == null) {
            LNd998w lNd998w3 = (LNd998w) this.osx7Pl0E[i10].get("JPEGInterchangeFormat");
            LNd998w lNd998w4 = (LNd998w) this.osx7Pl0E[i10].get("JPEGInterchangeFormatLength");
            if (lNd998w3 == null || lNd998w4 == null) {
                return;
            }
            int iUTIfLNK0 = lNd998w3.uTIfLNK0(this.oZ7qYn);
            int iUTIfLNK1 = lNd998w3.uTIfLNK0(this.oZ7qYn);
            w7Cnq5.zPJpxWz(iUTIfLNK0);
            byte[] bArr = new byte[iUTIfLNK1];
            w7Cnq5.readFully(bArr);
            mTWLV(new AAnYcst(bArr), iUTIfLNK0, i10);
        }
    }

    public final String osx7Pl0E(double d10) {
        long j10 = (long) d10;
        double d11 = d10 - j10;
        long j11 = (long) (d11 * 60.0d);
        return j10 + "/1," + j11 + "/1," + Math.round((d11 - (j11 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    public final void oyaOvpOs(AAnYcst aAnYcst) throws Throwable {
        if (sMxPLer) {
            Objects.toString(aAnYcst);
        }
        aAnYcst.oZ7qYn(ByteOrder.BIG_ENDIAN);
        int iIvfTYNl = aAnYcst.ivfTYNl();
        aAnYcst.rjljd6i(f4bPf.length);
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            if (z10 && z11) {
                break;
            }
            try {
                int i10 = aAnYcst.readInt();
                int i11 = aAnYcst.readInt();
                int iIvfTYNl2 = aAnYcst.ivfTYNl() + i10 + 4;
                if (aAnYcst.ivfTYNl() - iIvfTYNl == 16 && i11 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i11 == 1229278788) {
                    break;
                }
                if (i11 == 1700284774 && !z10) {
                    this.mTWLV = aAnYcst.ivfTYNl() - iIvfTYNl;
                    byte[] bArr = new byte[i10];
                    aAnYcst.readFully(bArr);
                    int i12 = aAnYcst.readInt();
                    CRC32 crc32 = new CRC32();
                    ajI4U(crc32, i11);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i12) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                    }
                    jNLC3lHE(bArr, 0);
                    iQPti();
                    cn2fu(new AAnYcst(bArr));
                    z10 = true;
                } else if (i11 == 1767135348 && !z11) {
                    byte[] bArr2 = myMyVU;
                    if (i10 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        aAnYcst.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int iIvfTYNl3 = aAnYcst.ivfTYNl() - iIvfTYNl;
                            int i13 = i10 - length;
                            byte[] bArr4 = new byte[i13];
                            aAnYcst.readFully(bArr4);
                            this.n84TFkA9 = new LNd998w(1, i13, iIvfTYNl3, bArr4);
                            z11 = true;
                        }
                    }
                }
                aAnYcst.rjljd6i(iIvfTYNl2 - aAnYcst.ivfTYNl());
            } catch (EOFException e10) {
                throw new IOException("Encountered corrupt PNG file.", e10);
            }
        }
        this.bsO5Vo = z11;
    }

    public final void pGHyP(RFQ3AA8 rfq3aa8) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.mTWLV = rfq3aa8.njNibPNp.size() + rCZ0V(new RFQ3AA8(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        rfq3aa8.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        rfq3aa8.osx7Pl0E((int) crc32.getValue());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:42:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x003d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x006e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0027 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005b -> B:10:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void pXVfQS(java.io.InputStream r9, java.io.OutputStream r10) {
        /*
            r8 = this;
            boolean r0 = znre2z.MY3jR.sMxPLer
            if (r0 == 0) goto La
            java.util.Objects.toString(r9)
            java.util.Objects.toString(r10)
        La:
            znre2z.MY3jR$AAnYcst r0 = new znre2z.MY3jR$AAnYcst
            r0.<init>(r9)
            znre2z.MY3jR$RFQ3AA8 r9 = new znre2z.MY3jR$RFQ3AA8
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = znre2z.MY3jR.f4bPf
            int r10 = r10.length
            znre2z.AAnYcst.ivfTYNl(r0, r9, r10)
            znre2z.MY3jR$LNd998w r10 = r8.n84TFkA9
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L26
            boolean r10 = r8.bsO5Vo
            if (r10 == 0) goto L5b
        L26:
            r10 = r1
        L27:
            if (r1 != 0) goto L30
            if (r10 == 0) goto L2c
            goto L30
        L2c:
            znre2z.AAnYcst.zDWsfFRp(r0, r9)
            return
        L30:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L5d
            r9.osx7Pl0E(r3)
            r9.osx7Pl0E(r4)
            int r3 = r3 + 4
            znre2z.AAnYcst.ivfTYNl(r0, r9, r3)
            int r3 = r8.mTWLV
            if (r3 != 0) goto L50
            r8.pGHyP(r9)
            r1 = r2
        L50:
            znre2z.MY3jR$LNd998w r3 = r8.n84TFkA9
            if (r3 == 0) goto L27
            boolean r3 = r8.bsO5Vo
            if (r3 != 0) goto L27
            r8.zgyCN88q(r9)
        L5b:
            r10 = r2
            goto L27
        L5d:
            r5 = 1700284774(0x65584966, float:6.383657E22)
            if (r4 != r5) goto L6e
            if (r1 == 0) goto L6e
            r8.pGHyP(r9)
            int r3 = r3 + 4
            r0.rjljd6i(r3)
            r1 = r2
            goto L27
        L6e:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto La0
            byte[] r5 = znre2z.MY3jR.myMyVU
            int r6 = r5.length
            if (r3 < r6) goto La0
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto L93
            znre2z.MY3jR$LNd998w r10 = r8.n84TFkA9
            if (r10 == 0) goto L8f
            r8.zgyCN88q(r9)
        L8f:
            r0.rjljd6i(r6)
            goto L5b
        L93:
            r9.osx7Pl0E(r3)
            r9.osx7Pl0E(r4)
            r9.write(r7)
            znre2z.AAnYcst.ivfTYNl(r0, r9, r6)
            goto L27
        La0:
            r9.osx7Pl0E(r3)
            r9.osx7Pl0E(r4)
            int r3 = r3 + 4
            znre2z.AAnYcst.ivfTYNl(r0, r9, r3)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: znre2z.MY3jR.pXVfQS(java.io.InputStream, java.io.OutputStream):void");
    }

    public double q1ORKN(String str, double d10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        LNd998w lNd998wUYRSwDm = uYRSwDm(str);
        if (lNd998wUYRSwDm != null) {
            try {
                return lNd998wUYRSwDm.q1ORKN(this.oZ7qYn);
            } catch (NumberFormatException unused) {
            }
        }
        return d10;
    }

    public String qLLw0g(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        LNd998w lNd998wUYRSwDm = uYRSwDm(str);
        if (lNd998wUYRSwDm == null) {
            return null;
        }
        if (!str.equals("GPSTimeStamp")) {
            if (!yRhi0ouT.contains(str)) {
                return lNd998wUYRSwDm.uYRSwDm(this.oZ7qYn);
            }
            try {
                return Double.toString(lNd998wUYRSwDm.q1ORKN(this.oZ7qYn));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i10 = lNd998wUYRSwDm.eszJ2B0a;
        if (i10 != 5 && i10 != 10) {
            return null;
        }
        XbU7b[] xbU7bArr = (XbU7b[]) lNd998wUYRSwDm.yxejkub(this.oZ7qYn);
        if (xbU7bArr == null || xbU7bArr.length != 3) {
            Arrays.toString(xbU7bArr);
            return null;
        }
        XbU7b xbU7b = xbU7bArr[0];
        Integer numValueOf = Integer.valueOf((int) (xbU7b.eszJ2B0a / xbU7b.aXYSYCVY));
        XbU7b xbU7b2 = xbU7bArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (xbU7b2.eszJ2B0a / xbU7b2.aXYSYCVY));
        XbU7b xbU7b3 = xbU7bArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (xbU7b3.eszJ2B0a / xbU7b3.aXYSYCVY)));
    }

    public final int rCZ0V(RFQ3AA8 rfq3aa8) throws IOException {
        long j10;
        N1vNRFSd[][] n1vNRFSdArr = cn2fu;
        int[] iArr = new int[n1vNRFSdArr.length];
        int[] iArr2 = new int[n1vNRFSdArr.length];
        for (N1vNRFSd n1vNRFSd : qCP0O) {
            wZvYQ(n1vNRFSd.aXYSYCVY);
        }
        if (this.rjljd6i) {
            if (this.zPJpxWz) {
                wZvYQ("StripOffsets");
                wZvYQ("StripByteCounts");
            } else {
                wZvYQ("JPEGInterchangeFormat");
                wZvYQ("JPEGInterchangeFormatLength");
            }
        }
        for (int i10 = 0; i10 < cn2fu.length; i10++) {
            Iterator it2 = this.osx7Pl0E[i10].entrySet().iterator();
            while (it2.hasNext()) {
                if (((Map.Entry) it2.next()).getValue() == null) {
                    it2.remove();
                }
            }
        }
        long j11 = 0;
        if (!this.osx7Pl0E[1].isEmpty()) {
            this.osx7Pl0E[0].put(qCP0O[1].aXYSYCVY, LNd998w.osx7Pl0E(0L, this.oZ7qYn));
        }
        if (!this.osx7Pl0E[2].isEmpty()) {
            this.osx7Pl0E[0].put(qCP0O[2].aXYSYCVY, LNd998w.osx7Pl0E(0L, this.oZ7qYn));
        }
        if (!this.osx7Pl0E[3].isEmpty()) {
            this.osx7Pl0E[1].put(qCP0O[3].aXYSYCVY, LNd998w.osx7Pl0E(0L, this.oZ7qYn));
        }
        if (this.rjljd6i) {
            if (this.zPJpxWz) {
                this.osx7Pl0E[4].put("StripOffsets", LNd998w.zPJpxWz(0, this.oZ7qYn));
                this.osx7Pl0E[4].put("StripByteCounts", LNd998w.zPJpxWz(this.uTIfLNK0, this.oZ7qYn));
            } else {
                this.osx7Pl0E[4].put("JPEGInterchangeFormat", LNd998w.osx7Pl0E(0L, this.oZ7qYn));
                this.osx7Pl0E[4].put("JPEGInterchangeFormatLength", LNd998w.osx7Pl0E(this.uTIfLNK0, this.oZ7qYn));
            }
        }
        for (int i11 = 0; i11 < cn2fu.length; i11++) {
            Iterator it3 = this.osx7Pl0E[i11].entrySet().iterator();
            int i12 = 0;
            while (it3.hasNext()) {
                int iMTWLV = ((LNd998w) ((Map.Entry) it3.next()).getValue()).mTWLV();
                if (iMTWLV > 4) {
                    i12 += iMTWLV;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size = 8;
        for (int i13 = 0; i13 < cn2fu.length; i13++) {
            if (!this.osx7Pl0E[i13].isEmpty()) {
                iArr[i13] = size;
                size += (this.osx7Pl0E[i13].size() * 12) + 6 + iArr2[i13];
            }
        }
        if (this.rjljd6i) {
            if (this.zPJpxWz) {
                this.osx7Pl0E[4].put("StripOffsets", LNd998w.zPJpxWz(size, this.oZ7qYn));
            } else {
                this.osx7Pl0E[4].put("JPEGInterchangeFormat", LNd998w.osx7Pl0E(size, this.oZ7qYn));
            }
            this.q1ORKN = size;
            size += this.uTIfLNK0;
        }
        if (this.zDWsfFRp == 4) {
            size += 8;
        }
        if (sMxPLer) {
            for (int i14 = 0; i14 < cn2fu.length; i14++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i14), Integer.valueOf(iArr[i14]), Integer.valueOf(this.osx7Pl0E[i14].size()), Integer.valueOf(iArr2[i14]), Integer.valueOf(size));
            }
        }
        if (!this.osx7Pl0E[1].isEmpty()) {
            this.osx7Pl0E[0].put(qCP0O[1].aXYSYCVY, LNd998w.osx7Pl0E(iArr[1], this.oZ7qYn));
        }
        if (!this.osx7Pl0E[r13].isEmpty()) {
            this.osx7Pl0E[0].put(qCP0O[r13].aXYSYCVY, LNd998w.osx7Pl0E(iArr[2], this.oZ7qYn));
        }
        if (!this.osx7Pl0E[r14].isEmpty()) {
            this.osx7Pl0E[1].put(qCP0O[r14].aXYSYCVY, LNd998w.osx7Pl0E(iArr[3], this.oZ7qYn));
        }
        int i15 = this.zDWsfFRp;
        if (i15 == 4) {
            if (size > 65535) {
                throw new IllegalStateException("Size of exif data (" + size + " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)");
            }
            rfq3aa8.rjljd6i(size);
            rfq3aa8.write(pGHyP);
        } else if (i15 == 13) {
            rfq3aa8.osx7Pl0E(size);
            rfq3aa8.osx7Pl0E(1700284774);
        } else if (i15 == 14) {
            rfq3aa8.write(aNB31q);
            rfq3aa8.osx7Pl0E(size);
        }
        int size2 = rfq3aa8.njNibPNp.size();
        rfq3aa8.dUI84(this.oZ7qYn == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        rfq3aa8.eszJ2B0a(this.oZ7qYn);
        rfq3aa8.rjljd6i(42);
        rfq3aa8.oZ7qYn(8L);
        int i16 = 0;
        while (i16 < cn2fu.length) {
            if (this.osx7Pl0E[i16].isEmpty()) {
                j10 = j11;
            } else {
                rfq3aa8.rjljd6i(this.osx7Pl0E[i16].size());
                int size3 = iArr[i16] + 2 + (this.osx7Pl0E[i16].size() * 12) + 4;
                for (Map.Entry entry : this.osx7Pl0E[i16].entrySet()) {
                    int i17 = ((N1vNRFSd) ajI4U[i16].get(entry.getKey())).eszJ2B0a;
                    LNd998w lNd998w = (LNd998w) entry.getValue();
                    int iMTWLV2 = lNd998w.mTWLV();
                    rfq3aa8.rjljd6i(i17);
                    rfq3aa8.rjljd6i(lNd998w.eszJ2B0a);
                    rfq3aa8.osx7Pl0E(lNd998w.aXYSYCVY);
                    if (iMTWLV2 > 4) {
                        rfq3aa8.oZ7qYn(size3);
                        size3 += iMTWLV2;
                    } else {
                        rfq3aa8.write(lNd998w.zDWsfFRp);
                        if (iMTWLV2 < 4) {
                            while (iMTWLV2 < 4) {
                                rfq3aa8.ivfTYNl(0);
                                iMTWLV2++;
                            }
                        }
                    }
                }
                if (i16 != 0 || this.osx7Pl0E[4].isEmpty()) {
                    j10 = 0;
                    rfq3aa8.oZ7qYn(0L);
                } else {
                    rfq3aa8.oZ7qYn(iArr[4]);
                    j10 = 0;
                }
                Iterator it4 = this.osx7Pl0E[i16].entrySet().iterator();
                while (it4.hasNext()) {
                    byte[] bArr = ((LNd998w) ((Map.Entry) it4.next()).getValue()).zDWsfFRp;
                    if (bArr.length > 4) {
                        rfq3aa8.write(bArr, 0, bArr.length);
                    }
                }
            }
            i16++;
            j11 = j10;
        }
        if (this.rjljd6i) {
            rfq3aa8.write(eTQUrp());
        }
        if (this.zDWsfFRp == 14 && size % 2 == 1) {
            rfq3aa8.ivfTYNl(0);
        }
        rfq3aa8.eszJ2B0a(ByteOrder.BIG_ENDIAN);
        return size2;
    }

    public double[] rJCQt16() {
        String strQLLw0g = qLLw0g("GPSLatitude");
        String strQLLw0g2 = qLLw0g("GPSLatitudeRef");
        String strQLLw0g3 = qLLw0g("GPSLongitude");
        String strQLLw0g4 = qLLw0g("GPSLongitudeRef");
        if (strQLLw0g == null || strQLLw0g2 == null || strQLLw0g3 == null || strQLLw0g4 == null) {
            return null;
        }
        try {
            return new double[]{dUI84(strQLLw0g, strQLLw0g2), dUI84(strQLLw0g3, strQLLw0g4)};
        } catch (IllegalArgumentException unused) {
            String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strQLLw0g, strQLLw0g2, strQLLw0g3, strQLLw0g4);
            return null;
        }
    }

    public final void rjljd6i(AAnYcst aAnYcst, RFQ3AA8 rfq3aa8, byte[] bArr) throws IOException {
        int i10 = aAnYcst.readInt();
        rfq3aa8.write(bArr);
        rfq3aa8.osx7Pl0E(i10);
        if (i10 % 2 == 1) {
            i10++;
        }
        znre2z.AAnYcst.ivfTYNl(aAnYcst, rfq3aa8, i10);
    }

    public final boolean rrOpSI(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = sgXstV;
            if (i10 >= bArr2.length) {
                int i11 = 0;
                while (true) {
                    byte[] bArr3 = ydGaB1bU;
                    if (i11 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[sgXstV.length + i11 + 4] != bArr3[i11]) {
                        return false;
                    }
                    i11++;
                }
            } else {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            }
        }
    }

    public final void rtsRj(W7Cnq5 w7Cnq5) throws Throwable {
        int i10;
        int i11;
        bsO5Vo(w7Cnq5);
        LNd998w lNd998w = (LNd998w) this.osx7Pl0E[1].get("MakerNote");
        if (lNd998w != null) {
            W7Cnq5 w7Cnq6 = new W7Cnq5(lNd998w.zDWsfFRp);
            w7Cnq6.oZ7qYn(this.oZ7qYn);
            byte[] bArr = ceTXybVl;
            byte[] bArr2 = new byte[bArr.length];
            w7Cnq6.readFully(bArr2);
            w7Cnq6.zPJpxWz(0L);
            byte[] bArr3 = d3penA;
            byte[] bArr4 = new byte[bArr3.length];
            w7Cnq6.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                w7Cnq6.zPJpxWz(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                w7Cnq6.zPJpxWz(12L);
            }
            kOOHmYh(w7Cnq6, 6);
            LNd998w lNd998w2 = (LNd998w) this.osx7Pl0E[7].get("PreviewImageStart");
            LNd998w lNd998w3 = (LNd998w) this.osx7Pl0E[7].get("PreviewImageLength");
            if (lNd998w2 != null && lNd998w3 != null) {
                this.osx7Pl0E[5].put("JPEGInterchangeFormat", lNd998w2);
                this.osx7Pl0E[5].put("JPEGInterchangeFormatLength", lNd998w3);
            }
            LNd998w lNd998w4 = (LNd998w) this.osx7Pl0E[8].get("AspectFrame");
            if (lNd998w4 != null) {
                int[] iArr = (int[]) lNd998w4.yxejkub(this.oZ7qYn);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                LNd998w lNd998wZPJpxWz = LNd998w.zPJpxWz(i14, this.oZ7qYn);
                LNd998w lNd998wZPJpxWz2 = LNd998w.zPJpxWz(i15, this.oZ7qYn);
                this.osx7Pl0E[0].put("ImageWidth", lNd998wZPJpxWz);
                this.osx7Pl0E[0].put("ImageLength", lNd998wZPJpxWz2);
            }
        }
    }

    public int sMxPLer() {
        switch (uTIfLNK0("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    public final boolean sgXstV(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i10 = 0; i10 < bytes.length; i10++) {
            if (bArr[i10] != bytes[i10]) {
                return false;
            }
        }
        return true;
    }

    public int uTIfLNK0(String str, int i10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        LNd998w lNd998wUYRSwDm = uYRSwDm(str);
        if (lNd998wUYRSwDm != null) {
            try {
                return lNd998wUYRSwDm.uTIfLNK0(this.oZ7qYn);
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    public final LNd998w uYRSwDm(String str) {
        LNd998w lNd998w;
        LNd998w lNd998w2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && wtGiK9b(this.zDWsfFRp) == 2 && (lNd998w2 = this.n84TFkA9) != null) {
            return lNd998w2;
        }
        for (int i10 = 0; i10 < cn2fu.length; i10++) {
            LNd998w lNd998w3 = (LNd998w) this.osx7Pl0E[i10].get(str);
            if (lNd998w3 != null) {
                return lNd998w3;
            }
        }
        if (!"Xmp".equals(str) || (lNd998w = this.n84TFkA9) == null) {
            return null;
        }
        return lNd998w;
    }

    public final void wZvYQ(String str) {
        for (int i10 = 0; i10 < cn2fu.length; i10++) {
            this.osx7Pl0E[i10].remove(str);
        }
    }

    public final void yRhi0ouT(W7Cnq5 w7Cnq5, int i10) throws Throwable {
        LNd998w lNd998wZPJpxWz;
        LNd998w lNd998wZPJpxWz2;
        LNd998w lNd998w = (LNd998w) this.osx7Pl0E[i10].get("DefaultCropSize");
        LNd998w lNd998w2 = (LNd998w) this.osx7Pl0E[i10].get("SensorTopBorder");
        LNd998w lNd998w3 = (LNd998w) this.osx7Pl0E[i10].get("SensorLeftBorder");
        LNd998w lNd998w4 = (LNd998w) this.osx7Pl0E[i10].get("SensorBottomBorder");
        LNd998w lNd998w5 = (LNd998w) this.osx7Pl0E[i10].get("SensorRightBorder");
        if (lNd998w != null) {
            if (lNd998w.eszJ2B0a == 5) {
                XbU7b[] xbU7bArr = (XbU7b[]) lNd998w.yxejkub(this.oZ7qYn);
                if (xbU7bArr == null || xbU7bArr.length != 2) {
                    Arrays.toString(xbU7bArr);
                    return;
                } else {
                    lNd998wZPJpxWz = LNd998w.oZ7qYn(xbU7bArr[0], this.oZ7qYn);
                    lNd998wZPJpxWz2 = LNd998w.oZ7qYn(xbU7bArr[1], this.oZ7qYn);
                }
            } else {
                int[] iArr = (int[]) lNd998w.yxejkub(this.oZ7qYn);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    lNd998wZPJpxWz = LNd998w.zPJpxWz(iArr[0], this.oZ7qYn);
                    lNd998wZPJpxWz2 = LNd998w.zPJpxWz(iArr[1], this.oZ7qYn);
                }
            }
            this.osx7Pl0E[i10].put("ImageWidth", lNd998wZPJpxWz);
            this.osx7Pl0E[i10].put("ImageLength", lNd998wZPJpxWz2);
            return;
        }
        if (lNd998w2 == null || lNd998w3 == null || lNd998w4 == null || lNd998w5 == null) {
            oqgjooY(w7Cnq5, i10);
            return;
        }
        int iUTIfLNK0 = lNd998w2.uTIfLNK0(this.oZ7qYn);
        int iUTIfLNK1 = lNd998w4.uTIfLNK0(this.oZ7qYn);
        int iUTIfLNK2 = lNd998w5.uTIfLNK0(this.oZ7qYn);
        int iUTIfLNK3 = lNd998w3.uTIfLNK0(this.oZ7qYn);
        if (iUTIfLNK1 <= iUTIfLNK0 || iUTIfLNK2 <= iUTIfLNK3) {
            return;
        }
        LNd998w lNd998wZPJpxWz3 = LNd998w.zPJpxWz(iUTIfLNK1 - iUTIfLNK0, this.oZ7qYn);
        LNd998w lNd998wZPJpxWz4 = LNd998w.zPJpxWz(iUTIfLNK2 - iUTIfLNK3, this.oZ7qYn);
        this.osx7Pl0E[i10].put("ImageLength", lNd998wZPJpxWz3);
        this.osx7Pl0E[i10].put("ImageWidth", lNd998wZPJpxWz4);
    }

    public final boolean ydGaB1bU(byte[] bArr) throws Throwable {
        AAnYcst aAnYcst = null;
        try {
            AAnYcst aAnYcst2 = new AAnYcst(bArr);
            try {
                ByteOrder byteOrderBzHsCEa = bzHsCEa(aAnYcst2);
                this.oZ7qYn = byteOrderBzHsCEa;
                aAnYcst2.oZ7qYn(byteOrderBzHsCEa);
                boolean z10 = aAnYcst2.readShort() == 85;
                aAnYcst2.close();
                return z10;
            } catch (Exception unused) {
                aAnYcst = aAnYcst2;
                if (aAnYcst != null) {
                    aAnYcst.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                aAnYcst = aAnYcst2;
                if (aAnYcst != null) {
                    aAnYcst.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void yiLiUsMh(AAnYcst aAnYcst) throws IOException {
        ByteOrder byteOrderBzHsCEa = bzHsCEa(aAnYcst);
        this.oZ7qYn = byteOrderBzHsCEa;
        aAnYcst.oZ7qYn(byteOrderBzHsCEa);
        int unsignedShort = aAnYcst.readUnsignedShort();
        int i10 = this.zDWsfFRp;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i11 = aAnYcst.readInt();
        if (i11 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i11);
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            aAnYcst.rjljd6i(i12);
        }
    }

    public final void yxejkub(W7Cnq5 w7Cnq5, int i10) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i11;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i10 == 15 && i12 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                znre2z.AAnYcst.MY3jR.eszJ2B0a(mediaMetadataRetriever, new C2404MY3jR(w7Cnq5));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.osx7Pl0E[0].put("ImageWidth", LNd998w.zPJpxWz(Integer.parseInt(strExtractMetadata), this.oZ7qYn));
                }
                if (strExtractMetadata3 != null) {
                    this.osx7Pl0E[0].put("ImageLength", LNd998w.zPJpxWz(Integer.parseInt(strExtractMetadata3), this.oZ7qYn));
                }
                if (strExtractMetadata2 != null) {
                    int i13 = Integer.parseInt(strExtractMetadata2);
                    if (i13 == 90) {
                        i11 = 6;
                    } else if (i13 != 180) {
                        i11 = i13 != 270 ? 1 : 8;
                    } else {
                        i11 = 3;
                    }
                    this.osx7Pl0E[0].put("Orientation", LNd998w.zPJpxWz(i11, this.oZ7qYn));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i14 = Integer.parseInt(strExtractMetadata4);
                    int i15 = Integer.parseInt(strExtractMetadata5);
                    if (i15 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    w7Cnq5.zPJpxWz(i14);
                    byte[] bArr = new byte[6];
                    w7Cnq5.readFully(bArr);
                    int i16 = i14 + 6;
                    int i17 = i15 - 6;
                    if (!Arrays.equals(bArr, pGHyP)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i17];
                    w7Cnq5.readFully(bArr2);
                    this.mTWLV = i16;
                    jNLC3lHE(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i18 = Integer.parseInt(strExtractMetadata8);
                    int i19 = Integer.parseInt(strExtractMetadata9);
                    long j10 = i18;
                    w7Cnq5.zPJpxWz(j10);
                    byte[] bArr3 = new byte[i19];
                    w7Cnq5.readFully(bArr3);
                    this.n84TFkA9 = new LNd998w(1, i19, j10, bArr3);
                    this.bsO5Vo = true;
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e10) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e10);
            }
        } catch (Throwable th2) {
            try {
                mediaMetadataRetriever.release();
                throw th2;
            } catch (IOException unused2) {
                throw th2;
            }
        }
    }

    public final void z3luKc(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.eLbhX59K = null;
        this.eszJ2B0a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (aNB31q(fileInputStream2.getFD())) {
                    this.aXYSYCVY = fileInputStream2.getFD();
                } else {
                    this.aXYSYCVY = null;
                }
                hOK23P5(fileInputStream2);
                znre2z.AAnYcst.aXYSYCVY(fileInputStream2);
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                znre2z.AAnYcst.aXYSYCVY(fileInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public double zPJpxWz(double d10) {
        double dQ1ORKN = q1ORKN("GPSAltitude", -1.0d);
        int iUTIfLNK0 = uTIfLNK0("GPSAltitudeRef", -1);
        if (dQ1ORKN < 0.0d || iUTIfLNK0 < 0) {
            return d10;
        }
        return dQ1ORKN * ((double) (iUTIfLNK0 != 1 ? 1 : -1));
    }

    public final void zgyCN88q(RFQ3AA8 rfq3aa8) throws IOException {
        rfq3aa8.osx7Pl0E(this.n84TFkA9.zDWsfFRp.length + 22);
        CRC32 crc32 = new CRC32();
        rfq3aa8.osx7Pl0E(1767135348);
        ajI4U(crc32, 1767135348);
        byte[] bArr = myMyVU;
        rfq3aa8.write(bArr);
        crc32.update(bArr);
        rfq3aa8.write(this.n84TFkA9.zDWsfFRp);
        crc32.update(this.n84TFkA9.zDWsfFRp);
        rfq3aa8.osx7Pl0E((int) crc32.getValue());
        this.bsO5Vo = true;
    }

    public void zlPyDfl(double d10) {
        String str = d10 >= 0.0d ? "0" : "1";
        oFBLnx7("GPSAltitude", XbU7b.aXYSYCVY(Math.abs(d10)).toString());
        oFBLnx7("GPSAltitudeRef", str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class AAnYcst extends InputStream implements DataInput {
        public ByteOrder gmzPK;
        public final DataInputStream njNibPNp;
        public int vo5p9AUA;
        public int xINpNt2d;
        public byte[] zYD7SXW6;

        public AAnYcst(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.xINpNt2d = bArr.length;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.njNibPNp.available();
        }

        public long dUI84() {
            return ((long) readInt()) & 4294967295L;
        }

        public int eszJ2B0a() {
            return this.xINpNt2d;
        }

        public int ivfTYNl() {
            return this.vo5p9AUA;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        public void oZ7qYn(ByteOrder byteOrder) {
            this.gmzPK = byteOrder;
        }

        public byte[] osx7Pl0E() throws IOException {
            byte[] bArrCopyOf = new byte[RedirectTrail.MAX_SERIALIZED_LEN];
            int i10 = 0;
            while (true) {
                if (i10 == bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                }
                int i11 = this.njNibPNp.read(bArrCopyOf, i10, bArrCopyOf.length - i10);
                if (i11 == -1) {
                    return Arrays.copyOf(bArrCopyOf, i10);
                }
                i10 += i11;
                this.vo5p9AUA += i11;
            }
        }

        @Override // java.io.InputStream
        public int read() {
            this.vo5p9AUA++;
            return this.njNibPNp.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.vo5p9AUA++;
            return this.njNibPNp.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.vo5p9AUA++;
            int i10 = this.njNibPNp.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.vo5p9AUA += 2;
            return this.njNibPNp.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.vo5p9AUA += i11;
            this.njNibPNp.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.vo5p9AUA += 4;
            int i10 = this.njNibPNp.read();
            int i11 = this.njNibPNp.read();
            int i12 = this.njNibPNp.read();
            int i13 = this.njNibPNp.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.gmzPK;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.gmzPK);
        }

        @Override // java.io.DataInput
        public String readLine() {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.vo5p9AUA += 8;
            int i10 = this.njNibPNp.read();
            int i11 = this.njNibPNp.read();
            int i12 = this.njNibPNp.read();
            int i13 = this.njNibPNp.read();
            int i14 = this.njNibPNp.read();
            int i15 = this.njNibPNp.read();
            int i16 = this.njNibPNp.read();
            int i17 = this.njNibPNp.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.gmzPK;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.gmzPK);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.vo5p9AUA += 2;
            int i10 = this.njNibPNp.read();
            int i11 = this.njNibPNp.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.gmzPK;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i11 << 8) + i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i10 << 8) + i11);
            }
            throw new IOException("Invalid byte order: " + this.gmzPK);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.vo5p9AUA += 2;
            return this.njNibPNp.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.vo5p9AUA++;
            return this.njNibPNp.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.vo5p9AUA += 2;
            int i10 = this.njNibPNp.read();
            int i11 = this.njNibPNp.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.gmzPK;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.gmzPK);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        public void rjljd6i(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i10 - i11;
                int iSkip = (int) this.njNibPNp.skip(i12);
                if (iSkip <= 0) {
                    if (this.zYD7SXW6 == null) {
                        this.zYD7SXW6 = new byte[8192];
                    }
                    iSkip = this.njNibPNp.read(this.zYD7SXW6, 0, Math.min(8192, i12));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i10 + " bytes.");
                    }
                }
                i11 += iSkip;
            }
            this.vo5p9AUA += i11;
        }

        @Override // java.io.DataInput
        public int skipBytes(int i10) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        public AAnYcst(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.njNibPNp.read(bArr, i10, i11);
            this.vo5p9AUA += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.vo5p9AUA += bArr.length;
            this.njNibPNp.readFully(bArr);
        }

        public AAnYcst(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.njNibPNp = dataInputStream;
            dataInputStream.mark(0);
            this.vo5p9AUA = 0;
            this.gmzPK = byteOrder;
            this.xINpNt2d = inputStream instanceof AAnYcst ? ((AAnYcst) inputStream).eszJ2B0a() : -1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class W7Cnq5 extends AAnYcst {
        public W7Cnq5(byte[] bArr) {
            super(bArr);
            this.njNibPNp.mark(IntCompanionObject.MAX_VALUE);
        }

        public void zPJpxWz(long j10) throws IOException {
            int i10 = this.vo5p9AUA;
            if (i10 > j10) {
                this.vo5p9AUA = 0;
                this.njNibPNp.reset();
            } else {
                j10 -= (long) i10;
            }
            rjljd6i((int) j10);
        }

        public W7Cnq5(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.njNibPNp.mark(IntCompanionObject.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    public final void e13FQ6(int i10, int i11) throws Throwable {
        if (this.osx7Pl0E[i10].isEmpty() || this.osx7Pl0E[i11].isEmpty()) {
            return;
        }
        LNd998w lNd998w = (LNd998w) this.osx7Pl0E[i10].get("ImageLength");
        HashMap map = this.osx7Pl0E[i10];
        String str = tqdchUKWAvwgVj.AAmBVkeVWj;
        LNd998w lNd998w2 = (LNd998w) map.get(str);
        LNd998w lNd998w3 = (LNd998w) this.osx7Pl0E[i11].get("ImageLength");
        LNd998w lNd998w4 = (LNd998w) this.osx7Pl0E[i11].get(str);
        if (lNd998w == null || lNd998w2 == null || lNd998w3 == null || lNd998w4 == null) {
            return;
        }
        int iUTIfLNK0 = lNd998w.uTIfLNK0(this.oZ7qYn);
        int iUTIfLNK1 = lNd998w2.uTIfLNK0(this.oZ7qYn);
        int iUTIfLNK2 = lNd998w3.uTIfLNK0(this.oZ7qYn);
        int iUTIfLNK3 = lNd998w4.uTIfLNK0(this.oZ7qYn);
        if (iUTIfLNK0 >= iUTIfLNK2 || iUTIfLNK1 >= iUTIfLNK3) {
            return;
        }
        HashMap[] mapArr = this.osx7Pl0E;
        HashMap map2 = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map2;
    }

    public final void fk0tr(AAnYcst aAnYcst, HashMap map) throws IOException {
        LNd998w lNd998w = (LNd998w) map.get(aOrlEQzSQza.ruhWcOvBiB);
        LNd998w lNd998w2 = (LNd998w) map.get("StripByteCounts");
        if (lNd998w == null || lNd998w2 == null) {
            return;
        }
        long[] jArrELbhX59K = znre2z.AAnYcst.eLbhX59K(lNd998w.yxejkub(this.oZ7qYn));
        long[] jArrELbhX59K2 = znre2z.AAnYcst.eLbhX59K(lNd998w2.yxejkub(this.oZ7qYn));
        if (jArrELbhX59K == null || jArrELbhX59K.length == 0 || jArrELbhX59K2 == null || jArrELbhX59K2.length == 0 || jArrELbhX59K.length != jArrELbhX59K2.length) {
            return;
        }
        long j10 = 0;
        for (long j11 : jArrELbhX59K2) {
            j10 += j11;
        }
        int i10 = (int) j10;
        byte[] bArr = new byte[i10];
        this.qLLw0g = true;
        this.zPJpxWz = true;
        this.rjljd6i = true;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < jArrELbhX59K.length; i13++) {
            int i14 = (int) jArrELbhX59K[i13];
            int i15 = (int) jArrELbhX59K2[i13];
            if (i13 < jArrELbhX59K.length - 1 && i14 + i15 != jArrELbhX59K[i13 + 1]) {
                this.qLLw0g = false;
            }
            int i16 = i14 - i11;
            if (i16 < 0) {
                return;
            }
            try {
                aAnYcst.rjljd6i(i16);
                int i17 = i11 + i16;
                byte[] bArr2 = new byte[i15];
                aAnYcst.readFully(bArr2);
                i11 = i17 + i15;
                System.arraycopy(bArr2, 0, bArr, i12, i15);
                i12 += i15;
            } catch (EOFException unused) {
                return;
            }
        }
        this.uYRSwDm = bArr;
        if (this.qLLw0g) {
            this.q1ORKN = (int) jArrELbhX59K[0];
            this.uTIfLNK0 = i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:71:0x015f  */
    /* JADX WARN: Code duplicated, block: B:81:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x019d  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b0  */
    public final void kOOHmYh(W7Cnq5 w7Cnq5, int i10) throws IOException {
        int i11;
        long j10;
        boolean z10;
        int unsignedShort;
        long jDUI84;
        this.dUI84.add(Integer.valueOf(w7Cnq5.ivfTYNl()));
        short s10 = w7Cnq5.readShort();
        if (s10 <= 0) {
            return;
        }
        short s11 = 0;
        while (s11 < s10) {
            int unsignedShort2 = w7Cnq5.readUnsignedShort();
            int unsignedShort3 = w7Cnq5.readUnsignedShort();
            int i12 = w7Cnq5.readInt();
            long jIvfTYNl = ((long) w7Cnq5.ivfTYNl()) + 4;
            N1vNRFSd n1vNRFSd = (N1vNRFSd) e13FQ6[i10].get(Integer.valueOf(unsignedShort2));
            boolean z11 = sMxPLer;
            if (z11) {
                i11 = 4;
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i10), Integer.valueOf(unsignedShort2), n1vNRFSd != null ? n1vNRFSd.aXYSYCVY : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i12));
            } else {
                i11 = 4;
            }
            if (n1vNRFSd != null && unsignedShort3 > 0) {
                int[] iArr = kOOHmYh;
                if (unsignedShort3 >= iArr.length) {
                    j10 = 0;
                } else if (n1vNRFSd.eszJ2B0a(unsignedShort3)) {
                    if (unsignedShort3 == 7) {
                        unsignedShort3 = n1vNRFSd.eLbhX59K;
                    }
                    j10 = ((long) i12) * ((long) iArr[unsignedShort3]);
                    z10 = j10 >= 0 && j10 <= 2147483647L;
                } else {
                    if (z11) {
                        String str = jNLC3lHE[unsignedShort3];
                    }
                    j10 = 0;
                }
            } else {
                j10 = 0;
            }
            if (z10) {
                if (j10 > 4) {
                    int i13 = w7Cnq5.readInt();
                    if (this.zDWsfFRp == 7) {
                        if ("MakerNote".equals(n1vNRFSd.aXYSYCVY)) {
                            this.rJCQt16 = i13;
                        } else if (i10 == 6 && "ThumbnailImage".equals(n1vNRFSd.aXYSYCVY)) {
                            this.jAM6dcNA = i13;
                            this.rtsRj = i12;
                            LNd998w lNd998wZPJpxWz = LNd998w.zPJpxWz(6, this.oZ7qYn);
                            LNd998w lNd998wOsx7Pl0E = LNd998w.osx7Pl0E(this.jAM6dcNA, this.oZ7qYn);
                            LNd998w lNd998wOsx7Pl0E2 = LNd998w.osx7Pl0E(this.rtsRj, this.oZ7qYn);
                            this.osx7Pl0E[i11].put("Compression", lNd998wZPJpxWz);
                            this.osx7Pl0E[i11].put("JPEGInterchangeFormat", lNd998wOsx7Pl0E);
                            this.osx7Pl0E[i11].put("JPEGInterchangeFormatLength", lNd998wOsx7Pl0E2);
                        }
                    }
                    w7Cnq5.zPJpxWz(i13);
                } else {
                    z11 = z11;
                    unsignedShort2 = unsignedShort2;
                }
                Integer num = (Integer) iQPti.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i11) {
                            jDUI84 = w7Cnq5.dUI84();
                        } else if (unsignedShort3 == 8) {
                            unsignedShort = w7Cnq5.readShort();
                        } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                            unsignedShort = w7Cnq5.readInt();
                        } else {
                            jDUI84 = -1;
                        }
                        if (z11) {
                            String.format(YXAkFhvmrjl.oBaNUP, Long.valueOf(jDUI84), n1vNRFSd.aXYSYCVY);
                        }
                        if (jDUI84 > 0 || (w7Cnq5.eszJ2B0a() != -1 && jDUI84 >= w7Cnq5.eszJ2B0a())) {
                            if (z11) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Skip jump into the IFD since its offset is invalid: ");
                                sb2.append(jDUI84);
                                if (w7Cnq5.eszJ2B0a() != -1) {
                                    w7Cnq5.eszJ2B0a();
                                }
                            }
                        } else if (!this.dUI84.contains(Integer.valueOf((int) jDUI84))) {
                            w7Cnq5.zPJpxWz(jDUI84);
                            kOOHmYh(w7Cnq5, num.intValue());
                        }
                        w7Cnq5.zPJpxWz(jIvfTYNl);
                    } else {
                        unsignedShort = w7Cnq5.readUnsignedShort();
                    }
                    jDUI84 = unsignedShort;
                    if (z11) {
                        String.format(YXAkFhvmrjl.oBaNUP, Long.valueOf(jDUI84), n1vNRFSd.aXYSYCVY);
                    }
                    if (jDUI84 > 0) {
                        if (z11) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Skip jump into the IFD since its offset is invalid: ");
                            sb3.append(jDUI84);
                            if (w7Cnq5.eszJ2B0a() != -1) {
                                w7Cnq5.eszJ2B0a();
                            }
                        }
                    } else if (z11) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Skip jump into the IFD since its offset is invalid: ");
                        sb4.append(jDUI84);
                        if (w7Cnq5.eszJ2B0a() != -1) {
                            w7Cnq5.eszJ2B0a();
                        }
                    }
                    w7Cnq5.zPJpxWz(jIvfTYNl);
                } else {
                    int iIvfTYNl = w7Cnq5.ivfTYNl() + this.mTWLV;
                    byte[] bArr = new byte[(int) j10];
                    w7Cnq5.readFully(bArr);
                    LNd998w lNd998w = new LNd998w(unsignedShort3, i12, iIvfTYNl, bArr);
                    this.osx7Pl0E[i10].put(n1vNRFSd.aXYSYCVY, lNd998w);
                    if ("DNGVersion".equals(n1vNRFSd.aXYSYCVY)) {
                        this.zDWsfFRp = 3;
                    }
                    if ((("Make".equals(n1vNRFSd.aXYSYCVY) || "Model".equals(n1vNRFSd.aXYSYCVY)) && lNd998w.uYRSwDm(this.oZ7qYn).contains("PENTAX")) || ("Compression".equals(n1vNRFSd.aXYSYCVY) && lNd998w.uTIfLNK0(this.oZ7qYn) == 65535)) {
                        this.zDWsfFRp = 8;
                    }
                    if (w7Cnq5.ivfTYNl() != jIvfTYNl) {
                        w7Cnq5.zPJpxWz(jIvfTYNl);
                    }
                }
            } else {
                w7Cnq5.zPJpxWz(jIvfTYNl);
                s11 = s11;
            }
            s11 = (short) (s11 + 1);
            s10 = s10;
        }
        int i14 = w7Cnq5.readInt();
        if (sMxPLer) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i14));
        }
        long j11 = i14;
        if (j11 <= 0 || this.dUI84.contains(Integer.valueOf(i14))) {
            return;
        }
        w7Cnq5.zPJpxWz(j11);
        if (this.osx7Pl0E[4].isEmpty()) {
            kOOHmYh(w7Cnq5, 4);
        } else if (this.osx7Pl0E[5].isEmpty()) {
            kOOHmYh(w7Cnq5, 5);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class N1vNRFSd {
        public final String aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int zDWsfFRp;

        public N1vNRFSd(String str, int i10, int i11) {
            this.aXYSYCVY = str;
            this.eszJ2B0a = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = -1;
        }

        public boolean eszJ2B0a(int i10) {
            int i11;
            int i12 = this.eLbhX59K;
            if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.zDWsfFRp) == i10) {
                return true;
            }
            if ((i12 == 4 || i11 == 4) && i10 == 3) {
                return true;
            }
            if ((i12 == 9 || i11 == 9) && i10 == 8) {
                return true;
            }
            return (i12 == 12 || i11 == 12) && i10 == 11;
        }

        public N1vNRFSd(String str, int i10, int i11, int i12) {
            this.aXYSYCVY = str;
            this.eszJ2B0a = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
        }
    }

    public void supclA(double d10, double d11) {
        String str;
        String str2;
        if (d10 >= -90.0d && d10 <= 90.0d && !Double.isNaN(d10)) {
            if (d11 >= -180.0d && d11 <= 180.0d && !Double.isNaN(d11)) {
                if (d10 >= 0.0d) {
                    str = "N";
                } else {
                    str = "S";
                }
                oFBLnx7("GPSLatitudeRef", str);
                oFBLnx7("GPSLatitude", osx7Pl0E(Math.abs(d10)));
                if (d11 >= 0.0d) {
                    str2 = "E";
                } else {
                    str2 = "W";
                }
                oFBLnx7(pdEt.gZheUHCY, str2);
                oFBLnx7("GPSLongitude", osx7Pl0E(Math.abs(d11)));
                return;
            }
            throw new IllegalArgumentException("Longitude value " + d11 + " is not valid.");
        }
        throw new IllegalArgumentException("Latitude value " + d10 + " is not valid.");
    }

    public MY3jR(InputStream inputStream) {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public MY3jR(InputStream inputStream, int i10) throws Throwable {
        N1vNRFSd[][] n1vNRFSdArr = cn2fu;
        this.osx7Pl0E = new HashMap[n1vNRFSdArr.length];
        this.dUI84 = new HashSet(n1vNRFSdArr.length);
        this.oZ7qYn = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.eszJ2B0a = null;
            boolean z10 = i10 == 1;
            this.ivfTYNl = z10;
            if (z10) {
                this.eLbhX59K = null;
                this.aXYSYCVY = null;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.eLbhX59K = (AssetManager.AssetInputStream) inputStream;
                this.aXYSYCVY = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (aNB31q(fileInputStream.getFD())) {
                    this.eLbhX59K = null;
                    this.aXYSYCVY = fileInputStream.getFD();
                } else {
                    this.eLbhX59K = null;
                    this.aXYSYCVY = null;
                }
            } else {
                this.eLbhX59K = null;
                this.aXYSYCVY = null;
            }
            hOK23P5(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }

    /* JADX INFO: renamed from: znre2z.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class C2404MY3jR extends MediaDataSource implements AutoCloseable {
        public long njNibPNp;
        public final /* synthetic */ W7Cnq5 vo5p9AUA;

        public C2404MY3jR(W7Cnq5 w7Cnq5) {
            this.vo5p9AUA = w7Cnq5;
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j10, byte[] bArr, int i10, int i11) {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.njNibPNp;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) this.vo5p9AUA.available())) {
                        return -1;
                    }
                    this.vo5p9AUA.zPJpxWz(j10);
                    this.njNibPNp = j10;
                }
                if (i11 > this.vo5p9AUA.available()) {
                    i11 = this.vo5p9AUA.available();
                }
                int i12 = this.vo5p9AUA.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.njNibPNp += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.njNibPNp = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
