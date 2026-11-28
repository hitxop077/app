package com.paytm.android.chat.utils;

import android.app.DownloadManager;
import android.net.Uri;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AXWzg4r {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final DownloadManager eszJ2B0a;
    public final MY3jR ivfTYNl;
    public final kotlinx.coroutines.UjGBKKw osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ long $id;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AXWzg4r this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(long j10, AXWzg4r aXWzg4r, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$id = j10;
            this.this$0 = aXWzg4r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$id, this.this$0, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(3:63|30|33) */
        /* JADX WARN: Can't wrap try/catch for region: R(4:35|61|36|39) */
        /* JADX WARN: Code duplicated, block: B:50:0x0161  */
        /* JADX WARN: Code duplicated, block: B:53:0x0174  */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a4, code lost:
        
            r5 = Integer.MIN_VALUE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00f5, code lost:
        
            r5 = Integer.MIN_VALUE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x01a7, code lost:
        
            if (r3.emit(r1, r24) == r2) goto L58;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0174 -> B:13:0x0060). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 429
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.utils.AXWzg4r.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        IMAGE,
        AUDIO,
        FILE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public AXWzg4r(DownloadManager dm2, String fileUniqueId, String downloadUrl, String fileName, MY3jR fileType) {
        Intrinsics.checkNotNullParameter(dm2, "dm");
        Intrinsics.checkNotNullParameter(fileUniqueId, "fileUniqueId");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        this.eszJ2B0a = dm2;
        this.aXYSYCVY = fileUniqueId;
        this.eLbhX59K = downloadUrl;
        this.zDWsfFRp = fileName;
        this.ivfTYNl = fileType;
        this.osx7Pl0E = p310k3.MY3jR.aXYSYCVY();
        this.dUI84 = "ChatDownloadTask";
    }

    public final kotlinx.coroutines.flow.HicDZW dUI84(long j10) {
        return kotlinx.coroutines.flow.U080F.aXYSYCVY(kotlinx.coroutines.flow.Lx1jI.sgXstV(kotlinx.coroutines.flow.Lx1jI.egsKh(new AAnYcst(j10, this, null)), this.osx7Pl0E), 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 1, null);
    }

    public final kotlinx.coroutines.flow.HicDZW eLbhX59K() {
        long jEnqueue = this.eszJ2B0a.enqueue(new DownloadManager.Request(Uri.parse(this.eLbhX59K)));
        return kotlinx.coroutines.flow.Lx1jI.sVizei(kotlinx.coroutines.flow.Lx1jI.f4bPf(new z2.MY3jR.XbU7b(jEnqueue, this.aXYSYCVY)), dUI84(jEnqueue));
    }

    public boolean equals(Object obj) {
        return (obj instanceof AXWzg4r) && Intrinsics.areEqual(this.aXYSYCVY, ((AXWzg4r) obj).aXYSYCVY);
    }

    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final int oZ7qYn(int i10, int i11) {
        return (int) ((((double) i10) / ((double) i11)) * 100.0d);
    }

    public final String osx7Pl0E(int i10) {
        if (i10 == 1) {
            return "PAUSED_WAITING_TO_RETRY";
        }
        if (i10 == 2) {
            return "PAUSED_WAITING_FOR_NETWORK";
        }
        if (i10 == 3) {
            return "PAUSED_QUEUED_FOR_WIFI";
        }
        if (i10 == 4) {
            return "PAUSED_UNKNOWN";
        }
        switch (i10) {
            case 1000:
                return "ERROR_UNKNOWN";
            case 1001:
                return "ERROR_FILE_ERROR";
            case 1002:
                return "ERROR_UNHANDLED_HTTP_CODE";
            default:
                switch (i10) {
                    case 1004:
                        return "ERROR_HTTP_DATA_ERROR";
                    case 1005:
                        return "ERROR_TOO_MANY_REDIRECTS";
                    case 1006:
                        return "ERROR_INSUFFICIENT_SPACE";
                    case 1007:
                        return "ERROR_DEVICE_NOT_FOUND";
                    case 1008:
                        return "ERROR_CANNOT_RESUME";
                    case 1009:
                        return "ERROR_FILE_ALREADY_EXISTS";
                    default:
                        return "UNKNOWN";
                }
        }
    }

    public final DownloadManager zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
