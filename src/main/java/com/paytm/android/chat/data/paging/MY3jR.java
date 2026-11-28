package com.paytm.android.chat.data.paging;

import androidx.paging.RkdvoZ;
import androidx.paging.ZQB7k;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends ZQB7k {
    public static final C0948MY3jR eLbhX59K = new C0948MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final U080F aXYSYCVY;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        MY3jR eszJ2B0a(U080F u080f);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.aXYSYCVY(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.data.paging.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0948MY3jR {
        public /* synthetic */ C0948MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0948MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RkdvoZ.values().length];
            try {
                iArr[RkdvoZ.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RkdvoZ.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RkdvoZ.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public MY3jR(com.paytm.android.chat.data.repository.RFQ3AA8 repository, U080F channel) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = channel;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:12:0x002b, B:33:0x006e, B:35:0x0074, B:38:0x0088, B:40:0x008c, B:42:0x0090, B:44:0x0098, B:45:0x009d, B:47:0x00a3, B:48:0x00a8, B:18:0x003a, B:58:0x00c8, B:60:0x00ce, B:62:0x00dd, B:64:0x00e1, B:66:0x00e9, B:67:0x00ee, B:69:0x00f4, B:70:0x00f9, B:21:0x0042, B:26:0x0051, B:28:0x0059, B:30:0x0061, B:49:0x00a9, B:51:0x00af, B:52:0x00b4, B:53:0x00b5, B:55:0x00bb), top: B:73:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:12:0x002b, B:33:0x006e, B:35:0x0074, B:38:0x0088, B:40:0x008c, B:42:0x0090, B:44:0x0098, B:45:0x009d, B:47:0x00a3, B:48:0x00a8, B:18:0x003a, B:58:0x00c8, B:60:0x00ce, B:62:0x00dd, B:64:0x00e1, B:66:0x00e9, B:67:0x00ee, B:69:0x00f4, B:70:0x00f9, B:21:0x0042, B:26:0x0051, B:28:0x0059, B:30:0x0061, B:49:0x00a9, B:51:0x00af, B:52:0x00b4, B:53:0x00b5, B:55:0x00bb), top: B:73:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0090 A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:12:0x002b, B:33:0x006e, B:35:0x0074, B:38:0x0088, B:40:0x008c, B:42:0x0090, B:44:0x0098, B:45:0x009d, B:47:0x00a3, B:48:0x00a8, B:18:0x003a, B:58:0x00c8, B:60:0x00ce, B:62:0x00dd, B:64:0x00e1, B:66:0x00e9, B:67:0x00ee, B:69:0x00f4, B:70:0x00f9, B:21:0x0042, B:26:0x0051, B:28:0x0059, B:30:0x0061, B:49:0x00a9, B:51:0x00af, B:52:0x00b4, B:53:0x00b5, B:55:0x00bb), top: B:73:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0098 A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:12:0x002b, B:33:0x006e, B:35:0x0074, B:38:0x0088, B:40:0x008c, B:42:0x0090, B:44:0x0098, B:45:0x009d, B:47:0x00a3, B:48:0x00a8, B:18:0x003a, B:58:0x00c8, B:60:0x00ce, B:62:0x00dd, B:64:0x00e1, B:66:0x00e9, B:67:0x00ee, B:69:0x00f4, B:70:0x00f9, B:21:0x0042, B:26:0x0051, B:28:0x0059, B:30:0x0061, B:49:0x00a9, B:51:0x00af, B:52:0x00b4, B:53:0x00b5, B:55:0x00bb), top: B:73:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a3 A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:12:0x002b, B:33:0x006e, B:35:0x0074, B:38:0x0088, B:40:0x008c, B:42:0x0090, B:44:0x0098, B:45:0x009d, B:47:0x00a3, B:48:0x00a8, B:18:0x003a, B:58:0x00c8, B:60:0x00ce, B:62:0x00dd, B:64:0x00e1, B:66:0x00e9, B:67:0x00ee, B:69:0x00f4, B:70:0x00f9, B:21:0x0042, B:26:0x0051, B:28:0x0059, B:30:0x0061, B:49:0x00a9, B:51:0x00af, B:52:0x00b4, B:53:0x00b5, B:55:0x00bb), top: B:73:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c5, code lost:
    
        if (r10 == r1) goto L57;
     */
    @Override // androidx.paging.ZQB7k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object aXYSYCVY(androidx.paging.RkdvoZ r8, androidx.paging.ZTkvew3 r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.paging.MY3jR.aXYSYCVY(androidx.paging.RkdvoZ, androidx.paging.ZTkvew3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.paging.ZQB7k
    public Object eszJ2B0a(Continuation continuation) {
        return ZQB7k.MY3jR.SKIP_INITIAL_REFRESH;
    }
}
