package weea2;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import androidx.work.EY5bX;
import androidx.work.QLaNltKD;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf {
    public static final ItX6BnZf eszJ2B0a = new ItX6BnZf();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;
        public static final /* synthetic */ int[] zDWsfFRp;

        static {
            int[] iArr = new int[QLaNltKD.RFQ3AA8.values().length];
            try {
                iArr[QLaNltKD.RFQ3AA8.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QLaNltKD.RFQ3AA8.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QLaNltKD.RFQ3AA8.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QLaNltKD.RFQ3AA8.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QLaNltKD.RFQ3AA8.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[QLaNltKD.RFQ3AA8.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[androidx.work.MY3jR.values().length];
            try {
                iArr2[androidx.work.MY3jR.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[androidx.work.MY3jR.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[androidx.work.LksRT6.values().length];
            try {
                iArr3[androidx.work.LksRT6.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[androidx.work.LksRT6.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[androidx.work.LksRT6.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[androidx.work.LksRT6.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[androidx.work.LksRT6.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            eLbhX59K = iArr3;
            int[] iArr4 = new int[EY5bX.values().length];
            try {
                iArr4[EY5bX.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[EY5bX.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            zDWsfFRp = iArr4;
        }
    }

    public static final Set aXYSYCVY(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i10 = objectInputStream.readInt();
                    for (int i11 = 0; i11 < i10; i11++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z10 = objectInputStream.readBoolean();
                        Intrinsics.checkNotNullExpressionValue(uri, "uri");
                        linkedHashSet.add(new androidx.work.N1vNRFSd.RFQ3AA8(uri, z10));
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(objectInputStream, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(objectInputStream, th2);
                        throw th3;
                    }
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            Unit unit2 = Unit.INSTANCE;
            CloseableKt.closeFinally(byteArrayInputStream, null);
            return linkedHashSet;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.closeFinally(byteArrayInputStream, th4);
                throw th5;
            }
        }
    }

    public static final QLaNltKD.RFQ3AA8 dUI84(int i10) {
        if (i10 == 0) {
            return QLaNltKD.RFQ3AA8.ENQUEUED;
        }
        if (i10 == 1) {
            return QLaNltKD.RFQ3AA8.RUNNING;
        }
        if (i10 == 2) {
            return QLaNltKD.RFQ3AA8.SUCCEEDED;
        }
        if (i10 == 3) {
            return QLaNltKD.RFQ3AA8.FAILED;
        }
        if (i10 == 4) {
            return QLaNltKD.RFQ3AA8.BLOCKED;
        }
        if (i10 == 5) {
            return QLaNltKD.RFQ3AA8.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to State");
    }

    public static final byte[] eLbhX59K(androidx.work.impl.utils.IMpOqqn requestCompat) {
        Intrinsics.checkNotNullParameter(requestCompat, "requestCompat");
        if (Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        NetworkRequest networkRequestAXYSYCVY = requestCompat.aXYSYCVY();
        if (networkRequestAXYSYCVY == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] iArrELbhX59K = androidx.work.impl.utils.PGzD6265.eLbhX59K(networkRequestAXYSYCVY);
                int[] iArrAXYSYCVY = androidx.work.impl.utils.PGzD6265.aXYSYCVY(networkRequestAXYSYCVY);
                objectOutputStream.writeInt(iArrELbhX59K.length);
                for (int i10 : iArrELbhX59K) {
                    objectOutputStream.writeInt(i10);
                }
                objectOutputStream.writeInt(iArrAXYSYCVY.length);
                for (int i11 : iArrAXYSYCVY) {
                    objectOutputStream.writeInt(i11);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(objectOutputStream, null);
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(objectOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.closeFinally(byteArrayOutputStream, th4);
                throw th5;
            }
        }
    }

    public static final int eszJ2B0a(androidx.work.MY3jR backoffPolicy) {
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        int i10 = MY3jR.aXYSYCVY[backoffPolicy.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final androidx.work.LksRT6 ivfTYNl(int i10) {
        if (i10 == 0) {
            return androidx.work.LksRT6.NOT_REQUIRED;
        }
        if (i10 == 1) {
            return androidx.work.LksRT6.CONNECTED;
        }
        if (i10 == 2) {
            return androidx.work.LksRT6.UNMETERED;
        }
        if (i10 == 3) {
            return androidx.work.LksRT6.NOT_ROAMING;
        }
        if (i10 == 4) {
            return androidx.work.LksRT6.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i10 == 5) {
            return androidx.work.LksRT6.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to NetworkType");
    }

    public static final int oZ7qYn(androidx.work.LksRT6 networkType) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        int i10 = MY3jR.eLbhX59K[networkType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && networkType == androidx.work.LksRT6.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
    }

    public static final EY5bX osx7Pl0E(int i10) {
        if (i10 == 0) {
            return EY5bX.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i10 == 1) {
            return EY5bX.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to OutOfQuotaPolicy");
    }

    public static final androidx.work.impl.utils.IMpOqqn q1ORKN(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (Build.VERSION.SDK_INT < 28 || bytes.length == 0) {
            return new androidx.work.impl.utils.IMpOqqn(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i10 = objectInputStream.readInt();
                int[] iArr = new int[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    iArr[i11] = objectInputStream.readInt();
                }
                int i12 = objectInputStream.readInt();
                int[] iArr2 = new int[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    iArr2[i13] = objectInputStream.readInt();
                }
                androidx.work.impl.utils.IMpOqqn iMpOqqnAXYSYCVY = androidx.work.impl.utils.XR9Xco.eszJ2B0a.aXYSYCVY(iArr2, iArr);
                CloseableKt.closeFinally(objectInputStream, null);
                CloseableKt.closeFinally(byteArrayInputStream, null);
                return iMpOqqnAXYSYCVY;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(objectInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.closeFinally(byteArrayInputStream, th4);
                throw th5;
            }
        }
    }

    public static final int qLLw0g(QLaNltKD.RFQ3AA8 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        switch (MY3jR.eszJ2B0a[state.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final int rjljd6i(EY5bX policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        int i10 = MY3jR.zDWsfFRp[policy.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final androidx.work.MY3jR zDWsfFRp(int i10) {
        if (i10 == 0) {
            return androidx.work.MY3jR.EXPONENTIAL;
        }
        if (i10 == 1) {
            return androidx.work.MY3jR.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to BackoffPolicy");
    }

    public static final byte[] zPJpxWz(Set triggers) {
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                Iterator it2 = triggers.iterator();
                while (it2.hasNext()) {
                    androidx.work.N1vNRFSd.RFQ3AA8 rfq3aa8 = (androidx.work.N1vNRFSd.RFQ3AA8) it2.next();
                    objectOutputStream.writeUTF(rfq3aa8.eszJ2B0a().toString());
                    objectOutputStream.writeBoolean(rfq3aa8.aXYSYCVY());
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(objectOutputStream, null);
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(objectOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.closeFinally(byteArrayOutputStream, th4);
                throw th5;
            }
        }
    }
}
